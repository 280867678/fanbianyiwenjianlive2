package com.slzhibo.library.utils;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import android.bluetooth.BluetoothProfile.ServiceListener;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.text.TextUtils;
import android.util.Log;

public class BluetoothHeadsetUtils {
    private static final String TAG = "BluetoothHeadsetUtils";
    private AudioManager mAudioManager;
    private BluetoothAdapter mBluetoothAdapter;
    private BluetoothHeadset mBluetoothHeadset;
    private Context mContext;
    private BroadcastReceiver mHeadsetBroadcastReceiver = new BroadcastReceiver() {
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                context = intent.getAction();
                boolean equals = TextUtils.equals(context, "android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
                String str = "android.bluetooth.profile.extra.STATE";
                String str2 = BluetoothHeadsetUtils.TAG;
                if (equals) {
                    intent = intent.getIntExtra(str, 0);
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Action = ");
                    stringBuilder.append(context);
                    stringBuilder.append(" State = ");
                    stringBuilder.append(intent);
                    Log.d(str2, stringBuilder.toString());
                    if (intent == 2) {
                        Log.d(str2, "Headset connected");
                        if (BluetoothHeadsetUtils.this.mBluetoothHeadset != null) {
                            BluetoothHeadsetUtils.this.startBluetoothSco();
                        } else {
                            BluetoothHeadsetUtils.this.mBluetoothAdapter.getProfileProxy(BluetoothHeadsetUtils.this.mContext, BluetoothHeadsetUtils.this.mHeadsetProfileListener, 1);
                        }
                    } else if (intent == null) {
                        Log.d(str2, "Headset disconnected");
                        if (BluetoothHeadsetUtils.this.mBluetoothHeadset != null) {
                            BluetoothHeadsetUtils.this.stopBluetoothSco();
                        }
                    }
                } else if (TextUtils.equals(context, "android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED") != null) {
                    intent = intent.getIntExtra(str, 10);
                    if (intent == 12) {
                        Log.d(str2, "Headset audio connected");
                        BluetoothHeadsetUtils.this.mIsOnHeadsetSco = true;
                    } else if (intent == 10) {
                        Log.d(str2, "Headset audio disconnected");
                        BluetoothHeadsetUtils.this.mIsOnHeadsetSco = false;
                    }
                }
            }
        }
    };
    private ServiceListener mHeadsetProfileListener = new ServiceListener() {
        public void onServiceDisconnected(int i) {
            Log.d(BluetoothHeadsetUtils.TAG, "Profile listener onServiceDisconnected");
            if (BluetoothHeadsetUtils.this.mBluetoothHeadset != 0) {
                BluetoothHeadsetUtils.this.stopBluetoothSco();
            }
        }

        public void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
            Log.d(BluetoothHeadsetUtils.TAG, "Profile listener onServiceConnected");
            BluetoothHeadsetUtils.this.mBluetoothHeadset = (BluetoothHeadset) bluetoothProfile;
            if (BluetoothHeadsetUtils.this.mBluetoothHeadset.getConnectedDevices().size() > 0) {
                BluetoothHeadsetUtils.this.startBluetoothSco();
            }
        }
    };
    private boolean mIsOnHeadsetSco;
    private boolean mIsStarted;

    public BluetoothHeadsetUtils(Context context) {
        this.mContext = context;
        this.mBluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        this.mAudioManager = (AudioManager) this.mContext.getSystemService("audio");
    }

    public void start() {
        if (!(this.mIsStarted || this.mBluetoothAdapter == null)) {
            if (this.mAudioManager.isBluetoothScoAvailableOffCall()) {
                this.mContext.registerReceiver(this.mHeadsetBroadcastReceiver, new IntentFilter("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED"));
                this.mContext.registerReceiver(this.mHeadsetBroadcastReceiver, new IntentFilter("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED"));
                if (this.mBluetoothAdapter.isEnabled()) {
                    this.mBluetoothAdapter.getProfileProxy(this.mContext, this.mHeadsetProfileListener, 1);
                }
                this.mIsStarted = true;
            }
        }
    }

    public void stop() {
        if (this.mIsStarted) {
            if (this.mBluetoothHeadset != null) {
                stopBluetoothSco();
                this.mBluetoothAdapter.closeProfileProxy(1, this.mBluetoothHeadset);
                this.mBluetoothHeadset = null;
            }
            this.mContext.unregisterReceiver(this.mHeadsetBroadcastReceiver);
            this.mIsStarted = false;
        }
    }

    public boolean isOnHeadsetSco() {
        return this.mIsOnHeadsetSco;
    }

    private void startBluetoothSco() {
        this.mAudioManager.setMode(3);
        this.mAudioManager.startBluetoothSco();
        this.mAudioManager.setBluetoothScoOn(true);
    }

    private void stopBluetoothSco() {
        this.mAudioManager.setMode(0);
        this.mAudioManager.stopBluetoothSco();
        this.mAudioManager.setBluetoothScoOn(false);
    }
}
