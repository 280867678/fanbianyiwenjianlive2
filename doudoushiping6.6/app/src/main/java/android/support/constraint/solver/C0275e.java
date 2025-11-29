package android.support.constraint.solver;

import android.support.constraint.solver.SolverVariable;
import android.support.constraint.solver.widgets.ConstraintAnchor;
import android.support.constraint.solver.widgets.ConstraintWidget;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.HashMap;
import org.eclipse.jetty.util.security.Constraint;

/* renamed from: android.support.constraint.solver.e */
/* loaded from: classes2.dex */
public class C0275e {

    /* renamed from: a */
    public static final boolean f648a = false;

    /* renamed from: h */
    public static C0277f f649h = null;

    /* renamed from: i */
    private static final boolean f650i = false;

    /* renamed from: j */
    private static int f651j = 1000;

    /* renamed from: c */
    C0272b[] f653c;

    /* renamed from: n */
    private int f661n;

    /* renamed from: o */
    private boolean[] f662o;

    /* renamed from: p */
    private int f663p;

    /* renamed from: s */
    private C0272b[] f666s;

    /* renamed from: b */
    int f652b = 0;

    /* renamed from: k */
    private HashMap<String, SolverVariable> f658k = null;

    /* renamed from: m */
    private int f660m = 32;

    /* renamed from: d */
    public boolean f654d = false;

    /* renamed from: e */
    int f655e = 1;

    /* renamed from: f */
    int f656f = 0;

    /* renamed from: q */
    private SolverVariable[] f664q = new SolverVariable[f651j];

    /* renamed from: r */
    private int f665r = 0;

    /* renamed from: g */
    final C0273c f657g = new C0273c();

    /* renamed from: l */
    private AbstractC0276a f659l = new C0274d(this.f657g);

    /* renamed from: t */
    private final AbstractC0276a f667t = new C0272b(this.f657g);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.support.constraint.solver.e$a */
    /* loaded from: classes3.dex */
    public interface AbstractC0276a {
        /* renamed from: a */
        SolverVariable mo71981a(C0275e eVar, boolean[] zArr);

        /* renamed from: a */
        void mo71982a(AbstractC0276a aVar);

        /* renamed from: d */
        void mo71980d(SolverVariable solverVariable);

        /* renamed from: f */
        boolean mo71979f();

        /* renamed from: g */
        void mo71978g();

        /* renamed from: h */
        SolverVariable mo71977h();
    }

    /* renamed from: c */
    private String m72003c(int i) {
        return i == 1 ? "LOW" : i == 2 ? "MEDIUM" : i == 3 ? "HIGH" : i == 4 ? "HIGHEST" : i == 5 ? "EQUALITY" : i == 6 ? "FIXED" : Constraint.NONE;
    }

    public C0275e() {
        int i = this.f660m;
        this.f661n = i;
        this.f653c = null;
        this.f662o = new boolean[i];
        this.f663p = i;
        this.f666s = new C0272b[i];
        this.f653c = new C0272b[i];
        m71986p();
    }

    /* renamed from: a */
    public void m72019a(C0277f fVar) {
        f649h = fVar;
    }

    /* renamed from: a */
    public static C0277f m72037a() {
        return f649h;
    }

    /* renamed from: o */
    private void m71987o() {
        this.f660m *= 2;
        this.f653c = (C0272b[]) Arrays.copyOf(this.f653c, this.f660m);
        C0273c cVar = this.f657g;
        cVar.f647c = (SolverVariable[]) Arrays.copyOf(cVar.f647c, this.f660m);
        int i = this.f660m;
        this.f662o = new boolean[i];
        this.f661n = i;
        this.f663p = i;
        C0277f fVar = f649h;
        if (fVar != null) {
            fVar.f675d++;
            C0277f fVar2 = f649h;
            fVar2.f687p = Math.max(fVar2.f687p, this.f660m);
            C0277f fVar3 = f649h;
            fVar3.f671D = fVar3.f687p;
        }
    }

