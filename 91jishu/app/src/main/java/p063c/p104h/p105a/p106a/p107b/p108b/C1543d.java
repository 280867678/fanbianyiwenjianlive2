package p063c.p104h.p105a.p106a.p107b.p108b;

import com.github.penfeizhou.animation.p318io.Reader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p063c.p104h.p105a.p106a.p107b.p109c.C1552a;

/* renamed from: c.h.a.a.b.b.d */
/* loaded from: classes.dex */
public class C1543d {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.h.a.a.b.b.d$a */
    /* loaded from: classes.dex */
    public static class C1544a extends IOException {
        C1544a() {
            super("APNG Format error");
        }
    }

    /* renamed from: a */
    public static boolean m20438a(Reader reader) {
        C1552a c1552a = reader instanceof C1552a ? (C1552a) reader : new C1552a(reader);
        try {
            if (!c1552a.m20430b("\u0089PNG") || !c1552a.m20430b("\r\n\u001a\n")) {
                throw new C1544a();
            }
            while (c1552a.available() > 0) {
                if (m20436c(c1552a) instanceof C1538a) {
                    return true;
                }
            }
            return false;
        } catch (IOException e) {
            if (e instanceof C1544a) {
                return false;
            }
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public static List<C1545e> m20437b(C1552a c1552a) {
        if (!c1552a.m20430b("\u0089PNG") || !c1552a.m20430b("\r\n\u001a\n")) {
            throw new C1544a();
        }
        ArrayList arrayList = new ArrayList();
        while (c1552a.available() > 0) {
            arrayList.add(m20436c(c1552a));
        }
        return arrayList;
    }

    /* renamed from: c */
    private static C1545e m20436c(C1552a c1552a) {
        int position = c1552a.position();
        int m20428d = c1552a.m20428d();
        int m20429c = c1552a.m20429c();
        C1545e c1538a = m20429c == C1538a.f6997e ? new C1538a() : m20429c == C1546f.f7020e ? new C1546f() : m20429c == C1547g.f7030e ? new C1547g() : m20429c == C1548h.f7032e ? new C1548h() : m20429c == C1549i.f7033e ? new C1549i() : m20429c == C1550j.f7034e ? new C1550j() : new C1545e();
        c1538a.f7019d = position;
        c1538a.f7017b = m20429c;
        c1538a.f7016a = m20428d;
        c1538a.m20434c(c1552a);
        c1538a.f7018c = c1552a.m20428d();
        return c1538a;
    }
}
