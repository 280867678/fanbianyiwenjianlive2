package tencent.p767y;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Objects;
import tencent.p583s1.outline;
import tencent.p736x.C6317c;
import tencent.p736x.LinearSystem;
import tencent.p767y.ConstraintAnchor;
import tencent.p798z.ChainRun;
import tencent.p798z.DependencyNode;
import tencent.p798z.HorizontalWidgetRun;
import tencent.p798z.VerticalWidgetRun;

/* renamed from: tencent.y.d */
/* loaded from: classes.dex */
public class ConstraintWidget {

    /* renamed from: A */
    public ConstraintAnchor f25649A;

    /* renamed from: B */
    public ConstraintAnchor f25651B;

    /* renamed from: C */
    public ConstraintAnchor f25653C;

    /* renamed from: D */
    public ConstraintAnchor f25654D;

    /* renamed from: E */
    public ConstraintAnchor f25655E;

    /* renamed from: H */
    public ConstraintAnchor f25658H;

    /* renamed from: I */
    public ConstraintAnchor[] f25659I;

    /* renamed from: J */
    public ArrayList<ConstraintAnchor> f25660J;

    /* renamed from: L */
    public EnumC6848a[] f25662L;

    /* renamed from: Y */
    public int f25675Y;

    /* renamed from: Z */
    public int f25676Z;

    /* renamed from: b */
    public ChainRun f25679b;

    /* renamed from: c */
    public ChainRun f25681c;

    /* renamed from: c0 */
    public Object f25682c0;

    /* renamed from: h0 */
    public int f25692h0;

    /* renamed from: i0 */
    public int f25694i0;

    /* renamed from: j0 */
    public int f25696j0;

    /* renamed from: k0 */
    public int f25698k0;

    /* renamed from: l0 */
    public boolean f25700l0;

    /* renamed from: m0 */
    public boolean f25702m0;

    /* renamed from: n0 */
    public boolean f25704n0;

    /* renamed from: o0 */
    public boolean f25706o0;

    /* renamed from: p0 */
    public boolean f25708p0;

    /* renamed from: q0 */
    public boolean f25710q0;

    /* renamed from: s */
    public boolean f25713s;

    /* renamed from: t */
    public boolean f25715t;

    /* renamed from: v0 */
    public boolean f25720v0;

    /* renamed from: w0 */
    public boolean f25722w0;

    /* renamed from: z */
    public boolean f25727z;

    /* renamed from: a */
    public boolean f25677a = false;

    /* renamed from: d */
    public HorizontalWidgetRun f25683d = new HorizontalWidgetRun(this);

    /* renamed from: e */
    public VerticalWidgetRun f25685e = new VerticalWidgetRun(this);

    /* renamed from: f */
    public boolean[] f25687f = {true, true};

    /* renamed from: g */
    public int[] f25689g = {0, 0, 0, 0};

    /* renamed from: h */
    public int f25691h = -1;

    /* renamed from: i */
    public int f25693i = -1;

    /* renamed from: j */
    public int f25695j = 0;

    /* renamed from: k */
    public int f25697k = 0;

    /* renamed from: l */
    public int[] f25699l = new int[2];

    /* renamed from: m */
    public int f25701m = 0;

    /* renamed from: n */
    public int f25703n = 0;

    /* renamed from: o */
    public float f25705o = 1.0f;

    /* renamed from: p */
    public int f25707p = 0;

    /* renamed from: q */
    public int f25709q = 0;

    /* renamed from: r */
    public float f25711r = 1.0f;

    /* renamed from: u */
    public int f25717u = -1;

    /* renamed from: v */
    public float f25719v = 1.0f;

    /* renamed from: w */
    public int[] f25721w = {Integer.MAX_VALUE, Integer.MAX_VALUE};

    /* renamed from: x */
    public float f25723x = 0.0f;

    /* renamed from: y */
    public boolean f25725y = false;

    /* renamed from: F */
    public ConstraintAnchor f25656F = new ConstraintAnchor(this, ConstraintAnchor.EnumC6847a.CENTER_X);

    /* renamed from: G */
    public ConstraintAnchor f25657G = new ConstraintAnchor(this, ConstraintAnchor.EnumC6847a.CENTER_Y);

    /* renamed from: K */
    public boolean[] f25661K = new boolean[2];

