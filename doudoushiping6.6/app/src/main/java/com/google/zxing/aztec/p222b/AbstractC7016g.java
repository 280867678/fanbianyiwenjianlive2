package com.google.zxing.aztec.p222b;

import com.google.zxing.common.C7057a;

/* renamed from: com.google.zxing.aztec.b.g */
/* loaded from: classes4.dex */
abstract class AbstractC7016g {

    /* renamed from: a */
    static final AbstractC7016g f23077a = new C7014e(null, 0, 0);

    /* renamed from: b */
    private final AbstractC7016g f23078b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo47018a(C7057a aVar, byte[] bArr);

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC7016g(AbstractC7016g gVar) {
        this.f23078b = gVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final AbstractC7016g m47020a() {
        return this.f23078b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final AbstractC7016g m47019a(int i, int i2) {
        return new C7014e(this, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final AbstractC7016g m47017b(int i, int i2) {
        return new C7010b(this, i, i2);
    }
}
