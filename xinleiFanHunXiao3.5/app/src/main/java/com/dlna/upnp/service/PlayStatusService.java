package com.dlna.upnp.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.dlna.upnp.IDeviceListener;
import com.dlna.upnp.Intents;

/* loaded from: classes7.dex */
public class PlayStatusService {
    public static final int ERROR_ACTION = 165;
    public static final int GET_POSITION_INFO_ACTION = 165;
    public static final int PAUSE_ACTION = 162;
    public static final int PLAY_ACTION = 161;
    public static final int STOP_ACTION = 163;
    private static final String TAG = "PlayStatusService";
    public static final int TRANSITIONING_ACTION = 164;
    private IDeviceListener deviceListener;
    private Context mContext;
    private BroadcastReceiver mTransportStateBroadcastReceiver;

    public PlayStatusService(Context context) {
        this.mContext = context;
    }

    /* loaded from: classes7.dex */
    private class TransportStateBroadcastReceiver extends BroadcastReceiver {
        private TransportStateBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            Log.e(PlayStatusService.TAG, "Receive playback intent:" + action);
            if (Intents.ACTION_PLAYING.equals(action)) {
                if (PlayStatusService.this.deviceListener != null) {
                    PlayStatusService.this.deviceListener.onPlaying();
                }
            } else if (Intents.ACTION_PAUSED_PLAYBACK.equals(action)) {
                if (PlayStatusService.this.deviceListener != null) {
                    PlayStatusService.this.deviceListener.onPause();
                }
            } else if (Intents.ACTION_STOPPED.equals(action)) {
                if (PlayStatusService.this.deviceListener != null) {
                    PlayStatusService.this.deviceListener.onStop(11);
                }
            } else if (Intents.ACTION_TRANSITIONING.equals(action) && PlayStatusService.this.deviceListener != null) {
                PlayStatusService.this.deviceListener.playLoading();
            }
        }
    }

    public void registerReceivers() {
        this.mTransportStateBroadcastReceiver = new TransportStateBroadcastReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(Intents.ACTION_PLAYING);
        intentFilter.addAction(Intents.ACTION_PAUSED_PLAYBACK);
        intentFilter.addAction(Intents.ACTION_STOPPED);
        intentFilter.addAction(Intents.ACTION_TRANSITIONING);
        this.mContext.registerReceiver(this.mTransportStateBroadcastReceiver, intentFilter);
    }

    public void unregister() {
        this.mContext.unregisterReceiver(this.mTransportStateBroadcastReceiver);
    }

    public void setDeviceListener(IDeviceListener iDeviceListener) {
        this.deviceListener = iDeviceListener;
    }
}
