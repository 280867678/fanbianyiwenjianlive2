package com.pm.liquidlink.b;

import com.pm.liquidlink.c.c;
import com.pm.liquidlink.c.d;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import org.eclipse.jetty.http.HttpMethods;

public class a {
    private d a = d.a(a.class);
    private SSLSocketFactory b;
    private boolean c;

    private a(boolean z) {
        this.c = z;
    }

    public static a a(boolean z) {
        return new a(z);
    }

    private void a(HttpURLConnection httpURLConnection) {
        if (httpURLConnection instanceof HttpsURLConnection) {
            a((HttpsURLConnection) httpURLConnection);
        }
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setRequestMethod(HttpMethods.POST);
        httpURLConnection.setConnectTimeout(5000);
    }

    private void a(HttpsURLConnection httpsURLConnection) {
        if (this.b == null) {
            e eVar = new e();
            SSLContext instance = SSLContext.getInstance("TLS");
            instance.init(null, new TrustManager[]{eVar}, null);
            this.b = instance.getSocketFactory();
        }
        httpsURLConnection.setSSLSocketFactory(this.b);
    }

    public b a(String str, Map map, String str2) {
        c.a("LLink", str);
        return a(str, map, str2, true);
    }

    public com.pm.liquidlink.b.b a(java.lang.String r1, java.util.Map r2, java.lang.String r3, boolean r4) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.pm.liquidlink.b.a.a(java.lang.String, java.util.Map, java.lang.String, boolean):com.pm.liquidlink.b.b
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r1 = r16;
        r0 = r19;
        r2 = "UTF-8";
        r3 = new com.pm.liquidlink.b.b;
        r3.<init>();
        r4 = java.lang.System.currentTimeMillis();
        r4 = java.lang.String.valueOf(r4);
        r5 = "timestamp";
        r6 = r18;
        r6.put(r5, r4);
        r4 = 0;
        r5 = r3;
        r7 = 0;
        r8 = 0;
        r3 = r17;
        r9 = -1;
        r10 = 1;
        r11 = 0;
        r12 = new java.lang.StringBuilder;
        r12.<init>();
        r12.append(r3);
        r13 = "?";
        r12.append(r13);
        r13 = com.pm.liquidlink.b.d.a(r18);
        r12.append(r13);
        r3 = r12.toString();
        r12 = "LLink";
        r13 = new java.lang.Object[r10];
        r14 = new java.lang.StringBuilder;
        r14.<init>();
        r15 = "requestUrl and params:";
        r14.append(r15);
        r14.append(r3);
        r14 = r14.toString();
        r13[r4] = r14;
        com.pm.liquidlink.c.c.a(r12, r13);
        r12 = new java.net.URL;
        r12.<init>(r3);
        r12 = r12.openConnection();
        r12 = (java.net.HttpURLConnection) r12;
        r1.a(r12);
        r13 = r0.getBytes(r2);
        r13 = r13.length;
        r12.setFixedLengthStreamingMode(r13);
        if (r20 == 0) goto L_0x007d;
        r14 = "content-type";
        r15 = "text/plain;charset=utf-8";
        r12.setRequestProperty(r14, r15);
        r14 = "content-length";
        r13 = java.lang.String.valueOf(r13);
        r12.setRequestProperty(r14, r13);
        r12.connect();
        r13 = android.text.TextUtils.isEmpty(r19);
        if (r13 != 0) goto L_0x00a6;
        r13 = r12.getOutputStream();
        r14 = new java.io.BufferedOutputStream;
        r14.<init>(r13);
        r15 = r0.getBytes(r2);
        r14.write(r15);
        r14.flush();
        goto L_0x00a8;
    L_0x009a:
        r0 = move-exception;
        r2 = r11;
        goto L_0x015b;
    L_0x009e:
        r0 = move-exception;
        r2 = r11;
        goto L_0x0124;
    L_0x00a2:
        r4 = r3;
        r3 = r11;
        goto L_0x0151;
        r13 = r11;
        r14 = r13;
        r15 = r12.getResponseCode();
        r4 = 200; // 0xc8 float:2.8E-43 double:9.9E-322;
        if (r15 != r4) goto L_0x00bd;
        r11 = r12.getInputStream();
        r4 = com.pm.liquidlink.b.d.a(r11);
        r5 = com.pm.liquidlink.b.b.a(r4);
        goto L_0x00e8;
        r4 = r12.getResponseCode();
        r11 = r12.getErrorStream();
        r15 = com.pm.liquidlink.b.d.a(r11);
        r10 = com.pm.liquidlink.b.c.FAIL;
        r5.a(r10);
        r5.a(r9);
        r10 = new java.lang.StringBuilder;
        r10.<init>();
        r10.append(r4);
        r4 = " : ";
        r10.append(r4);
        r10.append(r15);
        r4 = r10.toString();
        r5.b(r4);
        if (r14 == 0) goto L_0x00f0;
        r14.close();
        goto L_0x00f0;
        goto L_0x00fa;
        if (r13 == 0) goto L_0x00f5;
        r13.close();
        if (r11 == 0) goto L_0x00fa;
        r11.close();
        if (r12 == 0) goto L_0x00ff;
        r12.disconnect();
        r8 = 1;
        goto L_0x018c;
    L_0x0102:
        r0 = move-exception;
        r2 = r11;
        r11 = r14;
        goto L_0x015b;
    L_0x0107:
        r0 = move-exception;
        r2 = r11;
        r11 = r14;
        goto L_0x0124;
    L_0x010b:
        r4 = r3;
        r3 = r11;
        r11 = r14;
        goto L_0x0151;
    L_0x010f:
        r0 = move-exception;
        r2 = r11;
        r13 = r2;
        goto L_0x015b;
    L_0x0113:
        r0 = move-exception;
        r2 = r11;
        r13 = r2;
        goto L_0x0124;
    L_0x0117:
        r4 = r3;
        r3 = r11;
        r13 = r3;
        goto L_0x0151;
    L_0x011b:
        r0 = move-exception;
        r2 = r11;
        r12 = r2;
        r13 = r12;
        goto L_0x015b;
    L_0x0120:
        r0 = move-exception;
        r2 = r11;
        r12 = r2;
        r13 = r12;
        r3 = com.pm.liquidlink.b.c.FAIL;
        r5.a(r3);
        r5.a(r9);
        r0 = r0.toString();
        r5.b(r0);
        if (r11 == 0) goto L_0x013b;
        r11.close();
        goto L_0x013b;
        goto L_0x0145;
        if (r13 == 0) goto L_0x0140;
        r13.close();
        if (r2 == 0) goto L_0x0145;
        r2.close();
        if (r12 == 0) goto L_0x0199;
        r12.disconnect();
        goto L_0x0199;
        r0 = move-exception;
        goto L_0x015b;
    L_0x014d:
        r4 = r3;
        r3 = r11;
        r12 = r3;
        r13 = r12;
        r7 = r7 + 1;
        r9 = 300; // 0x12c float:4.2E-43 double:1.48E-321;
        java.lang.Thread.sleep(r9);
        goto L_0x0174;
        r0 = move-exception;
        r2 = r3;
        if (r11 == 0) goto L_0x0163;
        r11.close();
        goto L_0x0163;
        goto L_0x016d;
        if (r13 == 0) goto L_0x0168;
        r13.close();
        if (r2 == 0) goto L_0x016d;
        r2.close();
        if (r12 == 0) goto L_0x0172;
        r12.disconnect();
        throw r0;
        if (r11 == 0) goto L_0x017c;
        r11.close();
        goto L_0x017c;
        goto L_0x0186;
        if (r13 == 0) goto L_0x0181;
        r13.close();
        if (r3 == 0) goto L_0x0186;
        r3.close();
        if (r12 == 0) goto L_0x018b;
        r12.disconnect();
        r3 = r4;
        r4 = r1.c;
        if (r4 == 0) goto L_0x0199;
        r4 = 3;
        if (r7 >= r4) goto L_0x0199;
        if (r8 == 0) goto L_0x0196;
        goto L_0x0199;
        r4 = 0;
        goto L_0x0020;
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pm.liquidlink.b.a.a(java.lang.String, java.util.Map, java.lang.String, boolean):com.pm.liquidlink.b.b");
    }

    public b a(String str, Map map, Map map2) {
        c.a("LLink", str);
        b bVar = new b();
        try {
            bVar = a(str, map, d.a(map2), false);
        } catch (UnsupportedEncodingException e) {
            bVar.a(c.FAIL);
            bVar.a(-1);
            bVar.b(e.toString());
        }
        return bVar;
    }
}
