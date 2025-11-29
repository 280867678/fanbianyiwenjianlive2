package androidx.constraintlayout.solver.widgets.p018a;

import androidx.constraintlayout.solver.widgets.Barrier;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.Guideline;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import androidx.constraintlayout.solver.widgets.p018a.BasicMeasure;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: androidx.constraintlayout.solver.widgets.a.e */
/* loaded from: classes.dex */
public class DependencyGraph {

    /* renamed from: b */
    private static final boolean f3135b = true;

    /* renamed from: c */
    private ConstraintWidgetContainer f3137c;

    /* renamed from: f */
    private ConstraintWidgetContainer f3140f;

    /* renamed from: d */
    private boolean f3138d = true;

    /* renamed from: e */
    private boolean f3139e = true;

    /* renamed from: g */
    private ArrayList<WidgetRun> f3141g = new ArrayList<>();

    /* renamed from: h */
    private ArrayList<RunGroup> f3142h = new ArrayList<>();

    /* renamed from: i */
    private BasicMeasure.AbstractC0397b f3143i = null;

    /* renamed from: j */
    private BasicMeasure.C0396a f3144j = new BasicMeasure.C0396a();

    /* renamed from: a */
    ArrayList<RunGroup> f3136a = new ArrayList<>();

    public DependencyGraph(ConstraintWidgetContainer dVar) {
        this.f3137c = dVar;
        this.f3140f = dVar;
    }

    /* renamed from: a */
    public void m41000a(BasicMeasure.AbstractC0397b bVar) {
        this.f3143i = bVar;
    }

    /* renamed from: a */
    private int m40991a(ConstraintWidgetContainer dVar, int i) {
        int size = this.f3136a.size();
        long j = 0;
        for (int i2 = 0; i2 < size; i2++) {
            j = Math.max(j, this.f3136a.get(i2).m40958a(dVar, i));
        }
        return (int) j;
    }

