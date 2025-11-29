package com.google.zxing.oned.rss.expanded.decoders;

import com.google.android.exoplayer2.extractor.p200d.C6115a;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.C7057a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.oned.rss.expanded.decoders.e */
/* loaded from: classes4.dex */
public final class C7149e extends AbstractC7153i {

    /* renamed from: b */
    private static final int f23554b = 8;

    /* renamed from: c */
    private static final int f23555c = 20;

    /* renamed from: d */
    private static final int f23556d = 16;

    /* renamed from: e */
    private final String f23557e;

    /* renamed from: f */
    private final String f23558f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7149e(C7057a aVar, String str, String str2) {
        super(aVar);
        this.f23557e = str2;
        this.f23558f = str;
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.AbstractC7154j
    /* renamed from: a */
    public String mo46416a() throws NotFoundException {
        if (m46418b().m46826a() == 84) {
            StringBuilder sb = new StringBuilder();
            m46423b(sb, 8);
            m46420b(sb, 48, 20);
            m46426c(sb, 68);
            return sb.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: c */
    private void m46426c(StringBuilder sb, int i) {
        int a = m46417c().m46397a(i, 16);
        if (a != 38400) {
            sb.append('(');
            sb.append(this.f23557e);
            sb.append(')');
            int i2 = a % 32;
            int i3 = a / 32;
            int i4 = (i3 % 12) + 1;
            int i5 = i3 / 12;
            if (i5 / 10 == 0) {
                sb.append('0');
            }
            sb.append(i5);
            if (i4 / 10 == 0) {
                sb.append('0');
            }
            sb.append(i4);
            if (i2 / 10 == 0) {
                sb.append('0');
            }
            sb.append(i2);
        }
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.AbstractC7153i
    /* renamed from: a */
    protected void mo46421a(StringBuilder sb, int i) {
        sb.append('(');
        sb.append(this.f23558f);
        sb.append(i / C6115a.f18327b);
        sb.append(')');
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.AbstractC7153i
    /* renamed from: a */
    protected int mo46422a(int i) {
        return i % C6115a.f18327b;
    }
}
