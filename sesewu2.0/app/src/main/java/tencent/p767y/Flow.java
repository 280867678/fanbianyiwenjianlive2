package tencent.p767y;

import java.util.ArrayList;
import java.util.HashMap;
import tencent.p736x.LinearSystem;
import tencent.p767y.ConstraintWidget;

/* renamed from: tencent.y.f */
/* loaded from: classes.dex */
public class Flow extends VirtualLayout {

    /* renamed from: m1 */
    public ConstraintWidget[] f25771m1;

    /* renamed from: P0 */
    public int f25748P0 = -1;

    /* renamed from: Q0 */
    public int f25749Q0 = -1;

    /* renamed from: R0 */
    public int f25750R0 = -1;

    /* renamed from: S0 */
    public int f25751S0 = -1;

    /* renamed from: T0 */
    public int f25752T0 = -1;

    /* renamed from: U0 */
    public int f25753U0 = -1;

    /* renamed from: V0 */
    public float f25754V0 = 0.5f;

    /* renamed from: W0 */
    public float f25755W0 = 0.5f;

    /* renamed from: X0 */
    public float f25756X0 = 0.5f;

    /* renamed from: Y0 */
    public float f25757Y0 = 0.5f;

    /* renamed from: Z0 */
    public float f25758Z0 = 0.5f;

    /* renamed from: a1 */
    public float f25759a1 = 0.5f;

    /* renamed from: b1 */
    public int f25760b1 = 0;

    /* renamed from: c1 */
    public int f25761c1 = 0;

    /* renamed from: d1 */
    public int f25762d1 = 2;

    /* renamed from: e1 */
    public int f25763e1 = 2;

    /* renamed from: f1 */
    public int f25764f1 = 0;

    /* renamed from: g1 */
    public int f25765g1 = -1;

    /* renamed from: h1 */
    public int f25766h1 = 0;

    /* renamed from: i1 */
    public ArrayList<C6849a> f25767i1 = new ArrayList<>();

    /* renamed from: j1 */
    public ConstraintWidget[] f25768j1 = null;

    /* renamed from: k1 */
    public ConstraintWidget[] f25769k1 = null;

    /* renamed from: l1 */
    public int[] f25770l1 = null;

    /* renamed from: n1 */
    public int f25772n1 = 0;

    /* compiled from: Flow.java */
    /* renamed from: tencent.y.f$a */
    /* loaded from: classes.dex */
    public class C6849a {

        /* renamed from: a */
        public int f25773a;

        /* renamed from: d */
        public ConstraintAnchor f25776d;

        /* renamed from: e */
        public ConstraintAnchor f25777e;

        /* renamed from: f */
        public ConstraintAnchor f25778f;

        /* renamed from: g */
        public ConstraintAnchor f25779g;

        /* renamed from: h */
        public int f25780h;

        /* renamed from: i */
        public int f25781i;

        /* renamed from: j */
        public int f25782j;

        /* renamed from: k */
        public int f25783k;

        /* renamed from: q */
        public int f25789q;

        /* renamed from: b */
        public ConstraintWidget f25774b = null;

        /* renamed from: c */
        public int f25775c = 0;

        /* renamed from: l */
        public int f25784l = 0;

        /* renamed from: m */
        public int f25785m = 0;

        /* renamed from: n */
        public int f25786n = 0;

        /* renamed from: o */
        public int f25787o = 0;

        /* renamed from: p */
        public int f25788p = 0;

        public C6849a(int i, ConstraintAnchor cVar, ConstraintAnchor cVar2, ConstraintAnchor cVar3, ConstraintAnchor cVar4, int i2) {
            this.f25773a = 0;
            this.f25780h = 0;
            this.f25781i = 0;
            this.f25782j = 0;
            this.f25783k = 0;
            this.f25789q = 0;
            this.f25773a = i;
            this.f25776d = cVar;
            this.f25777e = cVar2;
            this.f25778f = cVar3;
            this.f25779g = cVar4;
            this.f25780h = Flow.this.f25802I0;
            this.f25781i = Flow.this.f25798E0;
            this.f25782j = Flow.this.f25803J0;
            this.f25783k = Flow.this.f25799F0;
            this.f25789q = i2;
        }

