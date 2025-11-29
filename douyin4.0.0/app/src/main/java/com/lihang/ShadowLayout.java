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

    /* renamed from: a */
    private int f27032a;

    /* renamed from: b */
    private int f27033b;

    /* renamed from: c */
    private int f27034c;

    /* renamed from: d */
    private float f27035d;

    /* renamed from: e */
    private float f27036e;

    /* renamed from: f */
    private float f27037f;

    /* renamed from: g */
    private float f27038g;

    /* renamed from: h */
    private boolean f27039h;

    /* renamed from: i */
    private boolean f27040i;

    /* renamed from: j */
    private boolean f27041j;

    /* renamed from: k */
    private boolean f27042k;

    /* renamed from: l */
    private Paint f27043l;

    /* renamed from: m */
    private Paint f27044m;

    /* renamed from: n */
    private int f27045n;

    /* renamed from: o */
    private int f27046o;

    /* renamed from: p */
    private int f27047p;

    /* renamed from: q */
    private int f27048q;

    /* renamed from: r */
    private RectF f27049r;

    /* renamed from: s */
    private int f27050s;

    /* renamed from: t */
    private boolean f27051t;

    /* renamed from: u */
    private boolean f27052u;

    /* renamed from: v */
    private float f27053v;

    /* renamed from: w */
    private float f27054w;

    /* renamed from: x */
    private float f27055x;

    /* renamed from: y */
    private float f27056y;

    public ShadowLayout(Context context) {
        this(context, null);
    }

    public ShadowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShadowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f27049r = new RectF();
        this.f27050s = 3;
        this.f27051t = true;
        m14200a(context, attributeSet);
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        super.setSelected(z);
        int i = this.f27050s;
        if (i == 3 || i == 2) {
            if (z) {
                this.f27044m.setColor(this.f27033b);
            } else {
                this.f27044m.setColor(this.f27032a);
            }
            postInvalidate();
            invalidate();
        }
    }

    public void setMDx(float f) {
        float abs = Math.abs(f);
        float f2 = this.f27035d;
        if (abs <= f2) {
            this.f27037f = f;
        } else if (f > 0.0f) {
            this.f27037f = f2;
        } else {
            this.f27037f = -f2;
        }
        m14204a();
    }

    public void setMDy(float f) {
        float abs = Math.abs(f);
        float f2 = this.f27035d;
        if (abs <= f2) {
            this.f27038g = f;
        } else if (f > 0.0f) {
            this.f27038g = f2;
        } else {
            this.f27038g = -f2;
        }
        m14204a();
    }

    public float getmCornerRadius() {
        return this.f27036e;
    }

    public void setmCornerRadius(int i) {
        this.f27036e = i;
        if (getWidth() != 0 && getHeight() != 0) {
            m14202a(getWidth(), getHeight());
        }
    }

    public float getmShadowLimit() {
        return this.f27035d;
    }

    public void setmShadowLimit(int i) {
        this.f27035d = i;
        m14204a();
    }

    public void setmShadowColor(int i) {
        this.f27034c = i;
        if (getWidth() != 0 && getHeight() != 0) {
            m14202a(getWidth(), getHeight());
        }
    }

    public void setLeftShow(boolean z) {
        this.f27039h = z;
        m14204a();
    }

    public void setRightShow(boolean z) {
        this.f27040i = z;
        m14204a();
    }

    public void setTopShow(boolean z) {
        this.f27041j = z;
        m14204a();
    }

    public void setBottomShow(boolean z) {
        this.f27042k = z;
        m14204a();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i > 0 && i2 > 0) {
            m14202a(i, i2);
        }
    }

    /* renamed from: a */
    private void m14200a(Context context, AttributeSet attributeSet) {
        m14198a(attributeSet);
        this.f27043l = new Paint();
        this.f27043l.setAntiAlias(true);
        this.f27043l.setStyle(Paint.Style.FILL);
        this.f27044m = new Paint(1);
        this.f27044m.setStyle(Paint.Style.FILL);
        this.f27044m.setColor(this.f27032a);
        m14204a();
    }

    /* renamed from: a */
    public void m14204a() {
        if (this.f27052u) {
            int abs = (int) (this.f27035d + Math.abs(this.f27037f));
            int abs2 = (int) (this.f27035d + Math.abs(this.f27038g));
            if (this.f27039h) {
                this.f27045n = abs;
            } else {
                this.f27045n = 0;
            }
            if (this.f27041j) {
                this.f27046o = abs2;
            } else {
                this.f27046o = 0;
            }
            if (this.f27040i) {
                this.f27047p = abs;
            } else {
                this.f27047p = 0;
            }
            if (this.f27042k) {
                this.f27048q = abs2;
            } else {
                this.f27048q = 0;
            }
        } else {
            float abs3 = Math.abs(this.f27038g);
            float f = this.f27035d;
            if (abs3 > f) {
                if (this.f27038g > 0.0f) {
                    this.f27038g = f;
                } else {
                    this.f27038g = 0.0f - f;
                }
            }
            float abs4 = Math.abs(this.f27037f);
            float f2 = this.f27035d;
            if (abs4 > f2) {
                if (this.f27037f > 0.0f) {
                    this.f27037f = f2;
                } else {
                    this.f27037f = 0.0f - f2;
                }
            }
            if (this.f27041j) {
                this.f27046o = (int) (this.f27035d - this.f27038g);
            } else {
                this.f27046o = 0;
            }
            if (this.f27042k) {
                this.f27048q = (int) (this.f27035d + this.f27038g);
            } else {
                this.f27048q = 0;
            }
            if (this.f27040i) {
                this.f27047p = (int) (this.f27035d - this.f27037f);
            } else {
                this.f27047p = 0;
            }
            if (this.f27039h) {
                this.f27045n = (int) (this.f27035d + this.f27037f);
            } else {
                this.f27045n = 0;
            }
        }
        setPadding(this.f27045n, this.f27046o, this.f27047p, this.f27048q);
    }

    /* renamed from: a */
    private void m14202a(int i, int i2) {
        if (this.f27051t) {
            m14203a(this.f27034c);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(m14201a(i, i2, this.f27036e, this.f27035d, this.f27037f, this.f27038g, this.f27034c, 0));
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
    private void m14198a(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4750R.styleable.ShadowLayout);
        if (obtainStyledAttributes != null) {
            try {
                this.f27051t = obtainStyledAttributes.getBoolean(C4750R.styleable.ShadowLayout_hl_isShowShadow, true);
                this.f27039h = obtainStyledAttributes.getBoolean(C4750R.styleable.ShadowLayout_hl_leftShow, true);
                this.f27040i = obtainStyledAttributes.getBoolean(C4750R.styleable.ShadowLayout_hl_rightShow, true);
                this.f27042k = obtainStyledAttributes.getBoolean(C4750R.styleable.ShadowLayout_hl_bottomShow, true);
                this.f27041j = obtainStyledAttributes.getBoolean(C4750R.styleable.ShadowLayout_hl_topShow, true);
                this.f27036e = obtainStyledAttributes.getDimension(C4750R.styleable.ShadowLayout_hl_cornerRadius, getResources().getDimension(C4750R.dimen.dp_0));
                this.f27053v = obtainStyledAttributes.getDimension(C4750R.styleable.ShadowLayout_hl_cornerRadius_leftTop, -1.0f);
                this.f27055x = obtainStyledAttributes.getDimension(C4750R.styleable.ShadowLayout_hl_cornerRadius_leftBottom, -1.0f);
                this.f27054w = obtainStyledAttributes.getDimension(C4750R.styleable.ShadowLayout_hl_cornerRadius_rigthTop, -1.0f);
                this.f27056y = obtainStyledAttributes.getDimension(C4750R.styleable.ShadowLayout_hl_cornerRadius_rightBottom, -1.0f);
                this.f27035d = obtainStyledAttributes.getDimension(C4750R.styleable.ShadowLayout_hl_shadowLimit, getResources().getDimension(C4750R.dimen.dp_5));
                this.f27037f = obtainStyledAttributes.getDimension(C4750R.styleable.ShadowLayout_hl_dx, 0.0f);
                this.f27038g = obtainStyledAttributes.getDimension(C4750R.styleable.ShadowLayout_hl_dy, 0.0f);
                this.f27034c = obtainStyledAttributes.getColor(C4750R.styleable.ShadowLayout_hl_shadowColor, getResources().getColor(C4750R.color.default_shadow_color));
                this.f27032a = obtainStyledAttributes.getColor(C4750R.styleable.ShadowLayout_hl_shadowBackColor, getResources().getColor(C4750R.color.default_shadowback_color));
                this.f27033b = obtainStyledAttributes.getColor(C4750R.styleable.ShadowLayout_hl_shadowBackColorClicked, getResources().getColor(C4750R.color.default_shadowback_color));
                if (this.f27033b != -1) {
                    setClickable(true);
                }
                this.f27050s = obtainStyledAttributes.getInt(C4750R.styleable.ShadowLayout_hl_selectorMode, 3);
                this.f27052u = obtainStyledAttributes.getBoolean(C4750R.styleable.ShadowLayout_hl_isSym, true);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
    }

    /* renamed from: a */
    private Bitmap m14201a(int i, int i2, float f, float f2, float f3, float f4, int i3, int i4) {
        float f5 = f3 / 4.0f;
        float f6 = f4 / 4.0f;
        int i5 = i / 4;
        int i6 = i2 / 4;
        float f7 = f / 4.0f;
        float f8 = f2 / 4.0f;
        Bitmap createBitmap = Bitmap.createBitmap(i5, i6, Bitmap.Config.ARGB_4444);
        Canvas canvas = new Canvas(createBitmap);
        RectF rectF = new RectF(f8, f8, i5 - f8, i6 - f8);
        if (this.f27052u) {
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
        this.f27043l.setColor(i4);
        if (!isInEditMode()) {
            this.f27043l.setShadowLayer(f8, f5, f6, i3);
        }
        if (this.f27055x == -1.0f && this.f27053v == -1.0f && this.f27054w == -1.0f && this.f27056y == -1.0f) {
            canvas.drawRoundRect(rectF, f7, f7, this.f27043l);
        } else {
            RectF rectF2 = this.f27049r;
            rectF2.left = this.f27045n;
            rectF2.top = this.f27046o;
            rectF2.right = getWidth() - this.f27047p;
            this.f27049r.bottom = getHeight() - this.f27048q;
            int height = (getHeight() - this.f27048q) - this.f27046o;
            int width = (getWidth() - this.f27047p) - this.f27045n;
            if (width <= height) {
                height = width;
            }
            float f9 = height / 2;
            canvas.drawRoundRect(rectF, f9, f9, this.f27043l);
            float f10 = this.f27053v;
            if (f10 != -1.0f) {
                if (f10 / f9 <= 0.62f) {
                    float f11 = height / 8;
                    RectF rectF3 = new RectF(rectF.left, rectF.top, rectF.left + f11, rectF.top + f11);
                    float f12 = this.f27053v;
                    canvas.drawRoundRect(rectF3, f12 / 4.0f, f12 / 4.0f, this.f27043l);
                }
            } else if (this.f27036e / f9 <= 0.62f) {
                float f13 = height / 8;
                RectF rectF4 = new RectF(rectF.left, rectF.top, rectF.left + f13, rectF.top + f13);
                float f14 = this.f27036e;
                canvas.drawRoundRect(rectF4, f14 / 4.0f, f14 / 4.0f, this.f27043l);
            }
            float f15 = this.f27055x;
            if (f15 != -1.0f) {
                if (f15 / f9 <= 0.62f) {
                    float f16 = height / 8;
                    RectF rectF5 = new RectF(rectF.left, rectF.bottom - f16, rectF.left + f16, rectF.bottom);
                    float f17 = this.f27055x;
                    canvas.drawRoundRect(rectF5, f17 / 4.0f, f17 / 4.0f, this.f27043l);
                }
            } else if (this.f27036e / f9 <= 0.62f) {
                float f18 = height / 8;
                RectF rectF6 = new RectF(rectF.left, rectF.bottom - f18, rectF.left + f18, rectF.bottom);
                float f19 = this.f27036e;
                canvas.drawRoundRect(rectF6, f19 / 4.0f, f19 / 4.0f, this.f27043l);
            }
            float f20 = this.f27054w;
            if (f20 != -1.0f) {
                if (f20 / f9 <= 0.62f) {
                    float f21 = height / 8;
                    RectF rectF7 = new RectF(rectF.right - f21, rectF.top, rectF.right, rectF.top + f21);
                    float f22 = this.f27054w;
                    canvas.drawRoundRect(rectF7, f22 / 4.0f, f22 / 4.0f, this.f27043l);
                }
            } else if (this.f27036e / f9 <= 0.62f) {
                float f23 = height / 8;
                RectF rectF8 = new RectF(rectF.right - f23, rectF.top, rectF.right, rectF.top + f23);
                float f24 = this.f27036e;
                canvas.drawRoundRect(rectF8, f24 / 4.0f, f24 / 4.0f, this.f27043l);
            }
            float f25 = this.f27056y;
            if (f25 != -1.0f) {
                if (f25 / f9 <= 0.62f) {
                    float f26 = height / 8;
                    RectF rectF9 = new RectF(rectF.right - f26, rectF.bottom - f26, rectF.right, rectF.bottom);
                    float f27 = this.f27056y;
                    canvas.drawRoundRect(rectF9, f27 / 4.0f, f27 / 4.0f, this.f27043l);
                }
            } else if (this.f27036e / f9 <= 0.62f) {
                float f28 = height / 8;
                RectF rectF10 = new RectF(rectF.right - f28, rectF.bottom - f28, rectF.right, rectF.bottom);
                float f29 = this.f27036e;
                canvas.drawRoundRect(rectF10, f29 / 4.0f, f29 / 4.0f, this.f27043l);
            }
        }
        return createBitmap;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.f27049r;
        rectF.left = this.f27045n;
        rectF.top = this.f27046o;
        rectF.right = getWidth() - this.f27047p;
        this.f27049r.bottom = getHeight() - this.f27048q;
        int i = (int) (this.f27049r.bottom - this.f27049r.top);
        if (this.f27053v == 0.0f && this.f27055x == 0.0f && this.f27054w == 0.0f && this.f27056y == 0.0f) {
            float f = this.f27036e;
            float f2 = i / 2;
            if (f > f2) {
                canvas.drawRoundRect(this.f27049r, f2, f2, this.f27044m);
            } else {
                canvas.drawRoundRect(this.f27049r, f, f, this.f27044m);
            }
        } else {
            m14199a(canvas, i);
        }
    }

    /* renamed from: a */
    private void m14199a(Canvas canvas, int i) {
        float f = this.f27053v;
        int i2 = f == -1.0f ? (int) this.f27036e : (int) f;
        int i3 = i / 2;
        if (i2 > i3) {
            i2 = i3;
        }
        float f2 = this.f27054w;
        int i4 = f2 == -1.0f ? (int) this.f27036e : (int) f2;
        if (i4 > i3) {
            i4 = i3;
        }
        float f3 = this.f27056y;
        int i5 = f3 == -1.0f ? (int) this.f27036e : (int) f3;
        if (i5 > i3) {
            i5 = i3;
        }
        float f4 = this.f27055x;
        int i6 = f4 == -1.0f ? (int) this.f27036e : (int) f4;
        if (i6 <= i3) {
            i3 = i6;
        }
        float f5 = i2;
        float f6 = i4;
        float f7 = i5;
        float f8 = i3;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f5, f5, f6, f6, f7, f7, f8, f8}, null, null));
        shapeDrawable.getPaint().setColor(this.f27044m.getColor());
        shapeDrawable.setBounds(this.f27045n, this.f27046o, getWidth() - this.f27047p, getHeight() - this.f27048q);
        shapeDrawable.draw(canvas);
    }

    /* renamed from: a */
    public void m14203a(int i) {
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
            this.f27034c = m14197a("#2a" + hexString + hexString2 + hexString3);
        }
    }

    /* renamed from: a */
    public static int m14197a(String str) throws IllegalArgumentException {
        if (!str.startsWith("#")) {
            str = "#" + str;
        }
        return Color.parseColor(str);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f27033b != -1) {
            switch (motionEvent.getAction()) {
                case 0:
                    if (!isSelected() && this.f27050s != 2) {
                        this.f27044m.setColor(this.f27033b);
                        postInvalidate();
                        break;
                    }
                    break;
                case 1:
                    if (!isSelected() && this.f27050s != 2) {
                        this.f27044m.setColor(this.f27032a);
                        postInvalidate();
                        break;
                    }
                    break;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
