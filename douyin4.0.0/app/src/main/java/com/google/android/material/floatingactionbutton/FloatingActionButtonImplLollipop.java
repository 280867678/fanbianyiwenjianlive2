package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.drawable.DrawableCompat;
import com.google.android.material.internal.CircularBorderDrawable;
import com.google.android.material.internal.CircularBorderDrawableLollipop;
import com.google.android.material.internal.VisibilityAwareImageButton;
import com.google.android.material.p228g.RippleUtils;
import com.google.android.material.p229h.ShadowDrawableWrapper;
import com.google.android.material.p229h.ShadowViewDelegate;
import java.util.ArrayList;

@RequiresApi(21)
/* renamed from: com.google.android.material.floatingactionbutton.b */
/* loaded from: classes.dex */
class FloatingActionButtonImplLollipop extends FloatingActionButtonImpl {

    /* renamed from: C */
    private InsetDrawable f24292C;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: g */
    public void mo17454g() {
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: m */
    boolean mo17452m() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FloatingActionButtonImplLollipop(VisibilityAwareImageButton visibilityAwareImageButton, ShadowViewDelegate bVar) {
        super(visibilityAwareImageButton, bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: a */
    public void mo17459a(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        Drawable drawable;
        this.f24267l = DrawableCompat.m39476g(m17473p());
        DrawableCompat.m39487a(this.f24267l, colorStateList);
        if (mode != null) {
            DrawableCompat.m39484a(this.f24267l, mode);
        }
        if (i > 0) {
            this.f24269n = m17499a(i, colorStateList);
            drawable = new LayerDrawable(new Drawable[]{this.f24269n, this.f24267l});
        } else {
            this.f24269n = null;
            drawable = this.f24267l;
        }
        this.f24268m = new RippleDrawable(RippleUtils.m17448a(colorStateList2), drawable, null);
        this.f24270o = this.f24268m;
        this.f24250B.mo17427a(this.f24268m);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: b */
    public void mo17456b(ColorStateList colorStateList) {
        if (this.f24268m instanceof RippleDrawable) {
            ((RippleDrawable) this.f24268m).setColor(RippleUtils.m17448a(colorStateList));
        } else {
            super.mo17456b(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: a */
    void mo17460a(float f, float f2, float f3) {
        if (Build.VERSION.SDK_INT == 21) {
            this.f24249A.refreshDrawableState();
        } else {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(f24243u, m17461a(f, f3));
            stateListAnimator.addState(f24244v, m17461a(f, f2));
            stateListAnimator.addState(f24245w, m17461a(f, f2));
            stateListAnimator.addState(f24246x, m17461a(f, f2));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this.f24249A, "elevation", f).setDuration(0L));
            if (Build.VERSION.SDK_INT >= 22 && Build.VERSION.SDK_INT <= 24) {
                arrayList.add(ObjectAnimator.ofFloat(this.f24249A, View.TRANSLATION_Z, this.f24249A.getTranslationZ()).setDuration(100L));
            }
            arrayList.add(ObjectAnimator.ofFloat(this.f24249A, View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(f24237a);
            stateListAnimator.addState(f24247y, animatorSet);
            stateListAnimator.addState(f24248z, m17461a(0.0f, 0.0f));
            this.f24249A.setStateListAnimator(stateListAnimator);
        }
        if (this.f24250B.mo17426b()) {
            m17477j();
        }
    }

    @NonNull
    /* renamed from: a */
    private Animator m17461a(float f, float f2) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.f24249A, "elevation", f).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f24249A, View.TRANSLATION_Z, f2).setDuration(100L));
        animatorSet.setInterpolator(f24237a);
        return animatorSet;
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: a */
    public float mo17462a() {
        return this.f24249A.getElevation();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: i */
    public void mo17453i() {
        m17477j();
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: b */
    void mo17455b(Rect rect) {
        if (this.f24250B.mo17426b()) {
            this.f24292C = new InsetDrawable(this.f24268m, rect.left, rect.top, rect.right, rect.bottom);
            this.f24250B.mo17427a(this.f24292C);
            return;
        }
        this.f24250B.mo17427a(this.f24268m);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: a */
    public void mo17457a(int[] iArr) {
        if (Build.VERSION.SDK_INT != 21) {
            return;
        }
        if (this.f24249A.isEnabled()) {
            this.f24249A.setElevation(this.f24271p);
            if (this.f24249A.isPressed()) {
                this.f24249A.setTranslationZ(this.f24273r);
            } else if (this.f24249A.isFocused() || this.f24249A.isHovered()) {
                this.f24249A.setTranslationZ(this.f24272q);
            } else {
                this.f24249A.setTranslationZ(0.0f);
            }
        } else {
            this.f24249A.setElevation(0.0f);
            this.f24249A.setTranslationZ(0.0f);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: n */
    CircularBorderDrawable mo17451n() {
        return new CircularBorderDrawableLollipop();
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: q */
    GradientDrawable mo17450q() {
        return new C4283a();
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: a */
    void mo17458a(Rect rect) {
        if (this.f24250B.mo17426b()) {
            float a = this.f24250B.mo17429a();
            float a2 = mo17462a() + this.f24273r;
            int ceil = (int) Math.ceil(ShadowDrawableWrapper.m17438b(a2, a, false));
            int ceil2 = (int) Math.ceil(ShadowDrawableWrapper.m17444a(a2, a, false));
            rect.set(ceil, ceil2, ceil, ceil2);
            return;
        }
        rect.set(0, 0, 0, 0);
    }

    /* compiled from: FloatingActionButtonImplLollipop.java */
    /* renamed from: com.google.android.material.floatingactionbutton.b$a */
    /* loaded from: classes.dex */
    static class C4283a extends GradientDrawable {
        @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }

        C4283a() {
        }
    }
}
