package com.ta.utdid2.a.a;

import android.text.TextUtils;
import java.util.Random;

public class e {
    public static java.lang.String a(android.content.Context r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.ta.utdid2.a.a.e.a(android.content.Context):java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = com.ta.utdid2.a.a.c.a();
        r1 = 0;
        if (r0 != 0) goto L_0x001a;
        if (r2 == 0) goto L_0x001a;
        r0 = "phone";
        r0 = r2.getSystemService(r0);
        r0 = (android.telephony.TelephonyManager) r0;
        if (r0 == 0) goto L_0x001a;
        r0 = r0.getDeviceId();
        r1 = r0;
        goto L_0x001a;
        r0 = com.ta.utdid2.a.a.g.a(r1);
        if (r0 == 0) goto L_0x0024;
        r1 = b();
        r0 = com.ta.utdid2.a.a.g.a(r1);
        if (r0 == 0) goto L_0x002e;
        r1 = b(r2);
        r2 = com.ta.utdid2.a.a.g.a(r1);
        if (r2 == 0) goto L_0x0038;
        r1 = a();
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.a.a.e.a(android.content.Context):java.lang.String");
    }

    public static java.lang.String c(android.content.Context r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.ta.utdid2.a.a.e.c(android.content.Context):java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        if (r2 == 0) goto L_0x0014;
        r1 = "phone";
        r2 = r2.getSystemService(r1);
        r2 = (android.telephony.TelephonyManager) r2;
        if (r2 == 0) goto L_0x0014;
        r2 = r2.getSubscriberId();
        r0 = r2;
        goto L_0x0014;
        r2 = com.ta.utdid2.a.a.g.a(r0);
        if (r2 == 0) goto L_0x001e;
        r0 = a();
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.a.a.e.c(android.content.Context):java.lang.String");
    }

    public static String a() {
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int nanoTime = (int) System.nanoTime();
        int nextInt = new Random().nextInt();
        int nextInt2 = new Random().nextInt();
        Object bytes = d.getBytes(currentTimeMillis);
        Object bytes2 = d.getBytes(nanoTime);
        Object bytes3 = d.getBytes(nextInt);
        Object bytes4 = d.getBytes(nextInt2);
        Object obj = new byte[16];
        System.arraycopy(bytes, 0, obj, 0, 4);
        System.arraycopy(bytes2, 0, obj, 4, 4);
        System.arraycopy(bytes3, 0, obj, 8, 4);
        System.arraycopy(bytes4, 0, obj, 12, 4);
        return b.encodeToString(obj, 2);
    }

    private static java.lang.String b(android.content.Context r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "";
        r2 = r2.getContentResolver();	 Catch:{ all -> 0x002b }
        r1 = "android_id";	 Catch:{ all -> 0x002b }
        r2 = android.provider.Settings.Secure.getString(r2, r1);	 Catch:{ all -> 0x002b }
        r1 = android.text.TextUtils.isEmpty(r2);	 Catch:{ all -> 0x002c }
        if (r1 != 0) goto L_0x002a;	 Catch:{ all -> 0x002c }
    L_0x0012:
        r1 = "a5f5faddde9e9f02";	 Catch:{ all -> 0x002c }
        r1 = r2.equalsIgnoreCase(r1);	 Catch:{ all -> 0x002c }
        if (r1 != 0) goto L_0x002a;	 Catch:{ all -> 0x002c }
    L_0x001a:
        r1 = "8e17f7422b35fbea";	 Catch:{ all -> 0x002c }
        r1 = r2.equalsIgnoreCase(r1);	 Catch:{ all -> 0x002c }
        if (r1 != 0) goto L_0x002a;	 Catch:{ all -> 0x002c }
    L_0x0022:
        r1 = "0000000000000000";	 Catch:{ all -> 0x002c }
        r1 = r2.equalsIgnoreCase(r1);	 Catch:{ all -> 0x002c }
        if (r1 == 0) goto L_0x002c;
    L_0x002a:
        return r0;
    L_0x002b:
        r2 = r0;
    L_0x002c:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.a.a.e.b(android.content.Context):java.lang.String");
    }

    private static String b() {
        String str = "";
        Object obj = h.get("ro.aliyun.clouduuid", str);
        if (TextUtils.isEmpty(obj)) {
            obj = h.get("ro.sys.aliyun.clouduuid", str);
        }
        return TextUtils.isEmpty(obj) ? c() : obj;
    }

    private static java.lang.String c() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "com.yunos.baseservice.clouduuid.CloudUUID";	 Catch:{ Exception -> 0x0019 }
        r0 = java.lang.Class.forName(r0);	 Catch:{ Exception -> 0x0019 }
        r1 = "getCloudUUID";	 Catch:{ Exception -> 0x0019 }
        r2 = 0;	 Catch:{ Exception -> 0x0019 }
        r3 = new java.lang.Class[r2];	 Catch:{ Exception -> 0x0019 }
        r0 = r0.getMethod(r1, r3);	 Catch:{ Exception -> 0x0019 }
        r1 = 0;	 Catch:{ Exception -> 0x0019 }
        r2 = new java.lang.Object[r2];	 Catch:{ Exception -> 0x0019 }
        r0 = r0.invoke(r1, r2);	 Catch:{ Exception -> 0x0019 }
        r0 = (java.lang.String) r0;	 Catch:{ Exception -> 0x0019 }
        goto L_0x001b;
    L_0x0019:
        r0 = "";
    L_0x001b:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.a.a.e.c():java.lang.String");
    }
}
