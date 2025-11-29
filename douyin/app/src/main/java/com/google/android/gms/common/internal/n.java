package com.google.android.gms.common.internal;

import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* loaded from: classes.dex */
public final class n {

    /* renamed from: c  reason: collision with root package name */
    private static final int f6026c = 15;

    /* renamed from: d  reason: collision with root package name */
    private static final String f6027d = null;

    /* renamed from: a  reason: collision with root package name */
    private final String f6028a;

    /* renamed from: b  reason: collision with root package name */
    private final String f6029b;

    public n(String str, String str2) {
        a0.a(str, (Object) "log tag cannot be null");
        a0.a(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.f6028a = str;
        if (str2 == null || str2.length() <= 0) {
            this.f6029b = null;
        } else {
            this.f6029b = str2;
        }
    }

    @KeepForSdk
    public final boolean a() {
        return false;
    }

    @KeepForSdk
    public final boolean a(int i) {
        return Log.isLoggable(this.f6028a, i);
    }

    @KeepForSdk
    public final void b(String str, String str2, Object... objArr) {
        if (a(5)) {
            Log.w(this.f6028a, a(str2, objArr));
        }
    }

    @KeepForSdk
    public final void c(String str, String str2) {
        if (a(4)) {
            Log.i(str, a(str2));
        }
    }

    @KeepForSdk
    public final void d(String str, String str2) {
        if (a()) {
            String valueOf = String.valueOf(str);
            Log.i(" PII_LOG".length() != 0 ? valueOf.concat(" PII_LOG") : new String(valueOf), a(str2));
        }
    }

    @KeepForSdk
    public final void e(String str, String str2) {
        if (a(2)) {
            Log.v(str, a(str2));
        }
    }

    @KeepForSdk
    public final void f(String str, String str2) {
        if (a(5)) {
            Log.w(str, a(str2));
        }
    }

    @KeepForSdk
    public final void g(String str, String str2, Throwable th) {
        if (a(7)) {
            Log.e(str, a(str2), th);
            Log.wtf(str, a(str2), th);
        }
    }

    @KeepForSdk
    public final void a(String str, String str2) {
        if (a(3)) {
            Log.d(str, a(str2));
        }
    }

    @KeepForSdk
    public final void b(String str, String str2) {
        if (a(6)) {
            Log.e(str, a(str2));
        }
    }

    @KeepForSdk
    public final void c(String str, String str2, Throwable th) {
        if (a(4)) {
            Log.i(str, a(str2), th);
        }
    }

    @KeepForSdk
    public final void d(String str, String str2, Throwable th) {
        if (a()) {
            String valueOf = String.valueOf(str);
            Log.i(" PII_LOG".length() != 0 ? valueOf.concat(" PII_LOG") : new String(valueOf), a(str2), th);
        }
    }

    @KeepForSdk
    public final void e(String str, String str2, Throwable th) {
        if (a(2)) {
            Log.v(str, a(str2), th);
        }
    }

    @KeepForSdk
    public final void f(String str, String str2, Throwable th) {
        if (a(5)) {
            Log.w(str, a(str2), th);
        }
    }

    @KeepForSdk
    public final void a(String str, String str2, Throwable th) {
        if (a(3)) {
            Log.d(str, a(str2), th);
        }
    }

    @KeepForSdk
    public final void b(String str, String str2, Throwable th) {
        if (a(6)) {
            Log.e(str, a(str2), th);
        }
    }

    @KeepForSdk
    public final void a(String str, String str2, Object... objArr) {
        if (a(6)) {
            Log.e(str, a(str2, objArr));
        }
    }

    private final String a(String str) {
        String str2 = this.f6029b;
        return str2 == null ? str : str2.concat(str);
    }

    public n(String str) {
        this(str, null);
    }

    private final String a(String str, Object... objArr) {
        String format = String.format(str, objArr);
        String str2 = this.f6029b;
        return str2 == null ? format : str2.concat(format);
    }
}
