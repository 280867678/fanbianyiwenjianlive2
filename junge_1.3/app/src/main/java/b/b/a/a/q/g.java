package b.b.a.a.q;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import b.b.a.a.w.b;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class g extends d {
    public g(FloatingActionButton floatingActionButton, b bVar) {
        super(floatingActionButton, bVar);
    }

    @Override // b.b.a.a.q.d
    public float c() {
        return this.s.getElevation();
    }

    @Override // b.b.a.a.q.d
    public void d(Rect rect) {
        if (FloatingActionButton.this.k) {
            super.d(rect);
            return;
        }
        int i = 0;
        if (!r()) {
            i = (0 - this.s.getSizeDimension()) / 2;
        }
        rect.set(i, i, i, i);
    }

    @Override // b.b.a.a.q.d
    public void g() {
    }

    @Override // b.b.a.a.q.d
    public void h() {
        t();
        throw null;
    }

    @Override // b.b.a.a.q.d
    public void i(int[] iArr) {
        FloatingActionButton floatingActionButton;
        if (Build.VERSION.SDK_INT == 21) {
            float f2 = 0.0f;
            if (this.s.isEnabled()) {
                this.s.setElevation(this.f2222d);
                if (this.s.isPressed()) {
                    floatingActionButton = this.s;
                    f2 = this.f2224f;
                } else if (this.s.isFocused() || this.s.isHovered()) {
                    floatingActionButton = this.s;
                    f2 = this.f2223e;
                }
                floatingActionButton.setTranslationZ(f2);
            }
            this.s.setElevation(0.0f);
            floatingActionButton = this.s;
            floatingActionButton.setTranslationZ(f2);
        }
    }

    @Override // b.b.a.a.q.d
    public void j(float f2, float f3, float f4) {
        int i = Build.VERSION.SDK_INT;
        if (i == 21) {
            this.s.refreshDrawableState();
        } else {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(d.A, u(f2, f4));
            stateListAnimator.addState(d.B, u(f2, f3));
            stateListAnimator.addState(d.C, u(f2, f3));
            stateListAnimator.addState(d.D, u(f2, f3));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this.s, "elevation", f2).setDuration(0L));
            if (i >= 22 && i <= 24) {
                FloatingActionButton floatingActionButton = this.s;
                arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
            }
            arrayList.add(ObjectAnimator.ofFloat(this.s, View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(d.z);
            stateListAnimator.addState(d.E, animatorSet);
            stateListAnimator.addState(d.F, u(0.0f, 0.0f));
            this.s.setStateListAnimator(stateListAnimator);
        }
        if (p()) {
            t();
            throw null;
        }
    }

    @Override // b.b.a.a.q.d
    public boolean m() {
        return false;
    }

    @Override // b.b.a.a.q.d
    public void o(ColorStateList colorStateList) {
    }

    @Override // b.b.a.a.q.d
    public boolean p() {
        return FloatingActionButton.this.k || !r();
    }

    @Override // b.b.a.a.q.d
    public void s() {
    }

    public final Animator u(float f2, float f3) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.s, "elevation", f2).setDuration(0L)).with(ObjectAnimator.ofFloat(this.s, View.TRANSLATION_Z, f3).setDuration(100L));
        animatorSet.setInterpolator(d.z);
        return animatorSet;
    }
}
