package com.limit.cache.p348ui.widget;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.AbstractC0771o;
import androidx.recyclerview.widget.C0774p;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.limit.cache.ui.widget.ViewPagerLayoutManager */
/* loaded from: classes.dex */
public class ViewPagerLayoutManager extends LinearLayoutManager {

    /* renamed from: K */
    private C0774p f25349K;

    /* renamed from: L */
    private AbstractC6485g f25350L;

    /* renamed from: M */
    private RecyclerView f25351M;

    /* renamed from: N */
    private int f25352N;

    /* renamed from: P */
    private AbstractC0771o f25354P;

    /* renamed from: O */
    private int f25353O = 1;

    /* renamed from: Q */
    private RecyclerView.AbstractC0692q f25355Q = new C6477a();

    /* renamed from: com.limit.cache.ui.widget.ViewPagerLayoutManager$a */
    /* loaded from: classes.dex */
    class C6477a implements RecyclerView.AbstractC0692q {
        C6477a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0692q
        /* renamed from: a */
        public void mo5314a(View view) {
            AbstractC6485g abstractC6485g;
            boolean z;
            if (ViewPagerLayoutManager.this.f25352N >= 0) {
                if (ViewPagerLayoutManager.this.f25350L == null) {
                    return;
                }
                abstractC6485g = ViewPagerLayoutManager.this.f25350L;
                z = true;
            } else if (ViewPagerLayoutManager.this.f25350L == null) {
                return;
            } else {
                abstractC6485g = ViewPagerLayoutManager.this.f25350L;
                z = false;
            }
            abstractC6485g.mo5311a(z, ViewPagerLayoutManager.this.m24639o0(view));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0692q
        /* renamed from: b */
        public void mo5313b(View view) {
            if (ViewPagerLayoutManager.this.f25350L == null || ViewPagerLayoutManager.this.m24672U() != 1) {
                return;
            }
            ViewPagerLayoutManager.this.f25350L.mo5310b();
        }
    }

    public ViewPagerLayoutManager(Context context, int i) {
        super(context, i, false);
        m5319a3();
    }

    /* renamed from: Z2 */
    private View m5320Z2(int i) {
        return m24673T(i == -1 ? 0 : m24672U() - 1);
    }

    /* renamed from: a3 */
    private void m5319a3() {
        this.f25349K = new C0774p();
        this.f25354P = AbstractC0771o.m24154b(this, m24858y2());
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G1 */
    public int mo5325G1(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        this.f25352N = i;
        return super.mo5325G1(i, c0698v, c0669a0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: I1 */
    public int mo5324I1(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        this.f25352N = i;
        return super.mo5324I1(i, c0698v, c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: P0 */
    public void mo5323P0(RecyclerView recyclerView) {
        super.mo5323P0(recyclerView);
        this.f25349K.m24093b(recyclerView);
        this.f25351M = recyclerView;
        recyclerView.m24761j(this.f25355Q);
    }

    /* renamed from: b3 */
    public void m5318b3(AbstractC6485g abstractC6485g) {
        this.f25350L = abstractC6485g;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: g1 */
    public void mo5317g1(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        super.mo5317g1(c0698v, c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: n1 */
    public void mo5316n1(int i) {
        boolean z = true;
        if (i != 0) {
            if (i != 1 && i != 2) {
                return;
            }
            this.f25349K.mo23822f(this);
            return;
        }
        View mo23822f = this.f25349K.mo23822f(this);
        if (mo23822f == null) {
            return;
        }
        int m24639o0 = m24639o0(mo23822f);
        if (this.f25350L == null || m24672U() != 1) {
            return;
        }
        AbstractC6485g abstractC6485g = this.f25350L;
        boolean z2 = m24639o0 == m24649j0() - 1;
        if (m24639o0 != 0) {
            z = false;
        }
        abstractC6485g.mo5309c(m24639o0, z2, z);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: z */
    public void mo5315z(int i, int i2, RecyclerView.C0669a0 c0669a0, RecyclerView.LayoutManager.AbstractC0667c abstractC0667c) {
        super.mo5315z(i, i2, c0669a0, abstractC0667c);
        if (m24858y2() != 0) {
            i = i2;
        }
        if (m24672U() == 0 || i == 0) {
            return;
        }
        int i3 = i > 0 ? 1 : -1;
        View m5320Z2 = m5320Z2(i3);
        int m24639o0 = m24639o0(m5320Z2) + i3;
        if (i3 != 1) {
            return;
        }
        int mo24150d = this.f25354P.mo24150d(m5320Z2) - this.f25354P.mo24145i();
        for (int i4 = m24639o0 + 1; i4 < this.f25353O + m24639o0 + 1; i4++) {
            if (i4 >= 0 && i4 < c0669a0.m24610b()) {
                abstractC0667c.mo24223a(i4, Math.max(0, mo24150d));
            }
        }
    }
}
