package com.niming.weipa.ui.splash;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.constraintlayout.widget.ConstraintLayout;
import butterknife.Unbinder;
import butterknife.internal.c;
import butterknife.internal.e;
import com.niming.weipa.widget.ResizableImageView;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class SplashAdActivity_ViewBinding implements Unbinder {

    /* renamed from: b  reason: collision with root package name */
    private SplashAdActivity f9191b;

    /* renamed from: c  reason: collision with root package name */
    private View f9192c;

    /* renamed from: d  reason: collision with root package name */
    private View f9193d;

    /* loaded from: classes2.dex */
    class a extends c {
        final /* synthetic */ SplashAdActivity o0;

        a(SplashAdActivity splashAdActivity) {
            this.o0 = splashAdActivity;
        }

        @Override // butterknife.internal.c
        public void doClick(View view) {
            this.o0.onViewClickedAD(view);
        }
    }

    /* loaded from: classes2.dex */
    class b extends c {
        final /* synthetic */ SplashAdActivity o0;

        b(SplashAdActivity splashAdActivity) {
            this.o0 = splashAdActivity;
        }

        @Override // butterknife.internal.c
        public void doClick(View view) {
            this.o0.onViewClickedAD(view);
        }
    }

    @UiThread
    public SplashAdActivity_ViewBinding(SplashAdActivity splashAdActivity) {
        this(splashAdActivity, splashAdActivity.getWindow().getDecorView());
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        SplashAdActivity splashAdActivity = this.f9191b;
        if (splashAdActivity != null) {
            this.f9191b = null;
            splashAdActivity.ivAd = null;
            splashAdActivity.tvSkipAd = null;
            splashAdActivity.clBackground = null;
            splashAdActivity.clAdPanel = null;
            splashAdActivity.iv_icon_backup = null;
            splashAdActivity.ivText_backup = null;
            this.f9192c.setOnClickListener(null);
            this.f9192c = null;
            this.f9193d.setOnClickListener(null);
            this.f9193d = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    @UiThread
    public SplashAdActivity_ViewBinding(SplashAdActivity splashAdActivity, View view) {
        this.f9191b = splashAdActivity;
        View a2 = e.a(view, (int) R.id.iv_ad, "field 'ivAd' and method 'onViewClickedAD'");
        splashAdActivity.ivAd = (ResizableImageView) e.a(a2, R.id.iv_ad, "field 'ivAd'", ResizableImageView.class);
        this.f9192c = a2;
        a2.setOnClickListener(new a(splashAdActivity));
        View a3 = e.a(view, (int) R.id.tv_skip_ad, "field 'tvSkipAd' and method 'onViewClickedAD'");
        splashAdActivity.tvSkipAd = (TextView) e.a(a3, R.id.tv_skip_ad, "field 'tvSkipAd'", TextView.class);
        this.f9193d = a3;
        a3.setOnClickListener(new b(splashAdActivity));
        splashAdActivity.clBackground = (ConstraintLayout) e.c(view, R.id.cl_background, "field 'clBackground'", ConstraintLayout.class);
        splashAdActivity.clAdPanel = (ConstraintLayout) e.c(view, R.id.cl_ad_panel, "field 'clAdPanel'", ConstraintLayout.class);
        splashAdActivity.iv_icon_backup = (ImageView) e.c(view, R.id.iv_icon_backup, "field 'iv_icon_backup'", ImageView.class);
        splashAdActivity.ivText_backup = (ImageView) e.c(view, R.id.ivText_backup, "field 'ivText_backup'", ImageView.class);
    }
}
