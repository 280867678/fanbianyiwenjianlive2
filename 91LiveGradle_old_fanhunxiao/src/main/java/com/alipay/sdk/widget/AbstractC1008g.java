package com.alipay.sdk.widget;

import android.app.Activity;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.widget.FrameLayout;

/* renamed from: com.alipay.sdk.widget.g */
public abstract class AbstractC1008g extends FrameLayout {

    /* renamed from: a */
    protected Activity f1096a;

    /* renamed from: a */
    public abstract void mo12751a();

    /* renamed from: a */
    public abstract void mo12752a(String str);

    /* renamed from: b */
    public abstract boolean mo12754b();

    public AbstractC1008g(Activity activity) {
        super(activity);
        this.f1096a = activity;
    }

    /* renamed from: a */
    public void mo12753a(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            CookieSyncManager.createInstance(this.f1096a.getApplicationContext()).sync();
            CookieManager.getInstance().setCookie(str, str2);
            CookieSyncManager.getInstance().sync();
        }
    }
}