    /* renamed from: a */
    public void m41002a(ConstraintWidget.DimensionBehaviour dimensionBehaviour, ConstraintWidget.DimensionBehaviour dimensionBehaviour2) {
        if (this.f3138d) {
            m40984d();
            Iterator<ConstraintWidget> it = this.f3137c.f3381bq.iterator();
            boolean z = false;
            while (it.hasNext()) {
                ConstraintWidget next = it.next();
                next.f3094n[0] = true;
                next.f3094n[1] = true;
                if (next instanceof Barrier) {
                    z = true;
                }
            }
            if (!z) {
                Iterator<RunGroup> it2 = this.f3136a.iterator();
                while (it2.hasNext()) {
                    it2.next().m40957a(dimensionBehaviour == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
                }
            }
        }
    }

    /* renamed from: a */
    public boolean m40989a(boolean z) {
        boolean z2;
        boolean z3 = z & true;
        boolean z4 = false;
        if (this.f3138d || this.f3139e) {
            Iterator<ConstraintWidget> it = this.f3137c.f3381bq.iterator();
            while (it.hasNext()) {
                ConstraintWidget next = it.next();
                next.m41025y();
                next.f3088h = false;
                next.f3092l.mo40923d();
                next.f3093m.mo40923d();
            }
            this.f3137c.m41025y();
            ConstraintWidgetContainer dVar = this.f3137c;
            dVar.f3088h = false;
            dVar.f3092l.mo40923d();
            this.f3137c.f3093m.mo40923d();
            this.f3139e = false;
        }
        if (m40992a(this.f3140f)) {
            return false;
        }
        this.f3137c.m41045n(0);
        this.f3137c.m41043o(0);
        ConstraintWidget.DimensionBehaviour y = this.f3137c.m41024y(0);
        ConstraintWidget.DimensionBehaviour y2 = this.f3137c.m41024y(1);
        if (this.f3138d) {
            m40984d();
        }
        int G = this.f3137c.m41144G();
        int H = this.f3137c.m41143H();
        this.f3137c.f3092l.f3211j.mo40979a(G);
        this.f3137c.f3093m.f3211j.mo40979a(H);
        m41003a();
        if (y == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || y2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            if (z3) {
                Iterator<WidgetRun> it2 = this.f3141g.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (!it2.next().mo40937a()) {
                            z3 = false;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            if (z3 && y == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f3137c.m41106a(ConstraintWidget.DimensionBehaviour.FIXED);
                ConstraintWidgetContainer dVar2 = this.f3137c;
                dVar2.m41041p(m40991a(dVar2, 0));
                this.f3137c.f3092l.f3208g.mo40979a(this.f3137c.m41142I());
            }
            if (z3 && y2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f3137c.m41079b(ConstraintWidget.DimensionBehaviour.FIXED);
                ConstraintWidgetContainer dVar3 = this.f3137c;
                dVar3.m41039q(m40991a(dVar3, 1));
                this.f3137c.f3093m.f3208g.mo40979a(this.f3137c.m41139L());
            }
        }
        if (this.f3137c.f3057ak[0] == ConstraintWidget.DimensionBehaviour.FIXED || this.f3137c.f3057ak[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int I = this.f3137c.m41142I() + G;
            this.f3137c.f3092l.f3212k.mo40979a(I);
            this.f3137c.f3092l.f3208g.mo40979a(I - G);
            m41003a();
            if (this.f3137c.f3057ak[1] == ConstraintWidget.DimensionBehaviour.FIXED || this.f3137c.f3057ak[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int L = this.f3137c.m41139L() + H;
                this.f3137c.f3093m.f3212k.mo40979a(L);
                this.f3137c.f3093m.f3208g.mo40979a(L - H);
            }
            m41003a();
            z2 = true;
        } else {
            z2 = false;
        }
        Iterator<WidgetRun> it3 = this.f3141g.iterator();
        while (it3.hasNext()) {
            WidgetRun next2 = it3.next();
            if (next2.f3205d != this.f3137c || next2.f3210i) {
                next2.mo40922e();
            }
        }
        Iterator<WidgetRun> it4 = this.f3141g.iterator();
        while (true) {
            if (!it4.hasNext()) {
                z4 = true;
                break;
            }
            WidgetRun next3 = it4.next();
            if (z2 || next3.f3205d != this.f3137c) {
                if (!next3.f3211j.f3154j) {
                    break;
                }
                if (!next3.f3212k.f3154j) {
                    if (!(next3 instanceof C0399j)) {
                        break;
                    }
                }
                if (!next3.f3208g.f3154j && !(next3 instanceof ChainRun) && !(next3 instanceof C0399j)) {
                    break;
                }
            }
        }
        this.f3137c.m41106a(y);
        this.f3137c.m41079b(y2);
        return z4;
    }

    /* renamed from: b */
    public boolean m40986b(boolean z) {
        if (this.f3138d) {
            Iterator<ConstraintWidget> it = this.f3137c.f3381bq.iterator();
            while (it.hasNext()) {
                ConstraintWidget next = it.next();
                next.m41025y();
                next.f3088h = false;
                next.f3092l.f3208g.f3154j = false;
                next.f3092l.f3210i = false;
                next.f3092l.mo40923d();
                next.f3093m.f3208g.f3154j = false;
                next.f3093m.f3210i = false;
                next.f3093m.mo40923d();
            }
            this.f3137c.m41025y();
            ConstraintWidgetContainer dVar = this.f3137c;
            dVar.f3088h = false;
            dVar.f3092l.f3208g.f3154j = false;
            this.f3137c.f3092l.f3210i = false;
            this.f3137c.f3092l.mo40923d();
            this.f3137c.f3093m.f3208g.f3154j = false;
            this.f3137c.f3093m.f3210i = false;
            this.f3137c.f3093m.mo40923d();
            m40984d();
        }
        if (m40992a(this.f3140f)) {
            return false;
        }
        this.f3137c.m41045n(0);
        this.f3137c.m41043o(0);
        this.f3137c.f3092l.f3211j.mo40979a(0);
        this.f3137c.f3093m.f3211j.mo40979a(0);
        return true;
    }

    /* renamed from: a */
    public boolean m40988a(boolean z, int i) {
        boolean z2;
        boolean z3 = z & true;
        boolean z4 = false;
        ConstraintWidget.DimensionBehaviour y = this.f3137c.m41024y(0);
        ConstraintWidget.DimensionBehaviour y2 = this.f3137c.m41024y(1);
        int G = this.f3137c.m41144G();
        int H = this.f3137c.m41143H();
        if (z3 && (y == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || y2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT)) {
            Iterator<WidgetRun> it = this.f3141g.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                WidgetRun next = it.next();
                if (next.f3209h == i && !next.mo40937a()) {
                    z3 = false;
                    break;
                }
            }
            if (i == 0) {
                if (z3 && y == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    this.f3137c.m41106a(ConstraintWidget.DimensionBehaviour.FIXED);
                    ConstraintWidgetContainer dVar = this.f3137c;
                    dVar.m41041p(m40991a(dVar, 0));
                    this.f3137c.f3092l.f3208g.mo40979a(this.f3137c.m41142I());
                }
            } else if (z3 && y2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f3137c.m41079b(ConstraintWidget.DimensionBehaviour.FIXED);
                ConstraintWidgetContainer dVar2 = this.f3137c;
                dVar2.m41039q(m40991a(dVar2, 1));
                this.f3137c.f3093m.f3208g.mo40979a(this.f3137c.m41139L());
            }
        }
        if (i == 0) {
            if (this.f3137c.f3057ak[0] == ConstraintWidget.DimensionBehaviour.FIXED || this.f3137c.f3057ak[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int I = this.f3137c.m41142I() + G;
                this.f3137c.f3092l.f3212k.mo40979a(I);
                this.f3137c.f3092l.f3208g.mo40979a(I - G);
                z2 = true;
            }
            z2 = false;
        } else {
            if (this.f3137c.f3057ak[1] == ConstraintWidget.DimensionBehaviour.FIXED || this.f3137c.f3057ak[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int L = this.f3137c.m41139L() + H;
                this.f3137c.f3093m.f3212k.mo40979a(L);
                this.f3137c.f3093m.f3208g.mo40979a(L - H);
                z2 = true;
            }
            z2 = false;
        }
        m41003a();
        Iterator<WidgetRun> it2 = this.f3141g.iterator();
        while (it2.hasNext()) {
            WidgetRun next2 = it2.next();
            if (next2.f3209h == i && (next2.f3205d != this.f3137c || next2.f3210i)) {
                next2.mo40922e();
            }
        }
        Iterator<WidgetRun> it3 = this.f3141g.iterator();
        while (true) {
            if (!it3.hasNext()) {
                z4 = true;
                break;
            }
            WidgetRun next3 = it3.next();
            if (next3.f3209h == i && (z2 || next3.f3205d != this.f3137c)) {
                if (next3.f3211j.f3154j) {
                    if (next3.f3212k.f3154j) {
                        if (!(next3 instanceof ChainRun) && !next3.f3208g.f3154j) {
                            break;
                        }
                    } else {
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        this.f3137c.m41106a(y);
        this.f3137c.m41079b(y2);
        return z4;
    }

    /* renamed from: a */
    private void m41001a(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i2) {
        BasicMeasure.C0396a aVar = this.f3144j;
        aVar.f3123d = dimensionBehaviour;
        aVar.f3124e = dimensionBehaviour2;
        aVar.f3125f = i;
        aVar.f3126g = i2;
        this.f3143i.mo40663a(constraintWidget, aVar);
        constraintWidget.m41041p(this.f3144j.f3127h);
        constraintWidget.m41039q(this.f3144j.f3128i);
        constraintWidget.m41072c(this.f3144j.f3130k);
        constraintWidget.m41031u(this.f3144j.f3129j);
    }

    /* renamed from: a */
    private boolean m40992a(ConstraintWidgetContainer dVar) {
        int i;
        int i2;
        Iterator<ConstraintWidget> it = dVar.f3381bq.iterator();
        while (it.hasNext()) {
            ConstraintWidget next = it.next();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = next.f3057ak[0];
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = next.f3057ak[1];
            if (next.m41146E() == 8) {
                next.f3088h = true;
            } else {
                if (next.f3013L < 1.0f && dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    next.f3008G = 2;
                }
                if (next.f3016O < 1.0f && dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    next.f3009H = 2;
                }
                if (next.m41097ac() > 0.0f) {
                    if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        next.f3008G = 3;
                    } else if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        next.f3009H = 3;
                    } else if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        if (next.f3008G == 0) {
                            next.f3008G = 3;
                        }
                        if (next.f3009H == 0) {
                            next.f3009H = 3;
                        }
                    }
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && next.f3008G == 1 && (next.f3021T.f2969c == null || next.f3023V.f2969c == null)) ? ConstraintWidget.DimensionBehaviour.WRAP_CONTENT : dimensionBehaviour;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && next.f3009H == 1 && (next.f3022U.f2969c == null || next.f3024W.f2969c == null)) ? ConstraintWidget.DimensionBehaviour.WRAP_CONTENT : dimensionBehaviour2;
                next.f3092l.f3207f = dimensionBehaviour3;
                next.f3092l.f3204c = next.f3008G;
                next.f3093m.f3207f = dimensionBehaviour4;
                next.f3093m.f3204c = next.f3009H;
                if ((dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT || dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) && (dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT || dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT)) {
                    int I = next.m41142I();
                    if (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                        i = (dVar.m41142I() - next.f3021T.f2970d) - next.f3023V.f2970d;
                        dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.FIXED;
                    } else {
                        i = I;
                    }
                    int L = next.m41139L();
                    if (dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                        i2 = (dVar.m41139L() - next.f3022U.f2970d) - next.f3024W.f2970d;
                        dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
                    } else {
                        i2 = L;
                    }
                    m41001a(next, dimensionBehaviour3, i, dimensionBehaviour4, i2);
                    next.f3092l.f3208g.mo40979a(next.m41142I());
                    next.f3093m.f3208g.mo40979a(next.m41139L());
                    next.f3088h = true;
                } else {
                    if (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        if (next.f3008G == 3) {
                            if (dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                                m41001a(next, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0);
                            }
                            int L2 = next.m41139L();
                            m41001a(next, ConstraintWidget.DimensionBehaviour.FIXED, (int) ((L2 * next.f3061ao) + 0.5f), ConstraintWidget.DimensionBehaviour.FIXED, L2);
                            next.f3092l.f3208g.mo40979a(next.m41142I());
                            next.f3093m.f3208g.mo40979a(next.m41139L());
                            next.f3088h = true;
                        } else if (next.f3008G == 1) {
                            m41001a(next, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, dimensionBehaviour4, 0);
                            next.f3092l.f3208g.f3166m = next.m41142I();
                        } else if (next.f3008G == 2) {
                            if (dVar.f3057ak[0] == ConstraintWidget.DimensionBehaviour.FIXED || dVar.f3057ak[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                                m41001a(next, ConstraintWidget.DimensionBehaviour.FIXED, (int) ((next.f3013L * dVar.m41142I()) + 0.5f), dimensionBehaviour4, next.m41139L());
                                next.f3092l.f3208g.mo40979a(next.m41142I());
                                next.f3093m.f3208g.mo40979a(next.m41139L());
                                next.f3088h = true;
                            }
                        } else if (next.f3055ag[0].f2969c == null || next.f3055ag[1].f2969c == null) {
                            m41001a(next, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, dimensionBehaviour4, 0);
                            next.f3092l.f3208g.mo40979a(next.m41142I());
                            next.f3093m.f3208g.mo40979a(next.m41139L());
                            next.f3088h = true;
                        }
                    }
                    if (dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        if (next.f3009H == 3) {
                            if (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                                m41001a(next, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0);
                            }
                            int I2 = next.m41142I();
                            float f = next.f3061ao;
                            if (next.m41096ad() == -1) {
                                f = 1.0f / f;
                            }
                            m41001a(next, ConstraintWidget.DimensionBehaviour.FIXED, I2, ConstraintWidget.DimensionBehaviour.FIXED, (int) ((I2 * f) + 0.5f));
                            next.f3092l.f3208g.mo40979a(next.m41142I());
                            next.f3093m.f3208g.mo40979a(next.m41139L());
                            next.f3088h = true;
                        } else if (next.f3009H == 1) {
                            m41001a(next, dimensionBehaviour3, 0, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0);
                            next.f3093m.f3208g.f3166m = next.m41139L();
                        } else if (next.f3009H == 2) {
                            if (dVar.f3057ak[1] == ConstraintWidget.DimensionBehaviour.FIXED || dVar.f3057ak[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                                m41001a(next, dimensionBehaviour3, next.m41142I(), ConstraintWidget.DimensionBehaviour.FIXED, (int) ((next.f3016O * dVar.m41139L()) + 0.5f));
                                next.f3092l.f3208g.mo40979a(next.m41142I());
                                next.f3093m.f3208g.mo40979a(next.m41139L());
                                next.f3088h = true;
                            }
                        } else if (next.f3055ag[2].f2969c == null || next.f3055ag[3].f2969c == null) {
                            m41001a(next, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, dimensionBehaviour4, 0);
                            next.f3092l.f3208g.mo40979a(next.m41142I());
                            next.f3093m.f3208g.mo40979a(next.m41139L());
                            next.f3088h = true;
                        }
                    }
                    if (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        if (next.f3008G == 1 || next.f3009H == 1) {
                            m41001a(next, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0);
                            next.f3092l.f3208g.f3166m = next.m41142I();
                            next.f3093m.f3208g.f3166m = next.m41139L();
                        } else if (next.f3009H == 2 && next.f3008G == 2 && (dVar.f3057ak[0] == ConstraintWidget.DimensionBehaviour.FIXED || dVar.f3057ak[0] == ConstraintWidget.DimensionBehaviour.FIXED)) {
                            if (dVar.f3057ak[1] == ConstraintWidget.DimensionBehaviour.FIXED || dVar.f3057ak[1] == ConstraintWidget.DimensionBehaviour.FIXED) {
                                m41001a(next, ConstraintWidget.DimensionBehaviour.FIXED, (int) ((next.f3013L * dVar.m41142I()) + 0.5f), ConstraintWidget.DimensionBehaviour.FIXED, (int) ((next.f3016O * dVar.m41139L()) + 0.5f));
                                next.f3092l.f3208g.mo40979a(next.m41142I());
                                next.f3093m.f3208g.mo40979a(next.m41139L());
                                next.f3088h = true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m41003a() {
        Iterator<ConstraintWidget> it = this.f3137c.f3381bq.iterator();
        while (it.hasNext()) {
            ConstraintWidget next = it.next();
            if (!next.f3088h) {
                boolean z = false;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = next.f3057ak[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = next.f3057ak[1];
                int i = next.f3008G;
                int i2 = next.f3009H;
                boolean z2 = dimensionBehaviour == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && i == 1);
                if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && i2 == 1)) {
                    z = true;
                }
                boolean z3 = next.f3092l.f3208g.f3154j;
                boolean z4 = next.f3093m.f3208g.f3154j;
                if (z3 && z4) {
                    m41001a(next, ConstraintWidget.DimensionBehaviour.FIXED, next.f3092l.f3208g.f3151g, ConstraintWidget.DimensionBehaviour.FIXED, next.f3093m.f3208g.f3151g);
                    next.f3088h = true;
                } else if (z3 && z) {
                    m41001a(next, ConstraintWidget.DimensionBehaviour.FIXED, next.f3092l.f3208g.f3151g, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, next.f3093m.f3208g.f3151g);
                    if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        next.f3093m.f3208g.f3166m = next.m41139L();
                    } else {
                        next.f3093m.f3208g.mo40979a(next.m41139L());
                        next.f3088h = true;
                    }
                } else if (z4 && z2) {
                    m41001a(next, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, next.f3092l.f3208g.f3151g, ConstraintWidget.DimensionBehaviour.FIXED, next.f3093m.f3208g.f3151g);
                    if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        next.f3092l.f3208g.f3166m = next.m41142I();
                    } else {
                        next.f3092l.f3208g.mo40979a(next.m41142I());
                        next.f3088h = true;
                    }
                }
                if (next.f3088h && next.f3093m.f3186b != null) {
                    next.f3093m.f3186b.mo40979a(next.m41125Z());
                }
            }
        }
    }

    /* renamed from: b */
    public void m40987b() {
        this.f3138d = true;
    }

    /* renamed from: c */
    public void m40985c() {
        this.f3139e = true;
    }

    /* renamed from: d */
    public void m40984d() {
        m40990a(this.f3141g);
        this.f3136a.clear();
        RunGroup.f3177d = 0;
        m40994a(this.f3137c.f3092l, 0, this.f3136a);
        m40994a(this.f3137c.f3093m, 1, this.f3136a);
        this.f3138d = false;
    }

    /* renamed from: a */
    public void m40990a(ArrayList<WidgetRun> arrayList) {
        arrayList.clear();
        this.f3140f.f3092l.mo40925c();
        this.f3140f.f3093m.mo40925c();
        arrayList.add(this.f3140f.f3092l);
        arrayList.add(this.f3140f.f3093m);
        Iterator<ConstraintWidget> it = this.f3140f.f3381bq.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            ConstraintWidget next = it.next();
            if (next instanceof Guideline) {
                arrayList.add(new C0399j(next));
            } else {
                if (next.m41088al()) {
                    if (next.f3090j == null) {
                        next.f3090j = new ChainRun(next, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f3090j);
                } else {
                    arrayList.add(next.f3092l);
                }
                if (next.m41086an()) {
                    if (next.f3091k == null) {
                        next.f3091k = new ChainRun(next, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f3091k);
                } else {
                    arrayList.add(next.f3093m);
                }
                if (next instanceof HelperWidget) {
                    arrayList.add(new HelperReferences(next));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<WidgetRun> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            it2.next().mo40925c();
        }
        Iterator<WidgetRun> it3 = arrayList.iterator();
        while (it3.hasNext()) {
            WidgetRun next2 = it3.next();
            if (next2.f3205d != this.f3140f) {
                next2.mo40921f();
            }
        }
    }

    /* renamed from: e */
    private void m40983e() {
        String str = "digraph {\n";
        Iterator<WidgetRun> it = this.f3141g.iterator();
        while (it.hasNext()) {
            str = m40993a(it.next(), str);
        }
        PrintStream printStream = System.out;
        printStream.println("content:<<\n" + (str + "\n}\n") + "\n>>");
    }

    /* renamed from: a */
    private void m40998a(DependencyNode fVar, int i, int i2, DependencyNode fVar2, ArrayList<RunGroup> arrayList, RunGroup mVar) {
        WidgetRun pVar = fVar.f3148d;
        if (!(pVar.f3206e != null || pVar == this.f3137c.f3092l || pVar == this.f3137c.f3093m)) {
            if (mVar == null) {
                mVar = new RunGroup(pVar, i2);
                arrayList.add(mVar);
            }
            pVar.f3206e = mVar;
            mVar.m40960a(pVar);
            for (Dependency dVar : pVar.f3211j.f3155k) {
                if (dVar instanceof DependencyNode) {
                    m40998a((DependencyNode) dVar, i, 0, fVar2, arrayList, mVar);
                }
            }
            for (Dependency dVar2 : pVar.f3212k.f3155k) {
                if (dVar2 instanceof DependencyNode) {
                    m40998a((DependencyNode) dVar2, i, 1, fVar2, arrayList, mVar);
                }
            }
            if (i == 1 && (pVar instanceof VerticalWidgetRun)) {
                for (Dependency dVar3 : ((VerticalWidgetRun) pVar).f3185a.f3155k) {
                    if (dVar3 instanceof DependencyNode) {
                        m40998a((DependencyNode) dVar3, i, 2, fVar2, arrayList, mVar);
                    }
                }
            }
            for (DependencyNode fVar3 : pVar.f3211j.f3156l) {
                if (fVar3 == fVar2) {
                    mVar.f3179f = true;
                }
                m40998a(fVar3, i, 0, fVar2, arrayList, mVar);
            }
            for (DependencyNode fVar4 : pVar.f3212k.f3156l) {
                if (fVar4 == fVar2) {
                    mVar.f3179f = true;
                }
                m40998a(fVar4, i, 1, fVar2, arrayList, mVar);
            }
            if (i == 1 && (pVar instanceof VerticalWidgetRun)) {
                for (DependencyNode fVar5 : ((VerticalWidgetRun) pVar).f3185a.f3156l) {
                    m40998a(fVar5, i, 2, fVar2, arrayList, mVar);
                }
            }
        }
    }

    /* renamed from: a */
    private void m40994a(WidgetRun pVar, int i, ArrayList<RunGroup> arrayList) {
        for (Dependency dVar : pVar.f3211j.f3155k) {
            if (dVar instanceof DependencyNode) {
                m40998a((DependencyNode) dVar, i, 0, pVar.f3212k, arrayList, null);
            } else if (dVar instanceof WidgetRun) {
                m40998a(((WidgetRun) dVar).f3211j, i, 0, pVar.f3212k, arrayList, null);
            }
        }
        for (Dependency dVar2 : pVar.f3212k.f3155k) {
            if (dVar2 instanceof DependencyNode) {
                m40998a((DependencyNode) dVar2, i, 1, pVar.f3211j, arrayList, null);
            } else if (dVar2 instanceof WidgetRun) {
                m40998a(((WidgetRun) dVar2).f3212k, i, 1, pVar.f3211j, arrayList, null);
            }
        }
        if (i == 1) {
            for (Dependency dVar3 : ((VerticalWidgetRun) pVar).f3185a.f3155k) {
                if (dVar3 instanceof DependencyNode) {
                    m40998a((DependencyNode) dVar3, i, 2, null, arrayList, null);
                }
            }
        }
    }

    /* renamed from: a */
    private String m40996a(DependencyNode fVar, boolean z, String str) {
        Iterator<DependencyNode> it = fVar.f3156l.iterator();
        while (it.hasNext()) {
            String str2 = ("\n" + fVar.m40982a()) + " -> " + it.next().m40982a();
            if (fVar.f3150f > 0 || z || (fVar.f3148d instanceof HelperReferences)) {
                String str3 = str2 + "[";
                if (fVar.f3150f > 0) {
                    str3 = str3 + "label=\"" + fVar.f3150f + "\"";
                    if (z) {
                        str3 = str3 + ",";
                    }
                }
                if (z) {
                    str3 = str3 + " style=dashed ";
                }
                if (fVar.f3148d instanceof HelperReferences) {
                    str3 = str3 + " style=bold,color=gray ";
                }
                str2 = str3 + "]";
            }
            str = str + (str2 + "\n");
        }
        return str;
    }

    /* renamed from: a */
    private String m40995a(WidgetRun pVar) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        String str;
        String str2;
        String str3;
        boolean z = pVar instanceof VerticalWidgetRun;
        boolean z2 = z;
        String F = pVar.f3205d.m41145F();
        if (!z2) {
            dimensionBehaviour = pVar.f3205d.m41090aj();
        } else {
            dimensionBehaviour = pVar.f3205d.m41089ak();
        }
        RunGroup mVar = pVar.f3206e;
        if (!z2) {
            str = F + "_HORIZONTAL";
        } else {
            str = F + "_VERTICAL";
        }
        String str4 = ((str + " [shape=none, label=<") + "<TABLE BORDER=\"0\" CELLSPACING=\"0\" CELLPADDING=\"2\">") + "  <TR>";
        if (!z2) {
            String str5 = str4 + "    <TD ";
            if (pVar.f3211j.f3154j) {
                str5 = str5 + " BGCOLOR=\"green\"";
            }
            str2 = str5 + " PORT=\"LEFT\" BORDER=\"1\">L</TD>";
        } else {
            String str6 = str4 + "    <TD ";
            if (pVar.f3211j.f3154j) {
                str6 = str6 + " BGCOLOR=\"green\"";
            }
            str2 = str6 + " PORT=\"TOP\" BORDER=\"1\">T</TD>";
        }
        String str7 = str2 + "    <TD BORDER=\"1\" ";
        if (pVar.f3208g.f3154j && !pVar.f3205d.f3088h) {
            str7 = str7 + " BGCOLOR=\"green\" ";
        } else if (pVar.f3208g.f3154j && pVar.f3205d.f3088h) {
            str7 = str7 + " BGCOLOR=\"lightgray\" ";
        } else if (!pVar.f3208g.f3154j && pVar.f3205d.f3088h) {
            str7 = str7 + " BGCOLOR=\"yellow\" ";
        }
        if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            str7 = str7 + "style=\"dashed\"";
        }
        String str8 = "";
        if (mVar != null) {
            str8 = " [" + (mVar.f3183j + 1) + "/" + RunGroup.f3177d + "]";
        }
        String str9 = str7 + ">" + F + str8 + " </TD>";
        if (!z2) {
            String str10 = str9 + "    <TD ";
            if (pVar.f3212k.f3154j) {
                str10 = str10 + " BGCOLOR=\"green\"";
            }
            str3 = str10 + " PORT=\"RIGHT\" BORDER=\"1\">R</TD>";
        } else {
            String str11 = str9 + "    <TD ";
            if (z && ((VerticalWidgetRun) pVar).f3185a.f3154j) {
                str11 = str11 + " BGCOLOR=\"green\"";
            }
            String str12 = (str11 + " PORT=\"BASELINE\" BORDER=\"1\">b</TD>") + "    <TD ";
            if (pVar.f3212k.f3154j) {
                str12 = str12 + " BGCOLOR=\"green\"";
            }
            str3 = str12 + " PORT=\"BOTTOM\" BORDER=\"1\">B</TD>";
        }
        return (str3 + "  </TR></TABLE>") + ">];\n";
    }

    /* renamed from: a */
    private String m40999a(ChainRun cVar, String str) {
        String str2;
        String str3;
        int i = cVar.f3209h;
        String str4 = "cluster_" + cVar.f3205d.m41145F();
        if (i == 0) {
            str2 = str4 + "_h";
        } else {
            str2 = str4 + "_v";
        }
        String str5 = "subgraph " + str2 + " {\n";
        String str6 = "";
        Iterator<WidgetRun> it = cVar.f3133a.iterator();
        while (it.hasNext()) {
            WidgetRun next = it.next();
            String F = next.f3205d.m41145F();
            if (i == 0) {
                str3 = F + "_HORIZONTAL";
            } else {
                str3 = F + "_VERTICAL";
            }
            str5 = str5 + str3 + ";\n";
            str6 = m40993a(next, str6);
        }
        return str + str6 + (str5 + "}\n");
    }

    /* renamed from: a */
    private boolean m40997a(DependencyNode fVar, DependencyNode fVar2) {
        int i = 0;
        for (DependencyNode fVar3 : fVar.f3156l) {
            if (fVar3 != fVar2) {
                i++;
            }
        }
        int i2 = 0;
        for (DependencyNode fVar4 : fVar2.f3156l) {
            if (fVar4 != fVar) {
                i2++;
            }
        }
        return i > 0 && i2 > 0;
    }

    /* renamed from: a */
    private String m40993a(WidgetRun pVar, String str) {
        boolean z;
        DependencyNode fVar = pVar.f3211j;
        DependencyNode fVar2 = pVar.f3212k;
        if (!(pVar instanceof HelperReferences) && fVar.f3155k.isEmpty() && (fVar2.f3155k.isEmpty() && fVar.f3156l.isEmpty()) && fVar2.f3156l.isEmpty()) {
            return str;
        }
        boolean a = m40997a(fVar, fVar2);
        String a2 = m40996a(fVar2, a, m40996a(fVar, a, str + m40995a(pVar)));
        boolean z2 = pVar instanceof VerticalWidgetRun;
        if (z2) {
            a2 = m40996a(((VerticalWidgetRun) pVar).f3185a, a, a2);
        }
        if ((pVar instanceof HorizontalWidgetRun) || (((z = pVar instanceof ChainRun)) && ((ChainRun) pVar).f3209h == 0)) {
            ConstraintWidget.DimensionBehaviour aj = pVar.f3205d.m41090aj();
            if (aj == ConstraintWidget.DimensionBehaviour.FIXED || aj == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                if (!fVar.f3156l.isEmpty() && fVar2.f3156l.isEmpty()) {
                    a2 = a2 + ("\n" + fVar2.m40982a() + " -> " + fVar.m40982a() + "\n");
                } else if (fVar.f3156l.isEmpty() && !fVar2.f3156l.isEmpty()) {
                    a2 = a2 + ("\n" + fVar.m40982a() + " -> " + fVar2.m40982a() + "\n");
                }
            } else if (aj == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && pVar.f3205d.m41097ac() > 0.0f) {
                String F = pVar.f3205d.m41145F();
                String str2 = "\n" + F + "_HORIZONTAL -> " + F + "_VERTICAL;\n";
            }
        } else if (z2 || (z && ((ChainRun) pVar).f3209h == 1)) {
            ConstraintWidget.DimensionBehaviour ak = pVar.f3205d.m41089ak();
            if (ak == ConstraintWidget.DimensionBehaviour.FIXED || ak == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                if (!fVar.f3156l.isEmpty() && fVar2.f3156l.isEmpty()) {
                    a2 = a2 + ("\n" + fVar2.m40982a() + " -> " + fVar.m40982a() + "\n");
                } else if (fVar.f3156l.isEmpty() && !fVar2.f3156l.isEmpty()) {
                    a2 = a2 + ("\n" + fVar.m40982a() + " -> " + fVar2.m40982a() + "\n");
                }
            } else if (ak == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && pVar.f3205d.m41097ac() > 0.0f) {
                String F2 = pVar.f3205d.m41145F();
                String str3 = "\n" + F2 + "_VERTICAL -> " + F2 + "_HORIZONTAL;\n";
            }
        }
        return pVar instanceof ChainRun ? m40999a((ChainRun) pVar, a2) : a2;
    }
}
