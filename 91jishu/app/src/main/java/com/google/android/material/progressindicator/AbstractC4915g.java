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
import p006b.p059r.p060a.p061a.AbstractC1343b;
import p063c.p118i.p119a.p166b.p168m.C2560a;

/* renamed from: com.google.android.material.progressindicator.g */
/* loaded from: classes.dex */
public abstract class AbstractC4915g extends Drawable implements Animatable {

    /* renamed from: a */
    private static final Property<AbstractC4915g, Float> f19028a = new C4918c(Float.class, "growFraction");

    /* renamed from: b */
    final Context f19029b;

    /* renamed from: c */
    final AbstractC4905b f19030c;

    /* renamed from: e */
    private ValueAnimator f19032e;

    /* renamed from: f */
    private ValueAnimator f19033f;

    /* renamed from: g */
    private boolean f19034g;

    /* renamed from: h */
    private boolean f19035h;

    /* renamed from: i */
    private float f19036i;

    /* renamed from: j */
    private List<AbstractC1343b> f19037j;

    /* renamed from: k */
    private AbstractC1343b f19038k;

    /* renamed from: l */
    private boolean f19039l;

    /* renamed from: m */
    private float f19040m;

    /* renamed from: o */
    private int f19042o;

    /* renamed from: n */
    final Paint f19041n = new Paint();

    /* renamed from: d */
    C4904a f19031d = new C4904a();

    /* renamed from: com.google.android.material.progressindicator.g$a */
    /* loaded from: classes.dex */
    public class C4916a extends AnimatorListenerAdapter {
        C4916a() {
            AbstractC4915g.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            AbstractC4915g.this.m9200e();
        }
    }

    /* renamed from: com.google.android.material.progressindicator.g$b */
    /* loaded from: classes.dex */
    public class C4917b extends AnimatorListenerAdapter {
        C4917b() {
            AbstractC4915g.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            AbstractC4915g.super.setVisible(false, false);
            AbstractC4915g.this.m9201d();
        }
    }

    /* renamed from: com.google.android.material.progressindicator.g$c */
    /* loaded from: classes.dex */
    static class C4918c extends Property<AbstractC4915g, Float> {
        C4918c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(AbstractC4915g abstractC4915g) {
            return Float.valueOf(abstractC4915g.m9198g());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(AbstractC4915g abstractC4915g, Float f) {
            abstractC4915g.m9196m(f.floatValue());
        }
    }

    public AbstractC4915g(Context context, AbstractC4905b abstractC4905b) {
        this.f19029b = context;
        this.f19030c = abstractC4905b;
        setAlpha(255);
    }

    /* renamed from: d */
    public void m9201d() {
        AbstractC1343b abstractC1343b = this.f19038k;
        if (abstractC1343b != null) {
            abstractC1343b.mo9249a(this);
        }
        List<AbstractC1343b> list = this.f19037j;
        if (list == null || this.f19039l) {
            return;
        }
        for (AbstractC1343b abstractC1343b2 : list) {
            abstractC1343b2.mo9249a(this);
        }
    }

    /* renamed from: e */
    public void m9200e() {
        AbstractC1343b abstractC1343b = this.f19038k;
        if (abstractC1343b != null) {
            abstractC1343b.m20938b(this);
        }
        List<AbstractC1343b> list = this.f19037j;
        if (list == null || this.f19039l) {
            return;
        }
        for (AbstractC1343b abstractC1343b2 : list) {
            abstractC1343b2.m20938b(this);
        }
    }

    /* renamed from: f */
    private void m9199f(ValueAnimator... valueAnimatorArr) {
        boolean z = this.f19039l;
        this.f19039l = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.end();
        }
        this.f19039l = z;
    }

    /* renamed from: k */
    private void m9197k() {
        if (this.f19032e == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f19028a, 0.0f, 1.0f);
            this.f19032e = ofFloat;
            ofFloat.setDuration(500L);
            this.f19032e.setInterpolator(C2560a.f11731b);
            m9194o(this.f19032e);
        }
        if (this.f19033f == null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, f19028a, 1.0f, 0.0f);
            this.f19033f = ofFloat2;
            ofFloat2.setDuration(500L);
            this.f19033f.setInterpolator(C2560a.f11731b);
            m9195n(this.f19033f);
        }
    }

    /* renamed from: n */
    private void m9195n(ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f19033f;
        if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
            this.f19033f = valueAnimator;
            valueAnimator.addListener(new C4917b());
            return;
        }
        throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
    }

    /* renamed from: o */
    private void m9194o(ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f19032e;
        if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
            this.f19032e = valueAnimator;
            valueAnimator.addListener(new C4916a());
            return;
        }
        throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
    }

    /* renamed from: g */
    public float m9198g() {
        if (this.f19030c.m9240b() || this.f19030c.m9241a()) {
            return (this.f19035h || this.f19034g) ? this.f19036i : this.f19040m;
        }
        return 1.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f19042o;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: h */
    public boolean mo9187h() {
        return mo9183p(false, false, false);
    }

    /* renamed from: i */
    public boolean mo9186i() {
        ValueAnimator valueAnimator = this.f19033f;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f19035h;
    }

    public boolean isRunning() {
        return mo9185j() || mo9186i();
    }

    /* renamed from: j */
    public boolean mo9185j() {
        ValueAnimator valueAnimator = this.f19032e;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f19034g;
    }

    /* renamed from: l */
    public void mo9184l(AbstractC1343b abstractC1343b) {
        if (this.f19037j == null) {
            this.f19037j = new ArrayList();
        }
        if (!this.f19037j.contains(abstractC1343b)) {
            this.f19037j.add(abstractC1343b);
        }
    }

    /* renamed from: m */
    public void m9196m(float f) {
        if (this.f19040m != f) {
            this.f19040m = f;
            invalidateSelf();
        }
    }

    /* renamed from: p */
    public boolean mo9183p(boolean z, boolean z2, boolean z3) {
        return mo9182q(z, z2, z3 && this.f19031d.m9242a(this.f19029b.getContentResolver()) > 0.0f);
    }

    /* renamed from: q */
    public boolean mo9182q(boolean z, boolean z2, boolean z3) {
        m9197k();
        if (isVisible() || z) {
            ValueAnimator valueAnimator = z ? this.f19032e : this.f19033f;
            if (!z3) {
                if (valueAnimator.isRunning()) {
                    valueAnimator.end();
                } else {
                    m9199f(valueAnimator);
                }
                return super.setVisible(z, false);
            } else if (z3 && valueAnimator.isRunning()) {
                return false;
            } else {
                boolean z4 = !z || super.setVisible(z, false);
                if (!(z ? this.f19030c.m9240b() : this.f19030c.m9241a())) {
                    m9199f(valueAnimator);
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
    public boolean mo9181r(AbstractC1343b abstractC1343b) {
        List<AbstractC1343b> list = this.f19037j;
        if (list == null || !list.contains(abstractC1343b)) {
            return false;
        }
        this.f19037j.remove(abstractC1343b);
        if (!this.f19037j.isEmpty()) {
            return true;
        }
        this.f19037j = null;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f19042o = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f19041n.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        return mo9183p(z, z2, true);
    }

    public void start() {
        mo9182q(true, true, false);
    }

    public void stop() {
        mo9182q(false, true, false);
    }
}
