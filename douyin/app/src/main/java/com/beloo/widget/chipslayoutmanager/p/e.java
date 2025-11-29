package com.beloo.widget.chipslayoutmanager.p;

import android.view.View;
import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import com.beloo.widget.chipslayoutmanager.o.i;
import com.beloo.widget.chipslayoutmanager.o.j;
import com.beloo.widget.chipslayoutmanager.o.r;
import com.beloo.widget.chipslayoutmanager.p.e0.d;
import com.beloo.widget.chipslayoutmanager.p.f0.a;
import com.beloo.widget.chipslayoutmanager.p.f0.b;
import com.beloo.widget.chipslayoutmanager.p.f0.o;
import com.beloo.widget.chipslayoutmanager.p.g0.f;
import com.beloo.widget.chipslayoutmanager.q.c;

/* compiled from: ColumnsStateFactory.java */
/* loaded from: classes.dex */
public class e implements m {

    /* renamed from: a  reason: collision with root package name */
    private ChipsLayoutManager f3290a;

    /* renamed from: b  reason: collision with root package name */
    private r f3291b = new j();

    public e(ChipsLayoutManager chipsLayoutManager) {
        this.f3290a = chipsLayoutManager;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public t a(o oVar, f fVar) {
        return a(oVar, fVar, this.f3290a.j());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public int b(View view) {
        return this.f3290a.getDecoratedLeft(view);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public com.beloo.widget.chipslayoutmanager.j c() {
        return this.f3290a.k();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public int d() {
        return this.f3290a.getWidthMode();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public int e() {
        ChipsLayoutManager chipsLayoutManager = this.f3290a;
        return chipsLayoutManager.getPosition(chipsLayoutManager.g().j());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public int f() {
        return b(this.f3290a.g().b());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public int g() {
        ChipsLayoutManager chipsLayoutManager = this.f3290a;
        return chipsLayoutManager.getPosition(chipsLayoutManager.g().i());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public int getStart() {
        return 0;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public int h() {
        return this.f3290a.getWidth();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public int i() {
        return this.f3290a.getPaddingLeft();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public g j() {
        return new c(this.f3290a);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public a k() {
        return c.a(this) ? new com.beloo.widget.chipslayoutmanager.p.f0.r() : new b();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public int l() {
        return this.f3290a.getWidth() - this.f3290a.getPaddingRight();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public int m() {
        return a(this.f3290a.g().h());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public int b(AnchorViewState anchorViewState) {
        return anchorViewState.a().right;
    }

    private t a(o oVar, f fVar, com.beloo.widget.chipslayoutmanager.cache.a aVar) {
        ChipsLayoutManager chipsLayoutManager = this.f3290a;
        return new t(chipsLayoutManager, new d(chipsLayoutManager), new d(aVar, this.f3290a.e(), this.f3290a.c(), new com.beloo.widget.chipslayoutmanager.p.e0.c()), oVar, fVar, new i(), this.f3291b.a(this.f3290a.d()));
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public int b() {
        return (this.f3290a.getWidth() - this.f3290a.getPaddingLeft()) - this.f3290a.getPaddingRight();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public com.beloo.widget.chipslayoutmanager.anchor.c a() {
        ChipsLayoutManager chipsLayoutManager = this.f3290a;
        return new com.beloo.widget.chipslayoutmanager.anchor.b(chipsLayoutManager, chipsLayoutManager.g());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public int a(AnchorViewState anchorViewState) {
        return anchorViewState.a().left;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.m
    public int a(View view) {
        return this.f3290a.getDecoratedRight(view);
    }
}
