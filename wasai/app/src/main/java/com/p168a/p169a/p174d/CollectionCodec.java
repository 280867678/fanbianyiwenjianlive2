package com.p168a.p169a.p174d;

import com.p168a.p169a.p172c.p173a.ObjectDeserializer;
import com.p168a.p169a.p177f.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashSet;
import java.util.TreeSet;

/* renamed from: com.a.a.d.s */
/* loaded from: classes.dex */
public class CollectionCodec implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: a */
    public static final CollectionCodec f7765a = new CollectionCodec();

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: b_ */
    public int mo16970b_() {
        return 14;
    }

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        SerializeWriter baVar = agVar.f7633b;
        if (obj == null) {
            baVar.m17004b(SerializerFeature.WriteNullListAsEmpty);
            return;
        }
        Type type2 = null;
        if (baVar.m17017a(SerializerFeature.WriteClassName)) {
            type2 = TypeUtils.m16870e(type);
        }
        Collection collection = (Collection) obj;
        SerialContext avVar = agVar.f7635d;
        int i2 = 0;
        agVar.m17088a(avVar, obj, obj2, 0);
        if (baVar.m17017a(SerializerFeature.WriteClassName)) {
            if (HashSet.class == collection.getClass()) {
                baVar.append((CharSequence) "Set");
            } else if (TreeSet.class == collection.getClass()) {
                baVar.append((CharSequence) "TreeSet");
            }
        }
        try {
            baVar.append('[');
            for (Object obj3 : collection) {
                int i3 = i2 + 1;
                if (i2 != 0) {
                    baVar.append(',');
                }
                if (obj3 == null) {
                    baVar.m17007b();
                } else {
                    Class<?> cls = obj3.getClass();
                    if (cls == Integer.class) {
                        baVar.m17001c(((Integer) obj3).intValue());
                    } else if (cls == Long.class) {
                        baVar.m17018a(((Long) obj3).longValue());
                        if (baVar.m17017a(SerializerFeature.WriteClassName)) {
                            baVar.write(76);
                        }
                    } else {
                        agVar.m17084a(cls).mo16958a(agVar, obj3, Integer.valueOf(i3 - 1), type2, 0);
                    }
                }
                i2 = i3;
            }
            baVar.append(']');
        } finally {
            agVar.f7635d = avVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, com.a.a.b, java.util.Collection] */
    /* JADX WARN: Unknown variable types count: 2 */
    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> T mo16974a(com.p168a.p169a.p172c.DefaultJSONParser r3, java.lang.reflect.Type r4, java.lang.Object r5) {
        /*
            r2 = this;
            com.a.a.c.c r0 = r3.f7456d
            int r0 = r0.mo17222a()
            r1 = 8
            if (r0 != r1) goto L_0x0013
            com.a.a.c.c r3 = r3.f7456d
            r4 = 16
            r3.mo17221a(r4)
            r3 = 0
            return r3
        L_0x0013:
            java.lang.Class<com.a.a.b> r0 = com.p168a.p169a.JSONArray.class
            if (r4 != r0) goto L_0x0020
            com.a.a.b r4 = new com.a.a.b
            r4.<init>()
            r3.m17323b(r4)
            return r4
        L_0x0020:
            java.util.Collection r0 = com.p168a.p169a.p177f.TypeUtils.m16866g(r4)
            java.lang.reflect.Type r4 = com.p168a.p169a.p177f.TypeUtils.m16870e(r4)
            r3.m17333a(r4, r0, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p168a.p169a.p174d.CollectionCodec.mo16974a(com.a.a.c.a, java.lang.reflect.Type, java.lang.Object):java.lang.Object");
    }
}
