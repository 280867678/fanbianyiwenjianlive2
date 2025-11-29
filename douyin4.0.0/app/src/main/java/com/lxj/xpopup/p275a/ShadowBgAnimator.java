package com.lxj.xpopup.p275a;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.p040e.p041a.p042a.FastOutSlowInInterpolator;
import com.lxj.xpopup.XPopup;

/* renamed from: com.lxj.xpopup.a.e */
/* loaded from: classes2.dex */
public class ShadowBgAnimator extends PopupAnimator {

    /* renamed from: c */
    public ArgbEvaluator f27769c = new ArgbEvaluator();

    /* renamed from: d */
    public int f27770d = 0;

    /* renamed from: e */
    public boolean f27771e = false;

    public ShadowBgAnimator(View view) {
        super(view);
    }

    public ShadowBgAnimator() {
    }

    @Override // com.lxj.xpopup.p275a.PopupAnimator
    /* renamed from: a */
    public void mo13192a() {
        this.f27754a.setBackgroundColor(this.f27770d);
    }

    @Override // com.lxj.xpopup.p275a.PopupAnimator
    /* renamed from: b */
    public void mo13191b() {
        ValueAnimator ofObject = ValueAnimator.ofObject(this.f27769c, Integer.valueOf(this.f27770d), Integer.valueOf(XPopup.m13188a()));
        ofObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lxj.xpopup.a.e.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                ShadowBgAnimator.this.f27754a.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        ofObject.setInterpolator(new FastOutSlowInInterpolator());
        ofObject.setDuration(this.f27771e ? 0L : XPopup.m13184c()).start();
    }

    @Override // com.lxj.xpopup.p275a.PopupAnimator
    /* renamed from: c */
    public void mo13190c() {
        ValueAnimator ofObject = ValueAnimator.ofObject(this.f27769c, Integer.valueOf(XPopup.m13188a()), Integer.valueOf(this.f27770d));
        ofObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lxj.xpopup.a.e.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                ShadowBgAnimator.this.f27754a.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        ofObject.setInterpolator(new FastOutSlowInInterpolator());
        ofObject.setDuration(this.f27771e ? 0L : XPopup.m13184c()).start();
    }

    /* renamed from: a */
    public int m13194a(float f) {
        return ((Integer) this.f27769c.evaluate(f, Integer.valueOf(this.f27770d), Integer.valueOf(XPopup.m13188a()))).intValue();
    }
}
