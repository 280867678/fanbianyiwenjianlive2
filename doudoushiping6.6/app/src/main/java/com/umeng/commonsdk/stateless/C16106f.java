package com.umeng.commonsdk.stateless;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.umeng.commonsdk.proguard.C16030ag;
import com.umeng.commonsdk.statistics.p407a.C16113b;

/* renamed from: com.umeng.commonsdk.stateless.f */
/* loaded from: classes3.dex */
public class C16106f {

    /* renamed from: a */
    private String f50113a = "10.0.0.172";

    /* renamed from: b */
    private int f50114b = 80;

    /* renamed from: c */
    private Context f50115c;

    public C16106f(Context context) {
        this.f50115c = context;
    }

    /* renamed from: a */
    private boolean m24063a() {
        NetworkInfo activeNetworkInfo;
        String extraInfo;
        Context context = this.f50115c;
        if (context == null || context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", this.f50115c.getPackageName()) != 0) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f50115c.getSystemService("connectivity");
            if (!(!C16113b.m24025a(this.f50115c, "android.permission.ACCESS_NETWORK_STATE") || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || activeNetworkInfo.getType() == 1 || (extraInfo = activeNetworkInfo.getExtraInfo()) == null)) {
                if (!extraInfo.equals("cmwap") && !extraInfo.equals("3gwap")) {
                    if (extraInfo.equals("uniwap")) {
                    }
                }
                return true;
            }
        } catch (Throwable th) {
            C16030ag.m24421a(this.f50115c, th);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00ba, code lost:
        if (r11 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00bc, code lost:
        r11.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00da, code lost:
        if (r11 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00eb, code lost:
        if (r11 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ee, code lost:
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v3, types: [javax.net.ssl.HttpsURLConnection] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m24062a(byte[] r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.stateless.C16106f.m24062a(byte[], java.lang.String):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b6, code lost:
        if (r10 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b9, code lost:
        return r0;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m24061b(byte[] r9, java.lang.String r10) {
        /*
            r8 = this;
            r0 = 0
            if (r9 == 0) goto Lc8
            if (r10 != 0) goto L7
            goto Lc8
        L7:
            r1 = 0
            boolean r2 = r8.m24063a()     // Catch: java.lang.Throwable -> La8
            java.lang.String r3 = "https://plbslog.umeng.com/"
            if (r2 == 0) goto L3b
            java.net.Proxy r2 = new java.net.Proxy     // Catch: java.lang.Throwable -> La8
            java.net.Proxy$Type r4 = java.net.Proxy.Type.HTTP     // Catch: java.lang.Throwable -> La8
            java.net.InetSocketAddress r5 = new java.net.InetSocketAddress     // Catch: java.lang.Throwable -> La8
            java.lang.String r6 = r8.f50113a     // Catch: java.lang.Throwable -> La8
            int r7 = r8.f50114b     // Catch: java.lang.Throwable -> La8
            r5.<init>(r6, r7)     // Catch: java.lang.Throwable -> La8
            r2.<init>(r4, r5)     // Catch: java.lang.Throwable -> La8
            java.net.URL r4 = new java.net.URL     // Catch: java.lang.Throwable -> La8
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La8
            r5.<init>()     // Catch: java.lang.Throwable -> La8
            r5.append(r3)     // Catch: java.lang.Throwable -> La8
            r5.append(r10)     // Catch: java.lang.Throwable -> La8
            java.lang.String r10 = r5.toString()     // Catch: java.lang.Throwable -> La8
            r4.<init>(r10)     // Catch: java.lang.Throwable -> La8
            java.net.URLConnection r10 = r4.openConnection(r2)     // Catch: java.lang.Throwable -> La8
            java.net.HttpURLConnection r10 = (java.net.HttpURLConnection) r10     // Catch: java.lang.Throwable -> La8
            goto L55
        L3b:
            java.net.URL r2 = new java.net.URL     // Catch: java.lang.Throwable -> La8
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La8
            r4.<init>()     // Catch: java.lang.Throwable -> La8
            r4.append(r3)     // Catch: java.lang.Throwable -> La8
            r4.append(r10)     // Catch: java.lang.Throwable -> La8
            java.lang.String r10 = r4.toString()     // Catch: java.lang.Throwable -> La8
            r2.<init>(r10)     // Catch: java.lang.Throwable -> La8
            java.net.URLConnection r10 = r2.openConnection()     // Catch: java.lang.Throwable -> La8
            java.net.HttpURLConnection r10 = (java.net.HttpURLConnection) r10     // Catch: java.lang.Throwable -> La8
        L55:
            java.lang.String r2 = "X-Umeng-UTC"
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> La3
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch: java.lang.Throwable -> La3
            r10.setRequestProperty(r2, r3)     // Catch: java.lang.Throwable -> La3
            java.lang.String r2 = "Msg-Type"
            java.lang.String r3 = "envelope/json"
            r10.setRequestProperty(r2, r3)     // Catch: java.lang.Throwable -> La3
            r2 = 30000(0x7530, float:4.2039E-41)
            r10.setConnectTimeout(r2)     // Catch: java.lang.Throwable -> La3
            r10.setReadTimeout(r2)     // Catch: java.lang.Throwable -> La3
            java.lang.String r2 = "POST"
            r10.setRequestMethod(r2)     // Catch: java.lang.Throwable -> La3
            r2 = 1
            r10.setDoOutput(r2)     // Catch: java.lang.Throwable -> La3
            r10.setDoInput(r2)     // Catch: java.lang.Throwable -> La3
            r10.setUseCaches(r0)     // Catch: java.lang.Throwable -> La3
            java.io.OutputStream r1 = r10.getOutputStream()     // Catch: java.lang.Throwable -> La3
            r1.write(r9)     // Catch: java.lang.Throwable -> La3
            r1.flush()     // Catch: java.lang.Throwable -> La3
            r10.connect()     // Catch: java.lang.Throwable -> La3
            int r9 = r10.getResponseCode()     // Catch: java.lang.Throwable -> La3
            r3 = 200(0xc8, float:2.8E-43)
            if (r9 != r3) goto L96
            r0 = 1
        L96:
            if (r1 == 0) goto L9d
            r1.close()     // Catch: java.lang.Exception -> L9c
            goto L9d
        L9c:
        L9d:
            if (r10 == 0) goto Lb9
        L9f:
            r10.disconnect()
            goto Lb9
        La3:
            r9 = move-exception
            goto Laa
        La5:
            r9 = move-exception
            r10 = r1
            goto Lbb
        La8:
            r9 = move-exception
            r10 = r1
        Laa:
            android.content.Context r2 = r8.f50115c     // Catch: java.lang.Throwable -> Lba
            com.umeng.commonsdk.proguard.C16030ag.m24421a(r2, r9)     // Catch: java.lang.Throwable -> Lba
            if (r1 == 0) goto Lb6
            r1.close()     // Catch: java.lang.Exception -> Lb5
            goto Lb6
        Lb5:
        Lb6:
            if (r10 == 0) goto Lb9
            goto L9f
        Lb9:
            return r0
        Lba:
            r9 = move-exception
        Lbb:
            if (r1 == 0) goto Lc2
            r1.close()     // Catch: java.lang.Exception -> Lc1
            goto Lc2
        Lc1:
        Lc2:
            if (r10 == 0) goto Lc7
            r10.disconnect()
        Lc7:
            throw r9
        Lc8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.stateless.C16106f.m24061b(byte[], java.lang.String):boolean");
    }
}
