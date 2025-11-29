package com.shizhefei.view.largeimage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.annotation.DrawableRes;
import android.support.p002v4.content.ContextCompat;
import android.support.p002v4.view.ViewCompat;
import android.support.p002v4.widget.ScrollerCompat;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import com.shizhefei.view.largeimage.BlockImageLoader;
import com.shizhefei.view.largeimage.factory.BitmapDecoderFactory;
import java.util.ArrayList;
import java.util.List;

public class LargeImageView extends View implements BlockImageLoader.OnImageLoadListener, ILargeImageView {
    private AccelerateInterpolator accelerateInterpolator;
    private CriticalScaleValueHook criticalScaleValueHook;
    private DecelerateInterpolator decelerateInterpolator;
    private List<BlockImageLoader.DrawData> drawDatas;
    private float fitScale;
    private final GestureDetector gestureDetector;
    private final BlockImageLoader imageBlockImageLoader;
    private Rect imageRect;
    private boolean isAttachedWindow;
    private Drawable mDrawable;
    private int mDrawableHeight;
    private int mDrawableWidth;
    private BitmapDecoderFactory mFactory;
    private int mLevel;
    private final int mMaximumVelocity;
    private final int mMinimumVelocity;
    private BlockImageLoader.OnImageLoadListener mOnImageLoadListener;
    private float mScale;
    private final ScrollerCompat mScroller;
    private float maxScale;
    private float minScale;
    private View.OnClickListener onClickListener;
    private OnDoubleClickListener onDoubleClickListener;
    private View.OnLongClickListener onLongClickListener;
    private ScaleGestureDetector.OnScaleGestureListener onScaleGestureListener;
    private final Paint paint;
    private final ScaleGestureDetector scaleGestureDetector;
    private ScaleHelper scaleHelper;
    private GestureDetector.SimpleOnGestureListener simpleOnGestureListener;

    public interface CriticalScaleValueHook {
        float getMaxScale(LargeImageView largeImageView, int i, int i2, float f);

        float getMinScale(LargeImageView largeImageView, int i, int i2, float f);
    }

    public interface OnDoubleClickListener {
        boolean onDoubleClick(LargeImageView largeImageView, MotionEvent motionEvent);
    }

    public LargeImageView(Context context) {
        this(context, null);
    }

