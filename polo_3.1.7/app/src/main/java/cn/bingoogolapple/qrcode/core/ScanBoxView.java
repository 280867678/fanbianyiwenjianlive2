package cn.bingoogolapple.qrcode.core;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import d.a.a.a.a;

/* loaded from: classes.dex */
public class ScanBoxView extends View {
    public String D;
    public String E;
    public int G;
    public int J;
    public Drawable P;
    public Bitmap Q;
    public float R;
    public float S;
    public Bitmap T;
    public Bitmap U;
    public Bitmap V;
    public Bitmap W;
    public float a0;

    /* renamed from: b  reason: collision with root package name */
    public int f92b;
    public StaticLayout b0;

    /* renamed from: c  reason: collision with root package name */
    public int f93c;
    public int c0;

    /* renamed from: d  reason: collision with root package name */
    public Rect f94d;

    /* renamed from: e  reason: collision with root package name */
    public float f95e;

    /* renamed from: f  reason: collision with root package name */
    public float f96f;
    public QRCodeView g0;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int w;

    /* renamed from: g  reason: collision with root package name */
    public Paint f97g = new Paint();

    /* renamed from: i  reason: collision with root package name */
    public int f99i = Color.parseColor("#33FFFFFF");
    public int j = -1;
    public int r = -1;
    public int s = 0;
    public boolean t = false;
    public Drawable u = null;
    public Bitmap v = null;
    public int x = -1;
    public int y = 1000;
    public float z = -1.0f;
    public int A = 1;
    public int B = 0;
    public boolean C = false;
    public String F = null;
    public int H = -1;
    public boolean I = false;
    public boolean K = false;
    public int L = Color.parseColor("#22000000");
    public boolean M = false;
    public boolean N = false;
    public boolean O = false;

    /* renamed from: h  reason: collision with root package name */
    public TextPaint f98h = new TextPaint();
    public boolean d0 = false;
    public boolean e0 = false;
    public boolean f0 = false;

    public ScanBoxView(Context context) {
        super(context);
        this.f97g.setAntiAlias(true);
        this.k = a.a(context, 20.0f);
        this.l = a.a(context, 3.0f);
        this.q = a.a(context, 1.0f);
        this.p = a.a(context, 90.0f);
        this.m = a.a(context, 200.0f);
        this.o = a.a(context, 140.0f);
        this.w = a.a(context, 1.0f);
        this.f92b = a.a(context, 2.0f);
        this.G = a.b(context, 14.0f);
        this.J = a.a(context, 20.0f);
        this.f98h.setAntiAlias(true);
        this.c0 = a.a(context, 4.0f);
    }

