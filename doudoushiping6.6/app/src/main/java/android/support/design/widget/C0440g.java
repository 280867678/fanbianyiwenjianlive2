package android.support.design.widget;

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
import android.support.annotation.AbstractC0213ak;
import android.support.p019v4.graphics.drawable.DrawableCompat;
import android.view.View;
import java.util.ArrayList;

@AbstractC0213ak(m72229a = 21)
/* renamed from: android.support.design.widget.g */
/* loaded from: classes3.dex */
class C0440g extends C0431f {

    /* renamed from: v */
    private InsetDrawable f1582v;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // android.support.design.widget.C0431f
    /* renamed from: a */
    public void mo71193a(int[] iArr) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // android.support.design.widget.C0431f
    /* renamed from: b */
    public void mo71192b() {
    }

    @Override // android.support.design.widget.C0431f
    /* renamed from: h */
    boolean mo71189h() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0440g(VisibilityAwareImageButton visibilityAwareImageButton, AbstractC0443i iVar) {
        super(visibilityAwareImageButton, iVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // android.support.design.widget.C0431f
    /* renamed from: a */
    public void mo71195a(ColorStateList colorStateList, PorterDuff.Mode mode, int i, int i2) {
        Drawable drawable;
        this.f1555i = DrawableCompat.wrap(m71207k());
        DrawableCompat.setTintList(this.f1555i, colorStateList);
        if (mode != null) {
            DrawableCompat.setTintMode(this.f1555i, mode);
        }
        if (i2 > 0) {
            this.f1557k = m71220a(i2, colorStateList);
            drawable = new LayerDrawable(new Drawable[]{this.f1557k, this.f1555i});
        } else {
            this.f1557k = null;
            drawable = this.f1555i;
        }
        this.f1556j = new RippleDrawable(ColorStateList.valueOf(i), drawable, null);
        this.f1558l = this.f1556j;
        this.f1562u.mo71167a(this.f1556j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // android.support.design.widget.C0431f
    /* renamed from: a */
    public void mo71196a(int i) {
        if (this.f1556j instanceof RippleDrawable) {
            ((RippleDrawable) this.f1556j).setColor(ColorStateList.valueOf(i));
        } else {
            super.mo71196a(i);
        }
    }

    @Override // android.support.design.widget.C0431f
    /* renamed from: a */
    void mo71197a(float f, float f2) {
        if (Build.VERSION.SDK_INT != 21) {
            StateListAnimator stateListAnimator = new StateListAnimator();
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(ObjectAnimator.ofFloat(this.f1561t, "elevation", f).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f1561t, View.TRANSLATION_Z, f2).setDuration(100L));
            animatorSet.setInterpolator(f1542a);
            stateListAnimator.addState(f1549p, animatorSet);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.play(ObjectAnimator.ofFloat(this.f1561t, "elevation", f).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f1561t, View.TRANSLATION_Z, f2).setDuration(100L));
            animatorSet2.setInterpolator(f1542a);
            stateListAnimator.addState(f1550q, animatorSet2);
            AnimatorSet animatorSet3 = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this.f1561t, "elevation", f).setDuration(0L));
            if (Build.VERSION.SDK_INT >= 22 && Build.VERSION.SDK_INT <= 24) {
                arrayList.add(ObjectAnimator.ofFloat(this.f1561t, View.TRANSLATION_Z, this.f1561t.getTranslationZ()).setDuration(100L));
            }
            arrayList.add(ObjectAnimator.ofFloat(this.f1561t, View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet3.playSequentially((Animator[]) arrayList.toArray(new ObjectAnimator[0]));
            animatorSet3.setInterpolator(f1542a);
            stateListAnimator.addState(f1551r, animatorSet3);
            AnimatorSet animatorSet4 = new AnimatorSet();
            animatorSet4.play(ObjectAnimator.ofFloat(this.f1561t, "elevation", 0.0f).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f1561t, View.TRANSLATION_Z, 0.0f).setDuration(0L));
            animatorSet4.setInterpolator(f1542a);
            stateListAnimator.addState(f1552s, animatorSet4);
            this.f1561t.setStateListAnimator(stateListAnimator);
        } else if (this.f1561t.isEnabled()) {
            this.f1561t.setElevation(f);
            if (this.f1561t.isFocused() || this.f1561t.isPressed()) {
                this.f1561t.setTranslationZ(f2);
            } else {
                this.f1561t.setTranslationZ(0.0f);
            }
        } else {
            this.f1561t.setElevation(0.0f);
            this.f1561t.setTranslationZ(0.0f);
        }
        if (this.f1562u.mo71166b()) {
            m71211e();
        }
    }

    @Override // android.support.design.widget.C0431f
    /* renamed from: a */
    public float mo71198a() {
        return this.f1561t.getElevation();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // android.support.design.widget.C0431f
    /* renamed from: d */
    public void mo71190d() {
        m71211e();
    }

    @Override // android.support.design.widget.C0431f
    /* renamed from: b */
    void mo71191b(Rect rect) {
        if (this.f1562u.mo71166b()) {
            this.f1582v = new InsetDrawable(this.f1556j, rect.left, rect.top, rect.right, rect.bottom);
            this.f1562u.mo71167a(this.f1582v);
            return;
        }
        this.f1562u.mo71167a(this.f1556j);
    }

    @Override // android.support.design.widget.C0431f
    /* renamed from: i */
    C0427b mo71188i() {
        return new C0428c();
    }

    @Override // android.support.design.widget.C0431f
    /* renamed from: l */
    GradientDrawable mo71187l() {
        return new C0441a();
    }

    @Override // android.support.design.widget.C0431f
    /* renamed from: a */
    void mo71194a(Rect rect) {
        if (this.f1562u.mo71166b()) {
            float a = this.f1562u.mo71169a();
            float a2 = mo71198a() + this.f1560n;
            int ceil = (int) Math.ceil(C0442h.m71177b(a2, a, false));
            int ceil2 = (int) Math.ceil(C0442h.m71183a(a2, a, false));
            rect.set(ceil, ceil2, ceil, ceil2);
            return;
        }
        rect.set(0, 0, 0, 0);
    }

    /* renamed from: android.support.design.widget.g$a */
    /* loaded from: classes3.dex */
    static class C0441a extends GradientDrawable {
        @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }

        C0441a() {
        }
    }
}
