package com.google.zxing.p253d.p254a.p255a.p256a;

import com.google.android.exoplayer2.extractor.p185b.DefaultOggSeeker;
import com.google.zxing.common.BitArray;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.d.a.a.a.i */
/* loaded from: classes2.dex */
public abstract class AI01weightDecoder extends AI01decoder {
    /* renamed from: a */
    protected abstract int mo15577a(int i);

    /* renamed from: a */
    protected abstract void mo15576a(StringBuilder sb, int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    public AI01weightDecoder(BitArray aVar) {
        super(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final void m15575b(StringBuilder sb, int i, int i2) {
        int a = m15572c().m15542a(i, i2);
        mo15576a(sb, a);
        int a2 = mo15577a(a);
        int i3 = DefaultOggSeeker.f15881b;
        for (int i4 = 0; i4 < 5; i4++) {
            if (a2 / i3 == 0) {
                sb.append('0');
            }
            i3 /= 10;
        }
        sb.append(a2);
    }
}
