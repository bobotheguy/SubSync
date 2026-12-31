package org.fanbo.subsync;
import org.fanbo.subsync.audio.AudioCapture;
import org.vosk.*;
import java.io.IOException;
import com.google.gson.*;

import java.net.URI;

import java.net.http.*;
import tools.jackson.databind.json.JsonMapper;


//libretranslate --host localhost --port 5000 --load-only en,zh

public class TranscriptionCapture {
    static HttpClient client = HttpClient.newHttpClient();
    private final Model model;
    private final Recognizer recognizer;

    private final Settings settings;
    public TranscriptionCapture(Settings settings) throws IOException {
        this.settings = settings;
        if(settings.getCaptureLanguage().equals("English")){
            this.model = new Model("model/vosk-model-small-en-us-0.15");
        }
        else if (settings.getCaptureLanguage().equals("Chinese")){
            this.model = new Model("model/vosk-model-small-cn-0.22");

        }
        else {
            throw new IllegalArgumentException("Selected language unavailable");
        }

        this.recognizer = new Recognizer(this.model, 16000);



    }




    public final Model getModel(){
        return model;
    }

    public final Recognizer getRecognizer(){
        return recognizer;
    }

    public void transcriptionCapture(byte[] data) throws IOException, InterruptedException {

        if(recognizer.acceptWaveForm(data, data.length)){
            String unfiltered = recognizer.getResult();
            System.out.println(textFilter(unfiltered, "text"));
            if(!(textFilter(unfiltered, "text").isBlank())){
                System.out.println(translateText(client, textFilter(unfiltered, "text"), settings.getCaptureLanguage(), settings.getTranslationLanguage()));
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
