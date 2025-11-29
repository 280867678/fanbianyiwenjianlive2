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

/* loaded from: classes.dex */
public class ScanBoxView extends View {
    private int A0;
    private int B0;
    private int C0;
    private int D0;
    private int J0;
    private String Q0;
    private String R0;
    private int T0;
    private int W0;
    private Drawable c1;
    private Bitmap d1;
    private float e1;
    private float f1;
    private Bitmap g1;
    private Bitmap h1;
    private Bitmap i1;
    private Bitmap j1;
    private float k1;
    private StaticLayout l1;
    private int m1;
    private int o0;
    private int p0;
    private Rect q0;
    private QRCodeView q1;
    private float r0;
    private float s0;
    private int x0;
    private int y0;
    private int z0;
    private Paint t0 = new Paint();
    private int v0 = Color.parseColor("#33FFFFFF");
    private int w0 = -1;
    private int E0 = -1;
    private int F0 = 0;
    private boolean G0 = false;
    private Drawable H0 = null;
    private Bitmap I0 = null;
    private int K0 = -1;
    private int L0 = 1000;
    private float M0 = -1.0f;
    private int N0 = 1;
    private int O0 = 0;
    private boolean P0 = false;
    private String S0 = null;
    private int U0 = -1;
    private boolean V0 = false;
    private boolean X0 = false;
    private int Y0 = Color.parseColor("#22000000");
    private boolean Z0 = false;
    private boolean a1 = false;
    private boolean b1 = false;
    private TextPaint u0 = new TextPaint();
    private boolean n1 = false;
    private boolean o1 = false;
    private boolean p1 = false;

    public ScanBoxView(Context context) {
        super(context);
        this.t0.setAntiAlias(true);
        this.x0 = a.a(context, 20.0f);
        this.y0 = a.a(context, 3.0f);
        this.D0 = a.a(context, 1.0f);
        this.C0 = a.a(context, 90.0f);
        this.z0 = a.a(context, 200.0f);
        this.B0 = a.a(context, 140.0f);
        this.J0 = a.a(context, 1.0f);
        this.o0 = a.a(context, 2.0f);
        this.T0 = a.b(context, 14.0f);
        this.W0 = a.a(context, 20.0f);
        this.u0.setAntiAlias(true);
        this.m1 = a.a(context, 4.0f);
    }

