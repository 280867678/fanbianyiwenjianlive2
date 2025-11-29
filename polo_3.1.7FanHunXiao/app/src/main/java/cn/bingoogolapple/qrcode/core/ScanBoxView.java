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
import p062d.p063a.p064a.p065a.BGAQRCodeUtil;

/* loaded from: classes.dex */
public class ScanBoxView extends View {

    /* renamed from: D */
    public String f163D;

    /* renamed from: E */
    public String f164E;

    /* renamed from: G */
    public int f166G;

    /* renamed from: J */
    public int f169J;

    /* renamed from: P */
    public Drawable f175P;

    /* renamed from: Q */
    public Bitmap f176Q;

    /* renamed from: R */
    public float f177R;

    /* renamed from: S */
    public float f178S;

    /* renamed from: T */
    public Bitmap f179T;

    /* renamed from: U */
    public Bitmap f180U;

    /* renamed from: V */
    public Bitmap f181V;

    /* renamed from: W */
    public Bitmap f182W;

    /* renamed from: a0 */
    public float f183a0;

    /* renamed from: b */
    public int f184b;

    /* renamed from: b0 */
    public StaticLayout f185b0;

    /* renamed from: c */
    public int f186c;

    /* renamed from: c0 */
    public int f187c0;

    /* renamed from: d */
    public Rect f188d;

    /* renamed from: e */
    public float f190e;

    /* renamed from: f */
    public float f192f;

    /* renamed from: g0 */
    public QRCodeView f195g0;

    /* renamed from: k */
    public int f199k;

    /* renamed from: l */
    public int f200l;

    /* renamed from: m */
    public int f201m;

    /* renamed from: n */
    public int f202n;

    /* renamed from: o */
    public int f203o;

    /* renamed from: p */
    public int f204p;

    /* renamed from: q */
    public int f205q;

    /* renamed from: w */
    public int f211w;

    /* renamed from: g */
    public Paint f194g = new Paint();

    /* renamed from: i */
    public int f197i = Color.parseColor("#33FFFFFF");

    /* renamed from: j */
    public int f198j = -1;

    /* renamed from: r */
    public int f206r = -1;

    /* renamed from: s */
    public int f207s = 0;

    /* renamed from: t */
    public boolean f208t = false;

    /* renamed from: u */
    public Drawable f209u = null;

    /* renamed from: v */
    public Bitmap f210v = null;

    /* renamed from: x */
    public int f212x = -1;

    /* renamed from: y */
    public int f213y = 1000;

    /* renamed from: z */
    public float f214z = -1.0f;

    /* renamed from: A */
    public int f160A = 1;

    /* renamed from: B */
    public int f161B = 0;

    /* renamed from: C */
    public boolean f162C = false;

    /* renamed from: F */
    public String f165F = null;

    /* renamed from: H */
    public int f167H = -1;

    /* renamed from: I */
    public boolean f168I = false;

    /* renamed from: K */
    public boolean f170K = false;

    /* renamed from: L */
    public int f171L = Color.parseColor("#22000000");

    /* renamed from: M */
    public boolean f172M = false;

    /* renamed from: N */
    public boolean f173N = false;

    /* renamed from: O */
    public boolean f174O = false;

    /* renamed from: h */
    public TextPaint f196h = new TextPaint();

    /* renamed from: d0 */
    public boolean f189d0 = false;

    /* renamed from: e0 */
    public boolean f191e0 = false;

    /* renamed from: f0 */
    public boolean f193f0 = false;

    public ScanBoxView(Context context) {
        super(context);
        this.f194g.setAntiAlias(true);
        this.f199k = BGAQRCodeUtil.m11049a(context, 20.0f);
        this.f200l = BGAQRCodeUtil.m11049a(context, 3.0f);
        this.f205q = BGAQRCodeUtil.m11049a(context, 1.0f);
        this.f204p = BGAQRCodeUtil.m11049a(context, 90.0f);
        this.f201m = BGAQRCodeUtil.m11049a(context, 200.0f);
        this.f203o = BGAQRCodeUtil.m11049a(context, 140.0f);
        this.f211w = BGAQRCodeUtil.m11049a(context, 1.0f);
        this.f184b = BGAQRCodeUtil.m11049a(context, 2.0f);
        this.f166G = BGAQRCodeUtil.m11042b(context, 14.0f);
        this.f169J = BGAQRCodeUtil.m11049a(context, 20.0f);
        this.f196h.setAntiAlias(true);
        this.f187c0 = BGAQRCodeUtil.m11049a(context, 4.0f);
    }

