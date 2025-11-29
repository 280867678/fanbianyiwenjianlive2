package com.tencent.smtt.sdk;

import android.content.Context;

@Deprecated
public class CookieSyncManager {
    private static android.webkit.CookieSyncManager a;
    private static CookieSyncManager b;
    private static boolean c;

    private CookieSyncManager(Context context) {
        w a = w.a();
        if (a != null && a.b()) {
            a.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_createInstance", new Class[]{Context.class}, context);
            c = true;
        }
    }

    public static synchronized CookieSyncManager createInstance(Context context) {
        CookieSyncManager cookieSyncManager;
        synchronized (CookieSyncManager.class) {
            a = android.webkit.CookieSyncManager.createInstance(context);
            if (b == null || !c) {
                b = new CookieSyncManager(context.getApplicationContext());
            }
            cookieSyncManager = b;
        }
        return cookieSyncManager;
    }

    public static synchronized CookieSyncManager getInstance() {
        CookieSyncManager cookieSyncManager;
        synchronized (CookieSyncManager.class) {
            if (b != null) {
                cookieSyncManager = b;
            } else {
                throw new IllegalStateException("CookieSyncManager::createInstance() needs to be called before CookieSyncManager::getInstance()");
            }
        }
        return cookieSyncManager;
    }

    public void startSync() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = com.tencent.smtt.sdk.w.a();
        if (r0 == 0) goto L_0x0021;
    L_0x0006:
        r1 = r0.b();
        if (r1 == 0) goto L_0x0021;
    L_0x000c:
        r0 = r0.c();
        r0 = r0.b();
        r1 = 0;
        r2 = new java.lang.Class[r1];
        r1 = new java.lang.Object[r1];
        r3 = "com.tencent.tbs.tbsshell.WebCoreProxy";
        r4 = "cookieSyncManager_startSync";
        r0.invokeStaticMethod(r3, r4, r2, r1);
        goto L_0x0046;
    L_0x0021:
        r0 = a;
        r0.startSync();
        r0 = "android.webkit.WebSyncManager";	 Catch:{ Exception -> 0x0046 }
        r0 = java.lang.Class.forName(r0);	 Catch:{ Exception -> 0x0046 }
        r1 = "mSyncThread";	 Catch:{ Exception -> 0x0046 }
        r0 = r0.getDeclaredField(r1);	 Catch:{ Exception -> 0x0046 }
        r1 = 1;	 Catch:{ Exception -> 0x0046 }
        r0.setAccessible(r1);	 Catch:{ Exception -> 0x0046 }
        r1 = a;	 Catch:{ Exception -> 0x0046 }
        r0 = r0.get(r1);	 Catch:{ Exception -> 0x0046 }
        r0 = (java.lang.Thread) r0;	 Catch:{ Exception -> 0x0046 }
        r1 = new com.tencent.smtt.sdk.g;	 Catch:{ Exception -> 0x0046 }
        r1.<init>();	 Catch:{ Exception -> 0x0046 }
        r0.setUncaughtExceptionHandler(r1);	 Catch:{ Exception -> 0x0046 }
    L_0x0046:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.CookieSyncManager.startSync():void");
    }

    public void stopSync() {
        w a = w.a();
        if (a == null || !a.b()) {
            a.stopSync();
            return;
        }
        a.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_stopSync", new Class[0], new Object[0]);
    }

    public void sync() {
        w a = w.a();
        if (a == null || !a.b()) {
            a.sync();
            return;
        }
        a.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_Sync", new Class[0], new Object[0]);
    }
}
