package com.slzhibo.library.p115ui.view.custom;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.C6128R;

/* renamed from: com.slzhibo.library.ui.view.custom.FQPaintView */
/* loaded from: classes10.dex */
public class FQPaintView extends RelativeLayout implements View.OnTouchListener {
    private float borderXLeft;
    private float borderXRight;
    private float borderYBottom;
    private float borderYTop;
    String bottomStr;
    private Rect bounds;
    private float initX;
    private float initY;
    private boolean isFrozen;

    /* renamed from: iv */
    private ImageView f3117iv;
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

    /* renamed from: com.slzhibo.library.ui.view.custom.FQPaintView$MoveListener */
    /* loaded from: classes10.dex */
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

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    private void init(AttributeSet attributeSet) {
        setBackgroundColor(0);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C6128R.styleable.FQPaintView);
        this.offsetTextAndLine = obtainStyledAttributes.getDimension(C6128R.styleable.FQPaintView_fq_paint_text_line_offset, ConvertUtils.dp2px(15.0f));
        this.resId = obtainStyledAttributes.getResourceId(C6128R.styleable.FQPaintView_fq_paint_button_drawable, -1);
        this.topStr = obtainStyledAttributes.getString(C6128R.styleable.FQPaintView_fq_paint_top_text);
        this.bottomStr = obtainStyledAttributes.getString(C6128R.styleable.FQPaintView_fq_paint_bottom_text);
        this.lineCount = obtainStyledAttributes.getInt(C6128R.styleable.FQPaintView_fq_paint_line_count, 5);
        if (TextUtils.isEmpty(this.topStr)) {
            this.topStr = "";
        }
        if (TextUtils.isEmpty(this.bottomStr)) {
            this.bottomStr = "";
        }
        int color = obtainStyledAttributes.getColor(C6128R.styleable.FQPaintView_fq_paint_line_color, -7829368);
        this.linePaint = new Paint();
        this.linePaint.setColor(color);
        this.linePaint.setStyle(Paint.Style.STROKE);
        int color2 = obtainStyledAttributes.getColor(C6128R.styleable.FQPaintView_fq_paint_text_color, -7829368);
        this.textPaint = new Paint(1);
        this.textPaint.setColor(color2);
        this.textPaint.setTextSize(obtainStyledAttributes.getDimension(C6128R.styleable.FQPaintView_fq_paint_text_size, ConvertUtils.sp2px(12.0f)));
        this.textPaint.setStyle(Paint.Style.FILL);
        this.f3117iv = new ImageView(getContext());
        this.f3117iv.setImageResource(this.resId);
        this.f3117iv.setOnTouchListener(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        addView(this.f3117iv, layoutParams);
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.slzhibo.library.ui.view.custom.FQPaintView.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                FQPaintView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                FQPaintView fQPaintView = FQPaintView.this;
                fQPaintView.mHeight = fQPaintView.getHeight();
                FQPaintView fQPaintView2 = FQPaintView.this;
                fQPaintView2.mWidth = fQPaintView2.getWidth();
                FQPaintView.this.bounds = new Rect();
                FQPaintView fQPaintView3 = FQPaintView.this;
                fQPaintView3.offsetY = fQPaintView3.f3117iv.getHeight();
                Paint paint = FQPaintView.this.textPaint;
                String str = FQPaintView.this.topStr;
                paint.getTextBounds(str, 0, str.length(), FQPaintView.this.bounds);
                FQPaintView fQPaintView4 = FQPaintView.this;
                fQPaintView4.startLineX = fQPaintView4.getPaddingStart() + (FQPaintView.this.bounds.right - FQPaintView.this.bounds.left) + FQPaintView.this.offsetTextAndLine;
                FQPaintView fQPaintView5 = FQPaintView.this;
                fQPaintView5.startLineY = fQPaintView5.getPaddingTop() + FQPaintView.this.offsetY;
                FQPaintView fQPaintView6 = FQPaintView.this;
                fQPaintView6.minYValue = fQPaintView6.startLineY;
                FQPaintView fQPaintView7 = FQPaintView.this;
                fQPaintView7.spacing = (((fQPaintView7.mHeight - FQPaintView.this.getPaddingBottom()) - FQPaintView.this.getPaddingTop()) - (FQPaintView.this.offsetY * 2.0f)) / (FQPaintView.this.lineCount - 1);
                FQPaintView fQPaintView8 = FQPaintView.this;
                fQPaintView8.maxYValue = fQPaintView8.startLineY + (FQPaintView.this.spacing * (FQPaintView.this.lineCount - 1));
                FQPaintView fQPaintView9 = FQPaintView.this;
                fQPaintView9.borderYBottom = (fQPaintView9.startLineY + (FQPaintView.this.spacing * (FQPaintView.this.lineCount - 1))) - (FQPaintView.this.f3117iv.getHeight() / 2);
                FQPaintView fQPaintView10 = FQPaintView.this;
                fQPaintView10.borderYTop = fQPaintView10.startLineY - (FQPaintView.this.f3117iv.getHeight() / 2);
                FQPaintView fQPaintView11 = FQPaintView.this;
                fQPaintView11.borderXLeft = fQPaintView11.startLineX - (FQPaintView.this.f3117iv.getWidth() / 2);
                FQPaintView fQPaintView12 = FQPaintView.this;
                fQPaintView12.borderXRight = (fQPaintView12.mWidth - FQPaintView.this.getPaddingEnd()) - FQPaintView.this.f3117iv.getWidth();
                FQPaintView.this.f3117iv.setY(FQPaintView.this.borderYBottom);
                FQPaintView fQPaintView13 = FQPaintView.this;
                fQPaintView13.initX = fQPaintView13.f3117iv.getX();
                FQPaintView fQPaintView14 = FQPaintView.this;
                fQPaintView14.initY = fQPaintView14.f3117iv.getY();
            }
        });
    }

    public void reset() {
        this.f3117iv.setX(this.initX);
        this.f3117iv.setY(this.initY);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        drawBg(canvas);
        super.draw(canvas);
    }

    private void drawBg(Canvas canvas) {
        for (int i = 0; i < this.lineCount; i++) {
            float f = i;
            canvas.drawLine(this.startLineX, this.startLineY + (this.spacing * f), this.mWidth - getPaddingEnd(), this.startLineY + (this.spacing * f), this.linePaint);
            if (i == 0) {
                float f2 = this.startLineY;
                Rect rect = this.bounds;
                canvas.drawText(this.topStr, getPaddingStart(), f2 + ((rect.bottom - rect.top) / 2) + (this.spacing * f), this.textPaint);
            }
            if (i == this.lineCount - 1) {
                float f3 = this.startLineY;
                Rect rect2 = this.bounds;
                canvas.drawText(this.bottomStr, getPaddingStart(), f3 + ((rect2.bottom - rect2.top) / 2) + (this.spacing * f), this.textPaint);
            }
        }
    }

    public void setFrozen(boolean z) {
        this.isFrozen = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        if (r7 != 3) goto L41;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            boolean r0 = r5.isFrozen
            if (r0 == 0) goto L6
            r6 = 0
            return r6
        L6:
            float r0 = r7.getX()
            int r0 = (int) r0
            float r1 = r7.getY()
            int r1 = (int) r1
            int r7 = r7.getAction()
            r2 = 1
            if (r7 == 0) goto Lab
            if (r7 == r2) goto La5
            r3 = 2
            if (r7 == r3) goto L21
            r6 = 3
            if (r7 == r6) goto La5
            goto Laf
        L21:
            int r7 = r5.lastX
            int r0 = r0 - r7
            int r7 = r5.lastY
            int r1 = r1 - r7
            float r7 = r6.getY()
            float r4 = r5.borderYBottom
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 < 0) goto L37
            if (r1 <= 0) goto L37
            r6.setY(r4)
            goto L50
        L37:
            float r7 = r6.getY()
            float r4 = r5.borderYTop
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 > 0) goto L47
            if (r1 >= 0) goto L47
            r6.setY(r4)
            goto L50
        L47:
            float r7 = r6.getY()
            float r1 = (float) r1
            float r7 = r7 + r1
            r6.setY(r7)
        L50:
            float r7 = r6.getX()
            float r1 = r5.borderXRight
            int r7 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r7 < 0) goto L60
            if (r0 <= 0) goto L60
            r6.setX(r1)
            goto L79
        L60:
            float r7 = r6.getX()
            float r1 = r5.borderXLeft
            int r7 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r7 > 0) goto L70
            if (r0 >= 0) goto L70
            r6.setX(r1)
            goto L79
        L70:
            float r7 = r6.getX()
            float r0 = (float) r0
            float r7 = r7 + r0
            r6.setX(r7)
        L79:
            com.slzhibo.library.ui.view.custom.FQPaintView$MoveListener r7 = r5.listener
            if (r7 == 0) goto Laf
            float r7 = r6.getY()
            int r6 = r6.getHeight()
            int r6 = r6 / r3
            float r6 = (float) r6
            float r7 = r7 + r6
            float r6 = r5.minYValue
            float r7 = r7 - r6
            float r0 = r5.maxYValue
            float r0 = r0 - r6
            float r7 = r7 / r0
            r6 = 1065353216(0x3f800000, float:1.0)
            float r7 = r6 - r7
            r0 = 0
            int r1 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r1 >= 0) goto L99
            r7 = 0
        L99:
            int r0 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            if (r0 <= 0) goto L9e
            goto L9f
        L9e:
            r6 = r7
        L9f:
            com.slzhibo.library.ui.view.custom.FQPaintView$MoveListener r7 = r5.listener
            r7.onYValue(r6)
            goto Laf
        La5:
            com.slzhibo.library.ui.view.custom.FQPaintView$MoveListener r6 = r5.listener
            r6.onUp()
            goto Laf
        Lab:
            r5.lastX = r0
            r5.lastY = r1
        Laf:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.p115ui.view.custom.FQPaintView.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
