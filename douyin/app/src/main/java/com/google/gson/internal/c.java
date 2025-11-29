package com.google.gson.internal;

import com.google.gson.JsonIOException;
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

/* compiled from: ConstructorConstructor.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final Map<Type, com.google.gson.g<?>> f7201a;

    /* renamed from: b  reason: collision with root package name */
    private final com.google.gson.internal.n.b f7202b = com.google.gson.internal.n.b.a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes.dex */
    public class a implements com.google.gson.internal.h<T> {
        a() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.concurrent.ConcurrentHashMap] */
        @Override // com.google.gson.internal.h
        public T a() {
            return new ConcurrentHashMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes.dex */
    public class b implements com.google.gson.internal.h<T> {
        b() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.TreeMap, T] */
        @Override // com.google.gson.internal.h
        public T a() {
            return new TreeMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConstructorConstructor.java */
    /* renamed from: com.google.gson.internal.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0245c implements com.google.gson.internal.h<T> {
        C0245c() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, T] */
        @Override // com.google.gson.internal.h
        public T a() {
            return new LinkedHashMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes.dex */
    public class d implements com.google.gson.internal.h<T> {
        d() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, com.google.gson.internal.LinkedTreeMap] */
        @Override // com.google.gson.internal.h
        public T a() {
            return new LinkedTreeMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes.dex */
    public class e implements com.google.gson.internal.h<T> {

        /* renamed from: a  reason: collision with root package name */
        private final com.google.gson.internal.l f7207a = com.google.gson.internal.l.a();

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Class f7208b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Type f7209c;

        e(Class cls, Type type) {
            this.f7208b = cls;
            this.f7209c = type;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object] */
        @Override // com.google.gson.internal.h
        public T a() {
            try {
                return this.f7207a.a(this.f7208b);
            } catch (Exception e) {
                throw new RuntimeException("Unable to invoke no-args constructor for " + this.f7209c + ". Registering an InstanceCreator with Gson for this type may fix this problem.", e);
            }
        }
    }

    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes.dex */
    class f implements com.google.gson.internal.h<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.google.gson.g f7211a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Type f7212b;

        f(com.google.gson.g gVar, Type type) {
            this.f7211a = gVar;
            this.f7212b = type;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        @Override // com.google.gson.internal.h
        public T a() {
            return this.f7211a.a(this.f7212b);
        }
    }

    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes.dex */
    class g implements com.google.gson.internal.h<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.google.gson.g f7214a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Type f7215b;

        g(com.google.gson.g gVar, Type type) {
            this.f7214a = gVar;
            this.f7215b = type;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        @Override // com.google.gson.internal.h
        public T a() {
            return this.f7214a.a(this.f7215b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes.dex */
    public class h implements com.google.gson.internal.h<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Constructor f7217a;

        h(Constructor constructor) {
            this.f7217a = constructor;
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Object] */
        @Override // com.google.gson.internal.h
        public T a() {
            try {
                return this.f7217a.newInstance(null);
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Failed to invoke " + this.f7217a + " with no args", e2);
            } catch (InvocationTargetException e3) {
                throw new RuntimeException("Failed to invoke " + this.f7217a + " with no args", e3.getTargetException());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes.dex */
    public class i implements com.google.gson.internal.h<T> {
        i() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.TreeSet] */
        @Override // com.google.gson.internal.h
        public T a() {
            return new TreeSet();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes.dex */
    public class j implements com.google.gson.internal.h<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Type f7220a;

        j(Type type) {
            this.f7220a = type;
        }

        /* JADX WARN: Type inference failed for: r0v7, types: [T, java.util.EnumSet] */
        @Override // com.google.gson.internal.h
        public T a() {
            Type type = this.f7220a;
            if (type instanceof ParameterizedType) {
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                if (type2 instanceof Class) {
                    return EnumSet.noneOf((Class) type2);
                }
                throw new JsonIOException("Invalid EnumSet type: " + this.f7220a.toString());
            }
            throw new JsonIOException("Invalid EnumSet type: " + this.f7220a.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes.dex */
    public class k implements com.google.gson.internal.h<T> {
        k() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.LinkedHashSet] */
        @Override // com.google.gson.internal.h
        public T a() {
            return new LinkedHashSet();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes.dex */
    public class l implements com.google.gson.internal.h<T> {
        l() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.ArrayDeque] */
        @Override // com.google.gson.internal.h
        public T a() {
            return new ArrayDeque();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes.dex */
    public class m implements com.google.gson.internal.h<T> {
        m() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.ArrayList] */
        @Override // com.google.gson.internal.h
        public T a() {
            return new ArrayList();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes.dex */
    public class n implements com.google.gson.internal.h<T> {
        n() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.concurrent.ConcurrentSkipListMap, T] */
        @Override // com.google.gson.internal.h
        public T a() {
            return new ConcurrentSkipListMap();
        }
    }

    public c(Map<Type, com.google.gson.g<?>> map) {
        this.f7201a = map;
    }

    private <T> com.google.gson.internal.h<T> b(Type type, Class<? super T> cls) {
        return new e(cls, type);
    }

    public <T> com.google.gson.internal.h<T> a(com.google.gson.u.a<T> aVar) {
        Type b2 = aVar.b();
        Class<? super T> a2 = aVar.a();
        com.google.gson.g<?> gVar = this.f7201a.get(b2);
        if (gVar != null) {
            return new f(gVar, b2);
        }
        com.google.gson.g<?> gVar2 = this.f7201a.get(a2);
        if (gVar2 != null) {
            return new g(gVar2, b2);
        }
        com.google.gson.internal.h<T> a3 = a(a2);
        if (a3 != null) {
            return a3;
        }
        com.google.gson.internal.h<T> a4 = a(b2, a2);
        return a4 != null ? a4 : b(b2, a2);
    }

    public String toString() {
        return this.f7201a.toString();
    }

    private <T> com.google.gson.internal.h<T> a(Class<? super T> cls) {
        try {
            Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (!declaredConstructor.isAccessible()) {
                this.f7202b.a(declaredConstructor);
            }
            return new h(declaredConstructor);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private <T> com.google.gson.internal.h<T> a(Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                return new i();
            }
            if (EnumSet.class.isAssignableFrom(cls)) {
                return new j(type);
            }
            if (Set.class.isAssignableFrom(cls)) {
                return new k();
            }
            if (Queue.class.isAssignableFrom(cls)) {
                return new l();
            }
            return new m();
        } else if (!Map.class.isAssignableFrom(cls)) {
            return null;
        } else {
            if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
                return new n();
            }
            if (ConcurrentMap.class.isAssignableFrom(cls)) {
                return new a();
            }
            if (SortedMap.class.isAssignableFrom(cls)) {
                return new b();
            }
            if (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(com.google.gson.u.a.b(((ParameterizedType) type).getActualTypeArguments()[0]).a())) {
                return new d();
            }
            return new C0245c();
        }
    }
}
