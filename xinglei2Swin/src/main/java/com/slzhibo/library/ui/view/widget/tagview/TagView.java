package com.slzhibo.library.ui.view.widget.tagview;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.FontMetrics;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader.TileMode;
import android.graphics.Typeface;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;

public class TagView extends View {
    private float bdDistance;
    private float fontH;
    private float fontW;
    private boolean isExecLongClick;
    private boolean isMoved;
    private boolean isUp;
    private boolean isViewClickable;
    private boolean isViewSelectable;
    private boolean isViewSelected;
    private String mAbstractText;
    private int mBackgroundColor;
    private Bitmap mBitmapImage;
    private int mBorderColor;
    private float mBorderRadius;
    private float mBorderWidth;
    private float mCrossAreaPadding;
    private float mCrossAreaWidth;
    private int mCrossColor;
    private float mCrossLineWidth;
    private boolean mEnableCross;
    private int mHorizontalPadding;
    private int mLastX;
    private int mLastY;
    private Runnable mLongClickHandle = new Runnable() {
        public void run() {
            if (!TagView.this.isMoved && !TagView.this.isUp && ((TagContainerLayout) TagView.this.getParent()).getTagViewState() == 0) {
                TagView.this.isExecLongClick = true;
                TagView.this.mOnTagClickListener.onTagLongClick(((Integer) TagView.this.getTag()).intValue(), TagView.this.getText());
            }
        }
    };
    private int mLongPressTime = 500;
    private int mMoveSlop = 5;
    private OnTagClickListener mOnTagClickListener;
    private String mOriginText;
    private Paint mPaint;
    private Path mPath;
    private RectF mRectF;
    private int mRippleAlpha;
    private int mRippleColor;
    private int mRippleDuration = 1000;
    private Paint mRipplePaint;
    private float mRippleRadius;
    private ValueAnimator mRippleValueAnimator;
    private int mSelectedBackgroundColor;
    private int mSlopThreshold = 4;
    private int mTagMaxLength;
    private boolean mTagSupportLettersRTL = false;
    private int mTextColor;
    private int mTextDirection = 3;
    private float mTextSize;
    private float mTouchX;
    private float mTouchY;
    private Typeface mTypeface;
    private int mVerticalPadding;
    private boolean unSupportedClipPath = false;

    public interface OnTagClickListener {
        void onSelectedTagDrag(int i, String str);

        void onTagClick(int i, String str);

        void onTagCrossClick(int i);

        void onTagLongClick(int i, String str);
    }

    public TagView(Context context, String str) {
        super(context);
        init(context, str);
    }

    public TagView(Context context, String str, int i) {
        super(context);
        init(context, str);
        this.mBitmapImage = BitmapFactory.decodeResource(getResources(), i);
    }

    private void init(Context context, String str) {
        this.mPaint = new Paint(1);
        this.mRipplePaint = new Paint(1);
        this.mRipplePaint.setStyle(Style.FILL);
        this.mRectF = new RectF();
        this.mPath = new Path();
        if (str == null) {
            str = "";
        }
        this.mOriginText = str;
        this.mMoveSlop = (int) Utils.dp2px(context, (float) this.mMoveSlop);
        this.mSlopThreshold = (int) Utils.dp2px(context, (float) this.mSlopThreshold);
    }

