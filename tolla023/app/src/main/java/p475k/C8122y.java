package p475k;

import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Objects;
import javax.annotation.Nullable;
import p451h.AbstractC7666f0;
import p466i.C7949f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: k.y */
/* loaded from: classes2.dex */
public final class C8122y {

    /* renamed from: a */
    static final Type[] f31489a = new Type[0];

    /* renamed from: k.y$a */
    /* loaded from: classes2.dex */
    public static final class C8123a implements GenericArrayType {

        /* renamed from: a */
        private final Type f31490a;

        C8123a(Type type) {
            this.f31490a = type;
        }

        public boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && C8122y.m273d(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f31490a;
        }

        public int hashCode() {
            return this.f31490a.hashCode();
        }

        public String toString() {
            return C8122y.m257t(this.f31490a) + "[]";
        }
    }

    /* renamed from: k.y$b */
    /* loaded from: classes2.dex */
    public static final class C8124b implements ParameterizedType {
        @Nullable

        /* renamed from: a */
        private final Type f31491a;

        /* renamed from: b */
        private final Type f31492b;

        /* renamed from: c */
        private final Type[] f31493c;

        public C8124b(@Nullable Type type, Type type2, Type... typeArr) {
            if (type2 instanceof Class) {
                if ((type == null) != (((Class) type2).getEnclosingClass() != null ? false : true)) {
                    throw new IllegalArgumentException();
                }
            }
            for (Type type3 : typeArr) {
                Objects.requireNonNull(type3, "typeArgument == null");
                C8122y.m275b(type3);
            }
            this.f31491a = type;
            this.f31492b = type2;
            this.f31493c = (Type[]) typeArr.clone();
        }

        public boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && C8122y.m273d(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.f31493c.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        @Nullable
        public Type getOwnerType() {
            return this.f31491a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f31492b;
        }

        public int hashCode() {
            int hashCode = Arrays.hashCode(this.f31493c) ^ this.f31492b.hashCode();
            Type type = this.f31491a;
            return hashCode ^ (type != null ? type.hashCode() : 0);
        }

        public String toString() {
            Type[] typeArr = this.f31493c;
            if (typeArr.length == 0) {
                return C8122y.m257t(this.f31492b);
            }
            StringBuilder sb = new StringBuilder((typeArr.length + 1) * 30);
            sb.append(C8122y.m257t(this.f31492b));
            sb.append("<");
            sb.append(C8122y.m257t(this.f31493c[0]));
            for (int i = 1; i < this.f31493c.length; i++) {
                sb.append(", ");
                sb.append(C8122y.m257t(this.f31493c[i]));
            }
            sb.append(">");
            return sb.toString();
        }
    }

    /* renamed from: k.y$c */
    /* loaded from: classes2.dex */
    public static final class C8125c implements WildcardType {

        /* renamed from: a */
        private final Type f31494a;
        @Nullable

        /* renamed from: b */
        private final Type f31495b;

        C8125c(Type[] typeArr, Type[] typeArr2) {
            if (typeArr2.length <= 1) {
                if (typeArr.length != 1) {
                    throw new IllegalArgumentException();
                }
                if (typeArr2.length != 1) {
                    Objects.requireNonNull(typeArr[0]);
                    C8122y.m275b(typeArr[0]);
                    this.f31495b = null;
                    this.f31494a = typeArr[0];
                    return;
                }
                Objects.requireNonNull(typeArr2[0]);
                C8122y.m275b(typeArr2[0]);
                if (typeArr[0] != Object.class) {
                    throw new IllegalArgumentException();
                }
                this.f31495b = typeArr2[0];
                this.f31494a = Object.class;
                return;
            }
            throw new IllegalArgumentException();
        }

        public boolean equals(Object obj) {
            return (obj instanceof WildcardType) && C8122y.m273d(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.f31495b;
            return type != null ? new Type[]{type} : C8122y.f31489a;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.f31494a};
        }

        public int hashCode() {
            Type type = this.f31495b;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.f31494a.hashCode() + 31);
        }

        public String toString() {
            StringBuilder sb;
            Type type;
            if (this.f31495b != null) {
                sb = new StringBuilder();
                sb.append("? super ");
                type = this.f31495b;
            } else if (this.f31494a == Object.class) {
                return "?";
            } else {
                sb = new StringBuilder();
                sb.append("? extends ");
                type = this.f31494a;
            }
            sb.append(C8122y.m257t(type));
            return sb.toString();
        }
    }

