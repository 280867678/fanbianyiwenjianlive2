package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnTouchListener;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.RelativeLayout.LayoutParams;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R;

public class FQPaintView extends RelativeLayout implements OnTouchListener {
    private float borderXLeft;
    private float borderXRight;
    private float borderYBottom;
    private float borderYTop;
    String bottomStr;
    private Rect bounds;
    private float initX;
    private float initY;
    private boolean isFrozen;
    private ImageView iv;
    private int lastX;
    private int lastY;
    private int lineCount;
    private Paint linePaint;
    public MoveListener listener;
    private int mHeight;
    private int mWidth;
    private float maxYValue;
    private float minYValue;
    private float offsetTextAndLine;
    private float offsetY;
    private int resId;
    private float spacing;
    private float startLineX;
    private float startLineY;
    private Paint textPaint;
    String topStr;

    public interface MoveListener {
        void onUp();

        void onYValue(float f);
    }

    public void setMoveListener(MoveListener moveListener) {
        this.listener = moveListener;
    }

    public FQPaintView(Context context) {
        this(context, null);
    }

    public FQPaintView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FQPaintView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(attributeSet);
    }

    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    private void init(AttributeSet attributeSet) {
        setBackgroundColor(0);
        attributeSet = getContext().obtainStyledAttributes(attributeSet, R.styleable.FQPaintView);
        this.offsetTextAndLine = attributeSet.getDimension(R.styleable.FQPaintView_fq_paint_text_line_offset, (float) ConvertUtils.dp2px(15.0f));
        this.resId = attributeSet.getResourceId(R.styleable.FQPaintView_fq_paint_button_drawable, -1);
        this.topStr = attributeSet.getString(R.styleable.FQPaintView_fq_paint_top_text);
        this.bottomStr = attributeSet.getString(R.styleable.FQPaintView_fq_paint_bottom_text);
        this.lineCount = attributeSet.getInt(R.styleable.FQPaintView_fq_paint_line_count, 5);
        String str = "";
        if (TextUtils.isEmpty(this.topStr)) {
            this.topStr = str;
        }
        if (TextUtils.isEmpty(this.bottomStr)) {
            this.bottomStr = str;
        }
        int color = attributeSet.getColor(R.styleable.FQPaintView_fq_paint_line_color, -7829368);
        this.linePaint = new Paint();
        this.linePaint.setColor(color);
        this.linePaint.setStyle(Style.STROKE);
        color = attributeSet.getColor(R.styleable.FQPaintView_fq_paint_text_color, -7829368);
        this.textPaint = new Paint(1);
        this.textPaint.setColor(color);
        this.textPaint.setTextSize(attributeSet.getDimension(R.styleable.FQPaintView_fq_paint_text_size, (float) ConvertUtils.sp2px(12.0f)));
        this.textPaint.setStyle(Style.FILL);
        this.iv = new ImageView(getContext());
        this.iv.setImageResource(this.resId);
        this.iv.setOnTouchListener(this);
        attributeSet = new LayoutParams(-2, -2);
        attributeSet.addRule(14);
        addView(this.iv, attributeSet);
        getViewTreeObserver().addOnGlobalLayoutListener(new OnGlobalLayoutListener() {
            public void onGlobalLayout() {
                FQPaintView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                RelativeLayout relativeLayout = FQPaintView.this;
                relativeLayout.mHeight = relativeLayout.getHeight();
                relativeLayout = FQPaintView.this;
                relativeLayout.mWidth = relativeLayout.getWidth();
                FQPaintView.this.bounds = new Rect();
                FQPaintView fQPaintView = FQPaintView.this;
                fQPaintView.offsetY = (float) fQPaintView.iv.getHeight();
                Paint access$500 = FQPaintView.this.textPaint;
                String str = FQPaintView.this.topStr;
                access$500.getTextBounds(str, 0, str.length(), FQPaintView.this.bounds);
                relativeLayout = FQPaintView.this;
                relativeLayout.startLineX = ((float) (relativeLayout.getPaddingStart() + (FQPaintView.this.bounds.right - FQPaintView.this.bounds.left))) + FQPaintView.this.offsetTextAndLine;
                relativeLayout = FQPaintView.this;
                relativeLayout.startLineY = ((float) relativeLayout.getPaddingTop()) + FQPaintView.this.offsetY;
                fQPaintView = FQPaintView.this;
                fQPaintView.minYValue = fQPaintView.startLineY;
                fQPaintView = FQPaintView.this;
                fQPaintView.spacing = (((float) ((fQPaintView.mHeight - FQPaintView.this.getPaddingBottom()) - FQPaintView.this.getPaddingTop())) - (FQPaintView.this.offsetY * 2.0f)) / ((float) (FQPaintView.this.lineCount - 1));
                fQPaintView = FQPaintView.this;
                fQPaintView.maxYValue = fQPaintView.startLineY + (FQPaintView.this.spacing * ((float) (FQPaintView.this.lineCount - 1)));
                fQPaintView = FQPaintView.this;
                fQPaintView.borderYBottom = (fQPaintView.startLineY + (FQPaintView.this.spacing * ((float) (FQPaintView.this.lineCount - 1)))) - ((float) (FQPaintView.this.iv.getHeight() / 2));
                fQPaintView = FQPaintView.this;
                fQPaintView.borderYTop = fQPaintView.startLineY - ((float) (FQPaintView.this.iv.getHeight() / 2));
                fQPaintView = FQPaintView.this;
                fQPaintView.borderXLeft = fQPaintView.startLineX - ((float) (FQPaintView.this.iv.getWidth() / 2));
                fQPaintView = FQPaintView.this;
                fQPaintView.borderXRight = (float) ((fQPaintView.mWidth - FQPaintView.this.getPaddingEnd()) - FQPaintView.this.iv.getWidth());
                FQPaintView.this.iv.setY(FQPaintView.this.borderYBottom);
                fQPaintView = FQPaintView.this;
                fQPaintView.initX = fQPaintView.iv.getX();
                fQPaintView = FQPaintView.this;
                fQPaintView.initY = fQPaintView.iv.getY();
            }
        });
    }

    public void reset() {
        this.iv.setX(this.initX);
        this.iv.setY(this.initY);
    }

    public void draw(Canvas canvas) {
        drawBg(canvas);
        super.draw(canvas);
    }

    private void drawBg(Canvas canvas) {
        for (int i = 0; i < this.lineCount; i++) {
            float f = (float) i;
            canvas.drawLine(this.startLineX, this.startLineY + (this.spacing * f), (float) (this.mWidth - getPaddingEnd()), this.startLineY + (this.spacing * f), this.linePaint);
            if (i == 0) {
                String str = this.topStr;
                float paddingStart = (float) getPaddingStart();
                float f2 = this.startLineY;
                Rect rect = this.bounds;
                canvas.drawText(str, paddingStart, (f2 + ((float) ((rect.bottom - rect.top) / 2))) + (this.spacing * f), this.textPaint);
            }
            if (i == this.lineCount - 1) {
                str = this.bottomStr;
                paddingStart = (float) getPaddingStart();
                f2 = this.startLineY;
                rect = this.bounds;
                canvas.drawText(str, paddingStart, (f2 + ((float) ((rect.bottom - rect.top) / 2))) + (this.spacing * f), this.textPaint);
            }
        }
    }

    public void setFrozen(boolean z) {
        this.isFrozen = z;
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.isFrozen) {
            return null;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        motionEvent = motionEvent.getAction();
        if (motionEvent != null) {
            if (motionEvent != 1) {
                if (motionEvent == 2) {
                    x -= this.lastX;
                    y -= this.lastY;
                    motionEvent = view.getY();
                    float f = this.borderYBottom;
                    if (motionEvent < f || y <= 0) {
                        motionEvent = view.getY();
                        f = this.borderYTop;
                        if (motionEvent > f || y >= 0) {
                            view.setY(view.getY() + ((float) y));
                        } else {
                            view.setY(f);
                        }
                    } else {
                        view.setY(f);
                    }
                    motionEvent = view.getX();
                    float f2 = this.borderXRight;
                    if (motionEvent < f2 || x <= 0) {
                        motionEvent = view.getX();
                        f2 = this.borderXLeft;
                        if (motionEvent > f2 || x >= 0) {
                            view.setX(view.getX() + ((float) x));
                        } else {
                            view.setX(f2);
                        }
                    } else {
                        view.setX(f2);
                    }
                    if (this.listener != null) {
                        motionEvent = view.getY() + ((float) (view.getHeight() / 2));
                        view = this.minYValue;
                        view = 1065353216;
                        motionEvent = 1065353216 - ((motionEvent - view) / (this.maxYValue - view));
                        if (motionEvent < 0.0f) {
                            motionEvent = null;
                        }
                        if (motionEvent <= 1065353216) {
                            view = motionEvent;
                        }
                        this.listener.onYValue(view);
                    }
                } else if (motionEvent != 3) {
                }
            }
            this.listener.onUp();
        } else {
            this.lastX = x;
            this.lastY = y;
        }
        return true;
    }
}
