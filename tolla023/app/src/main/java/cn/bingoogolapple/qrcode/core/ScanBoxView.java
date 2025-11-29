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
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class ScanBoxView extends View {

    /* renamed from: C */
    private String f13470C;

    /* renamed from: D */
    private String f13471D;

    /* renamed from: H */
    private int f13473H;

    /* renamed from: K */
    private int f13476K;

    /* renamed from: Q */
    private Drawable f13482Q;

    /* renamed from: R */
    private Bitmap f13483R;

    /* renamed from: S */
    private float f13484S;

    /* renamed from: T */
    private float f13485T;

    /* renamed from: U */
    private Bitmap f13486U;

    /* renamed from: V */
    private Bitmap f13487V;

    /* renamed from: W */
    private Bitmap f13488W;

    /* renamed from: a */
    private int f13489a;

    /* renamed from: a0 */
    private Bitmap f13490a0;

    /* renamed from: b */
    private int f13491b;

    /* renamed from: b0 */
    private float f13492b0;

    /* renamed from: c */
    private Rect f13493c;

    /* renamed from: c0 */
    private StaticLayout f13494c0;

    /* renamed from: d */
    private float f13495d;

    /* renamed from: d0 */
    private int f13496d0;

    /* renamed from: e */
    private float f13497e;

    /* renamed from: f */
    private Paint f13499f;

    /* renamed from: g */
    private TextPaint f13501g;

    /* renamed from: h0 */
    private QRCodeView f13504h0;

    /* renamed from: j */
    private int f13506j;

    /* renamed from: k */
    private int f13507k;

    /* renamed from: l */
    private int f13508l;

    /* renamed from: m */
    private int f13509m;

    /* renamed from: n */
    private int f13510n;

    /* renamed from: o */
    private int f13511o;

    /* renamed from: p */
    private int f13512p;

    /* renamed from: v */
    private int f13518v;

    /* renamed from: h */
    private int f13503h = Color.parseColor("#33FFFFFF");

    /* renamed from: i */
    private int f13505i = -1;

    /* renamed from: q */
    private int f13513q = -1;

    /* renamed from: r */
    private int f13514r = 0;

    /* renamed from: s */
    private boolean f13515s = false;

    /* renamed from: t */
    private Drawable f13516t = null;

    /* renamed from: u */
    private Bitmap f13517u = null;

    /* renamed from: w */
    private int f13519w = -1;

    /* renamed from: x */
    private int f13520x = IjkMediaCodecInfo.RANK_MAX;

    /* renamed from: y */
    private float f13521y = -1.0f;

    /* renamed from: z */
    private int f13522z = 1;

    /* renamed from: A */
    private int f13468A = 0;

    /* renamed from: B */
    private boolean f13469B = false;

    /* renamed from: G */
    private String f13472G = null;

    /* renamed from: I */
    private int f13474I = -1;

    /* renamed from: J */
    private boolean f13475J = false;

    /* renamed from: L */
    private boolean f13477L = false;

    /* renamed from: M */
    private int f13478M = Color.parseColor("#22000000");

    /* renamed from: N */
    private boolean f13479N = false;

    /* renamed from: O */
    private boolean f13480O = false;

    /* renamed from: P */
    private boolean f13481P = false;

    /* renamed from: e0 */
    private boolean f13498e0 = false;

    /* renamed from: f0 */
    private boolean f13500f0 = false;

    /* renamed from: g0 */
    private boolean f13502g0 = false;

    public ScanBoxView(Context context) {
        super(context);
        Paint paint = new Paint();
        this.f13499f = paint;
        paint.setAntiAlias(true);
        this.f13506j = C3311a.m15605g(context, 20.0f);
        this.f13507k = C3311a.m15605g(context, 3.0f);
        this.f13512p = C3311a.m15605g(context, 1.0f);
        this.f13511o = C3311a.m15605g(context, 90.0f);
        this.f13508l = C3311a.m15605g(context, 200.0f);
        this.f13510n = C3311a.m15605g(context, 140.0f);
        this.f13518v = C3311a.m15605g(context, 1.0f);
        this.f13489a = C3311a.m15605g(context, 2.0f);
        this.f13473H = C3311a.m15596p(context, 14.0f);
        this.f13476K = C3311a.m15605g(context, 20.0f);
        TextPaint textPaint = new TextPaint();
        this.f13501g = textPaint;
        textPaint.setAntiAlias(true);
        this.f13496d0 = C3311a.m15605g(context, 4.0f);
    }

    /* renamed from: a */
    private void m15627a() {
        Drawable drawable = this.f13482Q;
        if (drawable != null) {
            this.f13488W = ((BitmapDrawable) drawable).getBitmap();
        }
        if (this.f13488W == null) {
            Bitmap decodeResource = BitmapFactory.decodeResource(getResources(), C3316f.f13535a);
            this.f13488W = decodeResource;
            this.f13488W = C3311a.m15598n(decodeResource, this.f13513q);
        }
        Bitmap m15611a = C3311a.m15611a(this.f13488W, 90);
        this.f13490a0 = m15611a;
        Bitmap m15611a2 = C3311a.m15611a(m15611a, 90);
        this.f13490a0 = m15611a2;
        this.f13490a0 = C3311a.m15611a(m15611a2, 90);
        Drawable drawable2 = this.f13516t;
        if (drawable2 != null) {
            this.f13486U = ((BitmapDrawable) drawable2).getBitmap();
        }
        if (this.f13486U == null) {
            Bitmap decodeResource2 = BitmapFactory.decodeResource(getResources(), C3316f.f13536b);
            this.f13486U = decodeResource2;
            this.f13486U = C3311a.m15598n(decodeResource2, this.f13513q);
        }
        this.f13487V = C3311a.m15611a(this.f13486U, 90);
        this.f13511o += this.f13468A;
        this.f13492b0 = (this.f13507k * 1.0f) / 2.0f;
        this.f13501g.setTextSize(this.f13473H);
        this.f13501g.setColor(this.f13474I);
        setIsBarcode(this.f13469B);
    }

    /* renamed from: b */
    private void m15626b() {
        int width = (getWidth() - this.f13508l) / 2;
        int i = this.f13511o;
        Rect rect = new Rect(width, i, this.f13508l + width, this.f13509m + i);
        this.f13493c = rect;
        if (this.f13469B) {
            float f = rect.left + this.f13492b0 + 0.5f;
            this.f13497e = f;
            this.f13485T = f;
        } else {
            float f2 = rect.top + this.f13492b0 + 0.5f;
            this.f13495d = f2;
            this.f13484S = f2;
        }
        if (this.f13504h0 == null || !m15616l()) {
            return;
        }
        this.f13504h0.m15638n(new Rect(this.f13493c));
    }

    /* renamed from: c */
    private void m15625c(Canvas canvas) {
        if (this.f13518v > 0) {
            this.f13499f.setStyle(Paint.Style.STROKE);
            this.f13499f.setColor(this.f13519w);
            this.f13499f.setStrokeWidth(this.f13518v);
            canvas.drawRect(this.f13493c, this.f13499f);
        }
    }

    /* renamed from: d */
    private void m15624d(Canvas canvas) {
        if (this.f13492b0 > 0.0f) {
            this.f13499f.setStyle(Paint.Style.STROKE);
            this.f13499f.setColor(this.f13505i);
            this.f13499f.setStrokeWidth(this.f13507k);
            int i = this.f13522z;
            if (i == 1) {
                Rect rect = this.f13493c;
                int i2 = rect.left;
                float f = this.f13492b0;
                int i3 = rect.top;
                canvas.drawLine(i2 - f, i3, (i2 - f) + this.f13506j, i3, this.f13499f);
                Rect rect2 = this.f13493c;
                int i4 = rect2.left;
                int i5 = rect2.top;
                float f2 = this.f13492b0;
                canvas.drawLine(i4, i5 - f2, i4, (i5 - f2) + this.f13506j, this.f13499f);
                Rect rect3 = this.f13493c;
                int i6 = rect3.right;
                float f3 = this.f13492b0;
                int i7 = rect3.top;
                canvas.drawLine(i6 + f3, i7, (i6 + f3) - this.f13506j, i7, this.f13499f);
                Rect rect4 = this.f13493c;
                int i8 = rect4.right;
                int i9 = rect4.top;
                float f4 = this.f13492b0;
                canvas.drawLine(i8, i9 - f4, i8, (i9 - f4) + this.f13506j, this.f13499f);
                Rect rect5 = this.f13493c;
                int i10 = rect5.left;
                float f5 = this.f13492b0;
                int i11 = rect5.bottom;
                canvas.drawLine(i10 - f5, i11, (i10 - f5) + this.f13506j, i11, this.f13499f);
                Rect rect6 = this.f13493c;
                int i12 = rect6.left;
                int i13 = rect6.bottom;
                float f6 = this.f13492b0;
                canvas.drawLine(i12, i13 + f6, i12, (i13 + f6) - this.f13506j, this.f13499f);
                Rect rect7 = this.f13493c;
                int i14 = rect7.right;
                float f7 = this.f13492b0;
                int i15 = rect7.bottom;
                canvas.drawLine(i14 + f7, i15, (i14 + f7) - this.f13506j, i15, this.f13499f);
                Rect rect8 = this.f13493c;
                int i16 = rect8.right;
                int i17 = rect8.bottom;
                float f8 = this.f13492b0;
                canvas.drawLine(i16, i17 + f8, i16, (i17 + f8) - this.f13506j, this.f13499f);
            } else if (i != 2) {
            } else {
                Rect rect9 = this.f13493c;
                int i18 = rect9.left;
                int i19 = rect9.top;
                float f9 = this.f13492b0;
                canvas.drawLine(i18, i19 + f9, i18 + this.f13506j, i19 + f9, this.f13499f);
                Rect rect10 = this.f13493c;
                int i20 = rect10.left;
                float f10 = this.f13492b0;
                int i21 = rect10.top;
                canvas.drawLine(i20 + f10, i21, i20 + f10, i21 + this.f13506j, this.f13499f);
                Rect rect11 = this.f13493c;
                int i22 = rect11.right;
                int i23 = rect11.top;
                float f11 = this.f13492b0;
                canvas.drawLine(i22, i23 + f11, i22 - this.f13506j, i23 + f11, this.f13499f);
                Rect rect12 = this.f13493c;
                int i24 = rect12.right;
                float f12 = this.f13492b0;
                int i25 = rect12.top;
                canvas.drawLine(i24 - f12, i25, i24 - f12, i25 + this.f13506j, this.f13499f);
                Rect rect13 = this.f13493c;
                int i26 = rect13.left;
                int i27 = rect13.bottom;
                float f13 = this.f13492b0;
                canvas.drawLine(i26, i27 - f13, i26 + this.f13506j, i27 - f13, this.f13499f);
                Rect rect14 = this.f13493c;
                int i28 = rect14.left;
                float f14 = this.f13492b0;
                int i29 = rect14.bottom;
                canvas.drawLine(i28 + f14, i29, i28 + f14, i29 - this.f13506j, this.f13499f);
                Rect rect15 = this.f13493c;
                int i30 = rect15.right;
                int i31 = rect15.bottom;
                float f15 = this.f13492b0;
                canvas.drawLine(i30, i31 - f15, i30 - this.f13506j, i31 - f15, this.f13499f);
                Rect rect16 = this.f13493c;
                int i32 = rect16.right;
                float f16 = this.f13492b0;
                int i33 = rect16.bottom;
                canvas.drawLine(i32 - f16, i33, i32 - f16, i33 - this.f13506j, this.f13499f);
            }
        }
    }

    /* renamed from: e */
    private void m15623e(Canvas canvas) {
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        if (this.f13503h != 0) {
            this.f13499f.setStyle(Paint.Style.FILL);
            this.f13499f.setColor(this.f13503h);
            float f = width;
            canvas.drawRect(0.0f, 0.0f, f, this.f13493c.top, this.f13499f);
            Rect rect = this.f13493c;
            canvas.drawRect(0.0f, rect.top, rect.left, rect.bottom + 1, this.f13499f);
            Rect rect2 = this.f13493c;
            canvas.drawRect(rect2.right + 1, rect2.top, f, rect2.bottom + 1, this.f13499f);
            canvas.drawRect(0.0f, this.f13493c.bottom + 1, f, height, this.f13499f);
        }
    }

    /* renamed from: f */
    private void m15622f(Canvas canvas) {
        RectF rectF;
        Bitmap bitmap;
        Rect rect = null;
        if (this.f13469B) {
            if (this.f13483R != null) {
                Rect rect2 = this.f13493c;
                float f = this.f13492b0;
                int i = this.f13514r;
                rectF = new RectF(rect2.left + f + 0.5f, rect2.top + f + i, this.f13485T, (rect2.bottom - f) - i);
                rect = new Rect((int) (this.f13483R.getWidth() - rectF.width()), 0, this.f13483R.getWidth(), this.f13483R.getHeight());
                if (rect.left < 0) {
                    rect.left = 0;
                    rectF.left = rectF.right - rect.width();
                }
                bitmap = this.f13483R;
            } else if (this.f13517u == null) {
                this.f13499f.setStyle(Paint.Style.FILL);
                this.f13499f.setColor(this.f13513q);
                float f2 = this.f13497e;
                Rect rect3 = this.f13493c;
                float f3 = this.f13492b0;
                int i2 = this.f13514r;
                canvas.drawRect(f2, rect3.top + f3 + i2, this.f13512p + f2, (rect3.bottom - f3) - i2, this.f13499f);
                return;
            } else {
                float f4 = this.f13497e;
                rectF = new RectF(f4, this.f13493c.top + this.f13492b0 + this.f13514r, this.f13517u.getWidth() + f4, (this.f13493c.bottom - this.f13492b0) - this.f13514r);
                bitmap = this.f13517u;
            }
        } else if (this.f13483R != null) {
            Rect rect4 = this.f13493c;
            float f5 = this.f13492b0;
            int i3 = this.f13514r;
            rectF = new RectF(rect4.left + f5 + i3, rect4.top + f5 + 0.5f, (rect4.right - f5) - i3, this.f13484S);
            rect = new Rect(0, (int) (this.f13483R.getHeight() - rectF.height()), this.f13483R.getWidth(), this.f13483R.getHeight());
            if (rect.top < 0) {
                rect.top = 0;
                rectF.top = rectF.bottom - rect.height();
            }
            bitmap = this.f13483R;
        } else if (this.f13517u == null) {
            this.f13499f.setStyle(Paint.Style.FILL);
            this.f13499f.setColor(this.f13513q);
            Rect rect5 = this.f13493c;
            float f6 = this.f13492b0;
            int i4 = this.f13514r;
            float f7 = this.f13495d;
            canvas.drawRect(rect5.left + f6 + i4, f7, (rect5.right - f6) - i4, f7 + this.f13512p, this.f13499f);
            return;
        } else {
            Rect rect6 = this.f13493c;
            float f8 = this.f13492b0;
            int i5 = this.f13514r;
            float f9 = rect6.left + f8 + i5;
            float f10 = this.f13495d;
            rectF = new RectF(f9, f10, (rect6.right - f8) - i5, this.f13517u.getHeight() + f10);
            bitmap = this.f13517u;
        }
        canvas.drawBitmap(bitmap, rect, rectF, this.f13499f);
    }

    /* renamed from: g */
    private void m15621g(Canvas canvas) {
        float f;
        int height;
        int height2;
        Rect rect;
        Rect rect2;
        if (TextUtils.isEmpty(this.f13472G) || this.f13494c0 == null) {
            return;
        }
        if (this.f13475J) {
            if (this.f13479N) {
                this.f13499f.setColor(this.f13478M);
                this.f13499f.setStyle(Paint.Style.FILL);
                if (this.f13477L) {
                    Rect rect3 = new Rect();
                    TextPaint textPaint = this.f13501g;
                    String str = this.f13472G;
                    textPaint.getTextBounds(str, 0, str.length(), rect3);
                    float width = ((canvas.getWidth() - rect3.width()) / 2) - this.f13496d0;
                    RectF rectF = new RectF(width, (this.f13493c.bottom + this.f13476K) - this.f13496d0, rect3.width() + width + (this.f13496d0 * 2), this.f13493c.bottom + this.f13476K + this.f13494c0.getHeight() + this.f13496d0);
                    int i = this.f13496d0;
                    canvas.drawRoundRect(rectF, i, i, this.f13499f);
                } else {
                    int i2 = this.f13493c.bottom;
                    int i3 = this.f13476K;
                    RectF rectF2 = new RectF(rect2.left, (i2 + i3) - this.f13496d0, rect2.right, i2 + i3 + this.f13494c0.getHeight() + this.f13496d0);
                    int i4 = this.f13496d0;
                    canvas.drawRoundRect(rectF2, i4, i4, this.f13499f);
                }
            }
            canvas.save();
            if (this.f13477L) {
                height2 = this.f13493c.bottom + this.f13476K;
                canvas.translate(0.0f, height2);
            } else {
                Rect rect4 = this.f13493c;
                f = rect4.left + this.f13496d0;
                height = rect4.bottom + this.f13476K;
                canvas.translate(f, height);
            }
        } else {
            if (this.f13479N) {
                this.f13499f.setColor(this.f13478M);
                this.f13499f.setStyle(Paint.Style.FILL);
                if (this.f13477L) {
                    Rect rect5 = new Rect();
                    TextPaint textPaint2 = this.f13501g;
                    String str2 = this.f13472G;
                    textPaint2.getTextBounds(str2, 0, str2.length(), rect5);
                    float width2 = ((canvas.getWidth() - rect5.width()) / 2) - this.f13496d0;
                    int i5 = this.f13496d0;
                    RectF rectF3 = new RectF(width2, ((this.f13493c.top - this.f13476K) - this.f13494c0.getHeight()) - this.f13496d0, rect5.width() + width2 + (i5 * 2), (this.f13493c.top - this.f13476K) + i5);
                    int i6 = this.f13496d0;
                    canvas.drawRoundRect(rectF3, i6, i6, this.f13499f);
                } else {
                    int height3 = (this.f13493c.top - this.f13476K) - this.f13494c0.getHeight();
                    int i7 = this.f13496d0;
                    Rect rect6 = this.f13493c;
                    RectF rectF4 = new RectF(rect.left, height3 - i7, rect6.right, (rect6.top - this.f13476K) + i7);
                    int i8 = this.f13496d0;
                    canvas.drawRoundRect(rectF4, i8, i8, this.f13499f);
                }
            }
            canvas.save();
            if (this.f13477L) {
                height2 = (this.f13493c.top - this.f13476K) - this.f13494c0.getHeight();
                canvas.translate(0.0f, height2);
            } else {
                Rect rect7 = this.f13493c;
                f = rect7.left + this.f13496d0;
                height = (rect7.top - this.f13476K) - this.f13494c0.getHeight();
                canvas.translate(f, height);
            }
        }
        this.f13494c0.draw(canvas);
        canvas.restore();
    }

    /* renamed from: j */
    private void m15618j(int i, TypedArray typedArray) {
        if (i == C3317g.f13544H) {
            this.f13511o = typedArray.getDimensionPixelSize(i, this.f13511o);
        } else if (i == C3317g.f13555j) {
            this.f13507k = typedArray.getDimensionPixelSize(i, this.f13507k);
        } else if (i == C3317g.f13554i) {
            this.f13506j = typedArray.getDimensionPixelSize(i, this.f13506j);
        } else if (i == C3317g.f13538B) {
            this.f13512p = typedArray.getDimensionPixelSize(i, this.f13512p);
        } else if (i == C3317g.f13570y) {
            this.f13508l = typedArray.getDimensionPixelSize(i, this.f13508l);
        } else if (i == C3317g.f13568w) {
            this.f13503h = typedArray.getColor(i, this.f13503h);
        } else if (i == C3317g.f13552g) {
            this.f13505i = typedArray.getColor(i, this.f13505i);
        } else if (i == C3317g.f13571z) {
            this.f13513q = typedArray.getColor(i, this.f13513q);
        } else if (i == C3317g.f13537A) {
            this.f13514r = typedArray.getDimensionPixelSize(i, this.f13514r);
        } else if (i == C3317g.f13563r) {
            this.f13515s = typedArray.getBoolean(i, this.f13515s);
        } else if (i == C3317g.f13557l) {
            this.f13516t = typedArray.getDrawable(i);
        } else if (i == C3317g.f13551f) {
            this.f13518v = typedArray.getDimensionPixelSize(i, this.f13518v);
        } else if (i == C3317g.f13550e) {
            this.f13519w = typedArray.getColor(i, this.f13519w);
        } else if (i == C3317g.f13547b) {
            this.f13520x = typedArray.getInteger(i, this.f13520x);
        } else if (i == C3317g.f13545I) {
            this.f13521y = typedArray.getFloat(i, this.f13521y);
        } else if (i == C3317g.f13553h) {
            this.f13522z = typedArray.getInteger(i, this.f13522z);
        } else if (i == C3317g.f13543G) {
            this.f13468A = typedArray.getDimensionPixelSize(i, this.f13468A);
        } else if (i == C3317g.f13549d) {
            this.f13510n = typedArray.getDimensionPixelSize(i, this.f13510n);
        } else if (i == C3317g.f13559n) {
            this.f13469B = typedArray.getBoolean(i, this.f13469B);
        } else if (i == C3317g.f13548c) {
            this.f13471D = typedArray.getString(i);
        } else if (i == C3317g.f13569x) {
            this.f13470C = typedArray.getString(i);
        } else if (i == C3317g.f13542F) {
            this.f13473H = typedArray.getDimensionPixelSize(i, this.f13473H);
        } else if (i == C3317g.f13540D) {
            this.f13474I = typedArray.getColor(i, this.f13474I);
        } else if (i == C3317g.f13567v) {
            this.f13475J = typedArray.getBoolean(i, this.f13475J);
        } else if (i == C3317g.f13541E) {
            this.f13476K = typedArray.getDimensionPixelSize(i, this.f13476K);
        } else if (i == C3317g.f13566u) {
            this.f13477L = typedArray.getBoolean(i, this.f13477L);
        } else if (i == C3317g.f13565t) {
            this.f13479N = typedArray.getBoolean(i, this.f13479N);
        } else if (i == C3317g.f13539C) {
            this.f13478M = typedArray.getColor(i, this.f13478M);
        } else if (i == C3317g.f13561p) {
            this.f13480O = typedArray.getBoolean(i, this.f13480O);
        } else if (i == C3317g.f13562q) {
            this.f13481P = typedArray.getBoolean(i, this.f13481P);
        } else if (i == C3317g.f13556k) {
            this.f13482Q = typedArray.getDrawable(i);
        } else if (i == C3317g.f13560o) {
            this.f13498e0 = typedArray.getBoolean(i, this.f13498e0);
        } else if (i == C3317g.f13564s) {
            this.f13500f0 = typedArray.getBoolean(i, this.f13500f0);
        } else if (i != C3317g.f13558m) {
        } else {
            this.f13502g0 = typedArray.getBoolean(i, this.f13502g0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
        if (r1 >= (r2.left + r4)) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a4, code lost:
        if (r1 >= (r2.top + r4)) goto L14;
     */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m15614n() {
        if (this.f13469B) {
            if (this.f13483R == null) {
                this.f13497e += this.f13489a;
                int i = this.f13512p;
                Bitmap bitmap = this.f13517u;
                if (bitmap != null) {
                    i = bitmap.getWidth();
                }
                if (this.f13480O) {
                    float f = this.f13497e;
                    Rect rect = this.f13493c;
                    float f2 = this.f13492b0;
                    if (i + f <= rect.right - f2) {
                    }
                    this.f13489a = -this.f13489a;
                } else {
                    float f3 = this.f13497e + i;
                    Rect rect2 = this.f13493c;
                    float f4 = this.f13492b0;
                    if (f3 > rect2.right - f4) {
                        this.f13497e = rect2.left + f4 + 0.5f;
                    }
                }
            } else {
                float f5 = this.f13485T + this.f13489a;
                this.f13485T = f5;
                Rect rect3 = this.f13493c;
                float f6 = this.f13492b0;
                if (f5 > rect3.right - f6) {
                    this.f13485T = rect3.left + f6 + 0.5f;
                }
            }
        } else if (this.f13483R == null) {
            this.f13495d += this.f13489a;
            int i2 = this.f13512p;
            Bitmap bitmap2 = this.f13517u;
            if (bitmap2 != null) {
                i2 = bitmap2.getHeight();
            }
            if (this.f13480O) {
                float f7 = this.f13495d;
                Rect rect4 = this.f13493c;
                float f8 = this.f13492b0;
                if (i2 + f7 <= rect4.bottom - f8) {
                }
                this.f13489a = -this.f13489a;
            } else {
                float f9 = this.f13495d + i2;
                Rect rect5 = this.f13493c;
                float f10 = this.f13492b0;
                if (f9 > rect5.bottom - f10) {
                    this.f13495d = rect5.top + f10 + 0.5f;
                }
            }
        } else {
            float f11 = this.f13484S + this.f13489a;
            this.f13484S = f11;
            Rect rect6 = this.f13493c;
            float f12 = this.f13492b0;
            if (f11 > rect6.bottom - f12) {
                this.f13484S = rect6.top + f12 + 0.5f;
            }
        }
        long j = this.f13491b;
        Rect rect7 = this.f13493c;
        postInvalidateDelayed(j, rect7.left, rect7.top, rect7.right, rect7.bottom);
    }

    /* renamed from: o */
    private void m15613o() {
        int i;
        if (this.f13482Q != null || this.f13481P) {
            this.f13483R = this.f13469B ? this.f13490a0 : this.f13488W;
        } else if (this.f13516t != null || this.f13515s) {
            this.f13517u = this.f13469B ? this.f13487V : this.f13486U;
        }
        if (this.f13469B) {
            this.f13472G = this.f13471D;
            this.f13509m = this.f13510n;
            i = (int) (((this.f13520x * 1.0f) * this.f13489a) / this.f13508l);
        } else {
            this.f13472G = this.f13470C;
            int i2 = this.f13508l;
            this.f13509m = i2;
            i = (int) (((this.f13520x * 1.0f) * this.f13489a) / i2);
        }
        this.f13491b = i;
        if (!TextUtils.isEmpty(this.f13472G)) {
            this.f13494c0 = this.f13477L ? new StaticLayout(this.f13472G, this.f13501g, C3311a.m15602j(getContext()).x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, true) : new StaticLayout(this.f13472G, this.f13501g, this.f13508l - (this.f13496d0 * 2), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, true);
        }
        if (this.f13521y != -1.0f) {
            int m15601k = C3311a.m15602j(getContext()).y - C3311a.m15601k(getContext());
            int i3 = this.f13468A;
            if (i3 == 0) {
                this.f13511o = (int) ((m15601k * this.f13521y) - (this.f13509m / 2));
            } else {
                this.f13511o = i3 + ((int) (((m15601k - i3) * this.f13521y) - (this.f13509m / 2)));
            }
        }
        m15626b();
        postInvalidate();
    }

    public int getAnimTime() {
        return this.f13520x;
    }

    public String getBarCodeTipText() {
        return this.f13471D;
    }

    public int getBarcodeRectHeight() {
        return this.f13510n;
    }

    public int getBorderColor() {
        return this.f13519w;
    }

    public int getBorderSize() {
        return this.f13518v;
    }

    public int getCornerColor() {
        return this.f13505i;
    }

    public int getCornerLength() {
        return this.f13506j;
    }

    public int getCornerSize() {
        return this.f13507k;
    }

    public Drawable getCustomScanLineDrawable() {
        return this.f13516t;
    }

    public float getHalfCornerSize() {
        return this.f13492b0;
    }

    public boolean getIsBarcode() {
        return this.f13469B;
    }

    public int getMaskColor() {
        return this.f13503h;
    }

    public String getQRCodeTipText() {
        return this.f13470C;
    }

    public int getRectHeight() {
        return this.f13509m;
    }

    public int getRectWidth() {
        return this.f13508l;
    }

    public Bitmap getScanLineBitmap() {
        return this.f13517u;
    }

    public int getScanLineColor() {
        return this.f13513q;
    }

    public int getScanLineMargin() {
        return this.f13514r;
    }

    public int getScanLineSize() {
        return this.f13512p;
    }

    public int getTipBackgroundColor() {
        return this.f13478M;
    }

    public int getTipBackgroundRadius() {
        return this.f13496d0;
    }

    public String getTipText() {
        return this.f13472G;
    }

    public int getTipTextColor() {
        return this.f13474I;
    }

    public int getTipTextMargin() {
        return this.f13476K;
    }

    public int getTipTextSize() {
        return this.f13473H;
    }

    public StaticLayout getTipTextSl() {
        return this.f13494c0;
    }

    public int getToolbarHeight() {
        return this.f13468A;
    }

    public int getTopOffset() {
        return this.f13511o;
    }

    public float getVerticalBias() {
        return this.f13521y;
    }

    /* renamed from: h */
    public Rect m15620h(int i) {
        if (!this.f13498e0 || getVisibility() != 0) {
            return null;
        }
        Rect rect = new Rect(this.f13493c);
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void m15619i(QRCodeView qRCodeView, AttributeSet attributeSet) {
        this.f13504h0 = qRCodeView;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C3317g.f13546a);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            m15618j(obtainStyledAttributes.getIndex(i), obtainStyledAttributes);
        }
        obtainStyledAttributes.recycle();
        m15627a();
    }

    /* renamed from: k */
    public boolean m15617k() {
        return this.f13502g0;
    }

    /* renamed from: l */
    public boolean m15616l() {
        return this.f13498e0;
    }

    /* renamed from: m */
    public boolean m15615m() {
        return this.f13500f0;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f13493c == null) {
            return;
        }
        m15623e(canvas);
        m15625c(canvas);
        m15624d(canvas);
        m15622f(canvas);
        m15621g(canvas);
        m15614n();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m15626b();
    }

    public void setAnimTime(int i) {
        this.f13520x = i;
        m15613o();
    }

    public void setAutoZoom(boolean z) {
        this.f13502g0 = z;
    }

    public void setBarCodeTipText(String str) {
        this.f13471D = str;
        m15613o();
    }

    public void setBarcodeRectHeight(int i) {
        this.f13510n = i;
        m15613o();
    }

    public void setBorderColor(int i) {
        this.f13519w = i;
        m15613o();
    }

    public void setBorderSize(int i) {
        this.f13518v = i;
        m15613o();
    }

    public void setCornerColor(int i) {
        this.f13505i = i;
        m15613o();
    }

    public void setCornerLength(int i) {
        this.f13506j = i;
        m15613o();
    }

    public void setCornerSize(int i) {
        this.f13507k = i;
        m15613o();
    }

    public void setCustomScanLineDrawable(Drawable drawable) {
        this.f13516t = drawable;
        m15613o();
    }

    public void setHalfCornerSize(float f) {
        this.f13492b0 = f;
        m15613o();
    }

    public void setIsBarcode(boolean z) {
        this.f13469B = z;
        m15613o();
    }

    public void setMaskColor(int i) {
        this.f13503h = i;
        m15613o();
    }

    public void setOnlyDecodeScanBoxArea(boolean z) {
        this.f13498e0 = z;
        m15626b();
    }

    public void setQRCodeTipText(String str) {
        this.f13470C = str;
        m15613o();
    }

    public void setRectHeight(int i) {
        this.f13509m = i;
        m15613o();
    }

    public void setRectWidth(int i) {
        this.f13508l = i;
        m15613o();
    }

    public void setScanLineBitmap(Bitmap bitmap) {
        this.f13517u = bitmap;
        m15613o();
    }

    public void setScanLineColor(int i) {
        this.f13513q = i;
        m15613o();
    }

    public void setScanLineMargin(int i) {
        this.f13514r = i;
        m15613o();
    }

    public void setScanLineReverse(boolean z) {
        this.f13480O = z;
        m15613o();
    }

    public void setScanLineSize(int i) {
        this.f13512p = i;
        m15613o();
    }

    /* renamed from: setShowDefaultGridScanLineDrawable */
    public void m15612xc14ad117(boolean z) {
        this.f13481P = z;
        m15613o();
    }

    public void setShowDefaultScanLineDrawable(boolean z) {
        this.f13515s = z;
        m15613o();
    }

    public void setShowLocationPoint(boolean z) {
        this.f13500f0 = z;
    }

    public void setShowTipBackground(boolean z) {
        this.f13479N = z;
        m15613o();
    }

    public void setShowTipTextAsSingleLine(boolean z) {
        this.f13477L = z;
        m15613o();
    }

    public void setTipBackgroundColor(int i) {
        this.f13478M = i;
        m15613o();
    }

    public void setTipBackgroundRadius(int i) {
        this.f13496d0 = i;
        m15613o();
    }

    public void setTipText(String str) {
        if (this.f13469B) {
            this.f13471D = str;
        } else {
            this.f13470C = str;
        }
        m15613o();
    }

    public void setTipTextBelowRect(boolean z) {
        this.f13475J = z;
        m15613o();
    }

    public void setTipTextColor(int i) {
        this.f13474I = i;
        this.f13501g.setColor(i);
        m15613o();
    }

    public void setTipTextMargin(int i) {
        this.f13476K = i;
        m15613o();
    }

    public void setTipTextSize(int i) {
        this.f13473H = i;
        this.f13501g.setTextSize(i);
        m15613o();
    }

    public void setTipTextSl(StaticLayout staticLayout) {
        this.f13494c0 = staticLayout;
        m15613o();
    }

    public void setToolbarHeight(int i) {
        this.f13468A = i;
        m15613o();
    }

    public void setTopOffset(int i) {
        this.f13511o = i;
        m15613o();
    }

    public void setVerticalBias(float f) {
        this.f13521y = f;
        m15613o();
    }
}
