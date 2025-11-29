package com.google.common.reflect;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicates;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import com.google.common.collect.UnmodifiableIterator;
import java.io.Serializable;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.security.AccessControlException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class Types {

    /* renamed from: a */
    public static final Function<Type, String> f26367a = new Function<Type, String>() { // from class: com.google.common.reflect.Types.1
        /* renamed from: a */
        public String apply(Type type) {
            return JavaVersion.f26379e.mo16957b(type);
        }
    };

    /* renamed from: b */
    public static final Joiner f26368b = Joiner.m19075a(", ").mo19068b("null");

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public enum ClassOwnership {
        OWNED_BY_ENCLOSING_CLASS { // from class: com.google.common.reflect.Types.ClassOwnership.1
            @Override // com.google.common.reflect.Types.ClassOwnership
            /* renamed from: a */
            public Class<?> mo16960a(Class<?> cls) {
                return cls.getEnclosingClass();
            }
        },
        LOCAL_CLASS_HAS_NO_OWNER { // from class: com.google.common.reflect.Types.ClassOwnership.2
            @Override // com.google.common.reflect.Types.ClassOwnership
            /* renamed from: a */
            public Class<?> mo16960a(Class<?> cls) {
                if (cls.isLocalClass()) {
                    return null;
                }
                return cls.getEnclosingClass();
            }
        };
        

        /* renamed from: c */
        public static final ClassOwnership f26372c = m16961c();

        /* renamed from: c */
        public static ClassOwnership m16961c() {
            ClassOwnership[] values;
            new C1LocalClass<String>() { // from class: com.google.common.reflect.Types.ClassOwnership.3
            };
            ParameterizedType parameterizedType = (ParameterizedType) C38673.class.getGenericSuperclass();
            for (ClassOwnership classOwnership : values()) {
                if (classOwnership.mo16960a(C1LocalClass.class) == parameterizedType.getOwnerType()) {
                    return classOwnership;
                }
            }
            throw new AssertionError();
        }

        /* renamed from: a */
        public abstract Class<?> mo16960a(Class<?> cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class GenericArrayTypeImpl implements GenericArrayType, Serializable {

        /* renamed from: a */
        public final Type f26374a;

        public GenericArrayTypeImpl(Type type) {
            this.f26374a = JavaVersion.f26379e.mo16955c(type);
        }

        public boolean equals(Object obj) {
            if (obj instanceof GenericArrayType) {
                return Objects.m19052a(getGenericComponentType(), ((GenericArrayType) obj).getGenericComponentType());
            }
            return false;
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f26374a;
        }

        public int hashCode() {
            return this.f26374a.hashCode();
        }

        public String toString() {
            return Types.m16967e(this.f26374a) + "[]";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public enum JavaVersion {
        JAVA6 { // from class: com.google.common.reflect.Types.JavaVersion.1
            @Override // com.google.common.reflect.Types.JavaVersion
            /* renamed from: c */
            public Type mo16955c(Type type) {
                Preconditions.m19035a(type);
                if (!(type instanceof Class)) {
                    return type;
                }
                Class cls = (Class) type;
                return cls.isArray() ? new GenericArrayTypeImpl(cls.getComponentType()) : type;
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            /* renamed from: a */
            public GenericArrayType mo16958a(Type type) {
                return new GenericArrayTypeImpl(type);
            }
        },
        JAVA7 { // from class: com.google.common.reflect.Types.JavaVersion.2
            @Override // com.google.common.reflect.Types.JavaVersion
            /* renamed from: a */
            public Type mo16958a(Type type) {
                if (type instanceof Class) {
                    return Types.m16985a((Class<?>) type);
                }
                return new GenericArrayTypeImpl(type);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            /* renamed from: c */
            public Type mo16955c(Type type) {
                Preconditions.m19035a(type);
                return type;
            }
        },
        JAVA8 { // from class: com.google.common.reflect.Types.JavaVersion.3
            @Override // com.google.common.reflect.Types.JavaVersion
            /* renamed from: a */
            public Type mo16958a(Type type) {
                return JavaVersion.JAVA7.mo16958a(type);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            /* renamed from: b */
            public String mo16957b(Type type) {
                Throwable e;
                try {
                    return (String) Type.class.getMethod("getTypeName", new Class[0]).invoke(type, new Object[0]);
                } catch (IllegalAccessException e2) {
                    e = e2;
                    throw new RuntimeException(e);
                } catch (NoSuchMethodException unused) {
                    throw new AssertionError("Type.getTypeName should be available in Java 8");
                } catch (InvocationTargetException e3) {
                    e = e3;
                    throw new RuntimeException(e);
                }
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            /* renamed from: c */
            public Type mo16955c(Type type) {
                return JavaVersion.JAVA7.mo16955c(type);
            }
        },
        JAVA9 { // from class: com.google.common.reflect.Types.JavaVersion.4
            @Override // com.google.common.reflect.Types.JavaVersion
            /* renamed from: a */
            public Type mo16958a(Type type) {
                return JavaVersion.JAVA8.mo16958a(type);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            /* renamed from: b */
            public String mo16957b(Type type) {
                return JavaVersion.JAVA8.mo16957b(type);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            /* renamed from: c */
            public Type mo16955c(Type type) {
                return JavaVersion.JAVA8.mo16955c(type);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            /* renamed from: c */
            public boolean mo16956c() {
                return false;
            }
        };
        

        /* renamed from: e */
        public static final JavaVersion f26379e;

        static {
            if (AnnotatedElement.class.isAssignableFrom(TypeVariable.class)) {
                if (new TypeCapture<Map.Entry<String, int[][]>>() { // from class: com.google.common.reflect.Types.JavaVersion.5
                }.m17051b().toString().contains("java.util.Map.java.util.Map")) {
                    f26379e = JAVA8;
                } else {
                    f26379e = JAVA9;
                }
            } else if (new TypeCapture<int[]>() { // from class: com.google.common.reflect.Types.JavaVersion.6
            }.m17051b() instanceof Class) {
                f26379e = JAVA7;
            } else {
                f26379e = JAVA6;
            }
        }

        /* renamed from: a */
        public final ImmutableList<Type> m16959a(Type[] typeArr) {
            ImmutableList.Builder n = ImmutableList.m18413n();
            for (Type type : typeArr) {
                n.mo18319a((ImmutableList.Builder) mo16955c(type));
            }
            return n.m18411a();
        }

        /* renamed from: a */
        public abstract Type mo16958a(Type type);

        /* renamed from: b */
        public String mo16957b(Type type) {
            return Types.m16967e(type);
        }

        /* renamed from: c */
        public abstract Type mo16955c(Type type);

        /* renamed from: c */
        public boolean mo16956c() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class NativeTypeVariableEquals<X> {

        /* renamed from: a */
        public static final boolean f26381a = !NativeTypeVariableEquals.class.getTypeParameters()[0].equals(Types.m16982a(NativeTypeVariableEquals.class, "X", new Type[0]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class ParameterizedTypeImpl implements ParameterizedType, Serializable {

        /* renamed from: a */
        public final Type f26382a;

        /* renamed from: b */
        public final ImmutableList<Type> f26383b;

        /* renamed from: c */
        public final Class<?> f26384c;

        public ParameterizedTypeImpl(Type type, Class<?> cls, Type[] typeArr) {
            Preconditions.m19035a(cls);
            Preconditions.m19032a(typeArr.length == cls.getTypeParameters().length);
            Types.m16970b(typeArr, "type parameter");
            this.f26382a = type;
            this.f26384c = cls;
            this.f26383b = JavaVersion.f26379e.m16959a(typeArr);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) obj;
            return getRawType().equals(parameterizedType.getRawType()) && Objects.m19052a(getOwnerType(), parameterizedType.getOwnerType()) && Arrays.equals(getActualTypeArguments(), parameterizedType.getActualTypeArguments());
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return Types.m16972b((Collection<Type>) this.f26383b);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.f26382a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f26384c;
        }

        public int hashCode() {
            Type type = this.f26382a;
            return ((type == null ? 0 : type.hashCode()) ^ this.f26383b.hashCode()) ^ this.f26384c.hashCode();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            if (this.f26382a != null && JavaVersion.f26379e.mo16956c()) {
                sb.append(JavaVersion.f26379e.mo16957b(this.f26382a));
                sb.append('.');
            }
            sb.append(this.f26384c.getName());
            sb.append('<');
            sb.append(Types.f26368b.m19076a(Iterables.m18309a((Iterable) this.f26383b, Types.f26367a)));
            sb.append('>');
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class TypeVariableImpl<D extends GenericDeclaration> {

        /* renamed from: a */
        public final D f26385a;

        /* renamed from: b */
        public final String f26386b;

        /* renamed from: c */
        public final ImmutableList<Type> f26387c;

        public TypeVariableImpl(D d, String str, Type[] typeArr) {
            Types.m16970b(typeArr, "bound for type variable");
            Preconditions.m19035a(d);
            this.f26385a = d;
            Preconditions.m19035a(str);
            this.f26386b = str;
            this.f26387c = ImmutableList.m18414c(typeArr);
        }

        /* renamed from: a */
        public D m16954a() {
            return this.f26385a;
        }

        /* renamed from: b */
        public String m16953b() {
            return this.f26386b;
        }

        public boolean equals(Object obj) {
            if (NativeTypeVariableEquals.f26381a) {
                if (obj == null || !Proxy.isProxyClass(obj.getClass()) || !(Proxy.getInvocationHandler(obj) instanceof TypeVariableInvocationHandler)) {
                    return false;
                }
                TypeVariableImpl typeVariableImpl = ((TypeVariableInvocationHandler) Proxy.getInvocationHandler(obj)).f26389b;
                return this.f26386b.equals(typeVariableImpl.m16953b()) && this.f26385a.equals(typeVariableImpl.m16954a()) && this.f26387c.equals(typeVariableImpl.f26387c);
            } else if (!(obj instanceof TypeVariable)) {
                return false;
            } else {
                TypeVariable typeVariable = (TypeVariable) obj;
                return this.f26386b.equals(typeVariable.getName()) && this.f26385a.equals(typeVariable.getGenericDeclaration());
            }
        }

        public int hashCode() {
            return this.f26385a.hashCode() ^ this.f26386b.hashCode();
        }

        public String toString() {
            return this.f26386b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class TypeVariableInvocationHandler implements InvocationHandler {

        /* renamed from: a */
        public static final ImmutableMap<String, Method> f26388a;

        /* renamed from: b */
        public final TypeVariableImpl<?> f26389b;

        static {
            Method[] methods;
            ImmutableMap.Builder b = ImmutableMap.m18398b();
            for (Method method : TypeVariableImpl.class.getMethods()) {
                if (method.getDeclaringClass().equals(TypeVariableImpl.class)) {
                    try {
                        method.setAccessible(true);
                    } catch (AccessControlException unused) {
                    }
                    b.mo18335a(method.getName(), method);
                }
            }
            f26388a = b.mo18338a();
        }

        public TypeVariableInvocationHandler(TypeVariableImpl<?> typeVariableImpl) {
            this.f26389b = typeVariableImpl;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Method method2 = f26388a.get(name);
            if (method2 != null) {
                try {
                    return method2.invoke(this.f26389b, objArr);
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            } else {
                throw new UnsupportedOperationException(name);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class WildcardTypeImpl implements WildcardType, Serializable {

        /* renamed from: a */
        public final ImmutableList<Type> f26390a;

        /* renamed from: b */
        public final ImmutableList<Type> f26391b;

        public WildcardTypeImpl(Type[] typeArr, Type[] typeArr2) {
            Types.m16970b(typeArr, "lower bound for wildcard");
            Types.m16970b(typeArr2, "upper bound for wildcard");
            this.f26390a = JavaVersion.f26379e.m16959a(typeArr);
            this.f26391b = JavaVersion.f26379e.m16959a(typeArr2);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) obj;
            return this.f26390a.equals(Arrays.asList(wildcardType.getLowerBounds())) && this.f26391b.equals(Arrays.asList(wildcardType.getUpperBounds()));
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            return Types.m16972b((Collection<Type>) this.f26390a);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return Types.m16972b((Collection<Type>) this.f26391b);
        }

        public int hashCode() {
            return this.f26390a.hashCode() ^ this.f26391b.hashCode();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("?");
            UnmodifiableIterator<Type> it = this.f26390a.iterator();
            while (it.hasNext()) {
                sb.append(" super ");
                sb.append(JavaVersion.f26379e.mo16957b(it.next()));
            }
            for (Type type : Types.m16975b((Iterable<Type>) this.f26391b)) {
                sb.append(" extends ");
                sb.append(JavaVersion.f26379e.mo16957b(type));
            }
            return sb.toString();
        }
    }

    @VisibleForTesting
    /* renamed from: c */
    public static WildcardType m16969c(Type type) {
        return new WildcardTypeImpl(new Type[0], new Type[]{type});
    }

    @VisibleForTesting
    /* renamed from: d */
    public static WildcardType m16968d(Type type) {
        return new WildcardTypeImpl(new Type[]{type}, new Type[]{Object.class});
    }

    /* renamed from: e */
    public static String m16967e(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    /* renamed from: b */
    public static Type m16973b(Type type) {
        if (!(type instanceof WildcardType)) {
            return JavaVersion.f26379e.mo16958a(type);
        }
        WildcardType wildcardType = (WildcardType) type;
        Type[] lowerBounds = wildcardType.getLowerBounds();
        boolean z = true;
        Preconditions.m19031a(lowerBounds.length <= 1, "Wildcard cannot have more than one lower bounds.");
        if (lowerBounds.length == 1) {
            return m16968d(m16973b(lowerBounds[0]));
        }
        Type[] upperBounds = wildcardType.getUpperBounds();
        if (upperBounds.length != 1) {
            z = false;
        }
        Preconditions.m19031a(z, "Wildcard should have only one upper bound.");
        return m16969c(m16973b(upperBounds[0]));
    }

    /* renamed from: a */
    public static ParameterizedType m16980a(Type type, Class<?> cls, Type... typeArr) {
        if (type == null) {
            return m16984a(cls, typeArr);
        }
        Preconditions.m19035a(typeArr);
        Preconditions.m19026a(cls.getEnclosingClass() != null, "Owner type for unenclosed %s", cls);
        return new ParameterizedTypeImpl(type, cls, typeArr);
    }

    /* renamed from: a */
    public static ParameterizedType m16984a(Class<?> cls, Type... typeArr) {
        return new ParameterizedTypeImpl(ClassOwnership.f26372c.mo16960a(cls), cls, typeArr);
    }

    /* renamed from: a */
    public static <D extends GenericDeclaration> TypeVariable<D> m16982a(D d, String str, Type... typeArr) {
        if (typeArr.length == 0) {
            typeArr = new Type[]{Object.class};
        }
        return m16974b(d, str, typeArr);
    }

    /* renamed from: b */
    public static Type m16971b(Type[] typeArr) {
        for (Type type : typeArr) {
            Type a = m16981a(type);
            if (a != null) {
                if (a instanceof Class) {
                    Class cls = (Class) a;
                    if (cls.isPrimitive()) {
                        return cls;
                    }
                }
                return m16969c(a);
            }
        }
        return null;
    }

    /* renamed from: a */
    public static Type m16981a(Type type) {
        Preconditions.m19035a(type);
        final AtomicReference atomicReference = new AtomicReference();
        new TypeVisitor() { // from class: com.google.common.reflect.Types.2
            @Override // com.google.common.reflect.TypeVisitor
            /* renamed from: a */
            public void mo16963a(TypeVariable<?> typeVariable) {
                atomicReference.set(Types.m16971b(typeVariable.getBounds()));
            }

            @Override // com.google.common.reflect.TypeVisitor
            /* renamed from: a */
            public void mo16962a(WildcardType wildcardType) {
                atomicReference.set(Types.m16971b(wildcardType.getUpperBounds()));
            }

            @Override // com.google.common.reflect.TypeVisitor
            /* renamed from: a */
            public void mo16964a(GenericArrayType genericArrayType) {
                atomicReference.set(genericArrayType.getGenericComponentType());
            }

            @Override // com.google.common.reflect.TypeVisitor
            /* renamed from: a */
            public void mo16965a(Class<?> cls) {
                atomicReference.set(cls.getComponentType());
            }
        }.m16987a(type);
        return (Type) atomicReference.get();
    }

    /* renamed from: a */
    public static Class<?> m16985a(Class<?> cls) {
        return Array.newInstance(cls, 0).getClass();
    }

    /* renamed from: b */
    public static <D extends GenericDeclaration> TypeVariable<D> m16974b(D d, String str, Type[] typeArr) {
        return (TypeVariable) Reflection.m17052a(TypeVariable.class, new TypeVariableInvocationHandler(new TypeVariableImpl(d, str, typeArr)));
    }

    /* renamed from: b */
    public static Type[] m16972b(Collection<Type> collection) {
        return (Type[]) collection.toArray(new Type[collection.size()]);
    }

    /* renamed from: b */
    public static Iterable<Type> m16975b(Iterable<Type> iterable) {
        return Iterables.m18297b((Iterable) iterable, Predicates.m19011a(Predicates.m19007a(Object.class)));
    }

    /* renamed from: b */
    public static void m16970b(Type[] typeArr, String str) {
        Class cls;
        for (Type type : typeArr) {
            if (type instanceof Class) {
                Preconditions.m19024a(!cls.isPrimitive(), "Primitive type '%s' used as %s", (Class) type, str);
            }
        }
    }
}
