package p063c.p118i.p119a.p120a.p142k2.p143i;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import p063c.p118i.p119a.p120a.p142k2.AbstractC2120h;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.C2117e;
import p063c.p118i.p119a.p120a.p165p2.C2435a0;
import p063c.p118i.p182b.p183a.C2641c;

/* renamed from: c.i.a.a.k2.i.b */
/* loaded from: classes.dex */
public final class C2123b extends AbstractC2120h {
    /* renamed from: c */
    private static C2110a m18623c(C2435a0 c2435a0) {
        c2435a0.m17626r(12);
        int m17640d = (c2435a0.m17640d() + c2435a0.m17636h(12)) - 4;
        c2435a0.m17626r(44);
        c2435a0.m17625s(c2435a0.m17636h(12));
        c2435a0.m17626r(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String str = null;
            if (c2435a0.m17640d() >= m17640d) {
                break;
            }
            c2435a0.m17626r(48);
            int m17636h = c2435a0.m17636h(8);
            c2435a0.m17626r(4);
            int m17640d2 = c2435a0.m17640d() + c2435a0.m17636h(12);
            String str2 = null;
            while (c2435a0.m17640d() < m17640d2) {
                int m17636h2 = c2435a0.m17636h(8);
                int m17636h3 = c2435a0.m17636h(8);
                int m17640d3 = c2435a0.m17640d() + m17636h3;
                if (m17636h2 == 2) {
                    int m17636h4 = c2435a0.m17636h(16);
                    c2435a0.m17626r(8);
                    if (m17636h4 != 3) {
                    }
                    while (c2435a0.m17640d() < m17640d3) {
                        str = c2435a0.m17632l(c2435a0.m17636h(8), C2641c.f11986a);
                        int m17636h5 = c2435a0.m17636h(8);
                        for (int i = 0; i < m17636h5; i++) {
                            c2435a0.m17625s(c2435a0.m17636h(8));
                        }
                    }
                } else if (m17636h2 == 21) {
                    str2 = c2435a0.m17632l(m17636h3, C2641c.f11986a);
                }
                c2435a0.m17628p(m17640d3 * 8);
            }
            c2435a0.m17628p(m17640d2 * 8);
            if (str != null && str2 != null) {
                arrayList.add(new C2121a(m17636h, str2.length() != 0 ? str.concat(str2) : new String(str)));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C2110a(arrayList);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.AbstractC2120h
    /* renamed from: b */
    protected C2110a mo18540b(C2117e c2117e, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return m18623c(new C2435a0(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }
}
