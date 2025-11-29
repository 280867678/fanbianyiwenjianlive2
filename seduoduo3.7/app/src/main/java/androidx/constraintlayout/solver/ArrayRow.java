package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.SolverVariable;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class ArrayRow implements LinearSystem.Row {

    /* renamed from: e */
    public ArrayRowVariables f2085e;

    /* renamed from: a */
    public SolverVariable f2081a = null;

    /* renamed from: b */
    public float f2082b = 0.0f;

    /* renamed from: c */
    public boolean f2083c = false;

    /* renamed from: d */
    public ArrayList<SolverVariable> f2084d = new ArrayList<>();

    /* renamed from: f */
    public boolean f2086f = false;

    /* loaded from: classes.dex */
    public interface ArrayRowVariables {
        /* renamed from: a */
        float mo40863a(ArrayRow arrayRow, boolean z);

        /* renamed from: a */
        float mo40862a(SolverVariable solverVariable);

        /* renamed from: a */
        float mo40858a(SolverVariable solverVariable, boolean z);

        /* renamed from: a */
        SolverVariable mo40865a(int i);

        /* renamed from: a */
        void mo40866a(float f);

        /* renamed from: a */
        void mo40861a(SolverVariable solverVariable, float f);

        /* renamed from: a */
        void mo40860a(SolverVariable solverVariable, float f, boolean z);

        /* renamed from: b */
        float mo40856b(int i);

        /* renamed from: b */
        int mo40857b();

        /* renamed from: b */
        boolean mo40854b(SolverVariable solverVariable);

        /* renamed from: c */
        void mo40853c();

        void clear();
    }

    public ArrayRow() {
    }

    /* renamed from: a */
    public ArrayRow m40938a(SolverVariable solverVariable, SolverVariable solverVariable2, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f2082b = i;
        }
        if (!z) {
            this.f2085e.mo40861a(solverVariable, -1.0f);
            this.f2085e.mo40861a(solverVariable2, 1.0f);
        } else {
            this.f2085e.mo40861a(solverVariable, 1.0f);
            this.f2085e.mo40861a(solverVariable2, -1.0f);
        }
        return this;
    }

    /* renamed from: b */
    public boolean m40933b() {
        SolverVariable solverVariable = this.f2081a;
        return solverVariable != null && (solverVariable.f2162k == SolverVariable.Type.UNRESTRICTED || this.f2082b >= 0.0f);
    }

    /* renamed from: c */
    public ArrayRow m40924c(SolverVariable solverVariable, int i) {
        if (i < 0) {
            this.f2082b = i * (-1);
            this.f2085e.mo40861a(solverVariable, 1.0f);
        } else {
            this.f2082b = i;
            this.f2085e.mo40861a(solverVariable, -1.0f);
        }
        return this;
    }

    @Override // androidx.constraintlayout.solver.LinearSystem.Row
    public void clear() {
        this.f2085e.clear();
        this.f2081a = null;
        this.f2082b = 0.0f;
    }

    /* renamed from: d */
    public void m40923d() {
        this.f2081a = null;
        this.f2085e.clear();
        this.f2082b = 0.0f;
        this.f2086f = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d0  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String m40921e() {
        /*
            Method dump skipped, instructions count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.ArrayRow.m40921e():java.lang.String");
    }

    @Override // androidx.constraintlayout.solver.LinearSystem.Row
    public SolverVariable getKey() {
        return this.f2081a;
    }

    public String toString() {
        return m40921e();
    }

    /* renamed from: b */
    public boolean m40931b(SolverVariable solverVariable) {
        return this.f2085e.mo40854b(solverVariable);
    }

    /* renamed from: b */
    public ArrayRow m40930b(SolverVariable solverVariable, int i) {
        this.f2081a = solverVariable;
        float f = i;
        solverVariable.f2158g = f;
        this.f2082b = f;
        this.f2086f = true;
        return this;
    }

    /* renamed from: c */
    public boolean m40927c() {
        return this.f2081a == null && this.f2082b == 0.0f && this.f2085e.mo40857b() == 0;
    }

    /* renamed from: d */
    public void m40922d(SolverVariable solverVariable) {
        SolverVariable solverVariable2 = this.f2081a;
        if (solverVariable2 != null) {
            this.f2085e.mo40861a(solverVariable2, -1.0f);
            this.f2081a = null;
        }
        float a = this.f2085e.mo40858a(solverVariable, true) * (-1.0f);
        this.f2081a = solverVariable;
        if (a != 1.0f) {
            this.f2082b /= a;
            this.f2085e.mo40866a(a);
        }
    }

    /* renamed from: a */
    public ArrayRow m40941a(SolverVariable solverVariable, int i) {
        this.f2085e.mo40861a(solverVariable, i);
        return this;
    }

    /* renamed from: c */
    public SolverVariable m40925c(SolverVariable solverVariable) {
        return m40934a((boolean[]) null, solverVariable);
    }

    public ArrayRow(Cache cache) {
        this.f2085e = new ArrayLinkedVariables(this, cache);
    }

    /* renamed from: a */
    public ArrayRow m40936a(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f2082b = i;
        }
        if (!z) {
            this.f2085e.mo40861a(solverVariable, -1.0f);
            this.f2085e.mo40861a(solverVariable2, 1.0f);
            this.f2085e.mo40861a(solverVariable3, 1.0f);
        } else {
            this.f2085e.mo40861a(solverVariable, 1.0f);
            this.f2085e.mo40861a(solverVariable2, -1.0f);
            this.f2085e.mo40861a(solverVariable3, -1.0f);
        }
        return this;
    }

    /* renamed from: b */
    public ArrayRow m40929b(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f2082b = i;
        }
        if (!z) {
            this.f2085e.mo40861a(solverVariable, -1.0f);
            this.f2085e.mo40861a(solverVariable2, 1.0f);
            this.f2085e.mo40861a(solverVariable3, -1.0f);
        } else {
            this.f2085e.mo40861a(solverVariable, 1.0f);
            this.f2085e.mo40861a(solverVariable2, -1.0f);
            this.f2085e.mo40861a(solverVariable3, 1.0f);
        }
        return this;
    }

    /* renamed from: c */
    public void m40926c(LinearSystem linearSystem) {
        if (linearSystem.f2101k.length != 0) {
            boolean z = false;
            while (!z) {
                int b = this.f2085e.mo40857b();
                for (int i = 0; i < b; i++) {
                    SolverVariable a = this.f2085e.mo40865a(i);
                    if (a.f2156e != -1 || a.f2159h) {
                        this.f2084d.add(a);
                    }
                }
                if (this.f2084d.size() > 0) {
                    Iterator<SolverVariable> it = this.f2084d.iterator();
                    while (it.hasNext()) {
                        SolverVariable next = it.next();
                        if (next.f2159h) {
                            m40942a(linearSystem, next, true);
                        } else {
                            mo40886a(linearSystem.f2101k[next.f2156e], true);
                        }
                    }
                    this.f2084d.clear();
                } else {
                    z = true;
                }
            }
        }
    }

    /* renamed from: a */
    public ArrayRow m40945a(float f, float f2, float f3, SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4) {
        this.f2082b = 0.0f;
        if (f2 == 0.0f || f == f3) {
            this.f2085e.mo40861a(solverVariable, 1.0f);
            this.f2085e.mo40861a(solverVariable2, -1.0f);
            this.f2085e.mo40861a(solverVariable4, 1.0f);
            this.f2085e.mo40861a(solverVariable3, -1.0f);
        } else if (f == 0.0f) {
            this.f2085e.mo40861a(solverVariable, 1.0f);
            this.f2085e.mo40861a(solverVariable2, -1.0f);
        } else if (f3 == 0.0f) {
            this.f2085e.mo40861a(solverVariable3, 1.0f);
            this.f2085e.mo40861a(solverVariable4, -1.0f);
        } else {
            float f4 = (f / f2) / (f3 / f2);
            this.f2085e.mo40861a(solverVariable, 1.0f);
            this.f2085e.mo40861a(solverVariable2, -1.0f);
            this.f2085e.mo40861a(solverVariable4, f4);
            this.f2085e.mo40861a(solverVariable3, -f4);
        }
        return this;
    }

    /* renamed from: b */
    public ArrayRow m40928b(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f) {
        this.f2085e.mo40861a(solverVariable3, 0.5f);
        this.f2085e.mo40861a(solverVariable4, 0.5f);
        this.f2085e.mo40861a(solverVariable, -0.5f);
        this.f2085e.mo40861a(solverVariable2, -0.5f);
        this.f2082b = -f;
        return this;
    }

    /* renamed from: b */
    public SolverVariable m40932b(LinearSystem linearSystem) {
        boolean a;
        boolean a2;
        int b = this.f2085e.mo40857b();
        SolverVariable solverVariable = null;
        SolverVariable solverVariable2 = null;
        float f = 0.0f;
        boolean z = false;
        float f2 = 0.0f;
        boolean z2 = false;
        for (int i = 0; i < b; i++) {
            float b2 = this.f2085e.mo40856b(i);
            SolverVariable a3 = this.f2085e.mo40865a(i);
            if (a3.f2162k == SolverVariable.Type.UNRESTRICTED) {
                if (solverVariable == null) {
                    a2 = m40940a(a3, linearSystem);
                } else if (f > b2) {
                    a2 = m40940a(a3, linearSystem);
                } else if (!z && m40940a(a3, linearSystem)) {
                    f = b2;
                    solverVariable = a3;
                    z = true;
                }
                z = a2;
                f = b2;
                solverVariable = a3;
            } else if (solverVariable == null && b2 < 0.0f) {
                if (solverVariable2 == null) {
                    a = m40940a(a3, linearSystem);
                } else if (f2 > b2) {
                    a = m40940a(a3, linearSystem);
                } else if (!z2 && m40940a(a3, linearSystem)) {
                    f2 = b2;
                    solverVariable2 = a3;
                    z2 = true;
                }
                z2 = a;
                f2 = b2;
                solverVariable2 = a3;
            }
        }
        return solverVariable != null ? solverVariable : solverVariable2;
    }

    /* renamed from: a */
    public ArrayRow m40937a(SolverVariable solverVariable, SolverVariable solverVariable2, int i, float f, SolverVariable solverVariable3, SolverVariable solverVariable4, int i2) {
        if (solverVariable2 == solverVariable3) {
            this.f2085e.mo40861a(solverVariable, 1.0f);
            this.f2085e.mo40861a(solverVariable4, 1.0f);
            this.f2085e.mo40861a(solverVariable2, -2.0f);
            return this;
        }
        if (f == 0.5f) {
            this.f2085e.mo40861a(solverVariable, 1.0f);
            this.f2085e.mo40861a(solverVariable2, -1.0f);
            this.f2085e.mo40861a(solverVariable3, -1.0f);
            this.f2085e.mo40861a(solverVariable4, 1.0f);
            if (i > 0 || i2 > 0) {
                this.f2082b = (-i) + i2;
            }
        } else if (f <= 0.0f) {
            this.f2085e.mo40861a(solverVariable, -1.0f);
            this.f2085e.mo40861a(solverVariable2, 1.0f);
            this.f2082b = i;
        } else if (f >= 1.0f) {
            this.f2085e.mo40861a(solverVariable4, -1.0f);
            this.f2085e.mo40861a(solverVariable3, 1.0f);
            this.f2082b = -i2;
        } else {
            float f2 = 1.0f - f;
            this.f2085e.mo40861a(solverVariable, f2 * 1.0f);
            this.f2085e.mo40861a(solverVariable2, f2 * (-1.0f));
            this.f2085e.mo40861a(solverVariable3, (-1.0f) * f);
            this.f2085e.mo40861a(solverVariable4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                this.f2082b = ((-i) * f2) + (i2 * f);
            }
        }
        return this;
    }

    /* renamed from: a */
    public ArrayRow m40943a(LinearSystem linearSystem, int i) {
        this.f2085e.mo40861a(linearSystem.m40919a(i, "ep"), 1.0f);
        this.f2085e.mo40861a(linearSystem.m40919a(i, "em"), -1.0f);
        return this;
    }

    /* renamed from: a */
    public ArrayRow m40939a(SolverVariable solverVariable, SolverVariable solverVariable2, float f) {
        this.f2085e.mo40861a(solverVariable, -1.0f);
        this.f2085e.mo40861a(solverVariable2, f);
        return this;
    }

    /* renamed from: a */
    public ArrayRow m40935a(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f) {
        this.f2085e.mo40861a(solverVariable, -1.0f);
        this.f2085e.mo40861a(solverVariable2, 1.0f);
        this.f2085e.mo40861a(solverVariable3, f);
        this.f2085e.mo40861a(solverVariable4, -f);
        return this;
    }

    /* renamed from: a */
    public void m40946a() {
        float f = this.f2082b;
        if (f < 0.0f) {
            this.f2082b = f * (-1.0f);
            this.f2085e.mo40853c();
        }
    }

    /* renamed from: a */
    public boolean m40944a(LinearSystem linearSystem) {
        boolean z;
        SolverVariable b = m40932b(linearSystem);
        if (b == null) {
            z = true;
        } else {
            m40922d(b);
            z = false;
        }
        if (this.f2085e.mo40857b() == 0) {
            this.f2086f = true;
        }
        return z;
    }

    /* renamed from: a */
    public final boolean m40940a(SolverVariable solverVariable, LinearSystem linearSystem) {
        return solverVariable.f2165n <= 1;
    }

    /* renamed from: a */
    public void mo40886a(ArrayRow arrayRow, boolean z) {
        this.f2082b += arrayRow.f2082b * this.f2085e.mo40863a(arrayRow, z);
        if (z) {
            arrayRow.f2081a.m40869b(this);
        }
    }

    /* renamed from: a */
    public void m40942a(LinearSystem linearSystem, SolverVariable solverVariable, boolean z) {
        if (solverVariable.f2159h) {
            this.f2082b += solverVariable.f2158g * this.f2085e.mo40862a(solverVariable);
            this.f2085e.mo40858a(solverVariable, z);
            if (z) {
                solverVariable.m40869b(this);
            }
        }
    }

    /* renamed from: a */
    public final SolverVariable m40934a(boolean[] zArr, SolverVariable solverVariable) {
        SolverVariable.Type type;
        int b = this.f2085e.mo40857b();
        SolverVariable solverVariable2 = null;
        float f = 0.0f;
        for (int i = 0; i < b; i++) {
            float b2 = this.f2085e.mo40856b(i);
            if (b2 < 0.0f) {
                SolverVariable a = this.f2085e.mo40865a(i);
                if ((zArr == null || !zArr[a.f2155d]) && a != solverVariable && (((type = a.f2162k) == SolverVariable.Type.SLACK || type == SolverVariable.Type.ERROR) && b2 < f)) {
                    f = b2;
                    solverVariable2 = a;
                }
            }
        }
        return solverVariable2;
    }

    @Override // androidx.constraintlayout.solver.LinearSystem.Row
    /* renamed from: a */
    public SolverVariable mo40885a(LinearSystem linearSystem, boolean[] zArr) {
        return m40934a(zArr, (SolverVariable) null);
    }

    @Override // androidx.constraintlayout.solver.LinearSystem.Row
    /* renamed from: a */
    public void mo40890a(LinearSystem.Row row) {
        if (row instanceof ArrayRow) {
            ArrayRow arrayRow = (ArrayRow) row;
            this.f2081a = null;
            this.f2085e.clear();
            for (int i = 0; i < arrayRow.f2085e.mo40857b(); i++) {
                this.f2085e.mo40860a(arrayRow.f2085e.mo40865a(i), arrayRow.f2085e.mo40856b(i), true);
            }
        }
    }

    @Override // androidx.constraintlayout.solver.LinearSystem.Row
    /* renamed from: a */
    public void mo40883a(SolverVariable solverVariable) {
        int i = solverVariable.f2157f;
        float f = 1.0f;
        if (i != 1) {
            if (i == 2) {
                f = 1000.0f;
            } else if (i == 3) {
                f = 1000000.0f;
            } else if (i == 4) {
                f = 1.0E9f;
            } else if (i == 5) {
                f = 1.0E12f;
            }
        }
        this.f2085e.mo40861a(solverVariable, f);
    }
}
