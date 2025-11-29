package com.huawei.multimedia.audiokit.interfaces;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import com.huawei.multimedia.audiokit.p259b.C7621b;

/* renamed from: com.huawei.multimedia.audiokit.interfaces.b */
/* loaded from: classes4.dex */
public class C7627b {

    /* renamed from: a */
    private static final String f25445a = "HwAudioKit.FeatureKitManager";

    /* renamed from: f */
    private static final String f25450f = "com.huawei.multimedia.audioengine";

    /* renamed from: g */
    private static final int f25451g = 0;

    /* renamed from: i */
    private AbstractC7628c f25453i = null;

    /* renamed from: b */
    private static final Object f25446b = new Object();

    /* renamed from: c */
    private static final Object f25447c = new Object();

    /* renamed from: d */
    private static final Object f25448d = new Object();

    /* renamed from: e */
    private static final Object f25449e = new Object();

    /* renamed from: h */
    private static C7627b f25452h = null;

    private C7627b() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static C7627b m44278a() {
        C7627b bVar;
        synchronized (f25447c) {
            if (f25452h == null) {
                f25452h = new C7627b();
            }
            bVar = f25452h;
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public <T extends C7626a> T m44276a(int i, Context context) {
        C7621b.m44320b(f25445a, "createFeatureKit, type = {}", Integer.valueOf(i));
        if (context == null) {
            return null;
        }
        if (i != 1) {
            C7621b.m44319c(f25445a, "createFeatureKit, type error");
            return null;
        }
        HwAudioKaraokeFeatureKit hwAudioKaraokeFeatureKit = new HwAudioKaraokeFeatureKit(context);
        hwAudioKaraokeFeatureKit.m44314a(context);
        return hwAudioKaraokeFeatureKit;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m44273a(Context context, ServiceConnection serviceConnection, String str) {
        synchronized (f25448d) {
            if (context != null) {
                Intent intent = new Intent();
                intent.setClassName(f25450f, str);
                try {
                    C7621b.m44319c(f25445a, "bindService");
                    context.bindService(intent, serviceConnection, 1);
                } catch (SecurityException e) {
                    C7621b.m44323a(f25445a, "bindService, SecurityException, {}", e.getMessage());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m44274a(Context context, ServiceConnection serviceConnection) {
        C7621b.m44319c(f25445a, "unbindService");
        synchronized (f25449e) {
            if (context != null) {
                context.unbindService(serviceConnection);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean m44275a(Context context) {
        if (context == null) {
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return true;
        }
        try {
            if (packageManager.getPackageInfo(f25450f, 0) != null) {
                return true;
            }
            C7621b.m44319c(f25445a, "packageInfo is null");
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            C7621b.m44324a(f25445a, "isMediaKitSupport ,NameNotFoundException");
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m44277a(int i) {
        C7621b.m44320b(f25445a, "onCallBack, result = {}", Integer.valueOf(i));
        synchronized (f25446b) {
            if (m44271b() != null) {
                m44271b().onResult(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m44272a(AbstractC7628c cVar) {
        this.f25453i = cVar;
    }

    /* renamed from: b */
    protected AbstractC7628c m44271b() {
        return this.f25453i;
    }
}
