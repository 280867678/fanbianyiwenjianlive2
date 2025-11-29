package com.seven.movie.commonres.widget.shadow;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.Path.Direction;
import android.graphics.RectF;
import android.graphics.Shader.TileMode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.graphics.drawable.shapes.Shape;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnLayoutChangeListener;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.seven.movie.commonres.R$color;
import com.seven.movie.commonres.R$dimen;
import com.seven.movie.commonres.R$styleable;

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
    private OnClickListener onClickListener;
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

    public void setClickable(boolean z) {
        super.setClickable(z);
        this.isClickable = z;
        changeSwitchClickable();
        if (this.isClickable) {
            super.setOnClickListener(this.onClickListener);
        }
        z = this.paint;
        if (z && this.startColor != -101 && this.endColor != -101) {
            gradient(z);
        }
    }

    public void setOnClickListener(@Nullable OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
        if (this.isClickable) {
            super.setOnClickListener(onClickListener);
        }
    }

    public void changeSwitchClickable() {
        if (this.selectorType == 1) {
            View view = this.firstView;
            if (view == null) {
                return;
            }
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

    public void setSelected(boolean z) {
        super.setSelected(z);
        if (getWidth() == 0) {
            addOnLayoutChangeListener(new OnLayoutChangeListener() {
                public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    ShadowLayout.this.removeOnLayoutChangeListener(this);
                    view = ShadowLayout.this;
                    view.setSelected(view.isSelected());
                }
            });
        } else if (this.selectorType == 2) {
            if (z) {
                z = this.mBackGroundColor_true;
                if (!z) {
                    this.paint.setColor(z);
                }
                this.paint.setShader(null);
                z = this.stroke_color_true;
                if (!z) {
                    this.paint_stroke.setColor(z);
                }
                z = this.layoutBackground_true;
                if (z) {
                    setmBackGround(z);
                }
                z = this.mTextView;
                if (z) {
                    z.setTextColor(this.textColor_true);
                    if (!TextUtils.isEmpty(this.text_true)) {
                        this.mTextView.setText(this.text_true);
                    }
                }
            } else {
                this.paint.setColor(this.mBackGroundColor);
                if (!this.startColor) {
                    gradient(this.paint);
                }
                z = this.stroke_color;
                if (!z) {
                    this.paint_stroke.setColor(z);
                }
                z = this.layoutBackground;
                if (z) {
                    setmBackGround(z);
                }
                z = this.mTextView;
                if (z) {
                    z.setTextColor(this.textColor);
                    if (!TextUtils.isEmpty(this.text)) {
                        this.mTextView.setText(this.text);
                    }
                }
            }
            postInvalidate();
        }
    }

    public void setShadowHidden(boolean z) {
        this.isShowShadow = z ^ 1;
        if (getWidth() && getHeight()) {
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
        this.mCornerRadius = (float) i;
        if (getWidth() != 0 && getHeight() != 0) {
            setBackgroundCompat(getWidth(), getHeight());
        }
    }

    public float getShadowLimit() {
        return this.mShadowLimit;
    }

    public void setShadowLimit(int i) {
        if (this.isShowShadow) {
            int dimension = (int) getContext().getResources().getDimension(R$dimen.dp5);
            if (i >= dimension) {
                this.mShadowLimit = (float) i;
            } else {
                this.mShadowLimit = (float) dimension;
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
        this.mCornerRadius_leftTop = (float) i;
        this.mCornerRadius_rightTop = (float) i2;
        this.mCornerRadius_leftBottom = (float) i3;
        this.mCornerRadius_rightBottom = (float) i4;
        if (getWidth() != 0 && getHeight() != 0) {
            setBackgroundCompat(getWidth(), getHeight());
        }
    }

    public void setShadowHiddenTop(boolean z) {
        this.topShow = z ^ 1;
        setPadding();
    }

    public void setShadowHiddenBottom(boolean z) {
        this.bottomShow = z ^ 1;
        setPadding();
    }

    public void setShadowHiddenRight(boolean z) {
        this.rightShow = z ^ 1;
        setPadding();
    }

    public void setShadowHiddenLeft(boolean z) {
        this.leftShow = z ^ 1;
        setPadding();
    }

    public void setLayoutBackground(int i) {
        if (this.layoutBackground_true == null) {
            this.mBackGroundColor = i;
            if (this.selectorType != 2) {
                this.paint.setColor(this.mBackGroundColor);
            } else if (isSelected() == 0) {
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
            if (this.selectorType == 2 && isSelected() != 0) {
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
        } else if (isSelected() == 0) {
            this.paint_stroke.setColor(this.stroke_color);
        }
        postInvalidate();
    }

    public void setStrokeColorTrue(int i) {
        this.stroke_color_true = i;
        if (this.selectorType == 2 && isSelected() != 0) {
            this.paint_stroke.setColor(this.stroke_color_true);
        }
        postInvalidate();
    }

    public void setStrokeWidth(int i) {
        this.stroke_with = (float) i;
        if (this.stroke_with > ((float) dip2px(7.0f))) {
            this.stroke_with = (float) dip2px(1084227584);
        }
        this.paint_stroke.setStrokeWidth(this.stroke_with);
        postInvalidate();
    }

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
        if (this.firstView == null) {
            return;
        }
        if (this.selectorType != 2) {
            if (this.isClickable) {
                setmBackGround(this.layoutBackground);
                return;
            }
            setmBackGround(this.clickAbleFalseDrawable);
            i = this.clickAbleFalseColor;
            if (i != -101) {
                this.paint.setColor(i);
            }
        }
    }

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
        this.shadowPaint.setStyle(Style.FILL);
        this.paint_stroke = new Paint();
        this.paint_stroke.setAntiAlias(true);
        this.paint_stroke.setStyle(Style.STROKE);
        this.paint_stroke.setStrokeWidth(this.stroke_with);
        context = this.stroke_color;
        if (context != -101) {
            this.paint_stroke.setColor(context);
        }
        this.paint = new Paint(1);
        this.paint.setStyle(Style.FILL);
        this.paint.setColor(this.mBackGroundColor);
        setPadding();
    }

    public void gradient(Paint paint) {
        if (this.isClickable) {
            int[] iArr;
            if (this.centerColor == -101) {
                iArr = new int[]{this.startColor, this.endColor};
            } else {
                iArr = new int[]{this.startColor, this.centerColor, this.endColor};
            }
            int i = this.angle;
            if (i < 0) {
                this.angle = (i % 360) + 360;
            }
            int i2;
            float f;
            switch ((this.angle % 360) / 45) {
                case 0:
                    paint.setShader(new LinearGradient((float) this.leftPadding, (float) this.topPadding, (float) (getWidth() - this.rightPadding), (float) this.topPadding, iArr, null, TileMode.CLAMP));
                    break;
                case 1:
                    paint.setShader(new LinearGradient((float) this.leftPadding, (float) (getHeight() - this.bottomPadding), (float) (getWidth() - this.rightPadding), (float) this.topPadding, iArr, null, TileMode.CLAMP));
                    break;
                case 2:
                    i = getWidth() - this.rightPadding;
                    i2 = this.leftPadding;
                    f = (float) (((i - i2) / 2) + i2);
                    paint.setShader(new LinearGradient(f, (float) (getHeight() - this.bottomPadding), f, (float) this.topPadding, iArr, null, TileMode.CLAMP));
                    break;
                case 3:
                    paint.setShader(new LinearGradient((float) (getWidth() - this.rightPadding), (float) (getHeight() - this.bottomPadding), (float) this.leftPadding, (float) this.topPadding, iArr, null, TileMode.CLAMP));
                    break;
                case 4:
                    float width = (float) (getWidth() - this.rightPadding);
                    i2 = this.topPadding;
                    paint.setShader(new LinearGradient(width, (float) i2, (float) this.leftPadding, (float) i2, iArr, null, TileMode.CLAMP));
                    break;
                case 5:
                    paint.setShader(new LinearGradient((float) (getWidth() - this.rightPadding), (float) this.topPadding, (float) this.leftPadding, (float) (getHeight() - this.bottomPadding), iArr, null, TileMode.CLAMP));
                    break;
                case 6:
                    i = getWidth() - this.rightPadding;
                    i2 = this.leftPadding;
                    f = (float) (((i - i2) / 2) + i2);
                    paint.setShader(new LinearGradient(f, (float) this.topPadding, f, (float) (getHeight() - this.bottomPadding), iArr, null, TileMode.CLAMP));
                    break;
                case 7:
                    paint.setShader(new LinearGradient((float) this.leftPadding, (float) this.topPadding, (float) (getWidth() - this.rightPadding), (float) (getHeight() - this.bottomPadding), iArr, null, TileMode.CLAMP));
                    break;
                default:
                    break;
            }
            return;
        }
        paint.setShader(null);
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
                    f = Math.abs(this.mDy);
                    float f2 = this.mShadowLimit;
                    if (f > f2) {
                        if (this.mDy > 0.0f) {
                            this.mDy = f2;
                        } else {
                            this.mDy = 0.0f - f2;
                        }
                    }
                    f = Math.abs(this.mDx);
                    f2 = this.mShadowLimit;
                    if (f > f2) {
                        if (this.mDx > 0.0f) {
                            this.mDx = f2;
                        } else {
                            this.mDx = 0.0f - f2;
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
            i2 = new BitmapDrawable(createShadowBitmap(i, i2, this.mCornerRadius, this.mShadowLimit, this.mDx, this.mDy, this.mShadowColor, 0));
            if (VERSION.SDK_INT <= 16) {
                setBackgroundDrawable(i2);
                return;
            } else {
                setBackground(i2);
                return;
            }
        }
        i2 = "#00000000";
        if (getChildAt(0) == 0) {
            i = this.layoutBackground;
            if (i != 0) {
                this.firstView = this;
                if (this.isClickable != 0) {
                    setmBackGround(i);
                    return;
                } else {
                    changeSwitchClickable();
                    return;
                }
            }
            setBackgroundColor(Color.parseColor(i2));
            return;
        }
        setBackgroundColor(Color.parseColor(i2));
    }

    private void initAttributes(AttributeSet attributeSet) {
        attributeSet = getContext().obtainStyledAttributes(attributeSet, R$styleable.ShadowLayout);
        if (attributeSet != null) {
            try {
                this.isShowShadow = !attributeSet.getBoolean(R$styleable.ShadowLayout_hl_shadowHidden, false);
                this.leftShow = !attributeSet.getBoolean(R$styleable.ShadowLayout_hl_shadowHiddenLeft, false);
                this.rightShow = !attributeSet.getBoolean(R$styleable.ShadowLayout_hl_shadowHiddenRight, false);
                this.bottomShow = !attributeSet.getBoolean(R$styleable.ShadowLayout_hl_shadowHiddenBottom, false);
                this.topShow = !attributeSet.getBoolean(R$styleable.ShadowLayout_hl_shadowHiddenTop, false);
                this.mCornerRadius = attributeSet.getDimension(R$styleable.ShadowLayout_hl_cornerRadius, 0.0f);
                this.mCornerRadius_leftTop = attributeSet.getDimension(R$styleable.ShadowLayout_hl_cornerRadius_leftTop, -1.0f);
                this.mCornerRadius_leftBottom = attributeSet.getDimension(R$styleable.ShadowLayout_hl_cornerRadius_leftBottom, -1.0f);
                this.mCornerRadius_rightTop = attributeSet.getDimension(R$styleable.ShadowLayout_hl_cornerRadius_rightTop, -1.0f);
                this.mCornerRadius_rightBottom = attributeSet.getDimension(R$styleable.ShadowLayout_hl_cornerRadius_rightBottom, -1.0f);
                this.mShadowLimit = attributeSet.getDimension(R$styleable.ShadowLayout_hl_shadowLimit, 0.0f);
                if (this.mShadowLimit == 0.0f) {
                    this.isShowShadow = false;
                } else {
                    float dimension = (float) ((int) getContext().getResources().getDimension(R$dimen.dp5));
                    if (this.mShadowLimit < dimension) {
                        this.mShadowLimit = dimension;
                    }
                }
                this.mDx = attributeSet.getDimension(R$styleable.ShadowLayout_hl_shadowOffsetX, 0.0f);
                this.mDy = attributeSet.getDimension(R$styleable.ShadowLayout_hl_shadowOffsetY, 0.0f);
                this.mShadowColor = attributeSet.getColor(R$styleable.ShadowLayout_hl_shadowColor, getResources().getColor(R$color.default_shadow_color));
                this.selectorType = attributeSet.getInt(R$styleable.ShadowLayout_hl_shapeMode, 1);
                this.isSym = attributeSet.getBoolean(R$styleable.ShadowLayout_hl_shadowSymmetry, true);
                this.mBackGroundColor = getResources().getColor(R$color.default_shadow_color);
                Drawable drawable = attributeSet.getDrawable(R$styleable.ShadowLayout_hl_layoutBackground);
                if (drawable != null) {
                    if (drawable instanceof ColorDrawable) {
                        this.mBackGroundColor = ((ColorDrawable) drawable).getColor();
                    } else {
                        this.layoutBackground = drawable;
                    }
                }
                drawable = attributeSet.getDrawable(R$styleable.ShadowLayout_hl_layoutBackground_true);
                if (drawable != null) {
                    if (drawable instanceof ColorDrawable) {
                        this.mBackGroundColor_true = ((ColorDrawable) drawable).getColor();
                    } else {
                        this.layoutBackground_true = drawable;
                    }
                }
                if (this.mBackGroundColor_true != -101) {
                    if (this.layoutBackground != null) {
                        throw new UnsupportedOperationException("使用了ShadowLayout_hl_layoutBackground_true属性，必须先设置ShadowLayout_hl_layoutBackground属性。且设置颜色时，必须保持都为颜色");
                    }
                }
                if (this.layoutBackground == null) {
                    if (this.layoutBackground_true != null) {
                        throw new UnsupportedOperationException("使用了ShadowLayout_hl_layoutBackground_true属性，必须先设置ShadowLayout_hl_layoutBackground属性。且设置图片时，必须保持都为图片");
                    }
                }
                this.stroke_color = attributeSet.getColor(R$styleable.ShadowLayout_hl_strokeColor, -101);
                this.stroke_color_true = attributeSet.getColor(R$styleable.ShadowLayout_hl_strokeColor_true, -101);
                if (this.stroke_color == -101) {
                    if (this.stroke_color_true != -101) {
                        throw new UnsupportedOperationException("使用了ShadowLayout_hl_strokeColor_true属性，必须先设置ShadowLayout_hl_strokeColor属性");
                    }
                }
                this.stroke_with = attributeSet.getDimension(R$styleable.ShadowLayout_hl_strokeWith, (float) dip2px(1.0f));
                if (this.stroke_with > ((float) dip2px(7.0f))) {
                    this.stroke_with = (float) dip2px(5.0f);
                }
                drawable = attributeSet.getDrawable(R$styleable.ShadowLayout_hl_layoutBackground_clickFalse);
                if (drawable != null) {
                    if (drawable instanceof ColorDrawable) {
                        this.clickAbleFalseColor = ((ColorDrawable) drawable).getColor();
                    } else {
                        this.clickAbleFalseDrawable = drawable;
                    }
                }
                this.startColor = attributeSet.getColor(R$styleable.ShadowLayout_hl_startColor, -101);
                this.centerColor = attributeSet.getColor(R$styleable.ShadowLayout_hl_centerColor, -101);
                this.endColor = attributeSet.getColor(R$styleable.ShadowLayout_hl_endColor, -101);
                if (this.startColor != -101) {
                    if (this.endColor == -101) {
                        throw new UnsupportedOperationException("使用了ShadowLayout_hl_startColor渐变起始色，必须搭配终止色ShadowLayout_hl_endColor");
                    }
                }
                this.angle = attributeSet.getInt(R$styleable.ShadowLayout_hl_angle, 0);
                if (this.angle % 45 == 0) {
                    if (this.selectorType == 3) {
                        if (this.mBackGroundColor == -101 || this.mBackGroundColor_true == -101) {
                            throw new NullPointerException("使用了ShadowLayout的水波纹，必须设置使用了ShadowLayout_hl_layoutBackground和使用了ShadowLayout_hl_layoutBackground_true属性，且为颜色值");
                        } else if (this.layoutBackground != null) {
                            this.selectorType = 1;
                        }
                    }
                    this.mTextViewResId = attributeSet.getResourceId(R$styleable.ShadowLayout_hl_bindTextView, -1);
                    this.textColor = attributeSet.getColor(R$styleable.ShadowLayout_hl_textColor, -101);
                    this.textColor_true = attributeSet.getColor(R$styleable.ShadowLayout_hl_textColor_true, -101);
                    this.text = attributeSet.getString(R$styleable.ShadowLayout_hl_text);
                    this.text_true = attributeSet.getString(R$styleable.ShadowLayout_hl_text_true);
                    this.isClickable = attributeSet.getBoolean(R$styleable.ShadowLayout_clickable, true);
                    setClickable(this.isClickable);
                    return;
                }
                throw new IllegalArgumentException("Linear gradient requires 'angle' attribute to be a multiple of 45");
            } finally {
                attributeSet.recycle();
            }
        }
    }

    private Bitmap createShadowBitmap(int i, int i2, float f, float f2, float f3, float f4, int i3, int i4) {
        float f5;
        float f6;
        float f7;
        float f8;
        ShadowLayout shadowLayout = this;
        float f9 = f3 / 4.0f;
        float f10 = f4 / 4.0f;
        int i5 = i / 4;
        if (i5 == 0) {
            i5 = 1;
        }
        int i6 = i2 / 4;
        if (i6 == 0) {
            i6 = 1;
        }
        float f11 = f / 4.0f;
        float f12 = f2 / 4.0f;
        Bitmap createBitmap = Bitmap.createBitmap(i5, i6, Config.ARGB_4444);
        Canvas canvas = new Canvas(createBitmap);
        if (shadowLayout.leftShow) {
            f5 = f12;
        } else {
            f5 = Math.max(Math.max(f11, shadowLayout.mCornerRadius_leftTop), Math.max(f11, shadowLayout.mCornerRadius_leftBottom));
        }
        if (shadowLayout.topShow) {
            f6 = f12;
        } else {
            f6 = Math.max(Math.max(f11, shadowLayout.mCornerRadius_leftTop), Math.max(f11, shadowLayout.mCornerRadius_rightTop));
        }
        if (shadowLayout.rightShow) {
            f7 = ((float) i5) - f12;
        } else {
            f7 = ((float) i5) - Math.max(Math.max(f11, shadowLayout.mCornerRadius_rightTop), Math.max(f11, shadowLayout.mCornerRadius_rightBottom));
        }
        if (shadowLayout.bottomShow) {
            f8 = ((float) i6) - f12;
        } else {
            f8 = ((float) i6) - Math.max(Math.max(f11, shadowLayout.mCornerRadius_leftBottom), Math.max(f11, shadowLayout.mCornerRadius_rightBottom));
        }
        RectF rectF = new RectF(f5, f6, f7, f8);
        if (shadowLayout.isSym) {
            if (f10 > 0.0f) {
                rectF.top += f10;
                rectF.bottom -= f10;
            } else if (f10 < 0.0f) {
                rectF.top += Math.abs(f10);
                rectF.bottom -= Math.abs(f10);
            }
            if (f9 > 0.0f) {
                rectF.left += f9;
                rectF.right -= f9;
            } else if (f9 < 0.0f) {
                rectF.left += Math.abs(f9);
                rectF.right -= Math.abs(f9);
            }
        } else {
            rectF.top -= f10;
            rectF.bottom -= f10;
            rectF.right -= f9;
            rectF.left -= f9;
        }
        shadowLayout.shadowPaint.setColor(i4);
        if (!isInEditMode()) {
            shadowLayout.shadowPaint.setShadowLayer(f12 / 2.0f, f9, f10, i3);
        }
        if (shadowLayout.mCornerRadius_leftBottom == -1.0f && shadowLayout.mCornerRadius_leftTop == -1.0f && shadowLayout.mCornerRadius_rightTop == -1.0f && shadowLayout.mCornerRadius_rightBottom == -1.0f) {
            canvas.drawRoundRect(rectF, f11, f11, shadowLayout.shadowPaint);
        } else {
            int i7;
            int i8;
            int i9;
            RectF rectF2 = shadowLayout.rectf;
            rectF2.left = (float) shadowLayout.leftPadding;
            rectF2.top = (float) shadowLayout.topPadding;
            rectF2.right = (float) (getWidth() - shadowLayout.rightPadding);
            shadowLayout.rectf.bottom = (float) (getHeight() - shadowLayout.bottomPadding);
            shadowLayout.shadowPaint.setAntiAlias(true);
            f12 = shadowLayout.mCornerRadius_leftTop;
            if (f12 == -1.0f) {
                i7 = ((int) shadowLayout.mCornerRadius) / 4;
            } else {
                i7 = ((int) f12) / 4;
            }
            f10 = shadowLayout.mCornerRadius_leftBottom;
            if (f10 == -1.0f) {
                i8 = ((int) shadowLayout.mCornerRadius) / 4;
            } else {
                i8 = ((int) f10) / 4;
            }
            f7 = shadowLayout.mCornerRadius_rightTop;
            if (f7 == -1.0f) {
                i5 = ((int) shadowLayout.mCornerRadius) / 4;
            } else {
                i5 = ((int) f7) / 4;
            }
            f8 = shadowLayout.mCornerRadius_rightBottom;
            if (f8 == -1.0f) {
                i9 = ((int) shadowLayout.mCornerRadius) / 4;
            } else {
                i9 = ((int) f8) / 4;
            }
            r7 = new float[8];
            f12 = (float) i7;
            r7[0] = f12;
            r7[1] = f12;
            f7 = (float) i5;
            r7[2] = f7;
            r7[3] = f7;
            f12 = (float) i9;
            r7[4] = f12;
            r7[5] = f12;
            f9 = (float) i8;
            r7[6] = f9;
            r7[7] = f9;
            Path path = new Path();
            path.addRoundRect(rectF, r7, Direction.CW);
            canvas.drawPath(path, shadowLayout.shadowPaint);
        }
        return createBitmap;
    }

    @RequiresApi(api = 21)
    protected void dispatchDraw(Canvas canvas) {
        RectF rectF = this.rectf;
        int i = (int) (rectF.bottom - rectF.top);
        if (getChildAt(0) != null) {
            Path path;
            if (this.mCornerRadius_leftTop == -1.0f && this.mCornerRadius_leftBottom == -1.0f && this.mCornerRadius_rightTop == -1.0f && this.mCornerRadius_rightBottom == -1.0f) {
                float f = (float) (i / 2);
                if (this.mCornerRadius > f) {
                    Path path2 = new Path();
                    path2.addRoundRect(this.rectf, f, f, Direction.CW);
                    canvas.clipPath(path2);
                } else {
                    path = new Path();
                    RectF rectF2 = this.rectf;
                    float f2 = this.mCornerRadius;
                    path.addRoundRect(rectF2, f2, f2, Direction.CW);
                    canvas.clipPath(path);
                }
            } else {
                float[] cornerValue = getCornerValue(i);
                path = new Path();
                path.addRoundRect((float) this.leftPadding, (float) this.topPadding, (float) (getWidth() - this.rightPadding), (float) (getHeight() - this.bottomPadding), cornerValue, Direction.CW);
                canvas.clipPath(path);
            }
        }
        super.dispatchDraw(canvas);
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.rectf;
        rectF.left = (float) this.leftPadding;
        rectF.top = (float) this.topPadding;
        rectF.right = (float) (getWidth() - this.rightPadding);
        this.rectf.bottom = (float) (getHeight() - this.bottomPadding);
        rectF = this.rectf;
        int i = (int) (rectF.bottom - rectF.top);
        if (getChildAt(0) == null) {
            return;
        }
        if (this.mCornerRadius_leftTop == -1.0f && this.mCornerRadius_leftBottom == -1.0f && this.mCornerRadius_rightTop == -1.0f && this.mCornerRadius_rightBottom == -1.0f) {
            float f = this.mCornerRadius;
            float f2 = (float) (i / 2);
            float f3;
            if (f > f2) {
                if (this.selectorType != 3) {
                    if (this.layoutBackground == null && this.layoutBackground_true == null) {
                        canvas.drawRoundRect(this.rectf, f2, f2, this.paint);
                        if (this.stroke_color != -101) {
                            RectF rectF2 = this.rectf;
                            f2 = rectF2.bottom;
                            float f4 = rectF2.top;
                            int i2 = (int) (f2 - f4);
                            float f5 = this.stroke_with;
                            f3 = (float) (((i * ((int) (((f2 - (f5 / 2.0f)) - f4) - (f5 / 2.0f)))) / 2) / i2);
                            canvas.drawRoundRect(new RectF(rectF2.left + (f5 / 2.0f), f4 + (f5 / 2.0f), rectF2.right - (f5 / 2.0f), f2 - (f5 / 2.0f)), f3, f3, this.paint_stroke);
                        }
                    }
                } else if (VERSION.SDK_INT >= 21) {
                    ripple(getCornerValue(i));
                }
            } else if (this.selectorType != 3) {
                if (this.layoutBackground == null && this.layoutBackground_true == null) {
                    canvas.drawRoundRect(this.rectf, f, f, this.paint);
                    if (this.stroke_color != -101) {
                        rectF = this.rectf;
                        f = rectF.bottom;
                        f2 = rectF.top;
                        int i3 = (int) (f - f2);
                        float f6 = this.stroke_with;
                        i3 = (int) ((this.mCornerRadius * ((float) ((int) (((f - (f6 / 2.0f)) - f2) - (f6 / 2.0f))))) / ((float) i3));
                        RectF rectF3 = new RectF(rectF.left + (f6 / 2.0f), f2 + (f6 / 2.0f), rectF.right - (f6 / 2.0f), f - (f6 / 2.0f));
                        f3 = (float) i3;
                        canvas.drawRoundRect(rectF3, f3, f3, this.paint_stroke);
                    }
                }
            } else if (VERSION.SDK_INT >= 21) {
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
        i /= 2;
        if (i2 > i) {
            i2 = i;
        }
        float f2 = this.mCornerRadius_rightTop;
        if (f2 == -1.0f) {
            f2 = this.mCornerRadius;
        }
        int i3 = (int) f2;
        if (i3 > i) {
            i3 = i;
        }
        float f3 = this.mCornerRadius_rightBottom;
        if (f3 == -1.0f) {
            f3 = this.mCornerRadius;
        }
        int i4 = (int) f3;
        if (i4 > i) {
            i4 = i;
        }
        float f4 = this.mCornerRadius_leftBottom;
        int i5 = f4 == -1.0f ? (int) this.mCornerRadius : (int) f4;
        if (i5 <= i) {
            i = i5;
        }
        r1 = new float[8];
        f = (float) i2;
        r1[0] = f;
        r1[1] = f;
        f = (float) i3;
        r1[2] = f;
        r1[3] = f;
        float f5 = (float) i4;
        r1[4] = f5;
        r1[5] = f5;
        i = (float) i;
        r1[6] = i;
        r1[7] = i;
        return r1;
    }

    public float[] getCornerValueOther(int i, int i2) {
        i -= i2 * 2;
        float f = this.mCornerRadius_leftTop;
        if (f == -1.0f) {
            f = this.mCornerRadius;
        }
        int i3 = (int) f;
        i /= 2;
        if (i3 > i) {
            i3 = i;
        }
        float f2 = this.mCornerRadius_rightTop;
        if (f2 == -1.0f) {
            f2 = this.mCornerRadius;
        }
        int i4 = (int) f2;
        if (i4 > i) {
            i4 = i;
        }
        float f3 = this.mCornerRadius_rightBottom;
        if (f3 == -1.0f) {
            f3 = this.mCornerRadius;
        }
        int i5 = (int) f3;
        if (i5 > i) {
            i5 = i;
        }
        float f4 = this.mCornerRadius_leftBottom;
        int i6 = f4 == -1.0f ? (int) this.mCornerRadius : (int) f4;
        if (i6 <= i) {
            i = i6;
        }
        i3 -= i2;
        i4 -= i2;
        i -= i2;
        i5 -= i2;
        i2 = new float[8];
        f = (float) i3;
        i2[0] = f;
        i2[1] = f;
        f = (float) i4;
        i2[2] = f;
        i2[3] = f;
        float f5 = (float) i5;
        i2[4] = f5;
        i2[5] = f5;
        i = (float) i;
        i2[6] = i;
        i2[7] = i;
        return i2;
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
                shapeDrawable2.getPaint().setStyle(Style.STROKE);
                shapeDrawable2.getPaint().setStrokeWidth(this.stroke_with);
                i = (float) this.leftPadding;
                float f = this.stroke_with;
                shapeDrawable2.setBounds((int) (i + (f / 2.0f)), (int) (((float) this.topPadding) + (f / 2.0f)), (int) (((float) (getWidth() - this.rightPadding)) - (this.stroke_with / 2.0f)), (int) (((float) (getHeight() - this.bottomPadding)) - (this.stroke_with / 2.0f)));
                shapeDrawable2.draw(canvas);
            } else if (VERSION.SDK_INT >= 21) {
                ripple(cornerValue);
            }
        } else if (this.selectorType != 3) {
            i = new ShapeDrawable(new RoundRectShape(cornerValue, null, null));
            if (this.paint.getShader() != null) {
                i.getPaint().setShader(this.paint.getShader());
            } else {
                i.getPaint().setColor(this.paint.getColor());
            }
            i.setBounds(this.leftPadding, this.topPadding, getWidth() - this.rightPadding, getHeight() - this.bottomPadding);
            i.draw(canvas);
        } else if (VERSION.SDK_INT >= 21) {
            ripple(cornerValue);
        }
    }

    @RequiresApi(api = 21)
    private void ripple(float[] fArr) {
        int[][] iArr = new int[4][];
        iArr[0] = new int[]{16842919};
        iArr[1] = new int[]{16842908};
        iArr[2] = new int[]{16843518};
        iArr[3] = new int[0];
        int i = this.mBackGroundColor;
        int i2 = this.mBackGroundColor_true;
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{i2, i2, i2, i});
        Shape roundRectShape = new RoundRectShape(fArr, null, null);
        fArr = new ShapeDrawable();
        fArr.setShape(roundRectShape);
        fArr.getPaint().setStyle(Style.FILL);
        if (this.startColor != -101) {
            gradient(fArr.getPaint());
        } else {
            fArr.getPaint().setColor(i);
        }
        Drawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setShape(roundRectShape);
        shapeDrawable.getPaint().setStyle(Style.FILL);
        if (this.startColor != -101) {
            gradient(shapeDrawable.getPaint());
        } else {
            shapeDrawable.getPaint().setColor(i);
        }
        this.firstView.setBackground(new RippleDrawable(colorStateList, shapeDrawable, fArr));
    }

    public void isAddAlpha(int i) {
        if (Color.alpha(i) == 255) {
            StringBuilder stringBuilder;
            String toHexString = Integer.toHexString(Color.red(i));
            String toHexString2 = Integer.toHexString(Color.green(i));
            i = Integer.toHexString(Color.blue(i));
            String str = "0";
            if (toHexString.length() == 1) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(toHexString);
                toHexString = stringBuilder.toString();
            }
            if (toHexString2.length() == 1) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(toHexString2);
                toHexString2 = stringBuilder.toString();
            }
            if (i.length() == 1) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(i);
                i = stringBuilder.toString();
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append("#2a");
            stringBuilder.append(toHexString);
            stringBuilder.append(toHexString2);
            stringBuilder.append(i);
            this.mShadowColor = convertToColorInt(stringBuilder.toString());
        }
    }

    public static int convertToColorInt(String str) throws IllegalArgumentException {
        String str2 = "#";
        if (!str.startsWith(str2)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(str);
            str = stringBuilder.toString();
        }
        return Color.parseColor(str);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action;
        TextView textView;
        if (this.selectorType == 3) {
            if (this.isClickable) {
                action = motionEvent.getAction();
                if (action != 0) {
                    if (action == 1 || action == 3) {
                        if (this.selectorType == 3) {
                            textView = this.mTextView;
                            if (textView != null) {
                                textView.setTextColor(this.textColor);
                                if (!TextUtils.isEmpty(this.text)) {
                                    this.mTextView.setText(this.text);
                                }
                            }
                        }
                    }
                } else if (this.selectorType == 3) {
                    textView = this.mTextView;
                    if (textView != null) {
                        textView.setTextColor(this.textColor_true);
                        if (!TextUtils.isEmpty(this.text_true)) {
                            this.mTextView.setText(this.text_true);
                        }
                    }
                }
            }
            return super.onTouchEvent(motionEvent);
        }
        if (!(this.mBackGroundColor_true == -101 && this.stroke_color_true == -101 && this.layoutBackground_true == null) && this.isClickable) {
            action = motionEvent.getAction();
            Drawable drawable;
            if (action != 0) {
                if (action == 1 || action == 3) {
                    if (this.selectorType == 1) {
                        this.paint.setColor(this.mBackGroundColor);
                        if (this.startColor != -101) {
                            gradient(this.paint);
                        }
                        action = this.stroke_color;
                        if (action != -101) {
                            this.paint_stroke.setColor(action);
                        }
                        drawable = this.layoutBackground;
                        if (drawable != null) {
                            setmBackGround(drawable);
                        }
                        postInvalidate();
                        textView = this.mTextView;
                        if (textView != null) {
                            textView.setTextColor(this.textColor);
                            if (!TextUtils.isEmpty(this.text)) {
                                this.mTextView.setText(this.text);
                            }
                        }
                    }
                }
            } else if (this.selectorType == 1) {
                action = this.mBackGroundColor_true;
                if (action != -101) {
                    this.paint.setColor(action);
                    this.paint.setShader(null);
                }
                action = this.stroke_color_true;
                if (action != -101) {
                    this.paint_stroke.setColor(action);
                }
                drawable = this.layoutBackground_true;
                if (drawable != null) {
                    setmBackGround(drawable);
                }
                postInvalidate();
                textView = this.mTextView;
                if (textView != null) {
                    textView.setTextColor(this.textColor_true);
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
            GlideRoundUtils.setCorners(this.firstView, drawable, (float) i, (float) i2, (float) i3, (float) (f4 == -1.0f ? (int) this.mCornerRadius : (int) f4));
        }
    }
}