    private void b(Canvas canvas) {
        if (this.k1 > 0.0f) {
            this.t0.setStyle(Paint.Style.STROKE);
            this.t0.setColor(this.w0);
            this.t0.setStrokeWidth(this.y0);
            int i = this.N0;
            if (i == 1) {
                Rect rect = this.q0;
                int i2 = rect.left;
                float f = this.k1;
                int i3 = rect.top;
                canvas.drawLine(i2 - f, i3, (i2 - f) + this.x0, i3, this.t0);
                Rect rect2 = this.q0;
                int i4 = rect2.left;
                int i5 = rect2.top;
                float f2 = this.k1;
                canvas.drawLine(i4, i5 - f2, i4, (i5 - f2) + this.x0, this.t0);
                Rect rect3 = this.q0;
                int i6 = rect3.right;
                float f3 = this.k1;
                int i7 = rect3.top;
                canvas.drawLine(i6 + f3, i7, (i6 + f3) - this.x0, i7, this.t0);
                Rect rect4 = this.q0;
                int i8 = rect4.right;
                int i9 = rect4.top;
                float f4 = this.k1;
                canvas.drawLine(i8, i9 - f4, i8, (i9 - f4) + this.x0, this.t0);
                Rect rect5 = this.q0;
                int i10 = rect5.left;
                float f5 = this.k1;
                int i11 = rect5.bottom;
                canvas.drawLine(i10 - f5, i11, (i10 - f5) + this.x0, i11, this.t0);
                Rect rect6 = this.q0;
                int i12 = rect6.left;
                int i13 = rect6.bottom;
                float f6 = this.k1;
                canvas.drawLine(i12, i13 + f6, i12, (i13 + f6) - this.x0, this.t0);
                Rect rect7 = this.q0;
                int i14 = rect7.right;
                float f7 = this.k1;
                int i15 = rect7.bottom;
                canvas.drawLine(i14 + f7, i15, (i14 + f7) - this.x0, i15, this.t0);
                Rect rect8 = this.q0;
                int i16 = rect8.right;
                int i17 = rect8.bottom;
                float f8 = this.k1;
                canvas.drawLine(i16, i17 + f8, i16, (i17 + f8) - this.x0, this.t0);
            } else if (i == 2) {
                Rect rect9 = this.q0;
                int i18 = rect9.left;
                int i19 = rect9.top;
                float f9 = this.k1;
                canvas.drawLine(i18, i19 + f9, i18 + this.x0, i19 + f9, this.t0);
                Rect rect10 = this.q0;
                int i20 = rect10.left;
                float f10 = this.k1;
                int i21 = rect10.top;
                canvas.drawLine(i20 + f10, i21, i20 + f10, i21 + this.x0, this.t0);
                Rect rect11 = this.q0;
                int i22 = rect11.right;
                int i23 = rect11.top;
                float f11 = this.k1;
                canvas.drawLine(i22, i23 + f11, i22 - this.x0, i23 + f11, this.t0);
                Rect rect12 = this.q0;
                int i24 = rect12.right;
                float f12 = this.k1;
                int i25 = rect12.top;
                canvas.drawLine(i24 - f12, i25, i24 - f12, i25 + this.x0, this.t0);
                Rect rect13 = this.q0;
                int i26 = rect13.left;
                int i27 = rect13.bottom;
                float f13 = this.k1;
                canvas.drawLine(i26, i27 - f13, i26 + this.x0, i27 - f13, this.t0);
                Rect rect14 = this.q0;
                int i28 = rect14.left;
                float f14 = this.k1;
                int i29 = rect14.bottom;
                canvas.drawLine(i28 + f14, i29, i28 + f14, i29 - this.x0, this.t0);
                Rect rect15 = this.q0;
                int i30 = rect15.right;
                int i31 = rect15.bottom;
                float f15 = this.k1;
                canvas.drawLine(i30, i31 - f15, i30 - this.x0, i31 - f15, this.t0);
                Rect rect16 = this.q0;
                int i32 = rect16.right;
                float f16 = this.k1;
                int i33 = rect16.bottom;
                canvas.drawLine(i32 - f16, i33, i32 - f16, i33 - this.x0, this.t0);
            }
        }
    }

    private void c(Canvas canvas) {
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        if (this.v0 != 0) {
            this.t0.setStyle(Paint.Style.FILL);
            this.t0.setColor(this.v0);
            float f = width;
            canvas.drawRect(0.0f, 0.0f, f, this.q0.top, this.t0);
            Rect rect = this.q0;
            canvas.drawRect(0.0f, rect.top, rect.left, rect.bottom + 1, this.t0);
            Rect rect2 = this.q0;
            canvas.drawRect(rect2.right + 1, rect2.top, f, rect2.bottom + 1, this.t0);
            canvas.drawRect(0.0f, this.q0.bottom + 1, f, height, this.t0);
        }
    }

