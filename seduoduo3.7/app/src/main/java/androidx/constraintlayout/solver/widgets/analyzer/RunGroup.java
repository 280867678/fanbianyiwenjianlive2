package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class RunGroup {

    /* renamed from: a */
    public static int f2558a;

    /* renamed from: d */
    public WidgetRun f2561d;

    /* renamed from: e */
    public WidgetRun f2562e;

    /* renamed from: g */
    public int f2564g;

    /* renamed from: h */
    public int f2565h;

    /* renamed from: b */
    public int f2559b = 0;

    /* renamed from: c */
    public boolean f2560c = false;

    /* renamed from: f */
    public ArrayList<WidgetRun> f2563f = new ArrayList<>();

    public RunGroup(WidgetRun widgetRun, int i) {
        this.f2561d = null;
        this.f2562e = null;
        this.f2564g = 0;
        int i2 = f2558a;
        this.f2564g = i2;
        f2558a = i2 + 1;
        this.f2561d = widgetRun;
        this.f2562e = widgetRun;
        this.f2565h = i;
    }

    /* renamed from: a */
    public void m40587a(WidgetRun widgetRun) {
        this.f2563f.add(widgetRun);
        this.f2562e = widgetRun;
    }

    /* renamed from: b */
    public final long m40586b(DependencyNode dependencyNode, long j) {
        WidgetRun widgetRun = dependencyNode.f2537d;
        if (widgetRun instanceof HelperReferences) {
            return j;
        }
        int size = dependencyNode.f2544k.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            Dependency dependency = dependencyNode.f2544k.get(i);
            if (dependency instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) dependency;
                if (dependencyNode2.f2537d != widgetRun) {
                    j2 = Math.max(j2, m40586b(dependencyNode2, dependencyNode2.f2539f + j));
                }
            }
        }
        if (dependencyNode != widgetRun.f2576h) {
            return j2;
        }
        long d = j + widgetRun.mo40571d();
        return Math.max(Math.max(j2, m40586b(widgetRun.f2577i, d)), d - widgetRun.f2577i.f2539f);
    }

    /* renamed from: a */
    public final long m40588a(DependencyNode dependencyNode, long j) {
        WidgetRun widgetRun = dependencyNode.f2537d;
        if (widgetRun instanceof HelperReferences) {
            return j;
        }
        int size = dependencyNode.f2544k.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            Dependency dependency = dependencyNode.f2544k.get(i);
            if (dependency instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) dependency;
                if (dependencyNode2.f2537d != widgetRun) {
                    j2 = Math.min(j2, m40588a(dependencyNode2, dependencyNode2.f2539f + j));
                }
            }
        }
        if (dependencyNode != widgetRun.f2577i) {
            return j2;
        }
        long d = j - widgetRun.mo40571d();
        return Math.min(Math.min(j2, m40588a(widgetRun.f2576h, d)), d - widgetRun.f2576h.f2539f);
    }

    /* renamed from: a */
    public long m40589a(ConstraintWidgetContainer constraintWidgetContainer, int i) {
        int i2;
        long j;
        WidgetRun widgetRun;
        DependencyNode dependencyNode;
        DependencyNode dependencyNode2;
        WidgetRun widgetRun2;
        WidgetRun widgetRun3 = this.f2561d;
        long j2 = 0;
        if (widgetRun3 instanceof ChainRun) {
            if (((ChainRun) widgetRun3).f2574f != i) {
                return 0L;
            }
        } else if (i == 0) {
            if (!(widgetRun3 instanceof HorizontalWidgetRun)) {
                return 0L;
            }
        } else if (!(widgetRun3 instanceof VerticalWidgetRun)) {
            return 0L;
        }
        DependencyNode dependencyNode3 = (i == 0 ? constraintWidgetContainer.f2370f : constraintWidgetContainer.f2372g).f2576h;
        DependencyNode dependencyNode4 = (i == 0 ? constraintWidgetContainer.f2370f : constraintWidgetContainer.f2372g).f2577i;
        boolean contains = this.f2561d.f2576h.f2545l.contains(dependencyNode3);
        boolean contains2 = this.f2561d.f2577i.f2545l.contains(dependencyNode4);
        long d = this.f2561d.mo40571d();
        if (contains && contains2) {
            long b = m40586b(this.f2561d.f2576h, 0L);
            long a = m40588a(this.f2561d.f2577i, 0L);
            long j3 = b - d;
            int i3 = this.f2561d.f2577i.f2539f;
            if (j3 >= (-i3)) {
                j3 += i3;
            }
            int i4 = this.f2561d.f2576h.f2539f;
            long j4 = ((-a) - d) - i4;
            if (j4 >= i4) {
                j4 -= i4;
            }
            float a2 = this.f2561d.f2570b.m40812a(i);
            if (a2 > 0.0f) {
                j2 = (((float) j4) / a2) + (((float) j3) / (1.0f - a2));
            }
            float f = (float) j2;
            long j5 = (f * a2) + 0.5f + d + (f * (1.0f - a2)) + 0.5f;
            j = widgetRun2.f2576h.f2539f + j5;
            i2 = this.f2561d.f2577i.f2539f;
        } else if (contains) {
            return Math.max(m40586b(this.f2561d.f2576h, dependencyNode2.f2539f), this.f2561d.f2576h.f2539f + d);
        } else if (contains2) {
            return Math.max(-m40588a(this.f2561d.f2577i, dependencyNode.f2539f), (-this.f2561d.f2577i.f2539f) + d);
        } else {
            j = widgetRun.f2576h.f2539f + this.f2561d.mo40571d();
            i2 = this.f2561d.f2577i.f2539f;
        }
        return j - i2;
    }
}
