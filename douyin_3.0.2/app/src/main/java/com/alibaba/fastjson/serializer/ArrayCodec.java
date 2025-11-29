package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.p082a.TypeUtils;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.p083a.ObjectDeserializer;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Type;

/* renamed from: com.alibaba.fastjson.serializer.b */
/* loaded from: classes.dex */
public final class ArrayCodec implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: a */
    public static final ArrayCodec f9299a = new ArrayCodec();

    private ArrayCodec() {
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    /* renamed from: a */
    public final void mo29341a(JSONSerializer mVar, Object obj, Object obj2, Type type) throws IOException {
        SerializeWriter zVar = mVar.f9319b;
        Object[] objArr = (Object[]) obj;
        if (obj != null) {
            int length = objArr.length;
            int i = length - 1;
            if (i == -1) {
                zVar.append((CharSequence) "[]");
                return;
            }
            SerialContext wVar = mVar.f9327j;
            int i2 = 0;
            mVar.m29373a(wVar, obj, obj2, 0);
            try {
                zVar.write(91);
                if ((zVar.f9363c & SerializerFeature.PrettyFormat.mask) != 0) {
                    mVar.m29357d();
                    mVar.m29355f();
                    while (i2 < length) {
                        if (i2 != 0) {
                            zVar.write(44);
                            mVar.m29355f();
                        }
                        mVar.m29362b(objArr[i2]);
                        i2++;
                    }
                    mVar.m29356e();
                    mVar.m29355f();
                    zVar.write(93);
                    return;
                }
                Class<?> cls = null;
                ObjectSerializer tVar = null;
                while (i2 < i) {
                    Object obj3 = objArr[i2];
                    if (obj3 == null) {
                        zVar.append((CharSequence) "null,");
                    } else {
                        if (mVar.f9326i == null || !mVar.f9326i.containsKey(obj3)) {
                            Class<?> cls2 = obj3.getClass();
                            if (cls2 == cls) {
                                tVar.mo29341a(mVar, obj3, null, null);
                            } else {
                                tVar = mVar.f9318a.m29332b(cls2);
                                tVar.mo29341a(mVar, obj3, null, null);
                                cls = cls2;
                            }
                        } else {
                            mVar.m29370a(obj3);
                        }
                        zVar.write(44);
                    }
                    i2++;
                }
                Object obj4 = objArr[i];
                if (obj4 == null) {
                    zVar.append((CharSequence) "null]");
                } else {
                    if (mVar.f9326i == null || !mVar.f9326i.containsKey(obj4)) {
                        mVar.m29369a(obj4, Integer.valueOf(i));
                    } else {
                        mVar.m29370a(obj4);
                    }
                    zVar.write(93);
                }
            } finally {
                mVar.f9327j = wVar;
            }
        } else if ((zVar.f9363c & SerializerFeature.WriteNullListAsEmpty.mask) != 0) {
            zVar.write("[]");
        } else {
            zVar.m29331a();
        }
    }

    @Override // com.alibaba.fastjson.parser.p083a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo29342a(DefaultJSONParser bVar, Type type, Object obj) {
        JSONLexer dVar = bVar.f9166c;
        int a = dVar.m29488a();
        if (a == 8) {
            dVar.m29468b(16);
            return null;
        } else if (type == char[].class) {
            if (a == 4) {
                String m = dVar.m29443m();
                dVar.m29468b(16);
                return (T) m.toCharArray();
            } else if (a != 2) {
                return (T) JSON.toJSONString(bVar.m29492h()).toCharArray();
            } else {
                Number g = dVar.m29455g();
                dVar.m29468b(16);
                return (T) g.toString().toCharArray();
            }
        } else if (a == 4) {
            T t = (T) dVar.m29445l();
            dVar.m29468b(16);
            return t;
        } else {
            Class<?> componentType = ((Class) type).getComponentType();
            JSONArray jSONArray = new JSONArray();
            bVar.m29511a(componentType, jSONArray, obj);
            return (T) m29388a(bVar, componentType, jSONArray);
        }
    }

    /* renamed from: a */
    private <T> T m29388a(DefaultJSONParser bVar, Class<?> cls, JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        int size = jSONArray.size();
        T t = (T) Array.newInstance(cls, size);
        for (int i = 0; i < size; i++) {
            Object obj = jSONArray.get(i);
            if (obj == jSONArray) {
                Array.set(t, i, t);
            } else {
                if (!cls.isArray()) {
                    obj = TypeUtils.m29604a(obj, (Class<Object>) cls, bVar.f9165b);
                } else if (!cls.isInstance(obj)) {
                    obj = m29388a(bVar, cls, (JSONArray) obj);
                }
                Array.set(t, i, obj);
            }
        }
        jSONArray.setRelatedArray(t);
        jSONArray.setComponentType(cls);
        return t;
    }
}
