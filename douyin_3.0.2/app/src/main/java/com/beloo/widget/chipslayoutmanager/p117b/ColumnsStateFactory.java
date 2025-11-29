package com.beloo.widget.chipslayoutmanager.p117b;

import android.view.View;
import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;
import com.beloo.widget.chipslayoutmanager.IScrollingController;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import com.beloo.widget.chipslayoutmanager.anchor.ColumnsAnchorFactory;
import com.beloo.widget.chipslayoutmanager.anchor.IAnchorFactory;
import com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage;
import com.beloo.widget.chipslayoutmanager.p116a.ColumnGravityModifiersFactory;
import com.beloo.widget.chipslayoutmanager.p116a.ColumnStrategyFactory;
import com.beloo.widget.chipslayoutmanager.p116a.IRowStrategyFactory;
import com.beloo.widget.chipslayoutmanager.p117b.p118a.ColumnBreakerFactory;
import com.beloo.widget.chipslayoutmanager.p117b.p118a.DecoratorBreakerFactory;
import com.beloo.widget.chipslayoutmanager.p117b.p119b.AbstractCriteriaFactory;
import com.beloo.widget.chipslayoutmanager.p117b.p119b.ColumnsCriteriaFactory;
import com.beloo.widget.chipslayoutmanager.p117b.p119b.ICriteriaFactory;
import com.beloo.widget.chipslayoutmanager.p117b.p119b.InfiniteCriteriaFactory;
import com.beloo.widget.chipslayoutmanager.p117b.p120c.IPlacerFactory;
import com.beloo.widget.chipslayoutmanager.p121c.StateHelper;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.e */
/* loaded from: classes.dex */
public class ColumnsStateFactory implements IStateFactory {

    /* renamed from: a */
    private ChipsLayoutManager f10315a;

    /* renamed from: b */
    private IRowStrategyFactory f10316b = new ColumnStrategyFactory();

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: f */
    public int mo28276f() {
        return 0;
    }

    public ColumnsStateFactory(ChipsLayoutManager chipsLayoutManager) {
        this.f10315a = chipsLayoutManager;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: a */
    public LayouterFactory mo28283a(ICriteriaFactory oVar, IPlacerFactory fVar) {
        return m28315a(oVar, fVar, this.f10315a.m28423m());
    }

    /* renamed from: a */
    private LayouterFactory m28315a(ICriteriaFactory oVar, IPlacerFactory fVar, IViewCacheStorage aVar) {
        ChipsLayoutManager chipsLayoutManager = this.f10315a;
        return new LayouterFactory(chipsLayoutManager, new ColumnsCreator(chipsLayoutManager), new DecoratorBreakerFactory(aVar, this.f10315a.mo28141j(), this.f10315a.mo28142f(), new ColumnBreakerFactory()), oVar, fVar, new ColumnGravityModifiersFactory(), this.f10316b.mo28396a(this.f10315a.mo28140k()));
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: a */
    public AbstractCriteriaFactory mo28286a() {
        return StateHelper.m28170a(this) ? new InfiniteCriteriaFactory() : new ColumnsCriteriaFactory();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: b */
    public IAnchorFactory mo28282b() {
        ChipsLayoutManager chipsLayoutManager = this.f10315a;
        return new ColumnsAnchorFactory(chipsLayoutManager, chipsLayoutManager.m28422n());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: c */
    public IScrollingController mo28279c() {
        return this.f10315a.m28442ac();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: d */
    public ICanvas mo28278d() {
        return new ColumnSquare(this.f10315a);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: e */
    public int mo28277e() {
        return this.f10315a.m32824H();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: a */
    public int mo28285a(View view) {
        return this.f10315a.m32726o(view);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: a */
    public int mo28284a(AnchorViewState anchorViewState) {
        return anchorViewState.m28388d().left;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: g */
    public int mo28275g() {
        return this.f10315a.m32822J();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: b */
    public int mo28281b(View view) {
        return this.f10315a.m32724q(view);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: b */
    public int mo28280b(AnchorViewState anchorViewState) {
        return anchorViewState.m28388d().right;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: h */
    public int mo28274h() {
        ChipsLayoutManager chipsLayoutManager = this.f10315a;
        return chipsLayoutManager.m32746e(chipsLayoutManager.m28422n().mo28305h());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: i */
    public int mo28273i() {
        return this.f10315a.m32820L();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: j */
    public int mo28272j() {
        ChipsLayoutManager chipsLayoutManager = this.f10315a;
        return chipsLayoutManager.m32746e(chipsLayoutManager.m28422n().mo28306g());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: k */
    public int mo28271k() {
        return this.f10315a.m32822J() - this.f10315a.m32818N();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: l */
    public int mo28270l() {
        return mo28285a(this.f10315a.m28422n().mo28304i());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: m */
    public int mo28269m() {
        return mo28281b(this.f10315a.m28422n().mo28303j());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: n */
    public int mo28268n() {
        return (this.f10315a.m32822J() - this.f10315a.m32820L()) - this.f10315a.m32818N();
    }
}
