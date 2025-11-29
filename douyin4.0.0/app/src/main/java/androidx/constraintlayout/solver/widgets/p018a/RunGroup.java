package androidx.constraintlayout.solver.widgets.p018a;

import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.constraintlayout.solver.widgets.a.m */
/* loaded from: classes.dex */
public class RunGroup {

    /* renamed from: a */
    public static final int f3174a = 0;

    /* renamed from: b */
    public static final int f3175b = 1;

    /* renamed from: c */
    public static final int f3176c = 2;

    /* renamed from: d */
    public static int f3177d;

    /* renamed from: g */
    WidgetRun f3180g;

    /* renamed from: h */
    WidgetRun f3181h;

    /* renamed from: j */
    int f3183j;

    /* renamed from: k */
    int f3184k;

    /* renamed from: e */
    public int f3178e = 0;

    /* renamed from: f */
    public boolean f3179f = false;

    /* renamed from: i */
    ArrayList<WidgetRun> f3182i = new ArrayList<>();

    public RunGroup(WidgetRun pVar, int i) {
        this.f3180g = null;
        this.f3181h = null;
        this.f3183j = 0;
        int i2 = f3177d;
        this.f3183j = i2;
        f3177d = i2 + 1;
        this.f3180g = pVar;
        this.f3181h = pVar;
        this.f3184k = i;
    }

    /* renamed from: a */
    public void m40960a(WidgetRun pVar) {
        this.f3182i.add(pVar);
        this.f3181h = pVar;
    }

    /* renamed from: a */
    private long m40961a(DependencyNode fVar, long j) {
        WidgetRun pVar = fVar.f3148d;
        if (pVar instanceof HelperReferences) {
            return j;
        }
        int size = fVar.f3155k.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            Dependency dVar = fVar.f3155k.get(i);
            if (dVar instanceof DependencyNode) {
                DependencyNode fVar2 = (DependencyNode) dVar;
                if (fVar2.f3148d != pVar) {
                    j2 = Math.max(j2, m40961a(fVar2, fVar2.f3150f + j));
                }
            }
        }
        if (fVar != pVar.f3211j) {
            return j2;
        }
        long b = j + pVar.mo40928b();
        return Math.max(Math.max(j2, m40961a(pVar.f3212k, b)), b - pVar.f3212k.f3150f);
    }

    /* renamed from: b */
    private long m40956b(DependencyNode fVar, long j) {
        WidgetRun pVar = fVar.f3148d;
        if (pVar instanceof HelperReferences) {
            return j;
        }
        int size = fVar.f3155k.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            Dependency dVar = fVar.f3155k.get(i);
            if (dVar instanceof DependencyNode) {
                DependencyNode fVar2 = (DependencyNode) dVar;
                if (fVar2.f3148d != pVar) {
                    j2 = Math.min(j2, m40956b(fVar2, fVar2.f3150f + j));
                }
            }
        }
        if (fVar != pVar.f3212k) {
            return j2;
        }
        long b = j - pVar.mo40928b();
        return Math.min(Math.min(j2, m40956b(pVar.f3211j, b)), b - pVar.f3211j.f3150f);
    }

    /* renamed from: a */
    public long m40958a(ConstraintWidgetContainer dVar, int i) {
        WidgetRun pVar = this.f3180g;
        long j = 0;
        if (pVar instanceof ChainRun) {
            if (((ChainRun) pVar).f3209h != i) {
                return 0L;
            }
        } else if (i == 0) {
            if (!(pVar instanceof HorizontalWidgetRun)) {
                return 0L;
            }
        } else if (!(pVar instanceof VerticalWidgetRun)) {
            return 0L;
        }
        DependencyNode fVar = i == 0 ? dVar.f3092l.f3211j : dVar.f3093m.f3211j;
        DependencyNode fVar2 = i == 0 ? dVar.f3092l.f3212k : dVar.f3093m.f3212k;
        boolean contains = this.f3180g.f3211j.f3156l.contains(fVar);
        boolean contains2 = this.f3180g.f3212k.f3156l.contains(fVar2);
        long b = this.f3180g.mo40928b();
        if (contains && contains2) {
            long a = m40961a(this.f3180g.f3211j, 0L);
            long b2 = m40956b(this.f3180g.f3212k, 0L);
            long j2 = a - b;
            if (j2 >= (-this.f3180g.f3212k.f3150f)) {
                j2 += this.f3180g.f3212k.f3150f;
            }
            long j3 = ((-b2) - b) - this.f3180g.f3211j.f3150f;
            if (j3 >= this.f3180g.f3211j.f3150f) {
                j3 -= this.f3180g.f3211j.f3150f;
            }
            float m = this.f3180g.f3205d.m41047m(i);
            if (m > 0.0f) {
                j = (((float) j3) / m) + (((float) j2) / (1.0f - m));
            }
            float f = (float) j;
            return (this.f3180g.f3211j.f3150f + ((((f * m) + 0.5f) + b) + ((f * (1.0f - m)) + 0.5f))) - this.f3180g.f3212k.f3150f;
        } else if (contains) {
            return Math.max(m40961a(this.f3180g.f3211j, this.f3180g.f3211j.f3150f), this.f3180g.f3211j.f3150f + b);
        } else {
            if (!contains2) {
                return (this.f3180g.f3211j.f3150f + this.f3180g.mo40928b()) - this.f3180g.f3212k.f3150f;
            }
            return Math.max(-m40956b(this.f3180g.f3212k, this.f3180g.f3212k.f3150f), (-this.f3180g.f3212k.f3150f) + b);
        }
    }

    /* renamed from: a */
    private boolean m40959a(WidgetRun pVar, int i) {
        if (!pVar.f3205d.f3094n[i]) {
            return false;
        }
        for (Dependency dVar : pVar.f3211j.f3155k) {
            if (dVar instanceof DependencyNode) {
                DependencyNode fVar = (DependencyNode) dVar;
                if (fVar.f3148d != pVar && fVar == fVar.f3148d.f3211j) {
                    if (pVar instanceof ChainRun) {
                        Iterator<WidgetRun> it = ((ChainRun) pVar).f3133a.iterator();
                        while (it.hasNext()) {
                            m40959a(it.next(), i);
                        }
                    } else if (!(pVar instanceof HelperReferences)) {
                        pVar.f3205d.f3094n[i] = false;
                    }
                    m40959a(fVar.f3148d, i);
                }
            }
        }
        for (Dependency dVar2 : pVar.f3212k.f3155k) {
            if (dVar2 instanceof DependencyNode) {
                DependencyNode fVar2 = (DependencyNode) dVar2;
                if (fVar2.f3148d != pVar && fVar2 == fVar2.f3148d.f3211j) {
                    if (pVar instanceof ChainRun) {
                        Iterator<WidgetRun> it2 = ((ChainRun) pVar).f3133a.iterator();
                        while (it2.hasNext()) {
                            m40959a(it2.next(), i);
                        }
                    } else if (!(pVar instanceof HelperReferences)) {
                        pVar.f3205d.f3094n[i] = false;
                    }
                    m40959a(fVar2.f3148d, i);
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m40957a(boolean z, boolean z2) {
        if (z) {
            WidgetRun pVar = this.f3180g;
            if (pVar instanceof HorizontalWidgetRun) {
                m40959a(pVar, 0);
            }
        }
        if (z2) {
            WidgetRun pVar2 = this.f3180g;
            if (pVar2 instanceof VerticalWidgetRun) {
                m40959a(pVar2, 1);
            }
        }
    }
}
