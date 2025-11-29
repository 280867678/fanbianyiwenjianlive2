package p063c.p104h.p105a.p106a.p115h.p116b;

import com.github.penfeizhou.animation.p318io.Reader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p063c.p104h.p105a.p106a.p115h.p117c.C1599a;

/* renamed from: c.h.a.a.h.b.m */
/* loaded from: classes.dex */
public class C1596m {

    /* renamed from: c.h.a.a.h.b.m$a */
    /* loaded from: classes.dex */
    public static class C1597a extends IOException {
        C1597a() {
            super("WebP Format error");
        }
    }

    /* renamed from: a */
    public static boolean m20365a(Reader reader) {
        C1599a c1599a = reader instanceof C1599a ? (C1599a) reader : new C1599a(reader);
        try {
        } catch (IOException e) {
            if (!(e instanceof C1597a)) {
                e.printStackTrace();
            }
        }
        if (!c1599a.m20356g("RIFF")) {
            return false;
        }
        c1599a.skip(4L);
        if (!c1599a.m20356g("WEBP")) {
            return false;
        }
        while (c1599a.available() > 0) {
            C1588e m20363c = m20363c(c1599a);
            if (m20363c instanceof C1594k) {
                return ((C1594k) m20363c).m20369e();
            }
        }
        return false;
    }

    /* renamed from: b */
    public static List<C1588e> m20364b(C1599a c1599a) {
        if (c1599a.m20356g("RIFF")) {
            c1599a.skip(4L);
            if (!c1599a.m20356g("WEBP")) {
                throw new C1597a();
            }
            ArrayList arrayList = new ArrayList();
            while (c1599a.available() > 0) {
                arrayList.add(m20363c(c1599a));
            }
            return arrayList;
        }
        throw new C1597a();
    }

    /* renamed from: c */
    public static C1588e m20363c(C1599a c1599a) {
        int position = c1599a.position();
        int m20360c = c1599a.m20360c();
        int m20357f = c1599a.m20357f();
        C1588e c1594k = C1594k.f7121d == m20360c ? new C1594k() : C1585b.f7095d == m20360c ? new C1585b() : C1586c.f7098d == m20360c ? new C1586c() : C1584a.f7094d == m20360c ? new C1584a() : C1592i.f7119d == m20360c ? new C1592i() : C1593j.f7120d == m20360c ? new C1593j() : C1590g.f7118d == m20360c ? new C1590g() : C1598n.f7133d == m20360c ? new C1598n() : C1589f.f7117d == m20360c ? new C1589f() : new C1588e();
        c1594k.f7114a = m20360c;
        c1594k.f7115b = m20357f;
        c1594k.f7116c = position;
        c1594k.m20372c(c1599a);
        return c1594k;
    }
}
