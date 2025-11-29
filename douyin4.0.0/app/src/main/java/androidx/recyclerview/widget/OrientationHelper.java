package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.y */
/* loaded from: classes.dex */
public abstract class OrientationHelper {

    /* renamed from: b */
    public static final int f8091b = 0;

    /* renamed from: c */
    public static final int f8092c = 1;

    /* renamed from: e */
    private static final int f8093e = Integer.MIN_VALUE;

    /* renamed from: a */
    protected final RecyclerView.AbstractC0938f f8094a;

    /* renamed from: d */
    final Rect f8095d;

    /* renamed from: f */
    private int f8096f;

    /* renamed from: a */
    public abstract int mo36013a(View view);

    /* renamed from: a */
    public abstract void mo36014a(int i);

    /* renamed from: a */
    public abstract void mo36012a(View view, int i);

    /* renamed from: b */
    public abstract int mo36011b(View view);

    /* renamed from: c */
    public abstract int mo36010c(View view);

    /* renamed from: d */
    public abstract int mo36009d();

    /* renamed from: d */
    public abstract int mo36008d(View view);

    /* renamed from: e */
    public abstract int mo36007e();

    /* renamed from: e */
    public abstract int mo36006e(View view);

    /* renamed from: f */
    public abstract int mo36005f();

    /* renamed from: f */
    public abstract int mo36004f(View view);

    /* renamed from: g */
    public abstract int mo36003g();

    /* renamed from: h */
    public abstract int mo36002h();

    /* renamed from: i */
    public abstract int mo36001i();

    /* renamed from: j */
    public abstract int mo36000j();

    private OrientationHelper(RecyclerView.AbstractC0938f fVar) {
        this.f8096f = Integer.MIN_VALUE;
        this.f8095d = new Rect();
        this.f8094a = fVar;
    }

    /* renamed from: a */
    public RecyclerView.AbstractC0938f m36020a() {
        return this.f8094a;
    }

    /* renamed from: b */
    public void m36017b() {
        this.f8096f = mo36003g();
    }

    /* renamed from: c */
    public int m36015c() {
        if (Integer.MIN_VALUE == this.f8096f) {
            return 0;
        }
        return mo36003g() - this.f8096f;
    }

    /* renamed from: a */
    public static OrientationHelper m36018a(RecyclerView.AbstractC0938f fVar, int i) {
        switch (i) {
            case 0:
                return m36019a(fVar);
            case 1:
                return m36016b(fVar);
            default:
                throw new IllegalArgumentException("invalid orientation");
        }
    }

    /* renamed from: a */
    public static OrientationHelper m36019a(RecyclerView.AbstractC0938f fVar) {
        return new OrientationHelper(fVar) { // from class: androidx.recyclerview.widget.y.1
            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: e */
            public int mo36007e() {
                return this.f8094a.getWidth() - this.f8094a.getPaddingRight();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: f */
            public int mo36005f() {
                return this.f8094a.getWidth();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: a */
            public void mo36014a(int i) {
                this.f8094a.offsetChildrenHorizontal(i);
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: d */
            public int mo36009d() {
                return this.f8094a.getPaddingLeft();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: e */
            public int mo36006e(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.f8094a.getDecoratedMeasuredWidth(view) + layoutParams.leftMargin + layoutParams.rightMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: f */
            public int mo36004f(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.f8094a.getDecoratedMeasuredHeight(view) + layoutParams.topMargin + layoutParams.bottomMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: b */
            public int mo36011b(View view) {
                return this.f8094a.getDecoratedRight(view) + ((RecyclerView.LayoutParams) view.getLayoutParams()).rightMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: a */
            public int mo36013a(View view) {
                return this.f8094a.getDecoratedLeft(view) - ((RecyclerView.LayoutParams) view.getLayoutParams()).leftMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: c */
            public int mo36010c(View view) {
                this.f8094a.getTransformedBoundingBox(view, true, this.f8095d);
                return this.f8095d.right;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: d */
            public int mo36008d(View view) {
                this.f8094a.getTransformedBoundingBox(view, true, this.f8095d);
                return this.f8095d.left;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: g */
            public int mo36003g() {
                return (this.f8094a.getWidth() - this.f8094a.getPaddingLeft()) - this.f8094a.getPaddingRight();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: a */
            public void mo36012a(View view, int i) {
                view.offsetLeftAndRight(i);
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: h */
            public int mo36002h() {
                return this.f8094a.getPaddingRight();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: i */
            public int mo36001i() {
                return this.f8094a.getWidthMode();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: j */
            public int mo36000j() {
                return this.f8094a.getHeightMode();
            }
        };
    }

    /* renamed from: b */
    public static OrientationHelper m36016b(RecyclerView.AbstractC0938f fVar) {
        return new OrientationHelper(fVar) { // from class: androidx.recyclerview.widget.y.2
            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: e */
            public int mo36007e() {
                return this.f8094a.getHeight() - this.f8094a.getPaddingBottom();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: f */
            public int mo36005f() {
                return this.f8094a.getHeight();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: a */
            public void mo36014a(int i) {
                this.f8094a.offsetChildrenVertical(i);
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: d */
            public int mo36009d() {
                return this.f8094a.getPaddingTop();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: e */
            public int mo36006e(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.f8094a.getDecoratedMeasuredHeight(view) + layoutParams.topMargin + layoutParams.bottomMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: f */
            public int mo36004f(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.f8094a.getDecoratedMeasuredWidth(view) + layoutParams.leftMargin + layoutParams.rightMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: b */
            public int mo36011b(View view) {
                return this.f8094a.getDecoratedBottom(view) + ((RecyclerView.LayoutParams) view.getLayoutParams()).bottomMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: a */
            public int mo36013a(View view) {
                return this.f8094a.getDecoratedTop(view) - ((RecyclerView.LayoutParams) view.getLayoutParams()).topMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: c */
            public int mo36010c(View view) {
                this.f8094a.getTransformedBoundingBox(view, true, this.f8095d);
                return this.f8095d.bottom;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: d */
            public int mo36008d(View view) {
                this.f8094a.getTransformedBoundingBox(view, true, this.f8095d);
                return this.f8095d.top;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: g */
            public int mo36003g() {
                return (this.f8094a.getHeight() - this.f8094a.getPaddingTop()) - this.f8094a.getPaddingBottom();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: a */
            public void mo36012a(View view, int i) {
                view.offsetTopAndBottom(i);
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: h */
            public int mo36002h() {
                return this.f8094a.getPaddingBottom();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: i */
            public int mo36001i() {
                return this.f8094a.getHeightMode();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: j */
            public int mo36000j() {
                return this.f8094a.getWidthMode();
            }
        };
    }
}
