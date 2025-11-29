package com.lxj.xpopup.p251a;

import android.view.View;
import android.view.animation.OvershootInterpolator;
import androidx.p037e.p038a.p039a.FastOutSlowInInterpolator;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.PopupAnimation;

/* renamed from: com.lxj.xpopup.a.c */
/* loaded from: classes2.dex */
public class ScaleAlphaAnimator extends PopupAnimator {
    public ScaleAlphaAnimator(View view, PopupAnimation popupAnimation) {
        super(view, popupAnimation);
    }

    @Override // com.lxj.xpopup.p251a.PopupAnimator
    /* renamed from: a */
    public void mo10790a() {
        this.f25570a.setScaleX(0.0f);
        this.f25570a.setScaleY(0.0f);
        this.f25570a.setAlpha(0.0f);
        this.f25570a.post(new Runnable() { // from class: com.lxj.xpopup.a.c.1
            @Override // java.lang.Runnable
            public void run() {
                ScaleAlphaAnimator.this.m10801e();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m10801e() {
        switch (this.f25571b) {
            case ScaleAlphaFromCenter:
                this.f25570a.setPivotX(this.f25570a.getMeasuredWidth() / 2);
                this.f25570a.setPivotY(this.f25570a.getMeasuredHeight() / 2);
                return;
            case ScaleAlphaFromLeftTop:
                this.f25570a.setPivotX(0.0f);
                this.f25570a.setPivotY(0.0f);
                return;
            case ScaleAlphaFromRightTop:
                this.f25570a.setPivotX(this.f25570a.getMeasuredWidth());
                this.f25570a.setPivotY(0.0f);
                return;
            case ScaleAlphaFromLeftBottom:
                this.f25570a.setPivotX(0.0f);
                this.f25570a.setPivotY(this.f25570a.getMeasuredHeight());
                return;
            case ScaleAlphaFromRightBottom:
                this.f25570a.setPivotX(this.f25570a.getMeasuredWidth());
                this.f25570a.setPivotY(this.f25570a.getMeasuredHeight());
                return;
            default:
                return;
        }
    }

    @Override // com.lxj.xpopup.p251a.PopupAnimator
    /* renamed from: b */
    public void mo10789b() {
        this.f25570a.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(XPopup.m10782c()).setInterpolator(new OvershootInterpolator(1.0f)).start();
    }

    @Override // com.lxj.xpopup.p251a.PopupAnimator
    /* renamed from: c */
    public void mo10788c() {
        this.f25570a.animate().scaleX(0.0f).scaleY(0.0f).alpha(0.0f).setDuration(XPopup.m10782c()).setInterpolator(new FastOutSlowInInterpolator()).start();
    }
}
