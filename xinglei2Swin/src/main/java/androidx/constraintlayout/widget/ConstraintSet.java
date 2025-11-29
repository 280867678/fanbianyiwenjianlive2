package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.utils.Easing;
import androidx.constraintlayout.motion.widget.Debug;
import androidx.constraintlayout.motion.widget.MotionScene;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import androidx.constraintlayout.widget.ConstraintAttribute.AttributeType;
import androidx.constraintlayout.widget.Constraints.LayoutParams;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.common.utils.IOUtils;
import java.io.PrintStream;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.text.Typography;

public class ConstraintSet {
    private static final int ALPHA = 43;
    private static final int ANIMATE_RELATIVE_TO = 64;
    private static final int BARRIER_ALLOWS_GONE_WIDGETS = 75;
    private static final int BARRIER_DIRECTION = 72;
    private static final int BARRIER_MARGIN = 73;
    private static final int BARRIER_TYPE = 1;
    public static final int BASELINE = 5;
    private static final int BASELINE_TO_BASELINE = 1;
    public static final int BOTTOM = 4;
    private static final int BOTTOM_MARGIN = 2;
    private static final int BOTTOM_TO_BOTTOM = 3;
    private static final int BOTTOM_TO_TOP = 4;
    public static final int CHAIN_PACKED = 2;
    public static final int CHAIN_SPREAD = 0;
    public static final int CHAIN_SPREAD_INSIDE = 1;
    private static final int CHAIN_USE_RTL = 71;
    private static final int CIRCLE = 61;
    private static final int CIRCLE_ANGLE = 63;
    private static final int CIRCLE_RADIUS = 62;
    private static final int CONSTRAINED_HEIGHT = 81;
    private static final int CONSTRAINED_WIDTH = 80;
    private static final int CONSTRAINT_REFERENCED_IDS = 74;
    private static final int CONSTRAINT_TAG = 77;
    private static final boolean DEBUG = false;
    private static final int DIMENSION_RATIO = 5;
    private static final int DRAW_PATH = 66;
    private static final int EDITOR_ABSOLUTE_X = 6;
    private static final int EDITOR_ABSOLUTE_Y = 7;
    private static final int ELEVATION = 44;
    public static final int END = 7;
    private static final int END_MARGIN = 8;
    private static final int END_TO_END = 9;
    private static final int END_TO_START = 10;
    private static final String ERROR_MESSAGE = "XML parser error must be within a Constraint ";
    public static final int GONE = 8;
    private static final int GONE_BOTTOM_MARGIN = 11;
    private static final int GONE_END_MARGIN = 12;
    private static final int GONE_LEFT_MARGIN = 13;
    private static final int GONE_RIGHT_MARGIN = 14;
    private static final int GONE_START_MARGIN = 15;
    private static final int GONE_TOP_MARGIN = 16;
    private static final int GUIDE_BEGIN = 17;
    private static final int GUIDE_END = 18;
    private static final int GUIDE_PERCENT = 19;
    private static final int HEIGHT_DEFAULT = 55;
    private static final int HEIGHT_MAX = 57;
    private static final int HEIGHT_MIN = 59;
    private static final int HEIGHT_PERCENT = 70;
    public static final int HORIZONTAL = 0;
    private static final int HORIZONTAL_BIAS = 20;
    public static final int HORIZONTAL_GUIDELINE = 0;
    private static final int HORIZONTAL_STYLE = 41;
    private static final int HORIZONTAL_WEIGHT = 39;
    public static final int INVISIBLE = 4;
    private static final int LAYOUT_HEIGHT = 21;
    private static final int LAYOUT_VISIBILITY = 22;
    private static final int LAYOUT_WIDTH = 23;
    public static final int LEFT = 1;
    private static final int LEFT_MARGIN = 24;
    private static final int LEFT_TO_LEFT = 25;
    private static final int LEFT_TO_RIGHT = 26;
    public static final int MATCH_CONSTRAINT = 0;
    public static final int MATCH_CONSTRAINT_SPREAD = 0;
    public static final int MATCH_CONSTRAINT_WRAP = 1;
    private static final int MOTION_STAGGER = 79;
    private static final int ORIENTATION = 27;
    public static final int PARENT_ID = 0;
    private static final int PATH_MOTION_ARC = 76;
    private static final int PROGRESS = 68;
    public static final int RIGHT = 2;
    private static final int RIGHT_MARGIN = 28;
    private static final int RIGHT_TO_LEFT = 29;
    private static final int RIGHT_TO_RIGHT = 30;
    private static final int ROTATION = 60;
    private static final int ROTATION_X = 45;
    private static final int ROTATION_Y = 46;
    private static final int SCALE_X = 47;
    private static final int SCALE_Y = 48;
    public static final int START = 6;
    private static final int START_MARGIN = 31;
    private static final int START_TO_END = 32;
    private static final int START_TO_START = 33;
    private static final String TAG = "ConstraintSet";
    public static final int TOP = 3;
    private static final int TOP_MARGIN = 34;
    private static final int TOP_TO_BOTTOM = 35;
    private static final int TOP_TO_TOP = 36;
    private static final int TRANSFORM_PIVOT_X = 49;
    private static final int TRANSFORM_PIVOT_Y = 50;
    private static final int TRANSITION_EASING = 65;
    private static final int TRANSITION_PATH_ROTATE = 67;
    private static final int TRANSLATION_X = 51;
    private static final int TRANSLATION_Y = 52;
    private static final int TRANSLATION_Z = 53;
    public static final int UNSET = -1;
    private static final int UNUSED = 82;
    public static final int VERTICAL = 1;
    private static final int VERTICAL_BIAS = 37;
    public static final int VERTICAL_GUIDELINE = 1;
    private static final int VERTICAL_STYLE = 42;
    private static final int VERTICAL_WEIGHT = 40;
    private static final int VIEW_ID = 38;
    private static final int[] VISIBILITY_FLAGS = new int[]{0, 4, 8};
    private static final int VISIBILITY_MODE = 78;
    public static final int VISIBILITY_MODE_IGNORE = 1;
    public static final int VISIBILITY_MODE_NORMAL = 0;
    public static final int VISIBLE = 0;
    private static final int WIDTH_DEFAULT = 54;
    private static final int WIDTH_MAX = 56;
    private static final int WIDTH_MIN = 58;
    private static final int WIDTH_PERCENT = 69;
    public static final int WRAP_CONTENT = -2;
    private static SparseIntArray mapToConstant = new SparseIntArray();
    private HashMap<Integer, Constraint> mConstraints = new HashMap();
    private boolean mForceId = true;
    private HashMap<String, ConstraintAttribute> mSavedAttributes = new HashMap();
    private boolean mValidate;

    public static class Constraint {
        public final Layout layout = new Layout();
        public HashMap<String, ConstraintAttribute> mCustomConstraints = new HashMap();
        int mViewId;
        public final Motion motion = new Motion();
        public final PropertySet propertySet = new PropertySet();
        public final Transform transform = new Transform();

        private ConstraintAttribute get(String str, AttributeType attributeType) {
            if (this.mCustomConstraints.containsKey(str)) {
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.mCustomConstraints.get(str);
                if (constraintAttribute.getType() == attributeType) {
                    return constraintAttribute;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("ConstraintAttribute is already a ");
                stringBuilder.append(constraintAttribute.getType().name());
                throw new IllegalArgumentException(stringBuilder.toString());
            }
            ConstraintAttribute constraintAttribute2 = new ConstraintAttribute(str, attributeType);
            this.mCustomConstraints.put(str, constraintAttribute2);
            return constraintAttribute2;
        }

        private void setStringValue(String str, String str2) {
            get(str, AttributeType.STRING_TYPE).setStringValue(str2);
        }

        private void setFloatValue(String str, float f) {
            get(str, AttributeType.FLOAT_TYPE).setFloatValue(f);
        }

        private void setIntValue(String str, int i) {
            get(str, AttributeType.INT_TYPE).setIntValue(i);
        }

        private void setColorValue(String str, int i) {
            get(str, AttributeType.COLOR_TYPE).setColorValue(i);
        }

        public Constraint clone() {
            Constraint constraint = new Constraint();
            constraint.layout.copyFrom(this.layout);
            constraint.motion.copyFrom(this.motion);
            constraint.propertySet.copyFrom(this.propertySet);
            constraint.transform.copyFrom(this.transform);
            constraint.mViewId = this.mViewId;
            return constraint;
        }

        private void fillFromConstraints(ConstraintHelper constraintHelper, int i, LayoutParams layoutParams) {
            fillFromConstraints(i, layoutParams);
            if ((constraintHelper instanceof Barrier) != 0) {
                i = this.layout;
                i.mHelperType = 1;
                Barrier barrier = (Barrier) constraintHelper;
                i.mBarrierDirection = barrier.getType();
                this.layout.mReferenceIds = barrier.getReferencedIds();
                this.layout.mBarrierMargin = barrier.getMargin();
            }
        }

        private void fillFromConstraints(int i, LayoutParams layoutParams) {
            fillFrom(i, layoutParams);
            this.propertySet.alpha = layoutParams.alpha;
            i = this.transform;
            i.rotation = layoutParams.rotation;
            i.rotationX = layoutParams.rotationX;
            i.rotationY = layoutParams.rotationY;
            i.scaleX = layoutParams.scaleX;
            i.scaleY = layoutParams.scaleY;
            i.transformPivotX = layoutParams.transformPivotX;
            i.transformPivotY = layoutParams.transformPivotY;
            i.translationX = layoutParams.translationX;
            i.translationY = layoutParams.translationY;
            i.translationZ = layoutParams.translationZ;
            i.elevation = layoutParams.elevation;
            i.applyElevation = layoutParams.applyElevation;
        }

        private void fillFrom(int i, ConstraintLayout.LayoutParams layoutParams) {
            this.mViewId = i;
            i = this.layout;
            i.leftToLeft = layoutParams.leftToLeft;
            i.leftToRight = layoutParams.leftToRight;
            i.rightToLeft = layoutParams.rightToLeft;
            i.rightToRight = layoutParams.rightToRight;
            i.topToTop = layoutParams.topToTop;
            i.topToBottom = layoutParams.topToBottom;
            i.bottomToTop = layoutParams.bottomToTop;
            i.bottomToBottom = layoutParams.bottomToBottom;
            i.baselineToBaseline = layoutParams.baselineToBaseline;
            i.startToEnd = layoutParams.startToEnd;
            i.startToStart = layoutParams.startToStart;
            i.endToStart = layoutParams.endToStart;
            i.endToEnd = layoutParams.endToEnd;
            i.horizontalBias = layoutParams.horizontalBias;
            i.verticalBias = layoutParams.verticalBias;
            i.dimensionRatio = layoutParams.dimensionRatio;
            i.circleConstraint = layoutParams.circleConstraint;
            i.circleRadius = layoutParams.circleRadius;
            i.circleAngle = layoutParams.circleAngle;
            i.editorAbsoluteX = layoutParams.editorAbsoluteX;
            i.editorAbsoluteY = layoutParams.editorAbsoluteY;
            i.orientation = layoutParams.orientation;
            i.guidePercent = layoutParams.guidePercent;
            i.guideBegin = layoutParams.guideBegin;
            i.guideEnd = layoutParams.guideEnd;
            i.mWidth = layoutParams.width;
            this.layout.mHeight = layoutParams.height;
            i = this.layout;
            i.leftMargin = layoutParams.leftMargin;
            i.rightMargin = layoutParams.rightMargin;
            i.topMargin = layoutParams.topMargin;
            i.bottomMargin = layoutParams.bottomMargin;
            i.verticalWeight = layoutParams.verticalWeight;
            i.horizontalWeight = layoutParams.horizontalWeight;
            i.verticalChainStyle = layoutParams.verticalChainStyle;
            i.horizontalChainStyle = layoutParams.horizontalChainStyle;
            i.constrainedWidth = layoutParams.constrainedWidth;
            i.constrainedHeight = layoutParams.constrainedHeight;
            i.widthDefault = layoutParams.matchConstraintDefaultWidth;
            i.heightDefault = layoutParams.matchConstraintDefaultHeight;
            i.widthMax = layoutParams.matchConstraintMaxWidth;
            i.heightMax = layoutParams.matchConstraintMaxHeight;
            i.widthMin = layoutParams.matchConstraintMinWidth;
            i.heightMin = layoutParams.matchConstraintMinHeight;
            i.widthPercent = layoutParams.matchConstraintPercentWidth;
            i.heightPercent = layoutParams.matchConstraintPercentHeight;
            i.mConstraintTag = layoutParams.constraintTag;
            i.goneTopMargin = layoutParams.goneTopMargin;
            i.goneBottomMargin = layoutParams.goneBottomMargin;
            i.goneLeftMargin = layoutParams.goneLeftMargin;
            i.goneRightMargin = layoutParams.goneRightMargin;
            i.goneStartMargin = layoutParams.goneStartMargin;
            i.goneEndMargin = layoutParams.goneEndMargin;
            if (VERSION.SDK_INT >= 17) {
                i.endMargin = layoutParams.getMarginEnd();
                this.layout.startMargin = layoutParams.getMarginStart();
            }
        }

        public void applyTo(ConstraintLayout.LayoutParams layoutParams) {
            Layout layout = this.layout;
            layoutParams.leftToLeft = layout.leftToLeft;
            layoutParams.leftToRight = layout.leftToRight;
            layoutParams.rightToLeft = layout.rightToLeft;
            layoutParams.rightToRight = layout.rightToRight;
            layoutParams.topToTop = layout.topToTop;
            layoutParams.topToBottom = layout.topToBottom;
            layoutParams.bottomToTop = layout.bottomToTop;
            layoutParams.bottomToBottom = layout.bottomToBottom;
            layoutParams.baselineToBaseline = layout.baselineToBaseline;
            layoutParams.startToEnd = layout.startToEnd;
            layoutParams.startToStart = layout.startToStart;
            layoutParams.endToStart = layout.endToStart;
            layoutParams.endToEnd = layout.endToEnd;
            layoutParams.leftMargin = layout.leftMargin;
            layoutParams.rightMargin = layout.rightMargin;
            layoutParams.topMargin = layout.topMargin;
            layoutParams.bottomMargin = layout.bottomMargin;
            layoutParams.goneStartMargin = layout.goneStartMargin;
            layoutParams.goneEndMargin = layout.goneEndMargin;
            layoutParams.goneTopMargin = layout.goneTopMargin;
            layoutParams.goneBottomMargin = layout.goneBottomMargin;
            layoutParams.horizontalBias = layout.horizontalBias;
            layoutParams.verticalBias = layout.verticalBias;
            layoutParams.circleConstraint = layout.circleConstraint;
            layoutParams.circleRadius = layout.circleRadius;
            layoutParams.circleAngle = layout.circleAngle;
            layoutParams.dimensionRatio = layout.dimensionRatio;
            layoutParams.editorAbsoluteX = layout.editorAbsoluteX;
            layoutParams.editorAbsoluteY = layout.editorAbsoluteY;
            layoutParams.verticalWeight = layout.verticalWeight;
            layoutParams.horizontalWeight = layout.horizontalWeight;
            layoutParams.verticalChainStyle = layout.verticalChainStyle;
            layoutParams.horizontalChainStyle = layout.horizontalChainStyle;
            layoutParams.constrainedWidth = layout.constrainedWidth;
            layoutParams.constrainedHeight = layout.constrainedHeight;
            layoutParams.matchConstraintDefaultWidth = layout.widthDefault;
            layoutParams.matchConstraintDefaultHeight = layout.heightDefault;
            layoutParams.matchConstraintMaxWidth = layout.widthMax;
            layoutParams.matchConstraintMaxHeight = layout.heightMax;
            layoutParams.matchConstraintMinWidth = layout.widthMin;
            layoutParams.matchConstraintMinHeight = layout.heightMin;
            layoutParams.matchConstraintPercentWidth = layout.widthPercent;
            layoutParams.matchConstraintPercentHeight = layout.heightPercent;
            layoutParams.orientation = layout.orientation;
            layoutParams.guidePercent = layout.guidePercent;
            layoutParams.guideBegin = layout.guideBegin;
            layoutParams.guideEnd = layout.guideEnd;
            layoutParams.width = layout.mWidth;
            layoutParams.height = layout.mHeight;
            String str = layout.mConstraintTag;
            if (str != null) {
                layoutParams.constraintTag = str;
            }
            if (VERSION.SDK_INT >= 17) {
                layoutParams.setMarginStart(this.layout.startMargin);
                layoutParams.setMarginEnd(this.layout.endMargin);
            }
            layoutParams.validate();
        }
    }

