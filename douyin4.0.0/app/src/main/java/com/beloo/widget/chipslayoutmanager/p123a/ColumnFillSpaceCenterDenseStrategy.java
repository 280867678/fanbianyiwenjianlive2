package com.beloo.widget.chipslayoutmanager.p123a;

import android.graphics.Rect;
import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;
import com.beloo.widget.chipslayoutmanager.p124b.Item;
import java.util.List;

/* renamed from: com.beloo.widget.chipslayoutmanager.a.e */
/* loaded from: classes.dex */
class ColumnFillSpaceCenterDenseStrategy implements IRowStrategy {
    @Override // com.beloo.widget.chipslayoutmanager.p123a.IRowStrategy
    /* renamed from: a */
    public void mo32242a(AbstractLayouter aVar, List<Item> list) {
        int b = GravityUtil.m32247b(aVar) / 2;
        for (Item oVar : list) {
            Rect a = oVar.m32114a();
            a.top += b;
            a.bottom += b;
        }
    }
}
