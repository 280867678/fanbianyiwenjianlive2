package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Property;
import java.util.ArrayList;
import java.util.List;
import p006b.p059r.p060a.p061a.AbstractC1325b;
import p063c.p118i.p119a.p166b.p168m.C2542a;

/* renamed from: com.google.android.material.progressindicator.g */
/* loaded from: classes.dex */
public abstract class AbstractC4891g extends Drawable implements Animatable {

    /* renamed from: a */
    private static final Property<AbstractC4891g, Float> f19015a = new C4894c(Float.class, "growFraction");

    /* renamed from: b */
    final Context f19016b;

    /* renamed from: c */
    final AbstractC4881b f19017c;

    /* renamed from: e */
    private ValueAnimator f19019e;

    /* renamed from: f */
    private ValueAnimator f19020f;

    /* renamed from: g */
    private boolean f19021g;

    /* renamed from: h */
    private boolean f19022h;

    /* renamed from: i */
    private float f19023i;

    /* renamed from: j */
    private List<AbstractC1325b> f19024j;

    /* renamed from: k */
    private AbstractC1325b f19025k;

    /* renamed from: l */
    private boolean f19026l;

    /* renamed from: m */
    private float f19027m;

    /* renamed from: o */
    private int f19029o;

    /* renamed from: n */
    final Paint f19028n = new Paint();

    /* renamed from: d */
    C4880a f19018d = new C4880a();

    /* renamed from: com.google.android.material.progressindicator.g$a */
    /* loaded from: classes.dex */
    public class C4892a extends AnimatorListenerAdapter {
        C4892a() {
            AbstractC4891g.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            AbstractC4891g.this.m21848e();
        }
    }

    /* renamed from: com.google.android.material.progressindicator.g$b */
    /* loaded from: classes.dex */
    public class C4893b extends AnimatorListenerAdapter {
        C4893b() {
            AbstractC4891g.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            AbstractC4891g.super.setVisible(false, false);
            AbstractC4891g.this.m21847d();
        }
    }

    /* renamed from: com.google.android.material.progressindicator.g$c */
    /* loaded from: classes.dex */
    static class C4894c extends Property<AbstractC4891g, Float> {
        C4894c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(AbstractC4891g abstractC4891g) {
            return Float.valueOf(abstractC4891g.mo17734g());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(AbstractC4891g abstractC4891g, Float f) {
            abstractC4891g.mo17735m(f.floatValue());
        }
    }

    public AbstractC4891g(Context context, AbstractC4881b abstractC4881b) {
        this.f19016b = context;
        this.f19017c = abstractC4881b;
        setAlpha(255);
    }

    /* renamed from: d */
    public void m21847d() {
        AbstractC1325b abstractC1325b = this.f19025k;
        if (abstractC1325b != null) {
            abstractC1325b.mo6521a(this);
        }
        List<AbstractC1325b> list = this.f19024j;
        if (list == null || this.f19026l) {
            return;
        }
        for (AbstractC1325b abstractC1325b2 : list) {
            abstractC1325b2.mo6521a(this);
        }
    }

    /* renamed from: e */
    public void m21848e() {
        AbstractC1325b abstractC1325b = this.f19025k;
        if (abstractC1325b != null) {
            abstractC1325b.mo6522b(this);
        }
        List<AbstractC1325b> list = this.f19024j;
        if (list == null || this.f19026l) {
            return;
        }
        for (AbstractC1325b abstractC1325b2 : list) {
            abstractC1325b2.mo6522b(this);
        }
    }

    /* renamed from: f */
    private void m21849f(ValueAnimator... valueAnimatorArr) {
        boolean z = this.f19026l;
        this.f19026l = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.end();
        }
        this.f19026l = z;
    }

    /* renamed from: k */
    private void m21850k() {
        if (this.f19019e == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f19015a, 0.0f, 1.0f);
            this.f19019e = ofFloat;
            ofFloat.setDuration(500L);
            this.f19019e.setInterpolator(C2542a.f11725b);
            m21852o(this.f19019e);
        }
        if (this.f19020f == null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, f19015a, 1.0f, 0.0f);
            this.f19020f = ofFloat2;
            ofFloat2.setDuration(500L);
            this.f19020f.setInterpolator(C2542a.f11725b);
            m21851n(this.f19020f);
        }
    }

    /* renamed from: n */
    private void m21851n(ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f19020f;
        if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
            this.f19020f = valueAnimator;
            valueAnimator.addListener(new C4893b());
            return;
        }
        throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
    }

    /* renamed from: o */
    private void m21852o(ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f19019e;
        if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
            this.f19019e = valueAnimator;
            valueAnimator.addListener(new C4892a());
            return;
        }
        throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
    }

    /* renamed from: g */
    public float mo17734g() {
        if (this.f19017c.mo17684b() || this.f19017c.mo17683a()) {
            return (this.f19022h || this.f19021g) ? this.f19023i : this.f19027m;
        }
        return 1.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f19029o;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: h */
    public boolean mo17715h() {
        return mo17722p(false, false, false);
    }

    /* renamed from: i */
    public boolean mo17716i() {
        ValueAnimator valueAnimator = this.f19020f;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f19022h;
    }

    public boolean isRunning() {
        return mo17718j() || mo17716i();
    }

    /* renamed from: j */
    public boolean mo17718j() {
        ValueAnimator valueAnimator = this.f19019e;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f19021g;
    }

    /* renamed from: l */
    public void mo17720l(AbstractC1325b abstractC1325b) {
        if (this.f19024j == null) {
            this.f19024j = new ArrayList();
        }
        if (!this.f19024j.contains(abstractC1325b)) {
            this.f19024j.add(abstractC1325b);
        }
    }

    /* renamed from: m */
    public void mo17735m(float f) {
        if (this.f19027m != f) {
            this.f19027m = f;
            invalidateSelf();
        }
    }

    /* renamed from: p */
    public boolean mo17722p(boolean z, boolean z2, boolean z3) {
        return mo17723q(z, z2, z3 && this.f19018d.mo17682a(this.f19016b.getContentResolver()) > 0.0f);
    }

    /* renamed from: q */
    public boolean mo17723q(boolean z, boolean z2, boolean z3) {
        m21850k();
        if (isVisible() || z) {
            ValueAnimator valueAnimator = z ? this.f19019e : this.f19020f;
            if (!z3) {
                if (valueAnimator.isRunning()) {
                    valueAnimator.end();
                } else {
                    m21849f(valueAnimator);
                }
                return super.setVisible(z, false);
            } else if (z3 && valueAnimator.isRunning()) {
                return false;
            } else {
                boolean z4 = !z || super.setVisible(z, false);
                if (!(z ? this.f19017c.mo17684b() : this.f19017c.mo17683a())) {
                    m21849f(valueAnimator);
                    return z4;
                }
                if (z2 || Build.VERSION.SDK_INT < 19 || !valueAnimator.isPaused()) {
                    valueAnimator.start();
                } else {
                    valueAnimator.resume();
                }
                return z4;
            }
        }
        return false;
    }

    /* renamed from: r */
    public boolean mo17724r(AbstractC1325b abstractC1325b) {
        List<AbstractC1325b> list = this.f19024j;
        if (list == null || !list.contains(abstractC1325b)) {
            return false;
        }
        this.f19024j.remove(abstractC1325b);
        if (!this.f19024j.isEmpty()) {
            return true;
        }
        this.f19024j = null;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f19029o = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f19028n.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        return mo17722p(z, z2, true);
    }

    public void start() {
        mo17723q(true, true, false);
    }

    public void stop() {
        mo17723q(false, true, false);
    }
}
