package com.google.android.exoplayer2.video;

import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2421c0;
import p063c.p118i.p119a.p120a.p165p2.C2440i;
import p063c.p118i.p119a.p120a.p165p2.C2474z;

/* renamed from: com.google.android.exoplayer2.video.o */
/* loaded from: classes.dex */
public final class C4599o {

    /* renamed from: a */
    public final List<byte[]> f17717a;

    /* renamed from: b */
    public final int f17718b;

    /* renamed from: c */
    public final String f17719c;

    private C4599o(List<byte[]> list, int i, String str) {
        this.f17717a = list;
        this.f17718b = i;
        this.f17719c = str;
    }

    /* renamed from: a */
    public static C4599o m19889a(C2419b0 c2419b0) {
        try {
            c2419b0.mo8866Q(21);
            int mo8853D = c2419b0.mo8853D() & 3;
            int mo8853D2 = c2419b0.mo8853D();
            int mo8871e = c2419b0.mo8871e();
            int i = 0;
            for (int i2 = 0; i2 < mo8853D2; i2++) {
                c2419b0.mo8866Q(1);
                int mo8859J = c2419b0.mo8859J();
                for (int i3 = 0; i3 < mo8859J; i3++) {
                    int mo8859J2 = c2419b0.mo8859J();
                    i += mo8859J2 + 4;
                    c2419b0.mo8866Q(mo8859J2);
                }
            }
            c2419b0.mo8865P(mo8871e);
            byte[] bArr = new byte[i];
            String str = null;
            int i4 = 0;
            for (int i5 = 0; i5 < mo8853D2; i5++) {
                int mo8853D3 = c2419b0.mo8853D() & 127;
                int mo8859J3 = c2419b0.mo8859J();
                for (int i6 = 0; i6 < mo8859J3; i6++) {
                    int mo8859J4 = c2419b0.mo8859J();
                    byte[] bArr2 = C2474z.f10510a;
                    System.arraycopy(bArr2, 0, bArr, i4, bArr2.length);
                    int length = i4 + bArr2.length;
                    System.arraycopy(c2419b0.mo8870d(), c2419b0.mo8871e(), bArr, length, mo8859J4);
                    if (mo8853D3 == 33 && i6 == 0) {
                        str = C2440i.m11812c(new C2421c0(bArr, length, length + mo8859J4));
                    }
                    i4 = length + mo8859J4;
                    c2419b0.mo8866Q(mo8859J4);
                }
            }
            return new C4599o(i == 0 ? null : Collections.singletonList(bArr), mo8853D + 1, str);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new C1834h1("Error parsing HEVC config", e);
        }
    }
}
