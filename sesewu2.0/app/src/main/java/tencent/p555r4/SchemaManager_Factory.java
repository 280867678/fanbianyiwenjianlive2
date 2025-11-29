package tencent.p555r4;

import android.content.Context;
import tencent.p424ms.AbstractC3317a;

/* renamed from: tencent.r4.k0 */
/* loaded from: classes.dex */
public final class SchemaManager_Factory implements Object<SchemaManager> {

    /* renamed from: a */
    public final AbstractC3317a<Context> f18529a;

    /* renamed from: b */
    public final AbstractC3317a<String> f18530b;

    /* renamed from: c */
    public final AbstractC3317a<Integer> f18531c;

    public SchemaManager_Factory(AbstractC3317a<Context> aVar, AbstractC3317a<String> aVar2, AbstractC3317a<Integer> aVar3) {
        this.f18529a = aVar;
        this.f18530b = aVar2;
        this.f18531c = aVar3;
    }

    public Object get() {
        return new SchemaManager(this.f18529a.get(), this.f18530b.get(), this.f18531c.get().intValue());
    }
}
