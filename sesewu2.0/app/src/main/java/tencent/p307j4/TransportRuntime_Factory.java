package tencent.p307j4;

import tencent.p424ms.AbstractC3317a;
import tencent.p493p4.Scheduler;
import tencent.p524q4.Uploader;
import tencent.p524q4.WorkInitializer;
import tencent.p617t4.Clock;

/* renamed from: tencent.j4.v */
/* loaded from: classes.dex */
public final class TransportRuntime_Factory implements Object<TransportRuntime> {

    /* renamed from: a */
    public final AbstractC3317a<Clock> f11492a;

    /* renamed from: b */
    public final AbstractC3317a<Clock> f11493b;

    /* renamed from: c */
    public final AbstractC3317a<Scheduler> f11494c;

    /* renamed from: d */
    public final AbstractC3317a<Uploader> f11495d;

    /* renamed from: e */
    public final AbstractC3317a<WorkInitializer> f11496e;

    public TransportRuntime_Factory(AbstractC3317a<Clock> aVar, AbstractC3317a<Clock> aVar2, AbstractC3317a<Scheduler> aVar3, AbstractC3317a<Uploader> aVar4, AbstractC3317a<WorkInitializer> aVar5) {
        this.f11492a = aVar;
        this.f11493b = aVar2;
        this.f11494c = aVar3;
        this.f11495d = aVar4;
        this.f11496e = aVar5;
    }

    public Object get() {
        return new TransportRuntime(this.f11492a.get(), this.f11493b.get(), this.f11494c.get(), this.f11495d.get(), this.f11496e.get());
    }
}
