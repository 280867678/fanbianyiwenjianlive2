package com.alibaba.fastjson.serializer;

import java.io.IOException;
import java.lang.reflect.Type;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: EnumSerializer.java */
/* loaded from: classes.dex */
public class i implements t {
    @Override // com.alibaba.fastjson.serializer.t
    public void a(m mVar, Object obj, Object obj2, Type type) throws IOException {
        z zVar = mVar.f3005b;
        if ((zVar.q0 & SerializerFeature.WriteEnumUsingToString.mask) != 0) {
            String str = ((Enum) obj).toString();
            if ((zVar.q0 & SerializerFeature.UseSingleQuotes.mask) != 0) {
                zVar.g(str);
            } else {
                zVar.a(str, (char) 0, false);
            }
        } else {
            zVar.writeInt(((Enum) obj).ordinal());
        }
    }
}
