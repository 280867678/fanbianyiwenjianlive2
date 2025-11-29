package com.lxj.xpopup.core;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.lxj.xpopup.C4496R;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.p251a.PopupAnimator;
import com.lxj.xpopup.p251a.ScaleAlphaAnimator;
import com.lxj.xpopup.p253c.XPopupUtils;

/* loaded from: classes2.dex */
public class CenterPopupView extends BasePopupView {

    /* renamed from: a */
    protected FrameLayout f25686a = (FrameLayout) findViewById(C4496R.C4498id.centerPopupContainer);

    /* renamed from: b */
    protected int f25687b;

    /* renamed from: c */
    protected int f25688c;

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
        return C4496R.C4499layout._xpopup_center_popup_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo10540a() {
        super.mo10540a();
        View inflate = LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f25686a, false);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) inflate.getLayoutParams();
        layoutParams.gravity = 17;
        this.f25686a.addView(inflate, layoutParams);
        getPopupContentView().setTranslationX(this.f25667k.f25801s);
        getPopupContentView().setTranslationY(this.f25667k.f25802t);
        XPopupUtils.m10685a((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight());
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
        return this.f25667k.f25793k == 0 ? (int) (XPopupUtils.m10691a(getContext()) * 0.86f) : this.f25667k.f25793k;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public PopupAnimator getPopupAnimator() {
        return new ScaleAlphaAnimator(getPopupContentView(), PopupAnimation.ScaleAlphaFromCenter);
    }
}
