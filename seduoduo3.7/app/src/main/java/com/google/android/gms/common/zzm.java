package com.google.android.gms.common;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.util.Hex;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public class zzm {

    /* renamed from: a */
    public static final zzm f20133a = new zzm(true, null, null);

    /* renamed from: b */
    public final boolean f20134b;

    /* renamed from: c */
    public final String f20135c;

    /* renamed from: d */
    public final Throwable f20136d;

    public zzm(boolean z, String str, Throwable th) {
        this.f20134b = z;
        this.f20135c = str;
        this.f20136d = th;
    }

    /* renamed from: a */
    public static zzm m24699a(Callable<String> callable) {
        return new zzo(callable);
    }

    /* renamed from: b */
    public static zzm m24698b() {
        return f20133a;
    }

    /* renamed from: c */
    public final void m24697c() {
        if (!this.f20134b && Log.isLoggable("GoogleCertificatesRslt", 3)) {
            if (this.f20136d != null) {
                Log.d("GoogleCertificatesRslt", mo24696a(), this.f20136d);
            } else {
                Log.d("GoogleCertificatesRslt", mo24696a());
            }
        }
    }

    /* renamed from: a */
    public static zzm m24702a(@NonNull String str) {
        return new zzm(false, str, null);
    }

    /* renamed from: a */
    public static zzm m24700a(@NonNull String str, @NonNull Throwable th) {
        return new zzm(false, str, th);
    }

    /* renamed from: a */
    public String mo24696a() {
        return this.f20135c;
    }

    /* renamed from: a */
    public static String m24701a(String str, zze zzeVar, boolean z, boolean z2) {
        return String.format("%s: pkg=%s, sha1=%s, atk=%s, ver=%s", z2 ? "debug cert rejected" : "not whitelisted", str, Hex.m24748a(AndroidUtilsLight.m24766a("SHA-1").digest(zzeVar.mo24705t())), Boolean.valueOf(z), "12451009.false");
    }
}
