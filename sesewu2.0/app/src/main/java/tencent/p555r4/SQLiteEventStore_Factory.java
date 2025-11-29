package tencent.p555r4;

import java.util.Objects;
import tencent.p369l4.AbstractC3032a;
import tencent.p400m4.DoubleCheck;
import tencent.p424ms.AbstractC3317a;
import tencent.p617t4.Clock;

/* renamed from: tencent.r4.i0 */
/* loaded from: classes.dex */
public final class SQLiteEventStore_Factory implements Object<SQLiteEventStore> {

    /* renamed from: a */
    public final AbstractC3317a<Clock> f18512a;

    /* renamed from: b */
    public final AbstractC3317a<Clock> f18513b;

    /* renamed from: c */
    public final AbstractC3317a<EventStoreConfig> f18514c;

    /* renamed from: d */
    public final AbstractC3317a<SchemaManager> f18515d;

    /* renamed from: e */
    public final AbstractC3317a<String> f18516e;

    public SQLiteEventStore_Factory(AbstractC3317a<Clock> aVar, AbstractC3317a<Clock> aVar2, AbstractC3317a<EventStoreConfig> aVar3, AbstractC3317a<SchemaManager> aVar4, AbstractC3317a<String> aVar5) {
        this.f18512a = aVar;
        this.f18513b = aVar2;
        this.f18514c = aVar3;
        this.f18515d = aVar4;
        this.f18516e = aVar5;
    }

    public Object get() {
        DoubleCheck aVar;
        Clock aVar2 = this.f18512a.get();
        Clock aVar3 = this.f18513b.get();
        EventStoreConfig b0Var = this.f18514c.get();
        SchemaManager j0Var = this.f18515d.get();
        AbstractC3317a<String> aVar4 = this.f18516e;
        Object obj = DoubleCheck.f13648c;
        if (aVar4 instanceof AbstractC3032a) {
            aVar = (AbstractC3032a) aVar4;
        } else {
            Objects.requireNonNull(aVar4);
            aVar = new DoubleCheck(aVar4);
        }
        return new SQLiteEventStore(aVar2, aVar3, b0Var, j0Var, aVar);
    }
}
