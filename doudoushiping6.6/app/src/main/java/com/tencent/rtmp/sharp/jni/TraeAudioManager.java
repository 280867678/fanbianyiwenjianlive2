package com.tencent.rtmp.sharp.jni;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import com.alipay.sdk.util.C2794j;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.rtmp.sharp.jni.TraeMediaPlayer;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.commonsdk.internal.C15987c;
import com.umeng.socialize.net.dplus.C16398a;
import com.xiaomi.mipush.sdk.C16737c;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import tv.cjump.jni.DeviceUtils;

@SuppressLint({"NewApi"})
/* loaded from: classes5.dex */
public class TraeAudioManager extends BroadcastReceiver {
    public static final String ACTION_TRAEAUDIOMANAGER_NOTIFY = "com.tencent.sharp.ACTION_TRAEAUDIOMANAGER_NOTIFY";
    public static final String ACTION_TRAEAUDIOMANAGER_REQUEST = "com.tencent.sharp.ACTION_TRAEAUDIOMANAGER_REQUEST";
    public static final String ACTION_TRAEAUDIOMANAGER_RES = "com.tencent.sharp.ACTION_TRAEAUDIOMANAGER_RES";
    static final int AUDIO_DEVICE_OUT_BLUETOOTH_A2DP = 128;
    static final int AUDIO_DEVICE_OUT_BLUETOOTH_A2DP_HEADPHONES = 256;
    static final int AUDIO_DEVICE_OUT_BLUETOOTH_A2DP_SPEAKER = 512;
    static final int AUDIO_DEVICE_OUT_BLUETOOTH_SCO = 16;
    static final int AUDIO_DEVICE_OUT_BLUETOOTH_SCO_CARKIT = 64;
    static final int AUDIO_DEVICE_OUT_BLUETOOTH_SCO_HEADSET = 32;
    static final int AUDIO_DEVICE_OUT_EARPIECE = 1;
    static final int AUDIO_DEVICE_OUT_SPEAKER = 2;
    static final int AUDIO_DEVICE_OUT_WIRED_HEADPHONE = 8;
    static final int AUDIO_DEVICE_OUT_WIRED_HEADSET = 4;
    public static final int AUDIO_MANAGER_ACTIVE_NONE = 0;
    public static final int AUDIO_MANAGER_ACTIVE_RING = 2;
    public static final int AUDIO_MANAGER_ACTIVE_VOICECALL = 1;
    static final String AUDIO_PARAMETER_STREAM_ROUTING = "routing";
    public static final String CONNECTDEVICE_DEVICENAME = "CONNECTDEVICE_DEVICENAME";
    public static final String CONNECTDEVICE_RESULT_DEVICENAME = "CONNECTDEVICE_RESULT_DEVICENAME";
    public static final String DEVICE_BLUETOOTHHEADSET = "DEVICE_BLUETOOTHHEADSET";
    public static final String DEVICE_EARPHONE = "DEVICE_EARPHONE";
    public static final String DEVICE_NONE = "DEVICE_NONE";
    public static final String DEVICE_SPEAKERPHONE = "DEVICE_SPEAKERPHONE";
    public static final int DEVICE_STATUS_CONNECTED = 2;
    public static final int DEVICE_STATUS_CONNECTING = 1;
    public static final int DEVICE_STATUS_DISCONNECTED = 0;
    public static final int DEVICE_STATUS_DISCONNECTING = 3;
    public static final int DEVICE_STATUS_ERROR = -1;
    public static final int DEVICE_STATUS_UNCHANGEABLE = 4;
    public static final String DEVICE_WIREDHEADSET = "DEVICE_WIREDHEADSET";
    public static final int EARACTION_AWAY = 0;
    public static final int EARACTION_CLOSE = 1;
    public static final String EXTRA_DATA_AVAILABLEDEVICE_LIST = "EXTRA_DATA_AVAILABLEDEVICE_LIST";
    public static final String EXTRA_DATA_CONNECTEDDEVICE = "EXTRA_DATA_CONNECTEDDEVICE";
    public static final String EXTRA_DATA_DEVICECONFIG = "EXTRA_DATA_DEVICECONFIG";
    public static final String EXTRA_DATA_IF_HAS_BLUETOOTH_THIS_IS_NAME = "EXTRA_DATA_IF_HAS_BLUETOOTH_THIS_IS_NAME";
    public static final String EXTRA_DATA_PREV_CONNECTEDDEVICE = "EXTRA_DATA_PREV_CONNECTEDDEVICE";
    public static final String EXTRA_DATA_ROUTESWITCHEND_DEV = "EXTRA_DATA_ROUTESWITCHEND_DEV";
    public static final String EXTRA_DATA_ROUTESWITCHEND_TIME = "EXTRA_DATA_ROUTESWITCHEND_TIME";
    public static final String EXTRA_DATA_ROUTESWITCHSTART_FROM = "EXTRA_DATA_ROUTESWITCHSTART_FROM";
    public static final String EXTRA_DATA_ROUTESWITCHSTART_TO = "EXTRA_DATA_ROUTESWITCHSTART_TO";
    public static final String EXTRA_DATA_STREAMTYPE = "EXTRA_DATA_STREAMTYPE";
    public static final String EXTRA_EARACTION = "EXTRA_EARACTION";
    public static final int FORCE_ANALOG_DOCK = 8;
    public static final int FORCE_BT_A2DP = 4;
    public static final int FORCE_BT_CAR_DOCK = 6;
    public static final int FORCE_BT_DESK_DOCK = 7;
    public static final int FORCE_BT_SCO = 3;
    public static final int FORCE_DEFAULT = 0;
    public static final int FORCE_DIGITAL_DOCK = 9;
    public static final int FORCE_HEADPHONES = 2;
    public static final int FORCE_NONE = 0;
    public static final int FORCE_NO_BT_A2DP = 10;
    public static final int FORCE_SPEAKER = 1;
    public static final int FORCE_WIRED_ACCESSORY = 5;
    public static final int FOR_COMMUNICATION = 0;
    public static final int FOR_DOCK = 3;
    public static final int FOR_MEDIA = 1;
    public static final int FOR_RECORD = 2;
    public static final String GETCONNECTEDDEVICE_RESULT_LIST = "GETCONNECTEDDEVICE_REULT_LIST";
    public static final String GETCONNECTINGDEVICE_RESULT_LIST = "GETCONNECTINGDEVICE_REULT_LIST";
    public static final String ISDEVICECHANGABLED_RESULT_ISCHANGABLED = "ISDEVICECHANGABLED_REULT_ISCHANGABLED";
    public static boolean IsMusicScene = false;
    public static boolean IsUpdateSceneFlag = false;
    public static final int MODE_MUSIC_PLAYBACK = 2;
    public static final int MODE_MUSIC_PLAY_RECORD = 1;
    public static final int MODE_MUSIC_PLAY_RECORD_HIGH_QUALITY = 3;
    public static final int MODE_VOICE_CHAT = 0;
    public static final String MUSIC_CONFIG = "DEVICE_SPEAKERPHONE;DEVICE_WIREDHEADSET;DEVICE_BLUETOOTHHEADSET;";
    public static final String NOTIFY_DEVICECHANGABLE_UPDATE = "NOTIFY_DEVICECHANGABLE_UPDATE";
    public static final String NOTIFY_DEVICECHANGABLE_UPDATE_DATE = "NOTIFY_DEVICECHANGABLE_UPDATE_DATE";
    public static final String NOTIFY_DEVICELIST_UPDATE = "NOTIFY_DEVICELISTUPDATE";
    public static final String NOTIFY_RING_COMPLETION = "NOTIFY_RING_COMPLETION";
    public static final String NOTIFY_ROUTESWITCHEND = "NOTIFY_ROUTESWITCHEND";
    public static final String NOTIFY_ROUTESWITCHSTART = "NOTIFY_ROUTESWITCHSTART";
    public static final String NOTIFY_SERVICE_STATE = "NOTIFY_SERVICE_STATE";
    public static final String NOTIFY_SERVICE_STATE_DATE = "NOTIFY_SERVICE_STATE_DATE";
    public static final String NOTIFY_STREAMTYPE_UPDATE = "NOTIFY_STREAMTYPE_UPDATE";
    private static final int NUM_FORCE_CONFIG = 11;
    private static final int NUM_FORCE_USE = 4;
    public static final String OPERATION_CONNECTDEVICE = "OPERATION_CONNECTDEVICE";
    public static final String OPERATION_CONNECT_HIGHEST_PRIORITY_DEVICE = "OPERATION_CONNECT_HIGHEST_PRIORITY_DEVICE";
    public static final String OPERATION_EARACTION = "OPERATION_EARACTION";
    public static final String OPERATION_GETCONNECTEDDEVICE = "OPERATION_GETCONNECTEDDEVICE";
    public static final String OPERATION_GETCONNECTINGDEVICE = "OPERATION_GETCONNECTINGDEVICE";
    public static final String OPERATION_GETDEVICELIST = "OPERATION_GETDEVICELIST";
    public static final String OPERATION_GETSTREAMTYPE = "OPERATION_GETSTREAMTYPE";
    public static final String OPERATION_ISDEVICECHANGABLED = "OPERATION_ISDEVICECHANGABLED";
    public static final String OPERATION_RECOVER_AUDIO_FOCUS = "OPERATION_RECOVER_AUDIO_FOCUS";
    public static final String OPERATION_REGISTERAUDIOSESSION = "OPERATION_REGISTERAUDIOSESSION";
    public static final String OPERATION_REQUEST_RELEASE_AUDIO_FOCUS = "OPERATION_REQUEST_RELEASE_AUDIO_FOCUS";
    public static final String OPERATION_STARTRING = "OPERATION_STARTRING";
    public static final String OPERATION_STARTSERVICE = "OPERATION_STARTSERVICE";
    public static final String OPERATION_STOPRING = "OPERATION_STOPRING";
    public static final String OPERATION_STOPSERVICE = "OPERATION_STOPSERVICE";
    public static final String OPERATION_VOICECALL_AUDIOPARAM_CHANGED = "OPERATION_VOICECALL_AUDIOPARAM_CHANGED";
    public static final String OPERATION_VOICECALL_POSTPROCESS = "OPERATION_VOICECALL_POSTROCESS";
    public static final String OPERATION_VOICECALL_PREPROCESS = "OPERATION_VOICECALL_PREPROCESS";
    public static final String PARAM_DEVICE = "PARAM_DEVICE";
    public static final String PARAM_ERROR = "PARAM_ERROR";
    public static final String PARAM_ISHOSTSIDE = "PARAM_ISHOSTSIDE";
    public static final String PARAM_MODEPOLICY = "PARAM_MODEPOLICY";
    public static final String PARAM_OPERATION = "PARAM_OPERATION";
    public static final String PARAM_RES_ERRCODE = "PARAM_RES_ERRCODE";
    public static final String PARAM_RING_DATASOURCE = "PARAM_RING_DATASOURCE";
    public static final String PARAM_RING_FILEPATH = "PARAM_RING_FILEPATH";
    public static final String PARAM_RING_LOOP = "PARAM_RING_LOOP";
    public static final String PARAM_RING_LOOPCOUNT = "PARAM_RING_LOOPCOUNT";
    public static final String PARAM_RING_MODE = "PARAM_RING_MODE";
    public static final String PARAM_RING_RSID = "PARAM_RING_RSID";
    public static final String PARAM_RING_URI = "PARAM_RING_URI";
    public static final String PARAM_RING_USERDATA_STRING = "PARAM_RING_USERDATA_STRING";
    public static final String PARAM_SESSIONID = "PARAM_SESSIONID";
    public static final String PARAM_STATUS = "PARAM_STATUS";
    public static final String PARAM_STREAMTYPE = "PARAM_STREAMTYPE";
    public static final String REGISTERAUDIOSESSION_ISREGISTER = "REGISTERAUDIOSESSION_ISREGISTER";
    public static final int RES_ERRCODE_DEVICE_BTCONNCECTED_TIMEOUT = 10;
    public static final int RES_ERRCODE_DEVICE_NOT_VISIABLE = 8;
    public static final int RES_ERRCODE_DEVICE_UNCHANGEABLE = 9;
    public static final int RES_ERRCODE_DEVICE_UNKOWN = 7;
    public static final int RES_ERRCODE_NONE = 0;
    public static final int RES_ERRCODE_RING_NOT_EXIST = 5;
    public static final int RES_ERRCODE_SERVICE_OFF = 1;
    public static final int RES_ERRCODE_STOPRING_INTERRUPT = 4;
    public static final int RES_ERRCODE_VOICECALLPOST_INTERRUPT = 6;
    public static final int RES_ERRCODE_VOICECALL_EXIST = 2;
    public static final int RES_ERRCODE_VOICECALL_NOT_EXIST = 3;
    public static final String VIDEO_CONFIG = "DEVICE_EARPHONE;DEVICE_SPEAKERPHONE;DEVICE_BLUETOOTHHEADSET;DEVICE_WIREDHEADSET;";
    public static final String VOICECALL_CONFIG = "DEVICE_SPEAKERPHONE;DEVICE_EARPHONE;DEVICE_BLUETOOTHHEADSET;DEVICE_WIREDHEADSET;";
    Context _context;
    C13092f mTraeAudioManagerLooper;
    static ReentrantLock _glock = new ReentrantLock();
    static TraeAudioManager _ginstance = null;
    static int _gHostProcessId = -1;
    static final String[] forceName = {"FORCE_NONE", "FORCE_SPEAKER", "FORCE_HEADPHONES", "FORCE_BT_SCO", "FORCE_BT_A2DP", "FORCE_WIRED_ACCESSORY", "FORCE_BT_CAR_DOCK", "FORCE_BT_DESK_DOCK", "FORCE_ANALOG_DOCK", "FORCE_NO_BT_A2DP", "FORCE_DIGITAL_DOCK"};
    AudioManager _am = null;
    int _activeMode = 0;
    int _prevMode = 0;
    int _streamType = 0;
    int _modePolicy = -1;
    boolean IsBluetoothA2dpExisted = true;
    TraeAudioSessionHost _audioSessionHost = null;
    C13090e _deviceConfigManager = null;
    AbstractC13089d _bluetoothCheck = null;
    String sessionConnectedDev = DEVICE_NONE;
    ReentrantLock _lock = new ReentrantLock();
    AbstractC13101k _switchThread = null;

    int InternalSessionEarAction(HashMap<String, Object> hashMap) {
        return 0;
    }

    public static boolean checkDevName(String str) {
        if (str == null) {
            return false;
        }
        return DEVICE_SPEAKERPHONE.equals(str) || DEVICE_EARPHONE.equals(str) || DEVICE_WIREDHEADSET.equals(str) || DEVICE_BLUETOOTHHEADSET.equals(str);
    }

