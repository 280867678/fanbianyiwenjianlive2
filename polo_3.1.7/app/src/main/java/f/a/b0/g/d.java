package f.a.b0.g;

import f.a.s;
import io.reactivex.internal.schedulers.RxThreadFactory;
import java.util.concurrent.ThreadFactory;

/* compiled from: NewThreadScheduler.java */
/* loaded from: classes2.dex */
public final class d extends s {

    /* renamed from: d  reason: collision with root package name */
    public static final RxThreadFactory f14454d = new RxThreadFactory("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())));

    /* renamed from: c  reason: collision with root package name */
    public final ThreadFactory f14455c;

    public d() {
        this(f14454d);
    }

    @Override // f.a.s
    public s.c a() {
        return new e(this.f14455c);
    }

    public d(ThreadFactory threadFactory) {
        this.f14455c = threadFactory;
    }
}