    public static class Layout {
        private static final int BARRIER_ALLOWS_GONE_WIDGETS = 75;
        private static final int BARRIER_DIRECTION = 72;
        private static final int BARRIER_MARGIN = 73;
        private static final int BASELINE_TO_BASELINE = 1;
        private static final int BOTTOM_MARGIN = 2;
        private static final int BOTTOM_TO_BOTTOM = 3;
        private static final int BOTTOM_TO_TOP = 4;
        private static final int CHAIN_USE_RTL = 71;
        private static final int CIRCLE = 61;
        private static final int CIRCLE_ANGLE = 63;
        private static final int CIRCLE_RADIUS = 62;
        private static final int CONSTRAINT_REFERENCED_IDS = 74;
        private static final int DIMENSION_RATIO = 5;
        private static final int EDITOR_ABSOLUTE_X = 6;
        private static final int EDITOR_ABSOLUTE_Y = 7;
        private static final int END_MARGIN = 8;
        private static final int END_TO_END = 9;
        private static final int END_TO_START = 10;
        private static final int GONE_BOTTOM_MARGIN = 11;
        private static final int GONE_END_MARGIN = 12;
        private static final int GONE_LEFT_MARGIN = 13;
        private static final int GONE_RIGHT_MARGIN = 14;
        private static final int GONE_START_MARGIN = 15;
        private static final int GONE_TOP_MARGIN = 16;
        private static final int GUIDE_BEGIN = 17;
        private static final int GUIDE_END = 18;
        private static final int GUIDE_PERCENT = 19;
        private static final int HEIGHT_PERCENT = 70;
        private static final int HORIZONTAL_BIAS = 20;
        private static final int HORIZONTAL_STYLE = 39;
        private static final int HORIZONTAL_WEIGHT = 37;
        private static final int LAYOUT_HEIGHT = 21;
        private static final int LAYOUT_WIDTH = 22;
        private static final int LEFT_MARGIN = 23;
        private static final int LEFT_TO_LEFT = 24;
        private static final int LEFT_TO_RIGHT = 25;
        private static final int ORIENTATION = 26;
        private static final int RIGHT_MARGIN = 27;
        private static final int RIGHT_TO_LEFT = 28;
        private static final int RIGHT_TO_RIGHT = 29;
        private static final int START_MARGIN = 30;
        private static final int START_TO_END = 31;
        private static final int START_TO_START = 32;
        private static final int TOP_MARGIN = 33;
        private static final int TOP_TO_BOTTOM = 34;
        private static final int TOP_TO_TOP = 35;
        public static final int UNSET = -1;
        private static final int UNUSED = 76;
        private static final int VERTICAL_BIAS = 36;
        private static final int VERTICAL_STYLE = 40;
        private static final int VERTICAL_WEIGHT = 38;
        private static final int WIDTH_PERCENT = 69;
        private static SparseIntArray mapToConstant = new SparseIntArray();
        public int baselineToBaseline = -1;
        public int bottomMargin = -1;
        public int bottomToBottom = -1;
        public int bottomToTop = -1;
        public float circleAngle = 0.0f;
        public int circleConstraint = -1;
        public int circleRadius = 0;
        public boolean constrainedHeight = false;
        public boolean constrainedWidth = false;
        public String dimensionRatio = null;
        public int editorAbsoluteX = -1;
        public int editorAbsoluteY = -1;
        public int endMargin = -1;
        public int endToEnd = -1;
        public int endToStart = -1;
        public int goneBottomMargin = -1;
        public int goneEndMargin = -1;
        public int goneLeftMargin = -1;
        public int goneRightMargin = -1;
        public int goneStartMargin = -1;
        public int goneTopMargin = -1;
        public int guideBegin = -1;
        public int guideEnd = -1;
        public float guidePercent = -1.0f;
        public int heightDefault = 0;
        public int heightMax = -1;
        public int heightMin = -1;
        public float heightPercent = 1.0f;
        public float horizontalBias = 0.5f;
        public int horizontalChainStyle = 0;
        public float horizontalWeight = -1.0f;
        public int leftMargin = -1;
        public int leftToLeft = -1;
        public int leftToRight = -1;
        public boolean mApply = false;
        public boolean mBarrierAllowsGoneWidgets = true;
        public int mBarrierDirection = -1;
        public int mBarrierMargin = 0;
        public String mConstraintTag;
        public int mHeight;
        public int mHelperType = -1;
        public boolean mIsGuideline = false;
        public String mReferenceIdString;
        public int[] mReferenceIds;
        public int mWidth;
        public int orientation = -1;
        public int rightMargin = -1;
        public int rightToLeft = -1;
        public int rightToRight = -1;
        public int startMargin = -1;
        public int startToEnd = -1;
        public int startToStart = -1;
        public int topMargin = -1;
        public int topToBottom = -1;
        public int topToTop = -1;
        public float verticalBias = 0.5f;
        public int verticalChainStyle = 0;
        public float verticalWeight = -1.0f;
        public int widthDefault = 0;
        public int widthMax = -1;
        public int widthMin = -1;
        public float widthPercent = 1.0f;

        public void copyFrom(Layout layout) {
            this.mIsGuideline = layout.mIsGuideline;
            this.mWidth = layout.mWidth;
            this.mApply = layout.mApply;
            this.mHeight = layout.mHeight;
            this.guideBegin = layout.guideBegin;
            this.guideEnd = layout.guideEnd;
            this.guidePercent = layout.guidePercent;
            this.leftToLeft = layout.leftToLeft;
            this.leftToRight = layout.leftToRight;
            this.rightToLeft = layout.rightToLeft;
            this.rightToRight = layout.rightToRight;
            this.topToTop = layout.topToTop;
            this.topToBottom = layout.topToBottom;
            this.bottomToTop = layout.bottomToTop;
            this.bottomToBottom = layout.bottomToBottom;
            this.baselineToBaseline = layout.baselineToBaseline;
            this.startToEnd = layout.startToEnd;
            this.startToStart = layout.startToStart;
            this.endToStart = layout.endToStart;
            this.endToEnd = layout.endToEnd;
            this.horizontalBias = layout.horizontalBias;
            this.verticalBias = layout.verticalBias;
            this.dimensionRatio = layout.dimensionRatio;
            this.circleConstraint = layout.circleConstraint;
            this.circleRadius = layout.circleRadius;
            this.circleAngle = layout.circleAngle;
            this.editorAbsoluteX = layout.editorAbsoluteX;
            this.editorAbsoluteY = layout.editorAbsoluteY;
            this.orientation = layout.orientation;
            this.leftMargin = layout.leftMargin;
            this.rightMargin = layout.rightMargin;
            this.topMargin = layout.topMargin;
            this.bottomMargin = layout.bottomMargin;
            this.endMargin = layout.endMargin;
            this.startMargin = layout.startMargin;
            this.goneLeftMargin = layout.goneLeftMargin;
            this.goneTopMargin = layout.goneTopMargin;
            this.goneRightMargin = layout.goneRightMargin;
            this.goneBottomMargin = layout.goneBottomMargin;
            this.goneEndMargin = layout.goneEndMargin;
            this.goneStartMargin = layout.goneStartMargin;
            this.verticalWeight = layout.verticalWeight;
            this.horizontalWeight = layout.horizontalWeight;
            this.horizontalChainStyle = layout.horizontalChainStyle;
            this.verticalChainStyle = layout.verticalChainStyle;
            this.widthDefault = layout.widthDefault;
            this.heightDefault = layout.heightDefault;
            this.widthMax = layout.widthMax;
            this.heightMax = layout.heightMax;
            this.widthMin = layout.widthMin;
            this.heightMin = layout.heightMin;
            this.widthPercent = layout.widthPercent;
            this.heightPercent = layout.heightPercent;
            this.mBarrierDirection = layout.mBarrierDirection;
            this.mBarrierMargin = layout.mBarrierMargin;
            this.mHelperType = layout.mHelperType;
            this.mConstraintTag = layout.mConstraintTag;
            int[] iArr = layout.mReferenceIds;
            if (iArr != null) {
                this.mReferenceIds = Arrays.copyOf(iArr, iArr.length);
            } else {
                this.mReferenceIds = null;
            }
            this.mReferenceIdString = layout.mReferenceIdString;
            this.constrainedWidth = layout.constrainedWidth;
            this.constrainedHeight = layout.constrainedHeight;
            this.mBarrierAllowsGoneWidgets = layout.mBarrierAllowsGoneWidgets;
        }

        static {
            mapToConstant.append(R.styleable.Layout_layout_constraintLeft_toLeftOf, 24);
            mapToConstant.append(R.styleable.Layout_layout_constraintLeft_toRightOf, 25);
            mapToConstant.append(R.styleable.Layout_layout_constraintRight_toLeftOf, 28);
            mapToConstant.append(R.styleable.Layout_layout_constraintRight_toRightOf, 29);
            mapToConstant.append(R.styleable.Layout_layout_constraintTop_toTopOf, 35);
            mapToConstant.append(R.styleable.Layout_layout_constraintTop_toBottomOf, 34);
            mapToConstant.append(R.styleable.Layout_layout_constraintBottom_toTopOf, 4);
            mapToConstant.append(R.styleable.Layout_layout_constraintBottom_toBottomOf, 3);
            mapToConstant.append(R.styleable.Layout_layout_constraintBaseline_toBaselineOf, 1);
            mapToConstant.append(R.styleable.Layout_layout_editor_absoluteX, 6);
            mapToConstant.append(R.styleable.Layout_layout_editor_absoluteY, 7);
            mapToConstant.append(R.styleable.Layout_layout_constraintGuide_begin, 17);
            mapToConstant.append(R.styleable.Layout_layout_constraintGuide_end, 18);
            mapToConstant.append(R.styleable.Layout_layout_constraintGuide_percent, 19);
            mapToConstant.append(R.styleable.Layout_android_orientation, 26);
            mapToConstant.append(R.styleable.Layout_layout_constraintStart_toEndOf, 31);
            mapToConstant.append(R.styleable.Layout_layout_constraintStart_toStartOf, 32);
            mapToConstant.append(R.styleable.Layout_layout_constraintEnd_toStartOf, 10);
            mapToConstant.append(R.styleable.Layout_layout_constraintEnd_toEndOf, 9);
            mapToConstant.append(R.styleable.Layout_layout_goneMarginLeft, 13);
            mapToConstant.append(R.styleable.Layout_layout_goneMarginTop, 16);
            mapToConstant.append(R.styleable.Layout_layout_goneMarginRight, 14);
            mapToConstant.append(R.styleable.Layout_layout_goneMarginBottom, 11);
            mapToConstant.append(R.styleable.Layout_layout_goneMarginStart, 15);
            mapToConstant.append(R.styleable.Layout_layout_goneMarginEnd, 12);
            mapToConstant.append(R.styleable.Layout_layout_constraintVertical_weight, 38);
            mapToConstant.append(R.styleable.Layout_layout_constraintHorizontal_weight, 37);
            mapToConstant.append(R.styleable.Layout_layout_constraintHorizontal_chainStyle, 39);
            mapToConstant.append(R.styleable.Layout_layout_constraintVertical_chainStyle, 40);
            mapToConstant.append(R.styleable.Layout_layout_constraintHorizontal_bias, 20);
            mapToConstant.append(R.styleable.Layout_layout_constraintVertical_bias, 36);
            mapToConstant.append(R.styleable.Layout_layout_constraintDimensionRatio, 5);
            mapToConstant.append(R.styleable.Layout_layout_constraintLeft_creator, 76);
            mapToConstant.append(R.styleable.Layout_layout_constraintTop_creator, 76);
            mapToConstant.append(R.styleable.Layout_layout_constraintRight_creator, 76);
            mapToConstant.append(R.styleable.Layout_layout_constraintBottom_creator, 76);
            mapToConstant.append(R.styleable.Layout_layout_constraintBaseline_creator, 76);
            mapToConstant.append(R.styleable.Layout_android_layout_marginLeft, 23);
            mapToConstant.append(R.styleable.Layout_android_layout_marginRight, 27);
            mapToConstant.append(R.styleable.Layout_android_layout_marginStart, 30);
            mapToConstant.append(R.styleable.Layout_android_layout_marginEnd, 8);
            mapToConstant.append(R.styleable.Layout_android_layout_marginTop, 33);
            mapToConstant.append(R.styleable.Layout_android_layout_marginBottom, 2);
            mapToConstant.append(R.styleable.Layout_android_layout_width, 22);
            mapToConstant.append(R.styleable.Layout_android_layout_height, 21);
            mapToConstant.append(R.styleable.Layout_layout_constraintCircle, 61);
            mapToConstant.append(R.styleable.Layout_layout_constraintCircleRadius, 62);
            mapToConstant.append(R.styleable.Layout_layout_constraintCircleAngle, 63);
            mapToConstant.append(R.styleable.Layout_layout_constraintWidth_percent, 69);
            mapToConstant.append(R.styleable.Layout_layout_constraintHeight_percent, 70);
            mapToConstant.append(R.styleable.Layout_chainUseRtl, 71);
            mapToConstant.append(R.styleable.Layout_barrierDirection, 72);
            mapToConstant.append(R.styleable.Layout_barrierMargin, 73);
            mapToConstant.append(R.styleable.Layout_constraint_referenced_ids, 74);
            mapToConstant.append(R.styleable.Layout_barrierAllowsGoneWidgets, 75);
        }

