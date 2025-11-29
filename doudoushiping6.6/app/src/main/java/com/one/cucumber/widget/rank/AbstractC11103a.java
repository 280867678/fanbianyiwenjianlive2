package com.one.cucumber.widget.rank;

import android.graphics.Rect;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;

/* renamed from: com.one.cucumber.widget.rank.a */
/* loaded from: classes4.dex */
public abstract class AbstractC11103a {

    /* renamed from: b */
    public static final int f38007b = 0;

    /* renamed from: c */
    public static final int f38008c = 1;

    /* renamed from: e */
    private static final int f38009e = Integer.MIN_VALUE;

    /* renamed from: a */
    protected final RecyclerView.LayoutManager f38010a;

    /* renamed from: d */
    final Rect f38011d;

    /* renamed from: f */
    private int f38012f;

    /* renamed from: a */
    public abstract int mo34635a(View view);

    /* renamed from: b */
    public abstract int mo34634b(View view);

    /* renamed from: c */
    public abstract int mo34633c();

    /* renamed from: c */
    public abstract int mo34632c(View view);

    /* renamed from: d */
    public abstract int mo34631d();

    /* renamed from: d */
    public abstract int mo34630d(View view);

    /* renamed from: e */
    public abstract int mo34629e();

    /* renamed from: e */
    public abstract int mo34628e(View view);

    /* renamed from: f */
    public abstract int mo34627f();

    /* renamed from: f */
    public abstract int mo34626f(View view);

    /* renamed from: g */
    public abstract int mo34625g();

    /* renamed from: h */
    public abstract int mo34624h();

    /* renamed from: i */
    public abstract int mo34623i();

    /* renamed from: j */
    public abstract int mo34622j();

    private AbstractC11103a(RecyclerView.LayoutManager layoutManager) {
        this.f38012f = Integer.MIN_VALUE;
        this.f38011d = new Rect();
        this.f38010a = layoutManager;
    }

    /* renamed from: a */
    public void m34640a() {
        this.f38012f = mo34627f();
    }

    /* renamed from: b */
    public int m34637b() {
        if (Integer.MIN_VALUE == this.f38012f) {
            return 0;
        }
        return mo34627f() - this.f38012f;
    }

