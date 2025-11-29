package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;

class Chain {
    private static final boolean DEBUG = false;

    Chain() {
    }

    static void applyChainConstraints(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, int i) {
        int i2;
        ChainHead[] chainHeadArr;
        int i3;
        int i4 = 0;
        if (i == 0) {
            i2 = constraintWidgetContainer.mHorizontalChainsSize;
            chainHeadArr = constraintWidgetContainer.mHorizontalChainsArray;
            i3 = i2;
            i2 = 0;
        } else {
            i2 = 2;
            int i5 = constraintWidgetContainer.mVerticalChainsSize;
            i3 = i5;
            chainHeadArr = constraintWidgetContainer.mVerticalChainsArray;
        }
        while (i4 < i3) {
            ChainHead chainHead = chainHeadArr[i4];
            chainHead.define();
            applyChainConstraints(constraintWidgetContainer, linearSystem, i, i2, chainHead);
            i4++;
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static void applyChainConstraints(androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer r38, androidx.constraintlayout.solver.LinearSystem r39, int r40, int r41, androidx.constraintlayout.solver.widgets.ChainHead r42) {
        /*
        r0 = r38;
        r9 = r39;
        r1 = r42;
        r10 = r1.mFirst;
        r11 = r1.mLast;
        r12 = r1.mFirstVisibleWidget;
        r13 = r1.mLastVisibleWidget;
        r2 = r1.mHead;
        r3 = r1.mTotalWeight;
        r4 = r1.mFirstMatchConstraintWidget;
        r4 = r1.mLastMatchConstraintWidget;
        r4 = r0.mListDimensionBehaviors;
        r4 = r4[r40];
        r5 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        r7 = 1;
        if (r4 != r5) goto L_0x0021;
    L_0x001f:
        r4 = 1;
        goto L_0x0022;
    L_0x0021:
        r4 = 0;
    L_0x0022:
        r5 = 2;
        if (r40 != 0) goto L_0x0038;
    L_0x0025:
        r8 = r2.mHorizontalChainStyle;
        if (r8 != 0) goto L_0x002b;
    L_0x0029:
        r8 = 1;
        goto L_0x002c;
    L_0x002b:
        r8 = 0;
    L_0x002c:
        r14 = r2.mHorizontalChainStyle;
        if (r14 != r7) goto L_0x0032;
    L_0x0030:
        r14 = 1;
        goto L_0x0033;
    L_0x0032:
        r14 = 0;
    L_0x0033:
        r15 = r2.mHorizontalChainStyle;
        if (r15 != r5) goto L_0x004c;
    L_0x0037:
        goto L_0x004a;
    L_0x0038:
        r8 = r2.mVerticalChainStyle;
        if (r8 != 0) goto L_0x003e;
    L_0x003c:
        r8 = 1;
        goto L_0x003f;
    L_0x003e:
        r8 = 0;
    L_0x003f:
        r14 = r2.mVerticalChainStyle;
        if (r14 != r7) goto L_0x0045;
    L_0x0043:
        r14 = 1;
        goto L_0x0046;
    L_0x0045:
        r14 = 0;
    L_0x0046:
        r15 = r2.mVerticalChainStyle;
        if (r15 != r5) goto L_0x004c;
    L_0x004a:
        r5 = 1;
        goto L_0x004d;
    L_0x004c:
        r5 = 0;
    L_0x004d:
        r15 = r8;
        r8 = r10;
        r16 = r14;
        r14 = r5;
        r5 = 0;
    L_0x0053:
        r22 = 0;
        if (r5 != 0) goto L_0x0133;
    L_0x0057:
        r6 = r8.mListAnchors;
        r6 = r6[r41];
        if (r14 == 0) goto L_0x0060;
    L_0x005d:
        r23 = 1;
        goto L_0x0062;
    L_0x0060:
        r23 = 4;
    L_0x0062:
        r24 = r6.getMargin();
        r7 = r8.mListDimensionBehaviors;
        r7 = r7[r40];
        r26 = r3;
        r3 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r7 != r3) goto L_0x0078;
    L_0x0070:
        r3 = r8.mResolvedMatchConstraintDefault;
        r3 = r3[r40];
        if (r3 != 0) goto L_0x0078;
    L_0x0076:
        r3 = 1;
        goto L_0x0079;
    L_0x0078:
        r3 = 0;
    L_0x0079:
        r7 = r6.mTarget;
        if (r7 == 0) goto L_0x0085;
    L_0x007d:
        if (r8 == r10) goto L_0x0085;
    L_0x007f:
        r7 = r7.getMargin();
        r24 = r24 + r7;
    L_0x0085:
        r7 = r24;
        if (r14 == 0) goto L_0x0092;
    L_0x0089:
        if (r8 == r10) goto L_0x0092;
    L_0x008b:
        if (r8 == r12) goto L_0x0092;
    L_0x008d:
        r24 = r5;
        r23 = 5;
        goto L_0x0094;
    L_0x0092:
        r24 = r5;
    L_0x0094:
        r5 = r6.mTarget;
        if (r5 == 0) goto L_0x00cb;
    L_0x0098:
        if (r8 != r12) goto L_0x00a7;
    L_0x009a:
        r27 = r15;
        r15 = r6.mSolverVariable;
        r5 = r5.mSolverVariable;
        r28 = r2;
        r2 = 6;
        r9.addGreaterThan(r15, r5, r7, r2);
        goto L_0x00b3;
    L_0x00a7:
        r28 = r2;
        r27 = r15;
        r2 = r6.mSolverVariable;
        r5 = r5.mSolverVariable;
        r15 = 7;
        r9.addGreaterThan(r2, r5, r7, r15);
    L_0x00b3:
        if (r3 == 0) goto L_0x00bf;
    L_0x00b5:
        if (r14 != 0) goto L_0x00bf;
    L_0x00b7:
        r2 = r6.mTarget;
        r2 = r2.mOwner;
        if (r2 != r0) goto L_0x00bf;
    L_0x00bd:
        r2 = 5;
        goto L_0x00c1;
    L_0x00bf:
        r2 = r23;
    L_0x00c1:
        r3 = r6.mSolverVariable;
        r5 = r6.mTarget;
        r5 = r5.mSolverVariable;
        r9.addEquality(r3, r5, r7, r2);
        goto L_0x00cf;
    L_0x00cb:
        r28 = r2;
        r27 = r15;
    L_0x00cf:
        if (r4 == 0) goto L_0x0104;
    L_0x00d1:
        r2 = r8.getVisibility();
        r3 = 8;
        if (r2 == r3) goto L_0x00f3;
    L_0x00d9:
        r2 = r8.mListDimensionBehaviors;
        r2 = r2[r40];
        r3 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r2 != r3) goto L_0x00f3;
    L_0x00e1:
        r2 = r8.mListAnchors;
        r3 = r41 + 1;
        r3 = r2[r3];
        r3 = r3.mSolverVariable;
        r2 = r2[r41];
        r2 = r2.mSolverVariable;
        r5 = 5;
        r6 = 0;
        r9.addGreaterThan(r3, r2, r6, r5);
        goto L_0x00f4;
    L_0x00f3:
        r6 = 0;
    L_0x00f4:
        r2 = r8.mListAnchors;
        r2 = r2[r41];
        r2 = r2.mSolverVariable;
        r3 = r0.mListAnchors;
        r3 = r3[r41];
        r3 = r3.mSolverVariable;
        r5 = 7;
        r9.addGreaterThan(r2, r3, r6, r5);
    L_0x0104:
        r2 = r8.mListAnchors;
        r3 = r41 + 1;
        r2 = r2[r3];
        r2 = r2.mTarget;
        if (r2 == 0) goto L_0x0123;
    L_0x010e:
        r2 = r2.mOwner;
        r3 = r2.mListAnchors;
        r5 = r3[r41];
        r5 = r5.mTarget;
        if (r5 == 0) goto L_0x0123;
    L_0x0118:
        r3 = r3[r41];
        r3 = r3.mTarget;
        r3 = r3.mOwner;
        if (r3 == r8) goto L_0x0121;
    L_0x0120:
        goto L_0x0123;
    L_0x0121:
        r22 = r2;
    L_0x0123:
        if (r22 == 0) goto L_0x012a;
    L_0x0125:
        r8 = r22;
        r5 = r24;
        goto L_0x012b;
    L_0x012a:
        r5 = 1;
    L_0x012b:
        r3 = r26;
        r15 = r27;
        r2 = r28;
        goto L_0x0053;
    L_0x0133:
        r28 = r2;
        r26 = r3;
        r27 = r15;
        if (r13 == 0) goto L_0x019c;
    L_0x013b:
        r2 = r11.mListAnchors;
        r3 = r41 + 1;
        r2 = r2[r3];
        r2 = r2.mTarget;
        if (r2 == 0) goto L_0x019c;
    L_0x0145:
        r2 = r13.mListAnchors;
        r2 = r2[r3];
        r5 = r13.mListDimensionBehaviors;
        r5 = r5[r40];
        r6 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r5 != r6) goto L_0x0159;
    L_0x0151:
        r5 = r13.mResolvedMatchConstraintDefault;
        r5 = r5[r40];
        if (r5 != 0) goto L_0x0159;
    L_0x0157:
        r5 = 1;
        goto L_0x015a;
    L_0x0159:
        r5 = 0;
    L_0x015a:
        if (r5 == 0) goto L_0x0172;
    L_0x015c:
        if (r14 != 0) goto L_0x0172;
    L_0x015e:
        r5 = r2.mTarget;
        r6 = r5.mOwner;
        if (r6 != r0) goto L_0x0172;
    L_0x0164:
        r6 = r2.mSolverVariable;
        r5 = r5.mSolverVariable;
        r7 = r2.getMargin();
        r7 = -r7;
        r8 = 5;
        r9.addEquality(r6, r5, r7, r8);
        goto L_0x0188;
    L_0x0172:
        r8 = 5;
        if (r14 == 0) goto L_0x0188;
    L_0x0175:
        r5 = r2.mTarget;
        r6 = r5.mOwner;
        if (r6 != r0) goto L_0x0188;
    L_0x017b:
        r6 = r2.mSolverVariable;
        r5 = r5.mSolverVariable;
        r7 = r2.getMargin();
        r7 = -r7;
        r15 = 4;
        r9.addEquality(r6, r5, r7, r15);
    L_0x0188:
        r5 = r2.mSolverVariable;
        r6 = r11.mListAnchors;
        r3 = r6[r3];
        r3 = r3.mTarget;
        r3 = r3.mSolverVariable;
        r2 = r2.getMargin();
        r2 = -r2;
        r6 = 6;
        r9.addLowerThan(r5, r3, r2, r6);
        goto L_0x019d;
    L_0x019c:
        r8 = 5;
    L_0x019d:
        if (r4 == 0) goto L_0x01b7;
    L_0x019f:
        r0 = r0.mListAnchors;
        r2 = r41 + 1;
        r0 = r0[r2];
        r0 = r0.mSolverVariable;
        r3 = r11.mListAnchors;
        r4 = r3[r2];
        r4 = r4.mSolverVariable;
        r2 = r3[r2];
        r2 = r2.getMargin();
        r3 = 7;
        r9.addGreaterThan(r0, r4, r2, r3);
    L_0x01b7:
        r0 = r1.mWeightedMatchConstraintsWidgets;
        if (r0 == 0) goto L_0x0266;
    L_0x01bb:
        r2 = r0.size();
        r3 = 1;
        if (r2 <= r3) goto L_0x0266;
    L_0x01c2:
        r4 = r1.mHasUndefinedWeights;
        if (r4 == 0) goto L_0x01ce;
    L_0x01c6:
        r4 = r1.mHasComplexMatchWeights;
        if (r4 != 0) goto L_0x01ce;
    L_0x01ca:
        r4 = r1.mWidgetsMatchCount;
        r4 = (float) r4;
        goto L_0x01d0;
    L_0x01ce:
        r4 = r26;
    L_0x01d0:
        r5 = 0;
        r7 = r22;
        r6 = 0;
        r30 = 0;
    L_0x01d6:
        if (r6 >= r2) goto L_0x0266;
    L_0x01d8:
        r15 = r0.get(r6);
        r15 = (androidx.constraintlayout.solver.widgets.ConstraintWidget) r15;
        r3 = r15.mWeight;
        r3 = r3[r40];
        r20 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1));
        if (r20 >= 0) goto L_0x0202;
    L_0x01e6:
        r3 = r1.mHasComplexMatchWeights;
        if (r3 == 0) goto L_0x01fd;
    L_0x01ea:
        r3 = r15.mListAnchors;
        r15 = r41 + 1;
        r15 = r3[r15];
        r15 = r15.mSolverVariable;
        r3 = r3[r41];
        r3 = r3.mSolverVariable;
        r5 = 0;
        r8 = 4;
        r9.addEquality(r15, r3, r5, r8);
        r8 = 7;
        goto L_0x0218;
    L_0x01fd:
        r8 = 4;
        r3 = 1065353216; // 0x3f800000 float:1.0 double:5.263544247E-315;
        r5 = 0;
        goto L_0x0203;
    L_0x0202:
        r8 = 4;
    L_0x0203:
        r23 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1));
        if (r23 != 0) goto L_0x021d;
    L_0x0207:
        r3 = r15.mListAnchors;
        r15 = r41 + 1;
        r15 = r3[r15];
        r15 = r15.mSolverVariable;
        r3 = r3[r41];
        r3 = r3.mSolverVariable;
        r5 = 0;
        r8 = 7;
        r9.addEquality(r15, r3, r5, r8);
    L_0x0218:
        r25 = r0;
        r21 = r2;
        goto L_0x025b;
    L_0x021d:
        r5 = 0;
        r8 = 7;
        if (r7 == 0) goto L_0x0254;
    L_0x0221:
        r7 = r7.mListAnchors;
        r5 = r7[r41];
        r5 = r5.mSolverVariable;
        r21 = r41 + 1;
        r7 = r7[r21];
        r7 = r7.mSolverVariable;
        r8 = r15.mListAnchors;
        r25 = r0;
        r0 = r8[r41];
        r0 = r0.mSolverVariable;
        r8 = r8[r21];
        r8 = r8.mSolverVariable;
        r21 = r2;
        r2 = r39.createRow();
        r29 = r2;
        r31 = r4;
        r32 = r3;
        r33 = r5;
        r34 = r7;
        r35 = r0;
        r36 = r8;
        r29.createRowEqualMatchDimensions(r30, r31, r32, r33, r34, r35, r36);
        r9.addConstraint(r2);
        goto L_0x0258;
    L_0x0254:
        r25 = r0;
        r21 = r2;
    L_0x0258:
        r30 = r3;
        r7 = r15;
    L_0x025b:
        r6 = r6 + 1;
        r2 = r21;
        r0 = r25;
        r3 = 1;
        r5 = 0;
        r8 = 5;
        goto L_0x01d6;
    L_0x0266:
        if (r12 == 0) goto L_0x02bb;
    L_0x0268:
        if (r12 == r13) goto L_0x026c;
    L_0x026a:
        if (r14 == 0) goto L_0x02bb;
    L_0x026c:
        r0 = r10.mListAnchors;
        r0 = r0[r41];
        r1 = r11.mListAnchors;
        r2 = r41 + 1;
        r1 = r1[r2];
        r0 = r0.mTarget;
        if (r0 == 0) goto L_0x027e;
    L_0x027a:
        r0 = r0.mSolverVariable;
        r3 = r0;
        goto L_0x0280;
    L_0x027e:
        r3 = r22;
    L_0x0280:
        r0 = r1.mTarget;
        if (r0 == 0) goto L_0x0288;
    L_0x0284:
        r0 = r0.mSolverVariable;
        r5 = r0;
        goto L_0x028a;
    L_0x0288:
        r5 = r22;
    L_0x028a:
        r0 = r12.mListAnchors;
        r0 = r0[r41];
        r1 = r13.mListAnchors;
        r1 = r1[r2];
        if (r3 == 0) goto L_0x04de;
    L_0x0294:
        if (r5 == 0) goto L_0x04de;
    L_0x0296:
        if (r40 != 0) goto L_0x029d;
    L_0x0298:
        r2 = r28;
        r2 = r2.mHorizontalBiasPercent;
        goto L_0x02a1;
    L_0x029d:
        r2 = r28;
        r2 = r2.mVerticalBiasPercent;
    L_0x02a1:
        r4 = r2;
        r6 = r0.getMargin();
        r7 = r1.getMargin();
        r2 = r0.mSolverVariable;
        r8 = r1.mSolverVariable;
        r10 = 5;
        r0 = r39;
        r1 = r2;
        r2 = r3;
        r3 = r6;
        r6 = r8;
        r8 = r10;
        r0.addCentering(r1, r2, r3, r4, r5, r6, r7, r8);
        goto L_0x04de;
    L_0x02bb:
        if (r27 == 0) goto L_0x03b3;
    L_0x02bd:
        if (r12 == 0) goto L_0x03b3;
    L_0x02bf:
        r0 = r1.mWidgetsMatchCount;
        if (r0 <= 0) goto L_0x02ca;
    L_0x02c3:
        r1 = r1.mWidgetsCount;
        if (r1 != r0) goto L_0x02ca;
    L_0x02c7:
        r17 = 1;
        goto L_0x02cc;
    L_0x02ca:
        r17 = 0;
    L_0x02cc:
        r14 = r12;
        r15 = r14;
    L_0x02ce:
        if (r14 == 0) goto L_0x04de;
    L_0x02d0:
        r0 = r14.mNextChainWidget;
        r0 = r0[r40];
        r8 = r0;
    L_0x02d5:
        if (r8 == 0) goto L_0x02e4;
    L_0x02d7:
        r0 = r8.getVisibility();
        r6 = 8;
        if (r0 != r6) goto L_0x02e6;
    L_0x02df:
        r0 = r8.mNextChainWidget;
        r8 = r0[r40];
        goto L_0x02d5;
    L_0x02e4:
        r6 = 8;
    L_0x02e6:
        if (r8 != 0) goto L_0x02f3;
    L_0x02e8:
        if (r14 != r13) goto L_0x02eb;
    L_0x02ea:
        goto L_0x02f3;
    L_0x02eb:
        r18 = r8;
        r19 = 5;
        r20 = 7;
        goto L_0x03a6;
    L_0x02f3:
        r0 = r14.mListAnchors;
        r0 = r0[r41];
        r1 = r0.mSolverVariable;
        r2 = r0.mTarget;
        if (r2 == 0) goto L_0x0300;
    L_0x02fd:
        r2 = r2.mSolverVariable;
        goto L_0x0302;
    L_0x0300:
        r2 = r22;
    L_0x0302:
        if (r15 == r14) goto L_0x030d;
    L_0x0304:
        r2 = r15.mListAnchors;
        r3 = r41 + 1;
        r2 = r2[r3];
        r2 = r2.mSolverVariable;
        goto L_0x0322;
    L_0x030d:
        if (r14 != r12) goto L_0x0322;
    L_0x030f:
        if (r15 != r14) goto L_0x0322;
    L_0x0311:
        r2 = r10.mListAnchors;
        r3 = r2[r41];
        r3 = r3.mTarget;
        if (r3 == 0) goto L_0x0320;
    L_0x0319:
        r2 = r2[r41];
        r2 = r2.mTarget;
        r2 = r2.mSolverVariable;
        goto L_0x0322;
    L_0x0320:
        r2 = r22;
    L_0x0322:
        r0 = r0.getMargin();
        r3 = r14.mListAnchors;
        r4 = r41 + 1;
        r3 = r3[r4];
        r3 = r3.getMargin();
        if (r8 == 0) goto L_0x0344;
    L_0x0332:
        r5 = r8.mListAnchors;
        r5 = r5[r41];
        r7 = r5.mSolverVariable;
        r6 = r14.mListAnchors;
        r6 = r6[r4];
        r6 = r6.mSolverVariable;
        r37 = r7;
        r7 = r6;
        r6 = r37;
        goto L_0x0357;
    L_0x0344:
        r5 = r11.mListAnchors;
        r5 = r5[r4];
        r5 = r5.mTarget;
        if (r5 == 0) goto L_0x034f;
    L_0x034c:
        r6 = r5.mSolverVariable;
        goto L_0x0351;
    L_0x034f:
        r6 = r22;
    L_0x0351:
        r7 = r14.mListAnchors;
        r7 = r7[r4];
        r7 = r7.mSolverVariable;
    L_0x0357:
        if (r5 == 0) goto L_0x035e;
    L_0x0359:
        r5 = r5.getMargin();
        r3 = r3 + r5;
    L_0x035e:
        if (r15 == 0) goto L_0x0369;
    L_0x0360:
        r5 = r15.mListAnchors;
        r5 = r5[r4];
        r5 = r5.getMargin();
        r0 = r0 + r5;
    L_0x0369:
        if (r1 == 0) goto L_0x02eb;
    L_0x036b:
        if (r2 == 0) goto L_0x02eb;
    L_0x036d:
        if (r6 == 0) goto L_0x02eb;
    L_0x036f:
        if (r7 == 0) goto L_0x02eb;
    L_0x0371:
        if (r14 != r12) goto L_0x037b;
    L_0x0373:
        r0 = r12.mListAnchors;
        r0 = r0[r41];
        r0 = r0.getMargin();
    L_0x037b:
        r5 = r0;
        if (r14 != r13) goto L_0x0389;
    L_0x037e:
        r0 = r13.mListAnchors;
        r0 = r0[r4];
        r0 = r0.getMargin();
        r18 = r0;
        goto L_0x038b;
    L_0x0389:
        r18 = r3;
    L_0x038b:
        if (r17 == 0) goto L_0x0390;
    L_0x038d:
        r21 = 7;
        goto L_0x0392;
    L_0x0390:
        r21 = 5;
    L_0x0392:
        r4 = 1056964608; // 0x3f000000 float:0.5 double:5.222099017E-315;
        r0 = r39;
        r3 = r5;
        r5 = r6;
        r19 = 5;
        r20 = 7;
        r6 = r7;
        r7 = r18;
        r18 = r8;
        r8 = r21;
        r0.addCentering(r1, r2, r3, r4, r5, r6, r7, r8);
    L_0x03a6:
        r0 = r14.getVisibility();
        r8 = 8;
        if (r0 == r8) goto L_0x03af;
    L_0x03ae:
        r15 = r14;
    L_0x03af:
        r14 = r18;
        goto L_0x02ce;
    L_0x03b3:
        r8 = 8;
        r20 = 7;
        if (r16 == 0) goto L_0x04de;
    L_0x03b9:
        if (r12 == 0) goto L_0x04de;
    L_0x03bb:
        r0 = r1.mWidgetsMatchCount;
        if (r0 <= 0) goto L_0x03c6;
    L_0x03bf:
        r1 = r1.mWidgetsCount;
        if (r1 != r0) goto L_0x03c6;
    L_0x03c3:
        r17 = 1;
        goto L_0x03c8;
    L_0x03c6:
        r17 = 0;
    L_0x03c8:
        r14 = r12;
        r15 = r14;
    L_0x03ca:
        if (r14 == 0) goto L_0x0480;
    L_0x03cc:
        r0 = r14.mNextChainWidget;
        r0 = r0[r40];
    L_0x03d0:
        if (r0 == 0) goto L_0x03dd;
    L_0x03d2:
        r1 = r0.getVisibility();
        if (r1 != r8) goto L_0x03dd;
    L_0x03d8:
        r0 = r0.mNextChainWidget;
        r0 = r0[r40];
        goto L_0x03d0;
    L_0x03dd:
        if (r14 == r12) goto L_0x046d;
    L_0x03df:
        if (r14 == r13) goto L_0x046d;
    L_0x03e1:
        if (r0 == 0) goto L_0x046d;
    L_0x03e3:
        if (r0 != r13) goto L_0x03e8;
    L_0x03e5:
        r7 = r22;
        goto L_0x03e9;
    L_0x03e8:
        r7 = r0;
    L_0x03e9:
        r0 = r14.mListAnchors;
        r0 = r0[r41];
        r1 = r0.mSolverVariable;
        r2 = r0.mTarget;
        if (r2 == 0) goto L_0x03f5;
    L_0x03f3:
        r2 = r2.mSolverVariable;
    L_0x03f5:
        r2 = r15.mListAnchors;
        r3 = r41 + 1;
        r2 = r2[r3];
        r2 = r2.mSolverVariable;
        r0 = r0.getMargin();
        r4 = r14.mListAnchors;
        r4 = r4[r3];
        r4 = r4.getMargin();
        if (r7 == 0) goto L_0x041b;
    L_0x040b:
        r5 = r7.mListAnchors;
        r5 = r5[r41];
        r6 = r5.mSolverVariable;
        r8 = r5.mTarget;
        if (r8 == 0) goto L_0x0418;
    L_0x0415:
        r8 = r8.mSolverVariable;
        goto L_0x042c;
    L_0x0418:
        r8 = r22;
        goto L_0x042c;
    L_0x041b:
        r5 = r13.mListAnchors;
        r5 = r5[r41];
        if (r5 == 0) goto L_0x0424;
    L_0x0421:
        r6 = r5.mSolverVariable;
        goto L_0x0426;
    L_0x0424:
        r6 = r22;
    L_0x0426:
        r8 = r14.mListAnchors;
        r8 = r8[r3];
        r8 = r8.mSolverVariable;
    L_0x042c:
        if (r5 == 0) goto L_0x0433;
    L_0x042e:
        r5 = r5.getMargin();
        r4 = r4 + r5;
    L_0x0433:
        r18 = r4;
        if (r15 == 0) goto L_0x0440;
    L_0x0437:
        r4 = r15.mListAnchors;
        r3 = r4[r3];
        r3 = r3.getMargin();
        r0 = r0 + r3;
    L_0x0440:
        r3 = r0;
        if (r17 == 0) goto L_0x0446;
    L_0x0443:
        r19 = 7;
        goto L_0x0448;
    L_0x0446:
        r19 = 4;
    L_0x0448:
        if (r1 == 0) goto L_0x0464;
    L_0x044a:
        if (r2 == 0) goto L_0x0464;
    L_0x044c:
        if (r6 == 0) goto L_0x0464;
    L_0x044e:
        if (r8 == 0) goto L_0x0464;
    L_0x0450:
        r4 = 1056964608; // 0x3f000000 float:0.5 double:5.222099017E-315;
        r0 = r39;
        r5 = r6;
        r6 = r8;
        r21 = r7;
        r7 = r18;
        r18 = r15;
        r15 = 8;
        r8 = r19;
        r0.addCentering(r1, r2, r3, r4, r5, r6, r7, r8);
        goto L_0x046a;
    L_0x0464:
        r21 = r7;
        r18 = r15;
        r15 = 8;
    L_0x046a:
        r0 = r21;
        goto L_0x0471;
    L_0x046d:
        r18 = r15;
        r15 = 8;
    L_0x0471:
        r1 = r14.getVisibility();
        if (r1 == r15) goto L_0x0478;
    L_0x0477:
        goto L_0x047a;
    L_0x0478:
        r14 = r18;
    L_0x047a:
        r15 = r14;
        r8 = 8;
        r14 = r0;
        goto L_0x03ca;
    L_0x0480:
        r0 = r12.mListAnchors;
        r0 = r0[r41];
        r1 = r10.mListAnchors;
        r1 = r1[r41];
        r1 = r1.mTarget;
        r2 = r13.mListAnchors;
        r3 = r41 + 1;
        r10 = r2[r3];
        r2 = r11.mListAnchors;
        r2 = r2[r3];
        r14 = r2.mTarget;
        if (r1 == 0) goto L_0x04cd;
    L_0x0498:
        if (r12 == r13) goto L_0x04a7;
    L_0x049a:
        r2 = r0.mSolverVariable;
        r1 = r1.mSolverVariable;
        r0 = r0.getMargin();
        r15 = 4;
        r9.addEquality(r2, r1, r0, r15);
        goto L_0x04ce;
    L_0x04a7:
        r15 = 4;
        if (r14 == 0) goto L_0x04ce;
    L_0x04aa:
        r2 = r0.mSolverVariable;
        r3 = r1.mSolverVariable;
        r4 = r0.getMargin();
        r5 = 1056964608; // 0x3f000000 float:0.5 double:5.222099017E-315;
        r6 = r10.mSolverVariable;
        r7 = r14.mSolverVariable;
        r8 = r10.getMargin();
        r17 = 4;
        r0 = r39;
        r1 = r2;
        r2 = r3;
        r3 = r4;
        r4 = r5;
        r5 = r6;
        r6 = r7;
        r7 = r8;
        r8 = r17;
        r0.addCentering(r1, r2, r3, r4, r5, r6, r7, r8);
        goto L_0x04ce;
    L_0x04cd:
        r15 = 4;
    L_0x04ce:
        if (r14 == 0) goto L_0x04de;
    L_0x04d0:
        if (r12 == r13) goto L_0x04de;
    L_0x04d2:
        r0 = r10.mSolverVariable;
        r1 = r14.mSolverVariable;
        r2 = r10.getMargin();
        r2 = -r2;
        r9.addEquality(r0, r1, r2, r15);
    L_0x04de:
        if (r27 != 0) goto L_0x04e2;
    L_0x04e0:
        if (r16 == 0) goto L_0x0542;
    L_0x04e2:
        if (r12 == 0) goto L_0x0542;
    L_0x04e4:
        r0 = r12.mListAnchors;
        r0 = r0[r41];
        r1 = r13.mListAnchors;
        r2 = r41 + 1;
        r1 = r1[r2];
        r3 = r0.mTarget;
        if (r3 == 0) goto L_0x04f5;
    L_0x04f2:
        r3 = r3.mSolverVariable;
        goto L_0x04f7;
    L_0x04f5:
        r3 = r22;
    L_0x04f7:
        r4 = r1.mTarget;
        if (r4 == 0) goto L_0x04fe;
    L_0x04fb:
        r4 = r4.mSolverVariable;
        goto L_0x0500;
    L_0x04fe:
        r4 = r22;
    L_0x0500:
        if (r11 == r13) goto L_0x050f;
    L_0x0502:
        r4 = r11.mListAnchors;
        r4 = r4[r2];
        r4 = r4.mTarget;
        if (r4 == 0) goto L_0x050d;
    L_0x050a:
        r4 = r4.mSolverVariable;
        goto L_0x050f;
    L_0x050d:
        r4 = r22;
    L_0x050f:
        r5 = r4;
        if (r12 != r13) goto L_0x051d;
    L_0x0512:
        r0 = r12.mListAnchors;
        r1 = r0[r41];
        r0 = r0[r2];
        r37 = r1;
        r1 = r0;
        r0 = r37;
    L_0x051d:
        if (r3 == 0) goto L_0x0542;
    L_0x051f:
        if (r5 == 0) goto L_0x0542;
    L_0x0521:
        r4 = 1056964608; // 0x3f000000 float:0.5 double:5.222099017E-315;
        r6 = r0.getMargin();
        if (r13 != 0) goto L_0x052a;
    L_0x0529:
        goto L_0x052b;
    L_0x052a:
        r11 = r13;
    L_0x052b:
        r7 = r11.mListAnchors;
        r2 = r7[r2];
        r7 = r2.getMargin();
        r2 = r0.mSolverVariable;
        r8 = r1.mSolverVariable;
        r10 = 5;
        r0 = r39;
        r1 = r2;
        r2 = r3;
        r3 = r6;
        r6 = r8;
        r8 = r10;
        r0.addCentering(r1, r2, r3, r4, r5, r6, r7, r8);
    L_0x0542:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.Chain.applyChainConstraints(androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer, androidx.constraintlayout.solver.LinearSystem, int, int, androidx.constraintlayout.solver.widgets.ChainHead):void");
    }
}
