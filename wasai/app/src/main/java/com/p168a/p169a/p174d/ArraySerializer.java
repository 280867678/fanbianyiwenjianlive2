package com.p168a.p169a.p174d;

import java.io.IOException;
import java.lang.reflect.Type;

/* renamed from: com.a.a.d.f */
/* loaded from: classes.dex */
public class ArraySerializer implements ObjectSerializer {

    /* renamed from: a */
    private final Class<?> f7748a;

    /* renamed from: b */
    private final ObjectSerializer f7749b;

    public ArraySerializer(Class<?> cls, ObjectSerializer aqVar) {
        this.f7748a = cls;
        this.f7749b = aqVar;
    }

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public final void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        SerializeWriter baVar = agVar.f7633b;
        if (obj == null) {
            baVar.m17004b(SerializerFeature.WriteNullListAsEmpty);
            return;
        }
        Object[] objArr = (Object[]) obj;
        int length = objArr.length;
        SerialContext avVar = agVar.f7635d;
        agVar.m17088a(avVar, obj, obj2, 0);
        try {
            baVar.append('[');
            for (int i2 = 0; i2 < length; i2++) {
                if (i2 != 0) {
                    baVar.append(',');
                }
                Object obj3 = objArr[i2];
                if (obj3 == null) {
                    if (!baVar.m17017a(SerializerFeature.WriteNullStringAsEmpty) || !(obj instanceof String[])) {
                        baVar.append((CharSequence) "null");
                    } else {
                        baVar.m17012a("");
                    }
                } else if (obj3.getClass() == this.f7748a) {
                    this.f7749b.mo16958a(agVar, obj3, Integer.valueOf(i2), null, 0);
                } else {
                    agVar.m17084a(obj3.getClass()).mo16958a(agVar, obj3, Integer.valueOf(i2), null, 0);
                }
            }
            baVar.append(']');
        } finally {
            agVar.f7635d = avVar;
        }
    }
}
