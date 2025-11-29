package android.support.constraint.solver.widgets;

import android.support.constraint.solver.C0275e;
import android.support.constraint.solver.widgets.ConstraintAnchor;
import android.support.constraint.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* renamed from: android.support.constraint.solver.widgets.d */
/* loaded from: classes3.dex */
public class C0286d extends C0289e {

    /* renamed from: a */
    public static final int f851a = 0;

    /* renamed from: b */
    public static final int f852b = 1;

    /* renamed from: be */
    private static final int f853be = 3;

    /* renamed from: c */
    public static final int f854c = 2;

    /* renamed from: aW */
    private boolean f855aW = true;

    /* renamed from: aX */
    private int f856aX = 0;

    /* renamed from: aY */
    private int f857aY = 0;

    /* renamed from: aZ */
    private int f858aZ = 8;

    /* renamed from: ba */
    private ArrayList<C0288b> f859ba = new ArrayList<>();

    /* renamed from: bb */
    private ArrayList<C0287a> f860bb = new ArrayList<>();

    /* renamed from: bc */
    private ArrayList<C0290f> f861bc = new ArrayList<>();

    /* renamed from: bd */
    private ArrayList<C0290f> f862bd = new ArrayList<>();

    /* renamed from: bf */
    private C0275e f863bf = null;

    @Override // android.support.constraint.solver.widgets.C0289e, android.support.constraint.solver.widgets.ConstraintWidget
    /* renamed from: d */
    public String mo71745d() {
        return "ConstraintTableLayout";
    }

    @Override // android.support.constraint.solver.widgets.C0289e
    /* renamed from: m */
    public boolean mo71756m() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.support.constraint.solver.widgets.d$a */
    /* loaded from: classes3.dex */
    public class C0287a {

        /* renamed from: a */
        ConstraintWidget f864a;

        /* renamed from: b */
        ConstraintWidget f865b;

        /* renamed from: c */
        int f866c;

        C0287a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.support.constraint.solver.widgets.d$b */
    /* loaded from: classes3.dex */
    public class C0288b {

        /* renamed from: a */
        ConstraintWidget f868a;

        /* renamed from: b */
        ConstraintWidget f869b;

        /* renamed from: c */
        int f870c = 1;

        /* renamed from: d */
        int f871d;

        C0288b() {
        }
    }

    public C0286d() {
    }

    public C0286d(int i, int i2, int i3, int i4) {
        super(i, i2, i3, i4);
    }

    public C0286d(int i, int i2) {
        super(i, i2);
    }

    /* renamed from: e */
    public int m71789e() {
        return this.f857aY;
    }

    /* renamed from: f */
    public int m71787f() {
        return this.f856aX;
    }

    /* renamed from: g */
    public int m71785g() {
        return this.f858aZ;
    }

    /* renamed from: h */
    public String m71784h() {
        int size = this.f859ba.size();
        String str = "";
        for (int i = 0; i < size; i++) {
            C0288b bVar = this.f859ba.get(i);
            if (bVar.f870c == 1) {
                str = str + "L";
            } else if (bVar.f870c == 0) {
                str = str + "C";
            } else if (bVar.f870c == 3) {
                str = str + "F";
            } else if (bVar.f870c == 2) {
                str = str + "R";
            }
        }
        return str;
    }

    /* renamed from: a */
    public String m71800a(int i) {
        C0288b bVar = this.f859ba.get(i);
        return bVar.f870c == 1 ? "L" : bVar.f870c == 0 ? "C" : bVar.f870c == 3 ? "F" : bVar.f870c == 2 ? "R" : "!";
    }

    /* renamed from: c */
    public void m71791c(int i) {
        if (this.f855aW && this.f856aX != i) {
            this.f856aX = i;
            m71794aQ();
            m71782l();
        }
    }

    /* renamed from: d */
    public void m71790d(int i) {
        if (!this.f855aW && this.f856aX != i) {
            this.f857aY = i;
            m71793aR();
            m71782l();
        }
    }

    /* renamed from: i */
    public boolean m71783i() {
        return this.f855aW;
    }

    /* renamed from: a */
    public void m71796a(boolean z) {
        this.f855aW = z;
    }

    /* renamed from: e */
    public void m71788e(int i) {
        if (i > 1) {
            this.f858aZ = i;
        }
    }

    /* renamed from: a */
    public void m71799a(int i, int i2) {
        if (i < this.f859ba.size()) {
            this.f859ba.get(i).f870c = i2;
            m71792aS();
        }
    }

