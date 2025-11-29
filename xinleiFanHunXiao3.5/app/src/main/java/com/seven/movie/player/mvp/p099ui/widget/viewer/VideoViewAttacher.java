package com.seven.movie.player.mvp.p099ui.widget.viewer;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import com.lxj.xpopup.photoview.Compat;
import com.lxj.xpopup.photoview.CustomGestureDetector;
import com.lxj.xpopup.photoview.OnGestureListener;
import com.lxj.xpopup.photoview.OnMatrixChangedListener;
import com.lxj.xpopup.photoview.OnOutsidePhotoTapListener;
import com.lxj.xpopup.photoview.OnPhotoTapListener;
import com.lxj.xpopup.photoview.OnScaleChangedListener;
import com.lxj.xpopup.photoview.OnSingleFlingListener;
import com.lxj.xpopup.photoview.OnViewDragListener;
import com.lxj.xpopup.photoview.OnViewTapListener;
import com.lxj.xpopup.photoview.Util;
import com.seven.movie.player.mvp.p099ui.widget.player.HVideoView;
import com.shuyu.gsyvideoplayer.render.GSYRenderView;

/* renamed from: com.seven.movie.player.mvp.ui.widget.viewer.VideoViewAttacher */
/* loaded from: classes3.dex */
public class VideoViewAttacher implements View.OnTouchListener, View.OnLayoutChangeListener {
    private static float DEFAULT_MAX_SCALE = 4.0f;
    private static float DEFAULT_MID_SCALE = 2.5f;
    private static float DEFAULT_MIN_SCALE = 1.0f;
    private static int DEFAULT_ZOOM_DURATION = 200;
    private static final int HORIZONTAL_EDGE_BOTH = 2;
    private static final int HORIZONTAL_EDGE_LEFT = 0;
    private static final int HORIZONTAL_EDGE_NONE = -1;
    private static final int HORIZONTAL_EDGE_RIGHT = 1;
    private static int SINGLE_TOUCH = 1;
    private static final int VERTICAL_EDGE_BOTH = 2;
    private static final int VERTICAL_EDGE_BOTTOM = 1;
    private static final int VERTICAL_EDGE_NONE = -1;
    private static final int VERTICAL_EDGE_TOP = 0;
    public boolean isBottomEnd;
    public boolean isHorizontal;
    public boolean isLeftEnd;
    public boolean isTopEnd;
    public boolean isVertical;
    private float mBaseRotation;
    private FlingRunnable mCurrentFlingRunnable;
    private GestureDetector mGestureDetector;
    private View.OnLongClickListener mLongClickListener;
    private OnMatrixChangedListener mMatrixChangeListener;
    private View.OnClickListener mOnClickListener;
    private OnViewDragListener mOnViewDragListener;
    private OnOutsidePhotoTapListener mOutsidePhotoTapListener;
    private OnPhotoTapListener mPhotoTapListener;
    private PreVideoView mPreVideoView;
    private OnScaleChangedListener mScaleChangeListener;
    private CustomGestureDetector mScaleDragDetector;
    private OnSingleFlingListener mSingleFlingListener;
    private OnViewTapListener mViewTapListener;

    /* renamed from: x */
    float f2663x;

