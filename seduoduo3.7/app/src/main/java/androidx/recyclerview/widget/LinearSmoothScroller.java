package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import de.robv.android.xposed.callbacks.XCallback;

/* loaded from: classes.dex */
public class LinearSmoothScroller extends RecyclerView.SmoothScroller {

    /* renamed from: k */
    public PointF f5226k;

    /* renamed from: l */
    public final DisplayMetrics f5227l;

    /* renamed from: n */
    public float f5229n;

    /* renamed from: i */
    public final LinearInterpolator f5224i = new LinearInterpolator();

    /* renamed from: j */
    public final DecelerateInterpolator f5225j = new DecelerateInterpolator();

    /* renamed from: m */
    public boolean f5228m = false;

    /* renamed from: o */
    public int f5230o = 0;

    /* renamed from: p */
    public int f5231p = 0;

    public LinearSmoothScroller(Context context) {
        this.f5227l = context.getResources().getDisplayMetrics();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    /* renamed from: a */
    public void mo37144a(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
        int a = m37652a(view, m37647i());
        int b = m37649b(view, m37645k());
        int d = m37648d((int) Math.sqrt((a * a) + (b * b)));
        if (d > 0) {
            action.m37209a(-a, -b, d, this.f5225j);
        }
    }

    /* renamed from: b */
    public final int m37650b(int i, int i2) {
        int i3 = i - i2;
        if (i * i3 <= 0) {
            return 0;
        }
        return i3;
    }

    /* renamed from: b */
    public int m37649b(View view, int i) {
        RecyclerView.LayoutManager b = m37221b();
        if (b == null || !b.mo37097b()) {
            return 0;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        return m37653a(b.m37310j(view) - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, b.m37323e(view) + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, b.m37298q(), b.m37316h() - b.m37303n(), i);
    }

    /* renamed from: d */
    public int m37648d(int i) {
        return (int) Math.ceil(mo37590e(i) / 0.3356d);
    }

    /* renamed from: e */
    public int mo37590e(int i) {
        return (int) Math.ceil(Math.abs(i) * m37646j());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    /* renamed from: f */
    public void mo37214f() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    /* renamed from: g */
    public void mo37213g() {
        this.f5231p = 0;
        this.f5230o = 0;
        this.f5226k = null;
    }

    /* renamed from: i */
    public int m37647i() {
        PointF pointF = this.f5226k;
        if (pointF != null) {
            float f = pointF.x;
            if (f != 0.0f) {
                return f > 0.0f ? 1 : -1;
            }
        }
        return 0;
    }

    /* renamed from: j */
    public final float m37646j() {
        if (!this.f5228m) {
            this.f5229n = mo20904a(this.f5227l);
            this.f5228m = true;
        }
        return this.f5229n;
    }

    /* renamed from: k */
    public int m37645k() {
        PointF pointF = this.f5226k;
        if (pointF != null) {
            float f = pointF.y;
            if (f != 0.0f) {
                return f > 0.0f ? 1 : -1;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    /* renamed from: a */
    public void mo37225a(int i, int i2, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
        if (m37228a() == 0) {
            m37212h();
            return;
        }
        this.f5230o = m37650b(this.f5230o, i);
        this.f5231p = m37650b(this.f5231p, i2);
        if (this.f5230o == 0 && this.f5231p == 0) {
            m37651a(action);
        }
    }

    /* renamed from: a */
    public float mo20904a(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    /* renamed from: a */
    public void m37651a(RecyclerView.SmoothScroller.Action action) {
        PointF a = m37227a(m37218c());
        if (a == null || (a.x == 0.0f && a.y == 0.0f)) {
            action.m37210a(m37218c());
            m37212h();
            return;
        }
        m37224a(a);
        this.f5226k = a;
        this.f5230o = (int) (a.x * 10000.0f);
        this.f5231p = (int) (a.y * 10000.0f);
        action.m37209a((int) (this.f5230o * 1.2f), (int) (this.f5231p * 1.2f), (int) (mo37590e(XCallback.PRIORITY_HIGHEST) * 1.2f), this.f5224i);
    }

    /* renamed from: a */
    public int m37653a(int i, int i2, int i3, int i4, int i5) {
        if (i5 == -1) {
            return i3 - i;
        }
        if (i5 == 0) {
            int i6 = i3 - i;
            if (i6 > 0) {
                return i6;
            }
            int i7 = i4 - i2;
            if (i7 < 0) {
                return i7;
            }
            return 0;
        } else if (i5 == 1) {
            return i4 - i2;
        } else {
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
    }

    /* renamed from: a */
    public int m37652a(View view, int i) {
        RecyclerView.LayoutManager b = m37221b();
        if (b == null || !b.mo37128a()) {
            return 0;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        return m37653a(b.m37320f(view) - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, b.m37312i(view) + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, b.m37301o(), b.m37297r() - b.m37299p(), i);
    }
}
