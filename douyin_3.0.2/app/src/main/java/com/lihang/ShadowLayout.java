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

/* loaded from: classes.dex */
public class ShadowLayout extends FrameLayout {

    /* renamed from: a */
    private int f24848a;

    /* renamed from: b */
    private int f24849b;

    /* renamed from: c */
    private int f24850c;

    /* renamed from: d */
    private float f24851d;

    /* renamed from: e */
    private float f24852e;

    /* renamed from: f */
    private float f24853f;

    /* renamed from: g */
    private float f24854g;

    /* renamed from: h */
    private boolean f24855h;

    /* renamed from: i */
    private boolean f24856i;

    /* renamed from: j */
    private boolean f24857j;

    /* renamed from: k */
    private boolean f24858k;

    /* renamed from: l */
    private Paint f24859l;

    /* renamed from: m */
    private Paint f24860m;

    /* renamed from: n */
    private int f24861n;

    /* renamed from: o */
    private int f24862o;

    /* renamed from: p */
    private int f24863p;

    /* renamed from: q */
    private int f24864q;

    /* renamed from: r */
    private RectF f24865r;

    /* renamed from: s */
    private int f24866s;

    /* renamed from: t */
    private boolean f24867t;

    /* renamed from: u */
    private boolean f24868u;

    /* renamed from: v */
    private float f24869v;

    /* renamed from: w */
    private float f24870w;

    /* renamed from: x */
    private float f24871x;

    /* renamed from: y */
    private float f24872y;

    public ShadowLayout(Context context) {
        this(context, null);
    }

