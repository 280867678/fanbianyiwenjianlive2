package tencent.p493p4;

import java.util.concurrent.Executor;
import tencent.p338k4.BackendRegistry;
import tencent.p424ms.AbstractC3317a;
import tencent.p524q4.WorkScheduler;
import tencent.p555r4.EventStore;
import tencent.p586s4.SynchronizationGuard;

/* renamed from: tencent.p4.d */
/* loaded from: classes.dex */
public final class DefaultScheduler_Factory implements Object<DefaultScheduler> {

    /* renamed from: a */
    public final AbstractC3317a<Executor> f16938a;

    /* renamed from: b */
    public final AbstractC3317a<BackendRegistry> f16939b;

    /* renamed from: c */
    public final AbstractC3317a<WorkScheduler> f16940c;

    /* renamed from: d */
    public final AbstractC3317a<EventStore> f16941d;

    /* renamed from: e */
    public final AbstractC3317a<SynchronizationGuard> f16942e;

    public DefaultScheduler_Factory(AbstractC3317a<Executor> aVar, AbstractC3317a<BackendRegistry> aVar2, AbstractC3317a<WorkScheduler> aVar3, AbstractC3317a<EventStore> aVar4, AbstractC3317a<SynchronizationGuard> aVar5) {
        this.f16938a = aVar;
        this.f16939b = aVar2;
        this.f16940c = aVar3;
        this.f16941d = aVar4;
        this.f16942e = aVar5;
    }

    public Object get() {
        return new DefaultScheduler(this.f16938a.get(), this.f16939b.get(), this.f16940c.get(), this.f16941d.get(), this.f16942e.get());
    }
}
