package p393d.p394a.p401r.p411g;

import java.util.concurrent.ThreadFactory;
import p393d.p394a.AbstractC6888k;

/* renamed from: d.a.r.g.d */
/* loaded from: classes2.dex */
public final class C7005d extends AbstractC6888k {

    /* renamed from: b */
    private static final ThreadFactoryC7007f f26117b = new ThreadFactoryC7007f("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())));

    /* renamed from: c */
    final ThreadFactory f26118c;

    public C7005d() {
        this(f26117b);
    }

    public C7005d(ThreadFactory threadFactory) {
        this.f26118c = threadFactory;
    }

    @Override // p393d.p394a.AbstractC6888k
    /* renamed from: a */
    public AbstractC6888k.AbstractC6890b mo24614a() {
        return new C7006e(this.f26118c);
    }
}
