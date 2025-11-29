package com.slzhibo.library.ui.view.widget.badgeView;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Align;
import android.graphics.Paint.FontMetrics;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.Path.Direction;
import android.graphics.PointF;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.google.android.material.badge.BadgeDrawable;
import com.slzhibo.library.ui.view.widget.badgeView.Badge.OnDragStateChangedListener;
import com.slzhibo.library.utils.SystemUtils;
import java.util.ArrayList;
import java.util.List;

public class QBadgeView extends View implements Badge {
    protected ViewGroup mActivityRoot;
    protected BadgeAnimator mAnimator;
    protected float mBackgroundBorderWidth;
    protected Paint mBadgeBackgroundBorderPaint;
    protected Paint mBadgeBackgroundPaint;
    protected RectF mBadgeBackgroundRect;
    protected PointF mBadgeCenter;
    protected int mBadgeGravity;
    protected int mBadgeNumber;
    protected float mBadgePadding;
    protected String mBadgeText;
    protected FontMetrics mBadgeTextFontMetrics;
    protected TextPaint mBadgeTextPaint;
    protected RectF mBadgeTextRect;
    protected float mBadgeTextSize;
    protected Bitmap mBitmapClip;
    protected int mColorBackground;
    protected int mColorBackgroundBorder;
    protected int mColorBadgeText;
    protected PointF mControlPoint;
    protected float mDefalutRadius;
    protected PointF mDragCenter;
    protected boolean mDragOutOfRange;
    protected Path mDragPath;
    protected int mDragQuadrant;
    protected OnDragStateChangedListener mDragStateChangedListener;
    protected boolean mDraggable;
    protected boolean mDragging;
    protected Drawable mDrawableBackground;
    protected boolean mDrawableBackgroundClip;
    protected boolean mExact;
    protected float mFinalDragDistance;
    protected float mGravityOffsetX;
    protected float mGravityOffsetY;
    protected int mHeight;
    protected List<PointF> mInnertangentPoints;
    protected PointF mRowBadgeCenter;
    protected boolean mShowShadow;
    protected View mTargetView;
    protected int mWidth;
    private boolean noNumber;

    private class BadgeContainer extends ViewGroup {
        protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
            if (!(getParent() instanceof RelativeLayout)) {
                super.dispatchRestoreInstanceState(sparseArray);
            }
        }

