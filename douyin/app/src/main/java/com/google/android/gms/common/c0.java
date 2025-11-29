package com.google.android.gms.common;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.util.a;
import com.google.android.gms.common.util.n;
import java.util.concurrent.Callable;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
@CheckReturnValue
/* loaded from: classes.dex */
public class c0 {

    /* renamed from: d  reason: collision with root package name */
    private static final c0 f5928d = new c0(true, null, null);

    /* renamed from: a  reason: collision with root package name */
    final boolean f5929a;

    /* renamed from: b  reason: collision with root package name */
    private final String f5930b;

    /* renamed from: c  reason: collision with root package name */
    private final Throwable f5931c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c0(boolean z, @Nullable String str, @Nullable Throwable th) {
        this.f5929a = z;
        this.f5930b = str;
        this.f5931c = th;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static c0 a(Callable<String> callable) {
        return new e0(callable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static c0 c() {
        return f5928d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b() {
        if (!this.f5929a && Log.isLoggable("GoogleCertificatesRslt", 3)) {
            if (this.f5931c != null) {
                Log.d("GoogleCertificatesRslt", a(), this.f5931c);
            } else {
                Log.d("GoogleCertificatesRslt", a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static c0 a(@NonNull String str) {
        return new c0(false, str, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static c0 a(@NonNull String str, @NonNull Throwable th) {
        return new c0(false, str, th);
    }

    @Nullable
    String a() {
        return this.f5930b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(String str, v vVar, boolean z, boolean z2) {
        return String.format("%s: pkg=%s, sha1=%s, atk=%s, ver=%s", z2 ? "debug cert rejected" : "not whitelisted", str, n.a(a.a("SHA-1").digest(vVar.v())), Boolean.valueOf(z), "12451009.false");
    }
}
