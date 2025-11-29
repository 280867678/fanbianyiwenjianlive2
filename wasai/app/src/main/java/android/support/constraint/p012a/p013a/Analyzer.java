package android.support.constraint.p012a.p013a;

import android.support.constraint.p012a.p013a.ConstraintAnchor;
import android.support.constraint.p012a.p013a.ConstraintWidget;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: android.support.constraint.a.a.a */
/* loaded from: classes.dex */
public class Analyzer {
    /* renamed from: a */
    public static void m26091a(ConstraintWidgetContainer gVar) {
        if ((gVar.m25989J() & 32) != 32) {
            m26087b(gVar);
            return;
        }
        gVar.f407ax = true;
        gVar.f402as = false;
        gVar.f403at = false;
        gVar.f404au = false;
        ArrayList<ConstraintWidget> arrayList = gVar.f459az;
        List<ConstraintWidgetGroup> list = gVar.f401ar;
        boolean z = gVar.m26062F() == ConstraintWidget.EnumC0050a.WRAP_CONTENT;
        boolean z2 = gVar.m26061G() == ConstraintWidget.EnumC0050a.WRAP_CONTENT;
        boolean z3 = z || z2;
        list.clear();
        for (ConstraintWidget fVar : arrayList) {
            fVar.f371r = null;
            fVar.f331Y = false;
            fVar.mo26043b();
        }
        for (ConstraintWidget fVar2 : arrayList) {
            if (fVar2.f371r == null && !m26092a(fVar2, list, z3)) {
                m26087b(gVar);
                gVar.f407ax = false;
                return;
            }
        }
        int i = 0;
        int i2 = 0;
        for (ConstraintWidgetGroup hVar : list) {
            i = Math.max(i, m26089a(hVar, 0));
            i2 = Math.max(i2, m26089a(hVar, 1));
        }
        if (z) {
            gVar.m26050a(ConstraintWidget.EnumC0050a.FIXED);
            gVar.m26016j(i);
            gVar.f402as = true;
            gVar.f403at = true;
            gVar.f405av = i;
        }
        if (z2) {
            gVar.m26040b(ConstraintWidget.EnumC0050a.FIXED);
            gVar.m26014k(i2);
            gVar.f402as = true;
            gVar.f404au = true;
            gVar.f406aw = i2;
        }
        m26088a(list, 0, gVar.m26005p());
        m26088a(list, 1, gVar.m26001r());
    }

    /* renamed from: a */
    private static boolean m26092a(ConstraintWidget fVar, List<ConstraintWidgetGroup> list, boolean z) {
        ConstraintWidgetGroup hVar = new ConstraintWidgetGroup(new ArrayList(), true);
        list.add(hVar);
        return m26093a(fVar, hVar, list, z);
    }

