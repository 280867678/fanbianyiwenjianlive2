package com.beloo.widget.chipslayoutmanager.p124b;

import android.view.View;
import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;
import com.beloo.widget.chipslayoutmanager.IScrollingController;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import com.beloo.widget.chipslayoutmanager.anchor.ColumnsAnchorFactory;
import com.beloo.widget.chipslayoutmanager.anchor.IAnchorFactory;
import com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage;
import com.beloo.widget.chipslayoutmanager.p123a.ColumnGravityModifiersFactory;
import com.beloo.widget.chipslayoutmanager.p123a.ColumnStrategyFactory;
import com.beloo.widget.chipslayoutmanager.p123a.IRowStrategyFactory;
import com.beloo.widget.chipslayoutmanager.p124b.p125a.ColumnBreakerFactory;
import com.beloo.widget.chipslayoutmanager.p124b.p125a.DecoratorBreakerFactory;
import com.beloo.widget.chipslayoutmanager.p124b.p126b.AbstractCriteriaFactory;
import com.beloo.widget.chipslayoutmanager.p124b.p126b.ColumnsCriteriaFactory;
import com.beloo.widget.chipslayoutmanager.p124b.p126b.ICriteriaFactory;
import com.beloo.widget.chipslayoutmanager.p124b.p126b.InfiniteCriteriaFactory;
import com.beloo.widget.chipslayoutmanager.p124b.p127c.IPlacerFactory;
import com.beloo.widget.chipslayoutmanager.p128c.StateHelper;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.e */
/* loaded from: classes.dex */
public class ColumnsStateFactory implements IStateFactory {

    /* renamed from: a */
    private ChipsLayoutManager f11845a;

    /* renamed from: b */
    private IRowStrategyFactory f11846b = new ColumnStrategyFactory();

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: f */
    public int mo32124f() {
        return 0;
    }

    public ColumnsStateFactory(ChipsLayoutManager chipsLayoutManager) {
        this.f11845a = chipsLayoutManager;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: a */
    public LayouterFactory mo32131a(ICriteriaFactory oVar, IPlacerFactory fVar) {
        return m32163a(oVar, fVar, this.f11845a.m32278g());
    }

    /* renamed from: a */
    private LayouterFactory m32163a(ICriteriaFactory oVar, IPlacerFactory fVar, IViewCacheStorage aVar) {
        ChipsLayoutManager chipsLayoutManager = this.f11845a;
        return new LayouterFactory(chipsLayoutManager, new ColumnsCreator(chipsLayoutManager), new DecoratorBreakerFactory(aVar, this.f11845a.mo31990d(), this.f11845a.mo31991c(), new ColumnBreakerFactory()), oVar, fVar, new ColumnGravityModifiersFactory(), this.f11846b.mo32244a(this.f11845a.mo31989e()));
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: a */
    public AbstractCriteriaFactory mo32134a() {
        return StateHelper.m32019a(this) ? new InfiniteCriteriaFactory() : new ColumnsCriteriaFactory();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: b */
    public IAnchorFactory mo32130b() {
        ChipsLayoutManager chipsLayoutManager = this.f11845a;
        return new ColumnsAnchorFactory(chipsLayoutManager, chipsLayoutManager.m32277h());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: c */
    public IScrollingController mo32127c() {
        return this.f11845a.m32273s();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: d */
    public ICanvas mo32126d() {
        return new ColumnSquare(this.f11845a);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: e */
    public int mo32125e() {
        return this.f11845a.getWidthMode();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: a */
    public int mo32133a(View view) {
        return this.f11845a.getDecoratedLeft(view);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: a */
    public int mo32132a(AnchorViewState anchorViewState) {
        return anchorViewState.m32236d().left;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: g */
    public int mo32123g() {
        return this.f11845a.getWidth();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: b */
    public int mo32129b(View view) {
        return this.f11845a.getDecoratedRight(view);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: b */
    public int mo32128b(AnchorViewState anchorViewState) {
        return anchorViewState.m32236d().right;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: h */
    public int mo32122h() {
        ChipsLayoutManager chipsLayoutManager = this.f11845a;
        return chipsLayoutManager.getPosition(chipsLayoutManager.m32277h().mo32153h());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: i */
    public int mo32121i() {
        return this.f11845a.getPaddingLeft();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: j */
    public int mo32120j() {
        ChipsLayoutManager chipsLayoutManager = this.f11845a;
        return chipsLayoutManager.getPosition(chipsLayoutManager.m32277h().mo32154g());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: k */
    public int mo32119k() {
        return this.f11845a.getWidth() - this.f11845a.getPaddingRight();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: l */
    public int mo32118l() {
        return mo32133a(this.f11845a.m32277h().mo32152i());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: m */
    public int mo32117m() {
        return mo32129b(this.f11845a.m32277h().mo32151j());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: n */
    public int mo32116n() {
        return (this.f11845a.getWidth() - this.f11845a.getPaddingLeft()) - this.f11845a.getPaddingRight();
    }
}
