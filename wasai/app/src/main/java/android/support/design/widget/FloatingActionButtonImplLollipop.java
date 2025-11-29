package android.support.design.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.support.design.p021f.RippleUtils;
import android.view.View;
import java.util.ArrayList;

/* renamed from: android.support.design.widget.f */
/* loaded from: classes.dex */
class FloatingActionButtonImplLollipop extends FloatingActionButtonImpl {

    /* renamed from: x */
    private InsetDrawable f1457x;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // android.support.design.widget.FloatingActionButtonImpl
    /* renamed from: g */
    public void mo25008g() {
    }

    @Override // android.support.design.widget.FloatingActionButtonImpl
    /* renamed from: m */
    boolean mo25006m() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FloatingActionButtonImplLollipop(VisibilityAwareImageButton rVar, ShadowViewDelegate kVar) {
        super(rVar, kVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // android.support.design.widget.FloatingActionButtonImpl
    /* renamed from: b */
    public void mo25010b(ColorStateList colorStateList) {
        if (this.f1428h instanceof RippleDrawable) {
            ((RippleDrawable) this.f1428h).setColor(RippleUtils.m25511a(colorStateList));
        } else {
            super.mo25010b(colorStateList);
        }
    }

    @Override // android.support.design.widget.FloatingActionButtonImpl
    /* renamed from: a */
    void mo25013a(float f, float f2, float f3) {
        if (Build.VERSION.SDK_INT == 21) {
            this.f1436v.refreshDrawableState();
        } else {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(f1408p, m25014a(f, f3));
            stateListAnimator.addState(f1409q, m25014a(f, f2));
            stateListAnimator.addState(f1410r, m25014a(f, f2));
            stateListAnimator.addState(f1411s, m25014a(f, f2));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this.f1436v, "elevation", f).setDuration(0L));
            if (Build.VERSION.SDK_INT >= 22 && Build.VERSION.SDK_INT <= 24) {
                arrayList.add(ObjectAnimator.ofFloat(this.f1436v, View.TRANSLATION_Z, this.f1436v.getTranslationZ()).setDuration(100L));
            }
            arrayList.add(ObjectAnimator.ofFloat(this.f1436v, View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(f1407a);
            stateListAnimator.addState(f1412t, animatorSet);
            stateListAnimator.addState(f1413u, m25014a(0.0f, 0.0f));
            this.f1436v.setStateListAnimator(stateListAnimator);
        }
        if (this.f1437w.mo24966b()) {
            m25029j();
        }
    }

    /* renamed from: a */
    private Animator m25014a(float f, float f2) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.f1436v, "elevation", f).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f1436v, View.TRANSLATION_Z, f2).setDuration(100L));
        animatorSet.setInterpolator(f1407a);
        return animatorSet;
    }

    @Override // android.support.design.widget.FloatingActionButtonImpl
    /* renamed from: a */
    public float mo25015a() {
        return this.f1436v.getElevation();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // android.support.design.widget.FloatingActionButtonImpl
    /* renamed from: i */
    public void mo25007i() {
        m25029j();
    }

    @Override // android.support.design.widget.FloatingActionButtonImpl
    /* renamed from: b */
    void mo25009b(Rect rect) {
        if (this.f1437w.mo24966b()) {
            this.f1457x = new InsetDrawable(this.f1428h, rect.left, rect.top, rect.right, rect.bottom);
            this.f1437w.mo24967a(this.f1457x);
            return;
        }
        this.f1437w.mo24967a(this.f1428h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // android.support.design.widget.FloatingActionButtonImpl
    /* renamed from: a */
    public void mo25011a(int[] iArr) {
        if (Build.VERSION.SDK_INT != 21) {
            return;
        }
        if (this.f1436v.isEnabled()) {
            this.f1436v.setElevation(this.f1431k);
            if (this.f1436v.isPressed()) {
                this.f1436v.setTranslationZ(this.f1433m);
            } else if (this.f1436v.isFocused() || this.f1436v.isHovered()) {
                this.f1436v.setTranslationZ(this.f1432l);
            } else {
                this.f1436v.setTranslationZ(0.0f);
            }
        } else {
            this.f1436v.setElevation(0.0f);
            this.f1436v.setTranslationZ(0.0f);
        }
    }

    @Override // android.support.design.widget.FloatingActionButtonImpl
    /* renamed from: a */
    void mo25012a(Rect rect) {
        if (this.f1437w.mo24966b()) {
            float a = this.f1437w.mo24969a();
            float a2 = mo25015a() + this.f1433m;
            int ceil = (int) Math.ceil(ShadowDrawableWrapper.m24972b(a2, a, false));
            int ceil2 = (int) Math.ceil(ShadowDrawableWrapper.m24976a(a2, a, false));
            rect.set(ceil, ceil2, ceil, ceil2);
            return;
        }
        rect.set(0, 0, 0, 0);
    }
}