    /* renamed from: y */
    float f2664y;
    private Interpolator mInterpolator = new AccelerateDecelerateInterpolator();
    private int mZoomDuration = DEFAULT_ZOOM_DURATION;
    private float mMinScale = DEFAULT_MIN_SCALE;
    private float mMidScale = DEFAULT_MID_SCALE;
    private float mMaxScale = DEFAULT_MAX_SCALE;
    private boolean mAllowParentInterceptOnEdge = true;
    private boolean mBlockParentIntercept = false;
    private final Matrix mBaseMatrix = new Matrix();
    private final Matrix mDrawMatrix = new Matrix();
    private final Matrix mSuppMatrix = new Matrix();
    private final RectF mDisplayRect = new RectF();
    private final float[] mMatrixValues = new float[9];
    private int mHorizontalScrollEdge = 2;
    private int mVerticalScrollEdge = 2;
    public boolean isRightEnd = false;
    private boolean mZoomEnabled = true;
    private boolean isLongImage = false;
    private ImageView.ScaleType mScaleType = ImageView.ScaleType.FIT_CENTER;
    private OnGestureListener onGestureListener = new OnGestureListener() { // from class: com.seven.movie.player.mvp.ui.widget.viewer.VideoViewAttacher.1
        @Override // com.lxj.xpopup.photoview.OnGestureListener
        public void onDrag(float f, float f2) {
            if (!VideoViewAttacher.this.mScaleDragDetector.isScaling()) {
                if (VideoViewAttacher.this.mOnViewDragListener != null) {
                    VideoViewAttacher.this.mOnViewDragListener.onDrag(f, f2);
                }
                VideoViewAttacher.this.mSuppMatrix.postTranslate(f, f2);
                VideoViewAttacher.this.checkAndDisplayMatrix();
                VideoViewAttacher videoViewAttacher = VideoViewAttacher.this;
                videoViewAttacher.isTopEnd = videoViewAttacher.mVerticalScrollEdge == 0 && VideoViewAttacher.this.getScale() != 1.0f;
                VideoViewAttacher videoViewAttacher2 = VideoViewAttacher.this;
                videoViewAttacher2.isBottomEnd = videoViewAttacher2.mVerticalScrollEdge == 1 && VideoViewAttacher.this.getScale() != 1.0f;
                VideoViewAttacher videoViewAttacher3 = VideoViewAttacher.this;
                videoViewAttacher3.isLeftEnd = videoViewAttacher3.mHorizontalScrollEdge == 0 && VideoViewAttacher.this.getScale() != 1.0f;
                VideoViewAttacher videoViewAttacher4 = VideoViewAttacher.this;
                videoViewAttacher4.isRightEnd = videoViewAttacher4.mHorizontalScrollEdge == 1 && VideoViewAttacher.this.getScale() != 1.0f;
                ViewParent parent = VideoViewAttacher.this.mPreVideoView.getParent();
                if (parent != null) {
                    if (!VideoViewAttacher.this.mAllowParentInterceptOnEdge || VideoViewAttacher.this.mScaleDragDetector.isScaling() || VideoViewAttacher.this.mBlockParentIntercept) {
                        if (VideoViewAttacher.this.mHorizontalScrollEdge != 2 || !VideoViewAttacher.this.isLongImage || !VideoViewAttacher.this.isHorizontal) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        } else {
                            parent.requestDisallowInterceptTouchEvent(false);
                        }
                    } else if ((VideoViewAttacher.this.mHorizontalScrollEdge != 2 || VideoViewAttacher.this.isLongImage) && ((VideoViewAttacher.this.mHorizontalScrollEdge != 0 || f < 0.0f || !VideoViewAttacher.this.isHorizontal) && (VideoViewAttacher.this.mHorizontalScrollEdge != 1 || f > -0.0f || !VideoViewAttacher.this.isHorizontal))) {
                        if (VideoViewAttacher.this.mVerticalScrollEdge != 2 || !VideoViewAttacher.this.isVertical) {
                            VideoViewAttacher videoViewAttacher5 = VideoViewAttacher.this;
                            if (!videoViewAttacher5.isTopEnd || f2 <= 0.0f || !videoViewAttacher5.isVertical) {
                                VideoViewAttacher videoViewAttacher6 = VideoViewAttacher.this;
                                if (!videoViewAttacher6.isBottomEnd || f2 >= 0.0f || !videoViewAttacher6.isVertical) {
                                    if (!VideoViewAttacher.this.isLongImage) {
                                        return;
                                    }
                                    if ((VideoViewAttacher.this.mVerticalScrollEdge == 0 && f2 > 0.0f && VideoViewAttacher.this.isVertical) || (VideoViewAttacher.this.mVerticalScrollEdge == 1 && f2 < 0.0f && VideoViewAttacher.this.isVertical)) {
                                        parent.requestDisallowInterceptTouchEvent(false);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        parent.requestDisallowInterceptTouchEvent(false);
                    } else {
                        parent.requestDisallowInterceptTouchEvent(false);
                    }
                }
            }
        }

        @Override // com.lxj.xpopup.photoview.OnGestureListener
        public void onFling(float f, float f2, float f3, float f4) {
            VideoViewAttacher videoViewAttacher = VideoViewAttacher.this;
            videoViewAttacher.mCurrentFlingRunnable = new FlingRunnable(videoViewAttacher.mPreVideoView.getContext());
            VideoViewAttacher.this.mCurrentFlingRunnable.fling(VideoViewAttacher.this.mPreVideoView.getWidth(), VideoViewAttacher.this.mPreVideoView.getHeight(), (int) f3, (int) f4);
            VideoViewAttacher.this.mPreVideoView.post(VideoViewAttacher.this.mCurrentFlingRunnable);
        }

        @Override // com.lxj.xpopup.photoview.OnGestureListener
        public void onScale(float f, float f2, float f3) {
            if (VideoViewAttacher.this.getScale() < VideoViewAttacher.this.mMaxScale || f < 1.0f) {
                if (VideoViewAttacher.this.mScaleChangeListener != null) {
                    VideoViewAttacher.this.mScaleChangeListener.onScaleChange(f, f2, f3);
                }
                VideoViewAttacher.this.mSuppMatrix.postScale(f, f, f2, f3);
                VideoViewAttacher.this.checkAndDisplayMatrix();
            }
        }
    };

    public VideoViewAttacher(PreVideoView preVideoView) {
        this.mPreVideoView = preVideoView;
        this.mPreVideoView.setOnTouchListener(this);
        this.mPreVideoView.addOnLayoutChangeListener(this);
        if (!this.mPreVideoView.isInEditMode()) {
            this.mBaseRotation = 0.0f;
            this.mScaleDragDetector = new CustomGestureDetector(this.mPreVideoView.getContext(), this.onGestureListener);
            this.mGestureDetector = new GestureDetector(this.mPreVideoView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.seven.movie.player.mvp.ui.widget.viewer.VideoViewAttacher.2
                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public void onLongPress(MotionEvent motionEvent) {
                    if (VideoViewAttacher.this.mLongClickListener != null) {
                        VideoViewAttacher.this.mLongClickListener.onLongClick(VideoViewAttacher.this.mPreVideoView);
                    }
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                    if (VideoViewAttacher.this.mSingleFlingListener == null || VideoViewAttacher.this.getScale() > VideoViewAttacher.DEFAULT_MIN_SCALE || motionEvent.getPointerCount() > VideoViewAttacher.SINGLE_TOUCH || motionEvent2.getPointerCount() > VideoViewAttacher.SINGLE_TOUCH) {
                        return false;
                    }
                    return VideoViewAttacher.this.mSingleFlingListener.onFling(motionEvent, motionEvent2, f, f2);
                }
            });
            this.mGestureDetector.setOnDoubleTapListener(new GestureDetector.OnDoubleTapListener() { // from class: com.seven.movie.player.mvp.ui.widget.viewer.VideoViewAttacher.3
                @Override // android.view.GestureDetector.OnDoubleTapListener
                public boolean onDoubleTapEvent(MotionEvent motionEvent) {
                    return true;
                }

                @Override // android.view.GestureDetector.OnDoubleTapListener
                public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                    if (VideoViewAttacher.this.mOnClickListener != null) {
                        VideoViewAttacher.this.mOnClickListener.onClick(VideoViewAttacher.this.mPreVideoView);
                    }
                    RectF displayRect = VideoViewAttacher.this.getDisplayRect();
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    if (VideoViewAttacher.this.mViewTapListener != null) {
                        VideoViewAttacher.this.mViewTapListener.onViewTap(VideoViewAttacher.this.mPreVideoView, x, y);
                    }
                    if (displayRect == null) {
                        return false;
                    }
                    if (displayRect.contains(x, y)) {
                        float f = displayRect.left;
                        displayRect.width();
                        float f2 = displayRect.top;
                        displayRect.height();
                        OnPhotoTapListener unused = VideoViewAttacher.this.mPhotoTapListener;
                        return true;
                    }
                    OnOutsidePhotoTapListener unused2 = VideoViewAttacher.this.mOutsidePhotoTapListener;
                    return false;
                }

                @Override // android.view.GestureDetector.OnDoubleTapListener
                public boolean onDoubleTap(MotionEvent motionEvent) {
                    try {
                        float scale = VideoViewAttacher.this.getScale();
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        if (scale < VideoViewAttacher.this.getMediumScale()) {
                            VideoViewAttacher.this.setScale(VideoViewAttacher.this.getMediumScale(), x, y, true);
                        } else if (scale < VideoViewAttacher.this.getMediumScale() || scale >= VideoViewAttacher.this.getMaximumScale()) {
                            VideoViewAttacher.this.setScale(VideoViewAttacher.this.getMinimumScale(), x, y, true);
                        } else {
                            VideoViewAttacher.this.setScale(VideoViewAttacher.this.getMaximumScale(), x, y, true);
                        }
                    } catch (ArrayIndexOutOfBoundsException unused) {
                    }
                    return true;
                }
            });
        }
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.mGestureDetector.setOnDoubleTapListener(onDoubleTapListener);
    }

    public void setOnScaleChangeListener(OnScaleChangedListener onScaleChangedListener) {
        this.mScaleChangeListener = onScaleChangedListener;
    }

    public void setOnSingleFlingListener(OnSingleFlingListener onSingleFlingListener) {
        this.mSingleFlingListener = onSingleFlingListener;
    }

    @Deprecated
    public boolean isZoomEnabled() {
        return this.mZoomEnabled;
    }

    public RectF getDisplayRect() {
        checkMatrixBounds();
        return getDisplayRect(getDrawMatrix());
    }

    public boolean setDisplayMatrix(Matrix matrix) {
        if (matrix != null) {
            this.mSuppMatrix.set(matrix);
            checkAndDisplayMatrix();
            return true;
        }
        throw new IllegalArgumentException("Matrix cannot be null");
    }

    public void setBaseRotation(float f) {
        this.mBaseRotation = f % 360.0f;
        update();
        setRotationBy(this.mBaseRotation);
        checkAndDisplayMatrix();
    }

    public void setRotationTo(float f) {
        this.mSuppMatrix.setRotate(f % 360.0f);
        checkAndDisplayMatrix();
    }

    public void setRotationBy(float f) {
        this.mSuppMatrix.postRotate(f % 360.0f);
        checkAndDisplayMatrix();
    }

    public float getMinimumScale() {
        return this.mMinScale;
    }

    public float getMediumScale() {
        return this.mMidScale;
    }

    public float getMaximumScale() {
        return this.mMaxScale;
    }

    public float getScale() {
        return (float) Math.sqrt(((float) Math.pow(getValue(this.mSuppMatrix, 0), 2.0d)) + ((float) Math.pow(getValue(this.mSuppMatrix, 3), 2.0d)));
    }

    public ImageView.ScaleType getScaleType() {
        return this.mScaleType;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
            updateBaseMatrix(null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001b, code lost:
        if (r0 != 3) goto L_0x00e8;
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0120  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        CustomGestureDetector customGestureDetector;
        boolean z;
        GestureDetector gestureDetector;
        RectF displayRect;
        boolean z2 = false;
        if (!this.mZoomEnabled || !Util.hasDrawable((ImageView) view)) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float abs = Math.abs(motionEvent.getX() - this.f2663x);
                    float abs2 = Math.abs(motionEvent.getY() - this.f2664y);
                    if (this.isLongImage) {
                        this.isVertical = abs2 > abs;
                        this.isHorizontal = abs > abs2 * 2.0f;
                    } else {
                        this.isVertical = ((double) getScale()) != 1.0d && abs2 > abs;
                        this.isHorizontal = ((double) getScale()) != 1.0d && abs > abs2 * 2.0f;
                    }
                }
            }
            this.isTopEnd = false;
            if (getScale() < this.mMinScale) {
                RectF displayRect2 = getDisplayRect();
                if (displayRect2 != null) {
                    view.post(new AnimatedZoomRunnable(getScale(), this.mMinScale, displayRect2.centerX(), displayRect2.centerY()));
                    z = true;
                }
            } else if (getScale() > this.mMaxScale && (displayRect = getDisplayRect()) != null) {
                view.post(new AnimatedZoomRunnable(getScale(), this.mMaxScale, displayRect.centerX(), displayRect.centerY()));
                z = true;
            }
            customGestureDetector = this.mScaleDragDetector;
            if (customGestureDetector == null) {
                boolean isScaling = customGestureDetector.isScaling();
                boolean isDragging = this.mScaleDragDetector.isDragging();
                z = this.mScaleDragDetector.onTouchEvent(motionEvent);
                boolean z3 = !isScaling && !this.mScaleDragDetector.isScaling();
                boolean z4 = !isDragging && !this.mScaleDragDetector.isDragging();
                if (z3 && z4) {
                    z2 = true;
                }
                this.mBlockParentIntercept = z2;
            }
            gestureDetector = this.mGestureDetector;
            if (gestureDetector == null && gestureDetector.onTouchEvent(motionEvent)) {
                return true;
            }
        } else {
            this.f2663x = motionEvent.getX();
            this.f2664y = motionEvent.getY();
            ViewParent parent = view.getParent();
            cancelFling();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
        z = false;
        customGestureDetector = this.mScaleDragDetector;
        if (customGestureDetector == null) {
        }
        gestureDetector = this.mGestureDetector;
        return gestureDetector == null ? z : z;
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.mAllowParentInterceptOnEdge = z;
    }

