package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.p083a.ObjectDeserializer;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alibaba.fastjson.parser.j */
/* loaded from: classes.dex */
public class MapDeserializer implements ObjectDeserializer {

    /* renamed from: a */
    public static MapDeserializer f9266a = new MapDeserializer();

    MapDeserializer() {
    }

    @Override // com.alibaba.fastjson.parser.p083a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo29342a(DefaultJSONParser bVar, Type type, Object obj) {
        if (type == JSONObject.class && bVar.f9171k == null) {
            return (T) bVar.m29498c();
        }
        JSONLexer dVar = bVar.f9166c;
        if (dVar.f9199g == 8) {
            dVar.m29468b(16);
            return null;
        }
        Map<?, ?> a = m29414a(type);
        ParseContext kVar = bVar.f9167d;
        try {
            bVar.m29519a(kVar, a, obj);
            if (!(type instanceof ParameterizedType)) {
                return (T) bVar.m29506a(a, obj);
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type type2 = parameterizedType.getActualTypeArguments()[0];
            Type type3 = parameterizedType.getActualTypeArguments()[1];
            if (String.class == type2) {
                return (T) m29416a(bVar, a, type3, obj);
            }
            return (T) m29415a(bVar, a, type2, type3, obj);
        } finally {
            bVar.m29520a(kVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x012b, code lost:
        return r9;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Map m29416a(com.alibaba.fastjson.parser.DefaultJSONParser r8, java.util.Map<java.lang.String, java.lang.Object> r9, java.lang.reflect.Type r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.MapDeserializer.m29416a(com.alibaba.fastjson.parser.b, java.util.Map, java.lang.reflect.Type, java.lang.Object):java.util.Map");
    }

    /* renamed from: a */
    public static Object m29415a(DefaultJSONParser bVar, Map<Object, Object> map, Type type, Type type2, Object obj) {
        Object obj2;
        Object obj3;
        JSONLexer dVar = bVar.f9166c;
        int i = dVar.f9199g;
        int i2 = 16;
        if (i == 12 || i == 16) {
            ObjectDeserializer a = bVar.f9165b.m29407a(type);
            ObjectDeserializer a2 = bVar.f9165b.m29407a(type2);
            dVar.m29459e();
            ParseContext kVar = bVar.f9167d;
            while (true) {
                try {
                    int i3 = dVar.f9199g;
                    if (i3 == 13) {
                        dVar.m29468b(i2);
                        return map;
                    } else if (i3 != 4 || dVar.f9206n != 4 || !dVar.f9215w.startsWith("$ref", dVar.f9209q + 1) || dVar.m29479a(Feature.DisableSpecialKeyDetect)) {
                        if (map.size() != 0 || i3 != 4) {
                            obj2 = null;
                        } else if (!JSON.DEFAULT_TYPE_KEY.equals(dVar.m29443m())) {
                            obj2 = null;
                        } else if (!dVar.m29479a(Feature.DisableSpecialKeyDetect)) {
                            dVar.m29487a(':');
                            dVar.m29468b(16);
                            if (dVar.f9199g == 13) {
                                dVar.m29459e();
                                return map;
                            }
                            dVar.m29459e();
                            obj2 = null;
                        } else {
                            obj2 = null;
                        }
                        Object a3 = a.mo29342a(bVar, type, obj2);
                        if (dVar.f9199g == 17) {
                            dVar.m29459e();
                            Object a4 = a2.mo29342a(bVar, type2, a3);
                            if (bVar.f9168h == 1) {
                                bVar.m29499b(map, a3);
                            }
                            map.put(a3, a4);
                            if (dVar.f9199g == 16) {
                                dVar.m29459e();
                            }
                            i2 = 16;
                        } else {
                            throw new JSONException("syntax error, expect :, actual " + dVar.f9199g);
                        }
                    } else {
                        dVar.m29487a(':');
                        if (dVar.f9199g == 4) {
                            String m = dVar.m29443m();
                            if ("..".equals(m)) {
                                obj3 = kVar.f9268b.f9267a;
                            } else if ("$".equals(m)) {
                                ParseContext kVar2 = kVar;
                                while (kVar2.f9268b != null) {
                                    kVar2 = kVar2.f9268b;
                                }
                                obj3 = kVar2.f9267a;
                            } else {
                                bVar.m29521a(new DefaultJSONParser.C1310a(kVar, m));
                                bVar.f9168h = 1;
                                obj3 = null;
                            }
                            dVar.m29468b(13);
                            if (dVar.f9199g == 13) {
                                dVar.m29468b(16);
                                return obj3;
                            }
                            throw new JSONException("illegal ref");
                        }
                        throw new JSONException("illegal ref, " + JSONToken.m29430a(i3));
                    }
                } finally {
                    bVar.m29520a(kVar);
                }
            }
        } else {
            throw new JSONException("syntax error, expect {, actual " + JSONToken.m29430a(i));
        }
    }

    /* renamed from: a */
    protected Map<?, ?> m29414a(Type type) {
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
        if (type == JSONObject.class) {
            return new JSONObject();
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type rawType = parameterizedType.getRawType();
            if (EnumMap.class.equals(rawType)) {
                return new EnumMap((Class) parameterizedType.getActualTypeArguments()[0]);
            }
            return m29414a(rawType);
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
