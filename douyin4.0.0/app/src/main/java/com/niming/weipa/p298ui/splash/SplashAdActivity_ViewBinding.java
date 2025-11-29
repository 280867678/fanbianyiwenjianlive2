package com.niming.weipa.p298ui.splash;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.constraintlayout.widget.ConstraintLayout;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.niming.weipa.widget.ResizableImageView;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.splash.SplashAdActivity_ViewBinding */
/* loaded from: classes2.dex */
public class SplashAdActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private SplashAdActivity f32209b;

    /* renamed from: c */
    private View f32210c;

    /* renamed from: d */
    private View f32211d;

    @UiThread
    public SplashAdActivity_ViewBinding(SplashAdActivity splashAdActivity) {
        this(splashAdActivity, splashAdActivity.getWindow().getDecorView());
    }

    @UiThread
    public SplashAdActivity_ViewBinding(final SplashAdActivity splashAdActivity, View view) {
        this.f32209b = splashAdActivity;
        View a = Utils.m34304a(view, (int) R.id.iv_ad, "field 'ivAd' and method 'onViewClickedAD'");
        splashAdActivity.ivAd = (ResizableImageView) Utils.m34298c(a, R.id.iv_ad, "field 'ivAd'", ResizableImageView.class);
        this.f32210c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.splash.SplashAdActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                splashAdActivity.onViewClickedAD(view2);
            }
        });
        View a2 = Utils.m34304a(view, (int) R.id.tv_skip_ad, "field 'tvSkipAd' and method 'onViewClickedAD'");
        splashAdActivity.tvSkipAd = (TextView) Utils.m34298c(a2, R.id.tv_skip_ad, "field 'tvSkipAd'", TextView.class);
        this.f32211d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.splash.SplashAdActivity_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                splashAdActivity.onViewClickedAD(view2);
            }
        });
        splashAdActivity.clBackground = (ConstraintLayout) Utils.m34300b(view, R.id.cl_background, "field 'clBackground'", ConstraintLayout.class);
        splashAdActivity.clAdPanel = (ConstraintLayout) Utils.m34300b(view, R.id.cl_ad_panel, "field 'clAdPanel'", ConstraintLayout.class);
        splashAdActivity.iv_icon_backup = (ImageView) Utils.m34300b(view, R.id.iv_icon_backup, "field 'iv_icon_backup'", ImageView.class);
        splashAdActivity.ivText_backup = (ImageView) Utils.m34300b(view, R.id.ivText_backup, "field 'ivText_backup'", ImageView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        SplashAdActivity splashAdActivity = this.f32209b;
        if (splashAdActivity != null) {
            this.f32209b = null;
            splashAdActivity.ivAd = null;
            splashAdActivity.tvSkipAd = null;
            splashAdActivity.clBackground = null;
            splashAdActivity.clAdPanel = null;
            splashAdActivity.iv_icon_backup = null;
            splashAdActivity.ivText_backup = null;
            this.f32210c.setOnClickListener(null);
            this.f32210c = null;
            this.f32211d.setOnClickListener(null);
            this.f32211d = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
