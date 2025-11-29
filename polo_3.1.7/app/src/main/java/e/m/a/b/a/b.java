package e.m.a.b.a;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import com.huawei.multimedia.audiokit.interfaces.HwAudioKaraokeFeatureKit;
import e.m.a.b.b.a;

/* compiled from: FeatureKitManager.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: b  reason: collision with root package name */
    public static final Object f11455b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public static final Object f11456c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public static final Object f11457d = new Object();

    /* renamed from: e  reason: collision with root package name */
    public static final Object f11458e = new Object();

    /* renamed from: f  reason: collision with root package name */
    public static b f11459f;

    /* renamed from: a  reason: collision with root package name */
    public c f11460a = null;

    public static b b() {
        b bVar;
        synchronized (f11456c) {
            if (f11459f == null) {
                f11459f = new b();
            }
            bVar = f11459f;
        }
        return bVar;
    }

    public <T extends a> T a(int i2, Context context) {
        a.b("HwAudioKit.FeatureKitManager", "createFeatureKit, type = {}", Integer.valueOf(i2));
        if (context == null) {
            return null;
        }
        if (i2 != 1) {
            a.b("HwAudioKit.FeatureKitManager", "createFeatureKit, type error");
            return null;
        }
        HwAudioKaraokeFeatureKit hwAudioKaraokeFeatureKit = new HwAudioKaraokeFeatureKit(context);
        hwAudioKaraokeFeatureKit.b(context);
        return hwAudioKaraokeFeatureKit;
    }

    public void a(Context context, ServiceConnection serviceConnection, String str) {
        synchronized (f11457d) {
            if (context != null) {
                Intent intent = new Intent();
                intent.setClassName("com.huawei.multimedia.audioengine", str);
                try {
                    a.b("HwAudioKit.FeatureKitManager", "bindService");
                    context.bindService(intent, serviceConnection, 1);
                } catch (SecurityException e2) {
                    a.a("HwAudioKit.FeatureKitManager", "bindService, SecurityException, {}", e2.getMessage());
                }
            }
        }
    }

    public void a(Context context, ServiceConnection serviceConnection) {
        a.b("HwAudioKit.FeatureKitManager", "unbindService");
        synchronized (f11458e) {
            if (context != null) {
                context.unbindService(serviceConnection);
            }
        }
    }

    public boolean a(Context context) {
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
            a.b("HwAudioKit.FeatureKitManager", "packageInfo is null");
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            a.a("HwAudioKit.FeatureKitManager", "isMediaKitSupport ,NameNotFoundException");
            return false;
        }
    }

    public void a(int i2) {
        a.b("HwAudioKit.FeatureKitManager", "onCallBack, result = {}", Integer.valueOf(i2));
        synchronized (f11455b) {
            if (a() != null) {
                a().onResult(i2);
            }
        }
    }

    public void a(c cVar) {
        this.f11460a = cVar;
    }

    public c a() {
        return this.f11460a;
    }
}
