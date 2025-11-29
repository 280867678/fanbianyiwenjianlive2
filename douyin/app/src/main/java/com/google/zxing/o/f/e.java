package com.google.zxing.o.f;

import com.google.zxing.common.a;
import kotlin.text.Typography;

/* compiled from: SimpleToken.java */
/* loaded from: classes.dex */
final class e extends g {

    /* renamed from: c  reason: collision with root package name */
    private final short f7449c;

    /* renamed from: d  reason: collision with root package name */
    private final short f7450d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(g gVar, int i, int i2) {
        super(gVar);
        this.f7449c = (short) i;
        this.f7450d = (short) i2;
    }

    @Override // com.google.zxing.o.f.g
    void a(a aVar, byte[] bArr) {
        aVar.a(this.f7449c, this.f7450d);
    }

    public String toString() {
        short s = this.f7449c;
        short s2 = this.f7450d;
        int i = (s & ((1 << s2) - 1)) | (1 << s2);
        return "<" + Integer.toBinaryString(i | (1 << this.f7450d)).substring(1) + Typography.greater;
    }
}
