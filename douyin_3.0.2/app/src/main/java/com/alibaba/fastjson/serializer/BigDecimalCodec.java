package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.p083a.ObjectDeserializer;
import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;

/* renamed from: com.alibaba.fastjson.serializer.e */
/* loaded from: classes.dex */
public class BigDecimalCodec implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: a */
    public static final BigDecimalCodec f9305a = new BigDecimalCodec();

    private BigDecimalCodec() {
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    /* renamed from: a */
    public void mo29341a(JSONSerializer mVar, Object obj, Object obj2, Type type) throws IOException {
        SerializeWriter zVar = mVar.f9319b;
        if (obj == null) {
            if ((zVar.f9363c & SerializerFeature.WriteNullNumberAsZero.mask) != 0) {
                zVar.write(48);
            } else {
                zVar.m29331a();
            }
        } else if (obj instanceof BigInteger) {
            zVar.write(((BigInteger) obj).toString());
        } else {
            BigDecimal bigDecimal = (BigDecimal) obj;
            zVar.write(bigDecimal.toString());
            if ((zVar.f9363c & SerializerFeature.WriteClassName.mask) != 0 && type != BigDecimal.class && bigDecimal.scale() == 0) {
                zVar.write(46);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [java.math.BigDecimal, T] */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // com.alibaba.fastjson.parser.p083a.ObjectDeserializer
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> T mo29342a(com.alibaba.fastjson.parser.DefaultJSONParser r4, java.lang.reflect.Type r5, java.lang.Object r6) {
        /*
            r3 = this;
            com.alibaba.fastjson.parser.d r6 = r4.f9166c
            int r0 = r6.m29488a()
            r1 = 16
            r2 = 2
            if (r0 != r2) goto L_0x0026
            java.lang.Class<java.math.BigInteger> r4 = java.math.BigInteger.class
            if (r5 != r4) goto L_0x001e
            java.lang.String r4 = r6.m29461d()
            r6.m29468b(r1)
            java.math.BigInteger r5 = new java.math.BigInteger
            r6 = 10
            r5.<init>(r4, r6)
            return r5
        L_0x001e:
            java.math.BigDecimal r4 = r6.m29432u()
            r6.m29468b(r1)
            return r4
        L_0x0026:
            r2 = 3
            if (r0 != r2) goto L_0x003a
            java.math.BigDecimal r4 = r6.m29432u()
            r6.m29468b(r1)
            java.lang.Class<java.math.BigInteger> r6 = java.math.BigInteger.class
            if (r5 != r6) goto L_0x0039
            java.math.BigInteger r4 = r4.toBigInteger()
            return r4
        L_0x0039:
            return r4
        L_0x003a:
            java.lang.Object r4 = r4.m29492h()
            if (r4 != 0) goto L_0x0042
            r4 = 0
            return r4
        L_0x0042:
            java.lang.Class<java.math.BigInteger> r6 = java.math.BigInteger.class
            if (r5 != r6) goto L_0x004b
            java.math.BigInteger r4 = com.alibaba.fastjson.p082a.TypeUtils.m29578f(r4)
            return r4
        L_0x004b:
            java.math.BigDecimal r4 = com.alibaba.fastjson.p082a.TypeUtils.m29579e(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.serializer.BigDecimalCodec.mo29342a(com.alibaba.fastjson.parser.b, java.lang.reflect.Type, java.lang.Object):java.lang.Object");
    }
}
