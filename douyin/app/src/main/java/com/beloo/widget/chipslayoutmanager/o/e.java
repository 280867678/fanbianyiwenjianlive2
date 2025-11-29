package com.beloo.widget.chipslayoutmanager.o;

import android.graphics.Rect;
import com.beloo.widget.chipslayoutmanager.p.a;
import com.beloo.widget.chipslayoutmanager.p.o;
import java.util.List;

/* compiled from: ColumnFillSpaceCenterDenseStrategy.java */
/* loaded from: classes.dex */
class e implements q {
    @Override // com.beloo.widget.chipslayoutmanager.o.q
    public void a(a aVar, List<o> list) {
        int b2 = m.b(aVar) / 2;
        for (o oVar : list) {
            Rect b3 = oVar.b();
            b3.top += b2;
            b3.bottom += b2;
        }
    }
}
