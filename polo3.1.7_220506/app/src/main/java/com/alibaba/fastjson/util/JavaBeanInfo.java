package com.alibaba.fastjson.util;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONPOJOBuilder;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.serializer.SerializerFeature;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import p067e.p471v.p472g.ReflectionUtils;

/* loaded from: classes.dex */
public class JavaBeanInfo {
    public final Method buildMethod;
    public final Class<?> builderClass;
    public final Class<?> clazz;
    public final Constructor<?> creatorConstructor;
    public Type[] creatorConstructorParameterTypes;
    public String[] creatorConstructorParameters;
    public final Constructor<?> defaultConstructor;
    public final int defaultConstructorParameterSize;
    public final Method factoryMethod;
    public final FieldInfo[] fields;
    public final JSONType jsonType;

    /* renamed from: kotlin  reason: collision with root package name */
    public boolean f21350kotlin;
    public Constructor<?> kotlinDefaultConstructor;
    public String[] orders;
    public final int parserFeatures;
    public final FieldInfo[] sortedFields;
    public final String typeKey;
    public final String typeName;

    public JavaBeanInfo(Class<?> cls, Class<?> cls2, Constructor<?> constructor, Constructor<?> constructor2, Method method, Method method2, JSONType jSONType, List<FieldInfo> list) {
        JSONField jSONField;
        FieldInfo[] fieldInfoArr;
        String[] strArr;
        this.clazz = cls;
        this.builderClass = cls2;
        this.defaultConstructor = constructor;
        this.creatorConstructor = constructor2;
        this.factoryMethod = method;
        this.parserFeatures = TypeUtils.getParserFeatures(cls);
        this.buildMethod = method2;
        this.jsonType = jSONType;
        if (jSONType != null) {
            String typeName = jSONType.typeName();
            String typeKey = jSONType.typeKey();
            this.typeKey = typeKey.length() <= 0 ? null : typeKey;
            if (typeName.length() != 0) {
                this.typeName = typeName;
            } else {
                this.typeName = cls.getName();
            }
            String[] orders = jSONType.orders();
            this.orders = orders.length == 0 ? null : orders;
        } else {
            this.typeName = cls.getName();
            this.typeKey = null;
            this.orders = null;
        }
        this.fields = new FieldInfo[list.size()];
        list.toArray(this.fields);
        FieldInfo[] fieldInfoArr2 = this.fields;
        FieldInfo[] fieldInfoArr3 = new FieldInfo[fieldInfoArr2.length];
        boolean z = false;
        if (this.orders != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(list.size());
            for (FieldInfo fieldInfo : this.fields) {
                linkedHashMap.put(fieldInfo.name, fieldInfo);
            }
            int i = 0;
            for (String str : this.orders) {
                FieldInfo fieldInfo2 = (FieldInfo) linkedHashMap.get(str);
                if (fieldInfo2 != null) {
                    i++;
                    fieldInfoArr3[i] = fieldInfo2;
                    linkedHashMap.remove(str);
                }
            }
            for (FieldInfo fieldInfo3 : linkedHashMap.values()) {
                i++;
                fieldInfoArr3[i] = fieldInfo3;
            }
        } else {
            System.arraycopy(fieldInfoArr2, 0, fieldInfoArr3, 0, fieldInfoArr2.length);
            Arrays.sort(fieldInfoArr3);
        }
        this.sortedFields = Arrays.equals(this.fields, fieldInfoArr3) ? this.fields : fieldInfoArr3;
        if (constructor != null) {
            this.defaultConstructorParameterSize = constructor.getParameterTypes().length;
        } else if (method != null) {
            this.defaultConstructorParameterSize = method.getParameterTypes().length;
        } else {
            this.defaultConstructorParameterSize = 0;
        }
        if (constructor2 != null) {
            this.creatorConstructorParameterTypes = constructor2.getParameterTypes();
            this.f21350kotlin = TypeUtils.isKotlin(cls);
            if (this.f21350kotlin) {
                this.creatorConstructorParameters = TypeUtils.getKoltinConstructorParameters(cls);
                try {
                    this.kotlinDefaultConstructor = cls.getConstructor(new Class[0]);
                } catch (Throwable unused) {
                }
                Annotation[][] parameterAnnotations = TypeUtils.getParameterAnnotations(constructor2);
                for (int i2 = 0; i2 < this.creatorConstructorParameters.length && i2 < parameterAnnotations.length; i2++) {
                    Annotation[] annotationArr = parameterAnnotations[i2];
                    int length = annotationArr.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            jSONField = null;
                            break;
                        }
                        Annotation annotation = annotationArr[i3];
                        if (annotation instanceof JSONField) {
                            jSONField = (JSONField) annotation;
                            break;
                        }
                        i3++;
                    }
                    if (jSONField != null) {
                        String name = jSONField.name();
                        if (name.length() > 0) {
                            this.creatorConstructorParameters[i2] = name;
                        }
                    }
                }
                return;
            }
            if (this.creatorConstructorParameterTypes.length == this.fields.length) {
                int i4 = 0;
                while (true) {
                    Type[] typeArr = this.creatorConstructorParameterTypes;
                    if (i4 >= typeArr.length) {
                        z = true;
                        break;
                    } else if (typeArr[i4] != this.fields[i4].fieldClass) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
            if (!z) {
                this.creatorConstructorParameters = ASMUtils.lookupParameterNames(constructor2);
            }
        }
    }

    public static boolean add(List<FieldInfo> list, FieldInfo fieldInfo) {
        for (int size = list.size() - 1; size >= 0; size--) {
            FieldInfo fieldInfo2 = list.get(size);
            if (fieldInfo2.name.equals(fieldInfo.name) && (!fieldInfo2.getOnly || fieldInfo.getOnly)) {
                if (fieldInfo2.fieldClass.isAssignableFrom(fieldInfo.fieldClass)) {
                    list.set(size, fieldInfo);
                    return true;
                } else if (fieldInfo2.compareTo(fieldInfo) >= 0) {
                    return false;
                } else {
                    list.set(size, fieldInfo);
                    return true;
                }
            }
        }
        list.add(fieldInfo);
        return true;
    }

