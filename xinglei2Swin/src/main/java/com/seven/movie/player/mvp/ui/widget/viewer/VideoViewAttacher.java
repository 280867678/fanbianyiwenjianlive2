package com.seven.movie.player.mvp.ui.widget.viewer;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Matrix.ScaleToFit;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.GestureDetector;
import android.view.GestureDetector.OnDoubleTapListener;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnLayoutChangeListener;
import android.view.View.OnLongClickListener;
import android.view.View.OnTouchListener;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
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
import com.seven.movie.player.mvp.ui.widget.player.HVideoView;
import com.shuyu.gsyvideoplayer.render.GSYRenderView;

public class VideoViewAttacher implements OnTouchListener, OnLayoutChangeListener {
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
    private boolean isLongImage = false;
    public boolean isRightEnd = false;
    public boolean isTopEnd;
    public boolean isVertical;
    private boolean mAllowParentInterceptOnEdge = true;
    private final Matrix mBaseMatrix = new Matrix();
    private float mBaseRotation;
    private boolean mBlockParentIntercept = false;
    private FlingRunnable mCurrentFlingRunnable;
    private final RectF mDisplayRect = new RectF();
    private final Matrix mDrawMatrix = new Matrix();
    private GestureDetector mGestureDetector;
    private int mHorizontalScrollEdge = 2;
    private Interpolator mInterpolator = new AccelerateDecelerateInterpolator();
    private OnLongClickListener mLongClickListener;
    private OnMatrixChangedListener mMatrixChangeListener;
    private final float[] mMatrixValues = new float[9];
    private float mMaxScale = DEFAULT_MAX_SCALE;
    private float mMidScale = DEFAULT_MID_SCALE;
    private float mMinScale = DEFAULT_MIN_SCALE;
    private OnClickListener mOnClickListener;
    private OnViewDragListener mOnViewDragListener;
    private OnOutsidePhotoTapListener mOutsidePhotoTapListener;
    private OnPhotoTapListener mPhotoTapListener;
    private PreVideoView mPreVideoView;
    private OnScaleChangedListener mScaleChangeListener;
    private CustomGestureDetector mScaleDragDetector;
    private ScaleType mScaleType = ScaleType.FIT_CENTER;
    private OnSingleFlingListener mSingleFlingListener;
    private final Matrix mSuppMatrix = new Matrix();
    private int mVerticalScrollEdge = 2;
    private OnViewTapListener mViewTapListener;
    private int mZoomDuration = DEFAULT_ZOOM_DURATION;
    private boolean mZoomEnabled = true;
    private OnGestureListener onGestureListener = new OnGestureListener() {
        public void onDrag(float f, float f2) {
            if (!VideoViewAttacher.this.mScaleDragDetector.isScaling()) {
                if (VideoViewAttacher.this.mOnViewDragListener != null) {
                    VideoViewAttacher.this.mOnViewDragListener.onDrag(f, f2);
                }
                VideoViewAttacher.this.mSuppMatrix.postTranslate(f, f2);
                VideoViewAttacher.this.checkAndDisplayMatrix();
                VideoViewAttacher videoViewAttacher = VideoViewAttacher.this;
                boolean z = videoViewAttacher.mVerticalScrollEdge == 0 && VideoViewAttacher.this.getScale() != 1.0f;
                videoViewAttacher.isTopEnd = z;
                videoViewAttacher = VideoViewAttacher.this;
                z = videoViewAttacher.mVerticalScrollEdge == 1 && VideoViewAttacher.this.getScale() != 1.0f;
                videoViewAttacher.isBottomEnd = z;
                videoViewAttacher = VideoViewAttacher.this;
                z = videoViewAttacher.mHorizontalScrollEdge == 0 && VideoViewAttacher.this.getScale() != 1.0f;
                videoViewAttacher.isLeftEnd = z;
                videoViewAttacher = VideoViewAttacher.this;
                z = videoViewAttacher.mHorizontalScrollEdge == 1 && VideoViewAttacher.this.getScale() != 1.0f;
                videoViewAttacher.isRightEnd = z;
                ViewParent parent = VideoViewAttacher.this.mPreVideoView.getParent();
                if (parent != null) {
                    if (!VideoViewAttacher.this.mAllowParentInterceptOnEdge || VideoViewAttacher.this.mScaleDragDetector.isScaling() || VideoViewAttacher.this.mBlockParentIntercept) {
                        if (VideoViewAttacher.this.mHorizontalScrollEdge != 2.8E-45f || VideoViewAttacher.this.isLongImage == null || VideoViewAttacher.this.isHorizontal == null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        } else {
                            parent.requestDisallowInterceptTouchEvent(false);
                        }
                    } else if ((VideoViewAttacher.this.mHorizontalScrollEdge != 2 || VideoViewAttacher.this.isLongImage) && (!(VideoViewAttacher.this.mHorizontalScrollEdge == 0 && f >= 0.0f && VideoViewAttacher.this.isHorizontal) && (VideoViewAttacher.this.mHorizontalScrollEdge != 1 || f > -0.0f || VideoViewAttacher.this.isHorizontal == null))) {
                        if (VideoViewAttacher.this.mVerticalScrollEdge != 2.8E-45f || VideoViewAttacher.this.isVertical == null) {
                            f = VideoViewAttacher.this;
                            if (!f.isTopEnd || f2 <= 0.0f || f.isVertical == null) {
                                f = VideoViewAttacher.this;
                                if (!f.isBottomEnd || f2 >= 0.0f || f.isVertical == null) {
                                    if (VideoViewAttacher.this.isLongImage != null && ((VideoViewAttacher.this.mVerticalScrollEdge == null && f2 > 0.0f && VideoViewAttacher.this.isVertical != null) || (VideoViewAttacher.this.mVerticalScrollEdge == Float.MIN_VALUE && f2 < 0.0f && VideoViewAttacher.this.isVertical != null))) {
                                        parent.requestDisallowInterceptTouchEvent(false);
                                    }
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

        public void onFling(float f, float f2, float f3, float f4) {
            f = VideoViewAttacher.this;
            f.mCurrentFlingRunnable = new FlingRunnable(f.mPreVideoView.getContext());
            VideoViewAttacher.this.mCurrentFlingRunnable.fling(VideoViewAttacher.this.mPreVideoView.getWidth(), VideoViewAttacher.this.mPreVideoView.getHeight(), (int) f3, (int) f4);
            VideoViewAttacher.this.mPreVideoView.post(VideoViewAttacher.this.mCurrentFlingRunnable);
        }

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
    float x;
    float y;

    /* renamed from: com.seven.movie.player.mvp.ui.widget.viewer.VideoViewAttacher$4 */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$android$widget$ImageView$ScaleType = new int[ScaleType.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r0 = android.widget.ImageView.ScaleType.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$android$widget$ImageView$ScaleType = r0;
            r0 = $SwitchMap$android$widget$ImageView$ScaleType;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = android.widget.ImageView.ScaleType.FIT_CENTER;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$android$widget$ImageView$ScaleType;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = android.widget.ImageView.ScaleType.FIT_START;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$android$widget$ImageView$ScaleType;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = android.widget.ImageView.ScaleType.FIT_END;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$android$widget$ImageView$ScaleType;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = android.widget.ImageView.ScaleType.FIT_XY;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.player.mvp.ui.widget.viewer.VideoViewAttacher.4.<clinit>():void");
        }
    }

    private class AnimatedZoomRunnable implements Runnable {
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

        public void run() {
            float interpolate = interpolate();
            float f = this.mZoomStart;
            VideoViewAttacher.this.onGestureListener.onScale((f + ((this.mZoomEnd - f) * interpolate)) / VideoViewAttacher.this.getScale(), this.mFocalX, this.mFocalY);
            if (interpolate < 1.0f) {
                Compat.postOnAnimation(VideoViewAttacher.this.mPreVideoView, this);
            }
        }

        private float interpolate() {
            return VideoViewAttacher.this.mInterpolator.getInterpolation(Math.min(1.0f, (((float) (System.currentTimeMillis() - this.mStartTime)) * 1.0f) / ((float) VideoViewAttacher.this.mZoomDuration)));
        }
    }

    private class FlingRunnable implements Runnable {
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
            RectF displayRect = VideoViewAttacher.this.getDisplayRect();
            if (displayRect != null) {
                int round;
                int i5;
                int round2;
                int i6;
                int round3 = Math.round(-displayRect.left);
                float f = (float) i;
                if (f < displayRect.width()) {
                    round = Math.round(displayRect.width() - f);
                    i5 = 0;
                } else {
                    i5 = round3;
                    round = i5;
                }
                int round4 = Math.round(-displayRect.top);
                float f2 = (float) i2;
                if (f2 < displayRect.height()) {
                    round2 = Math.round(displayRect.height() - f2);
                    i6 = 0;
                } else {
                    i6 = round4;
                    round2 = i6;
                }
                r0.mCurrentX = round3;
                r0.mCurrentY = round4;
                if (!(round3 == round && round4 == round2)) {
                    r0.mScroller.fling(round3, round4, i3, i4, i5, round, i6, round2, 0, 0);
                }
            }
        }

        public void run() {
            if (!this.mScroller.isFinished() && this.mScroller.computeScrollOffset()) {
                int currX = this.mScroller.getCurrX();
                int currY = this.mScroller.getCurrY();
                VideoViewAttacher.this.mSuppMatrix.postTranslate((float) (this.mCurrentX - currX), (float) (this.mCurrentY - currY));
                VideoViewAttacher.this.checkAndDisplayMatrix();
                this.mCurrentX = currX;
                this.mCurrentY = currY;
                Compat.postOnAnimation(VideoViewAttacher.this.mPreVideoView, this);
            }
        }
    }

    public VideoViewAttacher(PreVideoView preVideoView) {
        this.mPreVideoView = preVideoView;
        this.mPreVideoView.setOnTouchListener(this);
        this.mPreVideoView.addOnLayoutChangeListener(this);
        if (this.mPreVideoView.isInEditMode() == null) {
            this.mBaseRotation = null;
            this.mScaleDragDetector = new CustomGestureDetector(this.mPreVideoView.getContext(), this.onGestureListener);
            this.mGestureDetector = new GestureDetector(this.mPreVideoView.getContext(), new SimpleOnGestureListener() {
                public void onLongPress(MotionEvent motionEvent) {
                    if (VideoViewAttacher.this.mLongClickListener != null) {
                        VideoViewAttacher.this.mLongClickListener.onLongClick(VideoViewAttacher.this.mPreVideoView);
                    }
                }

                public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                    if (VideoViewAttacher.this.mSingleFlingListener != null && VideoViewAttacher.this.getScale() <= VideoViewAttacher.DEFAULT_MIN_SCALE && motionEvent.getPointerCount() <= VideoViewAttacher.SINGLE_TOUCH) {
                        if (motionEvent2.getPointerCount() <= VideoViewAttacher.SINGLE_TOUCH) {
                            return VideoViewAttacher.this.mSingleFlingListener.onFling(motionEvent, motionEvent2, f, f2);
                        }
                    }
                    return false;
                }
            });
            this.mGestureDetector.setOnDoubleTapListener(new OnDoubleTapListener() {
                public boolean onDoubleTapEvent(MotionEvent motionEvent) {
                    return true;
                }

                public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                    if (VideoViewAttacher.this.mOnClickListener != null) {
                        VideoViewAttacher.this.mOnClickListener.onClick(VideoViewAttacher.this.mPreVideoView);
                    }
                    RectF displayRect = VideoViewAttacher.this.getDisplayRect();
                    float x = motionEvent.getX();
                    motionEvent = motionEvent.getY();
                    if (VideoViewAttacher.this.mViewTapListener != null) {
                        VideoViewAttacher.this.mViewTapListener.onViewTap(VideoViewAttacher.this.mPreVideoView, x, motionEvent);
                    }
                    if (displayRect != null) {
                        if (displayRect.contains(x, motionEvent) != null) {
                            motionEvent = displayRect.left;
                            displayRect.width();
                            motionEvent = displayRect.top;
                            displayRect.height();
                            VideoViewAttacher.this.mPhotoTapListener;
                            return true;
                        }
                        VideoViewAttacher.this.mOutsidePhotoTapListener;
                    }
                    return null;
                }

                public boolean onDoubleTap(android.view.MotionEvent r5) {
                    /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
                    /*
                    r4 = this;
                    r0 = 1;
                    r1 = com.seven.movie.player.mvp.ui.widget.viewer.VideoViewAttacher.this;	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                    r1 = r1.getScale();	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                    r2 = r5.getX();	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                    r5 = r5.getY();	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                    r3 = com.seven.movie.player.mvp.ui.widget.viewer.VideoViewAttacher.this;	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                    r3 = r3.getMediumScale();	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                    r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1));	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                    if (r3 >= 0) goto L_0x0025;	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                L_0x0019:
                    r1 = com.seven.movie.player.mvp.ui.widget.viewer.VideoViewAttacher.this;	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                    r3 = com.seven.movie.player.mvp.ui.widget.viewer.VideoViewAttacher.this;	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                    r3 = r3.getMediumScale();	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                    r1.setScale(r3, r2, r5, r0);	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                    goto L_0x0050;	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                L_0x0025:
                    r3 = com.seven.movie.player.mvp.ui.widget.viewer.VideoViewAttacher.this;	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                    r3 = r3.getMediumScale();	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                    r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1));	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                    if (r3 < 0) goto L_0x0045;	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                L_0x002f:
                    r3 = com.seven.movie.player.mvp.ui.widget.viewer.VideoViewAttacher.this;	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                    r3 = r3.getMaximumScale();	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                    r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1));	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                    if (r1 >= 0) goto L_0x0045;	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                L_0x0039:
                    r1 = com.seven.movie.player.mvp.ui.widget.viewer.VideoViewAttacher.this;	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                    r3 = com.seven.movie.player.mvp.ui.widget.viewer.VideoViewAttacher.this;	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                    r3 = r3.getMaximumScale();	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                    r1.setScale(r3, r2, r5, r0);	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                    goto L_0x0050;	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                L_0x0045:
                    r1 = com.seven.movie.player.mvp.ui.widget.viewer.VideoViewAttacher.this;	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                    r3 = com.seven.movie.player.mvp.ui.widget.viewer.VideoViewAttacher.this;	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                    r3 = r3.getMinimumScale();	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                    r1.setScale(r3, r2, r5, r0);	 Catch:{ ArrayIndexOutOfBoundsException -> 0x0050 }
                L_0x0050:
                    return r0;
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.player.mvp.ui.widget.viewer.VideoViewAttacher.3.onDoubleTap(android.view.MotionEvent):boolean");
                }
            });
        }
    }

    public void setOnDoubleTapListener(OnDoubleTapListener onDoubleTapListener) {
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
        return (float) Math.sqrt((double) (((float) Math.pow((double) getValue(this.mSuppMatrix, 0), 2.0d)) + ((float) Math.pow((double) getValue(this.mSuppMatrix, 3), 2.0d))));
    }

    public ScaleType getScaleType() {
        return this.mScaleType;
    }

    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
            updateBaseMatrix(null);
        }
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z = false;
        if (!this.mZoomEnabled || !Util.hasDrawable((ImageView) view)) {
            return false;
        }
        boolean z2;
        CustomGestureDetector customGestureDetector;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    view = Math.abs(motionEvent.getX() - this.x);
                    float abs = Math.abs(motionEvent.getY() - this.y);
                    if (this.isLongImage) {
                        this.isVertical = abs > view;
                        this.isHorizontal = view > abs * 2.0f ? true : null;
                    } else {
                        z2 = ((double) getScale()) != 1.0d && abs > view;
                        this.isVertical = z2;
                        view = (((double) getScale()) == 1.0d || view <= abs * 2.0f) ? null : true;
                        this.isHorizontal = view;
                    }
                } else if (action != 3) {
                }
            }
            this.isTopEnd = false;
            RectF displayRect;
            if (getScale() < this.mMinScale) {
                displayRect = getDisplayRect();
                if (displayRect != null) {
                    view.post(new AnimatedZoomRunnable(getScale(), this.mMinScale, displayRect.centerX(), displayRect.centerY()));
                }
            } else if (getScale() > this.mMaxScale) {
                displayRect = getDisplayRect();
                if (displayRect != null) {
                    view.post(new AnimatedZoomRunnable(getScale(), this.mMaxScale, displayRect.centerX(), displayRect.centerY()));
                }
            }
            view = true;
            customGestureDetector = this.mScaleDragDetector;
            if (customGestureDetector == null) {
                view = customGestureDetector.isScaling();
                boolean isDragging = this.mScaleDragDetector.isDragging();
                z2 = this.mScaleDragDetector.onTouchEvent(motionEvent);
                view = (view == null || this.mScaleDragDetector.isScaling() != null) ? null : true;
                Object obj = (isDragging || this.mScaleDragDetector.isDragging()) ? null : 1;
                if (!(view == null || obj == null)) {
                    z = true;
                }
                this.mBlockParentIntercept = z;
                z = z2;
            } else {
                z = view;
            }
            view = this.mGestureDetector;
            return (view == null || view.onTouchEvent(motionEvent) == null) ? z : true;
        } else {
            this.x = motionEvent.getX();
            this.y = motionEvent.getY();
            view = view.getParent();
            cancelFling();
            if (view != null) {
                view.requestDisallowInterceptTouchEvent(true);
            }
        }
        view = null;
        customGestureDetector = this.mScaleDragDetector;
        if (customGestureDetector == null) {
            z = view;
        } else {
            view = customGestureDetector.isScaling();
            boolean isDragging2 = this.mScaleDragDetector.isDragging();
            z2 = this.mScaleDragDetector.onTouchEvent(motionEvent);
            if (view == null) {
            }
            if (!isDragging2) {
            }
            z = true;
            this.mBlockParentIntercept = z;
            z = z2;
        }
        view = this.mGestureDetector;
        if (view == null) {
            return z;
        }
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

    public void setOnLongClickListener(OnLongClickListener onLongClickListener) {
        this.mLongClickListener = onLongClickListener;
    }

    public void setOnClickListener(OnClickListener onClickListener) {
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
        setScale(f, (float) (this.mPreVideoView.getRight() / 2), (float) (this.mPreVideoView.getBottom() / 2), z);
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

    public void setScaleType(ScaleType scaleType) {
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
        if (this.mMatrixChangeListener != null) {
            matrix = getDisplayRect(matrix);
            if (matrix != null) {
                this.mMatrixChangeListener.onMatrixChanged(matrix);
            }
        }
    }

    private void checkAndDisplayMatrix() {
        if (checkMatrixBounds()) {
            setImageViewMatrix(getDrawMatrix());
        }
    }

    private RectF getDisplayRect(Matrix matrix) {
        GSYRenderView renderProxy = this.mPreVideoView.getRenderProxy();
        if (renderProxy == null) {
            return null;
        }
        this.mDisplayRect.set(0.0f, 0.0f, (float) renderProxy.getWidth(), (float) renderProxy.getHeight());
        matrix.mapRect(this.mDisplayRect);
        return this.mDisplayRect;
    }

    private void updateBaseMatrix(Drawable drawable) {
        drawable = (float) getVideoViewWidth(this.mPreVideoView);
        float videoViewHeight = (float) getVideoViewHeight(this.mPreVideoView);
        int i = (int) drawable;
        int i2 = (int) videoViewHeight;
        this.mBaseMatrix.reset();
        float f = (float) i;
        float f2 = drawable / f;
        float f3 = (float) i2;
        float f4 = videoViewHeight / f3;
        ScaleType scaleType = this.mScaleType;
        if (scaleType == ScaleType.CENTER) {
            this.mBaseMatrix.postTranslate((drawable - f) / 1073741824, (videoViewHeight - f3) / 2.0f);
        } else if (scaleType == ScaleType.CENTER_CROP) {
            f2 = Math.max(f2, f4);
            this.mBaseMatrix.postScale(f2, f2);
            this.mBaseMatrix.postTranslate((drawable - (f * f2)) / 1073741824, (videoViewHeight - (f3 * f2)) / 2.0f);
        } else if (scaleType == ScaleType.CENTER_INSIDE) {
            f2 = Math.min(1.0f, Math.min(f2, f4));
            this.mBaseMatrix.postScale(f2, f2);
            this.mBaseMatrix.postTranslate((drawable - (f * f2)) / 1073741824, (videoViewHeight - (f3 * f2)) / 2.0f);
        } else {
            RectF rectF = new RectF(0.0f, 0.0f, f, f3);
            RectF rectF2 = new RectF(0.0f, 0.0f, drawable, videoViewHeight);
            if (((int) this.mBaseRotation) % 180 != 0) {
                rectF = new RectF(0.0f, 0.0f, f3, f);
            }
            int i3 = AnonymousClass4.$SwitchMap$android$widget$ImageView$ScaleType[this.mScaleType.ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    this.mBaseMatrix.setRectToRect(rectF, rectF2, ScaleToFit.START);
                } else if (i3 == 3) {
                    this.mBaseMatrix.setRectToRect(rectF, rectF2, ScaleToFit.END);
                } else if (i3 == 4) {
                    this.mBaseMatrix.setRectToRect(rectF, rectF2, ScaleToFit.FILL);
                }
            } else if (f3 <= videoViewHeight || (f3 * 1.0f) / f <= (videoViewHeight * 1.0f) / drawable) {
                this.mBaseMatrix.setRectToRect(rectF, rectF2, ScaleToFit.CENTER);
            } else {
                this.isLongImage = true;
                this.mBaseMatrix.setRectToRect(rectF, new RectF(0.0f, 0.0f, drawable, f3 * f2), ScaleToFit.START);
            }
        }
        resetMatrix();
    }

    private boolean checkMatrixBounds() {
        RectF displayRect = getDisplayRect(getDrawMatrix());
        if (displayRect == null) {
            return false;
        }
        float height = displayRect.height();
        float width = displayRect.width();
        float videoViewHeight = (float) getVideoViewHeight(this.mPreVideoView);
        float f = 0.0f;
        if (height > videoViewHeight || displayRect.top < 0.0f) {
            height = displayRect.top;
            if (height >= 0.0f) {
                this.mVerticalScrollEdge = 0;
                height = -height;
            } else {
                height = displayRect.bottom;
                if (height <= videoViewHeight) {
                    this.mVerticalScrollEdge = 1;
                    height = videoViewHeight - height;
                } else {
                    this.mVerticalScrollEdge = -1;
                    height = 0.0f;
                }
            }
        } else {
            int i = AnonymousClass4.$SwitchMap$android$widget$ImageView$ScaleType[this.mScaleType.ordinal()];
            if (i != 2) {
                if (i != 3) {
                    videoViewHeight = (videoViewHeight - height) / 2.0f;
                    height = displayRect.top;
                } else {
                    videoViewHeight -= height;
                    height = displayRect.top;
                }
                videoViewHeight -= height;
            } else {
                videoViewHeight = -displayRect.top;
            }
            this.mVerticalScrollEdge = 2;
            height = videoViewHeight;
        }
        videoViewHeight = (float) getVideoViewWidth(this.mPreVideoView);
        float f2;
        if (width > videoViewHeight || displayRect.left < 0.0f) {
            width = displayRect.left;
            if (width >= 0.0f) {
                this.mHorizontalScrollEdge = 0;
                f = -width;
            } else {
                f2 = displayRect.right;
                if (f2 <= videoViewHeight) {
                    f = videoViewHeight - f2;
                    this.mHorizontalScrollEdge = 1;
                } else {
                    this.mHorizontalScrollEdge = -1;
                }
            }
        } else {
            int i2 = AnonymousClass4.$SwitchMap$android$widget$ImageView$ScaleType[this.mScaleType.ordinal()];
            if (i2 != 2) {
                if (i2 != 3) {
                    videoViewHeight = (videoViewHeight - width) / 2.0f;
                    f2 = displayRect.left;
                } else {
                    videoViewHeight -= width;
                    f2 = displayRect.left;
                }
                f = videoViewHeight - f2;
            } else {
                f = -displayRect.left;
            }
            this.mHorizontalScrollEdge = 2;
        }
        this.mSuppMatrix.postTranslate(f, height);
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
}
