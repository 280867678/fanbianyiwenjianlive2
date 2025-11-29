package com.sunfusheng.marqueeview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.FontMetrics;
import android.graphics.Rect;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.ArrayList;
import java.util.List;

public class CustomerMarqueeView extends AppCompatTextView {
    private static final int DEFAULT_CONTENT_COLOR = -16777216;
    private static final int DEFAULT_CONTENT_SIZE = 50;
    private static final int DEFAULT_PAUSE_TIME = 0;
    private static final int DEFAULT_SCROLL_NOW_TIME = 3000;
    private static final int DEFAULT_SCROLL_TIME = 3000;
    private int contentColor;
    private Paint contentPaint;
    private int contentTextSize;
    private int currentStringHeight;
    private int currentStringWidth;
    private boolean isPause;
    private boolean isScrollNext;
    private boolean isScrollNow;
    private boolean isStart;
    private ArrayList<String> mContentList;
    private int mCurrentIndex;
    private String mCurrentString;
    private float mCurrentX;
    private float mCurrentY;
    private int mNextPauseDuration;
    private String mNextString;
    private int mSwitchDuration;
    private int maxContentHeight;
    private int maxContentWidth;
    private int paddingBottom;
    private int paddingLeft;
    private int paddingRight;
    private int paddingTop;
    private int screenIndex;
    private int viewHeight;
    private int viewWidth;

    public CustomerMarqueeView(Context context) {
        this(context, null);
    }

