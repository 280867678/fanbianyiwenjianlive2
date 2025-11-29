package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import p006b.p028g.p038l.C1150w;

/* renamed from: androidx.recyclerview.widget.f */
/* loaded from: classes.dex */
public class C0742f extends RecyclerView.AbstractC0690o implements RecyclerView.AbstractC0694s {

    /* renamed from: a */
    private static final int[] f3768a = {16842919};

    /* renamed from: b */
    private static final int[] f3769b = new int[0];

    /* renamed from: B */
    final ValueAnimator f3771B;

    /* renamed from: c */
    private final int f3775c;

    /* renamed from: d */
    private final int f3776d;

    /* renamed from: e */
    final StateListDrawable f3777e;

    /* renamed from: f */
    final Drawable f3778f;

    /* renamed from: g */
    private final int f3779g;

    /* renamed from: h */
    private final int f3780h;

    /* renamed from: i */
    private final StateListDrawable f3781i;

    /* renamed from: j */
    private final Drawable f3782j;

    /* renamed from: k */
    private final int f3783k;

    /* renamed from: l */
    private final int f3784l;

    /* renamed from: m */
    int f3785m;

    /* renamed from: n */
    int f3786n;

    /* renamed from: o */
    float f3787o;

    /* renamed from: p */
    int f3788p;

    /* renamed from: q */
    int f3789q;

    /* renamed from: r */
    float f3790r;

    /* renamed from: u */
    private RecyclerView f3793u;

    /* renamed from: s */
    private int f3791s = 0;

    /* renamed from: t */
    private int f3792t = 0;

    /* renamed from: v */
    private boolean f3794v = false;

    /* renamed from: w */
    private boolean f3795w = false;

    /* renamed from: x */
    private int f3796x = 0;

    /* renamed from: y */
    private int f3797y = 0;

    /* renamed from: z */
    private final int[] f3798z = new int[2];

    /* renamed from: A */
    private final int[] f3770A = new int[2];

    /* renamed from: C */
    int f3772C = 0;

    /* renamed from: D */
    private final Runnable f3773D = new RunnableC0743a();

