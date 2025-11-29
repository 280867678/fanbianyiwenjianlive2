package d.b.a.t;

import a.b.a.h0;
import a.b.v.l.a;
import d.b.a.q.p.h;
import d.b.a.q.p.s;
import d.b.a.q.r.h.g;
import d.b.a.w.i;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: LoadPathCache.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: c  reason: collision with root package name */
    private static final s<?, ?, ?> f7131c = new s<>(Object.class, Object.class, Object.class, Collections.singletonList(new h(Object.class, Object.class, Object.class, Collections.emptyList(), new g(), null)), null);

    /* renamed from: a  reason: collision with root package name */
    private final a<i, s<?, ?, ?>> f7132a = new a<>();

    /* renamed from: b  reason: collision with root package name */
    private final AtomicReference<i> f7133b = new AtomicReference<>();

    private i b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        i andSet = this.f7133b.getAndSet(null);
        if (andSet == null) {
            andSet = new i();
        }
        andSet.a(cls, cls2, cls3);
        return andSet;
    }

    public boolean a(@h0 s<?, ?, ?> sVar) {
        return f7131c.equals(sVar);
    }

    @h0
    public <Data, TResource, Transcode> s<Data, TResource, Transcode> a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        s<Data, TResource, Transcode> sVar;
        i b2 = b(cls, cls2, cls3);
        synchronized (this.f7132a) {
            sVar = (s<Data, TResource, Transcode>) this.f7132a.get(b2);
        }
        this.f7133b.set(b2);
        return sVar;
    }

    public void a(Class<?> cls, Class<?> cls2, Class<?> cls3, @h0 s<?, ?, ?> sVar) {
        synchronized (this.f7132a) {
            a<i, s<?, ?, ?>> aVar = this.f7132a;
            i iVar = new i(cls, cls2, cls3);
            if (sVar == null) {
                sVar = f7131c;
            }
            aVar.put(iVar, sVar);
        }
    }
}
