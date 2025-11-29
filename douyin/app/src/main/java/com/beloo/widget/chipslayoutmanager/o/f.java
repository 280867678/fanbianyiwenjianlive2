package com.beloo.widget.chipslayoutmanager.o;

import android.graphics.Rect;
import com.beloo.widget.chipslayoutmanager.p.a;
import com.beloo.widget.chipslayoutmanager.p.o;
import java.util.List;

/* compiled from: ColumnFillSpaceCenterStrategy.java */
/* loaded from: classes.dex */
class f implements q {
    @Override // com.beloo.widget.chipslayoutmanager.o.q
    public void a(a aVar, List<o> list) {
        int b2 = m.b(aVar) / (aVar.s() + 1);
        int i = 0;
        for (o oVar : list) {
            Rect b3 = oVar.b();
            i += b2;
            b3.top += i;
            b3.bottom += i;
        }
    }
}
