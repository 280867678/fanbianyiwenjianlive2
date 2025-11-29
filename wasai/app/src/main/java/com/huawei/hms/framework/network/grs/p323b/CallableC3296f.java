package com.huawei.hms.framework.network.grs.p323b;

import android.content.Context;
import java.util.concurrent.Callable;

/* renamed from: com.huawei.hms.framework.network.grs.b.f */
/* loaded from: classes.dex */
public class CallableC3296f extends C3286b implements Callable<C3293d> {

    /* renamed from: b */
    private static final String f15724b = "f";

    public CallableC3296f(String str, int i, AbstractC3284a aVar, Context context, String str2) {
        super(str, i, aVar, context, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a6  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.huawei.hms.framework.network.grs.p323b.C3293d call() {
        /*
            r15 = this;
            java.lang.String r0 = com.huawei.hms.framework.network.grs.p323b.CallableC3296f.f15724b
            java.lang.String r1 = "Get call execute"
            com.huawei.hms.framework.common.Logger.m8956i(r0, r1)
            r0 = 0
            long r2 = android.os.SystemClock.elapsedRealtime()     // Catch: IOException -> 0x006b
            long r0 = java.lang.System.currentTimeMillis()     // Catch: IOException -> 0x0069
            java.lang.String r4 = r15.m8917a()     // Catch: IOException -> 0x0069
            android.content.Context r5 = r15.m8913d()     // Catch: IOException -> 0x0069
            java.lang.String r6 = r15.m8912e()     // Catch: IOException -> 0x0069
            javax.net.ssl.HttpsURLConnection r4 = com.huawei.hms.framework.network.grs.p326c.p327a.C3304a.m8823a(r4, r5, r6)     // Catch: IOException -> 0x0069
            r5 = 0
            if (r4 != 0) goto L_0x002c
            java.lang.String r4 = com.huawei.hms.framework.network.grs.p323b.CallableC3296f.f15724b     // Catch: IOException -> 0x0069
            java.lang.String r6 = "create HttpsURLConnection instance by url return null."
            com.huawei.hms.framework.common.Logger.m8952w(r4, r6)     // Catch: IOException -> 0x0069
            return r5
        L_0x002c:
            java.lang.String r6 = "GET"
            r4.setRequestMethod(r6)     // Catch: IOException -> 0x0069
            r4.connect()     // Catch: IOException -> 0x0069
            int r8 = r4.getResponseCode()     // Catch: IOException -> 0x0069
            r6 = 200(0xc8, float:2.8E-43)
            if (r8 != r6) goto L_0x004e
            java.io.InputStream r5 = r4.getInputStream()     // Catch: all -> 0x0049
            byte[] r6 = com.huawei.hms.framework.common.IoUtils.toByteArray(r5)     // Catch: all -> 0x0049
            com.huawei.hms.framework.common.IoUtils.closeSecure(r5)     // Catch: IOException -> 0x0069
            r10 = r6
            goto L_0x004f
        L_0x0049:
            r4 = move-exception
            com.huawei.hms.framework.common.IoUtils.closeSecure(r5)     // Catch: IOException -> 0x0069
            throw r4     // Catch: IOException -> 0x0069
        L_0x004e:
            r10 = r5
        L_0x004f:
            java.util.Map r9 = r4.getHeaderFields()     // Catch: IOException -> 0x0069
            r4.disconnect()     // Catch: IOException -> 0x0069
            long r4 = android.os.SystemClock.elapsedRealtime()     // Catch: IOException -> 0x0069
            long r13 = java.lang.System.currentTimeMillis()     // Catch: IOException -> 0x0069
            com.huawei.hms.framework.network.grs.b.d r6 = new com.huawei.hms.framework.network.grs.b.d     // Catch: IOException -> 0x0069
            long r11 = r4 - r2
            r7 = r6
            r7.<init>(r8, r9, r10, r11)     // Catch: IOException -> 0x0069
            r15.f15671a = r6     // Catch: IOException -> 0x0069
            goto L_0x0084
        L_0x0069:
            r4 = move-exception
            goto L_0x006d
        L_0x006b:
            r4 = move-exception
            r2 = r0
        L_0x006d:
            long r5 = android.os.SystemClock.elapsedRealtime()
            long r13 = java.lang.System.currentTimeMillis()
            java.lang.String r7 = com.huawei.hms.framework.network.grs.p323b.CallableC3296f.f15724b
            java.lang.String r8 = "RequestCallable run task catch IOException"
            com.huawei.hms.framework.common.Logger.m8951w(r7, r8, r4)
            com.huawei.hms.framework.network.grs.b.d r7 = new com.huawei.hms.framework.network.grs.b.d
            long r5 = r5 - r2
            r7.<init>(r4, r5)
            r15.f15671a = r7
        L_0x0084:
            com.huawei.hms.framework.network.grs.b.d r2 = r15.f15671a
            java.lang.String r3 = r15.m8917a()
            r2.m8885a(r3)
            com.huawei.hms.framework.network.grs.b.d r2 = r15.f15671a
            int r3 = r15.m8914c()
            r2.m8887a(r3)
            com.huawei.hms.framework.network.grs.b.d r2 = r15.f15671a
            r2.m8886a(r0)
            com.huawei.hms.framework.network.grs.b.d r0 = r15.f15671a
            r0.m8881b(r13)
            com.huawei.hms.framework.network.grs.b.a r0 = r15.m8915b()
            if (r0 == 0) goto L_0x00af
            com.huawei.hms.framework.network.grs.b.a r0 = r15.m8915b()
            com.huawei.hms.framework.network.grs.b.d r1 = r15.f15671a
            r0.mo8896a(r1)
        L_0x00af:
            com.huawei.hms.framework.network.grs.b.d r0 = r15.f15671a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.framework.network.grs.p323b.CallableC3296f.call():com.huawei.hms.framework.network.grs.b.d");
    }
}
