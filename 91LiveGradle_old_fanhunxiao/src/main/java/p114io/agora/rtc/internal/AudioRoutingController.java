package p114io.agora.rtc.internal;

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
import java.util.List;

/* renamed from: io.agora.rtc.internal.AudioRoutingController */
public class AudioRoutingController {
    private static final int BLUETOOTH_SCO_TIMEOUT_MS = 4000;
    private static final int BT_SCO_STATE_CONNECTED = 1;
    private static final int BT_SCO_STATE_CONNECTING = 0;
    private static final int BT_SCO_STATE_DISCONNECTED = 3;
    private static final int BT_SCO_STATE_DISCONNECTING = 2;
    public static final int CMD_FORCE_BT_SCO_OFF = 16;
    public static final int CMD_FORCE_TO_SPEAKER = 11;
    public static final int CMD_MUTE_VIDEO_ALL = 14;
    public static final int CMD_MUTE_VIDEO_LOCAL = 12;
    public static final int CMD_MUTE_VIDEO_REMOTES = 13;
    public static final int CMD_SET_DEFAULT_ROUTING = 10;
    public static final int CMD_START_BT_SCO = 15;
    private static final int ERROR = 4;
    private static final int EVT_BT_HEADSET = 2;
    private static final int EVT_BT_SCO = 3;
    public static final int EVT_CHANNEL_PROFILE = 20;
    public static final int EVT_ENGINE_ROLE_CHANGED = 21;
    private static final int EVT_HEADSET = 1;
    public static final int EVT_PHONE_STATE_CHANGED = 22;
    public static final int EVT_USING_COMM_PARAMETERS = 112;
    public static final int EVT_USING_NORM_PARAMETERS = 113;
    private static final int MAX_SCO_CONNECT_ATTEMPS = 5;
    public static final int OFF = 0;

    /* renamed from: ON */
    public static final int f2998ON = 1;
    private static final int START = 1;
    private static final int STOP = 2;
    private static final String TAG = "AudioRoute";
    private static final int UNINIT = 0;
    public static final int UNSET = -1;
    private final Runnable bluetoothTimeoutRunnable = new Runnable() {
        /* class p114io.agora.rtc.internal.AudioRoutingController.RunnableC48971 */

        public void run() {
            AudioRoutingController.this.bluetoothTimeout();
        }
    };
    private int dynamic_timeout = 4000;
    private BluetoothAdapter mBTAdapter;
    private boolean mBTHeadSetProperlySeted = false;
    private BluetoothHeadset mBTHeadset;
    private BluetoothProfile.ServiceListener mBTHeadsetListener;
    private BTHeadsetBroadcastReceiver mBTHeadsetReceiver;
    private int mBtScoState = 3;
    private int mChannelProfile = 1;
    private WeakReference<Context> mContext;
    private int mCurrentRouting = -1;
    private int mDefaultRouting = -1;
    private int mEngineRole = -1;
    private ControllerErrorState mErrorState = null;
    private EventHandler mEventHandler;
    private int mForceSpeakerphone = -1;
    private HeadsetBroadcastReceiver mHeadsetReceiver;
    private int mHeadsetType = -1;
    private boolean mIsBTHeadsetPlugged = false;
    private boolean mIsBTScoStarted = false;
    private boolean mIsWiredHeadsetPlugged = false;
    private int mLastNotifiedRouting = -1;
    private WeakReference<AudioRoutingListener> mListener;
    private boolean mMuteLocal = false;
    private boolean mMuteRemotes = false;
    private int mNotifiedRouting = -1;
    private int mOriginRouting = -1;
    private boolean mPhoneInCall = false;
    private int mScoConnectionAttemps;
    private int mSpeakerCommVolume = -1;
    private ControllerStartState mStartState = null;
    private ControllerState mState;
    private ControllerStopState mStopState = null;
    private boolean mUsingCommParameters = false;
    private boolean mVideoDisabled = true;

    /* access modifiers changed from: private */
    /* renamed from: io.agora.rtc.internal.AudioRoutingController$ControllerState */
    public interface ControllerState {
        int getState();

        void onEvent(int i, int i2);

        void reset();

