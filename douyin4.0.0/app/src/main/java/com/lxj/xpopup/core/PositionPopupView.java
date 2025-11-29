package com.lxj.xpopup.core;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.lxj.xpopup.C4885R;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.p275a.PopupAnimator;
import com.lxj.xpopup.p275a.ScrollScaleAnimator;
import com.lxj.xpopup.p277c.XPopupUtils;
import com.lxj.xpopup.widget.PartShadowContainer;

/* loaded from: classes2.dex */
public class PositionPopupView extends BasePopupView {

    /* renamed from: a */
    PartShadowContainer f27918a = (PartShadowContainer) findViewById(C4885R.C4887id.attachPopupContainer);

    public PositionPopupView(@NonNull Context context) {
        super(context);
        this.f27918a.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f27918a, false));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected int getPopupLayoutId() {
        return C4885R.C4888layout._xpopup_attach_popup_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo6314a() {
        super.mo6314a();
        XPopupUtils.m13086a((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), new Runnable() { // from class: com.lxj.xpopup.core.PositionPopupView.1
            @Override // java.lang.Runnable
            public void run() {
                if (PositionPopupView.this.f27851k.f27988v) {
                    PositionPopupView.this.f27918a.setTranslationX((XPopupUtils.m13093a(PositionPopupView.this.getContext()) - PositionPopupView.this.f27918a.getMeasuredWidth()) / 2.0f);
                } else {
                    PositionPopupView.this.f27918a.setTranslationX(PositionPopupView.this.f27851k.f27985s);
                }
                PositionPopupView.this.f27918a.setTranslationY(PositionPopupView.this.f27851k.f27986t);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public PopupAnimator getPopupAnimator() {
        return new ScrollScaleAnimator(getPopupContentView(), PopupAnimation.ScaleAlphaFromCenter);
    }
}
