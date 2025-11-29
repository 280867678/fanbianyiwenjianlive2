package p063c.p106i.p107a.p108a.p109b.p110b;

import com.github.penfeizhou.animation.p323io.Reader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p063c.p106i.p107a.p108a.p109b.p111c.C1576a;

/* renamed from: c.i.a.a.b.b.d */
/* loaded from: classes.dex */
public class C1567d {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.a.a.b.b.d$a */
    /* loaded from: classes.dex */
    public static class C1568a extends IOException {
        C1568a() {
            super("APNG Format error");
        }
    }

    /* renamed from: a */
    public static boolean m21445a(Reader reader) {
        C1576a c1576a = reader instanceof C1576a ? (C1576a) reader : new C1576a(reader);
        try {
            if (!c1576a.m21437b("\u0089PNG") || !c1576a.m21437b("\r\n\u001a\n")) {
                throw new C1568a();
            }
            while (c1576a.available() > 0) {
                if (m21443c(c1576a) instanceof C1562a) {
                    return true;
                }
            }
            return false;
        } catch (IOException e) {
            if (e instanceof C1568a) {
                return false;
            }
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public static List<C1569e> m21444b(C1576a c1576a) {
        if (!c1576a.m21437b("\u0089PNG") || !c1576a.m21437b("\r\n\u001a\n")) {
            throw new C1568a();
        }
        ArrayList arrayList = new ArrayList();
        while (c1576a.available() > 0) {
            arrayList.add(m21443c(c1576a));
        }
        return arrayList;
    }

    /* renamed from: c */
    private static C1569e m21443c(C1576a c1576a) {
        int position = c1576a.position();
        int m21435d = c1576a.m21435d();
        int m21436c = c1576a.m21436c();
        C1569e c1562a = m21436c == C1562a.f7025e ? new C1562a() : m21436c == C1570f.f7048e ? new C1570f() : m21436c == C1571g.f7058e ? new C1571g() : m21436c == C1572h.f7060e ? new C1572h() : m21436c == C1573i.f7061e ? new C1573i() : m21436c == C1574j.f7062e ? new C1574j() : new C1569e();
        c1562a.f7047d = position;
        c1562a.f7045b = m21436c;
        c1562a.f7044a = m21435d;
        c1562a.m21441c(c1576a);
        c1562a.f7046c = c1576a.m21435d();
        return c1562a;
    }
}
