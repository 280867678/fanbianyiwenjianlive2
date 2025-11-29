package p063c.p120j.p121a.p122a.p156n2.p165v;

import android.text.TextUtils;
import java.util.ArrayList;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2341d;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2343f;
import p063c.p120j.p121a.p122a.p156n2.C2345h;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;

/* renamed from: c.j.a.a.n2.v.i */
/* loaded from: classes.dex */
public final class C2416i extends AbstractC2341d {

    /* renamed from: o */
    private final C2461b0 f10219o = new C2461b0();

    /* renamed from: p */
    private final C2405c f10220p = new C2405c();

    public C2416i() {
        super("WebvttDecoder");
    }

    /* renamed from: B */
    private static int m18804B(C2461b0 c2461b0) {
        int i = -1;
        int i2 = 0;
        while (i == -1) {
            i2 = c2461b0.m18610e();
            String m18599p = c2461b0.m18599p();
            i = m18599p == null ? 0 : "STYLE".equals(m18599p) ? 2 : m18599p.startsWith("NOTE") ? 1 : 3;
        }
        c2461b0.m18616P(i2);
        return i;
    }

    /* renamed from: C */
    private static void m18803C(C2461b0 c2461b0) {
        do {
        } while (!TextUtils.isEmpty(c2461b0.m18599p()));
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2341d
    /* renamed from: y */
    protected AbstractC2343f mo18802y(byte[] bArr, int i, boolean z) {
        C2409g m18829m;
        this.f10219o.m18618N(bArr, i);
        ArrayList arrayList = new ArrayList();
        try {
            C2417j.m18797e(this.f10219o);
            do {
            } while (!TextUtils.isEmpty(this.f10219o.m18599p()));
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int m18804B = m18804B(this.f10219o);
                if (m18804B == 0) {
                    return new C2418k(arrayList2);
                }
                if (m18804B == 1) {
                    m18803C(this.f10219o);
                } else if (m18804B == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new C2345h("A style block was found after the first cue.");
                    }
                    this.f10219o.m18599p();
                    arrayList.addAll(this.f10220p.m18878d(this.f10219o));
                } else if (m18804B == 3 && (m18829m = C2410h.m18829m(this.f10219o, arrayList)) != null) {
                    arrayList2.add(m18829m);
                }
            }
        } catch (C1876h1 e) {
            throw new C2345h(e);
        }
    }
}
