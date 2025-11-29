package com.alipay.sdk.widget;

import android.app.Activity;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.widget.FrameLayout;

/* renamed from: com.alipay.sdk.widget.g */
/* loaded from: classes.dex */
public abstract class AbstractC1062g extends FrameLayout {

    /* renamed from: a */
    protected Activity f689a;

    /* renamed from: a */
    public abstract void mo1934a();

    /* renamed from: a */
    public abstract void mo1931a(String str);

    /* renamed from: b */
    public abstract boolean mo1927b();

    public AbstractC1062g(Activity activity) {
        super(activity);
        this.f689a = activity;
    }

    /* renamed from: a */
    public void m1936a(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            CookieSyncManager.createInstance(this.f689a.getApplicationContext()).sync();
            CookieManager.getInstance().setCookie(str, str2);
            CookieSyncManager.getInstance().sync();
        }
    }
}
