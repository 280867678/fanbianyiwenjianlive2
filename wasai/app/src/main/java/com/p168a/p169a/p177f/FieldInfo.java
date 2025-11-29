package com.p168a.p169a.p177f;

import com.p168a.p169a.p170a.JSONField;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* renamed from: com.a.a.f.c */
/* loaded from: classes.dex */
public class FieldInfo implements Comparable<FieldInfo> {

    /* renamed from: a */
    public final String f7797a;

    /* renamed from: b */
    public final Method f7798b;

    /* renamed from: c */
    public final Field f7799c;

    /* renamed from: d */
    public final Class<?> f7800d;

    /* renamed from: e */
    public final Type f7801e;

    /* renamed from: f */
    public final Class<?> f7802f;

    /* renamed from: g */
    public final boolean f7803g;

    /* renamed from: h */
    public final int f7804h;

    /* renamed from: i */
    public final int f7805i;

    /* renamed from: j */
    public final String f7806j;

    /* renamed from: k */
    public final boolean f7807k;

    /* renamed from: l */
    public final boolean f7808l;

    /* renamed from: m */
    public final char[] f7809m;

    /* renamed from: n */
    public final boolean f7810n;

    /* renamed from: o */
    public final boolean f7811o;

    /* renamed from: p */
    public final boolean f7812p;

    /* renamed from: q */
    public final String f7813q;

    /* renamed from: r */
    public final String[] f7814r;

    /* renamed from: s */
    private int f7815s;

    /* renamed from: t */
    private final JSONField f7816t;

    /* renamed from: u */
    private final JSONField f7817u;

    public FieldInfo(String str, Class<?> cls, Class<?> cls2, Type type, Field field, int i, int i2, int i3) {
        this.f7815s = 0;
        this.f7797a = str;
        this.f7802f = cls;
        this.f7800d = cls2;
        this.f7801e = type;
        this.f7798b = null;
        this.f7799c = field;
        this.f7815s = i;
        this.f7804h = i2;
        this.f7805i = 0;
        this.f7810n = cls2.isEnum();
        if (field != null) {
            int modifiers = field.getModifiers();
            this.f7807k = (modifiers & 1) != 0 || this.f7798b == null;
            this.f7808l = Modifier.isTransient(modifiers);
        } else {
            this.f7808l = false;
            this.f7807k = false;
        }
        this.f7809m = m16946a();
        if (field != null) {
            TypeUtils.m16890a((AccessibleObject) field);
        }
        this.f7806j = "";
        this.f7816t = null;
        this.f7817u = null;
        this.f7803g = false;
        this.f7811o = false;
        this.f7812p = false;
        this.f7813q = null;
        this.f7814r = new String[0];
    }

