package com.alibaba.fastjson;

import com.alibaba.fastjson.p089a.TypeUtils;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.parser.p090a.ExtraProcessor;
import com.alibaba.fastjson.parser.p090a.ExtraTypeProvider;
import com.alibaba.fastjson.parser.p090a.FieldTypeResolver;
import com.alibaba.fastjson.parser.p090a.ParseProcess;
import com.alibaba.fastjson.serializer.AfterFilter;
import com.alibaba.fastjson.serializer.BeforeFilter;
import com.alibaba.fastjson.serializer.JSONSerializer;
import com.alibaba.fastjson.serializer.JavaBeanSerializer;
import com.alibaba.fastjson.serializer.NameFilter;
import com.alibaba.fastjson.serializer.ObjectSerializer;
import com.alibaba.fastjson.serializer.PropertyFilter;
import com.alibaba.fastjson.serializer.PropertyPreFilter;
import com.alibaba.fastjson.serializer.SerializeConfig;
import com.alibaba.fastjson.serializer.SerializeFilter;
import com.alibaba.fastjson.serializer.SerializeWriter;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.serializer.ValueFilter;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;

/* renamed from: com.alibaba.fastjson.a */
/* loaded from: classes.dex */
public abstract class JSON implements JSONAware, JSONStreamAware {
    public static final String DEFAULT_TYPE_KEY = "@type";
    public static final String VERSION = "1.1.70";
    public static TimeZone defaultTimeZone = TimeZone.getDefault();
    public static Locale defaultLocale = Locale.getDefault();
    public static int DEFAULT_PARSER_FEATURE = ((Feature.UseBigDecimal.mask | 0) | Feature.SortFeidFastMatch.mask) | Feature.IgnoreNotMatch.mask;
    public static String DEFFAULT_DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";
    public static int DEFAULT_GENERATE_FEATURE = (((SerializerFeature.QuoteFieldNames.mask | 0) | SerializerFeature.SkipTransientField.mask) | SerializerFeature.WriteEnumUsingToString.mask) | SerializerFeature.SortField.mask;

    public static final Object parse(String str) {
        return parse(str, DEFAULT_PARSER_FEATURE);
    }

    public static final Object parse(String str, int i) {
        if (str == null) {
            return null;
        }
        DefaultJSONParser bVar = new DefaultJSONParser(str, ParserConfig.f10802a, i);
        Object b = bVar.m33346b((Object) null);
        bVar.m33341c(b);
        bVar.close();
        return b;
    }

    public static final Object parse(byte[] bArr, Feature... featureArr) {
        try {
            return parseObject(new String(bArr, "UTF-8"), featureArr);
        } catch (UnsupportedEncodingException e) {
            throw new JSONException("UTF-8 not support", e);
        }
    }

    public static final Object parse(String str, Feature... featureArr) {
        int i = DEFAULT_PARSER_FEATURE;
        for (Feature feature : featureArr) {
            i |= feature.mask;
        }
        return parse(str, i);
    }

    public static final JSONObject parseObject(String str, Feature... featureArr) {
        Object parse = parse(str, featureArr);
        if (parse instanceof JSONObject) {
            return (JSONObject) parse;
        }
        JSONObject jSONObject = (JSONObject) toJSON(parse);
        boolean z = (DEFAULT_PARSER_FEATURE & Feature.SupportAutoType.mask) != 0;
        if (!z) {
            for (Feature feature : featureArr) {
                if (feature == Feature.SupportAutoType) {
                    z = true;
                }
            }
        }
        if (z) {
            jSONObject.put(DEFAULT_TYPE_KEY, (Object) parse.getClass().getName());
        }
        return jSONObject;
    }

    public static final JSONObject parseObject(String str) {
        Object parse = parse(str);
        if ((parse instanceof JSONObject) || parse == null) {
            return (JSONObject) parse;
        }
        JSONObject jSONObject = (JSONObject) toJSON(parse);
        if ((DEFAULT_PARSER_FEATURE & Feature.SupportAutoType.mask) != 0) {
            jSONObject.put(DEFAULT_TYPE_KEY, (Object) parse.getClass().getName());
        }
        return jSONObject;
    }

