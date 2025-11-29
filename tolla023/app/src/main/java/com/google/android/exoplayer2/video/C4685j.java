package com.google.android.exoplayer2.video;

import java.util.ArrayList;
import java.util.List;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2482i;
import p063c.p120j.p121a.p122a.p167p2.C2516z;

/* renamed from: com.google.android.exoplayer2.video.j */
/* loaded from: classes.dex */
public final class C4685j {

    /* renamed from: a */
    public final List<byte[]> f17865a;

    /* renamed from: b */
    public final int f17866b;

    /* renamed from: c */
    public final int f17867c;

    /* renamed from: d */
    public final int f17868d;

    /* renamed from: e */
    public final float f17869e;

    /* renamed from: f */
    public final String f17870f;

    private C4685j(List<byte[]> list, int i, int i2, int i3, float f, String str) {
        this.f17865a = list;
        this.f17866b = i;
        this.f17867c = i2;
        this.f17868d = i3;
        this.f17869e = f;
        this.f17870f = str;
    }

    /* renamed from: a */
    private static byte[] m11829a(C2461b0 c2461b0) {
        int m18622J = c2461b0.m18622J();
        int m18610e = c2461b0.m18610e();
        c2461b0.m18615Q(m18622J);
        return C2482i.m18530d(c2461b0.m18611d(), m18610e, m18622J);
    }

    /* renamed from: b */
    public static C4685j m11828b(C2461b0 c2461b0) {
        String str;
        int i;
        float f;
        try {
            c2461b0.m18615Q(4);
            int m18628D = (c2461b0.m18628D() & 3) + 1;
            if (m18628D == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int m18628D2 = c2461b0.m18628D() & 31;
            for (int i2 = 0; i2 < m18628D2; i2++) {
                arrayList.add(m11829a(c2461b0));
            }
            int m18628D3 = c2461b0.m18628D();
            for (int i3 = 0; i3 < m18628D3; i3++) {
                arrayList.add(m11829a(c2461b0));
            }
            int i4 = -1;
            if (m18628D2 > 0) {
                C2516z.C2518b m18261i = C2516z.m18261i((byte[]) arrayList.get(0), m18628D, ((byte[]) arrayList.get(0)).length);
                int i5 = m18261i.f10555e;
                int i6 = m18261i.f10556f;
                float f2 = m18261i.f10557g;
                str = C2482i.m18533a(m18261i.f10551a, m18261i.f10552b, m18261i.f10553c);
                i4 = i5;
                i = i6;
                f = f2;
            } else {
                str = null;
                i = -1;
                f = 1.0f;
            }
            return new C4685j(arrayList, m18628D, i4, i, f, str);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new C1876h1("Error parsing AVC config", e);
        }
    }
}
