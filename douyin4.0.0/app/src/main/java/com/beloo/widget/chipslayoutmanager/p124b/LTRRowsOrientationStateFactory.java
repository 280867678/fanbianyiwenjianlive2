package com.beloo.widget.chipslayoutmanager.p124b;

import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.p123a.IRowStrategyFactory;
import com.beloo.widget.chipslayoutmanager.p123a.LTRRowStrategyFactory;
import com.beloo.widget.chipslayoutmanager.p124b.p125a.IBreakerFactory;
import com.beloo.widget.chipslayoutmanager.p124b.p125a.LTRRowBreakerFactory;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.r */
/* loaded from: classes.dex */
class LTRRowsOrientationStateFactory implements IOrientationStateFactory {
    @Override // com.beloo.widget.chipslayoutmanager.p124b.IOrientationStateFactory
    /* renamed from: a */
    public ILayouterCreator mo32073a(RecyclerView.AbstractC0938f fVar) {
        return new LTRRowsCreator(fVar);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IOrientationStateFactory
    /* renamed from: a */
    public IRowStrategyFactory mo32074a() {
        return new LTRRowStrategyFactory();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IOrientationStateFactory
    /* renamed from: b */
    public IBreakerFactory mo32072b() {
        return new LTRRowBreakerFactory();
    }
}
