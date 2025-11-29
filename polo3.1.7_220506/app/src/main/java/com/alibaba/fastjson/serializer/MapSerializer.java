package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* loaded from: classes.dex */
public class MapSerializer extends SerializeFilterable implements ObjectSerializer {
    public static MapSerializer instance = new MapSerializer();
    public static final int NON_STRINGKEY_AS_STRING = SerializerFeature.m21450of(new SerializerFeature[]{SerializerFeature.BrowserCompatible, SerializerFeature.WriteNonStringKeyAsString, SerializerFeature.BrowserSecure});

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws IOException {
        write(jSONSerializer, obj, obj2, type, i, false);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01fd A[Catch: all -> 0x0314, TryCatch #0 {all -> 0x0314, blocks: (B:27:0x0052, B:28:0x0055, B:30:0x0061, B:36:0x0075, B:41:0x0080, B:43:0x0091, B:44:0x00a1, B:46:0x00a7, B:48:0x00b9, B:51:0x00c1, B:54:0x00c6, B:56:0x00d0, B:58:0x00d4, B:61:0x00df, B:64:0x00ed, B:66:0x00f1, B:69:0x00f9, B:72:0x00fe, B:74:0x0108, B:76:0x010c, B:79:0x0117, B:82:0x0121, B:84:0x0125, B:87:0x012d, B:90:0x0132, B:92:0x013c, B:94:0x0140, B:97:0x014b, B:100:0x0155, B:102:0x0159, B:105:0x0161, B:108:0x0166, B:110:0x0170, B:112:0x0174, B:115:0x0180, B:118:0x018b, B:120:0x018f, B:123:0x0197, B:126:0x019c, B:128:0x01a6, B:130:0x01aa, B:131:0x01b3, B:132:0x01b9, B:134:0x01bd, B:137:0x01c5, B:140:0x01ca, B:142:0x01d4, B:144:0x01d8, B:145:0x01e1, B:148:0x01ea, B:151:0x01ef, B:153:0x01f3, B:159:0x01fd, B:161:0x0222, B:164:0x023d, B:167:0x024f, B:169:0x0255, B:171:0x025a, B:172:0x025d, B:174:0x0265, B:175:0x0268, B:177:0x026e, B:178:0x0271, B:180:0x0279, B:182:0x0281, B:184:0x0285, B:185:0x028d, B:186:0x0290, B:188:0x0297, B:190:0x02a4, B:192:0x02ac, B:194:0x02b8, B:196:0x02c0, B:198:0x02c4, B:200:0x02c8, B:202:0x02d3, B:204:0x02d9, B:205:0x02e5), top: B:219:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x023d A[Catch: all -> 0x0314, TryCatch #0 {all -> 0x0314, blocks: (B:27:0x0052, B:28:0x0055, B:30:0x0061, B:36:0x0075, B:41:0x0080, B:43:0x0091, B:44:0x00a1, B:46:0x00a7, B:48:0x00b9, B:51:0x00c1, B:54:0x00c6, B:56:0x00d0, B:58:0x00d4, B:61:0x00df, B:64:0x00ed, B:66:0x00f1, B:69:0x00f9, B:72:0x00fe, B:74:0x0108, B:76:0x010c, B:79:0x0117, B:82:0x0121, B:84:0x0125, B:87:0x012d, B:90:0x0132, B:92:0x013c, B:94:0x0140, B:97:0x014b, B:100:0x0155, B:102:0x0159, B:105:0x0161, B:108:0x0166, B:110:0x0170, B:112:0x0174, B:115:0x0180, B:118:0x018b, B:120:0x018f, B:123:0x0197, B:126:0x019c, B:128:0x01a6, B:130:0x01aa, B:131:0x01b3, B:132:0x01b9, B:134:0x01bd, B:137:0x01c5, B:140:0x01ca, B:142:0x01d4, B:144:0x01d8, B:145:0x01e1, B:148:0x01ea, B:151:0x01ef, B:153:0x01f3, B:159:0x01fd, B:161:0x0222, B:164:0x023d, B:167:0x024f, B:169:0x0255, B:171:0x025a, B:172:0x025d, B:174:0x0265, B:175:0x0268, B:177:0x026e, B:178:0x0271, B:180:0x0279, B:182:0x0281, B:184:0x0285, B:185:0x028d, B:186:0x0290, B:188:0x0297, B:190:0x02a4, B:192:0x02ac, B:194:0x02b8, B:196:0x02c0, B:198:0x02c4, B:200:0x02c8, B:202:0x02d3, B:204:0x02d9, B:205:0x02e5), top: B:219:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0255 A[Catch: all -> 0x0314, TryCatch #0 {all -> 0x0314, blocks: (B:27:0x0052, B:28:0x0055, B:30:0x0061, B:36:0x0075, B:41:0x0080, B:43:0x0091, B:44:0x00a1, B:46:0x00a7, B:48:0x00b9, B:51:0x00c1, B:54:0x00c6, B:56:0x00d0, B:58:0x00d4, B:61:0x00df, B:64:0x00ed, B:66:0x00f1, B:69:0x00f9, B:72:0x00fe, B:74:0x0108, B:76:0x010c, B:79:0x0117, B:82:0x0121, B:84:0x0125, B:87:0x012d, B:90:0x0132, B:92:0x013c, B:94:0x0140, B:97:0x014b, B:100:0x0155, B:102:0x0159, B:105:0x0161, B:108:0x0166, B:110:0x0170, B:112:0x0174, B:115:0x0180, B:118:0x018b, B:120:0x018f, B:123:0x0197, B:126:0x019c, B:128:0x01a6, B:130:0x01aa, B:131:0x01b3, B:132:0x01b9, B:134:0x01bd, B:137:0x01c5, B:140:0x01ca, B:142:0x01d4, B:144:0x01d8, B:145:0x01e1, B:148:0x01ea, B:151:0x01ef, B:153:0x01f3, B:159:0x01fd, B:161:0x0222, B:164:0x023d, B:167:0x024f, B:169:0x0255, B:171:0x025a, B:172:0x025d, B:174:0x0265, B:175:0x0268, B:177:0x026e, B:178:0x0271, B:180:0x0279, B:182:0x0281, B:184:0x0285, B:185:0x028d, B:186:0x0290, B:188:0x0297, B:190:0x02a4, B:192:0x02ac, B:194:0x02b8, B:196:0x02c0, B:198:0x02c4, B:200:0x02c8, B:202:0x02d3, B:204:0x02d9, B:205:0x02e5), top: B:219:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0297 A[Catch: all -> 0x0314, TryCatch #0 {all -> 0x0314, blocks: (B:27:0x0052, B:28:0x0055, B:30:0x0061, B:36:0x0075, B:41:0x0080, B:43:0x0091, B:44:0x00a1, B:46:0x00a7, B:48:0x00b9, B:51:0x00c1, B:54:0x00c6, B:56:0x00d0, B:58:0x00d4, B:61:0x00df, B:64:0x00ed, B:66:0x00f1, B:69:0x00f9, B:72:0x00fe, B:74:0x0108, B:76:0x010c, B:79:0x0117, B:82:0x0121, B:84:0x0125, B:87:0x012d, B:90:0x0132, B:92:0x013c, B:94:0x0140, B:97:0x014b, B:100:0x0155, B:102:0x0159, B:105:0x0161, B:108:0x0166, B:110:0x0170, B:112:0x0174, B:115:0x0180, B:118:0x018b, B:120:0x018f, B:123:0x0197, B:126:0x019c, B:128:0x01a6, B:130:0x01aa, B:131:0x01b3, B:132:0x01b9, B:134:0x01bd, B:137:0x01c5, B:140:0x01ca, B:142:0x01d4, B:144:0x01d8, B:145:0x01e1, B:148:0x01ea, B:151:0x01ef, B:153:0x01f3, B:159:0x01fd, B:161:0x0222, B:164:0x023d, B:167:0x024f, B:169:0x0255, B:171:0x025a, B:172:0x025d, B:174:0x0265, B:175:0x0268, B:177:0x026e, B:178:0x0271, B:180:0x0279, B:182:0x0281, B:184:0x0285, B:185:0x028d, B:186:0x0290, B:188:0x0297, B:190:0x02a4, B:192:0x02ac, B:194:0x02b8, B:196:0x02c0, B:198:0x02c4, B:200:0x02c8, B:202:0x02d3, B:204:0x02d9, B:205:0x02e5), top: B:219:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02a4 A[Catch: all -> 0x0314, TryCatch #0 {all -> 0x0314, blocks: (B:27:0x0052, B:28:0x0055, B:30:0x0061, B:36:0x0075, B:41:0x0080, B:43:0x0091, B:44:0x00a1, B:46:0x00a7, B:48:0x00b9, B:51:0x00c1, B:54:0x00c6, B:56:0x00d0, B:58:0x00d4, B:61:0x00df, B:64:0x00ed, B:66:0x00f1, B:69:0x00f9, B:72:0x00fe, B:74:0x0108, B:76:0x010c, B:79:0x0117, B:82:0x0121, B:84:0x0125, B:87:0x012d, B:90:0x0132, B:92:0x013c, B:94:0x0140, B:97:0x014b, B:100:0x0155, B:102:0x0159, B:105:0x0161, B:108:0x0166, B:110:0x0170, B:112:0x0174, B:115:0x0180, B:118:0x018b, B:120:0x018f, B:123:0x0197, B:126:0x019c, B:128:0x01a6, B:130:0x01aa, B:131:0x01b3, B:132:0x01b9, B:134:0x01bd, B:137:0x01c5, B:140:0x01ca, B:142:0x01d4, B:144:0x01d8, B:145:0x01e1, B:148:0x01ea, B:151:0x01ef, B:153:0x01f3, B:159:0x01fd, B:161:0x0222, B:164:0x023d, B:167:0x024f, B:169:0x0255, B:171:0x025a, B:172:0x025d, B:174:0x0265, B:175:0x0268, B:177:0x026e, B:178:0x0271, B:180:0x0279, B:182:0x0281, B:184:0x0285, B:185:0x028d, B:186:0x0290, B:188:0x0297, B:190:0x02a4, B:192:0x02ac, B:194:0x02b8, B:196:0x02c0, B:198:0x02c4, B:200:0x02c8, B:202:0x02d3, B:204:0x02d9, B:205:0x02e5), top: B:219:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x024f A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:238:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a7 A[Catch: all -> 0x0314, TryCatch #0 {all -> 0x0314, blocks: (B:27:0x0052, B:28:0x0055, B:30:0x0061, B:36:0x0075, B:41:0x0080, B:43:0x0091, B:44:0x00a1, B:46:0x00a7, B:48:0x00b9, B:51:0x00c1, B:54:0x00c6, B:56:0x00d0, B:58:0x00d4, B:61:0x00df, B:64:0x00ed, B:66:0x00f1, B:69:0x00f9, B:72:0x00fe, B:74:0x0108, B:76:0x010c, B:79:0x0117, B:82:0x0121, B:84:0x0125, B:87:0x012d, B:90:0x0132, B:92:0x013c, B:94:0x0140, B:97:0x014b, B:100:0x0155, B:102:0x0159, B:105:0x0161, B:108:0x0166, B:110:0x0170, B:112:0x0174, B:115:0x0180, B:118:0x018b, B:120:0x018f, B:123:0x0197, B:126:0x019c, B:128:0x01a6, B:130:0x01aa, B:131:0x01b3, B:132:0x01b9, B:134:0x01bd, B:137:0x01c5, B:140:0x01ca, B:142:0x01d4, B:144:0x01d8, B:145:0x01e1, B:148:0x01ea, B:151:0x01ef, B:153:0x01f3, B:159:0x01fd, B:161:0x0222, B:164:0x023d, B:167:0x024f, B:169:0x0255, B:171:0x025a, B:172:0x025d, B:174:0x0265, B:175:0x0268, B:177:0x026e, B:178:0x0271, B:180:0x0279, B:182:0x0281, B:184:0x0285, B:185:0x028d, B:186:0x0290, B:188:0x0297, B:190:0x02a4, B:192:0x02ac, B:194:0x02b8, B:196:0x02c0, B:198:0x02c4, B:200:0x02c8, B:202:0x02d3, B:204:0x02d9, B:205:0x02e5), top: B:219:0x0052 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i, boolean z) throws IOException {
        TreeMap treeMap;
        boolean z2;
        String str;
        Object obj3;
        boolean z3;
        JavaBeanSerializer javaBeanSerializer;
        Type type2;
        boolean z4;
        Object obj4 = obj;
        SerializeWriter serializeWriter = jSONSerializer.out;
        if (obj4 == null) {
            serializeWriter.writeNull();
            return;
        }
        Map<String, Object> map = (Map) obj4;
        int i2 = SerializerFeature.MapSortField.mask;
        if (!((serializeWriter.features & i2) == 0 && (i2 & i) == 0)) {
            if (map instanceof JSONObject) {
                map = ((JSONObject) map).getInnerMap();
            }
            if (!(map instanceof SortedMap) && !(map instanceof LinkedHashMap)) {
                try {
                    treeMap = new TreeMap(map);
                } catch (Exception unused) {
                }
                if (!jSONSerializer.containsReference(obj)) {
                    jSONSerializer.writeReference(obj);
                    return;
                }
                SerialContext serialContext = jSONSerializer.context;
                jSONSerializer.setContext(serialContext, obj4, obj2, 0);
                if (!z) {
                    try {
                        serializeWriter.write(123);
                    } catch (Throwable th) {
                        jSONSerializer.context = serialContext;
                        throw th;
                    }
                }
                jSONSerializer.incrementIndent();
                if (serializeWriter.isEnabled(SerializerFeature.WriteClassName)) {
                    String str2 = jSONSerializer.config.typeKey;
                    Class<?> cls = treeMap.getClass();
                    if (!((cls == JSONObject.class || cls == HashMap.class || cls == LinkedHashMap.class) && treeMap.containsKey(str2))) {
                        serializeWriter.writeFieldName(str2);
                        serializeWriter.writeString(obj.getClass().getName());
                        z2 = false;
                        Class<?> cls2 = null;
                        JavaBeanSerializer javaBeanSerializer2 = null;
                        for (Map.Entry<String, Object> entry : treeMap.entrySet()) {
                            Object value = entry.getValue();
                            String key = entry.getKey();
                            List<PropertyPreFilter> list = jSONSerializer.propertyPreFilters;
                            if (list != null && list.size() > 0) {
                                if (key != null && !(key instanceof String)) {
                                    if ((key.getClass().isPrimitive() || (key instanceof Number)) && !applyName(jSONSerializer, obj4, JSON.toJSONString(key))) {
                                        cls2 = cls2;
                                        obj4 = obj;
                                    }
                                }
                                if (!applyName(jSONSerializer, obj4, key)) {
                                    cls2 = cls2;
                                    obj4 = obj;
                                }
                            }
                            List<PropertyPreFilter> list2 = this.propertyPreFilters;
                            if (list2 != null && list2.size() > 0) {
                                if (key != null && !(key instanceof String)) {
                                    if ((key.getClass().isPrimitive() || (key instanceof Number)) && !applyName(jSONSerializer, obj4, JSON.toJSONString(key))) {
                                        cls2 = cls2;
                                        obj4 = obj;
                                    }
                                }
                                if (!applyName(jSONSerializer, obj4, key)) {
                                    cls2 = cls2;
                                    obj4 = obj;
                                }
                            }
                            List<PropertyFilter> list3 = jSONSerializer.propertyFilters;
                            if (list3 != null && list3.size() > 0) {
                                if (key != null && !(key instanceof String)) {
                                    if ((key.getClass().isPrimitive() || (key instanceof Number)) && !apply(jSONSerializer, obj4, JSON.toJSONString(key), value)) {
                                        cls2 = cls2;
                                        obj4 = obj;
                                    }
                                }
                                if (!apply(jSONSerializer, obj4, key, value)) {
                                    cls2 = cls2;
                                    obj4 = obj;
                                }
                            }
                            List<PropertyFilter> list4 = this.propertyFilters;
                            if (list4 != null && list4.size() > 0) {
                                if (key != null && !(key instanceof String)) {
                                    if ((key.getClass().isPrimitive() || (key instanceof Number)) && !apply(jSONSerializer, obj4, JSON.toJSONString(key), value)) {
                                        cls2 = cls2;
                                        obj4 = obj;
                                    }
                                }
                                if (!apply(jSONSerializer, obj4, key, value)) {
                                    cls2 = cls2;
                                    obj4 = obj;
                                }
                            }
                            List<NameFilter> list5 = jSONSerializer.nameFilters;
                            if (list5 != null && list5.size() > 0) {
                                if (key != null && !(key instanceof String)) {
                                    if (key.getClass().isPrimitive() || (key instanceof Number)) {
                                        key = processKey(jSONSerializer, obj4, JSON.toJSONString(key), value);
                                    }
                                }
                                key = processKey(jSONSerializer, obj4, key, value);
                            }
                            List<NameFilter> list6 = this.nameFilters;
                            if (list6 != null && list6.size() > 0) {
                                if (key != null && !(key instanceof String)) {
                                    if (key.getClass().isPrimitive() || (key instanceof Number)) {
                                        key = processKey(jSONSerializer, obj4, JSON.toJSONString(key), value);
                                    }
                                }
                                key = processKey(jSONSerializer, obj4, key, value);
                            }
                            if (key != null && !(key instanceof String)) {
                                if (!(key instanceof Map) && !(key instanceof Collection)) {
                                    z4 = false;
                                    if (z4) {
                                        str = key;
                                        cls2 = cls2;
                                        z3 = true;
                                        obj3 = processValue(jSONSerializer, null, obj, JSON.toJSONString(key), value, i);
                                        if (obj3 != null || SerializerFeature.isEnabled(serializeWriter.features, i, SerializerFeature.WriteMapNullValue)) {
                                            if (str instanceof String) {
                                                String str3 = str;
                                                if (!z2) {
                                                    serializeWriter.write(44);
                                                }
                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                    jSONSerializer.println();
                                                }
                                                serializeWriter.writeFieldName(str3, z3);
                                            } else {
                                                if (!z2) {
                                                    serializeWriter.write(44);
                                                }
                                                if ((serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING) || SerializerFeature.isEnabled(i, SerializerFeature.WriteNonStringKeyAsString)) && !(str instanceof Enum)) {
                                                    jSONSerializer.write(JSON.toJSONString(str));
                                                } else {
                                                    jSONSerializer.write((Object) str);
                                                }
                                                serializeWriter.write(58);
                                            }
                                            if (obj3 == null) {
                                                serializeWriter.writeNull();
                                                obj4 = obj;
                                                cls2 = cls2;
                                            } else {
                                                Class<?> cls3 = obj3.getClass();
                                                if (cls3 != cls2) {
                                                    cls2 = cls3;
                                                    javaBeanSerializer = jSONSerializer.getObjectWriter(cls3);
                                                } else {
                                                    cls2 = cls2;
                                                    javaBeanSerializer = javaBeanSerializer2;
                                                }
                                                if (!SerializerFeature.isEnabled(i, SerializerFeature.WriteClassName) || !(javaBeanSerializer instanceof JavaBeanSerializer)) {
                                                    javaBeanSerializer.write(jSONSerializer, obj3, str, null, i);
                                                } else {
                                                    if (type instanceof ParameterizedType) {
                                                        Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                                                        if (actualTypeArguments.length == 2) {
                                                            char c = z3 ? 1 : 0;
                                                            char c2 = z3 ? 1 : 0;
                                                            char c3 = z3 ? 1 : 0;
                                                            char c4 = z3 ? 1 : 0;
                                                            type2 = actualTypeArguments[c];
                                                            javaBeanSerializer.writeNoneASM(jSONSerializer, obj3, str, type2, i);
                                                        }
                                                    }
                                                    type2 = null;
                                                    javaBeanSerializer.writeNoneASM(jSONSerializer, obj3, str, type2, i);
                                                }
                                                obj4 = obj;
                                                javaBeanSerializer2 = javaBeanSerializer;
                                            }
                                            z2 = false;
                                        } else {
                                            obj4 = obj;
                                        }
                                    } else {
                                        str = key;
                                        cls2 = cls2;
                                        z3 = true;
                                        obj3 = value;
                                        if (obj3 != null) {
                                        }
                                        if (str instanceof String) {
                                        }
                                        if (obj3 == null) {
                                        }
                                        z2 = false;
                                    }
                                }
                                z4 = true;
                                if (z4) {
                                }
                            }
                            str = key;
                            cls2 = cls2;
                            z3 = true;
                            obj3 = processValue(jSONSerializer, null, obj, str, value, i);
                            if (obj3 != null) {
                            }
                            if (str instanceof String) {
                            }
                            if (obj3 == null) {
                            }
                            z2 = false;
                        }
                        jSONSerializer.context = serialContext;
                        jSONSerializer.decrementIdent();
                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat) && treeMap.size() > 0) {
                            jSONSerializer.println();
                        }
                        if (z) {
                            serializeWriter.write(125);
                            return;
                        }
                        return;
                    }
                }
                z2 = true;
                Class<?> cls22 = null;
                JavaBeanSerializer javaBeanSerializer22 = null;
                while (r16.hasNext()) {
                }
                jSONSerializer.context = serialContext;
                jSONSerializer.decrementIdent();
                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                    jSONSerializer.println();
                }
                if (z) {
                }
            }
        }
        treeMap = map;
        if (!jSONSerializer.containsReference(obj)) {
        }
    }
}