    private void d(Canvas canvas) {
        if (this.P0) {
            if (this.d1 != null) {
                Rect rect = this.q0;
                float f = this.k1;
                int i = this.F0;
                RectF rectF = new RectF(rect.left + f + 0.5f, rect.top + f + i, this.f1, (rect.bottom - f) - i);
                Rect rect2 = new Rect((int) (this.d1.getWidth() - rectF.width()), 0, this.d1.getWidth(), this.d1.getHeight());
                if (rect2.left < 0) {
                    rect2.left = 0;
                    rectF.left = rectF.right - rect2.width();
                }
                canvas.drawBitmap(this.d1, rect2, rectF, this.t0);
                return;
            }
            Bitmap bitmap = this.I0;
            if (bitmap != null) {
                float f2 = this.s0;
                canvas.drawBitmap(this.I0, (Rect) null, new RectF(f2, this.q0.top + this.k1 + this.F0, bitmap.getWidth() + f2, (this.q0.bottom - this.k1) - this.F0), this.t0);
                return;
            }
            this.t0.setStyle(Paint.Style.FILL);
            this.t0.setColor(this.E0);
            float f3 = this.s0;
            Rect rect3 = this.q0;
            float f4 = this.k1;
            int i2 = this.F0;
            canvas.drawRect(f3, rect3.top + f4 + i2, this.D0 + f3, (rect3.bottom - f4) - i2, this.t0);
        } else if (this.d1 != null) {
            Rect rect4 = this.q0;
            float f5 = this.k1;
            int i3 = this.F0;
            RectF rectF2 = new RectF(rect4.left + f5 + i3, rect4.top + f5 + 0.5f, (rect4.right - f5) - i3, this.e1);
            Rect rect5 = new Rect(0, (int) (this.d1.getHeight() - rectF2.height()), this.d1.getWidth(), this.d1.getHeight());
            if (rect5.top < 0) {
                rect5.top = 0;
                rectF2.top = rectF2.bottom - rect5.height();
            }
            canvas.drawBitmap(this.d1, rect5, rectF2, this.t0);
        } else {
            Bitmap bitmap2 = this.I0;
            if (bitmap2 != null) {
                Rect rect6 = this.q0;
                float f6 = this.k1;
                int i4 = this.F0;
                float f7 = rect6.left + f6 + i4;
                float f8 = this.r0;
                canvas.drawBitmap(this.I0, (Rect) null, new RectF(f7, f8, (rect6.right - f6) - i4, bitmap2.getHeight() + f8), this.t0);
                return;
            }
            this.t0.setStyle(Paint.Style.FILL);
            this.t0.setColor(this.E0);
            Rect rect7 = this.q0;
            float f9 = this.k1;
            int i5 = this.F0;
            float f10 = this.r0;
            canvas.drawRect(rect7.left + f9 + i5, f10, (rect7.right - f9) - i5, f10 + this.D0, this.t0);
        }
    }

    private void e(Canvas canvas) {
        Rect rect;
        Rect rect2;
        int i;
        if (!TextUtils.isEmpty(this.S0) && this.l1 != null) {
            if (this.V0) {
                if (this.Z0) {
                    this.t0.setColor(this.Y0);
                    this.t0.setStyle(Paint.Style.FILL);
                    if (this.X0) {
                        Rect rect3 = new Rect();
                        TextPaint textPaint = this.u0;
                        String str = this.S0;
                        textPaint.getTextBounds(str, 0, str.length(), rect3);
                        float width = ((canvas.getWidth() - rect3.width()) / 2) - this.m1;
                        RectF rectF = new RectF(width, (this.q0.bottom + this.W0) - i, rect3.width() + width + (this.m1 * 2), this.q0.bottom + this.W0 + this.l1.getHeight() + this.m1);
                        int i2 = this.m1;
                        canvas.drawRoundRect(rectF, i2, i2, this.t0);
                    } else {
                        int i3 = this.q0.bottom;
                        int i4 = this.W0;
                        RectF rectF2 = new RectF(rect2.left, (i3 + i4) - this.m1, rect2.right, i3 + i4 + this.l1.getHeight() + this.m1);
                        int i5 = this.m1;
                        canvas.drawRoundRect(rectF2, i5, i5, this.t0);
                    }
                }
                canvas.save();
                if (this.X0) {
                    canvas.translate(0.0f, this.q0.bottom + this.W0);
                } else {
                    Rect rect4 = this.q0;
                    canvas.translate(rect4.left + this.m1, rect4.bottom + this.W0);
                }
                this.l1.draw(canvas);
                canvas.restore();
                return;
            }
            if (this.Z0) {
                this.t0.setColor(this.Y0);
                this.t0.setStyle(Paint.Style.FILL);
                if (this.X0) {
                    Rect rect5 = new Rect();
                    TextPaint textPaint2 = this.u0;
                    String str2 = this.S0;
                    textPaint2.getTextBounds(str2, 0, str2.length(), rect5);
                    float width2 = ((canvas.getWidth() - rect5.width()) / 2) - this.m1;
                    int i6 = this.m1;
                    RectF rectF3 = new RectF(width2, ((this.q0.top - this.W0) - this.l1.getHeight()) - this.m1, rect5.width() + width2 + (i6 * 2), (this.q0.top - this.W0) + i6);
                    int i7 = this.m1;
                    canvas.drawRoundRect(rectF3, i7, i7, this.t0);
                } else {
                    int height = (this.q0.top - this.W0) - this.l1.getHeight();
                    int i8 = this.m1;
                    Rect rect6 = this.q0;
                    RectF rectF4 = new RectF(rect.left, height - i8, rect6.right, (rect6.top - this.W0) + i8);
                    int i9 = this.m1;
                    canvas.drawRoundRect(rectF4, i9, i9, this.t0);
                }
            }
            canvas.save();
            if (this.X0) {
                canvas.translate(0.0f, (this.q0.top - this.W0) - this.l1.getHeight());
            } else {
                Rect rect7 = this.q0;
                canvas.translate(rect7.left + this.m1, (rect7.top - this.W0) - this.l1.getHeight());
            }
            this.l1.draw(canvas);
            canvas.restore();
        }
    }

