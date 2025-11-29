package com.google.android.gms.common;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.util.C2940a;
import com.google.android.gms.common.util.C2964n;
import java.util.concurrent.Callable;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
@CheckReturnValue
/* renamed from: com.google.android.gms.common.y */
/* loaded from: classes.dex */
public class C2980y {

    /* renamed from: b */
    private static final C2980y f19801b = new C2980y(true, null, null);

    /* renamed from: a */
    final boolean f19802a;

    /* renamed from: c */
    private final String f19803c;

    /* renamed from: d */
    private final Throwable f19804d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2980y(boolean z, @Nullable String str, @Nullable Throwable th) {
        this.f19802a = z;
        this.f19803c = str;
        this.f19804d = th;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C2980y m18383a() {
        return f19801b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C2980y m18379a(Callable<String> callable) {
        return new C2553aa(callable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C2980y m18382a(@NonNull String str) {
        return new C2980y(false, str, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C2980y m18380a(@NonNull String str, @NonNull Throwable th) {
        return new C2980y(false, str, th);
    }

    @Nullable
    /* renamed from: b */
    String mo18378b() {
        return this.f19803c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final void m18377c() {
        if (!this.f19802a && Log.isLoggable("GoogleCertificatesRslt", 3)) {
            if (this.f19804d != null) {
                Log.d("GoogleCertificatesRslt", mo18378b(), this.f19804d);
            } else {
                Log.d("GoogleCertificatesRslt", mo18378b());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m18381a(String str, AbstractBinderC2911q qVar, boolean z, boolean z2) {
        return String.format("%s: pkg=%s, sha1=%s, atk=%s, ver=%s", z2 ? "debug cert rejected" : "not whitelisted", str, C2964n.m18428b(C2940a.m18517a("SHA-1").digest(qVar.mo18520c())), Boolean.valueOf(z), "12451009.false");
    }
}