    public static boolean isHandfree(String str) {
        return checkDevName(str) && DEVICE_SPEAKERPHONE.equals(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.rtmp.sharp.jni.TraeAudioManager$e */
    /* loaded from: classes5.dex */
    public class C13090e {

        /* renamed from: a */
        HashMap<String, C13091a> f45725a = new HashMap<>();

        /* renamed from: b */
        String f45726b = TraeAudioManager.DEVICE_NONE;

        /* renamed from: c */
        String f45727c = TraeAudioManager.DEVICE_NONE;

        /* renamed from: d */
        String f45728d = TraeAudioManager.DEVICE_NONE;

        /* renamed from: e */
        ReentrantLock f45729e = new ReentrantLock();

        /* renamed from: f */
        boolean f45730f = false;

        /* renamed from: g */
        String f45731g = "unknow";

        /* renamed from: com.tencent.rtmp.sharp.jni.TraeAudioManager$e$a */
        /* loaded from: classes5.dex */
        public class C13091a {

            /* renamed from: a */
            String f45733a = TraeAudioManager.DEVICE_NONE;

            /* renamed from: b */
            boolean f45734b = false;

            /* renamed from: c */
            int f45735c = 0;

            public C13091a() {
            }

            /* renamed from: a */
            public boolean m27318a(String str, int i) {
                if (str == null || str.length() <= 0 || !TraeAudioManager.checkDevName(str)) {
                    return false;
                }
                this.f45733a = str;
                this.f45735c = i;
                return true;
            }

            /* renamed from: a */
            public String m27319a() {
                return this.f45733a;
            }

            /* renamed from: b */
            public boolean m27316b() {
                return this.f45734b;
            }

            /* renamed from: c */
            public int m27315c() {
                return this.f45735c;
            }

            /* renamed from: a */
            public void m27317a(boolean z) {
                this.f45734b = z;
            }
        }

        public C13090e() {
        }

        /* renamed from: a */
        public boolean m27341a(String str) {
            String replace;
            AudioDeviceInterface.LogTraceEntry(" strConfigs:" + str);
            if (str != null && str.length() > 0 && (replace = str.replace("\n", "").replace("\r", "")) != null && replace.length() > 0) {
                if (replace.indexOf(C2794j.f5764b) < 0) {
                    replace = replace + C2794j.f5764b;
                }
                String[] split = replace.split(C2794j.f5764b);
                if (split != null && 1 <= split.length) {
                    this.f45729e.lock();
                    for (int i = 0; i < split.length; i++) {
                        m27340a(split[i], i);
                    }
                    this.f45729e.unlock();
                    TraeAudioManager.this.printDevices();
                    return true;
                }
            }
            return false;
        }

        /* renamed from: a */
        boolean m27340a(String str, int i) {
            AudioDeviceInterface.LogTraceEntry(" devName:" + str + " priority:" + i);
            C13091a aVar = new C13091a();
            if (!aVar.m27318a(str, i)) {
                if (QLog.isColorLevel()) {
                    QLog.m27361e("TRAE", 2, " err dev init!");
                }
                return false;
            } else if (this.f45725a.containsKey(str)) {
                if (QLog.isColorLevel()) {
                    QLog.m27361e("TRAE", 2, "err dev exist!");
                }
                return false;
            } else {
                this.f45725a.put(str, aVar);
                this.f45730f = true;
                if (QLog.isColorLevel()) {
                    QLog.m27356w("TRAE", 2, " n" + m27332e() + " 0:" + m27342a(0));
                }
                AudioDeviceInterface.LogTraceExit();
                return true;
            }
        }

        /* renamed from: a */
        public void m27343a() {
            this.f45729e.lock();
            this.f45725a.clear();
            this.f45726b = TraeAudioManager.DEVICE_NONE;
            this.f45727c = TraeAudioManager.DEVICE_NONE;
            this.f45728d = TraeAudioManager.DEVICE_NONE;
            this.f45729e.unlock();
        }

        /* renamed from: b */
        public boolean m27338b() {
            this.f45729e.lock();
            boolean z = this.f45730f;
            this.f45729e.unlock();
            return z;
        }

        /* renamed from: c */
        public void m27336c() {
            this.f45729e.lock();
            this.f45730f = false;
            this.f45729e.unlock();
        }

        /* renamed from: a */
        public boolean m27339a(String str, boolean z) {
            this.f45729e.lock();
            C13091a aVar = this.f45725a.get(str);
            boolean z2 = true;
            if (aVar == null || aVar.m27316b() == z) {
                z2 = false;
            } else {
                aVar.m27317a(z);
                this.f45730f = true;
                if (QLog.isColorLevel()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(" ++setVisible:");
                    sb.append(str);
                    sb.append(z ? " Y" : " N");
                    QLog.m27356w("TRAE", 2, sb.toString());
                }
            }
            this.f45729e.unlock();
            return z2;
        }

        /* renamed from: b */
        public void m27337b(String str) {
            if (str == null) {
                this.f45731g = "unknow";
            } else if (str.isEmpty()) {
                this.f45731g = "unknow";
            } else {
                this.f45731g = str;
            }
        }

        /* renamed from: d */
        public String m27334d() {
            return this.f45731g;
        }

        /* renamed from: c */
        public boolean m27335c(String str) {
            this.f45729e.lock();
            C13091a aVar = this.f45725a.get(str);
            boolean b = aVar != null ? aVar.m27316b() : false;
            this.f45729e.unlock();
            return b;
        }

        /* renamed from: d */
        public int m27333d(String str) {
            this.f45729e.lock();
            C13091a aVar = this.f45725a.get(str);
            int c = aVar != null ? aVar.m27315c() : -1;
            this.f45729e.unlock();
            return c;
        }

        /* renamed from: e */
        public int m27332e() {
            this.f45729e.lock();
            int size = this.f45725a.size();
            this.f45729e.unlock();
            return size;
        }

        /* renamed from: a */
        public String m27342a(int i) {
            C13091a aVar;
            this.f45729e.lock();
            Iterator<Map.Entry<String, C13091a>> it2 = this.f45725a.entrySet().iterator();
            int i2 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    aVar = null;
                    break;
                }
                Map.Entry<String, C13091a> next = it2.next();
                if (i2 == i) {
                    aVar = next.getValue();
                    break;
                }
                i2++;
            }
            String a = aVar != null ? aVar.m27319a() : TraeAudioManager.DEVICE_NONE;
            this.f45729e.unlock();
            return a;
        }

        /* renamed from: e */
        public String m27331e(String str) {
            this.f45729e.lock();
            C13091a aVar = null;
            for (Map.Entry<String, C13091a> entry : this.f45725a.entrySet()) {
                entry.getKey();
                entry.getValue();
                C13091a value = entry.getValue();
                if (value != null && value.m27316b() && !value.m27319a().equals(str) && (aVar == null || value.m27315c() >= aVar.m27315c())) {
                    aVar = value;
                }
            }
            this.f45729e.unlock();
            return aVar != null ? aVar.m27319a() : TraeAudioManager.DEVICE_SPEAKERPHONE;
        }

        /* renamed from: f */
        public String m27330f() {
            this.f45729e.lock();
            C13091a aVar = null;
            for (Map.Entry<String, C13091a> entry : this.f45725a.entrySet()) {
                entry.getKey();
                entry.getValue();
                C13091a value = entry.getValue();
                if (value != null && value.m27316b() && (aVar == null || value.m27315c() >= aVar.m27315c())) {
                    aVar = value;
                }
            }
            this.f45729e.unlock();
            return aVar != null ? aVar.m27319a() : TraeAudioManager.DEVICE_SPEAKERPHONE;
        }

        /* renamed from: g */
        public String m27328g() {
            this.f45729e.lock();
            C13091a aVar = this.f45725a.get(this.f45728d);
            String str = (aVar == null || !aVar.m27316b()) ? null : this.f45728d;
            this.f45729e.unlock();
            return str;
        }

        /* renamed from: h */
        public String m27326h() {
            this.f45729e.lock();
            String m = m27321m();
            this.f45729e.unlock();
            return m;
        }

        /* renamed from: i */
        public String m27325i() {
            this.f45729e.lock();
            String n = m27320n();
            this.f45729e.unlock();
            return n;
        }

        /* renamed from: f */
        public boolean m27329f(String str) {
            boolean z;
            this.f45729e.lock();
            C13091a aVar = this.f45725a.get(str);
            if (aVar == null || !aVar.m27316b()) {
                z = false;
            } else {
                this.f45728d = str;
                z = true;
            }
            this.f45729e.unlock();
            return z;
        }

        /* renamed from: g */
        public boolean m27327g(String str) {
            boolean z;
            this.f45729e.lock();
            C13091a aVar = this.f45725a.get(str);
            if (aVar == null || !aVar.m27316b()) {
                z = false;
            } else {
                String str2 = this.f45727c;
                if (str2 != null && !str2.equals(str)) {
                    this.f45726b = this.f45727c;
                }
                this.f45727c = str;
                this.f45728d = "";
                z = true;
            }
            this.f45729e.unlock();
            return z;
        }

        /* renamed from: j */
        public HashMap<String, Object> m27324j() {
            HashMap<String, Object> hashMap = new HashMap<>();
            this.f45729e.lock();
            hashMap.put(TraeAudioManager.EXTRA_DATA_AVAILABLEDEVICE_LIST, m27322l());
            hashMap.put(TraeAudioManager.EXTRA_DATA_CONNECTEDDEVICE, m27321m());
            hashMap.put(TraeAudioManager.EXTRA_DATA_PREV_CONNECTEDDEVICE, m27320n());
            this.f45729e.unlock();
            return hashMap;
        }

        /* renamed from: k */
        public ArrayList<String> m27323k() {
            new ArrayList();
            this.f45729e.lock();
            ArrayList<String> l = m27322l();
            this.f45729e.unlock();
            return l;
        }

        /* renamed from: l */
        ArrayList<String> m27322l() {
            ArrayList<String> arrayList = new ArrayList<>();
            for (Map.Entry<String, C13091a> entry : this.f45725a.entrySet()) {
                C13091a value = entry.getValue();
                if (value != null && value.m27316b()) {
                    arrayList.add(value.m27319a());
                }
            }
            return arrayList;
        }

        /* renamed from: m */
        String m27321m() {
            C13091a aVar = this.f45725a.get(this.f45727c);
            return (aVar == null || !aVar.m27316b()) ? TraeAudioManager.DEVICE_NONE : this.f45727c;
        }

        /* renamed from: n */
        String m27320n() {
            C13091a aVar = this.f45725a.get(this.f45726b);
            return (aVar == null || !aVar.m27316b()) ? TraeAudioManager.DEVICE_NONE : this.f45726b;
        }
    }

