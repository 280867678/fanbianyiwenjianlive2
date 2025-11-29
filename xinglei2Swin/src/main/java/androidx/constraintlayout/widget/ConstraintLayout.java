package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewGroup;
import android.view.ViewGroup.MarginLayoutParams;
import androidx.constraintlayout.solver.Metrics;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.Guideline;
import androidx.constraintlayout.solver.widgets.VirtualLayout;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure.Measure;
import androidx.core.internal.view.SupportMenu;
import java.util.ArrayList;
import java.util.HashMap;

public class ConstraintLayout extends ViewGroup {
    private static final boolean DEBUG = false;
    private static final boolean DEBUG_DRAW_CONSTRAINTS = false;
    public static final int DESIGN_INFO_ID = 0;
    private static final String TAG = "ConstraintLayout";
    private static final boolean USE_CONSTRAINTS_HELPER = true;
    public static final String VERSION = "ConstraintLayout-2.0-beta6";
    SparseArray<View> mChildrenByIds;
    private ArrayList<ConstraintHelper> mConstraintHelpers;
    protected ConstraintLayoutStates mConstraintLayoutSpec;
    private ConstraintSet mConstraintSet;
    private int mConstraintSetId;
    private ConstraintsChangedListener mConstraintsChangedListener;
    private HashMap<String, Integer> mDesignIds;
    protected boolean mDirtyHierarchy;
    private int mLastMeasureHeight;
    int mLastMeasureHeightMode;
    int mLastMeasureHeightSize;
    private int mLastMeasureWidth;
    int mLastMeasureWidthMode;
    int mLastMeasureWidthSize;
    protected ConstraintWidgetContainer mLayoutWidget;
    private int mMaxHeight;
    private int mMaxWidth;
    Measurer mMeasurer;
    private Metrics mMetrics;
    private int mMinHeight;
    private int mMinWidth;
    private int mOnMeasureHeightMeasureSpec;
    private int mOnMeasureWidthMeasureSpec;
    private int mOptimizationLevel;
    private SparseArray<ConstraintWidget> mTempMapIdToWidget;
    private final ArrayList<ConstraintWidget> mVariableDimensionsWidgets;

