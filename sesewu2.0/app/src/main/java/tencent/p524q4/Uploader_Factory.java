package tencent.p524q4;

import android.content.Context;
import java.util.concurrent.Executor;
import tencent.p338k4.BackendRegistry;
import tencent.p424ms.AbstractC3317a;
import tencent.p555r4.ClientHealthMetricsStore;
import tencent.p555r4.EventStore;
import tencent.p586s4.SynchronizationGuard;
import tencent.p617t4.Clock;

/* renamed from: tencent.q4.u */
/* loaded from: classes.dex */
public final class Uploader_Factory implements Object<Uploader> {

    /* renamed from: a */
    public final AbstractC3317a<Context> f17717a;

    /* renamed from: b */
    public final AbstractC3317a<BackendRegistry> f17718b;

    /* renamed from: c */
    public final AbstractC3317a<EventStore> f17719c;

    /* renamed from: d */
    public final AbstractC3317a<WorkScheduler> f17720d;

    /* renamed from: e */
    public final AbstractC3317a<Executor> f17721e;

    /* renamed from: f */
    public final AbstractC3317a<SynchronizationGuard> f17722f;

    /* renamed from: g */
    public final AbstractC3317a<Clock> f17723g;

    /* renamed from: h */
    public final AbstractC3317a<Clock> f17724h;

    /* renamed from: i */
    public final AbstractC3317a<ClientHealthMetricsStore> f17725i;

    public Uploader_Factory(AbstractC3317a<Context> aVar, AbstractC3317a<BackendRegistry> aVar2, AbstractC3317a<EventStore> aVar3, AbstractC3317a<WorkScheduler> aVar4, AbstractC3317a<Executor> aVar5, AbstractC3317a<SynchronizationGuard> aVar6, AbstractC3317a<Clock> aVar7, AbstractC3317a<Clock> aVar8, AbstractC3317a<ClientHealthMetricsStore> aVar9) {
        this.f17717a = aVar;
        this.f17718b = aVar2;
        this.f17719c = aVar3;
        this.f17720d = aVar4;
        this.f17721e = aVar5;
        this.f17722f = aVar6;
        this.f17723g = aVar7;
        this.f17724h = aVar8;
        this.f17725i = aVar9;
    }

    public Object get() {
        return new Uploader(this.f17717a.get(), this.f17718b.get(), this.f17719c.get(), this.f17720d.get(), this.f17721e.get(), this.f17722f.get(), this.f17723g.get(), this.f17724h.get(), this.f17725i.get());
    }
}
