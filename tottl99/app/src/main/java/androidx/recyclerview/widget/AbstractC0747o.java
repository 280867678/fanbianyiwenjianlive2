package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.o */
/* loaded from: classes.dex */
public abstract class AbstractC0747o {

    /* renamed from: a */
    protected final RecyclerView.LayoutManager f3846a;

    /* renamed from: b */
    private int f3847b;

    /* renamed from: c */
    final Rect f3848c;

    /* renamed from: androidx.recyclerview.widget.o$a */
    /* loaded from: classes.dex */
    public class C0748a extends AbstractC0747o {
        C0748a(RecyclerView.LayoutManager layoutManager) {
            super(layoutManager, null);
        }

        @Override // androidx.recyclerview.widget.AbstractC0747o
        /* renamed from: d */
        public int mo4532d(View view) {
            return this.f3846a.mo3970e0(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0674p) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0747o
        /* renamed from: e */
        public int mo4533e(View view) {
            RecyclerView.C0674p c0674p = (RecyclerView.C0674p) view.getLayoutParams();
            return this.f3846a.mo3969d0(view) + ((ViewGroup.MarginLayoutParams) c0674p).leftMargin + ((ViewGroup.MarginLayoutParams) c0674p).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0747o
        /* renamed from: f */
        public int mo4534f(View view) {
            RecyclerView.C0674p c0674p = (RecyclerView.C0674p) view.getLayoutParams();
            return this.f3846a.mo3968c0(view) + ((ViewGroup.MarginLayoutParams) c0674p).topMargin + ((ViewGroup.MarginLayoutParams) c0674p).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0747o
        /* renamed from: g */
        public int mo4535g(View view) {
            return this.f3846a.mo3967b0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0674p) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0747o
        /* renamed from: h */
        public int mo4536h() {
            return this.f3846a.mo4010v0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0747o
        /* renamed from: i */
        public int mo4537i() {
            return this.f3846a.mo4010v0() - this.f3846a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.AbstractC0747o
        /* renamed from: j */
        public int mo4538j() {
            return this.f3846a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.AbstractC0747o
        /* renamed from: k */
        public int mo4539k() {
            return this.f3846a.mo4012w0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0747o
        /* renamed from: l */
        public int mo4540l() {
            return this.f3846a.mo3981i0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0747o
        /* renamed from: m */
        public int mo4541m() {
            return this.f3846a.getPaddingLeft();
        }

        @Override // androidx.recyclerview.widget.AbstractC0747o
        /* renamed from: n */
        public int mo4542n() {
            return (this.f3846a.mo4010v0() - this.f3846a.getPaddingLeft()) - this.f3846a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.AbstractC0747o
        /* renamed from: p */
        public int mo4544p(View view) {
            this.f3846a.mo4008u0(view, true, this.f3848c);
            return this.f3848c.right;
        }

        @Override // androidx.recyclerview.widget.AbstractC0747o
        /* renamed from: q */
        public int mo4545q(View view) {
            this.f3846a.mo4008u0(view, true, this.f3848c);
            return this.f3848c.left;
        }

        @Override // androidx.recyclerview.widget.AbstractC0747o
        /* renamed from: r */
        public void mo4546r(int i) {
            this.f3846a.mo3940L0(i);
        }
    }

    /* renamed from: androidx.recyclerview.widget.o$b */
    /* loaded from: classes.dex */
    public class C0749b extends AbstractC0747o {
        C0749b(RecyclerView.LayoutManager layoutManager) {
            super(layoutManager, null);
        }

        @Override // androidx.recyclerview.widget.AbstractC0747o
        /* renamed from: d */
        public int mo4532d(View view) {
            return this.f3846a.mo3964Z(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0674p) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0747o
        /* renamed from: e */
        public int mo4533e(View view) {
            RecyclerView.C0674p c0674p = (RecyclerView.C0674p) view.getLayoutParams();
            return this.f3846a.mo3968c0(view) + ((ViewGroup.MarginLayoutParams) c0674p).topMargin + ((ViewGroup.MarginLayoutParams) c0674p).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0747o
        /* renamed from: f */
        public int mo4534f(View view) {
            RecyclerView.C0674p c0674p = (RecyclerView.C0674p) view.getLayoutParams();
            return this.f3846a.mo3969d0(view) + ((ViewGroup.MarginLayoutParams) c0674p).leftMargin + ((ViewGroup.MarginLayoutParams) c0674p).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0747o
        /* renamed from: g */
        public int mo4535g(View view) {
            return this.f3846a.mo3972f0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0674p) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0747o
        /* renamed from: h */
        public int mo4536h() {
            return this.f3846a.mo3980h0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0747o
        /* renamed from: i */
        public int mo4537i() {
            return this.f3846a.mo3980h0() - this.f3846a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.AbstractC0747o
        /* renamed from: j */
        public int mo4538j() {
            return this.f3846a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.AbstractC0747o
        /* renamed from: k */
        public int mo4539k() {
            return this.f3846a.mo3981i0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0747o
        /* renamed from: l */
        public int mo4540l() {
            return this.f3846a.mo4012w0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0747o
        /* renamed from: m */
        public int mo4541m() {
            return this.f3846a.getPaddingTop();
        }

        @Override // androidx.recyclerview.widget.AbstractC0747o
        /* renamed from: n */
        public int mo4542n() {
            return (this.f3846a.mo3980h0() - this.f3846a.getPaddingTop()) - this.f3846a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.AbstractC0747o
        /* renamed from: p */
        public int mo4544p(View view) {
            this.f3846a.mo4008u0(view, true, this.f3848c);
            return this.f3848c.bottom;
        }

        @Override // androidx.recyclerview.widget.AbstractC0747o
        /* renamed from: q */
        public int mo4545q(View view) {
            this.f3846a.mo4008u0(view, true, this.f3848c);
            return this.f3848c.top;
        }

        @Override // androidx.recyclerview.widget.AbstractC0747o
        /* renamed from: r */
        public void mo4546r(int i) {
            this.f3846a.mo3943M0(i);
        }
    }

    private AbstractC0747o(RecyclerView.LayoutManager layoutManager) {
        this.f3847b = Integer.MIN_VALUE;
        this.f3848c = new Rect();
        this.f3846a = layoutManager;
    }

    /* synthetic */ AbstractC0747o(RecyclerView.LayoutManager layoutManager, C0748a c0748a) {
        this(layoutManager);
    }

    /* renamed from: a */
    public static AbstractC0747o m4311a(RecyclerView.LayoutManager layoutManager) {
        return new C0748a(layoutManager);
    }

    /* renamed from: b */
    public static AbstractC0747o m4312b(RecyclerView.LayoutManager layoutManager, int i) {
        if (i != 0) {
            if (i != 1) {
                throw new IllegalArgumentException("invalid orientation");
            }
            return m4313c(layoutManager);
        }
        return m4311a(layoutManager);
    }

    /* renamed from: c */
    public static AbstractC0747o m4313c(RecyclerView.LayoutManager layoutManager) {
        return new C0749b(layoutManager);
    }

    /* renamed from: d */
    public abstract int mo4532d(View view);

    /* renamed from: e */
    public abstract int mo4533e(View view);

    /* renamed from: f */
    public abstract int mo4534f(View view);

    /* renamed from: g */
    public abstract int mo4535g(View view);

    /* renamed from: h */
    public abstract int mo4536h();

    /* renamed from: i */
    public abstract int mo4537i();

    /* renamed from: j */
    public abstract int mo4538j();

    /* renamed from: k */
    public abstract int mo4539k();

    /* renamed from: l */
    public abstract int mo4540l();

    /* renamed from: m */
    public abstract int mo4541m();

    /* renamed from: n */
    public abstract int mo4542n();

    /* renamed from: o */
    public int mo4543o() {
        if (Integer.MIN_VALUE == this.f3847b) {
            return 0;
        }
        return mo4542n() - this.f3847b;
    }

    /* renamed from: p */
    public abstract int mo4544p(View view);

    /* renamed from: q */
    public abstract int mo4545q(View view);

    /* renamed from: r */
    public abstract void mo4546r(int i);

    /* renamed from: s */
    public void mo4547s() {
        this.f3847b = mo4542n();
    }
}