        void fillFromAttributeList(Context context, AttributeSet attributeSet) {
            context = context.obtainStyledAttributes(attributeSet, R.styleable.Layout);
            this.mApply = true;
            attributeSet = context.getIndexCount();
            for (int i = 0; i < attributeSet; i++) {
                int index = context.getIndex(i);
                int i2 = mapToConstant.get(index);
                if (i2 == 80) {
                    this.constrainedWidth = context.getBoolean(index, this.constrainedWidth);
                } else if (i2 != 81) {
                    switch (i2) {
                        case 1:
                            this.baselineToBaseline = ConstraintSet.lookupID(context, index, this.baselineToBaseline);
                            break;
                        case 2:
                            this.bottomMargin = context.getDimensionPixelSize(index, this.bottomMargin);
                            break;
                        case 3:
                            this.bottomToBottom = ConstraintSet.lookupID(context, index, this.bottomToBottom);
                            break;
                        case 4:
                            this.bottomToTop = ConstraintSet.lookupID(context, index, this.bottomToTop);
                            break;
                        case 5:
                            this.dimensionRatio = context.getString(index);
                            break;
                        case 6:
                            this.editorAbsoluteX = context.getDimensionPixelOffset(index, this.editorAbsoluteX);
                            break;
                        case 7:
                            this.editorAbsoluteY = context.getDimensionPixelOffset(index, this.editorAbsoluteY);
                            break;
                        case 8:
                            this.endMargin = context.getDimensionPixelSize(index, this.endMargin);
                            break;
                        case 9:
                            this.endToEnd = ConstraintSet.lookupID(context, index, this.endToEnd);
                            break;
                        case 10:
                            this.endToStart = ConstraintSet.lookupID(context, index, this.endToStart);
                            break;
                        case 11:
                            this.goneBottomMargin = context.getDimensionPixelSize(index, this.goneBottomMargin);
                            break;
                        case 12:
                            this.goneEndMargin = context.getDimensionPixelSize(index, this.goneEndMargin);
                            break;
                        case 13:
                            this.goneLeftMargin = context.getDimensionPixelSize(index, this.goneLeftMargin);
                            break;
                        case 14:
                            this.goneRightMargin = context.getDimensionPixelSize(index, this.goneRightMargin);
                            break;
                        case 15:
                            this.goneStartMargin = context.getDimensionPixelSize(index, this.goneStartMargin);
                            break;
                        case 16:
                            this.goneTopMargin = context.getDimensionPixelSize(index, this.goneTopMargin);
                            break;
                        case 17:
                            this.guideBegin = context.getDimensionPixelOffset(index, this.guideBegin);
                            break;
                        case 18:
                            this.guideEnd = context.getDimensionPixelOffset(index, this.guideEnd);
                            break;
                        case 19:
                            this.guidePercent = context.getFloat(index, this.guidePercent);
                            break;
                        case 20:
                            this.horizontalBias = context.getFloat(index, this.horizontalBias);
                            break;
                        case 21:
                            this.mHeight = context.getLayoutDimension(index, this.mHeight);
                            break;
                        case 22:
                            this.mWidth = context.getLayoutDimension(index, this.mWidth);
                            break;
                        case 23:
                            this.leftMargin = context.getDimensionPixelSize(index, this.leftMargin);
                            break;
                        case 24:
                            this.leftToLeft = ConstraintSet.lookupID(context, index, this.leftToLeft);
                            break;
                        case 25:
                            this.leftToRight = ConstraintSet.lookupID(context, index, this.leftToRight);
                            break;
                        case 26:
                            this.orientation = context.getInt(index, this.orientation);
                            break;
                        case 27:
                            this.rightMargin = context.getDimensionPixelSize(index, this.rightMargin);
                            break;
                        case 28:
                            this.rightToLeft = ConstraintSet.lookupID(context, index, this.rightToLeft);
                            break;
                        case 29:
                            this.rightToRight = ConstraintSet.lookupID(context, index, this.rightToRight);
                            break;
                        case 30:
                            this.startMargin = context.getDimensionPixelSize(index, this.startMargin);
                            break;
                        case 31:
                            this.startToEnd = ConstraintSet.lookupID(context, index, this.startToEnd);
                            break;
                        case 32:
                            this.startToStart = ConstraintSet.lookupID(context, index, this.startToStart);
                            break;
                        case 33:
                            this.topMargin = context.getDimensionPixelSize(index, this.topMargin);
                            break;
                        case 34:
                            this.topToBottom = ConstraintSet.lookupID(context, index, this.topToBottom);
                            break;
                        case 35:
                            this.topToTop = ConstraintSet.lookupID(context, index, this.topToTop);
                            break;
                        case 36:
                            this.verticalBias = context.getFloat(index, this.verticalBias);
                            break;
                        case 37:
                            this.horizontalWeight = context.getFloat(index, this.horizontalWeight);
                            break;
                        case 38:
                            this.verticalWeight = context.getFloat(index, this.verticalWeight);
                            break;
                        case 39:
                            this.horizontalChainStyle = context.getInt(index, this.horizontalChainStyle);
                            break;
                        case 40:
                            this.verticalChainStyle = context.getInt(index, this.verticalChainStyle);
                            break;
                        default:
                            switch (i2) {
                                case 54:
                                    this.widthDefault = context.getInt(index, this.widthDefault);
                                    break;
                                case 55:
                                    this.heightDefault = context.getInt(index, this.heightDefault);
                                    break;
                                case 56:
                                    this.widthMax = context.getDimensionPixelSize(index, this.widthMax);
                                    break;
                                case 57:
                                    this.heightMax = context.getDimensionPixelSize(index, this.heightMax);
                                    break;
                                case 58:
                                    this.widthMin = context.getDimensionPixelSize(index, this.widthMin);
                                    break;
                                case 59:
                                    this.heightMin = context.getDimensionPixelSize(index, this.heightMin);
                                    break;
                                default:
                                    switch (i2) {
                                        case 61:
                                            this.circleConstraint = ConstraintSet.lookupID(context, index, this.circleConstraint);
                                            break;
                                        case 62:
                                            this.circleRadius = context.getDimensionPixelSize(index, this.circleRadius);
                                            break;
                                        case 63:
                                            this.circleAngle = context.getFloat(index, this.circleAngle);
                                            break;
                                        default:
                                            String str = "   ";
                                            String str2 = ConstraintSet.TAG;
                                            StringBuilder stringBuilder;
                                            switch (i2) {
                                                case 69:
                                                    this.widthPercent = context.getFloat(index, 1.0f);
                                                    break;
                                                case 70:
                                                    this.heightPercent = context.getFloat(index, 1.0f);
                                                    break;
                                                case 71:
                                                    Log.e(str2, "CURRENTLY UNSUPPORTED");
                                                    break;
                                                case 72:
                                                    this.mBarrierDirection = context.getInt(index, this.mBarrierDirection);
                                                    break;
                                                case 73:
                                                    this.mBarrierMargin = context.getDimensionPixelSize(index, this.mBarrierMargin);
                                                    break;
                                                case 74:
                                                    this.mReferenceIdString = context.getString(index);
                                                    break;
                                                case 75:
                                                    this.mBarrierAllowsGoneWidgets = context.getBoolean(index, this.mBarrierAllowsGoneWidgets);
                                                    break;
                                                case 76:
                                                    stringBuilder = new StringBuilder();
                                                    stringBuilder.append("unused attribute 0x");
                                                    stringBuilder.append(Integer.toHexString(index));
                                                    stringBuilder.append(str);
                                                    stringBuilder.append(mapToConstant.get(index));
                                                    Log.w(str2, stringBuilder.toString());
                                                    break;
                                                case 77:
                                                    this.mConstraintTag = context.getString(index);
                                                    break;
                                                default:
                                                    stringBuilder = new StringBuilder();
                                                    stringBuilder.append("Unknown attribute 0x");
                                                    stringBuilder.append(Integer.toHexString(index));
                                                    stringBuilder.append(str);
                                                    stringBuilder.append(mapToConstant.get(index));
                                                    Log.w(str2, stringBuilder.toString());
                                                    break;
                                            }
                                    }
                            }
                    }
                } else {
                    this.constrainedHeight = context.getBoolean(index, this.constrainedHeight);
                }
            }
            context.recycle();
        }

