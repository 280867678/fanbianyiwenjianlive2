package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.utils.C3815i;
import com.tencent.smtt.utils.TbsLog;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public class CookieManager {
    public static String LOGTAG = "CookieManager";

    /* renamed from: d */
    public static CookieManager f10732d;

    /* renamed from: a */
    public CopyOnWriteArrayList<C3638b> f10733a;

    /* renamed from: b */
    public String f10734b;

    /* renamed from: c */
    public EnumC3637a f10735c = EnumC3637a.MODE_NONE;

    /* renamed from: e */
    public boolean f10736e = false;

    /* renamed from: f */
    public boolean f10737f = false;

    /* renamed from: com.tencent.smtt.sdk.CookieManager$a */
    /* loaded from: classes2.dex */
    public enum EnumC3637a {
        MODE_NONE,
        MODE_KEYS,
        MODE_ALL
    }

    /* renamed from: com.tencent.smtt.sdk.CookieManager$b */
    /* loaded from: classes2.dex */
    public class C3638b {

        /* renamed from: a */
        public int f10742a;

        /* renamed from: b */
        public String f10743b;

        /* renamed from: c */
        public String f10744c;

        /* renamed from: d */
        public ValueCallback<Boolean> f10745d;

        public C3638b() {
        }
    }

    public static CookieManager getInstance() {
        if (f10732d == null) {
            synchronized (CookieManager.class) {
                if (f10732d == null) {
                    f10732d = new CookieManager();
                }
            }
        }
        return f10732d;
    }

    public static int getROMCookieDBVersion(Context context) {
        return context.getSharedPreferences("cookiedb_info", Build.VERSION.SDK_INT >= 11 ? 4 : 0).getInt("db_version", -1);
    }

    public static void setROMCookieDBVersion(Context context, int i) {
        SharedPreferences.Editor edit = context.getSharedPreferences("cookiedb_info", Build.VERSION.SDK_INT >= 11 ? 4 : 0).edit();
        edit.putInt("db_version", i);
        edit.commit();
    }

    /* renamed from: a */
    public synchronized void m11999a() {
        this.f10737f = true;
        if (!(this.f10733a == null || this.f10733a.size() == 0)) {
            C3777w a = C3777w.m11466a();
            if (a == null || !a.m11463b()) {
                Iterator<C3638b> it = this.f10733a.iterator();
                while (it.hasNext()) {
                    C3638b next = it.next();
                    int i = next.f10742a;
                    if (i != 1) {
                        if (i == 2) {
                            android.webkit.CookieManager.getInstance().setCookie(next.f10743b, next.f10744c);
                        }
                    } else if (Build.VERSION.SDK_INT >= 21) {
                        C3815i.m11237a(android.webkit.CookieManager.getInstance(), "setCookie", new Class[]{String.class, String.class, ValueCallback.class}, next.f10743b, next.f10744c, next.f10745d);
                    }
                }
            } else {
                Iterator<C3638b> it2 = this.f10733a.iterator();
                while (it2.hasNext()) {
                    C3638b next2 = it2.next();
                    int i2 = next2.f10742a;
                    if (i2 == 1) {
                        setCookie(next2.f10743b, next2.f10744c, next2.f10745d);
                    } else if (i2 == 2) {
                        setCookie(next2.f10743b, next2.f10744c);
                    }
                }
            }
            this.f10733a.clear();
        }
    }

    /* renamed from: a */
    public synchronized void m11998a(Context context, boolean z, boolean z2) {
        int i;
        int i2;
        if (this.f10735c != EnumC3637a.MODE_NONE && context != null && TbsExtensionFunctionManager.getInstance().canUseFunction(context, TbsExtensionFunctionManager.COOKIE_SWITCH_FILE_NAME) && !this.f10736e) {
            long currentTimeMillis = System.currentTimeMillis();
            long j = 0;
            String str = LOGTAG;
            TbsLog.m11334i(str, "compatiableCookieDatabaseIfNeed,isX5Inited:" + z + ",useX5:" + z2);
            if (!z && !QbSdk.getIsSysWebViewForcedByOuter() && !QbSdk.f10779a) {
                C3777w.m11466a().m11465a(context);
                return;
            }
            boolean z3 = false;
            if (QbSdk.getIsSysWebViewForcedByOuter() || QbSdk.f10779a) {
                z2 = false;
            }
            boolean canUseFunction = TbsExtensionFunctionManager.getInstance().canUseFunction(context, TbsExtensionFunctionManager.USEX5_FILE_NAME);
            String str2 = LOGTAG;
            TbsLog.m11334i(str2, "usex5 : mUseX5LastProcess->" + canUseFunction + ",useX5:" + z2);
            TbsExtensionFunctionManager.getInstance().setFunctionEnable(context, TbsExtensionFunctionManager.USEX5_FILE_NAME, z2);
            if (canUseFunction != z2) {
                TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(context).tbsLogInfo();
                if (TextUtils.isEmpty(this.f10734b)) {
                    tbsLogInfo.setErrorCode(701);
                    i2 = 0;
                    i = 0;
                } else if (C3741o.m11672a().m11618i(context) <= 0 || C3741o.m11672a().m11618i(context) >= 36001) {
                    if (canUseFunction) {
                        i2 = C3733j.m11740d(context);
                        if (i2 > 0) {
                            i = getROMCookieDBVersion(context);
                            if (i <= 0) {
                                z3 = true;
                            }
                        }
                        i = 0;
                    } else {
                        i2 = C3733j.m11740d(context);
                        if (i2 > 0) {
                            String d = C3741o.m11672a().m11632d(context, "cookies_database_version");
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
                        C3733j.m11745a(context, this.f10735c, this.f10734b, z3, z2);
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
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? android.webkit.CookieManager.getInstance().acceptCookie() : a.m11461c().m11433d();
    }

    public synchronized boolean acceptThirdPartyCookies(WebView webView) {
        C3777w a = C3777w.m11466a();
        if (a != null && a.m11463b()) {
            Object invokeStaticMethod = a.m11461c().m11443b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_acceptThirdPartyCookies", new Class[]{Object.class}, webView.getView());
            if (invokeStaticMethod == null) {
                return true;
            }
            return ((Boolean) invokeStaticMethod).booleanValue();
        } else if (Build.VERSION.SDK_INT < 21) {
            return true;
        } else {
            Object a2 = C3815i.m11237a(android.webkit.CookieManager.getInstance(), "acceptThirdPartyCookies", new Class[]{WebView.class}, webView.getView());
            if (a2 == null) {
                return false;
            }
            return ((Boolean) a2).booleanValue();
        }
    }

    public void flush() {
        C3777w a = C3777w.m11466a();
        if (a != null && a.m11463b()) {
            a.m11461c().m11443b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_flush", new Class[0], new Object[0]);
        } else if (Build.VERSION.SDK_INT >= 21) {
            C3815i.m11237a(android.webkit.CookieManager.getInstance(), "flush", new Class[0], new Object[0]);
        }
    }

    public String getCookie(String str) {
        C3777w a = C3777w.m11466a();
        if (a != null && a.m11463b()) {
            return a.m11461c().m11452a(str);
        }
        try {
            return android.webkit.CookieManager.getInstance().getCookie(str);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public boolean hasCookies() {
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? android.webkit.CookieManager.getInstance().hasCookies() : a.m11461c().m11421h();
    }

    @Deprecated
    public void removeAllCookie() {
        CopyOnWriteArrayList<C3638b> copyOnWriteArrayList = this.f10733a;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            android.webkit.CookieManager.getInstance().removeAllCookie();
        } else {
            a.m11461c().m11430e();
        }
    }

    public void removeAllCookies(ValueCallback<Boolean> valueCallback) {
        CopyOnWriteArrayList<C3638b> copyOnWriteArrayList = this.f10733a;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
        C3777w a = C3777w.m11466a();
        if (a != null && a.m11463b()) {
            a.m11461c().m11443b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeAllCookies", new Class[]{ValueCallback.class}, valueCallback);
        } else if (Build.VERSION.SDK_INT >= 21) {
            C3815i.m11237a(android.webkit.CookieManager.getInstance(), "removeAllCookies", new Class[]{ValueCallback.class}, valueCallback);
        }
    }

    @Deprecated
    public void removeExpiredCookie() {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            android.webkit.CookieManager.getInstance().removeExpiredCookie();
        } else {
            a.m11461c().m11443b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeExpiredCookie", new Class[0], new Object[0]);
        }
    }

    @Deprecated
    public void removeSessionCookie() {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            android.webkit.CookieManager.getInstance().removeSessionCookie();
        } else {
            a.m11461c().m11443b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeSessionCookie", new Class[0], new Object[0]);
        }
    }

    public void removeSessionCookies(ValueCallback<Boolean> valueCallback) {
        C3777w a = C3777w.m11466a();
        if (a != null && a.m11463b()) {
            a.m11461c().m11443b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeSessionCookies", new Class[]{ValueCallback.class}, valueCallback);
        } else if (Build.VERSION.SDK_INT >= 21) {
            C3815i.m11237a(android.webkit.CookieManager.getInstance(), "removeSessionCookies", new Class[]{ValueCallback.class}, valueCallback);
        }
    }

    public synchronized void setAcceptCookie(boolean z) {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            android.webkit.CookieManager.getInstance().setAcceptCookie(z);
        } else {
            a.m11461c().m11443b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setAcceptCookie", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    public synchronized void setAcceptThirdPartyCookies(WebView webView, boolean z) {
        C3777w a = C3777w.m11466a();
        if (a != null && a.m11463b()) {
            a.m11461c().m11443b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setAcceptThirdPartyCookies", new Class[]{Object.class, Boolean.TYPE}, webView.getView(), Boolean.valueOf(z));
        } else if (Build.VERSION.SDK_INT >= 21) {
            C3815i.m11237a(android.webkit.CookieManager.getInstance(), "setAcceptThirdPartyCookies", new Class[]{WebView.class, Boolean.TYPE}, webView.getView(), Boolean.valueOf(z));
        }
    }

    public synchronized void setCookie(String str, String str2) {
        setCookie(str, str2, false);
    }

    public synchronized void setCookie(String str, String str2, ValueCallback<Boolean> valueCallback) {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            if (!C3777w.m11466a().m11460d()) {
                C3638b bVar = new C3638b();
                bVar.f10742a = 1;
                bVar.f10743b = str;
                bVar.f10744c = str2;
                bVar.f10745d = valueCallback;
                if (this.f10733a == null) {
                    this.f10733a = new CopyOnWriteArrayList<>();
                }
                this.f10733a.add(bVar);
            }
            if (this.f10737f) {
                if (Build.VERSION.SDK_INT >= 21) {
                    C3815i.m11237a(android.webkit.CookieManager.getInstance(), "setCookie", new Class[]{String.class, String.class, ValueCallback.class}, str, str2, valueCallback);
                }
            }
        } else {
            a.m11461c().m11443b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setCookie", new Class[]{String.class, String.class, ValueCallback.class}, str, str2, valueCallback);
        }
    }

    public synchronized void setCookie(String str, String str2, boolean z) {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            if (this.f10737f || z) {
                android.webkit.CookieManager.getInstance().setCookie(str, str2);
            }
            if (!C3777w.m11466a().m11460d()) {
                C3638b bVar = new C3638b();
                bVar.f10742a = 2;
                bVar.f10743b = str;
                bVar.f10744c = str2;
                bVar.f10745d = null;
                if (this.f10733a == null) {
                    this.f10733a = new CopyOnWriteArrayList<>();
                }
                this.f10733a.add(bVar);
            }
        } else {
            a.m11461c().m11443b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setCookie", new Class[]{String.class, String.class}, str, str2);
        }
    }

    public boolean setCookieCompatialbeMode(Context context, EnumC3637a aVar, String str, boolean z) {
        System.currentTimeMillis();
        if (context == null || !TbsExtensionFunctionManager.getInstance().canUseFunction(context, TbsExtensionFunctionManager.COOKIE_SWITCH_FILE_NAME)) {
            return false;
        }
        this.f10735c = aVar;
        if (str != null) {
            this.f10734b = str;
        }
        if (this.f10735c == EnumC3637a.MODE_NONE || !z || C3777w.m11466a().m11460d()) {
            return true;
        }
        C3777w.m11466a().m11465a(context);
        return true;
    }

    public void setCookies(Map<String, String[]> map) {
        C3777w a = C3777w.m11466a();
        if (!((a == null || !a.m11463b()) ? false : a.m11461c().m11446a(map))) {
            for (String str : map.keySet()) {
                for (String str2 : map.get(str)) {
                    setCookie(str, str2);
                }
            }
        }
    }
}