    public LargeImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LargeImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mScale = 1.0f;
        this.drawDatas = new ArrayList();
        this.imageRect = new Rect();
        this.simpleOnGestureListener = new GestureDetector.SimpleOnGestureListener() {
            /* class com.shizhefei.view.largeimage.LargeImageView.C27532 */

            public void onShowPress(MotionEvent motionEvent) {
            }

            public boolean onDown(MotionEvent motionEvent) {
                if (LargeImageView.this.mScroller.isFinished()) {
                    return true;
                }
                LargeImageView.this.mScroller.abortAnimation();
                return true;
            }

            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                if (!LargeImageView.this.isEnabled()) {
                    return false;
                }
                if (LargeImageView.this.onClickListener == null || !LargeImageView.this.isClickable()) {
                    return true;
                }
                LargeImageView.this.onClickListener.onClick(LargeImageView.this);
                return true;
            }

            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (!LargeImageView.this.isEnabled()) {
                    return false;
                }
                LargeImageView largeImageView = LargeImageView.this;
                largeImageView.overScrollByCompat((int) f, (int) f2, largeImageView.getScrollX(), LargeImageView.this.getScrollY(), LargeImageView.this.getScrollRangeX(), LargeImageView.this.getScrollRangeY(), 0, 0, false);
                return true;
            }

            public void onLongPress(MotionEvent motionEvent) {
                if (LargeImageView.this.isEnabled() && LargeImageView.this.onLongClickListener != null && LargeImageView.this.isLongClickable()) {
                    LargeImageView.this.onLongClickListener.onLongClick(LargeImageView.this);
                }
            }

            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (!LargeImageView.this.isEnabled()) {
                    return false;
                }
                LargeImageView.this.fling((int) (-f), (int) (-f2));
                return true;
            }

            public boolean onDoubleTap(MotionEvent motionEvent) {
                if (!LargeImageView.this.isEnabled()) {
                    return false;
                }
                if (LargeImageView.this.onDoubleClickListener != null && LargeImageView.this.onDoubleClickListener.onDoubleClick(LargeImageView.this, motionEvent)) {
                    return true;
                }
                if (!LargeImageView.this.hasLoad()) {
                    return false;
                }
                float f = 2.0f;
                if (LargeImageView.this.fitScale >= 2.0f) {
                    if (LargeImageView.this.fitScale > LargeImageView.this.maxScale) {
                        f = LargeImageView.this.maxScale;
                    } else {
                        f = LargeImageView.this.fitScale;
                    }
                }
                float f2 = 1.0f;
                if (LargeImageView.this.mScale >= 1.0f && LargeImageView.this.mScale < f) {
                    f2 = f;
                }
                LargeImageView.this.smoothScale(f2, (int) motionEvent.getX(), (int) motionEvent.getY());
                return true;
            }
        };
        this.onScaleGestureListener = new ScaleGestureDetector.OnScaleGestureListener() {
            /* class com.shizhefei.view.largeimage.LargeImageView.ScaleGestureDetector$OnScaleGestureListenerC27543 */

            public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
                return true;
            }

            public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            }

            public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
                if (!LargeImageView.this.isEnabled() || !LargeImageView.this.hasLoad()) {
                    return false;
                }
                float scaleFactor = LargeImageView.this.mScale * scaleGestureDetector.getScaleFactor();
                if (scaleFactor > LargeImageView.this.maxScale) {
                    scaleFactor = LargeImageView.this.maxScale;
                } else if (scaleFactor < LargeImageView.this.minScale) {
                    scaleFactor = LargeImageView.this.minScale;
                }
                LargeImageView.this.setScale(scaleFactor, (int) scaleGestureDetector.getFocusX(), (int) scaleGestureDetector.getFocusY());
                return true;
            }
        };
        this.mScroller = ScrollerCompat.create(getContext(), null);
        this.scaleHelper = new ScaleHelper();
        setFocusable(true);
        setWillNotDraw(false);
        this.gestureDetector = new GestureDetector(context, this.simpleOnGestureListener);
        this.scaleGestureDetector = new ScaleGestureDetector(context, this.onScaleGestureListener);
        this.imageBlockImageLoader = new BlockImageLoader(context);
        this.imageBlockImageLoader.setOnImageLoadListener(this);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.mMinimumVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.paint = new Paint();
        this.paint.setColor(-7829368);
        this.paint.setAntiAlias(true);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.scaleGestureDetector.onTouchEvent(motionEvent);
        this.gestureDetector.onTouchEvent(motionEvent);
        return true;
    }

    public void computeScroll() {
        super.computeScroll();
        if (this.scaleHelper.computeScrollOffset()) {
            setScale(this.scaleHelper.getCurScale(), this.scaleHelper.getStartX(), this.scaleHelper.getStartY());
        }
        if (this.mScroller.computeScrollOffset()) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.mScroller.getCurrX();
            int currY = this.mScroller.getCurrY();
            if (!(scrollX == currX && scrollY == currY)) {
                int i = currX - scrollX;
                int i2 = currY - scrollY;
                overScrollByCompat(i, i2, scrollX, scrollY, getScrollRangeX(), getScrollRangeY(), 0, 0, false);
            }
            if (!this.mScroller.isFinished()) {
                notifyInvalidate();
            }
        }
    }

    public boolean canScrollHorizontally(int i) {
        if (i > 0) {
            return getScrollX() < getScrollRangeX();
        }
        if (getScrollX() <= 0 || getScrollRangeX() <= 0) {
            return false;
        }
        return true;
    }

    public boolean canScrollVertically(int i) {
        if (i > 0) {
            return getScrollY() < getScrollRangeY();
        }
        if (getScrollY() <= 0 || getScrollRangeY() <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.shizhefei.view.largeimage.ILargeImageView
    public void setOnImageLoadListener(BlockImageLoader.OnImageLoadListener onImageLoadListener) {
        this.mOnImageLoadListener = onImageLoadListener;
    }

    public void setOnLoadStateChangeListener(BlockImageLoader.OnLoadStateChangeListener onLoadStateChangeListener) {
        BlockImageLoader blockImageLoader = this.imageBlockImageLoader;
        if (blockImageLoader != null) {
            blockImageLoader.setOnLoadStateChangeListener(onLoadStateChangeListener);
        }
    }

    public BlockImageLoader.OnImageLoadListener getOnImageLoadListener() {
        return this.mOnImageLoadListener;
    }

    public void setImage(Bitmap bitmap) {
        setImageDrawable(new BitmapDrawable(getResources(), bitmap));
    }

    public void setImage(Drawable drawable) {
        setImageDrawable(drawable);
    }

    public void setImage(@DrawableRes int i) {
        setImageDrawable(ContextCompat.getDrawable(getContext(), i));
    }

    public void setImageDrawable(Drawable drawable) {
        this.mFactory = null;
        this.mScale = 1.0f;
        scrollTo(0, 0);
        if (this.mDrawable != drawable) {
            int i = this.mDrawableWidth;
            int i2 = this.mDrawableHeight;
            updateDrawable(drawable);
            onLoadImageSize(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            if (!(i == this.mDrawableWidth && i2 == this.mDrawableHeight)) {
                requestLayout();
            }
            notifyInvalidate();
        }
    }

    public void setImage(BitmapDecoderFactory bitmapDecoderFactory) {
        setImage(bitmapDecoderFactory, null);
    }

    public void setImage(BitmapDecoderFactory bitmapDecoderFactory, Drawable drawable) {
        this.mScale = 1.0f;
        this.mFactory = bitmapDecoderFactory;
        scrollTo(0, 0);
        updateDrawable(drawable);
        this.imageBlockImageLoader.setBitmapDecoderFactory(bitmapDecoderFactory);
        invalidate();
    }

    private void updateDrawable(Drawable drawable) {
        Drawable drawable2 = this.mDrawable;
        boolean z = false;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.mDrawable);
            if (this.isAttachedWindow) {
                this.mDrawable.setVisible(false, false);
            }
        }
        this.mDrawable = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (Build.VERSION.SDK_INT >= 23) {
                drawable.setLayoutDirection(getLayoutDirection());
            }
            if (drawable.isStateful()) {
                drawable.setState(getDrawableState());
            }
            if (this.isAttachedWindow) {
                if (getWindowVisibility() == 0 && isShown()) {
                    z = true;
                }
                drawable.setVisible(z, true);
            }
            drawable.setLevel(this.mLevel);
            this.mDrawableWidth = drawable.getIntrinsicWidth();
            this.mDrawableHeight = drawable.getIntrinsicHeight();
            return;
        }
        this.mDrawableHeight = -1;
        this.mDrawableWidth = -1;
    }

    public boolean hasLoad() {
        if (this.mDrawable != null) {
            return true;
        }
        if (this.mFactory != null) {
            return this.imageBlockImageLoader.hasLoad();
        }
        return false;
    }

    public int computeVerticalScrollRange() {
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        int contentHeight = getContentHeight();
        int scrollY = getScrollY();
        int max = Math.max(0, contentHeight - height);
        if (scrollY < 0) {
            return contentHeight - scrollY;
        }
        return scrollY > max ? contentHeight + (scrollY - max) : contentHeight;
    }

    public float getMinScale() {
        return this.minScale;
    }

    public float getMaxScale() {
        return this.maxScale;
    }

    public float getFitScale() {
        return this.fitScale;
    }

    public int getImageWidth() {
        if (this.mDrawable != null) {
            return this.mDrawableWidth;
        }
        if (this.mFactory == null || !hasLoad()) {
            return 0;
        }
        return this.mDrawableWidth;
    }

    public int getImageHeight() {
        if (this.mDrawable != null) {
            return this.mDrawableHeight;
        }
        if (this.mFactory == null || !hasLoad()) {
            return 0;
        }
        return this.mDrawableHeight;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private int getScrollRangeY() {
        return getContentHeight() - ((getHeight() - getPaddingBottom()) - getPaddingTop());
    }

    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    public int computeHorizontalScrollRange() {
        int width = (getWidth() - getPaddingRight()) - getPaddingLeft();
        int contentWidth = getContentWidth();
        int scrollX = getScrollX();
        int max = Math.max(0, contentWidth - width);
        if (scrollX < 0) {
            return contentWidth - scrollX;
        }
        return scrollX > max ? contentWidth + (scrollX - max) : contentWidth;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private int getScrollRangeX() {
        return getContentWidth() - ((getWidth() - getPaddingRight()) - getPaddingLeft());
    }

    private int getContentWidth() {
        if (hasLoad()) {
            return (int) (((float) getMeasuredWidth()) * this.mScale);
        }
        return 0;
    }

    private int getContentHeight() {
        if (!hasLoad() || getImageWidth() == 0) {
            return 0;
        }
        return (int) ((((((float) getMeasuredWidth()) * 1.0f) * ((float) getImageHeight())) / ((float) getImageWidth())) * this.mScale);
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (width != 0) {
            int contentWidth = getContentWidth();
            int contentHeight = getContentHeight();
            int i = width > contentWidth ? (width - contentWidth) / 2 : 0;
            int i2 = height > contentHeight ? (height - contentHeight) / 2 : 0;
            if (this.mFactory == null) {
                Drawable drawable = this.mDrawable;
                if (drawable != null) {
                    drawable.setBounds(i, i2, contentWidth + i, contentHeight + i2);
                    this.mDrawable.draw(canvas);
                    return;
                }
                return;
            }
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            float width2 = ((float) this.imageBlockImageLoader.getWidth()) / (this.mScale * ((float) getWidth()));
            this.imageRect.left = (int) Math.ceil((double) (((float) (scrollX - 0)) * width2));
            this.imageRect.top = (int) Math.ceil((double) (((float) (scrollY - 0)) * width2));
            this.imageRect.right = (int) Math.ceil((double) (((float) ((scrollX + width) - 0)) * width2));
            this.imageRect.bottom = (int) Math.ceil((double) (((float) ((scrollY + height) - 0)) * width2));
            int save = canvas.save();
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (this.mDrawable == null || !this.imageBlockImageLoader.hasLoad() || this.imageBlockImageLoader.getWidth() * this.imageBlockImageLoader.getHeight() > displayMetrics.widthPixels * displayMetrics.heightPixels) {
                this.imageBlockImageLoader.loadImageBlocks(this.drawDatas, width2, this.imageRect, width, height);
            }
            if (BlockImageLoader.DEBUG) {
                for (int i3 = 0; i3 < this.drawDatas.size(); i3++) {
                    BlockImageLoader.DrawData drawData = this.drawDatas.get(i3);
                    Rect rect = drawData.imageRect;
                    double d = (double) 0;
                    rect.left = ((int) (Math.ceil((double) (((float) rect.left) / width2)) + d)) + i;
                    rect.top = ((int) (Math.ceil((double) (((float) rect.top) / width2)) + d)) + i2;
                    rect.right = ((int) (Math.ceil((double) (((float) rect.right) / width2)) + d)) + i;
                    rect.bottom = ((int) (Math.ceil((double) (((float) rect.bottom) / width2)) + d)) + i2;
                    if (i3 == 0) {
                        canvas.drawRect(drawData.imageRect, this.paint);
                    } else {
                        rect.left += 3;
                        rect.top += 3;
                        rect.bottom -= 3;
                        rect.right -= 3;
                        canvas.drawBitmap(drawData.bitmap, drawData.srcRect, rect, (Paint) null);
                    }
                }
            } else if (this.drawDatas.isEmpty()) {
                Drawable drawable2 = this.mDrawable;
                if (drawable2 != null) {
                    drawable2.setBounds(i, i2, i + contentWidth, contentHeight + i2);
                    this.mDrawable.draw(canvas);
                }
            } else {
                for (BlockImageLoader.DrawData drawData2 : this.drawDatas) {
                    Rect rect2 = drawData2.imageRect;
                    double d2 = (double) 0;
                    rect2.left = ((int) (Math.ceil((double) (((float) rect2.left) / width2)) + d2)) + i;
                    rect2.top = ((int) (Math.ceil((double) (((float) rect2.top) / width2)) + d2)) + i2;
                    rect2.right = ((int) (Math.ceil((double) (((float) rect2.right) / width2)) + d2)) + i;
                    rect2.bottom = ((int) (Math.ceil((double) (((float) rect2.bottom) / width2)) + d2)) + i2;
                    canvas.drawBitmap(drawData2.bitmap, drawData2.srcRect, rect2, (Paint) null);
                }
            }
            canvas.restoreToCount(save);
        }
    }

    @Override // com.shizhefei.view.largeimage.BlockImageLoader.OnImageLoadListener
    public void onBlockImageLoadFinished() {
        notifyInvalidate();
        BlockImageLoader.OnImageLoadListener onImageLoadListener = this.mOnImageLoadListener;
        if (onImageLoadListener != null) {
            onImageLoadListener.onBlockImageLoadFinished();
        }
    }

    @Override // com.shizhefei.view.largeimage.BlockImageLoader.OnImageLoadListener
    public void onLoadImageSize(final int i, final int i2) {
        this.mDrawableWidth = i;
        this.mDrawableHeight = i2;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth == 0 || measuredHeight == 0) {
            post(new Runnable() {
                /* class com.shizhefei.view.largeimage.LargeImageView.RunnableC27521 */

                public void run() {
                    LargeImageView.this.initFitImageScale(i, i2);
                }
            });
        } else {
            initFitImageScale(i, i2);
        }
        notifyInvalidate();
        BlockImageLoader.OnImageLoadListener onImageLoadListener = this.mOnImageLoadListener;
        if (onImageLoadListener != null) {
            onImageLoadListener.onLoadImageSize(i, i2);
        }
    }

    @Override // com.shizhefei.view.largeimage.BlockImageLoader.OnImageLoadListener
    public void onLoadFail(Exception exc) {
        BlockImageLoader.OnImageLoadListener onImageLoadListener = this.mOnImageLoadListener;
        if (onImageLoadListener != null) {
            onImageLoadListener.onLoadFail(exc);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void initFitImageScale(int i, int i2) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (i > i2) {
            float f = (((float) i) * 1.0f) / ((float) measuredWidth);
            this.fitScale = (((float) measuredHeight) * f) / ((float) i2);
            this.maxScale = f * 4.0f;
            this.minScale = f / 4.0f;
            if (this.minScale > 1.0f) {
                this.minScale = 1.0f;
            }
        } else {
            this.fitScale = 1.0f;
            this.minScale = 0.25f;
            float f2 = (((float) i) * 1.0f) / ((float) measuredWidth);
            this.maxScale = f2;
            float f3 = (f2 * ((float) measuredHeight)) / ((float) i2);
            this.maxScale *= getContext().getResources().getDisplayMetrics().density;
            if (this.maxScale < 4.0f) {
                this.maxScale = 4.0f;
            }
            if (this.minScale > f3) {
                this.minScale = f3;
            }
        }
        CriticalScaleValueHook criticalScaleValueHook2 = this.criticalScaleValueHook;
        if (criticalScaleValueHook2 != null) {
            this.minScale = criticalScaleValueHook2.getMinScale(this, i, i2, this.minScale);
            this.maxScale = this.criticalScaleValueHook.getMaxScale(this, i, i2, this.maxScale);
        }
    }

    private void notifyInvalidate() {
        ViewCompat.postInvalidateOnAnimation(this);
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.isAttachedWindow = false;
        Drawable drawable = this.mDrawable;
        if (drawable != null) {
            drawable.setVisible(getVisibility() == 0, false);
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.isAttachedWindow = true;
        this.imageBlockImageLoader.stopLoad();
        Drawable drawable = this.mDrawable;
        if (drawable != null) {
            drawable.setVisible(false, false);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x001f  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0029  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:22:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x001c  */
    private boolean overScrollByCompat(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        boolean z2;
        boolean z3;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int i9 = i3 + i;
        int i10 = i4 + i2;
        int i11 = -i7;
        int i12 = i5 + i7;
        int i13 = -i8;
        int i14 = i6 + i8;
        if (i9 > i12) {
            i9 = i12;
        } else if (i9 < i11) {
            i9 = i11;
        } else {
            z2 = false;
            if (i10 <= i14) {
                i10 = i14;
            } else if (i10 < i13) {
                i10 = i13;
            } else {
                z3 = false;
                if (i9 < 0) {
                    i9 = 0;
                }
                if (i10 < 0) {
                    i10 = 0;
                }
                onOverScrolled(i9, i10, z2, z3);
                if (getScrollX() - scrollX != i && getScrollY() - scrollY != i2) {
                    return false;
                }
            }
            z3 = true;
            if (i9 < 0) {
            }
            if (i10 < 0) {
            }
            onOverScrolled(i9, i10, z2, z3);
            return getScrollX() - scrollX != i ? true : true;
        }
        z2 = true;
        if (i10 <= i14) {
        }
        z3 = true;
        if (i9 < 0) {
        }
        if (i10 < 0) {
        }
        onOverScrolled(i9, i10, z2, z3);
        if (getScrollX() - scrollX != i) {
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private boolean fling(int i, int i2) {
        int i3 = Math.abs(i) < this.mMinimumVelocity ? 0 : i;
        int i4 = Math.abs(i2) < this.mMinimumVelocity ? 0 : i2;
        int scrollY = getScrollY();
        int scrollX = getScrollX();
        if (!(((scrollY > 0 || i4 > 0) && (scrollY < getScrollRangeY() || i4 < 0)) || ((scrollX > 0 || i3 > 0) && (scrollX < getScrollRangeX() || i3 < 0)))) {
            return false;
        }
        int i5 = this.mMaximumVelocity;
        int max = Math.max(-i5, Math.min(i3, i5));
        int i6 = this.mMaximumVelocity;
        int max2 = Math.max(-i6, Math.min(i4, i6));
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        int width = (getWidth() - getPaddingRight()) - getPaddingLeft();
        this.mScroller.fling(getScrollX(), getScrollY(), max, max2, 0, Math.max(0, getContentWidth() - width), 0, Math.max(0, getContentHeight() - height), width / 2, height / 2);
        notifyInvalidate();
        return true;
    }

    /* access modifiers changed from: protected */
    public void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.scrollTo(i, i2);
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (hasLoad()) {
            initFitImageScale(this.mDrawableWidth, this.mDrawableHeight);
        }
    }

    public void setOnClickListener(View.OnClickListener onClickListener2) {
        super.setOnClickListener(onClickListener2);
        this.onClickListener = onClickListener2;
    }

    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener2) {
        super.setOnLongClickListener(onLongClickListener2);
        this.onLongClickListener = onLongClickListener2;
    }

    public void setCriticalScaleValueHook(CriticalScaleValueHook criticalScaleValueHook2) {
        this.criticalScaleValueHook = criticalScaleValueHook2;
    }

    public void smoothScale(float f, int i, int i2) {
        if (this.mScale > f) {
            if (this.accelerateInterpolator == null) {
                this.accelerateInterpolator = new AccelerateInterpolator();
            }
            this.scaleHelper.startScale(this.mScale, f, i, i2, this.accelerateInterpolator);
        } else {
            if (this.decelerateInterpolator == null) {
                this.decelerateInterpolator = new DecelerateInterpolator();
            }
            this.scaleHelper.startScale(this.mScale, f, i, i2, this.decelerateInterpolator);
        }
        notifyInvalidate();
    }

    public void setScale(float f) {
        setScale(f, getMeasuredWidth() >> 1, getMeasuredHeight() >> 1);
    }

    public float getScale() {
        return this.mScale;
    }

    public void setScale(float f, int i, int i2) {
        if (hasLoad()) {
            float f2 = this.mScale;
            this.mScale = f;
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            float f3 = (f / f2) - 1.0f;
            overScrollByCompat((int) (((float) (i + scrollX)) * f3), (int) (((float) (i2 + scrollY)) * f3), scrollX, scrollY, getScrollRangeX(), getScrollRangeY(), 0, 0, false);
            notifyInvalidate();
        }
    }

    public OnDoubleClickListener getOnDoubleClickListener() {
        return this.onDoubleClickListener;
    }

    public void setOnDoubleClickListener(OnDoubleClickListener onDoubleClickListener2) {
        this.onDoubleClickListener = onDoubleClickListener2;
    }
}