    /* renamed from: p */
    private void m71986p() {
        int i = 0;
        while (true) {
            C0272b[] bVarArr = this.f653c;
            if (i < bVarArr.length) {
                C0272b bVar = bVarArr[i];
                if (bVar != null) {
                    this.f657g.f645a.mo71974a(bVar);
                }
                this.f653c[i] = null;
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    public void m72014b() {
        for (int i = 0; i < this.f657g.f647c.length; i++) {
            SolverVariable solverVariable = this.f657g.f647c[i];
            if (solverVariable != null) {
                solverVariable.m72081d();
            }
        }
        this.f657g.f646b.mo71973a(this.f664q, this.f665r);
        this.f665r = 0;
        Arrays.fill(this.f657g.f647c, (Object) null);
        HashMap<String, SolverVariable> hashMap = this.f658k;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.f652b = 0;
        this.f659l.mo71978g();
        this.f655e = 1;
        for (int i2 = 0; i2 < this.f656f; i2++) {
            this.f653c[i2].f642c = false;
        }
        m71986p();
        this.f656f = 0;
    }

    /* renamed from: a */
    public SolverVariable m72017a(Object obj) {
        SolverVariable solverVariable = null;
        if (obj == null) {
            return null;
        }
        if (this.f655e + 1 >= this.f661n) {
            m71987o();
        }
        if (obj instanceof ConstraintAnchor) {
            ConstraintAnchor constraintAnchor = (ConstraintAnchor) obj;
            solverVariable = constraintAnchor.m71958b();
            if (solverVariable == null) {
                constraintAnchor.m71969a(this.f657g);
                solverVariable = constraintAnchor.m71958b();
            }
            if (solverVariable.f612i == -1 || solverVariable.f612i > this.f652b || this.f657g.f647c[solverVariable.f612i] == null) {
                if (solverVariable.f612i != -1) {
                    solverVariable.m72081d();
                }
                this.f652b++;
                this.f655e++;
                solverVariable.f612i = this.f652b;
                solverVariable.f617o = SolverVariable.Type.UNRESTRICTED;
                this.f657g.f647c[this.f652b] = solverVariable;
            }
        }
        return solverVariable;
    }

    /* renamed from: c */
    public C0272b m72004c() {
        C0272b a = this.f657g.f645a.mo71975a();
        if (a == null) {
            a = new C0272b(this.f657g);
        } else {
            a.m72042c();
        }
        SolverVariable.m72090a();
        return a;
    }

    /* renamed from: d */
    public SolverVariable m71999d() {
        C0277f fVar = f649h;
        if (fVar != null) {
            fVar.f685n++;
        }
        if (this.f655e + 1 >= this.f661n) {
            m71987o();
        }
        SolverVariable a = m72034a(SolverVariable.Type.SLACK, (String) null);
        this.f652b++;
        this.f655e++;
        a.f612i = this.f652b;
        this.f657g.f647c[this.f652b] = a;
        return a;
    }

    /* renamed from: e */
    public SolverVariable m71997e() {
        C0277f fVar = f649h;
        if (fVar != null) {
            fVar.f686o++;
        }
        if (this.f655e + 1 >= this.f661n) {
            m71987o();
        }
        SolverVariable a = m72034a(SolverVariable.Type.SLACK, (String) null);
        this.f652b++;
        this.f655e++;
        a.f612i = this.f652b;
        this.f657g.f647c[this.f652b] = a;
        return a;
    }

    /* renamed from: b */
    private void m72009b(C0272b bVar) {
        bVar.m72048a(this, 0);
    }

    /* renamed from: a */
    private void m72026a(C0272b bVar, int i) {
        m72025a(bVar, i, 0);
    }

    /* renamed from: a */
    void m72025a(C0272b bVar, int i, int i2) {
        bVar.m72040c(m72035a(i2, (String) null), i);
    }

    /* renamed from: b */
    private SolverVariable m72005b(String str, SolverVariable.Type type) {
        C0277f fVar = f649h;
        if (fVar != null) {
            fVar.f683l++;
        }
        if (this.f655e + 1 >= this.f661n) {
            m71987o();
        }
        SolverVariable a = m72034a(type, (String) null);
        a.m72087a(str);
        this.f652b++;
        this.f655e++;
        a.f612i = this.f652b;
        if (this.f658k == null) {
            this.f658k = new HashMap<>();
        }
        this.f658k.put(str, a);
        this.f657g.f647c[this.f652b] = a;
        return a;
    }

    /* renamed from: a */
    public SolverVariable m72035a(int i, String str) {
        C0277f fVar = f649h;
        if (fVar != null) {
            fVar.f684m++;
        }
        if (this.f655e + 1 >= this.f661n) {
            m71987o();
        }
        SolverVariable a = m72034a(SolverVariable.Type.ERROR, str);
        this.f652b++;
        this.f655e++;
        a.f612i = this.f652b;
        a.f614k = i;
        this.f657g.f647c[this.f652b] = a;
        this.f659l.mo71980d(a);
        return a;
    }

    /* renamed from: a */
    private SolverVariable m72034a(SolverVariable.Type type, String str) {
        SolverVariable a = this.f657g.f646b.mo71975a();
        if (a == null) {
            a = new SolverVariable(type, str);
            a.m72089a(type, str);
        } else {
            a.m72081d();
            a.m72089a(type, str);
        }
        int i = this.f665r;
        int i2 = f651j;
        if (i >= i2) {
            f651j = i2 * 2;
            this.f664q = (SolverVariable[]) Arrays.copyOf(this.f664q, f651j);
        }
        SolverVariable[] solverVariableArr = this.f664q;
        int i3 = this.f665r;
        this.f665r = i3 + 1;
        solverVariableArr[i3] = a;
        return a;
    }

    /* renamed from: f */
    AbstractC0276a m71996f() {
        return this.f659l;
    }

    /* renamed from: a */
    C0272b m72036a(int i) {
        return this.f653c[i];
    }

    /* renamed from: a */
    float m72016a(String str) {
        SolverVariable a = m72015a(str, SolverVariable.Type.UNRESTRICTED);
        if (a == null) {
            return 0.0f;
        }
        return a.f615l;
    }

    /* renamed from: b */
    public int m72006b(Object obj) {
        SolverVariable b = ((ConstraintAnchor) obj).m71958b();
        if (b != null) {
            return (int) (b.f615l + 0.5f);
        }
        return 0;
    }

    /* renamed from: a */
    SolverVariable m72015a(String str, SolverVariable.Type type) {
        if (this.f658k == null) {
            this.f658k = new HashMap<>();
        }
        SolverVariable solverVariable = this.f658k.get(str);
        return solverVariable == null ? m72005b(str, type) : solverVariable;
    }

    /* renamed from: g */
    public void m71995g() throws Exception {
        C0277f fVar = f649h;
        if (fVar != null) {
            fVar.f676e++;
        }
        if (this.f654d) {
            C0277f fVar2 = f649h;
            if (fVar2 != null) {
                fVar2.f689r++;
            }
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= this.f656f) {
                    z = true;
                    break;
                } else if (!this.f653c[i].f644e) {
                    break;
                } else {
                    i++;
                }
            }
            if (!z) {
                m72024a(this.f659l);
                return;
            }
            C0277f fVar3 = f649h;
            if (fVar3 != null) {
                fVar3.f688q++;
            }
            m71985q();
            return;
        }
        m72024a(this.f659l);
    }

    /* renamed from: a */
    void m72024a(AbstractC0276a aVar) throws Exception {
        C0277f fVar = f649h;
        if (fVar != null) {
            fVar.f691t++;
            C0277f fVar2 = f649h;
            fVar2.f692u = Math.max(fVar2.f692u, this.f655e);
            C0277f fVar3 = f649h;
            fVar3.f693v = Math.max(fVar3.f693v, this.f656f);
        }
        m72001c((C0272b) aVar);
        m72008b(aVar);
        m72023a(aVar, false);
        m71985q();
    }

    /* renamed from: c */
    private final void m72001c(C0272b bVar) {
        if (this.f656f > 0) {
            bVar.f643d.m72070a(bVar, this.f653c);
            if (bVar.f643d.f627a == 0) {
                bVar.f644e = true;
            }
        }
    }

    /* renamed from: a */
    public void m72027a(C0272b bVar) {
        SolverVariable b;
        if (bVar != null) {
            C0277f fVar = f649h;
            if (fVar != null) {
                fVar.f677f++;
                if (bVar.f644e) {
                    f649h.f678g++;
                }
            }
            if (this.f656f + 1 >= this.f663p || this.f655e + 1 >= this.f661n) {
                m71987o();
            }
            boolean z = false;
            if (!bVar.f644e) {
                m72001c(bVar);
                if (!bVar.mo71979f()) {
                    bVar.m72038e();
                    if (bVar.m72049a(this)) {
                        SolverVariable e = m71997e();
                        bVar.f640a = e;
                        m71998d(bVar);
                        this.f667t.mo71982a(bVar);
                        m72023a(this.f667t, true);
                        if (e.f613j == -1) {
                            if (bVar.f640a == e && (b = bVar.m72046b(e)) != null) {
                                C0277f fVar2 = f649h;
                                if (fVar2 != null) {
                                    fVar2.f681j++;
                                }
                                bVar.m72041c(b);
                            }
                            if (!bVar.f644e) {
                                bVar.f640a.m72082c(bVar);
                            }
                            this.f656f--;
                        }
                        z = true;
                    }
                    if (!bVar.m72060a()) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (!z) {
                m71998d(bVar);
            }
        }
    }

    /* renamed from: d */
    private final void m71998d(C0272b bVar) {
        if (this.f653c[this.f656f] != null) {
            this.f657g.f645a.mo71974a(this.f653c[this.f656f]);
        }
        this.f653c[this.f656f] = bVar;
        SolverVariable solverVariable = bVar.f640a;
        int i = this.f656f;
        solverVariable.f613j = i;
        this.f656f = i + 1;
        bVar.f640a.m72082c(bVar);
    }

    /* renamed from: a */
    private final int m72023a(AbstractC0276a aVar, boolean z) {
        C0277f fVar = f649h;
        if (fVar != null) {
            fVar.f679h++;
        }
        for (int i = 0; i < this.f655e; i++) {
            this.f662o[i] = false;
        }
        boolean z2 = false;
        int i2 = 0;
        while (!z2) {
            C0277f fVar2 = f649h;
            if (fVar2 != null) {
                fVar2.f680i++;
            }
            i2++;
            if (i2 >= this.f655e * 2) {
                return i2;
            }
            if (aVar.mo71977h() != null) {
                this.f662o[aVar.mo71977h().f612i] = true;
            }
            SolverVariable a = aVar.mo71981a(this, this.f662o);
            if (a != null) {
                if (this.f662o[a.f612i]) {
                    return i2;
                }
                this.f662o[a.f612i] = true;
            }
            if (a != null) {
                int i3 = -1;
                float f = Float.MAX_VALUE;
                for (int i4 = 0; i4 < this.f656f; i4++) {
                    C0272b bVar = this.f653c[i4];
                    if (bVar.f640a.f617o != SolverVariable.Type.UNRESTRICTED && !bVar.f644e && bVar.m72057a(a)) {
                        float b = bVar.f643d.m72065b(a);
                        if (b < 0.0f) {
                            float f2 = (-bVar.f641b) / b;
                            if (f2 < f) {
                                i3 = i4;
                                f = f2;
                            }
                        }
                    }
                }
                if (i3 > -1) {
                    C0272b bVar2 = this.f653c[i3];
                    bVar2.f640a.f613j = -1;
                    C0277f fVar3 = f649h;
                    if (fVar3 != null) {
                        fVar3.f681j++;
                    }
                    bVar2.m72041c(a);
                    bVar2.f640a.f613j = i3;
                    bVar2.f640a.m72082c(bVar2);
                }
            }
            z2 = true;
        }
        return i2;
    }

    /* renamed from: b */
    private int m72008b(AbstractC0276a aVar) throws Exception {
        float f;
        boolean z;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= this.f656f) {
                z = false;
                break;
            } else if (this.f653c[i].f640a.f617o != SolverVariable.Type.UNRESTRICTED && this.f653c[i].f641b < 0.0f) {
                z = true;
                break;
            } else {
                i++;
            }
        }
        if (!z) {
            return 0;
        }
        boolean z2 = false;
        int i2 = 0;
        while (!z2) {
            C0277f fVar = f649h;
            if (fVar != null) {
                fVar.f682k++;
            }
            i2++;
            int i3 = 0;
            int i4 = -1;
            int i5 = -1;
            float f2 = Float.MAX_VALUE;
            int i6 = 0;
            while (i3 < this.f656f) {
                C0272b bVar = this.f653c[i3];
                if (bVar.f640a.f617o != SolverVariable.Type.UNRESTRICTED && !bVar.f644e && bVar.f641b < f) {
                    int i7 = 1;
                    while (i7 < this.f655e) {
                        SolverVariable solverVariable = this.f657g.f647c[i7];
                        float b = bVar.f643d.m72065b(solverVariable);
                        if (b > f) {
                            int i8 = i6;
                            float f3 = f2;
                            int i9 = i5;
                            int i10 = i4;
                            for (int i11 = 0; i11 < 7; i11++) {
                                float f4 = solverVariable.f616n[i11] / b;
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
                C0272b bVar2 = this.f653c[i4];
                bVar2.f640a.f613j = -1;
                C0277f fVar2 = f649h;
                if (fVar2 != null) {
                    fVar2.f681j++;
                }
                bVar2.m72041c(this.f657g.f647c[i5]);
                bVar2.f640a.f613j = i4;
                bVar2.f640a.m72082c(bVar2);
            } else {
                z2 = true;
            }
            if (i2 > this.f655e / 2) {
                z2 = true;
            }
            f = 0.0f;
        }
        return i2;
    }

    /* renamed from: q */
    private void m71985q() {
        for (int i = 0; i < this.f656f; i++) {
            C0272b bVar = this.f653c[i];
            bVar.f640a.f615l = bVar.f641b;
        }
    }

    /* renamed from: r */
    private void m71984r() {
        m71983s();
        String str = "";
        for (int i = 0; i < this.f656f; i++) {
            str = (str + this.f653c[i]) + "\n";
        }
        System.out.println(str + this.f659l + "\n");
    }

    /* renamed from: h */
    void m71994h() {
        m71983s();
        String str = " #  ";
        for (int i = 0; i < this.f656f; i++) {
            str = (str + this.f653c[i].m72047b()) + "\n #  ";
        }
        if (this.f659l != null) {
            str = str + this.f659l + "\n";
        }
        System.out.println(str);
    }

    /* renamed from: i */
    public void m71993i() {
        m71983s();
        String str = "";
        for (int i = 0; i < this.f656f; i++) {
            if (this.f653c[i].f640a.f617o == SolverVariable.Type.UNRESTRICTED) {
                str = (str + this.f653c[i].m72047b()) + "\n";
            }
        }
        System.out.println(str + this.f659l + "\n");
    }

    /* renamed from: j */
    public int m71992j() {
        int i = 0;
        for (int i2 = 0; i2 < this.f656f; i2++) {
            C0272b[] bVarArr = this.f653c;
            if (bVarArr[i2] != null) {
                i += bVarArr[i2].m72039d();
            }
        }
        return i;
    }

    /* renamed from: k */
    public int m71991k() {
        return this.f656f;
    }

    /* renamed from: l */
    public int m71990l() {
        return this.f652b;
    }

    /* renamed from: m */
    void m71989m() {
        int i = 0;
        for (int i2 = 0; i2 < this.f660m; i2++) {
            C0272b[] bVarArr = this.f653c;
            if (bVarArr[i2] != null) {
                i += bVarArr[i2].m72039d();
            }
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.f656f; i4++) {
            C0272b[] bVarArr2 = this.f653c;
            if (bVarArr2[i4] != null) {
                i3 += bVarArr2[i4].m72039d();
            }
        }
        PrintStream printStream = System.out;
        StringBuilder sb = new StringBuilder();
        sb.append("Linear System -> Table size: ");
        sb.append(this.f660m);
        sb.append(" (");
        int i5 = this.f660m;
        sb.append(m72013b(i5 * i5));
        sb.append(") -- row sizes: ");
        sb.append(m72013b(i));
        sb.append(", actual size: ");
        sb.append(m72013b(i3));
        sb.append(" rows: ");
        sb.append(this.f656f);
        sb.append("/");
        sb.append(this.f663p);
        sb.append(" cols: ");
        sb.append(this.f655e);
        sb.append("/");
        sb.append(this.f661n);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(0);
        sb.append(" occupied cells, ");
        sb.append(m72013b(0));
        printStream.println(sb.toString());
    }

    /* renamed from: s */
    private void m71983s() {
        System.out.println("Display Rows (" + this.f656f + "x" + this.f655e + ")\n");
    }

    /* renamed from: b */
    private String m72013b(int i) {
        int i2 = i * 4;
        int i3 = i2 / 1024;
        int i4 = i3 / 1024;
        if (i4 > 0) {
            return "" + i4 + " Mb";
        } else if (i3 > 0) {
            return "" + i3 + " Kb";
        } else {
            return "" + i2 + " bytes";
        }
    }

    /* renamed from: n */
    public C0273c m71988n() {
        return this.f657g;
    }

    /* renamed from: a */
    public void m72030a(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        C0272b c = m72004c();
        SolverVariable d = m71999d();
        d.f614k = 0;
        c.m72051a(solverVariable, solverVariable2, d, i);
        if (i2 != 6) {
            m72025a(c, (int) (c.f643d.m72065b(d) * (-1.0f)), i2);
        }
        m72027a(c);
    }

    /* renamed from: a */
    public void m72033a(SolverVariable solverVariable, int i) {
        C0272b c = m72004c();
        SolverVariable d = m71999d();
        d.f614k = 0;
        c.m72055a(solverVariable, i, d);
        m72027a(c);
    }

    /* renamed from: a */
    public void m72028a(SolverVariable solverVariable, SolverVariable solverVariable2, boolean z) {
        C0272b c = m72004c();
        SolverVariable d = m71999d();
        d.f614k = 0;
        c.m72051a(solverVariable, solverVariable2, d, 0);
        if (z) {
            m72025a(c, (int) (c.f643d.m72065b(d) * (-1.0f)), 1);
        }
        m72027a(c);
    }

    /* renamed from: b */
    public void m72011b(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        C0272b c = m72004c();
        SolverVariable d = m71999d();
        d.f614k = 0;
        c.m72044b(solverVariable, solverVariable2, d, i);
        if (i2 != 6) {
            m72025a(c, (int) (c.f643d.m72065b(d) * (-1.0f)), i2);
        }
        m72027a(c);
    }

    /* renamed from: b */
    public void m72010b(SolverVariable solverVariable, SolverVariable solverVariable2, boolean z) {
        C0272b c = m72004c();
        SolverVariable d = m71999d();
        d.f614k = 0;
        c.m72044b(solverVariable, solverVariable2, d, 0);
        if (z) {
            m72025a(c, (int) (c.f643d.m72065b(d) * (-1.0f)), 1);
        }
        m72027a(c);
    }

    /* renamed from: a */
    public void m72031a(SolverVariable solverVariable, SolverVariable solverVariable2, int i, float f, SolverVariable solverVariable3, SolverVariable solverVariable4, int i2, int i3) {
        C0272b c = m72004c();
        c.m72053a(solverVariable, solverVariable2, i, f, solverVariable3, solverVariable4, i2);
        if (i3 != 6) {
            c.m72048a(this, i3);
        }
        m72027a(c);
    }

    /* renamed from: a */
    public void m72029a(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f, int i) {
        C0272b c = m72004c();
        c.m72050a(solverVariable, solverVariable2, solverVariable3, solverVariable4, f);
        if (i != 6) {
            c.m72048a(this, i);
        }
        m72027a(c);
    }

    /* renamed from: c */
    public C0272b m72002c(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        C0272b c = m72004c();
        c.m72054a(solverVariable, solverVariable2, i);
        if (i2 != 6) {
            c.m72048a(this, i2);
        }
        m72027a(c);
        return c;
    }

    /* renamed from: b */
    public void m72012b(SolverVariable solverVariable, int i) {
        int i2 = solverVariable.f613j;
        if (solverVariable.f613j != -1) {
            C0272b bVar = this.f653c[i2];
            if (bVar.f644e) {
                bVar.f641b = i;
            } else if (bVar.f643d.f627a == 0) {
                bVar.f644e = true;
                bVar.f641b = i;
            } else {
                C0272b c = m72004c();
                c.m72045b(solverVariable, i);
                m72027a(c);
            }
        } else {
            C0272b c2 = m72004c();
            c2.m72056a(solverVariable, i);
            m72027a(c2);
        }
    }

    /* renamed from: a */
    public void m72032a(SolverVariable solverVariable, int i, int i2) {
        int i3 = solverVariable.f613j;
        if (solverVariable.f613j != -1) {
            C0272b bVar = this.f653c[i3];
            if (bVar.f644e) {
                bVar.f641b = i;
                return;
            }
            C0272b c = m72004c();
            c.m72045b(solverVariable, i);
            c.m72048a(this, i2);
            m72027a(c);
            return;
        }
        C0272b c2 = m72004c();
        c2.m72056a(solverVariable, i);
        c2.m72048a(this, i2);
        m72027a(c2);
    }

    /* renamed from: a */
    public static C0272b m72021a(C0275e eVar, SolverVariable solverVariable, SolverVariable solverVariable2, int i, boolean z) {
        C0272b c = eVar.m72004c();
        c.m72054a(solverVariable, solverVariable2, i);
        if (z) {
            eVar.m72026a(c, 1);
        }
        return c;
    }

    /* renamed from: a */
    public static C0272b m72020a(C0275e eVar, SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, float f, boolean z) {
        C0272b c = eVar.m72004c();
        if (z) {
            eVar.m72009b(c);
        }
        return c.m72052a(solverVariable, solverVariable2, solverVariable3, f);
    }

    /* renamed from: b */
    public static C0272b m72007b(C0275e eVar, SolverVariable solverVariable, SolverVariable solverVariable2, int i, boolean z) {
        SolverVariable d = eVar.m71999d();
        C0272b c = eVar.m72004c();
        c.m72051a(solverVariable, solverVariable2, d, i);
        if (z) {
            eVar.m72026a(c, (int) (c.f643d.m72065b(d) * (-1.0f)));
        }
        return c;
    }

    /* renamed from: c */
    public static C0272b m72000c(C0275e eVar, SolverVariable solverVariable, SolverVariable solverVariable2, int i, boolean z) {
        SolverVariable d = eVar.m71999d();
        C0272b c = eVar.m72004c();
        c.m72044b(solverVariable, solverVariable2, d, i);
        if (z) {
            eVar.m72026a(c, (int) (c.f643d.m72065b(d) * (-1.0f)));
        }
        return c;
    }

    /* renamed from: a */
    public static C0272b m72022a(C0275e eVar, SolverVariable solverVariable, SolverVariable solverVariable2, int i, float f, SolverVariable solverVariable3, SolverVariable solverVariable4, int i2, boolean z) {
        C0272b c = eVar.m72004c();
        c.m72053a(solverVariable, solverVariable2, i, f, solverVariable3, solverVariable4, i2);
        if (z) {
            c.m72048a(eVar, 4);
        }
        return c;
    }

    /* renamed from: a */
    public void m72018a(ConstraintWidget constraintWidget, ConstraintWidget constraintWidget2, float f, int i) {
        SolverVariable a = m72017a(constraintWidget.mo71752a(ConstraintAnchor.Type.LEFT));
        SolverVariable a2 = m72017a(constraintWidget.mo71752a(ConstraintAnchor.Type.TOP));
        SolverVariable a3 = m72017a(constraintWidget.mo71752a(ConstraintAnchor.Type.RIGHT));
        SolverVariable a4 = m72017a(constraintWidget.mo71752a(ConstraintAnchor.Type.BOTTOM));
        SolverVariable a5 = m72017a(constraintWidget2.mo71752a(ConstraintAnchor.Type.LEFT));
        SolverVariable a6 = m72017a(constraintWidget2.mo71752a(ConstraintAnchor.Type.TOP));
        SolverVariable a7 = m72017a(constraintWidget2.mo71752a(ConstraintAnchor.Type.RIGHT));
        SolverVariable a8 = m72017a(constraintWidget2.mo71752a(ConstraintAnchor.Type.BOTTOM));
        C0272b c = m72004c();
        double d = f;
        double sin = Math.sin(d);
        double d2 = i;
        Double.isNaN(d2);
        c.m72043b(a2, a4, a6, a8, (float) (sin * d2));
        m72027a(c);
        C0272b c2 = m72004c();
        double cos = Math.cos(d);
        Double.isNaN(d2);
        c2.m72043b(a, a3, a5, a7, (float) (cos * d2));
        m72027a(c2);
    }
}
