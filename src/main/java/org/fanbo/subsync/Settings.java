package org.fanbo.subsync;

import java.util.List;

public class Settings {
    private static String audioCapture;
    private static String captureLanguage;
    private static String translationLanguage;
    private static List<String> audioCaptureMethods = List.of("Microphone", "System");
    private static List<String> availableLanguages = List.of("Chinese", "English");




    public static String getAudioCapture() {
        return audioCapture;
    }

    public static String getCaptureLanguage() {
        return captureLanguage;
    }

    public static String getTranslationLanguage() {
        return translationLanguage;
    }

    public static void setAudioCapture(String method) {
        audioCapture = method;
    }
    public static void setCaptureLanguage(String language) {
        captureLanguage = language;
    }

    public static void setTranslationLanguage(String language) {
        translationLanguage = language;
    }

    public static List<String> getAudioCaptureMethods() {
        return audioCaptureMethods;
    }


    public static List<String> getAvailableLanguages() {
        return availableLanguages;
    }

    public static void setAvailableLanguages(List<String> availableLanguages) {
        Settings.availableLanguages = availableLanguages;
    }
}
