package d.b.a.t;

import a.b.a.g0;
import a.b.a.h0;
import a.b.v.l.a;
import d.b.a.w.i;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ModelToResourceClassCache.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private final AtomicReference<i> f7134a = new AtomicReference<>();

    /* renamed from: b  reason: collision with root package name */
    private final a<i, List<Class<?>>> f7135b = new a<>();

    @h0
    public List<Class<?>> a(@g0 Class<?> cls, @g0 Class<?> cls2) {
        List<Class<?>> list;
        i andSet = this.f7134a.getAndSet(null);
        if (andSet == null) {
            andSet = new i(cls, cls2);
        } else {
            andSet.a(cls, cls2);
        }
        synchronized (this.f7135b) {
            list = this.f7135b.get(andSet);
        }
        this.f7134a.set(andSet);
        return list;
    }

    public void a(@g0 Class<?> cls, @g0 Class<?> cls2, @g0 List<Class<?>> list) {
        synchronized (this.f7135b) {
            this.f7135b.put(new i(cls, cls2), list);
        }
    }

    public void a() {
        synchronized (this.f7135b) {
            this.f7135b.clear();
        }
    }
}
