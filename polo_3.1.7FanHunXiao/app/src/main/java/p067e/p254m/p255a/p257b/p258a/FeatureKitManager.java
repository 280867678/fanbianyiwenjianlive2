package p067e.p254m.p255a.p257b.p258a;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import com.huawei.multimedia.audiokit.interfaces.HwAudioKaraokeFeatureKit;
import p067e.p254m.p255a.p257b.p259b.C4711a;

/* renamed from: e.m.a.b.a.b */
/* loaded from: classes.dex */
public class FeatureKitManager {

    /* renamed from: b */
    public static final Object f17151b = new Object();

    /* renamed from: c */
    public static final Object f17152c = new Object();

    /* renamed from: d */
    public static final Object f17153d = new Object();

    /* renamed from: e */
    public static final Object f17154e = new Object();

    /* renamed from: f */
    public static FeatureKitManager f17155f;

    /* renamed from: a */
    public IAudioKitCallback f17156a = null;

    /* renamed from: b */
    public static FeatureKitManager m4965b() {
        FeatureKitManager bVar;
        synchronized (f17152c) {
            if (f17155f == null) {
                f17155f = new FeatureKitManager();
            }
            bVar = f17155f;
        }
        return bVar;
    }

    /* renamed from: a */
    public <T extends AudioFeaturesKit> T m4970a(int i, Context context) {
        C4711a.m4960b("HwAudioKit.FeatureKitManager", "createFeatureKit, type = {}", Integer.valueOf(i));
        if (context == null) {
            return null;
        }
        if (i != 1) {
            C4711a.m4961b("HwAudioKit.FeatureKitManager", "createFeatureKit, type error");
            return null;
        }
        HwAudioKaraokeFeatureKit hwAudioKaraokeFeatureKit = new HwAudioKaraokeFeatureKit(context);
        hwAudioKaraokeFeatureKit.m18780b(context);
        return hwAudioKaraokeFeatureKit;
    }

    /* renamed from: a */
    public void m4967a(Context context, ServiceConnection serviceConnection, String str) {
        synchronized (f17153d) {
            if (context != null) {
                Intent intent = new Intent();
                intent.setClassName("com.huawei.multimedia.audioengine", str);
                try {
                    C4711a.m4961b("HwAudioKit.FeatureKitManager", "bindService");
                    context.bindService(intent, serviceConnection, 1);
                } catch (SecurityException e) {
                    C4711a.m4963a("HwAudioKit.FeatureKitManager", "bindService, SecurityException, {}", e.getMessage());
                }
            }
        }
    }

    /* renamed from: a */
    public void m4968a(Context context, ServiceConnection serviceConnection) {
        C4711a.m4961b("HwAudioKit.FeatureKitManager", "unbindService");
        synchronized (f17154e) {
            if (context != null) {
                context.unbindService(serviceConnection);
            }
        }
    }

    /* renamed from: a */
    public boolean m4969a(Context context) {
        if (context == null) {
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return true;
        }
        try {
            if (packageManager.getPackageInfo("com.huawei.multimedia.audioengine", 0) != null) {
                return true;
            }
            C4711a.m4961b("HwAudioKit.FeatureKitManager", "packageInfo is null");
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            C4711a.m4964a("HwAudioKit.FeatureKitManager", "isMediaKitSupport ,NameNotFoundException");
            return false;
        }
    }

    /* renamed from: a */
    public void m4971a(int i) {
        C4711a.m4960b("HwAudioKit.FeatureKitManager", "onCallBack, result = {}", Integer.valueOf(i));
        synchronized (f17151b) {
            if (m4972a() != null) {
                m4972a().onResult(i);
            }
        }
    }

    /* renamed from: a */
    public void m4966a(IAudioKitCallback cVar) {
        this.f17156a = cVar;
    }

    /* renamed from: a */
    public IAudioKitCallback m4972a() {
        return this.f17156a;
    }
}
