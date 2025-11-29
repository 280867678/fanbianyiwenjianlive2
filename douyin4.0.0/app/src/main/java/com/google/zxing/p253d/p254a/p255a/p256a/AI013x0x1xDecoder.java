package com.google.zxing.p253d.p254a.p255a.p256a;

import com.google.android.exoplayer2.extractor.p185b.DefaultOggSeeker;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.d.a.a.a.e */
/* loaded from: classes2.dex */
public final class AI013x0x1xDecoder extends AI01weightDecoder {

    /* renamed from: b */
    private static final int f25987b = 8;

    /* renamed from: c */
    private static final int f25988c = 20;

    /* renamed from: d */
    private static final int f25989d = 16;

    /* renamed from: e */
    private final String f25990e;

    /* renamed from: f */
    private final String f25991f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AI013x0x1xDecoder(BitArray aVar, String str, String str2) {
        super(aVar);
        this.f25990e = str2;
        this.f25991f = str;
    }

    @Override // com.google.zxing.p253d.p254a.p255a.p256a.AbstractExpandedDecoder
    /* renamed from: a */
    public String mo15571a() throws NotFoundException {
        if (m15573b().m15722a() == 84) {
            StringBuilder sb = new StringBuilder();
            m15578b(sb, 8);
            m15575b(sb, 48, 20);
            m15581c(sb, 68);
            return sb.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: c */
    private void m15581c(StringBuilder sb, int i) {
        int a = m15572c().m15542a(i, 16);
        if (a != 38400) {
            sb.append('(');
            sb.append(this.f25990e);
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

    @Override // com.google.zxing.p253d.p254a.p255a.p256a.AI01weightDecoder
    /* renamed from: a */
    protected void mo15576a(StringBuilder sb, int i) {
        sb.append('(');
        sb.append(this.f25991f);
        sb.append(i / DefaultOggSeeker.f15881b);
        sb.append(')');
    }

    @Override // com.google.zxing.p253d.p254a.p255a.p256a.AI01weightDecoder
    /* renamed from: a */
    protected int mo15577a(int i) {
        return i % DefaultOggSeeker.f15881b;
    }
}
