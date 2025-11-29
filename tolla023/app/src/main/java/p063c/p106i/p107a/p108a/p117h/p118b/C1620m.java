package p063c.p106i.p107a.p108a.p117h.p118b;

import com.github.penfeizhou.animation.p323io.Reader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p063c.p106i.p107a.p108a.p117h.p119c.C1623a;

/* renamed from: c.i.a.a.h.b.m */
/* loaded from: classes.dex */
public class C1620m {

    /* renamed from: c.i.a.a.h.b.m$a */
    /* loaded from: classes.dex */
    public static class C1621a extends IOException {
        C1621a() {
            super("WebP Format error");
        }
    }

    /* renamed from: a */
    public static boolean m21372a(Reader reader) {
        C1623a c1623a = reader instanceof C1623a ? (C1623a) reader : new C1623a(reader);
        try {
        } catch (IOException e) {
            if (!(e instanceof C1621a)) {
                e.printStackTrace();
            }
        }
        if (!c1623a.m21363g("RIFF")) {
            return false;
        }
        c1623a.skip(4L);
        if (!c1623a.m21363g("WEBP")) {
            return false;
        }
        while (c1623a.available() > 0) {
            C1612e m21370c = m21370c(c1623a);
            if (m21370c instanceof C1618k) {
                return ((C1618k) m21370c).m21376e();
            }
        }
        return false;
    }

    /* renamed from: b */
    public static List<C1612e> m21371b(C1623a c1623a) {
        if (c1623a.m21363g("RIFF")) {
            c1623a.skip(4L);
            if (!c1623a.m21363g("WEBP")) {
                throw new C1621a();
            }
            ArrayList arrayList = new ArrayList();
            while (c1623a.available() > 0) {
                arrayList.add(m21370c(c1623a));
            }
            return arrayList;
        }
        throw new C1621a();
    }

    /* renamed from: c */
    public static C1612e m21370c(C1623a c1623a) {
        int position = c1623a.position();
        int m21367c = c1623a.m21367c();
        int m21364f = c1623a.m21364f();
        C1612e c1618k = C1618k.f7149d == m21367c ? new C1618k() : C1609b.f7123d == m21367c ? new C1609b() : C1610c.f7126d == m21367c ? new C1610c() : C1608a.f7122d == m21367c ? new C1608a() : C1616i.f7147d == m21367c ? new C1616i() : C1617j.f7148d == m21367c ? new C1617j() : C1614g.f7146d == m21367c ? new C1614g() : C1622n.f7161d == m21367c ? new C1622n() : C1613f.f7145d == m21367c ? new C1613f() : new C1612e();
        c1618k.f7142a = m21367c;
        c1618k.f7143b = m21364f;
        c1618k.f7144c = position;
        c1618k.m21379c(c1623a);
        return c1618k;
    }
}
