package a.d.a.i;

import a.d.a.i.c;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: ConstraintWidgetGroup.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a */
    public List<d> f814a;

    /* renamed from: b */
    public int f815b;
    public int c;
    public boolean d;
    public final int[] e;
    public List<d> f;
    public List<d> g;
    public HashSet<d> h;
    public HashSet<d> i;
    public List<d> j;
    public List<d> k;

    public f(List<d> list) {
        this.f815b = -1;
        this.c = -1;
        this.d = false;
        this.e = new int[]{this.f815b, this.c};
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new HashSet<>();
        this.i = new HashSet<>();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.f814a = list;
    }

    public List<d> a(int i) {
        if (i == 0) {
            return this.f;
        }
        if (i != 1) {
            return null;
        }
        return this.g;
    }

    public Set<d> b(int i) {
        if (i == 0) {
            return this.h;
        }
        if (i != 1) {
            return null;
        }
        return this.i;
    }

    public void a(d dVar, int i) {
        if (i == 0) {
            this.h.add(dVar);
        } else if (i != 1) {
        } else {
            this.i.add(dVar);
        }
    }

    public final void a(ArrayList<d> arrayList, d dVar) {
        d dVar2;
        if (dVar.d0) {
            return;
        }
        arrayList.add(dVar);
        dVar.d0 = true;
        if (dVar.j()) {
            return;
        }
        if (dVar instanceof h) {
            h hVar = (h) dVar;
            int i = hVar.l0;
            for (int i2 = 0; i2 < i; i2++) {
                a(arrayList, hVar.k0[i2]);
            }
        }
        int length = dVar.A.length;
        for (int i3 = 0; i3 < length; i3++) {
            c cVar = dVar.A[i3].d;
            if (cVar != null && (dVar2 = cVar.f807b) != dVar.D) {
                a(arrayList, dVar2);
            }
        }
    }

    public f(List<d> list, boolean z) {
        this.f815b = -1;
        this.c = -1;
        this.d = false;
        this.e = new int[]{this.f815b, this.c};
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new HashSet<>();
        this.i = new HashSet<>();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.f814a = list;
        this.d = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(d dVar) {
        c cVar;
        int i;
        c cVar2;
        c cVar3;
        if (!dVar.b0 || dVar.j()) {
            return;
        }
        boolean z = false;
        boolean z2 = dVar.u.d != null;
        if (z2) {
            cVar = dVar.u.d;
        } else {
            cVar = dVar.s.d;
        }
        if (cVar != null) {
            d dVar2 = cVar.f807b;
            if (!dVar2.c0) {
                a(dVar2);
            }
            c.EnumC0004c enumC0004c = cVar.c;
            if (enumC0004c == c.EnumC0004c.RIGHT) {
                d dVar3 = cVar.f807b;
                i = dVar3.h() + dVar3.I;
            } else if (enumC0004c == c.EnumC0004c.LEFT) {
                i = cVar.f807b.I;
            }
            int b2 = !z2 ? i - dVar.u.b() : i + dVar.h() + dVar.s.b();
            dVar.a(b2 - dVar.h(), b2);
            cVar2 = dVar.w.d;
            if (cVar2 == null) {
                d dVar4 = cVar2.f807b;
                if (!dVar4.c0) {
                    a(dVar4);
                }
                d dVar5 = cVar2.f807b;
                int i2 = (dVar5.J + dVar5.Q) - dVar.Q;
                dVar.c(i2, dVar.F + i2);
                dVar.c0 = true;
                return;
            }
            if (dVar.v.d != null) {
                z = true;
            }
            if (z) {
                cVar3 = dVar.v.d;
            } else {
                cVar3 = dVar.t.d;
            }
            if (cVar3 != null) {
                d dVar6 = cVar3.f807b;
                if (!dVar6.c0) {
                    a(dVar6);
                }
                c.EnumC0004c enumC0004c2 = cVar3.c;
                if (enumC0004c2 == c.EnumC0004c.BOTTOM) {
                    d dVar7 = cVar3.f807b;
                    b2 = dVar7.J + dVar7.c();
                } else if (enumC0004c2 == c.EnumC0004c.TOP) {
                    b2 = cVar3.f807b.J;
                }
            }
            int b3 = z ? b2 - dVar.v.b() : b2 + dVar.c() + dVar.t.b();
            dVar.c(b3 - dVar.c(), b3);
            dVar.c0 = true;
            return;
        }
        i = 0;
        if (!z2) {
        }
        dVar.a(b2 - dVar.h(), b2);
        cVar2 = dVar.w.d;
        if (cVar2 == null) {
        }
    }
}
