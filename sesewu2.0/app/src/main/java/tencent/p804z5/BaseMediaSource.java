package tencent.p804z5;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import tencent.p056b5.DrmSessionEventListener;
import tencent.p679v4.Timeline;
import tencent.p681v6.C5817h0;
import tencent.p712w6.TransferListener;
import tencent.p804z5.AbstractC7134d0;
import tencent.p804z5.MediaSourceEventListener;

/* renamed from: tencent.z5.m */
/* loaded from: classes.dex */
public abstract class BaseMediaSource implements AbstractC7134d0 {

    /* renamed from: a */
    public final ArrayList<AbstractC7134d0.AbstractC7136b> f27160a = new ArrayList<>(1);

    /* renamed from: b */
    public final HashSet<AbstractC7134d0.AbstractC7136b> f27161b = new HashSet<>(1);

    /* renamed from: c */
    public final MediaSourceEventListener.C7138a f27162c = new MediaSourceEventListener.C7138a();

    /* renamed from: d */
    public final DrmSessionEventListener.C1030a f27163d = new DrmSessionEventListener.C1030a();

    /* renamed from: e */
    public Looper f27164e;

    /* renamed from: f */
    public Timeline f27165f;

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: b */
    public final void mo274b(Handler handler, DrmSessionEventListener wVar) {
        DrmSessionEventListener.C1030a aVar = this.f27163d;
        Objects.requireNonNull(aVar);
        aVar.f5852c.add(new DrmSessionEventListener.C1030a.C1031a(handler, wVar));
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: c */
    public final void mo273c(DrmSessionEventListener wVar) {
        DrmSessionEventListener.C1030a aVar = this.f27163d;
        Iterator<DrmSessionEventListener.C1030a.C1031a> it = aVar.f5852c.iterator();
        while (it.hasNext()) {
            DrmSessionEventListener.C1030a.C1031a next = it.next();
            if (next.f5854b == wVar) {
                aVar.f5852c.remove(next);
            }
        }
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: h */
    public final void mo272h(AbstractC7134d0.AbstractC7136b bVar, TransferListener d0Var) {
        Looper myLooper = Looper.myLooper();
        Looper looper = this.f27164e;
        C5817h0.m2460f(looper == null || looper == myLooper);
        Timeline z1Var = this.f27165f;
        this.f27160a.add(bVar);
        if (this.f27164e == null) {
            this.f27164e = myLooper;
            this.f27161b.add(bVar);
            mo198w(d0Var);
        } else if (z1Var != null) {
            mo271i(bVar);
            bVar.mo357a(this, z1Var);
        }
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: i */
    public final void mo271i(AbstractC7134d0.AbstractC7136b bVar) {
        Objects.requireNonNull(this.f27164e);
        boolean isEmpty = this.f27161b.isEmpty();
        this.f27161b.add(bVar);
        if (isEmpty) {
            mo248v();
        }
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: j */
    public final void mo270j(AbstractC7134d0.AbstractC7136b bVar) {
        this.f27160a.remove(bVar);
        if (this.f27160a.isEmpty()) {
            this.f27164e = null;
            this.f27165f = null;
            this.f27161b.clear();
            mo197y();
            return;
        }
        mo267q(bVar);
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: m */
    public final void mo269m(Handler handler, MediaSourceEventListener e0Var) {
        MediaSourceEventListener.C7138a aVar = this.f27162c;
        Objects.requireNonNull(aVar);
        aVar.f27013c.add(new MediaSourceEventListener.C7138a.C7139a(handler, e0Var));
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: n */
    public final void mo268n(MediaSourceEventListener e0Var) {
        MediaSourceEventListener.C7138a aVar = this.f27162c;
        Iterator<MediaSourceEventListener.C7138a.C7139a> it = aVar.f27013c.iterator();
        while (it.hasNext()) {
            MediaSourceEventListener.C7138a.C7139a next = it.next();
            if (next.f27016b == e0Var) {
                aVar.f27013c.remove(next);
            }
        }
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: q */
    public final void mo267q(AbstractC7134d0.AbstractC7136b bVar) {
        boolean z = !this.f27161b.isEmpty();
        this.f27161b.remove(bVar);
        if (z && this.f27161b.isEmpty()) {
            mo249u();
        }
    }

    /* renamed from: s */
    public final DrmSessionEventListener.C1030a m266s(AbstractC7134d0.C7135a aVar) {
        return this.f27163d.m9752g(0, null);
    }

    /* renamed from: t */
    public final MediaSourceEventListener.C7138a m265t(AbstractC7134d0.C7135a aVar) {
        return this.f27162c.m339r(0, null, 0L);
    }

    /* renamed from: u */
    public void mo249u() {
    }

    /* renamed from: v */
    public void mo248v() {
    }

    /* renamed from: w */
    public abstract void mo198w(TransferListener d0Var);

    /* renamed from: x */
    public final void m264x(Timeline z1Var) {
        this.f27165f = z1Var;
        Iterator<AbstractC7134d0.AbstractC7136b> it = this.f27160a.iterator();
        while (it.hasNext()) {
            it.next().mo357a(this, z1Var);
        }
    }

    /* renamed from: y */
    public abstract void mo197y();
}
