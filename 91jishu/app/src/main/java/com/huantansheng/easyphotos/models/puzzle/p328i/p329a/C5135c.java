package com.huantansheng.easyphotos.models.puzzle.p328i.p329a;

import com.huantansheng.easyphotos.models.puzzle.AbstractC5116d;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.a.c */
/* loaded from: classes.dex */
public class C5135c {
    /* renamed from: a */
    public static List<AbstractC5116d> m8139a(int i) {
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        if (i == 1) {
            while (i2 < 4) {
                arrayList.add(new C5134b(i2));
                i2++;
            }
        } else if (i == 2) {
            while (i2 < 2) {
                arrayList.add(new C5137e(i2));
                i2++;
            }
        } else if (i == 3) {
            while (i2 < 6) {
                arrayList.add(new C5136d(i2));
                i2++;
            }
        }
        return arrayList;
    }
}
