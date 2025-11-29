package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.utils.C4752i;
import com.tencent.smtt.utils.TbsLog;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

public class CookieManager {
    public static String LOGTAG = "CookieManager";

    /* renamed from: d */
    private static CookieManager f2077d;

    /* renamed from: a */
    CopyOnWriteArrayList<C4575b> f2078a;

    /* renamed from: b */
    String f2079b;

    /* renamed from: c */
    EnumC4574a f2080c = EnumC4574a.MODE_NONE;

    /* renamed from: e */
    private boolean f2081e = false;

    /* renamed from: f */
    private boolean f2082f = false;

    /* renamed from: com.tencent.smtt.sdk.CookieManager$a */
    public enum EnumC4574a {
        MODE_NONE,
        MODE_KEYS,
        MODE_ALL
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.sdk.CookieManager$b */
    public class C4575b {

        /* renamed from: a */
        int f2087a;

        /* renamed from: b */
        String f2088b;

        /* renamed from: c */
        String f2089c;

        /* renamed from: d */
        ValueCallback<Boolean> f2090d;

        C4575b() {
        }
    }

    private CookieManager() {
    }

    public static CookieManager getInstance() {
        if (f2077d == null) {
            synchronized (CookieManager.class) {
                if (f2077d == null) {
                    f2077d = new CookieManager();
                }
            }
        }
        return f2077d;
    }

    public static int getROMCookieDBVersion(Context context) {
        return context.getSharedPreferences("cookiedb_info", Build.VERSION.SDK_INT >= 11 ? 4 : 0).getInt("db_version", -1);
    }

