package h.a.b;

import h.a.b.h.a;
import java.util.HashMap;
import java.util.Map;

/* compiled from: AbstractDaoSession.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public final Map<Class<?>, a<?, ?>> f14717a = new HashMap();

    public c(a aVar) {
    }

    public <T> void a(Class<T> cls, a<T, ?> aVar) {
        this.f14717a.put(cls, aVar);
    }
}
