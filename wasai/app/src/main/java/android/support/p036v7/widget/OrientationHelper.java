package android.support.p036v7.widget;

import android.graphics.Rect;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;

/* renamed from: android.support.v7.widget.az */
/* loaded from: classes.dex */
public abstract class OrientationHelper {

    /* renamed from: a */
    protected final RecyclerView.AbstractC0658i f4017a;

    /* renamed from: b */
    final Rect f4018b;

    /* renamed from: c */
    private int f4019c;

    /* renamed from: a */
    public abstract int mo22148a(View view);

    /* renamed from: a */
    public abstract void mo22149a(int i);

    /* renamed from: b */
    public abstract int mo22147b(View view);

    /* renamed from: c */
    public abstract int mo22146c();

    /* renamed from: c */
    public abstract int mo22145c(View view);

    /* renamed from: d */
    public abstract int mo22144d();

    /* renamed from: d */
    public abstract int mo22143d(View view);

    /* renamed from: e */
    public abstract int mo22142e();

    /* renamed from: e */
    public abstract int mo22141e(View view);

    /* renamed from: f */
    public abstract int mo22140f();

    /* renamed from: f */
    public abstract int mo22139f(View view);

    /* renamed from: g */
    public abstract int mo22138g();

    /* renamed from: h */
    public abstract int mo22137h();

    /* renamed from: i */
    public abstract int mo22136i();

    private OrientationHelper(RecyclerView.AbstractC0658i iVar) {
        this.f4019c = Integer.MIN_VALUE;
        this.f4018b = new Rect();
        this.f4017a = iVar;
    }

    /* renamed from: a */
    public void m22154a() {
        this.f4019c = mo22140f();
    }

    /* renamed from: b */
    public int m22151b() {
        if (Integer.MIN_VALUE == this.f4019c) {
            return 0;
        }
        return mo22140f() - this.f4019c;
    }

    /* renamed from: a */
    public static OrientationHelper m22152a(RecyclerView.AbstractC0658i iVar, int i) {
        switch (i) {
            case 0:
                return m22153a(iVar);
            case 1:
                return m22150b(iVar);
            default:
                throw new IllegalArgumentException("invalid orientation");
        }
    }

    /* renamed from: a */
    public static OrientationHelper m22153a(RecyclerView.AbstractC0658i iVar) {
        return new OrientationHelper(iVar) { // from class: android.support.v7.widget.az.1
            @Override // android.support.p036v7.widget.OrientationHelper
            /* renamed from: d */
            public int mo22144d() {
                return this.f4017a.getWidth() - this.f4017a.getPaddingRight();
            }

            @Override // android.support.p036v7.widget.OrientationHelper
            /* renamed from: e */
            public int mo22142e() {
                return this.f4017a.getWidth();
            }

            @Override // android.support.p036v7.widget.OrientationHelper
            /* renamed from: a */
            public void mo22149a(int i) {
                this.f4017a.offsetChildrenHorizontal(i);
            }

            @Override // android.support.p036v7.widget.OrientationHelper
            /* renamed from: c */
            public int mo22146c() {
                return this.f4017a.getPaddingLeft();
            }

            @Override // android.support.p036v7.widget.OrientationHelper
            /* renamed from: e */
            public int mo22141e(View view) {
                RecyclerView.C0663j jVar = (RecyclerView.C0663j) view.getLayoutParams();
                return this.f4017a.getDecoratedMeasuredWidth(view) + jVar.leftMargin + jVar.rightMargin;
            }

            @Override // android.support.p036v7.widget.OrientationHelper
            /* renamed from: f */
            public int mo22139f(View view) {
                RecyclerView.C0663j jVar = (RecyclerView.C0663j) view.getLayoutParams();
                return this.f4017a.getDecoratedMeasuredHeight(view) + jVar.topMargin + jVar.bottomMargin;
            }

            @Override // android.support.p036v7.widget.OrientationHelper
            /* renamed from: b */
            public int mo22147b(View view) {
                return this.f4017a.getDecoratedRight(view) + ((RecyclerView.C0663j) view.getLayoutParams()).rightMargin;
            }

            @Override // android.support.p036v7.widget.OrientationHelper
            /* renamed from: a */
            public int mo22148a(View view) {
                return this.f4017a.getDecoratedLeft(view) - ((RecyclerView.C0663j) view.getLayoutParams()).leftMargin;
            }

            @Override // android.support.p036v7.widget.OrientationHelper
            /* renamed from: c */
            public int mo22145c(View view) {
                this.f4017a.getTransformedBoundingBox(view, true, this.f4018b);
                return this.f4018b.right;
            }

            @Override // android.support.p036v7.widget.OrientationHelper
            /* renamed from: d */
            public int mo22143d(View view) {
                this.f4017a.getTransformedBoundingBox(view, true, this.f4018b);
                return this.f4018b.left;
            }

            @Override // android.support.p036v7.widget.OrientationHelper
            /* renamed from: f */
            public int mo22140f() {
                return (this.f4017a.getWidth() - this.f4017a.getPaddingLeft()) - this.f4017a.getPaddingRight();
            }

            @Override // android.support.p036v7.widget.OrientationHelper
            /* renamed from: g */
            public int mo22138g() {
                return this.f4017a.getPaddingRight();
            }

            @Override // android.support.p036v7.widget.OrientationHelper
            /* renamed from: h */
            public int mo22137h() {
                return this.f4017a.getWidthMode();
            }

            @Override // android.support.p036v7.widget.OrientationHelper
            /* renamed from: i */
            public int mo22136i() {
                return this.f4017a.getHeightMode();
            }
        };
    }

