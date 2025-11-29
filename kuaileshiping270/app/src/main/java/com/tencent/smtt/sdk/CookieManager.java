package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.utils.C2705i;
import com.tencent.smtt.utils.TbsLog;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes4.dex */
public class CookieManager {
    public static String LOGTAG = "CookieManager";

    /* renamed from: d */
    public static CookieManager f1282d;

    /* renamed from: a */
    public CopyOnWriteArrayList<C2520b> f1283a;

    /* renamed from: b */
    public String f1284b;

    /* renamed from: c */
    public EnumC2519a f1285c = EnumC2519a.MODE_NONE;

    /* renamed from: e */
    public boolean f1286e = false;

    /* renamed from: f */
    public boolean f1287f = false;

    /* renamed from: com.tencent.smtt.sdk.CookieManager$a */
    /* loaded from: classes4.dex */
    public enum EnumC2519a {
        MODE_NONE,
        MODE_KEYS,
        MODE_ALL
    }

    /* renamed from: com.tencent.smtt.sdk.CookieManager$b */
    /* loaded from: classes4.dex */
    public class C2520b {

        /* renamed from: a */
        public int f1292a;

        /* renamed from: b */
        public String f1293b;

        /* renamed from: c */
        public String f1294c;

        /* renamed from: d */
        public ValueCallback<Boolean> f1295d;

        public C2520b() {
        }
    }

