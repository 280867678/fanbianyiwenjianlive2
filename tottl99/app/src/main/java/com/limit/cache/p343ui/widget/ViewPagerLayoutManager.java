package com.limit.cache.p343ui.widget;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.AbstractC0747o;
import androidx.recyclerview.widget.C0750p;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.limit.cache.ui.widget.ViewPagerLayoutManager */
/* loaded from: classes.dex */
public class ViewPagerLayoutManager extends LinearLayoutManager {

    /* renamed from: K */
    private C0750p f22451K;

    /* renamed from: L */
    private AbstractC6116g f22452L;

    /* renamed from: M */
    private RecyclerView f22453M;

    /* renamed from: N */
    private int f22454N;

    /* renamed from: P */
    private AbstractC0747o f22456P;

    /* renamed from: O */
    private int f22455O = 1;

    /* renamed from: Q */
    private RecyclerView.AbstractC0675q f22457Q = new C6109a();

    /* renamed from: com.limit.cache.ui.widget.ViewPagerLayoutManager$a */
    /* loaded from: classes.dex */
    class C6109a implements RecyclerView.AbstractC0675q {
        C6109a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0675q
        /* renamed from: a */
        public void mo4193a(View view) {
            AbstractC6116g abstractC6116g;
            boolean z;
            if (ViewPagerLayoutManager.this.f22454N >= 0) {
                if (ViewPagerLayoutManager.this.f22452L == null) {
                    return;
                }
                abstractC6116g = ViewPagerLayoutManager.this.f22452L;
                z = true;
            } else if (ViewPagerLayoutManager.this.f22452L == null) {
                return;
            } else {
                abstractC6116g = ViewPagerLayoutManager.this.f22452L;
                z = false;
            }
            abstractC6116g.mo21372a(z, ViewPagerLayoutManager.this.mo3994o0(view));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0675q
        /* renamed from: b */
        public void mo4194b(View view) {
            if (ViewPagerLayoutManager.this.f22452L == null || ViewPagerLayoutManager.this.mo3956U() != 1) {
                return;
            }
            ViewPagerLayoutManager.this.f22452L.mo21373b();
        }
    }

    public ViewPagerLayoutManager(Context context, int i) {
        super(context, i, false);
        m26752a3();
    }

    /* renamed from: Z2 */
    private View m26751Z2(int i) {
        return mo3955T(i == -1 ? 0 : mo3956U() - 1);
    }

    /* renamed from: a3 */
    private void m26752a3() {
        this.f22451K = new C0750p();
        this.f22456P = AbstractC0747o.m4312b(this, mo3724y2());
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G1 */
    public int mo3648G1(int i, RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0) {
        this.f22454N = i;
        return super.mo3648G1(i, c0681v, c0652a0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: I1 */
    public int mo3649I1(int i, RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0) {
        this.f22454N = i;
        return super.mo3649I1(i, c0681v, c0652a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: P0 */
    public void mo3948P0(RecyclerView recyclerView) {
        super.mo3948P0(recyclerView);
        this.f22451K.mo4577b(recyclerView);
        this.f22453M = recyclerView;
        recyclerView.mo3843j(this.f22457Q);
    }

    /* renamed from: b3 */
    public void mo21957b3(AbstractC6116g abstractC6116g) {
        this.f22452L = abstractC6116g;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: g1 */
    public void mo3665g1(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0) {
        super.mo3665g1(c0681v, c0652a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: n1 */
    public void mo3992n1(int i) {
        boolean z = true;
        if (i != 0) {
            if (i != 1 && i != 2) {
                return;
            }
            this.f22451K.mo4550f(this);
            return;
        }
        View mo4550f = this.f22451K.mo4550f(this);
        if (mo4550f == null) {
            return;
        }
        int mo3994o0 = mo3994o0(mo4550f);
        if (this.f22452L == null || mo3956U() != 1) {
            return;
        }
        AbstractC6116g abstractC6116g = this.f22452L;
        boolean z2 = mo3994o0 == mo3983j0() - 1;
        if (mo3994o0 != 0) {
            z = false;
        }
        abstractC6116g.mo21374c(mo3994o0, z2, z);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: z */
    public void mo3725z(int i, int i2, RecyclerView.C0652a0 c0652a0, RecyclerView.LayoutManager.AbstractC0650c abstractC0650c) {
        super.mo3725z(i, i2, c0652a0, abstractC0650c);
        if (mo3724y2() != 0) {
            i = i2;
        }
        if (mo3956U() == 0 || i == 0) {
            return;
        }
        int i3 = i > 0 ? 1 : -1;
        View m26751Z2 = m26751Z2(i3);
        int mo3994o0 = mo3994o0(m26751Z2) + i3;
        if (i3 != 1) {
            return;
        }
        int mo4532d = this.f22456P.mo4532d(m26751Z2) - this.f22456P.mo4537i();
        for (int i4 = mo3994o0 + 1; i4 < this.f22455O + mo3994o0 + 1; i4++) {
            if (i4 >= 0 && i4 < c0652a0.mo4027b()) {
                abstractC0650c.mo4024a(i4, Math.max(0, mo4532d));
            }
        }
    }
}