    private void j() {
        Drawable drawable = this.c1;
        if (drawable != null) {
            this.i1 = ((BitmapDrawable) drawable).getBitmap();
        }
        if (this.i1 == null) {
            this.i1 = BitmapFactory.decodeResource(getResources(), R.mipmap.qrcode_default_grid_scan_line);
            this.i1 = a.b(this.i1, this.E0);
        }
        this.j1 = a.a(this.i1, 90);
        this.j1 = a.a(this.j1, 90);
        this.j1 = a.a(this.j1, 90);
        Drawable drawable2 = this.H0;
        if (drawable2 != null) {
            this.g1 = ((BitmapDrawable) drawable2).getBitmap();
        }
        if (this.g1 == null) {
            this.g1 = BitmapFactory.decodeResource(getResources(), R.mipmap.qrcode_default_scan_line);
            this.g1 = a.b(this.g1, this.E0);
        }
        this.h1 = a.a(this.g1, 90);
        this.C0 += this.O0;
        this.k1 = (this.y0 * 1.0f) / 2.0f;
        this.u0.setTextSize(this.T0);
        this.u0.setColor(this.U0);
        setIsBarcode(this.P0);
    }

    private void k() {
        int width = getWidth();
        int i = this.z0;
        int i2 = (width - i) / 2;
        int i3 = this.C0;
        this.q0 = new Rect(i2, i3, i + i2, this.A0 + i3);
        if (this.P0) {
            float f = this.q0.left + this.k1 + 0.5f;
            this.s0 = f;
            this.f1 = f;
        } else {
            float f2 = this.q0.top + this.k1 + 0.5f;
            this.r0 = f2;
            this.e1 = f2;
        }
        if (this.q1 != null && b()) {
            this.q1.a(new Rect(this.q0));
        }
    }

