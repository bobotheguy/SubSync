package org.fanbo.subsync;
import javax.sound.sampled.*;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;


public class AudioCapture {
    private volatile static Boolean recordingStatus;

    public static Boolean getRecordingStatus() {
        return recordingStatus;
    }

    public static void setRecordingStatus(Boolean recordingStatus) {
        AudioCapture.recordingStatus = recordingStatus;
    }

    public static void recordMicrophone() throws LineUnavailableException {

        byte[] data = new byte[4096];
        AudioFormat format = new AudioFormat(16000.0f, 16, 1, true, false); //Creating a format object to record
        DataLine.Info info = new DataLine.Info(TargetDataLine.class, format);
        if (!AudioSystem.isLineSupported(info)) {
            System.out.println("Line is not supported.");
        }

        TargetDataLine line = (TargetDataLine) AudioSystem.getLine(info); //creating a dataline for recording
        line.open();
        line.start();

        Thread captureThread = new Thread(() -> {
            while (getRecordingStatus()) {
                line.read(data, 0, data.length);
                try {
                    TranscriptionCapture.transcriptionCapture(data);
                } catch (IOException | InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            line.close();
        });

        captureThread.start();


    }

    public static void recordSystemAudio() throws IOException, InterruptedException {
        ProcessBuilder builder = new ProcessBuilder(
                "C:\\Users\\mango\\AppData\\Local\\Programs\\Python\\Python38\\python.exe", "python/system_audio.py"
        );
        builder.redirectError(ProcessBuilder.Redirect.INHERIT);
        Process process = builder.start();
        InputStream audioStream = process.getInputStream();
        byte[] data = new byte[4096];
        Thread captureThread = new Thread(() -> {
            while (getRecordingStatus()) {
                try {
                    int bytesRead = audioStream.readNBytes(data, 0, data.length);
                    if(bytesRead ==0){
                        break;
                    }
                    TranscriptionCapture.transcriptionCapture(
                            Arrays.copyOf(data, bytesRead)
                    );

                } catch (IOException | InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            process.destroy();
        });
        captureThread.start();

    }

}

