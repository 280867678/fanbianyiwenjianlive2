package io.fabric.sdk.android.services.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import io.fabric.sdk.android.c;

/* compiled from: DataCollectionArbiter.java */
/* loaded from: classes2.dex */
public class k {
    private static k f;
    private static Object g = new Object();
    private final SharedPreferences a;
    private volatile boolean b;
    private volatile boolean c;
    private final n d;
    private boolean e;

    /* JADX WARN: Removed duplicated region for block: B:22:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private k(Context context) {
        boolean z;
        boolean z2;
        ApplicationInfo applicationInfo;
        boolean z3 = false;
        this.e = false;
        if (context != null) {
            this.a = context.getSharedPreferences("com.google.firebase.crashlytics.prefs", 0);
            this.d = o.a(context);
            if (this.a.contains("firebase_crashlytics_collection_enabled")) {
                this.a.getBoolean("firebase_crashlytics_collection_enabled", true);
            } else {
                try {
                    PackageManager packageManager = context.getPackageManager();
                    z = (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || applicationInfo.metaData == null || !applicationInfo.metaData.containsKey("firebase_crashlytics_collection_enabled")) ? z : applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled");
                } catch (PackageManager.NameNotFoundException e) {
                    c.f().c("Fabric", "Unable to get PackageManager. Falling through", e);
                }
                z = true;
                z2 = false;
                this.c = z;
                this.b = z2;
                this.e = CommonUtils.o(context) != null ? true : z3;
                return;
            }
            z2 = true;
            this.c = z;
            this.b = z2;
            this.e = CommonUtils.o(context) != null ? true : z3;
            return;
        }
        throw new RuntimeException("null context");
    }

    public static k a(Context context) {
        k kVar;
        synchronized (g) {
            if (f == null) {
                f = new k(context);
            }
            kVar = f;
        }
        return kVar;
    }

    public boolean b() {
        return this.c;
    }

    public boolean a() {
        if (this.e && this.b) {
            return this.c;
        }
        n nVar = this.d;
        if (nVar != null) {
            return nVar.a();
        }
        return true;
    }
}
