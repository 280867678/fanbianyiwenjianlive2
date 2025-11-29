package p063c.p104h.p105a.p106a.p115h.p116b;

import com.github.penfeizhou.animation.p319io.Reader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p063c.p104h.p105a.p106a.p115h.p117c.C1581a;

/* renamed from: c.h.a.a.h.b.m */
/* loaded from: classes.dex */
public class C1578m {

    /* renamed from: c.h.a.a.h.b.m$a */
    /* loaded from: classes.dex */
    public static class C1579a extends IOException {
        C1579a() {
            super("WebP Format error");
        }
    }

    /* renamed from: a */
    public static boolean m7750a(Reader reader) {
        C1581a c1581a = reader instanceof C1581a ? (C1581a) reader : new C1581a(reader);
        try {
        } catch (IOException e) {
            if (!(e instanceof C1579a)) {
                e.printStackTrace();
            }
        }
        if (!c1581a.mo6955g("RIFF")) {
            return false;
        }
        c1581a.skip(4L);
        if (!c1581a.mo6955g("WEBP")) {
            return false;
        }
        while (c1581a.available() > 0) {
            C1570e m7752c = m7752c(c1581a);
            if (m7752c instanceof C1576k) {
                return ((C1576k) m7752c).mo6946e();
            }
        }
        return false;
    }

    /* renamed from: b */
    public static List<C1570e> m7751b(C1581a c1581a) {
        if (c1581a.mo6955g("RIFF")) {
            c1581a.skip(4L);
            if (!c1581a.mo6955g("WEBP")) {
                throw new C1579a();
            }
            ArrayList arrayList = new ArrayList();
            while (c1581a.available() > 0) {
                arrayList.add(m7752c(c1581a));
            }
            return arrayList;
        }
        throw new C1579a();
    }

    /* renamed from: c */
    public static C1570e m7752c(C1581a c1581a) {
        int position = c1581a.position();
        int mo6951c = c1581a.mo6951c();
        int mo6954f = c1581a.mo6954f();
        C1570e c1576k = C1576k.f7115d == mo6951c ? new C1576k() : C1567b.f7089d == mo6951c ? new C1567b() : C1568c.f7092d == mo6951c ? new C1568c() : C1566a.f7088d == mo6951c ? new C1566a() : C1574i.f7113d == mo6951c ? new C1574i() : C1575j.f7114d == mo6951c ? new C1575j() : C1572g.f7112d == mo6951c ? new C1572g() : C1580n.f7127d == mo6951c ? new C1580n() : C1571f.f7111d == mo6951c ? new C1571f() : new C1570e();
        c1576k.f7108a = mo6951c;
        c1576k.f7109b = mo6954f;
        c1576k.f7110c = position;
        c1576k.mo6944c(c1581a);
        return c1576k;
    }
}
