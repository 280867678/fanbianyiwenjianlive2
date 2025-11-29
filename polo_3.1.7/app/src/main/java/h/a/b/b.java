package h.a.b;

import h.a.b.h.a;
import java.util.HashMap;
import java.util.Map;

/* compiled from: AbstractDaoMaster.java */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public final a f14715a;

    /* renamed from: b  reason: collision with root package name */
    public final Map<Class<? extends a<?, ?>>, h.a.b.j.a> f14716b = new HashMap();

    public b(a aVar, int i2) {
        this.f14715a = aVar;
    }

    public void a(Class<? extends a<?, ?>> cls) {
        this.f14716b.put(cls, new h.a.b.j.a(this.f14715a, cls));
    }
}
