package p063c.p120j.p121a.p122a.p153m2;

import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.upstream.AbstractC4612l0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p063c.p120j.p121a.p122a.AbstractC2563y1;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1867w;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.m2.k */
/* loaded from: classes.dex */
public abstract class AbstractC2260k implements AbstractC2240e0 {

    /* renamed from: a */
    private final ArrayList<AbstractC2240e0.AbstractC2242b> f9540a = new ArrayList<>(1);

    /* renamed from: b */
    private final HashSet<AbstractC2240e0.AbstractC2242b> f9541b = new HashSet<>(1);

    /* renamed from: c */
    private final AbstractC2246g0.C2247a f9542c = new AbstractC2246g0.C2247a();

    /* renamed from: d */
    private final AbstractC1867w.C1868a f9543d = new AbstractC1867w.C1868a();

    /* renamed from: e */
    private Looper f9544e;

    /* renamed from: f */
    private AbstractC2563y1 f9545f;

    /* renamed from: A */
    protected abstract void mo12661A(AbstractC4612l0 abstractC4612l0);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: B */
    public final void m19393B(AbstractC2563y1 abstractC2563y1) {
        this.f9545f = abstractC2563y1;
        Iterator<AbstractC2240e0.AbstractC2242b> it = this.f9540a.iterator();
        while (it.hasNext()) {
            it.next().mo19480a(this, abstractC2563y1);
        }
    }

    /* renamed from: C */
    protected abstract void mo12660C();

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: b */
    public final void mo19392b(AbstractC2240e0.AbstractC2242b abstractC2242b) {
        this.f9540a.remove(abstractC2242b);
        if (!this.f9540a.isEmpty()) {
            mo19389f(abstractC2242b);
            return;
        }
        this.f9544e = null;
        this.f9545f = null;
        this.f9541b.clear();
        mo12660C();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: d */
    public final void mo19391d(Handler handler, AbstractC2246g0 abstractC2246g0) {
        C2469f.m18567e(handler);
        C2469f.m18567e(abstractC2246g0);
        this.f9542c.m19467a(handler, abstractC2246g0);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: e */
    public final void mo19390e(AbstractC2246g0 abstractC2246g0) {
        this.f9542c.m19471C(abstractC2246g0);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: f */
    public final void mo19389f(AbstractC2240e0.AbstractC2242b abstractC2242b) {
        boolean z = !this.f9541b.isEmpty();
        this.f9541b.remove(abstractC2242b);
        if (!z || !this.f9541b.isEmpty()) {
            return;
        }
        mo19292x();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: i */
    public final void mo19388i(Handler handler, AbstractC1867w abstractC1867w) {
        C2469f.m18567e(handler);
        C2469f.m18567e(abstractC1867w);
        this.f9543d.m20644a(handler, abstractC1867w);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: m */
    public /* synthetic */ boolean mo19199m() {
        return C2238d0.m19482b(this);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: o */
    public /* synthetic */ AbstractC2563y1 mo19198o() {
        return C2238d0.m19483a(this);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: p */
    public final void mo19387p(AbstractC2240e0.AbstractC2242b abstractC2242b, AbstractC4612l0 abstractC4612l0) {
        Looper myLooper = Looper.myLooper();
        Looper looper = this.f9544e;
        C2469f.m18571a(looper == null || looper == myLooper);
        AbstractC2563y1 abstractC2563y1 = this.f9545f;
        this.f9540a.add(abstractC2242b);
        if (this.f9544e == null) {
            this.f9544e = myLooper;
            this.f9541b.add(abstractC2242b);
            mo12661A(abstractC4612l0);
        } else if (abstractC2563y1 == null) {
        } else {
            mo19386q(abstractC2242b);
            abstractC2242b.mo19480a(this, abstractC2563y1);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: q */
    public final void mo19386q(AbstractC2240e0.AbstractC2242b abstractC2242b) {
        C2469f.m18567e(this.f9544e);
        boolean isEmpty = this.f9541b.isEmpty();
        this.f9541b.add(abstractC2242b);
        if (isEmpty) {
            mo19291y();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: r */
    public final AbstractC1867w.C1868a m19385r(int i, AbstractC2240e0.C2241a c2241a) {
        return this.f9543d.m20625t(i, c2241a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: s */
    public final AbstractC1867w.C1868a m19384s(AbstractC2240e0.C2241a c2241a) {
        return this.f9543d.m20625t(0, c2241a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: u */
    public final AbstractC2246g0.C2247a m19383u(int i, AbstractC2240e0.C2241a c2241a, long j) {
        return this.f9542c.m19468F(i, c2241a, j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: v */
    public final AbstractC2246g0.C2247a m19382v(AbstractC2240e0.C2241a c2241a) {
        return this.f9542c.m19468F(0, c2241a, 0L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: w */
    public final AbstractC2246g0.C2247a m19381w(AbstractC2240e0.C2241a c2241a, long j) {
        C2469f.m18567e(c2241a);
        return this.f9542c.m19468F(0, c2241a, j);
    }

    /* renamed from: x */
    protected void mo19292x() {
    }

    /* renamed from: y */
    protected void mo19291y() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: z */
    public final boolean m19380z() {
        return !this.f9541b.isEmpty();
    }
}
