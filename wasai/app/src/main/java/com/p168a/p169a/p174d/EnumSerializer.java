package com.p168a.p169a.p174d;

import java.io.IOException;
import java.lang.reflect.Type;

/* renamed from: com.a.a.d.x */
/* loaded from: classes.dex */
public class EnumSerializer implements ObjectSerializer {

    /* renamed from: a */
    public static final EnumSerializer f7769a = new EnumSerializer();

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        agVar.f7633b.m17013a((Enum) obj);
    }
}
