package com.lxj.xpopup.p275a;

import android.view.View;
import androidx.p040e.p041a.p042a.FastOutSlowInInterpolator;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.PopupAnimation;

/* renamed from: com.lxj.xpopup.a.g */
/* loaded from: classes2.dex */
public class TranslateAnimator extends PopupAnimator {

    /* renamed from: c */
    private float f27779c;

    /* renamed from: d */
    private float f27780d;

    /* renamed from: e */
    private int f27781e;

    /* renamed from: f */
    private int f27782f;

    /* renamed from: g */
    private float f27783g;

    /* renamed from: h */
    private float f27784h;

    /* renamed from: i */
    private boolean f27785i = false;

    public TranslateAnimator(View view, PopupAnimation popupAnimation) {
        super(view, popupAnimation);
    }

    @Override // com.lxj.xpopup.p275a.PopupAnimator
    /* renamed from: a */
    public void mo13192a() {
        if (!this.f27785i) {
            this.f27783g = this.f27754a.getTranslationX();
            this.f27784h = this.f27754a.getTranslationY();
            this.f27785i = true;
        }
        m13189e();
        this.f27779c = this.f27754a.getTranslationX();
        this.f27780d = this.f27754a.getTranslationY();
        this.f27781e = this.f27754a.getMeasuredWidth();
        this.f27782f = this.f27754a.getMeasuredHeight();
    }

    /* renamed from: e */
    private void m13189e() {
        switch (this.f27755b) {
            case TranslateFromLeft:
                this.f27754a.setTranslationX(-this.f27754a.getRight());
                return;
            case TranslateFromTop:
                this.f27754a.setTranslationY(-this.f27754a.getBottom());
                return;
            case TranslateFromRight:
                this.f27754a.setTranslationX(((View) this.f27754a.getParent()).getMeasuredWidth() - this.f27754a.getLeft());
                return;
            case TranslateFromBottom:
                this.f27754a.setTranslationY(((View) this.f27754a.getParent()).getMeasuredHeight() - this.f27754a.getTop());
                return;
            default:
                return;
        }
    }

    @Override // com.lxj.xpopup.p275a.PopupAnimator
    /* renamed from: b */
    public void mo13191b() {
        this.f27754a.animate().translationX(this.f27783g).translationY(this.f27784h).setInterpolator(new FastOutSlowInInterpolator()).setDuration(XPopup.m13184c()).start();
    }

    @Override // com.lxj.xpopup.p275a.PopupAnimator
    /* renamed from: c */
    public void mo13190c() {
        switch (this.f27755b) {
            case TranslateFromLeft:
                this.f27779c -= this.f27754a.getMeasuredWidth() - this.f27781e;
                break;
            case TranslateFromTop:
                this.f27780d -= this.f27754a.getMeasuredHeight() - this.f27782f;
                break;
            case TranslateFromRight:
                this.f27779c += this.f27754a.getMeasuredWidth() - this.f27781e;
                break;
            case TranslateFromBottom:
                this.f27780d += this.f27754a.getMeasuredHeight() - this.f27782f;
                break;
        }
        this.f27754a.animate().translationX(this.f27779c).translationY(this.f27780d).setInterpolator(new FastOutSlowInInterpolator()).setDuration(XPopup.m13184c()).start();
    }
}
