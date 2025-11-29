package com.google.android.gms.common.internal;

import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* renamed from: com.google.android.gms.common.internal.n */
/* loaded from: classes.dex */
public final class C2877n {

    /* renamed from: a */
    private static final int f19581a = 15;

    /* renamed from: b */
    private static final String f19582b = null;

    /* renamed from: c */
    private final String f19583c;

    /* renamed from: d */
    private final String f19584d;

    public C2877n(String str, String str2) {
        C2793aa.m19049a(str, (Object) "log tag cannot be null");
        C2793aa.m19040b(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.f19583c = str;
        if (str2 == null || str2.length() <= 0) {
            this.f19584d = null;
        } else {
            this.f19584d = str2;
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public final boolean m18858a() {
        return false;
    }

    public C2877n(String str) {
        this(str, null);
    }

    @KeepForSdk
    /* renamed from: a */
    public final boolean m18857a(int i) {
        return Log.isLoggable(this.f19583c, i);
    }

    @KeepForSdk
    /* renamed from: a */
    public final void m18855a(String str, String str2) {
        if (m18857a(3)) {
            Log.d(str, m18856a(str2));
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public final void m18854a(String str, String str2, Throwable th) {
        if (m18857a(3)) {
            Log.d(str, m18856a(str2), th);
        }
    }

    @KeepForSdk
    /* renamed from: b */
    public final void m18851b(String str, String str2) {
        if (m18857a(2)) {
            Log.v(str, m18856a(str2));
        }
    }

    @KeepForSdk
    /* renamed from: b */
    public final void m18850b(String str, String str2, Throwable th) {
        if (m18857a(2)) {
            Log.v(str, m18856a(str2), th);
        }
    }

    @KeepForSdk
    /* renamed from: c */
    public final void m18848c(String str, String str2) {
        if (m18857a(4)) {
            Log.i(str, m18856a(str2));
        }
    }

    @KeepForSdk
    /* renamed from: c */
    public final void m18847c(String str, String str2, Throwable th) {
        if (m18857a(4)) {
            Log.i(str, m18856a(str2), th);
        }
    }

    @KeepForSdk
    /* renamed from: d */
    public final void m18846d(String str, String str2) {
        if (m18857a(5)) {
            Log.w(str, m18856a(str2));
        }
    }

    @KeepForSdk
    /* renamed from: d */
    public final void m18845d(String str, String str2, Throwable th) {
        if (m18857a(5)) {
            Log.w(str, m18856a(str2), th);
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public final void m18853a(String str, String str2, Object... objArr) {
        if (m18857a(5)) {
            Log.w(this.f19583c, m18852a(str2, objArr));
        }
    }

    @KeepForSdk
    /* renamed from: e */
    public final void m18844e(String str, String str2) {
        if (m18857a(6)) {
            Log.e(str, m18856a(str2));
        }
    }

    @KeepForSdk
    /* renamed from: e */
    public final void m18843e(String str, String str2, Throwable th) {
        if (m18857a(6)) {
            Log.e(str, m18856a(str2), th);
        }
    }

    @KeepForSdk
    /* renamed from: b */
    public final void m18849b(String str, String str2, Object... objArr) {
        if (m18857a(6)) {
            Log.e(str, m18852a(str2, objArr));
        }
    }

    @KeepForSdk
    /* renamed from: f */
    public final void m18841f(String str, String str2, Throwable th) {
        if (m18857a(7)) {
            Log.e(str, m18856a(str2), th);
            Log.wtf(str, m18856a(str2), th);
        }
    }

    @KeepForSdk
    /* renamed from: f */
    public final void m18842f(String str, String str2) {
        if (m18858a()) {
            String valueOf = String.valueOf(str);
            String valueOf2 = String.valueOf(" PII_LOG");
            Log.i(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf), m18856a(str2));
        }
    }

    @KeepForSdk
    /* renamed from: g */
    public final void m18840g(String str, String str2, Throwable th) {
        if (m18858a()) {
            String valueOf = String.valueOf(str);
            String valueOf2 = String.valueOf(" PII_LOG");
            Log.i(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf), m18856a(str2), th);
        }
    }

    /* renamed from: a */
    private final String m18856a(String str) {
        String str2 = this.f19584d;
        return str2 == null ? str : str2.concat(str);
    }

    /* renamed from: a */
    private final String m18852a(String str, Object... objArr) {
        String format = String.format(str, objArr);
        String str2 = this.f19584d;
        return str2 == null ? format : str2.concat(format);
    }
}
