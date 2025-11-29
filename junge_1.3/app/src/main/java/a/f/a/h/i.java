package a.f.a.h;

import a.f.a.h.d;

/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    public static boolean[] f686a = new boolean[3];

    public static boolean a(d dVar, int i) {
        d.a[] aVarArr = dVar.C;
        if (aVarArr[i] != d.a.MATCH_CONSTRAINT) {
            return false;
        }
        char c2 = 1;
        if (dVar.G != 0.0f) {
            if (i != 0) {
                c2 = 0;
            }
            d.a aVar = aVarArr[c2];
            return false;
        }
        if (i == 0) {
            if (dVar.f671e != 0 || dVar.h != 0 || dVar.i != 0) {
                return false;
            }
        } else if (dVar.f672f != 0 || dVar.k != 0 || dVar.l != 0) {
            return false;
        }
        return true;
    }

    public static void b(d dVar, int i, int i2) {
        int i3 = i * 2;
        int i4 = i3 + 1;
        c[] cVarArr = dVar.A;
        cVarArr[i3].f650a.f690f = dVar.D.s.f650a;
        cVarArr[i3].f650a.f691g = i2;
        cVarArr[i3].f650a.f694b = 1;
        cVarArr[i4].f650a.f690f = cVarArr[i3].f650a;
        cVarArr[i4].f650a.f691g = dVar.j(i);
        dVar.A[i4].f650a.f694b = 1;
    }
}
