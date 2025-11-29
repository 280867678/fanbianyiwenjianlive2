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
import p006b.p059r.p060a.p061a.AbstractC1351b;
import p063c.p120j.p121a.p168b.p170m.C2584a;

/* renamed from: com.google.android.material.progressindicator.g */
/* loaded from: classes.dex */
public abstract class AbstractC4988g extends Drawable implements Animatable {

    /* renamed from: a */
    private static final Property<AbstractC4988g, Float> f19201a = new C4991c(Float.class, "growFraction");

    /* renamed from: b */
    final Context f19202b;

    /* renamed from: c */
    final AbstractC4978b f19203c;

    /* renamed from: e */
    private ValueAnimator f19205e;

    /* renamed from: f */
    private ValueAnimator f19206f;

    /* renamed from: g */
    private boolean f19207g;

    /* renamed from: h */
    private boolean f19208h;

    /* renamed from: i */
    private float f19209i;

    /* renamed from: j */
    private List<AbstractC1351b> f19210j;

    /* renamed from: k */
    private AbstractC1351b f19211k;

    /* renamed from: l */
    private boolean f19212l;

    /* renamed from: m */
    private float f19213m;

    /* renamed from: o */
    private int f19215o;

    /* renamed from: n */
    final Paint f19214n = new Paint();

    /* renamed from: d */
    C4977a f19204d = new C4977a();

    /* renamed from: com.google.android.material.progressindicator.g$a */
    /* loaded from: classes.dex */
    public class C4989a extends AnimatorListenerAdapter {
        C4989a() {
            AbstractC4988g.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            AbstractC4988g.this.m10110e();
        }
    }

    /* renamed from: com.google.android.material.progressindicator.g$b */
    /* loaded from: classes.dex */
    public class C4990b extends AnimatorListenerAdapter {
        C4990b() {
            AbstractC4988g.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            AbstractC4988g.super.setVisible(false, false);
            AbstractC4988g.this.m10111d();
        }
    }

    /* renamed from: com.google.android.material.progressindicator.g$c */
    /* loaded from: classes.dex */
    static class C4991c extends Property<AbstractC4988g, Float> {
        C4991c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(AbstractC4988g abstractC4988g) {
            return Float.valueOf(abstractC4988g.m10108g());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(AbstractC4988g abstractC4988g, Float f) {
            abstractC4988g.m10106m(f.floatValue());
        }
    }

    public AbstractC4988g(Context context, AbstractC4978b abstractC4978b) {
        this.f19202b = context;
        this.f19203c = abstractC4978b;
        setAlpha(255);
    }

    /* renamed from: d */
    public void m10111d() {
        AbstractC1351b abstractC1351b = this.f19211k;
        if (abstractC1351b != null) {
            abstractC1351b.mo10159a(this);
        }
        List<AbstractC1351b> list = this.f19210j;
        if (list == null || this.f19212l) {
            return;
        }
        for (AbstractC1351b abstractC1351b2 : list) {
            abstractC1351b2.mo10159a(this);
        }
    }

    /* renamed from: e */
    public void m10110e() {
        AbstractC1351b abstractC1351b = this.f19211k;
        if (abstractC1351b != null) {
            abstractC1351b.m21983b(this);
        }
        List<AbstractC1351b> list = this.f19210j;
        if (list == null || this.f19212l) {
            return;
        }
        for (AbstractC1351b abstractC1351b2 : list) {
            abstractC1351b2.m21983b(this);
        }
    }

    /* renamed from: f */
    private void m10109f(ValueAnimator... valueAnimatorArr) {
        boolean z = this.f19212l;
        this.f19212l = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.end();
        }
        this.f19212l = z;
    }

    /* renamed from: k */
    private void m10107k() {
        if (this.f19205e == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f19201a, 0.0f, 1.0f);
            this.f19205e = ofFloat;
            ofFloat.setDuration(500L);
            this.f19205e.setInterpolator(C2584a.f11759b);
            m10104o(this.f19205e);
        }
        if (this.f19206f == null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, f19201a, 1.0f, 0.0f);
            this.f19206f = ofFloat2;
            ofFloat2.setDuration(500L);
            this.f19206f.setInterpolator(C2584a.f11759b);
            m10105n(this.f19206f);
        }
    }

    /* renamed from: n */
    private void m10105n(ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f19206f;
        if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
            this.f19206f = valueAnimator;
            valueAnimator.addListener(new C4990b());
            return;
        }
        throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
    }

    /* renamed from: o */
    private void m10104o(ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f19205e;
        if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
            this.f19205e = valueAnimator;
            valueAnimator.addListener(new C4989a());
            return;
        }
        throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
    }

    /* renamed from: g */
    public float m10108g() {
        if (this.f19203c.m10150b() || this.f19203c.m10151a()) {
            return (this.f19208h || this.f19207g) ? this.f19209i : this.f19213m;
        }
        return 1.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f19215o;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: h */
    public boolean mo10097h() {
        return mo10093p(false, false, false);
    }

    /* renamed from: i */
    public boolean mo10096i() {
        ValueAnimator valueAnimator = this.f19206f;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f19208h;
    }

    public boolean isRunning() {
        return mo10095j() || mo10096i();
    }

    /* renamed from: j */
    public boolean mo10095j() {
        ValueAnimator valueAnimator = this.f19205e;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f19207g;
    }

    /* renamed from: l */
    public void mo10094l(AbstractC1351b abstractC1351b) {
        if (this.f19210j == null) {
            this.f19210j = new ArrayList();
        }
        if (!this.f19210j.contains(abstractC1351b)) {
            this.f19210j.add(abstractC1351b);
        }
    }

    /* renamed from: m */
    public void m10106m(float f) {
        if (this.f19213m != f) {
            this.f19213m = f;
            invalidateSelf();
        }
    }

    /* renamed from: p */
    public boolean mo10093p(boolean z, boolean z2, boolean z3) {
        return mo10092q(z, z2, z3 && this.f19204d.m10152a(this.f19202b.getContentResolver()) > 0.0f);
    }

    /* renamed from: q */
    public boolean mo10092q(boolean z, boolean z2, boolean z3) {
        m10107k();
        if (isVisible() || z) {
            ValueAnimator valueAnimator = z ? this.f19205e : this.f19206f;
            if (!z3) {
                if (valueAnimator.isRunning()) {
                    valueAnimator.end();
                } else {
                    m10109f(valueAnimator);
                }
                return super.setVisible(z, false);
            } else if (z3 && valueAnimator.isRunning()) {
                return false;
            } else {
                boolean z4 = !z || super.setVisible(z, false);
                if (!(z ? this.f19203c.m10150b() : this.f19203c.m10151a())) {
                    m10109f(valueAnimator);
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
    public boolean mo10091r(AbstractC1351b abstractC1351b) {
        List<AbstractC1351b> list = this.f19210j;
        if (list == null || !list.contains(abstractC1351b)) {
            return false;
        }
        this.f19210j.remove(abstractC1351b);
        if (!this.f19210j.isEmpty()) {
            return true;
        }
        this.f19210j = null;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f19215o = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f19214n.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        return mo10093p(z, z2, true);
    }

    public void start() {
        mo10092q(true, true, false);
    }

    public void stop() {
        mo10092q(false, true, false);
    }
}
