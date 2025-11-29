package d.b.a.t;

import a.b.a.g0;
import a.b.a.h0;
import d.b.a.q.m;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ResourceEncoderRegistry.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private final List<a<?>> f7141a = new ArrayList();

    /* compiled from: ResourceEncoderRegistry.java */
    /* loaded from: classes.dex */
    private static final class a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Class<T> f7142a;

        /* renamed from: b  reason: collision with root package name */
        final m<T> f7143b;

        a(@g0 Class<T> cls, @g0 m<T> mVar) {
            this.f7142a = cls;
            this.f7143b = mVar;
        }

        boolean a(@g0 Class<?> cls) {
            return this.f7142a.isAssignableFrom(cls);
        }
    }

    public synchronized <Z> void a(@g0 Class<Z> cls, @g0 m<Z> mVar) {
        this.f7141a.add(new a<>(cls, mVar));
    }

    public synchronized <Z> void b(@g0 Class<Z> cls, @g0 m<Z> mVar) {
        this.f7141a.add(0, new a<>(cls, mVar));
    }

    @h0
    public synchronized <Z> m<Z> a(@g0 Class<Z> cls) {
        int size = this.f7141a.size();
        for (int i2 = 0; i2 < size; i2++) {
            a<?> aVar = this.f7141a.get(i2);
            if (aVar.a(cls)) {
                return (m<Z>) aVar.f7143b;
            }
        }
        return null;
    }
}