    public static JavaBeanInfo build(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy) {
        return build(cls, type, propertyNamingStrategy, false, TypeUtils.compatibleWithJavaBean, false);
    }

    public static Map<TypeVariable, Type> buildGenericInfo(Class<?> cls) {
        cls = cls.getSuperclass();
        HashMap hashMap = null;
        if (cls == null) {
            return null;
        }
        while (cls != null && cls != Object.class) {
            if (cls.getGenericSuperclass() instanceof ParameterizedType) {
                Type[] actualTypeArguments = ((ParameterizedType) cls.getGenericSuperclass()).getActualTypeArguments();
                TypeVariable<Class<?>>[] typeParameters = cls.getTypeParameters();
                for (int i = 0; i < actualTypeArguments.length; i++) {
                    if (hashMap == null) {
                        hashMap = new HashMap();
                    }
                    if (hashMap.containsKey(actualTypeArguments[i])) {
                        hashMap.put(typeParameters[i], hashMap.get(actualTypeArguments[i]));
                    } else {
                        hashMap.put(typeParameters[i], actualTypeArguments[i]);
                    }
                }
            }
            cls = cls.getSuperclass();
        }
        return hashMap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0055, code lost:
        if ((java.util.Map.class.isAssignableFrom(r2) || java.util.Collection.class.isAssignableFrom(r2) || java.util.concurrent.atomic.AtomicLong.class.equals(r2) || java.util.concurrent.atomic.AtomicInteger.class.equals(r2) || java.util.concurrent.atomic.AtomicBoolean.class.equals(r2)) == false) goto L_0x0018;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void computeFields(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy, List<FieldInfo> list, Field[] fieldArr) {
        int i;
        int i2;
        int i3;
        int i4;
        Map<TypeVariable, Type> buildGenericInfo = buildGenericInfo(cls);
        int length = fieldArr.length;
        int i5 = 0;
        while (i5 < length) {
            Field field = fieldArr[i5];
            int modifiers = field.getModifiers();
            if ((modifiers & 8) == 0) {
                boolean z = true;
                if ((modifiers & 16) != 0) {
                    Class<?> type2 = field.getType();
                }
                Iterator<FieldInfo> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (it.next().name.equals(field.getName())) {
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
                if (!z) {
                    String name = field.getName();
                    JSONField jSONField = (JSONField) TypeUtils.getAnnotation(field, JSONField.class);
                    if (jSONField == null) {
                        i4 = 0;
                        i3 = 0;
                        i2 = 0;
                    } else if (jSONField.deserialize()) {
                        int ordinal = jSONField.ordinal();
                        i3 = SerializerFeature.m21450of(jSONField.serialzeFeatures());
                        i2 = Feature.m21451of(jSONField.parseFeatures());
                        if (jSONField.name().length() != 0) {
                            name = jSONField.name();
                        }
                        i4 = ordinal;
                    }
                    if (propertyNamingStrategy != null) {
                        name = propertyNamingStrategy.translate(name);
                    }
                    i = i5;
                    length = length;
                    add(list, new FieldInfo(name, null, field, cls, type, i4, i3, i2, null, jSONField, null, buildGenericInfo));
                    i5 = i + 1;
                }
            }
            i = i5;
            length = length;
            i5 = i + 1;
        }
    }

    public static Class<?> getBuilderClass(JSONType jSONType) {
        return getBuilderClass(null, jSONType);
    }

    public static Constructor<?> getCreatorConstructor(Constructor[] constructorArr) {
        boolean z;
        Constructor constructor = null;
        for (Constructor constructor2 : constructorArr) {
            if (((JSONCreator) constructor2.getAnnotation(JSONCreator.class)) != null) {
                if (constructor == null) {
                    constructor = constructor2;
                } else {
                    throw new JSONException("multi-JSONCreator");
                }
            }
        }
        if (constructor != null) {
            return constructor;
        }
        for (Constructor constructor3 : constructorArr) {
            Annotation[][] parameterAnnotations = TypeUtils.getParameterAnnotations(constructor3);
            if (parameterAnnotations.length != 0) {
                int length = parameterAnnotations.length;
                int i = 0;
                while (true) {
                    z = true;
                    if (i >= length) {
                        break;
                    }
                    Annotation[] annotationArr = parameterAnnotations[i];
                    int length2 = annotationArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length2) {
                            z = false;
                            break;
                        } else if (annotationArr[i2] instanceof JSONField) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (!z) {
                        z = false;
                        break;
                    }
                    i++;
                }
                if (!z) {
                    continue;
                } else if (constructor == null) {
                    constructor = constructor3;
                } else {
                    throw new JSONException("multi-JSONCreator");
                }
            }
        }
        if (constructor != null) {
        }
        return constructor;
    }

    public static Constructor<?> getDefaultConstructor(Class<?> cls, Constructor<?>[] constructorArr) {
        Constructor<?> constructor = null;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        int length = constructorArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Constructor<?> constructor2 = constructorArr[i];
            if (constructor2.getParameterTypes().length == 0) {
                constructor = constructor2;
                break;
            }
            i++;
        }
        if (constructor != null || !cls.isMemberClass() || Modifier.isStatic(cls.getModifiers())) {
            return constructor;
        }
        for (Constructor<?> constructor3 : constructorArr) {
            Class<?>[] parameterTypes = constructor3.getParameterTypes();
            if (parameterTypes.length == 1 && parameterTypes[0].equals(cls.getDeclaringClass())) {
                return constructor3;
            }
        }
        return constructor;
    }

