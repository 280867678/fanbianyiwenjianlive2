package com.google.android.exoplayer2.video;

import java.util.ArrayList;
import java.util.List;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2440i;
import p063c.p118i.p119a.p120a.p165p2.C2474z;

/* renamed from: com.google.android.exoplayer2.video.j */
/* loaded from: classes.dex */
public final class C4590j {

    /* renamed from: a */
    public final List<byte[]> f17679a;

    /* renamed from: b */
    public final int f17680b;

    /* renamed from: c */
    public final int f17681c;

    /* renamed from: d */
    public final int f17682d;

    /* renamed from: e */
    public final float f17683e;

    /* renamed from: f */
    public final String f17684f;

    private C4590j(List<byte[]> list, int i, int i2, int i3, float f, String str) {
        this.f17679a = list;
        this.f17680b = i;
        this.f17681c = i2;
        this.f17682d = i3;
        this.f17683e = f;
        this.f17684f = str;
    }

    /* renamed from: a */
    private static byte[] m19863a(C2419b0 c2419b0) {
        int mo8859J = c2419b0.mo8859J();
        int mo8871e = c2419b0.mo8871e();
        c2419b0.mo8866Q(mo8859J);
        return C2440i.m11813d(c2419b0.mo8870d(), mo8871e, mo8859J);
    }

    /* renamed from: b */
    public static C4590j m19864b(C2419b0 c2419b0) {
        String str;
        int i;
        float f;
        try {
            c2419b0.mo8866Q(4);
            int mo8853D = (c2419b0.mo8853D() & 3) + 1;
            if (mo8853D == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int mo8853D2 = c2419b0.mo8853D() & 31;
            for (int i2 = 0; i2 < mo8853D2; i2++) {
                arrayList.add(m19863a(c2419b0));
            }
            int mo8853D3 = c2419b0.mo8853D();
            for (int i3 = 0; i3 < mo8853D3; i3++) {
                arrayList.add(m19863a(c2419b0));
            }
            int i4 = -1;
            if (mo8853D2 > 0) {
                C2474z.C2476b m12096i = C2474z.m12096i((byte[]) arrayList.get(0), mo8853D, ((byte[]) arrayList.get(0)).length);
                int i5 = m12096i.f10521e;
                int i6 = m12096i.f10522f;
                float f2 = m12096i.f10523g;
                str = C2440i.m11810a(m12096i.f10517a, m12096i.f10518b, m12096i.f10519c);
                i4 = i5;
                i = i6;
                f = f2;
            } else {
                str = null;
                i = -1;
                f = 1.0f;
            }
            return new C4590j(arrayList, mo8853D, i4, i, f, str);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new C1834h1("Error parsing AVC config", e);
        }
    }
}
