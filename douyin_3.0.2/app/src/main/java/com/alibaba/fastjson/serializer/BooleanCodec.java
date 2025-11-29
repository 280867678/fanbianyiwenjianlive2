package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.p082a.TypeUtils;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.p083a.ObjectDeserializer;
import java.io.IOException;
import java.lang.reflect.Type;

/* renamed from: com.alibaba.fastjson.serializer.f */
/* loaded from: classes.dex */
public final class BooleanCodec implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: a */
    public static final BooleanCodec f9306a = new BooleanCodec();

    private BooleanCodec() {
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    /* renamed from: a */
    public void mo29341a(JSONSerializer mVar, Object obj, Object obj2, Type type) throws IOException {
        SerializeWriter zVar = mVar.f9319b;
        Boolean bool = (Boolean) obj;
        if (bool == null) {
            if ((zVar.f9363c & SerializerFeature.WriteNullBooleanAsFalse.mask) != 0) {
                zVar.write("false");
            } else {
                zVar.m29331a();
            }
        } else if (bool.booleanValue()) {
            zVar.write("true");
        } else {
            zVar.write("false");
        }
    }

    @Override // com.alibaba.fastjson.parser.p083a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo29342a(DefaultJSONParser bVar, Type type, Object obj) {
        JSONLexer dVar = bVar.f9166c;
        int a = dVar.m29488a();
        if (a == 6) {
            dVar.m29468b(16);
            return (T) Boolean.TRUE;
        } else if (a == 7) {
            dVar.m29468b(16);
            return (T) Boolean.FALSE;
        } else if (a == 2) {
            int k = dVar.m29447k();
            dVar.m29468b(16);
            if (k == 1) {
                return (T) Boolean.TRUE;
            }
            return (T) Boolean.FALSE;
        } else {
            Object h = bVar.m29492h();
            if (h == null) {
                return null;
            }
            return (T) TypeUtils.m29571m(h);
        }
    }
}
