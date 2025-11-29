package tencent.p493p4;

import android.content.Context;
import tencent.p424ms.AbstractC3317a;
import tencent.p524q4.JobInfoScheduler;
import tencent.p524q4.SchedulerConfig;
import tencent.p524q4.WorkScheduler;
import tencent.p555r4.EventStore;
import tencent.p617t4.Clock;

/* renamed from: tencent.p4.g */
/* loaded from: classes.dex */
public final class SchedulingModule_WorkSchedulerFactory implements Object<WorkScheduler> {

    /* renamed from: a */
    public final AbstractC3317a<Context> f16944a;

    /* renamed from: b */
    public final AbstractC3317a<EventStore> f16945b;

    /* renamed from: c */
    public final AbstractC3317a<SchedulerConfig> f16946c;

    /* renamed from: d */
    public final AbstractC3317a<Clock> f16947d;

    public SchedulingModule_WorkSchedulerFactory(AbstractC3317a<Context> aVar, AbstractC3317a<EventStore> aVar2, AbstractC3317a<SchedulerConfig> aVar3, AbstractC3317a<Clock> aVar4) {
        this.f16944a = aVar;
        this.f16945b = aVar2;
        this.f16946c = aVar3;
        this.f16947d = aVar4;
    }

    public Object get() {
        this.f16947d.get();
        return new JobInfoScheduler(this.f16944a.get(), this.f16945b.get(), this.f16946c.get());
    }
}
