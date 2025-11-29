package com.google.zxing.p233d.p234a.p235a.p236a;

import com.google.zxing.common.BitArray;

/* renamed from: com.google.zxing.d.a.a.a.h */
/* loaded from: classes.dex */
abstract class AI01decoder extends AbstractExpandedDecoder {

    /* renamed from: a */
    static final int f23969a = 40;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AI01decoder(BitArray aVar) {
        super(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final void m12993b(StringBuilder sb, int i) {
        sb.append("(01)");
        int length = sb.length();
        sb.append('9');
        m12994a(sb, i, length);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m12994a(StringBuilder sb, int i, int i2) {
        for (int i3 = 0; i3 < 4; i3++) {
            int a = m12987c().m12957a((i3 * 10) + i, 10);
            if (a / 100 == 0) {
                sb.append('0');
            }
            if (a / 10 == 0) {
                sb.append('0');
            }
            sb.append(a);
        }
        m12995a(sb, i2);
    }

    /* renamed from: a */
    private static void m12995a(StringBuilder sb, int i) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < 13; i4++) {
            int charAt = sb.charAt(i4 + i) - '0';
            if ((i4 & 1) == 0) {
                charAt *= 3;
            }
            i3 += charAt;
        }
        int i5 = 10 - (i3 % 10);
        if (i5 != 10) {
            i2 = i5;
        }
        sb.append(i2);
    }
}
