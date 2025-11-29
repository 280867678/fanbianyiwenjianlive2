package com.dlna.upnp;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.util.Log;
import com.dlna.upnp.control.ClingPlayControl;
import com.dlna.upnp.control.callback.ControlCallback;
import com.dlna.upnp.entity.ClingDevice;
import com.dlna.upnp.entity.ClingDeviceList;
import com.dlna.upnp.entity.IDevice;
import com.dlna.upnp.entity.IResponse;
import com.dlna.upnp.listener.BrowseRegistryListener;
import com.dlna.upnp.listener.DeviceListChangedListener;
import com.dlna.upnp.service.ClingUpnpService;
import com.dlna.upnp.service.manager.ClingManager;
import com.dlna.upnp.service.manager.DeviceManager;
import com.dlna.upnp.util.Utils;
import com.slzhibo.library.utils.DateUtils;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.fourthline.cling.model.meta.Device;

/* loaded from: classes6.dex */
public class AndroidUpnpMrg {
    public static final int ERROR_ACTION = 165;
    public static final int GET_POSITION_INFO_ACTION = 165;
    private static AndroidUpnpMrg INSTANCE = null;
    public static final int PAUSE_ACTION = 162;
    public static final int PLAY_ACTION = 161;
    public static final int STOP_ACTION = 163;
    private static final String TAG = "AndroidUpnpMrg";
    public static final int TRANSITIONING_ACTION = 164;
    private Context mContext;
    private StateChangeListener mStateListener;
    private BroadcastReceiver mTransportStateBroadcastReceiver;
    private Handler mHandler = new InnerHandler();
    public ClingPlayControl mClingPlayControl = new ClingPlayControl();
    private BrowseRegistryListener mBrowseRegistryListener = new BrowseRegistryListener();
    private ServiceConnection mUpnpServiceConnection = new ServiceConnection() { // from class: com.dlna.upnp.AndroidUpnpMrg.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Log.e(AndroidUpnpMrg.TAG, "mUpnpServiceConnection onServiceConnected");
            ClingUpnpService service = ((ClingUpnpService.LocalBinder) iBinder).getService();
            ClingManager instance = ClingManager.getInstance();
            instance.setUpnpService(service);
            instance.setDeviceManager(new DeviceManager());
            instance.getRegistry().addListener(AndroidUpnpMrg.this.mBrowseRegistryListener);
            instance.searchDevices();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.e(AndroidUpnpMrg.TAG, "mUpnpServiceConnection onServiceDisconnected");
            ClingManager.getInstance().setUpnpService(null);
        }
    };

    /* loaded from: classes6.dex */
    public interface GetDevicesBack {
        void getDevices(List<String> list, List<String> list2, long j);
    }

    /* loaded from: classes6.dex */
    public interface StateChangeListener {
        void onStateChange(boolean z, String str);
    }

    public void setmStateListener(StateChangeListener stateChangeListener) {
        this.mStateListener = stateChangeListener;
    }

    private AndroidUpnpMrg() {
    }

    public static AndroidUpnpMrg getInstance() {
        if (Utils.isNull(INSTANCE)) {
            INSTANCE = new AndroidUpnpMrg();
        }
        return INSTANCE;
    }

    public void init(Context context) {
        this.mContext = context;
        initListeners();
        bindServices(this.mContext);
        registerReceivers();
    }

    private void registerReceivers() {
        this.mTransportStateBroadcastReceiver = new TransportStateBroadcastReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(Intents.ACTION_PLAYING);
        intentFilter.addAction(Intents.ACTION_PAUSED_PLAYBACK);
        intentFilter.addAction(Intents.ACTION_STOPPED);
        intentFilter.addAction(Intents.ACTION_TRANSITIONING);
        this.mContext.registerReceiver(this.mTransportStateBroadcastReceiver, intentFilter);
    }

    private void bindServices(Context context) {
        this.mContext.bindService(new Intent(context, ClingUpnpService.class), this.mUpnpServiceConnection, 1);
    }

    public void onDestroy() {
        this.mHandler.removeCallbacksAndMessages(null);
        this.mContext.unbindService(this.mUpnpServiceConnection);
        this.mContext.unregisterReceiver(this.mTransportStateBroadcastReceiver);
        ClingManager.getInstance().destroy();
        ClingDeviceList.getInstance().destroy();
    }

    public boolean getDevicesCanCallBack() {
        return Config.getInstance().getHasRelTimePosCallback();
    }

    private void initListeners() {
        this.mBrowseRegistryListener.setOnDeviceListChangedListener(new DeviceListChangedListener() { // from class: com.dlna.upnp.AndroidUpnpMrg.2
            @Override // com.dlna.upnp.listener.DeviceListChangedListener
            public void onDeviceAdded(IDevice iDevice) {
                String friendlyName = ((ClingDevice) iDevice).getDevice().getDetails().getFriendlyName();
                String format = new SimpleDateFormat(DateUtils.C_TIME_PATTON_DEFAULT).format(Long.valueOf(System.currentTimeMillis()));
                PrintStream printStream = System.out;
                printStream.println("-----> 设备监听  发现设备--》" + friendlyName + " 时间->" + format);
            }

            @Override // com.dlna.upnp.listener.DeviceListChangedListener
            public void onDeviceRemoved(IDevice iDevice) {
                String friendlyName = ((ClingDevice) iDevice).getDevice().getDetails().getFriendlyName();
                String format = new SimpleDateFormat(DateUtils.C_TIME_PATTON_DEFAULT).format(Long.valueOf(System.currentTimeMillis()));
                PrintStream printStream = System.out;
                printStream.println("-----> 设备监听  去除设备--》" + friendlyName + " 时间->" + format);
            }
        });
    }

    public void setSelectedDevice(int i) {
        StateChangeListener stateChangeListener;
        Collection<ClingDevice> clingDeviceList = ClingDeviceList.getInstance().getClingDeviceList();
        if (Utils.isNull(clingDeviceList)) {
            StateChangeListener stateChangeListener2 = this.mStateListener;
            if (stateChangeListener2 != null) {
                stateChangeListener2.onStateChange(false, "");
            }
        } else if (i >= clingDeviceList.size() || i < 0) {
            StateChangeListener stateChangeListener3 = this.mStateListener;
            if (stateChangeListener3 != null) {
                stateChangeListener3.onStateChange(false, "");
            }
        } else {
            ClingDevice clingDevice = (ClingDevice) clingDeviceList.toArray()[i];
            if (Utils.isNull(clingDevice)) {
                StateChangeListener stateChangeListener4 = this.mStateListener;
                if (stateChangeListener4 != null) {
                    stateChangeListener4.onStateChange(false, "");
                    return;
                }
                return;
            }
            ClingManager.getInstance().setSelectedDevice(clingDevice);
            Device device = clingDevice.getDevice();
            if (!Utils.isNull(device) && (stateChangeListener = this.mStateListener) != null) {
                stateChangeListener.onStateChange(true, device.getDetails().getFriendlyName());
            }
        }
    }

    public void stop() {
        this.mClingPlayControl.stop(new ControlCallback() { // from class: com.dlna.upnp.AndroidUpnpMrg.3
            @Override // com.dlna.upnp.control.callback.ControlCallback
            public void success(IResponse iResponse) {
                Log.e(AndroidUpnpMrg.TAG, "stop success");
                if (AndroidUpnpMrg.this.mStateListener != null) {
                    AndroidUpnpMrg.this.mStateListener.onStateChange(true, iResponse.toString());
                }
            }

            @Override // com.dlna.upnp.control.callback.ControlCallback
            public void fail(IResponse iResponse) {
                Log.e(AndroidUpnpMrg.TAG, "stop fail");
                if (AndroidUpnpMrg.this.mStateListener != null) {
                    AndroidUpnpMrg.this.mStateListener.onStateChange(false, iResponse.toString());
                }
            }
        });
    }

    public void play() {
        this.mClingPlayControl.play(new ControlCallback() { // from class: com.dlna.upnp.AndroidUpnpMrg.4
            @Override // com.dlna.upnp.control.callback.ControlCallback
            public void success(IResponse iResponse) {
                Log.e(AndroidUpnpMrg.TAG, "play success");
            }

            @Override // com.dlna.upnp.control.callback.ControlCallback
            public void fail(IResponse iResponse) {
                Log.e(AndroidUpnpMrg.TAG, "play fail");
                AndroidUpnpMrg.this.mHandler.sendEmptyMessage(165);
            }
        });
    }

    public void playNew(String str, String str2, String str3, String str4) {
        this.mClingPlayControl.playNew(str, str2, str3, str4, new ControlCallback() { // from class: com.dlna.upnp.AndroidUpnpMrg.5
            @Override // com.dlna.upnp.control.callback.ControlCallback
            public void success(IResponse iResponse) {
                Log.e(AndroidUpnpMrg.TAG, "play success");
                ClingManager.getInstance().registerAVTransport(AndroidUpnpMrg.this.mContext);
                ClingManager.getInstance().registerRenderingControl(AndroidUpnpMrg.this.mContext);
                if (AndroidUpnpMrg.this.mStateListener != null) {
                    AndroidUpnpMrg.this.mStateListener.onStateChange(true, iResponse.toString());
                }
            }

            @Override // com.dlna.upnp.control.callback.ControlCallback
            public void fail(IResponse iResponse) {
                Log.e(AndroidUpnpMrg.TAG, "play fail");
                AndroidUpnpMrg.this.mHandler.sendEmptyMessage(165);
                if (AndroidUpnpMrg.this.mStateListener != null) {
                    AndroidUpnpMrg.this.mStateListener.onStateChange(false, iResponse.toString());
                }
            }
        });
    }

    /* loaded from: classes6.dex */
    private final class InnerHandler extends Handler {
        private InnerHandler() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            switch (message.what) {
                case 161:
                    Log.i(AndroidUpnpMrg.TAG, "Execute PLAY_ACTION");
                    AndroidUpnpMrg.this.mClingPlayControl.setCurrentState(1);
                    return;
                case 162:
                    Log.i(AndroidUpnpMrg.TAG, "Execute PAUSE_ACTION");
                    AndroidUpnpMrg.this.mClingPlayControl.setCurrentState(2);
                    return;
                case 163:
                    Log.i(AndroidUpnpMrg.TAG, "Execute STOP_ACTION");
                    AndroidUpnpMrg.this.mClingPlayControl.setCurrentState(3);
                    return;
                case 164:
                    Log.i(AndroidUpnpMrg.TAG, "Execute TRANSITIONING_ACTION");
                    return;
                case 165:
                    Log.e(AndroidUpnpMrg.TAG, "Execute ERROR_ACTION");
                    return;
                default:
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes6.dex */
    public class TransportStateBroadcastReceiver extends BroadcastReceiver {
        private TransportStateBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            String str = AndroidUpnpMrg.TAG;
            Log.e(str, "Receive playback intent:" + action);
            if (Intents.ACTION_PLAYING.equals(action)) {
                AndroidUpnpMrg.this.mHandler.sendEmptyMessage(161);
                Config.getInstance().setHasRelTimePosCallback(true);
            } else if (Intents.ACTION_PAUSED_PLAYBACK.equals(action)) {
                AndroidUpnpMrg.this.mHandler.sendEmptyMessage(162);
            } else if (Intents.ACTION_STOPPED.equals(action)) {
                AndroidUpnpMrg.this.mHandler.sendEmptyMessage(163);
            } else if (Intents.ACTION_TRANSITIONING.equals(action)) {
                AndroidUpnpMrg.this.mHandler.sendEmptyMessage(164);
            }
        }
    }

    public void pause() {
        this.mClingPlayControl.pause(new ControlCallback() { // from class: com.dlna.upnp.AndroidUpnpMrg.6
            @Override // com.dlna.upnp.control.callback.ControlCallback
            public void success(IResponse iResponse) {
                Log.e(AndroidUpnpMrg.TAG, "pause success");
            }

            @Override // com.dlna.upnp.control.callback.ControlCallback
            public void fail(IResponse iResponse) {
                Log.e(AndroidUpnpMrg.TAG, "pause fail");
            }
        });
    }

    public void seek(int i) {
        this.mClingPlayControl.seek(i, new ControlCallback() { // from class: com.dlna.upnp.AndroidUpnpMrg.7
            @Override // com.dlna.upnp.control.callback.ControlCallback
            public void success(IResponse iResponse) {
                Log.e(AndroidUpnpMrg.TAG, "seek success");
            }

            @Override // com.dlna.upnp.control.callback.ControlCallback
            public void fail(IResponse iResponse) {
                Log.e(AndroidUpnpMrg.TAG, "seek fail");
            }
        });
    }

    public String getSelectedDeviceName() {
        ClingDevice clingDevice = (ClingDevice) ClingManager.getInstance().getSelectedDevice();
        if (Utils.isNull(clingDevice)) {
            return "";
        }
        Device device = clingDevice.getDevice();
        return Utils.isNull(device) ? "" : device.getDetails().getFriendlyName();
    }

    public static void getDevices(final GetDevicesBack getDevicesBack) {
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        new CountDownTimer(10000L, 1000L) { // from class: com.dlna.upnp.AndroidUpnpMrg.8
            @Override // android.os.CountDownTimer
            public void onTick(long j) {
                Collection<ClingDevice> clingDeviceList = ClingDeviceList.getInstance().getClingDeviceList();
                if (clingDeviceList != null) {
                    arrayList.clear();
                    for (ClingDevice clingDevice : clingDeviceList) {
                        Device device = clingDevice.getDevice();
                        if (device != null) {
                            arrayList.add(device.getDetails().getFriendlyName());
                            arrayList2.add(device.getDisplayString());
                        }
                    }
                    getDevicesBack.getDevices(arrayList2, arrayList, j / 1000);
                }
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                getDevicesBack.getDevices(arrayList2, arrayList, -1L);
            }
        }.start();
    }
}
