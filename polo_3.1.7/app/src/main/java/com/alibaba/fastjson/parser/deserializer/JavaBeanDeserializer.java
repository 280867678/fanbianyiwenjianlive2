package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.JSONLexerBase;
import com.alibaba.fastjson.parser.ParseContext;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.JavaBeanInfo;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Map;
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

    public static boolean isSetFlag(int i2, int[] iArr) {
        if (iArr == null) {
            return false;
        }
        int i3 = i2 / 32;
        int i4 = i2 % 32;
        if (i3 < iArr.length) {
            if (((1 << i4) & iArr[i3]) != 0) {
                return true;
            }
        }
        return false;
    }

    public static void parseArray(Collection collection, ObjectDeserializer objectDeserializer, DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        JSONLexerBase jSONLexerBase = (JSONLexerBase) defaultJSONParser.lexer;
        int i2 = jSONLexerBase.token();
        if (i2 == 8) {
            jSONLexerBase.nextToken(16);
            jSONLexerBase.token();
            return;
        }
        if (i2 != 14) {
            defaultJSONParser.throwException(i2);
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
        int i3 = 0;
        while (true) {
            collection.add(objectDeserializer.deserialze(defaultJSONParser, type, Integer.valueOf(i3)));
            i3++;
            if (jSONLexerBase.token() != 16) {
                break;
            } else if (jSONLexerBase.getCurrent() == '[') {
                jSONLexerBase.next();
                jSONLexerBase.setToken(14);
            } else {
                jSONLexerBase.nextToken(14);
            }
        }
        int i4 = jSONLexerBase.token();
        if (i4 != 15) {
            defaultJSONParser.throwException(i4);
        }
        if (jSONLexerBase.getCurrent() == ',') {
            jSONLexerBase.next();
            jSONLexerBase.setToken(16);
            return;
        }
        jSONLexerBase.nextToken(16);
    }

    public void check(JSONLexer jSONLexer, int i2) {
        if (jSONLexer.token() != i2) {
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
                        } catch (Exception e2) {
                            throw new JSONException("create instance error, class " + this.clazz.getName(), e2);
                        }
                    }
                }
            }
            return obj;
        } catch (JSONException e3) {
            throw e3;
        } catch (Exception e4) {
            throw new JSONException("create instance error, class " + this.clazz.getName(), e4);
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
            int i2 = 0;
            int length = this.sortedFieldDeserializers.length;
            while (true) {
                int i3 = 16;
                if (i2 >= length) {
                    break;
                }
                char c2 = i2 == length + (-1) ? ']' : ',';
                FieldDeserializer fieldDeserializer = this.sortedFieldDeserializers[i2];
                Class<?> cls = fieldDeserializer.fieldInfo.fieldClass;
                if (cls == Integer.TYPE) {
                    fieldDeserializer.setValue((Object) t, jSONLexer.scanInt(c2));
                } else if (cls == String.class) {
                    fieldDeserializer.setValue((Object) t, jSONLexer.scanString(c2));
                } else if (cls == Long.TYPE) {
                    fieldDeserializer.setValue(t, jSONLexer.scanLong(c2));
                } else if (cls.isEnum()) {
                    char current = jSONLexer.getCurrent();
                    if (current == '\"' || current == 'n') {
                        r1 = jSONLexer.scanEnum(cls, defaultJSONParser.getSymbolTable(), c2);
                    } else if (current < '0' || current > '9') {
                        r1 = scanEnum(jSONLexer, c2);
                    } else {
                        r1 = ((EnumDeserializer) ((DefaultFieldDeserializer) fieldDeserializer).getFieldValueDeserilizer(defaultJSONParser.getConfig())).valueOf(jSONLexer.scanInt(c2));
                    }
                    fieldDeserializer.setValue(t, r1);
                } else if (cls == Boolean.TYPE) {
                    fieldDeserializer.setValue(t, jSONLexer.scanBoolean(c2));
                } else if (cls == Float.TYPE) {
                    fieldDeserializer.setValue(t, Float.valueOf(jSONLexer.scanFloat(c2)));
                } else if (cls == Double.TYPE) {
                    fieldDeserializer.setValue(t, Double.valueOf(jSONLexer.scanDouble(c2)));
                } else if (cls == Date.class && jSONLexer.getCurrent() == '1') {
                    fieldDeserializer.setValue(t, new Date(jSONLexer.scanLong(c2)));
                } else if (cls == BigDecimal.class) {
                    fieldDeserializer.setValue(t, jSONLexer.scanDecimal(c2));
                } else {
                    jSONLexer.nextToken(14);
                    FieldInfo fieldInfo = fieldDeserializer.fieldInfo;
                    fieldDeserializer.setValue(t, defaultJSONParser.parseObject(fieldInfo.fieldType, fieldInfo.name));
                    if (jSONLexer.token() == 15) {
                        break;
                    }
                    if (c2 == ']') {
                        i3 = 15;
                    }
                    check(jSONLexer, i3);
                }
                i2++;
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

    public Type getFieldType(int i2) {
        return this.sortedFieldDeserializers[i2].fieldInfo.fieldType;
    }

    public boolean parseField(DefaultJSONParser defaultJSONParser, String str, Object obj, Type type, Map<String, Object> map) {
        return parseField(defaultJSONParser, str, obj, type, map, null);
    }

    public Object parseRest(DefaultJSONParser defaultJSONParser, Type type, Object obj, Object obj2, int i2) {
        return parseRest(defaultJSONParser, type, obj, obj2, i2, new int[0]);
    }

    public Enum<?> scanEnum(JSONLexer jSONLexer, char c2) {
        throw new JSONException("illegal enum. " + jSONLexer.info());
    }

    public FieldDeserializer smartMatch(String str) {
        return smartMatch(str, null);
    }

    public JavaBeanDeserializer(ParserConfig parserConfig, Class<?> cls, Type type) {
        this(parserConfig, JavaBeanInfo.build(cls, type, parserConfig.propertyNamingStrategy, parserConfig.fieldBased, parserConfig.compatibleWithJavaBean, parserConfig.isJacksonCompatible()));
    }

    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj, int i2) {
        return (T) deserialze(defaultJSONParser, type, obj, null, i2, null);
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
        int i2 = 0;
        int length = this.sortedFieldDeserializers.length - 1;
        while (i2 <= length) {
            int i3 = (i2 + length) >>> 1;
            int compareTo = this.sortedFieldDeserializers[i3].fieldInfo.name.compareTo(str);
            if (compareTo < 0) {
                i2 = i3 + 1;
            } else if (compareTo > 0) {
                length = i3 - 1;
            } else if (isSetFlag(i3, iArr)) {
                return null;
            } else {
                return this.sortedFieldDeserializers[i3];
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean parseField(com.alibaba.fastjson.parser.DefaultJSONParser r22, java.lang.String r23, java.lang.Object r24, java.lang.reflect.Type r25, java.util.Map<java.lang.String, java.lang.Object> r26, int[] r27) {
        /*
            Method dump skipped, instructions count: 594
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer.parseField(com.alibaba.fastjson.parser.DefaultJSONParser, java.lang.String, java.lang.Object, java.lang.reflect.Type, java.util.Map, int[]):boolean");
    }

    public Object parseRest(DefaultJSONParser defaultJSONParser, Type type, Object obj, Object obj2, int i2, int[] iArr) {
        return deserialze(defaultJSONParser, type, obj, obj2, i2, iArr);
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.alibaba.fastjson.parser.deserializer.FieldDeserializer smartMatch(java.lang.String r11, int[] r12) {
        /*
            r10 = this;
            r0 = 0
            if (r11 != 0) goto L_0x0004
            return r0
        L_0x0004:
            com.alibaba.fastjson.parser.deserializer.FieldDeserializer r1 = r10.getFieldDeserializer(r11, r12)
            if (r1 != 0) goto L_0x00b3
            long[] r2 = r10.smartMatchHashArray
            r3 = 0
            if (r2 != 0) goto L_0x002a
            com.alibaba.fastjson.parser.deserializer.FieldDeserializer[] r2 = r10.sortedFieldDeserializers
            int r2 = r2.length
            long[] r2 = new long[r2]
            r4 = 0
        L_0x0015:
            com.alibaba.fastjson.parser.deserializer.FieldDeserializer[] r5 = r10.sortedFieldDeserializers
            int r6 = r5.length
            if (r4 >= r6) goto L_0x0025
            r5 = r5[r4]
            com.alibaba.fastjson.util.FieldInfo r5 = r5.fieldInfo
            long r5 = r5.nameHashCode
            r2[r4] = r5
            int r4 = r4 + 1
            goto L_0x0015
        L_0x0025:
            java.util.Arrays.sort(r2)
            r10.smartMatchHashArray = r2
        L_0x002a:
            long r4 = com.alibaba.fastjson.util.TypeUtils.fnv1a_64_lower(r11)
            long[] r2 = r10.smartMatchHashArray
            int r2 = java.util.Arrays.binarySearch(r2, r4)
            if (r2 >= 0) goto L_0x0040
            long r4 = com.alibaba.fastjson.util.TypeUtils.fnv1a_64_extract(r11)
            long[] r2 = r10.smartMatchHashArray
            int r2 = java.util.Arrays.binarySearch(r2, r4)
        L_0x0040:
            if (r2 >= 0) goto L_0x005a
            java.lang.String r4 = "is"
            boolean r4 = r11.startsWith(r4)
            if (r4 == 0) goto L_0x005b
            r2 = 2
            java.lang.String r11 = r11.substring(r2)
            long r5 = com.alibaba.fastjson.util.TypeUtils.fnv1a_64_extract(r11)
            long[] r11 = r10.smartMatchHashArray
            int r2 = java.util.Arrays.binarySearch(r11, r5)
            goto L_0x005b
        L_0x005a:
            r4 = 0
        L_0x005b:
            if (r2 < 0) goto L_0x0096
            short[] r11 = r10.smartMatchHashArrayMapping
            r5 = -1
            if (r11 != 0) goto L_0x0085
            long[] r11 = r10.smartMatchHashArray
            int r11 = r11.length
            short[] r11 = new short[r11]
            java.util.Arrays.fill(r11, r5)
        L_0x006a:
            com.alibaba.fastjson.parser.deserializer.FieldDeserializer[] r6 = r10.sortedFieldDeserializers
            int r7 = r6.length
            if (r3 >= r7) goto L_0x0083
            long[] r7 = r10.smartMatchHashArray
            r6 = r6[r3]
            com.alibaba.fastjson.util.FieldInfo r6 = r6.fieldInfo
            long r8 = r6.nameHashCode
            int r6 = java.util.Arrays.binarySearch(r7, r8)
            if (r6 < 0) goto L_0x0080
            short r7 = (short) r3
            r11[r6] = r7
        L_0x0080:
            int r3 = r3 + 1
            goto L_0x006a
        L_0x0083:
            r10.smartMatchHashArrayMapping = r11
        L_0x0085:
            short[] r11 = r10.smartMatchHashArrayMapping
            short r11 = r11[r2]
            if (r11 == r5) goto L_0x0096
            boolean r12 = isSetFlag(r11, r12)
            if (r12 != 0) goto L_0x0096
            com.alibaba.fastjson.parser.deserializer.FieldDeserializer[] r12 = r10.sortedFieldDeserializers
            r11 = r12[r11]
            goto L_0x0097
        L_0x0096:
            r11 = r1
        L_0x0097:
            if (r11 == 0) goto L_0x00b4
            com.alibaba.fastjson.util.FieldInfo r12 = r11.fieldInfo
            int r1 = r12.parserFeatures
            com.alibaba.fastjson.parser.Feature r2 = com.alibaba.fastjson.parser.Feature.DisableFieldSmartMatch
            int r2 = r2.mask
            r1 = r1 & r2
            if (r1 == 0) goto L_0x00a5
            return r0
        L_0x00a5:
            java.lang.Class<?> r12 = r12.fieldClass
            if (r4 == 0) goto L_0x00b4
            java.lang.Class r1 = java.lang.Boolean.TYPE
            if (r12 == r1) goto L_0x00b4
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            if (r12 == r1) goto L_0x00b4
            r11 = r0
            goto L_0x00b4
        L_0x00b3:
            r11 = r1
        L_0x00b4:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer.smartMatch(java.lang.String, int[]):com.alibaba.fastjson.parser.deserializer.FieldDeserializer");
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
        if (r31.beanInfo.f101kotlin == false) goto L_0x085c;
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> T deserialze(com.alibaba.fastjson.parser.DefaultJSONParser r32, java.lang.reflect.Type r33, java.lang.Object r34, java.lang.Object r35, int r36, int[] r37) {
        /*
            Method dump skipped, instructions count: 2509
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer.deserialze(com.alibaba.fastjson.parser.DefaultJSONParser, java.lang.reflect.Type, java.lang.Object, java.lang.Object, int, int[]):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007b A[LOOP:2: B:24:0x0079->B:25:0x007b, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public JavaBeanDeserializer(com.alibaba.fastjson.parser.ParserConfig r10, com.alibaba.fastjson.util.JavaBeanInfo r11) {
        /*
            r9 = this;
            r9.<init>()
            java.lang.Class<?> r0 = r11.clazz
            r9.clazz = r0
            r9.beanInfo = r11
            com.alibaba.fastjson.annotation.JSONType r0 = r11.jsonType
            r1 = 0
            if (r0 == 0) goto L_0x0023
            java.lang.Class r0 = r0.autoTypeCheckHandler()
            java.lang.Class<com.alibaba.fastjson.parser.ParserConfig$AutoTypeCheckHandler> r2 = com.alibaba.fastjson.parser.ParserConfig.AutoTypeCheckHandler.class
            if (r0 == r2) goto L_0x0023
            com.alibaba.fastjson.annotation.JSONType r0 = r11.jsonType     // Catch: Exception -> 0x0023
            java.lang.Class r0 = r0.autoTypeCheckHandler()     // Catch: Exception -> 0x0023
            java.lang.Object r0 = r0.newInstance()     // Catch: Exception -> 0x0023
            com.alibaba.fastjson.parser.ParserConfig$AutoTypeCheckHandler r0 = (com.alibaba.fastjson.parser.ParserConfig.AutoTypeCheckHandler) r0     // Catch: Exception -> 0x0023
            goto L_0x0024
        L_0x0023:
            r0 = r1
        L_0x0024:
            r9.autoTypeCheckHandler = r0
            com.alibaba.fastjson.util.FieldInfo[] r0 = r11.sortedFields
            int r2 = r0.length
            com.alibaba.fastjson.parser.deserializer.FieldDeserializer[] r2 = new com.alibaba.fastjson.parser.deserializer.FieldDeserializer[r2]
            r9.sortedFieldDeserializers = r2
            int r0 = r0.length
            r2 = 0
            r3 = r1
            r1 = 0
        L_0x0031:
            if (r1 >= r0) goto L_0x006f
            com.alibaba.fastjson.util.FieldInfo[] r4 = r11.sortedFields
            r4 = r4[r1]
            com.alibaba.fastjson.parser.deserializer.FieldDeserializer r5 = r10.createFieldDeserializer(r10, r11, r4)
            com.alibaba.fastjson.parser.deserializer.FieldDeserializer[] r6 = r9.sortedFieldDeserializers
            r6[r1] = r5
            r6 = 128(0x80, float:1.794E-43)
            if (r0 <= r6) goto L_0x0055
            java.util.Map<java.lang.String, com.alibaba.fastjson.parser.deserializer.FieldDeserializer> r6 = r9.fieldDeserializerMap
            if (r6 != 0) goto L_0x004e
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            r9.fieldDeserializerMap = r6
        L_0x004e:
            java.util.Map<java.lang.String, com.alibaba.fastjson.parser.deserializer.FieldDeserializer> r6 = r9.fieldDeserializerMap
            java.lang.String r7 = r4.name
            r6.put(r7, r5)
        L_0x0055:
            java.lang.String[] r4 = r4.alternateNames
            int r6 = r4.length
            r7 = r3
            r3 = 0
        L_0x005a:
            if (r3 >= r6) goto L_0x006b
            r8 = r4[r3]
            if (r7 != 0) goto L_0x0065
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
        L_0x0065:
            r7.put(r8, r5)
            int r3 = r3 + 1
            goto L_0x005a
        L_0x006b:
            int r1 = r1 + 1
            r3 = r7
            goto L_0x0031
        L_0x006f:
            r9.alterNameFieldDeserializers = r3
            com.alibaba.fastjson.util.FieldInfo[] r10 = r11.fields
            int r0 = r10.length
            com.alibaba.fastjson.parser.deserializer.FieldDeserializer[] r0 = new com.alibaba.fastjson.parser.deserializer.FieldDeserializer[r0]
            r9.fieldDeserializers = r0
            int r10 = r10.length
        L_0x0079:
            if (r2 >= r10) goto L_0x008c
            com.alibaba.fastjson.util.FieldInfo[] r0 = r11.fields
            r0 = r0[r2]
            java.lang.String r0 = r0.name
            com.alibaba.fastjson.parser.deserializer.FieldDeserializer r0 = r9.getFieldDeserializer(r0)
            com.alibaba.fastjson.parser.deserializer.FieldDeserializer[] r1 = r9.fieldDeserializers
            r1[r2] = r0
            int r2 = r2 + 1
            goto L_0x0079
        L_0x008c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer.<init>(com.alibaba.fastjson.parser.ParserConfig, com.alibaba.fastjson.util.JavaBeanInfo):void");
    }

    public FieldDeserializer getFieldDeserializer(long j) {
        int i2 = 0;
        if (this.hashArray == null) {
            long[] jArr = new long[this.sortedFieldDeserializers.length];
            int i3 = 0;
            while (true) {
                FieldDeserializer[] fieldDeserializerArr = this.sortedFieldDeserializers;
                if (i3 >= fieldDeserializerArr.length) {
                    break;
                }
                jArr[i3] = TypeUtils.fnv1a_64(fieldDeserializerArr[i3].fieldInfo.name);
                i3++;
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
                if (i2 >= fieldDeserializerArr2.length) {
                    break;
                }
                int binarySearch2 = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(fieldDeserializerArr2[i2].fieldInfo.name));
                if (binarySearch2 >= 0) {
                    sArr[binarySearch2] = (short) i2;
                }
                i2++;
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object createInstance(java.util.Map<java.lang.String, java.lang.Object> r13, com.alibaba.fastjson.parser.ParserConfig r14) throws java.lang.IllegalArgumentException, java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 762
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer.createInstance(java.util.Map, com.alibaba.fastjson.parser.ParserConfig):java.lang.Object");
    }
}
