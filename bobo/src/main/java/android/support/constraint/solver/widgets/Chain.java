package android.support.constraint.solver.widgets;

import android.support.constraint.solver.ArrayRow;
import android.support.constraint.solver.LinearSystem;
import android.support.constraint.solver.SolverVariable;
import android.support.constraint.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* access modifiers changed from: package-private */
public class Chain {
    private static final boolean DEBUG = false;

    Chain() {
    }

    static void applyChainConstraints(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, int i) {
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

    /* JADX DEBUG: Multi-variable search result rejected for r2v44, resolved type: android.support.constraint.solver.widgets.ConstraintWidget */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0035, code lost:
        if (r2.mHorizontalChainStyle == 2) goto L_0x004a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0048, code lost:
        if (r2.mVerticalChainStyle == 2) goto L_0x004a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x004c, code lost:
        r5 = false;
     */
    /* JADX WARNING: Removed duplicated region for block: B:195:0x038f  */
    /* JADX WARNING: Removed duplicated region for block: B:235:0x0448  */
    /* JADX WARNING: Removed duplicated region for block: B:247:0x049e  */
    /* JADX WARNING: Removed duplicated region for block: B:248:0x04a3  */
    /* JADX WARNING: Removed duplicated region for block: B:251:0x04a9  */
    /* JADX WARNING: Removed duplicated region for block: B:252:0x04ae  */
    /* JADX WARNING: Removed duplicated region for block: B:254:0x04b2  */
    /* JADX WARNING: Removed duplicated region for block: B:258:0x04c3  */
    /* JADX WARNING: Removed duplicated region for block: B:260:0x04c6  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x015b  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x0196  */
    static void applyChainConstraints(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, int i, int i2, ChainHead chainHead) {
        boolean z;
        boolean z2;
        ConstraintWidget constraintWidget;
        SolverVariable solverVariable;
        SolverVariable solverVariable2;
        ConstraintWidget constraintWidget2;
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        ConstraintAnchor constraintAnchor3;
        ConstraintWidget constraintWidget3;
        ConstraintWidget constraintWidget4;
        SolverVariable solverVariable3;
        SolverVariable solverVariable4;
        ConstraintAnchor constraintAnchor4;
        SolverVariable solverVariable5;
        SolverVariable solverVariable6;
        ConstraintAnchor constraintAnchor5;
        float f;
        int size;
        int i3;
        ArrayList<ConstraintWidget> arrayList;
        int i4;
        float f2;
        boolean z3;
        int i5;
        ConstraintWidget constraintWidget5;
        boolean z4;
        int i6;
        ConstraintWidget constraintWidget6 = chainHead.mFirst;
        ConstraintWidget constraintWidget7 = chainHead.mLast;
        ConstraintWidget constraintWidget8 = chainHead.mFirstVisibleWidget;
        ConstraintWidget constraintWidget9 = chainHead.mLastVisibleWidget;
        ConstraintWidget constraintWidget10 = chainHead.mHead;
        float f3 = chainHead.mTotalWeight;
        ConstraintWidget constraintWidget11 = chainHead.mFirstMatchConstraintWidget;
        ConstraintWidget constraintWidget12 = chainHead.mLastMatchConstraintWidget;
        boolean z5 = constraintWidgetContainer.mListDimensionBehaviors[i] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (i == 0) {
            z2 = constraintWidget10.mHorizontalChainStyle == 0;
            z = constraintWidget10.mHorizontalChainStyle == 1;
        } else {
            z2 = constraintWidget10.mVerticalChainStyle == 0;
            z = constraintWidget10.mVerticalChainStyle == 1;
        }
        boolean z6 = true;
        boolean z7 = z2;
        ConstraintWidget constraintWidget13 = constraintWidget6;
        boolean z8 = false;
        while (true) {
            constraintWidget = null;
            if (z8) {
                break;
            }
            ConstraintAnchor constraintAnchor6 = constraintWidget13.mListAnchors[i2];
            int i7 = (z5 || z6) ? 1 : 4;
            int margin = constraintAnchor6.getMargin();
            if (!(constraintAnchor6.mTarget == null || constraintWidget13 == constraintWidget6)) {
                margin += constraintAnchor6.mTarget.getMargin();
            }
            if (z6 && constraintWidget13 != constraintWidget6 && constraintWidget13 != constraintWidget8) {
                f2 = f3;
                z3 = z8;
                i5 = 6;
            } else if (!z7 || !z5) {
                f2 = f3;
                i5 = i7;
                z3 = z8;
            } else {
                f2 = f3;
                z3 = z8;
                i5 = 4;
            }
            if (constraintAnchor6.mTarget != null) {
                if (constraintWidget13 == constraintWidget8) {
                    z4 = z7;
                    constraintWidget5 = constraintWidget10;
                    linearSystem.addGreaterThan(constraintAnchor6.mSolverVariable, constraintAnchor6.mTarget.mSolverVariable, margin, 5);
                } else {
                    constraintWidget5 = constraintWidget10;
                    z4 = z7;
                    linearSystem.addGreaterThan(constraintAnchor6.mSolverVariable, constraintAnchor6.mTarget.mSolverVariable, margin, 6);
                }
                linearSystem.addEquality(constraintAnchor6.mSolverVariable, constraintAnchor6.mTarget.mSolverVariable, margin, i5);
            } else {
                constraintWidget5 = constraintWidget10;
                z4 = z7;
            }
            if (z5) {
                if (constraintWidget13.getVisibility() == 8 || constraintWidget13.mListDimensionBehaviors[i] != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i6 = 0;
                } else {
                    i6 = 0;
                    linearSystem.addGreaterThan(constraintWidget13.mListAnchors[i2 + 1].mSolverVariable, constraintWidget13.mListAnchors[i2].mSolverVariable, 0, 5);
                }
                linearSystem.addGreaterThan(constraintWidget13.mListAnchors[i2].mSolverVariable, constraintWidgetContainer.mListAnchors[i2].mSolverVariable, i6, 6);
            }
            ConstraintAnchor constraintAnchor7 = constraintWidget13.mListAnchors[i2 + 1].mTarget;
            if (constraintAnchor7 != null) {
                ConstraintWidget constraintWidget14 = constraintAnchor7.mOwner;
                if (constraintWidget14.mListAnchors[i2].mTarget != null && constraintWidget14.mListAnchors[i2].mTarget.mOwner == constraintWidget13) {
                    constraintWidget = constraintWidget14;
                }
            }
            if (constraintWidget != null) {
                constraintWidget13 = constraintWidget;
                z8 = z3;
            } else {
                z8 = true;
            }
            f3 = f2;
            z7 = z4;
            constraintWidget10 = constraintWidget5;
        }
        if (constraintWidget9 != null) {
            int i8 = i2 + 1;
            if (constraintWidget7.mListAnchors[i8].mTarget != null) {
                ConstraintAnchor constraintAnchor8 = constraintWidget9.mListAnchors[i8];
                linearSystem.addLowerThan(constraintAnchor8.mSolverVariable, constraintWidget7.mListAnchors[i8].mTarget.mSolverVariable, -constraintAnchor8.getMargin(), 5);
                if (z5) {
                    int i9 = i2 + 1;
                    linearSystem.addGreaterThan(constraintWidgetContainer.mListAnchors[i9].mSolverVariable, constraintWidget7.mListAnchors[i9].mSolverVariable, constraintWidget7.mListAnchors[i9].getMargin(), 6);
                }
                ArrayList<ConstraintWidget> arrayList2 = chainHead.mWeightedMatchConstraintsWidgets;
                if (arrayList2 != null && (size = arrayList2.size()) > 1) {
                    float f4 = (chainHead.mHasUndefinedWeights || chainHead.mHasComplexMatchWeights) ? f3 : (float) chainHead.mWidgetsMatchCount;
                    float f5 = 0.0f;
                    ConstraintWidget constraintWidget15 = null;
                    i3 = 0;
                    float f6 = 0.0f;
                    while (i3 < size) {
                        ConstraintWidget constraintWidget16 = arrayList2.get(i3);
                        float f7 = constraintWidget16.mWeight[i];
                        if (f7 < f5) {
                            if (chainHead.mHasComplexMatchWeights) {
                                linearSystem.addEquality(constraintWidget16.mListAnchors[i2 + 1].mSolverVariable, constraintWidget16.mListAnchors[i2].mSolverVariable, 0, 4);
                                arrayList = arrayList2;
                                i4 = size;
                                i3++;
                                size = i4;
                                arrayList2 = arrayList;
                                f5 = 0.0f;
                            } else {
                                f7 = 1.0f;
                                f5 = 0.0f;
                            }
                        }
                        if (f7 == f5) {
                            linearSystem.addEquality(constraintWidget16.mListAnchors[i2 + 1].mSolverVariable, constraintWidget16.mListAnchors[i2].mSolverVariable, 0, 6);
                            arrayList = arrayList2;
                            i4 = size;
                            i3++;
                            size = i4;
                            arrayList2 = arrayList;
                            f5 = 0.0f;
                        } else {
                            if (constraintWidget15 != null) {
                                SolverVariable solverVariable7 = constraintWidget15.mListAnchors[i2].mSolverVariable;
                                int i10 = i2 + 1;
                                SolverVariable solverVariable8 = constraintWidget15.mListAnchors[i10].mSolverVariable;
                                SolverVariable solverVariable9 = constraintWidget16.mListAnchors[i2].mSolverVariable;
                                arrayList = arrayList2;
                                SolverVariable solverVariable10 = constraintWidget16.mListAnchors[i10].mSolverVariable;
                                i4 = size;
                                ArrayRow createRow = linearSystem.createRow();
                                createRow.createRowEqualMatchDimensions(f6, f4, f7, solverVariable7, solverVariable8, solverVariable9, solverVariable10);
                                linearSystem.addConstraint(createRow);
                            } else {
                                arrayList = arrayList2;
                                i4 = size;
                            }
                            f6 = f7;
                            constraintWidget15 = constraintWidget16;
                            i3++;
                            size = i4;
                            arrayList2 = arrayList;
                            f5 = 0.0f;
                        }
                    }
                }
                if (constraintWidget8 == null && (constraintWidget8 == constraintWidget9 || z6)) {
                    ConstraintAnchor constraintAnchor9 = constraintWidget6.mListAnchors[i2];
                    int i11 = i2 + 1;
                    ConstraintAnchor constraintAnchor10 = constraintWidget7.mListAnchors[i11];
                    SolverVariable solverVariable11 = constraintWidget6.mListAnchors[i2].mTarget != null ? constraintWidget6.mListAnchors[i2].mTarget.mSolverVariable : null;
                    SolverVariable solverVariable12 = constraintWidget7.mListAnchors[i11].mTarget != null ? constraintWidget7.mListAnchors[i11].mTarget.mSolverVariable : null;
                    if (constraintWidget8 == constraintWidget9) {
                        constraintAnchor9 = constraintWidget8.mListAnchors[i2];
                        constraintAnchor10 = constraintWidget8.mListAnchors[i11];
                    }
                    if (!(solverVariable11 == null || solverVariable12 == null)) {
                        if (i == 0) {
                            f = constraintWidget10.mHorizontalBiasPercent;
                        } else {
                            f = constraintWidget10.mVerticalBiasPercent;
                        }
                        linearSystem.addCentering(constraintAnchor9.mSolverVariable, solverVariable11, constraintAnchor9.getMargin(), f, solverVariable12, constraintAnchor10.mSolverVariable, constraintAnchor10.getMargin(), 5);
                    }
                } else if (!z7 && constraintWidget8 != null) {
                    boolean z9 = chainHead.mWidgetsMatchCount > 0 && chainHead.mWidgetsCount == chainHead.mWidgetsMatchCount;
                    ConstraintWidget constraintWidget17 = constraintWidget8;
                    ConstraintWidget constraintWidget18 = constraintWidget17;
                    while (constraintWidget18 != null) {
                        ConstraintWidget constraintWidget19 = constraintWidget18.mListNextVisibleWidget[i];
                        if (constraintWidget19 != null || constraintWidget18 == constraintWidget9) {
                            ConstraintAnchor constraintAnchor11 = constraintWidget18.mListAnchors[i2];
                            SolverVariable solverVariable13 = constraintAnchor11.mSolverVariable;
                            SolverVariable solverVariable14 = constraintAnchor11.mTarget != null ? constraintAnchor11.mTarget.mSolverVariable : null;
                            if (constraintWidget17 != constraintWidget18) {
                                solverVariable14 = constraintWidget17.mListAnchors[i2 + 1].mSolverVariable;
                            } else if (constraintWidget18 == constraintWidget8 && constraintWidget17 == constraintWidget18) {
                                solverVariable14 = constraintWidget6.mListAnchors[i2].mTarget != null ? constraintWidget6.mListAnchors[i2].mTarget.mSolverVariable : null;
                            }
                            int margin2 = constraintAnchor11.getMargin();
                            int i12 = i2 + 1;
                            int margin3 = constraintWidget18.mListAnchors[i12].getMargin();
                            if (constraintWidget19 != null) {
                                constraintAnchor5 = constraintWidget19.mListAnchors[i2];
                                solverVariable6 = constraintAnchor5.mSolverVariable;
                                solverVariable5 = constraintWidget18.mListAnchors[i12].mSolverVariable;
                            } else {
                                constraintAnchor5 = constraintWidget7.mListAnchors[i12].mTarget;
                                solverVariable6 = constraintAnchor5 != null ? constraintAnchor5.mSolverVariable : null;
                                solverVariable5 = constraintWidget18.mListAnchors[i12].mSolverVariable;
                            }
                            if (constraintAnchor5 != null) {
                                margin3 += constraintAnchor5.getMargin();
                            }
                            if (constraintWidget17 != null) {
                                margin2 += constraintWidget17.mListAnchors[i12].getMargin();
                            }
                            if (!(solverVariable13 == null || solverVariable14 == null || solverVariable6 == null || solverVariable5 == null)) {
                                linearSystem.addCentering(solverVariable13, solverVariable14, constraintWidget18 == constraintWidget8 ? constraintWidget8.mListAnchors[i2].getMargin() : margin2, 0.5f, solverVariable6, solverVariable5, constraintWidget18 == constraintWidget9 ? constraintWidget9.mListAnchors[i12].getMargin() : margin3, z9 ? 6 : 4);
                                constraintWidget17 = constraintWidget18;
                                constraintWidget18 = constraintWidget19;
                            }
                        }
                        constraintWidget17 = constraintWidget18;
                        constraintWidget18 = constraintWidget19;
                    }
                } else if (z && constraintWidget8 != null) {
                    boolean z10 = chainHead.mWidgetsMatchCount <= 0 && chainHead.mWidgetsCount == chainHead.mWidgetsMatchCount;
                    ConstraintWidget constraintWidget20 = constraintWidget8;
                    constraintWidget2 = constraintWidget20;
                    while (constraintWidget2 != null) {
                        ConstraintWidget constraintWidget21 = constraintWidget2.mListNextVisibleWidget[i];
                        if (constraintWidget2 == constraintWidget8 || constraintWidget2 == constraintWidget9 || constraintWidget21 == null) {
                            constraintWidget3 = constraintWidget2;
                            constraintWidget4 = constraintWidget21;
                        } else {
                            constraintWidget4 = constraintWidget21 == constraintWidget9 ? null : constraintWidget21;
                            ConstraintAnchor constraintAnchor12 = constraintWidget2.mListAnchors[i2];
                            SolverVariable solverVariable15 = constraintAnchor12.mSolverVariable;
                            if (constraintAnchor12.mTarget != null) {
                                SolverVariable solverVariable16 = constraintAnchor12.mTarget.mSolverVariable;
                            }
                            int i13 = i2 + 1;
                            SolverVariable solverVariable17 = constraintWidget20.mListAnchors[i13].mSolverVariable;
                            int margin4 = constraintAnchor12.getMargin();
                            int margin5 = constraintWidget2.mListAnchors[i13].getMargin();
                            if (constraintWidget4 != null) {
                                constraintAnchor4 = constraintWidget4.mListAnchors[i2];
                                solverVariable4 = constraintAnchor4.mSolverVariable;
                                solverVariable3 = constraintAnchor4.mTarget != null ? constraintAnchor4.mTarget.mSolverVariable : null;
                            } else {
                                constraintAnchor4 = constraintWidget2.mListAnchors[i13].mTarget;
                                solverVariable4 = constraintAnchor4 != null ? constraintAnchor4.mSolverVariable : null;
                                solverVariable3 = constraintWidget2.mListAnchors[i13].mSolverVariable;
                            }
                            if (constraintAnchor4 != null) {
                                margin5 += constraintAnchor4.getMargin();
                            }
                            if (constraintWidget20 != null) {
                                margin4 += constraintWidget20.mListAnchors[i13].getMargin();
                            }
                            int i14 = z10 ? 6 : 4;
                            if (solverVariable15 == null || solverVariable17 == null || solverVariable4 == null || solverVariable3 == null) {
                                constraintWidget3 = constraintWidget2;
                            } else {
                                constraintWidget3 = constraintWidget2;
                                linearSystem.addCentering(solverVariable15, solverVariable17, margin4, 0.5f, solverVariable4, solverVariable3, margin5, i14);
                            }
                        }
                        constraintWidget20 = constraintWidget3;
                        constraintWidget2 = constraintWidget4;
                    }
                    ConstraintAnchor constraintAnchor13 = constraintWidget8.mListAnchors[i2];
                    constraintAnchor = constraintWidget6.mListAnchors[i2].mTarget;
                    int i15 = i2 + 1;
                    constraintAnchor2 = constraintWidget9.mListAnchors[i15];
                    constraintAnchor3 = constraintWidget7.mListAnchors[i15].mTarget;
                    if (constraintAnchor != null) {
                        if (constraintWidget8 != constraintWidget9) {
                            linearSystem.addEquality(constraintAnchor13.mSolverVariable, constraintAnchor.mSolverVariable, constraintAnchor13.getMargin(), 5);
                        } else if (constraintAnchor3 != null) {
                            linearSystem.addCentering(constraintAnchor13.mSolverVariable, constraintAnchor.mSolverVariable, constraintAnchor13.getMargin(), 0.5f, constraintAnchor2.mSolverVariable, constraintAnchor3.mSolverVariable, constraintAnchor2.getMargin(), 5);
                        }
                    }
                    if (!(constraintAnchor3 == null || constraintWidget8 == constraintWidget9)) {
                        linearSystem.addEquality(constraintAnchor2.mSolverVariable, constraintAnchor3.mSolverVariable, -constraintAnchor2.getMargin(), 5);
                    }
                }
                if ((!z7 || z) && constraintWidget8 != null) {
                    ConstraintAnchor constraintAnchor14 = constraintWidget8.mListAnchors[i2];
                    int i16 = i2 + 1;
                    ConstraintAnchor constraintAnchor15 = constraintWidget9.mListAnchors[i16];
                    solverVariable = constraintAnchor14.mTarget == null ? constraintAnchor14.mTarget.mSolverVariable : null;
                    SolverVariable solverVariable18 = constraintAnchor15.mTarget == null ? constraintAnchor15.mTarget.mSolverVariable : null;
                    if (constraintWidget7 == constraintWidget9) {
                        ConstraintAnchor constraintAnchor16 = constraintWidget7.mListAnchors[i16];
                        if (constraintAnchor16.mTarget != null) {
                            constraintWidget = constraintAnchor16.mTarget.mSolverVariable;
                        }
                        solverVariable2 = constraintWidget;
                    } else {
                        solverVariable2 = solverVariable18;
                    }
                    if (constraintWidget8 == constraintWidget9) {
                        constraintAnchor14 = constraintWidget8.mListAnchors[i2];
                        constraintAnchor15 = constraintWidget8.mListAnchors[i16];
                    }
                    if (solverVariable != null && solverVariable2 != null) {
                        int margin6 = constraintAnchor14.getMargin();
                        if (constraintWidget9 != null) {
                            constraintWidget7 = constraintWidget9;
                        }
                        linearSystem.addCentering(constraintAnchor14.mSolverVariable, solverVariable, margin6, 0.5f, solverVariable2, constraintAnchor15.mSolverVariable, constraintWidget7.mListAnchors[i16].getMargin(), 5);
                        return;
                    }
                }
                return;
            }
        }
        if (z5) {
        }
        ArrayList<ConstraintWidget> arrayList22 = chainHead.mWeightedMatchConstraintsWidgets;
        if (chainHead.mHasUndefinedWeights) {
        }
        float f52 = 0.0f;
        ConstraintWidget constraintWidget152 = null;
        i3 = 0;
        float f62 = 0.0f;
        while (i3 < size) {
        }
        if (constraintWidget8 == null) {
        }
        if (!z7) {
        }
        if (chainHead.mWidgetsMatchCount <= 0) {
        }
        ConstraintWidget constraintWidget202 = constraintWidget8;
        constraintWidget2 = constraintWidget202;
        while (constraintWidget2 != null) {
        }
        ConstraintAnchor constraintAnchor132 = constraintWidget8.mListAnchors[i2];
        constraintAnchor = constraintWidget6.mListAnchors[i2].mTarget;
        int i152 = i2 + 1;
        constraintAnchor2 = constraintWidget9.mListAnchors[i152];
        constraintAnchor3 = constraintWidget7.mListAnchors[i152].mTarget;
        if (constraintAnchor != null) {
        }
        linearSystem.addEquality(constraintAnchor2.mSolverVariable, constraintAnchor3.mSolverVariable, -constraintAnchor2.getMargin(), 5);
        if (!z7) {
        }
        ConstraintAnchor constraintAnchor142 = constraintWidget8.mListAnchors[i2];
        int i162 = i2 + 1;
        ConstraintAnchor constraintAnchor152 = constraintWidget9.mListAnchors[i162];
        if (constraintAnchor142.mTarget == null) {
        }
        if (constraintAnchor152.mTarget == null) {
        }
        if (constraintWidget7 == constraintWidget9) {
        }
        if (constraintWidget8 == constraintWidget9) {
        }
        if (solverVariable != null) {
        }
    }
}
