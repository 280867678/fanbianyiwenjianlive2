package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: Access modifiers changed from: package-private */
@VisibleForTesting
/* renamed from: androidx.recyclerview.widget.k */
/* loaded from: classes.dex */
public class FastScroller extends RecyclerView.AbstractC0810f implements RecyclerView.AbstractC0818j {

    /* renamed from: k */
    private static final int f6580k = 0;

    /* renamed from: l */
    private static final int f6581l = 1;

    /* renamed from: m */
    private static final int f6582m = 2;

    /* renamed from: n */
    private static final int f6583n = 0;

    /* renamed from: o */
    private static final int f6584o = 1;

    /* renamed from: p */
    private static final int f6585p = 2;

    /* renamed from: q */
    private static final int f6586q = 0;

    /* renamed from: r */
    private static final int f6587r = 1;

    /* renamed from: s */
    private static final int f6588s = 2;

    /* renamed from: t */
    private static final int f6589t = 3;

    /* renamed from: u */
    private static final int f6590u = 500;

    /* renamed from: v */
    private static final int f6591v = 1500;

    /* renamed from: w */
    private static final int f6592w = 1200;

    /* renamed from: x */
    private static final int f6593x = 500;

    /* renamed from: y */
    private static final int f6594y = 255;

    /* renamed from: B */
    private final int f6596B;

    /* renamed from: C */
    private final int f6597C;

    /* renamed from: D */
    private final int f6598D;

    /* renamed from: E */
    private final int f6599E;

    /* renamed from: F */
    private final StateListDrawable f6600F;

    /* renamed from: G */
    private final Drawable f6601G;

    /* renamed from: H */
    private final int f6602H;

    /* renamed from: I */
    private final int f6603I;

    /* renamed from: L */
    private RecyclerView f6606L;

    /* renamed from: a */
    final StateListDrawable f6615a;

    /* renamed from: b */
    final Drawable f6616b;
    @VisibleForTesting

    /* renamed from: c */
    int f6617c;
    @VisibleForTesting

    /* renamed from: d */
    int f6618d;
    @VisibleForTesting

    /* renamed from: e */
    float f6619e;
    @VisibleForTesting

    /* renamed from: f */
    int f6620f;
    @VisibleForTesting

    /* renamed from: g */
    int f6621g;
    @VisibleForTesting

    /* renamed from: h */
    float f6622h;

    /* renamed from: z */
    private static final int[] f6595z = {16842919};

    /* renamed from: A */
    private static final int[] f6579A = new int[0];

    /* renamed from: J */
    private int f6604J = 0;

    /* renamed from: K */
    private int f6605K = 0;

    /* renamed from: M */
    private boolean f6607M = false;

    /* renamed from: N */
    private boolean f6608N = false;

    /* renamed from: O */
    private int f6609O = 0;

    /* renamed from: P */
    private int f6610P = 0;

    /* renamed from: Q */
    private final int[] f6611Q = new int[2];

    /* renamed from: R */
    private final int[] f6612R = new int[2];

    /* renamed from: i */
    final ValueAnimator f6623i = ValueAnimator.ofFloat(0.0f, 1.0f);

    /* renamed from: j */
    int f6624j = 0;

    /* renamed from: S */
    private final Runnable f6613S = new Runnable() { // from class: androidx.recyclerview.widget.k.1
        @Override // java.lang.Runnable
        public void run() {
            FastScroller.this.m32145b(CropImageView.f31440b);
        }
    };

    /* renamed from: T */
    private final RecyclerView.AbstractC0819k f6614T = new RecyclerView.AbstractC0819k() { // from class: androidx.recyclerview.widget.k.2
        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0819k
        /* renamed from: a */
        public void mo8132a(RecyclerView recyclerView, int i, int i2) {
            FastScroller.this.m32151a(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    };

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0818j
    /* renamed from: a */
    public void mo7828a(boolean z) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FastScroller(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i, int i2, int i3) {
        this.f6615a = stateListDrawable;
        this.f6616b = drawable;
        this.f6600F = stateListDrawable2;
        this.f6601G = drawable2;
        this.f6598D = Math.max(i, stateListDrawable.getIntrinsicWidth());
        this.f6599E = Math.max(i, drawable.getIntrinsicWidth());
        this.f6602H = Math.max(i, stateListDrawable2.getIntrinsicWidth());
        this.f6603I = Math.max(i, drawable2.getIntrinsicWidth());
        this.f6596B = i2;
        this.f6597C = i3;
        this.f6615a.setAlpha(255);
        this.f6616b.setAlpha(255);
        this.f6623i.addListener(new C0881a());
        this.f6623i.addUpdateListener(new C0882b());
        m32149a(recyclerView);
    }

    /* renamed from: a */
    public void m32149a(@Nullable RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f6606L;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                m32133l();
            }
            this.f6606L = recyclerView;
            if (this.f6606L != null) {
                m32134k();
            }
        }
    }

