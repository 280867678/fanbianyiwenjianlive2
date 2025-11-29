package com.huantansheng.easyphotos.models.puzzle.p329i.p330a;

import com.huantansheng.easyphotos.models.puzzle.AbstractC5091d;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.a.c */
/* loaded from: classes.dex */
public class C5110c {
    /* renamed from: a */
    public static List<AbstractC5091d> m23057a(int i) {
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        if (i == 1) {
            while (i2 < 4) {
                arrayList.add(new C5109b(i2));
                i2++;
            }
        } else if (i == 2) {
            while (i2 < 2) {
                arrayList.add(new C5112e(i2));
                i2++;
            }
        } else if (i == 3) {
            while (i2 < 6) {
                arrayList.add(new C5111d(i2));
                i2++;
            }
        }
        return arrayList;
    }
}
