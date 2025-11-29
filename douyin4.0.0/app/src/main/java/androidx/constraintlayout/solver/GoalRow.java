package androidx.constraintlayout.solver;

/* renamed from: androidx.constraintlayout.solver.d */
/* loaded from: classes.dex */
public class GoalRow extends ArrayRow {
    public GoalRow(Cache cVar) {
        super(cVar);
    }

    @Override // androidx.constraintlayout.solver.ArrayRow, androidx.constraintlayout.solver.LinearSystem.AbstractC0381a
    /* renamed from: d */
    public void mo41350d(SolverVariable solverVariable) {
        super.mo41350d(solverVariable);
        solverVariable.f2722v--;
    }
}
