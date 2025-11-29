package com.beloo.widget.chipslayoutmanager.o;

import android.graphics.Rect;
import com.beloo.widget.chipslayoutmanager.p.a;
import com.beloo.widget.chipslayoutmanager.p.o;
import java.util.List;

/* compiled from: LTRRowFillSpaceCenterStrategy.java */
/* loaded from: classes.dex */
class t implements q {
    @Override // com.beloo.widget.chipslayoutmanager.o.q
    public void a(a aVar, List<o> list) {
        int a2 = m.a(aVar) / (aVar.s() + 1);
        int i = 0;
        for (o oVar : list) {
            Rect b2 = oVar.b();
            i += a2;
            b2.left += i;
            b2.right += i;
        }
    }
}
