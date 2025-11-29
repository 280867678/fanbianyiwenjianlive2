package com.beloo.widget.chipslayoutmanager.o;

import android.graphics.Rect;
import com.beloo.widget.chipslayoutmanager.p.a;
import com.beloo.widget.chipslayoutmanager.p.o;
import java.util.List;

/* compiled from: ColumnFillStrategy.java */
/* loaded from: classes.dex */
class h implements q {
    @Override // com.beloo.widget.chipslayoutmanager.o.q
    public void a(a aVar, List<o> list) {
        int b2 = m.b(aVar) / aVar.s();
        int i = b2;
        for (o oVar : list) {
            Rect b3 = oVar.b();
            if (b3.top == aVar.c()) {
                int c2 = b3.top - aVar.c();
                b3.top = aVar.c();
                b3.bottom -= c2;
                b3.bottom += i;
            } else {
                b3.top += i;
                i += b2;
                b3.bottom += i;
            }
        }
    }
}
