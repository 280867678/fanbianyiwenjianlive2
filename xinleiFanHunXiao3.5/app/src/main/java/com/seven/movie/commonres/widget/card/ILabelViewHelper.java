package com.seven.movie.commonres.widget.card;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.seven.movie.commonres.C4053R;

/* loaded from: classes10.dex */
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
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4053R.styleable.LabelView);
        this.mTopPadding = obtainStyledAttributes.getDimension(C4053R.styleable.LabelView_labelTopPadding, context.getResources().getDimensionPixelSize(C4053R.dimen.default_label_top_padding));
        this.mCenterPadding = obtainStyledAttributes.getDimension(C4053R.styleable.LabelView_labelCenterPadding, 0.0f);
        this.mBottomPadding = obtainStyledAttributes.getDimension(C4053R.styleable.LabelView_labelBottomPadding, context.getResources().getDimensionPixelSize(C4053R.dimen.default_label_bottom_padding));
        this.mTopDistance = obtainStyledAttributes.getDimension(C4053R.styleable.LabelView_labelTopDistance, 0.0f);
        this.mBgTriangleColor = obtainStyledAttributes.getColor(C4053R.styleable.LabelView_backgroundColor, -16776961);
        this.mTextTitleColor = obtainStyledAttributes.getColor(C4053R.styleable.LabelView_textTitleColor, -1);
        this.mTextContentColor = obtainStyledAttributes.getColor(C4053R.styleable.LabelView_textContentColor, -1);
        this.mTextTitleSize = obtainStyledAttributes.getDimension(C4053R.styleable.LabelView_textTitleSize, context.getResources().getDimensionPixelSize(C4053R.dimen.default_label_title_size));
        this.mTextContentSize = obtainStyledAttributes.getDimension(C4053R.styleable.LabelView_textContentSize, context.getResources().getDimensionPixelSize(C4053R.dimen.default_label_content_size));
        this.mTextTitle = obtainStyledAttributes.getString(C4053R.styleable.LabelView_textTitle);
        this.mTextContent = obtainStyledAttributes.getString(C4053R.styleable.LabelView_textContent);
        this.mTextTitleStyle = obtainStyledAttributes.getInt(C4053R.styleable.LabelView_textTitleStyle, 0);
        this.mTextContentStyle = obtainStyledAttributes.getInt(C4053R.styleable.LabelView_textContentStyle, 0);
        this.mRouteDegrees = obtainStyledAttributes.getInt(C4053R.styleable.LabelView_direction, ROTATE_LEFT);
        obtainStyledAttributes.recycle();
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
            canvas.translate((-this.mBgTriangleWidth) / 2, 0.0f);
            canvas.rotate(this.mRouteDegrees, this.mBgTriangleWidth / 2, 0.0f);
        } else if (f == 45.0f) {
            double d = this.mBgTriangleHeight;
            double sqrt = Math.sqrt(2.0d);
            Double.isNaN(d);
            canvas.translate(view.getMeasuredWidth() - ((int) (d * sqrt)), -this.mBgTriangleHeight);
            canvas.rotate(this.mRouteDegrees, 0.0f, this.mBgTriangleHeight);
        }
        Path path = new Path();
        path.moveTo(0.0f, this.mBgTriangleHeight);
        if (this.mTopDistance < 0.0f) {
            this.mTopDistance = 0.0f;
        }
        float f2 = this.mTopDistance;
        path.lineTo((this.mBgTriangleWidth / 2) - f2, f2);
        float f3 = this.mTopDistance;
        path.lineTo((this.mBgTriangleWidth / 2) + f3, f3);
        path.lineTo(this.mBgTriangleWidth, this.mBgTriangleHeight);
        path.close();
        this.mBgTrianglePaint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.mBgTriangleHeight, new int[]{-46696, -3924646}, (float[]) null, Shader.TileMode.CLAMP));
        canvas.drawPath(path, this.mBgTrianglePaint);
        if (!TextUtils.isEmpty(this.mTextTitle)) {
            canvas.drawText(this.mTextTitle, this.mBgTriangleWidth / 2, this.mTopDistance + this.mTopPadding + this.mTextTitleRect.height(), this.mTextTitlePaint);
        }
        if (!TextUtils.isEmpty(this.mTextContent)) {
            canvas.drawText(this.mTextContent, this.mBgTriangleWidth / 2, this.mTopDistance + this.mTopPadding + this.mTextTitleRect.height() + this.mCenterPadding + this.mTextContentRect.height(), this.mTextContentPaint);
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
        this.mTextTitlePaint.setTextAlign(Paint.Align.CENTER);
        this.mTextTitlePaint.setTextSize(this.mTextTitleSize);
        int i = this.mTextTitleStyle;
        if (i == 1) {
            this.mTextTitlePaint.setTypeface(Typeface.SANS_SERIF);
        } else if (i == 2) {
            this.mTextTitlePaint.setTypeface(Typeface.DEFAULT_BOLD);
        }
        this.mTextContentPaint = new Paint(1);
        this.mTextContentPaint.setColor(this.mTextContentColor);
        this.mTextContentPaint.setTextAlign(Paint.Align.CENTER);
        this.mTextContentPaint.setTextSize(this.mTextContentSize);
        int i2 = this.mTextContentStyle;
        if (i2 == 1) {
            this.mTextContentPaint.setTypeface(Typeface.SANS_SERIF);
        } else if (i2 == 2) {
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
            Paint paint2 = this.mTextContentPaint;
            String str2 = this.mTextContent;
            paint2.getTextBounds(str2, 0, str2.length(), this.mTextContentRect);
        }
        this.mBgTriangleHeight = (int) (this.mTopDistance + this.mTopPadding + this.mCenterPadding + this.mBottomPadding + this.mTextTitleRect.height() + this.mTextContentRect.height());
        this.mBgTriangleWidth = this.mBgTriangleHeight * 2;
    }

    public void setContentColor(int i) {
        this.mTextContentColor = i;
        this.mTextContentPaint.setColor(i);
    }
}
