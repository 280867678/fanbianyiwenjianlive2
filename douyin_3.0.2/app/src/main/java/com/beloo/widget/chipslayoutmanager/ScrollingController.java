package com.beloo.widget.chipslayoutmanager;

import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import com.beloo.widget.chipslayoutmanager.p117b.ICanvas;
import com.beloo.widget.chipslayoutmanager.p117b.IStateFactory;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.beloo.widget.chipslayoutmanager.l */
/* loaded from: classes.dex */
public abstract class ScrollingController implements IScrollingController {

    /* renamed from: a */
    ICanvas f10382a;

    /* renamed from: b */
    private ChipsLayoutManager f10383b;

    /* renamed from: c */
    private AbstractC1581a f10384c;

    /* renamed from: d */
    private IStateFactory f10385d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ScrollingController.java */
    /* renamed from: com.beloo.widget.chipslayoutmanager.l$a */
    /* loaded from: classes.dex */
    public interface AbstractC1581a {
        /* renamed from: a */
        void mo28106a(IScrollingController jVar, RecyclerView.C0822m mVar, RecyclerView.C0829r rVar);
    }

    /* renamed from: a */
    abstract void mo28104a(int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    public ScrollingController(ChipsLayoutManager chipsLayoutManager, IStateFactory mVar, AbstractC1581a aVar) {
        this.f10383b = chipsLayoutManager;
        this.f10384c = aVar;
        this.f10385d = mVar;
        this.f10382a = chipsLayoutManager.m28422n();
    }

    /* renamed from: c */
    final int m28119c() {
        if (this.f10383b.m32825G() == 0 || this.f10383b.m28420p() == this.f10383b.mo28462U()) {
            return 0;
        }
        int k = this.f10385d.mo28271k() - this.f10385d.mo28269m();
        if (k < 0) {
            return 0;
        }
        return k;
    }

    /* renamed from: d */
    final int m28115d() {
        int l;
        if (this.f10383b.m32825G() != 0 && (l = this.f10385d.mo28270l() - this.f10385d.mo28273i()) >= 0) {
            return l;
        }
        return 0;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: a */
    public final boolean mo28124a(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        int d = m28115d();
        if (d > 0) {
            mo28104a(-d);
            return true;
        }
        int c = m28119c();
        if (c <= 0) {
            return false;
        }
        m28117c(-c, mVar, rVar);
        return true;
    }

    /* renamed from: b */
    final int m28122b(int i) {
        if (this.f10383b.m32825G() == 0) {
            return 0;
        }
        if (i < 0) {
            return m28118c(i);
        }
        if (i > 0) {
            return m28114d(i);
        }
        return 0;
    }

    /* renamed from: c */
    final int m28118c(int i) {
        AnchorViewState o = this.f10383b.m28421o();
        if (o.m28388d() == null) {
            return 0;
        }
        if (o.m28389c().intValue() != 0) {
            return i;
        }
        int a = this.f10385d.mo28284a(o) - this.f10385d.mo28273i();
        return a >= 0 ? a : Math.max(a, i);
    }

    /* renamed from: d */
    final int m28114d(int i) {
        return this.f10383b.m32746e(this.f10383b.m32732j(this.f10383b.m32825G() + (-1))) < this.f10383b.mo28462U() + (-1) ? i : Math.min(this.f10385d.mo28269m() - this.f10385d.mo28271k(), i);
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: b */
    public final int mo28121b(int i, RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        if (mo28101b()) {
            return m28117c(i, mVar, rVar);
        }
        return 0;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: a */
    public final int mo28125a(int i, RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        if (mo28105a()) {
            return m28117c(i, mVar, rVar);
        }
        return 0;
    }

    /* renamed from: c */
    private int m28117c(int i, RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        int b = m28122b(i);
        mo28104a(-b);
        this.f10384c.mo28106a(this, mVar, rVar);
        return b;
    }

    /* renamed from: e */
    private int m28112e() {
        return this.f10385d.mo28269m() - this.f10385d.mo28270l();
    }

    /* renamed from: g */
    private int m28109g(RecyclerView.C0829r rVar) {
        if (this.f10383b.m32825G() == 0 || rVar.m32613i() == 0) {
            return 0;
        }
        int q = this.f10383b.mo28135q();
        int t = this.f10383b.mo28133t();
        int max = Math.max(0, q);
        if (!this.f10383b.mo28128x()) {
            return max;
        }
        return Math.round((max * (m28112e() / (Math.abs(q - t) + 1))) + (this.f10385d.mo28273i() - this.f10385d.mo28270l()));
    }

    /* renamed from: h */
    private int m28108h(RecyclerView.C0829r rVar) {
        if (this.f10383b.m32825G() == 0 || rVar.m32613i() == 0) {
            return 0;
        }
        int q = this.f10383b.mo28135q();
        int t = this.f10383b.mo28133t();
        if (!this.f10383b.mo28128x()) {
            return Math.abs(t - q) + 1;
        }
        return Math.min(this.f10385d.mo28268n(), m28112e());
    }

    /* renamed from: i */
    private int m28107i(RecyclerView.C0829r rVar) {
        if (this.f10383b.m32825G() == 0 || rVar.m32613i() == 0) {
            return 0;
        }
        if (!this.f10383b.mo28128x()) {
            return rVar.m32613i();
        }
        return (int) ((m28112e() / (Math.abs(this.f10383b.mo28135q() - this.f10383b.mo28133t()) + 1)) * rVar.m32613i());
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: b */
    public final int mo28120b(RecyclerView.C0829r rVar) {
        if (mo28105a()) {
            return m28108h(rVar);
        }
        return 0;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: c */
    public final int mo28116c(RecyclerView.C0829r rVar) {
        if (mo28105a()) {
            return m28107i(rVar);
        }
        return 0;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: a */
    public final int mo28123a(RecyclerView.C0829r rVar) {
        if (mo28105a()) {
            return m28109g(rVar);
        }
        return 0;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: f */
    public final int mo28110f(RecyclerView.C0829r rVar) {
        if (mo28101b()) {
            return m28107i(rVar);
        }
        return 0;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: d */
    public final int mo28113d(RecyclerView.C0829r rVar) {
        if (mo28101b()) {
            return m28109g(rVar);
        }
        return 0;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingController
    /* renamed from: e */
    public final int mo28111e(RecyclerView.C0829r rVar) {
        if (mo28101b()) {
            return m28108h(rVar);
        }
        return 0;
    }
}
