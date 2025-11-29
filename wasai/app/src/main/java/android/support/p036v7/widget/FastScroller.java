package android.support.p036v7.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.support.p025v4.view.ViewCompat;
import android.support.p036v7.widget.RecyclerView;
import android.view.MotionEvent;
import com.tencent.imsdk.TIMImageElem;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.v7.widget.an */
/* loaded from: classes.dex */
public class FastScroller extends RecyclerView.AbstractC0657h implements RecyclerView.AbstractC0666m {

    /* renamed from: k */
    private static final int[] f3870k = {16842919};

    /* renamed from: l */
    private static final int[] f3871l = new int[0];

    /* renamed from: a */
    final StateListDrawable f3877a;

    /* renamed from: b */
    final Drawable f3878b;

    /* renamed from: c */
    int f3879c;

    /* renamed from: d */
    int f3880d;

    /* renamed from: e */
    float f3881e;

    /* renamed from: f */
    int f3882f;

    /* renamed from: g */
    int f3883g;

    /* renamed from: h */
    float f3884h;

    /* renamed from: m */
    private final int f3887m;

    /* renamed from: n */
    private final int f3888n;

    /* renamed from: o */
    private final int f3889o;

    /* renamed from: p */
    private final int f3890p;

    /* renamed from: q */
    private final StateListDrawable f3891q;

    /* renamed from: r */
    private final Drawable f3892r;

    /* renamed from: s */
    private final int f3893s;

    /* renamed from: t */
    private final int f3894t;

    /* renamed from: w */
    private RecyclerView f3897w;

    /* renamed from: u */
    private int f3895u = 0;

    /* renamed from: v */
    private int f3896v = 0;

    /* renamed from: x */
    private boolean f3898x = false;

    /* renamed from: y */
    private boolean f3899y = false;

    /* renamed from: z */
    private int f3900z = 0;

    /* renamed from: A */
    private int f3872A = 0;

    /* renamed from: B */
    private final int[] f3873B = new int[2];

    /* renamed from: C */
    private final int[] f3874C = new int[2];

    /* renamed from: i */
    final ValueAnimator f3885i = ValueAnimator.ofFloat(0.0f, 1.0f);

    /* renamed from: j */
    int f3886j = 0;

    /* renamed from: D */
    private final Runnable f3875D = new Runnable() { // from class: android.support.v7.widget.an.1
        @Override // java.lang.Runnable
        public void run() {
            FastScroller.this.m22277b(500);
        }
    };

