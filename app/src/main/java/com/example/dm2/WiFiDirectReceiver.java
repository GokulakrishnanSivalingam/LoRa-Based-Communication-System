package com.example.dm2;

import android.content.*;
import android.net.NetworkInfo;
import android.net.wifi.p2p.*;

public class WiFiDirectReceiver extends BroadcastReceiver {
    WifiP2pManager manager;
    WifiP2pManager.Channel channel;
    MainActivity activity;

    public WiFiDirectReceiver(WifiP2pManager manager, WifiP2pManager.Channel channel, MainActivity activity) {
        this.manager = manager;
        this.channel = channel;
        this.activity = activity;
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();

        if (WifiP2pManager.WIFI_P2P_PEERS_CHANGED_ACTION.equals(action)) {
            manager.requestPeers(channel, peers -> {
                for (WifiP2pDevice device : peers.getDeviceList()) {
                    activity.log("📡 Found: " + device.deviceName);
                    activity.connectToPeer(device);
                    break;
                }
            });

        } else if (WifiP2pManager.WIFI_P2P_CONNECTION_CHANGED_ACTION.equals(action)) {
            NetworkInfo networkInfo = intent.getParcelableExtra(WifiP2pManager.EXTRA_NETWORK_INFO);
            if (networkInfo != null && networkInfo.isConnected()) {
                manager.requestConnectionInfo(channel, activity::setConnectionInfo);
            }
        }
    }
}
