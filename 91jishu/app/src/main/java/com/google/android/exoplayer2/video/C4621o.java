package com.google.android.exoplayer2.video;

import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2439c0;
import p063c.p118i.p119a.p120a.p165p2.C2458i;
import p063c.p118i.p119a.p120a.p165p2.C2492z;

/* renamed from: com.google.android.exoplayer2.video.o */
/* loaded from: classes.dex */
public final class C4621o {

    /* renamed from: a */
    public final List<byte[]> f17730a;

    /* renamed from: b */
    public final int f17731b;

    /* renamed from: c */
    public final String f17732c;

    private C4621o(List<byte[]> list, int i, String str) {
        this.f17730a = list;
        this.f17731b = i;
        this.f17732c = str;
    }

    /* renamed from: a */
    public static C4621o m10893a(C2437b0 c2437b0) {
        try {
            c2437b0.m17608Q(21);
            int m17621D = c2437b0.m17621D() & 3;
            int m17621D2 = c2437b0.m17621D();
            int m17603e = c2437b0.m17603e();
            int i = 0;
            for (int i2 = 0; i2 < m17621D2; i2++) {
                c2437b0.m17608Q(1);
                int m17615J = c2437b0.m17615J();
                for (int i3 = 0; i3 < m17615J; i3++) {
                    int m17615J2 = c2437b0.m17615J();
                    i += m17615J2 + 4;
                    c2437b0.m17608Q(m17615J2);
                }
            }
            c2437b0.m17609P(m17603e);
            byte[] bArr = new byte[i];
            String str = null;
            int i4 = 0;
            for (int i5 = 0; i5 < m17621D2; i5++) {
                int m17621D3 = c2437b0.m17621D() & 127;
                int m17615J3 = c2437b0.m17615J();
                for (int i6 = 0; i6 < m17615J3; i6++) {
                    int m17615J4 = c2437b0.m17615J();
                    byte[] bArr2 = C2492z.f10516a;
                    System.arraycopy(bArr2, 0, bArr, i4, bArr2.length);
                    int length = i4 + bArr2.length;
                    System.arraycopy(c2437b0.m17604d(), c2437b0.m17603e(), bArr, length, m17615J4);
                    if (m17621D3 == 33 && i6 == 0) {
                        str = C2458i.m17524c(new C2439c0(bArr, length, length + m17615J4));
                    }
                    i4 = length + m17615J4;
                    c2437b0.m17608Q(m17615J4);
                }
            }
            return new C4621o(i == 0 ? null : Collections.singletonList(bArr), m17621D + 1, str);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new C1852h1("Error parsing HEVC config", e);
        }
    }
}
