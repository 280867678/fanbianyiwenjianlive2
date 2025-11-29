package tencent.p081bu;

import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Objects;
import javax.annotation.Nullable;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.ResponseBody;
import tencent.p583s1.outline;
import tencent.p704vt.C5969f;

/* renamed from: tencent.bu.f0 */
/* loaded from: classes.dex */
public final class Utils {

    /* renamed from: a */
    public static final Type[] f6265a = new Type[0];

    /* compiled from: Utils.java */
    /* renamed from: tencent.bu.f0$a */
    /* loaded from: classes.dex */
    public static final class C1175a implements GenericArrayType {

        /* renamed from: a */
        public final Type f6266a;

        public C1175a(Type type) {
            this.f6266a = type;
        }

        public boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && Utils.m9599c(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f6266a;
        }

        public int hashCode() {
            return this.f6266a.hashCode();
        }

        public String toString() {
            return Utils.m9586p(this.f6266a) + "[]";
        }
    }

    /* compiled from: Utils.java */
    /* renamed from: tencent.bu.f0$b */
    /* loaded from: classes.dex */
    public static final class C1176b implements ParameterizedType {
        @Nullable

        /* renamed from: a */
        public final Type f6267a;

        /* renamed from: b */
        public final Type f6268b;

        /* renamed from: c */
        public final Type[] f6269c;

        public C1176b(@Nullable Type type, Type type2, Type... typeArr) {
            if (type2 instanceof Class) {
                if ((type == null) != (((Class) type2).getEnclosingClass() != null ? false : true)) {
                    throw new IllegalArgumentException();
                }
            }
            for (Type type3 : typeArr) {
                Objects.requireNonNull(type3, "typeArgument == null");
                Utils.m9600b(type3);
            }
            this.f6267a = type;
            this.f6268b = type2;
            this.f6269c = (Type[]) typeArr.clone();
        }

        public boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && Utils.m9599c(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.f6269c.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        @Nullable
        public Type getOwnerType() {
            return this.f6267a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f6268b;
        }

        public int hashCode() {
            int hashCode = Arrays.hashCode(this.f6269c) ^ this.f6268b.hashCode();
            Type type = this.f6267a;
            return hashCode ^ (type != null ? type.hashCode() : 0);
        }

        public String toString() {
            Type[] typeArr = this.f6269c;
            if (typeArr.length == 0) {
                return Utils.m9586p(this.f6268b);
            }
            StringBuilder sb = new StringBuilder((typeArr.length + 1) * 30);
            sb.append(Utils.m9586p(this.f6268b));
            sb.append("<");
            sb.append(Utils.m9586p(this.f6269c[0]));
            for (int i = 1; i < this.f6269c.length; i++) {
                sb.append(", ");
                sb.append(Utils.m9586p(this.f6269c[i]));
            }
            sb.append(">");
            return sb.toString();
        }
    }

    /* compiled from: Utils.java */
    /* renamed from: tencent.bu.f0$c */
    /* loaded from: classes.dex */
    public static final class C1177c implements WildcardType {

        /* renamed from: a */
        public final Type f6270a;
        @Nullable

        /* renamed from: b */
        public final Type f6271b;

        public C1177c(Type[] typeArr, Type[] typeArr2) {
            if (typeArr2.length > 1) {
                throw new IllegalArgumentException();
            } else if (typeArr.length != 1) {
                throw new IllegalArgumentException();
            } else if (typeArr2.length == 1) {
                Objects.requireNonNull(typeArr2[0]);
                Utils.m9600b(typeArr2[0]);
                if (typeArr[0] == Object.class) {
                    this.f6271b = typeArr2[0];
                    this.f6270a = Object.class;
                    return;
                }
                throw new IllegalArgumentException();
            } else {
                Objects.requireNonNull(typeArr[0]);
                Utils.m9600b(typeArr[0]);
                this.f6271b = null;
                this.f6270a = typeArr[0];
            }
        }

        public boolean equals(Object obj) {
            return (obj instanceof WildcardType) && Utils.m9599c(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.f6271b;
            return type != null ? new Type[]{type} : Utils.f6265a;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.f6270a};
        }

        public int hashCode() {
            Type type = this.f6271b;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.f6270a.hashCode() + 31);
        }

        public String toString() {
            if (this.f6271b != null) {
                StringBuilder T = outline.m3646T("? super ");
                T.append(Utils.m9586p(this.f6271b));
                return T.toString();
            } else if (this.f6270a == Object.class) {
                return "?";
            } else {
                StringBuilder T2 = outline.m3646T("? extends ");
                T2.append(Utils.m9586p(this.f6270a));
                return T2.toString();
            }
        }
    }

