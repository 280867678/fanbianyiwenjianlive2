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
public class C0760l extends RecyclerView.AbstractC0703z {

    /* renamed from: k */
    protected PointF f3845k;

    /* renamed from: l */
    private final DisplayMetrics f3846l;

    /* renamed from: n */
    private float f3848n;

    /* renamed from: i */
    protected final LinearInterpolator f3843i = new LinearInterpolator();

    /* renamed from: j */
    protected final DecelerateInterpolator f3844j = new DecelerateInterpolator();

    /* renamed from: m */
    private boolean f3847m = false;

    /* renamed from: o */
    protected int f3849o = 0;

    /* renamed from: p */
    protected int f3850p = 0;

    public C0760l(Context context) {
        this.f3846l = context.getResources().getDisplayMetrics();
    }

    /* renamed from: A */
    private float m23173A() {
        if (!this.f3847m) {
            this.f3848n = mo9684v(this.f3846l);
            this.f3847m = true;
        }
        return this.f3848n;
    }

    /* renamed from: y */
    private int m23163y(int i, int i2) {
        int i3 = i - i2;
        if (i * i3 <= 0) {
            return 0;
        }
        return i3;
    }

    /* renamed from: B */
    protected int m23172B() {
        PointF pointF = this.f3845k;
        if (pointF != null) {
            float f = pointF.y;
            if (f != 0.0f) {
                return f > 0.0f ? 1 : -1;
            }
        }
        return 0;
    }

    /* renamed from: C */
    protected void m23171C(RecyclerView.AbstractC0703z.C0704a c0704a) {
        PointF m23472a = m23472a(m23467f());
        if (m23472a == null || (m23472a.x == 0.0f && m23472a.y == 0.0f)) {
            c0704a.m23457b(m23467f());
            m23459r();
            return;
        }
        m23464i(m23472a);
        this.f3845k = m23472a;
        this.f3849o = (int) (m23472a.x * 10000.0f);
        this.f3850p = (int) (m23472a.y * 10000.0f);
        c0704a.m23455d((int) (this.f3849o * 1.2f), (int) (this.f3850p * 1.2f), (int) (mo23126x(10000) * 1.2f), this.f3843i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0703z
    /* renamed from: l */
    protected void mo23170l(int i, int i2, RecyclerView.C0669a0 c0669a0, RecyclerView.AbstractC0703z.C0704a c0704a) {
        if (m23470c() == 0) {
            m23459r();
            return;
        }
        this.f3849o = m23163y(this.f3849o, i);
        int m23163y = m23163y(this.f3850p, i2);
        this.f3850p = m23163y;
        if (this.f3849o != 0 || m23163y != 0) {
            return;
        }
        m23171C(c0704a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0703z
    /* renamed from: m */
    protected void mo23169m() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0703z
    /* renamed from: n */
    protected void mo23168n() {
        this.f3850p = 0;
        this.f3849o = 0;
        this.f3845k = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0703z
    /* renamed from: o */
    protected void mo23127o(View view, RecyclerView.C0669a0 c0669a0, RecyclerView.AbstractC0703z.C0704a c0704a) {
        int m23166t = m23166t(view, m23162z());
        int m23165u = m23165u(view, m23172B());
        int m23164w = m23164w((int) Math.sqrt((m23166t * m23166t) + (m23165u * m23165u)));
        if (m23164w > 0) {
            c0704a.m23455d(-m23166t, -m23165u, m23164w, this.f3844j);
        }
    }

    /* renamed from: s */
    public int m23167s(int i, int i2, int i3, int i4, int i5) {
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
    public int m23166t(View view, int i) {
        RecyclerView.LayoutManager m23468e = m23468e();
        if (m23468e == null || !m23468e.mo5292v()) {
            return 0;
        }
        RecyclerView.C0691p c0691p = (RecyclerView.C0691p) view.getLayoutParams();
        return m23167s(m23468e.m23624b0(view) - ((ViewGroup.MarginLayoutParams) c0691p).leftMargin, m23468e.m23621e0(view) + ((ViewGroup.MarginLayoutParams) c0691p).rightMargin, m23468e.getPaddingLeft(), m23468e.m23587v0() - m23468e.getPaddingRight(), i);
    }

    /* renamed from: u */
    public int m23165u(View view, int i) {
        RecyclerView.LayoutManager m23468e = m23468e();
        if (m23468e == null || !m23468e.mo5270w()) {
            return 0;
        }
        RecyclerView.C0691p c0691p = (RecyclerView.C0691p) view.getLayoutParams();
        return m23167s(m23468e.m23620f0(view) - ((ViewGroup.MarginLayoutParams) c0691p).topMargin, m23468e.m23627Z(view) + ((ViewGroup.MarginLayoutParams) c0691p).bottomMargin, m23468e.getPaddingTop(), m23468e.m23618h0() - m23468e.getPaddingBottom(), i);
    }

    /* renamed from: v */
    protected float mo9684v(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: w */
    public int m23164w(int i) {
        return (int) Math.ceil(mo23126x(i) / 0.3356d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: x */
    public int mo23126x(int i) {
        return (int) Math.ceil(Math.abs(i) * m23173A());
    }

    /* renamed from: z */
    protected int m23162z() {
        PointF pointF = this.f3845k;
        if (pointF != null) {
            float f = pointF.x;
            if (f != 0.0f) {
                return f > 0.0f ? 1 : -1;
            }
        }
        return 0;
    }
}
