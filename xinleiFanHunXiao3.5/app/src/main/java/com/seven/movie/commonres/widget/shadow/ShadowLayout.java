package com.seven.movie.commonres.widget.shadow;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.seven.movie.commonres.C4053R;

/* loaded from: classes10.dex */
public class ShadowLayout extends FrameLayout {
    private int angle;
    private int bottomPadding;
    private boolean bottomShow;
    private int centerColor;
    private int clickAbleFalseColor;
    private Drawable clickAbleFalseDrawable;
    private int endColor;
    private View firstView;
    private boolean isClickable;
    private boolean isShowShadow;
    private boolean isSym;
    private Drawable layoutBackground;
    private Drawable layoutBackground_true;
    private int leftPadding;
    private boolean leftShow;
    private int mBackGroundColor;
    private int mBackGroundColor_true;
    private float mCornerRadius;
    private float mCornerRadius_leftBottom;
    private float mCornerRadius_leftTop;
    private float mCornerRadius_rightBottom;
    private float mCornerRadius_rightTop;
    private float mDx;
    private float mDy;
    private int mShadowColor;
    private float mShadowLimit;
    private TextView mTextView;
    private int mTextViewResId;
    private View.OnClickListener onClickListener;
    private Paint paint;
    private Paint paint_stroke;
    private RectF rectf;
    private int rightPadding;
    private boolean rightShow;
    private int selectorType;
    private Paint shadowPaint;
    private int startColor;
    private int stroke_color;
    private int stroke_color_true;
    private float stroke_with;
    private String text;
    private int textColor;
    private int textColor_true;
    private String text_true;
    private int topPadding;
    private boolean topShow;

    public ShadowLayout(Context context) {
        this(context, null);
    }

    public ShadowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShadowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.clickAbleFalseColor = -101;
        this.mBackGroundColor_true = -101;
        this.rectf = new RectF();
        this.selectorType = 1;
        this.isShowShadow = true;
        this.mTextViewResId = -1;
        initView(context, attributeSet);
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        super.setClickable(z);
        this.isClickable = z;
        changeSwitchClickable();
        if (this.isClickable) {
            super.setOnClickListener(this.onClickListener);
        }
        Paint paint = this.paint;
        if (paint != null && this.startColor != -101 && this.endColor != -101) {
            gradient(paint);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
        if (this.isClickable) {
            super.setOnClickListener(onClickListener);
        }
    }

