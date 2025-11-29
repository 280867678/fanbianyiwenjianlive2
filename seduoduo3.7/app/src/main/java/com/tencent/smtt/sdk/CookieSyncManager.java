package com.tencent.smtt.sdk;

import android.content.Context;
import java.lang.reflect.Field;

/* loaded from: classes2.dex */
public class CookieSyncManager {

    /* renamed from: a */
    public static android.webkit.CookieSyncManager f33162a;

    /* renamed from: b */
    public static CookieSyncManager f33163b;

    /* renamed from: c */
    public static boolean f33164c;

    public CookieSyncManager(Context context) {
        C4851u a = C4851u.m7803a();
        if (a != null && a.m7800b()) {
            a.m7798c().m7721b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_createInstance", new Class[]{Context.class}, context);
            f33164c = true;
        }
    }

    public static synchronized CookieSyncManager createInstance(Context context) {
        CookieSyncManager cookieSyncManager;
        synchronized (CookieSyncManager.class) {
            f33162a = android.webkit.CookieSyncManager.createInstance(context);
            if (f33163b == null || !f33164c) {
                f33163b = new CookieSyncManager(context.getApplicationContext());
            }
            cookieSyncManager = f33163b;
        }
        return cookieSyncManager;
    }

    public static synchronized CookieSyncManager getInstance() {
        CookieSyncManager cookieSyncManager;
        synchronized (CookieSyncManager.class) {
            if (f33163b != null) {
                cookieSyncManager = f33163b;
            } else {
                throw new IllegalStateException("CookieSyncManager::createInstance() needs to be called before CookieSyncManager::getInstance()");
            }
        }
        return cookieSyncManager;
    }

    public void startSync() {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            f33162a.startSync();
            try {
                Field declaredField = Class.forName("android.webkit.WebSyncManager").getDeclaredField("mSyncThread");
                declaredField.setAccessible(true);
                ((Thread) declaredField.get(f33162a)).setUncaughtExceptionHandler(new C4811e());
            } catch (Exception unused) {
            }
        } else {
            a.m7798c().m7721b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_startSync", new Class[0], new Object[0]);
        }
    }

    public void stopSync() {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            f33162a.stopSync();
        } else {
            a.m7798c().m7721b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_stopSync", new Class[0], new Object[0]);
        }
    }

    public void sync() {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            f33162a.sync();
        } else {
            a.m7798c().m7721b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_Sync", new Class[0], new Object[0]);
        }
    }
}
