package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: OrientationHelper.java */
/* loaded from: classes.dex */
public abstract class y {

    /* renamed from: d  reason: collision with root package name */
    private static final int f1785d = Integer.MIN_VALUE;
    public static final int e = 0;
    public static final int f = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final RecyclerView.m f1786a;

    /* renamed from: b  reason: collision with root package name */
    private int f1787b;

    /* renamed from: c  reason: collision with root package name */
    final Rect f1788c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OrientationHelper.java */
    /* loaded from: classes.dex */
    public class a extends y {
        a(RecyclerView.m mVar) {
            super(mVar, null);
        }

        @Override // androidx.recyclerview.widget.y
        public int a() {
            return this.f1786a.getWidth();
        }

        @Override // androidx.recyclerview.widget.y
        public int b() {
            return this.f1786a.getWidth() - this.f1786a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.y
        public int c(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.f1786a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.y
        public int d(View view) {
            return this.f1786a.getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.y
        public int e(View view) {
            this.f1786a.getTransformedBoundingBox(view, true, this.f1788c);
            return this.f1788c.right;
        }

        @Override // androidx.recyclerview.widget.y
        public int f(View view) {
            this.f1786a.getTransformedBoundingBox(view, true, this.f1788c);
            return this.f1788c.left;
        }

        @Override // androidx.recyclerview.widget.y
        public int g() {
            return this.f1786a.getPaddingLeft();
        }

        @Override // androidx.recyclerview.widget.y
        public int h() {
            return (this.f1786a.getWidth() - this.f1786a.getPaddingLeft()) - this.f1786a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.y
        public void a(int i) {
            this.f1786a.offsetChildrenHorizontal(i);
        }

        @Override // androidx.recyclerview.widget.y
        public int b(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.f1786a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        }

        @Override // androidx.recyclerview.widget.y
        public int a(View view) {
            return this.f1786a.getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.y
        public int c() {
            return this.f1786a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.y
        public int e() {
            return this.f1786a.getWidthMode();
        }

        @Override // androidx.recyclerview.widget.y
        public int f() {
            return this.f1786a.getHeightMode();
        }

        @Override // androidx.recyclerview.widget.y
        public void a(View view, int i) {
            view.offsetLeftAndRight(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OrientationHelper.java */
    /* loaded from: classes.dex */
    public class b extends y {
        b(RecyclerView.m mVar) {
            super(mVar, null);
        }

        @Override // androidx.recyclerview.widget.y
        public int a() {
            return this.f1786a.getHeight();
        }

        @Override // androidx.recyclerview.widget.y
        public int b() {
            return this.f1786a.getHeight() - this.f1786a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.y
        public int c(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.f1786a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        }

        @Override // androidx.recyclerview.widget.y
        public int d(View view) {
            return this.f1786a.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.y
        public int e(View view) {
            this.f1786a.getTransformedBoundingBox(view, true, this.f1788c);
            return this.f1788c.bottom;
        }

        @Override // androidx.recyclerview.widget.y
        public int f(View view) {
            this.f1786a.getTransformedBoundingBox(view, true, this.f1788c);
            return this.f1788c.top;
        }

        @Override // androidx.recyclerview.widget.y
        public int g() {
            return this.f1786a.getPaddingTop();
        }

        @Override // androidx.recyclerview.widget.y
        public int h() {
            return (this.f1786a.getHeight() - this.f1786a.getPaddingTop()) - this.f1786a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.y
        public void a(int i) {
            this.f1786a.offsetChildrenVertical(i);
        }

        @Override // androidx.recyclerview.widget.y
        public int b(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.f1786a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.y
        public int a(View view) {
            return this.f1786a.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.y
        public int c() {
            return this.f1786a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.y
        public int e() {
            return this.f1786a.getHeightMode();
        }

        @Override // androidx.recyclerview.widget.y
        public int f() {
            return this.f1786a.getWidthMode();
        }

        @Override // androidx.recyclerview.widget.y
        public void a(View view, int i) {
            view.offsetTopAndBottom(i);
        }
    }

    /* synthetic */ y(RecyclerView.m mVar, a aVar) {
        this(mVar);
    }

    public static y a(RecyclerView.m mVar, int i) {
        if (i == 0) {
            return a(mVar);
        }
        if (i == 1) {
            return b(mVar);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public static y b(RecyclerView.m mVar) {
        return new b(mVar);
    }

    public abstract int a();

    public abstract int a(View view);

    public abstract void a(int i);

    public abstract void a(View view, int i);

    public abstract int b();

    public abstract int b(View view);

    public abstract int c();

    public abstract int c(View view);

    public abstract int d(View view);

    public RecyclerView.m d() {
        return this.f1786a;
    }

    public abstract int e();

    public abstract int e(View view);

    public abstract int f();

    public abstract int f(View view);

    public abstract int g();

    public abstract int h();

    public int i() {
        if (Integer.MIN_VALUE == this.f1787b) {
            return 0;
        }
        return h() - this.f1787b;
    }

    public void j() {
        this.f1787b = h();
    }

    private y(RecyclerView.m mVar) {
        this.f1787b = Integer.MIN_VALUE;
        this.f1788c = new Rect();
        this.f1786a = mVar;
    }

    public static y a(RecyclerView.m mVar) {
        return new a(mVar);
    }
}
