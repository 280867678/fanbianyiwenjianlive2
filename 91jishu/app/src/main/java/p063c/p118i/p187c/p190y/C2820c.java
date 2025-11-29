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
import p063c.p118i.p187c.AbstractC2791h;
import p063c.p118i.p187c.C2796m;
import p063c.p118i.p187c.p190y.p193o.AbstractC2928b;
import p063c.p118i.p187c.p194z.C2930a;

/* renamed from: c.i.c.y.c */
/* loaded from: classes.dex */
public final class C2820c {

    /* renamed from: a */
    private final Map<Type, AbstractC2791h<?>> f12244a;

    /* renamed from: b */
    private final AbstractC2928b f12245b = AbstractC2928b.m15778a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.c$a */
    /* loaded from: classes.dex */
    public class C2821a implements AbstractC2848i<T> {
        C2821a() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.concurrent.ConcurrentHashMap] */
        @Override // p063c.p118i.p187c.p190y.AbstractC2848i
        /* renamed from: a */
        public T mo15921a() {
            return new ConcurrentHashMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.c$b */
    /* loaded from: classes.dex */
    public class C2822b implements AbstractC2848i<T> {
        C2822b() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.TreeMap, T] */
        @Override // p063c.p118i.p187c.p190y.AbstractC2848i
        /* renamed from: a */
        public T mo15921a() {
            return new TreeMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.c$c */
    /* loaded from: classes.dex */
    public class C2823c implements AbstractC2848i<T> {
        C2823c() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, T] */
        @Override // p063c.p118i.p187c.p190y.AbstractC2848i
        /* renamed from: a */
        public T mo15921a() {
            return new LinkedHashMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.c$d */
    /* loaded from: classes.dex */
    public class C2824d implements AbstractC2848i<T> {
        C2824d() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, c.i.c.y.h] */
        @Override // p063c.p118i.p187c.p190y.AbstractC2848i
        /* renamed from: a */
        public T mo15921a() {
            return new C2840h();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.c$e */
    /* loaded from: classes.dex */
    public class C2825e implements AbstractC2848i<T> {

        /* renamed from: a */
        private final AbstractC2854m f12250a = AbstractC2854m.m15910b();

        /* renamed from: b */
        final /* synthetic */ Class f12251b;

        /* renamed from: c */
        final /* synthetic */ Type f12252c;

        C2825e(Class cls, Type type) {
            this.f12251b = cls;
            this.f12252c = type;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object] */
        @Override // p063c.p118i.p187c.p190y.AbstractC2848i
        /* renamed from: a */
        public T mo15921a() {
            try {
                return this.f12250a.mo15909c(this.f12251b);
            } catch (Exception e) {
                throw new RuntimeException("Unable to invoke no-args constructor for " + this.f12252c + ". Registering an InstanceCreator with Gson for this type may fix this problem.", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.c$f */
    /* loaded from: classes.dex */
    public class C2826f implements AbstractC2848i<T> {

        /* renamed from: a */
        final /* synthetic */ AbstractC2791h f12254a;

        /* renamed from: b */
        final /* synthetic */ Type f12255b;

        C2826f(AbstractC2791h abstractC2791h, Type type) {
            this.f12254a = abstractC2791h;
            this.f12255b = type;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        @Override // p063c.p118i.p187c.p190y.AbstractC2848i
        /* renamed from: a */
        public T mo15921a() {
            return this.f12254a.m16012a(this.f12255b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.c$g */
    /* loaded from: classes.dex */
    public class C2827g implements AbstractC2848i<T> {

        /* renamed from: a */
        final /* synthetic */ AbstractC2791h f12257a;

        /* renamed from: b */
        final /* synthetic */ Type f12258b;

        C2827g(AbstractC2791h abstractC2791h, Type type) {
            this.f12257a = abstractC2791h;
            this.f12258b = type;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        @Override // p063c.p118i.p187c.p190y.AbstractC2848i
        /* renamed from: a */
        public T mo15921a() {
            return this.f12257a.m16012a(this.f12258b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.c$h */
    /* loaded from: classes.dex */
    public class C2828h implements AbstractC2848i<T> {

        /* renamed from: a */
        final /* synthetic */ Constructor f12260a;

        C2828h(Constructor constructor) {
            this.f12260a = constructor;
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Object] */
        @Override // p063c.p118i.p187c.p190y.AbstractC2848i
        /* renamed from: a */
        public T mo15921a() {
            try {
                return this.f12260a.newInstance(null);
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Failed to invoke " + this.f12260a + " with no args", e2);
            } catch (InvocationTargetException e3) {
                throw new RuntimeException("Failed to invoke " + this.f12260a + " with no args", e3.getTargetException());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.c$i */
    /* loaded from: classes.dex */
    public class C2829i implements AbstractC2848i<T> {
        C2829i() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.TreeSet] */
        @Override // p063c.p118i.p187c.p190y.AbstractC2848i
        /* renamed from: a */
        public T mo15921a() {
            return new TreeSet();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.c$j */
    /* loaded from: classes.dex */
    public class C2830j implements AbstractC2848i<T> {

        /* renamed from: a */
        final /* synthetic */ Type f12263a;

        C2830j(Type type) {
            this.f12263a = type;
        }

        /* JADX WARN: Type inference failed for: r0v7, types: [T, java.util.EnumSet] */
        @Override // p063c.p118i.p187c.p190y.AbstractC2848i
        /* renamed from: a */
        public T mo15921a() {
            Type type = this.f12263a;
            if (!(type instanceof ParameterizedType)) {
                throw new C2796m("Invalid EnumSet type: " + this.f12263a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return EnumSet.noneOf((Class) type2);
            }
            throw new C2796m("Invalid EnumSet type: " + this.f12263a.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.c$k */
    /* loaded from: classes.dex */
    public class C2831k implements AbstractC2848i<T> {
        C2831k() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.LinkedHashSet] */
        @Override // p063c.p118i.p187c.p190y.AbstractC2848i
        /* renamed from: a */
        public T mo15921a() {
            return new LinkedHashSet();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.c$l */
    /* loaded from: classes.dex */
    public class C2832l implements AbstractC2848i<T> {
        C2832l() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.ArrayDeque] */
        @Override // p063c.p118i.p187c.p190y.AbstractC2848i
        /* renamed from: a */
        public T mo15921a() {
            return new ArrayDeque();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.c$m */
    /* loaded from: classes.dex */
    public class C2833m implements AbstractC2848i<T> {
        C2833m() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.ArrayList] */
        @Override // p063c.p118i.p187c.p190y.AbstractC2848i
        /* renamed from: a */
        public T mo15921a() {
            return new ArrayList();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.c$n */
    /* loaded from: classes.dex */
    public class C2834n implements AbstractC2848i<T> {
        C2834n() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.concurrent.ConcurrentSkipListMap, T] */
        @Override // p063c.p118i.p187c.p190y.AbstractC2848i
        /* renamed from: a */
        public T mo15921a() {
            return new ConcurrentSkipListMap();
        }
    }

    public C2820c(Map<Type, AbstractC2791h<?>> map) {
        this.f12244a = map;
    }

    /* renamed from: b */
    private <T> AbstractC2848i<T> m15958b(Class<? super T> cls) {
        try {
            Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (!declaredConstructor.isAccessible()) {
                this.f12245b.mo15777b(declaredConstructor);
            }
            return new C2828h(declaredConstructor);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* renamed from: c */
    private <T> AbstractC2848i<T> m15957c(Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            return SortedSet.class.isAssignableFrom(cls) ? new C2829i() : EnumSet.class.isAssignableFrom(cls) ? new C2830j(type) : Set.class.isAssignableFrom(cls) ? new C2831k() : Queue.class.isAssignableFrom(cls) ? new C2832l() : new C2833m();
        } else if (!Map.class.isAssignableFrom(cls)) {
            return null;
        } else {
            return ConcurrentNavigableMap.class.isAssignableFrom(cls) ? new C2834n() : ConcurrentMap.class.isAssignableFrom(cls) ? new C2821a() : SortedMap.class.isAssignableFrom(cls) ? new C2822b() : (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(C2930a.m15772b(((ParameterizedType) type).getActualTypeArguments()[0]).m15771c())) ? new C2824d() : new C2823c();
        }
    }

    /* renamed from: d */
    private <T> AbstractC2848i<T> m15956d(Type type, Class<? super T> cls) {
        return new C2825e(cls, type);
    }

    /* renamed from: a */
    public <T> AbstractC2848i<T> m15959a(C2930a<T> c2930a) {
        Type m15769e = c2930a.m15769e();
        Class<? super T> m15771c = c2930a.m15771c();
        AbstractC2791h<?> abstractC2791h = this.f12244a.get(m15769e);
        if (abstractC2791h != null) {
            return new C2826f(abstractC2791h, m15769e);
        }
        AbstractC2791h<?> abstractC2791h2 = this.f12244a.get(m15771c);
        if (abstractC2791h2 != null) {
            return new C2827g(abstractC2791h2, m15769e);
        }
        AbstractC2848i<T> m15958b = m15958b(m15771c);
        if (m15958b != null) {
            return m15958b;
        }
        AbstractC2848i<T> m15957c = m15957c(m15769e, m15771c);
        return m15957c != null ? m15957c : m15956d(m15769e, m15771c);
    }

    public String toString() {
        return this.f12244a.toString();
    }
}
