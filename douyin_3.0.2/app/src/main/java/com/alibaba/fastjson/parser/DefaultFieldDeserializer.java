package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.p082a.FieldInfo;
import com.alibaba.fastjson.parser.p083a.FieldDeserializer;
import com.alibaba.fastjson.parser.p083a.ObjectDeserializer;

/* renamed from: com.alibaba.fastjson.parser.a */
/* loaded from: classes.dex */
public class DefaultFieldDeserializer extends FieldDeserializer {

    /* renamed from: a */
    protected ObjectDeserializer f9156a;

    public DefaultFieldDeserializer(ParserConfig lVar, Class<?> cls, FieldInfo aVar) {
        super(cls, aVar, 2);
    }

    /* renamed from: a */
    public ObjectDeserializer m29534a(ParserConfig lVar) {
        if (this.f9156a == null) {
            this.f9156a = lVar.m29409a(this.f9157b.f9106f, this.f9157b.f9107g);
        }
        return this.f9156a;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0098  */
    @Override // com.alibaba.fastjson.parser.p083a.FieldDeserializer
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo29403a(com.alibaba.fastjson.parser.DefaultJSONParser r6, java.lang.Object r7, java.lang.reflect.Type r8, java.util.Map<java.lang.String, java.lang.Object> r9) {
        /*
            r5 = this;
            com.alibaba.fastjson.parser.a.f r0 = r5.f9156a
            if (r0 != 0) goto L_0x0014
            com.alibaba.fastjson.parser.l r0 = r6.f9165b
            com.alibaba.fastjson.a.a r1 = r5.f9157b
            java.lang.Class<?> r1 = r1.f9106f
            com.alibaba.fastjson.a.a r2 = r5.f9157b
            java.lang.reflect.Type r2 = r2.f9107g
            com.alibaba.fastjson.parser.a.f r0 = r0.m29409a(r1, r2)
            r5.f9156a = r0
        L_0x0014:
            com.alibaba.fastjson.a.a r0 = r5.f9157b
            java.lang.reflect.Type r0 = r0.f9107g
            boolean r1 = r8 instanceof java.lang.reflect.ParameterizedType
            if (r1 == 0) goto L_0x0030
            com.alibaba.fastjson.parser.k r2 = r6.f9167d
            if (r2 == 0) goto L_0x0022
            r2.f9270d = r8
        L_0x0022:
            java.lang.Class<?> r2 = r5.f9158c
            java.lang.reflect.Type r0 = com.alibaba.fastjson.p082a.FieldInfo.m29621a(r2, r8, r0)
            com.alibaba.fastjson.parser.l r2 = r6.f9165b
            com.alibaba.fastjson.parser.a.f r2 = r2.m29407a(r0)
            r5.f9156a = r2
        L_0x0030:
            boolean r2 = r0 instanceof java.lang.reflect.ParameterizedType
            if (r2 == 0) goto L_0x0064
            if (r1 == 0) goto L_0x0064
            r1 = r0
            java.lang.reflect.ParameterizedType r1 = (java.lang.reflect.ParameterizedType) r1
            java.lang.reflect.ParameterizedType r8 = (java.lang.reflect.ParameterizedType) r8
            java.lang.reflect.Type[] r2 = r1.getActualTypeArguments()
            java.lang.reflect.Type r3 = r8.getRawType()
            boolean r4 = r3 instanceof java.lang.Class
            if (r4 == 0) goto L_0x0064
            java.lang.Class r3 = (java.lang.Class) r3
            java.lang.reflect.TypeVariable[] r3 = r3.getTypeParameters()
            java.lang.reflect.Type[] r8 = r8.getActualTypeArguments()
            boolean r8 = com.alibaba.fastjson.p082a.TypeUtils.m29592a(r2, r3, r8)
            if (r8 == 0) goto L_0x0064
            com.alibaba.fastjson.a.c r0 = new com.alibaba.fastjson.a.c
            java.lang.reflect.Type r8 = r1.getOwnerType()
            java.lang.reflect.Type r1 = r1.getRawType()
            r0.<init>(r2, r8, r1)
        L_0x0064:
            com.alibaba.fastjson.a.a r8 = r5.f9157b
            java.lang.String r8 = r8.f9111k
            if (r8 == 0) goto L_0x007b
            com.alibaba.fastjson.parser.a.f r1 = r5.f9156a
            boolean r2 = r1 instanceof com.alibaba.fastjson.serializer.DateCodec
            if (r2 == 0) goto L_0x007b
            com.alibaba.fastjson.serializer.h r1 = (com.alibaba.fastjson.serializer.DateCodec) r1
            com.alibaba.fastjson.a.a r2 = r5.f9157b
            java.lang.String r2 = r2.f9101a
            java.lang.Object r8 = r1.m29383a(r6, r0, r2, r8)
            goto L_0x0085
        L_0x007b:
            com.alibaba.fastjson.parser.a.f r8 = r5.f9156a
            com.alibaba.fastjson.a.a r1 = r5.f9157b
            java.lang.String r1 = r1.f9101a
            java.lang.Object r8 = r8.mo29342a(r6, r0, r1)
        L_0x0085:
            int r0 = r6.f9168h
            r1 = 1
            if (r0 != r1) goto L_0x0098
            com.alibaba.fastjson.parser.b$a r7 = r6.m29496d()
            r7.f9177a = r5
            com.alibaba.fastjson.parser.k r8 = r6.f9167d
            r7.f9178b = r8
            r7 = 0
            r6.f9168h = r7
            goto L_0x00bc
        L_0x0098:
            if (r7 != 0) goto L_0x00a2
            com.alibaba.fastjson.a.a r6 = r5.f9157b
            java.lang.String r6 = r6.f9101a
            r9.put(r6, r8)
            goto L_0x00bc
        L_0x00a2:
            if (r8 != 0) goto L_0x00b9
            com.alibaba.fastjson.a.a r6 = r5.f9157b
            java.lang.Class<?> r6 = r6.f9106f
            java.lang.Class r9 = java.lang.Byte.TYPE
            if (r6 == r9) goto L_0x00b8
            java.lang.Class r9 = java.lang.Short.TYPE
            if (r6 == r9) goto L_0x00b8
            java.lang.Class r9 = java.lang.Float.TYPE
            if (r6 == r9) goto L_0x00b8
            java.lang.Class r9 = java.lang.Double.TYPE
            if (r6 != r9) goto L_0x00b9
        L_0x00b8:
            return
        L_0x00b9:
            r5.mo29402a(r7, r8)
        L_0x00bc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.DefaultFieldDeserializer.mo29403a(com.alibaba.fastjson.parser.b, java.lang.Object, java.lang.reflect.Type, java.util.Map):void");
    }
}
