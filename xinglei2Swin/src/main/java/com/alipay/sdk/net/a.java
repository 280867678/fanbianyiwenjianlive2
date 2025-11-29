package com.alipay.sdk.net;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.CookieManager;
import java.util.List;
import java.util.Map;

public final class a {
    private static final String a = "msp";
    private static final String b = "application/octet-stream;binary/octet-stream";
    private static final CookieManager c = new CookieManager();

    public static final class a {
        public final String a;
        public final byte[] b;
        public final Map<String, String> c;

        public a(String str, Map<String, String> map, byte[] bArr) {
            this.a = str;
            this.b = bArr;
            this.c = map;
        }

        public String toString() {
            return String.format("<UrlConnectionConfigure url=%s headers=%s>", new Object[]{this.a, this.c});
        }
    }

    public static final class b {
        public final Map<String, List<String>> a;
        public final String b;
        public final byte[] c;

        public b(Map<String, List<String>> map, String str, byte[] bArr) {
            this.a = map;
            this.b = str;
            this.c = bArr;
        }
    }

    public static com.alipay.sdk.net.a.b a(android.content.Context r1, com.alipay.sdk.net.a.a r2) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.alipay.sdk.net.a.a(android.content.Context, com.alipay.sdk.net.a$a):com.alipay.sdk.net.a$b
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = "Keep-Alive";
        r1 = "mspl";
        r2 = 0;
        if (r12 != 0) goto L_0x0008;
        return r2;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = "conn config: ";
        r3.append(r4);
        r3.append(r13);
        r3 = r3.toString();
        com.alipay.sdk.util.c.b(r1, r3);
        r3 = new java.net.URL;
        r4 = r13.a;
        r3.<init>(r4);
        r12 = a(r12);
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r5 = "conn proxy: ";
        r4.append(r5);
        r4.append(r12);
        r4 = r4.toString();
        com.alipay.sdk.util.c.b(r1, r4);
        if (r12 == 0) goto L_0x0044;
        r12 = r3.openConnection(r12);
        r12 = (java.net.HttpURLConnection) r12;
        goto L_0x004a;
        r12 = r3.openConnection();
        r12 = (java.net.HttpURLConnection) r12;
        r1 = "http.keepAlive";
        r4 = "false";
        java.lang.System.setProperty(r1, r4);
        r1 = r12 instanceof javax.net.ssl.HttpsURLConnection;
        if (r1 == 0) goto L_0x0058;
        r1 = r12;
        r1 = (javax.net.ssl.HttpsURLConnection) r1;
        r1 = c;
        r1 = r1.getCookieStore();
        r1 = r1.getCookies();
        r1 = r1.size();
        if (r1 <= 0) goto L_0x007d;
        r1 = "Cookie";
        r4 = ";";
        r5 = c;
        r5 = r5.getCookieStore();
        r5 = r5.getCookies();
        r4 = android.text.TextUtils.join(r4, r5);
        r12.setRequestProperty(r1, r4);
        r1 = 20000; // 0x4e20 float:2.8026E-41 double:9.8813E-320;
        r12.setConnectTimeout(r1);
        r1 = 30000; // 0x7530 float:4.2039E-41 double:1.4822E-319;
        r12.setReadTimeout(r1);
        r1 = 1;
        r12.setInstanceFollowRedirects(r1);
        r4 = "User-Agent";
        r5 = "msp";
        r12.setRequestProperty(r4, r5);
        r4 = r13.b;
        r5 = "POST";
        if (r4 == 0) goto L_0x00b9;
        r4 = r13.b;
        r4 = r4.length;
        if (r4 <= 0) goto L_0x00b9;
        r12.setRequestMethod(r5);
        r4 = "Content-Type";
        r6 = "application/octet-stream;binary/octet-stream";
        r12.setRequestProperty(r4, r6);
        r4 = "Accept-Charset";
        r6 = "UTF-8";
        r12.setRequestProperty(r4, r6);
        r4 = "Connection";
        r12.setRequestProperty(r4, r0);
        r4 = "timeout=180, max=100";
        r12.setRequestProperty(r0, r4);
        goto L_0x00be;
        r0 = "GET";
        r12.setRequestMethod(r0);
        r0 = r13.c;
        if (r0 == 0) goto L_0x00ef;
        r0 = r13.c;
        r0 = r0.entrySet();
        r0 = r0.iterator();
        r4 = r0.hasNext();
        if (r4 == 0) goto L_0x00ef;
        r4 = r0.next();
        r4 = (java.util.Map.Entry) r4;
        r6 = r4.getKey();
        if (r6 != 0) goto L_0x00df;
        goto L_0x00cc;
        r6 = r4.getKey();
        r6 = (java.lang.String) r6;
        r4 = r4.getValue();
        r4 = (java.lang.String) r4;
        r12.setRequestProperty(r6, r4);
        goto L_0x00cc;
        r12.setDoInput(r1);
        r0 = r12.getRequestMethod();
        r0 = r5.equals(r0);
        if (r0 == 0) goto L_0x00ff;
        r12.setDoOutput(r1);
        r0 = r12.getRequestMethod();
        r0 = r5.equals(r0);
        if (r0 == 0) goto L_0x011b;
        r0 = new java.io.BufferedOutputStream;
        r1 = r12.getOutputStream();
        r0.<init>(r1);
        r13 = r13.b;
        r0.write(r13);
        r0.flush();
        goto L_0x011c;
        r0 = r2;
        r13 = new java.io.BufferedInputStream;
        r1 = r12.getInputStream();
        r13.<init>(r1);
        r1 = a(r13);
        r4 = r12.getHeaderFields();
        if (r4 == 0) goto L_0x0142;
        r5 = r4.get(r2);
        if (r5 == 0) goto L_0x0142;
        r5 = ",";
        r6 = r4.get(r2);
        r6 = (java.lang.Iterable) r6;
        r5 = android.text.TextUtils.join(r5, r6);
        goto L_0x0143;
        r5 = r2;
        r6 = "Set-Cookie";
        r6 = r4.get(r6);
        r6 = (java.util.List) r6;
        if (r6 == 0) goto L_0x017f;
        r6 = r6.iterator();
        r7 = r6.hasNext();
        if (r7 == 0) goto L_0x017f;
        r7 = r6.next();
        r7 = (java.lang.String) r7;
        r7 = java.net.HttpCookie.parse(r7);
        if (r7 == 0) goto L_0x0151;
        r8 = r7.isEmpty();
        if (r8 == 0) goto L_0x016a;
        goto L_0x0151;
        r8 = c;
        r8 = r8.getCookieStore();
        r9 = r3.toURI();
        r10 = 0;
        r7 = r7.get(r10);
        r7 = (java.net.HttpCookie) r7;
        r8.add(r9, r7);
        goto L_0x0151;
        r3 = new com.alipay.sdk.net.a$b;
        r3.<init>(r4, r5, r1);
        if (r12 == 0) goto L_0x0189;
        r12.disconnect();
    L_0x0189:
        r13.close();
        goto L_0x018e;
        if (r0 == 0) goto L_0x0193;
        r0.close();
        return r3;
    L_0x0194:
        r1 = move-exception;
        r11 = r0;
        r0 = r13;
        r13 = r1;
        r1 = r11;
        goto L_0x01a6;
    L_0x019a:
        r13 = move-exception;
        r1 = r0;
        r0 = r2;
        goto L_0x01a6;
    L_0x019e:
        r13 = move-exception;
        r0 = r2;
        goto L_0x01a5;
    L_0x01a1:
        r12 = move-exception;
        r13 = r12;
        r12 = r2;
        r0 = r12;
        r1 = r0;
        com.alipay.sdk.util.c.a(r13);
        if (r12 == 0) goto L_0x01b0;
        r12.disconnect();
        goto L_0x01b0;
        if (r0 == 0) goto L_0x01b7;
        r0.close();
        goto L_0x01b7;
        if (r1 == 0) goto L_0x01bc;
        r1.close();
        return r2;
        r13 = move-exception;
        if (r12 == 0) goto L_0x01c5;
        r12.disconnect();
        goto L_0x01c5;
        if (r0 == 0) goto L_0x01cc;
        r0.close();
        goto L_0x01cc;
        if (r1 == 0) goto L_0x01d1;
        r1.close();
        goto L_0x01d3;
        throw r13;
        goto L_0x01d2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.net.a.a(android.content.Context, com.alipay.sdk.net.a$a):com.alipay.sdk.net.a$b");
    }

    private static java.net.Proxy a(android.content.Context r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r5 = c(r5);
        r0 = 0;
        if (r5 == 0) goto L_0x0011;
    L_0x0007:
        r1 = "wap";
        r5 = r5.contains(r1);
        if (r5 != 0) goto L_0x0011;
    L_0x0010:
        return r0;
    L_0x0011:
        r5 = "https.proxyHost";	 Catch:{ all -> 0x0035 }
        r5 = java.lang.System.getProperty(r5);	 Catch:{ all -> 0x0035 }
        r1 = "https.proxyPort";	 Catch:{ all -> 0x0035 }
        r1 = java.lang.System.getProperty(r1);	 Catch:{ all -> 0x0035 }
        r2 = android.text.TextUtils.isEmpty(r5);	 Catch:{ all -> 0x0035 }
        if (r2 != 0) goto L_0x0035;	 Catch:{ all -> 0x0035 }
    L_0x0023:
        r2 = new java.net.Proxy;	 Catch:{ all -> 0x0035 }
        r3 = java.net.Proxy.Type.HTTP;	 Catch:{ all -> 0x0035 }
        r4 = new java.net.InetSocketAddress;	 Catch:{ all -> 0x0035 }
        r1 = java.lang.Integer.parseInt(r1);	 Catch:{ all -> 0x0035 }
        r4.<init>(r5, r1);	 Catch:{ all -> 0x0035 }
        r2.<init>(r3, r4);	 Catch:{ all -> 0x0035 }
        r0 = r2;
    L_0x0035:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.net.a.a(android.content.Context):java.net.Proxy");
    }

    private static android.net.NetworkInfo b(android.content.Context r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = 0;
        if (r2 != 0) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r1 = "connectivity";	 Catch:{ Exception -> 0x0010 }
        r2 = r2.getSystemService(r1);	 Catch:{ Exception -> 0x0010 }
        r2 = (android.net.ConnectivityManager) r2;	 Catch:{ Exception -> 0x0010 }
        r0 = r2.getActiveNetworkInfo();	 Catch:{ Exception -> 0x0010 }
    L_0x0010:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.net.a.b(android.content.Context):android.net.NetworkInfo");
    }

    private static java.lang.String c(android.content.Context r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = "none";
        r3 = b(r3);	 Catch:{ Exception -> 0x0022 }
        if (r3 == 0) goto L_0x0022;	 Catch:{ Exception -> 0x0022 }
    L_0x0008:
        r1 = r3.isAvailable();	 Catch:{ Exception -> 0x0022 }
        if (r1 == 0) goto L_0x0022;	 Catch:{ Exception -> 0x0022 }
    L_0x000e:
        r1 = r3.getType();	 Catch:{ Exception -> 0x0022 }
        r2 = 1;	 Catch:{ Exception -> 0x0022 }
        if (r1 != r2) goto L_0x0019;	 Catch:{ Exception -> 0x0022 }
    L_0x0015:
        r3 = "wifi";	 Catch:{ Exception -> 0x0022 }
        return r3;	 Catch:{ Exception -> 0x0022 }
    L_0x0019:
        r3 = r3.getExtraInfo();	 Catch:{ Exception -> 0x0022 }
        r3 = r3.toLowerCase();	 Catch:{ Exception -> 0x0022 }
        return r3;
    L_0x0022:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.net.a.c(android.content.Context):java.lang.String");
    }

    private static byte[] a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr, 0, bArr.length);
            if (read != -1) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }
}
