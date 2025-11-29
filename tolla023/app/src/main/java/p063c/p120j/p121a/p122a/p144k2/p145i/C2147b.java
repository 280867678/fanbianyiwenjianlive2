package p063c.p120j.p121a.p122a.p144k2.p145i;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import p063c.p120j.p121a.p122a.p144k2.AbstractC2144h;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.C2141e;
import p063c.p120j.p121a.p122a.p167p2.C2459a0;
import p063c.p120j.p184b.p185a.C2665c;

/* renamed from: c.j.a.a.k2.i.b */
/* loaded from: classes.dex */
public final class C2147b extends AbstractC2144h {
    /* renamed from: c */
    private static C2134a m19630c(C2459a0 c2459a0) {
        c2459a0.m18633r(12);
        int m18647d = (c2459a0.m18647d() + c2459a0.m18643h(12)) - 4;
        c2459a0.m18633r(44);
        c2459a0.m18632s(c2459a0.m18643h(12));
        c2459a0.m18633r(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String str = null;
            if (c2459a0.m18647d() >= m18647d) {
                break;
            }
            c2459a0.m18633r(48);
            int m18643h = c2459a0.m18643h(8);
            c2459a0.m18633r(4);
            int m18647d2 = c2459a0.m18647d() + c2459a0.m18643h(12);
            String str2 = null;
            while (c2459a0.m18647d() < m18647d2) {
                int m18643h2 = c2459a0.m18643h(8);
                int m18643h3 = c2459a0.m18643h(8);
                int m18647d3 = c2459a0.m18647d() + m18643h3;
                if (m18643h2 == 2) {
                    int m18643h4 = c2459a0.m18643h(16);
                    c2459a0.m18633r(8);
                    if (m18643h4 != 3) {
                    }
                    while (c2459a0.m18647d() < m18647d3) {
                        str = c2459a0.m18639l(c2459a0.m18643h(8), C2665c.f12014a);
                        int m18643h5 = c2459a0.m18643h(8);
                        for (int i = 0; i < m18643h5; i++) {
                            c2459a0.m18632s(c2459a0.m18643h(8));
                        }
                    }
                } else if (m18643h2 == 21) {
                    str2 = c2459a0.m18639l(m18643h3, C2665c.f12014a);
                }
                c2459a0.m18635p(m18647d3 * 8);
            }
            c2459a0.m18635p(m18647d2 * 8);
            if (str != null && str2 != null) {
                arrayList.add(new C2145a(m18643h, str2.length() != 0 ? str.concat(str2) : new String(str)));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C2134a(arrayList);
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.AbstractC2144h
    /* renamed from: b */
    protected C2134a mo19547b(C2141e c2141e, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return m19630c(new C2459a0(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }
}
