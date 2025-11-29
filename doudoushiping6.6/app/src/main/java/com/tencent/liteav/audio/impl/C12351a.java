package com.tencent.liteav.audio.impl;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.tencent.liteav.audio.TXEAudioDef;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.C12462b;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.liteav.audio.impl.a */
/* loaded from: classes5.dex */
public class C12351a implements AbstractC12363e {

    /* renamed from: a */
    private final String f42124a;

    /* renamed from: b */
    private Context f42125b;

    /* renamed from: c */
    private BroadcastReceiver f42126c;

    /* renamed from: d */
    private BluetoothProfile.ServiceListener f42127d;

    /* renamed from: e */
    private BluetoothHeadset f42128e;

    /* renamed from: f */
    private List<AbstractC12362d> f42129f;

    /* renamed from: g */
    private Handler f42130g;

    /* renamed from: h */
    private boolean f42131h;

    /* renamed from: i */
    private int f42132i;

    /* renamed from: j */
    private boolean f42133j;

    /* renamed from: k */
    private AudioManager f42134k;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.liteav.audio.impl.a$a */
    /* loaded from: classes5.dex */
    public static class C12356a {

        /* renamed from: a */
        private static final C12351a f42139a = new C12351a();
    }

    /* renamed from: a */
    public static void m30363a(String str) {
        TXCTraeJNI.nativeSetTraeConfig(str);
    }

    static {
        C12462b.m29875e();
    }

    /* renamed from: a */
    public static C12351a m30373a() {
        return C12356a.f42139a;
    }

    private C12351a() {
        this.f42124a = "AudioCenter:" + C12351a.class.getSimpleName();
        this.f42132i = TXEAudioDef.TXE_AUDIO_MODE_SPEAKER;
        this.f42133j = false;
        this.f42129f = new ArrayList();
    }

