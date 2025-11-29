package android.support.constraint.p012a.p013a;

import android.support.constraint.p012a.LinearSystem;
import android.support.constraint.p012a.Metrics;
import android.support.constraint.p012a.p013a.ConstraintAnchor;
import android.support.constraint.p012a.p013a.ConstraintWidget;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: android.support.constraint.a.a.g */
/* loaded from: classes.dex */
public class ConstraintWidgetContainer extends WidgetContainer {

    /* renamed from: aB */
    private Snapshot f388aB;

    /* renamed from: aj */
    int f393aj;

    /* renamed from: ak */
    int f394ak;

    /* renamed from: al */
    int f395al;

    /* renamed from: am */
    int f396am;

    /* renamed from: aA */
    private boolean f387aA = false;

    /* renamed from: ai */
    protected LinearSystem f392ai = new LinearSystem();

    /* renamed from: an */
    int f397an = 0;

    /* renamed from: ao */
    int f398ao = 0;

    /* renamed from: ap */
    ChainHead[] f399ap = new ChainHead[4];

    /* renamed from: aq */
    ChainHead[] f400aq = new ChainHead[4];

    /* renamed from: ar */
    public List<ConstraintWidgetGroup> f401ar = new ArrayList();

    /* renamed from: as */
    public boolean f402as = false;

    /* renamed from: at */
    public boolean f403at = false;

    /* renamed from: au */
    public boolean f404au = false;

    /* renamed from: av */
    public int f405av = 0;

    /* renamed from: aw */
    public int f406aw = 0;

    /* renamed from: aC */
    private int f389aC = 7;

    /* renamed from: ax */
    public boolean f407ax = false;

    /* renamed from: aD */
    private boolean f390aD = false;

    /* renamed from: aE */
    private boolean f391aE = false;

    /* renamed from: ay */
    int f408ay = 0;

    /* renamed from: S */
    public boolean m25981S() {
        return false;
    }

    /* renamed from: a */
    public void m25976a(Metrics fVar) {
        this.f392ai.m25883a(fVar);
    }

    /* renamed from: a */
    public void m25979a(int i) {
        this.f389aC = i;
    }

    /* renamed from: J */
    public int m25989J() {
        return this.f389aC;
    }

    /* renamed from: u */
    public boolean m25970u(int i) {
        return (this.f389aC & i) == i;
    }

    @Override // android.support.constraint.p012a.p013a.WidgetContainer, android.support.constraint.p012a.p013a.ConstraintWidget
    /* renamed from: f */
    public void mo25913f() {
        this.f392ai.m25875b();
        this.f393aj = 0;
        this.f395al = 0;
        this.f394ak = 0;
        this.f396am = 0;
        this.f401ar.clear();
        this.f407ax = false;
        super.mo25913f();
    }

    /* renamed from: K */
    public boolean m25988K() {
        return this.f390aD;
    }

    /* renamed from: L */
    public boolean m25987L() {
        return this.f391aE;
    }

