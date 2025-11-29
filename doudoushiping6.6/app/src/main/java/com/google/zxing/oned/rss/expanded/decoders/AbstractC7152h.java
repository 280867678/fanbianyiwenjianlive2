package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.common.C7057a;

/* renamed from: com.google.zxing.oned.rss.expanded.decoders.h */
/* loaded from: classes4.dex */
abstract class AbstractC7152h extends AbstractC7154j {

    /* renamed from: a */
    static final int f23562a = 40;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC7152h(C7057a aVar) {
        super(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final void m46423b(StringBuilder sb, int i) {
        sb.append("(01)");
        int length = sb.length();
        sb.append('9');
        m46424a(sb, i, length);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m46424a(StringBuilder sb, int i, int i2) {
        for (int i3 = 0; i3 < 4; i3++) {
            int a = m46417c().m46397a((i3 * 10) + i, 10);
            if (a / 100 == 0) {
                sb.append('0');
            }
            if (a / 10 == 0) {
                sb.append('0');
            }
            sb.append(a);
        }
        m46425a(sb, i2);
    }

    /* renamed from: a */
    private static void m46425a(StringBuilder sb, int i) {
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
