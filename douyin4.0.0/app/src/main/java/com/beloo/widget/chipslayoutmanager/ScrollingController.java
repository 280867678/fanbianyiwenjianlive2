package com.beloo.widget.chipslayoutmanager;

import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import com.beloo.widget.chipslayoutmanager.p124b.ICanvas;
import com.beloo.widget.chipslayoutmanager.p124b.IStateFactory;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.beloo.widget.chipslayoutmanager.l */
/* loaded from: classes.dex */
public abstract class ScrollingController implements IScrollingController {

    /* renamed from: a */
    ICanvas f11912a;

    /* renamed from: b */
    private ChipsLayoutManager f11913b;

    /* renamed from: c */
    private AbstractC1793a f11914c;

    /* renamed from: d */
    private IStateFactory f11915d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ScrollingController.java */
    /* renamed from: com.beloo.widget.chipslayoutmanager.l$a */
    /* loaded from: classes.dex */
    public interface AbstractC1793a {
        /* renamed from: a */
        void mo31955a(IScrollingController jVar, RecyclerView.C0949l lVar, RecyclerView.C0956q qVar);
    }

    /* renamed from: a */
    abstract void mo31953a(int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    public ScrollingController(ChipsLayoutManager chipsLayoutManager, IStateFactory mVar, AbstractC1793a aVar) {
        this.f11913b = chipsLayoutManager;
        this.f11914c = aVar;
        this.f11915d = mVar;
        this.f11912a = chipsLayoutManager.m32277h();
    }

    /* renamed from: c */
    final int m31968c() {
        if (this.f11913b.getChildCount() == 0 || this.f11913b.m32275j() == this.f11913b.getItemCount()) {
            return 0;
        }
        int k = this.f11915d.mo32119k() - this.f11915d.mo32117m();
        if (k < 0) {
            return 0;
        }
        return k;
    }

    /* renamed from: d */
    final int m31964d() {
        int l;
        if (this.f11913b.getChildCount() != 0 && (l = this.f11915d.mo32118l() - this.f11915d.mo32121i()) >= 0) {
            return l;
        }
        return 0;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: a */
    public final boolean mo31973a(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        int d = m31964d();
        if (d > 0) {
            mo31953a(-d);
            return true;
        }
        int c = m31968c();
        if (c <= 0) {
            return false;
        }
        m31966c(-c, lVar, qVar);
        return true;
    }

    /* renamed from: b */
    final int m31971b(int i) {
        if (this.f11913b.getChildCount() == 0) {
            return 0;
        }
        if (i < 0) {
            return m31967c(i);
        }
        if (i > 0) {
            return m31963d(i);
        }
        return 0;
    }

    /* renamed from: c */
    final int m31967c(int i) {
        AnchorViewState i2 = this.f11913b.m32276i();
        if (i2.m32236d() == null) {
            return 0;
        }
        if (i2.m32237c().intValue() != 0) {
            return i;
        }
        int a = this.f11915d.mo32132a(i2) - this.f11915d.mo32121i();
        return a >= 0 ? a : Math.max(a, i);
    }

    /* renamed from: d */
    final int m31963d(int i) {
        return this.f11913b.getPosition(this.f11913b.getChildAt(this.f11913b.getChildCount() + (-1))) < this.f11913b.getItemCount() + (-1) ? i : Math.min(this.f11915d.mo32117m() - this.f11915d.mo32119k(), i);
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: b */
    public final int mo31970b(int i, RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        if (mo31950b()) {
            return m31966c(i, lVar, qVar);
        }
        return 0;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: a */
    public final int mo31974a(int i, RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        if (mo31954a()) {
            return m31966c(i, lVar, qVar);
        }
        return 0;
    }

    /* renamed from: c */
    private int m31966c(int i, RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        int b = m31971b(i);
        mo31953a(-b);
        this.f11914c.mo31955a(this, lVar, qVar);
        return b;
    }

    /* renamed from: e */
    private int m31961e() {
        return this.f11915d.mo32117m() - this.f11915d.mo32118l();
    }

    /* renamed from: g */
    private int m31958g(RecyclerView.C0956q qVar) {
        if (this.f11913b.getChildCount() == 0 || qVar.m36629h() == 0) {
            return 0;
        }
        int k = this.f11913b.mo31984k();
        int m = this.f11913b.mo31982m();
        int max = Math.max(0, k);
        if (!this.f11913b.mo31977q()) {
            return max;
        }
        return Math.round((max * (m31961e() / (Math.abs(k - m) + 1))) + (this.f11915d.mo32121i() - this.f11915d.mo32118l()));
    }

    /* renamed from: h */
    private int m31957h(RecyclerView.C0956q qVar) {
        if (this.f11913b.getChildCount() == 0 || qVar.m36629h() == 0) {
            return 0;
        }
        int k = this.f11913b.mo31984k();
        int m = this.f11913b.mo31982m();
        if (!this.f11913b.mo31977q()) {
            return Math.abs(m - k) + 1;
        }
        return Math.min(this.f11915d.mo32116n(), m31961e());
    }

    /* renamed from: i */
    private int m31956i(RecyclerView.C0956q qVar) {
        if (this.f11913b.getChildCount() == 0 || qVar.m36629h() == 0) {
            return 0;
        }
        if (!this.f11913b.mo31977q()) {
            return qVar.m36629h();
        }
        return (int) ((m31961e() / (Math.abs(this.f11913b.mo31984k() - this.f11913b.mo31982m()) + 1)) * qVar.m36629h());
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: b */
    public final int mo31969b(RecyclerView.C0956q qVar) {
        if (mo31954a()) {
            return m31957h(qVar);
        }
        return 0;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: c */
    public final int mo31965c(RecyclerView.C0956q qVar) {
        if (mo31954a()) {
            return m31956i(qVar);
        }
        return 0;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: a */
    public final int mo31972a(RecyclerView.C0956q qVar) {
        if (mo31954a()) {
            return m31958g(qVar);
        }
        return 0;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: f */
    public final int mo31959f(RecyclerView.C0956q qVar) {
        if (mo31950b()) {
            return m31956i(qVar);
        }
        return 0;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: d */
    public final int mo31962d(RecyclerView.C0956q qVar) {
        if (mo31950b()) {
            return m31958g(qVar);
        }
        return 0;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: e */
    public final int mo31960e(RecyclerView.C0956q qVar) {
        if (mo31950b()) {
            return m31957h(qVar);
        }
        return 0;
    }
}
