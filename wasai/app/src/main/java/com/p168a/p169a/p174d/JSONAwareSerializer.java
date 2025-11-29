package com.p168a.p169a.p174d;

import com.p168a.p169a.JSONAware;
import java.io.IOException;
import java.lang.reflect.Type;

/* renamed from: com.a.a.d.ad */
/* loaded from: classes.dex */
public class JSONAwareSerializer implements ObjectSerializer {

    /* renamed from: a */
    public static JSONAwareSerializer f7630a = new JSONAwareSerializer();

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        agVar.f7633b.write(((JSONAware) obj).mo16855a());
    }
}
