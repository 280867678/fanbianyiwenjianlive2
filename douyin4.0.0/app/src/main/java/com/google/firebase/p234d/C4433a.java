package com.google.firebase.p234d;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import com.google.firebase.C4395b;
import com.google.firebase.p231a.AbstractC4372c;
import com.google.firebase.p231a.C4370a;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* renamed from: com.google.firebase.d.a */
/* loaded from: classes2.dex */
public class C4433a {
    @VisibleForTesting

    /* renamed from: a */
    public static final String f25082a = "firebase_data_collection_default_enabled";

    /* renamed from: b */
    private static final String f25083b = "com.google.firebase.common.prefs:";

    /* renamed from: c */
    private final Context f25084c;

    /* renamed from: d */
    private final SharedPreferences f25085d;

    /* renamed from: e */
    private final AbstractC4372c f25086e;

    /* renamed from: f */
    private final AtomicBoolean f25087f = new AtomicBoolean(m16693b());

    public C4433a(Context context, String str, AbstractC4372c cVar) {
        this.f25084c = m16695a(context);
        this.f25085d = context.getSharedPreferences(f25083b + str, 0);
        this.f25086e = cVar;
    }

    /* renamed from: a */
    private static Context m16695a(Context context) {
        return (Build.VERSION.SDK_INT < 24 || ContextCompat.m39720g(context)) ? context : ContextCompat.m39721f(context);
    }

    /* renamed from: a */
    public boolean m16696a() {
        return this.f25087f.get();
    }

    /* renamed from: a */
    public void m16694a(boolean z) {
        if (this.f25087f.compareAndSet(!z, z)) {
            this.f25085d.edit().putBoolean(f25082a, z).apply();
            this.f25086e.mo16699a(new C4370a<>(C4395b.class, new C4395b(z)));
        }
    }

    /* renamed from: b */
    private boolean m16693b() {
        ApplicationInfo applicationInfo;
        if (this.f25085d.contains(f25082a)) {
            return this.f25085d.getBoolean(f25082a, true);
        }
        try {
            PackageManager packageManager = this.f25084c.getPackageManager();
            if (!(packageManager == null || (applicationInfo = packageManager.getApplicationInfo(this.f25084c.getPackageName(), 128)) == null || applicationInfo.metaData == null || !applicationInfo.metaData.containsKey(f25082a))) {
                return applicationInfo.metaData.getBoolean(f25082a);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return true;
    }
}
