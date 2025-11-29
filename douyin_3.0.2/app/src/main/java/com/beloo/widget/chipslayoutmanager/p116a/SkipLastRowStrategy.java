package com.beloo.widget.chipslayoutmanager.p116a;

import androidx.annotation.NonNull;
import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;
import com.beloo.widget.chipslayoutmanager.p117b.Item;
import java.util.List;

/* renamed from: com.beloo.widget.chipslayoutmanager.a.af */
/* loaded from: classes.dex */
public class SkipLastRowStrategy extends StrategyDecorator {

    /* renamed from: a */
    private boolean f10227a;

    public SkipLastRowStrategy(@NonNull IRowStrategy qVar, boolean z) {
        super(qVar);
        this.f10227a = z;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p116a.StrategyDecorator, com.beloo.widget.chipslayoutmanager.p116a.IRowStrategy
    /* renamed from: a */
    public void mo28394a(AbstractLayouter aVar, List<Item> list) {
        if (!this.f10227a || aVar.m28370f()) {
            super.mo28394a(aVar, list);
        }
    }
}
