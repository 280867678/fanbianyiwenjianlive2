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
import p006b.p028g.p037k.C1089h;
import p063c.p120j.p121a.p168b.C2574c;
import p063c.p120j.p121a.p168b.p180w.C2620b;
import p063c.p120j.p121a.p168b.p181x.AbstractC2622b;
import p063c.p120j.p121a.p168b.p182y.C2630h;
import p063c.p120j.p121a.p168b.p182y.C2638m;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.floatingactionbutton.e */
/* loaded from: classes.dex */
public class C4913e extends C4900d {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.floatingactionbutton.e$a */
    /* loaded from: classes.dex */
    public static class C4914a extends C2630h {
        C4914a(C2638m c2638m) {
            super(c2638m);
        }

        @Override // p063c.p120j.p121a.p168b.p182y.C2630h, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4913e(FloatingActionButton floatingActionButton, AbstractC2622b abstractC2622b) {
        super(floatingActionButton, abstractC2622b);
    }

    /* renamed from: j0 */
    private Animator m10417j0(float f, float f2) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.f18890F, "elevation", f).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f18890F, View.TRANSLATION_Z, f2).setDuration(100L));
        animatorSet.setInterpolator(C4900d.f18878a);
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.C4900d
    /* renamed from: A */
    public void mo10427A() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.C4900d
    /* renamed from: C */
    public void mo10426C() {
        m10453f0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.C4900d
    /* renamed from: E */
    public void mo10425E(int[] iArr) {
        FloatingActionButton floatingActionButton;
        if (Build.VERSION.SDK_INT == 21) {
            float f = 0.0f;
            if (this.f18890F.isEnabled()) {
                this.f18890F.setElevation(this.f18904o);
                if (this.f18890F.isPressed()) {
                    floatingActionButton = this.f18890F;
                    f = this.f18906q;
                } else if (this.f18890F.isFocused() || this.f18890F.isHovered()) {
                    floatingActionButton = this.f18890F;
                    f = this.f18905p;
                }
                floatingActionButton.setTranslationZ(f);
            }
            this.f18890F.setElevation(0.0f);
            floatingActionButton = this.f18890F;
            floatingActionButton.setTranslationZ(f);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C4900d
    /* renamed from: F */
    void mo10424F(float f, float f2, float f3) {
        int i = Build.VERSION.SDK_INT;
        if (i == 21) {
            this.f18890F.refreshDrawableState();
        } else {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(C4900d.f18879b, m10417j0(f, f3));
            stateListAnimator.addState(C4900d.f18880c, m10417j0(f, f2));
            stateListAnimator.addState(C4900d.f18881d, m10417j0(f, f2));
            stateListAnimator.addState(C4900d.f18882e, m10417j0(f, f2));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this.f18890F, "elevation", f).setDuration(0L));
            if (i >= 22 && i <= 24) {
                FloatingActionButton floatingActionButton = this.f18890F;
                arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
            }
            arrayList.add(ObjectAnimator.ofFloat(this.f18890F, View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(C4900d.f18878a);
            stateListAnimator.addState(C4900d.f18883f, animatorSet);
            stateListAnimator.addState(C4900d.f18884g, m10417j0(0.0f, 0.0f));
            this.f18890F.setStateListAnimator(stateListAnimator);
        }
        if (mo10421Z()) {
            m10453f0();
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C4900d
    /* renamed from: K */
    boolean mo10423K() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.C4900d
    /* renamed from: V */
    public void mo10422V(ColorStateList colorStateList) {
        Drawable drawable = this.f18899j;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(C2620b.m17625d(colorStateList));
        } else {
            super.mo10422V(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C4900d
    /* renamed from: Z */
    boolean mo10421Z() {
        return this.f18891G.mo10497c() || !m10460b0();
    }

    @Override // com.google.android.material.floatingactionbutton.C4900d
    /* renamed from: d0 */
    void mo10420d0() {
    }

    /* renamed from: i0 */
    C4897c m10419i0(int i, ColorStateList colorStateList) {
        Context context = this.f18890F.getContext();
        C4897c c4897c = new C4897c((C2638m) C1089h.m22896c(this.f18897h));
        c4897c.m10484e(C0464b.m25682b(context, C2574c.f10954f), C0464b.m25682b(context, C2574c.f10953e), C0464b.m25682b(context, C2574c.f10951c), C0464b.m25682b(context, C2574c.f10952d));
        c4897c.m10485d(i);
        c4897c.m10486c(colorStateList);
        return c4897c;
    }

    @Override // com.google.android.material.floatingactionbutton.C4900d
    /* renamed from: j */
    C2630h mo10418j() {
        return new C4914a((C2638m) C1089h.m22896c(this.f18897h));
    }

    @Override // com.google.android.material.floatingactionbutton.C4900d
    /* renamed from: n */
    public float mo10416n() {
        return this.f18890F.getElevation();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.C4900d
    /* renamed from: s */
    public void mo10415s(Rect rect) {
        if (this.f18891G.mo10497c()) {
            super.mo10415s(rect);
            return;
        }
        int sizeDimension = !m10460b0() ? (this.f18907r - this.f18890F.getSizeDimension()) / 2 : 0;
        rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.C4900d
    /* renamed from: x */
    public void mo10414x(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        Drawable drawable;
        C2630h mo10418j = mo10418j();
        this.f18898i = mo10418j;
        mo10418j.setTintList(colorStateList);
        if (mode != null) {
            this.f18898i.setTintMode(mode);
        }
        this.f18898i.m17603P(this.f18890F.getContext());
        if (i > 0) {
            this.f18900k = m10419i0(i, colorStateList);
            drawable = new LayerDrawable(new Drawable[]{(Drawable) C1089h.m22896c(this.f18900k), (Drawable) C1089h.m22896c(this.f18898i)});
        } else {
            this.f18900k = null;
            drawable = this.f18898i;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(C2620b.m17625d(colorStateList2), drawable, null);
        this.f18899j = rippleDrawable;
        this.f18901l = rippleDrawable;
    }
}
