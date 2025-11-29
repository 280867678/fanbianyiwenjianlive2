package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.widget.ProgressBar;
import androidx.annotation.AbstractC0070Px;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.google.android.material.C3162R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.progressindicator.BaseProgressIndicatorSpec;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class BaseProgressIndicator<S extends BaseProgressIndicatorSpec> extends ProgressBar {

    /* renamed from: a */
    public static final int f23194a = C3162R.C3169style.Widget_MaterialComponents_ProgressIndicator;

    /* renamed from: b */
    public S f23195b;

    /* renamed from: c */
    public int f23196c;

    /* renamed from: d */
    public boolean f23197d;

    /* renamed from: f */
    public final int f23199f;

    /* renamed from: g */
    public final int f23200g;

    /* renamed from: h */
    public long f23201h = -1;

    /* renamed from: j */
    public boolean f23203j = false;

    /* renamed from: k */
    public int f23204k = 4;

    /* renamed from: l */
    public final Runnable f23205l = new Runnable() { // from class: com.google.android.material.progressindicator.BaseProgressIndicator.1
        @Override // java.lang.Runnable
        public void run() {
            BaseProgressIndicator.this.m20390b();
        }
    };

    /* renamed from: m */
    public final Runnable f23206m = new Runnable() { // from class: com.google.android.material.progressindicator.BaseProgressIndicator.2
        @Override // java.lang.Runnable
        public void run() {
            BaseProgressIndicator.this.m20394a();
            BaseProgressIndicator.this.f23201h = -1L;
        }
    };

    /* renamed from: n */
    public final Animatable2Compat.AnimationCallback f23207n = new Animatable2Compat.AnimationCallback() { // from class: com.google.android.material.progressindicator.BaseProgressIndicator.3
        @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
        /* renamed from: a */
        public void mo20379a(Drawable drawable) {
            BaseProgressIndicator.this.setIndeterminate(false);
            BaseProgressIndicator.this.mo20269a(0, false);
            BaseProgressIndicator baseProgressIndicator = BaseProgressIndicator.this;
            baseProgressIndicator.mo20269a(baseProgressIndicator.f23196c, BaseProgressIndicator.this.f23197d);
        }
    };

    /* renamed from: o */
    public final Animatable2Compat.AnimationCallback f23208o = new Animatable2Compat.AnimationCallback() { // from class: com.google.android.material.progressindicator.BaseProgressIndicator.4
        @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
        /* renamed from: a */
        public void mo20379a(Drawable drawable) {
            super.mo20379a(drawable);
            if (!BaseProgressIndicator.this.f23203j) {
                BaseProgressIndicator baseProgressIndicator = BaseProgressIndicator.this;
                baseProgressIndicator.setVisibility(baseProgressIndicator.f23204k);
            }
        }
    };

    /* renamed from: i */
    public AnimatorDurationScaleProvider f23202i = new AnimatorDurationScaleProvider();

    /* renamed from: e */
    public boolean f23198e = true;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface HideAnimationBehavior {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ShowAnimationBehavior {
    }

    public BaseProgressIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        super(MaterialThemeOverlay.m19522b(context, attributeSet, i, f23194a), attributeSet, i);
        Context context2 = getContext();
        this.f23195b = mo20268a(context2, attributeSet);
        TypedArray c = ThemeEnforcement.m20497c(context2, attributeSet, C3162R.styleable.BaseProgressIndicator, i, i2, new int[0]);
        this.f23199f = c.getInt(C3162R.styleable.BaseProgressIndicator_showDelay, -1);
        this.f23200g = Math.min(c.getInt(C3162R.styleable.BaseProgressIndicator_minHideDelay, -1), 1000);
        c.recycle();
    }

    @Nullable
    private DrawingDelegate<S> getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().m20311i();
        } else if (getProgressDrawable() == null) {
            return null;
        } else {
            return getProgressDrawable().m20346h();
        }
    }

    /* renamed from: a */
    public abstract S mo20268a(@NonNull Context context, @NonNull AttributeSet attributeSet);

    /* renamed from: g */
    public boolean m20380g() {
        return ViewCompat.m39667J(this) && getWindowVisibility() == 0 && m20388c();
    }

    @Override // android.widget.ProgressBar
    @Nullable
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.f23195b.f23214f;
    }

    @NonNull
    public int[] getIndicatorColor() {
        return this.f23195b.f23211c;
    }

    public int getShowAnimationBehavior() {
        return this.f23195b.f23213e;
    }

    @ColorInt
    public int getTrackColor() {
        return this.f23195b.f23212d;
    }

    @AbstractC0070Px
    public int getTrackCornerRadius() {
        return this.f23195b.f23210b;
    }

    @AbstractC0070Px
    public int getTrackThickness() {
        return this.f23195b.f23209a;
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m20384e();
        if (m20380g()) {
            m20390b();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f23206m);
        removeCallbacks(this.f23205l);
        ((DrawableWithAnimatedVisibilityChange) getCurrentDrawable()).m20327d();
        m20382f();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(@NonNull Canvas canvas) {
        int save = canvas.save();
        if (!(getPaddingLeft() == 0 && getPaddingTop() == 0)) {
            canvas.translate(getPaddingLeft(), getPaddingTop());
        }
        if (!(getPaddingRight() == 0 && getPaddingBottom() == 0)) {
            canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
        }
        getCurrentDrawable().draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i, int i2) {
        int i3;
        int i4;
        super.onMeasure(i, i2);
        DrawingDelegate<S> currentDrawingDelegate = getCurrentDrawingDelegate();
        if (currentDrawingDelegate != null) {
            int b = currentDrawingDelegate.mo20305b();
            int a = currentDrawingDelegate.mo20310a();
            if (b < 0) {
                i3 = getMeasuredWidth();
            } else {
                i3 = b + getPaddingLeft() + getPaddingRight();
            }
            if (a < 0) {
                i4 = getMeasuredHeight();
            } else {
                i4 = a + getPaddingTop() + getPaddingBottom();
            }
            setMeasuredDimension(i3, i4);
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i) {
        super.onVisibilityChanged(view, i);
        m20391a(i == 0);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        m20391a(false);
    }

    @VisibleForTesting
    public void setAnimatorDurationScaleProvider(@NonNull AnimatorDurationScaleProvider animatorDurationScaleProvider) {
        this.f23202i = animatorDurationScaleProvider;
        if (getProgressDrawable() != null) {
            getProgressDrawable().f23245d = animatorDurationScaleProvider;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f23245d = animatorDurationScaleProvider;
        }
    }

    public void setHideAnimationBehavior(int i) {
        this.f23195b.f23214f = i;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z) {
        if (z != isIndeterminate()) {
            if (m20380g() && z) {
                throw new IllegalStateException("Cannot switch to indeterminate mode while the progress indicator is visible.");
            }
            DrawableWithAnimatedVisibilityChange drawableWithAnimatedVisibilityChange = (DrawableWithAnimatedVisibilityChange) getCurrentDrawable();
            if (drawableWithAnimatedVisibilityChange != null) {
                drawableWithAnimatedVisibilityChange.m20327d();
            }
            super.setIndeterminate(z);
            DrawableWithAnimatedVisibilityChange drawableWithAnimatedVisibilityChange2 = (DrawableWithAnimatedVisibilityChange) getCurrentDrawable();
            if (drawableWithAnimatedVisibilityChange2 != null) {
                drawableWithAnimatedVisibilityChange2.m20334a(m20380g(), false, false);
            }
            this.f23203j = false;
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(@Nullable Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else if (drawable instanceof IndeterminateDrawable) {
            ((DrawableWithAnimatedVisibilityChange) drawable).m20327d();
            super.setIndeterminateDrawable(drawable);
        } else {
            throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
        }
    }

    public void setIndicatorColor(@ColorInt int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{MaterialColors.m21058a(getContext(), C3162R.attr.colorPrimary, -1)};
        }
        if (!Arrays.equals(getIndicatorColor(), iArr)) {
            this.f23195b.f23211c = iArr;
            getIndeterminateDrawable().m20312h().mo20284b();
            invalidate();
        }
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i) {
        if (!isIndeterminate()) {
            mo20269a(i, false);
        }
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(@Nullable Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
        } else if (drawable instanceof DeterminateDrawable) {
            DeterminateDrawable determinateDrawable = (DeterminateDrawable) drawable;
            determinateDrawable.m20327d();
            super.setProgressDrawable(determinateDrawable);
            determinateDrawable.m20347c(getProgress() / getMax());
        } else {
            throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
        }
    }

    public void setShowAnimationBehavior(int i) {
        this.f23195b.f23213e = i;
        invalidate();
    }

    public void setTrackColor(@ColorInt int i) {
        S s = this.f23195b;
        if (s.f23212d != i) {
            s.f23212d = i;
            invalidate();
        }
    }

    public void setTrackCornerRadius(@AbstractC0070Px int i) {
        S s = this.f23195b;
        if (s.f23210b != i) {
            s.f23210b = Math.min(i, s.f23209a / 2);
        }
    }

    public void setTrackThickness(@AbstractC0070Px int i) {
        S s = this.f23195b;
        if (s.f23209a != i) {
            s.f23209a = i;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i) {
        if (i == 0 || i == 4 || i == 8) {
            this.f23204k = i;
            return;
        }
        throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
    }

    /* renamed from: b */
    public final void m20390b() {
        if (this.f23200g > 0) {
            this.f23201h = SystemClock.uptimeMillis();
        }
        setVisibility(0);
    }

    /* renamed from: c */
    public boolean m20388c() {
        View view = this;
        while (view.getVisibility() == 0) {
            ViewParent parent = view.getParent();
            if (parent == null) {
                return getWindowVisibility() == 0;
            }
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return false;
    }

    /* renamed from: d */
    public final boolean m20386d() {
        return (getProgressDrawable() == null || !getProgressDrawable().isVisible()) && (getIndeterminateDrawable() == null || !getIndeterminateDrawable().isVisible());
    }

    /* renamed from: e */
    public final void m20384e() {
        if (!(getProgressDrawable() == null || getIndeterminateDrawable() == null)) {
            getIndeterminateDrawable().m20312h().mo20288a(this.f23207n);
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().m20337a(this.f23208o);
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().m20337a(this.f23208o);
        }
    }

    /* renamed from: f */
    public final void m20382f() {
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().m20330b(this.f23208o);
            getIndeterminateDrawable().m20312h().mo20277e();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().m20330b(this.f23208o);
        }
    }

    @Override // android.widget.ProgressBar
    @Nullable
    public IndeterminateDrawable<S> getIndeterminateDrawable() {
        return (IndeterminateDrawable) super.getIndeterminateDrawable();
    }

    @Override // android.widget.ProgressBar
    @Nullable
    public DeterminateDrawable<S> getProgressDrawable() {
        return (DeterminateDrawable) super.getProgressDrawable();
    }

    /* renamed from: a */
    public final void m20394a() {
        ((DrawableWithAnimatedVisibilityChange) getCurrentDrawable()).m20334a(false, false, true);
        if (m20386d()) {
            setVisibility(4);
        }
    }

    /* renamed from: a */
    public void m20391a(boolean z) {
        if (this.f23198e) {
            ((DrawableWithAnimatedVisibilityChange) getCurrentDrawable()).m20334a(m20380g(), false, z);
        }
    }

    /* renamed from: a */
    public void mo20269a(int i, boolean z) {
        if (!isIndeterminate()) {
            super.setProgress(i);
            if (getProgressDrawable() != null && !z) {
                getProgressDrawable().jumpToCurrentState();
            }
        } else if (getProgressDrawable() != null) {
            this.f23196c = i;
            this.f23197d = z;
            this.f23203j = true;
            if (!getIndeterminateDrawable().isVisible() || this.f23202i.m20395a(getContext().getContentResolver()) == 0.0f) {
                this.f23207n.mo20379a(getIndeterminateDrawable());
            } else {
                getIndeterminateDrawable().m20312h().mo20281c();
            }
        }
    }
}
