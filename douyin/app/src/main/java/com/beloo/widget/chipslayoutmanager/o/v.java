package com.beloo.widget.chipslayoutmanager.o;

import android.graphics.Rect;
import com.beloo.widget.chipslayoutmanager.p.a;
import com.beloo.widget.chipslayoutmanager.p.o;
import java.util.List;

/* compiled from: LTRRowFillStrategy.java */
/* loaded from: classes.dex */
class v implements q {
    @Override // com.beloo.widget.chipslayoutmanager.o.q
    public void a(a aVar, List<o> list) {
        int a2 = m.a(aVar) / aVar.s();
        int i = a2;
        for (o oVar : list) {
            Rect b2 = oVar.b();
            if (b2.left == aVar.f()) {
                int f = b2.left - aVar.f();
                b2.left = aVar.f();
                b2.right -= f;
                b2.right += i;
            } else {
                b2.left += i;
                i += a2;
                b2.right += i;
            }
        }
    }
}
