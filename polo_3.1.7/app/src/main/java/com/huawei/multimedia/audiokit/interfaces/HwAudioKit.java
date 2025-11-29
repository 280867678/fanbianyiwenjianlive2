package com.huawei.multimedia.audiokit.interfaces;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import e.m.a.a.a;
import e.m.a.b.a.c;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class HwAudioKit {

    /* renamed from: a  reason: collision with root package name */
    public Context f2752a;

    /* renamed from: b  reason: collision with root package name */
    public e.m.a.a.a f2753b = null;

    /* renamed from: c  reason: collision with root package name */
    public boolean f2754c = false;

    /* renamed from: e  reason: collision with root package name */
    public IBinder f2756e = null;

    /* renamed from: f  reason: collision with root package name */
    public ServiceConnection f2757f = new a();

    /* renamed from: g  reason: collision with root package name */
    public IBinder.DeathRecipient f2758g = new b();

    /* renamed from: d  reason: collision with root package name */
    public e.m.a.b.a.b f2755d = e.m.a.b.a.b.b();

    /* loaded from: classes.dex */
    public enum FeatureType {
        HWAUDIO_FEATURE_KARAOKE(1);
        
        public int mFeatureType;

        FeatureType(int i2) {
            this.mFeatureType = i2;
        }

        public int getFeatureType() {
            return this.mFeatureType;
        }
    }

    /* loaded from: classes.dex */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            HwAudioKit.this.f2753b = a.AbstractBinderC0111a.a(iBinder);
            e.m.a.b.b.a.b("HwAudioKit.HwAudioKit", "onServiceConnected");
            if (HwAudioKit.this.f2753b != null) {
                HwAudioKit.this.f2754c = true;
                e.m.a.b.b.a.b("HwAudioKit.HwAudioKit", "onServiceConnected, mIHwAudioEngine is not null");
                HwAudioKit.this.f2755d.a(0);
                HwAudioKit hwAudioKit = HwAudioKit.this;
                hwAudioKit.a(hwAudioKit.f2752a.getPackageName(), "1.0.1");
                HwAudioKit.this.a(iBinder);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            e.m.a.b.b.a.b("HwAudioKit.HwAudioKit", "onServiceDisconnected");
            HwAudioKit.this.f2753b = null;
            HwAudioKit.this.f2754c = false;
            HwAudioKit.this.f2755d.a(4);
        }
    }

    /* loaded from: classes.dex */
    public class b implements IBinder.DeathRecipient {
        public b() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            HwAudioKit.this.f2756e.unlinkToDeath(HwAudioKit.this.f2758g, 0);
            HwAudioKit.this.f2755d.a(6);
            e.m.a.b.b.a.a("HwAudioKit.HwAudioKit", "service binder died");
            HwAudioKit.this.f2756e = null;
        }
    }

    static {
        new ArrayList(0);
    }

    public HwAudioKit(Context context, c cVar) {
        this.f2752a = null;
        this.f2755d.a(cVar);
        this.f2752a = context;
    }

    public void b() {
        e.m.a.b.b.a.b("HwAudioKit.HwAudioKit", "initialize");
        Context context = this.f2752a;
        if (context == null) {
            e.m.a.b.b.a.b("HwAudioKit.HwAudioKit", "mContext is null");
            this.f2755d.a(7);
        } else if (!this.f2755d.a(context)) {
            e.m.a.b.b.a.b("HwAudioKit.HwAudioKit", "not install AudioKitEngine");
            this.f2755d.a(2);
        } else {
            a(this.f2752a);
        }
    }

    public final void a(IBinder iBinder) {
        this.f2756e = iBinder;
        try {
            if (this.f2756e != null) {
                this.f2756e.linkToDeath(this.f2758g, 0);
            }
        } catch (RemoteException unused) {
            this.f2755d.a(5);
            e.m.a.b.b.a.a("HwAudioKit.HwAudioKit", "serviceLinkToDeath, RemoteException");
        }
    }

    public final void a(Context context) {
        e.m.a.b.b.a.b("HwAudioKit.HwAudioKit", "bindService, mIsServiceConnected = {}", Boolean.valueOf(this.f2754c));
        e.m.a.b.a.b bVar = this.f2755d;
        if (bVar != null && !this.f2754c) {
            bVar.a(context, this.f2757f, "com.huawei.multimedia.audioengine.HwAudioEngineService");
        }
    }

    public void a() {
        e.m.a.b.b.a.b("HwAudioKit.HwAudioKit", "destroy, mIsServiceConnected = {}", Boolean.valueOf(this.f2754c));
        if (this.f2754c) {
            this.f2754c = false;
            this.f2755d.a(this.f2752a, this.f2757f);
        }
    }

    public <T extends e.m.a.b.a.a> T a(FeatureType featureType) {
        return (T) this.f2755d.a(featureType.getFeatureType(), this.f2752a);
    }

    public final void a(String str, String str2) {
        e.m.a.b.b.a.b("HwAudioKit.HwAudioKit", "serviceInit");
        try {
            if (this.f2753b != null && this.f2754c) {
                this.f2753b.a(str, str2);
            }
        } catch (RemoteException e2) {
            e.m.a.b.b.a.a("HwAudioKit.HwAudioKit", "isFeatureSupported,RemoteException ex : {}", e2.getMessage());
        }
    }
}