    /* renamed from: androidx.constraintlayout.widget.ConstraintLayout$1 */
    static /* synthetic */ class AnonymousClass1 {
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
            r0 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintWidget$DimensionBehaviour;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.FIXED;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintWidget$DimensionBehaviour;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintWidget$DimensionBehaviour;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.MATCH_PARENT;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintWidget$DimensionBehaviour;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.1.<clinit>():void");
        }
    }

    public static class LayoutParams extends MarginLayoutParams {
        public static final int BASELINE = 5;
        public static final int BOTTOM = 4;
        public static final int CHAIN_PACKED = 2;
        public static final int CHAIN_SPREAD = 0;
        public static final int CHAIN_SPREAD_INSIDE = 1;
        public static final int END = 7;
        public static final int HORIZONTAL = 0;
        public static final int LEFT = 1;
        public static final int MATCH_CONSTRAINT = 0;
        public static final int MATCH_CONSTRAINT_PERCENT = 2;
        public static final int MATCH_CONSTRAINT_SPREAD = 0;
        public static final int MATCH_CONSTRAINT_WRAP = 1;
        public static final int PARENT_ID = 0;
        public static final int RIGHT = 2;
        public static final int START = 6;
        public static final int TOP = 3;
        public static final int UNSET = -1;
        public static final int VERTICAL = 1;
        public int baselineToBaseline;
        public int bottomToBottom;
        public int bottomToTop;
        public float circleAngle;
        public int circleConstraint;
        public int circleRadius;
        public boolean constrainedHeight;
        public boolean constrainedWidth;
        public String constraintTag;
        public String dimensionRatio;
        int dimensionRatioSide;
        float dimensionRatioValue;
        public int editorAbsoluteX;
        public int editorAbsoluteY;
        public int endToEnd;
        public int endToStart;
        public int goneBottomMargin;
        public int goneEndMargin;
        public int goneLeftMargin;
        public int goneRightMargin;
        public int goneStartMargin;
        public int goneTopMargin;
        public int guideBegin;
        public int guideEnd;
        public float guidePercent;
        public boolean helped;
        public float horizontalBias;
        public int horizontalChainStyle;
        boolean horizontalDimensionFixed;
        public float horizontalWeight;
        boolean isGuideline;
        boolean isHelper;
        boolean isInPlaceholder;
        boolean isVirtualGroup;
        public int leftToLeft;
        public int leftToRight;
        public int matchConstraintDefaultHeight;
        public int matchConstraintDefaultWidth;
        public int matchConstraintMaxHeight;
        public int matchConstraintMaxWidth;
        public int matchConstraintMinHeight;
        public int matchConstraintMinWidth;
        public float matchConstraintPercentHeight;
        public float matchConstraintPercentWidth;
        boolean needsBaseline;
        public int orientation;
        int resolveGoneLeftMargin;
        int resolveGoneRightMargin;
        int resolvedGuideBegin;
        int resolvedGuideEnd;
        float resolvedGuidePercent;
        float resolvedHorizontalBias;
        int resolvedLeftToLeft;
        int resolvedLeftToRight;
        int resolvedRightToLeft;
        int resolvedRightToRight;
        public int rightToLeft;
        public int rightToRight;
        public int startToEnd;
        public int startToStart;
        public int topToBottom;
        public int topToTop;
        public float verticalBias;
        public int verticalChainStyle;
        boolean verticalDimensionFixed;
        public float verticalWeight;
        ConstraintWidget widget;

        private static class Table {
            public static final int ANDROID_ORIENTATION = 1;
            public static final int LAYOUT_CONSTRAINED_HEIGHT = 28;
            public static final int LAYOUT_CONSTRAINED_WIDTH = 27;
            public static final int LAYOUT_CONSTRAINT_BASELINE_CREATOR = 43;
            public static final int LAYOUT_CONSTRAINT_BASELINE_TO_BASELINE_OF = 16;
            public static final int LAYOUT_CONSTRAINT_BOTTOM_CREATOR = 42;
            public static final int LAYOUT_CONSTRAINT_BOTTOM_TO_BOTTOM_OF = 15;
            public static final int LAYOUT_CONSTRAINT_BOTTOM_TO_TOP_OF = 14;
            public static final int LAYOUT_CONSTRAINT_CIRCLE = 2;
            public static final int LAYOUT_CONSTRAINT_CIRCLE_ANGLE = 4;
            public static final int LAYOUT_CONSTRAINT_CIRCLE_RADIUS = 3;
            public static final int LAYOUT_CONSTRAINT_DIMENSION_RATIO = 44;
            public static final int LAYOUT_CONSTRAINT_END_TO_END_OF = 20;
            public static final int LAYOUT_CONSTRAINT_END_TO_START_OF = 19;
            public static final int LAYOUT_CONSTRAINT_GUIDE_BEGIN = 5;
            public static final int LAYOUT_CONSTRAINT_GUIDE_END = 6;
            public static final int LAYOUT_CONSTRAINT_GUIDE_PERCENT = 7;
            public static final int LAYOUT_CONSTRAINT_HEIGHT_DEFAULT = 32;
            public static final int LAYOUT_CONSTRAINT_HEIGHT_MAX = 37;
            public static final int LAYOUT_CONSTRAINT_HEIGHT_MIN = 36;
            public static final int LAYOUT_CONSTRAINT_HEIGHT_PERCENT = 38;
            public static final int LAYOUT_CONSTRAINT_HORIZONTAL_BIAS = 29;
            public static final int LAYOUT_CONSTRAINT_HORIZONTAL_CHAINSTYLE = 47;
            public static final int LAYOUT_CONSTRAINT_HORIZONTAL_WEIGHT = 45;
            public static final int LAYOUT_CONSTRAINT_LEFT_CREATOR = 39;
            public static final int LAYOUT_CONSTRAINT_LEFT_TO_LEFT_OF = 8;
            public static final int LAYOUT_CONSTRAINT_LEFT_TO_RIGHT_OF = 9;
            public static final int LAYOUT_CONSTRAINT_RIGHT_CREATOR = 41;
            public static final int LAYOUT_CONSTRAINT_RIGHT_TO_LEFT_OF = 10;
            public static final int LAYOUT_CONSTRAINT_RIGHT_TO_RIGHT_OF = 11;
            public static final int LAYOUT_CONSTRAINT_START_TO_END_OF = 17;
            public static final int LAYOUT_CONSTRAINT_START_TO_START_OF = 18;
            public static final int LAYOUT_CONSTRAINT_TAG = 51;
            public static final int LAYOUT_CONSTRAINT_TOP_CREATOR = 40;
            public static final int LAYOUT_CONSTRAINT_TOP_TO_BOTTOM_OF = 13;
            public static final int LAYOUT_CONSTRAINT_TOP_TO_TOP_OF = 12;
            public static final int LAYOUT_CONSTRAINT_VERTICAL_BIAS = 30;
            public static final int LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE = 48;
            public static final int LAYOUT_CONSTRAINT_VERTICAL_WEIGHT = 46;
            public static final int LAYOUT_CONSTRAINT_WIDTH_DEFAULT = 31;
            public static final int LAYOUT_CONSTRAINT_WIDTH_MAX = 34;
            public static final int LAYOUT_CONSTRAINT_WIDTH_MIN = 33;
            public static final int LAYOUT_CONSTRAINT_WIDTH_PERCENT = 35;
            public static final int LAYOUT_EDITOR_ABSOLUTEX = 49;
            public static final int LAYOUT_EDITOR_ABSOLUTEY = 50;
            public static final int LAYOUT_GONE_MARGIN_BOTTOM = 24;
            public static final int LAYOUT_GONE_MARGIN_END = 26;
            public static final int LAYOUT_GONE_MARGIN_LEFT = 21;
            public static final int LAYOUT_GONE_MARGIN_RIGHT = 23;
            public static final int LAYOUT_GONE_MARGIN_START = 25;
            public static final int LAYOUT_GONE_MARGIN_TOP = 22;
            public static final int UNUSED = 0;
            public static final SparseIntArray map = new SparseIntArray();

            private Table() {
            }

            static {
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintLeft_toLeftOf, 8);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintLeft_toRightOf, 9);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintRight_toLeftOf, 10);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintRight_toRightOf, 11);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintTop_toTopOf, 12);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintTop_toBottomOf, 13);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintBottom_toTopOf, 14);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintBottom_toBottomOf, 15);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_toBaselineOf, 16);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintCircle, 2);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintCircleRadius, 3);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintCircleAngle, 4);
                map.append(R.styleable.ConstraintLayout_Layout_layout_editor_absoluteX, 49);
                map.append(R.styleable.ConstraintLayout_Layout_layout_editor_absoluteY, 50);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintGuide_begin, 5);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintGuide_end, 6);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintGuide_percent, 7);
                map.append(R.styleable.ConstraintLayout_Layout_android_orientation, 1);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintStart_toEndOf, 17);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintStart_toStartOf, 18);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintEnd_toStartOf, 19);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintEnd_toEndOf, 20);
                map.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginLeft, 21);
                map.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginTop, 22);
                map.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginRight, 23);
                map.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginBottom, 24);
                map.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginStart, 25);
                map.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginEnd, 26);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_bias, 29);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintVertical_bias, 30);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintDimensionRatio, 44);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_weight, 45);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintVertical_weight, 46);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_chainStyle, 47);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintVertical_chainStyle, 48);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constrainedWidth, 27);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constrainedHeight, 28);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth_default, 31);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight_default, 32);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth_min, 33);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth_max, 34);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth_percent, 35);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight_min, 36);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight_max, 37);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight_percent, 38);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintLeft_creator, 39);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintTop_creator, 40);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintRight_creator, 41);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintBottom_creator, 42);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_creator, 43);
                map.append(R.styleable.ConstraintLayout_Layout_layout_constraintTag, 51);
            }
        }

        public LayoutParams(android.content.Context r1, android.util.AttributeSet r2) {
            /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: androidx.constraintlayout.widget.ConstraintLayout.LayoutParams.<init>(android.content.Context, android.util.AttributeSet):void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:256)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
            /*
            r0 = this;
            r10.<init>(r11, r12);
            r0 = -1;
            r10.guideBegin = r0;
            r10.guideEnd = r0;
            r1 = -1082130432; // 0xffffffffbf800000 float:-1.0 double:NaN;
            r10.guidePercent = r1;
            r10.leftToLeft = r0;
            r10.leftToRight = r0;
            r10.rightToLeft = r0;
            r10.rightToRight = r0;
            r10.topToTop = r0;
            r10.topToBottom = r0;
            r10.bottomToTop = r0;
            r10.bottomToBottom = r0;
            r10.baselineToBaseline = r0;
            r10.circleConstraint = r0;
            r2 = 0;
            r10.circleRadius = r2;
            r3 = 0;
            r10.circleAngle = r3;
            r10.startToEnd = r0;
            r10.startToStart = r0;
            r10.endToStart = r0;
            r10.endToEnd = r0;
            r10.goneLeftMargin = r0;
            r10.goneTopMargin = r0;
            r10.goneRightMargin = r0;
            r10.goneBottomMargin = r0;
            r10.goneStartMargin = r0;
            r10.goneEndMargin = r0;
            r4 = 1056964608; // 0x3f000000 float:0.5 double:5.222099017E-315;
            r10.horizontalBias = r4;
            r10.verticalBias = r4;
            r5 = 0;
            r10.dimensionRatio = r5;
            r10.dimensionRatioValue = r3;
            r6 = 1;
            r10.dimensionRatioSide = r6;
            r10.horizontalWeight = r1;
            r10.verticalWeight = r1;
            r10.horizontalChainStyle = r2;
            r10.verticalChainStyle = r2;
            r10.matchConstraintDefaultWidth = r2;
            r10.matchConstraintDefaultHeight = r2;
            r10.matchConstraintMinWidth = r2;
            r10.matchConstraintMinHeight = r2;
            r10.matchConstraintMaxWidth = r2;
            r10.matchConstraintMaxHeight = r2;
            r1 = 1065353216; // 0x3f800000 float:1.0 double:5.263544247E-315;
            r10.matchConstraintPercentWidth = r1;
            r10.matchConstraintPercentHeight = r1;
            r10.editorAbsoluteX = r0;
            r10.editorAbsoluteY = r0;
            r10.orientation = r0;
            r10.constrainedWidth = r2;
            r10.constrainedHeight = r2;
            r10.constraintTag = r5;
            r10.horizontalDimensionFixed = r6;
            r10.verticalDimensionFixed = r6;
            r10.needsBaseline = r2;
            r10.isGuideline = r2;
            r10.isHelper = r2;
            r10.isInPlaceholder = r2;
            r10.isVirtualGroup = r2;
            r10.resolvedLeftToLeft = r0;
            r10.resolvedLeftToRight = r0;
            r10.resolvedRightToLeft = r0;
            r10.resolvedRightToRight = r0;
            r10.resolveGoneLeftMargin = r0;
            r10.resolveGoneRightMargin = r0;
            r10.resolvedHorizontalBias = r4;
            r1 = new androidx.constraintlayout.solver.widgets.ConstraintWidget;
            r1.<init>();
            r10.widget = r1;
            r10.helped = r2;
            r1 = androidx.constraintlayout.widget.R.styleable.ConstraintLayout_Layout;
            r11 = r11.obtainStyledAttributes(r12, r1);
            r12 = r11.getIndexCount();
            r1 = 0;
            if (r1 >= r12) goto L_0x03f4;
            r4 = r11.getIndex(r1);
            r5 = androidx.constraintlayout.widget.ConstraintLayout.LayoutParams.Table.map;
            r5 = r5.get(r4);
            r7 = "ConstraintLayout";
            r8 = 2;
            r9 = -2;
            switch(r5) {
                case 0: goto L_0x03f0;
                case 1: goto L_0x03e8;
                case 2: goto L_0x03d5;
                case 3: goto L_0x03cc;
                case 4: goto L_0x03b5;
                case 5: goto L_0x03ac;
                case 6: goto L_0x03a3;
                case 7: goto L_0x039a;
                case 8: goto L_0x0387;
                case 9: goto L_0x0374;
                case 10: goto L_0x0360;
                case 11: goto L_0x034c;
                case 12: goto L_0x0338;
                case 13: goto L_0x0324;
                case 14: goto L_0x0310;
                case 15: goto L_0x02fc;
                case 16: goto L_0x02e8;
                case 17: goto L_0x02d4;
                case 18: goto L_0x02c0;
                case 19: goto L_0x02ac;
                case 20: goto L_0x0298;
                case 21: goto L_0x028e;
                case 22: goto L_0x0284;
                case 23: goto L_0x027a;
                case 24: goto L_0x0270;
                case 25: goto L_0x0266;
                case 26: goto L_0x025c;
                case 27: goto L_0x0252;
                case 28: goto L_0x0248;
                case 29: goto L_0x023e;
                case 30: goto L_0x0234;
                case 31: goto L_0x0223;
                case 32: goto L_0x0212;
                case 33: goto L_0x01fb;
                case 34: goto L_0x01e4;
                case 35: goto L_0x01d4;
                case 36: goto L_0x01bd;
                case 37: goto L_0x01a6;
                case 38: goto L_0x0196;
                case 39: goto L_0x03f0;
                case 40: goto L_0x03f0;
                case 41: goto L_0x03f0;
                case 42: goto L_0x03f0;
                case 43: goto L_0x00b1;
                case 44: goto L_0x00f3;
                case 45: goto L_0x00e9;
                case 46: goto L_0x00df;
                case 47: goto L_0x00d7;
                case 48: goto L_0x00cf;
                case 49: goto L_0x00c5;
                case 50: goto L_0x00bb;
                case 51: goto L_0x00b3;
                default: goto L_0x00b1;
            };
            goto L_0x03f0;
            r4 = r11.getString(r4);
            r10.constraintTag = r4;
            goto L_0x03f0;
            r5 = r10.editorAbsoluteY;
            r4 = r11.getDimensionPixelOffset(r4, r5);
            r10.editorAbsoluteY = r4;
            goto L_0x03f0;
            r5 = r10.editorAbsoluteX;
            r4 = r11.getDimensionPixelOffset(r4, r5);
            r10.editorAbsoluteX = r4;
            goto L_0x03f0;
            r4 = r11.getInt(r4, r2);
            r10.verticalChainStyle = r4;
            goto L_0x03f0;
            r4 = r11.getInt(r4, r2);
            r10.horizontalChainStyle = r4;
            goto L_0x03f0;
            r5 = r10.verticalWeight;
            r4 = r11.getFloat(r4, r5);
            r10.verticalWeight = r4;
            goto L_0x03f0;
            r5 = r10.horizontalWeight;
            r4 = r11.getFloat(r4, r5);
            r10.horizontalWeight = r4;
            goto L_0x03f0;
            r4 = r11.getString(r4);
            r10.dimensionRatio = r4;
            r4 = 2143289344; // 0x7fc00000 float:NaN double:1.058925634E-314;
            r10.dimensionRatioValue = r4;
            r10.dimensionRatioSide = r0;
            r4 = r10.dimensionRatio;
            if (r4 == 0) goto L_0x03f0;
            r4 = r4.length();
            r5 = r10.dimensionRatio;
            r7 = 44;
            r5 = r5.indexOf(r7);
            if (r5 <= 0) goto L_0x0133;
            r7 = r4 + -1;
            if (r5 >= r7) goto L_0x0133;
            r7 = r10.dimensionRatio;
            r7 = r7.substring(r2, r5);
            r8 = "W";
            r8 = r7.equalsIgnoreCase(r8);
            if (r8 == 0) goto L_0x0126;
            r10.dimensionRatioSide = r2;
            goto L_0x0130;
            r8 = "H";
            r7 = r7.equalsIgnoreCase(r8);
            if (r7 == 0) goto L_0x0130;
            r10.dimensionRatioSide = r6;
            r5 = r5 + 1;
            goto L_0x0134;
            r5 = 0;
            r7 = r10.dimensionRatio;
            r8 = 58;
            r7 = r7.indexOf(r8);
            if (r7 < 0) goto L_0x0182;
            r4 = r4 + -1;
            if (r7 >= r4) goto L_0x0182;
            r4 = r10.dimensionRatio;
            r4 = r4.substring(r5, r7);
            r5 = r10.dimensionRatio;
            r7 = r7 + 1;
            r5 = r5.substring(r7);
            r7 = r4.length();
            if (r7 <= 0) goto L_0x03f0;
            r7 = r5.length();
            if (r7 <= 0) goto L_0x03f0;
            r4 = java.lang.Float.parseFloat(r4);
            r5 = java.lang.Float.parseFloat(r5);
            r7 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1));
            if (r7 <= 0) goto L_0x03f0;
            r7 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1));
            if (r7 <= 0) goto L_0x03f0;
            r7 = r10.dimensionRatioSide;
            if (r7 != r6) goto L_0x0179;
            r5 = r5 / r4;
            r4 = java.lang.Math.abs(r5);
            r10.dimensionRatioValue = r4;
            goto L_0x03f0;
            r4 = r4 / r5;
            r4 = java.lang.Math.abs(r4);
            r10.dimensionRatioValue = r4;
            goto L_0x03f0;
            r4 = r10.dimensionRatio;
            r4 = r4.substring(r5);
            r5 = r4.length();
            if (r5 <= 0) goto L_0x03f0;
            r4 = java.lang.Float.parseFloat(r4);
            r10.dimensionRatioValue = r4;
            goto L_0x03f0;
            r5 = r10.matchConstraintPercentHeight;
            r4 = r11.getFloat(r4, r5);
            r4 = java.lang.Math.max(r3, r4);
            r10.matchConstraintPercentHeight = r4;
            r10.matchConstraintDefaultHeight = r8;
            goto L_0x03f0;
            r5 = r10.matchConstraintMaxHeight;
            r5 = r11.getDimensionPixelSize(r4, r5);
            r10.matchConstraintMaxHeight = r5;
            goto L_0x03f0;
            r5 = r10.matchConstraintMaxHeight;
            r4 = r11.getInt(r4, r5);
            if (r4 != r9) goto L_0x03f0;
            r10.matchConstraintMaxHeight = r9;
            goto L_0x03f0;
            r5 = r10.matchConstraintMinHeight;
            r5 = r11.getDimensionPixelSize(r4, r5);
            r10.matchConstraintMinHeight = r5;
            goto L_0x03f0;
            r5 = r10.matchConstraintMinHeight;
            r4 = r11.getInt(r4, r5);
            if (r4 != r9) goto L_0x03f0;
            r10.matchConstraintMinHeight = r9;
            goto L_0x03f0;
            r5 = r10.matchConstraintPercentWidth;
            r4 = r11.getFloat(r4, r5);
            r4 = java.lang.Math.max(r3, r4);
            r10.matchConstraintPercentWidth = r4;
            r10.matchConstraintDefaultWidth = r8;
            goto L_0x03f0;
            r5 = r10.matchConstraintMaxWidth;
            r5 = r11.getDimensionPixelSize(r4, r5);
            r10.matchConstraintMaxWidth = r5;
            goto L_0x03f0;
            r5 = r10.matchConstraintMaxWidth;
            r4 = r11.getInt(r4, r5);
            if (r4 != r9) goto L_0x03f0;
            r10.matchConstraintMaxWidth = r9;
            goto L_0x03f0;
            r5 = r10.matchConstraintMinWidth;
            r5 = r11.getDimensionPixelSize(r4, r5);
            r10.matchConstraintMinWidth = r5;
            goto L_0x03f0;
            r5 = r10.matchConstraintMinWidth;
            r4 = r11.getInt(r4, r5);
            if (r4 != r9) goto L_0x03f0;
            r10.matchConstraintMinWidth = r9;
            goto L_0x03f0;
            r4 = r11.getInt(r4, r2);
            r10.matchConstraintDefaultHeight = r4;
            r4 = r10.matchConstraintDefaultHeight;
            if (r4 != r6) goto L_0x03f0;
            r4 = "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.";
            android.util.Log.e(r7, r4);
            goto L_0x03f0;
            r4 = r11.getInt(r4, r2);
            r10.matchConstraintDefaultWidth = r4;
            r4 = r10.matchConstraintDefaultWidth;
            if (r4 != r6) goto L_0x03f0;
            r4 = "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.";
            android.util.Log.e(r7, r4);
            goto L_0x03f0;
            r5 = r10.verticalBias;
            r4 = r11.getFloat(r4, r5);
            r10.verticalBias = r4;
            goto L_0x03f0;
            r5 = r10.horizontalBias;
            r4 = r11.getFloat(r4, r5);
            r10.horizontalBias = r4;
            goto L_0x03f0;
            r5 = r10.constrainedHeight;
            r4 = r11.getBoolean(r4, r5);
            r10.constrainedHeight = r4;
            goto L_0x03f0;
            r5 = r10.constrainedWidth;
            r4 = r11.getBoolean(r4, r5);
            r10.constrainedWidth = r4;
            goto L_0x03f0;
            r5 = r10.goneEndMargin;
            r4 = r11.getDimensionPixelSize(r4, r5);
            r10.goneEndMargin = r4;
            goto L_0x03f0;
            r5 = r10.goneStartMargin;
            r4 = r11.getDimensionPixelSize(r4, r5);
            r10.goneStartMargin = r4;
            goto L_0x03f0;
            r5 = r10.goneBottomMargin;
            r4 = r11.getDimensionPixelSize(r4, r5);
            r10.goneBottomMargin = r4;
            goto L_0x03f0;
            r5 = r10.goneRightMargin;
            r4 = r11.getDimensionPixelSize(r4, r5);
            r10.goneRightMargin = r4;
            goto L_0x03f0;
            r5 = r10.goneTopMargin;
            r4 = r11.getDimensionPixelSize(r4, r5);
            r10.goneTopMargin = r4;
            goto L_0x03f0;
            r5 = r10.goneLeftMargin;
            r4 = r11.getDimensionPixelSize(r4, r5);
            r10.goneLeftMargin = r4;
            goto L_0x03f0;
            r5 = r10.endToEnd;
            r5 = r11.getResourceId(r4, r5);
            r10.endToEnd = r5;
            r5 = r10.endToEnd;
            if (r5 != r0) goto L_0x03f0;
            r4 = r11.getInt(r4, r0);
            r10.endToEnd = r4;
            goto L_0x03f0;
            r5 = r10.endToStart;
            r5 = r11.getResourceId(r4, r5);
            r10.endToStart = r5;
            r5 = r10.endToStart;
            if (r5 != r0) goto L_0x03f0;
            r4 = r11.getInt(r4, r0);
            r10.endToStart = r4;
            goto L_0x03f0;
            r5 = r10.startToStart;
            r5 = r11.getResourceId(r4, r5);
            r10.startToStart = r5;
            r5 = r10.startToStart;
            if (r5 != r0) goto L_0x03f0;
            r4 = r11.getInt(r4, r0);
            r10.startToStart = r4;
            goto L_0x03f0;
            r5 = r10.startToEnd;
            r5 = r11.getResourceId(r4, r5);
            r10.startToEnd = r5;
            r5 = r10.startToEnd;
            if (r5 != r0) goto L_0x03f0;
            r4 = r11.getInt(r4, r0);
            r10.startToEnd = r4;
            goto L_0x03f0;
            r5 = r10.baselineToBaseline;
            r5 = r11.getResourceId(r4, r5);
            r10.baselineToBaseline = r5;
            r5 = r10.baselineToBaseline;
            if (r5 != r0) goto L_0x03f0;
            r4 = r11.getInt(r4, r0);
            r10.baselineToBaseline = r4;
            goto L_0x03f0;
            r5 = r10.bottomToBottom;
            r5 = r11.getResourceId(r4, r5);
            r10.bottomToBottom = r5;
            r5 = r10.bottomToBottom;
            if (r5 != r0) goto L_0x03f0;
            r4 = r11.getInt(r4, r0);
            r10.bottomToBottom = r4;
            goto L_0x03f0;
            r5 = r10.bottomToTop;
            r5 = r11.getResourceId(r4, r5);
            r10.bottomToTop = r5;
            r5 = r10.bottomToTop;
            if (r5 != r0) goto L_0x03f0;
            r4 = r11.getInt(r4, r0);
            r10.bottomToTop = r4;
            goto L_0x03f0;
            r5 = r10.topToBottom;
            r5 = r11.getResourceId(r4, r5);
            r10.topToBottom = r5;
            r5 = r10.topToBottom;
            if (r5 != r0) goto L_0x03f0;
            r4 = r11.getInt(r4, r0);
            r10.topToBottom = r4;
            goto L_0x03f0;
            r5 = r10.topToTop;
            r5 = r11.getResourceId(r4, r5);
            r10.topToTop = r5;
            r5 = r10.topToTop;
            if (r5 != r0) goto L_0x03f0;
            r4 = r11.getInt(r4, r0);
            r10.topToTop = r4;
            goto L_0x03f0;
            r5 = r10.rightToRight;
            r5 = r11.getResourceId(r4, r5);
            r10.rightToRight = r5;
            r5 = r10.rightToRight;
            if (r5 != r0) goto L_0x03f0;
            r4 = r11.getInt(r4, r0);
            r10.rightToRight = r4;
            goto L_0x03f0;
            r5 = r10.rightToLeft;
            r5 = r11.getResourceId(r4, r5);
            r10.rightToLeft = r5;
            r5 = r10.rightToLeft;
            if (r5 != r0) goto L_0x03f0;
            r4 = r11.getInt(r4, r0);
            r10.rightToLeft = r4;
            goto L_0x03f0;
            r5 = r10.leftToRight;
            r5 = r11.getResourceId(r4, r5);
            r10.leftToRight = r5;
            r5 = r10.leftToRight;
            if (r5 != r0) goto L_0x03f0;
            r4 = r11.getInt(r4, r0);
            r10.leftToRight = r4;
            goto L_0x03f0;
            r5 = r10.leftToLeft;
            r5 = r11.getResourceId(r4, r5);
            r10.leftToLeft = r5;
            r5 = r10.leftToLeft;
            if (r5 != r0) goto L_0x03f0;
            r4 = r11.getInt(r4, r0);
            r10.leftToLeft = r4;
            goto L_0x03f0;
            r5 = r10.guidePercent;
            r4 = r11.getFloat(r4, r5);
            r10.guidePercent = r4;
            goto L_0x03f0;
            r5 = r10.guideEnd;
            r4 = r11.getDimensionPixelOffset(r4, r5);
            r10.guideEnd = r4;
            goto L_0x03f0;
            r5 = r10.guideBegin;
            r4 = r11.getDimensionPixelOffset(r4, r5);
            r10.guideBegin = r4;
            goto L_0x03f0;
            r5 = r10.circleAngle;
            r4 = r11.getFloat(r4, r5);
            r5 = 1135869952; // 0x43b40000 float:360.0 double:5.611943214E-315;
            r4 = r4 % r5;
            r10.circleAngle = r4;
            r4 = r10.circleAngle;
            r7 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1));
            if (r7 >= 0) goto L_0x03f0;
            r4 = r5 - r4;
            r4 = r4 % r5;
            r10.circleAngle = r4;
            goto L_0x03f0;
            r5 = r10.circleRadius;
            r4 = r11.getDimensionPixelSize(r4, r5);
            r10.circleRadius = r4;
            goto L_0x03f0;
            r5 = r10.circleConstraint;
            r5 = r11.getResourceId(r4, r5);
            r10.circleConstraint = r5;
            r5 = r10.circleConstraint;
            if (r5 != r0) goto L_0x03f0;
            r4 = r11.getInt(r4, r0);
            r10.circleConstraint = r4;
            goto L_0x03f0;
            r5 = r10.orientation;
            r4 = r11.getInt(r4, r5);
            r10.orientation = r4;
        L_0x03f0:
            r1 = r1 + 1;
            goto L_0x009e;
            r11.recycle();
            r10.validate();
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.LayoutParams.<init>(android.content.Context, android.util.AttributeSet):void");
        }

        public ConstraintWidget getConstraintWidget() {
            return this.widget;
        }

        public void setWidgetDebugName(String str) {
            this.widget.setDebugName(str);
        }

        public void reset() {
            ConstraintWidget constraintWidget = this.widget;
            if (constraintWidget != null) {
                constraintWidget.reset();
            }
        }

        public LayoutParams(LayoutParams layoutParams) {
            super(layoutParams);
            this.guideBegin = -1;
            this.guideEnd = -1;
            this.guidePercent = -1.0f;
            this.leftToLeft = -1;
            this.leftToRight = -1;
            this.rightToLeft = -1;
            this.rightToRight = -1;
            this.topToTop = -1;
            this.topToBottom = -1;
            this.bottomToTop = -1;
            this.bottomToBottom = -1;
            this.baselineToBaseline = -1;
            this.circleConstraint = -1;
            this.circleRadius = 0;
            this.circleAngle = 0.0f;
            this.startToEnd = -1;
            this.startToStart = -1;
            this.endToStart = -1;
            this.endToEnd = -1;
            this.goneLeftMargin = -1;
            this.goneTopMargin = -1;
            this.goneRightMargin = -1;
            this.goneBottomMargin = -1;
            this.goneStartMargin = -1;
            this.goneEndMargin = -1;
            this.horizontalBias = 0.5f;
            this.verticalBias = 0.5f;
            this.dimensionRatio = null;
            this.dimensionRatioValue = 0.0f;
            this.dimensionRatioSide = 1;
            this.horizontalWeight = -1.0f;
            this.verticalWeight = -1.0f;
            this.horizontalChainStyle = 0;
            this.verticalChainStyle = 0;
            this.matchConstraintDefaultWidth = 0;
            this.matchConstraintDefaultHeight = 0;
            this.matchConstraintMinWidth = 0;
            this.matchConstraintMinHeight = 0;
            this.matchConstraintMaxWidth = 0;
            this.matchConstraintMaxHeight = 0;
            this.matchConstraintPercentWidth = 1.0f;
            this.matchConstraintPercentHeight = 1.0f;
            this.editorAbsoluteX = -1;
            this.editorAbsoluteY = -1;
            this.orientation = -1;
            this.constrainedWidth = false;
            this.constrainedHeight = false;
            this.constraintTag = null;
            this.horizontalDimensionFixed = true;
            this.verticalDimensionFixed = true;
            this.needsBaseline = false;
            this.isGuideline = false;
            this.isHelper = false;
            this.isInPlaceholder = false;
            this.isVirtualGroup = false;
            this.resolvedLeftToLeft = -1;
            this.resolvedLeftToRight = -1;
            this.resolvedRightToLeft = -1;
            this.resolvedRightToRight = -1;
            this.resolveGoneLeftMargin = -1;
            this.resolveGoneRightMargin = -1;
            this.resolvedHorizontalBias = 0.5f;
            this.widget = new ConstraintWidget();
            this.helped = false;
            this.guideBegin = layoutParams.guideBegin;
            this.guideEnd = layoutParams.guideEnd;
            this.guidePercent = layoutParams.guidePercent;
            this.leftToLeft = layoutParams.leftToLeft;
            this.leftToRight = layoutParams.leftToRight;
            this.rightToLeft = layoutParams.rightToLeft;
            this.rightToRight = layoutParams.rightToRight;
            this.topToTop = layoutParams.topToTop;
            this.topToBottom = layoutParams.topToBottom;
            this.bottomToTop = layoutParams.bottomToTop;
            this.bottomToBottom = layoutParams.bottomToBottom;
            this.baselineToBaseline = layoutParams.baselineToBaseline;
            this.circleConstraint = layoutParams.circleConstraint;
            this.circleRadius = layoutParams.circleRadius;
            this.circleAngle = layoutParams.circleAngle;
            this.startToEnd = layoutParams.startToEnd;
            this.startToStart = layoutParams.startToStart;
            this.endToStart = layoutParams.endToStart;
            this.endToEnd = layoutParams.endToEnd;
            this.goneLeftMargin = layoutParams.goneLeftMargin;
            this.goneTopMargin = layoutParams.goneTopMargin;
            this.goneRightMargin = layoutParams.goneRightMargin;
            this.goneBottomMargin = layoutParams.goneBottomMargin;
            this.goneStartMargin = layoutParams.goneStartMargin;
            this.goneEndMargin = layoutParams.goneEndMargin;
            this.horizontalBias = layoutParams.horizontalBias;
            this.verticalBias = layoutParams.verticalBias;
            this.dimensionRatio = layoutParams.dimensionRatio;
            this.dimensionRatioValue = layoutParams.dimensionRatioValue;
            this.dimensionRatioSide = layoutParams.dimensionRatioSide;
            this.horizontalWeight = layoutParams.horizontalWeight;
            this.verticalWeight = layoutParams.verticalWeight;
            this.horizontalChainStyle = layoutParams.horizontalChainStyle;
            this.verticalChainStyle = layoutParams.verticalChainStyle;
            this.constrainedWidth = layoutParams.constrainedWidth;
            this.constrainedHeight = layoutParams.constrainedHeight;
            this.matchConstraintDefaultWidth = layoutParams.matchConstraintDefaultWidth;
            this.matchConstraintDefaultHeight = layoutParams.matchConstraintDefaultHeight;
            this.matchConstraintMinWidth = layoutParams.matchConstraintMinWidth;
            this.matchConstraintMaxWidth = layoutParams.matchConstraintMaxWidth;
            this.matchConstraintMinHeight = layoutParams.matchConstraintMinHeight;
            this.matchConstraintMaxHeight = layoutParams.matchConstraintMaxHeight;
            this.matchConstraintPercentWidth = layoutParams.matchConstraintPercentWidth;
            this.matchConstraintPercentHeight = layoutParams.matchConstraintPercentHeight;
            this.editorAbsoluteX = layoutParams.editorAbsoluteX;
            this.editorAbsoluteY = layoutParams.editorAbsoluteY;
            this.orientation = layoutParams.orientation;
            this.horizontalDimensionFixed = layoutParams.horizontalDimensionFixed;
            this.verticalDimensionFixed = layoutParams.verticalDimensionFixed;
            this.needsBaseline = layoutParams.needsBaseline;
            this.isGuideline = layoutParams.isGuideline;
            this.resolvedLeftToLeft = layoutParams.resolvedLeftToLeft;
            this.resolvedLeftToRight = layoutParams.resolvedLeftToRight;
            this.resolvedRightToLeft = layoutParams.resolvedRightToLeft;
            this.resolvedRightToRight = layoutParams.resolvedRightToRight;
            this.resolveGoneLeftMargin = layoutParams.resolveGoneLeftMargin;
            this.resolveGoneRightMargin = layoutParams.resolveGoneRightMargin;
            this.resolvedHorizontalBias = layoutParams.resolvedHorizontalBias;
            this.constraintTag = layoutParams.constraintTag;
            this.widget = layoutParams.widget;
        }

        public void validate() {
            this.isGuideline = false;
            this.horizontalDimensionFixed = true;
            this.verticalDimensionFixed = true;
            if (this.width == -2 && this.constrainedWidth) {
                this.horizontalDimensionFixed = false;
                if (this.matchConstraintDefaultWidth == 0) {
                    this.matchConstraintDefaultWidth = 1;
                }
            }
            if (this.height == -2 && this.constrainedHeight) {
                this.verticalDimensionFixed = false;
                if (this.matchConstraintDefaultHeight == 0) {
                    this.matchConstraintDefaultHeight = 1;
                }
            }
            if (this.width == 0 || this.width == -1) {
                this.horizontalDimensionFixed = false;
                if (this.width == 0 && this.matchConstraintDefaultWidth == 1) {
                    this.width = -2;
                    this.constrainedWidth = true;
                }
            }
            if (this.height == 0 || this.height == -1) {
                this.verticalDimensionFixed = false;
                if (this.height == 0 && this.matchConstraintDefaultHeight == 1) {
                    this.height = -2;
                    this.constrainedHeight = true;
                }
            }
            if (this.guidePercent != -1.0f || this.guideBegin != -1 || this.guideEnd != -1) {
                this.isGuideline = true;
                this.horizontalDimensionFixed = true;
                this.verticalDimensionFixed = true;
                if (!(this.widget instanceof Guideline)) {
                    this.widget = new Guideline();
                }
                ((Guideline) this.widget).setOrientation(this.orientation);
            }
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.guideBegin = -1;
            this.guideEnd = -1;
            this.guidePercent = -1.0f;
            this.leftToLeft = -1;
            this.leftToRight = -1;
            this.rightToLeft = -1;
            this.rightToRight = -1;
            this.topToTop = -1;
            this.topToBottom = -1;
            this.bottomToTop = -1;
            this.bottomToBottom = -1;
            this.baselineToBaseline = -1;
            this.circleConstraint = -1;
            this.circleRadius = 0;
            this.circleAngle = 0.0f;
            this.startToEnd = -1;
            this.startToStart = -1;
            this.endToStart = -1;
            this.endToEnd = -1;
            this.goneLeftMargin = -1;
            this.goneTopMargin = -1;
            this.goneRightMargin = -1;
            this.goneBottomMargin = -1;
            this.goneStartMargin = -1;
            this.goneEndMargin = -1;
            this.horizontalBias = 0.5f;
            this.verticalBias = 0.5f;
            this.dimensionRatio = null;
            this.dimensionRatioValue = 0.0f;
            this.dimensionRatioSide = 1;
            this.horizontalWeight = -1.0f;
            this.verticalWeight = -1.0f;
            this.horizontalChainStyle = 0;
            this.verticalChainStyle = 0;
            this.matchConstraintDefaultWidth = 0;
            this.matchConstraintDefaultHeight = 0;
            this.matchConstraintMinWidth = 0;
            this.matchConstraintMinHeight = 0;
            this.matchConstraintMaxWidth = 0;
            this.matchConstraintMaxHeight = 0;
            this.matchConstraintPercentWidth = 1.0f;
            this.matchConstraintPercentHeight = 1.0f;
            this.editorAbsoluteX = -1;
            this.editorAbsoluteY = -1;
            this.orientation = -1;
            this.constrainedWidth = false;
            this.constrainedHeight = false;
            this.constraintTag = null;
            this.horizontalDimensionFixed = true;
            this.verticalDimensionFixed = true;
            this.needsBaseline = false;
            this.isGuideline = false;
            this.isHelper = false;
            this.isInPlaceholder = false;
            this.isVirtualGroup = false;
            this.resolvedLeftToLeft = -1;
            this.resolvedLeftToRight = -1;
            this.resolvedRightToLeft = -1;
            this.resolvedRightToRight = -1;
            this.resolveGoneLeftMargin = -1;
            this.resolveGoneRightMargin = -1;
            this.resolvedHorizontalBias = 0.5f;
            this.widget = new ConstraintWidget();
            this.helped = false;
        }

        public LayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.guideBegin = -1;
            this.guideEnd = -1;
            this.guidePercent = -1.0f;
            this.leftToLeft = -1;
            this.leftToRight = -1;
            this.rightToLeft = -1;
            this.rightToRight = -1;
            this.topToTop = -1;
            this.topToBottom = -1;
            this.bottomToTop = -1;
            this.bottomToBottom = -1;
            this.baselineToBaseline = -1;
            this.circleConstraint = -1;
            this.circleRadius = 0;
            this.circleAngle = 0.0f;
            this.startToEnd = -1;
            this.startToStart = -1;
            this.endToStart = -1;
            this.endToEnd = -1;
            this.goneLeftMargin = -1;
            this.goneTopMargin = -1;
            this.goneRightMargin = -1;
            this.goneBottomMargin = -1;
            this.goneStartMargin = -1;
            this.goneEndMargin = -1;
            this.horizontalBias = 0.5f;
            this.verticalBias = 0.5f;
            this.dimensionRatio = null;
            this.dimensionRatioValue = 0.0f;
            this.dimensionRatioSide = 1;
            this.horizontalWeight = -1.0f;
            this.verticalWeight = -1.0f;
            this.horizontalChainStyle = 0;
            this.verticalChainStyle = 0;
            this.matchConstraintDefaultWidth = 0;
            this.matchConstraintDefaultHeight = 0;
            this.matchConstraintMinWidth = 0;
            this.matchConstraintMinHeight = 0;
            this.matchConstraintMaxWidth = 0;
            this.matchConstraintMaxHeight = 0;
            this.matchConstraintPercentWidth = 1.0f;
            this.matchConstraintPercentHeight = 1.0f;
            this.editorAbsoluteX = -1;
            this.editorAbsoluteY = -1;
            this.orientation = -1;
            this.constrainedWidth = false;
            this.constrainedHeight = false;
            this.constraintTag = null;
            this.horizontalDimensionFixed = true;
            this.verticalDimensionFixed = true;
            this.needsBaseline = false;
            this.isGuideline = false;
            this.isHelper = false;
            this.isInPlaceholder = false;
            this.isVirtualGroup = false;
            this.resolvedLeftToLeft = -1;
            this.resolvedLeftToRight = -1;
            this.resolvedRightToLeft = -1;
            this.resolvedRightToRight = -1;
            this.resolveGoneLeftMargin = -1;
            this.resolveGoneRightMargin = -1;
            this.resolvedHorizontalBias = 0.5f;
            this.widget = new ConstraintWidget();
            this.helped = false;
        }

        @TargetApi(17)
        public void resolveLayoutDirection(int i) {
            float f;
            int i2 = this.leftMargin;
            int i3 = this.rightMargin;
            Object obj = null;
            if (VERSION.SDK_INT >= 17) {
                super.resolveLayoutDirection(i);
                if (1 == getLayoutDirection()) {
                    i = 1;
                    this.resolvedRightToLeft = -1;
                    this.resolvedRightToRight = -1;
                    this.resolvedLeftToLeft = -1;
                    this.resolvedLeftToRight = -1;
                    this.resolveGoneLeftMargin = -1;
                    this.resolveGoneRightMargin = -1;
                    this.resolveGoneLeftMargin = this.goneLeftMargin;
                    this.resolveGoneRightMargin = this.goneRightMargin;
                    this.resolvedHorizontalBias = this.horizontalBias;
                    this.resolvedGuideBegin = this.guideBegin;
                    this.resolvedGuideEnd = this.guideEnd;
                    this.resolvedGuidePercent = this.guidePercent;
                    if (i == 0) {
                        i = this.startToEnd;
                        if (i == -1) {
                            this.resolvedRightToLeft = i;
                        } else {
                            i = this.startToStart;
                            if (i != -1) {
                                this.resolvedRightToRight = i;
                            }
                            i = this.endToStart;
                            if (i != -1) {
                                this.resolvedLeftToRight = i;
                                obj = 1;
                            }
                            i = this.endToEnd;
                            if (i != -1) {
                                this.resolvedLeftToLeft = i;
                                obj = 1;
                            }
                            i = this.goneStartMargin;
                            if (i != -1) {
                                this.resolveGoneRightMargin = i;
                            }
                            i = this.goneEndMargin;
                            if (i != -1) {
                                this.resolveGoneLeftMargin = i;
                            }
                            if (obj != null) {
                                this.resolvedHorizontalBias = 1.0f - this.horizontalBias;
                            }
                            if (this.isGuideline && this.orientation == 1) {
                                f = this.guidePercent;
                                if (f == -1.0f) {
                                    this.resolvedGuidePercent = 1065353216 - f;
                                    this.resolvedGuideBegin = -1;
                                    this.resolvedGuideEnd = -1;
                                } else {
                                    i = this.guideBegin;
                                    if (i == -1) {
                                        this.resolvedGuideEnd = i;
                                        this.resolvedGuideBegin = -1;
                                        this.resolvedGuidePercent = -1.0f;
                                    } else {
                                        i = this.guideEnd;
                                        if (i != -1) {
                                            this.resolvedGuideBegin = i;
                                            this.resolvedGuideEnd = -1;
                                            this.resolvedGuidePercent = -1.0f;
                                        }
                                    }
                                }
                            }
                        }
                        obj = 1;
                        i = this.endToStart;
                        if (i != -1) {
                            this.resolvedLeftToRight = i;
                            obj = 1;
                        }
                        i = this.endToEnd;
                        if (i != -1) {
                            this.resolvedLeftToLeft = i;
                            obj = 1;
                        }
                        i = this.goneStartMargin;
                        if (i != -1) {
                            this.resolveGoneRightMargin = i;
                        }
                        i = this.goneEndMargin;
                        if (i != -1) {
                            this.resolveGoneLeftMargin = i;
                        }
                        if (obj != null) {
                            this.resolvedHorizontalBias = 1.0f - this.horizontalBias;
                        }
                        f = this.guidePercent;
                        if (f == -1.0f) {
                            i = this.guideBegin;
                            if (i == -1) {
                                i = this.guideEnd;
                                if (i != -1) {
                                    this.resolvedGuideBegin = i;
                                    this.resolvedGuideEnd = -1;
                                    this.resolvedGuidePercent = -1.0f;
                                }
                            } else {
                                this.resolvedGuideEnd = i;
                                this.resolvedGuideBegin = -1;
                                this.resolvedGuidePercent = -1.0f;
                            }
                        } else {
                            this.resolvedGuidePercent = 1065353216 - f;
                            this.resolvedGuideBegin = -1;
                            this.resolvedGuideEnd = -1;
                        }
                    } else {
                        i = this.startToEnd;
                        if (i != -1) {
                            this.resolvedLeftToRight = i;
                        }
                        i = this.startToStart;
                        if (i != -1) {
                            this.resolvedLeftToLeft = i;
                        }
                        i = this.endToStart;
                        if (i != -1) {
                            this.resolvedRightToLeft = i;
                        }
                        i = this.endToEnd;
                        if (i != -1) {
                            this.resolvedRightToRight = i;
                        }
                        i = this.goneStartMargin;
                        if (i != -1) {
                            this.resolveGoneLeftMargin = i;
                        }
                        i = this.goneEndMargin;
                        if (i != -1) {
                            this.resolveGoneRightMargin = i;
                        }
                    }
                    if (this.endToStart == -1 && this.endToEnd == -1 && this.startToStart == -1 && this.startToEnd == -1) {
                        i = this.rightToLeft;
                        if (i != -1) {
                            this.resolvedRightToLeft = i;
                            if (this.rightMargin <= 0 && i3 > 0) {
                                this.rightMargin = i3;
                            }
                        } else {
                            i = this.rightToRight;
                            if (i != -1) {
                                this.resolvedRightToRight = i;
                                if (this.rightMargin <= 0 && i3 > 0) {
                                    this.rightMargin = i3;
                                }
                            }
                        }
                        i = this.leftToLeft;
                        if (i != -1) {
                            this.resolvedLeftToLeft = i;
                            if (this.leftMargin <= 0 && i2 > 0) {
                                this.leftMargin = i2;
                                return;
                            }
                            return;
                        }
                        i = this.leftToRight;
                        if (i != -1) {
                            this.resolvedLeftToRight = i;
                            if (this.leftMargin <= 0 && i2 > 0) {
                                this.leftMargin = i2;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            i = 0;
            this.resolvedRightToLeft = -1;
            this.resolvedRightToRight = -1;
            this.resolvedLeftToLeft = -1;
            this.resolvedLeftToRight = -1;
            this.resolveGoneLeftMargin = -1;
            this.resolveGoneRightMargin = -1;
            this.resolveGoneLeftMargin = this.goneLeftMargin;
            this.resolveGoneRightMargin = this.goneRightMargin;
            this.resolvedHorizontalBias = this.horizontalBias;
            this.resolvedGuideBegin = this.guideBegin;
            this.resolvedGuideEnd = this.guideEnd;
            this.resolvedGuidePercent = this.guidePercent;
            if (i == 0) {
                i = this.startToEnd;
                if (i != -1) {
                    this.resolvedLeftToRight = i;
                }
                i = this.startToStart;
                if (i != -1) {
                    this.resolvedLeftToLeft = i;
                }
                i = this.endToStart;
                if (i != -1) {
                    this.resolvedRightToLeft = i;
                }
                i = this.endToEnd;
                if (i != -1) {
                    this.resolvedRightToRight = i;
                }
                i = this.goneStartMargin;
                if (i != -1) {
                    this.resolveGoneLeftMargin = i;
                }
                i = this.goneEndMargin;
                if (i != -1) {
                    this.resolveGoneRightMargin = i;
                }
            } else {
                i = this.startToEnd;
                if (i == -1) {
                    i = this.startToStart;
                    if (i != -1) {
                        this.resolvedRightToRight = i;
                    }
                    i = this.endToStart;
                    if (i != -1) {
                        this.resolvedLeftToRight = i;
                        obj = 1;
                    }
                    i = this.endToEnd;
                    if (i != -1) {
                        this.resolvedLeftToLeft = i;
                        obj = 1;
                    }
                    i = this.goneStartMargin;
                    if (i != -1) {
                        this.resolveGoneRightMargin = i;
                    }
                    i = this.goneEndMargin;
                    if (i != -1) {
                        this.resolveGoneLeftMargin = i;
                    }
                    if (obj != null) {
                        this.resolvedHorizontalBias = 1.0f - this.horizontalBias;
                    }
                    f = this.guidePercent;
                    if (f == -1.0f) {
                        this.resolvedGuidePercent = 1065353216 - f;
                        this.resolvedGuideBegin = -1;
                        this.resolvedGuideEnd = -1;
                    } else {
                        i = this.guideBegin;
                        if (i == -1) {
                            this.resolvedGuideEnd = i;
                            this.resolvedGuideBegin = -1;
                            this.resolvedGuidePercent = -1.0f;
                        } else {
                            i = this.guideEnd;
                            if (i != -1) {
                                this.resolvedGuideBegin = i;
                                this.resolvedGuideEnd = -1;
                                this.resolvedGuidePercent = -1.0f;
                            }
                        }
                    }
                } else {
                    this.resolvedRightToLeft = i;
                }
                obj = 1;
                i = this.endToStart;
                if (i != -1) {
                    this.resolvedLeftToRight = i;
                    obj = 1;
                }
                i = this.endToEnd;
                if (i != -1) {
                    this.resolvedLeftToLeft = i;
                    obj = 1;
                }
                i = this.goneStartMargin;
                if (i != -1) {
                    this.resolveGoneRightMargin = i;
                }
                i = this.goneEndMargin;
                if (i != -1) {
                    this.resolveGoneLeftMargin = i;
                }
                if (obj != null) {
                    this.resolvedHorizontalBias = 1.0f - this.horizontalBias;
                }
                f = this.guidePercent;
                if (f == -1.0f) {
                    i = this.guideBegin;
                    if (i == -1) {
                        i = this.guideEnd;
                        if (i != -1) {
                            this.resolvedGuideBegin = i;
                            this.resolvedGuideEnd = -1;
                            this.resolvedGuidePercent = -1.0f;
                        }
                    } else {
                        this.resolvedGuideEnd = i;
                        this.resolvedGuideBegin = -1;
                        this.resolvedGuidePercent = -1.0f;
                    }
                } else {
                    this.resolvedGuidePercent = 1065353216 - f;
                    this.resolvedGuideBegin = -1;
                    this.resolvedGuideEnd = -1;
                }
            }
            if (this.endToStart == -1) {
            }
        }

        public String getConstraintTag() {
            return this.constraintTag;
        }
    }

    class Measurer implements androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure.Measurer {
        ConstraintLayout layout;

        public Measurer(ConstraintLayout constraintLayout) {
            this.layout = constraintLayout;
        }

        @SuppressLint({"WrongCall"})
        public final void measure(ConstraintWidget constraintWidget, Measure measure) {
            Measurer measurer = this;
            ConstraintWidget constraintWidget2 = constraintWidget;
            Measure measure2 = measure;
            if (constraintWidget2 != null) {
                if (constraintWidget.getVisibility() == 8) {
                    measure2.measuredWidth = 0;
                    measure2.measuredHeight = 0;
                    measure2.measuredBaseline = 0;
                    return;
                }
                Object obj;
                Object obj2;
                Object obj3;
                Object obj4;
                Object obj5;
                Object obj6;
                Object obj7;
                Object obj8;
                View view;
                LayoutParams layoutParams;
                int i;
                int i2;
                int i3;
                int i4;
                boolean z;
                boolean z2;
                int baseline;
                Enum enumR = measure2.horizontalBehavior;
                Enum enumR2 = measure2.verticalBehavior;
                int i5 = measure2.horizontalDimension;
                int i6 = measure2.verticalDimension;
                int paddingTop = measurer.layout.getPaddingTop() + measurer.layout.getPaddingBottom();
                int paddingLeft = measurer.layout.getPaddingLeft() + measurer.layout.getPaddingRight();
                int i7 = AnonymousClass1.$SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintWidget$DimensionBehaviour[enumR.ordinal()];
                if (i7 != 1) {
                    if (i7 == 2) {
                        i5 = ViewGroup.getChildMeasureSpec(measurer.layout.mOnMeasureWidthMeasureSpec, paddingLeft, -2);
                    } else if (i7 == 3) {
                        i5 = ViewGroup.getChildMeasureSpec(measurer.layout.mOnMeasureWidthMeasureSpec, paddingLeft + constraintWidget.getHorizontalMargin(), -1);
                    } else if (i7 != 4) {
                        i5 = 0;
                    } else {
                        i5 = ViewGroup.getChildMeasureSpec(measurer.layout.mOnMeasureWidthMeasureSpec, paddingLeft, -2);
                        obj = constraintWidget2.mMatchConstraintDefaultWidth == 1 ? 1 : null;
                        if (constraintWidget2.mMatchConstraintDefaultWidth != 0 || MeasureSpec.getMode(measurer.layout.mOnMeasureWidthMeasureSpec) == Integer.MIN_VALUE) {
                            i7 = 0;
                        } else {
                            i7 = 0;
                            i5 = MeasureSpec.makeMeasureSpec(0, 0);
                        }
                        if (measure2.useDeprecated && (obj == null || !(obj == null || constraintWidget2.wrapMeasure[r10] == constraintWidget.getWidth()))) {
                            i5 = MeasureSpec.makeMeasureSpec(constraintWidget.getWidth(), 1073741824);
                        }
                    }
                    obj = 1;
                    i7 = AnonymousClass1.$SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintWidget$DimensionBehaviour[enumR2.ordinal()];
                    if (i7 == 1) {
                        if (i7 != 2) {
                            i6 = ViewGroup.getChildMeasureSpec(measurer.layout.mOnMeasureHeightMeasureSpec, paddingTop, -2);
                        } else if (i7 != 3) {
                            i6 = ViewGroup.getChildMeasureSpec(measurer.layout.mOnMeasureHeightMeasureSpec, paddingTop + constraintWidget.getVerticalMargin(), -1);
                        } else if (i7 == 4) {
                            i6 = 0;
                        } else {
                            i6 = ViewGroup.getChildMeasureSpec(measurer.layout.mOnMeasureHeightMeasureSpec, paddingTop, -2);
                            obj2 = constraintWidget2.mMatchConstraintDefaultHeight != 1 ? 1 : null;
                            if (constraintWidget2.mMatchConstraintDefaultHeight == 0 && MeasureSpec.getMode(measurer.layout.mOnMeasureHeightMeasureSpec) != Integer.MIN_VALUE) {
                                i6 = MeasureSpec.makeMeasureSpec(0, 0);
                            }
                            if (measure2.useDeprecated && (obj2 == null || !(obj2 == null || constraintWidget2.wrapMeasure[1] == constraintWidget.getHeight()))) {
                                i6 = MeasureSpec.makeMeasureSpec(constraintWidget.getHeight(), 1073741824);
                            }
                        }
                        obj2 = 1;
                        obj3 = enumR != DimensionBehaviour.MATCH_CONSTRAINT ? 1 : null;
                        obj4 = enumR2 != DimensionBehaviour.MATCH_CONSTRAINT ? 1 : null;
                        if (enumR2 != DimensionBehaviour.MATCH_PARENT) {
                            if (enumR2 != DimensionBehaviour.FIXED) {
                                obj5 = null;
                                if (enumR != DimensionBehaviour.MATCH_PARENT) {
                                    if (enumR != DimensionBehaviour.FIXED) {
                                        obj6 = null;
                                        obj7 = (obj3 != null || constraintWidget2.mDimensionRatio <= 0.0f) ? null : 1;
                                        obj8 = (obj4 != null || constraintWidget2.mDimensionRatio <= 0.0f) ? null : 1;
                                        view = (View) constraintWidget.getCompanionWidget();
                                        layoutParams = (LayoutParams) view.getLayoutParams();
                                        if (!(measure2.useDeprecated || obj3 == null || constraintWidget2.mMatchConstraintDefaultWidth != 0 || obj4 == null)) {
                                            if (constraintWidget2.mMatchConstraintDefaultHeight != 0) {
                                                i = 0;
                                                i2 = 0;
                                                i3 = -1;
                                                i4 = 0;
                                                z = i2 == i3;
                                                if (i4 == measure2.horizontalDimension) {
                                                    if (i == measure2.verticalDimension) {
                                                        z2 = false;
                                                        measure2.measuredNeedsSolverPass = z2;
                                                        if (layoutParams.needsBaseline) {
                                                            z = true;
                                                        }
                                                        if (!(!z || i2 == -1 || constraintWidget.getBaselineDistance() == i2)) {
                                                            measure2.measuredNeedsSolverPass = true;
                                                        }
                                                        measure2.measuredWidth = i4;
                                                        measure2.measuredHeight = i;
                                                        measure2.measuredHasBaseline = z;
                                                        measure2.measuredBaseline = i2;
                                                    }
                                                }
                                                z2 = true;
                                                measure2.measuredNeedsSolverPass = z2;
                                                if (layoutParams.needsBaseline) {
                                                    z = true;
                                                }
                                                measure2.measuredNeedsSolverPass = true;
                                                measure2.measuredWidth = i4;
                                                measure2.measuredHeight = i;
                                                measure2.measuredHasBaseline = z;
                                                measure2.measuredBaseline = i2;
                                            }
                                        }
                                        if ((view instanceof VirtualLayout) || !(constraintWidget2 instanceof VirtualLayout)) {
                                            view.measure(i5, i6);
                                        } else {
                                            ((VirtualLayout) view).onMeasure((VirtualLayout) constraintWidget2, i5, i6);
                                        }
                                        i4 = view.getMeasuredWidth();
                                        i7 = view.getMeasuredHeight();
                                        baseline = view.getBaseline();
                                        if (obj == null) {
                                            constraintWidget2.wrapMeasure[0] = i4;
                                        }
                                        if (obj2 != null) {
                                            constraintWidget2.wrapMeasure[1] = i7;
                                        }
                                        paddingTop = constraintWidget2.mMatchConstraintMinWidth;
                                        paddingTop = paddingTop <= 0 ? Math.max(paddingTop, i4) : i4;
                                        paddingLeft = constraintWidget2.mMatchConstraintMaxWidth;
                                        if (paddingLeft > 0) {
                                            paddingTop = Math.min(paddingLeft, paddingTop);
                                        }
                                        paddingLeft = constraintWidget2.mMatchConstraintMinHeight;
                                        paddingLeft = paddingLeft <= 0 ? Math.max(paddingLeft, i7) : i7;
                                        i = constraintWidget2.mMatchConstraintMaxHeight;
                                        if (i > 0) {
                                            paddingLeft = Math.min(i, paddingLeft);
                                        }
                                        if (obj7 == null && r4 != null) {
                                            paddingTop = (int) ((((float) paddingLeft) * constraintWidget2.mDimensionRatio) + 0.5f);
                                        } else if (!(obj8 == null || r3 == null)) {
                                            paddingLeft = (int) ((((float) paddingTop) / constraintWidget2.mDimensionRatio) + 0.5f);
                                        }
                                        if (i4 == paddingTop) {
                                            if (i7 == paddingLeft) {
                                                i4 = paddingTop;
                                                i = paddingLeft;
                                                i2 = baseline;
                                                i3 = -1;
                                                if (i2 == i3) {
                                                }
                                                if (i4 == measure2.horizontalDimension) {
                                                    if (i == measure2.verticalDimension) {
                                                        z2 = false;
                                                        measure2.measuredNeedsSolverPass = z2;
                                                        if (layoutParams.needsBaseline) {
                                                            z = true;
                                                        }
                                                        measure2.measuredNeedsSolverPass = true;
                                                        measure2.measuredWidth = i4;
                                                        measure2.measuredHeight = i;
                                                        measure2.measuredHasBaseline = z;
                                                        measure2.measuredBaseline = i2;
                                                    }
                                                }
                                                z2 = true;
                                                measure2.measuredNeedsSolverPass = z2;
                                                if (layoutParams.needsBaseline) {
                                                    z = true;
                                                }
                                                measure2.measuredNeedsSolverPass = true;
                                                measure2.measuredWidth = i4;
                                                measure2.measuredHeight = i;
                                                measure2.measuredHasBaseline = z;
                                                measure2.measuredBaseline = i2;
                                            }
                                        }
                                        if (i4 != paddingTop) {
                                            i5 = MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                                        }
                                        if (i7 != paddingLeft) {
                                            i6 = MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
                                        }
                                        view.measure(i5, i6);
                                        i4 = view.getMeasuredWidth();
                                        i = view.getMeasuredHeight();
                                        i2 = view.getBaseline();
                                        i3 = -1;
                                        if (i2 == i3) {
                                        }
                                        if (i4 == measure2.horizontalDimension) {
                                            if (i == measure2.verticalDimension) {
                                                z2 = false;
                                                measure2.measuredNeedsSolverPass = z2;
                                                if (layoutParams.needsBaseline) {
                                                    z = true;
                                                }
                                                measure2.measuredNeedsSolverPass = true;
                                                measure2.measuredWidth = i4;
                                                measure2.measuredHeight = i;
                                                measure2.measuredHasBaseline = z;
                                                measure2.measuredBaseline = i2;
                                            }
                                        }
                                        z2 = true;
                                        measure2.measuredNeedsSolverPass = z2;
                                        if (layoutParams.needsBaseline) {
                                            z = true;
                                        }
                                        measure2.measuredNeedsSolverPass = true;
                                        measure2.measuredWidth = i4;
                                        measure2.measuredHeight = i;
                                        measure2.measuredHasBaseline = z;
                                        measure2.measuredBaseline = i2;
                                    }
                                }
                                obj6 = 1;
                                if (obj3 != null) {
                                }
                                if (obj4 != null) {
                                }
                                view = (View) constraintWidget.getCompanionWidget();
                                layoutParams = (LayoutParams) view.getLayoutParams();
                                if (constraintWidget2.mMatchConstraintDefaultHeight != 0) {
                                    i = 0;
                                    i2 = 0;
                                    i3 = -1;
                                    i4 = 0;
                                    if (i2 == i3) {
                                    }
                                    if (i4 == measure2.horizontalDimension) {
                                        if (i == measure2.verticalDimension) {
                                            z2 = false;
                                            measure2.measuredNeedsSolverPass = z2;
                                            if (layoutParams.needsBaseline) {
                                                z = true;
                                            }
                                            measure2.measuredNeedsSolverPass = true;
                                            measure2.measuredWidth = i4;
                                            measure2.measuredHeight = i;
                                            measure2.measuredHasBaseline = z;
                                            measure2.measuredBaseline = i2;
                                        }
                                    }
                                    z2 = true;
                                    measure2.measuredNeedsSolverPass = z2;
                                    if (layoutParams.needsBaseline) {
                                        z = true;
                                    }
                                    measure2.measuredNeedsSolverPass = true;
                                    measure2.measuredWidth = i4;
                                    measure2.measuredHeight = i;
                                    measure2.measuredHasBaseline = z;
                                    measure2.measuredBaseline = i2;
                                }
                                if (view instanceof VirtualLayout) {
                                }
                                view.measure(i5, i6);
                                i4 = view.getMeasuredWidth();
                                i7 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                                if (obj == null) {
                                    constraintWidget2.wrapMeasure[0] = i4;
                                }
                                if (obj2 != null) {
                                    constraintWidget2.wrapMeasure[1] = i7;
                                }
                                paddingTop = constraintWidget2.mMatchConstraintMinWidth;
                                if (paddingTop <= 0) {
                                }
                                paddingLeft = constraintWidget2.mMatchConstraintMaxWidth;
                                if (paddingLeft > 0) {
                                    paddingTop = Math.min(paddingLeft, paddingTop);
                                }
                                paddingLeft = constraintWidget2.mMatchConstraintMinHeight;
                                if (paddingLeft <= 0) {
                                }
                                i = constraintWidget2.mMatchConstraintMaxHeight;
                                if (i > 0) {
                                    paddingLeft = Math.min(i, paddingLeft);
                                }
                                if (obj7 == null) {
                                }
                                paddingLeft = (int) ((((float) paddingTop) / constraintWidget2.mDimensionRatio) + 0.5f);
                                if (i4 == paddingTop) {
                                    if (i7 == paddingLeft) {
                                        i4 = paddingTop;
                                        i = paddingLeft;
                                        i2 = baseline;
                                        i3 = -1;
                                        if (i2 == i3) {
                                        }
                                        if (i4 == measure2.horizontalDimension) {
                                            if (i == measure2.verticalDimension) {
                                                z2 = false;
                                                measure2.measuredNeedsSolverPass = z2;
                                                if (layoutParams.needsBaseline) {
                                                    z = true;
                                                }
                                                measure2.measuredNeedsSolverPass = true;
                                                measure2.measuredWidth = i4;
                                                measure2.measuredHeight = i;
                                                measure2.measuredHasBaseline = z;
                                                measure2.measuredBaseline = i2;
                                            }
                                        }
                                        z2 = true;
                                        measure2.measuredNeedsSolverPass = z2;
                                        if (layoutParams.needsBaseline) {
                                            z = true;
                                        }
                                        measure2.measuredNeedsSolverPass = true;
                                        measure2.measuredWidth = i4;
                                        measure2.measuredHeight = i;
                                        measure2.measuredHasBaseline = z;
                                        measure2.measuredBaseline = i2;
                                    }
                                }
                                if (i4 != paddingTop) {
                                    i5 = MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                                }
                                if (i7 != paddingLeft) {
                                    i6 = MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
                                }
                                view.measure(i5, i6);
                                i4 = view.getMeasuredWidth();
                                i = view.getMeasuredHeight();
                                i2 = view.getBaseline();
                                i3 = -1;
                                if (i2 == i3) {
                                }
                                if (i4 == measure2.horizontalDimension) {
                                    if (i == measure2.verticalDimension) {
                                        z2 = false;
                                        measure2.measuredNeedsSolverPass = z2;
                                        if (layoutParams.needsBaseline) {
                                            z = true;
                                        }
                                        measure2.measuredNeedsSolverPass = true;
                                        measure2.measuredWidth = i4;
                                        measure2.measuredHeight = i;
                                        measure2.measuredHasBaseline = z;
                                        measure2.measuredBaseline = i2;
                                    }
                                }
                                z2 = true;
                                measure2.measuredNeedsSolverPass = z2;
                                if (layoutParams.needsBaseline) {
                                    z = true;
                                }
                                measure2.measuredNeedsSolverPass = true;
                                measure2.measuredWidth = i4;
                                measure2.measuredHeight = i;
                                measure2.measuredHasBaseline = z;
                                measure2.measuredBaseline = i2;
                            }
                        }
                        obj5 = 1;
                        if (enumR != DimensionBehaviour.MATCH_PARENT) {
                            if (enumR != DimensionBehaviour.FIXED) {
                                obj6 = null;
                                if (obj3 != null) {
                                }
                                if (obj4 != null) {
                                }
                                view = (View) constraintWidget.getCompanionWidget();
                                layoutParams = (LayoutParams) view.getLayoutParams();
                                if (constraintWidget2.mMatchConstraintDefaultHeight != 0) {
                                    if (view instanceof VirtualLayout) {
                                    }
                                    view.measure(i5, i6);
                                    i4 = view.getMeasuredWidth();
                                    i7 = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                    if (obj == null) {
                                        constraintWidget2.wrapMeasure[0] = i4;
                                    }
                                    if (obj2 != null) {
                                        constraintWidget2.wrapMeasure[1] = i7;
                                    }
                                    paddingTop = constraintWidget2.mMatchConstraintMinWidth;
                                    if (paddingTop <= 0) {
                                    }
                                    paddingLeft = constraintWidget2.mMatchConstraintMaxWidth;
                                    if (paddingLeft > 0) {
                                        paddingTop = Math.min(paddingLeft, paddingTop);
                                    }
                                    paddingLeft = constraintWidget2.mMatchConstraintMinHeight;
                                    if (paddingLeft <= 0) {
                                    }
                                    i = constraintWidget2.mMatchConstraintMaxHeight;
                                    if (i > 0) {
                                        paddingLeft = Math.min(i, paddingLeft);
                                    }
                                    if (obj7 == null) {
                                    }
                                    paddingLeft = (int) ((((float) paddingTop) / constraintWidget2.mDimensionRatio) + 0.5f);
                                    if (i4 == paddingTop) {
                                        if (i7 == paddingLeft) {
                                            i4 = paddingTop;
                                            i = paddingLeft;
                                            i2 = baseline;
                                            i3 = -1;
                                            if (i2 == i3) {
                                            }
                                            if (i4 == measure2.horizontalDimension) {
                                                if (i == measure2.verticalDimension) {
                                                    z2 = false;
                                                    measure2.measuredNeedsSolverPass = z2;
                                                    if (layoutParams.needsBaseline) {
                                                        z = true;
                                                    }
                                                    measure2.measuredNeedsSolverPass = true;
                                                    measure2.measuredWidth = i4;
                                                    measure2.measuredHeight = i;
                                                    measure2.measuredHasBaseline = z;
                                                    measure2.measuredBaseline = i2;
                                                }
                                            }
                                            z2 = true;
                                            measure2.measuredNeedsSolverPass = z2;
                                            if (layoutParams.needsBaseline) {
                                                z = true;
                                            }
                                            measure2.measuredNeedsSolverPass = true;
                                            measure2.measuredWidth = i4;
                                            measure2.measuredHeight = i;
                                            measure2.measuredHasBaseline = z;
                                            measure2.measuredBaseline = i2;
                                        }
                                    }
                                    if (i4 != paddingTop) {
                                        i5 = MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                                    }
                                    if (i7 != paddingLeft) {
                                        i6 = MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
                                    }
                                    view.measure(i5, i6);
                                    i4 = view.getMeasuredWidth();
                                    i = view.getMeasuredHeight();
                                    i2 = view.getBaseline();
                                    i3 = -1;
                                    if (i2 == i3) {
                                    }
                                    if (i4 == measure2.horizontalDimension) {
                                        if (i == measure2.verticalDimension) {
                                            z2 = false;
                                            measure2.measuredNeedsSolverPass = z2;
                                            if (layoutParams.needsBaseline) {
                                                z = true;
                                            }
                                            measure2.measuredNeedsSolverPass = true;
                                            measure2.measuredWidth = i4;
                                            measure2.measuredHeight = i;
                                            measure2.measuredHasBaseline = z;
                                            measure2.measuredBaseline = i2;
                                        }
                                    }
                                    z2 = true;
                                    measure2.measuredNeedsSolverPass = z2;
                                    if (layoutParams.needsBaseline) {
                                        z = true;
                                    }
                                    measure2.measuredNeedsSolverPass = true;
                                    measure2.measuredWidth = i4;
                                    measure2.measuredHeight = i;
                                    measure2.measuredHasBaseline = z;
                                    measure2.measuredBaseline = i2;
                                }
                                i = 0;
                                i2 = 0;
                                i3 = -1;
                                i4 = 0;
                                if (i2 == i3) {
                                }
                                if (i4 == measure2.horizontalDimension) {
                                    if (i == measure2.verticalDimension) {
                                        z2 = false;
                                        measure2.measuredNeedsSolverPass = z2;
                                        if (layoutParams.needsBaseline) {
                                            z = true;
                                        }
                                        measure2.measuredNeedsSolverPass = true;
                                        measure2.measuredWidth = i4;
                                        measure2.measuredHeight = i;
                                        measure2.measuredHasBaseline = z;
                                        measure2.measuredBaseline = i2;
                                    }
                                }
                                z2 = true;
                                measure2.measuredNeedsSolverPass = z2;
                                if (layoutParams.needsBaseline) {
                                    z = true;
                                }
                                measure2.measuredNeedsSolverPass = true;
                                measure2.measuredWidth = i4;
                                measure2.measuredHeight = i;
                                measure2.measuredHasBaseline = z;
                                measure2.measuredBaseline = i2;
                            }
                        }
                        obj6 = 1;
                        if (obj3 != null) {
                        }
                        if (obj4 != null) {
                        }
                        view = (View) constraintWidget.getCompanionWidget();
                        layoutParams = (LayoutParams) view.getLayoutParams();
                        if (constraintWidget2.mMatchConstraintDefaultHeight != 0) {
                            i = 0;
                            i2 = 0;
                            i3 = -1;
                            i4 = 0;
                            if (i2 == i3) {
                            }
                            if (i4 == measure2.horizontalDimension) {
                                if (i == measure2.verticalDimension) {
                                    z2 = false;
                                    measure2.measuredNeedsSolverPass = z2;
                                    if (layoutParams.needsBaseline) {
                                        z = true;
                                    }
                                    measure2.measuredNeedsSolverPass = true;
                                    measure2.measuredWidth = i4;
                                    measure2.measuredHeight = i;
                                    measure2.measuredHasBaseline = z;
                                    measure2.measuredBaseline = i2;
                                }
                            }
                            z2 = true;
                            measure2.measuredNeedsSolverPass = z2;
                            if (layoutParams.needsBaseline) {
                                z = true;
                            }
                            measure2.measuredNeedsSolverPass = true;
                            measure2.measuredWidth = i4;
                            measure2.measuredHeight = i;
                            measure2.measuredHasBaseline = z;
                            measure2.measuredBaseline = i2;
                        }
                        if (view instanceof VirtualLayout) {
                        }
                        view.measure(i5, i6);
                        i4 = view.getMeasuredWidth();
                        i7 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                        if (obj == null) {
                            constraintWidget2.wrapMeasure[0] = i4;
                        }
                        if (obj2 != null) {
                            constraintWidget2.wrapMeasure[1] = i7;
                        }
                        paddingTop = constraintWidget2.mMatchConstraintMinWidth;
                        if (paddingTop <= 0) {
                        }
                        paddingLeft = constraintWidget2.mMatchConstraintMaxWidth;
                        if (paddingLeft > 0) {
                            paddingTop = Math.min(paddingLeft, paddingTop);
                        }
                        paddingLeft = constraintWidget2.mMatchConstraintMinHeight;
                        if (paddingLeft <= 0) {
                        }
                        i = constraintWidget2.mMatchConstraintMaxHeight;
                        if (i > 0) {
                            paddingLeft = Math.min(i, paddingLeft);
                        }
                        if (obj7 == null) {
                        }
                        paddingLeft = (int) ((((float) paddingTop) / constraintWidget2.mDimensionRatio) + 0.5f);
                        if (i4 == paddingTop) {
                            if (i7 == paddingLeft) {
                                i4 = paddingTop;
                                i = paddingLeft;
                                i2 = baseline;
                                i3 = -1;
                                if (i2 == i3) {
                                }
                                if (i4 == measure2.horizontalDimension) {
                                    if (i == measure2.verticalDimension) {
                                        z2 = false;
                                        measure2.measuredNeedsSolverPass = z2;
                                        if (layoutParams.needsBaseline) {
                                            z = true;
                                        }
                                        measure2.measuredNeedsSolverPass = true;
                                        measure2.measuredWidth = i4;
                                        measure2.measuredHeight = i;
                                        measure2.measuredHasBaseline = z;
                                        measure2.measuredBaseline = i2;
                                    }
                                }
                                z2 = true;
                                measure2.measuredNeedsSolverPass = z2;
                                if (layoutParams.needsBaseline) {
                                    z = true;
                                }
                                measure2.measuredNeedsSolverPass = true;
                                measure2.measuredWidth = i4;
                                measure2.measuredHeight = i;
                                measure2.measuredHasBaseline = z;
                                measure2.measuredBaseline = i2;
                            }
                        }
                        if (i4 != paddingTop) {
                            i5 = MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                        }
                        if (i7 != paddingLeft) {
                            i6 = MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
                        }
                        view.measure(i5, i6);
                        i4 = view.getMeasuredWidth();
                        i = view.getMeasuredHeight();
                        i2 = view.getBaseline();
                        i3 = -1;
                        if (i2 == i3) {
                        }
                        if (i4 == measure2.horizontalDimension) {
                            if (i == measure2.verticalDimension) {
                                z2 = false;
                                measure2.measuredNeedsSolverPass = z2;
                                if (layoutParams.needsBaseline) {
                                    z = true;
                                }
                                measure2.measuredNeedsSolverPass = true;
                                measure2.measuredWidth = i4;
                                measure2.measuredHeight = i;
                                measure2.measuredHasBaseline = z;
                                measure2.measuredBaseline = i2;
                            }
                        }
                        z2 = true;
                        measure2.measuredNeedsSolverPass = z2;
                        if (layoutParams.needsBaseline) {
                            z = true;
                        }
                        measure2.measuredNeedsSolverPass = true;
                        measure2.measuredWidth = i4;
                        measure2.measuredHeight = i;
                        measure2.measuredHasBaseline = z;
                        measure2.measuredBaseline = i2;
                    }
                    i6 = MeasureSpec.makeMeasureSpec(i6, 1073741824);
                    obj2 = null;
                    if (enumR != DimensionBehaviour.MATCH_CONSTRAINT) {
                    }
                    if (enumR2 != DimensionBehaviour.MATCH_CONSTRAINT) {
                    }
                    if (enumR2 != DimensionBehaviour.MATCH_PARENT) {
                        if (enumR2 != DimensionBehaviour.FIXED) {
                            obj5 = null;
                            if (enumR != DimensionBehaviour.MATCH_PARENT) {
                                if (enumR != DimensionBehaviour.FIXED) {
                                    obj6 = null;
                                    if (obj3 != null) {
                                    }
                                    if (obj4 != null) {
                                    }
                                    view = (View) constraintWidget.getCompanionWidget();
                                    layoutParams = (LayoutParams) view.getLayoutParams();
                                    if (constraintWidget2.mMatchConstraintDefaultHeight != 0) {
                                        if (view instanceof VirtualLayout) {
                                        }
                                        view.measure(i5, i6);
                                        i4 = view.getMeasuredWidth();
                                        i7 = view.getMeasuredHeight();
                                        baseline = view.getBaseline();
                                        if (obj == null) {
                                            constraintWidget2.wrapMeasure[0] = i4;
                                        }
                                        if (obj2 != null) {
                                            constraintWidget2.wrapMeasure[1] = i7;
                                        }
                                        paddingTop = constraintWidget2.mMatchConstraintMinWidth;
                                        if (paddingTop <= 0) {
                                        }
                                        paddingLeft = constraintWidget2.mMatchConstraintMaxWidth;
                                        if (paddingLeft > 0) {
                                            paddingTop = Math.min(paddingLeft, paddingTop);
                                        }
                                        paddingLeft = constraintWidget2.mMatchConstraintMinHeight;
                                        if (paddingLeft <= 0) {
                                        }
                                        i = constraintWidget2.mMatchConstraintMaxHeight;
                                        if (i > 0) {
                                            paddingLeft = Math.min(i, paddingLeft);
                                        }
                                        if (obj7 == null) {
                                        }
                                        paddingLeft = (int) ((((float) paddingTop) / constraintWidget2.mDimensionRatio) + 0.5f);
                                        if (i4 == paddingTop) {
                                            if (i7 == paddingLeft) {
                                                i4 = paddingTop;
                                                i = paddingLeft;
                                                i2 = baseline;
                                                i3 = -1;
                                                if (i2 == i3) {
                                                }
                                                if (i4 == measure2.horizontalDimension) {
                                                    if (i == measure2.verticalDimension) {
                                                        z2 = false;
                                                        measure2.measuredNeedsSolverPass = z2;
                                                        if (layoutParams.needsBaseline) {
                                                            z = true;
                                                        }
                                                        measure2.measuredNeedsSolverPass = true;
                                                        measure2.measuredWidth = i4;
                                                        measure2.measuredHeight = i;
                                                        measure2.measuredHasBaseline = z;
                                                        measure2.measuredBaseline = i2;
                                                    }
                                                }
                                                z2 = true;
                                                measure2.measuredNeedsSolverPass = z2;
                                                if (layoutParams.needsBaseline) {
                                                    z = true;
                                                }
                                                measure2.measuredNeedsSolverPass = true;
                                                measure2.measuredWidth = i4;
                                                measure2.measuredHeight = i;
                                                measure2.measuredHasBaseline = z;
                                                measure2.measuredBaseline = i2;
                                            }
                                        }
                                        if (i4 != paddingTop) {
                                            i5 = MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                                        }
                                        if (i7 != paddingLeft) {
                                            i6 = MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
                                        }
                                        view.measure(i5, i6);
                                        i4 = view.getMeasuredWidth();
                                        i = view.getMeasuredHeight();
                                        i2 = view.getBaseline();
                                        i3 = -1;
                                        if (i2 == i3) {
                                        }
                                        if (i4 == measure2.horizontalDimension) {
                                            if (i == measure2.verticalDimension) {
                                                z2 = false;
                                                measure2.measuredNeedsSolverPass = z2;
                                                if (layoutParams.needsBaseline) {
                                                    z = true;
                                                }
                                                measure2.measuredNeedsSolverPass = true;
                                                measure2.measuredWidth = i4;
                                                measure2.measuredHeight = i;
                                                measure2.measuredHasBaseline = z;
                                                measure2.measuredBaseline = i2;
                                            }
                                        }
                                        z2 = true;
                                        measure2.measuredNeedsSolverPass = z2;
                                        if (layoutParams.needsBaseline) {
                                            z = true;
                                        }
                                        measure2.measuredNeedsSolverPass = true;
                                        measure2.measuredWidth = i4;
                                        measure2.measuredHeight = i;
                                        measure2.measuredHasBaseline = z;
                                        measure2.measuredBaseline = i2;
                                    }
                                    i = 0;
                                    i2 = 0;
                                    i3 = -1;
                                    i4 = 0;
                                    if (i2 == i3) {
                                    }
                                    if (i4 == measure2.horizontalDimension) {
                                        if (i == measure2.verticalDimension) {
                                            z2 = false;
                                            measure2.measuredNeedsSolverPass = z2;
                                            if (layoutParams.needsBaseline) {
                                                z = true;
                                            }
                                            measure2.measuredNeedsSolverPass = true;
                                            measure2.measuredWidth = i4;
                                            measure2.measuredHeight = i;
                                            measure2.measuredHasBaseline = z;
                                            measure2.measuredBaseline = i2;
                                        }
                                    }
                                    z2 = true;
                                    measure2.measuredNeedsSolverPass = z2;
                                    if (layoutParams.needsBaseline) {
                                        z = true;
                                    }
                                    measure2.measuredNeedsSolverPass = true;
                                    measure2.measuredWidth = i4;
                                    measure2.measuredHeight = i;
                                    measure2.measuredHasBaseline = z;
                                    measure2.measuredBaseline = i2;
                                }
                            }
                            obj6 = 1;
                            if (obj3 != null) {
                            }
                            if (obj4 != null) {
                            }
                            view = (View) constraintWidget.getCompanionWidget();
                            layoutParams = (LayoutParams) view.getLayoutParams();
                            if (constraintWidget2.mMatchConstraintDefaultHeight != 0) {
                                i = 0;
                                i2 = 0;
                                i3 = -1;
                                i4 = 0;
                                if (i2 == i3) {
                                }
                                if (i4 == measure2.horizontalDimension) {
                                    if (i == measure2.verticalDimension) {
                                        z2 = false;
                                        measure2.measuredNeedsSolverPass = z2;
                                        if (layoutParams.needsBaseline) {
                                            z = true;
                                        }
                                        measure2.measuredNeedsSolverPass = true;
                                        measure2.measuredWidth = i4;
                                        measure2.measuredHeight = i;
                                        measure2.measuredHasBaseline = z;
                                        measure2.measuredBaseline = i2;
                                    }
                                }
                                z2 = true;
                                measure2.measuredNeedsSolverPass = z2;
                                if (layoutParams.needsBaseline) {
                                    z = true;
                                }
                                measure2.measuredNeedsSolverPass = true;
                                measure2.measuredWidth = i4;
                                measure2.measuredHeight = i;
                                measure2.measuredHasBaseline = z;
                                measure2.measuredBaseline = i2;
                            }
                            if (view instanceof VirtualLayout) {
                            }
                            view.measure(i5, i6);
                            i4 = view.getMeasuredWidth();
                            i7 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                            if (obj == null) {
                                constraintWidget2.wrapMeasure[0] = i4;
                            }
                            if (obj2 != null) {
                                constraintWidget2.wrapMeasure[1] = i7;
                            }
                            paddingTop = constraintWidget2.mMatchConstraintMinWidth;
                            if (paddingTop <= 0) {
                            }
                            paddingLeft = constraintWidget2.mMatchConstraintMaxWidth;
                            if (paddingLeft > 0) {
                                paddingTop = Math.min(paddingLeft, paddingTop);
                            }
                            paddingLeft = constraintWidget2.mMatchConstraintMinHeight;
                            if (paddingLeft <= 0) {
                            }
                            i = constraintWidget2.mMatchConstraintMaxHeight;
                            if (i > 0) {
                                paddingLeft = Math.min(i, paddingLeft);
                            }
                            if (obj7 == null) {
                            }
                            paddingLeft = (int) ((((float) paddingTop) / constraintWidget2.mDimensionRatio) + 0.5f);
                            if (i4 == paddingTop) {
                                if (i7 == paddingLeft) {
                                    i4 = paddingTop;
                                    i = paddingLeft;
                                    i2 = baseline;
                                    i3 = -1;
                                    if (i2 == i3) {
                                    }
                                    if (i4 == measure2.horizontalDimension) {
                                        if (i == measure2.verticalDimension) {
                                            z2 = false;
                                            measure2.measuredNeedsSolverPass = z2;
                                            if (layoutParams.needsBaseline) {
                                                z = true;
                                            }
                                            measure2.measuredNeedsSolverPass = true;
                                            measure2.measuredWidth = i4;
                                            measure2.measuredHeight = i;
                                            measure2.measuredHasBaseline = z;
                                            measure2.measuredBaseline = i2;
                                        }
                                    }
                                    z2 = true;
                                    measure2.measuredNeedsSolverPass = z2;
                                    if (layoutParams.needsBaseline) {
                                        z = true;
                                    }
                                    measure2.measuredNeedsSolverPass = true;
                                    measure2.measuredWidth = i4;
                                    measure2.measuredHeight = i;
                                    measure2.measuredHasBaseline = z;
                                    measure2.measuredBaseline = i2;
                                }
                            }
                            if (i4 != paddingTop) {
                                i5 = MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                            }
                            if (i7 != paddingLeft) {
                                i6 = MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
                            }
                            view.measure(i5, i6);
                            i4 = view.getMeasuredWidth();
                            i = view.getMeasuredHeight();
                            i2 = view.getBaseline();
                            i3 = -1;
                            if (i2 == i3) {
                            }
                            if (i4 == measure2.horizontalDimension) {
                                if (i == measure2.verticalDimension) {
                                    z2 = false;
                                    measure2.measuredNeedsSolverPass = z2;
                                    if (layoutParams.needsBaseline) {
                                        z = true;
                                    }
                                    measure2.measuredNeedsSolverPass = true;
                                    measure2.measuredWidth = i4;
                                    measure2.measuredHeight = i;
                                    measure2.measuredHasBaseline = z;
                                    measure2.measuredBaseline = i2;
                                }
                            }
                            z2 = true;
                            measure2.measuredNeedsSolverPass = z2;
                            if (layoutParams.needsBaseline) {
                                z = true;
                            }
                            measure2.measuredNeedsSolverPass = true;
                            measure2.measuredWidth = i4;
                            measure2.measuredHeight = i;
                            measure2.measuredHasBaseline = z;
                            measure2.measuredBaseline = i2;
                        }
                    }
                    obj5 = 1;
                    if (enumR != DimensionBehaviour.MATCH_PARENT) {
                        if (enumR != DimensionBehaviour.FIXED) {
                            obj6 = null;
                            if (obj3 != null) {
                            }
                            if (obj4 != null) {
                            }
                            view = (View) constraintWidget.getCompanionWidget();
                            layoutParams = (LayoutParams) view.getLayoutParams();
                            if (constraintWidget2.mMatchConstraintDefaultHeight != 0) {
                                if (view instanceof VirtualLayout) {
                                }
                                view.measure(i5, i6);
                                i4 = view.getMeasuredWidth();
                                i7 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                                if (obj == null) {
                                    constraintWidget2.wrapMeasure[0] = i4;
                                }
                                if (obj2 != null) {
                                    constraintWidget2.wrapMeasure[1] = i7;
                                }
                                paddingTop = constraintWidget2.mMatchConstraintMinWidth;
                                if (paddingTop <= 0) {
                                }
                                paddingLeft = constraintWidget2.mMatchConstraintMaxWidth;
                                if (paddingLeft > 0) {
                                    paddingTop = Math.min(paddingLeft, paddingTop);
                                }
                                paddingLeft = constraintWidget2.mMatchConstraintMinHeight;
                                if (paddingLeft <= 0) {
                                }
                                i = constraintWidget2.mMatchConstraintMaxHeight;
                                if (i > 0) {
                                    paddingLeft = Math.min(i, paddingLeft);
                                }
                                if (obj7 == null) {
                                }
                                paddingLeft = (int) ((((float) paddingTop) / constraintWidget2.mDimensionRatio) + 0.5f);
                                if (i4 == paddingTop) {
                                    if (i7 == paddingLeft) {
                                        i4 = paddingTop;
                                        i = paddingLeft;
                                        i2 = baseline;
                                        i3 = -1;
                                        if (i2 == i3) {
                                        }
                                        if (i4 == measure2.horizontalDimension) {
                                            if (i == measure2.verticalDimension) {
                                                z2 = false;
                                                measure2.measuredNeedsSolverPass = z2;
                                                if (layoutParams.needsBaseline) {
                                                    z = true;
                                                }
                                                measure2.measuredNeedsSolverPass = true;
                                                measure2.measuredWidth = i4;
                                                measure2.measuredHeight = i;
                                                measure2.measuredHasBaseline = z;
                                                measure2.measuredBaseline = i2;
                                            }
                                        }
                                        z2 = true;
                                        measure2.measuredNeedsSolverPass = z2;
                                        if (layoutParams.needsBaseline) {
                                            z = true;
                                        }
                                        measure2.measuredNeedsSolverPass = true;
                                        measure2.measuredWidth = i4;
                                        measure2.measuredHeight = i;
                                        measure2.measuredHasBaseline = z;
                                        measure2.measuredBaseline = i2;
                                    }
                                }
                                if (i4 != paddingTop) {
                                    i5 = MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                                }
                                if (i7 != paddingLeft) {
                                    i6 = MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
                                }
                                view.measure(i5, i6);
                                i4 = view.getMeasuredWidth();
                                i = view.getMeasuredHeight();
                                i2 = view.getBaseline();
                                i3 = -1;
                                if (i2 == i3) {
                                }
                                if (i4 == measure2.horizontalDimension) {
                                    if (i == measure2.verticalDimension) {
                                        z2 = false;
                                        measure2.measuredNeedsSolverPass = z2;
                                        if (layoutParams.needsBaseline) {
                                            z = true;
                                        }
                                        measure2.measuredNeedsSolverPass = true;
                                        measure2.measuredWidth = i4;
                                        measure2.measuredHeight = i;
                                        measure2.measuredHasBaseline = z;
                                        measure2.measuredBaseline = i2;
                                    }
                                }
                                z2 = true;
                                measure2.measuredNeedsSolverPass = z2;
                                if (layoutParams.needsBaseline) {
                                    z = true;
                                }
                                measure2.measuredNeedsSolverPass = true;
                                measure2.measuredWidth = i4;
                                measure2.measuredHeight = i;
                                measure2.measuredHasBaseline = z;
                                measure2.measuredBaseline = i2;
                            }
                            i = 0;
                            i2 = 0;
                            i3 = -1;
                            i4 = 0;
                            if (i2 == i3) {
                            }
                            if (i4 == measure2.horizontalDimension) {
                                if (i == measure2.verticalDimension) {
                                    z2 = false;
                                    measure2.measuredNeedsSolverPass = z2;
                                    if (layoutParams.needsBaseline) {
                                        z = true;
                                    }
                                    measure2.measuredNeedsSolverPass = true;
                                    measure2.measuredWidth = i4;
                                    measure2.measuredHeight = i;
                                    measure2.measuredHasBaseline = z;
                                    measure2.measuredBaseline = i2;
                                }
                            }
                            z2 = true;
                            measure2.measuredNeedsSolverPass = z2;
                            if (layoutParams.needsBaseline) {
                                z = true;
                            }
                            measure2.measuredNeedsSolverPass = true;
                            measure2.measuredWidth = i4;
                            measure2.measuredHeight = i;
                            measure2.measuredHasBaseline = z;
                            measure2.measuredBaseline = i2;
                        }
                    }
                    obj6 = 1;
                    if (obj3 != null) {
                    }
                    if (obj4 != null) {
                    }
                    view = (View) constraintWidget.getCompanionWidget();
                    layoutParams = (LayoutParams) view.getLayoutParams();
                    if (constraintWidget2.mMatchConstraintDefaultHeight != 0) {
                        i = 0;
                        i2 = 0;
                        i3 = -1;
                        i4 = 0;
                        if (i2 == i3) {
                        }
                        if (i4 == measure2.horizontalDimension) {
                            if (i == measure2.verticalDimension) {
                                z2 = false;
                                measure2.measuredNeedsSolverPass = z2;
                                if (layoutParams.needsBaseline) {
                                    z = true;
                                }
                                measure2.measuredNeedsSolverPass = true;
                                measure2.measuredWidth = i4;
                                measure2.measuredHeight = i;
                                measure2.measuredHasBaseline = z;
                                measure2.measuredBaseline = i2;
                            }
                        }
                        z2 = true;
                        measure2.measuredNeedsSolverPass = z2;
                        if (layoutParams.needsBaseline) {
                            z = true;
                        }
                        measure2.measuredNeedsSolverPass = true;
                        measure2.measuredWidth = i4;
                        measure2.measuredHeight = i;
                        measure2.measuredHasBaseline = z;
                        measure2.measuredBaseline = i2;
                    }
                    if (view instanceof VirtualLayout) {
                    }
                    view.measure(i5, i6);
                    i4 = view.getMeasuredWidth();
                    i7 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    if (obj == null) {
                        constraintWidget2.wrapMeasure[0] = i4;
                    }
                    if (obj2 != null) {
                        constraintWidget2.wrapMeasure[1] = i7;
                    }
                    paddingTop = constraintWidget2.mMatchConstraintMinWidth;
                    if (paddingTop <= 0) {
                    }
                    paddingLeft = constraintWidget2.mMatchConstraintMaxWidth;
                    if (paddingLeft > 0) {
                        paddingTop = Math.min(paddingLeft, paddingTop);
                    }
                    paddingLeft = constraintWidget2.mMatchConstraintMinHeight;
                    if (paddingLeft <= 0) {
                    }
                    i = constraintWidget2.mMatchConstraintMaxHeight;
                    if (i > 0) {
                        paddingLeft = Math.min(i, paddingLeft);
                    }
                    if (obj7 == null) {
                    }
                    paddingLeft = (int) ((((float) paddingTop) / constraintWidget2.mDimensionRatio) + 0.5f);
                    if (i4 == paddingTop) {
                        if (i7 == paddingLeft) {
                            i4 = paddingTop;
                            i = paddingLeft;
                            i2 = baseline;
                            i3 = -1;
                            if (i2 == i3) {
                            }
                            if (i4 == measure2.horizontalDimension) {
                                if (i == measure2.verticalDimension) {
                                    z2 = false;
                                    measure2.measuredNeedsSolverPass = z2;
                                    if (layoutParams.needsBaseline) {
                                        z = true;
                                    }
                                    measure2.measuredNeedsSolverPass = true;
                                    measure2.measuredWidth = i4;
                                    measure2.measuredHeight = i;
                                    measure2.measuredHasBaseline = z;
                                    measure2.measuredBaseline = i2;
                                }
                            }
                            z2 = true;
                            measure2.measuredNeedsSolverPass = z2;
                            if (layoutParams.needsBaseline) {
                                z = true;
                            }
                            measure2.measuredNeedsSolverPass = true;
                            measure2.measuredWidth = i4;
                            measure2.measuredHeight = i;
                            measure2.measuredHasBaseline = z;
                            measure2.measuredBaseline = i2;
                        }
                    }
                    if (i4 != paddingTop) {
                        i5 = MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                    }
                    if (i7 != paddingLeft) {
                        i6 = MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
                    }
                    view.measure(i5, i6);
                    i4 = view.getMeasuredWidth();
                    i = view.getMeasuredHeight();
                    i2 = view.getBaseline();
                    i3 = -1;
                    if (i2 == i3) {
                    }
                    if (i4 == measure2.horizontalDimension) {
                        if (i == measure2.verticalDimension) {
                            z2 = false;
                            measure2.measuredNeedsSolverPass = z2;
                            if (layoutParams.needsBaseline) {
                                z = true;
                            }
                            measure2.measuredNeedsSolverPass = true;
                            measure2.measuredWidth = i4;
                            measure2.measuredHeight = i;
                            measure2.measuredHasBaseline = z;
                            measure2.measuredBaseline = i2;
                        }
                    }
                    z2 = true;
                    measure2.measuredNeedsSolverPass = z2;
                    if (layoutParams.needsBaseline) {
                        z = true;
                    }
                    measure2.measuredNeedsSolverPass = true;
                    measure2.measuredWidth = i4;
                    measure2.measuredHeight = i;
                    measure2.measuredHasBaseline = z;
                    measure2.measuredBaseline = i2;
                }
                i5 = MeasureSpec.makeMeasureSpec(i5, 1073741824);
                obj = null;
                i7 = AnonymousClass1.$SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintWidget$DimensionBehaviour[enumR2.ordinal()];
                if (i7 == 1) {
                    i6 = MeasureSpec.makeMeasureSpec(i6, 1073741824);
                } else {
                    if (i7 != 2) {
                        i6 = ViewGroup.getChildMeasureSpec(measurer.layout.mOnMeasureHeightMeasureSpec, paddingTop, -2);
                    } else if (i7 != 3) {
                        i6 = ViewGroup.getChildMeasureSpec(measurer.layout.mOnMeasureHeightMeasureSpec, paddingTop + constraintWidget.getVerticalMargin(), -1);
                    } else if (i7 == 4) {
                        i6 = ViewGroup.getChildMeasureSpec(measurer.layout.mOnMeasureHeightMeasureSpec, paddingTop, -2);
                        if (constraintWidget2.mMatchConstraintDefaultHeight != 1) {
                        }
                        i6 = MeasureSpec.makeMeasureSpec(0, 0);
                        i6 = MeasureSpec.makeMeasureSpec(constraintWidget.getHeight(), 1073741824);
                    } else {
                        i6 = 0;
                    }
                    obj2 = 1;
                    if (enumR != DimensionBehaviour.MATCH_CONSTRAINT) {
                    }
                    if (enumR2 != DimensionBehaviour.MATCH_CONSTRAINT) {
                    }
                    if (enumR2 != DimensionBehaviour.MATCH_PARENT) {
                        if (enumR2 != DimensionBehaviour.FIXED) {
                            obj5 = null;
                            if (enumR != DimensionBehaviour.MATCH_PARENT) {
                                if (enumR != DimensionBehaviour.FIXED) {
                                    obj6 = null;
                                    if (obj3 != null) {
                                    }
                                    if (obj4 != null) {
                                    }
                                    view = (View) constraintWidget.getCompanionWidget();
                                    layoutParams = (LayoutParams) view.getLayoutParams();
                                    if (constraintWidget2.mMatchConstraintDefaultHeight != 0) {
                                        if (view instanceof VirtualLayout) {
                                        }
                                        view.measure(i5, i6);
                                        i4 = view.getMeasuredWidth();
                                        i7 = view.getMeasuredHeight();
                                        baseline = view.getBaseline();
                                        if (obj == null) {
                                            constraintWidget2.wrapMeasure[0] = i4;
                                        }
                                        if (obj2 != null) {
                                            constraintWidget2.wrapMeasure[1] = i7;
                                        }
                                        paddingTop = constraintWidget2.mMatchConstraintMinWidth;
                                        if (paddingTop <= 0) {
                                        }
                                        paddingLeft = constraintWidget2.mMatchConstraintMaxWidth;
                                        if (paddingLeft > 0) {
                                            paddingTop = Math.min(paddingLeft, paddingTop);
                                        }
                                        paddingLeft = constraintWidget2.mMatchConstraintMinHeight;
                                        if (paddingLeft <= 0) {
                                        }
                                        i = constraintWidget2.mMatchConstraintMaxHeight;
                                        if (i > 0) {
                                            paddingLeft = Math.min(i, paddingLeft);
                                        }
                                        if (obj7 == null) {
                                        }
                                        paddingLeft = (int) ((((float) paddingTop) / constraintWidget2.mDimensionRatio) + 0.5f);
                                        if (i4 == paddingTop) {
                                            if (i7 == paddingLeft) {
                                                i4 = paddingTop;
                                                i = paddingLeft;
                                                i2 = baseline;
                                                i3 = -1;
                                                if (i2 == i3) {
                                                }
                                                if (i4 == measure2.horizontalDimension) {
                                                    if (i == measure2.verticalDimension) {
                                                        z2 = false;
                                                        measure2.measuredNeedsSolverPass = z2;
                                                        if (layoutParams.needsBaseline) {
                                                            z = true;
                                                        }
                                                        measure2.measuredNeedsSolverPass = true;
                                                        measure2.measuredWidth = i4;
                                                        measure2.measuredHeight = i;
                                                        measure2.measuredHasBaseline = z;
                                                        measure2.measuredBaseline = i2;
                                                    }
                                                }
                                                z2 = true;
                                                measure2.measuredNeedsSolverPass = z2;
                                                if (layoutParams.needsBaseline) {
                                                    z = true;
                                                }
                                                measure2.measuredNeedsSolverPass = true;
                                                measure2.measuredWidth = i4;
                                                measure2.measuredHeight = i;
                                                measure2.measuredHasBaseline = z;
                                                measure2.measuredBaseline = i2;
                                            }
                                        }
                                        if (i4 != paddingTop) {
                                            i5 = MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                                        }
                                        if (i7 != paddingLeft) {
                                            i6 = MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
                                        }
                                        view.measure(i5, i6);
                                        i4 = view.getMeasuredWidth();
                                        i = view.getMeasuredHeight();
                                        i2 = view.getBaseline();
                                        i3 = -1;
                                        if (i2 == i3) {
                                        }
                                        if (i4 == measure2.horizontalDimension) {
                                            if (i == measure2.verticalDimension) {
                                                z2 = false;
                                                measure2.measuredNeedsSolverPass = z2;
                                                if (layoutParams.needsBaseline) {
                                                    z = true;
                                                }
                                                measure2.measuredNeedsSolverPass = true;
                                                measure2.measuredWidth = i4;
                                                measure2.measuredHeight = i;
                                                measure2.measuredHasBaseline = z;
                                                measure2.measuredBaseline = i2;
                                            }
                                        }
                                        z2 = true;
                                        measure2.measuredNeedsSolverPass = z2;
                                        if (layoutParams.needsBaseline) {
                                            z = true;
                                        }
                                        measure2.measuredNeedsSolverPass = true;
                                        measure2.measuredWidth = i4;
                                        measure2.measuredHeight = i;
                                        measure2.measuredHasBaseline = z;
                                        measure2.measuredBaseline = i2;
                                    }
                                    i = 0;
                                    i2 = 0;
                                    i3 = -1;
                                    i4 = 0;
                                    if (i2 == i3) {
                                    }
                                    if (i4 == measure2.horizontalDimension) {
                                        if (i == measure2.verticalDimension) {
                                            z2 = false;
                                            measure2.measuredNeedsSolverPass = z2;
                                            if (layoutParams.needsBaseline) {
                                                z = true;
                                            }
                                            measure2.measuredNeedsSolverPass = true;
                                            measure2.measuredWidth = i4;
                                            measure2.measuredHeight = i;
                                            measure2.measuredHasBaseline = z;
                                            measure2.measuredBaseline = i2;
                                        }
                                    }
                                    z2 = true;
                                    measure2.measuredNeedsSolverPass = z2;
                                    if (layoutParams.needsBaseline) {
                                        z = true;
                                    }
                                    measure2.measuredNeedsSolverPass = true;
                                    measure2.measuredWidth = i4;
                                    measure2.measuredHeight = i;
                                    measure2.measuredHasBaseline = z;
                                    measure2.measuredBaseline = i2;
                                }
                            }
                            obj6 = 1;
                            if (obj3 != null) {
                            }
                            if (obj4 != null) {
                            }
                            view = (View) constraintWidget.getCompanionWidget();
                            layoutParams = (LayoutParams) view.getLayoutParams();
                            if (constraintWidget2.mMatchConstraintDefaultHeight != 0) {
                                i = 0;
                                i2 = 0;
                                i3 = -1;
                                i4 = 0;
                                if (i2 == i3) {
                                }
                                if (i4 == measure2.horizontalDimension) {
                                    if (i == measure2.verticalDimension) {
                                        z2 = false;
                                        measure2.measuredNeedsSolverPass = z2;
                                        if (layoutParams.needsBaseline) {
                                            z = true;
                                        }
                                        measure2.measuredNeedsSolverPass = true;
                                        measure2.measuredWidth = i4;
                                        measure2.measuredHeight = i;
                                        measure2.measuredHasBaseline = z;
                                        measure2.measuredBaseline = i2;
                                    }
                                }
                                z2 = true;
                                measure2.measuredNeedsSolverPass = z2;
                                if (layoutParams.needsBaseline) {
                                    z = true;
                                }
                                measure2.measuredNeedsSolverPass = true;
                                measure2.measuredWidth = i4;
                                measure2.measuredHeight = i;
                                measure2.measuredHasBaseline = z;
                                measure2.measuredBaseline = i2;
                            }
                            if (view instanceof VirtualLayout) {
                            }
                            view.measure(i5, i6);
                            i4 = view.getMeasuredWidth();
                            i7 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                            if (obj == null) {
                                constraintWidget2.wrapMeasure[0] = i4;
                            }
                            if (obj2 != null) {
                                constraintWidget2.wrapMeasure[1] = i7;
                            }
                            paddingTop = constraintWidget2.mMatchConstraintMinWidth;
                            if (paddingTop <= 0) {
                            }
                            paddingLeft = constraintWidget2.mMatchConstraintMaxWidth;
                            if (paddingLeft > 0) {
                                paddingTop = Math.min(paddingLeft, paddingTop);
                            }
                            paddingLeft = constraintWidget2.mMatchConstraintMinHeight;
                            if (paddingLeft <= 0) {
                            }
                            i = constraintWidget2.mMatchConstraintMaxHeight;
                            if (i > 0) {
                                paddingLeft = Math.min(i, paddingLeft);
                            }
                            if (obj7 == null) {
                            }
                            paddingLeft = (int) ((((float) paddingTop) / constraintWidget2.mDimensionRatio) + 0.5f);
                            if (i4 == paddingTop) {
                                if (i7 == paddingLeft) {
                                    i4 = paddingTop;
                                    i = paddingLeft;
                                    i2 = baseline;
                                    i3 = -1;
                                    if (i2 == i3) {
                                    }
                                    if (i4 == measure2.horizontalDimension) {
                                        if (i == measure2.verticalDimension) {
                                            z2 = false;
                                            measure2.measuredNeedsSolverPass = z2;
                                            if (layoutParams.needsBaseline) {
                                                z = true;
                                            }
                                            measure2.measuredNeedsSolverPass = true;
                                            measure2.measuredWidth = i4;
                                            measure2.measuredHeight = i;
                                            measure2.measuredHasBaseline = z;
                                            measure2.measuredBaseline = i2;
                                        }
                                    }
                                    z2 = true;
                                    measure2.measuredNeedsSolverPass = z2;
                                    if (layoutParams.needsBaseline) {
                                        z = true;
                                    }
                                    measure2.measuredNeedsSolverPass = true;
                                    measure2.measuredWidth = i4;
                                    measure2.measuredHeight = i;
                                    measure2.measuredHasBaseline = z;
                                    measure2.measuredBaseline = i2;
                                }
                            }
                            if (i4 != paddingTop) {
                                i5 = MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                            }
                            if (i7 != paddingLeft) {
                                i6 = MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
                            }
                            view.measure(i5, i6);
                            i4 = view.getMeasuredWidth();
                            i = view.getMeasuredHeight();
                            i2 = view.getBaseline();
                            i3 = -1;
                            if (i2 == i3) {
                            }
                            if (i4 == measure2.horizontalDimension) {
                                if (i == measure2.verticalDimension) {
                                    z2 = false;
                                    measure2.measuredNeedsSolverPass = z2;
                                    if (layoutParams.needsBaseline) {
                                        z = true;
                                    }
                                    measure2.measuredNeedsSolverPass = true;
                                    measure2.measuredWidth = i4;
                                    measure2.measuredHeight = i;
                                    measure2.measuredHasBaseline = z;
                                    measure2.measuredBaseline = i2;
                                }
                            }
                            z2 = true;
                            measure2.measuredNeedsSolverPass = z2;
                            if (layoutParams.needsBaseline) {
                                z = true;
                            }
                            measure2.measuredNeedsSolverPass = true;
                            measure2.measuredWidth = i4;
                            measure2.measuredHeight = i;
                            measure2.measuredHasBaseline = z;
                            measure2.measuredBaseline = i2;
                        }
                    }
                    obj5 = 1;
                    if (enumR != DimensionBehaviour.MATCH_PARENT) {
                        if (enumR != DimensionBehaviour.FIXED) {
                            obj6 = null;
                            if (obj3 != null) {
                            }
                            if (obj4 != null) {
                            }
                            view = (View) constraintWidget.getCompanionWidget();
                            layoutParams = (LayoutParams) view.getLayoutParams();
                            if (constraintWidget2.mMatchConstraintDefaultHeight != 0) {
                                if (view instanceof VirtualLayout) {
                                }
                                view.measure(i5, i6);
                                i4 = view.getMeasuredWidth();
                                i7 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                                if (obj == null) {
                                    constraintWidget2.wrapMeasure[0] = i4;
                                }
                                if (obj2 != null) {
                                    constraintWidget2.wrapMeasure[1] = i7;
                                }
                                paddingTop = constraintWidget2.mMatchConstraintMinWidth;
                                if (paddingTop <= 0) {
                                }
                                paddingLeft = constraintWidget2.mMatchConstraintMaxWidth;
                                if (paddingLeft > 0) {
                                    paddingTop = Math.min(paddingLeft, paddingTop);
                                }
                                paddingLeft = constraintWidget2.mMatchConstraintMinHeight;
                                if (paddingLeft <= 0) {
                                }
                                i = constraintWidget2.mMatchConstraintMaxHeight;
                                if (i > 0) {
                                    paddingLeft = Math.min(i, paddingLeft);
                                }
                                if (obj7 == null) {
                                }
                                paddingLeft = (int) ((((float) paddingTop) / constraintWidget2.mDimensionRatio) + 0.5f);
                                if (i4 == paddingTop) {
                                    if (i7 == paddingLeft) {
                                        i4 = paddingTop;
                                        i = paddingLeft;
                                        i2 = baseline;
                                        i3 = -1;
                                        if (i2 == i3) {
                                        }
                                        if (i4 == measure2.horizontalDimension) {
                                            if (i == measure2.verticalDimension) {
                                                z2 = false;
                                                measure2.measuredNeedsSolverPass = z2;
                                                if (layoutParams.needsBaseline) {
                                                    z = true;
                                                }
                                                measure2.measuredNeedsSolverPass = true;
                                                measure2.measuredWidth = i4;
                                                measure2.measuredHeight = i;
                                                measure2.measuredHasBaseline = z;
                                                measure2.measuredBaseline = i2;
                                            }
                                        }
                                        z2 = true;
                                        measure2.measuredNeedsSolverPass = z2;
                                        if (layoutParams.needsBaseline) {
                                            z = true;
                                        }
                                        measure2.measuredNeedsSolverPass = true;
                                        measure2.measuredWidth = i4;
                                        measure2.measuredHeight = i;
                                        measure2.measuredHasBaseline = z;
                                        measure2.measuredBaseline = i2;
                                    }
                                }
                                if (i4 != paddingTop) {
                                    i5 = MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                                }
                                if (i7 != paddingLeft) {
                                    i6 = MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
                                }
                                view.measure(i5, i6);
                                i4 = view.getMeasuredWidth();
                                i = view.getMeasuredHeight();
                                i2 = view.getBaseline();
                                i3 = -1;
                                if (i2 == i3) {
                                }
                                if (i4 == measure2.horizontalDimension) {
                                    if (i == measure2.verticalDimension) {
                                        z2 = false;
                                        measure2.measuredNeedsSolverPass = z2;
                                        if (layoutParams.needsBaseline) {
                                            z = true;
                                        }
                                        measure2.measuredNeedsSolverPass = true;
                                        measure2.measuredWidth = i4;
                                        measure2.measuredHeight = i;
                                        measure2.measuredHasBaseline = z;
                                        measure2.measuredBaseline = i2;
                                    }
                                }
                                z2 = true;
                                measure2.measuredNeedsSolverPass = z2;
                                if (layoutParams.needsBaseline) {
                                    z = true;
                                }
                                measure2.measuredNeedsSolverPass = true;
                                measure2.measuredWidth = i4;
                                measure2.measuredHeight = i;
                                measure2.measuredHasBaseline = z;
                                measure2.measuredBaseline = i2;
                            }
                            i = 0;
                            i2 = 0;
                            i3 = -1;
                            i4 = 0;
                            if (i2 == i3) {
                            }
                            if (i4 == measure2.horizontalDimension) {
                                if (i == measure2.verticalDimension) {
                                    z2 = false;
                                    measure2.measuredNeedsSolverPass = z2;
                                    if (layoutParams.needsBaseline) {
                                        z = true;
                                    }
                                    measure2.measuredNeedsSolverPass = true;
                                    measure2.measuredWidth = i4;
                                    measure2.measuredHeight = i;
                                    measure2.measuredHasBaseline = z;
                                    measure2.measuredBaseline = i2;
                                }
                            }
                            z2 = true;
                            measure2.measuredNeedsSolverPass = z2;
                            if (layoutParams.needsBaseline) {
                                z = true;
                            }
                            measure2.measuredNeedsSolverPass = true;
                            measure2.measuredWidth = i4;
                            measure2.measuredHeight = i;
                            measure2.measuredHasBaseline = z;
                            measure2.measuredBaseline = i2;
                        }
                    }
                    obj6 = 1;
                    if (obj3 != null) {
                    }
                    if (obj4 != null) {
                    }
                    view = (View) constraintWidget.getCompanionWidget();
                    layoutParams = (LayoutParams) view.getLayoutParams();
                    if (constraintWidget2.mMatchConstraintDefaultHeight != 0) {
                        i = 0;
                        i2 = 0;
                        i3 = -1;
                        i4 = 0;
                        if (i2 == i3) {
                        }
                        if (i4 == measure2.horizontalDimension) {
                            if (i == measure2.verticalDimension) {
                                z2 = false;
                                measure2.measuredNeedsSolverPass = z2;
                                if (layoutParams.needsBaseline) {
                                    z = true;
                                }
                                measure2.measuredNeedsSolverPass = true;
                                measure2.measuredWidth = i4;
                                measure2.measuredHeight = i;
                                measure2.measuredHasBaseline = z;
                                measure2.measuredBaseline = i2;
                            }
                        }
                        z2 = true;
                        measure2.measuredNeedsSolverPass = z2;
                        if (layoutParams.needsBaseline) {
                            z = true;
                        }
                        measure2.measuredNeedsSolverPass = true;
                        measure2.measuredWidth = i4;
                        measure2.measuredHeight = i;
                        measure2.measuredHasBaseline = z;
                        measure2.measuredBaseline = i2;
                    }
                    if (view instanceof VirtualLayout) {
                    }
                    view.measure(i5, i6);
                    i4 = view.getMeasuredWidth();
                    i7 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    if (obj == null) {
                        constraintWidget2.wrapMeasure[0] = i4;
                    }
                    if (obj2 != null) {
                        constraintWidget2.wrapMeasure[1] = i7;
                    }
                    paddingTop = constraintWidget2.mMatchConstraintMinWidth;
                    if (paddingTop <= 0) {
                    }
                    paddingLeft = constraintWidget2.mMatchConstraintMaxWidth;
                    if (paddingLeft > 0) {
                        paddingTop = Math.min(paddingLeft, paddingTop);
                    }
                    paddingLeft = constraintWidget2.mMatchConstraintMinHeight;
                    if (paddingLeft <= 0) {
                    }
                    i = constraintWidget2.mMatchConstraintMaxHeight;
                    if (i > 0) {
                        paddingLeft = Math.min(i, paddingLeft);
                    }
                    if (obj7 == null) {
                    }
                    paddingLeft = (int) ((((float) paddingTop) / constraintWidget2.mDimensionRatio) + 0.5f);
                    if (i4 == paddingTop) {
                        if (i7 == paddingLeft) {
                            i4 = paddingTop;
                            i = paddingLeft;
                            i2 = baseline;
                            i3 = -1;
                            if (i2 == i3) {
                            }
                            if (i4 == measure2.horizontalDimension) {
                                if (i == measure2.verticalDimension) {
                                    z2 = false;
                                    measure2.measuredNeedsSolverPass = z2;
                                    if (layoutParams.needsBaseline) {
                                        z = true;
                                    }
                                    measure2.measuredNeedsSolverPass = true;
                                    measure2.measuredWidth = i4;
                                    measure2.measuredHeight = i;
                                    measure2.measuredHasBaseline = z;
                                    measure2.measuredBaseline = i2;
                                }
                            }
                            z2 = true;
                            measure2.measuredNeedsSolverPass = z2;
                            if (layoutParams.needsBaseline) {
                                z = true;
                            }
                            measure2.measuredNeedsSolverPass = true;
                            measure2.measuredWidth = i4;
                            measure2.measuredHeight = i;
                            measure2.measuredHasBaseline = z;
                            measure2.measuredBaseline = i2;
                        }
                    }
                    if (i4 != paddingTop) {
                        i5 = MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                    }
                    if (i7 != paddingLeft) {
                        i6 = MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
                    }
                    view.measure(i5, i6);
                    i4 = view.getMeasuredWidth();
                    i = view.getMeasuredHeight();
                    i2 = view.getBaseline();
                    i3 = -1;
                    if (i2 == i3) {
                    }
                    if (i4 == measure2.horizontalDimension) {
                        if (i == measure2.verticalDimension) {
                            z2 = false;
                            measure2.measuredNeedsSolverPass = z2;
                            if (layoutParams.needsBaseline) {
                                z = true;
                            }
                            measure2.measuredNeedsSolverPass = true;
                            measure2.measuredWidth = i4;
                            measure2.measuredHeight = i;
                            measure2.measuredHasBaseline = z;
                            measure2.measuredBaseline = i2;
                        }
                    }
                    z2 = true;
                    measure2.measuredNeedsSolverPass = z2;
                    if (layoutParams.needsBaseline) {
                        z = true;
                    }
                    measure2.measuredNeedsSolverPass = true;
                    measure2.measuredWidth = i4;
                    measure2.measuredHeight = i;
                    measure2.measuredHasBaseline = z;
                    measure2.measuredBaseline = i2;
                }
                obj2 = null;
                if (enumR != DimensionBehaviour.MATCH_CONSTRAINT) {
                }
                if (enumR2 != DimensionBehaviour.MATCH_CONSTRAINT) {
                }
                if (enumR2 != DimensionBehaviour.MATCH_PARENT) {
                    if (enumR2 != DimensionBehaviour.FIXED) {
                        obj5 = null;
                        if (enumR != DimensionBehaviour.MATCH_PARENT) {
                            if (enumR != DimensionBehaviour.FIXED) {
                                obj6 = null;
                                if (obj3 != null) {
                                }
                                if (obj4 != null) {
                                }
                                view = (View) constraintWidget.getCompanionWidget();
                                layoutParams = (LayoutParams) view.getLayoutParams();
                                if (constraintWidget2.mMatchConstraintDefaultHeight != 0) {
                                    if (view instanceof VirtualLayout) {
                                    }
                                    view.measure(i5, i6);
                                    i4 = view.getMeasuredWidth();
                                    i7 = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                    if (obj == null) {
                                        constraintWidget2.wrapMeasure[0] = i4;
                                    }
                                    if (obj2 != null) {
                                        constraintWidget2.wrapMeasure[1] = i7;
                                    }
                                    paddingTop = constraintWidget2.mMatchConstraintMinWidth;
                                    if (paddingTop <= 0) {
                                    }
                                    paddingLeft = constraintWidget2.mMatchConstraintMaxWidth;
                                    if (paddingLeft > 0) {
                                        paddingTop = Math.min(paddingLeft, paddingTop);
                                    }
                                    paddingLeft = constraintWidget2.mMatchConstraintMinHeight;
                                    if (paddingLeft <= 0) {
                                    }
                                    i = constraintWidget2.mMatchConstraintMaxHeight;
                                    if (i > 0) {
                                        paddingLeft = Math.min(i, paddingLeft);
                                    }
                                    if (obj7 == null) {
                                    }
                                    paddingLeft = (int) ((((float) paddingTop) / constraintWidget2.mDimensionRatio) + 0.5f);
                                    if (i4 == paddingTop) {
                                        if (i7 == paddingLeft) {
                                            i4 = paddingTop;
                                            i = paddingLeft;
                                            i2 = baseline;
                                            i3 = -1;
                                            if (i2 == i3) {
                                            }
                                            if (i4 == measure2.horizontalDimension) {
                                                if (i == measure2.verticalDimension) {
                                                    z2 = false;
                                                    measure2.measuredNeedsSolverPass = z2;
                                                    if (layoutParams.needsBaseline) {
                                                        z = true;
                                                    }
                                                    measure2.measuredNeedsSolverPass = true;
                                                    measure2.measuredWidth = i4;
                                                    measure2.measuredHeight = i;
                                                    measure2.measuredHasBaseline = z;
                                                    measure2.measuredBaseline = i2;
                                                }
                                            }
                                            z2 = true;
                                            measure2.measuredNeedsSolverPass = z2;
                                            if (layoutParams.needsBaseline) {
                                                z = true;
                                            }
                                            measure2.measuredNeedsSolverPass = true;
                                            measure2.measuredWidth = i4;
                                            measure2.measuredHeight = i;
                                            measure2.measuredHasBaseline = z;
                                            measure2.measuredBaseline = i2;
                                        }
                                    }
                                    if (i4 != paddingTop) {
                                        i5 = MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                                    }
                                    if (i7 != paddingLeft) {
                                        i6 = MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
                                    }
                                    view.measure(i5, i6);
                                    i4 = view.getMeasuredWidth();
                                    i = view.getMeasuredHeight();
                                    i2 = view.getBaseline();
                                    i3 = -1;
                                    if (i2 == i3) {
                                    }
                                    if (i4 == measure2.horizontalDimension) {
                                        if (i == measure2.verticalDimension) {
                                            z2 = false;
                                            measure2.measuredNeedsSolverPass = z2;
                                            if (layoutParams.needsBaseline) {
                                                z = true;
                                            }
                                            measure2.measuredNeedsSolverPass = true;
                                            measure2.measuredWidth = i4;
                                            measure2.measuredHeight = i;
                                            measure2.measuredHasBaseline = z;
                                            measure2.measuredBaseline = i2;
                                        }
                                    }
                                    z2 = true;
                                    measure2.measuredNeedsSolverPass = z2;
                                    if (layoutParams.needsBaseline) {
                                        z = true;
                                    }
                                    measure2.measuredNeedsSolverPass = true;
                                    measure2.measuredWidth = i4;
                                    measure2.measuredHeight = i;
                                    measure2.measuredHasBaseline = z;
                                    measure2.measuredBaseline = i2;
                                }
                                i = 0;
                                i2 = 0;
                                i3 = -1;
                                i4 = 0;
                                if (i2 == i3) {
                                }
                                if (i4 == measure2.horizontalDimension) {
                                    if (i == measure2.verticalDimension) {
                                        z2 = false;
                                        measure2.measuredNeedsSolverPass = z2;
                                        if (layoutParams.needsBaseline) {
                                            z = true;
                                        }
                                        measure2.measuredNeedsSolverPass = true;
                                        measure2.measuredWidth = i4;
                                        measure2.measuredHeight = i;
                                        measure2.measuredHasBaseline = z;
                                        measure2.measuredBaseline = i2;
                                    }
                                }
                                z2 = true;
                                measure2.measuredNeedsSolverPass = z2;
                                if (layoutParams.needsBaseline) {
                                    z = true;
                                }
                                measure2.measuredNeedsSolverPass = true;
                                measure2.measuredWidth = i4;
                                measure2.measuredHeight = i;
                                measure2.measuredHasBaseline = z;
                                measure2.measuredBaseline = i2;
                            }
                        }
                        obj6 = 1;
                        if (obj3 != null) {
                        }
                        if (obj4 != null) {
                        }
                        view = (View) constraintWidget.getCompanionWidget();
                        layoutParams = (LayoutParams) view.getLayoutParams();
                        if (constraintWidget2.mMatchConstraintDefaultHeight != 0) {
                            i = 0;
                            i2 = 0;
                            i3 = -1;
                            i4 = 0;
                            if (i2 == i3) {
                            }
                            if (i4 == measure2.horizontalDimension) {
                                if (i == measure2.verticalDimension) {
                                    z2 = false;
                                    measure2.measuredNeedsSolverPass = z2;
                                    if (layoutParams.needsBaseline) {
                                        z = true;
                                    }
                                    measure2.measuredNeedsSolverPass = true;
                                    measure2.measuredWidth = i4;
                                    measure2.measuredHeight = i;
                                    measure2.measuredHasBaseline = z;
                                    measure2.measuredBaseline = i2;
                                }
                            }
                            z2 = true;
                            measure2.measuredNeedsSolverPass = z2;
                            if (layoutParams.needsBaseline) {
                                z = true;
                            }
                            measure2.measuredNeedsSolverPass = true;
                            measure2.measuredWidth = i4;
                            measure2.measuredHeight = i;
                            measure2.measuredHasBaseline = z;
                            measure2.measuredBaseline = i2;
                        }
                        if (view instanceof VirtualLayout) {
                        }
                        view.measure(i5, i6);
                        i4 = view.getMeasuredWidth();
                        i7 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                        if (obj == null) {
                            constraintWidget2.wrapMeasure[0] = i4;
                        }
                        if (obj2 != null) {
                            constraintWidget2.wrapMeasure[1] = i7;
                        }
                        paddingTop = constraintWidget2.mMatchConstraintMinWidth;
                        if (paddingTop <= 0) {
                        }
                        paddingLeft = constraintWidget2.mMatchConstraintMaxWidth;
                        if (paddingLeft > 0) {
                            paddingTop = Math.min(paddingLeft, paddingTop);
                        }
                        paddingLeft = constraintWidget2.mMatchConstraintMinHeight;
                        if (paddingLeft <= 0) {
                        }
                        i = constraintWidget2.mMatchConstraintMaxHeight;
                        if (i > 0) {
                            paddingLeft = Math.min(i, paddingLeft);
                        }
                        if (obj7 == null) {
                        }
                        paddingLeft = (int) ((((float) paddingTop) / constraintWidget2.mDimensionRatio) + 0.5f);
                        if (i4 == paddingTop) {
                            if (i7 == paddingLeft) {
                                i4 = paddingTop;
                                i = paddingLeft;
                                i2 = baseline;
                                i3 = -1;
                                if (i2 == i3) {
                                }
                                if (i4 == measure2.horizontalDimension) {
                                    if (i == measure2.verticalDimension) {
                                        z2 = false;
                                        measure2.measuredNeedsSolverPass = z2;
                                        if (layoutParams.needsBaseline) {
                                            z = true;
                                        }
                                        measure2.measuredNeedsSolverPass = true;
                                        measure2.measuredWidth = i4;
                                        measure2.measuredHeight = i;
                                        measure2.measuredHasBaseline = z;
                                        measure2.measuredBaseline = i2;
                                    }
                                }
                                z2 = true;
                                measure2.measuredNeedsSolverPass = z2;
                                if (layoutParams.needsBaseline) {
                                    z = true;
                                }
                                measure2.measuredNeedsSolverPass = true;
                                measure2.measuredWidth = i4;
                                measure2.measuredHeight = i;
                                measure2.measuredHasBaseline = z;
                                measure2.measuredBaseline = i2;
                            }
                        }
                        if (i4 != paddingTop) {
                            i5 = MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                        }
                        if (i7 != paddingLeft) {
                            i6 = MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
                        }
                        view.measure(i5, i6);
                        i4 = view.getMeasuredWidth();
                        i = view.getMeasuredHeight();
                        i2 = view.getBaseline();
                        i3 = -1;
                        if (i2 == i3) {
                        }
                        if (i4 == measure2.horizontalDimension) {
                            if (i == measure2.verticalDimension) {
                                z2 = false;
                                measure2.measuredNeedsSolverPass = z2;
                                if (layoutParams.needsBaseline) {
                                    z = true;
                                }
                                measure2.measuredNeedsSolverPass = true;
                                measure2.measuredWidth = i4;
                                measure2.measuredHeight = i;
                                measure2.measuredHasBaseline = z;
                                measure2.measuredBaseline = i2;
                            }
                        }
                        z2 = true;
                        measure2.measuredNeedsSolverPass = z2;
                        if (layoutParams.needsBaseline) {
                            z = true;
                        }
                        measure2.measuredNeedsSolverPass = true;
                        measure2.measuredWidth = i4;
                        measure2.measuredHeight = i;
                        measure2.measuredHasBaseline = z;
                        measure2.measuredBaseline = i2;
                    }
                }
                obj5 = 1;
                if (enumR != DimensionBehaviour.MATCH_PARENT) {
                    if (enumR != DimensionBehaviour.FIXED) {
                        obj6 = null;
                        if (obj3 != null) {
                        }
                        if (obj4 != null) {
                        }
                        view = (View) constraintWidget.getCompanionWidget();
                        layoutParams = (LayoutParams) view.getLayoutParams();
                        if (constraintWidget2.mMatchConstraintDefaultHeight != 0) {
                            if (view instanceof VirtualLayout) {
                            }
                            view.measure(i5, i6);
                            i4 = view.getMeasuredWidth();
                            i7 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                            if (obj == null) {
                                constraintWidget2.wrapMeasure[0] = i4;
                            }
                            if (obj2 != null) {
                                constraintWidget2.wrapMeasure[1] = i7;
                            }
                            paddingTop = constraintWidget2.mMatchConstraintMinWidth;
                            if (paddingTop <= 0) {
                            }
                            paddingLeft = constraintWidget2.mMatchConstraintMaxWidth;
                            if (paddingLeft > 0) {
                                paddingTop = Math.min(paddingLeft, paddingTop);
                            }
                            paddingLeft = constraintWidget2.mMatchConstraintMinHeight;
                            if (paddingLeft <= 0) {
                            }
                            i = constraintWidget2.mMatchConstraintMaxHeight;
                            if (i > 0) {
                                paddingLeft = Math.min(i, paddingLeft);
                            }
                            if (obj7 == null) {
                            }
                            paddingLeft = (int) ((((float) paddingTop) / constraintWidget2.mDimensionRatio) + 0.5f);
                            if (i4 == paddingTop) {
                                if (i7 == paddingLeft) {
                                    i4 = paddingTop;
                                    i = paddingLeft;
                                    i2 = baseline;
                                    i3 = -1;
                                    if (i2 == i3) {
                                    }
                                    if (i4 == measure2.horizontalDimension) {
                                        if (i == measure2.verticalDimension) {
                                            z2 = false;
                                            measure2.measuredNeedsSolverPass = z2;
                                            if (layoutParams.needsBaseline) {
                                                z = true;
                                            }
                                            measure2.measuredNeedsSolverPass = true;
                                            measure2.measuredWidth = i4;
                                            measure2.measuredHeight = i;
                                            measure2.measuredHasBaseline = z;
                                            measure2.measuredBaseline = i2;
                                        }
                                    }
                                    z2 = true;
                                    measure2.measuredNeedsSolverPass = z2;
                                    if (layoutParams.needsBaseline) {
                                        z = true;
                                    }
                                    measure2.measuredNeedsSolverPass = true;
                                    measure2.measuredWidth = i4;
                                    measure2.measuredHeight = i;
                                    measure2.measuredHasBaseline = z;
                                    measure2.measuredBaseline = i2;
                                }
                            }
                            if (i4 != paddingTop) {
                                i5 = MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                            }
                            if (i7 != paddingLeft) {
                                i6 = MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
                            }
                            view.measure(i5, i6);
                            i4 = view.getMeasuredWidth();
                            i = view.getMeasuredHeight();
                            i2 = view.getBaseline();
                            i3 = -1;
                            if (i2 == i3) {
                            }
                            if (i4 == measure2.horizontalDimension) {
                                if (i == measure2.verticalDimension) {
                                    z2 = false;
                                    measure2.measuredNeedsSolverPass = z2;
                                    if (layoutParams.needsBaseline) {
                                        z = true;
                                    }
                                    measure2.measuredNeedsSolverPass = true;
                                    measure2.measuredWidth = i4;
                                    measure2.measuredHeight = i;
                                    measure2.measuredHasBaseline = z;
                                    measure2.measuredBaseline = i2;
                                }
                            }
                            z2 = true;
                            measure2.measuredNeedsSolverPass = z2;
                            if (layoutParams.needsBaseline) {
                                z = true;
                            }
                            measure2.measuredNeedsSolverPass = true;
                            measure2.measuredWidth = i4;
                            measure2.measuredHeight = i;
                            measure2.measuredHasBaseline = z;
                            measure2.measuredBaseline = i2;
                        }
                        i = 0;
                        i2 = 0;
                        i3 = -1;
                        i4 = 0;
                        if (i2 == i3) {
                        }
                        if (i4 == measure2.horizontalDimension) {
                            if (i == measure2.verticalDimension) {
                                z2 = false;
                                measure2.measuredNeedsSolverPass = z2;
                                if (layoutParams.needsBaseline) {
                                    z = true;
                                }
                                measure2.measuredNeedsSolverPass = true;
                                measure2.measuredWidth = i4;
                                measure2.measuredHeight = i;
                                measure2.measuredHasBaseline = z;
                                measure2.measuredBaseline = i2;
                            }
                        }
                        z2 = true;
                        measure2.measuredNeedsSolverPass = z2;
                        if (layoutParams.needsBaseline) {
                            z = true;
                        }
                        measure2.measuredNeedsSolverPass = true;
                        measure2.measuredWidth = i4;
                        measure2.measuredHeight = i;
                        measure2.measuredHasBaseline = z;
                        measure2.measuredBaseline = i2;
                    }
                }
                obj6 = 1;
                if (obj3 != null) {
                }
                if (obj4 != null) {
                }
                view = (View) constraintWidget.getCompanionWidget();
                layoutParams = (LayoutParams) view.getLayoutParams();
                if (constraintWidget2.mMatchConstraintDefaultHeight != 0) {
                    i = 0;
                    i2 = 0;
                    i3 = -1;
                    i4 = 0;
                    if (i2 == i3) {
                    }
                    if (i4 == measure2.horizontalDimension) {
                        if (i == measure2.verticalDimension) {
                            z2 = false;
                            measure2.measuredNeedsSolverPass = z2;
                            if (layoutParams.needsBaseline) {
                                z = true;
                            }
                            measure2.measuredNeedsSolverPass = true;
                            measure2.measuredWidth = i4;
                            measure2.measuredHeight = i;
                            measure2.measuredHasBaseline = z;
                            measure2.measuredBaseline = i2;
                        }
                    }
                    z2 = true;
                    measure2.measuredNeedsSolverPass = z2;
                    if (layoutParams.needsBaseline) {
                        z = true;
                    }
                    measure2.measuredNeedsSolverPass = true;
                    measure2.measuredWidth = i4;
                    measure2.measuredHeight = i;
                    measure2.measuredHasBaseline = z;
                    measure2.measuredBaseline = i2;
                }
                if (view instanceof VirtualLayout) {
                }
                view.measure(i5, i6);
                i4 = view.getMeasuredWidth();
                i7 = view.getMeasuredHeight();
                baseline = view.getBaseline();
                if (obj == null) {
                    constraintWidget2.wrapMeasure[0] = i4;
                }
                if (obj2 != null) {
                    constraintWidget2.wrapMeasure[1] = i7;
                }
                paddingTop = constraintWidget2.mMatchConstraintMinWidth;
                if (paddingTop <= 0) {
                }
                paddingLeft = constraintWidget2.mMatchConstraintMaxWidth;
                if (paddingLeft > 0) {
                    paddingTop = Math.min(paddingLeft, paddingTop);
                }
                paddingLeft = constraintWidget2.mMatchConstraintMinHeight;
                if (paddingLeft <= 0) {
                }
                i = constraintWidget2.mMatchConstraintMaxHeight;
                if (i > 0) {
                    paddingLeft = Math.min(i, paddingLeft);
                }
                if (obj7 == null) {
                }
                paddingLeft = (int) ((((float) paddingTop) / constraintWidget2.mDimensionRatio) + 0.5f);
                if (i4 == paddingTop) {
                    if (i7 == paddingLeft) {
                        i4 = paddingTop;
                        i = paddingLeft;
                        i2 = baseline;
                        i3 = -1;
                        if (i2 == i3) {
                        }
                        if (i4 == measure2.horizontalDimension) {
                            if (i == measure2.verticalDimension) {
                                z2 = false;
                                measure2.measuredNeedsSolverPass = z2;
                                if (layoutParams.needsBaseline) {
                                    z = true;
                                }
                                measure2.measuredNeedsSolverPass = true;
                                measure2.measuredWidth = i4;
                                measure2.measuredHeight = i;
                                measure2.measuredHasBaseline = z;
                                measure2.measuredBaseline = i2;
                            }
                        }
                        z2 = true;
                        measure2.measuredNeedsSolverPass = z2;
                        if (layoutParams.needsBaseline) {
                            z = true;
                        }
                        measure2.measuredNeedsSolverPass = true;
                        measure2.measuredWidth = i4;
                        measure2.measuredHeight = i;
                        measure2.measuredHasBaseline = z;
                        measure2.measuredBaseline = i2;
                    }
                }
                if (i4 != paddingTop) {
                    i5 = MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                }
                if (i7 != paddingLeft) {
                    i6 = MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
                }
                view.measure(i5, i6);
                i4 = view.getMeasuredWidth();
                i = view.getMeasuredHeight();
                i2 = view.getBaseline();
                i3 = -1;
                if (i2 == i3) {
                }
                if (i4 == measure2.horizontalDimension) {
                    if (i == measure2.verticalDimension) {
                        z2 = false;
                        measure2.measuredNeedsSolverPass = z2;
                        if (layoutParams.needsBaseline) {
                            z = true;
                        }
                        measure2.measuredNeedsSolverPass = true;
                        measure2.measuredWidth = i4;
                        measure2.measuredHeight = i;
                        measure2.measuredHasBaseline = z;
                        measure2.measuredBaseline = i2;
                    }
                }
                z2 = true;
                measure2.measuredNeedsSolverPass = z2;
                if (layoutParams.needsBaseline) {
                    z = true;
                }
                measure2.measuredNeedsSolverPass = true;
                measure2.measuredWidth = i4;
                measure2.measuredHeight = i;
                measure2.measuredHasBaseline = z;
                measure2.measuredBaseline = i2;
            }
        }

        public final void didMeasures() {
            int childCount = this.layout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.layout.getChildAt(i);
                if (childAt instanceof Placeholder) {
                    ((Placeholder) childAt).updatePostMeasure(this.layout);
                }
            }
            childCount = this.layout.mConstraintHelpers.size();
            if (childCount > 0) {
                for (int i2 = 0; i2 < childCount; i2++) {
                    ((ConstraintHelper) this.layout.mConstraintHelpers.get(i2)).updatePostMeasure(this.layout);
                }
            }
        }
    }

    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public void setDesignInformation(int i, Object obj, Object obj2) {
        if (i == 0 && (obj instanceof String) != 0 && (obj2 instanceof Integer) != 0) {
            if (this.mDesignIds == 0) {
                this.mDesignIds = new HashMap();
            }
            obj = (String) obj;
            i = obj.indexOf("/");
            if (i != -1) {
                obj = obj.substring(i + 1);
            }
            this.mDesignIds.put(obj, Integer.valueOf(((Integer) obj2).intValue()));
        }
    }

    public Object getDesignInformation(int i, Object obj) {
        if (i == 0 && (obj instanceof String) != 0) {
            String str = (String) obj;
            i = this.mDesignIds;
            if (!(i == 0 || i.containsKey(str) == 0)) {
                return this.mDesignIds.get(str);
            }
        }
        return 0;
    }

    public ConstraintLayout(Context context) {
        super(context);
        this.mChildrenByIds = new SparseArray();
        this.mConstraintHelpers = new ArrayList(4);
        this.mVariableDimensionsWidgets = new ArrayList(100);
        this.mLayoutWidget = new ConstraintWidgetContainer();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 7;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray();
        this.mMeasurer = new Measurer(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(null, 0, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mChildrenByIds = new SparseArray();
        this.mConstraintHelpers = new ArrayList(4);
        this.mVariableDimensionsWidgets = new ArrayList(100);
        this.mLayoutWidget = new ConstraintWidgetContainer();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 7;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray();
        this.mMeasurer = new Measurer(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(attributeSet, 0, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mChildrenByIds = new SparseArray();
        this.mConstraintHelpers = new ArrayList(4);
        this.mVariableDimensionsWidgets = new ArrayList(100);
        this.mLayoutWidget = new ConstraintWidgetContainer();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 7;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray();
        this.mMeasurer = new Measurer(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(attributeSet, i, 0);
    }

    @TargetApi(21)
    public ConstraintLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mChildrenByIds = new SparseArray();
        this.mConstraintHelpers = new ArrayList(4);
        this.mVariableDimensionsWidgets = new ArrayList(100);
        this.mLayoutWidget = new ConstraintWidgetContainer();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 7;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray();
        this.mMeasurer = new Measurer(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(attributeSet, i, i2);
    }

    public void setId(int i) {
        this.mChildrenByIds.remove(getId());
        super.setId(i);
        this.mChildrenByIds.put(getId(), this);
    }

    private void init(android.util.AttributeSet r6, int r7, int r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = r5.mLayoutWidget;
        r0.setCompanionWidget(r5);
        r0 = r5.mLayoutWidget;
        r1 = r5.mMeasurer;
        r0.setMeasurer(r1);
        r0 = r5.mChildrenByIds;
        r1 = r5.getId();
        r0.put(r1, r5);
        r0 = 0;
        r5.mConstraintSet = r0;
        if (r6 == 0) goto L_0x00a5;
    L_0x001a:
        r1 = r5.getContext();
        r2 = androidx.constraintlayout.widget.R.styleable.ConstraintLayout_Layout;
        r6 = r1.obtainStyledAttributes(r6, r2, r7, r8);
        r7 = r6.getIndexCount();
        r8 = 0;
        r1 = 0;
    L_0x002a:
        if (r1 >= r7) goto L_0x00a2;
    L_0x002c:
        r2 = r6.getIndex(r1);
        r3 = androidx.constraintlayout.widget.R.styleable.ConstraintLayout_Layout_android_minWidth;
        if (r2 != r3) goto L_0x003d;
    L_0x0034:
        r3 = r5.mMinWidth;
        r2 = r6.getDimensionPixelOffset(r2, r3);
        r5.mMinWidth = r2;
        goto L_0x009f;
    L_0x003d:
        r3 = androidx.constraintlayout.widget.R.styleable.ConstraintLayout_Layout_android_minHeight;
        if (r2 != r3) goto L_0x004a;
    L_0x0041:
        r3 = r5.mMinHeight;
        r2 = r6.getDimensionPixelOffset(r2, r3);
        r5.mMinHeight = r2;
        goto L_0x009f;
    L_0x004a:
        r3 = androidx.constraintlayout.widget.R.styleable.ConstraintLayout_Layout_android_maxWidth;
        if (r2 != r3) goto L_0x0057;
    L_0x004e:
        r3 = r5.mMaxWidth;
        r2 = r6.getDimensionPixelOffset(r2, r3);
        r5.mMaxWidth = r2;
        goto L_0x009f;
    L_0x0057:
        r3 = androidx.constraintlayout.widget.R.styleable.ConstraintLayout_Layout_android_maxHeight;
        if (r2 != r3) goto L_0x0064;
    L_0x005b:
        r3 = r5.mMaxHeight;
        r2 = r6.getDimensionPixelOffset(r2, r3);
        r5.mMaxHeight = r2;
        goto L_0x009f;
    L_0x0064:
        r3 = androidx.constraintlayout.widget.R.styleable.ConstraintLayout_Layout_layout_optimizationLevel;
        if (r2 != r3) goto L_0x0071;
    L_0x0068:
        r3 = r5.mOptimizationLevel;
        r2 = r6.getInt(r2, r3);
        r5.mOptimizationLevel = r2;
        goto L_0x009f;
    L_0x0071:
        r3 = androidx.constraintlayout.widget.R.styleable.ConstraintLayout_Layout_layoutDescription;
        if (r2 != r3) goto L_0x0082;
    L_0x0075:
        r2 = r6.getResourceId(r2, r8);
        if (r2 == 0) goto L_0x009f;
    L_0x007b:
        r5.parseLayoutDescription(r2);	 Catch:{ NotFoundException -> 0x007f }
        goto L_0x009f;
    L_0x007f:
        r5.mConstraintLayoutSpec = r0;
        goto L_0x009f;
    L_0x0082:
        r3 = androidx.constraintlayout.widget.R.styleable.ConstraintLayout_Layout_constraintSet;
        if (r2 != r3) goto L_0x009f;
    L_0x0086:
        r2 = r6.getResourceId(r2, r8);
        r3 = new androidx.constraintlayout.widget.ConstraintSet;	 Catch:{ NotFoundException -> 0x009b }
        r3.<init>();	 Catch:{ NotFoundException -> 0x009b }
        r5.mConstraintSet = r3;	 Catch:{ NotFoundException -> 0x009b }
        r3 = r5.mConstraintSet;	 Catch:{ NotFoundException -> 0x009b }
        r4 = r5.getContext();	 Catch:{ NotFoundException -> 0x009b }
        r3.load(r4, r2);	 Catch:{ NotFoundException -> 0x009b }
        goto L_0x009d;
    L_0x009b:
        r5.mConstraintSet = r0;
    L_0x009d:
        r5.mConstraintSetId = r2;
    L_0x009f:
        r1 = r1 + 1;
        goto L_0x002a;
    L_0x00a2:
        r6.recycle();
    L_0x00a5:
        r6 = r5.mLayoutWidget;
        r7 = r5.mOptimizationLevel;
        r6.setOptimizationLevel(r7);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.init(android.util.AttributeSet, int, int):void");
    }

    protected void parseLayoutDescription(int i) {
        this.mConstraintLayoutSpec = new ConstraintLayoutStates(getContext(), this, i);
    }

    public void addView(View view, int i, android.view.ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (VERSION.SDK_INT < 14) {
            onViewAdded(view);
        }
    }

    public void removeView(View view) {
        super.removeView(view);
        if (VERSION.SDK_INT < 14) {
            onViewRemoved(view);
        }
    }

    public void onViewAdded(View view) {
        if (VERSION.SDK_INT >= 14) {
            super.onViewAdded(view);
        }
        ConstraintWidget viewWidget = getViewWidget(view);
        if ((view instanceof Guideline) && !(viewWidget instanceof Guideline)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            layoutParams.widget = new Guideline();
            layoutParams.isGuideline = true;
            ((Guideline) layoutParams.widget).setOrientation(layoutParams.orientation);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.validateParams();
            ((LayoutParams) view.getLayoutParams()).isHelper = true;
            if (!this.mConstraintHelpers.contains(constraintHelper)) {
                this.mConstraintHelpers.add(constraintHelper);
            }
        }
        this.mChildrenByIds.put(view.getId(), view);
        this.mDirtyHierarchy = true;
    }

    public void onViewRemoved(View view) {
        if (VERSION.SDK_INT >= 14) {
            super.onViewRemoved(view);
        }
        this.mChildrenByIds.remove(view.getId());
        ConstraintWidget viewWidget = getViewWidget(view);
        this.mLayoutWidget.remove(viewWidget);
        this.mConstraintHelpers.remove(view);
        this.mVariableDimensionsWidgets.remove(viewWidget);
        this.mDirtyHierarchy = true;
    }

    public void setMinWidth(int i) {
        if (i != this.mMinWidth) {
            this.mMinWidth = i;
            requestLayout();
        }
    }

    public void setMinHeight(int i) {
        if (i != this.mMinHeight) {
            this.mMinHeight = i;
            requestLayout();
        }
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public void setMaxWidth(int i) {
        if (i != this.mMaxWidth) {
            this.mMaxWidth = i;
            requestLayout();
        }
    }

    public void setMaxHeight(int i) {
        if (i != this.mMaxHeight) {
            this.mMaxHeight = i;
            requestLayout();
        }
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }

    private boolean updateHierarchy() {
        int childCount = getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            if (getChildAt(i).isLayoutRequested()) {
                z = true;
                break;
            }
        }
        if (z) {
            this.mVariableDimensionsWidgets.clear();
            setChildrenConstraints();
        }
        return z;
    }

    private void setChildrenConstraints() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r6 = r9.isInEditMode();
        r7 = r9.getChildCount();
        r0 = 0;
        r1 = 0;
    L_0x000a:
        if (r1 >= r7) goto L_0x001d;
    L_0x000c:
        r2 = r9.getChildAt(r1);
        r2 = r9.getViewWidget(r2);
        if (r2 != 0) goto L_0x0017;
    L_0x0016:
        goto L_0x001a;
    L_0x0017:
        r2.reset();
    L_0x001a:
        r1 = r1 + 1;
        goto L_0x000a;
    L_0x001d:
        r1 = -1;
        if (r6 == 0) goto L_0x005a;
    L_0x0020:
        r2 = 0;
    L_0x0021:
        if (r2 >= r7) goto L_0x005a;
    L_0x0023:
        r3 = r9.getChildAt(r2);
        r4 = r9.getResources();	 Catch:{ NotFoundException -> 0x0057 }
        r5 = r3.getId();	 Catch:{ NotFoundException -> 0x0057 }
        r4 = r4.getResourceName(r5);	 Catch:{ NotFoundException -> 0x0057 }
        r5 = r3.getId();	 Catch:{ NotFoundException -> 0x0057 }
        r5 = java.lang.Integer.valueOf(r5);	 Catch:{ NotFoundException -> 0x0057 }
        r9.setDesignInformation(r0, r4, r5);	 Catch:{ NotFoundException -> 0x0057 }
        r5 = 47;	 Catch:{ NotFoundException -> 0x0057 }
        r5 = r4.indexOf(r5);	 Catch:{ NotFoundException -> 0x0057 }
        if (r5 == r1) goto L_0x004c;	 Catch:{ NotFoundException -> 0x0057 }
    L_0x0046:
        r5 = r5 + 1;	 Catch:{ NotFoundException -> 0x0057 }
        r4 = r4.substring(r5);	 Catch:{ NotFoundException -> 0x0057 }
    L_0x004c:
        r3 = r3.getId();	 Catch:{ NotFoundException -> 0x0057 }
        r3 = r9.getTargetWidget(r3);	 Catch:{ NotFoundException -> 0x0057 }
        r3.setDebugName(r4);	 Catch:{ NotFoundException -> 0x0057 }
    L_0x0057:
        r2 = r2 + 1;
        goto L_0x0021;
    L_0x005a:
        r2 = r9.mConstraintSetId;
        if (r2 == r1) goto L_0x007c;
    L_0x005e:
        r1 = 0;
    L_0x005f:
        if (r1 >= r7) goto L_0x007c;
    L_0x0061:
        r2 = r9.getChildAt(r1);
        r3 = r2.getId();
        r4 = r9.mConstraintSetId;
        if (r3 != r4) goto L_0x0079;
    L_0x006d:
        r3 = r2 instanceof androidx.constraintlayout.widget.Constraints;
        if (r3 == 0) goto L_0x0079;
    L_0x0071:
        r2 = (androidx.constraintlayout.widget.Constraints) r2;
        r2 = r2.getConstraintSet();
        r9.mConstraintSet = r2;
    L_0x0079:
        r1 = r1 + 1;
        goto L_0x005f;
    L_0x007c:
        r1 = r9.mConstraintSet;
        if (r1 == 0) goto L_0x0084;
    L_0x0080:
        r2 = 1;
        r1.applyToInternal(r9, r2);
    L_0x0084:
        r1 = r9.mLayoutWidget;
        r1.removeAllChildren();
        r1 = r9.mConstraintHelpers;
        r1 = r1.size();
        if (r1 <= 0) goto L_0x00a2;
    L_0x0091:
        r2 = 0;
    L_0x0092:
        if (r2 >= r1) goto L_0x00a2;
    L_0x0094:
        r3 = r9.mConstraintHelpers;
        r3 = r3.get(r2);
        r3 = (androidx.constraintlayout.widget.ConstraintHelper) r3;
        r3.updatePreLayout(r9);
        r2 = r2 + 1;
        goto L_0x0092;
    L_0x00a2:
        r1 = 0;
    L_0x00a3:
        if (r1 >= r7) goto L_0x00b5;
    L_0x00a5:
        r2 = r9.getChildAt(r1);
        r3 = r2 instanceof androidx.constraintlayout.widget.Placeholder;
        if (r3 == 0) goto L_0x00b2;
    L_0x00ad:
        r2 = (androidx.constraintlayout.widget.Placeholder) r2;
        r2.updatePreLayout(r9);
    L_0x00b2:
        r1 = r1 + 1;
        goto L_0x00a3;
    L_0x00b5:
        r1 = r9.mTempMapIdToWidget;
        r1.clear();
        r1 = r9.mTempMapIdToWidget;
        r2 = r9.mLayoutWidget;
        r1.put(r0, r2);
        r1 = r9.mTempMapIdToWidget;
        r2 = r9.getId();
        r3 = r9.mLayoutWidget;
        r1.put(r2, r3);
        r1 = 0;
    L_0x00cd:
        if (r1 >= r7) goto L_0x00e3;
    L_0x00cf:
        r2 = r9.getChildAt(r1);
        r3 = r9.getViewWidget(r2);
        r4 = r9.mTempMapIdToWidget;
        r2 = r2.getId();
        r4.put(r2, r3);
        r1 = r1 + 1;
        goto L_0x00cd;
    L_0x00e3:
        r8 = 0;
    L_0x00e4:
        if (r8 >= r7) goto L_0x0107;
    L_0x00e6:
        r2 = r9.getChildAt(r8);
        r3 = r9.getViewWidget(r2);
        if (r3 != 0) goto L_0x00f1;
    L_0x00f0:
        goto L_0x0104;
    L_0x00f1:
        r0 = r2.getLayoutParams();
        r4 = r0;
        r4 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r4;
        r0 = r9.mLayoutWidget;
        r0.add(r3);
        r5 = r9.mTempMapIdToWidget;
        r0 = r9;
        r1 = r6;
        r0.applyConstraintsFromLayoutParams(r1, r2, r3, r4, r5);
    L_0x0104:
        r8 = r8 + 1;
        goto L_0x00e4;
    L_0x0107:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.setChildrenConstraints():void");
    }

    protected void applyConstraintsFromLayoutParams(boolean z, View view, ConstraintWidget constraintWidget, LayoutParams layoutParams, SparseArray<ConstraintWidget> sparseArray) {
        ConstraintLayout constraintLayout = this;
        View view2 = view;
        ConstraintWidget constraintWidget2 = constraintWidget;
        MarginLayoutParams marginLayoutParams = layoutParams;
        SparseArray<ConstraintWidget> sparseArray2 = sparseArray;
        layoutParams.validate();
        marginLayoutParams.helped = false;
        constraintWidget2.setVisibility(view.getVisibility());
        if (marginLayoutParams.isInPlaceholder) {
            constraintWidget2.setInPlaceholder(true);
            constraintWidget2.setVisibility(8);
        }
        constraintWidget2.setCompanionWidget(view2);
        if (!(marginLayoutParams.verticalDimensionFixed && marginLayoutParams.horizontalDimensionFixed)) {
            constraintLayout.mVariableDimensionsWidgets.add(constraintWidget2);
        }
        if (view2 instanceof ConstraintHelper) {
            ((ConstraintHelper) view2).resolveRtl(constraintWidget2, constraintLayout.mLayoutWidget.isRtl());
        }
        int i;
        int i2;
        float f;
        if (marginLayoutParams.isGuideline) {
            Guideline guideline = (Guideline) constraintWidget2;
            i = marginLayoutParams.resolvedGuideBegin;
            i2 = marginLayoutParams.resolvedGuideEnd;
            f = marginLayoutParams.resolvedGuidePercent;
            if (VERSION.SDK_INT < 17) {
                i = marginLayoutParams.guideBegin;
                i2 = marginLayoutParams.guideEnd;
                f = marginLayoutParams.guidePercent;
            }
            if (f != -1.0f) {
                guideline.setGuidePercent(f);
                return;
            } else if (i != -1) {
                guideline.setGuideBegin(i);
                return;
            } else if (i2 != -1) {
                guideline.setGuideEnd(i2);
                return;
            } else {
                return;
            }
        }
        int i3;
        int i4;
        int i5;
        ConstraintWidget constraintWidget3;
        ConstraintWidget constraintWidget4;
        Type type;
        float f2;
        ConstraintWidget constraintWidget5;
        float f3;
        String str;
        int i6 = marginLayoutParams.resolvedLeftToLeft;
        i = marginLayoutParams.resolvedLeftToRight;
        i2 = marginLayoutParams.resolvedRightToLeft;
        int i7 = marginLayoutParams.resolvedRightToRight;
        int i8 = marginLayoutParams.resolveGoneLeftMargin;
        int i9 = marginLayoutParams.resolveGoneRightMargin;
        float f4 = marginLayoutParams.resolvedHorizontalBias;
        if (VERSION.SDK_INT < 17) {
            i6 = marginLayoutParams.leftToLeft;
            i3 = marginLayoutParams.leftToRight;
            i2 = marginLayoutParams.rightToLeft;
            i7 = marginLayoutParams.rightToRight;
            i = marginLayoutParams.goneLeftMargin;
            i8 = marginLayoutParams.goneRightMargin;
            f4 = marginLayoutParams.horizontalBias;
            if (i6 == -1 && i3 == -1) {
                i9 = marginLayoutParams.startToStart;
                if (i9 != -1) {
                    i6 = i9;
                } else {
                    i9 = marginLayoutParams.startToEnd;
                    if (i9 != -1) {
                        i3 = i9;
                    }
                }
            }
            if (i2 == -1 && i7 == -1) {
                i9 = marginLayoutParams.endToStart;
                if (i9 != -1) {
                    i4 = i8;
                    i8 = i;
                } else {
                    i9 = marginLayoutParams.endToEnd;
                    if (i9 != -1) {
                        i4 = i8;
                        f = f4;
                        i8 = i;
                        i5 = i9;
                        i9 = i2;
                        i = marginLayoutParams.circleConstraint;
                        if (i == -1) {
                            constraintWidget3 = (ConstraintWidget) sparseArray2.get(i);
                            if (constraintWidget3 != null) {
                                constraintWidget2.connectCircularConstraint(constraintWidget3, marginLayoutParams.circleAngle, marginLayoutParams.circleRadius);
                            }
                        } else {
                            if (i6 == -1) {
                                constraintWidget4 = (ConstraintWidget) sparseArray2.get(i6);
                                if (constraintWidget4 == null) {
                                    type = Type.LEFT;
                                    f2 = f;
                                    constraintWidget.immediateConnect(type, constraintWidget4, type, marginLayoutParams.leftMargin, i8);
                                } else {
                                    f2 = f;
                                }
                            } else {
                                f2 = f;
                                if (i3 != -1) {
                                    constraintWidget4 = (ConstraintWidget) sparseArray2.get(i3);
                                    if (constraintWidget4 != null) {
                                        constraintWidget.immediateConnect(Type.LEFT, constraintWidget4, Type.RIGHT, marginLayoutParams.leftMargin, i8);
                                    }
                                }
                            }
                            if (i9 != -1) {
                                constraintWidget4 = (ConstraintWidget) sparseArray2.get(i9);
                                if (constraintWidget4 != null) {
                                    constraintWidget.immediateConnect(Type.RIGHT, constraintWidget4, Type.LEFT, marginLayoutParams.rightMargin, i4);
                                }
                            } else if (i5 != -1) {
                                constraintWidget4 = (ConstraintWidget) sparseArray2.get(i5);
                                if (constraintWidget4 != null) {
                                    type = Type.RIGHT;
                                    constraintWidget.immediateConnect(type, constraintWidget4, type, marginLayoutParams.rightMargin, i4);
                                }
                            }
                            i6 = marginLayoutParams.topToTop;
                            if (i6 == -1) {
                                constraintWidget4 = (ConstraintWidget) sparseArray2.get(i6);
                                if (constraintWidget4 != null) {
                                    type = Type.TOP;
                                    constraintWidget.immediateConnect(type, constraintWidget4, type, marginLayoutParams.topMargin, marginLayoutParams.goneTopMargin);
                                }
                            } else {
                                i6 = marginLayoutParams.topToBottom;
                                if (i6 != -1) {
                                    constraintWidget4 = (ConstraintWidget) sparseArray2.get(i6);
                                    if (constraintWidget4 != null) {
                                        constraintWidget.immediateConnect(Type.TOP, constraintWidget4, Type.BOTTOM, marginLayoutParams.topMargin, marginLayoutParams.goneTopMargin);
                                    }
                                }
                            }
                            i6 = marginLayoutParams.bottomToTop;
                            if (i6 == -1) {
                                constraintWidget4 = (ConstraintWidget) sparseArray2.get(i6);
                                if (constraintWidget4 != null) {
                                    constraintWidget.immediateConnect(Type.BOTTOM, constraintWidget4, Type.TOP, marginLayoutParams.bottomMargin, marginLayoutParams.goneBottomMargin);
                                }
                            } else {
                                i6 = marginLayoutParams.bottomToBottom;
                                if (i6 != -1) {
                                    constraintWidget4 = (ConstraintWidget) sparseArray2.get(i6);
                                    if (constraintWidget4 != null) {
                                        type = Type.BOTTOM;
                                        constraintWidget.immediateConnect(type, constraintWidget4, type, marginLayoutParams.bottomMargin, marginLayoutParams.goneBottomMargin);
                                    }
                                }
                            }
                            i6 = marginLayoutParams.baselineToBaseline;
                            if (i6 != -1) {
                                view2 = (View) constraintLayout.mChildrenByIds.get(i6);
                                constraintWidget5 = (ConstraintWidget) sparseArray2.get(marginLayoutParams.baselineToBaseline);
                                if (!(constraintWidget5 == null || view2 == null || !(view2.getLayoutParams() instanceof LayoutParams))) {
                                    LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
                                    marginLayoutParams.needsBaseline = true;
                                    layoutParams2.needsBaseline = true;
                                    constraintWidget2.getAnchor(Type.BASELINE).connect(constraintWidget5.getAnchor(Type.BASELINE), 0, -1, true);
                                    constraintWidget2.setHasBaseline(true);
                                    layoutParams2.widget.setHasBaseline(true);
                                    constraintWidget2.getAnchor(Type.TOP).reset();
                                    constraintWidget2.getAnchor(Type.BOTTOM).reset();
                                }
                            }
                            f4 = f2;
                            if (f4 >= 0.0f) {
                                constraintWidget2.setHorizontalBiasPercent(f4);
                            }
                            f3 = marginLayoutParams.verticalBias;
                            if (f3 >= 0.0f) {
                                constraintWidget2.setVerticalBiasPercent(f3);
                            }
                        }
                        if (z && !(marginLayoutParams.editorAbsoluteX == -1 && marginLayoutParams.editorAbsoluteY == -1)) {
                            constraintWidget2.setOrigin(marginLayoutParams.editorAbsoluteX, marginLayoutParams.editorAbsoluteY);
                        }
                        if (!marginLayoutParams.horizontalDimensionFixed) {
                            constraintWidget2.setHorizontalDimensionBehaviour(DimensionBehaviour.FIXED);
                            constraintWidget2.setWidth(marginLayoutParams.width);
                            if (marginLayoutParams.width == -2) {
                                constraintWidget2.setHorizontalDimensionBehaviour(DimensionBehaviour.WRAP_CONTENT);
                            }
                        } else if (marginLayoutParams.width != -1) {
                            if (marginLayoutParams.constrainedWidth) {
                                constraintWidget2.setHorizontalDimensionBehaviour(DimensionBehaviour.MATCH_PARENT);
                            } else {
                                constraintWidget2.setHorizontalDimensionBehaviour(DimensionBehaviour.MATCH_CONSTRAINT);
                            }
                            constraintWidget2.getAnchor(Type.LEFT).mMargin = marginLayoutParams.leftMargin;
                            constraintWidget2.getAnchor(Type.RIGHT).mMargin = marginLayoutParams.rightMargin;
                        } else {
                            constraintWidget2.setHorizontalDimensionBehaviour(DimensionBehaviour.MATCH_CONSTRAINT);
                            constraintWidget2.setWidth(0);
                        }
                        if (!marginLayoutParams.verticalDimensionFixed) {
                            constraintWidget2.setVerticalDimensionBehaviour(DimensionBehaviour.FIXED);
                            constraintWidget2.setHeight(marginLayoutParams.height);
                            if (marginLayoutParams.height == -2) {
                                constraintWidget2.setVerticalDimensionBehaviour(DimensionBehaviour.WRAP_CONTENT);
                            }
                        } else if (marginLayoutParams.height != -1) {
                            if (marginLayoutParams.constrainedHeight) {
                                constraintWidget2.setVerticalDimensionBehaviour(DimensionBehaviour.MATCH_PARENT);
                            } else {
                                constraintWidget2.setVerticalDimensionBehaviour(DimensionBehaviour.MATCH_CONSTRAINT);
                            }
                            constraintWidget2.getAnchor(Type.TOP).mMargin = marginLayoutParams.topMargin;
                            constraintWidget2.getAnchor(Type.BOTTOM).mMargin = marginLayoutParams.bottomMargin;
                        } else {
                            constraintWidget2.setVerticalDimensionBehaviour(DimensionBehaviour.MATCH_CONSTRAINT);
                            constraintWidget2.setHeight(0);
                        }
                        str = marginLayoutParams.dimensionRatio;
                        if (str != null) {
                            constraintWidget2.setDimensionRatio(str);
                        }
                        constraintWidget2.setHorizontalWeight(marginLayoutParams.horizontalWeight);
                        constraintWidget2.setVerticalWeight(marginLayoutParams.verticalWeight);
                        constraintWidget2.setHorizontalChainStyle(marginLayoutParams.horizontalChainStyle);
                        constraintWidget2.setVerticalChainStyle(marginLayoutParams.verticalChainStyle);
                        constraintWidget2.setHorizontalMatchStyle(marginLayoutParams.matchConstraintDefaultWidth, marginLayoutParams.matchConstraintMinWidth, marginLayoutParams.matchConstraintMaxWidth, marginLayoutParams.matchConstraintPercentWidth);
                        constraintWidget2.setVerticalMatchStyle(marginLayoutParams.matchConstraintDefaultHeight, marginLayoutParams.matchConstraintMinHeight, marginLayoutParams.matchConstraintMaxHeight, marginLayoutParams.matchConstraintPercentHeight);
                    }
                }
            }
            i9 = i2;
            i4 = i8;
            i8 = i;
        } else {
            i3 = i;
            i4 = i9;
            i9 = i2;
        }
        float f5 = f4;
        i5 = i7;
        f = f5;
        i = marginLayoutParams.circleConstraint;
        if (i == -1) {
            if (i6 == -1) {
                f2 = f;
                if (i3 != -1) {
                    constraintWidget4 = (ConstraintWidget) sparseArray2.get(i3);
                    if (constraintWidget4 != null) {
                        constraintWidget.immediateConnect(Type.LEFT, constraintWidget4, Type.RIGHT, marginLayoutParams.leftMargin, i8);
                    }
                }
            } else {
                constraintWidget4 = (ConstraintWidget) sparseArray2.get(i6);
                if (constraintWidget4 == null) {
                    f2 = f;
                } else {
                    type = Type.LEFT;
                    f2 = f;
                    constraintWidget.immediateConnect(type, constraintWidget4, type, marginLayoutParams.leftMargin, i8);
                }
            }
            if (i9 != -1) {
                constraintWidget4 = (ConstraintWidget) sparseArray2.get(i9);
                if (constraintWidget4 != null) {
                    constraintWidget.immediateConnect(Type.RIGHT, constraintWidget4, Type.LEFT, marginLayoutParams.rightMargin, i4);
                }
            } else if (i5 != -1) {
                constraintWidget4 = (ConstraintWidget) sparseArray2.get(i5);
                if (constraintWidget4 != null) {
                    type = Type.RIGHT;
                    constraintWidget.immediateConnect(type, constraintWidget4, type, marginLayoutParams.rightMargin, i4);
                }
            }
            i6 = marginLayoutParams.topToTop;
            if (i6 == -1) {
                i6 = marginLayoutParams.topToBottom;
                if (i6 != -1) {
                    constraintWidget4 = (ConstraintWidget) sparseArray2.get(i6);
                    if (constraintWidget4 != null) {
                        constraintWidget.immediateConnect(Type.TOP, constraintWidget4, Type.BOTTOM, marginLayoutParams.topMargin, marginLayoutParams.goneTopMargin);
                    }
                }
            } else {
                constraintWidget4 = (ConstraintWidget) sparseArray2.get(i6);
                if (constraintWidget4 != null) {
                    type = Type.TOP;
                    constraintWidget.immediateConnect(type, constraintWidget4, type, marginLayoutParams.topMargin, marginLayoutParams.goneTopMargin);
                }
            }
            i6 = marginLayoutParams.bottomToTop;
            if (i6 == -1) {
                i6 = marginLayoutParams.bottomToBottom;
                if (i6 != -1) {
                    constraintWidget4 = (ConstraintWidget) sparseArray2.get(i6);
                    if (constraintWidget4 != null) {
                        type = Type.BOTTOM;
                        constraintWidget.immediateConnect(type, constraintWidget4, type, marginLayoutParams.bottomMargin, marginLayoutParams.goneBottomMargin);
                    }
                }
            } else {
                constraintWidget4 = (ConstraintWidget) sparseArray2.get(i6);
                if (constraintWidget4 != null) {
                    constraintWidget.immediateConnect(Type.BOTTOM, constraintWidget4, Type.TOP, marginLayoutParams.bottomMargin, marginLayoutParams.goneBottomMargin);
                }
            }
            i6 = marginLayoutParams.baselineToBaseline;
            if (i6 != -1) {
                view2 = (View) constraintLayout.mChildrenByIds.get(i6);
                constraintWidget5 = (ConstraintWidget) sparseArray2.get(marginLayoutParams.baselineToBaseline);
                LayoutParams layoutParams22 = (LayoutParams) view2.getLayoutParams();
                marginLayoutParams.needsBaseline = true;
                layoutParams22.needsBaseline = true;
                constraintWidget2.getAnchor(Type.BASELINE).connect(constraintWidget5.getAnchor(Type.BASELINE), 0, -1, true);
                constraintWidget2.setHasBaseline(true);
                layoutParams22.widget.setHasBaseline(true);
                constraintWidget2.getAnchor(Type.TOP).reset();
                constraintWidget2.getAnchor(Type.BOTTOM).reset();
            }
            f4 = f2;
            if (f4 >= 0.0f) {
                constraintWidget2.setHorizontalBiasPercent(f4);
            }
            f3 = marginLayoutParams.verticalBias;
            if (f3 >= 0.0f) {
                constraintWidget2.setVerticalBiasPercent(f3);
            }
        } else {
            constraintWidget3 = (ConstraintWidget) sparseArray2.get(i);
            if (constraintWidget3 != null) {
                constraintWidget2.connectCircularConstraint(constraintWidget3, marginLayoutParams.circleAngle, marginLayoutParams.circleRadius);
            }
        }
        constraintWidget2.setOrigin(marginLayoutParams.editorAbsoluteX, marginLayoutParams.editorAbsoluteY);
        if (!marginLayoutParams.horizontalDimensionFixed) {
            constraintWidget2.setHorizontalDimensionBehaviour(DimensionBehaviour.FIXED);
            constraintWidget2.setWidth(marginLayoutParams.width);
            if (marginLayoutParams.width == -2) {
                constraintWidget2.setHorizontalDimensionBehaviour(DimensionBehaviour.WRAP_CONTENT);
            }
        } else if (marginLayoutParams.width != -1) {
            constraintWidget2.setHorizontalDimensionBehaviour(DimensionBehaviour.MATCH_CONSTRAINT);
            constraintWidget2.setWidth(0);
        } else {
            if (marginLayoutParams.constrainedWidth) {
                constraintWidget2.setHorizontalDimensionBehaviour(DimensionBehaviour.MATCH_PARENT);
            } else {
                constraintWidget2.setHorizontalDimensionBehaviour(DimensionBehaviour.MATCH_CONSTRAINT);
            }
            constraintWidget2.getAnchor(Type.LEFT).mMargin = marginLayoutParams.leftMargin;
            constraintWidget2.getAnchor(Type.RIGHT).mMargin = marginLayoutParams.rightMargin;
        }
        if (!marginLayoutParams.verticalDimensionFixed) {
            constraintWidget2.setVerticalDimensionBehaviour(DimensionBehaviour.FIXED);
            constraintWidget2.setHeight(marginLayoutParams.height);
            if (marginLayoutParams.height == -2) {
                constraintWidget2.setVerticalDimensionBehaviour(DimensionBehaviour.WRAP_CONTENT);
            }
        } else if (marginLayoutParams.height != -1) {
            constraintWidget2.setVerticalDimensionBehaviour(DimensionBehaviour.MATCH_CONSTRAINT);
            constraintWidget2.setHeight(0);
        } else {
            if (marginLayoutParams.constrainedHeight) {
                constraintWidget2.setVerticalDimensionBehaviour(DimensionBehaviour.MATCH_PARENT);
            } else {
                constraintWidget2.setVerticalDimensionBehaviour(DimensionBehaviour.MATCH_CONSTRAINT);
            }
            constraintWidget2.getAnchor(Type.TOP).mMargin = marginLayoutParams.topMargin;
            constraintWidget2.getAnchor(Type.BOTTOM).mMargin = marginLayoutParams.bottomMargin;
        }
        str = marginLayoutParams.dimensionRatio;
        if (str != null) {
            constraintWidget2.setDimensionRatio(str);
        }
        constraintWidget2.setHorizontalWeight(marginLayoutParams.horizontalWeight);
        constraintWidget2.setVerticalWeight(marginLayoutParams.verticalWeight);
        constraintWidget2.setHorizontalChainStyle(marginLayoutParams.horizontalChainStyle);
        constraintWidget2.setVerticalChainStyle(marginLayoutParams.verticalChainStyle);
        constraintWidget2.setHorizontalMatchStyle(marginLayoutParams.matchConstraintDefaultWidth, marginLayoutParams.matchConstraintMinWidth, marginLayoutParams.matchConstraintMaxWidth, marginLayoutParams.matchConstraintPercentWidth);
        constraintWidget2.setVerticalMatchStyle(marginLayoutParams.matchConstraintDefaultHeight, marginLayoutParams.matchConstraintMinHeight, marginLayoutParams.matchConstraintMaxHeight, marginLayoutParams.matchConstraintPercentHeight);
    }

    private final ConstraintWidget getTargetWidget(int i) {
        if (i == 0) {
            return this.mLayoutWidget;
        }
        View view = (View) this.mChildrenByIds.get(i);
        if (view == null) {
            view = findViewById(i);
            if (!(view == null || view == this || view.getParent() != this)) {
                onViewAdded(view);
            }
        }
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view == null) {
            i = 0;
        } else {
            i = ((LayoutParams) view.getLayoutParams()).widget;
        }
        return i;
    }

    public final ConstraintWidget getViewWidget(View view) {
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view == null) {
            view = null;
        } else {
            view = ((LayoutParams) view.getLayoutParams()).widget;
        }
        return view;
    }

    public void fillMetrics(Metrics metrics) {
        this.mMetrics = metrics;
        this.mLayoutWidget.fillMetrics(metrics);
    }

    protected void resolveSystem(ConstraintWidgetContainer constraintWidgetContainer, int i, int i2, int i3) {
        int paddingEnd;
        int i4;
        ConstraintLayout constraintLayout = this;
        int mode = MeasureSpec.getMode(i2);
        int size = MeasureSpec.getSize(i2);
        int mode2 = MeasureSpec.getMode(i3);
        int size2 = MeasureSpec.getSize(i3);
        int paddingTop = getPaddingTop();
        int paddingBottom = paddingTop + getPaddingBottom();
        int i5 = 0;
        if (VERSION.SDK_INT >= 17) {
            i5 = getPaddingStart();
            paddingEnd = getPaddingEnd() + i5;
        } else {
            paddingEnd = 0;
        }
        if (paddingEnd == 0) {
            paddingEnd = getPaddingLeft();
            i4 = paddingEnd;
            paddingEnd = getPaddingRight() + paddingEnd;
        } else {
            i4 = i5;
        }
        int i6 = size - paddingEnd;
        int i7 = size2 - paddingBottom;
        setSelfDimensionBehaviour(constraintWidgetContainer, mode, i6, mode2, i7);
        constraintWidgetContainer.measure(i, mode, i6, mode2, i7, constraintLayout.mLastMeasureWidth, constraintLayout.mLastMeasureHeight, i4, paddingTop);
    }

    protected void resolveMeasuredDimension(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        i3 += getPaddingLeft() + getPaddingRight();
        i4 += getPaddingTop() + getPaddingBottom();
        if (VERSION.SDK_INT >= 11) {
            i2 = ViewGroup.resolveSizeAndState(i4, i2, 0) & 16777215;
            i = Math.min(this.mMaxWidth, ViewGroup.resolveSizeAndState(i3, i, 0) & 16777215);
            i2 = Math.min(this.mMaxHeight, i2);
            if (z) {
                i |= 16777216;
            }
            if (z2) {
                i2 |= 16777216;
            }
            setMeasuredDimension(i, i2);
            this.mLastMeasureWidth = i;
            this.mLastMeasureHeight = i2;
            return;
        }
        setMeasuredDimension(i3, i4);
        this.mLastMeasureWidth = i3;
        this.mLastMeasureHeight = i4;
    }

    protected void onMeasure(int i, int i2) {
        this.mOnMeasureWidthMeasureSpec = i;
        this.mOnMeasureHeightMeasureSpec = i2;
        this.mLayoutWidget.setRtl(isRtl());
        if (this.mDirtyHierarchy) {
            this.mDirtyHierarchy = false;
            if (updateHierarchy()) {
                this.mLayoutWidget.updateHierarchy();
            }
        }
        resolveSystem(this.mLayoutWidget, this.mOptimizationLevel, i, i2);
        resolveMeasuredDimension(i, i2, this.mLayoutWidget.getWidth(), this.mLayoutWidget.getHeight(), this.mLayoutWidget.isWidthMeasuredTooSmall(), this.mLayoutWidget.isHeightMeasuredTooSmall());
    }

    protected boolean isRtl() {
        if (VERSION.SDK_INT < 17) {
            return false;
        }
        if (((getContext().getApplicationInfo().flags & 4194304) != 0 ? 1 : null) == null || 1 != getLayoutDirection()) {
            return false;
        }
        return true;
    }

    protected void setSelfDimensionBehaviour(ConstraintWidgetContainer constraintWidgetContainer, int i, int i2, int i3, int i4) {
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        if (i != Integer.MIN_VALUE) {
            if (i == 0) {
                i = DimensionBehaviour.WRAP_CONTENT;
            } else if (i != 1073741824) {
                i = dimensionBehaviour;
            } else {
                i2 = Math.min(this.mMaxWidth, i2);
                i = dimensionBehaviour;
            }
            i2 = 0;
        } else {
            i = DimensionBehaviour.WRAP_CONTENT;
        }
        if (i3 != Integer.MIN_VALUE) {
            if (i3 == 0) {
                dimensionBehaviour = DimensionBehaviour.WRAP_CONTENT;
            } else if (i3 == 1073741824) {
                i4 = Math.min(this.mMaxHeight, i4);
            }
            i4 = 0;
        } else {
            dimensionBehaviour = DimensionBehaviour.WRAP_CONTENT;
        }
        if (!(i2 == constraintWidgetContainer.getWidth() && i4 == constraintWidgetContainer.getHeight())) {
            constraintWidgetContainer.invalidateMeasures();
        }
        constraintWidgetContainer.setX(0);
        constraintWidgetContainer.setY(0);
        constraintWidgetContainer.setMaxWidth(this.mMaxWidth);
        constraintWidgetContainer.setMaxHeight(this.mMaxHeight);
        constraintWidgetContainer.setMinWidth(0);
        constraintWidgetContainer.setMinHeight(0);
        constraintWidgetContainer.setHorizontalDimensionBehaviour(i);
        constraintWidgetContainer.setWidth(i2);
        constraintWidgetContainer.setVerticalDimensionBehaviour(dimensionBehaviour);
        constraintWidgetContainer.setHeight(i4);
        constraintWidgetContainer.setMinWidth(this.mMinWidth - paddingLeft);
        constraintWidgetContainer.setMinHeight(this.mMinHeight - paddingTop);
    }

    public void setState(int i, int i2, int i3) {
        ConstraintLayoutStates constraintLayoutStates = this.mConstraintLayoutSpec;
        if (constraintLayoutStates != null) {
            constraintLayoutStates.updateConstraints(i, (float) i2, (float) i3);
        }
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        z = getChildCount();
        i = isInEditMode();
        boolean z2 = false;
        for (boolean z3 = false; z3 < z; z3++) {
            i4 = getChildAt(z3);
            LayoutParams layoutParams = (LayoutParams) i4.getLayoutParams();
            ConstraintWidget constraintWidget = layoutParams.widget;
            if (i4.getVisibility() != 8 || layoutParams.isGuideline || layoutParams.isHelper || layoutParams.isVirtualGroup || i != 0) {
                if (!layoutParams.isInPlaceholder) {
                    int x = constraintWidget.getX();
                    int y = constraintWidget.getY();
                    int width = constraintWidget.getWidth() + x;
                    int height = constraintWidget.getHeight() + y;
                    i4.layout(x, y, width, height);
                    if (i4 instanceof Placeholder) {
                        i4 = ((Placeholder) i4).getContent();
                        if (i4 != 0) {
                            i4.setVisibility(0);
                            i4.layout(x, y, width, height);
                        }
                    }
                }
            }
        }
        z = this.mConstraintHelpers.size();
        if (z <= false) {
            while (z2 < z) {
                ((ConstraintHelper) this.mConstraintHelpers.get(z2)).updatePostLayout(this);
                z2++;
            }
        }
    }

    public void setOptimizationLevel(int i) {
        this.mOptimizationLevel = i;
        this.mLayoutWidget.setOptimizationLevel(i);
    }

    public int getOptimizationLevel() {
        return this.mLayoutWidget.getOptimizationLevel();
    }

    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    protected LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    protected android.view.ViewGroup.LayoutParams generateLayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    protected boolean checkLayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public void setConstraintSet(ConstraintSet constraintSet) {
        this.mConstraintSet = constraintSet;
    }

    public View getViewById(int i) {
        return (View) this.mChildrenByIds.get(i);
    }

    protected void dispatchDraw(Canvas canvas) {
        int size;
        ArrayList arrayList = this.mConstraintHelpers;
        if (arrayList != null) {
            size = arrayList.size();
            if (size > 0) {
                for (int i = 0; i < size; i++) {
                    ((ConstraintHelper) r0.mConstraintHelpers.get(i)).updatePreDraw(r0);
                }
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            size = getChildCount();
            float width = (float) getWidth();
            float height = (float) getHeight();
            for (int i2 = 0; i2 < size; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8) {
                    Object tag = childAt.getTag();
                    if (tag != null && (tag instanceof String)) {
                        String[] split = ((String) tag).split(",");
                        if (split.length == 4) {
                            int parseInt = Integer.parseInt(split[0]);
                            int parseInt2 = Integer.parseInt(split[1]);
                            parseInt = (int) ((((float) parseInt) / 1080.0f) * width);
                            parseInt2 = (int) ((((float) parseInt2) / 1920.0f) * height);
                            int parseInt3 = (int) ((((float) Integer.parseInt(split[2])) / 1080.0f) * width);
                            int parseInt4 = (int) ((((float) Integer.parseInt(split[3])) / 1920.0f) * height);
                            Paint paint = new Paint();
                            paint.setColor(SupportMenu.CATEGORY_MASK);
                            float f = (float) parseInt;
                            float f2 = (float) (parseInt + parseInt3);
                            Canvas canvas2 = canvas;
                            float f3 = (float) parseInt2;
                            float f4 = f;
                            float f5 = f;
                            f = f3;
                            Paint paint2 = paint;
                            float f6 = f2;
                            Paint paint3 = paint2;
                            canvas2.drawLine(f4, f, f6, f3, paint3);
                            float f7 = (float) (parseInt2 + parseInt4);
                            f4 = f2;
                            float f8 = f7;
                            canvas2.drawLine(f4, f, f6, f8, paint3);
                            f = f7;
                            f6 = f5;
                            canvas2.drawLine(f4, f, f6, f8, paint3);
                            f4 = f5;
                            canvas2.drawLine(f4, f, f6, f3, paint3);
                            paint = paint2;
                            paint.setColor(-16711936);
                            Paint paint4 = paint;
                            f6 = f2;
                            paint3 = paint4;
                            canvas2.drawLine(f4, f3, f6, f7, paint3);
                            canvas2.drawLine(f4, f7, f6, f3, paint3);
                        }
                    }
                }
            }
        }
    }

    public void setOnConstraintsChanged(ConstraintsChangedListener constraintsChangedListener) {
        this.mConstraintsChangedListener = constraintsChangedListener;
        ConstraintLayoutStates constraintLayoutStates = this.mConstraintLayoutSpec;
        if (constraintLayoutStates != null) {
            constraintLayoutStates.setOnConstraintsChanged(constraintsChangedListener);
        }
    }

    public void loadLayoutDescription(int r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = 0;
        if (r4 == 0) goto L_0x0012;
    L_0x0003:
        r1 = new androidx.constraintlayout.widget.ConstraintLayoutStates;	 Catch:{ NotFoundException -> 0x000f }
        r2 = r3.getContext();	 Catch:{ NotFoundException -> 0x000f }
        r1.<init>(r2, r3, r4);	 Catch:{ NotFoundException -> 0x000f }
        r3.mConstraintLayoutSpec = r1;	 Catch:{ NotFoundException -> 0x000f }
        goto L_0x0014;
    L_0x000f:
        r3.mConstraintLayoutSpec = r0;
        goto L_0x0014;
    L_0x0012:
        r3.mConstraintLayoutSpec = r0;
    L_0x0014:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.loadLayoutDescription(int):void");
    }

    public void requestLayout() {
        markHierarchyDirty();
        super.requestLayout();
    }

    public void forceLayout() {
        markHierarchyDirty();
        super.forceLayout();
    }

    private void markHierarchyDirty() {
        this.mDirtyHierarchy = true;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
    }
}