    public static Method getFactoryMethod(Class<?> cls, Method[] methodArr, boolean z) {
        Method method = null;
        for (Method method2 : methodArr) {
            if (Modifier.isStatic(method2.getModifiers()) && cls.isAssignableFrom(method2.getReturnType()) && ((JSONCreator) TypeUtils.getAnnotation(method2, JSONCreator.class)) != null) {
                if (method == null) {
                    method = method2;
                } else {
                    throw new JSONException("multi-JSONCreator");
                }
            }
        }
        if (method == null && z) {
            for (Method method3 : methodArr) {
                if (TypeUtils.isJacksonCreator(method3)) {
                    return method3;
                }
            }
        }
        return method;
    }

    public static FieldInfo getField(List<FieldInfo> list, String str) {
        for (FieldInfo fieldInfo : list) {
            if (fieldInfo.name.equals(str)) {
                return fieldInfo;
            }
            Field field = fieldInfo.field;
            if (!(field == null || fieldInfo.getAnnotation() == null || !field.getName().equals(str))) {
                return fieldInfo;
            }
        }
        return null;
    }

    public static JavaBeanInfo build(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy, boolean z, boolean z2) {
        return build(cls, type, propertyNamingStrategy, z, z2, false);
    }

    public static Class<?> getBuilderClass(Class<?> cls, JSONType jSONType) {
        Class<?> builder;
        if (cls != null && cls.getName().equals("org.springframework.security.web.savedrequest.DefaultSavedRequest")) {
            return TypeUtils.loadClass("org.springframework.security.web.savedrequest.DefaultSavedRequest$Builder");
        }
        if (jSONType == null || (builder = jSONType.builder()) == Void.class) {
            return null;
        }
        return builder;
    }