    /* renamed from: b */
    public static OrientationHelper m22150b(RecyclerView.AbstractC0658i iVar) {
        return new OrientationHelper(iVar) { // from class: android.support.v7.widget.az.2
            @Override // android.support.p036v7.widget.OrientationHelper
            /* renamed from: d */
            public int mo22144d() {
                return this.f4017a.getHeight() - this.f4017a.getPaddingBottom();
            }

            @Override // android.support.p036v7.widget.OrientationHelper
            /* renamed from: e */
            public int mo22142e() {
                return this.f4017a.getHeight();
            }

            @Override // android.support.p036v7.widget.OrientationHelper
            /* renamed from: a */
            public void mo22149a(int i) {
                this.f4017a.offsetChildrenVertical(i);
            }

            @Override // android.support.p036v7.widget.OrientationHelper
            /* renamed from: c */
            public int mo22146c() {
                return this.f4017a.getPaddingTop();
            }

            @Override // android.support.p036v7.widget.OrientationHelper
            /* renamed from: e */
            public int mo22141e(View view) {
                RecyclerView.C0663j jVar = (RecyclerView.C0663j) view.getLayoutParams();
                return this.f4017a.getDecoratedMeasuredHeight(view) + jVar.topMargin + jVar.bottomMargin;
            }

            @Override // android.support.p036v7.widget.OrientationHelper
            /* renamed from: f */
            public int mo22139f(View view) {
                RecyclerView.C0663j jVar = (RecyclerView.C0663j) view.getLayoutParams();
                return this.f4017a.getDecoratedMeasuredWidth(view) + jVar.leftMargin + jVar.rightMargin;
            }

            @Override // android.support.p036v7.widget.OrientationHelper
            /* renamed from: b */
            public int mo22147b(View view) {
                return this.f4017a.getDecoratedBottom(view) + ((RecyclerView.C0663j) view.getLayoutParams()).bottomMargin;
            }

            @Override // android.support.p036v7.widget.OrientationHelper
            /* renamed from: a */
            public int mo22148a(View view) {
                return this.f4017a.getDecoratedTop(view) - ((RecyclerView.C0663j) view.getLayoutParams()).topMargin;
            }

            @Override // android.support.p036v7.widget.OrientationHelper
            /* renamed from: c */
            public int mo22145c(View view) {
                this.f4017a.getTransformedBoundingBox(view, true, this.f4018b);
                return this.f4018b.bottom;
            }

            @Override // android.support.p036v7.widget.OrientationHelper
            /* renamed from: d */
            public int mo22143d(View view) {
                this.f4017a.getTransformedBoundingBox(view, true, this.f4018b);
                return this.f4018b.top;
            }

            @Override // android.support.p036v7.widget.OrientationHelper
            /* renamed from: f */
            public int mo22140f() {
                return (this.f4017a.getHeight() - this.f4017a.getPaddingTop()) - this.f4017a.getPaddingBottom();
            }

            @Override // android.support.p036v7.widget.OrientationHelper
            /* renamed from: g */
            public int mo22138g() {
                return this.f4017a.getPaddingBottom();
            }

            @Override // android.support.p036v7.widget.OrientationHelper
            /* renamed from: h */
            public int mo22137h() {
                return this.f4017a.getHeightMode();
            }

            @Override // android.support.p036v7.widget.OrientationHelper
            /* renamed from: i */
            public int mo22136i() {
                return this.f4017a.getWidthMode();
            }
        };
    }
}
