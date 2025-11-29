package android.support.constraint.solver.widgets;

import android.support.constraint.solver.ArrayRow;
import android.support.constraint.solver.LinearSystem;
import android.support.constraint.solver.SolverVariable;
import android.support.constraint.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class Chain {
    private static final boolean DEBUG = false;

    Chain() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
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
            applyChainConstraints(constraintWidgetContainer, linearSystem, i, i3, chainHead);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
        if (r2.mHorizontalChainStyle == 2) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0048, code lost:
        if (r2.mVerticalChainStyle == 2) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004a, code lost:
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x004c, code lost:
        r5 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0265 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02ba A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x03ac A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x04d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:289:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x051a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x03a4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:329:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void applyChainConstraints(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, int i, int i2, ChainHead chainHead) {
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
        ArrayList<ConstraintWidget> arrayList2;
        int i6;
        boolean z4;
        ConstraintWidget constraintWidget5;
        boolean z5;
        int i7;
        ConstraintWidget constraintWidget6 = chainHead.mFirst;
        ConstraintWidget constraintWidget7 = chainHead.mLast;
        ConstraintWidget constraintWidget8 = chainHead.mFirstVisibleWidget;
        ConstraintWidget constraintWidget9 = chainHead.mLastVisibleWidget;
        ConstraintWidget constraintWidget10 = chainHead.mHead;
        float f2 = chainHead.mTotalWeight;
        ConstraintWidget constraintWidget11 = chainHead.mFirstMatchConstraintWidget;
        ConstraintWidget constraintWidget12 = chainHead.mLastMatchConstraintWidget;
        boolean z6 = constraintWidgetContainer.mListDimensionBehaviors[i] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (i == 0) {
            z2 = constraintWidget10.mHorizontalChainStyle == 0;
            z = constraintWidget10.mHorizontalChainStyle == 1;
        } else {
            z2 = constraintWidget10.mVerticalChainStyle == 0;
            z = constraintWidget10.mVerticalChainStyle == 1;
        }
        boolean z7 = z2;
        ConstraintWidget constraintWidget13 = constraintWidget6;
        boolean z8 = z;
        boolean z9 = z3;
        boolean z10 = false;
        while (true) {
            ConstraintWidget constraintWidget14 = null;
            if (z10) {
                break;
            }
            ConstraintAnchor constraintAnchor6 = constraintWidget13.mListAnchors[i2];
            int i8 = z9 ? 1 : 4;
            int margin = constraintAnchor6.getMargin();
            f2 = f2;
            boolean z11 = constraintWidget13.mListDimensionBehaviors[i] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget13.mResolvedMatchConstraintDefault[i] == 0;
            ConstraintAnchor constraintAnchor7 = constraintAnchor6.mTarget;
            if (!(constraintAnchor7 == null || constraintWidget13 == constraintWidget6)) {
                margin += constraintAnchor7.getMargin();
            }
            int i9 = margin;
            if (!z9 || constraintWidget13 == constraintWidget6 || constraintWidget13 == constraintWidget8) {
                z4 = z10;
            } else {
                z4 = z10;
                i8 = 5;
            }
            ConstraintAnchor constraintAnchor8 = constraintAnchor6.mTarget;
            if (constraintAnchor8 != null) {
                if (constraintWidget13 == constraintWidget8) {
                    z5 = z7;
                    constraintWidget5 = constraintWidget10;
                    linearSystem.addGreaterThan(constraintAnchor6.mSolverVariable, constraintAnchor8.mSolverVariable, i9, 6);
                } else {
                    constraintWidget5 = constraintWidget10;
                    z5 = z7;
                    linearSystem.addGreaterThan(constraintAnchor6.mSolverVariable, constraintAnchor8.mSolverVariable, i9, 8);
                }
                linearSystem.addEquality(constraintAnchor6.mSolverVariable, constraintAnchor6.mTarget.mSolverVariable, i9, (!z11 || z9) ? i8 : 5);
            } else {
                constraintWidget5 = constraintWidget10;
                z5 = z7;
            }
            if (z6) {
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
                z10 = z4;
            } else {
                z10 = true;
            }
            z7 = z5;
            constraintWidget10 = constraintWidget5;
        }
        ConstraintWidget constraintWidget16 = constraintWidget10;
        float f3 = f2;
        boolean z12 = z7;
        if (constraintWidget9 != null) {
            int i10 = i2 + 1;
            if (constraintWidget7.mListAnchors[i10].mTarget != null) {
                ConstraintAnchor constraintAnchor10 = constraintWidget9.mListAnchors[i10];
                if ((constraintWidget9.mListDimensionBehaviors[i] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget9.mResolvedMatchConstraintDefault[i] == 0) && !z9) {
                    ConstraintAnchor constraintAnchor11 = constraintAnchor10.mTarget;
                    if (constraintAnchor11.mOwner == constraintWidgetContainer) {
                        linearSystem.addEquality(constraintAnchor10.mSolverVariable, constraintAnchor11.mSolverVariable, -constraintAnchor10.getMargin(), 5);
                        linearSystem.addLowerThan(constraintAnchor10.mSolverVariable, constraintWidget7.mListAnchors[i10].mTarget.mSolverVariable, -constraintAnchor10.getMargin(), 6);
                        if (z6) {
                            int i11 = i2 + 1;
                            SolverVariable solverVariable6 = constraintWidgetContainer.mListAnchors[i11].mSolverVariable;
                            ConstraintAnchor[] constraintAnchorArr3 = constraintWidget7.mListAnchors;
                            linearSystem.addGreaterThan(solverVariable6, constraintAnchorArr3[i11].mSolverVariable, constraintAnchorArr3[i11].getMargin(), 8);
                        }
                        arrayList = chainHead.mWeightedMatchConstraintsWidgets;
                        if (arrayList != null && (size = arrayList.size()) > 1) {
                            if (!chainHead.mHasUndefinedWeights && !chainHead.mHasComplexMatchWeights) {
                                f3 = chainHead.mWidgetsMatchCount;
                            }
                            float f4 = 0.0f;
                            ConstraintWidget constraintWidget17 = null;
                            i5 = 0;
                            float f5 = 0.0f;
                            while (i5 < size) {
                                ConstraintWidget constraintWidget18 = arrayList.get(i5);
                                float f6 = constraintWidget18.mWeight[i];
                                if (f6 < f4) {
                                    if (chainHead.mHasComplexMatchWeights) {
                                        ConstraintAnchor[] constraintAnchorArr4 = constraintWidget18.mListAnchors;
                                        linearSystem.addEquality(constraintAnchorArr4[i2 + 1].mSolverVariable, constraintAnchorArr4[i2].mSolverVariable, 0, 4);
                                        arrayList2 = arrayList;
                                        i6 = size;
                                        i5++;
                                        size = i6;
                                        arrayList = arrayList2;
                                        f4 = 0.0f;
                                    } else {
                                        f6 = 1.0f;
                                        f4 = 0.0f;
                                    }
                                }
                                if (f6 == f4) {
                                    ConstraintAnchor[] constraintAnchorArr5 = constraintWidget18.mListAnchors;
                                    linearSystem.addEquality(constraintAnchorArr5[i2 + 1].mSolverVariable, constraintAnchorArr5[i2].mSolverVariable, 0, 8);
                                    arrayList2 = arrayList;
                                    i6 = size;
                                    i5++;
                                    size = i6;
                                    arrayList = arrayList2;
                                    f4 = 0.0f;
                                } else {
                                    if (constraintWidget17 != null) {
                                        ConstraintAnchor[] constraintAnchorArr6 = constraintWidget17.mListAnchors;
                                        SolverVariable solverVariable7 = constraintAnchorArr6[i2].mSolverVariable;
                                        int i12 = i2 + 1;
                                        SolverVariable solverVariable8 = constraintAnchorArr6[i12].mSolverVariable;
                                        ConstraintAnchor[] constraintAnchorArr7 = constraintWidget18.mListAnchors;
                                        arrayList2 = arrayList;
                                        SolverVariable solverVariable9 = constraintAnchorArr7[i2].mSolverVariable;
                                        SolverVariable solverVariable10 = constraintAnchorArr7[i12].mSolverVariable;
                                        i6 = size;
                                        ArrayRow createRow = linearSystem.createRow();
                                        createRow.createRowEqualMatchDimensions(f5, f3, f6, solverVariable7, solverVariable8, solverVariable9, solverVariable10);
                                        linearSystem.addConstraint(createRow);
                                    } else {
                                        arrayList2 = arrayList;
                                        i6 = size;
                                    }
                                    f5 = f6;
                                    constraintWidget17 = constraintWidget18;
                                    i5++;
                                    size = i6;
                                    arrayList = arrayList2;
                                    f4 = 0.0f;
                                }
                            }
                        }
                        if (constraintWidget8 == null && (constraintWidget8 == constraintWidget9 || z9)) {
                            ConstraintAnchor constraintAnchor12 = constraintWidget6.mListAnchors[i2];
                            int i13 = i2 + 1;
                            ConstraintAnchor constraintAnchor13 = constraintWidget7.mListAnchors[i13];
                            ConstraintAnchor constraintAnchor14 = constraintAnchor12.mTarget;
                            SolverVariable solverVariable11 = constraintAnchor14 != null ? constraintAnchor14.mSolverVariable : null;
                            ConstraintAnchor constraintAnchor15 = constraintAnchor13.mTarget;
                            SolverVariable solverVariable12 = constraintAnchor15 != null ? constraintAnchor15.mSolverVariable : null;
                            ConstraintAnchor constraintAnchor16 = constraintWidget8.mListAnchors[i2];
                            ConstraintAnchor constraintAnchor17 = constraintWidget9.mListAnchors[i13];
                            if (!(solverVariable11 == null || solverVariable12 == null)) {
                                if (i == 0) {
                                    f = constraintWidget16.mHorizontalBiasPercent;
                                } else {
                                    f = constraintWidget16.mVerticalBiasPercent;
                                }
                                linearSystem.addCentering(constraintAnchor16.mSolverVariable, solverVariable11, constraintAnchor16.getMargin(), f, solverVariable12, constraintAnchor17.mSolverVariable, constraintAnchor17.getMargin(), 7);
                            }
                        } else if (z12 || constraintWidget8 == null) {
                            int i14 = 8;
                            if (z8 && constraintWidget8 != null) {
                                int i15 = chainHead.mWidgetsMatchCount;
                                boolean z13 = i15 <= 0 && chainHead.mWidgetsCount == i15;
                                constraintWidget = constraintWidget8;
                                ConstraintWidget constraintWidget19 = constraintWidget;
                                while (constraintWidget != null) {
                                    ConstraintWidget constraintWidget20 = constraintWidget.mNextChainWidget[i];
                                    while (constraintWidget20 != null && constraintWidget20.getVisibility() == i14) {
                                        constraintWidget20 = constraintWidget20.mNextChainWidget[i];
                                    }
                                    if (constraintWidget == constraintWidget8 || constraintWidget == constraintWidget9 || constraintWidget20 == null) {
                                        constraintWidget2 = constraintWidget19;
                                        i4 = 8;
                                    } else {
                                        ConstraintWidget constraintWidget21 = constraintWidget20 == constraintWidget9 ? null : constraintWidget20;
                                        ConstraintAnchor constraintAnchor18 = constraintWidget.mListAnchors[i2];
                                        SolverVariable solverVariable13 = constraintAnchor18.mSolverVariable;
                                        ConstraintAnchor constraintAnchor19 = constraintAnchor18.mTarget;
                                        if (constraintAnchor19 != null) {
                                            SolverVariable solverVariable14 = constraintAnchor19.mSolverVariable;
                                        }
                                        int i16 = i2 + 1;
                                        SolverVariable solverVariable15 = constraintWidget19.mListAnchors[i16].mSolverVariable;
                                        int margin2 = constraintAnchor18.getMargin();
                                        int margin3 = constraintWidget.mListAnchors[i16].getMargin();
                                        if (constraintWidget21 != null) {
                                            constraintAnchor4 = constraintWidget21.mListAnchors[i2];
                                            solverVariable3 = constraintAnchor4.mSolverVariable;
                                            ConstraintAnchor constraintAnchor20 = constraintAnchor4.mTarget;
                                            solverVariable2 = constraintAnchor20 != null ? constraintAnchor20.mSolverVariable : null;
                                        } else {
                                            constraintAnchor4 = constraintWidget9.mListAnchors[i2];
                                            solverVariable3 = constraintAnchor4 != null ? constraintAnchor4.mSolverVariable : null;
                                            solverVariable2 = constraintWidget.mListAnchors[i16].mSolverVariable;
                                        }
                                        if (constraintAnchor4 != null) {
                                            margin3 += constraintAnchor4.getMargin();
                                        }
                                        int i17 = margin3;
                                        if (constraintWidget19 != null) {
                                            margin2 += constraintWidget19.mListAnchors[i16].getMargin();
                                        }
                                        int i18 = margin2;
                                        int i19 = z13 ? 8 : 4;
                                        if (solverVariable13 == null || solverVariable15 == null || solverVariable3 == null || solverVariable2 == null) {
                                            constraintWidget3 = constraintWidget21;
                                            constraintWidget2 = constraintWidget19;
                                            i4 = 8;
                                        } else {
                                            constraintWidget3 = constraintWidget21;
                                            constraintWidget2 = constraintWidget19;
                                            i4 = 8;
                                            linearSystem.addCentering(solverVariable13, solverVariable15, i18, 0.5f, solverVariable3, solverVariable2, i17, i19);
                                        }
                                        constraintWidget20 = constraintWidget3;
                                    }
                                    if (constraintWidget.getVisibility() == i4) {
                                        constraintWidget = constraintWidget2;
                                    }
                                    constraintWidget19 = constraintWidget;
                                    i14 = 8;
                                    constraintWidget = constraintWidget20;
                                }
                                ConstraintAnchor constraintAnchor21 = constraintWidget8.mListAnchors[i2];
                                constraintAnchor = constraintWidget6.mListAnchors[i2].mTarget;
                                int i20 = i2 + 1;
                                constraintAnchor2 = constraintWidget9.mListAnchors[i20];
                                constraintAnchor3 = constraintWidget7.mListAnchors[i20].mTarget;
                                if (constraintAnchor != null) {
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
                            int i21 = chainHead.mWidgetsMatchCount;
                            boolean z14 = i21 > 0 && chainHead.mWidgetsCount == i21;
                            ConstraintWidget constraintWidget22 = constraintWidget8;
                            ConstraintWidget constraintWidget23 = constraintWidget22;
                            while (constraintWidget22 != null) {
                                ConstraintWidget constraintWidget24 = constraintWidget22.mNextChainWidget[i];
                                while (constraintWidget24 != null && constraintWidget24.getVisibility() == 8) {
                                    constraintWidget24 = constraintWidget24.mNextChainWidget[i];
                                }
                                if (constraintWidget24 != null || constraintWidget22 == constraintWidget9) {
                                    ConstraintAnchor constraintAnchor22 = constraintWidget22.mListAnchors[i2];
                                    SolverVariable solverVariable16 = constraintAnchor22.mSolverVariable;
                                    ConstraintAnchor constraintAnchor23 = constraintAnchor22.mTarget;
                                    SolverVariable solverVariable17 = constraintAnchor23 != null ? constraintAnchor23.mSolverVariable : null;
                                    if (constraintWidget23 != constraintWidget22) {
                                        solverVariable17 = constraintWidget23.mListAnchors[i2 + 1].mSolverVariable;
                                    } else if (constraintWidget22 == constraintWidget8 && constraintWidget23 == constraintWidget22) {
                                        ConstraintAnchor[] constraintAnchorArr8 = constraintWidget6.mListAnchors;
                                        solverVariable17 = constraintAnchorArr8[i2].mTarget != null ? constraintAnchorArr8[i2].mTarget.mSolverVariable : null;
                                    }
                                    int margin4 = constraintAnchor22.getMargin();
                                    int i22 = i2 + 1;
                                    int margin5 = constraintWidget22.mListAnchors[i22].getMargin();
                                    if (constraintWidget24 != null) {
                                        constraintAnchor5 = constraintWidget24.mListAnchors[i2];
                                        SolverVariable solverVariable18 = constraintAnchor5.mSolverVariable;
                                        solverVariable4 = constraintWidget22.mListAnchors[i22].mSolverVariable;
                                        solverVariable5 = solverVariable18;
                                    } else {
                                        constraintAnchor5 = constraintWidget7.mListAnchors[i22].mTarget;
                                        solverVariable5 = constraintAnchor5 != null ? constraintAnchor5.mSolverVariable : null;
                                        solverVariable4 = constraintWidget22.mListAnchors[i22].mSolverVariable;
                                    }
                                    if (constraintAnchor5 != null) {
                                        margin5 += constraintAnchor5.getMargin();
                                    }
                                    if (constraintWidget23 != null) {
                                        margin4 += constraintWidget23.mListAnchors[i22].getMargin();
                                    }
                                    if (!(solverVariable16 == null || solverVariable17 == null || solverVariable5 == null || solverVariable4 == null)) {
                                        if (constraintWidget22 == constraintWidget8) {
                                            margin4 = constraintWidget8.mListAnchors[i2].getMargin();
                                        }
                                        int i23 = margin4;
                                        constraintWidget4 = constraintWidget24;
                                        linearSystem.addCentering(solverVariable16, solverVariable17, i23, 0.5f, solverVariable5, solverVariable4, constraintWidget22 == constraintWidget9 ? constraintWidget9.mListAnchors[i22].getMargin() : margin5, z14 ? 8 : 5);
                                        if (constraintWidget22.getVisibility() == 8) {
                                            constraintWidget23 = constraintWidget22;
                                        }
                                        constraintWidget22 = constraintWidget4;
                                    }
                                }
                                constraintWidget4 = constraintWidget24;
                                if (constraintWidget22.getVisibility() == 8) {
                                }
                                constraintWidget22 = constraintWidget4;
                            }
                        }
                        if ((!z12 || z8) && constraintWidget8 != null && constraintWidget8 != constraintWidget9) {
                            ConstraintAnchor constraintAnchor24 = constraintWidget8.mListAnchors[i2];
                            int i24 = i2 + 1;
                            ConstraintAnchor constraintAnchor25 = constraintWidget9.mListAnchors[i24];
                            ConstraintAnchor constraintAnchor26 = constraintAnchor24.mTarget;
                            solverVariable = constraintAnchor26 != null ? constraintAnchor26.mSolverVariable : null;
                            ConstraintAnchor constraintAnchor27 = constraintAnchor25.mTarget;
                            SolverVariable solverVariable19 = constraintAnchor27 != null ? constraintAnchor27.mSolverVariable : null;
                            if (constraintWidget7 != constraintWidget9) {
                                ConstraintAnchor constraintAnchor28 = constraintWidget7.mListAnchors[i24].mTarget;
                                solverVariable19 = constraintAnchor28 != null ? constraintAnchor28.mSolverVariable : null;
                            }
                            SolverVariable solverVariable20 = solverVariable19;
                            if (constraintWidget8 == constraintWidget9) {
                                ConstraintAnchor[] constraintAnchorArr9 = constraintWidget8.mListAnchors;
                                constraintAnchor24 = constraintAnchorArr9[i2];
                                constraintAnchor25 = constraintAnchorArr9[i24];
                            }
                            if (solverVariable == null && solverVariable20 != null) {
                                int margin6 = constraintAnchor24.getMargin();
                                if (constraintWidget9 != null) {
                                    constraintWidget7 = constraintWidget9;
                                }
                                linearSystem.addCentering(constraintAnchor24.mSolverVariable, solverVariable, margin6, 0.5f, solverVariable20, constraintAnchor25.mSolverVariable, constraintWidget7.mListAnchors[i24].getMargin(), 5);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                if (z9) {
                    ConstraintAnchor constraintAnchor29 = constraintAnchor10.mTarget;
                    if (constraintAnchor29.mOwner == constraintWidgetContainer) {
                        linearSystem.addEquality(constraintAnchor10.mSolverVariable, constraintAnchor29.mSolverVariable, -constraintAnchor10.getMargin(), 4);
                    }
                }
                linearSystem.addLowerThan(constraintAnchor10.mSolverVariable, constraintWidget7.mListAnchors[i10].mTarget.mSolverVariable, -constraintAnchor10.getMargin(), 6);
                if (z6) {
                }
                arrayList = chainHead.mWeightedMatchConstraintsWidgets;
                if (arrayList != null) {
                    if (!chainHead.mHasUndefinedWeights) {
                    }
                    float f42 = 0.0f;
                    ConstraintWidget constraintWidget172 = null;
                    i5 = 0;
                    float f52 = 0.0f;
                    while (i5 < size) {
                    }
                }
                if (constraintWidget8 == null) {
                }
                if (z12) {
                }
                int i142 = 8;
                if (z8) {
                    int i152 = chainHead.mWidgetsMatchCount;
                    if (i152 <= 0) {
                    }
                    constraintWidget = constraintWidget8;
                    ConstraintWidget constraintWidget192 = constraintWidget;
                    while (constraintWidget != null) {
                    }
                    ConstraintAnchor constraintAnchor212 = constraintWidget8.mListAnchors[i2];
                    constraintAnchor = constraintWidget6.mListAnchors[i2].mTarget;
                    int i202 = i2 + 1;
                    constraintAnchor2 = constraintWidget9.mListAnchors[i202];
                    constraintAnchor3 = constraintWidget7.mListAnchors[i202].mTarget;
                    if (constraintAnchor != null) {
                    }
                    if (constraintAnchor3 == null) {
                        linearSystem.addEquality(constraintAnchor2.mSolverVariable, constraintAnchor3.mSolverVariable, -constraintAnchor2.getMargin(), i3);
                    }
                }
                if (!z12) {
                }
                ConstraintAnchor constraintAnchor242 = constraintWidget8.mListAnchors[i2];
                int i242 = i2 + 1;
                ConstraintAnchor constraintAnchor252 = constraintWidget9.mListAnchors[i242];
                ConstraintAnchor constraintAnchor262 = constraintAnchor242.mTarget;
                if (constraintAnchor262 != null) {
                }
                ConstraintAnchor constraintAnchor272 = constraintAnchor252.mTarget;
                if (constraintAnchor272 != null) {
                }
                if (constraintWidget7 != constraintWidget9) {
                }
                SolverVariable solverVariable202 = solverVariable19;
                if (constraintWidget8 == constraintWidget9) {
                }
                if (solverVariable == null) {
                    return;
                }
                return;
            }
        }
        if (z6) {
        }
        arrayList = chainHead.mWeightedMatchConstraintsWidgets;
        if (arrayList != null) {
        }
        if (constraintWidget8 == null) {
        }
        if (z12) {
        }
        int i1422 = 8;
        if (z8) {
        }
        if (!z12) {
        }
        ConstraintAnchor constraintAnchor2422 = constraintWidget8.mListAnchors[i2];
        int i2422 = i2 + 1;
        ConstraintAnchor constraintAnchor2522 = constraintWidget9.mListAnchors[i2422];
        ConstraintAnchor constraintAnchor2622 = constraintAnchor2422.mTarget;
        if (constraintAnchor2622 != null) {
        }
        ConstraintAnchor constraintAnchor2722 = constraintAnchor2522.mTarget;
        if (constraintAnchor2722 != null) {
        }
        if (constraintWidget7 != constraintWidget9) {
        }
        SolverVariable solverVariable2022 = solverVariable19;
        if (constraintWidget8 == constraintWidget9) {
        }
        if (solverVariable == null) {
        }
    }
}
