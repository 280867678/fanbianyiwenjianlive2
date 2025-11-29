package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.q */
/* loaded from: classes.dex */
public class LinearSmoothScroller extends RecyclerView.AbstractC0826q {

    /* renamed from: a */
    public static final int f6747a = -1;

    /* renamed from: b */
    public static final int f6748b = 1;

    /* renamed from: c */
    public static final int f6749c = 0;

    /* renamed from: i */
    private static final String f6750i = "LinearSmoothScroller";

    /* renamed from: j */
    private static final boolean f6751j = false;

    /* renamed from: k */
    private static final float f6752k = 25.0f;

    /* renamed from: l */
    private static final int f6753l = 10000;

    /* renamed from: m */
    private static final float f6754m = 1.2f;

    /* renamed from: f */
    protected PointF f6757f;

    /* renamed from: n */
    private final float f6760n;

    /* renamed from: d */
    protected final LinearInterpolator f6755d = new LinearInterpolator();

    /* renamed from: e */
    protected final DecelerateInterpolator f6756e = new DecelerateInterpolator();

    /* renamed from: g */
    protected int f6758g = 0;

    /* renamed from: h */
    protected int f6759h = 0;

    /* renamed from: b */
    private int m32027b(int i, int i2) {
        int i3 = i - i2;
        if (i * i3 <= 0) {
            return 0;
        }
        return i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0826q
    /* renamed from: a */
    protected void mo32034a() {
    }

    public LinearSmoothScroller(Context context) {
        this.f6760n = mo24075a(context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0826q
    /* renamed from: a */
    public void mo28100a(View view, RecyclerView.C0829r rVar, RecyclerView.AbstractC0826q.C0827a aVar) {
        int b = mo24074b(view, mo24073c());
        int a = m32030a(view, m32026d());
        int a2 = m32033a((int) Math.sqrt((b * b) + (a * a)));
        if (a2 > 0) {
            aVar.m32637a(-b, -a, a2, this.f6756e);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0826q
    /* renamed from: a */
    protected void mo32031a(int i, int i2, RecyclerView.C0829r rVar, RecyclerView.AbstractC0826q.C0827a aVar) {
        if (m32640j() == 0) {
            m32645f();
            return;
        }
        this.f6758g = m32027b(this.f6758g, i);
        this.f6759h = m32027b(this.f6759h, i2);
        if (this.f6758g == 0 && this.f6759h == 0) {
            m32029a(aVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0826q
    /* renamed from: b */
    protected void mo32028b() {
        this.f6759h = 0;
        this.f6758g = 0;
        this.f6757f = null;
    }

    /* renamed from: a */
    protected float mo24075a(DisplayMetrics displayMetrics) {
        return f6752k / displayMetrics.densityDpi;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public int m32033a(int i) {
        return (int) Math.ceil(mo24096b(i) / 0.3356d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public int mo24096b(int i) {
        return (int) Math.ceil(Math.abs(i) * this.f6760n);
    }

    /* renamed from: c */
    protected int mo24073c() {
        PointF pointF = this.f6757f;
        if (pointF == null || pointF.x == 0.0f) {
            return 0;
        }
        return this.f6757f.x > 0.0f ? 1 : -1;
    }

    /* renamed from: d */
    protected int m32026d() {
        PointF pointF = this.f6757f;
        if (pointF == null || pointF.y == 0.0f) {
            return 0;
        }
        return this.f6757f.y > 0.0f ? 1 : -1;
    }

    /* renamed from: a */
    protected void m32029a(RecyclerView.AbstractC0826q.C0827a aVar) {
        PointF d = mo24098d(m32641i());
        if (d == null || (d.x == 0.0f && d.y == 0.0f)) {
            aVar.m32638a(m32641i());
            m32645f();
            return;
        }
        m32652a(d);
        this.f6757f = d;
        this.f6758g = (int) (d.x * 10000.0f);
        this.f6759h = (int) (d.y * 10000.0f);
        aVar.m32637a((int) (this.f6758g * f6754m), (int) (this.f6759h * f6754m), (int) (mo24096b(10000) * f6754m), this.f6755d);
    }

    /* renamed from: a */
    public int m32032a(int i, int i2, int i3, int i4, int i5) {
        switch (i5) {
            case -1:
                return i3 - i;
            case 0:
                int i6 = i3 - i;
                if (i6 > 0) {
                    return i6;
                }
                int i7 = i4 - i2;
                if (i7 < 0) {
                    return i7;
                }
                return 0;
            case 1:
                return i4 - i2;
            default:
                throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
    }

    /* renamed from: a */
    public int m32030a(View view, int i) {
        RecyclerView.AbstractC0811g e = m32647e();
        if (e == null || !e.mo7841i()) {
            return 0;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        return m32032a(e.m32725p(view) - layoutParams.topMargin, e.m32723r(view) + layoutParams.bottomMargin, e.m32819M(), e.m32821K() - e.m32817O(), i);
    }

    /* renamed from: b */
    public int mo24074b(View view, int i) {
        RecyclerView.AbstractC0811g e = m32647e();
        if (e == null || !e.mo11857h()) {
            return 0;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        return m32032a(e.m32726o(view) - layoutParams.leftMargin, e.m32724q(view) + layoutParams.rightMargin, e.m32820L(), e.m32822J() - e.m32818N(), i);
    }
}
