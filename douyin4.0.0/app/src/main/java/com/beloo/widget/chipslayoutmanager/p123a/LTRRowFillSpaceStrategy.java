package com.beloo.widget.chipslayoutmanager.p123a;

import android.graphics.Rect;
import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;
import com.beloo.widget.chipslayoutmanager.p124b.Item;
import java.util.List;

/* renamed from: com.beloo.widget.chipslayoutmanager.a.u */
/* loaded from: classes.dex */
class LTRRowFillSpaceStrategy implements IRowStrategy {
    @Override // com.beloo.widget.chipslayoutmanager.p123a.IRowStrategy
    /* renamed from: a */
    public void mo32242a(AbstractLayouter aVar, List<Item> list) {
        if (aVar.mo32139r() != 1) {
            int a = GravityUtil.m32248a(aVar) / (aVar.mo32139r() - 1);
            int i = 0;
            for (Item oVar : list) {
                Rect a2 = oVar.m32114a();
                if (a2.left == aVar.mo31994c()) {
                    int c = a2.left - aVar.mo31994c();
                    a2.left = aVar.mo31994c();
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
