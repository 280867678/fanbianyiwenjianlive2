package com.lxj.xpopup.p275a;

import android.view.View;
import android.view.animation.OvershootInterpolator;
import androidx.p040e.p041a.p042a.FastOutSlowInInterpolator;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.PopupAnimation;

/* renamed from: com.lxj.xpopup.a.c */
/* loaded from: classes2.dex */
public class ScaleAlphaAnimator extends PopupAnimator {
    public ScaleAlphaAnimator(View view, PopupAnimation popupAnimation) {
        super(view, popupAnimation);
    }

    @Override // com.lxj.xpopup.p275a.PopupAnimator
    /* renamed from: a */
    public void mo13192a() {
        this.f27754a.setScaleX(0.0f);
        this.f27754a.setScaleY(0.0f);
        this.f27754a.setAlpha(0.0f);
        this.f27754a.post(new Runnable() { // from class: com.lxj.xpopup.a.c.1
            @Override // java.lang.Runnable
            public void run() {
                ScaleAlphaAnimator.this.m13203e();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m13203e() {
        switch (this.f27755b) {
            case ScaleAlphaFromCenter:
                this.f27754a.setPivotX(this.f27754a.getMeasuredWidth() / 2);
                this.f27754a.setPivotY(this.f27754a.getMeasuredHeight() / 2);
                return;
            case ScaleAlphaFromLeftTop:
                this.f27754a.setPivotX(0.0f);
                this.f27754a.setPivotY(0.0f);
                return;
            case ScaleAlphaFromRightTop:
                this.f27754a.setPivotX(this.f27754a.getMeasuredWidth());
                this.f27754a.setPivotY(0.0f);
                return;
            case ScaleAlphaFromLeftBottom:
                this.f27754a.setPivotX(0.0f);
                this.f27754a.setPivotY(this.f27754a.getMeasuredHeight());
                return;
            case ScaleAlphaFromRightBottom:
                this.f27754a.setPivotX(this.f27754a.getMeasuredWidth());
                this.f27754a.setPivotY(this.f27754a.getMeasuredHeight());
                return;
            default:
                return;
        }
    }

    @Override // com.lxj.xpopup.p275a.PopupAnimator
    /* renamed from: b */
    public void mo13191b() {
        this.f27754a.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(XPopup.m13184c()).setInterpolator(new OvershootInterpolator(1.0f)).start();
    }

    @Override // com.lxj.xpopup.p275a.PopupAnimator
    /* renamed from: c */
    public void mo13190c() {
        this.f27754a.animate().scaleX(0.0f).scaleY(0.0f).alpha(0.0f).setDuration(XPopup.m13184c()).setInterpolator(new FastOutSlowInInterpolator()).start();
    }
}
