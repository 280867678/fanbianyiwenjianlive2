package com.beloo.widget.chipslayoutmanager.p124b;

import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.p123a.IRowStrategyFactory;
import com.beloo.widget.chipslayoutmanager.p123a.RTLRowStrategyFactory;
import com.beloo.widget.chipslayoutmanager.p124b.p125a.IBreakerFactory;
import com.beloo.widget.chipslayoutmanager.p124b.p125a.RTLRowBreakerFactory;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.y */
/* loaded from: classes.dex */
class RTLRowsOrientationStateFactory implements IOrientationStateFactory {
    @Override // com.beloo.widget.chipslayoutmanager.p124b.IOrientationStateFactory
    /* renamed from: a */
    public ILayouterCreator mo32073a(RecyclerView.AbstractC0938f fVar) {
        return new RTLRowsCreator(fVar);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IOrientationStateFactory
    /* renamed from: a */
    public IRowStrategyFactory mo32074a() {
        return new RTLRowStrategyFactory();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IOrientationStateFactory
    /* renamed from: b */
    public IBreakerFactory mo32072b() {
        return new RTLRowBreakerFactory();
    }
}