    /* renamed from: a */
    private static boolean m26093a(ConstraintWidget fVar, ConstraintWidgetGroup hVar, List<ConstraintWidgetGroup> list, boolean z) {
        if (fVar == null) {
            return true;
        }
        fVar.f330X = false;
        ConstraintWidgetContainer gVar = (ConstraintWidgetContainer) fVar.m26015k();
        if (fVar.f371r == null) {
            fVar.f329W = true;
            hVar.f409a.add(fVar);
            fVar.f371r = hVar;
            if (fVar.f372s.f281c == null && fVar.f374u.f281c == null && fVar.f373t.f281c == null && fVar.f375v.f281c == null && fVar.f376w.f281c == null && fVar.f379z.f281c == null) {
                m26090a(gVar, fVar, hVar);
                if (z) {
                    return false;
                }
            }
            if (!(fVar.f373t.f281c == null || fVar.f375v.f281c == null)) {
                gVar.m26061G();
                ConstraintWidget.EnumC0050a aVar = ConstraintWidget.EnumC0050a.WRAP_CONTENT;
                if (z) {
                    m26090a(gVar, fVar, hVar);
                    return false;
                } else if (!(fVar.f373t.f281c.f279a == fVar.m26015k() && fVar.f375v.f281c.f279a == fVar.m26015k())) {
                    m26090a(gVar, fVar, hVar);
                }
            }
            if (!(fVar.f372s.f281c == null || fVar.f374u.f281c == null)) {
                gVar.m26062F();
                ConstraintWidget.EnumC0050a aVar2 = ConstraintWidget.EnumC0050a.WRAP_CONTENT;
                if (z) {
                    m26090a(gVar, fVar, hVar);
                    return false;
                } else if (!(fVar.f372s.f281c.f279a == fVar.m26015k() && fVar.f374u.f281c.f279a == fVar.m26015k())) {
                    m26090a(gVar, fVar, hVar);
                }
            }
            if (((fVar.m26062F() == ConstraintWidget.EnumC0050a.MATCH_CONSTRAINT) ^ (fVar.m26061G() == ConstraintWidget.EnumC0050a.MATCH_CONSTRAINT)) && fVar.f314G != 0.0f) {
                m26097a(fVar);
            } else if (fVar.m26062F() == ConstraintWidget.EnumC0050a.MATCH_CONSTRAINT || fVar.m26061G() == ConstraintWidget.EnumC0050a.MATCH_CONSTRAINT) {
                m26090a(gVar, fVar, hVar);
                if (z) {
                    return false;
                }
            }
            if (((fVar.f372s.f281c == null && fVar.f374u.f281c == null) || ((fVar.f372s.f281c != null && fVar.f372s.f281c.f279a == fVar.f311D && fVar.f374u.f281c == null) || ((fVar.f374u.f281c != null && fVar.f374u.f281c.f279a == fVar.f311D && fVar.f372s.f281c == null) || (fVar.f372s.f281c != null && fVar.f372s.f281c.f279a == fVar.f311D && fVar.f374u.f281c != null && fVar.f374u.f281c.f279a == fVar.f311D)))) && fVar.f379z.f281c == null && !(fVar instanceof Guideline) && !(fVar instanceof Helper)) {
                hVar.f414f.add(fVar);
            }
            if (((fVar.f373t.f281c == null && fVar.f375v.f281c == null) || ((fVar.f373t.f281c != null && fVar.f373t.f281c.f279a == fVar.f311D && fVar.f375v.f281c == null) || ((fVar.f375v.f281c != null && fVar.f375v.f281c.f279a == fVar.f311D && fVar.f373t.f281c == null) || (fVar.f373t.f281c != null && fVar.f373t.f281c.f279a == fVar.f311D && fVar.f375v.f281c != null && fVar.f375v.f281c.f279a == fVar.f311D)))) && fVar.f379z.f281c == null && fVar.f376w.f281c == null && !(fVar instanceof Guideline) && !(fVar instanceof Helper)) {
                hVar.f415g.add(fVar);
            }
            if (fVar instanceof Helper) {
                m26090a(gVar, fVar, hVar);
                if (z) {
                    return false;
                }
                Helper jVar = (Helper) fVar;
                for (int i = 0; i < jVar.f431aj; i++) {
                    if (!m26093a(jVar.f430ai[i], hVar, list, z)) {
                        return false;
                    }
                }
            }
            int length = fVar.f308A.length;
            for (int i2 = 0; i2 < length; i2++) {
                ConstraintAnchor eVar = fVar.f308A[i2];
                if (!(eVar.f281c == null || eVar.f281c.f279a == fVar.m26015k())) {
                    if (eVar.f280b == ConstraintAnchor.EnumC0048c.CENTER) {
                        m26090a(gVar, fVar, hVar);
                        if (z) {
                            return false;
                        }
                    } else {
                        m26098a(eVar);
                    }
                    if (!m26093a(eVar.f281c.f279a, hVar, list, z)) {
                        return false;
                    }
                }
            }
            return true;
        }
        if (fVar.f371r != hVar) {
            hVar.f409a.addAll(fVar.f371r.f409a);
            hVar.f414f.addAll(fVar.f371r.f414f);
            hVar.f415g.addAll(fVar.f371r.f415g);
            if (!fVar.f371r.f412d) {
                hVar.f412d = false;
            }
            list.remove(fVar.f371r);
            for (ConstraintWidget fVar2 : fVar.f371r.f409a) {
                fVar2.f371r = hVar;
            }
        }
        return true;
    }

