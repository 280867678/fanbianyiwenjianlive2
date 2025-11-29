package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import p006b.p028g.p038l.C1132w;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.recyclerview.widget.f */
/* loaded from: classes.dex */
public class C0725f extends RecyclerView.AbstractC0673o implements RecyclerView.AbstractC0677s {

    /* renamed from: a */
    private static final int[] f3765a = {16842919};

    /* renamed from: b */
    private static final int[] f3766b = new int[0];

    /* renamed from: B */
    final ValueAnimator f3768B;

    /* renamed from: c */
    private final int f3772c;

    /* renamed from: d */
    private final int f3773d;

    /* renamed from: e */
    final StateListDrawable f3774e;

    /* renamed from: f */
    final Drawable f3775f;

    /* renamed from: g */
    private final int f3776g;

    /* renamed from: h */
    private final int f3777h;

    /* renamed from: i */
    private final StateListDrawable f3778i;

    /* renamed from: j */
    private final Drawable f3779j;

    /* renamed from: k */
    private final int f3780k;

    /* renamed from: l */
    private final int f3781l;

    /* renamed from: m */
    int f3782m;

    /* renamed from: n */
    int f3783n;

    /* renamed from: o */
    float f3784o;

    /* renamed from: p */
    int f3785p;

    /* renamed from: q */
    int f3786q;

    /* renamed from: r */
    float f3787r;

    /* renamed from: u */
    private RecyclerView f3790u;

    /* renamed from: s */
    private int f3788s = 0;

    /* renamed from: t */
    private int f3789t = 0;

    /* renamed from: v */
    private boolean f3791v = false;

    /* renamed from: w */
    private boolean f3792w = false;

    /* renamed from: x */
    private int f3793x = 0;

    /* renamed from: y */
    private int f3794y = 0;

    /* renamed from: z */
    private final int[] f3795z = new int[2];

    /* renamed from: A */
    private final int[] f3767A = new int[2];

    /* renamed from: C */
    int f3769C = 0;

    /* renamed from: D */
    private final Runnable f3770D = new RunnableC0726a();

    /* renamed from: E */
    private final RecyclerView.AbstractC0678t f3771E = new C0727b();