    /* renamed from: E */
    private final RecyclerView.AbstractC0695t f3774E = new C0744b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.f$a */
    /* loaded from: classes.dex */
    public class RunnableC0743a implements Runnable {
        RunnableC0743a() {
            C0742f.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0742f.this.m23211p(500);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.f$b */
    /* loaded from: classes.dex */
    public class C0744b extends RecyclerView.AbstractC0695t {
        C0744b() {
            C0742f.this = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0695t
        /* renamed from: b */
        public void mo6483b(RecyclerView recyclerView, int i, int i2) {
            C0742f.this.m23220A(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.recyclerview.widget.f$c */
    /* loaded from: classes.dex */
    public class C0745c extends AnimatorListenerAdapter {

        /* renamed from: a */
        private boolean f3801a = false;

        C0745c() {
            C0742f.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f3801a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f3801a) {
                this.f3801a = false;
            } else if (((Float) C0742f.this.f3771B.getAnimatedValue()).floatValue() == 0.0f) {
                C0742f c0742f = C0742f.this;
                c0742f.f3772C = 0;
                c0742f.m23203x(0);
            } else {
                C0742f c0742f2 = C0742f.this;
                c0742f2.f3772C = 2;
                c0742f2.m23206u();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.recyclerview.widget.f$d */
    /* loaded from: classes.dex */
    public class C0746d implements ValueAnimator.AnimatorUpdateListener {
        C0746d() {
            C0742f.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            C0742f.this.f3777e.setAlpha(floatValue);
            C0742f.this.f3778f.setAlpha(floatValue);
            C0742f.this.m23206u();
        }
    }

    public C0742f(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i, int i2, int i3) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f3771B = ofFloat;
        this.f3777e = stateListDrawable;
        this.f3778f = drawable;
        this.f3781i = stateListDrawable2;
        this.f3782j = drawable2;
        this.f3779g = Math.max(i, stateListDrawable.getIntrinsicWidth());
        this.f3780h = Math.max(i, drawable.getIntrinsicWidth());
        this.f3783k = Math.max(i, stateListDrawable2.getIntrinsicWidth());
        this.f3784l = Math.max(i, drawable2.getIntrinsicWidth());
        this.f3775c = i2;
        this.f3776d = i3;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        ofFloat.addListener(new C0745c());
        ofFloat.addUpdateListener(new C0746d());
        m23218i(recyclerView);
    }

    /* renamed from: B */
    private void m23219B(float f) {
        int[] m23212o = m23212o();
        float max = Math.max(m23212o[0], Math.min(m23212o[1], f));
        if (Math.abs(this.f3786n - max) < 2.0f) {
            return;
        }
        int m23204w = m23204w(this.f3787o, max, m23212o, this.f3793u.computeVerticalScrollRange(), this.f3793u.computeVerticalScrollOffset(), this.f3792t);
        if (m23204w != 0) {
            this.f3793u.scrollBy(0, m23204w);
        }
        this.f3787o = max;
    }

    /* renamed from: j */
    private void m23217j() {
        this.f3793u.removeCallbacks(this.f3773D);
    }

    /* renamed from: k */
    private void m23216k() {
        this.f3793u.m23751a1(this);
        this.f3793u.m23749b1(this);
        this.f3793u.m23746c1(this.f3774E);
        m23217j();
    }

    /* renamed from: l */
    private void m23215l(Canvas canvas) {
        int i = this.f3792t;
        int i2 = this.f3783k;
        int i3 = i - i2;
        int i4 = this.f3789q;
        int i5 = this.f3788p;
        int i6 = i4 - (i5 / 2);
        this.f3781i.setBounds(0, 0, i5, i2);
        this.f3782j.setBounds(0, 0, this.f3791s, this.f3784l);
        canvas.translate(0.0f, i3);
        this.f3782j.draw(canvas);
        canvas.translate(i6, 0.0f);
        this.f3781i.draw(canvas);
        canvas.translate(-i6, -i3);
    }

    /* renamed from: m */
    private void m23214m(Canvas canvas) {
        int i = this.f3791s;
        int i2 = this.f3779g;
        int i3 = i - i2;
        int i4 = this.f3786n;
        int i5 = this.f3785m;
        int i6 = i4 - (i5 / 2);
        this.f3777e.setBounds(0, 0, i2, i5);
        this.f3778f.setBounds(0, 0, this.f3780h, this.f3792t);
        if (m23209r()) {
            this.f3778f.draw(canvas);
            canvas.translate(this.f3779g, i6);
            canvas.scale(-1.0f, 1.0f);
            this.f3777e.draw(canvas);
            canvas.scale(-1.0f, 1.0f);
            i3 = this.f3779g;
        } else {
            canvas.translate(i3, 0.0f);
            this.f3778f.draw(canvas);
            canvas.translate(0.0f, i6);
            this.f3777e.draw(canvas);
        }
        canvas.translate(-i3, -i6);
    }

    /* renamed from: n */
    private int[] m23213n() {
        int[] iArr = this.f3770A;
        int i = this.f3776d;
        iArr[0] = i;
        iArr[1] = this.f3791s - i;
        return iArr;
    }

    /* renamed from: o */
    private int[] m23212o() {
        int[] iArr = this.f3798z;
        int i = this.f3776d;
        iArr[0] = i;
        iArr[1] = this.f3792t - i;
        return iArr;
    }

    /* renamed from: q */
    private void m23210q(float f) {
        int[] m23213n = m23213n();
        float max = Math.max(m23213n[0], Math.min(m23213n[1], f));
        if (Math.abs(this.f3789q - max) < 2.0f) {
            return;
        }
        int m23204w = m23204w(this.f3790r, max, m23213n, this.f3793u.computeHorizontalScrollRange(), this.f3793u.computeHorizontalScrollOffset(), this.f3791s);
        if (m23204w != 0) {
            this.f3793u.scrollBy(m23204w, 0);
        }
        this.f3790r = max;
    }

    /* renamed from: r */
    private boolean m23209r() {
        return C1150w.m21599B(this.f3793u) == 1;
    }

    /* renamed from: v */
    private void m23205v(int i) {
        m23217j();
        this.f3793u.postDelayed(this.f3773D, i);
    }

    /* renamed from: w */
    private int m23204w(float f, float f2, int[] iArr, int i, int i2, int i3) {
        int i4 = iArr[1] - iArr[0];
        if (i4 == 0) {
            return 0;
        }
        int i5 = i - i3;
        int i6 = (int) (((f2 - f) / i4) * i5);
        int i7 = i2 + i6;
        if (i7 < i5 && i7 >= 0) {
            return i6;
        }
        return 0;
    }

    /* renamed from: y */
    private void m23202y() {
        this.f3793u.m23733h(this);
        this.f3793u.m23724k(this);
        this.f3793u.m23721l(this.f3774E);
    }

    /* renamed from: A */
    void m23220A(int i, int i2) {
        int computeVerticalScrollRange = this.f3793u.computeVerticalScrollRange();
        int i3 = this.f3792t;
        this.f3794v = computeVerticalScrollRange - i3 > 0 && i3 >= this.f3775c;
        int computeHorizontalScrollRange = this.f3793u.computeHorizontalScrollRange();
        int i4 = this.f3791s;
        boolean z = computeHorizontalScrollRange - i4 > 0 && i4 >= this.f3775c;
        this.f3795w = z;
        boolean z2 = this.f3794v;
        if (!z2 && !z) {
            if (this.f3796x == 0) {
                return;
            }
            m23203x(0);
            return;
        }
        if (z2) {
            float f = i3;
            this.f3786n = (int) ((f * (i2 + (f / 2.0f))) / computeVerticalScrollRange);
            this.f3785m = Math.min(i3, (i3 * i3) / computeVerticalScrollRange);
        }
        if (this.f3795w) {
            float f2 = i4;
            this.f3789q = (int) ((f2 * (i + (f2 / 2.0f))) / computeHorizontalScrollRange);
            this.f3788p = Math.min(i4, (i4 * i4) / computeHorizontalScrollRange);
        }
        int i5 = this.f3796x;
        if (i5 != 0 && i5 != 1) {
            return;
        }
        m23203x(1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0690o
    /* renamed from: h */
    public void mo7402h(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0669a0 c0669a0) {
        if (this.f3791s != this.f3793u.getWidth() || this.f3792t != this.f3793u.getHeight()) {
            this.f3791s = this.f3793u.getWidth();
            this.f3792t = this.f3793u.getHeight();
            m23203x(0);
        } else if (this.f3772C == 0) {
        } else {
            if (this.f3794v) {
                m23214m(canvas);
            }
            if (!this.f3795w) {
                return;
            }
            m23215l(canvas);
        }
    }

    /* renamed from: i */
    public void m23218i(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f3793u;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            m23216k();
        }
        this.f3793u = recyclerView;
        if (recyclerView == null) {
            return;
        }
        m23202y();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0694s
    public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i = this.f3796x;
        if (i == 1) {
            boolean m23207t = m23207t(motionEvent.getX(), motionEvent.getY());
            boolean m23208s = m23208s(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (!m23207t && !m23208s) {
                return false;
            }
            if (m23208s) {
                this.f3797y = 1;
                this.f3790r = (int) motionEvent.getX();
            } else if (m23207t) {
                this.f3797y = 2;
                this.f3787o = (int) motionEvent.getY();
            }
            m23203x(2);
        } else if (i != 2) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0694s
    /* renamed from: onRequestDisallowInterceptTouchEvent */
    public void mo12904x839c8bb2(boolean z) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0694s
    public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f3796x == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean m23207t = m23207t(motionEvent.getX(), motionEvent.getY());
            boolean m23208s = m23208s(motionEvent.getX(), motionEvent.getY());
            if (!m23207t && !m23208s) {
                return;
            }
            if (m23208s) {
                this.f3797y = 1;
                this.f3790r = (int) motionEvent.getX();
            } else if (m23207t) {
                this.f3797y = 2;
                this.f3787o = (int) motionEvent.getY();
            }
            m23203x(2);
        } else if (motionEvent.getAction() == 1 && this.f3796x == 2) {
            this.f3787o = 0.0f;
            this.f3790r = 0.0f;
            m23203x(1);
            this.f3797y = 0;
        } else if (motionEvent.getAction() != 2 || this.f3796x != 2) {
        } else {
            m23201z();
            if (this.f3797y == 1) {
                m23210q(motionEvent.getX());
            }
            if (this.f3797y != 2) {
                return;
            }
            m23219B(motionEvent.getY());
        }
    }

    /* renamed from: p */
    void m23211p(int i) {
        int i2 = this.f3772C;
        if (i2 == 1) {
            this.f3771B.cancel();
        } else if (i2 != 2) {
            return;
        }
        this.f3772C = 3;
        ValueAnimator valueAnimator = this.f3771B;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f3771B.setDuration(i);
        this.f3771B.start();
    }

    /* renamed from: s */
    boolean m23208s(float f, float f2) {
        if (f2 >= this.f3792t - this.f3783k) {
            int i = this.f3789q;
            int i2 = this.f3788p;
            if (f >= i - (i2 / 2) && f <= i + (i2 / 2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: t */
    boolean m23207t(float f, float f2) {
        if (!m23209r() ? f >= this.f3791s - this.f3779g : f <= this.f3779g) {
            int i = this.f3786n;
            int i2 = this.f3785m;
            if (f2 >= i - (i2 / 2) && f2 <= i + (i2 / 2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: u */
    void m23206u() {
        this.f3793u.invalidate();
    }

    /* renamed from: x */
    void m23203x(int i) {
        int i2;
        if (i == 2 && this.f3796x != 2) {
            this.f3777e.setState(f3768a);
            m23217j();
        }
        if (i == 0) {
            m23206u();
        } else {
            m23201z();
        }
        if (this.f3796x != 2 || i == 2) {
            if (i == 1) {
                i2 = 1500;
            }
            this.f3796x = i;
        }
        this.f3777e.setState(f3769b);
        i2 = 1200;
        m23205v(i2);
        this.f3796x = i;
    }

    /* renamed from: z */
    public void m23201z() {
        int i = this.f3772C;
        if (i != 0) {
            if (i != 3) {
                return;
            }
            this.f3771B.cancel();
        }
        this.f3772C = 1;
        ValueAnimator valueAnimator = this.f3771B;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f3771B.setDuration(500L);
        this.f3771B.setStartDelay(0L);
        this.f3771B.start();
    }
}
