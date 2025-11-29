package com.beloo.widget.chipslayoutmanager.p116a;

import android.graphics.Rect;
import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;
import com.beloo.widget.chipslayoutmanager.p117b.Item;
import java.util.List;

/* renamed from: com.beloo.widget.chipslayoutmanager.a.h */
/* loaded from: classes.dex */
class ColumnFillStrategy implements IRowStrategy {
    @Override // com.beloo.widget.chipslayoutmanager.p116a.IRowStrategy
    /* renamed from: a */
    public void mo28394a(AbstractLayouter aVar, List<Item> list) {
        int b = GravityUtil.m28399b(aVar) / aVar.mo28291r();
        int i = b;
        for (Item oVar : list) {
            Rect a = oVar.m28266a();
            if (a.top == aVar.mo28144d()) {
                int d = a.top - aVar.mo28144d();
                a.top = aVar.mo28144d();
                a.bottom -= d;
                a.bottom += i;
            } else {
                a.top += i;
                i += b;
                a.bottom += i;
            }
        }
    }
}
