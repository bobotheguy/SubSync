package org.fanbo.subsync.audio;

import org.fanbo.subsync.TranscriptionCapture;

import javax.sound.sampled.LineUnavailableException;
import java.io.IOException;

public abstract class AudioCapture {
    protected AudioCapture(TranscriptionCapture transcriptionCapture) {
        this.transcriptionCapture = transcriptionCapture;
    }

    public void startRecording() throws LineUnavailableException, IOException {

    };
    protected final TranscriptionCapture transcriptionCapture;


    public void stopRecording(){
        setRecordingStatus(false);
    };


    int SAMPLE_RATE = 16000;
    int BUFFER_SIZE = 4096;
    int SAMPLE_SIZE_IN_BITS = 16;
    private volatile Boolean recordingStatus;

    public void setRecordingStatus(Boolean bool){
        recordingStatus = bool;
    };

    public Boolean getRecordingStatus(){
        return recordingStatus;
    }

}
