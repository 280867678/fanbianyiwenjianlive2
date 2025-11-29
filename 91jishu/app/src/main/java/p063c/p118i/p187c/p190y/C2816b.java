package p063c.p118i.p187c.p190y;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Properties;

/* renamed from: c.i.c.y.b */
/* loaded from: classes.dex */
public final class C2816b {

    /* renamed from: a */
    static final Type[] f12237a = new Type[0];

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.c.y.b$a */
    /* loaded from: classes.dex */
    public static final class C2817a implements GenericArrayType, Serializable {

        /* renamed from: a */
        private final Type f12238a;

        public C2817a(Type type) {
            this.f12238a = C2816b.m15979b(type);
        }

        public boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && C2816b.m15975f(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f12238a;
        }

        public int hashCode() {
            return this.f12238a.hashCode();
        }

        public String toString() {
            return C2816b.m15960u(this.f12238a) + "[]";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.c.y.b$b */
    /* loaded from: classes.dex */
    public static final class C2818b implements ParameterizedType, Serializable {

        /* renamed from: a */
        private final Type f12239a;

        /* renamed from: b */
        private final Type f12240b;

        /* renamed from: c */
        private final Type[] f12241c;

        public C2818b(Type type, Type type2, Type... typeArr) {
            if (type2 instanceof Class) {
                Class cls = (Class) type2;
                boolean z = true;
                boolean z2 = Modifier.isStatic(cls.getModifiers()) || cls.getEnclosingClass() == null;
                if (type == null && !z2) {
                    z = false;
                }
                C2815a.m15982a(z);
            }
            this.f12239a = type == null ? null : C2816b.m15979b(type);
            this.f12240b = C2816b.m15979b(type2);
            Type[] typeArr2 = (Type[]) typeArr.clone();
            this.f12241c = typeArr2;
            int length = typeArr2.length;
            for (int i = 0; i < length; i++) {
                C2815a.m15981b(this.f12241c[i]);
                C2816b.m15978c(this.f12241c[i]);
                Type[] typeArr3 = this.f12241c;
                typeArr3[i] = C2816b.m15979b(typeArr3[i]);
            }
        }

        public boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && C2816b.m15975f(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.f12241c.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.f12239a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f12240b;
        }

        public int hashCode() {
            return (Arrays.hashCode(this.f12241c) ^ this.f12240b.hashCode()) ^ C2816b.m15968m(this.f12239a);
        }

        public String toString() {
            int length = this.f12241c.length;
            if (length == 0) {
                return C2816b.m15960u(this.f12240b);
            }
            StringBuilder sb = new StringBuilder((length + 1) * 30);
            sb.append(C2816b.m15960u(this.f12240b));
            sb.append("<");
            sb.append(C2816b.m15960u(this.f12241c[0]));
            for (int i = 1; i < length; i++) {
                sb.append(", ");
                sb.append(C2816b.m15960u(this.f12241c[i]));
            }
            sb.append(">");
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.c.y.b$c */
    /* loaded from: classes.dex */
    public static final class C2819c implements WildcardType, Serializable {

        /* renamed from: a */
        private final Type f12242a;

        /* renamed from: b */
        private final Type f12243b;

        public C2819c(Type[] typeArr, Type[] typeArr2) {
            boolean z = true;
            C2815a.m15982a(typeArr2.length <= 1);
            C2815a.m15982a(typeArr.length == 1);
            if (typeArr2.length != 1) {
                C2815a.m15981b(typeArr[0]);
                C2816b.m15978c(typeArr[0]);
                this.f12243b = null;
                this.f12242a = C2816b.m15979b(typeArr[0]);
                return;
            }
            C2815a.m15981b(typeArr2[0]);
            C2816b.m15978c(typeArr2[0]);
            C2815a.m15982a(typeArr[0] != Object.class ? false : z);
            this.f12243b = C2816b.m15979b(typeArr2[0]);
            this.f12242a = Object.class;
        }

        public boolean equals(Object obj) {
            return (obj instanceof WildcardType) && C2816b.m15975f(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.f12243b;
            return type != null ? new Type[]{type} : C2816b.f12237a;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.f12242a};
        }

        public int hashCode() {
            Type type = this.f12243b;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.f12242a.hashCode() + 31);
        }

        public String toString() {
            StringBuilder sb;
            Type type;
            if (this.f12243b != null) {
                sb = new StringBuilder();
                sb.append("? super ");
                type = this.f12243b;
            } else if (this.f12242a == Object.class) {
                return "?";
            } else {
                sb = new StringBuilder();
                sb.append("? extends ");
                type = this.f12242a;
            }
            sb.append(C2816b.m15960u(type));
            return sb.toString();
        }
    }

    /* renamed from: a */
    public static GenericArrayType m15980a(Type type) {
        return new C2817a(type);
    }

    /* renamed from: b */
    public static Type m15979b(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new C2817a(m15979b(cls.getComponentType())) : cls;
        } else if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new C2818b(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        } else if (type instanceof GenericArrayType) {
            return new C2817a(((GenericArrayType) type).getGenericComponentType());
        } else {
            if (!(type instanceof WildcardType)) {
                return type;
            }
            WildcardType wildcardType = (WildcardType) type;
            return new C2819c(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
        }
    }

    /* renamed from: c */
    static void m15978c(Type type) {
        C2815a.m15982a(!(type instanceof Class) || !((Class) type).isPrimitive());
    }

    /* renamed from: d */
    private static Class<?> m15977d(TypeVariable<?> typeVariable) {
        Object genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    /* renamed from: e */
    static boolean m15976e(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: f */
    public static boolean m15975f(Type type, Type type2) {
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
            return m15976e(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        } else if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return m15975f(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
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

    /* renamed from: g */
    public static Type m15974g(Type type) {
        return type instanceof GenericArrayType ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
    }

    /* renamed from: h */
    public static Type m15973h(Type type, Class<?> cls) {
        Type m15969l = m15969l(type, cls, Collection.class);
        if (m15969l instanceof WildcardType) {
            m15969l = ((WildcardType) m15969l).getUpperBounds()[0];
        }
        return m15969l instanceof ParameterizedType ? ((ParameterizedType) m15969l).getActualTypeArguments()[0] : Object.class;
    }

    /* renamed from: i */
    static Type m15972i(Type type, Class<?> cls, Class<?> cls2) {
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
                    return m15972i(cls.getGenericInterfaces()[i], interfaces[i], cls2);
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
                    return m15972i(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* renamed from: j */
    public static Type[] m15971j(Type type, Class<?> cls) {
        if (type == Properties.class) {
            return new Type[]{String.class, String.class};
        }
        Type m15969l = m15969l(type, cls, Map.class);
        return m15969l instanceof ParameterizedType ? ((ParameterizedType) m15969l).getActualTypeArguments() : new Type[]{Object.class, Object.class};
    }

    /* renamed from: k */
    public static Class<?> m15970k(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            C2815a.m15982a(rawType instanceof Class);
            return (Class) rawType;
        } else if (type instanceof GenericArrayType) {
            return Array.newInstance(m15970k(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        } else {
            if (type instanceof TypeVariable) {
                return Object.class;
            }
            if (type instanceof WildcardType) {
                return m15970k(((WildcardType) type).getUpperBounds()[0]);
            }
            String name = type == null ? "null" : type.getClass().getName();
            throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + name);
        }
    }

    /* renamed from: l */
    static Type m15969l(Type type, Class<?> cls, Class<?> cls2) {
        if (type instanceof WildcardType) {
            type = ((WildcardType) type).getUpperBounds()[0];
        }
        C2815a.m15982a(cls2.isAssignableFrom(cls));
        return m15965p(type, cls, m15972i(type, cls, cls2));
    }

    /* renamed from: m */
    static int m15968m(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    /* renamed from: n */
    private static int m15967n(Object[] objArr, Object obj) {
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            if (obj.equals(objArr[i])) {
                return i;
            }
        }
        throw new NoSuchElementException();
    }

    /* renamed from: o */
    public static ParameterizedType m15966o(Type type, Type type2, Type... typeArr) {
        return new C2818b(type, type2, typeArr);
    }

    /* renamed from: p */
    public static Type m15965p(Type type, Class<?> cls, Type type2) {
        return m15964q(type, cls, type2, new HashSet());
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r10 = r10;
     */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Type m15964q(Type type, Class<?> cls, Type type2, Collection<TypeVariable> collection) {
        Type type3;
        while (type3 instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type3;
            if (collection.contains(typeVariable)) {
                return type3;
            }
            collection.add(typeVariable);
            Type m15963r = m15963r(type, cls, typeVariable);
            type3 = m15963r;
            if (m15963r == typeVariable) {
                return m15963r;
            }
        }
        if (type3 instanceof Class) {
            Class cls2 = (Class) type3;
            if (cls2.isArray()) {
                Class<?> componentType = cls2.getComponentType();
                Type m15964q = m15964q(type, cls, componentType, collection);
                return componentType == m15964q ? cls2 : m15980a(m15964q);
            }
        }
        if (type3 instanceof GenericArrayType) {
            GenericArrayType genericArrayType = (GenericArrayType) type3;
            Type genericComponentType = genericArrayType.getGenericComponentType();
            Type m15964q2 = m15964q(type, cls, genericComponentType, collection);
            return genericComponentType == m15964q2 ? genericArrayType : m15980a(m15964q2);
        }
        if (type3 instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type3;
            Type ownerType = parameterizedType.getOwnerType();
            Type m15964q3 = m15964q(type, cls, ownerType, collection);
            boolean z = m15964q3 != ownerType;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            for (int i = 0; i < length; i++) {
                Type m15964q4 = m15964q(type, cls, actualTypeArguments[i], collection);
                if (m15964q4 != actualTypeArguments[i]) {
                    if (!z) {
                        actualTypeArguments = (Type[]) actualTypeArguments.clone();
                        z = true;
                    }
                    actualTypeArguments[i] = m15964q4;
                }
            }
            return z ? m15966o(m15964q3, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
        }
        boolean z2 = type3 instanceof WildcardType;
        WildcardType wildcardType = type3;
        if (z2) {
            WildcardType wildcardType2 = (WildcardType) type3;
            Type[] lowerBounds = wildcardType2.getLowerBounds();
            Type[] upperBounds = wildcardType2.getUpperBounds();
            if (lowerBounds.length == 1) {
                Type m15964q5 = m15964q(type, cls, lowerBounds[0], collection);
                wildcardType = wildcardType2;
                if (m15964q5 != lowerBounds[0]) {
                    return m15961t(m15964q5);
                }
            } else {
                wildcardType = wildcardType2;
                if (upperBounds.length == 1) {
                    Type m15964q6 = m15964q(type, cls, upperBounds[0], collection);
                    wildcardType = wildcardType2;
                    if (m15964q6 != upperBounds[0]) {
                        return m15962s(m15964q6);
                    }
                }
            }
        }
        return wildcardType;
    }

    /* renamed from: r */
    static Type m15963r(Type type, Class<?> cls, TypeVariable<?> typeVariable) {
        Class<?> m15977d = m15977d(typeVariable);
        if (m15977d == null) {
            return typeVariable;
        }
        Type m15972i = m15972i(type, cls, m15977d);
        if (!(m15972i instanceof ParameterizedType)) {
            return typeVariable;
        }
        return ((ParameterizedType) m15972i).getActualTypeArguments()[m15967n(m15977d.getTypeParameters(), typeVariable)];
    }

    /* renamed from: s */
    public static WildcardType m15962s(Type type) {
        return new C2819c(type instanceof WildcardType ? ((WildcardType) type).getUpperBounds() : new Type[]{type}, f12237a);
    }

    /* renamed from: t */
    public static WildcardType m15961t(Type type) {
        return new C2819c(new Type[]{Object.class}, type instanceof WildcardType ? ((WildcardType) type).getLowerBounds() : new Type[]{type});
    }

    /* renamed from: u */
    public static String m15960u(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }
}
