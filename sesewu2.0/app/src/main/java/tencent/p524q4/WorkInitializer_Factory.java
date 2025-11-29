package tencent.p524q4;

import java.util.concurrent.Executor;
import tencent.p424ms.AbstractC3317a;
import tencent.p555r4.EventStore;
import tencent.p586s4.SynchronizationGuard;

/* renamed from: tencent.q4.w */
/* loaded from: classes.dex */
public final class WorkInitializer_Factory implements Object<WorkInitializer> {

    /* renamed from: a */
    public final AbstractC3317a<Executor> f17730a;

    /* renamed from: b */
    public final AbstractC3317a<EventStore> f17731b;

    /* renamed from: c */
    public final AbstractC3317a<WorkScheduler> f17732c;

    /* renamed from: d */
    public final AbstractC3317a<SynchronizationGuard> f17733d;

    public WorkInitializer_Factory(AbstractC3317a<Executor> aVar, AbstractC3317a<EventStore> aVar2, AbstractC3317a<WorkScheduler> aVar3, AbstractC3317a<SynchronizationGuard> aVar4) {
        this.f17730a = aVar;
        this.f17731b = aVar2;
        this.f17732c = aVar3;
        this.f17733d = aVar4;
    }

    public Object get() {
        return new WorkInitializer(this.f17730a.get(), this.f17731b.get(), this.f17732c.get(), this.f17733d.get());
    }
}
