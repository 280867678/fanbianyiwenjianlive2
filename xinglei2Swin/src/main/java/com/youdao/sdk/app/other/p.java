package com.youdao.sdk.app.other;

import android.content.Context;
import android.net.ConnectivityManager;
import org.apache.http.HttpHost;
import org.apache.http.client.HttpClient;

public class p {
    private static HttpClient a;

    public static class a {
        private final Context a;
        private final ConnectivityManager b;

        public a(Context context) {
            this.a = context;
            this.b = (ConnectivityManager) context.getSystemService("connectivity");
        }

        private org.apache.http.HttpHost a() {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r8 = this;
            r0 = r8.b;
            r0 = r0.getActiveNetworkInfo();
            r1 = 0;
            if (r0 != 0) goto L_0x000a;
        L_0x0009:
            return r1;
        L_0x000a:
            r2 = r0.getType();
            if (r2 != 0) goto L_0x00c4;
        L_0x0010:
            r0 = r0.getExtraInfo();
            if (r0 != 0) goto L_0x0017;
        L_0x0016:
            return r1;
        L_0x0017:
            r0 = r0.toLowerCase();
            r2 = "cmnet";
            r2 = r0.contains(r2);
            if (r2 == 0) goto L_0x0024;
        L_0x0023:
            return r1;
        L_0x0024:
            r2 = "cmwap";
            r2 = r0.contains(r2);
            r3 = "10.0.0.172";
            if (r2 == 0) goto L_0x0034;
        L_0x002e:
            r0 = new org.apache.http.HttpHost;
            r0.<init>(r3);
            return r0;
        L_0x0034:
            r2 = "3gnet";
            r2 = r0.contains(r2);
            if (r2 == 0) goto L_0x003d;
        L_0x003c:
            return r1;
        L_0x003d:
            r2 = "3gwap";
            r2 = r0.contains(r2);
            if (r2 == 0) goto L_0x004b;
        L_0x0045:
            r0 = new org.apache.http.HttpHost;
            r0.<init>(r3);
            return r0;
        L_0x004b:
            r2 = "uninet";
            r2 = r0.contains(r2);
            if (r2 == 0) goto L_0x0054;
        L_0x0053:
            return r1;
        L_0x0054:
            r2 = "uniwap";
            r2 = r0.contains(r2);
            if (r2 == 0) goto L_0x0062;
        L_0x005c:
            r0 = new org.apache.http.HttpHost;
            r0.<init>(r3);
            return r0;
        L_0x0062:
            r2 = "ctnet";
            r2 = r0.contains(r2);
            if (r2 == 0) goto L_0x006b;
        L_0x006a:
            return r1;
        L_0x006b:
            r2 = "ctwap";
            r2 = r0.contains(r2);
            if (r2 == 0) goto L_0x007b;
        L_0x0073:
            r0 = new org.apache.http.HttpHost;
            r1 = "10.0.0.200";
            r0.<init>(r1);
            return r0;
        L_0x007b:
            r2 = "#777";
            r0 = r0.contains(r2);
            if (r0 == 0) goto L_0x00c4;
        L_0x0083:
            r0 = r8.a;	 Catch:{ Exception -> 0x00c4 }
            r2 = r0.getContentResolver();	 Catch:{ Exception -> 0x00c4 }
            r0 = "content://telephony/carriers/preferapn";	 Catch:{ Exception -> 0x00c4 }
            r3 = android.net.Uri.parse(r0);	 Catch:{ Exception -> 0x00c4 }
            r0 = "proxy";	 Catch:{ Exception -> 0x00c4 }
            r4 = "port";	 Catch:{ Exception -> 0x00c4 }
            r4 = new java.lang.String[]{r0, r4};	 Catch:{ Exception -> 0x00c4 }
            r5 = 0;	 Catch:{ Exception -> 0x00c4 }
            r6 = 0;	 Catch:{ Exception -> 0x00c4 }
            r7 = 0;	 Catch:{ Exception -> 0x00c4 }
            r0 = r2.query(r3, r4, r5, r6, r7);	 Catch:{ Exception -> 0x00c4 }
            r2 = r0.moveToFirst();	 Catch:{ Exception -> 0x00c4 }
            if (r2 == 0) goto L_0x00c4;	 Catch:{ Exception -> 0x00c4 }
        L_0x00a4:
            r2 = 0;	 Catch:{ Exception -> 0x00c4 }
            r3 = r0.getString(r2);	 Catch:{ Exception -> 0x00c4 }
            r4 = r3.length();	 Catch:{ Exception -> 0x00c4 }
            r5 = 3;
            if (r4 <= r5) goto L_0x00c4;
        L_0x00b0:
            r4 = 1;
            r0 = r0.getString(r4);	 Catch:{ NumberFormatException -> 0x00b9 }
            r2 = java.lang.Integer.parseInt(r0);	 Catch:{ NumberFormatException -> 0x00b9 }
        L_0x00b9:
            r0 = new org.apache.http.HttpHost;	 Catch:{ Exception -> 0x00c4 }
            if (r2 <= 0) goto L_0x00be;	 Catch:{ Exception -> 0x00c4 }
        L_0x00bd:
            goto L_0x00c0;	 Catch:{ Exception -> 0x00c4 }
        L_0x00be:
            r2 = 80;	 Catch:{ Exception -> 0x00c4 }
        L_0x00c0:
            r0.<init>(r3, r2);	 Catch:{ Exception -> 0x00c4 }
            return r0;
        L_0x00c4:
            return r1;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.youdao.sdk.app.other.p.a.a():org.apache.http.HttpHost");
        }

        public void a(HttpClient httpClient) {
            p.a(httpClient, a());
        }
    }

    public static void a(HttpClient httpClient, HttpHost httpHost) {
        httpClient.getParams().setParameter("http.route.default-proxy", httpHost);
    }
}
