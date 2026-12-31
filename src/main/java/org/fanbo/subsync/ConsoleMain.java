package org.fanbo.subsync;
import org.fanbo.subsync.audio.AudioCapture;
import org.fanbo.subsync.audio.MicrophoneCapture;
import org.fanbo.subsync.audio.SystemCapture;
import org.fanbo.subsync.dto.TranslationRequest;
import org.fanbo.subsync.dto.TranslationResponse;
import org.fanbo.subsync.service.AudioCaptureService;
import org.fanbo.subsync.service.TranslationService;

import javax.sound.sampled.LineUnavailableException;
import java.io.Console;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;


public class ConsoleMain {

    public static void  main(String[] args) throws LineUnavailableException, IOException, InterruptedException {
        AudioCapture capture;
        Scanner setupObj = new Scanner(System.in);
        Settings settings = new Settings();

        System.out.println("SubSync started");

        settings.setAudioCapture(askQuestion("What audio do you want to capture?",settings.getAudioCaptureMethods(),setupObj));
        System.out.println("You have selected the " + settings.getAudioCapture() + " capture method!");


        settings.setCaptureLanguage(askQuestion("What language are you capturing?",settings.getAvailableLanguages(),setupObj));
        System.out.println("You have selected the " + settings.getCaptureLanguage() + " language!");

        settings.setTranslationLanguage(askQuestion("What language do you want to translate to?",settings.getAvailableLanguages(),setupObj));
        System.out.println("You have selected the " + settings.getTranslationLanguage() + " language!");
        TranscriptionCapture transcriptionCapture = new TranscriptionCapture(settings);


        System.out.println("Enter 1 to begin recording, and 2 to stop");
        String choice = setupObj.nextLine();

        if(settings.getAudioCapture().equals("Microphone")){
            capture = new MicrophoneCapture(transcriptionCapture);

        }

        else{
            capture = new SystemCapture(transcriptionCapture);

        }



        if(choice.equals("1")){
            capture.startRecording();
        }

        choice = setupObj.nextLine();
        if(choice.equals("2")){
                capture.stopRecording();
        }


    }




    public static String askQuestion(String question, List<String> choices, Scanner scanner) {

        System.out.println(question);
        while (true) {
            String choice = scanner.nextLine();
            for (String i : choices) {
                if (i.equalsIgnoreCase(choice.trim())) {
                    return i;
                }

            }
            System.out.println("Please enter a valid choice.");
        }
    }






}


