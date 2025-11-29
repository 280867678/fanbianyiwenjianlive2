package com.p168a.p169a.p174d;

import java.io.IOException;
import java.lang.reflect.Type;

/* renamed from: com.a.a.d.bd */
/* loaded from: classes.dex */
public class ToStringSerializer implements ObjectSerializer {

    /* renamed from: a */
    public static final ToStringSerializer f7742a = new ToStringSerializer();

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        SerializeWriter baVar = agVar.f7633b;
        if (obj == null) {
            baVar.m17007b();
        } else {
            baVar.m17012a(obj.toString());
        }
    }
}
