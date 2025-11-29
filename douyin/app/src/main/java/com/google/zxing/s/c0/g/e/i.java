package com.google.zxing.s.c0.g.e;

import com.google.zxing.common.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AI01weightDecoder.java */
/* loaded from: classes2.dex */
public abstract class i extends h {
    /* JADX INFO: Access modifiers changed from: package-private */
    public i(a aVar) {
        super(aVar);
    }

    protected abstract int a(int i);

    protected abstract void b(StringBuilder sb, int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b(StringBuilder sb, int i, int i2) {
        int a2 = a().a(i, i2);
        b(sb, a2);
        int a3 = a(a2);
        int i3 = com.google.android.exoplayer2.e0.q.a.q;
        for (int i4 = 0; i4 < 5; i4++) {
            if (a3 / i3 == 0) {
                sb.append('0');
            }
            i3 /= 10;
        }
        sb.append(a3);
    }
}
