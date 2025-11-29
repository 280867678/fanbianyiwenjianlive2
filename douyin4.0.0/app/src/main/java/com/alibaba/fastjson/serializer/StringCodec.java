package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.p090a.ObjectDeserializer;
import java.io.IOException;
import java.lang.reflect.Type;

/* renamed from: com.alibaba.fastjson.serializer.ab */
/* loaded from: classes.dex */
public class StringCodec implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: a */
    public static StringCodec f10828a = new StringCodec();

    private StringCodec() {
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    /* renamed from: a */
    public void mo33185a(JSONSerializer mVar, Object obj, Object obj2, Type type) throws IOException {
        String str = (String) obj;
        SerializeWriter zVar = mVar.f10849b;
        if (str == null) {
            zVar.m33175a();
        } else {
            zVar.m33157b(str);
        }
    }

    @Override // com.alibaba.fastjson.parser.p090a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo33186a(DefaultJSONParser bVar, Type type, Object obj) {
        return (T) bVar.m33335i();
    }
}
