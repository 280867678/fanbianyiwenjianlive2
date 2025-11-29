package com.limit.cache.p348ui.widget;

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
    private RecyclerView.C0698v f25227A;

    /* renamed from: B */
    private RecyclerView.C0669a0 f25228B;

    /* renamed from: C */
    private ValueAnimator f25229C;

    /* renamed from: D */
    private int f25230D;

    /* renamed from: G */
    private int f25231G;

    /* renamed from: H */
    private AbstractC6463d f25232H;

    /* renamed from: I */
    private boolean f25233I;

    /* renamed from: J */
    private boolean f25234J;

    /* renamed from: K */
    private boolean f25235K;

    /* renamed from: L */
    private boolean f25236L;

    /* renamed from: s */
    private int f25237s;

    /* renamed from: t */
    private int f25238t;

    /* renamed from: u */
    private int f25239u;

    /* renamed from: v */
    private float f25240v;

    /* renamed from: w */
    private int f25241w;

    /* renamed from: x */
    private int f25242x;

    /* renamed from: y */
    private SparseArray<Rect> f25243y;

    /* renamed from: z */
    private SparseBooleanArray f25244z;

    /* renamed from: com.limit.cache.ui.widget.CoverFlowLayoutManger$a */
    /* loaded from: classes.dex */
    public class C6460a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ int f25245a;

        C6460a(int i) {
            CoverFlowLayoutManger.this = r1;
            this.f25245a = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CoverFlowLayoutManger.this.f25237s = Math.round(((Float) valueAnimator.getAnimatedValue()).floatValue());
            CoverFlowLayoutManger coverFlowLayoutManger = CoverFlowLayoutManger.this;
            coverFlowLayoutManger.m5426s2(coverFlowLayoutManger.f25227A, CoverFlowLayoutManger.this.f25228B, this.f25245a);
        }
    }

    /* renamed from: com.limit.cache.ui.widget.CoverFlowLayoutManger$b */
    /* loaded from: classes.dex */
    public class C6461b implements Animator.AnimatorListener {
        C6461b() {
            CoverFlowLayoutManger.this = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            CoverFlowLayoutManger.this.m5425t2();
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
    public static class C6462c {

        /* renamed from: a */
        boolean f25248a = false;

        /* renamed from: b */
        boolean f25249b = false;

        /* renamed from: c */
        boolean f25250c = false;

        /* renamed from: d */
        float f25251d = -1.0f;

        /* renamed from: e */
        boolean f25252e = false;

        /* renamed from: a */
        public CoverFlowLayoutManger m5421a() {
            return new CoverFlowLayoutManger(this.f25248a, this.f25249b, this.f25250c, this.f25251d, this.f25252e, null);
        }

        /* renamed from: b */
        public C6462c m5420b() {
            this.f25252e = true;
            return this;
        }

        /* renamed from: c */
        public C6462c m5419c(boolean z) {
            this.f25250c = z;
            return this;
        }

        /* renamed from: d */
        public C6462c m5418d(boolean z) {
            this.f25248a = z;
            return this;
        }

        /* renamed from: e */
        public C6462c m5417e(boolean z) {
            this.f25249b = z;
            return this;
        }

        /* renamed from: f */
        public C6462c m5416f(float f) {
            this.f25251d = f;
            return this;
        }
    }

    /* renamed from: com.limit.cache.ui.widget.CoverFlowLayoutManger$d */
    /* loaded from: classes.dex */
    public interface AbstractC6463d {
        /* renamed from: a */
        void m5415a(int i);
    }

    /* renamed from: com.limit.cache.ui.widget.CoverFlowLayoutManger$e */
    /* loaded from: classes.dex */
    public class C6464e {

        /* renamed from: a */
        int f25253a;

        C6464e(int i) {
            CoverFlowLayoutManger.this = r1;
            this.f25253a = i;
        }
    }

    private CoverFlowLayoutManger(boolean z, boolean z2, boolean z3, float f, boolean z4) {
        this.f25237s = 0;
        this.f25238t = 0;
        this.f25239u = 0;
        this.f25240v = 0.5f;
        this.f25241w = 0;
        this.f25242x = 0;
        this.f25243y = new SparseArray<>();
        this.f25244z = new SparseBooleanArray();
        this.f25230D = 0;
        this.f25231G = 0;
        this.f25233I = false;
        this.f25234J = false;
        this.f25235K = false;
        this.f25236L = false;
        this.f25233I = z;
        this.f25234J = z2;
        this.f25235K = z3;
        this.f25236L = z4;
        if (f >= 0.0f) {
            this.f25240v = f;
        } else if (!z) {
        } else {
            this.f25240v = 1.1f;
        }
    }

    /* synthetic */ CoverFlowLayoutManger(boolean z, boolean z2, boolean z3, float f, boolean z4, C6460a c6460a) {
        this(z, z2, z3, f, z4);
    }

    /* renamed from: c2 */
    private int m5442c2(int i) {
        return Math.round(m5432m2() * i);
    }

    /* renamed from: d2 */
    private C6464e m5441d2(Object obj) {
        if (obj != null) {
            if (!(obj instanceof C6464e)) {
                throw new IllegalArgumentException("You should not use View#setTag(Object tag), use View#setTag(int key, Object tag) instead!");
            }
            return (C6464e) obj;
        }
        return null;
    }

    /* renamed from: e2 */
    private float m5440e2(int i) {
        float abs = 1.0f - ((Math.abs(i - this.f25241w) * 1.0f) / Math.abs(this.f25241w + (this.f25238t / this.f25240v)));
        if (abs < 0.3f) {
            abs = 0.3f;
        }
        if (abs > 1.0f) {
            return 1.0f;
        }
        return abs;
    }

    /* renamed from: f2 */
    private float m5439f2(int i) {
        float f = 1.0f;
        float abs = 1.0f - ((Math.abs((i + (this.f25238t / 2)) - (m5433l2() / 2.0f)) * 1.0f) / (m5433l2() / 2));
        if (abs < 0.1d) {
            abs = 0.1f;
        }
        if (abs <= 1.0f) {
            f = abs;
        }
        return (float) Math.pow(f, 0.8d);
    }

    /* renamed from: g2 */
    private float m5438g2(int i) {
        float abs = 1.0f - ((Math.abs(i - this.f25241w) * 1.0f) / Math.abs(this.f25241w + (this.f25238t / this.f25240v)));
        if (abs < 0.0f) {
            abs = 0.0f;
        }
        if (abs > 1.0f) {
            return 1.0f;
        }
        return abs;
    }

    /* renamed from: h2 */
    private void m5437h2() {
        int m5432m2 = (int) ((this.f25237s * 1.0f) / m5432m2());
        float m5432m22 = this.f25237s % m5432m2();
        if (Math.abs(m5432m22) > m5432m2() * 0.5d) {
            m5432m2 = m5432m22 > 0.0f ? m5432m2 + 1 : m5432m2 - 1;
        }
        int m5432m23 = (int) (m5432m2 * m5432m2());
        m5422v2(this.f25237s, m5432m23);
        this.f25230D = Math.abs(Math.round((m5432m23 * 1.0f) / m5432m2())) % m24649j0();
    }

    /* renamed from: k2 */
    private Rect m5434k2(int i) {
        Rect rect = this.f25243y.get(i);
        if (rect == null) {
            Rect rect2 = new Rect();
            float m5432m2 = this.f25241w + (m5432m2() * i);
            rect2.set(Math.round(m5432m2), this.f25242x, Math.round(m5432m2 + this.f25238t), this.f25242x + this.f25239u);
            return rect2;
        }
        return rect;
    }

    /* renamed from: l2 */
    private int m5433l2() {
        return (m24621v0() - getPaddingRight()) - getPaddingLeft();
    }

    /* renamed from: m2 */
    private float m5432m2() {
        return this.f25238t * this.f25240v;
    }

    /* renamed from: n2 */
    private float m5431n2() {
        return (m24649j0() - 1) * m5432m2();
    }

    /* renamed from: p2 */
    private int m5429p2() {
        return (m24652h0() - getPaddingBottom()) - getPaddingTop();
    }

    /* renamed from: q2 */
    private void m5428q2(View view, Rect rect) {
        float m5439f2 = m5439f2(rect.left - this.f25237s);
        float f = 1.0f - m5439f2;
        float f2 = 120.0f * f;
        ColorMatrix colorMatrix = new ColorMatrix(new float[]{m5439f2, 0.0f, 0.0f, 0.0f, f2, 0.0f, m5439f2, 0.0f, 0.0f, f2, 0.0f, 0.0f, m5439f2, 0.0f, f2, 0.0f, 0.0f, 0.0f, 1.0f, f * 250.0f});
        Paint paint = new Paint();
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        view.setLayerType(2, paint);
        if (m5439f2 >= 1.0f) {
            view.setLayerType(0, null);
        }
    }

    /* renamed from: r2 */
    private void m5427r2(View view, Rect rect) {
        int i = rect.left;
        int i2 = this.f25237s;
        m24696H0(view, i - i2, rect.top, rect.right - i2, rect.bottom);
        if (!this.f25233I) {
            view.setScaleX(m5438g2(rect.left - this.f25237s));
            view.setScaleY(m5438g2(rect.left - this.f25237s));
        }
        if (this.f25235K) {
            view.setAlpha(m5440e2(rect.left - this.f25237s));
        }
        if (this.f25234J) {
            m5428q2(view, rect);
        }
    }

    /* renamed from: s2 */
    public void m5426s2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, int i) {
        if (c0669a0 == null || c0669a0.m24607e()) {
            return;
        }
        int i2 = this.f25237s;
        Rect rect = new Rect(i2, 0, m5433l2() + i2, m5429p2());
        int i3 = 0;
        int i4 = 0;
        while (i3 < m24672U()) {
            View m24673T = m24673T(i3);
            int m24639o0 = m24673T.getTag() != null ? m5441d2(m24673T.getTag()).f25253a : m24639o0(m24673T);
            Rect m5434k2 = m5434k2(m24639o0);
            if (!Rect.intersects(rect, m5434k2)) {
                m24618w1(m24673T, c0698v);
                this.f25244z.delete(m24639o0);
            } else {
                m5427r2(m24673T, m5434k2);
                this.f25244z.put(m24639o0, true);
            }
            i3++;
            i4 = m24639o0;
        }
        if (i4 == 0) {
            i4 = m5436i2();
        }
        int i5 = i4 - 20;
        int i6 = i4 + 20;
        if (!this.f25236L) {
            if (i5 < 0) {
                i5 = 0;
            }
            if (i6 > m24649j0()) {
                i6 = m24649j0();
            }
        }
        while (i5 < i6) {
            Rect m5434k22 = m5434k2(i5);
            if (Rect.intersects(rect, m5434k22) && !this.f25244z.get(i5)) {
                int m24649j0 = i5 % m24649j0();
                if (m24649j0 < 0) {
                    m24649j0 += m24649j0();
                }
                View m24525o = c0698v.m24525o(m24649j0);
                m5441d2(m24525o.getTag());
                m24525o.setTag(new C6464e(i5));
                m24692J0(m24525o, 0, 0);
                if (i == 1 || this.f25233I) {
                    m24637p(m24525o, 0);
                } else {
                    m24640o(m24525o);
                }
                m5427r2(m24525o, m5434k22);
                this.f25244z.put(i5, true);
            }
            i5++;
        }
    }

    /* renamed from: t2 */
    public void m5425t2() {
        int round = Math.round(this.f25237s / m5432m2());
        this.f25230D = round;
        int abs = Math.abs(round % m24649j0());
        this.f25230D = abs;
        AbstractC6463d abstractC6463d = this.f25232H;
        if (abstractC6463d != null && abs != this.f25231G) {
            abstractC6463d.m5415a(abs);
        }
        this.f25231G = this.f25230D;
    }

    /* renamed from: v2 */
    private void m5422v2(int i, int i2) {
        ValueAnimator valueAnimator = this.f25229C;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f25229C.cancel();
        }
        int i3 = i < i2 ? 2 : 1;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(i, i2);
        this.f25229C = ofFloat;
        ofFloat.setDuration(500L);
        this.f25229C.setInterpolator(new DecelerateInterpolator());
        this.f25229C.addUpdateListener(new C6460a(i3));
        this.f25229C.addListener(new C6461b());
        this.f25229C.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int mo5325G1(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        int i2;
        ValueAnimator valueAnimator = this.f25229C;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f25229C.cancel();
        }
        if (!this.f25236L) {
            int i3 = this.f25237s;
            if (i + i3 < 0) {
                i2 = -i3;
            } else if (i3 + i > m5431n2()) {
                i2 = (int) (m5431n2() - this.f25237s);
            }
            this.f25237s += i2;
            m5426s2(c0698v, c0669a0, i <= 0 ? 2 : 1);
            return i2;
        }
        i2 = i;
        this.f25237s += i2;
        m5426s2(c0698v, c0669a0, i <= 0 ? 2 : 1);
        return i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: H1 */
    public void mo5450H1(int i) {
        RecyclerView.C0669a0 c0669a0;
        if (i >= 0) {
            int i2 = 1;
            if (i > m24649j0() - 1) {
                return;
            }
            this.f25237s = m5442c2(i);
            RecyclerView.C0698v c0698v = this.f25227A;
            if (c0698v == null || (c0669a0 = this.f25228B) == null) {
                this.f25230D = i;
                return;
            }
            if (i > this.f25230D) {
                i2 = 2;
            }
            m5426s2(c0698v, c0669a0, i2);
            m5425t2();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: N0 */
    public void mo5449N0(RecyclerView.AbstractC0679h abstractC0679h, RecyclerView.AbstractC0679h abstractC0679h2) {
        m24625t1();
        this.f25227A = null;
        this.f25228B = null;
        this.f25237s = 0;
        this.f25230D = 0;
        this.f25231G = 0;
        this.f25244z.clear();
        this.f25243y.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: O */
    public RecyclerView.C0691p mo5406O() {
        return new RecyclerView.C0691p(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: T1 */
    public void mo5448T1(RecyclerView recyclerView, RecyclerView.C0669a0 c0669a0, int i) {
        if (this.f25236L) {
            return;
        }
        int m5442c2 = m5442c2(i);
        if (this.f25227A == null || this.f25228B == null) {
            this.f25230D = i;
        } else {
            m5422v2(this.f25237s, m5442c2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: g1 */
    public void mo5317g1(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        int i;
        if (m24649j0() <= 0 || c0669a0.m24607e()) {
            this.f25237s = 0;
            return;
        }
        this.f25243y.clear();
        this.f25244z.clear();
        View m24525o = c0698v.m24525o(0);
        m24640o(m24525o);
        m24692J0(m24525o, 0, 0);
        this.f25238t = m24656d0(m24525o);
        this.f25239u = m24657c0(m24525o);
        this.f25241w = Math.round(((m5433l2() - this.f25238t) * 1.0f) / 2.0f);
        this.f25242x = Math.round(((m5429p2() - this.f25239u) * 1.0f) / 2.0f);
        float f = this.f25241w;
        for (int i2 = 0; i2 < m24649j0() && i2 < 100; i2++) {
            Rect rect = this.f25243y.get(i2);
            if (rect == null) {
                rect = new Rect();
            }
            rect.set(Math.round(f), this.f25242x, Math.round(this.f25238t + f), this.f25242x + this.f25239u);
            this.f25243y.put(i2, rect);
            this.f25244z.put(i2, false);
            f += m5432m2();
        }
        m24697H(c0698v);
        if ((this.f25227A == null || this.f25228B == null) && (i = this.f25230D) != 0) {
            this.f25237s = m5442c2(i);
            m5425t2();
        }
        m5426s2(c0698v, c0669a0, 2);
        this.f25227A = c0698v;
        this.f25228B = c0669a0;
    }

    /* renamed from: i2 */
    public int m5436i2() {
        int m5432m2 = (int) (this.f25237s / m5432m2());
        int m5432m22 = (int) (this.f25237s % m5432m2());
        return ((float) Math.abs(m5432m22)) >= m5432m2() * 0.5f ? m5432m22 >= 0 ? m5432m2 + 1 : m5432m2 - 1 : m5432m2;
    }

    /* renamed from: j2 */
    public int m5435j2(int i) {
        View m24673T = m24673T(i);
        return m24673T.getTag() != null ? m5441d2(m24673T.getTag()).f25253a : m24639o0(m24673T);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: n1 */
    public void mo5316n1(int i) {
        super.mo5316n1(i);
        if (i != 0) {
            return;
        }
        m5437h2();
    }

    /* renamed from: o2 */
    public int m5430o2() {
        return this.f25230D;
    }

    /* renamed from: u2 */
    public void m5424u2(AbstractC6463d abstractC6463d) {
        this.f25232H = abstractC6463d;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: v */
    public boolean mo5423v() {
        return true;
    }
}
