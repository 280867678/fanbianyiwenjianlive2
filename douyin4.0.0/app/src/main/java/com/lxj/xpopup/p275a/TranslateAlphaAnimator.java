package com.lxj.xpopup.p275a;

import android.view.View;
import androidx.p040e.p041a.p042a.FastOutSlowInInterpolator;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.p277c.XPopupUtils;

/* renamed from: com.lxj.xpopup.a.f */
/* loaded from: classes2.dex */
public class TranslateAlphaAnimator extends PopupAnimator {

    /* renamed from: c */
    private float f27774c;

    /* renamed from: d */
    private float f27775d;

    /* renamed from: e */
    private float f27776e;

    /* renamed from: f */
    private float f27777f;

    public TranslateAlphaAnimator(View view, PopupAnimation popupAnimation) {
        super(view, popupAnimation);
    }

    @Override // com.lxj.xpopup.p275a.PopupAnimator
    /* renamed from: a */
    public void mo13192a() {
        this.f27776e = this.f27754a.getTranslationX();
        this.f27777f = this.f27754a.getTranslationY();
        this.f27754a.setAlpha(0.0f);
        m13193e();
        this.f27774c = this.f27754a.getTranslationX();
        this.f27775d = this.f27754a.getTranslationY();
    }

    /* renamed from: e */
    private void m13193e() {
        int a = XPopupUtils.m13093a(this.f27754a.getContext()) / 2;
        int measuredWidth = this.f27754a.getMeasuredWidth() / 2;
        int b = XPopupUtils.m13078b(this.f27754a.getContext()) / 2;
        int measuredHeight = this.f27754a.getMeasuredHeight() / 2;
        switch (this.f27755b) {
            case TranslateAlphaFromLeft:
                this.f27754a.setTranslationX(-this.f27754a.getMeasuredWidth());
                return;
            case TranslateAlphaFromTop:
                this.f27754a.setTranslationY(-this.f27754a.getMeasuredHeight());
                return;
            case TranslateAlphaFromRight:
                this.f27754a.setTranslationX(this.f27754a.getMeasuredWidth());
                return;
            case TranslateAlphaFromBottom:
                this.f27754a.setTranslationY(this.f27754a.getMeasuredHeight());
                return;
            default:
                return;
        }
    }

    @Override // com.lxj.xpopup.p275a.PopupAnimator
    /* renamed from: b */
    public void mo13191b() {
        this.f27754a.animate().translationX(this.f27776e).translationY(this.f27777f).alpha(1.0f).setInterpolator(new FastOutSlowInInterpolator()).setDuration(XPopup.m13184c()).start();
    }

    @Override // com.lxj.xpopup.p275a.PopupAnimator
    /* renamed from: c */
    public void mo13190c() {
        this.f27754a.animate().translationX(this.f27774c).translationY(this.f27775d).alpha(0.0f).setInterpolator(new FastOutSlowInInterpolator()).setDuration(XPopup.m13184c()).start();
    }
}