    /* renamed from: a */
    public static AbstractC11103a m34638a(RecyclerView.LayoutManager layoutManager, int i) {
        if (i == 0) {
            return m34639a(layoutManager);
        }
        if (i == 1) {
            return m34636b(layoutManager);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    /* renamed from: a */
    public static AbstractC11103a m34639a(RecyclerView.LayoutManager layoutManager) {
        return new AbstractC11103a(layoutManager) { // from class: com.one.cucumber.widget.rank.a.1
            @Override // com.one.cucumber.widget.rank.AbstractC11103a
            /* renamed from: d */
            public int mo34631d() {
                return this.f38010a.getWidth() - this.f38010a.getPaddingRight();
            }

            @Override // com.one.cucumber.widget.rank.AbstractC11103a
            /* renamed from: e */
            public int mo34629e() {
                return this.f38010a.getWidth();
            }

            @Override // com.one.cucumber.widget.rank.AbstractC11103a
            /* renamed from: c */
            public int mo34633c() {
                return this.f38010a.getPaddingLeft();
            }

            @Override // com.one.cucumber.widget.rank.AbstractC11103a
            /* renamed from: e */
            public int mo34628e(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.f38010a.getDecoratedMeasuredWidth(view) + layoutParams.leftMargin + layoutParams.rightMargin;
            }

            @Override // com.one.cucumber.widget.rank.AbstractC11103a
            /* renamed from: f */
            public int mo34626f(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.f38010a.getDecoratedMeasuredHeight(view) + layoutParams.topMargin + layoutParams.bottomMargin;
            }

            @Override // com.one.cucumber.widget.rank.AbstractC11103a
            /* renamed from: b */
            public int mo34634b(View view) {
                return this.f38010a.getDecoratedRight(view) + ((RecyclerView.LayoutParams) view.getLayoutParams()).rightMargin;
            }

            @Override // com.one.cucumber.widget.rank.AbstractC11103a
            /* renamed from: a */
            public int mo34635a(View view) {
                return this.f38010a.getDecoratedLeft(view) - ((RecyclerView.LayoutParams) view.getLayoutParams()).leftMargin;
            }

            @Override // com.one.cucumber.widget.rank.AbstractC11103a
            /* renamed from: c */
            public int mo34632c(View view) {
                this.f38010a.getTransformedBoundingBox(view, true, this.f38011d);
                return this.f38011d.right;
            }

            @Override // com.one.cucumber.widget.rank.AbstractC11103a
            /* renamed from: d */
            public int mo34630d(View view) {
                this.f38010a.getTransformedBoundingBox(view, true, this.f38011d);
                return this.f38011d.left;
            }

            @Override // com.one.cucumber.widget.rank.AbstractC11103a
            /* renamed from: f */
            public int mo34627f() {
                return (this.f38010a.getWidth() - this.f38010a.getPaddingLeft()) - this.f38010a.getPaddingRight();
            }

            @Override // com.one.cucumber.widget.rank.AbstractC11103a
            /* renamed from: g */
            public int mo34625g() {
                return (this.f38010a.getHeight() - this.f38010a.getPaddingTop()) - this.f38010a.getPaddingBottom();
            }

            @Override // com.one.cucumber.widget.rank.AbstractC11103a
            /* renamed from: h */
            public int mo34624h() {
                return this.f38010a.getPaddingRight();
            }

            @Override // com.one.cucumber.widget.rank.AbstractC11103a
            /* renamed from: i */
            public int mo34623i() {
                return this.f38010a.getWidthMode();
            }

            @Override // com.one.cucumber.widget.rank.AbstractC11103a
            /* renamed from: j */
            public int mo34622j() {
                return this.f38010a.getHeightMode();
            }
        };
    }

    /* renamed from: b */
    public static AbstractC11103a m34636b(RecyclerView.LayoutManager layoutManager) {
        return new AbstractC11103a(layoutManager) { // from class: com.one.cucumber.widget.rank.a.2
            @Override // com.one.cucumber.widget.rank.AbstractC11103a
            /* renamed from: d */
            public int mo34631d() {
                return this.f38010a.getHeight() - this.f38010a.getPaddingBottom();
            }

            @Override // com.one.cucumber.widget.rank.AbstractC11103a
            /* renamed from: e */
            public int mo34629e() {
                return this.f38010a.getHeight();
            }

            @Override // com.one.cucumber.widget.rank.AbstractC11103a
            /* renamed from: c */
            public int mo34633c() {
                return this.f38010a.getPaddingTop();
            }

            @Override // com.one.cucumber.widget.rank.AbstractC11103a
            /* renamed from: e */
            public int mo34628e(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.f38010a.getDecoratedMeasuredHeight(view) + layoutParams.topMargin + layoutParams.bottomMargin;
            }

            @Override // com.one.cucumber.widget.rank.AbstractC11103a
            /* renamed from: f */
            public int mo34626f(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.f38010a.getDecoratedMeasuredWidth(view) + layoutParams.leftMargin + layoutParams.rightMargin;
            }

            @Override // com.one.cucumber.widget.rank.AbstractC11103a
            /* renamed from: b */
            public int mo34634b(View view) {
                return this.f38010a.getDecoratedBottom(view) + ((RecyclerView.LayoutParams) view.getLayoutParams()).bottomMargin;
            }

            @Override // com.one.cucumber.widget.rank.AbstractC11103a
            /* renamed from: a */
            public int mo34635a(View view) {
                return this.f38010a.getDecoratedTop(view) - ((RecyclerView.LayoutParams) view.getLayoutParams()).topMargin;
            }

            @Override // com.one.cucumber.widget.rank.AbstractC11103a
            /* renamed from: c */
            public int mo34632c(View view) {
                this.f38010a.getTransformedBoundingBox(view, true, this.f38011d);
                return this.f38011d.bottom;
            }

            @Override // com.one.cucumber.widget.rank.AbstractC11103a
            /* renamed from: d */
            public int mo34630d(View view) {
                this.f38010a.getTransformedBoundingBox(view, true, this.f38011d);
                return this.f38011d.top;
            }

            @Override // com.one.cucumber.widget.rank.AbstractC11103a
            /* renamed from: f */
            public int mo34627f() {
                return (this.f38010a.getHeight() - this.f38010a.getPaddingTop()) - this.f38010a.getPaddingBottom();
            }

            @Override // com.one.cucumber.widget.rank.AbstractC11103a
            /* renamed from: g */
            public int mo34625g() {
                return (this.f38010a.getWidth() - this.f38010a.getPaddingLeft()) - this.f38010a.getPaddingRight();
            }

            @Override // com.one.cucumber.widget.rank.AbstractC11103a
            /* renamed from: h */
            public int mo34624h() {
                return this.f38010a.getPaddingBottom();
            }

            @Override // com.one.cucumber.widget.rank.AbstractC11103a
            /* renamed from: i */
            public int mo34623i() {
                return this.f38010a.getHeightMode();
            }

            @Override // com.one.cucumber.widget.rank.AbstractC11103a
            /* renamed from: j */
            public int mo34622j() {
                return this.f38010a.getWidthMode();
            }
        };
    }
}
