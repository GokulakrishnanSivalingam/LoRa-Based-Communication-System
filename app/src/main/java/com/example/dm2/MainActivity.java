package com.example.dm2;

import android.Manifest;
import android.media.*;
import android.net.NetworkInfo;
import android.net.wifi.p2p.*;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import java.io.*;
import java.net.*;

public class MainActivity extends AppCompatActivity {
    WifiP2pManager manager;
    WifiP2pManager.Channel channel;
    String hostAddress;
    boolean isTalking = false;
    static final int PORT = 8988;
    AudioRecord recorder;

    TextView tvLogs;
    Button btnCall;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tvLogs = findViewById(R.id.tvLogs);
        btnCall = findViewById(R.id.btnCall);

        ActivityCompat.requestPermissions(this,
                new String[]{Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.RECORD_AUDIO}, 1);

        manager = (WifiP2pManager) getSystemService(WIFI_P2P_SERVICE);
        channel = manager.initialize(this, getMainLooper(), null);

        Button btnDiscover = findViewById(R.id.btnDiscover);

        btnDiscover.setOnClickListener(v -> discoverPeers());

        btnCall.setOnTouchListener((v, event) -> {
            if (hostAddress == null) {
                log("⚠ Not connected. Cannot start call.");
                return false;
            }
            if (event.getAction() == MotionEvent.ACTION_DOWN) {
                startTalking();
            } else if (event.getAction() == MotionEvent.ACTION_UP) {
                stopTalking();
            }
            return true;
        });
    }

    void discoverPeers() {
        log("🔍 Discovering devices...");
        manager.discoverPeers(channel, new WifiP2pManager.ActionListener() {
            @Override public void onSuccess() { log("✅ Discovery started"); }
            @Override public void onFailure(int reason) { log("❌ Discovery failed"); }
        });
    }

    void connectToPeer(WifiP2pDevice device) {
        WifiP2pConfig config = new WifiP2pConfig();
        config.deviceAddress = device.deviceAddress;
        manager.connect(channel, config, new WifiP2pManager.ActionListener() {
            @Override public void onSuccess() { log("✅ Connecting to " + device.deviceName); }
            @Override public void onFailure(int reason) { log("❌ Connection failed"); }
        });
    }

    void setConnectionInfo(WifiP2pInfo info) {
        hostAddress = info.groupOwnerAddress.getHostAddress();
        log("Connected! Host IP: " + hostAddress);

        if (info.isGroupOwner) {
            log("I am Group Owner (Server)");
            startAudioServer();
        } else {
            log("I am Client");
        }
        btnCall.setEnabled(true);
    }

    void startAudioServer() {
        new Thread(() -> {
            try {
                ServerSocket serverSocket = new ServerSocket(PORT);
                log("🎧 Audio server ready");
                while (true) {
                    Socket client = serverSocket.accept();
                    int bufferSize = AudioTrack.getMinBufferSize(8000,
                            AudioFormat.CHANNEL_OUT_MONO, AudioFormat.ENCODING_PCM_16BIT);
                    AudioTrack player = new AudioTrack(AudioManager.STREAM_VOICE_CALL,
                            8000, AudioFormat.CHANNEL_OUT_MONO,
                            AudioFormat.ENCODING_PCM_16BIT, bufferSize, AudioTrack.MODE_STREAM);
                    player.play();
                    InputStream is = client.getInputStream();
                    byte[] buffer = new byte[bufferSize];
                    int bytesRead;
                    while ((bytesRead = is.read(buffer)) > 0) {
                        player.write(buffer, 0, bytesRead);
                    }
                    player.stop();
                    player.release();
                    client.close();
                }
            } catch (IOException e) {
                log("❌ Audio server error: " + e.getMessage());
            }
        }).start();
    }

    void startTalking() {
        int bufferSize = AudioRecord.getMinBufferSize(8000,
                AudioFormat.CHANNEL_IN_MONO, AudioFormat.ENCODING_PCM_16BIT);
        recorder = new AudioRecord(MediaRecorder.AudioSource.MIC,
                8000, AudioFormat.CHANNEL_IN_MONO,
                AudioFormat.ENCODING_PCM_16BIT, bufferSize);
        recorder.startRecording();
        isTalking = true;
        log("🎙 Talking...");

        new Thread(() -> {
            try {
                Socket socket = new Socket(hostAddress, PORT);
                OutputStream os = socket.getOutputStream();
                byte[] buffer = new byte[bufferSize];
                while (isTalking) {
                    int read = recorder.read(buffer, 0, buffer.length);
                    os.write(buffer, 0, read);
                }
                os.close();
                socket.close();
            } catch (IOException e) {
                log("❌ Call error: " + e.getMessage());
            }
        }).start();
    }

    void stopTalking() {
        isTalking = false;
        if (recorder != null) recorder.stop();
        log("🛑 Call ended");
    }

    void log(String msg) {
        runOnUiThread(() -> tvLogs.append(msg + "\n"));
    }
}
