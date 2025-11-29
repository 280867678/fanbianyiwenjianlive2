package com.beloo.widget.chipslayoutmanager.p123a;

import androidx.annotation.NonNull;
import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;
import com.beloo.widget.chipslayoutmanager.p124b.Item;
import java.util.List;

/* renamed from: com.beloo.widget.chipslayoutmanager.a.af */
/* loaded from: classes.dex */
public class SkipLastRowStrategy extends StrategyDecorator {

    /* renamed from: a */
    private boolean f11757a;

    public SkipLastRowStrategy(@NonNull IRowStrategy qVar, boolean z) {
        super(qVar);
        this.f11757a = z;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p123a.StrategyDecorator, com.beloo.widget.chipslayoutmanager.p123a.IRowStrategy
    /* renamed from: a */
    public void mo32242a(AbstractLayouter aVar, List<Item> list) {
        if (!this.f11757a || aVar.m32218f()) {
            super.mo32242a(aVar, list);
        }
    }
}
