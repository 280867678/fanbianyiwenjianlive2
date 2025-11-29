package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.utils.C13291i;
import com.tencent.smtt.utils.TbsLog;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes3.dex */
public class CookieManager {
    public static String LOGTAG = "CookieManager";

    /* renamed from: d */
    private static CookieManager f45784d;

    /* renamed from: a */
    CopyOnWriteArrayList<C13114b> f45785a;

    /* renamed from: b */
    String f45786b;

    /* renamed from: c */
    EnumC13113a f45787c = EnumC13113a.MODE_NONE;

    /* renamed from: e */
    private boolean f45788e = false;

    /* renamed from: f */
    private boolean f45789f = false;

    /* renamed from: com.tencent.smtt.sdk.CookieManager$a */
    /* loaded from: classes3.dex */
    public enum EnumC13113a {
        MODE_NONE,
        MODE_KEYS,
        MODE_ALL
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.sdk.CookieManager$b */
    /* loaded from: classes3.dex */
    public class C13114b {

        /* renamed from: a */
        int f45794a;

        /* renamed from: b */
        String f45795b;

        /* renamed from: c */
        String f45796c;

        /* renamed from: d */
        ValueCallback<Boolean> f45797d;

        C13114b() {
        }
    }

    private CookieManager() {
    }

    public static CookieManager getInstance() {
        if (f45784d == null) {
            synchronized (CookieManager.class) {
                if (f45784d == null) {
                    f45784d = new CookieManager();
                }
            }
        }
        return f45784d;
    }

    public static int getROMCookieDBVersion(Context context) {
        return context.getSharedPreferences("cookiedb_info", Build.VERSION.SDK_INT >= 11 ? 4 : 0).getInt("db_version", -1);
    }

