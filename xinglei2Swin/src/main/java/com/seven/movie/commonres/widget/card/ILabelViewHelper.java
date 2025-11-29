package com.seven.movie.commonres.widget.card;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Paint.Align;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader.TileMode;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.seven.movie.commonres.R$dimen;
import com.seven.movie.commonres.R$styleable;

public final class ILabelViewHelper {
    private static final int ROTATE_LEFT = -45;
    private static final int ROTATE_RIGHT = 45;
    private static final int STYLE_BOLD = 2;
    private static final int STYLE_ITALIC = 1;
    private static final int STYLE_NORMAL = 0;
    private int mBgTriangleColor;
    private int mBgTriangleHeight;
    private Paint mBgTrianglePaint;
    private int mBgTriangleWidth;
    private float mBottomPadding;
    private float mCenterPadding;
    private float mRouteDegrees;
    private String mTextContent;
    private int mTextContentColor;
    private Paint mTextContentPaint;
    private Rect mTextContentRect;
    private float mTextContentSize;
    private int mTextContentStyle;
    private String mTextTitle;
    private int mTextTitleColor;
    private Paint mTextTitlePaint;
    private Rect mTextTitleRect;
    private float mTextTitleSize;
    private int mTextTitleStyle;
    private float mTopDistance;
    private float mTopPadding;

    public ILabelViewHelper(Context context, AttributeSet attributeSet) {
        attributeSet = context.obtainStyledAttributes(attributeSet, R$styleable.LabelView);
        this.mTopPadding = attributeSet.getDimension(R$styleable.LabelView_labelTopPadding, (float) context.getResources().getDimensionPixelSize(R$dimen.default_label_top_padding));
        this.mCenterPadding = attributeSet.getDimension(R$styleable.LabelView_labelCenterPadding, 0.0f);
        this.mBottomPadding = attributeSet.getDimension(R$styleable.LabelView_labelBottomPadding, (float) context.getResources().getDimensionPixelSize(R$dimen.default_label_bottom_padding));
        this.mTopDistance = attributeSet.getDimension(R$styleable.LabelView_labelTopDistance, 0.0f);
        this.mBgTriangleColor = attributeSet.getColor(R$styleable.LabelView_backgroundColor, -16776961);
        this.mTextTitleColor = attributeSet.getColor(R$styleable.LabelView_textTitleColor, -1);
        this.mTextContentColor = attributeSet.getColor(R$styleable.LabelView_textContentColor, -1);
        this.mTextTitleSize = attributeSet.getDimension(R$styleable.LabelView_textTitleSize, (float) context.getResources().getDimensionPixelSize(R$dimen.default_label_title_size));
        this.mTextContentSize = attributeSet.getDimension(R$styleable.LabelView_textContentSize, (float) context.getResources().getDimensionPixelSize(R$dimen.default_label_content_size));
        this.mTextTitle = attributeSet.getString(R$styleable.LabelView_textTitle);
        this.mTextContent = attributeSet.getString(R$styleable.LabelView_textContent);
        this.mTextTitleStyle = attributeSet.getInt(R$styleable.LabelView_textTitleStyle, 0);
        this.mTextContentStyle = attributeSet.getInt(R$styleable.LabelView_textContentStyle, 0);
        this.mRouteDegrees = (float) attributeSet.getInt(R$styleable.LabelView_direction, ROTATE_LEFT);
        attributeSet.recycle();
        initAllArt();
        resetAllMeasureSize();
    }

