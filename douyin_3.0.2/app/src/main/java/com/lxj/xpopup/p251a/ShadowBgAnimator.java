package com.lxj.xpopup.p251a;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.p037e.p038a.p039a.FastOutSlowInInterpolator;
import com.lxj.xpopup.XPopup;

/* renamed from: com.lxj.xpopup.a.e */
/* loaded from: classes2.dex */
public class ShadowBgAnimator extends PopupAnimator {

    /* renamed from: c */
    public ArgbEvaluator f25585c = new ArgbEvaluator();

    /* renamed from: d */
    public int f25586d = 0;

    /* renamed from: e */
    public boolean f25587e = false;

    public ShadowBgAnimator(View view) {
        super(view);
    }

    public ShadowBgAnimator() {
    }

    @Override // com.lxj.xpopup.p251a.PopupAnimator
    /* renamed from: a */
    public void mo10790a() {
        this.f25570a.setBackgroundColor(this.f25586d);
    }

    @Override // com.lxj.xpopup.p251a.PopupAnimator
    /* renamed from: b */
    public void mo10789b() {
        ValueAnimator ofObject = ValueAnimator.ofObject(this.f25585c, Integer.valueOf(this.f25586d), Integer.valueOf(XPopup.m10786a()));
        ofObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lxj.xpopup.a.e.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                ShadowBgAnimator.this.f25570a.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        ofObject.setInterpolator(new FastOutSlowInInterpolator());
        ofObject.setDuration(this.f25587e ? 0L : XPopup.m10782c()).start();
    }

    @Override // com.lxj.xpopup.p251a.PopupAnimator
    /* renamed from: c */
    public void mo10788c() {
        ValueAnimator ofObject = ValueAnimator.ofObject(this.f25585c, Integer.valueOf(XPopup.m10786a()), Integer.valueOf(this.f25586d));
        ofObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lxj.xpopup.a.e.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                ShadowBgAnimator.this.f25570a.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        ofObject.setInterpolator(new FastOutSlowInInterpolator());
        ofObject.setDuration(this.f25587e ? 0L : XPopup.m10782c()).start();
    }

    /* renamed from: a */
    public int m10792a(float f) {
        return ((Integer) this.f25585c.evaluate(f, Integer.valueOf(this.f25586d), Integer.valueOf(XPopup.m10786a()))).intValue();
    }
}
