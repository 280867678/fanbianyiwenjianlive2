package com.slzhibo.library.ui.view.widget.guideview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewGroup;
import android.view.WindowManager;

public class MaskView extends ViewGroup {
    private boolean ignoreRepadding;
    private Bitmap mBitmap;
    private Paint mBitmapPaint;
    private int mChangedHeight;
    private final RectF mChildTmpRect;
    private int mCorner;
    private Paint mEraser;
    private Bitmap mEraserBitmap;
    private Canvas mEraserCanvas;
    private boolean mFirstFlag;
    private final Paint mFullingPaint;
    private int mInitHeight;
    private final RectF mOverlayRect;
    private boolean mOverlayTarget;
    private int mPadding;
    private int mPaddingBottom;
    private int mPaddingLeft;
    private int mPaddingRight;
    private int mPaddingTop;
    private int mStyle;
    private final RectF mTargetRect;
    private PorterDuffXfermode mXfermode;

    static class LayoutParams extends android.view.ViewGroup.LayoutParams {
        public static final int ANCHOR_BOTTOM = 4;
        public static final int ANCHOR_LEFT = 1;
        public static final int ANCHOR_OVER = 5;
        public static final int ANCHOR_RIGHT = 3;
        public static final int ANCHOR_TOP = 2;
        public static final int PARENT_CENTER = 32;
        public static final int PARENT_END = 48;
        public static final int PARENT_START = 16;
        public int offsetX = 0;
        public int offsetY = 0;
        public int targetAnchor = 4;
        public int targetParentPosition = 32;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }

        public LayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public MaskView(Context context) {
        this(context, null, 0);
    }