    /* renamed from: a */
    private static void m26090a(ConstraintWidgetContainer gVar, ConstraintWidget fVar, ConstraintWidgetGroup hVar) {
        hVar.f412d = false;
        gVar.f407ax = false;
        fVar.f329W = false;
    }

    /* renamed from: a */
    private static int m26089a(ConstraintWidgetGroup hVar, int i) {
        int i2 = i * 2;
        List<ConstraintWidget> a = hVar.m25968a(i);
        int size = a.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            ConstraintWidget fVar = a.get(i4);
            int i5 = i2 + 1;
            i3 = Math.max(i3, m26094a(fVar, i, fVar.f308A[i5].f281c == null || !(fVar.f308A[i2].f281c == null || fVar.f308A[i5].f281c == null), 0));
        }
        hVar.f413e[i] = i3;
        return i3;
    }

    /* renamed from: a */
    private static int m26094a(ConstraintWidget fVar, int i, boolean z, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        ConstraintWidget k;
        int i13 = 0;
        if (!fVar.f329W) {
            return 0;
        }
        boolean z2 = fVar.f376w.f281c != null && i == 1;
        if (z) {
            i6 = fVar.m26065A();
            i5 = fVar.m26001r() - fVar.m26065A();
            i4 = i * 2;
            i3 = i4 + 1;
        } else {
            i6 = fVar.m26001r() - fVar.m26065A();
            i5 = fVar.m26065A();
            i3 = i * 2;
            i4 = i3 + 1;
        }
        if (fVar.f308A[i3].f281c == null || fVar.f308A[i4].f281c != null) {
            i7 = i3;
            i8 = 1;
        } else {
            i7 = i4;
            i4 = i3;
            i8 = -1;
        }
        int i14 = z2 ? i2 - i6 : i2;
        int e = (fVar.f308A[i4].m26071e() * i8) + m26096a(fVar, i);
        int i15 = i14 + e;
        int p = (i == 0 ? fVar.m26005p() : fVar.m26001r()) * i8;
        Iterator<ResolutionNode> it2 = fVar.f308A[i4].m26079a().f447h.iterator();
        while (it2.hasNext()) {
            i13 = Math.max(i13, m26094a(((ResolutionAnchor) it2.next()).f433a.f279a, i, z, i15));
        }
        int i16 = 0;
        for (Iterator<ResolutionNode> it3 = fVar.f308A[i7].m26079a().f447h.iterator(); it3.hasNext(); it3 = it3) {
            i16 = Math.max(i16, m26094a(((ResolutionAnchor) it3.next()).f433a.f279a, i, z, p + i15));
        }
        if (z2) {
            i13 -= i6;
            i9 = i16 + i5;
            i10 = 1;
        } else {
            i9 = i16 + ((i == 0 ? fVar.m26005p() : fVar.m26001r()) * i8);
            i10 = 1;
        }
        if (i == i10) {
            Iterator<ResolutionNode> it4 = fVar.f376w.m26079a().f447h.iterator();
            int i17 = 0;
            while (it4.hasNext()) {
                ResolutionAnchor mVar = (ResolutionAnchor) it4.next();
                if (i8 == i10) {
                    i17 = Math.max(i17, m26094a(mVar.f433a.f279a, i, z, i6 + i15));
                    i7 = i7;
                } else {
                    i7 = i7;
                    i17 = Math.max(i17, m26094a(mVar.f433a.f279a, i, z, (i5 * i8) + i15));
                }
                it4 = it4;
                i10 = 1;
            }
            i11 = i7;
            i12 = (fVar.f376w.m26079a().f447h.size() <= 0 || z2) ? i17 : i8 == 1 ? i17 + i6 : i17 - i5;
        } else {
            i11 = i7;
            i12 = 0;
        }
        int max = e + Math.max(i13, Math.max(i9, i12));
        int i18 = i15 + p;
        if (i8 == -1) {
            i15 = i18;
            i18 = i15;
        }
        if (z) {
            Optimizer.m25947a(fVar, i, i15);
            fVar.m26054a(i15, i18, i);
        } else {
            fVar.f371r.m25966a(fVar, i);
            fVar.m26025e(i15, i);
        }
        if (fVar.m25996t(i) == ConstraintWidget.EnumC0050a.MATCH_CONSTRAINT && fVar.f314G != 0.0f) {
            fVar.f371r.m25966a(fVar, i);
        }
        if (fVar.f308A[i4].f281c != null && fVar.f308A[i11].f281c != null && fVar.f308A[i4].f281c.f279a == (k = fVar.m26015k()) && fVar.f308A[i11].f281c.f279a == k) {
            fVar.f371r.m25966a(fVar, i);
        }
        return max;
    }

    /* renamed from: a */
    private static void m26098a(ConstraintAnchor eVar) {
        ResolutionAnchor a = eVar.m26079a();
        if (eVar.f281c != null && eVar.f281c.f281c != eVar) {
            eVar.f281c.m26079a().m25930a(a);
        }
    }

    /* renamed from: b */
    private static void m26087b(ConstraintWidgetContainer gVar) {
        gVar.f401ar.clear();
        gVar.f401ar.add(0, new ConstraintWidgetGroup(gVar.f459az));
    }

    /* renamed from: a */
    public static void m26088a(List<ConstraintWidgetGroup> list, int i, int i2) {
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            for (ConstraintWidget fVar : list.get(i3).m25963b(i)) {
                if (fVar.f329W) {
                    m26095a(fVar, i, i2);
                }
            }
        }
    }

    /* renamed from: a */
    private static void m26095a(ConstraintWidget fVar, int i, int i2) {
        int i3 = i * 2;
        ConstraintAnchor eVar = fVar.f308A[i3];
        ConstraintAnchor eVar2 = fVar.f308A[i3 + 1];
        if ((eVar.f281c == null || eVar2.f281c == null) ? false : true) {
            Optimizer.m25947a(fVar, i, m26096a(fVar, i) + eVar.m26071e());
        } else if (fVar.f314G == 0.0f || fVar.m25996t(i) != ConstraintWidget.EnumC0050a.MATCH_CONSTRAINT) {
            int p = i2 - fVar.m26004p(i);
            int f = p - fVar.m26024f(i);
            fVar.m26054a(f, p, i);
            Optimizer.m25947a(fVar, i, f);
        } else {
            int a = m26097a(fVar);
            int i4 = (int) fVar.f308A[i3].m26079a().f438f;
            eVar2.m26079a().f437e = eVar.m26079a();
            eVar2.m26079a().f438f = a;
            eVar2.m26079a().f448i = 1;
            fVar.m26054a(i4, i4 + a, i);
        }
    }

    /* renamed from: a */
    private static int m26096a(ConstraintWidget fVar, int i) {
        int i2 = i * 2;
        ConstraintAnchor eVar = fVar.f308A[i2];
        ConstraintAnchor eVar2 = fVar.f308A[i2 + 1];
        if (eVar.f281c == null || eVar.f281c.f279a != fVar.f311D || eVar2.f281c == null || eVar2.f281c.f279a != fVar.f311D) {
            return 0;
        }
        return (int) ((((fVar.f311D.m26024f(i) - eVar.m26071e()) - eVar2.m26071e()) - fVar.m26024f(i)) * (i == 0 ? fVar.f325S : fVar.f326T));
    }

    /* renamed from: a */
    private static int m26097a(ConstraintWidget fVar) {
        int i;
        int i2;
        if (fVar.m26062F() == ConstraintWidget.EnumC0050a.MATCH_CONSTRAINT) {
            if (fVar.f315H == 0) {
                i2 = (int) (fVar.m26001r() * fVar.f314G);
            } else {
                i2 = (int) (fVar.m26001r() / fVar.f314G);
            }
            fVar.m26016j(i2);
            return i2;
        } else if (fVar.m26061G() != ConstraintWidget.EnumC0050a.MATCH_CONSTRAINT) {
            return -1;
        } else {
            if (fVar.f315H == 1) {
                i = (int) (fVar.m26005p() * fVar.f314G);
            } else {
                i = (int) (fVar.m26005p() / fVar.f314G);
            }
            fVar.m26014k(i);
            return i;
        }
    }
}
