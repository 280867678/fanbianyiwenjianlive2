package com.huantansheng.easyphotos.models.puzzle;

import com.huantansheng.easyphotos.models.puzzle.p329i.p330a.C5109b;
import com.huantansheng.easyphotos.models.puzzle.p329i.p330a.C5110c;
import com.huantansheng.easyphotos.models.puzzle.p329i.p330a.C5111d;
import com.huantansheng.easyphotos.models.puzzle.p329i.p330a.C5112e;
import com.huantansheng.easyphotos.models.puzzle.p329i.p331b.C5113a;
import com.huantansheng.easyphotos.models.puzzle.p329i.p331b.C5114b;
import com.huantansheng.easyphotos.models.puzzle.p329i.p331b.C5115c;
import com.huantansheng.easyphotos.models.puzzle.p329i.p331b.C5116d;
import com.huantansheng.easyphotos.models.puzzle.p329i.p331b.C5118f;
import com.huantansheng.easyphotos.models.puzzle.p329i.p331b.C5119g;
import com.huantansheng.easyphotos.models.puzzle.p329i.p331b.C5120h;
import com.huantansheng.easyphotos.models.puzzle.p329i.p331b.C5121i;
import com.huantansheng.easyphotos.models.puzzle.p329i.p331b.C5122j;
import com.huantansheng.easyphotos.models.puzzle.p329i.p331b.C5123k;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.f */
/* loaded from: classes.dex */
public class C5096f {
    /* renamed from: a */
    public static AbstractC5091d m22912a(int i, int i2, int i3) {
        if (i == 0) {
            return i2 != 1 ? i2 != 2 ? i2 != 3 ? new C5109b(i3) : new C5111d(i3) : new C5112e(i3) : new C5109b(i3);
        }
        switch (i2) {
            case 1:
                return new C5118f(i3);
            case 2:
                return new C5123k(i3);
            case 3:
                return new C5122j(i3);
            case 4:
                return new C5115c(i3);
            case 5:
                return new C5114b(i3);
            case 6:
                return new C5120h(i3);
            case 7:
                return new C5119g(i3);
            case 8:
                return new C5113a(i3);
            case 9:
                return new C5116d(i3);
            default:
                return new C5118f(i3);
        }
    }

    /* renamed from: b */
    public static List<AbstractC5091d> m22913b(int i) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(C5110c.m23057a(i));
        arrayList.addAll(C5121i.m23078a(i));
        return arrayList;
    }
}
