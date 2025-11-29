package com.lihang;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public class ShadowLayout extends FrameLayout {
    private Paint A0;
    private int B0;
    private int C0;
    private int D0;
    private int E0;
    private RectF F0;
    private int G0;
    private boolean H0;
    private boolean I0;
    private float J0;
    private float K0;
    private float L0;
    private float M0;
    private int o0;
    private int p0;
    private int q0;
    private float r0;
    private float s0;
    private float t0;
    private float u0;
    private boolean v0;
    private boolean w0;
    private boolean x0;
    private boolean y0;
    private Paint z0;

    public ShadowLayout(Context context) {
        this(context, null);
    }

    private void a(Context context, AttributeSet attributeSet) {
        a(attributeSet);
        this.z0 = new Paint();
        this.z0.setAntiAlias(true);
        this.z0.setStyle(Paint.Style.FILL);
        this.A0 = new Paint(1);
        this.A0.setStyle(Paint.Style.FILL);
        this.A0.setColor(this.o0);
        a();
    }

    public float getmCornerRadius() {
        return this.s0;
    }

    public float getmShadowLimit() {
        return this.r0;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.F0;
        rectF.left = this.B0;
        rectF.top = this.C0;
        rectF.right = getWidth() - this.D0;
        this.F0.bottom = getHeight() - this.E0;
        RectF rectF2 = this.F0;
        int i = (int) (rectF2.bottom - rectF2.top);
        if (this.J0 == 0.0f && this.L0 == 0.0f && this.K0 == 0.0f && this.M0 == 0.0f) {
            float f = this.s0;
            float f2 = i / 2;
            if (f > f2) {
                canvas.drawRoundRect(rectF2, f2, f2, this.A0);
            } else {
                canvas.drawRoundRect(rectF2, f, f, this.A0);
            }
        } else {
            a(canvas, i);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i > 0 && i2 > 0) {
            a(i, i2);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.p0 != -1) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1 && !isSelected() && this.G0 != 2) {
                    this.A0.setColor(this.o0);
                    postInvalidate();
                }
            } else if (!isSelected() && this.G0 != 2) {
                this.A0.setColor(this.p0);
                postInvalidate();
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBottomShow(boolean z) {
        this.y0 = z;
        a();
    }

    public void setLeftShow(boolean z) {
        this.v0 = z;
        a();
    }

    public void setMDx(float f) {
        float abs = Math.abs(f);
        float f2 = this.r0;
        if (abs <= f2) {
            this.t0 = f;
        } else if (f > 0.0f) {
            this.t0 = f2;
        } else {
            this.t0 = -f2;
        }
        a();
    }

    public void setMDy(float f) {
        float abs = Math.abs(f);
        float f2 = this.r0;
        if (abs <= f2) {
            this.u0 = f;
        } else if (f > 0.0f) {
            this.u0 = f2;
        } else {
            this.u0 = -f2;
        }
        a();
    }

    public void setRightShow(boolean z) {
        this.w0 = z;
        a();
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        super.setSelected(z);
        int i = this.G0;
        if (i == 3 || i == 2) {
            if (z) {
                this.A0.setColor(this.p0);
            } else {
                this.A0.setColor(this.o0);
            }
            postInvalidate();
            invalidate();
        }
    }

    public void setTopShow(boolean z) {
        this.x0 = z;
        a();
    }

    public void setmCornerRadius(int i) {
        this.s0 = i;
        if (getWidth() != 0 && getHeight() != 0) {
            a(getWidth(), getHeight());
        }
    }

    public void setmShadowColor(int i) {
        this.q0 = i;
        if (getWidth() != 0 && getHeight() != 0) {
            a(getWidth(), getHeight());
        }
    }

    public void setmShadowLimit(int i) {
        this.r0 = i;
        a();
    }

    public ShadowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShadowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.F0 = new RectF();
        this.G0 = 3;
        this.H0 = true;
        a(context, attributeSet);
    }

    public void a() {
        if (this.I0) {
            int abs = (int) (this.r0 + Math.abs(this.t0));
            int abs2 = (int) (this.r0 + Math.abs(this.u0));
            if (this.v0) {
                this.B0 = abs;
            } else {
                this.B0 = 0;
            }
            if (this.x0) {
                this.C0 = abs2;
            } else {
                this.C0 = 0;
            }
            if (this.w0) {
                this.D0 = abs;
            } else {
                this.D0 = 0;
            }
            if (this.y0) {
                this.E0 = abs2;
            } else {
                this.E0 = 0;
            }
        } else {
            float abs3 = Math.abs(this.u0);
            float f = this.r0;
            if (abs3 > f) {
                if (this.u0 > 0.0f) {
                    this.u0 = f;
                } else {
                    this.u0 = 0.0f - f;
                }
            }
            float abs4 = Math.abs(this.t0);
            float f2 = this.r0;
            if (abs4 > f2) {
                if (this.t0 > 0.0f) {
                    this.t0 = f2;
                } else {
                    this.t0 = 0.0f - f2;
                }
            }
            if (this.x0) {
                this.C0 = (int) (this.r0 - this.u0);
            } else {
                this.C0 = 0;
            }
            if (this.y0) {
                this.E0 = (int) (this.r0 + this.u0);
            } else {
                this.E0 = 0;
            }
            if (this.w0) {
                this.D0 = (int) (this.r0 - this.t0);
            } else {
                this.D0 = 0;
            }
            if (this.v0) {
                this.B0 = (int) (this.r0 + this.t0);
            } else {
                this.B0 = 0;
            }
        }
        setPadding(this.B0, this.C0, this.D0, this.E0);
    }

    private void a(int i, int i2) {
        if (this.H0) {
            a(this.q0);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(a(i, i2, this.s0, this.r0, this.t0, this.u0, this.q0, 0));
            if (Build.VERSION.SDK_INT <= 16) {
                setBackgroundDrawable(bitmapDrawable);
            } else {
                setBackground(bitmapDrawable);
            }
        } else {
            setBackgroundColor(Color.parseColor("#00000000"));
        }
    }

    private void a(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.ShadowLayout);
        if (obtainStyledAttributes != null) {
            try {
                this.H0 = obtainStyledAttributes.getBoolean(R.styleable.ShadowLayout_hl_isShowShadow, true);
                this.v0 = obtainStyledAttributes.getBoolean(R.styleable.ShadowLayout_hl_leftShow, true);
                this.w0 = obtainStyledAttributes.getBoolean(R.styleable.ShadowLayout_hl_rightShow, true);
                this.y0 = obtainStyledAttributes.getBoolean(R.styleable.ShadowLayout_hl_bottomShow, true);
                this.x0 = obtainStyledAttributes.getBoolean(R.styleable.ShadowLayout_hl_topShow, true);
                this.s0 = obtainStyledAttributes.getDimension(R.styleable.ShadowLayout_hl_cornerRadius, getResources().getDimension(R.dimen.dp_0));
                this.J0 = obtainStyledAttributes.getDimension(R.styleable.ShadowLayout_hl_cornerRadius_leftTop, -1.0f);
                this.L0 = obtainStyledAttributes.getDimension(R.styleable.ShadowLayout_hl_cornerRadius_leftBottom, -1.0f);
                this.K0 = obtainStyledAttributes.getDimension(R.styleable.ShadowLayout_hl_cornerRadius_rigthTop, -1.0f);
                this.M0 = obtainStyledAttributes.getDimension(R.styleable.ShadowLayout_hl_cornerRadius_rightBottom, -1.0f);
                this.r0 = obtainStyledAttributes.getDimension(R.styleable.ShadowLayout_hl_shadowLimit, getResources().getDimension(R.dimen.dp_5));
                this.t0 = obtainStyledAttributes.getDimension(R.styleable.ShadowLayout_hl_dx, 0.0f);
                this.u0 = obtainStyledAttributes.getDimension(R.styleable.ShadowLayout_hl_dy, 0.0f);
                this.q0 = obtainStyledAttributes.getColor(R.styleable.ShadowLayout_hl_shadowColor, getResources().getColor(R.color.default_shadow_color));
                this.o0 = obtainStyledAttributes.getColor(R.styleable.ShadowLayout_hl_shadowBackColor, getResources().getColor(R.color.default_shadowback_color));
                this.p0 = obtainStyledAttributes.getColor(R.styleable.ShadowLayout_hl_shadowBackColorClicked, getResources().getColor(R.color.default_shadowback_color));
                if (this.p0 != -1) {
                    setClickable(true);
                }
                this.G0 = obtainStyledAttributes.getInt(R.styleable.ShadowLayout_hl_selectorMode, 3);
                this.I0 = obtainStyledAttributes.getBoolean(R.styleable.ShadowLayout_hl_isSym, true);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
    }

    private Bitmap a(int i, int i2, float f, float f2, float f3, float f4, int i3, int i4) {
        float f5 = f3 / 4.0f;
        float f6 = f4 / 4.0f;
        int i5 = i / 4;
        int i6 = i2 / 4;
        float f7 = f / 4.0f;
        float f8 = f2 / 4.0f;
        Bitmap createBitmap = Bitmap.createBitmap(i5, i6, Bitmap.Config.ARGB_4444);
        Canvas canvas = new Canvas(createBitmap);
        RectF rectF = new RectF(f8, f8, i5 - f8, i6 - f8);
        if (this.I0) {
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
        this.z0.setColor(i4);
        if (!isInEditMode()) {
            this.z0.setShadowLayer(f8, f5, f6, i3);
        }
        if (this.L0 == -1.0f && this.J0 == -1.0f && this.K0 == -1.0f && this.M0 == -1.0f) {
            canvas.drawRoundRect(rectF, f7, f7, this.z0);
        } else {
            RectF rectF2 = this.F0;
            rectF2.left = this.B0;
            rectF2.top = this.C0;
            rectF2.right = getWidth() - this.D0;
            this.F0.bottom = getHeight() - this.E0;
            int height = (getHeight() - this.E0) - this.C0;
            int width = (getWidth() - this.D0) - this.B0;
            if (width <= height) {
                height = width;
            }
            float f9 = height / 2;
            canvas.drawRoundRect(rectF, f9, f9, this.z0);
            float f10 = this.J0;
            if (f10 != -1.0f) {
                if (f10 / f9 <= 0.62f) {
                    float f11 = rectF.left;
                    float f12 = rectF.top;
                    float f13 = height / 8;
                    RectF rectF3 = new RectF(f11, f12, f11 + f13, f13 + f12);
                    float f14 = this.J0;
                    canvas.drawRoundRect(rectF3, f14 / 4.0f, f14 / 4.0f, this.z0);
                }
            } else if (this.s0 / f9 <= 0.62f) {
                float f15 = rectF.left;
                float f16 = rectF.top;
                float f17 = height / 8;
                RectF rectF4 = new RectF(f15, f16, f15 + f17, f17 + f16);
                float f18 = this.s0;
                canvas.drawRoundRect(rectF4, f18 / 4.0f, f18 / 4.0f, this.z0);
            }
            float f19 = this.L0;
            if (f19 != -1.0f) {
                if (f19 / f9 <= 0.62f) {
                    float f20 = rectF.left;
                    float f21 = rectF.bottom;
                    float f22 = height / 8;
                    RectF rectF5 = new RectF(f20, f21 - f22, f22 + f20, f21);
                    float f23 = this.L0;
                    canvas.drawRoundRect(rectF5, f23 / 4.0f, f23 / 4.0f, this.z0);
                }
            } else if (this.s0 / f9 <= 0.62f) {
                float f24 = rectF.left;
                float f25 = rectF.bottom;
                float f26 = height / 8;
                RectF rectF6 = new RectF(f24, f25 - f26, f26 + f24, f25);
                float f27 = this.s0;
                canvas.drawRoundRect(rectF6, f27 / 4.0f, f27 / 4.0f, this.z0);
            }
            float f28 = this.K0;
            if (f28 != -1.0f) {
                if (f28 / f9 <= 0.62f) {
                    float f29 = rectF.right;
                    float f30 = height / 8;
                    float f31 = rectF.top;
                    RectF rectF7 = new RectF(f29 - f30, f31, f29, f30 + f31);
                    float f32 = this.K0;
                    canvas.drawRoundRect(rectF7, f32 / 4.0f, f32 / 4.0f, this.z0);
                }
            } else if (this.s0 / f9 <= 0.62f) {
                float f33 = rectF.right;
                float f34 = height / 8;
                float f35 = rectF.top;
                RectF rectF8 = new RectF(f33 - f34, f35, f33, f34 + f35);
                float f36 = this.s0;
                canvas.drawRoundRect(rectF8, f36 / 4.0f, f36 / 4.0f, this.z0);
            }
            float f37 = this.M0;
            if (f37 != -1.0f) {
                if (f37 / f9 <= 0.62f) {
                    float f38 = rectF.right;
                    float f39 = height / 8;
                    float f40 = rectF.bottom;
                    RectF rectF9 = new RectF(f38 - f39, f40 - f39, f38, f40);
                    float f41 = this.M0;
                    canvas.drawRoundRect(rectF9, f41 / 4.0f, f41 / 4.0f, this.z0);
                }
            } else if (this.s0 / f9 <= 0.62f) {
                float f42 = rectF.right;
                float f43 = height / 8;
                float f44 = rectF.bottom;
                RectF rectF10 = new RectF(f42 - f43, f44 - f43, f42, f44);
                float f45 = this.s0;
                canvas.drawRoundRect(rectF10, f45 / 4.0f, f45 / 4.0f, this.z0);
            }
        }
        return createBitmap;
    }

    private void a(Canvas canvas, int i) {
        float f = this.J0;
        if (f == -1.0f) {
            f = this.s0;
        }
        int i2 = (int) f;
        int i3 = i / 2;
        if (i2 > i3) {
            i2 = i3;
        }
        float f2 = this.K0;
        if (f2 == -1.0f) {
            f2 = this.s0;
        }
        int i4 = (int) f2;
        if (i4 > i3) {
            i4 = i3;
        }
        float f3 = this.M0;
        if (f3 == -1.0f) {
            f3 = this.s0;
        }
        int i5 = (int) f3;
        if (i5 > i3) {
            i5 = i3;
        }
        float f4 = this.L0;
        int i6 = f4 == -1.0f ? (int) this.s0 : (int) f4;
        if (i6 <= i3) {
            i3 = i6;
        }
        float f5 = i2;
        float f6 = i4;
        float f7 = i5;
        float f8 = i3;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f5, f5, f6, f6, f7, f7, f8, f8}, null, null));
        shapeDrawable.getPaint().setColor(this.A0.getColor());
        shapeDrawable.setBounds(this.B0, this.C0, getWidth() - this.D0, getHeight() - this.E0);
        shapeDrawable.draw(canvas);
    }

    public void a(int i) {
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
            this.q0 = a("#2a" + hexString + hexString2 + hexString3);
        }
    }

    public static int a(String str) throws IllegalArgumentException {
        if (!str.startsWith("#")) {
            str = "#" + str;
        }
        return Color.parseColor(str);
    }
}
