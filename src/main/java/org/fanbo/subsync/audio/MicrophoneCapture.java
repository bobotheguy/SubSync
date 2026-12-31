package org.fanbo.subsync.audio;

import org.fanbo.subsync.TranscriptionCapture;

import javax.sound.sampled.*;
import java.io.IOException;


public class MicrophoneCapture extends AudioCapture {


    public MicrophoneCapture(TranscriptionCapture transcriptionCapture) {
        super(transcriptionCapture);
    }

    @Override
    public void startRecording() throws LineUnavailableException {
        setRecordingStatus(true);
        byte[] data = new byte[BUFFER_SIZE];
        AudioFormat format = new AudioFormat(SAMPLE_RATE, SAMPLE_SIZE_IN_BITS, 1, true, false); //Creating a format object to record
        DataLine.Info info = new DataLine.Info(TargetDataLine.class, format);
        if (!AudioSystem.isLineSupported(info)) {
            System.out.println("Line is not supported.");
        }

        TargetDataLine line = (TargetDataLine) AudioSystem.getLine(info); //creating a dataline for recording
        line.open(format);
        line.start();

        Thread captureThread = new Thread(() -> {
            while (getRecordingStatus()) {
                line.read(data, 0, data.length);
                try {
                    transcriptionCapture.transcriptionCapture(data);
                } catch (IOException | InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            line.close();
        });

        captureThread.start();
    }



}
