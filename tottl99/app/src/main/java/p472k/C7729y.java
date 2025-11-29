package p472k;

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
import p448h.AbstractC7296f0;
import p462i.C7557f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: k.y */
/* loaded from: classes2.dex */
public final class C7729y {

    /* renamed from: a */
    static final Type[] f27768a = new Type[0];

    /* renamed from: k.y$a */
    /* loaded from: classes2.dex */
    public static final class C7730a implements GenericArrayType {

        /* renamed from: a */
        private final Type f27769a;

        C7730a(Type type) {
            this.f27769a = type;
        }

        public boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && C7729y.m32611d(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f27769a;
        }

        public int hashCode() {
            return this.f27769a.hashCode();
        }

        public String toString() {
            return C7729y.m32627t(this.f27769a) + "[]";
        }
    }

    /* renamed from: k.y$b */
    /* loaded from: classes2.dex */
    public static final class C7731b implements ParameterizedType {
        @Nullable

        /* renamed from: a */
        private final Type f27770a;

        /* renamed from: b */
        private final Type f27771b;

        /* renamed from: c */
        private final Type[] f27772c;

        public C7731b(@Nullable Type type, Type type2, Type... typeArr) {
            if (type2 instanceof Class) {
                if ((type == null) != (((Class) type2).getEnclosingClass() != null ? false : true)) {
                    throw new IllegalArgumentException();
                }
            }
            for (Type type3 : typeArr) {
                Objects.requireNonNull(type3, "typeArgument == null");
                C7729y.m32609b(type3);
            }
            this.f27770a = type;
            this.f27771b = type2;
            this.f27772c = (Type[]) typeArr.clone();
        }

        public boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && C7729y.m32611d(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.f27772c.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        @Nullable
        public Type getOwnerType() {
            return this.f27770a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f27771b;
        }

        public int hashCode() {
            int hashCode = Arrays.hashCode(this.f27772c) ^ this.f27771b.hashCode();
            Type type = this.f27770a;
            return hashCode ^ (type != null ? type.hashCode() : 0);
        }

        public String toString() {
            Type[] typeArr = this.f27772c;
            if (typeArr.length == 0) {
                return C7729y.m32627t(this.f27771b);
            }
            StringBuilder sb = new StringBuilder((typeArr.length + 1) * 30);
            sb.append(C7729y.m32627t(this.f27771b));
            sb.append("<");
            sb.append(C7729y.m32627t(this.f27772c[0]));
            for (int i = 1; i < this.f27772c.length; i++) {
                sb.append(", ");
                sb.append(C7729y.m32627t(this.f27772c[i]));
            }
            sb.append(">");
            return sb.toString();
        }
    }

    /* renamed from: k.y$c */
    /* loaded from: classes2.dex */
    public static final class C7732c implements WildcardType {

        /* renamed from: a */
        private final Type f27773a;
        @Nullable

        /* renamed from: b */
        private final Type f27774b;

        C7732c(Type[] typeArr, Type[] typeArr2) {
            if (typeArr2.length <= 1) {
                if (typeArr.length != 1) {
                    throw new IllegalArgumentException();
                }
                if (typeArr2.length != 1) {
                    Objects.requireNonNull(typeArr[0]);
                    C7729y.m32609b(typeArr[0]);
                    this.f27774b = null;
                    this.f27773a = typeArr[0];
                    return;
                }
                Objects.requireNonNull(typeArr2[0]);
                C7729y.m32609b(typeArr2[0]);
                if (typeArr[0] != Object.class) {
                    throw new IllegalArgumentException();
                }
                this.f27774b = typeArr2[0];
                this.f27773a = Object.class;
                return;
            }
            throw new IllegalArgumentException();
        }

        public boolean equals(Object obj) {
            return (obj instanceof WildcardType) && C7729y.m32611d(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.f27774b;
            return type != null ? new Type[]{type} : C7729y.f27768a;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.f27773a};
        }

        public int hashCode() {
            Type type = this.f27774b;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.f27773a.hashCode() + 31);
        }

