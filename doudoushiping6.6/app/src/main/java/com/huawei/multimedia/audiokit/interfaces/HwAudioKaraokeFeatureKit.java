package com.huawei.multimedia.audiokit.interfaces;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.huawei.multimedia.audiokit.p259b.C7621b;
import com.huawei.multimedia.p257a.AbstractC7614b;

/* loaded from: classes4.dex */
public class HwAudioKaraokeFeatureKit extends C7626a {

    /* renamed from: a */
    private static final String f25420a = "HwAudioKit.HwAudioKaraokeFeatureKit";

    /* renamed from: b */
    private static final String f25421b = "com.huawei.multimedia.audioengine.HwAudioKaraokeFeatureService";

    /* renamed from: c */
    private Context f25422c;

    /* renamed from: d */
    private C7627b f25423d;

    /* renamed from: f */
    private AbstractC7614b f25425f;

    /* renamed from: e */
    private boolean f25424e = false;

    /* renamed from: g */
    private IBinder f25426g = null;

    /* renamed from: h */
    private ServiceConnection f25427h = new ServiceConnection() { // from class: com.huawei.multimedia.audiokit.interfaces.HwAudioKaraokeFeatureKit.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C7621b.m44319c(HwAudioKaraokeFeatureKit.f25420a, "onServiceConnected");
            HwAudioKaraokeFeatureKit.this.f25425f = AbstractC7614b.AbstractBinderC7615a.m44331a(iBinder);
            if (HwAudioKaraokeFeatureKit.this.f25425f != null) {
                HwAudioKaraokeFeatureKit.this.f25424e = true;
                HwAudioKaraokeFeatureKit.this.f25423d.m44277a(1000);
                HwAudioKaraokeFeatureKit hwAudioKaraokeFeatureKit = HwAudioKaraokeFeatureKit.this;
                hwAudioKaraokeFeatureKit.m44306a(hwAudioKaraokeFeatureKit.f25422c.getPackageName());
                HwAudioKaraokeFeatureKit.this.m44313a(iBinder);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C7621b.m44319c(HwAudioKaraokeFeatureKit.f25420a, "onServiceDisconnected");
            HwAudioKaraokeFeatureKit.this.f25424e = false;
            if (HwAudioKaraokeFeatureKit.this.f25423d != null) {
                HwAudioKaraokeFeatureKit.this.f25423d.m44277a(1001);
            }
        }
    };

    /* renamed from: i */
    private IBinder.DeathRecipient f25428i = new IBinder.DeathRecipient() { // from class: com.huawei.multimedia.audiokit.interfaces.HwAudioKaraokeFeatureKit.2
        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            C7621b.m44324a(HwAudioKaraokeFeatureKit.f25420a, "binderDied");
            HwAudioKaraokeFeatureKit.this.f25426g.unlinkToDeath(HwAudioKaraokeFeatureKit.this.f25428i, 0);
            HwAudioKaraokeFeatureKit.this.f25423d.m44277a(1003);
            HwAudioKaraokeFeatureKit.this.f25426g = null;
        }
    };

    /* loaded from: classes4.dex */
    public enum ParameName {
        CMD_SET_AUDIO_EFFECT_MODE_BASE("Karaoke_reverb_mode="),
        CMD_SET_VOCAL_VOLUME_BASE("Karaoke_volume="),
        CMD_SET_VOCAL_EQUALIZER_MODE("Karaoke_eq_mode=");
        
        private String mParameName;

        ParameName(String str) {
            this.mParameName = str;
        }

        public String getParameName() {
            return this.mParameName;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public HwAudioKaraokeFeatureKit(Context context) {
        this.f25423d = null;
        this.f25423d = C7627b.m44278a();
        this.f25422c = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m44313a(IBinder iBinder) {
        this.f25426g = iBinder;
        if (iBinder != null) {
            try {
                iBinder.linkToDeath(this.f25428i, 0);
            } catch (RemoteException unused) {
                this.f25423d.m44277a(1002);
                C7621b.m44324a(f25420a, "serviceLinkToDeath, RemoteException");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m44314a(Context context) {
        C7621b.m44319c(f25420a, "initialize");
        if (context == null) {
            C7621b.m44319c(f25420a, "initialize, context is null");
        } else if (!this.f25423d.m44275a(context)) {
            this.f25423d.m44277a(2);
            C7621b.m44319c(f25420a, "initialize, not install AudioEngine");
        } else {
            m44303b(context);
        }
    }

    /* renamed from: b */
    private void m44303b(Context context) {
        C7621b.m44319c(f25420a, "bindService");
        C7627b bVar = this.f25423d;
        if (bVar != null && !this.f25424e) {
            bVar.m44273a(context, this.f25427h, f25421b);
        }
    }

    /* renamed from: a */
    public void m44315a() {
        C7621b.m44320b(f25420a, "destroy, mIsServiceConnected = {}", Boolean.valueOf(this.f25424e));
        if (this.f25424e) {
            this.f25424e = false;
            this.f25423d.m44274a(this.f25422c, this.f25427h);
        }
    }

    /* renamed from: b */
    public boolean m44304b() {
        C7621b.m44319c(f25420a, "isKaraokeFeatureSupport");
        try {
            if (this.f25425f != null && this.f25424e) {
                return this.f25425f.mo44330a();
            }
        } catch (RemoteException e) {
            C7621b.m44323a(f25420a, "isFeatureSupported,RemoteException ex : {}", e.getMessage());
        }
        return false;
    }

    /* renamed from: a */
    public int m44305a(boolean z) {
        C7621b.m44320b(f25420a, "enableKaraokeFeature, enable = {}", Boolean.valueOf(z));
        try {
            if (this.f25425f == null || !this.f25424e) {
                return -2;
            }
            return this.f25425f.mo44327a(z);
        } catch (RemoteException e) {
            C7621b.m44323a(f25420a, "enableKaraokeFeature,RemoteException ex : {}", e.getMessage());
            return -2;
        }
    }

    /* renamed from: c */
    public int m44300c() {
        C7621b.m44319c(f25420a, "getKaraokeLatency");
        try {
            if (this.f25425f == null || !this.f25424e) {
                return -1;
            }
            return this.f25425f.mo44326b();
        } catch (RemoteException e) {
            C7621b.m44323a(f25420a, "getKaraokeLatency,RemoteException ex : {}", e.getMessage());
            return -1;
        }
    }

    /* renamed from: a */
    public int m44312a(ParameName parameName, int i) {
        try {
            C7621b.m44320b(f25420a, "parame.getParameName() = {}, parameValue = {}", parameName.getParameName(), Integer.valueOf(i));
            if (this.f25425f == null || !this.f25424e) {
                return -2;
            }
            return this.f25425f.mo44328a(parameName.getParameName(), i);
        } catch (RemoteException e) {
            C7621b.m44323a(f25420a, "setParameter,RemoteException ex : {}", e.getMessage());
            return -2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m44306a(String str) {
        try {
            if (this.f25425f != null && this.f25424e) {
                this.f25425f.mo44329a(str);
            }
        } catch (RemoteException e) {
            C7621b.m44323a(f25420a, "isFeatureSupported,RemoteException ex : {}", e.getMessage());
        }
    }
}
