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
public class FastScroller extends RecyclerView.AbstractC0937e implements RecyclerView.AbstractC0945i {

    /* renamed from: k */
    private static final int f7869k = 0;

    /* renamed from: l */
    private static final int f7870l = 1;

    /* renamed from: m */
    private static final int f7871m = 2;

    /* renamed from: n */
    private static final int f7872n = 0;

    /* renamed from: o */
    private static final int f7873o = 1;

    /* renamed from: p */
    private static final int f7874p = 2;

    /* renamed from: q */
    private static final int f7875q = 0;

    /* renamed from: r */
    private static final int f7876r = 1;

    /* renamed from: s */
    private static final int f7877s = 2;

    /* renamed from: t */
    private static final int f7878t = 3;

    /* renamed from: u */
    private static final int f7879u = 500;

    /* renamed from: v */
    private static final int f7880v = 1500;

    /* renamed from: w */
    private static final int f7881w = 1200;

    /* renamed from: x */
    private static final int f7882x = 500;

    /* renamed from: y */
    private static final int f7883y = 255;

    /* renamed from: B */
    private final int f7885B;

    /* renamed from: C */
    private final int f7886C;

    /* renamed from: D */
    private final int f7887D;

    /* renamed from: E */
    private final int f7888E;

    /* renamed from: F */
    private final StateListDrawable f7889F;

    /* renamed from: G */
    private final Drawable f7890G;

    /* renamed from: H */
    private final int f7891H;

    /* renamed from: I */
    private final int f7892I;

    /* renamed from: L */
    private RecyclerView f7895L;

    /* renamed from: a */
    final StateListDrawable f7904a;

    /* renamed from: b */
    final Drawable f7905b;
    @VisibleForTesting

    /* renamed from: c */
    int f7906c;
    @VisibleForTesting

    /* renamed from: d */
    int f7907d;
    @VisibleForTesting

    /* renamed from: e */
    float f7908e;
    @VisibleForTesting

    /* renamed from: f */
    int f7909f;
    @VisibleForTesting

    /* renamed from: g */
    int f7910g;
    @VisibleForTesting

    /* renamed from: h */
    float f7911h;

    /* renamed from: z */
    private static final int[] f7884z = {16842919};

    /* renamed from: A */
    private static final int[] f7868A = new int[0];

    /* renamed from: J */
    private int f7893J = 0;

    /* renamed from: K */
    private int f7894K = 0;

    /* renamed from: M */
    private boolean f7896M = false;

    /* renamed from: N */
    private boolean f7897N = false;

    /* renamed from: O */
    private int f7898O = 0;

    /* renamed from: P */
    private int f7899P = 0;

    /* renamed from: Q */
    private final int[] f7900Q = new int[2];

    /* renamed from: R */
    private final int[] f7901R = new int[2];

    /* renamed from: i */
    final ValueAnimator f7912i = ValueAnimator.ofFloat(0.0f, 1.0f);

    /* renamed from: j */
    int f7913j = 0;

    /* renamed from: S */
    private final Runnable f7902S = new Runnable() { // from class: androidx.recyclerview.widget.k.1
        @Override // java.lang.Runnable
        public void run() {
            FastScroller.this.m36198b(CropImageView.f35066b);
        }
    };

