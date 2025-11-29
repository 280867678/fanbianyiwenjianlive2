package com.alibaba.fastjson.serializer;

import java.io.IOException;
import java.lang.reflect.Type;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alibaba.fastjson.serializer.i */
/* loaded from: classes.dex */
public class EnumSerializer implements ObjectSerializer {
    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    /* renamed from: a */
    public void mo33185a(JSONSerializer mVar, Object obj, Object obj2, Type type) throws IOException {
        SerializeWriter zVar = mVar.f10849b;
        if ((zVar.f10893c & SerializerFeature.WriteEnumUsingToString.mask) != 0) {
            String str = ((Enum) obj).toString();
            if ((zVar.f10893c & SerializerFeature.UseSingleQuotes.mask) != 0) {
                zVar.m33156c(str);
            } else {
                zVar.m33162a(str, (char) 0, false);
            }
        } else {
            zVar.m33158b(((Enum) obj).ordinal());
        }
    }
}
