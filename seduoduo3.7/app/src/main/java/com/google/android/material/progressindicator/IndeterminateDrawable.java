package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import androidx.annotation.NonNull;
import com.google.android.material.progressindicator.BaseProgressIndicatorSpec;

/* loaded from: classes.dex */
public final class IndeterminateDrawable<S extends BaseProgressIndicatorSpec> extends DrawableWithAnimatedVisibilityChange {

    /* renamed from: p */
    public DrawingDelegate<S> f23262p;

    /* renamed from: q */
    public IndeterminateAnimatorDelegate<ObjectAnimator> f23263q;

    public IndeterminateDrawable(@NonNull Context context, @NonNull BaseProgressIndicatorSpec baseProgressIndicatorSpec, @NonNull DrawingDelegate<S> drawingDelegate, @NonNull IndeterminateAnimatorDelegate<ObjectAnimator> indeterminateAnimatorDelegate) {
        super(context, baseProgressIndicatorSpec);
        m20315a(drawingDelegate);
        m20314a(indeterminateAnimatorDelegate);
    }

    @NonNull
    /* renamed from: a */
    public static IndeterminateDrawable<LinearProgressIndicatorSpec> m20316a(@NonNull Context context, @NonNull LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        return new IndeterminateDrawable<>(context, linearProgressIndicatorSpec, new LinearDrawingDelegate(linearProgressIndicatorSpec), linearProgressIndicatorSpec.f23286g == 0 ? new LinearIndeterminateContiguousAnimatorDelegate(linearProgressIndicatorSpec) : new LinearIndeterminateDisjointAnimatorDelegate(context, linearProgressIndicatorSpec));
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    /* renamed from: b */
    public boolean mo20313b(boolean z, boolean z2, boolean z3) {
        boolean b = super.mo20313b(z, z2, z3);
        if (!isRunning()) {
            this.f23263q.mo20291a();
        }
        float a = this.f23245d.m20395a(this.f23243b.getContentResolver());
        if (z && (z3 || (Build.VERSION.SDK_INT <= 21 && a > 0.0f))) {
            this.f23263q.mo20279d();
        }
        return b;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            this.f23262p.m20320b(canvas, m20328c());
            this.f23262p.mo20308a(canvas, this.f23255n);
            int i = 0;
            while (true) {
                IndeterminateAnimatorDelegate<ObjectAnimator> indeterminateAnimatorDelegate = this.f23263q;
                int[] iArr = indeterminateAnimatorDelegate.f23261c;
                if (i < iArr.length) {
                    DrawingDelegate<S> drawingDelegate = this.f23262p;
                    Paint paint = this.f23255n;
                    float[] fArr = indeterminateAnimatorDelegate.f23260b;
                    int i2 = i * 2;
                    drawingDelegate.mo20306a(canvas, paint, fArr[i2], fArr[i2 + 1], iArr[i]);
                    i++;
                } else {
                    canvas.restore();
                    return;
                }
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f23262p.mo20310a();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f23262p.mo20305b();
    }

    @NonNull
    /* renamed from: h */
    public IndeterminateAnimatorDelegate<ObjectAnimator> m20312h() {
        return this.f23263q;
    }

    @NonNull
    /* renamed from: i */
    public DrawingDelegate<S> m20311i() {
        return this.f23262p;
    }

    @NonNull
    /* renamed from: a */
    public static IndeterminateDrawable<CircularProgressIndicatorSpec> m20317a(@NonNull Context context, @NonNull CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        return new IndeterminateDrawable<>(context, circularProgressIndicatorSpec, new CircularDrawingDelegate(circularProgressIndicatorSpec), new CircularIndeterminateAnimatorDelegate(circularProgressIndicatorSpec));
    }

    /* renamed from: a */
    public void m20314a(@NonNull IndeterminateAnimatorDelegate<ObjectAnimator> indeterminateAnimatorDelegate) {
        this.f23263q = indeterminateAnimatorDelegate;
        indeterminateAnimatorDelegate.m20318a(this);
    }

    /* renamed from: a */
    public void m20315a(@NonNull DrawingDelegate<S> drawingDelegate) {
        this.f23262p = drawingDelegate;
        drawingDelegate.m20321a(this);
    }
}
