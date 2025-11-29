package io.agora.rtc.internal;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes2.dex */
public class AudioRoutingController {
    public static final int BLUETOOTH_SCO_TIMEOUT_MS = 4000;
    public static final int BT_SCO_STATE_CONNECTED = 1;
    public static final int BT_SCO_STATE_CONNECTING = 0;
    public static final int BT_SCO_STATE_DISCONNECTED = 3;
    public static final int BT_SCO_STATE_DISCONNECTING = 2;
    public static final int CMD_FORCE_BT_SCO_OFF = 16;
    public static final int CMD_FORCE_TO_SPEAKER = 11;
    public static final int CMD_MUTE_VIDEO_ALL = 14;
    public static final int CMD_MUTE_VIDEO_LOCAL = 12;
    public static final int CMD_MUTE_VIDEO_REMOTES = 13;
    public static final int CMD_SET_DEFAULT_ROUTING = 10;
    public static final int CMD_START_BT_SCO = 15;
    public static final int ERROR = 4;
    public static final int EVT_BT_HEADSET = 2;
    public static final int EVT_BT_SCO = 3;
    public static final int EVT_CHANNEL_PROFILE = 20;
    public static final int EVT_ENGINE_ROLE_CHANGED = 21;
    public static final int EVT_HEADSET = 1;
    public static final int EVT_PHONE_STATE_CHANGED = 22;
    public static final int EVT_USING_COMM_PARAMETERS = 112;
    public static final int EVT_USING_NORM_PARAMETERS = 113;
    public static final int MAX_SCO_CONNECT_ATTEMPS = 5;
    public static final int OFF = 0;
    public static final int ON = 1;
    public static final int START = 1;
    public static final int STOP = 2;
    public static final String TAG = "AudioRoute";
    public static final int UNINIT = 0;
    public static final int UNSET = -1;
    public BluetoothAdapter mBTAdapter;
    public BluetoothHeadset mBTHeadset;
    public BluetoothProfile.ServiceListener mBTHeadsetListener;
    public BTHeadsetBroadcastReceiver mBTHeadsetReceiver;
    public WeakReference<Context> mContext;
    public EventHandler mEventHandler;
    public HeadsetBroadcastReceiver mHeadsetReceiver;
    public WeakReference<AudioRoutingListener> mListener;
    public int mScoConnectionAttemps;
    public ControllerState mState;
    public boolean mIsWiredHeadsetPlugged = false;
    public int mHeadsetType = -1;
    public boolean mIsBTHeadsetPlugged = false;
    public int mForceSpeakerphone = -1;
    public int mCurrentRouting = -1;
    public int mDefaultRouting = -1;
    public int mOriginRouting = -1;
    public int mChannelProfile = 1;
    public boolean mVideoDisabled = true;
    public boolean mMuteLocal = false;
    public boolean mMuteRemotes = false;
    public int mEngineRole = -1;
    public boolean mPhoneInCall = false;
    public int mSpeakerCommVolume = -1;
    public boolean mBTHeadSetProperlySeted = false;
    public int mBtScoState = 3;
    public boolean mIsBTScoStarted = false;
    public int dynamic_timeout = 4000;
    public int mLastNotifiedRouting = -1;
    public ControllerStopState mStopState = null;
    public ControllerStartState mStartState = null;
    public ControllerErrorState mErrorState = null;
    public int mNotifiedRouting = -1;
    public boolean mUsingCommParameters = false;
    public final Runnable bluetoothTimeoutRunnable = new Runnable() { // from class: io.agora.rtc.internal.AudioRoutingController.1
        @Override // java.lang.Runnable
        public void run() {
            AudioRoutingController.this.bluetoothTimeout();
        }
    };

    /* loaded from: classes2.dex */
    public class BTHeadsetBroadcastReceiver extends BroadcastReceiver {
        public boolean isRegistered;

        public BTHeadsetBroadcastReceiver() {
            this.isRegistered = false;
        }

