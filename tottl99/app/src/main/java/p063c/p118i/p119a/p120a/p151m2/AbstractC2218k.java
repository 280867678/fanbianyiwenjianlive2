package p063c.p118i.p119a.p120a.p151m2;

import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.upstream.AbstractC4517l0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p063c.p118i.p119a.p120a.AbstractC2521y1;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1825w;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.m2.k */
/* loaded from: classes.dex */
public abstract class AbstractC2218k implements AbstractC2198e0 {

    /* renamed from: a */
    private final ArrayList<AbstractC2198e0.AbstractC2200b> f9506a = new ArrayList<>(1);

    /* renamed from: b */
    private final HashSet<AbstractC2198e0.AbstractC2200b> f9507b = new HashSet<>(1);

    /* renamed from: c */
    private final AbstractC2204g0.C2205a f9508c = new AbstractC2204g0.C2205a();

    /* renamed from: d */
    private final AbstractC1825w.C1826a f9509d = new AbstractC1825w.C1826a();

    /* renamed from: e */
    private Looper f9510e;

    /* renamed from: f */
    private AbstractC2521y1 f9511f;

    /* renamed from: A */
    protected abstract void mo8377A(AbstractC4517l0 abstractC4517l0);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: B */
    public final void mo8378B(AbstractC2521y1 abstractC2521y1) {
        this.f9511f = abstractC2521y1;
        Iterator<AbstractC2198e0.AbstractC2200b> it = this.f9506a.iterator();
        while (it.hasNext()) {
            it.next().mo6961a(this, abstractC2521y1);
        }
    }

    /* renamed from: C */
    protected abstract void mo8379C();

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: b */
    public final void mo8301b(AbstractC2198e0.AbstractC2200b abstractC2200b) {
        this.f9506a.remove(abstractC2200b);
        if (!this.f9506a.isEmpty()) {
            mo8304f(abstractC2200b);
            return;
        }
        this.f9510e = null;
        this.f9511f = null;
        this.f9507b.clear();
        mo8379C();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: d */
    public final void mo8302d(Handler handler, AbstractC2204g0 abstractC2204g0) {
        C2427f.m11766e(handler);
        C2427f.m11766e(abstractC2204g0);
        this.f9508c.mo8322a(handler, abstractC2204g0);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: e */
    public final void mo8303e(AbstractC2204g0 abstractC2204g0) {
        this.f9508c.mo8318C(abstractC2204g0);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: f */
    public final void mo8304f(AbstractC2198e0.AbstractC2200b abstractC2200b) {
        boolean z = !this.f9507b.isEmpty();
        this.f9507b.remove(abstractC2200b);
        if (!z || !this.f9507b.isEmpty()) {
            return;
        }
        mo8385x();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: i */
    public final void mo8306i(Handler handler, AbstractC1825w abstractC1825w) {
        C2427f.m11766e(handler);
        C2427f.m11766e(abstractC1825w);
        this.f9509d.mo7545a(handler, abstractC1825w);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: m */
    public /* synthetic */ boolean mo8308m() {
        return C2196d0.m10483b(this);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: o */
    public /* synthetic */ AbstractC2521y1 mo8310o() {
        return C2196d0.m10482a(this);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: p */
    public final void mo8311p(AbstractC2198e0.AbstractC2200b abstractC2200b, AbstractC4517l0 abstractC4517l0) {
        Looper myLooper = Looper.myLooper();
        Looper looper = this.f9510e;
        C2427f.m11762a(looper == null || looper == myLooper);
        AbstractC2521y1 abstractC2521y1 = this.f9511f;
        this.f9506a.add(abstractC2200b);
        if (this.f9510e == null) {
            this.f9510e = myLooper;
            this.f9507b.add(abstractC2200b);
            mo8377A(abstractC4517l0);
        } else if (abstractC2521y1 == null) {
        } else {
            mo8312q(abstractC2200b);
            abstractC2200b.mo6961a(this, abstractC2521y1);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: q */
    public final void mo8312q(AbstractC2198e0.AbstractC2200b abstractC2200b) {
        C2427f.m11766e(this.f9510e);
        boolean isEmpty = this.f9507b.isEmpty();
        this.f9507b.add(abstractC2200b);
        if (isEmpty) {
            mo8386y();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: r */
    public final AbstractC1825w.C1826a mo8380r(int i, AbstractC2198e0.C2199a c2199a) {
        return this.f9509d.mo7558t(i, c2199a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: s */
    public final AbstractC1825w.C1826a mo8381s(AbstractC2198e0.C2199a c2199a) {
        return this.f9509d.mo7558t(0, c2199a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: u */
    public final AbstractC2204g0.C2205a mo8382u(int i, AbstractC2198e0.C2199a c2199a, long j) {
        return this.f9508c.mo8321F(i, c2199a, j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: v */
    public final AbstractC2204g0.C2205a mo8383v(AbstractC2198e0.C2199a c2199a) {
        return this.f9508c.mo8321F(0, c2199a, 0L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: w */
    public final AbstractC2204g0.C2205a mo8384w(AbstractC2198e0.C2199a c2199a, long j) {
        C2427f.m11766e(c2199a);
        return this.f9508c.mo8321F(0, c2199a, j);
    }

    /* renamed from: x */
    protected void mo8385x() {
    }

    /* renamed from: y */
    protected void mo8386y() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: z */
    public final boolean mo8387z() {
        return !this.f9507b.isEmpty();
    }
}
