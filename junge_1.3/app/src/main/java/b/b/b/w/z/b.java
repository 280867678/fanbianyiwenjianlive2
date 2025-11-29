package b.b.b.w.z;

import b.b.b.i;
import b.b.b.t;
import b.b.b.u;
import b.b.b.w.g;
import b.b.b.w.s;
import b.b.b.y.c;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;

/* loaded from: classes.dex */
public final class b implements u {

    /* renamed from: b  reason: collision with root package name */
    public final g f2487b;

    /* loaded from: classes.dex */
    public static final class a<E> extends t<Collection<E>> {

        /* renamed from: a  reason: collision with root package name */
        public final t<E> f2488a;

        /* renamed from: b  reason: collision with root package name */
        public final s<? extends Collection<E>> f2489b;

        public a(i iVar, Type type, t<E> tVar, s<? extends Collection<E>> sVar) {
            this.f2488a = new m(iVar, tVar, type);
            this.f2489b = sVar;
        }

        @Override // b.b.b.t
        public Object a(b.b.b.y.a aVar) {
            if (aVar.T() == b.b.b.y.b.NULL) {
                aVar.P();
                return null;
            }
            Collection collection = (Collection) this.f2489b.a();
            aVar.y();
            while (aVar.H()) {
                collection.add(this.f2488a.a(aVar));
            }
            aVar.C();
            return collection;
        }

        @Override // b.b.b.t
        public void b(c cVar, Object obj) {
            Collection<E> collection = (Collection) obj;
            if (collection == null) {
                cVar.G();
                return;
            }
            cVar.z();
            for (E e2 : collection) {
                this.f2488a.b(cVar, e2);
            }
            cVar.C();
        }
    }

    public b(g gVar) {
        this.f2487b = gVar;
    }

    @Override // b.b.b.u
    public <T> t<T> a(i iVar, b.b.b.x.a<T> aVar) {
        Type type = aVar.f2545b;
        Class<? super T> cls = aVar.f2544a;
        if (!Collection.class.isAssignableFrom(cls)) {
            return null;
        }
        b.b.a.a.a.h(Collection.class.isAssignableFrom(cls));
        Type f2 = b.b.b.w.a.f(type, cls, b.b.b.w.a.d(type, cls, Collection.class));
        if (f2 instanceof WildcardType) {
            f2 = ((WildcardType) f2).getUpperBounds()[0];
        }
        Class cls2 = f2 instanceof ParameterizedType ? ((ParameterizedType) f2).getActualTypeArguments()[0] : Object.class;
        return new a(iVar, cls2, iVar.c(new b.b.b.x.a<>(cls2)), this.f2487b.a(aVar));
    }
}
