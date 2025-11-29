package com.p168a.p169a.p174d;

import java.io.IOException;
import java.lang.reflect.Type;

/* renamed from: com.a.a.d.e */
/* loaded from: classes.dex */
public class AppendableSerializer implements ObjectSerializer {

    /* renamed from: a */
    public static final AppendableSerializer f7747a = new AppendableSerializer();

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        if (obj == null) {
            agVar.f7633b.m17004b(SerializerFeature.WriteNullStringAsEmpty);
        } else {
            agVar.m17075b(obj.toString());
        }
    }
}
