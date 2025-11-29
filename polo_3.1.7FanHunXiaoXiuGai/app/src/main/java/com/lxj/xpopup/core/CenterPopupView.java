package com.lxj.xpopup.core;

import android.content.Context;
import android.support.annotation.NonNull;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import p067e.p273q.p276c.p281f.XPopupUtils;

/* loaded from: classes.dex */
public class CenterPopupView extends BasePopupView {

    /* renamed from: o */
    public FrameLayout f4094o = (FrameLayout) findViewById(R$id.centerPopupContainer);

    public CenterPopupView(@NonNull Context context) {
        super(context);
        View inflate = LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f4094o, false);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) inflate.getLayoutParams();
        layoutParams.gravity = 17;
        this.f4094o.addView(inflate, layoutParams);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: b */
    public void mo18620b() {
        getPopupContentView().setTranslationX(this.f4068b.f17267r);
        getPopupContentView().setTranslationY(this.f4068b.f17268s);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return 0;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        int i = this.f4068b.f17259j;
        return i == 0 ? (int) (XPopupUtils.m4754c(getContext()) * 0.86f) : i;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getPopupLayoutId() {
        return R$layout._xpopup_center_popup_view;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: k */
    public void mo18592k() {
        super.mo18592k();
        XPopupUtils.m4767a((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight());
    }

    @Override // com.lxj.xpopup.core.BasePopupView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTranslationY(0.0f);
    }
}
