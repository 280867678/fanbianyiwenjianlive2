package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.o */
/* loaded from: classes.dex */
public abstract class AbstractC0771o {

    /* renamed from: a */
    protected final RecyclerView.LayoutManager f3897a;

    /* renamed from: b */
    private int f3898b;

    /* renamed from: c */
    final Rect f3899c;

    /* renamed from: androidx.recyclerview.widget.o$a */
    /* loaded from: classes.dex */
    public class C0772a extends AbstractC0771o {
        C0772a(RecyclerView.LayoutManager layoutManager) {
            super(layoutManager, null);
        }

        @Override // androidx.recyclerview.widget.AbstractC0771o
        /* renamed from: d */
        public int mo24150d(View view) {
            return this.f3897a.m24655e0(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0691p) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0771o
        /* renamed from: e */
        public int mo24149e(View view) {
            RecyclerView.C0691p c0691p = (RecyclerView.C0691p) view.getLayoutParams();
            return this.f3897a.m24656d0(view) + ((ViewGroup.MarginLayoutParams) c0691p).leftMargin + ((ViewGroup.MarginLayoutParams) c0691p).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0771o
        /* renamed from: f */
        public int mo24148f(View view) {
            RecyclerView.C0691p c0691p = (RecyclerView.C0691p) view.getLayoutParams();
            return this.f3897a.m24657c0(view) + ((ViewGroup.MarginLayoutParams) c0691p).topMargin + ((ViewGroup.MarginLayoutParams) c0691p).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0771o
        /* renamed from: g */
        public int mo24147g(View view) {
            return this.f3897a.m24658b0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0691p) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0771o
        /* renamed from: h */
        public int mo24146h() {
            return this.f3897a.m24621v0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0771o
        /* renamed from: i */
        public int mo24145i() {
            return this.f3897a.m24621v0() - this.f3897a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.AbstractC0771o
        /* renamed from: j */
        public int mo24144j() {
            return this.f3897a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.AbstractC0771o
        /* renamed from: k */
        public int mo24143k() {
            return this.f3897a.m24619w0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0771o
        /* renamed from: l */
        public int mo24142l() {
            return this.f3897a.m24651i0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0771o
        /* renamed from: m */
        public int mo24141m() {
            return this.f3897a.getPaddingLeft();
        }

        @Override // androidx.recyclerview.widget.AbstractC0771o
        /* renamed from: n */
        public int mo24140n() {
            return (this.f3897a.m24621v0() - this.f3897a.getPaddingLeft()) - this.f3897a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.AbstractC0771o
        /* renamed from: p */
        public int mo24139p(View view) {
            this.f3897a.m24623u0(view, true, this.f3899c);
            return this.f3899c.right;
        }

        @Override // androidx.recyclerview.widget.AbstractC0771o
        /* renamed from: q */
        public int mo24138q(View view) {
            this.f3897a.m24623u0(view, true, this.f3899c);
            return this.f3899c.left;
        }

        @Override // androidx.recyclerview.widget.AbstractC0771o
        /* renamed from: r */
        public void mo24137r(int i) {
            this.f3897a.mo24476L0(i);
        }
    }

    /* renamed from: androidx.recyclerview.widget.o$b */
    /* loaded from: classes.dex */
    public class C0773b extends AbstractC0771o {
        C0773b(RecyclerView.LayoutManager layoutManager) {
            super(layoutManager, null);
        }

        @Override // androidx.recyclerview.widget.AbstractC0771o
        /* renamed from: d */
        public int mo24150d(View view) {
            return this.f3897a.m24661Z(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0691p) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0771o
        /* renamed from: e */
        public int mo24149e(View view) {
            RecyclerView.C0691p c0691p = (RecyclerView.C0691p) view.getLayoutParams();
            return this.f3897a.m24657c0(view) + ((ViewGroup.MarginLayoutParams) c0691p).topMargin + ((ViewGroup.MarginLayoutParams) c0691p).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0771o
        /* renamed from: f */
        public int mo24148f(View view) {
            RecyclerView.C0691p c0691p = (RecyclerView.C0691p) view.getLayoutParams();
            return this.f3897a.m24656d0(view) + ((ViewGroup.MarginLayoutParams) c0691p).leftMargin + ((ViewGroup.MarginLayoutParams) c0691p).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0771o
        /* renamed from: g */
        public int mo24147g(View view) {
            return this.f3897a.m24654f0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0691p) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0771o
        /* renamed from: h */
        public int mo24146h() {
            return this.f3897a.m24652h0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0771o
        /* renamed from: i */
        public int mo24145i() {
            return this.f3897a.m24652h0() - this.f3897a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.AbstractC0771o
        /* renamed from: j */
        public int mo24144j() {
            return this.f3897a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.AbstractC0771o
        /* renamed from: k */
        public int mo24143k() {
            return this.f3897a.m24651i0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0771o
        /* renamed from: l */
        public int mo24142l() {
            return this.f3897a.m24619w0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0771o
        /* renamed from: m */
        public int mo24141m() {
            return this.f3897a.getPaddingTop();
        }

        @Override // androidx.recyclerview.widget.AbstractC0771o
        /* renamed from: n */
        public int mo24140n() {
            return (this.f3897a.m24652h0() - this.f3897a.getPaddingTop()) - this.f3897a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.AbstractC0771o
        /* renamed from: p */
        public int mo24139p(View view) {
            this.f3897a.m24623u0(view, true, this.f3899c);
            return this.f3899c.bottom;
        }

        @Override // androidx.recyclerview.widget.AbstractC0771o
        /* renamed from: q */
        public int mo24138q(View view) {
            this.f3897a.m24623u0(view, true, this.f3899c);
            return this.f3899c.top;
        }

        @Override // androidx.recyclerview.widget.AbstractC0771o
        /* renamed from: r */
        public void mo24137r(int i) {
            this.f3897a.mo24474M0(i);
        }
    }

    private AbstractC0771o(RecyclerView.LayoutManager layoutManager) {
        this.f3898b = Integer.MIN_VALUE;
        this.f3899c = new Rect();
        this.f3897a = layoutManager;
    }

    /* synthetic */ AbstractC0771o(RecyclerView.LayoutManager layoutManager, C0772a c0772a) {
        this(layoutManager);
    }

    /* renamed from: a */
    public static AbstractC0771o m24155a(RecyclerView.LayoutManager layoutManager) {
        return new C0772a(layoutManager);
    }

    /* renamed from: b */
    public static AbstractC0771o m24154b(RecyclerView.LayoutManager layoutManager, int i) {
        if (i != 0) {
            if (i != 1) {
                throw new IllegalArgumentException("invalid orientation");
            }
            return m24153c(layoutManager);
        }
        return m24155a(layoutManager);
    }

    /* renamed from: c */
    public static AbstractC0771o m24153c(RecyclerView.LayoutManager layoutManager) {
        return new C0773b(layoutManager);
    }

    /* renamed from: d */
    public abstract int mo24150d(View view);

    /* renamed from: e */
    public abstract int mo24149e(View view);

    /* renamed from: f */
    public abstract int mo24148f(View view);

    /* renamed from: g */
    public abstract int mo24147g(View view);

    /* renamed from: h */
    public abstract int mo24146h();

    /* renamed from: i */
    public abstract int mo24145i();

    /* renamed from: j */
    public abstract int mo24144j();

    /* renamed from: k */
    public abstract int mo24143k();

    /* renamed from: l */
    public abstract int mo24142l();

    /* renamed from: m */
    public abstract int mo24141m();

    /* renamed from: n */
    public abstract int mo24140n();

    /* renamed from: o */
    public int m24152o() {
        if (Integer.MIN_VALUE == this.f3898b) {
            return 0;
        }
        return mo24140n() - this.f3898b;
    }

    /* renamed from: p */
    public abstract int mo24139p(View view);

    /* renamed from: q */
    public abstract int mo24138q(View view);

    /* renamed from: r */
    public abstract void mo24137r(int i);

    /* renamed from: s */
    public void m24151s() {
        this.f3898b = mo24140n();
    }
}