    private void onDealText() {
        int i = 0;
        if (TextUtils.isEmpty(this.mOriginText)) {
            this.mAbstractText = "";
        } else {
            String str;
            if (this.mOriginText.length() <= this.mTagMaxLength) {
                str = this.mOriginText;
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.mOriginText.substring(0, this.mTagMaxLength - 3));
                stringBuilder.append("...");
                str = stringBuilder.toString();
            }
            this.mAbstractText = str;
        }
        this.mPaint.setTypeface(this.mTypeface);
        this.mPaint.setTextSize(this.mTextSize);
        FontMetrics fontMetrics = this.mPaint.getFontMetrics();
        this.fontH = fontMetrics.descent - fontMetrics.ascent;
        if (this.mTextDirection == 4) {
            this.fontW = 0.0f;
            char[] toCharArray = this.mAbstractText.toCharArray();
            int length = toCharArray.length;
            while (i < length) {
                this.fontW += this.mPaint.measureText(String.valueOf(toCharArray[i]));
                i++;
            }
            return;
        }
        this.fontW = this.mPaint.measureText(this.mAbstractText);
    }

    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        i = (this.mVerticalPadding * 2) + ((int) this.fontH);
        int i3 = 0;
        i2 = ((this.mHorizontalPadding * 2) + ((int) this.fontW)) + (isEnableCross() ? i : 0);
        if (isEnableImage()) {
            i3 = i;
        }
        i2 += i3;
        this.mCrossAreaWidth = Math.min(Math.max(this.mCrossAreaWidth, (float) i), (float) i2);
        setMeasuredDimension(i2, i);
    }

    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        i3 = this.mRectF;
        i4 = this.mBorderWidth;
        i3.set(i4, i4, ((float) i) - i4, ((float) i2) - i4);
    }

    protected void onDraw(Canvas canvas) {
        this.mPaint.setStyle(Style.FILL);
        this.mPaint.setColor(getIsViewSelected() ? this.mSelectedBackgroundColor : this.mBackgroundColor);
        RectF rectF = this.mRectF;
        float f = this.mBorderRadius;
        canvas.drawRoundRect(rectF, f, f, this.mPaint);
        this.mPaint.setStyle(Style.STROKE);
        this.mPaint.setStrokeWidth(this.mBorderWidth);
        this.mPaint.setColor(this.mBorderColor);
        rectF = this.mRectF;
        f = this.mBorderRadius;
        canvas.drawRoundRect(rectF, f, f, this.mPaint);
        drawRipple(canvas);
        this.mPaint.setStyle(Style.FILL);
        this.mPaint.setColor(this.mTextColor);
        int i = 0;
        if (this.mTextDirection != 4) {
            String str = this.mAbstractText;
            f = ((float) ((isEnableCross() ? getWidth() - getHeight() : getWidth()) / 2)) - (this.fontW / 2.0f);
            if (isEnableImage()) {
                i = getHeight() / 2;
            }
            canvas.drawText(str, f + ((float) i), (((float) (getHeight() / 2)) + (this.fontH / 2.0f)) - this.bdDistance, this.mPaint);
        } else if (this.mTagSupportLettersRTL) {
            float width = ((float) ((isEnableCross() ? getWidth() + getHeight() : getWidth()) / 2)) + (this.fontW / 2.0f);
            char[] toCharArray = this.mAbstractText.toCharArray();
            int length = toCharArray.length;
            while (i < length) {
                String valueOf = String.valueOf(toCharArray[i]);
                width -= this.mPaint.measureText(valueOf);
                canvas.drawText(valueOf, width, (((float) (getHeight() / 2)) + (this.fontH / 2.0f)) - this.bdDistance, this.mPaint);
                i++;
            }
        } else {
            canvas.drawText(this.mAbstractText, ((isEnableCross() ? ((float) getWidth()) + this.fontW : (float) getWidth()) / 2.0f) - (this.fontW / 2.0f), (((float) (getHeight() / 2)) + (this.fontH / 2.0f)) - this.bdDistance, this.mPaint);
        }
        drawCross(canvas);
        drawImage(canvas);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.isViewClickable) {
            int y = (int) motionEvent.getY();
            int x = (int) motionEvent.getX();
            int action = motionEvent.getAction();
            if (action == 0) {
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.mLastY = y;
                this.mLastX = x;
            } else if (action == 2) {
                if (!this.isViewSelected && (Math.abs(this.mLastY - y) > this.mSlopThreshold || Math.abs(this.mLastX - x) > this.mSlopThreshold)) {
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    this.isMoved = true;
                    return false;
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.mRippleRadius = 0.0f;
            this.mTouchX = motionEvent.getX();
            this.mTouchY = motionEvent.getY();
            splashRipple();
        }
        if (isEnableCross() && isClickCrossArea(motionEvent)) {
            OnTagClickListener onTagClickListener = this.mOnTagClickListener;
            if (onTagClickListener != null) {
                if (action == 1) {
                    onTagClickListener.onTagCrossClick(((Integer) getTag()).intValue());
                }
                return true;
            }
        }
        if (!this.isViewClickable || this.mOnTagClickListener == null) {
            return super.onTouchEvent(motionEvent);
        }
        int x = (int) motionEvent.getX();
        motionEvent = (int) motionEvent.getY();
        if (action == 0) {
            this.mLastY = motionEvent;
            this.mLastX = x;
            this.isMoved = false;
            this.isUp = false;
            this.isExecLongClick = false;
            postDelayed(this.mLongClickHandle, (long) this.mLongPressTime);
        } else if (action == 1) {
            this.isUp = true;
            if (this.isExecLongClick == null && this.isMoved == null) {
                this.mOnTagClickListener.onTagClick(((Integer) getTag()).intValue(), getText());
            }
        } else if (action == 2) {
            if (!this.isMoved) {
                if (Math.abs(this.mLastX - x) > this.mMoveSlop || Math.abs(this.mLastY - motionEvent) > this.mMoveSlop) {
                    this.isMoved = true;
                    if (this.isViewSelected != null) {
                        this.mOnTagClickListener.onSelectedTagDrag(((Integer) getTag()).intValue(), getText());
                    }
                }
            }
        }
        return true;
    }

    private boolean isClickCrossArea(MotionEvent motionEvent) {
        boolean z = true;
        if (this.mTextDirection == 4) {
            if (motionEvent.getX() > this.mCrossAreaWidth) {
                z = false;
            }
            return z;
        }
        if (motionEvent.getX() < ((float) getWidth()) - this.mCrossAreaWidth) {
            z = false;
        }
        return z;
    }

    private void drawImage(Canvas canvas) {
        if (isEnableImage()) {
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(this.mBitmapImage, Math.round(((float) getHeight()) - this.mBorderWidth), Math.round(((float) getHeight()) - this.mBorderWidth), false);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            TileMode tileMode = TileMode.CLAMP;
            paint.setShader(new BitmapShader(createScaledBitmap, tileMode, tileMode));
            float f = this.mBorderWidth;
            RectF rectF = new RectF(f, f, ((float) getHeight()) - this.mBorderWidth, ((float) getHeight()) - this.mBorderWidth);
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
        }
    }

    private void drawCross(Canvas canvas) {
        TagView tagView = this;
        if (isEnableCross()) {
            float f;
            float f2;
            tagView.mCrossAreaPadding = tagView.mCrossAreaPadding > ((float) (getHeight() / 2)) ? (float) (getHeight() / 2) : tagView.mCrossAreaPadding;
            if (tagView.mTextDirection == 4) {
                f = tagView.mCrossAreaPadding;
            } else {
                f = ((float) (getWidth() - getHeight())) + tagView.mCrossAreaPadding;
            }
            int i = (int) f;
            int i2 = tagView.mTextDirection;
            i2 = (int) tagView.mCrossAreaPadding;
            if (tagView.mTextDirection == 4) {
                f2 = tagView.mCrossAreaPadding;
            } else {
                f2 = ((float) (getWidth() - getHeight())) + tagView.mCrossAreaPadding;
            }
            int i3 = (int) f2;
            int i4 = tagView.mTextDirection;
            i4 = (int) (((float) getHeight()) - tagView.mCrossAreaPadding);
            int height = (int) (((float) (tagView.mTextDirection == 4 ? getHeight() : getWidth())) - tagView.mCrossAreaPadding);
            int i5 = tagView.mTextDirection;
            i5 = (int) tagView.mCrossAreaPadding;
            int height2 = (int) (((float) (tagView.mTextDirection == 4 ? getHeight() : getWidth())) - tagView.mCrossAreaPadding);
            int i6 = tagView.mTextDirection;
            int height3 = (int) (((float) getHeight()) - tagView.mCrossAreaPadding);
            tagView.mPaint.setStyle(Style.STROKE);
            tagView.mPaint.setColor(tagView.mCrossColor);
            tagView.mPaint.setStrokeWidth(tagView.mCrossLineWidth);
            canvas.drawLine((float) i, (float) i2, (float) height2, (float) height3, tagView.mPaint);
            canvas.drawLine((float) i3, (float) i4, (float) height, (float) i5, tagView.mPaint);
        }
    }

    @android.annotation.TargetApi(11)
    private void drawRipple(android.graphics.Canvas r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = r6.isViewClickable;
        if (r0 == 0) goto L_0x0057;
    L_0x0004:
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 11;
        if (r0 < r1) goto L_0x0057;
    L_0x000a:
        if (r7 == 0) goto L_0x0057;
    L_0x000c:
        r1 = r6.unSupportedClipPath;
        if (r1 != 0) goto L_0x0057;
    L_0x0010:
        r1 = 18;
        r2 = 1;
        if (r0 >= r1) goto L_0x0019;
    L_0x0015:
        r0 = 0;
        r6.setLayerType(r2, r0);
    L_0x0019:
        r7.save();	 Catch:{ UnsupportedOperationException -> 0x0055 }
        r0 = r6.mPath;	 Catch:{ UnsupportedOperationException -> 0x0055 }
        r0.reset();	 Catch:{ UnsupportedOperationException -> 0x0055 }
        r0 = r6.mPath;	 Catch:{ UnsupportedOperationException -> 0x0055 }
        r7.clipPath(r0);	 Catch:{ UnsupportedOperationException -> 0x0055 }
        r0 = r6.mPath;	 Catch:{ UnsupportedOperationException -> 0x0055 }
        r1 = r6.mRectF;	 Catch:{ UnsupportedOperationException -> 0x0055 }
        r3 = r6.mBorderRadius;	 Catch:{ UnsupportedOperationException -> 0x0055 }
        r4 = r6.mBorderRadius;	 Catch:{ UnsupportedOperationException -> 0x0055 }
        r5 = android.graphics.Path.Direction.CCW;	 Catch:{ UnsupportedOperationException -> 0x0055 }
        r0.addRoundRect(r1, r3, r4, r5);	 Catch:{ UnsupportedOperationException -> 0x0055 }
        r0 = android.os.Build.VERSION.SDK_INT;	 Catch:{ UnsupportedOperationException -> 0x0055 }
        r1 = 26;	 Catch:{ UnsupportedOperationException -> 0x0055 }
        if (r0 < r1) goto L_0x003f;	 Catch:{ UnsupportedOperationException -> 0x0055 }
    L_0x0039:
        r0 = r6.mPath;	 Catch:{ UnsupportedOperationException -> 0x0055 }
        r7.clipPath(r0);	 Catch:{ UnsupportedOperationException -> 0x0055 }
        goto L_0x0046;	 Catch:{ UnsupportedOperationException -> 0x0055 }
    L_0x003f:
        r0 = r6.mPath;	 Catch:{ UnsupportedOperationException -> 0x0055 }
        r1 = android.graphics.Region.Op.REPLACE;	 Catch:{ UnsupportedOperationException -> 0x0055 }
        r7.clipPath(r0, r1);	 Catch:{ UnsupportedOperationException -> 0x0055 }
    L_0x0046:
        r0 = r6.mTouchX;	 Catch:{ UnsupportedOperationException -> 0x0055 }
        r1 = r6.mTouchY;	 Catch:{ UnsupportedOperationException -> 0x0055 }
        r3 = r6.mRippleRadius;	 Catch:{ UnsupportedOperationException -> 0x0055 }
        r4 = r6.mRipplePaint;	 Catch:{ UnsupportedOperationException -> 0x0055 }
        r7.drawCircle(r0, r1, r3, r4);	 Catch:{ UnsupportedOperationException -> 0x0055 }
        r7.restore();	 Catch:{ UnsupportedOperationException -> 0x0055 }
        goto L_0x0057;
    L_0x0055:
        r6.unSupportedClipPath = r2;
    L_0x0057:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.tagview.TagView.drawRipple(android.graphics.Canvas):void");
    }

    @TargetApi(11)
    private void splashRipple() {
        if (VERSION.SDK_INT >= 11 && this.mTouchX > 0.0f && this.mTouchY > 0.0f) {
            this.mRipplePaint.setColor(this.mRippleColor);
            this.mRipplePaint.setAlpha(this.mRippleAlpha);
            final float max = Math.max(Math.max(Math.max(this.mTouchX, this.mTouchY), Math.abs(((float) getMeasuredWidth()) - this.mTouchX)), Math.abs(((float) getMeasuredHeight()) - this.mTouchY));
            this.mRippleValueAnimator = ValueAnimator.ofFloat(new float[]{0.0f, max}).setDuration((long) this.mRippleDuration);
            this.mRippleValueAnimator.addUpdateListener(new AnimatorUpdateListener() {
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    valueAnimator = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    TagView tagView = TagView.this;
                    if (valueAnimator >= max) {
                        valueAnimator = null;
                    }
                    tagView.mRippleRadius = valueAnimator;
                    TagView.this.postInvalidate();
                }
            });
            this.mRippleValueAnimator.start();
        }
    }

    public String getText() {
        return this.mOriginText;
    }

    public boolean getIsViewClickable() {
        return this.isViewClickable;
    }

    public boolean getIsViewSelected() {
        return this.isViewSelected;
    }

    public void setTagMaxLength(int i) {
        this.mTagMaxLength = i;
        onDealText();
    }

    public void setOnTagClickListener(OnTagClickListener onTagClickListener) {
        this.mOnTagClickListener = onTagClickListener;
    }

    public int getTagBackgroundColor() {
        return this.mBackgroundColor;
    }

    public int getTagSelectedBackgroundColor() {
        return this.mSelectedBackgroundColor;
    }

    public void setTagBackgroundColor(int i) {
        this.mBackgroundColor = i;
    }

    public void setTagSelectedBackgroundColor(int i) {
        this.mSelectedBackgroundColor = i;
    }

    public void setTagBorderColor(int i) {
        this.mBorderColor = i;
    }

    public void setTagTextColor(int i) {
        this.mTextColor = i;
    }

    public void setBorderWidth(float f) {
        this.mBorderWidth = f;
    }

    public void setBorderRadius(float f) {
        this.mBorderRadius = f;
    }

    public void setTextSize(float f) {
        this.mTextSize = f;
        onDealText();
    }

    public void setHorizontalPadding(int i) {
        this.mHorizontalPadding = i;
    }

    public void setVerticalPadding(int i) {
        this.mVerticalPadding = i;
    }

    public void setIsViewClickable(boolean z) {
        this.isViewClickable = z;
    }

    public void setImage(Bitmap bitmap) {
        this.mBitmapImage = bitmap;
        invalidate();
    }

    public void setIsViewSelectable(boolean z) {
        this.isViewSelectable = z;
    }

    public void selectView() {
        if (this.isViewSelectable && !getIsViewSelected()) {
            this.isViewSelected = true;
            postInvalidate();
        }
    }

    public void deselectView() {
        if (this.isViewSelectable && getIsViewSelected()) {
            this.isViewSelected = false;
            postInvalidate();
        }
    }

    public int getTextDirection() {
        return this.mTextDirection;
    }

    public void setTextDirection(int i) {
        this.mTextDirection = i;
    }

    public void setTypeface(Typeface typeface) {
        this.mTypeface = typeface;
        onDealText();
    }

    public void setRippleAlpha(int i) {
        this.mRippleAlpha = i;
    }

    public void setRippleColor(int i) {
        this.mRippleColor = i;
    }

    public void setRippleDuration(int i) {
        this.mRippleDuration = i;
    }

    public void setBdDistance(float f) {
        this.bdDistance = f;
    }

    public boolean isEnableImage() {
        return (this.mBitmapImage == null || this.mTextDirection == 4) ? false : true;
    }

    public boolean isEnableCross() {
        return this.mEnableCross;
    }

    public void setEnableCross(boolean z) {
        this.mEnableCross = z;
    }

    public float getCrossAreaWidth() {
        return this.mCrossAreaWidth;
    }

    public void setCrossAreaWidth(float f) {
        this.mCrossAreaWidth = f;
    }

    public float getCrossLineWidth() {
        return this.mCrossLineWidth;
    }

    public void setCrossLineWidth(float f) {
        this.mCrossLineWidth = f;
    }

    public float getCrossAreaPadding() {
        return this.mCrossAreaPadding;
    }

    public void setCrossAreaPadding(float f) {
        this.mCrossAreaPadding = f;
    }

    public int getCrossColor() {
        return this.mCrossColor;
    }

    public void setCrossColor(int i) {
        this.mCrossColor = i;
    }

    public boolean isTagSupportLettersRTL() {
        return this.mTagSupportLettersRTL;
    }

    public void setTagSupportLettersRTL(boolean z) {
        this.mTagSupportLettersRTL = z;
    }
}