    /* renamed from: d */
    public boolean m25973d(LinearSystem eVar) {
        mo25957a(eVar);
        int size = this.f459az.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget fVar = this.f459az.get(i);
            if (fVar instanceof ConstraintWidgetContainer) {
                ConstraintWidget.EnumC0050a aVar = fVar.f310C[0];
                ConstraintWidget.EnumC0050a aVar2 = fVar.f310C[1];
                if (aVar == ConstraintWidget.EnumC0050a.WRAP_CONTENT) {
                    fVar.m26050a(ConstraintWidget.EnumC0050a.FIXED);
                }
                if (aVar2 == ConstraintWidget.EnumC0050a.WRAP_CONTENT) {
                    fVar.m26040b(ConstraintWidget.EnumC0050a.FIXED);
                }
                fVar.mo25957a(eVar);
                if (aVar == ConstraintWidget.EnumC0050a.WRAP_CONTENT) {
                    fVar.m26050a(aVar);
                }
                if (aVar2 == ConstraintWidget.EnumC0050a.WRAP_CONTENT) {
                    fVar.m26040b(aVar2);
                }
            } else {
                Optimizer.m25945a(this, eVar, fVar);
                fVar.mo25957a(eVar);
            }
        }
        if (this.f397an > 0) {
            Chain.m26084a(this, eVar, 0);
        }
        if (this.f398ao > 0) {
            Chain.m26084a(this, eVar, 1);
        }
        return true;
    }

    /* renamed from: a */
    public void m25977a(LinearSystem eVar, boolean[] zArr) {
        zArr[2] = false;
        mo25955c(eVar);
        int size = this.f459az.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget fVar = this.f459az.get(i);
            fVar.mo25955c(eVar);
            if (fVar.f310C[0] == ConstraintWidget.EnumC0050a.MATCH_CONSTRAINT && fVar.m26005p() < fVar.m26003q()) {
                zArr[2] = true;
            }
            if (fVar.f310C[1] == ConstraintWidget.EnumC0050a.MATCH_CONSTRAINT && fVar.m26001r() < fVar.m25999s()) {
                zArr[2] = true;
            }
        }
    }

    /* renamed from: a */
    public void m25975a(boolean z) {
        this.f387aA = z;
    }

    /* renamed from: M */
    public boolean m25986M() {
        return this.f387aA;
    }

    @Override // android.support.constraint.p012a.p013a.ConstraintWidget
    /* renamed from: b */
    public void mo25956b(int i) {
        super.mo25956b(i);
        int size = this.f459az.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f459az.get(i2).mo25956b(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01e2  */
    /* JADX WARN: Type inference failed for: r8v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // android.support.constraint.p012a.p013a.WidgetContainer
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo25920N() {
        /*
            Method dump skipped, instructions count: 853
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.p012a.p013a.ConstraintWidgetContainer.mo25920N():void");
    }

    /* renamed from: O */
    public void m25985O() {
        m25983Q();
        mo25956b(this.f389aC);
    }

    /* renamed from: P */
    public void m25984P() {
        ResolutionAnchor a = mo25958a(ConstraintAnchor.EnumC0048c.LEFT).m26079a();
        ResolutionAnchor a2 = mo25958a(ConstraintAnchor.EnumC0048c.TOP).m26079a();
        a.m25942a((ResolutionAnchor) null, 0.0f);
        a2.m25942a((ResolutionAnchor) null, 0.0f);
    }

    /* renamed from: f */
    public void m25971f(int i, int i2) {
        if (!(this.f310C[0] == ConstraintWidget.EnumC0050a.WRAP_CONTENT || this.f356c == null)) {
            this.f356c.m25933a(i);
        }
        if (this.f310C[1] != ConstraintWidget.EnumC0050a.WRAP_CONTENT && this.f357d != null) {
            this.f357d.m25933a(i2);
        }
    }

    /* renamed from: Q */
    public void m25983Q() {
        int size = this.f459az.size();
        mo26043b();
        for (int i = 0; i < size; i++) {
            this.f459az.get(i).mo26043b();
        }
    }

    /* renamed from: R */
    public void m25982R() {
        if (!m25970u(8)) {
            mo25956b(this.f389aC);
        }
        m25984P();
    }

    /* renamed from: V */
    private void m25980V() {
        this.f397an = 0;
        this.f398ao = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m25978a(ConstraintWidget fVar, int i) {
        if (i == 0) {
            m25974d(fVar);
        } else if (i == 1) {
            m25972e(fVar);
        }
    }

    /* renamed from: d */
    private void m25974d(ConstraintWidget fVar) {
        int i = this.f397an + 1;
        ChainHead[] dVarArr = this.f400aq;
        if (i >= dVarArr.length) {
            this.f400aq = (ChainHead[]) Arrays.copyOf(dVarArr, dVarArr.length * 2);
        }
        this.f400aq[this.f397an] = new ChainHead(fVar, 0, m25986M());
        this.f397an++;
    }

    /* renamed from: e */
    private void m25972e(ConstraintWidget fVar) {
        int i = this.f398ao + 1;
        ChainHead[] dVarArr = this.f399ap;
        if (i >= dVarArr.length) {
            this.f399ap = (ChainHead[]) Arrays.copyOf(dVarArr, dVarArr.length * 2);
        }
        this.f399ap[this.f398ao] = new ChainHead(fVar, 1, m25986M());
        this.f398ao++;
    }
}
