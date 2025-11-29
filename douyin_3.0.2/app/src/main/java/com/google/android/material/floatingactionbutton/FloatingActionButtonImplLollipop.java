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
import com.google.android.material.p208g.RippleUtils;
import com.google.android.material.p209h.ShadowDrawableWrapper;
import com.google.android.material.p209h.ShadowViewDelegate;
import java.util.ArrayList;

@RequiresApi(21)
/* renamed from: com.google.android.material.floatingactionbutton.b */
/* loaded from: classes.dex */
class FloatingActionButtonImplLollipop extends FloatingActionButtonImpl {

    /* renamed from: C */
    private InsetDrawable f22266C;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: g */
    public void mo14869g() {
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: m */
    boolean mo14867m() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FloatingActionButtonImplLollipop(VisibilityAwareImageButton visibilityAwareImageButton, ShadowViewDelegate bVar) {
        super(visibilityAwareImageButton, bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: a */
    public void mo14874a(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        Drawable drawable;
        this.f22241l = DrawableCompat.m35677g(m14888p());
        DrawableCompat.m35688a(this.f22241l, colorStateList);
        if (mode != null) {
            DrawableCompat.m35685a(this.f22241l, mode);
        }
        if (i > 0) {
            this.f22243n = m14914a(i, colorStateList);
            drawable = new LayerDrawable(new Drawable[]{this.f22243n, this.f22241l});
        } else {
            this.f22243n = null;
            drawable = this.f22241l;
        }
        this.f22242m = new RippleDrawable(RippleUtils.m14863a(colorStateList2), drawable, null);
        this.f22244o = this.f22242m;
        this.f22224B.mo14842a(this.f22242m);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: b */
    public void mo14871b(ColorStateList colorStateList) {
        if (this.f22242m instanceof RippleDrawable) {
            ((RippleDrawable) this.f22242m).setColor(RippleUtils.m14863a(colorStateList));
        } else {
            super.mo14871b(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: a */
    void mo14875a(float f, float f2, float f3) {
        if (Build.VERSION.SDK_INT == 21) {
            this.f22223A.refreshDrawableState();
        } else {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(f22217u, m14876a(f, f3));
            stateListAnimator.addState(f22218v, m14876a(f, f2));
            stateListAnimator.addState(f22219w, m14876a(f, f2));
            stateListAnimator.addState(f22220x, m14876a(f, f2));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this.f22223A, "elevation", f).setDuration(0L));
            if (Build.VERSION.SDK_INT >= 22 && Build.VERSION.SDK_INT <= 24) {
                arrayList.add(ObjectAnimator.ofFloat(this.f22223A, View.TRANSLATION_Z, this.f22223A.getTranslationZ()).setDuration(100L));
            }
            arrayList.add(ObjectAnimator.ofFloat(this.f22223A, View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(f22211a);
            stateListAnimator.addState(f22221y, animatorSet);
            stateListAnimator.addState(f22222z, m14876a(0.0f, 0.0f));
            this.f22223A.setStateListAnimator(stateListAnimator);
        }
        if (this.f22224B.mo14841b()) {
            m14892j();
        }
    }

    @NonNull
    /* renamed from: a */
    private Animator m14876a(float f, float f2) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.f22223A, "elevation", f).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f22223A, View.TRANSLATION_Z, f2).setDuration(100L));
        animatorSet.setInterpolator(f22211a);
        return animatorSet;
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: a */
    public float mo14877a() {
        return this.f22223A.getElevation();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: i */
    public void mo14868i() {
        m14892j();
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: b */
    void mo14870b(Rect rect) {
        if (this.f22224B.mo14841b()) {
            this.f22266C = new InsetDrawable(this.f22242m, rect.left, rect.top, rect.right, rect.bottom);
            this.f22224B.mo14842a(this.f22266C);
            return;
        }
        this.f22224B.mo14842a(this.f22242m);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: a */
    public void mo14872a(int[] iArr) {
        if (Build.VERSION.SDK_INT != 21) {
            return;
        }
        if (this.f22223A.isEnabled()) {
            this.f22223A.setElevation(this.f22245p);
            if (this.f22223A.isPressed()) {
                this.f22223A.setTranslationZ(this.f22247r);
            } else if (this.f22223A.isFocused() || this.f22223A.isHovered()) {
                this.f22223A.setTranslationZ(this.f22246q);
            } else {
                this.f22223A.setTranslationZ(0.0f);
            }
        } else {
            this.f22223A.setElevation(0.0f);
            this.f22223A.setTranslationZ(0.0f);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: n */
    CircularBorderDrawable mo14866n() {
        return new CircularBorderDrawableLollipop();
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: q */
    GradientDrawable mo14865q() {
        return new C3920a();
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: a */
    void mo14873a(Rect rect) {
        if (this.f22224B.mo14841b()) {
            float a = this.f22224B.mo14844a();
            float a2 = mo14877a() + this.f22247r;
            int ceil = (int) Math.ceil(ShadowDrawableWrapper.m14853b(a2, a, false));
            int ceil2 = (int) Math.ceil(ShadowDrawableWrapper.m14859a(a2, a, false));
            rect.set(ceil, ceil2, ceil, ceil2);
            return;
        }
        rect.set(0, 0, 0, 0);
    }

    /* compiled from: FloatingActionButtonImplLollipop.java */
    /* renamed from: com.google.android.material.floatingactionbutton.b$a */
    /* loaded from: classes.dex */
    static class C3920a extends GradientDrawable {
        @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }

        C3920a() {
        }
    }
}