    /* JADX WARN: Code restructure failed: missing block: B:368:0x0821, code lost:
        if (r3 == null) goto L_0x0823;
     */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0593  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0860  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0898  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0917  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x092b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JavaBeanInfo build(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy, boolean z, boolean z2, boolean z3) {
        Constructor<?> constructor;
        Constructor<?> constructor2;
        PropertyNamingStrategy propertyNamingStrategy2;
        String str;
        JSONType jSONType;
        ArrayList arrayList;
        Class<?> cls2;
        String str2;
        int i;
        int i2;
        JSONField jSONField;
        Field field;
        String str3;
        int i3;
        ArrayList arrayList2;
        Class<?> cls3;
        Field field2;
        String str4;
        JSONField jSONField2;
        int i4;
        String str5;
        String str6;
        int i5;
        int i6;
        int i7;
        StringBuilder sb;
        char charAt;
        String[] strArr;
        JSONField jSONField3;
        int i8;
        int i9;
        int i10;
        String[] lookupParameterNames;
        JSONField jSONField4;
        int i11;
        int i12;
        int i13;
        String str7;
        String str8;
        JSONField jSONField5;
        int i14;
        int i15;
        int i16;
        Field field3;
        String str9;
        ArrayList arrayList3;
        Field field4;
        PropertyNamingStrategy naming;
        Class<?> cls4 = cls;
        boolean z4 = z3;
        Class<?> cls5 = Object.class;
        JSONType jSONType2 = (JSONType) TypeUtils.getAnnotation(cls4, JSONType.class);
        PropertyNamingStrategy propertyNamingStrategy3 = (jSONType2 == null || (naming = jSONType2.naming()) == null || naming == PropertyNamingStrategy.CamelCase) ? propertyNamingStrategy : naming;
        Class<?> builderClass = getBuilderClass(cls4, jSONType2);
        Field[] declaredFields = cls.getDeclaredFields();
        Method[] methods = cls.getMethods();
        Map<TypeVariable, Type> buildGenericInfo = buildGenericInfo(cls);
        boolean isKotlin = TypeUtils.isKotlin(cls);
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        if (isKotlin && declaredConstructors.length != 1) {
            constructor = null;
        } else if (builderClass == null) {
            constructor = getDefaultConstructor(cls4, declaredConstructors);
        } else {
            constructor = getDefaultConstructor(builderClass, builderClass.getDeclaredConstructors());
        }
        Method method = null;
        Method method2 = null;
        ArrayList arrayList4 = new ArrayList();
        if (z) {
            for (Class<?> cls6 = cls4; cls6 != null; cls6 = cls6.getSuperclass()) {
                computeFields(cls4, type, propertyNamingStrategy3, arrayList4, cls6.getDeclaredFields());
            }
            if (constructor != null) {
                TypeUtils.setAccessible(constructor);
            }
            return new JavaBeanInfo(cls, builderClass, constructor, null, null, null, jSONType2, arrayList4);
        }
        boolean z5 = cls.isInterface() || Modifier.isAbstract(cls.getModifiers());
        if (!(constructor == null && builderClass == null) && !z5) {
            methods = methods;
            declaredFields = declaredFields;
            propertyNamingStrategy3 = propertyNamingStrategy3;
            cls5 = cls5;
            arrayList4 = arrayList4;
            constructor2 = null;
        } else {
            constructor2 = getCreatorConstructor(declaredConstructors);
            if (constructor2 == null || z5) {
                methods = methods;
                propertyNamingStrategy3 = propertyNamingStrategy3;
                cls5 = cls5;
                arrayList4 = arrayList4;
                declaredFields = declaredFields;
                method2 = getFactoryMethod(cls4, methods, z4);
                if (method2 != null) {
                    TypeUtils.setAccessible(method2);
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    if (parameterTypes.length > 0) {
                        Annotation[][] parameterAnnotations = TypeUtils.getParameterAnnotations(method2);
                        String[] strArr2 = null;
                        int i17 = 0;
                        while (i17 < parameterTypes.length) {
                            Annotation[] annotationArr = parameterAnnotations[i17];
                            int length = annotationArr.length;
                            int i18 = 0;
                            while (true) {
                                if (i18 >= length) {
                                    jSONField4 = null;
                                    break;
                                }
                                Annotation annotation = annotationArr[i18];
                                if (annotation instanceof JSONField) {
                                    jSONField4 = (JSONField) annotation;
                                    break;
                                }
                                i18++;
                            }
                            if (jSONField4 != null || (z4 && TypeUtils.isJacksonCreator(method2))) {
                                if (jSONField4 != null) {
                                    str7 = jSONField4.name();
                                    int ordinal = jSONField4.ordinal();
                                    i12 = SerializerFeature.m21450of(jSONField4.serialzeFeatures());
                                    i11 = Feature.m21451of(jSONField4.parseFeatures());
                                    i13 = ordinal;
                                } else {
                                    str7 = null;
                                    i13 = 0;
                                    i12 = 0;
                                    i11 = 0;
                                }
                                if (str7 == null || str7.length() == 0) {
                                    if (strArr2 == null) {
                                        strArr2 = ASMUtils.lookupParameterNames(method2);
                                    }
                                    str8 = strArr2[i17];
                                    strArr2 = strArr2;
                                } else {
                                    strArr2 = strArr2;
                                    str8 = str7;
                                }
                                add(arrayList4, new FieldInfo(str8, cls, parameterTypes[i17], method2.getGenericParameterTypes()[i17], TypeUtils.getField(cls4, str8, declaredFields), i13, i12, i11));
                                i17++;
                                z4 = z3;
                                parameterTypes = parameterTypes;
                            } else {
                                throw new JSONException("illegal json creator");
                            }
                        }
                        return new JavaBeanInfo(cls, builderClass, null, null, method2, null, jSONType2, arrayList4);
                    }
                } else if (!z5) {
                    String name = cls.getName();
                    if (!isKotlin || declaredConstructors.length <= 0) {
                        int length2 = declaredConstructors.length;
                        String[] strArr3 = null;
                        int i19 = 0;
                        while (true) {
                            if (i19 >= length2) {
                                cls5 = cls5;
                                strArr = strArr3;
                                break;
                            }
                            Constructor<?> constructor3 = declaredConstructors[i19];
                            Class<?>[] parameterTypes2 = constructor3.getParameterTypes();
                            if (name.equals("org.springframework.security.web.authentication.WebAuthenticationDetails")) {
                                if (parameterTypes2.length == 2 && parameterTypes2[0] == String.class && parameterTypes2[1] == String.class) {
                                    constructor3.setAccessible(true);
                                    strArr = ASMUtils.lookupParameterNames(constructor3);
                                    constructor2 = constructor3;
                                    break;
                                }
                            } else {
                                if (name.equals("org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken")) {
                                    if (parameterTypes2.length == 3) {
                                        cls5 = cls5;
                                        if (parameterTypes2[0] == cls5 && parameterTypes2[1] == cls5) {
                                            if (parameterTypes2[2] == Collection.class) {
                                                constructor3.setAccessible(true);
                                                strArr = new String[]{"principal", "credentials", "authorities"};
                                                constructor2 = constructor3;
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    cls5 = cls5;
                                    if (name.equals("org.springframework.security.core.authority.SimpleGrantedAuthority")) {
                                        if (parameterTypes2.length == 1) {
                                            if (parameterTypes2[0] == String.class) {
                                                strArr = new String[]{"authority"};
                                                constructor2 = constructor3;
                                                break;
                                            }
                                        }
                                    } else if (((constructor3.getModifiers() & 1) != 0) && (lookupParameterNames = ASMUtils.lookupParameterNames(constructor3)) != null && lookupParameterNames.length != 0 && (constructor2 == null || strArr3 == null || lookupParameterNames.length > strArr3.length)) {
                                        constructor2 = constructor3;
                                        strArr3 = lookupParameterNames;
                                    }
                                    i19++;
                                }
                                i19++;
                            }
                            cls5 = cls5;
                            i19++;
                        }
                        Class<?>[] parameterTypes3 = strArr == null ? constructor2.getParameterTypes() : null;
                        if (strArr == null && parameterTypes3.length == strArr.length) {
                            Annotation[][] parameterAnnotations2 = TypeUtils.getParameterAnnotations(constructor2);
                            int i20 = 0;
                            while (i20 < parameterTypes3.length) {
                                Annotation[] annotationArr2 = parameterAnnotations2[i20];
                                String str10 = strArr[i20];
                                int length3 = annotationArr2.length;
                                int i21 = 0;
                                while (true) {
                                    if (i21 >= length3) {
                                        jSONField3 = null;
                                        break;
                                    }
                                    Annotation annotation2 = annotationArr2[i21];
                                    if (annotation2 instanceof JSONField) {
                                        jSONField3 = (JSONField) annotation2;
                                        break;
                                    }
                                    i21++;
                                    annotationArr2 = annotationArr2;
                                }
                                Class<?> cls7 = parameterTypes3[i20];
                                Type type2 = constructor2.getGenericParameterTypes()[i20];
                                Field field5 = TypeUtils.getField(cls4, str10, declaredFields);
                                if (field5 != null && jSONField3 == null) {
                                    jSONField3 = (JSONField) TypeUtils.getAnnotation(field5, JSONField.class);
                                }
                                if (jSONField3 != null) {
                                    str10 = jSONField3.name();
                                    if (str10.length() == 0) {
                                        str10 = str10;
                                    }
                                    int ordinal2 = jSONField3.ordinal();
                                    i9 = SerializerFeature.m21450of(jSONField3.serialzeFeatures());
                                    i8 = Feature.m21451of(jSONField3.parseFeatures());
                                    i10 = ordinal2;
                                } else if (!"org.springframework.security.core.userdetails.User".equals(name) || !"password".equals(str10)) {
                                    i10 = 0;
                                    i9 = 0;
                                    i8 = 0;
                                } else {
                                    i8 = Feature.InitStringFieldAsEmpty.mask;
                                    i10 = 0;
                                    i9 = 0;
                                }
                                add(arrayList4, new FieldInfo(str10, cls, cls7, type2, field5, i10, i9, i8));
                                i20++;
                                cls5 = cls5;
                                strArr = strArr;
                                declaredFields = declaredFields;
                                parameterTypes3 = parameterTypes3;
                            }
                            cls5 = cls5;
                            declaredFields = declaredFields;
                            if (!isKotlin && !cls.getName().equals("javax.servlet.http.Cookie")) {
                                return new JavaBeanInfo(cls, builderClass, null, constructor2, null, null, jSONType2, arrayList4);
                            }
                        } else {
                            throw new JSONException("default constructor not found. " + cls4);
                        }
                    } else {
                        String[] koltinConstructorParameters = TypeUtils.getKoltinConstructorParameters(cls);
                        Constructor<?> kotlinConstructor = TypeUtils.getKotlinConstructor(declaredConstructors, koltinConstructorParameters);
                        TypeUtils.setAccessible(kotlinConstructor);
                        constructor2 = kotlinConstructor;
                        strArr = koltinConstructorParameters;
                    }
                    if (strArr == null) {
                    }
                    if (strArr == null) {
                    }
                    throw new JSONException("default constructor not found. " + cls4);
                }
            } else {
                TypeUtils.setAccessible(constructor2);
                Class<?>[] parameterTypes4 = constructor2.getParameterTypes();
                if (parameterTypes4.length > 0) {
                    Annotation[][] parameterAnnotations3 = TypeUtils.getParameterAnnotations(constructor2);
                    String[] strArr4 = null;
                    int i22 = 0;
                    while (i22 < parameterTypes4.length && i22 < parameterAnnotations3.length) {
                        Annotation[] annotationArr3 = parameterAnnotations3[i22];
                        int length4 = annotationArr3.length;
                        int i23 = 0;
                        while (true) {
                            if (i23 >= length4) {
                                parameterAnnotations3 = parameterAnnotations3;
                                jSONField5 = null;
                                break;
                            }
                            Annotation annotation3 = annotationArr3[i23];
                            parameterAnnotations3 = parameterAnnotations3;
                            if (annotation3 instanceof JSONField) {
                                jSONField5 = (JSONField) annotation3;
                                break;
                            }
                            i23++;
                            parameterAnnotations3 = parameterAnnotations3;
                        }
                        Class<?> cls8 = parameterTypes4[i22];
                        Type type3 = constructor2.getGenericParameterTypes()[i22];
                        if (jSONField5 != null) {
                            field3 = TypeUtils.getField(cls4, jSONField5.name(), declaredFields);
                            i16 = jSONField5.ordinal();
                            i15 = SerializerFeature.m21450of(jSONField5.serialzeFeatures());
                            i14 = Feature.m21451of(jSONField5.parseFeatures());
                            str9 = jSONField5.name();
                        } else {
                            str9 = null;
                            field3 = null;
                            i16 = 0;
                            i15 = 0;
                            i14 = 0;
                        }
                        if (str9 == null || str9.length() == 0) {
                            if (strArr4 == null) {
                                strArr4 = ASMUtils.lookupParameterNames(constructor2);
                            }
                            str9 = strArr4[i22];
                        }
                        if (field3 == null) {
                            if (strArr4 == null) {
                                if (isKotlin) {
                                    strArr4 = TypeUtils.getKoltinConstructorParameters(cls);
                                } else {
                                    strArr4 = ASMUtils.lookupParameterNames(constructor2);
                                }
                            }
                            field4 = field3;
                            arrayList3 = arrayList4;
                            if (strArr4.length > i22) {
                                field4 = TypeUtils.getField(cls4, strArr4[i22], declaredFields);
                                strArr4 = strArr4;
                                add(arrayList3, new FieldInfo(str9, cls, cls8, type3, field4, i16, i15, i14));
                                i22++;
                                parameterTypes4 = parameterTypes4;
                                arrayList4 = arrayList3;
                                methods = methods;
                                declaredFields = declaredFields;
                                cls5 = cls5;
                                propertyNamingStrategy3 = propertyNamingStrategy3;
                            } else {
                                strArr4 = strArr4;
                            }
                        } else {
                            field4 = field3;
                            arrayList3 = arrayList4;
                        }
                        add(arrayList3, new FieldInfo(str9, cls, cls8, type3, field4, i16, i15, i14));
                        i22++;
                        parameterTypes4 = parameterTypes4;
                        arrayList4 = arrayList3;
                        methods = methods;
                        declaredFields = declaredFields;
                        cls5 = cls5;
                        propertyNamingStrategy3 = propertyNamingStrategy3;
                    }
                }
            }
        }
        if (constructor != null) {
            TypeUtils.setAccessible(constructor);
        }
        String str11 = "set";
        if (builderClass != null) {
            JSONPOJOBuilder jSONPOJOBuilder = (JSONPOJOBuilder) TypeUtils.getAnnotation(builderClass, JSONPOJOBuilder.class);
            String withPrefix = jSONPOJOBuilder != null ? jSONPOJOBuilder.withPrefix() : null;
            if (withPrefix == null) {
                withPrefix = "with";
            }
            Method[] methods2 = builderClass.getMethods();
            int length5 = methods2.length;
            for (int i24 = 0; i24 < length5; i24 = i4 + 1) {
                Method method3 = methods2[i24];
                if (!Modifier.isStatic(method3.getModifiers()) && method3.getReturnType().equals(builderClass)) {
                    JSONField jSONField6 = (JSONField) TypeUtils.getAnnotation(method3, JSONField.class);
                    if (jSONField6 == null) {
                        jSONField6 = TypeUtils.getSuperMethodAnnotation(cls4, method3);
                    }
                    if (jSONField6 == null) {
                        propertyNamingStrategy3 = propertyNamingStrategy3;
                        i4 = i24;
                        length5 = length5;
                        methods2 = methods2;
                        str5 = withPrefix;
                        str6 = str11;
                        builderClass = builderClass;
                        jSONType2 = jSONType2;
                        arrayList4 = arrayList4;
                        i7 = 0;
                        i6 = 0;
                        i5 = 0;
                    } else if (jSONField6.deserialize()) {
                        int ordinal3 = jSONField6.ordinal();
                        int of = SerializerFeature.m21450of(jSONField6.serialzeFeatures());
                        int of2 = Feature.m21451of(jSONField6.parseFeatures());
                        if (jSONField6.name().length() != 0) {
                            i4 = i24;
                            length5 = length5;
                            methods2 = methods2;
                            str11 = str11;
                            builderClass = builderClass;
                            propertyNamingStrategy3 = propertyNamingStrategy3;
                            jSONType2 = jSONType2;
                            arrayList4 = arrayList4;
                            add(arrayList4, new FieldInfo(jSONField6.name(), method3, null, cls, type, ordinal3, of, of2, jSONField6, null, null, buildGenericInfo));
                            withPrefix = withPrefix;
                        } else {
                            propertyNamingStrategy3 = propertyNamingStrategy3;
                            i4 = i24;
                            length5 = length5;
                            methods2 = methods2;
                            str5 = withPrefix;
                            str6 = str11;
                            builderClass = builderClass;
                            jSONType2 = jSONType2;
                            arrayList4 = arrayList4;
                            i7 = ordinal3;
                            i6 = of;
                            i5 = of2;
                        }
                    }
                    String name2 = method3.getName();
                    if (name2.startsWith(str6) && name2.length() > 3) {
                        sb = new StringBuilder(name2.substring(3));
                        withPrefix = str5;
                        charAt = sb.charAt(0);
                        if (withPrefix.length() != 0 || Character.isUpperCase(charAt)) {
                            sb.setCharAt(0, Character.toLowerCase(charAt));
                            withPrefix = withPrefix;
                            str11 = str6;
                            arrayList4 = arrayList4;
                            add(arrayList4, new FieldInfo(sb.toString(), method3, null, cls, type, i7, i6, i5, jSONField6, null, null, buildGenericInfo));
                        }
                        str11 = str6;
                    }
                    if (str5.length() == 0) {
                        sb = new StringBuilder(name2);
                        withPrefix = str5;
                        charAt = sb.charAt(0);
                        if (withPrefix.length() != 0) {
                        }
                        sb.setCharAt(0, Character.toLowerCase(charAt));
                        withPrefix = withPrefix;
                        str11 = str6;
                        arrayList4 = arrayList4;
                        add(arrayList4, new FieldInfo(sb.toString(), method3, null, cls, type, i7, i6, i5, jSONField6, null, null, buildGenericInfo));
                    } else {
                        withPrefix = str5;
                        if (name2.startsWith(withPrefix) && name2.length() > withPrefix.length()) {
                            sb = new StringBuilder(name2.substring(withPrefix.length()));
                            charAt = sb.charAt(0);
                            if (withPrefix.length() != 0) {
                            }
                            sb.setCharAt(0, Character.toLowerCase(charAt));
                            withPrefix = withPrefix;
                            str11 = str6;
                            arrayList4 = arrayList4;
                            add(arrayList4, new FieldInfo(sb.toString(), method3, null, cls, type, i7, i6, i5, jSONField6, null, null, buildGenericInfo));
                        }
                        str11 = str6;
                    }
                }
                propertyNamingStrategy3 = propertyNamingStrategy3;
                i4 = i24;
                length5 = length5;
                methods2 = methods2;
                withPrefix = withPrefix;
                str11 = str11;
                builderClass = builderClass;
                arrayList4 = arrayList4;
                jSONType2 = jSONType2;
            }
            propertyNamingStrategy2 = propertyNamingStrategy3;
            str = str11;
            arrayList = arrayList4;
            jSONType = jSONType2;
            cls2 = builderClass;
            if (cls2 != null) {
                JSONPOJOBuilder jSONPOJOBuilder2 = (JSONPOJOBuilder) TypeUtils.getAnnotation(cls2, JSONPOJOBuilder.class);
                String buildMethod = jSONPOJOBuilder2 != null ? jSONPOJOBuilder2.buildMethod() : null;
                if (buildMethod == null || buildMethod.length() == 0) {
                    buildMethod = "build";
                }
                try {
                    method = cls2.getMethod(buildMethod, new Class[0]);
                } catch (NoSuchMethodException | SecurityException unused) {
                }
                if (method == null) {
                    try {
                        method = cls2.getMethod("create", new Class[0]);
                    } catch (NoSuchMethodException | SecurityException unused2) {
                    }
                }
                if (method != null) {
                    TypeUtils.setAccessible(method);
                } else {
                    throw new JSONException("buildMethod not found.");
                }
            }
        } else {
            propertyNamingStrategy2 = propertyNamingStrategy3;
            str = str11;
            arrayList = arrayList4;
            jSONType = jSONType2;
            cls2 = builderClass;
        }
        int length6 = methods.length;
        int i25 = 0;
        while (true) {
            str2 = "get";
            i = 4;
            if (i25 >= length6) {
                break;
            }
            Method method4 = methods[i25];
            int i26 = 0;
            int i27 = 0;
            int i28 = 0;
            String name3 = method4.getName();
            if (!Modifier.isStatic(method4.getModifiers())) {
                Class<?> returnType = method4.getReturnType();
                if (returnType.equals(Void.TYPE) || returnType.equals(method4.getDeclaringClass())) {
                    if (method4.getDeclaringClass() != cls5) {
                        Class<?>[] parameterTypes5 = method4.getParameterTypes();
                        if (parameterTypes5.length != 0 && parameterTypes5.length <= 2) {
                            JSONField jSONField7 = (JSONField) TypeUtils.getAnnotation(method4, JSONField.class);
                            if (jSONField7 != null && parameterTypes5.length == 2 && parameterTypes5[0] == String.class && parameterTypes5[1] == cls5) {
                                cls5 = cls5;
                                i3 = i25;
                                length6 = length6;
                                cls2 = cls2;
                                add(arrayList, new FieldInfo("", method4, null, cls, type, 0, 0, 0, jSONField7, null, null, buildGenericInfo));
                            } else {
                                cls5 = cls5;
                                i3 = i25;
                                length6 = length6;
                                cls2 = cls2;
                                if (parameterTypes5.length == 1) {
                                    if (jSONField7 == null) {
                                        jSONField7 = TypeUtils.getSuperMethodAnnotation(cls4, method4);
                                    }
                                    if (jSONField7 != null || name3.length() >= 4) {
                                        if (jSONField7 != null) {
                                            if (jSONField7.deserialize()) {
                                                i26 = jSONField7.ordinal();
                                                i27 = SerializerFeature.m21450of(jSONField7.serialzeFeatures());
                                                int of3 = Feature.m21451of(jSONField7.parseFeatures());
                                                if (jSONField7.name().length() != 0) {
                                                    add(arrayList, new FieldInfo(jSONField7.name(), method4, null, cls, type, i26, i27, of3, jSONField7, null, null, buildGenericInfo));
                                                } else {
                                                    i28 = of3;
                                                }
                                            }
                                        }
                                        if ((jSONField7 != null || name3.startsWith(str)) && cls2 == null) {
                                            char charAt2 = name3.charAt(3);
                                            if (isKotlin) {
                                                arrayList2 = new ArrayList();
                                                for (int i29 = 0; i29 < methods.length; i29++) {
                                                    if (methods[i29].getName().startsWith(str2)) {
                                                        arrayList2.add(methods[i29].getName());
                                                    }
                                                }
                                            } else {
                                                arrayList2 = null;
                                            }
                                            if (Character.isUpperCase(charAt2) || charAt2 > 512) {
                                                cls3 = cls;
                                                declaredFields = declaredFields;
                                                if (isKotlin) {
                                                    str4 = TypeUtils.getPropertyNameByMethodName(ReflectionUtils.f20447a + name3.substring(1));
                                                } else if (TypeUtils.compatibleWithJavaBean) {
                                                    str4 = TypeUtils.decapitalize(name3.substring(3));
                                                } else {
                                                    str4 = TypeUtils.getPropertyNameByMethodName(name3);
                                                }
                                            } else {
                                                if (charAt2 != '_') {
                                                    cls3 = cls;
                                                    declaredFields = declaredFields;
                                                    if (charAt2 == 'f') {
                                                        str4 = name3.substring(3);
                                                    } else if (name3.length() < 5 || !Character.isUpperCase(name3.charAt(4))) {
                                                        str4 = name3.substring(3);
                                                        field2 = TypeUtils.getField(cls3, str4, declaredFields);
                                                    } else {
                                                        str4 = TypeUtils.decapitalize(name3.substring(3));
                                                    }
                                                } else if (isKotlin) {
                                                    str4 = arrayList2.contains(ReflectionUtils.f20447a + name3.substring(1)) ? name3.substring(3) : "is" + name3.substring(3);
                                                    cls3 = cls;
                                                    declaredFields = declaredFields;
                                                    field2 = TypeUtils.getField(cls3, str4, declaredFields);
                                                } else {
                                                    cls3 = cls;
                                                    declaredFields = declaredFields;
                                                    String substring = name3.substring(4);
                                                    field2 = TypeUtils.getField(cls3, substring, declaredFields);
                                                    if (field2 != null || (field2 = TypeUtils.getField(cls3, (str4 = name3.substring(3)), declaredFields)) == null) {
                                                        str4 = substring;
                                                    }
                                                }
                                                if (field2 == null) {
                                                    field2 = TypeUtils.getField(cls3, str4, declaredFields);
                                                }
                                                if (field2 == null && parameterTypes5[0] == Boolean.TYPE) {
                                                    field2 = TypeUtils.getField(cls3, "is" + Character.toUpperCase(str4.charAt(0)) + str4.substring(1), declaredFields);
                                                }
                                                if (field2 == null) {
                                                    JSONField jSONField8 = (JSONField) TypeUtils.getAnnotation(field2, JSONField.class);
                                                    if (jSONField8 != null) {
                                                        if (jSONField8.deserialize()) {
                                                            i26 = jSONField8.ordinal();
                                                            i27 = SerializerFeature.m21450of(jSONField8.serialzeFeatures());
                                                            i28 = Feature.m21451of(jSONField8.parseFeatures());
                                                            if (jSONField8.name().length() != 0) {
                                                                declaredFields = declaredFields;
                                                                str = str;
                                                                methods = methods;
                                                                add(arrayList, new FieldInfo(jSONField8.name(), method4, field2, cls, type, i26, i27, i28, jSONField7, jSONField8, null, buildGenericInfo));
                                                                propertyNamingStrategy2 = propertyNamingStrategy2;
                                                                i25 = i3 + 1;
                                                                cls4 = cls;
                                                            } else {
                                                                declaredFields = declaredFields;
                                                                str = str;
                                                                methods = methods;
                                                                jSONField2 = jSONField8;
                                                                if (propertyNamingStrategy2 != null) {
                                                                    str4 = propertyNamingStrategy2.translate(str4);
                                                                }
                                                                propertyNamingStrategy2 = propertyNamingStrategy2;
                                                                add(arrayList, new FieldInfo(str4, method4, field2, cls, type, i26, i27, i28, jSONField7, jSONField2, null, buildGenericInfo));
                                                                i25 = i3 + 1;
                                                                cls4 = cls;
                                                            }
                                                        }
                                                        str = str;
                                                        methods = methods;
                                                        propertyNamingStrategy2 = propertyNamingStrategy2;
                                                        i25 = i3 + 1;
                                                        cls4 = cls;
                                                    } else {
                                                        declaredFields = declaredFields;
                                                        str = str;
                                                        methods = methods;
                                                        jSONField2 = jSONField8;
                                                    }
                                                } else {
                                                    declaredFields = declaredFields;
                                                    str = str;
                                                    methods = methods;
                                                    jSONField2 = null;
                                                }
                                                if (propertyNamingStrategy2 != null) {
                                                }
                                                propertyNamingStrategy2 = propertyNamingStrategy2;
                                                add(arrayList, new FieldInfo(str4, method4, field2, cls, type, i26, i27, i28, jSONField7, jSONField2, null, buildGenericInfo));
                                                i25 = i3 + 1;
                                                cls4 = cls;
                                            }
                                            field2 = null;
                                            if (field2 == null) {
                                            }
                                            if (field2 == null) {
                                                field2 = TypeUtils.getField(cls3, "is" + Character.toUpperCase(str4.charAt(0)) + str4.substring(1), declaredFields);
                                            }
                                            if (field2 == null) {
                                            }
                                            if (propertyNamingStrategy2 != null) {
                                            }
                                            propertyNamingStrategy2 = propertyNamingStrategy2;
                                            add(arrayList, new FieldInfo(str4, method4, field2, cls, type, i26, i27, i28, jSONField7, jSONField2, null, buildGenericInfo));
                                            i25 = i3 + 1;
                                            cls4 = cls;
                                        } else {
                                            str = str;
                                        }
                                    }
                                }
                            }
                            methods = methods;
                            declaredFields = declaredFields;
                            propertyNamingStrategy2 = propertyNamingStrategy2;
                            i25 = i3 + 1;
                            cls4 = cls;
                        }
                    }
                    cls5 = cls5;
                    i3 = i25;
                    length6 = length6;
                    cls2 = cls2;
                    methods = methods;
                    declaredFields = declaredFields;
                    propertyNamingStrategy2 = propertyNamingStrategy2;
                    i25 = i3 + 1;
                    cls4 = cls;
                }
            }
            i3 = i25;
            length6 = length6;
            cls2 = cls2;
            methods = methods;
            cls5 = cls5;
            declaredFields = declaredFields;
            propertyNamingStrategy2 = propertyNamingStrategy2;
            i25 = i3 + 1;
            cls4 = cls;
        }
        Field[] fieldArr = declaredFields;
        PropertyNamingStrategy propertyNamingStrategy4 = propertyNamingStrategy2;
        boolean z6 = true;
        Class<?> cls9 = cls;
        computeFields(cls9, type, propertyNamingStrategy4, arrayList, cls.getFields());
        Method[] methods3 = cls.getMethods();
        int length7 = methods3.length;
        int i30 = 0;
        while (i30 < length7) {
            Method method5 = methods3[i30];
            String name4 = method5.getName();
            if (name4.length() >= i && !Modifier.isStatic(method5.getModifiers()) && cls2 == null && name4.startsWith(str2) && Character.isUpperCase(name4.charAt(3)) && method5.getParameterTypes().length == 0 && ((Collection.class.isAssignableFrom(method5.getReturnType()) || Map.class.isAssignableFrom(method5.getReturnType()) || AtomicBoolean.class == method5.getReturnType() || AtomicInteger.class == method5.getReturnType() || AtomicLong.class == method5.getReturnType()) && ((jSONField = (JSONField) TypeUtils.getAnnotation(method5, JSONField.class)) == null || !jSONField.deserialize()))) {
                if (jSONField == null || jSONField.name().length() <= 0) {
                    str3 = TypeUtils.getPropertyNameByMethodName(name4);
                    fieldArr = fieldArr;
                    Field field6 = TypeUtils.getField(cls9, str3, fieldArr);
                    if (field6 != null) {
                        JSONField jSONField9 = (JSONField) TypeUtils.getAnnotation(field6, JSONField.class);
                        if (jSONField9 == null || jSONField9.deserialize()) {
                            if (Collection.class.isAssignableFrom(method5.getReturnType()) || Map.class.isAssignableFrom(method5.getReturnType())) {
                                field = field6;
                            }
                        }
                        i2 = i30;
                        str2 = str2;
                        length7 = length7;
                        methods3 = methods3;
                        propertyNamingStrategy4 = propertyNamingStrategy4;
                    }
                    field = null;
                } else {
                    str3 = jSONField.name();
                    field = null;
                    fieldArr = fieldArr;
                }
                if (propertyNamingStrategy4 != null) {
                    str3 = propertyNamingStrategy4.translate(str3);
                }
                if (getField(arrayList, str3) == null) {
                    fieldArr = fieldArr;
                    i2 = i30;
                    str2 = str2;
                    length7 = length7;
                    methods3 = methods3;
                    propertyNamingStrategy4 = propertyNamingStrategy4;
                    add(arrayList, new FieldInfo(str3, method5, field, cls, type, 0, 0, 0, jSONField, null, null, buildGenericInfo));
                    i30 = i2 + 1;
                    i = 4;
                    cls9 = cls;
                }
                i2 = i30;
                str2 = str2;
                length7 = length7;
                methods3 = methods3;
                propertyNamingStrategy4 = propertyNamingStrategy4;
            } else {
                i2 = i30;
                str2 = str2;
                length7 = length7;
                methods3 = methods3;
                propertyNamingStrategy4 = propertyNamingStrategy4;
                fieldArr = fieldArr;
            }
            i30 = i2 + 1;
            i = 4;
            cls9 = cls;
        }
        if (arrayList.size() == 0) {
            if (!TypeUtils.isXmlField(cls)) {
                z6 = z;
            }
            if (z6) {
                for (Class<?> cls10 = cls; cls10 != null; cls10 = cls10.getSuperclass()) {
                    computeFields(cls, type, propertyNamingStrategy4, arrayList, fieldArr);
                }
            }
        }
        return new JavaBeanInfo(cls, cls2, constructor, constructor2, method2, method, jSONType, arrayList);
    }
}
