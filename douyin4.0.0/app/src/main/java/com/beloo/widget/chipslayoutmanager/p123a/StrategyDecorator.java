package com.beloo.widget.chipslayoutmanager.p123a;

import androidx.annotation.NonNull;
import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;
import com.beloo.widget.chipslayoutmanager.p124b.Item;
import java.util.List;

/* renamed from: com.beloo.widget.chipslayoutmanager.a.ag */
/* loaded from: classes.dex */
class StrategyDecorator implements IRowStrategy {
    @NonNull

    /* renamed from: a */
    private IRowStrategy f11758a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public StrategyDecorator(@NonNull IRowStrategy qVar) {
        this.f11758a = qVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p123a.IRowStrategy
    /* renamed from: a */
    public void mo32242a(AbstractLayouter aVar, List<Item> list) {
        this.f11758a.mo32242a(aVar, list);
    }
}
