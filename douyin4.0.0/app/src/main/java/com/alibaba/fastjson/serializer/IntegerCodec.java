package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.p089a.TypeUtils;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.p090a.ObjectDeserializer;
import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigDecimal;

/* renamed from: com.alibaba.fastjson.serializer.k */
/* loaded from: classes.dex */
public final class IntegerCodec implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: a */
    public static IntegerCodec f10847a = new IntegerCodec();

    private IntegerCodec() {
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    /* renamed from: a */
    public void mo33185a(JSONSerializer mVar, Object obj, Object obj2, Type type) throws IOException {
        SerializeWriter zVar = mVar.f10849b;
        Number number = (Number) obj;
        if (number != null) {
            if (obj instanceof Long) {
                zVar.m33172a(number.longValue());
            } else {
                zVar.m33158b(number.intValue());
            }
            if ((zVar.f10893c & SerializerFeature.WriteClassName.mask) != 0) {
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
        } else if ((zVar.f10893c & SerializerFeature.WriteNullNumberAsZero.mask) != 0) {
            zVar.write(48);
        } else {
            zVar.m33175a();
        }
    }

    @Override // com.alibaba.fastjson.parser.p090a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo33186a(DefaultJSONParser bVar, Type type, Object obj) {
        T t;
        JSONLexer dVar = bVar.f10696c;
        int a = dVar.m33332a();
        if (a == 8) {
            dVar.m33312b(16);
            return null;
        } else if (a == 2) {
            if (type == Long.TYPE || type == Long.class) {
                t = (T) Long.valueOf(dVar.m33277t());
            } else {
                try {
                    t = (T) Integer.valueOf(dVar.m33291k());
                } catch (NumberFormatException e) {
                    throw new JSONException("int value overflow, field : " + obj, e);
                }
            }
            dVar.m33312b(16);
            return t;
        } else if (a == 3) {
            BigDecimal u = dVar.m33276u();
            dVar.m33312b(16);
            if (type == Long.TYPE || type == Long.class) {
                return (T) Long.valueOf(u.longValue());
            }
            return (T) Integer.valueOf(u.intValue());
        } else {
            T t2 = (T) bVar.m33336h();
            try {
                if (!(type == Long.TYPE || type == Long.class)) {
                    t2 = (T) TypeUtils.m33417k(t2);
                    return t2;
                }
                t2 = (T) TypeUtils.m33418j(t2);
                return t2;
            } catch (Exception e2) {
                throw new JSONException("cast error, field : " + obj + ", value " + t2, e2);
            }
        }
    }
}
