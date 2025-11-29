package com.google.common.reflect;

import com.google.common.annotations.Beta;
import com.google.common.base.Joiner;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.ForwardingSet;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.google.common.collect.Ordering;
import com.google.common.reflect.Invokable;
import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@Beta
/* loaded from: classes2.dex */
public abstract class TypeToken<T> extends TypeCapture<T> implements Serializable {

    /* renamed from: a */
    public final Type f26350a;

    /* renamed from: b */
    public transient TypeResolver f26351b;

    /* renamed from: c */
    public transient TypeResolver f26352c;

    /* renamed from: com.google.common.reflect.TypeToken$1 */
    /* loaded from: classes2.dex */
    public class C38521 extends Invokable.MethodInvokable<T> {
        public final /* synthetic */ TypeToken this$0;

        @Override // com.google.common.reflect.Invokable, com.google.common.reflect.Element
        /* renamed from: a */
        public TypeToken<T> mo17008a() {
            return this.this$0;
        }

        @Override // com.google.common.reflect.Element
        public String toString() {
            return mo17008a() + "." + super.toString();
        }
    }

    /* renamed from: com.google.common.reflect.TypeToken$2 */
    /* loaded from: classes2.dex */
    public class C38532 extends Invokable.ConstructorInvokable<T> {
        public final /* synthetic */ TypeToken this$0;

        @Override // com.google.common.reflect.Invokable, com.google.common.reflect.Element
        /* renamed from: a */
        public TypeToken<T> mo17008a() {
            return this.this$0;
        }

        @Override // com.google.common.reflect.Invokable.ConstructorInvokable
        /* renamed from: b */
        public Type[] mo17007b() {
            return this.this$0.m17012f().m17038b(super.mo17007b());
        }

        @Override // com.google.common.reflect.Element
        public String toString() {
            return mo17008a() + "(" + Joiner.m19075a(", ").m19071a((Object[]) mo17007b()) + ")";
        }
    }

