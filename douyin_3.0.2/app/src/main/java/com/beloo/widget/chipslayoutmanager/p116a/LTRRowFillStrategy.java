package com.beloo.widget.chipslayoutmanager.p116a;

import android.graphics.Rect;
import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;
import com.beloo.widget.chipslayoutmanager.p117b.Item;
import java.util.List;

/* renamed from: com.beloo.widget.chipslayoutmanager.a.v */
/* loaded from: classes.dex */
class LTRRowFillStrategy implements IRowStrategy {
    @Override // com.beloo.widget.chipslayoutmanager.p116a.IRowStrategy
    /* renamed from: a */
    public void mo28394a(AbstractLayouter aVar, List<Item> list) {
        int a = GravityUtil.m28400a(aVar) / aVar.mo28291r();
        int i = a;
        for (Item oVar : list) {
            Rect a2 = oVar.m28266a();
            if (a2.left == aVar.mo28145c()) {
                int c = a2.left - aVar.mo28145c();
                a2.left = aVar.mo28145c();
                a2.right -= c;
                a2.right += i;
            } else {
                a2.left += i;
                i += a;
                a2.right += i;
            }
        }
    }
}
