package com.alibaba.fastjson.parser;

/* compiled from: ThrowableDeserializer.java */
/* loaded from: classes.dex */
public class o extends f {
    public o(l lVar, Class<?> cls) {
        super(lVar, cls, cls);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x018d, code lost:
        r4 = (java.util.Map.Entry) r2.next();
        r4 = r4.getValue();
        r5 = r0.a((java.lang.String) r4.getKey());
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01a1, code lost:
        if (r5 == null) goto L_0x0187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01a3, code lost:
        r5.a(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01a7, code lost:
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01a8, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01b0, code lost:
        throw new com.alibaba.fastjson.JSONException("create instance error", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
        if (java.lang.Throwable.class.isAssignableFrom(r2) != false) goto L_0x0034;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d1, code lost:
        if (r7 != null) goto L_0x00da;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00d3, code lost:
        r3 = (T) new java.lang.Exception(r11, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00da, code lost:
        r3 = r7.getConstructors();
        r5 = r3.length;
        r9 = null;
        r13 = null;
        r14 = null;
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e4, code lost:
        if (r8 >= r5) goto L_0x0129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e6, code lost:
        r16 = r3[r8];
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00ed, code lost:
        if (r16.getParameterTypes().length != 0) goto L_0x00f2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ef, code lost:
        r14 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f7, code lost:
        if (r16.getParameterTypes().length != 1) goto L_0x0106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0101, code lost:
        if (r16.getParameterTypes()[0] != java.lang.String.class) goto L_0x0106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0103, code lost:
        r13 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x010c, code lost:
        if (r16.getParameterTypes().length != 2) goto L_0x0125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0116, code lost:
        if (r16.getParameterTypes()[0] != java.lang.String.class) goto L_0x0125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0121, code lost:
        if (r16.getParameterTypes()[1] != java.lang.Throwable.class) goto L_0x0125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0123, code lost:
        r9 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0125, code lost:
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0129, code lost:
        if (r9 == null) goto L_0x013b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x012b, code lost:
        r6 = (java.lang.Throwable) r9.newInstance(r11, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x013b, code lost:
        if (r13 == null) goto L_0x014a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x013d, code lost:
        r6 = (java.lang.Throwable) r13.newInstance(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x014a, code lost:
        if (r14 == null) goto L_0x0156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x014c, code lost:
        r6 = (java.lang.Throwable) r14.newInstance(new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0156, code lost:
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0157, code lost:
        if (r6 != null) goto L_0x015f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0159, code lost:
        r3 = (T) new java.lang.Exception(r11, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x015f, code lost:
        r3 = (T) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0160, code lost:
        if (r12 == null) goto L_0x0165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0162, code lost:
        ((java.lang.Throwable) r3).setStackTrace(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0165, code lost:
        if (r2 == null) goto L_0x01a7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0167, code lost:
        if (r7 == null) goto L_0x017c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x016b, code lost:
        if (r7 != r17.f2959d) goto L_0x016f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x016d, code lost:
        r0 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x016f, code lost:
        r0 = r18.p0.a((java.lang.reflect.Type) r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0177, code lost:
        if ((r0 instanceof com.alibaba.fastjson.parser.f) == false) goto L_0x017c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0179, code lost:
        r0 = (com.alibaba.fastjson.parser.f) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x017c, code lost:
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x017d, code lost:
        if (r0 == null) goto L_0x01a7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x017f, code lost:
        r2 = r2.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x018b, code lost:
        if (r2.hasNext() == false) goto L_0x01a7;
     */
    @Override // com.alibaba.fastjson.parser.f, com.alibaba.fastjson.parser.p.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> T a(com.alibaba.fastjson.parser.b r18, java.lang.reflect.Type r19, java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 439
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.o.a(com.alibaba.fastjson.parser.b, java.lang.reflect.Type, java.lang.Object):java.lang.Object");
    }
}
