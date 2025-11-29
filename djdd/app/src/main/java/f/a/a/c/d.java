package f.a.a.c;

import f.c.a.a.a;

/* compiled from: ProtocolParamBuilderBeforeFilter.java */
/* loaded from: classes.dex */
public final class d implements f.a.a.d {

    /* renamed from: a  reason: collision with root package name */
    private a f11416a;

    public d(a aVar) {
        this.f11416a = aVar;
    }

    @Override // f.a.a.f
    public final String a() {
        return "mtopsdk.ProtocolParamBuilderBeforeFilter";
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0086  */
    @Override // f.a.a.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String b(com.taobao.tao.remotebusiness.b.e r9) {
        /*
            r8 = this;
            f.c.d.h r0 = r9.b
            r1 = 0
            f.c.a.a.a r2 = r8.f11416a     // Catch: all -> 0x005e
            java.util.Map r2 = r2.a(r9)     // Catch: all -> 0x005e
            if (r2 != 0) goto L_0x001d
            f.c.d.i r1 = new f.c.d.i     // Catch: all -> 0x005c
            java.lang.String r3 = r0.a()     // Catch: all -> 0x005c
            java.lang.String r4 = r0.e()     // Catch: all -> 0x005c
            java.lang.String r5 = "ANDROID_SYS_INIT_MTOP_ISIGN_ERROR"
            java.lang.String r6 = "初始化Mtop签名类ISign失败"
            r1.<init>(r3, r4, r5, r6)     // Catch: all -> 0x005c
            goto L_0x007c
        L_0x001d:
            java.lang.String r3 = "sign"
            java.lang.Object r3 = r2.get(r3)     // Catch: all -> 0x005c
            if (r3 != 0) goto L_0x007c
            java.lang.String r1 = "SG_ERROR_CODE"
            java.lang.Object r1 = r2.get(r1)     // Catch: all -> 0x005c
            java.lang.String r1 = (java.lang.String) r1     // Catch: all -> 0x005c
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: all -> 0x005c
            r4 = 48
            r3.<init>(r4)     // Catch: all -> 0x005c
            java.lang.String r4 = "ANDROID_SYS_GENERATE_MTOP_SIGN_ERROR"
            r3.append(r4)     // Catch: all -> 0x005c
            if (r1 == 0) goto L_0x0048
            java.lang.String r4 = "("
            r3.append(r4)     // Catch: all -> 0x005c
            r3.append(r1)     // Catch: all -> 0x005c
            java.lang.String r1 = ")"
            r3.append(r1)     // Catch: all -> 0x005c
        L_0x0048:
            f.c.d.i r1 = new f.c.d.i     // Catch: all -> 0x005c
            java.lang.String r4 = r0.a()     // Catch: all -> 0x005c
            java.lang.String r5 = r0.e()     // Catch: all -> 0x005c
            java.lang.String r3 = r3.toString()     // Catch: all -> 0x005c
            java.lang.String r6 = "生成Mtop签名sign失败"
            r1.<init>(r4, r5, r3, r6)     // Catch: all -> 0x005c
            goto L_0x007c
        L_0x005c:
            r1 = move-exception
            goto L_0x0062
        L_0x005e:
            r2 = move-exception
            r7 = r2
            r2 = r1
            r1 = r7
        L_0x0062:
            java.lang.String r3 = r9.h
            java.lang.String r4 = "mtopsdk.ProtocolParamBuilderBeforeFilter"
            java.lang.String r5 = "[deBefore]execute ProtocolParamBuilder buildParams error."
            f.b.c.e.a(r4, r3, r5, r1)
            f.c.d.i r1 = new f.c.d.i
            java.lang.String r3 = r0.a()
            java.lang.String r0 = r0.e()
            java.lang.String r4 = "ANDROID_SYS_BUILD_PROTOCOL_PARAMS_ERROR"
            java.lang.String r5 = "组装MTOP协议参数错误"
            r1.<init>(r3, r0, r4, r5)
        L_0x007c:
            if (r1 == 0) goto L_0x0086
            r9.c = r1
            f.a.c.a.a(r9)
            java.lang.String r9 = "STOP"
            return r9
        L_0x0086:
            r9.i = r2
            java.lang.String r9 = "CONTINUE"
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: f.a.a.c.d.b(com.taobao.tao.remotebusiness.b.e):java.lang.String");
    }
}
