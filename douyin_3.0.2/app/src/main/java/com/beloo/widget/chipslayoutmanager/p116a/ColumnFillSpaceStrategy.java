package com.beloo.widget.chipslayoutmanager.p116a;

import android.graphics.Rect;
import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;
import com.beloo.widget.chipslayoutmanager.p117b.Item;
import java.util.List;

/* renamed from: com.beloo.widget.chipslayoutmanager.a.g */
/* loaded from: classes.dex */
class ColumnFillSpaceStrategy implements IRowStrategy {
    @Override // com.beloo.widget.chipslayoutmanager.p116a.IRowStrategy
    /* renamed from: a */
    public void mo28394a(AbstractLayouter aVar, List<Item> list) {
        if (aVar.mo28291r() != 1) {
            int b = GravityUtil.m28399b(aVar) / (aVar.mo28291r() - 1);
            int i = 0;
            for (Item oVar : list) {
                Rect a = oVar.m28266a();
                if (a.top == aVar.mo28144d()) {
                    int d = a.top - aVar.mo28144d();
                    a.top = aVar.mo28144d();
                    a.bottom -= d;
                } else {
                    i += b;
                    a.top += i;
                    a.bottom += i;
                }
            }
        }
    }
}
