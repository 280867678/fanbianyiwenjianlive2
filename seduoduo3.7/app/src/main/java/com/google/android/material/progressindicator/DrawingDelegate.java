package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import com.google.android.material.progressindicator.BaseProgressIndicatorSpec;

/* loaded from: classes.dex */
public abstract class DrawingDelegate<S extends BaseProgressIndicatorSpec> {

    /* renamed from: a */
    public S f23257a;

    /* renamed from: b */
    public DrawableWithAnimatedVisibilityChange f23258b;

    public DrawingDelegate(S s) {
        this.f23257a = s;
    }

    /* renamed from: a */
    public abstract int mo20310a();

    /* renamed from: a */
    public abstract void mo20309a(@NonNull Canvas canvas, @FloatRange(from = 0.0d, to = 1.0d) float f);

    /* renamed from: a */
    public abstract void mo20308a(@NonNull Canvas canvas, @NonNull Paint paint);

    /* renamed from: a */
    public abstract void mo20306a(@NonNull Canvas canvas, @NonNull Paint paint, @FloatRange(from = 0.0d, to = 1.0d) float f, @FloatRange(from = 0.0d, to = 1.0d) float f2, @ColorInt int i);

    /* renamed from: a */
    public void m20321a(@NonNull DrawableWithAnimatedVisibilityChange drawableWithAnimatedVisibilityChange) {
        this.f23258b = drawableWithAnimatedVisibilityChange;
    }

    /* renamed from: b */
    public abstract int mo20305b();

    /* renamed from: b */
    public void m20320b(@NonNull Canvas canvas, @FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.f23257a.mo20266c();
        mo20309a(canvas, f);
    }
}
