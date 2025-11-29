package org.eclipse.jetty.p561io;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import org.eclipse.jetty.p561io.Buffers;

/* renamed from: org.eclipse.jetty.io.p */
/* loaded from: classes.dex */
public class C20607p extends AbstractC20585b {

    /* renamed from: j */
    private final int f64000j;

    /* renamed from: k */
    private final boolean f64001k;

    /* renamed from: l */
    private final boolean f64002l;

    /* renamed from: i */
    private final AtomicInteger f63999i = new AtomicInteger();

    /* renamed from: f */
    private final Queue<AbstractC20592e> f63996f = new ConcurrentLinkedQueue();

    /* renamed from: g */
    private final Queue<AbstractC20592e> f63997g = new ConcurrentLinkedQueue();

    /* renamed from: h */
    private final Queue<AbstractC20592e> f63998h = new ConcurrentLinkedQueue();

    public C20607p(Buffers.Type type, int i, Buffers.Type type2, int i2, Buffers.Type type3, int i3) {
        super(type, i, type2, i2, type3);
        boolean z = true;
        this.f64001k = type == type3;
        this.f64002l = type2 != type3 ? false : z;
        this.f64000j = i3;
    }

    @Override // org.eclipse.jetty.p561io.Buffers
    /* renamed from: e */
    public AbstractC20592e mo5371e() {
        AbstractC20592e poll = this.f63996f.poll();
        if (poll == null) {
            return m5487c();
        }
        this.f63999i.decrementAndGet();
        return poll;
    }

    @Override // org.eclipse.jetty.p561io.Buffers
    /* renamed from: f */
    public AbstractC20592e mo5370f() {
        AbstractC20592e poll = this.f63997g.poll();
        if (poll == null) {
            return m5486d();
        }
        this.f63999i.decrementAndGet();
        return poll;
    }

    @Override // org.eclipse.jetty.p561io.Buffers
    /* renamed from: b */
    public AbstractC20592e mo5373b(int i) {
        if (this.f64001k && i == m5489b()) {
            return mo5371e();
        }
        if (this.f64002l && i == m5492a()) {
            return mo5370f();
        }
        AbstractC20592e poll = this.f63998h.poll();
        while (poll != null && poll.mo5364B() != i) {
            this.f63999i.decrementAndGet();
            poll = this.f63998h.poll();
        }
        if (poll == null) {
            return m5491a(i);
        }
        this.f63999i.decrementAndGet();
        return poll;
    }

    @Override // org.eclipse.jetty.p561io.Buffers
    /* renamed from: c */
    public void mo5372c(AbstractC20592e eVar) {
        eVar.mo5355g();
        if (!eVar.mo5351n() && !eVar.mo5442l()) {
            if (this.f63999i.incrementAndGet() > this.f64000j) {
                this.f63999i.decrementAndGet();
            } else if (m5490a(eVar)) {
                this.f63996f.add(eVar);
            } else if (m5488b(eVar)) {
                this.f63997g.add(eVar);
            } else {
                this.f63998h.add(eVar);
            }
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20585b
    public String toString() {
        return String.format("%s [%d/%d@%d,%d/%d@%d,%d/%d@-]", getClass().getSimpleName(), Integer.valueOf(this.f63996f.size()), Integer.valueOf(this.f64000j), Integer.valueOf(this.f63948b), Integer.valueOf(this.f63997g.size()), Integer.valueOf(this.f64000j), Integer.valueOf(this.f63950d), Integer.valueOf(this.f63998h.size()), Integer.valueOf(this.f64000j));
    }
}
