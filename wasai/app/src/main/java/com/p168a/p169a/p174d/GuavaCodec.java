package com.p168a.p169a.p174d;

import com.google.common.collect.Multimap;
import java.io.IOException;
import java.lang.reflect.Type;

/* renamed from: com.a.a.d.ab */
/* loaded from: classes.dex */
public class GuavaCodec implements ObjectSerializer {

    /* renamed from: a */
    public static GuavaCodec f7628a = new GuavaCodec();

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        SerializeWriter baVar = agVar.f7633b;
        if (obj instanceof Multimap) {
            agVar.m17073c(((Multimap) obj).asMap());
        }
    }
}
