package io.reactivex.internal.schedulers;

import io.reactivex.AbstractC17743ah;
import io.reactivex.annotations.AbstractC17758e;
import java.util.concurrent.ThreadFactory;

/* renamed from: io.reactivex.internal.schedulers.f */
/* loaded from: classes3.dex */
public final class C18491f extends AbstractC17743ah {

    /* renamed from: b */
    final ThreadFactory f58873b;

    /* renamed from: c */
    private static final String f58870c = "RxNewThreadScheduler";

    /* renamed from: e */
    private static final String f58872e = "rx2.newthread-priority";

    /* renamed from: d */
    private static final RxThreadFactory f58871d = new RxThreadFactory(f58870c, Math.max(1, Math.min(10, Integer.getInteger(f58872e, 5).intValue())));

    public C18491f() {
        this(f58871d);
    }

    public C18491f(ThreadFactory threadFactory) {
        this.f58873b = threadFactory;
    }

    @Override // io.reactivex.AbstractC17743ah
    @AbstractC17758e
    /* renamed from: b */
    public AbstractC17743ah.AbstractC17746c mo16608b() {
        return new C18492g(this.f58873b);
    }
}
