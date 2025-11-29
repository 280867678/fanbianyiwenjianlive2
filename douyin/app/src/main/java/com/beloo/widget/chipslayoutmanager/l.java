package com.beloo.widget.chipslayoutmanager;

import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import com.beloo.widget.chipslayoutmanager.p.g;
import com.beloo.widget.chipslayoutmanager.p.m;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ScrollingController.java */
/* loaded from: classes.dex */
public abstract class l implements j {

    /* renamed from: a  reason: collision with root package name */
    private ChipsLayoutManager f3261a;

    /* renamed from: b  reason: collision with root package name */
    private a f3262b;

    /* renamed from: c  reason: collision with root package name */
    private m f3263c;

    /* renamed from: d  reason: collision with root package name */
    g f3264d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ScrollingController.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(j jVar, RecyclerView.s sVar, RecyclerView.x xVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(ChipsLayoutManager chipsLayoutManager, m mVar, a aVar) {
        this.f3261a = chipsLayoutManager;
        this.f3262b = aVar;
        this.f3263c = mVar;
        this.f3264d = chipsLayoutManager.g();
    }

    private int e() {
        return this.f3263c.m() - this.f3263c.f();
    }

    private int g(RecyclerView.x xVar) {
        if (this.f3261a.getChildCount() == 0 || xVar.b() == 0) {
            return 0;
        }
        int findFirstVisibleItemPosition = this.f3261a.findFirstVisibleItemPosition();
        int findLastVisibleItemPosition = this.f3261a.findLastVisibleItemPosition();
        if (!this.f3261a.isSmoothScrollbarEnabled()) {
            return Math.abs(findLastVisibleItemPosition - findFirstVisibleItemPosition) + 1;
        }
        return Math.min(this.f3263c.b(), e());
    }

    private int h(RecyclerView.x xVar) {
        if (this.f3261a.getChildCount() == 0 || xVar.b() == 0) {
            return 0;
        }
        int findFirstVisibleItemPosition = this.f3261a.findFirstVisibleItemPosition();
        int findLastVisibleItemPosition = this.f3261a.findLastVisibleItemPosition();
        int max = Math.max(0, findFirstVisibleItemPosition);
        if (!this.f3261a.isSmoothScrollbarEnabled()) {
            return max;
        }
        return Math.round((max * (e() / (Math.abs(findFirstVisibleItemPosition - findLastVisibleItemPosition) + 1))) + (this.f3263c.i() - this.f3263c.f()));
    }

    private int i(RecyclerView.x xVar) {
        if (this.f3261a.getChildCount() == 0 || xVar.b() == 0) {
            return 0;
        }
        if (!this.f3261a.isSmoothScrollbarEnabled()) {
            return xVar.b();
        }
        return (int) ((e() / (Math.abs(this.f3261a.findFirstVisibleItemPosition() - this.f3261a.findLastVisibleItemPosition()) + 1)) * xVar.b());
    }

    @Override // com.beloo.widget.chipslayoutmanager.j
    public final boolean a(RecyclerView.s sVar, RecyclerView.x xVar) {
        int d2 = d();
        if (d2 > 0) {
            b(-d2);
            return true;
        }
        int c2 = c();
        if (c2 <= 0) {
            return false;
        }
        c(-c2, sVar, xVar);
        return true;
    }

    @Override // com.beloo.widget.chipslayoutmanager.j
    public final int b(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (b()) {
            return c(i, sVar, xVar);
        }
        return 0;
    }

    abstract void b(int i);

    final int c() {
        if (this.f3261a.getChildCount() == 0 || this.f3261a.i() == this.f3261a.getItemCount()) {
            return 0;
        }
        int l = this.f3263c.l() - this.f3263c.m();
        if (l < 0) {
            return 0;
        }
        return l;
    }

    final int d() {
        int f;
        if (this.f3261a.getChildCount() != 0 && (f = this.f3263c.f() - this.f3263c.i()) >= 0) {
            return f;
        }
        return 0;
    }

    @Override // com.beloo.widget.chipslayoutmanager.j
    public final int f(RecyclerView.x xVar) {
        if (b()) {
            return i(xVar);
        }
        return 0;
    }

    @Override // com.beloo.widget.chipslayoutmanager.j
    public final int b(RecyclerView.x xVar) {
        if (a()) {
            return h(xVar);
        }
        return 0;
    }

    @Override // com.beloo.widget.chipslayoutmanager.j
    public final int e(RecyclerView.x xVar) {
        if (b()) {
            return g(xVar);
        }
        return 0;
    }

    final int d(int i) {
        return this.f3261a.getPosition(this.f3261a.getChildAt(this.f3261a.getChildCount() + (-1))) < this.f3261a.getItemCount() + (-1) ? i : Math.min(this.f3263c.m() - this.f3263c.l(), i);
    }

    final int a(int i) {
        if (this.f3261a.getChildCount() == 0) {
            return 0;
        }
        if (i < 0) {
            return c(i);
        }
        if (i > 0) {
            return d(i);
        }
        return 0;
    }

    final int c(int i) {
        AnchorViewState f = this.f3261a.f();
        if (f.a() == null) {
            return 0;
        }
        if (f.b().intValue() != 0) {
            return i;
        }
        int a2 = this.f3263c.a(f) - this.f3263c.i();
        return a2 >= 0 ? a2 : Math.max(a2, i);
    }

    @Override // com.beloo.widget.chipslayoutmanager.j
    public final int a(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (a()) {
            return c(i, sVar, xVar);
        }
        return 0;
    }

    @Override // com.beloo.widget.chipslayoutmanager.j
    public final int a(RecyclerView.x xVar) {
        if (a()) {
            return i(xVar);
        }
        return 0;
    }

    @Override // com.beloo.widget.chipslayoutmanager.j
    public final int d(RecyclerView.x xVar) {
        if (b()) {
            return h(xVar);
        }
        return 0;
    }

    private int c(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        int a2 = a(i);
        b(-a2);
        this.f3262b.a(this, sVar, xVar);
        return a2;
    }

    @Override // com.beloo.widget.chipslayoutmanager.j
    public final int c(RecyclerView.x xVar) {
        if (a()) {
            return g(xVar);
        }
        return 0;
    }
}