    /* renamed from: M */
    public ConstraintWidget f25663M = null;

    /* renamed from: N */
    public int f25664N = 0;

    /* renamed from: O */
    public int f25665O = 0;

    /* renamed from: P */
    public float f25666P = 0.0f;

    /* renamed from: Q */
    public int f25667Q = -1;

    /* renamed from: R */
    public int f25668R = 0;

    /* renamed from: S */
    public int f25669S = 0;

    /* renamed from: T */
    public int f25670T = 0;

    /* renamed from: U */
    public int f25671U = 0;

    /* renamed from: V */
    public int f25672V = 0;

    /* renamed from: W */
    public int f25673W = 0;

    /* renamed from: X */
    public int f25674X = 0;

    /* renamed from: a0 */
    public float f25678a0 = 0.5f;

    /* renamed from: b0 */
    public float f25680b0 = 0.5f;

    /* renamed from: d0 */
    public int f25684d0 = 0;

    /* renamed from: e0 */
    public int f25686e0 = 0;

    /* renamed from: f0 */
    public String f25688f0 = null;

    /* renamed from: g0 */
    public String f25690g0 = null;

    /* renamed from: r0 */
    public boolean f25712r0 = false;

    /* renamed from: s0 */
    public boolean f25714s0 = false;

    /* renamed from: t0 */
    public int f25716t0 = 0;

    /* renamed from: u0 */
    public int f25718u0 = 0;

    /* renamed from: x0 */
    public float[] f25724x0 = {-1.0f, -1.0f};

    /* renamed from: y0 */
    public ConstraintWidget[] f25726y0 = {null, null};

    /* renamed from: z0 */
    public ConstraintWidget[] f25728z0 = {null, null};

    /* renamed from: A0 */
    public ConstraintWidget f25650A0 = null;

    /* renamed from: B0 */
    public ConstraintWidget f25652B0 = null;

    /* compiled from: ConstraintWidget.java */
    /* renamed from: tencent.y.d$a */
    /* loaded from: classes.dex */
    public enum EnumC6848a {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public ConstraintWidget() {
        ConstraintAnchor cVar = new ConstraintAnchor(this, ConstraintAnchor.EnumC6847a.LEFT);
        this.f25649A = cVar;
        ConstraintAnchor cVar2 = new ConstraintAnchor(this, ConstraintAnchor.EnumC6847a.TOP);
        this.f25651B = cVar2;
        ConstraintAnchor cVar3 = new ConstraintAnchor(this, ConstraintAnchor.EnumC6847a.RIGHT);
        this.f25653C = cVar3;
        ConstraintAnchor cVar4 = new ConstraintAnchor(this, ConstraintAnchor.EnumC6847a.BOTTOM);
        this.f25654D = cVar4;
        ConstraintAnchor cVar5 = new ConstraintAnchor(this, ConstraintAnchor.EnumC6847a.BASELINE);
        this.f25655E = cVar5;
        ConstraintAnchor cVar6 = new ConstraintAnchor(this, ConstraintAnchor.EnumC6847a.CENTER);
        this.f25658H = cVar6;
        this.f25659I = new ConstraintAnchor[]{cVar, cVar3, cVar2, cVar4, cVar5, cVar6};
        ArrayList<ConstraintAnchor> arrayList = new ArrayList<>();
        this.f25660J = arrayList;
        EnumC6848a aVar = EnumC6848a.FIXED;
        this.f25662L = new EnumC6848a[]{aVar, aVar};
        arrayList.add(this.f25649A);
        this.f25660J.add(this.f25651B);
        this.f25660J.add(this.f25653C);
        this.f25660J.add(this.f25654D);
        this.f25660J.add(this.f25656F);
        this.f25660J.add(this.f25657G);
        this.f25660J.add(this.f25658H);
        this.f25660J.add(this.f25655E);
    }

    /* renamed from: A */
    public void m1173A() {
        ConstraintWidget dVar = this.f25663M;
        if (dVar != null && (dVar instanceof ConstraintWidgetContainer)) {
            Objects.requireNonNull((ConstraintWidgetContainer) dVar);
        }
        int size = this.f25660J.size();
        for (int i = 0; i < size; i++) {
            this.f25660J.get(i).m1176h();
        }
    }

