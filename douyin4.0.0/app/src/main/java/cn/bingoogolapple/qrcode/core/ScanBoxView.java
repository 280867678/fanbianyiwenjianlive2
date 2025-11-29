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
    private String f10533C;

    /* renamed from: D */
    private String f10534D;

    /* renamed from: F */
    private int f10536F;

    /* renamed from: I */
    private int f10539I;

    /* renamed from: O */
    private Drawable f10545O;

    /* renamed from: P */
    private Bitmap f10546P;

    /* renamed from: Q */
    private float f10547Q;

    /* renamed from: R */
    private float f10548R;

    /* renamed from: S */
    private Bitmap f10549S;

    /* renamed from: T */
    private Bitmap f10550T;

    /* renamed from: U */
    private Bitmap f10551U;

    /* renamed from: V */
    private Bitmap f10552V;

    /* renamed from: W */
    private float f10553W;

    /* renamed from: a */
    private int f10554a;

    /* renamed from: aa */
    private StaticLayout f10555aa;

    /* renamed from: ab */
    private int f10556ab;

    /* renamed from: af */
    private QRCodeView f10560af;

    /* renamed from: b */
    private int f10561b;

    /* renamed from: c */
    private Rect f10562c;

    /* renamed from: d */
    private float f10563d;

    /* renamed from: e */
    private float f10564e;

    /* renamed from: j */
    private int f10569j;

    /* renamed from: k */
    private int f10570k;

    /* renamed from: l */
    private int f10571l;

    /* renamed from: m */
    private int f10572m;

    /* renamed from: n */
    private int f10573n;

    /* renamed from: o */
    private int f10574o;

    /* renamed from: p */
    private int f10575p;

    /* renamed from: v */
    private int f10581v;

    /* renamed from: f */
    private Paint f10565f = new Paint();

    /* renamed from: h */
    private int f10567h = Color.parseColor("#33FFFFFF");

    /* renamed from: i */
    private int f10568i = -1;

    /* renamed from: q */
    private int f10576q = -1;

    /* renamed from: r */
    private int f10577r = 0;

    /* renamed from: s */
    private boolean f10578s = false;

    /* renamed from: t */
    private Drawable f10579t = null;

    /* renamed from: u */
    private Bitmap f10580u = null;

    /* renamed from: w */
    private int f10582w = -1;

    /* renamed from: x */
    private int f10583x = 1000;

    /* renamed from: y */
    private float f10584y = -1.0f;

    /* renamed from: z */
    private int f10585z = 1;

    /* renamed from: A */
    private int f10531A = 0;

    /* renamed from: B */
    private boolean f10532B = false;

    /* renamed from: E */
    private String f10535E = null;

    /* renamed from: G */
    private int f10537G = -1;

    /* renamed from: H */
    private boolean f10538H = false;

    /* renamed from: J */
    private boolean f10540J = false;

    /* renamed from: K */
    private int f10541K = Color.parseColor("#22000000");

    /* renamed from: L */
    private boolean f10542L = false;

    /* renamed from: M */
    private boolean f10543M = false;

    /* renamed from: N */
    private boolean f10544N = false;

    /* renamed from: g */
    private TextPaint f10566g = new TextPaint();

    /* renamed from: ac */
    private boolean f10557ac = false;

    /* renamed from: ad */
    private boolean f10558ad = false;

    /* renamed from: ae */
    private boolean f10559ae = false;

    public ScanBoxView(Context context) {
        super(context);
        this.f10565f.setAntiAlias(true);
        this.f10569j = BGAQRCodeUtil.m33522a(context, 20.0f);
        this.f10570k = BGAQRCodeUtil.m33522a(context, 3.0f);
        this.f10575p = BGAQRCodeUtil.m33522a(context, 1.0f);
        this.f10574o = BGAQRCodeUtil.m33522a(context, 90.0f);
        this.f10571l = BGAQRCodeUtil.m33522a(context, 200.0f);
        this.f10573n = BGAQRCodeUtil.m33522a(context, 140.0f);
        this.f10581v = BGAQRCodeUtil.m33522a(context, 1.0f);
        this.f10554a = BGAQRCodeUtil.m33522a(context, 2.0f);
        this.f10536F = BGAQRCodeUtil.m33514b(context, 14.0f);
        this.f10539I = BGAQRCodeUtil.m33522a(context, 20.0f);
        this.f10566g.setAntiAlias(true);
        this.f10556ab = BGAQRCodeUtil.m33522a(context, 4.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m33543a(QRCodeView qRCodeView, AttributeSet attributeSet) {
        this.f10560af = qRCodeView;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C1509R.styleable.QRCodeView);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            m33545a(obtainStyledAttributes.getIndex(i), obtainStyledAttributes);
        }
        obtainStyledAttributes.recycle();
        m33530j();
    }

    /* renamed from: a */
    private void m33545a(int i, TypedArray typedArray) {
        if (i == C1509R.styleable.QRCodeView_qrcv_topOffset) {
            this.f10574o = typedArray.getDimensionPixelSize(i, this.f10574o);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_cornerSize) {
            this.f10570k = typedArray.getDimensionPixelSize(i, this.f10570k);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_cornerLength) {
            this.f10569j = typedArray.getDimensionPixelSize(i, this.f10569j);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_scanLineSize) {
            this.f10575p = typedArray.getDimensionPixelSize(i, this.f10575p);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_rectWidth) {
            this.f10571l = typedArray.getDimensionPixelSize(i, this.f10571l);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_maskColor) {
            this.f10567h = typedArray.getColor(i, this.f10567h);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_cornerColor) {
            this.f10568i = typedArray.getColor(i, this.f10568i);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_scanLineColor) {
            this.f10576q = typedArray.getColor(i, this.f10576q);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_scanLineMargin) {
            this.f10577r = typedArray.getDimensionPixelSize(i, this.f10577r);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_isShowDefaultScanLineDrawable) {
            this.f10578s = typedArray.getBoolean(i, this.f10578s);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_customScanLineDrawable) {
            this.f10579t = typedArray.getDrawable(i);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_borderSize) {
            this.f10581v = typedArray.getDimensionPixelSize(i, this.f10581v);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_borderColor) {
            this.f10582w = typedArray.getColor(i, this.f10582w);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_animTime) {
            this.f10583x = typedArray.getInteger(i, this.f10583x);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_verticalBias) {
            this.f10584y = typedArray.getFloat(i, this.f10584y);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_cornerDisplayType) {
            this.f10585z = typedArray.getInteger(i, this.f10585z);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_toolbarHeight) {
            this.f10531A = typedArray.getDimensionPixelSize(i, this.f10531A);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_barcodeRectHeight) {
            this.f10573n = typedArray.getDimensionPixelSize(i, this.f10573n);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_isBarcode) {
            this.f10532B = typedArray.getBoolean(i, this.f10532B);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_barCodeTipText) {
            this.f10534D = typedArray.getString(i);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_qrCodeTipText) {
            this.f10533C = typedArray.getString(i);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_tipTextSize) {
            this.f10536F = typedArray.getDimensionPixelSize(i, this.f10536F);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_tipTextColor) {
            this.f10537G = typedArray.getColor(i, this.f10537G);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_isTipTextBelowRect) {
            this.f10538H = typedArray.getBoolean(i, this.f10538H);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_tipTextMargin) {
            this.f10539I = typedArray.getDimensionPixelSize(i, this.f10539I);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_isShowTipTextAsSingleLine) {
            this.f10540J = typedArray.getBoolean(i, this.f10540J);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_isShowTipBackground) {
            this.f10542L = typedArray.getBoolean(i, this.f10542L);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_tipBackgroundColor) {
            this.f10541K = typedArray.getColor(i, this.f10541K);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_isScanLineReverse) {
            this.f10543M = typedArray.getBoolean(i, this.f10543M);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_isShowDefaultGridScanLineDrawable) {
            this.f10544N = typedArray.getBoolean(i, this.f10544N);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_customGridScanLineDrawable) {
            this.f10545O = typedArray.getDrawable(i);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_isOnlyDecodeScanBoxArea) {
            this.f10557ac = typedArray.getBoolean(i, this.f10557ac);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_isShowLocationPoint) {
            this.f10558ad = typedArray.getBoolean(i, this.f10558ad);
        } else if (i == C1509R.styleable.QRCodeView_qrcv_isAutoZoom) {
            this.f10559ae = typedArray.getBoolean(i, this.f10559ae);
        }
    }

    /* renamed from: j */
    private void m33530j() {
        Drawable drawable = this.f10545O;
        if (drawable != null) {
            this.f10551U = ((BitmapDrawable) drawable).getBitmap();
        }
        if (this.f10551U == null) {
            this.f10551U = BitmapFactory.decodeResource(getResources(), C1509R.mipmap.qrcode_default_grid_scan_line);
            this.f10551U = BGAQRCodeUtil.m33513b(this.f10551U, this.f10576q);
        }
        this.f10552V = BGAQRCodeUtil.m33521a(this.f10551U, 90);
        this.f10552V = BGAQRCodeUtil.m33521a(this.f10552V, 90);
        this.f10552V = BGAQRCodeUtil.m33521a(this.f10552V, 90);
        Drawable drawable2 = this.f10579t;
        if (drawable2 != null) {
            this.f10549S = ((BitmapDrawable) drawable2).getBitmap();
        }
        if (this.f10549S == null) {
            this.f10549S = BitmapFactory.decodeResource(getResources(), C1509R.mipmap.qrcode_default_scan_line);
            this.f10549S = BGAQRCodeUtil.m33513b(this.f10549S, this.f10576q);
        }
        this.f10550T = BGAQRCodeUtil.m33521a(this.f10549S, 90);
        this.f10574o += this.f10531A;
        this.f10553W = (this.f10570k * 1.0f) / 2.0f;
        this.f10566g.setTextSize(this.f10536F);
        this.f10566g.setColor(this.f10537G);
        setIsBarcode(this.f10532B);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f10562c != null) {
            m33544a(canvas);
            m33541b(canvas);
            m33539c(canvas);
            m33537d(canvas);
            m33535e(canvas);
            m33529k();
        }
    }

    /* renamed from: a */
    private void m33544a(Canvas canvas) {
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        if (this.f10567h != 0) {
            this.f10565f.setStyle(Paint.Style.FILL);
            this.f10565f.setColor(this.f10567h);
            float f = width;
            canvas.drawRect(0.0f, 0.0f, f, this.f10562c.top, this.f10565f);
            canvas.drawRect(0.0f, this.f10562c.top, this.f10562c.left, this.f10562c.bottom + 1, this.f10565f);
            canvas.drawRect(this.f10562c.right + 1, this.f10562c.top, f, this.f10562c.bottom + 1, this.f10565f);
            canvas.drawRect(0.0f, this.f10562c.bottom + 1, f, height, this.f10565f);
        }
    }

    /* renamed from: b */
    private void m33541b(Canvas canvas) {
        if (this.f10581v > 0) {
            this.f10565f.setStyle(Paint.Style.STROKE);
            this.f10565f.setColor(this.f10582w);
            this.f10565f.setStrokeWidth(this.f10581v);
            canvas.drawRect(this.f10562c, this.f10565f);
        }
    }

    /* renamed from: c */
    private void m33539c(Canvas canvas) {
        if (this.f10553W > 0.0f) {
            this.f10565f.setStyle(Paint.Style.STROKE);
            this.f10565f.setColor(this.f10568i);
            this.f10565f.setStrokeWidth(this.f10570k);
            int i = this.f10585z;
            if (i == 1) {
                canvas.drawLine(this.f10562c.left - this.f10553W, this.f10562c.top, (this.f10562c.left - this.f10553W) + this.f10569j, this.f10562c.top, this.f10565f);
                canvas.drawLine(this.f10562c.left, this.f10562c.top - this.f10553W, this.f10562c.left, (this.f10562c.top - this.f10553W) + this.f10569j, this.f10565f);
                canvas.drawLine(this.f10562c.right + this.f10553W, this.f10562c.top, (this.f10562c.right + this.f10553W) - this.f10569j, this.f10562c.top, this.f10565f);
                canvas.drawLine(this.f10562c.right, this.f10562c.top - this.f10553W, this.f10562c.right, (this.f10562c.top - this.f10553W) + this.f10569j, this.f10565f);
                canvas.drawLine(this.f10562c.left - this.f10553W, this.f10562c.bottom, (this.f10562c.left - this.f10553W) + this.f10569j, this.f10562c.bottom, this.f10565f);
                canvas.drawLine(this.f10562c.left, this.f10562c.bottom + this.f10553W, this.f10562c.left, (this.f10562c.bottom + this.f10553W) - this.f10569j, this.f10565f);
                canvas.drawLine(this.f10562c.right + this.f10553W, this.f10562c.bottom, (this.f10562c.right + this.f10553W) - this.f10569j, this.f10562c.bottom, this.f10565f);
                canvas.drawLine(this.f10562c.right, this.f10562c.bottom + this.f10553W, this.f10562c.right, (this.f10562c.bottom + this.f10553W) - this.f10569j, this.f10565f);
            } else if (i == 2) {
                canvas.drawLine(this.f10562c.left, this.f10562c.top + this.f10553W, this.f10562c.left + this.f10569j, this.f10562c.top + this.f10553W, this.f10565f);
                canvas.drawLine(this.f10562c.left + this.f10553W, this.f10562c.top, this.f10562c.left + this.f10553W, this.f10562c.top + this.f10569j, this.f10565f);
                canvas.drawLine(this.f10562c.right, this.f10562c.top + this.f10553W, this.f10562c.right - this.f10569j, this.f10562c.top + this.f10553W, this.f10565f);
                canvas.drawLine(this.f10562c.right - this.f10553W, this.f10562c.top, this.f10562c.right - this.f10553W, this.f10562c.top + this.f10569j, this.f10565f);
                canvas.drawLine(this.f10562c.left, this.f10562c.bottom - this.f10553W, this.f10562c.left + this.f10569j, this.f10562c.bottom - this.f10553W, this.f10565f);
                canvas.drawLine(this.f10562c.left + this.f10553W, this.f10562c.bottom, this.f10562c.left + this.f10553W, this.f10562c.bottom - this.f10569j, this.f10565f);
                canvas.drawLine(this.f10562c.right, this.f10562c.bottom - this.f10553W, this.f10562c.right - this.f10569j, this.f10562c.bottom - this.f10553W, this.f10565f);
                canvas.drawLine(this.f10562c.right - this.f10553W, this.f10562c.bottom, this.f10562c.right - this.f10553W, this.f10562c.bottom - this.f10569j, this.f10565f);
            }
        }
    }

    /* renamed from: d */
    private void m33537d(Canvas canvas) {
        if (this.f10532B) {
            if (this.f10546P != null) {
                RectF rectF = new RectF(this.f10562c.left + this.f10553W + 0.5f, this.f10562c.top + this.f10553W + this.f10577r, this.f10548R, (this.f10562c.bottom - this.f10553W) - this.f10577r);
                Rect rect = new Rect((int) (this.f10546P.getWidth() - rectF.width()), 0, this.f10546P.getWidth(), this.f10546P.getHeight());
                if (rect.left < 0) {
                    rect.left = 0;
                    rectF.left = rectF.right - rect.width();
                }
                canvas.drawBitmap(this.f10546P, rect, rectF, this.f10565f);
            } else if (this.f10580u != null) {
                canvas.drawBitmap(this.f10580u, (Rect) null, new RectF(this.f10564e, this.f10562c.top + this.f10553W + this.f10577r, this.f10564e + this.f10580u.getWidth(), (this.f10562c.bottom - this.f10553W) - this.f10577r), this.f10565f);
            } else {
                this.f10565f.setStyle(Paint.Style.FILL);
                this.f10565f.setColor(this.f10576q);
                canvas.drawRect(this.f10564e, this.f10562c.top + this.f10553W + this.f10577r, this.f10564e + this.f10575p, (this.f10562c.bottom - this.f10553W) - this.f10577r, this.f10565f);
            }
        } else if (this.f10546P != null) {
            RectF rectF2 = new RectF(this.f10562c.left + this.f10553W + this.f10577r, this.f10562c.top + this.f10553W + 0.5f, (this.f10562c.right - this.f10553W) - this.f10577r, this.f10547Q);
            Rect rect2 = new Rect(0, (int) (this.f10546P.getHeight() - rectF2.height()), this.f10546P.getWidth(), this.f10546P.getHeight());
            if (rect2.top < 0) {
                rect2.top = 0;
                rectF2.top = rectF2.bottom - rect2.height();
            }
            canvas.drawBitmap(this.f10546P, rect2, rectF2, this.f10565f);
        } else if (this.f10580u != null) {
            canvas.drawBitmap(this.f10580u, (Rect) null, new RectF(this.f10562c.left + this.f10553W + this.f10577r, this.f10563d, (this.f10562c.right - this.f10553W) - this.f10577r, this.f10563d + this.f10580u.getHeight()), this.f10565f);
        } else {
            this.f10565f.setStyle(Paint.Style.FILL);
            this.f10565f.setColor(this.f10576q);
            canvas.drawRect(this.f10562c.left + this.f10553W + this.f10577r, this.f10563d, (this.f10562c.right - this.f10553W) - this.f10577r, this.f10563d + this.f10575p, this.f10565f);
        }
    }

    /* renamed from: e */
    private void m33535e(Canvas canvas) {
        if (!TextUtils.isEmpty(this.f10535E) && this.f10555aa != null) {
            if (this.f10538H) {
                if (this.f10542L) {
                    this.f10565f.setColor(this.f10541K);
                    this.f10565f.setStyle(Paint.Style.FILL);
                    if (this.f10540J) {
                        Rect rect = new Rect();
                        TextPaint textPaint = this.f10566g;
                        String str = this.f10535E;
                        textPaint.getTextBounds(str, 0, str.length(), rect);
                        float width = ((canvas.getWidth() - rect.width()) / 2) - this.f10556ab;
                        RectF rectF = new RectF(width, (this.f10562c.bottom + this.f10539I) - this.f10556ab, rect.width() + width + (this.f10556ab * 2), this.f10562c.bottom + this.f10539I + this.f10555aa.getHeight() + this.f10556ab);
                        int i = this.f10556ab;
                        canvas.drawRoundRect(rectF, i, i, this.f10565f);
                    } else {
                        RectF rectF2 = new RectF(this.f10562c.left, (this.f10562c.bottom + this.f10539I) - this.f10556ab, this.f10562c.right, this.f10562c.bottom + this.f10539I + this.f10555aa.getHeight() + this.f10556ab);
                        int i2 = this.f10556ab;
                        canvas.drawRoundRect(rectF2, i2, i2, this.f10565f);
                    }
                }
                canvas.save();
                if (this.f10540J) {
                    canvas.translate(0.0f, this.f10562c.bottom + this.f10539I);
                } else {
                    canvas.translate(this.f10562c.left + this.f10556ab, this.f10562c.bottom + this.f10539I);
                }
                this.f10555aa.draw(canvas);
                canvas.restore();
                return;
            }
            if (this.f10542L) {
                this.f10565f.setColor(this.f10541K);
                this.f10565f.setStyle(Paint.Style.FILL);
                if (this.f10540J) {
                    Rect rect2 = new Rect();
                    TextPaint textPaint2 = this.f10566g;
                    String str2 = this.f10535E;
                    textPaint2.getTextBounds(str2, 0, str2.length(), rect2);
                    float width2 = ((canvas.getWidth() - rect2.width()) / 2) - this.f10556ab;
                    RectF rectF3 = new RectF(width2, ((this.f10562c.top - this.f10539I) - this.f10555aa.getHeight()) - this.f10556ab, rect2.width() + width2 + (this.f10556ab * 2), (this.f10562c.top - this.f10539I) + this.f10556ab);
                    int i3 = this.f10556ab;
                    canvas.drawRoundRect(rectF3, i3, i3, this.f10565f);
                } else {
                    RectF rectF4 = new RectF(this.f10562c.left, ((this.f10562c.top - this.f10539I) - this.f10555aa.getHeight()) - this.f10556ab, this.f10562c.right, (this.f10562c.top - this.f10539I) + this.f10556ab);
                    int i4 = this.f10556ab;
                    canvas.drawRoundRect(rectF4, i4, i4, this.f10565f);
                }
            }
            canvas.save();
            if (this.f10540J) {
                canvas.translate(0.0f, (this.f10562c.top - this.f10539I) - this.f10555aa.getHeight());
            } else {
                canvas.translate(this.f10562c.left + this.f10556ab, (this.f10562c.top - this.f10539I) - this.f10555aa.getHeight());
            }
            this.f10555aa.draw(canvas);
            canvas.restore();
        }
    }

    /* renamed from: k */
    private void m33529k() {
        if (this.f10532B) {
            if (this.f10546P == null) {
                this.f10564e += this.f10554a;
                int i = this.f10575p;
                Bitmap bitmap = this.f10580u;
                if (bitmap != null) {
                    i = bitmap.getWidth();
                }
                if (this.f10543M) {
                    if (this.f10564e + i > this.f10562c.right - this.f10553W || this.f10564e < this.f10562c.left + this.f10553W) {
                        this.f10554a = -this.f10554a;
                    }
                } else if (this.f10564e + i > this.f10562c.right - this.f10553W) {
                    this.f10564e = this.f10562c.left + this.f10553W + 0.5f;
                }
            } else {
                this.f10548R += this.f10554a;
                if (this.f10548R > this.f10562c.right - this.f10553W) {
                    this.f10548R = this.f10562c.left + this.f10553W + 0.5f;
                }
            }
        } else if (this.f10546P == null) {
            this.f10563d += this.f10554a;
            int i2 = this.f10575p;
            Bitmap bitmap2 = this.f10580u;
            if (bitmap2 != null) {
                i2 = bitmap2.getHeight();
            }
            if (this.f10543M) {
                if (this.f10563d + i2 > this.f10562c.bottom - this.f10553W || this.f10563d < this.f10562c.top + this.f10553W) {
                    this.f10554a = -this.f10554a;
                }
            } else if (this.f10563d + i2 > this.f10562c.bottom - this.f10553W) {
                this.f10563d = this.f10562c.top + this.f10553W + 0.5f;
            }
        } else {
            this.f10547Q += this.f10554a;
            if (this.f10547Q > this.f10562c.bottom - this.f10553W) {
                this.f10547Q = this.f10562c.top + this.f10553W + 0.5f;
            }
        }
        postInvalidateDelayed(this.f10561b, this.f10562c.left, this.f10562c.top, this.f10562c.right, this.f10562c.bottom);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m33528l();
    }

    /* renamed from: l */
    private void m33528l() {
        int width = getWidth();
        int i = this.f10571l;
        int i2 = (width - i) / 2;
        int i3 = this.f10574o;
        this.f10562c = new Rect(i2, i3, i + i2, this.f10572m + i3);
        if (this.f10532B) {
            float f = this.f10562c.left + this.f10553W + 0.5f;
            this.f10564e = f;
            this.f10548R = f;
        } else {
            float f2 = this.f10562c.top + this.f10553W + 0.5f;
            this.f10563d = f2;
            this.f10547Q = f2;
        }
        if (this.f10560af != null && m33533g()) {
            this.f10560af.m33575a(new Rect(this.f10562c));
        }
    }

    /* renamed from: a */
    public Rect m33546a(int i) {
        if (!this.f10557ac || getVisibility() != 0) {
            return null;
        }
        Rect rect = new Rect(this.f10562c);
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
        this.f10532B = z;
        m33527m();
    }

    /* renamed from: m */
    private void m33527m() {
        if (this.f10545O != null || this.f10544N) {
            if (this.f10532B) {
                this.f10546P = this.f10552V;
            } else {
                this.f10546P = this.f10551U;
            }
        } else if (this.f10579t != null || this.f10578s) {
            if (this.f10532B) {
                this.f10580u = this.f10550T;
            } else {
                this.f10580u = this.f10549S;
            }
        }
        if (this.f10532B) {
            this.f10535E = this.f10534D;
            this.f10572m = this.f10573n;
            this.f10561b = (int) (((this.f10583x * 1.0f) * this.f10554a) / this.f10571l);
        } else {
            this.f10535E = this.f10533C;
            this.f10572m = this.f10571l;
            this.f10561b = (int) (((this.f10583x * 1.0f) * this.f10554a) / this.f10572m);
        }
        if (!TextUtils.isEmpty(this.f10535E)) {
            if (this.f10540J) {
                this.f10555aa = new StaticLayout(this.f10535E, this.f10566g, BGAQRCodeUtil.m33515b(getContext()).x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, true);
            } else {
                this.f10555aa = new StaticLayout(this.f10535E, this.f10566g, this.f10571l - (this.f10556ab * 2), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, true);
            }
        }
        if (this.f10584y != -1.0f) {
            int c = BGAQRCodeUtil.m33515b(getContext()).y - BGAQRCodeUtil.m33511c(getContext());
            int i = this.f10531A;
            if (i == 0) {
                this.f10574o = (int) ((c * this.f10584y) - (this.f10572m / 2));
            } else {
                this.f10574o = i + ((int) (((c - i) * this.f10584y) - (this.f10572m / 2)));
            }
        }
        m33528l();
        postInvalidate();
    }

    public boolean getIsBarcode() {
        return this.f10532B;
    }

    public int getMaskColor() {
        return this.f10567h;
    }

    public void setMaskColor(int i) {
        this.f10567h = i;
        m33527m();
    }

    public int getCornerColor() {
        return this.f10568i;
    }

    public void setCornerColor(int i) {
        this.f10568i = i;
        m33527m();
    }

    public int getCornerLength() {
        return this.f10569j;
    }

    public void setCornerLength(int i) {
        this.f10569j = i;
        m33527m();
    }

    public int getCornerSize() {
        return this.f10570k;
    }

    public void setCornerSize(int i) {
        this.f10570k = i;
        m33527m();
    }

    public int getRectWidth() {
        return this.f10571l;
    }

    public void setRectWidth(int i) {
        this.f10571l = i;
        m33527m();
    }

    public int getRectHeight() {
        return this.f10572m;
    }

    public void setRectHeight(int i) {
        this.f10572m = i;
        m33527m();
    }

    public int getBarcodeRectHeight() {
        return this.f10573n;
    }

    public void setBarcodeRectHeight(int i) {
        this.f10573n = i;
        m33527m();
    }

    public int getTopOffset() {
        return this.f10574o;
    }

    public void setTopOffset(int i) {
        this.f10574o = i;
        m33527m();
    }

    public int getScanLineSize() {
        return this.f10575p;
    }

    public void setScanLineSize(int i) {
        this.f10575p = i;
        m33527m();
    }

    public int getScanLineColor() {
        return this.f10576q;
    }

    public void setScanLineColor(int i) {
        this.f10576q = i;
        m33527m();
    }

    public int getScanLineMargin() {
        return this.f10577r;
    }

    public void setScanLineMargin(int i) {
        this.f10577r = i;
        m33527m();
    }

    /* renamed from: a */
    public boolean m33547a() {
        return this.f10578s;
    }

    public void setShowDefaultScanLineDrawable(boolean z) {
        this.f10578s = z;
        m33527m();
    }

    public Drawable getCustomScanLineDrawable() {
        return this.f10579t;
    }

    public void setCustomScanLineDrawable(Drawable drawable) {
        this.f10579t = drawable;
        m33527m();
    }

    public Bitmap getScanLineBitmap() {
        return this.f10580u;
    }

    public void setScanLineBitmap(Bitmap bitmap) {
        this.f10580u = bitmap;
        m33527m();
    }

    public int getBorderSize() {
        return this.f10581v;
    }

    public void setBorderSize(int i) {
        this.f10581v = i;
        m33527m();
    }

    public int getBorderColor() {
        return this.f10582w;
    }

    public void setBorderColor(int i) {
        this.f10582w = i;
        m33527m();
    }

    public int getAnimTime() {
        return this.f10583x;
    }

    public void setAnimTime(int i) {
        this.f10583x = i;
        m33527m();
    }

    public float getVerticalBias() {
        return this.f10584y;
    }

    public void setVerticalBias(float f) {
        this.f10584y = f;
        m33527m();
    }

    public int getToolbarHeight() {
        return this.f10531A;
    }

    public void setToolbarHeight(int i) {
        this.f10531A = i;
        m33527m();
    }

    public String getQRCodeTipText() {
        return this.f10533C;
    }

    public void setQRCodeTipText(String str) {
        this.f10533C = str;
        m33527m();
    }

    public String getBarCodeTipText() {
        return this.f10534D;
    }

    public void setBarCodeTipText(String str) {
        this.f10534D = str;
        m33527m();
    }

    public String getTipText() {
        return this.f10535E;
    }

    public void setTipText(String str) {
        if (this.f10532B) {
            this.f10534D = str;
        } else {
            this.f10533C = str;
        }
        m33527m();
    }

    public int getTipTextColor() {
        return this.f10537G;
    }

    public void setTipTextColor(int i) {
        this.f10537G = i;
        this.f10566g.setColor(this.f10537G);
        m33527m();
    }

    public int getTipTextSize() {
        return this.f10536F;
    }

    public void setTipTextSize(int i) {
        this.f10536F = i;
        this.f10566g.setTextSize(this.f10536F);
        m33527m();
    }

    /* renamed from: b */
    public boolean m33542b() {
        return this.f10538H;
    }

    public void setTipTextBelowRect(boolean z) {
        this.f10538H = z;
        m33527m();
    }

    public int getTipTextMargin() {
        return this.f10539I;
    }

    public void setTipTextMargin(int i) {
        this.f10539I = i;
        m33527m();
    }

    /* renamed from: c */
    public boolean m33540c() {
        return this.f10540J;
    }

    public void setShowTipTextAsSingleLine(boolean z) {
        this.f10540J = z;
        m33527m();
    }

    /* renamed from: d */
    public boolean m33538d() {
        return this.f10542L;
    }

    public void setShowTipBackground(boolean z) {
        this.f10542L = z;
        m33527m();
    }

    public int getTipBackgroundColor() {
        return this.f10541K;
    }

    public void setTipBackgroundColor(int i) {
        this.f10541K = i;
        m33527m();
    }

    /* renamed from: e */
    public boolean m33536e() {
        return this.f10543M;
    }

    public void setScanLineReverse(boolean z) {
        this.f10543M = z;
        m33527m();
    }

    /* renamed from: f */
    public boolean m33534f() {
        return this.f10544N;
    }

    public void setShowDefaultGridScanLineDrawable(boolean z) {
        this.f10544N = z;
        m33527m();
    }

    public float getHalfCornerSize() {
        return this.f10553W;
    }

    public void setHalfCornerSize(float f) {
        this.f10553W = f;
        m33527m();
    }

    public StaticLayout getTipTextSl() {
        return this.f10555aa;
    }

    public void setTipTextSl(StaticLayout staticLayout) {
        this.f10555aa = staticLayout;
        m33527m();
    }

    public int getTipBackgroundRadius() {
        return this.f10556ab;
    }

    public void setTipBackgroundRadius(int i) {
        this.f10556ab = i;
        m33527m();
    }

    /* renamed from: g */
    public boolean m33533g() {
        return this.f10557ac;
    }

    public void setOnlyDecodeScanBoxArea(boolean z) {
        this.f10557ac = z;
        m33528l();
    }

    /* renamed from: h */
    public boolean m33532h() {
        return this.f10558ad;
    }

    public void setShowLocationPoint(boolean z) {
        this.f10558ad = z;
    }

    /* renamed from: i */
    public boolean m33531i() {
        return this.f10559ae;
    }

    public void setAutoZoom(boolean z) {
        this.f10559ae = z;
    }
}
