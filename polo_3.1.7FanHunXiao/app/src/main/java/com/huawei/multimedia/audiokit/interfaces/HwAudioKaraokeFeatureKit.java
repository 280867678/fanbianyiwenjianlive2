package com.huawei.multimedia.audiokit.interfaces;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import p067e.p254m.p255a.p256a.IHwAudioKaraokeFeature;
import p067e.p254m.p255a.p257b.p258a.AudioFeaturesKit;
import p067e.p254m.p255a.p257b.p258a.FeatureKitManager;
import p067e.p254m.p255a.p257b.p259b.C4711a;

/* loaded from: classes.dex */
public class HwAudioKaraokeFeatureKit extends AudioFeaturesKit {

    /* renamed from: a */
    public Context f3864a;

    /* renamed from: b */
    public FeatureKitManager f3865b;

    /* renamed from: d */
    public IHwAudioKaraokeFeature f3867d;

    /* renamed from: c */
    public boolean f3866c = false;

    /* renamed from: e */
    public IBinder f3868e = null;

    /* renamed from: f */
    public ServiceConnection f3869f = new ServiceConnectionC1624a();

    /* renamed from: g */
    public IBinder.DeathRecipient f3870g = new C1625b();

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

    /* renamed from: com.huawei.multimedia.audiokit.interfaces.HwAudioKaraokeFeatureKit$a */
    /* loaded from: classes.dex */
    public class ServiceConnectionC1624a implements ServiceConnection {
        public ServiceConnectionC1624a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C4711a.m4961b("HwAudioKit.HwAudioKaraokeFeatureKit", "onServiceConnected");
            HwAudioKaraokeFeatureKit.this.f3867d = IHwAudioKaraokeFeature.AbstractBinderC4709a.m4978a(iBinder);
            if (HwAudioKaraokeFeatureKit.this.f3867d != null) {
                HwAudioKaraokeFeatureKit.this.f3866c = true;
                HwAudioKaraokeFeatureKit.this.f3865b.m4971a(1000);
                HwAudioKaraokeFeatureKit hwAudioKaraokeFeatureKit = HwAudioKaraokeFeatureKit.this;
                hwAudioKaraokeFeatureKit.m18783a(hwAudioKaraokeFeatureKit.f3864a.getPackageName());
                HwAudioKaraokeFeatureKit.this.m18790a(iBinder);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C4711a.m4961b("HwAudioKit.HwAudioKaraokeFeatureKit", "onServiceDisconnected");
            HwAudioKaraokeFeatureKit.this.f3866c = false;
            if (HwAudioKaraokeFeatureKit.this.f3865b != null) {
                HwAudioKaraokeFeatureKit.this.f3865b.m4971a(1001);
            }
        }
    }

