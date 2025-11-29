package com.beloo.widget.chipslayoutmanager.o;

import android.graphics.Rect;
import com.beloo.widget.chipslayoutmanager.p.a;
import com.beloo.widget.chipslayoutmanager.p.o;
import java.util.List;

/* compiled from: LTRRowFillSpaceStrategy.java */
/* loaded from: classes.dex */
class u implements q {
    @Override // com.beloo.widget.chipslayoutmanager.o.q
    public void a(a aVar, List<o> list) {
        if (aVar.s() != 1) {
            int a2 = m.a(aVar) / (aVar.s() - 1);
            int i = 0;
            for (o oVar : list) {
                Rect b2 = oVar.b();
                if (b2.left == aVar.f()) {
                    int f = b2.left - aVar.f();
                    b2.left = aVar.f();
                    b2.right -= f;
                } else {
                    i += a2;
                    b2.left += i;
                    b2.right += i;
                }
            }
        }
    }
}
