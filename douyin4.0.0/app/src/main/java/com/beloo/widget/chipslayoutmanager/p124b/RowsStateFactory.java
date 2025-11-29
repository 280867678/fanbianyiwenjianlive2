package com.beloo.widget.chipslayoutmanager.p124b;

import android.view.View;
import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;
import com.beloo.widget.chipslayoutmanager.IScrollingController;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import com.beloo.widget.chipslayoutmanager.anchor.IAnchorFactory;
import com.beloo.widget.chipslayoutmanager.anchor.RowsAnchorFactory;
import com.beloo.widget.chipslayoutmanager.p123a.RowGravityModifiersFactory;
import com.beloo.widget.chipslayoutmanager.p124b.p125a.DecoratorBreakerFactory;
import com.beloo.widget.chipslayoutmanager.p124b.p126b.AbstractCriteriaFactory;
import com.beloo.widget.chipslayoutmanager.p124b.p126b.ICriteriaFactory;
import com.beloo.widget.chipslayoutmanager.p124b.p126b.InfiniteCriteriaFactory;
import com.beloo.widget.chipslayoutmanager.p124b.p126b.RowsCriteriaFactory;
import com.beloo.widget.chipslayoutmanager.p124b.p127c.IPlacerFactory;
import com.beloo.widget.chipslayoutmanager.p128c.StateHelper;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.ac */
/* loaded from: classes.dex */
public class RowsStateFactory implements IStateFactory {

    /* renamed from: a */
    private ChipsLayoutManager f11814a;

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: f */
    public int mo32124f() {
        return 0;
    }

    public RowsStateFactory(ChipsLayoutManager chipsLayoutManager) {
        this.f11814a = chipsLayoutManager;
    }

    /* renamed from: o */
    private IOrientationStateFactory m32176o() {
        return this.f11814a.mo31976o() ? new RTLRowsOrientationStateFactory() : new LTRRowsOrientationStateFactory();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: a */
    public LayouterFactory mo32131a(ICriteriaFactory oVar, IPlacerFactory fVar) {
        IOrientationStateFactory o = m32176o();
        ChipsLayoutManager chipsLayoutManager = this.f11814a;
        return new LayouterFactory(chipsLayoutManager, o.mo32073a(chipsLayoutManager), new DecoratorBreakerFactory(this.f11814a.m32278g(), this.f11814a.mo31990d(), this.f11814a.mo31991c(), o.mo32072b()), oVar, fVar, new RowGravityModifiersFactory(), o.mo32074a().mo32244a(this.f11814a.mo31989e()));
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: a */
    public AbstractCriteriaFactory mo32134a() {
        return StateHelper.m32019a(this) ? new InfiniteCriteriaFactory() : new RowsCriteriaFactory();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: b */
    public IAnchorFactory mo32130b() {
        ChipsLayoutManager chipsLayoutManager = this.f11814a;
        return new RowsAnchorFactory(chipsLayoutManager, chipsLayoutManager.m32277h());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: c */
    public IScrollingController mo32127c() {
        return this.f11814a.m32274r();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: d */
    public ICanvas mo32126d() {
        return new RowSquare(this.f11814a);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: e */
    public int mo32125e() {
        return this.f11814a.getHeightMode();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: a */
    public int mo32133a(View view) {
        return this.f11814a.getDecoratedTop(view);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: a */
    public int mo32132a(AnchorViewState anchorViewState) {
        return anchorViewState.m32236d().top;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: g */
    public int mo32123g() {
        return this.f11814a.getHeight();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: b */
    public int mo32129b(View view) {
        return this.f11814a.getDecoratedBottom(view);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: b */
    public int mo32128b(AnchorViewState anchorViewState) {
        return anchorViewState.m32236d().bottom;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: h */
    public int mo32122h() {
        ChipsLayoutManager chipsLayoutManager = this.f11814a;
        return chipsLayoutManager.getPosition(chipsLayoutManager.m32277h().mo32151j());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: i */
    public int mo32121i() {
        return this.f11814a.getPaddingTop();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: j */
    public int mo32120j() {
        ChipsLayoutManager chipsLayoutManager = this.f11814a;
        return chipsLayoutManager.getPosition(chipsLayoutManager.m32277h().mo32152i());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: k */
    public int mo32119k() {
        return this.f11814a.getHeight() - this.f11814a.getPaddingBottom();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: l */
    public int mo32118l() {
        return mo32133a(this.f11814a.m32277h().mo32154g());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: m */
    public int mo32117m() {
        return mo32129b(this.f11814a.m32277h().mo32153h());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IStateFactory
    /* renamed from: n */
    public int mo32116n() {
        return (this.f11814a.getHeight() - this.f11814a.getPaddingTop()) - this.f11814a.getPaddingBottom();
    }
}