    public static CookieManager getInstance() {
        if (f1282d == null) {
            synchronized (CookieManager.class) {
                if (f1282d == null) {
                    f1282d = new CookieManager();
                }
            }
        }
        return f1282d;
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
    public synchronized void m913a() {
        this.f1287f = true;
        if (!(this.f1283a == null || this.f1283a.size() == 0)) {
            C2661x a = C2661x.m354a();
            if (a == null || !a.m351b()) {
                Iterator<C2520b> it = this.f1283a.iterator();
                while (it.hasNext()) {
                    C2520b next = it.next();
                    int i = next.f1292a;
                    if (i != 1) {
                        if (i == 2) {
                            android.webkit.CookieManager.getInstance().setCookie(next.f1293b, next.f1294c);
                        }
                    } else if (Build.VERSION.SDK_INT >= 21) {
                        C2705i.m111a(android.webkit.CookieManager.getInstance(), "setCookie", new Class[]{String.class, String.class, ValueCallback.class}, next.f1293b, next.f1294c, next.f1295d);
                    }
                }
            } else {
                Iterator<C2520b> it2 = this.f1283a.iterator();
                while (it2.hasNext()) {
                    C2520b next2 = it2.next();
                    int i2 = next2.f1292a;
                    if (i2 == 1) {
                        setCookie(next2.f1293b, next2.f1294c, next2.f1295d);
                    } else if (i2 == 2) {
                        setCookie(next2.f1293b, next2.f1294c);
                    }
                }
            }
            this.f1283a.clear();
        }
    }

    /* renamed from: a */
    public synchronized void m912a(Context context, boolean z, boolean z2) {
        int i;
        int i2;
        if (this.f1285c != EnumC2519a.MODE_NONE && context != null && TbsExtensionFunctionManager.getInstance().canUseFunction(context, TbsExtensionFunctionManager.COOKIE_SWITCH_FILE_NAME) && !this.f1286e) {
            long currentTimeMillis = System.currentTimeMillis();
            long j = 0;
            String str = LOGTAG;
            TbsLog.m215i(str, "compatiableCookieDatabaseIfNeed,isX5Inited:" + z + ",useX5:" + z2);
            if (!z && !QbSdk.getIsSysWebViewForcedByOuter() && !QbSdk.f1334a) {
                C2661x.m354a().m353a(context);
                return;
            }
            int i3 = 0;
            r4 = false;
            r4 = false;
            boolean z3 = false;
            if (QbSdk.getIsSysWebViewForcedByOuter() || QbSdk.f1334a) {
                z2 = false;
            }
            boolean canUseFunction = TbsExtensionFunctionManager.getInstance().canUseFunction(context, TbsExtensionFunctionManager.USEX5_FILE_NAME);
            String str2 = LOGTAG;
            TbsLog.m215i(str2, "usex5 : mUseX5LastProcess->" + canUseFunction + ",useX5:" + z2);
            TbsExtensionFunctionManager.getInstance().setFunctionEnable(context, TbsExtensionFunctionManager.USEX5_FILE_NAME, z2);
            if (canUseFunction != z2) {
                TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(context).tbsLogInfo();
                if (TextUtils.isEmpty(this.f1284b)) {
                    tbsLogInfo.setErrorCode(701);
                    i = 0;
                } else if (C2626p.m563a().m506j(context) <= 0 || C2626p.m563a().m506j(context) >= 36001) {
                    if (canUseFunction) {
                        i2 = C2618k.m635d(context);
                        if (i2 > 0) {
                            i = getROMCookieDBVersion(context);
                            if (i <= 0) {
                                z3 = true;
                            }
                        }
                        i = 0;
                    } else {
                        i2 = C2618k.m635d(context);
                        if (i2 > 0) {
                            String d = C2626p.m563a().m522d(context, "cookies_database_version");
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
                        C2618k.m640a(context, this.f1285c, this.f1284b, z3, z2);
                        tbsLogInfo.setErrorCode(TbsListener.ErrorCode.INFO_COOKIE_SWITCH_TRANSFER);
                        j = System.currentTimeMillis() - currentTimeMillis;
                    }
                    i3 = i2;
                } else {
                    return;
                }
                tbsLogInfo.setFailDetail("x5->sys:" + canUseFunction + " from:" + i3 + " to:" + i + ",timeused:" + j);
                TbsLogReport.getInstance(context).eventReport(TbsLogReport.EventType.TYPE_COOKIE_DB_SWITCH, tbsLogInfo);
            }
        }
    }

    public boolean acceptCookie() {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? android.webkit.CookieManager.getInstance().acceptCookie() : a.m349c().m321d();
    }

    public synchronized boolean acceptThirdPartyCookies(WebView webView) {
        C2661x a = C2661x.m354a();
        if (a != null && a.m351b()) {
            Object invokeStaticMethod = a.m349c().m331b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_acceptThirdPartyCookies", new Class[]{Object.class}, webView.getView());
            if (invokeStaticMethod == null) {
                return true;
            }
            return ((Boolean) invokeStaticMethod).booleanValue();
        } else if (Build.VERSION.SDK_INT < 21) {
            return true;
        } else {
            Object a2 = C2705i.m111a(android.webkit.CookieManager.getInstance(), "acceptThirdPartyCookies", new Class[]{WebView.class}, webView.getView());
            if (a2 == null) {
                return false;
            }
            return ((Boolean) a2).booleanValue();
        }
    }

    public void flush() {
        C2661x a = C2661x.m354a();
        if (a != null && a.m351b()) {
            a.m349c().m331b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_flush", new Class[0], new Object[0]);
        } else if (Build.VERSION.SDK_INT >= 21) {
            C2705i.m111a(android.webkit.CookieManager.getInstance(), "flush", new Class[0], new Object[0]);
        }
    }

    public String getCookie(String str) {
        C2661x a = C2661x.m354a();
        if (a != null && a.m351b()) {
            return a.m349c().m340a(str);
        }
        try {
            return android.webkit.CookieManager.getInstance().getCookie(str);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public boolean hasCookies() {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? android.webkit.CookieManager.getInstance().hasCookies() : a.m349c().m309h();
    }

    @Deprecated
    public void removeAllCookie() {
        CopyOnWriteArrayList<C2520b> copyOnWriteArrayList = this.f1283a;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            android.webkit.CookieManager.getInstance().removeAllCookie();
        } else {
            a.m349c().m318e();
        }
    }

    public void removeAllCookies(ValueCallback<Boolean> valueCallback) {
        CopyOnWriteArrayList<C2520b> copyOnWriteArrayList = this.f1283a;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
        C2661x a = C2661x.m354a();
        if (a != null && a.m351b()) {
            a.m349c().m331b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeAllCookies", new Class[]{ValueCallback.class}, valueCallback);
        } else if (Build.VERSION.SDK_INT >= 21) {
            C2705i.m111a(android.webkit.CookieManager.getInstance(), "removeAllCookies", new Class[]{ValueCallback.class}, valueCallback);
        }
    }

    @Deprecated
    public void removeExpiredCookie() {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            android.webkit.CookieManager.getInstance().removeExpiredCookie();
        } else {
            a.m349c().m331b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeExpiredCookie", new Class[0], new Object[0]);
        }
    }

    @Deprecated
    public void removeSessionCookie() {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            android.webkit.CookieManager.getInstance().removeSessionCookie();
        } else {
            a.m349c().m331b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeSessionCookie", new Class[0], new Object[0]);
        }
    }

    public void removeSessionCookies(ValueCallback<Boolean> valueCallback) {
        C2661x a = C2661x.m354a();
        if (a != null && a.m351b()) {
            a.m349c().m331b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeSessionCookies", new Class[]{ValueCallback.class}, valueCallback);
        } else if (Build.VERSION.SDK_INT >= 21) {
            C2705i.m111a(android.webkit.CookieManager.getInstance(), "removeSessionCookies", new Class[]{ValueCallback.class}, valueCallback);
        }
    }

    public synchronized void setAcceptCookie(boolean z) {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            android.webkit.CookieManager.getInstance().setAcceptCookie(z);
        } else {
            a.m349c().m331b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setAcceptCookie", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    public synchronized void setAcceptThirdPartyCookies(WebView webView, boolean z) {
        C2661x a = C2661x.m354a();
        if (a != null && a.m351b()) {
            a.m349c().m331b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setAcceptThirdPartyCookies", new Class[]{Object.class, Boolean.TYPE}, webView.getView(), Boolean.valueOf(z));
        } else if (Build.VERSION.SDK_INT >= 21) {
            C2705i.m111a(android.webkit.CookieManager.getInstance(), "setAcceptThirdPartyCookies", new Class[]{WebView.class, Boolean.TYPE}, webView.getView(), Boolean.valueOf(z));
        }
    }

    public synchronized void setCookie(String str, String str2) {
        setCookie(str, str2, false);
    }

    public synchronized void setCookie(String str, String str2, ValueCallback<Boolean> valueCallback) {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            if (!C2661x.m354a().m348d()) {
                C2520b bVar = new C2520b();
                bVar.f1292a = 1;
                bVar.f1293b = str;
                bVar.f1294c = str2;
                bVar.f1295d = valueCallback;
                if (this.f1283a == null) {
                    this.f1283a = new CopyOnWriteArrayList<>();
                }
                this.f1283a.add(bVar);
            }
            if (this.f1287f) {
                if (Build.VERSION.SDK_INT >= 21) {
                    C2705i.m111a(android.webkit.CookieManager.getInstance(), "setCookie", new Class[]{String.class, String.class, ValueCallback.class}, str, str2, valueCallback);
                }
            }
        } else {
            a.m349c().m331b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setCookie", new Class[]{String.class, String.class, ValueCallback.class}, str, str2, valueCallback);
        }
    }

