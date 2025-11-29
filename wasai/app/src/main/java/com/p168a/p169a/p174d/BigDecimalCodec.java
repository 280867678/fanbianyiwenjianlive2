package com.p168a.p169a.p174d;

import com.p168a.p169a.p172c.DefaultJSONParser;
import com.p168a.p169a.p172c.JSONLexer;
import com.p168a.p169a.p172c.p173a.ObjectDeserializer;
import com.p168a.p169a.p177f.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigDecimal;

/* renamed from: com.a.a.d.l */
/* loaded from: classes.dex */
public class BigDecimalCodec implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: a */
    public static final BigDecimalCodec f7758a = new BigDecimalCodec();

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: b_ */
    public int mo16970b_() {
        return 2;
    }

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        String str;
        SerializeWriter baVar = agVar.f7633b;
        if (obj == null) {
            baVar.m17004b(SerializerFeature.WriteNullNumberAsZero);
            return;
        }
        BigDecimal bigDecimal = (BigDecimal) obj;
        if (baVar.m17017a(SerializerFeature.WriteBigDecimalAsPlain)) {
            str = bigDecimal.toPlainString();
        } else {
            str = bigDecimal.toString();
        }
        baVar.write(str);
        if (baVar.m17017a(SerializerFeature.WriteClassName) && type != BigDecimal.class && bigDecimal.scale() == 0) {
            baVar.write(46);
        }
    }

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo16974a(DefaultJSONParser aVar, Type type, Object obj) {
        return (T) m16978a(aVar);
    }

    /* renamed from: a */
    public static <T> T m16978a(DefaultJSONParser aVar) {
        JSONLexer cVar = aVar.f7456d;
        if (cVar.mo17222a() == 2) {
            T t = (T) cVar.mo17153k();
            cVar.mo17221a(16);
            return t;
        } else if (cVar.mo17222a() == 3) {
            T t2 = (T) cVar.mo17153k();
            cVar.mo17221a(16);
            return t2;
        } else {
            Object m = aVar.m17310m();
            if (m == null) {
                return null;
            }
            return (T) TypeUtils.m16872e(m);
        }
    }
}
