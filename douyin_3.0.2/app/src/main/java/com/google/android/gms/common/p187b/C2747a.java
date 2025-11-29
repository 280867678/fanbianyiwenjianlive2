package com.google.android.gms.common.p187b;

import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2877n;
import java.util.Locale;

@KeepForSdk
/* renamed from: com.google.android.gms.common.b.a */
/* loaded from: classes.dex */
public class C2747a {

    /* renamed from: a */
    private final String f19266a;

    /* renamed from: b */
    private final String f19267b;

    /* renamed from: c */
    private final C2877n f19268c;

    /* renamed from: d */
    private final int f19269d;

    /* JADX WARN: Illegal instructions before constructor call */
    @com.google.android.gms.common.annotation.KeepForSdk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C2747a(java.lang.String r7, java.lang.String... r8) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.p187b.C2747a.<init>(java.lang.String, java.lang.String[]):void");
    }

    private C2747a(String str, String str2) {
        this.f19267b = str2;
        this.f19266a = str;
        this.f19268c = new C2877n(str);
        int i = 2;
        while (7 >= i && !Log.isLoggable(this.f19266a, i)) {
            i++;
        }
        this.f19269d = i;
    }

    @KeepForSdk
    /* renamed from: a */
    public boolean m19311a(int i) {
        return this.f19269d <= i;
    }

    @KeepForSdk
    /* renamed from: a */
    public void m19309a(String str, @Nullable Object... objArr) {
        if (m19311a(2)) {
            Log.v(this.f19266a, m19302f(str, objArr));
        }
    }

    @KeepForSdk
    /* renamed from: b */
    public void m19306b(String str, @Nullable Object... objArr) {
        if (m19311a(3)) {
            Log.d(this.f19266a, m19302f(str, objArr));
        }
    }

    @KeepForSdk
    /* renamed from: c */
    public void m19305c(String str, @Nullable Object... objArr) {
        Log.i(this.f19266a, m19302f(str, objArr));
    }

    @KeepForSdk
    /* renamed from: d */
    public void m19304d(String str, @Nullable Object... objArr) {
        Log.w(this.f19266a, m19302f(str, objArr));
    }

    @KeepForSdk
    /* renamed from: e */
    public void m19303e(String str, @Nullable Object... objArr) {
        Log.e(this.f19266a, m19302f(str, objArr));
    }

    @KeepForSdk
    /* renamed from: a */
    public void m19310a(String str, Throwable th, @Nullable Object... objArr) {
        Log.e(this.f19266a, m19302f(str, objArr), th);
    }

    @KeepForSdk
    /* renamed from: b */
    public void m19307b(String str, Throwable th, @Nullable Object... objArr) {
        Log.wtf(this.f19266a, m19302f(str, objArr), th);
    }

    @KeepForSdk
    /* renamed from: a */
    public void m19308a(Throwable th) {
        Log.wtf(this.f19266a, th);
    }

    /* renamed from: f */
    private final String m19302f(String str, @Nullable Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        return this.f19267b.concat(str);
    }
}
