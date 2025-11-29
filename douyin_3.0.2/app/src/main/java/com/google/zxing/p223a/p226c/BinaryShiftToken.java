package com.google.zxing.p223a.p226c;

import com.google.zxing.common.BitArray;
import kotlin.text.Typography;

/* renamed from: com.google.zxing.a.c.b */
/* loaded from: classes.dex */
final class BinaryShiftToken extends Token {

    /* renamed from: b */
    private final short f23669b;

    /* renamed from: c */
    private final short f23670c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BinaryShiftToken(Token gVar, int i, int i2) {
        super(gVar);
        this.f23669b = (short) i;
        this.f23670c = (short) i2;
    }

    @Override // com.google.zxing.p223a.p226c.Token
    /* renamed from: a */
    public void mo13340a(BitArray aVar, byte[] bArr) {
        int i = 0;
        while (true) {
            short s = this.f23670c;
            if (i < s) {
                if (i == 0 || (i == 31 && s <= 62)) {
                    aVar.m13124c(31, 5);
                    short s2 = this.f23670c;
                    if (s2 > 62) {
                        aVar.m13124c(s2 - 31, 16);
                    } else if (i == 0) {
                        aVar.m13124c(Math.min((int) s2, 31), 5);
                    } else {
                        aVar.m13124c(s2 - 31, 5);
                    }
                }
                aVar.m13124c(bArr[this.f23669b + i], 8);
                i++;
            } else {
                return;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("<");
        sb.append((int) this.f23669b);
        sb.append("::");
        sb.append((this.f23669b + this.f23670c) - 1);
        sb.append(Typography.greater);
        return sb.toString();
    }
}
