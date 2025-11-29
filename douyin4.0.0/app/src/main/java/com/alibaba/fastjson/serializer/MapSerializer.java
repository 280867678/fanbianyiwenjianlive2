package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* renamed from: com.alibaba.fastjson.serializer.p */
/* loaded from: classes.dex */
public final class MapSerializer implements ObjectSerializer {
    /* JADX WARN: Finally extract failed */
    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    /* renamed from: a */
    public void mo33185a(JSONSerializer mVar, Object obj, Object obj2, Type type) throws IOException {
        boolean z;
        Object a;
        Object a2;
        SerializeWriter zVar = mVar.f10849b;
        if (obj == null) {
            zVar.m33175a();
            return;
        }
        Map<String, Object> map = (Map) obj;
        Class<?> cls = map.getClass();
        boolean z2 = (cls == JSONObject.class || cls == HashMap.class || cls == LinkedHashMap.class) && map.containsKey(JSON.DEFAULT_TYPE_KEY);
        if ((zVar.f10893c & SerializerFeature.SortField.mask) != 0) {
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
        if (mVar.f10856i == null || !mVar.f10856i.containsKey(obj)) {
            SerialContext wVar = mVar.f10857j;
            mVar.m33217a(wVar, obj, obj2, 0);
            try {
                zVar.write(123);
                mVar.m33201d();
                if ((zVar.f10893c & SerializerFeature.WriteClassName.mask) == 0 || z2) {
                    z = true;
                } else {
                    zVar.m33161a(mVar.f10848a.f10878b, false);
                    zVar.m33157b(obj.getClass().getName());
                    z = false;
                }
                Class<?> cls2 = null;
                ObjectSerializer tVar = null;
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    Object value = entry.getValue();
                    String key = entry.getKey();
                    if (mVar.m33205b(obj, key) && mVar.m33204b(obj, key, value) && !((a2 = JSONSerializer.m33218a(mVar, obj, (a = mVar.m33212a(obj, key, value)), value)) == null && (zVar.f10893c & SerializerFeature.WriteMapNullValue.mask) == 0)) {
                        if (a instanceof String) {
                            String str = (String) a;
                            if (!z) {
                                zVar.write(44);
                            }
                            if ((zVar.f10893c & SerializerFeature.PrettyFormat.mask) != 0) {
                                mVar.m33199f();
                            }
                            zVar.m33161a(str, true);
                        } else {
                            if (!z) {
                                zVar.write(44);
                            }
                            if ((zVar.f10893c & SerializerFeature.WriteNonStringKeyAsString.mask) == 0 || (a instanceof Enum)) {
                                mVar.m33206b(a);
                            } else {
                                mVar.m33203b(JSON.toJSONString(a));
                            }
                            zVar.write(58);
                        }
                        if (a2 == null) {
                            zVar.m33175a();
                            z = false;
                        } else {
                            Class<?> cls3 = a2.getClass();
                            if (cls3 == cls2) {
                                tVar.mo33185a(mVar, a2, a, null);
                            } else {
                                ObjectSerializer b = mVar.f10848a.m33176b(cls3);
                                b.mo33185a(mVar, a2, a, null);
                                tVar = b;
                                cls2 = cls3;
                            }
                            z = false;
                        }
                    }
                }
                mVar.f10857j = wVar;
                mVar.m33200e();
                if ((zVar.f10893c & SerializerFeature.PrettyFormat.mask) != 0 && map.size() > 0) {
                    mVar.m33199f();
                }
                zVar.write(125);
            } catch (Throwable th) {
                mVar.f10857j = wVar;
                throw th;
            }
        } else {
            mVar.m33214a(obj);
        }
    }
}
