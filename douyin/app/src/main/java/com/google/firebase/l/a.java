package com.google.firebase.l;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.b;
import com.google.firebase.i.c;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* loaded from: classes.dex */
public class a {
    private static final String e = "com.google.firebase.common.prefs:";
    @VisibleForTesting
    public static final String f = "firebase_data_collection_default_enabled";

    /* renamed from: a  reason: collision with root package name */
    private final Context f7167a;

    /* renamed from: b  reason: collision with root package name */
    private final SharedPreferences f7168b;

    /* renamed from: c  reason: collision with root package name */
    private final c f7169c;

    /* renamed from: d  reason: collision with root package name */
    private final AtomicBoolean f7170d = new AtomicBoolean(b());

    public a(Context context, String str, c cVar) {
        this.f7167a = a(context);
        this.f7168b = context.getSharedPreferences(e + str, 0);
        this.f7169c = cVar;
    }

    private static Context a(Context context) {
        return (Build.VERSION.SDK_INT < 24 || androidx.core.content.c.h(context)) ? context : androidx.core.content.c.a(context);
    }

    private boolean b() {
        ApplicationInfo applicationInfo;
        if (this.f7168b.contains(f)) {
            return this.f7168b.getBoolean(f, true);
        }
        try {
            PackageManager packageManager = this.f7167a.getPackageManager();
            if (!(packageManager == null || (applicationInfo = packageManager.getApplicationInfo(this.f7167a.getPackageName(), 128)) == null || applicationInfo.metaData == null || !applicationInfo.metaData.containsKey(f))) {
                return applicationInfo.metaData.getBoolean(f);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return true;
    }

    public boolean a() {
        return this.f7170d.get();
    }

    public void a(boolean z) {
        if (this.f7170d.compareAndSet(!z, z)) {
            this.f7168b.edit().putBoolean(f, z).apply();
            this.f7169c.a(new com.google.firebase.i.a<>(b.class, new b(z)));
        }
    }
}
