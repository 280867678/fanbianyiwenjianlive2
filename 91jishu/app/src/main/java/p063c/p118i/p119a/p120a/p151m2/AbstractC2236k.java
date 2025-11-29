package p063c.p118i.p119a.p120a.p151m2;

import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.upstream.AbstractC4539l0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p063c.p118i.p119a.p120a.AbstractC2539y1;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1843w;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.m2.k */
/* loaded from: classes.dex */
public abstract class AbstractC2236k implements AbstractC2216e0 {

    /* renamed from: a */
    private final ArrayList<AbstractC2216e0.AbstractC2218b> f9512a = new ArrayList<>(1);

    /* renamed from: b */
    private final HashSet<AbstractC2216e0.AbstractC2218b> f9513b = new HashSet<>(1);

    /* renamed from: c */
    private final AbstractC2222g0.C2223a f9514c = new AbstractC2222g0.C2223a();

    /* renamed from: d */
    private final AbstractC1843w.C1844a f9515d = new AbstractC1843w.C1844a();

    /* renamed from: e */
    private Looper f9516e;

    /* renamed from: f */
    private AbstractC2539y1 f9517f;

    /* renamed from: A */
    protected abstract void mo11751A(AbstractC4539l0 abstractC4539l0);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: B */
    public final void m18386B(AbstractC2539y1 abstractC2539y1) {
        this.f9517f = abstractC2539y1;
        Iterator<AbstractC2216e0.AbstractC2218b> it = this.f9512a.iterator();
        while (it.hasNext()) {
            it.next().mo18473a(this, abstractC2539y1);
        }
    }

    /* renamed from: C */
    protected abstract void mo11750C();

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: b */
    public final void mo18385b(AbstractC2216e0.AbstractC2218b abstractC2218b) {
        this.f9512a.remove(abstractC2218b);
        if (!this.f9512a.isEmpty()) {
            mo18382f(abstractC2218b);
            return;
        }
        this.f9516e = null;
        this.f9517f = null;
        this.f9513b.clear();
        mo11750C();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: d */
    public final void mo18384d(Handler handler, AbstractC2222g0 abstractC2222g0) {
        C2445f.m17560e(handler);
        C2445f.m17560e(abstractC2222g0);
        this.f9514c.m18460a(handler, abstractC2222g0);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: e */
    public final void mo18383e(AbstractC2222g0 abstractC2222g0) {
        this.f9514c.m18464C(abstractC2222g0);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: f */
    public final void mo18382f(AbstractC2216e0.AbstractC2218b abstractC2218b) {
        boolean z = !this.f9513b.isEmpty();
        this.f9513b.remove(abstractC2218b);
        if (!z || !this.f9513b.isEmpty()) {
            return;
        }
        mo18285x();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: i */
    public final void mo18381i(Handler handler, AbstractC1843w abstractC1843w) {
        C2445f.m17560e(handler);
        C2445f.m17560e(abstractC1843w);
        this.f9515d.m19637a(handler, abstractC1843w);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: m */
    public /* synthetic */ boolean mo18192m() {
        return C2214d0.m18475b(this);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: o */
    public /* synthetic */ AbstractC2539y1 mo18191o() {
        return C2214d0.m18476a(this);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: p */
    public final void mo18380p(AbstractC2216e0.AbstractC2218b abstractC2218b, AbstractC4539l0 abstractC4539l0) {
        Looper myLooper = Looper.myLooper();
        Looper looper = this.f9516e;
        C2445f.m17564a(looper == null || looper == myLooper);
        AbstractC2539y1 abstractC2539y1 = this.f9517f;
        this.f9512a.add(abstractC2218b);
        if (this.f9516e == null) {
            this.f9516e = myLooper;
            this.f9513b.add(abstractC2218b);
            mo11751A(abstractC4539l0);
        } else if (abstractC2539y1 == null) {
        } else {
            mo18379q(abstractC2218b);
            abstractC2218b.mo18473a(this, abstractC2539y1);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: q */
    public final void mo18379q(AbstractC2216e0.AbstractC2218b abstractC2218b) {
        C2445f.m17560e(this.f9516e);
        boolean isEmpty = this.f9513b.isEmpty();
        this.f9513b.add(abstractC2218b);
        if (isEmpty) {
            mo18284y();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: r */
    public final AbstractC1843w.C1844a m18378r(int i, AbstractC2216e0.C2217a c2217a) {
        return this.f9515d.m19618t(i, c2217a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: s */
    public final AbstractC1843w.C1844a m18377s(AbstractC2216e0.C2217a c2217a) {
        return this.f9515d.m19618t(0, c2217a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: u */
    public final AbstractC2222g0.C2223a m18376u(int i, AbstractC2216e0.C2217a c2217a, long j) {
        return this.f9514c.m18461F(i, c2217a, j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: v */
    public final AbstractC2222g0.C2223a m18375v(AbstractC2216e0.C2217a c2217a) {
        return this.f9514c.m18461F(0, c2217a, 0L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: w */
    public final AbstractC2222g0.C2223a m18374w(AbstractC2216e0.C2217a c2217a, long j) {
        C2445f.m17560e(c2217a);
        return this.f9514c.m18461F(0, c2217a, j);
    }

    /* renamed from: x */
    protected void mo18285x() {
    }

    /* renamed from: y */
    protected void mo18284y() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: z */
    public final boolean m18373z() {
        return !this.f9513b.isEmpty();
    }
}
