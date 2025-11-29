package com.google.android.material.progressindicator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.progressindicator.BaseProgressIndicatorSpec;

/* loaded from: classes.dex */
public final class DeterminateDrawable<S extends BaseProgressIndicatorSpec> extends DrawableWithAnimatedVisibilityChange {

    /* renamed from: p */
    public static final FloatPropertyCompat<DeterminateDrawable> f23236p = new FloatPropertyCompat<DeterminateDrawable>("indicatorLevel") { // from class: com.google.android.material.progressindicator.DeterminateDrawable.1
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public float mo20342a(DeterminateDrawable determinateDrawable) {
            return determinateDrawable.m20345i() * 10000.0f;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo20341a(DeterminateDrawable determinateDrawable, float f) {
            determinateDrawable.m20348b(f / 10000.0f);
        }
    };

    /* renamed from: q */
    public DrawingDelegate<S> f23237q;

    /* renamed from: t */
    public float f23240t;

    /* renamed from: u */
    public boolean f23241u = false;

    /* renamed from: r */
    public final SpringForce f23238r = new SpringForce();

    /* renamed from: s */
    public final SpringAnimation f23239s = new SpringAnimation(this, f23236p);

    public DeterminateDrawable(@NonNull Context context, @NonNull BaseProgressIndicatorSpec baseProgressIndicatorSpec, @NonNull DrawingDelegate<S> drawingDelegate) {
        super(context, baseProgressIndicatorSpec);
        m20349a(drawingDelegate);
        this.f23238r.m38931a(1.0f);
        this.f23238r.m38927c(50.0f);
        this.f23239s.m38939a(this.f23238r);
        m20339a(1.0f);
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    /* renamed from: b */
    public boolean mo20313b(boolean z, boolean z2, boolean z3) {
        boolean b = super.mo20313b(z, z2, z3);
        float a = this.f23245d.m20395a(this.f23243b.getContentResolver());
        if (a == 0.0f) {
            this.f23241u = true;
        } else {
            this.f23241u = false;
            this.f23238r.m38927c(50.0f / a);
        }
        return b;
    }

    /* renamed from: c */
    public void m20347c(float f) {
        setLevel((int) (f * 10000.0f));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            this.f23237q.m20320b(canvas, m20328c());
            this.f23237q.mo20308a(canvas, this.f23255n);
            this.f23237q.mo20306a(canvas, this.f23255n, 0.0f, m20345i(), MaterialColors.m21060a(this.f23244c.f23211c[0], getAlpha()));
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f23237q.mo20310a();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f23237q.mo20305b();
    }

    @NonNull
    /* renamed from: h */
    public DrawingDelegate<S> m20346h() {
        return this.f23237q;
    }

    /* renamed from: i */
    public final float m20345i() {
        return this.f23240t;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f23239s.m38985a();
        m20348b(getLevel() / 10000.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        if (this.f23241u) {
            this.f23239s.m38985a();
            m20348b(i / 10000.0f);
            return true;
        }
        this.f23239s.m38979b(m20345i() * 10000.0f);
        this.f23239s.m38937c(i);
        return true;
    }

    @NonNull
    /* renamed from: a */
    public static DeterminateDrawable<LinearProgressIndicatorSpec> m20352a(@NonNull Context context, @NonNull LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        return new DeterminateDrawable<>(context, linearProgressIndicatorSpec, new LinearDrawingDelegate(linearProgressIndicatorSpec));
    }

    @NonNull
    /* renamed from: a */
    public static DeterminateDrawable<CircularProgressIndicatorSpec> m20353a(@NonNull Context context, @NonNull CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        return new DeterminateDrawable<>(context, circularProgressIndicatorSpec, new CircularDrawingDelegate(circularProgressIndicatorSpec));
    }

    /* renamed from: a */
    public void m20349a(@NonNull DrawingDelegate<S> drawingDelegate) {
        this.f23237q = drawingDelegate;
        drawingDelegate.m20321a(this);
    }

    /* renamed from: b */
    public final void m20348b(float f) {
        this.f23240t = f;
        invalidateSelf();
    }
}
