package com.tencent.smtt.sdk;

import android.content.Context;
import java.lang.reflect.Field;

@Deprecated
/* loaded from: classes9.dex */
public class CookieSyncManager {

    /* renamed from: a */
    private static android.webkit.CookieSyncManager f3342a = null;

    /* renamed from: b */
    private static CookieSyncManager f3343b = null;

    /* renamed from: c */
    private static boolean f3344c = false;

    private CookieSyncManager(Context context) {
        C8615w a = C8615w.m526a();
        if (a != null && a.m523b()) {
            a.m521c().m503b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_createInstance", new Class[]{Context.class}, context);
            f3344c = true;
        }
    }

    public static synchronized CookieSyncManager createInstance(Context context) {
        CookieSyncManager cookieSyncManager;
        synchronized (CookieSyncManager.class) {
            f3342a = android.webkit.CookieSyncManager.createInstance(context);
            if (f3343b == null || !f3344c) {
                f3343b = new CookieSyncManager(context.getApplicationContext());
            }
            cookieSyncManager = f3343b;
        }
        return cookieSyncManager;
    }

    public static synchronized CookieSyncManager getInstance() {
        CookieSyncManager cookieSyncManager;
        synchronized (CookieSyncManager.class) {
            if (f3343b != null) {
                cookieSyncManager = f3343b;
            } else {
                throw new IllegalStateException("CookieSyncManager::createInstance() needs to be called before CookieSyncManager::getInstance()");
            }
        }
        return cookieSyncManager;
    }

    public void startSync() {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            f3342a.startSync();
            try {
                Field declaredField = Class.forName("android.webkit.WebSyncManager").getDeclaredField("mSyncThread");
                declaredField.setAccessible(true);
                ((Thread) declaredField.get(f3342a)).setUncaughtExceptionHandler(new C8562g());
            } catch (Exception unused) {
            }
        } else {
            a.m521c().m503b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_startSync", new Class[0], new Object[0]);
        }
    }

    public void stopSync() {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            f3342a.stopSync();
        } else {
            a.m521c().m503b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_stopSync", new Class[0], new Object[0]);
        }
    }

    public void sync() {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            f3342a.sync();
        } else {
            a.m521c().m503b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_Sync", new Class[0], new Object[0]);
        }
    }
}