    public ShadowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShadowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f24865r = new RectF();
        this.f24866s = 3;
        this.f24867t = true;
        m11798a(context, attributeSet);
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        super.setSelected(z);
        int i = this.f24866s;
        if (i == 3 || i == 2) {
            if (z) {
                this.f24860m.setColor(this.f24849b);
            } else {
                this.f24860m.setColor(this.f24848a);
            }
            postInvalidate();
            invalidate();
        }
    }

    public void setMDx(float f) {
        float abs = Math.abs(f);
        float f2 = this.f24851d;
        if (abs <= f2) {
            this.f24853f = f;
        } else if (f > 0.0f) {
            this.f24853f = f2;
        } else {
            this.f24853f = -f2;
        }
        m11802a();
    }

    public void setMDy(float f) {
        float abs = Math.abs(f);
        float f2 = this.f24851d;
        if (abs <= f2) {
            this.f24854g = f;
        } else if (f > 0.0f) {
            this.f24854g = f2;
        } else {
            this.f24854g = -f2;
        }
        m11802a();
    }

    public float getmCornerRadius() {
        return this.f24852e;
    }

    public void setmCornerRadius(int i) {
        this.f24852e = i;
        if (getWidth() != 0 && getHeight() != 0) {
            m11800a(getWidth(), getHeight());
        }
    }

    public float getmShadowLimit() {
        return this.f24851d;
    }

    public void setmShadowLimit(int i) {
        this.f24851d = i;
        m11802a();
    }

    public void setmShadowColor(int i) {
        this.f24850c = i;
        if (getWidth() != 0 && getHeight() != 0) {
            m11800a(getWidth(), getHeight());
        }
    }

    public void setLeftShow(boolean z) {
        this.f24855h = z;
        m11802a();
    }

    public void setRightShow(boolean z) {
        this.f24856i = z;
        m11802a();
    }

    public void setTopShow(boolean z) {
        this.f24857j = z;
        m11802a();
    }

    public void setBottomShow(boolean z) {
        this.f24858k = z;
        m11802a();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i > 0 && i2 > 0) {
            m11800a(i, i2);
        }
    }

    /* renamed from: a */
    private void m11798a(Context context, AttributeSet attributeSet) {
        m11796a(attributeSet);
        this.f24859l = new Paint();
        this.f24859l.setAntiAlias(true);
        this.f24859l.setStyle(Paint.Style.FILL);
        this.f24860m = new Paint(1);
        this.f24860m.setStyle(Paint.Style.FILL);
        this.f24860m.setColor(this.f24848a);
        m11802a();
    }

    /* renamed from: a */
    public void m11802a() {
        if (this.f24868u) {
            int abs = (int) (this.f24851d + Math.abs(this.f24853f));
            int abs2 = (int) (this.f24851d + Math.abs(this.f24854g));
            if (this.f24855h) {
                this.f24861n = abs;
            } else {
                this.f24861n = 0;
            }
            if (this.f24857j) {
                this.f24862o = abs2;
            } else {
                this.f24862o = 0;
            }
            if (this.f24856i) {
                this.f24863p = abs;
            } else {
                this.f24863p = 0;
            }
            if (this.f24858k) {
                this.f24864q = abs2;
            } else {
                this.f24864q = 0;
            }
        } else {
            float abs3 = Math.abs(this.f24854g);
            float f = this.f24851d;
            if (abs3 > f) {
                if (this.f24854g > 0.0f) {
                    this.f24854g = f;
                } else {
                    this.f24854g = 0.0f - f;
                }
            }
            float abs4 = Math.abs(this.f24853f);
            float f2 = this.f24851d;
            if (abs4 > f2) {
                if (this.f24853f > 0.0f) {
                    this.f24853f = f2;
                } else {
                    this.f24853f = 0.0f - f2;
                }
            }
            if (this.f24857j) {
                this.f24862o = (int) (this.f24851d - this.f24854g);
            } else {
                this.f24862o = 0;
            }
            if (this.f24858k) {
                this.f24864q = (int) (this.f24851d + this.f24854g);
            } else {
                this.f24864q = 0;
            }
            if (this.f24856i) {
                this.f24863p = (int) (this.f24851d - this.f24853f);
            } else {
                this.f24863p = 0;
            }
            if (this.f24855h) {
                this.f24861n = (int) (this.f24851d + this.f24853f);
            } else {
                this.f24861n = 0;
            }
        }
        setPadding(this.f24861n, this.f24862o, this.f24863p, this.f24864q);
    }

    /* renamed from: a */
    private void m11800a(int i, int i2) {
        if (this.f24867t) {
            m11801a(this.f24850c);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(m11799a(i, i2, this.f24852e, this.f24851d, this.f24853f, this.f24854g, this.f24850c, 0));
            if (Build.VERSION.SDK_INT <= 16) {
                setBackgroundDrawable(bitmapDrawable);
            } else {
                setBackground(bitmapDrawable);
            }
        } else {
            setBackgroundColor(Color.parseColor("#00000000"));
        }
    }

    /* renamed from: a */
    private void m11796a(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4361R.styleable.ShadowLayout);
        if (obtainStyledAttributes != null) {
            try {
                this.f24867t = obtainStyledAttributes.getBoolean(C4361R.styleable.ShadowLayout_hl_isShowShadow, true);
                this.f24855h = obtainStyledAttributes.getBoolean(C4361R.styleable.ShadowLayout_hl_leftShow, true);
                this.f24856i = obtainStyledAttributes.getBoolean(C4361R.styleable.ShadowLayout_hl_rightShow, true);
                this.f24858k = obtainStyledAttributes.getBoolean(C4361R.styleable.ShadowLayout_hl_bottomShow, true);
                this.f24857j = obtainStyledAttributes.getBoolean(C4361R.styleable.ShadowLayout_hl_topShow, true);
                this.f24852e = obtainStyledAttributes.getDimension(C4361R.styleable.ShadowLayout_hl_cornerRadius, getResources().getDimension(C4361R.dimen.dp_0));
                this.f24869v = obtainStyledAttributes.getDimension(C4361R.styleable.ShadowLayout_hl_cornerRadius_leftTop, -1.0f);
                this.f24871x = obtainStyledAttributes.getDimension(C4361R.styleable.ShadowLayout_hl_cornerRadius_leftBottom, -1.0f);
                this.f24870w = obtainStyledAttributes.getDimension(C4361R.styleable.ShadowLayout_hl_cornerRadius_rigthTop, -1.0f);
                this.f24872y = obtainStyledAttributes.getDimension(C4361R.styleable.ShadowLayout_hl_cornerRadius_rightBottom, -1.0f);
                this.f24851d = obtainStyledAttributes.getDimension(C4361R.styleable.ShadowLayout_hl_shadowLimit, getResources().getDimension(C4361R.dimen.dp_5));
                this.f24853f = obtainStyledAttributes.getDimension(C4361R.styleable.ShadowLayout_hl_dx, 0.0f);
                this.f24854g = obtainStyledAttributes.getDimension(C4361R.styleable.ShadowLayout_hl_dy, 0.0f);
                this.f24850c = obtainStyledAttributes.getColor(C4361R.styleable.ShadowLayout_hl_shadowColor, getResources().getColor(C4361R.color.default_shadow_color));
                this.f24848a = obtainStyledAttributes.getColor(C4361R.styleable.ShadowLayout_hl_shadowBackColor, getResources().getColor(C4361R.color.default_shadowback_color));
                this.f24849b = obtainStyledAttributes.getColor(C4361R.styleable.ShadowLayout_hl_shadowBackColorClicked, getResources().getColor(C4361R.color.default_shadowback_color));
                if (this.f24849b != -1) {
                    setClickable(true);
                }
                this.f24866s = obtainStyledAttributes.getInt(C4361R.styleable.ShadowLayout_hl_selectorMode, 3);
                this.f24868u = obtainStyledAttributes.getBoolean(C4361R.styleable.ShadowLayout_hl_isSym, true);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
    }

    /* renamed from: a */
    private Bitmap m11799a(int i, int i2, float f, float f2, float f3, float f4, int i3, int i4) {
        float f5 = f3 / 4.0f;
        float f6 = f4 / 4.0f;
        int i5 = i / 4;
        int i6 = i2 / 4;
        float f7 = f / 4.0f;
        float f8 = f2 / 4.0f;
        Bitmap createBitmap = Bitmap.createBitmap(i5, i6, Bitmap.Config.ARGB_4444);
        Canvas canvas = new Canvas(createBitmap);
        RectF rectF = new RectF(f8, f8, i5 - f8, i6 - f8);
        if (this.f24868u) {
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
        this.f24859l.setColor(i4);
        if (!isInEditMode()) {
            this.f24859l.setShadowLayer(f8, f5, f6, i3);
        }
        if (this.f24871x == -1.0f && this.f24869v == -1.0f && this.f24870w == -1.0f && this.f24872y == -1.0f) {
            canvas.drawRoundRect(rectF, f7, f7, this.f24859l);
        } else {
            RectF rectF2 = this.f24865r;
            rectF2.left = this.f24861n;
            rectF2.top = this.f24862o;
            rectF2.right = getWidth() - this.f24863p;
            this.f24865r.bottom = getHeight() - this.f24864q;
            int height = (getHeight() - this.f24864q) - this.f24862o;
            int width = (getWidth() - this.f24863p) - this.f24861n;
            if (width <= height) {
                height = width;
            }
            float f9 = height / 2;
            canvas.drawRoundRect(rectF, f9, f9, this.f24859l);
            float f10 = this.f24869v;
            if (f10 != -1.0f) {
                if (f10 / f9 <= 0.62f) {
                    float f11 = height / 8;
                    RectF rectF3 = new RectF(rectF.left, rectF.top, rectF.left + f11, rectF.top + f11);
                    float f12 = this.f24869v;
                    canvas.drawRoundRect(rectF3, f12 / 4.0f, f12 / 4.0f, this.f24859l);
                }
            } else if (this.f24852e / f9 <= 0.62f) {
                float f13 = height / 8;
                RectF rectF4 = new RectF(rectF.left, rectF.top, rectF.left + f13, rectF.top + f13);
                float f14 = this.f24852e;
                canvas.drawRoundRect(rectF4, f14 / 4.0f, f14 / 4.0f, this.f24859l);
            }
            float f15 = this.f24871x;
            if (f15 != -1.0f) {
                if (f15 / f9 <= 0.62f) {
                    float f16 = height / 8;
                    RectF rectF5 = new RectF(rectF.left, rectF.bottom - f16, rectF.left + f16, rectF.bottom);
                    float f17 = this.f24871x;
                    canvas.drawRoundRect(rectF5, f17 / 4.0f, f17 / 4.0f, this.f24859l);
                }
            } else if (this.f24852e / f9 <= 0.62f) {
                float f18 = height / 8;
                RectF rectF6 = new RectF(rectF.left, rectF.bottom - f18, rectF.left + f18, rectF.bottom);
                float f19 = this.f24852e;
                canvas.drawRoundRect(rectF6, f19 / 4.0f, f19 / 4.0f, this.f24859l);
            }
            float f20 = this.f24870w;
            if (f20 != -1.0f) {
                if (f20 / f9 <= 0.62f) {
                    float f21 = height / 8;
                    RectF rectF7 = new RectF(rectF.right - f21, rectF.top, rectF.right, rectF.top + f21);
                    float f22 = this.f24870w;
                    canvas.drawRoundRect(rectF7, f22 / 4.0f, f22 / 4.0f, this.f24859l);
                }
            } else if (this.f24852e / f9 <= 0.62f) {
                float f23 = height / 8;
                RectF rectF8 = new RectF(rectF.right - f23, rectF.top, rectF.right, rectF.top + f23);
                float f24 = this.f24852e;
                canvas.drawRoundRect(rectF8, f24 / 4.0f, f24 / 4.0f, this.f24859l);
            }
            float f25 = this.f24872y;
            if (f25 != -1.0f) {
                if (f25 / f9 <= 0.62f) {
                    float f26 = height / 8;
                    RectF rectF9 = new RectF(rectF.right - f26, rectF.bottom - f26, rectF.right, rectF.bottom);
                    float f27 = this.f24872y;
                    canvas.drawRoundRect(rectF9, f27 / 4.0f, f27 / 4.0f, this.f24859l);
                }
            } else if (this.f24852e / f9 <= 0.62f) {
                float f28 = height / 8;
                RectF rectF10 = new RectF(rectF.right - f28, rectF.bottom - f28, rectF.right, rectF.bottom);
                float f29 = this.f24852e;
                canvas.drawRoundRect(rectF10, f29 / 4.0f, f29 / 4.0f, this.f24859l);
            }
        }
        return createBitmap;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.f24865r;
        rectF.left = this.f24861n;
        rectF.top = this.f24862o;
        rectF.right = getWidth() - this.f24863p;
        this.f24865r.bottom = getHeight() - this.f24864q;
        int i = (int) (this.f24865r.bottom - this.f24865r.top);
        if (this.f24869v == 0.0f && this.f24871x == 0.0f && this.f24870w == 0.0f && this.f24872y == 0.0f) {
            float f = this.f24852e;
            float f2 = i / 2;
            if (f > f2) {
                canvas.drawRoundRect(this.f24865r, f2, f2, this.f24860m);
            } else {
                canvas.drawRoundRect(this.f24865r, f, f, this.f24860m);
            }
        } else {
            m11797a(canvas, i);
        }
    }

    /* renamed from: a */
    private void m11797a(Canvas canvas, int i) {
        float f = this.f24869v;
        int i2 = f == -1.0f ? (int) this.f24852e : (int) f;
        int i3 = i / 2;
        if (i2 > i3) {
            i2 = i3;
        }
        float f2 = this.f24870w;
        int i4 = f2 == -1.0f ? (int) this.f24852e : (int) f2;
        if (i4 > i3) {
            i4 = i3;
        }
        float f3 = this.f24872y;
        int i5 = f3 == -1.0f ? (int) this.f24852e : (int) f3;
        if (i5 > i3) {
            i5 = i3;
        }
        float f4 = this.f24871x;
        int i6 = f4 == -1.0f ? (int) this.f24852e : (int) f4;
        if (i6 <= i3) {
            i3 = i6;
        }
        float f5 = i2;
        float f6 = i4;
        float f7 = i5;
        float f8 = i3;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f5, f5, f6, f6, f7, f7, f8, f8}, null, null));
        shapeDrawable.getPaint().setColor(this.f24860m.getColor());
        shapeDrawable.setBounds(this.f24861n, this.f24862o, getWidth() - this.f24863p, getHeight() - this.f24864q);
        shapeDrawable.draw(canvas);
    }

    /* renamed from: a */
    public void m11801a(int i) {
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
            this.f24850c = m11795a("#2a" + hexString + hexString2 + hexString3);
        }
    }

    /* renamed from: a */
    public static int m11795a(String str) throws IllegalArgumentException {
        if (!str.startsWith("#")) {
            str = "#" + str;
        }
        return Color.parseColor(str);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f24849b != -1) {
            switch (motionEvent.getAction()) {
                case 0:
                    if (!isSelected() && this.f24866s != 2) {
                        this.f24860m.setColor(this.f24849b);
                        postInvalidate();
                        break;
                    }
                    break;
                case 1:
                    if (!isSelected() && this.f24866s != 2) {
                        this.f24860m.setColor(this.f24848a);
                        postInvalidate();
                        break;
                    }
                    break;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
