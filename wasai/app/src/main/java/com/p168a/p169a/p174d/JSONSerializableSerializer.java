package com.p168a.p169a.p174d;

import java.io.IOException;
import java.lang.reflect.Type;

/* renamed from: com.a.a.d.af */
/* loaded from: classes.dex */
public class JSONSerializableSerializer implements ObjectSerializer {

    /* renamed from: a */
    public static JSONSerializableSerializer f7631a = new JSONSerializableSerializer();

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        ((JSONSerializable) obj).mo16957a(agVar, obj2, type, i);
    }
}
