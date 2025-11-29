package androidx.constraintlayout.solver.widgets.m;

import androidx.constraintlayout.solver.widgets.d;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RunGroup.java */
/* loaded from: classes.dex */
public class m {
    public static final int h = 0;
    public static final int i = 1;
    public static final int j = 2;
    public static int k;

    /* renamed from: c  reason: collision with root package name */
    p f535c;

    /* renamed from: d  reason: collision with root package name */
    p f536d;
    int f;
    int g;

    /* renamed from: a  reason: collision with root package name */
    public int f533a = 0;

    /* renamed from: b  reason: collision with root package name */
    public boolean f534b = false;
    ArrayList<p> e = new ArrayList<>();

    public m(p pVar, int i2) {
        this.f535c = null;
        this.f536d = null;
        this.f = 0;
        int i3 = k;
        this.f = i3;
        k = i3 + 1;
        this.f535c = pVar;
        this.f536d = pVar;
        this.g = i2;
    }

    private long b(f fVar, long j2) {
        p pVar = fVar.f526d;
        if (pVar instanceof k) {
            return j2;
        }
        int size = fVar.k.size();
        long j3 = j2;
        for (int i2 = 0; i2 < size; i2++) {
            d dVar = fVar.k.get(i2);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f526d != pVar) {
                    j3 = Math.max(j3, b(fVar2, fVar2.f + j2));
                }
            }
        }
        if (fVar != pVar.h) {
            return j3;
        }
        long d2 = j2 + pVar.d();
        return Math.max(Math.max(j3, b(pVar.i, d2)), d2 - pVar.i.f);
    }

    public void a(p pVar) {
        this.e.add(pVar);
        this.f536d = pVar;
    }

    private long a(f fVar, long j2) {
        p pVar = fVar.f526d;
        if (pVar instanceof k) {
            return j2;
        }
        int size = fVar.k.size();
        long j3 = j2;
        for (int i2 = 0; i2 < size; i2++) {
            d dVar = fVar.k.get(i2);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f526d != pVar) {
                    j3 = Math.min(j3, a(fVar2, fVar2.f + j2));
                }
            }
        }
        if (fVar != pVar.i) {
            return j3;
        }
        long d2 = j2 - pVar.d();
        return Math.min(Math.min(j3, a(pVar.h, d2)), d2 - pVar.h.f);
    }

    public long a(d dVar, int i2) {
        int i3;
        long j2;
        p pVar;
        f fVar;
        f fVar2;
        p pVar2;
        p pVar3 = this.f535c;
        long j3 = 0;
        if (pVar3 instanceof c) {
            if (((c) pVar3).f != i2) {
                return 0L;
            }
        } else if (i2 == 0) {
            if (!(pVar3 instanceof l)) {
                return 0L;
            }
        } else if (!(pVar3 instanceof n)) {
            return 0L;
        }
        f fVar3 = (i2 == 0 ? dVar.e : dVar.f).h;
        f fVar4 = (i2 == 0 ? dVar.e : dVar.f).i;
        boolean contains = this.f535c.h.l.contains(fVar3);
        boolean contains2 = this.f535c.i.l.contains(fVar4);
        long d2 = this.f535c.d();
        if (contains && contains2) {
            long b2 = b(this.f535c.h, 0L);
            long a2 = a(this.f535c.i, 0L);
            long j4 = b2 - d2;
            int i4 = this.f535c.i.f;
            if (j4 >= (-i4)) {
                j4 += i4;
            }
            int i5 = this.f535c.h.f;
            long j5 = ((-a2) - d2) - i5;
            if (j5 >= i5) {
                j5 -= i5;
            }
            float a3 = this.f535c.f547b.a(i2);
            if (a3 > 0.0f) {
                j3 = (((float) j5) / a3) + (((float) j4) / (1.0f - a3));
            }
            float f = (float) j3;
            long j6 = (f * a3) + 0.5f + d2 + (f * (1.0f - a3)) + 0.5f;
            j2 = pVar2.h.f + j6;
            i3 = this.f535c.i.f;
        } else if (contains) {
            return Math.max(b(this.f535c.h, fVar2.f), this.f535c.h.f + d2);
        } else if (contains2) {
            return Math.max(-a(this.f535c.i, fVar.f), (-this.f535c.i.f) + d2);
        } else {
            j2 = pVar.h.f + this.f535c.d();
            i3 = this.f535c.i.f;
        }
        return j2 - i3;
    }

    private boolean a(p pVar, int i2) {
        f fVar;
        p pVar2;
        f fVar2;
        p pVar3;
        if (!pVar.f547b.g[i2]) {
            return false;
        }
        for (d dVar : pVar.h.k) {
            if ((dVar instanceof f) && (pVar3 = (fVar2 = (f) dVar).f526d) != pVar && fVar2 == pVar3.h) {
                if (pVar instanceof c) {
                    Iterator<p> it = ((c) pVar).k.iterator();
                    while (it.hasNext()) {
                        a(it.next(), i2);
                    }
                } else if (!(pVar instanceof k)) {
                    pVar.f547b.g[i2] = false;
                }
                a(fVar2.f526d, i2);
            }
        }
        for (d dVar2 : pVar.i.k) {
            if ((dVar2 instanceof f) && (pVar2 = (fVar = (f) dVar2).f526d) != pVar && fVar == pVar2.h) {
                if (pVar instanceof c) {
                    Iterator<p> it2 = ((c) pVar).k.iterator();
                    while (it2.hasNext()) {
                        a(it2.next(), i2);
                    }
                } else if (!(pVar instanceof k)) {
                    pVar.f547b.g[i2] = false;
                }
                a(fVar.f526d, i2);
            }
        }
        return false;
    }

    public void a(boolean z, boolean z2) {
        if (z) {
            p pVar = this.f535c;
            if (pVar instanceof l) {
                a(pVar, 0);
            }
        }
        if (z2) {
            p pVar2 = this.f535c;
            if (pVar2 instanceof n) {
                a(pVar2, 1);
            }
        }
    }
}