    /* renamed from: T */
    private final RecyclerView.AbstractC0946j f7903T = new RecyclerView.AbstractC0946j() { // from class: androidx.recyclerview.widget.k.2
        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0946j
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            FastScroller.this.m36204a(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    };

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0945i
    /* renamed from: a */
    public void mo8831a(boolean z) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FastScroller(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i, int i2, int i3) {
        this.f7904a = stateListDrawable;
        this.f7905b = drawable;
        this.f7889F = stateListDrawable2;
        this.f7890G = drawable2;
        this.f7887D = Math.max(i, stateListDrawable.getIntrinsicWidth());
        this.f7888E = Math.max(i, drawable.getIntrinsicWidth());
        this.f7891H = Math.max(i, stateListDrawable2.getIntrinsicWidth());
        this.f7892I = Math.max(i, drawable2.getIntrinsicWidth());
        this.f7885B = i2;
        this.f7886C = i3;
        this.f7904a.setAlpha(255);
        this.f7905b.setAlpha(255);
        this.f7912i.addListener(new C1024a());
        this.f7912i.addUpdateListener(new C1025b());
        m36202a(recyclerView);
    }

    /* renamed from: a */
    public void m36202a(@Nullable RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f7895L;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                m36188j();
            }
            this.f7895L = recyclerView;
            if (this.f7895L != null) {
                m36189i();
            }
        }
    }

    /* renamed from: i */
    private void m36189i() {
        this.f7895L.addItemDecoration(this);
        this.f7895L.addOnItemTouchListener(this);
        this.f7895L.addOnScrollListener(this.f7903T);
    }

    /* renamed from: j */
    private void m36188j() {
        this.f7895L.removeItemDecoration(this);
        this.f7895L.removeOnItemTouchListener(this);
        this.f7895L.removeOnScrollListener(this.f7903T);
        m36186l();
    }

    /* renamed from: a */
    void m36209a() {
        this.f7895L.invalidate();
    }

    /* renamed from: a */
    void m36205a(int i) {
        if (i == 2 && this.f7898O != 2) {
            this.f7904a.setState(f7884z);
            m36186l();
        }
        if (i == 0) {
            m36209a();
        } else {
            m36194d();
        }
        if (this.f7898O == 2 && i != 2) {
            this.f7904a.setState(f7868A);
            m36195c(f7881w);
        } else if (i == 1) {
            m36195c(1500);
        }
        this.f7898O = i;
    }

    /* renamed from: k */
    private boolean m36187k() {
        return ViewCompat.m38953p(this.f7895L) == 1;
    }

    /* renamed from: b */
    public boolean m36201b() {
        return this.f7898O == 2;
    }

    @VisibleForTesting
    /* renamed from: c */
    boolean m36196c() {
        return this.f7898O == 1;
    }

    /* renamed from: d */
    public void m36194d() {
        int i = this.f7913j;
        if (i != 0) {
            if (i == 3) {
                this.f7912i.cancel();
            } else {
                return;
            }
        }
        this.f7913j = 1;
        ValueAnimator valueAnimator = this.f7912i;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f7912i.setDuration(500L);
        this.f7912i.setStartDelay(0L);
        this.f7912i.start();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @VisibleForTesting
    /* renamed from: b */
    void m36198b(int i) {
        switch (this.f7913j) {
            case 1:
                this.f7912i.cancel();
                break;
            case 2:
                break;
            default:
                return;
        }
        this.f7913j = 3;
        ValueAnimator valueAnimator = this.f7912i;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f7912i.setDuration(i);
        this.f7912i.start();
    }

    /* renamed from: l */
    private void m36186l() {
        this.f7895L.removeCallbacks(this.f7902S);
    }

    /* renamed from: c */
    private void m36195c(int i) {
        m36186l();
        this.f7895L.postDelayed(this.f7902S, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0937e
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0956q qVar) {
        if (this.f7893J != this.f7895L.getWidth() || this.f7894K != this.f7895L.getHeight()) {
            this.f7893J = this.f7895L.getWidth();
            this.f7894K = this.f7895L.getHeight();
            m36205a(0);
        } else if (this.f7913j != 0) {
            if (this.f7896M) {
                m36203a(canvas);
            }
            if (this.f7897N) {
                m36197b(canvas);
            }
        }
    }

    /* renamed from: a */
    private void m36203a(Canvas canvas) {
        int i = this.f7893J;
        int i2 = this.f7887D;
        int i3 = i - i2;
        int i4 = this.f7907d;
        int i5 = this.f7906c;
        int i6 = i4 - (i5 / 2);
        this.f7904a.setBounds(0, 0, i2, i5);
        this.f7905b.setBounds(0, 0, this.f7888E, this.f7894K);
        if (m36187k()) {
            this.f7905b.draw(canvas);
            canvas.translate(this.f7887D, i6);
            canvas.scale(-1.0f, 1.0f);
            this.f7904a.draw(canvas);
            canvas.scale(-1.0f, 1.0f);
            canvas.translate(-this.f7887D, -i6);
            return;
        }
        canvas.translate(i3, 0.0f);
        this.f7905b.draw(canvas);
        canvas.translate(0.0f, i6);
        this.f7904a.draw(canvas);
        canvas.translate(-i3, -i6);
    }

    /* renamed from: b */
    private void m36197b(Canvas canvas) {
        int i = this.f7894K;
        int i2 = this.f7891H;
        int i3 = i - i2;
        int i4 = this.f7910g;
        int i5 = this.f7909f;
        int i6 = i4 - (i5 / 2);
        this.f7889F.setBounds(0, 0, i5, i2);
        this.f7890G.setBounds(0, 0, this.f7893J, this.f7892I);
        canvas.translate(0.0f, i3);
        this.f7890G.draw(canvas);
        canvas.translate(i6, 0.0f);
        this.f7889F.draw(canvas);
        canvas.translate(-i6, -i3);
    }

    /* renamed from: a */
    void m36204a(int i, int i2) {
        int computeVerticalScrollRange = this.f7895L.computeVerticalScrollRange();
        int i3 = this.f7894K;
        this.f7896M = computeVerticalScrollRange - i3 > 0 && i3 >= this.f7885B;
        int computeHorizontalScrollRange = this.f7895L.computeHorizontalScrollRange();
        int i4 = this.f7893J;
        this.f7897N = computeHorizontalScrollRange - i4 > 0 && i4 >= this.f7885B;
        if (this.f7896M || this.f7897N) {
            if (this.f7896M) {
                float f = i3;
                this.f7907d = (int) ((f * (i2 + (f / 2.0f))) / computeVerticalScrollRange);
                this.f7906c = Math.min(i3, (i3 * i3) / computeVerticalScrollRange);
            }
            if (this.f7897N) {
                float f2 = i4;
                this.f7910g = (int) ((f2 * (i + (f2 / 2.0f))) / computeHorizontalScrollRange);
                this.f7909f = Math.min(i4, (i4 * i4) / computeHorizontalScrollRange);
            }
            int i5 = this.f7898O;
            if (i5 == 0 || i5 == 1) {
                m36205a(1);
            }
        } else if (this.f7898O != 0) {
            m36205a(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0945i
    /* renamed from: a */
    public boolean mo8832a(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        int i = this.f7898O;
        if (i != 1) {
            return i == 2;
        }
        boolean a = m36207a(motionEvent.getX(), motionEvent.getY());
        boolean b = m36199b(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0) {
            return false;
        }
        if (!a && !b) {
            return false;
        }
        if (b) {
            this.f7899P = 1;
            this.f7911h = (int) motionEvent.getX();
        } else if (a) {
            this.f7899P = 2;
            this.f7908e = (int) motionEvent.getY();
        }
        m36205a(2);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0945i
    /* renamed from: b */
    public void mo8829b(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        if (this.f7898O != 0) {
            if (motionEvent.getAction() == 0) {
                boolean a = m36207a(motionEvent.getX(), motionEvent.getY());
                boolean b = m36199b(motionEvent.getX(), motionEvent.getY());
                if (a || b) {
                    if (b) {
                        this.f7899P = 1;
                        this.f7911h = (int) motionEvent.getX();
                    } else if (a) {
                        this.f7899P = 2;
                        this.f7908e = (int) motionEvent.getY();
                    }
                    m36205a(2);
                }
            } else if (motionEvent.getAction() == 1 && this.f7898O == 2) {
                this.f7908e = 0.0f;
                this.f7911h = 0.0f;
                m36205a(1);
                this.f7899P = 0;
            } else if (motionEvent.getAction() == 2 && this.f7898O == 2) {
                m36194d();
                if (this.f7899P == 1) {
                    m36200b(motionEvent.getX());
                }
                if (this.f7899P == 2) {
                    m36208a(motionEvent.getY());
                }
            }
        }
    }

    /* renamed from: a */
    private void m36208a(float f) {
        int[] m = m36185m();
        float max = Math.max(m[0], Math.min(m[1], f));
        if (Math.abs(this.f7907d - max) >= 2.0f) {
            int a = m36206a(this.f7908e, max, m, this.f7895L.computeVerticalScrollRange(), this.f7895L.computeVerticalScrollOffset(), this.f7894K);
            if (a != 0) {
                this.f7895L.scrollBy(0, a);
            }
            this.f7908e = max;
        }
    }

    /* renamed from: b */
    private void m36200b(float f) {
        int[] n = m36184n();
        float max = Math.max(n[0], Math.min(n[1], f));
        if (Math.abs(this.f7910g - max) >= 2.0f) {
            int a = m36206a(this.f7911h, max, n, this.f7895L.computeHorizontalScrollRange(), this.f7895L.computeHorizontalScrollOffset(), this.f7893J);
            if (a != 0) {
                this.f7895L.scrollBy(a, 0);
            }
            this.f7911h = max;
        }
    }

    /* renamed from: a */
    private int m36206a(float f, float f2, int[] iArr, int i, int i2, int i3) {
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
    boolean m36207a(float f, float f2) {
        if (!m36187k() ? f >= this.f7893J - this.f7887D : f <= this.f7887D) {
            int i = this.f7907d;
            int i2 = this.f7906c;
            if (f2 >= i - (i2 / 2) && f2 <= i + (i2 / 2)) {
                return true;
            }
        }
        return false;
    }

    @VisibleForTesting
    /* renamed from: b */
    boolean m36199b(float f, float f2) {
        if (f2 >= this.f7894K - this.f7891H) {
            int i = this.f7910g;
            int i2 = this.f7909f;
            if (f >= i - (i2 / 2) && f <= i + (i2 / 2)) {
                return true;
            }
        }
        return false;
    }

    @VisibleForTesting
    /* renamed from: e */
    Drawable m36193e() {
        return this.f7890G;
    }

    @VisibleForTesting
    /* renamed from: f */
    Drawable m36192f() {
        return this.f7889F;
    }

    @VisibleForTesting
    /* renamed from: g */
    Drawable m36191g() {
        return this.f7905b;
    }

    @VisibleForTesting
    /* renamed from: h */
    Drawable m36190h() {
        return this.f7904a;
    }

    /* renamed from: m */
    private int[] m36185m() {
        int[] iArr = this.f7900Q;
        int i = this.f7886C;
        iArr[0] = i;
        iArr[1] = this.f7894K - i;
        return iArr;
    }

    /* renamed from: n */
    private int[] m36184n() {
        int[] iArr = this.f7901R;
        int i = this.f7886C;
        iArr[0] = i;
        iArr[1] = this.f7893J - i;
        return iArr;
    }

    /* compiled from: FastScroller.java */
    /* renamed from: androidx.recyclerview.widget.k$a */
    /* loaded from: classes.dex */
    private class C1024a extends AnimatorListenerAdapter {

        /* renamed from: b */
        private boolean f7917b = false;

        C1024a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f7917b) {
                this.f7917b = false;
            } else if (((Float) FastScroller.this.f7912i.getAnimatedValue()).floatValue() == 0.0f) {
                FastScroller kVar = FastScroller.this;
                kVar.f7913j = 0;
                kVar.m36205a(0);
            } else {
                FastScroller kVar2 = FastScroller.this;
                kVar2.f7913j = 2;
                kVar2.m36209a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f7917b = true;
        }
    }

    /* compiled from: FastScroller.java */
    /* renamed from: androidx.recyclerview.widget.k$b */
    /* loaded from: classes.dex */
    private class C1025b implements ValueAnimator.AnimatorUpdateListener {
        C1025b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            FastScroller.this.f7904a.setAlpha(floatValue);
            FastScroller.this.f7905b.setAlpha(floatValue);
            FastScroller.this.m36209a();
        }
    }
}
