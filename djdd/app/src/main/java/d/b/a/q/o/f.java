package d.b.a.q.o;

import a.b.a.g0;
import d.b.a.q.o.e;
import d.b.a.w.j;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: DataRewinderRegistry.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: b  reason: collision with root package name */
    private static final e.a<?> f6427b = new a();

    /* renamed from: a  reason: collision with root package name */
    private final Map<Class<?>, e.a<?>> f6428a = new HashMap();

    /* compiled from: DataRewinderRegistry.java */
    /* loaded from: classes.dex */
    class a implements e.a<Object> {
        a() {
        }

        @Override // d.b.a.q.o.e.a
        @g0
        public e<Object> a(@g0 Object obj) {
            return new b(obj);
        }

        @Override // d.b.a.q.o.e.a
        @g0
        public Class<Object> a() {
            throw new UnsupportedOperationException("Not implemented");
        }
    }

    /* compiled from: DataRewinderRegistry.java */
    /* loaded from: classes.dex */
    private static final class b implements e<Object> {

        /* renamed from: a  reason: collision with root package name */
        private final Object f6429a;

        b(@g0 Object obj) {
            this.f6429a = obj;
        }

        @Override // d.b.a.q.o.e
        @g0
        public Object a() {
            return this.f6429a;
        }

        @Override // d.b.a.q.o.e
        public void b() {
        }
    }

    public synchronized void a(@g0 e.a<?> aVar) {
        this.f6428a.put(aVar.a(), aVar);
    }

    @g0
    public synchronized <T> e<T> a(@g0 T t) {
        e.a<?> aVar;
        j.a(t);
        aVar = this.f6428a.get(t.getClass());
        if (aVar == null) {
            Iterator<e.a<?>> it = this.f6428a.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e.a<?> next = it.next();
                if (next.a().isAssignableFrom(t.getClass())) {
                    aVar = next;
                    break;
                }
            }
        }
        if (aVar == null) {
            aVar = f6427b;
        }
        return (e<T>) aVar.a(t);
    }
}