        /* renamed from: a */
        public void m1137a(ConstraintWidget dVar) {
            ConstraintWidget.EnumC6848a aVar = ConstraintWidget.EnumC6848a.MATCH_CONSTRAINT;
            int i = 0;
            if (this.f25773a == 0) {
                int O = Flow.this.m1138O(dVar, this.f25789q);
                if (dVar.m1158o() == aVar) {
                    this.f25788p++;
                    O = 0;
                }
                Flow fVar = Flow.this;
                int i2 = fVar.f25760b1;
                if (dVar.f25686e0 != 8) {
                    i = i2;
                }
                this.f25784l = O + i + this.f25784l;
                int N = fVar.m1139N(dVar, this.f25789q);
                if (this.f25774b == null || this.f25775c < N) {
                    this.f25774b = dVar;
                    this.f25775c = N;
                    this.f25785m = N;
                }
            } else {
                int O2 = Flow.this.m1138O(dVar, this.f25789q);
                int N2 = Flow.this.m1139N(dVar, this.f25789q);
                if (dVar.m1154s() == aVar) {
                    this.f25788p++;
                    N2 = 0;
                }
                int i3 = Flow.this.f25761c1;
                if (dVar.f25686e0 != 8) {
                    i = i3;
                }
                this.f25785m = N2 + i + this.f25785m;
                if (this.f25774b == null || this.f25775c < O2) {
                    this.f25774b = dVar;
                    this.f25775c = O2;
                    this.f25784l = O2;
                }
            }
            this.f25787o++;
        }