    public MaskView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaskView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mTargetRect = new RectF();
        this.mOverlayRect = new RectF();
        this.mChildTmpRect = new RectF();
        this.mPadding = 0;
        this.mPaddingLeft = 0;
        this.mPaddingTop = 0;
        this.mPaddingRight = 0;
        this.mPaddingBottom = 0;
        this.mOverlayTarget = false;
        this.mCorner = 0;
        this.mStyle = 0;
        this.mChangedHeight = 0;
        this.mFirstFlag = true;
        setWillNotDraw(false);
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        i = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(i);
        context = i.widthPixels;
        i = i.heightPixels;
        this.mOverlayRect.set(0.0f, 0.0f, (float) context, (float) i);
        this.mEraserBitmap = Bitmap.createBitmap(context, i, Config.ARGB_8888);
        this.mEraserCanvas = new Canvas(this.mEraserBitmap);
        this.mFullingPaint = new Paint();
        this.mEraser = new Paint();
        this.mEraser.setColor(-1);
        this.mEraser.setXfermode(new PorterDuffXfermode(Mode.CLEAR));
        this.mEraser.setFlags(1);
        this.mXfermode = new PorterDuffXfermode(Mode.DST_OUT);
        this.mBitmapPaint = new Paint();
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            clearFocus();
            this.mEraserCanvas.setBitmap(null);
            this.mEraserBitmap = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = MeasureSpec.getSize(i);
        int size2 = MeasureSpec.getSize(i2);
        int i3 = 0;
        if (this.mFirstFlag) {
            this.mInitHeight = size2;
            this.mFirstFlag = false;
        }
        int i4 = this.mInitHeight;
        if (i4 > size2) {
            this.mChangedHeight = size2 - i4;
        } else if (i4 < size2) {
            this.mChangedHeight = size2 - i4;
        } else {
            this.mChangedHeight = 0;
        }
        setMeasuredDimension(size, size2);
        this.mOverlayRect.set(0.0f, 0.0f, (float) size, (float) size2);
        resetOutPath();
        size = getChildCount();
        while (i3 < size) {
            View childAt = getChildAt(i3);
            if (childAt != null) {
                measureChild(childAt, i, i2);
            }
            i3++;
        }
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        z = getChildCount();
        i = getResources().getDisplayMetrics().density;
        for (boolean z2 = false; z2 < z; z2++) {
            i3 = getChildAt(z2);
            if (i3 != 0) {
                LayoutParams layoutParams = (LayoutParams) i3.getLayoutParams();
                if (layoutParams != null) {
                    int i5 = layoutParams.targetAnchor;
                    RectF rectF;
                    if (i5 == 1) {
                        rectF = this.mChildTmpRect;
                        rectF.right = this.mTargetRect.left;
                        rectF.left = rectF.right - ((float) i3.getMeasuredWidth());
                        verticalChildPositionLayout(i3, this.mChildTmpRect, layoutParams.targetParentPosition);
                    } else if (i5 == 2) {
                        rectF = this.mChildTmpRect;
                        rectF.bottom = this.mTargetRect.top;
                        rectF.top = rectF.bottom - ((float) i3.getMeasuredHeight());
                        horizontalChildPositionLayout(i3, this.mChildTmpRect, layoutParams.targetParentPosition);
                    } else if (i5 == 3) {
                        rectF = this.mChildTmpRect;
                        rectF.left = this.mTargetRect.right;
                        rectF.right = rectF.left + ((float) i3.getMeasuredWidth());
                        verticalChildPositionLayout(i3, this.mChildTmpRect, layoutParams.targetParentPosition);
                    } else if (i5 == 4) {
                        rectF = this.mChildTmpRect;
                        rectF.top = this.mTargetRect.bottom;
                        rectF.bottom = rectF.top + ((float) i3.getMeasuredHeight());
                        horizontalChildPositionLayout(i3, this.mChildTmpRect, layoutParams.targetParentPosition);
                    } else if (i5 == 5) {
                        this.mChildTmpRect.left = (float) ((((int) this.mTargetRect.width()) - i3.getMeasuredWidth()) >> 1);
                        this.mChildTmpRect.top = (float) ((((int) this.mTargetRect.height()) - i3.getMeasuredHeight()) >> 1);
                        this.mChildTmpRect.right = (float) ((((int) this.mTargetRect.width()) + i3.getMeasuredWidth()) >> 1);
                        this.mChildTmpRect.bottom = (float) ((((int) this.mTargetRect.height()) + i3.getMeasuredHeight()) >> 1);
                        rectF = this.mChildTmpRect;
                        RectF rectF2 = this.mTargetRect;
                        rectF.offset(rectF2.left, rectF2.top);
                    }
                    this.mChildTmpRect.offset((float) ((int) ((((float) layoutParams.offsetX) * i) + 0.5f)), (float) ((int) ((((float) layoutParams.offsetY) * i) + 1056964608)));
                    i4 = this.mChildTmpRect;
                    i3.layout((int) i4.left, (int) i4.top, (int) i4.right, (int) i4.bottom);
                }
            }
        }
    }

    private void horizontalChildPositionLayout(View view, RectF rectF, int i) {
        if (i == 16) {
            rectF.left = this.mTargetRect.left;
            rectF.right = rectF.left + ((float) view.getMeasuredWidth());
        } else if (i == 32) {
            rectF.left = (this.mTargetRect.width() - ((float) view.getMeasuredWidth())) / 1073741824;
            rectF.right = (this.mTargetRect.width() + ((float) view.getMeasuredWidth())) / 1073741824;
            rectF.offset(this.mTargetRect.left, 0);
        } else if (i == 48) {
            rectF.right = this.mTargetRect.right;
            rectF.left = rectF.right - ((float) view.getMeasuredWidth());
        }
    }

    private void verticalChildPositionLayout(View view, RectF rectF, int i) {
        if (i == 16) {
            rectF.top = this.mTargetRect.top;
            rectF.bottom = rectF.top + ((float) view.getMeasuredHeight());
        } else if (i == 32) {
            rectF.top = (this.mTargetRect.width() - ((float) view.getMeasuredHeight())) / 1073741824;
            rectF.bottom = (this.mTargetRect.width() + ((float) view.getMeasuredHeight())) / 1073741824;
            rectF.offset(null, this.mTargetRect.top);
        } else if (i == 48) {
            i = this.mTargetRect;
            rectF.bottom = i.bottom;
            rectF.top = i.bottom - ((float) view.getMeasuredHeight());
        }
    }

    private void resetOutPath() {
        resetPadding();
    }

    private void resetPadding() {
        if (!this.ignoreRepadding) {
            RectF rectF;
            int i = this.mPadding;
            if (i != 0 && this.mPaddingLeft == 0) {
                rectF = this.mTargetRect;
                rectF.left -= (float) i;
            }
            i = this.mPadding;
            if (i != 0 && this.mPaddingTop == 0) {
                rectF = this.mTargetRect;
                rectF.top -= (float) i;
            }
            i = this.mPadding;
            if (i != 0 && this.mPaddingRight == 0) {
                rectF = this.mTargetRect;
                rectF.right += (float) i;
            }
            i = this.mPadding;
            if (i != 0 && this.mPaddingBottom == 0) {
                rectF = this.mTargetRect;
                rectF.bottom += (float) i;
            }
            i = this.mPaddingLeft;
            if (i != 0) {
                rectF = this.mTargetRect;
                rectF.left -= (float) i;
            }
            i = this.mPaddingTop;
            if (i != 0) {
                rectF = this.mTargetRect;
                rectF.top -= (float) i;
            }
            i = this.mPaddingRight;
            if (i != 0) {
                rectF = this.mTargetRect;
                rectF.right += (float) i;
            }
            i = this.mPaddingBottom;
            if (i != 0) {
                rectF = this.mTargetRect;
                rectF.bottom += (float) i;
            }
            this.ignoreRepadding = true;
        }
    }

    protected LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    protected void dispatchDraw(android.graphics.Canvas r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = r4.getDrawingTime();
        r2 = 0;
    L_0x0005:
        r3 = r4.getChildCount();	 Catch:{ NullPointerException -> 0x0015 }
        if (r2 >= r3) goto L_0x0015;	 Catch:{ NullPointerException -> 0x0015 }
    L_0x000b:
        r3 = r4.getChildAt(r2);	 Catch:{ NullPointerException -> 0x0015 }
        r4.drawChild(r5, r3, r0);	 Catch:{ NullPointerException -> 0x0015 }
        r2 = r2 + 1;
        goto L_0x0005;
    L_0x0015:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.guideview.MaskView.dispatchDraw(android.graphics.Canvas):void");
    }

    protected void onDraw(Canvas canvas) {
        RectF rectF;
        super.onDraw(canvas);
        int i = this.mChangedHeight;
        if (i != 0) {
            this.mTargetRect.offset(0.0f, (float) i);
            this.mInitHeight += this.mChangedHeight;
            this.mChangedHeight = 0;
        }
        this.mEraserBitmap.eraseColor(0);
        this.mEraserCanvas.drawColor(this.mFullingPaint.getColor());
        if (!this.mOverlayTarget) {
            i = this.mStyle;
            Canvas canvas2;
            int i2;
            if (i == 0) {
                canvas2 = this.mEraserCanvas;
                rectF = this.mTargetRect;
                i2 = this.mCorner;
                canvas2.drawRoundRect(rectF, (float) i2, (float) i2, this.mEraser);
            } else if (i == 1) {
                this.mEraserCanvas.drawCircle(this.mTargetRect.centerX(), this.mTargetRect.centerY(), this.mTargetRect.width() / 2.0f, this.mEraser);
            } else if (i != 2) {
                canvas2 = this.mEraserCanvas;
                rectF = this.mTargetRect;
                i2 = this.mCorner;
                canvas2.drawRoundRect(rectF, (float) i2, (float) i2, this.mEraser);
            } else {
                this.mTargetRect.inset(-30.0f, -30.0f);
                this.mBitmapPaint.setXfermode(this.mXfermode);
                this.mEraserCanvas.drawOval(this.mTargetRect, this.mBitmapPaint);
                this.mBitmapPaint.setXfermode(null);
                this.mTargetRect.inset(-1.0f, -1.0f);
                this.mEraserCanvas.drawBitmap(this.mBitmap, null, this.mTargetRect, this.mBitmapPaint);
            }
        }
        Bitmap bitmap = this.mEraserBitmap;
        rectF = this.mOverlayRect;
        canvas.drawBitmap(bitmap, rectF.left, rectF.top, null);
    }

    public void setTargetRect(Rect rect) {
        this.mTargetRect.set(rect);
    }

    public void setBitmap(Bitmap bitmap) {
        this.mBitmap = bitmap;
    }

    public void setFullingAlpha(int i) {
        this.mFullingPaint.setAlpha(i);
    }

    public void setFullingColor(int i) {
        this.mFullingPaint.setColor(i);
    }

    public void setHighTargetCorner(int i) {
        this.mCorner = i;
    }

    public void setHighTargetGraphStyle(int i) {
        this.mStyle = i;
    }

    public void setOverlayTarget(boolean z) {
        this.mOverlayTarget = z;
    }

    public void setPadding(int i) {
        this.mPadding = i;
    }

    public void setPaddingLeft(int i) {
        this.mPaddingLeft = i;
    }

    public void setPaddingTop(int i) {
        this.mPaddingTop = i;
    }

    public void setPaddingRight(int i) {
        this.mPaddingRight = i;
    }

    public void setPaddingBottom(int i) {
        this.mPaddingBottom = i;
    }
}
