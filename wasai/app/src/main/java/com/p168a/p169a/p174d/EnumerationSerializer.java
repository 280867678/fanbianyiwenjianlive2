package com.p168a.p169a.p174d;

import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Enumeration;

/* renamed from: com.a.a.d.y */
/* loaded from: classes.dex */
public class EnumerationSerializer implements ObjectSerializer {

    /* renamed from: a */
    public static EnumerationSerializer f7770a = new EnumerationSerializer();

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        SerializeWriter baVar = agVar.f7633b;
        if (obj == null) {
            baVar.m17004b(SerializerFeature.WriteNullListAsEmpty);
            return;
        }
        Type type2 = null;
        int i2 = 0;
        if (baVar.m17017a(SerializerFeature.WriteClassName) && (type instanceof ParameterizedType)) {
            type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        }
        Enumeration enumeration = (Enumeration) obj;
        SerialContext avVar = agVar.f7635d;
        agVar.m17088a(avVar, obj, obj2, 0);
        try {
            baVar.append('[');
            while (enumeration.hasMoreElements()) {
                Object nextElement = enumeration.nextElement();
                int i3 = i2 + 1;
                if (i2 != 0) {
                    baVar.append(',');
                }
                if (nextElement == null) {
                    baVar.m17007b();
                } else {
                    agVar.m17084a(nextElement.getClass()).mo16958a(agVar, nextElement, Integer.valueOf(i3 - 1), type2, 0);
                }
                i2 = i3;
            }
            baVar.append(']');
        } finally {
            agVar.f7635d = avVar;
        }
    }
}