    public void drawLabel(View view, Canvas canvas) {
        if (canvas == null || view == null) {
            throw new IllegalArgumentException("ILabelViewHelper draw canvas or view cant't be null!");
        }
        canvas.save();
        float f = this.mRouteDegrees;
        if (f == -45.0f) {
            canvas.translate((float) ((-this.mBgTriangleWidth) / 2), 0.0f);
            canvas.rotate(this.mRouteDegrees, (float) (this.mBgTriangleWidth / 2), 0.0f);
        } else if (f == 45.0f) {
            double d = (double) this.mBgTriangleHeight;
            double sqrt = Math.sqrt(2.0d);
            Double.isNaN(d);
            canvas.translate((float) (view.getMeasuredWidth() - ((int) (d * sqrt))), (float) (-this.mBgTriangleHeight));
            canvas.rotate(this.mRouteDegrees, 0.0f, (float) this.mBgTriangleHeight);
        }
        view = new Path();
        view.moveTo(0.0f, (float) this.mBgTriangleHeight);
        if (this.mTopDistance < 0.0f) {
            this.mTopDistance = 0.0f;
        }
        f = (float) (this.mBgTriangleWidth / 2);
        float f2 = this.mTopDistance;
        view.lineTo(f - f2, f2);
        f = (float) (this.mBgTriangleWidth / 2);
        f2 = this.mTopDistance;
        view.lineTo(f + f2, f2);
        view.lineTo((float) this.mBgTriangleWidth, (float) this.mBgTriangleHeight);
        view.close();
        this.mBgTrianglePaint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, (float) this.mBgTriangleHeight, new int[]{-46696, -3924646}, null, TileMode.CLAMP));
        canvas.drawPath(view, this.mBgTrianglePaint);
        if (TextUtils.isEmpty(this.mTextTitle) == null) {
            canvas.drawText(this.mTextTitle, (float) (this.mBgTriangleWidth / 2), (this.mTopDistance + this.mTopPadding) + ((float) this.mTextTitleRect.height()), this.mTextTitlePaint);
        }
        if (TextUtils.isEmpty(this.mTextContent) == null) {
            canvas.drawText(this.mTextContent, (float) (this.mBgTriangleWidth / 2), (((this.mTopDistance + this.mTopPadding) + ((float) this.mTextTitleRect.height())) + this.mCenterPadding) + ((float) this.mTextContentRect.height()), this.mTextContentPaint);
        }
        canvas.restore();
    }

    public int getBgTriangleWidth() {
        return this.mBgTriangleWidth;
    }

    public int getBgTriangleHeight() {
        return this.mBgTriangleHeight;
    }

    public void setTextContent(String str) {
        this.mTextContent = str;
        resetAllMeasureSize();
    }

    public String getTextContent() {
        return this.mTextContent;
    }

    public void setTextTitle(String str) {
        this.mTextTitle = str;
        resetAllMeasureSize();
    }

    public String getTextTitle() {
        return this.mTextTitle;
    }

    public void setLabelBackGroundColor(int i) {
        this.mBgTrianglePaint.setColor(i);
    }

    private void initAllArt() {
        this.mTextTitleRect = new Rect();
        this.mTextContentRect = new Rect();
        this.mTextTitlePaint = new Paint(1);
        this.mTextTitlePaint.setColor(this.mTextTitleColor);
        this.mTextTitlePaint.setTextAlign(Align.CENTER);
        this.mTextTitlePaint.setTextSize(this.mTextTitleSize);
        int i = this.mTextTitleStyle;
        if (i == 1) {
            this.mTextTitlePaint.setTypeface(Typeface.SANS_SERIF);
        } else if (i == 2) {
            this.mTextTitlePaint.setTypeface(Typeface.DEFAULT_BOLD);
        }
        this.mTextContentPaint = new Paint(1);
        this.mTextContentPaint.setColor(this.mTextContentColor);
        this.mTextContentPaint.setTextAlign(Align.CENTER);
        this.mTextContentPaint.setTextSize(this.mTextContentSize);
        i = this.mTextContentStyle;
        if (i == 1) {
            this.mTextContentPaint.setTypeface(Typeface.SANS_SERIF);
        } else if (i == 2) {
            this.mTextContentPaint.setTypeface(Typeface.DEFAULT_BOLD);
        }
        this.mBgTrianglePaint = new Paint(1);
        this.mBgTrianglePaint.setColor(this.mBgTriangleColor);
    }

    private void resetAllMeasureSize() {
        if (!TextUtils.isEmpty(this.mTextTitle)) {
            Paint paint = this.mTextTitlePaint;
            String str = this.mTextTitle;
            paint.getTextBounds(str, 0, str.length(), this.mTextTitleRect);
        }
        if (!TextUtils.isEmpty(this.mTextContent)) {
            paint = this.mTextContentPaint;
            str = this.mTextContent;
            paint.getTextBounds(str, 0, str.length(), this.mTextContentRect);
        }
        this.mBgTriangleHeight = (int) (((((this.mTopDistance + this.mTopPadding) + this.mCenterPadding) + this.mBottomPadding) + ((float) this.mTextTitleRect.height())) + ((float) this.mTextContentRect.height()));
        this.mBgTriangleWidth = this.mBgTriangleHeight * 2;
    }

    public void setContentColor(int i) {
        this.mTextContentColor = i;
        this.mTextContentPaint.setColor(i);
    }
}
