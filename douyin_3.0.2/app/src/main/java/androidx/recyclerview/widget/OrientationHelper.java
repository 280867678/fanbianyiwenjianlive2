package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.w */
/* loaded from: classes.dex */
public abstract class OrientationHelper {

    /* renamed from: b */
    public static final int f6797b = 0;

    /* renamed from: c */
    public static final int f6798c = 1;

    /* renamed from: e */
    private static final int f6799e = Integer.MIN_VALUE;

    /* renamed from: a */
    protected final RecyclerView.AbstractC0811g f6800a;

    /* renamed from: d */
    final Rect f6801d;

    /* renamed from: f */
    private int f6802f;

    /* renamed from: a */
    public abstract int mo31977a(View view);

    /* renamed from: a */
    public abstract void mo31978a(int i);

    /* renamed from: a */
    public abstract void mo31976a(View view, int i);

    /* renamed from: b */
    public abstract int mo31975b(View view);

    /* renamed from: c */
    public abstract int mo31974c(View view);

    /* renamed from: d */
    public abstract int mo31973d();

    /* renamed from: d */
    public abstract int mo31972d(View view);

    /* renamed from: e */
    public abstract int mo31971e();

    /* renamed from: e */
    public abstract int mo31970e(View view);

    /* renamed from: f */
    public abstract int mo31969f();

    /* renamed from: f */
    public abstract int mo31968f(View view);

    /* renamed from: g */
    public abstract int mo31967g();

    /* renamed from: h */
    public abstract int mo31966h();

    /* renamed from: i */
    public abstract int mo31965i();

    /* renamed from: j */
    public abstract int mo31964j();

    private OrientationHelper(RecyclerView.AbstractC0811g gVar) {
        this.f6802f = Integer.MIN_VALUE;
        this.f6801d = new Rect();
        this.f6800a = gVar;
    }

    /* renamed from: a */
    public RecyclerView.AbstractC0811g m31984a() {
        return this.f6800a;
    }

    /* renamed from: b */
    public void m31981b() {
        this.f6802f = mo31967g();
    }

    /* renamed from: c */
    public int m31979c() {
        if (Integer.MIN_VALUE == this.f6802f) {
            return 0;
        }
        return mo31967g() - this.f6802f;
    }

    /* renamed from: a */
    public static OrientationHelper m31982a(RecyclerView.AbstractC0811g gVar, int i) {
        switch (i) {
            case 0:
                return m31983a(gVar);
            case 1:
                return m31980b(gVar);
            default:
                throw new IllegalArgumentException("invalid orientation");
        }
    }

    /* renamed from: a */
    public static OrientationHelper m31983a(RecyclerView.AbstractC0811g gVar) {
        return new OrientationHelper(gVar) { // from class: androidx.recyclerview.widget.w.1
            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: e */
            public int mo31971e() {
                return this.f6800a.m32822J() - this.f6800a.m32818N();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: f */
            public int mo31969f() {
                return this.f6800a.m32822J();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: a */
            public void mo31978a(int i) {
                this.f6800a.mo32503k(i);
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: d */
            public int mo31973d() {
                return this.f6800a.m32820L();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: e */
            public int mo31970e(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.f6800a.m32728m(view) + layoutParams.leftMargin + layoutParams.rightMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: f */
            public int mo31968f(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.f6800a.m32727n(view) + layoutParams.topMargin + layoutParams.bottomMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: b */
            public int mo31975b(View view) {
                return this.f6800a.m32724q(view) + ((RecyclerView.LayoutParams) view.getLayoutParams()).rightMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: a */
            public int mo31977a(View view) {
                return this.f6800a.m32726o(view) - ((RecyclerView.LayoutParams) view.getLayoutParams()).leftMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: c */
            public int mo31974c(View view) {
                this.f6800a.m32787a(view, true, this.f6801d);
                return this.f6801d.right;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: d */
            public int mo31972d(View view) {
                this.f6800a.m32787a(view, true, this.f6801d);
                return this.f6801d.left;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: g */
            public int mo31967g() {
                return (this.f6800a.m32822J() - this.f6800a.m32820L()) - this.f6800a.m32818N();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: a */
            public void mo31976a(View view, int i) {
                view.offsetLeftAndRight(i);
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: h */
            public int mo31966h() {
                return this.f6800a.m32818N();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: i */
            public int mo31965i() {
                return this.f6800a.m32824H();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: j */
            public int mo31964j() {
                return this.f6800a.m32823I();
            }
        };
    }

    /* renamed from: b */
    public static OrientationHelper m31980b(RecyclerView.AbstractC0811g gVar) {
        return new OrientationHelper(gVar) { // from class: androidx.recyclerview.widget.w.2
            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: e */
            public int mo31971e() {
                return this.f6800a.m32821K() - this.f6800a.m32817O();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: f */
            public int mo31969f() {
                return this.f6800a.m32821K();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: a */
            public void mo31978a(int i) {
                this.f6800a.mo32501l(i);
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: d */
            public int mo31973d() {
                return this.f6800a.m32819M();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: e */
            public int mo31970e(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.f6800a.m32727n(view) + layoutParams.topMargin + layoutParams.bottomMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: f */
            public int mo31968f(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.f6800a.m32728m(view) + layoutParams.leftMargin + layoutParams.rightMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: b */
            public int mo31975b(View view) {
                return this.f6800a.m32723r(view) + ((RecyclerView.LayoutParams) view.getLayoutParams()).bottomMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: a */
            public int mo31977a(View view) {
                return this.f6800a.m32725p(view) - ((RecyclerView.LayoutParams) view.getLayoutParams()).topMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: c */
            public int mo31974c(View view) {
                this.f6800a.m32787a(view, true, this.f6801d);
                return this.f6801d.bottom;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: d */
            public int mo31972d(View view) {
                this.f6800a.m32787a(view, true, this.f6801d);
                return this.f6801d.top;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: g */
            public int mo31967g() {
                return (this.f6800a.m32821K() - this.f6800a.m32819M()) - this.f6800a.m32817O();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: a */
            public void mo31976a(View view, int i) {
                view.offsetTopAndBottom(i);
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: h */
            public int mo31966h() {
                return this.f6800a.m32817O();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: i */
            public int mo31965i() {
                return this.f6800a.m32823I();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: j */
            public int mo31964j() {
                return this.f6800a.m32824H();
            }
        };
    }
}
