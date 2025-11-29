package tencent.p311j8;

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
import android.view.View;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.Objects;
import tencent.p179f0.ContextCompat;
import tencent.p497p8.RippleUtils;
import tencent.p528q8.ShadowViewDelegate;
import tencent.p559r8.MaterialShapeDrawable;
import tencent.p559r8.ShapeAppearanceModel;

/* renamed from: tencent.j8.k */
/* loaded from: classes.dex */
public class FloatingActionButtonImplLollipop extends C2606h {

    /* compiled from: FloatingActionButtonImplLollipop.java */
    /* renamed from: tencent.j8.k$a */
    /* loaded from: classes.dex */
    public static class C2617a extends MaterialShapeDrawable {
        public C2617a(ShapeAppearanceModel lVar) {
            super(lVar);
        }

        @Override // tencent.p559r8.MaterialShapeDrawable, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }
    }

    public FloatingActionButtonImplLollipop(FloatingActionButton floatingActionButton, ShadowViewDelegate bVar) {
        super(floatingActionButton, bVar);
    }

    @Override // tencent.p311j8.C2606h
    /* renamed from: d */
    public float mo7780d() {
        return this.f11666y.getElevation();
    }

    @Override // tencent.p311j8.C2606h
    /* renamed from: e */
    public void mo7779e(Rect rect) {
        if (FloatingActionButton.this.f2223l) {
            super.mo7779e(rect);
        } else if (!m7786u()) {
            int sizeDimension = (this.f11652k - this.f11666y.getSizeDimension()) / 2;
            rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
        } else {
            rect.set(0, 0, 0, 0);
        }
    }

    @Override // tencent.p311j8.C2606h
    /* renamed from: f */
    public void mo7778f(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        Drawable drawable;
        ShapeAppearanceModel lVar = this.f11642a;
        Objects.requireNonNull(lVar);
        C2617a aVar = new C2617a(lVar);
        this.f11643b = aVar;
        aVar.setTintList(colorStateList);
        if (mode != null) {
            this.f11643b.setTintMode(mode);
        }
        this.f11643b.m3865n(this.f11666y.getContext());
        if (i > 0) {
            Context context = this.f11666y.getContext();
            ShapeAppearanceModel lVar2 = this.f11642a;
            Objects.requireNonNull(lVar2);
            BorderDrawable cVar = new BorderDrawable(lVar2);
            Object obj = ContextCompat.f8603a;
            int color = context.getColor(R.color.design_fab_stroke_top_outer_color);
            int color2 = context.getColor(R.color.design_fab_stroke_top_inner_color);
            int color3 = context.getColor(R.color.design_fab_stroke_end_inner_color);
            int color4 = context.getColor(R.color.design_fab_stroke_end_outer_color);
            cVar.f11614i = color;
            cVar.f11615j = color2;
            cVar.f11616k = color3;
            cVar.f11617l = color4;
            float f = i;
            if (cVar.f11613h != f) {
                cVar.f11613h = f;
                cVar.f11607b.setStrokeWidth(f * 1.3333f);
                cVar.f11619n = true;
                cVar.invalidateSelf();
            }
            cVar.m7797b(colorStateList);
            this.f11645d = cVar;
            BorderDrawable cVar2 = this.f11645d;
            Objects.requireNonNull(cVar2);
            MaterialShapeDrawable hVar = this.f11643b;
            Objects.requireNonNull(hVar);
            drawable = new LayerDrawable(new Drawable[]{cVar2, hVar});
        } else {
            this.f11645d = null;
            drawable = this.f11643b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(RippleUtils.m4939c(colorStateList2), drawable, null);
        this.f11644c = rippleDrawable;
        this.f11646e = rippleDrawable;
    }

    @Override // tencent.p311j8.C2606h
    /* renamed from: i */
    public void mo7777i() {
    }

    @Override // tencent.p311j8.C2606h
    /* renamed from: j */
    public void mo7776j() {
        m7785w();
    }

    @Override // tencent.p311j8.C2606h
    /* renamed from: k */
    public void mo7775k(int[] iArr) {
    }

    @Override // tencent.p311j8.C2606h
    /* renamed from: l */
    public void mo7774l(float f, float f2, float f3) {
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(C2606h.f11631G, m7769y(f, f3));
        stateListAnimator.addState(C2606h.f11632H, m7769y(f, f2));
        stateListAnimator.addState(C2606h.f11633I, m7769y(f, f2));
        stateListAnimator.addState(C2606h.f11634J, m7769y(f, f2));
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.f11666y, "elevation", f).setDuration(0L));
        arrayList.add(ObjectAnimator.ofFloat(this.f11666y, View.TRANSLATION_Z, 0.0f).setDuration(100L));
        animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
        animatorSet.setInterpolator(C2606h.f11630F);
        stateListAnimator.addState(C2606h.f11635K, animatorSet);
        stateListAnimator.addState(C2606h.f11636L, m7769y(0.0f, 0.0f));
        this.f11666y.setStateListAnimator(stateListAnimator);
        if (mo7771s()) {
            m7785w();
        }
    }

    @Override // tencent.p311j8.C2606h
    /* renamed from: o */
    public boolean mo7773o() {
        return false;
    }

    @Override // tencent.p311j8.C2606h
    /* renamed from: q */
    public void mo7772q(ColorStateList colorStateList) {
        Drawable drawable = this.f11644c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(RippleUtils.m4939c(colorStateList));
        } else if (drawable != null) {
            drawable.setTintList(RippleUtils.m4939c(colorStateList));
        }
    }

    @Override // tencent.p311j8.C2606h
    /* renamed from: s */
    public boolean mo7771s() {
        return FloatingActionButton.this.f2223l || !m7786u();
    }

    @Override // tencent.p311j8.C2606h
    /* renamed from: v */
    public void mo7770v() {
    }

    /* renamed from: y */
    public final Animator m7769y(float f, float f2) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.f11666y, "elevation", f).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f11666y, View.TRANSLATION_Z, f2).setDuration(100L));
        animatorSet.setInterpolator(C2606h.f11630F);
        return animatorSet;
    }
}
