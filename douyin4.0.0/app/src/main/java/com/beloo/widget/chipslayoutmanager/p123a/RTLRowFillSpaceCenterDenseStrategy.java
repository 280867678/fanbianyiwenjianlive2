package com.beloo.widget.chipslayoutmanager.p123a;

import android.graphics.Rect;
import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;
import com.beloo.widget.chipslayoutmanager.p124b.Item;
import java.util.List;

/* renamed from: com.beloo.widget.chipslayoutmanager.a.y */
/* loaded from: classes.dex */
class RTLRowFillSpaceCenterDenseStrategy implements IRowStrategy {
    @Override // com.beloo.widget.chipslayoutmanager.p123a.IRowStrategy
    /* renamed from: a */
    public void mo32242a(AbstractLayouter aVar, List<Item> list) {
        int a = GravityUtil.m32248a(aVar) / 2;
        for (Item oVar : list) {
            Rect a2 = oVar.m32114a();
            a2.left -= a;
            a2.right -= a;
        }
    }
}
