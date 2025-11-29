package com.google.zxing.p233d.p234a.p235a.p236a;

import com.google.android.exoplayer2.extractor.p165b.DefaultOggSeeker;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.d.a.a.a.e */
/* loaded from: classes.dex */
public final class AI013x0x1xDecoder extends AI01weightDecoder {

    /* renamed from: b */
    private static final int f23961b = 8;

    /* renamed from: c */
    private static final int f23962c = 20;

    /* renamed from: d */
    private static final int f23963d = 16;

    /* renamed from: e */
    private final String f23964e;

    /* renamed from: f */
    private final String f23965f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AI013x0x1xDecoder(BitArray aVar, String str, String str2) {
        super(aVar);
        this.f23964e = str2;
        this.f23965f = str;
    }

    @Override // com.google.zxing.p233d.p234a.p235a.p236a.AbstractExpandedDecoder
    /* renamed from: a */
    public String mo12986a() throws NotFoundException {
        if (m12988b().m13137a() == 84) {
            StringBuilder sb = new StringBuilder();
            m12993b(sb, 8);
            m12990b(sb, 48, 20);
            m12996c(sb, 68);
            return sb.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: c */
    private void m12996c(StringBuilder sb, int i) {
        int a = m12987c().m12957a(i, 16);
        if (a != 38400) {
            sb.append('(');
            sb.append(this.f23964e);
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

    @Override // com.google.zxing.p233d.p234a.p235a.p236a.AI01weightDecoder
    /* renamed from: a */
    protected void mo12991a(StringBuilder sb, int i) {
        sb.append('(');
        sb.append(this.f23965f);
        sb.append(i / DefaultOggSeeker.f13855b);
        sb.append(')');
    }

    @Override // com.google.zxing.p233d.p234a.p235a.p236a.AI01weightDecoder
    /* renamed from: a */
    protected int mo12992a(int i) {
        return i % DefaultOggSeeker.f13855b;
    }
}
