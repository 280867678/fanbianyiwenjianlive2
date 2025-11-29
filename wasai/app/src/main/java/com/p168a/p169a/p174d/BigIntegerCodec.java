package com.p168a.p169a.p174d;

import com.p168a.p169a.p172c.DefaultJSONParser;
import com.p168a.p169a.p172c.JSONLexer;
import com.p168a.p169a.p172c.p173a.ObjectDeserializer;
import com.p168a.p169a.p177f.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigInteger;

/* renamed from: com.a.a.d.m */
/* loaded from: classes.dex */
public class BigIntegerCodec implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: a */
    public static final BigIntegerCodec f7759a = new BigIntegerCodec();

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
        } else {
            baVar.write(((BigInteger) obj).toString());
        }
    }

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo16974a(DefaultJSONParser aVar, Type type, Object obj) {
        return (T) m16977a(aVar);
    }

    /* renamed from: a */
    public static <T> T m16977a(DefaultJSONParser aVar) {
        JSONLexer cVar = aVar.f7456d;
        if (cVar.mo17222a() == 2) {
            String s = cVar.mo17150s();
            cVar.mo17221a(16);
            return (T) new BigInteger(s);
        }
        Object m = aVar.m17310m();
        if (m == null) {
            return null;
        }
        return (T) TypeUtils.m16869f(m);
    }
}
