package com.google.zxing.aztec.p222b;

import com.google.zxing.common.C7057a;
import kotlin.text.C19749ac;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.aztec.b.b */
/* loaded from: classes4.dex */
public final class C7010b extends AbstractC7016g {

    /* renamed from: b */
    private final short f23052b;

    /* renamed from: c */
    private final short f23053c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7010b(AbstractC7016g gVar, int i, int i2) {
        super(gVar);
        this.f23052b = (short) i;
        this.f23053c = (short) i2;
    }

    @Override // com.google.zxing.aztec.p222b.AbstractC7016g
    /* renamed from: a */
    public void mo47018a(C7057a aVar, byte[] bArr) {
        int i = 0;
        while (true) {
            short s = this.f23053c;
            if (i < s) {
                if (i == 0 || (i == 31 && s <= 62)) {
                    aVar.m46813c(31, 5);
                    short s2 = this.f23053c;
                    if (s2 > 62) {
                        aVar.m46813c(s2 - 31, 16);
                    } else if (i == 0) {
                        aVar.m46813c(Math.min((int) s2, 31), 5);
                    } else {
                        aVar.m46813c(s2 - 31, 5);
                    }
                }
                aVar.m46813c(bArr[this.f23052b + i], 8);
                i++;
            } else {
                return;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("<");
        sb.append((int) this.f23052b);
        sb.append("::");
        sb.append((this.f23052b + this.f23053c) - 1);
        sb.append(C19749ac.f60355e);
        return sb.toString();
    }
}
