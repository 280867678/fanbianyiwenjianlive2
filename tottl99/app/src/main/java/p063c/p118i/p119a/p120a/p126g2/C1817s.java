package p063c.p118i.p119a.p120a.p126g2;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.AbstractC4476c0;
import com.google.android.exoplayer2.upstream.C4568w;
import java.util.Map;
import p063c.p118i.p119a.p120a.C1585a1;
import p063c.p118i.p119a.p120a.p126g2.C1809r;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p182b.p186d.C2746c;

/* renamed from: c.i.a.a.g2.s */
/* loaded from: classes.dex */
public final class C1817s implements AbstractC1831z {

    /* renamed from: a */
    private final Object f7905a = new Object();

    /* renamed from: b */
    private C1585a1.C1590e f7906b;

    /* renamed from: c */
    private AbstractC1829y f7907c;

    /* renamed from: d */
    private AbstractC4476c0.AbstractC4479c f7908d;

    /* renamed from: e */
    private String f7909e;

    /* renamed from: b */
    private AbstractC1829y m8719b(C1585a1.C1590e c1590e) {
        AbstractC4476c0.AbstractC4479c abstractC4479c = this.f7908d;
        if (abstractC4479c == null) {
            abstractC4479c = new C4568w.C4570b().mo15888b(this.f7909e);
        }
        Uri uri = c1590e.f7172b;
        C1786g0 c1786g0 = new C1786g0(uri == null ? null : uri.toString(), c1590e.f7176f, abstractC4479c);
        for (Map.Entry<String, String> entry : c1590e.f7173c.entrySet()) {
            c1786g0.mo7489e(entry.getKey(), entry.getValue());
        }
        C1809r mo7513a = new C1809r.C1811b().mo7517e(c1590e.f7171a, C1784f0.f7811a).mo7514b(c1590e.f7174d).mo7515c(c1590e.f7175e).mo7516d(C2746c.m13439h(c1590e.f7177g)).mo7513a(c1786g0);
        mo7513a.mo7512t(0, c1590e.mo6976a());
        return mo7513a;
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1831z
    /* renamed from: a */
    public AbstractC1829y mo7519a(C1585a1 c1585a1) {
        AbstractC1829y abstractC1829y;
        C2427f.m11766e(c1585a1.f7132b);
        C1585a1.C1590e c1590e = c1585a1.f7132b.f7187c;
        if (c1590e == null || C2458p0.f10466a < 18) {
            return AbstractC1829y.f7924a;
        }
        synchronized (this.f7905a) {
            if (!C2458p0.m11948b(c1590e, this.f7906b)) {
                this.f7906b = c1590e;
                this.f7907c = m8719b(c1590e);
            }
            abstractC1829y = (AbstractC1829y) C2427f.m11766e(this.f7907c);
        }
        return abstractC1829y;
    }
}
