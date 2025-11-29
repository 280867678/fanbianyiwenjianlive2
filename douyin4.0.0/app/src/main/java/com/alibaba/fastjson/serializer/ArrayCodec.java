package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.p089a.TypeUtils;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.p090a.ObjectDeserializer;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Type;

/* renamed from: com.alibaba.fastjson.serializer.b */
/* loaded from: classes.dex */
public final class ArrayCodec implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: a */
    public static final ArrayCodec f10829a = new ArrayCodec();

    private ArrayCodec() {
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    /* renamed from: a */
    public final void mo33185a(JSONSerializer mVar, Object obj, Object obj2, Type type) throws IOException {
        SerializeWriter zVar = mVar.f10849b;
        Object[] objArr = (Object[]) obj;
        if (obj != null) {
            int length = objArr.length;
            int i = length - 1;
            if (i == -1) {
                zVar.append((CharSequence) "[]");
                return;
            }
            SerialContext wVar = mVar.f10857j;
            int i2 = 0;
            mVar.m33217a(wVar, obj, obj2, 0);
            try {
                zVar.write(91);
                if ((zVar.f10893c & SerializerFeature.PrettyFormat.mask) != 0) {
                    mVar.m33201d();
                    mVar.m33199f();
                    while (i2 < length) {
                        if (i2 != 0) {
                            zVar.write(44);
                            mVar.m33199f();
                        }
                        mVar.m33206b(objArr[i2]);
                        i2++;
                    }
                    mVar.m33200e();
                    mVar.m33199f();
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
                        if (mVar.f10856i == null || !mVar.f10856i.containsKey(obj3)) {
                            Class<?> cls2 = obj3.getClass();
                            if (cls2 == cls) {
                                tVar.mo33185a(mVar, obj3, null, null);
                            } else {
                                tVar = mVar.f10848a.m33176b(cls2);
                                tVar.mo33185a(mVar, obj3, null, null);
                                cls = cls2;
                            }
                        } else {
                            mVar.m33214a(obj3);
                        }
                        zVar.write(44);
                    }
                    i2++;
                }
                Object obj4 = objArr[i];
                if (obj4 == null) {
                    zVar.append((CharSequence) "null]");
                } else {
                    if (mVar.f10856i == null || !mVar.f10856i.containsKey(obj4)) {
                        mVar.m33213a(obj4, Integer.valueOf(i));
                    } else {
                        mVar.m33214a(obj4);
                    }
                    zVar.write(93);
                }
            } finally {
                mVar.f10857j = wVar;
            }
        } else if ((zVar.f10893c & SerializerFeature.WriteNullListAsEmpty.mask) != 0) {
            zVar.write("[]");
        } else {
            zVar.m33175a();
        }
    }

    @Override // com.alibaba.fastjson.parser.p090a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo33186a(DefaultJSONParser bVar, Type type, Object obj) {
        JSONLexer dVar = bVar.f10696c;
        int a = dVar.m33332a();
        if (a == 8) {
            dVar.m33312b(16);
            return null;
        } else if (type == char[].class) {
            if (a == 4) {
                String m = dVar.m33287m();
                dVar.m33312b(16);
                return (T) m.toCharArray();
            } else if (a != 2) {
                return (T) JSON.toJSONString(bVar.m33336h()).toCharArray();
            } else {
                Number g = dVar.m33299g();
                dVar.m33312b(16);
                return (T) g.toString().toCharArray();
            }
        } else if (a == 4) {
            T t = (T) dVar.m33289l();
            dVar.m33312b(16);
            return t;
        } else {
            Class<?> componentType = ((Class) type).getComponentType();
            JSONArray jSONArray = new JSONArray();
            bVar.m33355a(componentType, jSONArray, obj);
            return (T) m33232a(bVar, componentType, jSONArray);
        }
    }

    /* renamed from: a */
    private <T> T m33232a(DefaultJSONParser bVar, Class<?> cls, JSONArray jSONArray) {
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
                    obj = TypeUtils.m33448a(obj, (Class<Object>) cls, bVar.f10695b);
                } else if (!cls.isInstance(obj)) {
                    obj = m33232a(bVar, cls, (JSONArray) obj);
                }
                Array.set(t, i, obj);
            }
        }
        jSONArray.setRelatedArray(t);
        jSONArray.setComponentType(cls);
        return t;
    }
}
