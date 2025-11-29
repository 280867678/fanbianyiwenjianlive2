package tencent.p180f1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p458o0.ViewCompat;

/* renamed from: tencent.f1.i */
/* loaded from: classes.dex */
public class FastScroller extends RecyclerView.AbstractC0168n implements RecyclerView.AbstractC0177s {

    /* renamed from: D */
    public static final int[] f8662D = {16842919};

    /* renamed from: E */
    public static final int[] f8663E = new int[0];

    /* renamed from: C */
    public final RecyclerView.AbstractC0178t f8666C;

    /* renamed from: a */
    public final int f8667a;

    /* renamed from: b */
    public final int f8668b;

    /* renamed from: c */
    public final StateListDrawable f8669c;

    /* renamed from: d */
    public final Drawable f8670d;

    /* renamed from: e */
    public final int f8671e;

    /* renamed from: f */
    public final int f8672f;

    /* renamed from: g */
    public final StateListDrawable f8673g;

    /* renamed from: h */
    public final Drawable f8674h;

    /* renamed from: i */
    public final int f8675i;

    /* renamed from: j */
    public final int f8676j;

    /* renamed from: k */
    public int f8677k;

    /* renamed from: l */
    public int f8678l;

    /* renamed from: m */
    public float f8679m;

    /* renamed from: n */
    public int f8680n;

    /* renamed from: o */
    public int f8681o;

    /* renamed from: p */
    public float f8682p;

    /* renamed from: s */
    public RecyclerView f8685s;

    /* renamed from: z */
    public final ValueAnimator f8692z;

    /* renamed from: q */
    public int f8683q = 0;

    /* renamed from: r */
    public int f8684r = 0;

    /* renamed from: t */
    public boolean f8686t = false;

    /* renamed from: u */
    public boolean f8687u = false;

    /* renamed from: v */
    public int f8688v = 0;

    /* renamed from: w */
    public int f8689w = 0;

    /* renamed from: x */
    public final int[] f8690x = new int[2];

    /* renamed from: y */
    public final int[] f8691y = new int[2];

    /* renamed from: A */
    public int f8664A = 0;

    /* renamed from: B */
    public final Runnable f8665B = new RunnableC1810a();

