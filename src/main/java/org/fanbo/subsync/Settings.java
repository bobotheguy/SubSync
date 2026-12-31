package org.fanbo.subsync;

import java.util.List;

public class Settings {
    private String audioCapture;
    private String captureLanguage;
    private String translationLanguage;
    private List<String> audioCaptureMethods = List.of("Microphone", "System");
    private List<String> availableLanguages = List.of("Chinese", "English");




    public String getAudioCapture() {
        return audioCapture;
    }

    public String getCaptureLanguage() {
        return captureLanguage;
    }

    public String getTranslationLanguage() {
        return translationLanguage;
    }

    public void setAudioCapture(String method) {
        audioCapture = method;
    }
    public void setCaptureLanguage(String language) {
        captureLanguage = language;
    }

    public void setTranslationLanguage(String language) {
        translationLanguage = language;
    }

    public List<String> getAudioCaptureMethods() {
        return audioCaptureMethods;
    }


    public List<String> getAvailableLanguages() {
        return availableLanguages;
    }


}
