package com.tencent.smtt.sdk;

import android.content.Context;
import java.lang.reflect.Field;

@Deprecated
public class CookieSyncManager {

    /* renamed from: a */
    private static android.webkit.CookieSyncManager f2092a;

    /* renamed from: b */
    private static CookieSyncManager f2093b;

    /* renamed from: c */
    private static boolean f2094c;

    private CookieSyncManager(Context context) {
        C4714w a = C4714w.m2839a();
        if (a != null && a.mo52500b()) {
            a.mo52501c().mo52519b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_createInstance", new Class[]{Context.class}, context);
            f2094c = true;
        }
    }

    public static synchronized CookieSyncManager createInstance(Context context) {
        CookieSyncManager cookieSyncManager;
        synchronized (CookieSyncManager.class) {
            f2092a = android.webkit.CookieSyncManager.createInstance(context);
            if (f2093b == null || !f2094c) {
                f2093b = new CookieSyncManager(context.getApplicationContext());
            }
            cookieSyncManager = f2093b;
        }
        return cookieSyncManager;
    }

    public static synchronized CookieSyncManager getInstance() {
        CookieSyncManager cookieSyncManager;
        synchronized (CookieSyncManager.class) {
            if (f2093b != null) {
                cookieSyncManager = f2093b;
            } else {
                throw new IllegalStateException("CookieSyncManager::createInstance() needs to be called before CookieSyncManager::getInstance()");
            }
        }
        return cookieSyncManager;
    }

    public void startSync() {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            f2092a.startSync();
            try {
                Field declaredField = Class.forName("android.webkit.WebSyncManager").getDeclaredField("mSyncThread");
                declaredField.setAccessible(true);
                ((Thread) declaredField.get(f2092a)).setUncaughtExceptionHandler(new C4661g());
            } catch (Exception unused) {
            }
        } else {
            a.mo52501c().mo52519b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_startSync", new Class[0], new Object[0]);
        }
    }

    public void stopSync() {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            f2092a.stopSync();
        } else {
            a.mo52501c().mo52519b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_stopSync", new Class[0], new Object[0]);
        }
    }

    public void sync() {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            f2092a.sync();
        } else {
            a.mo52501c().mo52519b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_Sync", new Class[0], new Object[0]);
        }
    }
}
