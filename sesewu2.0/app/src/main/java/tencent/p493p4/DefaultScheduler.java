package tencent.p493p4;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import tencent.p307j4.EventInternal;
import tencent.p307j4.TransportContext;
import tencent.p307j4.TransportRuntime;
import tencent.p338k4.BackendRegistry;
import tencent.p338k4.TransportBackend;
import tencent.p524q4.WorkScheduler;
import tencent.p555r4.EventStore;
import tencent.p583s1.outline;
import tencent.p586s4.SynchronizationGuard;
import tencent.p653u9.C5585b;

/* renamed from: tencent.p4.c */
/* loaded from: classes.dex */
public class DefaultScheduler implements Scheduler {

    /* renamed from: f */
    public static final Logger f16932f = Logger.getLogger(TransportRuntime.class.getName());

    /* renamed from: a */
    public final WorkScheduler f16933a;

    /* renamed from: b */
    public final Executor f16934b;

    /* renamed from: c */
    public final BackendRegistry f16935c;

    /* renamed from: d */
    public final EventStore f16936d;

    /* renamed from: e */
    public final SynchronizationGuard f16937e;

    public DefaultScheduler(Executor executor, BackendRegistry eVar, WorkScheduler xVar, EventStore a0Var, SynchronizationGuard bVar) {
        this.f16934b = executor;
        this.f16935c = eVar;
        this.f16933a = xVar;
        this.f16936d = a0Var;
        this.f16937e = bVar;
    }

    @Override // tencent.p493p4.Scheduler
    /* renamed from: a */
    public void mo5032a(final TransportContext pVar, final EventInternal lVar, final C5585b bVar) {
        this.f16934b.execute(new Runnable() { // from class: tencent.p4.a
            @Override // java.lang.Runnable
            public final void run() {
                final DefaultScheduler cVar = DefaultScheduler.this;
                final TransportContext pVar2 = pVar;
                C5585b bVar2 = bVar;
                EventInternal lVar2 = lVar;
                Objects.requireNonNull(cVar);
                try {
                    TransportBackend b = cVar.f16935c.mo7496b(pVar2.mo7839b());
                    if (b == null) {
                        String format = String.format("Transport backend '%s' is not registered", pVar2.mo7839b());
                        DefaultScheduler.f16932f.warning(format);
                        bVar2.f21267a.m3368a(new IllegalArgumentException(format));
                    } else {
                        final EventInternal a = b.mo7494a(lVar2);
                        cVar.f16937e.mo3587b(new SynchronizationGuard.AbstractC5255a() { // from class: tencent.p4.b
                            @Override // tencent.p586s4.SynchronizationGuard.AbstractC5255a
                            /* renamed from: S */
                            public final Object mo3586S() {
                                DefaultScheduler cVar2 = DefaultScheduler.this;
                                TransportContext pVar3 = pVar2;
                                cVar2.f16936d.mo4438E(pVar3, a);
                                cVar2.f16933a.mo4722a(pVar3, 1);
                                return null;
                            }
                        });
                        bVar2.m3077a(null);
                    }
                } catch (Exception e) {
                    Logger logger = DefaultScheduler.f16932f;
                    StringBuilder T = outline.m3646T("Error scheduling event ");
                    T.append(e.getMessage());
                    logger.warning(T.toString());
                    bVar2.f21267a.m3368a(e);
                }
            }
        });
    }
}
