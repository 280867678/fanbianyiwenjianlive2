package com.niming.weipa.browser.activity;

import android.view.View;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.appcompat.widget.Toolbar;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;
import com.niming.weipa.widget.WebBackImage;

/* loaded from: classes2.dex */
public class AdWebGameActivity2_ViewBinding implements Unbinder {

    /* renamed from: b */
    private AdWebGameActivity2 f26914b;

    /* renamed from: c */
    private View f26915c;

    /* renamed from: d */
    private View f26916d;

    @UiThread
    public AdWebGameActivity2_ViewBinding(AdWebGameActivity2 adWebGameActivity2) {
        this(adWebGameActivity2, adWebGameActivity2.getWindow().getDecorView());
    }

    @UiThread
    public AdWebGameActivity2_ViewBinding(final AdWebGameActivity2 adWebGameActivity2, View view) {
        this.f26914b = adWebGameActivity2;
        adWebGameActivity2.webview = (WebView) Utils.m30443b(view, R.id.webview, "field 'webview'", WebView.class);
        adWebGameActivity2.web_back_image = (WebBackImage) Utils.m30443b(view, R.id.web_back_image, "field 'web_back_image'", WebBackImage.class);
        adWebGameActivity2.toolbar = (Toolbar) Utils.m30443b(view, R.id.toolbar, "field 'toolbar'", Toolbar.class);
        adWebGameActivity2.mTitleTextView = (TextView) Utils.m30443b(view, R.id.toolbar_title, "field 'mTitleTextView'", TextView.class);
        View a = Utils.m30447a(view, (int) R.id.iv_back, "method 'onClick'");
        this.f26915c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.browser.activity.AdWebGameActivity2_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                adWebGameActivity2.onClick(view2);
            }
        });
        View a2 = Utils.m30447a(view, (int) R.id.iv_finish, "method 'onClick'");
        this.f26916d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.browser.activity.AdWebGameActivity2_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                adWebGameActivity2.onClick(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        AdWebGameActivity2 adWebGameActivity2 = this.f26914b;
        if (adWebGameActivity2 != null) {
            this.f26914b = null;
            adWebGameActivity2.webview = null;
            adWebGameActivity2.web_back_image = null;
            adWebGameActivity2.toolbar = null;
            adWebGameActivity2.mTitleTextView = null;
            this.f26915c.setOnClickListener(null);
            this.f26915c = null;
            this.f26916d.setOnClickListener(null);
            this.f26916d = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