    /* renamed from: a */
    public static AbstractC7666f0 m276a(AbstractC7666f0 abstractC7666f0) {
        C7949f c7949f = new C7949f();
        abstractC7666f0.source().mo541x(c7949f);
        return AbstractC7666f0.create(abstractC7666f0.contentType(), abstractC7666f0.contentLength(), c7949f);
    }

    /* renamed from: b */
    static void m275b(Type type) {
        if (!(type instanceof Class) || !((Class) type).isPrimitive()) {
            return;
        }
        throw new IllegalArgumentException();
    }

    @Nullable
    /* renamed from: c */
    private static Class<?> m274c(TypeVariable<?> typeVariable) {
        Object genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    /* renamed from: d */
    static boolean m273d(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            Type ownerType = parameterizedType.getOwnerType();
            Type ownerType2 = parameterizedType2.getOwnerType();
            return (ownerType == ownerType2 || (ownerType != null && ownerType.equals(ownerType2))) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        } else if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return m273d(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        } else if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        } else if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        } else {
            TypeVariable typeVariable = (TypeVariable) type;
            TypeVariable typeVariable2 = (TypeVariable) type2;
            return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
        }
    }

    /* renamed from: e */
    static Type m272e(Type type, Class<?> cls, Class<?> cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i = 0; i < length; i++) {
                if (interfaces[i] == cls2) {
                    return cls.getGenericInterfaces()[i];
                }
                if (cls2.isAssignableFrom(interfaces[i])) {
                    return m272e(cls.getGenericInterfaces()[i], interfaces[i], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<? super Object> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return m272e(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* renamed from: f */
    public static Type m271f(int i, ParameterizedType parameterizedType) {
        Type type = parameterizedType.getActualTypeArguments()[i];
        return type instanceof WildcardType ? ((WildcardType) type).getLowerBounds()[0] : type;
    }

    /* renamed from: g */
    public static Type m270g(int i, ParameterizedType parameterizedType) {
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (i >= 0 && i < actualTypeArguments.length) {
            Type type = actualTypeArguments[i];
            return type instanceof WildcardType ? ((WildcardType) type).getUpperBounds()[0] : type;
        }
        throw new IllegalArgumentException("Index " + i + " not in range [0," + actualTypeArguments.length + ") for " + parameterizedType);
    }

    /* renamed from: h */
    public static Class<?> m269h(Type type) {
        Objects.requireNonNull(type, "type == null");
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            if (!(rawType instanceof Class)) {
                throw new IllegalArgumentException();
            }
            return (Class) rawType;
        } else if (type instanceof GenericArrayType) {
            return Array.newInstance(m269h(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        } else {
            if (type instanceof TypeVariable) {
                return Object.class;
            }
            if (type instanceof WildcardType) {
                return m269h(((WildcardType) type).getUpperBounds()[0]);
            }
            throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + type.getClass().getName());
        }
    }

    /* renamed from: i */
    public static Type m268i(Type type, Class<?> cls, Class<?> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return m260q(type, cls, m272e(type, cls, cls2));
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: j */
    public static boolean m267j(@Nullable Type type) {
        if (type instanceof Class) {
            return false;
        }
        if (type instanceof ParameterizedType) {
            for (Type type2 : ((ParameterizedType) type).getActualTypeArguments()) {
                if (m267j(type2)) {
                    return true;
                }
            }
            return false;
        } else if (type instanceof GenericArrayType) {
            return m267j(((GenericArrayType) type).getGenericComponentType());
        } else {
            if ((type instanceof TypeVariable) || (type instanceof WildcardType)) {
                return true;
            }
            throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
        }
    }

    /* renamed from: k */
    private static int m266k(Object[] objArr, Object obj) {
        for (int i = 0; i < objArr.length; i++) {
            if (obj.equals(objArr[i])) {
                return i;
            }
        }
        throw new NoSuchElementException();
    }

    /* renamed from: l */
    public static boolean m265l(Annotation[] annotationArr, Class<? extends Annotation> cls) {
        for (Annotation annotation : annotationArr) {
            if (cls.isInstance(annotation)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public static RuntimeException m264m(Method method, String str, Object... objArr) {
        return m263n(method, null, str, objArr);
    }

    /* renamed from: n */
    public static RuntimeException m263n(Method method, @Nullable Throwable th, String str, Object... objArr) {
        String format = String.format(str, objArr);
        return new IllegalArgumentException(format + "\n    for method " + method.getDeclaringClass().getSimpleName() + "." + method.getName(), th);
    }

    /* renamed from: o */
    public static RuntimeException m262o(Method method, int i, String str, Object... objArr) {
        return m264m(method, str + " (parameter #" + (i + 1) + ")", objArr);
    }

    /* renamed from: p */
    public static RuntimeException m261p(Method method, Throwable th, int i, String str, Object... objArr) {
        return m263n(method, th, str + " (parameter #" + (i + 1) + ")", objArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r10 = r10;
     */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static Type m260q(Type type, Class<?> cls, Type type2) {
        Type type3;
        while (type3 instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type3;
            Type m259r = m259r(type, cls, typeVariable);
            if (m259r == typeVariable) {
                return m259r;
            }
            type3 = m259r;
        }
        if (type3 instanceof Class) {
            Class cls2 = (Class) type3;
            if (cls2.isArray()) {
                Class<?> componentType = cls2.getComponentType();
                Type m260q = m260q(type, cls, componentType);
                return componentType == m260q ? cls2 : new C8123a(m260q);
            }
        }
        if (type3 instanceof GenericArrayType) {
            GenericArrayType genericArrayType = (GenericArrayType) type3;
            Type genericComponentType = genericArrayType.getGenericComponentType();
            Type m260q2 = m260q(type, cls, genericComponentType);
            return genericComponentType == m260q2 ? genericArrayType : new C8123a(m260q2);
        }
        if (type3 instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type3;
            Type ownerType = parameterizedType.getOwnerType();
            Type m260q3 = m260q(type, cls, ownerType);
            boolean z = m260q3 != ownerType;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            for (int i = 0; i < length; i++) {
                Type m260q4 = m260q(type, cls, actualTypeArguments[i]);
                if (m260q4 != actualTypeArguments[i]) {
                    if (!z) {
                        actualTypeArguments = (Type[]) actualTypeArguments.clone();
                        z = true;
                    }
                    actualTypeArguments[i] = m260q4;
                }
            }
            return z ? new C8124b(m260q3, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
        }
        boolean z2 = type3 instanceof WildcardType;
        WildcardType wildcardType = type3;
        if (z2) {
            WildcardType wildcardType2 = (WildcardType) type3;
            Type[] lowerBounds = wildcardType2.getLowerBounds();
            Type[] upperBounds = wildcardType2.getUpperBounds();
            if (lowerBounds.length == 1) {
                Type m260q5 = m260q(type, cls, lowerBounds[0]);
                wildcardType = wildcardType2;
                if (m260q5 != lowerBounds[0]) {
                    return new C8125c(new Type[]{Object.class}, new Type[]{m260q5});
                }
            } else {
                wildcardType = wildcardType2;
                if (upperBounds.length == 1) {
                    Type m260q6 = m260q(type, cls, upperBounds[0]);
                    wildcardType = wildcardType2;
                    if (m260q6 != upperBounds[0]) {
                        return new C8125c(new Type[]{m260q6}, f31489a);
                    }
                }
            }
        }
        return wildcardType;
    }

    /* renamed from: r */
    private static Type m259r(Type type, Class<?> cls, TypeVariable<?> typeVariable) {
        Class<?> m274c = m274c(typeVariable);
        if (m274c == null) {
            return typeVariable;
        }
        Type m272e = m272e(type, cls, m274c);
        if (!(m272e instanceof ParameterizedType)) {
            return typeVariable;
        }
        return ((ParameterizedType) m272e).getActualTypeArguments()[m266k(m274c.getTypeParameters(), typeVariable)];
    }

    /* renamed from: s */
    public static void m258s(Throwable th) {
        if (!(th instanceof VirtualMachineError)) {
            if (th instanceof ThreadDeath) {
                throw ((ThreadDeath) th);
            }
            if (th instanceof LinkageError) {
                throw ((LinkageError) th);
            }
            return;
        }
        throw ((VirtualMachineError) th);
    }

    /* renamed from: t */
    static String m257t(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }
}