    /* renamed from: E */
    private final RecyclerView.AbstractC0667n f3876E = new RecyclerView.AbstractC0667n() { // from class: android.support.v7.widget.an.2
        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0667n
        /* renamed from: a */
        public void mo3540a(RecyclerView recyclerView, int i, int i2) {
            FastScroller.this.m22283a(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    };

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0666m
    public void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FastScroller(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i, int i2, int i3) {
        this.f3877a = stateListDrawable;
        this.f3878b = drawable;
        this.f3891q = stateListDrawable2;
        this.f3892r = drawable2;
        this.f3889o = Math.max(i, stateListDrawable.getIntrinsicWidth());
        this.f3890p = Math.max(i, drawable.getIntrinsicWidth());
        this.f3893s = Math.max(i, stateListDrawable2.getIntrinsicWidth());
        this.f3894t = Math.max(i, drawable2.getIntrinsicWidth());
        this.f3887m = i2;
        this.f3888n = i3;
        this.f3877a.setAlpha(TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        this.f3878b.setAlpha(TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        this.f3885i.addListener(new C0737a());
        this.f3885i.addUpdateListener(new C0738b());
        m22281a(recyclerView);
    }

    /* renamed from: a */
    public void m22281a(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f3897w;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                m22273d();
            }
            this.f3897w = recyclerView;
            if (this.f3897w != null) {
                m22275c();
            }
        }
    }

    /* renamed from: c */
    private void m22275c() {
        this.f3897w.addItemDecoration(this);
        this.f3897w.addOnItemTouchListener(this);
        this.f3897w.addOnScrollListener(this.f3876E);
    }

    /* renamed from: d */
    private void m22273d() {
        this.f3897w.removeItemDecoration(this);
        this.f3897w.removeOnItemTouchListener(this);
        this.f3897w.removeOnScrollListener(this.f3876E);
        m22271f();
    }

    /* renamed from: a */
    void m22288a() {
        this.f3897w.invalidate();
    }

    /* renamed from: a */
    void m22284a(int i) {
        if (i == 2 && this.f3900z != 2) {
            this.f3877a.setState(f3870k);
            m22271f();
        }
        if (i == 0) {
            m22288a();
        } else {
            m22280b();
        }
        if (this.f3900z == 2 && i != 2) {
            this.f3877a.setState(f3871l);
            m22274c(1200);
        } else if (i == 1) {
            m22274c(1500);
        }
        this.f3900z = i;
    }

    /* renamed from: e */
    private boolean m22272e() {
        return ViewCompat.m23671f(this.f3897w) == 1;
    }

    /* renamed from: b */
    public void m22280b() {
        int i = this.f3886j;
        if (i != 0) {
            if (i == 3) {
                this.f3885i.cancel();
            } else {
                return;
            }
        }
        this.f3886j = 1;
        ValueAnimator valueAnimator = this.f3885i;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f3885i.setDuration(500L);
        this.f3885i.setStartDelay(0L);
        this.f3885i.start();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: b */
    void m22277b(int i) {
        switch (this.f3886j) {
            case 1:
                this.f3885i.cancel();
                break;
            case 2:
                break;
            default:
                return;
        }
        this.f3886j = 3;
        ValueAnimator valueAnimator = this.f3885i;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f3885i.setDuration(i);
        this.f3885i.start();
    }

    /* renamed from: f */
    private void m22271f() {
        this.f3897w.removeCallbacks(this.f3875D);
    }

    /* renamed from: c */
    private void m22274c(int i) {
        m22271f();
        this.f3897w.postDelayed(this.f3875D, i);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0657h
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0678u uVar) {
        if (this.f3895u != this.f3897w.getWidth() || this.f3896v != this.f3897w.getHeight()) {
            this.f3895u = this.f3897w.getWidth();
            this.f3896v = this.f3897w.getHeight();
            m22284a(0);
        } else if (this.f3886j != 0) {
            if (this.f3898x) {
                m22282a(canvas);
            }
            if (this.f3899y) {
                m22276b(canvas);
            }
        }
    }

    /* renamed from: a */
    private void m22282a(Canvas canvas) {
        int i = this.f3895u;
        int i2 = this.f3889o;
        int i3 = i - i2;
        int i4 = this.f3880d;
        int i5 = this.f3879c;
        int i6 = i4 - (i5 / 2);
        this.f3877a.setBounds(0, 0, i2, i5);
        this.f3878b.setBounds(0, 0, this.f3890p, this.f3896v);
        if (m22272e()) {
            this.f3878b.draw(canvas);
            canvas.translate(this.f3889o, i6);
            canvas.scale(-1.0f, 1.0f);
            this.f3877a.draw(canvas);
            canvas.scale(1.0f, 1.0f);
            canvas.translate(-this.f3889o, -i6);
            return;
        }
        canvas.translate(i3, 0.0f);
        this.f3878b.draw(canvas);
        canvas.translate(0.0f, i6);
        this.f3877a.draw(canvas);
        canvas.translate(-i3, -i6);
    }

    /* renamed from: b */
    private void m22276b(Canvas canvas) {
        int i = this.f3896v;
        int i2 = this.f3893s;
        int i3 = i - i2;
        int i4 = this.f3883g;
        int i5 = this.f3882f;
        int i6 = i4 - (i5 / 2);
        this.f3891q.setBounds(0, 0, i5, i2);
        this.f3892r.setBounds(0, 0, this.f3895u, this.f3894t);
        canvas.translate(0.0f, i3);
        this.f3892r.draw(canvas);
        canvas.translate(i6, 0.0f);
        this.f3891q.draw(canvas);
        canvas.translate(-i6, -i3);
    }

    /* renamed from: a */
    void m22283a(int i, int i2) {
        int computeVerticalScrollRange = this.f3897w.computeVerticalScrollRange();
        int i3 = this.f3896v;
        this.f3898x = computeVerticalScrollRange - i3 > 0 && i3 >= this.f3887m;
        int computeHorizontalScrollRange = this.f3897w.computeHorizontalScrollRange();
        int i4 = this.f3895u;
        this.f3899y = computeHorizontalScrollRange - i4 > 0 && i4 >= this.f3887m;
        if (this.f3898x || this.f3899y) {
            if (this.f3898x) {
                float f = i3;
                this.f3880d = (int) ((f * (i2 + (f / 2.0f))) / computeVerticalScrollRange);
                this.f3879c = Math.min(i3, (i3 * i3) / computeVerticalScrollRange);
            }
            if (this.f3899y) {
                float f2 = i4;
                this.f3883g = (int) ((f2 * (i + (f2 / 2.0f))) / computeHorizontalScrollRange);
                this.f3882f = Math.min(i4, (i4 * i4) / computeHorizontalScrollRange);
            }
            int i5 = this.f3900z;
            if (i5 == 0 || i5 == 1) {
                m22284a(1);
            }
        } else if (this.f3900z != 0) {
            m22284a(0);
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0666m
    public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i = this.f3900z;
        if (i != 1) {
            return i == 2;
        }
        boolean a = m22286a(motionEvent.getX(), motionEvent.getY());
        boolean b = m22278b(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0) {
            return false;
        }
        if (!a && !b) {
            return false;
        }
        if (b) {
            this.f3872A = 1;
            this.f3884h = (int) motionEvent.getX();
        } else if (a) {
            this.f3872A = 2;
            this.f3881e = (int) motionEvent.getY();
        }
        m22284a(2);
        return true;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0666m
    public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f3900z != 0) {
            if (motionEvent.getAction() == 0) {
                boolean a = m22286a(motionEvent.getX(), motionEvent.getY());
                boolean b = m22278b(motionEvent.getX(), motionEvent.getY());
                if (a || b) {
                    if (b) {
                        this.f3872A = 1;
                        this.f3884h = (int) motionEvent.getX();
                    } else if (a) {
                        this.f3872A = 2;
                        this.f3881e = (int) motionEvent.getY();
                    }
                    m22284a(2);
                }
            } else if (motionEvent.getAction() == 1 && this.f3900z == 2) {
                this.f3881e = 0.0f;
                this.f3884h = 0.0f;
                m22284a(1);
                this.f3872A = 0;
            } else if (motionEvent.getAction() == 2 && this.f3900z == 2) {
                m22280b();
                if (this.f3872A == 1) {
                    m22279b(motionEvent.getX());
                }
                if (this.f3872A == 2) {
                    m22287a(motionEvent.getY());
                }
            }
        }
    }

    /* renamed from: a */
    private void m22287a(float f) {
        int[] g = m22270g();
        float max = Math.max(g[0], Math.min(g[1], f));
        if (Math.abs(this.f3880d - max) >= 2.0f) {
            int a = m22285a(this.f3881e, max, g, this.f3897w.computeVerticalScrollRange(), this.f3897w.computeVerticalScrollOffset(), this.f3896v);
            if (a != 0) {
                this.f3897w.scrollBy(0, a);
            }
            this.f3881e = max;
        }
    }

    /* renamed from: b */
    private void m22279b(float f) {
        int[] h = m22269h();
        float max = Math.max(h[0], Math.min(h[1], f));
        if (Math.abs(this.f3883g - max) >= 2.0f) {
            int a = m22285a(this.f3884h, max, h, this.f3897w.computeHorizontalScrollRange(), this.f3897w.computeHorizontalScrollOffset(), this.f3895u);
            if (a != 0) {
                this.f3897w.scrollBy(a, 0);
            }
            this.f3884h = max;
        }
    }

    /* renamed from: a */
    private int m22285a(float f, float f2, int[] iArr, int i, int i2, int i3) {
        int i4 = iArr[1] - iArr[0];
        if (i4 == 0) {
            return 0;
        }
        int i5 = i - i3;
        int i6 = (int) (((f2 - f) / i4) * i5);
        int i7 = i2 + i6;
        if (i7 >= i5 || i7 < 0) {
            return 0;
        }
        return i6;
    }

    /* renamed from: a */
    boolean m22286a(float f, float f2) {
        if (!m22272e() ? f >= this.f3895u - this.f3889o : f <= this.f3889o / 2) {
            int i = this.f3880d;
            int i2 = this.f3879c;
            if (f2 >= i - (i2 / 2) && f2 <= i + (i2 / 2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    boolean m22278b(float f, float f2) {
        if (f2 >= this.f3896v - this.f3893s) {
            int i = this.f3883g;
            int i2 = this.f3882f;
            if (f >= i - (i2 / 2) && f <= i + (i2 / 2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    private int[] m22270g() {
        int[] iArr = this.f3873B;
        int i = this.f3888n;
        iArr[0] = i;
        iArr[1] = this.f3896v - i;
        return iArr;
    }

    /* renamed from: h */
    private int[] m22269h() {
        int[] iArr = this.f3874C;
        int i = this.f3888n;
        iArr[0] = i;
        iArr[1] = this.f3895u - i;
        return iArr;
    }

    /* compiled from: FastScroller.java */
    /* renamed from: android.support.v7.widget.an$a */
    /* loaded from: classes.dex */
    private class C0737a extends AnimatorListenerAdapter {

        /* renamed from: b */
        private boolean f3904b = false;

        C0737a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f3904b) {
                this.f3904b = false;
            } else if (((Float) FastScroller.this.f3885i.getAnimatedValue()).floatValue() == 0.0f) {
                FastScroller anVar = FastScroller.this;
                anVar.f3886j = 0;
                anVar.m22284a(0);
            } else {
                FastScroller anVar2 = FastScroller.this;
                anVar2.f3886j = 2;
                anVar2.m22288a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f3904b = true;
        }
    }

    /* compiled from: FastScroller.java */
    /* renamed from: android.support.v7.widget.an$b */
    /* loaded from: classes.dex */
    private class C0738b implements ValueAnimator.AnimatorUpdateListener {
        C0738b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            FastScroller.this.f3877a.setAlpha(floatValue);
            FastScroller.this.f3878b.setAlpha(floatValue);
            FastScroller.this.m22288a();
        }
    }
}
