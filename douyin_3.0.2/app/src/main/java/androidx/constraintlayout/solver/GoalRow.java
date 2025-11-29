package androidx.constraintlayout.solver;

/* renamed from: androidx.constraintlayout.solver.d */
/* loaded from: classes.dex */
public class GoalRow extends ArrayRow {
    public GoalRow(Cache cVar) {
        super(cVar);
    }

    @Override // androidx.constraintlayout.solver.ArrayRow, androidx.constraintlayout.solver.LinearSystem.AbstractC0302a
    /* renamed from: d */
    public void mo37054d(SolverVariable solverVariable) {
        super.mo37054d(solverVariable);
        solverVariable.f1934r--;
    }
}