    /* renamed from: a */
    public static AbstractC2797k0 m9601a(AbstractC2797k0 k0Var) {
        C5969f fVar = new C5969f();
        k0Var.mo5350T().mo2079P(fVar);
        return new ResponseBody(k0Var.mo5351Q(), k0Var.mo5349s(), fVar);
    }

    /* renamed from: b */
    public static void m9600b(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: c */
    public static boolean m9599c(Type type, Type type2) {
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
            if (!(type2 instanceof GenericArrayType)) {
                return false;
            }
            return m9599c(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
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

    /* renamed from: d */
    public static Type m9598d(Type type, Class<?> cls, Class<?> cls2) {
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
                    return m9598d(cls.getGenericInterfaces()[i], interfaces[i], cls2);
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
                    return m9598d(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* renamed from: e */
    public static Type m9597e(int i, ParameterizedType parameterizedType) {
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (i < 0 || i >= actualTypeArguments.length) {
            StringBuilder U = outline.m3645U("Index ", i, " not in range [0,");
            U.append(actualTypeArguments.length);
            U.append(") for ");
            U.append(parameterizedType);
            throw new IllegalArgumentException(U.toString());
        }
        Type type = actualTypeArguments[i];
        return type instanceof WildcardType ? ((WildcardType) type).getUpperBounds()[0] : type;
    }

    /* renamed from: f */
    public static Class<?> m9596f(Type type) {
        Objects.requireNonNull(type, "type == null");
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            if (rawType instanceof Class) {
                return (Class) rawType;
            }
            throw new IllegalArgumentException();
        } else if (type instanceof GenericArrayType) {
            return Array.newInstance(m9596f(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        } else {
            if (type instanceof TypeVariable) {
                return Object.class;
            }
            if (type instanceof WildcardType) {
                return m9596f(((WildcardType) type).getUpperBounds()[0]);
            }
            throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + type.getClass().getName());
        }
    }

    /* renamed from: g */
    public static Type m9595g(Type type, Class<?> cls, Class<?> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return m9588n(type, cls, m9598d(type, cls, cls2));
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: h */
    public static boolean m9594h(@Nullable Type type) {
        if (type instanceof Class) {
            return false;
        }
        if (type instanceof ParameterizedType) {
            for (Type type2 : ((ParameterizedType) type).getActualTypeArguments()) {
                if (m9594h(type2)) {
                    return true;
                }
            }
            return false;
        } else if (type instanceof GenericArrayType) {
            return m9594h(((GenericArrayType) type).getGenericComponentType());
        } else {
            if ((type instanceof TypeVariable) || (type instanceof WildcardType)) {
                return true;
            }
            throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
        }
    }

    /* renamed from: i */
    public static boolean m9593i(Annotation[] annotationArr, Class<? extends Annotation> cls) {
        for (Annotation annotation : annotationArr) {
            if (cls.isInstance(annotation)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: j */
    public static RuntimeException m9592j(Method method, String str, Object... objArr) {
        return m9591k(method, null, str, objArr);
    }

    /* renamed from: k */
    public static RuntimeException m9591k(Method method, @Nullable Throwable th, String str, Object... objArr) {
        StringBuilder V = outline.m3644V(String.format(str, objArr), "\n    for method ");
        V.append(method.getDeclaringClass().getSimpleName());
        V.append(".");
        V.append(method.getName());
        return new IllegalArgumentException(V.toString(), th);
    }

    /* renamed from: l */
    public static RuntimeException m9590l(Method method, int i, String str, Object... objArr) {
        StringBuilder V = outline.m3644V(str, " (parameter #");
        V.append(i + 1);
        V.append(")");
        return m9592j(method, V.toString(), objArr);
    }

    /* renamed from: m */
    public static RuntimeException m9589m(Method method, Throwable th, int i, String str, Object... objArr) {
        StringBuilder V = outline.m3644V(str, " (parameter #");
        V.append(i + 1);
        V.append(")");
        return m9591k(method, th, V.toString(), objArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r10 = r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043 A[LOOP:0: B:2:0x0000->B:23:0x0043, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0042 A[SYNTHETIC] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.reflect.Type m9588n(java.lang.reflect.Type r8, java.lang.Class<?> r9, java.lang.reflect.Type r10) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p081bu.Utils.m9588n(java.lang.reflect.Type, java.lang.Class, java.lang.reflect.Type):java.lang.reflect.Type");
    }

    /* renamed from: o */
    public static void m9587o(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        } else if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        } else if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }

    /* renamed from: p */
    public static String m9586p(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }
}
