package com.niming.weipa.p274ui.splash;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.constraintlayout.widget.ConstraintLayout;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;

/* renamed from: com.niming.weipa.ui.splash.SplashAdActivity_ViewBinding */
/* loaded from: classes2.dex */
public class SplashAdActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private SplashAdActivity f28773b;

    /* renamed from: c */
    private View f28774c;

    /* renamed from: d */
    private View f28775d;

    @UiThread
    public SplashAdActivity_ViewBinding(SplashAdActivity splashAdActivity) {
        this(splashAdActivity, splashAdActivity.getWindow().getDecorView());
    }

    @UiThread
    public SplashAdActivity_ViewBinding(final SplashAdActivity splashAdActivity, View view) {
        this.f28773b = splashAdActivity;
        View a = Utils.m30447a(view, (int) R.id.iv_ad, "field 'ivAd' and method 'onViewClickedAD'");
        splashAdActivity.ivAd = (ImageView) Utils.m30441c(a, R.id.iv_ad, "field 'ivAd'", ImageView.class);
        this.f28774c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.splash.SplashAdActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                splashAdActivity.onViewClickedAD(view2);
            }
        });
        View a2 = Utils.m30447a(view, (int) R.id.tv_skip_ad, "field 'tvSkipAd' and method 'onViewClickedAD'");
        splashAdActivity.tvSkipAd = (TextView) Utils.m30441c(a2, R.id.tv_skip_ad, "field 'tvSkipAd'", TextView.class);
        this.f28775d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.splash.SplashAdActivity_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                splashAdActivity.onViewClickedAD(view2);
            }
        });
        splashAdActivity.clBackground = (ConstraintLayout) Utils.m30443b(view, R.id.cl_background, "field 'clBackground'", ConstraintLayout.class);
        splashAdActivity.clAdPanel = (ConstraintLayout) Utils.m30443b(view, R.id.cl_ad_panel, "field 'clAdPanel'", ConstraintLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        SplashAdActivity splashAdActivity = this.f28773b;
        if (splashAdActivity != null) {
            this.f28773b = null;
            splashAdActivity.ivAd = null;
            splashAdActivity.tvSkipAd = null;
            splashAdActivity.clBackground = null;
            splashAdActivity.clAdPanel = null;
            this.f28774c.setOnClickListener(null);
            this.f28774c = null;
            this.f28775d.setOnClickListener(null);
            this.f28775d = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
