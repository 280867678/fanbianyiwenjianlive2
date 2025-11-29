package androidx.constraintlayout.solver.widgets.p018a;

import androidx.constraintlayout.solver.widgets.Barrier;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.Guideline;
import androidx.constraintlayout.solver.widgets.VirtualLayout;
import java.util.ArrayList;

/* renamed from: androidx.constraintlayout.solver.widgets.a.b */
/* loaded from: classes.dex */
public class BasicMeasure {

    /* renamed from: a */
    public static final int f3109a = 0;

    /* renamed from: b */
    public static final int f3110b = 1073741824;

    /* renamed from: c */
    public static final int f3111c = Integer.MIN_VALUE;

    /* renamed from: d */
    public static final int f3112d = -1;

    /* renamed from: e */
    public static final int f3113e = -2;

    /* renamed from: f */
    public static final int f3114f = -3;

    /* renamed from: g */
    private static final boolean f3115g = false;

    /* renamed from: h */
    private static final int f3116h = 30;

    /* renamed from: i */
    private final ArrayList<ConstraintWidget> f3117i = new ArrayList<>();

    /* renamed from: j */
    private C0396a f3118j = new C0396a();

    /* renamed from: k */
    private ConstraintWidgetContainer f3119k;

    /* compiled from: BasicMeasure.java */
    /* renamed from: androidx.constraintlayout.solver.widgets.a.b$a */
    /* loaded from: classes.dex */
    public static class C0396a {

        /* renamed from: a */
        public static int f3120a = 0;

        /* renamed from: b */
        public static int f3121b = 1;

        /* renamed from: c */
        public static int f3122c = 2;

        /* renamed from: d */
        public ConstraintWidget.DimensionBehaviour f3123d;

        /* renamed from: e */
        public ConstraintWidget.DimensionBehaviour f3124e;

        /* renamed from: f */
        public int f3125f;

        /* renamed from: g */
        public int f3126g;

        /* renamed from: h */
        public int f3127h;

        /* renamed from: i */
        public int f3128i;

        /* renamed from: j */
        public int f3129j;

        /* renamed from: k */
        public boolean f3130k;

        /* renamed from: l */
        public boolean f3131l;

        /* renamed from: m */
        public int f3132m;
    }

    /* compiled from: BasicMeasure.java */
    /* renamed from: androidx.constraintlayout.solver.widgets.a.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC0397b {
        /* renamed from: a */
        void mo40666a();

        /* renamed from: a */
        void mo40663a(ConstraintWidget constraintWidget, C0396a aVar);
    }

    /* renamed from: a */
    public void m41010a(ConstraintWidgetContainer dVar) {
        this.f3117i.clear();
        int size = dVar.f3381bq.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = dVar.f3381bq.get(i);
            if (constraintWidget.m41090aj() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || constraintWidget.m41089ak() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                this.f3117i.add(constraintWidget);
            }
        }
        dVar.m40885b();
    }

    public BasicMeasure(ConstraintWidgetContainer dVar) {
        this.f3119k = dVar;
    }

    /* renamed from: b */
    private void m41007b(ConstraintWidgetContainer dVar) {
        int size = dVar.f3381bq.size();
        boolean b = dVar.m40884b(64);
        AbstractC0397b h = dVar.m40871h();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = dVar.f3381bq.get(i);
            if (!(constraintWidget instanceof Guideline) && !(constraintWidget instanceof Barrier) && !constraintWidget.m41048m() && (!b || constraintWidget.f3092l == null || constraintWidget.f3093m == null || !constraintWidget.f3092l.f3208g.f3154j || !constraintWidget.f3093m.f3208g.f3154j)) {
                ConstraintWidget.DimensionBehaviour y = constraintWidget.m41024y(0);
                ConstraintWidget.DimensionBehaviour y2 = constraintWidget.m41024y(1);
                boolean z = y == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f3008G != 1 && y2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f3009H != 1;
                if (!z && dVar.m40884b(1) && !(constraintWidget instanceof VirtualLayout)) {
                    if (y == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f3008G == 0 && y2 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && !constraintWidget.m41088al()) {
                        z = true;
                    }
                    if (y2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f3009H == 0 && y != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && !constraintWidget.m41088al()) {
                        z = true;
                    }
                    if ((y == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || y2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) && constraintWidget.f3061ao > 0.0f) {
                        z = true;
                    }
                }
                if (!z) {
                    m41011a(h, constraintWidget, C0396a.f3120a);
                    if (dVar.f3277e != null) {
                        dVar.f3277e.f2807c++;
                    }
                }
            }
        }
        h.mo40666a();
    }

    /* renamed from: a */
    private void m41008a(ConstraintWidgetContainer dVar, String str, int i, int i2) {
        int O = dVar.m41136O();
        int P = dVar.m41135P();
        dVar.m41037r(0);
        dVar.m41035s(0);
        dVar.m41041p(i);
        dVar.m41039q(i2);
        dVar.m41037r(O);
        dVar.m41035s(P);
        this.f3119k.mo40749at();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x008e, code lost:
        r2 = false;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long m41009a(androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer r23, int r24, int r25, int r26, int r27, int r28, int r29, int r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 848
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.p018a.BasicMeasure.m41009a(androidx.constraintlayout.solver.widgets.d, int, int, int, int, int, int, int, int, int):long");
    }

    /* renamed from: a */
    private boolean m41011a(AbstractC0397b bVar, ConstraintWidget constraintWidget, int i) {
        this.f3118j.f3123d = constraintWidget.m41090aj();
        this.f3118j.f3124e = constraintWidget.m41089ak();
        this.f3118j.f3125f = constraintWidget.m41142I();
        this.f3118j.f3126g = constraintWidget.m41139L();
        C0396a aVar = this.f3118j;
        aVar.f3131l = false;
        aVar.f3132m = i;
        boolean z = aVar.f3123d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z2 = this.f3118j.f3124e == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z3 = z && constraintWidget.f3061ao > 0.0f;
        boolean z4 = z2 && constraintWidget.f3061ao > 0.0f;
        if (z3 && constraintWidget.f3010I[0] == 4) {
            this.f3118j.f3123d = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (z4 && constraintWidget.f3010I[1] == 4) {
            this.f3118j.f3124e = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        bVar.mo40663a(constraintWidget, this.f3118j);
        constraintWidget.m41041p(this.f3118j.f3127h);
        constraintWidget.m41039q(this.f3118j.f3128i);
        constraintWidget.m41072c(this.f3118j.f3130k);
        constraintWidget.m41031u(this.f3118j.f3129j);
        this.f3118j.f3132m = C0396a.f3120a;
        return this.f3118j.f3131l;
    }
}
