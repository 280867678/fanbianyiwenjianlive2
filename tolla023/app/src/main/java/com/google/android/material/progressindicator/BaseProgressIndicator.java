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
import com.google.android.material.internal.C4956n;
import com.google.android.material.progressindicator.AbstractC4978b;
import com.google.android.material.theme.p330a.C5108a;
import java.util.Arrays;
import p006b.p028g.p038l.C1158w;
import p006b.p059r.p060a.p061a.AbstractC1351b;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p173p.C2601a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public abstract class BaseProgressIndicator<S extends AbstractC4978b> extends ProgressBar {

    /* renamed from: a */
    static final int f19145a = C2582k.f11174F;

    /* renamed from: b */
    S f19146b;

    /* renamed from: c */
    private int f19147c;

    /* renamed from: d */
    private boolean f19148d;

    /* renamed from: f */
    private final int f19150f;

    /* renamed from: g */
    private final int f19151g;

    /* renamed from: h */
    private long f19152h = -1;

    /* renamed from: j */
    private boolean f19154j = false;

    /* renamed from: k */
    private int f19155k = 4;

    /* renamed from: l */
    private final Runnable f19156l = new RunnableC4973a();

    /* renamed from: m */
    private final Runnable f19157m = new RunnableC4974b();

    /* renamed from: n */
    private final AbstractC1351b f19158n = new C4975c();

    /* renamed from: o */
    private final AbstractC1351b f19159o = new C4976d();

    /* renamed from: i */
    C4977a f19153i = new C4977a();

    /* renamed from: e */
    private boolean f19149e = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$a */
    /* loaded from: classes.dex */
    public class RunnableC4973a implements Runnable {
        RunnableC4973a() {
            BaseProgressIndicator.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseProgressIndicator.this.m10166k();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$b */
    /* loaded from: classes.dex */
    public class RunnableC4974b implements Runnable {
        RunnableC4974b() {
            BaseProgressIndicator.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseProgressIndicator.this.m10167j();
            BaseProgressIndicator.this.f19152h = -1L;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$c */
    /* loaded from: classes.dex */
    public class C4975c extends AbstractC1351b {
        C4975c() {
            BaseProgressIndicator.this = r1;
        }

        @Override // p006b.p059r.p060a.p061a.AbstractC1351b
        /* renamed from: a */
        public void mo10159a(Drawable drawable) {
            BaseProgressIndicator.this.setIndeterminate(false);
            BaseProgressIndicator.this.mo10155o(0, false);
            BaseProgressIndicator baseProgressIndicator = BaseProgressIndicator.this;
            baseProgressIndicator.mo10155o(baseProgressIndicator.f19147c, BaseProgressIndicator.this.f19148d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$d */
    /* loaded from: classes.dex */
    public class C4976d extends AbstractC1351b {
        C4976d() {
            BaseProgressIndicator.this = r1;
        }

        @Override // p006b.p059r.p060a.p061a.AbstractC1351b
        /* renamed from: a */
        public void mo10159a(Drawable drawable) {
            super.mo10159a(drawable);
            if (!BaseProgressIndicator.this.f19154j) {
                BaseProgressIndicator baseProgressIndicator = BaseProgressIndicator.this;
                baseProgressIndicator.setVisibility(baseProgressIndicator.f19155k);
            }
        }
    }

    public BaseProgressIndicator(Context context, AttributeSet attributeSet, int i, int i2) {
        super(C5108a.m9536c(context, attributeSet, i, f19145a), attributeSet, i);
        Context context2 = getContext();
        this.f19146b = mo10156i(context2, attributeSet);
        TypedArray m10214h = C4956n.m10214h(context2, attributeSet, C2583l.f11312K, i, i2, new int[0]);
        this.f19150f = m10214h.getInt(C2583l.f11362P, -1);
        this.f19151g = Math.min(m10214h.getInt(C2583l.f11342N, -1), (int) IjkMediaCodecInfo.RANK_MAX);
        m10214h.recycle();
    }

    private AbstractC4992h<S> getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() != null) {
                return getIndeterminateDrawable().m10087v();
            }
            return null;
        } else if (getProgressDrawable() != null) {
            return getProgressDrawable().m10122w();
        } else {
            return null;
        }
    }

    /* renamed from: j */
    public void m10167j() {
        ((AbstractC4988g) getCurrentDrawable()).mo10093p(false, false, true);
        if (m10164m()) {
            setVisibility(4);
        }
    }

    /* renamed from: k */
    public void m10166k() {
        if (this.f19151g > 0) {
            this.f19152h = SystemClock.uptimeMillis();
        }
        setVisibility(0);
    }

    /* renamed from: m */
    private boolean m10164m() {
        return (getProgressDrawable() == null || !getProgressDrawable().isVisible()) && (getIndeterminateDrawable() == null || !getIndeterminateDrawable().isVisible());
    }

    /* renamed from: n */
    private void m10163n() {
        if (getProgressDrawable() != null && getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().m10088u().mo10063d(this.f19158n);
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().mo10094l(this.f19159o);
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().mo10094l(this.f19159o);
        }
    }

    /* renamed from: p */
    private void m10162p() {
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().mo10091r(this.f19159o);
            getIndeterminateDrawable().m10088u().mo10060h();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().mo10091r(this.f19159o);
        }
    }

    @Override // android.widget.ProgressBar
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.f19146b.f19172f;
    }

    @Override // android.widget.ProgressBar
    public C4994j<S> getIndeterminateDrawable() {
        return (C4994j) super.getIndeterminateDrawable();
    }

    public int[] getIndicatorColor() {
        return this.f19146b.f19169c;
    }

    @Override // android.widget.ProgressBar
    public C4986f<S> getProgressDrawable() {
        return (C4986f) super.getProgressDrawable();
    }

    public int getShowAnimationBehavior() {
        return this.f19146b.f19171e;
    }

    public int getTrackColor() {
        return this.f19146b.f19170d;
    }

    public int getTrackCornerRadius() {
        return this.f19146b.f19168b;
    }

    public int getTrackThickness() {
        return this.f19146b.f19167a;
    }

    /* renamed from: h */
    protected void m10168h(boolean z) {
        if (!this.f19149e) {
            return;
        }
        ((AbstractC4988g) getCurrentDrawable()).mo10093p(m10161q(), false, z);
    }

    /* renamed from: i */
    abstract S mo10156i(Context context, AttributeSet attributeSet);

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    /* renamed from: l */
    boolean m10165l() {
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
    public void mo10155o(int i, boolean z) {
        if (!isIndeterminate()) {
            super.setProgress(i);
            if (getProgressDrawable() == null || z) {
                return;
            }
            getProgressDrawable().jumpToCurrentState();
        } else if (getProgressDrawable() == null) {
        } else {
            this.f19147c = i;
            this.f19148d = z;
            this.f19154j = true;
            if (!getIndeterminateDrawable().isVisible() || this.f19153i.m10152a(getContext().getContentResolver()) == 0.0f) {
                this.f19158n.mo10159a(getIndeterminateDrawable());
            } else {
                getIndeterminateDrawable().m10088u().mo10062f();
            }
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m10163n();
        if (m10161q()) {
            m10166k();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f19157m);
        removeCallbacks(this.f19156l);
        ((AbstractC4988g) getCurrentDrawable()).mo10097h();
        m10162p();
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
        AbstractC4992h<S> currentDrawingDelegate = getCurrentDrawingDelegate();
        if (currentDrawingDelegate == null) {
            return;
        }
        int mo10080e = currentDrawingDelegate.mo10080e();
        int mo10081d = currentDrawingDelegate.mo10081d();
        setMeasuredDimension(mo10080e < 0 ? getMeasuredWidth() : mo10080e + getPaddingLeft() + getPaddingRight(), mo10081d < 0 ? getMeasuredHeight() : mo10081d + getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        m10168h(i == 0);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        m10168h(false);
    }

    /* renamed from: q */
    public boolean m10161q() {
        return C1158w.m22612R(this) && getWindowVisibility() == 0 && m10165l();
    }

    /* renamed from: setAnimatorDurationScaleProvider */
    public void m10160xc47ece3e(C4977a c4977a) {
        this.f19153i = c4977a;
        if (getProgressDrawable() != null) {
            getProgressDrawable().f19204d = c4977a;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f19204d = c4977a;
        }
    }

    public void setHideAnimationBehavior(int i) {
        this.f19146b.f19172f = i;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z) {
        if (z == isIndeterminate()) {
            return;
        }
        if (m10161q() && z) {
            throw new IllegalStateException("Cannot switch to indeterminate mode while the progress indicator is visible.");
        }
        AbstractC4988g abstractC4988g = (AbstractC4988g) getCurrentDrawable();
        if (abstractC4988g != null) {
            abstractC4988g.mo10097h();
        }
        super.setIndeterminate(z);
        AbstractC4988g abstractC4988g2 = (AbstractC4988g) getCurrentDrawable();
        if (abstractC4988g2 != null) {
            abstractC4988g2.mo10093p(m10161q(), false, false);
        }
        this.f19154j = false;
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else if (!(drawable instanceof C4994j)) {
            throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
        } else {
            ((AbstractC4988g) drawable).mo10097h();
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{C2601a.m17684b(getContext(), C2573b.f10939q, -1)};
        }
        if (!Arrays.equals(getIndicatorColor(), iArr)) {
            this.f19146b.f19169c = iArr;
            getIndeterminateDrawable().m10088u().mo10064c();
            invalidate();
        }
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i) {
        if (isIndeterminate()) {
            return;
        }
        mo10155o(i, false);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
        } else if (!(drawable instanceof C4986f)) {
            throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
        } else {
            C4986f c4986f = (C4986f) drawable;
            c4986f.mo10097h();
            super.setProgressDrawable(c4986f);
            c4986f.m10127A(getProgress() / getMax());
        }
    }

    public void setShowAnimationBehavior(int i) {
        this.f19146b.f19171e = i;
        invalidate();
    }

    public void setTrackColor(int i) {
        S s = this.f19146b;
        if (s.f19170d != i) {
            s.f19170d = i;
            invalidate();
        }
    }

    public void setTrackCornerRadius(int i) {
        S s = this.f19146b;
        if (s.f19168b != i) {
            s.f19168b = Math.min(i, s.f19167a / 2);
        }
    }

    public void setTrackThickness(int i) {
        S s = this.f19146b;
        if (s.f19167a != i) {
            s.f19167a = i;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i) {
        if (i == 0 || i == 4 || i == 8) {
            this.f19155k = i;
            return;
        }
        throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
    }
}
