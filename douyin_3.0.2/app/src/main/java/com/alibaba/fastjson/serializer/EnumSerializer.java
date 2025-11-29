package com.alibaba.fastjson.serializer;

import java.io.IOException;
import java.lang.reflect.Type;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alibaba.fastjson.serializer.i */
/* loaded from: classes.dex */
public class EnumSerializer implements ObjectSerializer {
    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    /* renamed from: a */
    public void mo29341a(JSONSerializer mVar, Object obj, Object obj2, Type type) throws IOException {
        SerializeWriter zVar = mVar.f9319b;
        if ((zVar.f9363c & SerializerFeature.WriteEnumUsingToString.mask) != 0) {
            String str = ((Enum) obj).toString();
            if ((zVar.f9363c & SerializerFeature.UseSingleQuotes.mask) != 0) {
                zVar.m29312c(str);
            } else {
                zVar.m29318a(str, (char) 0, false);
            }
        } else {
            zVar.m29314b(((Enum) obj).ordinal());
        }
    }
}
