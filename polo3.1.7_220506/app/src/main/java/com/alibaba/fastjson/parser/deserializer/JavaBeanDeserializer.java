package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.JSONLexerBase;
import com.alibaba.fastjson.parser.JSONToken;
import com.alibaba.fastjson.parser.ParseContext;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.JavaBeanInfo;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes.dex */
public class JavaBeanDeserializer implements ObjectDeserializer {
    public final Map<String, FieldDeserializer> alterNameFieldDeserializers;
    public final ParserConfig.AutoTypeCheckHandler autoTypeCheckHandler;
    public final JavaBeanInfo beanInfo;
    public final Class<?> clazz;
    public ConcurrentMap<String, Object> extraFieldDeserializers;
    public Map<String, FieldDeserializer> fieldDeserializerMap;
    public final FieldDeserializer[] fieldDeserializers;
    public transient long[] hashArray;
    public transient short[] hashArrayMapping;
    public transient long[] smartMatchHashArray;
    public transient short[] smartMatchHashArrayMapping;
    public final FieldDeserializer[] sortedFieldDeserializers;

    public JavaBeanDeserializer(ParserConfig parserConfig, Class<?> cls) {
        this(parserConfig, cls, cls);
    }

    private Object createFactoryInstance(ParserConfig parserConfig, Object obj) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        return this.beanInfo.factoryMethod.invoke(null, obj);
    }

    public static JavaBeanDeserializer getSeeAlso(ParserConfig parserConfig, JavaBeanInfo javaBeanInfo, String str) {
        JSONType jSONType = javaBeanInfo.jsonType;
        if (jSONType == null) {
            return null;
        }
        for (Class<?> cls : jSONType.seeAlso()) {
            ObjectDeserializer deserializer = parserConfig.getDeserializer(cls);
            if (deserializer instanceof JavaBeanDeserializer) {
                JavaBeanDeserializer javaBeanDeserializer = (JavaBeanDeserializer) deserializer;
                JavaBeanInfo javaBeanInfo2 = javaBeanDeserializer.beanInfo;
                if (javaBeanInfo2.typeName.equals(str)) {
                    return javaBeanDeserializer;
                }
                JavaBeanDeserializer seeAlso = getSeeAlso(parserConfig, javaBeanInfo2, str);
                if (seeAlso != null) {
                    return seeAlso;
                }
            }
        }
        return null;
    }

    public static boolean isSetFlag(int i, int[] iArr) {
        if (iArr == null) {
            return false;
        }
        int i2 = i / 32;
        int i3 = i % 32;
        if (i2 < iArr.length) {
            if (((1 << i3) & iArr[i2]) != 0) {
                return true;
            }
        }
        return false;
    }

    public static void parseArray(Collection collection, ObjectDeserializer objectDeserializer, DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        JSONLexerBase jSONLexerBase = (JSONLexerBase) defaultJSONParser.lexer;
        int i = jSONLexerBase.token();
        if (i == 8) {
            jSONLexerBase.nextToken(16);
            jSONLexerBase.token();
            return;
        }
        if (i != 14) {
            defaultJSONParser.throwException(i);
        }
        if (jSONLexerBase.getCurrent() == '[') {
            jSONLexerBase.next();
            jSONLexerBase.setToken(14);
        } else {
            jSONLexerBase.nextToken(14);
        }
        if (jSONLexerBase.token() == 15) {
            jSONLexerBase.nextToken();
            return;
        }
        int i2 = 0;
        while (true) {
            collection.add(objectDeserializer.deserialze(defaultJSONParser, type, Integer.valueOf(i2)));
            i2++;
            if (jSONLexerBase.token() != 16) {
                break;
            } else if (jSONLexerBase.getCurrent() == '[') {
                jSONLexerBase.next();
                jSONLexerBase.setToken(14);
            } else {
                jSONLexerBase.nextToken(14);
            }
        }
        int i3 = jSONLexerBase.token();
        if (i3 != 15) {
            defaultJSONParser.throwException(i3);
        }
        if (jSONLexerBase.getCurrent() == ',') {
            jSONLexerBase.next();
            jSONLexerBase.setToken(16);
            return;
        }
        jSONLexerBase.nextToken(16);
    }

    public void check(JSONLexer jSONLexer, int i) {
        if (jSONLexer.token() != i) {
            throw new JSONException("syntax error");
        }
    }

    public Object createInstance(DefaultJSONParser defaultJSONParser, Type type) {
        Object obj;
        FieldInfo[] fieldInfoArr;
        ParseContext parseContext;
        if ((type instanceof Class) && this.clazz.isInterface()) {
            return Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{(Class) type}, new JSONObject());
        }
        JavaBeanInfo javaBeanInfo = this.beanInfo;
        Object obj2 = null;
        if (javaBeanInfo.defaultConstructor == null && javaBeanInfo.factoryMethod == null) {
            return null;
        }
        JavaBeanInfo javaBeanInfo2 = this.beanInfo;
        if (javaBeanInfo2.factoryMethod != null && javaBeanInfo2.defaultConstructorParameterSize > 0) {
            return null;
        }
        try {
            Constructor<?> constructor = this.beanInfo.defaultConstructor;
            if (this.beanInfo.defaultConstructorParameterSize != 0) {
                ParseContext context = defaultJSONParser.getContext();
                if (context == null || context.object == null) {
                    throw new JSONException("can't create non-static inner class instance.");
                } else if (type instanceof Class) {
                    String name = ((Class) type).getName();
                    String substring = name.substring(0, name.lastIndexOf(36));
                    obj2 = context.object;
                    String name2 = obj2.getClass().getName();
                    if (!name2.equals(substring) && (parseContext = context.parent) != null && parseContext.object != null && ("java.util.ArrayList".equals(name2) || "java.util.List".equals(name2) || "java.util.Collection".equals(name2) || "java.util.Map".equals(name2) || "java.util.HashMap".equals(name2))) {
                        if (parseContext.object.getClass().getName().equals(substring)) {
                            obj2 = parseContext.object;
                        }
                    }
                    if (obj2 == null || ((obj2 instanceof Collection) && ((Collection) obj2).isEmpty())) {
                        throw new JSONException("can't create non-static inner class instance.");
                    }
                    obj = constructor.newInstance(obj2);
                } else {
                    throw new JSONException("can't create non-static inner class instance.");
                }
            } else if (constructor != null) {
                obj = constructor.newInstance(new Object[0]);
            } else {
                obj = this.beanInfo.factoryMethod.invoke(null, new Object[0]);
            }
            if (defaultJSONParser != null && defaultJSONParser.lexer.isEnabled(Feature.InitStringFieldAsEmpty)) {
                for (FieldInfo fieldInfo : this.beanInfo.fields) {
                    if (fieldInfo.fieldClass == String.class) {
                        try {
                            fieldInfo.set(obj, "");
                        } catch (Exception e) {
                            throw new JSONException("create instance error, class " + this.clazz.getName(), e);
                        }
                    }
                }
            }
            return obj;
        } catch (JSONException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new JSONException("create instance error, class " + this.clazz.getName(), e3);
        }
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        return (T) deserialze(defaultJSONParser, type, obj, 0);
    }

    public <T> T deserialzeArrayMapping(DefaultJSONParser defaultJSONParser, Type type, Object obj, Object obj2) {
        Enum<?> r1;
        JSONLexer jSONLexer = defaultJSONParser.lexer;
        if (jSONLexer.token() == 14) {
            String scanTypeName = jSONLexer.scanTypeName(defaultJSONParser.symbolTable);
            if (scanTypeName != null) {
                ObjectDeserializer seeAlso = getSeeAlso(defaultJSONParser.getConfig(), this.beanInfo, scanTypeName);
                if (seeAlso == null) {
                    seeAlso = defaultJSONParser.getConfig().getDeserializer(defaultJSONParser.getConfig().checkAutoType(scanTypeName, TypeUtils.getClass(type), jSONLexer.getFeatures()));
                }
                if (seeAlso instanceof JavaBeanDeserializer) {
                    return (T) ((JavaBeanDeserializer) seeAlso).deserialzeArrayMapping(defaultJSONParser, type, obj, obj2);
                }
            }
            T t = (T) createInstance(defaultJSONParser, type);
            int i = 0;
            int length = this.sortedFieldDeserializers.length;
            while (true) {
                int i2 = 16;
                if (i >= length) {
                    break;
                }
                char c = i == length + (-1) ? ']' : ',';
                FieldDeserializer fieldDeserializer = this.sortedFieldDeserializers[i];
                Class<?> cls = fieldDeserializer.fieldInfo.fieldClass;
                if (cls == Integer.TYPE) {
                    fieldDeserializer.setValue((Object) t, jSONLexer.scanInt(c));
                } else if (cls == String.class) {
                    fieldDeserializer.setValue((Object) t, jSONLexer.scanString(c));
                } else if (cls == Long.TYPE) {
                    fieldDeserializer.setValue(t, jSONLexer.scanLong(c));
                } else if (cls.isEnum()) {
                    char current = jSONLexer.getCurrent();
                    if (current == '\"' || current == 'n') {
                        r1 = jSONLexer.scanEnum(cls, defaultJSONParser.getSymbolTable(), c);
                    } else if (current < '0' || current > '9') {
                        r1 = scanEnum(jSONLexer, c);
                    } else {
                        r1 = ((EnumDeserializer) ((DefaultFieldDeserializer) fieldDeserializer).getFieldValueDeserilizer(defaultJSONParser.getConfig())).valueOf(jSONLexer.scanInt(c));
                    }
                    fieldDeserializer.setValue(t, r1);
                } else if (cls == Boolean.TYPE) {
                    fieldDeserializer.setValue(t, jSONLexer.scanBoolean(c));
                } else if (cls == Float.TYPE) {
                    fieldDeserializer.setValue(t, Float.valueOf(jSONLexer.scanFloat(c)));
                } else if (cls == Double.TYPE) {
                    fieldDeserializer.setValue(t, Double.valueOf(jSONLexer.scanDouble(c)));
                } else if (cls == Date.class && jSONLexer.getCurrent() == '1') {
                    fieldDeserializer.setValue(t, new Date(jSONLexer.scanLong(c)));
                } else if (cls == BigDecimal.class) {
                    fieldDeserializer.setValue(t, jSONLexer.scanDecimal(c));
                } else {
                    jSONLexer.nextToken(14);
                    FieldInfo fieldInfo = fieldDeserializer.fieldInfo;
                    fieldDeserializer.setValue(t, defaultJSONParser.parseObject(fieldInfo.fieldType, fieldInfo.name));
                    if (jSONLexer.token() == 15) {
                        break;
                    }
                    if (c == ']') {
                        i2 = 15;
                    }
                    check(jSONLexer, i2);
                }
                i++;
            }
            jSONLexer.nextToken(16);
            return t;
        }
        throw new JSONException("error");
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 12;
    }

    public FieldDeserializer getFieldDeserializer(String str) {
        return getFieldDeserializer(str, null);
    }

    public Type getFieldType(int i) {
        return this.sortedFieldDeserializers[i].fieldInfo.fieldType;
    }

    public boolean parseField(DefaultJSONParser defaultJSONParser, String str, Object obj, Type type, Map<String, Object> map) {
        return parseField(defaultJSONParser, str, obj, type, map, null);
    }

    public Object parseRest(DefaultJSONParser defaultJSONParser, Type type, Object obj, Object obj2, int i) {
        return parseRest(defaultJSONParser, type, obj, obj2, i, new int[0]);
    }

    public Enum<?> scanEnum(JSONLexer jSONLexer, char c) {
        throw new JSONException("illegal enum. " + jSONLexer.info());
    }

    public FieldDeserializer smartMatch(String str) {
        return smartMatch(str, null);
    }

    public JavaBeanDeserializer(ParserConfig parserConfig, Class<?> cls, Type type) {
        this(parserConfig, JavaBeanInfo.build(cls, type, parserConfig.propertyNamingStrategy, parserConfig.fieldBased, parserConfig.compatibleWithJavaBean, parserConfig.isJacksonCompatible()));
    }

    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj, int i) {
        return (T) deserialze(defaultJSONParser, type, obj, null, i, null);
    }

    public FieldDeserializer getFieldDeserializer(String str, int[] iArr) {
        FieldDeserializer fieldDeserializer;
        if (str == null) {
            return null;
        }
        Map<String, FieldDeserializer> map = this.fieldDeserializerMap;
        if (map != null && (fieldDeserializer = map.get(str)) != null) {
            return fieldDeserializer;
        }
        int i = 0;
        int length = this.sortedFieldDeserializers.length - 1;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            int compareTo = this.sortedFieldDeserializers[i2].fieldInfo.name.compareTo(str);
            if (compareTo < 0) {
                i = i2 + 1;
            } else if (compareTo > 0) {
                length = i2 - 1;
            } else if (isSetFlag(i2, iArr)) {
                return null;
            } else {
                return this.sortedFieldDeserializers[i2];
            }
        }
        Map<String, FieldDeserializer> map2 = this.alterNameFieldDeserializers;
        if (map2 != null) {
            return map2.get(str);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0125  */
    /* JADX WARN: Type inference failed for: r17v0, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean parseField(DefaultJSONParser defaultJSONParser, String str, Object obj, Type type, Map<String, Object> map, int[] iArr) {
        FieldDeserializer fieldDeserializer;
        ?? r17;
        JSONLexer jSONLexer;
        FieldDeserializer fieldDeserializer2;
        JSONLexer jSONLexer2 = defaultJSONParser.lexer;
        int i = Feature.DisableFieldSmartMatch.mask;
        int i2 = Feature.InitStringFieldAsEmpty.mask;
        if (jSONLexer2.isEnabled(i) || (i & this.beanInfo.parserFeatures) != 0) {
            fieldDeserializer = getFieldDeserializer(str);
        } else if (jSONLexer2.isEnabled(i2) || (this.beanInfo.parserFeatures & i2) != 0) {
            fieldDeserializer = smartMatch(str);
        } else {
            fieldDeserializer = smartMatch(str, iArr);
        }
        int i3 = Feature.SupportNonPublicField.mask;
        if (fieldDeserializer != null || (!jSONLexer2.isEnabled(i3) && (i3 & this.beanInfo.parserFeatures) == 0)) {
            fieldDeserializer2 = fieldDeserializer;
        } else {
            if (this.extraFieldDeserializers == null) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(1, 0.75f, 1);
                for (Class<?> cls = this.clazz; cls != null && cls != Object.class; cls = cls.getSuperclass()) {
                    Field[] declaredFields = cls.getDeclaredFields();
                    int length = declaredFields.length;
                    for (int i4 = 0; i4 < length; i4++) {
                        Field field = declaredFields[i4];
                        String name = field.getName();
                        if (getFieldDeserializer(name) == null) {
                            int modifiers = field.getModifiers();
                            if ((modifiers & 16) == 0 && (modifiers & 8) == 0) {
                                fieldDeserializer = fieldDeserializer;
                                JSONField jSONField = (JSONField) TypeUtils.getAnnotation(field, JSONField.class);
                                if (jSONField != null) {
                                    String name2 = jSONField.name();
                                    declaredFields = declaredFields;
                                    if (!"".equals(name2)) {
                                        name = name2;
                                    }
                                } else {
                                    declaredFields = declaredFields;
                                }
                                concurrentHashMap.put(name, field);
                            }
                        }
                        fieldDeserializer = fieldDeserializer;
                        declaredFields = declaredFields;
                    }
                }
                fieldDeserializer2 = fieldDeserializer;
                this.extraFieldDeserializers = concurrentHashMap;
            } else {
                fieldDeserializer2 = fieldDeserializer;
            }
            Object obj2 = this.extraFieldDeserializers.get(str);
            if (obj2 != null) {
                if (obj2 instanceof FieldDeserializer) {
                    fieldDeserializer2 = (FieldDeserializer) obj2;
                    jSONLexer = jSONLexer2;
                    r17 = 1;
                } else {
                    Field field2 = (Field) obj2;
                    field2.setAccessible(true);
                    r17 = 1;
                    jSONLexer = jSONLexer2;
                    fieldDeserializer2 = new DefaultFieldDeserializer(defaultJSONParser.getConfig(), this.clazz, new FieldInfo(str, field2.getDeclaringClass(), field2.getType(), field2.getGenericType(), field2, 0, 0, 0));
                    this.extraFieldDeserializers.put(str, fieldDeserializer2);
                }
                if (fieldDeserializer2 == null) {
                    int i5 = 0;
                    while (true) {
                        FieldDeserializer[] fieldDeserializerArr = this.sortedFieldDeserializers;
                        if (i5 >= fieldDeserializerArr.length) {
                            i5 = -1;
                            break;
                        } else if (fieldDeserializerArr[i5] == fieldDeserializer2) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                    if (i5 == -1 || iArr == null || !str.startsWith("_") || !isSetFlag(i5, iArr)) {
                        jSONLexer.nextTokenWithColon(fieldDeserializer2.getFastMatchToken());
                        fieldDeserializer2.parseField(defaultJSONParser, obj, type, map);
                        if (iArr != null) {
                            int i6 = i5 / 32;
                            int i7 = iArr[i6];
                            int i8 = r17 == true ? 1 : 0;
                            int i9 = r17 == true ? 1 : 0;
                            int i10 = r17 == true ? 1 : 0;
                            iArr[i6] = i7 | (i8 << (i5 % 32));
                        }
                        return r17;
                    }
                    defaultJSONParser.parseExtra(obj, str);
                    return false;
                } else if (jSONLexer.isEnabled(Feature.IgnoreNotMatch)) {
                    int i11 = 0;
                    int i12 = -1;
                    while (true) {
                        FieldDeserializer[] fieldDeserializerArr2 = this.sortedFieldDeserializers;
                        if (i11 >= fieldDeserializerArr2.length) {
                            break;
                        }
                        FieldDeserializer fieldDeserializer3 = fieldDeserializerArr2[i11];
                        FieldInfo fieldInfo = fieldDeserializer3.fieldInfo;
                        if (fieldInfo.unwrapped && (fieldDeserializer3 instanceof DefaultFieldDeserializer)) {
                            if (fieldInfo.field != null) {
                                DefaultFieldDeserializer defaultFieldDeserializer = (DefaultFieldDeserializer) fieldDeserializer3;
                                ObjectDeserializer fieldValueDeserilizer = defaultFieldDeserializer.getFieldValueDeserilizer(defaultJSONParser.getConfig());
                                if (fieldValueDeserilizer instanceof JavaBeanDeserializer) {
                                    FieldDeserializer fieldDeserializer4 = ((JavaBeanDeserializer) fieldValueDeserilizer).getFieldDeserializer(str);
                                    if (fieldDeserializer4 != null) {
                                        try {
                                            Object obj3 = fieldInfo.field.get(obj);
                                            if (obj3 == null) {
                                                obj3 = ((JavaBeanDeserializer) fieldValueDeserilizer).createInstance(defaultJSONParser, fieldInfo.fieldType);
                                                fieldDeserializer3.setValue(obj, obj3);
                                            }
                                            jSONLexer.nextTokenWithColon(defaultFieldDeserializer.getFastMatchToken());
                                            fieldDeserializer4.parseField(defaultJSONParser, obj3, type, map);
                                            i12 = i11;
                                        } catch (Exception e) {
                                            throw new JSONException("parse unwrapped field error.", e);
                                        }
                                    } else {
                                        continue;
                                    }
                                } else if (fieldValueDeserilizer instanceof MapDeserializer) {
                                    MapDeserializer mapDeserializer = (MapDeserializer) fieldValueDeserilizer;
                                    try {
                                        Map<Object, Object> map2 = (Map) fieldInfo.field.get(obj);
                                        if (map2 == null) {
                                            map2 = mapDeserializer.createMap(fieldInfo.fieldType);
                                            fieldDeserializer3.setValue(obj, map2);
                                        }
                                        jSONLexer.nextTokenWithColon();
                                        map2.put(str, defaultJSONParser.parse(str));
                                        i12 = i11;
                                    } catch (Exception e2) {
                                        throw new JSONException("parse unwrapped field error.", e2);
                                    }
                                } else {
                                    continue;
                                }
                            } else if (fieldInfo.method.getParameterTypes().length == 2) {
                                jSONLexer.nextTokenWithColon();
                                Object parse = defaultJSONParser.parse(str);
                                try {
                                    Method method = fieldInfo.method;
                                    Object[] objArr = new Object[2];
                                    objArr[0] = str;
                                    char c = r17 == true ? 1 : 0;
                                    char c2 = r17 == true ? 1 : 0;
                                    char c3 = r17 == true ? 1 : 0;
                                    objArr[c] = parse;
                                    method.invoke(obj, objArr);
                                    i12 = i11;
                                } catch (Exception e3) {
                                    throw new JSONException("parse unwrapped field error.", e3);
                                }
                            } else {
                                continue;
                            }
                        }
                        i11++;
                    }
                    if (i12 != -1) {
                        if (iArr != null) {
                            int i13 = i12 / 32;
                            iArr[i13] = iArr[i13] | (r17 << (i12 % 32));
                        }
                        return r17;
                    }
                    defaultJSONParser.parseExtra(obj, str);
                    return false;
                } else {
                    throw new JSONException("setter not found, class " + this.clazz.getName() + ", property " + str);
                }
            }
        }
        jSONLexer = jSONLexer2;
        r17 = 1;
        if (fieldDeserializer2 == null) {
        }
    }

    public Object parseRest(DefaultJSONParser defaultJSONParser, Type type, Object obj, Object obj2, int i, int[] iArr) {
        return deserialze(defaultJSONParser, type, obj, obj2, i, iArr);
    }

    public Enum scanEnum(JSONLexerBase jSONLexerBase, char[] cArr, ObjectDeserializer objectDeserializer) {
        EnumDeserializer enumDeserializer = objectDeserializer instanceof EnumDeserializer ? (EnumDeserializer) objectDeserializer : null;
        if (enumDeserializer == null) {
            jSONLexerBase.matchStat = -1;
            return null;
        }
        long scanEnumSymbol = jSONLexerBase.scanEnumSymbol(cArr);
        if (jSONLexerBase.matchStat <= 0) {
            return null;
        }
        Enum enumByHashCode = enumDeserializer.getEnumByHashCode(scanEnumSymbol);
        if (enumByHashCode == null) {
            if (scanEnumSymbol == -3750763034362895579L) {
                return null;
            }
            if (jSONLexerBase.isEnabled(Feature.ErrorOnEnumNotMatch)) {
                throw new JSONException("not match enum value, " + enumDeserializer.enumClass);
            }
        }
        return enumByHashCode;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public FieldDeserializer smartMatch(String str, int[] iArr) {
        boolean z;
        FieldDeserializer fieldDeserializer;
        if (str == null) {
            return null;
        }
        FieldDeserializer fieldDeserializer2 = getFieldDeserializer(str, iArr);
        if (fieldDeserializer2 != null) {
            return fieldDeserializer2;
        }
        int i = 0;
        if (this.smartMatchHashArray == null) {
            long[] jArr = new long[this.sortedFieldDeserializers.length];
            int i2 = 0;
            while (true) {
                FieldDeserializer[] fieldDeserializerArr = this.sortedFieldDeserializers;
                if (i2 >= fieldDeserializerArr.length) {
                    break;
                }
                jArr[i2] = fieldDeserializerArr[i2].fieldInfo.nameHashCode;
                i2++;
            }
            Arrays.sort(jArr);
            this.smartMatchHashArray = jArr;
        }
        int binarySearch = Arrays.binarySearch(this.smartMatchHashArray, TypeUtils.fnv1a_64_lower(str));
        if (binarySearch < 0) {
            binarySearch = Arrays.binarySearch(this.smartMatchHashArray, TypeUtils.fnv1a_64_extract(str));
        }
        if (binarySearch < 0) {
            z = str.startsWith("is");
            if (z) {
                binarySearch = Arrays.binarySearch(this.smartMatchHashArray, TypeUtils.fnv1a_64_extract(str.substring(2)));
            }
        } else {
            z = false;
        }
        if (binarySearch >= 0) {
            if (this.smartMatchHashArrayMapping == null) {
                short[] sArr = new short[this.smartMatchHashArray.length];
                Arrays.fill(sArr, (short) -1);
                while (true) {
                    FieldDeserializer[] fieldDeserializerArr2 = this.sortedFieldDeserializers;
                    if (i >= fieldDeserializerArr2.length) {
                        break;
                    }
                    int binarySearch2 = Arrays.binarySearch(this.smartMatchHashArray, fieldDeserializerArr2[i].fieldInfo.nameHashCode);
                    if (binarySearch2 >= 0) {
                        sArr[binarySearch2] = (short) i;
                    }
                    i++;
                }
                this.smartMatchHashArrayMapping = sArr;
            }
            short s = this.smartMatchHashArrayMapping[binarySearch];
            if (s != -1 && !isSetFlag(s, iArr)) {
                fieldDeserializer = this.sortedFieldDeserializers[s];
                if (fieldDeserializer != null) {
                    return fieldDeserializer;
                }
                FieldInfo fieldInfo = fieldDeserializer.fieldInfo;
                if ((fieldInfo.parserFeatures & Feature.DisableFieldSmartMatch.mask) != 0) {
                    return null;
                }
                Class<?> cls = fieldInfo.fieldClass;
                if (!z || cls == Boolean.TYPE || cls == Boolean.class) {
                    return fieldDeserializer;
                }
                return null;
            }
        }
        fieldDeserializer = fieldDeserializer2;
        if (fieldDeserializer != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:295:0x0387, code lost:
        if (r12.matchStat == (-2)) goto L_0x0389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x03d1, code lost:
        if (r12.isEnabled(com.alibaba.fastjson.parser.Feature.AllowArbitraryCommas) != false) goto L_0x03d3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x04f1, code lost:
        r2 = getSeeAlso(r13, r31.beanInfo, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x04f7, code lost:
        if (r2 != null) goto L_0x0521;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x04f9, code lost:
        r2 = com.alibaba.fastjson.util.TypeUtils.getClass(r33);
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x04ff, code lost:
        if (r31.autoTypeCheckHandler == null) goto L_0x050c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x0501, code lost:
        r15 = r31.autoTypeCheckHandler.handler(r1, r2, r12.getFeatures());
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x050c, code lost:
        r15 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x050d, code lost:
        if (r15 != null) goto L_0x0518;
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x050f, code lost:
        r15 = r13.checkAutoType(r1, r2, r12.getFeatures());
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x0518, code lost:
        r2 = r32.getConfig().getDeserializer(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x0521, code lost:
        r15 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:393:0x0522, code lost:
        r3 = (T) r2.deserialze(r32, r15, r34);
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x0528, code lost:
        if ((r2 instanceof com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer) == false) goto L_0x0537;
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x052a, code lost:
        r2 = (com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x052c, code lost:
        if (r6 == null) goto L_0x0537;
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x052e, code lost:
        r2 = r2.getFieldDeserializer(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:398:0x0532, code lost:
        if (r2 == null) goto L_0x0537;
     */
    /* JADX WARN: Code restructure failed: missing block: B:399:0x0534, code lost:
        r2.setValue((java.lang.Object) r3, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:400:0x0537, code lost:
        if (r5 == null) goto L_0x053d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:401:0x0539, code lost:
        r5.object = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:402:0x053d, code lost:
        r32.setContext(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:403:0x0540, code lost:
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:408:0x054e, code lost:
        r15 = r5;
        r30 = r7;
        r2 = r17;
        r35 = 0;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:489:0x06ad, code lost:
        r12.nextToken();
        r3 = r3;
        r20 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:501:0x06de, code lost:
        r12.nextToken(16);
        r3 = r3;
        r20 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:502:0x06e1, code lost:
        r15 = r27;
        r2 = r2;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:503:0x06e7, code lost:
        if (r1 != null) goto L_0x0929;
     */
    /* JADX WARN: Code restructure failed: missing block: B:504:0x06e9, code lost:
        if (r2 != null) goto L_0x0707;
     */
    /* JADX WARN: Code restructure failed: missing block: B:505:0x06eb, code lost:
        r1 = (T) createInstance((com.alibaba.fastjson.parser.DefaultJSONParser) r32, r33);
     */
    /* JADX WARN: Code restructure failed: missing block: B:506:0x06ef, code lost:
        if (r15 != null) goto L_0x06f8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:507:0x06f1, code lost:
        r3 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:508:0x06f3, code lost:
        r15 = r32.setContext(r3, r1, r34);
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x06f8, code lost:
        r3 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:510:0x06fa, code lost:
        if (r15 == null) goto L_0x06fe;
     */
    /* JADX WARN: Code restructure failed: missing block: B:511:0x06fc, code lost:
        r15.object = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:512:0x06fe, code lost:
        r32.setContext(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:513:0x0701, code lost:
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:514:0x0702, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:515:0x0703, code lost:
        r3 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:516:0x0707, code lost:
        r3 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:517:0x0709, code lost:
        r4 = r31.beanInfo.creatorConstructorParameters;
     */
    /* JADX WARN: Code restructure failed: missing block: B:518:0x070d, code lost:
        if (r4 == null) goto L_0x07bc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:519:0x070f, code lost:
        r5 = new java.lang.Object[r4.length];
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:521:0x0714, code lost:
        if (r6 >= r4.length) goto L_0x0829;
     */
    /* JADX WARN: Code restructure failed: missing block: B:522:0x0716, code lost:
        r7 = r2.remove(r4[r6]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:523:0x071c, code lost:
        if (r7 != null) goto L_0x0778;
     */
    /* JADX WARN: Code restructure failed: missing block: B:524:0x071e, code lost:
        r10 = r31.beanInfo.creatorConstructorParameterTypes[r6];
        r11 = r31.beanInfo.fields[r6];
     */
    /* JADX WARN: Code restructure failed: missing block: B:525:0x072c, code lost:
        if (r10 != java.lang.Byte.TYPE) goto L_0x0733;
     */
    /* JADX WARN: Code restructure failed: missing block: B:526:0x072e, code lost:
        r7 = java.lang.Byte.valueOf(r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:528:0x0735, code lost:
        if (r10 != java.lang.Short.TYPE) goto L_0x073c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:529:0x0737, code lost:
        r7 = java.lang.Short.valueOf(r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:531:0x073e, code lost:
        if (r10 != java.lang.Integer.TYPE) goto L_0x0745;
     */
    /* JADX WARN: Code restructure failed: missing block: B:532:0x0740, code lost:
        r7 = java.lang.Integer.valueOf(r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:534:0x0747, code lost:
        if (r10 != java.lang.Long.TYPE) goto L_0x074e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:535:0x0749, code lost:
        r7 = 0L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:537:0x0750, code lost:
        if (r10 != java.lang.Float.TYPE) goto L_0x0757;
     */
    /* JADX WARN: Code restructure failed: missing block: B:538:0x0752, code lost:
        r7 = java.lang.Float.valueOf(0.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:540:0x0759, code lost:
        if (r10 != java.lang.Double.TYPE) goto L_0x0760;
     */
    /* JADX WARN: Code restructure failed: missing block: B:541:0x075b, code lost:
        r7 = java.lang.Double.valueOf(0.0d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:543:0x0762, code lost:
        if (r10 != java.lang.Boolean.TYPE) goto L_0x0767;
     */
    /* JADX WARN: Code restructure failed: missing block: B:544:0x0764, code lost:
        r7 = java.lang.Boolean.FALSE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:546:0x0769, code lost:
        if (r10 != java.lang.String.class) goto L_0x0776;
     */
    /* JADX WARN: Code restructure failed: missing block: B:548:0x0772, code lost:
        if ((r11.parserFeatures & com.alibaba.fastjson.parser.Feature.InitStringFieldAsEmpty.mask) == 0) goto L_0x0776;
     */
    /* JADX WARN: Code restructure failed: missing block: B:549:0x0774, code lost:
        r7 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:552:0x077c, code lost:
        if (r31.beanInfo.creatorConstructorParameterTypes == null) goto L_0x0776;
     */
    /* JADX WARN: Code restructure failed: missing block: B:554:0x0783, code lost:
        if (r6 >= r31.beanInfo.creatorConstructorParameterTypes.length) goto L_0x0776;
     */
    /* JADX WARN: Code restructure failed: missing block: B:555:0x0785, code lost:
        r10 = r31.beanInfo.creatorConstructorParameterTypes[r6];
     */
    /* JADX WARN: Code restructure failed: missing block: B:556:0x078d, code lost:
        if ((r10 instanceof java.lang.Class) == false) goto L_0x0776;
     */
    /* JADX WARN: Code restructure failed: missing block: B:557:0x078f, code lost:
        r10 = (java.lang.Class) r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:558:0x0795, code lost:
        if (r10.isInstance(r7) != false) goto L_0x0776;
     */
    /* JADX WARN: Code restructure failed: missing block: B:560:0x0799, code lost:
        if ((r7 instanceof java.util.List) == false) goto L_0x0776;
     */
    /* JADX WARN: Code restructure failed: missing block: B:561:0x079b, code lost:
        r11 = (java.util.List) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:562:0x07a3, code lost:
        if (r11.size() != 1) goto L_0x0776;
     */
    /* JADX WARN: Code restructure failed: missing block: B:564:0x07ae, code lost:
        if (r10.isInstance(r11.get(0)) == false) goto L_0x07b4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:565:0x07b0, code lost:
        r7 = r11.get(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:566:0x07b4, code lost:
        r5[r6] = r7;
        r6 = r6 + 1;
        r35 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:567:0x07bc, code lost:
        r5 = r31.beanInfo.fields;
        r6 = r5.length;
        r7 = new java.lang.Object[r6];
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:568:0x07c5, code lost:
        if (r10 >= r6) goto L_0x0828;
     */
    /* JADX WARN: Code restructure failed: missing block: B:569:0x07c7, code lost:
        r11 = r5[r10];
        r13 = r2.get(r11.name);
     */
    /* JADX WARN: Code restructure failed: missing block: B:570:0x07cf, code lost:
        if (r13 != null) goto L_0x0822;
     */
    /* JADX WARN: Code restructure failed: missing block: B:571:0x07d1, code lost:
        r14 = r11.fieldType;
     */
    /* JADX WARN: Code restructure failed: missing block: B:572:0x07d5, code lost:
        if (r14 != java.lang.Byte.TYPE) goto L_0x07dd;
     */
    /* JADX WARN: Code restructure failed: missing block: B:573:0x07d7, code lost:
        r13 = (byte) 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:575:0x07df, code lost:
        if (r14 != java.lang.Short.TYPE) goto L_0x07e7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:576:0x07e1, code lost:
        r13 = (short) 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:578:0x07e9, code lost:
        if (r14 != java.lang.Integer.TYPE) goto L_0x07f1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:579:0x07eb, code lost:
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:581:0x07f3, code lost:
        if (r14 != java.lang.Long.TYPE) goto L_0x07fa;
     */
    /* JADX WARN: Code restructure failed: missing block: B:582:0x07f5, code lost:
        r13 = 0L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:584:0x07fc, code lost:
        if (r14 != java.lang.Float.TYPE) goto L_0x0803;
     */
    /* JADX WARN: Code restructure failed: missing block: B:585:0x07fe, code lost:
        r13 = java.lang.Float.valueOf(0.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:587:0x0805, code lost:
        if (r14 != java.lang.Double.TYPE) goto L_0x080c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:588:0x0807, code lost:
        r13 = java.lang.Double.valueOf(0.0d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:590:0x080e, code lost:
        if (r14 != java.lang.Boolean.TYPE) goto L_0x0813;
     */
    /* JADX WARN: Code restructure failed: missing block: B:591:0x0810, code lost:
        r13 = java.lang.Boolean.FALSE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:593:0x0815, code lost:
        if (r14 != java.lang.String.class) goto L_0x0822;
     */
    /* JADX WARN: Code restructure failed: missing block: B:595:0x081e, code lost:
        if ((r11.parserFeatures & com.alibaba.fastjson.parser.Feature.InitStringFieldAsEmpty.mask) == 0) goto L_0x0822;
     */
    /* JADX WARN: Code restructure failed: missing block: B:596:0x0820, code lost:
        r13 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:597:0x0822, code lost:
        r7[r10] = r13;
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:598:0x0828, code lost:
        r5 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:600:0x082d, code lost:
        if (r31.beanInfo.creatorConstructor == null) goto L_0x08f3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:602:0x0833, code lost:
        if (r31.beanInfo.f21350kotlin == false) goto L_0x085c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:603:0x0835, code lost:
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:605:0x0837, code lost:
        if (r6 >= r5.length) goto L_0x085c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:607:0x083b, code lost:
        if (r5[r6] != null) goto L_0x0859;
     */
    /* JADX WARN: Code restructure failed: missing block: B:609:0x0841, code lost:
        if (r31.beanInfo.fields == null) goto L_0x0859;
     */
    /* JADX WARN: Code restructure failed: missing block: B:611:0x0848, code lost:
        if (r6 >= r31.beanInfo.fields.length) goto L_0x0859;
     */
    /* JADX WARN: Code restructure failed: missing block: B:613:0x0854, code lost:
        if (r31.beanInfo.fields[r6].fieldClass != java.lang.String.class) goto L_0x085c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:614:0x0856, code lost:
        r28 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:615:0x0859, code lost:
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:616:0x085c, code lost:
        r28 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:617:0x085e, code lost:
        if (r28 == false) goto L_0x0892;
     */
    /* JADX WARN: Code restructure failed: missing block: B:619:0x0864, code lost:
        if (r31.beanInfo.kotlinDefaultConstructor == null) goto L_0x0892;
     */
    /* JADX WARN: Code restructure failed: missing block: B:620:0x0866, code lost:
        r1 = r31.beanInfo.kotlinDefaultConstructor.newInstance(new java.lang.Object[0]);
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:622:0x0873, code lost:
        if (r6 >= r5.length) goto L_0x089a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:623:0x0875, code lost:
        r7 = r5[r6];
     */
    /* JADX WARN: Code restructure failed: missing block: B:624:0x0877, code lost:
        if (r7 == null) goto L_0x088f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:626:0x087d, code lost:
        if (r31.beanInfo.fields == null) goto L_0x088f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:628:0x0884, code lost:
        if (r6 >= r31.beanInfo.fields.length) goto L_0x088f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:629:0x0886, code lost:
        r31.beanInfo.fields[r6].set(r1, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:630:0x088f, code lost:
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:631:0x0892, code lost:
        r1 = (T) r31.beanInfo.creatorConstructor.newInstance(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:632:0x089a, code lost:
        if (r4 == null) goto L_0x0924;
     */
    /* JADX WARN: Code restructure failed: missing block: B:633:0x089c, code lost:
        r2 = r2.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:635:0x08a8, code lost:
        if (r2.hasNext() == false) goto L_0x0924;
     */
    /* JADX WARN: Code restructure failed: missing block: B:636:0x08aa, code lost:
        r4 = r2.next();
        r5 = getFieldDeserializer(r4.getKey());
     */
    /* JADX WARN: Code restructure failed: missing block: B:637:0x08ba, code lost:
        if (r5 == null) goto L_0x08a4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:638:0x08bc, code lost:
        r5.setValue(r1, r4.getValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:639:0x08c4, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:642:0x08ed, code lost:
        throw new com.alibaba.fastjson.JSONException("create instance error, " + r4 + ", " + r31.beanInfo.creatorConstructor.toGenericString(), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:643:0x08ee, code lost:
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:644:0x08ef, code lost:
        r5 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:646:0x08f7, code lost:
        if (r31.beanInfo.factoryMethod == null) goto L_0x0924;
     */
    /* JADX WARN: Code restructure failed: missing block: B:647:0x08f9, code lost:
        r1 = (T) r31.beanInfo.factoryMethod.invoke(null, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:648:0x0903, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:651:0x0923, code lost:
        throw new com.alibaba.fastjson.JSONException("create factory method error, " + r31.beanInfo.factoryMethod.toString(), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:652:0x0924, code lost:
        if (r15 == null) goto L_0x092b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:653:0x0926, code lost:
        r15.object = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:654:0x0929, code lost:
        r3 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:655:0x092b, code lost:
        r2 = r31.beanInfo.buildMethod;
     */
    /* JADX WARN: Code restructure failed: missing block: B:656:0x092f, code lost:
        if (r2 != null) goto L_0x0939;
     */
    /* JADX WARN: Code restructure failed: missing block: B:657:0x0931, code lost:
        if (r15 == null) goto L_0x0935;
     */
    /* JADX WARN: Code restructure failed: missing block: B:658:0x0933, code lost:
        r15.object = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:659:0x0935, code lost:
        r32.setContext(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:660:0x0938, code lost:
        return (T) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:662:0x093a, code lost:
        r2 = (T) r2.invoke(r1, new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:663:0x0940, code lost:
        if (r15 == null) goto L_0x0944;
     */
    /* JADX WARN: Code restructure failed: missing block: B:664:0x0942, code lost:
        r15.object = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:665:0x0944, code lost:
        r32.setContext(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:666:0x0947, code lost:
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:667:0x0948, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:670:0x0951, code lost:
        throw new com.alibaba.fastjson.JSONException("build object error", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:671:0x0952, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:680:0x099d, code lost:
        throw new com.alibaba.fastjson.JSONException("syntax error, unexpect token " + com.alibaba.fastjson.parser.JSONToken.name(r12.token()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:694:0x09c2, code lost:
        r15.object = r5;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0309 A[Catch: all -> 0x03d9, TryCatch #14 {all -> 0x03d9, blocks: (B:134:0x01e3, B:141:0x01f1, B:146:0x0200, B:153:0x020f, B:155:0x0213, B:158:0x021c, B:163:0x0226, B:166:0x022f, B:171:0x0239, B:174:0x0242, B:177:0x0248, B:182:0x0252, B:187:0x025c, B:192:0x0266, B:194:0x026c, B:197:0x027a, B:199:0x0282, B:201:0x0286, B:204:0x0296, B:211:0x02a7, B:214:0x02b1, B:219:0x02bc, B:222:0x02c5, B:227:0x02d0, B:230:0x02d9, B:233:0x02e0, B:237:0x02ec, B:239:0x02f4, B:243:0x02ff, B:244:0x0303, B:247:0x0309, B:250:0x0310, B:252:0x031a, B:255:0x0321, B:256:0x0325, B:259:0x032a, B:262:0x0330, B:265:0x033d, B:266:0x0341, B:269:0x0346, B:272:0x034c, B:274:0x0356, B:277:0x035d, B:278:0x0361, B:281:0x0366, B:284:0x036c, B:286:0x0374, B:289:0x037b, B:290:0x037f, B:293:0x0384, B:308:0x03b4, B:310:0x03be, B:313:0x03cb, B:322:0x03e6, B:324:0x03ef, B:326:0x03fb, B:327:0x03ff, B:329:0x0407, B:331:0x040d, B:333:0x0412, B:335:0x0420, B:338:0x0429, B:340:0x042d, B:341:0x0430, B:343:0x0434, B:344:0x0437, B:345:0x0443, B:347:0x044b, B:348:0x0451, B:350:0x0457, B:352:0x045d, B:353:0x0463, B:354:0x0469, B:355:0x046d, B:358:0x0475, B:369:0x04a4, B:370:0x04be, B:372:0x04c1, B:385:0x04f9, B:387:0x0501, B:390:0x050f, B:391:0x0518, B:395:0x052a, B:397:0x052e, B:399:0x0534), top: B:724:0x01e3 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071 A[Catch: all -> 0x0049, TRY_LEAVE, TryCatch #4 {all -> 0x0049, blocks: (B:16:0x0039, B:18:0x003e, B:26:0x0054, B:28:0x005f, B:30:0x0067, B:36:0x0071, B:42:0x0080, B:47:0x008c, B:49:0x0096, B:52:0x009d, B:54:0x00a3, B:56:0x00af, B:58:0x00b9, B:63:0x00c6, B:65:0x00ce, B:68:0x00d8, B:70:0x00de, B:73:0x00e6, B:77:0x00f6, B:80:0x0109, B:84:0x0112, B:89:0x0123, B:90:0x012c, B:91:0x012d, B:93:0x014e, B:94:0x0156, B:95:0x0169, B:100:0x0170), top: B:707:0x0037, inners: #21 }] */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x058d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:439:0x05d9  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x06d8 A[Catch: all -> 0x09aa, TryCatch #5 {all -> 0x09aa, blocks: (B:485:0x06a1, B:494:0x06c4, B:496:0x06cc, B:499:0x06d8, B:501:0x06de), top: B:708:0x06a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:694:0x09c2  */
    /* JADX WARN: Removed duplicated region for block: B:734:0x03aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r32v0, types: [com.alibaba.fastjson.parser.DefaultJSONParser] */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35, types: [com.alibaba.fastjson.parser.ParseContext] */
    /* JADX WARN: Type inference failed for: r3v67 */
    /* JADX WARN: Type inference failed for: r3v94 */
    /* JADX WARN: Type inference failed for: r3v95 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj, Object obj2, int i, int[] iArr) {
        Object obj3;
        Throwable th;
        ParseContext parseContext;
        int i2;
        JSONField jSONField;
        DefaultFieldDeserializer defaultFieldDeserializer;
        FieldInfo fieldInfo;
        Class<?> cls;
        boolean z;
        int i3;
        HashMap hashMap;
        Class<?> cls2;
        boolean z2;
        boolean z3;
        Object obj4;
        int i4;
        byte b;
        Object obj5;
        int i5;
        T t;
        ParseContext parseContext2;
        HashMap hashMap2;
        Map<String, Object> map;
        int i6;
        String str;
        Map<String, Object> map2;
        String str2;
        HashMap hashMap3;
        HashMap hashMap4;
        Class<?>[] seeAlso;
        boolean z4;
        if (type == JSON.class || type == JSONObject.class) {
            return (T) defaultJSONParser.parse();
        }
        JSONLexerBase jSONLexerBase = (JSONLexerBase) defaultJSONParser.lexer;
        ParserConfig config = defaultJSONParser.getConfig();
        int i7 = jSONLexerBase.token();
        int i8 = 16;
        ParseContext parseContext3 = null;
        if (i7 == 8) {
            jSONLexerBase.nextToken(16);
            return null;
        }
        ParseContext context = defaultJSONParser.getContext();
        if (!(obj2 == null || context == null)) {
            context = context.parent;
        }
        try {
            if (i7 == 13) {
                jSONLexerBase.nextToken(16);
                T t2 = obj2 == null ? (T) createInstance((DefaultJSONParser) defaultJSONParser, type) : (T) obj2;
                defaultJSONParser.setContext(context);
                return t2;
            }
            if (i7 == 14) {
                int i9 = Feature.SupportArrayToBean.mask;
                if ((this.beanInfo.parserFeatures & i9) == 0 && !jSONLexerBase.isEnabled(Feature.SupportArrayToBean) && (i & i9) == 0) {
                    z4 = false;
                    if (z4) {
                        T t3 = (T) deserialzeArrayMapping(defaultJSONParser, type, obj, obj2);
                        defaultJSONParser.setContext(context);
                        return t3;
                    }
                }
                z4 = true;
                if (z4) {
                }
            }
            if (i7 == 12 || i7 == 16) {
                try {
                    if (defaultJSONParser.resolveStatus == 2) {
                        defaultJSONParser.resolveStatus = 0;
                    }
                    String str3 = this.beanInfo.typeKey;
                    obj3 = obj2;
                    int[] iArr2 = iArr;
                    ParseContext parseContext4 = null;
                    HashMap hashMap5 = null;
                    int i10 = 0;
                    int i11 = 0;
                    while (true) {
                        try {
                            if (i11 >= this.sortedFieldDeserializers.length || i10 >= i8) {
                                i2 = i11;
                                z = false;
                                cls = null;
                                fieldInfo = null;
                                defaultFieldDeserializer = null;
                                jSONField = null;
                            } else {
                                try {
                                    FieldDeserializer fieldDeserializer = this.sortedFieldDeserializers[i11];
                                    fieldInfo = fieldDeserializer.fieldInfo;
                                    i2 = i11;
                                    Class<?> cls3 = fieldInfo.fieldClass;
                                    jSONField = fieldInfo.getAnnotation();
                                    if (jSONField != null) {
                                        cls = cls3;
                                        if (fieldDeserializer instanceof DefaultFieldDeserializer) {
                                            z = ((DefaultFieldDeserializer) fieldDeserializer).customDeserilizer;
                                            cls = cls;
                                            defaultFieldDeserializer = fieldDeserializer;
                                        }
                                    } else {
                                        cls = cls3;
                                    }
                                    z = false;
                                    defaultFieldDeserializer = fieldDeserializer;
                                } catch (Throwable th2) {
                                    th = th2;
                                    parseContext3 = parseContext4;
                                    context = context;
                                    context = context;
                                    if (parseContext3 != null) {
                                    }
                                    defaultJSONParser.setContext(context);
                                    throw th;
                                }
                            }
                            if (defaultFieldDeserializer != null) {
                                iArr2 = iArr2;
                                try {
                                    char[] cArr = fieldInfo.name_chars;
                                    if (!z || !jSONLexerBase.matchField(cArr)) {
                                        obj3 = obj3;
                                        if (!(cls == Integer.TYPE || cls == Integer.class)) {
                                            try {
                                                if (!(cls == Long.TYPE || cls == Long.class)) {
                                                    if (cls == String.class) {
                                                        obj4 = jSONLexerBase.scanFieldString(cArr);
                                                        if (jSONLexerBase.matchStat <= 0) {
                                                            if (jSONLexerBase.matchStat == -2) {
                                                                i10++;
                                                                i3 = i2;
                                                                str3 = str3;
                                                                context = context;
                                                                hashMap = hashMap5;
                                                            }
                                                            cls2 = cls;
                                                            z3 = false;
                                                            z2 = false;
                                                            if (z3) {
                                                                try {
                                                                    String scanSymbol = jSONLexerBase.scanSymbol(defaultJSONParser.symbolTable);
                                                                    if (scanSymbol == null) {
                                                                        i10 = i10;
                                                                        int i12 = jSONLexerBase.token();
                                                                        obj5 = obj4;
                                                                        if (i12 == 13) {
                                                                            jSONLexerBase.nextToken(16);
                                                                            obj3 = obj3;
                                                                            i4 = i12;
                                                                            break;
                                                                        } else if (i12 == 16) {
                                                                        }
                                                                    } else {
                                                                        obj5 = obj4;
                                                                        i10 = i10;
                                                                    }
                                                                    if ("$ref" == scanSymbol && context != null) {
                                                                        jSONLexerBase.nextTokenWithColon(4);
                                                                        if (jSONLexerBase.token() == 4) {
                                                                            String stringVal = jSONLexerBase.stringVal();
                                                                            if ("@".equals(stringVal)) {
                                                                                t = (T) context.object;
                                                                            } else if ("..".equals(stringVal)) {
                                                                                ParseContext parseContext5 = context.parent;
                                                                                if (parseContext5.object != null) {
                                                                                    obj3 = (T) parseContext5.object;
                                                                                    t = obj3;
                                                                                } else {
                                                                                    defaultJSONParser.addResolveTask(new DefaultJSONParser.ResolveTask(parseContext5, stringVal));
                                                                                    defaultJSONParser.resolveStatus = 1;
                                                                                    t = obj3;
                                                                                }
                                                                            } else {
                                                                                if ("$".equals(stringVal)) {
                                                                                    ParseContext parseContext6 = context;
                                                                                    while (parseContext6.parent != null) {
                                                                                        parseContext6 = parseContext6.parent;
                                                                                    }
                                                                                    if (parseContext6.object != null) {
                                                                                        obj3 = parseContext6.object;
                                                                                    } else {
                                                                                        defaultJSONParser.addResolveTask(new DefaultJSONParser.ResolveTask(parseContext6, stringVal));
                                                                                        defaultJSONParser.resolveStatus = 1;
                                                                                    }
                                                                                } else {
                                                                                    if (stringVal.indexOf(92) > 0) {
                                                                                        StringBuilder sb = new StringBuilder();
                                                                                        int i13 = 0;
                                                                                        while (i13 < stringVal.length()) {
                                                                                            char charAt = stringVal.charAt(i13);
                                                                                            if (charAt == '\\') {
                                                                                                i13++;
                                                                                                charAt = stringVal.charAt(i13);
                                                                                            }
                                                                                            sb.append(charAt);
                                                                                            i13++;
                                                                                        }
                                                                                        stringVal = sb.toString();
                                                                                    }
                                                                                    Object resolveReference = defaultJSONParser.resolveReference(stringVal);
                                                                                    if (resolveReference != null) {
                                                                                        t = (T) resolveReference;
                                                                                    } else {
                                                                                        defaultJSONParser.addResolveTask(new DefaultJSONParser.ResolveTask(context, stringVal));
                                                                                        defaultJSONParser.resolveStatus = 1;
                                                                                    }
                                                                                }
                                                                                t = obj3;
                                                                            }
                                                                            jSONLexerBase.nextToken(13);
                                                                            if (jSONLexerBase.token() == 13) {
                                                                                jSONLexerBase.nextToken(16);
                                                                                defaultJSONParser.setContext(context, t, obj);
                                                                                if (parseContext4 != null) {
                                                                                    parseContext4.object = t;
                                                                                }
                                                                                defaultJSONParser.setContext(context);
                                                                                return (T) t;
                                                                            }
                                                                            throw new JSONException("illegal ref");
                                                                        }
                                                                        throw new JSONException("illegal ref, " + JSONToken.name(i5));
                                                                    } else if ((str3 == null || !str3.equals(scanSymbol)) && JSON.DEFAULT_TYPE_KEY != scanSymbol) {
                                                                        obj3 = obj3;
                                                                        str2 = scanSymbol;
                                                                    } else {
                                                                        jSONLexerBase.nextTokenWithColon(4);
                                                                        if (jSONLexerBase.token() == 4) {
                                                                            String stringVal2 = jSONLexerBase.stringVal();
                                                                            jSONLexerBase.nextToken(16);
                                                                            if (!stringVal2.equals(this.beanInfo.typeName) && !defaultJSONParser.isEnabled(Feature.IgnoreAutoType)) {
                                                                                break;
                                                                            }
                                                                            obj3 = obj3;
                                                                            i4 = 13;
                                                                            if (jSONLexerBase.token() == 13) {
                                                                                jSONLexerBase.nextToken();
                                                                                break;
                                                                            }
                                                                            i3 = i2;
                                                                            str3 = str3;
                                                                            context = context;
                                                                            hashMap = hashMap5;
                                                                        } else {
                                                                            throw new JSONException("syntax error");
                                                                        }
                                                                    }
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    obj3 = obj3;
                                                                    parseContext3 = parseContext4;
                                                                    context = context;
                                                                    context = context;
                                                                    if (parseContext3 != null) {
                                                                    }
                                                                    defaultJSONParser.setContext(context);
                                                                    throw th;
                                                                }
                                                            } else {
                                                                obj5 = obj4;
                                                                i10 = i10;
                                                                obj3 = obj3;
                                                                str2 = null;
                                                            }
                                                            if (obj3 == null || hashMap5 != null) {
                                                                parseContext2 = parseContext4;
                                                                obj3 = obj3;
                                                                hashMap3 = hashMap5;
                                                            } else {
                                                                try {
                                                                    obj3 = createInstance((DefaultJSONParser) defaultJSONParser, type);
                                                                    if (obj3 == null) {
                                                                        parseContext3 = parseContext4;
                                                                        try {
                                                                            hashMap4 = new HashMap(this.fieldDeserializers.length);
                                                                        } catch (Throwable th4) {
                                                                            th = th4;
                                                                            parseContext = context;
                                                                            context = parseContext;
                                                                            if (parseContext3 != null) {
                                                                            }
                                                                            defaultJSONParser.setContext(context);
                                                                            throw th;
                                                                        }
                                                                    } else {
                                                                        parseContext3 = parseContext4;
                                                                        hashMap4 = hashMap5;
                                                                    }
                                                                    ParseContext context2 = defaultJSONParser.setContext(context, obj3, obj);
                                                                    if (iArr2 == null) {
                                                                        try {
                                                                            iArr2 = new int[(this.fieldDeserializers.length / 32) + 1];
                                                                            parseContext2 = context2;
                                                                            hashMap2 = hashMap4;
                                                                            obj3 = obj3;
                                                                            if (z3) {
                                                                                if (z2) {
                                                                                    if (obj3 == null) {
                                                                                        hashMap2.put(fieldInfo.name, obj5);
                                                                                    } else if (obj5 != null) {
                                                                                        defaultFieldDeserializer.setValue(obj3, (cls2 != String.class || ((i & Feature.TrimStringFieldValue.mask) == 0 && (this.beanInfo.parserFeatures & Feature.TrimStringFieldValue.mask) == 0 && (fieldInfo.parserFeatures & Feature.TrimStringFieldValue.mask) == 0)) ? obj5 : ((String) obj5).trim());
                                                                                    } else if (!(cls2 == Integer.TYPE || cls2 == Long.TYPE || cls2 == Float.TYPE || cls2 == Double.TYPE || cls2 == Boolean.TYPE)) {
                                                                                        defaultFieldDeserializer.setValue(obj3, obj5);
                                                                                    }
                                                                                    if (iArr2 != null) {
                                                                                        int i14 = i2 / 32;
                                                                                        iArr2[i14] = (1 << (i2 % 32)) | iArr2[i14];
                                                                                    }
                                                                                    if (jSONLexerBase.matchStat == 4) {
                                                                                        Map<String, Object> map3 = hashMap2;
                                                                                        obj3 = (T) obj3;
                                                                                        context = context;
                                                                                        b = 0;
                                                                                        HashMap hashMap6 = hashMap2;
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    try {
                                                                                        defaultFieldDeserializer.parseField(defaultJSONParser, obj3, type, hashMap2);
                                                                                    } catch (Throwable th5) {
                                                                                        th = th5;
                                                                                        context = context;
                                                                                        parseContext3 = parseContext2;
                                                                                        if (parseContext3 != null) {
                                                                                        }
                                                                                        defaultJSONParser.setContext(context);
                                                                                        throw th;
                                                                                    }
                                                                                }
                                                                                i3 = i2;
                                                                                map = hashMap2;
                                                                                obj3 = (T) obj3;
                                                                                str3 = str3;
                                                                                context = context;
                                                                                i10 = i10;
                                                                                b = 0;
                                                                                i6 = 13;
                                                                                str = hashMap2;
                                                                                if (jSONLexerBase.token() != 16) {
                                                                                    context = context;
                                                                                    map2 = map;
                                                                                    hashMap = map2;
                                                                                    parseContext4 = parseContext2;
                                                                                } else if (jSONLexerBase.token() == i6) {
                                                                                    break;
                                                                                } else {
                                                                                    context = context;
                                                                                    try {
                                                                                        if (jSONLexerBase.token() == 18) {
                                                                                            break;
                                                                                        }
                                                                                        hashMap = map;
                                                                                        if (jSONLexerBase.token() == 1) {
                                                                                            break;
                                                                                        }
                                                                                        parseContext4 = parseContext2;
                                                                                    } catch (Throwable th6) {
                                                                                        th = th6;
                                                                                        parseContext3 = parseContext2;
                                                                                        if (parseContext3 != null) {
                                                                                        }
                                                                                        defaultJSONParser.setContext(context);
                                                                                        throw th;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                Map<String, Object> map4 = hashMap2;
                                                                                i10 = i10;
                                                                                i3 = i2;
                                                                                obj3 = (T) obj3;
                                                                                b = 0;
                                                                                str3 = str3;
                                                                                i6 = 13;
                                                                                context = context;
                                                                                try {
                                                                                    if (!parseField(defaultJSONParser, str2, obj3, type, hashMap2 == null ? new HashMap(this.fieldDeserializers.length) : hashMap2, iArr2)) {
                                                                                        try {
                                                                                            if (jSONLexerBase.token() == 13) {
                                                                                                break;
                                                                                            }
                                                                                            context = context;
                                                                                            map2 = map4;
                                                                                            hashMap = map2;
                                                                                            parseContext4 = parseContext2;
                                                                                        } catch (Throwable th7) {
                                                                                            th = th7;
                                                                                            obj3 = obj3;
                                                                                            parseContext3 = parseContext2;
                                                                                            context = context;
                                                                                            if (parseContext3 != null) {
                                                                                            }
                                                                                            defaultJSONParser.setContext(context);
                                                                                            throw th;
                                                                                        }
                                                                                    } else {
                                                                                        str = str2;
                                                                                        map = map4;
                                                                                        if (jSONLexerBase.token() == 17) {
                                                                                            throw new JSONException("syntax error, unexpect token ':'");
                                                                                        }
                                                                                        if (jSONLexerBase.token() != 16) {
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable th8) {
                                                                                    th = th8;
                                                                                    parseContext3 = parseContext2;
                                                                                    if (parseContext3 != null) {
                                                                                    }
                                                                                    defaultJSONParser.setContext(context);
                                                                                    throw th;
                                                                                }
                                                                            }
                                                                            i11 = i3 + 1;
                                                                            i8 = 16;
                                                                            hashMap5 = hashMap;
                                                                        } catch (Throwable th9) {
                                                                            th = th9;
                                                                            obj3 = obj3;
                                                                            parseContext3 = context2;
                                                                            context = context;
                                                                            if (parseContext3 != null) {
                                                                            }
                                                                            defaultJSONParser.setContext(context);
                                                                            throw th;
                                                                        }
                                                                    } else {
                                                                        obj3 = obj3;
                                                                        parseContext2 = context2;
                                                                        hashMap3 = hashMap4;
                                                                    }
                                                                } catch (Throwable th10) {
                                                                    th = th10;
                                                                    parseContext3 = parseContext4;
                                                                }
                                                            }
                                                            iArr2 = iArr2;
                                                            hashMap2 = hashMap3;
                                                            if (z3) {
                                                            }
                                                            i11 = i3 + 1;
                                                            i8 = 16;
                                                            hashMap5 = hashMap;
                                                        }
                                                        cls2 = cls;
                                                        z3 = true;
                                                        z2 = true;
                                                        if (z3) {
                                                        }
                                                        if (obj3 == null) {
                                                        }
                                                        parseContext2 = parseContext4;
                                                        obj3 = obj3;
                                                        hashMap3 = hashMap5;
                                                        iArr2 = iArr2;
                                                        hashMap2 = hashMap3;
                                                        if (z3) {
                                                        }
                                                        i11 = i3 + 1;
                                                        i8 = 16;
                                                        hashMap5 = hashMap;
                                                    } else if (cls == Date.class && fieldInfo.format == null) {
                                                        obj4 = jSONLexerBase.scanFieldDate(cArr);
                                                        if (jSONLexerBase.matchStat > 0) {
                                                            cls2 = cls;
                                                            z3 = true;
                                                            z2 = true;
                                                            if (z3) {
                                                            }
                                                            if (obj3 == null) {
                                                            }
                                                            parseContext2 = parseContext4;
                                                            obj3 = obj3;
                                                            hashMap3 = hashMap5;
                                                            iArr2 = iArr2;
                                                            hashMap2 = hashMap3;
                                                            if (z3) {
                                                            }
                                                            i11 = i3 + 1;
                                                            i8 = 16;
                                                            hashMap5 = hashMap;
                                                        } else {
                                                            if (jSONLexerBase.matchStat == -2) {
                                                                i10++;
                                                                i3 = i2;
                                                                str3 = str3;
                                                                context = context;
                                                                hashMap = hashMap5;
                                                            }
                                                            cls2 = cls;
                                                            z3 = false;
                                                            z2 = false;
                                                            if (z3) {
                                                            }
                                                            if (obj3 == null) {
                                                            }
                                                            parseContext2 = parseContext4;
                                                            obj3 = obj3;
                                                            hashMap3 = hashMap5;
                                                            iArr2 = iArr2;
                                                            hashMap2 = hashMap3;
                                                            if (z3) {
                                                            }
                                                            i11 = i3 + 1;
                                                            i8 = 16;
                                                            hashMap5 = hashMap;
                                                        }
                                                    } else if (cls == BigDecimal.class) {
                                                        obj4 = jSONLexerBase.scanFieldDecimal(cArr);
                                                        if (jSONLexerBase.matchStat > 0) {
                                                            cls2 = cls;
                                                            z3 = true;
                                                            z2 = true;
                                                            if (z3) {
                                                            }
                                                            if (obj3 == null) {
                                                            }
                                                            parseContext2 = parseContext4;
                                                            obj3 = obj3;
                                                            hashMap3 = hashMap5;
                                                            iArr2 = iArr2;
                                                            hashMap2 = hashMap3;
                                                            if (z3) {
                                                            }
                                                            i11 = i3 + 1;
                                                            i8 = 16;
                                                            hashMap5 = hashMap;
                                                        } else {
                                                            if (jSONLexerBase.matchStat == -2) {
                                                                i10++;
                                                                i3 = i2;
                                                                str3 = str3;
                                                                context = context;
                                                                hashMap = hashMap5;
                                                            }
                                                            cls2 = cls;
                                                            z3 = false;
                                                            z2 = false;
                                                            if (z3) {
                                                            }
                                                            if (obj3 == null) {
                                                            }
                                                            parseContext2 = parseContext4;
                                                            obj3 = obj3;
                                                            hashMap3 = hashMap5;
                                                            iArr2 = iArr2;
                                                            hashMap2 = hashMap3;
                                                            if (z3) {
                                                            }
                                                            i11 = i3 + 1;
                                                            i8 = 16;
                                                            hashMap5 = hashMap;
                                                        }
                                                    } else {
                                                        if (cls == BigInteger.class) {
                                                            obj4 = jSONLexerBase.scanFieldBigInteger(cArr);
                                                            if (jSONLexerBase.matchStat > 0) {
                                                                cls2 = cls;
                                                                z3 = true;
                                                                z2 = true;
                                                                if (z3) {
                                                                }
                                                                if (obj3 == null) {
                                                                }
                                                                parseContext2 = parseContext4;
                                                                obj3 = obj3;
                                                                hashMap3 = hashMap5;
                                                                iArr2 = iArr2;
                                                                hashMap2 = hashMap3;
                                                                if (z3) {
                                                                }
                                                                i11 = i3 + 1;
                                                                i8 = 16;
                                                                hashMap5 = hashMap;
                                                            } else {
                                                                if (jSONLexerBase.matchStat == -2) {
                                                                }
                                                                cls2 = cls;
                                                                z3 = false;
                                                                z2 = false;
                                                                if (z3) {
                                                                }
                                                                if (obj3 == null) {
                                                                }
                                                                parseContext2 = parseContext4;
                                                                obj3 = obj3;
                                                                hashMap3 = hashMap5;
                                                                iArr2 = iArr2;
                                                                hashMap2 = hashMap3;
                                                                if (z3) {
                                                                }
                                                                i11 = i3 + 1;
                                                                i8 = 16;
                                                                hashMap5 = hashMap;
                                                            }
                                                        } else {
                                                            if (!(cls == Boolean.TYPE || cls == Boolean.class)) {
                                                                if (!(cls == Float.TYPE || cls == Float.class)) {
                                                                    if (!(cls == Double.TYPE || cls == Double.class)) {
                                                                        if (!cls.isEnum() || !(defaultJSONParser.getConfig().getDeserializer(cls) instanceof EnumDeserializer) || !(jSONField == null || jSONField.deserializeUsing() == Void.class)) {
                                                                            if (cls == int[].class) {
                                                                                obj4 = jSONLexerBase.scanFieldIntArray(cArr);
                                                                                if (jSONLexerBase.matchStat <= 0) {
                                                                                    if (jSONLexerBase.matchStat == -2) {
                                                                                    }
                                                                                    cls2 = cls;
                                                                                    z3 = false;
                                                                                    z2 = false;
                                                                                }
                                                                                cls2 = cls;
                                                                                z3 = true;
                                                                                z2 = true;
                                                                            } else if (cls == float[].class) {
                                                                                obj4 = jSONLexerBase.scanFieldFloatArray(cArr);
                                                                                if (jSONLexerBase.matchStat > 0) {
                                                                                    cls2 = cls;
                                                                                    z3 = true;
                                                                                    z2 = true;
                                                                                } else {
                                                                                    if (jSONLexerBase.matchStat == -2) {
                                                                                    }
                                                                                    cls2 = cls;
                                                                                    z3 = false;
                                                                                    z2 = false;
                                                                                }
                                                                            } else if (cls == float[][].class) {
                                                                                obj4 = jSONLexerBase.scanFieldFloatArray2(cArr);
                                                                                if (jSONLexerBase.matchStat > 0) {
                                                                                    cls2 = cls;
                                                                                    z3 = true;
                                                                                    z2 = true;
                                                                                } else {
                                                                                    if (jSONLexerBase.matchStat == -2) {
                                                                                    }
                                                                                    cls2 = cls;
                                                                                    z3 = false;
                                                                                    z2 = false;
                                                                                }
                                                                            } else if (!jSONLexerBase.matchField(cArr)) {
                                                                                i10 = i10;
                                                                                i3 = i2;
                                                                                str3 = str3;
                                                                                context = context;
                                                                                hashMap = hashMap5;
                                                                            }
                                                                            if (z3) {
                                                                            }
                                                                            if (obj3 == null) {
                                                                            }
                                                                            parseContext2 = parseContext4;
                                                                            obj3 = obj3;
                                                                            hashMap3 = hashMap5;
                                                                            iArr2 = iArr2;
                                                                            hashMap2 = hashMap3;
                                                                            if (z3) {
                                                                            }
                                                                            i11 = i3 + 1;
                                                                            i8 = 16;
                                                                            hashMap5 = hashMap;
                                                                        } else if (defaultFieldDeserializer instanceof DefaultFieldDeserializer) {
                                                                            obj4 = scanEnum(jSONLexerBase, cArr, defaultFieldDeserializer.fieldValueDeserilizer);
                                                                            if (jSONLexerBase.matchStat > 0) {
                                                                                z3 = true;
                                                                                z2 = true;
                                                                            } else if (jSONLexerBase.matchStat != -2) {
                                                                                z3 = false;
                                                                                z2 = false;
                                                                            }
                                                                            cls2 = cls;
                                                                            if (z3) {
                                                                            }
                                                                            if (obj3 == null) {
                                                                            }
                                                                            parseContext2 = parseContext4;
                                                                            obj3 = obj3;
                                                                            hashMap3 = hashMap5;
                                                                            iArr2 = iArr2;
                                                                            hashMap2 = hashMap3;
                                                                            if (z3) {
                                                                            }
                                                                            i11 = i3 + 1;
                                                                            i8 = 16;
                                                                            hashMap5 = hashMap;
                                                                        }
                                                                    }
                                                                    double scanFieldDouble = jSONLexerBase.scanFieldDouble(cArr);
                                                                    if (scanFieldDouble == 0.0d) {
                                                                        cls2 = cls;
                                                                        if (jSONLexerBase.matchStat == 5) {
                                                                            obj4 = null;
                                                                            if (jSONLexerBase.matchStat <= 0) {
                                                                                if (jSONLexerBase.matchStat == -2) {
                                                                                }
                                                                                z3 = false;
                                                                                z2 = false;
                                                                                if (z3) {
                                                                                }
                                                                                if (obj3 == null) {
                                                                                }
                                                                                parseContext2 = parseContext4;
                                                                                obj3 = obj3;
                                                                                hashMap3 = hashMap5;
                                                                                iArr2 = iArr2;
                                                                                hashMap2 = hashMap3;
                                                                                if (z3) {
                                                                                }
                                                                                i11 = i3 + 1;
                                                                                i8 = 16;
                                                                                hashMap5 = hashMap;
                                                                            }
                                                                            z3 = true;
                                                                            z2 = true;
                                                                            if (z3) {
                                                                            }
                                                                            if (obj3 == null) {
                                                                            }
                                                                            parseContext2 = parseContext4;
                                                                            obj3 = obj3;
                                                                            hashMap3 = hashMap5;
                                                                            iArr2 = iArr2;
                                                                            hashMap2 = hashMap3;
                                                                            if (z3) {
                                                                            }
                                                                            i11 = i3 + 1;
                                                                            i8 = 16;
                                                                            hashMap5 = hashMap;
                                                                        }
                                                                    } else {
                                                                        cls2 = cls;
                                                                    }
                                                                    obj4 = Double.valueOf(scanFieldDouble);
                                                                    if (jSONLexerBase.matchStat <= 0) {
                                                                    }
                                                                    z3 = true;
                                                                    z2 = true;
                                                                    if (z3) {
                                                                    }
                                                                    if (obj3 == null) {
                                                                    }
                                                                    parseContext2 = parseContext4;
                                                                    obj3 = obj3;
                                                                    hashMap3 = hashMap5;
                                                                    iArr2 = iArr2;
                                                                    hashMap2 = hashMap3;
                                                                    if (z3) {
                                                                    }
                                                                    i11 = i3 + 1;
                                                                    i8 = 16;
                                                                    hashMap5 = hashMap;
                                                                }
                                                                cls2 = cls;
                                                                float scanFieldFloat = jSONLexerBase.scanFieldFloat(cArr);
                                                                obj4 = (scanFieldFloat == 0.0f && jSONLexerBase.matchStat == 5) ? null : Float.valueOf(scanFieldFloat);
                                                                if (jSONLexerBase.matchStat > 0) {
                                                                    z3 = true;
                                                                    z2 = true;
                                                                    if (z3) {
                                                                    }
                                                                    if (obj3 == null) {
                                                                    }
                                                                    parseContext2 = parseContext4;
                                                                    obj3 = obj3;
                                                                    hashMap3 = hashMap5;
                                                                    iArr2 = iArr2;
                                                                    hashMap2 = hashMap3;
                                                                    if (z3) {
                                                                    }
                                                                    i11 = i3 + 1;
                                                                    i8 = 16;
                                                                    hashMap5 = hashMap;
                                                                } else {
                                                                    if (jSONLexerBase.matchStat == -2) {
                                                                    }
                                                                    z3 = false;
                                                                    z2 = false;
                                                                    if (z3) {
                                                                    }
                                                                    if (obj3 == null) {
                                                                    }
                                                                    parseContext2 = parseContext4;
                                                                    obj3 = obj3;
                                                                    hashMap3 = hashMap5;
                                                                    iArr2 = iArr2;
                                                                    hashMap2 = hashMap3;
                                                                    if (z3) {
                                                                    }
                                                                    i11 = i3 + 1;
                                                                    i8 = 16;
                                                                    hashMap5 = hashMap;
                                                                }
                                                            }
                                                            cls2 = cls;
                                                            obj4 = jSONLexerBase.matchStat == 5 ? null : Boolean.valueOf(jSONLexerBase.scanFieldBoolean(cArr));
                                                            if (jSONLexerBase.matchStat > 0) {
                                                                z3 = true;
                                                                z2 = true;
                                                                if (z3) {
                                                                }
                                                                if (obj3 == null) {
                                                                }
                                                                parseContext2 = parseContext4;
                                                                obj3 = obj3;
                                                                hashMap3 = hashMap5;
                                                                iArr2 = iArr2;
                                                                hashMap2 = hashMap3;
                                                                if (z3) {
                                                                }
                                                                i11 = i3 + 1;
                                                                i8 = 16;
                                                                hashMap5 = hashMap;
                                                            } else {
                                                                if (jSONLexerBase.matchStat == -2) {
                                                                }
                                                                z3 = false;
                                                                z2 = false;
                                                                if (z3) {
                                                                }
                                                                if (obj3 == null) {
                                                                }
                                                                parseContext2 = parseContext4;
                                                                obj3 = obj3;
                                                                hashMap3 = hashMap5;
                                                                iArr2 = iArr2;
                                                                hashMap2 = hashMap3;
                                                                if (z3) {
                                                                }
                                                                i11 = i3 + 1;
                                                                i8 = 16;
                                                                hashMap5 = hashMap;
                                                            }
                                                        }
                                                        i10++;
                                                        i3 = i2;
                                                        str3 = str3;
                                                        context = context;
                                                        hashMap = hashMap5;
                                                    }
                                                    i11 = i3 + 1;
                                                    i8 = 16;
                                                    hashMap5 = hashMap;
                                                }
                                                cls2 = cls;
                                                long scanFieldLong = jSONLexerBase.scanFieldLong(cArr);
                                                obj4 = (scanFieldLong == 0 && jSONLexerBase.matchStat == 5) ? null : Long.valueOf(scanFieldLong);
                                                if (jSONLexerBase.matchStat > 0) {
                                                    z3 = true;
                                                    z2 = true;
                                                    if (z3) {
                                                    }
                                                    if (obj3 == null) {
                                                    }
                                                    parseContext2 = parseContext4;
                                                    obj3 = obj3;
                                                    hashMap3 = hashMap5;
                                                    iArr2 = iArr2;
                                                    hashMap2 = hashMap3;
                                                    if (z3) {
                                                    }
                                                    i11 = i3 + 1;
                                                    i8 = 16;
                                                    hashMap5 = hashMap;
                                                } else {
                                                    if (jSONLexerBase.matchStat == -2) {
                                                        i10++;
                                                        i3 = i2;
                                                        str3 = str3;
                                                        context = context;
                                                        hashMap = hashMap5;
                                                        i11 = i3 + 1;
                                                        i8 = 16;
                                                        hashMap5 = hashMap;
                                                    }
                                                    z3 = false;
                                                    z2 = false;
                                                    if (z3) {
                                                    }
                                                    if (obj3 == null) {
                                                    }
                                                    parseContext2 = parseContext4;
                                                    obj3 = obj3;
                                                    hashMap3 = hashMap5;
                                                    iArr2 = iArr2;
                                                    hashMap2 = hashMap3;
                                                    if (z3) {
                                                    }
                                                    i11 = i3 + 1;
                                                    i8 = 16;
                                                    hashMap5 = hashMap;
                                                }
                                            } catch (Throwable th11) {
                                                th = th11;
                                                parseContext3 = parseContext4;
                                                context = context;
                                                if (parseContext3 != null) {
                                                }
                                                defaultJSONParser.setContext(context);
                                                throw th;
                                            }
                                        }
                                        cls2 = cls;
                                        int scanFieldInt = jSONLexerBase.scanFieldInt(cArr);
                                        obj4 = (scanFieldInt == 0 && jSONLexerBase.matchStat == 5) ? null : Integer.valueOf(scanFieldInt);
                                        if (jSONLexerBase.matchStat > 0) {
                                            z3 = true;
                                            z2 = true;
                                            if (z3) {
                                            }
                                            if (obj3 == null) {
                                            }
                                            parseContext2 = parseContext4;
                                            obj3 = obj3;
                                            hashMap3 = hashMap5;
                                            iArr2 = iArr2;
                                            hashMap2 = hashMap3;
                                            if (z3) {
                                            }
                                            i11 = i3 + 1;
                                            i8 = 16;
                                            hashMap5 = hashMap;
                                        }
                                    } else {
                                        obj3 = obj3;
                                    }
                                    cls2 = cls;
                                    obj4 = null;
                                    z3 = true;
                                    z2 = false;
                                    if (z3) {
                                    }
                                    if (obj3 == null) {
                                    }
                                    parseContext2 = parseContext4;
                                    obj3 = obj3;
                                    hashMap3 = hashMap5;
                                    iArr2 = iArr2;
                                    hashMap2 = hashMap3;
                                    if (z3) {
                                    }
                                    i11 = i3 + 1;
                                    i8 = 16;
                                    hashMap5 = hashMap;
                                } catch (Throwable th12) {
                                    th = th12;
                                    obj3 = obj3;
                                }
                            } else {
                                obj3 = obj3;
                                iArr2 = iArr2;
                            }
                            cls2 = cls;
                            obj4 = null;
                            z3 = false;
                            z2 = false;
                            if (z3) {
                            }
                            if (obj3 == null) {
                            }
                            parseContext2 = parseContext4;
                            obj3 = obj3;
                            hashMap3 = hashMap5;
                            iArr2 = iArr2;
                            hashMap2 = hashMap3;
                            if (z3) {
                            }
                            i11 = i3 + 1;
                            i8 = 16;
                            hashMap5 = hashMap;
                        } catch (Throwable th13) {
                            th = th13;
                            parseContext3 = parseContext4;
                            parseContext = context;
                            obj3 = obj3;
                        }
                    }
                } catch (Throwable th14) {
                    th = th14;
                    context = context;
                    obj3 = obj2;
                }
            } else if (jSONLexerBase.isBlankInput()) {
                defaultJSONParser.setContext(context);
                return null;
            } else {
                if (i7 == 4) {
                    String stringVal3 = jSONLexerBase.stringVal();
                    if (stringVal3.length() == 0) {
                        jSONLexerBase.nextToken();
                        defaultJSONParser.setContext(context);
                        return null;
                    } else if (this.beanInfo.jsonType != null) {
                        for (Class<?> cls4 : this.beanInfo.jsonType.seeAlso()) {
                            if (Enum.class.isAssignableFrom(cls4)) {
                                try {
                                    T t4 = (T) Enum.valueOf(cls4, stringVal3);
                                    defaultJSONParser.setContext(context);
                                    return t4;
                                } catch (IllegalArgumentException unused) {
                                    continue;
                                }
                            }
                        }
                    }
                }
                if (i7 == 14 && jSONLexerBase.getCurrent() == ']') {
                    jSONLexerBase.next();
                    jSONLexerBase.nextToken();
                    defaultJSONParser.setContext(context);
                    return null;
                }
                if (this.beanInfo.factoryMethod != null && this.beanInfo.fields.length == 1) {
                    try {
                        FieldInfo fieldInfo2 = this.beanInfo.fields[0];
                        if (fieldInfo2.fieldClass == Integer.class) {
                            if (i7 == 2) {
                                int intValue = jSONLexerBase.intValue();
                                jSONLexerBase.nextToken();
                                T t5 = (T) createFactoryInstance(config, Integer.valueOf(intValue));
                                defaultJSONParser.setContext(context);
                                return t5;
                            }
                        } else if (fieldInfo2.fieldClass == String.class && i7 == 4) {
                            String stringVal4 = jSONLexerBase.stringVal();
                            jSONLexerBase.nextToken();
                            T t6 = (T) createFactoryInstance(config, stringVal4);
                            defaultJSONParser.setContext(context);
                            return t6;
                        }
                    } catch (Exception e) {
                        throw new JSONException(e.getMessage(), e);
                    }
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("syntax error, expect {, actual ");
                sb2.append(jSONLexerBase.tokenName());
                sb2.append(", pos ");
                sb2.append(jSONLexerBase.pos());
                if (obj instanceof String) {
                    sb2.append(", fieldName ");
                    sb2.append(obj);
                }
                sb2.append(", fastjson-version ");
                sb2.append(JSON.VERSION);
                throw new JSONException(sb2.toString());
            }
        } catch (Throwable th15) {
            th = th15;
            obj3 = obj2;
            context = context;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007b A[LOOP:2: B:24:0x0079->B:25:0x007b, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JavaBeanDeserializer(ParserConfig parserConfig, JavaBeanInfo javaBeanInfo) {
        ParserConfig.AutoTypeCheckHandler autoTypeCheckHandler;
        int length;
        int i;
        int i2;
        int length2;
        String[] strArr;
        this.clazz = javaBeanInfo.clazz;
        this.beanInfo = javaBeanInfo;
        JSONType jSONType = javaBeanInfo.jsonType;
        if (!(jSONType == null || jSONType.autoTypeCheckHandler() == ParserConfig.AutoTypeCheckHandler.class)) {
            try {
                autoTypeCheckHandler = (ParserConfig.AutoTypeCheckHandler) javaBeanInfo.jsonType.autoTypeCheckHandler().newInstance();
            } catch (Exception unused) {
            }
            this.autoTypeCheckHandler = autoTypeCheckHandler;
            FieldInfo[] fieldInfoArr = javaBeanInfo.sortedFields;
            this.sortedFieldDeserializers = new FieldDeserializer[fieldInfoArr.length];
            length = fieldInfoArr.length;
            HashMap hashMap = null;
            i2 = 0;
            while (i2 < length) {
                FieldInfo fieldInfo = javaBeanInfo.sortedFields[i2];
                FieldDeserializer createFieldDeserializer = parserConfig.createFieldDeserializer(parserConfig, javaBeanInfo, fieldInfo);
                this.sortedFieldDeserializers[i2] = createFieldDeserializer;
                if (length > 128) {
                    if (this.fieldDeserializerMap == null) {
                        this.fieldDeserializerMap = new HashMap();
                    }
                    this.fieldDeserializerMap.put(fieldInfo.name, createFieldDeserializer);
                }
                HashMap hashMap2 = hashMap;
                for (String str : fieldInfo.alternateNames) {
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                    }
                    hashMap2.put(str, createFieldDeserializer);
                }
                i2++;
                hashMap = hashMap2;
            }
            this.alterNameFieldDeserializers = hashMap;
            FieldInfo[] fieldInfoArr2 = javaBeanInfo.fields;
            this.fieldDeserializers = new FieldDeserializer[fieldInfoArr2.length];
            length2 = fieldInfoArr2.length;
            for (i = 0; i < length2; i++) {
                this.fieldDeserializers[i] = getFieldDeserializer(javaBeanInfo.fields[i].name);
            }
        }
        autoTypeCheckHandler = null;
        this.autoTypeCheckHandler = autoTypeCheckHandler;
        FieldInfo[] fieldInfoArr3 = javaBeanInfo.sortedFields;
        this.sortedFieldDeserializers = new FieldDeserializer[fieldInfoArr3.length];
        length = fieldInfoArr3.length;
        HashMap hashMap3 = null;
        i2 = 0;
        while (i2 < length) {
        }
        this.alterNameFieldDeserializers = hashMap3;
        FieldInfo[] fieldInfoArr22 = javaBeanInfo.fields;
        this.fieldDeserializers = new FieldDeserializer[fieldInfoArr22.length];
        length2 = fieldInfoArr22.length;
        while (i < length2) {
        }
    }

    public FieldDeserializer getFieldDeserializer(long j) {
        int i = 0;
        if (this.hashArray == null) {
            long[] jArr = new long[this.sortedFieldDeserializers.length];
            int i2 = 0;
            while (true) {
                FieldDeserializer[] fieldDeserializerArr = this.sortedFieldDeserializers;
                if (i2 >= fieldDeserializerArr.length) {
                    break;
                }
                jArr[i2] = TypeUtils.fnv1a_64(fieldDeserializerArr[i2].fieldInfo.name);
                i2++;
            }
            Arrays.sort(jArr);
            this.hashArray = jArr;
        }
        int binarySearch = Arrays.binarySearch(this.hashArray, j);
        if (binarySearch < 0) {
            return null;
        }
        if (this.hashArrayMapping == null) {
            short[] sArr = new short[this.hashArray.length];
            Arrays.fill(sArr, (short) -1);
            while (true) {
                FieldDeserializer[] fieldDeserializerArr2 = this.sortedFieldDeserializers;
                if (i >= fieldDeserializerArr2.length) {
                    break;
                }
                int binarySearch2 = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(fieldDeserializerArr2[i].fieldInfo.name));
                if (binarySearch2 >= 0) {
                    sArr[binarySearch2] = (short) i;
                }
                i++;
            }
            this.hashArrayMapping = sArr;
        }
        short s = this.hashArrayMapping[binarySearch];
        if (s != -1) {
            return this.sortedFieldDeserializers[s];
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0069, code lost:
        if (r6.method != null) goto L_0x0111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006b, code lost:
        r9 = r7.getType();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
        if (r9 != java.lang.Boolean.TYPE) goto L_0x0083;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0075, code lost:
        if (r1 != java.lang.Boolean.FALSE) goto L_0x007b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0077, code lost:
        r7.setBoolean(r0, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007d, code lost:
        if (r1 != java.lang.Boolean.TRUE) goto L_0x0111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007f, code lost:
        r7.setBoolean(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0085, code lost:
        if (r9 != java.lang.Integer.TYPE) goto L_0x0095;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0089, code lost:
        if ((r1 instanceof java.lang.Number) == false) goto L_0x0111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008b, code lost:
        r7.setInt(r0, ((java.lang.Number) r1).intValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0097, code lost:
        if (r9 != java.lang.Long.TYPE) goto L_0x00a8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009b, code lost:
        if ((r1 instanceof java.lang.Number) == false) goto L_0x0111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009d, code lost:
        r7.setLong(r0, ((java.lang.Number) r1).longValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ac, code lost:
        if (r9 != java.lang.Float.TYPE) goto L_0x00d7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b0, code lost:
        if ((r1 instanceof java.lang.Number) == false) goto L_0x00bd;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b2, code lost:
        r7.setFloat(r0, ((java.lang.Number) r1).floatValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00bf, code lost:
        if ((r1 instanceof java.lang.String) == false) goto L_0x0111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c1, code lost:
        r1 = (java.lang.String) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c7, code lost:
        if (r1.length() > 10) goto L_0x00ce;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c9, code lost:
        r1 = com.alibaba.fastjson.util.TypeUtils.parseFloat(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ce, code lost:
        r1 = java.lang.Float.parseFloat(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d2, code lost:
        r7.setFloat(r0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00d9, code lost:
        if (r9 != java.lang.Double.TYPE) goto L_0x0104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00dd, code lost:
        if ((r1 instanceof java.lang.Number) == false) goto L_0x00ea;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00df, code lost:
        r7.setDouble(r0, ((java.lang.Number) r1).doubleValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ec, code lost:
        if ((r1 instanceof java.lang.String) == false) goto L_0x0111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00ee, code lost:
        r1 = (java.lang.String) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f4, code lost:
        if (r1.length() > 10) goto L_0x00fb;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00f6, code lost:
        r5 = com.alibaba.fastjson.util.TypeUtils.parseDouble(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00fb, code lost:
        r5 = java.lang.Double.parseDouble(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00ff, code lost:
        r7.setDouble(r0, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0104, code lost:
        if (r1 == null) goto L_0x0111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x010a, code lost:
        if (r8 != r1.getClass()) goto L_0x0111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x010c, code lost:
        r7.set(r0, r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object createInstance(Map<String, Object> map, ParserConfig parserConfig) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        boolean z;
        Constructor<?> constructor;
        Integer num;
        Object obj;
        JavaBeanInfo javaBeanInfo = this.beanInfo;
        if (javaBeanInfo.creatorConstructor == null && javaBeanInfo.factoryMethod == null) {
            Object createInstance = createInstance((DefaultJSONParser) null, this.clazz);
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                Object value = entry.getValue();
                FieldDeserializer smartMatch = smartMatch(entry.getKey());
                if (smartMatch != null) {
                    FieldInfo fieldInfo = smartMatch.fieldInfo;
                    Field field = fieldInfo.field;
                    Type type = fieldInfo.fieldType;
                    Class<?> cls = fieldInfo.fieldClass;
                    JSONField annotation = fieldInfo.getAnnotation();
                    if (fieldInfo.declaringClass == null || (cls.isInstance(value) && (annotation == null || annotation.deserializeUsing() == Void.class))) {
                        String str = fieldInfo.format;
                        if (str != null && type == Date.class) {
                            obj = TypeUtils.castToDate(value, str);
                        } else if (str != null && (type instanceof Class) && ((Class) type).getName().equals("java.time.LocalDateTime")) {
                            obj = Jdk8DateCodec.castToLocalDateTime(value, str);
                        } else if (type instanceof ParameterizedType) {
                            obj = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                        } else {
                            obj = TypeUtils.cast(value, type, parserConfig);
                        }
                        smartMatch.setValue(createInstance, obj);
                    } else {
                        smartMatch.parseField(new DefaultJSONParser(JSON.toJSONString(value)), createInstance, type, null);
                    }
                }
            }
            Method method = this.beanInfo.buildMethod;
            if (method == null) {
                return createInstance;
            }
            try {
                return method.invoke(createInstance, new Object[0]);
            } catch (Exception e) {
                throw new JSONException("build object error", e);
            }
        } else {
            FieldInfo[] fieldInfoArr = this.beanInfo.fields;
            int length = fieldInfoArr.length;
            Object[] objArr = new Object[length];
            HashMap hashMap = null;
            for (int i = 0; i < length; i++) {
                FieldInfo fieldInfo2 = fieldInfoArr[i];
                boolean z2 = map.get(fieldInfo2.name);
                if (z2 == null) {
                    Class<?> cls2 = fieldInfo2.fieldClass;
                    if (cls2 == Integer.TYPE) {
                        z2 = 0;
                    } else if (cls2 == Long.TYPE) {
                        z2 = 0L;
                    } else if (cls2 == Short.TYPE) {
                        z2 = (short) 0;
                    } else if (cls2 == Byte.TYPE) {
                        z2 = (byte) 0;
                    } else if (cls2 == Float.TYPE) {
                        z2 = Float.valueOf(0.0f);
                    } else if (cls2 == Double.TYPE) {
                        z2 = Double.valueOf(0.0d);
                    } else if (cls2 == Character.TYPE) {
                        z2 = '0';
                    } else if (cls2 == Boolean.TYPE) {
                        z2 = false;
                    }
                    if (hashMap == null) {
                        hashMap = new HashMap();
                    }
                    hashMap.put(fieldInfo2.name, Integer.valueOf(i));
                }
                objArr[i] = z2;
            }
            if (hashMap != null) {
                for (Map.Entry<String, Object> entry2 : map.entrySet()) {
                    Object value2 = entry2.getValue();
                    FieldDeserializer smartMatch2 = smartMatch(entry2.getKey());
                    if (!(smartMatch2 == null || (num = (Integer) hashMap.get(smartMatch2.fieldInfo.name)) == null)) {
                        objArr[num.intValue()] = value2;
                    }
                }
            }
            JavaBeanInfo javaBeanInfo2 = this.beanInfo;
            if (javaBeanInfo2.creatorConstructor != null) {
                if (javaBeanInfo2.f21350kotlin) {
                    z = false;
                    for (int i2 = 0; i2 < objArr.length; i2++) {
                        Object obj2 = objArr[i2];
                        if (obj2 == null) {
                            FieldInfo[] fieldInfoArr2 = this.beanInfo.fields;
                            if (fieldInfoArr2 != null && i2 < fieldInfoArr2.length && fieldInfoArr2[i2].fieldClass == String.class) {
                                z = true;
                            }
                        } else {
                            Class<?> cls3 = obj2.getClass();
                            FieldInfo[] fieldInfoArr3 = this.beanInfo.fields;
                            if (cls3 != fieldInfoArr3[i2].fieldClass) {
                                objArr[i2] = TypeUtils.cast(obj2, (Class<Object>) fieldInfoArr3[i2].fieldClass, parserConfig);
                            }
                        }
                    }
                } else {
                    z = false;
                }
                if (!z || (constructor = this.beanInfo.kotlinDefaultConstructor) == null) {
                    try {
                        return this.beanInfo.creatorConstructor.newInstance(objArr);
                    } catch (Exception e2) {
                        throw new JSONException("create instance error, " + this.beanInfo.creatorConstructor.toGenericString(), e2);
                    }
                } else {
                    try {
                        Object newInstance = constructor.newInstance(new Object[0]);
                        for (int i3 = 0; i3 < objArr.length; i3++) {
                            Object obj3 = objArr[i3];
                            if (!(obj3 == null || this.beanInfo.fields == null || i3 >= this.beanInfo.fields.length)) {
                                this.beanInfo.fields[i3].set(newInstance, obj3);
                            }
                        }
                        return newInstance;
                    } catch (Exception e3) {
                        throw new JSONException("create instance error, " + this.beanInfo.creatorConstructor.toGenericString(), e3);
                    }
                }
            } else {
                Method method2 = javaBeanInfo2.factoryMethod;
                if (method2 == null) {
                    return null;
                }
                try {
                    return method2.invoke(null, objArr);
                } catch (Exception e4) {
                    throw new JSONException("create factory method error, " + this.beanInfo.factoryMethod.toString(), e4);
                }
            }
        }
    }
}
