package com.huawei.hms.framework.network.grs.p323b;

import android.content.Context;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.local.C3317b;
import com.huawei.hms.framework.network.grs.local.model.C3322a;
import com.huawei.hms.framework.network.grs.local.model.C3324c;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.huawei.hms.framework.network.grs.b.g */
/* loaded from: classes.dex */
public class CallableC3297g extends C3286b implements Callable<C3293d> {

    /* renamed from: b */
    private static final String f15725b = "g";

    public CallableC3297g(String str, int i, AbstractC3284a aVar, Context context, String str2) {
        super(str, i, aVar, context, str2);
    }

    /* renamed from: h */
    private String m8853h() {
        HashSet<String> hashSet = new HashSet();
        C3322a a = C3317b.m8785a(m8913d().getPackageName()).m8790a();
        if (a == null) {
            Logger.m8952w(f15725b, "get local assets appGrs is null.");
            return "";
        }
        Map<String, C3324c> b = a.m8772b();
        if (b == null || b.isEmpty()) {
            return "";
        }
        for (Map.Entry<String, C3324c> entry : b.entrySet()) {
            hashSet.add(entry.getValue().m8764a());
        }
        if (hashSet.isEmpty()) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        for (String str : hashSet) {
            jSONArray.put(str);
        }
        try {
            jSONObject.put("services", jSONArray);
            Logger.m8953v(f15725b, "post service list is:%s,and appName is:%s", jSONObject.toString(), a.m8776a());
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00c7  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.huawei.hms.framework.network.grs.p323b.C3293d call() {
        /*
            r15 = this;
            java.lang.String r0 = com.huawei.hms.framework.network.grs.p323b.CallableC3297g.f15725b
            java.lang.String r1 = "Post call execute"
            com.huawei.hms.framework.common.Logger.m8956i(r0, r1)
            r0 = 0
            long r2 = android.os.SystemClock.elapsedRealtime()     // Catch: IOException -> 0x008b
            long r0 = java.lang.System.currentTimeMillis()     // Catch: IOException -> 0x0089
            java.lang.String r4 = r15.m8917a()     // Catch: IOException -> 0x0089
            android.content.Context r5 = r15.m8913d()     // Catch: IOException -> 0x0089
            java.lang.String r6 = r15.m8912e()     // Catch: IOException -> 0x0089
            javax.net.ssl.HttpsURLConnection r4 = com.huawei.hms.framework.network.grs.p326c.p327a.C3304a.m8823a(r4, r5, r6)     // Catch: IOException -> 0x0089
            r5 = 0
            if (r4 != 0) goto L_0x002c
            java.lang.String r4 = com.huawei.hms.framework.network.grs.p323b.CallableC3297g.f15725b     // Catch: IOException -> 0x0089
            java.lang.String r6 = "create HttpsURLConnection instance by url return null."
            com.huawei.hms.framework.common.Logger.m8952w(r4, r6)     // Catch: IOException -> 0x0089
            return r5
        L_0x002c:
            java.lang.String r6 = "Content-Type"
            java.lang.String r7 = "application/json; charset=UTF-8"
            r4.setRequestProperty(r6, r7)     // Catch: IOException -> 0x0089
            java.lang.String r6 = "POST"
            r4.setRequestMethod(r6)     // Catch: IOException -> 0x0089
            r6 = 1
            r4.setDoOutput(r6)     // Catch: IOException -> 0x0089
            r4.setDoInput(r6)     // Catch: IOException -> 0x0089
            r4.connect()     // Catch: IOException -> 0x0089
            java.io.OutputStream r6 = r4.getOutputStream()     // Catch: IOException -> 0x0089
            java.lang.String r7 = r15.m8853h()     // Catch: IOException -> 0x0089
            byte[] r7 = r7.getBytes()     // Catch: IOException -> 0x0089
            r6.write(r7)     // Catch: IOException -> 0x0089
            r6.close()     // Catch: IOException -> 0x0089
            int r9 = r4.getResponseCode()     // Catch: IOException -> 0x0089
            r6 = 200(0xc8, float:2.8E-43)
            if (r9 != r6) goto L_0x006e
            java.io.InputStream r5 = r4.getInputStream()     // Catch: all -> 0x0069
            byte[] r6 = com.huawei.hms.framework.common.IoUtils.toByteArray(r5)     // Catch: all -> 0x0069
            com.huawei.hms.framework.common.IoUtils.closeSecure(r5)     // Catch: IOException -> 0x0089
            r11 = r6
            goto L_0x006f
        L_0x0069:
            r4 = move-exception
            com.huawei.hms.framework.common.IoUtils.closeSecure(r5)     // Catch: IOException -> 0x0089
            throw r4     // Catch: IOException -> 0x0089
        L_0x006e:
            r11 = r5
        L_0x006f:
            java.util.Map r10 = r4.getHeaderFields()     // Catch: IOException -> 0x0089
            r4.disconnect()     // Catch: IOException -> 0x0089
            long r4 = android.os.SystemClock.elapsedRealtime()     // Catch: IOException -> 0x0089
            long r6 = java.lang.System.currentTimeMillis()     // Catch: IOException -> 0x0089
            com.huawei.hms.framework.network.grs.b.d r14 = new com.huawei.hms.framework.network.grs.b.d     // Catch: IOException -> 0x0089
            long r12 = r4 - r2
            r8 = r14
            r8.<init>(r9, r10, r11, r12)     // Catch: IOException -> 0x0089
            r15.f15671a = r14     // Catch: IOException -> 0x0089
            goto L_0x00a5
        L_0x0089:
            r4 = move-exception
            goto L_0x008d
        L_0x008b:
            r4 = move-exception
            r2 = r0
        L_0x008d:
            long r5 = android.os.SystemClock.elapsedRealtime()
            long r7 = java.lang.System.currentTimeMillis()
            java.lang.String r9 = com.huawei.hms.framework.network.grs.p323b.CallableC3297g.f15725b
            java.lang.String r10 = "RequestCallableV2 run task catch IOException"
            com.huawei.hms.framework.common.Logger.m8951w(r9, r10, r4)
            com.huawei.hms.framework.network.grs.b.d r9 = new com.huawei.hms.framework.network.grs.b.d
            long r5 = r5 - r2
            r9.<init>(r4, r5)
            r15.f15671a = r9
            r6 = r7
        L_0x00a5:
            com.huawei.hms.framework.network.grs.b.d r2 = r15.f15671a
            java.lang.String r3 = r15.m8917a()
            r2.m8885a(r3)
            com.huawei.hms.framework.network.grs.b.d r2 = r15.f15671a
            int r3 = r15.m8914c()
            r2.m8887a(r3)
            com.huawei.hms.framework.network.grs.b.d r2 = r15.f15671a
            r2.m8886a(r0)
            com.huawei.hms.framework.network.grs.b.d r0 = r15.f15671a
            r0.m8881b(r6)
            com.huawei.hms.framework.network.grs.b.a r0 = r15.m8915b()
            if (r0 == 0) goto L_0x00d0
            com.huawei.hms.framework.network.grs.b.a r0 = r15.m8915b()
            com.huawei.hms.framework.network.grs.b.d r1 = r15.f15671a
            r0.mo8896a(r1)
        L_0x00d0:
            com.huawei.hms.framework.network.grs.b.d r0 = r15.f15671a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.framework.network.grs.p323b.CallableC3297g.call():com.huawei.hms.framework.network.grs.b.d");
    }
}
