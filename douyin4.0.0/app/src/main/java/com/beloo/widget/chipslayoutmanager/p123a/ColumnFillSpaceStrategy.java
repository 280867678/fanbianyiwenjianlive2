package com.beloo.widget.chipslayoutmanager.p123a;

import android.graphics.Rect;
import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;
import com.beloo.widget.chipslayoutmanager.p124b.Item;
import java.util.List;

/* renamed from: com.beloo.widget.chipslayoutmanager.a.g */
/* loaded from: classes.dex */
class ColumnFillSpaceStrategy implements IRowStrategy {
    @Override // com.beloo.widget.chipslayoutmanager.p123a.IRowStrategy
    /* renamed from: a */
    public void mo32242a(AbstractLayouter aVar, List<Item> list) {
        if (aVar.mo32139r() != 1) {
            int b = GravityUtil.m32247b(aVar) / (aVar.mo32139r() - 1);
            int i = 0;
            for (Item oVar : list) {
                Rect a = oVar.m32114a();
                if (a.top == aVar.mo31993d()) {
                    int d = a.top - aVar.mo31993d();
                    a.top = aVar.mo31993d();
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
