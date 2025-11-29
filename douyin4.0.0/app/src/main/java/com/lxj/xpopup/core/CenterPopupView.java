package com.lxj.xpopup.core;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.lxj.xpopup.C4885R;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.p275a.PopupAnimator;
import com.lxj.xpopup.p275a.ScaleAlphaAnimator;
import com.lxj.xpopup.p277c.XPopupUtils;

/* loaded from: classes2.dex */
public class CenterPopupView extends BasePopupView {

    /* renamed from: a */
    protected FrameLayout f27870a = (FrameLayout) findViewById(C4885R.C4887id.centerPopupContainer);

    /* renamed from: b */
    protected int f27871b;

    /* renamed from: c */
    protected int f27872c;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return 0;
    }

    public CenterPopupView(@NonNull Context context) {
        super(context);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected int getPopupLayoutId() {
        return C4885R.C4888layout._xpopup_center_popup_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo6314a() {
        super.mo6314a();
        View inflate = LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f27870a, false);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) inflate.getLayoutParams();
        layoutParams.gravity = 17;
        this.f27870a.addView(inflate, layoutParams);
        getPopupContentView().setTranslationX(this.f27851k.f27985s);
        getPopupContentView().setTranslationY(this.f27851k.f27986t);
        XPopupUtils.m13087a((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTranslationY(0.0f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return this.f27851k.f27977k == 0 ? (int) (XPopupUtils.m13093a(getContext()) * 0.86f) : this.f27851k.f27977k;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public PopupAnimator getPopupAnimator() {
        return new ScaleAlphaAnimator(getPopupContentView(), PopupAnimation.ScaleAlphaFromCenter);
    }
}