    /* renamed from: a */
    public void m30370a(Context context) {
        if (this.f42126c == null) {
            TXCLog.m29915i(this.f42124a, "init");
            this.f42125b = context.getApplicationContext();
            this.f42134k = (AudioManager) context.getSystemService("audio");
            this.f42130g = new Handler(Looper.getMainLooper());
            C12358c.m30348a().m30346a(this.f42125b);
            C12358c.m30348a().m30342a(this);
            this.f42126c = new BroadcastReceiver() { // from class: com.tencent.liteav.audio.impl.a.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context2, Intent intent) {
                    String action = intent.getAction();
                    String str = C12351a.this.f42124a;
                    TXCLog.m29915i(str, "onReceive, action = " + action);
                    if (action.equals("android.intent.action.HEADSET_PLUG")) {
                        C12351a.this.m30360b(intent);
                    } else if (action.equals("android.media.ACTION_SCO_AUDIO_STATE_UPDATED")) {
                        C12351a.this.m30369a(intent);
                    } else {
                        BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                        if (bluetoothDevice != null && C12351a.this.f42128e != null) {
                            try {
                                Thread.sleep(500L);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                            C12351a.this.m30371a(bluetoothDevice);
                        }
                    }
                }
            };
            this.f42127d = new BluetoothProfile.ServiceListener() { // from class: com.tencent.liteav.audio.impl.a.2
                @Override // android.bluetooth.BluetoothProfile.ServiceListener
                public void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
                    TXCLog.m29915i(C12351a.this.f42124a, "onServiceConnected");
                    if (i == 1) {
                        C12351a.this.f42128e = (BluetoothHeadset) bluetoothProfile;
                        C12351a.this.m30361b();
                    }
                }

                @Override // android.bluetooth.BluetoothProfile.ServiceListener
                public void onServiceDisconnected(int i) {
                    TXCLog.m29915i(C12351a.this.f42124a, "onServiceDisconnected");
                    if (i == 1) {
                        C12351a.this.f42128e = null;
                        C12351a aVar = C12351a.this;
                        aVar.m30372a(aVar.f42132i);
                    }
                }
            };
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.HEADSET_PLUG");
            intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
            intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
            intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
            intentFilter.addAction("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
            this.f42125b.registerReceiver(this.f42126c, intentFilter);
            try {
                BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                if (defaultAdapter != null) {
                    defaultAdapter.getProfileProxy(this.f42125b, this.f42127d, 1);
                }
            } catch (Exception e) {
                String str = this.f42124a;
                TXCLog.m29916e(str, "BluetoothAdapter getProfileProxy: " + e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m30361b() {
        List<BluetoothDevice> list = null;
        try {
            list = this.f42128e.getConnectedDevices();
        } catch (Exception e) {
            String str = this.f42124a;
            TXCLog.m29916e(str, "getConnectedDevices exception = " + e);
            this.f42128e = null;
        }
        if (list != null && list.size() > 0) {
            m30371a(list.get(0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m30369a(Intent intent) {
        int intExtra = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1);
        String str = this.f42124a;
        Log.d(str, "Audio SCO state: " + intExtra + ", thread id = " + Thread.currentThread().getId());
        if (intExtra == 1) {
            TXCLog.m29915i(this.f42124a, "SCO connected, yeah!");
            this.f42133j = true;
            this.f42134k.setBluetoothScoOn(true);
            m30372a(this.f42132i);
        } else if (intExtra == 2) {
            TXCLog.m29915i(this.f42124a, "SCO connecting");
        } else if (intExtra == 0) {
            TXCLog.m29915i(this.f42124a, "SCO disconnect");
            if (this.f42128e != null && this.f42133j) {
                TXCLog.m29915i(this.f42124a, "mLastBTScoConnected true, retry once");
                this.f42133j = false;
                this.f42130g.postDelayed(new Runnable() { // from class: com.tencent.liteav.audio.impl.a.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            C12351a.this.f42134k.startBluetoothSco();
                        } catch (NullPointerException e) {
                            String str2 = C12351a.this.f42124a;
                            TXCLog.m29915i(str2, "startBluetoothSco exception = " + e);
                            e.printStackTrace();
                        }
                    }
                }, 1000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m30360b(Intent intent) {
        if (intent.hasExtra(TransferTable.f7661e)) {
            int intExtra = intent.getIntExtra(TransferTable.f7661e, 0);
            if (intExtra == 0) {
                this.f42131h = false;
                m30362a(false);
                m30372a(this.f42132i);
                TXCLog.m29917d(this.f42124a, "pull out wired headset");
            } else if (1 == intExtra) {
                this.f42131h = true;
                m30362a(true);
                m30372a(this.f42132i);
                TXCLog.m29917d(this.f42124a, "insert wired headset");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m30371a(BluetoothDevice bluetoothDevice) {
        BluetoothHeadset bluetoothHeadset;
        int i;
        if (bluetoothDevice != null && (bluetoothHeadset = this.f42128e) != null) {
            try {
                i = bluetoothHeadset.getConnectionState(bluetoothDevice);
            } catch (Exception e) {
                String str = this.f42124a;
                TXCLog.m29916e(str, "getConnectionState exception: " + e);
                i = 0;
            }
            String str2 = this.f42124a;
            TXCLog.m29917d(str2, "BluetoothHeadset state：" + i);
            if (i == 0) {
                m30362a(false);
                TXCLog.m29917d(this.f42124a, "BluetoothHeadset disconnect");
                this.f42134k.setBluetoothScoOn(false);
                this.f42134k.stopBluetoothSco();
                m30372a(this.f42132i);
            } else if (i == 2) {
                m30362a(true);
                TXCLog.m29917d(this.f42124a, "BluetoothHeadset connect");
                if (!this.f42134k.isBluetoothScoAvailableOffCall()) {
                    TXCLog.m29916e(this.f42124a, "not support BTHeadset sco");
                    return;
                }
                try {
                    this.f42134k.startBluetoothSco();
                } catch (NullPointerException e2) {
                    String str3 = this.f42124a;
                    TXCLog.m29915i(str3, "startBluetoothSco exception = " + e2);
                    e2.printStackTrace();
                }
            }
        }
    }

    /* renamed from: a */
    public synchronized void m30372a(int i) {
        this.f42132i = i;
        if (this.f42131h) {
            this.f42134k.setMode(0);
            this.f42134k.setSpeakerphoneOn(false);
            TXCLog.m29917d(this.f42124a, "setAudioMode, is wiredHeadsetOn, set MODE_NORMAL and speakerphoneOn false");
        } else if (this.f42128e != null && this.f42134k.isBluetoothScoOn()) {
            this.f42134k.setMode(3);
            this.f42134k.setSpeakerphoneOn(false);
            TXCLog.m29917d(this.f42124a, "setAudioMode, is bluetoothHeadset connect and isBluetoothScoOn true, set mode MODE_IN_COMMUNICATION and speakerphoneOn false");
        } else if (this.f42134k != null) {
            if (i == TXEAudioDef.TXE_AUDIO_MODE_RECEIVER) {
                this.f42134k.setMode(3);
                this.f42134k.setSpeakerphoneOn(false);
                TXCLog.m29915i(this.f42124a, "AudioCenter setAudioMode to receiver, MODE_IN_COMMUNICATION, speakerphoneOn false");
            } else {
                this.f42134k.setMode(0);
                this.f42134k.setSpeakerphoneOn(true);
                TXCLog.m29915i(this.f42124a, "AudioCenter setAudioMode to speaker, MODE_NORMAL, speakerphoneOn true");
            }
        }
    }

    /* renamed from: a */
    public synchronized void m30364a(AbstractC12362d dVar) {
        if (dVar != null) {
            this.f42129f.add(dVar);
            if (this.f42131h) {
                dVar.OnHeadsetState(true);
            } else if (this.f42128e == null || this.f42134k == null || !this.f42134k.isBluetoothScoOn()) {
                dVar.OnHeadsetState(false);
            } else {
                dVar.OnHeadsetState(true);
            }
        }
    }

    /* renamed from: b */
    public synchronized void m30357b(AbstractC12362d dVar) {
        if (dVar != null) {
            this.f42129f.remove(dVar);
        }
    }

    /* renamed from: a */
    private synchronized void m30362a(boolean z) {
        for (AbstractC12362d dVar : this.f42129f) {
            dVar.OnHeadsetState(z);
        }
    }

    @Override // com.tencent.liteav.audio.impl.AbstractC12363e
    /* renamed from: b */
    public void mo30339b(int i) {
        String str = this.f42124a;
        TXCLog.m29915i(str, "onCallStateChanged, state = " + i);
        if (!this.f42134k.isBluetoothScoAvailableOffCall()) {
            TXCLog.m29916e(this.f42124a, "not support BTHeadset sco");
        } else if (i == 0 && this.f42128e != null) {
            TXCLog.m29915i(this.f42124a, "to restartBluetoothSco");
            this.f42130g.postDelayed(new Runnable() { // from class: com.tencent.liteav.audio.impl.a.4
                @Override // java.lang.Runnable
                public void run() {
                    C12351a.this.m30361b();
                }
            }, 1000L);
        }
    }
}