    /* renamed from: com.huawei.multimedia.audiokit.interfaces.HwAudioKaraokeFeatureKit$b */
    /* loaded from: classes.dex */
    public class C1625b implements IBinder.DeathRecipient {
        public C1625b() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            C4711a.m4964a("HwAudioKit.HwAudioKaraokeFeatureKit", "binderDied");
            HwAudioKaraokeFeatureKit.this.f3868e.unlinkToDeath(HwAudioKaraokeFeatureKit.this.f3870g, 0);
            HwAudioKaraokeFeatureKit.this.f3865b.m4971a(1003);
            HwAudioKaraokeFeatureKit.this.f3868e = null;
        }
    }

    public HwAudioKaraokeFeatureKit(Context context) {
        this.f3865b = null;
        this.f3865b = FeatureKitManager.m4965b();
        this.f3864a = context;
    }

    /* renamed from: c */
    public boolean m18777c() {
        C4711a.m4961b("HwAudioKit.HwAudioKaraokeFeatureKit", "isKaraokeFeatureSupport");
        try {
            if (this.f3867d != null && this.f3866c) {
                return this.f3867d.mo4973k();
            }
        } catch (RemoteException e) {
            C4711a.m4963a("HwAudioKit.HwAudioKaraokeFeatureKit", "isFeatureSupported,RemoteException ex : {}", e.getMessage());
        }
        return false;
    }

    /* renamed from: b */
    public void m18780b(Context context) {
        C4711a.m4961b("HwAudioKit.HwAudioKaraokeFeatureKit", "initialize");
        if (context == null) {
            C4711a.m4961b("HwAudioKit.HwAudioKaraokeFeatureKit", "initialize, context is null");
        } else if (!this.f3865b.m4969a(context)) {
            this.f3865b.m4971a(2);
            C4711a.m4961b("HwAudioKit.HwAudioKaraokeFeatureKit", "initialize, not install AudioEngine");
        } else {
            m18791a(context);
        }
    }

    /* renamed from: a */
    public final void m18790a(IBinder iBinder) {
        this.f3868e = iBinder;
        if (iBinder != null) {
            try {
                iBinder.linkToDeath(this.f3870g, 0);
            } catch (RemoteException unused) {
                this.f3865b.m4971a(1002);
                C4711a.m4964a("HwAudioKit.HwAudioKaraokeFeatureKit", "serviceLinkToDeath, RemoteException");
            }
        }
    }

    /* renamed from: b */
    public int m18781b() {
        C4711a.m4961b("HwAudioKit.HwAudioKaraokeFeatureKit", "getKaraokeLatency");
        try {
            if (this.f3867d == null || !this.f3866c) {
                return -1;
            }
            return this.f3867d.mo4974j();
        } catch (RemoteException e) {
            C4711a.m4963a("HwAudioKit.HwAudioKaraokeFeatureKit", "getKaraokeLatency,RemoteException ex : {}", e.getMessage());
            return -1;
        }
    }

    /* renamed from: a */
    public final void m18791a(Context context) {
        C4711a.m4961b("HwAudioKit.HwAudioKaraokeFeatureKit", "bindService");
        FeatureKitManager bVar = this.f3865b;
        if (bVar != null && !this.f3866c) {
            bVar.m4967a(context, this.f3869f, "com.huawei.multimedia.audioengine.HwAudioKaraokeFeatureService");
        }
    }

    /* renamed from: a */
    public void m18792a() {
        C4711a.m4960b("HwAudioKit.HwAudioKaraokeFeatureKit", "destroy, mIsServiceConnected = {}", Boolean.valueOf(this.f3866c));
        if (this.f3866c) {
            this.f3866c = false;
            this.f3865b.m4968a(this.f3864a, this.f3869f);
        }
    }

    /* renamed from: a */
    public int m18782a(boolean z) {
        C4711a.m4960b("HwAudioKit.HwAudioKaraokeFeatureKit", "enableKaraokeFeature, enable = {}", Boolean.valueOf(z));
        try {
            if (this.f3867d == null || !this.f3866c) {
                return -2;
            }
            return this.f3867d.mo4976a(z);
        } catch (RemoteException e) {
            C4711a.m4963a("HwAudioKit.HwAudioKaraokeFeatureKit", "enableKaraokeFeature,RemoteException ex : {}", e.getMessage());
            return -2;
        }
    }

    /* renamed from: a */
    public int m18789a(ParameName parameName, int i) {
        try {
            C4711a.m4960b("HwAudioKit.HwAudioKaraokeFeatureKit", "parame.getParameName() = {}, parameValue = {}", parameName.getParameName(), Integer.valueOf(i));
            if (this.f3867d == null || !this.f3866c) {
                return -2;
            }
            return this.f3867d.mo4977a(parameName.getParameName(), i);
        } catch (RemoteException e) {
            C4711a.m4963a("HwAudioKit.HwAudioKaraokeFeatureKit", "setParameter,RemoteException ex : {}", e.getMessage());
            return -2;
        }
    }

    /* renamed from: a */
    public final void m18783a(String str) {
        try {
            if (this.f3867d != null && this.f3866c) {
                this.f3867d.mo4975c(str);
            }
        } catch (RemoteException e) {
            C4711a.m4963a("HwAudioKit.HwAudioKaraokeFeatureKit", "isFeatureSupported,RemoteException ex : {}", e.getMessage());
        }
    }
}
