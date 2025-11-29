package com.p168a.p169a.p174d;

import com.p168a.p169a.p172c.p173a.ObjectDeserializer;
import com.tencent.bugly.BUGLY;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* renamed from: com.a.a.d.g */
/* loaded from: classes.dex */
public class AtomicCodec implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: a */
    public static final AtomicCodec f7750a = new AtomicCodec();

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: b_ */
    public int mo16970b_() {
        return 14;
    }

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        SerializeWriter baVar = agVar.f7633b;
        if (obj instanceof AtomicInteger) {
            baVar.m17001c(((AtomicInteger) obj).get());
        } else if (obj instanceof AtomicLong) {
            baVar.m17018a(((AtomicLong) obj).get());
        } else if (obj instanceof AtomicBoolean) {
            baVar.append((CharSequence) (((AtomicBoolean) obj).get() ? "true" : BUGLY.SDK_IS_DEV));
        } else if (obj == null) {
            baVar.m17004b(SerializerFeature.WriteNullListAsEmpty);
        } else {
            int i2 = 0;
            if (obj instanceof AtomicIntegerArray) {
                AtomicIntegerArray atomicIntegerArray = (AtomicIntegerArray) obj;
                int length = atomicIntegerArray.length();
                baVar.write(91);
                while (i2 < length) {
                    int i3 = atomicIntegerArray.get(i2);
                    if (i2 != 0) {
                        baVar.write(44);
                    }
                    baVar.m17001c(i3);
                    i2++;
                }
                baVar.write(93);
                return;
            }
            AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
            int length2 = atomicLongArray.length();
            baVar.write(91);
            while (i2 < length2) {
                long j = atomicLongArray.get(i2);
                if (i2 != 0) {
                    baVar.write(44);
                }
                baVar.m17018a(j);
                i2++;
            }
            baVar.write(93);
        }
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [T, java.util.concurrent.atomic.AtomicLongArray] */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, java.util.concurrent.atomic.AtomicIntegerArray] */
    /* JADX WARN: Unknown variable types count: 2 */
    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> T mo16974a(com.p168a.p169a.p172c.DefaultJSONParser r4, java.lang.reflect.Type r5, java.lang.Object r6) {
        /*
            r3 = this;
            com.a.a.c.c r6 = r4.f7456d
            int r6 = r6.mo17222a()
            r0 = 8
            if (r6 != r0) goto L_0x0013
            com.a.a.c.c r4 = r4.f7456d
            r5 = 16
            r4.mo17221a(r5)
            r4 = 0
            return r4
        L_0x0013:
            com.a.a.b r6 = new com.a.a.b
            r6.<init>()
            r4.m17323b(r6)
            java.lang.Class<java.util.concurrent.atomic.AtomicIntegerArray> r4 = java.util.concurrent.atomic.AtomicIntegerArray.class
            r0 = 0
            if (r5 != r4) goto L_0x003e
            java.util.concurrent.atomic.AtomicIntegerArray r4 = new java.util.concurrent.atomic.AtomicIntegerArray
            int r5 = r6.size()
            r4.<init>(r5)
        L_0x0029:
            int r5 = r6.size()
            if (r0 >= r5) goto L_0x003d
            java.lang.Integer r5 = r6.m17399b(r0)
            int r5 = r5.intValue()
            r4.set(r0, r5)
            int r0 = r0 + 1
            goto L_0x0029
        L_0x003d:
            return r4
        L_0x003e:
            java.util.concurrent.atomic.AtomicLongArray r4 = new java.util.concurrent.atomic.AtomicLongArray
            int r5 = r6.size()
            r4.<init>(r5)
        L_0x0047:
            int r5 = r6.size()
            if (r0 >= r5) goto L_0x005b
            java.lang.Long r5 = r6.m17397c(r0)
            long r1 = r5.longValue()
            r4.set(r0, r1)
            int r0 = r0 + 1
            goto L_0x0047
        L_0x005b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p168a.p169a.p174d.AtomicCodec.mo16974a(com.a.a.c.a, java.lang.reflect.Type, java.lang.Object):java.lang.Object");
    }
}
