package com.beloo.widget.chipslayoutmanager.o;

import android.graphics.Rect;
import com.beloo.widget.chipslayoutmanager.p.a;
import com.beloo.widget.chipslayoutmanager.p.o;
import java.util.List;

/* compiled from: LTRRowFillSpaceCenterDenseStrategy.java */
/* loaded from: classes.dex */
class s implements q {
    @Override // com.beloo.widget.chipslayoutmanager.o.q
    public void a(a aVar, List<o> list) {
        int a2 = m.a(aVar) / 2;
        for (o oVar : list) {
            Rect b2 = oVar.b();
            b2.left += a2;
            b2.right += a2;
        }
    }
}
