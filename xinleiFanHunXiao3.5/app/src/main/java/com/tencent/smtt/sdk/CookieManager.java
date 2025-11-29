package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.utils.C8653i;
import com.tencent.smtt.utils.TbsLog;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes9.dex */
public class CookieManager {
    public static String LOGTAG = "CookieManager";

    /* renamed from: d */
    private static CookieManager f3327d;

    /* renamed from: a */
    CopyOnWriteArrayList<C8476b> f3328a;

    /* renamed from: b */
    String f3329b;

    /* renamed from: c */
    EnumC8475a f3330c = EnumC8475a.MODE_NONE;

    /* renamed from: e */
    private boolean f3331e = false;

    /* renamed from: f */
    private boolean f3332f = false;

    /* renamed from: com.tencent.smtt.sdk.CookieManager$a */
    /* loaded from: classes9.dex */
    public enum EnumC8475a {
        MODE_NONE,
        MODE_KEYS,
        MODE_ALL
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.sdk.CookieManager$b */
    /* loaded from: classes9.dex */
    public class C8476b {

        /* renamed from: a */
        int f3337a;

        /* renamed from: b */
        String f3338b;

        /* renamed from: c */
        String f3339c;

        /* renamed from: d */
        ValueCallback<Boolean> f3340d;

        C8476b() {
        }
    }

    private CookieManager() {
    }

