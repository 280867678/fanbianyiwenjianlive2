package com.google.firebase.p214d;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import com.google.firebase.C4032b;
import com.google.firebase.p211a.AbstractC4009c;
import com.google.firebase.p211a.C4007a;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* renamed from: com.google.firebase.d.a */
/* loaded from: classes.dex */
public class C4070a {
    @VisibleForTesting

    /* renamed from: a */
    public static final String f23056a = "firebase_data_collection_default_enabled";

    /* renamed from: b */
    private static final String f23057b = "com.google.firebase.common.prefs:";

    /* renamed from: c */
    private final Context f23058c;

    /* renamed from: d */
    private final SharedPreferences f23059d;

    /* renamed from: e */
    private final AbstractC4009c f23060e;

    /* renamed from: f */
    private final AtomicBoolean f23061f = new AtomicBoolean(m14108b());

    public C4070a(Context context, String str, AbstractC4009c cVar) {
        this.f23058c = m14110a(context);
        this.f23059d = context.getSharedPreferences(f23057b + str, 0);
        this.f23060e = cVar;
    }

    /* renamed from: a */
    private static Context m14110a(Context context) {
        return (Build.VERSION.SDK_INT < 24 || ContextCompat.m35924g(context)) ? context : ContextCompat.m35925f(context);
    }

    /* renamed from: a */
    public boolean m14111a() {
        return this.f23061f.get();
    }

    /* renamed from: a */
    public void m14109a(boolean z) {
        if (this.f23061f.compareAndSet(!z, z)) {
            this.f23059d.edit().putBoolean(f23056a, z).apply();
            this.f23060e.mo14114a(new C4007a<>(C4032b.class, new C4032b(z)));
        }
    }

    /* renamed from: b */
    private boolean m14108b() {
        ApplicationInfo applicationInfo;
        if (this.f23059d.contains(f23056a)) {
            return this.f23059d.getBoolean(f23056a, true);
        }
        try {
            PackageManager packageManager = this.f23058c.getPackageManager();
            if (!(packageManager == null || (applicationInfo = packageManager.getApplicationInfo(this.f23058c.getPackageName(), 128)) == null || applicationInfo.metaData == null || !applicationInfo.metaData.containsKey(f23056a))) {
                return applicationInfo.metaData.getBoolean(f23056a);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return true;
    }
}
