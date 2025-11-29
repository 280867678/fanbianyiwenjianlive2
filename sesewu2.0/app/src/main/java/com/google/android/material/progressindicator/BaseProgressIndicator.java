package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import com.qq.ssw6.R;
import java.util.Arrays;
import java.util.Objects;
import tencent.p342k8.ThemeEnforcement;
import tencent.p435n8.AbstractC3421k;
import tencent.p435n8.AnimatorDurationScaleProvider;
import tencent.p435n8.BaseProgressIndicatorSpec;
import tencent.p435n8.DeterminateDrawable;
import tencent.p435n8.DrawingDelegate;
import tencent.p435n8.IndeterminateDrawable;
import tencent.p490p1.Animatable2Compat;
import tencent.p651u7.C5582a;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p745x8.MaterialThemeOverlay;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public abstract class BaseProgressIndicator<S extends BaseProgressIndicatorSpec> extends ProgressBar {

    /* renamed from: m */
    public static final /* synthetic */ int f2343m = 0;

    /* renamed from: a */
    public S f2344a;

    /* renamed from: b */
    public int f2345b;

    /* renamed from: c */
    public boolean f2346c;

    /* renamed from: e */
    public final int f2348e;

    /* renamed from: g */
    public boolean f2350g = false;

    /* renamed from: h */
    public int f2351h = 4;

    /* renamed from: i */
    public final Runnable f2352i = new RunnableC0415a();

    /* renamed from: j */
    public final Runnable f2353j = new RunnableC0416b();

    /* renamed from: k */
    public final Animatable2Compat f2354k = new C0417c();

    /* renamed from: l */
    public final Animatable2Compat f2355l = new C0418d();

    /* renamed from: f */
    public AnimatorDurationScaleProvider f2349f = new AnimatorDurationScaleProvider();

    /* renamed from: d */
    public boolean f2347d = true;

    /* renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$a */
    /* loaded from: classes.dex */
    public class RunnableC0415a implements Runnable {
        public RunnableC0415a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseProgressIndicator baseProgressIndicator = BaseProgressIndicator.this;
            if (baseProgressIndicator.f2348e > 0) {
                SystemClock.uptimeMillis();
            }
            baseProgressIndicator.setVisibility(0);
        }
    }

    /* renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$b */
    /* loaded from: classes.dex */
    public class RunnableC0416b implements Runnable {
        public RunnableC0416b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseProgressIndicator baseProgressIndicator = BaseProgressIndicator.this;
            int i = BaseProgressIndicator.f2343m;
            boolean z = false;
            ((AbstractC3421k) baseProgressIndicator.getCurrentDrawable()).m6811h(false, false, true);
            if ((baseProgressIndicator.getProgressDrawable() == null || !baseProgressIndicator.getProgressDrawable().isVisible()) && (baseProgressIndicator.getIndeterminateDrawable() == null || !baseProgressIndicator.getIndeterminateDrawable().isVisible())) {
                z = true;
            }
            if (z) {
                baseProgressIndicator.setVisibility(4);
            }
            Objects.requireNonNull(BaseProgressIndicator.this);
        }
    }

    /* renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$c */
    /* loaded from: classes.dex */
    public class C0417c extends Animatable2Compat {
        public C0417c() {
        }

        @Override // tencent.p490p1.Animatable2Compat
        /* renamed from: a */
        public void mo5034a(Drawable drawable) {
            BaseProgressIndicator.this.setIndeterminate(false);
            BaseProgressIndicator.this.mo11733c(0, false);
            BaseProgressIndicator baseProgressIndicator = BaseProgressIndicator.this;
            baseProgressIndicator.mo11733c(baseProgressIndicator.f2345b, baseProgressIndicator.f2346c);
        }
    }

    /* renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$d */
    /* loaded from: classes.dex */
    public class C0418d extends Animatable2Compat {
        public C0418d() {
        }

        @Override // tencent.p490p1.Animatable2Compat
        /* renamed from: a */
        public void mo5034a(Drawable drawable) {
            BaseProgressIndicator baseProgressIndicator = BaseProgressIndicator.this;
            if (!baseProgressIndicator.f2350g) {
                baseProgressIndicator.setVisibility(baseProgressIndicator.f2351h);
            }
        }
    }

    public BaseProgressIndicator(Context context, AttributeSet attributeSet, int i, int i2) {
        super(MaterialThemeOverlay.m1260a(context, attributeSet, i, 2131755810), attributeSet, i);
        Context context2 = getContext();
        this.f2344a = mo11734b(context2, attributeSet);
        TypedArray d = ThemeEnforcement.m7401d(context2, attributeSet, C5582a.f21242d, i, i2, new int[0]);
        d.getInt(5, -1);
        this.f2348e = Math.min(d.getInt(3, -1), (int) IjkMediaCodecInfo.RANK_MAX);
        d.recycle();
    }

    private DrawingDelegate<S> getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().f14719l;
        } else if (getProgressDrawable() == null) {
            return null;
        } else {
            return getProgressDrawable().f14698l;
        }
    }

    /* renamed from: a */
    public void m11736a(boolean z) {
        if (this.f2347d) {
            ((AbstractC3421k) getCurrentDrawable()).m6811h(m11735d(), false, z);
        }
    }

    /* renamed from: b */
    public abstract S mo11734b(Context context, AttributeSet attributeSet);

    /* renamed from: c */
    public void mo11733c(int i, boolean z) {
        if (!isIndeterminate()) {
            super.setProgress(i);
            if (getProgressDrawable() != null && !z) {
                getProgressDrawable().jumpToCurrentState();
            }
        } else if (getProgressDrawable() != null) {
            this.f2345b = i;
            this.f2346c = z;
            this.f2350g = true;
            if (!getIndeterminateDrawable().isVisible() || this.f2349f.m6821a(getContext().getContentResolver()) == 0.0f) {
                this.f2354k.mo5034a(getIndeterminateDrawable());
            } else {
                getIndeterminateDrawable().f14720m.mo6797e();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0022, code lost:
        if (getWindowVisibility() == 0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
        r0 = true;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m11735d() {
        /*
            r4 = this;
            java.util.concurrent.atomic.AtomicInteger r0 = tencent.p458o0.ViewCompat.f15283a
            boolean r0 = r4.isAttachedToWindow()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L33
            int r0 = r4.getWindowVisibility()
            if (r0 != 0) goto L33
            r0 = r4
        L11:
            int r3 = r0.getVisibility()
            if (r3 == 0) goto L18
            goto L26
        L18:
            android.view.ViewParent r0 = r0.getParent()
            if (r0 != 0) goto L28
            int r0 = r4.getWindowVisibility()
            if (r0 != 0) goto L26
        L24:
            r0 = r1
            goto L2d
        L26:
            r0 = r2
            goto L2d
        L28:
            boolean r3 = r0 instanceof android.view.View
            if (r3 != 0) goto L30
            goto L24
        L2d:
            if (r0 == 0) goto L33
            goto L34
        L30:
            android.view.View r0 = (android.view.View) r0
            goto L11
        L33:
            r1 = r2
        L34:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.BaseProgressIndicator.m11735d():boolean");
    }

    @Override // android.widget.ProgressBar
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.f2344a.f14676f;
    }

    public int[] getIndicatorColor() {
        return this.f2344a.f14673c;
    }

    public int getShowAnimationBehavior() {
        return this.f2344a.f14675e;
    }

    public int getTrackColor() {
        return this.f2344a.f14674d;
    }

    public int getTrackCornerRadius() {
        return this.f2344a.f14672b;
    }

    public int getTrackThickness() {
        return this.f2344a.f14671a;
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
        if (!(getProgressDrawable() == null || getIndeterminateDrawable() == null)) {
            getIndeterminateDrawable().f14720m.mo6798d(this.f2354k);
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().m6812g(this.f2355l);
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().m6812g(this.f2355l);
        }
        if (m11735d()) {
            if (this.f2348e > 0) {
                SystemClock.uptimeMillis();
            }
            setVisibility(0);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f2353j);
        removeCallbacks(this.f2352i);
        ((AbstractC3421k) getCurrentDrawable()).m6815d();
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().m6810j(this.f2355l);
            getIndeterminateDrawable().f14720m.mo6795g();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().m6810j(this.f2355l);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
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
            int e = currentDrawingDelegate.mo6803e();
            int d = currentDrawingDelegate.mo6804d();
            if (e < 0) {
                i3 = getMeasuredWidth();
            } else {
                i3 = e + getPaddingLeft() + getPaddingRight();
            }
            if (d < 0) {
                i4 = getMeasuredHeight();
            } else {
                i4 = d + getPaddingTop() + getPaddingBottom();
            }
            setMeasuredDimension(i3, i4);
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        m11736a(i == 0);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        m11736a(false);
    }

    public void setAnimatorDurationScaleProvider(AnimatorDurationScaleProvider aVar) {
        this.f2349f = aVar;
        if (getProgressDrawable() != null) {
            getProgressDrawable().f14706c = aVar;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f14706c = aVar;
        }
    }

    public void setHideAnimationBehavior(int i) {
        this.f2344a.f14676f = i;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z) {
        if (z != isIndeterminate()) {
            if (m11735d() && z) {
                throw new IllegalStateException("Cannot switch to indeterminate mode while the progress indicator is visible.");
            }
            AbstractC3421k kVar = (AbstractC3421k) getCurrentDrawable();
            if (kVar != null) {
                kVar.m6815d();
            }
            super.setIndeterminate(z);
            AbstractC3421k kVar2 = (AbstractC3421k) getCurrentDrawable();
            if (kVar2 != null) {
                kVar2.m6811h(m11735d(), false, false);
            }
            this.f2350g = false;
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else if (drawable instanceof IndeterminateDrawable) {
            ((AbstractC3421k) drawable).m6815d();
            super.setIndeterminateDrawable(drawable);
        } else {
            throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{AnimatorSetCompat.m2370K(getContext(), R.attr.colorPrimary, -1)};
        }
        if (!Arrays.equals(getIndicatorColor(), iArr)) {
            this.f2344a.f14673c = iArr;
            getIndeterminateDrawable().f14720m.mo6799c();
            invalidate();
        }
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i) {
        if (!isIndeterminate()) {
            mo11733c(i, false);
        }
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
        } else if (drawable instanceof DeterminateDrawable) {
            DeterminateDrawable hVar = (DeterminateDrawable) drawable;
            hVar.m6815d();
            super.setProgressDrawable(hVar);
            hVar.setLevel((int) ((getProgress() / getMax()) * 10000.0f));
        } else {
            throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
        }
    }

    public void setShowAnimationBehavior(int i) {
        this.f2344a.f14675e = i;
        invalidate();
    }

    public void setTrackColor(int i) {
        S s = this.f2344a;
        if (s.f14674d != i) {
            s.f14674d = i;
            invalidate();
        }
    }

    public void setTrackCornerRadius(int i) {
        S s = this.f2344a;
        if (s.f14672b != i) {
            s.f14672b = Math.min(i, s.f14671a / 2);
        }
    }

    public void setTrackThickness(int i) {
        S s = this.f2344a;
        if (s.f14671a != i) {
            s.f14671a = i;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i) {
        if (i == 0 || i == 4 || i == 8) {
            this.f2351h = i;
            return;
        }
        throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
    }

    @Override // android.widget.ProgressBar
    public IndeterminateDrawable<S> getIndeterminateDrawable() {
        return (IndeterminateDrawable) super.getIndeterminateDrawable();
    }

    @Override // android.widget.ProgressBar
    public DeterminateDrawable<S> getProgressDrawable() {
        return (DeterminateDrawable) super.getProgressDrawable();
    }
}