    /* renamed from: a */
    public void m21467a(QRCodeView qRCodeView, AttributeSet attributeSet) {
        this.f195g0 = qRCodeView;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.QRCodeView);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            m21469a(obtainStyledAttributes.getIndex(i), obtainStyledAttributes);
        }
        obtainStyledAttributes.recycle();
        m21471a();
    }

    /* renamed from: b */
    public final void m21465b(Canvas canvas) {
        if (this.f183a0 > 0.0f) {
            this.f194g.setStyle(Paint.Style.STROKE);
            this.f194g.setColor(this.f198j);
            this.f194g.setStrokeWidth(this.f200l);
            int i = this.f160A;
            if (i == 1) {
                Rect rect = this.f188d;
                int i2 = rect.left;
                float f = this.f183a0;
                int i3 = rect.top;
                canvas.drawLine(i2 - f, i3, (i2 - f) + this.f199k, i3, this.f194g);
                Rect rect2 = this.f188d;
                int i4 = rect2.left;
                int i5 = rect2.top;
                float f2 = this.f183a0;
                canvas.drawLine(i4, i5 - f2, i4, (i5 - f2) + this.f199k, this.f194g);
                Rect rect3 = this.f188d;
                int i6 = rect3.right;
                float f3 = this.f183a0;
                int i7 = rect3.top;
                canvas.drawLine(i6 + f3, i7, (i6 + f3) - this.f199k, i7, this.f194g);
                Rect rect4 = this.f188d;
                int i8 = rect4.right;
                int i9 = rect4.top;
                float f4 = this.f183a0;
                canvas.drawLine(i8, i9 - f4, i8, (i9 - f4) + this.f199k, this.f194g);
                Rect rect5 = this.f188d;
                int i10 = rect5.left;
                float f5 = this.f183a0;
                int i11 = rect5.bottom;
                canvas.drawLine(i10 - f5, i11, (i10 - f5) + this.f199k, i11, this.f194g);
                Rect rect6 = this.f188d;
                int i12 = rect6.left;
                int i13 = rect6.bottom;
                float f6 = this.f183a0;
                canvas.drawLine(i12, i13 + f6, i12, (i13 + f6) - this.f199k, this.f194g);
                Rect rect7 = this.f188d;
                int i14 = rect7.right;
                float f7 = this.f183a0;
                int i15 = rect7.bottom;
                canvas.drawLine(i14 + f7, i15, (i14 + f7) - this.f199k, i15, this.f194g);
                Rect rect8 = this.f188d;
                int i16 = rect8.right;
                int i17 = rect8.bottom;
                float f8 = this.f183a0;
                canvas.drawLine(i16, i17 + f8, i16, (i17 + f8) - this.f199k, this.f194g);
            } else if (i == 2) {
                Rect rect9 = this.f188d;
                int i18 = rect9.left;
                int i19 = rect9.top;
                float f9 = this.f183a0;
                canvas.drawLine(i18, i19 + f9, i18 + this.f199k, i19 + f9, this.f194g);
                Rect rect10 = this.f188d;
                int i20 = rect10.left;
                float f10 = this.f183a0;
                int i21 = rect10.top;
                canvas.drawLine(i20 + f10, i21, i20 + f10, i21 + this.f199k, this.f194g);
                Rect rect11 = this.f188d;
                int i22 = rect11.right;
                int i23 = rect11.top;
                float f11 = this.f183a0;
                canvas.drawLine(i22, i23 + f11, i22 - this.f199k, i23 + f11, this.f194g);
                Rect rect12 = this.f188d;
                int i24 = rect12.right;
                float f12 = this.f183a0;
                int i25 = rect12.top;
                canvas.drawLine(i24 - f12, i25, i24 - f12, i25 + this.f199k, this.f194g);
                Rect rect13 = this.f188d;
                int i26 = rect13.left;
                int i27 = rect13.bottom;
                float f13 = this.f183a0;
                canvas.drawLine(i26, i27 - f13, i26 + this.f199k, i27 - f13, this.f194g);
                Rect rect14 = this.f188d;
                int i28 = rect14.left;
                float f14 = this.f183a0;
                int i29 = rect14.bottom;
                canvas.drawLine(i28 + f14, i29, i28 + f14, i29 - this.f199k, this.f194g);
                Rect rect15 = this.f188d;
                int i30 = rect15.right;
                int i31 = rect15.bottom;
                float f15 = this.f183a0;
                canvas.drawLine(i30, i31 - f15, i30 - this.f199k, i31 - f15, this.f194g);
                Rect rect16 = this.f188d;
                int i32 = rect16.right;
                float f16 = this.f183a0;
                int i33 = rect16.bottom;
                canvas.drawLine(i32 - f16, i33, i32 - f16, i33 - this.f199k, this.f194g);
            }
        }
    }

    /* renamed from: c */
    public final void m21463c(Canvas canvas) {
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        if (this.f197i != 0) {
            this.f194g.setStyle(Paint.Style.FILL);
            this.f194g.setColor(this.f197i);
            float f = width;
            canvas.drawRect(0.0f, 0.0f, f, this.f188d.top, this.f194g);
            Rect rect = this.f188d;
            canvas.drawRect(0.0f, rect.top, rect.left, rect.bottom + 1, this.f194g);
            Rect rect2 = this.f188d;
            canvas.drawRect(rect2.right + 1, rect2.top, f, rect2.bottom + 1, this.f194g);
            canvas.drawRect(0.0f, this.f188d.bottom + 1, f, height, this.f194g);
        }
    }

    /* renamed from: d */
    public final void m21461d(Canvas canvas) {
        if (this.f162C) {
            if (this.f176Q != null) {
                Rect rect = this.f188d;
                float f = this.f183a0;
                int i = this.f207s;
                RectF rectF = new RectF(rect.left + f + 0.5f, rect.top + f + i, this.f178S, (rect.bottom - f) - i);
                Rect rect2 = new Rect((int) (this.f176Q.getWidth() - rectF.width()), 0, this.f176Q.getWidth(), this.f176Q.getHeight());
                if (rect2.left < 0) {
                    rect2.left = 0;
                    rectF.left = rectF.right - rect2.width();
                }
                canvas.drawBitmap(this.f176Q, rect2, rectF, this.f194g);
                return;
            }
            Bitmap bitmap = this.f210v;
            if (bitmap != null) {
                float f2 = this.f192f;
                canvas.drawBitmap(this.f210v, (Rect) null, new RectF(f2, this.f188d.top + this.f183a0 + this.f207s, bitmap.getWidth() + f2, (this.f188d.bottom - this.f183a0) - this.f207s), this.f194g);
                return;
            }
            this.f194g.setStyle(Paint.Style.FILL);
            this.f194g.setColor(this.f206r);
            float f3 = this.f192f;
            Rect rect3 = this.f188d;
            float f4 = this.f183a0;
            int i2 = this.f207s;
            canvas.drawRect(f3, rect3.top + f4 + i2, this.f205q + f3, (rect3.bottom - f4) - i2, this.f194g);
        } else if (this.f176Q != null) {
            Rect rect4 = this.f188d;
            float f5 = this.f183a0;
            int i3 = this.f207s;
            RectF rectF2 = new RectF(rect4.left + f5 + i3, rect4.top + f5 + 0.5f, (rect4.right - f5) - i3, this.f177R);
            Rect rect5 = new Rect(0, (int) (this.f176Q.getHeight() - rectF2.height()), this.f176Q.getWidth(), this.f176Q.getHeight());
            if (rect5.top < 0) {
                rect5.top = 0;
                rectF2.top = rectF2.bottom - rect5.height();
            }
            canvas.drawBitmap(this.f176Q, rect5, rectF2, this.f194g);
        } else {
            Bitmap bitmap2 = this.f210v;
            if (bitmap2 != null) {
                Rect rect6 = this.f188d;
                float f6 = this.f183a0;
                int i4 = this.f207s;
                float f7 = rect6.left + f6 + i4;
                float f8 = this.f190e;
                canvas.drawBitmap(this.f210v, (Rect) null, new RectF(f7, f8, (rect6.right - f6) - i4, bitmap2.getHeight() + f8), this.f194g);
                return;
            }
            this.f194g.setStyle(Paint.Style.FILL);
            this.f194g.setColor(this.f206r);
            Rect rect7 = this.f188d;
            float f9 = this.f183a0;
            int i5 = this.f207s;
            float f10 = this.f190e;
            canvas.drawRect(rect7.left + f9 + i5, f10, (rect7.right - f9) - i5, f10 + this.f205q, this.f194g);
        }
    }

    /* renamed from: e */
    public final void m21459e(Canvas canvas) {
        Rect rect;
        Rect rect2;
        int i;
        if (!TextUtils.isEmpty(this.f165F) && this.f185b0 != null) {
            if (this.f168I) {
                if (this.f172M) {
                    this.f194g.setColor(this.f171L);
                    this.f194g.setStyle(Paint.Style.FILL);
                    if (this.f170K) {
                        Rect rect3 = new Rect();
                        TextPaint textPaint = this.f196h;
                        String str = this.f165F;
                        textPaint.getTextBounds(str, 0, str.length(), rect3);
                        float width = ((canvas.getWidth() - rect3.width()) / 2) - this.f187c0;
                        RectF rectF = new RectF(width, (this.f188d.bottom + this.f169J) - i, rect3.width() + width + (this.f187c0 * 2), this.f188d.bottom + this.f169J + this.f185b0.getHeight() + this.f187c0);
                        int i2 = this.f187c0;
                        canvas.drawRoundRect(rectF, i2, i2, this.f194g);
                    } else {
                        int i3 = this.f188d.bottom;
                        int i4 = this.f169J;
                        RectF rectF2 = new RectF(rect2.left, (i3 + i4) - this.f187c0, rect2.right, i3 + i4 + this.f185b0.getHeight() + this.f187c0);
                        int i5 = this.f187c0;
                        canvas.drawRoundRect(rectF2, i5, i5, this.f194g);
                    }
                }
                canvas.save();
                if (this.f170K) {
                    canvas.translate(0.0f, this.f188d.bottom + this.f169J);
                } else {
                    Rect rect4 = this.f188d;
                    canvas.translate(rect4.left + this.f187c0, rect4.bottom + this.f169J);
                }
                this.f185b0.draw(canvas);
                canvas.restore();
                return;
            }
            if (this.f172M) {
                this.f194g.setColor(this.f171L);
                this.f194g.setStyle(Paint.Style.FILL);
                if (this.f170K) {
                    Rect rect5 = new Rect();
                    TextPaint textPaint2 = this.f196h;
                    String str2 = this.f165F;
                    textPaint2.getTextBounds(str2, 0, str2.length(), rect5);
                    float width2 = ((canvas.getWidth() - rect5.width()) / 2) - this.f187c0;
                    int i6 = this.f187c0;
                    RectF rectF3 = new RectF(width2, ((this.f188d.top - this.f169J) - this.f185b0.getHeight()) - this.f187c0, rect5.width() + width2 + (i6 * 2), (this.f188d.top - this.f169J) + i6);
                    int i7 = this.f187c0;
                    canvas.drawRoundRect(rectF3, i7, i7, this.f194g);
                } else {
                    int height = (this.f188d.top - this.f169J) - this.f185b0.getHeight();
                    int i8 = this.f187c0;
                    Rect rect6 = this.f188d;
                    RectF rectF4 = new RectF(rect.left, height - i8, rect6.right, (rect6.top - this.f169J) + i8);
                    int i9 = this.f187c0;
                    canvas.drawRoundRect(rectF4, i9, i9, this.f194g);
                }
            }
            canvas.save();
            if (this.f170K) {
                canvas.translate(0.0f, (this.f188d.top - this.f169J) - this.f185b0.getHeight());
            } else {
                Rect rect7 = this.f188d;
                canvas.translate(rect7.left + this.f187c0, (rect7.top - this.f169J) - this.f185b0.getHeight());
            }
            this.f185b0.draw(canvas);
            canvas.restore();
        }
    }

    /* renamed from: f */
    public final void m21458f() {
        if (this.f162C) {
            if (this.f176Q == null) {
                this.f192f += this.f184b;
                int i = this.f205q;
                Bitmap bitmap = this.f210v;
                if (bitmap != null) {
                    i = bitmap.getWidth();
                }
                if (this.f173N) {
                    float f = this.f192f;
                    Rect rect = this.f188d;
                    float f2 = this.f183a0;
                    if (i + f > rect.right - f2 || f < rect.left + f2) {
                        this.f184b = -this.f184b;
                    }
                } else {
                    float f3 = this.f192f + i;
                    Rect rect2 = this.f188d;
                    float f4 = this.f183a0;
                    if (f3 > rect2.right - f4) {
                        this.f192f = rect2.left + f4 + 0.5f;
                    }
                }
            } else {
                this.f178S += this.f184b;
                float f5 = this.f178S;
                Rect rect3 = this.f188d;
                float f6 = this.f183a0;
                if (f5 > rect3.right - f6) {
                    this.f178S = rect3.left + f6 + 0.5f;
                }
            }
        } else if (this.f176Q == null) {
            this.f190e += this.f184b;
            int i2 = this.f205q;
            Bitmap bitmap2 = this.f210v;
            if (bitmap2 != null) {
                i2 = bitmap2.getHeight();
            }
            if (this.f173N) {
                float f7 = this.f190e;
                Rect rect4 = this.f188d;
                float f8 = this.f183a0;
                if (i2 + f7 > rect4.bottom - f8 || f7 < rect4.top + f8) {
                    this.f184b = -this.f184b;
                }
            } else {
                float f9 = this.f190e + i2;
                Rect rect5 = this.f188d;
                float f10 = this.f183a0;
                if (f9 > rect5.bottom - f10) {
                    this.f190e = rect5.top + f10 + 0.5f;
                }
            }
        } else {
            this.f177R += this.f184b;
            float f11 = this.f177R;
            Rect rect6 = this.f188d;
            float f12 = this.f183a0;
            if (f11 > rect6.bottom - f12) {
                this.f177R = rect6.top + f12 + 0.5f;
            }
        }
        long j = this.f186c;
        Rect rect7 = this.f188d;
        postInvalidateDelayed(j, rect7.left, rect7.top, rect7.right, rect7.bottom);
    }

    /* renamed from: g */
    public final void m21457g() {
        if (this.f175P != null || this.f174O) {
            if (this.f162C) {
                this.f176Q = this.f182W;
            } else {
                this.f176Q = this.f181V;
            }
        } else if (this.f209u != null || this.f208t) {
            if (this.f162C) {
                this.f210v = this.f180U;
            } else {
                this.f210v = this.f179T;
            }
        }
        if (this.f162C) {
            this.f165F = this.f164E;
            this.f202n = this.f203o;
            this.f186c = (int) (((this.f213y * 1.0f) * this.f184b) / this.f201m);
        } else {
            this.f165F = this.f163D;
            this.f202n = this.f201m;
            this.f186c = (int) (((this.f213y * 1.0f) * this.f184b) / this.f202n);
        }
        if (!TextUtils.isEmpty(this.f165F)) {
            if (this.f170K) {
                this.f185b0 = new StaticLayout(this.f165F, this.f196h, BGAQRCodeUtil.m11050a(getContext()).x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, true);
            } else {
                this.f185b0 = new StaticLayout(this.f165F, this.f196h, this.f201m - (this.f187c0 * 2), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, true);
            }
        }
        if (this.f214z != -1.0f) {
            int b = BGAQRCodeUtil.m11050a(getContext()).y - BGAQRCodeUtil.m11043b(getContext());
            int i = this.f161B;
            if (i == 0) {
                this.f204p = (int) ((b * this.f214z) - (this.f202n / 2));
            } else {
                this.f204p = i + ((int) (((b - i) * this.f214z) - (this.f202n / 2)));
            }
        }
        m21466b();
        postInvalidate();
    }

    public int getAnimTime() {
        return this.f213y;
    }

    public String getBarCodeTipText() {
        return this.f164E;
    }

    public int getBarcodeRectHeight() {
        return this.f203o;
    }

    public int getBorderColor() {
        return this.f212x;
    }

    public int getBorderSize() {
        return this.f211w;
    }

    public int getCornerColor() {
        return this.f198j;
    }

    public int getCornerLength() {
        return this.f199k;
    }

    public int getCornerSize() {
        return this.f200l;
    }

    public Drawable getCustomScanLineDrawable() {
        return this.f209u;
    }

    public float getHalfCornerSize() {
        return this.f183a0;
    }

    public boolean getIsBarcode() {
        return this.f162C;
    }

    public int getMaskColor() {
        return this.f197i;
    }

    public String getQRCodeTipText() {
        return this.f163D;
    }

    public int getRectHeight() {
        return this.f202n;
    }

    public int getRectWidth() {
        return this.f201m;
    }

    public Bitmap getScanLineBitmap() {
        return this.f210v;
    }

    public int getScanLineColor() {
        return this.f206r;
    }

    public int getScanLineMargin() {
        return this.f207s;
    }

    public int getScanLineSize() {
        return this.f205q;
    }

    public int getTipBackgroundColor() {
        return this.f171L;
    }

    public int getTipBackgroundRadius() {
        return this.f187c0;
    }

    public String getTipText() {
        return this.f165F;
    }

    public int getTipTextColor() {
        return this.f167H;
    }

    public int getTipTextMargin() {
        return this.f169J;
    }

    public int getTipTextSize() {
        return this.f166G;
    }

    public StaticLayout getTipTextSl() {
        return this.f185b0;
    }

    public int getToolbarHeight() {
        return this.f161B;
    }

    public int getTopOffset() {
        return this.f204p;
    }

    public float getVerticalBias() {
        return this.f214z;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f188d != null) {
            m21463c(canvas);
            m21468a(canvas);
            m21465b(canvas);
            m21461d(canvas);
            m21459e(canvas);
            m21458f();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m21466b();
    }

    public void setAnimTime(int i) {
        this.f213y = i;
        m21457g();
    }

    public void setAutoZoom(boolean z) {
        this.f193f0 = z;
    }

    public void setBarCodeTipText(String str) {
        this.f164E = str;
        m21457g();
    }

    public void setBarcodeRectHeight(int i) {
        this.f203o = i;
        m21457g();
    }

    public void setBorderColor(int i) {
        this.f212x = i;
        m21457g();
    }

    public void setBorderSize(int i) {
        this.f211w = i;
        m21457g();
    }

    public void setCornerColor(int i) {
        this.f198j = i;
        m21457g();
    }

    public void setCornerLength(int i) {
        this.f199k = i;
        m21457g();
    }

    public void setCornerSize(int i) {
        this.f200l = i;
        m21457g();
    }

    public void setCustomScanLineDrawable(Drawable drawable) {
        this.f209u = drawable;
        m21457g();
    }

    public void setHalfCornerSize(float f) {
        this.f183a0 = f;
        m21457g();
    }

    public void setIsBarcode(boolean z) {
        this.f162C = z;
        m21457g();
    }

    public void setMaskColor(int i) {
        this.f197i = i;
        m21457g();
    }

    public void setOnlyDecodeScanBoxArea(boolean z) {
        this.f189d0 = z;
        m21466b();
    }

    public void setQRCodeTipText(String str) {
        this.f163D = str;
        m21457g();
    }

    public void setRectHeight(int i) {
        this.f202n = i;
        m21457g();
    }

    public void setRectWidth(int i) {
        this.f201m = i;
        m21457g();
    }

    public void setScanLineBitmap(Bitmap bitmap) {
        this.f210v = bitmap;
        m21457g();
    }

    public void setScanLineColor(int i) {
        this.f206r = i;
        m21457g();
    }

    public void setScanLineMargin(int i) {
        this.f207s = i;
        m21457g();
    }

    public void setScanLineReverse(boolean z) {
        this.f173N = z;
        m21457g();
    }

    public void setScanLineSize(int i) {
        this.f205q = i;
        m21457g();
    }

    public void setShowDefaultGridScanLineDrawable(boolean z) {
        this.f174O = z;
        m21457g();
    }

    public void setShowDefaultScanLineDrawable(boolean z) {
        this.f208t = z;
        m21457g();
    }

    public void setShowLocationPoint(boolean z) {
        this.f191e0 = z;
    }

    public void setShowTipBackground(boolean z) {
        this.f172M = z;
        m21457g();
    }

    public void setShowTipTextAsSingleLine(boolean z) {
        this.f170K = z;
        m21457g();
    }

    public void setTipBackgroundColor(int i) {
        this.f171L = i;
        m21457g();
    }

    public void setTipBackgroundRadius(int i) {
        this.f187c0 = i;
        m21457g();
    }

    public void setTipText(String str) {
        if (this.f162C) {
            this.f164E = str;
        } else {
            this.f163D = str;
        }
        m21457g();
    }

    public void setTipTextBelowRect(boolean z) {
        this.f168I = z;
        m21457g();
    }

    public void setTipTextColor(int i) {
        this.f167H = i;
        this.f196h.setColor(this.f167H);
        m21457g();
    }

    public void setTipTextMargin(int i) {
        this.f169J = i;
        m21457g();
    }

    public void setTipTextSize(int i) {
        this.f166G = i;
        this.f196h.setTextSize(this.f166G);
        m21457g();
    }

    public void setTipTextSl(StaticLayout staticLayout) {
        this.f185b0 = staticLayout;
        m21457g();
    }

    public void setToolbarHeight(int i) {
        this.f161B = i;
        m21457g();
    }

    public void setTopOffset(int i) {
        this.f204p = i;
        m21457g();
    }

    public void setVerticalBias(float f) {
        this.f214z = f;
        m21457g();
    }

    /* renamed from: a */
    public final void m21469a(int i, TypedArray typedArray) {
        if (i == R$styleable.QRCodeView_qrcv_topOffset) {
            this.f204p = typedArray.getDimensionPixelSize(i, this.f204p);
        } else if (i == R$styleable.QRCodeView_qrcv_cornerSize) {
            this.f200l = typedArray.getDimensionPixelSize(i, this.f200l);
        } else if (i == R$styleable.QRCodeView_qrcv_cornerLength) {
            this.f199k = typedArray.getDimensionPixelSize(i, this.f199k);
        } else if (i == R$styleable.QRCodeView_qrcv_scanLineSize) {
            this.f205q = typedArray.getDimensionPixelSize(i, this.f205q);
        } else if (i == R$styleable.QRCodeView_qrcv_rectWidth) {
            this.f201m = typedArray.getDimensionPixelSize(i, this.f201m);
        } else if (i == R$styleable.QRCodeView_qrcv_maskColor) {
            this.f197i = typedArray.getColor(i, this.f197i);
        } else if (i == R$styleable.QRCodeView_qrcv_cornerColor) {
            this.f198j = typedArray.getColor(i, this.f198j);
        } else if (i == R$styleable.QRCodeView_qrcv_scanLineColor) {
            this.f206r = typedArray.getColor(i, this.f206r);
        } else if (i == R$styleable.QRCodeView_qrcv_scanLineMargin) {
            this.f207s = typedArray.getDimensionPixelSize(i, this.f207s);
        } else if (i == R$styleable.QRCodeView_qrcv_isShowDefaultScanLineDrawable) {
            this.f208t = typedArray.getBoolean(i, this.f208t);
        } else if (i == R$styleable.QRCodeView_qrcv_customScanLineDrawable) {
            this.f209u = typedArray.getDrawable(i);
        } else if (i == R$styleable.QRCodeView_qrcv_borderSize) {
            this.f211w = typedArray.getDimensionPixelSize(i, this.f211w);
        } else if (i == R$styleable.QRCodeView_qrcv_borderColor) {
            this.f212x = typedArray.getColor(i, this.f212x);
        } else if (i == R$styleable.QRCodeView_qrcv_animTime) {
            this.f213y = typedArray.getInteger(i, this.f213y);
        } else if (i == R$styleable.QRCodeView_qrcv_verticalBias) {
            this.f214z = typedArray.getFloat(i, this.f214z);
        } else if (i == R$styleable.QRCodeView_qrcv_cornerDisplayType) {
            this.f160A = typedArray.getInteger(i, this.f160A);
        } else if (i == R$styleable.QRCodeView_qrcv_toolbarHeight) {
            this.f161B = typedArray.getDimensionPixelSize(i, this.f161B);
        } else if (i == R$styleable.QRCodeView_qrcv_barcodeRectHeight) {
            this.f203o = typedArray.getDimensionPixelSize(i, this.f203o);
        } else if (i == R$styleable.QRCodeView_qrcv_isBarcode) {
            this.f162C = typedArray.getBoolean(i, this.f162C);
        } else if (i == R$styleable.QRCodeView_qrcv_barCodeTipText) {
            this.f164E = typedArray.getString(i);
        } else if (i == R$styleable.QRCodeView_qrcv_qrCodeTipText) {
            this.f163D = typedArray.getString(i);
        } else if (i == R$styleable.QRCodeView_qrcv_tipTextSize) {
            this.f166G = typedArray.getDimensionPixelSize(i, this.f166G);
        } else if (i == R$styleable.QRCodeView_qrcv_tipTextColor) {
            this.f167H = typedArray.getColor(i, this.f167H);
        } else if (i == R$styleable.QRCodeView_qrcv_isTipTextBelowRect) {
            this.f168I = typedArray.getBoolean(i, this.f168I);
        } else if (i == R$styleable.QRCodeView_qrcv_tipTextMargin) {
            this.f169J = typedArray.getDimensionPixelSize(i, this.f169J);
        } else if (i == R$styleable.QRCodeView_qrcv_isShowTipTextAsSingleLine) {
            this.f170K = typedArray.getBoolean(i, this.f170K);
        } else if (i == R$styleable.QRCodeView_qrcv_isShowTipBackground) {
            this.f172M = typedArray.getBoolean(i, this.f172M);
        } else if (i == R$styleable.QRCodeView_qrcv_tipBackgroundColor) {
            this.f171L = typedArray.getColor(i, this.f171L);
        } else if (i == R$styleable.QRCodeView_qrcv_isScanLineReverse) {
            this.f173N = typedArray.getBoolean(i, this.f173N);
        } else if (i == R$styleable.QRCodeView_qrcv_isShowDefaultGridScanLineDrawable) {
            this.f174O = typedArray.getBoolean(i, this.f174O);
        } else if (i == R$styleable.QRCodeView_qrcv_customGridScanLineDrawable) {
            this.f175P = typedArray.getDrawable(i);
        } else if (i == R$styleable.QRCodeView_qrcv_isOnlyDecodeScanBoxArea) {
            this.f189d0 = typedArray.getBoolean(i, this.f189d0);
        } else if (i == R$styleable.QRCodeView_qrcv_isShowLocationPoint) {
            this.f191e0 = typedArray.getBoolean(i, this.f191e0);
        } else if (i == R$styleable.QRCodeView_qrcv_isAutoZoom) {
            this.f193f0 = typedArray.getBoolean(i, this.f193f0);
        }
    }

    /* renamed from: c */
    public boolean m21464c() {
        return this.f193f0;
    }

    /* renamed from: b */
    public final void m21466b() {
        int width = getWidth();
        int i = this.f201m;
        int i2 = (width - i) / 2;
        int i3 = this.f204p;
        this.f188d = new Rect(i2, i3, i + i2, this.f202n + i3);
        if (this.f162C) {
            float f = this.f188d.left + this.f183a0 + 0.5f;
            this.f192f = f;
            this.f178S = f;
        } else {
            float f2 = this.f188d.top + this.f183a0 + 0.5f;
            this.f190e = f2;
            this.f177R = f2;
        }
        if (this.f195g0 != null && m21462d()) {
            this.f195g0.m21484a(new Rect(this.f188d));
        }
    }

    /* renamed from: d */
    public boolean m21462d() {
        return this.f189d0;
    }

    /* renamed from: e */
    public boolean m21460e() {
        return this.f191e0;
    }

    /* renamed from: a */
    public final void m21471a() {
        Drawable drawable = this.f175P;
        if (drawable != null) {
            this.f181V = ((BitmapDrawable) drawable).getBitmap();
        }
        if (this.f181V == null) {
            this.f181V = BitmapFactory.decodeResource(getResources(), R$mipmap.qrcode_default_grid_scan_line);
            this.f181V = BGAQRCodeUtil.m11041b(this.f181V, this.f206r);
        }
        this.f182W = BGAQRCodeUtil.m11048a(this.f181V, 90);
        this.f182W = BGAQRCodeUtil.m11048a(this.f182W, 90);
        this.f182W = BGAQRCodeUtil.m11048a(this.f182W, 90);
        Drawable drawable2 = this.f209u;
        if (drawable2 != null) {
            this.f179T = ((BitmapDrawable) drawable2).getBitmap();
        }
        if (this.f179T == null) {
            this.f179T = BitmapFactory.decodeResource(getResources(), R$mipmap.qrcode_default_scan_line);
            this.f179T = BGAQRCodeUtil.m11041b(this.f179T, this.f206r);
        }
        this.f180U = BGAQRCodeUtil.m11048a(this.f179T, 90);
        this.f204p += this.f161B;
        this.f183a0 = (this.f200l * 1.0f) / 2.0f;
        this.f196h.setTextSize(this.f166G);
        this.f196h.setColor(this.f167H);
        setIsBarcode(this.f162C);
    }

    /* renamed from: a */
    public final void m21468a(Canvas canvas) {
        if (this.f211w > 0) {
            this.f194g.setStyle(Paint.Style.STROKE);
            this.f194g.setColor(this.f212x);
            this.f194g.setStrokeWidth(this.f211w);
            canvas.drawRect(this.f188d, this.f194g);
        }
    }

    /* renamed from: a */
    public Rect m21470a(int i) {
        if (!this.f189d0 || getVisibility() != 0) {
            return null;
        }
        Rect rect = new Rect(this.f188d);
        float measuredHeight = (i * 1.0f) / getMeasuredHeight();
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
