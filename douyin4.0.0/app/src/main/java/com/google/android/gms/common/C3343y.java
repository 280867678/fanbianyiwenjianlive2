package com.google.android.gms.common;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.util.C3303a;
import com.google.android.gms.common.util.C3327n;
import java.util.concurrent.Callable;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
@CheckReturnValue
/* renamed from: com.google.android.gms.common.y */
/* loaded from: classes.dex */
public class C3343y {

    /* renamed from: b */
    private static final C3343y f21827b = new C3343y(true, null, null);

    /* renamed from: a */
    final boolean f21828a;

    /* renamed from: c */
    private final String f21829c;

    /* renamed from: d */
    private final Throwable f21830d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3343y(boolean z, @Nullable String str, @Nullable Throwable th) {
        this.f21828a = z;
        this.f21829c = str;
        this.f21830d = th;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C3343y m20968a() {
        return f21827b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C3343y m20964a(Callable<String> callable) {
        return new C2916aa(callable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C3343y m20967a(@NonNull String str) {
        return new C3343y(false, str, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C3343y m20965a(@NonNull String str, @NonNull Throwable th) {
        return new C3343y(false, str, th);
    }

    @Nullable
    /* renamed from: b */
    String mo20963b() {
        return this.f21829c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final void m20962c() {
        if (!this.f21828a && Log.isLoggable("GoogleCertificatesRslt", 3)) {
            if (this.f21830d != null) {
                Log.d("GoogleCertificatesRslt", mo20963b(), this.f21830d);
            } else {
                Log.d("GoogleCertificatesRslt", mo20963b());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m20966a(String str, AbstractBinderC3274q qVar, boolean z, boolean z2) {
        return String.format("%s: pkg=%s, sha1=%s, atk=%s, ver=%s", z2 ? "debug cert rejected" : "not whitelisted", str, C3327n.m21013b(C3303a.m21102a("SHA-1").digest(qVar.mo21105c())), Boolean.valueOf(z), "12451009.false");
    }
}
