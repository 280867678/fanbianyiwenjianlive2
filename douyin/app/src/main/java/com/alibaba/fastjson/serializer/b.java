package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.a;
import com.alibaba.fastjson.parser.d;
import com.alibaba.fastjson.parser.p.f;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Type;

/* compiled from: ArrayCodec.java */
/* loaded from: classes.dex */
public final class b implements t, f {

    /* renamed from: a  reason: collision with root package name */
    public static final b f2990a = new b();

    private b() {
    }

    @Override // com.alibaba.fastjson.serializer.t
    public final void a(m mVar, Object obj, Object obj2, Type type) throws IOException {
        z zVar = mVar.f3005b;
        Object[] objArr = (Object[]) obj;
        if (obj != null) {
            int length = objArr.length;
            int i = length - 1;
            if (i == -1) {
                zVar.append((CharSequence) "[]");
                return;
            }
            w wVar = mVar.m;
            int i2 = 0;
            mVar.a(wVar, obj, obj2, 0);
            try {
                zVar.write(91);
                if ((zVar.q0 & SerializerFeature.PrettyFormat.mask) != 0) {
                    mVar.m();
                    mVar.n();
                    while (i2 < length) {
                        if (i2 != 0) {
                            zVar.write(44);
                            mVar.n();
                        }
                        mVar.a(objArr[i2]);
                        i2++;
                    }
                    mVar.b();
                    mVar.n();
                    zVar.write(93);
                    return;
                }
                Class<?> cls = null;
                t tVar = null;
                while (i2 < i) {
                    Object obj3 = objArr[i2];
                    if (obj3 == null) {
                        zVar.append((CharSequence) "null,");
                    } else {
                        if (mVar.l == null || !mVar.l.containsKey(obj3)) {
                            Class<?> cls2 = obj3.getClass();
                            if (cls2 == cls) {
                                tVar.a(mVar, obj3, null, null);
                            } else {
                                tVar = mVar.f3004a.a(cls2);
                                tVar.a(mVar, obj3, null, null);
                                cls = cls2;
                            }
                        } else {
                            mVar.b(obj3);
                        }
                        zVar.write(44);
                    }
                    i2++;
                }
                Object obj4 = objArr[i];
                if (obj4 == null) {
                    zVar.append((CharSequence) "null]");
                } else {
                    if (mVar.l == null || !mVar.l.containsKey(obj4)) {
                        mVar.b(obj4, Integer.valueOf(i));
                    } else {
                        mVar.b(obj4);
                    }
                    zVar.write(93);
                }
            } finally {
                mVar.m = wVar;
            }
        } else if ((zVar.q0 & SerializerFeature.WriteNullListAsEmpty.mask) != 0) {
            zVar.write("[]");
        } else {
            zVar.Q();
        }
    }

    @Override // com.alibaba.fastjson.parser.p.f
    public <T> T a(com.alibaba.fastjson.parser.b bVar, Type type, Object obj) {
        d dVar = bVar.s0;
        int u = dVar.u();
        if (u == 8) {
            dVar.b(16);
            return null;
        } else if (type == char[].class) {
            if (u == 4) {
                String t = dVar.t();
                dVar.b(16);
                return (T) t.toCharArray();
            } else if (u != 2) {
                return (T) a.toJSONString(bVar.V()).toCharArray();
            } else {
                Number f = dVar.f();
                dVar.b(16);
                return (T) f.toString().toCharArray();
            }
        } else if (u == 4) {
            T t2 = (T) dVar.a();
            dVar.b(16);
            return t2;
        } else {
            Class<?> componentType = ((Class) type).getComponentType();
            JSONArray jSONArray = new JSONArray();
            bVar.a(componentType, jSONArray, obj);
            return (T) a(bVar, componentType, jSONArray);
        }
    }

    private <T> T a(com.alibaba.fastjson.parser.b bVar, Class<?> cls, JSONArray jSONArray) {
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
                    obj = com.alibaba.fastjson.h.d.a(obj, (Class<Object>) cls, bVar.p0);
                } else if (!cls.isInstance(obj)) {
                    obj = a(bVar, cls, (JSONArray) obj);
                }
                Array.set(t, i, obj);
            }
        }
        jSONArray.setRelatedArray(t);
        jSONArray.setComponentType(cls);
        return t;
    }
}
