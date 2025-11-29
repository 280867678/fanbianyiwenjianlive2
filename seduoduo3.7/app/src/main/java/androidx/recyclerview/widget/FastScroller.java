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
import com.tencent.smtt.sdk.TbsListener;

@VisibleForTesting
/* loaded from: classes.dex */
public class FastScroller extends RecyclerView.ItemDecoration implements RecyclerView.OnItemTouchListener {

    /* renamed from: a */
    public static final int[] f5057a = {16842919};

    /* renamed from: b */
    public static final int[] f5058b = new int[0];

    /* renamed from: c */
    public final int f5064c;

    /* renamed from: d */
    public final int f5065d;

    /* renamed from: e */
    public final StateListDrawable f5066e;

    /* renamed from: f */
    public final Drawable f5067f;

    /* renamed from: g */
    public final int f5068g;

    /* renamed from: h */
    public final int f5069h;

    /* renamed from: i */
    public final StateListDrawable f5070i;

    /* renamed from: j */
    public final Drawable f5071j;

    /* renamed from: k */
    public final int f5072k;

    /* renamed from: l */
    public final int f5073l;
    @VisibleForTesting

    /* renamed from: m */
    public int f5074m;
    @VisibleForTesting

    /* renamed from: n */
    public int f5075n;
    @VisibleForTesting

    /* renamed from: o */
    public float f5076o;
    @VisibleForTesting

    /* renamed from: p */
    public int f5077p;
    @VisibleForTesting

    /* renamed from: q */
    public int f5078q;
    @VisibleForTesting

    /* renamed from: r */
    public float f5079r;

    /* renamed from: u */
    public RecyclerView f5082u;

    /* renamed from: s */
    public int f5080s = 0;

    /* renamed from: t */
    public int f5081t = 0;

    /* renamed from: v */
    public boolean f5083v = false;

    /* renamed from: w */
    public boolean f5084w = false;

    /* renamed from: x */
    public int f5085x = 0;

    /* renamed from: y */
    public int f5086y = 0;

    /* renamed from: z */
    public final int[] f5087z = new int[2];

    /* renamed from: A */
    public final int[] f5059A = new int[2];

    /* renamed from: B */
    public final ValueAnimator f5060B = ValueAnimator.ofFloat(0.0f, 1.0f);

    /* renamed from: C */
    public int f5061C = 0;

    /* renamed from: D */
    public final Runnable f5062D = new Runnable() { // from class: androidx.recyclerview.widget.FastScroller.1
        @Override // java.lang.Runnable
        public void run() {
            FastScroller.this.m37844a(TbsListener.ErrorCode.INFO_CODE_MINIQB);
        }
    };

    /* renamed from: E */
    public final RecyclerView.OnScrollListener f5063E = new RecyclerView.OnScrollListener() { // from class: androidx.recyclerview.widget.FastScroller.2
        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        /* renamed from: a */
        public void mo20988a(RecyclerView recyclerView, int i, int i2) {
            FastScroller.this.m37843a(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    };

    /* loaded from: classes.dex */
    private class AnimatorListener extends AnimatorListenerAdapter {

        /* renamed from: a */
        public boolean f5088a = false;

        public AnimatorListener() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f5088a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f5088a) {
                this.f5088a = false;
            } else if (((Float) FastScroller.this.f5060B.getAnimatedValue()).floatValue() == 0.0f) {
                FastScroller fastScroller = FastScroller.this;
                fastScroller.f5061C = 0;
                fastScroller.m37834c(0);
            } else {
                FastScroller fastScroller2 = FastScroller.this;
                fastScroller2.f5061C = 2;
                fastScroller2.m37831f();
            }
        }
    }

