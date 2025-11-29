package com.p168a.p169a;

import com.p168a.p169a.p172c.DefaultJSONParser;
import com.p168a.p169a.p172c.Feature;
import com.p168a.p169a.p172c.JSONLexer;
import com.p168a.p169a.p172c.ParserConfig;
import com.p168a.p169a.p172c.p173a.ExtraProcessor;
import com.p168a.p169a.p172c.p173a.ExtraTypeProvider;
import com.p168a.p169a.p172c.p173a.FieldTypeResolver;
import com.p168a.p169a.p172c.p173a.ParseProcess;
import com.p168a.p169a.p174d.JSONSerializer;
import com.p168a.p169a.p174d.JavaBeanSerializer;
import com.p168a.p169a.p174d.ObjectSerializer;
import com.p168a.p169a.p174d.SerializeConfig;
import com.p168a.p169a.p174d.SerializeFilter;
import com.p168a.p169a.p174d.SerializeWriter;
import com.p168a.p169a.p174d.SerializerFeature;
import com.p168a.p169a.p177f.IOUtils;
import com.p168a.p169a.p177f.TypeUtils;
import com.tencent.bugly.BUGLY;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* renamed from: com.a.a.a */
/* loaded from: classes.dex */
public abstract class JSON implements JSONAware, JSONStreamAware {

    /* renamed from: a */
    public static TimeZone f7380a = TimeZone.getDefault();

    /* renamed from: b */
    public static Locale f7381b = Locale.getDefault();

    /* renamed from: c */
    public static String f7382c = "@type";

    /* renamed from: d */
    static final SerializeFilter[] f7383d = new SerializeFilter[0];

    /* renamed from: e */
    public static String f7384e = "yyyy-MM-dd HH:mm:ss";

    /* renamed from: f */
    public static int f7385f = (((((((Feature.AutoCloseSource.m17233a() | 0) | Feature.InternFieldNames.m17233a()) | Feature.UseBigDecimal.m17233a()) | Feature.AllowUnQuotedFieldNames.m17233a()) | Feature.AllowSingleQuotes.m17233a()) | Feature.AllowArbitraryCommas.m17233a()) | Feature.SortFeidFastMatch.m17233a()) | Feature.IgnoreNotMatch.m17233a();

    /* renamed from: g */
    public static int f7386g;

    /* renamed from: h */
    private static final ThreadLocal<byte[]> f7387h;

    /* renamed from: i */
    private static final ThreadLocal<char[]> f7388i;

    static {
        int a = 0 | SerializerFeature.QuoteFieldNames.m16998a() | SerializerFeature.SkipTransientField.m16998a() | SerializerFeature.WriteEnumUsingName.m16998a() | SerializerFeature.SortField.m16998a();
        String a2 = IOUtils.m16927a("fastjson.serializerFeatures.MapSortField");
        int a3 = SerializerFeature.MapSortField.m16998a();
        if ("true".equals(a2)) {
            a |= a3;
        } else if (BUGLY.SDK_IS_DEV.equals(a2)) {
            a &= ~a3;
        }
        f7386g = a;
        f7387h = new ThreadLocal<>();
        f7388i = new ThreadLocal<>();
    }

    /* renamed from: a */
    public static Object m17443a(String str) {
        return m17442a(str, f7385f);
    }

    /* renamed from: a */
    public static Object m17442a(String str, int i) {
        if (str == null) {
            return null;
        }
        DefaultJSONParser aVar = new DefaultJSONParser(str, ParserConfig.m17146a(), i);
        Object m = aVar.m17310m();
        aVar.m17320c(m);
        aVar.close();
        return m;
    }

    /* renamed from: b */
    public static JSONObject m17434b(String str) {
        Object a = m17443a(str);
        if (a instanceof JSONObject) {
            return (JSONObject) a;
        }
        try {
            return (JSONObject) m17435b(a);
        } catch (RuntimeException e) {
            throw new JSONException("can not cast to JSONObject.", e);
        }
    }

    /* renamed from: a */
    public static <T> T m17441a(String str, TypeReference<T> mVar, Feature... bVarArr) {
        return (T) m17438a(str, mVar.f7958b, ParserConfig.f7587c, f7385f, bVarArr);
    }

    /* renamed from: a */
    public static <T> T m17439a(String str, Class<T> cls, Feature... bVarArr) {
        return (T) m17437a(str, cls, ParserConfig.f7587c, (ParseProcess) null, f7385f, bVarArr);
    }

    /* renamed from: a */
    public static <T> T m17436a(String str, Type type, Feature... bVarArr) {
        return (T) m17438a(str, type, ParserConfig.f7587c, f7385f, bVarArr);
    }

    /* renamed from: a */
    public static <T> T m17438a(String str, Type type, ParserConfig iVar, int i, Feature... bVarArr) {
        return (T) m17437a(str, type, iVar, (ParseProcess) null, i, bVarArr);
    }

