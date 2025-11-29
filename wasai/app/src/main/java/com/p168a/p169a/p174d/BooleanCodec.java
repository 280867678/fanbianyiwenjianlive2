package com.p168a.p169a.p174d;

import com.p168a.p169a.p172c.DefaultJSONParser;
import com.p168a.p169a.p172c.JSONLexer;
import com.p168a.p169a.p172c.p173a.ObjectDeserializer;
import com.p168a.p169a.p177f.TypeUtils;
import com.tencent.bugly.BUGLY;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.a.a.d.n */
/* loaded from: classes.dex */
public class BooleanCodec implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: a */
    public static final BooleanCodec f7760a = new BooleanCodec();

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: b_ */
    public int mo16970b_() {
        return 6;
    }

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        SerializeWriter baVar = agVar.f7633b;
        Boolean bool = (Boolean) obj;
        if (bool == null) {
            baVar.m17004b(SerializerFeature.WriteNullBooleanAsFalse);
        } else if (bool.booleanValue()) {
            baVar.write("true");
        } else {
            baVar.write(BUGLY.SDK_IS_DEV);
        }
    }

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo16974a(DefaultJSONParser aVar, Type type, Object obj) {
        T t;
        JSONLexer cVar = aVar.f7456d;
        if (cVar.mo17222a() == 6) {
            cVar.mo17221a(16);
            t = (T) Boolean.TRUE;
        } else if (cVar.mo17222a() == 7) {
            cVar.mo17221a(16);
            t = (T) Boolean.FALSE;
        } else if (cVar.mo17222a() == 2) {
            int n = cVar.mo17187n();
            cVar.mo17221a(16);
            if (n == 1) {
                t = (T) Boolean.TRUE;
            } else {
                t = (T) Boolean.FALSE;
            }
        } else {
            Object m = aVar.m17310m();
            if (m == null) {
                return null;
            }
            t = (T) TypeUtils.m16857o(m);
        }
        return type == AtomicBoolean.class ? (T) new AtomicBoolean(((Boolean) t).booleanValue()) : t;
    }
}
