package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public abstract class OrientationHelper {

    /* renamed from: a */
    public final RecyclerView.LayoutManager f5256a;

    /* renamed from: b */
    public int f5257b;

    /* renamed from: c */
    public final Rect f5258c;

    /* renamed from: a */
    public static OrientationHelper m37615a(RecyclerView.LayoutManager layoutManager, int i) {
        if (i == 0) {
            return m37616a(layoutManager);
        }
        if (i == 1) {
            return m37614b(layoutManager);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    /* renamed from: b */
    public static OrientationHelper m37614b(RecyclerView.LayoutManager layoutManager) {
        return new OrientationHelper(layoutManager) { // from class: androidx.recyclerview.widget.OrientationHelper.2
            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: a */
            public int mo37611a() {
                return this.f5256a.m37316h();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: b */
            public int mo37608b() {
                return this.f5256a.m37316h() - this.f5256a.m37303n();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: c */
            public int mo37605c(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.f5256a.m37314h(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: d */
            public int mo37603d(View view) {
                return this.f5256a.m37310j(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: e */
            public int mo37601e(View view) {
                this.f5256a.m37367a(view, true, this.f5258c);
                return this.f5258c.bottom;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: f */
            public int mo37600f() {
                return this.f5256a.m37298q();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: g */
            public int mo37598g() {
                return (this.f5256a.m37316h() - this.f5256a.m37298q()) - this.f5256a.m37303n();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: a */
            public void mo37610a(int i) {
                this.f5256a.mo37073f(i);
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: b */
            public int mo37607b(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.f5256a.m37317g(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: f */
            public int mo37599f(View view) {
                this.f5256a.m37367a(view, true, this.f5258c);
                return this.f5258c.top;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: a */
            public int mo37609a(View view) {
                return this.f5256a.m37323e(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).bottomMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: c */
            public int mo37606c() {
                return this.f5256a.m37303n();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: d */
            public int mo37604d() {
                return this.f5256a.m37313i();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: e */
            public int mo37602e() {
                return this.f5256a.m37296s();
            }
        };
    }

    /* renamed from: a */
    public abstract int mo37611a();

    /* renamed from: a */
    public abstract int mo37609a(View view);

    /* renamed from: a */
    public abstract void mo37610a(int i);

    /* renamed from: b */
    public abstract int mo37608b();

    /* renamed from: b */
    public abstract int mo37607b(View view);

    /* renamed from: c */
    public abstract int mo37606c();

    /* renamed from: c */
    public abstract int mo37605c(View view);

    /* renamed from: d */
    public abstract int mo37604d();

    /* renamed from: d */
    public abstract int mo37603d(View view);

    /* renamed from: e */
    public abstract int mo37602e();

    /* renamed from: e */
    public abstract int mo37601e(View view);

    /* renamed from: f */
    public abstract int mo37600f();

    /* renamed from: f */
    public abstract int mo37599f(View view);

    /* renamed from: g */
    public abstract int mo37598g();

    /* renamed from: h */
    public int m37613h() {
        if (Integer.MIN_VALUE == this.f5257b) {
            return 0;
        }
        return mo37598g() - this.f5257b;
    }

    /* renamed from: i */
    public void m37612i() {
        this.f5257b = mo37598g();
    }

    public OrientationHelper(RecyclerView.LayoutManager layoutManager) {
        this.f5257b = Integer.MIN_VALUE;
        this.f5258c = new Rect();
        this.f5256a = layoutManager;
    }

    /* renamed from: a */
    public static OrientationHelper m37616a(RecyclerView.LayoutManager layoutManager) {
        return new OrientationHelper(layoutManager) { // from class: androidx.recyclerview.widget.OrientationHelper.1
            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: a */
            public int mo37611a() {
                return this.f5256a.m37297r();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: b */
            public int mo37608b() {
                return this.f5256a.m37297r() - this.f5256a.m37299p();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: c */
            public int mo37605c(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.f5256a.m37317g(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: d */
            public int mo37603d(View view) {
                return this.f5256a.m37320f(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: e */
            public int mo37601e(View view) {
                this.f5256a.m37367a(view, true, this.f5258c);
                return this.f5258c.right;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: f */
            public int mo37600f() {
                return this.f5256a.m37301o();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: g */
            public int mo37598g() {
                return (this.f5256a.m37297r() - this.f5256a.m37301o()) - this.f5256a.m37299p();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: a */
            public void mo37610a(int i) {
                this.f5256a.mo37076e(i);
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: b */
            public int mo37607b(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.f5256a.m37314h(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: f */
            public int mo37599f(View view) {
                this.f5256a.m37367a(view, true, this.f5258c);
                return this.f5258c.left;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: a */
            public int mo37609a(View view) {
                return this.f5256a.m37312i(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).rightMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: c */
            public int mo37606c() {
                return this.f5256a.m37299p();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: d */
            public int mo37604d() {
                return this.f5256a.m37296s();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* renamed from: e */
            public int mo37602e() {
                return this.f5256a.m37313i();
            }
        };
    }
}
