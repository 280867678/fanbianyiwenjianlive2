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
public final class C2798b {

    /* renamed from: a */
    static final Type[] f12231a = new Type[0];

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.c.y.b$a */
    /* loaded from: classes.dex */
    public static final class C2799a implements GenericArrayType, Serializable {

        /* renamed from: a */
        private final Type f12232a;

        public C2799a(Type type) {
            this.f12232a = C2798b.m13607b(type);
        }

        public boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && C2798b.m13611f(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f12232a;
        }

        public int hashCode() {
            return this.f12232a.hashCode();
        }

        public String toString() {
            return C2798b.m13626u(this.f12232a) + "[]";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.c.y.b$b */
    /* loaded from: classes.dex */
    public static final class C2800b implements ParameterizedType, Serializable {

        /* renamed from: a */
        private final Type f12233a;

        /* renamed from: b */
        private final Type f12234b;

        /* renamed from: c */
        private final Type[] f12235c;

        public C2800b(Type type, Type type2, Type... typeArr) {
            if (type2 instanceof Class) {
                Class cls = (Class) type2;
                boolean z = true;
                boolean z2 = Modifier.isStatic(cls.getModifiers()) || cls.getEnclosingClass() == null;
                if (type == null && !z2) {
                    z = false;
                }
                C2797a.m13604a(z);
            }
            this.f12233a = type == null ? null : C2798b.m13607b(type);
            this.f12234b = C2798b.m13607b(type2);
            Type[] typeArr2 = (Type[]) typeArr.clone();
            this.f12235c = typeArr2;
            int length = typeArr2.length;
            for (int i = 0; i < length; i++) {
                C2797a.m13605b(this.f12235c[i]);
                C2798b.m13608c(this.f12235c[i]);
                Type[] typeArr3 = this.f12235c;
                typeArr3[i] = C2798b.m13607b(typeArr3[i]);
            }
        }

        public boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && C2798b.m13611f(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.f12235c.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.f12233a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f12234b;
        }

        public int hashCode() {
            return (Arrays.hashCode(this.f12235c) ^ this.f12234b.hashCode()) ^ C2798b.m13618m(this.f12233a);
        }

        public String toString() {
            int length = this.f12235c.length;
            if (length == 0) {
                return C2798b.m13626u(this.f12234b);
            }
            StringBuilder sb = new StringBuilder((length + 1) * 30);
            sb.append(C2798b.m13626u(this.f12234b));
            sb.append("<");
            sb.append(C2798b.m13626u(this.f12235c[0]));
            for (int i = 1; i < length; i++) {
                sb.append(", ");
                sb.append(C2798b.m13626u(this.f12235c[i]));
            }
            sb.append(">");
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.c.y.b$c */
    /* loaded from: classes.dex */
    public static final class C2801c implements WildcardType, Serializable {

        /* renamed from: a */
        private final Type f12236a;

        /* renamed from: b */
        private final Type f12237b;

        public C2801c(Type[] typeArr, Type[] typeArr2) {
            boolean z = true;
            C2797a.m13604a(typeArr2.length <= 1);
            C2797a.m13604a(typeArr.length == 1);
            if (typeArr2.length != 1) {
                C2797a.m13605b(typeArr[0]);
                C2798b.m13608c(typeArr[0]);
                this.f12237b = null;
                this.f12236a = C2798b.m13607b(typeArr[0]);
                return;
            }
            C2797a.m13605b(typeArr2[0]);
            C2798b.m13608c(typeArr2[0]);
            C2797a.m13604a(typeArr[0] != Object.class ? false : z);
            this.f12237b = C2798b.m13607b(typeArr2[0]);
            this.f12236a = Object.class;
        }

        public boolean equals(Object obj) {
            return (obj instanceof WildcardType) && C2798b.m13611f(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.f12237b;
            return type != null ? new Type[]{type} : C2798b.f12231a;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.f12236a};
        }

        public int hashCode() {
            Type type = this.f12237b;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.f12236a.hashCode() + 31);
        }

        public String toString() {
            StringBuilder sb;
            Type type;
            if (this.f12237b != null) {
                sb = new StringBuilder();
                sb.append("? super ");
                type = this.f12237b;
            } else if (this.f12236a == Object.class) {
                return "?";
            } else {
                sb = new StringBuilder();
                sb.append("? extends ");
                type = this.f12236a;
            }
            sb.append(C2798b.m13626u(type));
            return sb.toString();
        }
    }

    /* renamed from: a */
    public static GenericArrayType m13606a(Type type) {
        return new C2799a(type);
    }

    /* renamed from: b */
    public static Type m13607b(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new C2799a(m13607b(cls.getComponentType())) : cls;
        } else if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new C2800b(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        } else if (type instanceof GenericArrayType) {
            return new C2799a(((GenericArrayType) type).getGenericComponentType());
        } else {
            if (!(type instanceof WildcardType)) {
                return type;
            }
            WildcardType wildcardType = (WildcardType) type;
            return new C2801c(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
        }
    }

    /* renamed from: c */
    static void m13608c(Type type) {
        C2797a.m13604a(!(type instanceof Class) || !((Class) type).isPrimitive());
    }

    /* renamed from: d */
    private static Class<?> m13609d(TypeVariable<?> typeVariable) {
        Object genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    /* renamed from: e */
    static boolean m13610e(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: f */
    public static boolean m13611f(Type type, Type type2) {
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
            return m13610e(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        } else if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return m13611f(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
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
    public static Type m13612g(Type type) {
        return type instanceof GenericArrayType ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
    }

    /* renamed from: h */
    public static Type m13613h(Type type, Class<?> cls) {
        Type m13617l = m13617l(type, cls, Collection.class);
        if (m13617l instanceof WildcardType) {
            m13617l = ((WildcardType) m13617l).getUpperBounds()[0];
        }
        return m13617l instanceof ParameterizedType ? ((ParameterizedType) m13617l).getActualTypeArguments()[0] : Object.class;
    }

    /* renamed from: i */
    static Type m13614i(Type type, Class<?> cls, Class<?> cls2) {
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
                    return m13614i(cls.getGenericInterfaces()[i], interfaces[i], cls2);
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
                    return m13614i(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* renamed from: j */
    public static Type[] m13615j(Type type, Class<?> cls) {
        if (type == Properties.class) {
            return new Type[]{String.class, String.class};
        }
        Type m13617l = m13617l(type, cls, Map.class);
        return m13617l instanceof ParameterizedType ? ((ParameterizedType) m13617l).getActualTypeArguments() : new Type[]{Object.class, Object.class};
    }

    /* renamed from: k */
    public static Class<?> m13616k(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            C2797a.m13604a(rawType instanceof Class);
            return (Class) rawType;
        } else if (type instanceof GenericArrayType) {
            return Array.newInstance(m13616k(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        } else {
            if (type instanceof TypeVariable) {
                return Object.class;
            }
            if (type instanceof WildcardType) {
                return m13616k(((WildcardType) type).getUpperBounds()[0]);
            }
            String name = type == null ? "null" : type.getClass().getName();
            throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + name);
        }
    }

    /* renamed from: l */
    static Type m13617l(Type type, Class<?> cls, Class<?> cls2) {
        if (type instanceof WildcardType) {
            type = ((WildcardType) type).getUpperBounds()[0];
        }
        C2797a.m13604a(cls2.isAssignableFrom(cls));
        return m13621p(type, cls, m13614i(type, cls, cls2));
    }

    /* renamed from: m */
    static int m13618m(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    /* renamed from: n */
    private static int m13619n(Object[] objArr, Object obj) {
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            if (obj.equals(objArr[i])) {
                return i;
            }
        }
        throw new NoSuchElementException();
    }

    /* renamed from: o */
    public static ParameterizedType m13620o(Type type, Type type2, Type... typeArr) {
        return new C2800b(type, type2, typeArr);
    }

    /* renamed from: p */
    public static Type m13621p(Type type, Class<?> cls, Type type2) {
        return m13622q(type, cls, type2, new HashSet());
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r10 = r10;
     */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Type m13622q(Type type, Class<?> cls, Type type2, Collection<TypeVariable> collection) {
        Type type3;
        while (type3 instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type3;
            if (collection.contains(typeVariable)) {
                return type3;
            }
            collection.add(typeVariable);
            Type m13623r = m13623r(type, cls, typeVariable);
            type3 = m13623r;
            if (m13623r == typeVariable) {
                return m13623r;
            }
        }
        if (type3 instanceof Class) {
            Class cls2 = (Class) type3;
            if (cls2.isArray()) {
                Class<?> componentType = cls2.getComponentType();
                Type m13622q = m13622q(type, cls, componentType, collection);
                return componentType == m13622q ? cls2 : m13606a(m13622q);
            }
        }
        if (type3 instanceof GenericArrayType) {
            GenericArrayType genericArrayType = (GenericArrayType) type3;
            Type genericComponentType = genericArrayType.getGenericComponentType();
            Type m13622q2 = m13622q(type, cls, genericComponentType, collection);
            return genericComponentType == m13622q2 ? genericArrayType : m13606a(m13622q2);
        }
        if (type3 instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type3;
            Type ownerType = parameterizedType.getOwnerType();
            Type m13622q3 = m13622q(type, cls, ownerType, collection);
            boolean z = m13622q3 != ownerType;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            for (int i = 0; i < length; i++) {
                Type m13622q4 = m13622q(type, cls, actualTypeArguments[i], collection);
                if (m13622q4 != actualTypeArguments[i]) {
                    if (!z) {
                        actualTypeArguments = (Type[]) actualTypeArguments.clone();
                        z = true;
                    }
                    actualTypeArguments[i] = m13622q4;
                }
            }
            return z ? m13620o(m13622q3, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
        }
        boolean z2 = type3 instanceof WildcardType;
        WildcardType wildcardType = type3;
        if (z2) {
            WildcardType wildcardType2 = (WildcardType) type3;
            Type[] lowerBounds = wildcardType2.getLowerBounds();
            Type[] upperBounds = wildcardType2.getUpperBounds();
            if (lowerBounds.length == 1) {
                Type m13622q5 = m13622q(type, cls, lowerBounds[0], collection);
                wildcardType = wildcardType2;
                if (m13622q5 != lowerBounds[0]) {
                    return m13625t(m13622q5);
                }
            } else {
                wildcardType = wildcardType2;
                if (upperBounds.length == 1) {
                    Type m13622q6 = m13622q(type, cls, upperBounds[0], collection);
                    wildcardType = wildcardType2;
                    if (m13622q6 != upperBounds[0]) {
                        return m13624s(m13622q6);
                    }
                }
            }
        }
        return wildcardType;
    }

    /* renamed from: r */
    static Type m13623r(Type type, Class<?> cls, TypeVariable<?> typeVariable) {
        Class<?> m13609d = m13609d(typeVariable);
        if (m13609d == null) {
            return typeVariable;
        }
        Type m13614i = m13614i(type, cls, m13609d);
        if (!(m13614i instanceof ParameterizedType)) {
            return typeVariable;
        }
        return ((ParameterizedType) m13614i).getActualTypeArguments()[m13619n(m13609d.getTypeParameters(), typeVariable)];
    }

    /* renamed from: s */
    public static WildcardType m13624s(Type type) {
        return new C2801c(type instanceof WildcardType ? ((WildcardType) type).getUpperBounds() : new Type[]{type}, f12231a);
    }

    /* renamed from: t */
    public static WildcardType m13625t(Type type) {
        return new C2801c(new Type[]{Object.class}, type instanceof WildcardType ? ((WildcardType) type).getLowerBounds() : new Type[]{type});
    }

    /* renamed from: u */
    public static String m13626u(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }
}
