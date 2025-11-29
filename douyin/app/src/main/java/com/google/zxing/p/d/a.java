package com.google.zxing.p.d;

import com.google.zxing.NotFoundException;
import com.google.zxing.common.f;
import com.google.zxing.common.h;
import com.google.zxing.l;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Detector.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final com.google.zxing.common.b f7478a;

    /* renamed from: b  reason: collision with root package name */
    private final com.google.zxing.common.l.c f7479b;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Detector.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final l f7480a;

        /* renamed from: b  reason: collision with root package name */
        private final l f7481b;

        /* renamed from: c  reason: collision with root package name */
        private final int f7482c;

        l a() {
            return this.f7480a;
        }

        l b() {
            return this.f7481b;
        }

        int c() {
            return this.f7482c;
        }

        public String toString() {
            return this.f7480a + "/" + this.f7481b + '/' + this.f7482c;
        }

        private b(l lVar, l lVar2, int i) {
            this.f7480a = lVar;
            this.f7481b = lVar2;
            this.f7482c = i;
        }
    }

    /* compiled from: Detector.java */
    /* loaded from: classes2.dex */
    private static final class c implements Serializable, Comparator<b> {
        private c() {
        }

        /* renamed from: a */
        public int compare(b bVar, b bVar2) {
            return bVar.c() - bVar2.c();
        }
    }

    public a(com.google.zxing.common.b bVar) throws NotFoundException {
        this.f7478a = bVar;
        this.f7479b = new com.google.zxing.common.l.c(bVar);
    }

    private b b(l lVar, l lVar2) {
        int a2 = (int) lVar.a();
        int b2 = (int) lVar.b();
        int a3 = (int) lVar2.a();
        int b3 = (int) lVar2.b();
        int i = 0;
        int i2 = 1;
        boolean z = Math.abs(b3 - b2) > Math.abs(a3 - a2);
        if (z) {
            b2 = a2;
            a2 = b2;
            b3 = a3;
            a3 = b3;
        }
        int abs = Math.abs(a3 - a2);
        int abs2 = Math.abs(b3 - b2);
        int i3 = (-abs) / 2;
        int i4 = b2 < b3 ? 1 : -1;
        if (a2 >= a3) {
            i2 = -1;
        }
        boolean b4 = this.f7478a.b(z ? b2 : a2, z ? a2 : b2);
        while (a2 != a3) {
            boolean b5 = this.f7478a.b(z ? b2 : a2, z ? a2 : b2);
            if (b5 != b4) {
                i++;
                b4 = b5;
            }
            i3 += abs2;
            if (i3 > 0) {
                if (b2 == b3) {
                    break;
                }
                b2 += i4;
                i3 -= abs;
            }
            a2 += i2;
        }
        return new b(lVar, lVar2, i);
    }

    public f a() throws NotFoundException {
        l lVar;
        l lVar2;
        com.google.zxing.common.b bVar;
        l lVar3;
        l[] a2 = this.f7479b.a();
        l lVar4 = a2[0];
        l lVar5 = a2[1];
        l lVar6 = a2[2];
        l lVar7 = a2[3];
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(b(lVar4, lVar5));
        arrayList.add(b(lVar4, lVar6));
        arrayList.add(b(lVar5, lVar7));
        arrayList.add(b(lVar6, lVar7));
        l lVar8 = null;
        Collections.sort(arrayList, new c());
        b bVar2 = (b) arrayList.get(0);
        b bVar3 = (b) arrayList.get(1);
        HashMap hashMap = new HashMap();
        a(hashMap, bVar2.a());
        a(hashMap, bVar2.b());
        a(hashMap, bVar3.a());
        a(hashMap, bVar3.b());
        l lVar9 = null;
        l lVar10 = null;
        for (Map.Entry entry : hashMap.entrySet()) {
            l lVar11 = (l) entry.getKey();
            if (((Integer) entry.getValue()).intValue() == 2) {
                lVar9 = lVar11;
            } else if (lVar8 == null) {
                lVar8 = lVar11;
            } else {
                lVar10 = lVar11;
            }
        }
        if (lVar8 == null || lVar9 == null || lVar10 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        l[] lVarArr = {lVar8, lVar9, lVar10};
        l.a(lVarArr);
        l lVar12 = lVarArr[0];
        l lVar13 = lVarArr[1];
        l lVar14 = lVarArr[2];
        if (!hashMap.containsKey(lVar4)) {
            lVar = lVar4;
        } else if (!hashMap.containsKey(lVar5)) {
            lVar = lVar5;
        } else {
            lVar = !hashMap.containsKey(lVar6) ? lVar6 : lVar7;
        }
        int c2 = b(lVar14, lVar).c();
        int c3 = b(lVar12, lVar).c();
        if ((c2 & 1) == 1) {
            c2++;
        }
        int i = c2 + 2;
        if ((c3 & 1) == 1) {
            c3++;
        }
        int i2 = c3 + 2;
        if (i * 4 >= i2 * 7 || i2 * 4 >= i * 7) {
            lVar2 = lVar14;
            lVar3 = a(lVar13, lVar12, lVar14, lVar, i, i2);
            if (lVar3 == null) {
                lVar3 = lVar;
            }
            int c4 = b(lVar2, lVar3).c();
            int c5 = b(lVar12, lVar3).c();
            if ((c4 & 1) == 1) {
                c4++;
            }
            if ((c5 & 1) == 1) {
                c5++;
            }
            bVar = a(this.f7478a, lVar2, lVar13, lVar12, lVar3, c4, c5);
        } else {
            lVar3 = a(lVar13, lVar12, lVar14, lVar, Math.min(i2, i));
            if (lVar3 == null) {
                lVar3 = lVar;
            }
            int max = Math.max(b(lVar14, lVar3).c(), b(lVar12, lVar3).c()) + 1;
            if ((max & 1) == 1) {
                max++;
            }
            bVar = a(this.f7478a, lVar14, lVar13, lVar12, lVar3, max, max);
            lVar2 = lVar14;
        }
        return new f(bVar, new l[]{lVar2, lVar13, lVar12, lVar3});
    }

    private l a(l lVar, l lVar2, l lVar3, l lVar4, int i, int i2) {
        float a2 = a(lVar, lVar2) / i;
        float a3 = a(lVar3, lVar4);
        l lVar5 = new l(lVar4.a() + (((lVar4.a() - lVar3.a()) / a3) * a2), lVar4.b() + (a2 * ((lVar4.b() - lVar3.b()) / a3)));
        float a4 = a(lVar, lVar3) / i2;
        float a5 = a(lVar2, lVar4);
        l lVar6 = new l(lVar4.a() + (((lVar4.a() - lVar2.a()) / a5) * a4), lVar4.b() + (a4 * ((lVar4.b() - lVar2.b()) / a5)));
        if (a(lVar5)) {
            return (a(lVar6) && Math.abs(i - b(lVar3, lVar5).c()) + Math.abs(i2 - b(lVar2, lVar5).c()) > Math.abs(i - b(lVar3, lVar6).c()) + Math.abs(i2 - b(lVar2, lVar6).c())) ? lVar6 : lVar5;
        }
        if (a(lVar6)) {
            return lVar6;
        }
        return null;
    }

    private l a(l lVar, l lVar2, l lVar3, l lVar4, int i) {
        float f = i;
        float a2 = a(lVar, lVar2) / f;
        float a3 = a(lVar3, lVar4);
        l lVar5 = new l(lVar4.a() + (((lVar4.a() - lVar3.a()) / a3) * a2), lVar4.b() + (a2 * ((lVar4.b() - lVar3.b()) / a3)));
        float a4 = a(lVar, lVar3) / f;
        float a5 = a(lVar2, lVar4);
        l lVar6 = new l(lVar4.a() + (((lVar4.a() - lVar2.a()) / a5) * a4), lVar4.b() + (a4 * ((lVar4.b() - lVar2.b()) / a5)));
        if (a(lVar5)) {
            return (a(lVar6) && Math.abs(b(lVar3, lVar5).c() - b(lVar2, lVar5).c()) > Math.abs(b(lVar3, lVar6).c() - b(lVar2, lVar6).c())) ? lVar6 : lVar5;
        }
        if (a(lVar6)) {
            return lVar6;
        }
        return null;
    }

    private boolean a(l lVar) {
        return lVar.a() >= 0.0f && lVar.a() < ((float) this.f7478a.i()) && lVar.b() > 0.0f && lVar.b() < ((float) this.f7478a.f());
    }

    private static int a(l lVar, l lVar2) {
        return com.google.zxing.common.l.a.a(l.a(lVar, lVar2));
    }

    private static void a(Map<l, Integer> map, l lVar) {
        Integer num = map.get(lVar);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        map.put(lVar, Integer.valueOf(i));
    }

    private static com.google.zxing.common.b a(com.google.zxing.common.b bVar, l lVar, l lVar2, l lVar3, l lVar4, int i, int i2) throws NotFoundException {
        float f = i - 0.5f;
        float f2 = i2 - 0.5f;
        return h.a().a(bVar, i, i2, 0.5f, 0.5f, f, 0.5f, f, f2, 0.5f, f2, lVar.a(), lVar.b(), lVar4.a(), lVar4.b(), lVar3.a(), lVar3.b(), lVar2.a(), lVar2.b());
    }
}
