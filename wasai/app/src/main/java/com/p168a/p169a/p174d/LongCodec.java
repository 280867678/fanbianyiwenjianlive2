package com.p168a.p169a.p174d;

import com.p168a.p169a.JSONObject;
import com.p168a.p169a.p172c.DefaultJSONParser;
import com.p168a.p169a.p172c.JSONLexer;
import com.p168a.p169a.p172c.p173a.ObjectDeserializer;
import com.p168a.p169a.p177f.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.a.a.d.al */
/* loaded from: classes.dex */
public class LongCodec implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: a */
    public static LongCodec f7646a = new LongCodec();

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: b_ */
    public int mo16970b_() {
        return 2;
    }

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        SerializeWriter baVar = agVar.f7633b;
        if (obj == null) {
            baVar.m17004b(SerializerFeature.WriteNullNumberAsZero);
            return;
        }
        long longValue = ((Long) obj).longValue();
        baVar.m17018a(longValue);
        if (baVar.m17017a(SerializerFeature.WriteClassName) && longValue <= 2147483647L && longValue >= -2147483648L && type != Long.class && type != Long.TYPE) {
            baVar.write(76);
        }
    }

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo16974a(DefaultJSONParser aVar, Type type, Object obj) {
        T t;
        JSONLexer cVar = aVar.f7456d;
        int a = cVar.mo17222a();
        if (a == 2) {
            long q = cVar.mo17185q();
            cVar.mo17221a(16);
            t = (T) Long.valueOf(q);
        } else {
            if (a == 12) {
                JSONObject eVar = new JSONObject(true);
                aVar.m17330a((Map) eVar);
                t = (T) TypeUtils.m16860l(eVar);
            } else {
                t = (T) TypeUtils.m16860l(aVar.m17310m());
            }
            if (t == null) {
                return null;
            }
        }
        return type == AtomicLong.class ? (T) new AtomicLong(((Long) t).longValue()) : t;
    }
}
