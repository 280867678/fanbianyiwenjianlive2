package com.limit.cache.p342ui.widget;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.AbstractC0764o;
import androidx.recyclerview.widget.C0767p;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.limit.cache.ui.widget.ViewPagerLayoutManager */
/* loaded from: classes.dex */
public class ViewPagerLayoutManager extends LinearLayoutManager {

    /* renamed from: K */
    private C0767p f24603K;

    /* renamed from: L */
    private AbstractC6143g f24604L;

    /* renamed from: M */
    private RecyclerView f24605M;

    /* renamed from: N */
    private int f24606N;

    /* renamed from: P */
    private AbstractC0764o f24608P;

    /* renamed from: O */
    private int f24607O = 1;

    /* renamed from: Q */
    private RecyclerView.AbstractC0692q f24609Q = new C6136a();

    /* renamed from: com.limit.cache.ui.widget.ViewPagerLayoutManager$a */
    /* loaded from: classes.dex */
    class C6136a implements RecyclerView.AbstractC0692q {
        C6136a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0692q
        /* renamed from: a */
        public void mo5185a(View view) {
            AbstractC6143g abstractC6143g;
            boolean z;
            if (ViewPagerLayoutManager.this.f24606N >= 0) {
                if (ViewPagerLayoutManager.this.f24604L == null) {
                    return;
                }
                abstractC6143g = ViewPagerLayoutManager.this.f24604L;
                z = true;
            } else if (ViewPagerLayoutManager.this.f24604L == null) {
                return;
            } else {
                abstractC6143g = ViewPagerLayoutManager.this.f24604L;
                z = false;
            }
            abstractC6143g.mo5183a(z, ViewPagerLayoutManager.this.m23605o0(view));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0692q
        /* renamed from: b */
        public void mo5184b(View view) {
            if (ViewPagerLayoutManager.this.f24604L == null || ViewPagerLayoutManager.this.m23638U() != 1) {
                return;
            }
            ViewPagerLayoutManager.this.f24604L.mo5182b();
        }
    }

    public ViewPagerLayoutManager(Context context, int i) {
        super(context, i, false);
        m5190a3();
    }

    /* renamed from: Z2 */
    private View m5191Z2(int i) {
        return m23639T(i == -1 ? 0 : m23638U() - 1);
    }

    /* renamed from: a3 */
    private void m5190a3() {
        this.f24603K = new C0767p();
        this.f24608P = AbstractC0764o.m23152b(this, m23823y2());
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G1 */
    public int mo5196G1(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        this.f24606N = i;
        return super.mo5196G1(i, c0698v, c0669a0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: I1 */
    public int mo5195I1(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        this.f24606N = i;
        return super.mo5195I1(i, c0698v, c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: P0 */
    public void mo5194P0(RecyclerView recyclerView) {
        super.mo5194P0(recyclerView);
        this.f24603K.m23091b(recyclerView);
        this.f24605M = recyclerView;
        recyclerView.m23727j(this.f24609Q);
    }

    /* renamed from: b3 */
    public void m5189b3(AbstractC6143g abstractC6143g) {
        this.f24604L = abstractC6143g;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: g1 */
    public void mo5188g1(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        super.mo5188g1(c0698v, c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: n1 */
    public void mo5187n1(int i) {
        boolean z = true;
        if (i != 0) {
            if (i != 1 && i != 2) {
                return;
            }
            this.f24603K.mo22777f(this);
            return;
        }
        View mo22777f = this.f24603K.mo22777f(this);
        if (mo22777f == null) {
            return;
        }
        int m23605o0 = m23605o0(mo22777f);
        if (this.f24604L == null || m23638U() != 1) {
            return;
        }
        AbstractC6143g abstractC6143g = this.f24604L;
        boolean z2 = m23605o0 == m23615j0() - 1;
        if (m23605o0 != 0) {
            z = false;
        }
        abstractC6143g.mo5181c(m23605o0, z2, z);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: z */
    public void mo5186z(int i, int i2, RecyclerView.C0669a0 c0669a0, RecyclerView.LayoutManager.AbstractC0667c abstractC0667c) {
        super.mo5186z(i, i2, c0669a0, abstractC0667c);
        if (m23823y2() != 0) {
            i = i2;
        }
        if (m23638U() == 0 || i == 0) {
            return;
        }
        int i3 = i > 0 ? 1 : -1;
        View m5191Z2 = m5191Z2(i3);
        int m23605o0 = m23605o0(m5191Z2) + i3;
        if (i3 != 1) {
            return;
        }
        int mo23148d = this.f24608P.mo23148d(m5191Z2) - this.f24608P.mo23143i();
        for (int i4 = m23605o0 + 1; i4 < this.f24607O + m23605o0 + 1; i4++) {
            if (i4 >= 0 && i4 < c0669a0.m23576b()) {
                abstractC0667c.mo23189a(i4, Math.max(0, mo23148d));
            }
        }
    }
}
