package com.google.zxing.p243a.p246c;

import com.google.zxing.common.BitArray;
import kotlin.text.Typography;

/* renamed from: com.google.zxing.a.c.b */
/* loaded from: classes2.dex */
final class BinaryShiftToken extends Token {

    /* renamed from: b */
    private final short f25695b;

    /* renamed from: c */
    private final short f25696c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BinaryShiftToken(Token gVar, int i, int i2) {
        super(gVar);
        this.f25695b = (short) i;
        this.f25696c = (short) i2;
    }

    @Override // com.google.zxing.p243a.p246c.Token
    /* renamed from: a */
    public void mo15925a(BitArray aVar, byte[] bArr) {
        int i = 0;
        while (true) {
            short s = this.f25696c;
            if (i < s) {
                if (i == 0 || (i == 31 && s <= 62)) {
                    aVar.m15709c(31, 5);
                    short s2 = this.f25696c;
                    if (s2 > 62) {
                        aVar.m15709c(s2 - 31, 16);
                    } else if (i == 0) {
                        aVar.m15709c(Math.min((int) s2, 31), 5);
                    } else {
                        aVar.m15709c(s2 - 31, 5);
                    }
                }
                aVar.m15709c(bArr[this.f25695b + i], 8);
                i++;
            } else {
                return;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("<");
        sb.append((int) this.f25695b);
        sb.append("::");
        sb.append((this.f25695b + this.f25696c) - 1);
        sb.append(Typography.greater);
        return sb.toString();
    }
}