    private void l() {
        if (this.P0) {
            if (this.d1 == null) {
                this.s0 += this.o0;
                int i = this.D0;
                Bitmap bitmap = this.I0;
                if (bitmap != null) {
                    i = bitmap.getWidth();
                }
                if (this.a1) {
                    float f = this.s0;
                    Rect rect = this.q0;
                    float f2 = this.k1;
                    if (i + f > rect.right - f2 || f < rect.left + f2) {
                        this.o0 = -this.o0;
                    }
                } else {
                    float f3 = this.s0 + i;
                    Rect rect2 = this.q0;
                    float f4 = this.k1;
                    if (f3 > rect2.right - f4) {
                        this.s0 = rect2.left + f4 + 0.5f;
                    }
                }
            } else {
                this.f1 += this.o0;
                float f5 = this.f1;
                Rect rect3 = this.q0;
                float f6 = this.k1;
                if (f5 > rect3.right - f6) {
                    this.f1 = rect3.left + f6 + 0.5f;
                }
            }
        } else if (this.d1 == null) {
            this.r0 += this.o0;
            int i2 = this.D0;
            Bitmap bitmap2 = this.I0;
            if (bitmap2 != null) {
                i2 = bitmap2.getHeight();
            }
            if (this.a1) {
                float f7 = this.r0;
                Rect rect4 = this.q0;
                float f8 = this.k1;
                if (i2 + f7 > rect4.bottom - f8 || f7 < rect4.top + f8) {
                    this.o0 = -this.o0;
                }
            } else {
                float f9 = this.r0 + i2;
                Rect rect5 = this.q0;
                float f10 = this.k1;
                if (f9 > rect5.bottom - f10) {
                    this.r0 = rect5.top + f10 + 0.5f;
                }
            }
        } else {
            this.e1 += this.o0;
            float f11 = this.e1;
            Rect rect6 = this.q0;
            float f12 = this.k1;
            if (f11 > rect6.bottom - f12) {
                this.e1 = rect6.top + f12 + 0.5f;
            }
        }
        long j = this.p0;
        Rect rect7 = this.q0;
        postInvalidateDelayed(j, rect7.left, rect7.top, rect7.right, rect7.bottom);
    }

