package com.google.zxing.qrcode.decoder;

import com.google.zxing.C7108l;

/* renamed from: com.google.zxing.qrcode.decoder.f */
/* loaded from: classes4.dex */
public final class C7221f {

    /* renamed from: a */
    private final boolean f23818a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7221f(boolean z) {
        this.f23818a = z;
    }

    /* renamed from: a */
    public boolean m46040a() {
        return this.f23818a;
    }

    /* renamed from: a */
    public void m46039a(C7108l[] lVarArr) {
        if (this.f23818a && lVarArr != null && lVarArr.length >= 3) {
            C7108l lVar = lVarArr[0];
            lVarArr[0] = lVarArr[2];
            lVarArr[2] = lVar;
        }
    }
}