    public synchronized void setCookie(String str, String str2, boolean z) {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            if (this.f1287f || z) {
                android.webkit.CookieManager.getInstance().setCookie(str, str2);
            }
            if (!C2661x.m354a().m348d()) {
                C2520b bVar = new C2520b();
                bVar.f1292a = 2;
                bVar.f1293b = str;
                bVar.f1294c = str2;
                bVar.f1295d = null;
                if (this.f1283a == null) {
                    this.f1283a = new CopyOnWriteArrayList<>();
                }
                this.f1283a.add(bVar);
            }
        } else {
            a.m349c().m331b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setCookie", new Class[]{String.class, String.class}, str, str2);
        }
    }

    public boolean setCookieCompatialbeMode(Context context, EnumC2519a aVar, String str, boolean z) {
        System.currentTimeMillis();
        if (context == null || !TbsExtensionFunctionManager.getInstance().canUseFunction(context, TbsExtensionFunctionManager.COOKIE_SWITCH_FILE_NAME)) {
            return false;
        }
        this.f1285c = aVar;
        if (str != null) {
            this.f1284b = str;
        }
        if (this.f1285c == EnumC2519a.MODE_NONE || !z || C2661x.m354a().m348d()) {
            return true;
        }
        C2661x.m354a().m353a(context);
        return true;
    }

    public void setCookies(Map<String, String[]> map) {
        C2661x a = C2661x.m354a();
        if (!((a == null || !a.m351b()) ? false : a.m349c().m334a(map))) {
            for (String str : map.keySet()) {
                for (String str2 : map.get(str)) {
                    setCookie(str, str2);
                }
            }
        }
    }
}
