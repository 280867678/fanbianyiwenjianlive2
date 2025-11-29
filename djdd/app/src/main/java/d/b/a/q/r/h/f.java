package d.b.a.q.r.h;

import a.b.a.g0;
import java.util.ArrayList;
import java.util.List;

/* compiled from: TranscoderRegistry.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private final List<a<?, ?>> f7082a = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TranscoderRegistry.java */
    /* loaded from: classes.dex */
    public static final class a<Z, R> {

        /* renamed from: a  reason: collision with root package name */
        private final Class<Z> f7083a;

        /* renamed from: b  reason: collision with root package name */
        private final Class<R> f7084b;

        /* renamed from: c  reason: collision with root package name */
        final e<Z, R> f7085c;

        a(@g0 Class<Z> cls, @g0 Class<R> cls2, @g0 e<Z, R> eVar) {
            this.f7083a = cls;
            this.f7084b = cls2;
            this.f7085c = eVar;
        }

        public boolean a(@g0 Class<?> cls, @g0 Class<?> cls2) {
            return this.f7083a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f7084b);
        }
    }

    public synchronized <Z, R> void a(@g0 Class<Z> cls, @g0 Class<R> cls2, @g0 e<Z, R> eVar) {
        this.f7082a.add(new a<>(cls, cls2, eVar));
    }

    @g0
    public synchronized <Z, R> List<Class<R>> b(@g0 Class<Z> cls, @g0 Class<R> cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (a<?, ?> aVar : this.f7082a) {
            if (aVar.a(cls, cls2)) {
                arrayList.add(cls2);
            }
        }
        return arrayList;
    }

    @g0
    public synchronized <Z, R> e<Z, R> a(@g0 Class<Z> cls, @g0 Class<R> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return g.a();
        }
        for (a<?, ?> aVar : this.f7082a) {
            if (aVar.a(cls, cls2)) {
                return (e<Z, R>) aVar.f7085c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }
}