    /* renamed from: B */
    public void mo1119B(C6317c cVar) {
        this.f25649A.m1175i();
        this.f25651B.m1175i();
        this.f25653C.m1175i();
        this.f25654D.m1175i();
        this.f25655E.m1175i();
        this.f25658H.m1175i();
        this.f25656F.m1175i();
        this.f25657G.m1175i();
    }

    /* renamed from: C */
    public void m1172C(int i) {
        this.f25674X = i;
        this.f25725y = i > 0;
    }

    /* renamed from: D */
    public void m1171D(int i) {
        this.f25665O = i;
        int i2 = this.f25676Z;
        if (i < i2) {
            this.f25665O = i2;
        }
    }

    /* renamed from: E */
    public void m1170E(EnumC6848a aVar) {
        this.f25662L[0] = aVar;
    }

    /* renamed from: F */
    public void m1169F(int i) {
        if (i < 0) {
            this.f25676Z = 0;
        } else {
            this.f25676Z = i;
        }
    }

    /* renamed from: G */
    public void m1168G(int i) {
        if (i < 0) {
            this.f25675Y = 0;
        } else {
            this.f25675Y = i;
        }
    }

    /* renamed from: H */
    public void m1167H(EnumC6848a aVar) {
        this.f25662L[1] = aVar;
    }

    /* renamed from: I */
    public void m1166I(int i) {
        this.f25664N = i;
        int i2 = this.f25675Y;
        if (i < i2) {
            this.f25664N = i2;
        }
    }

    /* renamed from: J */
    public void mo1147J(boolean z, boolean z2) {
        int i;
        int i2;
        EnumC6848a aVar = EnumC6848a.FIXED;
        HorizontalWidgetRun jVar = this.f25683d;
        boolean z3 = z & jVar.f26823g;
        VerticalWidgetRun lVar = this.f25685e;
        boolean z4 = z2 & lVar.f26823g;
        int i3 = jVar.f26824h.f26795g;
        int i4 = lVar.f26824h.f26795g;
        int i5 = jVar.f26825i.f26795g;
        int i6 = lVar.f26825i.f26795g;
        int i7 = i6 - i4;
        if (i5 - i3 < 0 || i7 < 0 || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE) {
            i5 = 0;
            i6 = 0;
            i3 = 0;
            i4 = 0;
        }
        int i8 = i5 - i3;
        int i9 = i6 - i4;
        if (z3) {
            this.f25668R = i3;
        }
        if (z4) {
            this.f25669S = i4;
        }
        if (this.f25686e0 == 8) {
            this.f25664N = 0;
            this.f25665O = 0;
            return;
        }
        if (z3) {
            if (this.f25662L[0] == aVar && i8 < (i2 = this.f25664N)) {
                i8 = i2;
            }
            this.f25664N = i8;
            int i10 = this.f25675Y;
            if (i8 < i10) {
                this.f25664N = i10;
            }
        }
        if (z4) {
            if (this.f25662L[1] == aVar && i9 < (i = this.f25665O)) {
                i9 = i;
            }
            this.f25665O = i9;
            int i11 = this.f25676Z;
            if (i9 < i11) {
                this.f25665O = i11;
            }
        }
    }

