package com.p168a.p169a.p174d;

import com.p168a.p169a.p172c.p173a.ObjectDeserializer;
import java.io.IOException;
import java.lang.reflect.Type;

/* renamed from: com.a.a.d.ap */
/* loaded from: classes.dex */
public class ObjectArrayCodec implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: a */
    public static final ObjectArrayCodec f7651a = new ObjectArrayCodec();

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: b_ */
    public int mo16970b_() {
        return 14;
    }

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public final void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        SerializeWriter baVar = agVar.f7633b;
        Object[] objArr = (Object[]) obj;
        if (obj == null) {
            baVar.m17004b(SerializerFeature.WriteNullListAsEmpty);
            return;
        }
        int length = objArr.length;
        int i2 = length - 1;
        if (i2 == -1) {
            baVar.append((CharSequence) "[]");
            return;
        }
        SerialContext avVar = agVar.f7635d;
        agVar.m17088a(avVar, obj, obj2, 0);
        try {
            baVar.append('[');
            if (baVar.m17017a(SerializerFeature.PrettyFormat)) {
                agVar.m17074c();
                agVar.m17071e();
                for (int i3 = 0; i3 < length; i3++) {
                    if (i3 != 0) {
                        baVar.write(44);
                        agVar.m17071e();
                    }
                    agVar.m17073c(objArr[i3]);
                }
                agVar.m17072d();
                agVar.m17071e();
                baVar.write(93);
                return;
            }
            Class<?> cls = null;
            ObjectSerializer aqVar = null;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj3 = objArr[i4];
                if (obj3 == null) {
                    baVar.append((CharSequence) "null,");
                } else {
                    if (agVar.m17083a(obj3)) {
                        agVar.m17076b(obj3);
                    } else {
                        Class<?> cls2 = obj3.getClass();
                        if (cls2 == cls) {
                            aqVar.mo16958a(agVar, obj3, null, null, 0);
                        } else {
                            ObjectSerializer a = agVar.m17084a(cls2);
                            a.mo16958a(agVar, obj3, null, null, 0);
                            aqVar = a;
                            cls = cls2;
                        }
                    }
                    baVar.append(',');
                }
            }
            Object obj4 = objArr[i2];
            if (obj4 == null) {
                baVar.append((CharSequence) "null]");
            } else {
                if (agVar.m17083a(obj4)) {
                    agVar.m17076b(obj4);
                } else {
                    agVar.m17082a(obj4, Integer.valueOf(i2));
                }
                baVar.append(']');
            }
        } finally {
            agVar.f7635d = avVar;
        }
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [T, byte[]] */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> T mo16974a(com.p168a.p169a.p172c.DefaultJSONParser r8, java.lang.reflect.Type r9, java.lang.Object r10) {
        /*
            r7 = this;
            com.a.a.c.c r0 = r8.f7456d
            int r1 = r0.mo17222a()
            r2 = 16
            r3 = 0
            r4 = 8
            if (r1 != r4) goto L_0x0011
            r0.mo17221a(r2)
            return r3
        L_0x0011:
            r4 = 4
            if (r1 == r4) goto L_0x0090
            r4 = 26
            if (r1 != r4) goto L_0x001a
            goto L_0x0090
        L_0x001a:
            boolean r0 = r9 instanceof java.lang.reflect.GenericArrayType
            if (r0 == 0) goto L_0x007c
            java.lang.reflect.GenericArrayType r9 = (java.lang.reflect.GenericArrayType) r9
            java.lang.reflect.Type r9 = r9.getGenericComponentType()
            boolean r0 = r9 instanceof java.lang.reflect.TypeVariable
            if (r0 == 0) goto L_0x0077
            r0 = r9
            java.lang.reflect.TypeVariable r0 = (java.lang.reflect.TypeVariable) r0
            com.a.a.c.h r1 = r8.m17316g()
            java.lang.reflect.Type r1 = r1.f7583d
            boolean r2 = r1 instanceof java.lang.reflect.ParameterizedType
            r4 = 0
            if (r2 == 0) goto L_0x006c
            java.lang.reflect.ParameterizedType r1 = (java.lang.reflect.ParameterizedType) r1
            java.lang.reflect.Type r2 = r1.getRawType()
            boolean r5 = r2 instanceof java.lang.Class
            if (r5 == 0) goto L_0x0062
            java.lang.Class r2 = (java.lang.Class) r2
            java.lang.reflect.TypeVariable[] r2 = r2.getTypeParameters()
        L_0x0046:
            int r5 = r2.length
            if (r4 >= r5) goto L_0x0062
            r5 = r2[r4]
            java.lang.String r5 = r5.getName()
            java.lang.String r6 = r0.getName()
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x005f
            java.lang.reflect.Type[] r3 = r1.getActualTypeArguments()
            r3 = r3[r4]
        L_0x005f:
            int r4 = r4 + 1
            goto L_0x0046
        L_0x0062:
            boolean r0 = r3 instanceof java.lang.Class
            if (r0 == 0) goto L_0x0069
            java.lang.Class r3 = (java.lang.Class) r3
            goto L_0x0083
        L_0x0069:
            java.lang.Class<java.lang.Object> r3 = java.lang.Object.class
            goto L_0x0083
        L_0x006c:
            java.lang.reflect.Type[] r0 = r0.getBounds()
            r0 = r0[r4]
            java.lang.Class r3 = com.p168a.p169a.p177f.TypeUtils.m16873d(r0)
            goto L_0x0083
        L_0x0077:
            java.lang.Class r3 = com.p168a.p169a.p177f.TypeUtils.m16873d(r9)
            goto L_0x0083
        L_0x007c:
            java.lang.Class r9 = (java.lang.Class) r9
            java.lang.Class r9 = r9.getComponentType()
            r3 = r9
        L_0x0083:
            com.a.a.b r0 = new com.a.a.b
            r0.<init>()
            r8.m17333a(r9, r0, r10)
            java.lang.Object r8 = r7.m17052a(r8, r3, r0)
            return r8
        L_0x0090:
            byte[] r8 = r0.mo17149t()
            r0.mo17221a(r2)
            int r10 = r8.length
            if (r10 != 0) goto L_0x009f
            java.lang.Class<byte[]> r10 = byte[].class
            if (r9 == r10) goto L_0x009f
            return r3
        L_0x009f:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p168a.p169a.p174d.ObjectArrayCodec.mo16974a(com.a.a.c.a, java.lang.reflect.Type, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private <T> T m17052a(com.p168a.p169a.p172c.DefaultJSONParser r12, java.lang.Class<?> r13, com.p168a.p169a.JSONArray r14) {
        /*
            r11 = this;
            r0 = 0
            if (r14 != 0) goto L_0x0004
            return r0
        L_0x0004:
            int r1 = r14.size()
            java.lang.Object r2 = java.lang.reflect.Array.newInstance(r13, r1)
            r3 = 0
            r4 = 0
        L_0x000e:
            if (r4 >= r1) goto L_0x0065
            java.lang.Object r5 = r14.get(r4)
            if (r5 != r14) goto L_0x001a
            java.lang.reflect.Array.set(r2, r4, r2)
            goto L_0x0062
        L_0x001a:
            boolean r6 = r13.isArray()
            if (r6 == 0) goto L_0x0031
            boolean r6 = r13.isInstance(r5)
            if (r6 == 0) goto L_0x0027
            goto L_0x002d
        L_0x0027:
            com.a.a.b r5 = (com.p168a.p169a.JSONArray) r5
            java.lang.Object r5 = r11.m17052a(r12, r13, r5)
        L_0x002d:
            java.lang.reflect.Array.set(r2, r4, r5)
            goto L_0x0062
        L_0x0031:
            boolean r6 = r5 instanceof com.p168a.p169a.JSONArray
            if (r6 == 0) goto L_0x0054
            r6 = r5
            com.a.a.b r6 = (com.p168a.p169a.JSONArray) r6
            int r7 = r6.size()
            r8 = 0
            r9 = 0
        L_0x003e:
            if (r8 >= r7) goto L_0x004d
            java.lang.Object r10 = r6.get(r8)
            if (r10 != r14) goto L_0x004a
            r6.set(r4, r2)
            r9 = 1
        L_0x004a:
            int r8 = r8 + 1
            goto L_0x003e
        L_0x004d:
            if (r9 == 0) goto L_0x0054
            java.lang.Object[] r6 = r6.toArray()
            goto L_0x0055
        L_0x0054:
            r6 = r0
        L_0x0055:
            if (r6 != 0) goto L_0x005f
            com.a.a.c.i r6 = r12.m17319d()
            java.lang.Object r6 = com.p168a.p169a.p177f.TypeUtils.m16895a(r5, r13, r6)
        L_0x005f:
            java.lang.reflect.Array.set(r2, r4, r6)
        L_0x0062:
            int r4 = r4 + 1
            goto L_0x000e
        L_0x0065:
            r14.m17396c(r2)
            r14.m17401a(r13)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p168a.p169a.p174d.ObjectArrayCodec.m17052a(com.a.a.c.a, java.lang.Class, com.a.a.b):java.lang.Object");
    }
}
