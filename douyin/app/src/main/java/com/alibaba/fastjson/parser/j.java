package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.a;
import com.alibaba.fastjson.parser.b;
import com.alibaba.fastjson.parser.p.f;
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
/* compiled from: MapDeserializer.java */
/* loaded from: classes.dex */
public class j implements f {

    /* renamed from: a  reason: collision with root package name */
    public static j f2965a = new j();

    j() {
    }

    @Override // com.alibaba.fastjson.parser.p.f
    public <T> T a(b bVar, Type type, Object obj) {
        if (type == JSONObject.class && bVar.A0 == null) {
            return (T) bVar.W();
        }
        d dVar = bVar.s0;
        if (dVar.f2948a == 8) {
            dVar.b(16);
            return null;
        }
        Map<?, ?> a2 = a(type);
        k kVar = bVar.t0;
        try {
            bVar.a(kVar, a2, obj);
            if (!(type instanceof ParameterizedType)) {
                return (T) bVar.b(a2, obj);
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type type2 = parameterizedType.getActualTypeArguments()[0];
            Type type3 = parameterizedType.getActualTypeArguments()[1];
            if (String.class == type2) {
                return (T) a(bVar, a2, type3, obj);
            }
            return (T) a(bVar, a2, type2, type3, obj);
        } finally {
            bVar.a(kVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0129, code lost:
        return r10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Map a(com.alibaba.fastjson.parser.b r9, java.util.Map<java.lang.String, java.lang.Object> r10, java.lang.reflect.Type r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.j.a(com.alibaba.fastjson.parser.b, java.util.Map, java.lang.reflect.Type, java.lang.Object):java.util.Map");
    }

    public static Object a(b bVar, Map<Object, Object> map, Type type, Type type2, Object obj) {
        Object obj2;
        d dVar = bVar.s0;
        int i = dVar.f2948a;
        int i2 = 16;
        if (i == 12 || i == 16) {
            f a2 = bVar.p0.a(type);
            f a3 = bVar.p0.a(type2);
            dVar.k();
            k kVar = bVar.t0;
            while (true) {
                try {
                    int i3 = dVar.f2948a;
                    if (i3 == 13) {
                        dVar.b(i2);
                        return map;
                    } else if (i3 != 4 || dVar.h != 4 || !dVar.q.startsWith("$ref", dVar.k + 1) || dVar.a(Feature.DisableSpecialKeyDetect)) {
                        if (map.size() == 0 && i3 == 4 && a.DEFAULT_TYPE_KEY.equals(dVar.t()) && !dVar.a(Feature.DisableSpecialKeyDetect)) {
                            dVar.a(':');
                            dVar.b(16);
                            if (dVar.f2948a == 13) {
                                dVar.k();
                                return map;
                            }
                            dVar.k();
                        }
                        Object a4 = a2.a(bVar, type, null);
                        if (dVar.f2948a == 17) {
                            dVar.k();
                            Object a5 = a3.a(bVar, type2, a4);
                            if (bVar.x0 == 1) {
                                bVar.a(map, a4);
                            }
                            map.put(a4, a5);
                            if (dVar.f2948a == 16) {
                                dVar.k();
                            }
                            i2 = 16;
                        } else {
                            throw new JSONException("syntax error, expect :, actual " + dVar.f2948a);
                        }
                    } else {
                        dVar.a(':');
                        if (dVar.f2948a == 4) {
                            String t = dVar.t();
                            if ("..".equals(t)) {
                                obj2 = kVar.f2967b.f2966a;
                            } else if ("$".equals(t)) {
                                k kVar2 = kVar;
                                while (kVar2.f2967b != null) {
                                    kVar2 = kVar2.f2967b;
                                }
                                obj2 = kVar2.f2966a;
                            } else {
                                bVar.a(new b.a(kVar, t));
                                bVar.x0 = 1;
                                obj2 = null;
                            }
                            dVar.b(13);
                            if (dVar.f2948a == 13) {
                                dVar.b(16);
                                return obj2;
                            }
                            throw new JSONException("illegal ref");
                        }
                        throw new JSONException("illegal ref, " + e.a(i3));
                    }
                } finally {
                    bVar.a(kVar);
                }
            }
        } else {
            throw new JSONException("syntax error, expect {, actual " + e.a(i));
        }
    }

    protected Map<?, ?> a(Type type) {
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
            return a(rawType);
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
