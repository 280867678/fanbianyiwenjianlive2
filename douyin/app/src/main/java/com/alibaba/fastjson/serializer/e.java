package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.p.f;
import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;

/* compiled from: BigDecimalCodec.java */
/* loaded from: classes.dex */
public class e implements t, f {

    /* renamed from: a  reason: collision with root package name */
    public static final e f2997a = new e();

    private e() {
    }

    @Override // com.alibaba.fastjson.serializer.t
    public void a(m mVar, Object obj, Object obj2, Type type) throws IOException {
        z zVar = mVar.f3005b;
        if (obj == null) {
            if ((zVar.q0 & SerializerFeature.WriteNullNumberAsZero.mask) != 0) {
                zVar.write(48);
            } else {
                zVar.Q();
            }
        } else if (obj instanceof BigInteger) {
            zVar.write(((BigInteger) obj).toString());
        } else {
            BigDecimal bigDecimal = (BigDecimal) obj;
            zVar.write(bigDecimal.toString());
            if ((zVar.q0 & SerializerFeature.WriteClassName.mask) != 0 && type != BigDecimal.class && bigDecimal.scale() == 0) {
                zVar.write(46);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [java.math.BigDecimal, T] */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // com.alibaba.fastjson.parser.p.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> T a(com.alibaba.fastjson.parser.b r4, java.lang.reflect.Type r5, java.lang.Object r6) {
        /*
            r3 = this;
            com.alibaba.fastjson.parser.d r6 = r4.s0
            int r0 = r6.u()
            r1 = 16
            r2 = 2
            if (r0 != r2) goto L_0x0026
            java.lang.Class<java.math.BigInteger> r4 = java.math.BigInteger.class
            if (r5 != r4) goto L_0x001e
            java.lang.String r4 = r6.l()
            r6.b(r1)
            java.math.BigInteger r5 = new java.math.BigInteger
            r6 = 10
            r5.<init>(r4, r6)
            return r5
        L_0x001e:
            java.math.BigDecimal r4 = r6.c()
            r6.b(r1)
            return r4
        L_0x0026:
            r2 = 3
            if (r0 != r2) goto L_0x0039
            java.math.BigDecimal r4 = r6.c()
            r6.b(r1)
            java.lang.Class<java.math.BigInteger> r6 = java.math.BigInteger.class
            if (r5 != r6) goto L_0x0038
            java.math.BigInteger r4 = r4.toBigInteger()
        L_0x0038:
            return r4
        L_0x0039:
            java.lang.Object r4 = r4.V()
            if (r4 != 0) goto L_0x0041
            r4 = 0
            return r4
        L_0x0041:
            java.lang.Class<java.math.BigInteger> r6 = java.math.BigInteger.class
            if (r5 != r6) goto L_0x004a
            java.math.BigInteger r4 = com.alibaba.fastjson.h.d.b(r4)
            return r4
        L_0x004a:
            java.math.BigDecimal r4 = com.alibaba.fastjson.h.d.a(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.serializer.e.a(com.alibaba.fastjson.parser.b, java.lang.reflect.Type, java.lang.Object):java.lang.Object");
    }
}
