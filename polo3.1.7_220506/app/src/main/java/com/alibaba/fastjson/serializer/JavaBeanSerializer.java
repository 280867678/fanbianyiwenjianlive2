package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class JavaBeanSerializer extends SerializeFilterable implements ObjectSerializer {
    public SerializeBeanInfo beanInfo;
    public final FieldSerializer[] getters;
    public volatile transient long[] hashArray;
    public volatile transient short[] hashArrayMapping;
    public final FieldSerializer[] sortedGetters;

    public JavaBeanSerializer(Class<?> cls) {
        this(cls, (Map<String, String>) null);
    }

    public static Map<String, String> createAliasMap(String... strArr) {
        HashMap hashMap = new HashMap();
        for (String str : strArr) {
            hashMap.put(str, str);
        }
        return hashMap;
    }

    public boolean applyLabel(JSONSerializer jSONSerializer, String str) {
        List<LabelFilter> list = jSONSerializer.labelFilters;
        if (list != null) {
            for (LabelFilter labelFilter : list) {
                if (!labelFilter.apply(str)) {
                    return false;
                }
            }
        }
        List<LabelFilter> list2 = this.labelFilters;
        if (list2 == null) {
            return true;
        }
        for (LabelFilter labelFilter2 : list2) {
            if (!labelFilter2.apply(str)) {
                return false;
            }
        }
        return true;
    }

    public BeanContext getBeanContext(int i) {
        return this.sortedGetters[i].fieldContext;
    }

    public Set<String> getFieldNames(Object obj) throws Exception {
        FieldSerializer[] fieldSerializerArr;
        HashSet hashSet = new HashSet();
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            if (fieldSerializer.getPropertyValueDirect(obj) != null) {
                hashSet.add(fieldSerializer.fieldInfo.name);
            }
        }
        return hashSet;
    }

    public FieldSerializer getFieldSerializer(String str) {
        if (str == null) {
            return null;
        }
        int i = 0;
        int length = this.sortedGetters.length - 1;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            int compareTo = this.sortedGetters[i2].fieldInfo.name.compareTo(str);
            if (compareTo < 0) {
                i = i2 + 1;
            } else if (compareTo <= 0) {
                return this.sortedGetters[i2];
            } else {
                length = i2 - 1;
            }
        }
        return null;
    }

    public Type getFieldType(int i) {
        return this.sortedGetters[i].fieldInfo.fieldType;
    }

    public Object getFieldValue(Object obj, String str) {
        FieldSerializer fieldSerializer = getFieldSerializer(str);
        if (fieldSerializer != null) {
            try {
                return fieldSerializer.getPropertyValue(obj);
            } catch (IllegalAccessException e) {
                throw new JSONException("getFieldValue error." + str, e);
            } catch (InvocationTargetException e2) {
                throw new JSONException("getFieldValue error." + str, e2);
            }
        } else {
            throw new JSONException("field not found. " + str);
        }
    }

    public List<Object> getFieldValues(Object obj) throws Exception {
        ArrayList arrayList = new ArrayList(this.sortedGetters.length);
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            arrayList.add(fieldSerializer.getPropertyValue(obj));
        }
        return arrayList;
    }

    public Map<String, Object> getFieldValuesMap(Object obj) throws Exception {
        FieldSerializer[] fieldSerializerArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.sortedGetters.length);
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            boolean isEnabled = SerializerFeature.isEnabled(fieldSerializer.features, SerializerFeature.SkipTransientField);
            FieldInfo fieldInfo = fieldSerializer.fieldInfo;
            if (!isEnabled || fieldInfo == null || !fieldInfo.fieldTransient) {
                FieldInfo fieldInfo2 = fieldSerializer.fieldInfo;
                if (fieldInfo2.unwrapped) {
                    Object json = JSON.toJSON(fieldSerializer.getPropertyValue(obj));
                    if (json instanceof Map) {
                        linkedHashMap.putAll((Map) json);
                    } else {
                        linkedHashMap.put(fieldSerializer.fieldInfo.name, fieldSerializer.getPropertyValue(obj));
                    }
                } else {
                    linkedHashMap.put(fieldInfo2.name, fieldSerializer.getPropertyValue(obj));
                }
            }
        }
        return linkedHashMap;
    }

    public List<Object> getObjectFieldValues(Object obj) throws Exception {
        FieldSerializer[] fieldSerializerArr;
        ArrayList arrayList = new ArrayList(this.sortedGetters.length);
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            Class<?> cls = fieldSerializer.fieldInfo.fieldClass;
            if (!cls.isPrimitive() && !cls.getName().startsWith("java.lang.")) {
                arrayList.add(fieldSerializer.getPropertyValue(obj));
            }
        }
        return arrayList;
    }

    public int getSize(Object obj) throws Exception {
        int i = 0;
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            if (fieldSerializer.getPropertyValueDirect(obj) != null) {
                i++;
            }
        }
        return i;
    }

    public Class<?> getType() {
        return this.beanInfo.beanType;
    }

    public boolean isWriteAsArray(JSONSerializer jSONSerializer) {
        return isWriteAsArray(jSONSerializer, 0);
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws IOException {
        write(jSONSerializer, obj, obj2, type, i, false);
    }

    public char writeAfter(JSONSerializer jSONSerializer, Object obj, char c) {
        List<AfterFilter> list = jSONSerializer.afterFilters;
        if (list != null) {
            for (AfterFilter afterFilter : list) {
                c = afterFilter.writeAfter(jSONSerializer, obj, c);
            }
        }
        List<AfterFilter> list2 = this.afterFilters;
        if (list2 != null) {
            for (AfterFilter afterFilter2 : list2) {
                c = afterFilter2.writeAfter(jSONSerializer, obj, c);
            }
        }
        return c;
    }

    public void writeAsArray(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws IOException {
        write(jSONSerializer, obj, obj2, type, i);
    }

    public void writeAsArrayNonContext(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws IOException {
        write(jSONSerializer, obj, obj2, type, i);
    }

    public char writeBefore(JSONSerializer jSONSerializer, Object obj, char c) {
        List<BeforeFilter> list = jSONSerializer.beforeFilters;
        if (list != null) {
            for (BeforeFilter beforeFilter : list) {
                c = beforeFilter.writeBefore(jSONSerializer, obj, c);
            }
        }
        List<BeforeFilter> list2 = this.beforeFilters;
        if (list2 != null) {
            for (BeforeFilter beforeFilter2 : list2) {
                c = beforeFilter2.writeBefore(jSONSerializer, obj, c);
            }
        }
        return c;
    }

    public void writeClassName(JSONSerializer jSONSerializer, String str, Object obj) {
        if (str == null) {
            str = jSONSerializer.config.typeKey;
        }
        jSONSerializer.out.writeFieldName(str, false);
        String str2 = this.beanInfo.typeName;
        if (str2 == null) {
            Class<?> cls = obj.getClass();
            if (TypeUtils.isProxy(cls)) {
                cls = cls.getSuperclass();
            }
            str2 = cls.getName();
        }
        jSONSerializer.write(str2);
    }

    public void writeDirectNonContext(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws IOException {
        write(jSONSerializer, obj, obj2, type, i);
    }

    public void writeNoneASM(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws IOException {
        write(jSONSerializer, obj, obj2, type, i, false);
    }

    public boolean writeReference(JSONSerializer jSONSerializer, Object obj, int i) {
        IdentityHashMap<Object, SerialContext> identityHashMap;
        SerialContext serialContext = jSONSerializer.context;
        int i2 = SerializerFeature.DisableCircularReferenceDetect.mask;
        if (serialContext == null || (serialContext.features & i2) != 0 || (i & i2) != 0 || (identityHashMap = jSONSerializer.references) == null || !identityHashMap.containsKey(obj)) {
            return false;
        }
        jSONSerializer.writeReference(obj);
        return true;
    }

    public JavaBeanSerializer(Class<?> cls, String... strArr) {
        this(cls, createAliasMap(strArr));
    }

    public boolean isWriteAsArray(JSONSerializer jSONSerializer, int i) {
        int i2 = SerializerFeature.BeanToArray.mask;
        return ((this.beanInfo.features & i2) == 0 && !jSONSerializer.out.beanToArray && (i & i2) == 0) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:344:0x0494, code lost:
        if (r1 == false) goto L_0x0473;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0107, code lost:
        if (r13.fieldTransient != false) goto L_0x0114;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x03ec A[Catch: Exception -> 0x049f, all -> 0x04fc, TryCatch #7 {Exception -> 0x049f, blocks: (B:113:0x01a0, B:116:0x01a8, B:118:0x01b4, B:120:0x01c3, B:122:0x01cd, B:125:0x01d7, B:127:0x01e2, B:129:0x01e6, B:132:0x01ed, B:134:0x01f1, B:135:0x01f7, B:137:0x01fc, B:139:0x0203, B:142:0x020d, B:144:0x0218, B:146:0x021c, B:149:0x0223, B:152:0x022a, B:154:0x022f, B:157:0x0237, B:159:0x023f, B:161:0x024a, B:163:0x024e, B:166:0x0255, B:168:0x0259, B:169:0x025e, B:171:0x0263, B:173:0x026a, B:174:0x026f, B:176:0x0277, B:178:0x0282, B:180:0x0286, B:183:0x028d, B:185:0x0291, B:186:0x0296, B:188:0x029b, B:190:0x02a2, B:192:0x02a9, B:194:0x02ad, B:196:0x02b7, B:200:0x02c2, B:202:0x02c6, B:204:0x02cf, B:206:0x02da, B:208:0x02e0, B:210:0x02e4, B:213:0x02ef, B:215:0x02f3, B:217:0x02f7, B:220:0x0302, B:222:0x0306, B:224:0x030a, B:227:0x0315, B:229:0x0319, B:231:0x031d, B:234:0x032b, B:236:0x032f, B:238:0x0333, B:241:0x0340, B:243:0x0344, B:245:0x0348, B:248:0x0356, B:250:0x035a, B:252:0x035e, B:256:0x036a, B:258:0x036e, B:260:0x0372, B:263:0x037f, B:265:0x038a, B:269:0x0393, B:271:0x0399, B:276:0x03a6, B:277:0x03a9, B:279:0x03af, B:281:0x03bb, B:288:0x03d0, B:293:0x03da, B:294:0x03e4, B:297:0x03ec, B:300:0x03f6, B:303:0x0400, B:305:0x0408, B:306:0x0415, B:308:0x041e, B:310:0x0425, B:311:0x0429, B:313:0x0430, B:314:0x0434, B:315:0x0438, B:317:0x043d, B:318:0x0441, B:319:0x0445, B:321:0x0449, B:323:0x044d, B:326:0x045c, B:327:0x0460, B:328:0x0463, B:330:0x0467, B:332:0x046b, B:335:0x0475, B:337:0x047d, B:338:0x0485, B:340:0x048b), top: B:433:0x01a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0460 A[Catch: Exception -> 0x049f, all -> 0x04fc, TryCatch #7 {Exception -> 0x049f, blocks: (B:113:0x01a0, B:116:0x01a8, B:118:0x01b4, B:120:0x01c3, B:122:0x01cd, B:125:0x01d7, B:127:0x01e2, B:129:0x01e6, B:132:0x01ed, B:134:0x01f1, B:135:0x01f7, B:137:0x01fc, B:139:0x0203, B:142:0x020d, B:144:0x0218, B:146:0x021c, B:149:0x0223, B:152:0x022a, B:154:0x022f, B:157:0x0237, B:159:0x023f, B:161:0x024a, B:163:0x024e, B:166:0x0255, B:168:0x0259, B:169:0x025e, B:171:0x0263, B:173:0x026a, B:174:0x026f, B:176:0x0277, B:178:0x0282, B:180:0x0286, B:183:0x028d, B:185:0x0291, B:186:0x0296, B:188:0x029b, B:190:0x02a2, B:192:0x02a9, B:194:0x02ad, B:196:0x02b7, B:200:0x02c2, B:202:0x02c6, B:204:0x02cf, B:206:0x02da, B:208:0x02e0, B:210:0x02e4, B:213:0x02ef, B:215:0x02f3, B:217:0x02f7, B:220:0x0302, B:222:0x0306, B:224:0x030a, B:227:0x0315, B:229:0x0319, B:231:0x031d, B:234:0x032b, B:236:0x032f, B:238:0x0333, B:241:0x0340, B:243:0x0344, B:245:0x0348, B:248:0x0356, B:250:0x035a, B:252:0x035e, B:256:0x036a, B:258:0x036e, B:260:0x0372, B:263:0x037f, B:265:0x038a, B:269:0x0393, B:271:0x0399, B:276:0x03a6, B:277:0x03a9, B:279:0x03af, B:281:0x03bb, B:288:0x03d0, B:293:0x03da, B:294:0x03e4, B:297:0x03ec, B:300:0x03f6, B:303:0x0400, B:305:0x0408, B:306:0x0415, B:308:0x041e, B:310:0x0425, B:311:0x0429, B:313:0x0430, B:314:0x0434, B:315:0x0438, B:317:0x043d, B:318:0x0441, B:319:0x0445, B:321:0x0449, B:323:0x044d, B:326:0x045c, B:327:0x0460, B:328:0x0463, B:330:0x0467, B:332:0x046b, B:335:0x0475, B:337:0x047d, B:338:0x0485, B:340:0x048b), top: B:433:0x01a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0467 A[Catch: Exception -> 0x049f, all -> 0x04fc, TryCatch #7 {Exception -> 0x049f, blocks: (B:113:0x01a0, B:116:0x01a8, B:118:0x01b4, B:120:0x01c3, B:122:0x01cd, B:125:0x01d7, B:127:0x01e2, B:129:0x01e6, B:132:0x01ed, B:134:0x01f1, B:135:0x01f7, B:137:0x01fc, B:139:0x0203, B:142:0x020d, B:144:0x0218, B:146:0x021c, B:149:0x0223, B:152:0x022a, B:154:0x022f, B:157:0x0237, B:159:0x023f, B:161:0x024a, B:163:0x024e, B:166:0x0255, B:168:0x0259, B:169:0x025e, B:171:0x0263, B:173:0x026a, B:174:0x026f, B:176:0x0277, B:178:0x0282, B:180:0x0286, B:183:0x028d, B:185:0x0291, B:186:0x0296, B:188:0x029b, B:190:0x02a2, B:192:0x02a9, B:194:0x02ad, B:196:0x02b7, B:200:0x02c2, B:202:0x02c6, B:204:0x02cf, B:206:0x02da, B:208:0x02e0, B:210:0x02e4, B:213:0x02ef, B:215:0x02f3, B:217:0x02f7, B:220:0x0302, B:222:0x0306, B:224:0x030a, B:227:0x0315, B:229:0x0319, B:231:0x031d, B:234:0x032b, B:236:0x032f, B:238:0x0333, B:241:0x0340, B:243:0x0344, B:245:0x0348, B:248:0x0356, B:250:0x035a, B:252:0x035e, B:256:0x036a, B:258:0x036e, B:260:0x0372, B:263:0x037f, B:265:0x038a, B:269:0x0393, B:271:0x0399, B:276:0x03a6, B:277:0x03a9, B:279:0x03af, B:281:0x03bb, B:288:0x03d0, B:293:0x03da, B:294:0x03e4, B:297:0x03ec, B:300:0x03f6, B:303:0x0400, B:305:0x0408, B:306:0x0415, B:308:0x041e, B:310:0x0425, B:311:0x0429, B:313:0x0430, B:314:0x0434, B:315:0x0438, B:317:0x043d, B:318:0x0441, B:319:0x0445, B:321:0x0449, B:323:0x044d, B:326:0x045c, B:327:0x0460, B:328:0x0463, B:330:0x0467, B:332:0x046b, B:335:0x0475, B:337:0x047d, B:338:0x0485, B:340:0x048b), top: B:433:0x01a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0475 A[Catch: Exception -> 0x049f, all -> 0x04fc, TryCatch #7 {Exception -> 0x049f, blocks: (B:113:0x01a0, B:116:0x01a8, B:118:0x01b4, B:120:0x01c3, B:122:0x01cd, B:125:0x01d7, B:127:0x01e2, B:129:0x01e6, B:132:0x01ed, B:134:0x01f1, B:135:0x01f7, B:137:0x01fc, B:139:0x0203, B:142:0x020d, B:144:0x0218, B:146:0x021c, B:149:0x0223, B:152:0x022a, B:154:0x022f, B:157:0x0237, B:159:0x023f, B:161:0x024a, B:163:0x024e, B:166:0x0255, B:168:0x0259, B:169:0x025e, B:171:0x0263, B:173:0x026a, B:174:0x026f, B:176:0x0277, B:178:0x0282, B:180:0x0286, B:183:0x028d, B:185:0x0291, B:186:0x0296, B:188:0x029b, B:190:0x02a2, B:192:0x02a9, B:194:0x02ad, B:196:0x02b7, B:200:0x02c2, B:202:0x02c6, B:204:0x02cf, B:206:0x02da, B:208:0x02e0, B:210:0x02e4, B:213:0x02ef, B:215:0x02f3, B:217:0x02f7, B:220:0x0302, B:222:0x0306, B:224:0x030a, B:227:0x0315, B:229:0x0319, B:231:0x031d, B:234:0x032b, B:236:0x032f, B:238:0x0333, B:241:0x0340, B:243:0x0344, B:245:0x0348, B:248:0x0356, B:250:0x035a, B:252:0x035e, B:256:0x036a, B:258:0x036e, B:260:0x0372, B:263:0x037f, B:265:0x038a, B:269:0x0393, B:271:0x0399, B:276:0x03a6, B:277:0x03a9, B:279:0x03af, B:281:0x03bb, B:288:0x03d0, B:293:0x03da, B:294:0x03e4, B:297:0x03ec, B:300:0x03f6, B:303:0x0400, B:305:0x0408, B:306:0x0415, B:308:0x041e, B:310:0x0425, B:311:0x0429, B:313:0x0430, B:314:0x0434, B:315:0x0438, B:317:0x043d, B:318:0x0441, B:319:0x0445, B:321:0x0449, B:323:0x044d, B:326:0x045c, B:327:0x0460, B:328:0x0463, B:330:0x0467, B:332:0x046b, B:335:0x0475, B:337:0x047d, B:338:0x0485, B:340:0x048b), top: B:433:0x01a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:347:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x050b A[Catch: all -> 0x04fc, Exception -> 0x0502, TRY_LEAVE, TryCatch #13 {all -> 0x04fc, blocks: (B:113:0x01a0, B:116:0x01a8, B:118:0x01b4, B:120:0x01c3, B:122:0x01cd, B:125:0x01d7, B:127:0x01e2, B:129:0x01e6, B:132:0x01ed, B:134:0x01f1, B:135:0x01f7, B:137:0x01fc, B:139:0x0203, B:142:0x020d, B:144:0x0218, B:146:0x021c, B:149:0x0223, B:152:0x022a, B:154:0x022f, B:157:0x0237, B:159:0x023f, B:161:0x024a, B:163:0x024e, B:166:0x0255, B:168:0x0259, B:169:0x025e, B:171:0x0263, B:173:0x026a, B:174:0x026f, B:176:0x0277, B:178:0x0282, B:180:0x0286, B:183:0x028d, B:185:0x0291, B:186:0x0296, B:188:0x029b, B:190:0x02a2, B:192:0x02a9, B:194:0x02ad, B:196:0x02b7, B:200:0x02c2, B:202:0x02c6, B:204:0x02cf, B:206:0x02da, B:208:0x02e0, B:210:0x02e4, B:213:0x02ef, B:215:0x02f3, B:217:0x02f7, B:220:0x0302, B:222:0x0306, B:224:0x030a, B:227:0x0315, B:229:0x0319, B:231:0x031d, B:234:0x032b, B:236:0x032f, B:238:0x0333, B:241:0x0340, B:243:0x0344, B:245:0x0348, B:248:0x0356, B:250:0x035a, B:252:0x035e, B:256:0x036a, B:258:0x036e, B:260:0x0372, B:263:0x037f, B:265:0x038a, B:269:0x0393, B:271:0x0399, B:276:0x03a6, B:277:0x03a9, B:279:0x03af, B:281:0x03bb, B:288:0x03d0, B:293:0x03da, B:294:0x03e4, B:297:0x03ec, B:300:0x03f6, B:303:0x0400, B:305:0x0408, B:306:0x0415, B:308:0x041e, B:310:0x0425, B:311:0x0429, B:313:0x0430, B:314:0x0434, B:315:0x0438, B:317:0x043d, B:318:0x0441, B:319:0x0445, B:321:0x0449, B:323:0x044d, B:326:0x045c, B:327:0x0460, B:328:0x0463, B:330:0x0467, B:332:0x046b, B:335:0x0475, B:337:0x047d, B:338:0x0485, B:340:0x048b, B:351:0x04a7, B:367:0x04ed, B:369:0x04f5, B:376:0x050b), top: B:433:0x01a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0557 A[Catch: all -> 0x05d8, TRY_ENTER, TryCatch #11 {all -> 0x05d8, blocks: (B:395:0x0535, B:398:0x0557, B:400:0x056c, B:402:0x0570, B:404:0x0576, B:405:0x0591, B:406:0x05a7, B:408:0x05ad, B:409:0x05c5, B:411:0x05c9, B:415:0x05d2, B:416:0x05d7), top: B:436:0x0535 }] */
    /* JADX WARN: Removed duplicated region for block: B:399:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x05ad A[Catch: all -> 0x05d8, TryCatch #11 {all -> 0x05d8, blocks: (B:395:0x0535, B:398:0x0557, B:400:0x056c, B:402:0x0570, B:404:0x0576, B:405:0x0591, B:406:0x05a7, B:408:0x05ad, B:409:0x05c5, B:411:0x05c9, B:415:0x05d2, B:416:0x05d7), top: B:436:0x0535 }] */
    /* JADX WARN: Removed duplicated region for block: B:411:0x05c9 A[Catch: all -> 0x05d8, TryCatch #11 {all -> 0x05d8, blocks: (B:395:0x0535, B:398:0x0557, B:400:0x056c, B:402:0x0570, B:404:0x0576, B:405:0x0591, B:406:0x05a7, B:408:0x05ad, B:409:0x05c5, B:411:0x05c9, B:415:0x05d2, B:416:0x05d7), top: B:436:0x0535 }] */
    /* JADX WARN: Removed duplicated region for block: B:413:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x05d0  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x00da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0535 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:442:0x04ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i, boolean z) throws IOException {
        FieldSerializer[] fieldSerializerArr;
        Object obj3;
        boolean z2;
        boolean z3;
        FieldSerializer fieldSerializer;
        int i2;
        Exception exc;
        Exception exc2;
        Exception e;
        FieldSerializer fieldSerializer2;
        Field field;
        FieldInfo fieldInfo;
        String str;
        Class<?> cls;
        boolean z4;
        Object propertyValueDirect;
        boolean z5;
        Map map;
        boolean z6;
        char c;
        Class<?> cls2;
        Exception exc3;
        Exception exc4;
        FieldInfo fieldInfo2;
        Exception exc5;
        Object obj4 = obj;
        Type type2 = type;
        SerializeWriter serializeWriter = jSONSerializer.out;
        if (obj4 == null) {
            serializeWriter.writeNull();
        } else if (!writeReference(jSONSerializer, obj4, i)) {
            if (serializeWriter.sortField) {
                fieldSerializerArr = this.sortedGetters;
            } else {
                fieldSerializerArr = this.getters;
            }
            SerialContext serialContext = jSONSerializer.context;
            if (!this.beanInfo.beanType.isEnum()) {
                jSONSerializer.setContext(serialContext, obj, obj2, this.beanInfo.features, i);
            }
            boolean isWriteAsArray = isWriteAsArray(jSONSerializer, i);
            char c2 = isWriteAsArray ? '[' : '{';
            char c3 = isWriteAsArray ? ']' : '}';
            Throwable th = null;
            if (!z) {
                try {
                    try {
                        serializeWriter.append(c2);
                    } catch (Exception 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r0v19 ??
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:222)
                        	at jadx.core.codegen.RegionGen.makeCatchBlock(RegionGen.java:349)
                        	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:312)
                        	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:79)
                        	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:301)
                        	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:79)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:122)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:79)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:122)
                        	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:155)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:132)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:267)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:260)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:369)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:304)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:270)
                        	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                        	at java.util.ArrayList.forEach(ArrayList.java:1257)
                        	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:390)
                        	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                        */
                    /*
                        Method dump skipped, instructions count: 1504
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.serializer.JavaBeanSerializer.write(com.alibaba.fastjson.serializer.JSONSerializer, java.lang.Object, java.lang.Object, java.lang.reflect.Type, int, boolean):void");
                }

                public JavaBeanSerializer(Class<?> cls, Map<String, String> map) {
                    this(TypeUtils.buildBeanInfo(cls, map, null));
                }

                public JavaBeanSerializer(SerializeBeanInfo serializeBeanInfo) {
                    FieldSerializer[] fieldSerializerArr;
                    boolean z;
                    this.beanInfo = serializeBeanInfo;
                    this.sortedGetters = new FieldSerializer[serializeBeanInfo.sortedFields.length];
                    int i = 0;
                    while (true) {
                        fieldSerializerArr = this.sortedGetters;
                        if (i >= fieldSerializerArr.length) {
                            break;
                        }
                        fieldSerializerArr[i] = new FieldSerializer(serializeBeanInfo.beanType, serializeBeanInfo.sortedFields[i]);
                        i++;
                    }
                    FieldInfo[] fieldInfoArr = serializeBeanInfo.fields;
                    if (fieldInfoArr == serializeBeanInfo.sortedFields) {
                        this.getters = fieldSerializerArr;
                    } else {
                        this.getters = new FieldSerializer[fieldInfoArr.length];
                        int i2 = 0;
                        while (true) {
                            if (i2 >= this.getters.length) {
                                z = false;
                                break;
                            }
                            FieldSerializer fieldSerializer = getFieldSerializer(serializeBeanInfo.fields[i2].name);
                            if (fieldSerializer == null) {
                                z = true;
                                break;
                            } else {
                                this.getters[i2] = fieldSerializer;
                                i2++;
                            }
                        }
                        if (z) {
                            FieldSerializer[] fieldSerializerArr2 = this.sortedGetters;
                            System.arraycopy(fieldSerializerArr2, 0, this.getters, 0, fieldSerializerArr2.length);
                        }
                    }
                    JSONType jSONType = serializeBeanInfo.jsonType;
                    if (jSONType != null) {
                        for (Class<? extends SerializeFilter> cls : jSONType.serialzeFilters()) {
                            try {
                                addFilter((SerializeFilter) cls.getConstructor(new Class[0]).newInstance(new Object[0]));
                            } catch (Exception unused) {
                            }
                        }
                    }
                }

                public FieldSerializer getFieldSerializer(long j) {
                    PropertyNamingStrategy[] propertyNamingStrategyArr;
                    int binarySearch;
                    if (this.hashArray == null) {
                        propertyNamingStrategyArr = PropertyNamingStrategy.values();
                        long[] jArr = new long[this.sortedGetters.length * propertyNamingStrategyArr.length];
                        int i = 0;
                        int i2 = 0;
                        while (true) {
                            FieldSerializer[] fieldSerializerArr = this.sortedGetters;
                            if (i >= fieldSerializerArr.length) {
                                break;
                            }
                            String str = fieldSerializerArr[i].fieldInfo.name;
                            int i3 = i2 + 1;
                            jArr[i2] = TypeUtils.fnv1a_64(str);
                            for (PropertyNamingStrategy propertyNamingStrategy : propertyNamingStrategyArr) {
                                String translate = propertyNamingStrategy.translate(str);
                                if (!str.equals(translate)) {
                                    i3++;
                                    jArr[i3] = TypeUtils.fnv1a_64(translate);
                                }
                            }
                            i++;
                            i2 = i3;
                        }
                        Arrays.sort(jArr, 0, i2);
                        this.hashArray = new long[i2];
                        System.arraycopy(jArr, 0, this.hashArray, 0, i2);
                    } else {
                        propertyNamingStrategyArr = null;
                    }
                    int binarySearch2 = Arrays.binarySearch(this.hashArray, j);
                    if (binarySearch2 < 0) {
                        return null;
                    }
                    if (this.hashArrayMapping == null) {
                        if (propertyNamingStrategyArr == null) {
                            propertyNamingStrategyArr = PropertyNamingStrategy.values();
                        }
                        short[] sArr = new short[this.hashArray.length];
                        Arrays.fill(sArr, (short) -1);
                        int i4 = 0;
                        while (true) {
                            FieldSerializer[] fieldSerializerArr2 = this.sortedGetters;
                            if (i4 >= fieldSerializerArr2.length) {
                                break;
                            }
                            String str2 = fieldSerializerArr2[i4].fieldInfo.name;
                            int binarySearch3 = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(str2));
                            if (binarySearch3 >= 0) {
                                sArr[binarySearch3] = (short) i4;
                            }
                            for (PropertyNamingStrategy propertyNamingStrategy2 : propertyNamingStrategyArr) {
                                String translate2 = propertyNamingStrategy2.translate(str2);
                                if (!str2.equals(translate2) && (binarySearch = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(translate2))) >= 0) {
                                    sArr[binarySearch] = (short) i4;
                                }
                            }
                            i4++;
                        }
                        this.hashArrayMapping = sArr;
                    }
                    short s = this.hashArrayMapping[binarySearch2];
                    if (s != -1) {
                        return this.sortedGetters[s];
                    }
                    return null;
                }

                public Object getFieldValue(Object obj, String str, long j, boolean z) {
                    FieldSerializer fieldSerializer = getFieldSerializer(j);
                    if (fieldSerializer != null) {
                        try {
                            return fieldSerializer.getPropertyValue(obj);
                        } catch (IllegalAccessException e) {
                            throw new JSONException("getFieldValue error." + str, e);
                        } catch (InvocationTargetException e2) {
                            throw new JSONException("getFieldValue error." + str, e2);
                        }
                    } else if (!z) {
                        return null;
                    } else {
                        throw new JSONException("field not found. " + str);
                    }
                }
            }