    void printDevices() {
        AudioDeviceInterface.LogTraceEntry("");
        int e = this._deviceConfigManager.m27332e();
        if (QLog.isColorLevel()) {
            QLog.m27356w("TRAE", 2, "   ConnectedDevice:" + this._deviceConfigManager.m27326h());
        }
        if (QLog.isColorLevel()) {
            QLog.m27356w("TRAE", 2, "   ConnectingDevice:" + this._deviceConfigManager.m27328g());
        }
        if (QLog.isColorLevel()) {
            QLog.m27356w("TRAE", 2, "   prevConnectedDevice:" + this._deviceConfigManager.m27325i());
        }
        if (QLog.isColorLevel()) {
            QLog.m27356w("TRAE", 2, "   AHPDevice:" + this._deviceConfigManager.m27330f());
        }
        if (QLog.isColorLevel()) {
            QLog.m27356w("TRAE", 2, "   deviceNamber:" + e);
        }
        for (int i = 0; i < e; i++) {
            String a = this._deviceConfigManager.m27342a(i);
            if (QLog.isColorLevel()) {
                QLog.m27356w("TRAE", 2, "      " + i + " devName:" + a + " Visible:" + this._deviceConfigManager.m27335c(a) + " Priority:" + this._deviceConfigManager.m27333d(a));
            }
        }
        String[] strArr = (String[]) this._deviceConfigManager.m27323k().toArray(new String[0]);
        if (QLog.isColorLevel()) {
            QLog.m27356w("TRAE", 2, "   AvailableNamber:" + strArr.length);
        }
        for (int i2 = 0; i2 < strArr.length; i2++) {
            String str = strArr[i2];
            if (QLog.isColorLevel()) {
                QLog.m27356w("TRAE", 2, "      " + i2 + " devName:" + str + " Visible:" + this._deviceConfigManager.m27335c(str) + " Priority:" + this._deviceConfigManager.m27333d(str));
            }
        }
        AudioDeviceInterface.LogTraceExit();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isCloseSystemAPM(int i) {
        if (i != -1) {
            return false;
        }
        if (Build.MANUFACTURER.equals("Xiaomi")) {
            if (Build.MODEL.equals("MI 2") || Build.MODEL.equals("MI 2A") || Build.MODEL.equals("MI 2S") || Build.MODEL.equals("MI 2SC")) {
                return true;
            }
        } else if (Build.MANUFACTURER.equals("samsung") && Build.MODEL.equals("SCH-I959")) {
            return true;
        }
        return false;
    }

    public static boolean IsEabiLowVersionByAbi(String str) {
        if (str == null) {
            return true;
        }
        if (!str.contains("x86") && !str.contains(DeviceUtils.f67707b)) {
            return str.equalsIgnoreCase("armeabi") || !str.equalsIgnoreCase("armeabi-v7a");
        }
        return false;
    }

    static boolean IsEabiLowVersion() {
        String str;
        String str2 = Build.CPU_ABI;
        if (Build.VERSION.SDK_INT >= 8) {
            try {
                str = (String) Build.class.getDeclaredField("CPU_ABI2").get(null);
            } catch (Exception unused) {
                return IsEabiLowVersionByAbi(str2);
            }
        } else {
            str = "unknown";
        }
        if (QLog.isColorLevel()) {
            QLog.m27356w("TRAE", 2, "IsEabiVersion CPU_ABI:" + str2 + " CPU_ABI2:" + str);
        }
        return IsEabiLowVersionByAbi(str2) && IsEabiLowVersionByAbi(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getAudioSource(int i) {
        int i2 = 0;
        if (IsMusicScene) {
            return 0;
        }
        if (IsEabiLowVersion()) {
            if (QLog.isColorLevel()) {
                QLog.m27356w("TRAE", 2, "[Config] armeabi low Version, getAudioSource _audioSourcePolicy:" + i + " source:0");
            }
            return 0;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i >= 0) {
            if (QLog.isColorLevel()) {
                QLog.m27356w("TRAE", 2, "[Config] getAudioSource _audioSourcePolicy:" + i + " source:" + i);
            }
            return i;
        }
        if (i3 >= 11) {
            i2 = 7;
        }
        if (QLog.isColorLevel()) {
            QLog.m27356w("TRAE", 2, "[Config] getAudioSource _audioSourcePolicy:" + i + " source:" + i2);
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getAudioStreamType(int i) {
        if (IsMusicScene) {
            return 3;
        }
        if (IsEabiLowVersion()) {
            if (QLog.isColorLevel()) {
                QLog.m27356w("TRAE", 2, "[Config] armeabi low Version, getAudioStreamType audioStreamTypePolicy:" + i + " streamType:3");
            }
            return 3;
        }
        int i2 = i >= 0 ? i : Build.VERSION.SDK_INT >= 9 ? 0 : 3;
        if (QLog.isColorLevel()) {
            QLog.m27356w("TRAE", 2, "[Config] getAudioStreamType audioStreamTypePolicy:" + i + " streamType:" + i2);
        }
        return i2;
    }

    static int getCallAudioMode(int i) {
        int i2 = 0;
        if (IsMusicScene) {
            return 0;
        }
        if (IsEabiLowVersion()) {
            if (QLog.isColorLevel()) {
                QLog.m27356w("TRAE", 2, "[Config] armeabi low Version, getCallAudioMode modePolicy:" + i + " mode:0");
            }
            return 0;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i >= 0) {
            if (QLog.isColorLevel()) {
                QLog.m27356w("TRAE", 2, "[Config] getCallAudioMode modePolicy:" + i + " mode:" + i);
            }
            return i;
        }
        if (i3 >= 11) {
            i2 = 3;
        }
        if (QLog.isColorLevel()) {
            QLog.m27356w("TRAE", 2, "[Config] getCallAudioMode _modePolicy:" + i + " mode:" + i2 + "facturer:" + Build.MANUFACTURER + " model:" + Build.MODEL);
        }
        return i2;
    }

    void updateDeviceStatus() {
        boolean z;
        int e = this._deviceConfigManager.m27332e();
        for (int i = 0; i < e; i++) {
            String a = this._deviceConfigManager.m27342a(i);
            if (a != null) {
                if (a.equals(DEVICE_BLUETOOTHHEADSET)) {
                    AbstractC13089d dVar = this._bluetoothCheck;
                    if (dVar == null) {
                        z = this._deviceConfigManager.m27339a(a, false);
                    } else {
                        z = this._deviceConfigManager.m27339a(a, dVar.mo27348b());
                    }
                } else if (a.equals(DEVICE_WIREDHEADSET)) {
                    z = this._deviceConfigManager.m27339a(a, this._am.isWiredHeadsetOn());
                } else if (a.equals(DEVICE_SPEAKERPHONE)) {
                    this._deviceConfigManager.m27339a(a, true);
                }
                if (z && QLog.isColorLevel()) {
                    QLog.m27356w("TRAE", 2, "pollUpdateDevice dev:" + a + " Visible:" + this._deviceConfigManager.m27335c(a));
                }
            }
            z = false;
            if (z) {
                QLog.m27356w("TRAE", 2, "pollUpdateDevice dev:" + a + " Visible:" + this._deviceConfigManager.m27335c(a));
            }
        }
        checkAutoDeviceListUpdate();
    }

    void _updateEarphoneVisable() {
        if (this._deviceConfigManager.m27335c(DEVICE_WIREDHEADSET)) {
            if (QLog.isColorLevel()) {
                QLog.m27356w("TRAE", 2, " detected headset plugin,so disable earphone");
            }
            this._deviceConfigManager.m27339a(DEVICE_EARPHONE, false);
            return;
        }
        if (QLog.isColorLevel()) {
            QLog.m27356w("TRAE", 2, " detected headset plugout,so enable earphone");
        }
        this._deviceConfigManager.m27339a(DEVICE_EARPHONE, true);
    }

    void checkAutoDeviceListUpdate() {
        if (this._deviceConfigManager.m27338b()) {
            if (QLog.isColorLevel()) {
                QLog.m27356w("TRAE", 2, "checkAutoDeviceListUpdate got update!");
            }
            _updateEarphoneVisable();
            this._deviceConfigManager.m27336c();
            internalSendMessage(32785, new HashMap<>());
        }
    }

    void checkDevicePlug(String str, boolean z) {
        if (this._deviceConfigManager.m27338b()) {
            if (QLog.isColorLevel()) {
                StringBuilder sb = new StringBuilder();
                sb.append("checkDevicePlug got update dev:");
                sb.append(str);
                sb.append(z ? " piugin" : " plugout");
                sb.append(" connectedDev:");
                sb.append(this._deviceConfigManager.m27326h());
                QLog.m27356w("TRAE", 2, sb.toString());
            }
            _updateEarphoneVisable();
            this._deviceConfigManager.m27336c();
            if (z) {
                HashMap<String, Object> hashMap = new HashMap<>();
                hashMap.put(PARAM_DEVICE, str);
                internalSendMessage(32786, hashMap);
                return;
            }
            String h = this._deviceConfigManager.m27326h();
            if (h.equals(str) || h.equals(DEVICE_NONE)) {
                HashMap<String, Object> hashMap2 = new HashMap<>();
                hashMap2.put(PARAM_DEVICE, str);
                internalSendMessage(32787, hashMap2);
                return;
            }
            if (QLog.isColorLevel()) {
                QLog.m27356w("TRAE", 2, " ---No switch,plugout:" + str + " connectedDev:" + h);
            }
            internalSendMessage(32785, new HashMap<>());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.rtmp.sharp.jni.TraeAudioManager$f */
    /* loaded from: classes5.dex */
    public class C13092f extends Thread {

        /* renamed from: h */
        TraeAudioManager f45744h;

        /* renamed from: a */
        Handler f45737a = null;

        /* renamed from: b */
        TraeMediaPlayer f45738b = null;

        /* renamed from: c */
        long f45739c = -1;

        /* renamed from: d */
        String f45740d = "";

        /* renamed from: e */
        String f45741e = "";

        /* renamed from: f */
        final boolean[] f45742f = {false};

        /* renamed from: g */
        boolean f45743g = false;

        /* renamed from: i */
        String f45745i = "";

        /* renamed from: j */
        int f45746j = 0;

        /* renamed from: k */
        int f45747k = 0;

        /* renamed from: l */
        long f45748l = -1;

        /* renamed from: m */
        String f45749m = "";

        /* renamed from: n */
        AudioManager.OnAudioFocusChangeListener f45750n = null;

        /* renamed from: o */
        int f45751o = 0;

        public C13092f(TraeAudioManager traeAudioManager) {
            this.f45744h = null;
            this.f45744h = traeAudioManager;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (QLog.isColorLevel()) {
                QLog.m27361e("TRAE", 2, "TraeAudioManagerLooper start...");
            }
            start();
            synchronized (this.f45742f) {
                if (!this.f45742f[0]) {
                    try {
                        this.f45742f.wait();
                    } catch (InterruptedException unused) {
                    }
                }
            }
            if (QLog.isColorLevel()) {
                QLog.m27361e("TRAE", 2, "  start used:" + (SystemClock.elapsedRealtime() - elapsedRealtime) + "ms");
            }
        }

        /* renamed from: a */
        public void m27314a() {
            AudioDeviceInterface.LogTraceEntry("");
            if (this.f45737a != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                this.f45737a.getLooper().quit();
                synchronized (this.f45742f) {
                    if (this.f45742f[0]) {
                        try {
                            this.f45742f.wait(10000L);
                        } catch (InterruptedException unused) {
                        }
                    }
                }
                if (QLog.isColorLevel()) {
                    QLog.m27361e("TRAE", 2, "  quit used:" + (SystemClock.elapsedRealtime() - elapsedRealtime) + "ms");
                }
                this.f45737a = null;
                AudioDeviceInterface.LogTraceExit();
            }
        }

        /* renamed from: a */
        public int m27312a(int i, HashMap<String, Object> hashMap) {
            Handler handler = this.f45737a;
            if (handler == null) {
                StringBuilder sb = new StringBuilder();
                sb.append(" fail mMsgHandler==null _enabled:");
                sb.append(this.f45743g ? "Y" : "N");
                sb.append(" activeMode:");
                sb.append(TraeAudioManager.this._activeMode);
                sb.append(" msg:");
                sb.append(i);
                AudioDeviceInterface.LogTraceEntry(sb.toString());
                return -1;
            }
            return this.f45737a.sendMessage(Message.obtain(handler, i, hashMap)) ? 0 : -1;
        }

        /* renamed from: a */
        void m27311a(HashMap<String, Object> hashMap) {
            String str = (String) hashMap.get(TraeAudioManager.EXTRA_DATA_DEVICECONFIG);
            TXCLog.m29913w("TRAE", "startService cfg:" + str);
            StringBuilder sb = new StringBuilder();
            sb.append(" _enabled:");
            sb.append(this.f45743g ? "Y" : "N");
            sb.append(" activeMode:");
            sb.append(TraeAudioManager.this._activeMode);
            sb.append(" cfg:");
            sb.append(str);
            AudioDeviceInterface.LogTraceEntry(sb.toString());
            if (TraeAudioManager.this._context != null) {
                QLog.m27356w("TRAE", 2, "   startService:" + str);
                if ((!this.f45743g || !this.f45745i.equals(str)) && TraeAudioManager.this._activeMode == 0) {
                    if (this.f45743g) {
                        m27309b();
                    }
                    m27304d();
                    AudioManager audioManager = (AudioManager) TraeAudioManager.this._context.getSystemService("audio");
                    TraeAudioManager.this._deviceConfigManager.m27343a();
                    TraeAudioManager.this._deviceConfigManager.m27341a(str);
                    this.f45745i = str;
                    if (TraeAudioManager.this._am != null) {
                        this.f45746j = TraeAudioManager.this._am.getMode();
                    }
                    this.f45743g = true;
                    if (this.f45738b == null) {
                        this.f45738b = new TraeMediaPlayer(TraeAudioManager.this._context, new TraeMediaPlayer.AbstractC13105a() { // from class: com.tencent.rtmp.sharp.jni.TraeAudioManager.f.1
                            @Override // com.tencent.rtmp.sharp.jni.TraeMediaPlayer.AbstractC13105a
                            /* renamed from: a */
                            public void mo27271a() {
                                if (QLog.isColorLevel()) {
                                    QLog.m27356w("TRAE", 2, "_ringPlayer onCompletion _activeMode:" + TraeAudioManager.this._activeMode + " _preRingMode:" + C13092f.this.f45747k);
                                }
                                HashMap<String, Object> hashMap2 = new HashMap<>();
                                hashMap2.put(TraeAudioManager.PARAM_ISHOSTSIDE, true);
                                C13092f.this.m27312a(32783, hashMap2);
                                C13092f.this.m27294j();
                            }
                        });
                    }
                    m27310a(this.f45743g);
                    TraeAudioManager.this.updateDeviceStatus();
                    AudioDeviceInterface.LogTraceExit();
                }
            }
        }

        /* renamed from: b */
        void m27309b() {
            StringBuilder sb = new StringBuilder();
            sb.append(" _enabled:");
            sb.append(this.f45743g ? "Y" : "N");
            sb.append(" activeMode:");
            sb.append(TraeAudioManager.this._activeMode);
            AudioDeviceInterface.LogTraceEntry(sb.toString());
            if (this.f45743g) {
                if (TraeAudioManager.this._activeMode == 1) {
                    m27296h();
                } else if (TraeAudioManager.this._activeMode == 2) {
                    m27295i();
                }
                if (TraeAudioManager.this._switchThread != null) {
                    if (QLog.isColorLevel()) {
                        QLog.m27356w("TRAE", 2, "_switchThread:" + TraeAudioManager.this._switchThread.mo27289b());
                    }
                    TraeAudioManager.this._switchThread.m27286f();
                    TraeAudioManager.this._switchThread = null;
                }
                TraeMediaPlayer traeMediaPlayer = this.f45738b;
                if (traeMediaPlayer != null) {
                    traeMediaPlayer.stopRing();
                }
                this.f45738b = null;
                this.f45743g = false;
                m27310a(this.f45743g);
                if (!(TraeAudioManager.this._am == null || TraeAudioManager.this._context == null)) {
                    try {
                        TraeAudioManager.this.InternalSetMode(0);
                    } catch (Exception unused) {
                    }
                }
                m27302e();
                AudioDeviceInterface.LogTraceExit();
            }
        }

        /* renamed from: a */
        int m27310a(boolean z) {
            if (TraeAudioManager.this._context == null) {
                return -1;
            }
            Intent intent = new Intent();
            intent.setAction(TraeAudioManager.ACTION_TRAEAUDIOMANAGER_NOTIFY);
            intent.putExtra(TraeAudioManager.PARAM_OPERATION, TraeAudioManager.NOTIFY_SERVICE_STATE);
            intent.putExtra(TraeAudioManager.NOTIFY_SERVICE_STATE_DATE, z);
            if (TraeAudioManager.this._context == null) {
                return 0;
            }
            TraeAudioManager.this._context.sendBroadcast(intent);
            return 0;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            AudioDeviceInterface.LogTraceEntry("");
            Looper.prepare();
            this.f45737a = new Handler() { // from class: com.tencent.rtmp.sharp.jni.TraeAudioManager.f.2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    HashMap hashMap;
                    try {
                        hashMap = (HashMap) message.obj;
                    } catch (Exception unused) {
                        hashMap = null;
                    }
                    if (QLog.isColorLevel()) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("TraeAudioManagerLooper msg:");
                        sb.append(message.what);
                        sb.append(" _enabled:");
                        sb.append(C13092f.this.f45743g ? "Y" : "N");
                        QLog.m27356w("TRAE", 2, sb.toString());
                    }
                    if (message.what == 32772) {
                        C13092f.this.m27311a(hashMap);
                    } else if (!C13092f.this.f45743g) {
                        if (QLog.isColorLevel()) {
                            QLog.m27356w("TRAE", 2, "******* disabled ,skip msg******");
                        }
                        TraeAudioManager.this.sendResBroadcast(new Intent(), hashMap, 1);
                    } else {
                        switch (message.what) {
                            case 32773:
                                C13092f.this.m27309b();
                                return;
                            case C15987c.f49626j /* 32774 */:
                                C13092f.this.m27307b(hashMap);
                                return;
                            case C15987c.f49627k /* 32775 */:
                                TraeAudioManager.this.InternalSessionConnectDevice(hashMap);
                                return;
                            case C15987c.f49628l /* 32776 */:
                                TraeAudioManager.this.InternalSessionEarAction(hashMap);
                                return;
                            case C15987c.f49629m /* 32777 */:
                                TraeAudioManager.this.InternalSessionIsDeviceChangabled(hashMap);
                                return;
                            case 32778:
                                TraeAudioManager.this.InternalSessionGetConnectedDevice(hashMap);
                                return;
                            case 32779:
                                TraeAudioManager.this.InternalSessionGetConnectingDevice(hashMap);
                                return;
                            case 32780:
                                C13092f.this.m27305c(hashMap);
                                return;
                            case 32781:
                                C13092f.this.m27303d(hashMap);
                                return;
                            case 32782:
                                C13092f.this.m27301e(hashMap);
                                return;
                            case 32783:
                                C13092f.this.m27299f(hashMap);
                                return;
                            case 32784:
                                C13092f.this.m27297g(hashMap);
                                return;
                            case 32785:
                            case 32789:
                                String f = TraeAudioManager.this._deviceConfigManager.m27330f();
                                String h = TraeAudioManager.this._deviceConfigManager.m27326h();
                                if (QLog.isColorLevel()) {
                                    QLog.m27356w("TRAE", 2, "MESSAGE_AUTO_DEVICELIST_UPDATE  connectedDev:" + h + " highestDev" + f);
                                }
                                if (TraeAudioManager.IsUpdateSceneFlag) {
                                    if (!TraeAudioManager.IsMusicScene || TraeAudioManager.this.IsBluetoothA2dpExisted) {
                                        TraeAudioManager.this.InternalConnectDevice(f, null, true);
                                        return;
                                    } else {
                                        TraeAudioManager.this.InternalConnectDevice(TraeAudioManager.this._deviceConfigManager.m27331e(TraeAudioManager.DEVICE_BLUETOOTHHEADSET), null, true);
                                        return;
                                    }
                                } else if (!f.equals(h)) {
                                    TraeAudioManager.this.InternalConnectDevice(f, null, false);
                                    return;
                                } else {
                                    TraeAudioManager.this.InternalNotifyDeviceListUpdate();
                                    return;
                                }
                            case 32786:
                                String str = (String) hashMap.get(TraeAudioManager.PARAM_DEVICE);
                                if (TraeAudioManager.this.InternalConnectDevice(str, null, false) != 0) {
                                    if (QLog.isColorLevel()) {
                                        QLog.m27356w("TRAE", 2, " plugin dev:" + str + " sessionConnectedDev:" + TraeAudioManager.this.sessionConnectedDev + " connected fail,auto switch!");
                                    }
                                    TraeAudioManager.this.InternalConnectDevice(TraeAudioManager.this._deviceConfigManager.m27330f(), null, false);
                                    return;
                                }
                                return;
                            case 32787:
                                if (TraeAudioManager.this.InternalConnectDevice(TraeAudioManager.this.sessionConnectedDev, null, false) != 0) {
                                    String str2 = (String) hashMap.get(TraeAudioManager.PARAM_DEVICE);
                                    if (QLog.isColorLevel()) {
                                        QLog.m27356w("TRAE", 2, " plugout dev:" + str2 + " sessionConnectedDev:" + TraeAudioManager.this.sessionConnectedDev + " connected fail,auto switch!");
                                    }
                                    TraeAudioManager.this.InternalConnectDevice(TraeAudioManager.this._deviceConfigManager.m27330f(), null, false);
                                    return;
                                }
                                return;
                            case 32788:
                                Integer num = (Integer) hashMap.get(TraeAudioManager.PARAM_STREAMTYPE);
                                if (num != null) {
                                    TraeAudioManager.this._streamType = num.intValue();
                                    C13092f.this.m27308b(num.intValue());
                                    return;
                                } else if (QLog.isColorLevel()) {
                                    QLog.m27361e("TRAE", 2, " MESSAGE_VOICECALL_AUIDOPARAM_CHANGED params.get(PARAM_STREAMTYPE)==null!!");
                                    return;
                                } else {
                                    return;
                                }
                            case 32790:
                                C13092f.this.m27298g();
                                return;
                            case 32791:
                                C13092f fVar = C13092f.this;
                                fVar.m27313a(TraeAudioManager.this._streamType);
                                return;
                            default:
                                return;
                        }
                    }
                }
            };
            m27306c();
            synchronized (this.f45742f) {
                this.f45742f[0] = true;
                this.f45742f.notify();
            }
            Looper.loop();
            m27300f();
            synchronized (this.f45742f) {
                this.f45742f[0] = false;
                this.f45742f.notify();
            }
            AudioDeviceInterface.LogTraceExit();
        }

        /* renamed from: c */
        void m27306c() {
            AudioDeviceInterface.LogTraceEntry("");
            try {
                TraeAudioManager.this._audioSessionHost = new TraeAudioSessionHost();
                TraeAudioManager.this._deviceConfigManager = new C13090e();
                TraeAudioManager._gHostProcessId = Process.myPid();
                TraeAudioManager.this._am = (AudioManager) TraeAudioManager.this._context.getSystemService("audio");
                TraeAudioManager.this._bluetoothCheck = TraeAudioManager.this.CreateBluetoothCheck(TraeAudioManager.this._context, TraeAudioManager.this._deviceConfigManager);
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.HEADSET_PLUG");
                intentFilter.addAction("android.media.AUDIO_BECOMING_NOISY");
                TraeAudioManager.this._bluetoothCheck.m27346b(intentFilter);
                intentFilter.addAction(TraeAudioManager.ACTION_TRAEAUDIOMANAGER_REQUEST);
                TraeAudioManager.this._context.registerReceiver(this.f45744h, intentFilter);
            } catch (Exception unused) {
                if (QLog.isColorLevel()) {
                    QLog.m27356w("TRAE", 2, "======7");
                }
            }
            AudioDeviceInterface.LogTraceExit();
        }

        /* renamed from: d */
        void m27304d() {
            try {
                TraeAudioManager.this._am = (AudioManager) TraeAudioManager.this._context.getSystemService("audio");
                if (TraeAudioManager.this._bluetoothCheck == null) {
                    TraeAudioManager.this._bluetoothCheck = TraeAudioManager.this.CreateBluetoothCheck(TraeAudioManager.this._context, TraeAudioManager.this._deviceConfigManager);
                }
                TraeAudioManager.this._context.unregisterReceiver(this.f45744h);
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.HEADSET_PLUG");
                intentFilter.addAction("android.media.AUDIO_BECOMING_NOISY");
                TraeAudioManager.this._bluetoothCheck.m27346b(intentFilter);
                intentFilter.addAction(TraeAudioManager.ACTION_TRAEAUDIOMANAGER_REQUEST);
                TraeAudioManager.this._context.registerReceiver(this.f45744h, intentFilter);
            } catch (Exception unused) {
            }
        }

        /* renamed from: e */
        void m27302e() {
            try {
                if (TraeAudioManager.this._bluetoothCheck != null) {
                    TraeAudioManager.this._bluetoothCheck.mo27354a();
                }
                TraeAudioManager.this._bluetoothCheck = null;
                if (TraeAudioManager.this._context != null) {
                    TraeAudioManager.this._context.unregisterReceiver(this.f45744h);
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction(TraeAudioManager.ACTION_TRAEAUDIOMANAGER_REQUEST);
                    TraeAudioManager.this._context.registerReceiver(this.f45744h, intentFilter);
                }
            } catch (Exception unused) {
            }
        }

        /* renamed from: f */
        void m27300f() {
            AudioDeviceInterface.LogTraceEntry("");
            try {
                m27309b();
                if (TraeAudioManager.this._bluetoothCheck != null) {
                    TraeAudioManager.this._bluetoothCheck.mo27354a();
                }
                TraeAudioManager.this._bluetoothCheck = null;
                if (TraeAudioManager.this._context != null) {
                    TraeAudioManager.this._context.unregisterReceiver(this.f45744h);
                    TraeAudioManager.this._context = null;
                }
                if (TraeAudioManager.this._deviceConfigManager != null) {
                    TraeAudioManager.this._deviceConfigManager.m27343a();
                }
                TraeAudioManager.this._deviceConfigManager = null;
            } catch (Exception unused) {
            }
            AudioDeviceInterface.LogTraceExit();
        }

        /* renamed from: b */
        int m27307b(HashMap<String, Object> hashMap) {
            Intent intent = new Intent();
            HashMap<String, Object> j = TraeAudioManager.this._deviceConfigManager.m27324j();
            intent.putExtra(TraeAudioManager.EXTRA_DATA_AVAILABLEDEVICE_LIST, (String[]) ((ArrayList) j.get(TraeAudioManager.EXTRA_DATA_AVAILABLEDEVICE_LIST)).toArray(new String[0]));
            intent.putExtra(TraeAudioManager.EXTRA_DATA_CONNECTEDDEVICE, (String) j.get(TraeAudioManager.EXTRA_DATA_CONNECTEDDEVICE));
            intent.putExtra(TraeAudioManager.EXTRA_DATA_PREV_CONNECTEDDEVICE, (String) j.get(TraeAudioManager.EXTRA_DATA_PREV_CONNECTEDDEVICE));
            intent.putExtra(TraeAudioManager.EXTRA_DATA_IF_HAS_BLUETOOTH_THIS_IS_NAME, TraeAudioManager.this._deviceConfigManager.m27334d());
            TraeAudioManager.this.sendResBroadcast(intent, hashMap, 0);
            return 0;
        }

        @TargetApi(8)
        /* renamed from: a */
        void m27313a(int i) {
            if (Build.VERSION.SDK_INT > 8 && this.f45750n == null) {
                this.f45750n = new AudioManager.OnAudioFocusChangeListener() { // from class: com.tencent.rtmp.sharp.jni.TraeAudioManager.f.3
                    @Override // android.media.AudioManager.OnAudioFocusChangeListener
                    @TargetApi(8)
                    public void onAudioFocusChange(int i2) {
                        if (QLog.isColorLevel()) {
                            QLog.m27356w("TRAE", 2, "focusChange:" + i2 + " _focusSteamType:" + C13092f.this.f45751o + " currMode:" + TraeAudioManager.this._am.getMode() + " _activeMode:" + TraeAudioManager.this._activeMode);
                        }
                        if (i2 == -1 || i2 != -2) {
                        }
                    }
                };
                if (TraeAudioManager.this._am != null) {
                    int requestAudioFocus = TraeAudioManager.this._am.requestAudioFocus(this.f45750n, i, 1);
                    if (requestAudioFocus != 1 && QLog.isColorLevel()) {
                        QLog.m27361e("TRAE", 2, "request audio focus fail. " + requestAudioFocus + " mode:" + TraeAudioManager.this._am.getMode());
                    }
                    this.f45751o = i;
                    if (QLog.isColorLevel()) {
                        QLog.m27356w("TRAE", 2, "-------requestAudioFocus _focusSteamType:" + this.f45751o);
                    }
                }
            }
        }

        @TargetApi(8)
        /* renamed from: g */
        void m27298g() {
            if (Build.VERSION.SDK_INT > 8 && TraeAudioManager.this._am != null && this.f45750n != null) {
                if (QLog.isColorLevel()) {
                    QLog.m27356w("TRAE", 2, "-------abandonAudioFocus _focusSteamType:" + this.f45751o);
                }
                TraeAudioManager.this._am.abandonAudioFocus(this.f45750n);
                this.f45750n = null;
            }
        }

        /* renamed from: c */
        int m27305c(HashMap<String, Object> hashMap) {
            AudioDeviceInterface.LogTraceEntry(" activeMode:" + TraeAudioManager.this._activeMode);
            if (hashMap == null) {
                return -1;
            }
            if (TraeAudioManager.this._am == null) {
                if (QLog.isColorLevel()) {
                    QLog.m27361e("TRAE", 2, " InternalVoicecallPreprocess am==null!!");
                }
                return -1;
            } else if (TraeAudioManager.this._activeMode == 1) {
                TraeAudioManager.this.sendResBroadcast(new Intent(), hashMap, 2);
                return -1;
            } else {
                this.f45748l = ((Long) hashMap.get(TraeAudioManager.PARAM_SESSIONID)).longValue();
                this.f45749m = (String) hashMap.get(TraeAudioManager.PARAM_OPERATION);
                TraeAudioManager traeAudioManager = TraeAudioManager.this;
                traeAudioManager._activeMode = 1;
                traeAudioManager._prevMode = traeAudioManager._am.getMode();
                Integer.valueOf(-1);
                Integer.valueOf(0);
                Integer num = (Integer) hashMap.get(TraeAudioManager.PARAM_MODEPOLICY);
                if (num == null) {
                    if (QLog.isColorLevel()) {
                        QLog.m27361e("TRAE", 2, " params.get(PARAM_MODEPOLICY)==null!!");
                    }
                    TraeAudioManager.this._modePolicy = -1;
                } else {
                    TraeAudioManager.this._modePolicy = num.intValue();
                }
                if (QLog.isColorLevel()) {
                    QLog.m27361e("TRAE", 2, "  _modePolicy:" + TraeAudioManager.this._modePolicy);
                }
                Integer num2 = (Integer) hashMap.get(TraeAudioManager.PARAM_STREAMTYPE);
                if (num2 == null) {
                    if (QLog.isColorLevel()) {
                        QLog.m27361e("TRAE", 2, " params.get(PARAM_STREAMTYPE)==null!!");
                    }
                    TraeAudioManager.this._streamType = 0;
                } else {
                    TraeAudioManager.this._streamType = num2.intValue();
                }
                if (!TraeAudioManager.isCloseSystemAPM(TraeAudioManager.this._modePolicy) || TraeAudioManager.this._activeMode == 2 || TraeAudioManager.this._deviceConfigManager == null) {
                    TraeAudioManager traeAudioManager2 = TraeAudioManager.this;
                    traeAudioManager2.InternalSetMode(TraeAudioManager.getCallAudioMode(traeAudioManager2._modePolicy));
                    m27313a(TraeAudioManager.this._streamType);
                } else if (TraeAudioManager.this._deviceConfigManager.m27326h().equals(TraeAudioManager.DEVICE_SPEAKERPHONE)) {
                    TraeAudioManager.this.InternalSetMode(0);
                    m27313a(3);
                } else {
                    TraeAudioManager.this.InternalSetMode(3);
                    m27313a(0);
                }
                TraeAudioManager.this.sendResBroadcast(new Intent(), hashMap, 0);
                AudioDeviceInterface.LogTraceExit();
                return 0;
            }
        }

        /* renamed from: d */
        int m27303d(HashMap<String, Object> hashMap) {
            AudioDeviceInterface.LogTraceEntry(" activeMode:" + TraeAudioManager.this._activeMode);
            if (TraeAudioManager.this._am == null) {
                if (QLog.isColorLevel()) {
                    QLog.m27361e("TRAE", 2, " InternalVoicecallPostprocess am==null!!");
                }
                return -1;
            } else if (TraeAudioManager.this._activeMode != 1) {
                if (QLog.isColorLevel()) {
                    QLog.m27361e("TRAE", 2, " not ACTIVE_VOICECALL!!");
                }
                TraeAudioManager.this.sendResBroadcast(new Intent(), hashMap, 3);
                return -1;
            } else {
                TraeAudioManager.this._activeMode = 0;
                m27298g();
                AudioDeviceInterface.LogTraceExit();
                return 0;
            }
        }

        /* renamed from: h */
        int m27296h() {
            AudioDeviceInterface.LogTraceEntry(" activeMode:" + TraeAudioManager.this._activeMode);
            if (TraeAudioManager.this._am == null) {
                if (QLog.isColorLevel()) {
                    QLog.m27361e("TRAE", 2, " am==null!!");
                }
                return -1;
            } else if (TraeAudioManager.this._activeMode != 1) {
                if (QLog.isColorLevel()) {
                    QLog.m27361e("TRAE", 2, " not ACTIVE_RING!!");
                }
                return -1;
            } else {
                TraeAudioManager traeAudioManager = TraeAudioManager.this;
                traeAudioManager._activeMode = 0;
                if (traeAudioManager._prevMode != -1) {
                    TraeAudioManager traeAudioManager2 = TraeAudioManager.this;
                    traeAudioManager2.InternalSetMode(traeAudioManager2._prevMode);
                }
                HashMap<String, Object> hashMap = new HashMap<>();
                hashMap.put(TraeAudioManager.PARAM_SESSIONID, Long.valueOf(this.f45748l));
                hashMap.put(TraeAudioManager.PARAM_OPERATION, this.f45749m);
                TraeAudioManager.this.sendResBroadcast(new Intent(), hashMap, 6);
                AudioDeviceInterface.LogTraceExit();
                return 0;
            }
        }

        /* renamed from: e */
        int m27301e(HashMap<String, Object> hashMap) {
            AudioDeviceInterface.LogTraceEntry(" activeMode:" + TraeAudioManager.this._activeMode);
            if (TraeAudioManager.this._am == null) {
                if (QLog.isColorLevel()) {
                    QLog.m27361e("TRAE", 2, " InternalStartRing am==null!!");
                }
                return -1;
            }
            if (TraeAudioManager.this._activeMode == 2) {
                m27295i();
            }
            try {
                this.f45739c = ((Long) hashMap.get(TraeAudioManager.PARAM_SESSIONID)).longValue();
                this.f45740d = (String) hashMap.get(TraeAudioManager.PARAM_OPERATION);
                this.f45741e = (String) hashMap.get(TraeAudioManager.PARAM_RING_USERDATA_STRING);
                int intValue = ((Integer) hashMap.get(TraeAudioManager.PARAM_RING_DATASOURCE)).intValue();
                if (QLog.isColorLevel()) {
                    QLog.m27356w("TRAE", 2, "  dataSource:" + intValue);
                }
                int intValue2 = ((Integer) hashMap.get(TraeAudioManager.PARAM_RING_RSID)).intValue();
                Uri uri = (Uri) hashMap.get(TraeAudioManager.PARAM_RING_URI);
                String str = (String) hashMap.get(TraeAudioManager.PARAM_RING_FILEPATH);
                boolean booleanValue = ((Boolean) hashMap.get(TraeAudioManager.PARAM_RING_LOOP)).booleanValue();
                int intValue3 = ((Integer) hashMap.get(TraeAudioManager.PARAM_RING_LOOPCOUNT)).intValue();
                boolean booleanValue2 = ((Boolean) hashMap.get(TraeAudioManager.PARAM_RING_MODE)).booleanValue();
                boolean z = true;
                if (TraeAudioManager.this._activeMode != 1) {
                    TraeAudioManager.this._activeMode = 2;
                }
                Intent intent = new Intent();
                intent.putExtra(TraeAudioManager.PARAM_RING_USERDATA_STRING, this.f45741e);
                TraeAudioManager.this.sendResBroadcast(intent, hashMap, 0);
                this.f45747k = TraeAudioManager.this._am.getMode();
                TraeMediaPlayer traeMediaPlayer = this.f45738b;
                if (TraeAudioManager.this._activeMode != 1) {
                    z = false;
                }
                traeMediaPlayer.playRing(intValue, intValue2, uri, str, booleanValue, intValue3, booleanValue2, z, TraeAudioManager.this._streamType);
                if (QLog.isColorLevel()) {
                    QLog.m27356w("TRAE", 2, " _ringUserdata:" + this.f45741e + " DurationMS:" + this.f45738b.getDuration());
                }
                if (!this.f45738b.hasCall()) {
                    m27313a(this.f45738b.getStreamType());
                }
                m27308b(this.f45738b.getStreamType());
                AudioDeviceInterface.LogTraceExit();
                return 0;
            } catch (Exception unused) {
                if (QLog.isColorLevel()) {
                    QLog.m27361e("TRAE", 2, " startRing err params");
                }
                return -1;
            }
        }

        /* renamed from: f */
        int m27299f(HashMap<String, Object> hashMap) {
            TraeMediaPlayer traeMediaPlayer;
            AudioDeviceInterface.LogTraceEntry(" activeMode:" + TraeAudioManager.this._activeMode + " _preRingMode:" + this.f45747k);
            if (TraeAudioManager.this._am != null && (traeMediaPlayer = this.f45738b) != null) {
                traeMediaPlayer.stopRing();
                if (!this.f45738b.hasCall() && TraeAudioManager.this._activeMode == 2) {
                    m27298g();
                    TraeAudioManager.this._activeMode = 0;
                }
                Intent intent = new Intent();
                intent.putExtra(TraeAudioManager.PARAM_RING_USERDATA_STRING, this.f45741e);
                TraeAudioManager.this.sendResBroadcast(intent, hashMap, 0);
                AudioDeviceInterface.LogTraceExit();
                return 0;
            } else if (!QLog.isColorLevel()) {
                return -1;
            } else {
                QLog.m27361e("TRAE", 2, " InternalStopRing am==null!!");
                return -1;
            }
        }

        /* renamed from: g */
        int m27297g(HashMap<String, Object> hashMap) {
            int i;
            AudioDeviceInterface.LogTraceEntry(" activeMode:" + TraeAudioManager.this._activeMode + " _preRingMode:" + this.f45747k);
            if (TraeAudioManager.this._am != null) {
                if (TraeAudioManager.this._activeMode == 2) {
                    i = this.f45738b.getStreamType();
                } else {
                    i = TraeAudioManager.this._streamType;
                }
                Intent intent = new Intent();
                intent.putExtra(TraeAudioManager.EXTRA_DATA_STREAMTYPE, i);
                TraeAudioManager.this.sendResBroadcast(intent, hashMap, 0);
                AudioDeviceInterface.LogTraceExit();
                return 0;
            } else if (!QLog.isColorLevel()) {
                return -1;
            } else {
                QLog.m27361e("TRAE", 2, " InternalStopRing am==null!!");
                return -1;
            }
        }

        /* renamed from: b */
        int m27308b(final int i) {
            if (TraeAudioManager.this._context == null) {
                return -1;
            }
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tencent.rtmp.sharp.jni.TraeAudioManager.f.4
                @Override // java.lang.Runnable
                public void run() {
                    Intent intent = new Intent();
                    intent.setAction(TraeAudioManager.ACTION_TRAEAUDIOMANAGER_NOTIFY);
                    intent.putExtra(TraeAudioManager.PARAM_OPERATION, TraeAudioManager.NOTIFY_STREAMTYPE_UPDATE);
                    intent.putExtra(TraeAudioManager.EXTRA_DATA_STREAMTYPE, i);
                    if (TraeAudioManager.this._context != null) {
                        TraeAudioManager.this._context.sendBroadcast(intent);
                    }
                }
            });
            return 0;
        }

        /* renamed from: i */
        int m27295i() {
            AudioDeviceInterface.LogTraceEntry(" activeMode:" + TraeAudioManager.this._activeMode + " _preRingMode:" + this.f45747k);
            if (TraeAudioManager.this._am == null) {
                if (QLog.isColorLevel()) {
                    QLog.m27361e("TRAE", 2, " interruptRing am==null!!");
                }
                return -1;
            } else if (TraeAudioManager.this._activeMode != 2) {
                if (QLog.isColorLevel()) {
                    QLog.m27361e("TRAE", 2, " not ACTIVE_RING!!");
                }
                return -1;
            } else {
                this.f45738b.stopRing();
                m27298g();
                TraeAudioManager.this._activeMode = 0;
                HashMap<String, Object> hashMap = new HashMap<>();
                hashMap.put(TraeAudioManager.PARAM_SESSIONID, Long.valueOf(this.f45739c));
                hashMap.put(TraeAudioManager.PARAM_OPERATION, this.f45740d);
                Intent intent = new Intent();
                intent.putExtra(TraeAudioManager.PARAM_RING_USERDATA_STRING, this.f45741e);
                TraeAudioManager.this.sendResBroadcast(intent, hashMap, 4);
                AudioDeviceInterface.LogTraceExit();
                return 0;
            }
        }

        /* renamed from: j */
        void m27294j() {
            HashMap<String, Object> hashMap = new HashMap<>();
            hashMap.put(TraeAudioManager.PARAM_SESSIONID, Long.valueOf(this.f45739c));
            hashMap.put(TraeAudioManager.PARAM_OPERATION, TraeAudioManager.NOTIFY_RING_COMPLETION);
            Intent intent = new Intent();
            intent.putExtra(TraeAudioManager.PARAM_RING_USERDATA_STRING, this.f45741e);
            TraeAudioManager.this.sendResBroadcast(intent, hashMap, 0);
        }
    }

    public static int SetSpeakerForTest(Context context, boolean z) {
        int i;
        _glock.lock();
        TraeAudioManager traeAudioManager = _ginstance;
        if (traeAudioManager != null) {
            i = traeAudioManager.InternalSetSpeaker(context, z);
        } else {
            if (QLog.isColorLevel()) {
                QLog.m27356w("TRAE", 2, "TraeAudioManager|static SetSpeakerForTest|null == _ginstance");
            }
            i = -1;
        }
        _glock.unlock();
        return i;
    }

    int InternalSetSpeaker(Context context, boolean z) {
        int i = -1;
        if (context == null) {
            if (QLog.isColorLevel()) {
                QLog.m27361e("TRAE", 2, "Could not InternalSetSpeaker - no context");
            }
            return -1;
        }
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            if (QLog.isColorLevel()) {
                QLog.m27361e("TRAE", 2, "Could not InternalSetSpeaker - no audio manager");
            }
            return -1;
        }
        if (QLog.isColorLevel()) {
            StringBuilder sb = new StringBuilder();
            sb.append("InternalSetSpeaker entry:speaker:");
            String str = "Y";
            sb.append(audioManager.isSpeakerphoneOn() ? str : "N");
            sb.append("-->:");
            if (!z) {
                str = "N";
            }
            sb.append(str);
            QLog.m27356w("TRAE", 2, sb.toString());
        }
        if (isCloseSystemAPM(this._modePolicy) && this._activeMode != 2) {
            return InternalSetSpeakerSpe(audioManager, z);
        }
        if (audioManager.isSpeakerphoneOn() != z) {
            audioManager.setSpeakerphoneOn(z);
        }
        if (audioManager.isSpeakerphoneOn() == z) {
            i = 0;
        }
        if (QLog.isColorLevel()) {
            QLog.m27356w("TRAE", 2, "InternalSetSpeaker exit:" + z + " res:" + i + " mode:" + audioManager.getMode());
        }
        return i;
    }

    int InternalSetSpeakerSpe(AudioManager audioManager, boolean z) {
        if (QLog.isColorLevel()) {
            QLog.m27356w("TRAE", 2, "InternalSetSpeakerSpe fac:" + Build.MANUFACTURER + " model:" + Build.MODEL + " st:" + this._streamType + " media_force_use:" + getForceUse(1));
        }
        int i = 0;
        if (z) {
            InternalSetMode(0);
            audioManager.setSpeakerphoneOn(true);
            setForceUse(1, 1);
        } else {
            InternalSetMode(3);
            audioManager.setSpeakerphoneOn(false);
            setForceUse(1, 0);
        }
        if (audioManager.isSpeakerphoneOn() != z) {
            i = -1;
        }
        if (QLog.isColorLevel()) {
            QLog.m27356w("TRAE", 2, "InternalSetSpeakerSpe exit:" + z + " res:" + i + " mode:" + audioManager.getMode());
        }
        return i;
    }

    void InternalSetMode(int i) {
        if (QLog.isColorLevel()) {
            QLog.m27356w("TRAE", 2, "SetMode entry:" + i);
        }
        AudioManager audioManager = this._am;
        if (audioManager != null) {
            audioManager.setMode(i);
            if (QLog.isColorLevel()) {
                StringBuilder sb = new StringBuilder();
                sb.append("setMode:");
                sb.append(i);
                sb.append(this._am.getMode() != i ? C16398a.f51288V : C16398a.f51290X);
                QLog.m27356w("TRAE", 2, sb.toString());
            }
        } else if (QLog.isColorLevel()) {
            QLog.m27356w("TRAE", 2, "setMode:" + i + " fail am=null");
        }
    }

    public static int registerAudioSession(boolean z, long j, Context context) {
        int i;
        _glock.lock();
        TraeAudioManager traeAudioManager = _ginstance;
        if (traeAudioManager != null) {
            if (z) {
                traeAudioManager._audioSessionHost.add(j, context);
            } else {
                traeAudioManager._audioSessionHost.remove(j);
            }
            i = 0;
        } else {
            i = -1;
        }
        _glock.unlock();
        return i;
    }

    public static int sendMessage(int i, HashMap<String, Object> hashMap) {
        _glock.lock();
        TraeAudioManager traeAudioManager = _ginstance;
        int internalSendMessage = traeAudioManager != null ? traeAudioManager.internalSendMessage(i, hashMap) : -1;
        _glock.unlock();
        return internalSendMessage;
    }

    public static int init(Context context) {
        TXCLog.m29913w("TRAE", "TraeAudioManager init _ginstance:" + _ginstance);
        AudioDeviceInterface.LogTraceEntry(" _ginstance:" + _ginstance);
        _glock.lock();
        if (_ginstance == null) {
            _ginstance = new TraeAudioManager(context);
        }
        _glock.unlock();
        AudioDeviceInterface.LogTraceExit();
        return 0;
    }

    public static void uninit() {
        TXCLog.m29913w("TRAE", "TraeAudioManager uninit _ginstance:" + _ginstance);
        AudioDeviceInterface.LogTraceEntry(" _ginstance:" + _ginstance);
        _glock.lock();
        TraeAudioManager traeAudioManager = _ginstance;
        if (traeAudioManager != null) {
            traeAudioManager.release();
            _ginstance = null;
        }
        _glock.unlock();
        AudioDeviceInterface.LogTraceExit();
    }

    TraeAudioManager(Context context) {
        this._context = null;
        this.mTraeAudioManagerLooper = null;
        AudioDeviceInterface.LogTraceEntry(" context:" + context);
        if (context != null) {
            this._context = context;
            this.mTraeAudioManagerLooper = new C13092f(this);
            C13092f fVar = this.mTraeAudioManagerLooper;
            AudioDeviceInterface.LogTraceExit();
        }
    }

    public void release() {
        AudioDeviceInterface.LogTraceEntry("");
        C13092f fVar = this.mTraeAudioManagerLooper;
        if (fVar != null) {
            fVar.m27314a();
            this.mTraeAudioManagerLooper = null;
        }
        AudioDeviceInterface.LogTraceExit();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent != null && context != null) {
            try {
                String action = intent.getAction();
                String stringExtra = intent.getStringExtra(PARAM_OPERATION);
                if (QLog.isColorLevel()) {
                    QLog.m27356w("TRAE", 2, "TraeAudioManager|onReceive::Action:" + intent.getAction());
                }
                if (this._deviceConfigManager != null) {
                    boolean c = this._deviceConfigManager.m27335c(DEVICE_WIREDHEADSET);
                    boolean c2 = this._deviceConfigManager.m27335c(DEVICE_BLUETOOTHHEADSET);
                    if ("android.intent.action.HEADSET_PLUG".equals(intent.getAction())) {
                        onHeadsetPlug(context, intent);
                        if (!c && this._deviceConfigManager.m27335c(DEVICE_WIREDHEADSET)) {
                            checkDevicePlug(DEVICE_WIREDHEADSET, true);
                        }
                        if (c && !this._deviceConfigManager.m27335c(DEVICE_WIREDHEADSET)) {
                            checkDevicePlug(DEVICE_WIREDHEADSET, false);
                        }
                    } else if (!"android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                        if (ACTION_TRAEAUDIOMANAGER_REQUEST.equals(action)) {
                            if (QLog.isColorLevel()) {
                                QLog.m27356w("TRAE", 2, "   OPERATION:" + stringExtra);
                            }
                            if (OPERATION_REGISTERAUDIOSESSION.equals(stringExtra)) {
                                registerAudioSession(intent.getBooleanExtra(REGISTERAUDIOSESSION_ISREGISTER, false), intent.getLongExtra(PARAM_SESSIONID, Long.MIN_VALUE), context);
                            } else if (OPERATION_STARTSERVICE.equals(stringExtra)) {
                                startService(stringExtra, intent.getLongExtra(PARAM_SESSIONID, Long.MIN_VALUE), false, intent.getStringExtra(EXTRA_DATA_DEVICECONFIG));
                            } else if (OPERATION_STOPSERVICE.equals(stringExtra)) {
                                stopService(stringExtra, intent.getLongExtra(PARAM_SESSIONID, Long.MIN_VALUE), false);
                            } else if (OPERATION_GETDEVICELIST.equals(stringExtra)) {
                                getDeviceList(stringExtra, intent.getLongExtra(PARAM_SESSIONID, Long.MIN_VALUE), false);
                            } else if (OPERATION_GETSTREAMTYPE.equals(stringExtra)) {
                                getStreamType(stringExtra, intent.getLongExtra(PARAM_SESSIONID, Long.MIN_VALUE), false);
                            } else if (OPERATION_CONNECTDEVICE.equals(stringExtra)) {
                                connectDevice(stringExtra, intent.getLongExtra(PARAM_SESSIONID, Long.MIN_VALUE), false, intent.getStringExtra(CONNECTDEVICE_DEVICENAME));
                            } else if (OPERATION_CONNECT_HIGHEST_PRIORITY_DEVICE.equals(stringExtra)) {
                                connectHighestPriorityDevice(stringExtra, intent.getLongExtra(PARAM_SESSIONID, Long.MIN_VALUE), false);
                            } else if (OPERATION_EARACTION.equals(stringExtra)) {
                                earAction(stringExtra, intent.getLongExtra(PARAM_SESSIONID, Long.MIN_VALUE), false, intent.getIntExtra(EXTRA_EARACTION, -1));
                            } else if (OPERATION_ISDEVICECHANGABLED.equals(stringExtra)) {
                                isDeviceChangabled(stringExtra, intent.getLongExtra(PARAM_SESSIONID, Long.MIN_VALUE), false);
                            } else if (OPERATION_GETCONNECTEDDEVICE.equals(stringExtra)) {
                                getConnectedDevice(stringExtra, intent.getLongExtra(PARAM_SESSIONID, Long.MIN_VALUE), false);
                            } else if (OPERATION_GETCONNECTINGDEVICE.equals(stringExtra)) {
                                getConnectingDevice(stringExtra, intent.getLongExtra(PARAM_SESSIONID, Long.MIN_VALUE), false);
                            } else if (OPERATION_VOICECALL_PREPROCESS.equals(stringExtra)) {
                                voicecallPreprocess(stringExtra, intent.getLongExtra(PARAM_SESSIONID, Long.MIN_VALUE), false, intent.getIntExtra(PARAM_MODEPOLICY, -1), intent.getIntExtra(PARAM_STREAMTYPE, -1));
                            } else if (OPERATION_VOICECALL_POSTPROCESS.equals(stringExtra)) {
                                voicecallPostprocess(stringExtra, intent.getLongExtra(PARAM_SESSIONID, Long.MIN_VALUE), false);
                            } else if (OPERATION_VOICECALL_AUDIOPARAM_CHANGED.equals(stringExtra)) {
                                voiceCallAudioParamChanged(stringExtra, intent.getLongExtra(PARAM_SESSIONID, Long.MIN_VALUE), false, intent.getIntExtra(PARAM_MODEPOLICY, -1), intent.getIntExtra(PARAM_STREAMTYPE, -1));
                            } else if (OPERATION_STARTRING.equals(stringExtra)) {
                                String stringExtra2 = intent.getStringExtra(PARAM_RING_FILEPATH);
                                boolean booleanExtra = intent.getBooleanExtra(PARAM_RING_LOOP, false);
                                String stringExtra3 = intent.getStringExtra(PARAM_RING_USERDATA_STRING);
                                int intExtra = intent.getIntExtra(PARAM_RING_LOOPCOUNT, 1);
                                boolean booleanExtra2 = intent.getBooleanExtra(PARAM_RING_MODE, false);
                                startRing(stringExtra, intent.getLongExtra(PARAM_SESSIONID, Long.MIN_VALUE), false, intent.getIntExtra(PARAM_RING_DATASOURCE, -1), intent.getIntExtra(PARAM_RING_RSID, -1), (Uri) intent.getParcelableExtra(PARAM_RING_URI), stringExtra2, booleanExtra, intExtra, stringExtra3, booleanExtra2);
                            } else if (OPERATION_STOPRING.equals(stringExtra)) {
                                stopRing(stringExtra, intent.getLongExtra(PARAM_SESSIONID, Long.MIN_VALUE), false);
                            }
                        } else if (this._deviceConfigManager != null) {
                            if (this._bluetoothCheck != null) {
                                this._bluetoothCheck.m27351a(context, intent, this._deviceConfigManager);
                            }
                            if (!c2 && this._deviceConfigManager.m27335c(DEVICE_BLUETOOTHHEADSET)) {
                                checkDevicePlug(DEVICE_BLUETOOTHHEADSET, true);
                            }
                            if (c2 && !this._deviceConfigManager.m27335c(DEVICE_BLUETOOTHHEADSET)) {
                                checkDevicePlug(DEVICE_BLUETOOTHHEADSET, false);
                            }
                        }
                    }
                } else if (QLog.isColorLevel()) {
                    QLog.m27363d("TRAE", 2, "_deviceConfigManager null!");
                }
            } catch (Exception unused) {
            }
        } else if (QLog.isColorLevel()) {
            QLog.m27363d("TRAE", 2, "onReceive intent or context is null!");
        }
    }

