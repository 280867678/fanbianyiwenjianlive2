package com.tencent.smtt.sdk;

import android.content.Context;
import java.lang.reflect.Field;

@Deprecated
/* loaded from: classes3.dex */
public class CookieSyncManager {

    /* renamed from: a */
    private static android.webkit.CookieSyncManager f45799a;

    /* renamed from: b */
    private static CookieSyncManager f45800b;

    /* renamed from: c */
    private static boolean f45801c;

    private CookieSyncManager(Context context) {
        C13253w a = C13253w.m26727a();
        if (a != null && a.m26724b()) {
            a.m26722c().m26704b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_createInstance", new Class[]{Context.class}, context);
            f45801c = true;
        }
    }

    public static synchronized CookieSyncManager createInstance(Context context) {
        CookieSyncManager cookieSyncManager;
        synchronized (CookieSyncManager.class) {
            f45799a = android.webkit.CookieSyncManager.createInstance(context);
            if (f45800b == null || !f45801c) {
                f45800b = new CookieSyncManager(context.getApplicationContext());
            }
            cookieSyncManager = f45800b;
        }
        return cookieSyncManager;
    }

    public static synchronized CookieSyncManager getInstance() {
        CookieSyncManager cookieSyncManager;
        synchronized (CookieSyncManager.class) {
            if (f45800b != null) {
                cookieSyncManager = f45800b;
            } else {
                throw new IllegalStateException("CookieSyncManager::createInstance() needs to be called before CookieSyncManager::getInstance()");
            }
        }
        return cookieSyncManager;
    }

    public void startSync() {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            f45799a.startSync();
            try {
                Field declaredField = Class.forName("android.webkit.WebSyncManager").getDeclaredField("mSyncThread");
                declaredField.setAccessible(true);
                ((Thread) declaredField.get(f45799a)).setUncaughtExceptionHandler(new C13200g());
            } catch (Exception unused) {
            }
        } else {
            a.m26722c().m26704b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_startSync", new Class[0], new Object[0]);
        }
    }

    public void stopSync() {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            f45799a.stopSync();
        } else {
            a.m26722c().m26704b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_stopSync", new Class[0], new Object[0]);
        }
    }

    public void sync() {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            f45799a.sync();
        } else {
            a.m26722c().m26704b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_Sync", new Class[0], new Object[0]);
        }
    }
}
