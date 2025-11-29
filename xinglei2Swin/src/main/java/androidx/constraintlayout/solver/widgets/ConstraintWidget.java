package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.Cache;
import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.Metrics;
import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type;
import androidx.constraintlayout.solver.widgets.analyzer.ChainRun;
import androidx.constraintlayout.solver.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.solver.widgets.analyzer.HorizontalWidgetRun;
import androidx.constraintlayout.solver.widgets.analyzer.VerticalWidgetRun;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetRun;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class ConstraintWidget {
    public static final int ANCHOR_BASELINE = 4;
    public static final int ANCHOR_BOTTOM = 3;
    public static final int ANCHOR_LEFT = 0;
    public static final int ANCHOR_RIGHT = 1;
    public static final int ANCHOR_TOP = 2;
    private static final boolean AUTOTAG_CENTER = false;
    public static final int CHAIN_PACKED = 2;
    public static final int CHAIN_SPREAD = 0;
    public static final int CHAIN_SPREAD_INSIDE = 1;
    public static float DEFAULT_BIAS = 0.5f;
    static final int DIMENSION_HORIZONTAL = 0;
    static final int DIMENSION_VERTICAL = 1;
    protected static final int DIRECT = 2;
    public static final int GONE = 8;
    public static final int HORIZONTAL = 0;
    public static final int INVISIBLE = 4;
    public static final int MATCH_CONSTRAINT_PERCENT = 2;
    public static final int MATCH_CONSTRAINT_RATIO = 3;
    public static final int MATCH_CONSTRAINT_RATIO_RESOLVED = 4;
    public static final int MATCH_CONSTRAINT_SPREAD = 0;
    public static final int MATCH_CONSTRAINT_WRAP = 1;
    protected static final int SOLVER = 1;
    public static final int UNKNOWN = -1;
    public static final int VERTICAL = 1;
    public static final int VISIBLE = 0;
    private static final int WRAP = -2;
    private boolean hasBaseline;
    public ChainRun horizontalChainRun;
    public HorizontalWidgetRun horizontalRun;
    private boolean inPlaceholder;
    public boolean[] isTerminalWidget;
    protected ArrayList<ConstraintAnchor> mAnchors;
    ConstraintAnchor mBaseline;
    int mBaselineDistance;
    public ConstraintAnchor mBottom;
    boolean mBottomHasCentered;
    ConstraintAnchor mCenter;
    ConstraintAnchor mCenterX;
    ConstraintAnchor mCenterY;
    private float mCircleConstraintAngle;
    private Object mCompanionWidget;
    private int mContainerItemSkip;
    private String mDebugName;
    public float mDimensionRatio;
    protected int mDimensionRatioSide;
    int mDistToBottom;
    int mDistToLeft;
    int mDistToRight;
    int mDistToTop;
    boolean mGroupsToSolver;
    int mHeight;
    float mHorizontalBiasPercent;
    boolean mHorizontalChainFixedPosition;
    int mHorizontalChainStyle;
    ConstraintWidget mHorizontalNextWidget;
    public int mHorizontalResolution;
    boolean mHorizontalWrapVisited;
    private boolean mInVirtuaLayout;
    public boolean mIsHeightWrapContent;
    public boolean mIsWidthWrapContent;
    public ConstraintAnchor mLeft;
    boolean mLeftHasCentered;
    public ConstraintAnchor[] mListAnchors;
    public DimensionBehaviour[] mListDimensionBehaviors;
    protected ConstraintWidget[] mListNextMatchConstraintsWidget;
    public int mMatchConstraintDefaultHeight;
    public int mMatchConstraintDefaultWidth;
    public int mMatchConstraintMaxHeight;
    public int mMatchConstraintMaxWidth;
    public int mMatchConstraintMinHeight;
    public int mMatchConstraintMinWidth;
    public float mMatchConstraintPercentHeight;
    public float mMatchConstraintPercentWidth;
    private int[] mMaxDimension;
    protected int mMinHeight;
    protected int mMinWidth;
    protected ConstraintWidget[] mNextChainWidget;
    protected int mOffsetX;
    protected int mOffsetY;
    boolean mOptimizerMeasurable;
    public ConstraintWidget mParent;
    int mRelX;
    int mRelY;
    float mResolvedDimensionRatio;
    int mResolvedDimensionRatioSide;
    boolean mResolvedHasRatio;
    public int[] mResolvedMatchConstraintDefault;
    public ConstraintAnchor mRight;
    boolean mRightHasCentered;
    public ConstraintAnchor mTop;
    boolean mTopHasCentered;
    private String mType;
    float mVerticalBiasPercent;
    boolean mVerticalChainFixedPosition;
    int mVerticalChainStyle;
    ConstraintWidget mVerticalNextWidget;
    public int mVerticalResolution;
    boolean mVerticalWrapVisited;
    private int mVisibility;
    public float[] mWeight;
    int mWidth;
    protected int mX;
    protected int mY;
    public boolean measured;
    public WidgetRun[] run;
    public ChainRun verticalChainRun;
    public VerticalWidgetRun verticalRun;
    public int[] wrapMeasure;

    /* renamed from: androidx.constraintlayout.solver.widgets.ConstraintWidget$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type = new int[Type.values().length];
        static final /* synthetic */ int[] $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintWidget$DimensionBehaviour = new int[DimensionBehaviour.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintWidget$DimensionBehaviour = r0;
            r0 = 1;
            r1 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintWidget$DimensionBehaviour;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.FIXED;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = r2.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1[r2] = r0;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r1 = 2;
            r2 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintWidget$DimensionBehaviour;	 Catch:{ NoSuchFieldError -> 0x001f }
            r3 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;	 Catch:{ NoSuchFieldError -> 0x001f }
            r3 = r3.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2[r3] = r1;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r2 = 3;
            r3 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintWidget$DimensionBehaviour;	 Catch:{ NoSuchFieldError -> 0x002a }
            r4 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.MATCH_PARENT;	 Catch:{ NoSuchFieldError -> 0x002a }
            r4 = r4.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r3[r4] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r3 = 4;
            r4 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintWidget$DimensionBehaviour;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r5 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r5 = r5.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r4[r5] = r3;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r4 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.values();
            r4 = r4.length;
            r4 = new int[r4];
            $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type = r4;
            r4 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type;	 Catch:{ NoSuchFieldError -> 0x0048 }
            r5 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.LEFT;	 Catch:{ NoSuchFieldError -> 0x0048 }
            r5 = r5.ordinal();	 Catch:{ NoSuchFieldError -> 0x0048 }
            r4[r5] = r0;	 Catch:{ NoSuchFieldError -> 0x0048 }
        L_0x0048:
            r0 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type;	 Catch:{ NoSuchFieldError -> 0x0052 }
            r4 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.TOP;	 Catch:{ NoSuchFieldError -> 0x0052 }
            r4 = r4.ordinal();	 Catch:{ NoSuchFieldError -> 0x0052 }
            r0[r4] = r1;	 Catch:{ NoSuchFieldError -> 0x0052 }
        L_0x0052:
            r0 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type;	 Catch:{ NoSuchFieldError -> 0x005c }
            r1 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.RIGHT;	 Catch:{ NoSuchFieldError -> 0x005c }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x005c }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x005c }
        L_0x005c:
            r0 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type;	 Catch:{ NoSuchFieldError -> 0x0066 }
            r1 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.BOTTOM;	 Catch:{ NoSuchFieldError -> 0x0066 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0066 }
            r0[r1] = r3;	 Catch:{ NoSuchFieldError -> 0x0066 }
        L_0x0066:
            r0 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type;	 Catch:{ NoSuchFieldError -> 0x0071 }
            r1 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.BASELINE;	 Catch:{ NoSuchFieldError -> 0x0071 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0071 }
            r2 = 5;	 Catch:{ NoSuchFieldError -> 0x0071 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0071 }
        L_0x0071:
            r0 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type;	 Catch:{ NoSuchFieldError -> 0x007c }
            r1 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.CENTER;	 Catch:{ NoSuchFieldError -> 0x007c }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x007c }
            r2 = 6;	 Catch:{ NoSuchFieldError -> 0x007c }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x007c }
        L_0x007c:
            r0 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type;	 Catch:{ NoSuchFieldError -> 0x0087 }
            r1 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.CENTER_X;	 Catch:{ NoSuchFieldError -> 0x0087 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0087 }
            r2 = 7;	 Catch:{ NoSuchFieldError -> 0x0087 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0087 }
        L_0x0087:
            r0 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type;	 Catch:{ NoSuchFieldError -> 0x0093 }
            r1 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.CENTER_Y;	 Catch:{ NoSuchFieldError -> 0x0093 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0093 }
            r2 = 8;	 Catch:{ NoSuchFieldError -> 0x0093 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0093 }
        L_0x0093:
            r0 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type;	 Catch:{ NoSuchFieldError -> 0x009f }
            r1 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.NONE;	 Catch:{ NoSuchFieldError -> 0x009f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x009f }
            r2 = 9;	 Catch:{ NoSuchFieldError -> 0x009f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x009f }
        L_0x009f:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.ConstraintWidget.1.<clinit>():void");
        }
    }

    public enum DimensionBehaviour {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public WidgetRun getRun(int i) {
        if (i == 0) {
            return this.horizontalRun;
        }
        return i == 1 ? this.verticalRun : 0;
    }

    public boolean isInVirtualLayout() {
        return this.mInVirtuaLayout;
    }

    public void setInVirtualLayout(boolean z) {
        this.mInVirtuaLayout = z;
    }

    public int getMaxHeight() {
        return this.mMaxDimension[1];
    }

    public int getMaxWidth() {
        return this.mMaxDimension[0];
    }

    public void setMaxWidth(int i) {
        this.mMaxDimension[0] = i;
    }

    public void setMaxHeight(int i) {
        this.mMaxDimension[1] = i;
    }

    public boolean isSpreadWidth() {
        return this.mMatchConstraintDefaultWidth == 0 && this.mDimensionRatio == 0.0f && this.mMatchConstraintMinWidth == 0 && this.mMatchConstraintMaxWidth == 0 && this.mListDimensionBehaviors[0] == DimensionBehaviour.MATCH_CONSTRAINT;
    }

    public boolean isSpreadHeight() {
        return this.mMatchConstraintDefaultHeight == 0 && this.mDimensionRatio == 0.0f && this.mMatchConstraintMinHeight == 0 && this.mMatchConstraintMaxHeight == 0 && this.mListDimensionBehaviors[1] == DimensionBehaviour.MATCH_CONSTRAINT;
    }

    public void setHasBaseline(boolean z) {
        this.hasBaseline = z;
    }

    public boolean getHasBaseline() {
        return this.hasBaseline;
    }

    public boolean isInPlaceholder() {
        return this.inPlaceholder;
    }

    public void setInPlaceholder(boolean z) {
        this.inPlaceholder = z;
    }

    public void reset() {
        this.mLeft.reset();
        this.mTop.reset();
        this.mRight.reset();
        this.mBottom.reset();
        this.mBaseline.reset();
        this.mCenterX.reset();
        this.mCenterY.reset();
        this.mCenter.reset();
        this.mParent = null;
        this.mCircleConstraintAngle = 0.0f;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.mX = 0;
        this.mY = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mBaselineDistance = 0;
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        float f = DEFAULT_BIAS;
        this.mHorizontalBiasPercent = f;
        this.mVerticalBiasPercent = f;
        DimensionBehaviour[] dimensionBehaviourArr = this.mListDimensionBehaviors;
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        dimensionBehaviourArr[0] = dimensionBehaviour;
        dimensionBehaviourArr[1] = dimensionBehaviour;
        this.mCompanionWidget = null;
        this.mContainerItemSkip = 0;
        this.mVisibility = 0;
        this.mType = null;
        this.mHorizontalWrapVisited = false;
        this.mVerticalWrapVisited = false;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mHorizontalChainFixedPosition = false;
        this.mVerticalChainFixedPosition = false;
        float[] fArr = this.mWeight;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        int[] iArr = this.mMaxDimension;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mMatchConstraintMaxWidth = Integer.MAX_VALUE;
        this.mMatchConstraintMaxHeight = Integer.MAX_VALUE;
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMinHeight = 0;
        this.mResolvedHasRatio = false;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        this.mOptimizerMeasurable = false;
        this.mGroupsToSolver = false;
        boolean[] zArr = this.isTerminalWidget;
        zArr[0] = true;
        zArr[1] = true;
        this.mInVirtuaLayout = false;
    }

    public ConstraintWidget() {
        this.measured = false;
        this.run = new WidgetRun[2];
        this.horizontalRun = new HorizontalWidgetRun(this);
        this.verticalRun = new VerticalWidgetRun(this);
        this.isTerminalWidget = new boolean[]{true, true};
        this.wrapMeasure = new int[]{0, 0};
        this.mResolvedHasRatio = false;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mResolvedMatchConstraintDefault = new int[2];
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMaxWidth = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintMinHeight = 0;
        this.mMatchConstraintMaxHeight = 0;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        this.mMaxDimension = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.mCircleConstraintAngle = 0.0f;
        this.hasBaseline = false;
        this.mInVirtuaLayout = false;
        this.mLeft = new ConstraintAnchor(this, Type.LEFT);
        this.mTop = new ConstraintAnchor(this, Type.TOP);
        this.mRight = new ConstraintAnchor(this, Type.RIGHT);
        this.mBottom = new ConstraintAnchor(this, Type.BOTTOM);
        this.mBaseline = new ConstraintAnchor(this, Type.BASELINE);
        this.mCenterX = new ConstraintAnchor(this, Type.CENTER_X);
        this.mCenterY = new ConstraintAnchor(this, Type.CENTER_Y);
        this.mCenter = new ConstraintAnchor(this, Type.CENTER);
        this.mListAnchors = new ConstraintAnchor[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, this.mCenter};
        this.mAnchors = new ArrayList();
        r4 = new DimensionBehaviour[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        r4[0] = dimensionBehaviour;
        r4[1] = dimensionBehaviour;
        this.mListDimensionBehaviors = r4;
        this.mParent = null;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.mX = 0;
        this.mY = 0;
        this.mRelX = 0;
        this.mRelY = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mBaselineDistance = 0;
        float f = DEFAULT_BIAS;
        this.mHorizontalBiasPercent = f;
        this.mVerticalBiasPercent = f;
        this.mContainerItemSkip = 0;
        this.mVisibility = 0;
        this.mDebugName = null;
        this.mType = null;
        this.mOptimizerMeasurable = false;
        this.mGroupsToSolver = false;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mWeight = new float[]{-1.0f, -1.0f};
        this.mListNextMatchConstraintsWidget = new ConstraintWidget[]{null, null};
        this.mNextChainWidget = new ConstraintWidget[]{null, null};
        this.mHorizontalNextWidget = null;
        this.mVerticalNextWidget = null;
        addAnchors();
    }

    public ConstraintWidget(int i, int i2, int i3, int i4) {
        this.measured = false;
        this.run = new WidgetRun[2];
        this.horizontalRun = new HorizontalWidgetRun(this);
        this.verticalRun = new VerticalWidgetRun(this);
        this.isTerminalWidget = new boolean[]{true, true};
        this.wrapMeasure = new int[]{0, 0};
        this.mResolvedHasRatio = false;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mResolvedMatchConstraintDefault = new int[2];
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMaxWidth = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintMinHeight = 0;
        this.mMatchConstraintMaxHeight = 0;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        this.mMaxDimension = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.mCircleConstraintAngle = 0.0f;
        this.hasBaseline = false;
        this.mInVirtuaLayout = false;
        this.mLeft = new ConstraintAnchor(this, Type.LEFT);
        this.mTop = new ConstraintAnchor(this, Type.TOP);
        this.mRight = new ConstraintAnchor(this, Type.RIGHT);
        this.mBottom = new ConstraintAnchor(this, Type.BOTTOM);
        this.mBaseline = new ConstraintAnchor(this, Type.BASELINE);
        this.mCenterX = new ConstraintAnchor(this, Type.CENTER_X);
        this.mCenterY = new ConstraintAnchor(this, Type.CENTER_Y);
        this.mCenter = new ConstraintAnchor(this, Type.CENTER);
        this.mListAnchors = new ConstraintAnchor[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, this.mCenter};
        this.mAnchors = new ArrayList();
        r4 = new DimensionBehaviour[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        r4[0] = dimensionBehaviour;
        r4[1] = dimensionBehaviour;
        this.mListDimensionBehaviors = r4;
        this.mParent = null;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.mX = 0;
        this.mY = 0;
        this.mRelX = 0;
        this.mRelY = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mBaselineDistance = 0;
        float f = DEFAULT_BIAS;
        this.mHorizontalBiasPercent = f;
        this.mVerticalBiasPercent = f;
        this.mContainerItemSkip = 0;
        this.mVisibility = 0;
        this.mDebugName = null;
        this.mType = null;
        this.mOptimizerMeasurable = false;
        this.mGroupsToSolver = false;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mWeight = new float[]{-1.0f, -1.0f};
        this.mListNextMatchConstraintsWidget = new ConstraintWidget[]{null, null};
        this.mNextChainWidget = new ConstraintWidget[]{null, null};
        this.mHorizontalNextWidget = null;
        this.mVerticalNextWidget = null;
        this.mX = i;
        this.mY = i2;
        this.mWidth = i3;
        this.mHeight = i4;
        addAnchors();
    }

    public ConstraintWidget(int i, int i2) {
        this(0, 0, i, i2);
    }

    public void resetSolverVariables(Cache cache) {
        this.mLeft.resetSolverVariable(cache);
        this.mTop.resetSolverVariable(cache);
        this.mRight.resetSolverVariable(cache);
        this.mBottom.resetSolverVariable(cache);
        this.mBaseline.resetSolverVariable(cache);
        this.mCenter.resetSolverVariable(cache);
        this.mCenterX.resetSolverVariable(cache);
        this.mCenterY.resetSolverVariable(cache);
    }

    private void addAnchors() {
        this.mAnchors.add(this.mLeft);
        this.mAnchors.add(this.mTop);
        this.mAnchors.add(this.mRight);
        this.mAnchors.add(this.mBottom);
        this.mAnchors.add(this.mCenterX);
        this.mAnchors.add(this.mCenterY);
        this.mAnchors.add(this.mCenter);
        this.mAnchors.add(this.mBaseline);
    }

    public boolean isRoot() {
        return this.mParent == null;
    }

    public ConstraintWidget getParent() {
        return this.mParent;
    }

    public void setParent(ConstraintWidget constraintWidget) {
        this.mParent = constraintWidget;
    }

    public void setWidthWrapContent(boolean z) {
        this.mIsWidthWrapContent = z;
    }

    public boolean isWidthWrapContent() {
        return this.mIsWidthWrapContent;
    }

    public void setHeightWrapContent(boolean z) {
        this.mIsHeightWrapContent = z;
    }

    public boolean isHeightWrapContent() {
        return this.mIsHeightWrapContent;
    }

    public void connectCircularConstraint(ConstraintWidget constraintWidget, float f, int i) {
        Type type = Type.CENTER;
        immediateConnect(type, constraintWidget, type, i, 0);
        this.mCircleConstraintAngle = f;
    }

    public String getType() {
        return this.mType;
    }

    public void setType(String str) {
        this.mType = str;
    }

    public void setVisibility(int i) {
        this.mVisibility = i;
    }

    public int getVisibility() {
        return this.mVisibility;
    }

    public String getDebugName() {
        return this.mDebugName;
    }

    public void setDebugName(String str) {
        this.mDebugName = str;
    }

    public void setDebugSolverName(LinearSystem linearSystem, String str) {
        this.mDebugName = str;
        SolverVariable createObjectVariable = linearSystem.createObjectVariable(this.mLeft);
        SolverVariable createObjectVariable2 = linearSystem.createObjectVariable(this.mTop);
        SolverVariable createObjectVariable3 = linearSystem.createObjectVariable(this.mRight);
        SolverVariable createObjectVariable4 = linearSystem.createObjectVariable(this.mBottom);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(".left");
        createObjectVariable.setName(stringBuilder.toString());
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str);
        stringBuilder2.append(".top");
        createObjectVariable2.setName(stringBuilder2.toString());
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str);
        stringBuilder2.append(".right");
        createObjectVariable3.setName(stringBuilder2.toString());
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str);
        stringBuilder2.append(".bottom");
        createObjectVariable4.setName(stringBuilder2.toString());
        if (this.mBaselineDistance > 0) {
            linearSystem = linearSystem.createObjectVariable(this.mBaseline);
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str);
            stringBuilder2.append(".baseline");
            linearSystem.setName(stringBuilder2.toString());
        }
    }

    public void createObjectVariables(LinearSystem linearSystem) {
        linearSystem.createObjectVariable(this.mLeft);
        linearSystem.createObjectVariable(this.mTop);
        linearSystem.createObjectVariable(this.mRight);
        linearSystem.createObjectVariable(this.mBottom);
        if (this.mBaselineDistance > 0) {
            linearSystem.createObjectVariable(this.mBaseline);
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        String str = this.mType;
        String str2 = ConstantUtils.PLACEHOLDER_STR_ONE;
        String str3 = "";
        if (str != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("type: ");
            stringBuilder2.append(this.mType);
            stringBuilder2.append(str2);
            str = stringBuilder2.toString();
        } else {
            str = str3;
        }
        stringBuilder.append(str);
        if (this.mDebugName != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("id: ");
            stringBuilder2.append(this.mDebugName);
            stringBuilder2.append(str2);
            str3 = stringBuilder2.toString();
        }
        stringBuilder.append(str3);
        stringBuilder.append("(");
        stringBuilder.append(this.mX);
        stringBuilder.append(", ");
        stringBuilder.append(this.mY);
        stringBuilder.append(") - (");
        stringBuilder.append(this.mWidth);
        stringBuilder.append(" x ");
        stringBuilder.append(this.mHeight);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public int getX() {
        ConstraintWidget constraintWidget = this.mParent;
        if (constraintWidget == null || !(constraintWidget instanceof ConstraintWidgetContainer)) {
            return this.mX;
        }
        return ((ConstraintWidgetContainer) constraintWidget).mPaddingLeft + this.mX;
    }

    public int getY() {
        ConstraintWidget constraintWidget = this.mParent;
        if (constraintWidget == null || !(constraintWidget instanceof ConstraintWidgetContainer)) {
            return this.mY;
        }
        return ((ConstraintWidgetContainer) constraintWidget).mPaddingTop + this.mY;
    }

    public int getWidth() {
        if (this.mVisibility == 8) {
            return 0;
        }
        return this.mWidth;
    }

    public int getOptimizerWrapWidth() {
        int i = this.mWidth;
        if (this.mListDimensionBehaviors[0] != DimensionBehaviour.MATCH_CONSTRAINT) {
            return i;
        }
        if (this.mMatchConstraintDefaultWidth == 1) {
            i = Math.max(this.mMatchConstraintMinWidth, i);
        } else {
            i = this.mMatchConstraintMinWidth;
            if (i > 0) {
                this.mWidth = i;
            } else {
                i = 0;
            }
        }
        int i2 = this.mMatchConstraintMaxWidth;
        return (i2 <= 0 || i2 >= i) ? i : i2;
    }

    public int getOptimizerWrapHeight() {
        int i = this.mHeight;
        if (this.mListDimensionBehaviors[1] != DimensionBehaviour.MATCH_CONSTRAINT) {
            return i;
        }
        if (this.mMatchConstraintDefaultHeight == 1) {
            i = Math.max(this.mMatchConstraintMinHeight, i);
        } else {
            i = this.mMatchConstraintMinHeight;
            if (i > 0) {
                this.mHeight = i;
            } else {
                i = 0;
            }
        }
        int i2 = this.mMatchConstraintMaxHeight;
        return (i2 <= 0 || i2 >= i) ? i : i2;
    }

    public int getHeight() {
        if (this.mVisibility == 8) {
            return 0;
        }
        return this.mHeight;
    }

    public int getLength(int i) {
        if (i == 0) {
            return getWidth();
        }
        return i == 1 ? getHeight() : 0;
    }

    protected int getRootX() {
        return this.mX + this.mOffsetX;
    }

    protected int getRootY() {
        return this.mY + this.mOffsetY;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getLeft() {
        return getX();
    }

    public int getTop() {
        return getY();
    }

    public int getRight() {
        return getX() + this.mWidth;
    }

    public int getBottom() {
        return getY() + this.mHeight;
    }

    public int getHorizontalMargin() {
        ConstraintAnchor constraintAnchor = this.mLeft;
        int i = 0;
        if (constraintAnchor != null) {
            i = 0 + constraintAnchor.mMargin;
        }
        constraintAnchor = this.mRight;
        return constraintAnchor != null ? i + constraintAnchor.mMargin : i;
    }

    public int getVerticalMargin() {
        int i = 0;
        if (this.mLeft != null) {
            i = 0 + this.mTop.mMargin;
        }
        return this.mRight != null ? i + this.mBottom.mMargin : i;
    }

    public float getHorizontalBiasPercent() {
        return this.mHorizontalBiasPercent;
    }

    public float getVerticalBiasPercent() {
        return this.mVerticalBiasPercent;
    }

    public float getBiasPercent(int i) {
        if (i == 0) {
            return this.mHorizontalBiasPercent;
        }
        return i == 1 ? this.mVerticalBiasPercent : -1082130432;
    }

    public boolean hasBaseline() {
        return this.hasBaseline;
    }

    public int getBaselineDistance() {
        return this.mBaselineDistance;
    }

    public Object getCompanionWidget() {
        return this.mCompanionWidget;
    }

    public ArrayList<ConstraintAnchor> getAnchors() {
        return this.mAnchors;
    }

    public void setX(int i) {
        this.mX = i;
    }

    public void setY(int i) {
        this.mY = i;
    }

    public void setOrigin(int i, int i2) {
        this.mX = i;
        this.mY = i2;
    }

    public void setOffset(int i, int i2) {
        this.mOffsetX = i;
        this.mOffsetY = i2;
    }

    public void setGoneMargin(Type type, int i) {
        type = AnonymousClass1.$SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type[type.ordinal()];
        if (type == 1) {
            this.mLeft.mGoneMargin = i;
        } else if (type == 2) {
            this.mTop.mGoneMargin = i;
        } else if (type == 3) {
            this.mRight.mGoneMargin = i;
        } else if (type == 4) {
            this.mBottom.mGoneMargin = i;
        }
    }

    public void setWidth(int i) {
        this.mWidth = i;
        i = this.mWidth;
        int i2 = this.mMinWidth;
        if (i < i2) {
            this.mWidth = i2;
        }
    }

    public void setHeight(int i) {
        this.mHeight = i;
        i = this.mHeight;
        int i2 = this.mMinHeight;
        if (i < i2) {
            this.mHeight = i2;
        }
    }

    public void setLength(int i, int i2) {
        if (i2 == 0) {
            setWidth(i);
        } else if (i2 == 1) {
            setHeight(i);
        }
    }

    public void setHorizontalMatchStyle(int i, int i2, int i3, float f) {
        this.mMatchConstraintDefaultWidth = i;
        this.mMatchConstraintMinWidth = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.mMatchConstraintMaxWidth = i3;
        this.mMatchConstraintPercentWidth = f;
        if (f > 0 && f < 1065353216 && this.mMatchConstraintDefaultWidth == 0) {
            this.mMatchConstraintDefaultWidth = 2;
        }
    }

    public void setVerticalMatchStyle(int i, int i2, int i3, float f) {
        this.mMatchConstraintDefaultHeight = i;
        this.mMatchConstraintMinHeight = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.mMatchConstraintMaxHeight = i3;
        this.mMatchConstraintPercentHeight = f;
        if (f > 0 && f < 1065353216 && this.mMatchConstraintDefaultHeight == 0) {
            this.mMatchConstraintDefaultHeight = 2;
        }
    }

    public void setDimensionRatio(java.lang.String r9) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r8 = this;
        r0 = 0;
        if (r9 == 0) goto L_0x008e;
    L_0x0003:
        r1 = r9.length();
        if (r1 != 0) goto L_0x000b;
    L_0x0009:
        goto L_0x008e;
    L_0x000b:
        r1 = -1;
        r2 = r9.length();
        r3 = 44;
        r3 = r9.indexOf(r3);
        r4 = 0;
        r5 = 1;
        if (r3 <= 0) goto L_0x0037;
    L_0x001a:
        r6 = r2 + -1;
        if (r3 >= r6) goto L_0x0037;
    L_0x001e:
        r6 = r9.substring(r4, r3);
        r7 = "W";
        r7 = r6.equalsIgnoreCase(r7);
        if (r7 == 0) goto L_0x002c;
    L_0x002a:
        r1 = 0;
        goto L_0x0035;
    L_0x002c:
        r4 = "H";
        r4 = r6.equalsIgnoreCase(r4);
        if (r4 == 0) goto L_0x0035;
    L_0x0034:
        r1 = 1;
    L_0x0035:
        r4 = r3 + 1;
    L_0x0037:
        r3 = 58;
        r3 = r9.indexOf(r3);
        if (r3 < 0) goto L_0x0075;
    L_0x003f:
        r2 = r2 - r5;
        if (r3 >= r2) goto L_0x0075;
    L_0x0042:
        r2 = r9.substring(r4, r3);
        r3 = r3 + r5;
        r9 = r9.substring(r3);
        r3 = r2.length();
        if (r3 <= 0) goto L_0x0084;
    L_0x0051:
        r3 = r9.length();
        if (r3 <= 0) goto L_0x0084;
    L_0x0057:
        r2 = java.lang.Float.parseFloat(r2);	 Catch:{ NumberFormatException -> 0x0084 }
        r9 = java.lang.Float.parseFloat(r9);	 Catch:{ NumberFormatException -> 0x0084 }
        r3 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1));	 Catch:{ NumberFormatException -> 0x0084 }
        if (r3 <= 0) goto L_0x0084;	 Catch:{ NumberFormatException -> 0x0084 }
    L_0x0063:
        r3 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1));	 Catch:{ NumberFormatException -> 0x0084 }
        if (r3 <= 0) goto L_0x0084;	 Catch:{ NumberFormatException -> 0x0084 }
    L_0x0067:
        if (r1 != r5) goto L_0x006f;	 Catch:{ NumberFormatException -> 0x0084 }
    L_0x0069:
        r9 = r9 / r2;	 Catch:{ NumberFormatException -> 0x0084 }
        r9 = java.lang.Math.abs(r9);	 Catch:{ NumberFormatException -> 0x0084 }
        goto L_0x0085;	 Catch:{ NumberFormatException -> 0x0084 }
    L_0x006f:
        r2 = r2 / r9;	 Catch:{ NumberFormatException -> 0x0084 }
        r9 = java.lang.Math.abs(r2);	 Catch:{ NumberFormatException -> 0x0084 }
        goto L_0x0085;
    L_0x0075:
        r9 = r9.substring(r4);
        r2 = r9.length();
        if (r2 <= 0) goto L_0x0084;
    L_0x007f:
        r9 = java.lang.Float.parseFloat(r9);	 Catch:{ NumberFormatException -> 0x0084 }
        goto L_0x0085;
    L_0x0084:
        r9 = 0;
    L_0x0085:
        r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1));
        if (r0 <= 0) goto L_0x008d;
    L_0x0089:
        r8.mDimensionRatio = r9;
        r8.mDimensionRatioSide = r1;
    L_0x008d:
        return;
    L_0x008e:
        r8.mDimensionRatio = r0;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.ConstraintWidget.setDimensionRatio(java.lang.String):void");
    }

    public void setDimensionRatio(float f, int i) {
        this.mDimensionRatio = f;
        this.mDimensionRatioSide = i;
    }

    public float getDimensionRatio() {
        return this.mDimensionRatio;
    }

    public int getDimensionRatioSide() {
        return this.mDimensionRatioSide;
    }

    public void setHorizontalBiasPercent(float f) {
        this.mHorizontalBiasPercent = f;
    }

    public void setVerticalBiasPercent(float f) {
        this.mVerticalBiasPercent = f;
    }

    public void setMinWidth(int i) {
        if (i < 0) {
            this.mMinWidth = 0;
        } else {
            this.mMinWidth = i;
        }
    }

    public void setMinHeight(int i) {
        if (i < 0) {
            this.mMinHeight = 0;
        } else {
            this.mMinHeight = i;
        }
    }

    public void setDimension(int i, int i2) {
        this.mWidth = i;
        i = this.mWidth;
        int i3 = this.mMinWidth;
        if (i < i3) {
            this.mWidth = i3;
        }
        this.mHeight = i2;
        i = this.mHeight;
        i2 = this.mMinHeight;
        if (i < i2) {
            this.mHeight = i2;
        }
    }

    public void setFrame(int i, int i2, int i3, int i4) {
        i3 -= i;
        i4 -= i2;
        this.mX = i;
        this.mY = i2;
        if (this.mVisibility == 8) {
            this.mWidth = 0;
            this.mHeight = 0;
            return;
        }
        if (this.mListDimensionBehaviors[0] == DimensionBehaviour.FIXED) {
            i = this.mWidth;
            if (i3 < i) {
                if (this.mListDimensionBehaviors[1] == DimensionBehaviour.FIXED) {
                    i2 = this.mHeight;
                    if (i4 < i2) {
                        this.mWidth = i;
                        this.mHeight = i2;
                        i = this.mHeight;
                        i2 = this.mMinHeight;
                        if (i < i2) {
                            this.mHeight = i2;
                        }
                        i = this.mWidth;
                        i2 = this.mMinWidth;
                        if (i < i2) {
                            this.mWidth = i2;
                        }
                    }
                }
                i2 = i4;
                this.mWidth = i;
                this.mHeight = i2;
                i = this.mHeight;
                i2 = this.mMinHeight;
                if (i < i2) {
                    this.mHeight = i2;
                }
                i = this.mWidth;
                i2 = this.mMinWidth;
                if (i < i2) {
                    this.mWidth = i2;
                }
            }
        }
        i = i3;
        if (this.mListDimensionBehaviors[1] == DimensionBehaviour.FIXED) {
            i2 = this.mHeight;
            if (i4 < i2) {
                this.mWidth = i;
                this.mHeight = i2;
                i = this.mHeight;
                i2 = this.mMinHeight;
                if (i < i2) {
                    this.mHeight = i2;
                }
                i = this.mWidth;
                i2 = this.mMinWidth;
                if (i < i2) {
                    this.mWidth = i2;
                }
            }
        }
        i2 = i4;
        this.mWidth = i;
        this.mHeight = i2;
        i = this.mHeight;
        i2 = this.mMinHeight;
        if (i < i2) {
            this.mHeight = i2;
        }
        i = this.mWidth;
        i2 = this.mMinWidth;
        if (i < i2) {
            this.mWidth = i2;
        }
    }

    public void setFrame(int i, int i2, int i3) {
        if (i3 == 0) {
            setHorizontalDimension(i, i2);
        } else if (i3 == 1) {
            setVerticalDimension(i, i2);
        }
    }

    public void setHorizontalDimension(int i, int i2) {
        this.mX = i;
        this.mWidth = i2 - i;
        i = this.mWidth;
        i2 = this.mMinWidth;
        if (i < i2) {
            this.mWidth = i2;
        }
    }

    public void setVerticalDimension(int i, int i2) {
        this.mY = i;
        this.mHeight = i2 - i;
        i = this.mHeight;
        i2 = this.mMinHeight;
        if (i < i2) {
            this.mHeight = i2;
        }
    }

    int getRelativePositioning(int i) {
        if (i == 0) {
            return this.mRelX;
        }
        return i == 1 ? this.mRelY : 0;
    }

    void setRelativePositioning(int i, int i2) {
        if (i2 == 0) {
            this.mRelX = i;
        } else if (i2 == 1) {
            this.mRelY = i;
        }
    }

    public void setBaselineDistance(int i) {
        this.mBaselineDistance = i;
        this.hasBaseline = i > 0 ? 1 : 0;
    }

    public void setCompanionWidget(Object obj) {
        this.mCompanionWidget = obj;
    }

    public void setContainerItemSkip(int i) {
        if (i >= 0) {
            this.mContainerItemSkip = i;
        } else {
            this.mContainerItemSkip = 0;
        }
    }

    public int getContainerItemSkip() {
        return this.mContainerItemSkip;
    }

    public void setHorizontalWeight(float f) {
        this.mWeight[0] = f;
    }

    public void setVerticalWeight(float f) {
        this.mWeight[1] = f;
    }

    public void setHorizontalChainStyle(int i) {
        this.mHorizontalChainStyle = i;
    }

    public int getHorizontalChainStyle() {
        return this.mHorizontalChainStyle;
    }

    public void setVerticalChainStyle(int i) {
        this.mVerticalChainStyle = i;
    }

    public int getVerticalChainStyle() {
        return this.mVerticalChainStyle;
    }

    public boolean allowedInBarrier() {
        return this.mVisibility != 8;
    }

    public void immediateConnect(Type type, ConstraintWidget constraintWidget, Type type2, int i, int i2) {
        getAnchor(type).connect(constraintWidget.getAnchor(type2), i, i2, true);
    }

    public void connect(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i) {
        if (constraintAnchor.getOwner() == this) {
            connect(constraintAnchor.getType(), constraintAnchor2.getOwner(), constraintAnchor2.getType(), i);
        }
    }

    public void connect(Type type, ConstraintWidget constraintWidget, Type type2) {
        connect(type, constraintWidget, type2, 0);
    }

    public void connect(Type type, ConstraintWidget constraintWidget, Type type2, int i) {
        Type type3 = Type.CENTER;
        ConstraintAnchor anchor;
        if (type == type3) {
            if (type2 == type3) {
                type = getAnchor(Type.LEFT);
                type2 = getAnchor(Type.RIGHT);
                i = getAnchor(Type.TOP);
                anchor = getAnchor(Type.BOTTOM);
                Object obj = 1;
                if ((type == null || type.isConnected() == null) && (type2 == null || type2.isConnected() == null)) {
                    type = Type.LEFT;
                    connect(type, constraintWidget, type, 0);
                    type = Type.RIGHT;
                    connect(type, constraintWidget, type, 0);
                    type = true;
                } else {
                    type = null;
                }
                if ((i == 0 || i.isConnected() == null) && (anchor == null || anchor.isConnected() == null)) {
                    type2 = Type.TOP;
                    connect(type2, constraintWidget, type2, 0);
                    type2 = Type.BOTTOM;
                    connect(type2, constraintWidget, type2, 0);
                } else {
                    obj = null;
                }
                if (type != null && obj != null) {
                    getAnchor(Type.CENTER).connect(constraintWidget.getAnchor(Type.CENTER), 0);
                    return;
                } else if (type != null) {
                    getAnchor(Type.CENTER_X).connect(constraintWidget.getAnchor(Type.CENTER_X), 0);
                    return;
                } else if (obj != null) {
                    getAnchor(Type.CENTER_Y).connect(constraintWidget.getAnchor(Type.CENTER_Y), 0);
                    return;
                } else {
                    return;
                }
            }
            if (type2 != Type.LEFT) {
                if (type2 != Type.RIGHT) {
                    if (type2 == Type.TOP || type2 == Type.BOTTOM) {
                        connect(Type.TOP, constraintWidget, type2, 0);
                        connect(Type.BOTTOM, constraintWidget, type2, 0);
                        getAnchor(Type.CENTER).connect(constraintWidget.getAnchor(type2), 0);
                        return;
                    }
                    return;
                }
            }
            connect(Type.LEFT, constraintWidget, type2, 0);
            connect(Type.RIGHT, constraintWidget, type2, 0);
            getAnchor(Type.CENTER).connect(constraintWidget.getAnchor(type2), 0);
        } else if (type == Type.CENTER_X && (type2 == Type.LEFT || type2 == Type.RIGHT)) {
            type = getAnchor(Type.LEFT);
            constraintWidget = constraintWidget.getAnchor(type2);
            type2 = getAnchor(Type.RIGHT);
            type.connect(constraintWidget, 0);
            type2.connect(constraintWidget, 0);
            getAnchor(Type.CENTER_X).connect(constraintWidget, 0);
        } else if (type == Type.CENTER_Y && (type2 == Type.TOP || type2 == Type.BOTTOM)) {
            type = constraintWidget.getAnchor(type2);
            getAnchor(Type.TOP).connect(type, 0);
            getAnchor(Type.BOTTOM).connect(type, 0);
            getAnchor(Type.CENTER_Y).connect(type, 0);
        } else {
            type3 = Type.CENTER_X;
            if (type == type3 && type2 == type3) {
                getAnchor(Type.LEFT).connect(constraintWidget.getAnchor(Type.LEFT), 0);
                getAnchor(Type.RIGHT).connect(constraintWidget.getAnchor(Type.RIGHT), 0);
                getAnchor(Type.CENTER_X).connect(constraintWidget.getAnchor(type2), 0);
                return;
            }
            type3 = Type.CENTER_Y;
            if (type == type3 && type2 == type3) {
                getAnchor(Type.TOP).connect(constraintWidget.getAnchor(Type.TOP), 0);
                getAnchor(Type.BOTTOM).connect(constraintWidget.getAnchor(Type.BOTTOM), 0);
                getAnchor(Type.CENTER_Y).connect(constraintWidget.getAnchor(type2), 0);
                return;
            }
            anchor = getAnchor(type);
            ConstraintAnchor anchor2 = constraintWidget.getAnchor(type2);
            if (anchor.isValidConnection(anchor2) != null) {
                if (type == Type.BASELINE) {
                    type = getAnchor(Type.TOP);
                    type2 = getAnchor(Type.BOTTOM);
                    if (type != null) {
                        type.reset();
                    }
                    if (type2 != null) {
                        type2.reset();
                    }
                    i = 0;
                } else {
                    if (type != Type.TOP) {
                        if (type != Type.BOTTOM) {
                            if (type == Type.LEFT || type == Type.RIGHT) {
                                type2 = getAnchor(Type.CENTER);
                                if (type2.getTarget() != anchor2) {
                                    type2.reset();
                                }
                                type = getAnchor(type).getOpposite();
                                type2 = getAnchor(Type.CENTER_X);
                                if (type2.isConnected()) {
                                    type.reset();
                                    type2.reset();
                                }
                            }
                        }
                    }
                    type2 = getAnchor(Type.BASELINE);
                    if (type2 != null) {
                        type2.reset();
                    }
                    type2 = getAnchor(Type.CENTER);
                    if (type2.getTarget() != anchor2) {
                        type2.reset();
                    }
                    type = getAnchor(type).getOpposite();
                    type2 = getAnchor(Type.CENTER_Y);
                    if (type2.isConnected()) {
                        type.reset();
                        type2.reset();
                    }
                }
                anchor.connect(anchor2, i);
            }
        }
    }

    public void resetAllConstraints() {
        resetAnchors();
        setVerticalBiasPercent(DEFAULT_BIAS);
        setHorizontalBiasPercent(DEFAULT_BIAS);
    }

    public void resetAnchor(ConstraintAnchor constraintAnchor) {
        if (getParent() == null || !(getParent() instanceof ConstraintWidgetContainer) || !((ConstraintWidgetContainer) getParent()).handlesInternalConstraints()) {
            ConstraintAnchor anchor = getAnchor(Type.LEFT);
            ConstraintAnchor anchor2 = getAnchor(Type.RIGHT);
            ConstraintAnchor anchor3 = getAnchor(Type.TOP);
            ConstraintAnchor anchor4 = getAnchor(Type.BOTTOM);
            ConstraintAnchor anchor5 = getAnchor(Type.CENTER);
            ConstraintAnchor anchor6 = getAnchor(Type.CENTER_X);
            ConstraintAnchor anchor7 = getAnchor(Type.CENTER_Y);
            if (constraintAnchor == anchor5) {
                if (anchor.isConnected() && anchor2.isConnected() && anchor.getTarget() == anchor2.getTarget()) {
                    anchor.reset();
                    anchor2.reset();
                }
                if (anchor3.isConnected() && anchor4.isConnected() && anchor3.getTarget() == anchor4.getTarget()) {
                    anchor3.reset();
                    anchor4.reset();
                }
                this.mHorizontalBiasPercent = 0.5f;
                this.mVerticalBiasPercent = 0.5f;
            } else if (constraintAnchor == anchor6) {
                if (anchor.isConnected() && anchor2.isConnected() && anchor.getTarget().getOwner() == anchor2.getTarget().getOwner()) {
                    anchor.reset();
                    anchor2.reset();
                }
                this.mHorizontalBiasPercent = 0.5f;
            } else if (constraintAnchor == anchor7) {
                if (anchor3.isConnected() && anchor4.isConnected() && anchor3.getTarget().getOwner() == anchor4.getTarget().getOwner()) {
                    anchor3.reset();
                    anchor4.reset();
                }
                this.mVerticalBiasPercent = 0.5f;
            } else {
                if (constraintAnchor != anchor) {
                    if (constraintAnchor != anchor2) {
                        if ((constraintAnchor == anchor3 || constraintAnchor == anchor4) && anchor3.isConnected() && anchor3.getTarget() == anchor4.getTarget()) {
                            anchor5.reset();
                        }
                    }
                }
                if (anchor.isConnected() && anchor.getTarget() == anchor2.getTarget()) {
                    anchor5.reset();
                }
            }
            constraintAnchor.reset();
        }
    }

    public void resetAnchors() {
        ConstraintWidget parent = getParent();
        if (parent == null || !(parent instanceof ConstraintWidgetContainer) || !((ConstraintWidgetContainer) getParent()).handlesInternalConstraints()) {
            int size = this.mAnchors.size();
            for (int i = 0; i < size; i++) {
                ((ConstraintAnchor) this.mAnchors.get(i)).reset();
            }
        }
    }

    public ConstraintAnchor getAnchor(Type type) {
        switch (AnonymousClass1.$SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type[type.ordinal()]) {
            case 1:
                return this.mLeft;
            case 2:
                return this.mTop;
            case 3:
                return this.mRight;
            case 4:
                return this.mBottom;
            case 5:
                return this.mBaseline;
            case 6:
                return this.mCenter;
            case 7:
                return this.mCenterX;
            case 8:
                return this.mCenterY;
            case 9:
                return null;
            default:
                throw new AssertionError(type.name());
        }
    }

    public DimensionBehaviour getHorizontalDimensionBehaviour() {
        return this.mListDimensionBehaviors[0];
    }

    public DimensionBehaviour getVerticalDimensionBehaviour() {
        return this.mListDimensionBehaviors[1];
    }

    public DimensionBehaviour getDimensionBehaviour(int i) {
        if (i == 0) {
            return getHorizontalDimensionBehaviour();
        }
        return i == 1 ? getVerticalDimensionBehaviour() : 0;
    }

    public void setHorizontalDimensionBehaviour(DimensionBehaviour dimensionBehaviour) {
        this.mListDimensionBehaviors[0] = dimensionBehaviour;
    }

    public void setVerticalDimensionBehaviour(DimensionBehaviour dimensionBehaviour) {
        this.mListDimensionBehaviors[1] = dimensionBehaviour;
    }

    public boolean isInHorizontalChain() {
        ConstraintAnchor constraintAnchor = this.mLeft;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.mTarget;
        if (constraintAnchor2 == null || constraintAnchor2.mTarget != constraintAnchor) {
            constraintAnchor = this.mRight;
            constraintAnchor2 = constraintAnchor.mTarget;
            if (constraintAnchor2 == null || constraintAnchor2.mTarget != constraintAnchor) {
                return false;
            }
        }
        return true;
    }

    public ConstraintWidget getPreviousChainMember(int i) {
        ConstraintAnchor constraintAnchor;
        if (i == 0) {
            i = this.mLeft;
            constraintAnchor = i.mTarget;
            if (constraintAnchor != null && constraintAnchor.mTarget == i) {
                return constraintAnchor.mOwner;
            }
        } else if (i == 1) {
            i = this.mTop;
            constraintAnchor = i.mTarget;
            if (constraintAnchor != null && constraintAnchor.mTarget == i) {
                return constraintAnchor.mOwner;
            }
        }
        return 0;
    }

    public ConstraintWidget getNextChainMember(int i) {
        ConstraintAnchor constraintAnchor;
        if (i == 0) {
            i = this.mRight;
            constraintAnchor = i.mTarget;
            if (constraintAnchor != null && constraintAnchor.mTarget == i) {
                return constraintAnchor.mOwner;
            }
        } else if (i == 1) {
            i = this.mBottom;
            constraintAnchor = i.mTarget;
            if (constraintAnchor != null && constraintAnchor.mTarget == i) {
                return constraintAnchor.mOwner;
            }
        }
        return 0;
    }

    public ConstraintWidget getHorizontalChainControlWidget() {
        if (!isInHorizontalChain()) {
            return null;
        }
        ConstraintWidget constraintWidget = this;
        ConstraintWidget constraintWidget2 = null;
        while (constraintWidget2 == null && constraintWidget != null) {
            ConstraintWidget constraintWidget3;
            ConstraintAnchor anchor = constraintWidget.getAnchor(Type.LEFT);
            if (anchor == null) {
                anchor = null;
            } else {
                anchor = anchor.getTarget();
            }
            if (anchor == null) {
                constraintWidget3 = null;
            } else {
                constraintWidget3 = anchor.getOwner();
            }
            if (constraintWidget3 == getParent()) {
                return constraintWidget;
            }
            ConstraintAnchor constraintAnchor;
            if (constraintWidget3 == null) {
                constraintAnchor = null;
            } else {
                constraintAnchor = constraintWidget3.getAnchor(Type.RIGHT).getTarget();
            }
            if (constraintAnchor == null || constraintAnchor.getOwner() == constraintWidget) {
                constraintWidget = constraintWidget3;
            } else {
                constraintWidget2 = constraintWidget;
            }
        }
        return constraintWidget2;
    }

    public boolean isInVerticalChain() {
        ConstraintAnchor constraintAnchor = this.mTop;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.mTarget;
        if (constraintAnchor2 == null || constraintAnchor2.mTarget != constraintAnchor) {
            constraintAnchor = this.mBottom;
            constraintAnchor2 = constraintAnchor.mTarget;
            if (constraintAnchor2 == null || constraintAnchor2.mTarget != constraintAnchor) {
                return false;
            }
        }
        return true;
    }

    public ConstraintWidget getVerticalChainControlWidget() {
        if (!isInVerticalChain()) {
            return null;
        }
        ConstraintWidget constraintWidget = this;
        ConstraintWidget constraintWidget2 = null;
        while (constraintWidget2 == null && constraintWidget != null) {
            ConstraintWidget constraintWidget3;
            ConstraintAnchor anchor = constraintWidget.getAnchor(Type.TOP);
            if (anchor == null) {
                anchor = null;
            } else {
                anchor = anchor.getTarget();
            }
            if (anchor == null) {
                constraintWidget3 = null;
            } else {
                constraintWidget3 = anchor.getOwner();
            }
            if (constraintWidget3 == getParent()) {
                return constraintWidget;
            }
            ConstraintAnchor constraintAnchor;
            if (constraintWidget3 == null) {
                constraintAnchor = null;
            } else {
                constraintAnchor = constraintWidget3.getAnchor(Type.BOTTOM).getTarget();
            }
            if (constraintAnchor == null || constraintAnchor.getOwner() == constraintWidget) {
                constraintWidget = constraintWidget3;
            } else {
                constraintWidget2 = constraintWidget;
            }
        }
        return constraintWidget2;
    }

    private boolean isChainHead(int i) {
        i *= 2;
        ConstraintAnchor[] constraintAnchorArr = this.mListAnchors;
        if (!(constraintAnchorArr[i].mTarget == null || constraintAnchorArr[i].mTarget.mTarget == constraintAnchorArr[i])) {
            i++;
            if (constraintAnchorArr[i].mTarget != null && constraintAnchorArr[i].mTarget.mTarget == constraintAnchorArr[i]) {
                return true;
            }
        }
        return false;
    }

    public void addToSolver(LinearSystem linearSystem) {
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2;
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        SolverVariable solverVariable;
        int i2;
        int i3;
        int i4;
        boolean z5;
        boolean z6;
        boolean z7;
        int i5;
        boolean isConnected;
        SolverVariable solverVariable2;
        WidgetRun widgetRun;
        SolverVariable solverVariable3;
        SolverVariable solverVariable4;
        SolverVariable solverVariable5;
        DependencyNode dependencyNode;
        int i6;
        int i7;
        Object obj;
        ConstraintWidget constraintWidget3;
        LinearSystem linearSystem2 = linearSystem;
        SolverVariable createObjectVariable = linearSystem2.createObjectVariable(this.mLeft);
        SolverVariable createObjectVariable2 = linearSystem2.createObjectVariable(this.mRight);
        SolverVariable createObjectVariable3 = linearSystem2.createObjectVariable(this.mTop);
        SolverVariable createObjectVariable4 = linearSystem2.createObjectVariable(this.mBottom);
        SolverVariable createObjectVariable5 = linearSystem2.createObjectVariable(this.mBaseline);
        Metrics metrics = LinearSystem.sMetrics;
        if (metrics != null) {
            metrics.widgets++;
        }
        WidgetRun widgetRun2 = constraintWidget.horizontalRun;
        if (widgetRun2.start.resolved && widgetRun2.end.resolved) {
            widgetRun2 = constraintWidget.verticalRun;
            if (widgetRun2.start.resolved && widgetRun2.end.resolved) {
                metrics = LinearSystem.sMetrics;
                if (metrics != null) {
                    metrics.graphSolved++;
                }
                linearSystem2.addEquality(createObjectVariable, constraintWidget.horizontalRun.start.value);
                linearSystem2.addEquality(createObjectVariable2, constraintWidget.horizontalRun.end.value);
                linearSystem2.addEquality(createObjectVariable3, constraintWidget.verticalRun.start.value);
                linearSystem2.addEquality(createObjectVariable4, constraintWidget.verticalRun.end.value);
                linearSystem2.addEquality(createObjectVariable5, constraintWidget.verticalRun.baseline.value);
                constraintWidget2 = constraintWidget.mParent;
                if (constraintWidget2 != null) {
                    Object obj2 = (constraintWidget2 == null || constraintWidget2.mListDimensionBehaviors[0] != DimensionBehaviour.WRAP_CONTENT) ? null : 1;
                    ConstraintWidget constraintWidget4 = constraintWidget.mParent;
                    Object obj3 = (constraintWidget4 == null || constraintWidget4.mListDimensionBehaviors[1] != DimensionBehaviour.WRAP_CONTENT) ? null : 1;
                    if (!(obj2 == null || !constraintWidget.isTerminalWidget[0] || isInHorizontalChain())) {
                        linearSystem2.addGreaterThan(linearSystem2.createObjectVariable(constraintWidget.mParent.mRight), createObjectVariable2, 0, 7);
                    }
                    if (!(obj3 == null || !constraintWidget.isTerminalWidget[1] || isInVerticalChain())) {
                        linearSystem2.addGreaterThan(linearSystem2.createObjectVariable(constraintWidget.mParent.mBottom), createObjectVariable4, 0, 7);
                    }
                }
                return;
            }
        }
        metrics = LinearSystem.sMetrics;
        if (metrics != null) {
            metrics.linearSolved++;
        }
        constraintWidget2 = constraintWidget.mParent;
        if (constraintWidget2 != null) {
            boolean z8;
            z = constraintWidget2 != null && constraintWidget2.mListDimensionBehaviors[0] == DimensionBehaviour.WRAP_CONTENT;
            ConstraintWidget constraintWidget5 = constraintWidget.mParent;
            boolean z9 = constraintWidget5 != null && constraintWidget5.mListDimensionBehaviors[1] == DimensionBehaviour.WRAP_CONTENT;
            if (isChainHead(0)) {
                ((ConstraintWidgetContainer) constraintWidget.mParent).addChain(constraintWidget, 0);
                i = 1;
                z2 = true;
            } else {
                z2 = isInHorizontalChain();
                i = 1;
            }
            if (isChainHead(i)) {
                ((ConstraintWidgetContainer) constraintWidget.mParent).addChain(constraintWidget, i);
                z8 = true;
            } else {
                z8 = isInVerticalChain();
            }
            if (!z2 && z && constraintWidget.mVisibility != 8 && constraintWidget.mLeft.mTarget == null && constraintWidget.mRight.mTarget == null) {
                linearSystem2.addGreaterThan(linearSystem2.createObjectVariable(constraintWidget.mParent.mRight), createObjectVariable2, 0, 1);
            }
            if (!z8 && z9 && constraintWidget.mVisibility != 8 && constraintWidget.mTop.mTarget == null && constraintWidget.mBottom.mTarget == null && constraintWidget.mBaseline == null) {
                linearSystem2.addGreaterThan(linearSystem2.createObjectVariable(constraintWidget.mParent.mBottom), createObjectVariable4, 0, 1);
            }
            z3 = z8;
            z4 = z2;
            z2 = z9;
        } else {
            z = false;
            z2 = false;
            z4 = false;
            z3 = false;
        }
        int i8 = constraintWidget.mWidth;
        i = constraintWidget.mMinWidth;
        if (i8 < i) {
            i8 = i;
        }
        i = constraintWidget.mHeight;
        int i9 = constraintWidget.mMinHeight;
        if (i < i9) {
            i = i9;
        }
        boolean z10 = constraintWidget.mListDimensionBehaviors[0] != DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z11 = constraintWidget.mListDimensionBehaviors[1] != DimensionBehaviour.MATCH_CONSTRAINT;
        constraintWidget.mResolvedDimensionRatioSide = constraintWidget.mDimensionRatioSide;
        float f = constraintWidget.mDimensionRatio;
        constraintWidget.mResolvedDimensionRatio = f;
        int i10 = constraintWidget.mMatchConstraintDefaultWidth;
        int i11 = constraintWidget.mMatchConstraintDefaultHeight;
        int i12 = i8;
        if (f <= 0.0f || constraintWidget.mVisibility == 8) {
            solverVariable = createObjectVariable5;
            i2 = i;
            i3 = i10;
            i4 = i11;
            z5 = false;
        } else {
            solverVariable = createObjectVariable5;
            if (constraintWidget.mListDimensionBehaviors[0] == DimensionBehaviour.MATCH_CONSTRAINT && i10 == 0) {
                i10 = 3;
            }
            if (constraintWidget.mListDimensionBehaviors[1] == DimensionBehaviour.MATCH_CONSTRAINT && i11 == 0) {
                i11 = 3;
            }
            DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.mListDimensionBehaviors;
            DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
            DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.MATCH_CONSTRAINT;
            int i13;
            if (dimensionBehaviour == dimensionBehaviour2 && dimensionBehaviourArr[1] == dimensionBehaviour2) {
                i13 = 3;
                if (i10 == 3 && i11 == 3) {
                    setupDimensionRatio(z, z2, z10, z11);
                    i2 = i;
                    i3 = i10;
                    i4 = i11;
                    z5 = true;
                }
            } else {
                i13 = 3;
            }
            dimensionBehaviourArr = constraintWidget.mListDimensionBehaviors;
            DimensionBehaviour dimensionBehaviour3 = dimensionBehaviourArr[0];
            dimensionBehaviour2 = DimensionBehaviour.MATCH_CONSTRAINT;
            if (dimensionBehaviour3 == dimensionBehaviour2 && i10 == r1) {
                constraintWidget.mResolvedDimensionRatioSide = 0;
                i12 = (int) (constraintWidget.mResolvedDimensionRatio * ((float) constraintWidget.mHeight));
                i2 = i;
                if (dimensionBehaviourArr[1] != dimensionBehaviour2) {
                    i4 = i11;
                    z5 = false;
                    i3 = 4;
                }
                i3 = i10;
                i4 = i11;
                z5 = true;
            } else {
                if (constraintWidget.mListDimensionBehaviors[1] == DimensionBehaviour.MATCH_CONSTRAINT && i11 == 3) {
                    constraintWidget.mResolvedDimensionRatioSide = 1;
                    if (constraintWidget.mDimensionRatioSide == -1) {
                        constraintWidget.mResolvedDimensionRatio = 1.0f / constraintWidget.mResolvedDimensionRatio;
                    }
                    i = (int) (constraintWidget.mResolvedDimensionRatio * ((float) constraintWidget.mWidth));
                    if (constraintWidget.mListDimensionBehaviors[0] != DimensionBehaviour.MATCH_CONSTRAINT) {
                        i2 = i;
                        i3 = i10;
                        z5 = false;
                        i4 = 4;
                    }
                }
                i2 = i;
                i3 = i10;
                i4 = i11;
                z5 = true;
            }
        }
        int[] iArr = constraintWidget.mResolvedMatchConstraintDefault;
        iArr[0] = i3;
        iArr[1] = i4;
        constraintWidget.mResolvedHasRatio = z5;
        DependencyNode dependencyNode2;
        boolean z12;
        boolean z13;
        SolverVariable solverVariable6;
        SolverVariable solverVariable7;
        boolean z14;
        boolean z15;
        int i14;
        boolean z16;
        ConstraintAnchor constraintAnchor;
        boolean z17;
        SolverVariable createObjectVariable6;
        SolverVariable solverVariable8;
        SolverVariable solverVariable9;
        if (z5) {
            i8 = constraintWidget.mResolvedDimensionRatioSide;
            if (i8 == 0 || i8 == -1) {
                z6 = true;
                z7 = constraintWidget.mListDimensionBehaviors[0] != DimensionBehaviour.WRAP_CONTENT && (constraintWidget instanceof ConstraintWidgetContainer);
                i5 = z7 ? 0 : i12;
                isConnected = constraintWidget.mCenter.isConnected() ^ 1;
                solverVariable2 = null;
                if (constraintWidget.mHorizontalResolution == 2) {
                    widgetRun = constraintWidget.horizontalRun;
                    dependencyNode2 = widgetRun.start;
                    if (dependencyNode2.resolved) {
                        if (!widgetRun.end.resolved) {
                            linearSystem2.addEquality(createObjectVariable, dependencyNode2.value);
                            linearSystem2.addEquality(createObjectVariable2, constraintWidget.horizontalRun.end.value);
                            if (constraintWidget.mParent != null && z && constraintWidget.isTerminalWidget[0] && !isInHorizontalChain()) {
                                linearSystem2.addGreaterThan(linearSystem2.createObjectVariable(constraintWidget.mParent.mRight), createObjectVariable2, 0, 7);
                            }
                            z12 = z;
                            z13 = z5;
                            solverVariable3 = createObjectVariable4;
                            solverVariable4 = createObjectVariable3;
                            solverVariable6 = createObjectVariable2;
                            solverVariable7 = createObjectVariable;
                            z14 = z2;
                            solverVariable5 = solverVariable;
                            widgetRun2 = constraintWidget.verticalRun;
                            dependencyNode = widgetRun2.start;
                            if (dependencyNode.resolved || !widgetRun2.end.resolved) {
                                linearSystem2 = linearSystem;
                                createObjectVariable2 = solverVariable3;
                                createObjectVariable = solverVariable4;
                                createObjectVariable5 = solverVariable5;
                                i8 = 7;
                                i6 = 0;
                                i7 = 1;
                                obj = 1;
                            } else {
                                linearSystem2 = linearSystem;
                                createObjectVariable = solverVariable4;
                                linearSystem2.addEquality(createObjectVariable, dependencyNode.value);
                                createObjectVariable2 = solverVariable3;
                                linearSystem2.addEquality(createObjectVariable2, constraintWidget.verticalRun.end.value);
                                createObjectVariable5 = solverVariable5;
                                linearSystem2.addEquality(createObjectVariable5, constraintWidget.verticalRun.baseline.value);
                                constraintWidget2 = constraintWidget.mParent;
                                if (constraintWidget2 == null || z3 || !z14) {
                                    i8 = 7;
                                    i6 = 0;
                                    i7 = 1;
                                } else {
                                    i7 = 1;
                                    if (constraintWidget.isTerminalWidget[1]) {
                                        i8 = 7;
                                        i6 = 0;
                                        linearSystem2.addGreaterThan(linearSystem2.createObjectVariable(constraintWidget2.mBottom), createObjectVariable2, 0, 7);
                                    } else {
                                        i8 = 7;
                                        i6 = 0;
                                    }
                                }
                                obj = null;
                            }
                            if (constraintWidget.mVerticalResolution == 2) {
                                obj = null;
                            }
                            if (obj == null) {
                                z15 = constraintWidget.mListDimensionBehaviors[i7] != DimensionBehaviour.WRAP_CONTENT && (constraintWidget instanceof ConstraintWidgetContainer);
                                if (z15) {
                                    i2 = 0;
                                }
                                if (z13) {
                                    i14 = constraintWidget.mResolvedDimensionRatioSide;
                                    if (i14 == i7 || i14 == -1) {
                                        z16 = true;
                                        if (constraintWidget.mBaselineDistance <= 0) {
                                            linearSystem2.addEquality(createObjectVariable5, createObjectVariable, getBaselineDistance(), i8);
                                            constraintAnchor = constraintWidget.mBaseline.mTarget;
                                            if (constraintAnchor != null) {
                                                linearSystem2.addEquality(createObjectVariable5, linearSystem2.createObjectVariable(constraintAnchor), i6, i8);
                                                z17 = false;
                                                constraintWidget2 = constraintWidget.mParent;
                                                createObjectVariable6 = constraintWidget2 == null ? linearSystem2.createObjectVariable(constraintWidget2.mBottom) : null;
                                                constraintWidget2 = constraintWidget.mParent;
                                                if (constraintWidget2 != null) {
                                                    solverVariable2 = linearSystem2.createObjectVariable(constraintWidget2.mTop);
                                                }
                                                solverVariable8 = createObjectVariable2;
                                                solverVariable9 = createObjectVariable;
                                                applyConstraints(linearSystem, false, z14, z12, constraintWidget.isTerminalWidget[i7], solverVariable2, createObjectVariable6, constraintWidget.mListDimensionBehaviors[i7], z15, constraintWidget.mTop, constraintWidget.mBottom, constraintWidget.mY, i2, constraintWidget.mMinHeight, constraintWidget.mMaxDimension[i7], constraintWidget.mVerticalBiasPercent, z16, z3, z4, i4, i3, constraintWidget.mMatchConstraintMinHeight, constraintWidget.mMatchConstraintMaxHeight, constraintWidget.mMatchConstraintPercentHeight, z17);
                                            }
                                        } else if (constraintWidget.mVisibility == 8) {
                                            linearSystem2.addEquality(createObjectVariable5, createObjectVariable, i6, i8);
                                        }
                                        z17 = isConnected;
                                        constraintWidget2 = constraintWidget.mParent;
                                        if (constraintWidget2 == null) {
                                        }
                                        constraintWidget2 = constraintWidget.mParent;
                                        if (constraintWidget2 != null) {
                                            solverVariable2 = linearSystem2.createObjectVariable(constraintWidget2.mTop);
                                        }
                                        solverVariable8 = createObjectVariable2;
                                        solverVariable9 = createObjectVariable;
                                        applyConstraints(linearSystem, false, z14, z12, constraintWidget.isTerminalWidget[i7], solverVariable2, createObjectVariable6, constraintWidget.mListDimensionBehaviors[i7], z15, constraintWidget.mTop, constraintWidget.mBottom, constraintWidget.mY, i2, constraintWidget.mMinHeight, constraintWidget.mMaxDimension[i7], constraintWidget.mVerticalBiasPercent, z16, z3, z4, i4, i3, constraintWidget.mMatchConstraintMinHeight, constraintWidget.mMatchConstraintMaxHeight, constraintWidget.mMatchConstraintPercentHeight, z17);
                                    }
                                }
                                z16 = false;
                                if (constraintWidget.mBaselineDistance <= 0) {
                                    linearSystem2.addEquality(createObjectVariable5, createObjectVariable, getBaselineDistance(), i8);
                                    constraintAnchor = constraintWidget.mBaseline.mTarget;
                                    if (constraintAnchor != null) {
                                        linearSystem2.addEquality(createObjectVariable5, linearSystem2.createObjectVariable(constraintAnchor), i6, i8);
                                        z17 = false;
                                        constraintWidget2 = constraintWidget.mParent;
                                        if (constraintWidget2 == null) {
                                        }
                                        constraintWidget2 = constraintWidget.mParent;
                                        if (constraintWidget2 != null) {
                                            solverVariable2 = linearSystem2.createObjectVariable(constraintWidget2.mTop);
                                        }
                                        solverVariable8 = createObjectVariable2;
                                        solverVariable9 = createObjectVariable;
                                        applyConstraints(linearSystem, false, z14, z12, constraintWidget.isTerminalWidget[i7], solverVariable2, createObjectVariable6, constraintWidget.mListDimensionBehaviors[i7], z15, constraintWidget.mTop, constraintWidget.mBottom, constraintWidget.mY, i2, constraintWidget.mMinHeight, constraintWidget.mMaxDimension[i7], constraintWidget.mVerticalBiasPercent, z16, z3, z4, i4, i3, constraintWidget.mMatchConstraintMinHeight, constraintWidget.mMatchConstraintMaxHeight, constraintWidget.mMatchConstraintPercentHeight, z17);
                                    }
                                } else if (constraintWidget.mVisibility == 8) {
                                    linearSystem2.addEquality(createObjectVariable5, createObjectVariable, i6, i8);
                                }
                                z17 = isConnected;
                                constraintWidget2 = constraintWidget.mParent;
                                if (constraintWidget2 == null) {
                                }
                                constraintWidget2 = constraintWidget.mParent;
                                if (constraintWidget2 != null) {
                                    solverVariable2 = linearSystem2.createObjectVariable(constraintWidget2.mTop);
                                }
                                solverVariable8 = createObjectVariable2;
                                solverVariable9 = createObjectVariable;
                                applyConstraints(linearSystem, false, z14, z12, constraintWidget.isTerminalWidget[i7], solverVariable2, createObjectVariable6, constraintWidget.mListDimensionBehaviors[i7], z15, constraintWidget.mTop, constraintWidget.mBottom, constraintWidget.mY, i2, constraintWidget.mMinHeight, constraintWidget.mMaxDimension[i7], constraintWidget.mVerticalBiasPercent, z16, z3, z4, i4, i3, constraintWidget.mMatchConstraintMinHeight, constraintWidget.mMatchConstraintMaxHeight, constraintWidget.mMatchConstraintPercentHeight, z17);
                            } else {
                                solverVariable8 = createObjectVariable2;
                                solverVariable9 = createObjectVariable;
                            }
                            if (!z13) {
                                constraintWidget3 = this;
                            } else if (this.mResolvedDimensionRatioSide != 1) {
                                linearSystem.addRatio(solverVariable8, solverVariable9, solverVariable6, solverVariable7, constraintWidget3.mResolvedDimensionRatio, 7);
                            } else {
                                linearSystem.addRatio(solverVariable6, solverVariable7, solverVariable8, solverVariable9, constraintWidget3.mResolvedDimensionRatio, 7);
                            }
                            if (constraintWidget3.mCenter.isConnected()) {
                                linearSystem.addCenterPoint(constraintWidget3, constraintWidget3.mCenter.getTarget().getOwner(), (float) Math.toRadians((double) (constraintWidget3.mCircleConstraintAngle + 90.0f)), constraintWidget3.mCenter.getMargin());
                            }
                        }
                    }
                    constraintWidget5 = constraintWidget.mParent;
                    SolverVariable createObjectVariable7 = constraintWidget5 == null ? linearSystem2.createObjectVariable(constraintWidget5.mRight) : null;
                    constraintWidget5 = constraintWidget.mParent;
                    z14 = z2;
                    z12 = z;
                    z13 = z5;
                    solverVariable3 = createObjectVariable4;
                    solverVariable4 = createObjectVariable3;
                    solverVariable6 = createObjectVariable2;
                    solverVariable7 = createObjectVariable;
                    solverVariable5 = solverVariable;
                    applyConstraints(linearSystem, true, z12, z14, constraintWidget.isTerminalWidget[0], constraintWidget5 == null ? linearSystem2.createObjectVariable(constraintWidget5.mLeft) : null, createObjectVariable7, constraintWidget.mListDimensionBehaviors[0], z7, constraintWidget.mLeft, constraintWidget.mRight, constraintWidget.mX, i5, constraintWidget.mMinWidth, constraintWidget.mMaxDimension[0], constraintWidget.mHorizontalBiasPercent, z6, z4, z3, i3, i4, constraintWidget.mMatchConstraintMinWidth, constraintWidget.mMatchConstraintMaxWidth, constraintWidget.mMatchConstraintPercentWidth, isConnected);
                } else {
                    z12 = z;
                    z13 = z5;
                    solverVariable3 = createObjectVariable4;
                    solverVariable4 = createObjectVariable3;
                    solverVariable6 = createObjectVariable2;
                    solverVariable7 = createObjectVariable;
                    z14 = z2;
                    solverVariable5 = solverVariable;
                }
                constraintWidget = this;
                widgetRun2 = constraintWidget.verticalRun;
                dependencyNode = widgetRun2.start;
                if (dependencyNode.resolved) {
                }
                linearSystem2 = linearSystem;
                createObjectVariable2 = solverVariable3;
                createObjectVariable = solverVariable4;
                createObjectVariable5 = solverVariable5;
                i8 = 7;
                i6 = 0;
                i7 = 1;
                obj = 1;
                if (constraintWidget.mVerticalResolution == 2) {
                    obj = null;
                }
                if (obj == null) {
                    solverVariable8 = createObjectVariable2;
                    solverVariable9 = createObjectVariable;
                } else {
                    if (constraintWidget.mListDimensionBehaviors[i7] != DimensionBehaviour.WRAP_CONTENT) {
                    }
                    if (z15) {
                        i2 = 0;
                    }
                    if (z13) {
                        i14 = constraintWidget.mResolvedDimensionRatioSide;
                        z16 = true;
                        if (constraintWidget.mBaselineDistance <= 0) {
                            linearSystem2.addEquality(createObjectVariable5, createObjectVariable, getBaselineDistance(), i8);
                            constraintAnchor = constraintWidget.mBaseline.mTarget;
                            if (constraintAnchor != null) {
                                linearSystem2.addEquality(createObjectVariable5, linearSystem2.createObjectVariable(constraintAnchor), i6, i8);
                                z17 = false;
                                constraintWidget2 = constraintWidget.mParent;
                                if (constraintWidget2 == null) {
                                }
                                constraintWidget2 = constraintWidget.mParent;
                                if (constraintWidget2 != null) {
                                    solverVariable2 = linearSystem2.createObjectVariable(constraintWidget2.mTop);
                                }
                                solverVariable8 = createObjectVariable2;
                                solverVariable9 = createObjectVariable;
                                applyConstraints(linearSystem, false, z14, z12, constraintWidget.isTerminalWidget[i7], solverVariable2, createObjectVariable6, constraintWidget.mListDimensionBehaviors[i7], z15, constraintWidget.mTop, constraintWidget.mBottom, constraintWidget.mY, i2, constraintWidget.mMinHeight, constraintWidget.mMaxDimension[i7], constraintWidget.mVerticalBiasPercent, z16, z3, z4, i4, i3, constraintWidget.mMatchConstraintMinHeight, constraintWidget.mMatchConstraintMaxHeight, constraintWidget.mMatchConstraintPercentHeight, z17);
                            }
                        } else if (constraintWidget.mVisibility == 8) {
                            linearSystem2.addEquality(createObjectVariable5, createObjectVariable, i6, i8);
                        }
                        z17 = isConnected;
                        constraintWidget2 = constraintWidget.mParent;
                        if (constraintWidget2 == null) {
                        }
                        constraintWidget2 = constraintWidget.mParent;
                        if (constraintWidget2 != null) {
                            solverVariable2 = linearSystem2.createObjectVariable(constraintWidget2.mTop);
                        }
                        solverVariable8 = createObjectVariable2;
                        solverVariable9 = createObjectVariable;
                        applyConstraints(linearSystem, false, z14, z12, constraintWidget.isTerminalWidget[i7], solverVariable2, createObjectVariable6, constraintWidget.mListDimensionBehaviors[i7], z15, constraintWidget.mTop, constraintWidget.mBottom, constraintWidget.mY, i2, constraintWidget.mMinHeight, constraintWidget.mMaxDimension[i7], constraintWidget.mVerticalBiasPercent, z16, z3, z4, i4, i3, constraintWidget.mMatchConstraintMinHeight, constraintWidget.mMatchConstraintMaxHeight, constraintWidget.mMatchConstraintPercentHeight, z17);
                    }
                    z16 = false;
                    if (constraintWidget.mBaselineDistance <= 0) {
                        linearSystem2.addEquality(createObjectVariable5, createObjectVariable, getBaselineDistance(), i8);
                        constraintAnchor = constraintWidget.mBaseline.mTarget;
                        if (constraintAnchor != null) {
                            linearSystem2.addEquality(createObjectVariable5, linearSystem2.createObjectVariable(constraintAnchor), i6, i8);
                            z17 = false;
                            constraintWidget2 = constraintWidget.mParent;
                            if (constraintWidget2 == null) {
                            }
                            constraintWidget2 = constraintWidget.mParent;
                            if (constraintWidget2 != null) {
                                solverVariable2 = linearSystem2.createObjectVariable(constraintWidget2.mTop);
                            }
                            solverVariable8 = createObjectVariable2;
                            solverVariable9 = createObjectVariable;
                            applyConstraints(linearSystem, false, z14, z12, constraintWidget.isTerminalWidget[i7], solverVariable2, createObjectVariable6, constraintWidget.mListDimensionBehaviors[i7], z15, constraintWidget.mTop, constraintWidget.mBottom, constraintWidget.mY, i2, constraintWidget.mMinHeight, constraintWidget.mMaxDimension[i7], constraintWidget.mVerticalBiasPercent, z16, z3, z4, i4, i3, constraintWidget.mMatchConstraintMinHeight, constraintWidget.mMatchConstraintMaxHeight, constraintWidget.mMatchConstraintPercentHeight, z17);
                        }
                    } else if (constraintWidget.mVisibility == 8) {
                        linearSystem2.addEquality(createObjectVariable5, createObjectVariable, i6, i8);
                    }
                    z17 = isConnected;
                    constraintWidget2 = constraintWidget.mParent;
                    if (constraintWidget2 == null) {
                    }
                    constraintWidget2 = constraintWidget.mParent;
                    if (constraintWidget2 != null) {
                        solverVariable2 = linearSystem2.createObjectVariable(constraintWidget2.mTop);
                    }
                    solverVariable8 = createObjectVariable2;
                    solverVariable9 = createObjectVariable;
                    applyConstraints(linearSystem, false, z14, z12, constraintWidget.isTerminalWidget[i7], solverVariable2, createObjectVariable6, constraintWidget.mListDimensionBehaviors[i7], z15, constraintWidget.mTop, constraintWidget.mBottom, constraintWidget.mY, i2, constraintWidget.mMinHeight, constraintWidget.mMaxDimension[i7], constraintWidget.mVerticalBiasPercent, z16, z3, z4, i4, i3, constraintWidget.mMatchConstraintMinHeight, constraintWidget.mMatchConstraintMaxHeight, constraintWidget.mMatchConstraintPercentHeight, z17);
                }
                if (!z13) {
                    constraintWidget3 = this;
                } else if (this.mResolvedDimensionRatioSide != 1) {
                    linearSystem.addRatio(solverVariable6, solverVariable7, solverVariable8, solverVariable9, constraintWidget3.mResolvedDimensionRatio, 7);
                } else {
                    linearSystem.addRatio(solverVariable8, solverVariable9, solverVariable6, solverVariable7, constraintWidget3.mResolvedDimensionRatio, 7);
                }
                if (constraintWidget3.mCenter.isConnected()) {
                    linearSystem.addCenterPoint(constraintWidget3, constraintWidget3.mCenter.getTarget().getOwner(), (float) Math.toRadians((double) (constraintWidget3.mCircleConstraintAngle + 90.0f)), constraintWidget3.mCenter.getMargin());
                }
            }
        }
        z6 = false;
        if (constraintWidget.mListDimensionBehaviors[0] != DimensionBehaviour.WRAP_CONTENT) {
        }
        if (z7) {
        }
        isConnected = constraintWidget.mCenter.isConnected() ^ 1;
        solverVariable2 = null;
        if (constraintWidget.mHorizontalResolution == 2) {
            z12 = z;
            z13 = z5;
            solverVariable3 = createObjectVariable4;
            solverVariable4 = createObjectVariable3;
            solverVariable6 = createObjectVariable2;
            solverVariable7 = createObjectVariable;
            z14 = z2;
            solverVariable5 = solverVariable;
        } else {
            widgetRun = constraintWidget.horizontalRun;
            dependencyNode2 = widgetRun.start;
            if (dependencyNode2.resolved) {
                if (!widgetRun.end.resolved) {
                    linearSystem2.addEquality(createObjectVariable, dependencyNode2.value);
                    linearSystem2.addEquality(createObjectVariable2, constraintWidget.horizontalRun.end.value);
                    linearSystem2.addGreaterThan(linearSystem2.createObjectVariable(constraintWidget.mParent.mRight), createObjectVariable2, 0, 7);
                    z12 = z;
                    z13 = z5;
                    solverVariable3 = createObjectVariable4;
                    solverVariable4 = createObjectVariable3;
                    solverVariable6 = createObjectVariable2;
                    solverVariable7 = createObjectVariable;
                    z14 = z2;
                    solverVariable5 = solverVariable;
                    widgetRun2 = constraintWidget.verticalRun;
                    dependencyNode = widgetRun2.start;
                    if (dependencyNode.resolved) {
                    }
                    linearSystem2 = linearSystem;
                    createObjectVariable2 = solverVariable3;
                    createObjectVariable = solverVariable4;
                    createObjectVariable5 = solverVariable5;
                    i8 = 7;
                    i6 = 0;
                    i7 = 1;
                    obj = 1;
                    if (constraintWidget.mVerticalResolution == 2) {
                        obj = null;
                    }
                    if (obj == null) {
                        if (constraintWidget.mListDimensionBehaviors[i7] != DimensionBehaviour.WRAP_CONTENT) {
                        }
                        if (z15) {
                            i2 = 0;
                        }
                        if (z13) {
                            i14 = constraintWidget.mResolvedDimensionRatioSide;
                            z16 = true;
                            if (constraintWidget.mBaselineDistance <= 0) {
                                linearSystem2.addEquality(createObjectVariable5, createObjectVariable, getBaselineDistance(), i8);
                                constraintAnchor = constraintWidget.mBaseline.mTarget;
                                if (constraintAnchor != null) {
                                    linearSystem2.addEquality(createObjectVariable5, linearSystem2.createObjectVariable(constraintAnchor), i6, i8);
                                    z17 = false;
                                    constraintWidget2 = constraintWidget.mParent;
                                    if (constraintWidget2 == null) {
                                    }
                                    constraintWidget2 = constraintWidget.mParent;
                                    if (constraintWidget2 != null) {
                                        solverVariable2 = linearSystem2.createObjectVariable(constraintWidget2.mTop);
                                    }
                                    solverVariable8 = createObjectVariable2;
                                    solverVariable9 = createObjectVariable;
                                    applyConstraints(linearSystem, false, z14, z12, constraintWidget.isTerminalWidget[i7], solverVariable2, createObjectVariable6, constraintWidget.mListDimensionBehaviors[i7], z15, constraintWidget.mTop, constraintWidget.mBottom, constraintWidget.mY, i2, constraintWidget.mMinHeight, constraintWidget.mMaxDimension[i7], constraintWidget.mVerticalBiasPercent, z16, z3, z4, i4, i3, constraintWidget.mMatchConstraintMinHeight, constraintWidget.mMatchConstraintMaxHeight, constraintWidget.mMatchConstraintPercentHeight, z17);
                                }
                            } else if (constraintWidget.mVisibility == 8) {
                                linearSystem2.addEquality(createObjectVariable5, createObjectVariable, i6, i8);
                            }
                            z17 = isConnected;
                            constraintWidget2 = constraintWidget.mParent;
                            if (constraintWidget2 == null) {
                            }
                            constraintWidget2 = constraintWidget.mParent;
                            if (constraintWidget2 != null) {
                                solverVariable2 = linearSystem2.createObjectVariable(constraintWidget2.mTop);
                            }
                            solverVariable8 = createObjectVariable2;
                            solverVariable9 = createObjectVariable;
                            applyConstraints(linearSystem, false, z14, z12, constraintWidget.isTerminalWidget[i7], solverVariable2, createObjectVariable6, constraintWidget.mListDimensionBehaviors[i7], z15, constraintWidget.mTop, constraintWidget.mBottom, constraintWidget.mY, i2, constraintWidget.mMinHeight, constraintWidget.mMaxDimension[i7], constraintWidget.mVerticalBiasPercent, z16, z3, z4, i4, i3, constraintWidget.mMatchConstraintMinHeight, constraintWidget.mMatchConstraintMaxHeight, constraintWidget.mMatchConstraintPercentHeight, z17);
                        }
                        z16 = false;
                        if (constraintWidget.mBaselineDistance <= 0) {
                            linearSystem2.addEquality(createObjectVariable5, createObjectVariable, getBaselineDistance(), i8);
                            constraintAnchor = constraintWidget.mBaseline.mTarget;
                            if (constraintAnchor != null) {
                                linearSystem2.addEquality(createObjectVariable5, linearSystem2.createObjectVariable(constraintAnchor), i6, i8);
                                z17 = false;
                                constraintWidget2 = constraintWidget.mParent;
                                if (constraintWidget2 == null) {
                                }
                                constraintWidget2 = constraintWidget.mParent;
                                if (constraintWidget2 != null) {
                                    solverVariable2 = linearSystem2.createObjectVariable(constraintWidget2.mTop);
                                }
                                solverVariable8 = createObjectVariable2;
                                solverVariable9 = createObjectVariable;
                                applyConstraints(linearSystem, false, z14, z12, constraintWidget.isTerminalWidget[i7], solverVariable2, createObjectVariable6, constraintWidget.mListDimensionBehaviors[i7], z15, constraintWidget.mTop, constraintWidget.mBottom, constraintWidget.mY, i2, constraintWidget.mMinHeight, constraintWidget.mMaxDimension[i7], constraintWidget.mVerticalBiasPercent, z16, z3, z4, i4, i3, constraintWidget.mMatchConstraintMinHeight, constraintWidget.mMatchConstraintMaxHeight, constraintWidget.mMatchConstraintPercentHeight, z17);
                            }
                        } else if (constraintWidget.mVisibility == 8) {
                            linearSystem2.addEquality(createObjectVariable5, createObjectVariable, i6, i8);
                        }
                        z17 = isConnected;
                        constraintWidget2 = constraintWidget.mParent;
                        if (constraintWidget2 == null) {
                        }
                        constraintWidget2 = constraintWidget.mParent;
                        if (constraintWidget2 != null) {
                            solverVariable2 = linearSystem2.createObjectVariable(constraintWidget2.mTop);
                        }
                        solverVariable8 = createObjectVariable2;
                        solverVariable9 = createObjectVariable;
                        applyConstraints(linearSystem, false, z14, z12, constraintWidget.isTerminalWidget[i7], solverVariable2, createObjectVariable6, constraintWidget.mListDimensionBehaviors[i7], z15, constraintWidget.mTop, constraintWidget.mBottom, constraintWidget.mY, i2, constraintWidget.mMinHeight, constraintWidget.mMaxDimension[i7], constraintWidget.mVerticalBiasPercent, z16, z3, z4, i4, i3, constraintWidget.mMatchConstraintMinHeight, constraintWidget.mMatchConstraintMaxHeight, constraintWidget.mMatchConstraintPercentHeight, z17);
                    } else {
                        solverVariable8 = createObjectVariable2;
                        solverVariable9 = createObjectVariable;
                    }
                    if (!z13) {
                        constraintWidget3 = this;
                    } else if (this.mResolvedDimensionRatioSide != 1) {
                        linearSystem.addRatio(solverVariable8, solverVariable9, solverVariable6, solverVariable7, constraintWidget3.mResolvedDimensionRatio, 7);
                    } else {
                        linearSystem.addRatio(solverVariable6, solverVariable7, solverVariable8, solverVariable9, constraintWidget3.mResolvedDimensionRatio, 7);
                    }
                    if (constraintWidget3.mCenter.isConnected()) {
                        linearSystem.addCenterPoint(constraintWidget3, constraintWidget3.mCenter.getTarget().getOwner(), (float) Math.toRadians((double) (constraintWidget3.mCircleConstraintAngle + 90.0f)), constraintWidget3.mCenter.getMargin());
                    }
                }
            }
            constraintWidget5 = constraintWidget.mParent;
            if (constraintWidget5 == null) {
            }
            constraintWidget5 = constraintWidget.mParent;
            if (constraintWidget5 == null) {
            }
            z14 = z2;
            z12 = z;
            z13 = z5;
            solverVariable3 = createObjectVariable4;
            solverVariable4 = createObjectVariable3;
            solverVariable6 = createObjectVariable2;
            solverVariable7 = createObjectVariable;
            solverVariable5 = solverVariable;
            applyConstraints(linearSystem, true, z12, z14, constraintWidget.isTerminalWidget[0], constraintWidget5 == null ? linearSystem2.createObjectVariable(constraintWidget5.mLeft) : null, createObjectVariable7, constraintWidget.mListDimensionBehaviors[0], z7, constraintWidget.mLeft, constraintWidget.mRight, constraintWidget.mX, i5, constraintWidget.mMinWidth, constraintWidget.mMaxDimension[0], constraintWidget.mHorizontalBiasPercent, z6, z4, z3, i3, i4, constraintWidget.mMatchConstraintMinWidth, constraintWidget.mMatchConstraintMaxWidth, constraintWidget.mMatchConstraintPercentWidth, isConnected);
        }
        constraintWidget = this;
        widgetRun2 = constraintWidget.verticalRun;
        dependencyNode = widgetRun2.start;
        if (dependencyNode.resolved) {
        }
        linearSystem2 = linearSystem;
        createObjectVariable2 = solverVariable3;
        createObjectVariable = solverVariable4;
        createObjectVariable5 = solverVariable5;
        i8 = 7;
        i6 = 0;
        i7 = 1;
        obj = 1;
        if (constraintWidget.mVerticalResolution == 2) {
            obj = null;
        }
        if (obj == null) {
            solverVariable8 = createObjectVariable2;
            solverVariable9 = createObjectVariable;
        } else {
            if (constraintWidget.mListDimensionBehaviors[i7] != DimensionBehaviour.WRAP_CONTENT) {
            }
            if (z15) {
                i2 = 0;
            }
            if (z13) {
                i14 = constraintWidget.mResolvedDimensionRatioSide;
                z16 = true;
                if (constraintWidget.mBaselineDistance <= 0) {
                    linearSystem2.addEquality(createObjectVariable5, createObjectVariable, getBaselineDistance(), i8);
                    constraintAnchor = constraintWidget.mBaseline.mTarget;
                    if (constraintAnchor != null) {
                        linearSystem2.addEquality(createObjectVariable5, linearSystem2.createObjectVariable(constraintAnchor), i6, i8);
                        z17 = false;
                        constraintWidget2 = constraintWidget.mParent;
                        if (constraintWidget2 == null) {
                        }
                        constraintWidget2 = constraintWidget.mParent;
                        if (constraintWidget2 != null) {
                            solverVariable2 = linearSystem2.createObjectVariable(constraintWidget2.mTop);
                        }
                        solverVariable8 = createObjectVariable2;
                        solverVariable9 = createObjectVariable;
                        applyConstraints(linearSystem, false, z14, z12, constraintWidget.isTerminalWidget[i7], solverVariable2, createObjectVariable6, constraintWidget.mListDimensionBehaviors[i7], z15, constraintWidget.mTop, constraintWidget.mBottom, constraintWidget.mY, i2, constraintWidget.mMinHeight, constraintWidget.mMaxDimension[i7], constraintWidget.mVerticalBiasPercent, z16, z3, z4, i4, i3, constraintWidget.mMatchConstraintMinHeight, constraintWidget.mMatchConstraintMaxHeight, constraintWidget.mMatchConstraintPercentHeight, z17);
                    }
                } else if (constraintWidget.mVisibility == 8) {
                    linearSystem2.addEquality(createObjectVariable5, createObjectVariable, i6, i8);
                }
                z17 = isConnected;
                constraintWidget2 = constraintWidget.mParent;
                if (constraintWidget2 == null) {
                }
                constraintWidget2 = constraintWidget.mParent;
                if (constraintWidget2 != null) {
                    solverVariable2 = linearSystem2.createObjectVariable(constraintWidget2.mTop);
                }
                solverVariable8 = createObjectVariable2;
                solverVariable9 = createObjectVariable;
                applyConstraints(linearSystem, false, z14, z12, constraintWidget.isTerminalWidget[i7], solverVariable2, createObjectVariable6, constraintWidget.mListDimensionBehaviors[i7], z15, constraintWidget.mTop, constraintWidget.mBottom, constraintWidget.mY, i2, constraintWidget.mMinHeight, constraintWidget.mMaxDimension[i7], constraintWidget.mVerticalBiasPercent, z16, z3, z4, i4, i3, constraintWidget.mMatchConstraintMinHeight, constraintWidget.mMatchConstraintMaxHeight, constraintWidget.mMatchConstraintPercentHeight, z17);
            }
            z16 = false;
            if (constraintWidget.mBaselineDistance <= 0) {
                linearSystem2.addEquality(createObjectVariable5, createObjectVariable, getBaselineDistance(), i8);
                constraintAnchor = constraintWidget.mBaseline.mTarget;
                if (constraintAnchor != null) {
                    linearSystem2.addEquality(createObjectVariable5, linearSystem2.createObjectVariable(constraintAnchor), i6, i8);
                    z17 = false;
                    constraintWidget2 = constraintWidget.mParent;
                    if (constraintWidget2 == null) {
                    }
                    constraintWidget2 = constraintWidget.mParent;
                    if (constraintWidget2 != null) {
                        solverVariable2 = linearSystem2.createObjectVariable(constraintWidget2.mTop);
                    }
                    solverVariable8 = createObjectVariable2;
                    solverVariable9 = createObjectVariable;
                    applyConstraints(linearSystem, false, z14, z12, constraintWidget.isTerminalWidget[i7], solverVariable2, createObjectVariable6, constraintWidget.mListDimensionBehaviors[i7], z15, constraintWidget.mTop, constraintWidget.mBottom, constraintWidget.mY, i2, constraintWidget.mMinHeight, constraintWidget.mMaxDimension[i7], constraintWidget.mVerticalBiasPercent, z16, z3, z4, i4, i3, constraintWidget.mMatchConstraintMinHeight, constraintWidget.mMatchConstraintMaxHeight, constraintWidget.mMatchConstraintPercentHeight, z17);
                }
            } else if (constraintWidget.mVisibility == 8) {
                linearSystem2.addEquality(createObjectVariable5, createObjectVariable, i6, i8);
            }
            z17 = isConnected;
            constraintWidget2 = constraintWidget.mParent;
            if (constraintWidget2 == null) {
            }
            constraintWidget2 = constraintWidget.mParent;
            if (constraintWidget2 != null) {
                solverVariable2 = linearSystem2.createObjectVariable(constraintWidget2.mTop);
            }
            solverVariable8 = createObjectVariable2;
            solverVariable9 = createObjectVariable;
            applyConstraints(linearSystem, false, z14, z12, constraintWidget.isTerminalWidget[i7], solverVariable2, createObjectVariable6, constraintWidget.mListDimensionBehaviors[i7], z15, constraintWidget.mTop, constraintWidget.mBottom, constraintWidget.mY, i2, constraintWidget.mMinHeight, constraintWidget.mMaxDimension[i7], constraintWidget.mVerticalBiasPercent, z16, z3, z4, i4, i3, constraintWidget.mMatchConstraintMinHeight, constraintWidget.mMatchConstraintMaxHeight, constraintWidget.mMatchConstraintPercentHeight, z17);
        }
        if (!z13) {
            constraintWidget3 = this;
        } else if (this.mResolvedDimensionRatioSide != 1) {
            linearSystem.addRatio(solverVariable6, solverVariable7, solverVariable8, solverVariable9, constraintWidget3.mResolvedDimensionRatio, 7);
        } else {
            linearSystem.addRatio(solverVariable8, solverVariable9, solverVariable6, solverVariable7, constraintWidget3.mResolvedDimensionRatio, 7);
        }
        if (constraintWidget3.mCenter.isConnected()) {
            linearSystem.addCenterPoint(constraintWidget3, constraintWidget3.mCenter.getTarget().getOwner(), (float) Math.toRadians((double) (constraintWidget3.mCircleConstraintAngle + 90.0f)), constraintWidget3.mCenter.getMargin());
        }
    }

    public void setupDimensionRatio(boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.mResolvedDimensionRatioSide) {
            if (z3 && !z4) {
                this.mResolvedDimensionRatioSide = 0;
            } else if (!z3 && z4) {
                this.mResolvedDimensionRatioSide = 1;
                if (this.mDimensionRatioSide) {
                    this.mResolvedDimensionRatio = true / this.mResolvedDimensionRatio;
                }
            }
        }
        if (!this.mResolvedDimensionRatioSide && (!this.mTop.isConnected() || !this.mBottom.isConnected())) {
            this.mResolvedDimensionRatioSide = 1;
        } else if (this.mResolvedDimensionRatioSide && !(this.mLeft.isConnected() && this.mRight.isConnected())) {
            this.mResolvedDimensionRatioSide = 0;
        }
        if (this.mResolvedDimensionRatioSide && !(this.mTop.isConnected() && this.mBottom.isConnected() && this.mLeft.isConnected() && this.mRight.isConnected())) {
            if (this.mTop.isConnected() && this.mBottom.isConnected()) {
                this.mResolvedDimensionRatioSide = 0;
            } else if (this.mLeft.isConnected() && this.mRight.isConnected()) {
                this.mResolvedDimensionRatio = true / this.mResolvedDimensionRatio;
                this.mResolvedDimensionRatioSide = 1;
            }
        }
        if (!this.mResolvedDimensionRatioSide) {
            return;
        }
        if (this.mMatchConstraintMinWidth <= false && !this.mMatchConstraintMinHeight) {
            this.mResolvedDimensionRatioSide = 0;
        } else if (!this.mMatchConstraintMinWidth && this.mMatchConstraintMinHeight <= false) {
            this.mResolvedDimensionRatio = true / this.mResolvedDimensionRatio;
            this.mResolvedDimensionRatioSide = 1;
        }
    }

    private void applyConstraints(LinearSystem linearSystem, boolean z, boolean z2, boolean z3, boolean z4, SolverVariable solverVariable, SolverVariable solverVariable2, DimensionBehaviour dimensionBehaviour, boolean z5, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i, int i2, int i3, int i4, float f, boolean z6, boolean z7, boolean z8, int i5, int i6, int i7, int i8, float f2, boolean z9) {
        Object obj;
        SolverVariable solverVariable3;
        SolverVariable solverVariable4;
        SolverVariable solverVariable5;
        int i9;
        SolverVariable solverVariable6;
        boolean z10;
        int i10;
        Object obj2;
        SolverVariable createObjectVariable;
        int i11;
        SolverVariable solverVariable7;
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2;
        ConstraintWidget parent;
        Object obj3;
        Object obj4;
        Object obj5;
        int i12;
        Object obj6;
        Object obj7;
        Object obj8;
        int i13;
        ConstraintWidget constraintWidget3;
        SolverVariable solverVariable8;
        ConstraintWidget constraintWidget4 = this;
        LinearSystem linearSystem2 = linearSystem;
        SolverVariable solverVariable9 = solverVariable;
        SolverVariable solverVariable10 = solverVariable2;
        ConstraintAnchor constraintAnchor3 = constraintAnchor2;
        int i14 = i3;
        int i15 = i4;
        int i16 = i6;
        int i17 = i7;
        int i18 = i8;
        SolverVariable createObjectVariable2 = linearSystem2.createObjectVariable(constraintAnchor);
        SolverVariable createObjectVariable3 = linearSystem2.createObjectVariable(constraintAnchor3);
        SolverVariable createObjectVariable4 = linearSystem2.createObjectVariable(constraintAnchor.getTarget());
        SolverVariable createObjectVariable5 = linearSystem2.createObjectVariable(constraintAnchor2.getTarget());
        if (LinearSystem.getMetrics() != null) {
            Metrics metrics = LinearSystem.getMetrics();
            metrics.nonresolvedWidgets++;
        }
        boolean isConnected = constraintAnchor.isConnected();
        boolean isConnected2 = constraintAnchor2.isConnected();
        boolean isConnected3 = constraintWidget4.mCenter.isConnected();
        int i19 = isConnected ? 1 : 0;
        if (isConnected2) {
            i19++;
        }
        if (isConnected3) {
            i19++;
        }
        int i20 = i19;
        int i21 = z6 ? 3 : i5;
        int i22 = AnonymousClass1.$SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintWidget$DimensionBehaviour[dimensionBehaviour.ordinal()];
        if (i22 == 1 || i22 == 2 || i22 == 3 || i22 != 4) {
            i22 = i21;
        } else {
            i22 = i21;
            if (i22 != 4) {
                obj = 1;
                if (constraintWidget4.mVisibility != 8) {
                    i16 = 0;
                    obj = null;
                } else {
                    i16 = i2;
                }
                if (z9) {
                    if (isConnected && !isConnected2 && !isConnected3) {
                        linearSystem2.addEquality(createObjectVariable2, i);
                    } else if (isConnected && !isConnected2) {
                        solverVariable3 = createObjectVariable5;
                        linearSystem2.addEquality(createObjectVariable2, createObjectVariable4, constraintAnchor.getMargin(), 7);
                        if (obj != null) {
                            if (z5) {
                                linearSystem2.addEquality(createObjectVariable3, createObjectVariable2, i16, 7);
                            } else {
                                linearSystem2.addEquality(createObjectVariable3, createObjectVariable2, 0, 3);
                                if (i14 > 0) {
                                    linearSystem2.addGreaterThan(createObjectVariable3, createObjectVariable2, i14, 7);
                                }
                                if (i15 < Integer.MAX_VALUE) {
                                    linearSystem2.addLowerThan(createObjectVariable3, createObjectVariable2, i15, 7);
                                }
                            }
                            i14 = i22;
                            solverVariable4 = createObjectVariable4;
                            solverVariable5 = createObjectVariable3;
                            i9 = i20;
                            solverVariable6 = solverVariable3;
                            z10 = z4;
                        } else {
                            i15 = i20;
                            if (i15 == 2 && !z6 && (i22 == 1 || i22 == 0)) {
                                i16 = Math.max(i17, i16);
                                if (i18 > 0) {
                                    i16 = Math.min(i18, i16);
                                }
                                linearSystem2.addEquality(createObjectVariable3, createObjectVariable2, i16, 7);
                                z10 = z4;
                                i9 = i15;
                                i14 = i22;
                                solverVariable4 = createObjectVariable4;
                                solverVariable5 = createObjectVariable3;
                                solverVariable6 = solverVariable3;
                                obj = null;
                            } else {
                                if (i17 == -2) {
                                    i17 = i16;
                                }
                                i10 = i18 != -2 ? i16 : i18;
                                if (i16 > 0 && i22 != 1) {
                                    i16 = 0;
                                }
                                if (i17 > 0) {
                                    linearSystem2.addGreaterThan(createObjectVariable3, createObjectVariable2, i17, 7);
                                    i16 = Math.max(i16, i17);
                                }
                                if (i10 <= 0) {
                                    obj2 = (z2 || i22 != 1) ? 1 : null;
                                    if (obj2 == null) {
                                        i18 = 7;
                                        linearSystem2.addLowerThan(createObjectVariable3, createObjectVariable2, i10, 7);
                                    } else {
                                        i18 = 7;
                                    }
                                    i16 = Math.min(i16, i10);
                                } else {
                                    i18 = 7;
                                }
                                if (i22 != 1) {
                                    if (!z2) {
                                        linearSystem2.addEquality(createObjectVariable3, createObjectVariable2, i16, i18);
                                    } else if (z7) {
                                        linearSystem2.addEquality(createObjectVariable3, createObjectVariable2, i16, 5);
                                        linearSystem2.addLowerThan(createObjectVariable3, createObjectVariable2, i16, i18);
                                    } else {
                                        linearSystem2.addEquality(createObjectVariable3, createObjectVariable2, i16, 5);
                                        linearSystem2.addLowerThan(createObjectVariable3, createObjectVariable2, i16, i18);
                                    }
                                    z10 = z4;
                                    i9 = i15;
                                    i14 = i22;
                                    i18 = i10;
                                    solverVariable4 = createObjectVariable4;
                                    solverVariable5 = createObjectVariable3;
                                    solverVariable6 = solverVariable3;
                                } else {
                                    if (i22 != 2) {
                                        if (constraintAnchor.getType() != Type.TOP) {
                                            if (constraintAnchor.getType() != Type.BOTTOM) {
                                                createObjectVariable = linearSystem2.createObjectVariable(constraintWidget4.mParent.getAnchor(Type.LEFT));
                                                solverVariable4 = linearSystem2.createObjectVariable(constraintWidget4.mParent.getAnchor(Type.RIGHT));
                                                solverVariable5 = createObjectVariable;
                                                i20 = i17;
                                                i9 = i15;
                                                i14 = i22;
                                                solverVariable6 = solverVariable3;
                                                i11 = i10;
                                                createObjectVariable5 = solverVariable4;
                                                solverVariable4 = createObjectVariable4;
                                                createObjectVariable4 = solverVariable5;
                                                solverVariable5 = createObjectVariable3;
                                                linearSystem2.addConstraint(linearSystem.createRow().createRowDimensionRatio(createObjectVariable3, createObjectVariable2, createObjectVariable5, createObjectVariable4, f2));
                                                i18 = i11;
                                                obj = null;
                                                i11 = i20;
                                                z10 = z4;
                                            }
                                        }
                                        solverVariable5 = linearSystem2.createObjectVariable(constraintWidget4.mParent.getAnchor(Type.TOP));
                                        solverVariable4 = linearSystem2.createObjectVariable(constraintWidget4.mParent.getAnchor(Type.BOTTOM));
                                        i20 = i17;
                                        i9 = i15;
                                        i14 = i22;
                                        solverVariable6 = solverVariable3;
                                        i11 = i10;
                                        createObjectVariable5 = solverVariable4;
                                        solverVariable4 = createObjectVariable4;
                                        createObjectVariable4 = solverVariable5;
                                        solverVariable5 = createObjectVariable3;
                                        linearSystem2.addConstraint(linearSystem.createRow().createRowDimensionRatio(createObjectVariable3, createObjectVariable2, createObjectVariable5, createObjectVariable4, f2));
                                        i18 = i11;
                                        obj = null;
                                        i11 = i20;
                                        z10 = z4;
                                    } else {
                                        i9 = i15;
                                        i14 = i22;
                                        solverVariable4 = createObjectVariable4;
                                        solverVariable5 = createObjectVariable3;
                                        solverVariable6 = solverVariable3;
                                        i18 = i10;
                                        i11 = i17;
                                        z10 = true;
                                    }
                                    if (!z9) {
                                        createObjectVariable = solverVariable2;
                                        solverVariable6 = createObjectVariable2;
                                        solverVariable7 = solverVariable9;
                                        i16 = 0;
                                        i22 = 2;
                                        i17 = i9;
                                    } else if (z7) {
                                        if (!isConnected || isConnected2 || isConnected3) {
                                            if (isConnected || isConnected2) {
                                                if (isConnected && isConnected2) {
                                                    linearSystem2.addEquality(solverVariable5, solverVariable6, -constraintAnchor2.getMargin(), 7);
                                                    if (z2) {
                                                        linearSystem2.addGreaterThan(createObjectVariable2, solverVariable9, 0, 5);
                                                    }
                                                } else if (isConnected && isConnected2) {
                                                    constraintWidget = constraintAnchor.mTarget.mOwner;
                                                    constraintWidget2 = constraintAnchor2.mTarget.mOwner;
                                                    parent = getParent();
                                                    if (obj == null) {
                                                        if (i14 != 0) {
                                                            if (i18 == 0 || r21 != 0) {
                                                                obj2 = 1;
                                                                obj3 = null;
                                                                i9 = 5;
                                                                i19 = 5;
                                                            } else {
                                                                obj2 = null;
                                                                obj3 = 1;
                                                                i9 = 7;
                                                                i19 = 7;
                                                            }
                                                            if (!(constraintWidget instanceof Barrier)) {
                                                                if (!(constraintWidget2 instanceof Barrier)) {
                                                                    i17 = i19;
                                                                    obj4 = null;
                                                                    i19 = i9;
                                                                    obj5 = obj3;
                                                                    i12 = 5;
                                                                }
                                                            }
                                                            i19 = i9;
                                                            i17 = 4;
                                                            obj4 = null;
                                                            obj5 = obj3;
                                                            i12 = 5;
                                                        } else {
                                                            if (i14 != 1) {
                                                                i17 = 4;
                                                                obj2 = 1;
                                                                obj4 = 1;
                                                                i12 = 5;
                                                                obj5 = null;
                                                            } else if (i14 != 3) {
                                                                i17 = 4;
                                                                obj2 = null;
                                                                obj4 = null;
                                                            } else if (constraintWidget4.mResolvedDimensionRatioSide != -1) {
                                                                if (z8) {
                                                                    i17 = 5;
                                                                    obj2 = 1;
                                                                    obj4 = 1;
                                                                    i12 = 7;
                                                                } else {
                                                                    i17 = 5;
                                                                    obj2 = 1;
                                                                    obj4 = 1;
                                                                    i12 = z2 ? 5 : 4;
                                                                }
                                                                obj5 = 1;
                                                            } else {
                                                                if (z6) {
                                                                    if (i18 <= 0) {
                                                                        i17 = 5;
                                                                    } else if (i18 == 0 || r21 != 0) {
                                                                        i17 = 4;
                                                                    } else if (z8) {
                                                                        i17 = (constraintWidget == parent || constraintWidget2 == parent) ? 5 : 4;
                                                                        i19 = i17;
                                                                        i17 = 4;
                                                                    } else {
                                                                        i17 = 7;
                                                                    }
                                                                    obj2 = 1;
                                                                    obj4 = 1;
                                                                    i12 = 5;
                                                                    obj5 = 1;
                                                                    i19 = 5;
                                                                } else {
                                                                    i17 = i6;
                                                                    if (i17 != 2) {
                                                                        if (i17 != 1) {
                                                                            obj6 = null;
                                                                            if (obj6 != null) {
                                                                                i17 = 7;
                                                                                i18 = 5;
                                                                            } else {
                                                                                i17 = 5;
                                                                                i18 = 4;
                                                                            }
                                                                            i19 = i17;
                                                                            i17 = i18;
                                                                        }
                                                                    }
                                                                    obj6 = 1;
                                                                    if (obj6 != null) {
                                                                        i17 = 5;
                                                                        i18 = 4;
                                                                    } else {
                                                                        i17 = 7;
                                                                        i18 = 5;
                                                                    }
                                                                    i19 = i17;
                                                                    i17 = i18;
                                                                }
                                                                obj2 = 1;
                                                                obj4 = 1;
                                                                i12 = 5;
                                                                obj5 = 1;
                                                            }
                                                            i19 = 7;
                                                        }
                                                        if (obj4 == null && solverVariable4 == solverVariable6 && constraintWidget != parent) {
                                                            obj7 = null;
                                                            obj8 = null;
                                                        } else {
                                                            obj7 = obj4;
                                                            obj8 = 1;
                                                        }
                                                        if (obj2 == null) {
                                                            z = solverVariable4;
                                                            i13 = i17;
                                                            z4 = solverVariable6;
                                                            dimensionBehaviour = i14;
                                                            constraintWidget3 = parent;
                                                            constraintWidget4 = constraintWidget2;
                                                            solverVariable9 = createObjectVariable2;
                                                            linearSystem.addCentering(createObjectVariable2, z, constraintAnchor.getMargin(), f, z4, solverVariable5, constraintAnchor2.getMargin(), i12);
                                                        } else {
                                                            z4 = solverVariable6;
                                                            z = solverVariable4;
                                                            i13 = i17;
                                                            constraintWidget4 = constraintWidget2;
                                                            solverVariable9 = createObjectVariable2;
                                                            dimensionBehaviour = i14;
                                                            constraintWidget3 = parent;
                                                        }
                                                        i15 = 6;
                                                        solverVariable4 = z;
                                                        solverVariable8 = z4;
                                                        if (obj7 == null) {
                                                            i18 = (z2 || solverVariable4 == solverVariable8 || obj != null || !((constraintWidget instanceof Barrier) || (constraintWidget4 instanceof Barrier))) ? i19 : 6;
                                                            linearSystem2.addGreaterThan(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i18);
                                                            linearSystem2.addLowerThan(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i18);
                                                        } else {
                                                            i18 = i19;
                                                        }
                                                        if (obj8 != null) {
                                                            if (obj5 != null && (!z8 || z3)) {
                                                                if (constraintWidget != constraintWidget3) {
                                                                    if (constraintWidget4 != constraintWidget3) {
                                                                        i15 = i13;
                                                                    }
                                                                }
                                                                if ((constraintWidget instanceof Guideline) || (constraintWidget4 instanceof Guideline)) {
                                                                    i15 = 5;
                                                                }
                                                                if ((constraintWidget instanceof Barrier) || (constraintWidget4 instanceof Barrier)) {
                                                                    i15 = 5;
                                                                }
                                                                if (z8) {
                                                                    i15 = 5;
                                                                }
                                                                i13 = Math.max(i15, i13);
                                                            }
                                                            if (z2) {
                                                                i13 = Math.min(i18, i13);
                                                            }
                                                            linearSystem2.addEquality(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i13);
                                                            linearSystem2.addEquality(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i13);
                                                        }
                                                        if (z2) {
                                                            solverVariable6 = solverVariable9;
                                                        } else {
                                                            solverVariable7 = solverVariable;
                                                            solverVariable6 = solverVariable9;
                                                            i22 = solverVariable7 != solverVariable4 ? constraintAnchor.getMargin() : 0;
                                                            if (solverVariable4 != solverVariable7) {
                                                                linearSystem2.addGreaterThan(solverVariable6, solverVariable7, i22, 5);
                                                            }
                                                        }
                                                        if (z2 && obj != null) {
                                                            i22 = dimensionBehaviour;
                                                            if (i3 == 0 && r21 == 0) {
                                                                if (obj == null && i22 == 3) {
                                                                    i16 = 0;
                                                                    linearSystem2.addGreaterThan(solverVariable5, solverVariable6, 0, 7);
                                                                } else {
                                                                    i16 = 0;
                                                                    linearSystem2.addGreaterThan(solverVariable5, solverVariable6, 0, 5);
                                                                }
                                                                if (z2 && r19) {
                                                                    if (constraintAnchor2.mTarget == null) {
                                                                        createObjectVariable = solverVariable2;
                                                                        i16 = constraintAnchor2.getMargin();
                                                                    } else {
                                                                        createObjectVariable = solverVariable2;
                                                                    }
                                                                    if (solverVariable8 != createObjectVariable) {
                                                                        linearSystem2.addGreaterThan(createObjectVariable, solverVariable5, i16, 5);
                                                                    }
                                                                }
                                                                return;
                                                            }
                                                        }
                                                        i16 = 0;
                                                        if (constraintAnchor2.mTarget == null) {
                                                            createObjectVariable = solverVariable2;
                                                        } else {
                                                            createObjectVariable = solverVariable2;
                                                            i16 = constraintAnchor2.getMargin();
                                                        }
                                                        if (solverVariable8 != createObjectVariable) {
                                                            linearSystem2.addGreaterThan(createObjectVariable, solverVariable5, i16, 5);
                                                        }
                                                        return;
                                                    }
                                                    i17 = 4;
                                                    obj2 = 1;
                                                    obj4 = 1;
                                                    i12 = 5;
                                                    obj5 = null;
                                                    i19 = 5;
                                                    if (obj4 == null) {
                                                    }
                                                    obj7 = obj4;
                                                    obj8 = 1;
                                                    if (obj2 == null) {
                                                        z4 = solverVariable6;
                                                        z = solverVariable4;
                                                        i13 = i17;
                                                        constraintWidget4 = constraintWidget2;
                                                        solverVariable9 = createObjectVariable2;
                                                        dimensionBehaviour = i14;
                                                        constraintWidget3 = parent;
                                                    } else {
                                                        z = solverVariable4;
                                                        i13 = i17;
                                                        z4 = solverVariable6;
                                                        dimensionBehaviour = i14;
                                                        constraintWidget3 = parent;
                                                        constraintWidget4 = constraintWidget2;
                                                        solverVariable9 = createObjectVariable2;
                                                        linearSystem.addCentering(createObjectVariable2, z, constraintAnchor.getMargin(), f, z4, solverVariable5, constraintAnchor2.getMargin(), i12);
                                                    }
                                                    i15 = 6;
                                                    solverVariable4 = z;
                                                    solverVariable8 = z4;
                                                    if (obj7 == null) {
                                                        i18 = i19;
                                                    } else {
                                                        if (z2) {
                                                        }
                                                        linearSystem2.addGreaterThan(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i18);
                                                        linearSystem2.addLowerThan(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i18);
                                                    }
                                                    if (obj8 != null) {
                                                        if (constraintWidget != constraintWidget3) {
                                                            if (constraintWidget4 != constraintWidget3) {
                                                                i15 = i13;
                                                            }
                                                        }
                                                        i15 = 5;
                                                        i15 = 5;
                                                        if (z8) {
                                                            i15 = 5;
                                                        }
                                                        i13 = Math.max(i15, i13);
                                                        if (z2) {
                                                            i13 = Math.min(i18, i13);
                                                        }
                                                        linearSystem2.addEquality(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i13);
                                                        linearSystem2.addEquality(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i13);
                                                    }
                                                    if (z2) {
                                                        solverVariable6 = solverVariable9;
                                                    } else {
                                                        solverVariable7 = solverVariable;
                                                        solverVariable6 = solverVariable9;
                                                        if (solverVariable7 != solverVariable4) {
                                                        }
                                                        if (solverVariable4 != solverVariable7) {
                                                            linearSystem2.addGreaterThan(solverVariable6, solverVariable7, i22, 5);
                                                        }
                                                    }
                                                    i22 = dimensionBehaviour;
                                                    if (obj == null) {
                                                    }
                                                    i16 = 0;
                                                    linearSystem2.addGreaterThan(solverVariable5, solverVariable6, 0, 5);
                                                    if (constraintAnchor2.mTarget == null) {
                                                        createObjectVariable = solverVariable2;
                                                        i16 = constraintAnchor2.getMargin();
                                                    } else {
                                                        createObjectVariable = solverVariable2;
                                                    }
                                                    if (solverVariable8 != createObjectVariable) {
                                                        linearSystem2.addGreaterThan(createObjectVariable, solverVariable5, i16, 5);
                                                    }
                                                    return;
                                                }
                                            }
                                        }
                                        solverVariable8 = solverVariable6;
                                        i16 = 0;
                                        if (constraintAnchor2.mTarget == null) {
                                            createObjectVariable = solverVariable2;
                                        } else {
                                            createObjectVariable = solverVariable2;
                                            i16 = constraintAnchor2.getMargin();
                                        }
                                        if (solverVariable8 != createObjectVariable) {
                                            linearSystem2.addGreaterThan(createObjectVariable, solverVariable5, i16, 5);
                                        }
                                        return;
                                    } else {
                                        createObjectVariable = solverVariable2;
                                        solverVariable6 = createObjectVariable2;
                                        solverVariable7 = solverVariable9;
                                        i17 = i9;
                                        i16 = 0;
                                        i22 = 2;
                                    }
                                    if (i17 >= i22 && z2 && r19) {
                                        ConstraintAnchor constraintAnchor4;
                                        ConstraintWidget constraintWidget5;
                                        DimensionBehaviour[] dimensionBehaviourArr;
                                        DimensionBehaviour dimensionBehaviour2;
                                        DimensionBehaviour dimensionBehaviour3;
                                        linearSystem2.addGreaterThan(solverVariable6, solverVariable7, i16, 7);
                                        constraintWidget4 = this;
                                        if (!z) {
                                            if (constraintWidget4.mBaseline.mTarget != null) {
                                                i22 = 0;
                                                if (!z) {
                                                    constraintAnchor4 = constraintWidget4.mBaseline.mTarget;
                                                    if (constraintAnchor4 != null) {
                                                        constraintWidget5 = constraintAnchor4.mOwner;
                                                        if (constraintWidget5.mDimensionRatio != 0.0f) {
                                                            dimensionBehaviourArr = constraintWidget5.mListDimensionBehaviors;
                                                            dimensionBehaviour2 = dimensionBehaviourArr[i16];
                                                            dimensionBehaviour3 = DimensionBehaviour.MATCH_CONSTRAINT;
                                                            if (dimensionBehaviour2 == dimensionBehaviour3) {
                                                                i17 = 1;
                                                                if (dimensionBehaviourArr[1] == dimensionBehaviour3) {
                                                                    if (i17 != 0) {
                                                                        linearSystem2.addGreaterThan(createObjectVariable, solverVariable5, i16, 7);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        i17 = 0;
                                                        if (i17 != 0) {
                                                            linearSystem2.addGreaterThan(createObjectVariable, solverVariable5, i16, 7);
                                                        }
                                                    }
                                                }
                                                i17 = i22;
                                                if (i17 != 0) {
                                                    linearSystem2.addGreaterThan(createObjectVariable, solverVariable5, i16, 7);
                                                }
                                            }
                                        }
                                        i22 = 1;
                                        if (z) {
                                            constraintAnchor4 = constraintWidget4.mBaseline.mTarget;
                                            if (constraintAnchor4 != null) {
                                                constraintWidget5 = constraintAnchor4.mOwner;
                                                if (constraintWidget5.mDimensionRatio != 0.0f) {
                                                    dimensionBehaviourArr = constraintWidget5.mListDimensionBehaviors;
                                                    dimensionBehaviour2 = dimensionBehaviourArr[i16];
                                                    dimensionBehaviour3 = DimensionBehaviour.MATCH_CONSTRAINT;
                                                    if (dimensionBehaviour2 == dimensionBehaviour3) {
                                                        i17 = 1;
                                                        if (dimensionBehaviourArr[1] == dimensionBehaviour3) {
                                                            if (i17 != 0) {
                                                                linearSystem2.addGreaterThan(createObjectVariable, solverVariable5, i16, 7);
                                                            }
                                                        }
                                                    }
                                                }
                                                i17 = 0;
                                                if (i17 != 0) {
                                                    linearSystem2.addGreaterThan(createObjectVariable, solverVariable5, i16, 7);
                                                }
                                            }
                                        }
                                        i17 = i22;
                                        if (i17 != 0) {
                                            linearSystem2.addGreaterThan(createObjectVariable, solverVariable5, i16, 7);
                                        }
                                    } else {
                                        constraintWidget4 = this;
                                    }
                                }
                            }
                        }
                        i11 = i17;
                        if (!z9) {
                            createObjectVariable = solverVariable2;
                            solverVariable6 = createObjectVariable2;
                            solverVariable7 = solverVariable9;
                            i16 = 0;
                            i22 = 2;
                            i17 = i9;
                        } else if (z7) {
                            if (isConnected) {
                            }
                            if (isConnected) {
                            }
                            if (isConnected) {
                            }
                            constraintWidget = constraintAnchor.mTarget.mOwner;
                            constraintWidget2 = constraintAnchor2.mTarget.mOwner;
                            parent = getParent();
                            if (obj == null) {
                                i17 = 4;
                                obj2 = 1;
                                obj4 = 1;
                            } else {
                                if (i14 != 0) {
                                    if (i14 != 1) {
                                        i17 = 4;
                                        obj2 = 1;
                                        obj4 = 1;
                                        i12 = 5;
                                        obj5 = null;
                                    } else if (i14 != 3) {
                                        i17 = 4;
                                        obj2 = null;
                                        obj4 = null;
                                    } else if (constraintWidget4.mResolvedDimensionRatioSide != -1) {
                                        if (z6) {
                                            if (i18 <= 0) {
                                                if (i18 == 0) {
                                                }
                                                i17 = 4;
                                            } else {
                                                i17 = 5;
                                            }
                                            obj2 = 1;
                                            obj4 = 1;
                                            i12 = 5;
                                            obj5 = 1;
                                            i19 = 5;
                                        } else {
                                            i17 = i6;
                                            if (i17 != 2) {
                                                if (i17 != 1) {
                                                    obj6 = null;
                                                    if (obj6 != null) {
                                                        i17 = 7;
                                                        i18 = 5;
                                                    } else {
                                                        i17 = 5;
                                                        i18 = 4;
                                                    }
                                                    i19 = i17;
                                                    i17 = i18;
                                                }
                                            }
                                            obj6 = 1;
                                            if (obj6 != null) {
                                                i17 = 5;
                                                i18 = 4;
                                            } else {
                                                i17 = 7;
                                                i18 = 5;
                                            }
                                            i19 = i17;
                                            i17 = i18;
                                        }
                                        obj2 = 1;
                                        obj4 = 1;
                                        i12 = 5;
                                        obj5 = 1;
                                    } else {
                                        if (z8) {
                                            i17 = 5;
                                            obj2 = 1;
                                            obj4 = 1;
                                            i12 = 7;
                                        } else {
                                            i17 = 5;
                                            obj2 = 1;
                                            obj4 = 1;
                                            if (z2) {
                                            }
                                        }
                                        obj5 = 1;
                                    }
                                    i19 = 7;
                                } else {
                                    if (i18 == 0) {
                                    }
                                    obj2 = 1;
                                    obj3 = null;
                                    i9 = 5;
                                    i19 = 5;
                                    if (constraintWidget instanceof Barrier) {
                                        if (!(constraintWidget2 instanceof Barrier)) {
                                            i17 = i19;
                                            obj4 = null;
                                            i19 = i9;
                                            obj5 = obj3;
                                            i12 = 5;
                                        }
                                    }
                                    i19 = i9;
                                    i17 = 4;
                                    obj4 = null;
                                    obj5 = obj3;
                                    i12 = 5;
                                }
                                if (obj4 == null) {
                                }
                                obj7 = obj4;
                                obj8 = 1;
                                if (obj2 == null) {
                                    z = solverVariable4;
                                    i13 = i17;
                                    z4 = solverVariable6;
                                    dimensionBehaviour = i14;
                                    constraintWidget3 = parent;
                                    constraintWidget4 = constraintWidget2;
                                    solverVariable9 = createObjectVariable2;
                                    linearSystem.addCentering(createObjectVariable2, z, constraintAnchor.getMargin(), f, z4, solverVariable5, constraintAnchor2.getMargin(), i12);
                                } else {
                                    z4 = solverVariable6;
                                    z = solverVariable4;
                                    i13 = i17;
                                    constraintWidget4 = constraintWidget2;
                                    solverVariable9 = createObjectVariable2;
                                    dimensionBehaviour = i14;
                                    constraintWidget3 = parent;
                                }
                                i15 = 6;
                                solverVariable4 = z;
                                solverVariable8 = z4;
                                if (obj7 == null) {
                                    if (z2) {
                                    }
                                    linearSystem2.addGreaterThan(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i18);
                                    linearSystem2.addLowerThan(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i18);
                                } else {
                                    i18 = i19;
                                }
                                if (obj8 != null) {
                                    if (constraintWidget != constraintWidget3) {
                                        if (constraintWidget4 != constraintWidget3) {
                                            i15 = i13;
                                        }
                                    }
                                    i15 = 5;
                                    i15 = 5;
                                    if (z8) {
                                        i15 = 5;
                                    }
                                    i13 = Math.max(i15, i13);
                                    if (z2) {
                                        i13 = Math.min(i18, i13);
                                    }
                                    linearSystem2.addEquality(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i13);
                                    linearSystem2.addEquality(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i13);
                                }
                                if (z2) {
                                    solverVariable7 = solverVariable;
                                    solverVariable6 = solverVariable9;
                                    if (solverVariable7 != solverVariable4) {
                                    }
                                    if (solverVariable4 != solverVariable7) {
                                        linearSystem2.addGreaterThan(solverVariable6, solverVariable7, i22, 5);
                                    }
                                } else {
                                    solverVariable6 = solverVariable9;
                                }
                                i22 = dimensionBehaviour;
                                if (obj == null) {
                                }
                                i16 = 0;
                                linearSystem2.addGreaterThan(solverVariable5, solverVariable6, 0, 5);
                                if (constraintAnchor2.mTarget == null) {
                                    createObjectVariable = solverVariable2;
                                    i16 = constraintAnchor2.getMargin();
                                } else {
                                    createObjectVariable = solverVariable2;
                                }
                                if (solverVariable8 != createObjectVariable) {
                                    linearSystem2.addGreaterThan(createObjectVariable, solverVariable5, i16, 5);
                                }
                                return;
                            }
                            i12 = 5;
                            obj5 = null;
                            i19 = 5;
                            if (obj4 == null) {
                            }
                            obj7 = obj4;
                            obj8 = 1;
                            if (obj2 == null) {
                                z4 = solverVariable6;
                                z = solverVariable4;
                                i13 = i17;
                                constraintWidget4 = constraintWidget2;
                                solverVariable9 = createObjectVariable2;
                                dimensionBehaviour = i14;
                                constraintWidget3 = parent;
                            } else {
                                z = solverVariable4;
                                i13 = i17;
                                z4 = solverVariable6;
                                dimensionBehaviour = i14;
                                constraintWidget3 = parent;
                                constraintWidget4 = constraintWidget2;
                                solverVariable9 = createObjectVariable2;
                                linearSystem.addCentering(createObjectVariable2, z, constraintAnchor.getMargin(), f, z4, solverVariable5, constraintAnchor2.getMargin(), i12);
                            }
                            i15 = 6;
                            solverVariable4 = z;
                            solverVariable8 = z4;
                            if (obj7 == null) {
                                i18 = i19;
                            } else {
                                if (z2) {
                                }
                                linearSystem2.addGreaterThan(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i18);
                                linearSystem2.addLowerThan(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i18);
                            }
                            if (obj8 != null) {
                                if (constraintWidget != constraintWidget3) {
                                    if (constraintWidget4 != constraintWidget3) {
                                        i15 = i13;
                                    }
                                }
                                i15 = 5;
                                i15 = 5;
                                if (z8) {
                                    i15 = 5;
                                }
                                i13 = Math.max(i15, i13);
                                if (z2) {
                                    i13 = Math.min(i18, i13);
                                }
                                linearSystem2.addEquality(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i13);
                                linearSystem2.addEquality(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i13);
                            }
                            if (z2) {
                                solverVariable6 = solverVariable9;
                            } else {
                                solverVariable7 = solverVariable;
                                solverVariable6 = solverVariable9;
                                if (solverVariable7 != solverVariable4) {
                                }
                                if (solverVariable4 != solverVariable7) {
                                    linearSystem2.addGreaterThan(solverVariable6, solverVariable7, i22, 5);
                                }
                            }
                            i22 = dimensionBehaviour;
                            if (obj == null) {
                            }
                            i16 = 0;
                            linearSystem2.addGreaterThan(solverVariable5, solverVariable6, 0, 5);
                            if (constraintAnchor2.mTarget == null) {
                                createObjectVariable = solverVariable2;
                            } else {
                                createObjectVariable = solverVariable2;
                                i16 = constraintAnchor2.getMargin();
                            }
                            if (solverVariable8 != createObjectVariable) {
                                linearSystem2.addGreaterThan(createObjectVariable, solverVariable5, i16, 5);
                            }
                            return;
                        } else {
                            createObjectVariable = solverVariable2;
                            solverVariable6 = createObjectVariable2;
                            solverVariable7 = solverVariable9;
                            i17 = i9;
                            i16 = 0;
                            i22 = 2;
                        }
                        if (i17 >= i22) {
                        }
                        constraintWidget4 = this;
                    }
                }
                solverVariable3 = createObjectVariable5;
                if (obj != null) {
                    i15 = i20;
                    if (i15 == 2) {
                    }
                    if (i17 == -2) {
                        i17 = i16;
                    }
                    if (i18 != -2) {
                    }
                    i16 = 0;
                    if (i17 > 0) {
                        linearSystem2.addGreaterThan(createObjectVariable3, createObjectVariable2, i17, 7);
                        i16 = Math.max(i16, i17);
                    }
                    if (i10 <= 0) {
                        i18 = 7;
                    } else {
                        if (z2) {
                        }
                        if (obj2 == null) {
                            i18 = 7;
                        } else {
                            i18 = 7;
                            linearSystem2.addLowerThan(createObjectVariable3, createObjectVariable2, i10, 7);
                        }
                        i16 = Math.min(i16, i10);
                    }
                    if (i22 != 1) {
                        if (i22 != 2) {
                            i9 = i15;
                            i14 = i22;
                            solverVariable4 = createObjectVariable4;
                            solverVariable5 = createObjectVariable3;
                            solverVariable6 = solverVariable3;
                            i18 = i10;
                            i11 = i17;
                            z10 = true;
                        } else {
                            if (constraintAnchor.getType() != Type.TOP) {
                                if (constraintAnchor.getType() != Type.BOTTOM) {
                                    createObjectVariable = linearSystem2.createObjectVariable(constraintWidget4.mParent.getAnchor(Type.LEFT));
                                    solverVariable4 = linearSystem2.createObjectVariable(constraintWidget4.mParent.getAnchor(Type.RIGHT));
                                    solverVariable5 = createObjectVariable;
                                    i20 = i17;
                                    i9 = i15;
                                    i14 = i22;
                                    solverVariable6 = solverVariable3;
                                    i11 = i10;
                                    createObjectVariable5 = solverVariable4;
                                    solverVariable4 = createObjectVariable4;
                                    createObjectVariable4 = solverVariable5;
                                    solverVariable5 = createObjectVariable3;
                                    linearSystem2.addConstraint(linearSystem.createRow().createRowDimensionRatio(createObjectVariable3, createObjectVariable2, createObjectVariable5, createObjectVariable4, f2));
                                    i18 = i11;
                                    obj = null;
                                    i11 = i20;
                                    z10 = z4;
                                }
                            }
                            solverVariable5 = linearSystem2.createObjectVariable(constraintWidget4.mParent.getAnchor(Type.TOP));
                            solverVariable4 = linearSystem2.createObjectVariable(constraintWidget4.mParent.getAnchor(Type.BOTTOM));
                            i20 = i17;
                            i9 = i15;
                            i14 = i22;
                            solverVariable6 = solverVariable3;
                            i11 = i10;
                            createObjectVariable5 = solverVariable4;
                            solverVariable4 = createObjectVariable4;
                            createObjectVariable4 = solverVariable5;
                            solverVariable5 = createObjectVariable3;
                            linearSystem2.addConstraint(linearSystem.createRow().createRowDimensionRatio(createObjectVariable3, createObjectVariable2, createObjectVariable5, createObjectVariable4, f2));
                            i18 = i11;
                            obj = null;
                            i11 = i20;
                            z10 = z4;
                        }
                        if (!z9) {
                            createObjectVariable = solverVariable2;
                            solverVariable6 = createObjectVariable2;
                            solverVariable7 = solverVariable9;
                            i16 = 0;
                            i22 = 2;
                            i17 = i9;
                        } else if (z7) {
                            createObjectVariable = solverVariable2;
                            solverVariable6 = createObjectVariable2;
                            solverVariable7 = solverVariable9;
                            i17 = i9;
                            i16 = 0;
                            i22 = 2;
                        } else {
                            if (isConnected) {
                            }
                            if (isConnected) {
                            }
                            if (isConnected) {
                            }
                            constraintWidget = constraintAnchor.mTarget.mOwner;
                            constraintWidget2 = constraintAnchor2.mTarget.mOwner;
                            parent = getParent();
                            if (obj == null) {
                                if (i14 != 0) {
                                    if (i18 == 0) {
                                    }
                                    obj2 = 1;
                                    obj3 = null;
                                    i9 = 5;
                                    i19 = 5;
                                    if (constraintWidget instanceof Barrier) {
                                        if (!(constraintWidget2 instanceof Barrier)) {
                                            i17 = i19;
                                            obj4 = null;
                                            i19 = i9;
                                            obj5 = obj3;
                                            i12 = 5;
                                        }
                                    }
                                    i19 = i9;
                                    i17 = 4;
                                    obj4 = null;
                                    obj5 = obj3;
                                    i12 = 5;
                                } else {
                                    if (i14 != 1) {
                                        i17 = 4;
                                        obj2 = 1;
                                        obj4 = 1;
                                        i12 = 5;
                                        obj5 = null;
                                    } else if (i14 != 3) {
                                        i17 = 4;
                                        obj2 = null;
                                        obj4 = null;
                                    } else if (constraintWidget4.mResolvedDimensionRatioSide != -1) {
                                        if (z8) {
                                            i17 = 5;
                                            obj2 = 1;
                                            obj4 = 1;
                                            if (z2) {
                                            }
                                        } else {
                                            i17 = 5;
                                            obj2 = 1;
                                            obj4 = 1;
                                            i12 = 7;
                                        }
                                        obj5 = 1;
                                    } else {
                                        if (z6) {
                                            i17 = i6;
                                            if (i17 != 2) {
                                                if (i17 != 1) {
                                                    obj6 = null;
                                                    if (obj6 != null) {
                                                        i17 = 7;
                                                        i18 = 5;
                                                    } else {
                                                        i17 = 5;
                                                        i18 = 4;
                                                    }
                                                    i19 = i17;
                                                    i17 = i18;
                                                }
                                            }
                                            obj6 = 1;
                                            if (obj6 != null) {
                                                i17 = 5;
                                                i18 = 4;
                                            } else {
                                                i17 = 7;
                                                i18 = 5;
                                            }
                                            i19 = i17;
                                            i17 = i18;
                                        } else {
                                            if (i18 <= 0) {
                                                i17 = 5;
                                            } else {
                                                if (i18 == 0) {
                                                }
                                                i17 = 4;
                                            }
                                            obj2 = 1;
                                            obj4 = 1;
                                            i12 = 5;
                                            obj5 = 1;
                                            i19 = 5;
                                        }
                                        obj2 = 1;
                                        obj4 = 1;
                                        i12 = 5;
                                        obj5 = 1;
                                    }
                                    i19 = 7;
                                }
                                if (obj4 == null) {
                                }
                                obj7 = obj4;
                                obj8 = 1;
                                if (obj2 == null) {
                                    z = solverVariable4;
                                    i13 = i17;
                                    z4 = solverVariable6;
                                    dimensionBehaviour = i14;
                                    constraintWidget3 = parent;
                                    constraintWidget4 = constraintWidget2;
                                    solverVariable9 = createObjectVariable2;
                                    linearSystem.addCentering(createObjectVariable2, z, constraintAnchor.getMargin(), f, z4, solverVariable5, constraintAnchor2.getMargin(), i12);
                                } else {
                                    z4 = solverVariable6;
                                    z = solverVariable4;
                                    i13 = i17;
                                    constraintWidget4 = constraintWidget2;
                                    solverVariable9 = createObjectVariable2;
                                    dimensionBehaviour = i14;
                                    constraintWidget3 = parent;
                                }
                                i15 = 6;
                                solverVariable4 = z;
                                solverVariable8 = z4;
                                if (obj7 == null) {
                                    if (z2) {
                                    }
                                    linearSystem2.addGreaterThan(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i18);
                                    linearSystem2.addLowerThan(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i18);
                                } else {
                                    i18 = i19;
                                }
                                if (obj8 != null) {
                                    if (constraintWidget != constraintWidget3) {
                                        if (constraintWidget4 != constraintWidget3) {
                                            i15 = i13;
                                        }
                                    }
                                    i15 = 5;
                                    i15 = 5;
                                    if (z8) {
                                        i15 = 5;
                                    }
                                    i13 = Math.max(i15, i13);
                                    if (z2) {
                                        i13 = Math.min(i18, i13);
                                    }
                                    linearSystem2.addEquality(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i13);
                                    linearSystem2.addEquality(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i13);
                                }
                                if (z2) {
                                    solverVariable7 = solverVariable;
                                    solverVariable6 = solverVariable9;
                                    if (solverVariable7 != solverVariable4) {
                                    }
                                    if (solverVariable4 != solverVariable7) {
                                        linearSystem2.addGreaterThan(solverVariable6, solverVariable7, i22, 5);
                                    }
                                } else {
                                    solverVariable6 = solverVariable9;
                                }
                                i22 = dimensionBehaviour;
                                if (obj == null) {
                                }
                                i16 = 0;
                                linearSystem2.addGreaterThan(solverVariable5, solverVariable6, 0, 5);
                                if (constraintAnchor2.mTarget == null) {
                                    createObjectVariable = solverVariable2;
                                    i16 = constraintAnchor2.getMargin();
                                } else {
                                    createObjectVariable = solverVariable2;
                                }
                                if (solverVariable8 != createObjectVariable) {
                                    linearSystem2.addGreaterThan(createObjectVariable, solverVariable5, i16, 5);
                                }
                                return;
                            }
                            i17 = 4;
                            obj2 = 1;
                            obj4 = 1;
                            i12 = 5;
                            obj5 = null;
                            i19 = 5;
                            if (obj4 == null) {
                            }
                            obj7 = obj4;
                            obj8 = 1;
                            if (obj2 == null) {
                                z4 = solverVariable6;
                                z = solverVariable4;
                                i13 = i17;
                                constraintWidget4 = constraintWidget2;
                                solverVariable9 = createObjectVariable2;
                                dimensionBehaviour = i14;
                                constraintWidget3 = parent;
                            } else {
                                z = solverVariable4;
                                i13 = i17;
                                z4 = solverVariable6;
                                dimensionBehaviour = i14;
                                constraintWidget3 = parent;
                                constraintWidget4 = constraintWidget2;
                                solverVariable9 = createObjectVariable2;
                                linearSystem.addCentering(createObjectVariable2, z, constraintAnchor.getMargin(), f, z4, solverVariable5, constraintAnchor2.getMargin(), i12);
                            }
                            i15 = 6;
                            solverVariable4 = z;
                            solverVariable8 = z4;
                            if (obj7 == null) {
                                i18 = i19;
                            } else {
                                if (z2) {
                                }
                                linearSystem2.addGreaterThan(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i18);
                                linearSystem2.addLowerThan(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i18);
                            }
                            if (obj8 != null) {
                                if (constraintWidget != constraintWidget3) {
                                    if (constraintWidget4 != constraintWidget3) {
                                        i15 = i13;
                                    }
                                }
                                i15 = 5;
                                i15 = 5;
                                if (z8) {
                                    i15 = 5;
                                }
                                i13 = Math.max(i15, i13);
                                if (z2) {
                                    i13 = Math.min(i18, i13);
                                }
                                linearSystem2.addEquality(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i13);
                                linearSystem2.addEquality(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i13);
                            }
                            if (z2) {
                                solverVariable6 = solverVariable9;
                            } else {
                                solverVariable7 = solverVariable;
                                solverVariable6 = solverVariable9;
                                if (solverVariable7 != solverVariable4) {
                                }
                                if (solverVariable4 != solverVariable7) {
                                    linearSystem2.addGreaterThan(solverVariable6, solverVariable7, i22, 5);
                                }
                            }
                            i22 = dimensionBehaviour;
                            if (obj == null) {
                            }
                            i16 = 0;
                            linearSystem2.addGreaterThan(solverVariable5, solverVariable6, 0, 5);
                            if (constraintAnchor2.mTarget == null) {
                                createObjectVariable = solverVariable2;
                            } else {
                                createObjectVariable = solverVariable2;
                                i16 = constraintAnchor2.getMargin();
                            }
                            if (solverVariable8 != createObjectVariable) {
                                linearSystem2.addGreaterThan(createObjectVariable, solverVariable5, i16, 5);
                            }
                            return;
                        }
                        if (i17 >= i22) {
                        }
                        constraintWidget4 = this;
                    }
                    if (!z2) {
                        linearSystem2.addEquality(createObjectVariable3, createObjectVariable2, i16, i18);
                    } else if (z7) {
                        linearSystem2.addEquality(createObjectVariable3, createObjectVariable2, i16, 5);
                        linearSystem2.addLowerThan(createObjectVariable3, createObjectVariable2, i16, i18);
                    } else {
                        linearSystem2.addEquality(createObjectVariable3, createObjectVariable2, i16, 5);
                        linearSystem2.addLowerThan(createObjectVariable3, createObjectVariable2, i16, i18);
                    }
                    z10 = z4;
                    i9 = i15;
                    i14 = i22;
                    i18 = i10;
                    solverVariable4 = createObjectVariable4;
                    solverVariable5 = createObjectVariable3;
                    solverVariable6 = solverVariable3;
                } else {
                    if (z5) {
                        linearSystem2.addEquality(createObjectVariable3, createObjectVariable2, i16, 7);
                    } else {
                        linearSystem2.addEquality(createObjectVariable3, createObjectVariable2, 0, 3);
                        if (i14 > 0) {
                            linearSystem2.addGreaterThan(createObjectVariable3, createObjectVariable2, i14, 7);
                        }
                        if (i15 < Integer.MAX_VALUE) {
                            linearSystem2.addLowerThan(createObjectVariable3, createObjectVariable2, i15, 7);
                        }
                    }
                    i14 = i22;
                    solverVariable4 = createObjectVariable4;
                    solverVariable5 = createObjectVariable3;
                    i9 = i20;
                    solverVariable6 = solverVariable3;
                    z10 = z4;
                }
                i11 = i17;
                if (!z9) {
                    createObjectVariable = solverVariable2;
                    solverVariable6 = createObjectVariable2;
                    solverVariable7 = solverVariable9;
                    i16 = 0;
                    i22 = 2;
                    i17 = i9;
                } else if (z7) {
                    if (isConnected) {
                    }
                    if (isConnected) {
                    }
                    if (isConnected) {
                    }
                    constraintWidget = constraintAnchor.mTarget.mOwner;
                    constraintWidget2 = constraintAnchor2.mTarget.mOwner;
                    parent = getParent();
                    if (obj == null) {
                        i17 = 4;
                        obj2 = 1;
                        obj4 = 1;
                    } else {
                        if (i14 != 0) {
                            if (i14 != 1) {
                                i17 = 4;
                                obj2 = 1;
                                obj4 = 1;
                                i12 = 5;
                                obj5 = null;
                            } else if (i14 != 3) {
                                i17 = 4;
                                obj2 = null;
                                obj4 = null;
                            } else if (constraintWidget4.mResolvedDimensionRatioSide != -1) {
                                if (z6) {
                                    if (i18 <= 0) {
                                        if (i18 == 0) {
                                        }
                                        i17 = 4;
                                    } else {
                                        i17 = 5;
                                    }
                                    obj2 = 1;
                                    obj4 = 1;
                                    i12 = 5;
                                    obj5 = 1;
                                    i19 = 5;
                                } else {
                                    i17 = i6;
                                    if (i17 != 2) {
                                        if (i17 != 1) {
                                            obj6 = null;
                                            if (obj6 != null) {
                                                i17 = 7;
                                                i18 = 5;
                                            } else {
                                                i17 = 5;
                                                i18 = 4;
                                            }
                                            i19 = i17;
                                            i17 = i18;
                                        }
                                    }
                                    obj6 = 1;
                                    if (obj6 != null) {
                                        i17 = 5;
                                        i18 = 4;
                                    } else {
                                        i17 = 7;
                                        i18 = 5;
                                    }
                                    i19 = i17;
                                    i17 = i18;
                                }
                                obj2 = 1;
                                obj4 = 1;
                                i12 = 5;
                                obj5 = 1;
                            } else {
                                if (z8) {
                                    i17 = 5;
                                    obj2 = 1;
                                    obj4 = 1;
                                    i12 = 7;
                                } else {
                                    i17 = 5;
                                    obj2 = 1;
                                    obj4 = 1;
                                    if (z2) {
                                    }
                                }
                                obj5 = 1;
                            }
                            i19 = 7;
                        } else {
                            if (i18 == 0) {
                            }
                            obj2 = 1;
                            obj3 = null;
                            i9 = 5;
                            i19 = 5;
                            if (constraintWidget instanceof Barrier) {
                                if (!(constraintWidget2 instanceof Barrier)) {
                                    i17 = i19;
                                    obj4 = null;
                                    i19 = i9;
                                    obj5 = obj3;
                                    i12 = 5;
                                }
                            }
                            i19 = i9;
                            i17 = 4;
                            obj4 = null;
                            obj5 = obj3;
                            i12 = 5;
                        }
                        if (obj4 == null) {
                        }
                        obj7 = obj4;
                        obj8 = 1;
                        if (obj2 == null) {
                            z = solverVariable4;
                            i13 = i17;
                            z4 = solverVariable6;
                            dimensionBehaviour = i14;
                            constraintWidget3 = parent;
                            constraintWidget4 = constraintWidget2;
                            solverVariable9 = createObjectVariable2;
                            linearSystem.addCentering(createObjectVariable2, z, constraintAnchor.getMargin(), f, z4, solverVariable5, constraintAnchor2.getMargin(), i12);
                        } else {
                            z4 = solverVariable6;
                            z = solverVariable4;
                            i13 = i17;
                            constraintWidget4 = constraintWidget2;
                            solverVariable9 = createObjectVariable2;
                            dimensionBehaviour = i14;
                            constraintWidget3 = parent;
                        }
                        i15 = 6;
                        solverVariable4 = z;
                        solverVariable8 = z4;
                        if (obj7 == null) {
                            if (z2) {
                            }
                            linearSystem2.addGreaterThan(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i18);
                            linearSystem2.addLowerThan(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i18);
                        } else {
                            i18 = i19;
                        }
                        if (obj8 != null) {
                            if (constraintWidget != constraintWidget3) {
                                if (constraintWidget4 != constraintWidget3) {
                                    i15 = i13;
                                }
                            }
                            i15 = 5;
                            i15 = 5;
                            if (z8) {
                                i15 = 5;
                            }
                            i13 = Math.max(i15, i13);
                            if (z2) {
                                i13 = Math.min(i18, i13);
                            }
                            linearSystem2.addEquality(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i13);
                            linearSystem2.addEquality(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i13);
                        }
                        if (z2) {
                            solverVariable7 = solverVariable;
                            solverVariable6 = solverVariable9;
                            if (solverVariable7 != solverVariable4) {
                            }
                            if (solverVariable4 != solverVariable7) {
                                linearSystem2.addGreaterThan(solverVariable6, solverVariable7, i22, 5);
                            }
                        } else {
                            solverVariable6 = solverVariable9;
                        }
                        i22 = dimensionBehaviour;
                        if (obj == null) {
                        }
                        i16 = 0;
                        linearSystem2.addGreaterThan(solverVariable5, solverVariable6, 0, 5);
                        if (constraintAnchor2.mTarget == null) {
                            createObjectVariable = solverVariable2;
                            i16 = constraintAnchor2.getMargin();
                        } else {
                            createObjectVariable = solverVariable2;
                        }
                        if (solverVariable8 != createObjectVariable) {
                            linearSystem2.addGreaterThan(createObjectVariable, solverVariable5, i16, 5);
                        }
                        return;
                    }
                    i12 = 5;
                    obj5 = null;
                    i19 = 5;
                    if (obj4 == null) {
                    }
                    obj7 = obj4;
                    obj8 = 1;
                    if (obj2 == null) {
                        z4 = solverVariable6;
                        z = solverVariable4;
                        i13 = i17;
                        constraintWidget4 = constraintWidget2;
                        solverVariable9 = createObjectVariable2;
                        dimensionBehaviour = i14;
                        constraintWidget3 = parent;
                    } else {
                        z = solverVariable4;
                        i13 = i17;
                        z4 = solverVariable6;
                        dimensionBehaviour = i14;
                        constraintWidget3 = parent;
                        constraintWidget4 = constraintWidget2;
                        solverVariable9 = createObjectVariable2;
                        linearSystem.addCentering(createObjectVariable2, z, constraintAnchor.getMargin(), f, z4, solverVariable5, constraintAnchor2.getMargin(), i12);
                    }
                    i15 = 6;
                    solverVariable4 = z;
                    solverVariable8 = z4;
                    if (obj7 == null) {
                        i18 = i19;
                    } else {
                        if (z2) {
                        }
                        linearSystem2.addGreaterThan(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i18);
                        linearSystem2.addLowerThan(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i18);
                    }
                    if (obj8 != null) {
                        if (constraintWidget != constraintWidget3) {
                            if (constraintWidget4 != constraintWidget3) {
                                i15 = i13;
                            }
                        }
                        i15 = 5;
                        i15 = 5;
                        if (z8) {
                            i15 = 5;
                        }
                        i13 = Math.max(i15, i13);
                        if (z2) {
                            i13 = Math.min(i18, i13);
                        }
                        linearSystem2.addEquality(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i13);
                        linearSystem2.addEquality(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i13);
                    }
                    if (z2) {
                        solverVariable6 = solverVariable9;
                    } else {
                        solverVariable7 = solverVariable;
                        solverVariable6 = solverVariable9;
                        if (solverVariable7 != solverVariable4) {
                        }
                        if (solverVariable4 != solverVariable7) {
                            linearSystem2.addGreaterThan(solverVariable6, solverVariable7, i22, 5);
                        }
                    }
                    i22 = dimensionBehaviour;
                    if (obj == null) {
                    }
                    i16 = 0;
                    linearSystem2.addGreaterThan(solverVariable5, solverVariable6, 0, 5);
                    if (constraintAnchor2.mTarget == null) {
                        createObjectVariable = solverVariable2;
                    } else {
                        createObjectVariable = solverVariable2;
                        i16 = constraintAnchor2.getMargin();
                    }
                    if (solverVariable8 != createObjectVariable) {
                        linearSystem2.addGreaterThan(createObjectVariable, solverVariable5, i16, 5);
                    }
                    return;
                } else {
                    createObjectVariable = solverVariable2;
                    solverVariable6 = createObjectVariable2;
                    solverVariable7 = solverVariable9;
                    i17 = i9;
                    i16 = 0;
                    i22 = 2;
                }
                if (i17 >= i22) {
                }
                constraintWidget4 = this;
            }
        }
        obj = null;
        if (constraintWidget4.mVisibility != 8) {
            i16 = i2;
        } else {
            i16 = 0;
            obj = null;
        }
        if (z9) {
            if (isConnected) {
            }
            solverVariable3 = createObjectVariable5;
            linearSystem2.addEquality(createObjectVariable2, createObjectVariable4, constraintAnchor.getMargin(), 7);
            if (obj != null) {
                if (z5) {
                    linearSystem2.addEquality(createObjectVariable3, createObjectVariable2, 0, 3);
                    if (i14 > 0) {
                        linearSystem2.addGreaterThan(createObjectVariable3, createObjectVariable2, i14, 7);
                    }
                    if (i15 < Integer.MAX_VALUE) {
                        linearSystem2.addLowerThan(createObjectVariable3, createObjectVariable2, i15, 7);
                    }
                } else {
                    linearSystem2.addEquality(createObjectVariable3, createObjectVariable2, i16, 7);
                }
                i14 = i22;
                solverVariable4 = createObjectVariable4;
                solverVariable5 = createObjectVariable3;
                i9 = i20;
                solverVariable6 = solverVariable3;
                z10 = z4;
            } else {
                i15 = i20;
                if (i15 == 2) {
                }
                if (i17 == -2) {
                    i17 = i16;
                }
                if (i18 != -2) {
                }
                i16 = 0;
                if (i17 > 0) {
                    linearSystem2.addGreaterThan(createObjectVariable3, createObjectVariable2, i17, 7);
                    i16 = Math.max(i16, i17);
                }
                if (i10 <= 0) {
                    if (z2) {
                    }
                    if (obj2 == null) {
                        i18 = 7;
                        linearSystem2.addLowerThan(createObjectVariable3, createObjectVariable2, i10, 7);
                    } else {
                        i18 = 7;
                    }
                    i16 = Math.min(i16, i10);
                } else {
                    i18 = 7;
                }
                if (i22 != 1) {
                    if (!z2) {
                        linearSystem2.addEquality(createObjectVariable3, createObjectVariable2, i16, i18);
                    } else if (z7) {
                        linearSystem2.addEquality(createObjectVariable3, createObjectVariable2, i16, 5);
                        linearSystem2.addLowerThan(createObjectVariable3, createObjectVariable2, i16, i18);
                    } else {
                        linearSystem2.addEquality(createObjectVariable3, createObjectVariable2, i16, 5);
                        linearSystem2.addLowerThan(createObjectVariable3, createObjectVariable2, i16, i18);
                    }
                    z10 = z4;
                    i9 = i15;
                    i14 = i22;
                    i18 = i10;
                    solverVariable4 = createObjectVariable4;
                    solverVariable5 = createObjectVariable3;
                    solverVariable6 = solverVariable3;
                } else {
                    if (i22 != 2) {
                        if (constraintAnchor.getType() != Type.TOP) {
                            if (constraintAnchor.getType() != Type.BOTTOM) {
                                createObjectVariable = linearSystem2.createObjectVariable(constraintWidget4.mParent.getAnchor(Type.LEFT));
                                solverVariable4 = linearSystem2.createObjectVariable(constraintWidget4.mParent.getAnchor(Type.RIGHT));
                                solverVariable5 = createObjectVariable;
                                i20 = i17;
                                i9 = i15;
                                i14 = i22;
                                solverVariable6 = solverVariable3;
                                i11 = i10;
                                createObjectVariable5 = solverVariable4;
                                solverVariable4 = createObjectVariable4;
                                createObjectVariable4 = solverVariable5;
                                solverVariable5 = createObjectVariable3;
                                linearSystem2.addConstraint(linearSystem.createRow().createRowDimensionRatio(createObjectVariable3, createObjectVariable2, createObjectVariable5, createObjectVariable4, f2));
                                i18 = i11;
                                obj = null;
                                i11 = i20;
                                z10 = z4;
                            }
                        }
                        solverVariable5 = linearSystem2.createObjectVariable(constraintWidget4.mParent.getAnchor(Type.TOP));
                        solverVariable4 = linearSystem2.createObjectVariable(constraintWidget4.mParent.getAnchor(Type.BOTTOM));
                        i20 = i17;
                        i9 = i15;
                        i14 = i22;
                        solverVariable6 = solverVariable3;
                        i11 = i10;
                        createObjectVariable5 = solverVariable4;
                        solverVariable4 = createObjectVariable4;
                        createObjectVariable4 = solverVariable5;
                        solverVariable5 = createObjectVariable3;
                        linearSystem2.addConstraint(linearSystem.createRow().createRowDimensionRatio(createObjectVariable3, createObjectVariable2, createObjectVariable5, createObjectVariable4, f2));
                        i18 = i11;
                        obj = null;
                        i11 = i20;
                        z10 = z4;
                    } else {
                        i9 = i15;
                        i14 = i22;
                        solverVariable4 = createObjectVariable4;
                        solverVariable5 = createObjectVariable3;
                        solverVariable6 = solverVariable3;
                        i18 = i10;
                        i11 = i17;
                        z10 = true;
                    }
                    if (!z9) {
                        createObjectVariable = solverVariable2;
                        solverVariable6 = createObjectVariable2;
                        solverVariable7 = solverVariable9;
                        i16 = 0;
                        i22 = 2;
                        i17 = i9;
                    } else if (z7) {
                        createObjectVariable = solverVariable2;
                        solverVariable6 = createObjectVariable2;
                        solverVariable7 = solverVariable9;
                        i17 = i9;
                        i16 = 0;
                        i22 = 2;
                    } else {
                        if (isConnected) {
                        }
                        if (isConnected) {
                        }
                        if (isConnected) {
                        }
                        constraintWidget = constraintAnchor.mTarget.mOwner;
                        constraintWidget2 = constraintAnchor2.mTarget.mOwner;
                        parent = getParent();
                        if (obj == null) {
                            if (i14 != 0) {
                                if (i18 == 0) {
                                }
                                obj2 = 1;
                                obj3 = null;
                                i9 = 5;
                                i19 = 5;
                                if (constraintWidget instanceof Barrier) {
                                    if (!(constraintWidget2 instanceof Barrier)) {
                                        i17 = i19;
                                        obj4 = null;
                                        i19 = i9;
                                        obj5 = obj3;
                                        i12 = 5;
                                    }
                                }
                                i19 = i9;
                                i17 = 4;
                                obj4 = null;
                                obj5 = obj3;
                                i12 = 5;
                            } else {
                                if (i14 != 1) {
                                    i17 = 4;
                                    obj2 = 1;
                                    obj4 = 1;
                                    i12 = 5;
                                    obj5 = null;
                                } else if (i14 != 3) {
                                    i17 = 4;
                                    obj2 = null;
                                    obj4 = null;
                                } else if (constraintWidget4.mResolvedDimensionRatioSide != -1) {
                                    if (z8) {
                                        i17 = 5;
                                        obj2 = 1;
                                        obj4 = 1;
                                        if (z2) {
                                        }
                                    } else {
                                        i17 = 5;
                                        obj2 = 1;
                                        obj4 = 1;
                                        i12 = 7;
                                    }
                                    obj5 = 1;
                                } else {
                                    if (z6) {
                                        i17 = i6;
                                        if (i17 != 2) {
                                            if (i17 != 1) {
                                                obj6 = null;
                                                if (obj6 != null) {
                                                    i17 = 7;
                                                    i18 = 5;
                                                } else {
                                                    i17 = 5;
                                                    i18 = 4;
                                                }
                                                i19 = i17;
                                                i17 = i18;
                                            }
                                        }
                                        obj6 = 1;
                                        if (obj6 != null) {
                                            i17 = 5;
                                            i18 = 4;
                                        } else {
                                            i17 = 7;
                                            i18 = 5;
                                        }
                                        i19 = i17;
                                        i17 = i18;
                                    } else {
                                        if (i18 <= 0) {
                                            i17 = 5;
                                        } else {
                                            if (i18 == 0) {
                                            }
                                            i17 = 4;
                                        }
                                        obj2 = 1;
                                        obj4 = 1;
                                        i12 = 5;
                                        obj5 = 1;
                                        i19 = 5;
                                    }
                                    obj2 = 1;
                                    obj4 = 1;
                                    i12 = 5;
                                    obj5 = 1;
                                }
                                i19 = 7;
                            }
                            if (obj4 == null) {
                            }
                            obj7 = obj4;
                            obj8 = 1;
                            if (obj2 == null) {
                                z = solverVariable4;
                                i13 = i17;
                                z4 = solverVariable6;
                                dimensionBehaviour = i14;
                                constraintWidget3 = parent;
                                constraintWidget4 = constraintWidget2;
                                solverVariable9 = createObjectVariable2;
                                linearSystem.addCentering(createObjectVariable2, z, constraintAnchor.getMargin(), f, z4, solverVariable5, constraintAnchor2.getMargin(), i12);
                            } else {
                                z4 = solverVariable6;
                                z = solverVariable4;
                                i13 = i17;
                                constraintWidget4 = constraintWidget2;
                                solverVariable9 = createObjectVariable2;
                                dimensionBehaviour = i14;
                                constraintWidget3 = parent;
                            }
                            i15 = 6;
                            solverVariable4 = z;
                            solverVariable8 = z4;
                            if (obj7 == null) {
                                if (z2) {
                                }
                                linearSystem2.addGreaterThan(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i18);
                                linearSystem2.addLowerThan(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i18);
                            } else {
                                i18 = i19;
                            }
                            if (obj8 != null) {
                                if (constraintWidget != constraintWidget3) {
                                    if (constraintWidget4 != constraintWidget3) {
                                        i15 = i13;
                                    }
                                }
                                i15 = 5;
                                i15 = 5;
                                if (z8) {
                                    i15 = 5;
                                }
                                i13 = Math.max(i15, i13);
                                if (z2) {
                                    i13 = Math.min(i18, i13);
                                }
                                linearSystem2.addEquality(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i13);
                                linearSystem2.addEquality(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i13);
                            }
                            if (z2) {
                                solverVariable7 = solverVariable;
                                solverVariable6 = solverVariable9;
                                if (solverVariable7 != solverVariable4) {
                                }
                                if (solverVariable4 != solverVariable7) {
                                    linearSystem2.addGreaterThan(solverVariable6, solverVariable7, i22, 5);
                                }
                            } else {
                                solverVariable6 = solverVariable9;
                            }
                            i22 = dimensionBehaviour;
                            if (obj == null) {
                            }
                            i16 = 0;
                            linearSystem2.addGreaterThan(solverVariable5, solverVariable6, 0, 5);
                            if (constraintAnchor2.mTarget == null) {
                                createObjectVariable = solverVariable2;
                                i16 = constraintAnchor2.getMargin();
                            } else {
                                createObjectVariable = solverVariable2;
                            }
                            if (solverVariable8 != createObjectVariable) {
                                linearSystem2.addGreaterThan(createObjectVariable, solverVariable5, i16, 5);
                            }
                            return;
                        }
                        i17 = 4;
                        obj2 = 1;
                        obj4 = 1;
                        i12 = 5;
                        obj5 = null;
                        i19 = 5;
                        if (obj4 == null) {
                        }
                        obj7 = obj4;
                        obj8 = 1;
                        if (obj2 == null) {
                            z4 = solverVariable6;
                            z = solverVariable4;
                            i13 = i17;
                            constraintWidget4 = constraintWidget2;
                            solverVariable9 = createObjectVariable2;
                            dimensionBehaviour = i14;
                            constraintWidget3 = parent;
                        } else {
                            z = solverVariable4;
                            i13 = i17;
                            z4 = solverVariable6;
                            dimensionBehaviour = i14;
                            constraintWidget3 = parent;
                            constraintWidget4 = constraintWidget2;
                            solverVariable9 = createObjectVariable2;
                            linearSystem.addCentering(createObjectVariable2, z, constraintAnchor.getMargin(), f, z4, solverVariable5, constraintAnchor2.getMargin(), i12);
                        }
                        i15 = 6;
                        solverVariable4 = z;
                        solverVariable8 = z4;
                        if (obj7 == null) {
                            i18 = i19;
                        } else {
                            if (z2) {
                            }
                            linearSystem2.addGreaterThan(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i18);
                            linearSystem2.addLowerThan(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i18);
                        }
                        if (obj8 != null) {
                            if (constraintWidget != constraintWidget3) {
                                if (constraintWidget4 != constraintWidget3) {
                                    i15 = i13;
                                }
                            }
                            i15 = 5;
                            i15 = 5;
                            if (z8) {
                                i15 = 5;
                            }
                            i13 = Math.max(i15, i13);
                            if (z2) {
                                i13 = Math.min(i18, i13);
                            }
                            linearSystem2.addEquality(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i13);
                            linearSystem2.addEquality(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i13);
                        }
                        if (z2) {
                            solverVariable6 = solverVariable9;
                        } else {
                            solverVariable7 = solverVariable;
                            solverVariable6 = solverVariable9;
                            if (solverVariable7 != solverVariable4) {
                            }
                            if (solverVariable4 != solverVariable7) {
                                linearSystem2.addGreaterThan(solverVariable6, solverVariable7, i22, 5);
                            }
                        }
                        i22 = dimensionBehaviour;
                        if (obj == null) {
                        }
                        i16 = 0;
                        linearSystem2.addGreaterThan(solverVariable5, solverVariable6, 0, 5);
                        if (constraintAnchor2.mTarget == null) {
                            createObjectVariable = solverVariable2;
                        } else {
                            createObjectVariable = solverVariable2;
                            i16 = constraintAnchor2.getMargin();
                        }
                        if (solverVariable8 != createObjectVariable) {
                            linearSystem2.addGreaterThan(createObjectVariable, solverVariable5, i16, 5);
                        }
                        return;
                    }
                    if (i17 >= i22) {
                    }
                    constraintWidget4 = this;
                }
            }
            i11 = i17;
            if (!z9) {
                createObjectVariable = solverVariable2;
                solverVariable6 = createObjectVariable2;
                solverVariable7 = solverVariable9;
                i16 = 0;
                i22 = 2;
                i17 = i9;
            } else if (z7) {
                if (isConnected) {
                }
                if (isConnected) {
                }
                if (isConnected) {
                }
                constraintWidget = constraintAnchor.mTarget.mOwner;
                constraintWidget2 = constraintAnchor2.mTarget.mOwner;
                parent = getParent();
                if (obj == null) {
                    i17 = 4;
                    obj2 = 1;
                    obj4 = 1;
                } else {
                    if (i14 != 0) {
                        if (i14 != 1) {
                            i17 = 4;
                            obj2 = 1;
                            obj4 = 1;
                            i12 = 5;
                            obj5 = null;
                        } else if (i14 != 3) {
                            i17 = 4;
                            obj2 = null;
                            obj4 = null;
                        } else if (constraintWidget4.mResolvedDimensionRatioSide != -1) {
                            if (z6) {
                                if (i18 <= 0) {
                                    if (i18 == 0) {
                                    }
                                    i17 = 4;
                                } else {
                                    i17 = 5;
                                }
                                obj2 = 1;
                                obj4 = 1;
                                i12 = 5;
                                obj5 = 1;
                                i19 = 5;
                            } else {
                                i17 = i6;
                                if (i17 != 2) {
                                    if (i17 != 1) {
                                        obj6 = null;
                                        if (obj6 != null) {
                                            i17 = 7;
                                            i18 = 5;
                                        } else {
                                            i17 = 5;
                                            i18 = 4;
                                        }
                                        i19 = i17;
                                        i17 = i18;
                                    }
                                }
                                obj6 = 1;
                                if (obj6 != null) {
                                    i17 = 5;
                                    i18 = 4;
                                } else {
                                    i17 = 7;
                                    i18 = 5;
                                }
                                i19 = i17;
                                i17 = i18;
                            }
                            obj2 = 1;
                            obj4 = 1;
                            i12 = 5;
                            obj5 = 1;
                        } else {
                            if (z8) {
                                i17 = 5;
                                obj2 = 1;
                                obj4 = 1;
                                i12 = 7;
                            } else {
                                i17 = 5;
                                obj2 = 1;
                                obj4 = 1;
                                if (z2) {
                                }
                            }
                            obj5 = 1;
                        }
                        i19 = 7;
                    } else {
                        if (i18 == 0) {
                        }
                        obj2 = 1;
                        obj3 = null;
                        i9 = 5;
                        i19 = 5;
                        if (constraintWidget instanceof Barrier) {
                            if (!(constraintWidget2 instanceof Barrier)) {
                                i17 = i19;
                                obj4 = null;
                                i19 = i9;
                                obj5 = obj3;
                                i12 = 5;
                            }
                        }
                        i19 = i9;
                        i17 = 4;
                        obj4 = null;
                        obj5 = obj3;
                        i12 = 5;
                    }
                    if (obj4 == null) {
                    }
                    obj7 = obj4;
                    obj8 = 1;
                    if (obj2 == null) {
                        z = solverVariable4;
                        i13 = i17;
                        z4 = solverVariable6;
                        dimensionBehaviour = i14;
                        constraintWidget3 = parent;
                        constraintWidget4 = constraintWidget2;
                        solverVariable9 = createObjectVariable2;
                        linearSystem.addCentering(createObjectVariable2, z, constraintAnchor.getMargin(), f, z4, solverVariable5, constraintAnchor2.getMargin(), i12);
                    } else {
                        z4 = solverVariable6;
                        z = solverVariable4;
                        i13 = i17;
                        constraintWidget4 = constraintWidget2;
                        solverVariable9 = createObjectVariable2;
                        dimensionBehaviour = i14;
                        constraintWidget3 = parent;
                    }
                    i15 = 6;
                    solverVariable4 = z;
                    solverVariable8 = z4;
                    if (obj7 == null) {
                        if (z2) {
                        }
                        linearSystem2.addGreaterThan(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i18);
                        linearSystem2.addLowerThan(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i18);
                    } else {
                        i18 = i19;
                    }
                    if (obj8 != null) {
                        if (constraintWidget != constraintWidget3) {
                            if (constraintWidget4 != constraintWidget3) {
                                i15 = i13;
                            }
                        }
                        i15 = 5;
                        i15 = 5;
                        if (z8) {
                            i15 = 5;
                        }
                        i13 = Math.max(i15, i13);
                        if (z2) {
                            i13 = Math.min(i18, i13);
                        }
                        linearSystem2.addEquality(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i13);
                        linearSystem2.addEquality(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i13);
                    }
                    if (z2) {
                        solverVariable7 = solverVariable;
                        solverVariable6 = solverVariable9;
                        if (solverVariable7 != solverVariable4) {
                        }
                        if (solverVariable4 != solverVariable7) {
                            linearSystem2.addGreaterThan(solverVariable6, solverVariable7, i22, 5);
                        }
                    } else {
                        solverVariable6 = solverVariable9;
                    }
                    i22 = dimensionBehaviour;
                    if (obj == null) {
                    }
                    i16 = 0;
                    linearSystem2.addGreaterThan(solverVariable5, solverVariable6, 0, 5);
                    if (constraintAnchor2.mTarget == null) {
                        createObjectVariable = solverVariable2;
                        i16 = constraintAnchor2.getMargin();
                    } else {
                        createObjectVariable = solverVariable2;
                    }
                    if (solverVariable8 != createObjectVariable) {
                        linearSystem2.addGreaterThan(createObjectVariable, solverVariable5, i16, 5);
                    }
                    return;
                }
                i12 = 5;
                obj5 = null;
                i19 = 5;
                if (obj4 == null) {
                }
                obj7 = obj4;
                obj8 = 1;
                if (obj2 == null) {
                    z4 = solverVariable6;
                    z = solverVariable4;
                    i13 = i17;
                    constraintWidget4 = constraintWidget2;
                    solverVariable9 = createObjectVariable2;
                    dimensionBehaviour = i14;
                    constraintWidget3 = parent;
                } else {
                    z = solverVariable4;
                    i13 = i17;
                    z4 = solverVariable6;
                    dimensionBehaviour = i14;
                    constraintWidget3 = parent;
                    constraintWidget4 = constraintWidget2;
                    solverVariable9 = createObjectVariable2;
                    linearSystem.addCentering(createObjectVariable2, z, constraintAnchor.getMargin(), f, z4, solverVariable5, constraintAnchor2.getMargin(), i12);
                }
                i15 = 6;
                solverVariable4 = z;
                solverVariable8 = z4;
                if (obj7 == null) {
                    i18 = i19;
                } else {
                    if (z2) {
                    }
                    linearSystem2.addGreaterThan(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i18);
                    linearSystem2.addLowerThan(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i18);
                }
                if (obj8 != null) {
                    if (constraintWidget != constraintWidget3) {
                        if (constraintWidget4 != constraintWidget3) {
                            i15 = i13;
                        }
                    }
                    i15 = 5;
                    i15 = 5;
                    if (z8) {
                        i15 = 5;
                    }
                    i13 = Math.max(i15, i13);
                    if (z2) {
                        i13 = Math.min(i18, i13);
                    }
                    linearSystem2.addEquality(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i13);
                    linearSystem2.addEquality(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i13);
                }
                if (z2) {
                    solverVariable6 = solverVariable9;
                } else {
                    solverVariable7 = solverVariable;
                    solverVariable6 = solverVariable9;
                    if (solverVariable7 != solverVariable4) {
                    }
                    if (solverVariable4 != solverVariable7) {
                        linearSystem2.addGreaterThan(solverVariable6, solverVariable7, i22, 5);
                    }
                }
                i22 = dimensionBehaviour;
                if (obj == null) {
                }
                i16 = 0;
                linearSystem2.addGreaterThan(solverVariable5, solverVariable6, 0, 5);
                if (constraintAnchor2.mTarget == null) {
                    createObjectVariable = solverVariable2;
                } else {
                    createObjectVariable = solverVariable2;
                    i16 = constraintAnchor2.getMargin();
                }
                if (solverVariable8 != createObjectVariable) {
                    linearSystem2.addGreaterThan(createObjectVariable, solverVariable5, i16, 5);
                }
                return;
            } else {
                createObjectVariable = solverVariable2;
                solverVariable6 = createObjectVariable2;
                solverVariable7 = solverVariable9;
                i17 = i9;
                i16 = 0;
                i22 = 2;
            }
            if (i17 >= i22) {
            }
            constraintWidget4 = this;
        }
        solverVariable3 = createObjectVariable5;
        if (obj != null) {
            i15 = i20;
            if (i15 == 2) {
            }
            if (i17 == -2) {
                i17 = i16;
            }
            if (i18 != -2) {
            }
            i16 = 0;
            if (i17 > 0) {
                linearSystem2.addGreaterThan(createObjectVariable3, createObjectVariable2, i17, 7);
                i16 = Math.max(i16, i17);
            }
            if (i10 <= 0) {
                i18 = 7;
            } else {
                if (z2) {
                }
                if (obj2 == null) {
                    i18 = 7;
                } else {
                    i18 = 7;
                    linearSystem2.addLowerThan(createObjectVariable3, createObjectVariable2, i10, 7);
                }
                i16 = Math.min(i16, i10);
            }
            if (i22 != 1) {
                if (i22 != 2) {
                    i9 = i15;
                    i14 = i22;
                    solverVariable4 = createObjectVariable4;
                    solverVariable5 = createObjectVariable3;
                    solverVariable6 = solverVariable3;
                    i18 = i10;
                    i11 = i17;
                    z10 = true;
                } else {
                    if (constraintAnchor.getType() != Type.TOP) {
                        if (constraintAnchor.getType() != Type.BOTTOM) {
                            createObjectVariable = linearSystem2.createObjectVariable(constraintWidget4.mParent.getAnchor(Type.LEFT));
                            solverVariable4 = linearSystem2.createObjectVariable(constraintWidget4.mParent.getAnchor(Type.RIGHT));
                            solverVariable5 = createObjectVariable;
                            i20 = i17;
                            i9 = i15;
                            i14 = i22;
                            solverVariable6 = solverVariable3;
                            i11 = i10;
                            createObjectVariable5 = solverVariable4;
                            solverVariable4 = createObjectVariable4;
                            createObjectVariable4 = solverVariable5;
                            solverVariable5 = createObjectVariable3;
                            linearSystem2.addConstraint(linearSystem.createRow().createRowDimensionRatio(createObjectVariable3, createObjectVariable2, createObjectVariable5, createObjectVariable4, f2));
                            i18 = i11;
                            obj = null;
                            i11 = i20;
                            z10 = z4;
                        }
                    }
                    solverVariable5 = linearSystem2.createObjectVariable(constraintWidget4.mParent.getAnchor(Type.TOP));
                    solverVariable4 = linearSystem2.createObjectVariable(constraintWidget4.mParent.getAnchor(Type.BOTTOM));
                    i20 = i17;
                    i9 = i15;
                    i14 = i22;
                    solverVariable6 = solverVariable3;
                    i11 = i10;
                    createObjectVariable5 = solverVariable4;
                    solverVariable4 = createObjectVariable4;
                    createObjectVariable4 = solverVariable5;
                    solverVariable5 = createObjectVariable3;
                    linearSystem2.addConstraint(linearSystem.createRow().createRowDimensionRatio(createObjectVariable3, createObjectVariable2, createObjectVariable5, createObjectVariable4, f2));
                    i18 = i11;
                    obj = null;
                    i11 = i20;
                    z10 = z4;
                }
                if (!z9) {
                    createObjectVariable = solverVariable2;
                    solverVariable6 = createObjectVariable2;
                    solverVariable7 = solverVariable9;
                    i16 = 0;
                    i22 = 2;
                    i17 = i9;
                } else if (z7) {
                    createObjectVariable = solverVariable2;
                    solverVariable6 = createObjectVariable2;
                    solverVariable7 = solverVariable9;
                    i17 = i9;
                    i16 = 0;
                    i22 = 2;
                } else {
                    if (isConnected) {
                    }
                    if (isConnected) {
                    }
                    if (isConnected) {
                    }
                    constraintWidget = constraintAnchor.mTarget.mOwner;
                    constraintWidget2 = constraintAnchor2.mTarget.mOwner;
                    parent = getParent();
                    if (obj == null) {
                        if (i14 != 0) {
                            if (i18 == 0) {
                            }
                            obj2 = 1;
                            obj3 = null;
                            i9 = 5;
                            i19 = 5;
                            if (constraintWidget instanceof Barrier) {
                                if (!(constraintWidget2 instanceof Barrier)) {
                                    i17 = i19;
                                    obj4 = null;
                                    i19 = i9;
                                    obj5 = obj3;
                                    i12 = 5;
                                }
                            }
                            i19 = i9;
                            i17 = 4;
                            obj4 = null;
                            obj5 = obj3;
                            i12 = 5;
                        } else {
                            if (i14 != 1) {
                                i17 = 4;
                                obj2 = 1;
                                obj4 = 1;
                                i12 = 5;
                                obj5 = null;
                            } else if (i14 != 3) {
                                i17 = 4;
                                obj2 = null;
                                obj4 = null;
                            } else if (constraintWidget4.mResolvedDimensionRatioSide != -1) {
                                if (z8) {
                                    i17 = 5;
                                    obj2 = 1;
                                    obj4 = 1;
                                    if (z2) {
                                    }
                                } else {
                                    i17 = 5;
                                    obj2 = 1;
                                    obj4 = 1;
                                    i12 = 7;
                                }
                                obj5 = 1;
                            } else {
                                if (z6) {
                                    i17 = i6;
                                    if (i17 != 2) {
                                        if (i17 != 1) {
                                            obj6 = null;
                                            if (obj6 != null) {
                                                i17 = 7;
                                                i18 = 5;
                                            } else {
                                                i17 = 5;
                                                i18 = 4;
                                            }
                                            i19 = i17;
                                            i17 = i18;
                                        }
                                    }
                                    obj6 = 1;
                                    if (obj6 != null) {
                                        i17 = 5;
                                        i18 = 4;
                                    } else {
                                        i17 = 7;
                                        i18 = 5;
                                    }
                                    i19 = i17;
                                    i17 = i18;
                                } else {
                                    if (i18 <= 0) {
                                        i17 = 5;
                                    } else {
                                        if (i18 == 0) {
                                        }
                                        i17 = 4;
                                    }
                                    obj2 = 1;
                                    obj4 = 1;
                                    i12 = 5;
                                    obj5 = 1;
                                    i19 = 5;
                                }
                                obj2 = 1;
                                obj4 = 1;
                                i12 = 5;
                                obj5 = 1;
                            }
                            i19 = 7;
                        }
                        if (obj4 == null) {
                        }
                        obj7 = obj4;
                        obj8 = 1;
                        if (obj2 == null) {
                            z = solverVariable4;
                            i13 = i17;
                            z4 = solverVariable6;
                            dimensionBehaviour = i14;
                            constraintWidget3 = parent;
                            constraintWidget4 = constraintWidget2;
                            solverVariable9 = createObjectVariable2;
                            linearSystem.addCentering(createObjectVariable2, z, constraintAnchor.getMargin(), f, z4, solverVariable5, constraintAnchor2.getMargin(), i12);
                        } else {
                            z4 = solverVariable6;
                            z = solverVariable4;
                            i13 = i17;
                            constraintWidget4 = constraintWidget2;
                            solverVariable9 = createObjectVariable2;
                            dimensionBehaviour = i14;
                            constraintWidget3 = parent;
                        }
                        i15 = 6;
                        solverVariable4 = z;
                        solverVariable8 = z4;
                        if (obj7 == null) {
                            if (z2) {
                            }
                            linearSystem2.addGreaterThan(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i18);
                            linearSystem2.addLowerThan(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i18);
                        } else {
                            i18 = i19;
                        }
                        if (obj8 != null) {
                            if (constraintWidget != constraintWidget3) {
                                if (constraintWidget4 != constraintWidget3) {
                                    i15 = i13;
                                }
                            }
                            i15 = 5;
                            i15 = 5;
                            if (z8) {
                                i15 = 5;
                            }
                            i13 = Math.max(i15, i13);
                            if (z2) {
                                i13 = Math.min(i18, i13);
                            }
                            linearSystem2.addEquality(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i13);
                            linearSystem2.addEquality(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i13);
                        }
                        if (z2) {
                            solverVariable7 = solverVariable;
                            solverVariable6 = solverVariable9;
                            if (solverVariable7 != solverVariable4) {
                            }
                            if (solverVariable4 != solverVariable7) {
                                linearSystem2.addGreaterThan(solverVariable6, solverVariable7, i22, 5);
                            }
                        } else {
                            solverVariable6 = solverVariable9;
                        }
                        i22 = dimensionBehaviour;
                        if (obj == null) {
                        }
                        i16 = 0;
                        linearSystem2.addGreaterThan(solverVariable5, solverVariable6, 0, 5);
                        if (constraintAnchor2.mTarget == null) {
                            createObjectVariable = solverVariable2;
                            i16 = constraintAnchor2.getMargin();
                        } else {
                            createObjectVariable = solverVariable2;
                        }
                        if (solverVariable8 != createObjectVariable) {
                            linearSystem2.addGreaterThan(createObjectVariable, solverVariable5, i16, 5);
                        }
                        return;
                    }
                    i17 = 4;
                    obj2 = 1;
                    obj4 = 1;
                    i12 = 5;
                    obj5 = null;
                    i19 = 5;
                    if (obj4 == null) {
                    }
                    obj7 = obj4;
                    obj8 = 1;
                    if (obj2 == null) {
                        z4 = solverVariable6;
                        z = solverVariable4;
                        i13 = i17;
                        constraintWidget4 = constraintWidget2;
                        solverVariable9 = createObjectVariable2;
                        dimensionBehaviour = i14;
                        constraintWidget3 = parent;
                    } else {
                        z = solverVariable4;
                        i13 = i17;
                        z4 = solverVariable6;
                        dimensionBehaviour = i14;
                        constraintWidget3 = parent;
                        constraintWidget4 = constraintWidget2;
                        solverVariable9 = createObjectVariable2;
                        linearSystem.addCentering(createObjectVariable2, z, constraintAnchor.getMargin(), f, z4, solverVariable5, constraintAnchor2.getMargin(), i12);
                    }
                    i15 = 6;
                    solverVariable4 = z;
                    solverVariable8 = z4;
                    if (obj7 == null) {
                        i18 = i19;
                    } else {
                        if (z2) {
                        }
                        linearSystem2.addGreaterThan(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i18);
                        linearSystem2.addLowerThan(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i18);
                    }
                    if (obj8 != null) {
                        if (constraintWidget != constraintWidget3) {
                            if (constraintWidget4 != constraintWidget3) {
                                i15 = i13;
                            }
                        }
                        i15 = 5;
                        i15 = 5;
                        if (z8) {
                            i15 = 5;
                        }
                        i13 = Math.max(i15, i13);
                        if (z2) {
                            i13 = Math.min(i18, i13);
                        }
                        linearSystem2.addEquality(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i13);
                        linearSystem2.addEquality(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i13);
                    }
                    if (z2) {
                        solverVariable6 = solverVariable9;
                    } else {
                        solverVariable7 = solverVariable;
                        solverVariable6 = solverVariable9;
                        if (solverVariable7 != solverVariable4) {
                        }
                        if (solverVariable4 != solverVariable7) {
                            linearSystem2.addGreaterThan(solverVariable6, solverVariable7, i22, 5);
                        }
                    }
                    i22 = dimensionBehaviour;
                    if (obj == null) {
                    }
                    i16 = 0;
                    linearSystem2.addGreaterThan(solverVariable5, solverVariable6, 0, 5);
                    if (constraintAnchor2.mTarget == null) {
                        createObjectVariable = solverVariable2;
                    } else {
                        createObjectVariable = solverVariable2;
                        i16 = constraintAnchor2.getMargin();
                    }
                    if (solverVariable8 != createObjectVariable) {
                        linearSystem2.addGreaterThan(createObjectVariable, solverVariable5, i16, 5);
                    }
                    return;
                }
                if (i17 >= i22) {
                }
                constraintWidget4 = this;
            }
            if (!z2) {
                linearSystem2.addEquality(createObjectVariable3, createObjectVariable2, i16, i18);
            } else if (z7) {
                linearSystem2.addEquality(createObjectVariable3, createObjectVariable2, i16, 5);
                linearSystem2.addLowerThan(createObjectVariable3, createObjectVariable2, i16, i18);
            } else {
                linearSystem2.addEquality(createObjectVariable3, createObjectVariable2, i16, 5);
                linearSystem2.addLowerThan(createObjectVariable3, createObjectVariable2, i16, i18);
            }
            z10 = z4;
            i9 = i15;
            i14 = i22;
            i18 = i10;
            solverVariable4 = createObjectVariable4;
            solverVariable5 = createObjectVariable3;
            solverVariable6 = solverVariable3;
        } else {
            if (z5) {
                linearSystem2.addEquality(createObjectVariable3, createObjectVariable2, i16, 7);
            } else {
                linearSystem2.addEquality(createObjectVariable3, createObjectVariable2, 0, 3);
                if (i14 > 0) {
                    linearSystem2.addGreaterThan(createObjectVariable3, createObjectVariable2, i14, 7);
                }
                if (i15 < Integer.MAX_VALUE) {
                    linearSystem2.addLowerThan(createObjectVariable3, createObjectVariable2, i15, 7);
                }
            }
            i14 = i22;
            solverVariable4 = createObjectVariable4;
            solverVariable5 = createObjectVariable3;
            i9 = i20;
            solverVariable6 = solverVariable3;
            z10 = z4;
        }
        i11 = i17;
        if (!z9) {
            createObjectVariable = solverVariable2;
            solverVariable6 = createObjectVariable2;
            solverVariable7 = solverVariable9;
            i16 = 0;
            i22 = 2;
            i17 = i9;
        } else if (z7) {
            if (isConnected) {
            }
            if (isConnected) {
            }
            if (isConnected) {
            }
            constraintWidget = constraintAnchor.mTarget.mOwner;
            constraintWidget2 = constraintAnchor2.mTarget.mOwner;
            parent = getParent();
            if (obj == null) {
                i17 = 4;
                obj2 = 1;
                obj4 = 1;
            } else {
                if (i14 != 0) {
                    if (i14 != 1) {
                        i17 = 4;
                        obj2 = 1;
                        obj4 = 1;
                        i12 = 5;
                        obj5 = null;
                    } else if (i14 != 3) {
                        i17 = 4;
                        obj2 = null;
                        obj4 = null;
                    } else if (constraintWidget4.mResolvedDimensionRatioSide != -1) {
                        if (z6) {
                            if (i18 <= 0) {
                                if (i18 == 0) {
                                }
                                i17 = 4;
                            } else {
                                i17 = 5;
                            }
                            obj2 = 1;
                            obj4 = 1;
                            i12 = 5;
                            obj5 = 1;
                            i19 = 5;
                        } else {
                            i17 = i6;
                            if (i17 != 2) {
                                if (i17 != 1) {
                                    obj6 = null;
                                    if (obj6 != null) {
                                        i17 = 7;
                                        i18 = 5;
                                    } else {
                                        i17 = 5;
                                        i18 = 4;
                                    }
                                    i19 = i17;
                                    i17 = i18;
                                }
                            }
                            obj6 = 1;
                            if (obj6 != null) {
                                i17 = 5;
                                i18 = 4;
                            } else {
                                i17 = 7;
                                i18 = 5;
                            }
                            i19 = i17;
                            i17 = i18;
                        }
                        obj2 = 1;
                        obj4 = 1;
                        i12 = 5;
                        obj5 = 1;
                    } else {
                        if (z8) {
                            i17 = 5;
                            obj2 = 1;
                            obj4 = 1;
                            i12 = 7;
                        } else {
                            i17 = 5;
                            obj2 = 1;
                            obj4 = 1;
                            if (z2) {
                            }
                        }
                        obj5 = 1;
                    }
                    i19 = 7;
                } else {
                    if (i18 == 0) {
                    }
                    obj2 = 1;
                    obj3 = null;
                    i9 = 5;
                    i19 = 5;
                    if (constraintWidget instanceof Barrier) {
                        if (!(constraintWidget2 instanceof Barrier)) {
                            i17 = i19;
                            obj4 = null;
                            i19 = i9;
                            obj5 = obj3;
                            i12 = 5;
                        }
                    }
                    i19 = i9;
                    i17 = 4;
                    obj4 = null;
                    obj5 = obj3;
                    i12 = 5;
                }
                if (obj4 == null) {
                }
                obj7 = obj4;
                obj8 = 1;
                if (obj2 == null) {
                    z = solverVariable4;
                    i13 = i17;
                    z4 = solverVariable6;
                    dimensionBehaviour = i14;
                    constraintWidget3 = parent;
                    constraintWidget4 = constraintWidget2;
                    solverVariable9 = createObjectVariable2;
                    linearSystem.addCentering(createObjectVariable2, z, constraintAnchor.getMargin(), f, z4, solverVariable5, constraintAnchor2.getMargin(), i12);
                } else {
                    z4 = solverVariable6;
                    z = solverVariable4;
                    i13 = i17;
                    constraintWidget4 = constraintWidget2;
                    solverVariable9 = createObjectVariable2;
                    dimensionBehaviour = i14;
                    constraintWidget3 = parent;
                }
                i15 = 6;
                solverVariable4 = z;
                solverVariable8 = z4;
                if (obj7 == null) {
                    if (z2) {
                    }
                    linearSystem2.addGreaterThan(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i18);
                    linearSystem2.addLowerThan(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i18);
                } else {
                    i18 = i19;
                }
                if (obj8 != null) {
                    if (constraintWidget != constraintWidget3) {
                        if (constraintWidget4 != constraintWidget3) {
                            i15 = i13;
                        }
                    }
                    i15 = 5;
                    i15 = 5;
                    if (z8) {
                        i15 = 5;
                    }
                    i13 = Math.max(i15, i13);
                    if (z2) {
                        i13 = Math.min(i18, i13);
                    }
                    linearSystem2.addEquality(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i13);
                    linearSystem2.addEquality(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i13);
                }
                if (z2) {
                    solverVariable7 = solverVariable;
                    solverVariable6 = solverVariable9;
                    if (solverVariable7 != solverVariable4) {
                    }
                    if (solverVariable4 != solverVariable7) {
                        linearSystem2.addGreaterThan(solverVariable6, solverVariable7, i22, 5);
                    }
                } else {
                    solverVariable6 = solverVariable9;
                }
                i22 = dimensionBehaviour;
                if (obj == null) {
                }
                i16 = 0;
                linearSystem2.addGreaterThan(solverVariable5, solverVariable6, 0, 5);
                if (constraintAnchor2.mTarget == null) {
                    createObjectVariable = solverVariable2;
                    i16 = constraintAnchor2.getMargin();
                } else {
                    createObjectVariable = solverVariable2;
                }
                if (solverVariable8 != createObjectVariable) {
                    linearSystem2.addGreaterThan(createObjectVariable, solverVariable5, i16, 5);
                }
                return;
            }
            i12 = 5;
            obj5 = null;
            i19 = 5;
            if (obj4 == null) {
            }
            obj7 = obj4;
            obj8 = 1;
            if (obj2 == null) {
                z4 = solverVariable6;
                z = solverVariable4;
                i13 = i17;
                constraintWidget4 = constraintWidget2;
                solverVariable9 = createObjectVariable2;
                dimensionBehaviour = i14;
                constraintWidget3 = parent;
            } else {
                z = solverVariable4;
                i13 = i17;
                z4 = solverVariable6;
                dimensionBehaviour = i14;
                constraintWidget3 = parent;
                constraintWidget4 = constraintWidget2;
                solverVariable9 = createObjectVariable2;
                linearSystem.addCentering(createObjectVariable2, z, constraintAnchor.getMargin(), f, z4, solverVariable5, constraintAnchor2.getMargin(), i12);
            }
            i15 = 6;
            solverVariable4 = z;
            solverVariable8 = z4;
            if (obj7 == null) {
                i18 = i19;
            } else {
                if (z2) {
                }
                linearSystem2.addGreaterThan(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i18);
                linearSystem2.addLowerThan(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i18);
            }
            if (obj8 != null) {
                if (constraintWidget != constraintWidget3) {
                    if (constraintWidget4 != constraintWidget3) {
                        i15 = i13;
                    }
                }
                i15 = 5;
                i15 = 5;
                if (z8) {
                    i15 = 5;
                }
                i13 = Math.max(i15, i13);
                if (z2) {
                    i13 = Math.min(i18, i13);
                }
                linearSystem2.addEquality(solverVariable9, solverVariable4, constraintAnchor.getMargin(), i13);
                linearSystem2.addEquality(solverVariable5, solverVariable8, -constraintAnchor2.getMargin(), i13);
            }
            if (z2) {
                solverVariable6 = solverVariable9;
            } else {
                solverVariable7 = solverVariable;
                solverVariable6 = solverVariable9;
                if (solverVariable7 != solverVariable4) {
                }
                if (solverVariable4 != solverVariable7) {
                    linearSystem2.addGreaterThan(solverVariable6, solverVariable7, i22, 5);
                }
            }
            i22 = dimensionBehaviour;
            if (obj == null) {
            }
            i16 = 0;
            linearSystem2.addGreaterThan(solverVariable5, solverVariable6, 0, 5);
            if (constraintAnchor2.mTarget == null) {
                createObjectVariable = solverVariable2;
            } else {
                createObjectVariable = solverVariable2;
                i16 = constraintAnchor2.getMargin();
            }
            if (solverVariable8 != createObjectVariable) {
                linearSystem2.addGreaterThan(createObjectVariable, solverVariable5, i16, 5);
            }
            return;
        } else {
            createObjectVariable = solverVariable2;
            solverVariable6 = createObjectVariable2;
            solverVariable7 = solverVariable9;
            i17 = i9;
            i16 = 0;
            i22 = 2;
        }
        if (i17 >= i22) {
        }
        constraintWidget4 = this;
    }

    public void updateFromSolver(LinearSystem linearSystem) {
        DependencyNode dependencyNode;
        int objectVariableValue = linearSystem.getObjectVariableValue(this.mLeft);
        int objectVariableValue2 = linearSystem.getObjectVariableValue(this.mTop);
        int objectVariableValue3 = linearSystem.getObjectVariableValue(this.mRight);
        linearSystem = linearSystem.getObjectVariableValue(this.mBottom);
        WidgetRun widgetRun = this.horizontalRun;
        DependencyNode dependencyNode2 = widgetRun.start;
        if (dependencyNode2.resolved) {
            dependencyNode = widgetRun.end;
            if (dependencyNode.resolved) {
                objectVariableValue = dependencyNode2.value;
                objectVariableValue3 = dependencyNode.value;
            }
        }
        widgetRun = this.verticalRun;
        dependencyNode2 = widgetRun.start;
        if (dependencyNode2.resolved) {
            dependencyNode = widgetRun.end;
            if (dependencyNode.resolved) {
                objectVariableValue2 = dependencyNode2.value;
                linearSystem = dependencyNode.value;
            }
        }
        int i = linearSystem - objectVariableValue2;
        if (objectVariableValue3 - objectVariableValue < 0 || i < 0 || objectVariableValue == Integer.MIN_VALUE || objectVariableValue == Integer.MAX_VALUE || objectVariableValue2 == Integer.MIN_VALUE || objectVariableValue2 == Integer.MAX_VALUE || objectVariableValue3 == Integer.MIN_VALUE || objectVariableValue3 == Integer.MAX_VALUE || linearSystem == -2147483648 || linearSystem == 2147483647) {
            linearSystem = null;
            objectVariableValue = 0;
            objectVariableValue2 = 0;
            objectVariableValue3 = 0;
        }
        setFrame(objectVariableValue, objectVariableValue2, objectVariableValue3, linearSystem);
    }

    public void copy(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        this.mHorizontalResolution = constraintWidget.mHorizontalResolution;
        this.mVerticalResolution = constraintWidget.mVerticalResolution;
        this.mMatchConstraintDefaultWidth = constraintWidget.mMatchConstraintDefaultWidth;
        this.mMatchConstraintDefaultHeight = constraintWidget.mMatchConstraintDefaultHeight;
        int[] iArr = this.mResolvedMatchConstraintDefault;
        int[] iArr2 = constraintWidget.mResolvedMatchConstraintDefault;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        this.mMatchConstraintMinWidth = constraintWidget.mMatchConstraintMinWidth;
        this.mMatchConstraintMaxWidth = constraintWidget.mMatchConstraintMaxWidth;
        this.mMatchConstraintMinHeight = constraintWidget.mMatchConstraintMinHeight;
        this.mMatchConstraintMaxHeight = constraintWidget.mMatchConstraintMaxHeight;
        this.mMatchConstraintPercentHeight = constraintWidget.mMatchConstraintPercentHeight;
        this.mIsWidthWrapContent = constraintWidget.mIsWidthWrapContent;
        this.mIsHeightWrapContent = constraintWidget.mIsHeightWrapContent;
        this.mResolvedDimensionRatioSide = constraintWidget.mResolvedDimensionRatioSide;
        this.mResolvedDimensionRatio = constraintWidget.mResolvedDimensionRatio;
        iArr = constraintWidget.mMaxDimension;
        this.mMaxDimension = Arrays.copyOf(iArr, iArr.length);
        this.mCircleConstraintAngle = constraintWidget.mCircleConstraintAngle;
        this.hasBaseline = constraintWidget.hasBaseline;
        this.inPlaceholder = constraintWidget.inPlaceholder;
        this.mLeft.reset();
        this.mTop.reset();
        this.mRight.reset();
        this.mBottom.reset();
        this.mBaseline.reset();
        this.mCenterX.reset();
        this.mCenterY.reset();
        this.mCenter.reset();
        this.mListDimensionBehaviors = (DimensionBehaviour[]) Arrays.copyOf(this.mListDimensionBehaviors, 2);
        ConstraintWidget constraintWidget2 = null;
        this.mParent = this.mParent == null ? null : (ConstraintWidget) hashMap.get(constraintWidget.mParent);
        this.mWidth = constraintWidget.mWidth;
        this.mHeight = constraintWidget.mHeight;
        this.mDimensionRatio = constraintWidget.mDimensionRatio;
        this.mDimensionRatioSide = constraintWidget.mDimensionRatioSide;
        this.mX = constraintWidget.mX;
        this.mY = constraintWidget.mY;
        this.mRelX = constraintWidget.mRelX;
        this.mRelY = constraintWidget.mRelY;
        this.mOffsetX = constraintWidget.mOffsetX;
        this.mOffsetY = constraintWidget.mOffsetY;
        this.mBaselineDistance = constraintWidget.mBaselineDistance;
        this.mMinWidth = constraintWidget.mMinWidth;
        this.mMinHeight = constraintWidget.mMinHeight;
        this.mHorizontalBiasPercent = constraintWidget.mHorizontalBiasPercent;
        this.mVerticalBiasPercent = constraintWidget.mVerticalBiasPercent;
        this.mCompanionWidget = constraintWidget.mCompanionWidget;
        this.mContainerItemSkip = constraintWidget.mContainerItemSkip;
        this.mVisibility = constraintWidget.mVisibility;
        this.mDebugName = constraintWidget.mDebugName;
        this.mType = constraintWidget.mType;
        this.mDistToTop = constraintWidget.mDistToTop;
        this.mDistToLeft = constraintWidget.mDistToLeft;
        this.mDistToRight = constraintWidget.mDistToRight;
        this.mDistToBottom = constraintWidget.mDistToBottom;
        this.mLeftHasCentered = constraintWidget.mLeftHasCentered;
        this.mRightHasCentered = constraintWidget.mRightHasCentered;
        this.mTopHasCentered = constraintWidget.mTopHasCentered;
        this.mBottomHasCentered = constraintWidget.mBottomHasCentered;
        this.mHorizontalWrapVisited = constraintWidget.mHorizontalWrapVisited;
        this.mVerticalWrapVisited = constraintWidget.mVerticalWrapVisited;
        this.mOptimizerMeasurable = constraintWidget.mOptimizerMeasurable;
        this.mGroupsToSolver = constraintWidget.mGroupsToSolver;
        this.mHorizontalChainStyle = constraintWidget.mHorizontalChainStyle;
        this.mVerticalChainStyle = constraintWidget.mVerticalChainStyle;
        this.mHorizontalChainFixedPosition = constraintWidget.mHorizontalChainFixedPosition;
        this.mVerticalChainFixedPosition = constraintWidget.mVerticalChainFixedPosition;
        float[] fArr = this.mWeight;
        float[] fArr2 = constraintWidget.mWeight;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        ConstraintWidget[] constraintWidgetArr = this.mListNextMatchConstraintsWidget;
        ConstraintWidget[] constraintWidgetArr2 = constraintWidget.mListNextMatchConstraintsWidget;
        constraintWidgetArr[0] = constraintWidgetArr2[0];
        constraintWidgetArr[1] = constraintWidgetArr2[1];
        constraintWidgetArr = this.mNextChainWidget;
        constraintWidgetArr2 = constraintWidget.mNextChainWidget;
        constraintWidgetArr[0] = constraintWidgetArr2[0];
        constraintWidgetArr[1] = constraintWidgetArr2[1];
        ConstraintWidget constraintWidget3 = constraintWidget.mHorizontalNextWidget;
        this.mHorizontalNextWidget = constraintWidget3 == null ? null : (ConstraintWidget) hashMap.get(constraintWidget3);
        constraintWidget = constraintWidget.mVerticalNextWidget;
        if (constraintWidget != null) {
            constraintWidget2 = (ConstraintWidget) hashMap.get(constraintWidget);
        }
        this.mVerticalNextWidget = constraintWidget2;
    }

    public void updateFromRuns(boolean z, boolean z2) {
        z &= this.horizontalRun.isResolved();
        z2 &= this.verticalRun.isResolved();
        WidgetRun widgetRun = this.horizontalRun;
        int i = widgetRun.start.value;
        WidgetRun widgetRun2 = this.verticalRun;
        int i2 = widgetRun2.start.value;
        int i3 = widgetRun.end.value;
        int i4 = widgetRun2.end.value;
        int i5 = i4 - i2;
        if (i3 - i < 0 || i5 < 0 || i == Integer.MIN_VALUE || i == Integer.MAX_VALUE || i2 == Integer.MIN_VALUE || i2 == Integer.MAX_VALUE || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE) {
            i3 = 0;
            i = 0;
            i4 = 0;
            i2 = 0;
        }
        boolean z3 = i3 - i;
        boolean z4 = i4 - i2;
        if (z) {
            this.mX = i;
        }
        if (z2) {
            this.mY = i2;
        }
        if (this.mVisibility == 8) {
            this.mWidth = 0;
            this.mHeight = 0;
            return;
        }
        if (z) {
            if (this.mListDimensionBehaviors[0] == DimensionBehaviour.FIXED) {
                z = this.mWidth;
                if (z3 < z) {
                    this.mWidth = z;
                    z = this.mWidth;
                    z3 = this.mMinWidth;
                    if (z < z3) {
                        this.mWidth = z3;
                    }
                }
            }
            z = z3;
            this.mWidth = z;
            z = this.mWidth;
            z3 = this.mMinWidth;
            if (z < z3) {
                this.mWidth = z3;
            }
        }
        if (z2) {
            if (this.mListDimensionBehaviors[true] == DimensionBehaviour.FIXED) {
                z = this.mHeight;
                if (z4 < z) {
                    this.mHeight = z;
                    z = this.mHeight;
                    z2 = this.mMinHeight;
                    if (z < z2) {
                        this.mHeight = z2;
                    }
                }
            }
            z = z4;
            this.mHeight = z;
            z = this.mHeight;
            z2 = this.mMinHeight;
            if (z < z2) {
                this.mHeight = z2;
            }
        }
    }
}
