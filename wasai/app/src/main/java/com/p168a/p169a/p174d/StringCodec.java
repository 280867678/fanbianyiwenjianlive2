package com.p168a.p169a.p174d;

import com.p168a.p169a.p172c.DefaultJSONParser;
import com.p168a.p169a.p172c.JSONLexer;
import com.p168a.p169a.p172c.p173a.ObjectDeserializer;
import java.io.IOException;
import java.lang.reflect.Type;

/* renamed from: com.a.a.d.bc */
/* loaded from: classes.dex */
public class StringCodec implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: a */
    public static StringCodec f7741a = new StringCodec();

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: b_ */
    public int mo16970b_() {
        return 4;
    }

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        m16995a(agVar, (String) obj);
    }

    /* renamed from: a */
    public void m16995a(JSONSerializer agVar, String str) {
        SerializeWriter baVar = agVar.f7633b;
        if (str == null) {
            baVar.m17004b(SerializerFeature.WriteNullStringAsEmpty);
        } else {
            baVar.m17012a(str);
        }
    }

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo16974a(DefaultJSONParser aVar, Type type, Object obj) {
        if (type == StringBuffer.class) {
            JSONLexer cVar = aVar.f7456d;
            if (cVar.mo17222a() == 4) {
                String l = cVar.mo17152l();
                cVar.mo17221a(16);
                return (T) new StringBuffer(l);
            }
            Object m = aVar.m17310m();
            if (m == null) {
                return null;
            }
            return (T) new StringBuffer(m.toString());
        } else if (type != StringBuilder.class) {
            return (T) m16996a(aVar);
        } else {
            JSONLexer cVar2 = aVar.f7456d;
            if (cVar2.mo17222a() == 4) {
                String l2 = cVar2.mo17152l();
                cVar2.mo17221a(16);
                return (T) new StringBuilder(l2);
            }
            Object m2 = aVar.m17310m();
            if (m2 == null) {
                return null;
            }
            return (T) new StringBuilder(m2.toString());
        }
    }

    /* renamed from: a */
    public static <T> T m16996a(DefaultJSONParser aVar) {
        JSONLexer n = aVar.m17309n();
        if (n.mo17222a() == 4) {
            T t = (T) n.mo17152l();
            n.mo17221a(16);
            return t;
        } else if (n.mo17222a() == 2) {
            T t2 = (T) n.mo17150s();
            n.mo17221a(16);
            return t2;
        } else {
            Object m = aVar.m17310m();
            if (m == null) {
                return null;
            }
            return (T) m.toString();
        }
    }
}
