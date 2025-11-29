package com.alibaba.fastjson.p089a;

import com.alibaba.fastjson.JSONAware;
import com.alibaba.fastjson.annotation.JSONField;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* renamed from: com.alibaba.fastjson.a.a */
/* loaded from: classes.dex */
public class FieldInfo implements Comparable<FieldInfo> {

    /* renamed from: a */
    public final String f10631a;

    /* renamed from: b */
    public final Method f10632b;

    /* renamed from: c */
    public final Field f10633c;

    /* renamed from: d */
    public final boolean f10634d;

    /* renamed from: e */
    public final boolean f10635e;

    /* renamed from: f */
    public final Class<?> f10636f;

    /* renamed from: g */
    public final Type f10637g;

    /* renamed from: h */
    public final Class<?> f10638h;

    /* renamed from: i */
    public final boolean f10639i;

    /* renamed from: j */
    public final boolean f10640j;

    /* renamed from: k */
    public final String f10641k;

    /* renamed from: l */
    public final long f10642l;

    /* renamed from: m */
    public final String[] f10643m;

    /* renamed from: n */
    public final int f10644n;

    /* renamed from: o */
    private int f10645o;

    /* renamed from: p */
    private final JSONField f10646p;

    /* renamed from: q */
    private final JSONField f10647q;

    public FieldInfo(String str, Class<?> cls, Class<?> cls2, Type type, Field field, int i, int i2) {
        this.f10645o = 0;
        this.f10631a = str;
        this.f10638h = cls;
        this.f10636f = cls2;
        this.f10637g = type;
        this.f10632b = null;
        this.f10633c = field;
        this.f10645o = i;
        this.f10644n = i2;
        boolean z = true;
        this.f10640j = cls2.isEnum() && !JSONAware.class.isAssignableFrom(cls2);
        this.f10646p = null;
        this.f10647q = null;
        if (field != null) {
            int modifiers = field.getModifiers();
            if ((modifiers & 1) == 0 && this.f10632b != null) {
                z = false;
            }
            this.f10634d = z;
            this.f10635e = Modifier.isTransient(modifiers);
        } else {
            this.f10634d = false;
            this.f10635e = false;
        }
        this.f10639i = false;
        long j = -3750763034362895579L;
        for (int i3 = 0; i3 < str.length(); i3++) {
            j = (j ^ str.charAt(i3)) * 1099511628211L;
        }
        this.f10642l = j;
        this.f10641k = null;
        this.f10643m = new String[0];
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x0139, code lost:
        r13 = r5.f10638h.getTypeParameters();
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0141, code lost:
        if (r15 >= r13.length) goto L_0x0151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0149, code lost:
        if (r8.equals(r13[r15]) == false) goto L_0x014e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x014b, code lost:
        r12 = r14[r15];
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x014e, code lost:
        r15 = r15 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public FieldInfo(java.lang.String r6, java.lang.reflect.Method r7, java.lang.reflect.Field r8, java.lang.Class<?> r9, java.lang.reflect.Type r10, int r11, int r12, com.alibaba.fastjson.annotation.JSONField r13, com.alibaba.fastjson.annotation.JSONField r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.p089a.FieldInfo.<init>(java.lang.String, java.lang.reflect.Method, java.lang.reflect.Field, java.lang.Class, java.lang.reflect.Type, int, int, com.alibaba.fastjson.annotation.JSONField, com.alibaba.fastjson.annotation.JSONField, boolean):void");
    }

    /* renamed from: a */
    public static Type m33465a(Class<?> cls, Type type, Type type2) {
        ParameterizedType parameterizedType;
        TypeVariable<Class<? super Object>>[] typeVariableArr;
        if (cls == null || type == null) {
            return type2;
        }
        if (type2 instanceof GenericArrayType) {
            Type genericComponentType = ((GenericArrayType) type2).getGenericComponentType();
            Type a = m33465a(cls, type, genericComponentType);
            return genericComponentType != a ? Array.newInstance(TypeUtils.m33426c(a), 0).getClass() : type2;
        } else if (!TypeUtils.m33439a(type)) {
            return type2;
        } else {
            if (type2 instanceof TypeVariable) {
                ParameterizedType parameterizedType2 = (ParameterizedType) TypeUtils.m33430b(type);
                Class<?> c = TypeUtils.m33426c((Type) parameterizedType2);
                TypeVariable typeVariable = (TypeVariable) type2;
                for (int i = 0; i < c.getTypeParameters().length; i++) {
                    if (c.getTypeParameters()[i].getName().equals(typeVariable.getName())) {
                        return parameterizedType2.getActualTypeArguments()[i];
                    }
                }
            }
            if (type2 instanceof ParameterizedType) {
                ParameterizedType parameterizedType3 = (ParameterizedType) type2;
                Type[] actualTypeArguments = parameterizedType3.getActualTypeArguments();
                if (type instanceof ParameterizedType) {
                    parameterizedType = (ParameterizedType) type;
                    typeVariableArr = cls.getTypeParameters();
                } else if (cls.getGenericSuperclass() instanceof ParameterizedType) {
                    parameterizedType = (ParameterizedType) cls.getGenericSuperclass();
                    typeVariableArr = cls.getSuperclass().getTypeParameters();
                } else {
                    typeVariableArr = null;
                    parameterizedType = null;
                }
                Type[] typeArr = null;
                boolean z = false;
                for (int i2 = 0; i2 < actualTypeArguments.length && parameterizedType != null; i2++) {
                    Type type3 = actualTypeArguments[i2];
                    if (type3 instanceof TypeVariable) {
                        TypeVariable typeVariable2 = (TypeVariable) type3;
                        Type[] typeArr2 = typeArr;
                        boolean z2 = z;
                        for (int i3 = 0; i3 < typeVariableArr.length; i3++) {
                            if (typeVariableArr[i3].getName().equals(typeVariable2.getName())) {
                                if (typeArr2 == null) {
                                    typeArr2 = parameterizedType.getActualTypeArguments();
                                }
                                actualTypeArguments[i2] = typeArr2[i3];
                                z2 = true;
                            }
                        }
                        z = z2;
                        typeArr = typeArr2;
                    }
                }
                if (z) {
                    return new ParameterizedTypeImpl(actualTypeArguments, parameterizedType3.getOwnerType(), parameterizedType3.getRawType());
                }
            }
            return type2;
        }
    }

    public String toString() {
        return this.f10631a;
    }

    /* renamed from: a */
    public int compareTo(FieldInfo aVar) {
        int i = this.f10645o;
        int i2 = aVar.f10645o;
        if (i < i2) {
            return -1;
        }
        if (i > i2) {
            return 1;
        }
        return this.f10631a.compareTo(aVar.f10631a);
    }

    /* renamed from: b */
    public boolean m33462b(FieldInfo aVar) {
        return aVar == this || compareTo(aVar) == 0;
    }

    /* renamed from: a */
    public JSONField m33467a() {
        JSONField jSONField = this.f10646p;
        return jSONField != null ? jSONField : this.f10647q;
    }

    /* renamed from: a */
    public Object m33464a(Object obj) throws IllegalAccessException, InvocationTargetException {
        if (this.f10634d) {
            return this.f10633c.get(obj);
        }
        return this.f10632b.invoke(obj, new Object[0]);
    }

    /* renamed from: a */
    public void m33463a(Object obj, Object obj2) throws IllegalAccessException, InvocationTargetException {
        Method method = this.f10632b;
        if (method != null) {
            method.invoke(obj, obj2);
        } else {
            this.f10633c.set(obj, obj2);
        }
    }
}
