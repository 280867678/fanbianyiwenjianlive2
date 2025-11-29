package com.huawei.p290a.p291a.p292a.p293a.p296c;

import android.annotation.SuppressLint;
import android.os.Build;

/* renamed from: com.huawei.a.a.a.a.c.d */
/* loaded from: classes.dex */
public class C3159d {

    /* renamed from: a */
    private static final String f15203a = "d";

    /* renamed from: b */
    private byte[] f15204b = null;

    private C3159d() {
    }

    /* renamed from: a */
    public static C3159d m9545a(String str, String str2, String str3, String str4) {
        C3159d dVar = new C3159d();
        dVar.m9543b(str, str2, str3, str4);
        return dVar;
    }

    /* renamed from: a */
    public static C3159d m9544a(String str, String str2, String str3, byte[] bArr) {
        C3159d dVar = new C3159d();
        dVar.m9542b(str, str2, str3, bArr);
        return dVar;
    }

    /* renamed from: b */
    private void m9543b(String str, String str2, String str3, String str4) {
        m9542b(str, str2, str3, C3158c.m9548a(str4));
    }

    /* renamed from: a */
    public byte[] m9546a() {
        return (byte[]) this.f15204b.clone();
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    private void m9542b(String str, String str2, String str3, byte[] bArr) {
        if (Build.VERSION.SDK_INT < 26) {
            C3161f.m9538a(f15203a, "initRootKey: sha1");
            this.f15204b = C3156a.m9551a(str, str2, str3, bArr, false);
            return;
        }
        C3161f.m9538a(f15203a, "initRootKey: sha256");
        this.f15204b = C3156a.m9551a(str, str2, str3, bArr, true);
    }
}
