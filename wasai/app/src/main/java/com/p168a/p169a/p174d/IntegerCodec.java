package com.p168a.p169a.p174d;

import com.p168a.p169a.JSONException;
import com.p168a.p169a.JSONObject;
import com.p168a.p169a.p172c.DefaultJSONParser;
import com.p168a.p169a.p172c.JSONLexer;
import com.p168a.p169a.p172c.p173a.ObjectDeserializer;
import com.p168a.p169a.p177f.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.a.a.d.ac */
/* loaded from: classes.dex */
public class IntegerCodec implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: a */
    public static IntegerCodec f7629a = new IntegerCodec();

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: b_ */
    public int mo16970b_() {
        return 2;
    }

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        SerializeWriter baVar = agVar.f7633b;
        Number number = (Number) obj;
        if (number == null) {
            baVar.m17004b(SerializerFeature.WriteNullNumberAsZero);
            return;
        }
        if (obj instanceof Long) {
            baVar.m17018a(number.longValue());
        } else {
            baVar.m17001c(number.intValue());
        }
        if (baVar.m17017a(SerializerFeature.WriteClassName)) {
            Class<?> cls = number.getClass();
            if (cls == Byte.class) {
                baVar.write(66);
            } else if (cls == Short.class) {
                baVar.write(83);
            }
        }
    }

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo16974a(DefaultJSONParser aVar, Type type, Object obj) {
        T t;
        JSONLexer cVar = aVar.f7456d;
        int a = cVar.mo17222a();
        if (a == 8) {
            cVar.mo17221a(16);
            return null;
        }
        if (a == 2) {
            try {
                int n = cVar.mo17187n();
                cVar.mo17221a(16);
                t = (T) Integer.valueOf(n);
            } catch (NumberFormatException e) {
                throw new JSONException("int value overflow, field : " + obj, e);
            }
        } else if (a == 3) {
            BigDecimal k = cVar.mo17153k();
            cVar.mo17221a(16);
            t = (T) Integer.valueOf(k.intValue());
        } else if (a == 12) {
            JSONObject eVar = new JSONObject(true);
            aVar.m17330a((Map) eVar);
            t = (T) TypeUtils.m16859m(eVar);
        } else {
            t = (T) TypeUtils.m16859m(aVar.m17310m());
        }
        return type == AtomicInteger.class ? (T) new AtomicInteger(((Integer) t).intValue()) : t;
    }
}
