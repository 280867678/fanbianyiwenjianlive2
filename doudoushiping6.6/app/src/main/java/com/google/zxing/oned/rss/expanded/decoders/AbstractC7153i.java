package com.google.zxing.oned.rss.expanded.decoders;

import com.google.android.exoplayer2.extractor.p200d.C6115a;
import com.google.zxing.common.C7057a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.oned.rss.expanded.decoders.i */
/* loaded from: classes4.dex */
public abstract class AbstractC7153i extends AbstractC7152h {
    /* renamed from: a */
    protected abstract int mo46422a(int i);

    /* renamed from: a */
    protected abstract void mo46421a(StringBuilder sb, int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC7153i(C7057a aVar) {
        super(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final void m46420b(StringBuilder sb, int i, int i2) {
        int a = m46417c().m46397a(i, i2);
        mo46421a(sb, a);
        int a2 = mo46422a(a);
        int i3 = C6115a.f18327b;
        for (int i4 = 0; i4 < 5; i4++) {
            if (a2 / i3 == 0) {
                sb.append('0');
            }
            i3 /= 10;
        }
        sb.append(a2);
    }
}
