package com.beloo.widget.chipslayoutmanager.p116a;

import androidx.annotation.NonNull;
import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;
import com.beloo.widget.chipslayoutmanager.p117b.Item;
import java.util.List;

/* renamed from: com.beloo.widget.chipslayoutmanager.a.ag */
/* loaded from: classes.dex */
class StrategyDecorator implements IRowStrategy {
    @NonNull

    /* renamed from: a */
    private IRowStrategy f10228a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public StrategyDecorator(@NonNull IRowStrategy qVar) {
        this.f10228a = qVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p116a.IRowStrategy
    /* renamed from: a */
    public void mo28394a(AbstractLayouter aVar, List<Item> list) {
        this.f10228a.mo28394a(aVar, list);
    }
}
