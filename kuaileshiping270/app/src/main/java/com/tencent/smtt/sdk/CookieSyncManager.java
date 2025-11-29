package com.tencent.smtt.sdk;

import android.content.Context;
import java.lang.reflect.Field;

@Deprecated
/* loaded from: classes4.dex */
public class CookieSyncManager {

    /* renamed from: a */
    public static android.webkit.CookieSyncManager f1297a;

    /* renamed from: b */
    public static CookieSyncManager f1298b;

    /* renamed from: c */
    public static boolean f1299c;

    public CookieSyncManager(Context context) {
        C2661x a = C2661x.m354a();
        if (a != null && a.m351b()) {
            a.m349c().m331b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_createInstance", new Class[]{Context.class}, context);
            f1299c = true;
        }
    }

    public static synchronized CookieSyncManager createInstance(Context context) {
        CookieSyncManager cookieSyncManager;
        synchronized (CookieSyncManager.class) {
            f1297a = android.webkit.CookieSyncManager.createInstance(context);
            if (f1298b == null || !f1299c) {
                f1298b = new CookieSyncManager(context.getApplicationContext());
            }
            cookieSyncManager = f1298b;
        }
        return cookieSyncManager;
    }

    public static synchronized CookieSyncManager getInstance() {
        CookieSyncManager cookieSyncManager;
        synchronized (CookieSyncManager.class) {
            if (f1298b != null) {
                cookieSyncManager = f1298b;
            } else {
                throw new IllegalStateException("CookieSyncManager::createInstance() needs to be called before CookieSyncManager::getInstance()");
            }
        }
        return cookieSyncManager;
    }

    public void startSync() {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            f1297a.startSync();
            try {
                Field declaredField = Class.forName("android.webkit.WebSyncManager").getDeclaredField("mSyncThread");
                declaredField.setAccessible(true);
                ((Thread) declaredField.get(f1297a)).setUncaughtExceptionHandler(new C2609h());
            } catch (Exception unused) {
            }
        } else {
            a.m349c().m331b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_startSync", new Class[0], new Object[0]);
        }
    }

    public void stopSync() {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            f1297a.stopSync();
        } else {
            a.m349c().m331b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_stopSync", new Class[0], new Object[0]);
        }
    }

    public void sync() {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            f1297a.sync();
        } else {
            a.m349c().m331b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_Sync", new Class[0], new Object[0]);
        }
    }
}
