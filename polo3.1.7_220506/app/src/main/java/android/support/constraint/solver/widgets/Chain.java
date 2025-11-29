package android.support.constraint.solver.widgets;

import android.support.constraint.solver.ArrayRow;
import android.support.constraint.solver.LinearSystem;
import android.support.constraint.solver.SolverVariable;
import android.support.constraint.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class Chain {
    public static final boolean DEBUG = false;

    public static void applyChainConstraints(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, int i) {
        int i2;
        ChainHead[] chainHeadArr;
        int i3;
        if (i == 0) {
            int i4 = constraintWidgetContainer.mHorizontalChainsSize;
            chainHeadArr = constraintWidgetContainer.mHorizontalChainsArray;
            i2 = i4;
            i3 = 0;
        } else {
            i3 = 2;
            i2 = constraintWidgetContainer.mVerticalChainsSize;
            chainHeadArr = constraintWidgetContainer.mVerticalChainsArray;
        }
        for (int i5 = 0; i5 < i2; i5++) {
            ChainHead chainHead = chainHeadArr[i5];
            chainHead.define();
            if (!constraintWidgetContainer.optimizeFor(4)) {
                applyChainConstraints(constraintWidgetContainer, linearSystem, i, i3, chainHead);
            } else if (!Optimizer.applyChainOptimized(constraintWidgetContainer, linearSystem, i, i3, chainHead)) {
                applyChainConstraints(constraintWidgetContainer, linearSystem, i, i3, chainHead);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
        if (r2.mHorizontalChainStyle == 2) goto L_0x004a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0048, code lost:
        if (r2.mVerticalChainStyle == 2) goto L_0x004a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004a, code lost:
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x004c, code lost:
        r5 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0367 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0188  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void applyChainConstraints(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, int i, int i2, ChainHead chainHead) {
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList<ConstraintWidget> arrayList;
        SolverVariable solverVariable;
        ConstraintWidget constraintWidget;
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        ConstraintAnchor constraintAnchor3;
        int i3;
        int i4;
        SolverVariable solverVariable2;
        SolverVariable solverVariable3;
        ConstraintAnchor constraintAnchor4;
        SolverVariable solverVariable4;
        SolverVariable solverVariable5;
        ConstraintAnchor constraintAnchor5;
        float f;
        int size;
        int i5;
        int i6;
        ConstraintWidget constraintWidget2 = chainHead.mFirst;
        ConstraintWidget constraintWidget3 = chainHead.mLast;
        ConstraintWidget constraintWidget4 = chainHead.mFirstVisibleWidget;
        ConstraintWidget constraintWidget5 = chainHead.mLastVisibleWidget;
        ConstraintWidget constraintWidget6 = chainHead.mHead;
        float f2 = chainHead.mTotalWeight;
        ConstraintWidget constraintWidget7 = chainHead.mFirstMatchConstraintWidget;
        ConstraintWidget constraintWidget8 = chainHead.mLastMatchConstraintWidget;
        boolean z4 = constraintWidgetContainer.mListDimensionBehaviors[i] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (i == 0) {
            z3 = constraintWidget6.mHorizontalChainStyle == 0;
            z = constraintWidget6.mHorizontalChainStyle == 1;
        } else {
            z3 = constraintWidget6.mVerticalChainStyle == 0;
            z = constraintWidget6.mVerticalChainStyle == 1;
        }
        ConstraintWidget constraintWidget9 = constraintWidget2;
        boolean z5 = false;
        while (true) {
            ConstraintWidget constraintWidget10 = null;
            if (z5) {
                break;
            }
            ConstraintAnchor constraintAnchor6 = constraintWidget9.mListAnchors[i2];
            int i7 = (z4 || z2) ? 1 : 4;
            int margin = constraintAnchor6.getMargin();
            ConstraintAnchor constraintAnchor7 = constraintAnchor6.mTarget;
            if (!(constraintAnchor7 == null || constraintWidget9 == constraintWidget2)) {
                margin += constraintAnchor7.getMargin();
            }
            if (z2 && constraintWidget9 != constraintWidget2 && constraintWidget9 != constraintWidget4) {
                f2 = f2;
                z5 = z5;
                i7 = 6;
            } else if (!z3 || !z4) {
                f2 = f2;
                z5 = z5;
            } else {
                f2 = f2;
                z5 = z5;
                i7 = 4;
            }
            ConstraintAnchor constraintAnchor8 = constraintAnchor6.mTarget;
            if (constraintAnchor8 != null) {
                if (constraintWidget9 == constraintWidget4) {
                    z3 = z3;
                    constraintWidget6 = constraintWidget6;
                    linearSystem.addGreaterThan(constraintAnchor6.mSolverVariable, constraintAnchor8.mSolverVariable, margin, 5);
                } else {
                    constraintWidget6 = constraintWidget6;
                    z3 = z3;
                    linearSystem.addGreaterThan(constraintAnchor6.mSolverVariable, constraintAnchor8.mSolverVariable, margin, 6);
                }
                linearSystem.addEquality(constraintAnchor6.mSolverVariable, constraintAnchor6.mTarget.mSolverVariable, margin, i7);
            } else {
                constraintWidget6 = constraintWidget6;
                z3 = z3;
            }
            if (z4) {
                if (constraintWidget9.getVisibility() == 8 || constraintWidget9.mListDimensionBehaviors[i] != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i6 = 0;
                } else {
                    ConstraintAnchor[] constraintAnchorArr = constraintWidget9.mListAnchors;
                    i6 = 0;
                    linearSystem.addGreaterThan(constraintAnchorArr[i2 + 1].mSolverVariable, constraintAnchorArr[i2].mSolverVariable, 0, 5);
                }
                linearSystem.addGreaterThan(constraintWidget9.mListAnchors[i2].mSolverVariable, constraintWidgetContainer.mListAnchors[i2].mSolverVariable, i6, 6);
            }
            ConstraintAnchor constraintAnchor9 = constraintWidget9.mListAnchors[i2 + 1].mTarget;
            if (constraintAnchor9 != null) {
                ConstraintWidget constraintWidget11 = constraintAnchor9.mOwner;
                ConstraintAnchor[] constraintAnchorArr2 = constraintWidget11.mListAnchors;
                if (constraintAnchorArr2[i2].mTarget != null && constraintAnchorArr2[i2].mTarget.mOwner == constraintWidget9) {
                    constraintWidget10 = constraintWidget11;
                }
            }
            if (constraintWidget10 != null) {
                constraintWidget9 = constraintWidget10;
            } else {
                z5 = true;
            }
        }
        if (constraintWidget5 != null) {
            ConstraintAnchor[] constraintAnchorArr3 = constraintWidget3.mListAnchors;
            int i8 = i2 + 1;
            if (constraintAnchorArr3[i8].mTarget != null) {
                ConstraintAnchor constraintAnchor10 = constraintWidget5.mListAnchors[i8];
                linearSystem.addLowerThan(constraintAnchor10.mSolverVariable, constraintAnchorArr3[i8].mTarget.mSolverVariable, -constraintAnchor10.getMargin(), 5);
                if (z4) {
                    int i9 = i2 + 1;
                    SolverVariable solverVariable6 = constraintWidgetContainer.mListAnchors[i9].mSolverVariable;
                    ConstraintAnchor[] constraintAnchorArr4 = constraintWidget3.mListAnchors;
                    linearSystem.addGreaterThan(solverVariable6, constraintAnchorArr4[i9].mSolverVariable, constraintAnchorArr4[i9].getMargin(), 6);
                }
                arrayList = chainHead.mWeightedMatchConstraintsWidgets;
                if (arrayList != null && (size = arrayList.size()) > 1) {
                    float f3 = (chainHead.mHasUndefinedWeights || chainHead.mHasComplexMatchWeights) ? f2 : chainHead.mWidgetsMatchCount;
                    float f4 = 0.0f;
                    ConstraintWidget constraintWidget12 = null;
                    i5 = 0;
                    float f5 = 0.0f;
                    while (i5 < size) {
                        ConstraintWidget constraintWidget13 = arrayList.get(i5);
                        float f6 = constraintWidget13.mWeight[i];
                        if (f6 < f4) {
                            if (chainHead.mHasComplexMatchWeights) {
                                ConstraintAnchor[] constraintAnchorArr5 = constraintWidget13.mListAnchors;
                                linearSystem.addEquality(constraintAnchorArr5[i2 + 1].mSolverVariable, constraintAnchorArr5[i2].mSolverVariable, 0, 4);
                                arrayList = arrayList;
                                size = size;
                                i5++;
                                f4 = 0.0f;
                            } else {
                                f6 = 1.0f;
                                f4 = 0.0f;
                            }
                        }
                        if (f6 == f4) {
                            ConstraintAnchor[] constraintAnchorArr6 = constraintWidget13.mListAnchors;
                            linearSystem.addEquality(constraintAnchorArr6[i2 + 1].mSolverVariable, constraintAnchorArr6[i2].mSolverVariable, 0, 6);
                            arrayList = arrayList;
                            size = size;
                            i5++;
                            f4 = 0.0f;
                        } else {
                            if (constraintWidget12 != null) {
                                ConstraintAnchor[] constraintAnchorArr7 = constraintWidget12.mListAnchors;
                                SolverVariable solverVariable7 = constraintAnchorArr7[i2].mSolverVariable;
                                int i10 = i2 + 1;
                                SolverVariable solverVariable8 = constraintAnchorArr7[i10].mSolverVariable;
                                ConstraintAnchor[] constraintAnchorArr8 = constraintWidget13.mListAnchors;
                                arrayList = arrayList;
                                SolverVariable solverVariable9 = constraintAnchorArr8[i2].mSolverVariable;
                                SolverVariable solverVariable10 = constraintAnchorArr8[i10].mSolverVariable;
                                size = size;
                                ArrayRow createRow = linearSystem.createRow();
                                createRow.createRowEqualMatchDimensions(f5, f3, f6, solverVariable7, solverVariable8, solverVariable9, solverVariable10);
                                linearSystem.addConstraint(createRow);
                            } else {
                                arrayList = arrayList;
                                size = size;
                            }
                            f5 = f6;
                            constraintWidget12 = constraintWidget13;
                            i5++;
                            f4 = 0.0f;
                        }
                    }
                }
                if (constraintWidget4 == null && (constraintWidget4 == constraintWidget5 || z2)) {
                    ConstraintAnchor[] constraintAnchorArr9 = constraintWidget2.mListAnchors;
                    ConstraintAnchor constraintAnchor11 = constraintAnchorArr9[i2];
                    int i11 = i2 + 1;
                    ConstraintAnchor constraintAnchor12 = constraintWidget3.mListAnchors[i11];
                    SolverVariable solverVariable11 = constraintAnchorArr9[i2].mTarget != null ? constraintAnchorArr9[i2].mTarget.mSolverVariable : null;
                    ConstraintAnchor[] constraintAnchorArr10 = constraintWidget3.mListAnchors;
                    SolverVariable solverVariable12 = constraintAnchorArr10[i11].mTarget != null ? constraintAnchorArr10[i11].mTarget.mSolverVariable : null;
                    if (constraintWidget4 == constraintWidget5) {
                        ConstraintAnchor[] constraintAnchorArr11 = constraintWidget4.mListAnchors;
                        constraintAnchor11 = constraintAnchorArr11[i2];
                        constraintAnchor12 = constraintAnchorArr11[i11];
                    }
                    if (!(solverVariable11 == null || solverVariable12 == null)) {
                        if (i == 0) {
                            f = constraintWidget6.mHorizontalBiasPercent;
                        } else {
                            f = constraintWidget6.mVerticalBiasPercent;
                        }
                        linearSystem.addCentering(constraintAnchor11.mSolverVariable, solverVariable11, constraintAnchor11.getMargin(), f, solverVariable12, constraintAnchor12.mSolverVariable, constraintAnchor12.getMargin(), 5);
                    }
                } else if (z3 || constraintWidget4 == null) {
                    int i12 = 8;
                    if (z && constraintWidget4 != null) {
                        int i13 = chainHead.mWidgetsMatchCount;
                        boolean z6 = i13 <= 0 && chainHead.mWidgetsCount == i13;
                        constraintWidget = constraintWidget4;
                        constraintWidget = constraintWidget;
                        while (constraintWidget != null) {
                            constraintWidget = constraintWidget.mNextChainWidget[i];
                            while (constraintWidget != null && constraintWidget.getVisibility() == i12) {
                                constraintWidget = constraintWidget.mNextChainWidget[i];
                            }
                            if (constraintWidget == constraintWidget4 || constraintWidget == constraintWidget5 || constraintWidget == null) {
                                constraintWidget = constraintWidget;
                                i4 = 8;
                            } else {
                                ConstraintWidget constraintWidget14 = constraintWidget == constraintWidget5 ? null : constraintWidget;
                                ConstraintAnchor constraintAnchor13 = constraintWidget.mListAnchors[i2];
                                SolverVariable solverVariable13 = constraintAnchor13.mSolverVariable;
                                ConstraintAnchor constraintAnchor14 = constraintAnchor13.mTarget;
                                if (constraintAnchor14 != null) {
                                    SolverVariable solverVariable14 = constraintAnchor14.mSolverVariable;
                                }
                                int i14 = i2 + 1;
                                SolverVariable solverVariable15 = constraintWidget.mListAnchors[i14].mSolverVariable;
                                int margin2 = constraintAnchor13.getMargin();
                                int margin3 = constraintWidget.mListAnchors[i14].getMargin();
                                if (constraintWidget14 != null) {
                                    constraintAnchor4 = constraintWidget14.mListAnchors[i2];
                                    solverVariable3 = constraintAnchor4.mSolverVariable;
                                    ConstraintAnchor constraintAnchor15 = constraintAnchor4.mTarget;
                                    solverVariable2 = constraintAnchor15 != null ? constraintAnchor15.mSolverVariable : null;
                                } else {
                                    constraintAnchor4 = constraintWidget.mListAnchors[i14].mTarget;
                                    solverVariable3 = constraintAnchor4 != null ? constraintAnchor4.mSolverVariable : null;
                                    solverVariable2 = constraintWidget.mListAnchors[i14].mSolverVariable;
                                }
                                if (constraintAnchor4 != null) {
                                    margin3 += constraintAnchor4.getMargin();
                                }
                                if (constraintWidget != null) {
                                    margin2 += constraintWidget.mListAnchors[i14].getMargin();
                                }
                                int i15 = z6 ? 6 : 4;
                                if (solverVariable13 == null || solverVariable15 == null || solverVariable3 == null || solverVariable2 == null) {
                                    constraintWidget = constraintWidget14;
                                    constraintWidget = constraintWidget;
                                    i4 = 8;
                                } else {
                                    constraintWidget = constraintWidget14;
                                    constraintWidget = constraintWidget;
                                    i4 = 8;
                                    linearSystem.addCentering(solverVariable13, solverVariable15, margin2, 0.5f, solverVariable3, solverVariable2, margin3, i15);
                                }
                            }
                            if (constraintWidget.getVisibility() != i4) {
                            }
                            i12 = 8;
                        }
                        ConstraintAnchor constraintAnchor16 = constraintWidget4.mListAnchors[i2];
                        constraintAnchor = constraintWidget2.mListAnchors[i2].mTarget;
                        int i16 = i2 + 1;
                        constraintAnchor2 = constraintWidget5.mListAnchors[i16];
                        constraintAnchor3 = constraintWidget3.mListAnchors[i16].mTarget;
                        if (constraintAnchor != null) {
                            i3 = 5;
                        } else if (constraintWidget4 != constraintWidget5) {
                            i3 = 5;
                            linearSystem.addEquality(constraintAnchor16.mSolverVariable, constraintAnchor.mSolverVariable, constraintAnchor16.getMargin(), 5);
                        } else {
                            i3 = 5;
                            if (constraintAnchor3 != null) {
                                linearSystem.addCentering(constraintAnchor16.mSolverVariable, constraintAnchor.mSolverVariable, constraintAnchor16.getMargin(), 0.5f, constraintAnchor2.mSolverVariable, constraintAnchor3.mSolverVariable, constraintAnchor2.getMargin(), 5);
                            }
                        }
                        if (!(constraintAnchor3 == null || constraintWidget4 == constraintWidget5)) {
                            linearSystem.addEquality(constraintAnchor2.mSolverVariable, constraintAnchor3.mSolverVariable, -constraintAnchor2.getMargin(), i3);
                        }
                    }
                } else {
                    int i17 = chainHead.mWidgetsMatchCount;
                    boolean z7 = i17 > 0 && chainHead.mWidgetsCount == i17;
                    ConstraintWidget constraintWidget15 = constraintWidget4;
                    ConstraintWidget constraintWidget16 = constraintWidget15;
                    while (constraintWidget15 != null) {
                        ConstraintWidget constraintWidget17 = constraintWidget15.mNextChainWidget[i];
                        while (constraintWidget17 != null && constraintWidget17.getVisibility() == 8) {
                            constraintWidget17 = constraintWidget17.mNextChainWidget[i];
                        }
                        if (constraintWidget17 != null || constraintWidget15 == constraintWidget5) {
                            ConstraintAnchor constraintAnchor17 = constraintWidget15.mListAnchors[i2];
                            SolverVariable solverVariable16 = constraintAnchor17.mSolverVariable;
                            ConstraintAnchor constraintAnchor18 = constraintAnchor17.mTarget;
                            SolverVariable solverVariable17 = constraintAnchor18 != null ? constraintAnchor18.mSolverVariable : null;
                            if (constraintWidget16 != constraintWidget15) {
                                solverVariable17 = constraintWidget16.mListAnchors[i2 + 1].mSolverVariable;
                            } else if (constraintWidget15 == constraintWidget4 && constraintWidget16 == constraintWidget15) {
                                ConstraintAnchor[] constraintAnchorArr12 = constraintWidget2.mListAnchors;
                                solverVariable17 = constraintAnchorArr12[i2].mTarget != null ? constraintAnchorArr12[i2].mTarget.mSolverVariable : null;
                            }
                            int margin4 = constraintAnchor17.getMargin();
                            int i18 = i2 + 1;
                            int margin5 = constraintWidget15.mListAnchors[i18].getMargin();
                            if (constraintWidget17 != null) {
                                constraintAnchor5 = constraintWidget17.mListAnchors[i2];
                                solverVariable5 = constraintAnchor5.mSolverVariable;
                                solverVariable4 = constraintWidget15.mListAnchors[i18].mSolverVariable;
                            } else {
                                constraintAnchor5 = constraintWidget3.mListAnchors[i18].mTarget;
                                solverVariable5 = constraintAnchor5 != null ? constraintAnchor5.mSolverVariable : null;
                                solverVariable4 = constraintWidget15.mListAnchors[i18].mSolverVariable;
                            }
                            if (constraintAnchor5 != null) {
                                margin5 += constraintAnchor5.getMargin();
                            }
                            if (constraintWidget16 != null) {
                                margin4 += constraintWidget16.mListAnchors[i18].getMargin();
                            }
                            if (!(solverVariable16 == null || solverVariable17 == null || solverVariable5 == null || solverVariable4 == null)) {
                                if (constraintWidget15 == constraintWidget4) {
                                    margin4 = constraintWidget4.mListAnchors[i2].getMargin();
                                }
                                if (constraintWidget15 == constraintWidget5) {
                                    margin5 = constraintWidget5.mListAnchors[i18].getMargin();
                                }
                                constraintWidget15 = constraintWidget17;
                                linearSystem.addCentering(solverVariable16, solverVariable17, margin4, 0.5f, solverVariable5, solverVariable4, margin5, z7 ? 6 : 4);
                                if (constraintWidget15.getVisibility() == 8) {
                                    constraintWidget16 = constraintWidget15;
                                }
                            }
                        }
                        constraintWidget15 = constraintWidget17;
                        if (constraintWidget15.getVisibility() == 8) {
                        }
                    }
                }
                if ((!z3 || z) && constraintWidget4 != null) {
                    ConstraintAnchor constraintAnchor19 = constraintWidget4.mListAnchors[i2];
                    int i19 = i2 + 1;
                    ConstraintAnchor constraintAnchor20 = constraintWidget5.mListAnchors[i19];
                    ConstraintAnchor constraintAnchor21 = constraintAnchor19.mTarget;
                    solverVariable = constraintAnchor21 == null ? constraintAnchor21.mSolverVariable : null;
                    ConstraintAnchor constraintAnchor22 = constraintAnchor20.mTarget;
                    SolverVariable solverVariable18 = constraintAnchor22 == null ? constraintAnchor22.mSolverVariable : null;
                    if (constraintWidget3 != constraintWidget5) {
                        ConstraintAnchor constraintAnchor23 = constraintWidget3.mListAnchors[i19].mTarget;
                        solverVariable18 = constraintAnchor23 != null ? constraintAnchor23.mSolverVariable : null;
                    }
                    if (constraintWidget4 == constraintWidget5) {
                        ConstraintAnchor[] constraintAnchorArr13 = constraintWidget4.mListAnchors;
                        constraintAnchor19 = constraintAnchorArr13[i2];
                        constraintAnchor20 = constraintAnchorArr13[i19];
                    }
                    if (solverVariable != null && solverVariable18 != null) {
                        int margin6 = constraintAnchor19.getMargin();
                        if (constraintWidget5 != null) {
                            constraintWidget3 = constraintWidget5;
                        }
                        linearSystem.addCentering(constraintAnchor19.mSolverVariable, solverVariable, margin6, 0.5f, solverVariable18, constraintAnchor20.mSolverVariable, constraintWidget3.mListAnchors[i19].getMargin(), 5);
                        return;
                    }
                }
                return;
            }
        }
        if (z4) {
        }
        arrayList = chainHead.mWeightedMatchConstraintsWidgets;
        if (arrayList != null) {
            if (chainHead.mHasUndefinedWeights) {
            }
            float f42 = 0.0f;
            ConstraintWidget constraintWidget122 = null;
            i5 = 0;
            float f52 = 0.0f;
            while (i5 < size) {
            }
        }
        if (constraintWidget4 == null) {
        }
        if (z3) {
        }
        int i122 = 8;
        if (z) {
            int i132 = chainHead.mWidgetsMatchCount;
            if (i132 <= 0) {
            }
            constraintWidget = constraintWidget4;
            constraintWidget = constraintWidget;
            while (constraintWidget != null) {
            }
            ConstraintAnchor constraintAnchor162 = constraintWidget4.mListAnchors[i2];
            constraintAnchor = constraintWidget2.mListAnchors[i2].mTarget;
            int i162 = i2 + 1;
            constraintAnchor2 = constraintWidget5.mListAnchors[i162];
            constraintAnchor3 = constraintWidget3.mListAnchors[i162].mTarget;
            if (constraintAnchor != null) {
            }
            if (constraintAnchor3 == null) {
                linearSystem.addEquality(constraintAnchor2.mSolverVariable, constraintAnchor3.mSolverVariable, -constraintAnchor2.getMargin(), i3);
            }
        }
        if (!z3) {
        }
        ConstraintAnchor constraintAnchor192 = constraintWidget4.mListAnchors[i2];
        int i192 = i2 + 1;
        ConstraintAnchor constraintAnchor202 = constraintWidget5.mListAnchors[i192];
        ConstraintAnchor constraintAnchor212 = constraintAnchor192.mTarget;
        if (constraintAnchor212 == null) {
        }
        ConstraintAnchor constraintAnchor222 = constraintAnchor202.mTarget;
        if (constraintAnchor222 == null) {
        }
        if (constraintWidget3 != constraintWidget5) {
        }
        if (constraintWidget4 == constraintWidget5) {
        }
        if (solverVariable != null) {
        }
    }
}
