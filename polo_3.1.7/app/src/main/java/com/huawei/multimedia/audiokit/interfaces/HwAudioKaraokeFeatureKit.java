package com.huawei.multimedia.audiokit.interfaces;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import e.m.a.a.b;

/* loaded from: classes.dex */
public class HwAudioKaraokeFeatureKit extends e.m.a.b.a.a {

    /* renamed from: a  reason: collision with root package name */
    public Context f2743a;

    /* renamed from: b  reason: collision with root package name */
    public e.m.a.b.a.b f2744b;

    /* renamed from: d  reason: collision with root package name */
    public e.m.a.a.b f2746d;

    /* renamed from: c  reason: collision with root package name */
    public boolean f2745c = false;

    /* renamed from: e  reason: collision with root package name */
    public IBinder f2747e = null;

    /* renamed from: f  reason: collision with root package name */
    public ServiceConnection f2748f = new a();

    /* renamed from: g  reason: collision with root package name */
    public IBinder.DeathRecipient f2749g = new b();

    /* loaded from: classes.dex */
    public enum ParameName {
        CMD_SET_AUDIO_EFFECT_MODE_BASE("Karaoke_reverb_mode="),
        CMD_SET_VOCAL_VOLUME_BASE("Karaoke_volume="),
        CMD_SET_VOCAL_EQUALIZER_MODE("Karaoke_eq_mode=");
        
        public String mParameName;

        ParameName(String str) {
            this.mParameName = str;
        }

        public String getParameName() {
            return this.mParameName;
        }
    }

    /* loaded from: classes.dex */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            e.m.a.b.b.a.b("HwAudioKit.HwAudioKaraokeFeatureKit", "onServiceConnected");
            HwAudioKaraokeFeatureKit.this.f2746d = b.a.a(iBinder);
            if (HwAudioKaraokeFeatureKit.this.f2746d != null) {
                HwAudioKaraokeFeatureKit.this.f2745c = true;
                HwAudioKaraokeFeatureKit.this.f2744b.a(1000);
                HwAudioKaraokeFeatureKit hwAudioKaraokeFeatureKit = HwAudioKaraokeFeatureKit.this;
                hwAudioKaraokeFeatureKit.a(hwAudioKaraokeFeatureKit.f2743a.getPackageName());
                HwAudioKaraokeFeatureKit.this.a(iBinder);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            e.m.a.b.b.a.b("HwAudioKit.HwAudioKaraokeFeatureKit", "onServiceDisconnected");
            HwAudioKaraokeFeatureKit.this.f2745c = false;
            if (HwAudioKaraokeFeatureKit.this.f2744b != null) {
                HwAudioKaraokeFeatureKit.this.f2744b.a(1001);
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements IBinder.DeathRecipient {
        public b() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            e.m.a.b.b.a.a("HwAudioKit.HwAudioKaraokeFeatureKit", "binderDied");
            HwAudioKaraokeFeatureKit.this.f2747e.unlinkToDeath(HwAudioKaraokeFeatureKit.this.f2749g, 0);
            HwAudioKaraokeFeatureKit.this.f2744b.a(1003);
            HwAudioKaraokeFeatureKit.this.f2747e = null;
        }
    }

    public HwAudioKaraokeFeatureKit(Context context) {
        this.f2744b = null;
        this.f2744b = e.m.a.b.a.b.b();
        this.f2743a = context;
    }

    public boolean c() {
        e.m.a.b.b.a.b("HwAudioKit.HwAudioKaraokeFeatureKit", "isKaraokeFeatureSupport");
        try {
            if (this.f2746d != null && this.f2745c) {
                return this.f2746d.k();
            }
        } catch (RemoteException e2) {
            e.m.a.b.b.a.a("HwAudioKit.HwAudioKaraokeFeatureKit", "isFeatureSupported,RemoteException ex : {}", e2.getMessage());
        }
        return false;
    }

    public void b(Context context) {
        e.m.a.b.b.a.b("HwAudioKit.HwAudioKaraokeFeatureKit", "initialize");
        if (context == null) {
            e.m.a.b.b.a.b("HwAudioKit.HwAudioKaraokeFeatureKit", "initialize, context is null");
        } else if (!this.f2744b.a(context)) {
            this.f2744b.a(2);
            e.m.a.b.b.a.b("HwAudioKit.HwAudioKaraokeFeatureKit", "initialize, not install AudioEngine");
        } else {
            a(context);
        }
    }

    public final void a(IBinder iBinder) {
        this.f2747e = iBinder;
        if (iBinder != null) {
            try {
                iBinder.linkToDeath(this.f2749g, 0);
            } catch (RemoteException unused) {
                this.f2744b.a(1002);
                e.m.a.b.b.a.a("HwAudioKit.HwAudioKaraokeFeatureKit", "serviceLinkToDeath, RemoteException");
            }
        }
    }

    public int b() {
        e.m.a.b.b.a.b("HwAudioKit.HwAudioKaraokeFeatureKit", "getKaraokeLatency");
        try {
            if (this.f2746d == null || !this.f2745c) {
                return -1;
            }
            return this.f2746d.j();
        } catch (RemoteException e2) {
            e.m.a.b.b.a.a("HwAudioKit.HwAudioKaraokeFeatureKit", "getKaraokeLatency,RemoteException ex : {}", e2.getMessage());
            return -1;
        }
    }

    public final void a(Context context) {
        e.m.a.b.b.a.b("HwAudioKit.HwAudioKaraokeFeatureKit", "bindService");
        e.m.a.b.a.b bVar = this.f2744b;
        if (bVar != null && !this.f2745c) {
            bVar.a(context, this.f2748f, "com.huawei.multimedia.audioengine.HwAudioKaraokeFeatureService");
        }
    }

    public void a() {
        e.m.a.b.b.a.b("HwAudioKit.HwAudioKaraokeFeatureKit", "destroy, mIsServiceConnected = {}", Boolean.valueOf(this.f2745c));
        if (this.f2745c) {
            this.f2745c = false;
            this.f2744b.a(this.f2743a, this.f2748f);
        }
    }

    public int a(boolean z) {
        e.m.a.b.b.a.b("HwAudioKit.HwAudioKaraokeFeatureKit", "enableKaraokeFeature, enable = {}", Boolean.valueOf(z));
        try {
            if (this.f2746d == null || !this.f2745c) {
                return -2;
            }
            return this.f2746d.a(z);
        } catch (RemoteException e2) {
            e.m.a.b.b.a.a("HwAudioKit.HwAudioKaraokeFeatureKit", "enableKaraokeFeature,RemoteException ex : {}", e2.getMessage());
            return -2;
        }
    }

    public int a(ParameName parameName, int i2) {
        try {
            e.m.a.b.b.a.b("HwAudioKit.HwAudioKaraokeFeatureKit", "parame.getParameName() = {}, parameValue = {}", parameName.getParameName(), Integer.valueOf(i2));
            if (this.f2746d == null || !this.f2745c) {
                return -2;
            }
            return this.f2746d.a(parameName.getParameName(), i2);
        } catch (RemoteException e2) {
            e.m.a.b.b.a.a("HwAudioKit.HwAudioKaraokeFeatureKit", "setParameter,RemoteException ex : {}", e2.getMessage());
            return -2;
        }
    }

    public final void a(String str) {
        try {
            if (this.f2746d != null && this.f2745c) {
                this.f2746d.c(str);
            }
        } catch (RemoteException e2) {
            e.m.a.b.b.a.a("HwAudioKit.HwAudioKaraokeFeatureKit", "isFeatureSupported,RemoteException ex : {}", e2.getMessage());
        }
    }
}