    /* renamed from: k */
    private void m32134k() {
        this.f6606L.m32970a((RecyclerView.AbstractC0810f) this);
        this.f6606L.m32967a((RecyclerView.AbstractC0818j) this);
        this.f6606L.mo9914a(this.f6614T);
    }

    /* renamed from: l */
    private void m32133l() {
        this.f6606L.m32947b((RecyclerView.AbstractC0810f) this);
        this.f6606L.m32945b((RecyclerView.AbstractC0818j) this);
        this.f6606L.m32944b(this.f6614T);
        m32131n();
    }

    /* renamed from: a */
    void m32156a() {
        this.f6606L.invalidate();
    }

    /* renamed from: a */
    void m32152a(int i) {
        if (i == 2 && this.f6609O != 2) {
            this.f6615a.setState(f6595z);
            m32131n();
        }
        if (i == 0) {
            m32156a();
        } else {
            m32140e();
        }
        if (this.f6609O == 2 && i != 2) {
            this.f6615a.setState(f6579A);
            m32142c(f6592w);
        } else if (i == 1) {
            m32142c(1500);
        }
        this.f6609O = i;
    }

    /* renamed from: m */
    private boolean m32132m() {
        return ViewCompat.m35191p(this.f6606L) == 1;
    }

    /* renamed from: b */
    public boolean m32148b() {
        return this.f6609O == 2;
    }

    @VisibleForTesting
    /* renamed from: c */
    boolean m32143c() {
        return this.f6609O == 1;
    }

    @VisibleForTesting
    /* renamed from: d */
    boolean m32141d() {
        return this.f6609O == 0;
    }

    /* renamed from: e */
    public void m32140e() {
        int i = this.f6624j;
        if (i != 0) {
            if (i == 3) {
                this.f6623i.cancel();
            } else {
                return;
            }
        }
        this.f6624j = 1;
        ValueAnimator valueAnimator = this.f6623i;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f6623i.setDuration(500L);
        this.f6623i.setStartDelay(0L);
        this.f6623i.start();
    }

