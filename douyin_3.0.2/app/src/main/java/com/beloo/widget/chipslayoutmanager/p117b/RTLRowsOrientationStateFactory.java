package com.beloo.widget.chipslayoutmanager.p117b;

import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.p116a.IRowStrategyFactory;
import com.beloo.widget.chipslayoutmanager.p116a.RTLRowStrategyFactory;
import com.beloo.widget.chipslayoutmanager.p117b.p118a.IBreakerFactory;
import com.beloo.widget.chipslayoutmanager.p117b.p118a.RTLRowBreakerFactory;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.y */
/* loaded from: classes.dex */
class RTLRowsOrientationStateFactory implements IOrientationStateFactory {
    @Override // com.beloo.widget.chipslayoutmanager.p117b.IOrientationStateFactory
    /* renamed from: a */
    public ILayouterCreator mo28224a(RecyclerView.AbstractC0811g gVar) {
        return new RTLRowsCreator(gVar);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IOrientationStateFactory
    /* renamed from: a */
    public IRowStrategyFactory mo28225a() {
        return new RTLRowStrategyFactory();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IOrientationStateFactory
    /* renamed from: b */
    public IBreakerFactory mo28223b() {
        return new RTLRowBreakerFactory();
    }
}