        public void dump(MotionScene motionScene, StringBuilder stringBuilder) {
            Field[] declaredFields = Layout.class.getDeclaredFields();
            stringBuilder.append(IOUtils.LINE_SEPARATOR_UNIX);
            for (Field field : declaredFields) {
                String name = field.getName();
                if (!Modifier.isStatic(field.getModifiers())) {
                    try {
                        Object obj = field.get(this);
                        Class type = field.getType();
                        String str = "\"\n";
                        String str2 = " = \"";
                        String str3 = "    ";
                        if (type == Integer.TYPE) {
                            Integer num = (Integer) obj;
                            if (num.intValue() != -1) {
                                Object lookUpConstraintName = motionScene.lookUpConstraintName(num.intValue());
                                stringBuilder.append(str3);
                                stringBuilder.append(name);
                                stringBuilder.append(str2);
                                if (lookUpConstraintName == null) {
                                    lookUpConstraintName = num;
                                }
                                stringBuilder.append(lookUpConstraintName);
                                stringBuilder.append(str);
                            }
                        } else if (type == Float.TYPE) {
                            Float f = (Float) obj;
                            if (f.floatValue() != -1.0f) {
                                stringBuilder.append(str3);
                                stringBuilder.append(name);
                                stringBuilder.append(str2);
                                stringBuilder.append(f);
                                stringBuilder.append(str);
                            }
                        }
                    } catch (IllegalAccessException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    public static class Motion {
        private static final int ANIMATE_RELATIVE_TO = 5;
        private static final int MOTION_DRAW_PATH = 4;
        private static final int MOTION_STAGGER = 6;
        private static final int PATH_MOTION_ARC = 2;
        private static final int TRANSITION_EASING = 3;
        private static final int TRANSITION_PATH_ROTATE = 1;
        private static SparseIntArray mapToConstant = new SparseIntArray();
        public int mAnimateRelativeTo = -1;
        public boolean mApply = false;
        public int mDrawPath = 0;
        public float mMotionStagger = Float.NaN;
        public int mPathMotionArc = -1;
        public float mPathRotate = Float.NaN;
        public String mTransitionEasing = null;

        public void copyFrom(Motion motion) {
            this.mApply = motion.mApply;
            this.mAnimateRelativeTo = motion.mAnimateRelativeTo;
            this.mTransitionEasing = motion.mTransitionEasing;
            this.mPathMotionArc = motion.mPathMotionArc;
            this.mDrawPath = motion.mDrawPath;
            this.mPathRotate = motion.mPathRotate;
            this.mMotionStagger = motion.mMotionStagger;
        }

        static {
            mapToConstant.append(R.styleable.Motion_motionPathRotate, 1);
            mapToConstant.append(R.styleable.Motion_pathMotionArc, 2);
            mapToConstant.append(R.styleable.Motion_transitionEasing, 3);
            mapToConstant.append(R.styleable.Motion_drawPath, 4);
            mapToConstant.append(R.styleable.Motion_animate_relativeTo, 5);
            mapToConstant.append(R.styleable.Motion_motionStagger, 6);
        }

        void fillFromAttributeList(Context context, AttributeSet attributeSet) {
            context = context.obtainStyledAttributes(attributeSet, R.styleable.Motion);
            this.mApply = true;
            attributeSet = context.getIndexCount();
            for (int i = 0; i < attributeSet; i++) {
                int index = context.getIndex(i);
                switch (mapToConstant.get(index)) {
                    case 1:
                        this.mPathRotate = context.getFloat(index, this.mPathRotate);
                        break;
                    case 2:
                        this.mPathMotionArc = context.getInt(index, this.mPathMotionArc);
                        break;
                    case 3:
                        if (context.peekValue(index).type != 3) {
                            this.mTransitionEasing = Easing.NAMED_EASING[context.getInteger(index, 0)];
                            break;
                        } else {
                            this.mTransitionEasing = context.getString(index);
                            break;
                        }
                    case 4:
                        this.mDrawPath = context.getInt(index, 0);
                        break;
                    case 5:
                        this.mAnimateRelativeTo = ConstraintSet.lookupID(context, index, this.mAnimateRelativeTo);
                        break;
                    case 6:
                        this.mMotionStagger = context.getFloat(index, this.mMotionStagger);
                        break;
                    default:
                        break;
                }
            }
            context.recycle();
        }
    }

    public static class PropertySet {
        public float alpha = 1.0f;
        public boolean mApply = false;
        public float mProgress = Float.NaN;
        public int mVisibilityMode = 0;
        public int visibility = 0;

        public void copyFrom(PropertySet propertySet) {
            this.mApply = propertySet.mApply;
            this.visibility = propertySet.visibility;
            this.alpha = propertySet.alpha;
            this.mProgress = propertySet.mProgress;
            this.mVisibilityMode = propertySet.mVisibilityMode;
        }

        void fillFromAttributeList(Context context, AttributeSet attributeSet) {
            context = context.obtainStyledAttributes(attributeSet, R.styleable.PropertySet);
            this.mApply = true;
            attributeSet = context.getIndexCount();
            for (int i = 0; i < attributeSet; i++) {
                int index = context.getIndex(i);
                if (index == R.styleable.PropertySet_android_alpha) {
                    this.alpha = context.getFloat(index, this.alpha);
                } else if (index == R.styleable.PropertySet_android_visibility) {
                    this.visibility = context.getInt(index, this.visibility);
                    this.visibility = ConstraintSet.VISIBILITY_FLAGS[this.visibility];
                } else if (index == R.styleable.PropertySet_visibilityMode) {
                    this.mVisibilityMode = context.getInt(index, this.mVisibilityMode);
                } else if (index == R.styleable.PropertySet_motionProgress) {
                    this.mProgress = context.getFloat(index, this.mProgress);
                }
            }
            context.recycle();
        }
    }

    public static class Transform {
        private static final int ELEVATION = 11;
        private static final int ROTATION = 1;
        private static final int ROTATION_X = 2;
        private static final int ROTATION_Y = 3;
        private static final int SCALE_X = 4;
        private static final int SCALE_Y = 5;
        private static final int TRANSFORM_PIVOT_X = 6;
        private static final int TRANSFORM_PIVOT_Y = 7;
        private static final int TRANSLATION_X = 8;
        private static final int TRANSLATION_Y = 9;
        private static final int TRANSLATION_Z = 10;
        private static SparseIntArray mapToConstant = new SparseIntArray();
        public boolean applyElevation = false;
        public float elevation = 0.0f;
        public boolean mApply = false;
        public float rotation = 0.0f;
        public float rotationX = 0.0f;
        public float rotationY = 0.0f;
        public float scaleX = 1.0f;
        public float scaleY = 1.0f;
        public float transformPivotX = Float.NaN;
        public float transformPivotY = Float.NaN;
        public float translationX = 0.0f;
        public float translationY = 0.0f;
        public float translationZ = 0.0f;

        public void copyFrom(Transform transform) {
            this.mApply = transform.mApply;
            this.rotation = transform.rotation;
            this.rotationX = transform.rotationX;
            this.rotationY = transform.rotationY;
            this.scaleX = transform.scaleX;
            this.scaleY = transform.scaleY;
            this.transformPivotX = transform.transformPivotX;
            this.transformPivotY = transform.transformPivotY;
            this.translationX = transform.translationX;
            this.translationY = transform.translationY;
            this.translationZ = transform.translationZ;
            this.applyElevation = transform.applyElevation;
            this.elevation = transform.elevation;
        }

        static {
            mapToConstant.append(R.styleable.Transform_android_rotation, 1);
            mapToConstant.append(R.styleable.Transform_android_rotationX, 2);
            mapToConstant.append(R.styleable.Transform_android_rotationY, 3);
            mapToConstant.append(R.styleable.Transform_android_scaleX, 4);
            mapToConstant.append(R.styleable.Transform_android_scaleY, 5);
            mapToConstant.append(R.styleable.Transform_android_transformPivotX, 6);
            mapToConstant.append(R.styleable.Transform_android_transformPivotY, 7);
            mapToConstant.append(R.styleable.Transform_android_translationX, 8);
            mapToConstant.append(R.styleable.Transform_android_translationY, 9);
            mapToConstant.append(R.styleable.Transform_android_translationZ, 10);
            mapToConstant.append(R.styleable.Transform_android_elevation, 11);
        }

        void fillFromAttributeList(Context context, AttributeSet attributeSet) {
            context = context.obtainStyledAttributes(attributeSet, R.styleable.Transform);
            this.mApply = true;
            int indexCount = context.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = context.getIndex(i);
                switch (mapToConstant.get(index)) {
                    case 1:
                        this.rotation = context.getFloat(index, this.rotation);
                        break;
                    case 2:
                        this.rotationX = context.getFloat(index, this.rotationX);
                        break;
                    case 3:
                        this.rotationY = context.getFloat(index, this.rotationY);
                        break;
                    case 4:
                        this.scaleX = context.getFloat(index, this.scaleX);
                        break;
                    case 5:
                        this.scaleY = context.getFloat(index, this.scaleY);
                        break;
                    case 6:
                        this.transformPivotX = context.getFloat(index, this.transformPivotX);
                        break;
                    case 7:
                        this.transformPivotY = context.getFloat(index, this.transformPivotY);
                        break;
                    case 8:
                        this.translationX = context.getDimension(index, this.translationX);
                        break;
                    case 9:
                        this.translationY = context.getDimension(index, this.translationY);
                        break;
                    case 10:
                        if (VERSION.SDK_INT < 21) {
                            break;
                        }
                        this.translationZ = context.getDimension(index, this.translationZ);
                        break;
                    case 11:
                        if (VERSION.SDK_INT < 21) {
                            break;
                        }
                        this.applyElevation = true;
                        this.elevation = context.getDimension(index, this.elevation);
                        break;
                    default:
                        break;
                }
            }
            context.recycle();
        }
    }

    private String sideToString(int i) {
        switch (i) {
            case 1:
                return TtmlNode.LEFT;
            case 2:
                return TtmlNode.RIGHT;
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return TtmlNode.START;
            case 7:
                return TtmlNode.END;
            default:
                return "undefined";
        }
    }

    static {
        mapToConstant.append(R.styleable.Constraint_layout_constraintLeft_toLeftOf, 25);
        mapToConstant.append(R.styleable.Constraint_layout_constraintLeft_toRightOf, 26);
        mapToConstant.append(R.styleable.Constraint_layout_constraintRight_toLeftOf, 29);
        mapToConstant.append(R.styleable.Constraint_layout_constraintRight_toRightOf, 30);
        mapToConstant.append(R.styleable.Constraint_layout_constraintTop_toTopOf, 36);
        mapToConstant.append(R.styleable.Constraint_layout_constraintTop_toBottomOf, 35);
        mapToConstant.append(R.styleable.Constraint_layout_constraintBottom_toTopOf, 4);
        mapToConstant.append(R.styleable.Constraint_layout_constraintBottom_toBottomOf, 3);
        mapToConstant.append(R.styleable.Constraint_layout_constraintBaseline_toBaselineOf, 1);
        mapToConstant.append(R.styleable.Constraint_layout_editor_absoluteX, 6);
        mapToConstant.append(R.styleable.Constraint_layout_editor_absoluteY, 7);
        mapToConstant.append(R.styleable.Constraint_layout_constraintGuide_begin, 17);
        mapToConstant.append(R.styleable.Constraint_layout_constraintGuide_end, 18);
        mapToConstant.append(R.styleable.Constraint_layout_constraintGuide_percent, 19);
        mapToConstant.append(R.styleable.Constraint_android_orientation, 27);
        mapToConstant.append(R.styleable.Constraint_layout_constraintStart_toEndOf, 32);
        mapToConstant.append(R.styleable.Constraint_layout_constraintStart_toStartOf, 33);
        mapToConstant.append(R.styleable.Constraint_layout_constraintEnd_toStartOf, 10);
        mapToConstant.append(R.styleable.Constraint_layout_constraintEnd_toEndOf, 9);
        mapToConstant.append(R.styleable.Constraint_layout_goneMarginLeft, 13);
        mapToConstant.append(R.styleable.Constraint_layout_goneMarginTop, 16);
        mapToConstant.append(R.styleable.Constraint_layout_goneMarginRight, 14);
        mapToConstant.append(R.styleable.Constraint_layout_goneMarginBottom, 11);
        mapToConstant.append(R.styleable.Constraint_layout_goneMarginStart, 15);
        mapToConstant.append(R.styleable.Constraint_layout_goneMarginEnd, 12);
        mapToConstant.append(R.styleable.Constraint_layout_constraintVertical_weight, 40);
        mapToConstant.append(R.styleable.Constraint_layout_constraintHorizontal_weight, 39);
        mapToConstant.append(R.styleable.Constraint_layout_constraintHorizontal_chainStyle, 41);
        mapToConstant.append(R.styleable.Constraint_layout_constraintVertical_chainStyle, 42);
        mapToConstant.append(R.styleable.Constraint_layout_constraintHorizontal_bias, 20);
        mapToConstant.append(R.styleable.Constraint_layout_constraintVertical_bias, 37);
        mapToConstant.append(R.styleable.Constraint_layout_constraintDimensionRatio, 5);
        mapToConstant.append(R.styleable.Constraint_layout_constraintLeft_creator, 82);
        mapToConstant.append(R.styleable.Constraint_layout_constraintTop_creator, 82);
        mapToConstant.append(R.styleable.Constraint_layout_constraintRight_creator, 82);
        mapToConstant.append(R.styleable.Constraint_layout_constraintBottom_creator, 82);
        mapToConstant.append(R.styleable.Constraint_layout_constraintBaseline_creator, 82);
        mapToConstant.append(R.styleable.Constraint_android_layout_marginLeft, 24);
        mapToConstant.append(R.styleable.Constraint_android_layout_marginRight, 28);
        mapToConstant.append(R.styleable.Constraint_android_layout_marginStart, 31);
        mapToConstant.append(R.styleable.Constraint_android_layout_marginEnd, 8);
        mapToConstant.append(R.styleable.Constraint_android_layout_marginTop, 34);
        mapToConstant.append(R.styleable.Constraint_android_layout_marginBottom, 2);
        mapToConstant.append(R.styleable.Constraint_android_layout_width, 23);
        mapToConstant.append(R.styleable.Constraint_android_layout_height, 21);
        mapToConstant.append(R.styleable.Constraint_android_visibility, 22);
        mapToConstant.append(R.styleable.Constraint_android_alpha, 43);
        mapToConstant.append(R.styleable.Constraint_android_elevation, 44);
        mapToConstant.append(R.styleable.Constraint_android_rotationX, 45);
        mapToConstant.append(R.styleable.Constraint_android_rotationY, 46);
        mapToConstant.append(R.styleable.Constraint_android_rotation, 60);
        mapToConstant.append(R.styleable.Constraint_android_scaleX, 47);
        mapToConstant.append(R.styleable.Constraint_android_scaleY, 48);
        mapToConstant.append(R.styleable.Constraint_android_transformPivotX, 49);
        mapToConstant.append(R.styleable.Constraint_android_transformPivotY, 50);
        mapToConstant.append(R.styleable.Constraint_android_translationX, 51);
        mapToConstant.append(R.styleable.Constraint_android_translationY, 52);
        mapToConstant.append(R.styleable.Constraint_android_translationZ, 53);
        mapToConstant.append(R.styleable.Constraint_layout_constraintWidth_default, 54);
        mapToConstant.append(R.styleable.Constraint_layout_constraintHeight_default, 55);
        mapToConstant.append(R.styleable.Constraint_layout_constraintWidth_max, 56);
        mapToConstant.append(R.styleable.Constraint_layout_constraintHeight_max, 57);
        mapToConstant.append(R.styleable.Constraint_layout_constraintWidth_min, 58);
        mapToConstant.append(R.styleable.Constraint_layout_constraintHeight_min, 59);
        mapToConstant.append(R.styleable.Constraint_layout_constraintCircle, 61);
        mapToConstant.append(R.styleable.Constraint_layout_constraintCircleRadius, 62);
        mapToConstant.append(R.styleable.Constraint_layout_constraintCircleAngle, 63);
        mapToConstant.append(R.styleable.Constraint_animate_relativeTo, 64);
        mapToConstant.append(R.styleable.Constraint_transitionEasing, 65);
        mapToConstant.append(R.styleable.Constraint_drawPath, 66);
        mapToConstant.append(R.styleable.Constraint_transitionPathRotate, 67);
        mapToConstant.append(R.styleable.Constraint_motionStagger, 79);
        mapToConstant.append(R.styleable.Constraint_android_id, 38);
        mapToConstant.append(R.styleable.Constraint_progress, 68);
        mapToConstant.append(R.styleable.Constraint_layout_constraintWidth_percent, 69);
        mapToConstant.append(R.styleable.Constraint_layout_constraintHeight_percent, 70);
        mapToConstant.append(R.styleable.Constraint_chainUseRtl, 71);
        mapToConstant.append(R.styleable.Constraint_barrierDirection, 72);
        mapToConstant.append(R.styleable.Constraint_barrierMargin, 73);
        mapToConstant.append(R.styleable.Constraint_constraint_referenced_ids, 74);
        mapToConstant.append(R.styleable.Constraint_barrierAllowsGoneWidgets, 75);
        mapToConstant.append(R.styleable.Constraint_pathMotionArc, 76);
        mapToConstant.append(R.styleable.Constraint_layout_constraintTag, 77);
        mapToConstant.append(R.styleable.Constraint_visibilityMode, 78);
        mapToConstant.append(R.styleable.Constraint_layout_constrainedWidth, 80);
        mapToConstant.append(R.styleable.Constraint_layout_constrainedHeight, 81);
    }

    public HashMap<String, ConstraintAttribute> getCustomAttributeSet() {
        return this.mSavedAttributes;
    }

    public Constraint getParameters(int i) {
        return get(i);
    }

    public void readFallback(ConstraintSet constraintSet) {
        for (Integer num : constraintSet.mConstraints.keySet()) {
            int intValue = num.intValue();
            Constraint constraint = (Constraint) constraintSet.mConstraints.get(num);
            if (!this.mConstraints.containsKey(Integer.valueOf(intValue))) {
                this.mConstraints.put(Integer.valueOf(intValue), new Constraint());
            }
            Constraint constraint2 = (Constraint) this.mConstraints.get(Integer.valueOf(intValue));
            Layout layout = constraint2.layout;
            if (!layout.mApply) {
                layout.copyFrom(constraint.layout);
            }
            PropertySet propertySet = constraint2.propertySet;
            if (!propertySet.mApply) {
                propertySet.copyFrom(constraint.propertySet);
            }
            Transform transform = constraint2.transform;
            if (!transform.mApply) {
                transform.copyFrom(constraint.transform);
            }
            Motion motion = constraint2.motion;
            if (!motion.mApply) {
                motion.copyFrom(constraint.motion);
            }
            for (String str : constraint.mCustomConstraints.keySet()) {
                if (!constraint2.mCustomConstraints.containsKey(str)) {
                    constraint2.mCustomConstraints.put(str, constraint.mCustomConstraints.get(str));
                }
            }
        }
    }

    public void readFallback(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.mForceId) {
                if (id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
            }
            if (!this.mConstraints.containsKey(Integer.valueOf(id))) {
                this.mConstraints.put(Integer.valueOf(id), new Constraint());
            }
            Constraint constraint = (Constraint) this.mConstraints.get(Integer.valueOf(id));
            if (!constraint.layout.mApply) {
                constraint.fillFrom(id, layoutParams);
                if (childAt instanceof ConstraintHelper) {
                    constraint.layout.mReferenceIds = ((ConstraintHelper) childAt).getReferencedIds();
                    if (childAt instanceof Barrier) {
                        Barrier barrier = (Barrier) childAt;
                        constraint.layout.mBarrierAllowsGoneWidgets = barrier.allowsGoneWidget();
                        constraint.layout.mBarrierDirection = barrier.getType();
                        constraint.layout.mBarrierMargin = barrier.getMargin();
                    }
                }
                constraint.layout.mApply = true;
            }
            PropertySet propertySet = constraint.propertySet;
            if (!propertySet.mApply) {
                propertySet.visibility = childAt.getVisibility();
                constraint.propertySet.alpha = childAt.getAlpha();
                constraint.propertySet.mApply = true;
            }
            if (VERSION.SDK_INT >= 17) {
                Transform transform = constraint.transform;
                if (!transform.mApply) {
                    transform.mApply = true;
                    transform.rotation = childAt.getRotation();
                    constraint.transform.rotationX = childAt.getRotationX();
                    constraint.transform.rotationY = childAt.getRotationY();
                    constraint.transform.scaleX = childAt.getScaleX();
                    constraint.transform.scaleY = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (!(((double) pivotX) == 0.0d && ((double) pivotY) == 0.0d)) {
                        Transform transform2 = constraint.transform;
                        transform2.transformPivotX = pivotX;
                        transform2.transformPivotY = pivotY;
                    }
                    constraint.transform.translationX = childAt.getTranslationX();
                    constraint.transform.translationY = childAt.getTranslationY();
                    if (VERSION.SDK_INT >= 21) {
                        constraint.transform.translationZ = childAt.getTranslationZ();
                        transform = constraint.transform;
                        if (transform.applyElevation) {
                            transform.elevation = childAt.getElevation();
                        }
                    }
                }
            }
        }
    }

    public void clone(Context context, int i) {
        clone((ConstraintLayout) LayoutInflater.from(context).inflate(i, null));
    }

    public void clone(ConstraintSet constraintSet) {
        this.mConstraints.clear();
        for (Integer num : constraintSet.mConstraints.keySet()) {
            this.mConstraints.put(num, ((Constraint) constraintSet.mConstraints.get(num)).clone());
        }
    }

    public void clone(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.mConstraints.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.mForceId) {
                if (id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
            }
            if (!this.mConstraints.containsKey(Integer.valueOf(id))) {
                this.mConstraints.put(Integer.valueOf(id), new Constraint());
            }
            Constraint constraint = (Constraint) this.mConstraints.get(Integer.valueOf(id));
            constraint.mCustomConstraints = ConstraintAttribute.extractAttributes(this.mSavedAttributes, childAt);
            constraint.fillFrom(id, layoutParams);
            constraint.propertySet.visibility = childAt.getVisibility();
            if (VERSION.SDK_INT >= 17) {
                constraint.propertySet.alpha = childAt.getAlpha();
                constraint.transform.rotation = childAt.getRotation();
                constraint.transform.rotationX = childAt.getRotationX();
                constraint.transform.rotationY = childAt.getRotationY();
                constraint.transform.scaleX = childAt.getScaleX();
                constraint.transform.scaleY = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (!(((double) pivotX) == 0.0d && ((double) pivotY) == 0.0d)) {
                    Transform transform = constraint.transform;
                    transform.transformPivotX = pivotX;
                    transform.transformPivotY = pivotY;
                }
                constraint.transform.translationX = childAt.getTranslationX();
                constraint.transform.translationY = childAt.getTranslationY();
                if (VERSION.SDK_INT >= 21) {
                    constraint.transform.translationZ = childAt.getTranslationZ();
                    Transform transform2 = constraint.transform;
                    if (transform2.applyElevation) {
                        transform2.elevation = childAt.getElevation();
                    }
                }
            }
            if (childAt instanceof Barrier) {
                Barrier barrier = (Barrier) childAt;
                constraint.layout.mBarrierAllowsGoneWidgets = barrier.allowsGoneWidget();
                constraint.layout.mReferenceIds = barrier.getReferencedIds();
                constraint.layout.mBarrierDirection = barrier.getType();
                constraint.layout.mBarrierMargin = barrier.getMargin();
            }
        }
    }

    public void clone(Constraints constraints) {
        int childCount = constraints.getChildCount();
        this.mConstraints.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraints.getChildAt(i);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.mForceId) {
                if (id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
            }
            if (!this.mConstraints.containsKey(Integer.valueOf(id))) {
                this.mConstraints.put(Integer.valueOf(id), new Constraint());
            }
            Constraint constraint = (Constraint) this.mConstraints.get(Integer.valueOf(id));
            if (childAt instanceof ConstraintHelper) {
                constraint.fillFromConstraints((ConstraintHelper) childAt, id, layoutParams);
            }
            constraint.fillFromConstraints(id, layoutParams);
        }
    }

    public void applyTo(ConstraintLayout constraintLayout) {
        applyToInternal(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
    }

    public void applyToWithoutCustom(ConstraintLayout constraintLayout) {
        applyToInternal(constraintLayout, false);
        constraintLayout.setConstraintSet(null);
    }

    public void applyCustomAttributes(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            if (this.mConstraints.containsKey(Integer.valueOf(id))) {
                if (this.mForceId) {
                    if (id == -1) {
                        throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                    }
                }
                if (this.mConstraints.containsKey(Integer.valueOf(id))) {
                    ConstraintAttribute.setAttributes(childAt, ((Constraint) this.mConstraints.get(Integer.valueOf(id))).mCustomConstraints);
                }
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("id unknown ");
                stringBuilder.append(Debug.getName(childAt));
                Log.v(TAG, stringBuilder.toString());
            }
        }
    }