    public void changeSwitchClickable() {
        View view;
        if (this.selectorType == 1 && (view = this.firstView) != null) {
            if (this.isClickable) {
                Drawable drawable = this.layoutBackground;
                if (drawable != null) {
                    setmBackGround(drawable);
                } else if (view.getBackground() != null) {
                    this.firstView.getBackground().setAlpha(0);
                }
                this.paint.setColor(this.mBackGroundColor);
                postInvalidate();
            } else if (this.clickAbleFalseColor != -101) {
                if (this.layoutBackground != null) {
                    view.getBackground().setAlpha(0);
                }
                this.paint.setColor(this.clickAbleFalseColor);
                postInvalidate();
            } else {
                Drawable drawable2 = this.clickAbleFalseDrawable;
                if (drawable2 != null) {
                    setmBackGround(drawable2);
                    this.paint.setColor(Color.parseColor("#00000000"));
                    postInvalidate();
                }
            }
        }
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        super.setSelected(z);
        if (getWidth() == 0) {
            addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.seven.movie.commonres.widget.shadow.ShadowLayout.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    ShadowLayout.this.removeOnLayoutChangeListener(this);
                    ShadowLayout shadowLayout = ShadowLayout.this;
                    shadowLayout.setSelected(shadowLayout.isSelected());
                }
            });
        } else if (this.selectorType == 2) {
            if (z) {
                int i = this.mBackGroundColor_true;
                if (i != -101) {
                    this.paint.setColor(i);
                }
                this.paint.setShader(null);
                int i2 = this.stroke_color_true;
                if (i2 != -101) {
                    this.paint_stroke.setColor(i2);
                }
                Drawable drawable = this.layoutBackground_true;
                if (drawable != null) {
                    setmBackGround(drawable);
                }
                TextView textView = this.mTextView;
                if (textView != null) {
                    textView.setTextColor(this.textColor_true);
                    if (!TextUtils.isEmpty(this.text_true)) {
                        this.mTextView.setText(this.text_true);
                    }
                }
            } else {
                this.paint.setColor(this.mBackGroundColor);
                if (this.startColor != -101) {
                    gradient(this.paint);
                }
                int i3 = this.stroke_color;
                if (i3 != -101) {
                    this.paint_stroke.setColor(i3);
                }
                Drawable drawable2 = this.layoutBackground;
                if (drawable2 != null) {
                    setmBackGround(drawable2);
                }
                TextView textView2 = this.mTextView;
                if (textView2 != null) {
                    textView2.setTextColor(this.textColor);
                    if (!TextUtils.isEmpty(this.text)) {
                        this.mTextView.setText(this.text);
                    }
                }
            }
            postInvalidate();
        }
    }

    public void setShadowHidden(boolean z) {
        this.isShowShadow = !z;
        if (getWidth() != 0 && getHeight() != 0) {
            setBackgroundCompat(getWidth(), getHeight());
        }
    }

    public void setShadowOffsetX(float f) {
        if (this.isShowShadow) {
            float abs = Math.abs(f);
            float f2 = this.mShadowLimit;
            if (abs <= f2) {
                this.mDx = f;
            } else if (f > 0.0f) {
                this.mDx = f2;
            } else {
                this.mDx = -f2;
            }
            setPadding();
        }
    }

    public void setShadowOffsetY(float f) {
        if (this.isShowShadow) {
            float abs = Math.abs(f);
            float f2 = this.mShadowLimit;
            if (abs <= f2) {
                this.mDy = f;
            } else if (f > 0.0f) {
                this.mDy = f2;
            } else {
                this.mDy = -f2;
            }
            setPadding();
        }
    }

    public float getCornerRadius() {
        return this.mCornerRadius;
    }

    public void setCornerRadius(int i) {
        this.mCornerRadius = i;
        if (getWidth() != 0 && getHeight() != 0) {
            setBackgroundCompat(getWidth(), getHeight());
        }
    }

    public float getShadowLimit() {
        return this.mShadowLimit;
    }

    public void setShadowLimit(int i) {
        if (this.isShowShadow) {
            int dimension = (int) getContext().getResources().getDimension(C4053R.dimen.dp5);
            if (i >= dimension) {
                this.mShadowLimit = i;
            } else {
                this.mShadowLimit = dimension;
            }
            setPadding();
        }
    }

    public void setShadowColor(int i) {
        this.mShadowColor = i;
        if (getWidth() != 0 && getHeight() != 0) {
            setBackgroundCompat(getWidth(), getHeight());
        }
    }

    public void setSpecialCorner(int i, int i2, int i3, int i4) {
        this.mCornerRadius_leftTop = i;
        this.mCornerRadius_rightTop = i2;
        this.mCornerRadius_leftBottom = i3;
        this.mCornerRadius_rightBottom = i4;
        if (getWidth() != 0 && getHeight() != 0) {
            setBackgroundCompat(getWidth(), getHeight());
        }
    }

    public void setShadowHiddenTop(boolean z) {
        this.topShow = !z;
        setPadding();
    }

    public void setShadowHiddenBottom(boolean z) {
        this.bottomShow = !z;
        setPadding();
    }

    public void setShadowHiddenRight(boolean z) {
        this.rightShow = !z;
        setPadding();
    }

    public void setShadowHiddenLeft(boolean z) {
        this.leftShow = !z;
        setPadding();
    }

    public void setLayoutBackground(int i) {
        if (this.layoutBackground_true == null) {
            this.mBackGroundColor = i;
            if (this.selectorType != 2) {
                this.paint.setColor(this.mBackGroundColor);
            } else if (!isSelected()) {
                this.paint.setColor(this.mBackGroundColor);
            }
            postInvalidate();
            return;
        }
        throw new UnsupportedOperationException("使用了ShadowLayout_hl_layoutBackground_true属性，要与ShadowLayout_hl_layoutBackground属性统一为颜色");
    }

    public void setLayoutBackgroundTrue(int i) {
        if (this.layoutBackground == null) {
            this.mBackGroundColor_true = i;
            if (this.selectorType == 2 && isSelected()) {
                this.paint.setColor(this.mBackGroundColor_true);
            }
            postInvalidate();
            return;
        }
        throw new UnsupportedOperationException("使用了ShadowLayout_hl_layoutBackground属性，要与ShadowLayout_hl_layoutBackground_true属性统一为颜色");
    }

    public void setStrokeColor(int i) {
        this.stroke_color = i;
        if (this.selectorType != 2) {
            this.paint_stroke.setColor(this.stroke_color);
        } else if (!isSelected()) {
            this.paint_stroke.setColor(this.stroke_color);
        }
        postInvalidate();
    }

    public void setStrokeColorTrue(int i) {
        this.stroke_color_true = i;
        if (this.selectorType == 2 && isSelected()) {
            this.paint_stroke.setColor(this.stroke_color_true);
        }
        postInvalidate();
    }

    public void setStrokeWidth(int i) {
        this.stroke_with = i;
        if (this.stroke_with > dip2px(7.0f)) {
            this.stroke_with = dip2px(5.0f);
        }
        this.paint_stroke.setStrokeWidth(this.stroke_with);
        postInvalidate();
    }

    @Override // android.view.View
    @RequiresApi(api = 16)
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i = this.mTextViewResId;
        if (i != -1) {
            this.mTextView = (TextView) findViewById(i);
            TextView textView = this.mTextView;
            if (textView != null) {
                if (this.textColor == -101) {
                    this.textColor = textView.getCurrentTextColor();
                }
                if (this.textColor_true == -101) {
                    this.textColor_true = this.mTextView.getCurrentTextColor();
                }
                this.mTextView.setTextColor(this.textColor);
                if (!TextUtils.isEmpty(this.text)) {
                    this.mTextView.setText(this.text);
                }
            } else {
                throw new NullPointerException("ShadowLayout找不到hl_bindTextView，请确保绑定的资源id在ShadowLayout内");
            }
        }
        this.firstView = getChildAt(0);
        if (this.firstView == null) {
            this.firstView = this;
            this.isShowShadow = false;
        }
        if (this.firstView != null && this.selectorType != 2) {
            if (this.isClickable) {
                setmBackGround(this.layoutBackground);
                return;
            }
            setmBackGround(this.clickAbleFalseDrawable);
            int i2 = this.clickAbleFalseColor;
            if (i2 != -101) {
                this.paint.setColor(i2);
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i > 0 && i2 > 0) {
            setBackgroundCompat(i, i2);
            if (this.startColor != -101) {
                gradient(this.paint);
            }
        }
    }

    private void initView(Context context, AttributeSet attributeSet) {
        initAttributes(attributeSet);
        this.shadowPaint = new Paint();
        this.shadowPaint.setAntiAlias(true);
        this.shadowPaint.setStyle(Paint.Style.FILL);
        this.paint_stroke = new Paint();
        this.paint_stroke.setAntiAlias(true);
        this.paint_stroke.setStyle(Paint.Style.STROKE);
        this.paint_stroke.setStrokeWidth(this.stroke_with);
        int i = this.stroke_color;
        if (i != -101) {
            this.paint_stroke.setColor(i);
        }
        this.paint = new Paint(1);
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setColor(this.mBackGroundColor);
        setPadding();
    }

    public void gradient(Paint paint) {
        if (!this.isClickable) {
            paint.setShader(null);
            return;
        }
        int i = this.centerColor;
        int[] iArr = i == -101 ? new int[]{this.startColor, this.endColor} : new int[]{this.startColor, i, this.endColor};
        int i2 = this.angle;
        if (i2 < 0) {
            this.angle = (i2 % 360) + 360;
        }
        switch ((this.angle % 360) / 45) {
            case 0:
                paint.setShader(new LinearGradient(this.leftPadding, this.topPadding, getWidth() - this.rightPadding, this.topPadding, iArr, (float[]) null, Shader.TileMode.CLAMP));
                return;
            case 1:
                paint.setShader(new LinearGradient(this.leftPadding, getHeight() - this.bottomPadding, getWidth() - this.rightPadding, this.topPadding, iArr, (float[]) null, Shader.TileMode.CLAMP));
                return;
            case 2:
                int width = getWidth() - this.rightPadding;
                int i3 = this.leftPadding;
                float f = ((width - i3) / 2) + i3;
                paint.setShader(new LinearGradient(f, getHeight() - this.bottomPadding, f, this.topPadding, iArr, (float[]) null, Shader.TileMode.CLAMP));
                return;
            case 3:
                paint.setShader(new LinearGradient(getWidth() - this.rightPadding, getHeight() - this.bottomPadding, this.leftPadding, this.topPadding, iArr, (float[]) null, Shader.TileMode.CLAMP));
                return;
            case 4:
                float width2 = getWidth() - this.rightPadding;
                int i4 = this.topPadding;
                paint.setShader(new LinearGradient(width2, i4, this.leftPadding, i4, iArr, (float[]) null, Shader.TileMode.CLAMP));
                return;
            case 5:
                paint.setShader(new LinearGradient(getWidth() - this.rightPadding, this.topPadding, this.leftPadding, getHeight() - this.bottomPadding, iArr, (float[]) null, Shader.TileMode.CLAMP));
                return;
            case 6:
                int width3 = getWidth() - this.rightPadding;
                int i5 = this.leftPadding;
                float f2 = ((width3 - i5) / 2) + i5;
                paint.setShader(new LinearGradient(f2, this.topPadding, f2, getHeight() - this.bottomPadding, iArr, (float[]) null, Shader.TileMode.CLAMP));
                return;
            case 7:
                paint.setShader(new LinearGradient(this.leftPadding, this.topPadding, getWidth() - this.rightPadding, getHeight() - this.bottomPadding, iArr, (float[]) null, Shader.TileMode.CLAMP));
                return;
            default:
                return;
        }
    }

    public int dip2px(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setPadding() {
        if (this.isShowShadow) {
            float f = this.mShadowLimit;
            if (f > 0.0f) {
                if (this.isSym) {
                    int abs = (int) (f + Math.abs(this.mDx));
                    int abs2 = (int) (this.mShadowLimit + Math.abs(this.mDy));
                    if (this.leftShow) {
                        this.leftPadding = abs;
                    } else {
                        this.leftPadding = 0;
                    }
                    if (this.topShow) {
                        this.topPadding = abs2;
                    } else {
                        this.topPadding = 0;
                    }
                    if (this.rightShow) {
                        this.rightPadding = abs;
                    } else {
                        this.rightPadding = 0;
                    }
                    if (this.bottomShow) {
                        this.bottomPadding = abs2;
                    } else {
                        this.bottomPadding = 0;
                    }
                } else {
                    float abs3 = Math.abs(this.mDy);
                    float f2 = this.mShadowLimit;
                    if (abs3 > f2) {
                        if (this.mDy > 0.0f) {
                            this.mDy = f2;
                        } else {
                            this.mDy = 0.0f - f2;
                        }
                    }
                    float abs4 = Math.abs(this.mDx);
                    float f3 = this.mShadowLimit;
                    if (abs4 > f3) {
                        if (this.mDx > 0.0f) {
                            this.mDx = f3;
                        } else {
                            this.mDx = 0.0f - f3;
                        }
                    }
                    if (this.topShow) {
                        this.topPadding = (int) (this.mShadowLimit - this.mDy);
                    } else {
                        this.topPadding = 0;
                    }
                    if (this.bottomShow) {
                        this.bottomPadding = (int) (this.mShadowLimit + this.mDy);
                    } else {
                        this.bottomPadding = 0;
                    }
                    if (this.rightShow) {
                        this.rightPadding = (int) (this.mShadowLimit - this.mDx);
                    } else {
                        this.rightPadding = 0;
                    }
                    if (this.leftShow) {
                        this.leftPadding = (int) (this.mShadowLimit + this.mDx);
                    } else {
                        this.leftPadding = 0;
                    }
                }
                setPadding(this.leftPadding, this.topPadding, this.rightPadding, this.bottomPadding);
            }
        }
    }

    private void setBackgroundCompat(int i, int i2) {
        if (this.isShowShadow) {
            isAddAlpha(this.mShadowColor);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(createShadowBitmap(i, i2, this.mCornerRadius, this.mShadowLimit, this.mDx, this.mDy, this.mShadowColor, 0));
            if (Build.VERSION.SDK_INT <= 16) {
                setBackgroundDrawable(bitmapDrawable);
            } else {
                setBackground(bitmapDrawable);
            }
        } else if (getChildAt(0) == null) {
            Drawable drawable = this.layoutBackground;
            if (drawable != null) {
                this.firstView = this;
                if (this.isClickable) {
                    setmBackGround(drawable);
                } else {
                    changeSwitchClickable();
                }
            } else {
                setBackgroundColor(Color.parseColor("#00000000"));
            }
        } else {
            setBackgroundColor(Color.parseColor("#00000000"));
        }
    }

    private void initAttributes(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4053R.styleable.ShadowLayout);
        if (obtainStyledAttributes != null) {
            try {
                this.isShowShadow = !obtainStyledAttributes.getBoolean(C4053R.styleable.ShadowLayout_hl_shadowHidden, false);
                this.leftShow = !obtainStyledAttributes.getBoolean(C4053R.styleable.ShadowLayout_hl_shadowHiddenLeft, false);
                this.rightShow = !obtainStyledAttributes.getBoolean(C4053R.styleable.ShadowLayout_hl_shadowHiddenRight, false);
                this.bottomShow = !obtainStyledAttributes.getBoolean(C4053R.styleable.ShadowLayout_hl_shadowHiddenBottom, false);
                this.topShow = !obtainStyledAttributes.getBoolean(C4053R.styleable.ShadowLayout_hl_shadowHiddenTop, false);
                this.mCornerRadius = obtainStyledAttributes.getDimension(C4053R.styleable.ShadowLayout_hl_cornerRadius, 0.0f);
                this.mCornerRadius_leftTop = obtainStyledAttributes.getDimension(C4053R.styleable.ShadowLayout_hl_cornerRadius_leftTop, -1.0f);
                this.mCornerRadius_leftBottom = obtainStyledAttributes.getDimension(C4053R.styleable.ShadowLayout_hl_cornerRadius_leftBottom, -1.0f);
                this.mCornerRadius_rightTop = obtainStyledAttributes.getDimension(C4053R.styleable.ShadowLayout_hl_cornerRadius_rightTop, -1.0f);
                this.mCornerRadius_rightBottom = obtainStyledAttributes.getDimension(C4053R.styleable.ShadowLayout_hl_cornerRadius_rightBottom, -1.0f);
                this.mShadowLimit = obtainStyledAttributes.getDimension(C4053R.styleable.ShadowLayout_hl_shadowLimit, 0.0f);
                if (this.mShadowLimit == 0.0f) {
                    this.isShowShadow = false;
                } else {
                    float dimension = (int) getContext().getResources().getDimension(C4053R.dimen.dp5);
                    if (this.mShadowLimit < dimension) {
                        this.mShadowLimit = dimension;
                    }
                }
                this.mDx = obtainStyledAttributes.getDimension(C4053R.styleable.ShadowLayout_hl_shadowOffsetX, 0.0f);
                this.mDy = obtainStyledAttributes.getDimension(C4053R.styleable.ShadowLayout_hl_shadowOffsetY, 0.0f);
                this.mShadowColor = obtainStyledAttributes.getColor(C4053R.styleable.ShadowLayout_hl_shadowColor, getResources().getColor(C4053R.C4056color.default_shadow_color));
                this.selectorType = obtainStyledAttributes.getInt(C4053R.styleable.ShadowLayout_hl_shapeMode, 1);
                this.isSym = obtainStyledAttributes.getBoolean(C4053R.styleable.ShadowLayout_hl_shadowSymmetry, true);
                this.mBackGroundColor = getResources().getColor(C4053R.C4056color.default_shadow_color);
                Drawable drawable = obtainStyledAttributes.getDrawable(C4053R.styleable.ShadowLayout_hl_layoutBackground);
                if (drawable != null) {
                    if (drawable instanceof ColorDrawable) {
                        this.mBackGroundColor = ((ColorDrawable) drawable).getColor();
                    } else {
                        this.layoutBackground = drawable;
                    }
                }
                Drawable drawable2 = obtainStyledAttributes.getDrawable(C4053R.styleable.ShadowLayout_hl_layoutBackground_true);
                if (drawable2 != null) {
                    if (drawable2 instanceof ColorDrawable) {
                        this.mBackGroundColor_true = ((ColorDrawable) drawable2).getColor();
                    } else {
                        this.layoutBackground_true = drawable2;
                    }
                }
                if (!(this.mBackGroundColor_true == -101 || this.layoutBackground == null)) {
                    throw new UnsupportedOperationException("使用了ShadowLayout_hl_layoutBackground_true属性，必须先设置ShadowLayout_hl_layoutBackground属性。且设置颜色时，必须保持都为颜色");
                }
                if (this.layoutBackground == null && this.layoutBackground_true != null) {
                    throw new UnsupportedOperationException("使用了ShadowLayout_hl_layoutBackground_true属性，必须先设置ShadowLayout_hl_layoutBackground属性。且设置图片时，必须保持都为图片");
                }
                this.stroke_color = obtainStyledAttributes.getColor(C4053R.styleable.ShadowLayout_hl_strokeColor, -101);
                this.stroke_color_true = obtainStyledAttributes.getColor(C4053R.styleable.ShadowLayout_hl_strokeColor_true, -101);
                if (this.stroke_color == -101 && this.stroke_color_true != -101) {
                    throw new UnsupportedOperationException("使用了ShadowLayout_hl_strokeColor_true属性，必须先设置ShadowLayout_hl_strokeColor属性");
                }
                this.stroke_with = obtainStyledAttributes.getDimension(C4053R.styleable.ShadowLayout_hl_strokeWith, dip2px(1.0f));
                if (this.stroke_with > dip2px(7.0f)) {
                    this.stroke_with = dip2px(5.0f);
                }
                Drawable drawable3 = obtainStyledAttributes.getDrawable(C4053R.styleable.ShadowLayout_hl_layoutBackground_clickFalse);
                if (drawable3 != null) {
                    if (drawable3 instanceof ColorDrawable) {
                        this.clickAbleFalseColor = ((ColorDrawable) drawable3).getColor();
                    } else {
                        this.clickAbleFalseDrawable = drawable3;
                    }
                }
                this.startColor = obtainStyledAttributes.getColor(C4053R.styleable.ShadowLayout_hl_startColor, -101);
                this.centerColor = obtainStyledAttributes.getColor(C4053R.styleable.ShadowLayout_hl_centerColor, -101);
                this.endColor = obtainStyledAttributes.getColor(C4053R.styleable.ShadowLayout_hl_endColor, -101);
                if (this.startColor != -101 && this.endColor == -101) {
                    throw new UnsupportedOperationException("使用了ShadowLayout_hl_startColor渐变起始色，必须搭配终止色ShadowLayout_hl_endColor");
                }
                this.angle = obtainStyledAttributes.getInt(C4053R.styleable.ShadowLayout_hl_angle, 0);
                if (this.angle % 45 == 0) {
                    if (this.selectorType == 3) {
                        if (this.mBackGroundColor == -101 || this.mBackGroundColor_true == -101) {
                            throw new NullPointerException("使用了ShadowLayout的水波纹，必须设置使用了ShadowLayout_hl_layoutBackground和使用了ShadowLayout_hl_layoutBackground_true属性，且为颜色值");
                        } else if (this.layoutBackground != null) {
                            this.selectorType = 1;
                        }
                    }
                    this.mTextViewResId = obtainStyledAttributes.getResourceId(C4053R.styleable.ShadowLayout_hl_bindTextView, -1);
                    this.textColor = obtainStyledAttributes.getColor(C4053R.styleable.ShadowLayout_hl_textColor, -101);
                    this.textColor_true = obtainStyledAttributes.getColor(C4053R.styleable.ShadowLayout_hl_textColor_true, -101);
                    this.text = obtainStyledAttributes.getString(C4053R.styleable.ShadowLayout_hl_text);
                    this.text_true = obtainStyledAttributes.getString(C4053R.styleable.ShadowLayout_hl_text_true);
                    this.isClickable = obtainStyledAttributes.getBoolean(C4053R.styleable.ShadowLayout_clickable, true);
                    setClickable(this.isClickable);
                    return;
                }
                throw new IllegalArgumentException("Linear gradient requires 'angle' attribute to be a multiple of 45");
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
    }

    private Bitmap createShadowBitmap(int i, int i2, float f, float f2, float f3, float f4, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        float f5 = f3 / 4.0f;
        float f6 = f4 / 4.0f;
        int i9 = i / 4;
        if (i9 == 0) {
            i9 = 1;
        }
        int i10 = i2 / 4;
        if (i10 == 0) {
            i10 = 1;
        }
        float f7 = f / 4.0f;
        float f8 = f2 / 4.0f;
        Bitmap createBitmap = Bitmap.createBitmap(i9, i10, Bitmap.Config.ARGB_4444);
        Canvas canvas = new Canvas(createBitmap);
        RectF rectF = new RectF(this.leftShow ? f8 : Math.max(Math.max(f7, this.mCornerRadius_leftTop), Math.max(f7, this.mCornerRadius_leftBottom)), this.topShow ? f8 : Math.max(Math.max(f7, this.mCornerRadius_leftTop), Math.max(f7, this.mCornerRadius_rightTop)), this.rightShow ? i9 - f8 : i9 - Math.max(Math.max(f7, this.mCornerRadius_rightTop), Math.max(f7, this.mCornerRadius_rightBottom)), this.bottomShow ? i10 - f8 : i10 - Math.max(Math.max(f7, this.mCornerRadius_leftBottom), Math.max(f7, this.mCornerRadius_rightBottom)));
        if (this.isSym) {
            if (f6 > 0.0f) {
                rectF.top += f6;
                rectF.bottom -= f6;
            } else if (f6 < 0.0f) {
                rectF.top += Math.abs(f6);
                rectF.bottom -= Math.abs(f6);
            }
            if (f5 > 0.0f) {
                rectF.left += f5;
                rectF.right -= f5;
            } else if (f5 < 0.0f) {
                rectF.left += Math.abs(f5);
                rectF.right -= Math.abs(f5);
            }
        } else {
            rectF.top -= f6;
            rectF.bottom -= f6;
            rectF.right -= f5;
            rectF.left -= f5;
        }
        this.shadowPaint.setColor(i4);
        if (!isInEditMode()) {
            this.shadowPaint.setShadowLayer(f8 / 2.0f, f5, f6, i3);
        }
        if (this.mCornerRadius_leftBottom == -1.0f && this.mCornerRadius_leftTop == -1.0f && this.mCornerRadius_rightTop == -1.0f && this.mCornerRadius_rightBottom == -1.0f) {
            canvas.drawRoundRect(rectF, f7, f7, this.shadowPaint);
        } else {
            RectF rectF2 = this.rectf;
            rectF2.left = this.leftPadding;
            rectF2.top = this.topPadding;
            rectF2.right = getWidth() - this.rightPadding;
            this.rectf.bottom = getHeight() - this.bottomPadding;
            this.shadowPaint.setAntiAlias(true);
            float f9 = this.mCornerRadius_leftTop;
            if (f9 == -1.0f) {
                i5 = ((int) this.mCornerRadius) / 4;
            } else {
                i5 = ((int) f9) / 4;
            }
            float f10 = this.mCornerRadius_leftBottom;
            if (f10 == -1.0f) {
                i6 = ((int) this.mCornerRadius) / 4;
            } else {
                i6 = ((int) f10) / 4;
            }
            float f11 = this.mCornerRadius_rightTop;
            if (f11 == -1.0f) {
                i7 = ((int) this.mCornerRadius) / 4;
            } else {
                i7 = ((int) f11) / 4;
            }
            float f12 = this.mCornerRadius_rightBottom;
            if (f12 == -1.0f) {
                i8 = ((int) this.mCornerRadius) / 4;
            } else {
                i8 = ((int) f12) / 4;
            }
            float f13 = i5;
            float f14 = i7;
            float f15 = i8;
            float f16 = i6;
            float[] fArr = {f13, f13, f14, f14, f15, f15, f16, f16};
            Path path = new Path();
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.drawPath(path, this.shadowPaint);
        }
        return createBitmap;
    }

    @Override // android.view.ViewGroup, android.view.View
    @RequiresApi(api = 21)
    protected void dispatchDraw(Canvas canvas) {
        RectF rectF = this.rectf;
        int i = (int) (rectF.bottom - rectF.top);
        if (getChildAt(0) != null) {
            if (this.mCornerRadius_leftTop == -1.0f && this.mCornerRadius_leftBottom == -1.0f && this.mCornerRadius_rightTop == -1.0f && this.mCornerRadius_rightBottom == -1.0f) {
                float f = i / 2;
                if (this.mCornerRadius > f) {
                    Path path = new Path();
                    path.addRoundRect(this.rectf, f, f, Path.Direction.CW);
                    canvas.clipPath(path);
                } else {
                    Path path2 = new Path();
                    RectF rectF2 = this.rectf;
                    float f2 = this.mCornerRadius;
                    path2.addRoundRect(rectF2, f2, f2, Path.Direction.CW);
                    canvas.clipPath(path2);
                }
            } else {
                float[] cornerValue = getCornerValue(i);
                Path path3 = new Path();
                path3.addRoundRect(this.leftPadding, this.topPadding, getWidth() - this.rightPadding, getHeight() - this.bottomPadding, cornerValue, Path.Direction.CW);
                canvas.clipPath(path3);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.rectf;
        rectF.left = this.leftPadding;
        rectF.top = this.topPadding;
        rectF.right = getWidth() - this.rightPadding;
        this.rectf.bottom = getHeight() - this.bottomPadding;
        RectF rectF2 = this.rectf;
        int i = (int) (rectF2.bottom - rectF2.top);
        if (getChildAt(0) == null) {
            return;
        }
        if (this.mCornerRadius_leftTop == -1.0f && this.mCornerRadius_leftBottom == -1.0f && this.mCornerRadius_rightTop == -1.0f && this.mCornerRadius_rightBottom == -1.0f) {
            float f = this.mCornerRadius;
            float f2 = i / 2;
            if (f > f2) {
                if (this.selectorType != 3) {
                    if (this.layoutBackground == null && this.layoutBackground_true == null) {
                        canvas.drawRoundRect(this.rectf, f2, f2, this.paint);
                        if (this.stroke_color != -101) {
                            RectF rectF3 = this.rectf;
                            float f3 = rectF3.bottom;
                            float f4 = rectF3.top;
                            float f5 = this.stroke_with;
                            float f6 = ((i * ((int) (((f3 - (f5 / 2.0f)) - f4) - (f5 / 2.0f)))) / 2) / ((int) (f3 - f4));
                            canvas.drawRoundRect(new RectF(rectF3.left + (f5 / 2.0f), f4 + (f5 / 2.0f), rectF3.right - (f5 / 2.0f), f3 - (f5 / 2.0f)), f6, f6, this.paint_stroke);
                        }
                    }
                } else if (Build.VERSION.SDK_INT >= 21) {
                    ripple(getCornerValue(i));
                }
            } else if (this.selectorType != 3) {
                if (this.layoutBackground == null && this.layoutBackground_true == null) {
                    canvas.drawRoundRect(this.rectf, f, f, this.paint);
                    if (this.stroke_color != -101) {
                        RectF rectF4 = this.rectf;
                        float f7 = rectF4.bottom;
                        float f8 = rectF4.top;
                        float f9 = this.stroke_with;
                        int i2 = (int) ((this.mCornerRadius * ((int) (((f7 - (f9 / 2.0f)) - f8) - (f9 / 2.0f)))) / ((int) (f7 - f8)));
                        RectF rectF5 = new RectF(rectF4.left + (f9 / 2.0f), f8 + (f9 / 2.0f), rectF4.right - (f9 / 2.0f), f7 - (f9 / 2.0f));
                        float f10 = i2;
                        canvas.drawRoundRect(rectF5, f10, f10, this.paint_stroke);
                    }
                }
            } else if (Build.VERSION.SDK_INT >= 21) {
                ripple(getCornerValue(i));
            }
        } else if (this.layoutBackground == null && this.layoutBackground_true == null) {
            setSpaceCorner(canvas, i);
        }
    }

    public float[] getCornerValue(int i) {
        float f = this.mCornerRadius_leftTop;
        if (f == -1.0f) {
            f = this.mCornerRadius;
        }
        int i2 = (int) f;
        int i3 = i / 2;
        if (i2 > i3) {
            i2 = i3;
        }
        float f2 = this.mCornerRadius_rightTop;
        if (f2 == -1.0f) {
            f2 = this.mCornerRadius;
        }
        int i4 = (int) f2;
        if (i4 > i3) {
            i4 = i3;
        }
        float f3 = this.mCornerRadius_rightBottom;
        if (f3 == -1.0f) {
            f3 = this.mCornerRadius;
        }
        int i5 = (int) f3;
        if (i5 > i3) {
            i5 = i3;
        }
        float f4 = this.mCornerRadius_leftBottom;
        int i6 = f4 == -1.0f ? (int) this.mCornerRadius : (int) f4;
        if (i6 <= i3) {
            i3 = i6;
        }
        float f5 = i2;
        float f6 = i4;
        float f7 = i5;
        float f8 = i3;
        return new float[]{f5, f5, f6, f6, f7, f7, f8, f8};
    }

    public float[] getCornerValueOther(int i, int i2) {
        int i3 = i - (i2 * 2);
        float f = this.mCornerRadius_leftTop;
        if (f == -1.0f) {
            f = this.mCornerRadius;
        }
        int i4 = (int) f;
        int i5 = i3 / 2;
        if (i4 > i5) {
            i4 = i5;
        }
        float f2 = this.mCornerRadius_rightTop;
        if (f2 == -1.0f) {
            f2 = this.mCornerRadius;
        }
        int i6 = (int) f2;
        if (i6 > i5) {
            i6 = i5;
        }
        float f3 = this.mCornerRadius_rightBottom;
        if (f3 == -1.0f) {
            f3 = this.mCornerRadius;
        }
        int i7 = (int) f3;
        if (i7 > i5) {
            i7 = i5;
        }
        float f4 = this.mCornerRadius_leftBottom;
        int i8 = f4 == -1.0f ? (int) this.mCornerRadius : (int) f4;
        if (i8 <= i5) {
            i5 = i8;
        }
        float f5 = i4 - i2;
        float f6 = i6 - i2;
        float f7 = i7 - i2;
        float f8 = i5 - i2;
        return new float[]{f5, f5, f6, f6, f7, f7, f8, f8};
    }

    private void setSpaceCorner(Canvas canvas, int i) {
        float[] cornerValue = getCornerValue(i);
        if (this.stroke_color != -101) {
            if (this.selectorType != 3) {
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(cornerValue, null, null));
                if (this.paint.getShader() != null) {
                    shapeDrawable.getPaint().setShader(this.paint.getShader());
                } else {
                    shapeDrawable.getPaint().setColor(this.paint.getColor());
                }
                shapeDrawable.setBounds(this.leftPadding, this.topPadding, getWidth() - this.rightPadding, getHeight() - this.bottomPadding);
                shapeDrawable.draw(canvas);
                ShapeDrawable shapeDrawable2 = new ShapeDrawable(new RoundRectShape(getCornerValueOther(i, (int) this.stroke_with), null, null));
                shapeDrawable2.getPaint().setColor(this.paint_stroke.getColor());
                shapeDrawable2.getPaint().setStyle(Paint.Style.STROKE);
                shapeDrawable2.getPaint().setStrokeWidth(this.stroke_with);
                float f = this.stroke_with;
                shapeDrawable2.setBounds((int) (this.leftPadding + (f / 2.0f)), (int) (this.topPadding + (f / 2.0f)), (int) ((getWidth() - this.rightPadding) - (this.stroke_with / 2.0f)), (int) ((getHeight() - this.bottomPadding) - (this.stroke_with / 2.0f)));
                shapeDrawable2.draw(canvas);
            } else if (Build.VERSION.SDK_INT >= 21) {
                ripple(cornerValue);
            }
        } else if (this.selectorType != 3) {
            ShapeDrawable shapeDrawable3 = new ShapeDrawable(new RoundRectShape(cornerValue, null, null));
            if (this.paint.getShader() != null) {
                shapeDrawable3.getPaint().setShader(this.paint.getShader());
            } else {
                shapeDrawable3.getPaint().setColor(this.paint.getColor());
            }
            shapeDrawable3.setBounds(this.leftPadding, this.topPadding, getWidth() - this.rightPadding, getHeight() - this.bottomPadding);
            shapeDrawable3.draw(canvas);
        } else if (Build.VERSION.SDK_INT >= 21) {
            ripple(cornerValue);
        }
    }

    @RequiresApi(api = 21)
    private void ripple(float[] fArr) {
        int i = this.mBackGroundColor;
        int i2 = this.mBackGroundColor_true;
        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{16842919}, new int[]{16842908}, new int[]{16843518}, new int[0]}, new int[]{i2, i2, i2, i});
        RoundRectShape roundRectShape = new RoundRectShape(fArr, null, null);
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setShape(roundRectShape);
        shapeDrawable.getPaint().setStyle(Paint.Style.FILL);
        if (this.startColor != -101) {
            gradient(shapeDrawable.getPaint());
        } else {
            shapeDrawable.getPaint().setColor(i);
        }
        ShapeDrawable shapeDrawable2 = new ShapeDrawable();
        shapeDrawable2.setShape(roundRectShape);
        shapeDrawable2.getPaint().setStyle(Paint.Style.FILL);
        if (this.startColor != -101) {
            gradient(shapeDrawable2.getPaint());
        } else {
            shapeDrawable2.getPaint().setColor(i);
        }
        this.firstView.setBackground(new RippleDrawable(colorStateList, shapeDrawable2, shapeDrawable));
    }

    public void isAddAlpha(int i) {
        if (Color.alpha(i) == 255) {
            String hexString = Integer.toHexString(Color.red(i));
            String hexString2 = Integer.toHexString(Color.green(i));
            String hexString3 = Integer.toHexString(Color.blue(i));
            if (hexString.length() == 1) {
                hexString = "0" + hexString;
            }
            if (hexString2.length() == 1) {
                hexString2 = "0" + hexString2;
            }
            if (hexString3.length() == 1) {
                hexString3 = "0" + hexString3;
            }
            this.mShadowColor = convertToColorInt("#2a" + hexString + hexString2 + hexString3);
        }
    }

    public static int convertToColorInt(String str) throws IllegalArgumentException {
        if (!str.startsWith("#")) {
            str = "#" + str;
        }
        return Color.parseColor(str);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        TextView textView;
        TextView textView2;
        if (this.selectorType == 3) {
            if (this.isClickable) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if ((action == 1 || action == 3) && this.selectorType == 3 && (textView2 = this.mTextView) != null) {
                        textView2.setTextColor(this.textColor);
                        if (!TextUtils.isEmpty(this.text)) {
                            this.mTextView.setText(this.text);
                        }
                    }
                } else if (this.selectorType == 3 && (textView = this.mTextView) != null) {
                    textView.setTextColor(this.textColor_true);
                    if (!TextUtils.isEmpty(this.text_true)) {
                        this.mTextView.setText(this.text_true);
                    }
                }
            }
            return super.onTouchEvent(motionEvent);
        }
        if (!(this.mBackGroundColor_true == -101 && this.stroke_color_true == -101 && this.layoutBackground_true == null) && this.isClickable) {
            int action2 = motionEvent.getAction();
            if (action2 != 0) {
                if ((action2 == 1 || action2 == 3) && this.selectorType == 1) {
                    this.paint.setColor(this.mBackGroundColor);
                    if (this.startColor != -101) {
                        gradient(this.paint);
                    }
                    int i = this.stroke_color;
                    if (i != -101) {
                        this.paint_stroke.setColor(i);
                    }
                    Drawable drawable = this.layoutBackground;
                    if (drawable != null) {
                        setmBackGround(drawable);
                    }
                    postInvalidate();
                    TextView textView3 = this.mTextView;
                    if (textView3 != null) {
                        textView3.setTextColor(this.textColor);
                        if (!TextUtils.isEmpty(this.text)) {
                            this.mTextView.setText(this.text);
                        }
                    }
                }
            } else if (this.selectorType == 1) {
                int i2 = this.mBackGroundColor_true;
                if (i2 != -101) {
                    this.paint.setColor(i2);
                    this.paint.setShader(null);
                }
                int i3 = this.stroke_color_true;
                if (i3 != -101) {
                    this.paint_stroke.setColor(i3);
                }
                Drawable drawable2 = this.layoutBackground_true;
                if (drawable2 != null) {
                    setmBackGround(drawable2);
                }
                postInvalidate();
                TextView textView4 = this.mTextView;
                if (textView4 != null) {
                    textView4.setTextColor(this.textColor_true);
                    if (!TextUtils.isEmpty(this.text_true)) {
                        this.mTextView.setText(this.text_true);
                    }
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setmBackGround(Drawable drawable) {
        View view = this.firstView;
        if (view != null && drawable != null) {
            if (this.mCornerRadius_leftTop == -1.0f && this.mCornerRadius_leftBottom == -1.0f && this.mCornerRadius_rightTop == -1.0f && this.mCornerRadius_rightBottom == -1.0f) {
                GlideRoundUtils.setRoundCorner(view, drawable, this.mCornerRadius);
                return;
            }
            float f = this.mCornerRadius_leftTop;
            if (f == -1.0f) {
                f = this.mCornerRadius;
            }
            int i = (int) f;
            float f2 = this.mCornerRadius_leftBottom;
            if (f2 == -1.0f) {
                f2 = this.mCornerRadius;
            }
            int i2 = (int) f2;
            float f3 = this.mCornerRadius_rightTop;
            if (f3 == -1.0f) {
                f3 = this.mCornerRadius;
            }
            int i3 = (int) f3;
            float f4 = this.mCornerRadius_rightBottom;
            GlideRoundUtils.setCorners(this.firstView, drawable, i, i2, i3, f4 == -1.0f ? (int) this.mCornerRadius : (int) f4);
        }
    }
}
