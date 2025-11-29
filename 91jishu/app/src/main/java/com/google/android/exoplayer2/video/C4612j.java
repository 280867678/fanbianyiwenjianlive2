package com.google.android.exoplayer2.video;

import java.util.ArrayList;
import java.util.List;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2458i;
import p063c.p118i.p119a.p120a.p165p2.C2492z;

/* renamed from: com.google.android.exoplayer2.video.j */
/* loaded from: classes.dex */
public final class C4612j {

    /* renamed from: a */
    public final List<byte[]> f17692a;

    /* renamed from: b */
    public final int f17693b;

    /* renamed from: c */
    public final int f17694c;

    /* renamed from: d */
    public final int f17695d;

    /* renamed from: e */
    public final float f17696e;

    /* renamed from: f */
    public final String f17697f;

    private C4612j(List<byte[]> list, int i, int i2, int i3, float f, String str) {
        this.f17692a = list;
        this.f17693b = i;
        this.f17694c = i2;
        this.f17695d = i3;
        this.f17696e = f;
        this.f17697f = str;
    }

    /* renamed from: a */
    private static byte[] m10919a(C2437b0 c2437b0) {
        int m17615J = c2437b0.m17615J();
        int m17603e = c2437b0.m17603e();
        c2437b0.m17608Q(m17615J);
        return C2458i.m17523d(c2437b0.m17604d(), m17603e, m17615J);
    }

    /* renamed from: b */
    public static C4612j m10918b(C2437b0 c2437b0) {
        String str;
        int i;
        float f;
        try {
            c2437b0.m17608Q(4);
            int m17621D = (c2437b0.m17621D() & 3) + 1;
            if (m17621D == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int m17621D2 = c2437b0.m17621D() & 31;
            for (int i2 = 0; i2 < m17621D2; i2++) {
                arrayList.add(m10919a(c2437b0));
            }
            int m17621D3 = c2437b0.m17621D();
            for (int i3 = 0; i3 < m17621D3; i3++) {
                arrayList.add(m10919a(c2437b0));
            }
            int i4 = -1;
            if (m17621D2 > 0) {
                C2492z.C2494b m17254i = C2492z.m17254i((byte[]) arrayList.get(0), m17621D, ((byte[]) arrayList.get(0)).length);
                int i5 = m17254i.f10527e;
                int i6 = m17254i.f10528f;
                float f2 = m17254i.f10529g;
                str = C2458i.m17526a(m17254i.f10523a, m17254i.f10524b, m17254i.f10525c);
                i4 = i5;
                i = i6;
                f = f2;
            } else {
                str = null;
                i = -1;
                f = 1.0f;
            }
            return new C4612j(arrayList, m17621D, i4, i, f, str);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new C1852h1("Error parsing AVC config", e);
        }
    }
}