    public void applyToHelper(ConstraintHelper constraintHelper, ConstraintWidget constraintWidget, ConstraintLayout.LayoutParams layoutParams, SparseArray<ConstraintWidget> sparseArray) {
        int id = constraintHelper.getId();
        if (this.mConstraints.containsKey(Integer.valueOf(id))) {
            Constraint constraint = (Constraint) this.mConstraints.get(Integer.valueOf(id));
            if (constraintWidget instanceof HelperWidget) {
                constraintHelper.loadParameters(constraint, (HelperWidget) constraintWidget, layoutParams, sparseArray);
            }
        }
    }

    public void applyToLayoutParams(int i, ConstraintLayout.LayoutParams layoutParams) {
        if (this.mConstraints.containsKey(Integer.valueOf(i))) {
            ((Constraint) this.mConstraints.get(Integer.valueOf(i))).applyTo(layoutParams);
        }
    }

    void applyToInternal(ConstraintLayout constraintLayout, boolean z) {
        int i;
        int[] iArr;
        String str;
        int childCount = constraintLayout.getChildCount();
        HashSet hashSet = new HashSet(this.mConstraints.keySet());
        for (i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            boolean containsKey = this.mConstraints.containsKey(Integer.valueOf(id));
            String str2 = TAG;
            StringBuilder stringBuilder;
            if (containsKey) {
                if (this.mForceId) {
                    if (id == -1) {
                        throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                    }
                }
                if (id != -1) {
                    if (this.mConstraints.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        Constraint constraint = (Constraint) this.mConstraints.get(Integer.valueOf(id));
                        if (childAt instanceof Barrier) {
                            constraint.layout.mHelperType = 1;
                        }
                        int i2 = constraint.layout.mHelperType;
                        if (i2 != -1) {
                            if (i2 == 1) {
                                Barrier barrier = (Barrier) childAt;
                                barrier.setId(id);
                                barrier.setType(constraint.layout.mBarrierDirection);
                                barrier.setMargin(constraint.layout.mBarrierMargin);
                                barrier.setAllowsGoneWidget(constraint.layout.mBarrierAllowsGoneWidgets);
                                Layout layout = constraint.layout;
                                iArr = layout.mReferenceIds;
                                if (iArr != null) {
                                    barrier.setReferencedIds(iArr);
                                } else {
                                    str = layout.mReferenceIdString;
                                    if (str != null) {
                                        layout.mReferenceIds = convertReferenceString(barrier, str);
                                        barrier.setReferencedIds(constraint.layout.mReferenceIds);
                                    }
                                }
                            }
                        }
                        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
                        layoutParams.validate();
                        constraint.applyTo(layoutParams);
                        if (z) {
                            ConstraintAttribute.setAttributes(childAt, constraint.mCustomConstraints);
                        }
                        childAt.setLayoutParams(layoutParams);
                        PropertySet propertySet = constraint.propertySet;
                        if (propertySet.mVisibilityMode == 0) {
                            childAt.setVisibility(propertySet.visibility);
                        }
                        if (VERSION.SDK_INT >= 17) {
                            childAt.setAlpha(constraint.propertySet.alpha);
                            childAt.setRotation(constraint.transform.rotation);
                            childAt.setRotationX(constraint.transform.rotationX);
                            childAt.setRotationY(constraint.transform.rotationY);
                            childAt.setScaleX(constraint.transform.scaleX);
                            childAt.setScaleY(constraint.transform.scaleY);
                            if (!Float.isNaN(constraint.transform.transformPivotX)) {
                                childAt.setPivotX(constraint.transform.transformPivotX);
                            }
                            if (!Float.isNaN(constraint.transform.transformPivotY)) {
                                childAt.setPivotY(constraint.transform.transformPivotY);
                            }
                            childAt.setTranslationX(constraint.transform.translationX);
                            childAt.setTranslationY(constraint.transform.translationY);
                            if (VERSION.SDK_INT >= 21) {
                                childAt.setTranslationZ(constraint.transform.translationZ);
                                Transform transform = constraint.transform;
                                if (transform.applyElevation) {
                                    childAt.setElevation(transform.elevation);
                                }
                            }
                        }
                    } else {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("WARNING NO CONSTRAINTS for view ");
                        stringBuilder.append(id);
                        Log.v(str2, stringBuilder.toString());
                    }
                }
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append("id unknown ");
                stringBuilder.append(Debug.getName(childAt));
                Log.w(str2, stringBuilder.toString());
            }
        }
        z = hashSet.iterator();
        while (z.hasNext()) {
            View barrier2;
            Integer num = (Integer) z.next();
            Constraint constraint2 = (Constraint) this.mConstraints.get(num);
            i = constraint2.layout.mHelperType;
            if (i != -1) {
                if (i == 1) {
                    barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    Layout layout2 = constraint2.layout;
                    iArr = layout2.mReferenceIds;
                    if (iArr != null) {
                        barrier2.setReferencedIds(iArr);
                    } else {
                        str = layout2.mReferenceIdString;
                        if (str != null) {
                            layout2.mReferenceIds = convertReferenceString(barrier2, str);
                            barrier2.setReferencedIds(constraint2.layout.mReferenceIds);
                        }
                    }
                    barrier2.setType(constraint2.layout.mBarrierDirection);
                    barrier2.setMargin(constraint2.layout.mBarrierMargin);
                    ViewGroup.LayoutParams generateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.validateParams();
                    constraint2.applyTo(generateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, generateDefaultLayoutParams);
                }
            }
            if (constraint2.layout.mIsGuideline) {
                barrier2 = new Guideline(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                ViewGroup.LayoutParams generateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                constraint2.applyTo(generateDefaultLayoutParams2);
                constraintLayout.addView(barrier2, generateDefaultLayoutParams2);
            }
        }
    }

    public void center(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f) {
        ConstraintSet constraintSet = this;
        int i8 = i3;
        float f2 = f;
        String str = "margin must be > 0";
        if (i4 < 0) {
            throw new IllegalArgumentException(str);
        } else if (i7 < 0) {
            throw new IllegalArgumentException(str);
        } else if (f2 <= 0.0f || f2 > 1.0f) {
            throw new IllegalArgumentException("bias must be between 0 and 1 inclusive");
        } else {
            int i9;
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 != 6) {
                        if (i8 != 7) {
                            i9 = i;
                            connect(i9, 3, i2, i3, i4);
                            connect(i9, 4, i5, i6, i7);
                            ((Constraint) constraintSet.mConstraints.get(Integer.valueOf(i))).layout.verticalBias = f2;
                            return;
                        }
                    }
                    i9 = i;
                    connect(i9, 6, i2, i3, i4);
                    connect(i9, 7, i5, i6, i7);
                    ((Constraint) constraintSet.mConstraints.get(Integer.valueOf(i))).layout.horizontalBias = f2;
                    return;
                }
            }
            i9 = i;
            connect(i9, 1, i2, i3, i4);
            connect(i9, 2, i5, i6, i7);
            ((Constraint) constraintSet.mConstraints.get(Integer.valueOf(i))).layout.horizontalBias = f2;
        }
    }

    public void centerHorizontally(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f) {
        connect(i, 1, i2, i3, i4);
        connect(i, 2, i5, i6, i7);
        ((Constraint) this.mConstraints.get(Integer.valueOf(i))).layout.horizontalBias = f;
    }

    public void centerHorizontallyRtl(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f) {
        connect(i, 6, i2, i3, i4);
        connect(i, 7, i5, i6, i7);
        ((Constraint) this.mConstraints.get(Integer.valueOf(i))).layout.horizontalBias = f;
    }

    public void centerVertically(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f) {
        connect(i, 3, i2, i3, i4);
        connect(i, 4, i5, i6, i7);
        ((Constraint) this.mConstraints.get(Integer.valueOf(i))).layout.verticalBias = f;
    }

    public void createVerticalChain(int i, int i2, int i3, int i4, int[] iArr, float[] fArr, int i5) {
        ConstraintSet constraintSet = this;
        int[] iArr2 = iArr;
        float[] fArr2 = fArr;
        String str = "must have 2 or more widgets in a chain";
        if (iArr2.length >= 2) {
            if (fArr2 != null) {
                if (fArr2.length != iArr2.length) {
                    throw new IllegalArgumentException(str);
                }
            }
            if (fArr2 != null) {
                get(iArr2[0]).layout.verticalWeight = fArr2[0];
            }
            get(iArr2[0]).layout.verticalChainStyle = i5;
            connect(iArr2[0], 3, i, i2, 0);
            for (int i6 = 1; i6 < iArr2.length; i6++) {
                int i7 = iArr2[i6];
                int i8 = i6 - 1;
                connect(iArr2[i6], 3, iArr2[i8], 4, 0);
                connect(iArr2[i8], 4, iArr2[i6], 3, 0);
                if (fArr2 != null) {
                    get(iArr2[i6]).layout.verticalWeight = fArr2[i6];
                }
            }
            connect(iArr2[iArr2.length - 1], 4, i3, i4, 0);
            return;
        }
        throw new IllegalArgumentException(str);
    }

    public void createHorizontalChain(int i, int i2, int i3, int i4, int[] iArr, float[] fArr, int i5) {
        createHorizontalChain(i, i2, i3, i4, iArr, fArr, i5, 1, 2);
    }

    public void createHorizontalChainRtl(int i, int i2, int i3, int i4, int[] iArr, float[] fArr, int i5) {
        createHorizontalChain(i, i2, i3, i4, iArr, fArr, i5, 6, 7);
    }

    private void createHorizontalChain(int i, int i2, int i3, int i4, int[] iArr, float[] fArr, int i5, int i6, int i7) {
        ConstraintSet constraintSet = this;
        int[] iArr2 = iArr;
        float[] fArr2 = fArr;
        String str = "must have 2 or more widgets in a chain";
        if (iArr2.length >= 2) {
            if (fArr2 != null) {
                if (fArr2.length != iArr2.length) {
                    throw new IllegalArgumentException(str);
                }
            }
            if (fArr2 != null) {
                get(iArr2[0]).layout.horizontalWeight = fArr2[0];
            }
            get(iArr2[0]).layout.horizontalChainStyle = i5;
            connect(iArr2[0], i6, i, i2, -1);
            for (int i8 = 1; i8 < iArr2.length; i8++) {
                int i9 = iArr2[i8];
                int i10 = i8 - 1;
                connect(iArr2[i8], i6, iArr2[i10], i7, -1);
                connect(iArr2[i10], i7, iArr2[i8], i6, -1);
                if (fArr2 != null) {
                    get(iArr2[i8]).layout.horizontalWeight = fArr2[i8];
                }
            }
            connect(iArr2[iArr2.length - 1], i7, i3, i4, -1);
            return;
        }
        throw new IllegalArgumentException(str);
    }

    public void connect(int i, int i2, int i3, int i4, int i5) {
        if (!this.mConstraints.containsKey(Integer.valueOf(i))) {
            this.mConstraints.put(Integer.valueOf(i), new Constraint());
        }
        Constraint constraint = (Constraint) this.mConstraints.get(Integer.valueOf(i));
        String str = "right to ";
        String str2 = " undefined";
        switch (i2) {
            case 1:
                if (i4 == 1) {
                    i2 = constraint.layout;
                    i2.leftToLeft = i3;
                    i2.leftToRight = -1;
                } else if (i4 == 2) {
                    i2 = constraint.layout;
                    i2.leftToRight = i3;
                    i2.leftToLeft = -1;
                } else {
                    i2 = new StringBuilder();
                    i2.append("Left to ");
                    i2.append(sideToString(i4));
                    i2.append(str2);
                    throw new IllegalArgumentException(i2.toString());
                }
                constraint.layout.leftMargin = i5;
                return;
            case 2:
                if (i4 == 1) {
                    i2 = constraint.layout;
                    i2.rightToLeft = i3;
                    i2.rightToRight = -1;
                } else if (i4 == 2) {
                    i2 = constraint.layout;
                    i2.rightToRight = i3;
                    i2.rightToLeft = -1;
                } else {
                    i2 = new StringBuilder();
                    i2.append(str);
                    i2.append(sideToString(i4));
                    i2.append(str2);
                    throw new IllegalArgumentException(i2.toString());
                }
                constraint.layout.rightMargin = i5;
                return;
            case 3:
                if (i4 == 3) {
                    i2 = constraint.layout;
                    i2.topToTop = i3;
                    i2.topToBottom = -1;
                    i2.baselineToBaseline = -1;
                } else if (i4 == 4) {
                    i2 = constraint.layout;
                    i2.topToBottom = i3;
                    i2.topToTop = -1;
                    i2.baselineToBaseline = -1;
                } else {
                    i2 = new StringBuilder();
                    i2.append(str);
                    i2.append(sideToString(i4));
                    i2.append(str2);
                    throw new IllegalArgumentException(i2.toString());
                }
                constraint.layout.topMargin = i5;
                return;
            case 4:
                if (i4 == 4) {
                    i2 = constraint.layout;
                    i2.bottomToBottom = i3;
                    i2.bottomToTop = -1;
                    i2.baselineToBaseline = -1;
                } else if (i4 == 3) {
                    i2 = constraint.layout;
                    i2.bottomToTop = i3;
                    i2.bottomToBottom = -1;
                    i2.baselineToBaseline = -1;
                } else {
                    i2 = new StringBuilder();
                    i2.append(str);
                    i2.append(sideToString(i4));
                    i2.append(str2);
                    throw new IllegalArgumentException(i2.toString());
                }
                constraint.layout.bottomMargin = i5;
                return;
            case 5:
                if (i4 == 5) {
                    i = constraint.layout;
                    i.baselineToBaseline = i3;
                    i.bottomToBottom = -1;
                    i.bottomToTop = -1;
                    i.topToTop = -1;
                    i.topToBottom = -1;
                    return;
                }
                i2 = new StringBuilder();
                i2.append(str);
                i2.append(sideToString(i4));
                i2.append(str2);
                throw new IllegalArgumentException(i2.toString());
            case 6:
                if (i4 == 6) {
                    i2 = constraint.layout;
                    i2.startToStart = i3;
                    i2.startToEnd = -1;
                } else if (i4 == 7) {
                    i2 = constraint.layout;
                    i2.startToEnd = i3;
                    i2.startToStart = -1;
                } else {
                    i2 = new StringBuilder();
                    i2.append(str);
                    i2.append(sideToString(i4));
                    i2.append(str2);
                    throw new IllegalArgumentException(i2.toString());
                }
                constraint.layout.startMargin = i5;
                return;
            case 7:
                if (i4 == 7) {
                    i2 = constraint.layout;
                    i2.endToEnd = i3;
                    i2.endToStart = -1;
                } else if (i4 == 6) {
                    i2 = constraint.layout;
                    i2.endToStart = i3;
                    i2.endToEnd = -1;
                } else {
                    i2 = new StringBuilder();
                    i2.append(str);
                    i2.append(sideToString(i4));
                    i2.append(str2);
                    throw new IllegalArgumentException(i2.toString());
                }
                constraint.layout.endMargin = i5;
                return;
            default:
                i3 = new StringBuilder();
                i3.append(sideToString(i2));
                i3.append(" to ");
                i3.append(sideToString(i4));
                i3.append(" unknown");
                throw new IllegalArgumentException(i3.toString());
        }
    }

