package com.p168a.p169a.p172c.p173a;

import com.p168a.p169a.JSON;
import com.p168a.p169a.JSONException;
import com.p168a.p169a.JSONObject;
import com.p168a.p169a.p172c.DefaultJSONParser;
import com.p168a.p169a.p172c.Feature;
import com.p168a.p169a.p172c.JSONLexer;
import com.p168a.p169a.p172c.JSONToken;
import com.p168a.p169a.p172c.ParseContext;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: com.a.a.c.a.q */
/* loaded from: classes.dex */
public class MapDeserializer implements ObjectDeserializer {

    /* renamed from: a */
    public static MapDeserializer f7520a = new MapDeserializer();

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: b_ */
    public int mo16970b_() {
        return 12;
    }

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo16974a(DefaultJSONParser aVar, Type type, Object obj) {
        if (type == JSONObject.class && aVar.m17312k() == null) {
            return (T) aVar.m17317f();
        }
        JSONLexer cVar = aVar.f7456d;
        if (cVar.mo17222a() == 8) {
            cVar.mo17221a(16);
            return null;
        }
        Map<Object, Object> a = m17238a(type);
        ParseContext g = aVar.m17316g();
        try {
            aVar.m17342a(g, a, obj);
            return (T) m17241a(aVar, type, obj, a);
        } finally {
            aVar.m17343a(g);
        }
    }

    /* renamed from: a */
    protected Object m17241a(DefaultJSONParser aVar, Type type, Object obj, Map map) {
        Type type2;
        if (!(type instanceof ParameterizedType)) {
            return aVar.m17329a(map, obj);
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        Type type3 = parameterizedType.getActualTypeArguments()[0];
        if (map.getClass().getName().equals("org.springframework.util.LinkedMultiValueMap")) {
            type2 = List.class;
        } else {
            type2 = parameterizedType.getActualTypeArguments()[1];
        }
        if (String.class == type3) {
            return m17240a(aVar, map, type2, obj);
        }
        return m17239a(aVar, map, type3, type2, obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x01ed, code lost:
        return r10;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Map m17240a(com.p168a.p169a.p172c.DefaultJSONParser r9, java.util.Map<java.lang.String, java.lang.Object> r10, java.lang.reflect.Type r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p168a.p169a.p172c.p173a.MapDeserializer.m17240a(com.a.a.c.a, java.util.Map, java.lang.reflect.Type, java.lang.Object):java.util.Map");
    }

    /* renamed from: a */
    public static Object m17239a(DefaultJSONParser aVar, Map<Object, Object> map, Type type, Type type2, Object obj) {
        JSONLexer cVar = aVar.f7456d;
        if (cVar.mo17222a() == 12 || cVar.mo17222a() == 16) {
            ObjectDeserializer a = aVar.m17319d().m17138a(type);
            ObjectDeserializer a2 = aVar.m17319d().m17138a(type2);
            cVar.mo17221a(a.mo16970b_());
            ParseContext g = aVar.m17316g();
            while (cVar.mo17222a() != 13) {
                try {
                    Object obj2 = null;
                    if (cVar.mo17222a() != 4 || !cVar.mo17184r() || cVar.mo17220a(Feature.DisableSpecialKeyDetect)) {
                        if (map.size() == 0 && cVar.mo17222a() == 4 && JSON.f7382c.equals(cVar.mo17152l()) && !cVar.mo17220a(Feature.DisableSpecialKeyDetect)) {
                            cVar.mo17206c(4);
                            cVar.mo17221a(16);
                            if (cVar.mo17222a() == 13) {
                                cVar.mo17205d();
                                return map;
                            }
                            cVar.mo17221a(a.mo16970b_());
                        }
                        Object a3 = a.mo16974a(aVar, type, null);
                        if (cVar.mo17222a() == 17) {
                            cVar.mo17221a(a2.mo16970b_());
                            Object a4 = a2.mo16974a(aVar, type2, a3);
                            aVar.m17322b(map, a3);
                            map.put(a3, a4);
                            if (cVar.mo17222a() == 16) {
                                cVar.mo17221a(a.mo16970b_());
                            }
                        } else {
                            throw new JSONException("syntax error, expect :, actual " + cVar.mo17222a());
                        }
                    } else {
                        cVar.mo17206c(4);
                        if (cVar.mo17222a() == 4) {
                            String l = cVar.mo17152l();
                            if ("..".equals(l)) {
                                obj2 = g.f7581b.f7580a;
                            } else if ("$".equals(l)) {
                                ParseContext hVar = g;
                                while (hVar.f7581b != null) {
                                    hVar = hVar.f7581b;
                                }
                                obj2 = hVar.f7580a;
                            } else {
                                aVar.m17346a(new DefaultJSONParser.C1720a(g, l));
                                aVar.m17347a(1);
                            }
                            cVar.mo17221a(13);
                            if (cVar.mo17222a() == 13) {
                                cVar.mo17221a(16);
                                return obj2;
                            }
                            throw new JSONException("illegal ref");
                        }
                        throw new JSONException("illegal ref, " + JSONToken.m17147a(cVar.mo17222a()));
                    }
                } finally {
                    aVar.m17343a(g);
                }
            }
            cVar.mo17221a(16);
            return map;
        }
        throw new JSONException("syntax error, expect {, actual " + cVar.mo17212b());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Map<Object, Object> m17238a(Type type) {
        if (type == Properties.class) {
            return new Properties();
        }
        if (type == Hashtable.class) {
            return new Hashtable();
        }
        if (type == IdentityHashMap.class) {
            return new IdentityHashMap();
        }
        if (type == SortedMap.class || type == TreeMap.class) {
            return new TreeMap();
        }
        if (type == ConcurrentMap.class || type == ConcurrentHashMap.class) {
            return new ConcurrentHashMap();
        }
        if (type == Map.class || type == HashMap.class) {
            return new HashMap();
        }
        if (type == LinkedHashMap.class) {
            return new LinkedHashMap();
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type rawType = parameterizedType.getRawType();
            if (EnumMap.class.equals(rawType)) {
                return new EnumMap((Class) parameterizedType.getActualTypeArguments()[0]);
            }
            return m17238a(rawType);
        }
        Class cls = (Class) type;
        if (!cls.isInterface()) {
            try {
                return (Map) cls.newInstance();
            } catch (Exception e) {
                throw new JSONException("unsupport type " + type, e);
            }
        } else {
            throw new JSONException("unsupport type " + type);
        }
    }
}
