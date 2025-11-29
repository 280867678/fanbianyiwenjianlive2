package com.leochuan;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: OrientationHelper.java */
/* loaded from: classes2.dex */
public abstract class d {

    /* renamed from: d  reason: collision with root package name */
    private static final int f7801d = Integer.MIN_VALUE;
    public static final int e = 0;
    public static final int f = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final RecyclerView.m f7802a;

    /* renamed from: b  reason: collision with root package name */
    private int f7803b;

    /* renamed from: c  reason: collision with root package name */
    final Rect f7804c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OrientationHelper.java */
    /* loaded from: classes2.dex */
    public static class a extends d {
        a(RecyclerView.m mVar) {
            super(mVar, null);
        }

        @Override // com.leochuan.d
        public int a() {
            return this.f7802a.getWidth();
        }

        @Override // com.leochuan.d
        public int b() {
            return this.f7802a.getWidth() - this.f7802a.getPaddingRight();
        }

        @Override // com.leochuan.d
        public int c(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.f7802a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }

        @Override // com.leochuan.d
        public int d(View view) {
            return this.f7802a.getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).leftMargin;
        }

        @Override // com.leochuan.d
        public int e(View view) {
            this.f7802a.getTransformedBoundingBox(view, true, this.f7804c);
            return this.f7804c.right;
        }

        @Override // com.leochuan.d
        public int f() {
            return this.f7802a.getPaddingLeft();
        }

        @Override // com.leochuan.d
        public int g() {
            return (this.f7802a.getWidth() - this.f7802a.getPaddingLeft()) - this.f7802a.getPaddingRight();
        }

        @Override // com.leochuan.d
        public int i() {
            return (this.f7802a.getHeight() - this.f7802a.getPaddingTop()) - this.f7802a.getPaddingBottom();
        }

        @Override // com.leochuan.d
        public int a(View view) {
            return this.f7802a.getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).rightMargin;
        }

        @Override // com.leochuan.d
        public int b(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.f7802a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        }

        @Override // com.leochuan.d
        public int f(View view) {
            this.f7802a.getTransformedBoundingBox(view, true, this.f7804c);
            return this.f7804c.left;
        }

        @Override // com.leochuan.d
        public int c() {
            return this.f7802a.getPaddingRight();
        }

        @Override // com.leochuan.d
        public int d() {
            return this.f7802a.getWidthMode();
        }

        @Override // com.leochuan.d
        public int e() {
            return this.f7802a.getHeightMode();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OrientationHelper.java */
    /* loaded from: classes2.dex */
    public static class b extends d {
        b(RecyclerView.m mVar) {
            super(mVar, null);
        }

        @Override // com.leochuan.d
        public int a() {
            return this.f7802a.getHeight();
        }

        @Override // com.leochuan.d
        public int b() {
            return this.f7802a.getHeight() - this.f7802a.getPaddingBottom();
        }

        @Override // com.leochuan.d
        public int c(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.f7802a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        }

        @Override // com.leochuan.d
        public int d(View view) {
            return this.f7802a.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).topMargin;
        }

        @Override // com.leochuan.d
        public int e(View view) {
            this.f7802a.getTransformedBoundingBox(view, true, this.f7804c);
            return this.f7804c.bottom;
        }

        @Override // com.leochuan.d
        public int f() {
            return this.f7802a.getPaddingTop();
        }

        @Override // com.leochuan.d
        public int g() {
            return (this.f7802a.getHeight() - this.f7802a.getPaddingTop()) - this.f7802a.getPaddingBottom();
        }

        @Override // com.leochuan.d
        public int i() {
            return (this.f7802a.getWidth() - this.f7802a.getPaddingLeft()) - this.f7802a.getPaddingRight();
        }

        @Override // com.leochuan.d
        public int a(View view) {
            return this.f7802a.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).bottomMargin;
        }

        @Override // com.leochuan.d
        public int b(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.f7802a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }

        @Override // com.leochuan.d
        public int f(View view) {
            this.f7802a.getTransformedBoundingBox(view, true, this.f7804c);
            return this.f7804c.top;
        }

        @Override // com.leochuan.d
        public int c() {
            return this.f7802a.getPaddingBottom();
        }

        @Override // com.leochuan.d
        public int d() {
            return this.f7802a.getHeightMode();
        }

        @Override // com.leochuan.d
        public int e() {
            return this.f7802a.getWidthMode();
        }
    }

    /* synthetic */ d(RecyclerView.m mVar, a aVar) {
        this(mVar);
    }

    public static d a(RecyclerView.m mVar, int i) {
        if (i == 0) {
            return a(mVar);
        }
        if (i == 1) {
            return b(mVar);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public static d b(RecyclerView.m mVar) {
        return new b(mVar);
    }

    public abstract int a();

    public abstract int a(View view);

    public abstract int b();

    public abstract int b(View view);

    public abstract int c();

    public abstract int c(View view);

    public abstract int d();

    public abstract int d(View view);

    public abstract int e();

    public abstract int e(View view);

    public abstract int f();

    public abstract int f(View view);

    public abstract int g();

    public int h() {
        if (Integer.MIN_VALUE == this.f7803b) {
            return 0;
        }
        return g() - this.f7803b;
    }

    public abstract int i();

    public void j() {
        this.f7803b = g();
    }

    private d(RecyclerView.m mVar) {
        this.f7803b = Integer.MIN_VALUE;
        this.f7804c = new Rect();
        this.f7802a = mVar;
    }

    public static d a(RecyclerView.m mVar) {
        return new a(mVar);
    }
}
