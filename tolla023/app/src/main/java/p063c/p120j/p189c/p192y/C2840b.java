package p063c.p120j.p189c.p192y;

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

/* renamed from: c.j.c.y.b */
/* loaded from: classes.dex */
public final class C2840b {

    /* renamed from: a */
    static final Type[] f12265a = new Type[0];

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.c.y.b$a */
    /* loaded from: classes.dex */
    public static final class C2841a implements GenericArrayType, Serializable {

        /* renamed from: a */
        private final Type f12266a;

        public C2841a(Type type) {
            this.f12266a = C2840b.m16986b(type);
        }

        public boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && C2840b.m16982f(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f12266a;
        }

        public int hashCode() {
            return this.f12266a.hashCode();
        }

        public String toString() {
            return C2840b.m16967u(this.f12266a) + "[]";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.c.y.b$b */
    /* loaded from: classes.dex */
    public static final class C2842b implements ParameterizedType, Serializable {

        /* renamed from: a */
        private final Type f12267a;

        /* renamed from: b */
        private final Type f12268b;

        /* renamed from: c */
        private final Type[] f12269c;

        public C2842b(Type type, Type type2, Type... typeArr) {
            if (type2 instanceof Class) {
                Class cls = (Class) type2;
                boolean z = true;
                boolean z2 = Modifier.isStatic(cls.getModifiers()) || cls.getEnclosingClass() == null;
                if (type == null && !z2) {
                    z = false;
                }
                C2839a.m16989a(z);
            }
            this.f12267a = type == null ? null : C2840b.m16986b(type);
            this.f12268b = C2840b.m16986b(type2);
            Type[] typeArr2 = (Type[]) typeArr.clone();
            this.f12269c = typeArr2;
            int length = typeArr2.length;
            for (int i = 0; i < length; i++) {
                C2839a.m16988b(this.f12269c[i]);
                C2840b.m16985c(this.f12269c[i]);
                Type[] typeArr3 = this.f12269c;
                typeArr3[i] = C2840b.m16986b(typeArr3[i]);
            }
        }

        public boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && C2840b.m16982f(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.f12269c.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.f12267a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f12268b;
        }

        public int hashCode() {
            return (Arrays.hashCode(this.f12269c) ^ this.f12268b.hashCode()) ^ C2840b.m16975m(this.f12267a);
        }

        public String toString() {
            int length = this.f12269c.length;
            if (length == 0) {
                return C2840b.m16967u(this.f12268b);
            }
            StringBuilder sb = new StringBuilder((length + 1) * 30);
            sb.append(C2840b.m16967u(this.f12268b));
            sb.append("<");
            sb.append(C2840b.m16967u(this.f12269c[0]));
            for (int i = 1; i < length; i++) {
                sb.append(", ");
                sb.append(C2840b.m16967u(this.f12269c[i]));
            }
            sb.append(">");
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.c.y.b$c */
    /* loaded from: classes.dex */
    public static final class C2843c implements WildcardType, Serializable {

        /* renamed from: a */
        private final Type f12270a;

        /* renamed from: b */
        private final Type f12271b;

        public C2843c(Type[] typeArr, Type[] typeArr2) {
            boolean z = true;
            C2839a.m16989a(typeArr2.length <= 1);
            C2839a.m16989a(typeArr.length == 1);
            if (typeArr2.length != 1) {
                C2839a.m16988b(typeArr[0]);
                C2840b.m16985c(typeArr[0]);
                this.f12271b = null;
                this.f12270a = C2840b.m16986b(typeArr[0]);
                return;
            }
            C2839a.m16988b(typeArr2[0]);
            C2840b.m16985c(typeArr2[0]);
            C2839a.m16989a(typeArr[0] != Object.class ? false : z);
            this.f12271b = C2840b.m16986b(typeArr2[0]);
            this.f12270a = Object.class;
        }

        public boolean equals(Object obj) {
            return (obj instanceof WildcardType) && C2840b.m16982f(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.f12271b;
            return type != null ? new Type[]{type} : C2840b.f12265a;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.f12270a};
        }

        public int hashCode() {
            Type type = this.f12271b;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.f12270a.hashCode() + 31);
        }

        public String toString() {
            StringBuilder sb;
            Type type;
            if (this.f12271b != null) {
                sb = new StringBuilder();
                sb.append("? super ");
                type = this.f12271b;
            } else if (this.f12270a == Object.class) {
                return "?";
            } else {
                sb = new StringBuilder();
                sb.append("? extends ");
                type = this.f12270a;
            }
            sb.append(C2840b.m16967u(type));
            return sb.toString();
        }
    }

    /* renamed from: a */
    public static GenericArrayType m16987a(Type type) {
        return new C2841a(type);
    }

    /* renamed from: b */
    public static Type m16986b(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new C2841a(m16986b(cls.getComponentType())) : cls;
        } else if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new C2842b(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        } else if (type instanceof GenericArrayType) {
            return new C2841a(((GenericArrayType) type).getGenericComponentType());
        } else {
            if (!(type instanceof WildcardType)) {
                return type;
            }
            WildcardType wildcardType = (WildcardType) type;
            return new C2843c(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
        }
    }

    /* renamed from: c */
    static void m16985c(Type type) {
        C2839a.m16989a(!(type instanceof Class) || !((Class) type).isPrimitive());
    }

    /* renamed from: d */
    private static Class<?> m16984d(TypeVariable<?> typeVariable) {
        Object genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    /* renamed from: e */
    static boolean m16983e(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: f */
    public static boolean m16982f(Type type, Type type2) {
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
            return m16983e(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        } else if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return m16982f(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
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
    public static Type m16981g(Type type) {
        return type instanceof GenericArrayType ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
    }

    /* renamed from: h */
    public static Type m16980h(Type type, Class<?> cls) {
        Type m16976l = m16976l(type, cls, Collection.class);
        if (m16976l instanceof WildcardType) {
            m16976l = ((WildcardType) m16976l).getUpperBounds()[0];
        }
        return m16976l instanceof ParameterizedType ? ((ParameterizedType) m16976l).getActualTypeArguments()[0] : Object.class;
    }

    /* renamed from: i */
    static Type m16979i(Type type, Class<?> cls, Class<?> cls2) {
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
                    return m16979i(cls.getGenericInterfaces()[i], interfaces[i], cls2);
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
                    return m16979i(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* renamed from: j */
    public static Type[] m16978j(Type type, Class<?> cls) {
        if (type == Properties.class) {
            return new Type[]{String.class, String.class};
        }
        Type m16976l = m16976l(type, cls, Map.class);
        return m16976l instanceof ParameterizedType ? ((ParameterizedType) m16976l).getActualTypeArguments() : new Type[]{Object.class, Object.class};
    }

    /* renamed from: k */
    public static Class<?> m16977k(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            C2839a.m16989a(rawType instanceof Class);
            return (Class) rawType;
        } else if (type instanceof GenericArrayType) {
            return Array.newInstance(m16977k(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        } else {
            if (type instanceof TypeVariable) {
                return Object.class;
            }
            if (type instanceof WildcardType) {
                return m16977k(((WildcardType) type).getUpperBounds()[0]);
            }
            String name = type == null ? "null" : type.getClass().getName();
            throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + name);
        }
    }

    /* renamed from: l */
    static Type m16976l(Type type, Class<?> cls, Class<?> cls2) {
        if (type instanceof WildcardType) {
            type = ((WildcardType) type).getUpperBounds()[0];
        }
        C2839a.m16989a(cls2.isAssignableFrom(cls));
        return m16972p(type, cls, m16979i(type, cls, cls2));
    }

    /* renamed from: m */
    static int m16975m(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    /* renamed from: n */
    private static int m16974n(Object[] objArr, Object obj) {
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            if (obj.equals(objArr[i])) {
                return i;
            }
        }
        throw new NoSuchElementException();
    }

    /* renamed from: o */
    public static ParameterizedType m16973o(Type type, Type type2, Type... typeArr) {
        return new C2842b(type, type2, typeArr);
    }

    /* renamed from: p */
    public static Type m16972p(Type type, Class<?> cls, Type type2) {
        return m16971q(type, cls, type2, new HashSet());
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r10 = r10;
     */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Type m16971q(Type type, Class<?> cls, Type type2, Collection<TypeVariable> collection) {
        Type type3;
        while (type3 instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type3;
            if (collection.contains(typeVariable)) {
                return type3;
            }
            collection.add(typeVariable);
            Type m16970r = m16970r(type, cls, typeVariable);
            type3 = m16970r;
            if (m16970r == typeVariable) {
                return m16970r;
            }
        }
        if (type3 instanceof Class) {
            Class cls2 = (Class) type3;
            if (cls2.isArray()) {
                Class<?> componentType = cls2.getComponentType();
                Type m16971q = m16971q(type, cls, componentType, collection);
                return componentType == m16971q ? cls2 : m16987a(m16971q);
            }
        }
        if (type3 instanceof GenericArrayType) {
            GenericArrayType genericArrayType = (GenericArrayType) type3;
            Type genericComponentType = genericArrayType.getGenericComponentType();
            Type m16971q2 = m16971q(type, cls, genericComponentType, collection);
            return genericComponentType == m16971q2 ? genericArrayType : m16987a(m16971q2);
        }
        if (type3 instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type3;
            Type ownerType = parameterizedType.getOwnerType();
            Type m16971q3 = m16971q(type, cls, ownerType, collection);
            boolean z = m16971q3 != ownerType;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            for (int i = 0; i < length; i++) {
                Type m16971q4 = m16971q(type, cls, actualTypeArguments[i], collection);
                if (m16971q4 != actualTypeArguments[i]) {
                    if (!z) {
                        actualTypeArguments = (Type[]) actualTypeArguments.clone();
                        z = true;
                    }
                    actualTypeArguments[i] = m16971q4;
                }
            }
            return z ? m16973o(m16971q3, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
        }
        boolean z2 = type3 instanceof WildcardType;
        WildcardType wildcardType = type3;
        if (z2) {
            WildcardType wildcardType2 = (WildcardType) type3;
            Type[] lowerBounds = wildcardType2.getLowerBounds();
            Type[] upperBounds = wildcardType2.getUpperBounds();
            if (lowerBounds.length == 1) {
                Type m16971q5 = m16971q(type, cls, lowerBounds[0], collection);
                wildcardType = wildcardType2;
                if (m16971q5 != lowerBounds[0]) {
                    return m16968t(m16971q5);
                }
            } else {
                wildcardType = wildcardType2;
                if (upperBounds.length == 1) {
                    Type m16971q6 = m16971q(type, cls, upperBounds[0], collection);
                    wildcardType = wildcardType2;
                    if (m16971q6 != upperBounds[0]) {
                        return m16969s(m16971q6);
                    }
                }
            }
        }
        return wildcardType;
    }

    /* renamed from: r */
    static Type m16970r(Type type, Class<?> cls, TypeVariable<?> typeVariable) {
        Class<?> m16984d = m16984d(typeVariable);
        if (m16984d == null) {
            return typeVariable;
        }
        Type m16979i = m16979i(type, cls, m16984d);
        if (!(m16979i instanceof ParameterizedType)) {
            return typeVariable;
        }
        return ((ParameterizedType) m16979i).getActualTypeArguments()[m16974n(m16984d.getTypeParameters(), typeVariable)];
    }

    /* renamed from: s */
    public static WildcardType m16969s(Type type) {
        return new C2843c(type instanceof WildcardType ? ((WildcardType) type).getUpperBounds() : new Type[]{type}, f12265a);
    }

    /* renamed from: t */
    public static WildcardType m16968t(Type type) {
        return new C2843c(new Type[]{Object.class}, type instanceof WildcardType ? ((WildcardType) type).getLowerBounds() : new Type[]{type});
    }

    /* renamed from: u */
    public static String m16967u(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }
}
