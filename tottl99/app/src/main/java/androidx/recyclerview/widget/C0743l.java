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
public class C0743l extends RecyclerView.AbstractC0686z {

    /* renamed from: k */
    protected PointF f3839k;

    /* renamed from: l */
    private final DisplayMetrics f3840l;

    /* renamed from: n */
    private float f3842n;

    /* renamed from: i */
    protected final LinearInterpolator f3837i = new LinearInterpolator();

    /* renamed from: j */
    protected final DecelerateInterpolator f3838j = new DecelerateInterpolator();

    /* renamed from: m */
    private boolean f3841m = false;

    /* renamed from: o */
    protected int f3843o = 0;

    /* renamed from: p */
    protected int f3844p = 0;

    public C0743l(Context context) {
        this.f3840l = context.getResources().getDisplayMetrics();
    }

    /* renamed from: A */
    private float m4288A() {
        if (!this.f3841m) {
            this.f3842n = mo4525v(this.f3840l);
            this.f3841m = true;
        }
        return this.f3842n;
    }

    /* renamed from: y */
    private int m4289y(int i, int i2) {
        int i3 = i - i2;
        if (i * i3 <= 0) {
            return 0;
        }
        return i3;
    }

    /* renamed from: B */
    protected int mo4520B() {
        PointF pointF = this.f3839k;
        if (pointF != null) {
            float f = pointF.y;
            if (f != 0.0f) {
                return f > 0.0f ? 1 : -1;
            }
        }
        return 0;
    }

    /* renamed from: C */
    protected void mo4521C(RecyclerView.AbstractC0686z.C0687a c0687a) {
        PointF mo4256a = mo4256a(mo4261f());
        if (mo4256a == null || (mo4256a.x == 0.0f && mo4256a.y == 0.0f)) {
            c0687a.mo4275b(mo4261f());
            mo4273r();
            return;
        }
        mo4264i(mo4256a);
        this.f3839k = mo4256a;
        this.f3843o = (int) (mo4256a.x * 10000.0f);
        this.f3844p = (int) (mo4256a.y * 10000.0f);
        c0687a.mo4277d((int) (this.f3843o * 1.2f), (int) (this.f3844p * 1.2f), (int) (mo4527x(10000) * 1.2f), this.f3837i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0686z
    /* renamed from: l */
    protected void mo4267l(int i, int i2, RecyclerView.C0652a0 c0652a0, RecyclerView.AbstractC0686z.C0687a c0687a) {
        if (mo4258c() == 0) {
            mo4273r();
            return;
        }
        this.f3843o = m4289y(this.f3843o, i);
        int m4289y = m4289y(this.f3844p, i2);
        this.f3844p = m4289y;
        if (this.f3843o != 0 || m4289y != 0) {
            return;
        }
        mo4521C(c0687a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0686z
    /* renamed from: m */
    protected void mo4268m() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0686z
    /* renamed from: n */
    protected void mo4269n() {
        this.f3844p = 0;
        this.f3843o = 0;
        this.f3839k = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0686z
    /* renamed from: o */
    protected void mo4270o(View view, RecyclerView.C0652a0 c0652a0, RecyclerView.AbstractC0686z.C0687a c0687a) {
        int mo4523t = mo4523t(view, mo4528z());
        int mo4524u = mo4524u(view, mo4520B());
        int mo4526w = mo4526w((int) Math.sqrt((mo4523t * mo4523t) + (mo4524u * mo4524u)));
        if (mo4526w > 0) {
            c0687a.mo4277d(-mo4523t, -mo4524u, mo4526w, this.f3838j);
        }
    }

    /* renamed from: s */
    public int mo4522s(int i, int i2, int i3, int i4, int i5) {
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
    public int mo4523t(View view, int i) {
        RecyclerView.LayoutManager mo4260e = mo4260e();
        if (mo4260e == null || !mo4260e.mo3721v()) {
            return 0;
        }
        RecyclerView.C0674p c0674p = (RecyclerView.C0674p) view.getLayoutParams();
        return mo4522s(mo4260e.mo3967b0(view) - ((ViewGroup.MarginLayoutParams) c0674p).leftMargin, mo4260e.mo3970e0(view) + ((ViewGroup.MarginLayoutParams) c0674p).rightMargin, mo4260e.getPaddingLeft(), mo4260e.mo4010v0() - mo4260e.getPaddingRight(), i);
    }

    /* renamed from: u */
    public int mo4524u(View view, int i) {
        RecyclerView.LayoutManager mo4260e = mo4260e();
        if (mo4260e == null || !mo4260e.mo3722w()) {
            return 0;
        }
        RecyclerView.C0674p c0674p = (RecyclerView.C0674p) view.getLayoutParams();
        return mo4522s(mo4260e.mo3972f0(view) - ((ViewGroup.MarginLayoutParams) c0674p).topMargin, mo4260e.mo3964Z(view) + ((ViewGroup.MarginLayoutParams) c0674p).bottomMargin, mo4260e.getPaddingTop(), mo4260e.mo3980h0() - mo4260e.getPaddingBottom(), i);
    }

    /* renamed from: v */
    protected float mo4525v(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: w */
    public int mo4526w(int i) {
        return (int) Math.ceil(mo4527x(i) / 0.3356d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: x */
    public int mo4527x(int i) {
        return (int) Math.ceil(Math.abs(i) * m4288A());
    }

    /* renamed from: z */
    protected int mo4528z() {
        PointF pointF = this.f3839k;
        if (pointF != null) {
            float f = pointF.x;
            if (f != 0.0f) {
                return f > 0.0f ? 1 : -1;
            }
        }
        return 0;
    }
}
