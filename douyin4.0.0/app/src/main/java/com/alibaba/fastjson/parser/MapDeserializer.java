package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.p090a.ObjectDeserializer;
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
    public static MapDeserializer f10796a = new MapDeserializer();

    MapDeserializer() {
    }

    @Override // com.alibaba.fastjson.parser.p090a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo33186a(DefaultJSONParser bVar, Type type, Object obj) {
        if (type == JSONObject.class && bVar.f10701k == null) {
            return (T) bVar.m33342c();
        }
        JSONLexer dVar = bVar.f10696c;
        if (dVar.f10729g == 8) {
            dVar.m33312b(16);
            return null;
        }
        Map<?, ?> a = m33258a(type);
        ParseContext kVar = bVar.f10697d;
        try {
            bVar.m33363a(kVar, a, obj);
            if (!(type instanceof ParameterizedType)) {
                return (T) bVar.m33350a(a, obj);
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type type2 = parameterizedType.getActualTypeArguments()[0];
            Type type3 = parameterizedType.getActualTypeArguments()[1];
            if (String.class == type2) {
                return (T) m33260a(bVar, a, type3, obj);
            }
            return (T) m33259a(bVar, a, type2, type3, obj);
        } finally {
            bVar.m33364a(kVar);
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
    public static java.util.Map m33260a(com.alibaba.fastjson.parser.DefaultJSONParser r8, java.util.Map<java.lang.String, java.lang.Object> r9, java.lang.reflect.Type r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.MapDeserializer.m33260a(com.alibaba.fastjson.parser.b, java.util.Map, java.lang.reflect.Type, java.lang.Object):java.util.Map");
    }

    /* renamed from: a */
    public static Object m33259a(DefaultJSONParser bVar, Map<Object, Object> map, Type type, Type type2, Object obj) {
        Object obj2;
        Object obj3;
        JSONLexer dVar = bVar.f10696c;
        int i = dVar.f10729g;
        int i2 = 16;
        if (i == 12 || i == 16) {
            ObjectDeserializer a = bVar.f10695b.m33251a(type);
            ObjectDeserializer a2 = bVar.f10695b.m33251a(type2);
            dVar.m33303e();
            ParseContext kVar = bVar.f10697d;
            while (true) {
                try {
                    int i3 = dVar.f10729g;
                    if (i3 == 13) {
                        dVar.m33312b(i2);
                        return map;
                    } else if (i3 != 4 || dVar.f10736n != 4 || !dVar.f10745w.startsWith("$ref", dVar.f10739q + 1) || dVar.m33323a(Feature.DisableSpecialKeyDetect)) {
                        if (map.size() != 0 || i3 != 4) {
                            obj2 = null;
                        } else if (!JSON.DEFAULT_TYPE_KEY.equals(dVar.m33287m())) {
                            obj2 = null;
                        } else if (!dVar.m33323a(Feature.DisableSpecialKeyDetect)) {
                            dVar.m33331a(':');
                            dVar.m33312b(16);
                            if (dVar.f10729g == 13) {
                                dVar.m33303e();
                                return map;
                            }
                            dVar.m33303e();
                            obj2 = null;
                        } else {
                            obj2 = null;
                        }
                        Object a3 = a.mo33186a(bVar, type, obj2);
                        if (dVar.f10729g == 17) {
                            dVar.m33303e();
                            Object a4 = a2.mo33186a(bVar, type2, a3);
                            if (bVar.f10698h == 1) {
                                bVar.m33343b(map, a3);
                            }
                            map.put(a3, a4);
                            if (dVar.f10729g == 16) {
                                dVar.m33303e();
                            }
                            i2 = 16;
                        } else {
                            throw new JSONException("syntax error, expect :, actual " + dVar.f10729g);
                        }
                    } else {
                        dVar.m33331a(':');
                        if (dVar.f10729g == 4) {
                            String m = dVar.m33287m();
                            if ("..".equals(m)) {
                                obj3 = kVar.f10798b.f10797a;
                            } else if ("$".equals(m)) {
                                ParseContext kVar2 = kVar;
                                while (kVar2.f10798b != null) {
                                    kVar2 = kVar2.f10798b;
                                }
                                obj3 = kVar2.f10797a;
                            } else {
                                bVar.m33365a(new DefaultJSONParser.C1522a(kVar, m));
                                bVar.f10698h = 1;
                                obj3 = null;
                            }
                            dVar.m33312b(13);
                            if (dVar.f10729g == 13) {
                                dVar.m33312b(16);
                                return obj3;
                            }
                            throw new JSONException("illegal ref");
                        }
                        throw new JSONException("illegal ref, " + JSONToken.m33274a(i3));
                    }
                } finally {
                    bVar.m33364a(kVar);
                }
            }
        } else {
            throw new JSONException("syntax error, expect {, actual " + JSONToken.m33274a(i));
        }
    }

    /* renamed from: a */
    protected Map<?, ?> m33258a(Type type) {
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
            return m33258a(rawType);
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
