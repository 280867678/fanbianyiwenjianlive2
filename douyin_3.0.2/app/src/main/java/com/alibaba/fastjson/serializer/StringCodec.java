package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.p083a.ObjectDeserializer;
import java.io.IOException;
import java.lang.reflect.Type;

/* renamed from: com.alibaba.fastjson.serializer.ab */
/* loaded from: classes.dex */
public class StringCodec implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: a */
    public static StringCodec f9298a = new StringCodec();

    private StringCodec() {
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    /* renamed from: a */
    public void mo29341a(JSONSerializer mVar, Object obj, Object obj2, Type type) throws IOException {
        String str = (String) obj;
        SerializeWriter zVar = mVar.f9319b;
        if (str == null) {
            zVar.m29331a();
        } else {
            zVar.m29313b(str);
        }
    }

    @Override // com.alibaba.fastjson.parser.p083a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo29342a(DefaultJSONParser bVar, Type type, Object obj) {
        return (T) bVar.m29491i();
    }
}
