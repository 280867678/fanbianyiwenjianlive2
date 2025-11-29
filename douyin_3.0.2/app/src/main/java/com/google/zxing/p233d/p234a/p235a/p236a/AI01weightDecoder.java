package com.google.zxing.p233d.p234a.p235a.p236a;

import com.google.android.exoplayer2.extractor.p165b.DefaultOggSeeker;
import com.google.zxing.common.BitArray;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.d.a.a.a.i */
/* loaded from: classes.dex */
public abstract class AI01weightDecoder extends AI01decoder {
    /* renamed from: a */
    protected abstract int mo12992a(int i);

    /* renamed from: a */
    protected abstract void mo12991a(StringBuilder sb, int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    public AI01weightDecoder(BitArray aVar) {
        super(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final void m12990b(StringBuilder sb, int i, int i2) {
        int a = m12987c().m12957a(i, i2);
        mo12991a(sb, a);
        int a2 = mo12992a(a);
        int i3 = DefaultOggSeeker.f13855b;
        for (int i4 = 0; i4 < 5; i4++) {
            if (a2 / i3 == 0) {
                sb.append('0');
            }
            i3 /= 10;
        }
        sb.append(a2);
    }
}
