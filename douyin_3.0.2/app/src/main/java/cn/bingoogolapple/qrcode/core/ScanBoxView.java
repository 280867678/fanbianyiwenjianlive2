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

    /* renamed from: C */
    private String f9009C;

    /* renamed from: D */
    private String f9010D;

    /* renamed from: F */
    private int f9012F;

    /* renamed from: I */
    private int f9015I;

    /* renamed from: O */
    private Drawable f9021O;

    /* renamed from: P */
    private Bitmap f9022P;

    /* renamed from: Q */
    private float f9023Q;

    /* renamed from: R */
    private float f9024R;

    /* renamed from: S */
    private Bitmap f9025S;

    /* renamed from: T */
    private Bitmap f9026T;

    /* renamed from: U */
    private Bitmap f9027U;

    /* renamed from: V */
    private Bitmap f9028V;

    /* renamed from: W */
    private float f9029W;

    /* renamed from: a */
    private int f9030a;

    /* renamed from: aa */
    private StaticLayout f9031aa;

    /* renamed from: ab */
    private int f9032ab;

    /* renamed from: af */
    private QRCodeView f9036af;

    /* renamed from: b */
    private int f9037b;

    /* renamed from: c */
    private Rect f9038c;

    /* renamed from: d */
    private float f9039d;

    /* renamed from: e */
    private float f9040e;

    /* renamed from: j */
    private int f9045j;

    /* renamed from: k */
    private int f9046k;

    /* renamed from: l */
    private int f9047l;

    /* renamed from: m */
    private int f9048m;

    /* renamed from: n */
    private int f9049n;

    /* renamed from: o */
    private int f9050o;

    /* renamed from: p */
    private int f9051p;

    /* renamed from: v */
    private int f9057v;

    /* renamed from: f */
    private Paint f9041f = new Paint();

    /* renamed from: h */
    private int f9043h = Color.parseColor("#33FFFFFF");

    /* renamed from: i */
    private int f9044i = -1;

    /* renamed from: q */
    private int f9052q = -1;

    /* renamed from: r */
    private int f9053r = 0;

    /* renamed from: s */
    private boolean f9054s = false;

    /* renamed from: t */
    private Drawable f9055t = null;

    /* renamed from: u */
    private Bitmap f9056u = null;

    /* renamed from: w */
    private int f9058w = -1;

    /* renamed from: x */
    private int f9059x = 1000;

    /* renamed from: y */
    private float f9060y = -1.0f;

    /* renamed from: z */
    private int f9061z = 1;

    /* renamed from: A */
    private int f9007A = 0;

    /* renamed from: B */
    private boolean f9008B = false;

    /* renamed from: E */
    private String f9011E = null;

    /* renamed from: G */
    private int f9013G = -1;

    /* renamed from: H */
    private boolean f9014H = false;

    /* renamed from: J */
    private boolean f9016J = false;

    /* renamed from: K */
    private int f9017K = Color.parseColor("#22000000");

    /* renamed from: L */
    private boolean f9018L = false;

    /* renamed from: M */
    private boolean f9019M = false;

    /* renamed from: N */
    private boolean f9020N = false;

    /* renamed from: g */
    private TextPaint f9042g = new TextPaint();

    /* renamed from: ac */
    private boolean f9033ac = false;

    /* renamed from: ad */
    private boolean f9034ad = false;

    /* renamed from: ae */
    private boolean f9035ae = false;

    public ScanBoxView(Context context) {
        super(context);
        this.f9041f.setAntiAlias(true);
        this.f9045j = BGAQRCodeUtil.m29665a(context, 20.0f);
        this.f9046k = BGAQRCodeUtil.m29665a(context, 3.0f);
        this.f9051p = BGAQRCodeUtil.m29665a(context, 1.0f);
        this.f9050o = BGAQRCodeUtil.m29665a(context, 90.0f);
        this.f9047l = BGAQRCodeUtil.m29665a(context, 200.0f);
        this.f9049n = BGAQRCodeUtil.m29665a(context, 140.0f);
        this.f9057v = BGAQRCodeUtil.m29665a(context, 1.0f);
        this.f9030a = BGAQRCodeUtil.m29665a(context, 2.0f);
        this.f9012F = BGAQRCodeUtil.m29657b(context, 14.0f);
        this.f9015I = BGAQRCodeUtil.m29665a(context, 20.0f);
        this.f9042g.setAntiAlias(true);
        this.f9032ab = BGAQRCodeUtil.m29665a(context, 4.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m29686a(QRCodeView qRCodeView, AttributeSet attributeSet) {
        this.f9036af = qRCodeView;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C1303R.styleable.QRCodeView);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            m29688a(obtainStyledAttributes.getIndex(i), obtainStyledAttributes);
        }
        obtainStyledAttributes.recycle();
        m29673j();
    }

    /* renamed from: a */
    private void m29688a(int i, TypedArray typedArray) {
        if (i == C1303R.styleable.QRCodeView_qrcv_topOffset) {
            this.f9050o = typedArray.getDimensionPixelSize(i, this.f9050o);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_cornerSize) {
            this.f9046k = typedArray.getDimensionPixelSize(i, this.f9046k);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_cornerLength) {
            this.f9045j = typedArray.getDimensionPixelSize(i, this.f9045j);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_scanLineSize) {
            this.f9051p = typedArray.getDimensionPixelSize(i, this.f9051p);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_rectWidth) {
            this.f9047l = typedArray.getDimensionPixelSize(i, this.f9047l);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_maskColor) {
            this.f9043h = typedArray.getColor(i, this.f9043h);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_cornerColor) {
            this.f9044i = typedArray.getColor(i, this.f9044i);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_scanLineColor) {
            this.f9052q = typedArray.getColor(i, this.f9052q);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_scanLineMargin) {
            this.f9053r = typedArray.getDimensionPixelSize(i, this.f9053r);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_isShowDefaultScanLineDrawable) {
            this.f9054s = typedArray.getBoolean(i, this.f9054s);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_customScanLineDrawable) {
            this.f9055t = typedArray.getDrawable(i);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_borderSize) {
            this.f9057v = typedArray.getDimensionPixelSize(i, this.f9057v);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_borderColor) {
            this.f9058w = typedArray.getColor(i, this.f9058w);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_animTime) {
            this.f9059x = typedArray.getInteger(i, this.f9059x);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_verticalBias) {
            this.f9060y = typedArray.getFloat(i, this.f9060y);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_cornerDisplayType) {
            this.f9061z = typedArray.getInteger(i, this.f9061z);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_toolbarHeight) {
            this.f9007A = typedArray.getDimensionPixelSize(i, this.f9007A);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_barcodeRectHeight) {
            this.f9049n = typedArray.getDimensionPixelSize(i, this.f9049n);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_isBarcode) {
            this.f9008B = typedArray.getBoolean(i, this.f9008B);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_barCodeTipText) {
            this.f9010D = typedArray.getString(i);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_qrCodeTipText) {
            this.f9009C = typedArray.getString(i);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_tipTextSize) {
            this.f9012F = typedArray.getDimensionPixelSize(i, this.f9012F);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_tipTextColor) {
            this.f9013G = typedArray.getColor(i, this.f9013G);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_isTipTextBelowRect) {
            this.f9014H = typedArray.getBoolean(i, this.f9014H);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_tipTextMargin) {
            this.f9015I = typedArray.getDimensionPixelSize(i, this.f9015I);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_isShowTipTextAsSingleLine) {
            this.f9016J = typedArray.getBoolean(i, this.f9016J);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_isShowTipBackground) {
            this.f9018L = typedArray.getBoolean(i, this.f9018L);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_tipBackgroundColor) {
            this.f9017K = typedArray.getColor(i, this.f9017K);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_isScanLineReverse) {
            this.f9019M = typedArray.getBoolean(i, this.f9019M);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_isShowDefaultGridScanLineDrawable) {
            this.f9020N = typedArray.getBoolean(i, this.f9020N);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_customGridScanLineDrawable) {
            this.f9021O = typedArray.getDrawable(i);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_isOnlyDecodeScanBoxArea) {
            this.f9033ac = typedArray.getBoolean(i, this.f9033ac);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_isShowLocationPoint) {
            this.f9034ad = typedArray.getBoolean(i, this.f9034ad);
        } else if (i == C1303R.styleable.QRCodeView_qrcv_isAutoZoom) {
            this.f9035ae = typedArray.getBoolean(i, this.f9035ae);
        }
    }

    /* renamed from: j */
    private void m29673j() {
        Drawable drawable = this.f9021O;
        if (drawable != null) {
            this.f9027U = ((BitmapDrawable) drawable).getBitmap();
        }
        if (this.f9027U == null) {
            this.f9027U = BitmapFactory.decodeResource(getResources(), C1303R.mipmap.qrcode_default_grid_scan_line);
            this.f9027U = BGAQRCodeUtil.m29656b(this.f9027U, this.f9052q);
        }
        this.f9028V = BGAQRCodeUtil.m29664a(this.f9027U, 90);
        this.f9028V = BGAQRCodeUtil.m29664a(this.f9028V, 90);
        this.f9028V = BGAQRCodeUtil.m29664a(this.f9028V, 90);
        Drawable drawable2 = this.f9055t;
        if (drawable2 != null) {
            this.f9025S = ((BitmapDrawable) drawable2).getBitmap();
        }
        if (this.f9025S == null) {
            this.f9025S = BitmapFactory.decodeResource(getResources(), C1303R.mipmap.qrcode_default_scan_line);
            this.f9025S = BGAQRCodeUtil.m29656b(this.f9025S, this.f9052q);
        }
        this.f9026T = BGAQRCodeUtil.m29664a(this.f9025S, 90);
        this.f9050o += this.f9007A;
        this.f9029W = (this.f9046k * 1.0f) / 2.0f;
        this.f9042g.setTextSize(this.f9012F);
        this.f9042g.setColor(this.f9013G);
        setIsBarcode(this.f9008B);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f9038c != null) {
            m29687a(canvas);
            m29684b(canvas);
            m29682c(canvas);
            m29680d(canvas);
            m29678e(canvas);
            m29672k();
        }
    }

    /* renamed from: a */
    private void m29687a(Canvas canvas) {
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        if (this.f9043h != 0) {
            this.f9041f.setStyle(Paint.Style.FILL);
            this.f9041f.setColor(this.f9043h);
            float f = width;
            canvas.drawRect(0.0f, 0.0f, f, this.f9038c.top, this.f9041f);
            canvas.drawRect(0.0f, this.f9038c.top, this.f9038c.left, this.f9038c.bottom + 1, this.f9041f);
            canvas.drawRect(this.f9038c.right + 1, this.f9038c.top, f, this.f9038c.bottom + 1, this.f9041f);
            canvas.drawRect(0.0f, this.f9038c.bottom + 1, f, height, this.f9041f);
        }
    }

    /* renamed from: b */
    private void m29684b(Canvas canvas) {
        if (this.f9057v > 0) {
            this.f9041f.setStyle(Paint.Style.STROKE);
            this.f9041f.setColor(this.f9058w);
            this.f9041f.setStrokeWidth(this.f9057v);
            canvas.drawRect(this.f9038c, this.f9041f);
        }
    }

    /* renamed from: c */
    private void m29682c(Canvas canvas) {
        if (this.f9029W > 0.0f) {
            this.f9041f.setStyle(Paint.Style.STROKE);
            this.f9041f.setColor(this.f9044i);
            this.f9041f.setStrokeWidth(this.f9046k);
            int i = this.f9061z;
            if (i == 1) {
                canvas.drawLine(this.f9038c.left - this.f9029W, this.f9038c.top, (this.f9038c.left - this.f9029W) + this.f9045j, this.f9038c.top, this.f9041f);
                canvas.drawLine(this.f9038c.left, this.f9038c.top - this.f9029W, this.f9038c.left, (this.f9038c.top - this.f9029W) + this.f9045j, this.f9041f);
                canvas.drawLine(this.f9038c.right + this.f9029W, this.f9038c.top, (this.f9038c.right + this.f9029W) - this.f9045j, this.f9038c.top, this.f9041f);
                canvas.drawLine(this.f9038c.right, this.f9038c.top - this.f9029W, this.f9038c.right, (this.f9038c.top - this.f9029W) + this.f9045j, this.f9041f);
                canvas.drawLine(this.f9038c.left - this.f9029W, this.f9038c.bottom, (this.f9038c.left - this.f9029W) + this.f9045j, this.f9038c.bottom, this.f9041f);
                canvas.drawLine(this.f9038c.left, this.f9038c.bottom + this.f9029W, this.f9038c.left, (this.f9038c.bottom + this.f9029W) - this.f9045j, this.f9041f);
                canvas.drawLine(this.f9038c.right + this.f9029W, this.f9038c.bottom, (this.f9038c.right + this.f9029W) - this.f9045j, this.f9038c.bottom, this.f9041f);
                canvas.drawLine(this.f9038c.right, this.f9038c.bottom + this.f9029W, this.f9038c.right, (this.f9038c.bottom + this.f9029W) - this.f9045j, this.f9041f);
            } else if (i == 2) {
                canvas.drawLine(this.f9038c.left, this.f9038c.top + this.f9029W, this.f9038c.left + this.f9045j, this.f9038c.top + this.f9029W, this.f9041f);
                canvas.drawLine(this.f9038c.left + this.f9029W, this.f9038c.top, this.f9038c.left + this.f9029W, this.f9038c.top + this.f9045j, this.f9041f);
                canvas.drawLine(this.f9038c.right, this.f9038c.top + this.f9029W, this.f9038c.right - this.f9045j, this.f9038c.top + this.f9029W, this.f9041f);
                canvas.drawLine(this.f9038c.right - this.f9029W, this.f9038c.top, this.f9038c.right - this.f9029W, this.f9038c.top + this.f9045j, this.f9041f);
                canvas.drawLine(this.f9038c.left, this.f9038c.bottom - this.f9029W, this.f9038c.left + this.f9045j, this.f9038c.bottom - this.f9029W, this.f9041f);
                canvas.drawLine(this.f9038c.left + this.f9029W, this.f9038c.bottom, this.f9038c.left + this.f9029W, this.f9038c.bottom - this.f9045j, this.f9041f);
                canvas.drawLine(this.f9038c.right, this.f9038c.bottom - this.f9029W, this.f9038c.right - this.f9045j, this.f9038c.bottom - this.f9029W, this.f9041f);
                canvas.drawLine(this.f9038c.right - this.f9029W, this.f9038c.bottom, this.f9038c.right - this.f9029W, this.f9038c.bottom - this.f9045j, this.f9041f);
            }
        }
    }

    /* renamed from: d */
    private void m29680d(Canvas canvas) {
        if (this.f9008B) {
            if (this.f9022P != null) {
                RectF rectF = new RectF(this.f9038c.left + this.f9029W + 0.5f, this.f9038c.top + this.f9029W + this.f9053r, this.f9024R, (this.f9038c.bottom - this.f9029W) - this.f9053r);
                Rect rect = new Rect((int) (this.f9022P.getWidth() - rectF.width()), 0, this.f9022P.getWidth(), this.f9022P.getHeight());
                if (rect.left < 0) {
                    rect.left = 0;
                    rectF.left = rectF.right - rect.width();
                }
                canvas.drawBitmap(this.f9022P, rect, rectF, this.f9041f);
            } else if (this.f9056u != null) {
                canvas.drawBitmap(this.f9056u, (Rect) null, new RectF(this.f9040e, this.f9038c.top + this.f9029W + this.f9053r, this.f9040e + this.f9056u.getWidth(), (this.f9038c.bottom - this.f9029W) - this.f9053r), this.f9041f);
            } else {
                this.f9041f.setStyle(Paint.Style.FILL);
                this.f9041f.setColor(this.f9052q);
                canvas.drawRect(this.f9040e, this.f9038c.top + this.f9029W + this.f9053r, this.f9040e + this.f9051p, (this.f9038c.bottom - this.f9029W) - this.f9053r, this.f9041f);
            }
        } else if (this.f9022P != null) {
            RectF rectF2 = new RectF(this.f9038c.left + this.f9029W + this.f9053r, this.f9038c.top + this.f9029W + 0.5f, (this.f9038c.right - this.f9029W) - this.f9053r, this.f9023Q);
            Rect rect2 = new Rect(0, (int) (this.f9022P.getHeight() - rectF2.height()), this.f9022P.getWidth(), this.f9022P.getHeight());
            if (rect2.top < 0) {
                rect2.top = 0;
                rectF2.top = rectF2.bottom - rect2.height();
            }
            canvas.drawBitmap(this.f9022P, rect2, rectF2, this.f9041f);
        } else if (this.f9056u != null) {
            canvas.drawBitmap(this.f9056u, (Rect) null, new RectF(this.f9038c.left + this.f9029W + this.f9053r, this.f9039d, (this.f9038c.right - this.f9029W) - this.f9053r, this.f9039d + this.f9056u.getHeight()), this.f9041f);
        } else {
            this.f9041f.setStyle(Paint.Style.FILL);
            this.f9041f.setColor(this.f9052q);
            canvas.drawRect(this.f9038c.left + this.f9029W + this.f9053r, this.f9039d, (this.f9038c.right - this.f9029W) - this.f9053r, this.f9039d + this.f9051p, this.f9041f);
        }
    }

    /* renamed from: e */
    private void m29678e(Canvas canvas) {
        if (!TextUtils.isEmpty(this.f9011E) && this.f9031aa != null) {
            if (this.f9014H) {
                if (this.f9018L) {
                    this.f9041f.setColor(this.f9017K);
                    this.f9041f.setStyle(Paint.Style.FILL);
                    if (this.f9016J) {
                        Rect rect = new Rect();
                        TextPaint textPaint = this.f9042g;
                        String str = this.f9011E;
                        textPaint.getTextBounds(str, 0, str.length(), rect);
                        float width = ((canvas.getWidth() - rect.width()) / 2) - this.f9032ab;
                        RectF rectF = new RectF(width, (this.f9038c.bottom + this.f9015I) - this.f9032ab, rect.width() + width + (this.f9032ab * 2), this.f9038c.bottom + this.f9015I + this.f9031aa.getHeight() + this.f9032ab);
                        int i = this.f9032ab;
                        canvas.drawRoundRect(rectF, i, i, this.f9041f);
                    } else {
                        RectF rectF2 = new RectF(this.f9038c.left, (this.f9038c.bottom + this.f9015I) - this.f9032ab, this.f9038c.right, this.f9038c.bottom + this.f9015I + this.f9031aa.getHeight() + this.f9032ab);
                        int i2 = this.f9032ab;
                        canvas.drawRoundRect(rectF2, i2, i2, this.f9041f);
                    }
                }
                canvas.save();
                if (this.f9016J) {
                    canvas.translate(0.0f, this.f9038c.bottom + this.f9015I);
                } else {
                    canvas.translate(this.f9038c.left + this.f9032ab, this.f9038c.bottom + this.f9015I);
                }
                this.f9031aa.draw(canvas);
                canvas.restore();
                return;
            }
            if (this.f9018L) {
                this.f9041f.setColor(this.f9017K);
                this.f9041f.setStyle(Paint.Style.FILL);
                if (this.f9016J) {
                    Rect rect2 = new Rect();
                    TextPaint textPaint2 = this.f9042g;
                    String str2 = this.f9011E;
                    textPaint2.getTextBounds(str2, 0, str2.length(), rect2);
                    float width2 = ((canvas.getWidth() - rect2.width()) / 2) - this.f9032ab;
                    RectF rectF3 = new RectF(width2, ((this.f9038c.top - this.f9015I) - this.f9031aa.getHeight()) - this.f9032ab, rect2.width() + width2 + (this.f9032ab * 2), (this.f9038c.top - this.f9015I) + this.f9032ab);
                    int i3 = this.f9032ab;
                    canvas.drawRoundRect(rectF3, i3, i3, this.f9041f);
                } else {
                    RectF rectF4 = new RectF(this.f9038c.left, ((this.f9038c.top - this.f9015I) - this.f9031aa.getHeight()) - this.f9032ab, this.f9038c.right, (this.f9038c.top - this.f9015I) + this.f9032ab);
                    int i4 = this.f9032ab;
                    canvas.drawRoundRect(rectF4, i4, i4, this.f9041f);
                }
            }
            canvas.save();
            if (this.f9016J) {
                canvas.translate(0.0f, (this.f9038c.top - this.f9015I) - this.f9031aa.getHeight());
            } else {
                canvas.translate(this.f9038c.left + this.f9032ab, (this.f9038c.top - this.f9015I) - this.f9031aa.getHeight());
            }
            this.f9031aa.draw(canvas);
            canvas.restore();
        }
    }

    /* renamed from: k */
    private void m29672k() {
        if (this.f9008B) {
            if (this.f9022P == null) {
                this.f9040e += this.f9030a;
                int i = this.f9051p;
                Bitmap bitmap = this.f9056u;
                if (bitmap != null) {
                    i = bitmap.getWidth();
                }
                if (this.f9019M) {
                    if (this.f9040e + i > this.f9038c.right - this.f9029W || this.f9040e < this.f9038c.left + this.f9029W) {
                        this.f9030a = -this.f9030a;
                    }
                } else if (this.f9040e + i > this.f9038c.right - this.f9029W) {
                    this.f9040e = this.f9038c.left + this.f9029W + 0.5f;
                }
            } else {
                this.f9024R += this.f9030a;
                if (this.f9024R > this.f9038c.right - this.f9029W) {
                    this.f9024R = this.f9038c.left + this.f9029W + 0.5f;
                }
            }
        } else if (this.f9022P == null) {
            this.f9039d += this.f9030a;
            int i2 = this.f9051p;
            Bitmap bitmap2 = this.f9056u;
            if (bitmap2 != null) {
                i2 = bitmap2.getHeight();
            }
            if (this.f9019M) {
                if (this.f9039d + i2 > this.f9038c.bottom - this.f9029W || this.f9039d < this.f9038c.top + this.f9029W) {
                    this.f9030a = -this.f9030a;
                }
            } else if (this.f9039d + i2 > this.f9038c.bottom - this.f9029W) {
                this.f9039d = this.f9038c.top + this.f9029W + 0.5f;
            }
        } else {
            this.f9023Q += this.f9030a;
            if (this.f9023Q > this.f9038c.bottom - this.f9029W) {
                this.f9023Q = this.f9038c.top + this.f9029W + 0.5f;
            }
        }
        postInvalidateDelayed(this.f9037b, this.f9038c.left, this.f9038c.top, this.f9038c.right, this.f9038c.bottom);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m29671l();
    }

    /* renamed from: l */
    private void m29671l() {
        int width = getWidth();
        int i = this.f9047l;
        int i2 = (width - i) / 2;
        int i3 = this.f9050o;
        this.f9038c = new Rect(i2, i3, i + i2, this.f9048m + i3);
        if (this.f9008B) {
            float f = this.f9038c.left + this.f9029W + 0.5f;
            this.f9040e = f;
            this.f9024R = f;
        } else {
            float f2 = this.f9038c.top + this.f9029W + 0.5f;
            this.f9039d = f2;
            this.f9023Q = f2;
        }
        if (this.f9036af != null && m29676g()) {
            this.f9036af.m29718a(new Rect(this.f9038c));
        }
    }

    /* renamed from: a */
    public Rect m29689a(int i) {
        if (!this.f9033ac || getVisibility() != 0) {
            return null;
        }
        Rect rect = new Rect(this.f9038c);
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

    public void setIsBarcode(boolean z) {
        this.f9008B = z;
        m29670m();
    }

    /* renamed from: m */
    private void m29670m() {
        if (this.f9021O != null || this.f9020N) {
            if (this.f9008B) {
                this.f9022P = this.f9028V;
            } else {
                this.f9022P = this.f9027U;
            }
        } else if (this.f9055t != null || this.f9054s) {
            if (this.f9008B) {
                this.f9056u = this.f9026T;
            } else {
                this.f9056u = this.f9025S;
            }
        }
        if (this.f9008B) {
            this.f9011E = this.f9010D;
            this.f9048m = this.f9049n;
            this.f9037b = (int) (((this.f9059x * 1.0f) * this.f9030a) / this.f9047l);
        } else {
            this.f9011E = this.f9009C;
            this.f9048m = this.f9047l;
            this.f9037b = (int) (((this.f9059x * 1.0f) * this.f9030a) / this.f9048m);
        }
        if (!TextUtils.isEmpty(this.f9011E)) {
            if (this.f9016J) {
                this.f9031aa = new StaticLayout(this.f9011E, this.f9042g, BGAQRCodeUtil.m29658b(getContext()).x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, true);
            } else {
                this.f9031aa = new StaticLayout(this.f9011E, this.f9042g, this.f9047l - (this.f9032ab * 2), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, true);
            }
        }
        if (this.f9060y != -1.0f) {
            int c = BGAQRCodeUtil.m29658b(getContext()).y - BGAQRCodeUtil.m29654c(getContext());
            int i = this.f9007A;
            if (i == 0) {
                this.f9050o = (int) ((c * this.f9060y) - (this.f9048m / 2));
            } else {
                this.f9050o = i + ((int) (((c - i) * this.f9060y) - (this.f9048m / 2)));
            }
        }
        m29671l();
        postInvalidate();
    }

    public boolean getIsBarcode() {
        return this.f9008B;
    }

    public int getMaskColor() {
        return this.f9043h;
    }

    public void setMaskColor(int i) {
        this.f9043h = i;
        m29670m();
    }

    public int getCornerColor() {
        return this.f9044i;
    }

    public void setCornerColor(int i) {
        this.f9044i = i;
        m29670m();
    }

    public int getCornerLength() {
        return this.f9045j;
    }

    public void setCornerLength(int i) {
        this.f9045j = i;
        m29670m();
    }

    public int getCornerSize() {
        return this.f9046k;
    }

    public void setCornerSize(int i) {
        this.f9046k = i;
        m29670m();
    }

    public int getRectWidth() {
        return this.f9047l;
    }

    public void setRectWidth(int i) {
        this.f9047l = i;
        m29670m();
    }

    public int getRectHeight() {
        return this.f9048m;
    }

    public void setRectHeight(int i) {
        this.f9048m = i;
        m29670m();
    }

    public int getBarcodeRectHeight() {
        return this.f9049n;
    }

    public void setBarcodeRectHeight(int i) {
        this.f9049n = i;
        m29670m();
    }

    public int getTopOffset() {
        return this.f9050o;
    }

    public void setTopOffset(int i) {
        this.f9050o = i;
        m29670m();
    }

    public int getScanLineSize() {
        return this.f9051p;
    }

    public void setScanLineSize(int i) {
        this.f9051p = i;
        m29670m();
    }

    public int getScanLineColor() {
        return this.f9052q;
    }

    public void setScanLineColor(int i) {
        this.f9052q = i;
        m29670m();
    }

    public int getScanLineMargin() {
        return this.f9053r;
    }

    public void setScanLineMargin(int i) {
        this.f9053r = i;
        m29670m();
    }

    /* renamed from: a */
    public boolean m29690a() {
        return this.f9054s;
    }

    public void setShowDefaultScanLineDrawable(boolean z) {
        this.f9054s = z;
        m29670m();
    }

    public Drawable getCustomScanLineDrawable() {
        return this.f9055t;
    }

    public void setCustomScanLineDrawable(Drawable drawable) {
        this.f9055t = drawable;
        m29670m();
    }

    public Bitmap getScanLineBitmap() {
        return this.f9056u;
    }

    public void setScanLineBitmap(Bitmap bitmap) {
        this.f9056u = bitmap;
        m29670m();
    }

    public int getBorderSize() {
        return this.f9057v;
    }

    public void setBorderSize(int i) {
        this.f9057v = i;
        m29670m();
    }

    public int getBorderColor() {
        return this.f9058w;
    }

    public void setBorderColor(int i) {
        this.f9058w = i;
        m29670m();
    }

    public int getAnimTime() {
        return this.f9059x;
    }

    public void setAnimTime(int i) {
        this.f9059x = i;
        m29670m();
    }

    public float getVerticalBias() {
        return this.f9060y;
    }

    public void setVerticalBias(float f) {
        this.f9060y = f;
        m29670m();
    }

    public int getToolbarHeight() {
        return this.f9007A;
    }

    public void setToolbarHeight(int i) {
        this.f9007A = i;
        m29670m();
    }

    public String getQRCodeTipText() {
        return this.f9009C;
    }

    public void setQRCodeTipText(String str) {
        this.f9009C = str;
        m29670m();
    }

    public String getBarCodeTipText() {
        return this.f9010D;
    }

    public void setBarCodeTipText(String str) {
        this.f9010D = str;
        m29670m();
    }

    public String getTipText() {
        return this.f9011E;
    }

    public void setTipText(String str) {
        if (this.f9008B) {
            this.f9010D = str;
        } else {
            this.f9009C = str;
        }
        m29670m();
    }

    public int getTipTextColor() {
        return this.f9013G;
    }

    public void setTipTextColor(int i) {
        this.f9013G = i;
        this.f9042g.setColor(this.f9013G);
        m29670m();
    }

    public int getTipTextSize() {
        return this.f9012F;
    }

    public void setTipTextSize(int i) {
        this.f9012F = i;
        this.f9042g.setTextSize(this.f9012F);
        m29670m();
    }

    /* renamed from: b */
    public boolean m29685b() {
        return this.f9014H;
    }

    public void setTipTextBelowRect(boolean z) {
        this.f9014H = z;
        m29670m();
    }

    public int getTipTextMargin() {
        return this.f9015I;
    }

    public void setTipTextMargin(int i) {
        this.f9015I = i;
        m29670m();
    }

    /* renamed from: c */
    public boolean m29683c() {
        return this.f9016J;
    }

    public void setShowTipTextAsSingleLine(boolean z) {
        this.f9016J = z;
        m29670m();
    }

    /* renamed from: d */
    public boolean m29681d() {
        return this.f9018L;
    }

    public void setShowTipBackground(boolean z) {
        this.f9018L = z;
        m29670m();
    }

    public int getTipBackgroundColor() {
        return this.f9017K;
    }

    public void setTipBackgroundColor(int i) {
        this.f9017K = i;
        m29670m();
    }

    /* renamed from: e */
    public boolean m29679e() {
        return this.f9019M;
    }

    public void setScanLineReverse(boolean z) {
        this.f9019M = z;
        m29670m();
    }

    /* renamed from: f */
    public boolean m29677f() {
        return this.f9020N;
    }

    public void setShowDefaultGridScanLineDrawable(boolean z) {
        this.f9020N = z;
        m29670m();
    }

    public float getHalfCornerSize() {
        return this.f9029W;
    }

    public void setHalfCornerSize(float f) {
        this.f9029W = f;
        m29670m();
    }

    public StaticLayout getTipTextSl() {
        return this.f9031aa;
    }

    public void setTipTextSl(StaticLayout staticLayout) {
        this.f9031aa = staticLayout;
        m29670m();
    }

    public int getTipBackgroundRadius() {
        return this.f9032ab;
    }

    public void setTipBackgroundRadius(int i) {
        this.f9032ab = i;
        m29670m();
    }

    /* renamed from: g */
    public boolean m29676g() {
        return this.f9033ac;
    }

    public void setOnlyDecodeScanBoxArea(boolean z) {
        this.f9033ac = z;
        m29671l();
    }

    /* renamed from: h */
    public boolean m29675h() {
        return this.f9034ad;
    }

    public void setShowLocationPoint(boolean z) {
        this.f9034ad = z;
    }

    /* renamed from: i */
    public boolean m29674i() {
        return this.f9035ae;
    }

    public void setAutoZoom(boolean z) {
        this.f9035ae = z;
    }
}
