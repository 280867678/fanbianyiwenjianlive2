package tencent.p307j4;

import android.content.Context;
import java.util.Objects;
import java.util.concurrent.Executor;
import tencent.p307j4.ExecutionModule_ExecutorFactory;
import tencent.p338k4.CreationContextFactory_Factory;
import tencent.p338k4.MetadataBackendRegistry_Factory;
import tencent.p400m4.DoubleCheck;
import tencent.p400m4.InstanceFactory;
import tencent.p424ms.AbstractC3317a;
import tencent.p493p4.DefaultScheduler;
import tencent.p493p4.DefaultScheduler_Factory;
import tencent.p493p4.SchedulingConfigModule_ConfigFactory;
import tencent.p493p4.SchedulingModule_WorkSchedulerFactory;
import tencent.p524q4.SchedulerConfig;
import tencent.p524q4.Uploader;
import tencent.p524q4.Uploader_Factory;
import tencent.p524q4.WorkInitializer;
import tencent.p524q4.WorkInitializer_Factory;
import tencent.p524q4.WorkScheduler;
import tencent.p555r4.EventStoreModule_DbNameFactory;
import tencent.p555r4.EventStoreModule_PackageNameFactory;
import tencent.p555r4.EventStoreModule_SchemaVersionFactory;
import tencent.p555r4.EventStoreModule_StoreConfigFactory;
import tencent.p555r4.SQLiteEventStore;
import tencent.p555r4.SQLiteEventStore_Factory;
import tencent.p555r4.SchemaManager_Factory;
import tencent.p617t4.TimeModule_EventClockFactory;
import tencent.p617t4.TimeModule_UptimeClockFactory;

/* renamed from: tencent.j4.j */
/* loaded from: classes.dex */
public final class DaggerTransportRuntimeComponent extends TransportRuntimeComponent {

    /* renamed from: a */
    public AbstractC3317a<Executor> f11460a;

    /* renamed from: b */
    public AbstractC3317a<Context> f11461b;

    /* renamed from: c */
    public AbstractC3317a f11462c;

    /* renamed from: d */
    public AbstractC3317a f11463d;

    /* renamed from: e */
    public AbstractC3317a f11464e;

    /* renamed from: f */
    public AbstractC3317a<String> f11465f;

    /* renamed from: g */
    public AbstractC3317a<SQLiteEventStore> f11466g;

    /* renamed from: h */
    public AbstractC3317a<SchedulerConfig> f11467h;

    /* renamed from: i */
    public AbstractC3317a<WorkScheduler> f11468i;

    /* renamed from: j */
    public AbstractC3317a<DefaultScheduler> f11469j;

    /* renamed from: k */
    public AbstractC3317a<Uploader> f11470k;

    /* renamed from: l */
    public AbstractC3317a<WorkInitializer> f11471l;

    /* renamed from: m */
    public AbstractC3317a<TransportRuntime> f11472m;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v7, types: [tencent.m4.a] */
    public DaggerTransportRuntimeComponent(Context context, C2584a aVar) {
        AbstractC3317a aVar2 = ExecutionModule_ExecutorFactory.C2586a.f11475a;
        Object obj = DoubleCheck.f13648c;
        this.f11460a = !(aVar2 instanceof DoubleCheck) ? new DoubleCheck(aVar2) : aVar2;
        Objects.requireNonNull(context, "instance cannot be null");
        InstanceFactory bVar = new InstanceFactory(context);
        this.f11461b = bVar;
        TimeModule_EventClockFactory bVar2 = TimeModule_EventClockFactory.C5392a.f20452a;
        TimeModule_UptimeClockFactory cVar = TimeModule_UptimeClockFactory.C5393a.f20453a;
        CreationContextFactory_Factory jVar = new CreationContextFactory_Factory(bVar, bVar2, cVar);
        this.f11462c = jVar;
        AbstractC3317a lVar = new MetadataBackendRegistry_Factory(bVar, jVar);
        this.f11463d = !(lVar instanceof DoubleCheck) ? new DoubleCheck(lVar) : lVar;
        AbstractC3317a<Context> aVar3 = this.f11461b;
        SchemaManager_Factory k0Var = new SchemaManager_Factory(aVar3, EventStoreModule_DbNameFactory.C4730a.f18490a, EventStoreModule_SchemaVersionFactory.C4733a.f18495a);
        this.f11464e = k0Var;
        EventStoreModule_PackageNameFactory d0Var = new EventStoreModule_PackageNameFactory(aVar3);
        this.f11465f = d0Var;
        SQLiteEventStore_Factory i0Var = new SQLiteEventStore_Factory(bVar2, cVar, EventStoreModule_StoreConfigFactory.C4735a.f18498a, k0Var, d0Var);
        i0Var = !(i0Var instanceof DoubleCheck) ? new DoubleCheck(i0Var) : i0Var;
        this.f11466g = i0Var;
        SchedulingConfigModule_ConfigFactory fVar = new SchedulingConfigModule_ConfigFactory(bVar2);
        this.f11467h = fVar;
        AbstractC3317a<Context> aVar4 = this.f11461b;
        SchedulingModule_WorkSchedulerFactory gVar = new SchedulingModule_WorkSchedulerFactory(aVar4, i0Var, fVar, cVar);
        this.f11468i = gVar;
        AbstractC3317a<Executor> aVar5 = this.f11460a;
        AbstractC3317a aVar6 = this.f11463d;
        DefaultScheduler_Factory dVar = new DefaultScheduler_Factory(aVar5, aVar6, gVar, i0Var, i0Var);
        this.f11469j = dVar;
        Uploader_Factory uVar = new Uploader_Factory(aVar4, aVar6, i0Var, gVar, aVar5, i0Var, bVar2, cVar, i0Var);
        this.f11470k = uVar;
        WorkInitializer_Factory wVar = new WorkInitializer_Factory(aVar5, i0Var, gVar, i0Var);
        this.f11471l = wVar;
        AbstractC3317a vVar = new TransportRuntime_Factory(bVar2, cVar, dVar, uVar, wVar);
        this.f11472m = !(vVar instanceof DoubleCheck) ? new DoubleCheck(vVar) : vVar;
    }
}
