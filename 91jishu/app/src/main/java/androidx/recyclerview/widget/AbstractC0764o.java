package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.o */
/* loaded from: classes.dex */
public abstract class AbstractC0764o {

    /* renamed from: a */
    protected final RecyclerView.LayoutManager f3852a;

    /* renamed from: b */
    private int f3853b;

    /* renamed from: c */
    final Rect f3854c;

    /* renamed from: androidx.recyclerview.widget.o$a */
    /* loaded from: classes.dex */
    public class C0765a extends AbstractC0764o {
        C0765a(RecyclerView.LayoutManager layoutManager) {
            super(layoutManager, null);
        }

        @Override // androidx.recyclerview.widget.AbstractC0764o
        /* renamed from: d */
        public int mo23148d(View view) {
            return this.f3852a.m23621e0(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0691p) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0764o
        /* renamed from: e */
        public int mo23147e(View view) {
            RecyclerView.C0691p c0691p = (RecyclerView.C0691p) view.getLayoutParams();
            return this.f3852a.m23622d0(view) + ((ViewGroup.MarginLayoutParams) c0691p).leftMargin + ((ViewGroup.MarginLayoutParams) c0691p).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0764o
        /* renamed from: f */
        public int mo23146f(View view) {
            RecyclerView.C0691p c0691p = (RecyclerView.C0691p) view.getLayoutParams();
            return this.f3852a.m23623c0(view) + ((ViewGroup.MarginLayoutParams) c0691p).topMargin + ((ViewGroup.MarginLayoutParams) c0691p).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0764o
        /* renamed from: g */
        public int mo23145g(View view) {
            return this.f3852a.m23624b0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0691p) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0764o
        /* renamed from: h */
        public int mo23144h() {
            return this.f3852a.m23587v0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0764o
        /* renamed from: i */
        public int mo23143i() {
            return this.f3852a.m23587v0() - this.f3852a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.AbstractC0764o
        /* renamed from: j */
        public int mo23142j() {
            return this.f3852a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.AbstractC0764o
        /* renamed from: k */
        public int mo23141k() {
            return this.f3852a.m23585w0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0764o
        /* renamed from: l */
        public int mo23140l() {
            return this.f3852a.m23617i0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0764o
        /* renamed from: m */
        public int mo23139m() {
            return this.f3852a.getPaddingLeft();
        }

        @Override // androidx.recyclerview.widget.AbstractC0764o
        /* renamed from: n */
        public int mo23138n() {
            return (this.f3852a.m23587v0() - this.f3852a.getPaddingLeft()) - this.f3852a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.AbstractC0764o
        /* renamed from: p */
        public int mo23137p(View view) {
            this.f3852a.m23589u0(view, true, this.f3854c);
            return this.f3854c.right;
        }

        @Override // androidx.recyclerview.widget.AbstractC0764o
        /* renamed from: q */
        public int mo23136q(View view) {
            this.f3852a.m23589u0(view, true, this.f3854c);
            return this.f3854c.left;
        }

        @Override // androidx.recyclerview.widget.AbstractC0764o
        /* renamed from: r */
        public void mo23135r(int i) {
            this.f3852a.mo23442L0(i);
        }
    }

    /* renamed from: androidx.recyclerview.widget.o$b */
    /* loaded from: classes.dex */
    public class C0766b extends AbstractC0764o {
        C0766b(RecyclerView.LayoutManager layoutManager) {
            super(layoutManager, null);
        }

        @Override // androidx.recyclerview.widget.AbstractC0764o
        /* renamed from: d */
        public int mo23148d(View view) {
            return this.f3852a.m23627Z(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0691p) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0764o
        /* renamed from: e */
        public int mo23147e(View view) {
            RecyclerView.C0691p c0691p = (RecyclerView.C0691p) view.getLayoutParams();
            return this.f3852a.m23623c0(view) + ((ViewGroup.MarginLayoutParams) c0691p).topMargin + ((ViewGroup.MarginLayoutParams) c0691p).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0764o
        /* renamed from: f */
        public int mo23146f(View view) {
            RecyclerView.C0691p c0691p = (RecyclerView.C0691p) view.getLayoutParams();
            return this.f3852a.m23622d0(view) + ((ViewGroup.MarginLayoutParams) c0691p).leftMargin + ((ViewGroup.MarginLayoutParams) c0691p).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0764o
        /* renamed from: g */
        public int mo23145g(View view) {
            return this.f3852a.m23620f0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0691p) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0764o
        /* renamed from: h */
        public int mo23144h() {
            return this.f3852a.m23618h0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0764o
        /* renamed from: i */
        public int mo23143i() {
            return this.f3852a.m23618h0() - this.f3852a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.AbstractC0764o
        /* renamed from: j */
        public int mo23142j() {
            return this.f3852a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.AbstractC0764o
        /* renamed from: k */
        public int mo23141k() {
            return this.f3852a.m23617i0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0764o
        /* renamed from: l */
        public int mo23140l() {
            return this.f3852a.m23585w0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0764o
        /* renamed from: m */
        public int mo23139m() {
            return this.f3852a.getPaddingTop();
        }

        @Override // androidx.recyclerview.widget.AbstractC0764o
        /* renamed from: n */
        public int mo23138n() {
            return (this.f3852a.m23618h0() - this.f3852a.getPaddingTop()) - this.f3852a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.AbstractC0764o
        /* renamed from: p */
        public int mo23137p(View view) {
            this.f3852a.m23589u0(view, true, this.f3854c);
            return this.f3854c.bottom;
        }

        @Override // androidx.recyclerview.widget.AbstractC0764o
        /* renamed from: q */
        public int mo23136q(View view) {
            this.f3852a.m23589u0(view, true, this.f3854c);
            return this.f3854c.top;
        }

        @Override // androidx.recyclerview.widget.AbstractC0764o
        /* renamed from: r */
        public void mo23135r(int i) {
            this.f3852a.mo23440M0(i);
        }
    }

    private AbstractC0764o(RecyclerView.LayoutManager layoutManager) {
        this.f3853b = Integer.MIN_VALUE;
        this.f3854c = new Rect();
        this.f3852a = layoutManager;
    }

    /* synthetic */ AbstractC0764o(RecyclerView.LayoutManager layoutManager, C0765a c0765a) {
        this(layoutManager);
    }

    /* renamed from: a */
    public static AbstractC0764o m23153a(RecyclerView.LayoutManager layoutManager) {
        return new C0765a(layoutManager);
    }

    /* renamed from: b */
    public static AbstractC0764o m23152b(RecyclerView.LayoutManager layoutManager, int i) {
        if (i != 0) {
            if (i != 1) {
                throw new IllegalArgumentException("invalid orientation");
            }
            return m23151c(layoutManager);
        }
        return m23153a(layoutManager);
    }

    /* renamed from: c */
    public static AbstractC0764o m23151c(RecyclerView.LayoutManager layoutManager) {
        return new C0766b(layoutManager);
    }

    /* renamed from: d */
    public abstract int mo23148d(View view);

    /* renamed from: e */
    public abstract int mo23147e(View view);

    /* renamed from: f */
    public abstract int mo23146f(View view);

    /* renamed from: g */
    public abstract int mo23145g(View view);

    /* renamed from: h */
    public abstract int mo23144h();

    /* renamed from: i */
    public abstract int mo23143i();

    /* renamed from: j */
    public abstract int mo23142j();

    /* renamed from: k */
    public abstract int mo23141k();

    /* renamed from: l */
    public abstract int mo23140l();

    /* renamed from: m */
    public abstract int mo23139m();

    /* renamed from: n */
    public abstract int mo23138n();

    /* renamed from: o */
    public int m23150o() {
        if (Integer.MIN_VALUE == this.f3853b) {
            return 0;
        }
        return mo23138n() - this.f3853b;
    }

    /* renamed from: p */
    public abstract int mo23137p(View view);

    /* renamed from: q */
    public abstract int mo23136q(View view);

    /* renamed from: r */
    public abstract void mo23135r(int i);

    /* renamed from: s */
    public void m23149s() {
        this.f3853b = mo23138n();
    }
}
