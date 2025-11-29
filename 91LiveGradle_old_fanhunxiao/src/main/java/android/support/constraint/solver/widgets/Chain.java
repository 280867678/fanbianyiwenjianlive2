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
            applyChainConstraints(constraintWidgetContainer, linearSystem, i, i3, chainHead);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0035, code lost:
        if (r2.mHorizontalChainStyle == 2) goto L_0x004a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0048, code lost:
        if (r2.mVerticalChainStyle == 2) goto L_0x004a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x004c, code lost:
        r5 = false;
     */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x019b  */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x01c3  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x01d5  */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x0265 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:153:0x02ba A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:211:0x03a3  */
    /* JADX WARNING: Removed duplicated region for block: B:218:0x03b2  */
    /* JADX WARNING: Removed duplicated region for block: B:224:0x03bf  */
    /* JADX WARNING: Removed duplicated region for block: B:272:0x0491  */
    /* JADX WARNING: Removed duplicated region for block: B:277:0x04c6  */
    /* JADX WARNING: Removed duplicated region for block: B:282:0x04d9 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:287:0x04ed  */
    /* JADX WARNING: Removed duplicated region for block: B:288:0x04f0  */
    /* JADX WARNING: Removed duplicated region for block: B:291:0x04f6  */
    /* JADX WARNING: Removed duplicated region for block: B:292:0x04f9  */
    /* JADX WARNING: Removed duplicated region for block: B:294:0x04fd  */
    /* JADX WARNING: Removed duplicated region for block: B:300:0x050d  */
    /* JADX WARNING: Removed duplicated region for block: B:302:0x051a A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:315:0x03a4 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:327:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    static void applyChainConstraints(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, int i, int i2, ChainHead chainHead) {
        boolean z;
        boolean z2;
        SolverVariable solverVariable;
        ConstraintWidget constraintWidget;
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        ConstraintAnchor constraintAnchor3;
        int i3;
        ConstraintWidget constraintWidget2;
        int i4;
        SolverVariable solverVariable2;
        SolverVariable solverVariable3;
        ConstraintAnchor constraintAnchor4;
        ConstraintWidget constraintWidget3;
        ConstraintWidget constraintWidget4;
        SolverVariable solverVariable4;
        SolverVariable solverVariable5;
        ConstraintAnchor constraintAnchor5;
        float f;
        int size;
        int i5;
        ArrayList<ConstraintWidget> arrayList;
        int i6;
        boolean z3;
        ConstraintWidget constraintWidget5;
        boolean z4;
        int i7;
        ConstraintWidget constraintWidget6 = chainHead.mFirst;
        ConstraintWidget constraintWidget7 = chainHead.mLast;
        ConstraintWidget constraintWidget8 = chainHead.mFirstVisibleWidget;
        ConstraintWidget constraintWidget9 = chainHead.mLastVisibleWidget;
        ConstraintWidget constraintWidget10 = chainHead.mHead;
        float f2 = chainHead.mTotalWeight;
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
            ConstraintWidget constraintWidget14 = null;
            if (z8) {
                break;
            }
            ConstraintAnchor constraintAnchor6 = constraintWidget13.mListAnchors[i2];
            int i8 = z6 ? 1 : 4;
            int margin = constraintAnchor6.getMargin();
            boolean z9 = constraintWidget13.mListDimensionBehaviors[i] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget13.mResolvedMatchConstraintDefault[i] == 0;
            ConstraintAnchor constraintAnchor7 = constraintAnchor6.mTarget;
            if (!(constraintAnchor7 == null || constraintWidget13 == constraintWidget6)) {
                margin += constraintAnchor7.getMargin();
            }
            if (!z6 || constraintWidget13 == constraintWidget6 || constraintWidget13 == constraintWidget8) {
                z3 = z8;
            } else {
                z3 = z8;
                i8 = 5;
            }
            ConstraintAnchor constraintAnchor8 = constraintAnchor6.mTarget;
            if (constraintAnchor8 != null) {
                if (constraintWidget13 == constraintWidget8) {
                    z4 = z7;
                    constraintWidget5 = constraintWidget10;
                    linearSystem.addGreaterThan(constraintAnchor6.mSolverVariable, constraintAnchor8.mSolverVariable, margin, 6);
                } else {
                    constraintWidget5 = constraintWidget10;
                    z4 = z7;
                    linearSystem.addGreaterThan(constraintAnchor6.mSolverVariable, constraintAnchor8.mSolverVariable, margin, 8);
                }
                linearSystem.addEquality(constraintAnchor6.mSolverVariable, constraintAnchor6.mTarget.mSolverVariable, margin, (!z9 || z6) ? i8 : 5);
            } else {
                constraintWidget5 = constraintWidget10;
                z4 = z7;
            }
            if (z5) {
                if (constraintWidget13.getVisibility() == 8 || constraintWidget13.mListDimensionBehaviors[i] != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i7 = 0;
                } else {
                    ConstraintAnchor[] constraintAnchorArr = constraintWidget13.mListAnchors;
                    i7 = 0;
                    linearSystem.addGreaterThan(constraintAnchorArr[i2 + 1].mSolverVariable, constraintAnchorArr[i2].mSolverVariable, 0, 5);
                }
                linearSystem.addGreaterThan(constraintWidget13.mListAnchors[i2].mSolverVariable, constraintWidgetContainer.mListAnchors[i2].mSolverVariable, i7, 8);
            }
            ConstraintAnchor constraintAnchor9 = constraintWidget13.mListAnchors[i2 + 1].mTarget;
            if (constraintAnchor9 != null) {
                ConstraintWidget constraintWidget15 = constraintAnchor9.mOwner;
                ConstraintAnchor[] constraintAnchorArr2 = constraintWidget15.mListAnchors;
                if (constraintAnchorArr2[i2].mTarget != null && constraintAnchorArr2[i2].mTarget.mOwner == constraintWidget13) {
                    constraintWidget14 = constraintWidget15;
                }
            }
            if (constraintWidget14 != null) {
                constraintWidget13 = constraintWidget14;
                z8 = z3;
            } else {
                z8 = true;
            }
            f2 = f2;
            z7 = z4;
            constraintWidget10 = constraintWidget5;
        }
        if (constraintWidget9 != null) {
            int i9 = i2 + 1;
            if (constraintWidget7.mListAnchors[i9].mTarget != null) {
                ConstraintAnchor constraintAnchor10 = constraintWidget9.mListAnchors[i9];
                if ((constraintWidget9.mListDimensionBehaviors[i] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget9.mResolvedMatchConstraintDefault[i] == 0) && !z6) {
                    ConstraintAnchor constraintAnchor11 = constraintAnchor10.mTarget;
                    if (constraintAnchor11.mOwner == constraintWidgetContainer) {
                        linearSystem.addEquality(constraintAnchor10.mSolverVariable, constraintAnchor11.mSolverVariable, -constraintAnchor10.getMargin(), 5);
                        linearSystem.addLowerThan(constraintAnchor10.mSolverVariable, constraintWidget7.mListAnchors[i9].mTarget.mSolverVariable, -constraintAnchor10.getMargin(), 6);
                        if (z5) {
                            int i10 = i2 + 1;
                            SolverVariable solverVariable6 = constraintWidgetContainer.mListAnchors[i10].mSolverVariable;
                            ConstraintAnchor[] constraintAnchorArr3 = constraintWidget7.mListAnchors;
                            linearSystem.addGreaterThan(solverVariable6, constraintAnchorArr3[i10].mSolverVariable, constraintAnchorArr3[i10].getMargin(), 8);
                        }
                        ArrayList<ConstraintWidget> arrayList2 = chainHead.mWeightedMatchConstraintsWidgets;
                        if (arrayList2 != null && (size = arrayList2.size()) > 1) {
                            float f3 = (chainHead.mHasUndefinedWeights || chainHead.mHasComplexMatchWeights) ? f2 : (float) chainHead.mWidgetsMatchCount;
                            float f4 = 0.0f;
                            ConstraintWidget constraintWidget16 = null;
                            i5 = 0;
                            float f5 = 0.0f;
                            while (i5 < size) {
                                ConstraintWidget constraintWidget17 = arrayList2.get(i5);
                                float f6 = constraintWidget17.mWeight[i];
                                if (f6 < f4) {
                                    if (chainHead.mHasComplexMatchWeights) {
                                        ConstraintAnchor[] constraintAnchorArr4 = constraintWidget17.mListAnchors;
                                        linearSystem.addEquality(constraintAnchorArr4[i2 + 1].mSolverVariable, constraintAnchorArr4[i2].mSolverVariable, 0, 4);
                                        arrayList = arrayList2;
                                        i6 = size;
                                        i5++;
                                        size = i6;
                                        arrayList2 = arrayList;
                                        f4 = 0.0f;
                                    } else {
                                        f6 = 1.0f;
                                        f4 = 0.0f;
                                    }
                                }
                                if (f6 == f4) {
                                    ConstraintAnchor[] constraintAnchorArr5 = constraintWidget17.mListAnchors;
                                    linearSystem.addEquality(constraintAnchorArr5[i2 + 1].mSolverVariable, constraintAnchorArr5[i2].mSolverVariable, 0, 8);
                                    arrayList = arrayList2;
                                    i6 = size;
                                    i5++;
                                    size = i6;
                                    arrayList2 = arrayList;
                                    f4 = 0.0f;
                                } else {
                                    if (constraintWidget16 != null) {
                                        ConstraintAnchor[] constraintAnchorArr6 = constraintWidget16.mListAnchors;
                                        SolverVariable solverVariable7 = constraintAnchorArr6[i2].mSolverVariable;
                                        int i11 = i2 + 1;
                                        SolverVariable solverVariable8 = constraintAnchorArr6[i11].mSolverVariable;
                                        ConstraintAnchor[] constraintAnchorArr7 = constraintWidget17.mListAnchors;
                                        arrayList = arrayList2;
                                        SolverVariable solverVariable9 = constraintAnchorArr7[i2].mSolverVariable;
                                        SolverVariable solverVariable10 = constraintAnchorArr7[i11].mSolverVariable;
                                        i6 = size;
                                        ArrayRow createRow = linearSystem.createRow();
                                        createRow.createRowEqualMatchDimensions(f5, f3, f6, solverVariable7, solverVariable8, solverVariable9, solverVariable10);
                                        linearSystem.addConstraint(createRow);
                                    } else {
                                        arrayList = arrayList2;
                                        i6 = size;
                                    }
                                    f5 = f6;
                                    constraintWidget16 = constraintWidget17;
                                    i5++;
                                    size = i6;
                                    arrayList2 = arrayList;
                                    f4 = 0.0f;
                                }
                            }
                        }
                        if (constraintWidget8 == null && (constraintWidget8 == constraintWidget9 || z6)) {
                            ConstraintAnchor constraintAnchor12 = constraintWidget6.mListAnchors[i2];
                            int i12 = i2 + 1;
                            ConstraintAnchor constraintAnchor13 = constraintWidget7.mListAnchors[i12];
                            ConstraintAnchor constraintAnchor14 = constraintAnchor12.mTarget;
                            SolverVariable solverVariable11 = constraintAnchor14 != null ? constraintAnchor14.mSolverVariable : null;
                            ConstraintAnchor constraintAnchor15 = constraintAnchor13.mTarget;
                            SolverVariable solverVariable12 = constraintAnchor15 != null ? constraintAnchor15.mSolverVariable : null;
                            ConstraintAnchor constraintAnchor16 = constraintWidget8.mListAnchors[i2];
                            ConstraintAnchor constraintAnchor17 = constraintWidget9.mListAnchors[i12];
                            if (!(solverVariable11 == null || solverVariable12 == null)) {
                                if (i == 0) {
                                    f = constraintWidget10.mHorizontalBiasPercent;
                                } else {
                                    f = constraintWidget10.mVerticalBiasPercent;
                                }
                                linearSystem.addCentering(constraintAnchor16.mSolverVariable, solverVariable11, constraintAnchor16.getMargin(), f, solverVariable12, constraintAnchor17.mSolverVariable, constraintAnchor17.getMargin(), 7);
                            }
                        } else if (z7 || constraintWidget8 == null) {
                            int i13 = 8;
                            if (z && constraintWidget8 != null) {
                                int i14 = chainHead.mWidgetsMatchCount;
                                boolean z10 = i14 <= 0 && chainHead.mWidgetsCount == i14;
                                constraintWidget = constraintWidget8;
                                ConstraintWidget constraintWidget18 = constraintWidget;
                                while (constraintWidget != null) {
                                    ConstraintWidget constraintWidget19 = constraintWidget.mNextChainWidget[i];
                                    while (constraintWidget19 != null && constraintWidget19.getVisibility() == i13) {
                                        constraintWidget19 = constraintWidget19.mNextChainWidget[i];
                                    }
                                    if (constraintWidget == constraintWidget8 || constraintWidget == constraintWidget9 || constraintWidget19 == null) {
                                        constraintWidget2 = constraintWidget18;
                                        i4 = 8;
                                    } else {
                                        ConstraintWidget constraintWidget20 = constraintWidget19 == constraintWidget9 ? null : constraintWidget19;
                                        ConstraintAnchor constraintAnchor18 = constraintWidget.mListAnchors[i2];
                                        SolverVariable solverVariable13 = constraintAnchor18.mSolverVariable;
                                        ConstraintAnchor constraintAnchor19 = constraintAnchor18.mTarget;
                                        if (constraintAnchor19 != null) {
                                            SolverVariable solverVariable14 = constraintAnchor19.mSolverVariable;
                                        }
                                        int i15 = i2 + 1;
                                        SolverVariable solverVariable15 = constraintWidget18.mListAnchors[i15].mSolverVariable;
                                        int margin2 = constraintAnchor18.getMargin();
                                        int margin3 = constraintWidget.mListAnchors[i15].getMargin();
                                        if (constraintWidget20 != null) {
                                            constraintAnchor4 = constraintWidget20.mListAnchors[i2];
                                            solverVariable3 = constraintAnchor4.mSolverVariable;
                                            ConstraintAnchor constraintAnchor20 = constraintAnchor4.mTarget;
                                            solverVariable2 = constraintAnchor20 != null ? constraintAnchor20.mSolverVariable : null;
                                        } else {
                                            constraintAnchor4 = constraintWidget9.mListAnchors[i2];
                                            solverVariable3 = constraintAnchor4 != null ? constraintAnchor4.mSolverVariable : null;
                                            solverVariable2 = constraintWidget.mListAnchors[i15].mSolverVariable;
                                        }
                                        if (constraintAnchor4 != null) {
                                            margin3 += constraintAnchor4.getMargin();
                                        }
                                        if (constraintWidget18 != null) {
                                            margin2 += constraintWidget18.mListAnchors[i15].getMargin();
                                        }
                                        int i16 = z10 ? 8 : 4;
                                        if (solverVariable13 == null || solverVariable15 == null || solverVariable3 == null || solverVariable2 == null) {
                                            constraintWidget3 = constraintWidget20;
                                            constraintWidget2 = constraintWidget18;
                                            i4 = 8;
                                        } else {
                                            constraintWidget3 = constraintWidget20;
                                            constraintWidget2 = constraintWidget18;
                                            i4 = 8;
                                            linearSystem.addCentering(solverVariable13, solverVariable15, margin2, 0.5f, solverVariable3, solverVariable2, margin3, i16);
                                        }
                                        constraintWidget19 = constraintWidget3;
                                    }
                                    if (constraintWidget.getVisibility() == i4) {
                                        constraintWidget = constraintWidget2;
                                    }
                                    constraintWidget18 = constraintWidget;
                                    i13 = 8;
                                    constraintWidget = constraintWidget19;
                                }
                                ConstraintAnchor constraintAnchor21 = constraintWidget8.mListAnchors[i2];
                                constraintAnchor = constraintWidget6.mListAnchors[i2].mTarget;
                                int i17 = i2 + 1;
                                constraintAnchor2 = constraintWidget9.mListAnchors[i17];
                                constraintAnchor3 = constraintWidget7.mListAnchors[i17].mTarget;
                                if (constraintAnchor == null) {
                                    i3 = 5;
                                } else if (constraintWidget8 != constraintWidget9) {
                                    i3 = 5;
                                    linearSystem.addEquality(constraintAnchor21.mSolverVariable, constraintAnchor.mSolverVariable, constraintAnchor21.getMargin(), 5);
                                } else {
                                    i3 = 5;
                                    if (constraintAnchor3 != null) {
                                        linearSystem.addCentering(constraintAnchor21.mSolverVariable, constraintAnchor.mSolverVariable, constraintAnchor21.getMargin(), 0.5f, constraintAnchor2.mSolverVariable, constraintAnchor3.mSolverVariable, constraintAnchor2.getMargin(), 5);
                                    }
                                }
                                if (!(constraintAnchor3 == null || constraintWidget8 == constraintWidget9)) {
                                    linearSystem.addEquality(constraintAnchor2.mSolverVariable, constraintAnchor3.mSolverVariable, -constraintAnchor2.getMargin(), i3);
                                }
                            }
                        } else {
                            int i18 = chainHead.mWidgetsMatchCount;
                            boolean z11 = i18 > 0 && chainHead.mWidgetsCount == i18;
                            ConstraintWidget constraintWidget21 = constraintWidget8;
                            ConstraintWidget constraintWidget22 = constraintWidget21;
                            while (constraintWidget21 != null) {
                                ConstraintWidget constraintWidget23 = constraintWidget21.mNextChainWidget[i];
                                while (true) {
                                    if (constraintWidget23 != null) {
                                        if (constraintWidget23.getVisibility() != 8) {
                                            break;
                                        }
                                        constraintWidget23 = constraintWidget23.mNextChainWidget[i];
                                    } else {
                                        break;
                                    }
                                }
                                if (constraintWidget23 != null || constraintWidget21 == constraintWidget9) {
                                    ConstraintAnchor constraintAnchor22 = constraintWidget21.mListAnchors[i2];
                                    SolverVariable solverVariable16 = constraintAnchor22.mSolverVariable;
                                    ConstraintAnchor constraintAnchor23 = constraintAnchor22.mTarget;
                                    SolverVariable solverVariable17 = constraintAnchor23 != null ? constraintAnchor23.mSolverVariable : null;
                                    if (constraintWidget22 != constraintWidget21) {
                                        solverVariable17 = constraintWidget22.mListAnchors[i2 + 1].mSolverVariable;
                                    } else if (constraintWidget21 == constraintWidget8 && constraintWidget22 == constraintWidget21) {
                                        ConstraintAnchor[] constraintAnchorArr8 = constraintWidget6.mListAnchors;
                                        solverVariable17 = constraintAnchorArr8[i2].mTarget != null ? constraintAnchorArr8[i2].mTarget.mSolverVariable : null;
                                    }
                                    int margin4 = constraintAnchor22.getMargin();
                                    int i19 = i2 + 1;
                                    int margin5 = constraintWidget21.mListAnchors[i19].getMargin();
                                    if (constraintWidget23 != null) {
                                        constraintAnchor5 = constraintWidget23.mListAnchors[i2];
                                        SolverVariable solverVariable18 = constraintAnchor5.mSolverVariable;
                                        solverVariable4 = constraintWidget21.mListAnchors[i19].mSolverVariable;
                                        solverVariable5 = solverVariable18;
                                    } else {
                                        constraintAnchor5 = constraintWidget7.mListAnchors[i19].mTarget;
                                        solverVariable5 = constraintAnchor5 != null ? constraintAnchor5.mSolverVariable : null;
                                        solverVariable4 = constraintWidget21.mListAnchors[i19].mSolverVariable;
                                    }
                                    if (constraintAnchor5 != null) {
                                        margin5 += constraintAnchor5.getMargin();
                                    }
                                    if (constraintWidget22 != null) {
                                        margin4 += constraintWidget22.mListAnchors[i19].getMargin();
                                    }
                                    if (!(solverVariable16 == null || solverVariable17 == null || solverVariable5 == null || solverVariable4 == null)) {
                                        if (constraintWidget21 == constraintWidget8) {
                                            margin4 = constraintWidget8.mListAnchors[i2].getMargin();
                                        }
                                        constraintWidget4 = constraintWidget23;
                                        linearSystem.addCentering(solverVariable16, solverVariable17, margin4, 0.5f, solverVariable5, solverVariable4, constraintWidget21 == constraintWidget9 ? constraintWidget9.mListAnchors[i19].getMargin() : margin5, z11 ? 8 : 5);
                                        if (constraintWidget21.getVisibility() == 8) {
                                            constraintWidget22 = constraintWidget21;
                                        }
                                        constraintWidget21 = constraintWidget4;
                                    }
                                }
                                constraintWidget4 = constraintWidget23;
                                if (constraintWidget21.getVisibility() == 8) {
                                }
                                constraintWidget21 = constraintWidget4;
                            }
                        }
                        if ((!z7 || z) && constraintWidget8 != null && constraintWidget8 != constraintWidget9) {
                            ConstraintAnchor constraintAnchor24 = constraintWidget8.mListAnchors[i2];
                            int i20 = i2 + 1;
                            ConstraintAnchor constraintAnchor25 = constraintWidget9.mListAnchors[i20];
                            ConstraintAnchor constraintAnchor26 = constraintAnchor24.mTarget;
                            solverVariable = constraintAnchor26 != null ? constraintAnchor26.mSolverVariable : null;
                            ConstraintAnchor constraintAnchor27 = constraintAnchor25.mTarget;
                            SolverVariable solverVariable19 = constraintAnchor27 != null ? constraintAnchor27.mSolverVariable : null;
                            if (constraintWidget7 != constraintWidget9) {
                                ConstraintAnchor constraintAnchor28 = constraintWidget7.mListAnchors[i20].mTarget;
                                solverVariable19 = constraintAnchor28 != null ? constraintAnchor28.mSolverVariable : null;
                            }
                            if (constraintWidget8 == constraintWidget9) {
                                ConstraintAnchor[] constraintAnchorArr9 = constraintWidget8.mListAnchors;
                                ConstraintAnchor constraintAnchor29 = constraintAnchorArr9[i2];
                                constraintAnchor25 = constraintAnchorArr9[i20];
                                constraintAnchor24 = constraintAnchor29;
                            }
                            if (solverVariable == null && solverVariable19 != null) {
                                int margin6 = constraintAnchor24.getMargin();
                                if (constraintWidget9 != null) {
                                    constraintWidget7 = constraintWidget9;
                                }
                                linearSystem.addCentering(constraintAnchor24.mSolverVariable, solverVariable, margin6, 0.5f, solverVariable19, constraintAnchor25.mSolverVariable, constraintWidget7.mListAnchors[i20].getMargin(), 5);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                if (z6) {
                    ConstraintAnchor constraintAnchor30 = constraintAnchor10.mTarget;
                    if (constraintAnchor30.mOwner == constraintWidgetContainer) {
                        linearSystem.addEquality(constraintAnchor10.mSolverVariable, constraintAnchor30.mSolverVariable, -constraintAnchor10.getMargin(), 4);
                    }
                }
                linearSystem.addLowerThan(constraintAnchor10.mSolverVariable, constraintWidget7.mListAnchors[i9].mTarget.mSolverVariable, -constraintAnchor10.getMargin(), 6);
                if (z5) {
                }
                ArrayList<ConstraintWidget> arrayList22 = chainHead.mWeightedMatchConstraintsWidgets;
                if (chainHead.mHasUndefinedWeights) {
                }
                float f42 = 0.0f;
                ConstraintWidget constraintWidget162 = null;
                i5 = 0;
                float f52 = 0.0f;
                while (i5 < size) {
                }
                if (constraintWidget8 == null) {
                }
                if (z7) {
                }
                int i132 = 8;
                int i142 = chainHead.mWidgetsMatchCount;
                if (i142 <= 0) {
                }
                constraintWidget = constraintWidget8;
                ConstraintWidget constraintWidget182 = constraintWidget;
                while (constraintWidget != null) {
                }
                ConstraintAnchor constraintAnchor212 = constraintWidget8.mListAnchors[i2];
                constraintAnchor = constraintWidget6.mListAnchors[i2].mTarget;
                int i172 = i2 + 1;
                constraintAnchor2 = constraintWidget9.mListAnchors[i172];
                constraintAnchor3 = constraintWidget7.mListAnchors[i172].mTarget;
                if (constraintAnchor == null) {
                }
                linearSystem.addEquality(constraintAnchor2.mSolverVariable, constraintAnchor3.mSolverVariable, -constraintAnchor2.getMargin(), i3);
                if (!z7) {
                }
                ConstraintAnchor constraintAnchor242 = constraintWidget8.mListAnchors[i2];
                int i202 = i2 + 1;
                ConstraintAnchor constraintAnchor252 = constraintWidget9.mListAnchors[i202];
                ConstraintAnchor constraintAnchor262 = constraintAnchor242.mTarget;
                if (constraintAnchor262 != null) {
                }
                ConstraintAnchor constraintAnchor272 = constraintAnchor252.mTarget;
                if (constraintAnchor272 != null) {
                }
                if (constraintWidget7 != constraintWidget9) {
                }
                if (constraintWidget8 == constraintWidget9) {
                }
                if (solverVariable == null) {
                    return;
                }
                return;
            }
        }
        if (z5) {
        }
        ArrayList<ConstraintWidget> arrayList222 = chainHead.mWeightedMatchConstraintsWidgets;
        if (chainHead.mHasUndefinedWeights) {
        }
        float f422 = 0.0f;
        ConstraintWidget constraintWidget1622 = null;
        i5 = 0;
        float f522 = 0.0f;
        while (i5 < size) {
        }
        if (constraintWidget8 == null) {
        }
        if (z7) {
        }
        int i1322 = 8;
        int i1422 = chainHead.mWidgetsMatchCount;
        if (i1422 <= 0) {
        }
        constraintWidget = constraintWidget8;
        ConstraintWidget constraintWidget1822 = constraintWidget;
        while (constraintWidget != null) {
        }
        ConstraintAnchor constraintAnchor2122 = constraintWidget8.mListAnchors[i2];
        constraintAnchor = constraintWidget6.mListAnchors[i2].mTarget;
        int i1722 = i2 + 1;
        constraintAnchor2 = constraintWidget9.mListAnchors[i1722];
        constraintAnchor3 = constraintWidget7.mListAnchors[i1722].mTarget;
        if (constraintAnchor == null) {
        }
        linearSystem.addEquality(constraintAnchor2.mSolverVariable, constraintAnchor3.mSolverVariable, -constraintAnchor2.getMargin(), i3);
        if (!z7) {
        }
        ConstraintAnchor constraintAnchor2422 = constraintWidget8.mListAnchors[i2];
        int i2022 = i2 + 1;
        ConstraintAnchor constraintAnchor2522 = constraintWidget9.mListAnchors[i2022];
        ConstraintAnchor constraintAnchor2622 = constraintAnchor2422.mTarget;
        if (constraintAnchor2622 != null) {
        }
        ConstraintAnchor constraintAnchor2722 = constraintAnchor2522.mTarget;
        if (constraintAnchor2722 != null) {
        }
        if (constraintWidget7 != constraintWidget9) {
        }
        if (constraintWidget8 == constraintWidget9) {
        }
        if (solverVariable == null) {
        }
    }
}