    public static final <T> T parseObject(String str, TypeReference<T> gVar, Feature... featureArr) {
        return (T) parseObject(str, gVar.f10684b, ParserConfig.f10802a, DEFAULT_PARSER_FEATURE, featureArr);
    }

    public static final <T> T parseObject(String str, Class<T> cls, Feature... featureArr) {
        return (T) parseObject(str, cls, ParserConfig.f10802a, DEFAULT_PARSER_FEATURE, featureArr);
    }

    public static final <T> T parseObject(String str, Class<T> cls, ParseProcess gVar, Feature... featureArr) {
        return (T) parseObject(str, cls, ParserConfig.f10802a, gVar, DEFAULT_PARSER_FEATURE, featureArr);
    }

    public static final <T> T parseObject(String str, Type type, Feature... featureArr) {
        return (T) parseObject(str, type, ParserConfig.f10802a, DEFAULT_PARSER_FEATURE, featureArr);
    }

    public static final <T> T parseObject(String str, Type type, ParseProcess gVar, Feature... featureArr) {
        return (T) parseObject(str, type, ParserConfig.f10802a, gVar, DEFAULT_PARSER_FEATURE, featureArr);
    }

    public static final <T> T parseObject(String str, Type type, int i, Feature... featureArr) {
        if (str == null) {
            return null;
        }
        for (Feature feature : featureArr) {
            i |= feature.mask;
        }
        DefaultJSONParser bVar = new DefaultJSONParser(str, ParserConfig.f10802a, i);
        T t = (T) bVar.m33358a(type);
        bVar.m33341c(t);
        bVar.close();
        return t;
    }

    public static final <T> T parseObject(String str, Type type, ParserConfig lVar, int i, Feature... featureArr) {
        return (T) parseObject(str, type, lVar, null, i, featureArr);
    }

    public static final <T> T parseObject(String str, Type type, ParserConfig lVar, ParseProcess gVar, int i, Feature... featureArr) {
        if (str == null) {
            return null;
        }
        for (Feature feature : featureArr) {
            i |= feature.mask;
        }
        DefaultJSONParser bVar = new DefaultJSONParser(str, lVar, i);
        if (gVar instanceof ExtraTypeProvider) {
            bVar.m33338f().add((ExtraTypeProvider) gVar);
        }
        if (gVar instanceof ExtraProcessor) {
            bVar.m33339e().add((ExtraProcessor) gVar);
        }
        if (gVar instanceof FieldTypeResolver) {
            bVar.f10701k = (FieldTypeResolver) gVar;
        }
        T t = (T) bVar.m33358a(type);
        bVar.m33341c(t);
        bVar.close();
        return t;
    }

    public static final <T> T parseObject(byte[] bArr, Type type, Feature... featureArr) {
        try {
            return (T) parseObject(new String(bArr, "UTF-8"), type, featureArr);
        } catch (UnsupportedEncodingException unused) {
            throw new JSONException("UTF-8 not support");
        }
    }

    public static final <T> T parseObject(char[] cArr, int i, Type type, Feature... featureArr) {
        if (cArr == null || cArr.length == 0) {
            return null;
        }
        int i2 = DEFAULT_PARSER_FEATURE;
        for (Feature feature : featureArr) {
            i2 |= feature.mask;
        }
        DefaultJSONParser bVar = new DefaultJSONParser(cArr, i, ParserConfig.f10802a, i2);
        T t = (T) bVar.m33358a(type);
        bVar.m33341c(t);
        bVar.close();
        return t;
    }

    public static final <T> T parseObject(String str, Class<T> cls) {
        return (T) parseObject(str, (Class<Object>) cls, new Feature[0]);
    }

    public static final JSONArray parseArray(String str) {
        return parseArray(str, new Feature[0]);
    }

    public static final JSONArray parseArray(String str, Feature... featureArr) {
        JSONArray jSONArray = null;
        if (str == null) {
            return null;
        }
        int i = DEFAULT_PARSER_FEATURE;
        for (Feature feature : featureArr) {
            i |= feature.mask;
        }
        DefaultJSONParser bVar = new DefaultJSONParser(str, ParserConfig.f10802a, i);
        JSONLexer dVar = bVar.f10696c;
        int a = dVar.m33332a();
        if (a == 8) {
            dVar.m33303e();
        } else if (a != 20) {
            jSONArray = new JSONArray();
            bVar.m33344b((Collection) jSONArray);
            bVar.m33341c(jSONArray);
        }
        bVar.close();
        return jSONArray;
    }