    private void m() {
        if (this.c1 != null || this.b1) {
            if (this.P0) {
                this.d1 = this.j1;
            } else {
                this.d1 = this.i1;
            }
        } else if (this.H0 != null || this.G0) {
            if (this.P0) {
                this.I0 = this.h1;
            } else {
                this.I0 = this.g1;
            }
        }
        if (this.P0) {
            this.S0 = this.R0;
            this.A0 = this.B0;
            this.p0 = (int) (((this.L0 * 1.0f) * this.o0) / this.z0);
        } else {
            this.S0 = this.Q0;
            this.A0 = this.z0;
            this.p0 = (int) (((this.L0 * 1.0f) * this.o0) / this.A0);
        }
        if (!TextUtils.isEmpty(this.S0)) {
            if (this.X0) {
                this.l1 = new StaticLayout(this.S0, this.u0, a.a(getContext()).x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, true);
            } else {
                this.l1 = new StaticLayout(this.S0, this.u0, this.z0 - (this.m1 * 2), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, true);
            }
        }
        if (this.M0 != -1.0f) {
            int b2 = a.a(getContext()).y - a.b(getContext());
            int i = this.O0;
            if (i == 0) {
                this.C0 = (int) ((b2 * this.M0) - (this.A0 / 2));
            } else {
                this.C0 = i + ((int) (((b2 - i) * this.M0) - (this.A0 / 2)));
            }
        }
        k();
        postInvalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(QRCodeView qRCodeView, AttributeSet attributeSet) {
        this.q1 = qRCodeView;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.QRCodeView);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            a(obtainStyledAttributes.getIndex(i), obtainStyledAttributes);
        }
        obtainStyledAttributes.recycle();
        j();
    }

    public boolean f() {
        return this.o1;
    }

    public boolean g() {
        return this.Z0;
    }

    public int getAnimTime() {
        return this.L0;
    }

    public String getBarCodeTipText() {
        return this.R0;
    }

    public int getBarcodeRectHeight() {
        return this.B0;
    }

    public int getBorderColor() {
        return this.K0;
    }

    public int getBorderSize() {
        return this.J0;
    }

    public int getCornerColor() {
        return this.w0;
    }

    public int getCornerLength() {
        return this.x0;
    }

    public int getCornerSize() {
        return this.y0;
    }

    public Drawable getCustomScanLineDrawable() {
        return this.H0;
    }

    public float getHalfCornerSize() {
        return this.k1;
    }

    public boolean getIsBarcode() {
        return this.P0;
    }

    public int getMaskColor() {
        return this.v0;
    }

    public String getQRCodeTipText() {
        return this.Q0;
    }

    public int getRectHeight() {
        return this.A0;
    }

    public int getRectWidth() {
        return this.z0;
    }

    public Bitmap getScanLineBitmap() {
        return this.I0;
    }

    public int getScanLineColor() {
        return this.E0;
    }

    public int getScanLineMargin() {
        return this.F0;
    }

    public int getScanLineSize() {
        return this.D0;
    }

    public int getTipBackgroundColor() {
        return this.Y0;
    }

    public int getTipBackgroundRadius() {
        return this.m1;
    }

    public String getTipText() {
        return this.S0;
    }

    public int getTipTextColor() {
        return this.U0;
    }

    public int getTipTextMargin() {
        return this.W0;
    }

    public int getTipTextSize() {
        return this.T0;
    }

    public StaticLayout getTipTextSl() {
        return this.l1;
    }

    public int getToolbarHeight() {
        return this.O0;
    }

    public int getTopOffset() {
        return this.C0;
    }

    public float getVerticalBias() {
        return this.M0;
    }

    public boolean h() {
        return this.X0;
    }

    public boolean i() {
        return this.V0;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.q0 != null) {
            c(canvas);
            a(canvas);
            b(canvas);
            d(canvas);
            e(canvas);
            l();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        k();
    }

    public void setAnimTime(int i) {
        this.L0 = i;
        m();
    }

    public void setAutoZoom(boolean z) {
        this.p1 = z;
    }

    public void setBarCodeTipText(String str) {
        this.R0 = str;
        m();
    }

    public void setBarcodeRectHeight(int i) {
        this.B0 = i;
        m();
    }

    public void setBorderColor(int i) {
        this.K0 = i;
        m();
    }

    public void setBorderSize(int i) {
        this.J0 = i;
        m();
    }

    public void setCornerColor(int i) {
        this.w0 = i;
        m();
    }

    public void setCornerLength(int i) {
        this.x0 = i;
        m();
    }

    public void setCornerSize(int i) {
        this.y0 = i;
        m();
    }

    public void setCustomScanLineDrawable(Drawable drawable) {
        this.H0 = drawable;
        m();
    }

    public void setHalfCornerSize(float f) {
        this.k1 = f;
        m();
    }

    public void setIsBarcode(boolean z) {
        this.P0 = z;
        m();
    }

    public void setMaskColor(int i) {
        this.v0 = i;
        m();
    }

    public void setOnlyDecodeScanBoxArea(boolean z) {
        this.n1 = z;
        k();
    }

    public void setQRCodeTipText(String str) {
        this.Q0 = str;
        m();
    }

    public void setRectHeight(int i) {
        this.A0 = i;
        m();
    }

    public void setRectWidth(int i) {
        this.z0 = i;
        m();
    }

    public void setScanLineBitmap(Bitmap bitmap) {
        this.I0 = bitmap;
        m();
    }

    public void setScanLineColor(int i) {
        this.E0 = i;
        m();
    }

    public void setScanLineMargin(int i) {
        this.F0 = i;
        m();
    }

    public void setScanLineReverse(boolean z) {
        this.a1 = z;
        m();
    }

    public void setScanLineSize(int i) {
        this.D0 = i;
        m();
    }

    public void setShowDefaultGridScanLineDrawable(boolean z) {
        this.b1 = z;
        m();
    }

    public void setShowDefaultScanLineDrawable(boolean z) {
        this.G0 = z;
        m();
    }

    public void setShowLocationPoint(boolean z) {
        this.o1 = z;
    }

    public void setShowTipBackground(boolean z) {
        this.Z0 = z;
        m();
    }

    public void setShowTipTextAsSingleLine(boolean z) {
        this.X0 = z;
        m();
    }

    public void setTipBackgroundColor(int i) {
        this.Y0 = i;
        m();
    }

    public void setTipBackgroundRadius(int i) {
        this.m1 = i;
        m();
    }

    public void setTipText(String str) {
        if (this.P0) {
            this.R0 = str;
        } else {
            this.Q0 = str;
        }
        m();
    }

    public void setTipTextBelowRect(boolean z) {
        this.V0 = z;
        m();
    }

    public void setTipTextColor(int i) {
        this.U0 = i;
        this.u0.setColor(this.U0);
        m();
    }

    public void setTipTextMargin(int i) {
        this.W0 = i;
        m();
    }

    public void setTipTextSize(int i) {
        this.T0 = i;
        this.u0.setTextSize(this.T0);
        m();
    }

    public void setTipTextSl(StaticLayout staticLayout) {
        this.l1 = staticLayout;
        m();
    }

    public void setToolbarHeight(int i) {
        this.O0 = i;
        m();
    }

    public void setTopOffset(int i) {
        this.C0 = i;
        m();
    }

    public void setVerticalBias(float f) {
        this.M0 = f;
        m();
    }

    private void a(int i, TypedArray typedArray) {
        if (i == R.styleable.QRCodeView_qrcv_topOffset) {
            this.C0 = typedArray.getDimensionPixelSize(i, this.C0);
        } else if (i == R.styleable.QRCodeView_qrcv_cornerSize) {
            this.y0 = typedArray.getDimensionPixelSize(i, this.y0);
        } else if (i == R.styleable.QRCodeView_qrcv_cornerLength) {
            this.x0 = typedArray.getDimensionPixelSize(i, this.x0);
        } else if (i == R.styleable.QRCodeView_qrcv_scanLineSize) {
            this.D0 = typedArray.getDimensionPixelSize(i, this.D0);
        } else if (i == R.styleable.QRCodeView_qrcv_rectWidth) {
            this.z0 = typedArray.getDimensionPixelSize(i, this.z0);
        } else if (i == R.styleable.QRCodeView_qrcv_maskColor) {
            this.v0 = typedArray.getColor(i, this.v0);
        } else if (i == R.styleable.QRCodeView_qrcv_cornerColor) {
            this.w0 = typedArray.getColor(i, this.w0);
        } else if (i == R.styleable.QRCodeView_qrcv_scanLineColor) {
            this.E0 = typedArray.getColor(i, this.E0);
        } else if (i == R.styleable.QRCodeView_qrcv_scanLineMargin) {
            this.F0 = typedArray.getDimensionPixelSize(i, this.F0);
        } else if (i == R.styleable.QRCodeView_qrcv_isShowDefaultScanLineDrawable) {
            this.G0 = typedArray.getBoolean(i, this.G0);
        } else if (i == R.styleable.QRCodeView_qrcv_customScanLineDrawable) {
            this.H0 = typedArray.getDrawable(i);
        } else if (i == R.styleable.QRCodeView_qrcv_borderSize) {
            this.J0 = typedArray.getDimensionPixelSize(i, this.J0);
        } else if (i == R.styleable.QRCodeView_qrcv_borderColor) {
            this.K0 = typedArray.getColor(i, this.K0);
        } else if (i == R.styleable.QRCodeView_qrcv_animTime) {
            this.L0 = typedArray.getInteger(i, this.L0);
        } else if (i == R.styleable.QRCodeView_qrcv_verticalBias) {
            this.M0 = typedArray.getFloat(i, this.M0);
        } else if (i == R.styleable.QRCodeView_qrcv_cornerDisplayType) {
            this.N0 = typedArray.getInteger(i, this.N0);
        } else if (i == R.styleable.QRCodeView_qrcv_toolbarHeight) {
            this.O0 = typedArray.getDimensionPixelSize(i, this.O0);
        } else if (i == R.styleable.QRCodeView_qrcv_barcodeRectHeight) {
            this.B0 = typedArray.getDimensionPixelSize(i, this.B0);
        } else if (i == R.styleable.QRCodeView_qrcv_isBarcode) {
            this.P0 = typedArray.getBoolean(i, this.P0);
        } else if (i == R.styleable.QRCodeView_qrcv_barCodeTipText) {
            this.R0 = typedArray.getString(i);
        } else if (i == R.styleable.QRCodeView_qrcv_qrCodeTipText) {
            this.Q0 = typedArray.getString(i);
        } else if (i == R.styleable.QRCodeView_qrcv_tipTextSize) {
            this.T0 = typedArray.getDimensionPixelSize(i, this.T0);
        } else if (i == R.styleable.QRCodeView_qrcv_tipTextColor) {
            this.U0 = typedArray.getColor(i, this.U0);
        } else if (i == R.styleable.QRCodeView_qrcv_isTipTextBelowRect) {
            this.V0 = typedArray.getBoolean(i, this.V0);
        } else if (i == R.styleable.QRCodeView_qrcv_tipTextMargin) {
            this.W0 = typedArray.getDimensionPixelSize(i, this.W0);
        } else if (i == R.styleable.QRCodeView_qrcv_isShowTipTextAsSingleLine) {
            this.X0 = typedArray.getBoolean(i, this.X0);
        } else if (i == R.styleable.QRCodeView_qrcv_isShowTipBackground) {
            this.Z0 = typedArray.getBoolean(i, this.Z0);
        } else if (i == R.styleable.QRCodeView_qrcv_tipBackgroundColor) {
            this.Y0 = typedArray.getColor(i, this.Y0);
        } else if (i == R.styleable.QRCodeView_qrcv_isScanLineReverse) {
            this.a1 = typedArray.getBoolean(i, this.a1);
        } else if (i == R.styleable.QRCodeView_qrcv_isShowDefaultGridScanLineDrawable) {
            this.b1 = typedArray.getBoolean(i, this.b1);
        } else if (i == R.styleable.QRCodeView_qrcv_customGridScanLineDrawable) {
            this.c1 = typedArray.getDrawable(i);
        } else if (i == R.styleable.QRCodeView_qrcv_isOnlyDecodeScanBoxArea) {
            this.n1 = typedArray.getBoolean(i, this.n1);
        } else if (i == R.styleable.QRCodeView_qrcv_isShowLocationPoint) {
            this.o1 = typedArray.getBoolean(i, this.o1);
        } else if (i == R.styleable.QRCodeView_qrcv_isAutoZoom) {
            this.p1 = typedArray.getBoolean(i, this.p1);
        }
    }

    public boolean c() {
        return this.a1;
    }

    public boolean b() {
        return this.n1;
    }

    public boolean d() {
        return this.b1;
    }

    public boolean e() {
        return this.G0;
    }

    private void a(Canvas canvas) {
        if (this.J0 > 0) {
            this.t0.setStyle(Paint.Style.STROKE);
            this.t0.setColor(this.K0);
            this.t0.setStrokeWidth(this.J0);
            canvas.drawRect(this.q0, this.t0);
        }
    }

    public Rect a(int i) {
        if (!this.n1 || getVisibility() != 0) {
            return null;
        }
        Rect rect = new Rect(this.q0);
        float measuredHeight = (i * 1.0f) / getMeasuredHeight();
        float exactCenterX = rect.exactCenterX();
        float exactCenterY = rect.exactCenterY();
        float width = (rect.width() / 2.0f) * measuredHeight;
        float height = (rect.height() / 2.0f) * measuredHeight;
        rect.left = (int) (exactCenterX - width);
        rect.right = (int) (exactCenterX + width);
        rect.top = (int) (exactCenterY - height);
        rect.bottom = (int) (exactCenterY + height);
        return rect;
    }

    public boolean a() {
        return this.p1;
    }
}
