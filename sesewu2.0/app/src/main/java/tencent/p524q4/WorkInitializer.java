package tencent.p524q4;

import java.util.concurrent.Executor;
import tencent.p555r4.EventStore;
import tencent.p586s4.SynchronizationGuard;

/* renamed from: tencent.q4.v */
/* loaded from: classes.dex */
public class WorkInitializer {

    /* renamed from: a */
    public final Executor f17726a;

    /* renamed from: b */
    public final EventStore f17727b;

    /* renamed from: c */
    public final WorkScheduler f17728c;

    /* renamed from: d */
    public final SynchronizationGuard f17729d;

    public WorkInitializer(Executor executor, EventStore a0Var, WorkScheduler xVar, SynchronizationGuard bVar) {
        this.f17726a = executor;
        this.f17727b = a0Var;
        this.f17728c = xVar;
        this.f17729d = bVar;
    }
}
