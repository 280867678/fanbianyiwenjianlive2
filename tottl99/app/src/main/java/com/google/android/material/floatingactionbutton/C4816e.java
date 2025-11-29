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
import androidx.core.content.C0453b;
import java.util.ArrayList;
import p006b.p028g.p037k.C1063h;
import p063c.p118i.p119a.p166b.C2532c;
import p063c.p118i.p119a.p166b.p178w.C2578b;
import p063c.p118i.p119a.p166b.p179x.AbstractC2580b;
import p063c.p118i.p119a.p166b.p180y.C2588h;
import p063c.p118i.p119a.p166b.p180y.C2596m;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.floatingactionbutton.e */
/* loaded from: classes.dex */
public class C4816e extends C4803d {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.floatingactionbutton.e$a */
    /* loaded from: classes.dex */
    public static class C4817a extends C2588h {
        C4817a(C2596m c2596m) {
            super(c2596m);
        }

        @Override // p063c.p118i.p119a.p166b.p180y.C2588h, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4816e(FloatingActionButton floatingActionButton, AbstractC2580b abstractC2580b) {
        super(floatingActionButton, abstractC2580b);
    }

    /* renamed from: j0 */
    private Animator m21498j0(float f, float f2) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.f18704F, "elevation", f).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f18704F, View.TRANSLATION_Z, f2).setDuration(100L));
        animatorSet.setInterpolator(C4803d.f18692a);
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.C4803d
    /* renamed from: A */
    public void mo17326A() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.C4803d
    /* renamed from: C */
    public void mo17328C() {
        mo17359f0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.C4803d
    /* renamed from: E */
    public void mo17330E(int[] iArr) {
        FloatingActionButton floatingActionButton;
        if (Build.VERSION.SDK_INT == 21) {
            float f = 0.0f;
            if (this.f18704F.isEnabled()) {
                this.f18704F.setElevation(this.f18718o);
                if (this.f18704F.isPressed()) {
                    floatingActionButton = this.f18704F;
                    f = this.f18720q;
                } else if (this.f18704F.isFocused() || this.f18704F.isHovered()) {
                    floatingActionButton = this.f18704F;
                    f = this.f18719p;
                }
                floatingActionButton.setTranslationZ(f);
            }
            this.f18704F.setElevation(0.0f);
            floatingActionButton = this.f18704F;
            floatingActionButton.setTranslationZ(f);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C4803d
    /* renamed from: F */
    void mo17331F(float f, float f2, float f3) {
        int i = Build.VERSION.SDK_INT;
        if (i == 21) {
            this.f18704F.refreshDrawableState();
        } else {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(C4803d.f18693b, m21498j0(f, f3));
            stateListAnimator.addState(C4803d.f18694c, m21498j0(f, f2));
            stateListAnimator.addState(C4803d.f18695d, m21498j0(f, f2));
            stateListAnimator.addState(C4803d.f18696e, m21498j0(f, f2));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this.f18704F, "elevation", f).setDuration(0L));
            if (i >= 22 && i <= 24) {
                FloatingActionButton floatingActionButton = this.f18704F;
                arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
            }
            arrayList.add(ObjectAnimator.ofFloat(this.f18704F, View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(C4803d.f18692a);
            stateListAnimator.addState(C4803d.f18697f, animatorSet);
            stateListAnimator.addState(C4803d.f18698g, m21498j0(0.0f, 0.0f));
            this.f18704F.setStateListAnimator(stateListAnimator);
        }
        if (mo17351Z()) {
            mo17359f0();
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C4803d
    /* renamed from: K */
    boolean mo17336K() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.C4803d
    /* renamed from: V */
    public void mo17347V(ColorStateList colorStateList) {
        Drawable drawable = this.f18713j;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(C2578b.m12805d(colorStateList));
        } else {
            super.mo17347V(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C4803d
    /* renamed from: Z */
    boolean mo17351Z() {
        return this.f18705G.mo9275c() || !mo17352b0();
    }

    @Override // com.google.android.material.floatingactionbutton.C4803d
    /* renamed from: d0 */
    void mo17355d0() {
    }

    /* renamed from: i0 */
    C4800c mo17387i0(int i, ColorStateList colorStateList) {
        Context context = this.f18704F.getContext();
        C4800c c4800c = new C4800c((C2596m) C1063h.m5965c(this.f18711h));
        c4800c.mo17313e(C0453b.m2466b(context, C2532c.f10920f), C0453b.m2466b(context, C2532c.f10919e), C0453b.m2466b(context, C2532c.f10917c), C0453b.m2466b(context, C2532c.f10918d));
        c4800c.mo17311d(i);
        c4800c.mo17310c(colorStateList);
        return c4800c;
    }

    @Override // com.google.android.material.floatingactionbutton.C4803d
    /* renamed from: j */
    C2588h mo17361j() {
        return new C4817a((C2596m) C1063h.m5965c(this.f18711h));
    }

    @Override // com.google.android.material.floatingactionbutton.C4803d
    /* renamed from: n */
    public float mo17363n() {
        return this.f18704F.getElevation();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.C4803d
    /* renamed from: s */
    public void mo17367s(Rect rect) {
        if (this.f18705G.mo9275c()) {
            super.mo17367s(rect);
            return;
        }
        int sizeDimension = !mo17352b0() ? (this.f18721r - this.f18704F.getSizeDimension()) / 2 : 0;
        rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.C4803d
    /* renamed from: x */
    public void mo17372x(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        Drawable drawable;
        C2588h mo17361j = mo17361j();
        this.f18712i = mo17361j;
        mo17361j.setTintList(colorStateList);
        if (mode != null) {
            this.f18712i.setTintMode(mode);
        }
        this.f18712i.mo9296P(this.f18704F.getContext());
        if (i > 0) {
            this.f18714k = mo17387i0(i, colorStateList);
            drawable = new LayerDrawable(new Drawable[]{(Drawable) C1063h.m5965c(this.f18714k), (Drawable) C1063h.m5965c(this.f18712i)});
        } else {
            this.f18714k = null;
            drawable = this.f18712i;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(C2578b.m12805d(colorStateList2), drawable, null);
        this.f18713j = rippleDrawable;
        this.f18715l = rippleDrawable;
    }
}
