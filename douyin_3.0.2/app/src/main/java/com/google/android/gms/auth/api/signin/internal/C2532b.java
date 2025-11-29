package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import org.json.JSONException;

/* renamed from: com.google.android.gms.auth.api.signin.internal.b */
/* loaded from: classes.dex */
public class C2532b {

    /* renamed from: a */
    private static final Lock f18739a = new ReentrantLock();
    @GuardedBy("sLk")

    /* renamed from: b */
    private static C2532b f18740b;

    /* renamed from: c */
    private final Lock f18741c = new ReentrantLock();
    @GuardedBy("mLk")

    /* renamed from: d */
    private final SharedPreferences f18742d;

    @KeepForSdk
    /* renamed from: a */
    public static C2532b m19932a(Context context) {
        C2793aa.m19050a(context);
        f18739a.lock();
        try {
            if (f18740b == null) {
                f18740b = new C2532b(context.getApplicationContext());
            }
            return f18740b;
        } finally {
            f18739a.unlock();
        }
    }

    @VisibleForTesting
    private C2532b(Context context) {
        this.f18742d = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    @KeepForSdk
    /* renamed from: a */
    public void m19931a(GoogleSignInAccount googleSignInAccount, GoogleSignInOptions googleSignInOptions) {
        C2793aa.m19050a(googleSignInAccount);
        C2793aa.m19050a(googleSignInOptions);
        m19929a("defaultGoogleSignInAccount", googleSignInAccount.m19978l());
        C2793aa.m19050a(googleSignInAccount);
        C2793aa.m19050a(googleSignInOptions);
        String l = googleSignInAccount.m19978l();
        m19929a(m19926b("googleSignInAccount", l), googleSignInAccount.m19975o());
        m19929a(m19926b("googleSignInOptions", l), googleSignInOptions.m19954i());
    }

    /* renamed from: a */
    private final void m19929a(String str, String str2) {
        this.f18741c.lock();
        try {
            this.f18742d.edit().putString(str, str2).apply();
        } finally {
            this.f18741c.unlock();
        }
    }

    @KeepForSdk
    @Nullable
    /* renamed from: a */
    public GoogleSignInAccount m19933a() {
        return m19930a(m19924c("defaultGoogleSignInAccount"));
    }

    @VisibleForTesting
    @Nullable
    /* renamed from: a */
    private final GoogleSignInAccount m19930a(String str) {
        String c;
        if (TextUtils.isEmpty(str) || (c = m19924c(m19926b("googleSignInAccount", str))) == null) {
            return null;
        }
        try {
            return GoogleSignInAccount.m19991a(c);
        } catch (JSONException unused) {
            return null;
        }
    }

    @KeepForSdk
    @Nullable
    /* renamed from: b */
    public GoogleSignInOptions m19928b() {
        return m19927b(m19924c("defaultGoogleSignInAccount"));
    }

    @VisibleForTesting
    @Nullable
    /* renamed from: b */
    private final GoogleSignInOptions m19927b(String str) {
        String c;
        if (TextUtils.isEmpty(str) || (c = m19924c(m19926b("googleSignInOptions", str))) == null) {
            return null;
        }
        try {
            return GoogleSignInOptions.m19971a(c);
        } catch (JSONException unused) {
            return null;
        }
    }

    @KeepForSdk
    @Nullable
    /* renamed from: c */
    public String m19925c() {
        return m19924c("refreshToken");
    }

    @Nullable
    /* renamed from: c */
    private final String m19924c(String str) {
        this.f18741c.lock();
        try {
            return this.f18742d.getString(str, null);
        } finally {
            this.f18741c.unlock();
        }
    }

    /* renamed from: d */
    public final void m19923d() {
        String c = m19924c("defaultGoogleSignInAccount");
        m19922d("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(c)) {
            m19922d(m19926b("googleSignInAccount", c));
            m19922d(m19926b("googleSignInOptions", c));
        }
    }

    /* renamed from: d */
    private final void m19922d(String str) {
        this.f18741c.lock();
        try {
            this.f18742d.edit().remove(str).apply();
        } finally {
            this.f18741c.unlock();
        }
    }

    @KeepForSdk
    /* renamed from: e */
    public void m19921e() {
        this.f18741c.lock();
        try {
            this.f18742d.edit().clear().apply();
        } finally {
            this.f18741c.unlock();
        }
    }

    /* renamed from: b */
    private static String m19926b(String str, String str2) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(":");
        sb.append(str2);
        return sb.toString();
    }
}
