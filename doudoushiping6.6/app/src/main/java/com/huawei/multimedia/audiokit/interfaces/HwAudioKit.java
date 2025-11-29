package com.huawei.multimedia.audiokit.interfaces;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.huawei.multimedia.audiokit.p259b.C7621b;
import com.huawei.multimedia.p257a.AbstractC7611a;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class HwAudioKit {

    /* renamed from: a */
    private static final String f25432a = "HwAudioKit.HwAudioKit";

    /* renamed from: b */
    private static final String f25433b = "com.huawei.multimedia.audioengine.HwAudioEngineService";

    /* renamed from: c */
    private static final List<Integer> f25434c = new ArrayList(0);

    /* renamed from: d */
    private Context f25435d;

    /* renamed from: e */
    private AbstractC7611a f25436e = null;

    /* renamed from: f */
    private boolean f25437f = false;

    /* renamed from: h */
    private IBinder f25439h = null;

    /* renamed from: i */
    private ServiceConnection f25440i = new ServiceConnection() { // from class: com.huawei.multimedia.audiokit.interfaces.HwAudioKit.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            HwAudioKit.this.f25436e = AbstractC7611a.AbstractBinderC7612a.m44336a(iBinder);
            C7621b.m44319c(HwAudioKit.f25432a, "onServiceConnected");
            if (HwAudioKit.this.f25436e != null) {
                HwAudioKit.this.f25437f = true;
                C7621b.m44319c(HwAudioKit.f25432a, "onServiceConnected, mIHwAudioEngine is not null");
                HwAudioKit.this.f25438g.m44277a(0);
                HwAudioKit hwAudioKit = HwAudioKit.this;
                hwAudioKit.m44287a(hwAudioKit.f25435d.getPackageName(), "1.0.1");
                HwAudioKit.this.m44294a(iBinder);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C7621b.m44319c(HwAudioKit.f25432a, "onServiceDisconnected");
            HwAudioKit.this.f25436e = null;
            HwAudioKit.this.f25437f = false;
            HwAudioKit.this.f25438g.m44277a(4);
        }
    };

    /* renamed from: j */
    private IBinder.DeathRecipient f25441j = new IBinder.DeathRecipient() { // from class: com.huawei.multimedia.audiokit.interfaces.HwAudioKit.2
        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            HwAudioKit.this.f25439h.unlinkToDeath(HwAudioKit.this.f25441j, 0);
            HwAudioKit.this.f25438g.m44277a(6);
            C7621b.m44324a(HwAudioKit.f25432a, "service binder died");
            HwAudioKit.this.f25439h = null;
        }
    };

    /* renamed from: g */
    private C7627b f25438g = C7627b.m44278a();

    /* loaded from: classes4.dex */
    public enum FeatureType {
        HWAUDIO_FEATURE_KARAOKE(1);
        
        private int mFeatureType;

        FeatureType(int i) {
            this.mFeatureType = i;
        }

        public int getFeatureType() {
            return this.mFeatureType;
        }
    }

    public HwAudioKit(Context context, AbstractC7628c cVar) {
        this.f25435d = null;
        this.f25438g.m44272a(cVar);
        this.f25435d = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m44294a(IBinder iBinder) {
        this.f25439h = iBinder;
        try {
            if (this.f25439h != null) {
                this.f25439h.linkToDeath(this.f25441j, 0);
            }
        } catch (RemoteException unused) {
            this.f25438g.m44277a(5);
            C7621b.m44324a(f25432a, "serviceLinkToDeath, RemoteException");
        }
    }

    /* renamed from: a */
    public void m44296a() {
        C7621b.m44319c(f25432a, "initialize");
        Context context = this.f25435d;
        if (context == null) {
            C7621b.m44319c(f25432a, "mContext is null");
            this.f25438g.m44277a(7);
        } else if (!this.f25438g.m44275a(context)) {
            C7621b.m44319c(f25432a, "not install AudioKitEngine");
            this.f25438g.m44277a(2);
        } else {
            m44295a(this.f25435d);
        }
    }

    /* renamed from: a */
    private void m44295a(Context context) {
        C7621b.m44320b(f25432a, "bindService, mIsServiceConnected = {}", Boolean.valueOf(this.f25437f));
        C7627b bVar = this.f25438g;
        if (bVar != null && !this.f25437f) {
            bVar.m44273a(context, this.f25440i, f25433b);
        }
    }

    /* renamed from: b */
    public void m44286b() {
        C7621b.m44320b(f25432a, "destroy, mIsServiceConnected = {}", Boolean.valueOf(this.f25437f));
        if (this.f25437f) {
            this.f25437f = false;
            this.f25438g.m44274a(this.f25435d, this.f25440i);
        }
    }

    /* renamed from: c */
    public List<Integer> m44282c() {
        C7621b.m44319c(f25432a, "getSupportedFeatures");
        try {
            if (this.f25436e != null && this.f25437f) {
                return this.f25436e.mo44335a();
            }
        } catch (RemoteException unused) {
            C7621b.m44324a(f25432a, "getSupportedFeatures, createFeature,wait bind service fail");
        }
        C7621b.m44319c(f25432a, "getSupportedFeatures, service not bind");
        return f25434c;
    }

    /* renamed from: a */
    public boolean m44293a(FeatureType featureType) {
        C7621b.m44320b(f25432a, "isFeatureSupported, type = {}", Integer.valueOf(featureType.getFeatureType()));
        try {
            if (this.f25436e != null && this.f25437f) {
                return this.f25436e.mo44334a(featureType.getFeatureType());
            }
        } catch (RemoteException e) {
            C7621b.m44323a(f25432a, "isFeatureSupported,RemoteException ex : {}", e.getMessage());
        }
        return false;
    }

    /* renamed from: b */
    public <T extends C7626a> T m44285b(FeatureType featureType) {
        return (T) this.f25438g.m44276a(featureType.getFeatureType(), this.f25435d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m44287a(String str, String str2) {
        C7621b.m44319c(f25432a, "serviceInit");
        try {
            if (this.f25436e != null && this.f25437f) {
                this.f25436e.mo44333a(str, str2);
            }
        } catch (RemoteException e) {
            C7621b.m44323a(f25432a, "isFeatureSupported,RemoteException ex : {}", e.getMessage());
        }
    }
}
