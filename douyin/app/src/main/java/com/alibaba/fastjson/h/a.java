package com.alibaba.fastjson.h;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.b;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* compiled from: FieldInfo.java */
/* loaded from: classes.dex */
public class a implements Comparable<a> {
    public final boolean A0;
    public final String B0;
    public final long C0;
    public final String[] D0;
    public final int E0;
    public final String o0;
    public final Method p0;
    public final Field q0;
    public final boolean r0;
    public final boolean s0;
    private int t0;
    public final Class<?> u0;
    public final Type v0;
    public final Class<?> w0;
    public final boolean x0;
    private final JSONField y0;
    private final JSONField z0;

    public a(String str, Class<?> cls, Class<?> cls2, Type type, Field field, int i, int i2) {
        this.t0 = 0;
        this.o0 = str;
        this.w0 = cls;
        this.u0 = cls2;
        this.v0 = type;
        this.p0 = null;
        this.q0 = field;
        this.t0 = i;
        this.E0 = i2;
        boolean z = true;
        this.A0 = cls2.isEnum() && !b.class.isAssignableFrom(cls2);
        this.y0 = null;
        this.z0 = null;
        if (field != null) {
            int modifiers = field.getModifiers();
            if ((modifiers & 1) == 0 && this.p0 != null) {
                z = false;
            }
            this.r0 = z;
            this.s0 = Modifier.isTransient(modifiers);
        } else {
            this.r0 = false;
            this.s0 = false;
        }
        this.x0 = false;
        long j = -3750763034362895579L;
        for (int i3 = 0; i3 < str.length(); i3++) {
            j = (j ^ str.charAt(i3)) * 1099511628211L;
        }
        this.C0 = j;
        this.B0 = null;
        this.D0 = new String[0];
    }

    public static Type a(Class<?> cls, Type type, Type type2) {
        ParameterizedType parameterizedType;
        TypeVariable<Class<? super Object>>[] typeVariableArr;
        if (!(cls == null || type == null)) {
            if (type2 instanceof GenericArrayType) {
                Type genericComponentType = ((GenericArrayType) type2).getGenericComponentType();
                Type a2 = a(cls, type, genericComponentType);
                return genericComponentType != a2 ? Array.newInstance(d.a(a2), 0).getClass() : type2;
            } else if (!d.d(type)) {
                return type2;
            } else {
                if (type2 instanceof TypeVariable) {
                    ParameterizedType parameterizedType2 = (ParameterizedType) d.c(type);
                    Class<?> a3 = d.a((Type) parameterizedType2);
                    TypeVariable typeVariable = (TypeVariable) type2;
                    for (int i = 0; i < a3.getTypeParameters().length; i++) {
                        if (a3.getTypeParameters()[i].getName().equals(typeVariable.getName())) {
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
                        return new c(actualTypeArguments, parameterizedType3.getOwnerType(), parameterizedType3.getRawType());
                    }
                }
            }
        }
        return type2;
    }

    public boolean b(a aVar) {
        return aVar == this || compareTo(aVar) == 0;
    }

    public String toString() {
        return this.o0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0147, code lost:
        r7 = r16.w0.getTypeParameters();
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x014f, code lost:
        if (r11 >= r7.length) goto L_0x015f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0157, code lost:
        if (r3.equals(r7[r11]) == false) goto L_0x015c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0159, code lost:
        r10 = r12[r11];
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x015c, code lost:
        r11 = r11 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public a(java.lang.String r17, java.lang.reflect.Method r18, java.lang.reflect.Field r19, java.lang.Class<?> r20, java.lang.reflect.Type r21, int r22, int r23, com.alibaba.fastjson.annotation.JSONField r24, com.alibaba.fastjson.annotation.JSONField r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 436
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.h.a.<init>(java.lang.String, java.lang.reflect.Method, java.lang.reflect.Field, java.lang.Class, java.lang.reflect.Type, int, int, com.alibaba.fastjson.annotation.JSONField, com.alibaba.fastjson.annotation.JSONField, boolean):void");
    }

    /* renamed from: a */
    public int compareTo(a aVar) {
        int i = this.t0;
        int i2 = aVar.t0;
        if (i < i2) {
            return -1;
        }
        if (i > i2) {
            return 1;
        }
        return this.o0.compareTo(aVar.o0);
    }

    public JSONField a() {
        JSONField jSONField = this.y0;
        return jSONField != null ? jSONField : this.z0;
    }

    public Object a(Object obj) throws IllegalAccessException, InvocationTargetException {
        if (this.r0) {
            return this.q0.get(obj);
        }
        return this.p0.invoke(obj, new Object[0]);
    }

    public void a(Object obj, Object obj2) throws IllegalAccessException, InvocationTargetException {
        Method method = this.p0;
        if (method != null) {
            method.invoke(obj, obj2);
        } else {
            this.q0.set(obj, obj2);
        }
    }
}
