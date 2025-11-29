package com.beloo.widget.chipslayoutmanager.p116a;

import android.graphics.Rect;
import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;
import com.beloo.widget.chipslayoutmanager.p117b.Item;
import java.util.List;

/* renamed from: com.beloo.widget.chipslayoutmanager.a.f */
/* loaded from: classes.dex */
class ColumnFillSpaceCenterStrategy implements IRowStrategy {
    @Override // com.beloo.widget.chipslayoutmanager.p116a.IRowStrategy
    /* renamed from: a */
    public void mo28394a(AbstractLayouter aVar, List<Item> list) {
        int b = GravityUtil.m28399b(aVar) / (aVar.mo28291r() + 1);
        int i = 0;
        for (Item oVar : list) {
            Rect a = oVar.m28266a();
            i += b;
            a.top += i;
            a.bottom += i;
        }
    }
}
