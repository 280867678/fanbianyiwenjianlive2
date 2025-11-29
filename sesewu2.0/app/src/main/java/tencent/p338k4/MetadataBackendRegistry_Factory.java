package tencent.p338k4;

import android.content.Context;
import tencent.p424ms.AbstractC3317a;

/* renamed from: tencent.k4.l */
/* loaded from: classes.dex */
public final class MetadataBackendRegistry_Factory implements Object<MetadataBackendRegistry> {

    /* renamed from: a */
    public final AbstractC3317a<Context> f12406a;

    /* renamed from: b */
    public final AbstractC3317a<CreationContextFactory> f12407b;

    public MetadataBackendRegistry_Factory(AbstractC3317a<Context> aVar, AbstractC3317a<CreationContextFactory> aVar2) {
        this.f12406a = aVar;
        this.f12407b = aVar2;
    }

    public Object get() {
        return new MetadataBackendRegistry(this.f12406a.get(), this.f12407b.get());
    }
}
