package f.d.f;

import android.content.Context;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;

/* compiled from: CookieManager.java */
/* loaded from: classes.dex */
public class a {
    public static final String TAG = "mtopsdk.CookieManager";

    /* renamed from: a  reason: collision with root package name */
    private static volatile boolean f11670a;
    public static CookieManager webkitCookMgr;

    public static synchronized void a(Context context) {
        synchronized (a.class) {
            if (!f11670a && context != null) {
                CookieSyncManager.createInstance(context);
                CookieManager instance = CookieManager.getInstance();
                webkitCookMgr = instance;
                instance.setAcceptCookie(true);
                webkitCookMgr.removeExpiredCookie();
                f11670a = true;
            }
        }
    }

    public static synchronized void a(String str, String str2) {
        synchronized (a.class) {
            if (f11670a) {
                webkitCookMgr.setCookie(str, str2);
                CookieSyncManager.getInstance().sync();
            }
        }
    }

    public static synchronized String a(String str) {
        synchronized (a.class) {
            if (!f11670a) {
                return null;
            }
            return webkitCookMgr.getCookie(str);
        }
    }
}