    public void a(QRCodeView qRCodeView, AttributeSet attributeSet) {
        this.g0 = qRCodeView;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.QRCodeView);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            a(obtainStyledAttributes.getIndex(i2), obtainStyledAttributes);
        }
        obtainStyledAttributes.recycle();
        a();
    }

    public final void b(Canvas canvas) {
        if (this.a0 > 0.0f) {
            this.f97g.setStyle(Paint.Style.STROKE);
            this.f97g.setColor(this.j);
            this.f97g.setStrokeWidth(this.l);
            int i2 = this.A;
            if (i2 == 1) {
                Rect rect = this.f94d;
                int i3 = rect.left;
                float f2 = this.a0;
                int i4 = rect.top;
                canvas.drawLine(i3 - f2, i4, (i3 - f2) + this.k, i4, this.f97g);
                Rect rect2 = this.f94d;
                int i5 = rect2.left;
                int i6 = rect2.top;
                float f3 = this.a0;
                canvas.drawLine(i5, i6 - f3, i5, (i6 - f3) + this.k, this.f97g);
                Rect rect3 = this.f94d;
                int i7 = rect3.right;
                float f4 = this.a0;
                int i8 = rect3.top;
                canvas.drawLine(i7 + f4, i8, (i7 + f4) - this.k, i8, this.f97g);
                Rect rect4 = this.f94d;
                int i9 = rect4.right;
                int i10 = rect4.top;
                float f5 = this.a0;
                canvas.drawLine(i9, i10 - f5, i9, (i10 - f5) + this.k, this.f97g);
                Rect rect5 = this.f94d;
                int i11 = rect5.left;
                float f6 = this.a0;
                int i12 = rect5.bottom;
                canvas.drawLine(i11 - f6, i12, (i11 - f6) + this.k, i12, this.f97g);
                Rect rect6 = this.f94d;
                int i13 = rect6.left;
                int i14 = rect6.bottom;
                float f7 = this.a0;
                canvas.drawLine(i13, i14 + f7, i13, (i14 + f7) - this.k, this.f97g);
                Rect rect7 = this.f94d;
                int i15 = rect7.right;
                float f8 = this.a0;
                int i16 = rect7.bottom;
                canvas.drawLine(i15 + f8, i16, (i15 + f8) - this.k, i16, this.f97g);
                Rect rect8 = this.f94d;
                int i17 = rect8.right;
                int i18 = rect8.bottom;
                float f9 = this.a0;
                canvas.drawLine(i17, i18 + f9, i17, (i18 + f9) - this.k, this.f97g);
            } else if (i2 == 2) {
                Rect rect9 = this.f94d;
                int i19 = rect9.left;
                int i20 = rect9.top;
                float f10 = this.a0;
                canvas.drawLine(i19, i20 + f10, i19 + this.k, i20 + f10, this.f97g);
                Rect rect10 = this.f94d;
                int i21 = rect10.left;
                float f11 = this.a0;
                int i22 = rect10.top;
                canvas.drawLine(i21 + f11, i22, i21 + f11, i22 + this.k, this.f97g);
                Rect rect11 = this.f94d;
                int i23 = rect11.right;
                int i24 = rect11.top;
                float f12 = this.a0;
                canvas.drawLine(i23, i24 + f12, i23 - this.k, i24 + f12, this.f97g);
                Rect rect12 = this.f94d;
                int i25 = rect12.right;
                float f13 = this.a0;
                int i26 = rect12.top;
                canvas.drawLine(i25 - f13, i26, i25 - f13, i26 + this.k, this.f97g);
                Rect rect13 = this.f94d;
                int i27 = rect13.left;
                int i28 = rect13.bottom;
                float f14 = this.a0;
                canvas.drawLine(i27, i28 - f14, i27 + this.k, i28 - f14, this.f97g);
                Rect rect14 = this.f94d;
                int i29 = rect14.left;
                float f15 = this.a0;
                int i30 = rect14.bottom;
                canvas.drawLine(i29 + f15, i30, i29 + f15, i30 - this.k, this.f97g);
                Rect rect15 = this.f94d;
                int i31 = rect15.right;
                int i32 = rect15.bottom;
                float f16 = this.a0;
                canvas.drawLine(i31, i32 - f16, i31 - this.k, i32 - f16, this.f97g);
                Rect rect16 = this.f94d;
                int i33 = rect16.right;
                float f17 = this.a0;
                int i34 = rect16.bottom;
                canvas.drawLine(i33 - f17, i34, i33 - f17, i34 - this.k, this.f97g);
            }
        }
    }

    public final void c(Canvas canvas) {
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        if (this.f99i != 0) {
            this.f97g.setStyle(Paint.Style.FILL);
            this.f97g.setColor(this.f99i);
            float f2 = width;
            canvas.drawRect(0.0f, 0.0f, f2, this.f94d.top, this.f97g);
            Rect rect = this.f94d;
            canvas.drawRect(0.0f, rect.top, rect.left, rect.bottom + 1, this.f97g);
            Rect rect2 = this.f94d;
            canvas.drawRect(rect2.right + 1, rect2.top, f2, rect2.bottom + 1, this.f97g);
            canvas.drawRect(0.0f, this.f94d.bottom + 1, f2, height, this.f97g);
        }
    }

    public final void d(Canvas canvas) {
        if (this.C) {
            if (this.Q != null) {
                Rect rect = this.f94d;
                float f2 = this.a0;
                int i2 = this.s;
                RectF rectF = new RectF(rect.left + f2 + 0.5f, rect.top + f2 + i2, this.S, (rect.bottom - f2) - i2);
                Rect rect2 = new Rect((int) (this.Q.getWidth() - rectF.width()), 0, this.Q.getWidth(), this.Q.getHeight());
                if (rect2.left < 0) {
                    rect2.left = 0;
                    rectF.left = rectF.right - rect2.width();
                }
                canvas.drawBitmap(this.Q, rect2, rectF, this.f97g);
                return;
            }
            Bitmap bitmap = this.v;
            if (bitmap != null) {
                float f3 = this.f96f;
                canvas.drawBitmap(this.v, (Rect) null, new RectF(f3, this.f94d.top + this.a0 + this.s, bitmap.getWidth() + f3, (this.f94d.bottom - this.a0) - this.s), this.f97g);
                return;
            }
            this.f97g.setStyle(Paint.Style.FILL);
            this.f97g.setColor(this.r);
            float f4 = this.f96f;
            Rect rect3 = this.f94d;
            float f5 = this.a0;
            int i3 = this.s;
            canvas.drawRect(f4, rect3.top + f5 + i3, this.q + f4, (rect3.bottom - f5) - i3, this.f97g);
        } else if (this.Q != null) {
            Rect rect4 = this.f94d;
            float f6 = this.a0;
            int i4 = this.s;
            RectF rectF2 = new RectF(rect4.left + f6 + i4, rect4.top + f6 + 0.5f, (rect4.right - f6) - i4, this.R);
            Rect rect5 = new Rect(0, (int) (this.Q.getHeight() - rectF2.height()), this.Q.getWidth(), this.Q.getHeight());
            if (rect5.top < 0) {
                rect5.top = 0;
                rectF2.top = rectF2.bottom - rect5.height();
            }
            canvas.drawBitmap(this.Q, rect5, rectF2, this.f97g);
        } else {
            Bitmap bitmap2 = this.v;
            if (bitmap2 != null) {
                Rect rect6 = this.f94d;
                float f7 = this.a0;
                int i5 = this.s;
                float f8 = rect6.left + f7 + i5;
                float f9 = this.f95e;
                canvas.drawBitmap(this.v, (Rect) null, new RectF(f8, f9, (rect6.right - f7) - i5, bitmap2.getHeight() + f9), this.f97g);
                return;
            }
            this.f97g.setStyle(Paint.Style.FILL);
            this.f97g.setColor(this.r);
            Rect rect7 = this.f94d;
            float f10 = this.a0;
            int i6 = this.s;
            float f11 = this.f95e;
            canvas.drawRect(rect7.left + f10 + i6, f11, (rect7.right - f10) - i6, f11 + this.q, this.f97g);
        }
    }

    public final void e(Canvas canvas) {
        Rect rect;
        Rect rect2;
        int i2;
        if (!TextUtils.isEmpty(this.F) && this.b0 != null) {
            if (this.I) {
                if (this.M) {
                    this.f97g.setColor(this.L);
                    this.f97g.setStyle(Paint.Style.FILL);
                    if (this.K) {
                        Rect rect3 = new Rect();
                        TextPaint textPaint = this.f98h;
                        String str = this.F;
                        textPaint.getTextBounds(str, 0, str.length(), rect3);
                        float width = ((canvas.getWidth() - rect3.width()) / 2) - this.c0;
                        RectF rectF = new RectF(width, (this.f94d.bottom + this.J) - i2, rect3.width() + width + (this.c0 * 2), this.f94d.bottom + this.J + this.b0.getHeight() + this.c0);
                        int i3 = this.c0;
                        canvas.drawRoundRect(rectF, i3, i3, this.f97g);
                    } else {
                        int i4 = this.f94d.bottom;
                        int i5 = this.J;
                        RectF rectF2 = new RectF(rect2.left, (i4 + i5) - this.c0, rect2.right, i4 + i5 + this.b0.getHeight() + this.c0);
                        int i6 = this.c0;
                        canvas.drawRoundRect(rectF2, i6, i6, this.f97g);
                    }
                }
                canvas.save();
                if (this.K) {
                    canvas.translate(0.0f, this.f94d.bottom + this.J);
                } else {
                    Rect rect4 = this.f94d;
                    canvas.translate(rect4.left + this.c0, rect4.bottom + this.J);
                }
                this.b0.draw(canvas);
                canvas.restore();
                return;
            }
            if (this.M) {
                this.f97g.setColor(this.L);
                this.f97g.setStyle(Paint.Style.FILL);
                if (this.K) {
                    Rect rect5 = new Rect();
                    TextPaint textPaint2 = this.f98h;
                    String str2 = this.F;
                    textPaint2.getTextBounds(str2, 0, str2.length(), rect5);
                    float width2 = ((canvas.getWidth() - rect5.width()) / 2) - this.c0;
                    int i7 = this.c0;
                    RectF rectF3 = new RectF(width2, ((this.f94d.top - this.J) - this.b0.getHeight()) - this.c0, rect5.width() + width2 + (i7 * 2), (this.f94d.top - this.J) + i7);
                    int i8 = this.c0;
                    canvas.drawRoundRect(rectF3, i8, i8, this.f97g);
                } else {
                    int height = (this.f94d.top - this.J) - this.b0.getHeight();
                    int i9 = this.c0;
                    Rect rect6 = this.f94d;
                    RectF rectF4 = new RectF(rect.left, height - i9, rect6.right, (rect6.top - this.J) + i9);
                    int i10 = this.c0;
                    canvas.drawRoundRect(rectF4, i10, i10, this.f97g);
                }
            }
            canvas.save();
            if (this.K) {
                canvas.translate(0.0f, (this.f94d.top - this.J) - this.b0.getHeight());
            } else {
                Rect rect7 = this.f94d;
                canvas.translate(rect7.left + this.c0, (rect7.top - this.J) - this.b0.getHeight());
            }
            this.b0.draw(canvas);
            canvas.restore();
        }
    }

    public final void f() {
        if (this.C) {
            if (this.Q == null) {
                this.f96f += this.f92b;
                int i2 = this.q;
                Bitmap bitmap = this.v;
                if (bitmap != null) {
                    i2 = bitmap.getWidth();
                }
                if (this.N) {
                    float f2 = this.f96f;
                    Rect rect = this.f94d;
                    float f3 = this.a0;
                    if (i2 + f2 > rect.right - f3 || f2 < rect.left + f3) {
                        this.f92b = -this.f92b;
                    }
                } else {
                    float f4 = this.f96f + i2;
                    Rect rect2 = this.f94d;
                    float f5 = this.a0;
                    if (f4 > rect2.right - f5) {
                        this.f96f = rect2.left + f5 + 0.5f;
                    }
                }
            } else {
                this.S += this.f92b;
                float f6 = this.S;
                Rect rect3 = this.f94d;
                float f7 = this.a0;
                if (f6 > rect3.right - f7) {
                    this.S = rect3.left + f7 + 0.5f;
                }
            }
        } else if (this.Q == null) {
            this.f95e += this.f92b;
            int i3 = this.q;
            Bitmap bitmap2 = this.v;
            if (bitmap2 != null) {
                i3 = bitmap2.getHeight();
            }
            if (this.N) {
                float f8 = this.f95e;
                Rect rect4 = this.f94d;
                float f9 = this.a0;
                if (i3 + f8 > rect4.bottom - f9 || f8 < rect4.top + f9) {
                    this.f92b = -this.f92b;
                }
            } else {
                float f10 = this.f95e + i3;
                Rect rect5 = this.f94d;
                float f11 = this.a0;
                if (f10 > rect5.bottom - f11) {
                    this.f95e = rect5.top + f11 + 0.5f;
                }
            }
        } else {
            this.R += this.f92b;
            float f12 = this.R;
            Rect rect6 = this.f94d;
            float f13 = this.a0;
            if (f12 > rect6.bottom - f13) {
                this.R = rect6.top + f13 + 0.5f;
            }
        }
        long j = this.f93c;
        Rect rect7 = this.f94d;
        postInvalidateDelayed(j, rect7.left, rect7.top, rect7.right, rect7.bottom);
    }

    public final void g() {
        if (this.P != null || this.O) {
            if (this.C) {
                this.Q = this.W;
            } else {
                this.Q = this.V;
            }
        } else if (this.u != null || this.t) {
            if (this.C) {
                this.v = this.U;
            } else {
                this.v = this.T;
            }
        }
        if (this.C) {
            this.F = this.E;
            this.n = this.o;
            this.f93c = (int) (((this.y * 1.0f) * this.f92b) / this.m);
        } else {
            this.F = this.D;
            this.n = this.m;
            this.f93c = (int) (((this.y * 1.0f) * this.f92b) / this.n);
        }
        if (!TextUtils.isEmpty(this.F)) {
            if (this.K) {
                this.b0 = new StaticLayout(this.F, this.f98h, a.a(getContext()).x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, true);
            } else {
                this.b0 = new StaticLayout(this.F, this.f98h, this.m - (this.c0 * 2), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, true);
            }
        }
        if (this.z != -1.0f) {
            int b2 = a.a(getContext()).y - a.b(getContext());
            int i2 = this.B;
            if (i2 == 0) {
                this.p = (int) ((b2 * this.z) - (this.n / 2));
            } else {
                this.p = i2 + ((int) (((b2 - i2) * this.z) - (this.n / 2)));
            }
        }
        b();
        postInvalidate();
    }

    public int getAnimTime() {
        return this.y;
    }

    public String getBarCodeTipText() {
        return this.E;
    }

    public int getBarcodeRectHeight() {
        return this.o;
    }

    public int getBorderColor() {
        return this.x;
    }

    public int getBorderSize() {
        return this.w;
    }

    public int getCornerColor() {
        return this.j;
    }

    public int getCornerLength() {
        return this.k;
    }

    public int getCornerSize() {
        return this.l;
    }

    public Drawable getCustomScanLineDrawable() {
        return this.u;
    }

    public float getHalfCornerSize() {
        return this.a0;
    }

    public boolean getIsBarcode() {
        return this.C;
    }

    public int getMaskColor() {
        return this.f99i;
    }

    public String getQRCodeTipText() {
        return this.D;
    }

    public int getRectHeight() {
        return this.n;
    }

    public int getRectWidth() {
        return this.m;
    }

    public Bitmap getScanLineBitmap() {
        return this.v;
    }

    public int getScanLineColor() {
        return this.r;
    }

    public int getScanLineMargin() {
        return this.s;
    }

    public int getScanLineSize() {
        return this.q;
    }

    public int getTipBackgroundColor() {
        return this.L;
    }

    public int getTipBackgroundRadius() {
        return this.c0;
    }

    public String getTipText() {
        return this.F;
    }

    public int getTipTextColor() {
        return this.H;
    }

    public int getTipTextMargin() {
        return this.J;
    }

    public int getTipTextSize() {
        return this.G;
    }

    public StaticLayout getTipTextSl() {
        return this.b0;
    }

    public int getToolbarHeight() {
        return this.B;
    }

    public int getTopOffset() {
        return this.p;
    }

    public float getVerticalBias() {
        return this.z;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f94d != null) {
            c(canvas);
            a(canvas);
            b(canvas);
            d(canvas);
            e(canvas);
            f();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        b();
    }

    public void setAnimTime(int i2) {
        this.y = i2;
        g();
    }

    public void setAutoZoom(boolean z) {
        this.f0 = z;
    }

    public void setBarCodeTipText(String str) {
        this.E = str;
        g();
    }

    public void setBarcodeRectHeight(int i2) {
        this.o = i2;
        g();
    }

    public void setBorderColor(int i2) {
        this.x = i2;
        g();
    }

    public void setBorderSize(int i2) {
        this.w = i2;
        g();
    }

    public void setCornerColor(int i2) {
        this.j = i2;
        g();
    }

    public void setCornerLength(int i2) {
        this.k = i2;
        g();
    }

    public void setCornerSize(int i2) {
        this.l = i2;
        g();
    }

    public void setCustomScanLineDrawable(Drawable drawable) {
        this.u = drawable;
        g();
    }

    public void setHalfCornerSize(float f2) {
        this.a0 = f2;
        g();
    }

    public void setIsBarcode(boolean z) {
        this.C = z;
        g();
    }

    public void setMaskColor(int i2) {
        this.f99i = i2;
        g();
    }

    public void setOnlyDecodeScanBoxArea(boolean z) {
        this.d0 = z;
        b();
    }

    public void setQRCodeTipText(String str) {
        this.D = str;
        g();
    }

    public void setRectHeight(int i2) {
        this.n = i2;
        g();
    }

    public void setRectWidth(int i2) {
        this.m = i2;
        g();
    }

    public void setScanLineBitmap(Bitmap bitmap) {
        this.v = bitmap;
        g();
    }

    public void setScanLineColor(int i2) {
        this.r = i2;
        g();
    }

    public void setScanLineMargin(int i2) {
        this.s = i2;
        g();
    }

    public void setScanLineReverse(boolean z) {
        this.N = z;
        g();
    }

    public void setScanLineSize(int i2) {
        this.q = i2;
        g();
    }

    public void setShowDefaultGridScanLineDrawable(boolean z) {
        this.O = z;
        g();
    }

    public void setShowDefaultScanLineDrawable(boolean z) {
        this.t = z;
        g();
    }

    public void setShowLocationPoint(boolean z) {
        this.e0 = z;
    }

    public void setShowTipBackground(boolean z) {
        this.M = z;
        g();
    }

    public void setShowTipTextAsSingleLine(boolean z) {
        this.K = z;
        g();
    }

    public void setTipBackgroundColor(int i2) {
        this.L = i2;
        g();
    }

    public void setTipBackgroundRadius(int i2) {
        this.c0 = i2;
        g();
    }

    public void setTipText(String str) {
        if (this.C) {
            this.E = str;
        } else {
            this.D = str;
        }
        g();
    }

    public void setTipTextBelowRect(boolean z) {
        this.I = z;
        g();
    }

    public void setTipTextColor(int i2) {
        this.H = i2;
        this.f98h.setColor(this.H);
        g();
    }

    public void setTipTextMargin(int i2) {
        this.J = i2;
        g();
    }

    public void setTipTextSize(int i2) {
        this.G = i2;
        this.f98h.setTextSize(this.G);
        g();
    }

    public void setTipTextSl(StaticLayout staticLayout) {
        this.b0 = staticLayout;
        g();
    }

    public void setToolbarHeight(int i2) {
        this.B = i2;
        g();
    }

    public void setTopOffset(int i2) {
        this.p = i2;
        g();
    }

    public void setVerticalBias(float f2) {
        this.z = f2;
        g();
    }

    public final void a(int i2, TypedArray typedArray) {
        if (i2 == R$styleable.QRCodeView_qrcv_topOffset) {
            this.p = typedArray.getDimensionPixelSize(i2, this.p);
        } else if (i2 == R$styleable.QRCodeView_qrcv_cornerSize) {
            this.l = typedArray.getDimensionPixelSize(i2, this.l);
        } else if (i2 == R$styleable.QRCodeView_qrcv_cornerLength) {
            this.k = typedArray.getDimensionPixelSize(i2, this.k);
        } else if (i2 == R$styleable.QRCodeView_qrcv_scanLineSize) {
            this.q = typedArray.getDimensionPixelSize(i2, this.q);
        } else if (i2 == R$styleable.QRCodeView_qrcv_rectWidth) {
            this.m = typedArray.getDimensionPixelSize(i2, this.m);
        } else if (i2 == R$styleable.QRCodeView_qrcv_maskColor) {
            this.f99i = typedArray.getColor(i2, this.f99i);
        } else if (i2 == R$styleable.QRCodeView_qrcv_cornerColor) {
            this.j = typedArray.getColor(i2, this.j);
        } else if (i2 == R$styleable.QRCodeView_qrcv_scanLineColor) {
            this.r = typedArray.getColor(i2, this.r);
        } else if (i2 == R$styleable.QRCodeView_qrcv_scanLineMargin) {
            this.s = typedArray.getDimensionPixelSize(i2, this.s);
        } else if (i2 == R$styleable.QRCodeView_qrcv_isShowDefaultScanLineDrawable) {
            this.t = typedArray.getBoolean(i2, this.t);
        } else if (i2 == R$styleable.QRCodeView_qrcv_customScanLineDrawable) {
            this.u = typedArray.getDrawable(i2);
        } else if (i2 == R$styleable.QRCodeView_qrcv_borderSize) {
            this.w = typedArray.getDimensionPixelSize(i2, this.w);
        } else if (i2 == R$styleable.QRCodeView_qrcv_borderColor) {
            this.x = typedArray.getColor(i2, this.x);
        } else if (i2 == R$styleable.QRCodeView_qrcv_animTime) {
            this.y = typedArray.getInteger(i2, this.y);
        } else if (i2 == R$styleable.QRCodeView_qrcv_verticalBias) {
            this.z = typedArray.getFloat(i2, this.z);
        } else if (i2 == R$styleable.QRCodeView_qrcv_cornerDisplayType) {
            this.A = typedArray.getInteger(i2, this.A);
        } else if (i2 == R$styleable.QRCodeView_qrcv_toolbarHeight) {
            this.B = typedArray.getDimensionPixelSize(i2, this.B);
        } else if (i2 == R$styleable.QRCodeView_qrcv_barcodeRectHeight) {
            this.o = typedArray.getDimensionPixelSize(i2, this.o);
        } else if (i2 == R$styleable.QRCodeView_qrcv_isBarcode) {
            this.C = typedArray.getBoolean(i2, this.C);
        } else if (i2 == R$styleable.QRCodeView_qrcv_barCodeTipText) {
            this.E = typedArray.getString(i2);
        } else if (i2 == R$styleable.QRCodeView_qrcv_qrCodeTipText) {
            this.D = typedArray.getString(i2);
        } else if (i2 == R$styleable.QRCodeView_qrcv_tipTextSize) {
            this.G = typedArray.getDimensionPixelSize(i2, this.G);
        } else if (i2 == R$styleable.QRCodeView_qrcv_tipTextColor) {
            this.H = typedArray.getColor(i2, this.H);
        } else if (i2 == R$styleable.QRCodeView_qrcv_isTipTextBelowRect) {
            this.I = typedArray.getBoolean(i2, this.I);
        } else if (i2 == R$styleable.QRCodeView_qrcv_tipTextMargin) {
            this.J = typedArray.getDimensionPixelSize(i2, this.J);
        } else if (i2 == R$styleable.QRCodeView_qrcv_isShowTipTextAsSingleLine) {
            this.K = typedArray.getBoolean(i2, this.K);
        } else if (i2 == R$styleable.QRCodeView_qrcv_isShowTipBackground) {
            this.M = typedArray.getBoolean(i2, this.M);
        } else if (i2 == R$styleable.QRCodeView_qrcv_tipBackgroundColor) {
            this.L = typedArray.getColor(i2, this.L);
        } else if (i2 == R$styleable.QRCodeView_qrcv_isScanLineReverse) {
            this.N = typedArray.getBoolean(i2, this.N);
        } else if (i2 == R$styleable.QRCodeView_qrcv_isShowDefaultGridScanLineDrawable) {
            this.O = typedArray.getBoolean(i2, this.O);
        } else if (i2 == R$styleable.QRCodeView_qrcv_customGridScanLineDrawable) {
            this.P = typedArray.getDrawable(i2);
        } else if (i2 == R$styleable.QRCodeView_qrcv_isOnlyDecodeScanBoxArea) {
            this.d0 = typedArray.getBoolean(i2, this.d0);
        } else if (i2 == R$styleable.QRCodeView_qrcv_isShowLocationPoint) {
            this.e0 = typedArray.getBoolean(i2, this.e0);
        } else if (i2 == R$styleable.QRCodeView_qrcv_isAutoZoom) {
            this.f0 = typedArray.getBoolean(i2, this.f0);
        }
    }

    public boolean c() {
        return this.f0;
    }

    public final void b() {
        int width = getWidth();
        int i2 = this.m;
        int i3 = (width - i2) / 2;
        int i4 = this.p;
        this.f94d = new Rect(i3, i4, i2 + i3, this.n + i4);
        if (this.C) {
            float f2 = this.f94d.left + this.a0 + 0.5f;
            this.f96f = f2;
            this.S = f2;
        } else {
            float f3 = this.f94d.top + this.a0 + 0.5f;
            this.f95e = f3;
            this.R = f3;
        }
        if (this.g0 != null && d()) {
            this.g0.a(new Rect(this.f94d));
        }
    }

    public boolean d() {
        return this.d0;
    }

    public boolean e() {
        return this.e0;
    }

    public final void a() {
        Drawable drawable = this.P;
        if (drawable != null) {
            this.V = ((BitmapDrawable) drawable).getBitmap();
        }
        if (this.V == null) {
            this.V = BitmapFactory.decodeResource(getResources(), R$mipmap.qrcode_default_grid_scan_line);
            this.V = a.b(this.V, this.r);
        }
        this.W = a.a(this.V, 90);
        this.W = a.a(this.W, 90);
        this.W = a.a(this.W, 90);
        Drawable drawable2 = this.u;
        if (drawable2 != null) {
            this.T = ((BitmapDrawable) drawable2).getBitmap();
        }
        if (this.T == null) {
            this.T = BitmapFactory.decodeResource(getResources(), R$mipmap.qrcode_default_scan_line);
            this.T = a.b(this.T, this.r);
        }
        this.U = a.a(this.T, 90);
        this.p += this.B;
        this.a0 = (this.l * 1.0f) / 2.0f;
        this.f98h.setTextSize(this.G);
        this.f98h.setColor(this.H);
        setIsBarcode(this.C);
    }

    public final void a(Canvas canvas) {
        if (this.w > 0) {
            this.f97g.setStyle(Paint.Style.STROKE);
            this.f97g.setColor(this.x);
            this.f97g.setStrokeWidth(this.w);
            canvas.drawRect(this.f94d, this.f97g);
        }
    }

    public Rect a(int i2) {
        if (!this.d0 || getVisibility() != 0) {
            return null;
        }
        Rect rect = new Rect(this.f94d);
        float measuredHeight = (i2 * 1.0f) / getMeasuredHeight();
        float exactCenterX = rect.exactCenterX() * measuredHeight;
        float exactCenterY = rect.exactCenterY() * measuredHeight;
        float width = (rect.width() / 2.0f) * measuredHeight;
        float height = (rect.height() / 2.0f) * measuredHeight;
        rect.left = (int) (exactCenterX - width);
        rect.right = (int) (exactCenterX + width);
        rect.top = (int) (exactCenterY - height);
        rect.bottom = (int) (exactCenterY + height);
        return rect;
    }
}
