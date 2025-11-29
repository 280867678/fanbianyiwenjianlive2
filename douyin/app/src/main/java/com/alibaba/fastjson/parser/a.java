package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.parser.p.d;
import com.alibaba.fastjson.parser.p.f;

/* compiled from: DefaultFieldDeserializer.java */
/* loaded from: classes.dex */
public class a extends d {
    protected f e;

    public a(l lVar, Class<?> cls, com.alibaba.fastjson.h.a aVar) {
        super(cls, aVar, 2);
    }

    public f a(l lVar) {
        if (this.e == null) {
            com.alibaba.fastjson.h.a aVar = this.f2979a;
            this.e = lVar.a(aVar.u0, aVar.v0);
        }
        return this.e;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0094  */
    @Override // com.alibaba.fastjson.parser.p.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(com.alibaba.fastjson.parser.b r6, java.lang.Object r7, java.lang.reflect.Type r8, java.util.Map<java.lang.String, java.lang.Object> r9) {
        /*
            r5 = this;
            com.alibaba.fastjson.parser.p.f r0 = r5.e
            if (r0 != 0) goto L_0x0012
            com.alibaba.fastjson.parser.l r0 = r6.p0
            com.alibaba.fastjson.h.a r1 = r5.f2979a
            java.lang.Class<?> r2 = r1.u0
            java.lang.reflect.Type r1 = r1.v0
            com.alibaba.fastjson.parser.p.f r0 = r0.a(r2, r1)
            r5.e = r0
        L_0x0012:
            com.alibaba.fastjson.h.a r0 = r5.f2979a
            java.lang.reflect.Type r0 = r0.v0
            boolean r1 = r8 instanceof java.lang.reflect.ParameterizedType
            if (r1 == 0) goto L_0x002e
            com.alibaba.fastjson.parser.k r2 = r6.t0
            if (r2 == 0) goto L_0x0020
            r2.f2969d = r8
        L_0x0020:
            java.lang.Class<?> r2 = r5.f2980b
            java.lang.reflect.Type r0 = com.alibaba.fastjson.h.a.a(r2, r8, r0)
            com.alibaba.fastjson.parser.l r2 = r6.p0
            com.alibaba.fastjson.parser.p.f r2 = r2.a(r0)
            r5.e = r2
        L_0x002e:
            boolean r2 = r0 instanceof java.lang.reflect.ParameterizedType
            if (r2 == 0) goto L_0x0062
            if (r1 == 0) goto L_0x0062
            r1 = r0
            java.lang.reflect.ParameterizedType r1 = (java.lang.reflect.ParameterizedType) r1
            java.lang.reflect.ParameterizedType r8 = (java.lang.reflect.ParameterizedType) r8
            java.lang.reflect.Type[] r2 = r1.getActualTypeArguments()
            java.lang.reflect.Type r3 = r8.getRawType()
            boolean r4 = r3 instanceof java.lang.Class
            if (r4 == 0) goto L_0x0062
            java.lang.Class r3 = (java.lang.Class) r3
            java.lang.reflect.TypeVariable[] r3 = r3.getTypeParameters()
            java.lang.reflect.Type[] r8 = r8.getActualTypeArguments()
            boolean r8 = com.alibaba.fastjson.h.d.a(r2, r3, r8)
            if (r8 == 0) goto L_0x0062
            com.alibaba.fastjson.h.c r0 = new com.alibaba.fastjson.h.c
            java.lang.reflect.Type r8 = r1.getOwnerType()
            java.lang.reflect.Type r1 = r1.getRawType()
            r0.<init>(r2, r8, r1)
        L_0x0062:
            com.alibaba.fastjson.h.a r8 = r5.f2979a
            java.lang.String r1 = r8.B0
            if (r1 == 0) goto L_0x0077
            com.alibaba.fastjson.parser.p.f r2 = r5.e
            boolean r3 = r2 instanceof com.alibaba.fastjson.serializer.h
            if (r3 == 0) goto L_0x0077
            com.alibaba.fastjson.serializer.h r2 = (com.alibaba.fastjson.serializer.h) r2
            java.lang.String r8 = r8.o0
            java.lang.Object r8 = r2.a(r6, r0, r8, r1)
            goto L_0x0081
        L_0x0077:
            com.alibaba.fastjson.parser.p.f r8 = r5.e
            com.alibaba.fastjson.h.a r1 = r5.f2979a
            java.lang.String r1 = r1.o0
            java.lang.Object r8 = r8.a(r6, r0, r1)
        L_0x0081:
            int r0 = r6.x0
            r1 = 1
            if (r0 != r1) goto L_0x0094
            com.alibaba.fastjson.parser.b$a r7 = r6.U()
            r7.f2942c = r5
            com.alibaba.fastjson.parser.k r8 = r6.t0
            r7.f2943d = r8
            r7 = 0
            r6.x0 = r7
            goto L_0x00b8
        L_0x0094:
            if (r7 != 0) goto L_0x009e
            com.alibaba.fastjson.h.a r6 = r5.f2979a
            java.lang.String r6 = r6.o0
            r9.put(r6, r8)
            goto L_0x00b8
        L_0x009e:
            if (r8 != 0) goto L_0x00b5
            com.alibaba.fastjson.h.a r6 = r5.f2979a
            java.lang.Class<?> r6 = r6.u0
            java.lang.Class r9 = java.lang.Byte.TYPE
            if (r6 == r9) goto L_0x00b4
            java.lang.Class r9 = java.lang.Short.TYPE
            if (r6 == r9) goto L_0x00b4
            java.lang.Class r9 = java.lang.Float.TYPE
            if (r6 == r9) goto L_0x00b4
            java.lang.Class r9 = java.lang.Double.TYPE
            if (r6 != r9) goto L_0x00b5
        L_0x00b4:
            return
        L_0x00b5:
            r5.a(r7, r8)
        L_0x00b8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.a.a(com.alibaba.fastjson.parser.b, java.lang.Object, java.lang.reflect.Type, java.util.Map):void");
    }
}
