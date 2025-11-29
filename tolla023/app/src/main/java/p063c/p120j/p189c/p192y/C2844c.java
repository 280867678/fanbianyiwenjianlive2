package p063c.p120j.p189c.p192y;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import p063c.p120j.p189c.AbstractC2815h;
import p063c.p120j.p189c.C2820m;
import p063c.p120j.p189c.p192y.p195o.AbstractC2952b;
import p063c.p120j.p189c.p196z.C2954a;

/* renamed from: c.j.c.y.c */
/* loaded from: classes.dex */
public final class C2844c {

    /* renamed from: a */
    private final Map<Type, AbstractC2815h<?>> f12272a;

    /* renamed from: b */
    private final AbstractC2952b f12273b = AbstractC2952b.m16785a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.c.y.c$a */
    /* loaded from: classes.dex */
    public class C2845a implements AbstractC2872i<T> {
        C2845a() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.concurrent.ConcurrentHashMap] */
        @Override // p063c.p120j.p189c.p192y.AbstractC2872i
        /* renamed from: a */
        public T mo16928a() {
            return new ConcurrentHashMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.c.y.c$b */
    /* loaded from: classes.dex */
    public class C2846b implements AbstractC2872i<T> {
        C2846b() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.TreeMap, T] */
        @Override // p063c.p120j.p189c.p192y.AbstractC2872i
        /* renamed from: a */
        public T mo16928a() {
            return new TreeMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.c.y.c$c */
    /* loaded from: classes.dex */
    public class C2847c implements AbstractC2872i<T> {
        C2847c() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, T] */
        @Override // p063c.p120j.p189c.p192y.AbstractC2872i
        /* renamed from: a */
        public T mo16928a() {
            return new LinkedHashMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.c.y.c$d */
    /* loaded from: classes.dex */
    public class C2848d implements AbstractC2872i<T> {
        C2848d() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [c.j.c.y.h, T] */
        @Override // p063c.p120j.p189c.p192y.AbstractC2872i
        /* renamed from: a */
        public T mo16928a() {
            return new C2864h();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.c.y.c$e */
    /* loaded from: classes.dex */
    public class C2849e implements AbstractC2872i<T> {

        /* renamed from: a */
        private final AbstractC2878m f12278a = AbstractC2878m.m16917b();

        /* renamed from: b */
        final /* synthetic */ Class f12279b;

        /* renamed from: c */
        final /* synthetic */ Type f12280c;

        C2849e(Class cls, Type type) {
            this.f12279b = cls;
            this.f12280c = type;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object] */
        @Override // p063c.p120j.p189c.p192y.AbstractC2872i
        /* renamed from: a */
        public T mo16928a() {
            try {
                return this.f12278a.mo16916c(this.f12279b);
            } catch (Exception e) {
                throw new RuntimeException("Unable to invoke no-args constructor for " + this.f12280c + ". Registering an InstanceCreator with Gson for this type may fix this problem.", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.c.y.c$f */
    /* loaded from: classes.dex */
    public class C2850f implements AbstractC2872i<T> {

        /* renamed from: a */
        final /* synthetic */ AbstractC2815h f12282a;

        /* renamed from: b */
        final /* synthetic */ Type f12283b;

        C2850f(AbstractC2815h abstractC2815h, Type type) {
            this.f12282a = abstractC2815h;
            this.f12283b = type;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        @Override // p063c.p120j.p189c.p192y.AbstractC2872i
        /* renamed from: a */
        public T mo16928a() {
            return this.f12282a.m17019a(this.f12283b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.c.y.c$g */
    /* loaded from: classes.dex */
    public class C2851g implements AbstractC2872i<T> {

        /* renamed from: a */
        final /* synthetic */ AbstractC2815h f12285a;

        /* renamed from: b */
        final /* synthetic */ Type f12286b;

        C2851g(AbstractC2815h abstractC2815h, Type type) {
            this.f12285a = abstractC2815h;
            this.f12286b = type;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        @Override // p063c.p120j.p189c.p192y.AbstractC2872i
        /* renamed from: a */
        public T mo16928a() {
            return this.f12285a.m17019a(this.f12286b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.c.y.c$h */
    /* loaded from: classes.dex */
    public class C2852h implements AbstractC2872i<T> {

        /* renamed from: a */
        final /* synthetic */ Constructor f12288a;

        C2852h(Constructor constructor) {
            this.f12288a = constructor;
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Object] */
        @Override // p063c.p120j.p189c.p192y.AbstractC2872i
        /* renamed from: a */
        public T mo16928a() {
            try {
                return this.f12288a.newInstance(null);
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Failed to invoke " + this.f12288a + " with no args", e2);
            } catch (InvocationTargetException e3) {
                throw new RuntimeException("Failed to invoke " + this.f12288a + " with no args", e3.getTargetException());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.c.y.c$i */
    /* loaded from: classes.dex */
    public class C2853i implements AbstractC2872i<T> {
        C2853i() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.TreeSet] */
        @Override // p063c.p120j.p189c.p192y.AbstractC2872i
        /* renamed from: a */
        public T mo16928a() {
            return new TreeSet();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.c.y.c$j */
    /* loaded from: classes.dex */
    public class C2854j implements AbstractC2872i<T> {

        /* renamed from: a */
        final /* synthetic */ Type f12291a;

        C2854j(Type type) {
            this.f12291a = type;
        }

        /* JADX WARN: Type inference failed for: r0v7, types: [T, java.util.EnumSet] */
        @Override // p063c.p120j.p189c.p192y.AbstractC2872i
        /* renamed from: a */
        public T mo16928a() {
            Type type = this.f12291a;
            if (!(type instanceof ParameterizedType)) {
                throw new C2820m("Invalid EnumSet type: " + this.f12291a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return EnumSet.noneOf((Class) type2);
            }
            throw new C2820m("Invalid EnumSet type: " + this.f12291a.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.c.y.c$k */
    /* loaded from: classes.dex */
    public class C2855k implements AbstractC2872i<T> {
        C2855k() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.LinkedHashSet] */
        @Override // p063c.p120j.p189c.p192y.AbstractC2872i
        /* renamed from: a */
        public T mo16928a() {
            return new LinkedHashSet();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.c.y.c$l */
    /* loaded from: classes.dex */
    public class C2856l implements AbstractC2872i<T> {
        C2856l() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.ArrayDeque] */
        @Override // p063c.p120j.p189c.p192y.AbstractC2872i
        /* renamed from: a */
        public T mo16928a() {
            return new ArrayDeque();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.c.y.c$m */
    /* loaded from: classes.dex */
    public class C2857m implements AbstractC2872i<T> {
        C2857m() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.ArrayList] */
        @Override // p063c.p120j.p189c.p192y.AbstractC2872i
        /* renamed from: a */
        public T mo16928a() {
            return new ArrayList();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.c.y.c$n */
    /* loaded from: classes.dex */
    public class C2858n implements AbstractC2872i<T> {
        C2858n() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.concurrent.ConcurrentSkipListMap, T] */
        @Override // p063c.p120j.p189c.p192y.AbstractC2872i
        /* renamed from: a */
        public T mo16928a() {
            return new ConcurrentSkipListMap();
        }
    }

    public C2844c(Map<Type, AbstractC2815h<?>> map) {
        this.f12272a = map;
    }

    /* renamed from: b */
    private <T> AbstractC2872i<T> m16965b(Class<? super T> cls) {
        try {
            Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (!declaredConstructor.isAccessible()) {
                this.f12273b.mo16784b(declaredConstructor);
            }
            return new C2852h(declaredConstructor);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* renamed from: c */
    private <T> AbstractC2872i<T> m16964c(Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            return SortedSet.class.isAssignableFrom(cls) ? new C2853i() : EnumSet.class.isAssignableFrom(cls) ? new C2854j(type) : Set.class.isAssignableFrom(cls) ? new C2855k() : Queue.class.isAssignableFrom(cls) ? new C2856l() : new C2857m();
        } else if (!Map.class.isAssignableFrom(cls)) {
            return null;
        } else {
            return ConcurrentNavigableMap.class.isAssignableFrom(cls) ? new C2858n() : ConcurrentMap.class.isAssignableFrom(cls) ? new C2845a() : SortedMap.class.isAssignableFrom(cls) ? new C2846b() : (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(C2954a.m16779b(((ParameterizedType) type).getActualTypeArguments()[0]).m16778c())) ? new C2848d() : new C2847c();
        }
    }

    /* renamed from: d */
    private <T> AbstractC2872i<T> m16963d(Type type, Class<? super T> cls) {
        return new C2849e(cls, type);
    }

    /* renamed from: a */
    public <T> AbstractC2872i<T> m16966a(C2954a<T> c2954a) {
        Type m16776e = c2954a.m16776e();
        Class<? super T> m16778c = c2954a.m16778c();
        AbstractC2815h<?> abstractC2815h = this.f12272a.get(m16776e);
        if (abstractC2815h != null) {
            return new C2850f(abstractC2815h, m16776e);
        }
        AbstractC2815h<?> abstractC2815h2 = this.f12272a.get(m16778c);
        if (abstractC2815h2 != null) {
            return new C2851g(abstractC2815h2, m16776e);
        }
        AbstractC2872i<T> m16965b = m16965b(m16778c);
        if (m16965b != null) {
            return m16965b;
        }
        AbstractC2872i<T> m16964c = m16964c(m16776e, m16778c);
        return m16964c != null ? m16964c : m16963d(m16776e, m16778c);
    }

    public String toString() {
        return this.f12272a.toString();
    }
}