    /* compiled from: FastScroller.java */
    /* renamed from: tencent.f1.i$a */
    /* loaded from: classes.dex */
    public class RunnableC1810a implements Runnable {
        public RunnableC1810a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FastScroller iVar = FastScroller.this;
            int i = iVar.f8664A;
            if (i == 1) {
                iVar.f8692z.cancel();
            } else if (i != 2) {
                return;
            }
            iVar.f8664A = 3;
            ValueAnimator valueAnimator = iVar.f8692z;
            valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
            iVar.f8692z.setDuration(500);
            iVar.f8692z.start();
        }
    }

    /* compiled from: FastScroller.java */
    /* renamed from: tencent.f1.i$b */
    /* loaded from: classes.dex */
    public class C1811b extends RecyclerView.AbstractC0178t {
        public C1811b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0178t
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            FastScroller iVar = FastScroller.this;
            int computeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
            int computeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
            int computeVerticalScrollRange = iVar.f8685s.computeVerticalScrollRange();
            int i3 = iVar.f8684r;
            iVar.f8686t = computeVerticalScrollRange - i3 > 0 && i3 >= iVar.f8667a;
            int computeHorizontalScrollRange = iVar.f8685s.computeHorizontalScrollRange();
            int i4 = iVar.f8683q;
            boolean z = computeHorizontalScrollRange - i4 > 0 && i4 >= iVar.f8667a;
            iVar.f8687u = z;
            boolean z2 = iVar.f8686t;
            if (z2 || z) {
                if (z2) {
                    float f = i3;
                    iVar.f8678l = (int) ((((f / 2.0f) + computeVerticalScrollOffset) * f) / computeVerticalScrollRange);
                    iVar.f8677k = Math.min(i3, (i3 * i3) / computeVerticalScrollRange);
                }
                if (iVar.f8687u) {
                    float f2 = computeHorizontalScrollOffset;
                    float f3 = i4;
                    iVar.f8681o = (int) ((((f3 / 2.0f) + f2) * f3) / computeHorizontalScrollRange);
                    iVar.f8680n = Math.min(i4, (i4 * i4) / computeHorizontalScrollRange);
                }
                int i5 = iVar.f8688v;
                if (i5 == 0 || i5 == 1) {
                    iVar.m8797h(1);
                }
            } else if (iVar.f8688v != 0) {
                iVar.m8797h(0);
            }
        }
    }

    /* compiled from: FastScroller.java */
    /* renamed from: tencent.f1.i$c */
    /* loaded from: classes.dex */
    public class C1812c extends AnimatorListenerAdapter {

        /* renamed from: a */
        public boolean f8693a = false;

        public C1812c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f8693a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f8693a) {
                this.f8693a = false;
            } else if (((Float) FastScroller.this.f8692z.getAnimatedValue()).floatValue() == 0.0f) {
                FastScroller iVar = FastScroller.this;
                iVar.f8664A = 0;
                iVar.m8797h(0);
            } else {
                FastScroller iVar2 = FastScroller.this;
                iVar2.f8664A = 2;
                iVar2.f8685s.invalidate();
            }
        }
    }

    /* compiled from: FastScroller.java */
    /* renamed from: tencent.f1.i$d */
    /* loaded from: classes.dex */
    public class C1813d implements ValueAnimator.AnimatorUpdateListener {
        public C1813d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            FastScroller.this.f8669c.setAlpha(floatValue);
            FastScroller.this.f8670d.setAlpha(floatValue);
            FastScroller.this.f8685s.invalidate();
        }
    }

    public FastScroller(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i, int i2, int i3) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f8692z = ofFloat;
        C1811b bVar = new C1811b();
        this.f8666C = bVar;
        this.f8669c = stateListDrawable;
        this.f8670d = drawable;
        this.f8673g = stateListDrawable2;
        this.f8674h = drawable2;
        this.f8671e = Math.max(i, stateListDrawable.getIntrinsicWidth());
        this.f8672f = Math.max(i, drawable.getIntrinsicWidth());
        this.f8675i = Math.max(i, stateListDrawable2.getIntrinsicWidth());
        this.f8676j = Math.max(i, drawable2.getIntrinsicWidth());
        this.f8667a = i2;
        this.f8668b = i3;
        stateListDrawable.setAlpha(NeuQuant.maxnetpos);
        drawable.setAlpha(NeuQuant.maxnetpos);
        ofFloat.addListener(new C1812c());
        ofFloat.addUpdateListener(new C1813d());
        RecyclerView recyclerView2 = this.f8685s;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                recyclerView2.removeItemDecoration(this);
                this.f8685s.removeOnItemTouchListener(this);
                this.f8685s.removeOnScrollListener(bVar);
                m8801d();
            }
            this.f8685s = recyclerView;
            recyclerView.addItemDecoration(this);
            this.f8685s.addOnItemTouchListener(this);
            this.f8685s.addOnScrollListener(bVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0177s
    /* renamed from: a */
    public boolean mo8804a(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i = this.f8688v;
        if (i == 1) {
            boolean f = m8799f(motionEvent.getX(), motionEvent.getY());
            boolean e = m8800e(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() == 0 && (f || e)) {
                if (e) {
                    this.f8689w = 1;
                    this.f8682p = (int) motionEvent.getX();
                } else if (f) {
                    this.f8689w = 2;
                    this.f8679m = (int) motionEvent.getY();
                }
                m8797h(2);
                return true;
            }
        } else if (i == 2) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0177s
    /* renamed from: b */
    public void mo8803b(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f8688v != 0) {
            if (motionEvent.getAction() == 0) {
                boolean f = m8799f(motionEvent.getX(), motionEvent.getY());
                boolean e = m8800e(motionEvent.getX(), motionEvent.getY());
                if (f || e) {
                    if (e) {
                        this.f8689w = 1;
                        this.f8682p = (int) motionEvent.getX();
                    } else if (f) {
                        this.f8689w = 2;
                        this.f8679m = (int) motionEvent.getY();
                    }
                    m8797h(2);
                }
            } else if (motionEvent.getAction() == 1 && this.f8688v == 2) {
                this.f8679m = 0.0f;
                this.f8682p = 0.0f;
                m8797h(1);
                this.f8689w = 0;
            } else if (motionEvent.getAction() == 2 && this.f8688v == 2) {
                m8796i();
                if (this.f8689w == 1) {
                    float x = motionEvent.getX();
                    int[] iArr = this.f8691y;
                    int i = this.f8668b;
                    iArr[0] = i;
                    iArr[1] = this.f8683q - i;
                    float max = Math.max(iArr[0], Math.min(iArr[1], x));
                    if (Math.abs(this.f8681o - max) >= 2.0f) {
                        int g = m8798g(this.f8682p, max, iArr, this.f8685s.computeHorizontalScrollRange(), this.f8685s.computeHorizontalScrollOffset(), this.f8683q);
                        if (g != 0) {
                            this.f8685s.scrollBy(g, 0);
                        }
                        this.f8682p = max;
                    }
                }
                if (this.f8689w == 2) {
                    float y = motionEvent.getY();
                    int[] iArr2 = this.f8690x;
                    int i2 = this.f8668b;
                    iArr2[0] = i2;
                    iArr2[1] = this.f8684r - i2;
                    float max2 = Math.max(iArr2[0], Math.min(iArr2[1], y));
                    if (Math.abs(this.f8678l - max2) >= 2.0f) {
                        int g2 = m8798g(this.f8679m, max2, iArr2, this.f8685s.computeVerticalScrollRange(), this.f8685s.computeVerticalScrollOffset(), this.f8684r);
                        if (g2 != 0) {
                            this.f8685s.scrollBy(0, g2);
                        }
                        this.f8679m = max2;
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0177s
    /* renamed from: c */
    public void mo8802c(boolean z) {
    }

    /* renamed from: d */
    public final void m8801d() {
        this.f8685s.removeCallbacks(this.f8665B);
    }

    /* renamed from: e */
    public boolean m8800e(float f, float f2) {
        if (f2 >= this.f8684r - this.f8675i) {
            int i = this.f8681o;
            int i2 = this.f8680n;
            if (f >= i - (i2 / 2) && f <= (i2 / 2) + i) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public boolean m8799f(float f, float f2) {
        RecyclerView recyclerView = this.f8685s;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        if (recyclerView.getLayoutDirection() == 1) {
            if (f > this.f8671e / 2) {
                return false;
            }
        } else if (f < this.f8683q - this.f8671e) {
            return false;
        }
        int i = this.f8678l;
        int i2 = this.f8677k / 2;
        return f2 >= ((float) (i - i2)) && f2 <= ((float) (i2 + i));
    }

    /* renamed from: g */
    public final int m8798g(float f, float f2, int[] iArr, int i, int i2, int i3) {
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

    /* renamed from: h */
    public void m8797h(int i) {
        if (i == 2 && this.f8688v != 2) {
            this.f8669c.setState(f8662D);
            m8801d();
        }
        if (i == 0) {
            this.f8685s.invalidate();
        } else {
            m8796i();
        }
        if (this.f8688v == 2 && i != 2) {
            this.f8669c.setState(f8663E);
            m8801d();
            this.f8685s.postDelayed(this.f8665B, 1200);
        } else if (i == 1) {
            m8801d();
            this.f8685s.postDelayed(this.f8665B, 1500);
        }
        this.f8688v = i;
    }

    /* renamed from: i */
    public void m8796i() {
        int i = this.f8664A;
        if (i != 0) {
            if (i == 3) {
                this.f8692z.cancel();
            } else {
                return;
            }
        }
        this.f8664A = 1;
        ValueAnimator valueAnimator = this.f8692z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f8692z.setDuration(500L);
        this.f8692z.setStartDelay(0L);
        this.f8692z.start();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0168n
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0149a0 a0Var) {
        int i;
        int i2;
        if (this.f8683q != this.f8685s.getWidth() || this.f8684r != this.f8685s.getHeight()) {
            this.f8683q = this.f8685s.getWidth();
            this.f8684r = this.f8685s.getHeight();
            m8797h(0);
        } else if (this.f8664A != 0) {
            if (this.f8686t) {
                int i3 = this.f8683q;
                int i4 = this.f8671e;
                int i5 = i3 - i4;
                int i6 = this.f8678l;
                int i7 = this.f8677k;
                int i8 = i6 - (i7 / 2);
                this.f8669c.setBounds(0, 0, i4, i7);
                this.f8670d.setBounds(0, 0, this.f8672f, this.f8684r);
                RecyclerView recyclerView2 = this.f8685s;
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                boolean z = true;
                if (recyclerView2.getLayoutDirection() != 1) {
                    z = false;
                }
                if (z) {
                    this.f8670d.draw(canvas);
                    canvas.translate(this.f8671e, i8);
                    canvas.scale(-1.0f, 1.0f);
                    this.f8669c.draw(canvas);
                    canvas.scale(1.0f, 1.0f);
                    canvas.translate(-this.f8671e, -i8);
                } else {
                    canvas.translate(i5, 0.0f);
                    this.f8670d.draw(canvas);
                    canvas.translate(0.0f, i8);
                    this.f8669c.draw(canvas);
                    canvas.translate(-i5, -i8);
                }
            }
            if (this.f8687u) {
                int i9 = this.f8684r;
                int i10 = this.f8675i;
                int i11 = this.f8681o;
                int i12 = this.f8680n;
                this.f8673g.setBounds(0, 0, i12, i10);
                this.f8674h.setBounds(0, 0, this.f8683q, this.f8676j);
                canvas.translate(0.0f, i9 - i10);
                this.f8674h.draw(canvas);
                canvas.translate(i11 - (i12 / 2), 0.0f);
                this.f8673g.draw(canvas);
                canvas.translate(-i2, -i);
            }
        }
    }
}
