package com.beloo.widget.chipslayoutmanager.o;

import android.graphics.Rect;
import com.beloo.widget.chipslayoutmanager.p.a;
import com.beloo.widget.chipslayoutmanager.p.o;
import java.util.List;

/* compiled from: RTLRowFillSpaceStrategy.java */
/* loaded from: classes.dex */
class a0 implements q {
    @Override // com.beloo.widget.chipslayoutmanager.o.q
    public void a(a aVar, List<o> list) {
        if (aVar.s() != 1) {
            int a2 = m.a(aVar) / (aVar.s() - 1);
            int i = 0;
            for (o oVar : list) {
                Rect b2 = oVar.b();
                if (b2.right == aVar.k()) {
                    b2.left += aVar.k() - b2.right;
                    b2.right = aVar.k();
                } else {
                    i += a2;
                    b2.right -= i;
                    b2.left -= i;
                }
            }
        }
    }
}