    public void connect(int i, int i2, int i3, int i4) {
        if (!this.mConstraints.containsKey(Integer.valueOf(i))) {
            this.mConstraints.put(Integer.valueOf(i), new Constraint());
        }
        Constraint constraint = (Constraint) this.mConstraints.get(Integer.valueOf(i));
        String str = "right to ";
        String str2 = " undefined";
        switch (i2) {
            case 1:
                if (i4 == 1) {
                    i = constraint.layout;
                    i.leftToLeft = i3;
                    i.leftToRight = -1;
                    return;
                } else if (i4 == 2) {
                    i = constraint.layout;
                    i.leftToRight = i3;
                    i.leftToLeft = -1;
                    return;
                } else {
                    i2 = new StringBuilder();
                    i2.append("left to ");
                    i2.append(sideToString(i4));
                    i2.append(str2);
                    throw new IllegalArgumentException(i2.toString());
                }
            case 2:
                if (i4 == 1) {
                    i = constraint.layout;
                    i.rightToLeft = i3;
                    i.rightToRight = -1;
                    return;
                } else if (i4 == 2) {
                    i = constraint.layout;
                    i.rightToRight = i3;
                    i.rightToLeft = -1;
                    return;
                } else {
                    i2 = new StringBuilder();
                    i2.append(str);
                    i2.append(sideToString(i4));
                    i2.append(str2);
                    throw new IllegalArgumentException(i2.toString());
                }
            case 3:
                if (i4 == 3) {
                    i = constraint.layout;
                    i.topToTop = i3;
                    i.topToBottom = -1;
                    i.baselineToBaseline = -1;
                    return;
                } else if (i4 == 4) {
                    i = constraint.layout;
                    i.topToBottom = i3;
                    i.topToTop = -1;
                    i.baselineToBaseline = -1;
                    return;
                } else {
                    i2 = new StringBuilder();
                    i2.append(str);
                    i2.append(sideToString(i4));
                    i2.append(str2);
                    throw new IllegalArgumentException(i2.toString());
                }
            case 4:
                if (i4 == 4) {
                    i = constraint.layout;
                    i.bottomToBottom = i3;
                    i.bottomToTop = -1;
                    i.baselineToBaseline = -1;
                    return;
                } else if (i4 == 3) {
                    i = constraint.layout;
                    i.bottomToTop = i3;
                    i.bottomToBottom = -1;
                    i.baselineToBaseline = -1;
                    return;
                } else {
                    i2 = new StringBuilder();
                    i2.append(str);
                    i2.append(sideToString(i4));
                    i2.append(str2);
                    throw new IllegalArgumentException(i2.toString());
                }
            case 5:
                if (i4 == 5) {
                    i = constraint.layout;
                    i.baselineToBaseline = i3;
                    i.bottomToBottom = -1;
                    i.bottomToTop = -1;
                    i.topToTop = -1;
                    i.topToBottom = -1;
                    return;
                }
                i2 = new StringBuilder();
                i2.append(str);
                i2.append(sideToString(i4));
                i2.append(str2);
                throw new IllegalArgumentException(i2.toString());
            case 6:
                if (i4 == 6) {
                    i = constraint.layout;
                    i.startToStart = i3;
                    i.startToEnd = -1;
                    return;
                } else if (i4 == 7) {
                    i = constraint.layout;
                    i.startToEnd = i3;
                    i.startToStart = -1;
                    return;
                } else {
                    i2 = new StringBuilder();
                    i2.append(str);
                    i2.append(sideToString(i4));
                    i2.append(str2);
                    throw new IllegalArgumentException(i2.toString());
                }
            case 7:
                if (i4 == 7) {
                    i = constraint.layout;
                    i.endToEnd = i3;
                    i.endToStart = -1;
                    return;
                } else if (i4 == 6) {
                    i = constraint.layout;
                    i.endToStart = i3;
                    i.endToEnd = -1;
                    return;
                } else {
                    i2 = new StringBuilder();
                    i2.append(str);
                    i2.append(sideToString(i4));
                    i2.append(str2);
                    throw new IllegalArgumentException(i2.toString());
                }
            default:
                i3 = new StringBuilder();
                i3.append(sideToString(i2));
                i3.append(" to ");
                i3.append(sideToString(i4));
                i3.append(" unknown");
                throw new IllegalArgumentException(i3.toString());
        }
    }

    public void centerHorizontally(int i, int i2) {
        if (i2 == 0) {
            center(i, 0, 1, 0, 0, 2, 0, 0.5f);
        } else {
            center(i, i2, 2, 0, i2, 1, 0, 0.5f);
        }
    }

    public void centerHorizontallyRtl(int i, int i2) {
        if (i2 == 0) {
            center(i, 0, 6, 0, 0, 7, 0, 0.5f);
        } else {
            center(i, i2, 7, 0, i2, 6, 0, 0.5f);
        }
    }

    public void centerVertically(int i, int i2) {
        if (i2 == 0) {
            center(i, 0, 3, 0, 0, 4, 0, 0.5f);
        } else {
            center(i, i2, 4, 0, i2, 3, 0, 0.5f);
        }
    }

    public void clear(int i) {
        this.mConstraints.remove(Integer.valueOf(i));
    }

    public void clear(int i, int i2) {
        if (this.mConstraints.containsKey(Integer.valueOf(i))) {
            Constraint constraint = (Constraint) this.mConstraints.get(Integer.valueOf(i));
            switch (i2) {
                case 1:
                    i = constraint.layout;
                    i.leftToRight = -1;
                    i.leftToLeft = -1;
                    i.leftMargin = -1;
                    i.goneLeftMargin = -1;
                    return;
                case 2:
                    i = constraint.layout;
                    i.rightToRight = -1;
                    i.rightToLeft = -1;
                    i.rightMargin = -1;
                    i.goneRightMargin = -1;
                    return;
                case 3:
                    i = constraint.layout;
                    i.topToBottom = -1;
                    i.topToTop = -1;
                    i.topMargin = -1;
                    i.goneTopMargin = -1;
                    return;
                case 4:
                    i = constraint.layout;
                    i.bottomToTop = -1;
                    i.bottomToBottom = -1;
                    i.bottomMargin = -1;
                    i.goneBottomMargin = -1;
                    return;
                case 5:
                    constraint.layout.baselineToBaseline = -1;
                    return;
                case 6:
                    i = constraint.layout;
                    i.startToEnd = -1;
                    i.startToStart = -1;
                    i.startMargin = -1;
                    i.goneStartMargin = -1;
                    return;
                case 7:
                    i = constraint.layout;
                    i.endToStart = -1;
                    i.endToEnd = -1;
                    i.endMargin = -1;
                    i.goneEndMargin = -1;
                    return;
                default:
                    throw new IllegalArgumentException("unknown constraint");
            }
        }
    }

