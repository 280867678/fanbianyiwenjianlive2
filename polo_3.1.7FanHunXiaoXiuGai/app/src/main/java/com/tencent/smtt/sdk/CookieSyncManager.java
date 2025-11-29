package com.tencent.smtt.sdk;

import android.content.Context;
import java.lang.reflect.Field;

@Deprecated
/* loaded from: classes2.dex */
public class CookieSyncManager {

    /* renamed from: a */
    public static android.webkit.CookieSyncManager f10747a = null;

    /* renamed from: b */
    public static CookieSyncManager f10748b = null;

    /* renamed from: c */
    public static boolean f10749c = false;

    public CookieSyncManager(Context context) {
        C3777w a = C3777w.m11466a();
        if (a != null && a.m11463b()) {
            a.m11461c().m11443b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_createInstance", new Class[]{Context.class}, context);
            f10749c = true;
        }
    }

    public static synchronized CookieSyncManager createInstance(Context context) {
        CookieSyncManager cookieSyncManager;
        synchronized (CookieSyncManager.class) {
            f10747a = android.webkit.CookieSyncManager.createInstance(context);
            if (f10748b == null || !f10749c) {
                f10748b = new CookieSyncManager(context.getApplicationContext());
            }
            cookieSyncManager = f10748b;
        }
        return cookieSyncManager;
    }

    public static synchronized CookieSyncManager getInstance() {
        CookieSyncManager cookieSyncManager;
        synchronized (CookieSyncManager.class) {
            if (f10748b != null) {
                cookieSyncManager = f10748b;
            } else {
                throw new IllegalStateException("CookieSyncManager::createInstance() needs to be called before CookieSyncManager::getInstance()");
            }
        }
        return cookieSyncManager;
    }

    public void startSync() {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            f10747a.startSync();
            try {
                Field declaredField = Class.forName("android.webkit.WebSyncManager").getDeclaredField("mSyncThread");
                declaredField.setAccessible(true);
                ((Thread) declaredField.get(f10747a)).setUncaughtExceptionHandler(new C3724g());
            } catch (Exception unused) {
            }
        } else {
            a.m11461c().m11443b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_startSync", new Class[0], new Object[0]);
        }
    }

    public void stopSync() {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            f10747a.stopSync();
        } else {
            a.m11461c().m11443b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_stopSync", new Class[0], new Object[0]);
        }
    }

    public void sync() {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            f10747a.sync();
        } else {
            a.m11461c().m11443b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_Sync", new Class[0], new Object[0]);
        }
    }
}