    public CustomerMarqueeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CustomerMarqueeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mContentList = new ArrayList();
        this.contentColor = -16777216;
        this.contentTextSize = 50;
        this.mCurrentIndex = 0;
        this.mCurrentX = 0.0f;
        this.mCurrentY = 0.0f;
        this.isScrollNext = false;
        this.isScrollNow = false;
        this.isStart = false;
        this.isPause = false;
        attributeSet = getContext().obtainStyledAttributes(attributeSet, R.styleable.CustomerMarqueeView);
        this.mNextPauseDuration = attributeSet.getInt(R.styleable.CustomerMarqueeView_next_pause_duration, 0);
        this.mSwitchDuration = attributeSet.getInt(R.styleable.CustomerMarqueeView_switch_item_duration, 3000);
        if (attributeSet.hasValue(R.styleable.CustomerMarqueeView_switch_item_duration)) {
            this.contentTextSize = (int) attributeSet.getDimension(R.styleable.CustomerMarqueeView_switch_item_duration, 50.0f);
            this.contentTextSize = Utils.px2sp(context, (float) this.contentTextSize);
        }
        this.contentColor = attributeSet.getColor(R.styleable.CustomerMarqueeView_content_text_color, -16777216);
        attributeSet.recycle();
        init();
    }

    public void setContentList(List<String> list) {
        this.mContentList.addAll(list);
    }

    private void init() {
        this.contentPaint = new Paint();
        this.contentPaint.setFlags(1);
        this.contentPaint.setAntiAlias(true);
        this.contentPaint.setDither(true);
        this.contentPaint.setTextSize((float) this.contentTextSize);
        this.contentPaint.setColor(this.contentColor);
    }

    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.viewWidth = getMeasuredWidth();
        this.viewHeight = getMeasuredHeight();
        this.paddingLeft = getPaddingLeft();
        this.paddingTop = getPaddingTop();
        this.paddingRight = getPaddingRight();
        this.paddingBottom = getPaddingBottom();
        int size = MeasureSpec.getSize(i);
        i = MeasureSpec.getMode(i);
        int size2 = MeasureSpec.getSize(i2);
        i2 = MeasureSpec.getMode(i2);
        ArrayList arrayList = this.mContentList;
        if (arrayList != null && arrayList.size() > 0) {
            for (int i3 = 0; i3 < this.mContentList.size(); i3++) {
                String str = (String) this.mContentList.get(i3);
                Rect rect = new Rect();
                this.contentPaint.getTextBounds(str, 0, str.length(), rect);
                int width = rect.width();
                this.maxContentHeight = Math.max(this.viewHeight, rect.height());
                this.maxContentWidth = Math.max(this.viewWidth, width);
            }
        }
        if (i == 1073741824 && i2 == 1073741824) {
            setMeasuredDimension(size, size2);
        } else if (i == 1073741824) {
            setMeasuredDimension(size, this.maxContentHeight);
        } else if (i2 == 1073741824) {
            setMeasuredDimension(this.maxContentWidth, size2);
        } else {
            setMeasuredDimension(this.maxContentWidth, this.maxContentHeight);
        }
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = 0;
        FontMetrics fontMetrics;
        if (this.mContentList.size() > 1) {
            if (this.mCurrentIndex >= this.mContentList.size()) {
                this.mCurrentIndex = 0;
            }
            this.mCurrentString = (String) this.mContentList.get(this.mCurrentIndex);
            ArrayList arrayList = this.mContentList;
            if (this.mCurrentIndex + 1 < arrayList.size()) {
                i = this.mCurrentIndex + 1;
            }
            this.mNextString = (String) arrayList.get(i);
            this.currentStringWidth = calcStringSize(this.mCurrentString).width();
            fontMetrics = this.contentPaint.getFontMetrics();
            this.currentStringHeight = (getHeight() / 2) + (((int) (Math.abs(fontMetrics.ascent) - fontMetrics.descent)) / 2);
            if (getLayoutParams() instanceof MarginLayoutParams) {
                this.mCurrentY = (float) ((this.currentStringHeight + ((MarginLayoutParams) getLayoutParams()).topMargin) + this.paddingTop);
            }
            this.screenIndex = (this.currentStringWidth / this.viewWidth) + 1;
            canvas.drawText(this.mCurrentString, this.mCurrentX, this.mCurrentY, this.contentPaint);
            canvas.drawText(this.mNextString, this.mCurrentX + ((float) (this.screenIndex * this.viewWidth)), this.mCurrentY, this.contentPaint);
            if (this.screenIndex > 1) {
                if (this.isScrollNow == null && this.isStart != null) {
                    startScrollNow();
                }
            } else if (this.isScrollNext == null && this.isStart != null) {
                startScrollNext();
            }
        } else if (this.mContentList.size() == 1) {
            this.mCurrentIndex = 0;
            this.mCurrentString = (String) this.mContentList.get(this.mCurrentIndex);
            this.currentStringWidth = calcStringSize(this.mCurrentString).width();
            fontMetrics = this.contentPaint.getFontMetrics();
            this.currentStringHeight = (getHeight() / 2) + (((int) (Math.abs(fontMetrics.ascent) - fontMetrics.descent)) / 2);
            if (getLayoutParams() instanceof MarginLayoutParams) {
                this.mCurrentY = (float) ((this.currentStringHeight + ((MarginLayoutParams) getLayoutParams()).topMargin) + this.paddingTop);
            }
            this.screenIndex = (this.currentStringWidth / this.viewWidth) + 1;
            canvas.drawText(this.mCurrentString, this.mCurrentX, this.mCurrentY, this.contentPaint);
            canvas.drawText(this.mCurrentString, this.mCurrentX + ((float) (this.screenIndex * this.viewWidth)), this.mCurrentY, this.contentPaint);
            if (this.screenIndex > 1 && this.isScrollNow == null && this.isStart != null) {
                startScrollNowOne();
            }
        }
    }

    private void startScrollNow() {
        this.isScrollNow = true;
        int i = this.screenIndex;
        horizontalScroll(0, (this.screenIndex - 1) * this.viewWidth, i + -1 > 1 ? (i - 1) * 3000 : 3000, new LinearInterpolator(), new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                animator = CustomerMarqueeView.this;
                animator.delay(animator.mNextPauseDuration, new Runnable() {
                    public void run() {
                        CustomerMarqueeView.this.isScrollNext = true;
                        CustomerMarqueeView customerMarqueeView = CustomerMarqueeView.this;
                        customerMarqueeView.horizontalScroll((customerMarqueeView.screenIndex - 1) * CustomerMarqueeView.this.viewWidth, CustomerMarqueeView.this.screenIndex * CustomerMarqueeView.this.viewWidth, new LinearInterpolator(), new AnimatorListenerAdapter() {
                            public void onAnimationEnd(Animator animator) {
                                super.onAnimationEnd(animator);
                                CustomerMarqueeView.this.isScrollNext = false;
                                CustomerMarqueeView.this.isScrollNow = false;
                                CustomerMarqueeView.this.nextRefresh();
                            }
                        });
                    }
                });
            }
        });
    }

    private void startScrollNowOne() {
        this.isScrollNow = true;
        int i = this.screenIndex;
        horizontalScroll(0, (this.screenIndex - 1) * this.viewWidth, i + -1 > 1 ? (i - 1) * 3000 : 3000, new LinearInterpolator(), new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                CustomerMarqueeView.this.isScrollNext = true;
                animator = CustomerMarqueeView.this;
                animator.horizontalScroll((animator.screenIndex - 1) * CustomerMarqueeView.this.viewWidth, CustomerMarqueeView.this.screenIndex * CustomerMarqueeView.this.viewWidth, new LinearInterpolator(), new AnimatorListenerAdapter() {
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        CustomerMarqueeView.this.isScrollNext = false;
                        CustomerMarqueeView.this.isScrollNow = false;
                        CustomerMarqueeView.this.nextRefresh();
                    }
                });
            }
        });
    }

    public void startScrollNext() {
        this.isScrollNext = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, (float) this.viewWidth});
        ofFloat.setDuration((long) this.mSwitchDuration);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.start();
        ofFloat.addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                valueAnimator = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                CustomerMarqueeView customerMarqueeView = CustomerMarqueeView.this;
                customerMarqueeView.mCurrentX = (-valueAnimator) + ((float) customerMarqueeView.paddingLeft);
                CustomerMarqueeView.this.postInvalidate();
            }
        });
        ofFloat.addListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                animator = CustomerMarqueeView.this;
                animator.delay(animator.mNextPauseDuration, new Runnable() {
                    public void run() {
                        CustomerMarqueeView.this.isScrollNext = false;
                        CustomerMarqueeView.this.nextRefresh();
                    }
                });
            }
        });
    }

    private void delay(int i, Runnable runnable) {
        new Handler().postDelayed(runnable, (long) i);
    }

    private void horizontalScroll(int i, int i2, TimeInterpolator timeInterpolator, AnimatorListenerAdapter animatorListenerAdapter) {
        horizontalScroll(i, i2, this.mSwitchDuration, timeInterpolator, animatorListenerAdapter);
    }

    private void horizontalScroll(int i, int i2, int i3, TimeInterpolator timeInterpolator, AnimatorListenerAdapter animatorListenerAdapter) {
        i = ValueAnimator.ofFloat(new float[]{(float) i, (float) i2});
        i.setDuration((long) i3);
        i.setInterpolator(timeInterpolator);
        i.start();
        i.addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                valueAnimator = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                CustomerMarqueeView customerMarqueeView = CustomerMarqueeView.this;
                customerMarqueeView.mCurrentX = (-valueAnimator) + ((float) customerMarqueeView.paddingLeft);
                CustomerMarqueeView.this.postInvalidate();
            }
        });
        i.addListener(animatorListenerAdapter);
    }

    private void nextRefresh() {
        this.mCurrentIndex++;
        this.mCurrentX = (float) this.paddingLeft;
        postInvalidate();
    }

    private Rect calcStringSize(String str) {
        Rect rect = new Rect();
        this.contentPaint.getTextBounds(str, 0, str.length(), rect);
        return rect;
    }

    public int getCurrentIndex() {
        if (!this.isScrollNext) {
            return this.mCurrentIndex;
        }
        if (this.mCurrentIndex + 1 >= this.mContentList.size()) {
            return 0;
        }
        return this.mCurrentIndex + 1;
    }

    public void start() {
        this.isStart = true;
        this.isPause = false;
        postInvalidate();
    }

    public void pause() {
        this.isPause = true;
        this.isStart = false;
        postInvalidate();
    }

    public static float dpToPixel(Context context, float f) {
        return f * (((float) getDisplayMetrics(context).densityDpi) / 160.0f);
    }

    public static DisplayMetrics getDisplayMetrics(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }
}
