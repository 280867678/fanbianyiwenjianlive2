package p063c.p118i.p187c.p190y;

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
import p063c.p118i.p187c.AbstractC2773h;
import p063c.p118i.p187c.C2778m;
import p063c.p118i.p187c.p190y.p193o.AbstractC2910b;
import p063c.p118i.p187c.p194z.C2912a;

/* renamed from: c.i.c.y.c */
/* loaded from: classes.dex */
public final class C2802c {

    /* renamed from: a */
    private final Map<Type, AbstractC2773h<?>> f12238a;

    /* renamed from: b */
    private final AbstractC2910b f12239b = AbstractC2910b.m13927a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.c$a */
    /* loaded from: classes.dex */
    public class C2803a implements AbstractC2830i<T> {
        C2803a() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.concurrent.ConcurrentHashMap] */
        @Override // p063c.p118i.p187c.p190y.AbstractC2830i
        /* renamed from: a */
        public T mo9963a() {
            return new ConcurrentHashMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.c$b */
    /* loaded from: classes.dex */
    public class C2804b implements AbstractC2830i<T> {
        C2804b() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.TreeMap, T] */
        @Override // p063c.p118i.p187c.p190y.AbstractC2830i
        /* renamed from: a */
        public T mo9963a() {
            return new TreeMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.c$c */
    /* loaded from: classes.dex */
    public class C2805c implements AbstractC2830i<T> {
        C2805c() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, T] */
        @Override // p063c.p118i.p187c.p190y.AbstractC2830i
        /* renamed from: a */
        public T mo9963a() {
            return new LinkedHashMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.c$d */
    /* loaded from: classes.dex */
    public class C2806d implements AbstractC2830i<T> {
        C2806d() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, c.i.c.y.h] */
        @Override // p063c.p118i.p187c.p190y.AbstractC2830i
        /* renamed from: a */
        public T mo9963a() {
            return new C2822h();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.c$e */
    /* loaded from: classes.dex */
    public class C2807e implements AbstractC2830i<T> {

        /* renamed from: a */
        private final AbstractC2836m f12244a = AbstractC2836m.m13693b();

        /* renamed from: b */
        final /* synthetic */ Class f12245b;

        /* renamed from: c */
        final /* synthetic */ Type f12246c;

        C2807e(Class cls, Type type) {
            this.f12245b = cls;
            this.f12246c = type;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object] */
        @Override // p063c.p118i.p187c.p190y.AbstractC2830i
        /* renamed from: a */
        public T mo9963a() {
            try {
                return this.f12244a.mo10021c(this.f12245b);
            } catch (Exception e) {
                throw new RuntimeException("Unable to invoke no-args constructor for " + this.f12246c + ". Registering an InstanceCreator with Gson for this type may fix this problem.", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.c$f */
    /* loaded from: classes.dex */
    public class C2808f implements AbstractC2830i<T> {

        /* renamed from: a */
        final /* synthetic */ AbstractC2773h f12248a;

        /* renamed from: b */
        final /* synthetic */ Type f12249b;

        C2808f(AbstractC2773h abstractC2773h, Type type) {
            this.f12248a = abstractC2773h;
            this.f12249b = type;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        @Override // p063c.p118i.p187c.p190y.AbstractC2830i
        /* renamed from: a */
        public T mo9963a() {
            return this.f12248a.mo9898a(this.f12249b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.c$g */
    /* loaded from: classes.dex */
    public class C2809g implements AbstractC2830i<T> {

        /* renamed from: a */
        final /* synthetic */ AbstractC2773h f12251a;

        /* renamed from: b */
        final /* synthetic */ Type f12252b;

        C2809g(AbstractC2773h abstractC2773h, Type type) {
            this.f12251a = abstractC2773h;
            this.f12252b = type;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        @Override // p063c.p118i.p187c.p190y.AbstractC2830i
        /* renamed from: a */
        public T mo9963a() {
            return this.f12251a.mo9898a(this.f12252b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.c$h */
    /* loaded from: classes.dex */
    public class C2810h implements AbstractC2830i<T> {

        /* renamed from: a */
        final /* synthetic */ Constructor f12254a;

        C2810h(Constructor constructor) {
            this.f12254a = constructor;
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Object] */
        @Override // p063c.p118i.p187c.p190y.AbstractC2830i
        /* renamed from: a */
        public T mo9963a() {
            try {
                return this.f12254a.newInstance(null);
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Failed to invoke " + this.f12254a + " with no args", e2);
            } catch (InvocationTargetException e3) {
                throw new RuntimeException("Failed to invoke " + this.f12254a + " with no args", e3.getTargetException());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.c$i */
    /* loaded from: classes.dex */
    public class C2811i implements AbstractC2830i<T> {
        C2811i() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.TreeSet] */
        @Override // p063c.p118i.p187c.p190y.AbstractC2830i
        /* renamed from: a */
        public T mo9963a() {
            return new TreeSet();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.c$j */
    /* loaded from: classes.dex */
    public class C2812j implements AbstractC2830i<T> {

        /* renamed from: a */
        final /* synthetic */ Type f12257a;

        C2812j(Type type) {
            this.f12257a = type;
        }

        /* JADX WARN: Type inference failed for: r0v7, types: [T, java.util.EnumSet] */
        @Override // p063c.p118i.p187c.p190y.AbstractC2830i
        /* renamed from: a */
        public T mo9963a() {
            Type type = this.f12257a;
            if (!(type instanceof ParameterizedType)) {
                throw new C2778m("Invalid EnumSet type: " + this.f12257a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return EnumSet.noneOf((Class) type2);
            }
            throw new C2778m("Invalid EnumSet type: " + this.f12257a.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.c$k */
    /* loaded from: classes.dex */
    public class C2813k implements AbstractC2830i<T> {
        C2813k() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.LinkedHashSet] */
        @Override // p063c.p118i.p187c.p190y.AbstractC2830i
        /* renamed from: a */
        public T mo9963a() {
            return new LinkedHashSet();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.c$l */
    /* loaded from: classes.dex */
    public class C2814l implements AbstractC2830i<T> {
        C2814l() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.ArrayDeque] */
        @Override // p063c.p118i.p187c.p190y.AbstractC2830i
        /* renamed from: a */
        public T mo9963a() {
            return new ArrayDeque();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.c$m */
    /* loaded from: classes.dex */
    public class C2815m implements AbstractC2830i<T> {
        C2815m() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.ArrayList] */
        @Override // p063c.p118i.p187c.p190y.AbstractC2830i
        /* renamed from: a */
        public T mo9963a() {
            return new ArrayList();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.c$n */
    /* loaded from: classes.dex */
    public class C2816n implements AbstractC2830i<T> {
        C2816n() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.concurrent.ConcurrentSkipListMap, T] */
        @Override // p063c.p118i.p187c.p190y.AbstractC2830i
        /* renamed from: a */
        public T mo9963a() {
            return new ConcurrentSkipListMap();
        }
    }

    public C2802c(Map<Type, AbstractC2773h<?>> map) {
        this.f12238a = map;
    }

    /* renamed from: b */
    private <T> AbstractC2830i<T> m13627b(Class<? super T> cls) {
        try {
            Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (!declaredConstructor.isAccessible()) {
                this.f12239b.mo10108b(declaredConstructor);
            }
            return new C2810h(declaredConstructor);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* renamed from: c */
    private <T> AbstractC2830i<T> m13628c(Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            return SortedSet.class.isAssignableFrom(cls) ? new C2811i() : EnumSet.class.isAssignableFrom(cls) ? new C2812j(type) : Set.class.isAssignableFrom(cls) ? new C2813k() : Queue.class.isAssignableFrom(cls) ? new C2814l() : new C2815m();
        } else if (!Map.class.isAssignableFrom(cls)) {
            return null;
        } else {
            return ConcurrentNavigableMap.class.isAssignableFrom(cls) ? new C2816n() : ConcurrentMap.class.isAssignableFrom(cls) ? new C2803a() : SortedMap.class.isAssignableFrom(cls) ? new C2804b() : (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(C2912a.m13934b(((ParameterizedType) type).getActualTypeArguments()[0]).mo10110c())) ? new C2806d() : new C2805c();
        }
    }

    /* renamed from: d */
    private <T> AbstractC2830i<T> m13629d(Type type, Class<? super T> cls) {
        return new C2807e(cls, type);
    }

    /* renamed from: a */
    public <T> AbstractC2830i<T> mo9961a(C2912a<T> c2912a) {
        Type mo10111e = c2912a.mo10111e();
        Class<? super T> mo10110c = c2912a.mo10110c();
        AbstractC2773h<?> abstractC2773h = this.f12238a.get(mo10111e);
        if (abstractC2773h != null) {
            return new C2808f(abstractC2773h, mo10111e);
        }
        AbstractC2773h<?> abstractC2773h2 = this.f12238a.get(mo10110c);
        if (abstractC2773h2 != null) {
            return new C2809g(abstractC2773h2, mo10111e);
        }
        AbstractC2830i<T> m13627b = m13627b(mo10110c);
        if (m13627b != null) {
            return m13627b;
        }
        AbstractC2830i<T> m13628c = m13628c(mo10111e, mo10110c);
        return m13628c != null ? m13628c : m13629d(mo10111e, mo10110c);
    }

    public String toString() {
        return this.f12238a.toString();
    }
}