        public String toString() {
            StringBuilder sb;
            Type type;
            if (this.f27774b != null) {
                sb = new StringBuilder();
                sb.append("? super ");
                type = this.f27774b;
            } else if (this.f27773a == Object.class) {
                return "?";
            } else {
                sb = new StringBuilder();
                sb.append("? extends ");
                type = this.f27773a;
            }
            sb.append(C7729y.m32627t(type));
            return sb.toString();
        }
    }

    /* renamed from: a */
    public static AbstractC7296f0 m32608a(AbstractC7296f0 abstractC7296f0) {
        C7557f c7557f = new C7557f();
        abstractC7296f0.source().mo26031v(c7557f);
        return AbstractC7296f0.create(abstractC7296f0.contentType(), abstractC7296f0.contentLength(), c7557f);
    }

    /* renamed from: b */
    static void m32609b(Type type) {
        if (!(type instanceof Class) || !((Class) type).isPrimitive()) {
            return;
        }
        throw new IllegalArgumentException();
    }

    @Nullable
    /* renamed from: c */
    private static Class<?> m32610c(TypeVariable<?> typeVariable) {
        Object genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    /* renamed from: d */
    static boolean m32611d(Type type, Type type2) {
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
                return m32611d(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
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
    static Type m32612e(Type type, Class<?> cls, Class<?> cls2) {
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
                    return m32612e(cls.getGenericInterfaces()[i], interfaces[i], cls2);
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
                    return m32612e(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* renamed from: f */
    public static Type m32613f(int i, ParameterizedType parameterizedType) {
        Type type = parameterizedType.getActualTypeArguments()[i];
        return type instanceof WildcardType ? ((WildcardType) type).getLowerBounds()[0] : type;
    }

    /* renamed from: g */
    public static Type m32614g(int i, ParameterizedType parameterizedType) {
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (i >= 0 && i < actualTypeArguments.length) {
            Type type = actualTypeArguments[i];
            return type instanceof WildcardType ? ((WildcardType) type).getUpperBounds()[0] : type;
        }
        throw new IllegalArgumentException("Index " + i + " not in range [0," + actualTypeArguments.length + ") for " + parameterizedType);
    }

    /* renamed from: h */
    public static Class<?> m32615h(Type type) {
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
            return Array.newInstance(m32615h(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        } else {
            if (type instanceof TypeVariable) {
                return Object.class;
            }
            if (type instanceof WildcardType) {
                return m32615h(((WildcardType) type).getUpperBounds()[0]);
            }
            throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + type.getClass().getName());
        }
    }

    /* renamed from: i */
    public static Type m32616i(Type type, Class<?> cls, Class<?> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return m32624q(type, cls, m32612e(type, cls, cls2));
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: j */
    public static boolean m32617j(@Nullable Type type) {
        if (type instanceof Class) {
            return false;
        }
        if (type instanceof ParameterizedType) {
            for (Type type2 : ((ParameterizedType) type).getActualTypeArguments()) {
                if (m32617j(type2)) {
                    return true;
                }
            }
            return false;
        } else if (type instanceof GenericArrayType) {
            return m32617j(((GenericArrayType) type).getGenericComponentType());
        } else {
            if ((type instanceof TypeVariable) || (type instanceof WildcardType)) {
                return true;
            }
            throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
        }
    }

    /* renamed from: k */
    private static int m32618k(Object[] objArr, Object obj) {
        for (int i = 0; i < objArr.length; i++) {
            if (obj.equals(objArr[i])) {
                return i;
            }
        }
        throw new NoSuchElementException();
    }

    /* renamed from: l */
    public static boolean m32619l(Annotation[] annotationArr, Class<? extends Annotation> cls) {
        for (Annotation annotation : annotationArr) {
            if (cls.isInstance(annotation)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public static RuntimeException m32620m(Method method, String str, Object... objArr) {
        return m32621n(method, null, str, objArr);
    }

    /* renamed from: n */
    public static RuntimeException m32621n(Method method, @Nullable Throwable th, String str, Object... objArr) {
        String format = String.format(str, objArr);
        return new IllegalArgumentException(format + "\n    for method " + method.getDeclaringClass().getSimpleName() + "." + method.getName(), th);
    }

    /* renamed from: o */
    public static RuntimeException m32622o(Method method, int i, String str, Object... objArr) {
        return m32620m(method, str + " (parameter #" + (i + 1) + ")", objArr);
    }

    /* renamed from: p */
    public static RuntimeException m32623p(Method method, Throwable th, int i, String str, Object... objArr) {
        return m32621n(method, th, str + " (parameter #" + (i + 1) + ")", objArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r10 = r10;
     */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static Type m32624q(Type type, Class<?> cls, Type type2) {
        Type type3;
        while (type3 instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type3;
            Type m32625r = m32625r(type, cls, typeVariable);
            if (m32625r == typeVariable) {
                return m32625r;
            }
            type3 = m32625r;
        }
        if (type3 instanceof Class) {
            Class cls2 = (Class) type3;
            if (cls2.isArray()) {
                Class<?> componentType = cls2.getComponentType();
                Type m32624q = m32624q(type, cls, componentType);
                return componentType == m32624q ? cls2 : new C7730a(m32624q);
            }
        }
        if (type3 instanceof GenericArrayType) {
            GenericArrayType genericArrayType = (GenericArrayType) type3;
            Type genericComponentType = genericArrayType.getGenericComponentType();
            Type m32624q2 = m32624q(type, cls, genericComponentType);
            return genericComponentType == m32624q2 ? genericArrayType : new C7730a(m32624q2);
        }
        if (type3 instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type3;
            Type ownerType = parameterizedType.getOwnerType();
            Type m32624q3 = m32624q(type, cls, ownerType);
            boolean z = m32624q3 != ownerType;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            for (int i = 0; i < length; i++) {
                Type m32624q4 = m32624q(type, cls, actualTypeArguments[i]);
                if (m32624q4 != actualTypeArguments[i]) {
                    if (!z) {
                        actualTypeArguments = (Type[]) actualTypeArguments.clone();
                        z = true;
                    }
                    actualTypeArguments[i] = m32624q4;
                }
            }
            return z ? new C7731b(m32624q3, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
        }
        boolean z2 = type3 instanceof WildcardType;
        WildcardType wildcardType = type3;
        if (z2) {
            WildcardType wildcardType2 = (WildcardType) type3;
            Type[] lowerBounds = wildcardType2.getLowerBounds();
            Type[] upperBounds = wildcardType2.getUpperBounds();
            if (lowerBounds.length == 1) {
                Type m32624q5 = m32624q(type, cls, lowerBounds[0]);
                wildcardType = wildcardType2;
                if (m32624q5 != lowerBounds[0]) {
                    return new C7732c(new Type[]{Object.class}, new Type[]{m32624q5});
                }
            } else {
                wildcardType = wildcardType2;
                if (upperBounds.length == 1) {
                    Type m32624q6 = m32624q(type, cls, upperBounds[0]);
                    wildcardType = wildcardType2;
                    if (m32624q6 != upperBounds[0]) {
                        return new C7732c(new Type[]{m32624q6}, f27768a);
                    }
                }
            }
        }
        return wildcardType;
    }

    /* renamed from: r */
    private static Type m32625r(Type type, Class<?> cls, TypeVariable<?> typeVariable) {
        Class<?> m32610c = m32610c(typeVariable);
        if (m32610c == null) {
            return typeVariable;
        }
        Type m32612e = m32612e(type, cls, m32610c);
        if (!(m32612e instanceof ParameterizedType)) {
            return typeVariable;
        }
        return ((ParameterizedType) m32612e).getActualTypeArguments()[m32618k(m32610c.getTypeParameters(), typeVariable)];
    }

    /* renamed from: s */
    public static void m32626s(Throwable th) {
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
    static String m32627t(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }
}
