package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.p089a.TypeUtils;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.p090a.ObjectDeserializer;
import java.io.IOException;
import java.lang.reflect.Type;

/* renamed from: com.alibaba.fastjson.serializer.f */
/* loaded from: classes.dex */
public final class BooleanCodec implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: a */
    public static final BooleanCodec f10836a = new BooleanCodec();

    private BooleanCodec() {
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    /* renamed from: a */
    public void mo33185a(JSONSerializer mVar, Object obj, Object obj2, Type type) throws IOException {
        SerializeWriter zVar = mVar.f10849b;
        Boolean bool = (Boolean) obj;
        if (bool == null) {
            if ((zVar.f10893c & SerializerFeature.WriteNullBooleanAsFalse.mask) != 0) {
                zVar.write("false");
            } else {
                zVar.m33175a();
            }
        } else if (bool.booleanValue()) {
            zVar.write("true");
        } else {
            zVar.write("false");
        }
    }

    @Override // com.alibaba.fastjson.parser.p090a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo33186a(DefaultJSONParser bVar, Type type, Object obj) {
        JSONLexer dVar = bVar.f10696c;
        int a = dVar.m33332a();
        if (a == 6) {
            dVar.m33312b(16);
            return (T) Boolean.TRUE;
        } else if (a == 7) {
            dVar.m33312b(16);
            return (T) Boolean.FALSE;
        } else if (a == 2) {
            int k = dVar.m33291k();
            dVar.m33312b(16);
            if (k == 1) {
                return (T) Boolean.TRUE;
            }
            return (T) Boolean.FALSE;
        } else {
            Object h = bVar.m33336h();
            if (h == null) {
                return null;
            }
            return (T) TypeUtils.m33415m(h);
        }
    }
}
