package cn.jpush.android.p159s;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebView;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p160t.C1467b;

/* renamed from: cn.jpush.android.s.o */
/* loaded from: classes.dex */
public class C1458o {

    /* renamed from: a */
    private boolean f7068a = false;

    /* renamed from: b */
    private boolean f7069b = false;

    /* renamed from: c */
    private String f7070c = "";

    /* renamed from: a */
    private static int m17897a(Context context) {
        int i = 48;
        if (context != null) {
            try {
                Resources resources = context.getResources();
                i = resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", "android"));
            } catch (Throwable th) {
                Logger.m18388w("InAppWindowManager", "get status bar height error, " + th.getMessage());
            }
        }
        Logger.m18398d("InAppWindowManager", "status bar height: " + i);
        return i;
    }

    /* renamed from: a */
    private WindowManager.LayoutParams m17896a(Context context, C1443j jVar, boolean z) {
        if (jVar == null || context == null) {
            return null;
        }
        try {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(jVar.m17972d(), jVar.m17968e(), z ? Build.VERSION.SDK_INT >= 26 ? 2038 : 2003 : 1003, jVar.m17980b() | 131072 | 32 | 8, -3);
            if ((jVar.m17976c() & 48) == 48) {
                layoutParams.y = m17897a(context);
            }
            layoutParams.x = 10;
            layoutParams.y += jVar.m17949n();
            layoutParams.dimAmount = 0.3f;
            layoutParams.gravity = jVar.m17976c();
            layoutParams.windowAnimations = 0;
            Logger.m18398d("InAppWindowManager", "dialog view layout param, gravity: " + jVar.m17976c() + ", margin_y: " + jVar.m17949n());
            return layoutParams;
        } catch (Throwable th) {
            Logger.m18388w("InAppWindowManager", "[getLayoutParams] error." + th.getMessage());
            return null;
        }
    }

    /* renamed from: b */
    private WindowManager m17891b(Context context) {
        if (context != null) {
            return (WindowManager) context.getSystemService("window");
        }
        return null;
    }

    /* renamed from: a */
    public int m17894a(Context context, C1467b bVar, boolean z) {
        try {
            this.f7070c = "";
            this.f7069b = z;
            C1443j d = bVar.m17850d();
            WebView webView = (WebView) bVar.m17852c();
            if (webView == null) {
                return 101;
            }
            WindowManager b = m17891b(context);
            if (context instanceof Activity) {
                this.f7070c = context.getClass().getCanonicalName();
                context = context.getApplicationContext();
            }
            if (b == null) {
                return 102;
            }
            b.addView(webView, m17896a(context, d, z));
            bVar.mo17846b(context);
            bVar.mo17843a(context);
            this.f7068a = true;
            return 0;
        } catch (Throwable th) {
            Logger.m18388w("InAppWindowManager", "window manage add view failed. " + th.getMessage());
            return 103;
        }
    }

    /* renamed from: a */
    public void m17895a(Context context, C1467b bVar) {
        if (bVar != null && context != null) {
            try {
                View c = bVar.m17852c();
                if (c != null) {
                    WindowManager b = m17891b(context);
                    if (m17893a(bVar) && b != null) {
                        b.removeViewImmediate(c);
                        this.f7068a = false;
                    }
                    bVar.mo17855a();
                }
                this.f7070c = "";
            } catch (Throwable th) {
                Logger.m18388w("InAppWindowManager", "[destroy]  removeViewImmediate view from window error. " + th.getMessage());
            }
        }
    }

    /* renamed from: a */
    public boolean m17898a() {
        return this.f7069b;
    }

    /* renamed from: a */
    public boolean m17893a(C1467b bVar) {
        if (bVar == null || bVar.m17852c() == null) {
            return false;
        }
        boolean isShown = bVar.m17852c().isShown();
        Logger.m18398d("InAppWindowManager", "webview is displayed, status: " + isShown + ", isDisplayed: " + this.f7068a);
        return isShown && this.f7068a;
    }

    /* renamed from: a */
    public boolean m17892a(String str) {
        Logger.m18398d("InAppWindowManager", "[checkShouldDestroy] drawlay: " + this.f7069b + ", showActivityName: " + this.f7070c + ", curActivityName: " + str);
        return !this.f7069b && m17889b(str);
    }

    /* renamed from: b */
    public boolean m17890b(C1467b bVar) {
        return (bVar == null || bVar.m17852c() == null) ? false : true;
    }

    /* renamed from: b */
    public boolean m17889b(String str) {
        return !TextUtils.isEmpty(str) && str.equals(this.f7070c);
    }
}
