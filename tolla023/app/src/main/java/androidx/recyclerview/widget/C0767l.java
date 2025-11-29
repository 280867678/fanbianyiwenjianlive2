package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.l */
/* loaded from: classes.dex */
public class C0767l extends RecyclerView.AbstractC0703z {

    /* renamed from: k */
    protected PointF f3890k;

    /* renamed from: l */
    private final DisplayMetrics f3891l;

    /* renamed from: n */
    private float f3893n;

    /* renamed from: i */
    protected final LinearInterpolator f3888i = new LinearInterpolator();

    /* renamed from: j */
    protected final DecelerateInterpolator f3889j = new DecelerateInterpolator();

    /* renamed from: m */
    private boolean f3892m = false;

    /* renamed from: o */
    protected int f3894o = 0;

    /* renamed from: p */
    protected int f3895p = 0;

    public C0767l(Context context) {
        this.f3891l = context.getResources().getDisplayMetrics();
    }

    /* renamed from: A */
    private float m24175A() {
        if (!this.f3892m) {
            this.f3893n = mo10594v(this.f3891l);
            this.f3892m = true;
        }
        return this.f3893n;
    }

    /* renamed from: y */
    private int m24165y(int i, int i2) {
        int i3 = i - i2;
        if (i * i3 <= 0) {
            return 0;
        }
        return i3;
    }

    /* renamed from: B */
    protected int m24174B() {
        PointF pointF = this.f3890k;
        if (pointF != null) {
            float f = pointF.y;
            if (f != 0.0f) {
                return f > 0.0f ? 1 : -1;
            }
        }
        return 0;
    }

    /* renamed from: C */
    protected void m24173C(RecyclerView.AbstractC0703z.C0704a c0704a) {
        PointF m24506a = m24506a(m24501f());
        if (m24506a == null || (m24506a.x == 0.0f && m24506a.y == 0.0f)) {
            c0704a.m24491b(m24501f());
            m24493r();
            return;
        }
        m24498i(m24506a);
        this.f3890k = m24506a;
        this.f3894o = (int) (m24506a.x * 10000.0f);
        this.f3895p = (int) (m24506a.y * 10000.0f);
        c0704a.m24489d((int) (this.f3894o * 1.2f), (int) (this.f3895p * 1.2f), (int) (mo24128x(10000) * 1.2f), this.f3888i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0703z
    /* renamed from: l */
    protected void mo24172l(int i, int i2, RecyclerView.C0669a0 c0669a0, RecyclerView.AbstractC0703z.C0704a c0704a) {
        if (m24504c() == 0) {
            m24493r();
            return;
        }
        this.f3894o = m24165y(this.f3894o, i);
        int m24165y = m24165y(this.f3895p, i2);
        this.f3895p = m24165y;
        if (this.f3894o != 0 || m24165y != 0) {
            return;
        }
        m24173C(c0704a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0703z
    /* renamed from: m */
    protected void mo24171m() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0703z
    /* renamed from: n */
    protected void mo24170n() {
        this.f3895p = 0;
        this.f3894o = 0;
        this.f3890k = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0703z
    /* renamed from: o */
    protected void mo24129o(View view, RecyclerView.C0669a0 c0669a0, RecyclerView.AbstractC0703z.C0704a c0704a) {
        int m24168t = m24168t(view, m24164z());
        int m24167u = m24167u(view, m24174B());
        int m24166w = m24166w((int) Math.sqrt((m24168t * m24168t) + (m24167u * m24167u)));
        if (m24166w > 0) {
            c0704a.m24489d(-m24168t, -m24167u, m24166w, this.f3889j);
        }
    }

    /* renamed from: s */
    public int m24169s(int i, int i2, int i3, int i4, int i5) {
        if (i5 != -1) {
            if (i5 != 0) {
                if (i5 != 1) {
                    throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
                }
                return i4 - i2;
            }
            int i6 = i3 - i;
            if (i6 > 0) {
                return i6;
            }
            int i7 = i4 - i2;
            if (i7 >= 0) {
                return 0;
            }
            return i7;
        }
        return i3 - i;
    }

    /* renamed from: t */
    public int m24168t(View view, int i) {
        RecyclerView.LayoutManager m24502e = m24502e();
        if (m24502e == null || !m24502e.mo5423v()) {
            return 0;
        }
        RecyclerView.C0691p c0691p = (RecyclerView.C0691p) view.getLayoutParams();
        return m24169s(m24502e.m24658b0(view) - ((ViewGroup.MarginLayoutParams) c0691p).leftMargin, m24502e.m24655e0(view) + ((ViewGroup.MarginLayoutParams) c0691p).rightMargin, m24502e.getPaddingLeft(), m24502e.m24621v0() - m24502e.getPaddingRight(), i);
    }

    /* renamed from: u */
    public int m24167u(View view, int i) {
        RecyclerView.LayoutManager m24502e = m24502e();
        if (m24502e == null || !m24502e.mo5400w()) {
            return 0;
        }
        RecyclerView.C0691p c0691p = (RecyclerView.C0691p) view.getLayoutParams();
        return m24169s(m24502e.m24654f0(view) - ((ViewGroup.MarginLayoutParams) c0691p).topMargin, m24502e.m24661Z(view) + ((ViewGroup.MarginLayoutParams) c0691p).bottomMargin, m24502e.getPaddingTop(), m24502e.m24652h0() - m24502e.getPaddingBottom(), i);
    }

    /* renamed from: v */
    protected float mo10594v(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: w */
    public int m24166w(int i) {
        return (int) Math.ceil(mo24128x(i) / 0.3356d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: x */
    public int mo24128x(int i) {
        return (int) Math.ceil(Math.abs(i) * m24175A());
    }

    /* renamed from: z */
    protected int m24164z() {
        PointF pointF = this.f3890k;
        if (pointF != null) {
            float f = pointF.x;
            if (f != 0.0f) {
                return f > 0.0f ? 1 : -1;
            }
        }
        return 0;
    }
}
