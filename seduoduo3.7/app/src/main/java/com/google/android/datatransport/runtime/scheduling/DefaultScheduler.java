package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.TransportScheduleCallback;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.TransportRuntime;
import com.google.android.datatransport.runtime.backends.BackendRegistry;
import com.google.android.datatransport.runtime.backends.TransportBackend;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import javax.inject.Inject;

/* loaded from: classes.dex */
public class DefaultScheduler implements Scheduler {

    /* renamed from: a */
    public static final Logger f13534a = Logger.getLogger(TransportRuntime.class.getName());

    /* renamed from: b */
    public final WorkScheduler f13535b;

    /* renamed from: c */
    public final Executor f13536c;

    /* renamed from: d */
    public final BackendRegistry f13537d;

    /* renamed from: e */
    public final EventStore f13538e;

    /* renamed from: f */
    public final SynchronizationGuard f13539f;

    @Inject
    public DefaultScheduler(Executor executor, BackendRegistry backendRegistry, WorkScheduler workScheduler, EventStore eventStore, SynchronizationGuard synchronizationGuard) {
        this.f13536c = executor;
        this.f13537d = backendRegistry;
        this.f13535b = workScheduler;
        this.f13538e = eventStore;
        this.f13539f = synchronizationGuard;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.Scheduler
    /* renamed from: a */
    public void mo30986a(TransportContext transportContext, EventInternal eventInternal, TransportScheduleCallback transportScheduleCallback) {
        this.f13536c.execute(DefaultScheduler$$Lambda$1.m30989a(this, transportContext, transportScheduleCallback, eventInternal));
    }

    /* renamed from: a */
    public static /* synthetic */ void m30991a(DefaultScheduler defaultScheduler, TransportContext transportContext, TransportScheduleCallback transportScheduleCallback, EventInternal eventInternal) {
        try {
            TransportBackend a = defaultScheduler.f13537d.mo31007a(transportContext.mo31046b());
            if (a == null) {
                String format = String.format("Transport backend '%s' is not registered", transportContext.mo31046b());
                f13534a.warning(format);
                transportScheduleCallback.mo15706a(new IllegalArgumentException(format));
                return;
            }
            defaultScheduler.f13539f.mo30830a(DefaultScheduler$$Lambda$2.m30988a(defaultScheduler, transportContext, a.mo31001a(eventInternal)));
            transportScheduleCallback.mo15706a(null);
        } catch (Exception e) {
            Logger logger = f13534a;
            logger.warning("Error scheduling event " + e.getMessage());
            transportScheduleCallback.mo15706a(e);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ Object m30990a(DefaultScheduler defaultScheduler, TransportContext transportContext, EventInternal eventInternal) {
        defaultScheduler.f13538e.mo30893a(transportContext, eventInternal);
        defaultScheduler.f13535b.mo30932a(transportContext, 1);
        return null;
    }
}
