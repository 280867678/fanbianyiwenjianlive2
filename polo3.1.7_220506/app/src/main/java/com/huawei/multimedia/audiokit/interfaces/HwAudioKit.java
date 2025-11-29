package com.huawei.multimedia.audiokit.interfaces;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.ArrayList;
import p067e.p254m.p255a.p256a.IHwAudioEngine;
import p067e.p254m.p255a.p257b.p258a.AudioFeaturesKit;
import p067e.p254m.p255a.p257b.p258a.FeatureKitManager;
import p067e.p254m.p255a.p257b.p258a.IAudioKitCallback;
import p067e.p254m.p255a.p257b.p259b.C4711a;

/* loaded from: classes.dex */
public class HwAudioKit {

    /* renamed from: a */
    public Context f3873a;

    /* renamed from: b */
    public IHwAudioEngine f3874b = null;

    /* renamed from: c */
    public boolean f3875c = false;

    /* renamed from: e */
    public IBinder f3877e = null;

    /* renamed from: f */
    public ServiceConnection f3878f = new ServiceConnectionC1626a();

    /* renamed from: g */
    public IBinder.DeathRecipient f3879g = new C1627b();

    /* renamed from: d */
    public FeatureKitManager f3876d = FeatureKitManager.m4965b();

    /* loaded from: classes.dex */
    public enum FeatureType {
        HWAUDIO_FEATURE_KARAOKE(1);
        
        public int mFeatureType;

        FeatureType(int i) {
            this.mFeatureType = i;
        }

        public int getFeatureType() {
            return this.mFeatureType;
        }
    }

    /* renamed from: com.huawei.multimedia.audiokit.interfaces.HwAudioKit$a */
    /* loaded from: classes.dex */
    public class ServiceConnectionC1626a implements ServiceConnection {
        public ServiceConnectionC1626a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            HwAudioKit.this.f3874b = IHwAudioEngine.AbstractBinderC4707a.m4980a(iBinder);
            C4711a.m4961b("HwAudioKit.HwAudioKit", "onServiceConnected");
            if (HwAudioKit.this.f3874b != null) {
                HwAudioKit.this.f3875c = true;
                C4711a.m4961b("HwAudioKit.HwAudioKit", "onServiceConnected, mIHwAudioEngine is not null");
                HwAudioKit.this.f3876d.m4971a(0);
                HwAudioKit hwAudioKit = HwAudioKit.this;
                hwAudioKit.m18764a(hwAudioKit.f3873a.getPackageName(), "1.0.1");
                HwAudioKit.this.m18771a(iBinder);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C4711a.m4961b("HwAudioKit.HwAudioKit", "onServiceDisconnected");
            HwAudioKit.this.f3874b = null;
            HwAudioKit.this.f3875c = false;
            HwAudioKit.this.f3876d.m4971a(4);
        }
    }

    /* renamed from: com.huawei.multimedia.audiokit.interfaces.HwAudioKit$b */
    /* loaded from: classes.dex */
    public class C1627b implements IBinder.DeathRecipient {
        public C1627b() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            HwAudioKit.this.f3877e.unlinkToDeath(HwAudioKit.this.f3879g, 0);
            HwAudioKit.this.f3876d.m4971a(6);
            C4711a.m4964a("HwAudioKit.HwAudioKit", "service binder died");
            HwAudioKit.this.f3877e = null;
        }
    }

    static {
        new ArrayList(0);
    }

    public HwAudioKit(Context context, IAudioKitCallback cVar) {
        this.f3873a = null;
        this.f3876d.m4966a(cVar);
        this.f3873a = context;
    }

    /* renamed from: b */
    public void m18763b() {
        C4711a.m4961b("HwAudioKit.HwAudioKit", "initialize");
        Context context = this.f3873a;
        if (context == null) {
            C4711a.m4961b("HwAudioKit.HwAudioKit", "mContext is null");
            this.f3876d.m4971a(7);
        } else if (!this.f3876d.m4969a(context)) {
            C4711a.m4961b("HwAudioKit.HwAudioKit", "not install AudioKitEngine");
            this.f3876d.m4971a(2);
        } else {
            m18772a(this.f3873a);
        }
    }

    /* renamed from: a */
    public final void m18771a(IBinder iBinder) {
        this.f3877e = iBinder;
        try {
            if (this.f3877e != null) {
                this.f3877e.linkToDeath(this.f3879g, 0);
            }
        } catch (RemoteException unused) {
            this.f3876d.m4971a(5);
            C4711a.m4964a("HwAudioKit.HwAudioKit", "serviceLinkToDeath, RemoteException");
        }
    }

    /* renamed from: a */
    public final void m18772a(Context context) {
        C4711a.m4960b("HwAudioKit.HwAudioKit", "bindService, mIsServiceConnected = {}", Boolean.valueOf(this.f3875c));
        FeatureKitManager bVar = this.f3876d;
        if (bVar != null && !this.f3875c) {
            bVar.m4967a(context, this.f3878f, "com.huawei.multimedia.audioengine.HwAudioEngineService");
        }
    }

    /* renamed from: a */
    public void m18773a() {
        C4711a.m4960b("HwAudioKit.HwAudioKit", "destroy, mIsServiceConnected = {}", Boolean.valueOf(this.f3875c));
        if (this.f3875c) {
            this.f3875c = false;
            this.f3876d.m4968a(this.f3873a, this.f3878f);
        }
    }

    /* renamed from: a */
    public <T extends AudioFeaturesKit> T m18770a(FeatureType featureType) {
        return (T) this.f3876d.m4970a(featureType.getFeatureType(), this.f3873a);
    }

    /* renamed from: a */
    public final void m18764a(String str, String str2) {
        C4711a.m4961b("HwAudioKit.HwAudioKit", "serviceInit");
        try {
            if (this.f3874b != null && this.f3875c) {
                this.f3874b.mo4979a(str, str2);
            }
        } catch (RemoteException e) {
            C4711a.m4963a("HwAudioKit.HwAudioKit", "isFeatureSupported,RemoteException ex : {}", e.getMessage());
        }
    }
}