        public BadgeContainer(Context context) {
            super(context);
        }

        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            for (i = 0; i < getChildCount(); i++) {
                i2 = getChildAt(i);
                i2.layout(0, 0, i2.getMeasuredWidth(), i2.getMeasuredHeight());
            }
        }

        protected void onMeasure(int i, int i2) {
            View view = null;
            View view2 = null;
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt instanceof QBadgeView) {
                    view2 = childAt;
                } else {
                    view = childAt;
                }
            }
            if (view == null) {
                super.onMeasure(i, i2);
                return;
            }
            view.measure(i, i2);
            if (view2 != null) {
                view2.measure(MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 1073741824));
            }
            setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    public QBadgeView(Context context) {
        this(context, null);
    }

    private QBadgeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private QBadgeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    private void init() {
        setLayerType(1, null);
        this.mBadgeTextRect = new RectF();
        this.mBadgeBackgroundRect = new RectF();
        this.mDragPath = new Path();
        this.mBadgeCenter = new PointF();
        this.mDragCenter = new PointF();
        this.mRowBadgeCenter = new PointF();
        this.mControlPoint = new PointF();
        this.mInnertangentPoints = new ArrayList();
        this.mBadgeTextPaint = new TextPaint();
        this.mBadgeTextPaint.setAntiAlias(true);
        this.mBadgeTextPaint.setSubpixelText(true);
        this.mBadgeTextPaint.setFakeBoldText(true);
        this.mBadgeTextPaint.setXfermode(new PorterDuffXfermode(Mode.SRC_IN));
        this.mBadgeBackgroundPaint = new Paint();
        this.mBadgeBackgroundPaint.setAntiAlias(true);
        this.mBadgeBackgroundPaint.setStyle(Style.FILL);
        this.mBadgeBackgroundBorderPaint = new Paint();
        this.mBadgeBackgroundBorderPaint.setAntiAlias(true);
        this.mBadgeBackgroundBorderPaint.setStyle(Style.STROKE);
        this.mColorBackground = -1552832;
        this.mColorBadgeText = -1;
        this.mBadgeTextSize = SystemUtils.dp2px(11.0f);
        this.mBadgePadding = SystemUtils.dp2px(5.0f);
        this.mBadgeNumber = 0;
        this.mBadgeGravity = BadgeDrawable.TOP_END;
        this.mGravityOffsetX = SystemUtils.dp2px(1.0f);
        this.mGravityOffsetY = SystemUtils.dp2px(1.0f);
        this.mFinalDragDistance = SystemUtils.dp2px(90.0f);
        this.mShowShadow = true;
        this.mDrawableBackgroundClip = false;
        if (VERSION.SDK_INT >= 21) {
            setTranslationZ(1000.0f);
        }
    }

    public Badge bindTarget(View view) {
        if (view != null) {
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
            ViewParent parent = view.getParent();
            if (parent == null || !(parent instanceof ViewGroup)) {
                throw new IllegalStateException("targetView must have a parent");
            }
            this.mTargetView = view;
            if (parent instanceof BadgeContainer) {
                ((BadgeContainer) parent).addView(this);
            } else {
                ViewGroup viewGroup = (ViewGroup) parent;
                int indexOfChild = viewGroup.indexOfChild(view);
                LayoutParams layoutParams = view.getLayoutParams();
                viewGroup.removeView(view);
                View badgeContainer = new BadgeContainer(getContext());
                if (viewGroup instanceof RelativeLayout) {
                    badgeContainer.setId(view.getId());
                }
                viewGroup.addView(badgeContainer, indexOfChild, layoutParams);
                badgeContainer.addView(view);
                badgeContainer.addView(this);
            }
            return this;
        }
        throw new IllegalStateException("targetView can not be null");
    }

    public View getTargetView() {
        return this.mTargetView;
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mActivityRoot == null) {
            findViewRoot(this.mTargetView);
        }
    }

    private void findViewRoot(View view) {
        this.mActivityRoot = (ViewGroup) view.getRootView();
        if (this.mActivityRoot == null) {
            findActivityRoot(view);
        }
    }

    private void findActivityRoot(View view) {
        if (view.getParent() != null && (view.getParent() instanceof View)) {
            findActivityRoot((View) view.getParent());
        } else if (view instanceof ViewGroup) {
            this.mActivityRoot = (ViewGroup) view;
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked != 6) {
                            }
                        }
                    }
                } else if (this.mDragging) {
                    this.mDragCenter.x = motionEvent.getRawX();
                    this.mDragCenter.y = motionEvent.getRawY();
                    invalidate();
                }
                if (this.mDragging && super.onTouchEvent(motionEvent) == null) {
                    return false;
                }
                return true;
            }
            if (motionEvent.getPointerId(motionEvent.getActionIndex()) == 0 && this.mDragging) {
                this.mDragging = false;
                onPointerUp();
            }
            if (this.mDragging) {
            }
            return true;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (this.mDraggable && motionEvent.getPointerId(motionEvent.getActionIndex()) == 0) {
            RectF rectF = this.mBadgeBackgroundRect;
            if (x > rectF.left && x < rectF.right && y > rectF.top && y < rectF.bottom && this.mBadgeText != null) {
                initRowBadgeCenter();
                this.mDragging = true;
                updataListener(1);
                this.mDefalutRadius = SystemUtils.dp2px(7.0f);
                getParent().requestDisallowInterceptTouchEvent(true);
                screenFromWindow(true);
                this.mDragCenter.x = motionEvent.getRawX();
                this.mDragCenter.y = motionEvent.getRawY();
            }
        }
        if (this.mDragging) {
        }
        return true;
    }

    private void onPointerUp() {
        if (this.mDragOutOfRange) {
            animateHide(this.mDragCenter);
            updataListener(5);
            return;
        }
        reset();
        updataListener(4);
    }

    protected Bitmap createBadgeBitmap() {
        Bitmap createBitmap = Bitmap.createBitmap((int) (this.mBadgeBackgroundRect.width() + SystemUtils.dp2px(2.0f)), (int) (this.mBadgeBackgroundRect.height() + SystemUtils.dp2px(2.0f)), Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawBadge(canvas, new PointF(((float) canvas.getWidth()) / 2.0f, ((float) canvas.getHeight()) / 2.0f), getBadgeCircleRadius());
        return createBitmap;
    }

    protected void screenFromWindow(boolean z) {
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        if (z) {
            this.mActivityRoot.addView(this, new FrameLayout.LayoutParams(-1, -1));
        } else {
            bindTarget(this.mTargetView);
        }
    }

    private void showShadowImpl(boolean z) {
        float dp2px;
        int dp2px2 = (int) SystemUtils.dp2px(1.0f);
        int dp2px3 = (int) SystemUtils.dp2px(1.5f);
        int i = this.mDragQuadrant;
        if (i == 1) {
            dp2px2 = (int) SystemUtils.dp2px(1.0f);
            dp2px = SystemUtils.dp2px(-1.5f);
        } else if (i == 2) {
            dp2px2 = (int) SystemUtils.dp2px(-1.0f);
            dp2px = SystemUtils.dp2px(-1.5f);
        } else if (i == 3) {
            dp2px2 = (int) SystemUtils.dp2px(-1.0f);
            dp2px = SystemUtils.dp2px(1.5f);
        } else if (i != 4) {
            this.mBadgeBackgroundPaint.setShadowLayer(z ? SystemUtils.dp2px(true) : false, (float) dp2px2, (float) dp2px3, 855638016);
        } else {
            dp2px2 = (int) SystemUtils.dp2px(1.0f);
            dp2px = SystemUtils.dp2px(1.5f);
        }
        dp2px3 = (int) dp2px;
        if (z) {
        }
        this.mBadgeBackgroundPaint.setShadowLayer(z ? SystemUtils.dp2px(true) : false, (float) dp2px2, (float) dp2px3, 855638016);
    }

    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mWidth = i;
        this.mHeight = i2;
    }

    protected void onDraw(Canvas canvas) {
        ValueAnimator valueAnimator = this.mAnimator;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            if (this.mBadgeText != null) {
                initPaints();
                float badgeCircleRadius = getBadgeCircleRadius();
                float pointDistance = this.mDefalutRadius * (1.0f - (MathUtil.getPointDistance(this.mRowBadgeCenter, this.mDragCenter) / this.mFinalDragDistance));
                if (this.mDraggable && this.mDragging) {
                    this.mDragQuadrant = MathUtil.getQuadrant(this.mDragCenter, this.mRowBadgeCenter);
                    showShadowImpl(this.mShowShadow);
                    boolean z = pointDistance < SystemUtils.dp2px(1.5f);
                    this.mDragOutOfRange = z;
                    if (z) {
                        updataListener(3);
                        drawBadge(canvas, this.mDragCenter, badgeCircleRadius);
                    } else {
                        updataListener(2);
                        drawDragging(canvas, pointDistance, badgeCircleRadius);
                        drawBadge(canvas, this.mDragCenter, badgeCircleRadius);
                    }
                } else {
                    findBadgeCenter();
                    drawBadge(canvas, this.mBadgeCenter, badgeCircleRadius);
                }
            }
            return;
        }
        this.mAnimator.draw(canvas);
    }

    private void initPaints() {
        showShadowImpl(this.mShowShadow);
        this.mBadgeBackgroundPaint.setColor(this.mColorBackground);
        this.mBadgeBackgroundBorderPaint.setColor(this.mColorBackgroundBorder);
        this.mBadgeBackgroundBorderPaint.setStrokeWidth(this.mBackgroundBorderWidth);
        this.mBadgeTextPaint.setColor(this.mColorBadgeText);
        this.mBadgeTextPaint.setTextAlign(Align.CENTER);
    }

    private void drawDragging(Canvas canvas, float f, float f2) {
        Direction direction;
        PointF pointF;
        PointF pointF2 = this.mDragCenter;
        float f3 = pointF2.y;
        PointF pointF3 = this.mRowBadgeCenter;
        f3 -= pointF3.y;
        float f4 = pointF2.x - pointF3.x;
        this.mInnertangentPoints.clear();
        if (f4 != 0.0f) {
            double d = (double) (f3 / f4);
            Double.isNaN(d);
            double d2 = -1.0d / d;
            MathUtil.getInnertangentPoints(this.mDragCenter, f2, Double.valueOf(d2), this.mInnertangentPoints);
            MathUtil.getInnertangentPoints(this.mRowBadgeCenter, f, Double.valueOf(d2), this.mInnertangentPoints);
        } else {
            MathUtil.getInnertangentPoints(this.mDragCenter, f2, Double.valueOf(0.0d), this.mInnertangentPoints);
            MathUtil.getInnertangentPoints(this.mRowBadgeCenter, f, Double.valueOf(0.0d), this.mInnertangentPoints);
        }
        this.mDragPath.reset();
        f2 = this.mDragPath;
        pointF2 = this.mRowBadgeCenter;
        f3 = pointF2.x;
        f4 = pointF2.y;
        int i = this.mDragQuadrant;
        if (i != 1) {
            if (i != 2) {
                direction = Direction.CW;
                f2.addCircle(f3, f4, f, direction);
                f2 = this.mControlPoint;
                pointF2 = this.mRowBadgeCenter;
                f3 = pointF2.x;
                pointF = this.mDragCenter;
                f2.x = (f3 + pointF.x) / 2.0f;
                f2.y = (pointF2.y + pointF.y) / 2.0f;
                this.mDragPath.moveTo(((PointF) this.mInnertangentPoints.get(2)).x, ((PointF) this.mInnertangentPoints.get(2)).y);
                f2 = this.mDragPath;
                pointF2 = this.mControlPoint;
                f2.quadTo(pointF2.x, pointF2.y, ((PointF) this.mInnertangentPoints.get(0)).x, ((PointF) this.mInnertangentPoints.get(0)).y);
                this.mDragPath.lineTo(((PointF) this.mInnertangentPoints.get(1)).x, ((PointF) this.mInnertangentPoints.get(1)).y);
                f2 = this.mDragPath;
                pointF2 = this.mControlPoint;
                f2.quadTo(pointF2.x, pointF2.y, ((PointF) this.mInnertangentPoints.get(3)).x, ((PointF) this.mInnertangentPoints.get(3)).y);
                this.mDragPath.lineTo(((PointF) this.mInnertangentPoints.get(2)).x, ((PointF) this.mInnertangentPoints.get(2)).y);
                this.mDragPath.close();
                canvas.drawPath(this.mDragPath, this.mBadgeBackgroundPaint);
                if (this.mColorBackgroundBorder != null && this.mBackgroundBorderWidth > 0.0f) {
                    double atan;
                    float radianToAngle;
                    Path path;
                    float f5;
                    PointF pointF4;
                    float f6;
                    this.mDragPath.reset();
                    this.mDragPath.moveTo(((PointF) this.mInnertangentPoints.get(2)).x, ((PointF) this.mInnertangentPoints.get(2)).y);
                    f2 = this.mDragPath;
                    pointF2 = this.mControlPoint;
                    f2.quadTo(pointF2.x, pointF2.y, ((PointF) this.mInnertangentPoints.get(0)).x, ((PointF) this.mInnertangentPoints.get(0)).y);
                    this.mDragPath.moveTo(((PointF) this.mInnertangentPoints.get(1)).x, ((PointF) this.mInnertangentPoints.get(1)).y);
                    f2 = this.mDragPath;
                    pointF2 = this.mControlPoint;
                    f2.quadTo(pointF2.x, pointF2.y, ((PointF) this.mInnertangentPoints.get(3)).x, ((PointF) this.mInnertangentPoints.get(3)).y);
                    f2 = this.mDragQuadrant;
                    if (f2 != Float.MIN_VALUE) {
                        if (f2 != 2.8E-45f) {
                            f2 = ((PointF) this.mInnertangentPoints.get(3)).x;
                            pointF2 = this.mRowBadgeCenter;
                            f2 -= pointF2.x;
                            f4 = pointF2.y;
                            f3 = ((PointF) this.mInnertangentPoints.get(3)).y;
                            atan = Math.atan((double) ((f4 - f3) / f2));
                            f2 = this.mDragQuadrant;
                            radianToAngle = 360.0f - ((float) MathUtil.radianToAngle(MathUtil.getTanRadian(atan, f2 + -1 != 0 ? 5.6E-45f : f2 - Float.MIN_VALUE)));
                            if (VERSION.SDK_INT < 21) {
                                path = this.mDragPath;
                                f2 = this.mRowBadgeCenter;
                                f4 = f2.x;
                                f5 = f4 - f;
                                f2 = f2.y;
                                path.addArc(f5, f2 - f, f4 + f, f2 + f, radianToAngle, 180.0f);
                            } else {
                                f2 = this.mDragPath;
                                pointF4 = this.mRowBadgeCenter;
                                f6 = pointF4.x;
                                f5 = f6 - f;
                                f3 = pointF4.y;
                                f2.addArc(new RectF(f5, f3 - f, f6 + f, f3 + f), radianToAngle, 180.0f);
                            }
                            canvas.drawPath(this.mDragPath, this.mBadgeBackgroundBorderPaint);
                            return;
                        }
                    }
                    f2 = ((PointF) this.mInnertangentPoints.get(2)).x;
                    pointF2 = this.mRowBadgeCenter;
                    f2 -= pointF2.x;
                    f4 = pointF2.y;
                    f3 = ((PointF) this.mInnertangentPoints.get(2)).y;
                    atan = Math.atan((double) ((f4 - f3) / f2));
                    f2 = this.mDragQuadrant;
                    if (f2 + -1 != 0) {
                    }
                    radianToAngle = 360.0f - ((float) MathUtil.radianToAngle(MathUtil.getTanRadian(atan, f2 + -1 != 0 ? 5.6E-45f : f2 - Float.MIN_VALUE)));
                    if (VERSION.SDK_INT < 21) {
                        f2 = this.mDragPath;
                        pointF4 = this.mRowBadgeCenter;
                        f6 = pointF4.x;
                        f5 = f6 - f;
                        f3 = pointF4.y;
                        f2.addArc(new RectF(f5, f3 - f, f6 + f, f3 + f), radianToAngle, 180.0f);
                    } else {
                        path = this.mDragPath;
                        f2 = this.mRowBadgeCenter;
                        f4 = f2.x;
                        f5 = f4 - f;
                        f2 = f2.y;
                        path.addArc(f5, f2 - f, f4 + f, f2 + f, radianToAngle, 180.0f);
                    }
                    canvas.drawPath(this.mDragPath, this.mBadgeBackgroundBorderPaint);
                    return;
                }
            }
        }
        direction = Direction.CCW;
        f2.addCircle(f3, f4, f, direction);
        f2 = this.mControlPoint;
        pointF2 = this.mRowBadgeCenter;
        f3 = pointF2.x;
        pointF = this.mDragCenter;
        f2.x = (f3 + pointF.x) / 2.0f;
        f2.y = (pointF2.y + pointF.y) / 2.0f;
        this.mDragPath.moveTo(((PointF) this.mInnertangentPoints.get(2)).x, ((PointF) this.mInnertangentPoints.get(2)).y);
        f2 = this.mDragPath;
        pointF2 = this.mControlPoint;
        f2.quadTo(pointF2.x, pointF2.y, ((PointF) this.mInnertangentPoints.get(0)).x, ((PointF) this.mInnertangentPoints.get(0)).y);
        this.mDragPath.lineTo(((PointF) this.mInnertangentPoints.get(1)).x, ((PointF) this.mInnertangentPoints.get(1)).y);
        f2 = this.mDragPath;
        pointF2 = this.mControlPoint;
        f2.quadTo(pointF2.x, pointF2.y, ((PointF) this.mInnertangentPoints.get(3)).x, ((PointF) this.mInnertangentPoints.get(3)).y);
        this.mDragPath.lineTo(((PointF) this.mInnertangentPoints.get(2)).x, ((PointF) this.mInnertangentPoints.get(2)).y);
        this.mDragPath.close();
        canvas.drawPath(this.mDragPath, this.mBadgeBackgroundPaint);
        if (this.mColorBackgroundBorder != null) {
        }
    }

    private void drawBadge(Canvas canvas, PointF pointF, float f) {
        if (pointF.x != -1000.0f || pointF.y != -1000.0f) {
            RectF rectF;
            float f2;
            FontMetrics fontMetrics;
            if (this.noNumber) {
                f /= 2.0f;
            }
            if (!this.mBadgeText.isEmpty()) {
                if (this.mBadgeText.length() != 1) {
                    this.mBadgeBackgroundRect.left = pointF.x - ((this.mBadgeTextRect.width() / 2.0f) + this.mBadgePadding);
                    this.mBadgeBackgroundRect.top = pointF.y - ((this.mBadgeTextRect.height() / 2.0f) + (this.mBadgePadding * 0.5f));
                    this.mBadgeBackgroundRect.right = pointF.x + ((this.mBadgeTextRect.width() / 2.0f) + this.mBadgePadding);
                    this.mBadgeBackgroundRect.bottom = pointF.y + ((this.mBadgeTextRect.height() / 2.0f) + (this.mBadgePadding * 0.5f));
                    f = this.mBadgeBackgroundRect.height() / 2.0f;
                    if (this.mDrawableBackground != null) {
                        drawBadgeBackground(canvas);
                    } else {
                        canvas.drawRoundRect(this.mBadgeBackgroundRect, f, f, this.mBadgeBackgroundPaint);
                        if (this.mColorBackgroundBorder != 0 && this.mBackgroundBorderWidth > 0.0f) {
                            canvas.drawRoundRect(this.mBadgeBackgroundRect, f, f, this.mBadgeBackgroundBorderPaint);
                        }
                    }
                    if (this.mBadgeText.isEmpty() == null && this.mBadgeNumber > null) {
                        f = this.mBadgeText;
                        pointF = pointF.x;
                        rectF = this.mBadgeBackgroundRect;
                        f2 = rectF.bottom + rectF.top;
                        fontMetrics = this.mBadgeTextFontMetrics;
                        canvas.drawText(f, pointF, ((f2 - fontMetrics.bottom) - fontMetrics.top) / 2.0f, this.mBadgeTextPaint);
                    }
                }
            }
            rectF = this.mBadgeBackgroundRect;
            float f3 = pointF.x;
            float f4 = (float) ((int) f);
            rectF.left = f3 - f4;
            float f5 = pointF.y;
            rectF.top = f5 - f4;
            rectF.right = f3 + f4;
            rectF.bottom = f4 + f5;
            if (this.mDrawableBackground != null) {
                drawBadgeBackground(canvas);
            } else {
                canvas.drawCircle(f3, f5, f, this.mBadgeBackgroundPaint);
                if (this.mColorBackgroundBorder != 0 && this.mBackgroundBorderWidth > 0.0f) {
                    canvas.drawCircle(pointF.x, pointF.y, f, this.mBadgeBackgroundBorderPaint);
                }
            }
            f = this.mBadgeText;
            pointF = pointF.x;
            rectF = this.mBadgeBackgroundRect;
            f2 = rectF.bottom + rectF.top;
            fontMetrics = this.mBadgeTextFontMetrics;
            canvas.drawText(f, pointF, ((f2 - fontMetrics.bottom) - fontMetrics.top) / 2.0f, this.mBadgeTextPaint);
        }
    }

    private void drawBadgeBackground(Canvas canvas) {
        this.mBadgeBackgroundPaint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        RectF rectF = this.mBadgeBackgroundRect;
        int i = (int) rectF.left;
        int i2 = (int) rectF.top;
        int i3 = (int) rectF.right;
        int i4 = (int) rectF.bottom;
        if (this.mDrawableBackgroundClip) {
            i3 = i + this.mBitmapClip.getWidth();
            i4 = this.mBitmapClip.getHeight() + i2;
            canvas.saveLayer((float) i, (float) i2, (float) i3, (float) i4, null, 31);
        }
        this.mDrawableBackground.setBounds(i, i2, i3, i4);
        this.mDrawableBackground.draw(canvas);
        if (this.mDrawableBackgroundClip) {
            this.mBadgeBackgroundPaint.setXfermode(new PorterDuffXfermode(Mode.DST_IN));
            canvas.drawBitmap(this.mBitmapClip, (float) i, (float) i2, this.mBadgeBackgroundPaint);
            canvas.restore();
            this.mBadgeBackgroundPaint.setXfermode(null);
            if (!this.mBadgeText.isEmpty()) {
                if (this.mBadgeText.length() != 1) {
                    rectF = this.mBadgeBackgroundRect;
                    canvas.drawRoundRect(rectF, rectF.height() / 2.0f, this.mBadgeBackgroundRect.height() / 2.0f, this.mBadgeBackgroundBorderPaint);
                    return;
                }
            }
            canvas.drawCircle(this.mBadgeBackgroundRect.centerX(), this.mBadgeBackgroundRect.centerY(), this.mBadgeBackgroundRect.width() / 2.0f, this.mBadgeBackgroundBorderPaint);
            return;
        }
        canvas.drawRect(this.mBadgeBackgroundRect, this.mBadgeBackgroundBorderPaint);
    }

    private void createClipLayer() {
        if (this.mBadgeText != null && this.mDrawableBackgroundClip) {
            Bitmap bitmap = this.mBitmapClip;
            if (!(bitmap == null || bitmap.isRecycled())) {
                this.mBitmapClip.recycle();
            }
            float badgeCircleRadius = getBadgeCircleRadius();
            if (!this.mBadgeText.isEmpty()) {
                if (this.mBadgeText.length() != 1) {
                    this.mBitmapClip = Bitmap.createBitmap((int) (this.mBadgeTextRect.width() + (this.mBadgePadding * 2.0f)), (int) (this.mBadgeTextRect.height() + this.mBadgePadding), Config.ARGB_4444);
                    Canvas canvas = new Canvas(this.mBitmapClip);
                    if (VERSION.SDK_INT >= 21) {
                        canvas.drawRoundRect(0.0f, 0.0f, (float) canvas.getWidth(), (float) canvas.getHeight(), ((float) canvas.getHeight()) / 2.0f, ((float) canvas.getHeight()) / 2.0f, this.mBadgeBackgroundPaint);
                    } else {
                        canvas.drawRoundRect(new RectF(0.0f, 0.0f, (float) canvas.getWidth(), (float) canvas.getHeight()), ((float) canvas.getHeight()) / 2.0f, ((float) canvas.getHeight()) / 2.0f, this.mBadgeBackgroundPaint);
                    }
                }
            }
            int i = ((int) badgeCircleRadius) * 2;
            this.mBitmapClip = Bitmap.createBitmap(i, i, Config.ARGB_4444);
            Canvas canvas2 = new Canvas(this.mBitmapClip);
            canvas2.drawCircle(((float) canvas2.getWidth()) / 2.0f, ((float) canvas2.getHeight()) / 2.0f, ((float) canvas2.getWidth()) / 2.0f, this.mBadgeBackgroundPaint);
        }
    }

    private float getBadgeCircleRadius() {
        if (this.mBadgeText.isEmpty()) {
            return this.mBadgePadding;
        }
        if (this.mBadgeText.length() != 1) {
            return this.mBadgeBackgroundRect.height() / 2.0f;
        }
        float height;
        float f;
        if (this.mBadgeTextRect.height() > this.mBadgeTextRect.width()) {
            height = this.mBadgeTextRect.height() / 2.0f;
            f = this.mBadgePadding;
        } else {
            height = this.mBadgeTextRect.width() / 2.0f;
            f = this.mBadgePadding;
        }
        return height + (f * 0.5f);
    }

    private void findBadgeCenter() {
        float height = this.mBadgeTextRect.height() > this.mBadgeTextRect.width() ? this.mBadgeTextRect.height() : this.mBadgeTextRect.width();
        PointF pointF;
        PointF pointF2;
        float f;
        float f2;
        float f3;
        switch (this.mBadgeGravity) {
            case 17:
                pointF = this.mBadgeCenter;
                pointF.x = ((float) this.mWidth) / 2.0f;
                pointF.y = ((float) this.mHeight) / 2.0f;
                break;
            case 49:
                pointF = this.mBadgeCenter;
                pointF.x = ((float) this.mWidth) / 2.0f;
                pointF.y = (this.mGravityOffsetY + this.mBadgePadding) + (this.mBadgeTextRect.height() / 2.0f);
                break;
            case 81:
                pointF = this.mBadgeCenter;
                pointF.x = ((float) this.mWidth) / 2.0f;
                pointF.y = ((float) this.mHeight) - ((this.mGravityOffsetY + this.mBadgePadding) + (this.mBadgeTextRect.height() / 2.0f));
                break;
            case 8388627:
                pointF2 = this.mBadgeCenter;
                pointF2.x = (this.mGravityOffsetX + this.mBadgePadding) + (height / 2.0f);
                pointF2.y = ((float) this.mHeight) / 2.0f;
                break;
            case 8388629:
                pointF2 = this.mBadgeCenter;
                pointF2.x = ((float) this.mWidth) - ((this.mGravityOffsetX + this.mBadgePadding) + (height / 2.0f));
                pointF2.y = ((float) this.mHeight) / 2.0f;
                break;
            case BadgeDrawable.TOP_START /*8388659*/:
                pointF2 = this.mBadgeCenter;
                f = this.mGravityOffsetX;
                f2 = this.mBadgePadding;
                pointF2.x = (f + f2) + (height / 2.0f);
                pointF2.y = (this.mGravityOffsetY + f2) + (this.mBadgeTextRect.height() / 2.0f);
                break;
            case BadgeDrawable.TOP_END /*8388661*/:
                if (!this.noNumber) {
                    pointF2 = this.mBadgeCenter;
                    f = (float) this.mWidth;
                    f2 = this.mGravityOffsetX;
                    f3 = this.mBadgePadding;
                    pointF2.x = f - ((f2 + f3) + (height / 2.0f));
                    pointF2.y = (this.mGravityOffsetY + f3) + (this.mBadgeTextRect.height() / 2.0f);
                    break;
                }
                pointF2 = this.mBadgeCenter;
                pointF2.x = ((float) this.mWidth) - (height / 2.0f);
                pointF2.y = this.mBadgeTextRect.height() / 2.0f;
                break;
            case BadgeDrawable.BOTTOM_START /*8388691*/:
                pointF2 = this.mBadgeCenter;
                f = this.mGravityOffsetX;
                f2 = this.mBadgePadding;
                pointF2.x = (f + f2) + (height / 2.0f);
                pointF2.y = ((float) this.mHeight) - ((this.mGravityOffsetY + f2) + (this.mBadgeTextRect.height() / 2.0f));
                break;
            case BadgeDrawable.BOTTOM_END /*8388693*/:
                pointF2 = this.mBadgeCenter;
                f = (float) this.mWidth;
                f2 = this.mGravityOffsetX;
                f3 = this.mBadgePadding;
                pointF2.x = f - ((f2 + f3) + (height / 2.0f));
                pointF2.y = ((float) this.mHeight) - ((this.mGravityOffsetY + f3) + (this.mBadgeTextRect.height() / 2.0f));
                break;
            default:
                break;
        }
        initRowBadgeCenter();
    }

    private void measureText() {
        RectF rectF = this.mBadgeTextRect;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        if (TextUtils.isEmpty(this.mBadgeText)) {
            rectF = this.mBadgeTextRect;
            rectF.right = 0.0f;
            rectF.bottom = 0.0f;
        } else {
            this.mBadgeTextPaint.setTextSize(this.mBadgeTextSize);
            this.mBadgeTextRect.right = this.mBadgeTextPaint.measureText(this.mBadgeText);
            this.mBadgeTextFontMetrics = this.mBadgeTextPaint.getFontMetrics();
            rectF = this.mBadgeTextRect;
            FontMetrics fontMetrics = this.mBadgeTextFontMetrics;
            rectF.bottom = fontMetrics.descent - fontMetrics.ascent;
        }
        createClipLayer();
    }

    private void initRowBadgeCenter() {
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        PointF pointF = this.mRowBadgeCenter;
        PointF pointF2 = this.mBadgeCenter;
        pointF.x = pointF2.x + ((float) iArr[0]);
        pointF.y = pointF2.y + ((float) iArr[1]);
    }

    protected void animateHide(PointF pointF) {
        if (this.mBadgeText != null) {
            ValueAnimator valueAnimator = this.mAnimator;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                screenFromWindow(true);
                this.mAnimator = new BadgeAnimator(createBadgeBitmap(), pointF, this);
                this.mAnimator.start();
                setBadgeNumber(null);
            }
        }
    }

    public void reset() {
        PointF pointF = this.mDragCenter;
        pointF.x = -1000.0f;
        pointF.y = -1000.0f;
        this.mDragQuadrant = 4;
        screenFromWindow(false);
        getParent().requestDisallowInterceptTouchEvent(false);
        invalidate();
    }

    public void hide(boolean z) {
        if (z && this.mActivityRoot) {
            initRowBadgeCenter();
            animateHide(this.mRowBadgeCenter);
            return;
        }
        setBadgeNumber(false);
    }

    public Badge setBadgeNumber(int i) {
        this.mBadgeNumber = i;
        i = this.mBadgeNumber;
        if (i < 0) {
            this.mBadgeText = "有";
        } else if (i > 99) {
            this.mBadgeText = this.mExact ? String.valueOf(i) : "99+";
        } else if (i > 0 && i <= 99) {
            this.mBadgeText = String.valueOf(i);
        } else if (this.mBadgeNumber == 0) {
            this.mBadgeText = 0;
        }
        measureText();
        invalidate();
        return this;
    }

    public int getBadgeNumber() {
        return this.mBadgeNumber;
    }

    public Badge setBadgeText(String str) {
        this.mBadgeText = str;
        this.mBadgeNumber = 1;
        measureText();
        invalidate();
        return this;
    }

    public String getBadgeText() {
        return this.mBadgeText;
    }

    public Badge setExactMode(boolean z) {
        this.mExact = z;
        z = this.mBadgeNumber;
        if (z > true) {
            setBadgeNumber(z);
        }
        return this;
    }

    public boolean isExactMode() {
        return this.mExact;
    }

    public Badge setShowShadow(boolean z) {
        this.mShowShadow = z;
        invalidate();
        return this;
    }

    public boolean isShowShadow() {
        return this.mShowShadow;
    }

    public Badge setBadgeBackgroundColor(int i) {
        this.mColorBackground = i;
        if (this.mColorBackground == 0) {
            this.mBadgeTextPaint.setXfermode(null);
        } else {
            this.mBadgeTextPaint.setXfermode(new PorterDuffXfermode(Mode.SRC_IN));
        }
        invalidate();
        return this;
    }

    public Badge stroke(int i, float f, boolean z) {
        this.mColorBackgroundBorder = i;
        if (z) {
            f = SystemUtils.dp2px(f);
        }
        this.mBackgroundBorderWidth = f;
        invalidate();
        return this;
    }

    public int getBadgeBackgroundColor() {
        return this.mColorBackground;
    }

    public Badge setBadgeBackground(Drawable drawable) {
        return setBadgeBackground(drawable, false);
    }

    public Badge setBadgeBackground(Drawable drawable, boolean z) {
        this.mDrawableBackgroundClip = z;
        this.mDrawableBackground = drawable;
        createClipLayer();
        invalidate();
        return this;
    }

    public Drawable getBadgeBackground() {
        return this.mDrawableBackground;
    }

    public Badge setBadgeTextColor(int i) {
        this.mColorBadgeText = i;
        invalidate();
        return this;
    }

    public int getBadgeTextColor() {
        return this.mColorBadgeText;
    }

    public Badge setBadgeTextSize(float f, boolean z) {
        if (z) {
            f = SystemUtils.dp2px(f);
        }
        this.mBadgeTextSize = f;
        measureText();
        invalidate();
        return this;
    }

    public float getBadgeTextSize(boolean z) {
        return z ? (float) SystemUtils.px2dp(this.mBadgeTextSize) : this.mBadgeTextSize;
    }

    public Badge setBadgePadding(float f, boolean z) {
        if (z) {
            f = SystemUtils.dp2px(f);
        }
        this.mBadgePadding = f;
        createClipLayer();
        invalidate();
        return this;
    }

    public float getBadgePadding(boolean z) {
        return z ? (float) SystemUtils.px2dp(this.mBadgePadding) : this.mBadgePadding;
    }

    public boolean isDraggable() {
        return this.mDraggable;
    }

    public Badge setBadgeGravity(int i) {
        if (!(i == BadgeDrawable.TOP_START || i == BadgeDrawable.TOP_END || i == BadgeDrawable.BOTTOM_START || i == BadgeDrawable.BOTTOM_END || i == 17 || i == 49 || i == 81 || i == 8388627)) {
            if (i != 8388629) {
                throw new IllegalStateException("only support Gravity.START | Gravity.TOP , Gravity.END | Gravity.TOP , Gravity.START | Gravity.BOTTOM , Gravity.END | Gravity.BOTTOM , Gravity.CENTER , Gravity.CENTER | Gravity.TOP , Gravity.CENTER | Gravity.BOTTOM ,Gravity.CENTER | Gravity.START , Gravity.CENTER | Gravity.END");
            }
        }
        this.mBadgeGravity = i;
        invalidate();
        return this;
    }

    public Badge isNoNumber(boolean z) {
        this.noNumber = z;
        return this;
    }

    public int getBadgeGravity() {
        return this.mBadgeGravity;
    }

    public Badge setGravityOffset(float f, boolean z) {
        return setGravityOffset(f, f, z);
    }

    public Badge setGravityOffset(float f, float f2, boolean z) {
        if (z) {
            f = SystemUtils.dp2px(f);
        }
        this.mGravityOffsetX = f;
        if (z) {
            f2 = SystemUtils.dp2px(f2);
        }
        this.mGravityOffsetY = f2;
        invalidate();
        return this;
    }

    public float getGravityOffsetX(boolean z) {
        return z ? (float) SystemUtils.px2dp(this.mGravityOffsetX) : this.mGravityOffsetX;
    }

    public float getGravityOffsetY(boolean z) {
        return z ? (float) SystemUtils.px2dp(this.mGravityOffsetY) : this.mGravityOffsetY;
    }

    private void updataListener(int i) {
        OnDragStateChangedListener onDragStateChangedListener = this.mDragStateChangedListener;
        if (onDragStateChangedListener != null) {
            onDragStateChangedListener.onDragStateChanged(i, this, this.mTargetView);
        }
    }

    public Badge setOnDragStateChangedListener(OnDragStateChangedListener onDragStateChangedListener) {
        this.mDraggable = onDragStateChangedListener != null;
        this.mDragStateChangedListener = onDragStateChangedListener;
        return this;
    }

    public PointF getDragCenter() {
        return (this.mDraggable && this.mDragging) ? this.mDragCenter : null;
    }

    public Badge showSinglePoint() {
        this.mBadgeNumber = -1;
        this.mBadgeText = "有";
        measureText();
        invalidate();
        return this;
    }

    public Badge hideSinglePoint() {
        this.mBadgeNumber = 0;
        this.mBadgeText = null;
        measureText();
        invalidate();
        return this;
    }
}
