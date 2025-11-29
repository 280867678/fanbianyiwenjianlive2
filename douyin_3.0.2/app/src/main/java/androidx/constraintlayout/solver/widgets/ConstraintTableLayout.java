package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* renamed from: androidx.constraintlayout.solver.widgets.e */
/* loaded from: classes.dex */
public class ConstraintTableLayout extends ConstraintWidgetContainer {

    /* renamed from: a */
    public static final int f2171a = 0;

    /* renamed from: b */
    public static final int f2172b = 1;

    /* renamed from: br */
    private static final int f2173br = 3;

    /* renamed from: c */
    public static final int f2174c = 2;

    /* renamed from: bj */
    private boolean f2175bj = true;

    /* renamed from: bk */
    private int f2176bk = 0;

    /* renamed from: bl */
    private int f2177bl = 0;

    /* renamed from: bm */
    private int f2178bm = 8;

    /* renamed from: bn */
    private ArrayList<C0308b> f2179bn = new ArrayList<>();

    /* renamed from: bo */
    private ArrayList<C0307a> f2180bo = new ArrayList<>();

    /* renamed from: bp */
    private ArrayList<Guideline> f2181bp = new ArrayList<>();

    /* renamed from: bq */
    private ArrayList<Guideline> f2182bq = new ArrayList<>();