    public static final <T> List<T> parseArray(String str, Class<T> cls) {
        ArrayList arrayList = null;
        if (str == null) {
            return null;
        }
        DefaultJSONParser bVar = new DefaultJSONParser(str, ParserConfig.f10802a);
        JSONLexer dVar = bVar.f10696c;
        int a = dVar.m33332a();
        if (a == 8) {
            dVar.m33303e();
        } else if (a != 20 || !dVar.m33285n()) {
            arrayList = new ArrayList();
            bVar.m33361a((Class<?>) cls, (Collection) arrayList);
            bVar.m33341c(arrayList);
        }
        bVar.close();
        return arrayList;
    }

    public static final List<Object> parseArray(String str, Type[] typeArr) {
        List<Object> list = null;
        if (str == null) {
            return null;
        }
        DefaultJSONParser bVar = new DefaultJSONParser(str, ParserConfig.f10802a);
        Object[] a = bVar.m33349a(typeArr);
        if (a != null) {
            list = Arrays.asList(a);
        }
        bVar.m33341c(list);
        bVar.close();
        return list;
    }

    public static Object parse(String str, ParserConfig lVar) {
        return parse(str, lVar, DEFAULT_PARSER_FEATURE);
    }

    public static Object parse(String str, ParserConfig lVar, Feature... featureArr) {
        int i = DEFAULT_PARSER_FEATURE;
        for (Feature feature : featureArr) {
            i |= feature.mask;
        }
        return parse(str, lVar, i);
    }

    public static Object parse(String str, ParserConfig lVar, int i) {
        if (str == null) {
            return null;
        }
        DefaultJSONParser bVar = new DefaultJSONParser(str, lVar, i);
        Object h = bVar.m33336h();
        bVar.m33341c(h);
        bVar.close();
        return h;
    }

    public static final String toJSONString(Object obj) {
        return toJSONString(obj, SerializeConfig.f10877a, null, null, DEFAULT_GENERATE_FEATURE, new SerializerFeature[0]);
    }

