package b.b.b.w;

import b.b.b.j;
import java.lang.reflect.Constructor;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public final Map<Type, j<?>> f2442a;

    /* loaded from: classes.dex */
    public class a implements s<T> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ j f2443a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Type f2444b;

        public a(g gVar, j jVar, Type type) {
            this.f2443a = jVar;
            this.f2444b = type;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        @Override // b.b.b.w.s
        public T a() {
            return this.f2443a.a(this.f2444b);
        }
    }

    /* loaded from: classes.dex */
    public class b implements s<T> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ j f2445a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Type f2446b;

        public b(g gVar, j jVar, Type type) {
            this.f2445a = jVar;
            this.f2446b = type;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        @Override // b.b.b.w.s
        public T a() {
            return this.f2445a.a(this.f2446b);
        }
    }

    public g(Map<Type, j<?>> map) {
        this.f2442a = map;
    }

    public <T> s<T> a(b.b.b.x.a<T> aVar) {
        h hVar;
        Type type = aVar.f2545b;
        Class<? super T> cls = aVar.f2544a;
        j<?> jVar = this.f2442a.get(type);
        if (jVar != null) {
            return new a(this, jVar, type);
        }
        j<?> jVar2 = this.f2442a.get(cls);
        if (jVar2 != null) {
            return new b(this, jVar2, type);
        }
        s<T> sVar = null;
        try {
            Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            hVar = new h(this, declaredConstructor);
        } catch (NoSuchMethodException unused) {
            hVar = null;
        }
        if (hVar != null) {
            return hVar;
        }
        if (Collection.class.isAssignableFrom(cls)) {
            sVar = SortedSet.class.isAssignableFrom(cls) ? new i(this) : EnumSet.class.isAssignableFrom(cls) ? new j(this, type) : Set.class.isAssignableFrom(cls) ? new k(this) : Queue.class.isAssignableFrom(cls) ? new l(this) : new m(this);
        } else if (Map.class.isAssignableFrom(cls)) {
            if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
                sVar = new n(this);
            } else if (ConcurrentMap.class.isAssignableFrom(cls)) {
                sVar = new b.b.b.w.b(this);
            } else if (SortedMap.class.isAssignableFrom(cls)) {
                sVar = new c(this);
            } else {
                if (type instanceof ParameterizedType) {
                    Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                    type2.getClass();
                    Type a2 = b.b.b.w.a.a(type2);
                    Class<?> e2 = b.b.b.w.a.e(a2);
                    a2.hashCode();
                    if (!String.class.isAssignableFrom(e2)) {
                        sVar = new d(this);
                    }
                }
                sVar = new e(this);
            }
        }
        return sVar != null ? sVar : new f(this, cls, type);
    }

    public String toString() {
        return this.f2442a.toString();
    }
}