    /* renamed from: f */
    public void m71786f(int i) {
        C0288b bVar = this.f859ba.get(i);
        int i2 = bVar.f870c;
        if (i2 == 0) {
            bVar.f870c = 2;
        } else if (i2 == 1) {
            bVar.f870c = 0;
        } else if (i2 == 2) {
            bVar.f870c = 1;
        }
        m71792aS();
    }

    /* renamed from: a */
    public void m71797a(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt == 'L') {
                m71799a(i, 1);
            } else if (charAt == 'C') {
                m71799a(i, 0);
            } else if (charAt == 'F') {
                m71799a(i, 3);
            } else if (charAt == 'R') {
                m71799a(i, 2);
            } else {
                m71799a(i, 0);
            }
        }
    }

    @Override // android.support.constraint.solver.widgets.C0289e
    /* renamed from: j */
    public ArrayList<C0290f> mo71758j() {
        return this.f861bc;
    }

    @Override // android.support.constraint.solver.widgets.C0289e
    /* renamed from: k */
    public ArrayList<C0290f> mo71757k() {
        return this.f862bd;
    }

    @Override // android.support.constraint.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public void mo71753a(C0275e eVar) {
        super.mo71753a(eVar);
        int size = this.f961aV.size();
        if (size != 0) {
            m71782l();
            if (eVar == this.f878aL) {
                int size2 = this.f861bc.size();
                int i = 0;
                while (true) {
                    boolean z = true;
                    if (i >= size2) {
                        break;
                    }
                    C0290f fVar = this.f861bc.get(i);
                    if (m71873av() != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                        z = false;
                    }
                    fVar.m71751a(z);
                    fVar.mo71753a(eVar);
                    i++;
                }
                int size3 = this.f862bd.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    C0290f fVar2 = this.f862bd.get(i2);
                    fVar2.m71751a(m71872aw() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
                    fVar2.mo71753a(eVar);
                }
                for (int i3 = 0; i3 < size; i3++) {
                    this.f961aV.get(i3).mo71753a(eVar);
                }
            }
        }
    }

    /* renamed from: l */
    public void m71782l() {
        int size = this.f961aV.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += this.f961aV.get(i2).m71878aq();
        }
        int i3 = size + i;
        if (this.f855aW) {
            if (this.f856aX == 0) {
                m71791c(1);
            }
            int i4 = this.f856aX;
            int i5 = i3 / i4;
            if (i4 * i5 < i3) {
                i5++;
            }
            if (this.f857aY != i5 || this.f861bc.size() != this.f856aX - 1) {
                this.f857aY = i5;
                m71793aR();
            } else {
                return;
            }
        } else {
            if (this.f857aY == 0) {
                m71790d(1);
            }
            int i6 = this.f857aY;
            int i7 = i3 / i6;
            if (i6 * i7 < i3) {
                i7++;
            }
            if (this.f856aX != i7 || this.f862bd.size() != this.f857aY - 1) {
                this.f856aX = i7;
                m71794aQ();
            } else {
                return;
            }
        }
        m71792aS();
    }

    @Override // android.support.constraint.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public void mo71798a(C0275e eVar, String str) {
        this.f863bf = eVar;
        super.mo71798a(eVar, str);
        m71795aP();
    }

    /* renamed from: aP */
    private void m71795aP() {
        if (this.f863bf != null) {
            int size = this.f861bc.size();
            for (int i = 0; i < size; i++) {
                C0275e eVar = this.f863bf;
                this.f861bc.get(i).mo71798a(eVar, m71934F() + ".VG" + i);
            }
            int size2 = this.f862bd.size();
            for (int i2 = 0; i2 < size2; i2++) {
                C0275e eVar2 = this.f863bf;
                this.f862bd.get(i2).mo71798a(eVar2, m71934F() + ".HG" + i2);
            }
        }
    }

    /* renamed from: aQ */
    private void m71794aQ() {
        this.f859ba.clear();
        float f = 100.0f / this.f856aX;
        ConstraintWidget constraintWidget = this;
        float f2 = f;
        for (int i = 0; i < this.f856aX; i++) {
            C0288b bVar = new C0288b();
            bVar.f868a = constraintWidget;
            if (i < this.f856aX - 1) {
                C0290f fVar = new C0290f();
                fVar.m71754a(1);
                fVar.m71864b(this);
                fVar.m71744d((int) f2);
                f2 += f;
                bVar.f869b = fVar;
                this.f861bc.add(fVar);
            } else {
                bVar.f869b = this;
            }
            constraintWidget = bVar.f869b;
            this.f859ba.add(bVar);
        }
        m71795aP();
    }

    /* renamed from: aR */
    private void m71793aR() {
        this.f860bb.clear();
        float f = 100.0f / this.f857aY;
        ConstraintWidget constraintWidget = this;
        float f2 = f;
        for (int i = 0; i < this.f857aY; i++) {
            C0287a aVar = new C0287a();
            aVar.f864a = constraintWidget;
            if (i < this.f857aY - 1) {
                C0290f fVar = new C0290f();
                fVar.m71754a(0);
                fVar.m71864b(this);
                fVar.m71744d((int) f2);
                f2 += f;
                aVar.f865b = fVar;
                this.f862bd.add(fVar);
            } else {
                aVar.f865b = this;
            }
            constraintWidget = aVar.f865b;
            this.f860bb.add(aVar);
        }
        m71795aP();
    }

    /* renamed from: aS */
    private void m71792aS() {
        int size = this.f961aV.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            ConstraintWidget constraintWidget = this.f961aV.get(i2);
            int aq = i + constraintWidget.m71878aq();
            int i3 = this.f856aX;
            int i4 = aq % i3;
            C0287a aVar = this.f860bb.get(aq / i3);
            C0288b bVar = this.f859ba.get(i4);
            ConstraintWidget constraintWidget2 = bVar.f868a;
            ConstraintWidget constraintWidget3 = bVar.f869b;
            ConstraintWidget constraintWidget4 = aVar.f864a;
            ConstraintWidget constraintWidget5 = aVar.f865b;
            constraintWidget.mo71752a(ConstraintAnchor.Type.LEFT).m71965a(constraintWidget2.mo71752a(ConstraintAnchor.Type.LEFT), this.f858aZ);
            if (constraintWidget3 instanceof C0290f) {
                constraintWidget.mo71752a(ConstraintAnchor.Type.RIGHT).m71965a(constraintWidget3.mo71752a(ConstraintAnchor.Type.LEFT), this.f858aZ);
            } else {
                constraintWidget.mo71752a(ConstraintAnchor.Type.RIGHT).m71965a(constraintWidget3.mo71752a(ConstraintAnchor.Type.RIGHT), this.f858aZ);
            }
            int i5 = bVar.f870c;
            if (i5 == 1) {
                constraintWidget.mo71752a(ConstraintAnchor.Type.LEFT).m71967a(ConstraintAnchor.Strength.STRONG);
                constraintWidget.mo71752a(ConstraintAnchor.Type.RIGHT).m71967a(ConstraintAnchor.Strength.WEAK);
            } else if (i5 == 2) {
                constraintWidget.mo71752a(ConstraintAnchor.Type.LEFT).m71967a(ConstraintAnchor.Strength.WEAK);
                constraintWidget.mo71752a(ConstraintAnchor.Type.RIGHT).m71967a(ConstraintAnchor.Strength.STRONG);
            } else if (i5 == 3) {
                constraintWidget.m71898a(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            }
            constraintWidget.mo71752a(ConstraintAnchor.Type.TOP).m71965a(constraintWidget4.mo71752a(ConstraintAnchor.Type.TOP), this.f858aZ);
            if (constraintWidget5 instanceof C0290f) {
                constraintWidget.mo71752a(ConstraintAnchor.Type.BOTTOM).m71965a(constraintWidget5.mo71752a(ConstraintAnchor.Type.TOP), this.f858aZ);
            } else {
                constraintWidget.mo71752a(ConstraintAnchor.Type.BOTTOM).m71965a(constraintWidget5.mo71752a(ConstraintAnchor.Type.BOTTOM), this.f858aZ);
            }
            i = aq + 1;
        }
    }

    @Override // android.support.constraint.solver.widgets.ConstraintWidget
    /* renamed from: b */
    public void mo71747b(C0275e eVar) {
        super.mo71747b(eVar);
        if (eVar == this.f878aL) {
            int size = this.f861bc.size();
            for (int i = 0; i < size; i++) {
                this.f861bc.get(i).mo71747b(eVar);
            }
            int size2 = this.f862bd.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.f862bd.get(i2).mo71747b(eVar);
            }
        }
    }

    /* renamed from: n */
    public void m71781n() {
        int size = this.f861bc.size();
        for (int i = 0; i < size; i++) {
            this.f861bc.get(i).m71732l();
        }
        int size2 = this.f862bd.size();
        for (int i2 = 0; i2 < size2; i2++) {
            this.f862bd.get(i2).m71732l();
        }
    }
}