    public void setMargin(int i, int i2, int i3) {
        i = get(i);
        switch (i2) {
            case 1:
                i.layout.leftMargin = i3;
                return;
            case 2:
                i.layout.rightMargin = i3;
                return;
            case 3:
                i.layout.topMargin = i3;
                return;
            case 4:
                i.layout.bottomMargin = i3;
                return;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                i.layout.startMargin = i3;
                return;
            case 7:
                i.layout.endMargin = i3;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void setGoneMargin(int i, int i2, int i3) {
        i = get(i);
        switch (i2) {
            case 1:
                i.layout.goneLeftMargin = i3;
                return;
            case 2:
                i.layout.goneRightMargin = i3;
                return;
            case 3:
                i.layout.goneTopMargin = i3;
                return;
            case 4:
                i.layout.goneBottomMargin = i3;
                return;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                i.layout.goneStartMargin = i3;
                return;
            case 7:
                i.layout.goneEndMargin = i3;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void setHorizontalBias(int i, float f) {
        get(i).layout.horizontalBias = f;
    }

    public void setVerticalBias(int i, float f) {
        get(i).layout.verticalBias = f;
    }

    public void setDimensionRatio(int i, String str) {
        get(i).layout.dimensionRatio = str;
    }

    public void setVisibility(int i, int i2) {
        get(i).propertySet.visibility = i2;
    }

    public void setVisibilityMode(int i, int i2) {
        get(i).propertySet.mVisibilityMode = i2;
    }

    public int getVisibilityMode(int i) {
        return get(i).propertySet.mVisibilityMode;
    }

    public int getVisibility(int i) {
        return get(i).propertySet.visibility;
    }

    public int getHeight(int i) {
        return get(i).layout.mHeight;
    }

    public int getWidth(int i) {
        return get(i).layout.mWidth;
    }

    public void setAlpha(int i, float f) {
        get(i).propertySet.alpha = f;
    }

    public boolean getApplyElevation(int i) {
        return get(i).transform.applyElevation;
    }

    public void setApplyElevation(int i, boolean z) {
        if (VERSION.SDK_INT >= 21) {
            get(i).transform.applyElevation = z;
        }
    }

    public void setElevation(int i, float f) {
        if (VERSION.SDK_INT >= 21) {
            get(i).transform.elevation = f;
            get(i).transform.applyElevation = true;
        }
    }

    public void setRotation(int i, float f) {
        get(i).transform.rotation = f;
    }

    public void setRotationX(int i, float f) {
        get(i).transform.rotationX = f;
    }

    public void setRotationY(int i, float f) {
        get(i).transform.rotationY = f;
    }

    public void setScaleX(int i, float f) {
        get(i).transform.scaleX = f;
    }

    public void setScaleY(int i, float f) {
        get(i).transform.scaleY = f;
    }

    public void setTransformPivotX(int i, float f) {
        get(i).transform.transformPivotX = f;
    }

    public void setTransformPivotY(int i, float f) {
        get(i).transform.transformPivotY = f;
    }

    public void setTransformPivot(int i, float f, float f2) {
        i = get(i).transform;
        i.transformPivotY = f2;
        i.transformPivotX = f;
    }

    public void setTranslationX(int i, float f) {
        get(i).transform.translationX = f;
    }

    public void setTranslationY(int i, float f) {
        get(i).transform.translationY = f;
    }

    public void setTranslation(int i, float f, float f2) {
        i = get(i).transform;
        i.translationX = f;
        i.translationY = f2;
    }

    public void setTranslationZ(int i, float f) {
        if (VERSION.SDK_INT >= 21) {
            get(i).transform.translationZ = f;
        }
    }

    public void setEditorAbsoluteX(int i, int i2) {
        get(i).layout.editorAbsoluteX = i2;
    }

    public void setEditorAbsoluteY(int i, int i2) {
        get(i).layout.editorAbsoluteY = i2;
    }

    public void constrainHeight(int i, int i2) {
        get(i).layout.mHeight = i2;
    }

    public void constrainWidth(int i, int i2) {
        get(i).layout.mWidth = i2;
    }

    public void constrainCircle(int i, int i2, int i3, float f) {
        i = get(i).layout;
        i.circleConstraint = i2;
        i.circleRadius = i3;
        i.circleAngle = f;
    }

    public void constrainMaxHeight(int i, int i2) {
        get(i).layout.heightMax = i2;
    }

    public void constrainMaxWidth(int i, int i2) {
        get(i).layout.widthMax = i2;
    }

    public void constrainMinHeight(int i, int i2) {
        get(i).layout.heightMin = i2;
    }

    public void constrainMinWidth(int i, int i2) {
        get(i).layout.widthMin = i2;
    }

    public void constrainPercentWidth(int i, float f) {
        get(i).layout.widthPercent = f;
    }

    public void constrainPercentHeight(int i, float f) {
        get(i).layout.heightPercent = f;
    }

    public void constrainDefaultHeight(int i, int i2) {
        get(i).layout.heightDefault = i2;
    }

    public void constrainedWidth(int i, boolean z) {
        get(i).layout.constrainedWidth = z;
    }

    public void constrainedHeight(int i, boolean z) {
        get(i).layout.constrainedHeight = z;
    }

    public void constrainDefaultWidth(int i, int i2) {
        get(i).layout.widthDefault = i2;
    }

    public void setHorizontalWeight(int i, float f) {
        get(i).layout.horizontalWeight = f;
    }

    public void setVerticalWeight(int i, float f) {
        get(i).layout.verticalWeight = f;
    }

    public void setHorizontalChainStyle(int i, int i2) {
        get(i).layout.horizontalChainStyle = i2;
    }

    public void setVerticalChainStyle(int i, int i2) {
        get(i).layout.verticalChainStyle = i2;
    }

    public void addToHorizontalChain(int i, int i2, int i3) {
        connect(i, 1, i2, i2 == 0 ? 1 : 2, 0);
        connect(i, 2, i3, i3 == 0 ? 2 : 1, 0);
        if (i2 != 0) {
            connect(i2, 2, i, 1, 0);
        }
        if (i3 != 0) {
            connect(i3, 1, i, 2, 0);
        }
    }

    public void addToHorizontalChainRTL(int i, int i2, int i3) {
        connect(i, 6, i2, i2 == 0 ? 6 : 7, 0);
        connect(i, 7, i3, i3 == 0 ? 7 : 6, 0);
        if (i2 != 0) {
            connect(i2, 7, i, 6, 0);
        }
        if (i3 != 0) {
            connect(i3, 6, i, 7, 0);
        }
    }

    public void addToVerticalChain(int i, int i2, int i3) {
        connect(i, 3, i2, i2 == 0 ? 3 : 4, 0);
        connect(i, 4, i3, i3 == 0 ? 4 : 3, 0);
        if (i2 != 0) {
            connect(i2, 4, i, 3, 0);
        }
        if (i2 != 0) {
            connect(i3, 3, i, 4, 0);
        }
    }

    public void removeFromVerticalChain(int i) {
        if (this.mConstraints.containsKey(Integer.valueOf(i))) {
            Constraint constraint = (Constraint) this.mConstraints.get(Integer.valueOf(i));
            Layout layout = constraint.layout;
            int i2 = layout.topToBottom;
            int i3 = layout.bottomToTop;
            if (!(i2 == -1 && i3 == -1)) {
                if (i2 != -1 && i3 != -1) {
                    connect(i2, 4, i3, 3, 0);
                    connect(i3, 3, i2, 4, 0);
                } else if (!(i2 == -1 && i3 == -1)) {
                    Layout layout2 = constraint.layout;
                    int i4 = layout2.bottomToBottom;
                    if (i4 != -1) {
                        connect(i2, 4, i4, 4, 0);
                    } else {
                        i4 = layout2.topToTop;
                        if (i4 != -1) {
                            connect(i3, 3, i4, 3, 0);
                        }
                    }
                }
            }
        }
        clear(i, 3);
        clear(i, 4);
    }

    public void removeFromHorizontalChain(int i) {
        if (this.mConstraints.containsKey(Integer.valueOf(i))) {
            int i2;
            Layout layout;
            Constraint constraint = (Constraint) this.mConstraints.get(Integer.valueOf(i));
            Layout layout2 = constraint.layout;
            int i3 = layout2.leftToRight;
            int i4 = layout2.rightToLeft;
            if (i3 == -1) {
                if (i4 == -1) {
                    i2 = layout2.startToEnd;
                    i4 = layout2.endToStart;
                    if (!(i2 == -1 && i4 == -1)) {
                        if (i2 != -1 && i4 != -1) {
                            connect(i2, 7, i4, 6, 0);
                            connect(i4, 6, i3, 7, 0);
                        } else if (!(i3 == -1 && i4 == -1)) {
                            layout = constraint.layout;
                            i2 = layout.rightToRight;
                            if (i2 != -1) {
                                connect(i3, 7, i2, 7, 0);
                            } else {
                                i2 = layout.leftToLeft;
                                if (i2 != -1) {
                                    connect(i4, 6, i2, 6, 0);
                                }
                            }
                        }
                    }
                    clear(i, 6);
                    clear(i, 7);
                    return;
                }
            }
            if (i3 != -1 && i4 != -1) {
                connect(i3, 2, i4, 1, 0);
                connect(i4, 1, i3, 2, 0);
            } else if (!(i3 == -1 && i4 == -1)) {
                layout = constraint.layout;
                i2 = layout.rightToRight;
                if (i2 != -1) {
                    connect(i3, 2, i2, 2, 0);
                } else {
                    i2 = layout.leftToLeft;
                    if (i2 != -1) {
                        connect(i4, 1, i2, 1, 0);
                    }
                }
            }
            clear(i, 1);
            clear(i, 2);
        }
    }

    public void create(int i, int i2) {
        i = get(i).layout;
        i.mIsGuideline = true;
        i.orientation = i2;
    }

    public void createBarrier(int i, int i2, int i3, int... iArr) {
        i = get(i).layout;
        i.mHelperType = 1;
        i.mBarrierDirection = i2;
        i.mBarrierMargin = i3;
        i.mIsGuideline = false;
        i.mReferenceIds = iArr;
    }

    public void setGuidelineBegin(int i, int i2) {
        get(i).layout.guideBegin = i2;
        get(i).layout.guideEnd = -1;
        get(i).layout.guidePercent = -1082130432;
    }

    public void setGuidelineEnd(int i, int i2) {
        get(i).layout.guideEnd = i2;
        get(i).layout.guideBegin = -1;
        get(i).layout.guidePercent = -1082130432;
    }

    public void setGuidelinePercent(int i, float f) {
        get(i).layout.guidePercent = f;
        get(i).layout.guideEnd = -1;
        get(i).layout.guideBegin = -1;
    }

    public void setBarrierType(int i, int i2) {
        get(i).layout.mHelperType = i2;
    }

    public void removeAttribute(String str) {
        this.mSavedAttributes.remove(str);
    }

    public void setIntValue(int i, String str, int i2) {
        get(i).setIntValue(str, i2);
    }

    public void setColorValue(int i, String str, int i2) {
        get(i).setColorValue(str, i2);
    }

    public void setFloatValue(int i, String str, float f) {
        get(i).setFloatValue(str, f);
    }

    public void setStringValue(int i, String str, String str2) {
        get(i).setStringValue(str, str2);
    }

    private void addAttributes(AttributeType attributeType, String... strArr) {
        for (int i = 0; i < strArr.length; i++) {
            if (this.mSavedAttributes.containsKey(strArr[i])) {
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.mSavedAttributes.get(strArr[i]);
                if (constraintAttribute.getType() != attributeType) {
                    strArr = new StringBuilder();
                    strArr.append("ConstraintAttribute is already a ");
                    strArr.append(constraintAttribute.getType().name());
                    throw new IllegalArgumentException(strArr.toString());
                }
            } else {
                this.mSavedAttributes.put(strArr[i], new ConstraintAttribute(strArr[i], attributeType));
            }
        }
    }

    public void parseIntAttributes(Constraint constraint, String str) {
        str = str.split(",");
        for (int i = 0; i < str.length; i++) {
            String[] split = str[i].split("=");
            if (split.length != 2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(" Unable to parse ");
                stringBuilder.append(str[i]);
                Log.w(TAG, stringBuilder.toString());
            } else {
                constraint.setFloatValue(split[0], (float) Integer.decode(split[1]).intValue());
            }
        }
    }

    public void parseColorAttributes(Constraint constraint, String str) {
        str = str.split(",");
        for (int i = 0; i < str.length; i++) {
            String[] split = str[i].split("=");
            if (split.length != 2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(" Unable to parse ");
                stringBuilder.append(str[i]);
                Log.w(TAG, stringBuilder.toString());
            } else {
                constraint.setColorValue(split[0], Color.parseColor(split[1]));
            }
        }
    }

    public void parseFloatAttributes(Constraint constraint, String str) {
        str = str.split(",");
        for (int i = 0; i < str.length; i++) {
            String[] split = str[i].split("=");
            if (split.length != 2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(" Unable to parse ");
                stringBuilder.append(str[i]);
                Log.w(TAG, stringBuilder.toString());
            } else {
                constraint.setFloatValue(split[0], Float.parseFloat(split[1]));
            }
        }
    }

    public void parseStringAttributes(Constraint constraint, String str) {
        str = splitString(str);
        for (int i = 0; i < str.length; i++) {
            String[] split = str[i].split("=");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(" Unable to parse ");
            stringBuilder.append(str[i]);
            Log.w(TAG, stringBuilder.toString());
            constraint.setStringValue(split[0], split[1]);
        }
    }

    private static String[] splitString(String str) {
        str = str.toCharArray();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < str.length; i3++) {
            if (str[i3] == ',' && i2 == 0) {
                arrayList.add(new String(str, i, i3 - i));
                i = i3 + 1;
            } else if (str[i3] == Typography.quote) {
                i2 ^= 1;
            }
        }
        arrayList.add(new String(str, i, str.length - i));
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public void addIntAttributes(String... strArr) {
        addAttributes(AttributeType.INT_TYPE, strArr);
    }

    public void addColorAttributes(String... strArr) {
        addAttributes(AttributeType.COLOR_TYPE, strArr);
    }

    public void addFloatAttributes(String... strArr) {
        addAttributes(AttributeType.FLOAT_TYPE, strArr);
    }

    public void addStringAttributes(String... strArr) {
        addAttributes(AttributeType.STRING_TYPE, strArr);
    }

    private Constraint get(int i) {
        if (!this.mConstraints.containsKey(Integer.valueOf(i))) {
            this.mConstraints.put(Integer.valueOf(i), new Constraint());
        }
        return (Constraint) this.mConstraints.get(Integer.valueOf(i));
    }

    public void load(Context context, int i) {
        i = context.getResources().getXml(i);
        try {
            for (int eventType = i.getEventType(); eventType != 1; eventType = i.next()) {
                if (eventType == 0) {
                    i.getName();
                } else if (eventType == 2) {
                    String name = i.getName();
                    Constraint fillFromAttributeList = fillFromAttributeList(context, Xml.asAttributeSet(i));
                    if (name.equalsIgnoreCase("Guideline")) {
                        fillFromAttributeList.layout.mIsGuideline = true;
                    }
                    this.mConstraints.put(Integer.valueOf(fillFromAttributeList.mViewId), fillFromAttributeList);
                }
            }
        } catch (Context context2) {
            context2.printStackTrace();
        } catch (Context context22) {
            context22.printStackTrace();
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void load(android.content.Context r10, org.xmlpull.v1.XmlPullParser r11) {
        /*
        r9 = this;
        r0 = r11.getEventType();	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r1 = 0;
        r2 = r1;
    L_0x0006:
        r3 = 1;
        if (r0 == r3) goto L_0x018a;
    L_0x0009:
        if (r0 == 0) goto L_0x0178;
    L_0x000b:
        r4 = "Constraint";
        r5 = 3;
        r6 = 2;
        if (r0 == r6) goto L_0x0036;
    L_0x0011:
        if (r0 == r5) goto L_0x0015;
    L_0x0013:
        goto L_0x017b;
    L_0x0015:
        r0 = r11.getName();	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r3 = "ConstraintSet";
        r3 = r3.equals(r0);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        if (r3 == 0) goto L_0x0022;
    L_0x0021:
        return;
    L_0x0022:
        r0 = r0.equalsIgnoreCase(r4);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        if (r0 == 0) goto L_0x017b;
    L_0x0028:
        r0 = r9.mConstraints;	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r3 = r2.mViewId;	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r3 = java.lang.Integer.valueOf(r3);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0.put(r3, r2);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r2 = r1;
        goto L_0x017b;
    L_0x0036:
        r0 = r11.getName();	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r7 = -1;
        r8 = r0.hashCode();	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        switch(r8) {
            case -2025855158: goto L_0x0087;
            case -1984451626: goto L_0x007d;
            case -1269513683: goto L_0x0073;
            case -1238332596: goto L_0x0069;
            case -71750448: goto L_0x005f;
            case 1331510167: goto L_0x0055;
            case 1791837707: goto L_0x004b;
            case 1803088381: goto L_0x0043;
            default: goto L_0x0042;
        };	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
    L_0x0042:
        goto L_0x0091;
    L_0x0043:
        r0 = r0.equals(r4);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        if (r0 == 0) goto L_0x0091;
    L_0x0049:
        r0 = 0;
        goto L_0x0092;
    L_0x004b:
        r4 = "CustomAttribute";
        r0 = r0.equals(r4);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        if (r0 == 0) goto L_0x0091;
    L_0x0053:
        r0 = 7;
        goto L_0x0092;
    L_0x0055:
        r4 = "Barrier";
        r0 = r0.equals(r4);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        if (r0 == 0) goto L_0x0091;
    L_0x005d:
        r0 = 2;
        goto L_0x0092;
    L_0x005f:
        r4 = "Guideline";
        r0 = r0.equals(r4);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        if (r0 == 0) goto L_0x0091;
    L_0x0067:
        r0 = 1;
        goto L_0x0092;
    L_0x0069:
        r4 = "Transform";
        r0 = r0.equals(r4);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        if (r0 == 0) goto L_0x0091;
    L_0x0071:
        r0 = 4;
        goto L_0x0092;
    L_0x0073:
        r4 = "PropertySet";
        r0 = r0.equals(r4);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        if (r0 == 0) goto L_0x0091;
    L_0x007b:
        r0 = 3;
        goto L_0x0092;
    L_0x007d:
        r4 = "Motion";
        r0 = r0.equals(r4);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        if (r0 == 0) goto L_0x0091;
    L_0x0085:
        r0 = 6;
        goto L_0x0092;
    L_0x0087:
        r4 = "Layout";
        r0 = r0.equals(r4);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        if (r0 == 0) goto L_0x0091;
    L_0x008f:
        r0 = 5;
        goto L_0x0092;
    L_0x0091:
        r0 = -1;
    L_0x0092:
        r4 = "XML parser error must be within a Constraint ";
        switch(r0) {
            case 0: goto L_0x016f;
            case 1: goto L_0x015e;
            case 2: goto L_0x0151;
            case 3: goto L_0x012c;
            case 4: goto L_0x0107;
            case 5: goto L_0x00e1;
            case 6: goto L_0x00bb;
            case 7: goto L_0x0099;
            default: goto L_0x0097;
        };
    L_0x0097:
        goto L_0x017b;
    L_0x0099:
        if (r2 == 0) goto L_0x00a2;
    L_0x009b:
        r0 = r2.mCustomConstraints;	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        androidx.constraintlayout.widget.ConstraintAttribute.parse(r10, r11, r0);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        goto L_0x017b;
    L_0x00a2:
        r10 = new java.lang.RuntimeException;	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0 = new java.lang.StringBuilder;	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0.<init>();	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0.append(r4);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r11 = r11.getLineNumber();	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0.append(r11);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r11 = r0.toString();	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r10.<init>(r11);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        throw r10;	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
    L_0x00bb:
        if (r2 == 0) goto L_0x00c8;
    L_0x00bd:
        r0 = r2.motion;	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r3 = android.util.Xml.asAttributeSet(r11);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0.fillFromAttributeList(r10, r3);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        goto L_0x017b;
    L_0x00c8:
        r10 = new java.lang.RuntimeException;	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0 = new java.lang.StringBuilder;	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0.<init>();	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0.append(r4);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r11 = r11.getLineNumber();	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0.append(r11);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r11 = r0.toString();	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r10.<init>(r11);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        throw r10;	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
    L_0x00e1:
        if (r2 == 0) goto L_0x00ee;
    L_0x00e3:
        r0 = r2.layout;	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r3 = android.util.Xml.asAttributeSet(r11);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0.fillFromAttributeList(r10, r3);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        goto L_0x017b;
    L_0x00ee:
        r10 = new java.lang.RuntimeException;	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0 = new java.lang.StringBuilder;	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0.<init>();	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0.append(r4);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r11 = r11.getLineNumber();	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0.append(r11);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r11 = r0.toString();	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r10.<init>(r11);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        throw r10;	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
    L_0x0107:
        if (r2 == 0) goto L_0x0113;
    L_0x0109:
        r0 = r2.transform;	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r3 = android.util.Xml.asAttributeSet(r11);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0.fillFromAttributeList(r10, r3);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        goto L_0x017b;
    L_0x0113:
        r10 = new java.lang.RuntimeException;	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0 = new java.lang.StringBuilder;	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0.<init>();	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0.append(r4);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r11 = r11.getLineNumber();	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0.append(r11);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r11 = r0.toString();	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r10.<init>(r11);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        throw r10;	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
    L_0x012c:
        if (r2 == 0) goto L_0x0138;
    L_0x012e:
        r0 = r2.propertySet;	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r3 = android.util.Xml.asAttributeSet(r11);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0.fillFromAttributeList(r10, r3);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        goto L_0x017b;
    L_0x0138:
        r10 = new java.lang.RuntimeException;	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0 = new java.lang.StringBuilder;	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0.<init>();	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0.append(r4);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r11 = r11.getLineNumber();	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0.append(r11);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r11 = r0.toString();	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r10.<init>(r11);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        throw r10;	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
    L_0x0151:
        r0 = android.util.Xml.asAttributeSet(r11);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r2 = r9.fillFromAttributeList(r10, r0);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0 = r2.layout;	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0.mHelperType = r3;	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        goto L_0x017b;
    L_0x015e:
        r0 = android.util.Xml.asAttributeSet(r11);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r2 = r9.fillFromAttributeList(r10, r0);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0 = r2.layout;	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0.mIsGuideline = r3;	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0 = r2.layout;	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r0.mApply = r3;	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        goto L_0x017b;
    L_0x016f:
        r0 = android.util.Xml.asAttributeSet(r11);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        r2 = r9.fillFromAttributeList(r10, r0);	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        goto L_0x017b;
    L_0x0178:
        r11.getName();	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
    L_0x017b:
        r0 = r11.next();	 Catch:{ XmlPullParserException -> 0x0186, IOException -> 0x0181 }
        goto L_0x0006;
    L_0x0181:
        r10 = move-exception;
        r10.printStackTrace();
        goto L_0x018a;
    L_0x0186:
        r10 = move-exception;
        r10.printStackTrace();
    L_0x018a:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintSet.load(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    private static int lookupID(TypedArray typedArray, int i, int i2) {
        i2 = typedArray.getResourceId(i, i2);
        return i2 == -1 ? typedArray.getInt(i, -1) : i2;
    }

    private Constraint fillFromAttributeList(Context context, AttributeSet attributeSet) {
        Constraint constraint = new Constraint();
        attributeSet = context.obtainStyledAttributes(attributeSet, R.styleable.Constraint);
        populateConstraint(context, constraint, attributeSet);
        attributeSet.recycle();
        return constraint;
    }

    private void populateConstraint(Context context, Constraint constraint, TypedArray typedArray) {
        context = typedArray.getIndexCount();
        for (int i = 0; i < context; i++) {
            int index = typedArray.getIndex(i);
            if (index != R.styleable.Constraint_android_id) {
                constraint.motion.mApply = true;
                constraint.layout.mApply = true;
                constraint.propertySet.mApply = true;
                constraint.transform.mApply = true;
            }
            int i2 = mapToConstant.get(index);
            String str = "   ";
            String str2 = TAG;
            Layout layout;
            PropertySet propertySet;
            Transform transform;
            Motion motion;
            StringBuilder stringBuilder;
            switch (i2) {
                case 1:
                    layout = constraint.layout;
                    layout.baselineToBaseline = lookupID(typedArray, index, layout.baselineToBaseline);
                    break;
                case 2:
                    layout = constraint.layout;
                    layout.bottomMargin = typedArray.getDimensionPixelSize(index, layout.bottomMargin);
                    break;
                case 3:
                    layout = constraint.layout;
                    layout.bottomToBottom = lookupID(typedArray, index, layout.bottomToBottom);
                    break;
                case 4:
                    layout = constraint.layout;
                    layout.bottomToTop = lookupID(typedArray, index, layout.bottomToTop);
                    break;
                case 5:
                    constraint.layout.dimensionRatio = typedArray.getString(index);
                    break;
                case 6:
                    layout = constraint.layout;
                    layout.editorAbsoluteX = typedArray.getDimensionPixelOffset(index, layout.editorAbsoluteX);
                    break;
                case 7:
                    layout = constraint.layout;
                    layout.editorAbsoluteY = typedArray.getDimensionPixelOffset(index, layout.editorAbsoluteY);
                    break;
                case 8:
                    layout = constraint.layout;
                    layout.endMargin = typedArray.getDimensionPixelSize(index, layout.endMargin);
                    break;
                case 9:
                    layout = constraint.layout;
                    layout.endToEnd = lookupID(typedArray, index, layout.endToEnd);
                    break;
                case 10:
                    layout = constraint.layout;
                    layout.endToStart = lookupID(typedArray, index, layout.endToStart);
                    break;
                case 11:
                    layout = constraint.layout;
                    layout.goneBottomMargin = typedArray.getDimensionPixelSize(index, layout.goneBottomMargin);
                    break;
                case 12:
                    layout = constraint.layout;
                    layout.goneEndMargin = typedArray.getDimensionPixelSize(index, layout.goneEndMargin);
                    break;
                case 13:
                    layout = constraint.layout;
                    layout.goneLeftMargin = typedArray.getDimensionPixelSize(index, layout.goneLeftMargin);
                    break;
                case 14:
                    layout = constraint.layout;
                    layout.goneRightMargin = typedArray.getDimensionPixelSize(index, layout.goneRightMargin);
                    break;
                case 15:
                    layout = constraint.layout;
                    layout.goneStartMargin = typedArray.getDimensionPixelSize(index, layout.goneStartMargin);
                    break;
                case 16:
                    layout = constraint.layout;
                    layout.goneTopMargin = typedArray.getDimensionPixelSize(index, layout.goneTopMargin);
                    break;
                case 17:
                    layout = constraint.layout;
                    layout.guideBegin = typedArray.getDimensionPixelOffset(index, layout.guideBegin);
                    break;
                case 18:
                    layout = constraint.layout;
                    layout.guideEnd = typedArray.getDimensionPixelOffset(index, layout.guideEnd);
                    break;
                case 19:
                    layout = constraint.layout;
                    layout.guidePercent = typedArray.getFloat(index, layout.guidePercent);
                    break;
                case 20:
                    layout = constraint.layout;
                    layout.horizontalBias = typedArray.getFloat(index, layout.horizontalBias);
                    break;
                case 21:
                    layout = constraint.layout;
                    layout.mHeight = typedArray.getLayoutDimension(index, layout.mHeight);
                    break;
                case 22:
                    propertySet = constraint.propertySet;
                    propertySet.visibility = typedArray.getInt(index, propertySet.visibility);
                    PropertySet propertySet2 = constraint.propertySet;
                    propertySet2.visibility = VISIBILITY_FLAGS[propertySet2.visibility];
                    break;
                case 23:
                    layout = constraint.layout;
                    layout.mWidth = typedArray.getLayoutDimension(index, layout.mWidth);
                    break;
                case 24:
                    layout = constraint.layout;
                    layout.leftMargin = typedArray.getDimensionPixelSize(index, layout.leftMargin);
                    break;
                case 25:
                    layout = constraint.layout;
                    layout.leftToLeft = lookupID(typedArray, index, layout.leftToLeft);
                    break;
                case 26:
                    layout = constraint.layout;
                    layout.leftToRight = lookupID(typedArray, index, layout.leftToRight);
                    break;
                case 27:
                    layout = constraint.layout;
                    layout.orientation = typedArray.getInt(index, layout.orientation);
                    break;
                case 28:
                    layout = constraint.layout;
                    layout.rightMargin = typedArray.getDimensionPixelSize(index, layout.rightMargin);
                    break;
                case 29:
                    layout = constraint.layout;
                    layout.rightToLeft = lookupID(typedArray, index, layout.rightToLeft);
                    break;
                case 30:
                    layout = constraint.layout;
                    layout.rightToRight = lookupID(typedArray, index, layout.rightToRight);
                    break;
                case 31:
                    layout = constraint.layout;
                    layout.startMargin = typedArray.getDimensionPixelSize(index, layout.startMargin);
                    break;
                case 32:
                    layout = constraint.layout;
                    layout.startToEnd = lookupID(typedArray, index, layout.startToEnd);
                    break;
                case 33:
                    layout = constraint.layout;
                    layout.startToStart = lookupID(typedArray, index, layout.startToStart);
                    break;
                case 34:
                    layout = constraint.layout;
                    layout.topMargin = typedArray.getDimensionPixelSize(index, layout.topMargin);
                    break;
                case 35:
                    layout = constraint.layout;
                    layout.topToBottom = lookupID(typedArray, index, layout.topToBottom);
                    break;
                case 36:
                    layout = constraint.layout;
                    layout.topToTop = lookupID(typedArray, index, layout.topToTop);
                    break;
                case 37:
                    layout = constraint.layout;
                    layout.verticalBias = typedArray.getFloat(index, layout.verticalBias);
                    break;
                case 38:
                    constraint.mViewId = typedArray.getResourceId(index, constraint.mViewId);
                    break;
                case 39:
                    layout = constraint.layout;
                    layout.horizontalWeight = typedArray.getFloat(index, layout.horizontalWeight);
                    break;
                case 40:
                    layout = constraint.layout;
                    layout.verticalWeight = typedArray.getFloat(index, layout.verticalWeight);
                    break;
                case 41:
                    layout = constraint.layout;
                    layout.horizontalChainStyle = typedArray.getInt(index, layout.horizontalChainStyle);
                    break;
                case 42:
                    layout = constraint.layout;
                    layout.verticalChainStyle = typedArray.getInt(index, layout.verticalChainStyle);
                    break;
                case 43:
                    propertySet = constraint.propertySet;
                    propertySet.alpha = typedArray.getFloat(index, propertySet.alpha);
                    break;
                case 44:
                    if (VERSION.SDK_INT < 21) {
                        break;
                    }
                    transform = constraint.transform;
                    transform.applyElevation = true;
                    transform.elevation = typedArray.getDimension(index, transform.elevation);
                    break;
                case 45:
                    transform = constraint.transform;
                    transform.rotationX = typedArray.getFloat(index, transform.rotationX);
                    break;
                case 46:
                    transform = constraint.transform;
                    transform.rotationY = typedArray.getFloat(index, transform.rotationY);
                    break;
                case 47:
                    transform = constraint.transform;
                    transform.scaleX = typedArray.getFloat(index, transform.scaleX);
                    break;
                case 48:
                    transform = constraint.transform;
                    transform.scaleY = typedArray.getFloat(index, transform.scaleY);
                    break;
                case 49:
                    transform = constraint.transform;
                    transform.transformPivotX = typedArray.getFloat(index, transform.transformPivotX);
                    break;
                case 50:
                    transform = constraint.transform;
                    transform.transformPivotY = typedArray.getFloat(index, transform.transformPivotY);
                    break;
                case 51:
                    transform = constraint.transform;
                    transform.translationX = typedArray.getDimension(index, transform.translationX);
                    break;
                case 52:
                    transform = constraint.transform;
                    transform.translationY = typedArray.getDimension(index, transform.translationY);
                    break;
                case 53:
                    if (VERSION.SDK_INT < 21) {
                        break;
                    }
                    transform = constraint.transform;
                    transform.translationZ = typedArray.getDimension(index, transform.translationZ);
                    break;
                case 54:
                    layout = constraint.layout;
                    layout.widthDefault = typedArray.getInt(index, layout.widthDefault);
                    break;
                case 55:
                    layout = constraint.layout;
                    layout.heightDefault = typedArray.getInt(index, layout.heightDefault);
                    break;
                case 56:
                    layout = constraint.layout;
                    layout.widthMax = typedArray.getDimensionPixelSize(index, layout.widthMax);
                    break;
                case 57:
                    layout = constraint.layout;
                    layout.heightMax = typedArray.getDimensionPixelSize(index, layout.heightMax);
                    break;
                case 58:
                    layout = constraint.layout;
                    layout.widthMin = typedArray.getDimensionPixelSize(index, layout.widthMin);
                    break;
                case 59:
                    layout = constraint.layout;
                    layout.heightMin = typedArray.getDimensionPixelSize(index, layout.heightMin);
                    break;
                case 60:
                    transform = constraint.transform;
                    transform.rotation = typedArray.getFloat(index, transform.rotation);
                    break;
                case 61:
                    layout = constraint.layout;
                    layout.circleConstraint = lookupID(typedArray, index, layout.circleConstraint);
                    break;
                case 62:
                    layout = constraint.layout;
                    layout.circleRadius = typedArray.getDimensionPixelSize(index, layout.circleRadius);
                    break;
                case 63:
                    layout = constraint.layout;
                    layout.circleAngle = typedArray.getFloat(index, layout.circleAngle);
                    break;
                case 64:
                    motion = constraint.motion;
                    motion.mAnimateRelativeTo = lookupID(typedArray, index, motion.mAnimateRelativeTo);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type != 3) {
                        constraint.motion.mTransitionEasing = Easing.NAMED_EASING[typedArray.getInteger(index, 0)];
                        break;
                    }
                    constraint.motion.mTransitionEasing = typedArray.getString(index);
                    break;
                case 66:
                    constraint.motion.mDrawPath = typedArray.getInt(index, 0);
                    break;
                case 67:
                    motion = constraint.motion;
                    motion.mPathRotate = typedArray.getFloat(index, motion.mPathRotate);
                    break;
                case 68:
                    propertySet = constraint.propertySet;
                    propertySet.mProgress = typedArray.getFloat(index, propertySet.mProgress);
                    break;
                case 69:
                    constraint.layout.widthPercent = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    constraint.layout.heightPercent = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e(str2, "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    layout = constraint.layout;
                    layout.mBarrierDirection = typedArray.getInt(index, layout.mBarrierDirection);
                    break;
                case 73:
                    layout = constraint.layout;
                    layout.mBarrierMargin = typedArray.getDimensionPixelSize(index, layout.mBarrierMargin);
                    break;
                case 74:
                    constraint.layout.mReferenceIdString = typedArray.getString(index);
                    break;
                case 75:
                    layout = constraint.layout;
                    layout.mBarrierAllowsGoneWidgets = typedArray.getBoolean(index, layout.mBarrierAllowsGoneWidgets);
                    break;
                case 76:
                    motion = constraint.motion;
                    motion.mPathMotionArc = typedArray.getInt(index, motion.mPathMotionArc);
                    break;
                case 77:
                    constraint.layout.mConstraintTag = typedArray.getString(index);
                    break;
                case 78:
                    propertySet = constraint.propertySet;
                    propertySet.mVisibilityMode = typedArray.getInt(index, propertySet.mVisibilityMode);
                    break;
                case 79:
                    motion = constraint.motion;
                    motion.mMotionStagger = typedArray.getFloat(index, motion.mMotionStagger);
                    break;
                case 80:
                    layout = constraint.layout;
                    layout.constrainedWidth = typedArray.getBoolean(index, layout.constrainedWidth);
                    break;
                case 81:
                    layout = constraint.layout;
                    layout.constrainedHeight = typedArray.getBoolean(index, layout.constrainedHeight);
                    break;
                case 82:
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("unused attribute 0x");
                    stringBuilder.append(Integer.toHexString(index));
                    stringBuilder.append(str);
                    stringBuilder.append(mapToConstant.get(index));
                    Log.w(str2, stringBuilder.toString());
                    break;
                default:
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Unknown attribute 0x");
                    stringBuilder.append(Integer.toHexString(index));
                    stringBuilder.append(str);
                    stringBuilder.append(mapToConstant.get(index));
                    Log.w(str2, stringBuilder.toString());
                    break;
            }
        }
    }

    private int[] convertReferenceString(android.view.View r10, java.lang.String r11) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = ",";
        r11 = r11.split(r0);
        r0 = r10.getContext();
        r1 = r11.length;
        r1 = new int[r1];
        r2 = 0;
        r3 = 0;
        r4 = 0;
    L_0x0010:
        r5 = r11.length;
        if (r3 >= r5) goto L_0x0064;
    L_0x0013:
        r5 = r11[r3];
        r5 = r5.trim();
        r6 = androidx.constraintlayout.widget.R.id.class;	 Catch:{ Exception -> 0x0025 }
        r6 = r6.getField(r5);	 Catch:{ Exception -> 0x0025 }
        r7 = 0;	 Catch:{ Exception -> 0x0025 }
        r6 = r6.getInt(r7);	 Catch:{ Exception -> 0x0025 }
        goto L_0x0026;
    L_0x0025:
        r6 = 0;
    L_0x0026:
        if (r6 != 0) goto L_0x0036;
    L_0x0028:
        r6 = r0.getResources();
        r7 = r0.getPackageName();
        r8 = "id";
        r6 = r6.getIdentifier(r5, r8, r7);
    L_0x0036:
        if (r6 != 0) goto L_0x005c;
    L_0x0038:
        r7 = r10.isInEditMode();
        if (r7 == 0) goto L_0x005c;
    L_0x003e:
        r7 = r10.getParent();
        r7 = r7 instanceof androidx.constraintlayout.widget.ConstraintLayout;
        if (r7 == 0) goto L_0x005c;
    L_0x0046:
        r7 = r10.getParent();
        r7 = (androidx.constraintlayout.widget.ConstraintLayout) r7;
        r5 = r7.getDesignInformation(r2, r5);
        if (r5 == 0) goto L_0x005c;
    L_0x0052:
        r7 = r5 instanceof java.lang.Integer;
        if (r7 == 0) goto L_0x005c;
    L_0x0056:
        r5 = (java.lang.Integer) r5;
        r6 = r5.intValue();
    L_0x005c:
        r5 = r4 + 1;
        r1[r4] = r6;
        r3 = r3 + 1;
        r4 = r5;
        goto L_0x0010;
    L_0x0064:
        r10 = r11.length;
        if (r4 == r10) goto L_0x006b;
    L_0x0067:
        r1 = java.util.Arrays.copyOf(r1, r4);
    L_0x006b:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintSet.convertReferenceString(android.view.View, java.lang.String):int[]");
    }

    public Constraint getConstraint(int i) {
        return this.mConstraints.containsKey(Integer.valueOf(i)) ? (Constraint) this.mConstraints.get(Integer.valueOf(i)) : 0;
    }

    public int[] getKnownIds() {
        int i = 0;
        Integer[] numArr = (Integer[]) this.mConstraints.keySet().toArray(new Integer[0]);
        int[] iArr = new int[numArr.length];
        while (i < iArr.length) {
            iArr[i] = numArr[i].intValue();
            i++;
        }
        return iArr;
    }

    public boolean isForceId() {
        return this.mForceId;
    }

    public void setForceId(boolean z) {
        this.mForceId = z;
    }

    public void setValidateOnParse(boolean z) {
        this.mValidate = z;
    }

    public void dump(MotionScene motionScene, int... iArr) {
        Collection keySet = this.mConstraints.keySet();
        int i = 0;
        if (iArr.length != 0) {
            HashSet hashSet = new HashSet();
            for (int valueOf : iArr) {
                hashSet.add(Integer.valueOf(valueOf));
            }
            iArr = hashSet;
        } else {
            iArr = new HashSet(keySet);
        }
        PrintStream printStream = System.out;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(iArr.size());
        stringBuilder.append(" constraints");
        printStream.println(stringBuilder.toString());
        StringBuilder stringBuilder2 = new StringBuilder();
        Integer[] numArr = (Integer[]) iArr.toArray(new Integer[0]);
        int length = numArr.length;
        while (i < length) {
            Object obj = numArr[i];
            Constraint constraint = (Constraint) this.mConstraints.get(obj);
            stringBuilder2.append("<Constraint id=");
            stringBuilder2.append(obj);
            stringBuilder2.append(" \n");
            constraint.layout.dump(motionScene, stringBuilder2);
            stringBuilder2.append("/>\n");
            i++;
        }
        System.out.println(stringBuilder2.toString());
    }
}
