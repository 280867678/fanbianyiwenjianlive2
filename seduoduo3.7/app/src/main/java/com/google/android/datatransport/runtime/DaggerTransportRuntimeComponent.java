package com.google.android.datatransport.runtime;

import android.content.Context;
import com.google.android.datatransport.runtime.TransportRuntimeComponent;
import com.google.android.datatransport.runtime.backends.CreationContextFactory_Factory;
import com.google.android.datatransport.runtime.backends.MetadataBackendRegistry_Factory;
import com.google.android.datatransport.runtime.scheduling.DefaultScheduler;
import com.google.android.datatransport.runtime.scheduling.DefaultScheduler_Factory;
import com.google.android.datatransport.runtime.scheduling.SchedulingConfigModule_ConfigFactory;
import com.google.android.datatransport.runtime.scheduling.SchedulingModule_WorkSchedulerFactory;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader_Factory;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer_Factory;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStoreModule_DbNameFactory;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStoreModule_SchemaVersionFactory;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStoreModule_StoreConfigFactory;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore_Factory;
import com.google.android.datatransport.runtime.scheduling.persistence.SchemaManager_Factory;
import com.google.android.datatransport.runtime.time.TimeModule_EventClockFactory;
import com.google.android.datatransport.runtime.time.TimeModule_UptimeClockFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.InstanceFactory;
import dagger.internal.Preconditions;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* loaded from: classes.dex */
public final class DaggerTransportRuntimeComponent extends TransportRuntimeComponent {

    /* renamed from: a */
    public Provider<Executor> f13470a;

    /* renamed from: b */
    public Provider<Context> f13471b;

    /* renamed from: c */
    public Provider f13472c;

    /* renamed from: d */
    public Provider f13473d;

    /* renamed from: e */
    public Provider f13474e;

    /* renamed from: f */
    public Provider<SQLiteEventStore> f13475f;

    /* renamed from: g */
    public Provider<SchedulerConfig> f13476g;

    /* renamed from: h */
    public Provider<WorkScheduler> f13477h;

    /* renamed from: i */
    public Provider<DefaultScheduler> f13478i;

    /* renamed from: j */
    public Provider<Uploader> f13479j;

    /* renamed from: k */
    public Provider<WorkInitializer> f13480k;

    /* renamed from: l */
    public Provider<TransportRuntime> f13481l;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class Builder implements TransportRuntimeComponent.Builder {

        /* renamed from: a */
        public Context f13482a;

        public Builder() {
        }

        @Override // com.google.android.datatransport.runtime.TransportRuntimeComponent.Builder
        public TransportRuntimeComponent build() {
            Preconditions.m6126a(this.f13482a, Context.class);
            return new DaggerTransportRuntimeComponent(this.f13482a);
        }

        @Override // com.google.android.datatransport.runtime.TransportRuntimeComponent.Builder
        /* renamed from: a */
        public Builder mo31027a(Context context) {
            Preconditions.m6127a(context);
            this.f13482a = context;
            return this;
        }
    }

    /* renamed from: c */
    public static TransportRuntimeComponent.Builder m31091c() {
        return new Builder();
    }

    /* renamed from: a */
    public final void m31092a(Context context) {
        this.f13470a = DoubleCheck.m6129b(ExecutionModule_ExecutorFactory.m31063a());
        this.f13471b = InstanceFactory.m6128a(context);
        this.f13472c = CreationContextFactory_Factory.m31008a(this.f13471b, TimeModule_EventClockFactory.m30827a(), TimeModule_UptimeClockFactory.m30825a());
        this.f13473d = DoubleCheck.m6129b(MetadataBackendRegistry_Factory.m31002a(this.f13471b, this.f13472c));
        this.f13474e = SchemaManager_Factory.m30831a(this.f13471b, EventStoreModule_DbNameFactory.m30916a(), EventStoreModule_SchemaVersionFactory.m30914a());
        this.f13475f = DoubleCheck.m6129b(SQLiteEventStore_Factory.m30844a(TimeModule_EventClockFactory.m30827a(), TimeModule_UptimeClockFactory.m30825a(), EventStoreModule_StoreConfigFactory.m30912a(), this.f13474e));
        this.f13476g = SchedulingConfigModule_ConfigFactory.m30983a(TimeModule_EventClockFactory.m30827a());
        this.f13477h = SchedulingModule_WorkSchedulerFactory.m30980a(this.f13471b, this.f13475f, this.f13476g, TimeModule_UptimeClockFactory.m30825a());
        Provider<Executor> provider = this.f13470a;
        Provider provider2 = this.f13473d;
        Provider<WorkScheduler> provider3 = this.f13477h;
        Provider<SQLiteEventStore> provider4 = this.f13475f;
        this.f13478i = DefaultScheduler_Factory.m30987a(provider, provider2, provider3, provider4, provider4);
        Provider<Context> provider5 = this.f13471b;
        Provider provider6 = this.f13473d;
        Provider<SQLiteEventStore> provider7 = this.f13475f;
        this.f13479j = Uploader_Factory.m30939a(provider5, provider6, provider7, this.f13477h, this.f13470a, provider7, TimeModule_EventClockFactory.m30827a());
        Provider<Executor> provider8 = this.f13470a;
        Provider<SQLiteEventStore> provider9 = this.f13475f;
        this.f13480k = WorkInitializer_Factory.m30933a(provider8, provider9, this.f13477h, provider9);
        this.f13481l = DoubleCheck.m6129b(TransportRuntime_Factory.m31026a(TimeModule_EventClockFactory.m30827a(), TimeModule_UptimeClockFactory.m30825a(), this.f13478i, this.f13479j, this.f13480k));
    }

    @Override // com.google.android.datatransport.runtime.TransportRuntimeComponent
    /* renamed from: b */
    public TransportRuntime mo31028b() {
        return this.f13481l.get();
    }

    public DaggerTransportRuntimeComponent(Context context) {
        m31092a(context);
    }

    @Override // com.google.android.datatransport.runtime.TransportRuntimeComponent
    /* renamed from: a */
    public EventStore mo31029a() {
        return this.f13475f.get();
    }
}
