package com.google.android.gms.common.m;

import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.n;
import java.util.Locale;

@KeepForSdk
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final String f6054a;

    /* renamed from: b  reason: collision with root package name */
    private final String f6055b;

    /* renamed from: c  reason: collision with root package name */
    private final n f6056c;

    /* renamed from: d  reason: collision with root package name */
    private final int f6057d;

    /* JADX WARN: Illegal instructions before constructor call */
    @com.google.android.gms.common.annotation.KeepForSdk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public a(java.lang.String r7, java.lang.String... r8) {
        /*
            r6 = this;
            int r0 = r8.length
            if (r0 != 0) goto L_0x0006
            java.lang.String r8 = ""
            goto L_0x0036
        L_0x0006:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 91
            r0.append(r1)
            int r1 = r8.length
            r2 = 0
        L_0x0012:
            if (r2 >= r1) goto L_0x0028
            r3 = r8[r2]
            int r4 = r0.length()
            r5 = 1
            if (r4 <= r5) goto L_0x0022
            java.lang.String r4 = ","
            r0.append(r4)
        L_0x0022:
            r0.append(r3)
            int r2 = r2 + 1
            goto L_0x0012
        L_0x0028:
            r8 = 93
            r0.append(r8)
            r8 = 32
            r0.append(r8)
            java.lang.String r8 = r0.toString()
        L_0x0036:
            r6.<init>(r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.m.a.<init>(java.lang.String, java.lang.String[]):void");
    }

    private final String f(String str, @Nullable Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        return this.f6055b.concat(str);
    }

    @KeepForSdk
    public boolean a(int i) {
        return this.f6057d <= i;
    }

    @KeepForSdk
    public void b(String str, @Nullable Object... objArr) {
        Log.e(this.f6054a, f(str, objArr));
    }

    @KeepForSdk
    public void c(String str, @Nullable Object... objArr) {
        Log.i(this.f6054a, f(str, objArr));
    }

    @KeepForSdk
    public void d(String str, @Nullable Object... objArr) {
        if (a(2)) {
            Log.v(this.f6054a, f(str, objArr));
        }
    }

    @KeepForSdk
    public void e(String str, @Nullable Object... objArr) {
        Log.w(this.f6054a, f(str, objArr));
    }

    @KeepForSdk
    public void a(String str, @Nullable Object... objArr) {
        if (a(3)) {
            Log.d(this.f6054a, f(str, objArr));
        }
    }

    @KeepForSdk
    public void b(String str, Throwable th, @Nullable Object... objArr) {
        Log.wtf(this.f6054a, f(str, objArr), th);
    }

    @KeepForSdk
    public void a(String str, Throwable th, @Nullable Object... objArr) {
        Log.e(this.f6054a, f(str, objArr), th);
    }

    @KeepForSdk
    public void a(Throwable th) {
        Log.wtf(this.f6054a, th);
    }

    private a(String str, String str2) {
        this.f6055b = str2;
        this.f6054a = str;
        this.f6056c = new n(str);
        int i = 2;
        while (7 >= i && !Log.isLoggable(this.f6054a, i)) {
            i++;
        }
        this.f6057d = i;
    }
}
