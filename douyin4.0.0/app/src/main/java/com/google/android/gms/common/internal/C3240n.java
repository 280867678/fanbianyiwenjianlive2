package com.google.android.gms.common.internal;

import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* renamed from: com.google.android.gms.common.internal.n */
/* loaded from: classes.dex */
public final class C3240n {

    /* renamed from: a */
    private static final int f21607a = 15;

    /* renamed from: b */
    private static final String f21608b = null;

    /* renamed from: c */
    private final String f21609c;

    /* renamed from: d */
    private final String f21610d;

    public C3240n(String str, String str2) {
        C3156aa.m21634a(str, (Object) "log tag cannot be null");
        C3156aa.m21625b(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.f21609c = str;
        if (str2 == null || str2.length() <= 0) {
            this.f21610d = null;
        } else {
            this.f21610d = str2;
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public final boolean m21443a() {
        return false;
    }

    public C3240n(String str) {
        this(str, null);
    }

    @KeepForSdk
    /* renamed from: a */
    public final boolean m21442a(int i) {
        return Log.isLoggable(this.f21609c, i);
    }

    @KeepForSdk
    /* renamed from: a */
    public final void m21440a(String str, String str2) {
        if (m21442a(3)) {
            Log.d(str, m21441a(str2));
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public final void m21439a(String str, String str2, Throwable th) {
        if (m21442a(3)) {
            Log.d(str, m21441a(str2), th);
        }
    }

    @KeepForSdk
    /* renamed from: b */
    public final void m21436b(String str, String str2) {
        if (m21442a(2)) {
            Log.v(str, m21441a(str2));
        }
    }

    @KeepForSdk
    /* renamed from: b */
    public final void m21435b(String str, String str2, Throwable th) {
        if (m21442a(2)) {
            Log.v(str, m21441a(str2), th);
        }
    }

    @KeepForSdk
    /* renamed from: c */
    public final void m21433c(String str, String str2) {
        if (m21442a(4)) {
            Log.i(str, m21441a(str2));
        }
    }

    @KeepForSdk
    /* renamed from: c */
    public final void m21432c(String str, String str2, Throwable th) {
        if (m21442a(4)) {
            Log.i(str, m21441a(str2), th);
        }
    }

    @KeepForSdk
    /* renamed from: d */
    public final void m21431d(String str, String str2) {
        if (m21442a(5)) {
            Log.w(str, m21441a(str2));
        }
    }

    @KeepForSdk
    /* renamed from: d */
    public final void m21430d(String str, String str2, Throwable th) {
        if (m21442a(5)) {
            Log.w(str, m21441a(str2), th);
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public final void m21438a(String str, String str2, Object... objArr) {
        if (m21442a(5)) {
            Log.w(this.f21609c, m21437a(str2, objArr));
        }
    }

    @KeepForSdk
    /* renamed from: e */
    public final void m21429e(String str, String str2) {
        if (m21442a(6)) {
            Log.e(str, m21441a(str2));
        }
    }

    @KeepForSdk
    /* renamed from: e */
    public final void m21428e(String str, String str2, Throwable th) {
        if (m21442a(6)) {
            Log.e(str, m21441a(str2), th);
        }
    }

    @KeepForSdk
    /* renamed from: b */
    public final void m21434b(String str, String str2, Object... objArr) {
        if (m21442a(6)) {
            Log.e(str, m21437a(str2, objArr));
        }
    }

    @KeepForSdk
    /* renamed from: f */
    public final void m21426f(String str, String str2, Throwable th) {
        if (m21442a(7)) {
            Log.e(str, m21441a(str2), th);
            Log.wtf(str, m21441a(str2), th);
        }
    }

    @KeepForSdk
    /* renamed from: f */
    public final void m21427f(String str, String str2) {
        if (m21443a()) {
            String valueOf = String.valueOf(str);
            String valueOf2 = String.valueOf(" PII_LOG");
            Log.i(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf), m21441a(str2));
        }
    }

    @KeepForSdk
    /* renamed from: g */
    public final void m21425g(String str, String str2, Throwable th) {
        if (m21443a()) {
            String valueOf = String.valueOf(str);
            String valueOf2 = String.valueOf(" PII_LOG");
            Log.i(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf), m21441a(str2), th);
        }
    }

    /* renamed from: a */
    private final String m21441a(String str) {
        String str2 = this.f21610d;
        return str2 == null ? str : str2.concat(str);
    }

    /* renamed from: a */
    private final String m21437a(String str, Object... objArr) {
        String format = String.format(str, objArr);
        String str2 = this.f21610d;
        return str2 == null ? format : str2.concat(format);
    }
}