    public static CookieManager getInstance() {
        if (f3327d == null) {
            synchronized (CookieManager.class) {
                if (f3327d == null) {
                    f3327d = new CookieManager();
                }
            }
        }
        return f3327d;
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
    public synchronized void m1059a() {
        this.f3332f = true;
        if (!(this.f3328a == null || this.f3328a.size() == 0)) {
            C8615w a = C8615w.m526a();
            if (a == null || !a.m523b()) {
                Iterator<C8476b> it2 = this.f3328a.iterator();
                while (it2.hasNext()) {
                    C8476b next = it2.next();
                    int i = next.f3337a;
                    if (i != 1) {
                        if (i == 2) {
                            android.webkit.CookieManager.getInstance().setCookie(next.f3338b, next.f3339c);
                        }
                    } else if (Build.VERSION.SDK_INT >= 21) {
                        C8653i.m297a(android.webkit.CookieManager.getInstance(), "setCookie", new Class[]{String.class, String.class, ValueCallback.class}, next.f3338b, next.f3339c, next.f3340d);
                    }
                }
            } else {
                Iterator<C8476b> it3 = this.f3328a.iterator();
                while (it3.hasNext()) {
                    C8476b next2 = it3.next();
                    int i2 = next2.f3337a;
                    if (i2 == 1) {
                        setCookie(next2.f3338b, next2.f3339c, next2.f3340d);
                    } else if (i2 == 2) {
                        setCookie(next2.f3338b, next2.f3339c);
                    }
                }
            }
            this.f3328a.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public synchronized void m1058a(Context context, boolean z, boolean z2) {
        int i;
        int i2;
        if (this.f3330c != EnumC8475a.MODE_NONE && context != null && TbsExtensionFunctionManager.getInstance().canUseFunction(context, TbsExtensionFunctionManager.COOKIE_SWITCH_FILE_NAME) && !this.f3331e) {
            long currentTimeMillis = System.currentTimeMillis();
            long j = 0;
            String str = LOGTAG;
            TbsLog.m394i(str, "compatiableCookieDatabaseIfNeed,isX5Inited:" + z + ",useX5:" + z2);
            if (!z && !QbSdk.getIsSysWebViewForcedByOuter() && !QbSdk.f3374a) {
                C8615w.m526a().m525a(context);
                return;
            }
            boolean z3 = false;
            if (QbSdk.getIsSysWebViewForcedByOuter() || QbSdk.f3374a) {
                z2 = false;
            }
            boolean canUseFunction = TbsExtensionFunctionManager.getInstance().canUseFunction(context, TbsExtensionFunctionManager.USEX5_FILE_NAME);
            String str2 = LOGTAG;
            TbsLog.m394i(str2, "usex5 : mUseX5LastProcess->" + canUseFunction + ",useX5:" + z2);
            TbsExtensionFunctionManager.getInstance().setFunctionEnable(context, TbsExtensionFunctionManager.USEX5_FILE_NAME, z2);
            if (canUseFunction != z2) {
                TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(context).tbsLogInfo();
                if (TextUtils.isEmpty(this.f3329b)) {
                    tbsLogInfo.setErrorCode(701);
                    i2 = 0;
                    i = 0;
                } else if (C8579o.m732a().m678i(context) <= 0 || C8579o.m732a().m678i(context) >= 36001) {
                    if (canUseFunction) {
                        i2 = C8571j.m800d(context);
                        if (i2 > 0) {
                            i = getROMCookieDBVersion(context);
                            if (i <= 0) {
                                z3 = true;
                            }
                        }
                        i = 0;
                    } else {
                        i2 = C8571j.m800d(context);
                        if (i2 > 0) {
                            String d = C8579o.m732a().m692d(context, "cookies_database_version");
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
                        C8571j.m805a(context, this.f3330c, this.f3329b, z3, z2);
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
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? android.webkit.CookieManager.getInstance().acceptCookie() : a.m521c().m493d();
    }

    public synchronized boolean acceptThirdPartyCookies(WebView webView) {
        C8615w a = C8615w.m526a();
        if (a != null && a.m523b()) {
            Object invokeStaticMethod = a.m521c().m503b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_acceptThirdPartyCookies", new Class[]{Object.class}, webView.getView());
            if (invokeStaticMethod == null) {
                return true;
            }
            return ((Boolean) invokeStaticMethod).booleanValue();
        } else if (Build.VERSION.SDK_INT < 21) {
            return true;
        } else {
            Object a2 = C8653i.m297a(android.webkit.CookieManager.getInstance(), "acceptThirdPartyCookies", new Class[]{WebView.class}, webView.getView());
            if (a2 == null) {
                return false;
            }
            return ((Boolean) a2).booleanValue();
        }
    }

    public void flush() {
        C8615w a = C8615w.m526a();
        if (a != null && a.m523b()) {
            a.m521c().m503b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_flush", new Class[0], new Object[0]);
        } else if (Build.VERSION.SDK_INT >= 21) {
            C8653i.m297a(android.webkit.CookieManager.getInstance(), "flush", new Class[0], new Object[0]);
        }
    }

    public String getCookie(String str) {
        C8615w a = C8615w.m526a();
        if (a != null && a.m523b()) {
            return a.m521c().m512a(str);
        }
        try {
            return android.webkit.CookieManager.getInstance().getCookie(str);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public boolean hasCookies() {
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? android.webkit.CookieManager.getInstance().hasCookies() : a.m521c().m481h();
    }

    @Deprecated
    public void removeAllCookie() {
        CopyOnWriteArrayList<C8476b> copyOnWriteArrayList = this.f3328a;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            android.webkit.CookieManager.getInstance().removeAllCookie();
        } else {
            a.m521c().m490e();
        }
    }

    public void removeAllCookies(ValueCallback<Boolean> valueCallback) {
        CopyOnWriteArrayList<C8476b> copyOnWriteArrayList = this.f3328a;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
        C8615w a = C8615w.m526a();
        if (a != null && a.m523b()) {
            a.m521c().m503b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeAllCookies", new Class[]{ValueCallback.class}, valueCallback);
        } else if (Build.VERSION.SDK_INT >= 21) {
            C8653i.m297a(android.webkit.CookieManager.getInstance(), "removeAllCookies", new Class[]{ValueCallback.class}, valueCallback);
        }
    }

    @Deprecated
    public void removeExpiredCookie() {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            android.webkit.CookieManager.getInstance().removeExpiredCookie();
        } else {
            a.m521c().m503b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeExpiredCookie", new Class[0], new Object[0]);
        }
    }

    @Deprecated
    public void removeSessionCookie() {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            android.webkit.CookieManager.getInstance().removeSessionCookie();
        } else {
            a.m521c().m503b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeSessionCookie", new Class[0], new Object[0]);
        }
    }

    public void removeSessionCookies(ValueCallback<Boolean> valueCallback) {
        C8615w a = C8615w.m526a();
        if (a != null && a.m523b()) {
            a.m521c().m503b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeSessionCookies", new Class[]{ValueCallback.class}, valueCallback);
        } else if (Build.VERSION.SDK_INT >= 21) {
            C8653i.m297a(android.webkit.CookieManager.getInstance(), "removeSessionCookies", new Class[]{ValueCallback.class}, valueCallback);
        }
    }

    public synchronized void setAcceptCookie(boolean z) {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            android.webkit.CookieManager.getInstance().setAcceptCookie(z);
        } else {
            a.m521c().m503b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setAcceptCookie", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    public synchronized void setAcceptThirdPartyCookies(WebView webView, boolean z) {
        C8615w a = C8615w.m526a();
        if (a != null && a.m523b()) {
            a.m521c().m503b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setAcceptThirdPartyCookies", new Class[]{Object.class, Boolean.TYPE}, webView.getView(), Boolean.valueOf(z));
        } else if (Build.VERSION.SDK_INT >= 21) {
            C8653i.m297a(android.webkit.CookieManager.getInstance(), "setAcceptThirdPartyCookies", new Class[]{WebView.class, Boolean.TYPE}, webView.getView(), Boolean.valueOf(z));
        }
    }

    public synchronized void setCookie(String str, String str2) {
        setCookie(str, str2, false);
    }

    public synchronized void setCookie(String str, String str2, ValueCallback<Boolean> valueCallback) {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            if (!C8615w.m526a().m520d()) {
                C8476b bVar = new C8476b();
                bVar.f3337a = 1;
                bVar.f3338b = str;
                bVar.f3339c = str2;
                bVar.f3340d = valueCallback;
                if (this.f3328a == null) {
                    this.f3328a = new CopyOnWriteArrayList<>();
                }
                this.f3328a.add(bVar);
            }
            if (this.f3332f) {
                if (Build.VERSION.SDK_INT >= 21) {
                    C8653i.m297a(android.webkit.CookieManager.getInstance(), "setCookie", new Class[]{String.class, String.class, ValueCallback.class}, str, str2, valueCallback);
                }
            }
        } else {
            a.m521c().m503b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setCookie", new Class[]{String.class, String.class, ValueCallback.class}, str, str2, valueCallback);
        }
    }

    public synchronized void setCookie(String str, String str2, boolean z) {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            if (this.f3332f || z) {
                android.webkit.CookieManager.getInstance().setCookie(str, str2);
            }
            if (!C8615w.m526a().m520d()) {
                C8476b bVar = new C8476b();
                bVar.f3337a = 2;
                bVar.f3338b = str;
                bVar.f3339c = str2;
                bVar.f3340d = null;
                if (this.f3328a == null) {
                    this.f3328a = new CopyOnWriteArrayList<>();
                }
                this.f3328a.add(bVar);
            }
        } else {
            a.m521c().m503b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setCookie", new Class[]{String.class, String.class}, str, str2);
        }
    }

    public boolean setCookieCompatialbeMode(Context context, EnumC8475a aVar, String str, boolean z) {
        System.currentTimeMillis();
        if (context == null || !TbsExtensionFunctionManager.getInstance().canUseFunction(context, TbsExtensionFunctionManager.COOKIE_SWITCH_FILE_NAME)) {
            return false;
        }
        this.f3330c = aVar;
        if (str != null) {
            this.f3329b = str;
        }
        if (this.f3330c == EnumC8475a.MODE_NONE || !z || C8615w.m526a().m520d()) {
            return true;
        }
        C8615w.m526a().m525a(context);
        return true;
    }

    public void setCookies(Map<String, String[]> map) {
        C8615w a = C8615w.m526a();
        if (!((a == null || !a.m523b()) ? false : a.m521c().m506a(map))) {
            for (String str : map.keySet()) {
                for (String str2 : map.get(str)) {
                    setCookie(str, str2);
                }
            }
        }
    }
}
