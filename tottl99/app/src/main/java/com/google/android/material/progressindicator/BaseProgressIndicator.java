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
import com.google.android.material.internal.C4859n;
import com.google.android.material.progressindicator.AbstractC4881b;
import com.google.android.material.theme.p326a.C5011a;
import java.util.Arrays;
import p006b.p028g.p038l.C1132w;
import p006b.p059r.p060a.p061a.AbstractC1325b;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p171p.C2559a;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public abstract class BaseProgressIndicator<S extends AbstractC4881b> extends ProgressBar {

    /* renamed from: a */
    static final int f18959a = C2540k.f11140F;

    /* renamed from: b */
    S f18960b;

    /* renamed from: c */
    private int f18961c;

    /* renamed from: d */
    private boolean f18962d;

    /* renamed from: f */
    private final int f18964f;

    /* renamed from: g */
    private final int f18965g;

    /* renamed from: h */
    private long f18966h = -1;

    /* renamed from: j */
    private boolean f18968j = false;

    /* renamed from: k */
    private int f18969k = 4;

    /* renamed from: l */
    private final Runnable f18970l = new RunnableC4876a();

    /* renamed from: m */
    private final Runnable f18971m = new RunnableC4877b();

    /* renamed from: n */
    private final AbstractC1325b f18972n = new C4878c();

    /* renamed from: o */
    private final AbstractC1325b f18973o = new C4879d();

    /* renamed from: i */
    C4880a f18967i = new C4880a();

    /* renamed from: e */
    private boolean f18963e = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$a */
    /* loaded from: classes.dex */
    public class RunnableC4876a implements Runnable {
        RunnableC4876a() {
            BaseProgressIndicator.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseProgressIndicator.this.m21768k();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$b */
    /* loaded from: classes.dex */
    public class RunnableC4877b implements Runnable {
        RunnableC4877b() {
            BaseProgressIndicator.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseProgressIndicator.this.m21767j();
            BaseProgressIndicator.this.f18966h = -1L;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$c */
    /* loaded from: classes.dex */
    public class C4878c extends AbstractC1325b {
        C4878c() {
            BaseProgressIndicator.this = r1;
        }

        @Override // p006b.p059r.p060a.p061a.AbstractC1325b
        /* renamed from: a */
        public void mo6521a(Drawable drawable) {
            BaseProgressIndicator.this.setIndeterminate(false);
            BaseProgressIndicator.this.mo17646o(0, false);
            BaseProgressIndicator baseProgressIndicator = BaseProgressIndicator.this;
            baseProgressIndicator.mo17646o(baseProgressIndicator.f18961c, BaseProgressIndicator.this.f18962d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$d */
    /* loaded from: classes.dex */
    public class C4879d extends AbstractC1325b {
        C4879d() {
            BaseProgressIndicator.this = r1;
        }

        @Override // p006b.p059r.p060a.p061a.AbstractC1325b
        /* renamed from: a */
        public void mo6521a(Drawable drawable) {
            super.mo6521a(drawable);
            if (!BaseProgressIndicator.this.f18968j) {
                BaseProgressIndicator baseProgressIndicator = BaseProgressIndicator.this;
                baseProgressIndicator.setVisibility(baseProgressIndicator.f18969k);
            }
        }
    }

    public BaseProgressIndicator(Context context, AttributeSet attributeSet, int i, int i2) {
        super(C5011a.m22460c(context, attributeSet, i, f18959a), attributeSet, i);
        Context context2 = getContext();
        this.f18960b = mo17643i(context2, attributeSet);
        TypedArray m21717h = C4859n.m21717h(context2, attributeSet, C2541l.f11278K, i, i2, new int[0]);
        this.f18964f = m21717h.getInt(C2541l.f11328P, -1);
        this.f18965g = Math.min(m21717h.getInt(C2541l.f11308N, -1), (int) IjkMediaCodecInfo.RANK_MAX);
        m21717h.recycle();
    }

    private AbstractC4895h<S> getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() != null) {
                return getIndeterminateDrawable().mo17750v();
            }
            return null;
        } else if (getProgressDrawable() != null) {
            return getProgressDrawable().mo17730w();
        } else {
            return null;
        }
    }

    /* renamed from: j */
    public void m21767j() {
        ((AbstractC4891g) getCurrentDrawable()).mo17722p(false, false, true);
        if (m21769m()) {
            setVisibility(4);
        }
    }

    /* renamed from: k */
    public void m21768k() {
        if (this.f18965g > 0) {
            this.f18966h = SystemClock.uptimeMillis();
        }
        setVisibility(0);
    }

    /* renamed from: m */
    private boolean m21769m() {
        return (getProgressDrawable() == null || !getProgressDrawable().isVisible()) && (getIndeterminateDrawable() == null || !getIndeterminateDrawable().isVisible());
    }

    /* renamed from: n */
    private void m21770n() {
        if (getProgressDrawable() != null && getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().mo17749u().mo17693d(this.f18972n);
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().mo17720l(this.f18973o);
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().mo17720l(this.f18973o);
        }
    }

    /* renamed from: p */
    private void m21771p() {
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().mo17724r(this.f18973o);
            getIndeterminateDrawable().mo17749u().mo17696h();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().mo17724r(this.f18973o);
        }
    }

    @Override // android.widget.ProgressBar
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.f18960b.f18986f;
    }

    @Override // android.widget.ProgressBar
    public C4897j<S> getIndeterminateDrawable() {
        return (C4897j) super.getIndeterminateDrawable();
    }

    public int[] getIndicatorColor() {
        return this.f18960b.f18983c;
    }

    @Override // android.widget.ProgressBar
    public C4889f<S> getProgressDrawable() {
        return (C4889f) super.getProgressDrawable();
    }

    public int getShowAnimationBehavior() {
        return this.f18960b.f18985e;
    }

    public int getTrackColor() {
        return this.f18960b.f18984d;
    }

    public int getTrackCornerRadius() {
        return this.f18960b.f18982b;
    }

    public int getTrackThickness() {
        return this.f18960b.f18981a;
    }

    /* renamed from: h */
    protected void mo17642h(boolean z) {
        if (!this.f18963e) {
            return;
        }
        ((AbstractC4891g) getCurrentDrawable()).mo17722p(mo17653q(), false, z);
    }

    /* renamed from: i */
    abstract S mo17643i(Context context, AttributeSet attributeSet);

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    /* renamed from: l */
    boolean mo17645l() {
        View view = this;
        while (view.getVisibility() == 0) {
            ViewParent parent = view.getParent();
            if (parent == null) {
                return getWindowVisibility() == 0;
            } else if (!(parent instanceof View)) {
                return true;
            } else {
                view = (View) parent;
            }
        }
        return false;
    }

    /* renamed from: o */
    public void mo17646o(int i, boolean z) {
        if (!isIndeterminate()) {
            super.setProgress(i);
            if (getProgressDrawable() == null || z) {
                return;
            }
            getProgressDrawable().jumpToCurrentState();
        } else if (getProgressDrawable() == null) {
        } else {
            this.f18961c = i;
            this.f18962d = z;
            this.f18968j = true;
            if (!getIndeterminateDrawable().isVisible() || this.f18967i.mo17682a(getContext().getContentResolver()) == 0.0f) {
                this.f18972n.mo6521a(getIndeterminateDrawable());
            } else {
                getIndeterminateDrawable().mo17749u().mo17694f();
            }
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m21770n();
        if (mo17653q()) {
            m21768k();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f18971m);
        removeCallbacks(this.f18970l);
        ((AbstractC4891g) getCurrentDrawable()).mo17715h();
        m21771p();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        int save = canvas.save();
        if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
            canvas.translate(getPaddingLeft(), getPaddingTop());
        }
        if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
            canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
        }
        getCurrentDrawable().draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        AbstractC4895h<S> currentDrawingDelegate = getCurrentDrawingDelegate();
        if (currentDrawingDelegate == null) {
            return;
        }
        int mo17690e = currentDrawingDelegate.mo17690e();
        int mo17689d = currentDrawingDelegate.mo17689d();
        setMeasuredDimension(mo17690e < 0 ? getMeasuredWidth() : mo17690e + getPaddingLeft() + getPaddingRight(), mo17689d < 0 ? getMeasuredHeight() : mo17689d + getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        mo17642h(i == 0);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        mo17642h(false);
    }

    /* renamed from: q */
    public boolean mo17653q() {
        return C1132w.m6281R(this) && getWindowVisibility() == 0 && mo17645l();
    }

    /* renamed from: setAnimatorDurationScaleProvider */
    public void m32951xc47ece3e(C4880a c4880a) {
        this.f18967i = c4880a;
        if (getProgressDrawable() != null) {
            getProgressDrawable().f19018d = c4880a;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f19018d = c4880a;
        }
    }

    public void setHideAnimationBehavior(int i) {
        this.f18960b.f18986f = i;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z) {
        if (z == isIndeterminate()) {
            return;
        }
        if (mo17653q() && z) {
            throw new IllegalStateException("Cannot switch to indeterminate mode while the progress indicator is visible.");
        }
        AbstractC4891g abstractC4891g = (AbstractC4891g) getCurrentDrawable();
        if (abstractC4891g != null) {
            abstractC4891g.mo17715h();
        }
        super.setIndeterminate(z);
        AbstractC4891g abstractC4891g2 = (AbstractC4891g) getCurrentDrawable();
        if (abstractC4891g2 != null) {
            abstractC4891g2.mo17722p(mo17653q(), false, false);
        }
        this.f18968j = false;
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else if (!(drawable instanceof C4897j)) {
            throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
        } else {
            ((AbstractC4891g) drawable).mo17715h();
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{C2559a.m12739b(getContext(), C2531b.f10905q, -1)};
        }
        if (!Arrays.equals(getIndicatorColor(), iArr)) {
            this.f18960b.f18983c = iArr;
            getIndeterminateDrawable().mo17749u().mo17692c();
            invalidate();
        }
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i) {
        if (isIndeterminate()) {
            return;
        }
        mo17646o(i, false);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
        } else if (!(drawable instanceof C4889f)) {
            throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
        } else {
            C4889f c4889f = (C4889f) drawable;
            c4889f.mo17715h();
            super.setProgressDrawable(c4889f);
            c4889f.mo17709A(getProgress() / getMax());
        }
    }

    public void setShowAnimationBehavior(int i) {
        this.f18960b.f18985e = i;
        invalidate();
    }

    public void setTrackColor(int i) {
        S s = this.f18960b;
        if (s.f18984d != i) {
            s.f18984d = i;
            invalidate();
        }
    }

    public void setTrackCornerRadius(int i) {
        S s = this.f18960b;
        if (s.f18982b != i) {
            s.f18982b = Math.min(i, s.f18981a / 2);
        }
    }

    public void setTrackThickness(int i) {
        S s = this.f18960b;
        if (s.f18981a != i) {
            s.f18981a = i;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i) {
        if (i == 0 || i == 4 || i == 8) {
            this.f18969k = i;
            return;
        }
        throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
    }
}