    public static final String toJSONString(Object obj, SerializerFeature... serializerFeatureArr) {
        return toJSONString(obj, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
    }

    public static final String toJSONString(Object obj, int i, SerializerFeature... serializerFeatureArr) {
        return toJSONString(obj, SerializeConfig.f10877a, null, null, i, serializerFeatureArr);
    }

    public static final String toJSONStringWithDateFormat(Object obj, String str, SerializerFeature... serializerFeatureArr) {
        return toJSONString(obj, SerializeConfig.f10877a, null, str, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
    }

    public static final String toJSONString(Object obj, SerializeFilter yVar, SerializerFeature... serializerFeatureArr) {
        return toJSONString(obj, SerializeConfig.f10877a, new SerializeFilter[]{yVar}, null, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
    }

    public static final String toJSONString(Object obj, SerializeFilter[] yVarArr, SerializerFeature... serializerFeatureArr) {
        return toJSONString(obj, SerializeConfig.f10877a, yVarArr, null, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
    }

    public static final byte[] toJSONBytes(Object obj, SerializerFeature... serializerFeatureArr) {
        SerializeWriter zVar = new SerializeWriter(null, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            new JSONSerializer(zVar, SerializeConfig.f10877a).m33206b(obj);
            return zVar.m33163a("UTF-8");
        } finally {
            zVar.close();
        }
    }

    public static final String toJSONString(Object obj, SerializeConfig xVar, SerializerFeature... serializerFeatureArr) {
        return toJSONString(obj, xVar, null, null, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
    }

    public static final String toJSONString(Object obj, SerializeConfig xVar, SerializeFilter yVar, SerializerFeature... serializerFeatureArr) {
        return toJSONString(obj, xVar, new SerializeFilter[]{yVar}, null, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
    }

    public static final String toJSONString(Object obj, SerializeConfig xVar, SerializeFilter[] yVarArr, SerializerFeature... serializerFeatureArr) {
        return toJSONString(obj, xVar, yVarArr, null, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
    }

    public static final String toJSONStringZ(Object obj, SerializeConfig xVar, SerializerFeature... serializerFeatureArr) {
        return toJSONString(obj, SerializeConfig.f10877a, null, null, 0, serializerFeatureArr);
    }

    public static final byte[] toJSONBytes(Object obj, SerializeConfig xVar, SerializerFeature... serializerFeatureArr) {
        SerializeWriter zVar = new SerializeWriter(null, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            new JSONSerializer(zVar, xVar).m33206b(obj);
            return zVar.m33163a("UTF-8");
        } finally {
            zVar.close();
        }
    }

    public static byte[] toJSONBytes(Object obj, SerializeConfig xVar, int i, SerializerFeature... serializerFeatureArr) {
        return toJSONBytes(obj, xVar, new SerializeFilter[0], i, serializerFeatureArr);
    }

    public static byte[] toJSONBytes(Object obj, SerializeFilter[] yVarArr, SerializerFeature... serializerFeatureArr) {
        return toJSONBytes(obj, SerializeConfig.f10877a, yVarArr, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
    }

    public static byte[] toJSONBytes(Object obj, SerializeConfig xVar, SerializeFilter[] yVarArr, int i, SerializerFeature... serializerFeatureArr) {
        SerializeWriter zVar = new SerializeWriter(null, i, serializerFeatureArr);
        try {
            JSONSerializer mVar = new JSONSerializer(zVar, xVar);
            if (yVarArr != null) {
                for (SerializeFilter yVar : yVarArr) {
                    if (yVar != null) {
                        if (yVar instanceof PropertyPreFilter) {
                            mVar.m33195j().add((PropertyPreFilter) yVar);
                        }
                        if (yVar instanceof NameFilter) {
                            mVar.m33196i().add((NameFilter) yVar);
                        }
                        if (yVar instanceof ValueFilter) {
                            mVar.m33202c().add((ValueFilter) yVar);
                        }
                        if (yVar instanceof PropertyFilter) {
                            mVar.m33194k().add((PropertyFilter) yVar);
                        }
                        if (yVar instanceof BeforeFilter) {
                            mVar.m33198g().add((BeforeFilter) yVar);
                        }
                        if (yVar instanceof AfterFilter) {
                            mVar.m33197h().add((AfterFilter) yVar);
                        }
                    }
                }
            }
            mVar.m33206b(obj);
            return zVar.m33163a("UTF-8");
        } finally {
            zVar.close();
        }
    }

    public static final String toJSONString(Object obj, boolean z) {
        return !z ? toJSONString(obj) : toJSONString(obj, SerializerFeature.PrettyFormat);
    }

    public static final void writeJSONStringTo(Object obj, Writer writer, SerializerFeature... serializerFeatureArr) {
        SerializeWriter zVar = new SerializeWriter(writer, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            new JSONSerializer(zVar, SerializeConfig.f10877a).m33206b(obj);
        } finally {
            zVar.close();
        }
    }

    public String toString() {
        return toJSONString();
    }

    @Override // com.alibaba.fastjson.JSONAware
    public String toJSONString() {
        SerializeWriter zVar = new SerializeWriter(null, DEFAULT_GENERATE_FEATURE, SerializerFeature.EMPTY);
        try {
            new JSONSerializer(zVar, SerializeConfig.f10877a).m33206b(this);
            return zVar.toString();
        } finally {
            zVar.close();
        }
    }

    @Override // com.alibaba.fastjson.JSONStreamAware
    public void writeJSONString(Appendable appendable) {
        SerializeWriter zVar = new SerializeWriter(null, DEFAULT_GENERATE_FEATURE, SerializerFeature.EMPTY);
        try {
            try {
                new JSONSerializer(zVar, SerializeConfig.f10877a).m33206b(this);
                appendable.append(zVar.toString());
            } catch (IOException e) {
                throw new JSONException(e.getMessage(), e);
            }
        } finally {
            zVar.close();
        }
    }

    public static final Object toJSON(Object obj) {
        return toJSON(obj, SerializeConfig.f10877a);
    }

    @Deprecated
    public static final Object toJSON(Object obj, ParserConfig lVar) {
        return toJSON(obj, SerializeConfig.f10877a);
    }

    public static Object toJSON(Object obj, SerializeConfig xVar) {
        Map map;
        if (obj == null) {
            return null;
        }
        if (obj instanceof JSON) {
            return (JSON) obj;
        }
        if (obj instanceof Map) {
            Map map2 = (Map) obj;
            int size = map2.size();
            if (map2 instanceof LinkedHashMap) {
                map = new LinkedHashMap(size);
            } else if (map2 instanceof TreeMap) {
                map = new TreeMap();
            } else {
                map = new HashMap(size);
            }
            JSONObject jSONObject = new JSONObject(map);
            for (Map.Entry entry : map2.entrySet()) {
                jSONObject.put(TypeUtils.m33450a(entry.getKey()), toJSON(entry.getValue()));
            }
            return jSONObject;
        } else if (obj instanceof Collection) {
            Collection<Object> collection = (Collection) obj;
            JSONArray jSONArray = new JSONArray(collection.size());
            for (Object obj2 : collection) {
                jSONArray.add(toJSON(obj2));
            }
            return jSONArray;
        } else {
            Class<?> cls = obj.getClass();
            if (cls.isEnum()) {
                return ((Enum) obj).name();
            }
            if (cls.isArray()) {
                int length = Array.getLength(obj);
                JSONArray jSONArray2 = new JSONArray(length);
                for (int i = 0; i < length; i++) {
                    jSONArray2.add(toJSON(Array.get(obj, i)));
                }
                return jSONArray2;
            } else if (ParserConfig.m33248c(cls)) {
                return obj;
            } else {
                ObjectSerializer b = xVar.m33176b(cls);
                if (!(b instanceof JavaBeanSerializer)) {
                    return null;
                }
                JavaBeanSerializer nVar = (JavaBeanSerializer) b;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    for (Map.Entry<String, Object> entry2 : nVar.m33190a(obj).entrySet()) {
                        jSONObject2.put(entry2.getKey(), toJSON(entry2.getValue()));
                    }
                    return jSONObject2;
                } catch (Exception e) {
                    throw new JSONException("toJSON error", e);
                }
            }
        }
    }

    public static final <T> T toJavaObject(JSON aVar, Class<T> cls) {
        return (T) TypeUtils.m33448a((Object) aVar, (Class<Object>) cls, ParserConfig.f10802a);
    }

    public <T> T toJavaObject(Class<T> cls) {
        return (T) TypeUtils.m33448a((Object) this, (Class<Object>) cls, ParserConfig.m33257a());
    }

    public static String toJSONString(Object obj, SerializeConfig xVar, SerializeFilter[] yVarArr, String str, int i, SerializerFeature... serializerFeatureArr) {
        SerializeWriter zVar = new SerializeWriter(null, i, serializerFeatureArr);
        try {
            JSONSerializer mVar = new JSONSerializer(zVar, xVar);
            for (SerializerFeature serializerFeature : serializerFeatureArr) {
                mVar.m33219a(serializerFeature, true);
            }
            if (!(str == null || str.length() == 0)) {
                mVar.m33209a(str);
                mVar.m33219a(SerializerFeature.WriteDateUseDateFormat, true);
            }
            if (yVarArr != null) {
                for (SerializeFilter yVar : yVarArr) {
                    if (yVar != null) {
                        if (yVar instanceof PropertyPreFilter) {
                            mVar.m33195j().add((PropertyPreFilter) yVar);
                        }
                        if (yVar instanceof NameFilter) {
                            mVar.m33196i().add((NameFilter) yVar);
                        }
                        if (yVar instanceof ValueFilter) {
                            mVar.m33202c().add((ValueFilter) yVar);
                        }
                        if (yVar instanceof PropertyFilter) {
                            mVar.m33194k().add((PropertyFilter) yVar);
                        }
                        if (yVar instanceof BeforeFilter) {
                            mVar.m33198g().add((BeforeFilter) yVar);
                        }
                        if (yVar instanceof AfterFilter) {
                            mVar.m33197h().add((AfterFilter) yVar);
                        }
                    }
                }
            }
            mVar.m33206b(obj);
            return zVar.toString();
        } finally {
            zVar.close();
        }
    }
}
