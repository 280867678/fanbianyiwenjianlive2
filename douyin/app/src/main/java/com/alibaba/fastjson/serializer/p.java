package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.a;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* compiled from: MapSerializer.java */
/* loaded from: classes.dex */
public final class p implements t {
    /* JADX WARN: Finally extract failed */
    @Override // com.alibaba.fastjson.serializer.t
    public void a(m mVar, Object obj, Object obj2, Type type) throws IOException {
        boolean z;
        Object b2;
        Object a2;
        z zVar = mVar.f3005b;
        if (obj == null) {
            zVar.Q();
            return;
        }
        Map<String, Object> map = (Map) obj;
        Class<?> cls = map.getClass();
        boolean z2 = (cls == JSONObject.class || cls == HashMap.class || cls == LinkedHashMap.class) && map.containsKey(a.DEFAULT_TYPE_KEY);
        if ((zVar.q0 & SerializerFeature.SortField.mask) != 0) {
            if (map instanceof JSONObject) {
                map = ((JSONObject) map).getInnerMap();
            }
            if (!(map instanceof SortedMap) && !(map instanceof LinkedHashMap)) {
                try {
                    map = new TreeMap(map);
                } catch (Exception unused) {
                }
            }
        }
        IdentityHashMap<Object, w> identityHashMap = mVar.l;
        if (identityHashMap == null || !identityHashMap.containsKey(obj)) {
            w wVar = mVar.m;
            mVar.a(wVar, obj, obj2, 0);
            try {
                zVar.write(123);
                mVar.m();
                if ((zVar.q0 & SerializerFeature.WriteClassName.mask) == 0 || z2) {
                    z = true;
                } else {
                    zVar.a(mVar.f3004a.f3021b, false);
                    zVar.f(obj.getClass().getName());
                    z = false;
                }
                Class<?> cls2 = null;
                t tVar = null;
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    Object value = entry.getValue();
                    String key = entry.getKey();
                    if (mVar.a(obj, (Object) key) && mVar.a(obj, key, value) && !((a2 = m.a(mVar, obj, (b2 = mVar.b(obj, key, value)), value)) == null && (zVar.q0 & SerializerFeature.WriteMapNullValue.mask) == 0)) {
                        if (b2 instanceof String) {
                            String str = (String) b2;
                            if (!z) {
                                zVar.write(44);
                            }
                            if ((zVar.q0 & SerializerFeature.PrettyFormat.mask) != 0) {
                                mVar.n();
                            }
                            zVar.a(str, true);
                        } else {
                            if (!z) {
                                zVar.write(44);
                            }
                            if ((zVar.q0 & SerializerFeature.WriteNonStringKeyAsString.mask) == 0 || (b2 instanceof Enum)) {
                                mVar.a(b2);
                            } else {
                                mVar.b(a.toJSONString(b2));
                            }
                            zVar.write(58);
                        }
                        if (a2 == null) {
                            zVar.Q();
                        } else {
                            Class<?> cls3 = a2.getClass();
                            if (cls3 == cls2) {
                                tVar.a(mVar, a2, b2, null);
                            } else {
                                t a3 = mVar.f3004a.a(cls3);
                                a3.a(mVar, a2, b2, null);
                                tVar = a3;
                                cls2 = cls3;
                            }
                        }
                        z = false;
                    }
                }
                mVar.m = wVar;
                mVar.b();
                if ((zVar.q0 & SerializerFeature.PrettyFormat.mask) != 0 && map.size() > 0) {
                    mVar.n();
                }
                zVar.write(125);
            } catch (Throwable th) {
                mVar.m = wVar;
                throw th;
            }
        } else {
            mVar.b(obj);
        }
    }
}
