package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes.dex */
public class LinearSystem {

    /* renamed from: a */
    public static int f2091a = 1000;

    /* renamed from: b */
    public static Metrics f2092b = null;

    /* renamed from: c */
    public static boolean f2093c = true;

    /* renamed from: d */
    public static long f2094d;

    /* renamed from: e */
    public static long f2095e;

    /* renamed from: j */
    public int f2100j;

    /* renamed from: k */
    public ArrayRow[] f2101k;

    /* renamed from: n */
    public boolean[] f2104n;

    /* renamed from: q */
    public int f2107q;

    /* renamed from: u */
    public Row f2111u;

    /* renamed from: f */
    public int f2096f = 0;

    /* renamed from: g */
    public HashMap<String, SolverVariable> f2097g = null;

    /* renamed from: i */
    public int f2099i = 32;

    /* renamed from: l */
    public boolean f2102l = false;

    /* renamed from: m */
    public boolean f2103m = false;

    /* renamed from: o */
    public int f2105o = 1;

    /* renamed from: p */
    public int f2106p = 0;

    /* renamed from: s */
    public SolverVariable[] f2109s = new SolverVariable[f2091a];

    /* renamed from: t */
    public int f2110t = 0;

    /* renamed from: r */
    public final Cache f2108r = new Cache();