    public static void setROMCookieDBVersion(Context context, int i) {
        SharedPreferences.Editor edit = context.getSharedPreferences("cookiedb_info", Build.VERSION.SDK_INT >= 11 ? 4 : 0).edit();
        edit.putInt("db_version", i);
        edit.commit();
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void mo51566a() {
        this.f2082f = true;
        if (this.f2078a != null) {
            if (this.f2078a.size() != 0) {
                C4714w a = C4714w.m2839a();
                if (a == null || !a.mo52500b()) {
                    Iterator<C4575b> it = this.f2078a.iterator();
                    while (it.hasNext()) {
                        C4575b next = it.next();
                        int i = next.f2087a;
                        if (i != 1) {
                            if (i == 2) {
                                android.webkit.CookieManager.getInstance().setCookie(next.f2088b, next.f2089c);
                            }
                        } else if (Build.VERSION.SDK_INT >= 21) {
                            C4752i.m3082a(android.webkit.CookieManager.getInstance(), "setCookie", new Class[]{String.class, String.class, ValueCallback.class}, next.f2088b, next.f2089c, next.f2090d);
                        }
                    }
                } else {
                    Iterator<C4575b> it2 = this.f2078a.iterator();
                    while (it2.hasNext()) {
                        C4575b next2 = it2.next();
                        int i2 = next2.f2087a;
                        if (i2 == 1) {
                            setCookie(next2.f2088b, next2.f2089c, next2.f2090d);
                        } else if (i2 == 2) {
                            setCookie(next2.f2088b, next2.f2089c);
                        }
                    }
                }
                this.f2078a.clear();
            }
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00f5 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0101  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0107  */
    /* renamed from: a */
    public synchronized void mo51567a(Context context, boolean z, boolean z2) {
        int i;
        int i2;
        if (!(this.f2080c == EnumC4574a.MODE_NONE || context == null || !TbsExtensionFunctionManager.getInstance().canUseFunction(context, TbsExtensionFunctionManager.COOKIE_SWITCH_FILE_NAME))) {
            if (!this.f2081e) {
                long currentTimeMillis = System.currentTimeMillis();
                long j = 0;
                String str = LOGTAG;
                TbsLog.m2975i(str, "compatiableCookieDatabaseIfNeed,isX5Inited:" + z + ",useX5:" + z2);
                if (!z && !QbSdk.getIsSysWebViewForcedByOuter()) {
                    if (!QbSdk.f2124a) {
                        C4714w.m2839a().mo52498a(context);
                        return;
                    }
                }
                boolean z3 = false;
                if (QbSdk.getIsSysWebViewForcedByOuter() || QbSdk.f2124a) {
                    z2 = false;
                }
                boolean canUseFunction = TbsExtensionFunctionManager.getInstance().canUseFunction(context, TbsExtensionFunctionManager.USEX5_FILE_NAME);
                String str2 = LOGTAG;
                TbsLog.m2975i(str2, "usex5 : mUseX5LastProcess->" + canUseFunction + ",useX5:" + z2);
                TbsExtensionFunctionManager.getInstance().setFunctionEnable(context, TbsExtensionFunctionManager.USEX5_FILE_NAME, z2);
                if (canUseFunction != z2) {
                    TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(context).tbsLogInfo();
                    if (TextUtils.isEmpty(this.f2079b)) {
                        tbsLogInfo.setErrorCode(701);
                        i2 = 0;
                        i = 0;
                    } else if (C4678o.m2633a().mo52385i(context) <= 0 || C4678o.m2633a().mo52385i(context) >= 36001) {
                        if (canUseFunction) {
                            i2 = C4670j.m2565d(context);
                            if (i2 > 0) {
                                i = getROMCookieDBVersion(context);
                                if (i <= 0) {
                                    z3 = true;
                                }
                                if (z3 && (i2 <= 0 || i <= 0)) {
                                    tbsLogInfo.setErrorCode(702);
                                } else if (i >= i2) {
                                    tbsLogInfo.setErrorCode(703);
                                } else {
                                    C4670j.m2562a(context, this.f2080c, this.f2079b, z3, z2);
                                    tbsLogInfo.setErrorCode(TbsListener.ErrorCode.INFO_COOKIE_SWITCH_TRANSFER);
                                    j = System.currentTimeMillis() - currentTimeMillis;
                                }
                            }
                        } else {
                            i2 = C4670j.m2565d(context);
                            if (i2 > 0) {
                                String d = C4678o.m2633a().mo52376d(context, "cookies_database_version");
                                if (!TextUtils.isEmpty(d)) {
                                    try {
                                        i = Integer.parseInt(d);
                                    } catch (Exception unused) {
                                    }
                                    if (z3) {
                                    }
                                    if (i >= i2) {
                                    }
                                }
                            }
                        }
                        i = 0;
                        if (z3) {
                        }
                        if (i >= i2) {
                        }
                    } else {
                        return;
                    }
                    tbsLogInfo.setFailDetail("x5->sys:" + canUseFunction + " from:" + i2 + " to:" + i + ",timeused:" + j);
                    TbsLogReport.getInstance(context).eventReport(TbsLogReport.EventType.TYPE_COOKIE_DB_SWITCH, tbsLogInfo);
                }
            }
        }
    }

    public boolean acceptCookie() {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? android.webkit.CookieManager.getInstance().acceptCookie() : a.mo52501c().mo52530d();
    }

    public synchronized boolean acceptThirdPartyCookies(WebView webView) {
        C4714w a = C4714w.m2839a();
        if (a != null && a.mo52500b()) {
            Object invokeStaticMethod = a.mo52501c().mo52519b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_acceptThirdPartyCookies", new Class[]{Object.class}, webView.getView());
            if (invokeStaticMethod == null) {
                return true;
            }
            return ((Boolean) invokeStaticMethod).booleanValue();
        } else if (Build.VERSION.SDK_INT < 21) {
            return true;
        } else {
            Object a2 = C4752i.m3082a(android.webkit.CookieManager.getInstance(), "acceptThirdPartyCookies", new Class[]{WebView.class}, webView.getView());
            if (a2 == null) {
                return false;
            }
            return ((Boolean) a2).booleanValue();
        }
    }

    public void flush() {
        C4714w a = C4714w.m2839a();
        if (a != null && a.mo52500b()) {
            a.mo52501c().mo52519b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_flush", new Class[0], new Object[0]);
        } else if (Build.VERSION.SDK_INT >= 21) {
            C4752i.m3082a(android.webkit.CookieManager.getInstance(), "flush", new Class[0], new Object[0]);
        }
    }

    public String getCookie(String str) {
        C4714w a = C4714w.m2839a();
        if (a != null && a.mo52500b()) {
            return a.mo52501c().mo52506a(str);
        }
        try {
            return android.webkit.CookieManager.getInstance().getCookie(str);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public boolean hasCookies() {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? android.webkit.CookieManager.getInstance().hasCookies() : a.mo52501c().mo52543h();
    }

    @Deprecated
    public void removeAllCookie() {
        CopyOnWriteArrayList<C4575b> copyOnWriteArrayList = this.f2078a;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            android.webkit.CookieManager.getInstance().removeAllCookie();
        } else {
            a.mo52501c().mo52532e();
        }
    }

    public void removeAllCookies(ValueCallback<Boolean> valueCallback) {
        CopyOnWriteArrayList<C4575b> copyOnWriteArrayList = this.f2078a;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
        C4714w a = C4714w.m2839a();
        if (a != null && a.mo52500b()) {
            a.mo52501c().mo52519b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeAllCookies", new Class[]{ValueCallback.class}, valueCallback);
        } else if (Build.VERSION.SDK_INT >= 21) {
            C4752i.m3082a(android.webkit.CookieManager.getInstance(), "removeAllCookies", new Class[]{ValueCallback.class}, valueCallback);
        }
    }

    @Deprecated
    public void removeExpiredCookie() {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            android.webkit.CookieManager.getInstance().removeExpiredCookie();
        } else {
            a.mo52501c().mo52519b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeExpiredCookie", new Class[0], new Object[0]);
        }
    }

    @Deprecated
    public void removeSessionCookie() {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            android.webkit.CookieManager.getInstance().removeSessionCookie();
        } else {
            a.mo52501c().mo52519b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeSessionCookie", new Class[0], new Object[0]);
        }
    }

    public void removeSessionCookies(ValueCallback<Boolean> valueCallback) {
        C4714w a = C4714w.m2839a();
        if (a != null && a.mo52500b()) {
            a.mo52501c().mo52519b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeSessionCookies", new Class[]{ValueCallback.class}, valueCallback);
        } else if (Build.VERSION.SDK_INT >= 21) {
            C4752i.m3082a(android.webkit.CookieManager.getInstance(), "removeSessionCookies", new Class[]{ValueCallback.class}, valueCallback);
        }
    }

    public synchronized void setAcceptCookie(boolean z) {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            try {
                android.webkit.CookieManager.getInstance().setAcceptCookie(z);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } else {
            a.mo52501c().mo52519b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setAcceptCookie", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    public synchronized void setAcceptThirdPartyCookies(WebView webView, boolean z) {
        C4714w a = C4714w.m2839a();
        if (a != null && a.mo52500b()) {
            a.mo52501c().mo52519b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setAcceptThirdPartyCookies", new Class[]{Object.class, Boolean.TYPE}, webView.getView(), Boolean.valueOf(z));
        } else if (Build.VERSION.SDK_INT >= 21) {
            C4752i.m3082a(android.webkit.CookieManager.getInstance(), "setAcceptThirdPartyCookies", new Class[]{WebView.class, Boolean.TYPE}, webView.getView(), Boolean.valueOf(z));
        }
    }

    public synchronized void setCookie(String str, String str2) {
        setCookie(str, str2, false);
    }

    public synchronized void setCookie(String str, String str2, ValueCallback<Boolean> valueCallback) {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            if (!C4714w.m2839a().mo52502d()) {
                C4575b bVar = new C4575b();
                bVar.f2087a = 1;
                bVar.f2088b = str;
                bVar.f2089c = str2;
                bVar.f2090d = valueCallback;
                if (this.f2078a == null) {
                    this.f2078a = new CopyOnWriteArrayList<>();
                }
                this.f2078a.add(bVar);
            }
            if (this.f2082f) {
                if (Build.VERSION.SDK_INT >= 21) {
                    C4752i.m3082a(android.webkit.CookieManager.getInstance(), "setCookie", new Class[]{String.class, String.class, ValueCallback.class}, str, str2, valueCallback);
                }
            }
        } else {
            a.mo52501c().mo52519b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setCookie", new Class[]{String.class, String.class, ValueCallback.class}, str, str2, valueCallback);
        }
    }

    public synchronized void setCookie(String str, String str2, boolean z) {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            if (this.f2082f || z) {
                android.webkit.CookieManager.getInstance().setCookie(str, str2);
            }
            if (!C4714w.m2839a().mo52502d()) {
                C4575b bVar = new C4575b();
                bVar.f2087a = 2;
                bVar.f2088b = str;
                bVar.f2089c = str2;
                bVar.f2090d = null;
                if (this.f2078a == null) {
                    this.f2078a = new CopyOnWriteArrayList<>();
                }
                this.f2078a.add(bVar);
            }
        } else {
            a.mo52501c().mo52519b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setCookie", new Class[]{String.class, String.class}, str, str2);
        }
    }

    public boolean setCookieCompatialbeMode(Context context, EnumC4574a aVar, String str, boolean z) {
        System.currentTimeMillis();
        if (context == null || !TbsExtensionFunctionManager.getInstance().canUseFunction(context, TbsExtensionFunctionManager.COOKIE_SWITCH_FILE_NAME)) {
            return false;
        }
        this.f2080c = aVar;
        if (str != null) {
            this.f2079b = str;
        }
        if (this.f2080c == EnumC4574a.MODE_NONE || !z || C4714w.m2839a().mo52502d()) {
            return true;
        }
        C4714w.m2839a().mo52498a(context);
        return true;
    }

    public void setCookies(Map<String, String[]> map) {
        C4714w a = C4714w.m2839a();
        if (!((a == null || !a.mo52500b()) ? false : a.mo52501c().mo52516a(map))) {
            for (String str : map.keySet()) {
                for (String str2 : map.get(str)) {
                    setCookie(str, str2);
                }
            }
        }
    }
}
