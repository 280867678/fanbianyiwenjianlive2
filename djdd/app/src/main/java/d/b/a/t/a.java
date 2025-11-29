package d.b.a.t;

import a.b.a.g0;
import a.b.a.h0;
import d.b.a.q.d;
import java.util.ArrayList;
import java.util.List;

/* compiled from: EncoderRegistry.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final List<C0180a<?>> f7127a = new ArrayList();

    /* compiled from: EncoderRegistry.java */
    /* renamed from: d.b.a.t.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class C0180a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Class<T> f7128a;

        /* renamed from: b  reason: collision with root package name */
        final d<T> f7129b;

        C0180a(@g0 Class<T> cls, @g0 d<T> dVar) {
            this.f7128a = cls;
            this.f7129b = dVar;
        }

        boolean a(@g0 Class<?> cls) {
            return this.f7128a.isAssignableFrom(cls);
        }
    }

    @h0
    public synchronized <T> d<T> a(@g0 Class<T> cls) {
        for (C0180a<?> aVar : this.f7127a) {
            if (aVar.a(cls)) {
                return (d<T>) aVar.f7129b;
            }
        }
        return null;
    }

    public synchronized <T> void b(@g0 Class<T> cls, @g0 d<T> dVar) {
        this.f7127a.add(0, new C0180a<>(cls, dVar));
    }

    public synchronized <T> void a(@g0 Class<T> cls, @g0 d<T> dVar) {
        this.f7127a.add(new C0180a<>(cls, dVar));
    }
}