    /* renamed from: h */
    public Row f2098h = new PriorityGoalRow(this.f2108r);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface Row {
        /* renamed from: a */
        SolverVariable mo40885a(LinearSystem linearSystem, boolean[] zArr);

        /* renamed from: a */
        void mo40890a(Row row);

        /* renamed from: a */
        void mo40883a(SolverVariable solverVariable);

        void clear();

        SolverVariable getKey();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class ValuesRow extends ArrayRow {
        public ValuesRow(Cache cache) {
            this.f2085e = new SolverVariableValues(this, cache);
        }
    }

    public LinearSystem() {
        int i = this.f2099i;
        this.f2100j = i;
        this.f2101k = null;
        this.f2104n = new boolean[i];
        this.f2107q = i;
        this.f2101k = new ArrayRow[i];
        m40892i();
        if (f2093c) {
            this.f2111u = new ValuesRow(this.f2108r);
        } else {
            this.f2111u = new ArrayRow(this.f2108r);
        }
    }

    /* renamed from: f */
    public static Metrics m40895f() {
        return f2092b;
    }

    /* renamed from: a */
    public SolverVariable m40906a(Object obj) {
        SolverVariable solverVariable = null;
        if (obj == null) {
            return null;
        }
        if (this.f2105o + 1 >= this.f2100j) {
            m40894g();
        }
        if (obj instanceof ConstraintAnchor) {
            ConstraintAnchor constraintAnchor = (ConstraintAnchor) obj;
            solverVariable = constraintAnchor.m40827d();
            if (solverVariable == null) {
                constraintAnchor.m40833a(this.f2108r);
                solverVariable = constraintAnchor.m40827d();
            }
            int i = solverVariable.f2155d;
            if (i == -1 || i > this.f2096f || this.f2108r.f2090d[i] == null) {
                if (solverVariable.f2155d != -1) {
                    solverVariable.m40870b();
                }
                this.f2096f++;
                this.f2105o++;
                int i2 = this.f2096f;
                solverVariable.f2155d = i2;
                solverVariable.f2162k = SolverVariable.Type.UNRESTRICTED;
                this.f2108r.f2090d[i2] = solverVariable;
            }
        }
        return solverVariable;
    }

    /* renamed from: b */
    public SolverVariable m40905b() {
        Metrics metrics = f2092b;
        if (metrics != null) {
            metrics.f2129n++;
        }
        if (this.f2105o + 1 >= this.f2100j) {
            m40894g();
        }
        SolverVariable a = m40913a(SolverVariable.Type.SLACK, (String) null);
        this.f2096f++;
        this.f2105o++;
        int i = this.f2096f;
        a.f2155d = i;
        this.f2108r.f2090d[i] = a;
        return a;
    }

    /* renamed from: c */
    public ArrayRow m40899c() {
        ArrayRow arrayRow;
        if (f2093c) {
            arrayRow = this.f2108r.f2087a.mo40889a();
            if (arrayRow == null) {
                arrayRow = new ValuesRow(this.f2108r);
                f2095e++;
            } else {
                arrayRow.m40923d();
            }
        } else {
            arrayRow = this.f2108r.f2088b.mo40889a();
            if (arrayRow == null) {
                arrayRow = new ArrayRow(this.f2108r);
                f2094d++;
            } else {
                arrayRow.m40923d();
            }
        }
        SolverVariable.m40874a();
        return arrayRow;
    }

    /* renamed from: d */
    public SolverVariable m40897d() {
        Metrics metrics = f2092b;
        if (metrics != null) {
            metrics.f2128m++;
        }
        if (this.f2105o + 1 >= this.f2100j) {
            m40894g();
        }
        SolverVariable a = m40913a(SolverVariable.Type.SLACK, (String) null);
        this.f2096f++;
        this.f2105o++;
        int i = this.f2096f;
        a.f2155d = i;
        this.f2108r.f2090d[i] = a;
        return a;
    }

    /* renamed from: e */
    public Cache m40896e() {
        return this.f2108r;
    }

    /* renamed from: g */
    public final void m40894g() {
        this.f2099i *= 2;
        this.f2101k = (ArrayRow[]) Arrays.copyOf(this.f2101k, this.f2099i);
        Cache cache = this.f2108r;
        cache.f2090d = (SolverVariable[]) Arrays.copyOf(cache.f2090d, this.f2099i);
        int i = this.f2099i;
        this.f2104n = new boolean[i];
        this.f2100j = i;
        this.f2107q = i;
        Metrics metrics = f2092b;
        if (metrics != null) {
            metrics.f2119d++;
            metrics.f2130o = Math.max(metrics.f2130o, i);
            Metrics metrics2 = f2092b;
            metrics2.f2140y = metrics2.f2130o;
        }
    }

    /* renamed from: h */
    public void m40893h() throws Exception {
        Metrics metrics = f2092b;
        if (metrics != null) {
            metrics.f2120e++;
        }
        if (this.f2102l || this.f2103m) {
            Metrics metrics2 = f2092b;
            if (metrics2 != null) {
                metrics2.f2132q++;
            }
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= this.f2106p) {
                    z = true;
                    break;
                } else if (!this.f2101k[i].f2086f) {
                    break;
                } else {
                    i++;
                }
            }
            if (!z) {
                m40903b(this.f2098h);
                return;
            }
            Metrics metrics3 = f2092b;
            if (metrics3 != null) {
                metrics3.f2131p++;
            }
            m40920a();
            return;
        }
        m40903b(this.f2098h);
    }

    /* renamed from: i */
    public final void m40892i() {
        int i = 0;
        if (f2093c) {
            while (true) {
                ArrayRow[] arrayRowArr = this.f2101k;
                if (i < arrayRowArr.length) {
                    ArrayRow arrayRow = arrayRowArr[i];
                    if (arrayRow != null) {
                        this.f2108r.f2087a.mo40888a(arrayRow);
                    }
                    this.f2101k[i] = null;
                    i++;
                } else {
                    return;
                }
            }
        } else {
            while (true) {
                ArrayRow[] arrayRowArr2 = this.f2101k;
                if (i < arrayRowArr2.length) {
                    ArrayRow arrayRow2 = arrayRowArr2[i];
                    if (arrayRow2 != null) {
                        this.f2108r.f2088b.mo40888a(arrayRow2);
                    }
                    this.f2101k[i] = null;
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: j */
    public void m40891j() {
        Cache cache;
        int i = 0;
        while (true) {
            cache = this.f2108r;
            SolverVariable[] solverVariableArr = cache.f2090d;
            if (i >= solverVariableArr.length) {
                break;
            }
            SolverVariable solverVariable = solverVariableArr[i];
            if (solverVariable != null) {
                solverVariable.m40870b();
            }
            i++;
        }
        cache.f2089c.mo40887a(this.f2109s, this.f2110t);
        this.f2110t = 0;
        Arrays.fill(this.f2108r.f2090d, (Object) null);
        HashMap<String, SolverVariable> hashMap = this.f2097g;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.f2096f = 0;
        this.f2098h.clear();
        this.f2105o = 1;
        for (int i2 = 0; i2 < this.f2106p; i2++) {
            this.f2101k[i2].f2083c = false;
        }
        m40892i();
        this.f2106p = 0;
        if (f2093c) {
            this.f2111u = new ValuesRow(this.f2108r);
        } else {
            this.f2111u = new ArrayRow(this.f2108r);
        }
    }

    /* renamed from: b */
    public int m40900b(Object obj) {
        SolverVariable d = ((ConstraintAnchor) obj).m40827d();
        if (d != null) {
            return (int) (d.f2158g + 0.5f);
        }
        return 0;
    }

    /* renamed from: c */
    public void m40898c(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        ArrayRow c = m40899c();
        SolverVariable d = m40897d();
        d.f2157f = 0;
        c.m40929b(solverVariable, solverVariable2, d, i);
        if (i2 != 8) {
            m40917a(c, (int) (c.f2085e.mo40862a(d) * (-1.0f)), i2);
        }
        m40918a(c);
    }

    /* renamed from: b */
    public void m40903b(Row row) throws Exception {
        Metrics metrics = f2092b;
        if (metrics != null) {
            metrics.f2135t++;
            metrics.f2136u = Math.max(metrics.f2136u, this.f2105o);
            Metrics metrics2 = f2092b;
            metrics2.f2137v = Math.max(metrics2.f2137v, this.f2106p);
        }
        m40916a(row);
        m40915a(row, false);
        m40920a();
    }

    /* renamed from: a */
    public void m40917a(ArrayRow arrayRow, int i, int i2) {
        arrayRow.m40941a(m40919a(i2, (String) null), i);
    }

    /* renamed from: a */
    public SolverVariable m40919a(int i, String str) {
        Metrics metrics = f2092b;
        if (metrics != null) {
            metrics.f2127l++;
        }
        if (this.f2105o + 1 >= this.f2100j) {
            m40894g();
        }
        SolverVariable a = m40913a(SolverVariable.Type.ERROR, str);
        this.f2096f++;
        this.f2105o++;
        int i2 = this.f2096f;
        a.f2155d = i2;
        a.f2157f = i;
        this.f2108r.f2090d[i2] = a;
        this.f2098h.mo40883a(a);
        return a;
    }

    /* renamed from: b */
    public final void m40904b(ArrayRow arrayRow) {
        if (f2093c) {
            ArrayRow[] arrayRowArr = this.f2101k;
            int i = this.f2106p;
            if (arrayRowArr[i] != null) {
                this.f2108r.f2087a.mo40888a(arrayRowArr[i]);
            }
        } else {
            ArrayRow[] arrayRowArr2 = this.f2101k;
            int i2 = this.f2106p;
            if (arrayRowArr2[i2] != null) {
                this.f2108r.f2088b.mo40888a(arrayRowArr2[i2]);
            }
        }
        ArrayRow[] arrayRowArr3 = this.f2101k;
        int i3 = this.f2106p;
        arrayRowArr3[i3] = arrayRow;
        SolverVariable solverVariable = arrayRow.f2081a;
        solverVariable.f2156e = i3;
        this.f2106p = i3 + 1;
        solverVariable.m40868c(arrayRow);
    }

    /* renamed from: a */
    public final SolverVariable m40913a(SolverVariable.Type type, String str) {
        SolverVariable a = this.f2108r.f2089c.mo40889a();
        if (a == null) {
            a = new SolverVariable(type, str);
            a.m40871a(type, str);
        } else {
            a.m40870b();
            a.m40871a(type, str);
        }
        int i = this.f2110t;
        int i2 = f2091a;
        if (i >= i2) {
            f2091a = i2 * 2;
            this.f2109s = (SolverVariable[]) Arrays.copyOf(this.f2109s, f2091a);
        }
        SolverVariable[] solverVariableArr = this.f2109s;
        int i3 = this.f2110t;
        this.f2110t = i3 + 1;
        solverVariableArr[i3] = a;
        return a;
    }

    /* renamed from: b */
    public void m40902b(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        ArrayRow c = m40899c();
        SolverVariable d = m40897d();
        d.f2157f = 0;
        c.m40936a(solverVariable, solverVariable2, d, i);
        if (i2 != 8) {
            m40917a(c, (int) (c.f2085e.mo40862a(d) * (-1.0f)), i2);
        }
        m40918a(c);
    }

    /* renamed from: b */
    public void m40901b(SolverVariable solverVariable, SolverVariable solverVariable2, int i, boolean z) {
        ArrayRow c = m40899c();
        SolverVariable d = m40897d();
        d.f2157f = 0;
        c.m40929b(solverVariable, solverVariable2, d, i);
        m40918a(c);
    }

    /* renamed from: a */
    public void m40918a(ArrayRow arrayRow) {
        SolverVariable c;
        if (arrayRow != null) {
            Metrics metrics = f2092b;
            if (metrics != null) {
                metrics.f2121f++;
                if (arrayRow.f2086f) {
                    metrics.f2122g++;
                }
            }
            if (this.f2106p + 1 >= this.f2107q || this.f2105o + 1 >= this.f2100j) {
                m40894g();
            }
            boolean z = false;
            if (!arrayRow.f2086f) {
                arrayRow.m40926c(this);
                if (!arrayRow.m40927c()) {
                    arrayRow.m40946a();
                    if (arrayRow.m40944a(this)) {
                        SolverVariable b = m40905b();
                        arrayRow.f2081a = b;
                        m40904b(arrayRow);
                        this.f2111u.mo40890a(arrayRow);
                        m40915a(this.f2111u, true);
                        if (b.f2156e == -1) {
                            if (arrayRow.f2081a == b && (c = arrayRow.m40925c(b)) != null) {
                                Metrics metrics2 = f2092b;
                                if (metrics2 != null) {
                                    metrics2.f2125j++;
                                }
                                arrayRow.m40922d(c);
                            }
                            if (!arrayRow.f2086f) {
                                arrayRow.f2081a.m40868c(arrayRow);
                            }
                            this.f2106p--;
                        }
                        z = true;
                    }
                    if (!arrayRow.m40933b()) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (!z) {
                m40904b(arrayRow);
            }
        }
    }

    /* renamed from: a */
    public final int m40915a(Row row, boolean z) {
        Metrics metrics = f2092b;
        if (metrics != null) {
            metrics.f2123h++;
        }
        for (int i = 0; i < this.f2105o; i++) {
            this.f2104n[i] = false;
        }
        boolean z2 = false;
        int i2 = 0;
        while (!z2) {
            Metrics metrics2 = f2092b;
            if (metrics2 != null) {
                metrics2.f2124i++;
            }
            i2++;
            if (i2 >= this.f2105o * 2) {
                return i2;
            }
            if (row.getKey() != null) {
                this.f2104n[row.getKey().f2155d] = true;
            }
            SolverVariable a = row.mo40885a(this, this.f2104n);
            if (a != null) {
                boolean[] zArr = this.f2104n;
                int i3 = a.f2155d;
                if (zArr[i3]) {
                    return i2;
                }
                zArr[i3] = true;
            }
            if (a != null) {
                int i4 = -1;
                float f = Float.MAX_VALUE;
                for (int i5 = 0; i5 < this.f2106p; i5++) {
                    ArrayRow arrayRow = this.f2101k[i5];
                    if (arrayRow.f2081a.f2162k != SolverVariable.Type.UNRESTRICTED && !arrayRow.f2086f && arrayRow.m40931b(a)) {
                        float a2 = arrayRow.f2085e.mo40862a(a);
                        if (a2 < 0.0f) {
                            float f2 = (-arrayRow.f2082b) / a2;
                            if (f2 < f) {
                                i4 = i5;
                                f = f2;
                            }
                        }
                    }
                }
                if (i4 > -1) {
                    ArrayRow arrayRow2 = this.f2101k[i4];
                    arrayRow2.f2081a.f2156e = -1;
                    Metrics metrics3 = f2092b;
                    if (metrics3 != null) {
                        metrics3.f2125j++;
                    }
                    arrayRow2.m40922d(a);
                    SolverVariable solverVariable = arrayRow2.f2081a;
                    solverVariable.f2156e = i4;
                    solverVariable.m40868c(arrayRow2);
                }
            } else {
                z2 = true;
            }
        }
        return i2;
    }

    /* renamed from: a */
    public final int m40916a(Row row) throws Exception {
        float f;
        boolean z;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= this.f2106p) {
                z = false;
                break;
            }
            ArrayRow[] arrayRowArr = this.f2101k;
            if (arrayRowArr[i].f2081a.f2162k != SolverVariable.Type.UNRESTRICTED && arrayRowArr[i].f2082b < 0.0f) {
                z = true;
                break;
            }
            i++;
        }
        if (!z) {
            return 0;
        }
        boolean z2 = false;
        int i2 = 0;
        while (!z2) {
            Metrics metrics = f2092b;
            if (metrics != null) {
                metrics.f2126k++;
            }
            i2++;
            int i3 = 0;
            int i4 = -1;
            int i5 = -1;
            float f2 = Float.MAX_VALUE;
            int i6 = 0;
            while (i3 < this.f2106p) {
                ArrayRow arrayRow = this.f2101k[i3];
                if (arrayRow.f2081a.f2162k != SolverVariable.Type.UNRESTRICTED && !arrayRow.f2086f && arrayRow.f2082b < f) {
                    int i7 = 1;
                    while (i7 < this.f2105o) {
                        SolverVariable solverVariable = this.f2108r.f2090d[i7];
                        float a = arrayRow.f2085e.mo40862a(solverVariable);
                        if (a > f) {
                            int i8 = i6;
                            float f3 = f2;
                            int i9 = i5;
                            int i10 = i4;
                            for (int i11 = 0; i11 < 9; i11++) {
                                float f4 = solverVariable.f2160i[i11] / a;
                                if ((f4 < f3 && i11 == i8) || i11 > i8) {
                                    i9 = i7;
                                    i10 = i3;
                                    f3 = f4;
                                    i8 = i11;
                                }
                            }
                            i4 = i10;
                            i5 = i9;
                            f2 = f3;
                            i6 = i8;
                        }
                        i7++;
                        f = 0.0f;
                    }
                }
                i3++;
                f = 0.0f;
            }
            if (i4 != -1) {
                ArrayRow arrayRow2 = this.f2101k[i4];
                arrayRow2.f2081a.f2156e = -1;
                Metrics metrics2 = f2092b;
                if (metrics2 != null) {
                    metrics2.f2125j++;
                }
                arrayRow2.m40922d(this.f2108r.f2090d[i5]);
                SolverVariable solverVariable2 = arrayRow2.f2081a;
                solverVariable2.f2156e = i4;
                solverVariable2.m40868c(arrayRow2);
            } else {
                z2 = true;
            }
            if (i2 > this.f2105o / 2) {
                z2 = true;
            }
            f = 0.0f;
        }
        return i2;
    }

    /* renamed from: a */
    public final void m40920a() {
        for (int i = 0; i < this.f2106p; i++) {
            ArrayRow arrayRow = this.f2101k[i];
            arrayRow.f2081a.f2158g = arrayRow.f2082b;
        }
    }

    /* renamed from: a */
    public void m40909a(SolverVariable solverVariable, SolverVariable solverVariable2, int i, boolean z) {
        ArrayRow c = m40899c();
        SolverVariable d = m40897d();
        d.f2157f = 0;
        c.m40936a(solverVariable, solverVariable2, d, i);
        m40918a(c);
    }

    /* renamed from: a */
    public void m40911a(SolverVariable solverVariable, SolverVariable solverVariable2, int i, float f, SolverVariable solverVariable3, SolverVariable solverVariable4, int i2, int i3) {
        ArrayRow c = m40899c();
        c.m40937a(solverVariable, solverVariable2, i, f, solverVariable3, solverVariable4, i2);
        if (i3 != 8) {
            c.m40943a(this, i3);
        }
        m40918a(c);
    }

    /* renamed from: a */
    public void m40908a(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f, int i) {
        ArrayRow c = m40899c();
        c.m40935a(solverVariable, solverVariable2, solverVariable3, solverVariable4, f);
        if (i != 8) {
            c.m40943a(this, i);
        }
        m40918a(c);
    }

    /* renamed from: a */
    public ArrayRow m40910a(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        if (i2 == 8 && solverVariable2.f2159h && solverVariable.f2156e == -1) {
            solverVariable.m40872a(this, solverVariable2.f2158g + i);
            return null;
        }
        ArrayRow c = m40899c();
        c.m40938a(solverVariable, solverVariable2, i);
        if (i2 != 8) {
            c.m40943a(this, i2);
        }
        m40918a(c);
        return c;
    }

    /* renamed from: a */
    public void m40912a(SolverVariable solverVariable, int i) {
        int i2 = solverVariable.f2156e;
        if (i2 == -1) {
            solverVariable.m40872a(this, i);
        } else if (i2 != -1) {
            ArrayRow arrayRow = this.f2101k[i2];
            if (arrayRow.f2086f) {
                arrayRow.f2082b = i;
            } else if (arrayRow.f2085e.mo40857b() == 0) {
                arrayRow.f2086f = true;
                arrayRow.f2082b = i;
            } else {
                ArrayRow c = m40899c();
                c.m40924c(solverVariable, i);
                m40918a(c);
            }
        } else {
            ArrayRow c2 = m40899c();
            c2.m40930b(solverVariable, i);
            m40918a(c2);
        }
    }

    /* renamed from: a */
    public static ArrayRow m40914a(LinearSystem linearSystem, SolverVariable solverVariable, SolverVariable solverVariable2, float f) {
        return linearSystem.m40899c().m40939a(solverVariable, solverVariable2, f);
    }

    /* renamed from: a */
    public void m40907a(ConstraintWidget constraintWidget, ConstraintWidget constraintWidget2, float f, int i) {
        SolverVariable a = m40906a(constraintWidget.mo40659a(ConstraintAnchor.Type.LEFT));
        SolverVariable a2 = m40906a(constraintWidget.mo40659a(ConstraintAnchor.Type.TOP));
        SolverVariable a3 = m40906a(constraintWidget.mo40659a(ConstraintAnchor.Type.RIGHT));
        SolverVariable a4 = m40906a(constraintWidget.mo40659a(ConstraintAnchor.Type.BOTTOM));
        SolverVariable a5 = m40906a(constraintWidget2.mo40659a(ConstraintAnchor.Type.LEFT));
        SolverVariable a6 = m40906a(constraintWidget2.mo40659a(ConstraintAnchor.Type.TOP));
        SolverVariable a7 = m40906a(constraintWidget2.mo40659a(ConstraintAnchor.Type.RIGHT));
        SolverVariable a8 = m40906a(constraintWidget2.mo40659a(ConstraintAnchor.Type.BOTTOM));
        ArrayRow c = m40899c();
        double d = f;
        double d2 = i;
        c.m40928b(a2, a4, a6, a8, (float) (Math.sin(d) * d2));
        m40918a(c);
        ArrayRow c2 = m40899c();
        c2.m40928b(a, a3, a5, a7, (float) (Math.cos(d) * d2));
        m40918a(c2);
    }
}
