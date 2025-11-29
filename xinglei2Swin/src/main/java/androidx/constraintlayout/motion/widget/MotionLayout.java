package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.TextView;
import androidx.constraintlayout.motion.utils.StopLogic;
import androidx.constraintlayout.motion.widget.MotionScene.Transition;
import androidx.constraintlayout.solver.widgets.Barrier;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.Flow;
import androidx.constraintlayout.solver.widgets.Guideline;
import androidx.constraintlayout.solver.widgets.Helper;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import androidx.constraintlayout.solver.widgets.VirtualLayout;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout.LayoutParams;
import androidx.constraintlayout.widget.ConstraintLayoutStates;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.Constraints;
import androidx.constraintlayout.widget.R;
import androidx.constraintlayout.widget.StateSet;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.NestedScrollingParent3;
import androidx.exifinterface.media.ExifInterface;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class MotionLayout extends ConstraintLayout implements NestedScrollingParent3 {
    private static final boolean DEBUG = false;
    public static final int DEBUG_SHOW_NONE = 0;
    public static final int DEBUG_SHOW_PATH = 2;
    public static final int DEBUG_SHOW_PROGRESS = 1;
    public static boolean IS_IN_EDIT_MODE = false;
    static final int MAX_KEY_FRAMES = 50;
    static final String TAG = "MotionLayout";
    public static final int TOUCH_UP_COMPLETE = 0;
    public static final int TOUCH_UP_COMPLETE_TO_END = 2;
    public static final int TOUCH_UP_COMPLETE_TO_START = 1;
    public static final int TOUCH_UP_DECELERATE = 4;
    public static final int TOUCH_UP_DECELERATE_AND_COMPLETE = 5;
    public static final int TOUCH_UP_STOP = 3;
    public static final int VELOCITY_LAYOUT = 1;
    public static final int VELOCITY_POST_LAYOUT = 0;
    public static final int VELOCITY_STATIC_LAYOUT = 3;
    public static final int VELOCITY_STATIC_POST_LAYOUT = 2;
    boolean firstDown = true;
    private float lastPos;
    private float lastY;
    private long mAnimationStartTime = 0;
    private int mBeginState = -1;
    private RectF mBoundsCheck = new RectF();
    int mCurrentState = -1;
    int mDebugPath = 0;
    private DecelerateInterpolator mDecelerateLogic = new DecelerateInterpolator();
    private DesignTool mDesignTool;
    DevModeDraw mDevModeDraw;
    private int mEndState = -1;
    int mEndWrapHeight;
    int mEndWrapWidth;
    HashMap<View, MotionController> mFrameArrayList = new HashMap();
    private int mFrames = 0;
    int mHeightMeasureMode;
    boolean mInTransition = false;
    boolean mIndirectTransition = false;
    private boolean mInteractionEnabled = true;
    Interpolator mInterpolator;
    boolean mIsAnimating = false;
    private boolean mKeepAnimating = false;
    private KeyCache mKeyCache = new KeyCache();
    private long mLastDrawTime = -1;
    private float mLastFps = 0.0f;
    private int mLastHeightMeasureSpec = 0;
    int mLastLayoutHeight;
    int mLastLayoutWidth;
    float mLastVelocity = 0.0f;
    private int mLastWidthMeasureSpec = 0;
    private TransitionListener mListener;
    private float mListenerPosition = 0.0f;
    private int mListenerState = 0;
    protected boolean mMeasureDuringTransition = false;
    Model mModel = new Model();
    private boolean mNeedsFireTransitionCompleted = false;
    int mOldHeight;
    int mOldWidth;
    private ArrayList<MotionHelper> mOnHideHelpers = null;
    private ArrayList<MotionHelper> mOnShowHelpers = null;
    float mPostInterpolationPosition;
    private View mRegionView = null;
    MotionScene mScene;
    View mScrollTarget;
    float mScrollTargetDT;
    float mScrollTargetDX;
    float mScrollTargetDY;
    long mScrollTargetTime;
    int mStartWrapHeight;
    int mStartWrapWidth;
    private StopLogic mStopLogic = new StopLogic();
    private boolean mTemporalInterpolator = false;
    ArrayList<Integer> mTransitionCompleted = new ArrayList();
    private float mTransitionDuration = 1.0f;
    float mTransitionGoalPosition = 0.0f;
    private boolean mTransitionInstantly;
    float mTransitionLastPosition = 0.0f;
    private long mTransitionLastTime;
    float mTransitionPosition = 0.0f;
    int mWidthMeasureMode;

    class DecelerateInterpolator extends MotionInterpolator {
        float currentP = 0.0f;
        float initalV = 0.0f;
        float maxA;

        DecelerateInterpolator() {
        }

        public void config(float f, float f2, float f3) {
            this.initalV = f;
            this.currentP = f2;
            this.maxA = f3;
        }

        public float getInterpolation(float f) {
            float f2;
            float f3 = this.initalV;
            MotionLayout motionLayout;
            float f4;
            if (f3 > 0.0f) {
                f2 = this.maxA;
                if (f3 / f2 < f) {
                    f = f3 / f2;
                }
                motionLayout = MotionLayout.this;
                f2 = this.initalV;
                f4 = this.maxA;
                motionLayout.mLastVelocity = f2 - (f4 * f);
                f2 = (f2 * f) - (((f4 * f) * f) / 2.0f);
                f = this.currentP;
            } else {
                f2 = -f3;
                f4 = this.maxA;
                if (f2 / f4 < f) {
                    f = (-f3) / f4;
                }
                motionLayout = MotionLayout.this;
                f2 = this.initalV;
                f4 = this.maxA;
                motionLayout.mLastVelocity = (f4 * f) + f2;
                f2 = (f2 * f) + (((f4 * f) * f) / 2.0f);
                f = this.currentP;
            }
            return f2 + f;
        }

        public float getVelocity() {
            return MotionLayout.this.mLastVelocity;
        }
    }

    private class DevModeDraw {
        private static final int DEBUG_PATH_TICKS_PER_MS = 16;
        final int DIAMOND_SIZE = 10;
        final int GRAPH_COLOR = -13391360;
        final int KEYFRAME_COLOR = -2067046;
        final int RED_COLOR = -21965;
        final int SHADOW_COLOR = 1996488704;
        Rect mBounds = new Rect();
        DashPathEffect mDashPathEffect;
        Paint mFillPaint;
        int mKeyFrameCount;
        float[] mKeyFramePoints;
        Paint mPaint = new Paint();
        Paint mPaintGraph;
        Paint mPaintKeyframes;
        Path mPath;
        int[] mPathMode;
        float[] mPoints;
        boolean mPresentationMode = false;
        private float[] mRectangle;
        int mShadowTranslate = 1;
        Paint mTextPaint;

        public DevModeDraw() {
            this.mPaint.setAntiAlias(true);
            this.mPaint.setColor(-21965);
            this.mPaint.setStrokeWidth(2.0f);
            this.mPaint.setStyle(Style.STROKE);
            this.mPaintKeyframes = new Paint();
            this.mPaintKeyframes.setAntiAlias(true);
            this.mPaintKeyframes.setColor(-2067046);
            this.mPaintKeyframes.setStrokeWidth(2.0f);
            this.mPaintKeyframes.setStyle(Style.STROKE);
            this.mPaintGraph = new Paint();
            this.mPaintGraph.setAntiAlias(true);
            this.mPaintGraph.setColor(-13391360);
            this.mPaintGraph.setStrokeWidth(2.0f);
            this.mPaintGraph.setStyle(Style.STROKE);
            this.mTextPaint = new Paint();
            this.mTextPaint.setAntiAlias(true);
            this.mTextPaint.setColor(-13391360);
            this.mTextPaint.setTextSize(MotionLayout.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.mRectangle = new float[8];
            this.mFillPaint = new Paint();
            this.mFillPaint.setAntiAlias(true);
            this.mDashPathEffect = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
            this.mPaintGraph.setPathEffect(this.mDashPathEffect);
            this.mKeyFramePoints = new float[100];
            this.mPathMode = new int[50];
            if (this.mPresentationMode != null) {
                this.mPaint.setStrokeWidth(8.0f);
                this.mFillPaint.setStrokeWidth(8.0f);
                this.mPaintKeyframes.setStrokeWidth(8.0f);
                this.mShadowTranslate = 4;
            }
        }

        public void draw(Canvas canvas, HashMap<View, MotionController> hashMap, int i, int i2) {
            if (hashMap == null) {
                return;
            }
            if (hashMap.size() != 0) {
                canvas.save();
                if (!MotionLayout.this.isInEditMode() && (i2 & 1) == 2) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(MotionLayout.this.getContext().getResources().getResourceName(MotionLayout.this.mEndState));
                    stringBuilder.append(":");
                    stringBuilder.append(MotionLayout.this.getProgress());
                    String stringBuilder2 = stringBuilder.toString();
                    canvas.drawText(stringBuilder2, 10.0f, (float) (MotionLayout.this.getHeight() - 30), this.mTextPaint);
                    canvas.drawText(stringBuilder2, 11.0f, (float) (MotionLayout.this.getHeight() - 29), this.mPaint);
                }
                hashMap = hashMap.values().iterator();
                while (hashMap.hasNext()) {
                    MotionController motionController = (MotionController) hashMap.next();
                    int drawPath = motionController.getDrawPath();
                    if (i2 > 0 && drawPath == 0) {
                        drawPath = 1;
                    }
                    if (drawPath != 0) {
                        this.mKeyFrameCount = motionController.buildKeyFrames(this.mKeyFramePoints, this.mPathMode);
                        if (drawPath >= 1) {
                            int i3 = i / 16;
                            float[] fArr = this.mPoints;
                            if (fArr == null || fArr.length != i3 * 2) {
                                this.mPoints = new float[(i3 * 2)];
                                this.mPath = new Path();
                            }
                            int i4 = this.mShadowTranslate;
                            canvas.translate((float) i4, (float) i4);
                            this.mPaint.setColor(1996488704);
                            this.mFillPaint.setColor(1996488704);
                            this.mPaintKeyframes.setColor(1996488704);
                            this.mPaintGraph.setColor(1996488704);
                            motionController.buildPath(this.mPoints, i3);
                            drawAll(canvas, drawPath, this.mKeyFrameCount, motionController);
                            this.mPaint.setColor(-21965);
                            this.mPaintKeyframes.setColor(-2067046);
                            this.mFillPaint.setColor(-2067046);
                            this.mPaintGraph.setColor(-13391360);
                            i3 = this.mShadowTranslate;
                            canvas.translate((float) (-i3), (float) (-i3));
                            drawAll(canvas, drawPath, this.mKeyFrameCount, motionController);
                            if (drawPath == 5) {
                                drawRectangle(canvas, motionController);
                            }
                        }
                    }
                }
                canvas.restore();
            }
        }

        public void drawAll(Canvas canvas, int i, int i2, MotionController motionController) {
            if (i == 4) {
                drawPathAsConfigured(canvas);
            }
            if (i == 2) {
                drawPathRelative(canvas);
            }
            if (i == 3) {
                drawPathCartesian(canvas);
            }
            drawBasicPath(canvas);
            drawTicks(canvas, i, i2, motionController);
        }

        private void drawBasicPath(Canvas canvas) {
            canvas.drawLines(this.mPoints, this.mPaint);
        }

        private void drawTicks(Canvas canvas, int i, int i2, MotionController motionController) {
            int width;
            int height;
            DevModeDraw devModeDraw = this;
            Canvas canvas2 = canvas;
            int i3 = i;
            MotionController motionController2 = motionController;
            View view = motionController2.mView;
            if (view != null) {
                width = view.getWidth();
                height = motionController2.mView.getHeight();
            } else {
                width = 0;
                height = 0;
            }
            int i4 = 1;
            while (i4 < i2 - 1) {
                if (i3 != 4 || devModeDraw.mPathMode[i4 - 1] != 0) {
                    int i5;
                    float f;
                    float f2;
                    float[] fArr = devModeDraw.mKeyFramePoints;
                    int i6 = i4 * 2;
                    float f3 = fArr[i6];
                    float f4 = fArr[i6 + 1];
                    devModeDraw.mPath.reset();
                    devModeDraw.mPath.moveTo(f3, f4 + 10.0f);
                    devModeDraw.mPath.lineTo(f3 + 10.0f, f4);
                    devModeDraw.mPath.lineTo(f3, f4 - 10.0f);
                    devModeDraw.mPath.lineTo(f3 - 10.0f, f4);
                    devModeDraw.mPath.close();
                    int i7 = i4 - 1;
                    motionController2.getKeyFrame(i7);
                    if (i3 == 4) {
                        int[] iArr = devModeDraw.mPathMode;
                        if (iArr[i7] == 1) {
                            drawPathRelativeTicks(canvas2, f3 - 0.0f, f4 - 0.0f);
                        } else if (iArr[i7] == 2) {
                            drawPathCartesianTicks(canvas2, f3 - 0.0f, f4 - 0.0f);
                        } else if (iArr[i7] == 3) {
                            i5 = 3;
                            f = f4;
                            f2 = f3;
                            drawPathScreenTicks(canvas, f3 - 0.0f, f4 - 0.0f, width, height);
                            canvas2.drawPath(devModeDraw.mPath, devModeDraw.mFillPaint);
                        }
                        f = f4;
                        f2 = f3;
                        i5 = 3;
                        canvas2.drawPath(devModeDraw.mPath, devModeDraw.mFillPaint);
                    } else {
                        f = f4;
                        f2 = f3;
                        i5 = 3;
                    }
                    if (i3 == 2) {
                        drawPathRelativeTicks(canvas2, f2 - 0.0f, f - 0.0f);
                    }
                    if (i3 == i5) {
                        drawPathCartesianTicks(canvas2, f2 - 0.0f, f - 0.0f);
                    }
                    if (i3 == 6) {
                        drawPathScreenTicks(canvas, f2 - 0.0f, f - 0.0f, width, height);
                    }
                    canvas2.drawPath(devModeDraw.mPath, devModeDraw.mFillPaint);
                }
                i4++;
            }
            float[] fArr2 = devModeDraw.mPoints;
            if (fArr2.length > 1) {
                canvas2.drawCircle(fArr2[0], fArr2[1], 8.0f, devModeDraw.mPaintKeyframes);
                fArr2 = devModeDraw.mPoints;
                canvas2.drawCircle(fArr2[fArr2.length - 2], fArr2[fArr2.length - 1], 8.0f, devModeDraw.mPaintKeyframes);
            }
        }

        private void drawTranslation(Canvas canvas, float f, float f2, float f3, float f4) {
            canvas.drawRect(f, f2, f3, f4, this.mPaintGraph);
            canvas.drawLine(f, f2, f3, f4, this.mPaintGraph);
        }

        private void drawPathRelative(Canvas canvas) {
            float[] fArr = this.mPoints;
            canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.mPaintGraph);
        }

        private void drawPathAsConfigured(Canvas canvas) {
            Object obj = null;
            Object obj2 = null;
            for (int i = 0; i < this.mKeyFrameCount; i++) {
                if (this.mPathMode[i] == 1) {
                    obj = 1;
                }
                if (this.mPathMode[i] == 2) {
                    obj2 = 1;
                }
            }
            if (obj != null) {
                drawPathRelative(canvas);
            }
            if (obj2 != null) {
                drawPathCartesian(canvas);
            }
        }

        private void drawPathRelativeTicks(Canvas canvas, float f, float f2) {
            float[] fArr = this.mPoints;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[fArr.length - 2];
            float f6 = fArr[fArr.length - 1];
            float hypot = (float) Math.hypot((double) (f3 - f5), (double) (f4 - f6));
            f5 -= f3;
            f6 -= f4;
            float f7 = (((f - f3) * f5) + ((f2 - f4) * f6)) / (hypot * hypot);
            float f8 = f3 + (f5 * f7);
            float f9 = f4 + (f7 * f6);
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f8, f9);
            f6 = (float) Math.hypot((double) (f8 - f), (double) (f9 - f2));
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("");
            stringBuilder.append(((float) ((int) ((f6 * 100.0f) / hypot))) / 100.0f);
            String stringBuilder2 = stringBuilder.toString();
            getTextBounds(stringBuilder2, this.mTextPaint);
            canvas.drawTextOnPath(stringBuilder2, path, (f6 / 2.0f) - ((float) (this.mBounds.width() / 2)), -20.0f, this.mTextPaint);
            canvas.drawLine(f, f2, f8, f9, this.mPaintGraph);
        }

        void getTextBounds(String str, Paint paint) {
            paint.getTextBounds(str, 0, str.length(), this.mBounds);
        }

        private void drawPathCartesian(Canvas canvas) {
            float[] fArr = this.mPoints;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[fArr.length - 2];
            float f4 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f, f3), Math.max(f2, f4), Math.max(f, f3), Math.max(f2, f4), this.mPaintGraph);
            canvas.drawLine(Math.min(f, f3), Math.min(f2, f4), Math.min(f, f3), Math.max(f2, f4), this.mPaintGraph);
        }

        private void drawPathCartesianTicks(Canvas canvas, float f, float f2) {
            Canvas canvas2 = canvas;
            float[] fArr = this.mPoints;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[fArr.length - 2];
            float f6 = fArr[fArr.length - 1];
            float min = Math.min(f3, f5);
            float max = Math.max(f4, f6);
            float min2 = f - Math.min(f3, f5);
            float max2 = Math.max(f4, f6) - f2;
            StringBuilder stringBuilder = new StringBuilder();
            String str = "";
            stringBuilder.append(str);
            double abs = (double) ((min2 * 100.0f) / Math.abs(f5 - f3));
            Double.isNaN(abs);
            stringBuilder.append(((float) ((int) (abs + 0.5d))) / 100.0f);
            String stringBuilder2 = stringBuilder.toString();
            getTextBounds(stringBuilder2, this.mTextPaint);
            canvas2.drawText(stringBuilder2, ((min2 / 2.0f) - ((float) (this.mBounds.width() / 2))) + min, f2 - 20.0f, this.mTextPaint);
            canvas.drawLine(f, f2, Math.min(f3, f5), f2, this.mPaintGraph);
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(str);
            double abs2 = (double) ((max2 * 100.0f) / Math.abs(f6 - f4));
            Double.isNaN(abs2);
            stringBuilder3.append(((float) ((int) (abs2 + 0.5d))) / 100.0f);
            String stringBuilder4 = stringBuilder3.toString();
            getTextBounds(stringBuilder4, this.mTextPaint);
            canvas2.drawText(stringBuilder4, f + 5.0f, max - ((max2 / 2.0f) - ((float) (this.mBounds.height() / 2))), this.mTextPaint);
            canvas.drawLine(f, f2, f, Math.max(f4, f6), this.mPaintGraph);
        }

        private void drawPathScreenTicks(Canvas canvas, float f, float f2, int i, int i2) {
            Canvas canvas2 = canvas;
            StringBuilder stringBuilder = new StringBuilder();
            String str = "";
            stringBuilder.append(str);
            double width = (double) (((f - ((float) (i / 2))) * 100.0f) / ((float) (MotionLayout.this.getWidth() - i)));
            Double.isNaN(width);
            stringBuilder.append(((float) ((int) (width + 0.5d))) / 100.0f);
            String stringBuilder2 = stringBuilder.toString();
            getTextBounds(stringBuilder2, this.mTextPaint);
            canvas2.drawText(stringBuilder2, ((f / 2.0f) - ((float) (this.mBounds.width() / 2))) + 0.0f, f2 - 20.0f, this.mTextPaint);
            canvas.drawLine(f, f2, Math.min(0.0f, 1.0f), f2, this.mPaintGraph);
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            width = (double) (((f2 - ((float) (i2 / 2))) * 100.0f) / ((float) (MotionLayout.this.getHeight() - i2)));
            Double.isNaN(width);
            stringBuilder.append(((float) ((int) (width + 0.5d))) / 100.0f);
            stringBuilder2 = stringBuilder.toString();
            getTextBounds(stringBuilder2, this.mTextPaint);
            canvas2.drawText(stringBuilder2, f + 5.0f, 0.0f - ((f2 / 2.0f) - ((float) (this.mBounds.height() / 2))), this.mTextPaint);
            canvas.drawLine(f, f2, f, Math.max(0.0f, 1.0f), this.mPaintGraph);
        }

        private void drawRectangle(Canvas canvas, MotionController motionController) {
            this.mPath.reset();
            for (int i = 0; i <= 50; i++) {
                motionController.buildRect(((float) i) / ((float) 50), this.mRectangle, 0);
                Path path = this.mPath;
                float[] fArr = this.mRectangle;
                path.moveTo(fArr[0], fArr[1]);
                path = this.mPath;
                fArr = this.mRectangle;
                path.lineTo(fArr[2], fArr[3]);
                path = this.mPath;
                fArr = this.mRectangle;
                path.lineTo(fArr[4], fArr[5]);
                path = this.mPath;
                fArr = this.mRectangle;
                path.lineTo(fArr[6], fArr[7]);
                this.mPath.close();
            }
            this.mPaint.setColor(1140850688);
            canvas.translate(2.0f, 2.0f);
            canvas.drawPath(this.mPath, this.mPaint);
            canvas.translate(-2.0f, -2.0f);
            this.mPaint.setColor(SupportMenu.CATEGORY_MASK);
            canvas.drawPath(this.mPath, this.mPaint);
        }
    }

    class Model {
        ConstraintSet mEnd = null;
        int mEndId;
        ConstraintWidgetContainer mLayoutEnd = new ConstraintWidgetContainer();
        ConstraintWidgetContainer mLayoutStart = new ConstraintWidgetContainer();
        ConstraintSet mStart = null;
        int mStartId;

        Model() {
        }

        void copy(ConstraintWidgetContainer constraintWidgetContainer, ConstraintWidgetContainer constraintWidgetContainer2) {
            ArrayList children = constraintWidgetContainer.getChildren();
            HashMap hashMap = new HashMap();
            hashMap.put(constraintWidgetContainer, constraintWidgetContainer2);
            constraintWidgetContainer2.getChildren().clear();
            constraintWidgetContainer2.copy(constraintWidgetContainer, hashMap);
            constraintWidgetContainer = children.iterator();
            while (constraintWidgetContainer.hasNext()) {
                ConstraintWidget barrier;
                ConstraintWidget constraintWidget = (ConstraintWidget) constraintWidgetContainer.next();
                if (constraintWidget instanceof Barrier) {
                    barrier = new Barrier();
                } else if (constraintWidget instanceof Guideline) {
                    barrier = new Guideline();
                } else if (constraintWidget instanceof Flow) {
                    barrier = new Flow();
                } else if (constraintWidget instanceof Helper) {
                    barrier = new HelperWidget();
                } else {
                    barrier = new ConstraintWidget();
                }
                constraintWidgetContainer2.add(barrier);
                hashMap.put(constraintWidget, barrier);
            }
            constraintWidgetContainer = children.iterator();
            while (constraintWidgetContainer.hasNext() != null) {
                ConstraintWidget constraintWidget2 = (ConstraintWidget) constraintWidgetContainer.next();
                ((ConstraintWidget) hashMap.get(constraintWidget2)).copy(constraintWidget2, hashMap);
            }
        }

        void initFrom(ConstraintWidgetContainer constraintWidgetContainer, ConstraintSet constraintSet, ConstraintSet constraintSet2) {
            this.mStart = constraintSet;
            this.mEnd = constraintSet2;
            this.mLayoutStart.setMeasurer(MotionLayout.this.mLayoutWidget.getMeasurer());
            this.mLayoutEnd.setMeasurer(MotionLayout.this.mLayoutWidget.getMeasurer());
            this.mLayoutStart.removeAllChildren();
            this.mLayoutEnd.removeAllChildren();
            copy(MotionLayout.this.mLayoutWidget, this.mLayoutStart);
            copy(MotionLayout.this.mLayoutWidget, this.mLayoutEnd);
            if (constraintSet != null) {
                setupConstraintWidget(this.mLayoutStart, constraintSet);
            }
            setupConstraintWidget(this.mLayoutEnd, constraintSet2);
            this.mLayoutStart.setRtl(MotionLayout.this.isRtl());
            this.mLayoutStart.updateHierarchy();
            this.mLayoutEnd.setRtl(MotionLayout.this.isRtl());
            this.mLayoutEnd.updateHierarchy();
            constraintWidgetContainer = MotionLayout.this.getLayoutParams();
            if (constraintWidgetContainer != null) {
                if (constraintWidgetContainer.width == -2) {
                    this.mLayoutStart.setHorizontalDimensionBehaviour(DimensionBehaviour.WRAP_CONTENT);
                    this.mLayoutEnd.setHorizontalDimensionBehaviour(DimensionBehaviour.WRAP_CONTENT);
                }
                if (constraintWidgetContainer.height == -2) {
                    this.mLayoutStart.setVerticalDimensionBehaviour(DimensionBehaviour.WRAP_CONTENT);
                    this.mLayoutEnd.setVerticalDimensionBehaviour(DimensionBehaviour.WRAP_CONTENT);
                }
            }
        }

        private void setupConstraintWidget(ConstraintWidgetContainer constraintWidgetContainer, ConstraintSet constraintSet) {
            SparseArray sparseArray = new SparseArray();
            LayoutParams layoutParams = new Constraints.LayoutParams(-2, -2);
            sparseArray.clear();
            sparseArray.put(0, constraintWidgetContainer);
            sparseArray.put(MotionLayout.this.getId(), constraintWidgetContainer);
            Iterator it = constraintWidgetContainer.getChildren().iterator();
            while (it.hasNext()) {
                ConstraintWidget constraintWidget = (ConstraintWidget) it.next();
                sparseArray.put(((View) constraintWidget.getCompanionWidget()).getId(), constraintWidget);
            }
            Iterator it2 = constraintWidgetContainer.getChildren().iterator();
            while (it2.hasNext()) {
                ConstraintWidget constraintWidget2 = (ConstraintWidget) it2.next();
                View view = (View) constraintWidget2.getCompanionWidget();
                constraintSet.applyToLayoutParams(view.getId(), layoutParams);
                constraintWidget2.setWidth(constraintSet.getWidth(view.getId()));
                constraintWidget2.setHeight(constraintSet.getHeight(view.getId()));
                if (view instanceof ConstraintHelper) {
                    constraintSet.applyToHelper((ConstraintHelper) view, constraintWidget2, layoutParams, sparseArray);
                    if (view instanceof androidx.constraintlayout.widget.Barrier) {
                        ((androidx.constraintlayout.widget.Barrier) view).validateParams();
                    }
                }
                if (VERSION.SDK_INT >= 17) {
                    layoutParams.resolveLayoutDirection(MotionLayout.this.getLayoutDirection());
                } else {
                    layoutParams.resolveLayoutDirection(0);
                }
                MotionLayout.this.applyConstraintsFromLayoutParams(false, view, constraintWidget2, layoutParams, sparseArray);
                if (constraintSet.getVisibilityMode(view.getId()) == 1) {
                    constraintWidget2.setVisibility(view.getVisibility());
                } else {
                    constraintWidget2.setVisibility(constraintSet.getVisibility(view.getId()));
                }
            }
            constraintSet = constraintWidgetContainer.getChildren().iterator();
            while (constraintSet.hasNext()) {
                ConstraintWidget constraintWidget3 = (ConstraintWidget) constraintSet.next();
                if (constraintWidget3 instanceof Helper) {
                    Helper helper = (Helper) constraintWidget3;
                    helper.removeAllIds();
                    ((ConstraintHelper) constraintWidget3.getCompanionWidget()).updatePreLayout(constraintWidgetContainer, helper, sparseArray);
                    if (helper instanceof VirtualLayout) {
                        ((VirtualLayout) helper).captureWidgets();
                    }
                }
            }
        }

        ConstraintWidget getWidget(ConstraintWidgetContainer constraintWidgetContainer, View view) {
            if (constraintWidgetContainer.getCompanionWidget() == view) {
                return constraintWidgetContainer;
            }
            constraintWidgetContainer = constraintWidgetContainer.getChildren();
            int size = constraintWidgetContainer.size();
            for (int i = 0; i < size; i++) {
                ConstraintWidget constraintWidget = (ConstraintWidget) constraintWidgetContainer.get(i);
                if (constraintWidget.getCompanionWidget() == view) {
                    return constraintWidget;
                }
            }
            return null;
        }

        private void debugLayoutParam(String str, LayoutParams layoutParams) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            stringBuilder.append(layoutParams.startToStart != -1 ? "SS" : "__");
            String stringBuilder2 = stringBuilder.toString();
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(stringBuilder2);
            String str2 = "|__";
            stringBuilder3.append(layoutParams.startToEnd != -1 ? "|SE" : str2);
            stringBuilder2 = stringBuilder3.toString();
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append(stringBuilder2);
            stringBuilder3.append(layoutParams.endToStart != -1 ? "|ES" : str2);
            stringBuilder2 = stringBuilder3.toString();
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append(stringBuilder2);
            stringBuilder3.append(layoutParams.endToEnd != -1 ? "|EE" : str2);
            stringBuilder2 = stringBuilder3.toString();
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append(stringBuilder2);
            stringBuilder3.append(layoutParams.leftToLeft != -1 ? "|LL" : str2);
            stringBuilder2 = stringBuilder3.toString();
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append(stringBuilder2);
            stringBuilder3.append(layoutParams.leftToRight != -1 ? "|LR" : str2);
            stringBuilder2 = stringBuilder3.toString();
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append(stringBuilder2);
            stringBuilder3.append(layoutParams.rightToLeft != -1 ? "|RL" : str2);
            stringBuilder2 = stringBuilder3.toString();
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append(stringBuilder2);
            stringBuilder3.append(layoutParams.rightToRight != -1 ? "|RR" : str2);
            stringBuilder2 = stringBuilder3.toString();
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append(stringBuilder2);
            stringBuilder3.append(layoutParams.topToTop != -1 ? "|TT" : str2);
            stringBuilder2 = stringBuilder3.toString();
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append(stringBuilder2);
            stringBuilder3.append(layoutParams.topToBottom != -1 ? "|TB" : str2);
            stringBuilder2 = stringBuilder3.toString();
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append(stringBuilder2);
            stringBuilder3.append(layoutParams.bottomToTop != -1 ? "|BT" : str2);
            stringBuilder2 = stringBuilder3.toString();
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append(stringBuilder2);
            if (layoutParams.bottomToBottom != -1) {
                str2 = "|BB";
            }
            stringBuilder3.append(str2);
            layoutParams = stringBuilder3.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(layoutParams);
            Log.v(MotionLayout.TAG, stringBuilder.toString());
        }

        private void debugWidget(String str, ConstraintWidget constraintWidget) {
            StringBuilder stringBuilder;
            String stringBuilder2;
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            ConstraintAnchor constraintAnchor = constraintWidget.mTop.mTarget;
            String str2 = "B";
            String str3 = ExifInterface.GPS_DIRECTION_TRUE;
            String str4 = "__";
            if (constraintAnchor != null) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str3);
                stringBuilder.append(constraintWidget.mTop.mTarget.mType == Type.TOP ? str3 : str2);
                stringBuilder2 = stringBuilder.toString();
            } else {
                stringBuilder2 = str4;
            }
            stringBuilder3.append(stringBuilder2);
            String stringBuilder4 = stringBuilder3.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(stringBuilder4);
            if (constraintWidget.mBottom.mTarget != null) {
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append(str2);
                if (constraintWidget.mBottom.mTarget.mType == Type.TOP) {
                    str2 = str3;
                }
                stringBuilder3.append(str2);
                stringBuilder4 = stringBuilder3.toString();
            } else {
                stringBuilder4 = str4;
            }
            stringBuilder.append(stringBuilder4);
            stringBuilder4 = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(stringBuilder4);
            str2 = "R";
            str3 = "L";
            if (constraintWidget.mLeft.mTarget != null) {
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append(str3);
                stringBuilder3.append(constraintWidget.mLeft.mTarget.mType == Type.LEFT ? str3 : str2);
                stringBuilder4 = stringBuilder3.toString();
            } else {
                stringBuilder4 = str4;
            }
            stringBuilder.append(stringBuilder4);
            stringBuilder4 = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(stringBuilder4);
            if (constraintWidget.mRight.mTarget != null) {
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append(str2);
                if (constraintWidget.mRight.mTarget.mType == Type.LEFT) {
                    str2 = str3;
                }
                stringBuilder3.append(str2);
                str4 = stringBuilder3.toString();
            }
            stringBuilder.append(str4);
            stringBuilder4 = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(stringBuilder4);
            stringBuilder.append(" ---  ");
            stringBuilder.append(constraintWidget);
            Log.v(MotionLayout.TAG, stringBuilder.toString());
        }

        private void debugLayout(String str, ConstraintWidgetContainer constraintWidgetContainer) {
            View view = (View) constraintWidgetContainer.getCompanionWidget();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            str = ConstantUtils.PLACEHOLDER_STR_ONE;
            stringBuilder.append(str);
            stringBuilder.append(Debug.getName(view));
            String stringBuilder2 = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(stringBuilder2);
            stringBuilder.append("  ========= ");
            stringBuilder.append(constraintWidgetContainer);
            String stringBuilder3 = stringBuilder.toString();
            String str2 = MotionLayout.TAG;
            Log.v(str2, stringBuilder3);
            int size = constraintWidgetContainer.getChildren().size();
            for (int i = 0; i < size; i++) {
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append(stringBuilder2);
                stringBuilder4.append("[");
                stringBuilder4.append(i);
                stringBuilder4.append("] ");
                String stringBuilder5 = stringBuilder4.toString();
                ConstraintWidget constraintWidget = (ConstraintWidget) constraintWidgetContainer.getChildren().get(i);
                StringBuilder stringBuilder6 = new StringBuilder();
                stringBuilder6.append("");
                String str3 = "_";
                stringBuilder6.append(constraintWidget.mTop.mTarget != null ? ExifInterface.GPS_DIRECTION_TRUE : str3);
                String stringBuilder7 = stringBuilder6.toString();
                StringBuilder stringBuilder8 = new StringBuilder();
                stringBuilder8.append(stringBuilder7);
                stringBuilder8.append(constraintWidget.mBottom.mTarget != null ? "B" : str3);
                stringBuilder7 = stringBuilder8.toString();
                stringBuilder8 = new StringBuilder();
                stringBuilder8.append(stringBuilder7);
                stringBuilder8.append(constraintWidget.mLeft.mTarget != null ? "L" : str3);
                stringBuilder7 = stringBuilder8.toString();
                stringBuilder8 = new StringBuilder();
                stringBuilder8.append(stringBuilder7);
                if (constraintWidget.mRight.mTarget != null) {
                    str3 = "R";
                }
                stringBuilder8.append(str3);
                stringBuilder7 = stringBuilder8.toString();
                View view2 = (View) constraintWidget.getCompanionWidget();
                str3 = Debug.getName(view2);
                if (view2 instanceof TextView) {
                    StringBuilder stringBuilder9 = new StringBuilder();
                    stringBuilder9.append(str3);
                    stringBuilder9.append("(");
                    stringBuilder9.append(((TextView) view2).getText());
                    stringBuilder9.append(")");
                    str3 = stringBuilder9.toString();
                }
                stringBuilder8 = new StringBuilder();
                stringBuilder8.append(stringBuilder5);
                stringBuilder8.append(ConstantUtils.PLACEHOLDER_STR_TWO);
                stringBuilder8.append(str3);
                stringBuilder8.append(str);
                stringBuilder8.append(constraintWidget);
                stringBuilder8.append(str);
                stringBuilder8.append(stringBuilder7);
                Log.v(str2, stringBuilder8.toString());
            }
            str = new StringBuilder();
            str.append(stringBuilder2);
            str.append(" done. ");
            Log.v(str2, str.toString());
        }

        public void reEvaluateState() {
            measure(MotionLayout.this.mLastWidthMeasureSpec, MotionLayout.this.mLastHeightMeasureSpec);
            MotionLayout.this.setupMotionViews();
        }

        public void measure(int i, int i2) {
            boolean z;
            int i3;
            boolean z2;
            int mode = MeasureSpec.getMode(i);
            int mode2 = MeasureSpec.getMode(i2);
            ConstraintLayout constraintLayout = MotionLayout.this;
            constraintLayout.mWidthMeasureMode = mode;
            constraintLayout.mHeightMeasureMode = mode2;
            mode = constraintLayout.getOptimizationLevel();
            MotionLayout motionLayout = MotionLayout.this;
            if (motionLayout.mCurrentState == motionLayout.getStartState()) {
                MotionLayout.this.resolveSystem(this.mLayoutEnd, mode, i, i2);
                if (this.mStart != null) {
                    MotionLayout.this.resolveSystem(this.mLayoutStart, mode, i, i2);
                }
            } else {
                if (this.mStart != null) {
                    MotionLayout.this.resolveSystem(this.mLayoutStart, mode, i, i2);
                }
                MotionLayout.this.resolveSystem(this.mLayoutEnd, mode, i, i2);
            }
            MotionLayout.this.mStartWrapWidth = this.mLayoutStart.getWidth();
            MotionLayout.this.mStartWrapHeight = this.mLayoutStart.getHeight();
            MotionLayout.this.mEndWrapWidth = this.mLayoutEnd.getWidth();
            MotionLayout.this.mEndWrapHeight = this.mLayoutEnd.getHeight();
            MotionLayout motionLayout2 = MotionLayout.this;
            boolean z3 = true;
            if (motionLayout2.mStartWrapWidth == motionLayout2.mEndWrapWidth) {
                if (motionLayout2.mStartWrapHeight == motionLayout2.mEndWrapHeight) {
                    z = false;
                    motionLayout2.mMeasureDuringTransition = z;
                    motionLayout2 = MotionLayout.this;
                    mode2 = motionLayout2.mStartWrapWidth;
                    i3 = motionLayout2.mStartWrapHeight;
                    if (motionLayout2.mWidthMeasureMode == Integer.MIN_VALUE) {
                        mode2 = (int) (((float) mode2) + (motionLayout2.mPostInterpolationPosition * ((float) (motionLayout2.mEndWrapWidth - mode2))));
                    }
                    motionLayout2 = MotionLayout.this;
                    if (motionLayout2.mHeightMeasureMode == Integer.MIN_VALUE) {
                        i3 = motionLayout2.mStartWrapHeight;
                        i3 = (int) (((float) i3) + (motionLayout2.mPostInterpolationPosition * ((float) (motionLayout2.mEndWrapHeight - i3))));
                    }
                    if (!this.mLayoutStart.isWidthMeasuredTooSmall()) {
                        if (this.mLayoutEnd.isWidthMeasuredTooSmall()) {
                            z2 = false;
                            if (!this.mLayoutStart.isHeightMeasuredTooSmall()) {
                                if (!this.mLayoutEnd.isHeightMeasuredTooSmall()) {
                                    z3 = false;
                                }
                            }
                            MotionLayout.this.resolveMeasuredDimension(i, i2, mode2, i3, z2, z3);
                        }
                    }
                    z2 = true;
                    if (this.mLayoutStart.isHeightMeasuredTooSmall()) {
                        if (!this.mLayoutEnd.isHeightMeasuredTooSmall()) {
                            z3 = false;
                        }
                    }
                    MotionLayout.this.resolveMeasuredDimension(i, i2, mode2, i3, z2, z3);
                }
            }
            z = true;
            motionLayout2.mMeasureDuringTransition = z;
            motionLayout2 = MotionLayout.this;
            mode2 = motionLayout2.mStartWrapWidth;
            i3 = motionLayout2.mStartWrapHeight;
            if (motionLayout2.mWidthMeasureMode == Integer.MIN_VALUE) {
                mode2 = (int) (((float) mode2) + (motionLayout2.mPostInterpolationPosition * ((float) (motionLayout2.mEndWrapWidth - mode2))));
            }
            motionLayout2 = MotionLayout.this;
            if (motionLayout2.mHeightMeasureMode == Integer.MIN_VALUE) {
                i3 = motionLayout2.mStartWrapHeight;
                i3 = (int) (((float) i3) + (motionLayout2.mPostInterpolationPosition * ((float) (motionLayout2.mEndWrapHeight - i3))));
            }
            if (this.mLayoutStart.isWidthMeasuredTooSmall()) {
                if (this.mLayoutEnd.isWidthMeasuredTooSmall()) {
                    z2 = false;
                    if (this.mLayoutStart.isHeightMeasuredTooSmall()) {
                        if (!this.mLayoutEnd.isHeightMeasuredTooSmall()) {
                            z3 = false;
                        }
                    }
                    MotionLayout.this.resolveMeasuredDimension(i, i2, mode2, i3, z2, z3);
                }
            }
            z2 = true;
            if (this.mLayoutStart.isHeightMeasuredTooSmall()) {
                if (!this.mLayoutEnd.isHeightMeasuredTooSmall()) {
                    z3 = false;
                }
            }
            MotionLayout.this.resolveMeasuredDimension(i, i2, mode2, i3, z2, z3);
        }

        public void build() {
            int childCount = MotionLayout.this.getChildCount();
            MotionLayout.this.mFrameArrayList.clear();
            for (int i = 0; i < childCount; i++) {
                View childAt = MotionLayout.this.getChildAt(i);
                MotionLayout.this.mFrameArrayList.put(childAt, new MotionController(childAt));
            }
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt2 = MotionLayout.this.getChildAt(i2);
                MotionController motionController = (MotionController) MotionLayout.this.mFrameArrayList.get(childAt2);
                if (motionController != null) {
                    ConstraintWidget widget;
                    ConstraintSet constraintSet = this.mStart;
                    String str = ")";
                    String str2 = " (";
                    String str3 = "no widget for  ";
                    String str4 = MotionLayout.TAG;
                    if (constraintSet != null) {
                        widget = getWidget(this.mLayoutStart, childAt2);
                        if (widget != null) {
                            motionController.setStartState(widget, this.mStart);
                        } else {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append(Debug.getLocation());
                            stringBuilder.append(str3);
                            stringBuilder.append(Debug.getName(childAt2));
                            stringBuilder.append(str2);
                            stringBuilder.append(childAt2.getClass().getName());
                            stringBuilder.append(str);
                            Log.e(str4, stringBuilder.toString());
                        }
                    }
                    if (this.mEnd != null) {
                        widget = getWidget(this.mLayoutEnd, childAt2);
                        if (widget != null) {
                            motionController.setEndState(widget, this.mEnd);
                        } else {
                            StringBuilder stringBuilder2 = new StringBuilder();
                            stringBuilder2.append(Debug.getLocation());
                            stringBuilder2.append(str3);
                            stringBuilder2.append(Debug.getName(childAt2));
                            stringBuilder2.append(str2);
                            stringBuilder2.append(childAt2.getClass().getName());
                            stringBuilder2.append(str);
                            Log.e(str4, stringBuilder2.toString());
                        }
                    }
                }
            }
        }

        public void setMeasuredId(int i, int i2) {
            this.mStartId = i;
            this.mEndId = i2;
        }

        public boolean isNotConfiguredWith(int i, int i2) {
            if (i == this.mStartId) {
                if (i2 == this.mEndId) {
                    return false;
                }
            }
            return true;
        }
    }

    protected interface MotionTracker {
        void addMovement(MotionEvent motionEvent);

        void clear();

        void computeCurrentVelocity(int i);

        void computeCurrentVelocity(int i, float f);

        float getXVelocity();

        float getXVelocity(int i);

        float getYVelocity();

        float getYVelocity(int i);

        void recycle();
    }

    private static class MyTracker implements MotionTracker {
        private static MyTracker me = new MyTracker();
        VelocityTracker tracker;

        private MyTracker() {
        }

        public static MyTracker obtain() {
            me.tracker = VelocityTracker.obtain();
            return me;
        }

        public void recycle() {
            this.tracker.recycle();
            this.tracker = null;
        }

        public void clear() {
            this.tracker.clear();
        }

        public void addMovement(MotionEvent motionEvent) {
            VelocityTracker velocityTracker = this.tracker;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }

        public void computeCurrentVelocity(int i) {
            this.tracker.computeCurrentVelocity(i);
        }

        public void computeCurrentVelocity(int i, float f) {
            this.tracker.computeCurrentVelocity(i, f);
        }

        public float getXVelocity() {
            return this.tracker.getXVelocity();
        }

        public float getYVelocity() {
            return this.tracker.getYVelocity();
        }

        public float getXVelocity(int i) {
            return this.tracker.getXVelocity(i);
        }

        public float getYVelocity(int i) {
            return getYVelocity(i);
        }
    }

    public interface TransitionListener {
        void onTransitionChange(MotionLayout motionLayout, int i, int i2, float f);

        void onTransitionCompleted(MotionLayout motionLayout, int i);

        void onTransitionStarted(MotionLayout motionLayout, int i, int i2);

        void onTransitionTrigger(MotionLayout motionLayout, int i, boolean z, float f);
    }

    private static boolean willJump(float f, float f2, float f3) {
        boolean z = true;
        if (f > 0.0f) {
            float f4 = f / f3;
            if (f2 + ((f * f4) - (((f3 * f4) * f4) / 2.0f)) <= 1.0f) {
                z = false;
            }
            return z;
        }
        float f5 = (-f) / f3;
        if (f2 + ((f * f5) + (((f3 * f5) * f5) / 2.0f)) >= 0.0f) {
            z = false;
        }
        return z;
    }

    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    public void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5) {
    }

    public void onNestedScrollAccepted(View view, View view2, int i, int i2) {
    }

    public MotionLayout(Context context) {
        super(context);
        init(null);
    }

    public MotionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(attributeSet);
    }

    public MotionLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(attributeSet);
    }

    protected long getNanoTime() {
        return System.nanoTime();
    }

    protected MotionTracker obtainVelocityTracker() {
        return MyTracker.obtain();
    }

    public void setTransition(int i, int i2) {
        MotionScene motionScene = this.mScene;
        if (motionScene != null) {
            this.mBeginState = i;
            this.mEndState = i2;
            motionScene.setTransition(i, i2);
            this.mModel.initFrom(this.mLayoutWidget, this.mScene.getConstraintSet(i), this.mScene.getConstraintSet(i2));
            rebuildScene();
            this.mTransitionLastPosition = 0;
            transitionToStart();
        }
    }

    public void setTransition(int i) {
        if (this.mScene != null) {
            i = getTransition(i);
            this.mBeginState = i.getStartConstraintSetId();
            this.mEndState = i.getEndConstraintSetId();
            float f = Float.NaN;
            int i2 = this.mCurrentState;
            float f2 = 0.0f;
            if (i2 == this.mBeginState) {
                f = 0.0f;
            } else if (i2 == this.mEndState) {
                f = 1.0f;
            }
            this.mScene.setTransition(i);
            this.mModel.initFrom(this.mLayoutWidget, this.mScene.getConstraintSet(this.mBeginState), this.mScene.getConstraintSet(this.mEndState));
            rebuildScene();
            if (Float.isNaN(f) == 0) {
                f2 = f;
            }
            this.mTransitionLastPosition = f2;
            if (Float.isNaN(f) != 0) {
                i = new StringBuilder();
                i.append(Debug.getLocation());
                i.append(" transitionToStart ");
                Log.v(TAG, i.toString());
                transitionToStart();
                return;
            }
            setProgress(f);
        }
    }

    protected void setTransition(Transition transition) {
        this.mScene.setTransition(transition);
        if (this.mCurrentState == this.mScene.getEndId()) {
            this.mTransitionLastPosition = 1.0f;
            this.mTransitionPosition = 1.0f;
            this.mTransitionGoalPosition = 1.0f;
        } else {
            this.mTransitionLastPosition = 0.0f;
            this.mTransitionPosition = 0.0f;
            this.mTransitionGoalPosition = 0.0f;
        }
        this.mTransitionLastTime = getNanoTime();
        transition = this.mScene.getStartId();
        int endId = this.mScene.getEndId();
        if (transition != this.mBeginState || endId != this.mEndState) {
            this.mBeginState = transition;
            this.mEndState = endId;
            this.mScene.setTransition(this.mBeginState, this.mEndState);
            this.mModel.initFrom(this.mLayoutWidget, this.mScene.getConstraintSet(this.mBeginState), this.mScene.getConstraintSet(this.mEndState));
            this.mModel.setMeasuredId(this.mBeginState, this.mEndState);
            this.mModel.reEvaluateState();
            rebuildScene();
            transition = this.mListener;
            if (transition != null) {
                transition.onTransitionStarted(this, this.mBeginState, this.mEndState);
            }
        }
    }

    public void loadLayoutDescription(int i) {
        if (i != 0) {
            try {
                this.mScene = new MotionScene(getContext(), this, i);
                if (VERSION.SDK_INT < 19 || isAttachedToWindow() != 0) {
                    this.mScene.readFallback(this);
                    this.mModel.initFrom(this.mLayoutWidget, this.mScene.getConstraintSet(this.mBeginState), this.mScene.getConstraintSet(this.mEndState));
                    rebuildScene();
                    this.mScene.setRtl(isRtl());
                    return;
                }
                return;
            } catch (int i2) {
                throw new IllegalArgumentException("unable to parse MotionScene file", i2);
            }
        }
        this.mScene = 0;
    }

    public void setState(int i, int i2, int i3) {
        this.mCurrentState = i;
        this.mBeginState = -1;
        this.mEndState = -1;
        ConstraintLayoutStates constraintLayoutStates = this.mConstraintLayoutSpec;
        if (constraintLayoutStates != null) {
            constraintLayoutStates.updateConstraints(i, (float) i2, (float) i3);
            return;
        }
        i2 = this.mScene;
        if (i2 != 0) {
            i2.getConstraintSet(i).applyTo(this);
        }
    }

    public void setInterpolatedProgress(float f) {
        MotionScene motionScene = this.mScene;
        if (motionScene != null) {
            Interpolator interpolator = motionScene.getInterpolator();
            if (interpolator != null) {
                setProgress(interpolator.getInterpolation(f));
                return;
            }
        }
        setProgress(f);
    }

    public void setProgress(float f, float f2) {
        setProgress(f);
        this.mLastVelocity = f2;
        animateTo(1.0f);
    }

    public void setProgress(float f) {
        if (f <= 0.0f) {
            this.mCurrentState = this.mBeginState;
        } else if (f >= 1.0f) {
            this.mCurrentState = this.mEndState;
        } else {
            this.mCurrentState = -1;
        }
        if (this.mScene != null) {
            this.mTransitionInstantly = true;
            this.mTransitionGoalPosition = f;
            this.mTransitionPosition = f;
            this.mTransitionLastTime = getNanoTime();
            this.mAnimationStartTime = -1;
            this.mInterpolator = 0.0f;
            this.mInTransition = true;
            invalidate();
        }
    }

    private void setupMotionViews() {
        int childCount = getChildCount();
        this.mModel.build();
        boolean z = true;
        this.mInTransition = true;
        int width = getWidth();
        int height = getHeight();
        int gatPathMotionArc = this.mScene.gatPathMotionArc();
        int i = 0;
        if (gatPathMotionArc != -1) {
            for (int i2 = 0; i2 < childCount; i2++) {
                MotionController motionController = (MotionController) this.mFrameArrayList.get(getChildAt(i2));
                if (motionController != null) {
                    motionController.setPathMotionArc(gatPathMotionArc);
                }
            }
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            MotionController motionController2 = (MotionController) this.mFrameArrayList.get(getChildAt(i3));
            if (motionController2 != null) {
                this.mScene.getKeyFrames(motionController2);
                motionController2.setup(width, height, this.mTransitionDuration, getNanoTime());
            }
        }
        float staggered = this.mScene.getStaggered();
        if (staggered != 0.0f) {
            Object obj = ((double) staggered) < 0.0d ? 1 : null;
            staggered = Math.abs(staggered);
            float f = -3.4028235E38f;
            float f2 = Float.MAX_VALUE;
            float f3 = Float.MAX_VALUE;
            float f4 = -3.4028235E38f;
            for (int i4 = 0; i4 < childCount; i4++) {
                MotionController motionController3 = (MotionController) this.mFrameArrayList.get(getChildAt(i4));
                if (!Float.isNaN(motionController3.mMotionStagger)) {
                    break;
                }
                float finalX = motionController3.getFinalX();
                float finalY = motionController3.getFinalY();
                finalY = obj != null ? finalY - finalX : finalY + finalX;
                f3 = Math.min(f3, finalY);
                f4 = Math.max(f4, finalY);
            }
            z = false;
            MotionController motionController4;
            if (z) {
                for (int i5 = 0; i5 < childCount; i5++) {
                    MotionController motionController5 = (MotionController) this.mFrameArrayList.get(getChildAt(i5));
                    if (!Float.isNaN(motionController5.mMotionStagger)) {
                        f2 = Math.min(f2, motionController5.mMotionStagger);
                        f = Math.max(f, motionController5.mMotionStagger);
                    }
                }
                while (i < childCount) {
                    motionController4 = (MotionController) this.mFrameArrayList.get(getChildAt(i));
                    if (!Float.isNaN(motionController4.mMotionStagger)) {
                        motionController4.mStaggerScale = 1.0f / (1.0f - staggered);
                        if (obj != null) {
                            motionController4.mStaggerOffset = staggered - (((f - motionController4.mMotionStagger) / (f - f2)) * staggered);
                        } else {
                            motionController4.mStaggerOffset = staggered - (((motionController4.mMotionStagger - f2) * staggered) / (f - f2));
                        }
                    }
                    i++;
                }
                return;
            }
            while (i < childCount) {
                motionController4 = (MotionController) this.mFrameArrayList.get(getChildAt(i));
                f = motionController4.getFinalX();
                f2 = motionController4.getFinalY();
                f2 = obj != null ? f2 - f : f2 + f;
                motionController4.mStaggerScale = 1.0f / (1.0f - staggered);
                motionController4.mStaggerOffset = staggered - (((f2 - f3) * staggered) / (f4 - f3));
                i++;
            }
        }
    }

    public void touchAnimateTo(int i, float f, float f2) {
        if (this.mScene != null && this.mTransitionLastPosition != f) {
            this.mTemporalInterpolator = true;
            this.mAnimationStartTime = getNanoTime();
            this.mTransitionDuration = ((float) this.mScene.getDuration()) / 1000.0f;
            this.mTransitionGoalPosition = f;
            this.mInTransition = true;
            float f3 = 1.0f;
            if (i == 0 || i == 1 || i == 2) {
                if (i == 1) {
                    f = 0.0f;
                } else if (i == 2) {
                    f = 1.0f;
                }
                this.mStopLogic.config(this.mTransitionLastPosition, f, f2, this.mTransitionDuration, this.mScene.getMaxAcceleration(), this.mScene.getMaxVelocity());
                i = this.mCurrentState;
                if (f != 0.0f) {
                    f3 = 0.0f;
                }
                setProgress(f3);
                this.mCurrentState = i;
                this.mInterpolator = this.mStopLogic;
            } else if (i != 3) {
                if (i == 4) {
                    this.mDecelerateLogic.config(f2, this.mTransitionLastPosition, this.mScene.getMaxAcceleration());
                    this.mInterpolator = this.mDecelerateLogic;
                } else if (i == 5) {
                    if (willJump(f2, this.mTransitionLastPosition, this.mScene.getMaxAcceleration()) != 0) {
                        this.mDecelerateLogic.config(f2, this.mTransitionLastPosition, this.mScene.getMaxAcceleration());
                        this.mInterpolator = this.mDecelerateLogic;
                    } else {
                        this.mStopLogic.config(this.mTransitionLastPosition, f, f2, this.mTransitionDuration, this.mScene.getMaxAcceleration(), this.mScene.getMaxVelocity());
                        this.mLastVelocity = 0.0f;
                        i = this.mCurrentState;
                        if (f != 0.0f) {
                            f3 = 0.0f;
                        }
                        setProgress(f3);
                        this.mCurrentState = i;
                        this.mInterpolator = this.mStopLogic;
                    }
                }
            }
            this.mTransitionInstantly = false;
            this.mAnimationStartTime = getNanoTime();
            invalidate();
        }
    }

    void animateTo(float f) {
        if (this.mScene != null) {
            float f2 = this.mTransitionLastPosition;
            float f3 = this.mTransitionPosition;
            if (f2 != f3 && this.mTransitionInstantly) {
                this.mTransitionLastPosition = f3;
            }
            f2 = this.mTransitionLastPosition;
            if (f2 != f) {
                this.mTemporalInterpolator = false;
                this.mTransitionGoalPosition = f;
                this.mTransitionDuration = ((float) this.mScene.getDuration()) / 1000.0f;
                setProgress(this.mTransitionGoalPosition);
                this.mInterpolator = this.mScene.getInterpolator();
                this.mTransitionInstantly = false;
                this.mAnimationStartTime = getNanoTime();
                this.mInTransition = true;
                this.mTransitionPosition = f2;
                this.mTransitionLastPosition = f2;
                invalidate();
            }
        }
    }

    private void computeCurrentPositions() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            MotionController motionController = (MotionController) this.mFrameArrayList.get(childAt);
            if (motionController != null) {
                motionController.setStartCurrentState(childAt);
            }
        }
    }

    public void transitionToStart() {
        animateTo(0.0f);
    }

    public void transitionToEnd() {
        animateTo(1.0f);
    }

    public void transitionToState(int i) {
        transitionToState(i, -1, -1);
    }

    public void transitionToState(int i, int i2, int i3) {
        MotionScene motionScene = this.mScene;
        if (motionScene != null) {
            StateSet stateSet = motionScene.mStateSet;
            if (stateSet != null) {
                i2 = stateSet.convertToConstraintSet(this.mCurrentState, i, (float) i2, (float) i3);
                if (i2 != -1) {
                    i = i2;
                }
            }
        }
        i2 = this.mCurrentState;
        if (i2 != i) {
            if (this.mBeginState == i) {
                animateTo(0.0f);
            } else if (this.mEndState == i) {
                animateTo(1.0f);
            } else {
                this.mEndState = i;
                if (i2 != -1) {
                    setTransition(i2, i);
                    animateTo(1.0f);
                    this.mTransitionLastPosition = 0.0f;
                    transitionToEnd();
                    return;
                }
                i2 = 0;
                this.mTemporalInterpolator = false;
                this.mTransitionGoalPosition = 1.0f;
                this.mTransitionPosition = 0.0f;
                this.mTransitionLastPosition = 0.0f;
                this.mTransitionLastTime = getNanoTime();
                this.mAnimationStartTime = getNanoTime();
                this.mTransitionInstantly = false;
                this.mInterpolator = null;
                this.mTransitionDuration = ((float) this.mScene.getDuration()) / 1000.0f;
                this.mBeginState = -1;
                this.mScene.setTransition(this.mBeginState, this.mEndState);
                this.mScene.getStartId();
                int childCount = getChildCount();
                this.mFrameArrayList.clear();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = getChildAt(i4);
                    this.mFrameArrayList.put(childAt, new MotionController(childAt));
                }
                this.mInTransition = true;
                this.mModel.initFrom(this.mLayoutWidget, null, this.mScene.getConstraintSet(i));
                rebuildScene();
                this.mModel.build();
                computeCurrentPositions();
                i = getWidth();
                i3 = getHeight();
                for (int i5 = 0; i5 < childCount; i5++) {
                    MotionController motionController = (MotionController) this.mFrameArrayList.get(getChildAt(i5));
                    this.mScene.getKeyFrames(motionController);
                    motionController.setup(i, i3, this.mTransitionDuration, getNanoTime());
                }
                i = this.mScene.getStaggered();
                if (i != 0) {
                    float finalY;
                    float f = Float.MAX_VALUE;
                    float f2 = -3.4028235E38f;
                    for (i3 = 0; i3 < childCount; i3++) {
                        MotionController motionController2 = (MotionController) this.mFrameArrayList.get(getChildAt(i3));
                        finalY = motionController2.getFinalY() + motionController2.getFinalX();
                        f = Math.min(f, finalY);
                        f2 = Math.max(f2, finalY);
                    }
                    while (i2 < childCount) {
                        MotionController motionController3 = (MotionController) this.mFrameArrayList.get(getChildAt(i2));
                        finalY = motionController3.getFinalX();
                        float finalY2 = motionController3.getFinalY();
                        motionController3.mStaggerScale = 1.0f / (1.0f - i);
                        motionController3.mStaggerOffset = i - ((((finalY + finalY2) - f) * i) / (f2 - f));
                        i2++;
                    }
                }
                this.mTransitionPosition = 0.0f;
                this.mTransitionLastPosition = 0.0f;
                this.mInTransition = true;
                invalidate();
            }
        }
    }

    public float getVelocity() {
        Interpolator interpolator = this.mInterpolator;
        if (interpolator == null) {
            return this.mLastVelocity;
        }
        return interpolator instanceof MotionInterpolator ? ((MotionInterpolator) interpolator).getVelocity() : 0.0f;
    }

    public void getViewVelocity(View view, float f, float f2, float[] fArr, int i) {
        float[] fArr2 = fArr;
        int i2 = i;
        float f3 = this.mLastVelocity;
        float f4 = this.mTransitionLastPosition;
        if (this.mInterpolator != null) {
            f4 = Math.signum(r0.mTransitionGoalPosition - f4);
            float interpolation = r0.mInterpolator.getInterpolation(r0.mTransitionLastPosition + 1.0E-5f);
            float interpolation2 = r0.mInterpolator.getInterpolation(r0.mTransitionLastPosition);
            f3 = (f4 * ((interpolation - interpolation2) / 1.0E-5f)) / r0.mTransitionDuration;
            f4 = interpolation2;
        }
        Interpolator interpolator = r0.mInterpolator;
        if (interpolator instanceof MotionInterpolator) {
            f3 = ((MotionInterpolator) interpolator).getVelocity();
        }
        float f5 = f3;
        View view2 = view;
        MotionController motionController = (MotionController) r0.mFrameArrayList.get(view);
        if ((i2 & 1) == 0) {
            motionController.getPostLayoutDvDp(f4, view.getWidth(), view.getHeight(), f, f2, fArr);
        } else {
            interpolation = f;
            interpolation2 = f2;
            motionController.getDpDt(f4, f, f2, fArr);
        }
        if (i2 < 2) {
            fArr2[0] = fArr2[0] * f5;
            fArr2[1] = fArr2[1] * f5;
        }
    }

    public void requestLayout() {
        if (!this.mMeasureDuringTransition && this.mCurrentState == -1) {
            MotionScene motionScene = this.mScene;
            if (motionScene != null) {
                Transition transition = motionScene.mCurrentTransition;
                if (transition != null && transition.getLayoutDuringTransition() == 0) {
                    return;
                }
            }
        }
        super.requestLayout();
    }

    protected void onMeasure(int i, int i2) {
        if (this.mScene == null) {
            super.onMeasure(i, i2);
            return;
        }
        Object obj;
        int startId;
        int endId;
        if (this.mLastWidthMeasureSpec == i) {
            if (this.mLastHeightMeasureSpec == i2) {
                obj = null;
                if (this.mNeedsFireTransitionCompleted) {
                    this.mNeedsFireTransitionCompleted = false;
                    onNewStateAttachHandlers();
                    if (this.mIsAnimating) {
                        processTransitionCompleted();
                    }
                    obj = 1;
                }
                if (this.mDirtyHierarchy) {
                    obj = 1;
                }
                this.mLastWidthMeasureSpec = i;
                this.mLastHeightMeasureSpec = i2;
                startId = this.mScene.getStartId();
                endId = this.mScene.getEndId();
                if ((obj == null || this.mModel.isNotConfiguredWith(startId, endId)) && this.mBeginState != -1) {
                    super.onMeasure(i, i2);
                    this.mModel.initFrom(this.mLayoutWidget, this.mScene.getConstraintSet(startId), this.mScene.getConstraintSet(endId));
                    this.mModel.reEvaluateState();
                    this.mModel.setMeasuredId(startId, endId);
                } else {
                    int width = this.mLayoutWidget.getWidth() + (getPaddingLeft() + getPaddingRight());
                    i2 = this.mLayoutWidget.getHeight() + (getPaddingTop() + getPaddingBottom());
                    if (this.mWidthMeasureMode == Integer.MIN_VALUE) {
                        i = this.mStartWrapWidth;
                        width = (int) (((float) i) + (this.mPostInterpolationPosition * ((float) (this.mEndWrapWidth - i))));
                        requestLayout();
                    }
                    if (this.mHeightMeasureMode == Integer.MIN_VALUE) {
                        i = this.mStartWrapHeight;
                        i2 = (int) (((float) i) + (this.mPostInterpolationPosition * ((float) (this.mEndWrapHeight - i))));
                        requestLayout();
                    }
                    setMeasuredDimension(width, i2);
                }
                evaluateLayout();
            }
        }
        obj = 1;
        if (this.mNeedsFireTransitionCompleted) {
            this.mNeedsFireTransitionCompleted = false;
            onNewStateAttachHandlers();
            if (this.mIsAnimating) {
                processTransitionCompleted();
            }
            obj = 1;
        }
        if (this.mDirtyHierarchy) {
            obj = 1;
        }
        this.mLastWidthMeasureSpec = i;
        this.mLastHeightMeasureSpec = i2;
        startId = this.mScene.getStartId();
        endId = this.mScene.getEndId();
        if (obj == null) {
        }
        super.onMeasure(i, i2);
        this.mModel.initFrom(this.mLayoutWidget, this.mScene.getConstraintSet(startId), this.mScene.getConstraintSet(endId));
        this.mModel.reEvaluateState();
        this.mModel.setMeasuredId(startId, endId);
        evaluateLayout();
    }

    public boolean onStartNestedScroll(View view, View view2, int i, int i2) {
        this.mScrollTarget = view2;
        return true;
    }

    public void onStopNestedScroll(View view, int i) {
        view = this.mScene;
        if (view != null) {
            i = this.mScrollTargetDX;
            float f = this.mScrollTargetDT;
            view.processScrollUp(i / f, this.mScrollTargetDY / f);
        }
    }

    public void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        iArr[0] = iArr[0] + i3;
        iArr[1] = iArr[1] + i4;
    }

    public void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) {
        i3 = this.mScene;
        if (i3 != 0 && i3.mCurrentTransition.isEnabled() != 0) {
            i3 = this.mScene.mCurrentTransition;
            if (i3 != 0 && i3.isEnabled()) {
                TouchResponse touchResponse = i3.getTouchResponse();
                if (touchResponse != null) {
                    int touchRegionId = touchResponse.getTouchRegionId();
                    if (!(touchRegionId == -1 || this.mScrollTarget.getId() == touchRegionId)) {
                        return;
                    }
                }
            }
            MotionScene motionScene = this.mScene;
            if (motionScene != null && motionScene.getMoveWhenScrollAtTop()) {
                float f = this.mTransitionPosition;
                if ((f == 1.0f || f == 0.0f) && view.canScrollVertically(-1) != null) {
                    return;
                }
            }
            if (!(i3.getTouchResponse() == null || (this.mScene.mCurrentTransition.getTouchResponse().getFlags() & 1) == null)) {
                view = this.mScene.getProgressDirection((float) i, (float) i2);
                if ((this.mTransitionLastPosition <= 0.0f && view < null) || (this.mTransitionLastPosition >= 1.0f && view > null)) {
                    if (VERSION.SDK_INT >= 21) {
                        this.mScrollTarget.setNestedScrollingEnabled(false);
                        this.mScrollTarget.post(new Runnable() {
                            public void run() {
                                MotionLayout.this.mScrollTarget.setNestedScrollingEnabled(true);
                            }
                        });
                    }
                    return;
                }
            }
            view = this.mTransitionPosition;
            long nanoTime = getNanoTime();
            float f2 = (float) i;
            this.mScrollTargetDX = f2;
            float f3 = (float) i2;
            this.mScrollTargetDY = f3;
            double d = (double) (nanoTime - this.mScrollTargetTime);
            Double.isNaN(d);
            this.mScrollTargetDT = (float) (d * 1.0E-9d);
            this.mScrollTargetTime = nanoTime;
            this.mScene.processScrollMove(f2, f3);
            if (view != this.mTransitionPosition) {
                iArr[0] = i;
                iArr[1] = i2;
            }
            evaluate(false);
        }
    }

    private void debugPos() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            StringBuilder stringBuilder = new StringBuilder();
            String str = ConstantUtils.PLACEHOLDER_STR_ONE;
            stringBuilder.append(str);
            stringBuilder.append(Debug.getLocation());
            stringBuilder.append(str);
            stringBuilder.append(Debug.getName(this));
            stringBuilder.append(str);
            stringBuilder.append(Debug.getName(getContext(), this.mCurrentState));
            stringBuilder.append(str);
            stringBuilder.append(Debug.getName(childAt));
            stringBuilder.append(childAt.getLeft());
            stringBuilder.append(str);
            stringBuilder.append(childAt.getTop());
            Log.v(TAG, stringBuilder.toString());
        }
    }

    protected void dispatchDraw(Canvas canvas) {
        evaluate(false);
        super.dispatchDraw(canvas);
        if (this.mScene != null) {
            if ((this.mDebugPath & 1) == 1 && !isInEditMode()) {
                String str;
                this.mFrames++;
                long nanoTime = getNanoTime();
                long j = this.mLastDrawTime;
                if (j != -1) {
                    j = nanoTime - j;
                    if (j > 200000000) {
                        this.mLastFps = ((float) ((int) ((((float) this.mFrames) / (((float) j) * 1.0E-9f)) * 100.0f))) / 100.0f;
                        this.mFrames = 0;
                        this.mLastDrawTime = nanoTime;
                    }
                } else {
                    this.mLastDrawTime = nanoTime;
                }
                Paint paint = new Paint();
                paint.setTextSize(42.0f);
                float progress = ((float) ((int) (getProgress() * 1000.0f))) / 10.0f;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.mLastFps);
                stringBuilder.append(" fps ");
                stringBuilder.append(Debug.getState(this, this.mBeginState));
                stringBuilder.append(" -> ");
                String stringBuilder2 = stringBuilder.toString();
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append(stringBuilder2);
                stringBuilder3.append(Debug.getState(this, this.mEndState));
                stringBuilder3.append(" (progress: ");
                stringBuilder3.append(progress);
                stringBuilder3.append(" ) state=");
                int i = this.mCurrentState;
                if (i == -1) {
                    str = "undefined";
                } else {
                    str = Debug.getState(this, i);
                }
                stringBuilder3.append(str);
                str = stringBuilder3.toString();
                paint.setColor(-16777216);
                canvas.drawText(str, 11.0f, (float) (getHeight() - 29), paint);
                paint.setColor(-7864184);
                canvas.drawText(str, 10.0f, (float) (getHeight() - 30), paint);
            }
            if (this.mDebugPath > 1) {
                if (this.mDevModeDraw == null) {
                    this.mDevModeDraw = new DevModeDraw();
                }
                this.mDevModeDraw.draw(canvas, this.mFrameArrayList, this.mScene.getDuration(), this.mDebugPath);
            }
        }
    }

    private void evaluateLayout() {
        float signum = Math.signum(this.mTransitionGoalPosition - this.mTransitionLastPosition);
        long nanoTime = getNanoTime();
        float f = this.mTransitionLastPosition + (!(this.mInterpolator instanceof StopLogic) ? ((((float) (nanoTime - this.mTransitionLastTime)) * signum) * 1.0E-9f) / this.mTransitionDuration : 0.0f);
        if (this.mTransitionInstantly) {
            f = this.mTransitionGoalPosition;
        }
        Object obj;
        if ((signum <= 0.0f || r6 < this.mTransitionGoalPosition) && (signum > 0.0f || r6 > this.mTransitionGoalPosition)) {
            obj = null;
        } else {
            f = this.mTransitionGoalPosition;
            obj = 1;
        }
        Interpolator interpolator = this.mInterpolator;
        if (interpolator != null && r7 == null) {
            if (this.mTemporalInterpolator) {
                f = interpolator.getInterpolation(((float) (nanoTime - this.mAnimationStartTime)) * 1.0E-9f);
            } else {
                f = interpolator.getInterpolation(f);
            }
        }
        if ((signum > 0.0f && r6 >= this.mTransitionGoalPosition) || (signum <= 0.0f && r6 <= this.mTransitionGoalPosition)) {
            f = this.mTransitionGoalPosition;
        }
        this.mPostInterpolationPosition = f;
        int childCount = getChildCount();
        nanoTime = getNanoTime();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            MotionController motionController = (MotionController) this.mFrameArrayList.get(childAt);
            if (motionController != null) {
                motionController.interpolate(childAt, f, nanoTime, this.mKeyCache);
            }
        }
        if (this.mMeasureDuringTransition) {
            requestLayout();
        }
    }

    void evaluate(boolean z) {
        int i;
        float f;
        int i2;
        Object obj;
        float f2 = this.mTransitionLastPosition;
        if (f2 > 0.0f && f2 < 1.0f) {
            r0.mCurrentState = -1;
        }
        int i3 = 0;
        if (!r0.mKeepAnimating) {
            if (r0.mInTransition) {
                if (!z) {
                    if (r0.mTransitionGoalPosition != r0.mTransitionLastPosition) {
                    }
                }
            }
            i = 0;
            f = r0.mTransitionLastPosition;
            if (f < 1.0f) {
                if (r0.mCurrentState != r0.mEndState) {
                    i = 1;
                }
                r0.mCurrentState = r0.mEndState;
            } else if (f <= 0.0f) {
                if (r0.mCurrentState != r0.mBeginState) {
                    i = 1;
                }
                r0.mCurrentState = r0.mBeginState;
            }
            if (r0.mIsAnimating) {
                if (((((double) r0.mTransitionLastPosition) <= 0.0d ? 1 : 0) & (r0.mListenerState == r0.mBeginState ? 1 : 0)) != 0) {
                    i = 1;
                }
                i2 = ((double) r0.mTransitionLastPosition) >= 1.0d ? 1 : 0;
                if (r0.mListenerState == r0.mEndState) {
                    i3 = 1;
                }
                if ((i2 & i3) != 0) {
                    i = 1;
                }
            }
            r0.mNeedsFireTransitionCompleted |= i;
            if (!(VERSION.SDK_INT < 18 || i == 0 || isInLayout())) {
                requestLayout();
            }
            if (i != 0 || r0.mIsAnimating) {
                fireTransitionCompleted();
            }
            r0.mTransitionPosition = r0.mTransitionLastPosition;
        }
        f2 = Math.signum(r0.mTransitionGoalPosition - r0.mTransitionLastPosition);
        long nanoTime = getNanoTime();
        float f3 = r0.mTransitionLastPosition + (!(r0.mInterpolator instanceof MotionInterpolator) ? ((((float) (nanoTime - r0.mTransitionLastTime)) * f2) * 1.0E-9f) / r0.mTransitionDuration : 0.0f);
        if (r0.mTransitionInstantly) {
            f3 = r0.mTransitionGoalPosition;
        }
        if ((f2 <= 0.0f || r13 < r0.mTransitionGoalPosition) && (f2 > 0.0f || r13 > r0.mTransitionGoalPosition)) {
            obj = null;
        } else {
            f3 = r0.mTransitionGoalPosition;
            r0.mInTransition = false;
            obj = 1;
        }
        r0.mTransitionLastPosition = f3;
        r0.mTransitionPosition = f3;
        r0.mTransitionLastTime = nanoTime;
        if (r0.mListener != null) {
            fireTransitionChange();
            r0.mIsAnimating = true;
            if (obj != null && r0.mIsAnimating) {
                fireTransitionCompleted();
            }
        }
        Interpolator interpolator = r0.mInterpolator;
        if (interpolator != null && obj == null) {
            if (r0.mTemporalInterpolator) {
                float interpolation = interpolator.getInterpolation(((float) (nanoTime - r0.mAnimationStartTime)) * 1.0E-9f);
                r0.mTransitionLastPosition = interpolation;
                r0.mTransitionLastTime = nanoTime;
                Interpolator interpolator2 = r0.mInterpolator;
                if (interpolator2 instanceof MotionInterpolator) {
                    float velocity = ((MotionInterpolator) interpolator2).getVelocity();
                    if (Math.abs(velocity) <= 1.0E-4f) {
                        r0.mInTransition = false;
                    }
                    if (velocity > 0.0f && interpolation >= 1.0f) {
                        r0.mTransitionLastPosition = 1.0f;
                        r0.mInTransition = false;
                        interpolation = 1.0f;
                    }
                    if (velocity < 0.0f && r5 <= 0.0f) {
                        r0.mTransitionLastPosition = 0.0f;
                        r0.mInTransition = false;
                        f3 = 0.0f;
                    }
                }
                f3 = interpolation;
            } else {
                f3 = interpolator.getInterpolation(f3);
            }
        }
        if ((f2 > 0.0f && r13 >= r0.mTransitionGoalPosition) || (f2 <= 0.0f && r13 <= r0.mTransitionGoalPosition)) {
            f3 = r0.mTransitionGoalPosition;
            r0.mInTransition = false;
        }
        if (f3 >= 1.0f || f3 <= 0.0f) {
            r0.mInTransition = false;
        }
        i = getChildCount();
        r0.mKeepAnimating = false;
        long nanoTime2 = getNanoTime();
        r0.mPostInterpolationPosition = f3;
        for (int i4 = 0; i4 < i; i4++) {
            View childAt = getChildAt(i4);
            MotionController motionController = (MotionController) r0.mFrameArrayList.get(childAt);
            if (motionController != null) {
                r0.mKeepAnimating = motionController.interpolate(childAt, f3, nanoTime2, r0.mKeyCache) | r0.mKeepAnimating;
            }
        }
        if (r0.mMeasureDuringTransition) {
            requestLayout();
        }
        if (r0.mKeepAnimating) {
            invalidate();
        }
        if (r0.mInTransition) {
            invalidate();
        }
        if (f3 <= 0.0f) {
            i = r0.mBeginState;
            if (i != -1) {
                i = r0.mCurrentState != i ? 1 : 0;
                i2 = r0.mBeginState;
                r0.mCurrentState = i2;
                r0.mScene.getConstraintSet(i2).applyCustomAttributes(r0);
                if (((double) f3) >= 1.0d) {
                    if (r0.mCurrentState != r0.mEndState) {
                        i = 1;
                    }
                    i2 = r0.mEndState;
                    r0.mCurrentState = i2;
                    r0.mScene.getConstraintSet(i2).applyCustomAttributes(r0);
                }
                f = r0.mTransitionLastPosition;
                if (f < 1.0f) {
                    if (r0.mCurrentState != r0.mEndState) {
                        i = 1;
                    }
                    r0.mCurrentState = r0.mEndState;
                } else if (f <= 0.0f) {
                    if (r0.mCurrentState != r0.mBeginState) {
                        i = 1;
                    }
                    r0.mCurrentState = r0.mBeginState;
                }
                if (r0.mIsAnimating) {
                    if (((double) r0.mTransitionLastPosition) <= 0.0d) {
                    }
                    if (r0.mListenerState == r0.mBeginState) {
                    }
                    if (((((double) r0.mTransitionLastPosition) <= 0.0d ? 1 : 0) & (r0.mListenerState == r0.mBeginState ? 1 : 0)) != 0) {
                        i = 1;
                    }
                    if (((double) r0.mTransitionLastPosition) >= 1.0d) {
                    }
                    if (r0.mListenerState == r0.mEndState) {
                        i3 = 1;
                    }
                    if ((i2 & i3) != 0) {
                        i = 1;
                    }
                }
                r0.mNeedsFireTransitionCompleted |= i;
                requestLayout();
                fireTransitionCompleted();
                r0.mTransitionPosition = r0.mTransitionLastPosition;
            }
        }
        i = 0;
        if (((double) f3) >= 1.0d) {
            if (r0.mCurrentState != r0.mEndState) {
                i = 1;
            }
            i2 = r0.mEndState;
            r0.mCurrentState = i2;
            r0.mScene.getConstraintSet(i2).applyCustomAttributes(r0);
        }
        f = r0.mTransitionLastPosition;
        if (f < 1.0f) {
            if (r0.mCurrentState != r0.mEndState) {
                i = 1;
            }
            r0.mCurrentState = r0.mEndState;
        } else if (f <= 0.0f) {
            if (r0.mCurrentState != r0.mBeginState) {
                i = 1;
            }
            r0.mCurrentState = r0.mBeginState;
        }
        if (r0.mIsAnimating) {
            if (((double) r0.mTransitionLastPosition) <= 0.0d) {
            }
            if (r0.mListenerState == r0.mBeginState) {
            }
            if (((((double) r0.mTransitionLastPosition) <= 0.0d ? 1 : 0) & (r0.mListenerState == r0.mBeginState ? 1 : 0)) != 0) {
                i = 1;
            }
            if (((double) r0.mTransitionLastPosition) >= 1.0d) {
            }
            if (r0.mListenerState == r0.mEndState) {
                i3 = 1;
            }
            if ((i2 & i3) != 0) {
                i = 1;
            }
        }
        r0.mNeedsFireTransitionCompleted |= i;
        requestLayout();
        fireTransitionCompleted();
        r0.mTransitionPosition = r0.mTransitionLastPosition;
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.mScene == null) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        boolean z2 = i3 - i;
        boolean z3 = i4 - i2;
        if (!(this.mLastLayoutWidth == z2 && this.mLastLayoutHeight == z3)) {
            rebuildScene();
            evaluate(true);
        }
        this.mLastLayoutWidth = z2;
        this.mLastLayoutHeight = z3;
        this.mOldWidth = z2;
        this.mOldHeight = z3;
    }

    protected void parseLayoutDescription(int i) {
        this.mConstraintLayoutSpec = 0;
    }

    private void init(AttributeSet attributeSet) {
        IS_IN_EDIT_MODE = isInEditMode();
        if (attributeSet != null) {
            attributeSet = getContext().obtainStyledAttributes(attributeSet, R.styleable.MotionLayout);
            int indexCount = attributeSet.getIndexCount();
            boolean z = true;
            for (int i = 0; i < indexCount; i++) {
                int index = attributeSet.getIndex(i);
                if (index == R.styleable.MotionLayout_layoutDescription) {
                    this.mScene = new MotionScene(getContext(), this, attributeSet.getResourceId(index, -1));
                } else if (index == R.styleable.MotionLayout_currentState) {
                    this.mCurrentState = attributeSet.getResourceId(index, -1);
                } else if (index == R.styleable.MotionLayout_motionProgress) {
                    this.mTransitionGoalPosition = attributeSet.getFloat(index, 0.0f);
                    this.mInTransition = true;
                } else if (index == R.styleable.MotionLayout_applyMotionScene) {
                    z = attributeSet.getBoolean(index, z);
                } else if (index == R.styleable.MotionLayout_showPaths) {
                    if (this.mDebugPath == 0) {
                        this.mDebugPath = attributeSet.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == R.styleable.MotionLayout_motionDebug) {
                    this.mDebugPath = attributeSet.getInt(index, 0);
                }
            }
            attributeSet.recycle();
            if (this.mScene == null) {
                Log.e(TAG, "WARNING NO app:layoutDescription tag");
            }
            if (!z) {
                this.mScene = null;
            }
        }
        if (this.mDebugPath != null) {
            checkStructure();
        }
        if (this.mCurrentState == -1) {
            attributeSet = this.mScene;
            if (attributeSet != null) {
                this.mCurrentState = attributeSet.getStartId();
                this.mBeginState = this.mScene.getStartId();
                this.mEndState = this.mScene.getEndId();
            }
        }
    }

    public void setScene(MotionScene motionScene) {
        this.mScene = motionScene;
        this.mScene.setRtl(isRtl());
        rebuildScene();
    }

    private void checkStructure() {
        MotionScene motionScene = this.mScene;
        String str = TAG;
        if (motionScene == null) {
            Log.e(str, "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
            return;
        }
        int startId = motionScene.getStartId();
        MotionScene motionScene2 = this.mScene;
        checkStructure(startId, motionScene2.getConstraintSet(motionScene2.getStartId()));
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        Iterator it = this.mScene.getDefinedTransitions().iterator();
        while (it.hasNext()) {
            Transition transition = (Transition) it.next();
            if (transition == this.mScene.mCurrentTransition) {
                Log.v(str, "CHECK: CURRENT");
            }
            checkStructure(transition);
            int startConstraintSetId = transition.getStartConstraintSetId();
            int endConstraintSetId = transition.getEndConstraintSetId();
            String name = Debug.getName(getContext(), startConstraintSetId);
            String name2 = Debug.getName(getContext(), endConstraintSetId);
            String str2 = "->";
            if (sparseIntArray.get(startConstraintSetId) == endConstraintSetId) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("CHECK: two transitions with the same start and end ");
                stringBuilder.append(name);
                stringBuilder.append(str2);
                stringBuilder.append(name2);
                Log.e(str, stringBuilder.toString());
            }
            if (sparseIntArray2.get(endConstraintSetId) == startConstraintSetId) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("CHECK: you can't have reverse transitions");
                stringBuilder.append(name);
                stringBuilder.append(str2);
                stringBuilder.append(name2);
                Log.e(str, stringBuilder.toString());
            }
            sparseIntArray.put(startConstraintSetId, endConstraintSetId);
            sparseIntArray2.put(endConstraintSetId, startConstraintSetId);
            if (this.mScene.getConstraintSet(startConstraintSetId) == null) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(" no such constraintSetStart ");
                stringBuilder2.append(name);
                Log.e(str, stringBuilder2.toString());
            }
            if (this.mScene.getConstraintSet(endConstraintSetId) == null) {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append(" no such constraintSetEnd ");
                stringBuilder3.append(name);
                Log.e(str, stringBuilder3.toString());
            }
        }
    }

    private void checkStructure(int i, ConstraintSet constraintSet) {
        i = Debug.getName(getContext(), i);
        int childCount = getChildCount();
        int i2 = 0;
        while (true) {
            String str = "CHECK: ";
            String str2 = TAG;
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            int id = childAt.getId();
            if (id == -1) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(i);
                stringBuilder.append(" ALL VIEWS SHOULD HAVE ID's ");
                stringBuilder.append(childAt.getClass().getName());
                stringBuilder.append(" does not!");
                Log.w(str2, stringBuilder.toString());
            }
            if (constraintSet.getConstraint(id) == null) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(i);
                stringBuilder.append(" NO CONSTRAINTS for ");
                stringBuilder.append(Debug.getName(childAt));
                Log.w(str2, stringBuilder.toString());
            }
            i2++;
        }
        int[] knownIds = constraintSet.getKnownIds();
        for (int i3 = 0; i3 < knownIds.length; i3++) {
            i2 = knownIds[i3];
            String name = Debug.getName(getContext(), i2);
            if (findViewById(knownIds[i3]) == null) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(str);
                stringBuilder2.append(i);
                stringBuilder2.append(" NO View matches id ");
                stringBuilder2.append(name);
                Log.w(str2, stringBuilder2.toString());
            }
            String str3 = ") no LAYOUT_HEIGHT";
            String str4 = "(";
            if (constraintSet.getHeight(i2) == -1) {
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(str);
                stringBuilder2.append(i);
                stringBuilder2.append(str4);
                stringBuilder2.append(name);
                stringBuilder2.append(str3);
                Log.w(str2, stringBuilder2.toString());
            }
            if (constraintSet.getWidth(i2) == -1) {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append(str);
                stringBuilder3.append(i);
                stringBuilder3.append(str4);
                stringBuilder3.append(name);
                stringBuilder3.append(str3);
                Log.w(str2, stringBuilder3.toString());
            }
        }
    }

    private void checkStructure(Transition transition) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CHECK: transition = ");
        stringBuilder.append(transition.debugString(getContext()));
        String stringBuilder2 = stringBuilder.toString();
        String str = TAG;
        Log.v(str, stringBuilder2);
        stringBuilder = new StringBuilder();
        stringBuilder.append("CHECK: transition.setDuration = ");
        stringBuilder.append(transition.getDuration());
        Log.v(str, stringBuilder.toString());
        if (transition.getStartConstraintSetId() == transition.getEndConstraintSetId()) {
            Log.e(str, "CHECK: start and end constraint set should not be the same!");
        }
    }

    public void setDebugMode(int i) {
        this.mDebugPath = i;
        invalidate();
    }

    public void getDebugMode(boolean z) {
        this.mDebugPath = z ? true : true;
        invalidate();
    }

    private boolean handlesTouchEvent(float f, float f2, View view, MotionEvent motionEvent) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (handlesTouchEvent(((float) view.getLeft()) + f, ((float) view.getTop()) + f2, viewGroup.getChildAt(i), motionEvent)) {
                    return true;
                }
            }
        }
        this.mBoundsCheck.set(((float) view.getLeft()) + f, ((float) view.getTop()) + f2, f + ((float) view.getRight()), f2 + ((float) view.getBottom()));
        if (motionEvent.getAction() == null) {
            return (this.mBoundsCheck.contains(motionEvent.getX(), motionEvent.getY()) == null || view.onTouchEvent(motionEvent) == null) ? false : true;
        } else {
            if (view.onTouchEvent(motionEvent) != null) {
                return true;
            }
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        MotionScene motionScene = this.mScene;
        if (motionScene != null) {
            if (this.mInteractionEnabled) {
                Transition transition = motionScene.mCurrentTransition;
                if (transition != null && transition.isEnabled()) {
                    TouchResponse touchResponse = transition.getTouchResponse();
                    if (touchResponse != null) {
                        int touchRegionId = touchResponse.getTouchRegionId();
                        if (touchRegionId != -1) {
                            View view = this.mRegionView;
                            if (view == null || view.getId() != touchRegionId) {
                                this.mRegionView = findViewById(touchRegionId);
                            }
                            View view2 = this.mRegionView;
                            if (view2 != null) {
                                this.mBoundsCheck.set((float) view2.getLeft(), (float) this.mRegionView.getTop(), (float) this.mRegionView.getRight(), (float) this.mRegionView.getBottom());
                                if (this.mBoundsCheck.contains(motionEvent.getX(), motionEvent.getY()) && !handlesTouchEvent(0.0f, 0.0f, this.mRegionView, motionEvent)) {
                                    return onTouchEvent(motionEvent);
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        MotionScene motionScene = this.mScene;
        if (motionScene == null || !this.mInteractionEnabled || !motionScene.supportTouch()) {
            return super.onTouchEvent(motionEvent);
        }
        Transition transition = this.mScene.mCurrentTransition;
        if (transition != null && !transition.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        this.mScene.processTouchEvent(motionEvent, getCurrentState(), this);
        return true;
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        MotionScene motionScene = this.mScene;
        if (motionScene != null) {
            int i = this.mCurrentState;
            if (i != -1) {
                ConstraintSet constraintSet = motionScene.getConstraintSet(i);
                this.mScene.readFallback(this);
                if (constraintSet != null) {
                    constraintSet.applyTo(this);
                }
                this.mBeginState = this.mCurrentState;
            }
        }
        onNewStateAttachHandlers();
    }

    public void onRtlPropertiesChanged(int i) {
        i = this.mScene;
        if (i != 0) {
            i.setRtl(isRtl());
        }
    }

    private void onNewStateAttachHandlers() {
        MotionScene motionScene = this.mScene;
        if (motionScene != null && !motionScene.autoTransition(this, this.mCurrentState)) {
            int i = this.mCurrentState;
            if (i != -1) {
                this.mScene.addOnClickListeners(this, i);
            }
            if (this.mScene.supportTouch()) {
                this.mScene.setupTouch();
            }
        }
    }

    public int getCurrentState() {
        return this.mCurrentState;
    }

    public float getProgress() {
        return this.mTransitionLastPosition;
    }

    void getAnchorDpDt(int i, float f, float f2, float f3, float[] fArr) {
        HashMap hashMap = this.mFrameArrayList;
        View viewById = getViewById(i);
        MotionController motionController = (MotionController) hashMap.get(viewById);
        if (motionController != null) {
            motionController.getDpDt(f, f2, f3, fArr);
            i = viewById.getY();
            f2 = ((f - this.lastPos) > 0.0f ? 1 : ((f - this.lastPos) == 0.0f ? 0 : -1));
            this.lastPos = f;
            this.lastY = i;
            return;
        }
        if (viewById == null) {
            f = new StringBuilder();
            f.append("");
            f.append(i);
            i = f.toString();
        } else {
            i = viewById.getContext().getResources().getResourceName(i);
        }
        f = new StringBuilder();
        f.append("WARNING could not find view id ");
        f.append(i);
        Log.w(TAG, f.toString());
    }

    public long getTransitionTimeMs() {
        MotionScene motionScene = this.mScene;
        if (motionScene != null) {
            this.mTransitionDuration = ((float) motionScene.getDuration()) / 1000.0f;
        }
        return (long) (this.mTransitionDuration * 1000.0f);
    }

    public void setTransitionListener(TransitionListener transitionListener) {
        this.mListener = transitionListener;
    }

    public void fireTrigger(int i, boolean z, float f) {
        TransitionListener transitionListener = this.mListener;
        if (transitionListener != null) {
            transitionListener.onTransitionTrigger(this, i, z, f);
        }
    }

    private void fireTransitionChange() {
        TransitionListener transitionListener = this.mListener;
        if (transitionListener != null && this.mListenerPosition != this.mTransitionPosition) {
            if (this.mListenerState != -1) {
                transitionListener.onTransitionStarted(this, this.mBeginState, this.mEndState);
                this.mIsAnimating = true;
            }
            this.mListenerState = -1;
            float f = this.mTransitionPosition;
            this.mListenerPosition = f;
            this.mListener.onTransitionChange(this, this.mBeginState, this.mEndState, f);
            this.mIsAnimating = true;
        }
    }

    protected void fireTransitionCompleted() {
        if (this.mListener != null) {
            int i = -1;
            if (this.mListenerState == -1) {
                this.mListenerState = this.mCurrentState;
                if (!this.mTransitionCompleted.isEmpty()) {
                    ArrayList arrayList = this.mTransitionCompleted;
                    i = ((Integer) arrayList.get(arrayList.size() - 1)).intValue();
                }
                int i2 = this.mCurrentState;
                if (i != i2) {
                    this.mTransitionCompleted.add(Integer.valueOf(i2));
                }
            }
        }
    }

    private void processTransitionCompleted() {
        if (this.mListener != null) {
            this.mIsAnimating = false;
            Iterator it = this.mTransitionCompleted.iterator();
            while (it.hasNext()) {
                this.mListener.onTransitionCompleted(this, ((Integer) it.next()).intValue());
            }
            this.mTransitionCompleted.clear();
        }
    }

    public DesignTool getDesignTool() {
        if (this.mDesignTool == null) {
            this.mDesignTool = new DesignTool(this);
        }
        return this.mDesignTool;
    }

    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (motionHelper.isUsedOnShow()) {
                if (this.mOnShowHelpers == null) {
                    this.mOnShowHelpers = new ArrayList();
                }
                this.mOnShowHelpers.add(motionHelper);
            }
            if (motionHelper.isUseOnHide()) {
                if (this.mOnHideHelpers == null) {
                    this.mOnHideHelpers = new ArrayList();
                }
                this.mOnHideHelpers.add(motionHelper);
            }
        }
    }

    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList arrayList = this.mOnShowHelpers;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        arrayList = this.mOnHideHelpers;
        if (arrayList != null) {
            arrayList.remove(view);
        }
    }

    public void setOnShow(float f) {
        ArrayList arrayList = this.mOnShowHelpers;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((MotionHelper) this.mOnShowHelpers.get(i)).setProgress(f);
            }
        }
    }

    public void setOnHide(float f) {
        ArrayList arrayList = this.mOnHideHelpers;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((MotionHelper) this.mOnHideHelpers.get(i)).setProgress(f);
            }
        }
    }

    public int[] getConstraintSetIds() {
        MotionScene motionScene = this.mScene;
        if (motionScene == null) {
            return null;
        }
        return motionScene.getConstraintSetIds();
    }

    public ConstraintSet getConstraintSet(int i) {
        MotionScene motionScene = this.mScene;
        if (motionScene == null) {
            return 0;
        }
        return motionScene.getConstraintSet(i);
    }

    @Deprecated
    public void rebuildMotion() {
        Log.e(TAG, "This method is deprecated. Please call rebuildScene() instead.");
        rebuildScene();
    }

    public void rebuildScene() {
        this.mModel.reEvaluateState();
        invalidate();
    }

    public void updateState(int i, ConstraintSet constraintSet) {
        MotionScene motionScene = this.mScene;
        if (motionScene != null) {
            motionScene.setConstraintSet(i, constraintSet);
        }
        updateState();
    }

    public void updateState() {
        this.mModel.initFrom(this.mLayoutWidget, this.mScene.getConstraintSet(this.mBeginState), this.mScene.getConstraintSet(this.mEndState));
        rebuildScene();
    }

    public ArrayList<Transition> getDefinedTransitions() {
        MotionScene motionScene = this.mScene;
        if (motionScene == null) {
            return null;
        }
        return motionScene.getDefinedTransitions();
    }

    public int getStartState() {
        return this.mBeginState;
    }

    public int getEndState() {
        return this.mEndState;
    }

    public float getTargetPosition() {
        return this.mTransitionGoalPosition;
    }

    public void setTransitionDuration(int i) {
        MotionScene motionScene = this.mScene;
        if (motionScene == null) {
            Log.e(TAG, "MotionScene not defined");
        } else {
            motionScene.setDuration(i);
        }
    }

    public Transition getTransition(int i) {
        return this.mScene.getTransitionById(i);
    }

    int lookUpConstraintId(String str) {
        MotionScene motionScene = this.mScene;
        if (motionScene == null) {
            return null;
        }
        return motionScene.lookUpConstraintId(str);
    }

    String getConstraintSetNames(int i) {
        MotionScene motionScene = this.mScene;
        if (motionScene == null) {
            return 0;
        }
        return motionScene.lookUpConstraintName(i);
    }

    void disableAutoTransition(boolean z) {
        MotionScene motionScene = this.mScene;
        if (motionScene != null) {
            motionScene.disableAutoTransition(z);
        }
    }

    public void setInteractionEnabled(boolean z) {
        this.mInteractionEnabled = z;
    }

    public boolean isInteractionEnabled() {
        return this.mInteractionEnabled;
    }
}