    /* loaded from: classes2.dex */
    private static class Bounds {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class SimpleTypeToken<T> extends TypeToken<T> {
        public SimpleTypeToken(Type type) {
            super(type, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static abstract class TypeCollector<K> {

        /* renamed from: a */
        public static final TypeCollector<TypeToken<?>> f26357a = new TypeCollector<TypeToken<?>>() { // from class: com.google.common.reflect.TypeToken.TypeCollector.1
            /* renamed from: a */
            public Iterable<? extends TypeToken<?>> mo16994b(TypeToken<?> typeToken) {
                return typeToken.m17014d();
            }

            /* renamed from: b  reason: avoid collision after fix types in other method */
            public Class<?> mo16993c(TypeToken<?> typeToken) {
                return typeToken.m17011g();
            }

            /* renamed from: c  reason: avoid collision after fix types in other method */
            public TypeToken<?> mo16992d(TypeToken<?> typeToken) {
                return typeToken.m17013e();
            }
        };

        /* renamed from: b */
        public static final TypeCollector<Class<?>> f26358b = new TypeCollector<Class<?>>() { // from class: com.google.common.reflect.TypeToken.TypeCollector.2
            /* renamed from: a */
            public Iterable<? extends Class<?>> mo16994b(Class<?> cls) {
                return Arrays.asList(cls.getInterfaces());
            }

            /* renamed from: b  reason: avoid collision after fix types in other method */
            public Class<?> mo16993c(Class<?> cls) {
                return cls;
            }

            /* renamed from: c  reason: avoid collision after fix types in other method */
            public Class<?> mo16992d(Class<?> cls) {
                return cls.getSuperclass();
            }
        };

        /* loaded from: classes2.dex */
        private static class ForwardingTypeCollector<K> extends TypeCollector<K> {

            /* renamed from: c */
            public final TypeCollector<K> f26361c;

            public ForwardingTypeCollector(TypeCollector<K> typeCollector) {
                super(null);
                this.f26361c = typeCollector;
            }

            @Override // com.google.common.reflect.TypeToken.TypeCollector
            /* renamed from: b */
            public Iterable<? extends K> mo16994b(K k) {
                return this.f26361c.mo16994b(k);
            }

            @Override // com.google.common.reflect.TypeToken.TypeCollector
            /* renamed from: c */
            public Class<?> mo16993c(K k) {
                return this.f26361c.mo16993c(k);
            }

            @Override // com.google.common.reflect.TypeToken.TypeCollector
            /* renamed from: d */
            public K mo16992d(K k) {
                return this.f26361c.mo16992d(k);
            }
        }

        public TypeCollector() {
        }

        /* renamed from: a */
        public final TypeCollector<K> m17005a() {
            return new ForwardingTypeCollector<K>(this) { // from class: com.google.common.reflect.TypeToken.TypeCollector.3
                @Override // com.google.common.reflect.TypeToken.TypeCollector
                /* renamed from: a */
                public ImmutableList<K> mo16995a(Iterable<? extends K> iterable) {
                    ImmutableList.Builder n = ImmutableList.m18413n();
                    for (K k : iterable) {
                        if (!mo16993c(k).isInterface()) {
                            n.mo18319a((ImmutableList.Builder) k);
                        }
                    }
                    return super.mo16995a((Iterable) n.m18411a());
                }

                @Override // com.google.common.reflect.TypeToken.TypeCollector.ForwardingTypeCollector, com.google.common.reflect.TypeToken.TypeCollector
                /* renamed from: b */
                public Iterable<? extends K> mo16994b(K k) {
                    return ImmutableSet.m18356q();
                }
            };
        }

        /* renamed from: b */
        public abstract Iterable<? extends K> mo16994b(K k);

        /* renamed from: c */
        public abstract Class<?> mo16993c(K k);

        /* renamed from: d */
        public abstract K mo16992d(K k);

        public /* synthetic */ TypeCollector(C38521 r1) {
            this();
        }

        /* renamed from: a */
        public final ImmutableList<K> m17004a(K k) {
            return mo16995a((Iterable) ImmutableList.m18417b(k));
        }

        /* renamed from: a */
        public ImmutableList<K> mo16995a(Iterable<? extends K> iterable) {
            HashMap c = Maps.m18032c();
            for (K k : iterable) {
                m17003a((TypeCollector<K>) k, (Map<? super TypeCollector<K>, Integer>) c);
            }
            return m17002a(c, Ordering.m17845b().mo17753f());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public final int m17003a(K k, Map<? super K, Integer> map) {
            Integer num = map.get(k);
            if (num != null) {
                return num.intValue();
            }
            boolean isInterface = mo16993c(k).isInterface();
            int i = isInterface;
            for (K k2 : mo16994b(k)) {
                i = Math.max(i, m17003a((TypeCollector<K>) k2, (Map<? super TypeCollector<K>, Integer>) map));
            }
            K d = mo16992d(k);
            int i2 = i;
            if (d != null) {
                i2 = Math.max(i, m17003a((TypeCollector<K>) d, (Map<? super TypeCollector<K>, Integer>) map));
            }
            int i3 = i2 + 1;
            map.put(k, Integer.valueOf(i3));
            return i3;
        }

        /* renamed from: a */
        public static <K, V> ImmutableList<K> m17002a(final Map<K, V> map, final Comparator<? super V> comparator) {
            return (ImmutableList<K>) new Ordering<K>() { // from class: com.google.common.reflect.TypeToken.TypeCollector.4
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.common.collect.Ordering, java.util.Comparator
                public int compare(K k, K k2) {
                    return comparator.compare(map.get(k), map.get(k2));
                }
            }.mo17847a(map.keySet());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public enum TypeFilter implements Predicate<TypeToken<?>> {
        IGNORE_TYPE_VARIABLE_OR_WILDCARD { // from class: com.google.common.reflect.TypeToken.TypeFilter.1
            /* renamed from: a */
            public boolean apply(TypeToken<?> typeToken) {
                return !(typeToken.f26350a instanceof TypeVariable) && !(typeToken.f26350a instanceof WildcardType);
            }
        },
        INTERFACE_ONLY { // from class: com.google.common.reflect.TypeToken.TypeFilter.2
            /* renamed from: a */
            public boolean apply(TypeToken<?> typeToken) {
                return typeToken.m17011g().isInterface();
            }
        };

        /* synthetic */ TypeFilter(C38521 r3) {
            this();
        }
    }

    public /* synthetic */ TypeToken(Type type, C38521 r2) {
        this(type);
    }

    /* renamed from: d */
    public final ImmutableList<TypeToken<? super T>> m17014d() {
        Type type = this.f26350a;
        if (type instanceof TypeVariable) {
            return m17020a(((TypeVariable) type).getBounds());
        }
        if (type instanceof WildcardType) {
            return m17020a(((WildcardType) type).getUpperBounds());
        }
        ImmutableList.Builder n = ImmutableList.m18413n();
        for (Type type2 : m17011g().getGenericInterfaces()) {
            n.mo18319a((ImmutableList.Builder) m17015c(type2));
        }
        return n.m18411a();
    }

    /* renamed from: e */
    public final TypeToken<? super T> m17013e() {
        Type type = this.f26350a;
        if (type instanceof TypeVariable) {
            return m17021a(((TypeVariable) type).getBounds()[0]);
        }
        if (type instanceof WildcardType) {
            return m17021a(((WildcardType) type).getUpperBounds()[0]);
        }
        Type genericSuperclass = m17011g().getGenericSuperclass();
        if (genericSuperclass == null) {
            return null;
        }
        return (TypeToken<? super T>) m17015c(genericSuperclass);
    }

    public boolean equals(Object obj) {
        if (obj instanceof TypeToken) {
            return this.f26350a.equals(((TypeToken) obj).f26350a);
        }
        return false;
    }

    /* renamed from: f */
    public final TypeResolver m17012f() {
        TypeResolver typeResolver = this.f26351b;
        if (typeResolver != null) {
            return typeResolver;
        }
        TypeResolver b = TypeResolver.m17040b(this.f26350a);
        this.f26351b = b;
        return b;
    }

    /* renamed from: g */
    public final Class<? super T> m17011g() {
        return m17010h().iterator().next();
    }

    /* renamed from: h */
    public final ImmutableSet<Class<? super T>> m17010h() {
        final ImmutableSet.Builder n = ImmutableSet.m18357n();
        new TypeVisitor() { // from class: com.google.common.reflect.TypeToken.4
            @Override // com.google.common.reflect.TypeVisitor
            /* renamed from: a */
            public void mo16963a(TypeVariable<?> typeVariable) {
                m16987a(typeVariable.getBounds());
            }

            @Override // com.google.common.reflect.TypeVisitor
            /* renamed from: a */
            public void mo16962a(WildcardType wildcardType) {
                m16987a(wildcardType.getUpperBounds());
            }

            @Override // com.google.common.reflect.TypeVisitor
            /* renamed from: a */
            public void mo16988a(ParameterizedType parameterizedType) {
                n.mo18319a((ImmutableSet.Builder) ((Class) parameterizedType.getRawType()));
            }

            @Override // com.google.common.reflect.TypeVisitor
            /* renamed from: a */
            public void mo16965a(Class<?> cls) {
                n.mo18319a((ImmutableSet.Builder) cls);
            }

            @Override // com.google.common.reflect.TypeVisitor
            /* renamed from: a */
            public void mo16964a(GenericArrayType genericArrayType) {
                n.mo18319a((ImmutableSet.Builder) Types.m16985a((Class<?>) TypeToken.m17018b(genericArrayType.getGenericComponentType()).m17011g()));
            }
        }.m16987a(this.f26350a);
        return n.mo18320a();
    }

    public int hashCode() {
        return this.f26350a.hashCode();
    }

    /* renamed from: i */
    public final TypeToken<T>.TypeSet m17009i() {
        return new TypeSet();
    }

    public String toString() {
        return Types.m16967e(this.f26350a);
    }

    /* renamed from: com.google.common.reflect.TypeToken$3 */
    /* loaded from: classes2.dex */
    public class C38543 extends TypeVisitor {
        public final /* synthetic */ TypeToken this$0;

        @Override // com.google.common.reflect.TypeVisitor
        /* renamed from: a */
        public void mo16963a(TypeVariable<?> typeVariable) {
            throw new IllegalArgumentException(this.this$0.f26350a + "contains a type variable and is not safe for the operation");
        }

        @Override // com.google.common.reflect.TypeVisitor
        /* renamed from: a */
        public void mo16962a(WildcardType wildcardType) {
            m16987a(wildcardType.getLowerBounds());
            m16987a(wildcardType.getUpperBounds());
        }

        @Override // com.google.common.reflect.TypeVisitor
        /* renamed from: a */
        public void mo16988a(ParameterizedType parameterizedType) {
            m16987a(parameterizedType.getActualTypeArguments());
            m16987a(parameterizedType.getOwnerType());
        }

        @Override // com.google.common.reflect.TypeVisitor
        /* renamed from: a */
        public void mo16964a(GenericArrayType genericArrayType) {
            m16987a(genericArrayType.getGenericComponentType());
        }
    }

    /* loaded from: classes2.dex */
    private final class ClassSet extends TypeToken<T>.TypeSet {

        /* renamed from: b */
        public transient ImmutableSet<TypeToken<? super T>> f26354b;
        public final /* synthetic */ TypeToken this$0;

        @Override // com.google.common.reflect.TypeToken.TypeSet
        /* renamed from: t */
        public Set<Class<? super T>> mo16989t() {
            return ImmutableSet.m18364a((Collection) TypeCollector.f26358b.m17005a().mo16995a(this.this$0.m17010h()));
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public Set<TypeToken<? super T>> mo16793q() {
            ImmutableSet<TypeToken<? super T>> immutableSet = this.f26354b;
            if (immutableSet != null) {
                return immutableSet;
            }
            ImmutableSet<TypeToken<? super T>> e = FluentIterable.m18501a(TypeCollector.f26357a.m17005a().m17004a((TypeCollector<TypeToken<?>>) this.this$0)).m18503a(TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD).m18497e();
            this.f26354b = e;
            return e;
        }
    }

    /* loaded from: classes2.dex */
    private final class InterfaceSet extends TypeToken<T>.TypeSet {

        /* renamed from: b */
        public final transient TypeToken<T>.TypeSet f26355b;

        /* renamed from: c */
        public transient ImmutableSet<TypeToken<? super T>> f26356c;
        public final /* synthetic */ TypeToken this$0;

        @Override // com.google.common.reflect.TypeToken.TypeSet
        /* renamed from: t */
        public Set<Class<? super T>> mo16989t() {
            return FluentIterable.m18501a(TypeCollector.f26358b.mo16995a(this.this$0.m17010h())).m18503a(new Predicate<Class<?>>() { // from class: com.google.common.reflect.TypeToken.InterfaceSet.1
                /* renamed from: a */
                public boolean apply(Class<?> cls) {
                    return cls.isInterface();
                }
            }).m18497e();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public Set<TypeToken<? super T>> mo16793q() {
            ImmutableSet<TypeToken<? super T>> immutableSet = this.f26356c;
            if (immutableSet != null) {
                return immutableSet;
            }
            ImmutableSet<TypeToken<? super T>> e = FluentIterable.m18501a(this.f26355b).m18503a(TypeFilter.INTERFACE_ONLY).m18497e();
            this.f26356c = e;
            return e;
        }
    }

    /* loaded from: classes2.dex */
    public class TypeSet extends ForwardingSet<TypeToken<? super T>> implements Serializable {

        /* renamed from: a */
        public transient ImmutableSet<TypeToken<? super T>> f26365a;

        public TypeSet() {
        }

        /* renamed from: t */
        public Set<Class<? super T>> mo16989t() {
            return ImmutableSet.m18364a((Collection) TypeCollector.f26358b.mo16995a(TypeToken.this.m17010h()));
        }

        @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public Set<TypeToken<? super T>> mo16793q() {
            ImmutableSet<TypeToken<? super T>> immutableSet = this.f26365a;
            if (immutableSet != null) {
                return immutableSet;
            }
            ImmutableSet<TypeToken<? super T>> e = FluentIterable.m18501a(TypeCollector.f26357a.m17004a((TypeCollector<TypeToken<?>>) TypeToken.this)).m18503a(TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD).m18497e();
            this.f26365a = e;
            return e;
        }
    }

    public TypeToken() {
        this.f26350a = m17051b();
        Preconditions.m19016b(!(this.f26350a instanceof TypeVariable), "Cannot construct a TypeToken for a type variable.\nYou probably meant to call new TypeToken<%s>(getClass()) that can resolve the type variable for you.\nIf you do need to create a TypeToken of a type variable, please use TypeToken.of() instead.", this.f26350a);
    }

    /* renamed from: a */
    public static <T> TypeToken<T> m17022a(Class<T> cls) {
        return new SimpleTypeToken(cls);
    }

    /* renamed from: b */
    public static TypeToken<?> m17018b(Type type) {
        return new SimpleTypeToken(type);
    }

    /* renamed from: c */
    public final TypeToken<?> m17015c(Type type) {
        TypeToken<?> b = m17018b(m17017c().m17037c(type));
        b.f26352c = this.f26352c;
        b.f26351b = this.f26351b;
        return b;
    }

    /* renamed from: a */
    public final TypeToken<? super T> m17021a(Type type) {
        TypeToken<? super T> typeToken = (TypeToken<? super T>) m17018b(type);
        if (typeToken.m17011g().isInterface()) {
            return null;
        }
        return typeToken;
    }

    public TypeToken(Type type) {
        Preconditions.m19035a(type);
        this.f26350a = type;
    }

    /* renamed from: a */
    public final ImmutableList<TypeToken<? super T>> m17020a(Type[] typeArr) {
        ImmutableList.Builder n = ImmutableList.m18413n();
        for (Type type : typeArr) {
            TypeToken<?> b = m17018b(type);
            if (b.m17011g().isInterface()) {
                n.mo18319a((ImmutableList.Builder) b);
            }
        }
        return n.m18411a();
    }

    /* renamed from: c */
    public final TypeResolver m17017c() {
        TypeResolver typeResolver = this.f26352c;
        if (typeResolver != null) {
            return typeResolver;
        }
        TypeResolver a = TypeResolver.m17046a(this.f26350a);
        this.f26352c = a;
        return a;
    }
}
