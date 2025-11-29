package com.beloo.widget.chipslayoutmanager.p117b;

import android.view.View;
import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;
import com.beloo.widget.chipslayoutmanager.IScrollingController;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import com.beloo.widget.chipslayoutmanager.anchor.IAnchorFactory;
import com.beloo.widget.chipslayoutmanager.anchor.RowsAnchorFactory;
import com.beloo.widget.chipslayoutmanager.p116a.RowGravityModifiersFactory;
import com.beloo.widget.chipslayoutmanager.p117b.p118a.DecoratorBreakerFactory;
import com.beloo.widget.chipslayoutmanager.p117b.p119b.AbstractCriteriaFactory;
import com.beloo.widget.chipslayoutmanager.p117b.p119b.ICriteriaFactory;
import com.beloo.widget.chipslayoutmanager.p117b.p119b.InfiniteCriteriaFactory;
import com.beloo.widget.chipslayoutmanager.p117b.p119b.RowsCriteriaFactory;
import com.beloo.widget.chipslayoutmanager.p117b.p120c.IPlacerFactory;
import com.beloo.widget.chipslayoutmanager.p121c.StateHelper;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.ac */
/* loaded from: classes.dex */
public class RowsStateFactory implements IStateFactory {

    /* renamed from: a */
    private ChipsLayoutManager f10284a;

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: f */
    public int mo28276f() {
        return 0;
    }

    public RowsStateFactory(ChipsLayoutManager chipsLayoutManager) {
        this.f10284a = chipsLayoutManager;
    }

    /* renamed from: o */
    private IOrientationStateFactory m28328o() {
        return this.f10284a.mo28127v() ? new RTLRowsOrientationStateFactory() : new LTRRowsOrientationStateFactory();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: a */
    public LayouterFactory mo28283a(ICriteriaFactory oVar, IPlacerFactory fVar) {
        IOrientationStateFactory o = m28328o();
        ChipsLayoutManager chipsLayoutManager = this.f10284a;
        return new LayouterFactory(chipsLayoutManager, o.mo28224a(chipsLayoutManager), new DecoratorBreakerFactory(this.f10284a.m28423m(), this.f10284a.mo28141j(), this.f10284a.mo28142f(), o.mo28223b()), oVar, fVar, new RowGravityModifiersFactory(), o.mo28225a().mo28396a(this.f10284a.mo28140k()));
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: a */
    public AbstractCriteriaFactory mo28286a() {
        return StateHelper.m28170a(this) ? new InfiniteCriteriaFactory() : new RowsCriteriaFactory();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: b */
    public IAnchorFactory mo28282b() {
        ChipsLayoutManager chipsLayoutManager = this.f10284a;
        return new RowsAnchorFactory(chipsLayoutManager, chipsLayoutManager.m28422n());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: c */
    public IScrollingController mo28279c() {
        return this.f10284a.m28443ab();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: d */
    public ICanvas mo28278d() {
        return new RowSquare(this.f10284a);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: e */
    public int mo28277e() {
        return this.f10284a.m32823I();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: a */
    public int mo28285a(View view) {
        return this.f10284a.m32725p(view);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: a */
    public int mo28284a(AnchorViewState anchorViewState) {
        return anchorViewState.m28388d().top;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: g */
    public int mo28275g() {
        return this.f10284a.m32821K();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: b */
    public int mo28281b(View view) {
        return this.f10284a.m32723r(view);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: b */
    public int mo28280b(AnchorViewState anchorViewState) {
        return anchorViewState.m28388d().bottom;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: h */
    public int mo28274h() {
        ChipsLayoutManager chipsLayoutManager = this.f10284a;
        return chipsLayoutManager.m32746e(chipsLayoutManager.m28422n().mo28303j());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: i */
    public int mo28273i() {
        return this.f10284a.m32819M();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: j */
    public int mo28272j() {
        ChipsLayoutManager chipsLayoutManager = this.f10284a;
        return chipsLayoutManager.m32746e(chipsLayoutManager.m28422n().mo28304i());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: k */
    public int mo28271k() {
        return this.f10284a.m32821K() - this.f10284a.m32817O();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: l */
    public int mo28270l() {
        return mo28285a(this.f10284a.m28422n().mo28306g());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: m */
    public int mo28269m() {
        return mo28281b(this.f10284a.m28422n().mo28305h());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IStateFactory
    /* renamed from: n */
    public int mo28268n() {
        return (this.f10284a.m32821K() - this.f10284a.m32819M()) - this.f10284a.m32817O();
    }
}
