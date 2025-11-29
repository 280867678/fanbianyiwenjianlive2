package com.huantansheng.easyphotos.models.puzzle;

import com.huantansheng.easyphotos.models.puzzle.p333i.p334a.C5207b;
import com.huantansheng.easyphotos.models.puzzle.p333i.p334a.C5208c;
import com.huantansheng.easyphotos.models.puzzle.p333i.p334a.C5209d;
import com.huantansheng.easyphotos.models.puzzle.p333i.p334a.C5210e;
import com.huantansheng.easyphotos.models.puzzle.p333i.p335b.C5211a;
import com.huantansheng.easyphotos.models.puzzle.p333i.p335b.C5212b;
import com.huantansheng.easyphotos.models.puzzle.p333i.p335b.C5213c;
import com.huantansheng.easyphotos.models.puzzle.p333i.p335b.C5214d;
import com.huantansheng.easyphotos.models.puzzle.p333i.p335b.C5216f;
import com.huantansheng.easyphotos.models.puzzle.p333i.p335b.C5217g;
import com.huantansheng.easyphotos.models.puzzle.p333i.p335b.C5218h;
import com.huantansheng.easyphotos.models.puzzle.p333i.p335b.C5219i;
import com.huantansheng.easyphotos.models.puzzle.p333i.p335b.C5220j;
import com.huantansheng.easyphotos.models.puzzle.p333i.p335b.C5221k;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.f */
/* loaded from: classes.dex */
public class C5194f {
    /* renamed from: a */
    public static AbstractC5189d m9150a(int i, int i2, int i3) {
        if (i == 0) {
            return i2 != 1 ? i2 != 2 ? i2 != 3 ? new C5207b(i3) : new C5209d(i3) : new C5210e(i3) : new C5207b(i3);
        }
        switch (i2) {
            case 1:
                return new C5216f(i3);
            case 2:
                return new C5221k(i3);
            case 3:
                return new C5220j(i3);
            case 4:
                return new C5213c(i3);
            case 5:
                return new C5212b(i3);
            case 6:
                return new C5218h(i3);
            case 7:
                return new C5217g(i3);
            case 8:
                return new C5211a(i3);
            case 9:
                return new C5214d(i3);
            default:
                return new C5216f(i3);
        }
    }

    /* renamed from: b */
    public static List<AbstractC5189d> m9149b(int i) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(C5208c.m9049a(i));
        arrayList.addAll(C5219i.m9046a(i));
        return arrayList;
    }
}
