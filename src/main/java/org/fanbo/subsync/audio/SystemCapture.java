package org.fanbo.subsync.audio;

import org.fanbo.subsync.TranscriptionCapture;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

public class SystemCapture extends AudioCapture {


    public SystemCapture(TranscriptionCapture transcriptionCapture) {
        super(transcriptionCapture);
    }

    public void startRecording() throws IOException {
        setRecordingStatus(true);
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
                    transcriptionCapture.transcriptionCapture(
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



