package cd;

import android.support.constraint.solver.SolverVariable;
import android.support.constraint.solver.widgets.ConstraintAnchor;
import android.support.constraint.solver.widgets.ConstraintWidget;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.HashMap;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̗̙̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22873 {
    private static final boolean DEBUG = false;

    /* renamed from: ̖̗̙̗̖  reason: not valid java name and contains not printable characters */
    private static int f69452 = 1000;

    /* renamed from: ̖̗̙̙̗  reason: not valid java name and contains not printable characters */
    public static final boolean f69453 = false;

    /* renamed from: ̗̖̖̖̙̗  reason: not valid java name and contains not printable characters */
    public static C22865 f69454;

    /* renamed from: ̖̗̗̖̖  reason: not valid java name and contains not printable characters */
    private int f69455;

    /* renamed from: ̖̗̗̗̙  reason: not valid java name and contains not printable characters */
    private boolean[] f69459;

    /* renamed from: ̖̗̗̙̗  reason: not valid java name and contains not printable characters */
    C22859[] f69461;

    /* renamed from: ̗̖̙̙̙̙  reason: not valid java name and contains not printable characters */
    private int f69467;

    /* renamed from: ̗̙̙̙̙̙  reason: not valid java name and contains not printable characters */
    private C22859[] f69470;

    /* renamed from: ̖̗̗̙̙  reason: not valid java name and contains not printable characters */
    int f69462 = 0;

    /* renamed from: ̗̖̖̙̖̙  reason: not valid java name and contains not printable characters */
    private HashMap<String, SolverVariable> f69466 = null;

    /* renamed from: ̖̗̙̙̖  reason: not valid java name and contains not printable characters */
    private int f69463 = 32;

    /* renamed from: ̖̗̗̙̖  reason: not valid java name and contains not printable characters */
    public boolean f69460 = false;

    /* renamed from: ̗̖̖̖̙̙  reason: not valid java name and contains not printable characters */
    int f69465 = 1;

    /* renamed from: ̖̗̗̗̗  reason: not valid java name and contains not printable characters */
    int f69458 = 0;

    /* renamed from: ̖̗̗̗̖  reason: not valid java name and contains not printable characters */
    private SolverVariable[] f69457 = new SolverVariable[f69452];

    /* renamed from: ̗̙̖̖̙̙  reason: not valid java name and contains not printable characters */
    private int f69469 = 0;

    /* renamed from: ̖̙̗̗̗  reason: not valid java name and contains not printable characters */
    final C22855 f69464 = new C22855();

    /* renamed from: ̖̗̗̖̗  reason: not valid java name and contains not printable characters */
    private AbstractC22869 f69456 = new C22851(this.f69464);

    /* renamed from: ̗̙̖̖̙̗  reason: not valid java name and contains not printable characters */
    private final AbstractC22869 f69468 = new C22859(this.f69464);

    /* renamed from: ̗̙̗  reason: not valid java name and contains not printable characters */
    private String m73326(int i) {
        return i == 1 ? CryptoBox.decrypt("B0BF9EEF3A2E4124") : i == 2 ? CryptoBox.decrypt("00772292CD18DA94") : i == 3 ? CryptoBox.decrypt("C24DCF6FFBD1EF65") : i == 4 ? CryptoBox.decrypt("E360E3581C430C31") : i == 5 ? CryptoBox.decrypt("4E0A83091366951F96227262DD1D0091") : i == 6 ? CryptoBox.decrypt("AA874561827216CF") : CryptoBox.decrypt("4318A7A2BAB87BB5");
    }

    public C22873() {
        int i = this.f69463;
        this.f69455 = i;
        this.f69461 = null;
        this.f69459 = new boolean[i];
        this.f69467 = i;
        this.f69470 = new C22859[i];
        this.f69461 = new C22859[i];
        m73324();
    }

    /* renamed from: ̗ */
    public void m68858(C22865 r1) {
        f69454 = r1;
    }

    /* renamed from: ̗̙̙̗  reason: not valid java name and contains not printable characters */
    public static C22865 m73328() {
        return f69454;
    }

    /* renamed from: ̗̗̖̗  reason: not valid java name and contains not printable characters */
    private void m73325() {
        this.f69463 *= 2;
        this.f69461 = (C22859[]) Arrays.copyOf(this.f69461, this.f69463);
        C22855 r0 = this.f69464;
        r0.f69331 = (SolverVariable[]) Arrays.copyOf(r0.f69331, this.f69463);
        int i = this.f69463;
        this.f69459 = new boolean[i];
        this.f69455 = i;
        this.f69467 = i;
        C22865 r02 = f69454;
        if (r02 != null) {
            r02.f69419++;
            C22865 r03 = f69454;
            r03.f69411 = Math.max(r03.f69411, this.f69463);
            C22865 r04 = f69454;
            r04.f69414 = r04.f69411;
        }
    }

    /* renamed from: ̗̗̖̖  reason: not valid java name and contains not printable characters */
    private void m73324() {
        int i = 0;
        while (true) {
            C22859[] r1 = this.f69461;
            if (i < r1.length) {
                C22859 r12 = r1[i];
                if (r12 != null) {
                    this.f69464.f69329.release(r12);
                }
                this.f69461[i] = null;
                i++;
            } else {
                return;
            }
        }
    }

    public void reset() {
        for (int i = 0; i < this.f69464.f69331.length; i++) {
            SolverVariable solverVariable = this.f69464.f69331[i];
            if (solverVariable != null) {
                solverVariable.reset();
            }
        }
        this.f69464.f69330.mo68839(this.f69457, this.f69469);
        this.f69469 = 0;
        Arrays.fill(this.f69464.f69331, (Object) null);
        HashMap<String, SolverVariable> hashMap = this.f69466;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.f69462 = 0;
        this.f69456.clear();
        this.f69465 = 1;
        for (int i2 = 0; i2 < this.f69458; i2++) {
            this.f69461[i2].f69349 = false;
        }
        m73324();
        this.f69458 = 0;
    }

    /* renamed from: ̗̗ */
    public SolverVariable m68847(Object obj) {
        SolverVariable solverVariable = null;
        if (obj == null) {
            return null;
        }
        if (this.f69465 + 1 >= this.f69455) {
            m73325();
        }
        if (obj instanceof ConstraintAnchor) {
            ConstraintAnchor constraintAnchor = (ConstraintAnchor) obj;
            solverVariable = constraintAnchor.̙̖̗̗();
            if (solverVariable == null) {
                constraintAnchor.̗(this.f69464);
                solverVariable = constraintAnchor.̙̖̗̗();
            }
            if (solverVariable.id == -1 || solverVariable.id > this.f69462 || this.f69464.f69331[solverVariable.id] == null) {
                if (solverVariable.id != -1) {
                    solverVariable.reset();
                }
                this.f69462++;
                this.f69465++;
                solverVariable.id = this.f69462;
                solverVariable.̗̙̙̗̖̖ = SolverVariable.Type.UNRESTRICTED;
                this.f69464.f69331[this.f69462] = solverVariable;
            }
        }
        return solverVariable;
    }

    /* renamed from: ̗̙̙̖  reason: not valid java name and contains not printable characters */
    public C22859 m73338() {
        C22859 acquire = this.f69464.f69329.acquire();
        if (acquire == null) {
            acquire = new C22859(this.f69464);
        } else {
            acquire.reset();
        }
        SolverVariable.̙̙̙̖();
        return acquire;
    }

    /* renamed from: ̗̗̗̙  reason: not valid java name and contains not printable characters */
    public SolverVariable m73336() {
        C22865 r0 = f69454;
        if (r0 != null) {
            r0.f69408++;
        }
        if (this.f69465 + 1 >= this.f69455) {
            m73325();
        }
        SolverVariable solverVariable = m68868(SolverVariable.Type.SLACK, (String) null);
        this.f69462++;
        this.f69465++;
        solverVariable.id = this.f69462;
        this.f69464.f69331[this.f69462] = solverVariable;
        return solverVariable;
    }

    /* renamed from: ̗̗̗̗  reason: not valid java name and contains not printable characters */
    public SolverVariable m73335() {
        C22865 r0 = f69454;
        if (r0 != null) {
            r0.f69410++;
        }
        if (this.f69465 + 1 >= this.f69455) {
            m73325();
        }
        SolverVariable solverVariable = m68868(SolverVariable.Type.SLACK, (String) null);
        this.f69462++;
        this.f69465++;
        solverVariable.id = this.f69462;
        this.f69464.f69331[this.f69462] = solverVariable;
        return solverVariable;
    }

    /* renamed from: ̗ */
    private void m68861(C22859 r2) {
        r2.m68912(this, 0);
    }

    /* renamed from: ̗ */
    private void m68860(C22859 r2, int i) {
        m68859(r2, i, 0);
    }

    /* renamed from: ̗ */
    void m68859(C22859 r2, int i, int i2) {
        r2.m68908(m68875(i2, (String) null), i);
    }

    /* renamed from: ̗ */
    private SolverVariable m68853(String str, SolverVariable.Type type) {
        C22865 r0 = f69454;
        if (r0 != null) {
            r0.f69412++;
        }
        if (this.f69465 + 1 >= this.f69455) {
            m73325();
        }
        SolverVariable solverVariable = m68868(type, (String) null);
        solverVariable.setName(str);
        this.f69462++;
        this.f69465++;
        solverVariable.id = this.f69462;
        if (this.f69466 == null) {
            this.f69466 = new HashMap<>();
        }
        this.f69466.put(str, solverVariable);
        this.f69464.f69331[this.f69462] = solverVariable;
        return solverVariable;
    }

    /* renamed from: ̖ */
    public SolverVariable m68875(int i, String str) {
        C22865 r0 = f69454;
        if (r0 != null) {
            r0.f69426++;
        }
        if (this.f69465 + 1 >= this.f69455) {
            m73325();
        }
        SolverVariable solverVariable = m68868(SolverVariable.Type.ERROR, str);
        this.f69462++;
        this.f69465++;
        solverVariable.id = this.f69462;
        solverVariable.̗̙̖̙̗̗ = i;
        this.f69464.f69331[this.f69462] = solverVariable;
        this.f69456.mo68895(solverVariable);
        return solverVariable;
    }

    /* renamed from: ̗ */
    private SolverVariable m68868(SolverVariable.Type type, String str) {
        SolverVariable acquire = this.f69464.f69330.acquire();
        if (acquire == null) {
            acquire = new SolverVariable(type, str);
            acquire.̗̙(type, str);
        } else {
            acquire.reset();
            acquire.̗̙(type, str);
        }
        int i = this.f69469;
        int i2 = f69452;
        if (i >= i2) {
            f69452 = i2 * 2;
            this.f69457 = (SolverVariable[]) Arrays.copyOf(this.f69457, f69452);
        }
        SolverVariable[] solverVariableArr = this.f69457;
        int i3 = this.f69469;
        this.f69469 = i3 + 1;
        solverVariableArr[i3] = acquire;
        return acquire;
    }

    /* renamed from: ̗̗̗̖  reason: not valid java name and contains not printable characters */
    AbstractC22869 m73334() {
        return this.f69456;
    }

    /* renamed from: ̙̖ */
    C22859 m68842(int i) {
        return this.f69461[i];
    }

    /* renamed from: ̗̖ */
    float m68850(String str) {
        SolverVariable solverVariable = m68869(str, SolverVariable.Type.UNRESTRICTED);
        if (solverVariable == null) {
            return 0.0f;
        }
        return solverVariable.̗̙̙̗̖̙;
    }

    /* renamed from: ̗̖ */
    public int m68851(Object obj) {
        SolverVariable solverVariable = ((ConstraintAnchor) obj).̙̖̗̗();
        if (solverVariable != null) {
            return (int) (solverVariable.̗̙̙̗̖̙ + 0.5f);
        }
        return 0;
    }

    /* renamed from: ̖ */
    SolverVariable m68869(String str, SolverVariable.Type type) {
        if (this.f69466 == null) {
            this.f69466 = new HashMap<>();
        }
        SolverVariable solverVariable = this.f69466.get(str);
        return solverVariable == null ? m68853(str, type) : solverVariable;
    }

    /* renamed from: ̗̗̙̖  reason: not valid java name and contains not printable characters */
    public void m73337() throws Exception {
        C22865 r0 = f69454;
        if (r0 != null) {
            r0.f69404++;
        }
        if (this.f69460) {
            C22865 r02 = f69454;
            if (r02 != null) {
                r02.f69401++;
            }
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= this.f69458) {
                    z = true;
                    break;
                } else if (!this.f69461[i].f69350) {
                    break;
                } else {
                    i++;
                }
            }
            if (!z) {
                m68871(this.f69456);
                return;
            }
            C22865 r03 = f69454;
            if (r03 != null) {
                r03.f69422++;
            }
            m73330();
            return;
        }
        m68871(this.f69456);
    }

    /* renamed from: ̖ */
    void m68871(AbstractC22869 r6) throws Exception {
        C22865 r0 = f69454;
        if (r0 != null) {
            r0.f69421++;
            C22865 r02 = f69454;
            r02.f69400 = Math.max(r02.f69400, this.f69465);
            C22865 r03 = f69454;
            r03.f69428 = Math.max(r03.f69428, this.f69458);
        }
        m68872((C22859) r6);
        m68844(r6);
        m68857(r6, false);
        m73330();
    }

    /* renamed from: ̖ */
    private final void m68872(C22859 r3) {
        if (this.f69458 > 0) {
            r3.f69347.m68958(r3, this.f69461);
            if (r3.f69347.f69293 == 0) {
                r3.f69350 = true;
            }
        }
    }

    /* renamed from: ̗̙ */
    public void m68845(C22859 r8) {
        SolverVariable solverVariable;
        if (r8 != null) {
            C22865 r0 = f69454;
            if (r0 != null) {
                r0.f69403++;
                if (r8.f69350) {
                    f69454.f69418++;
                }
            }
            if (this.f69458 + 1 >= this.f69467 || this.f69465 + 1 >= this.f69455) {
                m73325();
            }
            boolean z = false;
            if (!r8.f69350) {
                m68872(r8);
                if (!r8.isEmpty()) {
                    r8.m73302();
                    if (r8.m68922(this)) {
                        SolverVariable solverVariable2 = m73335();
                        r8.f69351 = solverVariable2;
                        m68848(r8);
                        this.f69468.mo68894(r8);
                        m68857(this.f69468, true);
                        if (solverVariable2.̗̖̖̙̙̖ == -1) {
                            if (r8.f69351 == solverVariable2 && (solverVariable = r8.m68910(solverVariable2)) != null) {
                                C22865 r4 = f69454;
                                if (r4 != null) {
                                    r4.f69424++;
                                }
                                r8.m68911(solverVariable);
                            }
                            if (!r8.f69350) {
                                r8.f69351.̖̗(r8);
                            }
                            this.f69458--;
                        }
                        z = true;
                    }
                    if (!r8.m73301()) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (!z) {
                m68848(r8);
            }
        }
    }

    /* renamed from: ̗̗ */
    private final void m68848(C22859 r4) {
        if (this.f69461[this.f69458] != null) {
            this.f69464.f69329.release(this.f69461[this.f69458]);
        }
        this.f69461[this.f69458] = r4;
        SolverVariable solverVariable = r4.f69351;
        int i = this.f69458;
        solverVariable.̗̖̖̙̙̖ = i;
        this.f69458 = i + 1;
        r4.f69351.̖̗(r4);
    }

    /* renamed from: ̗ */
    private final int m68857(AbstractC22869 r14, boolean z) {
        C22865 r15 = f69454;
        if (r15 != null) {
            r15.f69409++;
        }
        for (int i = 0; i < this.f69465; i++) {
            this.f69459[i] = false;
        }
        boolean z2 = false;
        int i2 = 0;
        while (!z2) {
            C22865 r4 = f69454;
            if (r4 != null) {
                r4.f69423++;
            }
            i2++;
            if (i2 >= this.f69465 * 2) {
                return i2;
            }
            if (r14.mo73299() != null) {
                this.f69459[r14.mo73299().id] = true;
            }
            SolverVariable solverVariable = r14.mo68893(this, this.f69459);
            if (solverVariable != null) {
                if (this.f69459[solverVariable.id]) {
                    return i2;
                }
                this.f69459[solverVariable.id] = true;
            }
            if (solverVariable != null) {
                int i3 = -1;
                float f = Float.MAX_VALUE;
                for (int i4 = 0; i4 < this.f69458; i4++) {
                    C22859 r10 = this.f69461[i4];
                    if (r10.f69351.̗̙̙̗̖̖ != SolverVariable.Type.UNRESTRICTED && !r10.f69350 && r10.m68909(solverVariable)) {
                        float f2 = r10.f69347.m68967(solverVariable);
                        if (f2 < 0.0f) {
                            float f3 = (-r10.f69348) / f2;
                            if (f3 < f) {
                                i3 = i4;
                                f = f3;
                            }
                        }
                    }
                }
                if (i3 > -1) {
                    C22859 r5 = this.f69461[i3];
                    r5.f69351.̗̖̖̙̙̖ = -1;
                    C22865 r6 = f69454;
                    if (r6 != null) {
                        r6.f69424++;
                    }
                    r5.m68911(solverVariable);
                    r5.f69351.̗̖̖̙̙̖ = i3;
                    r5.f69351.̖̗(r5);
                } else {
                    z2 = true;
                }
            } else {
                z2 = true;
            }
        }
        return i2;
    }

    /* renamed from: ̗̙ */
    private int m68844(AbstractC22869 r18) throws Exception {
        float f;
        boolean z;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= this.f69458) {
                z = false;
                break;
            } else if (this.f69461[i].f69351.̗̙̙̗̖̖ != SolverVariable.Type.UNRESTRICTED && this.f69461[i].f69348 < 0.0f) {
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
            C22865 r6 = f69454;
            if (r6 != null) {
                r6.f69413++;
            }
            i2++;
            int i3 = 0;
            int i4 = -1;
            int i5 = -1;
            float f2 = Float.MAX_VALUE;
            int i6 = 0;
            while (i3 < this.f69458) {
                C22859 r14 = this.f69461[i3];
                if (r14.f69351.̗̙̙̗̖̖ != SolverVariable.Type.UNRESTRICTED && !r14.f69350 && r14.f69348 < f) {
                    int i7 = 1;
                    while (i7 < this.f69465) {
                        SolverVariable solverVariable = this.f69464.f69331[i7];
                        float f3 = r14.f69347.m68967(solverVariable);
                        if (f3 > f) {
                            int i8 = i6;
                            float f4 = f2;
                            int i9 = i5;
                            int i10 = i4;
                            for (int i11 = 0; i11 < 7; i11++) {
                                float f5 = solverVariable.̗̙̙̗̖̗[i11] / f3;
                                if ((f5 < f4 && i11 == i8) || i11 > i8) {
                                    i9 = i7;
                                    i10 = i3;
                                    f4 = f5;
                                    i8 = i11;
                                }
                            }
                            i4 = i10;
                            i5 = i9;
                            f2 = f4;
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
                C22859 r1 = this.f69461[i4];
                r1.f69351.̗̖̖̙̙̖ = -1;
                C22865 r4 = f69454;
                if (r4 != null) {
                    r4.f69424++;
                }
                r1.m68911(this.f69464.f69331[i5]);
                r1.f69351.̗̖̖̙̙̖ = i4;
                r1.f69351.̖̗(r1);
            } else {
                z2 = true;
            }
            if (i2 > this.f69465 / 2) {
                z2 = true;
            }
            f = 0.0f;
        }
        return i2;
    }

    /* renamed from: ̙̙̙̙  reason: not valid java name and contains not printable characters */
    private void m73330() {
        for (int i = 0; i < this.f69458; i++) {
            C22859 r1 = this.f69461[i];
            r1.f69351.̗̙̙̗̖̙ = r1.f69348;
        }
    }

    /* renamed from: ̖̖̖̙  reason: not valid java name and contains not printable characters */
    private void m73323() {
        m73329();
        String str = "";
        for (int i = 0; i < this.f69458; i++) {
            str = (str + this.f69461[i]) + "\n";
        }
        System.out.println(str + this.f69456 + "\n");
    }

    /* renamed from: ̙̖̖̙  reason: not valid java name and contains not printable characters */
    void m73341() {
        m73329();
        String decrypt = CryptoBox.decrypt("D67278FDB489F5E6");
        for (int i = 0; i < this.f69458; i++) {
            decrypt = (decrypt + this.f69461[i].m73300()) + "\n #  ";
        }
        if (this.f69456 != null) {
            decrypt = decrypt + this.f69456 + "\n";
        }
        System.out.println(decrypt);
    }

    /* renamed from: ̖̙̙̙  reason: not valid java name and contains not printable characters */
    public void m73333() {
        m73329();
        String str = "";
        for (int i = 0; i < this.f69458; i++) {
            if (this.f69461[i].f69351.̗̙̙̗̖̖ == SolverVariable.Type.UNRESTRICTED) {
                str = (str + this.f69461[i].m73300()) + "\n";
            }
        }
        System.out.println(str + this.f69456 + "\n");
    }

    /* renamed from: ̖̖̖̗  reason: not valid java name and contains not printable characters */
    public int m73331() {
        int i = 0;
        for (int i2 = 0; i2 < this.f69458; i2++) {
            C22859[] r2 = this.f69461;
            if (r2[i2] != null) {
                i += r2[i2].m73298();
            }
        }
        return i;
    }

    /* renamed from: ̙̖̖̗  reason: not valid java name and contains not printable characters */
    public int m73340() {
        return this.f69458;
    }

    /* renamed from: ̖̙̖̙  reason: not valid java name and contains not printable characters */
    public int m73332() {
        return this.f69462;
    }

    /* renamed from: ̙̖̖̖  reason: not valid java name and contains not printable characters */
    void m73339() {
        int i = 0;
        for (int i2 = 0; i2 < this.f69463; i2++) {
            C22859[] r3 = this.f69461;
            if (r3[i2] != null) {
                i += r3[i2].m73298();
            }
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.f69458; i4++) {
            C22859[] r4 = this.f69461;
            if (r4[i4] != null) {
                i3 += r4[i4].m73298();
            }
        }
        PrintStream printStream = System.out;
        StringBuilder sb = new StringBuilder();
        sb.append(CryptoBox.decrypt("919FDE8C6DE4D222057EE6263A046EC2577389437127EF6AC943821FAB3377B5"));
        sb.append(this.f69463);
        sb.append(CryptoBox.decrypt("D328DDDF60061D3F"));
        int i5 = this.f69463;
        sb.append(m73327(i5 * i5));
        sb.append(CryptoBox.decrypt("57F9B0CAE2521337A8CC14D2BB2D143D888FFB410E06D5E4"));
        sb.append(m73327(i));
        sb.append(CryptoBox.decrypt("94AF1157C939C5C1D66166A0A6FB6DA4"));
        sb.append(m73327(i3));
        sb.append(CryptoBox.decrypt("F53FFC8EFC644687"));
        sb.append(this.f69458);
        sb.append(CryptoBox.decrypt("4FDBC99B24439AE6"));
        sb.append(this.f69467);
        sb.append(CryptoBox.decrypt("5BED9E90917BD083"));
        sb.append(this.f69465);
        sb.append(CryptoBox.decrypt("4FDBC99B24439AE6"));
        sb.append(this.f69455);
        sb.append(CryptoBox.decrypt("9E98F6E3B41B05D2"));
        sb.append(0);
        sb.append(CryptoBox.decrypt("5B346BD893F1624F6BF32AB79E9446FE04F75D86E959AF5B"));
        sb.append(m73327(0));
        printStream.println(sb.toString());
    }

    /* renamed from: ̙̙̙̗  reason: not valid java name and contains not printable characters */
    private void m73329() {
        System.out.println(CryptoBox.decrypt("237D9D63A8FBC72D64DA07C5DADD4DE5") + this.f69458 + CryptoBox.decrypt("7F0A0E7939038D45") + this.f69465 + ")\n");
    }

    /* renamed from: ̗̙̙  reason: not valid java name and contains not printable characters */
    private String m73327(int i) {
        int i2 = i * 4;
        int i3 = i2 / 1024;
        int i4 = i3 / 1024;
        if (i4 > 0) {
            return "" + i4 + CryptoBox.decrypt("B4BFC87090086CDA");
        } else if (i3 > 0) {
            return "" + i3 + CryptoBox.decrypt("7A1A9774D4266030");
        } else {
            return "" + i2 + CryptoBox.decrypt("69A4AD626E35C944");
        }
    }

    /* renamed from: ̙̖̗̙  reason: not valid java name and contains not printable characters */
    public C22855 m73342() {
        return this.f69464;
    }

    /* renamed from: ̗ */
    public void m68865(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        C22859 r0 = m73338();
        SolverVariable solverVariable3 = m73336();
        solverVariable3.̗̙̖̙̗̗ = 0;
        r0.m68914(solverVariable, solverVariable2, solverVariable3, i);
        if (i2 != 6) {
            m68859(r0, (int) (r0.f69347.m68967(solverVariable3) * (-1.0f)), i2);
        }
        m68845(r0);
    }

    /* renamed from: ̗̗ */
    public void m68849(SolverVariable solverVariable, int i) {
        C22859 r0 = m73338();
        SolverVariable solverVariable2 = m73336();
        solverVariable2.̗̙̖̙̗̗ = 0;
        r0.m68918(solverVariable, i, solverVariable2);
        m68845(r0);
    }

    /* renamed from: ̗ */
    public void m68863(SolverVariable solverVariable, SolverVariable solverVariable2, boolean z) {
        C22859 r0 = m73338();
        SolverVariable solverVariable3 = m73336();
        solverVariable3.̗̙̖̙̗̗ = 0;
        r0.m68914(solverVariable, solverVariable2, solverVariable3, 0);
        if (z) {
            m68859(r0, (int) (r0.f69347.m68967(solverVariable3) * (-1.0f)), 1);
        }
        m68845(r0);
    }

    /* renamed from: ̖ */
    public void m68874(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        C22859 r0 = m73338();
        SolverVariable solverVariable3 = m73336();
        solverVariable3.̗̙̖̙̗̗ = 0;
        r0.m68924(solverVariable, solverVariable2, solverVariable3, i);
        if (i2 != 6) {
            m68859(r0, (int) (r0.f69347.m68967(solverVariable3) * (-1.0f)), i2);
        }
        m68845(r0);
    }

    /* renamed from: ̖ */
    public void m68873(SolverVariable solverVariable, SolverVariable solverVariable2, boolean z) {
        C22859 r0 = m73338();
        SolverVariable solverVariable3 = m73336();
        solverVariable3.̗̙̖̙̗̗ = 0;
        r0.m68924(solverVariable, solverVariable2, solverVariable3, 0);
        if (z) {
            m68859(r0, (int) (r0.f69347.m68967(solverVariable3) * (-1.0f)), 1);
        }
        m68845(r0);
    }

    /* renamed from: ̗ */
    public void m68866(SolverVariable solverVariable, SolverVariable solverVariable2, int i, float f, SolverVariable solverVariable3, SolverVariable solverVariable4, int i2, int i3) {
        C22859 r10 = m73338();
        r10.m68916(solverVariable, solverVariable2, i, f, solverVariable3, solverVariable4, i2);
        if (i3 != 6) {
            r10.m68912(this, i3);
        }
        m68845(r10);
    }

    /* renamed from: ̗ */
    public void m68864(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f, int i) {
        C22859 r6 = m73338();
        r6.m68913(solverVariable, solverVariable2, solverVariable3, solverVariable4, f);
        if (i != 6) {
            r6.m68912(this, i);
        }
        m68845(r6);
    }

    /* renamed from: ̗̙ */
    public C22859 m68846(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        C22859 r0 = m73338();
        r0.m68917(solverVariable, solverVariable2, i);
        if (i2 != 6) {
            r0.m68912(this, i2);
        }
        m68845(r0);
        return r0;
    }

    /* renamed from: ̗̖ */
    public void m68852(SolverVariable solverVariable, int i) {
        int i2 = solverVariable.̗̖̖̙̙̖;
        if (solverVariable.̗̖̖̙̙̖ != -1) {
            C22859 r0 = this.f69461[i2];
            if (r0.f69350) {
                r0.f69348 = i;
            } else if (r0.f69347.f69293 == 0) {
                r0.f69350 = true;
                r0.f69348 = i;
            } else {
                C22859 r02 = m73338();
                r02.m68925(solverVariable, i);
                m68845(r02);
            }
        } else {
            C22859 r03 = m73338();
            r03.m68919(solverVariable, i);
            m68845(r03);
        }
    }

    /* renamed from: ̗ */
    public void m68867(SolverVariable solverVariable, int i, int i2) {
        int i3 = solverVariable.̗̖̖̙̙̖;
        if (solverVariable.̗̖̖̙̙̖ != -1) {
            C22859 r0 = this.f69461[i3];
            if (r0.f69350) {
                r0.f69348 = i;
                return;
            }
            C22859 r02 = m73338();
            r02.m68925(solverVariable, i);
            r02.m68912(this, i2);
            m68845(r02);
            return;
        }
        C22859 r03 = m73338();
        r03.m68919(solverVariable, i);
        r03.m68912(this, i2);
        m68845(r03);
    }

    /* renamed from: ̗ */
    public static C22859 m68855(C22873 r1, SolverVariable solverVariable, SolverVariable solverVariable2, int i, boolean z) {
        C22859 r0 = r1.m73338();
        r0.m68917(solverVariable, solverVariable2, i);
        if (z) {
            r1.m68860(r0, 1);
        }
        return r0;
    }

    /* renamed from: ̗ */
    public static C22859 m68854(C22873 r1, SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, float f, boolean z) {
        C22859 r0 = r1.m73338();
        if (z) {
            r1.m68861(r0);
        }
        return r0.m68915(solverVariable, solverVariable2, solverVariable3, f);
    }

    /* renamed from: ̖ */
    public static C22859 m68870(C22873 r2, SolverVariable solverVariable, SolverVariable solverVariable2, int i, boolean z) {
        SolverVariable solverVariable3 = r2.m73336();
        C22859 r1 = r2.m73338();
        r1.m68914(solverVariable, solverVariable2, solverVariable3, i);
        if (z) {
            r2.m68860(r1, (int) (r1.f69347.m68967(solverVariable3) * (-1.0f)));
        }
        return r1;
    }

    /* renamed from: ̗̙ */
    public static C22859 m68843(C22873 r2, SolverVariable solverVariable, SolverVariable solverVariable2, int i, boolean z) {
        SolverVariable solverVariable3 = r2.m73336();
        C22859 r1 = r2.m73338();
        r1.m68924(solverVariable, solverVariable2, solverVariable3, i);
        if (z) {
            r2.m68860(r1, (int) (r1.f69347.m68967(solverVariable3) * (-1.0f)));
        }
        return r1;
    }

    /* renamed from: ̗ */
    public static C22859 m68856(C22873 r9, SolverVariable solverVariable, SolverVariable solverVariable2, int i, float f, SolverVariable solverVariable3, SolverVariable solverVariable4, int i2, boolean z) {
        C22859 r8 = r9.m73338();
        r8.m68916(solverVariable, solverVariable2, i, f, solverVariable3, solverVariable4, i2);
        if (z) {
            r8.m68912(r9, 4);
        }
        return r8;
    }

    /* renamed from: ̗ */
    public void m68862(ConstraintWidget constraintWidget, ConstraintWidget constraintWidget2, float f, int i) {
        SolverVariable solverVariable = m68847(constraintWidget.̗(ConstraintAnchor.Type.LEFT));
        SolverVariable solverVariable2 = m68847(constraintWidget.̗(ConstraintAnchor.Type.TOP));
        SolverVariable solverVariable3 = m68847(constraintWidget.̗(ConstraintAnchor.Type.RIGHT));
        SolverVariable solverVariable4 = m68847(constraintWidget.̗(ConstraintAnchor.Type.BOTTOM));
        SolverVariable solverVariable5 = m68847(constraintWidget2.̗(ConstraintAnchor.Type.LEFT));
        SolverVariable solverVariable6 = m68847(constraintWidget2.̗(ConstraintAnchor.Type.TOP));
        SolverVariable solverVariable7 = m68847(constraintWidget2.̗(ConstraintAnchor.Type.RIGHT));
        SolverVariable solverVariable8 = m68847(constraintWidget2.̗(ConstraintAnchor.Type.BOTTOM));
        C22859 r2 = m73338();
        double d = f;
        double sin = Math.sin(d);
        double d2 = i;
        Double.isNaN(d2);
        r2.m68923(solverVariable2, solverVariable4, solverVariable6, solverVariable8, (float) (sin * d2));
        m68845(r2);
        C22859 r22 = m73338();
        double cos = Math.cos(d);
        Double.isNaN(d2);
        r22.m68923(solverVariable, solverVariable3, solverVariable5, solverVariable7, (float) (cos * d2));
        m68845(r22);
    }
}
