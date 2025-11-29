package com.alipay.sdk.tid;

import android.content.Context;
import com.alipay.sdk.cons.a;
import com.alipay.sdk.sys.b;
import com.alipay.sdk.util.c;

public class TidHelper {
    public static boolean resetTID(android.content.Context r1) throws java.lang.Exception {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.alipay.sdk.tid.TidHelper.resetTID(android.content.Context):boolean
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = "mspl";
        r1 = "reset_tid";
        com.alipay.sdk.util.c.a(r0, r1);
        r0 = android.os.Looper.myLooper();
        r1 = android.os.Looper.getMainLooper();
        if (r0 == r1) goto L_0x0028;
        a(r2);
        clearTID(r2);
        r0 = 0;
        r0 = b(r2);
        goto L_0x001e;
        r2 = com.alipay.sdk.tid.Tid.isEmpty(r0);
        if (r2 == 0) goto L_0x0026;
        r2 = 0;
        return r2;
        r2 = 1;
        return r2;
        r2 = new java.lang.Exception;
        r0 = "Must be called on worker thread";
        r2.<init>(r0);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.tid.TidHelper.resetTID(android.content.Context):boolean");
    }

    public static Tid loadTID(Context context) {
        a(context);
        context = a(context, b.a(context));
        if (context == null) {
            c.a(a.x, "load_tid null");
        }
        return context;
    }

    public static synchronized com.alipay.sdk.tid.Tid loadOrCreateTID(android.content.Context r4) {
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
        r0 = com.alipay.sdk.tid.TidHelper.class;
        monitor-enter(r0);
        r1 = "mspl";	 Catch:{ all -> 0x002a }
        r2 = "load_create_tid";	 Catch:{ all -> 0x002a }
        com.alipay.sdk.util.c.a(r1, r2);	 Catch:{ all -> 0x002a }
        a(r4);	 Catch:{ all -> 0x002a }
        r1 = loadTID(r4);	 Catch:{ all -> 0x002a }
        r2 = com.alipay.sdk.tid.Tid.isEmpty(r1);	 Catch:{ all -> 0x002a }
        if (r2 == 0) goto L_0x0028;	 Catch:{ all -> 0x002a }
    L_0x0017:
        r2 = android.os.Looper.myLooper();	 Catch:{ all -> 0x002a }
        r3 = android.os.Looper.getMainLooper();	 Catch:{ all -> 0x002a }
        if (r2 != r3) goto L_0x0024;
    L_0x0021:
        r4 = 0;
        monitor-exit(r0);
        return r4;
    L_0x0024:
        r1 = b(r4);	 Catch:{ all -> 0x0028 }
    L_0x0028:
        monitor-exit(r0);
        return r1;
    L_0x002a:
        r4 = move-exception;
        monitor-exit(r0);
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.tid.TidHelper.loadOrCreateTID(android.content.Context):com.alipay.sdk.tid.Tid");
    }

    public static synchronized String getTIDValue(Context context) {
        synchronized (TidHelper.class) {
            context = loadOrCreateTID(context);
            context = Tid.isEmpty(context) ? "" : context.getTid();
        }
        return context;
    }

    public static void clearTID(Context context) {
        b.a(context).g();
    }

    public static String getIMEI(Context context) {
        a(context);
        return com.alipay.sdk.util.a.a(context).b();
    }

    public static String getIMSI(Context context) {
        a(context);
        return com.alipay.sdk.util.a.a(context).a();
    }

    public static String getVirtualImei(Context context) {
        a(context);
        com.alipay.sdk.data.c.b();
        return com.alipay.sdk.data.c.c();
    }

    public static String getVirtualImsi(Context context) {
        a(context);
        com.alipay.sdk.data.c.b();
        return com.alipay.sdk.data.c.d();
    }

    private static void a(Context context) {
        if (context != null) {
            b.a().a(context);
        }
    }

    private static com.alipay.sdk.tid.Tid b(android.content.Context r5) throws java.lang.Exception {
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
        r1 = new com.alipay.sdk.packet.impl.c;	 Catch:{ all -> 0x003d }
        r1.<init>();	 Catch:{ all -> 0x003d }
        r2 = com.alipay.sdk.sys.a.a();	 Catch:{ all -> 0x003d }
        r1 = r1.a(r2, r5);	 Catch:{ all -> 0x003d }
        if (r1 == 0) goto L_0x003d;	 Catch:{ all -> 0x003d }
    L_0x0010:
        r2 = new org.json.JSONObject;	 Catch:{ all -> 0x003d }
        r1 = r1.b();	 Catch:{ all -> 0x003d }
        r2.<init>(r1);	 Catch:{ all -> 0x003d }
        r1 = com.alipay.sdk.tid.b.a(r5);	 Catch:{ all -> 0x003d }
        r3 = "tid";	 Catch:{ all -> 0x003d }
        r3 = r2.optString(r3);	 Catch:{ all -> 0x003d }
        r4 = "client_key";	 Catch:{ all -> 0x003d }
        r2 = r2.getString(r4);	 Catch:{ all -> 0x003d }
        r4 = android.text.TextUtils.isEmpty(r3);	 Catch:{ all -> 0x003d }
        if (r4 != 0) goto L_0x0038;	 Catch:{ all -> 0x003d }
    L_0x002f:
        r4 = android.text.TextUtils.isEmpty(r2);	 Catch:{ all -> 0x003d }
        if (r4 != 0) goto L_0x0038;	 Catch:{ all -> 0x003d }
    L_0x0035:
        r1.a(r3, r2);	 Catch:{ all -> 0x003d }
    L_0x0038:
        r5 = a(r5, r1);	 Catch:{ all -> 0x003d }
        return r5;
    L_0x003d:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.tid.TidHelper.b(android.content.Context):com.alipay.sdk.tid.Tid");
    }

    private static Tid a(Context context, b bVar) {
        if (bVar != null) {
            if (bVar.e() == null) {
                return new Tid(bVar.a(), bVar.b(), bVar.i().longValue());
            }
        }
        return null;
    }

    public static Tid loadLocalTid(Context context) {
        context = b.a(context);
        if (context.h()) {
            return null;
        }
        return new Tid(context.a(), context.b(), context.i().longValue());
    }
}
