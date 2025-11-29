package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import org.json.JSONException;

/* renamed from: com.google.android.gms.auth.api.signin.internal.b */
/* loaded from: classes.dex */
public class C2895b {

    /* renamed from: a */
    private static final Lock f20765a = new ReentrantLock();
    @GuardedBy("sLk")

    /* renamed from: b */
    private static C2895b f20766b;

    /* renamed from: c */
    private final Lock f20767c = new ReentrantLock();
    @GuardedBy("mLk")

    /* renamed from: d */
    private final SharedPreferences f20768d;

    @KeepForSdk
    /* renamed from: a */
    public static C2895b m22517a(Context context) {
        C3156aa.m21635a(context);
        f20765a.lock();
        try {
            if (f20766b == null) {
                f20766b = new C2895b(context.getApplicationContext());
            }
            return f20766b;
        } finally {
            f20765a.unlock();
        }
    }

    @VisibleForTesting
    private C2895b(Context context) {
        this.f20768d = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    @KeepForSdk
    /* renamed from: a */
    public void m22516a(GoogleSignInAccount googleSignInAccount, GoogleSignInOptions googleSignInOptions) {
        C3156aa.m21635a(googleSignInAccount);
        C3156aa.m21635a(googleSignInOptions);
        m22514a("defaultGoogleSignInAccount", googleSignInAccount.m22563l());
        C3156aa.m21635a(googleSignInAccount);
        C3156aa.m21635a(googleSignInOptions);
        String l = googleSignInAccount.m22563l();
        m22514a(m22511b("googleSignInAccount", l), googleSignInAccount.m22560o());
        m22514a(m22511b("googleSignInOptions", l), googleSignInOptions.m22539i());
    }

    /* renamed from: a */
    private final void m22514a(String str, String str2) {
        this.f20767c.lock();
        try {
            this.f20768d.edit().putString(str, str2).apply();
        } finally {
            this.f20767c.unlock();
        }
    }

    @KeepForSdk
    @Nullable
    /* renamed from: a */
    public GoogleSignInAccount m22518a() {
        return m22515a(m22509c("defaultGoogleSignInAccount"));
    }

    @VisibleForTesting
    @Nullable
    /* renamed from: a */
    private final GoogleSignInAccount m22515a(String str) {
        String c;
        if (TextUtils.isEmpty(str) || (c = m22509c(m22511b("googleSignInAccount", str))) == null) {
            return null;
        }
        try {
            return GoogleSignInAccount.m22576a(c);
        } catch (JSONException unused) {
            return null;
        }
    }

    @KeepForSdk
    @Nullable
    /* renamed from: b */
    public GoogleSignInOptions m22513b() {
        return m22512b(m22509c("defaultGoogleSignInAccount"));
    }

    @VisibleForTesting
    @Nullable
    /* renamed from: b */
    private final GoogleSignInOptions m22512b(String str) {
        String c;
        if (TextUtils.isEmpty(str) || (c = m22509c(m22511b("googleSignInOptions", str))) == null) {
            return null;
        }
        try {
            return GoogleSignInOptions.m22556a(c);
        } catch (JSONException unused) {
            return null;
        }
    }

    @KeepForSdk
    @Nullable
    /* renamed from: c */
    public String m22510c() {
        return m22509c("refreshToken");
    }

    @Nullable
    /* renamed from: c */
    private final String m22509c(String str) {
        this.f20767c.lock();
        try {
            return this.f20768d.getString(str, null);
        } finally {
            this.f20767c.unlock();
        }
    }

    /* renamed from: d */
    public final void m22508d() {
        String c = m22509c("defaultGoogleSignInAccount");
        m22507d("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(c)) {
            m22507d(m22511b("googleSignInAccount", c));
            m22507d(m22511b("googleSignInOptions", c));
        }
    }

    /* renamed from: d */
    private final void m22507d(String str) {
        this.f20767c.lock();
        try {
            this.f20768d.edit().remove(str).apply();
        } finally {
            this.f20767c.unlock();
        }
    }

    @KeepForSdk
    /* renamed from: e */
    public void m22506e() {
        this.f20767c.lock();
        try {
            this.f20768d.edit().clear().apply();
        } finally {
            this.f20767c.unlock();
        }
    }

    /* renamed from: b */
    private static String m22511b(String str, String str2) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(":");
        sb.append(str2);
        return sb.toString();
    }
}
