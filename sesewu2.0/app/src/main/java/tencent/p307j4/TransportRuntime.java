package tencent.p307j4;

import android.content.Context;
import java.util.Objects;
import tencent.p307j4.TransportContext;
import tencent.p493p4.Scheduler;
import tencent.p524q4.Uploader;
import tencent.p524q4.WorkInitializer;
import tencent.p586s4.SynchronizationGuard;
import tencent.p617t4.Clock;

/* renamed from: tencent.j4.t */
/* loaded from: classes.dex */
public class TransportRuntime implements TransportInternal {

    /* renamed from: e */
    public static volatile TransportRuntimeComponent f11487e;

    /* renamed from: a */
    public final Clock f11488a;

    /* renamed from: b */
    public final Clock f11489b;

    /* renamed from: c */
    public final Scheduler f11490c;

    /* renamed from: d */
    public final Uploader f11491d;

    public TransportRuntime(Clock aVar, Clock aVar2, Scheduler eVar, Uploader tVar, final WorkInitializer vVar) {
        this.f11488a = aVar;
        this.f11489b = aVar2;
        this.f11490c = eVar;
        this.f11491d = tVar;
        vVar.f17726a.execute(new Runnable() { // from class: tencent.q4.n
            @Override // java.lang.Runnable
            public final void run() {
                final WorkInitializer vVar2 = WorkInitializer.this;
                vVar2.f17729d.mo3587b(new SynchronizationGuard.AbstractC5255a() { // from class: tencent.q4.m
                    @Override // tencent.p586s4.SynchronizationGuard.AbstractC5255a
                    /* renamed from: S */
                    public final Object mo3586S() {
                        WorkInitializer vVar3 = WorkInitializer.this;
                        for (TransportContext pVar : vVar3.f17727b.mo4437F()) {
                            vVar3.f17728c.mo4722a(pVar, 1);
                        }
                        return null;
                    }
                });
            }
        });
    }

    /* renamed from: a */
    public static TransportRuntime m7833a() {
        TransportRuntimeComponent uVar = f11487e;
        if (uVar != null) {
            return ((DaggerTransportRuntimeComponent) uVar).f11472m.get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    /* renamed from: b */
    public static void m7832b(Context context) {
        if (f11487e == null) {
            synchronized (TransportRuntime.class) {
                if (f11487e == null) {
                    Objects.requireNonNull(context);
                    f11487e = new DaggerTransportRuntimeComponent(context, null);
                }
            }
        }
    }
}