    /* renamed from: K */
    public void mo1131K(LinearSystem dVar) {
        int i;
        int i2;
        int o = dVar.m1677o(this.f25649A);
        int o2 = dVar.m1677o(this.f25651B);
        int o3 = dVar.m1677o(this.f25653C);
        int o4 = dVar.m1677o(this.f25654D);
        HorizontalWidgetRun jVar = this.f25683d;
        DependencyNode fVar = jVar.f26824h;
        if (fVar.f26798j) {
            DependencyNode fVar2 = jVar.f26825i;
            if (fVar2.f26798j) {
                o = fVar.f26795g;
                o3 = fVar2.f26795g;
            }
        }
        VerticalWidgetRun lVar = this.f25685e;
        DependencyNode fVar3 = lVar.f26824h;
        if (fVar3.f26798j) {
            DependencyNode fVar4 = lVar.f26825i;
            if (fVar4.f26798j) {
                o2 = fVar3.f26795g;
                o4 = fVar4.f26795g;
            }
        }
        int i3 = o4 - o2;
        if (o3 - o < 0 || i3 < 0 || o == Integer.MIN_VALUE || o == Integer.MAX_VALUE || o2 == Integer.MIN_VALUE || o2 == Integer.MAX_VALUE || o3 == Integer.MIN_VALUE || o3 == Integer.MAX_VALUE || o4 == Integer.MIN_VALUE || o4 == Integer.MAX_VALUE) {
            o4 = 0;
            o = 0;
            o2 = 0;
            o3 = 0;
        }
        int i4 = o3 - o;
        int i5 = o4 - o2;
        this.f25668R = o;
        this.f25669S = o2;
        if (this.f25686e0 == 8) {
            this.f25664N = 0;
            this.f25665O = 0;
            return;
        }
        EnumC6848a[] aVarArr = this.f25662L;
        EnumC6848a aVar = aVarArr[0];
        EnumC6848a aVar2 = EnumC6848a.FIXED;
        if (aVar == aVar2 && i4 < (i2 = this.f25664N)) {
            i4 = i2;
        }
        if (aVarArr[1] == aVar2 && i5 < (i = this.f25665O)) {
            i5 = i;
        }
        this.f25664N = i4;
        this.f25665O = i5;
        int i6 = this.f25676Z;
        if (i5 < i6) {
            this.f25665O = i6;
        }
        int i7 = this.f25675Y;
        if (i4 < i7) {
            this.f25664N = i7;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:194:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02fc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:307:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo1129d(tencent.p736x.LinearSystem r48) {
        /*
            Method dump skipped, instructions count: 1524
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p767y.ConstraintWidget.mo1129d(tencent.x.d):void");
    }

    /* renamed from: e */
    public boolean mo1128e() {
        return this.f25686e0 != 8;
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02e2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x03af A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x03d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:292:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:295:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0180  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1165f(tencent.p736x.LinearSystem r29, boolean r30, boolean r31, boolean r32, boolean r33, tencent.p736x.SolverVariable r34, tencent.p736x.SolverVariable r35, tencent.p767y.ConstraintWidget.EnumC6848a r36, boolean r37, tencent.p767y.ConstraintAnchor r38, tencent.p767y.ConstraintAnchor r39, int r40, int r41, int r42, int r43, float r44, boolean r45, boolean r46, boolean r47, boolean r48, int r49, int r50, int r51, int r52, float r53, boolean r54) {
        /*
            Method dump skipped, instructions count: 1046
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p767y.ConstraintWidget.m1165f(tencent.x.d, boolean, boolean, boolean, boolean, tencent.x.g, tencent.x.g, tencent.y.d$a, boolean, tencent.y.c, tencent.y.c, int, int, int, int, float, boolean, boolean, boolean, boolean, int, int, int, int, float, boolean):void");
    }

    /* renamed from: g */
    public void m1164g(ConstraintAnchor.EnumC6847a aVar, ConstraintWidget dVar, ConstraintAnchor.EnumC6847a aVar2, int i) {
        boolean z;
        ConstraintAnchor.EnumC6847a aVar3 = ConstraintAnchor.EnumC6847a.CENTER_Y;
        ConstraintAnchor.EnumC6847a aVar4 = ConstraintAnchor.EnumC6847a.CENTER_X;
        ConstraintAnchor.EnumC6847a aVar5 = ConstraintAnchor.EnumC6847a.LEFT;
        ConstraintAnchor.EnumC6847a aVar6 = ConstraintAnchor.EnumC6847a.TOP;
        ConstraintAnchor.EnumC6847a aVar7 = ConstraintAnchor.EnumC6847a.RIGHT;
        ConstraintAnchor.EnumC6847a aVar8 = ConstraintAnchor.EnumC6847a.BOTTOM;
        ConstraintAnchor.EnumC6847a aVar9 = ConstraintAnchor.EnumC6847a.CENTER;
        if (aVar == aVar9) {
            if (aVar2 == aVar9) {
                ConstraintAnchor k = mo1127k(aVar5);
                ConstraintAnchor k2 = mo1127k(aVar7);
                ConstraintAnchor k3 = mo1127k(aVar6);
                ConstraintAnchor k4 = mo1127k(aVar8);
                boolean z2 = true;
                if ((k == null || !k.m1178f()) && (k2 == null || !k2.m1178f())) {
                    m1164g(aVar5, dVar, aVar5, 0);
                    m1164g(aVar7, dVar, aVar7, 0);
                    z = true;
                } else {
                    z = false;
                }
                if ((k3 == null || !k3.m1178f()) && (k4 == null || !k4.m1178f())) {
                    m1164g(aVar6, dVar, aVar6, 0);
                    m1164g(aVar8, dVar, aVar8, 0);
                } else {
                    z2 = false;
                }
                if (z && z2) {
                    mo1127k(aVar9).m1183a(dVar.mo1127k(aVar9), 0);
                } else if (z) {
                    mo1127k(aVar4).m1183a(dVar.mo1127k(aVar4), 0);
                } else if (z2) {
                    mo1127k(aVar3).m1183a(dVar.mo1127k(aVar3), 0);
                }
            } else if (aVar2 == aVar5 || aVar2 == aVar7) {
                m1164g(aVar5, dVar, aVar2, 0);
                m1164g(aVar7, dVar, aVar2, 0);
                mo1127k(aVar9).m1183a(dVar.mo1127k(aVar2), 0);
            } else if (aVar2 == aVar6 || aVar2 == aVar8) {
                m1164g(aVar6, dVar, aVar2, 0);
                m1164g(aVar8, dVar, aVar2, 0);
                mo1127k(aVar9).m1183a(dVar.mo1127k(aVar2), 0);
            }
        } else if (aVar == aVar4 && (aVar2 == aVar5 || aVar2 == aVar7)) {
            ConstraintAnchor k5 = mo1127k(aVar5);
            ConstraintAnchor k6 = dVar.mo1127k(aVar2);
            ConstraintAnchor k7 = mo1127k(aVar7);
            k5.m1183a(k6, 0);
            k7.m1183a(k6, 0);
            mo1127k(aVar4).m1183a(k6, 0);
        } else if (aVar == aVar3 && (aVar2 == aVar6 || aVar2 == aVar8)) {
            ConstraintAnchor k8 = dVar.mo1127k(aVar2);
            mo1127k(aVar6).m1183a(k8, 0);
            mo1127k(aVar8).m1183a(k8, 0);
            mo1127k(aVar3).m1183a(k8, 0);
        } else if (aVar == aVar4 && aVar2 == aVar4) {
            mo1127k(aVar5).m1183a(dVar.mo1127k(aVar5), 0);
            mo1127k(aVar7).m1183a(dVar.mo1127k(aVar7), 0);
            mo1127k(aVar4).m1183a(dVar.mo1127k(aVar2), 0);
        } else if (aVar == aVar3 && aVar2 == aVar3) {
            mo1127k(aVar6).m1183a(dVar.mo1127k(aVar6), 0);
            mo1127k(aVar8).m1183a(dVar.mo1127k(aVar8), 0);
            mo1127k(aVar3).m1183a(dVar.mo1127k(aVar2), 0);
        } else {
            ConstraintAnchor k9 = mo1127k(aVar);
            ConstraintAnchor k10 = dVar.mo1127k(aVar2);
            if (k9.m1177g(k10)) {
                ConstraintAnchor.EnumC6847a aVar10 = ConstraintAnchor.EnumC6847a.BASELINE;
                if (aVar == aVar10) {
                    ConstraintAnchor k11 = mo1127k(aVar6);
                    ConstraintAnchor k12 = mo1127k(aVar8);
                    if (k11 != null) {
                        k11.m1176h();
                    }
                    if (k12 != null) {
                        k12.m1176h();
                    }
                    i = 0;
                } else if (aVar == aVar6 || aVar == aVar8) {
                    ConstraintAnchor k13 = mo1127k(aVar10);
                    if (k13 != null) {
                        k13.m1176h();
                    }
                    ConstraintAnchor k14 = mo1127k(aVar9);
                    if (k14.f25635d != k10) {
                        k14.m1176h();
                    }
                    ConstraintAnchor d = mo1127k(aVar).m1180d();
                    ConstraintAnchor k15 = mo1127k(aVar3);
                    if (k15.m1178f()) {
                        d.m1176h();
                        k15.m1176h();
                    }
                } else if (aVar == aVar5 || aVar == aVar7) {
                    ConstraintAnchor k16 = mo1127k(aVar9);
                    if (k16.f25635d != k10) {
                        k16.m1176h();
                    }
                    ConstraintAnchor d2 = mo1127k(aVar).m1180d();
                    ConstraintAnchor k17 = mo1127k(aVar4);
                    if (k17.m1178f()) {
                        d2.m1176h();
                        k17.m1176h();
                    }
                }
                k9.m1183a(k10, i);
            }
        }
    }

    /* renamed from: h */
    public void m1163h(ConstraintAnchor cVar, ConstraintAnchor cVar2, int i) {
        if (cVar.f25633b == this) {
            m1164g(cVar.f25634c, cVar2.f25633b, cVar2.f25634c, i);
        }
    }

    /* renamed from: i */
    public void mo1124i(ConstraintWidget dVar, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        this.f25691h = dVar.f25691h;
        this.f25693i = dVar.f25693i;
        this.f25695j = dVar.f25695j;
        this.f25697k = dVar.f25697k;
        int[] iArr = this.f25699l;
        int[] iArr2 = dVar.f25699l;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        this.f25701m = dVar.f25701m;
        this.f25703n = dVar.f25703n;
        this.f25707p = dVar.f25707p;
        this.f25709q = dVar.f25709q;
        this.f25711r = dVar.f25711r;
        this.f25713s = dVar.f25713s;
        this.f25715t = dVar.f25715t;
        this.f25717u = dVar.f25717u;
        this.f25719v = dVar.f25719v;
        int[] iArr3 = dVar.f25721w;
        this.f25721w = Arrays.copyOf(iArr3, iArr3.length);
        this.f25723x = dVar.f25723x;
        this.f25725y = dVar.f25725y;
        this.f25727z = dVar.f25727z;
        this.f25649A.m1176h();
        this.f25651B.m1176h();
        this.f25653C.m1176h();
        this.f25654D.m1176h();
        this.f25655E.m1176h();
        this.f25656F.m1176h();
        this.f25657G.m1176h();
        this.f25658H.m1176h();
        this.f25662L = (EnumC6848a[]) Arrays.copyOf(this.f25662L, 2);
        ConstraintWidget dVar2 = null;
        this.f25663M = this.f25663M == null ? null : hashMap.get(dVar.f25663M);
        this.f25664N = dVar.f25664N;
        this.f25665O = dVar.f25665O;
        this.f25666P = dVar.f25666P;
        this.f25667Q = dVar.f25667Q;
        this.f25668R = dVar.f25668R;
        this.f25669S = dVar.f25669S;
        this.f25670T = dVar.f25670T;
        this.f25671U = dVar.f25671U;
        this.f25672V = dVar.f25672V;
        this.f25673W = dVar.f25673W;
        this.f25674X = dVar.f25674X;
        this.f25675Y = dVar.f25675Y;
        this.f25676Z = dVar.f25676Z;
        this.f25678a0 = dVar.f25678a0;
        this.f25680b0 = dVar.f25680b0;
        this.f25682c0 = dVar.f25682c0;
        this.f25684d0 = dVar.f25684d0;
        this.f25686e0 = dVar.f25686e0;
        this.f25688f0 = dVar.f25688f0;
        this.f25690g0 = dVar.f25690g0;
        this.f25692h0 = dVar.f25692h0;
        this.f25694i0 = dVar.f25694i0;
        this.f25696j0 = dVar.f25696j0;
        this.f25698k0 = dVar.f25698k0;
        this.f25700l0 = dVar.f25700l0;
        this.f25702m0 = dVar.f25702m0;
        this.f25704n0 = dVar.f25704n0;
        this.f25706o0 = dVar.f25706o0;
        this.f25708p0 = dVar.f25708p0;
        this.f25710q0 = dVar.f25710q0;
        this.f25712r0 = dVar.f25712r0;
        this.f25714s0 = dVar.f25714s0;
        this.f25716t0 = dVar.f25716t0;
        this.f25718u0 = dVar.f25718u0;
        this.f25720v0 = dVar.f25720v0;
        this.f25722w0 = dVar.f25722w0;
        float[] fArr = this.f25724x0;
        float[] fArr2 = dVar.f25724x0;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        ConstraintWidget[] dVarArr = this.f25726y0;
        ConstraintWidget[] dVarArr2 = dVar.f25726y0;
        dVarArr[0] = dVarArr2[0];
        dVarArr[1] = dVarArr2[1];
        ConstraintWidget[] dVarArr3 = this.f25728z0;
        ConstraintWidget[] dVarArr4 = dVar.f25728z0;
        dVarArr3[0] = dVarArr4[0];
        dVarArr3[1] = dVarArr4[1];
        ConstraintWidget dVar3 = dVar.f25650A0;
        this.f25650A0 = dVar3 == null ? null : hashMap.get(dVar3);
        ConstraintWidget dVar4 = dVar.f25652B0;
        if (dVar4 != null) {
            dVar2 = hashMap.get(dVar4);
        }
        this.f25652B0 = dVar2;
    }

    /* renamed from: j */
    public void m1162j(LinearSystem dVar) {
        dVar.m1680l(this.f25649A);
        dVar.m1680l(this.f25651B);
        dVar.m1680l(this.f25653C);
        dVar.m1680l(this.f25654D);
        if (this.f25674X > 0) {
            dVar.m1680l(this.f25655E);
        }
    }

    /* renamed from: k */
    public ConstraintAnchor mo1127k(ConstraintAnchor.EnumC6847a aVar) {
        switch (aVar.ordinal()) {
            case 0:
                return null;
            case 1:
                return this.f25649A;
            case 2:
                return this.f25651B;
            case 3:
                return this.f25653C;
            case 4:
                return this.f25654D;
            case 5:
                return this.f25655E;
            case 6:
                return this.f25658H;
            case 7:
                return this.f25656F;
            case 8:
                return this.f25657G;
            default:
                throw new AssertionError(aVar.name());
        }
    }

    /* renamed from: l */
    public int m1161l() {
        return m1151v() + this.f25665O;
    }

    /* renamed from: m */
    public EnumC6848a m1160m(int i) {
        if (i == 0) {
            return m1158o();
        }
        if (i == 1) {
            return m1154s();
        }
        return null;
    }

    /* renamed from: n */
    public int m1159n() {
        if (this.f25686e0 == 8) {
            return 0;
        }
        return this.f25665O;
    }

    /* renamed from: o */
    public EnumC6848a m1158o() {
        return this.f25662L[0];
    }

    /* renamed from: p */
    public ConstraintWidget m1157p(int i) {
        ConstraintAnchor cVar;
        ConstraintAnchor cVar2;
        if (i == 0) {
            ConstraintAnchor cVar3 = this.f25653C;
            ConstraintAnchor cVar4 = cVar3.f25635d;
            if (cVar4 == null || cVar4.f25635d != cVar3) {
                return null;
            }
            return cVar4.f25633b;
        } else if (i == 1 && (cVar2 = (cVar = this.f25654D).f25635d) != null && cVar2.f25635d == cVar) {
            return cVar2.f25633b;
        } else {
            return null;
        }
    }

    /* renamed from: q */
    public ConstraintWidget m1156q(int i) {
        ConstraintAnchor cVar;
        ConstraintAnchor cVar2;
        if (i == 0) {
            ConstraintAnchor cVar3 = this.f25649A;
            ConstraintAnchor cVar4 = cVar3.f25635d;
            if (cVar4 == null || cVar4.f25635d != cVar3) {
                return null;
            }
            return cVar4.f25633b;
        } else if (i == 1 && (cVar2 = (cVar = this.f25651B).f25635d) != null && cVar2.f25635d == cVar) {
            return cVar2.f25633b;
        } else {
            return null;
        }
    }

    /* renamed from: r */
    public int m1155r() {
        return m1152u() + this.f25664N;
    }

    /* renamed from: s */
    public EnumC6848a m1154s() {
        return this.f25662L[1];
    }

    /* renamed from: t */
    public int m1153t() {
        if (this.f25686e0 == 8) {
            return 0;
        }
        return this.f25664N;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String str = "";
        sb.append(this.f25690g0 != null ? outline.m3653M(outline.m3646T("type: "), this.f25690g0, " ") : str);
        if (this.f25688f0 != null) {
            str = outline.m3653M(outline.m3646T("id: "), this.f25688f0, " ");
        }
        sb.append(str);
        sb.append("(");
        sb.append(this.f25668R);
        sb.append(", ");
        sb.append(this.f25669S);
        sb.append(") - (");
        sb.append(this.f25664N);
        sb.append(" x ");
        return outline.m3656J(sb, this.f25665O, ")");
    }

    /* renamed from: u */
    public int m1152u() {
        ConstraintWidget dVar = this.f25663M;
        if (dVar == null || !(dVar instanceof ConstraintWidgetContainer)) {
            return this.f25668R;
        }
        return ((ConstraintWidgetContainer) dVar).f25739I0 + this.f25668R;
    }

    /* renamed from: v */
    public int m1151v() {
        ConstraintWidget dVar = this.f25663M;
        if (dVar == null || !(dVar instanceof ConstraintWidgetContainer)) {
            return this.f25669S;
        }
        return ((ConstraintWidgetContainer) dVar).f25740J0 + this.f25669S;
    }

    /* renamed from: w */
    public final boolean m1150w(int i) {
        int i2 = i * 2;
        ConstraintAnchor[] cVarArr = this.f25659I;
        if (!(cVarArr[i2].f25635d == null || cVarArr[i2].f25635d.f25635d == cVarArr[i2])) {
            int i3 = i2 + 1;
            if (cVarArr[i3].f25635d != null && cVarArr[i3].f25635d.f25635d == cVarArr[i3]) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: x */
    public boolean m1149x() {
        ConstraintAnchor cVar = this.f25649A;
        ConstraintAnchor cVar2 = cVar.f25635d;
        if (cVar2 != null && cVar2.f25635d == cVar) {
            return true;
        }
        ConstraintAnchor cVar3 = this.f25653C;
        ConstraintAnchor cVar4 = cVar3.f25635d;
        return cVar4 != null && cVar4.f25635d == cVar3;
    }

    /* renamed from: y */
    public boolean m1148y() {
        ConstraintAnchor cVar = this.f25651B;
        ConstraintAnchor cVar2 = cVar.f25635d;
        if (cVar2 != null && cVar2.f25635d == cVar) {
            return true;
        }
        ConstraintAnchor cVar3 = this.f25654D;
        ConstraintAnchor cVar4 = cVar3.f25635d;
        return cVar4 != null && cVar4.f25635d == cVar3;
    }

    /* renamed from: z */
    public void mo1116z() {
        this.f25649A.m1176h();
        this.f25651B.m1176h();
        this.f25653C.m1176h();
        this.f25654D.m1176h();
        this.f25655E.m1176h();
        this.f25656F.m1176h();
        this.f25657G.m1176h();
        this.f25658H.m1176h();
        this.f25663M = null;
        this.f25723x = 0.0f;
        this.f25664N = 0;
        this.f25665O = 0;
        this.f25666P = 0.0f;
        this.f25667Q = -1;
        this.f25668R = 0;
        this.f25669S = 0;
        this.f25672V = 0;
        this.f25673W = 0;
        this.f25674X = 0;
        this.f25675Y = 0;
        this.f25676Z = 0;
        this.f25678a0 = 0.5f;
        this.f25680b0 = 0.5f;
        EnumC6848a[] aVarArr = this.f25662L;
        EnumC6848a aVar = EnumC6848a.FIXED;
        aVarArr[0] = aVar;
        aVarArr[1] = aVar;
        this.f25682c0 = null;
        this.f25684d0 = 0;
        this.f25686e0 = 0;
        this.f25690g0 = null;
        this.f25708p0 = false;
        this.f25710q0 = false;
        this.f25716t0 = 0;
        this.f25718u0 = 0;
        this.f25720v0 = false;
        this.f25722w0 = false;
        float[] fArr = this.f25724x0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f25691h = -1;
        this.f25693i = -1;
        int[] iArr = this.f25721w;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f25695j = 0;
        this.f25697k = 0;
        this.f25705o = 1.0f;
        this.f25711r = 1.0f;
        this.f25703n = Integer.MAX_VALUE;
        this.f25709q = Integer.MAX_VALUE;
        this.f25701m = 0;
        this.f25707p = 0;
        this.f25717u = -1;
        this.f25719v = 1.0f;
        this.f25712r0 = false;
        this.f25714s0 = false;
        boolean[] zArr = this.f25687f;
        zArr[0] = true;
        zArr[1] = true;
        boolean[] zArr2 = this.f25661K;
        zArr2[0] = false;
        zArr2[1] = false;
    }
}
