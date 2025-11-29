package android.support.p036v7.widget;

import android.content.Context;
import android.graphics.PointF;
import android.support.p036v7.widget.RecyclerView;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* renamed from: android.support.v7.widget.at */
/* loaded from: classes.dex */
public class LinearSmoothScroller extends RecyclerView.AbstractC0675t {

    /* renamed from: c */
    protected PointF f3960c;

    /* renamed from: f */
    private final float f3963f;

    /* renamed from: a */
    protected final LinearInterpolator f3958a = new LinearInterpolator();

    /* renamed from: b */
    protected final DecelerateInterpolator f3959b = new DecelerateInterpolator();

    /* renamed from: d */
    protected int f3961d = 0;

    /* renamed from: e */
    protected int f3962e = 0;

    /* renamed from: b */
    private int m22213b(int i, int i2) {
        int i3 = i - i2;
        if (i * i3 <= 0) {
            return 0;
        }
        return i3;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0675t
    /* renamed from: a */
    protected void mo22220a() {
    }

    public LinearSmoothScroller(Context context) {
        this.f3963f = mo3539a(context.getResources().getDisplayMetrics());
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0675t
    /* renamed from: a */
    protected void mo3538a(View view, RecyclerView.C0678u uVar, RecyclerView.AbstractC0675t.C0676a aVar) {
        int b = m22212b(view, m22211c());
        int a = m22215a(view, m22210d());
        int a2 = m22219a((int) Math.sqrt((b * b) + (a * a)));
        if (a2 > 0) {
            aVar.m22661a(-b, -a, a2, this.f3959b);
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0675t
    /* renamed from: a */
    protected void mo22217a(int i, int i2, RecyclerView.C0678u uVar, RecyclerView.AbstractC0675t.C0676a aVar) {
        if (m22664j() == 0) {
            m22668f();
            return;
        }
        this.f3961d = m22213b(this.f3961d, i);
        this.f3962e = m22213b(this.f3962e, i2);
        if (this.f3961d == 0 && this.f3962e == 0) {
            m22216a(aVar);
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0675t
    /* renamed from: b */
    protected void mo22214b() {
        this.f3962e = 0;
        this.f3961d = 0;
        this.f3960c = null;
    }

    /* renamed from: a */
    protected float mo3539a(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public int m22219a(int i) {
        return (int) Math.ceil(mo22130b(i) / 0.3356d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public int mo22130b(int i) {
        return (int) Math.ceil(Math.abs(i) * this.f3963f);
    }

    /* renamed from: c */
    protected int m22211c() {
        PointF pointF = this.f3960c;
        if (pointF == null || pointF.x == 0.0f) {
            return 0;
        }
        return this.f3960c.x > 0.0f ? 1 : -1;
    }

    /* renamed from: d */
    protected int m22210d() {
        PointF pointF = this.f3960c;
        if (pointF == null || pointF.y == 0.0f) {
            return 0;
        }
        return this.f3960c.y > 0.0f ? 1 : -1;
    }

    /* renamed from: a */
    protected void m22216a(RecyclerView.AbstractC0675t.C0676a aVar) {
        PointF d = mo3627d(m22665i());
        if (d == null || (d.x == 0.0f && d.y == 0.0f)) {
            aVar.m22662a(m22665i());
            m22668f();
            return;
        }
        m22675a(d);
        this.f3960c = d;
        this.f3961d = (int) (d.x * 10000.0f);
        this.f3962e = (int) (d.y * 10000.0f);
        aVar.m22661a((int) (this.f3961d * 1.2f), (int) (this.f3962e * 1.2f), (int) (mo22130b(10000) * 1.2f), this.f3958a);
    }

    /* renamed from: a */
    public int m22218a(int i, int i2, int i3, int i4, int i5) {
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
    public int m22215a(View view, int i) {
        RecyclerView.AbstractC0658i e = m22670e();
        if (e == null || !e.canScrollVertically()) {
            return 0;
        }
        RecyclerView.C0663j jVar = (RecyclerView.C0663j) view.getLayoutParams();
        return m22218a(e.getDecoratedTop(view) - jVar.topMargin, e.getDecoratedBottom(view) + jVar.bottomMargin, e.getPaddingTop(), e.getHeight() - e.getPaddingBottom(), i);
    }

    /* renamed from: b */
    public int m22212b(View view, int i) {
        RecyclerView.AbstractC0658i e = m22670e();
        if (e == null || !e.canScrollHorizontally()) {
            return 0;
        }
        RecyclerView.C0663j jVar = (RecyclerView.C0663j) view.getLayoutParams();
        return m22218a(e.getDecoratedLeft(view) - jVar.leftMargin, e.getDecoratedRight(view) + jVar.rightMargin, e.getPaddingLeft(), e.getWidth() - e.getPaddingRight(), i);
    }
}