    void onHeadsetPlug(Context context, Intent intent) {
        String stringExtra = intent.getStringExtra("name");
        if (stringExtra == null) {
            stringExtra = "unkonw";
        }
        String str = " [" + stringExtra + "] ";
        int intExtra = intent.getIntExtra(TransferTable.f7661e, -1);
        if (intExtra != -1) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(intExtra == 0 ? "unplugged" : "plugged");
            str = sb.toString();
        }
        String str2 = str + " mic:";
        int intExtra2 = intent.getIntExtra("microphone", -1);
        boolean z = true;
        if (intExtra2 != -1) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append(intExtra2 == 1 ? "Y" : "unkown");
            str2 = sb2.toString();
        }
        if (QLog.isColorLevel()) {
            QLog.m27356w("TRAE", 2, "onHeadsetPlug:: " + str2);
        }
        C13090e eVar = this._deviceConfigManager;
        if (1 != intExtra) {
            z = false;
        }
        eVar.m27339a(DEVICE_WIREDHEADSET, z);
        if (QLog.isColorLevel()) {
            QLog.m27356w("TRAE", 2, "onHeadsetPlug exit");
        }
    }

    int internalSendMessage(int i, HashMap<String, Object> hashMap) {
        C13092f fVar = this.mTraeAudioManagerLooper;
        if (fVar != null) {
            return fVar.m27312a(i, hashMap);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getDeviceList(String str, long j, boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put(PARAM_SESSIONID, Long.valueOf(j));
        hashMap.put(PARAM_OPERATION, str);
        hashMap.put(PARAM_ISHOSTSIDE, Boolean.valueOf(z));
        return sendMessage(C15987c.f49626j, hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getStreamType(String str, long j, boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put(PARAM_SESSIONID, Long.valueOf(j));
        hashMap.put(PARAM_OPERATION, str);
        hashMap.put(PARAM_ISHOSTSIDE, Boolean.valueOf(z));
        return sendMessage(32784, hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int startService(String str, long j, boolean z, String str2) {
        if (str2.length() <= 0) {
            return -1;
        }
        HashMap hashMap = new HashMap();
        hashMap.put(PARAM_SESSIONID, Long.valueOf(j));
        hashMap.put(PARAM_OPERATION, str);
        hashMap.put(PARAM_ISHOSTSIDE, Boolean.valueOf(z));
        hashMap.put(EXTRA_DATA_DEVICECONFIG, str2);
        return sendMessage(C15987c.f49624h, hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int stopService(String str, long j, boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put(PARAM_SESSIONID, Long.valueOf(j));
        hashMap.put(PARAM_OPERATION, str);
        hashMap.put(PARAM_ISHOSTSIDE, Boolean.valueOf(z));
        return sendMessage(32773, hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int connectDevice(String str, long j, boolean z, String str2) {
        if (str2 == null) {
            return -1;
        }
        HashMap hashMap = new HashMap();
        hashMap.put(PARAM_SESSIONID, Long.valueOf(j));
        hashMap.put(PARAM_OPERATION, str);
        hashMap.put(PARAM_ISHOSTSIDE, Boolean.valueOf(z));
        hashMap.put(CONNECTDEVICE_DEVICENAME, str2);
        hashMap.put(PARAM_DEVICE, str2);
        return sendMessage(C15987c.f49627k, hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int connectHighestPriorityDevice(String str, long j, boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put(PARAM_SESSIONID, Long.valueOf(j));
        hashMap.put(PARAM_OPERATION, str);
        hashMap.put(PARAM_ISHOSTSIDE, Boolean.valueOf(z));
        return sendMessage(32789, hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int earAction(String str, long j, boolean z, int i) {
        if (i != 0 && i != 1) {
            return -1;
        }
        HashMap hashMap = new HashMap();
        hashMap.put(PARAM_SESSIONID, Long.valueOf(j));
        hashMap.put(PARAM_OPERATION, str);
        hashMap.put(PARAM_ISHOSTSIDE, Boolean.valueOf(z));
        hashMap.put(EXTRA_EARACTION, Integer.valueOf(i));
        return sendMessage(C15987c.f49628l, hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int isDeviceChangabled(String str, long j, boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put(PARAM_SESSIONID, Long.valueOf(j));
        hashMap.put(PARAM_OPERATION, str);
        hashMap.put(PARAM_ISHOSTSIDE, Boolean.valueOf(z));
        return sendMessage(C15987c.f49629m, hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getConnectedDevice(String str, long j, boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put(PARAM_SESSIONID, Long.valueOf(j));
        hashMap.put(PARAM_OPERATION, str);
        hashMap.put(PARAM_ISHOSTSIDE, Boolean.valueOf(z));
        return sendMessage(32778, hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getConnectingDevice(String str, long j, boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put(PARAM_SESSIONID, Long.valueOf(j));
        hashMap.put(PARAM_OPERATION, str);
        hashMap.put(PARAM_ISHOSTSIDE, Boolean.valueOf(z));
        return sendMessage(32779, hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int voicecallPreprocess(String str, long j, boolean z, int i, int i2) {
        HashMap hashMap = new HashMap();
        hashMap.put(PARAM_SESSIONID, Long.valueOf(j));
        hashMap.put(PARAM_OPERATION, str);
        hashMap.put(PARAM_ISHOSTSIDE, Boolean.valueOf(z));
        hashMap.put(PARAM_MODEPOLICY, Integer.valueOf(i));
        hashMap.put(PARAM_STREAMTYPE, Integer.valueOf(i2));
        return sendMessage(32780, hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int voicecallPostprocess(String str, long j, boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put(PARAM_SESSIONID, Long.valueOf(j));
        hashMap.put(PARAM_OPERATION, str);
        hashMap.put(PARAM_ISHOSTSIDE, Boolean.valueOf(z));
        return sendMessage(32781, hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int voiceCallAudioParamChanged(String str, long j, boolean z, int i, int i2) {
        HashMap hashMap = new HashMap();
        hashMap.put(PARAM_SESSIONID, Long.valueOf(j));
        hashMap.put(PARAM_OPERATION, str);
        hashMap.put(PARAM_ISHOSTSIDE, Boolean.valueOf(z));
        hashMap.put(PARAM_MODEPOLICY, Integer.valueOf(i));
        hashMap.put(PARAM_STREAMTYPE, Integer.valueOf(i2));
        return sendMessage(32788, hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int startRing(String str, long j, boolean z, int i, int i2, Uri uri, String str2, boolean z2, int i3, String str3, boolean z3) {
        HashMap hashMap = new HashMap();
        hashMap.put(PARAM_SESSIONID, Long.valueOf(j));
        hashMap.put(PARAM_OPERATION, str);
        hashMap.put(PARAM_ISHOSTSIDE, Boolean.valueOf(z));
        hashMap.put(PARAM_RING_DATASOURCE, Integer.valueOf(i));
        hashMap.put(PARAM_RING_RSID, Integer.valueOf(i2));
        hashMap.put(PARAM_RING_URI, uri);
        hashMap.put(PARAM_RING_FILEPATH, str2);
        hashMap.put(PARAM_RING_LOOP, Boolean.valueOf(z2));
        hashMap.put(PARAM_RING_LOOPCOUNT, Integer.valueOf(i3));
        hashMap.put(PARAM_RING_MODE, Boolean.valueOf(z3));
        hashMap.put(PARAM_RING_USERDATA_STRING, str3);
        return sendMessage(32782, hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int stopRing(String str, long j, boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put(PARAM_SESSIONID, Long.valueOf(j));
        hashMap.put(PARAM_OPERATION, str);
        hashMap.put(PARAM_ISHOSTSIDE, Boolean.valueOf(z));
        return sendMessage(32783, hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int requestReleaseAudioFocus(String str, long j, boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put(PARAM_SESSIONID, Long.valueOf(j));
        hashMap.put(PARAM_OPERATION, str);
        hashMap.put(PARAM_ISHOSTSIDE, Boolean.valueOf(z));
        return sendMessage(32790, hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int recoverAudioFocus(String str, long j, boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put(PARAM_SESSIONID, Long.valueOf(j));
        hashMap.put(PARAM_OPERATION, str);
        hashMap.put(PARAM_ISHOSTSIDE, Boolean.valueOf(z));
        return sendMessage(32791, hashMap);
    }

    int InternalSessionConnectDevice(HashMap<String, Object> hashMap) {
        int i;
        AudioDeviceInterface.LogTraceEntry("");
        if (hashMap == null || this._context == null) {
            return -1;
        }
        if (IsMusicScene) {
            if (QLog.isColorLevel()) {
                QLog.m27356w("TRAE", 2, "MusicScene: InternalSessionConnectDevice failed");
            }
            return -1;
        }
        String str = (String) hashMap.get(PARAM_DEVICE);
        TXCLog.m29913w("TRAE", "ConnectDevice: " + str);
        boolean InternalIsDeviceChangeable = InternalIsDeviceChangeable();
        if (!checkDevName(str)) {
            i = 7;
        } else {
            i = !this._deviceConfigManager.m27335c(str) ? 8 : !InternalIsDeviceChangeable ? 9 : 0;
        }
        if (QLog.isColorLevel()) {
            StringBuilder sb = new StringBuilder();
            sb.append("sessonID:");
            sb.append((Long) hashMap.get(PARAM_SESSIONID));
            sb.append(" devName:");
            sb.append(str);
            sb.append(" bChangabled:");
            sb.append(InternalIsDeviceChangeable ? "Y" : "N");
            sb.append(" err:");
            sb.append(i);
            QLog.m27356w("TRAE", 2, sb.toString());
        }
        if (i != 0) {
            Intent intent = new Intent();
            intent.putExtra(CONNECTDEVICE_RESULT_DEVICENAME, (String) hashMap.get(PARAM_DEVICE));
            sendResBroadcast(intent, hashMap, i);
            return -1;
        } else if (str.equals(this._deviceConfigManager.m27326h())) {
            if (QLog.isColorLevel()) {
                QLog.m27361e("TRAE", 2, " --has connected!");
            }
            Intent intent2 = new Intent();
            intent2.putExtra(CONNECTDEVICE_RESULT_DEVICENAME, (String) hashMap.get(PARAM_DEVICE));
            sendResBroadcast(intent2, hashMap, i);
            return 0;
        } else {
            if (QLog.isColorLevel()) {
                QLog.m27356w("TRAE", 2, " --connecting...");
            }
            InternalConnectDevice(str, hashMap, false);
            AudioDeviceInterface.LogTraceExit();
            return 0;
        }
    }

    int InternalConnectDevice(String str, HashMap<String, Object> hashMap, boolean z) {
        AudioDeviceInterface.LogTraceEntry(" devName:" + str);
        if (str == null) {
            return -1;
        }
        if (IsMusicScene && str.equals(DEVICE_EARPHONE)) {
            if (QLog.isColorLevel()) {
                QLog.m27361e("TRAE", 2, "MusicScene, Connect device:" + str + " failed");
            }
            return -1;
        } else if (!z && !this._deviceConfigManager.m27326h().equals(DEVICE_NONE) && str.equals(this._deviceConfigManager.m27326h())) {
            return 0;
        } else {
            if (!checkDevName(str) || !this._deviceConfigManager.m27335c(str)) {
                if (QLog.isColorLevel()) {
                    QLog.m27361e("TRAE", 2, " checkDevName fail");
                }
                return -1;
            } else if (!InternalIsDeviceChangeable()) {
                if (QLog.isColorLevel()) {
                    QLog.m27361e("TRAE", 2, " InternalIsDeviceChangeable fail");
                }
                return -1;
            } else {
                if (this._switchThread != null) {
                    if (QLog.isColorLevel()) {
                        QLog.m27356w("TRAE", 2, "_switchThread:" + this._switchThread.mo27289b());
                    }
                    this._switchThread.m27286f();
                    this._switchThread = null;
                }
                if (str.equals(DEVICE_EARPHONE)) {
                    this._switchThread = new C13098h();
                } else if (str.equals(DEVICE_SPEAKERPHONE)) {
                    this._switchThread = new C13100j();
                } else if (str.equals(DEVICE_WIREDHEADSET)) {
                    this._switchThread = new C13099i();
                } else if (str.equals(DEVICE_BLUETOOTHHEADSET)) {
                    this._switchThread = new C13097g();
                }
                AbstractC13101k kVar = this._switchThread;
                if (kVar != null) {
                    kVar.m27290a(hashMap);
                    this._switchThread.start();
                }
                AudioDeviceInterface.LogTraceExit();
                return 0;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.rtmp.sharp.jni.TraeAudioManager$k */
    /* loaded from: classes5.dex */
    public abstract class AbstractC13101k extends Thread {

        /* renamed from: b */
        boolean f45762b = true;

        /* renamed from: c */
        boolean[] f45763c = {false};

        /* renamed from: d */
        HashMap<String, Object> f45764d = null;

        /* renamed from: e */
        long f45765e = 0;

        /* renamed from: a */
        public abstract void mo27292a();

        /* renamed from: b */
        public abstract String mo27289b();

        /* renamed from: c */
        public abstract void mo27288c();

        AbstractC13101k() {
            if (QLog.isColorLevel()) {
                QLog.m27356w("TRAE", 2, " ++switchThread:" + mo27289b());
            }
        }

        /* renamed from: a */
        public void m27290a(HashMap<String, Object> hashMap) {
            this.f45764d = hashMap;
        }

        /* renamed from: e */
        void m27287e() {
            TraeAudioManager.this._deviceConfigManager.m27327g(mo27289b());
            m27291a(0);
        }

        /* renamed from: a */
        void m27291a(int i) {
            TraeAudioManager.this.InternalNotifyDeviceChangableUpdate();
            AudioDeviceInterface.LogTraceEntry(mo27289b() + " err:" + i);
            if (this.f45764d == null) {
                TraeAudioManager.this.InternalNotifyDeviceListUpdate();
                return;
            }
            TraeAudioManager traeAudioManager = TraeAudioManager.this;
            traeAudioManager.sessionConnectedDev = traeAudioManager._deviceConfigManager.m27326h();
            Long l = (Long) this.f45764d.get(TraeAudioManager.PARAM_SESSIONID);
            if (QLog.isColorLevel()) {
                QLog.m27356w("TRAE", 2, " sessonID:" + l);
            }
            if (l == null || l.longValue() == Long.MIN_VALUE) {
                TraeAudioManager.this.InternalNotifyDeviceListUpdate();
                if (QLog.isColorLevel()) {
                    QLog.m27356w("TRAE", 2, "processDeviceConnectRes sid null,don't send res");
                    return;
                }
                return;
            }
            Intent intent = new Intent();
            intent.putExtra(TraeAudioManager.CONNECTDEVICE_RESULT_DEVICENAME, (String) this.f45764d.get(TraeAudioManager.PARAM_DEVICE));
            if (TraeAudioManager.this.sendResBroadcast(intent, this.f45764d, i) == 0) {
                TraeAudioManager.this.InternalNotifyDeviceListUpdate();
            }
            AudioDeviceInterface.LogTraceExit();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            AudioDeviceInterface.LogTraceEntry(mo27289b());
            TraeAudioManager.this._deviceConfigManager.m27329f(mo27289b());
            TraeAudioManager.this.InternalNotifyDeviceChangableUpdate();
            mo27292a();
            synchronized (this.f45763c) {
                this.f45763c[0] = true;
                this.f45763c.notify();
            }
            AudioDeviceInterface.LogTraceExit();
        }

        /* renamed from: f */
        public void m27286f() {
            AudioDeviceInterface.LogTraceEntry(mo27289b());
            this.f45762b = false;
            if (QLog.isColorLevel()) {
                QLog.m27356w("TRAE", 2, " quit:" + mo27289b() + " _running:" + this.f45762b);
            }
            interrupt();
            mo27288c();
            synchronized (this.f45763c) {
                if (!this.f45763c[0]) {
                    try {
                        this.f45763c.wait();
                    } catch (InterruptedException unused) {
                    }
                }
            }
            AudioDeviceInterface.LogTraceExit();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.rtmp.sharp.jni.TraeAudioManager$h */
    /* loaded from: classes5.dex */
    public class C13098h extends AbstractC13101k {
        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13101k
        /* renamed from: b */
        public String mo27289b() {
            return TraeAudioManager.DEVICE_EARPHONE;
        }

        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13101k
        /* renamed from: c */
        public void mo27288c() {
        }

        C13098h() {
            super();
        }

        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13101k
        /* renamed from: a */
        public void mo27292a() {
            if (TraeAudioManager.IsUpdateSceneFlag) {
                m27287e();
            }
            if (QLog.isColorLevel()) {
                QLog.m27356w("TRAE", 2, "connect earphone: do nothing");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.rtmp.sharp.jni.TraeAudioManager$j */
    /* loaded from: classes5.dex */
    public class C13100j extends AbstractC13101k {
        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13101k
        /* renamed from: b */
        public String mo27289b() {
            return TraeAudioManager.DEVICE_SPEAKERPHONE;
        }

        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13101k
        /* renamed from: c */
        public void mo27288c() {
        }

        C13100j() {
            super();
        }

        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13101k
        /* renamed from: a */
        public void mo27292a() {
            if (!TraeAudioManager.IsMusicScene && TraeAudioManager.IsUpdateSceneFlag) {
                m27287e();
            }
            if (QLog.isColorLevel()) {
                QLog.m27356w("TRAE", 2, "connect speakerPhone: do nothing");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.rtmp.sharp.jni.TraeAudioManager$i */
    /* loaded from: classes5.dex */
    public class C13099i extends AbstractC13101k {
        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13101k
        /* renamed from: b */
        public String mo27289b() {
            return TraeAudioManager.DEVICE_WIREDHEADSET;
        }

        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13101k
        /* renamed from: c */
        public void mo27288c() {
        }

        C13099i() {
            super();
        }

        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13101k
        /* renamed from: a */
        public void mo27292a() {
            if (!TraeAudioManager.IsMusicScene && TraeAudioManager.IsUpdateSceneFlag) {
                TraeAudioManager.this._am.setWiredHeadsetOn(true);
            }
            m27287e();
            if (QLog.isColorLevel()) {
                QLog.m27356w("TRAE", 2, "connect headset: do nothing");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.rtmp.sharp.jni.TraeAudioManager$g */
    /* loaded from: classes5.dex */
    public class C13097g extends AbstractC13101k {
        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13101k
        /* renamed from: b */
        public String mo27289b() {
            return TraeAudioManager.DEVICE_BLUETOOTHHEADSET;
        }

        C13097g() {
            super();
        }

        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13101k
        /* renamed from: a */
        public void mo27292a() {
            if (QLog.isColorLevel()) {
                QLog.m27356w("TRAE", 2, "connect bluetoothHeadset: do nothing");
            }
            m27287e();
        }

        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13101k
        @TargetApi(8)
        /* renamed from: c */
        public void mo27288c() {
            if (TraeAudioManager.this._am != null) {
                m27293d();
            }
        }

        @TargetApi(8)
        /* renamed from: d */
        void m27293d() {
            if (Build.VERSION.SDK_INT > 8) {
                TraeAudioManager.this._am.stopBluetoothSco();
            }
            TraeAudioManager.this._am.setBluetoothScoOn(false);
        }
    }

    int InternalSessionIsDeviceChangabled(HashMap<String, Object> hashMap) {
        Intent intent = new Intent();
        intent.putExtra(ISDEVICECHANGABLED_RESULT_ISCHANGABLED, InternalIsDeviceChangeable());
        sendResBroadcast(intent, hashMap, 0);
        return 0;
    }

    boolean InternalIsDeviceChangeable() {
        String g = this._deviceConfigManager.m27328g();
        return g == null || g.equals(DEVICE_NONE) || g.equals("");
    }

    int InternalSessionGetConnectedDevice(HashMap<String, Object> hashMap) {
        Intent intent = new Intent();
        intent.putExtra(GETCONNECTEDDEVICE_RESULT_LIST, this._deviceConfigManager.m27326h());
        sendResBroadcast(intent, hashMap, 0);
        return 0;
    }

    int InternalSessionGetConnectingDevice(HashMap<String, Object> hashMap) {
        Intent intent = new Intent();
        intent.putExtra(GETCONNECTINGDEVICE_RESULT_LIST, this._deviceConfigManager.m27328g());
        sendResBroadcast(intent, hashMap, 0);
        return 0;
    }

    int sendResBroadcast(final Intent intent, HashMap<String, Object> hashMap, final int i) {
        if (this._context == null) {
            return -1;
        }
        Long l = (Long) hashMap.get(PARAM_SESSIONID);
        if (QLog.isColorLevel()) {
            QLog.m27356w("TRAE", 2, " sessonID:" + l + ConstantUtils.PLACEHOLDER_STR_ONE + ((String) hashMap.get(PARAM_OPERATION)));
        }
        if (l == null || l.longValue() == Long.MIN_VALUE) {
            InternalNotifyDeviceListUpdate();
            if (QLog.isColorLevel()) {
                QLog.m27361e("TRAE", 2, "sendResBroadcast sid null,don't send res");
            }
            return -1;
        }
        final Long l2 = (Long) hashMap.get(PARAM_SESSIONID);
        final String str = (String) hashMap.get(PARAM_OPERATION);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tencent.rtmp.sharp.jni.TraeAudioManager.1
            @Override // java.lang.Runnable
            public void run() {
                intent.setAction(TraeAudioManager.ACTION_TRAEAUDIOMANAGER_RES);
                intent.putExtra(TraeAudioManager.PARAM_SESSIONID, l2);
                intent.putExtra(TraeAudioManager.PARAM_OPERATION, str);
                intent.putExtra(TraeAudioManager.PARAM_RES_ERRCODE, i);
                if (TraeAudioManager.this._context != null) {
                    TraeAudioManager.this._context.sendBroadcast(intent);
                }
            }
        });
        return 0;
    }

    int InternalNotifyDeviceListUpdate() {
        AudioDeviceInterface.LogTraceEntry("");
        if (this._context == null) {
            return -1;
        }
        HashMap<String, Object> j = this._deviceConfigManager.m27324j();
        final ArrayList arrayList = (ArrayList) j.get(EXTRA_DATA_AVAILABLEDEVICE_LIST);
        final String str = (String) j.get(EXTRA_DATA_CONNECTEDDEVICE);
        final String str2 = (String) j.get(EXTRA_DATA_PREV_CONNECTEDDEVICE);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tencent.rtmp.sharp.jni.TraeAudioManager.2
            @Override // java.lang.Runnable
            public void run() {
                Intent intent = new Intent();
                intent.setAction(TraeAudioManager.ACTION_TRAEAUDIOMANAGER_NOTIFY);
                intent.putExtra(TraeAudioManager.PARAM_OPERATION, TraeAudioManager.NOTIFY_DEVICELIST_UPDATE);
                intent.putExtra(TraeAudioManager.EXTRA_DATA_AVAILABLEDEVICE_LIST, (String[]) arrayList.toArray(new String[0]));
                intent.putExtra(TraeAudioManager.EXTRA_DATA_CONNECTEDDEVICE, str);
                intent.putExtra(TraeAudioManager.EXTRA_DATA_PREV_CONNECTEDDEVICE, str2);
                intent.putExtra(TraeAudioManager.EXTRA_DATA_IF_HAS_BLUETOOTH_THIS_IS_NAME, TraeAudioManager.this._deviceConfigManager.m27334d());
                if (TraeAudioManager.this._context != null) {
                    TraeAudioManager.this._context.sendBroadcast(intent);
                }
            }
        });
        AudioDeviceInterface.LogTraceExit();
        return 0;
    }

    int InternalNotifyDeviceChangableUpdate() {
        if (this._context == null) {
            return -1;
        }
        final boolean InternalIsDeviceChangeable = InternalIsDeviceChangeable();
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tencent.rtmp.sharp.jni.TraeAudioManager.3
            @Override // java.lang.Runnable
            public void run() {
                Intent intent = new Intent();
                intent.setAction(TraeAudioManager.ACTION_TRAEAUDIOMANAGER_NOTIFY);
                intent.putExtra(TraeAudioManager.PARAM_OPERATION, TraeAudioManager.NOTIFY_DEVICECHANGABLE_UPDATE);
                intent.putExtra(TraeAudioManager.NOTIFY_DEVICECHANGABLE_UPDATE_DATE, InternalIsDeviceChangeable);
                if (TraeAudioManager.this._context != null) {
                    TraeAudioManager.this._context.sendBroadcast(intent);
                }
            }
        });
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.rtmp.sharp.jni.TraeAudioManager$d */
    /* loaded from: classes5.dex */
    public abstract class AbstractC13089d {
        /* renamed from: a */
        public abstract void mo27354a();

        /* renamed from: a */
        abstract void mo27352a(Context context, Intent intent);

        /* renamed from: a */
        abstract void mo27349a(IntentFilter intentFilter);

        /* renamed from: a */
        public abstract boolean mo27350a(Context context, C13090e eVar);

        /* renamed from: b */
        public abstract boolean mo27348b();

        /* renamed from: c */
        public abstract String mo27345c();

        AbstractC13089d() {
        }

        /* renamed from: b */
        public void m27346b(IntentFilter intentFilter) {
            intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
            intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
            mo27349a(intentFilter);
        }

        /* renamed from: a */
        public void m27351a(Context context, Intent intent, C13090e eVar) {
            if ("android.bluetooth.adapter.action.STATE_CHANGED".equals(intent.getAction())) {
                int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1);
                int intExtra2 = intent.getIntExtra("android.bluetooth.adapter.extra.PREVIOUS_STATE", -1);
                if (QLog.isColorLevel()) {
                    QLog.m27356w("TRAE", 2, "BT ACTION_STATE_CHANGED|   EXTRA_STATE " + m27353a(intExtra));
                }
                if (QLog.isColorLevel()) {
                    QLog.m27356w("TRAE", 2, "BT ACTION_STATE_CHANGED|   EXTRA_PREVIOUS_STATE " + m27353a(intExtra2));
                }
                if (intExtra == 10) {
                    if (QLog.isColorLevel()) {
                        QLog.m27356w("TRAE", 2, "    BT off");
                    }
                    eVar.m27339a(TraeAudioManager.DEVICE_BLUETOOTHHEADSET, false);
                } else if (intExtra == 12 && QLog.isColorLevel()) {
                    QLog.m27356w("TRAE", 2, "BT OFF-->ON,Visiable it...");
                }
            } else if ("android.bluetooth.device.action.ACL_CONNECTED".equals(intent.getAction()) && Build.VERSION.SDK_INT < 11) {
            } else {
                if (!"android.bluetooth.device.action.ACL_DISCONNECTED".equals(intent.getAction()) || Build.VERSION.SDK_INT >= 11) {
                    mo27352a(context, intent);
                }
            }
        }

        /* renamed from: a */
        String m27353a(int i) {
            String str;
            switch (i) {
                case 10:
                    str = "STATE_OFF";
                    break;
                case 11:
                    str = "STATE_TURNING_ON";
                    break;
                case 12:
                    str = "STATE_ON";
                    break;
                case 13:
                    str = "STATE_TURNING_OFF";
                    break;
                default:
                    str = "unknow";
                    break;
            }
            return str + C16737c.f52579I + i;
        }

        /* renamed from: b */
        String m27347b(int i) {
            String str = i != -1 ? i != 0 ? i != 1 ? i != 2 ? "unknow" : "SCO_AUDIO_STATE_CONNECTING" : "SCO_AUDIO_STATE_CONNECTED" : "SCO_AUDIO_STATE_DISCONNECTED" : "SCO_AUDIO_STATE_ERROR";
            return str + C16737c.f52579I + i;
        }

        /* renamed from: c */
        String m27344c(int i) {
            String str = i != 0 ? i != 1 ? i != 2 ? i != 3 ? "unknow" : "STATE_DISCONNECTING" : "STATE_CONNECTED" : "STATE_CONNECTING" : "STATE_DISCONNECTED";
            return str + C16737c.f52579I + i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.rtmp.sharp.jni.TraeAudioManager$b */
    /* loaded from: classes5.dex */
    public class C13087b extends AbstractC13089d {
        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13089d
        /* renamed from: a */
        public void mo27354a() {
        }

        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13089d
        /* renamed from: a */
        void mo27352a(Context context, Intent intent) {
        }

        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13089d
        /* renamed from: a */
        void mo27349a(IntentFilter intentFilter) {
        }

        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13089d
        /* renamed from: a */
        public boolean mo27350a(Context context, C13090e eVar) {
            return true;
        }

        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13089d
        /* renamed from: b */
        public boolean mo27348b() {
            return false;
        }

        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13089d
        /* renamed from: c */
        public String mo27345c() {
            return "BluetoohHeadsetCheckFake";
        }

        C13087b() {
            super();
        }
    }

    public AbstractC13089d CreateBluetoothCheck(Context context, C13090e eVar) {
        AbstractC13089d dVar;
        if (Build.VERSION.SDK_INT >= 11) {
            dVar = new C13086a();
        } else if (Build.VERSION.SDK_INT != 18) {
            dVar = new C13088c();
        } else {
            dVar = new C13087b();
        }
        if (!dVar.mo27350a(context, eVar)) {
            dVar = new C13087b();
        }
        if (QLog.isColorLevel()) {
            StringBuilder sb = new StringBuilder();
            sb.append("CreateBluetoothCheck:");
            sb.append(dVar.mo27345c());
            sb.append(" skip android4.3:");
            sb.append(Build.VERSION.SDK_INT == 18 ? "Y" : "N");
            QLog.m27356w("TRAE", 2, sb.toString());
        }
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @TargetApi(11)
    /* renamed from: com.tencent.rtmp.sharp.jni.TraeAudioManager$a */
    /* loaded from: classes5.dex */
    public class C13086a extends AbstractC13089d implements BluetoothProfile.ServiceListener {

        /* renamed from: a */
        Context f45710a = null;

        /* renamed from: b */
        C13090e f45711b = null;

        /* renamed from: c */
        BluetoothAdapter f45712c = null;

        /* renamed from: d */
        BluetoothProfile f45713d = null;

        /* renamed from: f */
        private final ReentrantLock f45715f = new ReentrantLock();

        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13089d
        /* renamed from: c */
        public String mo27345c() {
            return "BluetoohHeadsetCheck";
        }

        C13086a() {
            super();
        }

        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13089d
        @TargetApi(11)
        /* renamed from: a */
        public boolean mo27350a(Context context, C13090e eVar) {
            AudioDeviceInterface.LogTraceEntry("");
            if (context == null || eVar == null) {
                if (QLog.isColorLevel()) {
                    QLog.m27361e("TRAE", 2, " err ctx==null||_devCfg==null");
                }
                return false;
            }
            this.f45710a = context;
            this.f45711b = eVar;
            this.f45712c = BluetoothAdapter.getDefaultAdapter();
            if (this.f45712c == null) {
                if (QLog.isColorLevel()) {
                    QLog.m27361e("TRAE", 2, " err getDefaultAdapter fail!");
                }
                return false;
            }
            this.f45715f.lock();
            try {
                if (!this.f45712c.isEnabled() || this.f45713d != null || this.f45712c.getProfileProxy(this.f45710a, this, 1)) {
                    this.f45715f.unlock();
                    AudioDeviceInterface.LogTraceExit();
                    return true;
                }
                if (QLog.isColorLevel()) {
                    QLog.m27361e("TRAE", 2, "BluetoohHeadsetCheck: getProfileProxy HEADSET fail!");
                }
                return false;
            } finally {
                this.f45715f.unlock();
            }
        }

        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13089d
        /* renamed from: a */
        public void mo27354a() {
            AudioDeviceInterface.LogTraceEntry("_profile:" + this.f45713d);
            this.f45715f.lock();
            try {
                try {
                    if (this.f45712c != null) {
                        if (this.f45713d != null) {
                            this.f45712c.closeProfileProxy(1, this.f45713d);
                        }
                        this.f45713d = null;
                    }
                } catch (Exception e) {
                    if (QLog.isColorLevel()) {
                        QLog.m27356w("TRAE", 2, " closeProfileProxy:e:" + e.getMessage());
                    }
                }
                AudioDeviceInterface.LogTraceExit();
            } finally {
                this.f45715f.unlock();
            }
        }

        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13089d
        /* renamed from: b */
        public boolean mo27348b() {
            this.f45715f.lock();
            try {
                boolean z = false;
                if (this.f45713d != null) {
                    List<BluetoothDevice> connectedDevices = this.f45713d.getConnectedDevices();
                    if (connectedDevices == null) {
                        return false;
                    }
                    if (connectedDevices.size() > 0) {
                        z = true;
                    }
                }
                return z;
            } finally {
                this.f45715f.unlock();
            }
        }

        /* JADX WARN: Finally extract failed */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00bd A[Catch: all -> 0x0133, TRY_ENTER, TryCatch #0 {all -> 0x0133, blocks: (B:5:0x002e, B:8:0x0038, B:10:0x003c, B:12:0x0042, B:13:0x005e, B:14:0x0067, B:16:0x006d, B:20:0x0078, B:22:0x007c, B:24:0x0082, B:26:0x00a3, B:28:0x00a9, B:29:0x00af, B:31:0x00b3, B:34:0x00bd, B:35:0x00c6, B:37:0x00cc), top: B:57:0x002e }] */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00cc A[Catch: all -> 0x0133, TRY_LEAVE, TryCatch #0 {all -> 0x0133, blocks: (B:5:0x002e, B:8:0x0038, B:10:0x003c, B:12:0x0042, B:13:0x005e, B:14:0x0067, B:16:0x006d, B:20:0x0078, B:22:0x007c, B:24:0x0082, B:26:0x00a3, B:28:0x00a9, B:29:0x00af, B:31:0x00b3, B:34:0x00bd, B:35:0x00c6, B:37:0x00cc), top: B:57:0x002e }] */
        /* JADX WARN: Removed duplicated region for block: B:63:0x00f4 A[SYNTHETIC] */
        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        @android.annotation.TargetApi(11)
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onServiceConnected(int r10, android.bluetooth.BluetoothProfile r11) {
            /*
                Method dump skipped, instructions count: 318
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.rtmp.sharp.jni.TraeAudioManager.C13086a.onServiceConnected(int, android.bluetooth.BluetoothProfile):void");
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        @TargetApi(11)
        public void onServiceDisconnected(int i) {
            AudioDeviceInterface.LogTraceEntry("_profile:" + this.f45713d + " profile:" + i);
            if (i == 1) {
                if (QLog.isColorLevel()) {
                    QLog.m27356w("TRAE", 2, "TRAEBluetoohProxy: HEADSET Disconnected");
                }
                if (mo27348b()) {
                    TraeAudioManager.this.checkDevicePlug(TraeAudioManager.DEVICE_BLUETOOTHHEADSET, false);
                }
                this.f45715f.lock();
                try {
                    if (this.f45713d != null) {
                        this.f45712c.closeProfileProxy(1, this.f45713d);
                        this.f45713d = null;
                    }
                } finally {
                    this.f45715f.unlock();
                }
            }
            AudioDeviceInterface.LogTraceExit();
        }

        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13089d
        /* renamed from: a */
        void mo27349a(IntentFilter intentFilter) {
            if (QLog.isColorLevel()) {
                QLog.m27356w("TRAE", 2, ConstantUtils.PLACEHOLDER_STR_ONE + mo27345c() + " _addAction");
            }
            intentFilter.addAction("android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED");
            intentFilter.addAction("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
            intentFilter.addAction("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED");
        }

        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13089d
        /* renamed from: a */
        void mo27352a(Context context, Intent intent) {
            if ("android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED".equals(intent.getAction())) {
                int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.CONNECTION_STATE", -1);
                int intExtra2 = intent.getIntExtra("android.bluetooth.adapter.extra.PREVIOUS_CONNECTION_STATE", -1);
                BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                if (QLog.isColorLevel()) {
                    QLog.m27356w("TRAE", 2, "BT ACTION_CONNECTION_STATE_CHANGED|   EXTRA_CONNECTION_STATE " + m27344c(intExtra));
                }
                if (QLog.isColorLevel()) {
                    QLog.m27356w("TRAE", 2, "    EXTRA_PREVIOUS_CONNECTION_STATE " + m27344c(intExtra2));
                }
                if (QLog.isColorLevel()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("    EXTRA_DEVICE ");
                    sb.append(bluetoothDevice);
                    String str = ConstantUtils.PLACEHOLDER_STR_ONE;
                    sb.append(str);
                    if (bluetoothDevice != null) {
                        str = bluetoothDevice.getName();
                    }
                    sb.append(str);
                    QLog.m27356w("TRAE", 2, sb.toString());
                }
                if (intExtra == 2) {
                    if (QLog.isColorLevel()) {
                        QLog.m27356w("TRAE", 2, "   dev:" + bluetoothDevice.getName() + " connected,start sco...");
                    }
                    this.f45711b.m27339a(TraeAudioManager.DEVICE_BLUETOOTHHEADSET, true);
                    this.f45711b.m27337b(bluetoothDevice != null ? bluetoothDevice.getName() : "unkown");
                } else if (intExtra == 0) {
                    this.f45711b.m27339a(TraeAudioManager.DEVICE_BLUETOOTHHEADSET, false);
                }
            } else if ("android.media.ACTION_SCO_AUDIO_STATE_UPDATED".equals(intent.getAction())) {
                int intExtra3 = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1);
                int intExtra4 = intent.getIntExtra("android.media.extra.SCO_AUDIO_PREVIOUS_STATE", -1);
                BluetoothDevice bluetoothDevice2 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                if (QLog.isColorLevel()) {
                    QLog.m27356w("TRAE", 2, "BT ACTION_SCO_AUDIO_STATE_UPDATED|   EXTRA_CONNECTION_STATE  dev:" + bluetoothDevice2);
                }
                if (QLog.isColorLevel()) {
                    QLog.m27356w("TRAE", 2, "   EXTRA_SCO_AUDIO_STATE " + m27347b(intExtra3));
                }
                if (QLog.isColorLevel()) {
                    QLog.m27356w("TRAE", 2, "   EXTRA_SCO_AUDIO_PREVIOUS_STATE " + m27347b(intExtra4));
                }
            } else if ("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED".equals(intent.getAction())) {
                BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                int profileConnectionState = defaultAdapter.getProfileConnectionState(2);
                if (profileConnectionState == 0) {
                    QLog.m27356w("TRAE", 2, "BluetoothA2dp STATE_DISCONNECTED");
                    TraeAudioManager.this.IsBluetoothA2dpExisted = false;
                } else if (profileConnectionState != 2) {
                    QLog.m27356w("TRAE", 2, "BluetoothA2dp" + defaultAdapter.getProfileConnectionState(2));
                } else {
                    QLog.m27356w("TRAE", 2, "BluetoothA2dp STATE_CONNECTED");
                    TraeAudioManager.this.IsBluetoothA2dpExisted = true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.rtmp.sharp.jni.TraeAudioManager$c */
    /* loaded from: classes5.dex */
    public class C13088c extends AbstractC13089d {

        /* renamed from: a */
        Class<?> f45717a = null;

        /* renamed from: b */
        Class<?> f45718b = null;

        /* renamed from: c */
        Object f45719c = null;

        /* renamed from: d */
        Method f45720d = null;

        /* renamed from: e */
        Context f45721e = null;

        /* renamed from: f */
        C13090e f45722f = null;

        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13089d
        /* renamed from: c */
        public String mo27345c() {
            return "BluetoohHeadsetCheckFor2x";
        }

        C13088c() {
            super();
        }

        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13089d
        /* renamed from: a */
        public boolean mo27350a(Context context, C13090e eVar) {
            AudioDeviceInterface.LogTraceEntry("");
            this.f45721e = context;
            this.f45722f = eVar;
            if (this.f45721e == null || this.f45722f == null) {
                return false;
            }
            try {
                this.f45717a = Class.forName("android.bluetooth.BluetoothHeadset");
            } catch (Exception unused) {
                if (QLog.isColorLevel()) {
                    QLog.m27361e("TRAE", 2, "BTLooperThread BluetoothHeadset class not found");
                }
            }
            if (this.f45717a == null) {
                return false;
            }
            try {
                this.f45718b = Class.forName("android.bluetooth.BluetoothHeadset$ServiceListener");
            } catch (Exception e) {
                if (QLog.isColorLevel()) {
                    QLog.m27361e("TRAE", 2, "BTLooperThread BluetoothHeadset.ServiceListener class not found:" + e);
                }
            }
            Class<?> cls = this.f45718b;
            try {
                this.f45720d = this.f45717a.getDeclaredMethod("getCurrentHeadset", new Class[0]);
            } catch (NoSuchMethodException unused2) {
                if (QLog.isColorLevel()) {
                    QLog.m27361e("TRAE", 2, "BTLooperThread BluetoothHeadset method getCurrentHeadset NoSuchMethodException");
                }
            }
            if (this.f45720d == null) {
                return false;
            }
            try {
                this.f45719c = this.f45717a.getConstructor(Context.class, this.f45718b).newInstance(context, null);
            } catch (IllegalAccessException unused3) {
                if (QLog.isColorLevel()) {
                    QLog.m27361e("TRAE", 2, "BTLooperThread BluetoothHeadset getConstructor IllegalAccessException");
                }
            } catch (IllegalArgumentException unused4) {
                if (QLog.isColorLevel()) {
                    QLog.m27361e("TRAE", 2, "BTLooperThread BluetoothHeadset getConstructor IllegalArgumentException");
                }
            } catch (InstantiationException unused5) {
                if (QLog.isColorLevel()) {
                    QLog.m27361e("TRAE", 2, "BTLooperThread BluetoothHeadset getConstructor InstantiationException");
                }
            } catch (NoSuchMethodException unused6) {
                if (QLog.isColorLevel()) {
                    QLog.m27361e("TRAE", 2, "BTLooperThread BluetoothHeadset getConstructor NoSuchMethodException");
                }
            } catch (InvocationTargetException unused7) {
                if (QLog.isColorLevel()) {
                    QLog.m27361e("TRAE", 2, "BTLooperThread BluetoothHeadset getConstructor InvocationTargetException");
                }
            }
            if (this.f45719c == null) {
                return false;
            }
            this.f45722f.m27339a(TraeAudioManager.DEVICE_BLUETOOTHHEADSET, mo27348b());
            if (mo27348b()) {
                this.f45722f.m27339a(TraeAudioManager.DEVICE_BLUETOOTHHEADSET, true);
                TraeAudioManager.this.checkDevicePlug(TraeAudioManager.DEVICE_BLUETOOTHHEADSET, true);
            } else {
                this.f45722f.m27339a(TraeAudioManager.DEVICE_BLUETOOTHHEADSET, false);
            }
            AudioDeviceInterface.LogTraceExit();
            return true;
        }

        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13089d
        /* renamed from: a */
        public void mo27354a() {
            Method method;
            AudioDeviceInterface.LogTraceEntry("");
            if (this.f45719c != null) {
                try {
                    method = this.f45717a.getDeclaredMethod("close", new Class[0]);
                } catch (NoSuchMethodException unused) {
                    if (QLog.isColorLevel()) {
                        QLog.m27361e("TRAE", 2, "BTLooperThread _uninitHeadsetfor2x method close NoSuchMethodException");
                    }
                    method = null;
                }
                if (method != null) {
                    try {
                        method.invoke(this.f45719c, new Object[0]);
                    } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused2) {
                    }
                    this.f45717a = null;
                    this.f45718b = null;
                    this.f45719c = null;
                    this.f45720d = null;
                    AudioDeviceInterface.LogTraceExit();
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x005e A[ORIG_RETURN, RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13089d
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean mo27348b() {
            /*
                r6 = this;
                java.lang.String r0 = "TRAE"
                java.lang.reflect.Method r1 = r6.f45720d
                r2 = 0
                if (r1 == 0) goto L5f
                if (r1 != 0) goto La
                goto L5f
            La:
                r3 = 2
                java.lang.Object r4 = r6.f45719c     // Catch: java.lang.reflect.InvocationTargetException -> L14 java.lang.IllegalAccessException -> L21 java.lang.IllegalArgumentException -> L2e
                java.lang.Object[] r5 = new java.lang.Object[r2]     // Catch: java.lang.reflect.InvocationTargetException -> L14 java.lang.IllegalAccessException -> L21 java.lang.IllegalArgumentException -> L2e
                java.lang.Object r1 = r1.invoke(r4, r5)     // Catch: java.lang.reflect.InvocationTargetException -> L14 java.lang.IllegalAccessException -> L21 java.lang.IllegalArgumentException -> L2e
                goto L3b
            L14:
                boolean r1 = com.tencent.rtmp.sharp.jni.QLog.isColorLevel()
                if (r1 == 0) goto L3a
                java.lang.String r1 = "BTLooperThread BluetoothHeadset method getCurrentHeadset InvocationTargetException"
                com.tencent.rtmp.sharp.jni.QLog.m27356w(r0, r3, r1)
                goto L3a
            L21:
                boolean r1 = com.tencent.rtmp.sharp.jni.QLog.isColorLevel()
                if (r1 == 0) goto L3a
                java.lang.String r1 = "BTLooperThread BluetoothHeadset method getCurrentHeadset IllegalAccessException"
                com.tencent.rtmp.sharp.jni.QLog.m27356w(r0, r3, r1)
                goto L3a
            L2e:
                boolean r1 = com.tencent.rtmp.sharp.jni.QLog.isColorLevel()
                if (r1 == 0) goto L3a
                java.lang.String r1 = "BTLooperThread BluetoothHeadset method getCurrentHeadset IllegalArgumentException"
                com.tencent.rtmp.sharp.jni.QLog.m27356w(r0, r3, r1)
            L3a:
                r1 = 0
            L3b:
                boolean r4 = com.tencent.rtmp.sharp.jni.QLog.isColorLevel()
                if (r4 == 0) goto L5c
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                java.lang.String r5 = "BTLooperThread BluetoothHeadset method getCurrentHeadset res:"
                r4.append(r5)
                if (r1 == 0) goto L50
                java.lang.String r5 = " Y"
                goto L52
            L50:
                java.lang.String r5 = "N"
            L52:
                r4.append(r5)
                java.lang.String r4 = r4.toString()
                com.tencent.rtmp.sharp.jni.QLog.m27356w(r0, r3, r4)
            L5c:
                if (r1 == 0) goto L5f
                r2 = 1
            L5f:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.rtmp.sharp.jni.TraeAudioManager.C13088c.mo27348b():boolean");
        }

        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13089d
        /* renamed from: a */
        void mo27349a(IntentFilter intentFilter) {
            if (QLog.isColorLevel()) {
                QLog.m27356w("TRAE", 2, ConstantUtils.PLACEHOLDER_STR_ONE + mo27345c() + " _addAction");
            }
            intentFilter.addAction("android.bluetooth.headset.action.AUDIO_STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.headset.action.STATE_CHANGED");
        }

        @Override // com.tencent.rtmp.sharp.jni.TraeAudioManager.AbstractC13089d
        /* renamed from: a */
        void mo27352a(Context context, Intent intent) {
            if ("android.bluetooth.headset.action.AUDIO_STATE_CHANGED".equals(intent.getAction())) {
                int intExtra = intent.getIntExtra("android.bluetooth.headset.extra.STATE", -2);
                int intExtra2 = intent.getIntExtra("android.bluetooth.headset.extra.PREVIOUS_STATE", -2);
                int intExtra3 = intent.getIntExtra("android.bluetooth.headset.extra.AUDIO_STATE", -2);
                if (QLog.isColorLevel()) {
                    QLog.m27356w("TRAE", 2, "++ AUDIO_STATE_CHANGED|  STATE " + intExtra);
                }
                if (QLog.isColorLevel()) {
                    QLog.m27356w("TRAE", 2, "       PREVIOUS_STATE " + intExtra2);
                }
                if (QLog.isColorLevel()) {
                    QLog.m27356w("TRAE", 2, "       AUDIO_STATE " + intExtra3);
                }
                if (intExtra3 == 2) {
                    this.f45722f.m27339a(TraeAudioManager.DEVICE_BLUETOOTHHEADSET, true);
                } else if (intExtra3 == 0) {
                    this.f45722f.m27339a(TraeAudioManager.DEVICE_BLUETOOTHHEADSET, false);
                }
            } else if ("android.bluetooth.headset.action.STATE_CHANGED".equals(intent.getAction())) {
                int intExtra4 = intent.getIntExtra("android.bluetooth.headset.extra.STATE", -2);
                int intExtra5 = intent.getIntExtra("android.bluetooth.headset.extra.PREVIOUS_STATE", -2);
                int intExtra6 = intent.getIntExtra("android.bluetooth.headset.extra.AUDIO_STATE", -2);
                if (QLog.isColorLevel()) {
                    QLog.m27356w("TRAE", 2, "++ STATE_CHANGED|  STATE " + intExtra4);
                }
                if (QLog.isColorLevel()) {
                    QLog.m27356w("TRAE", 2, "       PREVIOUS_STATE " + intExtra5);
                }
                if (QLog.isColorLevel()) {
                    QLog.m27356w("TRAE", 2, "       AUDIO_STATE " + intExtra6);
                }
                if (intExtra6 == 2) {
                    this.f45722f.m27339a(TraeAudioManager.DEVICE_BLUETOOTHHEADSET, true);
                } else if (intExtra6 == 0) {
                    this.f45722f.m27339a(TraeAudioManager.DEVICE_BLUETOOTHHEADSET, false);
                }
            }
        }
    }

    static String getForceConfigName(int i) {
        if (i < 0) {
            return "unknow";
        }
        String[] strArr = forceName;
        return i < strArr.length ? strArr[i] : "unknow";
    }

    public static Object invokeMethod(Object obj, String str, Object[] objArr, Class[] clsArr) {
        try {
            return obj.getClass().getMethod(str, clsArr).invoke(obj, objArr);
        } catch (Exception e) {
            if (QLog.isColorLevel()) {
                QLog.m27356w("TRAE", 2, "invokeMethod Exception:" + e.getMessage());
            }
            return null;
        }
    }

    public static Object invokeStaticMethod(String str, String str2, Object[] objArr, Class[] clsArr) {
        try {
            return Class.forName(str).getMethod(str2, clsArr).invoke(null, objArr);
        } catch (ClassNotFoundException unused) {
            if (!QLog.isColorLevel()) {
                return null;
            }
            QLog.m27356w("TRAE", 2, "ClassNotFound:" + str);
            return null;
        } catch (IllegalAccessException unused2) {
            if (!QLog.isColorLevel()) {
                return null;
            }
            QLog.m27356w("TRAE", 2, "IllegalAccess:" + str2);
            return null;
        } catch (IllegalArgumentException unused3) {
            if (!QLog.isColorLevel()) {
                return null;
            }
            QLog.m27356w("TRAE", 2, "IllegalArgument:" + str2);
            return null;
        } catch (NoSuchMethodException unused4) {
            if (!QLog.isColorLevel()) {
                return null;
            }
            QLog.m27356w("TRAE", 2, "NoSuchMethod:" + str2);
            return null;
        } catch (InvocationTargetException unused5) {
            if (!QLog.isColorLevel()) {
                return null;
            }
            QLog.m27356w("TRAE", 2, "InvocationTarget:" + str2);
            return null;
        } catch (Exception e) {
            if (!QLog.isColorLevel()) {
                return null;
            }
            QLog.m27356w("TRAE", 2, "invokeStaticMethod Exception:" + e.getMessage());
            return null;
        }
    }

    static void setParameters(String str) {
        Object[] objArr = {str};
        Class[] clsArr = new Class[objArr.length];
        clsArr[0] = String.class;
        if (QLog.isColorLevel()) {
            QLog.m27356w("TRAE", 2, "setParameters  :" + str);
        }
        invokeStaticMethod("android.media.AudioSystem", "setParameters", objArr, clsArr);
    }

    static void setPhoneState(int i) {
        Object[] objArr = {Integer.valueOf(i)};
        Class[] clsArr = new Class[objArr.length];
        clsArr[0] = Integer.TYPE;
        invokeStaticMethod("android.media.AudioSystem", "setPhoneState", objArr, clsArr);
    }

    static void setForceUse(int i, int i2) {
        Object[] objArr = {Integer.valueOf(i), Integer.valueOf(i2)};
        Class[] clsArr = new Class[objArr.length];
        clsArr[0] = Integer.TYPE;
        clsArr[1] = Integer.TYPE;
        Object invokeStaticMethod = invokeStaticMethod("android.media.AudioSystem", "setForceUse", objArr, clsArr);
        if (QLog.isColorLevel()) {
            QLog.m27356w("TRAE", 2, "setForceUse  usage:" + i + " config:" + i2 + " ->" + getForceConfigName(i2) + " res:" + invokeStaticMethod);
        }
    }

    static int getForceUse(int i) {
        Integer num = 0;
        Object[] objArr = {Integer.valueOf(i)};
        Class[] clsArr = new Class[objArr.length];
        clsArr[0] = Integer.TYPE;
        Object invokeStaticMethod = invokeStaticMethod("android.media.AudioSystem", "getForceUse", objArr, clsArr);
        if (invokeStaticMethod != null) {
            num = (Integer) invokeStaticMethod;
        }
        if (QLog.isColorLevel()) {
            QLog.m27356w("TRAE", 2, "getForceUse  usage:" + i + " config:" + num + " ->" + getForceConfigName(num.intValue()));
        }
        return num.intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void forceVolumeControlStream(AudioManager audioManager, int i) {
        Object[] objArr = {Integer.valueOf(i)};
        Class[] clsArr = new Class[objArr.length];
        clsArr[0] = Integer.TYPE;
        Object invokeMethod = invokeMethod(audioManager, "forceVolumeControlStream", objArr, clsArr);
        if (QLog.isColorLevel()) {
            QLog.m27356w("TRAE", 2, "forceVolumeControlStream  streamType:" + i + " res:" + invokeMethod);
        }
    }
}
