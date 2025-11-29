package cd;

import android.support.constraint.solver.SolverVariable;

/* renamed from: cd.̗̗̙̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public /* synthetic */ class C22899 {

    /* renamed from: ̗̖̖̖̗̙  reason: not valid java name and contains not printable characters */
    public static final /* synthetic */ int[] f69555 = new int[SolverVariable.Type.values().length];

    static {
        try {
            f69555[SolverVariable.Type.UNRESTRICTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f69555[SolverVariable.Type.CONSTANT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f69555[SolverVariable.Type.SLACK.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f69555[SolverVariable.Type.ERROR.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f69555[SolverVariable.Type.UNKNOWN.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
