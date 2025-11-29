package com.lxj.xpopup.core;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.lxj.xpopup.C4496R;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.p251a.PopupAnimator;
import com.lxj.xpopup.p251a.ScrollScaleAnimator;
import com.lxj.xpopup.p253c.XPopupUtils;
import com.lxj.xpopup.widget.PartShadowContainer;

/* loaded from: classes2.dex */
public class PositionPopupView extends BasePopupView {

    /* renamed from: a */
    PartShadowContainer f25734a = (PartShadowContainer) findViewById(C4496R.C4498id.attachPopupContainer);

    public PositionPopupView(@NonNull Context context) {
        super(context);
        this.f25734a.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f25734a, false));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected int getPopupLayoutId() {
        return C4496R.C4499layout._xpopup_attach_popup_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo10540a() {
        super.mo10540a();
        XPopupUtils.m10684a((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), new Runnable() { // from class: com.lxj.xpopup.core.PositionPopupView.1
            @Override // java.lang.Runnable
            public void run() {
                if (PositionPopupView.this.f25667k.f25804v) {
                    PositionPopupView.this.f25734a.setTranslationX((XPopupUtils.m10691a(PositionPopupView.this.getContext()) - PositionPopupView.this.f25734a.getMeasuredWidth()) / 2.0f);
                } else {
                    PositionPopupView.this.f25734a.setTranslationX(PositionPopupView.this.f25667k.f25801s);
                }
                PositionPopupView.this.f25734a.setTranslationY(PositionPopupView.this.f25667k.f25802t);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public PopupAnimator getPopupAnimator() {
        return new ScrollScaleAnimator(getPopupContentView(), PopupAnimation.ScaleAlphaFromCenter);
    }
}
