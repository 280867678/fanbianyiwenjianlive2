package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.utils.C4902i;
import com.tencent.smtt.utils.TbsLog;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public class CookieManager {
    public static String LOGTAG = "CookieManager";

    /* renamed from: d */
    public static CookieManager f33147d;

    /* renamed from: a */
    public CopyOnWriteArrayList<C4733b> f33148a;

    /* renamed from: b */
    public String f33149b;

    /* renamed from: c */
    public EnumC4732a f33150c = EnumC4732a.MODE_NONE;

    /* renamed from: e */
    public boolean f33151e = false;

    /* renamed from: f */
    public boolean f33152f = false;

    /* renamed from: com.tencent.smtt.sdk.CookieManager$a */
    /* loaded from: classes2.dex */
    public enum EnumC4732a {
        MODE_NONE,
        MODE_KEYS,
        MODE_ALL
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.sdk.CookieManager$b */
    /* loaded from: classes2.dex */
    public class C4733b {

        /* renamed from: a */
        public int f33157a;

        /* renamed from: b */
        public String f33158b;

        /* renamed from: c */
        public String f33159c;

        /* renamed from: d */
        public ValueCallback<Boolean> f33160d;

        public C4733b() {
        }
    }

    public static CookieManager getInstance() {
        if (f33147d == null) {
            synchronized (CookieManager.class) {
                if (f33147d == null) {
                    f33147d = new CookieManager();
                }
            }
        }
        return f33147d;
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
    public synchronized void m8219a() {
        this.f33152f = true;
        if (!(this.f33148a == null || this.f33148a.size() == 0)) {
            C4851u a = C4851u.m7803a();
            if (a == null || !a.m7800b()) {
                Iterator<C4733b> it = this.f33148a.iterator();
                while (it.hasNext()) {
                    C4733b next = it.next();
                    int i = next.f33157a;
                    if (i != 1) {
                        if (i == 2) {
                            android.webkit.CookieManager.getInstance().setCookie(next.f33158b, next.f33159c);
                        }
                    } else if (Build.VERSION.SDK_INT >= 21) {
                        C4902i.m7518a(android.webkit.CookieManager.getInstance(), "setCookie", new Class[]{String.class, String.class, ValueCallback.class}, next.f33158b, next.f33159c, next.f33160d);
                    }
                }
            } else {
                Iterator<C4733b> it2 = this.f33148a.iterator();
                while (it2.hasNext()) {
                    C4733b next2 = it2.next();
                    int i2 = next2.f33157a;
                    if (i2 == 1) {
                        setCookie(next2.f33158b, next2.f33159c, next2.f33160d);
                    } else if (i2 == 2) {
                        setCookie(next2.f33158b, next2.f33159c);
                    }
                }
            }
            this.f33148a.clear();
        }
    }

    /* renamed from: a */
    public synchronized void m8218a(Context context, boolean z, boolean z2) {
        int i;
        int i2;
        if (this.f33150c != EnumC4732a.MODE_NONE && context != null && TbsExtensionFunctionManager.getInstance().canUseFunction(context, TbsExtensionFunctionManager.COOKIE_SWITCH_FILE_NAME) && !this.f33151e) {
            long currentTimeMillis = System.currentTimeMillis();
            long j = 0;
            String str = LOGTAG;
            TbsLog.m7612i(str, "compatiableCookieDatabaseIfNeed,isX5Inited:" + z + ",useX5:" + z2);
            if (!z && !QbSdk.getIsSysWebViewForcedByOuter() && !QbSdk.f33194a) {
                C4851u.m7803a().m7802a(context);
                return;
            }
            boolean z3 = false;
            if (QbSdk.getIsSysWebViewForcedByOuter() || QbSdk.f33194a) {
                z2 = false;
            }
            boolean canUseFunction = TbsExtensionFunctionManager.getInstance().canUseFunction(context, TbsExtensionFunctionManager.USEX5_FILE_NAME);
            String str2 = LOGTAG;
            TbsLog.m7612i(str2, "usex5 : mUseX5LastProcess->" + canUseFunction + ",useX5:" + z2);
            TbsExtensionFunctionManager.getInstance().setFunctionEnable(context, TbsExtensionFunctionManager.USEX5_FILE_NAME, z2);
            if (canUseFunction != z2) {
                TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(context).tbsLogInfo();
                if (TextUtils.isEmpty(this.f33149b)) {
                    tbsLogInfo.setErrorCode(701);
                    i2 = 0;
                    i = 0;
                } else if (C4828m.m7949a().m7895i(context) <= 0 || C4828m.m7949a().m7895i(context) >= 36001) {
                    if (canUseFunction) {
                        i2 = C4820h.m8014d(context);
                        if (i2 > 0) {
                            i = getROMCookieDBVersion(context);
                            if (i <= 0) {
                                z3 = true;
                            }
                        }
                        i = 0;
                    } else {
                        i2 = C4820h.m8014d(context);
                        if (i2 > 0) {
                            String d = C4828m.m7949a().m7909d(context, "cookies_database_version");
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
                        C4820h.m8019a(context, this.f33150c, this.f33149b, z3, z2);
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
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? android.webkit.CookieManager.getInstance().acceptCookie() : a.m7798c().m7711d();
    }

    public synchronized boolean acceptThirdPartyCookies(WebView webView) {
        C4851u a = C4851u.m7803a();
        if (a != null && a.m7800b()) {
            Object invokeStaticMethod = a.m7798c().m7721b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_acceptThirdPartyCookies", new Class[]{Object.class}, webView.getView());
            if (invokeStaticMethod == null) {
                return true;
            }
            return ((Boolean) invokeStaticMethod).booleanValue();
        } else if (Build.VERSION.SDK_INT < 21) {
            return true;
        } else {
            Object a2 = C4902i.m7518a(android.webkit.CookieManager.getInstance(), "acceptThirdPartyCookies", new Class[]{WebView.class}, webView.getView());
            if (a2 == null) {
                return false;
            }
            return ((Boolean) a2).booleanValue();
        }
    }

    public void flush() {
        C4851u a = C4851u.m7803a();
        if (a != null && a.m7800b()) {
            a.m7798c().m7721b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_flush", new Class[0], new Object[0]);
        } else if (Build.VERSION.SDK_INT >= 21) {
            C4902i.m7518a(android.webkit.CookieManager.getInstance(), "flush", new Class[0], new Object[0]);
        }
    }

    public String getCookie(String str) {
        C4851u a = C4851u.m7803a();
        if (a != null && a.m7800b()) {
            return a.m7798c().m7730a(str);
        }
        try {
            return android.webkit.CookieManager.getInstance().getCookie(str);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public boolean hasCookies() {
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? android.webkit.CookieManager.getInstance().hasCookies() : a.m7798c().m7699h();
    }

    public void removeAllCookie() {
        CopyOnWriteArrayList<C4733b> copyOnWriteArrayList = this.f33148a;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            android.webkit.CookieManager.getInstance().removeAllCookie();
        } else {
            a.m7798c().m7708e();
        }
    }

    public void removeAllCookies(ValueCallback<Boolean> valueCallback) {
        CopyOnWriteArrayList<C4733b> copyOnWriteArrayList = this.f33148a;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
        C4851u a = C4851u.m7803a();
        if (a != null && a.m7800b()) {
            a.m7798c().m7721b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeAllCookies", new Class[]{ValueCallback.class}, valueCallback);
        } else if (Build.VERSION.SDK_INT >= 21) {
            C4902i.m7518a(android.webkit.CookieManager.getInstance(), "removeAllCookies", new Class[]{ValueCallback.class}, valueCallback);
        }
    }

    public void removeExpiredCookie() {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            android.webkit.CookieManager.getInstance().removeExpiredCookie();
        } else {
            a.m7798c().m7721b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeExpiredCookie", new Class[0], new Object[0]);
        }
    }

    public void removeSessionCookie() {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            android.webkit.CookieManager.getInstance().removeSessionCookie();
        } else {
            a.m7798c().m7721b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeSessionCookie", new Class[0], new Object[0]);
        }
    }

    public void removeSessionCookies(ValueCallback<Boolean> valueCallback) {
        C4851u a = C4851u.m7803a();
        if (a != null && a.m7800b()) {
            a.m7798c().m7721b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeSessionCookies", new Class[]{ValueCallback.class}, valueCallback);
        } else if (Build.VERSION.SDK_INT >= 21) {
            C4902i.m7518a(android.webkit.CookieManager.getInstance(), "removeSessionCookies", new Class[]{ValueCallback.class}, valueCallback);
        }
    }

    public synchronized void setAcceptCookie(boolean z) {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            android.webkit.CookieManager.getInstance().setAcceptCookie(z);
        } else {
            a.m7798c().m7721b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setAcceptCookie", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    public synchronized void setAcceptThirdPartyCookies(WebView webView, boolean z) {
        C4851u a = C4851u.m7803a();
        if (a != null && a.m7800b()) {
            a.m7798c().m7721b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setAcceptThirdPartyCookies", new Class[]{Object.class, Boolean.TYPE}, webView.getView(), Boolean.valueOf(z));
        } else if (Build.VERSION.SDK_INT >= 21) {
            C4902i.m7518a(android.webkit.CookieManager.getInstance(), "setAcceptThirdPartyCookies", new Class[]{WebView.class, Boolean.TYPE}, webView.getView(), Boolean.valueOf(z));
        }
    }

    public synchronized void setCookie(String str, String str2) {
        setCookie(str, str2, false);
    }

    public synchronized void setCookie(String str, String str2, ValueCallback<Boolean> valueCallback) {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            if (!C4851u.m7803a().m7797d()) {
                C4733b bVar = new C4733b();
                bVar.f33157a = 1;
                bVar.f33158b = str;
                bVar.f33159c = str2;
                bVar.f33160d = valueCallback;
                if (this.f33148a == null) {
                    this.f33148a = new CopyOnWriteArrayList<>();
                }
                this.f33148a.add(bVar);
            }
            if (this.f33152f) {
                if (Build.VERSION.SDK_INT >= 21) {
                    C4902i.m7518a(android.webkit.CookieManager.getInstance(), "setCookie", new Class[]{String.class, String.class, ValueCallback.class}, str, str2, valueCallback);
                }
            }
        } else {
            a.m7798c().m7721b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setCookie", new Class[]{String.class, String.class, ValueCallback.class}, str, str2, valueCallback);
        }
    }

    public synchronized void setCookie(String str, String str2, boolean z) {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            if (this.f33152f || z) {
                android.webkit.CookieManager.getInstance().setCookie(str, str2);
            }
            if (!C4851u.m7803a().m7797d()) {
                C4733b bVar = new C4733b();
                bVar.f33157a = 2;
                bVar.f33158b = str;
                bVar.f33159c = str2;
                bVar.f33160d = null;
                if (this.f33148a == null) {
                    this.f33148a = new CopyOnWriteArrayList<>();
                }
                this.f33148a.add(bVar);
            }
        } else {
            a.m7798c().m7721b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setCookie", new Class[]{String.class, String.class}, str, str2);
        }
    }

    public boolean setCookieCompatialbeMode(Context context, EnumC4732a aVar, String str, boolean z) {
        System.currentTimeMillis();
        if (context == null || !TbsExtensionFunctionManager.getInstance().canUseFunction(context, TbsExtensionFunctionManager.COOKIE_SWITCH_FILE_NAME)) {
            return false;
        }
        this.f33150c = aVar;
        if (str != null) {
            this.f33149b = str;
        }
        if (this.f33150c == EnumC4732a.MODE_NONE || !z || C4851u.m7803a().m7797d()) {
            return true;
        }
        C4851u.m7803a().m7802a(context);
        return true;
    }

    public void setCookies(Map<String, String[]> map) {
        C4851u a = C4851u.m7803a();
        if (!((a == null || !a.m7800b()) ? false : a.m7798c().m7724a(map))) {
            for (String str : map.keySet()) {
                for (String str2 : map.get(str)) {
                    setCookie(str, str2);
                }
            }
        }
    }
}
