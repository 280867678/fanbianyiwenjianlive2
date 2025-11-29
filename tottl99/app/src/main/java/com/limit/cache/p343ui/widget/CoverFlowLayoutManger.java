package com.limit.cache.p343ui.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.limit.cache.ui.widget.CoverFlowLayoutManger */
/* loaded from: classes.dex */
public class CoverFlowLayoutManger extends RecyclerView.LayoutManager {

    /* renamed from: A */
    private RecyclerView.C0681v f22329A;

    /* renamed from: B */
    private RecyclerView.C0652a0 f22330B;

    /* renamed from: C */
    private ValueAnimator f22331C;

    /* renamed from: D */
    private int f22332D;

    /* renamed from: G */
    private int f22333G;

    /* renamed from: H */
    private AbstractC6095d f22334H;

    /* renamed from: I */
    private boolean f22335I;

    /* renamed from: J */
    private boolean f22336J;

    /* renamed from: K */
    private boolean f22337K;

    /* renamed from: L */
    private boolean f22338L;

    /* renamed from: s */
    private int f22339s;

    /* renamed from: t */
    private int f22340t;

    /* renamed from: u */
    private int f22341u;

    /* renamed from: v */
    private float f22342v;

    /* renamed from: w */
    private int f22343w;

    /* renamed from: x */
    private int f22344x;

    /* renamed from: y */
    private SparseArray<Rect> f22345y;

    /* renamed from: z */
    private SparseBooleanArray f22346z;

    /* renamed from: com.limit.cache.ui.widget.CoverFlowLayoutManger$a */
    /* loaded from: classes.dex */
    public class C6092a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ int f22347a;

