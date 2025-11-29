package com.alibaba.fastjson.p082a;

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
    public final String f9101a;

    /* renamed from: b */
    public final Method f9102b;

    /* renamed from: c */
    public final Field f9103c;

    /* renamed from: d */
    public final boolean f9104d;

    /* renamed from: e */
    public final boolean f9105e;

    /* renamed from: f */
    public final Class<?> f9106f;

    /* renamed from: g */
    public final Type f9107g;

    /* renamed from: h */
    public final Class<?> f9108h;

    /* renamed from: i */
    public final boolean f9109i;

    /* renamed from: j */
    public final boolean f9110j;

    /* renamed from: k */
    public final String f9111k;

    /* renamed from: l */
    public final long f9112l;

    /* renamed from: m */
    public final String[] f9113m;

    /* renamed from: n */
    public final int f9114n;

    /* renamed from: o */
    private int f9115o;

    /* renamed from: p */
    private final JSONField f9116p;

    /* renamed from: q */
    private final JSONField f9117q;

    public FieldInfo(String str, Class<?> cls, Class<?> cls2, Type type, Field field, int i, int i2) {
        this.f9115o = 0;
        this.f9101a = str;
        this.f9108h = cls;
        this.f9106f = cls2;
        this.f9107g = type;
        this.f9102b = null;
        this.f9103c = field;
        this.f9115o = i;
        this.f9114n = i2;
        boolean z = true;
        this.f9110j = cls2.isEnum() && !JSONAware.class.isAssignableFrom(cls2);
        this.f9116p = null;
        this.f9117q = null;
        if (field != null) {
            int modifiers = field.getModifiers();
            if ((modifiers & 1) == 0 && this.f9102b != null) {
                z = false;
            }
            this.f9104d = z;
            this.f9105e = Modifier.isTransient(modifiers);
        } else {
            this.f9104d = false;
            this.f9105e = false;
        }
        this.f9109i = false;
        long j = -3750763034362895579L;
        for (int i3 = 0; i3 < str.length(); i3++) {
            j = (j ^ str.charAt(i3)) * 1099511628211L;
        }
        this.f9112l = j;
        this.f9111k = null;
        this.f9113m = new String[0];
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x0139, code lost:
        r13 = r5.f9108h.getTypeParameters();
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
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.p082a.FieldInfo.<init>(java.lang.String, java.lang.reflect.Method, java.lang.reflect.Field, java.lang.Class, java.lang.reflect.Type, int, int, com.alibaba.fastjson.annotation.JSONField, com.alibaba.fastjson.annotation.JSONField, boolean):void");
    }

    /* renamed from: a */
    public static Type m29621a(Class<?> cls, Type type, Type type2) {
        ParameterizedType parameterizedType;
        TypeVariable<Class<? super Object>>[] typeVariableArr;
        if (cls == null || type == null) {
            return type2;
        }
        if (type2 instanceof GenericArrayType) {
            Type genericComponentType = ((GenericArrayType) type2).getGenericComponentType();
            Type a = m29621a(cls, type, genericComponentType);
            return genericComponentType != a ? Array.newInstance(TypeUtils.m29582c(a), 0).getClass() : type2;
        } else if (!TypeUtils.m29595a(type)) {
            return type2;
        } else {
            if (type2 instanceof TypeVariable) {
                ParameterizedType parameterizedType2 = (ParameterizedType) TypeUtils.m29586b(type);
                Class<?> c = TypeUtils.m29582c((Type) parameterizedType2);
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
        return this.f9101a;
    }

    /* renamed from: a */
    public int compareTo(FieldInfo aVar) {
        int i = this.f9115o;
        int i2 = aVar.f9115o;
        if (i < i2) {
            return -1;
        }
        if (i > i2) {
            return 1;
        }
        return this.f9101a.compareTo(aVar.f9101a);
    }

    /* renamed from: b */
    public boolean m29618b(FieldInfo aVar) {
        return aVar == this || compareTo(aVar) == 0;
    }

    /* renamed from: a */
    public JSONField m29623a() {
        JSONField jSONField = this.f9116p;
        return jSONField != null ? jSONField : this.f9117q;
    }

    /* renamed from: a */
    public Object m29620a(Object obj) throws IllegalAccessException, InvocationTargetException {
        if (this.f9104d) {
            return this.f9103c.get(obj);
        }
        return this.f9102b.invoke(obj, new Object[0]);
    }

    /* renamed from: a */
    public void m29619a(Object obj, Object obj2) throws IllegalAccessException, InvocationTargetException {
        Method method = this.f9102b;
        if (method != null) {
            method.invoke(obj, obj2);
        } else {
            this.f9103c.set(obj, obj2);
        }
    }
}
