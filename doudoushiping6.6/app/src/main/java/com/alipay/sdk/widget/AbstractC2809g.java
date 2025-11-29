package com.alipay.sdk.widget;

import android.app.Activity;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.widget.FrameLayout;

/* renamed from: com.alipay.sdk.widget.g */
/* loaded from: classes2.dex */
public abstract class AbstractC2809g extends FrameLayout {

    /* renamed from: a */
    protected Activity f5804a;

    /* renamed from: a */
    public abstract void mo66483a();

    /* renamed from: a */
    public abstract void mo66480a(String str);

    /* renamed from: b */
    public abstract boolean mo66476b();

    public AbstractC2809g(Activity activity) {
        super(activity);
        this.f5804a = activity;
    }

    /* renamed from: a */
    public void m66485a(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            CookieSyncManager.createInstance(this.f5804a.getApplicationContext()).sync();
            CookieManager.getInstance().setCookie(str, str2);
            CookieSyncManager.getInstance().sync();
        }
    }
}
