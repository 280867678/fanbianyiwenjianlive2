package com.beloo.widget.chipslayoutmanager.p;

import android.view.View;
import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import com.beloo.widget.chipslayoutmanager.j;
import com.beloo.widget.chipslayoutmanager.o.e0;
import com.beloo.widget.chipslayoutmanager.p.e0.d;
import com.beloo.widget.chipslayoutmanager.p.f0.a;
import com.beloo.widget.chipslayoutmanager.p.f0.o;
import com.beloo.widget.chipslayoutmanager.p.f0.r;
import com.beloo.widget.chipslayoutmanager.p.f0.t;
import com.beloo.widget.chipslayoutmanager.p.g0.f;
import com.beloo.widget.chipslayoutmanager.q.c;

/* compiled from: RowsStateFactory.java */
/* loaded from: classes.dex */
public class c0 implements m {

    /* renamed from: a  reason: collision with root package name */
    private ChipsLayoutManager f3284a;

    public c0(ChipsLayoutManager chipsLayoutManager) {
        this.f3284a = chipsLayoutManager;
    }

    private l n() {
        return this.f3284a.isLayoutRTL() ? new y() : new r();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public t a(o oVar, f fVar) {
        l n = n();
        ChipsLayoutManager chipsLayoutManager = this.f3284a;
        return new t(chipsLayoutManager, n.a(chipsLayoutManager), new d(this.f3284a.j(), this.f3284a.e(), this.f3284a.c(), n.b()), oVar, fVar, new e0(), n.a().a(this.f3284a.d()));
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public int b(View view) {
        return this.f3284a.getDecoratedTop(view);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public j c() {
        return this.f3284a.m();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public int d() {
        return this.f3284a.getHeightMode();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public int e() {
        ChipsLayoutManager chipsLayoutManager = this.f3284a;
        return chipsLayoutManager.getPosition(chipsLayoutManager.g().b());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public int f() {
        return b(this.f3284a.g().j());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public int g() {
        ChipsLayoutManager chipsLayoutManager = this.f3284a;
        return chipsLayoutManager.getPosition(chipsLayoutManager.g().h());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public int getStart() {
        return 0;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public int h() {
        return this.f3284a.getHeight();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public int i() {
        return this.f3284a.getPaddingTop();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public g j() {
        return new b0(this.f3284a);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public a k() {
        return c.a(this) ? new r() : new t();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public int l() {
        return this.f3284a.getHeight() - this.f3284a.getPaddingBottom();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public int m() {
        return a(this.f3284a.g().i());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public int b(AnchorViewState anchorViewState) {
        return anchorViewState.a().bottom;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public int b() {
        return (this.f3284a.getHeight() - this.f3284a.getPaddingTop()) - this.f3284a.getPaddingBottom();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public com.beloo.widget.chipslayoutmanager.anchor.c a() {
        ChipsLayoutManager chipsLayoutManager = this.f3284a;
        return new com.beloo.widget.chipslayoutmanager.anchor.d(chipsLayoutManager, chipsLayoutManager.g());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public int a(AnchorViewState anchorViewState) {
        return anchorViewState.a().top;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public int a(View view) {
        return this.f3284a.getDecoratedBottom(view);
    }
}
