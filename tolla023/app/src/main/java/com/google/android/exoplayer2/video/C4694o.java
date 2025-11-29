package com.google.android.exoplayer2.video;

import java.util.Collections;
import java.util.List;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2463c0;
import p063c.p120j.p121a.p122a.p167p2.C2482i;
import p063c.p120j.p121a.p122a.p167p2.C2516z;

/* renamed from: com.google.android.exoplayer2.video.o */
/* loaded from: classes.dex */
public final class C4694o {

    /* renamed from: a */
    public final List<byte[]> f17903a;

    /* renamed from: b */
    public final int f17904b;

    /* renamed from: c */
    public final String f17905c;

    private C4694o(List<byte[]> list, int i, String str) {
        this.f17903a = list;
        this.f17904b = i;
        this.f17905c = str;
    }

    /* renamed from: a */
    public static C4694o m11803a(C2461b0 c2461b0) {
        try {
            c2461b0.m18615Q(21);
            int m18628D = c2461b0.m18628D() & 3;
            int m18628D2 = c2461b0.m18628D();
            int m18610e = c2461b0.m18610e();
            int i = 0;
            for (int i2 = 0; i2 < m18628D2; i2++) {
                c2461b0.m18615Q(1);
                int m18622J = c2461b0.m18622J();
                for (int i3 = 0; i3 < m18622J; i3++) {
                    int m18622J2 = c2461b0.m18622J();
                    i += m18622J2 + 4;
                    c2461b0.m18615Q(m18622J2);
                }
            }
            c2461b0.m18616P(m18610e);
            byte[] bArr = new byte[i];
            String str = null;
            int i4 = 0;
            for (int i5 = 0; i5 < m18628D2; i5++) {
                int m18628D3 = c2461b0.m18628D() & 127;
                int m18622J3 = c2461b0.m18622J();
                for (int i6 = 0; i6 < m18622J3; i6++) {
                    int m18622J4 = c2461b0.m18622J();
                    byte[] bArr2 = C2516z.f10544a;
                    System.arraycopy(bArr2, 0, bArr, i4, bArr2.length);
                    int length = i4 + bArr2.length;
                    System.arraycopy(c2461b0.m18611d(), c2461b0.m18610e(), bArr, length, m18622J4);
                    if (m18628D3 == 33 && i6 == 0) {
                        str = C2482i.m18531c(new C2463c0(bArr, length, length + m18622J4));
                    }
                    i4 = length + m18622J4;
                    c2461b0.m18615Q(m18622J4);
                }
            }
            return new C4694o(i == 0 ? null : Collections.singletonList(bArr), m18628D + 1, str);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new C1876h1("Error parsing HEVC config", e);
        }
    }
}
