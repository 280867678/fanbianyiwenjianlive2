package com.tencent.smtt.sdk;

import android.content.Context;
import java.lang.reflect.Field;

@Deprecated
/* loaded from: classes3.dex */
public class CookieSyncManager {

    /* renamed from: a  reason: collision with root package name */
    private static android.webkit.CookieSyncManager f1616a;

    /* renamed from: b  reason: collision with root package name */
    private static CookieSyncManager f1617b;
    private static boolean c;

    private CookieSyncManager(Context context) {
        w a2 = w.a();
        if (a2 != null && a2.b()) {
            a2.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_createInstance", new Class[]{Context.class}, context);
            c = true;
        }
    }

    public static synchronized CookieSyncManager createInstance(Context context) {
        CookieSyncManager cookieSyncManager;
        synchronized (CookieSyncManager.class) {
            f1616a = android.webkit.CookieSyncManager.createInstance(context);
            if (f1617b == null || !c) {
                f1617b = new CookieSyncManager(context.getApplicationContext());
            }
            cookieSyncManager = f1617b;
        }
        return cookieSyncManager;
    }

    public static synchronized CookieSyncManager getInstance() {
        CookieSyncManager cookieSyncManager;
        synchronized (CookieSyncManager.class) {
            if (f1617b != null) {
                cookieSyncManager = f1617b;
            } else {
                throw new IllegalStateException("CookieSyncManager::createInstance() needs to be called before CookieSyncManager::getInstance()");
            }
        }
        return cookieSyncManager;
    }

    public void startSync() {
        w a2 = w.a();
        if (a2 == null || !a2.b()) {
            f1616a.startSync();
            try {
                Field declaredField = Class.forName("android.webkit.WebSyncManager").getDeclaredField("mSyncThread");
                declaredField.setAccessible(true);
                ((Thread) declaredField.get(f1616a)).setUncaughtExceptionHandler(new g());
            } catch (Exception unused) {
            }
        } else {
            a2.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_startSync", new Class[0], new Object[0]);
        }
    }

    public void stopSync() {
        w a2 = w.a();
        if (a2 == null || !a2.b()) {
            f1616a.stopSync();
        } else {
            a2.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_stopSync", new Class[0], new Object[0]);
        }
    }

    public void sync() {
        w a2 = w.a();
        if (a2 == null || !a2.b()) {
            f1616a.sync();
        } else {
            a2.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_Sync", new Class[0], new Object[0]);
        }
    }
}
