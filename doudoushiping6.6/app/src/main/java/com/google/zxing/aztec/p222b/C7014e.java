package com.google.zxing.aztec.p222b;

import com.google.zxing.common.C7057a;
import kotlin.text.C19749ac;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.aztec.b.e */
/* loaded from: classes4.dex */
public final class C7014e extends AbstractC7016g {

    /* renamed from: b */
    private final short f23070b;

    /* renamed from: c */
    private final short f23071c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7014e(AbstractC7016g gVar, int i, int i2) {
        super(gVar);
        this.f23070b = (short) i;
        this.f23071c = (short) i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.zxing.aztec.p222b.AbstractC7016g
    /* renamed from: a */
    public void mo47018a(C7057a aVar, byte[] bArr) {
        aVar.m46813c(this.f23070b, this.f23071c);
    }

    public String toString() {
        short s = this.f23070b;
        short s2 = this.f23071c;
        int i = (s & ((1 << s2) - 1)) | (1 << s2);
        return "<" + Integer.toBinaryString(i | (1 << this.f23071c)).substring(1) + C19749ac.f60355e;
    }
}
