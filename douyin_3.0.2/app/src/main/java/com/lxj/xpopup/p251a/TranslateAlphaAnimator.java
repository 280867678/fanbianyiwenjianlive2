package com.lxj.xpopup.p251a;

import android.view.View;
import androidx.p037e.p038a.p039a.FastOutSlowInInterpolator;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.p253c.XPopupUtils;

/* renamed from: com.lxj.xpopup.a.f */
/* loaded from: classes2.dex */
public class TranslateAlphaAnimator extends PopupAnimator {

    /* renamed from: c */
    private float f25590c;

    /* renamed from: d */
    private float f25591d;

    /* renamed from: e */
    private float f25592e;

    /* renamed from: f */
    private float f25593f;

    public TranslateAlphaAnimator(View view, PopupAnimation popupAnimation) {
        super(view, popupAnimation);
    }

    @Override // com.lxj.xpopup.p251a.PopupAnimator
    /* renamed from: a */
    public void mo10790a() {
        this.f25592e = this.f25570a.getTranslationX();
        this.f25593f = this.f25570a.getTranslationY();
        this.f25570a.setAlpha(0.0f);
        m10791e();
        this.f25590c = this.f25570a.getTranslationX();
        this.f25591d = this.f25570a.getTranslationY();
    }

    /* renamed from: e */
    private void m10791e() {
        int a = XPopupUtils.m10691a(this.f25570a.getContext()) / 2;
        int measuredWidth = this.f25570a.getMeasuredWidth() / 2;
        int b = XPopupUtils.m10676b(this.f25570a.getContext()) / 2;
        int measuredHeight = this.f25570a.getMeasuredHeight() / 2;
        switch (this.f25571b) {
            case TranslateAlphaFromLeft:
                this.f25570a.setTranslationX(-this.f25570a.getMeasuredWidth());
                return;
            case TranslateAlphaFromTop:
                this.f25570a.setTranslationY(-this.f25570a.getMeasuredHeight());
                return;
            case TranslateAlphaFromRight:
                this.f25570a.setTranslationX(this.f25570a.getMeasuredWidth());
                return;
            case TranslateAlphaFromBottom:
                this.f25570a.setTranslationY(this.f25570a.getMeasuredHeight());
                return;
            default:
                return;
        }
    }

    @Override // com.lxj.xpopup.p251a.PopupAnimator
    /* renamed from: b */
    public void mo10789b() {
        this.f25570a.animate().translationX(this.f25592e).translationY(this.f25593f).alpha(1.0f).setInterpolator(new FastOutSlowInInterpolator()).setDuration(XPopup.m10782c()).start();
    }

    @Override // com.lxj.xpopup.p251a.PopupAnimator
    /* renamed from: c */
    public void mo10788c() {
        this.f25570a.animate().translationX(this.f25590c).translationY(this.f25591d).alpha(0.0f).setInterpolator(new FastOutSlowInInterpolator()).setDuration(XPopup.m10782c()).start();
    }
}