        C6092a(int i) {
            CoverFlowLayoutManger.this = r1;
            this.f22347a = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CoverFlowLayoutManger.this.f22339s = Math.round(((Float) valueAnimator.getAnimatedValue()).floatValue());
            CoverFlowLayoutManger coverFlowLayoutManger = CoverFlowLayoutManger.this;
            coverFlowLayoutManger.m26634s2(coverFlowLayoutManger.f22329A, CoverFlowLayoutManger.this.f22330B, this.f22347a);
        }
    }

    /* renamed from: com.limit.cache.ui.widget.CoverFlowLayoutManger$b */
    /* loaded from: classes.dex */
    public class C6093b implements Animator.AnimatorListener {
        C6093b() {
            CoverFlowLayoutManger.this = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            CoverFlowLayoutManger.this.m26635t2();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.widget.CoverFlowLayoutManger$c */
    /* loaded from: classes.dex */
    public static class C6094c {

        /* renamed from: a */
        boolean f22350a = false;

        /* renamed from: b */
        boolean f22351b = false;

        /* renamed from: c */
        boolean f22352c = false;

        /* renamed from: d */
        float f22353d = -1.0f;

        /* renamed from: e */
        boolean f22354e = false;

        /* renamed from: a */
        public CoverFlowLayoutManger mo21792a() {
            return new CoverFlowLayoutManger(this.f22350a, this.f22351b, this.f22352c, this.f22353d, this.f22354e, null);
        }

        /* renamed from: b */
        public C6094c mo21793b(boolean z) {
            this.f22352c = z;
            return this;
        }

        /* renamed from: c */
        public C6094c mo21794c(boolean z) {
            this.f22350a = z;
            return this;
        }

        /* renamed from: d */
        public C6094c mo21795d(boolean z) {
            this.f22351b = z;
            return this;
        }

        /* renamed from: e */
        public C6094c mo21796e(float f) {
            this.f22353d = f;
            return this;
        }
    }

    /* renamed from: com.limit.cache.ui.widget.CoverFlowLayoutManger$d */
    /* loaded from: classes.dex */
    public interface AbstractC6095d {
        /* renamed from: a */
        void mo21797a(int i);
    }

    /* renamed from: com.limit.cache.ui.widget.CoverFlowLayoutManger$e */
    /* loaded from: classes.dex */
    public class C6096e {

        /* renamed from: a */
        int f22355a;

        C6096e(int i) {
            CoverFlowLayoutManger.this = r1;
            this.f22355a = i;
        }
    }

    private CoverFlowLayoutManger(boolean z, boolean z2, boolean z3, float f, boolean z4) {
        this.f22339s = 0;
        this.f22340t = 0;
        this.f22341u = 0;
        this.f22342v = 0.5f;
        this.f22343w = 0;
        this.f22344x = 0;
        this.f22345y = new SparseArray<>();
        this.f22346z = new SparseBooleanArray();
        this.f22332D = 0;
        this.f22333G = 0;
        this.f22335I = false;
        this.f22336J = false;
        this.f22337K = false;
        this.f22338L = false;
        this.f22335I = z;
        this.f22336J = z2;
        this.f22337K = z3;
        this.f22338L = z4;
        if (f >= 0.0f) {
            this.f22342v = f;
        } else if (!z) {
        } else {
            this.f22342v = 1.1f;
        }
    }

    /* synthetic */ CoverFlowLayoutManger(boolean z, boolean z2, boolean z3, float f, boolean z4, C6092a c6092a) {
        this(z, z2, z3, f, z4);
    }

    /* renamed from: c2 */
    private int m26621c2(int i) {
        return Math.round(m26629m2() * i);
    }

    /* renamed from: d2 */
    private C6096e m26622d2(Object obj) {
        if (obj != null) {
            if (!(obj instanceof C6096e)) {
                throw new IllegalArgumentException("You should not use View#setTag(Object tag), use View#setTag(int key, Object tag) instead!");
            }
            return (C6096e) obj;
        }
        return null;
    }

    /* renamed from: e2 */
    private float m26623e2(int i) {
        float abs = 1.0f - ((Math.abs(i - this.f22343w) * 1.0f) / Math.abs(this.f22343w + (this.f22340t / this.f22342v)));
        if (abs < 0.3f) {
            abs = 0.3f;
        }
        if (abs > 1.0f) {
            return 1.0f;
        }
        return abs;
    }

    /* renamed from: f2 */
    private float m26624f2(int i) {
        float f = 1.0f;
        float abs = 1.0f - ((Math.abs((i + (this.f22340t / 2)) - (m26628l2() / 2.0f)) * 1.0f) / (m26628l2() / 2));
        if (abs < 0.1d) {
            abs = 0.1f;
        }
        if (abs <= 1.0f) {
            f = abs;
        }
        return (float) Math.pow(f, 0.8d);
    }

    /* renamed from: g2 */
    private float m26625g2(int i) {
        float abs = 1.0f - ((Math.abs(i - this.f22343w) * 1.0f) / Math.abs(this.f22343w + (this.f22340t / this.f22342v)));
        if (abs < 0.0f) {
            abs = 0.0f;
        }
        if (abs > 1.0f) {
            return 1.0f;
        }
        return abs;
    }

    /* renamed from: h2 */
    private void m26626h2() {
        int m26629m2 = (int) ((this.f22339s * 1.0f) / m26629m2());
        float m26629m22 = this.f22339s % m26629m2();
        if (Math.abs(m26629m22) > m26629m2() * 0.5d) {
            m26629m2 = m26629m22 > 0.0f ? m26629m2 + 1 : m26629m2 - 1;
        }
        int m26629m23 = (int) (m26629m2 * m26629m2());
        m26636v2(this.f22339s, m26629m23);
        this.f22332D = Math.abs(Math.round((m26629m23 * 1.0f) / m26629m2())) % mo3983j0();
    }

    /* renamed from: k2 */
    private Rect m26627k2(int i) {
        Rect rect = this.f22345y.get(i);
        if (rect == null) {
            Rect rect2 = new Rect();
            float m26629m2 = this.f22343w + (m26629m2() * i);
            rect2.set(Math.round(m26629m2), this.f22344x, Math.round(m26629m2 + this.f22340t), this.f22344x + this.f22341u);
            return rect2;
        }
        return rect;
    }

    /* renamed from: l2 */
    private int m26628l2() {
        return (mo4010v0() - getPaddingRight()) - getPaddingLeft();
    }

    /* renamed from: m2 */
    private float m26629m2() {
        return this.f22340t * this.f22342v;
    }

    /* renamed from: n2 */
    private float m26630n2() {
        return (mo3983j0() - 1) * m26629m2();
    }

    /* renamed from: p2 */
    private int m26631p2() {
        return (mo3980h0() - getPaddingBottom()) - getPaddingTop();
    }

    /* renamed from: q2 */
    private void m26632q2(View view, Rect rect) {
        float m26624f2 = m26624f2(rect.left - this.f22339s);
        float f = 1.0f - m26624f2;
        float f2 = 120.0f * f;
        ColorMatrix colorMatrix = new ColorMatrix(new float[]{m26624f2, 0.0f, 0.0f, 0.0f, f2, 0.0f, m26624f2, 0.0f, 0.0f, f2, 0.0f, 0.0f, m26624f2, 0.0f, f2, 0.0f, 0.0f, 0.0f, 1.0f, f * 250.0f});
        Paint paint = new Paint();
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        view.setLayerType(2, paint);
        if (m26624f2 >= 1.0f) {
            view.setLayerType(0, null);
        }
    }

    /* renamed from: r2 */
    private void m26633r2(View view, Rect rect) {
        int i = rect.left;
        int i2 = this.f22339s;
        mo3931H0(view, i - i2, rect.top, rect.right - i2, rect.bottom);
        if (!this.f22335I) {
            view.setScaleX(m26625g2(rect.left - this.f22339s));
            view.setScaleY(m26625g2(rect.left - this.f22339s));
        }
        if (this.f22337K) {
            view.setAlpha(m26623e2(rect.left - this.f22339s));
        }
        if (this.f22336J) {
            m26632q2(view, rect);
        }
    }

    /* renamed from: s2 */
    public void m26634s2(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0, int i) {
        if (c0652a0 == null || c0652a0.mo4030e()) {
            return;
        }
        int i2 = this.f22339s;
        Rect rect = new Rect(i2, 0, m26628l2() + i2, m26631p2());
        int i3 = 0;
        int i4 = 0;
        while (i3 < mo3956U()) {
            View mo3955T = mo3955T(i3);
            int mo3994o0 = mo3955T.getTag() != null ? m26622d2(mo3955T.getTag()).f22355a : mo3994o0(mo3955T);
            Rect m26627k2 = m26627k2(mo3994o0);
            if (!Rect.intersects(rect, m26627k2)) {
                mo4013w1(mo3955T, c0681v);
                this.f22346z.delete(mo3994o0);
            } else {
                m26633r2(mo3955T, m26627k2);
                this.f22346z.put(mo3994o0, true);
            }
            i3++;
            i4 = mo3994o0;
        }
        if (i4 == 0) {
            i4 = mo21783i2();
        }
        int i5 = i4 - 20;
        int i6 = i4 + 20;
        if (!this.f22338L) {
            if (i5 < 0) {
                i5 = 0;
            }
            if (i6 > mo3983j0()) {
                i6 = mo3983j0();
            }
        }
        while (i5 < i6) {
            Rect m26627k22 = m26627k2(i5);
            if (Rect.intersects(rect, m26627k22) && !this.f22346z.get(i5)) {
                int mo3983j0 = i5 % mo3983j0();
                if (mo3983j0 < 0) {
                    mo3983j0 += mo3983j0();
                }
                View mo4237o = c0681v.mo4237o(mo3983j0);
                m26622d2(mo4237o.getTag());
                mo4237o.setTag(new C6096e(i5));
                mo3934J0(mo4237o, 0, 0);
                if (i == 1 || this.f22335I) {
                    mo3996p(mo4237o, 0);
                } else {
                    mo3993o(mo4237o);
                }
                m26633r2(mo4237o, m26627k22);
                this.f22346z.put(i5, true);
            }
            i5++;
        }
    }

    /* renamed from: t2 */
    public void m26635t2() {
        int round = Math.round(this.f22339s / m26629m2());
        this.f22332D = round;
        int abs = Math.abs(round % mo3983j0());
        this.f22332D = abs;
        AbstractC6095d abstractC6095d = this.f22334H;
        if (abstractC6095d != null && abs != this.f22333G) {
            abstractC6095d.mo21797a(abs);
        }
        this.f22333G = this.f22332D;
    }

    /* renamed from: v2 */
    private void m26636v2(int i, int i2) {
        ValueAnimator valueAnimator = this.f22331C;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f22331C.cancel();
        }
        int i3 = i < i2 ? 2 : 1;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(i, i2);
        this.f22331C = ofFloat;
        ofFloat.setDuration(500L);
        this.f22331C.setInterpolator(new DecelerateInterpolator());
        this.f22331C.addUpdateListener(new C6092a(i3));
        this.f22331C.addListener(new C6093b());
        this.f22331C.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int mo3648G1(int i, RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0) {
        int i2;
        ValueAnimator valueAnimator = this.f22331C;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f22331C.cancel();
        }
        if (!this.f22338L) {
            int i3 = this.f22339s;
            if (i + i3 < 0) {
                i2 = -i3;
            } else if (i3 + i > m26630n2()) {
                i2 = (int) (m26630n2() - this.f22339s);
            }
            this.f22339s += i2;
            m26634s2(c0681v, c0652a0, i <= 0 ? 2 : 1);
            return i2;
        }
        i2 = i;
        this.f22339s += i2;
        m26634s2(c0681v, c0652a0, i <= 0 ? 2 : 1);
        return i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: H1 */
    public void mo3692H1(int i) {
        RecyclerView.C0652a0 c0652a0;
        if (i >= 0) {
            int i2 = 1;
            if (i > mo3983j0() - 1) {
                return;
            }
            this.f22339s = m26621c2(i);
            RecyclerView.C0681v c0681v = this.f22329A;
            if (c0681v == null || (c0652a0 = this.f22330B) == null) {
                this.f22332D = i;
                return;
            }
            if (i > this.f22332D) {
                i2 = 2;
            }
            m26634s2(c0681v, c0652a0, i2);
            m26635t2();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: N0 */
    public void mo3945N0(RecyclerView.AbstractC0662h abstractC0662h, RecyclerView.AbstractC0662h abstractC0662h2) {
        mo4006t1();
        this.f22329A = null;
        this.f22330B = null;
        this.f22339s = 0;
        this.f22332D = 0;
        this.f22333G = 0;
        this.f22346z.clear();
        this.f22345y.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: O */
    public RecyclerView.C0674p mo3651O() {
        return new RecyclerView.C0674p(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: T1 */
    public void mo3702T1(RecyclerView recyclerView, RecyclerView.C0652a0 c0652a0, int i) {
        if (this.f22338L) {
            return;
        }
        int m26621c2 = m26621c2(i);
        if (this.f22329A == null || this.f22330B == null) {
            this.f22332D = i;
        } else {
            m26636v2(this.f22339s, m26621c2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: g1 */
    public void mo3665g1(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0) {
        int i;
        if (mo3983j0() <= 0 || c0652a0.mo4030e()) {
            this.f22339s = 0;
            return;
        }
        this.f22345y.clear();
        this.f22346z.clear();
        View mo4237o = c0681v.mo4237o(0);
        mo3993o(mo4237o);
        mo3934J0(mo4237o, 0, 0);
        this.f22340t = mo3969d0(mo4237o);
        this.f22341u = mo3968c0(mo4237o);
        this.f22343w = Math.round(((m26628l2() - this.f22340t) * 1.0f) / 2.0f);
        this.f22344x = Math.round(((m26631p2() - this.f22341u) * 1.0f) / 2.0f);
        float f = this.f22343w;
        for (int i2 = 0; i2 < mo3983j0() && i2 < 100; i2++) {
            Rect rect = this.f22345y.get(i2);
            if (rect == null) {
                rect = new Rect();
            }
            rect.set(Math.round(f), this.f22344x, Math.round(this.f22340t + f), this.f22344x + this.f22341u);
            this.f22345y.put(i2, rect);
            this.f22346z.put(i2, false);
            f += m26629m2();
        }
        mo3930H(c0681v);
        if ((this.f22329A == null || this.f22330B == null) && (i = this.f22332D) != 0) {
            this.f22339s = m26621c2(i);
            m26635t2();
        }
        m26634s2(c0681v, c0652a0, 2);
        this.f22329A = c0681v;
        this.f22330B = c0652a0;
    }

    /* renamed from: i2 */
    public int mo21783i2() {
        int m26629m2 = (int) (this.f22339s / m26629m2());
        int m26629m22 = (int) (this.f22339s % m26629m2());
        return ((float) Math.abs(m26629m22)) >= m26629m2() * 0.5f ? m26629m22 >= 0 ? m26629m2 + 1 : m26629m2 - 1 : m26629m2;
    }

    /* renamed from: j2 */
    public int mo21784j2(int i) {
        View mo3955T = mo3955T(i);
        return mo3955T.getTag() != null ? m26622d2(mo3955T.getTag()).f22355a : mo3994o0(mo3955T);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: n1 */
    public void mo3992n1(int i) {
        super.mo3992n1(i);
        if (i != 0) {
            return;
        }
        m26626h2();
    }

    /* renamed from: o2 */
    public int mo21785o2() {
        return this.f22332D;
    }

    /* renamed from: u2 */
    public void mo21786u2(AbstractC6095d abstractC6095d) {
        this.f22334H = abstractC6095d;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: v */
    public boolean mo3721v() {
        return true;
    }
}
