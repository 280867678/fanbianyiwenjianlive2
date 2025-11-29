package com.gg.ssp.ui.widget.xpopup.core;

import android.content.Context;
import android.support.annotation.NonNull;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.gg.ssp.R;
import com.gg.ssp.ui.widget.xpopup.a.e;
import com.gg.ssp.ui.widget.xpopup.a.f;
import com.gg.ssp.ui.widget.xpopup.b.a;
import com.gg.ssp.ui.widget.xpopup.d.d;

public class CenterPopupView extends BasePopupView {
    protected FrameLayout f = ((FrameLayout) findViewById(R.id.centerPopupContainer));
    protected int g;

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.ui.widget.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return 0;
    }

    public CenterPopupView(@NonNull Context context) {
        super(context);
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.ui.widget.xpopup.core.BasePopupView
    public int getPopupLayoutId() {
        return R.layout.ssp_popup_center_popup_view;
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.ui.widget.xpopup.core.BasePopupView
    public void i() {
        super.i();
        View inflate = LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f, false);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) inflate.getLayoutParams();
        layoutParams.gravity = 17;
        this.f.addView(inflate, layoutParams);
        getPopupContentView().setTranslationX((float) this.a.r);
        getPopupContentView().setTranslationY((float) this.a.s);
        d.a((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight());
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.ui.widget.xpopup.core.BasePopupView
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTranslationY(0.0f);
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.ui.widget.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return this.a.k == 0 ? (int) (((float) d.a(getContext())) * 0.86f) : this.a.k;
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.ui.widget.xpopup.core.BasePopupView
    public e getPopupAnimator() {
        return new f(getPopupContentView(), a.ScaleAlphaFromCenter);
    }
}
