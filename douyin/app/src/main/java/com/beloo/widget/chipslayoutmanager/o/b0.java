package com.beloo.widget.chipslayoutmanager.o;

import android.graphics.Rect;
import com.beloo.widget.chipslayoutmanager.p.a;
import com.beloo.widget.chipslayoutmanager.p.o;
import java.util.List;

/* compiled from: RTLRowFillStrategy.java */
/* loaded from: classes.dex */
class b0 implements q {
    @Override // com.beloo.widget.chipslayoutmanager.o.q
    public void a(a aVar, List<o> list) {
        int a2 = m.a(aVar) / aVar.s();
        int i = a2;
        for (o oVar : list) {
            Rect b2 = oVar.b();
            if (b2.right == aVar.k()) {
                b2.left += aVar.k() - b2.right;
                b2.right = aVar.k();
                b2.left -= i;
            } else {
                b2.right -= i;
                i += a2;
                b2.left -= i;
            }
        }
    }
}
