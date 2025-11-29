package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.b;
import com.alibaba.fastjson.parser.d;
import com.alibaba.fastjson.parser.p.f;
import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigDecimal;

/* compiled from: IntegerCodec.java */
/* loaded from: classes.dex */
public final class k implements t, f {

    /* renamed from: a  reason: collision with root package name */
    public static k f3003a = new k();

    private k() {
    }

    @Override // com.alibaba.fastjson.serializer.t
    public void a(m mVar, Object obj, Object obj2, Type type) throws IOException {
        z zVar = mVar.f3005b;
        Number number = (Number) obj;
        if (number != null) {
            if (obj instanceof Long) {
                zVar.writeLong(number.longValue());
            } else {
                zVar.writeInt(number.intValue());
            }
            if ((zVar.q0 & SerializerFeature.WriteClassName.mask) != 0) {
                Class<?> cls = number.getClass();
                if (cls == Byte.class) {
                    zVar.write(66);
                } else if (cls == Short.class) {
                    zVar.write(83);
                } else if (cls == Long.class) {
                    long longValue = number.longValue();
                    if (longValue <= 2147483647L && longValue >= -2147483648L && type != Long.class) {
                        zVar.write(76);
                    }
                }
            }
        } else if ((zVar.q0 & SerializerFeature.WriteNullNumberAsZero.mask) != 0) {
            zVar.write(48);
        } else {
            zVar.Q();
        }
    }

    @Override // com.alibaba.fastjson.parser.p.f
    public <T> T a(b bVar, Type type, Object obj) {
        T t;
        d dVar = bVar.s0;
        int u = dVar.u();
        if (u == 8) {
            dVar.b(16);
            return null;
        } else if (u == 2) {
            if (type == Long.TYPE || type == Long.class) {
                t = (T) Long.valueOf(dVar.h());
            } else {
                try {
                    t = (T) Integer.valueOf(dVar.e());
                } catch (NumberFormatException e) {
                    throw new JSONException("int value overflow, field : " + obj, e);
                }
            }
            dVar.b(16);
            return t;
        } else if (u == 3) {
            BigDecimal c2 = dVar.c();
            dVar.b(16);
            if (type == Long.TYPE || type == Long.class) {
                return (T) Long.valueOf(c2.longValue());
            }
            return (T) Integer.valueOf(c2.intValue());
        } else {
            T t2 = (T) bVar.V();
            try {
                if (!(type == Long.TYPE || type == Long.class)) {
                    t2 = (T) com.alibaba.fastjson.h.d.j(t2);
                    return t2;
                }
                t2 = (T) com.alibaba.fastjson.h.d.k(t2);
                return t2;
            } catch (Exception e2) {
                throw new JSONException("cast error, field : " + obj + ", value " + t2, e2);
            }
        }
    }
}
