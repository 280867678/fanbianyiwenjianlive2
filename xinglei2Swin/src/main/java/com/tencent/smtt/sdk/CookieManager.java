package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.SharedPreferences.Editor;
import android.os.Build.VERSION;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.tencent.smtt.utils.i;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

public class CookieManager {
    public static String LOGTAG = "CookieManager";
    private static CookieManager d;
    CopyOnWriteArrayList<b> a;
    String b;
    a c = a.MODE_NONE;
    private boolean e = false;
    private boolean f = false;

    public enum a {
        MODE_NONE,
        MODE_KEYS,
        MODE_ALL
    }

    class b {
        int a;
        String b;
        String c;
        ValueCallback<Boolean> d;
        final /* synthetic */ CookieManager e;

        b(CookieManager cookieManager) {
            this.e = cookieManager;
        }
    }

    private CookieManager() {
    }

    public static CookieManager getInstance() {
        if (d == null) {
            synchronized (CookieManager.class) {
                if (d == null) {
                    d = new CookieManager();
                }
            }
        }
        return d;
    }

    public static int getROMCookieDBVersion(Context context) {
        return context.getSharedPreferences("cookiedb_info", VERSION.SDK_INT >= 11 ? 4 : 0).getInt("db_version", -1);
    }

    public static void setROMCookieDBVersion(Context context, int i) {
        Editor edit = context.getSharedPreferences("cookiedb_info", VERSION.SDK_INT >= 11 ? 4 : 0).edit();
        edit.putInt("db_version", i);
        edit.commit();
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    synchronized void a() {
        /*
        r10 = this;
        monitor-enter(r10);
        r0 = 1;
        r10.f = r0;	 Catch:{ all -> 0x00a6 }
        r1 = r10.a;	 Catch:{ all -> 0x00a6 }
        if (r1 == 0) goto L_0x00a4;
    L_0x0008:
        r1 = r10.a;	 Catch:{ all -> 0x00a6 }
        r1 = r1.size();	 Catch:{ all -> 0x00a6 }
        if (r1 != 0) goto L_0x0012;
    L_0x0010:
        goto L_0x00a4;
    L_0x0012:
        r1 = com.tencent.smtt.sdk.w.a();	 Catch:{ all -> 0x00a6 }
        r2 = 2;
        if (r1 == 0) goto L_0x004a;
    L_0x0019:
        r1 = r1.b();	 Catch:{ all -> 0x00a6 }
        if (r1 == 0) goto L_0x004a;
    L_0x001f:
        r1 = r10.a;	 Catch:{ all -> 0x00a6 }
        r1 = r1.iterator();	 Catch:{ all -> 0x00a6 }
    L_0x0025:
        r3 = r1.hasNext();	 Catch:{ all -> 0x00a6 }
        if (r3 == 0) goto L_0x009d;
    L_0x002b:
        r3 = r1.next();	 Catch:{ all -> 0x00a6 }
        r3 = (com.tencent.smtt.sdk.CookieManager.b) r3;	 Catch:{ all -> 0x00a6 }
        r4 = r3.a;	 Catch:{ all -> 0x00a6 }
        if (r4 == r0) goto L_0x0040;
    L_0x0035:
        if (r4 == r2) goto L_0x0038;
    L_0x0037:
        goto L_0x0025;
    L_0x0038:
        r4 = r3.b;	 Catch:{ all -> 0x00a6 }
        r3 = r3.c;	 Catch:{ all -> 0x00a6 }
        r10.setCookie(r4, r3);	 Catch:{ all -> 0x00a6 }
        goto L_0x0025;
    L_0x0040:
        r4 = r3.b;	 Catch:{ all -> 0x00a6 }
        r5 = r3.c;	 Catch:{ all -> 0x00a6 }
        r3 = r3.d;	 Catch:{ all -> 0x00a6 }
        r10.setCookie(r4, r5, r3);	 Catch:{ all -> 0x00a6 }
        goto L_0x0025;
    L_0x004a:
        r1 = r10.a;	 Catch:{ all -> 0x00a6 }
        r1 = r1.iterator();	 Catch:{ all -> 0x00a6 }
    L_0x0050:
        r3 = r1.hasNext();	 Catch:{ all -> 0x00a6 }
        if (r3 == 0) goto L_0x009d;
    L_0x0056:
        r3 = r1.next();	 Catch:{ all -> 0x00a6 }
        r3 = (com.tencent.smtt.sdk.CookieManager.b) r3;	 Catch:{ all -> 0x00a6 }
        r4 = r3.a;	 Catch:{ all -> 0x00a6 }
        if (r4 == r0) goto L_0x006f;
    L_0x0060:
        if (r4 == r2) goto L_0x0063;
    L_0x0062:
        goto L_0x0050;
    L_0x0063:
        r4 = android.webkit.CookieManager.getInstance();	 Catch:{ all -> 0x00a6 }
        r5 = r3.b;	 Catch:{ all -> 0x00a6 }
        r3 = r3.c;	 Catch:{ all -> 0x00a6 }
        r4.setCookie(r5, r3);	 Catch:{ all -> 0x00a6 }
        goto L_0x0050;
    L_0x006f:
        r4 = android.os.Build.VERSION.SDK_INT;	 Catch:{ all -> 0x00a6 }
        r5 = 21;
        if (r4 < r5) goto L_0x0050;
    L_0x0075:
        r4 = android.webkit.CookieManager.getInstance();	 Catch:{ all -> 0x00a6 }
        r5 = "setCookie";
        r6 = 3;
        r7 = new java.lang.Class[r6];	 Catch:{ all -> 0x00a6 }
        r8 = java.lang.String.class;
        r9 = 0;
        r7[r9] = r8;	 Catch:{ all -> 0x00a6 }
        r8 = java.lang.String.class;
        r7[r0] = r8;	 Catch:{ all -> 0x00a6 }
        r8 = android.webkit.ValueCallback.class;
        r7[r2] = r8;	 Catch:{ all -> 0x00a6 }
        r6 = new java.lang.Object[r6];	 Catch:{ all -> 0x00a6 }
        r8 = r3.b;	 Catch:{ all -> 0x00a6 }
        r6[r9] = r8;	 Catch:{ all -> 0x00a6 }
        r8 = r3.c;	 Catch:{ all -> 0x00a6 }
        r6[r0] = r8;	 Catch:{ all -> 0x00a6 }
        r3 = r3.d;	 Catch:{ all -> 0x00a6 }
        r6[r2] = r3;	 Catch:{ all -> 0x00a6 }
        com.tencent.smtt.utils.i.a(r4, r5, r7, r6);	 Catch:{ all -> 0x00a6 }
        goto L_0x0050;
    L_0x009d:
        r0 = r10.a;	 Catch:{ all -> 0x00a6 }
        r0.clear();	 Catch:{ all -> 0x00a6 }
        monitor-exit(r10);
        return;
    L_0x00a4:
        monitor-exit(r10);
        return;
    L_0x00a6:
        r0 = move-exception;
        monitor-exit(r10);
        goto L_0x00aa;
    L_0x00a9:
        throw r0;
    L_0x00aa:
        goto L_0x00a9;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.CookieManager.a():void");
    }

    protected synchronized void a(android.content.Context r10, boolean r11, boolean r12) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        monitor-enter(r9);
        r0 = r9.c;	 Catch:{ all -> 0x0151 }
        r1 = com.tencent.smtt.sdk.CookieManager.a.MODE_NONE;	 Catch:{ all -> 0x0151 }
        if (r0 == r1) goto L_0x014f;	 Catch:{ all -> 0x0151 }
    L_0x0007:
        if (r10 == 0) goto L_0x014f;	 Catch:{ all -> 0x0151 }
    L_0x0009:
        r0 = com.tencent.smtt.sdk.TbsExtensionFunctionManager.getInstance();	 Catch:{ all -> 0x0151 }
        r1 = "cookie_switch.txt";	 Catch:{ all -> 0x0151 }
        r0 = r0.canUseFunction(r10, r1);	 Catch:{ all -> 0x0151 }
        if (r0 == 0) goto L_0x014f;	 Catch:{ all -> 0x0151 }
    L_0x0015:
        r0 = r9.e;	 Catch:{ all -> 0x0151 }
        if (r0 == 0) goto L_0x001b;	 Catch:{ all -> 0x0151 }
    L_0x0019:
        goto L_0x014f;	 Catch:{ all -> 0x0151 }
    L_0x001b:
        r0 = java.lang.System.currentTimeMillis();	 Catch:{ all -> 0x0151 }
        r2 = 0;	 Catch:{ all -> 0x0151 }
        r4 = LOGTAG;	 Catch:{ all -> 0x0151 }
        r5 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0151 }
        r5.<init>();	 Catch:{ all -> 0x0151 }
        r6 = "compatiableCookieDatabaseIfNeed,isX5Inited:";	 Catch:{ all -> 0x0151 }
        r5.append(r6);	 Catch:{ all -> 0x0151 }
        r5.append(r11);	 Catch:{ all -> 0x0151 }
        r6 = ",useX5:";	 Catch:{ all -> 0x0151 }
        r5.append(r6);	 Catch:{ all -> 0x0151 }
        r5.append(r12);	 Catch:{ all -> 0x0151 }
        r5 = r5.toString();	 Catch:{ all -> 0x0151 }
        com.tencent.smtt.utils.TbsLog.i(r4, r5);	 Catch:{ all -> 0x0151 }
        if (r11 != 0) goto L_0x0055;	 Catch:{ all -> 0x0151 }
    L_0x0041:
        r11 = com.tencent.smtt.sdk.QbSdk.getIsSysWebViewForcedByOuter();	 Catch:{ all -> 0x0151 }
        if (r11 != 0) goto L_0x0055;	 Catch:{ all -> 0x0151 }
    L_0x0047:
        r11 = com.tencent.smtt.sdk.QbSdk.a;	 Catch:{ all -> 0x0151 }
        if (r11 == 0) goto L_0x004c;	 Catch:{ all -> 0x0151 }
    L_0x004b:
        goto L_0x0055;	 Catch:{ all -> 0x0151 }
    L_0x004c:
        r11 = com.tencent.smtt.sdk.w.a();	 Catch:{ all -> 0x0151 }
        r11.a(r10);	 Catch:{ all -> 0x0151 }
        monitor-exit(r9);
        return;
    L_0x0055:
        r11 = com.tencent.smtt.sdk.QbSdk.getIsSysWebViewForcedByOuter();	 Catch:{ all -> 0x0151 }
        r4 = 0;	 Catch:{ all -> 0x0151 }
        if (r11 != 0) goto L_0x0060;	 Catch:{ all -> 0x0151 }
    L_0x005c:
        r11 = com.tencent.smtt.sdk.QbSdk.a;	 Catch:{ all -> 0x0151 }
        if (r11 == 0) goto L_0x0061;	 Catch:{ all -> 0x0151 }
    L_0x0060:
        r12 = 0;	 Catch:{ all -> 0x0151 }
    L_0x0061:
        r11 = com.tencent.smtt.sdk.TbsExtensionFunctionManager.getInstance();	 Catch:{ all -> 0x0151 }
        r5 = "usex5.txt";	 Catch:{ all -> 0x0151 }
        r11 = r11.canUseFunction(r10, r5);	 Catch:{ all -> 0x0151 }
        r5 = LOGTAG;	 Catch:{ all -> 0x0151 }
        r6 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0151 }
        r6.<init>();	 Catch:{ all -> 0x0151 }
        r7 = "usex5 : mUseX5LastProcess->";	 Catch:{ all -> 0x0151 }
        r6.append(r7);	 Catch:{ all -> 0x0151 }
        r6.append(r11);	 Catch:{ all -> 0x0151 }
        r7 = ",useX5:";	 Catch:{ all -> 0x0151 }
        r6.append(r7);	 Catch:{ all -> 0x0151 }
        r6.append(r12);	 Catch:{ all -> 0x0151 }
        r6 = r6.toString();	 Catch:{ all -> 0x0151 }
        com.tencent.smtt.utils.TbsLog.i(r5, r6);	 Catch:{ all -> 0x0151 }
        r5 = com.tencent.smtt.sdk.TbsExtensionFunctionManager.getInstance();	 Catch:{ all -> 0x0151 }
        r6 = "usex5.txt";	 Catch:{ all -> 0x0151 }
        r5.setFunctionEnable(r10, r6, r12);	 Catch:{ all -> 0x0151 }
        if (r11 != r12) goto L_0x0096;
    L_0x0094:
        monitor-exit(r9);
        return;
    L_0x0096:
        r5 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r10);	 Catch:{ all -> 0x0151 }
        r5 = r5.tbsLogInfo();	 Catch:{ all -> 0x0151 }
        r6 = r9.b;	 Catch:{ all -> 0x0151 }
        r6 = android.text.TextUtils.isEmpty(r6);	 Catch:{ all -> 0x0151 }
        if (r6 != 0) goto L_0x0111;	 Catch:{ all -> 0x0151 }
    L_0x00a6:
        r6 = com.tencent.smtt.sdk.o.a();	 Catch:{ all -> 0x0151 }
        r6 = r6.i(r10);	 Catch:{ all -> 0x0151 }
        if (r6 <= 0) goto L_0x00bf;	 Catch:{ all -> 0x0151 }
    L_0x00b0:
        r6 = com.tencent.smtt.sdk.o.a();	 Catch:{ all -> 0x0151 }
        r6 = r6.i(r10);	 Catch:{ all -> 0x0151 }
        r7 = 36001; // 0x8ca1 float:5.0448E-41 double:1.7787E-319;
        if (r6 >= r7) goto L_0x00bf;
    L_0x00bd:
        monitor-exit(r9);
        return;
    L_0x00bf:
        if (r11 == 0) goto L_0x00cf;
    L_0x00c1:
        r6 = com.tencent.smtt.sdk.j.d(r10);	 Catch:{ all -> 0x0151 }
        if (r6 <= 0) goto L_0x00ea;	 Catch:{ all -> 0x0151 }
    L_0x00c7:
        r7 = getROMCookieDBVersion(r10);	 Catch:{ all -> 0x0151 }
        if (r7 > 0) goto L_0x00eb;	 Catch:{ all -> 0x0151 }
    L_0x00cd:
        r4 = 1;	 Catch:{ all -> 0x0151 }
        goto L_0x00eb;	 Catch:{ all -> 0x0151 }
    L_0x00cf:
        r6 = com.tencent.smtt.sdk.j.d(r10);	 Catch:{ all -> 0x0151 }
        if (r6 <= 0) goto L_0x00ea;	 Catch:{ all -> 0x0151 }
    L_0x00d5:
        r7 = com.tencent.smtt.sdk.o.a();	 Catch:{ all -> 0x0151 }
        r8 = "cookies_database_version";	 Catch:{ all -> 0x0151 }
        r7 = r7.d(r10, r8);	 Catch:{ all -> 0x0151 }
        r8 = android.text.TextUtils.isEmpty(r7);	 Catch:{ all -> 0x0151 }
        if (r8 != 0) goto L_0x00ea;
    L_0x00e5:
        r7 = java.lang.Integer.parseInt(r7);	 Catch:{ Exception -> 0x00ea }
        goto L_0x00eb;
    L_0x00ea:
        r7 = 0;
    L_0x00eb:
        if (r4 != 0) goto L_0x00f7;
    L_0x00ed:
        if (r6 <= 0) goto L_0x00f1;
    L_0x00ef:
        if (r7 > 0) goto L_0x00f7;
    L_0x00f1:
        r12 = 702; // 0x2be float:9.84E-43 double:3.47E-321;
        r5.setErrorCode(r12);	 Catch:{ all -> 0x0151 }
        goto L_0x0118;	 Catch:{ all -> 0x0151 }
    L_0x00f7:
        if (r7 < r6) goto L_0x00ff;	 Catch:{ all -> 0x0151 }
    L_0x00f9:
        r12 = 703; // 0x2bf float:9.85E-43 double:3.473E-321;	 Catch:{ all -> 0x0151 }
        r5.setErrorCode(r12);	 Catch:{ all -> 0x0151 }
        goto L_0x0118;	 Catch:{ all -> 0x0151 }
    L_0x00ff:
        r2 = r9.c;	 Catch:{ all -> 0x0151 }
        r3 = r9.b;	 Catch:{ all -> 0x0151 }
        com.tencent.smtt.sdk.j.a(r10, r2, r3, r4, r12);	 Catch:{ all -> 0x0151 }
        r12 = 704; // 0x2c0 float:9.87E-43 double:3.48E-321;	 Catch:{ all -> 0x0151 }
        r5.setErrorCode(r12);	 Catch:{ all -> 0x0151 }
        r2 = java.lang.System.currentTimeMillis();	 Catch:{ all -> 0x0151 }
        r2 = r2 - r0;	 Catch:{ all -> 0x0151 }
        goto L_0x0118;	 Catch:{ all -> 0x0151 }
    L_0x0111:
        r12 = 701; // 0x2bd float:9.82E-43 double:3.463E-321;	 Catch:{ all -> 0x0151 }
        r5.setErrorCode(r12);	 Catch:{ all -> 0x0151 }
        r6 = 0;	 Catch:{ all -> 0x0151 }
        r7 = 0;	 Catch:{ all -> 0x0151 }
    L_0x0118:
        r12 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0151 }
        r12.<init>();	 Catch:{ all -> 0x0151 }
        r0 = "x5->sys:";	 Catch:{ all -> 0x0151 }
        r12.append(r0);	 Catch:{ all -> 0x0151 }
        r12.append(r11);	 Catch:{ all -> 0x0151 }
        r11 = " from:";	 Catch:{ all -> 0x0151 }
        r12.append(r11);	 Catch:{ all -> 0x0151 }
        r12.append(r6);	 Catch:{ all -> 0x0151 }
        r11 = " to:";	 Catch:{ all -> 0x0151 }
        r12.append(r11);	 Catch:{ all -> 0x0151 }
        r12.append(r7);	 Catch:{ all -> 0x0151 }
        r11 = ",timeused:";	 Catch:{ all -> 0x0151 }
        r12.append(r11);	 Catch:{ all -> 0x0151 }
        r12.append(r2);	 Catch:{ all -> 0x0151 }
        r11 = r12.toString();	 Catch:{ all -> 0x0151 }
        r5.setFailDetail(r11);	 Catch:{ all -> 0x0151 }
        r10 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r10);	 Catch:{ all -> 0x0151 }
        r11 = com.tencent.smtt.sdk.TbsLogReport.EventType.TYPE_COOKIE_DB_SWITCH;	 Catch:{ all -> 0x0151 }
        r10.eventReport(r11, r5);	 Catch:{ all -> 0x0151 }
        monitor-exit(r9);
        return;
    L_0x014f:
        monitor-exit(r9);
        return;
    L_0x0151:
        r10 = move-exception;
        monitor-exit(r9);
        throw r10;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.CookieManager.a(android.content.Context, boolean, boolean):void");
    }

    public boolean acceptCookie() {
        w a = w.a();
        return (a == null || !a.b()) ? android.webkit.CookieManager.getInstance().acceptCookie() : a.c().d();
    }

    public synchronized boolean acceptThirdPartyCookies(WebView webView) {
        w a = w.a();
        Object invokeStaticMethod;
        if (a != null && a.b()) {
            invokeStaticMethod = a.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_acceptThirdPartyCookies", new Class[]{Object.class}, webView.getView());
            if (invokeStaticMethod == null) {
                return true;
            }
            return ((Boolean) invokeStaticMethod).booleanValue();
        } else if (VERSION.SDK_INT < 21) {
            return true;
        } else {
            invokeStaticMethod = i.a(android.webkit.CookieManager.getInstance(), "acceptThirdPartyCookies", new Class[]{WebView.class}, webView.getView());
            if (invokeStaticMethod == null) {
                return false;
            }
            return ((Boolean) invokeStaticMethod).booleanValue();
        }
    }

    public void flush() {
        w a = w.a();
        if (a != null && a.b()) {
            a.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_flush", new Class[0], new Object[0]);
        } else if (VERSION.SDK_INT >= 21) {
            i.a(android.webkit.CookieManager.getInstance(), "flush", new Class[0], new Object[0]);
        }
    }

    public String getCookie(String str) {
        w a = w.a();
        if (a != null && a.b()) {
            return a.c().a(str);
        }
        String str2 = null;
        try {
            str2 = android.webkit.CookieManager.getInstance().getCookie(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return str2;
    }

    public boolean hasCookies() {
        w a = w.a();
        return (a == null || !a.b()) ? android.webkit.CookieManager.getInstance().hasCookies() : a.c().h();
    }

    @Deprecated
    public void removeAllCookie() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.a;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
        w a = w.a();
        if (a == null || !a.b()) {
            android.webkit.CookieManager.getInstance().removeAllCookie();
        } else {
            a.c().e();
        }
    }

    public void removeAllCookies(ValueCallback<Boolean> valueCallback) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.a;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
        w a = w.a();
        if (a != null && a.b()) {
            a.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeAllCookies", new Class[]{ValueCallback.class}, valueCallback);
        } else if (VERSION.SDK_INT >= 21) {
            i.a(android.webkit.CookieManager.getInstance(), "removeAllCookies", new Class[]{ValueCallback.class}, valueCallback);
        }
    }

    @Deprecated
    public void removeExpiredCookie() {
        w a = w.a();
        if (a == null || !a.b()) {
            android.webkit.CookieManager.getInstance().removeExpiredCookie();
            return;
        }
        a.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeExpiredCookie", new Class[0], new Object[0]);
    }

    @Deprecated
    public void removeSessionCookie() {
        w a = w.a();
        if (a == null || !a.b()) {
            android.webkit.CookieManager.getInstance().removeSessionCookie();
            return;
        }
        a.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeSessionCookie", new Class[0], new Object[0]);
    }

    public void removeSessionCookies(ValueCallback<Boolean> valueCallback) {
        w a = w.a();
        if (a != null && a.b()) {
            a.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeSessionCookies", new Class[]{ValueCallback.class}, valueCallback);
        } else if (VERSION.SDK_INT >= 21) {
            i.a(android.webkit.CookieManager.getInstance(), "removeSessionCookies", new Class[]{ValueCallback.class}, valueCallback);
        }
    }

    public synchronized void setAcceptCookie(boolean z) {
        w a = w.a();
        if (a == null || !a.b()) {
            try {
                android.webkit.CookieManager.getInstance().setAcceptCookie(z);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } else {
            a.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setAcceptCookie", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
        return;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void setAcceptThirdPartyCookies(com.tencent.smtt.sdk.WebView r9, boolean r10) {
        /*
        r8 = this;
        monitor-enter(r8);
        r0 = com.tencent.smtt.sdk.w.a();	 Catch:{ all -> 0x0063 }
        r1 = 1;
        r2 = 0;
        r3 = 2;
        if (r0 == 0) goto L_0x0038;
    L_0x000a:
        r4 = r0.b();	 Catch:{ all -> 0x0063 }
        if (r4 == 0) goto L_0x0038;
    L_0x0010:
        r0 = r0.c();	 Catch:{ all -> 0x0063 }
        r0 = r0.b();	 Catch:{ all -> 0x0063 }
        r4 = "com.tencent.tbs.tbsshell.WebCoreProxy";
        r5 = "cookieManager_setAcceptThirdPartyCookies";
        r6 = new java.lang.Class[r3];	 Catch:{ all -> 0x0063 }
        r7 = java.lang.Object.class;
        r6[r2] = r7;	 Catch:{ all -> 0x0063 }
        r7 = java.lang.Boolean.TYPE;	 Catch:{ all -> 0x0063 }
        r6[r1] = r7;	 Catch:{ all -> 0x0063 }
        r3 = new java.lang.Object[r3];	 Catch:{ all -> 0x0063 }
        r9 = r9.getView();	 Catch:{ all -> 0x0063 }
        r3[r2] = r9;	 Catch:{ all -> 0x0063 }
        r9 = java.lang.Boolean.valueOf(r10);	 Catch:{ all -> 0x0063 }
        r3[r1] = r9;	 Catch:{ all -> 0x0063 }
        r0.invokeStaticMethod(r4, r5, r6, r3);	 Catch:{ all -> 0x0063 }
        goto L_0x0061;
    L_0x0038:
        r0 = android.os.Build.VERSION.SDK_INT;	 Catch:{ all -> 0x0063 }
        r4 = 21;
        if (r0 >= r4) goto L_0x0040;
    L_0x003e:
        monitor-exit(r8);
        return;
    L_0x0040:
        r0 = android.webkit.CookieManager.getInstance();	 Catch:{ all -> 0x0063 }
        r4 = "setAcceptThirdPartyCookies";
        r5 = new java.lang.Class[r3];	 Catch:{ all -> 0x0063 }
        r6 = android.webkit.WebView.class;
        r5[r2] = r6;	 Catch:{ all -> 0x0063 }
        r6 = java.lang.Boolean.TYPE;	 Catch:{ all -> 0x0063 }
        r5[r1] = r6;	 Catch:{ all -> 0x0063 }
        r3 = new java.lang.Object[r3];	 Catch:{ all -> 0x0063 }
        r9 = r9.getView();	 Catch:{ all -> 0x0063 }
        r3[r2] = r9;	 Catch:{ all -> 0x0063 }
        r9 = java.lang.Boolean.valueOf(r10);	 Catch:{ all -> 0x0063 }
        r3[r1] = r9;	 Catch:{ all -> 0x0063 }
        com.tencent.smtt.utils.i.a(r0, r4, r5, r3);	 Catch:{ all -> 0x0063 }
    L_0x0061:
        monitor-exit(r8);
        return;
    L_0x0063:
        r9 = move-exception;
        monitor-exit(r8);
        throw r9;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.CookieManager.setAcceptThirdPartyCookies(com.tencent.smtt.sdk.WebView, boolean):void");
    }

    public synchronized void setCookie(String str, String str2) {
        setCookie(str, str2, false);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void setCookie(java.lang.String r10, java.lang.String r11, com.tencent.smtt.sdk.ValueCallback<java.lang.Boolean> r12) {
        /*
        r9 = this;
        monitor-enter(r9);
        r0 = com.tencent.smtt.sdk.w.a();	 Catch:{ all -> 0x008b }
        r1 = 2;
        r2 = 0;
        r3 = 3;
        r4 = 1;
        if (r0 == 0) goto L_0x0037;
    L_0x000b:
        r5 = r0.b();	 Catch:{ all -> 0x008b }
        if (r5 == 0) goto L_0x0037;
    L_0x0011:
        r0 = r0.c();	 Catch:{ all -> 0x008b }
        r0 = r0.b();	 Catch:{ all -> 0x008b }
        r5 = "com.tencent.tbs.tbsshell.WebCoreProxy";
        r6 = "cookieManager_setCookie";
        r7 = new java.lang.Class[r3];	 Catch:{ all -> 0x008b }
        r8 = java.lang.String.class;
        r7[r2] = r8;	 Catch:{ all -> 0x008b }
        r8 = java.lang.String.class;
        r7[r4] = r8;	 Catch:{ all -> 0x008b }
        r8 = android.webkit.ValueCallback.class;
        r7[r1] = r8;	 Catch:{ all -> 0x008b }
        r3 = new java.lang.Object[r3];	 Catch:{ all -> 0x008b }
        r3[r2] = r10;	 Catch:{ all -> 0x008b }
        r3[r4] = r11;	 Catch:{ all -> 0x008b }
        r3[r1] = r12;	 Catch:{ all -> 0x008b }
        r0.invokeStaticMethod(r5, r6, r7, r3);	 Catch:{ all -> 0x008b }
        goto L_0x0089;
    L_0x0037:
        r0 = com.tencent.smtt.sdk.w.a();	 Catch:{ all -> 0x008b }
        r0 = r0.d();	 Catch:{ all -> 0x008b }
        if (r0 != 0) goto L_0x005e;
    L_0x0041:
        r0 = new com.tencent.smtt.sdk.CookieManager$b;	 Catch:{ all -> 0x008b }
        r0.<init>(r9);	 Catch:{ all -> 0x008b }
        r0.a = r4;	 Catch:{ all -> 0x008b }
        r0.b = r10;	 Catch:{ all -> 0x008b }
        r0.c = r11;	 Catch:{ all -> 0x008b }
        r0.d = r12;	 Catch:{ all -> 0x008b }
        r5 = r9.a;	 Catch:{ all -> 0x008b }
        if (r5 != 0) goto L_0x0059;
    L_0x0052:
        r5 = new java.util.concurrent.CopyOnWriteArrayList;	 Catch:{ all -> 0x008b }
        r5.<init>();	 Catch:{ all -> 0x008b }
        r9.a = r5;	 Catch:{ all -> 0x008b }
    L_0x0059:
        r5 = r9.a;	 Catch:{ all -> 0x008b }
        r5.add(r0);	 Catch:{ all -> 0x008b }
    L_0x005e:
        r0 = r9.f;	 Catch:{ all -> 0x008b }
        if (r0 == 0) goto L_0x0089;
    L_0x0062:
        r0 = android.os.Build.VERSION.SDK_INT;	 Catch:{ all -> 0x008b }
        r5 = 21;
        if (r0 >= r5) goto L_0x006a;
    L_0x0068:
        monitor-exit(r9);
        return;
    L_0x006a:
        r0 = android.webkit.CookieManager.getInstance();	 Catch:{ all -> 0x008b }
        r5 = "setCookie";
        r6 = new java.lang.Class[r3];	 Catch:{ all -> 0x008b }
        r7 = java.lang.String.class;
        r6[r2] = r7;	 Catch:{ all -> 0x008b }
        r7 = java.lang.String.class;
        r6[r4] = r7;	 Catch:{ all -> 0x008b }
        r7 = android.webkit.ValueCallback.class;
        r6[r1] = r7;	 Catch:{ all -> 0x008b }
        r3 = new java.lang.Object[r3];	 Catch:{ all -> 0x008b }
        r3[r2] = r10;	 Catch:{ all -> 0x008b }
        r3[r4] = r11;	 Catch:{ all -> 0x008b }
        r3[r1] = r12;	 Catch:{ all -> 0x008b }
        com.tencent.smtt.utils.i.a(r0, r5, r6, r3);	 Catch:{ all -> 0x008b }
    L_0x0089:
        monitor-exit(r9);
        return;
    L_0x008b:
        r10 = move-exception;
        monitor-exit(r9);
        throw r10;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.CookieManager.setCookie(java.lang.String, java.lang.String, com.tencent.smtt.sdk.ValueCallback):void");
    }

    public synchronized void setCookie(String str, String str2, boolean z) {
        w a = w.a();
        if (a == null || !a.b()) {
            if (this.f || z) {
                android.webkit.CookieManager.getInstance().setCookie(str, str2);
            }
            if (!w.a().d()) {
                b bVar = new b(this);
                bVar.a = 2;
                bVar.b = str;
                bVar.c = str2;
                bVar.d = null;
                if (this.a == null) {
                    this.a = new CopyOnWriteArrayList();
                }
                this.a.add(bVar);
            }
        } else {
            a.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setCookie", new Class[]{String.class, String.class}, str, str2);
        }
    }

    public boolean setCookieCompatialbeMode(Context context, a aVar, String str, boolean z) {
        System.currentTimeMillis();
        if (context != null) {
            if (TbsExtensionFunctionManager.getInstance().canUseFunction(context, TbsExtensionFunctionManager.COOKIE_SWITCH_FILE_NAME)) {
                this.c = aVar;
                if (str != null) {
                    this.b = str;
                }
                if (!(this.c == a.MODE_NONE || !z || w.a().d())) {
                    w.a().a(context);
                }
                return true;
            }
        }
        return false;
    }

    public void setCookies(Map<String, String[]> map) {
        w a = w.a();
        boolean a2 = (a == null || !a.b()) ? false : a.c().a((Map) map);
        if (!a2) {
            for (String str : map.keySet()) {
                for (String cookie : (String[]) map.get(str)) {
                    setCookie(str, cookie);
                }
            }
        }
    }
}
