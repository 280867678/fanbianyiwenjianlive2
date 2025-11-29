package com.lxj.xpopup.p251a;

import android.view.View;
import androidx.p037e.p038a.p039a.FastOutSlowInInterpolator;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.PopupAnimation;

/* renamed from: com.lxj.xpopup.a.g */
/* loaded from: classes2.dex */
public class TranslateAnimator extends PopupAnimator {

    /* renamed from: c */
    private float f25595c;

    /* renamed from: d */
    private float f25596d;

    /* renamed from: e */
    private int f25597e;

    /* renamed from: f */
    private int f25598f;

    /* renamed from: g */
    private float f25599g;

    /* renamed from: h */
    private float f25600h;

    /* renamed from: i */
    private boolean f25601i = false;

    public TranslateAnimator(View view, PopupAnimation popupAnimation) {
        super(view, popupAnimation);
    }

    @Override // com.lxj.xpopup.p251a.PopupAnimator
    /* renamed from: a */
    public void mo10790a() {
        if (!this.f25601i) {
            this.f25599g = this.f25570a.getTranslationX();
            this.f25600h = this.f25570a.getTranslationY();
            this.f25601i = true;
        }
        m10787e();
        this.f25595c = this.f25570a.getTranslationX();
        this.f25596d = this.f25570a.getTranslationY();
        this.f25597e = this.f25570a.getMeasuredWidth();
        this.f25598f = this.f25570a.getMeasuredHeight();
    }

    /* renamed from: e */
    private void m10787e() {
        switch (this.f25571b) {
            case TranslateFromLeft:
                this.f25570a.setTranslationX(-this.f25570a.getRight());
                return;
            case TranslateFromTop:
                this.f25570a.setTranslationY(-this.f25570a.getBottom());
                return;
            case TranslateFromRight:
                this.f25570a.setTranslationX(((View) this.f25570a.getParent()).getMeasuredWidth() - this.f25570a.getLeft());
                return;
            case TranslateFromBottom:
                this.f25570a.setTranslationY(((View) this.f25570a.getParent()).getMeasuredHeight() - this.f25570a.getTop());
                return;
            default:
                return;
        }
    }

    @Override // com.lxj.xpopup.p251a.PopupAnimator
    /* renamed from: b */
    public void mo10789b() {
        this.f25570a.animate().translationX(this.f25599g).translationY(this.f25600h).setInterpolator(new FastOutSlowInInterpolator()).setDuration(XPopup.m10782c()).start();
    }

    @Override // com.lxj.xpopup.p251a.PopupAnimator
    /* renamed from: c */
    public void mo10788c() {
        switch (this.f25571b) {
            case TranslateFromLeft:
                this.f25595c -= this.f25570a.getMeasuredWidth() - this.f25597e;
                break;
            case TranslateFromTop:
                this.f25596d -= this.f25570a.getMeasuredHeight() - this.f25598f;
                break;
            case TranslateFromRight:
                this.f25595c += this.f25570a.getMeasuredWidth() - this.f25597e;
                break;
            case TranslateFromBottom:
                this.f25596d += this.f25570a.getMeasuredHeight() - this.f25598f;
                break;
        }
        this.f25570a.animate().translationX(this.f25595c).translationY(this.f25596d).setInterpolator(new FastOutSlowInInterpolator()).setDuration(XPopup.m10782c()).start();
    }
}
