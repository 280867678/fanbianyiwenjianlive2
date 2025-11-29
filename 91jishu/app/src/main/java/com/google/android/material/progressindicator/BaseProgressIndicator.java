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
import com.google.android.material.internal.C4883n;
import com.google.android.material.progressindicator.AbstractC4905b;
import com.google.android.material.theme.p325a.C5035a;
import java.util.Arrays;
import p006b.p028g.p038l.C1150w;
import p006b.p059r.p060a.p061a.AbstractC1343b;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p171p.C2577a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public abstract class BaseProgressIndicator<S extends AbstractC4905b> extends ProgressBar {

    /* renamed from: a */
    static final int f18972a = C2558k.f11146F;

    /* renamed from: b */
    S f18973b;

    /* renamed from: c */
    private int f18974c;

    /* renamed from: d */
    private boolean f18975d;

    /* renamed from: f */
    private final int f18977f;

    /* renamed from: g */
    private final int f18978g;

    /* renamed from: h */
    private long f18979h = -1;

    /* renamed from: j */
    private boolean f18981j = false;

    /* renamed from: k */
    private int f18982k = 4;

    /* renamed from: l */
    private final Runnable f18983l = new RunnableC4900a();

    /* renamed from: m */
    private final Runnable f18984m = new RunnableC4901b();

    /* renamed from: n */
    private final AbstractC1343b f18985n = new C4902c();

    /* renamed from: o */
    private final AbstractC1343b f18986o = new C4903d();

    /* renamed from: i */
    C4904a f18980i = new C4904a();

    /* renamed from: e */
    private boolean f18976e = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$a */
    /* loaded from: classes.dex */
    public class RunnableC4900a implements Runnable {
        RunnableC4900a() {
            BaseProgressIndicator.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseProgressIndicator.this.m9256k();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$b */
    /* loaded from: classes.dex */
    public class RunnableC4901b implements Runnable {
        RunnableC4901b() {
            BaseProgressIndicator.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseProgressIndicator.this.m9257j();
            BaseProgressIndicator.this.f18979h = -1L;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$c */
    /* loaded from: classes.dex */
    public class C4902c extends AbstractC1343b {
        C4902c() {
            BaseProgressIndicator.this = r1;
        }

        @Override // p006b.p059r.p060a.p061a.AbstractC1343b
        /* renamed from: a */
        public void mo9249a(Drawable drawable) {
            BaseProgressIndicator.this.setIndeterminate(false);
            BaseProgressIndicator.this.mo9245o(0, false);
            BaseProgressIndicator baseProgressIndicator = BaseProgressIndicator.this;
            baseProgressIndicator.mo9245o(baseProgressIndicator.f18974c, BaseProgressIndicator.this.f18975d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$d */
    /* loaded from: classes.dex */
    public class C4903d extends AbstractC1343b {
        C4903d() {
            BaseProgressIndicator.this = r1;
        }

        @Override // p006b.p059r.p060a.p061a.AbstractC1343b
        /* renamed from: a */
        public void mo9249a(Drawable drawable) {
            super.mo9249a(drawable);
            if (!BaseProgressIndicator.this.f18981j) {
                BaseProgressIndicator baseProgressIndicator = BaseProgressIndicator.this;
                baseProgressIndicator.setVisibility(baseProgressIndicator.f18982k);
            }
        }
    }

    public BaseProgressIndicator(Context context, AttributeSet attributeSet, int i, int i2) {
        super(C5035a.m8626c(context, attributeSet, i, f18972a), attributeSet, i);
        Context context2 = getContext();
        this.f18973b = mo9246i(context2, attributeSet);
        TypedArray m9304h = C4883n.m9304h(context2, attributeSet, C2559l.f11284K, i, i2, new int[0]);
        this.f18977f = m9304h.getInt(C2559l.f11334P, -1);
        this.f18978g = Math.min(m9304h.getInt(C2559l.f11314N, -1), (int) IjkMediaCodecInfo.RANK_MAX);
        m9304h.recycle();
    }

    private AbstractC4919h<S> getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() != null) {
                return getIndeterminateDrawable().m9177v();
            }
            return null;
        } else if (getProgressDrawable() != null) {
            return getProgressDrawable().m9212w();
        } else {
            return null;
        }
    }

    /* renamed from: j */
    public void m9257j() {
        ((AbstractC4915g) getCurrentDrawable()).mo9183p(false, false, true);
        if (m9254m()) {
            setVisibility(4);
        }
    }

    /* renamed from: k */
    public void m9256k() {
        if (this.f18978g > 0) {
            this.f18979h = SystemClock.uptimeMillis();
        }
        setVisibility(0);
    }

    /* renamed from: m */
    private boolean m9254m() {
        return (getProgressDrawable() == null || !getProgressDrawable().isVisible()) && (getIndeterminateDrawable() == null || !getIndeterminateDrawable().isVisible());
    }

    /* renamed from: n */
    private void m9253n() {
        if (getProgressDrawable() != null && getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().m9178u().mo9153d(this.f18985n);
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().mo9184l(this.f18986o);
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().mo9184l(this.f18986o);
        }
    }

    /* renamed from: p */
    private void m9252p() {
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().mo9181r(this.f18986o);
            getIndeterminateDrawable().m9178u().mo9150h();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().mo9181r(this.f18986o);
        }
    }

    @Override // android.widget.ProgressBar
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.f18973b.f18999f;
    }

    @Override // android.widget.ProgressBar
    public C4921j<S> getIndeterminateDrawable() {
        return (C4921j) super.getIndeterminateDrawable();
    }

    public int[] getIndicatorColor() {
        return this.f18973b.f18996c;
    }

    @Override // android.widget.ProgressBar
    public C4913f<S> getProgressDrawable() {
        return (C4913f) super.getProgressDrawable();
    }

    public int getShowAnimationBehavior() {
        return this.f18973b.f18998e;
    }

    public int getTrackColor() {
        return this.f18973b.f18997d;
    }

    public int getTrackCornerRadius() {
        return this.f18973b.f18995b;
    }

    public int getTrackThickness() {
        return this.f18973b.f18994a;
    }

    /* renamed from: h */
    protected void m9258h(boolean z) {
        if (!this.f18976e) {
            return;
        }
        ((AbstractC4915g) getCurrentDrawable()).mo9183p(m9251q(), false, z);
    }

    /* renamed from: i */
    abstract S mo9246i(Context context, AttributeSet attributeSet);

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    /* renamed from: l */
    boolean m9255l() {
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
    public void mo9245o(int i, boolean z) {
        if (!isIndeterminate()) {
            super.setProgress(i);
            if (getProgressDrawable() == null || z) {
                return;
            }
            getProgressDrawable().jumpToCurrentState();
        } else if (getProgressDrawable() == null) {
        } else {
            this.f18974c = i;
            this.f18975d = z;
            this.f18981j = true;
            if (!getIndeterminateDrawable().isVisible() || this.f18980i.m9242a(getContext().getContentResolver()) == 0.0f) {
                this.f18985n.mo9249a(getIndeterminateDrawable());
            } else {
                getIndeterminateDrawable().m9178u().mo9152f();
            }
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m9253n();
        if (m9251q()) {
            m9256k();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f18984m);
        removeCallbacks(this.f18983l);
        ((AbstractC4915g) getCurrentDrawable()).mo9187h();
        m9252p();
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
        AbstractC4919h<S> currentDrawingDelegate = getCurrentDrawingDelegate();
        if (currentDrawingDelegate == null) {
            return;
        }
        int mo9170e = currentDrawingDelegate.mo9170e();
        int mo9171d = currentDrawingDelegate.mo9171d();
        setMeasuredDimension(mo9170e < 0 ? getMeasuredWidth() : mo9170e + getPaddingLeft() + getPaddingRight(), mo9171d < 0 ? getMeasuredHeight() : mo9171d + getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        m9258h(i == 0);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        m9258h(false);
    }

    /* renamed from: q */
    public boolean m9251q() {
        return C1150w.m21567R(this) && getWindowVisibility() == 0 && m9255l();
    }

    /* renamed from: setAnimatorDurationScaleProvider */
    public void m9250xc47ece3e(C4904a c4904a) {
        this.f18980i = c4904a;
        if (getProgressDrawable() != null) {
            getProgressDrawable().f19031d = c4904a;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f19031d = c4904a;
        }
    }

    public void setHideAnimationBehavior(int i) {
        this.f18973b.f18999f = i;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z) {
        if (z == isIndeterminate()) {
            return;
        }
        if (m9251q() && z) {
            throw new IllegalStateException("Cannot switch to indeterminate mode while the progress indicator is visible.");
        }
        AbstractC4915g abstractC4915g = (AbstractC4915g) getCurrentDrawable();
        if (abstractC4915g != null) {
            abstractC4915g.mo9187h();
        }
        super.setIndeterminate(z);
        AbstractC4915g abstractC4915g2 = (AbstractC4915g) getCurrentDrawable();
        if (abstractC4915g2 != null) {
            abstractC4915g2.mo9183p(m9251q(), false, false);
        }
        this.f18981j = false;
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else if (!(drawable instanceof C4921j)) {
            throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
        } else {
            ((AbstractC4915g) drawable).mo9187h();
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{C2577a.m16677b(getContext(), C2549b.f10911q, -1)};
        }
        if (!Arrays.equals(getIndicatorColor(), iArr)) {
            this.f18973b.f18996c = iArr;
            getIndeterminateDrawable().m9178u().mo9154c();
            invalidate();
        }
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i) {
        if (isIndeterminate()) {
            return;
        }
        mo9245o(i, false);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
        } else if (!(drawable instanceof C4913f)) {
            throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
        } else {
            C4913f c4913f = (C4913f) drawable;
            c4913f.mo9187h();
            super.setProgressDrawable(c4913f);
            c4913f.m9217A(getProgress() / getMax());
        }
    }

    public void setShowAnimationBehavior(int i) {
        this.f18973b.f18998e = i;
        invalidate();
    }

    public void setTrackColor(int i) {
        S s = this.f18973b;
        if (s.f18997d != i) {
            s.f18997d = i;
            invalidate();
        }
    }

    public void setTrackCornerRadius(int i) {
        S s = this.f18973b;
        if (s.f18995b != i) {
            s.f18995b = Math.min(i, s.f18994a / 2);
        }
    }

    public void setTrackThickness(int i) {
        S s = this.f18973b;
        if (s.f18994a != i) {
            s.f18994a = i;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i) {
        if (i == 0 || i == 4 || i == 8) {
            this.f18982k = i;
            return;
        }
        throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
    }
}