    /* renamed from: bs */
    private LinearSystem f2183bs = null;

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer, androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: c_ */
    public String mo36790c_() {
        return "ConstraintTableLayout";
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer
    /* renamed from: m */
    public boolean mo36808m() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConstraintTableLayout.java */
    /* renamed from: androidx.constraintlayout.solver.widgets.e$a */
    /* loaded from: classes.dex */
    public class C0307a {

        /* renamed from: a */
        ConstraintWidget f2184a;

        /* renamed from: b */
        ConstraintWidget f2185b;

        /* renamed from: c */
        int f2186c;

        C0307a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConstraintTableLayout.java */
    /* renamed from: androidx.constraintlayout.solver.widgets.e$b */
    /* loaded from: classes.dex */
    public class C0308b {

        /* renamed from: a */
        ConstraintWidget f2188a;

        /* renamed from: b */
        ConstraintWidget f2189b;

        /* renamed from: c */
        int f2190c = 1;

        /* renamed from: d */
        int f2191d;

        C0308b() {
        }
    }

    public ConstraintTableLayout() {
    }

    public ConstraintTableLayout(int i, int i2, int i3, int i4) {
        super(i, i2, i3, i4);
    }

    public ConstraintTableLayout(int i, int i2) {
        super(i, i2);
    }

    /* renamed from: e */
    public int m36842e() {
        return this.f2177bl;
    }

    /* renamed from: f */
    public int m36840f() {
        return this.f2176bk;
    }

    /* renamed from: g */
    public int m36838g() {
        return this.f2178bm;
    }

    /* renamed from: h */
    public String m36837h() {
        int size = this.f2179bn.size();
        String str = "";
        for (int i = 0; i < size; i++) {
            C0308b bVar = this.f2179bn.get(i);
            if (bVar.f2190c == 1) {
                str = str + "L";
            } else if (bVar.f2190c == 0) {
                str = str + "C";
            } else if (bVar.f2190c == 3) {
                str = str + "F";
            } else if (bVar.f2190c == 2) {
                str = str + "R";
            }
        }
        return str;
    }

    /* renamed from: a */
    public String m36853a(int i) {
        C0308b bVar = this.f2179bn.get(i);
        return bVar.f2190c == 1 ? "L" : bVar.f2190c == 0 ? "C" : bVar.f2190c == 3 ? "F" : bVar.f2190c == 2 ? "R" : "!";
    }

    /* renamed from: c */
    public void m36844c(int i) {
        if (this.f2175bj && this.f2176bk != i) {
            this.f2176bk = i;
            m36847aR();
            m36835l();
        }
    }

    /* renamed from: d */
    public void m36843d(int i) {
        if (!this.f2175bj && this.f2176bk != i) {
            this.f2177bl = i;
            m36846aS();
            m36835l();
        }
    }

    /* renamed from: i */
    public boolean m36836i() {
        return this.f2175bj;
    }

    /* renamed from: a */
    public void m36849a(boolean z) {
        this.f2175bj = z;
    }

    /* renamed from: e */
    public void m36841e(int i) {
        if (i > 1) {
            this.f2178bm = i;
        }
    }

    /* renamed from: a */
    public void m36852a(int i, int i2) {
        if (i < this.f2179bn.size()) {
            this.f2179bn.get(i).f2190c = i2;
            m36845aT();
        }
    }

    /* renamed from: f */
    public void m36839f(int i) {
        C0308b bVar = this.f2179bn.get(i);
        switch (bVar.f2190c) {
            case 0:
                bVar.f2190c = 2;
                break;
            case 1:
                bVar.f2190c = 0;
                break;
            case 2:
                bVar.f2190c = 1;
                break;
        }
        m36845aT();
    }

    /* renamed from: a */
    public void m36850a(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt == 'L') {
                m36852a(i, 1);
            } else if (charAt == 'C') {
                m36852a(i, 0);
            } else if (charAt == 'F') {
                m36852a(i, 3);
            } else if (charAt == 'R') {
                m36852a(i, 2);
            } else {
                m36852a(i, 0);
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer
    /* renamed from: j */
    public ArrayList<Guideline> mo36811j() {
        return this.f2181bp;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer
    /* renamed from: k */
    public ArrayList<Guideline> mo36809k() {
        return this.f2182bq;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public void mo36798a(LinearSystem eVar) {
        super.mo36798a(eVar);
        int size = this.f2300bi.size();
        if (size != 0) {
            m36835l();
            if (eVar == this.f2198aR) {
                int size2 = this.f2181bp.size();
                int i = 0;
                while (true) {
                    boolean z = true;
                    if (i >= size2) {
                        break;
                    }
                    Guideline hVar = this.f2181bp.get(i);
                    if (m36941av() != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                        z = false;
                    }
                    hVar.m36796a(z);
                    hVar.mo36798a(eVar);
                    i++;
                }
                int size3 = this.f2182bq.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    Guideline hVar2 = this.f2182bq.get(i2);
                    hVar2.m36796a(m36940aw() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
                    hVar2.mo36798a(eVar);
                }
                for (int i3 = 0; i3 < size; i3++) {
                    this.f2300bi.get(i3).mo36798a(eVar);
                }
            }
        }
    }

    /* renamed from: l */
    public void m36835l() {
        int size = this.f2300bi.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += this.f2300bi.get(i2).m36946aq();
        }
        int i3 = size + i;
        if (this.f2175bj) {
            if (this.f2176bk == 0) {
                m36844c(1);
            }
            int i4 = this.f2176bk;
            int i5 = i3 / i4;
            if (i4 * i5 < i3) {
                i5++;
            }
            if (this.f2177bl != i5 || this.f2181bp.size() != this.f2176bk - 1) {
                this.f2177bl = i5;
                m36846aS();
            } else {
                return;
            }
        } else {
            if (this.f2177bl == 0) {
                m36843d(1);
            }
            int i6 = this.f2177bl;
            int i7 = i3 / i6;
            if (i6 * i7 < i3) {
                i7++;
            }
            if (this.f2176bk != i7 || this.f2182bq.size() != this.f2177bl - 1) {
                this.f2176bk = i7;
                m36847aR();
            } else {
                return;
            }
        }
        m36845aT();
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public void mo36851a(LinearSystem eVar, String str) {
        this.f2183bs = eVar;
        super.mo36851a(eVar, str);
        m36848aQ();
    }

    /* renamed from: aQ */
    private void m36848aQ() {
        if (this.f2183bs != null) {
            int size = this.f2181bp.size();
            for (int i = 0; i < size; i++) {
                LinearSystem eVar = this.f2183bs;
                this.f2181bp.get(i).mo36851a(eVar, m37004F() + ".VG" + i);
            }
            int size2 = this.f2182bq.size();
            for (int i2 = 0; i2 < size2; i2++) {
                LinearSystem eVar2 = this.f2183bs;
                this.f2182bq.get(i2).mo36851a(eVar2, m37004F() + ".HG" + i2);
            }
        }
    }

    /* renamed from: aR */
    private void m36847aR() {
        this.f2179bn.clear();
        float f = 100.0f / this.f2176bk;
        ConstraintWidget constraintWidget = this;
        float f2 = f;
        for (int i = 0; i < this.f2176bk; i++) {
            C0308b bVar = new C0308b();
            bVar.f2188a = constraintWidget;
            if (i < this.f2176bk - 1) {
                Guideline hVar = new Guideline();
                hVar.m36799a(1);
                hVar.m36932b(this);
                hVar.m36789d((int) f2);
                f2 += f;
                bVar.f2189b = hVar;
                this.f2181bp.add(hVar);
            } else {
                bVar.f2189b = this;
            }
            constraintWidget = bVar.f2189b;
            this.f2179bn.add(bVar);
        }
        m36848aQ();
    }

    /* renamed from: aS */
    private void m36846aS() {
        this.f2180bo.clear();
        float f = 100.0f / this.f2177bl;
        ConstraintWidget constraintWidget = this;
        float f2 = f;
        for (int i = 0; i < this.f2177bl; i++) {
            C0307a aVar = new C0307a();
            aVar.f2184a = constraintWidget;
            if (i < this.f2177bl - 1) {
                Guideline hVar = new Guideline();
                hVar.m36799a(0);
                hVar.m36932b(this);
                hVar.m36789d((int) f2);
                f2 += f;
                aVar.f2185b = hVar;
                this.f2182bq.add(hVar);
            } else {
                aVar.f2185b = this;
            }
            constraintWidget = aVar.f2185b;
            this.f2180bo.add(aVar);
        }
        m36848aQ();
    }

    /* renamed from: aT */
    private void m36845aT() {
        int size = this.f2300bi.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            ConstraintWidget constraintWidget = this.f2300bi.get(i2);
            int aq = i + constraintWidget.m36946aq();
            int i3 = this.f2176bk;
            int i4 = aq % i3;
            C0307a aVar = this.f2180bo.get(aq / i3);
            C0308b bVar = this.f2179bn.get(i4);
            ConstraintWidget constraintWidget2 = bVar.f2188a;
            ConstraintWidget constraintWidget3 = bVar.f2189b;
            ConstraintWidget constraintWidget4 = aVar.f2184a;
            ConstraintWidget constraintWidget5 = aVar.f2185b;
            constraintWidget.mo36797a(ConstraintAnchor.Type.LEFT).m37039a(constraintWidget2.mo36797a(ConstraintAnchor.Type.LEFT), this.f2178bm);
            if (constraintWidget3 instanceof Guideline) {
                constraintWidget.mo36797a(ConstraintAnchor.Type.RIGHT).m37039a(constraintWidget3.mo36797a(ConstraintAnchor.Type.LEFT), this.f2178bm);
            } else {
                constraintWidget.mo36797a(ConstraintAnchor.Type.RIGHT).m37039a(constraintWidget3.mo36797a(ConstraintAnchor.Type.RIGHT), this.f2178bm);
            }
            switch (bVar.f2190c) {
                case 1:
                    constraintWidget.mo36797a(ConstraintAnchor.Type.LEFT).m37041a(ConstraintAnchor.Strength.STRONG);
                    constraintWidget.mo36797a(ConstraintAnchor.Type.RIGHT).m37041a(ConstraintAnchor.Strength.WEAK);
                    break;
                case 2:
                    constraintWidget.mo36797a(ConstraintAnchor.Type.LEFT).m37041a(ConstraintAnchor.Strength.WEAK);
                    constraintWidget.mo36797a(ConstraintAnchor.Type.RIGHT).m37041a(ConstraintAnchor.Strength.STRONG);
                    break;
                case 3:
                    constraintWidget.m36966a(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                    break;
            }
            constraintWidget.mo36797a(ConstraintAnchor.Type.TOP).m37039a(constraintWidget4.mo36797a(ConstraintAnchor.Type.TOP), this.f2178bm);
            if (constraintWidget5 instanceof Guideline) {
                constraintWidget.mo36797a(ConstraintAnchor.Type.BOTTOM).m37039a(constraintWidget5.mo36797a(ConstraintAnchor.Type.TOP), this.f2178bm);
            } else {
                constraintWidget.mo36797a(ConstraintAnchor.Type.BOTTOM).m37039a(constraintWidget5.mo36797a(ConstraintAnchor.Type.BOTTOM), this.f2178bm);
            }
            i = aq + 1;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: b */
    public void mo36792b(LinearSystem eVar) {
        super.mo36792b(eVar);
        if (eVar == this.f2198aR) {
            int size = this.f2181bp.size();
            for (int i = 0; i < size; i++) {
                this.f2181bp.get(i).mo36792b(eVar);
            }
            int size2 = this.f2182bq.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.f2182bq.get(i2).mo36792b(eVar);
            }
        }
    }

    /* renamed from: n */
    public void m36834n() {
        int size = this.f2181bp.size();
        for (int i = 0; i < size; i++) {
            this.f2181bp.get(i).m36777l();
        }
        int size2 = this.f2182bq.size();
        for (int i2 = 0; i2 < size2; i2++) {
            this.f2182bq.get(i2).m36777l();
        }
    }
}
