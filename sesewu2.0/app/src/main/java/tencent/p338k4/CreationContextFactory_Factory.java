package tencent.p338k4;

import android.content.Context;
import tencent.p424ms.AbstractC3317a;
import tencent.p617t4.Clock;

/* renamed from: tencent.k4.j */
/* loaded from: classes.dex */
public final class CreationContextFactory_Factory implements Object<CreationContextFactory> {

    /* renamed from: a */
    public final AbstractC3317a<Context> f12398a;

    /* renamed from: b */
    public final AbstractC3317a<Clock> f12399b;

    /* renamed from: c */
    public final AbstractC3317a<Clock> f12400c;

    public CreationContextFactory_Factory(AbstractC3317a<Context> aVar, AbstractC3317a<Clock> aVar2, AbstractC3317a<Clock> aVar3) {
        this.f12398a = aVar;
        this.f12399b = aVar2;
        this.f12400c = aVar3;
    }

    public Object get() {
        return new CreationContextFactory(this.f12398a.get(), this.f12399b.get(), this.f12400c.get());
    }
}
