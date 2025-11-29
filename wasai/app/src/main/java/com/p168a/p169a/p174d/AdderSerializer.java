package com.p168a.p169a.p174d;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.DoubleAdder;
import java.util.concurrent.atomic.LongAdder;

/* renamed from: com.a.a.d.b */
/* loaded from: classes.dex */
public class AdderSerializer implements ObjectSerializer {

    /* renamed from: a */
    public static final AdderSerializer f7686a = new AdderSerializer();

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        SerializeWriter baVar = agVar.f7633b;
        if (obj instanceof LongAdder) {
            baVar.m17024a('{', "value", ((LongAdder) obj).longValue());
            baVar.write(125);
        } else if (obj instanceof DoubleAdder) {
            baVar.m17026a('{', "value", ((DoubleAdder) obj).doubleValue());
            baVar.write(125);
        }
    }
}