    /* loaded from: classes.dex */
    private class AnimatorUpdater implements ValueAnimator.AnimatorUpdateListener {
        public AnimatorUpdater() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            FastScroller.this.f5066e.setAlpha(floatValue);
            FastScroller.this.f5067f.setAlpha(floatValue);
            FastScroller.this.m37831f();
        }
    }

    public FastScroller(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i, int i2, int i3) {
        this.f5066e = stateListDrawable;
        this.f5067f = drawable;
        this.f5070i = stateListDrawable2;
        this.f5071j = drawable2;
        this.f5068g = Math.max(i, stateListDrawable.getIntrinsicWidth());
        this.f5069h = Math.max(i, drawable.getIntrinsicWidth());
        this.f5072k = Math.max(i, stateListDrawable2.getIntrinsicWidth());
        this.f5073l = Math.max(i, drawable2.getIntrinsicWidth());
        this.f5064c = i2;
        this.f5065d = i3;
        this.f5066e.setAlpha(255);
        this.f5067f.setAlpha(255);
        this.f5060B.addListener(new AnimatorListener());
        this.f5060B.addUpdateListener(new AnimatorUpdater());
        m37841a(recyclerView);
    }

    /* renamed from: a */
    public void m37841a(@Nullable RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f5082u;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                m37840b();
            }
            this.f5082u = recyclerView;
            if (this.f5082u != null) {
                m37830g();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    /* renamed from: a */
    public void mo37230a(boolean z) {
    }

    /* renamed from: b */
    public final void m37840b() {
        this.f5082u.m37523b((RecyclerView.ItemDecoration) this);
        this.f5082u.m37521b((RecyclerView.OnItemTouchListener) this);
        this.f5082u.m37520b(this.f5063E);
        m37848a();
    }

    /* renamed from: c */
    public void m37834c(int i) {
        if (i == 2 && this.f5085x != 2) {
            this.f5066e.setState(f5057a);
            m37848a();
        }
        if (i == 0) {
            m37831f();
        } else {
            m37829h();
        }
        if (this.f5085x == 2 && i != 2) {
            this.f5066e.setState(f5058b);
            m37837b(1200);
        } else if (i == 1) {
            m37837b(1500);
        }
        this.f5085x = i;
    }

    /* renamed from: d */
    public final int[] m37833d() {
        int[] iArr = this.f5087z;
        int i = this.f5065d;
        iArr[0] = i;
        iArr[1] = this.f5081t - i;
        return iArr;
    }

    /* renamed from: e */
    public final boolean m37832e() {
        return ViewCompat.m39591r(this.f5082u) == 1;
    }

    /* renamed from: f */
    public void m37831f() {
        this.f5082u.invalidate();
    }

    /* renamed from: g */
    public final void m37830g() {
        this.f5082u.m37547a((RecyclerView.ItemDecoration) this);
        this.f5082u.m37544a((RecyclerView.OnItemTouchListener) this);
        this.f5082u.m37543a(this.f5063E);
    }

    /* renamed from: h */
    public void m37829h() {
        int i = this.f5061C;
        if (i != 0) {
            if (i == 3) {
                this.f5060B.cancel();
            } else {
                return;
            }
        }
        this.f5061C = 1;
        ValueAnimator valueAnimator = this.f5060B;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f5060B.setDuration(500L);
        this.f5060B.setStartDelay(0L);
        this.f5060B.start();
    }

    /* renamed from: b */
    public final void m37837b(int i) {
        m37848a();
        this.f5082u.postDelayed(this.f5062D, i);
    }

    @VisibleForTesting
    /* renamed from: a */
    public void m37844a(int i) {
        int i2 = this.f5061C;
        if (i2 == 1) {
            this.f5060B.cancel();
        } else if (i2 != 2) {
            return;
        }
        this.f5061C = 3;
        ValueAnimator valueAnimator = this.f5060B;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f5060B.setDuration(i);
        this.f5060B.start();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /* renamed from: b */
    public void mo14722b(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        if (this.f5080s != this.f5082u.getWidth() || this.f5081t != this.f5082u.getHeight()) {
            this.f5080s = this.f5082u.getWidth();
            this.f5081t = this.f5082u.getHeight();
            m37834c(0);
        } else if (this.f5061C != 0) {
            if (this.f5083v) {
                m37836b(canvas);
            }
            if (this.f5084w) {
                m37842a(canvas);
            }
        }
    }

    /* renamed from: c */
    public final int[] m37835c() {
        int[] iArr = this.f5059A;
        int i = this.f5065d;
        iArr[0] = i;
        iArr[1] = this.f5080s - i;
        return iArr;
    }

    /* renamed from: a */
    public final void m37848a() {
        this.f5082u.removeCallbacks(this.f5062D);
    }

    /* renamed from: a */
    public final void m37842a(Canvas canvas) {
        int i = this.f5081t;
        int i2 = this.f5072k;
        int i3 = i - i2;
        int i4 = this.f5078q;
        int i5 = this.f5077p;
        int i6 = i4 - (i5 / 2);
        this.f5070i.setBounds(0, 0, i5, i2);
        this.f5071j.setBounds(0, 0, this.f5080s, this.f5073l);
        canvas.translate(0.0f, i3);
        this.f5071j.draw(canvas);
        canvas.translate(i6, 0.0f);
        this.f5070i.draw(canvas);
        canvas.translate(-i6, -i3);
    }

    /* renamed from: b */
    public final void m37836b(Canvas canvas) {
        int i = this.f5080s;
        int i2 = this.f5068g;
        int i3 = i - i2;
        int i4 = this.f5075n;
        int i5 = this.f5074m;
        int i6 = i4 - (i5 / 2);
        this.f5066e.setBounds(0, 0, i2, i5);
        this.f5067f.setBounds(0, 0, this.f5069h, this.f5081t);
        if (m37832e()) {
            this.f5067f.draw(canvas);
            canvas.translate(this.f5068g, i6);
            canvas.scale(-1.0f, 1.0f);
            this.f5066e.draw(canvas);
            canvas.scale(1.0f, 1.0f);
            canvas.translate(-this.f5068g, -i6);
            return;
        }
        canvas.translate(i3, 0.0f);
        this.f5067f.draw(canvas);
        canvas.translate(0.0f, i6);
        this.f5066e.draw(canvas);
        canvas.translate(-i3, -i6);
    }

    /* renamed from: a */
    public void m37843a(int i, int i2) {
        int computeVerticalScrollRange = this.f5082u.computeVerticalScrollRange();
        int i3 = this.f5081t;
        this.f5083v = computeVerticalScrollRange - i3 > 0 && i3 >= this.f5064c;
        int computeHorizontalScrollRange = this.f5082u.computeHorizontalScrollRange();
        int i4 = this.f5080s;
        this.f5084w = computeHorizontalScrollRange - i4 > 0 && i4 >= this.f5064c;
        if (this.f5083v || this.f5084w) {
            if (this.f5083v) {
                float f = i3;
                this.f5075n = (int) ((f * (i2 + (f / 2.0f))) / computeVerticalScrollRange);
                this.f5074m = Math.min(i3, (i3 * i3) / computeVerticalScrollRange);
            }
            if (this.f5084w) {
                float f2 = i4;
                this.f5078q = (int) ((f2 * (i + (f2 / 2.0f))) / computeHorizontalScrollRange);
                this.f5077p = Math.min(i4, (i4 * i4) / computeHorizontalScrollRange);
            }
            int i5 = this.f5085x;
            if (i5 == 0 || i5 == 1) {
                m37834c(1);
            }
        } else if (this.f5085x != 0) {
            m37834c(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    /* renamed from: b */
    public boolean mo37229b(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        int i = this.f5085x;
        if (i == 1) {
            boolean b = m37838b(motionEvent.getX(), motionEvent.getY());
            boolean a = m37846a(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (!b && !a) {
                return false;
            }
            if (a) {
                this.f5086y = 1;
                this.f5079r = (int) motionEvent.getX();
            } else if (b) {
                this.f5086y = 2;
                this.f5076o = (int) motionEvent.getY();
            }
            m37834c(2);
        } else if (i != 2) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    /* renamed from: a */
    public void mo37231a(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        if (this.f5085x != 0) {
            if (motionEvent.getAction() == 0) {
                boolean b = m37838b(motionEvent.getX(), motionEvent.getY());
                boolean a = m37846a(motionEvent.getX(), motionEvent.getY());
                if (b || a) {
                    if (a) {
                        this.f5086y = 1;
                        this.f5079r = (int) motionEvent.getX();
                    } else if (b) {
                        this.f5086y = 2;
                        this.f5076o = (int) motionEvent.getY();
                    }
                    m37834c(2);
                }
            } else if (motionEvent.getAction() == 1 && this.f5085x == 2) {
                this.f5076o = 0.0f;
                this.f5079r = 0.0f;
                m37834c(1);
                this.f5086y = 0;
            } else if (motionEvent.getAction() == 2 && this.f5085x == 2) {
                m37829h();
                if (this.f5086y == 1) {
                    m37847a(motionEvent.getX());
                }
                if (this.f5086y == 2) {
                    m37839b(motionEvent.getY());
                }
            }
        }
    }

    /* renamed from: b */
    public final void m37839b(float f) {
        int[] d = m37833d();
        float max = Math.max(d[0], Math.min(d[1], f));
        if (Math.abs(this.f5075n - max) >= 2.0f) {
            int a = m37845a(this.f5076o, max, d, this.f5082u.computeVerticalScrollRange(), this.f5082u.computeVerticalScrollOffset(), this.f5081t);
            if (a != 0) {
                this.f5082u.scrollBy(0, a);
            }
            this.f5076o = max;
        }
    }

    @VisibleForTesting
    /* renamed from: b */
    public boolean m37838b(float f, float f2) {
        if (!m37832e() ? f >= this.f5080s - this.f5068g : f <= this.f5068g / 2) {
            int i = this.f5075n;
            int i2 = this.f5074m;
            if (f2 >= i - (i2 / 2) && f2 <= i + (i2 / 2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final void m37847a(float f) {
        int[] c = m37835c();
        float max = Math.max(c[0], Math.min(c[1], f));
        if (Math.abs(this.f5078q - max) >= 2.0f) {
            int a = m37845a(this.f5079r, max, c, this.f5082u.computeHorizontalScrollRange(), this.f5082u.computeHorizontalScrollOffset(), this.f5080s);
            if (a != 0) {
                this.f5082u.scrollBy(a, 0);
            }
            this.f5079r = max;
        }
    }

    /* renamed from: a */
    public final int m37845a(float f, float f2, int[] iArr, int i, int i2, int i3) {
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
    public boolean m37846a(float f, float f2) {
        if (f2 >= this.f5081t - this.f5072k) {
            int i = this.f5078q;
            int i2 = this.f5077p;
            if (f >= i - (i2 / 2) && f <= i + (i2 / 2)) {
                return true;
            }
        }
        return false;
    }
}