        public boolean getRegistered() {
            return this.isRegistered;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            try {
                if (action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                    int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -99);
                    int intExtra2 = intent.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", -99);
                    Logging.d(AudioRoutingController.TAG, "BT ACTION_CONNECTION_STATE_CHANGED prev " + intExtra2 + ", " + intExtra);
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    if (intExtra == 0) {
                        Logging.i(AudioRoutingController.TAG, "Bluetooth device " + bluetoothDevice + " disconnected");
                        AudioRoutingController.this.sendEvent(2, 0);
                    } else if (intExtra == 1) {
                        Logging.i(AudioRoutingController.TAG, "Bluetooth device " + bluetoothDevice + " connecting");
                    } else if (intExtra != 2) {
                        if (intExtra != 3) {
                            Logging.i(AudioRoutingController.TAG, "Bluetooth device " + bluetoothDevice + " unknown event, state=" + intExtra);
                        } else {
                            Logging.i(AudioRoutingController.TAG, "Bluetooth device " + bluetoothDevice + " disconnecting");
                            AudioRoutingController.this.mIsBTHeadsetPlugged = false;
                        }
                    } else if (bluetoothDevice != null && (bluetoothDevice.getBluetoothClass().hasService(2097152) || bluetoothDevice.getBluetoothClass().hasService(4194304))) {
                        Logging.i(AudioRoutingController.TAG, "Bluetooth device " + bluetoothDevice + " connected");
                        AudioRoutingController.this.mScoConnectionAttemps = 0;
                        AudioRoutingController.this.sendEvent(2, 1);
                    }
                } else if (action.equals("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED")) {
                    int intExtra3 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -99);
                    int intExtra4 = intent.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", -99);
                    Logging.d(AudioRoutingController.TAG, "BT ACTION_AUDIO_STATE_CHANGED prev " + intExtra4 + ", " + intExtra3);
                    BluetoothDevice bluetoothDevice2 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    switch (intExtra3) {
                        case 10:
                            Logging.i(AudioRoutingController.TAG, "Bluetooth audio device " + bluetoothDevice2 + " disconnected");
                            break;
                        case 11:
                            Logging.i(AudioRoutingController.TAG, "Bluetooth audio device " + bluetoothDevice2 + " connecting");
                            break;
                        case 12:
                            Logging.i(AudioRoutingController.TAG, "Bluetooth audio device " + bluetoothDevice2 + " connected");
                            break;
                        default:
                            Logging.i(AudioRoutingController.TAG, "Bluetooth audio device " + bluetoothDevice2 + " event, state=" + intExtra3);
                            break;
                    }
                } else if (action.equals("android.media.ACTION_SCO_AUDIO_STATE_UPDATED")) {
                    int intExtra5 = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -99);
                    int intExtra6 = intent.getIntExtra("android.media.extra.SCO_AUDIO_PREVIOUS_STATE", -99);
                    Logging.d(AudioRoutingController.TAG, "BT ACTION_SCO_AUDIO_STATE_UPDATED prev " + intExtra6 + ", " + intExtra5);
                    if (intExtra5 == -1) {
                        Logging.i(AudioRoutingController.TAG, "Bluetooth SCO device error");
                    } else if (intExtra5 == 0) {
                        Logging.i(AudioRoutingController.TAG, "Bluetooth SCO device disconnected");
                        AudioRoutingController.this.sendEvent(3, 0);
                    } else if (intExtra5 != 1) {
                        if (intExtra5 != 2) {
                            Logging.i(AudioRoutingController.TAG, "Bluetooth SCO device unknown event, state=" + intExtra5);
                        } else {
                            Logging.i(AudioRoutingController.TAG, "Bluetooth SCO device connecting");
                        }
                    } else if (AudioRoutingController.this.mBTAdapter.getProfileConnectionState(1) == 2) {
                        Logging.i(AudioRoutingController.TAG, "Bluetooth SCO device connected");
                        AudioRoutingController.this.cancelTimer();
                        AudioRoutingController.this.sendEvent(3, 1);
                    }
                } else if (action.equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                    int intExtra7 = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -99);
                    int intExtra8 = intent.getIntExtra("android.bluetooth.adapter.extra.PREVIOUS_STATE", -99);
                    Logging.d(AudioRoutingController.TAG, "BluetoothAdapter.ACTION_STATE_CHANGED prev " + intExtra8 + ", " + intExtra7);
                    if (intExtra7 == 10) {
                        AudioRoutingController.this.sendEvent(2, 0);
                    } else if (intExtra7 == 12 && (AudioRoutingController.this.mBTAdapter.getProfileConnectionState(2) == 2 || AudioRoutingController.this.mBTAdapter.getProfileConnectionState(1) == 2)) {
                        AudioRoutingController.this.sendEvent(2, 1);
                    }
                }
            } catch (Exception e2) {
                Logging.e(AudioRoutingController.TAG, "BT broadcast receiver onReceive fail ", e2);
            }
        }

        public void setRegistered(boolean z) {
            this.isRegistered = z;
        }
    }

    /* loaded from: classes2.dex */
    public abstract class ControllerBaseState implements ControllerState {
        public ControllerBaseState() {
        }

        @Override // io.agora.rtc.internal.AudioRoutingController.ControllerState
        public int getState() {
            return 0;
        }

        @Override // io.agora.rtc.internal.AudioRoutingController.ControllerState
        public void onEvent(int i2, int i3) {
            boolean z = false;
            if (i2 == 1) {
                AudioRoutingController.this.mHeadsetType = i3;
                AudioRoutingController audioRoutingController = AudioRoutingController.this;
                if (i3 >= 0) {
                    z = true;
                }
                audioRoutingController.mIsWiredHeadsetPlugged = z;
            } else if (i2 == 2) {
                AudioRoutingController audioRoutingController2 = AudioRoutingController.this;
                if (i3 == 1) {
                    z = true;
                }
                audioRoutingController2.mIsBTHeadsetPlugged = z;
            } else if (i2 == 21) {
                AudioRoutingController.this.mEngineRole = i3;
            } else if (i2 != 22) {
                if (i2 == 112) {
                    AudioRoutingController.this.mUsingCommParameters = true;
                } else if (i2 != 113) {
                    switch (i2) {
                        case 12:
                            AudioRoutingController audioRoutingController3 = AudioRoutingController.this;
                            if (i3 > 0) {
                                z = true;
                            }
                            audioRoutingController3.mMuteLocal = z;
                            return;
                        case 13:
                            AudioRoutingController audioRoutingController4 = AudioRoutingController.this;
                            if (i3 > 0) {
                                z = true;
                            }
                            audioRoutingController4.mMuteRemotes = z;
                            return;
                        case 14:
                            AudioRoutingController audioRoutingController5 = AudioRoutingController.this;
                            if (i3 > 0) {
                                z = true;
                            }
                            audioRoutingController5.mVideoDisabled = z;
                            return;
                        default:
                            return;
                    }
                }
                AudioRoutingController.this.mUsingCommParameters = false;
            } else {
                AudioRoutingController audioRoutingController6 = AudioRoutingController.this;
                if (i3 > 0) {
                    z = true;
                }
                audioRoutingController6.mPhoneInCall = z;
            }
        }

        @Override // io.agora.rtc.internal.AudioRoutingController.ControllerState
        public void reset() {
            AudioRoutingController.this.resetAudioRouting();
        }

        @Override // io.agora.rtc.internal.AudioRoutingController.ControllerState
        public void setState(int i2) {
            if (i2 == getState()) {
                Logging.i(AudioRoutingController.TAG, "setState: state not changed!");
                return;
            }
            AudioRoutingController audioRoutingController = AudioRoutingController.this;
            audioRoutingController.mState = audioRoutingController.changeState(i2);
        }
    }

    /* loaded from: classes2.dex */
    public class ControllerErrorState extends ControllerBaseState {
        public ControllerErrorState() {
            super();
        }

        @Override // io.agora.rtc.internal.AudioRoutingController.ControllerBaseState, io.agora.rtc.internal.AudioRoutingController.ControllerState
        public int getState() {
            return 4;
        }
    }

    /* loaded from: classes2.dex */
    public class ControllerStartState extends ControllerBaseState {
        public ControllerStartState() {
            super();
            if (AudioRoutingController.this.mDefaultRouting == -1) {
                if (AudioRoutingController.this.mChannelProfile != 0 || !AudioRoutingController.this.isAudioOnly()) {
                    AudioRoutingController.this.mDefaultRouting = 3;
                } else {
                    AudioRoutingController.this.mDefaultRouting = 1;
                }
            }
            AudioRoutingController.this.resetAudioRouting();
            Logging.i(AudioRoutingController.TAG, "Monitor start: default routing: " + AudioRoutingController.this.getAudioRouteDesc(AudioRoutingController.this.mDefaultRouting) + ", current routing: " + AudioRoutingController.this.getAudioRouteDesc(AudioRoutingController.this.mCurrentRouting));
        }

        @Override // io.agora.rtc.internal.AudioRoutingController.ControllerBaseState, io.agora.rtc.internal.AudioRoutingController.ControllerState
        public int getState() {
            return 1;
        }

        @Override // io.agora.rtc.internal.AudioRoutingController.ControllerBaseState, io.agora.rtc.internal.AudioRoutingController.ControllerState
        public void onEvent(int i2, int i3) {
            Logging.d(AudioRoutingController.TAG, "StartState: onEvent: " + i2 + ", info: " + i3);
            AudioManager audioManager = AudioRoutingController.this.getAudioManager();
            boolean z = false;
            if (i2 != 1) {
                int i4 = 2;
                if (i2 == 2) {
                    if (i3 == 0) {
                        boolean unused = AudioRoutingController.this.mIsBTHeadsetPlugged;
                    }
                    AudioRoutingController.this.mBTHeadSetProperlySeted = false;
                    AudioRoutingController.this.mIsBTHeadsetPlugged = i3 == 1;
                    if (!AudioRoutingController.this.mPhoneInCall) {
                        Logging.d(AudioRoutingController.TAG, "BT HEADSET EVENT  " + i3 + " mIsBTHeadsetPlugged " + AudioRoutingController.this.mIsBTHeadsetPlugged);
                        if (AudioRoutingController.this.mIsBTHeadsetPlugged) {
                            AudioRoutingController.this.doSetAudioOutputRouting(5);
                        } else if (AudioRoutingController.this.mForceSpeakerphone == 1) {
                            AudioRoutingController.this.doSetAudioOutputRouting(3);
                        } else if (AudioRoutingController.this.mForceSpeakerphone == 0) {
                            if (AudioRoutingController.this.mIsWiredHeadsetPlugged) {
                                AudioRoutingController.this.doSetAudioOutputRouting(0);
                            } else {
                                AudioRoutingController.this.doSetAudioOutputRouting(1);
                            }
                        } else if (AudioRoutingController.this.mIsWiredHeadsetPlugged) {
                            AudioRoutingController.this.doSetAudioOutputRouting(0);
                        } else {
                            AudioRoutingController audioRoutingController = AudioRoutingController.this;
                            audioRoutingController.doSetAudioOutputRouting(audioRoutingController.mOriginRouting);
                        }
                    }
                } else if (i2 == 3) {
                    AudioRoutingController audioRoutingController2 = AudioRoutingController.this;
                    if (i3 == 1) {
                        i4 = 1;
                    }
                    audioRoutingController2.mBtScoState = i4;
                    if (!AudioRoutingController.this.mPhoneInCall) {
                        AudioRoutingController audioRoutingController3 = AudioRoutingController.this;
                        if (i3 == 1) {
                            z = true;
                        }
                        audioRoutingController3.checkBtScoState(z);
                        if (i3 == 0) {
                            AudioRoutingController.this.resetAudioRouting();
                        }
                    }
                } else if (i2 != 11) {
                    if (i2 == 16) {
                        AudioManager audioManager2 = AudioRoutingController.this.getAudioManager();
                        if (i3 == 0) {
                            if (audioManager2.isBluetoothScoOn()) {
                                AudioRoutingController.this.doStopBTSco(audioManager2);
                            }
                        } else if (audioManager2.isBluetoothA2dpOn()) {
                            AudioRoutingController.this.doStartBTSco(audioManager2);
                        }
                    } else if (i2 == 21) {
                        AudioRoutingController.this.mEngineRole = i3;
                        if (!AudioRoutingController.this.mPhoneInCall) {
                            AudioRoutingController audioRoutingController4 = AudioRoutingController.this;
                            audioRoutingController4.updateBluetoothSco(audioRoutingController4.mCurrentRouting);
                        }
                    } else if (i2 == 22) {
                        Logging.i(AudioRoutingController.TAG, "phone state changed: " + i3);
                        AudioRoutingController audioRoutingController5 = AudioRoutingController.this;
                        if (i3 > 0) {
                            z = true;
                        }
                        audioRoutingController5.mPhoneInCall = z;
                        if (i3 == 0) {
                            AudioRoutingController.this.resetAudioRouting();
                        } else {
                            AudioRoutingController.this.mCurrentRouting = -1;
                        }
                    } else if (i2 != 112) {
                        if (i2 != 113) {
                            super.onEvent(i2, i3);
                            return;
                        }
                        if (!AudioRoutingController.this.mUsingCommParameters) {
                            boolean unused2 = AudioRoutingController.this.mBTHeadSetProperlySeted;
                        }
                        AudioRoutingController.this.mBTHeadSetProperlySeted = true;
                        AudioRoutingController.this.mUsingCommParameters = false;
                        if (audioManager.isBluetoothScoOn()) {
                            AudioRoutingController.this.cancelTimer();
                            AudioRoutingController.this.doStopBTSco(audioManager);
                        }
                    } else if (!AudioRoutingController.this.mUsingCommParameters || !AudioRoutingController.this.mBTHeadSetProperlySeted) {
                        AudioRoutingController.this.mUsingCommParameters = true;
                        Logging.d(AudioRoutingController.TAG, "BT HEADSET EVENT  " + i3 + " mIsBTHeadsetPlugged " + AudioRoutingController.this.mIsBTHeadsetPlugged);
                        AudioRoutingController.this.mBTHeadSetProperlySeted = true;
                        if (AudioRoutingController.this.mNotifiedRouting == 5) {
                            if (AudioRoutingController.this.mIsBTHeadsetPlugged) {
                                AudioRoutingController.this.startTimer();
                                AudioRoutingController.this.mIsBTScoStarted = true;
                                AudioRoutingController.this.doStartBTSco(audioManager);
                                return;
                            }
                            AudioRoutingController.this.mIsBTScoStarted = false;
                            AudioRoutingController.this.resetAudioRouting();
                        }
                    }
                } else if (!AudioRoutingController.this.mIsBTHeadsetPlugged && !AudioRoutingController.this.mIsWiredHeadsetPlugged) {
                    if (!AudioRoutingController.this.mPhoneInCall) {
                        if (i3 == 1) {
                            AudioRoutingController.this.doSetAudioOutputRouting(3);
                        } else if (i3 == 0) {
                            AudioRoutingController.this.doSetAudioOutputRouting(1);
                        } else {
                            AudioRoutingController.this.resetAudioRouting();
                        }
                    }
                    AudioRoutingController audioRoutingController6 = AudioRoutingController.this;
                    audioRoutingController6.mOriginRouting = audioRoutingController6.mCurrentRouting;
                }
            } else {
                AudioRoutingController.this.mHeadsetType = i3;
                AudioRoutingController audioRoutingController7 = AudioRoutingController.this;
                if (i3 >= 0) {
                    z = true;
                }
                audioRoutingController7.mIsWiredHeadsetPlugged = z;
                if (!AudioRoutingController.this.mPhoneInCall) {
                    if (AudioRoutingController.this.mIsWiredHeadsetPlugged && AudioRoutingController.this.mCurrentRouting != i3) {
                        AudioRoutingController audioRoutingController8 = AudioRoutingController.this;
                        audioRoutingController8.mOriginRouting = audioRoutingController8.mCurrentRouting;
                        if (AudioRoutingController.this.mIsBTHeadsetPlugged) {
                            AudioRoutingController.this.cancelTimer();
                            AudioRoutingController.this.stopBtSco();
                        }
                        AudioRoutingController.this.doSetAudioOutputRouting(i3);
                    } else if (AudioRoutingController.this.mIsBTHeadsetPlugged) {
                        AudioRoutingController.this.notifyAudioRoutingChanged(5);
                    } else {
                        AudioRoutingController.this.resetAudioRouting();
                    }
                }
            }
        }

        @Override // io.agora.rtc.internal.AudioRoutingController.ControllerBaseState, io.agora.rtc.internal.AudioRoutingController.ControllerState
        public void reset() {
            if (AudioRoutingController.this.mDefaultRouting == -1) {
                if (AudioRoutingController.this.mChannelProfile != 0 || !AudioRoutingController.this.isAudioOnly()) {
                    AudioRoutingController.this.mDefaultRouting = 3;
                } else {
                    AudioRoutingController.this.mDefaultRouting = 1;
                }
            }
            AudioRoutingController audioRoutingController = AudioRoutingController.this;
            audioRoutingController.mOriginRouting = audioRoutingController.mDefaultRouting;
            AudioRoutingController.this.resetAudioRouting();
            StringBuilder sb = new StringBuilder();
            sb.append("Monitor reset: default routing: ");
            AudioRoutingController audioRoutingController2 = AudioRoutingController.this;
            sb.append(audioRoutingController2.getAudioRouteDesc(audioRoutingController2.mDefaultRouting));
            sb.append(", current routing: ");
            AudioRoutingController audioRoutingController3 = AudioRoutingController.this;
            sb.append(audioRoutingController3.getAudioRouteDesc(audioRoutingController3.mCurrentRouting));
            Logging.i(AudioRoutingController.TAG, sb.toString());
        }
    }

    /* loaded from: classes2.dex */
    public interface ControllerState {
        int getState();

        void onEvent(int i2, int i3);

        void reset();

        void setState(int i2);
    }

    /* loaded from: classes2.dex */
    public class ControllerStopState extends ControllerBaseState {
        public ControllerStopState() {
            super();
            AudioRoutingController.this.cancelTimer();
            if (AudioRoutingController.this.mIsBTScoStarted) {
                AudioRoutingController.this.mIsBTScoStarted = false;
                AudioRoutingController.this.stopBtSco();
            }
            AudioRoutingController.this.mForceSpeakerphone = -1;
            AudioRoutingController.this.mCurrentRouting = -1;
            AudioRoutingController.this.mDefaultRouting = -1;
            AudioRoutingController.this.mScoConnectionAttemps = 0;
            Logging.i(AudioRoutingController.TAG, "Monitor stopped");
        }

        @Override // io.agora.rtc.internal.AudioRoutingController.ControllerBaseState, io.agora.rtc.internal.AudioRoutingController.ControllerState
        public int getState() {
            return 2;
        }

        @Override // io.agora.rtc.internal.AudioRoutingController.ControllerBaseState, io.agora.rtc.internal.AudioRoutingController.ControllerState
        public void onEvent(int i2, int i3) {
            Logging.d(AudioRoutingController.TAG, "StopState: onEvent: " + i2 + ", info: " + i3);
            try {
                AudioManager audioManager = AudioRoutingController.this.getAudioManager();
                if (i2 != 11) {
                    super.onEvent(i2, i3);
                } else {
                    audioManager.setSpeakerphoneOn(i3 == 1);
                    AudioRoutingController.this.mCurrentRouting = i3 == 1 ? 3 : -1;
                    AudioRoutingController.this.mForceSpeakerphone = i3;
                    AudioRoutingController.this.notifyAudioRoutingChanged(AudioRoutingController.this.queryCurrentAudioRouting());
                }
            } catch (Exception e2) {
                Logging.e(AudioRoutingController.TAG, "onEvent: Exception ", e2);
            }
        }

        @Override // io.agora.rtc.internal.AudioRoutingController.ControllerBaseState, io.agora.rtc.internal.AudioRoutingController.ControllerState
        public void reset() {
            Logging.i(AudioRoutingController.TAG, "Monitor stop state, reset");
            AudioRoutingController.this.mBTHeadSetProperlySeted = false;
            AudioRoutingController.this.cancelTimer();
            if (AudioRoutingController.this.mIsBTScoStarted || AudioRoutingController.this.getAudioManager().isBluetoothScoOn()) {
                AudioRoutingController.this.mIsBTScoStarted = false;
                AudioRoutingController.this.stopBtSco();
            }
            AudioRoutingController.this.mForceSpeakerphone = -1;
            AudioRoutingController.this.mCurrentRouting = -1;
            AudioRoutingController.this.mDefaultRouting = -1;
            AudioRoutingController.this.mScoConnectionAttemps = 0;
            Logging.i(AudioRoutingController.TAG, "Monitor stopped");
        }
    }

    /* loaded from: classes2.dex */
    public class EventHandler extends Handler {
        public EventHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            AudioRoutingController.this.mState.onEvent(message.what, message.arg1);
        }
    }

    /* loaded from: classes2.dex */
    public class HeadsetBroadcastReceiver extends BroadcastReceiver {
        public boolean isRegistered;

        public HeadsetBroadcastReceiver() {
            this.isRegistered = false;
        }

        public boolean getRegistered() {
            return this.isRegistered;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equalsIgnoreCase("android.intent.action.HEADSET_PLUG") && intent.hasExtra("state")) {
                int intExtra = intent.getIntExtra("state", -1);
                if (intExtra == 1) {
                    if (intent.getIntExtra("microphone", -1) == 1) {
                        Logging.i(AudioRoutingController.TAG, "Headset w/ mic connected");
                        AudioRoutingController.this.sendEvent(1, 0);
                        return;
                    }
                    Logging.i(AudioRoutingController.TAG, "Headset w/o mic connected");
                    AudioRoutingController.this.sendEvent(1, 2);
                } else if (intExtra == 0) {
                    Logging.i(AudioRoutingController.TAG, "Headset disconnected");
                    AudioRoutingController.this.sendEvent(1, -1);
                } else {
                    Logging.i(AudioRoutingController.TAG, "Headset unknown event detected, state=" + intExtra);
                }
            }
        }

        public void setRegistered(boolean z) {
            this.isRegistered = z;
        }
    }

    public AudioRoutingController(Context context, AudioRoutingListener audioRoutingListener) {
        this.mContext = new WeakReference<>(context);
        this.mListener = new WeakReference<>(audioRoutingListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void bluetoothTimeout() {
        /*
            Method dump skipped, instructions count: 303
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.AudioRoutingController.bluetoothTimeout():void");
    }

    private String btStateAsString(int i2) {
        if (i2 == 0) {
            return "SCO_CONNECTING";
        }
        if (i2 == 1) {
            return "SCO_CONNECTED";
        }
        if (i2 == 2) {
            return "SCO_DISCONNECTING";
        }
        if (i2 == 3) {
            return "SCO_DISCONNECTED";
        }
        return "Unknown " + i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelTimer() {
        Logging.d(TAG, "cancel bluetooth timer");
        this.mEventHandler.removeCallbacks(this.bluetoothTimeoutRunnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ControllerState changeState(int i2) {
        if (i2 == 2) {
            if (this.mStopState == null) {
                this.mStopState = new ControllerStopState();
            }
            ControllerStopState controllerStopState = this.mStopState;
            if (controllerStopState != null) {
                controllerStopState.reset();
            }
            return this.mStopState;
        } else if (i2 == 1) {
            if (this.mStartState == null) {
                this.mStartState = new ControllerStartState();
            }
            ControllerStartState controllerStartState = this.mStartState;
            if (controllerStartState != null) {
                controllerStartState.reset();
            }
            return this.mStartState;
        } else {
            if (this.mErrorState == null) {
                this.mErrorState = new ControllerErrorState();
            }
            ControllerErrorState controllerErrorState = this.mErrorState;
            if (controllerErrorState != null) {
                controllerErrorState.reset();
            }
            return this.mErrorState;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkBtScoState(boolean z) {
        this.mScoConnectionAttemps = 0;
    }

    private void clearBTResource() {
        BluetoothAdapter bluetoothAdapter = this.mBTAdapter;
        if (bluetoothAdapter != null) {
            bluetoothAdapter.closeProfileProxy(1, this.mBTHeadset);
            this.mBTAdapter = null;
        }
        if (this.mBTHeadsetListener != null) {
            this.mBTHeadsetListener = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int doSetAudioOutputRouting(int i2) {
        Logging.i(TAG, "set audio output routing from " + getAudioRouteDesc(this.mCurrentRouting) + " to " + getAudioRouteDesc(i2));
        try {
            AudioManager audioManager = getAudioManager();
            if (i2 != 5) {
                audioManager.setSpeakerphoneOn(false);
                audioManager.setSpeakerphoneOn(i2 == 3);
            }
            if (queryCurrentAudioRouting() != i2) {
                int queryCurrentAudioRouting = queryCurrentAudioRouting();
                Logging.i(TAG, "different audio routing from target " + i2 + ", actual routing: " + queryCurrentAudioRouting + "[" + getAudioRouteDesc(queryCurrentAudioRouting) + "]");
            }
            updateBluetoothSco(i2);
            this.mCurrentRouting = i2;
            this.mNotifiedRouting = i2;
            notifyAudioRoutingChanged(i2);
            Logging.i(TAG, "audio routing changed to " + getAudioRouteDesc(this.mCurrentRouting));
        } catch (Exception e2) {
            Logging.e(TAG, "set audio output routing failed:", e2);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doStartBTSco(AudioManager audioManager) {
        try {
            int mode = audioManager.getMode();
            Logging.i(TAG, "doStartBTSco " + Build.VERSION.SDK_INT + " sco on: " + audioManager.isBluetoothScoOn() + ConstantUtils.PLACEHOLDER_STR_ONE + mode + "[" + modeAsString(mode) + "]");
            if (Build.VERSION.SDK_INT < 22) {
                audioManager.setStreamMute(0, true);
            }
            audioManager.setBluetoothScoOn(false);
            audioManager.stopBluetoothSco();
            audioManager.startBluetoothSco();
            audioManager.setBluetoothScoOn(true);
            if (this.mBTHeadset != null) {
                try {
                    this.mBTHeadset.getClass().getMethod("connectAudio", new Class[0]).invoke(this.mBTHeadset, new Object[0]);
                } catch (IllegalAccessException e2) {
                    e2.printStackTrace();
                } catch (NoSuchMethodException e3) {
                    e3.printStackTrace();
                } catch (InvocationTargetException e4) {
                    e4.printStackTrace();
                }
            }
        } catch (Exception e5) {
            Logging.e(TAG, "doStartBTSco fail ", e5);
        }
        Logging.d(TAG, "doStartBTSco done sco on: " + audioManager.isBluetoothScoOn() + ConstantUtils.PLACEHOLDER_STR_ONE + audioManager.getMode() + "[" + modeAsString(audioManager.getMode()) + "]");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doStopBTSco(AudioManager audioManager) {
        Logging.i(TAG, "doStopBTSco " + Build.VERSION.SDK_INT + " sco on: " + audioManager.isBluetoothScoOn());
        audioManager.setBluetoothScoOn(false);
        audioManager.stopBluetoothSco();
        BluetoothHeadset bluetoothHeadset = this.mBTHeadset;
        if (bluetoothHeadset != null) {
            try {
                bluetoothHeadset.getClass().getMethod("disconnectAudio", new Class[0]).invoke(this.mBTHeadset, new Object[0]);
            } catch (IllegalAccessException e2) {
                e2.printStackTrace();
            } catch (NoSuchMethodException e3) {
                e3.printStackTrace();
            } catch (InvocationTargetException e4) {
                e4.printStackTrace();
            }
        }
        int i2 = Build.VERSION.SDK_INT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AudioManager getAudioManager() {
        Context context = this.mContext.get();
        if (context == null) {
            return null;
        }
        return (AudioManager) context.getSystemService("audio");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getAudioRouteDesc(int i2) {
        switch (i2) {
            case -1:
                return "Default";
            case 0:
                return "Headset";
            case 1:
                return "Earpiece";
            case 2:
                return "HeadsetOnly";
            case 3:
                return "Speakerphone";
            case 4:
                return "Loudspeaker";
            case 5:
                return "HeadsetBluetooth";
            default:
                return "Unknown";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isAudioOnly() {
        return this.mVideoDisabled || (this.mMuteLocal && this.mMuteRemotes);
    }

    private String modeAsString(int i2) {
        if (i2 == 0) {
            return "MODE_NORMAL";
        }
        if (i2 == 1) {
            return "MODE_RINGTONE";
        }
        if (i2 == 2) {
            return "MODE_IN_CALL";
        }
        if (i2 == 3) {
            return "MODE_IN_COMMUNICATION";
        }
        return "Unknown " + i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAudioRoutingChanged(int i2) {
        AudioRoutingListener audioRoutingListener = this.mListener.get();
        if (audioRoutingListener == null) {
            Logging.w(TAG, "failed to get audio routing listener");
        } else if (this.mLastNotifiedRouting != i2) {
            audioRoutingListener.onAudioRoutingChanged(i2);
            this.mLastNotifiedRouting = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int queryCurrentAudioRouting() {
        AudioManager audioManager = getAudioManager();
        if (this.mBTAdapter == null) {
            this.mBTAdapter = BluetoothAdapter.getDefaultAdapter();
        }
        try {
            if (audioManager.isSpeakerphoneOn()) {
                return 3;
            }
            if ((audioManager.isBluetoothScoOn() || audioManager.isBluetoothA2dpOn()) && this.mBTAdapter.isEnabled()) {
                return 5;
            }
            return audioManager.isWiredHeadsetOn() ? 0 : 1;
        } catch (Exception e2) {
            Logging.e(TAG, "fatal error @queryCurrentAudioRouting", e2);
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetAudioRouting() {
        int i2;
        Logging.i(TAG, "default routing: " + getAudioRouteDesc(this.mDefaultRouting) + " bluetooth " + this.mIsBTHeadsetPlugged + ", current routing: " + getAudioRouteDesc(this.mCurrentRouting) + ", actual system routing: " + getAudioRouteDesc(queryCurrentAudioRouting()));
        if (this.mForceSpeakerphone == 1) {
            Logging.i(TAG, "reset(force) audio routing, default routing: " + getAudioRouteDesc(this.mDefaultRouting) + ", current routing: " + getAudioRouteDesc(this.mCurrentRouting) + ", target routing: " + getAudioRouteDesc(3) + ", actual system routing:" + getAudioRouteDesc(queryCurrentAudioRouting()));
            if (this.mCurrentRouting != 3 || queryCurrentAudioRouting() != 3) {
                doSetAudioOutputRouting(3);
                return;
            }
            return;
        }
        int queryCurrentAudioRouting = queryCurrentAudioRouting();
        if (queryCurrentAudioRouting == 0 || queryCurrentAudioRouting == 2) {
            this.mIsWiredHeadsetPlugged = true;
        }
        if (this.mIsBTHeadsetPlugged) {
            i2 = 5;
        } else if (this.mIsWiredHeadsetPlugged) {
            i2 = this.mHeadsetType;
        } else {
            i2 = this.mOriginRouting;
        }
        Logging.i(TAG, "reset audio routing, default routing: " + getAudioRouteDesc(this.mDefaultRouting) + ", current routing: " + getAudioRouteDesc(this.mCurrentRouting) + ", target routing: " + getAudioRouteDesc(i2) + ", actual system routing: " + getAudioRouteDesc(queryCurrentAudioRouting()));
        if (this.mCurrentRouting != i2 || queryCurrentAudioRouting() != this.mCurrentRouting) {
            doSetAudioOutputRouting(i2);
        }
    }

    private void startBtSco() {
        AudioManager audioManager = getAudioManager();
        int mode = audioManager.getMode();
        Logging.i(TAG, "try to opening bt sco " + this.mScoConnectionAttemps + ConstantUtils.PLACEHOLDER_STR_ONE + mode + "[" + modeAsString(mode) + "] " + this.mBtScoState + "[" + btStateAsString(this.mBtScoState) + "] sco on: " + audioManager.isBluetoothScoOn());
        StringBuilder sb = new StringBuilder();
        sb.append("Off call sco support = ");
        sb.append(audioManager.isBluetoothScoAvailableOffCall());
        Logging.d(TAG, sb.toString());
        this.mBtScoState = 0;
        this.mScoConnectionAttemps = this.mScoConnectionAttemps + 1;
        doStartBTSco(audioManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startTimer() {
        this.dynamic_timeout += this.mScoConnectionAttemps * 4000;
        Logging.d(TAG, "start bluetooth timer " + this.dynamic_timeout);
        this.mEventHandler.postDelayed(this.bluetoothTimeoutRunnable, 4000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopBtSco() {
        AudioManager audioManager = getAudioManager();
        int mode = audioManager.getMode();
        Logging.i(TAG, "try to stopping bt sco " + mode + "[" + modeAsString(mode) + "] " + this.mBtScoState + "[" + btStateAsString(this.mBtScoState) + "] sco on: " + audioManager.isBluetoothScoOn());
        if (!audioManager.isBluetoothScoOn()) {
            this.mBtScoState = 3;
        } else {
            this.mBtScoState = 2;
        }
        doStopBTSco(audioManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int updateBluetoothSco(int i2) {
        Logging.d(TAG, "updateBluetoothSco sco started: " + this.mIsBTScoStarted + ", audio route target: " + i2 + "[" + getAudioRouteDesc(i2) + "] current: " + this.mCurrentRouting + "[" + getAudioRouteDesc(this.mCurrentRouting) + "], engine role: " + this.mEngineRole + "mUsing  " + this.mUsingCommParameters + " mBTHeadSetProperlySeted " + this.mBTHeadSetProperlySeted);
        if (i2 == 5) {
            this.mBTHeadSetProperlySeted = false;
        } else {
            this.mBTHeadSetProperlySeted = true;
        }
        this.mNotifiedRouting = i2;
        notifyAudioRoutingChanged(i2);
        return 0;
    }

    public void clearListenerNativeHandle() {
        Logging.d(TAG, "clearListenerNativeHandle");
        AudioRoutingListener audioRoutingListener = this.mListener.get();
        if (audioRoutingListener != null) {
            audioRoutingListener.onAudioRoutingDestroyed();
        } else {
            Logging.w(TAG, "failed to get audio routing listener");
        }
    }

    public boolean hasPermission(Context context, String str) {
        return context.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }

    public int initialize() {
        Logging.i(TAG, "initialize +");
        Context context = this.mContext.get();
        if (context == null) {
            Logging.e(TAG, "context has been GCed");
            return -1;
        }
        AudioManager audioManager = getAudioManager();
        if (audioManager == null) {
            Logging.e(TAG, "invalid context: can't get AudioManager");
            return -1;
        }
        Looper myLooper = Looper.myLooper();
        if (myLooper != null) {
            this.mEventHandler = new EventHandler(myLooper);
        } else {
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper != null) {
                this.mEventHandler = new EventHandler(mainLooper);
            } else {
                this.mEventHandler = null;
            }
        }
        if (this.mHeadsetReceiver == null) {
            this.mHeadsetReceiver = new HeadsetBroadcastReceiver();
        }
        this.mIsWiredHeadsetPlugged = audioManager.isWiredHeadsetOn();
        this.mState = changeState(2);
        Logging.i(TAG, "Headset setup: Plugged = " + this.mIsWiredHeadsetPlugged);
        if (!this.mHeadsetReceiver.getRegistered()) {
            context.registerReceiver(this.mHeadsetReceiver, new IntentFilter("android.intent.action.HEADSET_PLUG"));
            this.mHeadsetReceiver.setRegistered(true);
        }
        if (Build.VERSION.SDK_INT >= 11 || context.checkPermission("android.permission.BLUETOOTH", Process.myPid(), Process.myUid()) == 0) {
            if (this.mBTHeadsetListener != null) {
                Logging.w(TAG, "Bluetooth service Listener already been initialized");
            } else {
                try {
                    this.mBTHeadsetListener = new BluetoothProfile.ServiceListener() { // from class: io.agora.rtc.internal.AudioRoutingController.2
                        @Override // android.bluetooth.BluetoothProfile.ServiceListener
                        public void onServiceConnected(int i2, BluetoothProfile bluetoothProfile) {
                            Logging.i(AudioRoutingController.TAG, "onServiceConnected " + i2 + " =? headset(1)");
                            if (i2 == 1) {
                                Logging.i(AudioRoutingController.TAG, "on BT service connected: " + i2 + ConstantUtils.PLACEHOLDER_STR_ONE + bluetoothProfile);
                                AudioRoutingController.this.mBTHeadset = (BluetoothHeadset) bluetoothProfile;
                            }
                        }

                        @Override // android.bluetooth.BluetoothProfile.ServiceListener
                        public void onServiceDisconnected(int i2) {
                            Logging.i(AudioRoutingController.TAG, "onServiceDisconnected " + i2 + " =? headset(1)");
                            if (i2 == 1) {
                                Logging.i(AudioRoutingController.TAG, "on BT service disconnected: " + i2);
                                AudioRoutingController.this.cancelTimer();
                                AudioRoutingController.this.mBTHeadset = null;
                            }
                        }
                    };
                } catch (Exception e2) {
                    Logging.e(TAG, "initialize failed: unable to create BluetoothProfile.ServiceListener, err=" + e2.getMessage());
                }
            }
            if (!hasPermission(context, "android.permission.BLUETOOTH")) {
                Logging.w(TAG, "lacks BLUETOOTH permission");
                return 0;
            }
            try {
                if (this.mBTHeadsetReceiver == null) {
                    this.mBTHeadsetReceiver = new BTHeadsetBroadcastReceiver();
                }
                this.mBTAdapter = BluetoothAdapter.getDefaultAdapter();
            } catch (Exception e3) {
                Logging.e(TAG, "unable to create BluetoothHeadsetBroadcastReceiver, err:" + e3.getMessage());
            }
            if (this.mBTAdapter == null || this.mBTHeadsetListener == null) {
                Logging.e(TAG, "initialize: failed to get bluetooth adapter!!");
                return 0;
            }
            this.mBTAdapter.getProfileProxy(context, this.mBTHeadsetListener, 1);
            if (2 == this.mBTAdapter.getProfileConnectionState(1)) {
                this.mIsBTHeadsetPlugged = true;
            }
            Logging.i(TAG, "BT headset setup: BTHeadsetPlugged = " + this.mIsBTHeadsetPlugged + ConstantUtils.PLACEHOLDER_STR_ONE + this.mBTHeadset);
            IntentFilter intentFilter = new IntentFilter("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED");
            intentFilter.addAction("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
            intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
            if (!this.mBTHeadsetReceiver.getRegistered()) {
                Intent registerReceiver = context.registerReceiver(this.mBTHeadsetReceiver, intentFilter);
                this.mBTHeadsetReceiver.setRegistered(true);
                if (registerReceiver != null && TextUtils.equals(registerReceiver.getAction(), "android.media.ACTION_SCO_AUDIO_STATE_UPDATED")) {
                    if (registerReceiver.getIntExtra("android.media.extra.SCO_AUDIO_STATE", 0) != 1) {
                        Logging.i(TAG, "initial Bluetooth SCO device unconnected");
                        this.mBtScoState = 3;
                    } else {
                        Logging.i(TAG, "initial Bluetooth SCO device connected");
                        this.mBtScoState = 1;
                    }
                }
            }
            Logging.i(TAG, "initialize -");
            return 0;
        }
        Logging.w(TAG, "do not support BT monitoring on this device");
        return 0;
    }

    public void sendEvent(int i2, int i3) {
        Logging.d(TAG, "sendEvent: [" + i2 + "], extra arg: " + i3 + "... " + this.mEventHandler);
        EventHandler eventHandler = this.mEventHandler;
        if (eventHandler != null) {
            this.mEventHandler.sendMessage(eventHandler.obtainMessage(i2, i3, 0));
        }
    }

    public void startMonitoring(int i2, int i3) {
        if (1 == this.mState.getState()) {
            Logging.i(TAG, "state not changed!");
            return;
        }
        this.mDefaultRouting = i2;
        this.mChannelProfile = i3;
        this.mOriginRouting = i2;
        this.mState.setState(1);
    }

    public void stopMonitoring() {
        this.mState.setState(2);
    }

    public void uninitialize() {
        Logging.d(TAG, "uninitialize");
        try {
            clearBTResource();
            Context context = this.mContext.get();
            if (context != null) {
                if (this.mHeadsetReceiver != null && this.mHeadsetReceiver.getRegistered()) {
                    context.unregisterReceiver(this.mHeadsetReceiver);
                    this.mHeadsetReceiver.setRegistered(false);
                }
                if (this.mBTHeadsetReceiver != null && this.mBTHeadsetReceiver.getRegistered()) {
                    context.unregisterReceiver(this.mBTHeadsetReceiver);
                    this.mBTHeadsetReceiver.setRegistered(false);
                }
            }
            this.mHeadsetReceiver = null;
            this.mBTHeadsetReceiver = null;
        } catch (Exception e2) {
            Logging.e(TAG, "AudioRoutingController uninitialize fail: ", e2);
        }
    }
}
