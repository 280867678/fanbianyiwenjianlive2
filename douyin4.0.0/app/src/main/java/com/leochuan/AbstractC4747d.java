package com.leochuan;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: OrientationHelper.java */
/* renamed from: com.leochuan.d */
/* loaded from: classes2.dex */
public abstract class AbstractC4747d {

    /* renamed from: b */
    public static final int f27025b = 0;

    /* renamed from: c */
    public static final int f27026c = 1;

    /* renamed from: e */
    private static final int f27027e = Integer.MIN_VALUE;

    /* renamed from: a */
    protected final RecyclerView.AbstractC0938f f27028a;

    /* renamed from: d */
    final Rect f27029d;

    /* renamed from: f */
    private int f27030f;

    /* renamed from: a */
    public abstract int mo14220a(View view);

    /* renamed from: b */
    public abstract int mo14219b(View view);

    /* renamed from: c */
    public abstract int mo14218c();

    /* renamed from: c */
    public abstract int mo14217c(View view);

    /* renamed from: d */
    public abstract int mo14216d();

    /* renamed from: d */
    public abstract int mo14215d(View view);

    /* renamed from: e */
    public abstract int mo14214e();

    /* renamed from: e */
    public abstract int mo14213e(View view);

    /* renamed from: f */
    public abstract int mo14212f();

    /* renamed from: f */
    public abstract int mo14211f(View view);

    /* renamed from: g */
    public abstract int mo14210g();

    /* renamed from: h */
    public abstract int mo14209h();

    /* renamed from: i */
    public abstract int mo14208i();

    /* renamed from: j */
    public abstract int mo14207j();

    private AbstractC4747d(RecyclerView.AbstractC0938f fVar) {
        this.f27030f = Integer.MIN_VALUE;
        this.f27029d = new Rect();
        this.f27028a = fVar;
    }

    /* renamed from: a */
    public void m14225a() {
        this.f27030f = mo14212f();
    }

    /* renamed from: b */
    public int m14222b() {
        if (Integer.MIN_VALUE == this.f27030f) {
            return 0;
        }
        return mo14212f() - this.f27030f;
    }

    /* renamed from: a */
    public static AbstractC4747d m14223a(RecyclerView.AbstractC0938f fVar, int i) {
        switch (i) {
            case 0:
                return m14224a(fVar);
            case 1:
                return m14221b(fVar);
            default:
                throw new IllegalArgumentException("invalid orientation");
        }
    }

    /* renamed from: a */
    public static AbstractC4747d m14224a(RecyclerView.AbstractC0938f fVar) {
        return new AbstractC4747d(fVar) { // from class: com.leochuan.d.1
            @Override // com.leochuan.AbstractC4747d
            /* renamed from: d */
            public int mo14216d() {
                return this.f27028a.getWidth() - this.f27028a.getPaddingRight();
            }

            @Override // com.leochuan.AbstractC4747d
            /* renamed from: e */
            public int mo14214e() {
                return this.f27028a.getWidth();
            }

            @Override // com.leochuan.AbstractC4747d
            /* renamed from: c */
            public int mo14218c() {
                return this.f27028a.getPaddingLeft();
            }

            @Override // com.leochuan.AbstractC4747d
            /* renamed from: e */
            public int mo14213e(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.f27028a.getDecoratedMeasuredWidth(view) + layoutParams.leftMargin + layoutParams.rightMargin;
            }

            @Override // com.leochuan.AbstractC4747d
            /* renamed from: f */
            public int mo14211f(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.f27028a.getDecoratedMeasuredHeight(view) + layoutParams.topMargin + layoutParams.bottomMargin;
            }

            @Override // com.leochuan.AbstractC4747d
            /* renamed from: b */
            public int mo14219b(View view) {
                return this.f27028a.getDecoratedRight(view) + ((RecyclerView.LayoutParams) view.getLayoutParams()).rightMargin;
            }

            @Override // com.leochuan.AbstractC4747d
            /* renamed from: a */
            public int mo14220a(View view) {
                return this.f27028a.getDecoratedLeft(view) - ((RecyclerView.LayoutParams) view.getLayoutParams()).leftMargin;
            }

            @Override // com.leochuan.AbstractC4747d
            /* renamed from: c */
            public int mo14217c(View view) {
                this.f27028a.getTransformedBoundingBox(view, true, this.f27029d);
                return this.f27029d.right;
            }

            @Override // com.leochuan.AbstractC4747d
            /* renamed from: d */
            public int mo14215d(View view) {
                this.f27028a.getTransformedBoundingBox(view, true, this.f27029d);
                return this.f27029d.left;
            }

            @Override // com.leochuan.AbstractC4747d
            /* renamed from: f */
            public int mo14212f() {
                return (this.f27028a.getWidth() - this.f27028a.getPaddingLeft()) - this.f27028a.getPaddingRight();
            }

            @Override // com.leochuan.AbstractC4747d
            /* renamed from: g */
            public int mo14210g() {
                return (this.f27028a.getHeight() - this.f27028a.getPaddingTop()) - this.f27028a.getPaddingBottom();
            }

            @Override // com.leochuan.AbstractC4747d
            /* renamed from: h */
            public int mo14209h() {
                return this.f27028a.getPaddingRight();
            }

            @Override // com.leochuan.AbstractC4747d
            /* renamed from: i */
            public int mo14208i() {
                return this.f27028a.getWidthMode();
            }

            @Override // com.leochuan.AbstractC4747d
            /* renamed from: j */
            public int mo14207j() {
                return this.f27028a.getHeightMode();
            }
        };
    }