    public static void setROMCookieDBVersion(Context context, int i) {
        SharedPreferences.Editor edit = context.getSharedPreferences("cookiedb_info", Build.VERSION.SDK_INT >= 11 ? 4 : 0).edit();
        edit.putInt("db_version", i);
        edit.commit();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m27260a() {
        this.f45789f = true;
        if (!(this.f45785a == null || this.f45785a.size() == 0)) {
            C13253w a = C13253w.m26727a();
            if (a == null || !a.m26724b()) {
                Iterator<C13114b> it2 = this.f45785a.iterator();
                while (it2.hasNext()) {
                    C13114b next = it2.next();
                    int i = next.f45794a;
                    if (i != 1) {
                        if (i == 2) {
                            android.webkit.CookieManager.getInstance().setCookie(next.f45795b, next.f45796c);
                        }
                    } else if (Build.VERSION.SDK_INT >= 21) {
                        C13291i.m26498a(android.webkit.CookieManager.getInstance(), "setCookie", new Class[]{String.class, String.class, ValueCallback.class}, next.f45795b, next.f45796c, next.f45797d);
                    }
                }
            } else {
                Iterator<C13114b> it3 = this.f45785a.iterator();
                while (it3.hasNext()) {
                    C13114b next2 = it3.next();
                    int i2 = next2.f45794a;
                    if (i2 == 1) {
                        setCookie(next2.f45795b, next2.f45796c, next2.f45797d);
                    } else if (i2 == 2) {
                        setCookie(next2.f45795b, next2.f45796c);
                    }
                }
            }
            this.f45785a.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public synchronized void m27259a(Context context, boolean z, boolean z2) {
        int i;
        int i2;
        if (this.f45787c != EnumC13113a.MODE_NONE && context != null && TbsExtensionFunctionManager.getInstance().canUseFunction(context, TbsExtensionFunctionManager.COOKIE_SWITCH_FILE_NAME) && !this.f45788e) {
            long currentTimeMillis = System.currentTimeMillis();
            long j = 0;
            String str = LOGTAG;
            TbsLog.m26595i(str, "compatiableCookieDatabaseIfNeed,isX5Inited:" + z + ",useX5:" + z2);
            if (!z && !QbSdk.getIsSysWebViewForcedByOuter() && !QbSdk.f45831a) {
                C13253w.m26727a().m26726a(context);
                return;
            }
            boolean z3 = false;
            if (QbSdk.getIsSysWebViewForcedByOuter() || QbSdk.f45831a) {
                z2 = false;
            }
            boolean canUseFunction = TbsExtensionFunctionManager.getInstance().canUseFunction(context, TbsExtensionFunctionManager.USEX5_FILE_NAME);
            String str2 = LOGTAG;
            TbsLog.m26595i(str2, "usex5 : mUseX5LastProcess->" + canUseFunction + ",useX5:" + z2);
            TbsExtensionFunctionManager.getInstance().setFunctionEnable(context, TbsExtensionFunctionManager.USEX5_FILE_NAME, z2);
            if (canUseFunction != z2) {
                TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(context).tbsLogInfo();
                if (TextUtils.isEmpty(this.f45786b)) {
                    tbsLogInfo.setErrorCode(701);
                    i2 = 0;
                    i = 0;
                } else if (C13217o.m26933a().m26879i(context) <= 0 || C13217o.m26933a().m26879i(context) >= 36001) {
                    if (canUseFunction) {
                        i2 = C13209j.m27001d(context);
                        if (i2 > 0) {
                            i = getROMCookieDBVersion(context);
                            if (i <= 0) {
                                z3 = true;
                            }
                        }
                        i = 0;
                    } else {
                        i2 = C13209j.m27001d(context);
                        if (i2 > 0) {
                            String d = C13217o.m26933a().m26893d(context, "cookies_database_version");
                            if (!TextUtils.isEmpty(d)) {
                                try {
                                    i = Integer.parseInt(d);
                                } catch (Exception unused) {
                                }
                            }
                        }
                        i = 0;
                    }
                    if (!z3 && (i2 <= 0 || i <= 0)) {
                        tbsLogInfo.setErrorCode(702);
                    } else if (i >= i2) {
                        tbsLogInfo.setErrorCode(703);
                    } else {
                        C13209j.m27006a(context, this.f45787c, this.f45786b, z3, z2);
                        tbsLogInfo.setErrorCode(TbsListener.ErrorCode.INFO_COOKIE_SWITCH_TRANSFER);
                        j = System.currentTimeMillis() - currentTimeMillis;
                    }
                } else {
                    return;
                }
                tbsLogInfo.setFailDetail("x5->sys:" + canUseFunction + " from:" + i2 + " to:" + i + ",timeused:" + j);
                TbsLogReport.getInstance(context).eventReport(TbsLogReport.EventType.TYPE_COOKIE_DB_SWITCH, tbsLogInfo);
            }
        }
    }

    public boolean acceptCookie() {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? android.webkit.CookieManager.getInstance().acceptCookie() : a.m26722c().m26694d();
    }

    public synchronized boolean acceptThirdPartyCookies(WebView webView) {
        C13253w a = C13253w.m26727a();
        if (a != null && a.m26724b()) {
            Object invokeStaticMethod = a.m26722c().m26704b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_acceptThirdPartyCookies", new Class[]{Object.class}, webView.getView());
            if (invokeStaticMethod == null) {
                return true;
            }
            return ((Boolean) invokeStaticMethod).booleanValue();
        } else if (Build.VERSION.SDK_INT < 21) {
            return true;
        } else {
            Object a2 = C13291i.m26498a(android.webkit.CookieManager.getInstance(), "acceptThirdPartyCookies", new Class[]{WebView.class}, webView.getView());
            if (a2 == null) {
                return false;
            }
            return ((Boolean) a2).booleanValue();
        }
    }

    public void flush() {
        C13253w a = C13253w.m26727a();
        if (a != null && a.m26724b()) {
            a.m26722c().m26704b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_flush", new Class[0], new Object[0]);
        } else if (Build.VERSION.SDK_INT >= 21) {
            C13291i.m26498a(android.webkit.CookieManager.getInstance(), "flush", new Class[0], new Object[0]);
        }
    }

    public String getCookie(String str) {
        C13253w a = C13253w.m26727a();
        if (a != null && a.m26724b()) {
            return a.m26722c().m26713a(str);
        }
        try {
            return android.webkit.CookieManager.getInstance().getCookie(str);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public boolean hasCookies() {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? android.webkit.CookieManager.getInstance().hasCookies() : a.m26722c().m26682h();
    }

    @Deprecated
    public void removeAllCookie() {
        CopyOnWriteArrayList<C13114b> copyOnWriteArrayList = this.f45785a;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            android.webkit.CookieManager.getInstance().removeAllCookie();
        } else {
            a.m26722c().m26691e();
        }
    }

    public void removeAllCookies(ValueCallback<Boolean> valueCallback) {
        CopyOnWriteArrayList<C13114b> copyOnWriteArrayList = this.f45785a;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
        C13253w a = C13253w.m26727a();
        if (a != null && a.m26724b()) {
            a.m26722c().m26704b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeAllCookies", new Class[]{ValueCallback.class}, valueCallback);
        } else if (Build.VERSION.SDK_INT >= 21) {
            C13291i.m26498a(android.webkit.CookieManager.getInstance(), "removeAllCookies", new Class[]{ValueCallback.class}, valueCallback);
        }
    }

    @Deprecated
    public void removeExpiredCookie() {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            android.webkit.CookieManager.getInstance().removeExpiredCookie();
        } else {
            a.m26722c().m26704b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeExpiredCookie", new Class[0], new Object[0]);
        }
    }

    @Deprecated
    public void removeSessionCookie() {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            android.webkit.CookieManager.getInstance().removeSessionCookie();
        } else {
            a.m26722c().m26704b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeSessionCookie", new Class[0], new Object[0]);
        }
    }

    public void removeSessionCookies(ValueCallback<Boolean> valueCallback) {
        C13253w a = C13253w.m26727a();
        if (a != null && a.m26724b()) {
            a.m26722c().m26704b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeSessionCookies", new Class[]{ValueCallback.class}, valueCallback);
        } else if (Build.VERSION.SDK_INT >= 21) {
            C13291i.m26498a(android.webkit.CookieManager.getInstance(), "removeSessionCookies", new Class[]{ValueCallback.class}, valueCallback);
        }
    }

    public synchronized void setAcceptCookie(boolean z) {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            android.webkit.CookieManager.getInstance().setAcceptCookie(z);
        } else {
            a.m26722c().m26704b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setAcceptCookie", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    public synchronized void setAcceptThirdPartyCookies(WebView webView, boolean z) {
        C13253w a = C13253w.m26727a();
        if (a != null && a.m26724b()) {
            a.m26722c().m26704b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setAcceptThirdPartyCookies", new Class[]{Object.class, Boolean.TYPE}, webView.getView(), Boolean.valueOf(z));
        } else if (Build.VERSION.SDK_INT >= 21) {
            C13291i.m26498a(android.webkit.CookieManager.getInstance(), "setAcceptThirdPartyCookies", new Class[]{WebView.class, Boolean.TYPE}, webView.getView(), Boolean.valueOf(z));
        }
    }

    public synchronized void setCookie(String str, String str2) {
        setCookie(str, str2, false);
    }

    public synchronized void setCookie(String str, String str2, ValueCallback<Boolean> valueCallback) {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            if (!C13253w.m26727a().m26721d()) {
                C13114b bVar = new C13114b();
                bVar.f45794a = 1;
                bVar.f45795b = str;
                bVar.f45796c = str2;
                bVar.f45797d = valueCallback;
                if (this.f45785a == null) {
                    this.f45785a = new CopyOnWriteArrayList<>();
                }
                this.f45785a.add(bVar);
            }
            if (this.f45789f) {
                if (Build.VERSION.SDK_INT >= 21) {
                    C13291i.m26498a(android.webkit.CookieManager.getInstance(), "setCookie", new Class[]{String.class, String.class, ValueCallback.class}, str, str2, valueCallback);
                }
            }
        } else {
            a.m26722c().m26704b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setCookie", new Class[]{String.class, String.class, ValueCallback.class}, str, str2, valueCallback);
        }
    }

    public synchronized void setCookie(String str, String str2, boolean z) {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            if (this.f45789f || z) {
                android.webkit.CookieManager.getInstance().setCookie(str, str2);
            }
            if (!C13253w.m26727a().m26721d()) {
                C13114b bVar = new C13114b();
                bVar.f45794a = 2;
                bVar.f45795b = str;
                bVar.f45796c = str2;
                bVar.f45797d = null;
                if (this.f45785a == null) {
                    this.f45785a = new CopyOnWriteArrayList<>();
                }
                this.f45785a.add(bVar);
            }
        } else {
            a.m26722c().m26704b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setCookie", new Class[]{String.class, String.class}, str, str2);
        }
    }

    public boolean setCookieCompatialbeMode(Context context, EnumC13113a aVar, String str, boolean z) {
        System.currentTimeMillis();
        if (context == null || !TbsExtensionFunctionManager.getInstance().canUseFunction(context, TbsExtensionFunctionManager.COOKIE_SWITCH_FILE_NAME)) {
            return false;
        }
        this.f45787c = aVar;
        if (str != null) {
            this.f45786b = str;
        }
        if (this.f45787c == EnumC13113a.MODE_NONE || !z || C13253w.m26727a().m26721d()) {
            return true;
        }
        C13253w.m26727a().m26726a(context);
        return true;
    }

    public void setCookies(Map<String, String[]> map) {
        C13253w a = C13253w.m26727a();
        if (!((a == null || !a.m26724b()) ? false : a.m26722c().m26707a(map))) {
            for (String str : map.keySet()) {
                for (String str2 : map.get(str)) {
                    setCookie(str, str2);
                }
            }
        }
    }
}
