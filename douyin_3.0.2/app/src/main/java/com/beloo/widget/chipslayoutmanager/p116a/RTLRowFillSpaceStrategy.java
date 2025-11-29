package com.beloo.widget.chipslayoutmanager.p116a;

import android.graphics.Rect;
import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;
import com.beloo.widget.chipslayoutmanager.p117b.Item;
import java.util.List;

/* renamed from: com.beloo.widget.chipslayoutmanager.a.aa */
/* loaded from: classes.dex */
class RTLRowFillSpaceStrategy implements IRowStrategy {
    @Override // com.beloo.widget.chipslayoutmanager.p116a.IRowStrategy
    /* renamed from: a */
    public void mo28394a(AbstractLayouter aVar, List<Item> list) {
        if (aVar.mo28291r() != 1) {
            int a = GravityUtil.m28400a(aVar) / (aVar.mo28291r() - 1);
            int i = 0;
            for (Item oVar : list) {
                Rect a2 = oVar.m28266a();
                if (a2.right == aVar.mo28147a()) {
                    a2.left += aVar.mo28147a() - a2.right;
                    a2.right = aVar.mo28147a();
                } else {
                    i += a;
                    a2.right -= i;
                    a2.left -= i;
                }
            }
        }
    }
}