        /* renamed from: b */
        public void m1136b(boolean z, int i, boolean z2) {
            int i2;
            float f;
            ConstraintWidget dVar;
            char c;
            int i3;
            float f2;
            int i4 = this.f25787o;
            for (int i5 = 0; i5 < i4; i5++) {
                int i6 = this.f25786n + i5;
                Flow fVar = Flow.this;
                if (i6 >= fVar.f25772n1) {
                    break;
                }
                ConstraintWidget dVar2 = fVar.f25771m1[i6];
                if (dVar2 != null) {
                    dVar2.m1173A();
                }
            }
            if (!(i4 == 0 || this.f25774b == null)) {
                boolean z3 = z2 && i == 0;
                int i7 = -1;
                int i8 = -1;
                for (int i9 = 0; i9 < i4; i9++) {
                    int i10 = this.f25786n + (z ? (i4 - 1) - i9 : i9);
                    Flow fVar2 = Flow.this;
                    if (i10 >= fVar2.f25772n1) {
                        break;
                    }
                    if (fVar2.f25771m1[i10].f25686e0 == 0) {
                        if (i7 == -1) {
                            i7 = i9;
                        }
                        i8 = i9;
                    }
                }
                ConstraintWidget dVar3 = null;
                if (this.f25773a == 0) {
                    ConstraintWidget dVar4 = this.f25774b;
                    Flow fVar3 = Flow.this;
                    dVar4.f25718u0 = fVar3.f25749Q0;
                    int i11 = this.f25781i;
                    if (i > 0) {
                        i11 += fVar3.f25761c1;
                    }
                    dVar4.f25651B.m1183a(this.f25777e, i11);
                    if (z2) {
                        dVar4.f25654D.m1183a(this.f25779g, this.f25783k);
                    }
                    if (i > 0) {
                        this.f25777e.f25633b.f25654D.m1183a(dVar4.f25651B, 0);
                    }
                    if (Flow.this.f25763e1 == 3 && !dVar4.f25725y) {
                        for (int i12 = 0; i12 < i4; i12++) {
                            int i13 = this.f25786n + (z ? (i4 - 1) - i12 : i12);
                            Flow fVar4 = Flow.this;
                            if (i13 >= fVar4.f25772n1) {
                                break;
                            }
                            dVar = fVar4.f25771m1[i13];
                            if (dVar.f25725y) {
                                break;
                            }
                        }
                    }
                    dVar = dVar4;
                    int i14 = 0;
                    while (i14 < i4) {
                        int i15 = z ? (i4 - 1) - i14 : i14;
                        int i16 = this.f25786n + i15;
                        Flow fVar5 = Flow.this;
                        if (i16 < fVar5.f25772n1) {
                            ConstraintWidget dVar5 = fVar5.f25771m1[i16];
                            if (i14 == 0) {
                                dVar5.m1163h(dVar5.f25649A, this.f25776d, this.f25780h);
                            }
                            if (i15 == 0) {
                                Flow fVar6 = Flow.this;
                                int i17 = fVar6.f25748P0;
                                float f3 = fVar6.f25754V0;
                                if (this.f25786n != 0 || (i3 = fVar6.f25750R0) == -1) {
                                    if (z2 && (i3 = fVar6.f25752T0) != -1) {
                                        f2 = fVar6.f25758Z0;
                                    }
                                    dVar5.f25716t0 = i17;
                                    dVar5.f25678a0 = f3;
                                } else {
                                    f2 = fVar6.f25756X0;
                                }
                                f3 = f2;
                                i17 = i3;
                                dVar5.f25716t0 = i17;
                                dVar5.f25678a0 = f3;
                            }
                            if (i14 == i4 - 1) {
                                dVar5.m1163h(dVar5.f25653C, this.f25778f, this.f25782j);
                            }
                            if (dVar3 != null) {
                                dVar5.f25649A.m1183a(dVar3.f25653C, Flow.this.f25760b1);
                                if (i14 == i7) {
                                    dVar5.f25649A.m1174j(this.f25780h);
                                }
                                dVar3.f25653C.m1183a(dVar5.f25649A, 0);
                                if (i14 == i8 + 1) {
                                    dVar3.f25653C.m1174j(this.f25782j);
                                }
                            }
                            if (dVar5 != dVar4) {
                                int i18 = Flow.this.f25763e1;
                                c = 3;
                                if (i18 == 3 && dVar.f25725y && dVar5 != dVar && dVar5.f25725y) {
                                    dVar5.f25655E.m1183a(dVar.f25655E, 0);
                                } else if (i18 == 0) {
                                    dVar5.f25651B.m1183a(dVar4.f25651B, 0);
                                } else if (i18 == 1) {
                                    dVar5.f25654D.m1183a(dVar4.f25654D, 0);
                                } else if (z3) {
                                    dVar5.f25651B.m1183a(this.f25777e, this.f25781i);
                                    dVar5.f25654D.m1183a(this.f25779g, this.f25783k);
                                } else {
                                    dVar5.f25651B.m1183a(dVar4.f25651B, 0);
                                    dVar5.f25654D.m1183a(dVar4.f25654D, 0);
                                }
                            } else {
                                c = 3;
                            }
                            i14++;
                            dVar3 = dVar5;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                ConstraintWidget dVar6 = this.f25774b;
                Flow fVar7 = Flow.this;
                dVar6.f25716t0 = fVar7.f25748P0;
                int i19 = this.f25780h;
                if (i > 0) {
                    i19 += fVar7.f25760b1;
                }
                if (z) {
                    dVar6.f25653C.m1183a(this.f25778f, i19);
                    if (z2) {
                        dVar6.f25649A.m1183a(this.f25776d, this.f25782j);
                    }
                    if (i > 0) {
                        this.f25778f.f25633b.f25649A.m1183a(dVar6.f25653C, 0);
                    }
                } else {
                    dVar6.f25649A.m1183a(this.f25776d, i19);
                    if (z2) {
                        dVar6.f25653C.m1183a(this.f25778f, this.f25782j);
                    }
                    if (i > 0) {
                        this.f25776d.f25633b.f25653C.m1183a(dVar6.f25649A, 0);
                    }
                }
                int i20 = 0;
                while (i20 < i4) {
                    int i21 = this.f25786n + i20;
                    Flow fVar8 = Flow.this;
                    if (i21 < fVar8.f25772n1) {
                        ConstraintWidget dVar7 = fVar8.f25771m1[i21];
                        if (i20 == 0) {
                            dVar7.m1163h(dVar7.f25651B, this.f25777e, this.f25781i);
                            Flow fVar9 = Flow.this;
                            int i22 = fVar9.f25749Q0;
                            float f4 = fVar9.f25755W0;
                            if (this.f25786n != 0 || (i2 = fVar9.f25751S0) == -1) {
                                if (z2 && (i2 = fVar9.f25753U0) != -1) {
                                    f = fVar9.f25759a1;
                                }
                                dVar7.f25718u0 = i22;
                                dVar7.f25680b0 = f4;
                            } else {
                                f = fVar9.f25757Y0;
                            }
                            f4 = f;
                            i22 = i2;
                            dVar7.f25718u0 = i22;
                            dVar7.f25680b0 = f4;
                        }
                        if (i20 == i4 - 1) {
                            dVar7.m1163h(dVar7.f25654D, this.f25779g, this.f25783k);
                        }
                        if (dVar3 != null) {
                            dVar7.f25651B.m1183a(dVar3.f25654D, Flow.this.f25761c1);
                            if (i20 == i7) {
                                dVar7.f25651B.m1174j(this.f25781i);
                            }
                            dVar3.f25654D.m1183a(dVar7.f25651B, 0);
                            if (i20 == i8 + 1) {
                                dVar3.f25654D.m1174j(this.f25783k);
                            }
                        }
                        if (dVar7 != dVar6) {
                            if (z) {
                                int i23 = Flow.this.f25762d1;
                                if (i23 == 0) {
                                    dVar7.f25653C.m1183a(dVar6.f25653C, 0);
                                } else if (i23 == 1) {
                                    dVar7.f25649A.m1183a(dVar6.f25649A, 0);
                                } else if (i23 == 2) {
                                    dVar7.f25649A.m1183a(dVar6.f25649A, 0);
                                    dVar7.f25653C.m1183a(dVar6.f25653C, 0);
                                }
                            } else {
                                int i24 = Flow.this.f25762d1;
                                if (i24 == 0) {
                                    dVar7.f25649A.m1183a(dVar6.f25649A, 0);
                                } else if (i24 == 1) {
                                    dVar7.f25653C.m1183a(dVar6.f25653C, 0);
                                } else if (i24 == 2) {
                                    if (z3) {
                                        dVar7.f25649A.m1183a(this.f25776d, this.f25780h);
                                        dVar7.f25653C.m1183a(this.f25778f, this.f25782j);
                                    } else {
                                        dVar7.f25649A.m1183a(dVar6.f25649A, 0);
                                        dVar7.f25653C.m1183a(dVar6.f25653C, 0);
                                    }
                                }
                                i20++;
                                dVar3 = dVar7;
                            }
                        }
                        i20++;
                        dVar3 = dVar7;
                    } else {
                        return;
                    }
                }
            }
        }

        /* renamed from: c */
        public int m1135c() {
            if (this.f25773a == 1) {
                return this.f25785m - Flow.this.f25761c1;
            }
            return this.f25785m;
        }

        /* renamed from: d */
        public int m1134d() {
            if (this.f25773a == 0) {
                return this.f25784l - Flow.this.f25760b1;
            }
            return this.f25784l;
        }

        /* renamed from: e */
        public void m1133e(int i) {
            ConstraintWidget.EnumC6848a aVar = ConstraintWidget.EnumC6848a.FIXED;
            ConstraintWidget.EnumC6848a aVar2 = ConstraintWidget.EnumC6848a.MATCH_CONSTRAINT;
            int i2 = this.f25788p;
            if (i2 != 0) {
                int i3 = this.f25787o;
                int i4 = i / i2;
                for (int i5 = 0; i5 < i3; i5++) {
                    int i6 = this.f25786n;
                    int i7 = i6 + i5;
                    Flow fVar = Flow.this;
                    if (i7 >= fVar.f25772n1) {
                        break;
                    }
                    ConstraintWidget dVar = fVar.f25771m1[i6 + i5];
                    if (this.f25773a == 0) {
                        if (dVar != null && dVar.m1158o() == aVar2 && dVar.f25695j == 0) {
                            Flow.this.m1121M(dVar, aVar, i4, dVar.m1154s(), dVar.m1159n());
                        }
                    } else if (dVar != null && dVar.m1154s() == aVar2 && dVar.f25697k == 0) {
                        Flow.this.m1121M(dVar, dVar.m1158o(), dVar.m1153t(), aVar, i4);
                    }
                }
                this.f25784l = 0;
                this.f25785m = 0;
                this.f25774b = null;
                this.f25775c = 0;
                int i8 = this.f25787o;
                for (int i9 = 0; i9 < i8; i9++) {
                    int i10 = this.f25786n + i9;
                    Flow fVar2 = Flow.this;
                    if (i10 < fVar2.f25772n1) {
                        ConstraintWidget dVar2 = fVar2.f25771m1[i10];
                        if (this.f25773a == 0) {
                            int t = dVar2.m1153t();
                            Flow fVar3 = Flow.this;
                            int i11 = fVar3.f25760b1;
                            if (dVar2.f25686e0 == 8) {
                                i11 = 0;
                            }
                            this.f25784l = t + i11 + this.f25784l;
                            int N = fVar3.m1139N(dVar2, this.f25789q);
                            if (this.f25774b == null || this.f25775c < N) {
                                this.f25774b = dVar2;
                                this.f25775c = N;
                                this.f25785m = N;
                            }
                        } else {
                            int O = fVar2.m1138O(dVar2, this.f25789q);
                            int N2 = Flow.this.m1139N(dVar2, this.f25789q);
                            int i12 = Flow.this.f25761c1;
                            if (dVar2.f25686e0 == 8) {
                                i12 = 0;
                            }
                            this.f25785m = N2 + i12 + this.f25785m;
                            if (this.f25774b == null || this.f25775c < O) {
                                this.f25774b = dVar2;
                                this.f25775c = O;
                                this.f25784l = O;
                            }
                        }
                    } else {
                        return;
                    }
                }
            }
        }

        /* renamed from: f */
        public void m1132f(int i, ConstraintAnchor cVar, ConstraintAnchor cVar2, ConstraintAnchor cVar3, ConstraintAnchor cVar4, int i2, int i3, int i4, int i5, int i6) {
            this.f25773a = i;
            this.f25776d = cVar;
            this.f25777e = cVar2;
            this.f25778f = cVar3;
            this.f25779g = cVar4;
            this.f25780h = i2;
            this.f25781i = i3;
            this.f25782j = i4;
            this.f25783k = i5;
            this.f25789q = i6;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x05fe  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0600  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x061a  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x061c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:179:0x0292 -> B:182:0x02af). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:180:0x029d -> B:181:0x02a8). Please submit an issue!!! */
    @Override // tencent.p767y.VirtualLayout
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo1122L(int r34, int r35, int r36, int r37) {
        /*
            Method dump skipped, instructions count: 1568
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p767y.Flow.mo1122L(int, int, int, int):void");
    }

    /* renamed from: N */
    public final int m1139N(ConstraintWidget dVar, int i) {
        if (dVar == null) {
            return 0;
        }
        if (dVar.m1154s() == ConstraintWidget.EnumC6848a.MATCH_CONSTRAINT) {
            int i2 = dVar.f25697k;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (dVar.f25711r * i);
                if (i3 != dVar.m1159n()) {
                    m1121M(dVar, dVar.m1158o(), dVar.m1153t(), ConstraintWidget.EnumC6848a.FIXED, i3);
                }
                return i3;
            } else if (i2 == 1) {
                return dVar.m1159n();
            } else {
                if (i2 == 3) {
                    return (int) ((dVar.m1153t() * dVar.f25666P) + 0.5f);
                }
            }
        }
        return dVar.m1159n();
    }

    /* renamed from: O */
    public final int m1138O(ConstraintWidget dVar, int i) {
        if (dVar == null) {
            return 0;
        }
        if (dVar.m1158o() == ConstraintWidget.EnumC6848a.MATCH_CONSTRAINT) {
            int i2 = dVar.f25695j;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (dVar.f25705o * i);
                if (i3 != dVar.m1153t()) {
                    m1121M(dVar, ConstraintWidget.EnumC6848a.FIXED, i3, dVar.m1154s(), dVar.m1159n());
                }
                return i3;
            } else if (i2 == 1) {
                return dVar.m1153t();
            } else {
                if (i2 == 3) {
                    return (int) ((dVar.m1159n() * dVar.f25666P) + 0.5f);
                }
            }
        }
        return dVar.m1153t();
    }

    @Override // tencent.p767y.ConstraintWidget
    /* renamed from: d */
    public void mo1129d(LinearSystem dVar) {
        ConstraintWidget dVar2;
        super.mo1129d(dVar);
        ConstraintWidget dVar3 = this.f25663M;
        boolean z = dVar3 != null ? ((ConstraintWidgetContainer) dVar3).f25737G0 : false;
        int i = this.f25764f1;
        if (i != 0) {
            if (i == 1) {
                int size = this.f25767i1.size();
                int i2 = 0;
                while (i2 < size) {
                    this.f25767i1.get(i2).m1136b(z, i2, i2 == size + (-1));
                    i2++;
                }
            } else if (!(i != 2 || this.f25770l1 == null || this.f25769k1 == null || this.f25768j1 == null)) {
                for (int i3 = 0; i3 < this.f25772n1; i3++) {
                    this.f25771m1[i3].m1173A();
                }
                int[] iArr = this.f25770l1;
                int i4 = iArr[0];
                int i5 = iArr[1];
                ConstraintWidget dVar4 = null;
                for (int i6 = 0; i6 < i4; i6++) {
                    ConstraintWidget dVar5 = this.f25769k1[z ? (i4 - i6) - 1 : i6];
                    if (!(dVar5 == null || dVar5.f25686e0 == 8)) {
                        if (i6 == 0) {
                            dVar5.m1163h(dVar5.f25649A, this.f25649A, this.f25802I0);
                            dVar5.f25716t0 = this.f25748P0;
                            dVar5.f25678a0 = this.f25754V0;
                        }
                        if (i6 == i4 - 1) {
                            dVar5.m1163h(dVar5.f25653C, this.f25653C, this.f25803J0);
                        }
                        if (i6 > 0) {
                            dVar5.m1163h(dVar5.f25649A, dVar4.f25653C, this.f25760b1);
                            dVar4.m1163h(dVar4.f25653C, dVar5.f25649A, 0);
                        }
                        dVar4 = dVar5;
                    }
                }
                for (int i7 = 0; i7 < i5; i7++) {
                    ConstraintWidget dVar6 = this.f25768j1[i7];
                    if (!(dVar6 == null || dVar6.f25686e0 == 8)) {
                        if (i7 == 0) {
                            dVar6.m1163h(dVar6.f25651B, this.f25651B, this.f25798E0);
                            dVar6.f25718u0 = this.f25749Q0;
                            dVar6.f25680b0 = this.f25755W0;
                        }
                        if (i7 == i5 - 1) {
                            dVar6.m1163h(dVar6.f25654D, this.f25654D, this.f25799F0);
                        }
                        if (i7 > 0) {
                            dVar6.m1163h(dVar6.f25651B, dVar4.f25654D, this.f25761c1);
                            dVar4.m1163h(dVar4.f25654D, dVar6.f25651B, 0);
                        }
                        dVar4 = dVar6;
                    }
                }
                for (int i8 = 0; i8 < i4; i8++) {
                    for (int i9 = 0; i9 < i5; i9++) {
                        int i10 = (i9 * i4) + i8;
                        if (this.f25766h1 == 1) {
                            i10 = (i8 * i5) + i9;
                        }
                        ConstraintWidget[] dVarArr = this.f25771m1;
                        if (!(i10 >= dVarArr.length || (dVar2 = dVarArr[i10]) == null || dVar2.f25686e0 == 8)) {
                            ConstraintWidget dVar7 = this.f25769k1[i8];
                            ConstraintWidget dVar8 = this.f25768j1[i9];
                            if (dVar2 != dVar7) {
                                dVar2.m1163h(dVar2.f25649A, dVar7.f25649A, 0);
                                dVar2.m1163h(dVar2.f25653C, dVar7.f25653C, 0);
                            }
                            if (dVar2 != dVar8) {
                                dVar2.m1163h(dVar2.f25651B, dVar8.f25651B, 0);
                                dVar2.m1163h(dVar2.f25654D, dVar8.f25654D, 0);
                            }
                        }
                    }
                }
            }
        } else if (this.f25767i1.size() > 0) {
            this.f25767i1.get(0).m1136b(z, 0, true);
        }
        this.f25804K0 = false;
    }

    @Override // tencent.p767y.HelperWidget, tencent.p767y.ConstraintWidget
    /* renamed from: i */
    public void mo1124i(ConstraintWidget dVar, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        super.mo1124i(dVar, hashMap);
        Flow fVar = (Flow) dVar;
        this.f25748P0 = fVar.f25748P0;
        this.f25749Q0 = fVar.f25749Q0;
        this.f25750R0 = fVar.f25750R0;
        this.f25751S0 = fVar.f25751S0;
        this.f25752T0 = fVar.f25752T0;
        this.f25753U0 = fVar.f25753U0;
        this.f25754V0 = fVar.f25754V0;
        this.f25755W0 = fVar.f25755W0;
        this.f25756X0 = fVar.f25756X0;
        this.f25757Y0 = fVar.f25757Y0;
        this.f25758Z0 = fVar.f25758Z0;
        this.f25759a1 = fVar.f25759a1;
        this.f25760b1 = fVar.f25760b1;
        this.f25761c1 = fVar.f25761c1;
        this.f25762d1 = fVar.f25762d1;
        this.f25763e1 = fVar.f25763e1;
        this.f25764f1 = fVar.f25764f1;
        this.f25765g1 = fVar.f25765g1;
        this.f25766h1 = fVar.f25766h1;
    }
}
