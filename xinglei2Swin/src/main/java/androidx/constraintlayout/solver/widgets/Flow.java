package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class Flow extends VirtualLayout {
    public static final int HORIZONTAL_ALIGN_CENTER = 2;
    public static final int HORIZONTAL_ALIGN_END = 1;
    public static final int HORIZONTAL_ALIGN_START = 0;
    public static final int VERTICAL_ALIGN_BASELINE = 3;
    public static final int VERTICAL_ALIGN_BOTTOM = 1;
    public static final int VERTICAL_ALIGN_CENTER = 2;
    public static final int VERTICAL_ALIGN_TOP = 0;
    public static final int WRAP_ALIGNED = 2;
    public static final int WRAP_CHAIN = 1;
    public static final int WRAP_NONE = 0;
    private ConstraintWidget[] mAlignedBiggestElementsInCols = null;
    private ConstraintWidget[] mAlignedBiggestElementsInRows = null;
    private int[] mAlignedDimensions = null;
    private ArrayList<WidgetsList> mChainList = new ArrayList();
    private ConstraintWidget[] mDisplayedWidgets;
    private int mDisplayedWidgetsCount = 0;
    private float mFirstHorizontalBias = 0.5f;
    private int mFirstHorizontalStyle = -1;
    private float mFirstVerticalBias = 0.5f;
    private int mFirstVerticalStyle = -1;
    private int mHorizontalAlign = 2;
    private float mHorizontalBias = 0.5f;
    private int mHorizontalGap = 0;
    private int mHorizontalStyle = -1;
    private float mLastHorizontalBias = 0.5f;
    private int mLastHorizontalStyle = -1;
    private float mLastVerticalBias = 0.5f;
    private int mLastVerticalStyle = -1;
    private int mMaxElementsWrap = -1;
    private int mOrientation = 0;
    private int mVerticalAlign = 2;
    private float mVerticalBias = 0.5f;
    private int mVerticalGap = 0;
    private int mVerticalStyle = -1;
    private int mWrapMode = 0;

    private class WidgetsList {
        private ConstraintWidget biggest = null;
        int biggestDimension = 0;
        private ConstraintAnchor mBottom;
        private int mCount = 0;
        private int mHeight = 0;
        private ConstraintAnchor mLeft;
        private int mMax = 0;
        private int mNbMatchConstraintsWidgets = 0;
        private int mOrientation = 0;
        private int mPaddingBottom = 0;
        private int mPaddingLeft = 0;
        private int mPaddingRight = 0;
        private int mPaddingTop = 0;
        private ConstraintAnchor mRight;
        private int mStartIndex = 0;
        private ConstraintAnchor mTop;
        private int mWidth = 0;

        public WidgetsList(int i, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i2) {
            this.mOrientation = i;
            this.mLeft = constraintAnchor;
            this.mTop = constraintAnchor2;
            this.mRight = constraintAnchor3;
            this.mBottom = constraintAnchor4;
            this.mPaddingLeft = Flow.this.getPaddingLeft();
            this.mPaddingTop = Flow.this.getPaddingTop();
            this.mPaddingRight = Flow.this.getPaddingRight();
            this.mPaddingBottom = Flow.this.getPaddingBottom();
            this.mMax = i2;
        }

        public void setup(int i, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i2, int i3, int i4, int i5, int i6) {
            this.mOrientation = i;
            this.mLeft = constraintAnchor;
            this.mTop = constraintAnchor2;
            this.mRight = constraintAnchor3;
            this.mBottom = constraintAnchor4;
            this.mPaddingLeft = i2;
            this.mPaddingTop = i3;
            this.mPaddingRight = i4;
            this.mPaddingBottom = i5;
            this.mMax = i6;
        }

        public void clear() {
            this.biggestDimension = 0;
            this.biggest = null;
            this.mWidth = 0;
            this.mHeight = 0;
            this.mStartIndex = 0;
            this.mCount = 0;
            this.mNbMatchConstraintsWidgets = 0;
        }

        public void setStartIndex(int i) {
            this.mStartIndex = i;
        }

        public int getWidth() {
            if (this.mOrientation == 0) {
                return this.mWidth - Flow.this.mHorizontalGap;
            }
            return this.mWidth;
        }

        public int getHeight() {
            if (this.mOrientation == 1) {
                return this.mHeight - Flow.this.mVerticalGap;
            }
            return this.mHeight;
        }

        public void add(ConstraintWidget constraintWidget) {
            int i = 0;
            int access$200;
            int access$000;
            if (this.mOrientation == 0) {
                if (constraintWidget.getHorizontalDimensionBehaviour() == DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.mNbMatchConstraintsWidgets++;
                }
                access$200 = Flow.this.getWidgetWidth(constraintWidget, this.mMax);
                access$000 = Flow.this.mHorizontalGap;
                if (constraintWidget.getVisibility() != 8) {
                    i = access$000;
                }
                this.mWidth += access$200 + i;
                access$200 = Flow.this.getWidgetHeight(constraintWidget, this.mMax);
                if (this.biggest == null || this.biggestDimension < access$200) {
                    this.biggest = constraintWidget;
                    this.biggestDimension = access$200;
                    this.mHeight = access$200;
                }
            } else {
                if (constraintWidget.getVerticalDimensionBehaviour() == DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.mNbMatchConstraintsWidgets++;
                }
                access$200 = Flow.this.getWidgetWidth(constraintWidget, this.mMax);
                access$000 = Flow.this.getWidgetHeight(constraintWidget, this.mMax);
                int access$100 = Flow.this.mVerticalGap;
                if (constraintWidget.getVisibility() != 8) {
                    i = access$100;
                }
                this.mHeight += access$000 + i;
                if (this.biggest == null || this.biggestDimension < access$200) {
                    this.biggest = constraintWidget;
                    this.biggestDimension = access$200;
                    this.mWidth = access$200;
                }
            }
            this.mCount++;
        }

        public void createConstraints(boolean z, int i, boolean z2) {
            int i2;
            int i3 = this.mCount;
            for (i2 = 0; i2 < i3; i2++) {
                ConstraintWidget constraintWidget = Flow.this.mDisplayedWidgets[r0.mStartIndex + i2];
                if (constraintWidget != null) {
                    constraintWidget.resetAnchors();
                }
            }
            if (i3 == 0) {
                return;
            }
            if (r0.biggest != null) {
                Object obj = (z2 && i == 0) ? 1 : null;
                int i4 = 0;
                int i5 = -1;
                int i6 = -1;
                while (i4 < i3) {
                    if (Flow.this.mDisplayedWidgets[r0.mStartIndex + (z ? (i3 - 1) - i4 : i4)].getVisibility() == 0) {
                        if (i5 == -1) {
                            i5 = i4;
                        }
                        i6 = i4;
                    }
                    i4++;
                }
                ConstraintWidget constraintWidget2;
                ConstraintWidget constraintWidget3;
                if (r0.mOrientation == 0) {
                    ConstraintWidget constraintWidget4;
                    constraintWidget2 = r0.biggest;
                    constraintWidget2.setVerticalChainStyle(Flow.this.mVerticalStyle);
                    int i7 = r0.mPaddingTop;
                    if (i > 0) {
                        i7 += Flow.this.mVerticalGap;
                    }
                    constraintWidget2.mTop.connect(r0.mTop, i7);
                    if (z2) {
                        constraintWidget2.mBottom.connect(r0.mBottom, r0.mPaddingBottom);
                    }
                    if (i > 0) {
                        r0.mTop.mOwner.mBottom.connect(constraintWidget2.mTop, 0);
                    }
                    if (Flow.this.mVerticalAlign == 3 && !constraintWidget2.hasBaseline()) {
                        i7 = 0;
                        while (i7 < i3) {
                            constraintWidget4 = Flow.this.mDisplayedWidgets[r0.mStartIndex + (z ? (i3 - 1) - i7 : i7)];
                            if (constraintWidget4.hasBaseline()) {
                                break;
                            }
                            i7++;
                        }
                    }
                    constraintWidget4 = constraintWidget2;
                    constraintWidget3 = null;
                    i4 = 0;
                    while (i4 < i3) {
                        int i8 = z ? (i3 - 1) - i4 : i4;
                        ConstraintWidget constraintWidget5 = Flow.this.mDisplayedWidgets[r0.mStartIndex + i8];
                        if (i4 == 0) {
                            constraintWidget5.connect(constraintWidget5.mLeft, r0.mLeft, r0.mPaddingLeft);
                        }
                        if (i8 == 0) {
                            i2 = Flow.this.mHorizontalStyle;
                            float access$800 = Flow.this.mHorizontalBias;
                            if (r0.mStartIndex == 0 && Flow.this.mFirstHorizontalStyle != -1) {
                                i2 = Flow.this.mFirstHorizontalStyle;
                                access$800 = Flow.this.mFirstHorizontalBias;
                            } else if (z2 && Flow.this.mLastHorizontalStyle != -1) {
                                i2 = Flow.this.mLastHorizontalStyle;
                                access$800 = Flow.this.mLastHorizontalBias;
                            }
                            constraintWidget5.setHorizontalChainStyle(i2);
                            constraintWidget5.setHorizontalBiasPercent(access$800);
                        }
                        if (i4 == i3 - 1) {
                            constraintWidget5.connect(constraintWidget5.mRight, r0.mRight, r0.mPaddingRight);
                        }
                        if (constraintWidget3 != null) {
                            constraintWidget5.mLeft.connect(constraintWidget3.mRight, Flow.this.mHorizontalGap);
                            if (i4 == i5) {
                                constraintWidget5.mLeft.setGoneMargin(r0.mPaddingLeft);
                            }
                            constraintWidget3.mRight.connect(constraintWidget5.mLeft, 0);
                            if (i4 == i6 + 1) {
                                constraintWidget3.mRight.setGoneMargin(r0.mPaddingRight);
                            }
                        }
                        if (constraintWidget5 != constraintWidget2) {
                            if (Flow.this.mVerticalAlign == 3 && constraintWidget4.hasBaseline() && constraintWidget5 != constraintWidget4 && constraintWidget5.hasBaseline()) {
                                constraintWidget5.mBaseline.connect(constraintWidget4.mBaseline, 0);
                            } else {
                                i2 = Flow.this.mVerticalAlign;
                                if (i2 == 0) {
                                    constraintWidget5.mTop.connect(constraintWidget2.mTop, 0);
                                } else if (i2 == 1) {
                                    constraintWidget5.mBottom.connect(constraintWidget2.mBottom, 0);
                                } else if (obj != null) {
                                    constraintWidget5.mTop.connect(r0.mTop, r0.mPaddingTop);
                                    constraintWidget5.mBottom.connect(r0.mBottom, r0.mPaddingBottom);
                                } else {
                                    constraintWidget5.mTop.connect(constraintWidget2.mTop, 0);
                                    constraintWidget5.mBottom.connect(constraintWidget2.mBottom, 0);
                                }
                            }
                        }
                        i4++;
                        constraintWidget3 = constraintWidget5;
                    }
                    return;
                }
                ConstraintWidget constraintWidget6 = r0.biggest;
                constraintWidget6.setHorizontalChainStyle(Flow.this.mHorizontalStyle);
                int i9 = r0.mPaddingLeft;
                if (i > 0) {
                    i9 += Flow.this.mHorizontalGap;
                }
                if (z) {
                    constraintWidget6.mRight.connect(r0.mRight, i9);
                    if (z2) {
                        constraintWidget6.mLeft.connect(r0.mLeft, r0.mPaddingRight);
                    }
                    if (i > 0) {
                        r0.mRight.mOwner.mLeft.connect(constraintWidget6.mRight, 0);
                    }
                } else {
                    constraintWidget6.mLeft.connect(r0.mLeft, i9);
                    if (z2) {
                        constraintWidget6.mRight.connect(r0.mRight, r0.mPaddingRight);
                    }
                    if (i > 0) {
                        r0.mLeft.mOwner.mRight.connect(constraintWidget6.mLeft, 0);
                    }
                }
                constraintWidget2 = null;
                i4 = 0;
                while (i4 < i3) {
                    int access$500;
                    constraintWidget3 = Flow.this.mDisplayedWidgets[r0.mStartIndex + i4];
                    if (i4 == 0) {
                        constraintWidget3.connect(constraintWidget3.mTop, r0.mTop, r0.mPaddingTop);
                        access$500 = Flow.this.mVerticalStyle;
                        float access$1300 = Flow.this.mVerticalBias;
                        if (r0.mStartIndex == 0 && Flow.this.mFirstVerticalStyle != -1) {
                            access$500 = Flow.this.mFirstVerticalStyle;
                            access$1300 = Flow.this.mFirstVerticalBias;
                        } else if (z2 && Flow.this.mLastVerticalStyle != -1) {
                            access$500 = Flow.this.mLastVerticalStyle;
                            access$1300 = Flow.this.mLastVerticalBias;
                        }
                        constraintWidget3.setVerticalChainStyle(access$500);
                        constraintWidget3.setVerticalBiasPercent(access$1300);
                    }
                    if (i4 == i3 - 1) {
                        constraintWidget3.connect(constraintWidget3.mBottom, r0.mBottom, r0.mPaddingBottom);
                    }
                    if (constraintWidget2 != null) {
                        constraintWidget3.mTop.connect(constraintWidget2.mBottom, Flow.this.mVerticalGap);
                        if (i4 == i5) {
                            constraintWidget3.mTop.setGoneMargin(r0.mPaddingTop);
                        }
                        constraintWidget2.mBottom.connect(constraintWidget3.mTop, 0);
                        if (i4 == i6 + 1) {
                            constraintWidget2.mBottom.setGoneMargin(r0.mPaddingBottom);
                        }
                    }
                    if (constraintWidget3 != constraintWidget6) {
                        if (z) {
                            access$500 = Flow.this.mHorizontalAlign;
                            if (access$500 == 0) {
                                constraintWidget3.mRight.connect(constraintWidget6.mRight, 0);
                            } else if (access$500 == 1) {
                                constraintWidget3.mLeft.connect(constraintWidget6.mLeft, 0);
                            } else if (access$500 == 2) {
                                constraintWidget3.mLeft.connect(constraintWidget6.mLeft, 0);
                                constraintWidget3.mRight.connect(constraintWidget6.mRight, 0);
                            }
                        } else {
                            access$500 = Flow.this.mHorizontalAlign;
                            if (access$500 == 0) {
                                constraintWidget3.mLeft.connect(constraintWidget6.mLeft, 0);
                            } else if (access$500 == 1) {
                                constraintWidget3.mRight.connect(constraintWidget6.mRight, 0);
                            } else if (access$500 == 2) {
                                if (obj != null) {
                                    constraintWidget3.mLeft.connect(r0.mLeft, r0.mPaddingLeft);
                                    constraintWidget3.mRight.connect(r0.mRight, r0.mPaddingRight);
                                } else {
                                    constraintWidget3.mLeft.connect(constraintWidget6.mLeft, 0);
                                    constraintWidget3.mRight.connect(constraintWidget6.mRight, 0);
                                }
                            }
                            i4++;
                            constraintWidget2 = constraintWidget3;
                        }
                    }
                    i4++;
                    constraintWidget2 = constraintWidget3;
                }
            }
        }

        public void measureMatchConstraints(int i) {
            int i2 = this.mNbMatchConstraintsWidgets;
            if (i2 != 0) {
                int i3 = this.mCount;
                i /= i2;
                for (i2 = 0; i2 < i3; i2++) {
                    ConstraintWidget constraintWidget = Flow.this.mDisplayedWidgets[this.mStartIndex + i2];
                    if (this.mOrientation == 0) {
                        if (constraintWidget != null && constraintWidget.getHorizontalDimensionBehaviour() == DimensionBehaviour.MATCH_CONSTRAINT) {
                            Flow.this.measure(constraintWidget, DimensionBehaviour.FIXED, i, constraintWidget.getVerticalDimensionBehaviour(), constraintWidget.getHeight());
                        }
                    } else if (constraintWidget != null && constraintWidget.getVerticalDimensionBehaviour() == DimensionBehaviour.MATCH_CONSTRAINT) {
                        Flow.this.measure(constraintWidget, constraintWidget.getHorizontalDimensionBehaviour(), constraintWidget.getWidth(), DimensionBehaviour.FIXED, i);
                    }
                }
                recomputeDimensions();
            }
        }

        private void recomputeDimensions() {
            this.mWidth = 0;
            this.mHeight = 0;
            this.biggest = null;
            this.biggestDimension = 0;
            int i = this.mCount;
            for (int i2 = 0; i2 < i; i2++) {
                ConstraintWidget constraintWidget = Flow.this.mDisplayedWidgets[this.mStartIndex + i2];
                int width;
                int access$000;
                if (this.mOrientation == 0) {
                    width = constraintWidget.getWidth();
                    access$000 = Flow.this.mHorizontalGap;
                    if (constraintWidget.getVisibility() == 8) {
                        access$000 = 0;
                    }
                    this.mWidth += width + access$000;
                    width = Flow.this.getWidgetHeight(constraintWidget, this.mMax);
                    if (this.biggest == null || this.biggestDimension < width) {
                        this.biggest = constraintWidget;
                        this.biggestDimension = width;
                        this.mHeight = width;
                    }
                } else {
                    width = Flow.this.getWidgetWidth(constraintWidget, this.mMax);
                    access$000 = Flow.this.getWidgetHeight(constraintWidget, this.mMax);
                    int access$100 = Flow.this.mVerticalGap;
                    if (constraintWidget.getVisibility() == 8) {
                        access$100 = 0;
                    }
                    this.mHeight += access$000 + access$100;
                    if (this.biggest == null || this.biggestDimension < width) {
                        this.biggest = constraintWidget;
                        this.biggestDimension = width;
                        this.mWidth = width;
                    }
                }
            }
        }
    }

    public void copy(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        super.copy(constraintWidget, hashMap);
        Flow flow = (Flow) constraintWidget;
        this.mHorizontalStyle = flow.mHorizontalStyle;
        this.mVerticalStyle = flow.mVerticalStyle;
        this.mFirstHorizontalStyle = flow.mFirstHorizontalStyle;
        this.mFirstVerticalStyle = flow.mFirstVerticalStyle;
        this.mLastHorizontalStyle = flow.mLastHorizontalStyle;
        this.mLastVerticalStyle = flow.mLastVerticalStyle;
        this.mHorizontalBias = flow.mHorizontalBias;
        this.mVerticalBias = flow.mVerticalBias;
        this.mFirstHorizontalBias = flow.mFirstHorizontalBias;
        this.mFirstVerticalBias = flow.mFirstVerticalBias;
        this.mLastHorizontalBias = flow.mLastHorizontalBias;
        this.mLastVerticalBias = flow.mLastVerticalBias;
        this.mHorizontalGap = flow.mHorizontalGap;
        this.mVerticalGap = flow.mVerticalGap;
        this.mHorizontalAlign = flow.mHorizontalAlign;
        this.mVerticalAlign = flow.mVerticalAlign;
        this.mWrapMode = flow.mWrapMode;
        this.mMaxElementsWrap = flow.mMaxElementsWrap;
        this.mOrientation = flow.mOrientation;
    }

    public void setOrientation(int i) {
        this.mOrientation = i;
    }

    public void setFirstHorizontalStyle(int i) {
        this.mFirstHorizontalStyle = i;
    }

    public void setFirstVerticalStyle(int i) {
        this.mFirstVerticalStyle = i;
    }

    public void setLastHorizontalStyle(int i) {
        this.mLastHorizontalStyle = i;
    }

    public void setLastVerticalStyle(int i) {
        this.mLastVerticalStyle = i;
    }

    public void setHorizontalStyle(int i) {
        this.mHorizontalStyle = i;
    }

    public void setVerticalStyle(int i) {
        this.mVerticalStyle = i;
    }

    public void setHorizontalBias(float f) {
        this.mHorizontalBias = f;
    }

    public void setVerticalBias(float f) {
        this.mVerticalBias = f;
    }

    public void setFirstHorizontalBias(float f) {
        this.mFirstHorizontalBias = f;
    }

    public void setFirstVerticalBias(float f) {
        this.mFirstVerticalBias = f;
    }

    public void setLastHorizontalBias(float f) {
        this.mLastHorizontalBias = f;
    }

    public void setLastVerticalBias(float f) {
        this.mLastVerticalBias = f;
    }

    public void setHorizontalAlign(int i) {
        this.mHorizontalAlign = i;
    }

    public void setVerticalAlign(int i) {
        this.mVerticalAlign = i;
    }

    public void setWrapMode(int i) {
        this.mWrapMode = i;
    }

    public void setHorizontalGap(int i) {
        this.mHorizontalGap = i;
    }

    public void setVerticalGap(int i) {
        this.mVerticalGap = i;
    }

    public void setMaxElementsWrap(int i) {
        this.mMaxElementsWrap = i;
    }

    private final int getWidgetWidth(ConstraintWidget constraintWidget, int i) {
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.getHorizontalDimensionBehaviour() == DimensionBehaviour.MATCH_CONSTRAINT) {
            int i2 = constraintWidget.mMatchConstraintDefaultWidth;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                i = (int) (constraintWidget.mMatchConstraintPercentWidth * ((float) i));
                if (i != constraintWidget.getWidth()) {
                    measure(constraintWidget, DimensionBehaviour.FIXED, i, constraintWidget.getVerticalDimensionBehaviour(), constraintWidget.getHeight());
                }
                return i;
            }
        }
        return constraintWidget.getWidth();
    }

    private final int getWidgetHeight(ConstraintWidget constraintWidget, int i) {
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.getVerticalDimensionBehaviour() == DimensionBehaviour.MATCH_CONSTRAINT) {
            int i2 = constraintWidget.mMatchConstraintDefaultHeight;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                i = (int) (constraintWidget.mMatchConstraintPercentHeight * ((float) i));
                if (i != constraintWidget.getHeight()) {
                    measure(constraintWidget, constraintWidget.getHorizontalDimensionBehaviour(), constraintWidget.getWidth(), DimensionBehaviour.FIXED, i);
                }
                return i;
            }
        }
        return constraintWidget.getHeight();
    }

    public void measure(int i, int i2, int i3, int i4) {
        int i5 = i;
        int i6 = i2;
        int i7 = i3;
        int i8 = i4;
        if (this.mWidgetsCount <= 0 || measureChildren()) {
            int i9;
            int[] iArr;
            boolean z;
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int paddingTop = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            int[] iArr2 = new int[2];
            int i10 = (i6 - paddingLeft) - paddingRight;
            if (r6.mOrientation == 1) {
                i10 = (i8 - paddingTop) - paddingBottom;
            }
            int i11 = i10;
            if (r6.mOrientation == 0) {
                if (r6.mHorizontalStyle == -1) {
                    r6.mHorizontalStyle = 0;
                }
                if (r6.mVerticalStyle == -1) {
                    r6.mVerticalStyle = 0;
                }
            } else {
                if (r6.mHorizontalStyle == -1) {
                    r6.mHorizontalStyle = 0;
                }
                if (r6.mVerticalStyle == -1) {
                    r6.mVerticalStyle = 0;
                }
            }
            ConstraintWidget[] constraintWidgetArr = r6.mWidgets;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                i9 = r6.mWidgetsCount;
                if (i12 >= i9) {
                    break;
                }
                if (r6.mWidgets[i12].getVisibility() == 8) {
                    i13++;
                }
                i12++;
            }
            if (i13 > 0) {
                constraintWidgetArr = new ConstraintWidget[(i9 - i13)];
                i13 = 0;
                for (i12 = 0; i12 < r6.mWidgetsCount; i12++) {
                    ConstraintWidget constraintWidget = r6.mWidgets[i12];
                    if (constraintWidget.getVisibility() != 8) {
                        constraintWidgetArr[i13] = constraintWidget;
                        i13++;
                    }
                }
                i12 = i13;
            } else {
                i12 = i9;
            }
            r6.mDisplayedWidgets = constraintWidgetArr;
            r6.mDisplayedWidgetsCount = i12;
            int i14 = r6.mWrapMode;
            if (i14 == 0) {
                iArr = iArr2;
                z = true;
                measureNoWrap(constraintWidgetArr, i12, r6.mOrientation, i11, iArr2);
            } else if (i14 == 1) {
                iArr = iArr2;
                z = true;
                measureChainWrap(constraintWidgetArr, i12, r6.mOrientation, i11, iArr2);
            } else if (i14 != 2) {
                iArr = iArr2;
                z = true;
            } else {
                z = true;
                iArr = iArr2;
                measureAligned(constraintWidgetArr, i12, r6.mOrientation, i11, iArr2);
            }
            i14 = (iArr[0] + paddingLeft) + paddingRight;
            i10 = (iArr[z] + paddingTop) + paddingBottom;
            if (i5 == 1073741824) {
                i14 = i6;
            } else if (i5 == Integer.MIN_VALUE) {
                i14 = Math.min(i14, i6);
            } else if (i5 != 0) {
                i14 = 0;
            }
            if (i7 == 1073741824) {
                i10 = i8;
            } else if (i7 == Integer.MIN_VALUE) {
                i10 = Math.min(i10, i8);
            } else if (i7 != 0) {
                i10 = 0;
            }
            setMeasure(i14, i10);
            setWidth(i14);
            setHeight(i10);
            if (r6.mWidgetsCount <= 0) {
                z = false;
            }
            needsCallbackFromSolver(z);
            return;
        }
        setMeasure(0, 0);
        needsCallbackFromSolver(false);
    }

    private void measureChainWrap(ConstraintWidget[] constraintWidgetArr, int i, int i2, int i3, int[] iArr) {
        ConstraintWidget constraintWidget = this;
        int i4 = i;
        int i5 = i3;
        if (i4 != 0) {
            int i6;
            int i7;
            int i8;
            int i9;
            Object obj;
            WidgetsList widgetsList;
            ConstraintAnchor constraintAnchor;
            int i10;
            int i11;
            int i12;
            int i13;
            ConstraintAnchor constraintAnchor2;
            WidgetsList widgetsList2;
            constraintWidget.mChainList.clear();
            WidgetsList widgetsList3 = new WidgetsList(i2, constraintWidget.mLeft, constraintWidget.mTop, constraintWidget.mRight, constraintWidget.mBottom, i3);
            constraintWidget.mChainList.add(widgetsList3);
            WidgetsList widgetsList4;
            ConstraintWidget constraintWidget2;
            int widgetWidth;
            int i14;
            Object obj2;
            if (i2 == 0) {
                widgetsList4 = widgetsList3;
                i6 = 0;
                i7 = 0;
                i8 = 0;
                while (i8 < i4) {
                    constraintWidget2 = constraintWidgetArr[i8];
                    widgetWidth = getWidgetWidth(constraintWidget2, i5);
                    if (constraintWidget2.getHorizontalDimensionBehaviour() == DimensionBehaviour.MATCH_CONSTRAINT) {
                        i6++;
                    }
                    i14 = i6;
                    obj2 = ((constraintWidget.mHorizontalGap + i7) + widgetWidth <= i5 || widgetsList4.biggest == null) ? null : 1;
                    if (obj2 == null && i8 > 0) {
                        i9 = constraintWidget.mMaxElementsWrap;
                        if (i9 > 0 && i8 % i9 == 0) {
                            obj2 = 1;
                        }
                    }
                    if (obj2 != null) {
                        widgetsList3 = new WidgetsList(i2, constraintWidget.mLeft, constraintWidget.mTop, constraintWidget.mRight, constraintWidget.mBottom, i3);
                        widgetsList3.setStartIndex(i8);
                        constraintWidget.mChainList.add(widgetsList3);
                        i7 = widgetWidth;
                        widgetsList4 = widgetsList3;
                    } else {
                        i7 = i8 > 0 ? i7 + (constraintWidget.mHorizontalGap + widgetWidth) : widgetWidth;
                    }
                    widgetsList4.add(constraintWidget2);
                    i8++;
                    i6 = i14;
                }
            } else {
                widgetsList4 = widgetsList3;
                i6 = 0;
                i7 = 0;
                i8 = 0;
                while (i8 < i4) {
                    constraintWidget2 = constraintWidgetArr[i8];
                    widgetWidth = getWidgetHeight(constraintWidget2, i5);
                    if (constraintWidget2.getVerticalDimensionBehaviour() == DimensionBehaviour.MATCH_CONSTRAINT) {
                        i6++;
                    }
                    i14 = i6;
                    obj2 = ((constraintWidget.mVerticalGap + i7) + widgetWidth <= i5 || widgetsList4.biggest == null) ? null : 1;
                    if (obj2 == null && i8 > 0) {
                        i9 = constraintWidget.mMaxElementsWrap;
                        if (i9 > 0 && i8 % i9 == 0) {
                            obj2 = 1;
                        }
                    }
                    if (obj2 != null) {
                        widgetsList3 = new WidgetsList(i2, constraintWidget.mLeft, constraintWidget.mTop, constraintWidget.mRight, constraintWidget.mBottom, i3);
                        widgetsList3.setStartIndex(i8);
                        constraintWidget.mChainList.add(widgetsList3);
                        i7 = widgetWidth;
                        widgetsList4 = widgetsList3;
                    } else {
                        i7 = i8 > 0 ? i7 + (constraintWidget.mVerticalGap + widgetWidth) : widgetWidth;
                    }
                    widgetsList4.add(constraintWidget2);
                    i8++;
                    i6 = i14;
                }
            }
            i7 = constraintWidget.mChainList.size();
            ConstraintAnchor constraintAnchor3 = constraintWidget.mLeft;
            ConstraintAnchor constraintAnchor4 = constraintWidget.mTop;
            ConstraintAnchor constraintAnchor5 = constraintWidget.mRight;
            ConstraintAnchor constraintAnchor6 = constraintWidget.mBottom;
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            i4 = getPaddingRight();
            i8 = getPaddingBottom();
            if (getHorizontalDimensionBehaviour() != DimensionBehaviour.WRAP_CONTENT) {
                if (getVerticalDimensionBehaviour() != DimensionBehaviour.WRAP_CONTENT) {
                    obj = null;
                    if (i6 > 0 && r11 != null) {
                        for (i6 = 0; i6 < i7; i6++) {
                            widgetsList = (WidgetsList) constraintWidget.mChainList.get(i6);
                            if (i2 != 0) {
                                widgetsList.measureMatchConstraints(i5 - widgetsList.getWidth());
                            } else {
                                widgetsList.measureMatchConstraints(i5 - widgetsList.getHeight());
                            }
                        }
                    }
                    constraintAnchor = constraintAnchor5;
                    i10 = paddingTop;
                    i11 = i4;
                    i12 = i8;
                    i6 = 0;
                    constraintAnchor5 = constraintAnchor3;
                    paddingTop = paddingLeft;
                    i13 = 0;
                    constraintAnchor2 = constraintAnchor6;
                    constraintAnchor6 = constraintAnchor4;
                    i9 = 0;
                    while (i6 < i7) {
                        widgetsList2 = (WidgetsList) constraintWidget.mChainList.get(i6);
                        if (i2 != 0) {
                            if (i6 >= i7 - 1) {
                                constraintAnchor2 = ((WidgetsList) constraintWidget.mChainList.get(i6 + 1)).biggest.mTop;
                                i12 = 0;
                            } else {
                                constraintAnchor2 = constraintWidget.mBottom;
                                i12 = getPaddingBottom();
                            }
                            constraintAnchor6 = widgetsList2.biggest.mBottom;
                            widgetsList2.setup(i2, constraintAnchor5, constraintAnchor6, constraintAnchor, constraintAnchor2, paddingTop, i10, i11, i12, i3);
                            i13 = Math.max(i13, widgetsList2.getWidth());
                            i9 += widgetsList2.getHeight();
                            if (i6 > 0) {
                                i9 += constraintWidget.mVerticalGap;
                            }
                            i10 = 0;
                        } else {
                            if (i6 >= i7 - 1) {
                                constraintAnchor = ((WidgetsList) constraintWidget.mChainList.get(i6 + 1)).biggest.mLeft;
                                i11 = 0;
                            } else {
                                constraintAnchor = constraintWidget.mRight;
                                i11 = getPaddingRight();
                            }
                            constraintAnchor5 = widgetsList2.biggest.mRight;
                            widgetsList2.setup(i2, constraintAnchor5, constraintAnchor6, constraintAnchor, constraintAnchor2, paddingTop, i10, i11, i12, i3);
                            i13 += widgetsList2.getWidth();
                            i9 = Math.max(i9, widgetsList2.getHeight());
                            if (i6 > 0) {
                                i13 += constraintWidget.mHorizontalGap;
                            }
                            paddingTop = 0;
                        }
                        i6++;
                        i5 = i3;
                    }
                    iArr[0] = i13;
                    iArr[1] = i9;
                }
            }
            obj = 1;
            for (i6 = 0; i6 < i7; i6++) {
                widgetsList = (WidgetsList) constraintWidget.mChainList.get(i6);
                if (i2 != 0) {
                    widgetsList.measureMatchConstraints(i5 - widgetsList.getHeight());
                } else {
                    widgetsList.measureMatchConstraints(i5 - widgetsList.getWidth());
                }
            }
            constraintAnchor = constraintAnchor5;
            i10 = paddingTop;
            i11 = i4;
            i12 = i8;
            i6 = 0;
            constraintAnchor5 = constraintAnchor3;
            paddingTop = paddingLeft;
            i13 = 0;
            constraintAnchor2 = constraintAnchor6;
            constraintAnchor6 = constraintAnchor4;
            i9 = 0;
            while (i6 < i7) {
                widgetsList2 = (WidgetsList) constraintWidget.mChainList.get(i6);
                if (i2 != 0) {
                    if (i6 >= i7 - 1) {
                        constraintAnchor = constraintWidget.mRight;
                        i11 = getPaddingRight();
                    } else {
                        constraintAnchor = ((WidgetsList) constraintWidget.mChainList.get(i6 + 1)).biggest.mLeft;
                        i11 = 0;
                    }
                    constraintAnchor5 = widgetsList2.biggest.mRight;
                    widgetsList2.setup(i2, constraintAnchor5, constraintAnchor6, constraintAnchor, constraintAnchor2, paddingTop, i10, i11, i12, i3);
                    i13 += widgetsList2.getWidth();
                    i9 = Math.max(i9, widgetsList2.getHeight());
                    if (i6 > 0) {
                        i13 += constraintWidget.mHorizontalGap;
                    }
                    paddingTop = 0;
                } else {
                    if (i6 >= i7 - 1) {
                        constraintAnchor2 = constraintWidget.mBottom;
                        i12 = getPaddingBottom();
                    } else {
                        constraintAnchor2 = ((WidgetsList) constraintWidget.mChainList.get(i6 + 1)).biggest.mTop;
                        i12 = 0;
                    }
                    constraintAnchor6 = widgetsList2.biggest.mBottom;
                    widgetsList2.setup(i2, constraintAnchor5, constraintAnchor6, constraintAnchor, constraintAnchor2, paddingTop, i10, i11, i12, i3);
                    i13 = Math.max(i13, widgetsList2.getWidth());
                    i9 += widgetsList2.getHeight();
                    if (i6 > 0) {
                        i9 += constraintWidget.mVerticalGap;
                    }
                    i10 = 0;
                }
                i6++;
                i5 = i3;
            }
            iArr[0] = i13;
            iArr[1] = i9;
        }
    }

    private void measureNoWrap(ConstraintWidget[] constraintWidgetArr, int i, int i2, int i3, int[] iArr) {
        ConstraintWidget constraintWidget = this;
        int i4 = i;
        if (i4 != 0) {
            WidgetsList widgetsList;
            WidgetsList widgetsList2;
            if (constraintWidget.mChainList.size() == 0) {
                widgetsList2 = new WidgetsList(i2, constraintWidget.mLeft, constraintWidget.mTop, constraintWidget.mRight, constraintWidget.mBottom, i3);
                constraintWidget.mChainList.add(widgetsList2);
            } else {
                widgetsList2 = (WidgetsList) constraintWidget.mChainList.get(0);
                widgetsList2.clear();
                widgetsList = widgetsList2;
                int i5 = i2;
                widgetsList.setup(i5, constraintWidget.mLeft, constraintWidget.mTop, constraintWidget.mRight, constraintWidget.mBottom, getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom(), i3);
            }
            for (int i6 = 0; i6 < i4; i6++) {
                widgetsList.add(constraintWidgetArr[i6]);
            }
            iArr[0] = widgetsList.getWidth();
            iArr[1] = widgetsList.getHeight();
        }
    }

    private void measureAligned(ConstraintWidget[] constraintWidgetArr, int i, int i2, int i3, int[] iArr) {
        int i4;
        int i5;
        int i6;
        Object obj;
        ConstraintWidget[] constraintWidgetArr2;
        int i7;
        int i8;
        int i9;
        ConstraintWidget constraintWidget;
        int widgetWidth;
        ConstraintWidget[] constraintWidgetArr3;
        ConstraintWidget constraintWidget2;
        int[] iArr2;
        Flow flow = this;
        ConstraintWidget[] constraintWidgetArr4 = constraintWidgetArr;
        int i10 = i;
        int i11 = i2;
        int i12 = i3;
        int i13;
        ConstraintWidget constraintWidget3;
        if (i11 == 0) {
            i4 = flow.mMaxElementsWrap;
            if (i4 <= 0) {
                i13 = 0;
                i5 = 0;
                for (i4 = 0; i4 < i10; i4++) {
                    if (i4 > 0) {
                        i13 += flow.mHorizontalGap;
                    }
                    constraintWidget3 = constraintWidgetArr4[i4];
                    if (constraintWidget3 != null) {
                        i13 += getWidgetWidth(constraintWidget3, i12);
                        if (i13 > i12) {
                            break;
                        }
                        i5++;
                    }
                }
            } else {
                i5 = i4;
            }
            i4 = 0;
        } else {
            i4 = flow.mMaxElementsWrap;
            if (i4 <= 0) {
                i13 = 0;
                i5 = 0;
                for (i4 = 0; i4 < i10; i4++) {
                    if (i4 > 0) {
                        i13 += flow.mVerticalGap;
                    }
                    constraintWidget3 = constraintWidgetArr4[i4];
                    if (constraintWidget3 != null) {
                        i13 += getWidgetHeight(constraintWidget3, i12);
                        if (i13 > i12) {
                            break;
                        }
                        i5++;
                    }
                }
                i4 = i5;
            }
            i5 = 0;
        }
        if (flow.mAlignedDimensions == null) {
            flow.mAlignedDimensions = new int[2];
        }
        if ((i4 == 0 && i11 == 1) || (r8 == 0 && i11 == 0)) {
            i6 = i4;
        } else {
            i6 = i4;
            obj = null;
            while (obj == null) {
                if (i11 != 0) {
                    i6 = (int) Math.ceil((double) (((float) i10) / ((float) i5)));
                } else {
                    i5 = (int) Math.ceil((double) (((float) i10) / ((float) i6)));
                }
                constraintWidgetArr2 = flow.mAlignedBiggestElementsInCols;
                if (constraintWidgetArr2 != null) {
                    if (constraintWidgetArr2.length >= i5) {
                    }
                    Arrays.fill(constraintWidgetArr2, null);
                    constraintWidgetArr2 = flow.mAlignedBiggestElementsInRows;
                    if (constraintWidgetArr2 != null) {
                        if (constraintWidgetArr2.length >= i6) {
                        }
                        Arrays.fill(constraintWidgetArr2, null);
                        i7 = 0;
                        while (i7 < i5) {
                            i8 = 0;
                            while (i8 < i6) {
                                i9 = (i8 * i5) + i7;
                                if (i11 == 1) {
                                    i9 = (i7 * i6) + i8;
                                }
                                if (i9 < constraintWidgetArr4.length) {
                                    constraintWidget = constraintWidgetArr4[i9];
                                    if (constraintWidget != null) {
                                        widgetWidth = getWidgetWidth(constraintWidget, i12);
                                        constraintWidgetArr3 = flow.mAlignedBiggestElementsInCols;
                                        if (constraintWidgetArr3[i7] == null || constraintWidgetArr3[i7].getWidth() < widgetWidth) {
                                            flow.mAlignedBiggestElementsInCols[i7] = constraintWidget;
                                        }
                                        widgetWidth = getWidgetHeight(constraintWidget, i12);
                                        constraintWidgetArr3 = flow.mAlignedBiggestElementsInRows;
                                        if (constraintWidgetArr3[i8] != null || constraintWidgetArr3[i8].getHeight() < widgetWidth) {
                                            flow.mAlignedBiggestElementsInRows[i8] = constraintWidget;
                                        }
                                    }
                                }
                                i8++;
                            }
                            i7++;
                        }
                        i8 = 0;
                        for (i7 = 0; i7 < i5; i7++) {
                            constraintWidget = flow.mAlignedBiggestElementsInCols[i7];
                            if (constraintWidget == null) {
                                if (i7 > 0) {
                                    i8 += flow.mHorizontalGap;
                                }
                                i8 += getWidgetWidth(constraintWidget, i12);
                            }
                        }
                        i9 = 0;
                        for (i7 = 0; i7 < i6; i7++) {
                            constraintWidget2 = flow.mAlignedBiggestElementsInRows[i7];
                            if (constraintWidget2 == null) {
                                if (i7 > 0) {
                                    i9 += flow.mVerticalGap;
                                }
                                i9 += getWidgetHeight(constraintWidget2, i12);
                            }
                        }
                        iArr[0] = i8;
                        iArr[1] = i9;
                        if (i11 == 0) {
                            if (i9 > i12 && i6 > 1) {
                                i6--;
                            }
                        } else if (i8 > i12 && i5 > 1) {
                            i5--;
                        }
                    }
                    flow.mAlignedBiggestElementsInRows = new ConstraintWidget[i6];
                    i7 = 0;
                    while (i7 < i5) {
                        i8 = 0;
                        while (i8 < i6) {
                            i9 = (i8 * i5) + i7;
                            if (i11 == 1) {
                                i9 = (i7 * i6) + i8;
                            }
                            if (i9 < constraintWidgetArr4.length) {
                                constraintWidget = constraintWidgetArr4[i9];
                                if (constraintWidget != null) {
                                    widgetWidth = getWidgetWidth(constraintWidget, i12);
                                    constraintWidgetArr3 = flow.mAlignedBiggestElementsInCols;
                                    flow.mAlignedBiggestElementsInCols[i7] = constraintWidget;
                                    widgetWidth = getWidgetHeight(constraintWidget, i12);
                                    constraintWidgetArr3 = flow.mAlignedBiggestElementsInRows;
                                    if (constraintWidgetArr3[i8] != null) {
                                    }
                                    flow.mAlignedBiggestElementsInRows[i8] = constraintWidget;
                                }
                            }
                            i8++;
                        }
                        i7++;
                    }
                    i8 = 0;
                    for (i7 = 0; i7 < i5; i7++) {
                        constraintWidget = flow.mAlignedBiggestElementsInCols[i7];
                        if (constraintWidget == null) {
                            if (i7 > 0) {
                                i8 += flow.mHorizontalGap;
                            }
                            i8 += getWidgetWidth(constraintWidget, i12);
                        }
                    }
                    i9 = 0;
                    for (i7 = 0; i7 < i6; i7++) {
                        constraintWidget2 = flow.mAlignedBiggestElementsInRows[i7];
                        if (constraintWidget2 == null) {
                            if (i7 > 0) {
                                i9 += flow.mVerticalGap;
                            }
                            i9 += getWidgetHeight(constraintWidget2, i12);
                        }
                    }
                    iArr[0] = i8;
                    iArr[1] = i9;
                    if (i11 == 0) {
                        i5--;
                    } else {
                        i6--;
                    }
                }
                flow.mAlignedBiggestElementsInCols = new ConstraintWidget[i5];
                constraintWidgetArr2 = flow.mAlignedBiggestElementsInRows;
                if (constraintWidgetArr2 != null) {
                    if (constraintWidgetArr2.length >= i6) {
                        Arrays.fill(constraintWidgetArr2, null);
                        i7 = 0;
                        while (i7 < i5) {
                            i8 = 0;
                            while (i8 < i6) {
                                i9 = (i8 * i5) + i7;
                                if (i11 == 1) {
                                    i9 = (i7 * i6) + i8;
                                }
                                if (i9 < constraintWidgetArr4.length) {
                                    constraintWidget = constraintWidgetArr4[i9];
                                    if (constraintWidget != null) {
                                        widgetWidth = getWidgetWidth(constraintWidget, i12);
                                        constraintWidgetArr3 = flow.mAlignedBiggestElementsInCols;
                                        flow.mAlignedBiggestElementsInCols[i7] = constraintWidget;
                                        widgetWidth = getWidgetHeight(constraintWidget, i12);
                                        constraintWidgetArr3 = flow.mAlignedBiggestElementsInRows;
                                        if (constraintWidgetArr3[i8] != null) {
                                        }
                                        flow.mAlignedBiggestElementsInRows[i8] = constraintWidget;
                                    }
                                }
                                i8++;
                            }
                            i7++;
                        }
                        i8 = 0;
                        for (i7 = 0; i7 < i5; i7++) {
                            constraintWidget = flow.mAlignedBiggestElementsInCols[i7];
                            if (constraintWidget == null) {
                                if (i7 > 0) {
                                    i8 += flow.mHorizontalGap;
                                }
                                i8 += getWidgetWidth(constraintWidget, i12);
                            }
                        }
                        i9 = 0;
                        for (i7 = 0; i7 < i6; i7++) {
                            constraintWidget2 = flow.mAlignedBiggestElementsInRows[i7];
                            if (constraintWidget2 == null) {
                                if (i7 > 0) {
                                    i9 += flow.mVerticalGap;
                                }
                                i9 += getWidgetHeight(constraintWidget2, i12);
                            }
                        }
                        iArr[0] = i8;
                        iArr[1] = i9;
                        if (i11 == 0) {
                            i6--;
                        } else {
                            i5--;
                        }
                    }
                }
                flow.mAlignedBiggestElementsInRows = new ConstraintWidget[i6];
                i7 = 0;
                while (i7 < i5) {
                    i8 = 0;
                    while (i8 < i6) {
                        i9 = (i8 * i5) + i7;
                        if (i11 == 1) {
                            i9 = (i7 * i6) + i8;
                        }
                        if (i9 < constraintWidgetArr4.length) {
                            constraintWidget = constraintWidgetArr4[i9];
                            if (constraintWidget != null) {
                                widgetWidth = getWidgetWidth(constraintWidget, i12);
                                constraintWidgetArr3 = flow.mAlignedBiggestElementsInCols;
                                flow.mAlignedBiggestElementsInCols[i7] = constraintWidget;
                                widgetWidth = getWidgetHeight(constraintWidget, i12);
                                constraintWidgetArr3 = flow.mAlignedBiggestElementsInRows;
                                if (constraintWidgetArr3[i8] != null) {
                                }
                                flow.mAlignedBiggestElementsInRows[i8] = constraintWidget;
                            }
                        }
                        i8++;
                    }
                    i7++;
                }
                i8 = 0;
                for (i7 = 0; i7 < i5; i7++) {
                    constraintWidget = flow.mAlignedBiggestElementsInCols[i7];
                    if (constraintWidget == null) {
                        if (i7 > 0) {
                            i8 += flow.mHorizontalGap;
                        }
                        i8 += getWidgetWidth(constraintWidget, i12);
                    }
                }
                i9 = 0;
                for (i7 = 0; i7 < i6; i7++) {
                    constraintWidget2 = flow.mAlignedBiggestElementsInRows[i7];
                    if (constraintWidget2 == null) {
                        if (i7 > 0) {
                            i9 += flow.mVerticalGap;
                        }
                        i9 += getWidgetHeight(constraintWidget2, i12);
                    }
                }
                iArr[0] = i8;
                iArr[1] = i9;
                if (i11 == 0) {
                    i5--;
                } else {
                    i6--;
                }
            }
            iArr2 = flow.mAlignedDimensions;
            iArr2[0] = i5;
            iArr2[1] = i6;
        }
        obj = 1;
        while (obj == null) {
            if (i11 != 0) {
                i5 = (int) Math.ceil((double) (((float) i10) / ((float) i6)));
            } else {
                i6 = (int) Math.ceil((double) (((float) i10) / ((float) i5)));
            }
            constraintWidgetArr2 = flow.mAlignedBiggestElementsInCols;
            if (constraintWidgetArr2 != null) {
                if (constraintWidgetArr2.length >= i5) {
                    Arrays.fill(constraintWidgetArr2, null);
                    constraintWidgetArr2 = flow.mAlignedBiggestElementsInRows;
                    if (constraintWidgetArr2 != null) {
                        if (constraintWidgetArr2.length >= i6) {
                        }
                        Arrays.fill(constraintWidgetArr2, null);
                        i7 = 0;
                        while (i7 < i5) {
                            i8 = 0;
                            while (i8 < i6) {
                                i9 = (i8 * i5) + i7;
                                if (i11 == 1) {
                                    i9 = (i7 * i6) + i8;
                                }
                                if (i9 < constraintWidgetArr4.length) {
                                    constraintWidget = constraintWidgetArr4[i9];
                                    if (constraintWidget != null) {
                                        widgetWidth = getWidgetWidth(constraintWidget, i12);
                                        constraintWidgetArr3 = flow.mAlignedBiggestElementsInCols;
                                        flow.mAlignedBiggestElementsInCols[i7] = constraintWidget;
                                        widgetWidth = getWidgetHeight(constraintWidget, i12);
                                        constraintWidgetArr3 = flow.mAlignedBiggestElementsInRows;
                                        if (constraintWidgetArr3[i8] != null) {
                                        }
                                        flow.mAlignedBiggestElementsInRows[i8] = constraintWidget;
                                    }
                                }
                                i8++;
                            }
                            i7++;
                        }
                        i8 = 0;
                        for (i7 = 0; i7 < i5; i7++) {
                            constraintWidget = flow.mAlignedBiggestElementsInCols[i7];
                            if (constraintWidget == null) {
                                if (i7 > 0) {
                                    i8 += flow.mHorizontalGap;
                                }
                                i8 += getWidgetWidth(constraintWidget, i12);
                            }
                        }
                        i9 = 0;
                        for (i7 = 0; i7 < i6; i7++) {
                            constraintWidget2 = flow.mAlignedBiggestElementsInRows[i7];
                            if (constraintWidget2 == null) {
                                if (i7 > 0) {
                                    i9 += flow.mVerticalGap;
                                }
                                i9 += getWidgetHeight(constraintWidget2, i12);
                            }
                        }
                        iArr[0] = i8;
                        iArr[1] = i9;
                        if (i11 == 0) {
                            i6--;
                        } else {
                            i5--;
                        }
                    }
                    flow.mAlignedBiggestElementsInRows = new ConstraintWidget[i6];
                    i7 = 0;
                    while (i7 < i5) {
                        i8 = 0;
                        while (i8 < i6) {
                            i9 = (i8 * i5) + i7;
                            if (i11 == 1) {
                                i9 = (i7 * i6) + i8;
                            }
                            if (i9 < constraintWidgetArr4.length) {
                                constraintWidget = constraintWidgetArr4[i9];
                                if (constraintWidget != null) {
                                    widgetWidth = getWidgetWidth(constraintWidget, i12);
                                    constraintWidgetArr3 = flow.mAlignedBiggestElementsInCols;
                                    flow.mAlignedBiggestElementsInCols[i7] = constraintWidget;
                                    widgetWidth = getWidgetHeight(constraintWidget, i12);
                                    constraintWidgetArr3 = flow.mAlignedBiggestElementsInRows;
                                    if (constraintWidgetArr3[i8] != null) {
                                    }
                                    flow.mAlignedBiggestElementsInRows[i8] = constraintWidget;
                                }
                            }
                            i8++;
                        }
                        i7++;
                    }
                    i8 = 0;
                    for (i7 = 0; i7 < i5; i7++) {
                        constraintWidget = flow.mAlignedBiggestElementsInCols[i7];
                        if (constraintWidget == null) {
                            if (i7 > 0) {
                                i8 += flow.mHorizontalGap;
                            }
                            i8 += getWidgetWidth(constraintWidget, i12);
                        }
                    }
                    i9 = 0;
                    for (i7 = 0; i7 < i6; i7++) {
                        constraintWidget2 = flow.mAlignedBiggestElementsInRows[i7];
                        if (constraintWidget2 == null) {
                            if (i7 > 0) {
                                i9 += flow.mVerticalGap;
                            }
                            i9 += getWidgetHeight(constraintWidget2, i12);
                        }
                    }
                    iArr[0] = i8;
                    iArr[1] = i9;
                    if (i11 == 0) {
                        i5--;
                    } else {
                        i6--;
                    }
                }
            }
            flow.mAlignedBiggestElementsInCols = new ConstraintWidget[i5];
            constraintWidgetArr2 = flow.mAlignedBiggestElementsInRows;
            if (constraintWidgetArr2 != null) {
                if (constraintWidgetArr2.length >= i6) {
                    Arrays.fill(constraintWidgetArr2, null);
                    i7 = 0;
                    while (i7 < i5) {
                        i8 = 0;
                        while (i8 < i6) {
                            i9 = (i8 * i5) + i7;
                            if (i11 == 1) {
                                i9 = (i7 * i6) + i8;
                            }
                            if (i9 < constraintWidgetArr4.length) {
                                constraintWidget = constraintWidgetArr4[i9];
                                if (constraintWidget != null) {
                                    widgetWidth = getWidgetWidth(constraintWidget, i12);
                                    constraintWidgetArr3 = flow.mAlignedBiggestElementsInCols;
                                    flow.mAlignedBiggestElementsInCols[i7] = constraintWidget;
                                    widgetWidth = getWidgetHeight(constraintWidget, i12);
                                    constraintWidgetArr3 = flow.mAlignedBiggestElementsInRows;
                                    if (constraintWidgetArr3[i8] != null) {
                                    }
                                    flow.mAlignedBiggestElementsInRows[i8] = constraintWidget;
                                }
                            }
                            i8++;
                        }
                        i7++;
                    }
                    i8 = 0;
                    for (i7 = 0; i7 < i5; i7++) {
                        constraintWidget = flow.mAlignedBiggestElementsInCols[i7];
                        if (constraintWidget == null) {
                            if (i7 > 0) {
                                i8 += flow.mHorizontalGap;
                            }
                            i8 += getWidgetWidth(constraintWidget, i12);
                        }
                    }
                    i9 = 0;
                    for (i7 = 0; i7 < i6; i7++) {
                        constraintWidget2 = flow.mAlignedBiggestElementsInRows[i7];
                        if (constraintWidget2 == null) {
                            if (i7 > 0) {
                                i9 += flow.mVerticalGap;
                            }
                            i9 += getWidgetHeight(constraintWidget2, i12);
                        }
                    }
                    iArr[0] = i8;
                    iArr[1] = i9;
                    if (i11 == 0) {
                        i6--;
                    } else {
                        i5--;
                    }
                }
            }
            flow.mAlignedBiggestElementsInRows = new ConstraintWidget[i6];
            i7 = 0;
            while (i7 < i5) {
                i8 = 0;
                while (i8 < i6) {
                    i9 = (i8 * i5) + i7;
                    if (i11 == 1) {
                        i9 = (i7 * i6) + i8;
                    }
                    if (i9 < constraintWidgetArr4.length) {
                        constraintWidget = constraintWidgetArr4[i9];
                        if (constraintWidget != null) {
                            widgetWidth = getWidgetWidth(constraintWidget, i12);
                            constraintWidgetArr3 = flow.mAlignedBiggestElementsInCols;
                            flow.mAlignedBiggestElementsInCols[i7] = constraintWidget;
                            widgetWidth = getWidgetHeight(constraintWidget, i12);
                            constraintWidgetArr3 = flow.mAlignedBiggestElementsInRows;
                            if (constraintWidgetArr3[i8] != null) {
                            }
                            flow.mAlignedBiggestElementsInRows[i8] = constraintWidget;
                        }
                    }
                    i8++;
                }
                i7++;
            }
            i8 = 0;
            for (i7 = 0; i7 < i5; i7++) {
                constraintWidget = flow.mAlignedBiggestElementsInCols[i7];
                if (constraintWidget == null) {
                    if (i7 > 0) {
                        i8 += flow.mHorizontalGap;
                    }
                    i8 += getWidgetWidth(constraintWidget, i12);
                }
            }
            i9 = 0;
            for (i7 = 0; i7 < i6; i7++) {
                constraintWidget2 = flow.mAlignedBiggestElementsInRows[i7];
                if (constraintWidget2 == null) {
                    if (i7 > 0) {
                        i9 += flow.mVerticalGap;
                    }
                    i9 += getWidgetHeight(constraintWidget2, i12);
                }
            }
            iArr[0] = i8;
            iArr[1] = i9;
            if (i11 == 0) {
                i5--;
            } else {
                i6--;
            }
        }
        iArr2 = flow.mAlignedDimensions;
        iArr2[0] = i5;
        iArr2[1] = i6;
    }

    private void createAlignedConstraints(boolean z) {
        if (this.mAlignedDimensions != null && this.mAlignedBiggestElementsInCols != null) {
            if (this.mAlignedBiggestElementsInRows != null) {
                boolean z2;
                ConstraintWidget constraintWidget;
                for (int i = 0; i < this.mDisplayedWidgetsCount; i++) {
                    this.mDisplayedWidgets[i].resetAnchors();
                }
                int[] iArr = this.mAlignedDimensions;
                boolean z3 = iArr[0];
                boolean z4 = iArr[1];
                ConstraintWidget constraintWidget2 = null;
                for (z2 = false; z2 < z3; z2++) {
                    constraintWidget = this.mAlignedBiggestElementsInCols[z ? (z3 - z2) - 1 : z2];
                    if (constraintWidget != null) {
                        if (constraintWidget.getVisibility() != 8) {
                            if (!z2) {
                                constraintWidget.connect(constraintWidget.mLeft, this.mLeft, getPaddingLeft());
                                constraintWidget.setHorizontalChainStyle(this.mHorizontalStyle);
                                constraintWidget.setHorizontalBiasPercent(this.mHorizontalBias);
                            }
                            if (z2 == z3 - 1) {
                                constraintWidget.connect(constraintWidget.mRight, this.mRight, getPaddingRight());
                            }
                            if (z2 <= false) {
                                constraintWidget.connect(constraintWidget.mLeft, constraintWidget2.mRight, this.mHorizontalGap);
                                constraintWidget2.connect(constraintWidget2.mRight, constraintWidget.mLeft, 0);
                            }
                            constraintWidget2 = constraintWidget;
                        }
                    }
                }
                for (z = false; z < z4; z++) {
                    ConstraintWidget constraintWidget3 = this.mAlignedBiggestElementsInRows[z];
                    if (constraintWidget3 != null) {
                        if (constraintWidget3.getVisibility() != 8) {
                            if (!z) {
                                constraintWidget3.connect(constraintWidget3.mTop, this.mTop, getPaddingTop());
                                constraintWidget3.setVerticalChainStyle(this.mVerticalStyle);
                                constraintWidget3.setVerticalBiasPercent(this.mVerticalBias);
                            }
                            if (z == z4 - 1) {
                                constraintWidget3.connect(constraintWidget3.mBottom, this.mBottom, getPaddingBottom());
                            }
                            if (z <= false) {
                                constraintWidget3.connect(constraintWidget3.mTop, constraintWidget2.mBottom, this.mVerticalGap);
                                constraintWidget2.connect(constraintWidget2.mBottom, constraintWidget3.mTop, 0);
                            }
                            constraintWidget2 = constraintWidget3;
                        }
                    }
                }
                for (z = false; z < z3; z++) {
                    for (z2 = false; z2 < z4; z2++) {
                        int i2 = (z2 * z3) + z;
                        if (this.mOrientation == 1) {
                            i2 = (z * z4) + z2;
                        }
                        ConstraintWidget[] constraintWidgetArr = this.mDisplayedWidgets;
                        if (i2 < constraintWidgetArr.length) {
                            constraintWidget2 = constraintWidgetArr[i2];
                            if (constraintWidget2 != null) {
                                if (constraintWidget2.getVisibility() != 8) {
                                    constraintWidget = this.mAlignedBiggestElementsInCols[z];
                                    ConstraintWidget constraintWidget4 = this.mAlignedBiggestElementsInRows[z2];
                                    if (constraintWidget2 != constraintWidget) {
                                        constraintWidget2.connect(constraintWidget2.mLeft, constraintWidget.mLeft, 0);
                                        constraintWidget2.connect(constraintWidget2.mRight, constraintWidget.mRight, 0);
                                    }
                                    if (constraintWidget2 != constraintWidget4) {
                                        constraintWidget2.connect(constraintWidget2.mTop, constraintWidget4.mTop, 0);
                                        constraintWidget2.connect(constraintWidget2.mBottom, constraintWidget4.mBottom, 0);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void addToSolver(LinearSystem linearSystem) {
        super.addToSolver(linearSystem);
        linearSystem = getParent() != null ? ((ConstraintWidgetContainer) getParent()).isRtl() : null;
        int i = this.mWrapMode;
        if (i != 0) {
            if (i == 1) {
                i = this.mChainList.size();
                int i2 = 0;
                while (i2 < i) {
                    ((WidgetsList) this.mChainList.get(i2)).createConstraints(linearSystem, i2, i2 == i + -1);
                    i2++;
                }
            } else if (i == 2) {
                createAlignedConstraints(linearSystem);
            }
        } else if (this.mChainList.size() > 0) {
            ((WidgetsList) this.mChainList.get(0)).createConstraints(linearSystem, 0, true);
        }
        needsCallbackFromSolver(false);
    }
}
