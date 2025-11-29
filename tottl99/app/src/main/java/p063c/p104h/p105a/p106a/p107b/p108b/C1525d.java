package p063c.p104h.p105a.p106a.p107b.p108b;

import com.github.penfeizhou.animation.p319io.Reader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p063c.p104h.p105a.p106a.p107b.p109c.C1534a;

/* renamed from: c.h.a.a.b.b.d */
/* loaded from: classes.dex */
public class C1525d {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.h.a.a.b.b.d$a */
    /* loaded from: classes.dex */
    public static class C1526a extends IOException {
        C1526a() {
            super("APNG Format error");
        }
    }

    /* renamed from: a */
    public static boolean m7637a(Reader reader) {
        C1534a c1534a = reader instanceof C1534a ? (C1534a) reader : new C1534a(reader);
        try {
            if (!c1534a.mo6894b("\u0089PNG") || !c1534a.mo6894b("\r\n\u001a\n")) {
                throw new C1526a();
            }
            while (c1534a.available() > 0) {
                if (m7639c(c1534a) instanceof C1520a) {
                    return true;
                }
            }
            return false;
        } catch (IOException e) {
            if (e instanceof C1526a) {
                return false;
            }
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public static List<C1527e> m7638b(C1534a c1534a) {
        if (!c1534a.mo6894b("\u0089PNG") || !c1534a.mo6894b("\r\n\u001a\n")) {
            throw new C1526a();
        }
        ArrayList arrayList = new ArrayList();
        while (c1534a.available() > 0) {
            arrayList.add(m7639c(c1534a));
        }
        return arrayList;
    }

    /* renamed from: c */
    private static C1527e m7639c(C1534a c1534a) {
        int position = c1534a.position();
        int mo6896d = c1534a.mo6896d();
        int mo6895c = c1534a.mo6895c();
        C1527e c1520a = mo6895c == C1520a.f6991e ? new C1520a() : mo6895c == C1528f.f7014e ? new C1528f() : mo6895c == C1529g.f7024e ? new C1529g() : mo6895c == C1530h.f7026e ? new C1530h() : mo6895c == C1531i.f7027e ? new C1531i() : mo6895c == C1532j.f7028e ? new C1532j() : new C1527e();
        c1520a.f7013d = position;
        c1520a.f7011b = mo6895c;
        c1520a.f7010a = mo6896d;
        c1520a.mo6892c(c1534a);
        c1520a.f7012c = c1534a.mo6896d();
        return c1520a;
    }
}