    public void setMinimumScale(float f) {
        Util.checkZoomLevels(f, this.mMidScale, this.mMaxScale);
        this.mMinScale = f;
    }

    public void setMediumScale(float f) {
        Util.checkZoomLevels(this.mMinScale, f, this.mMaxScale);
        this.mMidScale = f;
    }

    public void setMaximumScale(float f) {
        Util.checkZoomLevels(this.mMinScale, this.mMidScale, f);
        this.mMaxScale = f;
    }

    public void setScaleLevels(float f, float f2, float f3) {
        Util.checkZoomLevels(f, f2, f3);
        this.mMinScale = f;
        this.mMidScale = f2;
        this.mMaxScale = f3;
    }

    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.mLongClickListener = onLongClickListener;
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.mOnClickListener = onClickListener;
    }

    public void setOnMatrixChangeListener(OnMatrixChangedListener onMatrixChangedListener) {
        this.mMatrixChangeListener = onMatrixChangedListener;
    }

    public void setOnPhotoTapListener(OnPhotoTapListener onPhotoTapListener) {
        this.mPhotoTapListener = onPhotoTapListener;
    }

    public void setOnOutsidePhotoTapListener(OnOutsidePhotoTapListener onOutsidePhotoTapListener) {
        this.mOutsidePhotoTapListener = onOutsidePhotoTapListener;
    }

    public void setOnViewTapListener(OnViewTapListener onViewTapListener) {
        this.mViewTapListener = onViewTapListener;
    }

    public void setOnViewDragListener(OnViewDragListener onViewDragListener) {
        this.mOnViewDragListener = onViewDragListener;
    }

    public void setScale(float f) {
        setScale(f, false);
    }

    public void setScale(float f, boolean z) {
        setScale(f, this.mPreVideoView.getRight() / 2, this.mPreVideoView.getBottom() / 2, z);
    }

    public void setScale(float f, float f2, float f3, boolean z) {
        if (z) {
            this.mPreVideoView.post(new AnimatedZoomRunnable(getScale(), f, f2, f3));
            return;
        }
        this.mSuppMatrix.setScale(f, f, f2, f3);
        checkAndDisplayMatrix();
    }

    public void setZoomInterpolator(Interpolator interpolator) {
        this.mInterpolator = interpolator;
    }

    public void setScaleType(ImageView.ScaleType scaleType) {
        if (Util.isSupportedScaleType(scaleType) && scaleType != this.mScaleType) {
            this.mScaleType = scaleType;
            update();
        }
    }

    public boolean isZoomable() {
        return this.mZoomEnabled;
    }

    public void setZoomable(boolean z) {
        this.mZoomEnabled = z;
        update();
    }

    public void update() {
        Log.i("Video", "update");
        if (this.mZoomEnabled) {
            updateBaseMatrix(null);
        } else {
            resetMatrix();
        }
    }

    public void getDisplayMatrix(Matrix matrix) {
        matrix.set(getDrawMatrix());
    }

    public void getSuppMatrix(Matrix matrix) {
        matrix.set(this.mSuppMatrix);
    }

    private Matrix getDrawMatrix() {
        this.mDrawMatrix.set(this.mBaseMatrix);
        this.mDrawMatrix.postConcat(this.mSuppMatrix);
        return this.mDrawMatrix;
    }

    public Matrix getImageMatrix() {
        return this.mDrawMatrix;
    }

    public void setZoomTransitionDuration(int i) {
        this.mZoomDuration = i;
    }

    public float getValue(Matrix matrix, int i) {
        matrix.getValues(this.mMatrixValues);
        return this.mMatrixValues[i];
    }

    private void resetMatrix() {
        this.mSuppMatrix.reset();
        setRotationBy(this.mBaseRotation);
        setImageViewMatrix(getDrawMatrix());
        checkMatrixBounds();
    }

    private void setImageViewMatrix(Matrix matrix) {
        RectF displayRect;
        if (this.mMatrixChangeListener != null && (displayRect = getDisplayRect(matrix)) != null) {
            this.mMatrixChangeListener.onMatrixChanged(displayRect);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkAndDisplayMatrix() {
        if (checkMatrixBounds()) {
            setImageViewMatrix(getDrawMatrix());
        }
    }

    private RectF getDisplayRect(Matrix matrix) {
        GSYRenderView renderProxy = this.mPreVideoView.getRenderProxy();
        if (renderProxy == null) {
            return null;
        }
        this.mDisplayRect.set(0.0f, 0.0f, renderProxy.getWidth(), renderProxy.getHeight());
        matrix.mapRect(this.mDisplayRect);
        return this.mDisplayRect;
    }

    private void updateBaseMatrix(Drawable drawable) {
        float videoViewWidth = getVideoViewWidth(this.mPreVideoView);
        float videoViewHeight = getVideoViewHeight(this.mPreVideoView);
        this.mBaseMatrix.reset();
        float f = (int) videoViewWidth;
        float f2 = videoViewWidth / f;
        float f3 = (int) videoViewHeight;
        float f4 = videoViewHeight / f3;
        ImageView.ScaleType scaleType = this.mScaleType;
        if (scaleType == ImageView.ScaleType.CENTER) {
            this.mBaseMatrix.postTranslate((videoViewWidth - f) / 2.0f, (videoViewHeight - f3) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            float max = Math.max(f2, f4);
            this.mBaseMatrix.postScale(max, max);
            this.mBaseMatrix.postTranslate((videoViewWidth - (f * max)) / 2.0f, (videoViewHeight - (f3 * max)) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
            float min = Math.min(1.0f, Math.min(f2, f4));
            this.mBaseMatrix.postScale(min, min);
            this.mBaseMatrix.postTranslate((videoViewWidth - (f * min)) / 2.0f, (videoViewHeight - (f3 * min)) / 2.0f);
        } else {
            RectF rectF = new RectF(0.0f, 0.0f, f, f3);
            RectF rectF2 = new RectF(0.0f, 0.0f, videoViewWidth, videoViewHeight);
            if (((int) this.mBaseRotation) % 180 != 0) {
                rectF = new RectF(0.0f, 0.0f, f3, f);
            }
            int i = C54264.$SwitchMap$android$widget$ImageView$ScaleType[this.mScaleType.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    this.mBaseMatrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                } else if (i == 3) {
                    this.mBaseMatrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                } else if (i == 4) {
                    this.mBaseMatrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                }
            } else if (f3 <= videoViewHeight || (f3 * 1.0f) / f <= (videoViewHeight * 1.0f) / videoViewWidth) {
                this.mBaseMatrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            } else {
                this.isLongImage = true;
                this.mBaseMatrix.setRectToRect(rectF, new RectF(0.0f, 0.0f, videoViewWidth, f3 * f2), Matrix.ScaleToFit.START);
            }
        }
        resetMatrix();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.seven.movie.player.mvp.ui.widget.viewer.VideoViewAttacher$4 */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class C54264 {
        static final /* synthetic */ int[] $SwitchMap$android$widget$ImageView$ScaleType = new int[ImageView.ScaleType.values().length];

        static {
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private boolean checkMatrixBounds() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        RectF displayRect = getDisplayRect(getDrawMatrix());
        if (displayRect == null) {
            return false;
        }
        float height = displayRect.height();
        float width = displayRect.width();
        float videoViewHeight = getVideoViewHeight(this.mPreVideoView);
        float f6 = 0.0f;
        if (height > videoViewHeight || displayRect.top < 0.0f) {
            float f7 = displayRect.top;
            if (f7 >= 0.0f) {
                this.mVerticalScrollEdge = 0;
                f = -f7;
            } else {
                float f8 = displayRect.bottom;
                if (f8 <= videoViewHeight) {
                    this.mVerticalScrollEdge = 1;
                    f = videoViewHeight - f8;
                } else {
                    this.mVerticalScrollEdge = -1;
                    f = 0.0f;
                }
            }
        } else {
            int i = C54264.$SwitchMap$android$widget$ImageView$ScaleType[this.mScaleType.ordinal()];
            if (i != 2) {
                if (i != 3) {
                    f4 = (videoViewHeight - height) / 2.0f;
                    f5 = displayRect.top;
                } else {
                    f4 = videoViewHeight - height;
                    f5 = displayRect.top;
                }
                f = f4 - f5;
            } else {
                f = -displayRect.top;
            }
            this.mVerticalScrollEdge = 2;
        }
        float videoViewWidth = getVideoViewWidth(this.mPreVideoView);
        if (width > videoViewWidth || displayRect.left < 0.0f) {
            float f9 = displayRect.left;
            if (f9 >= 0.0f) {
                this.mHorizontalScrollEdge = 0;
                f6 = -f9;
            } else {
                float f10 = displayRect.right;
                if (f10 <= videoViewWidth) {
                    f6 = videoViewWidth - f10;
                    this.mHorizontalScrollEdge = 1;
                } else {
                    this.mHorizontalScrollEdge = -1;
                }
            }
        } else {
            int i2 = C54264.$SwitchMap$android$widget$ImageView$ScaleType[this.mScaleType.ordinal()];
            if (i2 != 2) {
                if (i2 != 3) {
                    f2 = (videoViewWidth - width) / 2.0f;
                    f3 = displayRect.left;
                } else {
                    f2 = videoViewWidth - width;
                    f3 = displayRect.left;
                }
                f6 = f2 - f3;
            } else {
                f6 = -displayRect.left;
            }
            this.mHorizontalScrollEdge = 2;
        }
        this.mSuppMatrix.postTranslate(f6, f);
        return true;
    }

    private int getImageViewWidth(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    private int getImageViewHeight(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    private int getVideoViewWidth(HVideoView hVideoView) {
        return hVideoView.getWidth();
    }

    private int getVideoViewHeight(HVideoView hVideoView) {
        return hVideoView.getHeight();
    }

    private void cancelFling() {
        FlingRunnable flingRunnable = this.mCurrentFlingRunnable;
        if (flingRunnable != null) {
            flingRunnable.cancelFling();
            this.mCurrentFlingRunnable = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.player.mvp.ui.widget.viewer.VideoViewAttacher$AnimatedZoomRunnable */
    /* loaded from: classes3.dex */
    public class AnimatedZoomRunnable implements Runnable {
        private final float mFocalX;
        private final float mFocalY;
        private final long mStartTime = System.currentTimeMillis();
        private final float mZoomEnd;
        private final float mZoomStart;

        public AnimatedZoomRunnable(float f, float f2, float f3, float f4) {
            this.mFocalX = f3;
            this.mFocalY = f4;
            this.mZoomStart = f;
            this.mZoomEnd = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            float interpolate = interpolate();
            float f = this.mZoomStart;
            VideoViewAttacher.this.onGestureListener.onScale((f + ((this.mZoomEnd - f) * interpolate)) / VideoViewAttacher.this.getScale(), this.mFocalX, this.mFocalY);
            if (interpolate < 1.0f) {
                Compat.postOnAnimation(VideoViewAttacher.this.mPreVideoView, this);
            }
        }

        private float interpolate() {
            return VideoViewAttacher.this.mInterpolator.getInterpolation(Math.min(1.0f, (((float) (System.currentTimeMillis() - this.mStartTime)) * 1.0f) / VideoViewAttacher.this.mZoomDuration));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.player.mvp.ui.widget.viewer.VideoViewAttacher$FlingRunnable */
    /* loaded from: classes3.dex */
    public class FlingRunnable implements Runnable {
        private int mCurrentX;
        private int mCurrentY;
        private final OverScroller mScroller;

        public FlingRunnable(Context context) {
            this.mScroller = new OverScroller(context);
        }

        public void cancelFling() {
            this.mScroller.forceFinished(true);
        }

        public void fling(int i, int i2, int i3, int i4) {
            int i5;
            int i6;
            int i7;
            int i8;
            RectF displayRect = VideoViewAttacher.this.getDisplayRect();
            if (displayRect != null) {
                int round = Math.round(-displayRect.left);
                float f = i;
                if (f < displayRect.width()) {
                    i5 = Math.round(displayRect.width() - f);
                    i6 = 0;
                } else {
                    i6 = round;
                    i5 = i6;
                }
                int round2 = Math.round(-displayRect.top);
                float f2 = i2;
                if (f2 < displayRect.height()) {
                    i7 = Math.round(displayRect.height() - f2);
                    i8 = 0;
                } else {
                    i8 = round2;
                    i7 = i8;
                }
                this.mCurrentX = round;
                this.mCurrentY = round2;
                if (round != i5 || round2 != i7) {
                    this.mScroller.fling(round, round2, i3, i4, i6, i5, i8, i7, 0, 0);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.mScroller.isFinished() && this.mScroller.computeScrollOffset()) {
                int currX = this.mScroller.getCurrX();
                int currY = this.mScroller.getCurrY();
                VideoViewAttacher.this.mSuppMatrix.postTranslate(this.mCurrentX - currX, this.mCurrentY - currY);
                VideoViewAttacher.this.checkAndDisplayMatrix();
                this.mCurrentX = currX;
                this.mCurrentY = currY;
                Compat.postOnAnimation(VideoViewAttacher.this.mPreVideoView, this);
            }
        }
    }
}
