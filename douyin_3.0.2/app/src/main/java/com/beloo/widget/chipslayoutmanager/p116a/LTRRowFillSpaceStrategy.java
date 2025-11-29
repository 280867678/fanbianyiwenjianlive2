package com.beloo.widget.chipslayoutmanager.p116a;

import android.graphics.Rect;
import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;
import com.beloo.widget.chipslayoutmanager.p117b.Item;
import java.util.List;

/* renamed from: com.beloo.widget.chipslayoutmanager.a.u */
/* loaded from: classes.dex */
class LTRRowFillSpaceStrategy implements IRowStrategy {
    @Override // com.beloo.widget.chipslayoutmanager.p116a.IRowStrategy
    /* renamed from: a */
    public void mo28394a(AbstractLayouter aVar, List<Item> list) {
        if (aVar.mo28291r() != 1) {
            int a = GravityUtil.m28400a(aVar) / (aVar.mo28291r() - 1);
            int i = 0;
            for (Item oVar : list) {
                Rect a2 = oVar.m28266a();
                if (a2.left == aVar.mo28145c()) {
                    int c = a2.left - aVar.mo28145c();
                    a2.left = aVar.mo28145c();
                    a2.right -= c;
                } else {
                    i += a;
                    a2.left += i;
                    a2.right += i;
                }
            }
        }
    }
}