    /* renamed from: b */
    public static AbstractC4747d m14221b(RecyclerView.AbstractC0938f fVar) {
        return new AbstractC4747d(fVar) { // from class: com.leochuan.d.2
            @Override // com.leochuan.AbstractC4747d
            /* renamed from: d */
            public int mo14216d() {
                return this.f27028a.getHeight() - this.f27028a.getPaddingBottom();
            }

            @Override // com.leochuan.AbstractC4747d
            /* renamed from: e */
            public int mo14214e() {
                return this.f27028a.getHeight();
            }

            @Override // com.leochuan.AbstractC4747d
            /* renamed from: c */
            public int mo14218c() {
                return this.f27028a.getPaddingTop();
            }

            @Override // com.leochuan.AbstractC4747d
            /* renamed from: e */
            public int mo14213e(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.f27028a.getDecoratedMeasuredHeight(view) + layoutParams.topMargin + layoutParams.bottomMargin;
            }

            @Override // com.leochuan.AbstractC4747d
            /* renamed from: f */
            public int mo14211f(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.f27028a.getDecoratedMeasuredWidth(view) + layoutParams.leftMargin + layoutParams.rightMargin;
            }

            @Override // com.leochuan.AbstractC4747d
            /* renamed from: b */
            public int mo14219b(View view) {
                return this.f27028a.getDecoratedBottom(view) + ((RecyclerView.LayoutParams) view.getLayoutParams()).bottomMargin;
            }

            @Override // com.leochuan.AbstractC4747d
            /* renamed from: a */
            public int mo14220a(View view) {
                return this.f27028a.getDecoratedTop(view) - ((RecyclerView.LayoutParams) view.getLayoutParams()).topMargin;
            }

            @Override // com.leochuan.AbstractC4747d
            /* renamed from: c */
            public int mo14217c(View view) {
                this.f27028a.getTransformedBoundingBox(view, true, this.f27029d);
                return this.f27029d.bottom;
            }

            @Override // com.leochuan.AbstractC4747d
            /* renamed from: d */
            public int mo14215d(View view) {
                this.f27028a.getTransformedBoundingBox(view, true, this.f27029d);
                return this.f27029d.top;
            }

            @Override // com.leochuan.AbstractC4747d
            /* renamed from: f */
            public int mo14212f() {
                return (this.f27028a.getHeight() - this.f27028a.getPaddingTop()) - this.f27028a.getPaddingBottom();
            }

            @Override // com.leochuan.AbstractC4747d
            /* renamed from: g */
            public int mo14210g() {
                return (this.f27028a.getWidth() - this.f27028a.getPaddingLeft()) - this.f27028a.getPaddingRight();
            }

            @Override // com.leochuan.AbstractC4747d
            /* renamed from: h */
            public int mo14209h() {
                return this.f27028a.getPaddingBottom();
            }

            @Override // com.leochuan.AbstractC4747d
            /* renamed from: i */
            public int mo14208i() {
                return this.f27028a.getHeightMode();
            }

            @Override // com.leochuan.AbstractC4747d
            /* renamed from: j */
            public int mo14207j() {
                return this.f27028a.getWidthMode();
            }
        };
    }
}
