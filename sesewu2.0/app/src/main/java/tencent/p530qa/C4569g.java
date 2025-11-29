package tencent.p530qa;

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
import tencent.p468oa.InstanceCreator;
import tencent.p623ta.ReflectionAccessor;
import tencent.p654ua.TypeToken;

/* compiled from: ConstructorConstructor.java */
/* renamed from: tencent.qa.g */
/* loaded from: classes.dex */
public final class C4569g {

    /* renamed from: a */
    public final Map<Type, InstanceCreator<?>> f18065a;

    /* renamed from: b */
    public final ReflectionAccessor f18066b = ReflectionAccessor.f20594a;

    /* compiled from: ConstructorConstructor.java */
    /* renamed from: tencent.qa.g$a */
    /* loaded from: classes.dex */
    public class C4570a implements ObjectConstructor<T> {

        /* renamed from: a */
        public final /* synthetic */ InstanceCreator f18067a;

        /* renamed from: b */
        public final /* synthetic */ Type f18068b;

        public C4570a(C4569g gVar, InstanceCreator kVar, Type type) {
            this.f18067a = kVar;
            this.f18068b = type;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        @Override // tencent.p530qa.ObjectConstructor
        /* renamed from: a */
        public T mo4551a() {
            return this.f18067a.m5360a(this.f18068b);
        }
    }

    /* compiled from: ConstructorConstructor.java */
    /* renamed from: tencent.qa.g$b */
    /* loaded from: classes.dex */
    public class C4571b implements ObjectConstructor<T> {

        /* renamed from: a */
        public final /* synthetic */ InstanceCreator f18069a;

        /* renamed from: b */
        public final /* synthetic */ Type f18070b;

        public C4571b(C4569g gVar, InstanceCreator kVar, Type type) {
            this.f18069a = kVar;
            this.f18070b = type;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        @Override // tencent.p530qa.ObjectConstructor
        /* renamed from: a */
        public T mo4551a() {
            return this.f18069a.m5360a(this.f18070b);
        }
    }

    public C4569g(Map<Type, InstanceCreator<?>> map) {
        this.f18065a = map;
    }

    /* renamed from: a */
    public <T> ObjectConstructor<T> m4563a(TypeToken<T> aVar) {
        C4572h hVar;
        Type type = aVar.getType();
        Class<? super T> rawType = aVar.getRawType();
        InstanceCreator<?> kVar = this.f18065a.get(type);
        if (kVar != null) {
            return new C4570a(this, kVar, type);
        }
        InstanceCreator<?> kVar2 = this.f18065a.get(rawType);
        if (kVar2 != null) {
            return new C4571b(this, kVar2, type);
        }
        ObjectConstructor<T> tVar = null;
        try {
            Constructor<? super T> declaredConstructor = rawType.getDeclaredConstructor(new Class[0]);
            if (!declaredConstructor.isAccessible()) {
                this.f18066b.mo3345a(declaredConstructor);
            }
            hVar = new C4572h(this, declaredConstructor);
        } catch (NoSuchMethodException unused) {
            hVar = null;
        }
        if (hVar != null) {
            return hVar;
        }
        if (Collection.class.isAssignableFrom(rawType)) {
            if (SortedSet.class.isAssignableFrom(rawType)) {
                tVar = new C4573i(this);
            } else if (EnumSet.class.isAssignableFrom(rawType)) {
                tVar = new C4574j(this, type);
            } else if (Set.class.isAssignableFrom(rawType)) {
                tVar = new C4575k(this);
            } else if (Queue.class.isAssignableFrom(rawType)) {
                tVar = new C4576l(this);
            } else {
                tVar = new C4577m(this);
            }
        } else if (Map.class.isAssignableFrom(rawType)) {
            if (ConcurrentNavigableMap.class.isAssignableFrom(rawType)) {
                tVar = new C4578n(this);
            } else if (ConcurrentMap.class.isAssignableFrom(rawType)) {
                tVar = new ConstructorConstructor(this);
            } else if (SortedMap.class.isAssignableFrom(rawType)) {
                tVar = new C4565c(this);
            } else if (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(TypeToken.get(((ParameterizedType) type).getActualTypeArguments()[0]).getRawType())) {
                tVar = new C4567e(this);
            } else {
                tVar = new C4566d(this);
            }
        }
        return tVar != null ? tVar : new C4568f(this, rawType, type);
    }

    public String toString() {
        return this.f18065a.toString();
    }
}
