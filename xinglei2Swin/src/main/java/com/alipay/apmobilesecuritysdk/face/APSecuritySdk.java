package com.alipay.apmobilesecuritysdk.face;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.a.a;
import com.alipay.apmobilesecuritysdk.e.d;
import com.alipay.apmobilesecuritysdk.e.g;
import com.alipay.apmobilesecuritysdk.e.h;
import com.alipay.apmobilesecuritysdk.e.i;
import com.alipay.apmobilesecuritysdk.otherid.UtdidWrapper;
import com.alipay.sdk.cons.b;
import java.util.HashMap;
import java.util.Map;

public class APSecuritySdk {
    private static APSecuritySdk a;
    private static Object c = new Object();
    private Context b;

    public interface InitResultListener {
        void onResult(TokenResult tokenResult);
    }

    public class TokenResult {
        final /* synthetic */ APSecuritySdk a;
        public String apdid;
        public String apdidToken;
        public String clientKey;
        public String umidToken;

        public TokenResult(APSecuritySdk aPSecuritySdk) {
            this.a = aPSecuritySdk;
        }
    }

    private APSecuritySdk(Context context) {
        this.b = context;
    }

    public static APSecuritySdk getInstance(Context context) {
        if (a == null) {
            synchronized (c) {
                if (a == null) {
                    a = new APSecuritySdk(context);
                }
            }
        }
        return a;
    }

    public static String getUtdid(Context context) {
        return UtdidWrapper.getUtdid(context);
    }

    public String getApdidToken() {
        String a = a.a(this.b, "");
        if (com.alipay.security.mobile.module.a.a.a(a)) {
            initToken(0, new HashMap(), null);
        }
        return a;
    }

    public String getSdkName() {
        return "APPSecuritySDK-ALIPAYSDK";
    }

    public String getSdkVersion() {
        return "3.4.0.201910161639";
    }

    public synchronized com.alipay.apmobilesecuritysdk.face.APSecuritySdk.TokenResult getTokenResult() {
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
        r4 = this;
        monitor-enter(r4);
        r0 = new com.alipay.apmobilesecuritysdk.face.APSecuritySdk$TokenResult;	 Catch:{ all -> 0x004c }
        r0.<init>(r4);	 Catch:{ all -> 0x004c }
        r1 = r4.b;	 Catch:{ all -> 0x004a }
        r2 = "";	 Catch:{ all -> 0x004a }
        r1 = com.alipay.apmobilesecuritysdk.a.a.a(r1, r2);	 Catch:{ all -> 0x004a }
        r0.apdidToken = r1;	 Catch:{ all -> 0x004a }
        r1 = r4.b;	 Catch:{ all -> 0x004a }
        r1 = com.alipay.apmobilesecuritysdk.e.h.f(r1);	 Catch:{ all -> 0x004a }
        r0.clientKey = r1;	 Catch:{ all -> 0x004a }
        r1 = r4.b;	 Catch:{ all -> 0x004a }
        r1 = com.alipay.apmobilesecuritysdk.a.a.a(r1);	 Catch:{ all -> 0x004a }
        r0.apdid = r1;	 Catch:{ all -> 0x004a }
        r1 = r4.b;	 Catch:{ all -> 0x004a }
        r1 = com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper.getSecurityToken(r1);	 Catch:{ all -> 0x004a }
        r0.umidToken = r1;	 Catch:{ all -> 0x004a }
        r1 = r0.apdid;	 Catch:{ all -> 0x004a }
        r1 = com.alipay.security.mobile.module.a.a.a(r1);	 Catch:{ all -> 0x004a }
        if (r1 != 0) goto L_0x0040;	 Catch:{ all -> 0x004a }
    L_0x0030:
        r1 = r0.apdidToken;	 Catch:{ all -> 0x004a }
        r1 = com.alipay.security.mobile.module.a.a.a(r1);	 Catch:{ all -> 0x004a }
        if (r1 != 0) goto L_0x0040;	 Catch:{ all -> 0x004a }
    L_0x0038:
        r1 = r0.clientKey;	 Catch:{ all -> 0x004a }
        r1 = com.alipay.security.mobile.module.a.a.a(r1);	 Catch:{ all -> 0x004a }
        if (r1 == 0) goto L_0x004a;	 Catch:{ all -> 0x004a }
    L_0x0040:
        r1 = 0;	 Catch:{ all -> 0x004a }
        r2 = new java.util.HashMap;	 Catch:{ all -> 0x004a }
        r2.<init>();	 Catch:{ all -> 0x004a }
        r3 = 0;	 Catch:{ all -> 0x004a }
        r4.initToken(r1, r2, r3);	 Catch:{ all -> 0x004a }
    L_0x004a:
        monitor-exit(r4);
        return r0;
    L_0x004c:
        r0 = move-exception;
        monitor-exit(r4);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.apmobilesecuritysdk.face.APSecuritySdk.getTokenResult():com.alipay.apmobilesecuritysdk.face.APSecuritySdk$TokenResult");
    }

    public void initToken(int i, Map<String, String> map, final InitResultListener initResultListener) {
        com.alipay.apmobilesecuritysdk.b.a.a().a(i);
        String b = h.b(this.b);
        String c = com.alipay.apmobilesecuritysdk.b.a.a().c();
        if (com.alipay.security.mobile.module.a.a.b(b) && !com.alipay.security.mobile.module.a.a.a(b, c)) {
            com.alipay.apmobilesecuritysdk.e.a.a(this.b);
            d.a(this.b);
            g.a(this.b);
            i.h();
        }
        if (!com.alipay.security.mobile.module.a.a.a(b, c)) {
            h.c(this.b, c);
        }
        b = b.g;
        c = "";
        Object a = com.alipay.security.mobile.module.a.a.a(map, b, c);
        String str = "tid";
        String a2 = com.alipay.security.mobile.module.a.a.a(map, str, c);
        String str2 = "userId";
        String a3 = com.alipay.security.mobile.module.a.a.a(map, str2, c);
        if (com.alipay.security.mobile.module.a.a.a((String) a)) {
            a = UtdidWrapper.getUtdid(this.b);
        }
        final Map hashMap = new HashMap();
        hashMap.put(b, a);
        hashMap.put(str, a2);
        hashMap.put(str2, a3);
        hashMap.put("appName", c);
        hashMap.put("appKeyClient", c);
        hashMap.put("appchannel", c);
        hashMap.put("rpcVersion", "8");
        com.alipay.apmobilesecuritysdk.f.b.a().a(new Runnable(this) {
            final /* synthetic */ APSecuritySdk c;

            public void run() {
                new a(this.c.b).a(hashMap);
                InitResultListener initResultListener = initResultListener;
                if (initResultListener != null) {
                    initResultListener.onResult(this.c.getTokenResult());
                }
            }
        });
    }
}