        void setState(int i);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private String getAudioRouteDesc(int i) {
        switch (i) {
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

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void startTimer() {
        this.dynamic_timeout += this.mScoConnectionAttemps * 4000;
        Logging.m3298d(TAG, "start bluetooth timer " + this.dynamic_timeout);
        this.mEventHandler.postDelayed(this.bluetoothTimeoutRunnable, 4000);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void cancelTimer() {
        Logging.m3298d(TAG, "cancel bluetooth timer");
        this.mEventHandler.removeCallbacks(this.bluetoothTimeoutRunnable);
    }

    /* renamed from: io.agora.rtc.internal.AudioRoutingController$HeadsetBroadcastReceiver */
    private class HeadsetBroadcastReceiver extends BroadcastReceiver {
        private boolean isRegistered;

        private HeadsetBroadcastReceiver() {
            this.isRegistered = false;
        }

        public boolean getRegistered() {
            return this.isRegistered;
        }

        public void setRegistered(boolean z) {
            this.isRegistered = z;
        }

        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equalsIgnoreCase("android.intent.action.HEADSET_PLUG") && intent.hasExtra("state")) {
                int intExtra = intent.getIntExtra("state", -1);
                if (intExtra == 1) {
                    if (intent.getIntExtra("microphone", -1) == 1) {
                        Logging.m3303i(AudioRoutingController.TAG, "Headset w/ mic connected");
                        AudioRoutingController.this.sendEvent(1, 0);
                        return;
                    }
                    Logging.m3303i(AudioRoutingController.TAG, "Headset w/o mic connected");
                    AudioRoutingController.this.sendEvent(1, 2);
                } else if (intExtra == 0) {
                    Logging.m3303i(AudioRoutingController.TAG, "Headset disconnected");
                    AudioRoutingController.this.sendEvent(1, -1);
                } else {
                    Logging.m3303i(AudioRoutingController.TAG, "Headset unknown event detected, state=" + intExtra);
                }
            }
        }
    }

    /* renamed from: io.agora.rtc.internal.AudioRoutingController$BTHeadsetBroadcastReceiver */
    private class BTHeadsetBroadcastReceiver extends BroadcastReceiver {
        private boolean isRegistered;

        private BTHeadsetBroadcastReceiver() {
            this.isRegistered = false;
        }

        public boolean getRegistered() {
            return this.isRegistered;
        }

        public void setRegistered(boolean z) {
            this.isRegistered = z;
        }

        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            try {
                if (action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                    int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -99);
                    int intExtra2 = intent.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", -99);
                    Logging.m3298d(AudioRoutingController.TAG, "BT ACTION_CONNECTION_STATE_CHANGED prev " + intExtra2 + ", " + intExtra);
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    if (intExtra == 0) {
                        Logging.m3303i(AudioRoutingController.TAG, "Bluetooth device " + bluetoothDevice + " disconnected");
                        AudioRoutingController.this.sendEvent(2, 0);
                    } else if (intExtra == 1) {
                        Logging.m3303i(AudioRoutingController.TAG, "Bluetooth device " + bluetoothDevice + " connecting");
                    } else if (intExtra != 2) {
                        if (intExtra != 3) {
                            Logging.m3303i(AudioRoutingController.TAG, "Bluetooth device " + bluetoothDevice + " unknown event, state=" + intExtra);
                            return;
                        }
                        Logging.m3303i(AudioRoutingController.TAG, "Bluetooth device " + bluetoothDevice + " disconnecting");
                        AudioRoutingController.this.mIsBTHeadsetPlugged = false;
                    } else if (bluetoothDevice == null) {
                    } else {
                        if (bluetoothDevice.getBluetoothClass().hasService(2097152) || bluetoothDevice.getBluetoothClass().hasService(4194304)) {
                            Logging.m3303i(AudioRoutingController.TAG, "Bluetooth device " + bluetoothDevice + " connected");
                            AudioRoutingController.this.mScoConnectionAttemps = 0;
                            AudioRoutingController.this.sendEvent(2, 1);
                        }
                    }
                } else if (action.equals("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED")) {
                    int intExtra3 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -99);
                    int intExtra4 = intent.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", -99);
                    Logging.m3298d(AudioRoutingController.TAG, "BT ACTION_AUDIO_STATE_CHANGED prev " + intExtra4 + ", " + intExtra3);
                    BluetoothDevice bluetoothDevice2 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    switch (intExtra3) {
                        case 10:
                            Logging.m3303i(AudioRoutingController.TAG, "Bluetooth audio device " + bluetoothDevice2 + " disconnected");
                            return;
                        case 11:
                            Logging.m3303i(AudioRoutingController.TAG, "Bluetooth audio device " + bluetoothDevice2 + " connecting");
                            return;
                        case 12:
                            Logging.m3303i(AudioRoutingController.TAG, "Bluetooth audio device " + bluetoothDevice2 + " connected");
                            return;
                        default:
                            Logging.m3303i(AudioRoutingController.TAG, "Bluetooth audio device " + bluetoothDevice2 + " event, state=" + intExtra3);
                            return;
                    }
                } else if (action.equals("android.media.ACTION_SCO_AUDIO_STATE_UPDATED")) {
                    int intExtra5 = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -99);
                    int intExtra6 = intent.getIntExtra("android.media.extra.SCO_AUDIO_PREVIOUS_STATE", -99);
                    Logging.m3298d(AudioRoutingController.TAG, "BT ACTION_SCO_AUDIO_STATE_UPDATED prev " + intExtra6 + ", " + intExtra5);
                    if (intExtra5 == -1) {
                        Logging.m3303i(AudioRoutingController.TAG, "Bluetooth SCO device error");
                    } else if (intExtra5 == 0) {
                        Logging.m3303i(AudioRoutingController.TAG, "Bluetooth SCO device disconnected");
                        AudioRoutingController.this.sendEvent(3, 0);
                    } else if (intExtra5 != 1) {
                        if (intExtra5 != 2) {
                            Logging.m3303i(AudioRoutingController.TAG, "Bluetooth SCO device unknown event, state=" + intExtra5);
                            return;
                        }
                        Logging.m3303i(AudioRoutingController.TAG, "Bluetooth SCO device connecting");
                    } else if (AudioRoutingController.this.mBTAdapter.getProfileConnectionState(1) == 2) {
                        Logging.m3303i(AudioRoutingController.TAG, "Bluetooth SCO device connected");
                        AudioRoutingController.this.cancelTimer();
                        AudioRoutingController.this.sendEvent(3, 1);
                    }
                } else if (action.equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                    int intExtra7 = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -99);
                    int intExtra8 = intent.getIntExtra("android.bluetooth.adapter.extra.PREVIOUS_STATE", -99);
                    Logging.m3298d(AudioRoutingController.TAG, "BluetoothAdapter.ACTION_STATE_CHANGED prev " + intExtra8 + ", " + intExtra7);
                    if (intExtra7 == 10) {
                        AudioRoutingController.this.sendEvent(2, 0);
                    } else if (intExtra7 == 12) {
                        if (AudioRoutingController.this.mBTAdapter.getProfileConnectionState(2) == 2 || AudioRoutingController.this.mBTAdapter.getProfileConnectionState(1) == 2) {
                            AudioRoutingController.this.sendEvent(2, 1);
                        }
                    }
                }
            } catch (Exception e) {
                Logging.m3301e(AudioRoutingController.TAG, "BT broadcast receiver onReceive fail ", e);
            }
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: io.agora.rtc.internal.AudioRoutingController$EventHandler */
    public class EventHandler extends Handler {
        public EventHandler(Looper looper) {
            super(looper);
        }

        public void handleMessage(Message message) {
            AudioRoutingController.this.mState.onEvent(message.what, message.arg1);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private ControllerState changeState(int i) {
        if (i == 2) {
            if (this.mStopState == null) {
                this.mStopState = new ControllerStopState();
            }
            ControllerStopState controllerStopState = this.mStopState;
            if (controllerStopState != null) {
                controllerStopState.reset();
            }
            return this.mStopState;
        } else if (i == 1) {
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

    /* access modifiers changed from: private */
    /* renamed from: io.agora.rtc.internal.AudioRoutingController$ControllerBaseState */
    public abstract class ControllerBaseState implements ControllerState {
        @Override // p114io.agora.rtc.internal.AudioRoutingController.ControllerState
        public int getState() {
            return 0;
        }

        private ControllerBaseState() {
        }

        @Override // p114io.agora.rtc.internal.AudioRoutingController.ControllerState
        public void setState(int i) {
            if (i == getState()) {
                Logging.m3303i(AudioRoutingController.TAG, "setState: state not changed!");
                return;
            }
            AudioRoutingController audioRoutingController = AudioRoutingController.this;
            audioRoutingController.mState = audioRoutingController.changeState(i);
        }

        @Override // p114io.agora.rtc.internal.AudioRoutingController.ControllerState
        public void reset() {
            AudioRoutingController.this.resetAudioRouting();
        }

        @Override // p114io.agora.rtc.internal.AudioRoutingController.ControllerState
        public void onEvent(int i, int i2) {
            boolean z = false;
            if (i == 1) {
                AudioRoutingController.this.mHeadsetType = i2;
                AudioRoutingController audioRoutingController = AudioRoutingController.this;
                if (i2 >= 0) {
                    z = true;
                }
                audioRoutingController.mIsWiredHeadsetPlugged = z;
            } else if (i == 2) {
                AudioRoutingController audioRoutingController2 = AudioRoutingController.this;
                if (i2 == 1) {
                    z = true;
                }
                audioRoutingController2.mIsBTHeadsetPlugged = z;
            } else if (i == 21) {
                AudioRoutingController.this.mEngineRole = i2;
            } else if (i != 22) {
                if (i == 112) {
                    AudioRoutingController.this.mUsingCommParameters = true;
                } else if (i != 113) {
                    switch (i) {
                        case 12:
                            AudioRoutingController audioRoutingController3 = AudioRoutingController.this;
                            if (i2 > 0) {
                                z = true;
                            }
                            audioRoutingController3.mMuteLocal = z;
                            return;
                        case 13:
                            AudioRoutingController audioRoutingController4 = AudioRoutingController.this;
                            if (i2 > 0) {
                                z = true;
                            }
                            audioRoutingController4.mMuteRemotes = z;
                            return;
                        case 14:
                            AudioRoutingController audioRoutingController5 = AudioRoutingController.this;
                            if (i2 > 0) {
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
                if (i2 > 0) {
                    z = true;
                }
                audioRoutingController6.mPhoneInCall = z;
            }
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: io.agora.rtc.internal.AudioRoutingController$ControllerStopState */
    public class ControllerStopState extends ControllerBaseState {
        @Override // p114io.agora.rtc.internal.AudioRoutingController.ControllerBaseState, p114io.agora.rtc.internal.AudioRoutingController.ControllerState
        public int getState() {
            return 2;
        }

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
            Logging.m3303i(AudioRoutingController.TAG, "Monitor stopped");
        }

        @Override // p114io.agora.rtc.internal.AudioRoutingController.ControllerBaseState, p114io.agora.rtc.internal.AudioRoutingController.ControllerState
        public void reset() {
            Logging.m3303i(AudioRoutingController.TAG, "Monitor stop state, reset");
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
            Logging.m3303i(AudioRoutingController.TAG, "Monitor stopped");
        }

        @Override // p114io.agora.rtc.internal.AudioRoutingController.ControllerBaseState, p114io.agora.rtc.internal.AudioRoutingController.ControllerState
        public void onEvent(int i, int i2) {
            Logging.m3298d(AudioRoutingController.TAG, "StopState: onEvent: " + i + ", info: " + i2);
            try {
                AudioManager audioManager = AudioRoutingController.this.getAudioManager();
                if (i != 11) {
                    super.onEvent(i, i2);
                    return;
                }
                audioManager.setSpeakerphoneOn(i2 == 1);
                AudioRoutingController.this.mCurrentRouting = i2 == 1 ? 3 : -1;
                AudioRoutingController.this.mForceSpeakerphone = i2;
                AudioRoutingController.this.notifyAudioRoutingChanged(AudioRoutingController.this.queryCurrentAudioRouting());
            } catch (Exception e) {
                Logging.m3301e(AudioRoutingController.TAG, "onEvent: Exception ", e);
            }
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: io.agora.rtc.internal.AudioRoutingController$ControllerStartState */
    public class ControllerStartState extends ControllerBaseState {
        @Override // p114io.agora.rtc.internal.AudioRoutingController.ControllerBaseState, p114io.agora.rtc.internal.AudioRoutingController.ControllerState
        public int getState() {
            return 1;
        }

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
            Logging.m3303i(AudioRoutingController.TAG, "Monitor start: default routing: " + AudioRoutingController.this.getAudioRouteDesc(AudioRoutingController.this.mDefaultRouting) + ", current routing: " + AudioRoutingController.this.getAudioRouteDesc(AudioRoutingController.this.mCurrentRouting));
        }

        @Override // p114io.agora.rtc.internal.AudioRoutingController.ControllerBaseState, p114io.agora.rtc.internal.AudioRoutingController.ControllerState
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
            Logging.m3303i(AudioRoutingController.TAG, sb.toString());
        }

        @Override // p114io.agora.rtc.internal.AudioRoutingController.ControllerBaseState, p114io.agora.rtc.internal.AudioRoutingController.ControllerState
        public void onEvent(int i, int i2) {
            Logging.m3298d(AudioRoutingController.TAG, "StartState: onEvent: " + i + ", info: " + i2);
            AudioManager audioManager = AudioRoutingController.this.getAudioManager();
            boolean z = false;
            if (i != 1) {
                int i3 = 2;
                if (i == 2) {
                    if (i2 == 0) {
                        boolean unused = AudioRoutingController.this.mIsBTHeadsetPlugged;
                    }
                    AudioRoutingController.this.mBTHeadSetProperlySeted = false;
                    AudioRoutingController.this.mIsBTHeadsetPlugged = i2 == 1;
                    if (!AudioRoutingController.this.mPhoneInCall) {
                        Logging.m3298d(AudioRoutingController.TAG, "BT HEADSET EVENT  " + i2 + " mIsBTHeadsetPlugged " + AudioRoutingController.this.mIsBTHeadsetPlugged);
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
                } else if (i == 3) {
                    AudioRoutingController audioRoutingController2 = AudioRoutingController.this;
                    if (i2 == 1) {
                        i3 = 1;
                    }
                    audioRoutingController2.mBtScoState = i3;
                    if (!AudioRoutingController.this.mPhoneInCall) {
                        AudioRoutingController audioRoutingController3 = AudioRoutingController.this;
                        if (i2 == 1) {
                            z = true;
                        }
                        audioRoutingController3.checkBtScoState(z);
                        if (i2 == 0) {
                            AudioRoutingController.this.resetAudioRouting();
                        }
                    }
                } else if (i != 11) {
                    if (i == 16) {
                        AudioManager audioManager2 = AudioRoutingController.this.getAudioManager();
                        if (i2 == 0) {
                            if (audioManager2.isBluetoothScoOn()) {
                                AudioRoutingController.this.doStopBTSco(audioManager2);
                            }
                        } else if (audioManager2.isBluetoothA2dpOn()) {
                            AudioRoutingController.this.doStartBTSco(audioManager2);
                        }
                    } else if (i == 21) {
                        AudioRoutingController.this.mEngineRole = i2;
                        if (!AudioRoutingController.this.mPhoneInCall) {
                            AudioRoutingController audioRoutingController4 = AudioRoutingController.this;
                            audioRoutingController4.updateBluetoothSco(audioRoutingController4.mCurrentRouting);
                        }
                    } else if (i == 22) {
                        Logging.m3303i(AudioRoutingController.TAG, "phone state changed: " + i2);
                        AudioRoutingController audioRoutingController5 = AudioRoutingController.this;
                        if (i2 > 0) {
                            z = true;
                        }
                        audioRoutingController5.mPhoneInCall = z;
                        if (i2 == 0) {
                            AudioRoutingController.this.resetAudioRouting();
                        } else {
                            AudioRoutingController.this.mCurrentRouting = -1;
                        }
                    } else if (i != 112) {
                        if (i != 113) {
                            super.onEvent(i, i2);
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
                        Logging.m3298d(AudioRoutingController.TAG, "BT HEADSET EVENT  " + i2 + " mIsBTHeadsetPlugged " + AudioRoutingController.this.mIsBTHeadsetPlugged);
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
                        if (i2 == 1) {
                            AudioRoutingController.this.doSetAudioOutputRouting(3);
                        } else if (i2 == 0) {
                            AudioRoutingController.this.doSetAudioOutputRouting(1);
                        } else {
                            AudioRoutingController.this.resetAudioRouting();
                        }
                    }
                    AudioRoutingController audioRoutingController6 = AudioRoutingController.this;
                    audioRoutingController6.mOriginRouting = audioRoutingController6.mCurrentRouting;
                }
            } else {
                AudioRoutingController.this.mHeadsetType = i2;
                AudioRoutingController audioRoutingController7 = AudioRoutingController.this;
                if (i2 >= 0) {
                    z = true;
                }
                audioRoutingController7.mIsWiredHeadsetPlugged = z;
                if (!AudioRoutingController.this.mPhoneInCall) {
                    if (AudioRoutingController.this.mIsWiredHeadsetPlugged && AudioRoutingController.this.mCurrentRouting != i2) {
                        AudioRoutingController audioRoutingController8 = AudioRoutingController.this;
                        audioRoutingController8.mOriginRouting = audioRoutingController8.mCurrentRouting;
                        if (AudioRoutingController.this.mIsBTHeadsetPlugged) {
                            AudioRoutingController.this.cancelTimer();
                            AudioRoutingController.this.stopBtSco();
                        }
                        AudioRoutingController.this.doSetAudioOutputRouting(i2);
                    } else if (AudioRoutingController.this.mIsBTHeadsetPlugged) {
                        AudioRoutingController.this.notifyAudioRoutingChanged(5);
                    } else {
                        AudioRoutingController.this.resetAudioRouting();
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: io.agora.rtc.internal.AudioRoutingController$ControllerErrorState */
    public class ControllerErrorState extends ControllerBaseState {
        @Override // p114io.agora.rtc.internal.AudioRoutingController.ControllerBaseState, p114io.agora.rtc.internal.AudioRoutingController.ControllerState
        public int getState() {
            return 4;
        }

        private ControllerErrorState() {
            super();
        }
    }

    public AudioRoutingController(Context context, AudioRoutingListener audioRoutingListener) {
        this.mContext = new WeakReference<>(context);
        this.mListener = new WeakReference<>(audioRoutingListener);
    }

    public int initialize() {
        Logging.m3303i(TAG, "initialize +");
        Context context = this.mContext.get();
        if (context == null) {
            Logging.m3300e(TAG, "context has been GCed");
            return -1;
        }
        AudioManager audioManager = getAudioManager();
        if (audioManager == null) {
            Logging.m3300e(TAG, "invalid context: can't get AudioManager");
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
        Logging.m3303i(TAG, "Headset setup: Plugged = " + this.mIsWiredHeadsetPlugged);
        if (!this.mHeadsetReceiver.getRegistered()) {
            context.registerReceiver(this.mHeadsetReceiver, new IntentFilter("android.intent.action.HEADSET_PLUG"));
            this.mHeadsetReceiver.setRegistered(true);
        }
        if (Build.VERSION.SDK_INT >= 11 || context.checkPermission("android.permission.BLUETOOTH", Process.myPid(), Process.myUid()) == 0) {
            if (this.mBTHeadsetListener != null) {
                Logging.m3305w(TAG, "Bluetooth service Listener already been initialized");
            } else {
                try {
                    this.mBTHeadsetListener = new BluetoothProfile.ServiceListener() {
                        /* class p114io.agora.rtc.internal.AudioRoutingController.C48982 */

                        public void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
                            Logging.m3303i(AudioRoutingController.TAG, "onServiceConnected " + i + " =? headset(" + 1 + ")");
                            if (i == 1) {
                                Logging.m3303i(AudioRoutingController.TAG, "on BT service connected: " + i + ConstantUtils.PLACEHOLDER_STR_ONE + bluetoothProfile);
                                AudioRoutingController.this.mBTHeadset = (BluetoothHeadset) bluetoothProfile;
                            }
                        }

                        public void onServiceDisconnected(int i) {
                            Logging.m3303i(AudioRoutingController.TAG, "onServiceDisconnected " + i + " =? headset(" + 1 + ")");
                            if (i == 1) {
                                Logging.m3303i(AudioRoutingController.TAG, "on BT service disconnected: " + i);
                                AudioRoutingController.this.cancelTimer();
                                AudioRoutingController.this.mBTHeadset = null;
                            }
                        }
                    };
                } catch (Exception e) {
                    Logging.m3300e(TAG, "initialize failed: unable to create BluetoothProfile.ServiceListener, err=" + e.getMessage());
                }
            }
            if (!hasPermission(context, "android.permission.BLUETOOTH")) {
                Logging.m3305w(TAG, "lacks BLUETOOTH permission");
                return 0;
            }
            try {
                if (this.mBTHeadsetReceiver == null) {
                    this.mBTHeadsetReceiver = new BTHeadsetBroadcastReceiver();
                }
                this.mBTAdapter = BluetoothAdapter.getDefaultAdapter();
                if (this.mBTAdapter == null || this.mBTHeadsetListener == null) {
                    Logging.m3300e(TAG, "initialize: failed to get bluetooth adapter!!");
                    return 0;
                }
                this.mBTAdapter.getProfileProxy(context, this.mBTHeadsetListener, 1);
                if (2 == this.mBTAdapter.getProfileConnectionState(1)) {
                    this.mIsBTHeadsetPlugged = true;
                }
                Logging.m3303i(TAG, "BT headset setup: BTHeadsetPlugged = " + this.mIsBTHeadsetPlugged + ConstantUtils.PLACEHOLDER_STR_ONE + this.mBTHeadset);
                IntentFilter intentFilter = new IntentFilter("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
                intentFilter.addAction("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED");
                intentFilter.addAction("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
                intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
                if (!this.mBTHeadsetReceiver.getRegistered()) {
                    Intent registerReceiver = context.registerReceiver(this.mBTHeadsetReceiver, intentFilter);
                    this.mBTHeadsetReceiver.setRegistered(true);
                    if (registerReceiver != null && TextUtils.equals(registerReceiver.getAction(), "android.media.ACTION_SCO_AUDIO_STATE_UPDATED")) {
                        if (registerReceiver.getIntExtra("android.media.extra.SCO_AUDIO_STATE", 0) != 1) {
                            Logging.m3303i(TAG, "initial Bluetooth SCO device unconnected");
                            this.mBtScoState = 3;
                        } else {
                            Logging.m3303i(TAG, "initial Bluetooth SCO device connected");
                            this.mBtScoState = 1;
                        }
                    }
                }
                Logging.m3303i(TAG, "initialize -");
                return 0;
            } catch (Exception e2) {
                Logging.m3300e(TAG, "unable to create BluetoothHeadsetBroadcastReceiver, err:" + e2.getMessage());
            }
        } else {
            Logging.m3305w(TAG, "do not support BT monitoring on this device");
            return 0;
        }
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

    public void uninitialize() {
        Logging.m3298d(TAG, "uninitialize");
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
        } catch (Exception e) {
            Logging.m3301e(TAG, "AudioRoutingController uninitialize fail: ", e);
        }
    }

    public void startMonitoring(int i, int i2) {
        if (1 == this.mState.getState()) {
            Logging.m3303i(TAG, "state not changed!");
            return;
        }
        this.mDefaultRouting = i;
        this.mChannelProfile = i2;
        this.mOriginRouting = i;
        this.mState.setState(1);
    }

    public void stopMonitoring() {
        this.mState.setState(2);
    }

    public void sendEvent(int i, int i2) {
        Logging.m3298d(TAG, "sendEvent: [" + i + "], extra arg: " + i2 + "... " + this.mEventHandler);
        EventHandler eventHandler = this.mEventHandler;
        if (eventHandler != null) {
            this.mEventHandler.sendMessage(eventHandler.obtainMessage(i, i2, 0));
        }
    }

    public void clearListenerNativeHandle() {
        Logging.m3298d(TAG, "clearListenerNativeHandle");
        AudioRoutingListener audioRoutingListener = this.mListener.get();
        if (audioRoutingListener != null) {
            audioRoutingListener.onAudioRoutingDestroyed();
        } else {
            Logging.m3305w(TAG, "failed to get audio routing listener");
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private boolean isAudioOnly() {
        return this.mVideoDisabled || (this.mMuteLocal && this.mMuteRemotes);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private AudioManager getAudioManager() {
        Context context = this.mContext.get();
        if (context == null) {
            return null;
        }
        return (AudioManager) context.getSystemService("audio");
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void notifyAudioRoutingChanged(int i) {
        AudioRoutingListener audioRoutingListener = this.mListener.get();
        if (audioRoutingListener == null) {
            Logging.m3305w(TAG, "failed to get audio routing listener");
        } else if (this.mLastNotifiedRouting != i) {
            audioRoutingListener.onAudioRoutingChanged(i);
            this.mLastNotifiedRouting = i;
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private int doSetAudioOutputRouting(int i) {
        Logging.m3303i(TAG, "set audio output routing from " + getAudioRouteDesc(this.mCurrentRouting) + " to " + getAudioRouteDesc(i));
        try {
            AudioManager audioManager = getAudioManager();
            if (i != 5) {
                audioManager.setSpeakerphoneOn(false);
                audioManager.setSpeakerphoneOn(i == 3);
            }
            if (queryCurrentAudioRouting() != i) {
                int queryCurrentAudioRouting = queryCurrentAudioRouting();
                Logging.m3303i(TAG, "different audio routing from target " + i + ", actual routing: " + queryCurrentAudioRouting + "[" + getAudioRouteDesc(queryCurrentAudioRouting) + "]");
            }
            updateBluetoothSco(i);
            this.mCurrentRouting = i;
            this.mNotifiedRouting = i;
            notifyAudioRoutingChanged(i);
            Logging.m3303i(TAG, "audio routing changed to " + getAudioRouteDesc(this.mCurrentRouting));
        } catch (Exception e) {
            Logging.m3301e(TAG, "set audio output routing failed:", e);
        }
        return 0;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private int updateBluetoothSco(int i) {
        Logging.m3298d(TAG, "updateBluetoothSco sco started: " + this.mIsBTScoStarted + ", audio route target: " + i + "[" + getAudioRouteDesc(i) + "] current: " + this.mCurrentRouting + "[" + getAudioRouteDesc(this.mCurrentRouting) + "], engine role: " + this.mEngineRole + "mUsing  " + this.mUsingCommParameters + " mBTHeadSetProperlySeted " + this.mBTHeadSetProperlySeted);
        if (i == 5) {
            this.mBTHeadSetProperlySeted = false;
        } else {
            this.mBTHeadSetProperlySeted = true;
        }
        this.mNotifiedRouting = i;
        notifyAudioRoutingChanged(i);
        return 0;
    }

    private void startBtSco() {
        AudioManager audioManager = getAudioManager();
        int mode = audioManager.getMode();
        Logging.m3303i(TAG, "try to opening bt sco " + this.mScoConnectionAttemps + ConstantUtils.PLACEHOLDER_STR_ONE + mode + "[" + modeAsString(mode) + "] " + this.mBtScoState + "[" + btStateAsString(this.mBtScoState) + "] sco on: " + audioManager.isBluetoothScoOn());
        StringBuilder sb = new StringBuilder();
        sb.append("Off call sco support = ");
        sb.append(audioManager.isBluetoothScoAvailableOffCall());
        Logging.m3298d(TAG, sb.toString());
        this.mBtScoState = 0;
        this.mScoConnectionAttemps = this.mScoConnectionAttemps + 1;
        doStartBTSco(audioManager);
    }

    private String modeAsString(int i) {
        if (i == 0) {
            return "MODE_NORMAL";
        }
        if (i == 1) {
            return "MODE_RINGTONE";
        }
        if (i == 2) {
            return "MODE_IN_CALL";
        }
        if (i == 3) {
            return "MODE_IN_COMMUNICATION";
        }
        return "Unknown " + i;
    }

    private String btStateAsString(int i) {
        if (i == 0) {
            return "SCO_CONNECTING";
        }
        if (i == 1) {
            return "SCO_CONNECTED";
        }
        if (i == 2) {
            return "SCO_DISCONNECTING";
        }
        if (i == 3) {
            return "SCO_DISCONNECTED";
        }
        return "Unknown " + i;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void doStartBTSco(AudioManager audioManager) {
        try {
            int mode = audioManager.getMode();
            Logging.m3303i(TAG, "doStartBTSco " + Build.VERSION.SDK_INT + " sco on: " + audioManager.isBluetoothScoOn() + ConstantUtils.PLACEHOLDER_STR_ONE + mode + "[" + modeAsString(mode) + "]");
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
                } catch (NoSuchMethodException e) {
                    e.printStackTrace();
                } catch (IllegalAccessException e2) {
                    e2.printStackTrace();
                } catch (InvocationTargetException e3) {
                    e3.printStackTrace();
                }
            }
        } catch (Exception e4) {
            Logging.m3301e(TAG, "doStartBTSco fail ", e4);
        }
        Logging.m3298d(TAG, "doStartBTSco done sco on: " + audioManager.isBluetoothScoOn() + ConstantUtils.PLACEHOLDER_STR_ONE + audioManager.getMode() + "[" + modeAsString(audioManager.getMode()) + "]");
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void doStopBTSco(AudioManager audioManager) {
        Logging.m3303i(TAG, "doStopBTSco " + Build.VERSION.SDK_INT + " sco on: " + audioManager.isBluetoothScoOn());
        audioManager.setBluetoothScoOn(false);
        audioManager.stopBluetoothSco();
        BluetoothHeadset bluetoothHeadset = this.mBTHeadset;
        if (bluetoothHeadset != null) {
            try {
                bluetoothHeadset.getClass().getMethod("disconnectAudio", new Class[0]).invoke(this.mBTHeadset, new Object[0]);
            } catch (NoSuchMethodException e) {
                e.printStackTrace();
            } catch (IllegalAccessException e2) {
                e2.printStackTrace();
            } catch (InvocationTargetException e3) {
                e3.printStackTrace();
            }
        }
        int i = Build.VERSION.SDK_INT;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void stopBtSco() {
        AudioManager audioManager = getAudioManager();
        int mode = audioManager.getMode();
        Logging.m3303i(TAG, "try to stopping bt sco " + mode + "[" + modeAsString(mode) + "] " + this.mBtScoState + "[" + btStateAsString(this.mBtScoState) + "] sco on: " + audioManager.isBluetoothScoOn());
        if (!audioManager.isBluetoothScoOn()) {
            this.mBtScoState = 3;
        } else {
            this.mBtScoState = 2;
        }
        doStopBTSco(audioManager);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void checkBtScoState(boolean z) {
        this.mScoConnectionAttemps = 0;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00fc  */
    private void bluetoothTimeout() {
        boolean z;
        AudioManager audioManager = getAudioManager();
        BluetoothHeadset bluetoothHeadset = this.mBTHeadset;
        if (bluetoothHeadset == null) {
            Logging.m3305w(TAG, "no bluetooth profile connected");
            return;
        }
        List<BluetoothDevice> connectedDevices = bluetoothHeadset.getConnectedDevices();
        if (connectedDevices.size() > 0) {
            BluetoothDevice bluetoothDevice = connectedDevices.get(0);
            Object obj = null;
            if (Build.VERSION.SDK_INT <= 26) {
                try {
                    obj = this.mBTHeadset.getClass().getMethod("isAudioOn", new Class[0]).invoke(this.mBTHeadset, new Object[0]);
                } catch (NoSuchMethodException e) {
                    e.printStackTrace();
                } catch (IllegalAccessException e2) {
                    e2.printStackTrace();
                } catch (InvocationTargetException e3) {
                    e3.printStackTrace();
                }
            }
            if (this.mBTHeadset.isAudioConnected(bluetoothDevice) || (obj != null && ((Boolean) obj).booleanValue())) {
                Logging.m3298d(TAG, "SCO connected with " + bluetoothDevice.getName());
                z = true;
                if (this.mScoConnectionAttemps >= 5) {
                    Logging.m3298d(TAG, "attemps trying, bt sco started: " + this.mIsBTScoStarted + " sco connected: " + z + ConstantUtils.PLACEHOLDER_STR_ONE + this.mScoConnectionAttemps + " times " + this.mBtScoState + "[" + btStateAsString(this.mBtScoState) + "]");
                    if (this.mIsBTScoStarted && !z) {
                        startTimer();
                        this.mScoConnectionAttemps++;
                        stopBtSco();
                        audioManager.stopBluetoothSco();
                        doStartBTSco(audioManager);
                        return;
                    }
                    return;
                }
                Logging.m3300e(TAG, "start bluetooth sco timeout, actual routing: " + queryCurrentAudioRouting());
                this.mScoConnectionAttemps = 0;
                if (this.mListener.get() != null) {
                    this.mListener.get().onAudioRoutingError(1030);
                }
                resetAudioRouting();
                return;
            }
            Logging.m3298d(TAG, "SCO is not connected with " + bluetoothDevice.getName());
        } else {
            Logging.m3305w(TAG, "no bluetooth device connected.");
        }
        z = false;
        if (this.mScoConnectionAttemps >= 5) {
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void resetAudioRouting() {
        int i;
        Logging.m3303i(TAG, "default routing: " + getAudioRouteDesc(this.mDefaultRouting) + " bluetooth " + this.mIsBTHeadsetPlugged + ", current routing: " + getAudioRouteDesc(this.mCurrentRouting) + ", actual system routing: " + getAudioRouteDesc(queryCurrentAudioRouting()));
        if (this.mForceSpeakerphone == 1) {
            Logging.m3303i(TAG, "reset(force) audio routing, default routing: " + getAudioRouteDesc(this.mDefaultRouting) + ", current routing: " + getAudioRouteDesc(this.mCurrentRouting) + ", target routing: " + getAudioRouteDesc(3) + ", actual system routing:" + getAudioRouteDesc(queryCurrentAudioRouting()));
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
            i = 5;
        } else if (this.mIsWiredHeadsetPlugged) {
            i = this.mHeadsetType;
        } else {
            i = this.mOriginRouting;
        }
        Logging.m3303i(TAG, "reset audio routing, default routing: " + getAudioRouteDesc(this.mDefaultRouting) + ", current routing: " + getAudioRouteDesc(this.mCurrentRouting) + ", target routing: " + getAudioRouteDesc(i) + ", actual system routing: " + getAudioRouteDesc(queryCurrentAudioRouting()));
        if (this.mCurrentRouting != i || queryCurrentAudioRouting() != this.mCurrentRouting) {
            doSetAudioOutputRouting(i);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private int queryCurrentAudioRouting() {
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
        } catch (Exception e) {
            Logging.m3301e(TAG, "fatal error @queryCurrentAudioRouting", e);
            return -1;
        }
    }

    /* access modifiers changed from: protected */
    public boolean hasPermission(Context context, String str) {
        return context.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }
}
