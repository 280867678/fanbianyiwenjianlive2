package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.view.View;
import androidx.core.content.C0464b;
import java.util.ArrayList;
import p006b.p028g.p037k.C1081h;
import p063c.p118i.p119a.p166b.C2550c;
import p063c.p118i.p119a.p166b.p178w.C2596b;
import p063c.p118i.p119a.p166b.p179x.AbstractC2598b;
import p063c.p118i.p119a.p166b.p180y.C2606h;
import p063c.p118i.p119a.p166b.p180y.C2614m;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.floatingactionbutton.e */
/* loaded from: classes.dex */
public class C4840e extends C4827d {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.floatingactionbutton.e$a */
    /* loaded from: classes.dex */
    public static class C4841a extends C2606h {
        C4841a(C2614m c2614m) {
            super(c2614m);
        }

        @Override // p063c.p118i.p119a.p166b.p180y.C2606h, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4840e(FloatingActionButton floatingActionButton, AbstractC2598b abstractC2598b) {
        super(floatingActionButton, abstractC2598b);
    }

    /* renamed from: j0 */
    private Animator m9507j0(float f, float f2) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.f18717F, "elevation", f).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f18717F, View.TRANSLATION_Z, f2).setDuration(100L));
        animatorSet.setInterpolator(C4827d.f18705a);
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.C4827d
    /* renamed from: A */
    public void mo9517A() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.C4827d
    /* renamed from: C */
    public void mo9516C() {
        m9543f0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.C4827d
    /* renamed from: E */
    public void mo9515E(int[] iArr) {
        FloatingActionButton floatingActionButton;
        if (Build.VERSION.SDK_INT == 21) {
            float f = 0.0f;
            if (this.f18717F.isEnabled()) {
                this.f18717F.setElevation(this.f18731o);
                if (this.f18717F.isPressed()) {
                    floatingActionButton = this.f18717F;
                    f = this.f18733q;
                } else if (this.f18717F.isFocused() || this.f18717F.isHovered()) {
                    floatingActionButton = this.f18717F;
                    f = this.f18732p;
                }
                floatingActionButton.setTranslationZ(f);
            }
            this.f18717F.setElevation(0.0f);
            floatingActionButton = this.f18717F;
            floatingActionButton.setTranslationZ(f);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C4827d
    /* renamed from: F */
    void mo9514F(float f, float f2, float f3) {
        int i = Build.VERSION.SDK_INT;
        if (i == 21) {
            this.f18717F.refreshDrawableState();
        } else {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(C4827d.f18706b, m9507j0(f, f3));
            stateListAnimator.addState(C4827d.f18707c, m9507j0(f, f2));
            stateListAnimator.addState(C4827d.f18708d, m9507j0(f, f2));
            stateListAnimator.addState(C4827d.f18709e, m9507j0(f, f2));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this.f18717F, "elevation", f).setDuration(0L));
            if (i >= 22 && i <= 24) {
                FloatingActionButton floatingActionButton = this.f18717F;
                arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
            }
            arrayList.add(ObjectAnimator.ofFloat(this.f18717F, View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(C4827d.f18705a);
            stateListAnimator.addState(C4827d.f18710f, animatorSet);
            stateListAnimator.addState(C4827d.f18711g, m9507j0(0.0f, 0.0f));
            this.f18717F.setStateListAnimator(stateListAnimator);
        }
        if (mo9511Z()) {
            m9543f0();
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C4827d
    /* renamed from: K */
    boolean mo9513K() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.C4827d
    /* renamed from: V */
    public void mo9512V(ColorStateList colorStateList) {
        Drawable drawable = this.f18726j;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(C2596b.m16618d(colorStateList));
        } else {
            super.mo9512V(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C4827d
    /* renamed from: Z */
    boolean mo9511Z() {
        return this.f18718G.mo9587c() || !m9550b0();
    }

    @Override // com.google.android.material.floatingactionbutton.C4827d
    /* renamed from: d0 */
    void mo9510d0() {
    }

    /* renamed from: i0 */
    C4824c m9509i0(int i, ColorStateList colorStateList) {
        Context context = this.f18717F.getContext();
        C4824c c4824c = new C4824c((C2614m) C1081h.m21851c(this.f18724h));
        c4824c.m9574e(C0464b.m24647b(context, C2550c.f10926f), C0464b.m24647b(context, C2550c.f10925e), C0464b.m24647b(context, C2550c.f10923c), C0464b.m24647b(context, C2550c.f10924d));
        c4824c.m9575d(i);
        c4824c.m9576c(colorStateList);
        return c4824c;
    }

    @Override // com.google.android.material.floatingactionbutton.C4827d
    /* renamed from: j */
    C2606h mo9508j() {
        return new C4841a((C2614m) C1081h.m21851c(this.f18724h));
    }

    @Override // com.google.android.material.floatingactionbutton.C4827d
    /* renamed from: n */
    public float mo9506n() {
        return this.f18717F.getElevation();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.C4827d
    /* renamed from: s */
    public void mo9505s(Rect rect) {
        if (this.f18718G.mo9587c()) {
            super.mo9505s(rect);
            return;
        }
        int sizeDimension = !m9550b0() ? (this.f18734r - this.f18717F.getSizeDimension()) / 2 : 0;
        rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.C4827d
    /* renamed from: x */
    public void mo9504x(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        Drawable drawable;
        C2606h mo9508j = mo9508j();
        this.f18725i = mo9508j;
        mo9508j.setTintList(colorStateList);
        if (mode != null) {
            this.f18725i.setTintMode(mode);
        }
        this.f18725i.m16596P(this.f18717F.getContext());
        if (i > 0) {
            this.f18727k = m9509i0(i, colorStateList);
            drawable = new LayerDrawable(new Drawable[]{(Drawable) C1081h.m21851c(this.f18727k), (Drawable) C1081h.m21851c(this.f18725i)});
        } else {
            this.f18727k = null;
            drawable = this.f18725i;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(C2596b.m16618d(colorStateList2), drawable, null);
        this.f18726j = rippleDrawable;
        this.f18728l = rippleDrawable;
    }
}