    /* renamed from: androidx.recyclerview.widget.f$a */
    /* loaded from: classes.dex */
    class RunnableC0726a implements Runnable {
        RunnableC0726a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0725f.this.mo4458p(500);
        }
    }

    /* renamed from: androidx.recyclerview.widget.f$b */
    /* loaded from: classes.dex */
    class C0727b extends RecyclerView.AbstractC0678t {
        C0727b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0678t
        /* renamed from: b */
        public void mo4200b(RecyclerView recyclerView, int i, int i2) {
            C0725f.this.mo4456A(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    /* renamed from: androidx.recyclerview.widget.f$c */
    /* loaded from: classes.dex */
    private class C0728c extends AnimatorListenerAdapter {

        /* renamed from: a */
        private boolean f3798a = false;

        C0728c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f3798a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f3798a) {
                this.f3798a = false;
            } else if (((Float) C0725f.this.f3768B.getAnimatedValue()).floatValue() == 0.0f) {
                C0725f c0725f = C0725f.this;
                c0725f.f3769C = 0;
                c0725f.mo4462x(0);
            } else {
                C0725f c0725f2 = C0725f.this;
                c0725f2.f3769C = 2;
                c0725f2.mo4461u();
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.f$d */
    /* loaded from: classes.dex */
    private class C0729d implements ValueAnimator.AnimatorUpdateListener {
        C0729d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            C0725f.this.f3774e.setAlpha(floatValue);
            C0725f.this.f3775f.setAlpha(floatValue);
            C0725f.this.mo4461u();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0725f(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i, int i2, int i3) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f3768B = ofFloat;
        this.f3774e = stateListDrawable;
        this.f3775f = drawable;
        this.f3778i = stateListDrawable2;
        this.f3779j = drawable2;
        this.f3776g = Math.max(i, stateListDrawable.getIntrinsicWidth());
        this.f3777h = Math.max(i, drawable.getIntrinsicWidth());
        this.f3780k = Math.max(i, stateListDrawable2.getIntrinsicWidth());
        this.f3781l = Math.max(i, drawable2.getIntrinsicWidth());
        this.f3772c = i2;
        this.f3773d = i3;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        ofFloat.addListener(new C0728c());
        ofFloat.addUpdateListener(new C0729d());
        mo4457i(recyclerView);
    }

    /* renamed from: B */
    private void m4235B(float f) {
        int[] m4241o = m4241o();
        float max = Math.max(m4241o[0], Math.min(m4241o[1], f));
        if (Math.abs(this.f3783n - max) < 2.0f) {
            return;
        }
        int m4245w = m4245w(this.f3784o, max, m4241o, this.f3790u.computeVerticalScrollRange(), this.f3790u.computeVerticalScrollOffset(), this.f3789t);
        if (m4245w != 0) {
            this.f3790u.scrollBy(0, m4245w);
        }
        this.f3784o = max;
    }

    /* renamed from: j */
    private void m4236j() {
        this.f3790u.removeCallbacks(this.f3770D);
    }

    /* renamed from: k */
    private void m4237k() {
        this.f3790u.mo3787a1(this);
        this.f3790u.mo3790b1(this);
        this.f3790u.mo3792c1(this.f3771E);
        m4236j();
    }

    /* renamed from: l */
    private void m4238l(Canvas canvas) {
        int i = this.f3789t;
        int i2 = this.f3780k;
        int i3 = i - i2;
        int i4 = this.f3786q;
        int i5 = this.f3785p;
        int i6 = i4 - (i5 / 2);
        this.f3778i.setBounds(0, 0, i5, i2);
        this.f3779j.setBounds(0, 0, this.f3788s, this.f3781l);
        canvas.translate(0.0f, i3);
        this.f3779j.draw(canvas);
        canvas.translate(i6, 0.0f);
        this.f3778i.draw(canvas);
        canvas.translate(-i6, -i3);
    }

    /* renamed from: m */
    private void m4239m(Canvas canvas) {
        int i = this.f3788s;
        int i2 = this.f3776g;
        int i3 = i - i2;
        int i4 = this.f3783n;
        int i5 = this.f3782m;
        int i6 = i4 - (i5 / 2);
        this.f3774e.setBounds(0, 0, i2, i5);
        this.f3775f.setBounds(0, 0, this.f3777h, this.f3789t);
        if (m4243r()) {
            this.f3775f.draw(canvas);
            canvas.translate(this.f3776g, i6);
            canvas.scale(-1.0f, 1.0f);
            this.f3774e.draw(canvas);
            canvas.scale(-1.0f, 1.0f);
            i3 = this.f3776g;
        } else {
            canvas.translate(i3, 0.0f);
            this.f3775f.draw(canvas);
            canvas.translate(0.0f, i6);
            this.f3774e.draw(canvas);
        }
        canvas.translate(-i3, -i6);
    }

    /* renamed from: n */
    private int[] m4240n() {
        int[] iArr = this.f3767A;
        int i = this.f3773d;
        iArr[0] = i;
        iArr[1] = this.f3788s - i;
        return iArr;
    }

    /* renamed from: o */
    private int[] m4241o() {
        int[] iArr = this.f3795z;
        int i = this.f3773d;
        iArr[0] = i;
        iArr[1] = this.f3789t - i;
        return iArr;
    }

    /* renamed from: q */
    private void m4242q(float f) {
        int[] m4240n = m4240n();
        float max = Math.max(m4240n[0], Math.min(m4240n[1], f));
        if (Math.abs(this.f3786q - max) < 2.0f) {
            return;
        }
        int m4245w = m4245w(this.f3787r, max, m4240n, this.f3790u.computeHorizontalScrollRange(), this.f3790u.computeHorizontalScrollOffset(), this.f3788s);
        if (m4245w != 0) {
            this.f3790u.scrollBy(m4245w, 0);
        }
        this.f3787r = max;
    }

    /* renamed from: r */
    private boolean m4243r() {
        return C1132w.m6249B(this.f3790u) == 1;
    }

    /* renamed from: v */
    private void m4244v(int i) {
        m4236j();
        this.f3790u.postDelayed(this.f3770D, i);
    }

    /* renamed from: w */
    private int m4245w(float f, float f2, int[] iArr, int i, int i2, int i3) {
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
    private void m4246y() {
        this.f3790u.mo3835h(this);
        this.f3790u.mo3845k(this);
        this.f3790u.mo3847l(this.f3771E);
    }

    /* renamed from: A */
    void mo4456A(int i, int i2) {
        int computeVerticalScrollRange = this.f3790u.computeVerticalScrollRange();
        int i3 = this.f3789t;
        this.f3791v = computeVerticalScrollRange - i3 > 0 && i3 >= this.f3772c;
        int computeHorizontalScrollRange = this.f3790u.computeHorizontalScrollRange();
        int i4 = this.f3788s;
        boolean z = computeHorizontalScrollRange - i4 > 0 && i4 >= this.f3772c;
        this.f3792w = z;
        boolean z2 = this.f3791v;
        if (!z2 && !z) {
            if (this.f3793x == 0) {
                return;
            }
            mo4462x(0);
            return;
        }
        if (z2) {
            float f = i3;
            this.f3783n = (int) ((f * (i2 + (f / 2.0f))) / computeVerticalScrollRange);
            this.f3782m = Math.min(i3, (i3 * i3) / computeVerticalScrollRange);
        }
        if (this.f3792w) {
            float f2 = i4;
            this.f3786q = (int) ((f2 * (i + (f2 / 2.0f))) / computeHorizontalScrollRange);
            this.f3785p = Math.min(i4, (i4 * i4) / computeHorizontalScrollRange);
        }
        int i5 = this.f3793x;
        if (i5 != 0 && i5 != 1) {
            return;
        }
        mo4462x(1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0673o
    /* renamed from: h */
    public void mo4188h(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0652a0 c0652a0) {
        if (this.f3788s != this.f3790u.getWidth() || this.f3789t != this.f3790u.getHeight()) {
            this.f3788s = this.f3790u.getWidth();
            this.f3789t = this.f3790u.getHeight();
            mo4462x(0);
        } else if (this.f3769C == 0) {
        } else {
            if (this.f3791v) {
                m4239m(canvas);
            }
            if (!this.f3792w) {
                return;
            }
            m4238l(canvas);
        }
    }

    /* renamed from: i */
    public void mo4457i(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f3790u;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            m4237k();
        }
        this.f3790u = recyclerView;
        if (recyclerView == null) {
            return;
        }
        m4246y();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0677s
    public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i = this.f3793x;
        if (i == 1) {
            boolean mo4460t = mo4460t(motionEvent.getX(), motionEvent.getY());
            boolean mo4459s = mo4459s(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (!mo4460t && !mo4459s) {
                return false;
            }
            if (mo4459s) {
                this.f3794y = 1;
                this.f3787r = (int) motionEvent.getX();
            } else if (mo4460t) {
                this.f3794y = 2;
                this.f3784o = (int) motionEvent.getY();
            }
            mo4462x(2);
        } else if (i != 2) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0677s
    /* renamed from: onRequestDisallowInterceptTouchEvent */
    public void mo32987x839c8bb2(boolean z) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0677s
    public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f3793x == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean mo4460t = mo4460t(motionEvent.getX(), motionEvent.getY());
            boolean mo4459s = mo4459s(motionEvent.getX(), motionEvent.getY());
            if (!mo4460t && !mo4459s) {
                return;
            }
            if (mo4459s) {
                this.f3794y = 1;
                this.f3787r = (int) motionEvent.getX();
            } else if (mo4460t) {
                this.f3794y = 2;
                this.f3784o = (int) motionEvent.getY();
            }
            mo4462x(2);
        } else if (motionEvent.getAction() == 1 && this.f3793x == 2) {
            this.f3784o = 0.0f;
            this.f3787r = 0.0f;
            mo4462x(1);
            this.f3794y = 0;
        } else if (motionEvent.getAction() != 2 || this.f3793x != 2) {
        } else {
            mo4463z();
            if (this.f3794y == 1) {
                m4242q(motionEvent.getX());
            }
            if (this.f3794y != 2) {
                return;
            }
            m4235B(motionEvent.getY());
        }
    }

    /* renamed from: p */
    void mo4458p(int i) {
        int i2 = this.f3769C;
        if (i2 == 1) {
            this.f3768B.cancel();
        } else if (i2 != 2) {
            return;
        }
        this.f3769C = 3;
        ValueAnimator valueAnimator = this.f3768B;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f3768B.setDuration(i);
        this.f3768B.start();
    }

    /* renamed from: s */
    boolean mo4459s(float f, float f2) {
        if (f2 >= this.f3789t - this.f3780k) {
            int i = this.f3786q;
            int i2 = this.f3785p;
            if (f >= i - (i2 / 2) && f <= i + (i2 / 2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: t */
    boolean mo4460t(float f, float f2) {
        if (!m4243r() ? f >= this.f3788s - this.f3776g : f <= this.f3776g) {
            int i = this.f3783n;
            int i2 = this.f3782m;
            if (f2 >= i - (i2 / 2) && f2 <= i + (i2 / 2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: u */
    void mo4461u() {
        this.f3790u.invalidate();
    }

    /* renamed from: x */
    void mo4462x(int i) {
        int i2;
        if (i == 2 && this.f3793x != 2) {
            this.f3774e.setState(f3765a);
            m4236j();
        }
        if (i == 0) {
            mo4461u();
        } else {
            mo4463z();
        }
        if (this.f3793x != 2 || i == 2) {
            if (i == 1) {
                i2 = 1500;
            }
            this.f3793x = i;
        }
        this.f3774e.setState(f3766b);
        i2 = 1200;
        m4244v(i2);
        this.f3793x = i;
    }

    /* renamed from: z */
    public void mo4463z() {
        int i = this.f3769C;
        if (i != 0) {
            if (i != 3) {
                return;
            }
            this.f3768B.cancel();
        }
        this.f3769C = 1;
        ValueAnimator valueAnimator = this.f3768B;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f3768B.setDuration(500L);
        this.f3768B.setStartDelay(0L);
        this.f3768B.start();
    }
}
