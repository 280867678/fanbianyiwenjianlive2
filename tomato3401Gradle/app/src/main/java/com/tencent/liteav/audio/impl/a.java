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
import com.tencent.liteav.audio.TXEAudioDef;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.b;
import java.util.ArrayList;
import java.util.List;

/* compiled from: TXCAudioRouteMgr.java */
/* loaded from: classes3.dex */
public class a implements e {

    /* renamed from: a  reason: collision with root package name */
    private final String f724a;

    /* renamed from: b  reason: collision with root package name */
    private Context f725b;
    private BroadcastReceiver c;
    private BluetoothProfile.ServiceListener d;
    private BluetoothHeadset e;
    private List<d> f;
    private Handler g;
    private boolean h;
    private int i;
    private boolean j;
    private AudioManager k;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TXCAudioRouteMgr.java */
    /* renamed from: com.tencent.liteav.audio.impl.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0070a {

        /* renamed from: a  reason: collision with root package name */
        private static final a f730a = new a();
    }

    public static void a(String str) {
        TXCTraeJNI.nativeSetTraeConfig(str);
    }

    static {
        b.e();
    }

    public static a a() {
        return C0070a.f730a;
    }

    private a() {
        this.f724a = "AudioCenter:" + a.class.getSimpleName();
        this.i = TXEAudioDef.TXE_AUDIO_MODE_SPEAKER;
        this.j = false;
        this.f = new ArrayList();
    }

    public void a(Context context) {
        if (this.c == null) {
            TXCLog.i(this.f724a, "init");
            this.f725b = context.getApplicationContext();
            this.k = (AudioManager) context.getSystemService("audio");
            this.g = new Handler(Looper.getMainLooper());
            c.a().a(this.f725b);
            c.a().a(this);
            this.c = new BroadcastReceiver() { // from class: com.tencent.liteav.audio.impl.a.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context2, Intent intent) {
                    String action = intent.getAction();
                    String str = a.this.f724a;
                    TXCLog.i(str, "onReceive, action = " + action);
                    if (action.equals("android.intent.action.HEADSET_PLUG")) {
                        a.this.b(intent);
                    } else if (action.equals("android.media.ACTION_SCO_AUDIO_STATE_UPDATED")) {
                        a.this.a(intent);
                    } else {
                        BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                        if (bluetoothDevice != null && a.this.e != null) {
                            try {
                                Thread.sleep(500L);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                            a.this.a(bluetoothDevice);
                        }
                    }
                }
            };
            this.d = new BluetoothProfile.ServiceListener() { // from class: com.tencent.liteav.audio.impl.a.2
                @Override // android.bluetooth.BluetoothProfile.ServiceListener
                public void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
                    TXCLog.i(a.this.f724a, "onServiceConnected");
                    if (i == 1) {
                        a.this.e = (BluetoothHeadset) bluetoothProfile;
                        a.this.b();
                    }
                }

                @Override // android.bluetooth.BluetoothProfile.ServiceListener
                public void onServiceDisconnected(int i) {
                    TXCLog.i(a.this.f724a, "onServiceDisconnected");
                    if (i == 1) {
                        a.this.e = null;
                        a aVar = a.this;
                        aVar.a(aVar.i);
                    }
                }
            };
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.HEADSET_PLUG");
            intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
            intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
            intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
            intentFilter.addAction("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
            this.f725b.registerReceiver(this.c, intentFilter);
            try {
                BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                if (defaultAdapter != null) {
                    defaultAdapter.getProfileProxy(this.f725b, this.d, 1);
                }
            } catch (Exception e) {
                String str = this.f724a;
                TXCLog.e(str, "BluetoothAdapter getProfileProxy: " + e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        List<BluetoothDevice> list = null;
        try {
            list = this.e.getConnectedDevices();
        } catch (Exception e) {
            String str = this.f724a;
            TXCLog.e(str, "getConnectedDevices exception = " + e);
            this.e = null;
        }
        if (list != null && list.size() > 0) {
            a(list.get(0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Intent intent) {
        int intExtra = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1);
        String str = this.f724a;
        Log.d(str, "Audio SCO state: " + intExtra + ", thread id = " + Thread.currentThread().getId());
        if (intExtra == 1) {
            TXCLog.i(this.f724a, "SCO connected, yeah!");
            this.j = true;
            this.k.setBluetoothScoOn(true);
            a(this.i);
        } else if (intExtra == 2) {
            TXCLog.i(this.f724a, "SCO connecting");
        } else if (intExtra == 0) {
            TXCLog.i(this.f724a, "SCO disconnect");
            if (this.e != null && this.j) {
                TXCLog.i(this.f724a, "mLastBTScoConnected true, retry once");
                this.j = false;
                this.g.postDelayed(new Runnable() { // from class: com.tencent.liteav.audio.impl.a.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            a.this.k.startBluetoothSco();
                        } catch (NullPointerException e) {
                            String str2 = a.this.f724a;
                            TXCLog.i(str2, "startBluetoothSco exception = " + e);
                            e.printStackTrace();
                        }
                    }
                }, 1000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Intent intent) {
        if (intent.hasExtra("state")) {
            int intExtra = intent.getIntExtra("state", 0);
            if (intExtra == 0) {
                this.h = false;
                a(false);
                a(this.i);
                TXCLog.d(this.f724a, "pull out wired headset");
            } else if (1 == intExtra) {
                this.h = true;
                a(true);
                a(this.i);
                TXCLog.d(this.f724a, "insert wired headset");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BluetoothDevice bluetoothDevice) {
        BluetoothHeadset bluetoothHeadset;
        int i;
        if (bluetoothDevice != null && (bluetoothHeadset = this.e) != null) {
            try {
                i = bluetoothHeadset.getConnectionState(bluetoothDevice);
            } catch (Exception e) {
                String str = this.f724a;
                TXCLog.e(str, "getConnectionState exception: " + e);
                i = 0;
            }
            String str2 = this.f724a;
            TXCLog.d(str2, "BluetoothHeadset state：" + i);
            if (i == 0) {
                a(false);
                TXCLog.d(this.f724a, "BluetoothHeadset disconnect");
                this.k.setBluetoothScoOn(false);
                this.k.stopBluetoothSco();
                a(this.i);
            } else if (i == 2) {
                a(true);
                TXCLog.d(this.f724a, "BluetoothHeadset connect");
                if (!this.k.isBluetoothScoAvailableOffCall()) {
                    TXCLog.e(this.f724a, "not support BTHeadset sco");
                    return;
                }
                try {
                    this.k.startBluetoothSco();
                } catch (NullPointerException e2) {
                    String str3 = this.f724a;
                    TXCLog.i(str3, "startBluetoothSco exception = " + e2);
                    e2.printStackTrace();
                }
            }
        }
    }

    public synchronized void a(int i) {
        this.i = i;
        if (this.h) {
            this.k.setMode(0);
            this.k.setSpeakerphoneOn(false);
            TXCLog.d(this.f724a, "setAudioMode, is wiredHeadsetOn, set MODE_NORMAL and speakerphoneOn false");
        } else if (this.e != null && this.k.isBluetoothScoOn()) {
            this.k.setMode(3);
            this.k.setSpeakerphoneOn(false);
            TXCLog.d(this.f724a, "setAudioMode, is bluetoothHeadset connect and isBluetoothScoOn true, set mode MODE_IN_COMMUNICATION and speakerphoneOn false");
        } else if (this.k != null) {
            if (i == TXEAudioDef.TXE_AUDIO_MODE_RECEIVER) {
                this.k.setMode(3);
                this.k.setSpeakerphoneOn(false);
                TXCLog.i(this.f724a, "AudioCenter setAudioMode to receiver, MODE_IN_COMMUNICATION, speakerphoneOn false");
            } else {
                this.k.setMode(0);
                this.k.setSpeakerphoneOn(true);
                TXCLog.i(this.f724a, "AudioCenter setAudioMode to speaker, MODE_NORMAL, speakerphoneOn true");
            }
        }
    }

    public synchronized void a(d dVar) {
        if (dVar != null) {
            this.f.add(dVar);
            if (this.h) {
                dVar.OnHeadsetState(true);
            } else if (this.e == null || this.k == null || !this.k.isBluetoothScoOn()) {
                dVar.OnHeadsetState(false);
            } else {
                dVar.OnHeadsetState(true);
            }
        }
    }

    public synchronized void b(d dVar) {
        if (dVar != null) {
            this.f.remove(dVar);
        }
    }

    private synchronized void a(boolean z) {
        for (d dVar : this.f) {
            dVar.OnHeadsetState(z);
        }
    }

    @Override // com.tencent.liteav.audio.impl.e
    public void b(int i) {
        String str = this.f724a;
        TXCLog.i(str, "onCallStateChanged, state = " + i);
        if (!this.k.isBluetoothScoAvailableOffCall()) {
            TXCLog.e(this.f724a, "not support BTHeadset sco");
        } else if (i == 0 && this.e != null) {
            TXCLog.i(this.f724a, "to restartBluetoothSco");
            this.g.postDelayed(new Runnable() { // from class: com.tencent.liteav.audio.impl.a.4
                @Override // java.lang.Runnable
                public void run() {
                    a.this.b();
                }
            }, 1000L);
        }
    }
}
