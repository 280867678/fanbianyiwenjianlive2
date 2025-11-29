package com.limit.cache.p342ui.widget;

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
    private RecyclerView.C0698v f24481A;

    /* renamed from: B */
    private RecyclerView.C0669a0 f24482B;

    /* renamed from: C */
    private ValueAnimator f24483C;

    /* renamed from: D */
    private int f24484D;

    /* renamed from: G */
    private int f24485G;

    /* renamed from: H */
    private AbstractC6122d f24486H;

    /* renamed from: I */
    private boolean f24487I;

    /* renamed from: J */
    private boolean f24488J;

    /* renamed from: K */
    private boolean f24489K;

    /* renamed from: L */
    private boolean f24490L;

    /* renamed from: s */
    private int f24491s;

    /* renamed from: t */
    private int f24492t;

    /* renamed from: u */
    private int f24493u;

    /* renamed from: v */
    private float f24494v;

    /* renamed from: w */
    private int f24495w;

    /* renamed from: x */
    private int f24496x;

    /* renamed from: y */
    private SparseArray<Rect> f24497y;

    /* renamed from: z */
    private SparseBooleanArray f24498z;

    /* renamed from: com.limit.cache.ui.widget.CoverFlowLayoutManger$a */
    /* loaded from: classes.dex */
    public class C6119a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ int f24499a;

        C6119a(int i) {
            CoverFlowLayoutManger.this = r1;
            this.f24499a = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CoverFlowLayoutManger.this.f24491s = Math.round(((Float) valueAnimator.getAnimatedValue()).floatValue());
            CoverFlowLayoutManger coverFlowLayoutManger = CoverFlowLayoutManger.this;
            coverFlowLayoutManger.m5295s2(coverFlowLayoutManger.f24481A, CoverFlowLayoutManger.this.f24482B, this.f24499a);
        }
    }

    /* renamed from: com.limit.cache.ui.widget.CoverFlowLayoutManger$b */
    /* loaded from: classes.dex */
    public class C6120b implements Animator.AnimatorListener {
        C6120b() {
            CoverFlowLayoutManger.this = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            CoverFlowLayoutManger.this.m5294t2();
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
    public static class C6121c {

        /* renamed from: a */
        boolean f24502a = false;

        /* renamed from: b */
        boolean f24503b = false;

        /* renamed from: c */
        boolean f24504c = false;

        /* renamed from: d */
        float f24505d = -1.0f;

        /* renamed from: e */
        boolean f24506e = false;

        /* renamed from: a */
        public CoverFlowLayoutManger m5290a() {
            return new CoverFlowLayoutManger(this.f24502a, this.f24503b, this.f24504c, this.f24505d, this.f24506e, null);
        }

        /* renamed from: b */
        public C6121c m5289b(boolean z) {
            this.f24504c = z;
            return this;
        }

        /* renamed from: c */
        public C6121c m5288c(boolean z) {
            this.f24502a = z;
            return this;
        }

        /* renamed from: d */
        public C6121c m5287d(boolean z) {
            this.f24503b = z;
            return this;
        }

        /* renamed from: e */
        public C6121c m5286e(float f) {
            this.f24505d = f;
            return this;
        }
    }

    /* renamed from: com.limit.cache.ui.widget.CoverFlowLayoutManger$d */
    /* loaded from: classes.dex */
    public interface AbstractC6122d {
        /* renamed from: a */
        void m5285a(int i);
    }

    /* renamed from: com.limit.cache.ui.widget.CoverFlowLayoutManger$e */
    /* loaded from: classes.dex */
    public class C6123e {

        /* renamed from: a */
        int f24507a;

        C6123e(int i) {
            CoverFlowLayoutManger.this = r1;
            this.f24507a = i;
        }
    }

    private CoverFlowLayoutManger(boolean z, boolean z2, boolean z3, float f, boolean z4) {
        this.f24491s = 0;
        this.f24492t = 0;
        this.f24493u = 0;
        this.f24494v = 0.5f;
        this.f24495w = 0;
        this.f24496x = 0;
        this.f24497y = new SparseArray<>();
        this.f24498z = new SparseBooleanArray();
        this.f24484D = 0;
        this.f24485G = 0;
        this.f24487I = false;
        this.f24488J = false;
        this.f24489K = false;
        this.f24490L = false;
        this.f24487I = z;
        this.f24488J = z2;
        this.f24489K = z3;
        this.f24490L = z4;
        if (f >= 0.0f) {
            this.f24494v = f;
        } else if (!z) {
        } else {
            this.f24494v = 1.1f;
        }
    }

    /* synthetic */ CoverFlowLayoutManger(boolean z, boolean z2, boolean z3, float f, boolean z4, C6119a c6119a) {
        this(z, z2, z3, f, z4);
    }

    /* renamed from: c2 */
    private int m5311c2(int i) {
        return Math.round(m5301m2() * i);
    }

    /* renamed from: d2 */
    private C6123e m5310d2(Object obj) {
        if (obj != null) {
            if (!(obj instanceof C6123e)) {
                throw new IllegalArgumentException("You should not use View#setTag(Object tag), use View#setTag(int key, Object tag) instead!");
            }
            return (C6123e) obj;
        }
        return null;
    }

    /* renamed from: e2 */
    private float m5309e2(int i) {
        float abs = 1.0f - ((Math.abs(i - this.f24495w) * 1.0f) / Math.abs(this.f24495w + (this.f24492t / this.f24494v)));
        if (abs < 0.3f) {
            abs = 0.3f;
        }
        if (abs > 1.0f) {
            return 1.0f;
        }
        return abs;
    }

    /* renamed from: f2 */
    private float m5308f2(int i) {
        float f = 1.0f;
        float abs = 1.0f - ((Math.abs((i + (this.f24492t / 2)) - (m5302l2() / 2.0f)) * 1.0f) / (m5302l2() / 2));
        if (abs < 0.1d) {
            abs = 0.1f;
        }
        if (abs <= 1.0f) {
            f = abs;
        }
        return (float) Math.pow(f, 0.8d);
    }

    /* renamed from: g2 */
    private float m5307g2(int i) {
        float abs = 1.0f - ((Math.abs(i - this.f24495w) * 1.0f) / Math.abs(this.f24495w + (this.f24492t / this.f24494v)));
        if (abs < 0.0f) {
            abs = 0.0f;
        }
        if (abs > 1.0f) {
            return 1.0f;
        }
        return abs;
    }

    /* renamed from: h2 */
    private void m5306h2() {
        int m5301m2 = (int) ((this.f24491s * 1.0f) / m5301m2());
        float m5301m22 = this.f24491s % m5301m2();
        if (Math.abs(m5301m22) > m5301m2() * 0.5d) {
            m5301m2 = m5301m22 > 0.0f ? m5301m2 + 1 : m5301m2 - 1;
        }
        int m5301m23 = (int) (m5301m2 * m5301m2());
        m5291v2(this.f24491s, m5301m23);
        this.f24484D = Math.abs(Math.round((m5301m23 * 1.0f) / m5301m2())) % m23615j0();
    }

    /* renamed from: k2 */
    private Rect m5303k2(int i) {
        Rect rect = this.f24497y.get(i);
        if (rect == null) {
            Rect rect2 = new Rect();
            float m5301m2 = this.f24495w + (m5301m2() * i);
            rect2.set(Math.round(m5301m2), this.f24496x, Math.round(m5301m2 + this.f24492t), this.f24496x + this.f24493u);
            return rect2;
        }
        return rect;
    }

    /* renamed from: l2 */
    private int m5302l2() {
        return (m23587v0() - getPaddingRight()) - getPaddingLeft();
    }

    /* renamed from: m2 */
    private float m5301m2() {
        return this.f24492t * this.f24494v;
    }

    /* renamed from: n2 */
    private float m5300n2() {
        return (m23615j0() - 1) * m5301m2();
    }

    /* renamed from: p2 */
    private int m5298p2() {
        return (m23618h0() - getPaddingBottom()) - getPaddingTop();
    }

    /* renamed from: q2 */
    private void m5297q2(View view, Rect rect) {
        float m5308f2 = m5308f2(rect.left - this.f24491s);
        float f = 1.0f - m5308f2;
        float f2 = 120.0f * f;
        ColorMatrix colorMatrix = new ColorMatrix(new float[]{m5308f2, 0.0f, 0.0f, 0.0f, f2, 0.0f, m5308f2, 0.0f, 0.0f, f2, 0.0f, 0.0f, m5308f2, 0.0f, f2, 0.0f, 0.0f, 0.0f, 1.0f, f * 250.0f});
        Paint paint = new Paint();
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        view.setLayerType(2, paint);
        if (m5308f2 >= 1.0f) {
            view.setLayerType(0, null);
        }
    }

    /* renamed from: r2 */
    private void m5296r2(View view, Rect rect) {
        int i = rect.left;
        int i2 = this.f24491s;
        m23662H0(view, i - i2, rect.top, rect.right - i2, rect.bottom);
        if (!this.f24487I) {
            view.setScaleX(m5307g2(rect.left - this.f24491s));
            view.setScaleY(m5307g2(rect.left - this.f24491s));
        }
        if (this.f24489K) {
            view.setAlpha(m5309e2(rect.left - this.f24491s));
        }
        if (this.f24488J) {
            m5297q2(view, rect);
        }
    }

    /* renamed from: s2 */
    public void m5295s2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, int i) {
        if (c0669a0 == null || c0669a0.m23573e()) {
            return;
        }
        int i2 = this.f24491s;
        Rect rect = new Rect(i2, 0, m5302l2() + i2, m5298p2());
        int i3 = 0;
        int i4 = 0;
        while (i3 < m23638U()) {
            View m23639T = m23639T(i3);
            int m23605o0 = m23639T.getTag() != null ? m5310d2(m23639T.getTag()).f24507a : m23605o0(m23639T);
            Rect m5303k2 = m5303k2(m23605o0);
            if (!Rect.intersects(rect, m5303k2)) {
                m23584w1(m23639T, c0698v);
                this.f24498z.delete(m23605o0);
            } else {
                m5296r2(m23639T, m5303k2);
                this.f24498z.put(m23605o0, true);
            }
            i3++;
            i4 = m23605o0;
        }
        if (i4 == 0) {
            i4 = m5305i2();
        }
        int i5 = i4 - 20;
        int i6 = i4 + 20;
        if (!this.f24490L) {
            if (i5 < 0) {
                i5 = 0;
            }
            if (i6 > m23615j0()) {
                i6 = m23615j0();
            }
        }
        while (i5 < i6) {
            Rect m5303k22 = m5303k2(i5);
            if (Rect.intersects(rect, m5303k22) && !this.f24498z.get(i5)) {
                int m23615j0 = i5 % m23615j0();
                if (m23615j0 < 0) {
                    m23615j0 += m23615j0();
                }
                View m23491o = c0698v.m23491o(m23615j0);
                m5310d2(m23491o.getTag());
                m23491o.setTag(new C6123e(i5));
                m23658J0(m23491o, 0, 0);
                if (i == 1 || this.f24487I) {
                    m23603p(m23491o, 0);
                } else {
                    m23606o(m23491o);
                }
                m5296r2(m23491o, m5303k22);
                this.f24498z.put(i5, true);
            }
            i5++;
        }
    }

    /* renamed from: t2 */
    public void m5294t2() {
        int round = Math.round(this.f24491s / m5301m2());
        this.f24484D = round;
        int abs = Math.abs(round % m23615j0());
        this.f24484D = abs;
        AbstractC6122d abstractC6122d = this.f24486H;
        if (abstractC6122d != null && abs != this.f24485G) {
            abstractC6122d.m5285a(abs);
        }
        this.f24485G = this.f24484D;
    }

    /* renamed from: v2 */
    private void m5291v2(int i, int i2) {
        ValueAnimator valueAnimator = this.f24483C;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f24483C.cancel();
        }
        int i3 = i < i2 ? 2 : 1;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(i, i2);
        this.f24483C = ofFloat;
        ofFloat.setDuration(500L);
        this.f24483C.setInterpolator(new DecelerateInterpolator());
        this.f24483C.addUpdateListener(new C6119a(i3));
        this.f24483C.addListener(new C6120b());
        this.f24483C.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int mo5196G1(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        int i2;
        ValueAnimator valueAnimator = this.f24483C;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f24483C.cancel();
        }
        if (!this.f24490L) {
            int i3 = this.f24491s;
            if (i + i3 < 0) {
                i2 = -i3;
            } else if (i3 + i > m5300n2()) {
                i2 = (int) (m5300n2() - this.f24491s);
            }
            this.f24491s += i2;
            m5295s2(c0698v, c0669a0, i <= 0 ? 2 : 1);
            return i2;
        }
        i2 = i;
        this.f24491s += i2;
        m5295s2(c0698v, c0669a0, i <= 0 ? 2 : 1);
        return i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: H1 */
    public void mo5319H1(int i) {
        RecyclerView.C0669a0 c0669a0;
        if (i >= 0) {
            int i2 = 1;
            if (i > m23615j0() - 1) {
                return;
            }
            this.f24491s = m5311c2(i);
            RecyclerView.C0698v c0698v = this.f24481A;
            if (c0698v == null || (c0669a0 = this.f24482B) == null) {
                this.f24484D = i;
                return;
            }
            if (i > this.f24484D) {
                i2 = 2;
            }
            m5295s2(c0698v, c0669a0, i2);
            m5294t2();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: N0 */
    public void mo5318N0(RecyclerView.AbstractC0679h abstractC0679h, RecyclerView.AbstractC0679h abstractC0679h2) {
        m23591t1();
        this.f24481A = null;
        this.f24482B = null;
        this.f24491s = 0;
        this.f24484D = 0;
        this.f24485G = 0;
        this.f24498z.clear();
        this.f24497y.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: O */
    public RecyclerView.C0691p mo5276O() {
        return new RecyclerView.C0691p(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: T1 */
    public void mo5317T1(RecyclerView recyclerView, RecyclerView.C0669a0 c0669a0, int i) {
        if (this.f24490L) {
            return;
        }
        int m5311c2 = m5311c2(i);
        if (this.f24481A == null || this.f24482B == null) {
            this.f24484D = i;
        } else {
            m5291v2(this.f24491s, m5311c2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: g1 */
    public void mo5188g1(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        int i;
        if (m23615j0() <= 0 || c0669a0.m23573e()) {
            this.f24491s = 0;
            return;
        }
        this.f24497y.clear();
        this.f24498z.clear();
        View m23491o = c0698v.m23491o(0);
        m23606o(m23491o);
        m23658J0(m23491o, 0, 0);
        this.f24492t = m23622d0(m23491o);
        this.f24493u = m23623c0(m23491o);
        this.f24495w = Math.round(((m5302l2() - this.f24492t) * 1.0f) / 2.0f);
        this.f24496x = Math.round(((m5298p2() - this.f24493u) * 1.0f) / 2.0f);
        float f = this.f24495w;
        for (int i2 = 0; i2 < m23615j0() && i2 < 100; i2++) {
            Rect rect = this.f24497y.get(i2);
            if (rect == null) {
                rect = new Rect();
            }
            rect.set(Math.round(f), this.f24496x, Math.round(this.f24492t + f), this.f24496x + this.f24493u);
            this.f24497y.put(i2, rect);
            this.f24498z.put(i2, false);
            f += m5301m2();
        }
        m23663H(c0698v);
        if ((this.f24481A == null || this.f24482B == null) && (i = this.f24484D) != 0) {
            this.f24491s = m5311c2(i);
            m5294t2();
        }
        m5295s2(c0698v, c0669a0, 2);
        this.f24481A = c0698v;
        this.f24482B = c0669a0;
    }

    /* renamed from: i2 */
    public int m5305i2() {
        int m5301m2 = (int) (this.f24491s / m5301m2());
        int m5301m22 = (int) (this.f24491s % m5301m2());
        return ((float) Math.abs(m5301m22)) >= m5301m2() * 0.5f ? m5301m22 >= 0 ? m5301m2 + 1 : m5301m2 - 1 : m5301m2;
    }

    /* renamed from: j2 */
    public int m5304j2(int i) {
        View m23639T = m23639T(i);
        return m23639T.getTag() != null ? m5310d2(m23639T.getTag()).f24507a : m23605o0(m23639T);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: n1 */
    public void mo5187n1(int i) {
        super.mo5187n1(i);
        if (i != 0) {
            return;
        }
        m5306h2();
    }

    /* renamed from: o2 */
    public int m5299o2() {
        return this.f24484D;
    }

    /* renamed from: u2 */
    public void m5293u2(AbstractC6122d abstractC6122d) {
        this.f24486H = abstractC6122d;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: v */
    public boolean mo5292v() {
        return true;
    }
}