    /* renamed from: a */
    public static <T> T m17437a(String str, Type type, ParserConfig iVar, ParseProcess uVar, int i, Feature... bVarArr) {
        if (str == null) {
            return null;
        }
        if (bVarArr != null) {
            for (Feature bVar : bVarArr) {
                i |= bVar.f7555u;
            }
        }
        DefaultJSONParser aVar = new DefaultJSONParser(str, iVar, i);
        if (uVar != null) {
            if (uVar instanceof ExtraTypeProvider) {
                aVar.m17313j().add((ExtraTypeProvider) uVar);
            }
            if (uVar instanceof ExtraProcessor) {
                aVar.m17314i().add((ExtraProcessor) uVar);
            }
            if (uVar instanceof FieldTypeResolver) {
                aVar.m17345a((FieldTypeResolver) uVar);
            }
        }
        T t = (T) aVar.m17335a(type, (Object) null);
        aVar.m17320c(t);
        aVar.close();
        return t;
    }

    /* renamed from: a */
    public static <T> T m17440a(String str, Class<T> cls) {
        return (T) m17439a(str, (Class<Object>) cls, new Feature[0]);
    }

    /* renamed from: c */
    public static JSONArray m17433c(String str) {
        JSONArray bVar = null;
        if (str == null) {
            return null;
        }
        DefaultJSONParser aVar = new DefaultJSONParser(str, ParserConfig.m17146a());
        JSONLexer cVar = aVar.f7456d;
        if (cVar.mo17222a() == 8) {
            cVar.mo17205d();
        } else if (cVar.mo17222a() != 20) {
            bVar = new JSONArray();
            aVar.m17323b((Collection) bVar);
            aVar.m17320c(bVar);
        }
        aVar.close();
        return bVar;
    }

    /* renamed from: a */
    public static String m17447a(Object obj) {
        return m17444a(obj, f7383d, new SerializerFeature[0]);
    }

    /* renamed from: a */
    public static String m17444a(Object obj, SerializeFilter[] ayVarArr, SerializerFeature... bbVarArr) {
        return m17445a(obj, SerializeConfig.f7665a, ayVarArr, (String) null, f7386g, bbVarArr);
    }

    /* renamed from: a */
    public static String m17445a(Object obj, SerializeConfig axVar, SerializeFilter[] ayVarArr, String str, int i, SerializerFeature... bbVarArr) {
        SerializeWriter baVar = new SerializeWriter(null, i, bbVarArr);
        try {
            JSONSerializer agVar = new JSONSerializer(baVar, axVar);
            if (!(str == null || str.length() == 0)) {
                agVar.m17079a(str);
                agVar.m17085a(SerializerFeature.WriteDateUseDateFormat, true);
            }
            if (ayVarArr != null) {
                for (SerializeFilter ayVar : ayVarArr) {
                    agVar.m17039a(ayVar);
                }
            }
            agVar.m17073c(obj);
            return baVar.toString();
        } finally {
            baVar.close();
        }
    }

    public String toString() {
        return mo16855a();
    }

    @Override // com.p168a.p169a.JSONAware
    /* renamed from: a */
    public String mo16855a() {
        SerializeWriter baVar = new SerializeWriter();
        try {
            new JSONSerializer(baVar).m17073c(this);
            return baVar.toString();
        } finally {
            baVar.close();
        }
    }

    @Override // com.p168a.p169a.JSONStreamAware
    /* renamed from: a */
    public void mo16825a(Appendable appendable) {
        SerializeWriter baVar = new SerializeWriter();
        try {
            try {
                new JSONSerializer(baVar).m17073c(this);
                appendable.append(baVar.toString());
            } catch (IOException e) {
                throw new JSONException(e.getMessage(), e);
            }
        } finally {
            baVar.close();
        }
    }

    /* renamed from: b */
    public static Object m17435b(Object obj) {
        return m17446a(obj, SerializeConfig.f7665a);
    }

    /* renamed from: a */
    public static Object m17446a(Object obj, SerializeConfig axVar) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof JSON) {
            return obj;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            JSONObject eVar = new JSONObject(map.size());
            for (Map.Entry entry : map.entrySet()) {
                eVar.put(TypeUtils.m16896a(entry.getKey()), m17435b(entry.getValue()));
            }
            return eVar;
        } else if (obj instanceof Collection) {
            Collection<Object> collection = (Collection) obj;
            JSONArray bVar = new JSONArray(collection.size());
            for (Object obj2 : collection) {
                bVar.add(m17435b(obj2));
            }
            return bVar;
        } else {
            Class<?> cls = obj.getClass();
            if (cls.isEnum()) {
                return ((Enum) obj).name();
            }
            if (cls.isArray()) {
                int length = Array.getLength(obj);
                JSONArray bVar2 = new JSONArray(length);
                for (int i = 0; i < length; i++) {
                    bVar2.add(m17435b(Array.get(obj, i)));
                }
                return bVar2;
            } else if (ParserConfig.m17144a(cls)) {
                return obj;
            } else {
                ObjectSerializer a = axVar.m17047a(cls);
                if (!(a instanceof JavaBeanSerializer)) {
                    return m17443a(m17447a(obj));
                }
                JavaBeanSerializer ahVar = (JavaBeanSerializer) a;
                JSONObject eVar2 = new JSONObject();
                try {
                    for (Map.Entry<String, Object> entry2 : ahVar.m17057c(obj).entrySet()) {
                        eVar2.put(entry2.getKey(), m17435b(entry2.getValue()));
                    }
                    return eVar2;
                } catch (Exception e) {
                    throw new JSONException("toJSON error", e);
                }
            }
        }
    }
}
