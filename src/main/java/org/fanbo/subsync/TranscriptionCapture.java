package org.fanbo.subsync;
import org.vosk.*;
import java.io.IOException;
import com.google.gson.*;

import java.net.URI;

import java.net.http.*;
import tools.jackson.databind.json.JsonMapper;


//libretranslate --host localhost --port 5000 --load-only en,zh

public class TranscriptionCapture {
    static HttpClient client = HttpClient.newHttpClient();
    private static Model model;

    static {
        try {
            if(Settings.getCaptureLanguage().equals("English")){
                model = new Model("model/vosk-model-small-en-us-0.15");
            }
            else if (Settings.getCaptureLanguage().equals("Chinese")){
                model = new Model("model/vosk-model-small-cn-0.22");
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static Recognizer recognizer;

    static {
        try {
            recognizer = new Recognizer(model,16000);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public TranscriptionCapture() throws IOException {
    }

    public static Model getModel(){
        return model;
    }

    public static Recognizer getRecognizer(){
        return recognizer;
    }

    public static void transcriptionCapture(byte[] data) throws IOException, InterruptedException {

        if(recognizer.acceptWaveForm(data, data.length)){
            String unfiltered = recognizer.getResult();
            System.out.println(textFilter(unfiltered, "text"));
            if(!(textFilter(unfiltered, "text").isBlank())){
                System.out.println(translateText(client, textFilter(unfiltered, "text"), Settings.getCaptureLanguage(), Settings.getTranslationLanguage()));
            }

        }




    }

    public static String textFilter(String unfiltered, String keyWord){

        JsonElement element = JsonParser.parseString(unfiltered);

        JsonObject jsonObject = element.getAsJsonObject();
        return jsonObject.get(keyWord).getAsString();


    }

    public static String translateText(HttpClient client, String text, String captureLanguage, String targetLanguage) throws IOException, InterruptedException {

    String sourceCode = "";
    String targetCode = "";

    if(captureLanguage.equals("English")){
        sourceCode = "en";
    }
    else if(captureLanguage.equals("Chinese")){
        sourceCode = "zh";
    }
    if(targetLanguage.equals("English")){
        targetCode = "en";
    }
    else if(targetLanguage.equals("Chinese")){
        targetCode = "zh";
    }
    JsonObject jsonObject = new JsonObject();
    jsonObject.addProperty("q",text);
    jsonObject.addProperty("source",sourceCode);
    jsonObject.addProperty("target",targetCode);
    jsonObject.addProperty("format","text");

    HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("http://localhost:8080/translate"))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(jsonObject.toString()))
            .build();
    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

    return textFilter(response.body(),"translatedText");
    }


}
