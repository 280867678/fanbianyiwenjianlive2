package com.umeng.socialize.view;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.umeng.socialize.bean.C16299b;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.p418c.C16308b;
import com.umeng.socialize.utils.C16504c;
import com.umeng.socialize.utils.C16506e;
import java.lang.reflect.Method;

/* renamed from: com.umeng.socialize.view.a */
/* loaded from: classes5.dex */
public abstract class AbstractDialogC16512a extends Dialog {

    /* renamed from: a */
    public final C16308b f51841a;

    /* renamed from: b */
    public WebView f51842b;

    /* renamed from: c */
    public View f51843c;

    /* renamed from: d */
    public View f51844d;

    /* renamed from: f */
    public Bundle f51846f;

    /* renamed from: h */
    public TextView f51848h;

    /* renamed from: i */
    public Context f51849i;

    /* renamed from: j */
    public Activity f51850j;

    /* renamed from: k */
    public SHARE_MEDIA f51851k;

    /* renamed from: e */
    public int f51845e = 0;

    /* renamed from: g */
    public String f51847g = "error";

    /* renamed from: l */
    public Handler f51852l = new Handler() { // from class: com.umeng.socialize.view.a.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 1 && AbstractDialogC16512a.this.f51844d != null) {
                AbstractDialogC16512a.this.f51844d.setVisibility(8);
            }
            int i = message.what;
        }
    };

    /* renamed from: a */
    public abstract void mo22497a(WebView webView);

    public AbstractDialogC16512a(Activity activity, SHARE_MEDIA share_media) {
        super(activity, C16308b.m23283a(activity).m23275d("umeng_socialize_popup_dialog"));
        this.f51849i = activity.getApplicationContext();
        this.f51841a = C16308b.m23283a(this.f51849i);
        this.f51850j = activity;
        this.f51851k = share_media;
    }

    /* renamed from: a */
    public void m22501a(String str) {
        this.f51847g = str;
    }

    /* renamed from: b */
    public void m22500b() {
        setOwnerActivity(this.f51850j);
        int a = this.f51841a.m23280a("umeng_socialize_oauth_dialog");
        int b = this.f51841a.m23278b("umeng_socialize_follow");
        String str = null;
        this.f51843c = ((LayoutInflater) this.f51850j.getSystemService("layout_inflater")).inflate(a, (ViewGroup) null);
        final View findViewById = this.f51843c.findViewById(b);
        findViewById.setVisibility(8);
        int b2 = this.f51841a.m23278b("progress_bar_parent");
        int b3 = this.f51841a.m23278b("umeng_back");
        int b4 = this.f51841a.m23278b("umeng_share_btn");
        int b5 = this.f51841a.m23278b("umeng_title");
        int b6 = this.f51841a.m23278b("umeng_socialize_titlebar");
        this.f51844d = this.f51843c.findViewById(b2);
        this.f51844d.setVisibility(0);
        ((RelativeLayout) this.f51843c.findViewById(b3)).setOnClickListener(new View.OnClickListener() { // from class: com.umeng.socialize.view.a.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AbstractDialogC16512a.this.dismiss();
            }
        });
        this.f51843c.findViewById(b4).setVisibility(8);
        this.f51848h = (TextView) this.f51843c.findViewById(b5);
        if (this.f51851k.toString().equals("SINA")) {
            str = C16299b.f50833d;
        } else if (this.f51851k.toString().equals("RENREN")) {
            str = C16299b.f50836g;
        } else if (this.f51851k.toString().equals("DOUBAN")) {
            str = C16299b.f50841l;
        } else if (this.f51851k.toString().equals("TENCENT")) {
            str = C16299b.f50840k;
        }
        TextView textView = this.f51848h;
        textView.setText("授权" + str);
        mo22502a();
        final View findViewById2 = this.f51843c.findViewById(b6);
        final int a2 = C16506e.m22541a(this.f51849i, 200.0f);
        final Context context = this.f51849i;
        FrameLayout baseDialog$3 = new FrameLayout(context) { // from class: com.umeng.socialize.view.BaseDialog$3
            @Override // android.view.View
            protected void onSizeChanged(int i, int i2, int i3, int i4) {
                super.onSizeChanged(i, i2, i3, i4);
                if (!C16506e.m22528c(AbstractDialogC16512a.this.f51849i)) {
                    m22503a(findViewById, findViewById2, a2, i2);
                }
            }

            /* renamed from: a */
            private void m22503a(final View view, final View view2, int i, int i2) {
                if (view2.getVisibility() == 0 && i2 < i) {
                    AbstractDialogC16512a.this.f51852l.post(new Runnable() { // from class: com.umeng.socialize.view.BaseDialog$3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            view2.setVisibility(8);
                            if (view.getVisibility() == 0) {
                                view.setVisibility(8);
                            }
                            requestLayout();
                        }
                    });
                } else if (view2.getVisibility() != 0 && i2 >= i) {
                    AbstractDialogC16512a.this.f51852l.post(new Runnable() { // from class: com.umeng.socialize.view.BaseDialog$3.2
                        @Override // java.lang.Runnable
                        public void run() {
                            view2.setVisibility(0);
                            requestLayout();
                        }
                    });
                }
            }
        };
        baseDialog$3.addView(this.f51843c, -1, -1);
        setContentView(baseDialog$3);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        if (C16506e.m22528c(this.f51849i)) {
            int[] b7 = C16506e.m22532b(this.f51849i);
            attributes.width = b7[0];
            attributes.height = b7[1];
        } else {
            attributes.height = -1;
            attributes.width = -1;
        }
        attributes.gravity = 17;
    }

    /* renamed from: a */
    public boolean mo22502a() {
        this.f51842b = (WebView) this.f51843c.findViewById(this.f51841a.m23278b("webView"));
        mo22497a(this.f51842b);
        this.f51842b.requestFocusFromTouch();
        this.f51842b.setVerticalScrollBarEnabled(false);
        this.f51842b.setHorizontalScrollBarEnabled(false);
        this.f51842b.setScrollBarStyle(0);
        this.f51842b.getSettings().setCacheMode(2);
        this.f51842b.setBackgroundColor(-1);
        WebSettings settings = this.f51842b.getSettings();
        settings.setJavaScriptEnabled(true);
        if (Build.VERSION.SDK_INT >= 8) {
            settings.setPluginState(WebSettings.PluginState.ON);
        }
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setAllowFileAccess(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
        settings.setUseWideViewPort(true);
        if (Build.VERSION.SDK_INT >= 8) {
            settings.setLoadWithOverviewMode(true);
            settings.setDatabaseEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setGeolocationEnabled(true);
            settings.setAppCacheEnabled(true);
        }
        if (Build.VERSION.SDK_INT >= 11) {
            try {
                Method declaredMethod = WebSettings.class.getDeclaredMethod("setDisplayZoomControls", Boolean.TYPE);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(settings, false);
            } catch (Exception e) {
                C16504c.m22575c(e.getMessage());
            }
        }
        try {
            if (this.f51851k == SHARE_MEDIA.RENREN) {
                CookieSyncManager.createInstance(this.f51849i);
                CookieManager.getInstance().removeAllCookie();
            }
        } catch (Exception unused) {
        }
        if (Build.VERSION.SDK_INT >= 11) {
            this.f51842b.removeJavascriptInterface("searchBoxJavaBridge_");
        } else {
            m22499b(this.f51842b);
        }
        return true;
    }

    /* renamed from: b */
    public void m22499b(WebView webView) {
        if (Build.VERSION.SDK_INT < 11) {
            try {
                webView.getClass().getDeclaredMethod("removeJavascriptInterface", new Class[0]).invoke("searchBoxJavaBridge_", new Object[0]);
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    /* renamed from: c */
    public void m22498c() {
        try {
            ((ViewGroup) this.f51842b.getParent()).removeView(this.f51842b);
        } catch (Exception unused) {
        }
        try {
            this.f51842b.removeAllViews();
        } catch (Exception unused2) {
        }
        this.f51842b = null;
    }
}
