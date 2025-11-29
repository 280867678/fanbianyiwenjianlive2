package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import org.json.JSONException;

/* loaded from: classes.dex */
public class b {

    /* renamed from: c  reason: collision with root package name */
    private static final Lock f5734c = new ReentrantLock();
    @GuardedBy("sLk")

    /* renamed from: d  reason: collision with root package name */
    private static b f5735d;

    /* renamed from: a  reason: collision with root package name */
    private final Lock f5736a = new ReentrantLock();
    @GuardedBy("mLk")

    /* renamed from: b  reason: collision with root package name */
    private final SharedPreferences f5737b;

    @VisibleForTesting
    private b(Context context) {
        this.f5737b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    @KeepForSdk
    public static b a(Context context) {
        a0.a(context);
        f5734c.lock();
        try {
            if (f5735d == null) {
                f5735d = new b(context.getApplicationContext());
            }
            return f5735d;
        } finally {
            f5734c.unlock();
        }
    }

    @KeepForSdk
    @Nullable
    public GoogleSignInAccount b() {
        return a(c("defaultGoogleSignInAccount"));
    }

    @KeepForSdk
    @Nullable
    public GoogleSignInOptions c() {
        return b(c("defaultGoogleSignInAccount"));
    }

    @KeepForSdk
    @Nullable
    public String d() {
        return c("refreshToken");
    }

    public final void e() {
        String c2 = c("defaultGoogleSignInAccount");
        d("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(c2)) {
            d(b("googleSignInAccount", c2));
            d(b("googleSignInOptions", c2));
        }
    }

    private final void d(String str) {
        this.f5736a.lock();
        try {
            this.f5737b.edit().remove(str).apply();
        } finally {
            this.f5736a.unlock();
        }
    }

    @VisibleForTesting
    @Nullable
    private final GoogleSignInOptions b(String str) {
        String c2;
        if (!TextUtils.isEmpty(str) && (c2 = c(b("googleSignInOptions", str))) != null) {
            try {
                return GoogleSignInOptions.e(c2);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    @Nullable
    private final String c(String str) {
        this.f5736a.lock();
        try {
            return this.f5737b.getString(str, null);
        } finally {
            this.f5736a.unlock();
        }
    }

    private static String b(String str, String str2) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(":");
        sb.append(str2);
        return sb.toString();
    }

    @KeepForSdk
    public void a(GoogleSignInAccount googleSignInAccount, GoogleSignInOptions googleSignInOptions) {
        a0.a(googleSignInAccount);
        a0.a(googleSignInOptions);
        a("defaultGoogleSignInAccount", googleSignInAccount.j0());
        a0.a(googleSignInAccount);
        a0.a(googleSignInOptions);
        String j0 = googleSignInAccount.j0();
        a(b("googleSignInAccount", j0), googleSignInAccount.k0());
        a(b("googleSignInOptions", j0), googleSignInOptions.f0());
    }

    private final void a(String str, String str2) {
        this.f5736a.lock();
        try {
            this.f5737b.edit().putString(str, str2).apply();
        } finally {
            this.f5736a.unlock();
        }
    }

    @VisibleForTesting
    @Nullable
    private final GoogleSignInAccount a(String str) {
        String c2;
        if (!TextUtils.isEmpty(str) && (c2 = c(b("googleSignInAccount", str))) != null) {
            try {
                return GoogleSignInAccount.e(c2);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    @KeepForSdk
    public void a() {
        this.f5736a.lock();
        try {
            this.f5737b.edit().clear().apply();
        } finally {
            this.f5736a.unlock();
        }
    }
}
