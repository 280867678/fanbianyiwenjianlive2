package io.agora.rtc.internal;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import android.bluetooth.BluetoothProfile.ServiceListener;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Build.VERSION;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuFactory;
import com.slzhibo.library.utils.ConstantUtils;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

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
    public static final int ON = 1;
    private static final int START = 1;
    private static final int STOP = 2;
    private static final String TAG = "AudioRoute";
    private static final int UNINIT = 0;
    public static final int UNSET = -1;
    private final Runnable bluetoothTimeoutRunnable = new Runnable() {
        public void run() {
            AudioRoutingController.this.bluetoothTimeout();
        }
    };
    private int dynamic_timeout = 4000;
    private BluetoothAdapter mBTAdapter;
    private boolean mBTHeadSetProperlySeted = false;
    private BluetoothHeadset mBTHeadset;
    private ServiceListener mBTHeadsetListener;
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

    private class BTHeadsetBroadcastReceiver extends BroadcastReceiver {
        private boolean isRegistered;

        private BTHeadsetBroadcastReceiver() {
            this.isRegistered = null;
        }

        public boolean getRegistered() {
            return this.isRegistered;
        }

        public void setRegistered(boolean z) {
            this.isRegistered = z;
        }

        public void onReceive(Context context, Intent intent) {
            BTHeadsetBroadcastReceiver bTHeadsetBroadcastReceiver = this;
            Intent intent2 = intent;
            String str = AudioRoutingController.TAG;
            String action = intent.getAction();
            try {
                String str2 = " connected";
                String str3 = " connecting";
                String str4 = " disconnected";
                String str5 = "android.bluetooth.device.extra.DEVICE";
                String str6 = "android.bluetooth.profile.extra.PREVIOUS_STATE";
                String str7 = "android.bluetooth.profile.extra.STATE";
                String str8 = ", ";
                int intExtra;
                int intExtra2;
                StringBuilder stringBuilder;
                BluetoothDevice bluetoothDevice;
                String str9;
                StringBuilder stringBuilder2;
                StringBuilder stringBuilder3;
                if (action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                    intExtra = intent2.getIntExtra(str7, -99);
                    intExtra2 = intent2.getIntExtra(str6, -99);
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("BT ACTION_CONNECTION_STATE_CHANGED prev ");
                    stringBuilder.append(intExtra2);
                    stringBuilder.append(str8);
                    stringBuilder.append(intExtra);
                    Logging.d(str, stringBuilder.toString());
                    bluetoothDevice = (BluetoothDevice) intent2.getParcelableExtra(str5);
                    str9 = "Bluetooth device ";
                    if (intExtra == 0) {
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(str9);
                        stringBuilder2.append(bluetoothDevice);
                        stringBuilder2.append(str4);
                        Logging.i(str, stringBuilder2.toString());
                        AudioRoutingController.this.sendEvent(2, 0);
                    } else if (intExtra == 1) {
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(str9);
                        stringBuilder2.append(bluetoothDevice);
                        stringBuilder2.append(str3);
                        Logging.i(str, stringBuilder2.toString());
                    } else if (intExtra != 2) {
                        if (intExtra != 3) {
                            stringBuilder3 = new StringBuilder();
                            stringBuilder3.append(str9);
                            stringBuilder3.append(bluetoothDevice);
                            stringBuilder3.append(" unknown event, state=");
                            stringBuilder3.append(intExtra);
                            Logging.i(str, stringBuilder3.toString());
                            return;
                        }
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(str9);
                        stringBuilder2.append(bluetoothDevice);
                        stringBuilder2.append(" disconnecting");
                        Logging.i(str, stringBuilder2.toString());
                        AudioRoutingController.this.mIsBTHeadsetPlugged = false;
                    } else if (bluetoothDevice == null) {
                    } else {
                        if (bluetoothDevice.getBluetoothClass().hasService(2097152) || bluetoothDevice.getBluetoothClass().hasService(4194304)) {
                            stringBuilder2 = new StringBuilder();
                            stringBuilder2.append(str9);
                            stringBuilder2.append(bluetoothDevice);
                            stringBuilder2.append(str2);
                            Logging.i(str, stringBuilder2.toString());
                            AudioRoutingController.this.mScoConnectionAttemps = 0;
                            AudioRoutingController.this.sendEvent(2, 1);
                        }
                    }
                } else if (action.equals("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED")) {
                    intExtra = intent2.getIntExtra(str7, -99);
                    intExtra2 = intent2.getIntExtra(str6, -99);
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("BT ACTION_AUDIO_STATE_CHANGED prev ");
                    stringBuilder.append(intExtra2);
                    stringBuilder.append(str8);
                    stringBuilder.append(intExtra);
                    Logging.d(str, stringBuilder.toString());
                    bluetoothDevice = (BluetoothDevice) intent2.getParcelableExtra(str5);
                    str9 = "Bluetooth audio device ";
                    switch (intExtra) {
                        case 10:
                            stringBuilder2 = new StringBuilder();
                            stringBuilder2.append(str9);
                            stringBuilder2.append(bluetoothDevice);
                            stringBuilder2.append(str4);
                            Logging.i(str, stringBuilder2.toString());
                            return;
                        case 11:
                            stringBuilder2 = new StringBuilder();
                            stringBuilder2.append(str9);
                            stringBuilder2.append(bluetoothDevice);
                            stringBuilder2.append(str3);
                            Logging.i(str, stringBuilder2.toString());
                            return;
                        case 12:
                            stringBuilder2 = new StringBuilder();
                            stringBuilder2.append(str9);
                            stringBuilder2.append(bluetoothDevice);
                            stringBuilder2.append(str2);
                            Logging.i(str, stringBuilder2.toString());
                            return;
                        default:
                            stringBuilder3 = new StringBuilder();
                            stringBuilder3.append(str9);
                            stringBuilder3.append(bluetoothDevice);
                            stringBuilder3.append(" event, state=");
                            stringBuilder3.append(intExtra);
                            Logging.i(str, stringBuilder3.toString());
                            return;
                    }
                    Logging.e(str, "BT broadcast receiver onReceive fail ", e);
                } else if (action.equals("android.media.ACTION_SCO_AUDIO_STATE_UPDATED")) {
                    intExtra = intent2.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -99);
                    r0 = intent2.getIntExtra("android.media.extra.SCO_AUDIO_PREVIOUS_STATE", -99);
                    r4 = new StringBuilder();
                    r4.append("BT ACTION_SCO_AUDIO_STATE_UPDATED prev ");
                    r4.append(r0);
                    r4.append(str8);
                    r4.append(intExtra);
                    Logging.d(str, r4.toString());
                    if (intExtra == -1) {
                        Logging.i(str, "Bluetooth SCO device error");
                    } else if (intExtra == 0) {
                        Logging.i(str, "Bluetooth SCO device disconnected");
                        AudioRoutingController.this.sendEvent(3, 0);
                    } else if (intExtra != 1) {
                        if (intExtra != 2) {
                            StringBuilder stringBuilder4 = new StringBuilder();
                            stringBuilder4.append("Bluetooth SCO device unknown event, state=");
                            stringBuilder4.append(intExtra);
                            Logging.i(str, stringBuilder4.toString());
                            return;
                        }
                        Logging.i(str, "Bluetooth SCO device connecting");
                    } else if (AudioRoutingController.this.mBTAdapter.getProfileConnectionState(1) == 2) {
                        Logging.i(str, "Bluetooth SCO device connected");
                        AudioRoutingController.this.cancelTimer();
                        AudioRoutingController.this.sendEvent(3, 1);
                    }
                } else if (action.equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                    intExtra = intent2.getIntExtra("android.bluetooth.adapter.extra.STATE", -99);
                    r0 = intent2.getIntExtra("android.bluetooth.adapter.extra.PREVIOUS_STATE", -99);
                    r4 = new StringBuilder();
                    r4.append("BluetoothAdapter.ACTION_STATE_CHANGED prev ");
                    r4.append(r0);
                    r4.append(str8);
                    r4.append(intExtra);
                    Logging.d(str, r4.toString());
                    if (intExtra == 10) {
                        AudioRoutingController.this.sendEvent(2, 0);
                    } else if (intExtra == 12) {
                        if (AudioRoutingController.this.mBTAdapter.getProfileConnectionState(2) == 2 || AudioRoutingController.this.mBTAdapter.getProfileConnectionState(1) == 2) {
                            AudioRoutingController.this.sendEvent(2, 1);
                        }
                    }
                }
            } catch (Throwable e) {
                Logging.e(str, "BT broadcast receiver onReceive fail ", e);
            }
        }
    }

    private interface ControllerState {
        int getState();

        void onEvent(int i, int i2);

        void reset();

        void setState(int i);
    }

    private abstract class ControllerBaseState implements ControllerState {
        public int getState() {
            return 0;
        }

        private ControllerBaseState() {
        }

        public void setState(int i) {
            if (i == getState()) {
                Logging.i(AudioRoutingController.TAG, "setState: state not changed!");
                return;
            }
            AudioRoutingController audioRoutingController = AudioRoutingController.this;
            audioRoutingController.mState = audioRoutingController.changeState(i);
        }

        public void reset() {
            AudioRoutingController.this.resetAudioRouting();
        }

        public void onEvent(int i, int i2) {
            boolean z = false;
            if (i == 1) {
                AudioRoutingController.this.mHeadsetType = i2;
                i = AudioRoutingController.this;
                if (i2 >= 0) {
                    z = true;
                }
                i.mIsWiredHeadsetPlugged = z;
            } else if (i == 2) {
                i = AudioRoutingController.this;
                if (i2 == 1) {
                    z = true;
                }
                i.mIsBTHeadsetPlugged = z;
            } else if (i == 21) {
                AudioRoutingController.this.mEngineRole = i2;
            } else if (i != 22) {
                if (i == 112) {
                    AudioRoutingController.this.mUsingCommParameters = true;
                } else if (i != 113) {
                    switch (i) {
                        case 12:
                            i = AudioRoutingController.this;
                            if (i2 > 0) {
                                z = true;
                            }
                            i.mMuteLocal = z;
                            return;
                        case 13:
                            i = AudioRoutingController.this;
                            if (i2 > 0) {
                                z = true;
                            }
                            i.mMuteRemotes = z;
                            return;
                        case 14:
                            i = AudioRoutingController.this;
                            if (i2 > 0) {
                                z = true;
                            }
                            i.mVideoDisabled = z;
                            return;
                        default:
                            return;
                    }
                }
                AudioRoutingController.this.mUsingCommParameters = false;
            } else {
                i = AudioRoutingController.this;
                if (i2 > 0) {
                    z = true;
                }
                i.mPhoneInCall = z;
            }
        }
    }

    private class ControllerErrorState extends ControllerBaseState {
        public int getState() {
            return 4;
        }

        private ControllerErrorState() {
            super();
        }
    }

    private class ControllerStartState extends ControllerBaseState {
        public int getState() {
            return 1;
        }

        public ControllerStartState() {
            super();
            if (AudioRoutingController.this.mDefaultRouting == -1) {
                if (AudioRoutingController.this.mChannelProfile == 0 && AudioRoutingController.this.isAudioOnly()) {
                    AudioRoutingController.this.mDefaultRouting = 1;
                } else {
                    AudioRoutingController.this.mDefaultRouting = 3;
                }
            }
            AudioRoutingController.this.resetAudioRouting();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Monitor start: default routing: ");
            stringBuilder.append(AudioRoutingController.this.getAudioRouteDesc(AudioRoutingController.this.mDefaultRouting));
            stringBuilder.append(", current routing: ");
            stringBuilder.append(AudioRoutingController.this.getAudioRouteDesc(AudioRoutingController.this.mCurrentRouting));
            Logging.i(AudioRoutingController.TAG, stringBuilder.toString());
        }

        public void reset() {
            if (AudioRoutingController.this.mDefaultRouting == -1) {
                if (AudioRoutingController.this.mChannelProfile == 0 && AudioRoutingController.this.isAudioOnly()) {
                    AudioRoutingController.this.mDefaultRouting = 1;
                } else {
                    AudioRoutingController.this.mDefaultRouting = 3;
                }
            }
            AudioRoutingController audioRoutingController = AudioRoutingController.this;
            audioRoutingController.mOriginRouting = audioRoutingController.mDefaultRouting;
            AudioRoutingController.this.resetAudioRouting();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Monitor reset: default routing: ");
            AudioRoutingController audioRoutingController2 = AudioRoutingController.this;
            stringBuilder.append(audioRoutingController2.getAudioRouteDesc(audioRoutingController2.mDefaultRouting));
            stringBuilder.append(", current routing: ");
            audioRoutingController2 = AudioRoutingController.this;
            stringBuilder.append(audioRoutingController2.getAudioRouteDesc(audioRoutingController2.mCurrentRouting));
            Logging.i(AudioRoutingController.TAG, stringBuilder.toString());
        }

        public void onEvent(int i, int i2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("StartState: onEvent: ");
            stringBuilder.append(i);
            stringBuilder.append(", info: ");
            stringBuilder.append(i2);
            String stringBuilder2 = stringBuilder.toString();
            String str = AudioRoutingController.TAG;
            Logging.d(str, stringBuilder2);
            AudioManager access$2400 = AudioRoutingController.this.getAudioManager();
            boolean z = false;
            if (i != 1) {
                String str2 = " mIsBTHeadsetPlugged ";
                String str3 = "BT HEADSET EVENT  ";
                int i3 = 2;
                if (i == 2) {
                    if (i2 == 0) {
                        AudioRoutingController.this.mIsBTHeadsetPlugged;
                    }
                    AudioRoutingController.this.mBTHeadSetProperlySeted = false;
                    AudioRoutingController.this.mIsBTHeadsetPlugged = i2 == 1;
                    if (AudioRoutingController.this.mPhoneInCall == 0) {
                        i = new StringBuilder();
                        i.append(str3);
                        i.append(i2);
                        i.append(str2);
                        i.append(AudioRoutingController.this.mIsBTHeadsetPlugged);
                        Logging.d(str, i.toString());
                        if (AudioRoutingController.this.mIsBTHeadsetPlugged != 0) {
                            AudioRoutingController.this.doSetAudioOutputRouting(5);
                        } else if (AudioRoutingController.this.mForceSpeakerphone == 1) {
                            AudioRoutingController.this.doSetAudioOutputRouting(3);
                        } else if (AudioRoutingController.this.mForceSpeakerphone == 0) {
                            if (AudioRoutingController.this.mIsWiredHeadsetPlugged != 0) {
                                AudioRoutingController.this.doSetAudioOutputRouting(0);
                            } else {
                                AudioRoutingController.this.doSetAudioOutputRouting(1);
                            }
                        } else if (AudioRoutingController.this.mIsWiredHeadsetPlugged != 0) {
                            AudioRoutingController.this.doSetAudioOutputRouting(0);
                        } else {
                            i = AudioRoutingController.this;
                            i.doSetAudioOutputRouting(i.mOriginRouting);
                        }
                    }
                } else if (i == 3) {
                    i = AudioRoutingController.this;
                    if (i2 == 1) {
                        i3 = 1;
                    }
                    i.mBtScoState = i3;
                    if (AudioRoutingController.this.mPhoneInCall == 0) {
                        i = AudioRoutingController.this;
                        if (i2 == 1) {
                            z = true;
                        }
                        i.checkBtScoState(z);
                        if (i2 == 0) {
                            AudioRoutingController.this.resetAudioRouting();
                        }
                    }
                } else if (i != 11) {
                    if (i == 16) {
                        i = AudioRoutingController.this.getAudioManager();
                        if (i2 == 0) {
                            if (i.isBluetoothScoOn() != 0) {
                                AudioRoutingController.this.doStopBTSco(i);
                            }
                        } else if (i.isBluetoothA2dpOn() != 0) {
                            AudioRoutingController.this.doStartBTSco(i);
                        }
                    } else if (i == 21) {
                        AudioRoutingController.this.mEngineRole = i2;
                        if (AudioRoutingController.this.mPhoneInCall == 0) {
                            i = AudioRoutingController.this;
                            i.updateBluetoothSco(i.mCurrentRouting);
                        }
                    } else if (i == 22) {
                        i = new StringBuilder();
                        i.append("phone state changed: ");
                        i.append(i2);
                        Logging.i(str, i.toString());
                        i = AudioRoutingController.this;
                        if (i2 > 0) {
                            z = true;
                        }
                        i.mPhoneInCall = z;
                        if (i2 == 0) {
                            AudioRoutingController.this.resetAudioRouting();
                        } else {
                            AudioRoutingController.this.mCurrentRouting = -1;
                        }
                    } else if (i != 112) {
                        if (i != 113) {
                            super.onEvent(i, i2);
                        } else {
                            if (AudioRoutingController.this.mUsingCommParameters == 0) {
                                AudioRoutingController.this.mBTHeadSetProperlySeted;
                            }
                            AudioRoutingController.this.mBTHeadSetProperlySeted = true;
                            AudioRoutingController.this.mUsingCommParameters = false;
                            if (access$2400.isBluetoothScoOn() != 0) {
                                AudioRoutingController.this.cancelTimer();
                                AudioRoutingController.this.doStopBTSco(access$2400);
                            }
                        }
                    } else if (AudioRoutingController.this.mUsingCommParameters == 0 || AudioRoutingController.this.mBTHeadSetProperlySeted != 1) {
                        AudioRoutingController.this.mUsingCommParameters = true;
                        i = new StringBuilder();
                        i.append(str3);
                        i.append(i2);
                        i.append(str2);
                        i.append(AudioRoutingController.this.mIsBTHeadsetPlugged);
                        Logging.d(str, i.toString());
                        AudioRoutingController.this.mBTHeadSetProperlySeted = true;
                        if (AudioRoutingController.this.mNotifiedRouting == 5) {
                            if (AudioRoutingController.this.mIsBTHeadsetPlugged != 0) {
                                AudioRoutingController.this.startTimer();
                                AudioRoutingController.this.mIsBTScoStarted = true;
                                AudioRoutingController.this.doStartBTSco(access$2400);
                            } else {
                                AudioRoutingController.this.mIsBTScoStarted = false;
                                AudioRoutingController.this.resetAudioRouting();
                            }
                        }
                    }
                } else if (AudioRoutingController.this.mIsBTHeadsetPlugged == 0 && AudioRoutingController.this.mIsWiredHeadsetPlugged == 0) {
                    if (AudioRoutingController.this.mPhoneInCall == 0) {
                        if (i2 == 1) {
                            AudioRoutingController.this.doSetAudioOutputRouting(3);
                        } else if (i2 == 0) {
                            AudioRoutingController.this.doSetAudioOutputRouting(1);
                        } else {
                            AudioRoutingController.this.resetAudioRouting();
                        }
                    }
                    i = AudioRoutingController.this;
                    i.mOriginRouting = i.mCurrentRouting;
                }
            } else {
                AudioRoutingController.this.mHeadsetType = i2;
                i = AudioRoutingController.this;
                if (i2 >= 0) {
                    z = true;
                }
                i.mIsWiredHeadsetPlugged = z;
                if (AudioRoutingController.this.mPhoneInCall == 0) {
                    if (AudioRoutingController.this.mIsWiredHeadsetPlugged != 0 && AudioRoutingController.this.mCurrentRouting != i2) {
                        i = AudioRoutingController.this;
                        i.mOriginRouting = i.mCurrentRouting;
                        if (AudioRoutingController.this.mIsBTHeadsetPlugged != 0) {
                            AudioRoutingController.this.cancelTimer();
                            AudioRoutingController.this.stopBtSco();
                        }
                        AudioRoutingController.this.doSetAudioOutputRouting(i2);
                    } else if (AudioRoutingController.this.mIsBTHeadsetPlugged != 0) {
                        AudioRoutingController.this.notifyAudioRoutingChanged(5);
                    } else {
                        AudioRoutingController.this.resetAudioRouting();
                    }
                }
            }
        }
    }

    private class ControllerStopState extends ControllerBaseState {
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
            Logging.i(AudioRoutingController.TAG, "Monitor stopped");
        }

        public void reset() {
            String str = AudioRoutingController.TAG;
            Logging.i(str, "Monitor stop state, reset");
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
            Logging.i(str, "Monitor stopped");
        }

        public void onEvent(int i, int i2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("StopState: onEvent: ");
            stringBuilder.append(i);
            stringBuilder.append(", info: ");
            stringBuilder.append(i2);
            String stringBuilder2 = stringBuilder.toString();
            String str = AudioRoutingController.TAG;
            Logging.d(str, stringBuilder2);
            try {
                AudioManager access$2400 = AudioRoutingController.this.getAudioManager();
                if (i != 11) {
                    super.onEvent(i, i2);
                    return;
                }
                access$2400.setSpeakerphoneOn(i2 == 1);
                AudioRoutingController.this.mCurrentRouting = i2 == 1 ? 3 : -1;
                AudioRoutingController.this.mForceSpeakerphone = i2;
                AudioRoutingController.this.notifyAudioRoutingChanged(AudioRoutingController.this.queryCurrentAudioRouting());
            } catch (int i3) {
                Logging.e(str, "onEvent: Exception ", i3);
            }
        }
    }

    private class EventHandler extends Handler {
        public EventHandler(Looper looper) {
            super(looper);
        }

        public void handleMessage(Message message) {
            AudioRoutingController.this.mState.onEvent(message.what, message.arg1);
        }
    }

    private class HeadsetBroadcastReceiver extends BroadcastReceiver {
        private boolean isRegistered;

        private HeadsetBroadcastReceiver() {
            this.isRegistered = null;
        }

        public boolean getRegistered() {
            return this.isRegistered;
        }

        public void setRegistered(boolean z) {
            this.isRegistered = z;
        }

        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equalsIgnoreCase("android.intent.action.HEADSET_PLUG") != null) {
                context = TransferTable.COLUMN_STATE;
                if (intent.hasExtra(context)) {
                    context = intent.getIntExtra(context, -1);
                    String str = AudioRoutingController.TAG;
                    if (context == 1) {
                        if (intent.getIntExtra("microphone", -1) == 1) {
                            Logging.i(str, "Headset w/ mic connected");
                            AudioRoutingController.this.sendEvent(1, null);
                            return;
                        }
                        Logging.i(str, "Headset w/o mic connected");
                        AudioRoutingController.this.sendEvent(1, 2);
                    } else if (context == null) {
                        Logging.i(str, "Headset disconnected");
                        AudioRoutingController.this.sendEvent(1, -1);
                    } else {
                        intent = new StringBuilder();
                        intent.append("Headset unknown event detected, state=");
                        intent.append(context);
                        Logging.i(str, intent.toString());
                    }
                }
            }
        }
    }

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

    private void startTimer() {
        this.dynamic_timeout += this.mScoConnectionAttemps * 4000;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("start bluetooth timer ");
        stringBuilder.append(this.dynamic_timeout);
        Logging.d(TAG, stringBuilder.toString());
        this.mEventHandler.postDelayed(this.bluetoothTimeoutRunnable, DanmakuFactory.MIN_DANMAKU_DURATION);
    }

    private void cancelTimer() {
        Logging.d(TAG, "cancel bluetooth timer");
        this.mEventHandler.removeCallbacks(this.bluetoothTimeoutRunnable);
    }

    private ControllerState changeState(int i) {
        if (i == 2) {
            if (this.mStopState == 0) {
                this.mStopState = new ControllerStopState();
            }
            i = this.mStopState;
            if (i != 0) {
                i.reset();
            }
            return this.mStopState;
        } else if (i == 1) {
            if (this.mStartState == 0) {
                this.mStartState = new ControllerStartState();
            }
            i = this.mStartState;
            if (i != 0) {
                i.reset();
            }
            return this.mStartState;
        } else {
            if (this.mErrorState == 0) {
                this.mErrorState = new ControllerErrorState();
            }
            i = this.mErrorState;
            if (i != 0) {
                i.reset();
            }
            return this.mErrorState;
        }
    }

    public AudioRoutingController(Context context, AudioRoutingListener audioRoutingListener) {
        this.mContext = new WeakReference(context);
        this.mListener = new WeakReference(audioRoutingListener);
    }

    public int initialize() {
        CharSequence charSequence = "android.media.ACTION_SCO_AUDIO_STATE_UPDATED";
        String str = TAG;
        Logging.i(str, "initialize +");
        Context context = (Context) this.mContext.get();
        if (context == null) {
            Logging.e(str, "context has been GCed");
            return -1;
        }
        AudioManager audioManager = getAudioManager();
        if (audioManager == null) {
            Logging.e(str, "invalid context: can't get AudioManager");
            return -1;
        }
        Looper myLooper = Looper.myLooper();
        if (myLooper != null) {
            this.mEventHandler = new EventHandler(myLooper);
        } else {
            myLooper = Looper.getMainLooper();
            if (myLooper != null) {
                this.mEventHandler = new EventHandler(myLooper);
            } else {
                this.mEventHandler = null;
            }
        }
        if (this.mHeadsetReceiver == null) {
            this.mHeadsetReceiver = new HeadsetBroadcastReceiver();
        }
        this.mIsWiredHeadsetPlugged = audioManager.isWiredHeadsetOn();
        this.mState = changeState(2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Headset setup: Plugged = ");
        stringBuilder.append(this.mIsWiredHeadsetPlugged);
        Logging.i(str, stringBuilder.toString());
        if (!this.mHeadsetReceiver.getRegistered()) {
            context.registerReceiver(this.mHeadsetReceiver, new IntentFilter("android.intent.action.HEADSET_PLUG"));
            this.mHeadsetReceiver.setRegistered(true);
        }
        String str2 = "android.permission.BLUETOOTH";
        if (VERSION.SDK_INT >= 11 || context.checkPermission(str2, Process.myPid(), Process.myUid()) == 0) {
            if (this.mBTHeadsetListener != null) {
                Logging.w(str, "Bluetooth service Listener already been initialized");
            } else {
                try {
                    this.mBTHeadsetListener = new ServiceListener() {
                        public void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("onServiceConnected ");
                            stringBuilder.append(i);
                            stringBuilder.append(" =? headset(");
                            stringBuilder.append(1);
                            stringBuilder.append(")");
                            String stringBuilder2 = stringBuilder.toString();
                            String str = AudioRoutingController.TAG;
                            Logging.i(str, stringBuilder2);
                            if (i == 1) {
                                stringBuilder = new StringBuilder();
                                stringBuilder.append("on BT service connected: ");
                                stringBuilder.append(i);
                                stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                                stringBuilder.append(bluetoothProfile);
                                Logging.i(str, stringBuilder.toString());
                                AudioRoutingController.this.mBTHeadset = (BluetoothHeadset) bluetoothProfile;
                            }
                        }

                        public void onServiceDisconnected(int i) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("onServiceDisconnected ");
                            stringBuilder.append(i);
                            stringBuilder.append(" =? headset(");
                            stringBuilder.append(1);
                            stringBuilder.append(")");
                            String stringBuilder2 = stringBuilder.toString();
                            String str = AudioRoutingController.TAG;
                            Logging.i(str, stringBuilder2);
                            if (i == 1) {
                                stringBuilder = new StringBuilder();
                                stringBuilder.append("on BT service disconnected: ");
                                stringBuilder.append(i);
                                Logging.i(str, stringBuilder.toString());
                                AudioRoutingController.this.cancelTimer();
                                AudioRoutingController.this.mBTHeadset = null;
                            }
                        }
                    };
                } catch (Exception e) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("initialize failed: unable to create BluetoothProfile.ServiceListener, err=");
                    stringBuilder2.append(e.getMessage());
                    Logging.e(str, stringBuilder2.toString());
                }
            }
            if (hasPermission(context, str2)) {
                try {
                    if (this.mBTHeadsetReceiver == null) {
                        this.mBTHeadsetReceiver = new BTHeadsetBroadcastReceiver();
                    }
                    this.mBTAdapter = BluetoothAdapter.getDefaultAdapter();
                    if (this.mBTAdapter == null || this.mBTHeadsetListener == null) {
                        Logging.e(str, "initialize: failed to get bluetooth adapter!!");
                        return 0;
                    }
                    this.mBTAdapter.getProfileProxy(context, this.mBTHeadsetListener, 1);
                    if (2 == this.mBTAdapter.getProfileConnectionState(1)) {
                        this.mIsBTHeadsetPlugged = true;
                    }
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("BT headset setup: BTHeadsetPlugged = ");
                    stringBuilder3.append(this.mIsBTHeadsetPlugged);
                    stringBuilder3.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                    stringBuilder3.append(this.mBTHeadset);
                    Logging.i(str, stringBuilder3.toString());
                    IntentFilter intentFilter = new IntentFilter("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
                    intentFilter.addAction("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED");
                    intentFilter.addAction(charSequence);
                    intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
                    if (!this.mBTHeadsetReceiver.getRegistered()) {
                        Intent registerReceiver = context.registerReceiver(this.mBTHeadsetReceiver, intentFilter);
                        this.mBTHeadsetReceiver.setRegistered(true);
                        if (registerReceiver != null && TextUtils.equals(registerReceiver.getAction(), charSequence)) {
                            if (registerReceiver.getIntExtra("android.media.extra.SCO_AUDIO_STATE", 0) != 1) {
                                Logging.i(str, "initial Bluetooth SCO device unconnected");
                                this.mBtScoState = 3;
                            } else {
                                Logging.i(str, "initial Bluetooth SCO device connected");
                                this.mBtScoState = 1;
                            }
                        }
                    }
                    Logging.i(str, "initialize -");
                    return 0;
                } catch (Exception e2) {
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append("unable to create BluetoothHeadsetBroadcastReceiver, err:");
                    stringBuilder4.append(e2.getMessage());
                    Logging.e(str, stringBuilder4.toString());
                }
            } else {
                Logging.w(str, "lacks BLUETOOTH permission");
                return 0;
            }
        }
        Logging.w(str, "do not support BT monitoring on this device");
        return 0;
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
        String str = TAG;
        Logging.d(str, "uninitialize");
        try {
            clearBTResource();
            Context context = (Context) this.mContext.get();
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
        } catch (Throwable e) {
            Logging.e(str, "AudioRoutingController uninitialize fail: ", e);
        }
    }

    public void startMonitoring(int i, int i2) {
        if (1 == this.mState.getState()) {
            Logging.i(TAG, "state not changed!");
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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("sendEvent: [");
        stringBuilder.append(i);
        stringBuilder.append("], extra arg: ");
        stringBuilder.append(i2);
        stringBuilder.append("... ");
        stringBuilder.append(this.mEventHandler);
        Logging.d(TAG, stringBuilder.toString());
        Handler handler = this.mEventHandler;
        if (handler != null) {
            this.mEventHandler.sendMessage(handler.obtainMessage(i, i2, 0));
        }
    }

    public void clearListenerNativeHandle() {
        String str = TAG;
        Logging.d(str, "clearListenerNativeHandle");
        AudioRoutingListener audioRoutingListener = (AudioRoutingListener) this.mListener.get();
        if (audioRoutingListener != null) {
            audioRoutingListener.onAudioRoutingDestroyed();
        } else {
            Logging.w(str, "failed to get audio routing listener");
        }
    }

    private boolean isAudioOnly() {
        if (!this.mVideoDisabled) {
            if (!this.mMuteLocal || !this.mMuteRemotes) {
                return false;
            }
        }
        return true;
    }

    private AudioManager getAudioManager() {
        Context context = (Context) this.mContext.get();
        if (context == null) {
            return null;
        }
        return (AudioManager) context.getSystemService("audio");
    }

    private void notifyAudioRoutingChanged(int i) {
        AudioRoutingListener audioRoutingListener = (AudioRoutingListener) this.mListener.get();
        if (audioRoutingListener == null) {
            Logging.w(TAG, "failed to get audio routing listener");
        } else if (this.mLastNotifiedRouting != i) {
            audioRoutingListener.onAudioRoutingChanged(i);
            this.mLastNotifiedRouting = i;
        }
    }

    private int doSetAudioOutputRouting(int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("set audio output routing from ");
        stringBuilder.append(getAudioRouteDesc(this.mCurrentRouting));
        stringBuilder.append(" to ");
        stringBuilder.append(getAudioRouteDesc(i));
        String stringBuilder2 = stringBuilder.toString();
        String str = TAG;
        Logging.i(str, stringBuilder2);
        try {
            AudioManager audioManager = getAudioManager();
            if (i != 5) {
                audioManager.setSpeakerphoneOn(false);
                audioManager.setSpeakerphoneOn(i == 3);
            }
            if (queryCurrentAudioRouting() != i) {
                int queryCurrentAudioRouting = queryCurrentAudioRouting();
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("different audio routing from target ");
                stringBuilder3.append(i);
                stringBuilder3.append(", actual routing: ");
                stringBuilder3.append(queryCurrentAudioRouting);
                stringBuilder3.append("[");
                stringBuilder3.append(getAudioRouteDesc(queryCurrentAudioRouting));
                stringBuilder3.append("]");
                Logging.i(str, stringBuilder3.toString());
            }
            updateBluetoothSco(i);
            this.mCurrentRouting = i;
            this.mNotifiedRouting = i;
            notifyAudioRoutingChanged(i);
            i = new StringBuilder();
            i.append("audio routing changed to ");
            i.append(getAudioRouteDesc(this.mCurrentRouting));
            Logging.i(str, i.toString());
        } catch (int i2) {
            Logging.e(str, "set audio output routing failed:", i2);
        }
        return 0;
    }

    private int updateBluetoothSco(int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("updateBluetoothSco sco started: ");
        stringBuilder.append(this.mIsBTScoStarted);
        stringBuilder.append(", audio route target: ");
        stringBuilder.append(i);
        String str = "[";
        stringBuilder.append(str);
        stringBuilder.append(getAudioRouteDesc(i));
        stringBuilder.append("] current: ");
        stringBuilder.append(this.mCurrentRouting);
        stringBuilder.append(str);
        stringBuilder.append(getAudioRouteDesc(this.mCurrentRouting));
        stringBuilder.append("], engine role: ");
        stringBuilder.append(this.mEngineRole);
        stringBuilder.append("mUsing  ");
        stringBuilder.append(this.mUsingCommParameters);
        stringBuilder.append(" mBTHeadSetProperlySeted ");
        stringBuilder.append(this.mBTHeadSetProperlySeted);
        Logging.d(TAG, stringBuilder.toString());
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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("try to opening bt sco ");
        stringBuilder.append(this.mScoConnectionAttemps);
        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuilder.append(mode);
        String str = "[";
        stringBuilder.append(str);
        stringBuilder.append(modeAsString(mode));
        stringBuilder.append("] ");
        stringBuilder.append(this.mBtScoState);
        stringBuilder.append(str);
        stringBuilder.append(btStateAsString(this.mBtScoState));
        stringBuilder.append("] sco on: ");
        stringBuilder.append(audioManager.isBluetoothScoOn());
        String stringBuilder2 = stringBuilder.toString();
        String str2 = TAG;
        Logging.i(str2, stringBuilder2);
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("Off call sco support = ");
        stringBuilder3.append(audioManager.isBluetoothScoAvailableOffCall());
        Logging.d(str2, stringBuilder3.toString());
        this.mBtScoState = 0;
        this.mScoConnectionAttemps++;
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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unknown ");
        stringBuilder.append(i);
        return stringBuilder.toString();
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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unknown ");
        stringBuilder.append(i);
        return stringBuilder.toString();
    }

    private void doStartBTSco(AudioManager audioManager) {
        String str = "]";
        String str2 = "[";
        String str3 = ConstantUtils.PLACEHOLDER_STR_ONE;
        String str4 = TAG;
        try {
            int mode = audioManager.getMode();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("doStartBTSco ");
            stringBuilder.append(VERSION.SDK_INT);
            stringBuilder.append(" sco on: ");
            stringBuilder.append(audioManager.isBluetoothScoOn());
            stringBuilder.append(str3);
            stringBuilder.append(mode);
            stringBuilder.append(str2);
            stringBuilder.append(modeAsString(mode));
            stringBuilder.append(str);
            Logging.i(str4, stringBuilder.toString());
            if (VERSION.SDK_INT < 22) {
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
        } catch (Throwable e4) {
            Logging.e(str4, "doStartBTSco fail ", e4);
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("doStartBTSco done sco on: ");
        stringBuilder2.append(audioManager.isBluetoothScoOn());
        stringBuilder2.append(str3);
        stringBuilder2.append(audioManager.getMode());
        stringBuilder2.append(str2);
        stringBuilder2.append(modeAsString(audioManager.getMode()));
        stringBuilder2.append(str);
        Logging.d(str4, stringBuilder2.toString());
    }

    private void doStopBTSco(AudioManager audioManager) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("doStopBTSco ");
        stringBuilder.append(VERSION.SDK_INT);
        stringBuilder.append(" sco on: ");
        stringBuilder.append(audioManager.isBluetoothScoOn());
        Logging.i(TAG, stringBuilder.toString());
        audioManager.setBluetoothScoOn(false);
        audioManager.stopBluetoothSco();
        audioManager = this.mBTHeadset;
        if (audioManager != null) {
            try {
                audioManager.getClass().getMethod("disconnectAudio", new Class[0]).invoke(this.mBTHeadset, new Object[0]);
            } catch (AudioManager audioManager2) {
                audioManager2.printStackTrace();
            } catch (AudioManager audioManager22) {
                audioManager22.printStackTrace();
            } catch (AudioManager audioManager222) {
                audioManager222.printStackTrace();
            }
        }
        audioManager222 = VERSION.SDK_INT;
    }

    private void stopBtSco() {
        AudioManager audioManager = getAudioManager();
        int mode = audioManager.getMode();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("try to stopping bt sco ");
        stringBuilder.append(mode);
        String str = "[";
        stringBuilder.append(str);
        stringBuilder.append(modeAsString(mode));
        stringBuilder.append("] ");
        stringBuilder.append(this.mBtScoState);
        stringBuilder.append(str);
        stringBuilder.append(btStateAsString(this.mBtScoState));
        stringBuilder.append("] sco on: ");
        stringBuilder.append(audioManager.isBluetoothScoOn());
        Logging.i(TAG, stringBuilder.toString());
        if (audioManager.isBluetoothScoOn()) {
            this.mBtScoState = 2;
        } else {
            this.mBtScoState = 3;
        }
        doStopBTSco(audioManager);
    }

    private void checkBtScoState(boolean z) {
        this.mScoConnectionAttemps = false;
    }

    private void bluetoothTimeout() {
        AudioManager audioManager = getAudioManager();
        BluetoothHeadset bluetoothHeadset = this.mBTHeadset;
        String str = TAG;
        if (bluetoothHeadset == null) {
            Logging.w(str, "no bluetooth profile connected");
            return;
        }
        boolean z;
        List connectedDevices = bluetoothHeadset.getConnectedDevices();
        StringBuilder stringBuilder;
        if (connectedDevices.size() > 0) {
            BluetoothDevice bluetoothDevice = (BluetoothDevice) connectedDevices.get(0);
            Object obj = null;
            if (VERSION.SDK_INT <= 26) {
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
            if (!this.mBTHeadset.isAudioConnected(bluetoothDevice)) {
                if (obj == null || !((Boolean) obj).booleanValue()) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("SCO is not connected with ");
                    stringBuilder.append(bluetoothDevice.getName());
                    Logging.d(str, stringBuilder.toString());
                }
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append("SCO connected with ");
            stringBuilder.append(bluetoothDevice.getName());
            Logging.d(str, stringBuilder.toString());
            z = true;
            if (this.mScoConnectionAttemps >= 5) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("attemps trying, bt sco started: ");
                stringBuilder.append(this.mIsBTScoStarted);
                stringBuilder.append(" sco connected: ");
                stringBuilder.append(z);
                stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                stringBuilder.append(this.mScoConnectionAttemps);
                stringBuilder.append(" times ");
                stringBuilder.append(this.mBtScoState);
                stringBuilder.append("[");
                stringBuilder.append(btStateAsString(this.mBtScoState));
                stringBuilder.append("]");
                Logging.d(str, stringBuilder.toString());
                if (this.mIsBTScoStarted && !z) {
                    startTimer();
                    this.mScoConnectionAttemps++;
                    stopBtSco();
                    audioManager.stopBluetoothSco();
                    doStartBTSco(audioManager);
                }
            } else {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("start bluetooth sco timeout, actual routing: ");
                stringBuilder2.append(queryCurrentAudioRouting());
                Logging.e(str, stringBuilder2.toString());
                this.mScoConnectionAttemps = 0;
                if (this.mListener.get() != null) {
                    ((AudioRoutingListener) this.mListener.get()).onAudioRoutingError(1030);
                }
                resetAudioRouting();
            }
        }
        Logging.w(str, "no bluetooth device connected.");
        z = false;
        if (this.mScoConnectionAttemps >= 5) {
            StringBuilder stringBuilder22 = new StringBuilder();
            stringBuilder22.append("start bluetooth sco timeout, actual routing: ");
            stringBuilder22.append(queryCurrentAudioRouting());
            Logging.e(str, stringBuilder22.toString());
            this.mScoConnectionAttemps = 0;
            if (this.mListener.get() != null) {
                ((AudioRoutingListener) this.mListener.get()).onAudioRoutingError(1030);
            }
            resetAudioRouting();
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append("attemps trying, bt sco started: ");
            stringBuilder.append(this.mIsBTScoStarted);
            stringBuilder.append(" sco connected: ");
            stringBuilder.append(z);
            stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            stringBuilder.append(this.mScoConnectionAttemps);
            stringBuilder.append(" times ");
            stringBuilder.append(this.mBtScoState);
            stringBuilder.append("[");
            stringBuilder.append(btStateAsString(this.mBtScoState));
            stringBuilder.append("]");
            Logging.d(str, stringBuilder.toString());
            startTimer();
            this.mScoConnectionAttemps++;
            stopBtSco();
            audioManager.stopBluetoothSco();
            doStartBTSco(audioManager);
        }
    }

    private void resetAudioRouting() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("default routing: ");
        stringBuilder.append(getAudioRouteDesc(this.mDefaultRouting));
        stringBuilder.append(" bluetooth ");
        stringBuilder.append(this.mIsBTHeadsetPlugged);
        String str = ", current routing: ";
        stringBuilder.append(str);
        stringBuilder.append(getAudioRouteDesc(this.mCurrentRouting));
        String str2 = ", actual system routing: ";
        stringBuilder.append(str2);
        stringBuilder.append(getAudioRouteDesc(queryCurrentAudioRouting()));
        String stringBuilder2 = stringBuilder.toString();
        String str3 = TAG;
        Logging.i(str3, stringBuilder2);
        String str4 = ", target routing: ";
        if (this.mForceSpeakerphone == 1) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("reset(force) audio routing, default routing: ");
            stringBuilder.append(getAudioRouteDesc(this.mDefaultRouting));
            stringBuilder.append(str);
            stringBuilder.append(getAudioRouteDesc(this.mCurrentRouting));
            stringBuilder.append(str4);
            stringBuilder.append(getAudioRouteDesc(3));
            stringBuilder.append(", actual system routing:");
            stringBuilder.append(getAudioRouteDesc(queryCurrentAudioRouting()));
            Logging.i(str3, stringBuilder.toString());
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
            queryCurrentAudioRouting = 5;
        } else if (this.mIsWiredHeadsetPlugged) {
            queryCurrentAudioRouting = this.mHeadsetType;
        } else {
            queryCurrentAudioRouting = this.mOriginRouting;
        }
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("reset audio routing, default routing: ");
        stringBuilder3.append(getAudioRouteDesc(this.mDefaultRouting));
        stringBuilder3.append(str);
        stringBuilder3.append(getAudioRouteDesc(this.mCurrentRouting));
        stringBuilder3.append(str4);
        stringBuilder3.append(getAudioRouteDesc(queryCurrentAudioRouting));
        stringBuilder3.append(str2);
        stringBuilder3.append(getAudioRouteDesc(queryCurrentAudioRouting()));
        Logging.i(str3, stringBuilder3.toString());
        if (this.mCurrentRouting != queryCurrentAudioRouting || queryCurrentAudioRouting() != this.mCurrentRouting) {
            doSetAudioOutputRouting(queryCurrentAudioRouting);
        }
    }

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
        } catch (Throwable e) {
            Logging.e(TAG, "fatal error @queryCurrentAudioRouting", e);
            return -1;
        }
    }

    protected boolean hasPermission(Context context, String str) {
        return context.checkPermission(str, Process.myPid(), Process.myUid()) == null ? true : null;
    }
}
