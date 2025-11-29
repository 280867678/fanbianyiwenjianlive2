package p397d.p398a.p405r.p415g;

import java.util.concurrent.ThreadFactory;
import p397d.p398a.AbstractC7257k;

/* renamed from: d.a.r.g.d */
/* loaded from: classes2.dex */
public final class C7374d extends AbstractC7257k {

    /* renamed from: b */
    private static final ThreadFactoryC7376f f29724b = new ThreadFactoryC7376f("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())));

    /* renamed from: c */
    final ThreadFactory f29725c;

    public C7374d() {
        this(f29724b);
    }

    public C7374d(ThreadFactory threadFactory) {
        this.f29725c = threadFactory;
    }

    @Override // p397d.p398a.AbstractC7257k
    /* renamed from: a */
    public AbstractC7257k.AbstractC7259b mo2446a() {
        return new C7375e(this.f29725c);
    }
}
