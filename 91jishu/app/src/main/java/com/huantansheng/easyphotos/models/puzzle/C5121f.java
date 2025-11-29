package com.huantansheng.easyphotos.models.puzzle;

import com.huantansheng.easyphotos.models.puzzle.p328i.p329a.C5134b;
import com.huantansheng.easyphotos.models.puzzle.p328i.p329a.C5135c;
import com.huantansheng.easyphotos.models.puzzle.p328i.p329a.C5136d;
import com.huantansheng.easyphotos.models.puzzle.p328i.p329a.C5137e;
import com.huantansheng.easyphotos.models.puzzle.p328i.p330b.C5138a;
import com.huantansheng.easyphotos.models.puzzle.p328i.p330b.C5139b;
import com.huantansheng.easyphotos.models.puzzle.p328i.p330b.C5140c;
import com.huantansheng.easyphotos.models.puzzle.p328i.p330b.C5141d;
import com.huantansheng.easyphotos.models.puzzle.p328i.p330b.C5143f;
import com.huantansheng.easyphotos.models.puzzle.p328i.p330b.C5144g;
import com.huantansheng.easyphotos.models.puzzle.p328i.p330b.C5145h;
import com.huantansheng.easyphotos.models.puzzle.p328i.p330b.C5146i;
import com.huantansheng.easyphotos.models.puzzle.p328i.p330b.C5147j;
import com.huantansheng.easyphotos.models.puzzle.p328i.p330b.C5148k;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.f */
/* loaded from: classes.dex */
public class C5121f {
    /* renamed from: a */
    public static AbstractC5116d m8240a(int i, int i2, int i3) {
        if (i == 0) {
            return i2 != 1 ? i2 != 2 ? i2 != 3 ? new C5134b(i3) : new C5136d(i3) : new C5137e(i3) : new C5134b(i3);
        }
        switch (i2) {
            case 1:
                return new C5143f(i3);
            case 2:
                return new C5148k(i3);
            case 3:
                return new C5147j(i3);
            case 4:
                return new C5140c(i3);
            case 5:
                return new C5139b(i3);
            case 6:
                return new C5145h(i3);
            case 7:
                return new C5144g(i3);
            case 8:
                return new C5138a(i3);
            case 9:
                return new C5141d(i3);
            default:
                return new C5143f(i3);
        }
    }

    /* renamed from: b */
    public static List<AbstractC5116d> m8239b(int i) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(C5135c.m8139a(i));
        arrayList.addAll(C5146i.m8136a(i));
        return arrayList;
    }
}