    public FieldInfo(String str, Method method, Field field, Class<?> cls, Type type, int i, int i2, int i3, JSONField bVar, JSONField bVar2, String str2) {
        boolean z;
        Type type2;
        boolean z2;
        Class<?> cls2;
        Type type3;
        Type a;
        this.f7815s = 0;
        if (field != null) {
            String name = field.getName();
            if (name.equals(str)) {
                str = name;
            }
        }
        this.f7797a = str;
        this.f7798b = method;
        this.f7799c = field;
        this.f7815s = i;
        this.f7804h = i2;
        this.f7805i = i3;
        this.f7816t = bVar;
        this.f7817u = bVar2;
        boolean z3 = true;
        if (field != null) {
            int modifiers = field.getModifiers();
            this.f7807k = (modifiers & 1) != 0 || method == null;
            this.f7808l = Modifier.isTransient(modifiers) || TypeUtils.m16889a(method);
        } else {
            this.f7807k = false;
            this.f7808l = false;
        }
        if (str2 == null || str2.length() <= 0) {
            this.f7806j = "";
        } else {
            this.f7806j = str2;
        }
        JSONField d = m16937d();
        String str3 = null;
        if (d != null) {
            String c = d.m17430c();
            str3 = c.trim().length() != 0 ? c : str3;
            z = d.m17424i();
            this.f7812p = d.m17420m();
            this.f7814r = d.m17421l();
        } else {
            this.f7812p = false;
            this.f7814r = new String[0];
            z = false;
        }
        this.f7813q = str3;
        this.f7809m = m16946a();
        if (method != null) {
            TypeUtils.m16890a((AccessibleObject) method);
        }
        if (field != null) {
            TypeUtils.m16890a((AccessibleObject) field);
        }
        if (method != null) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (parameterTypes.length == 1) {
                cls2 = parameterTypes[0];
                type2 = method.getGenericParameterTypes()[0];
                z2 = false;
            } else if (parameterTypes.length == 2 && parameterTypes[0] == String.class && parameterTypes[1] == Object.class) {
                cls2 = parameterTypes[0];
                type2 = cls2;
                z2 = false;
            } else {
                cls2 = method.getReturnType();
                type2 = method.getGenericReturnType();
                z2 = true;
            }
            this.f7802f = method.getDeclaringClass();
        } else {
            cls2 = field.getType();
            type2 = field.getGenericType();
            this.f7802f = field.getDeclaringClass();
            z2 = Modifier.isFinal(field.getModifiers());
        }
        this.f7803g = z2;
        this.f7811o = (!z || cls2 != String.class) ? false : z3;
        if (cls == null || cls2 != Object.class || !(type2 instanceof TypeVariable) || (a = m16943a(cls, type, (TypeVariable<?>) type2)) == null) {
            if (!(type2 instanceof Class)) {
                type3 = m16944a(cls, type == null ? cls : type, type2);
                if (type3 != type2) {
                    if (type3 instanceof ParameterizedType) {
                        cls2 = TypeUtils.m16873d(type3);
                    } else if (type3 instanceof Class) {
                        cls2 = TypeUtils.m16873d(type3);
                    }
                }
            } else {
                type3 = type2;
            }
            this.f7801e = type3;
            this.f7800d = cls2;
            this.f7810n = cls2.isEnum();
            return;
        }
        this.f7800d = TypeUtils.m16873d(a);
        this.f7801e = a;
        this.f7810n = cls2.isEnum();
    }

    /* renamed from: a */
    protected char[] m16946a() {
        int length = this.f7797a.length();
        char[] cArr = new char[length + 3];
        String str = this.f7797a;
        str.getChars(0, str.length(), cArr, 1);
        cArr[0] = '\"';
        cArr[length + 1] = '\"';
        cArr[length + 2] = ':';
        return cArr;
    }

    /* renamed from: a */
    public static Type m16944a(Class<?> cls, Type type, Type type2) {
        TypeVariable<Class<? super Object>>[] typeVariableArr;
        if (cls == null || type == null) {
            return type2;
        }
        if (type2 instanceof GenericArrayType) {
            Type genericComponentType = ((GenericArrayType) type2).getGenericComponentType();
            Type a = m16944a(cls, type, genericComponentType);
            return genericComponentType != a ? Array.newInstance(TypeUtils.m16873d(a), 0).getClass() : type2;
        } else if (!TypeUtils.m16888a(type)) {
            return type2;
        } else {
            if (type2 instanceof TypeVariable) {
                ParameterizedType parameterizedType = (ParameterizedType) TypeUtils.m16880b(type);
                TypeVariable typeVariable = (TypeVariable) type2;
                TypeVariable<Class<?>>[] typeParameters = TypeUtils.m16873d((Type) parameterizedType).getTypeParameters();
                for (int i = 0; i < typeParameters.length; i++) {
                    if (typeParameters[i].getName().equals(typeVariable.getName())) {
                        return parameterizedType.getActualTypeArguments()[i];
                    }
                }
            }
            if (type2 instanceof ParameterizedType) {
                ParameterizedType parameterizedType2 = (ParameterizedType) type2;
                Type[] actualTypeArguments = parameterizedType2.getActualTypeArguments();
                ParameterizedType parameterizedType3 = null;
                if (type instanceof ParameterizedType) {
                    parameterizedType3 = (ParameterizedType) type;
                    typeVariableArr = cls.getTypeParameters();
                } else if (cls.getGenericSuperclass() instanceof ParameterizedType) {
                    parameterizedType3 = (ParameterizedType) cls.getGenericSuperclass();
                    typeVariableArr = cls.getSuperclass().getTypeParameters();
                } else {
                    typeVariableArr = null;
                }
                if (m16940a(actualTypeArguments, typeVariableArr, parameterizedType3.getActualTypeArguments())) {
                    return new ParameterizedTypeImpl(actualTypeArguments, parameterizedType2.getOwnerType(), parameterizedType2.getRawType());
                }
            }
            return type2;
        }
    }

    /* renamed from: a */
    private static boolean m16940a(Type[] typeArr, TypeVariable[] typeVariableArr, Type[] typeArr2) {
        if (typeArr2 == null || typeVariableArr.length == 0) {
            return false;
        }
        boolean z = false;
        for (int i = 0; i < typeArr.length; i++) {
            Type type = typeArr[i];
            if (type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                if (m16940a(actualTypeArguments, typeVariableArr, typeArr2)) {
                    typeArr[i] = new ParameterizedTypeImpl(actualTypeArguments, parameterizedType.getOwnerType(), parameterizedType.getRawType());
                    z = true;
                }
            } else if (type instanceof TypeVariable) {
                boolean z2 = z;
                for (int i2 = 0; i2 < typeVariableArr.length; i2++) {
                    if (type.equals(typeVariableArr[i2])) {
                        typeArr[i] = typeArr2[i2];
                        z2 = true;
                    }
                }
                z = z2;
            }
        }
        return z;
    }

    /* renamed from: a */
    private static Type m16943a(Class<?> cls, Type type, TypeVariable<?> typeVariable) {
        Type[] typeArr;
        Class<?> cls2 = (Class) typeVariable.getGenericDeclaration();
        if (cls2 == cls) {
            typeArr = type instanceof ParameterizedType ? ((ParameterizedType) type).getActualTypeArguments() : null;
        } else {
            Type[] typeArr2 = null;
            while (cls != null && cls != Object.class && cls != cls2) {
                Type genericSuperclass = cls.getGenericSuperclass();
                if (genericSuperclass instanceof ParameterizedType) {
                    Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                    m16940a(actualTypeArguments, cls.getTypeParameters(), typeArr2);
                    typeArr2 = actualTypeArguments;
                }
                cls = cls.getSuperclass();
            }
            typeArr = typeArr2;
        }
        if (typeArr == null) {
            return null;
        }
        TypeVariable<Class<?>>[] typeParameters = cls2.getTypeParameters();
        for (int i = 0; i < typeParameters.length; i++) {
            if (typeVariable.equals(typeParameters[i])) {
                return typeArr[i];
            }
        }
        return null;
    }

    public String toString() {
        return this.f7797a;
    }

    /* renamed from: b */
    public Member m16939b() {
        Method method = this.f7798b;
        return method != null ? method : this.f7799c;
    }

    /* renamed from: c */
    protected Class<?> m16938c() {
        Method method = this.f7798b;
        if (method != null) {
            return method.getDeclaringClass();
        }
        Field field = this.f7799c;
        if (field != null) {
            return field.getDeclaringClass();
        }
        return null;
    }

    /* renamed from: a */
    public int compareTo(FieldInfo cVar) {
        int i = this.f7815s;
        int i2 = cVar.f7815s;
        if (i < i2) {
            return -1;
        }
        if (i > i2) {
            return 1;
        }
        int compareTo = this.f7797a.compareTo(cVar.f7797a);
        if (compareTo != 0) {
            return compareTo;
        }
        Class<?> c = m16938c();
        Class<?> c2 = cVar.m16938c();
        if (!(c == null || c2 == null || c == c2)) {
            if (c.isAssignableFrom(c2)) {
                return -1;
            }
            if (c2.isAssignableFrom(c)) {
                return 1;
            }
        }
        Field field = this.f7799c;
        boolean z = false;
        boolean z2 = field != null && field.getType() == this.f7800d;
        Field field2 = cVar.f7799c;
        if (field2 != null && field2.getType() == cVar.f7800d) {
            z = true;
        }
        if (z2 && !z) {
            return 1;
        }
        if (z && !z2) {
            return -1;
        }
        if (cVar.f7800d.isPrimitive() && !this.f7800d.isPrimitive()) {
            return 1;
        }
        if (this.f7800d.isPrimitive() && !cVar.f7800d.isPrimitive()) {
            return -1;
        }
        if (cVar.f7800d.getName().startsWith("java.") && !this.f7800d.getName().startsWith("java.")) {
            return 1;
        }
        if (!this.f7800d.getName().startsWith("java.") || cVar.f7800d.getName().startsWith("java.")) {
            return this.f7800d.getName().compareTo(cVar.f7800d.getName());
        }
        return -1;
    }

    /* renamed from: d */
    public JSONField m16937d() {
        JSONField bVar = this.f7816t;
        return bVar != null ? bVar : this.f7817u;
    }

    /* renamed from: e */
    public String m16936e() {
        return this.f7813q;
    }

    /* renamed from: a */
    public Object m16942a(Object obj) throws IllegalAccessException, InvocationTargetException {
        Method method = this.f7798b;
        if (method != null) {
            return method.invoke(obj, new Object[0]);
        }
        return this.f7799c.get(obj);
    }

    /* renamed from: a */
    public void m16941a(Object obj, Object obj2) throws IllegalAccessException, InvocationTargetException {
        Method method = this.f7798b;
        if (method != null) {
            method.invoke(obj, obj2);
        } else {
            this.f7799c.set(obj, obj2);
        }
    }

    /* renamed from: f */
    public void m16935f() throws SecurityException {
        Method method = this.f7798b;
        if (method != null) {
            TypeUtils.m16890a((AccessibleObject) method);
        } else {
            TypeUtils.m16890a((AccessibleObject) this.f7799c);
        }
    }
}
