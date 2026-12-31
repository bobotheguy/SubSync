package org.fanbo.subsync;
import org.fanbo.subsync.dto.TranslationRequest;
import org.fanbo.subsync.dto.TranslationResponse;
import org.fanbo.subsync.service.TranslationService;

import javax.sound.sampled.LineUnavailableException;
import java.io.Console;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;


public class ConsoleMain {

    public static void main(String[] args) throws LineUnavailableException, IOException, InterruptedException {

        Scanner setupObj = new Scanner(System.in);

        System.out.println("SubSync started");

        Settings.setAudioCapture(askQuestion("What audio do you want to capture?",Settings.getAudioCaptureMethods(),setupObj));
        System.out.println("You have selected the " + Settings.getAudioCapture() + " capture method!");

        Settings.setCaptureLanguage(askQuestion("What language are you capturing?",Settings.getAvailableLanguages(),setupObj));
        System.out.println("You have selected the " + Settings.getCaptureLanguage() + " language!");

        Settings.setTranslationLanguage(askQuestion("What language do you want to translate to?",Settings.getAvailableLanguages(),setupObj));
        System.out.println("You have selected the " + Settings.getTranslationLanguage() + " language!");

        System.out.println("Enter 1 to begin recording, and 2 to stop");
        String choice = setupObj.nextLine();
        if(choice.equals("1")) {
            AudioCapture.setRecordingStatus(true);
            if (Settings.getAudioCapture().equals("Microphone")) {
                AudioCapture.recordMicrophone();
            } else if (Settings.getAudioCapture().equals("System")) {
                AudioCapture.recordSystemAudio();
            }
        }

        choice = setupObj.nextLine();
        if(choice.equals("2")){
                AudioCapture.setRecordingStatus(false);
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