    /* renamed from: f */
    public void m32139f() {
        m32145b(0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @VisibleForTesting
    /* renamed from: b */
    void m32145b(int i) {
        switch (this.f6624j) {
            case 1:
                this.f6623i.cancel();
                break;
            case 2:
                break;
            default:
                return;
        }
        this.f6624j = 3;
        ValueAnimator valueAnimator = this.f6623i;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f6623i.setDuration(i);
        this.f6623i.start();
    }

    /* renamed from: n */
    private void m32131n() {
        this.f6606L.removeCallbacks(this.f6613S);
    }

    /* renamed from: c */
    private void m32142c(int i) {
        m32131n();
        this.f6606L.postDelayed(this.f6613S, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0810f
    /* renamed from: b */
    public void mo32099b(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0829r rVar) {
        if (this.f6604J != this.f6606L.getWidth() || this.f6605K != this.f6606L.getHeight()) {
            this.f6604J = this.f6606L.getWidth();
            this.f6605K = this.f6606L.getHeight();
            m32152a(0);
        } else if (this.f6624j != 0) {
            if (this.f6607M) {
                m32150a(canvas);
            }
            if (this.f6608N) {
                m32144b(canvas);
            }
        }
    }

    /* renamed from: a */
    private void m32150a(Canvas canvas) {
        int i = this.f6604J;
        int i2 = this.f6598D;
        int i3 = i - i2;
        int i4 = this.f6618d;
        int i5 = this.f6617c;
        int i6 = i4 - (i5 / 2);
        this.f6615a.setBounds(0, 0, i2, i5);
        this.f6616b.setBounds(0, 0, this.f6599E, this.f6605K);
        if (m32132m()) {
            this.f6616b.draw(canvas);
            canvas.translate(this.f6598D, i6);
            canvas.scale(-1.0f, 1.0f);
            this.f6615a.draw(canvas);
            canvas.scale(1.0f, 1.0f);
            canvas.translate(-this.f6598D, -i6);
            return;
        }
        canvas.translate(i3, 0.0f);
        this.f6616b.draw(canvas);
        canvas.translate(0.0f, i6);
        this.f6615a.draw(canvas);
        canvas.translate(-i3, -i6);
    }

    /* renamed from: b */
    private void m32144b(Canvas canvas) {
        int i = this.f6605K;
        int i2 = this.f6602H;
        int i3 = i - i2;
        int i4 = this.f6621g;
        int i5 = this.f6620f;
        int i6 = i4 - (i5 / 2);
        this.f6600F.setBounds(0, 0, i5, i2);
        this.f6601G.setBounds(0, 0, this.f6604J, this.f6603I);
        canvas.translate(0.0f, i3);
        this.f6601G.draw(canvas);
        canvas.translate(i6, 0.0f);
        this.f6600F.draw(canvas);
        canvas.translate(-i6, -i3);
    }

    /* renamed from: a */
    void m32151a(int i, int i2) {
        int computeVerticalScrollRange = this.f6606L.computeVerticalScrollRange();
        int i3 = this.f6605K;
        this.f6607M = computeVerticalScrollRange - i3 > 0 && i3 >= this.f6596B;
        int computeHorizontalScrollRange = this.f6606L.computeHorizontalScrollRange();
        int i4 = this.f6604J;
        this.f6608N = computeHorizontalScrollRange - i4 > 0 && i4 >= this.f6596B;
        if (this.f6607M || this.f6608N) {
            if (this.f6607M) {
                float f = i3;
                this.f6618d = (int) ((f * (i2 + (f / 2.0f))) / computeVerticalScrollRange);
                this.f6617c = Math.min(i3, (i3 * i3) / computeVerticalScrollRange);
            }
            if (this.f6608N) {
                float f2 = i4;
                this.f6621g = (int) ((f2 * (i + (f2 / 2.0f))) / computeHorizontalScrollRange);
                this.f6620f = Math.min(i4, (i4 * i4) / computeHorizontalScrollRange);
            }
            int i5 = this.f6609O;
            if (i5 == 0 || i5 == 1) {
                m32152a(1);
            }
        } else if (this.f6609O != 0) {
            m32152a(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0818j
    /* renamed from: a */
    public boolean mo7829a(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        int i = this.f6609O;
        if (i != 1) {
            return i == 2;
        }
        boolean a = m32154a(motionEvent.getX(), motionEvent.getY());
        boolean b = m32146b(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0) {
            return false;
        }
        if (!a && !b) {
            return false;
        }
        if (b) {
            this.f6610P = 1;
            this.f6622h = (int) motionEvent.getX();
        } else if (a) {
            this.f6610P = 2;
            this.f6619e = (int) motionEvent.getY();
        }
        m32152a(2);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0818j
    /* renamed from: b */
    public void mo7826b(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        if (this.f6609O != 0) {
            if (motionEvent.getAction() == 0) {
                boolean a = m32154a(motionEvent.getX(), motionEvent.getY());
                boolean b = m32146b(motionEvent.getX(), motionEvent.getY());
                if (a || b) {
                    if (b) {
                        this.f6610P = 1;
                        this.f6622h = (int) motionEvent.getX();
                    } else if (a) {
                        this.f6610P = 2;
                        this.f6619e = (int) motionEvent.getY();
                    }
                    m32152a(2);
                }
            } else if (motionEvent.getAction() == 1 && this.f6609O == 2) {
                this.f6619e = 0.0f;
                this.f6622h = 0.0f;
                m32152a(1);
                this.f6610P = 0;
            } else if (motionEvent.getAction() == 2 && this.f6609O == 2) {
                m32140e();
                if (this.f6610P == 1) {
                    m32147b(motionEvent.getX());
                }
                if (this.f6610P == 2) {
                    m32155a(motionEvent.getY());
                }
            }
        }
    }

    /* renamed from: a */
    private void m32155a(float f) {
        int[] o = m32130o();
        float max = Math.max(o[0], Math.min(o[1], f));
        if (Math.abs(this.f6618d - max) >= 2.0f) {
            int a = m32153a(this.f6619e, max, o, this.f6606L.computeVerticalScrollRange(), this.f6606L.computeVerticalScrollOffset(), this.f6605K);
            if (a != 0) {
                this.f6606L.scrollBy(0, a);
            }
            this.f6619e = max;
        }
    }

    /* renamed from: b */
    private void m32147b(float f) {
        int[] p = m32129p();
        float max = Math.max(p[0], Math.min(p[1], f));
        if (Math.abs(this.f6621g - max) >= 2.0f) {
            int a = m32153a(this.f6622h, max, p, this.f6606L.computeHorizontalScrollRange(), this.f6606L.computeHorizontalScrollOffset(), this.f6604J);
            if (a != 0) {
                this.f6606L.scrollBy(a, 0);
            }
            this.f6622h = max;
        }
    }

    /* renamed from: a */
    private int m32153a(float f, float f2, int[] iArr, int i, int i2, int i3) {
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

    @VisibleForTesting
    /* renamed from: a */
    boolean m32154a(float f, float f2) {
        if (!m32132m() ? f >= this.f6604J - this.f6598D : f <= this.f6598D / 2) {
            int i = this.f6618d;
            int i2 = this.f6617c;
            if (f2 >= i - (i2 / 2) && f2 <= i + (i2 / 2)) {
                return true;
            }
        }
        return false;
    }

    @VisibleForTesting
    /* renamed from: b */
    boolean m32146b(float f, float f2) {
        if (f2 >= this.f6605K - this.f6602H) {
            int i = this.f6621g;
            int i2 = this.f6620f;
            if (f >= i - (i2 / 2) && f <= i + (i2 / 2)) {
                return true;
            }
        }
        return false;
    }

    @VisibleForTesting
    /* renamed from: g */
    Drawable m32138g() {
        return this.f6601G;
    }

    @VisibleForTesting
    /* renamed from: h */
    Drawable m32137h() {
        return this.f6600F;
    }

    @VisibleForTesting
    /* renamed from: i */
    Drawable m32136i() {
        return this.f6616b;
    }

    @VisibleForTesting
    /* renamed from: j */
    Drawable m32135j() {
        return this.f6615a;
    }

    /* renamed from: o */
    private int[] m32130o() {
        int[] iArr = this.f6611Q;
        int i = this.f6597C;
        iArr[0] = i;
        iArr[1] = this.f6605K - i;
        return iArr;
    }

    /* renamed from: p */
    private int[] m32129p() {
        int[] iArr = this.f6612R;
        int i = this.f6597C;
        iArr[0] = i;
        iArr[1] = this.f6604J - i;
        return iArr;
    }

    /* compiled from: FastScroller.java */
    /* renamed from: androidx.recyclerview.widget.k$a */
    /* loaded from: classes.dex */
    private class C0881a extends AnimatorListenerAdapter {

        /* renamed from: b */
        private boolean f6628b = false;

        C0881a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f6628b) {
                this.f6628b = false;
            } else if (((Float) FastScroller.this.f6623i.getAnimatedValue()).floatValue() == 0.0f) {
                FastScroller kVar = FastScroller.this;
                kVar.f6624j = 0;
                kVar.m32152a(0);
            } else {
                FastScroller kVar2 = FastScroller.this;
                kVar2.f6624j = 2;
                kVar2.m32156a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f6628b = true;
        }
    }

    /* compiled from: FastScroller.java */
    /* renamed from: androidx.recyclerview.widget.k$b */
    /* loaded from: classes.dex */
    private class C0882b implements ValueAnimator.AnimatorUpdateListener {
        C0882b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            FastScroller.this.f6615a.setAlpha(floatValue);
            FastScroller.this.f6616b.setAlpha(floatValue);
            FastScroller.this.m32156a();
        }
    }
}
