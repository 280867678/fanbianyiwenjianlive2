package com.beloo.widget.chipslayoutmanager.p123a;

import android.graphics.Rect;
import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;
import com.beloo.widget.chipslayoutmanager.p124b.Item;
import java.util.List;

/* renamed from: com.beloo.widget.chipslayoutmanager.a.ab */
/* loaded from: classes.dex */
class RTLRowFillStrategy implements IRowStrategy {
    @Override // com.beloo.widget.chipslayoutmanager.p123a.IRowStrategy
    /* renamed from: a */
    public void mo32242a(AbstractLayouter aVar, List<Item> list) {
        int a = GravityUtil.m32248a(aVar) / aVar.mo32139r();
        int i = a;
        for (Item oVar : list) {
            Rect a2 = oVar.m32114a();
            if (a2.right == aVar.mo31996a()) {
                a2.left += aVar.mo31996a() - a2.right;
                a2.right = aVar.mo31996a();
                a2.left -= i;
            } else {
                a2.right -= i;
                i += a;
                a2.left -= i;
            }
        }
    }
}
