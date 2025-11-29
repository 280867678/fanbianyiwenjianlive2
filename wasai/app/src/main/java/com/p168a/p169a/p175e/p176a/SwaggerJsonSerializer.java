package com.p168a.p169a.p175e.p176a;

import com.p168a.p169a.p174d.JSONSerializer;
import com.p168a.p169a.p174d.ObjectSerializer;
import java.io.IOException;
import java.lang.reflect.Type;
import springfox.documentation.spring.web.json.Json;

/* renamed from: com.a.a.e.a.a */
/* loaded from: classes.dex */
public class SwaggerJsonSerializer implements ObjectSerializer {

    /* renamed from: a */
    public static final SwaggerJsonSerializer f7788a = new SwaggerJsonSerializer();

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        agVar.m17070f().write(((Json) obj).value());
    }
}
