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
    public void mo29341a(JSONSerializer mVar, Object obj, Object obj2, Type type) throws IOException {
        boolean z;
        Object a;
        Object a2;
        SerializeWriter zVar = mVar.f9319b;
        if (obj == null) {
            zVar.m29331a();
            return;
        }
        Map<String, Object> map = (Map) obj;
        Class<?> cls = map.getClass();
        boolean z2 = (cls == JSONObject.class || cls == HashMap.class || cls == LinkedHashMap.class) && map.containsKey(JSON.DEFAULT_TYPE_KEY);
        if ((zVar.f9363c & SerializerFeature.SortField.mask) != 0) {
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
        if (mVar.f9326i == null || !mVar.f9326i.containsKey(obj)) {
            SerialContext wVar = mVar.f9327j;
            mVar.m29373a(wVar, obj, obj2, 0);
            try {
                zVar.write(123);
                mVar.m29357d();
                if ((zVar.f9363c & SerializerFeature.WriteClassName.mask) == 0 || z2) {
                    z = true;
                } else {
                    zVar.m29317a(mVar.f9318a.f9348b, false);
                    zVar.m29313b(obj.getClass().getName());
                    z = false;
                }
                Class<?> cls2 = null;
                ObjectSerializer tVar = null;
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    Object value = entry.getValue();
                    String key = entry.getKey();
                    if (mVar.m29361b(obj, key) && mVar.m29360b(obj, key, value) && !((a2 = JSONSerializer.m29374a(mVar, obj, (a = mVar.m29368a(obj, key, value)), value)) == null && (zVar.f9363c & SerializerFeature.WriteMapNullValue.mask) == 0)) {
                        if (a instanceof String) {
                            String str = (String) a;
                            if (!z) {
                                zVar.write(44);
                            }
                            if ((zVar.f9363c & SerializerFeature.PrettyFormat.mask) != 0) {
                                mVar.m29355f();
                            }
                            zVar.m29317a(str, true);
                        } else {
                            if (!z) {
                                zVar.write(44);
                            }
                            if ((zVar.f9363c & SerializerFeature.WriteNonStringKeyAsString.mask) == 0 || (a instanceof Enum)) {
                                mVar.m29362b(a);
                            } else {
                                mVar.m29359b(JSON.toJSONString(a));
                            }
                            zVar.write(58);
                        }
                        if (a2 == null) {
                            zVar.m29331a();
                            z = false;
                        } else {
                            Class<?> cls3 = a2.getClass();
                            if (cls3 == cls2) {
                                tVar.mo29341a(mVar, a2, a, null);
                            } else {
                                ObjectSerializer b = mVar.f9318a.m29332b(cls3);
                                b.mo29341a(mVar, a2, a, null);
                                tVar = b;
                                cls2 = cls3;
                            }
                            z = false;
                        }
                    }
                }
                mVar.f9327j = wVar;
                mVar.m29356e();
                if ((zVar.f9363c & SerializerFeature.PrettyFormat.mask) != 0 && map.size() > 0) {
                    mVar.m29355f();
                }
                zVar.write(125);
            } catch (Throwable th) {
                mVar.f9327j = wVar;
                throw th;
            }
        } else {
            mVar.m29370a(obj);
        }
    }
}
