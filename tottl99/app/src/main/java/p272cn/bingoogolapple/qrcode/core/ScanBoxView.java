package p272cn.bingoogolapple.qrcode.core;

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
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: cn.bingoogolapple.qrcode.core.ScanBoxView */
/* loaded from: classes.dex */
public class ScanBoxView extends View {

    /* renamed from: C */
    private String f13322C;

    /* renamed from: D */
    private String f13323D;

    /* renamed from: H */
    private int f13325H;

    /* renamed from: K */
    private int f13328K;

    /* renamed from: Q */
    private Drawable f13334Q;

    /* renamed from: R */
    private Bitmap f13335R;

    /* renamed from: S */
    private float f13336S;

    /* renamed from: T */
    private float f13337T;

    /* renamed from: U */
    private Bitmap f13338U;

    /* renamed from: V */
    private Bitmap f13339V;

    /* renamed from: W */
    private Bitmap f13340W;

    /* renamed from: a */
    private int f13341a;

    /* renamed from: a0 */
    private Bitmap f13342a0;

    /* renamed from: b */
    private int f13343b;

    /* renamed from: b0 */
    private float f13344b0;

    /* renamed from: c */
    private Rect f13345c;

    /* renamed from: c0 */
    private StaticLayout f13346c0;

    /* renamed from: d */
    private float f13347d;

    /* renamed from: d0 */
    private int f13348d0;

    /* renamed from: e */
    private float f13349e;

    /* renamed from: f */
    private Paint f13351f;

    /* renamed from: g */
    private TextPaint f13353g;

    /* renamed from: h0 */
    private QRCodeView f13356h0;

    /* renamed from: j */
    private int f13358j;

    /* renamed from: k */
    private int f13359k;

    /* renamed from: l */
    private int f13360l;

    /* renamed from: m */
    private int f13361m;

    /* renamed from: n */
    private int f13362n;

    /* renamed from: o */
    private int f13363o;

    /* renamed from: p */
    private int f13364p;

    /* renamed from: v */
    private int f13370v;

    /* renamed from: h */
    private int f13355h = Color.parseColor("#33FFFFFF");

    /* renamed from: i */
    private int f13357i = -1;

    /* renamed from: q */
    private int f13365q = -1;

    /* renamed from: r */
    private int f13366r = 0;

    /* renamed from: s */
    private boolean f13367s = false;

    /* renamed from: t */
    private Drawable f13368t = null;

    /* renamed from: u */
    private Bitmap f13369u = null;

    /* renamed from: w */
    private int f13371w = -1;

    /* renamed from: x */
    private int f13372x = IjkMediaCodecInfo.RANK_MAX;

    /* renamed from: y */
    private float f13373y = -1.0f;

    /* renamed from: z */
    private int f13374z = 1;

    /* renamed from: A */
    private int f13320A = 0;

    /* renamed from: B */
    private boolean f13321B = false;

    /* renamed from: G */
    private String f13324G = null;

    /* renamed from: I */
    private int f13326I = -1;

    /* renamed from: J */
    private boolean f13327J = false;

    /* renamed from: L */
    private boolean f13329L = false;

    /* renamed from: M */
    private int f13330M = Color.parseColor("#22000000");

    /* renamed from: N */
    private boolean f13331N = false;

    /* renamed from: O */
    private boolean f13332O = false;

    /* renamed from: P */
    private boolean f13333P = false;

    /* renamed from: e0 */
    private boolean f13350e0 = false;

    /* renamed from: f0 */
    private boolean f13352f0 = false;

    /* renamed from: g0 */
    private boolean f13354g0 = false;

    public ScanBoxView(Context context) {
        super(context);
        Paint paint = new Paint();
        this.f13351f = paint;
        paint.setAntiAlias(true);
        this.f13358j = C3232a.m15126g(context, 20.0f);
        this.f13359k = C3232a.m15126g(context, 3.0f);
        this.f13364p = C3232a.m15126g(context, 1.0f);
        this.f13363o = C3232a.m15126g(context, 90.0f);
        this.f13360l = C3232a.m15126g(context, 200.0f);
        this.f13362n = C3232a.m15126g(context, 140.0f);
        this.f13370v = C3232a.m15126g(context, 1.0f);
        this.f13341a = C3232a.m15126g(context, 2.0f);
        this.f13325H = C3232a.m15135p(context, 14.0f);
        this.f13328K = C3232a.m15126g(context, 20.0f);
        TextPaint textPaint = new TextPaint();
        this.f13353g = textPaint;
        textPaint.setAntiAlias(true);
        this.f13348d0 = C3232a.m15126g(context, 4.0f);
    }

    /* renamed from: a */
    private void m15105a() {
        Drawable drawable = this.f13334Q;
        if (drawable != null) {
            this.f13340W = ((BitmapDrawable) drawable).getBitmap();
        }
        if (this.f13340W == null) {
            Bitmap decodeResource = BitmapFactory.decodeResource(getResources(), C3237f.f13387a);
            this.f13340W = decodeResource;
            this.f13340W = C3232a.m15133n(decodeResource, this.f13365q);
        }
        Bitmap m15120a = C3232a.m15120a(this.f13340W, 90);
        this.f13342a0 = m15120a;
        Bitmap m15120a2 = C3232a.m15120a(m15120a, 90);
        this.f13342a0 = m15120a2;
        this.f13342a0 = C3232a.m15120a(m15120a2, 90);
        Drawable drawable2 = this.f13368t;
        if (drawable2 != null) {
            this.f13338U = ((BitmapDrawable) drawable2).getBitmap();
        }
        if (this.f13338U == null) {
            Bitmap decodeResource2 = BitmapFactory.decodeResource(getResources(), C3237f.f13388b);
            this.f13338U = decodeResource2;
            this.f13338U = C3232a.m15133n(decodeResource2, this.f13365q);
        }
        this.f13339V = C3232a.m15120a(this.f13338U, 90);
        this.f13363o += this.f13320A;
        this.f13344b0 = (this.f13359k * 1.0f) / 2.0f;
        this.f13353g.setTextSize(this.f13325H);
        this.f13353g.setColor(this.f13326I);
        setIsBarcode(this.f13321B);
    }

    /* renamed from: b */
    private void m15106b() {
        int width = (getWidth() - this.f13360l) / 2;
        int i = this.f13363o;
        Rect rect = new Rect(width, i, this.f13360l + width, this.f13361m + i);
        this.f13345c = rect;
        if (this.f13321B) {
            float f = rect.left + this.f13344b0 + 0.5f;
            this.f13349e = f;
            this.f13337T = f;
        } else {
            float f2 = rect.top + this.f13344b0 + 0.5f;
            this.f13347d = f2;
            this.f13336S = f2;
        }
        if (this.f13356h0 == null || !mo10806l()) {
            return;
        }
        this.f13356h0.mo10755n(new Rect(this.f13345c));
    }

    /* renamed from: c */
    private void m15107c(Canvas canvas) {
        if (this.f13370v > 0) {
            this.f13351f.setStyle(Paint.Style.STROKE);
            this.f13351f.setColor(this.f13371w);
            this.f13351f.setStrokeWidth(this.f13370v);
            canvas.drawRect(this.f13345c, this.f13351f);
        }
    }

    /* renamed from: d */
    private void m15108d(Canvas canvas) {
        if (this.f13344b0 > 0.0f) {
            this.f13351f.setStyle(Paint.Style.STROKE);
            this.f13351f.setColor(this.f13357i);
            this.f13351f.setStrokeWidth(this.f13359k);
            int i = this.f13374z;
            if (i == 1) {
                Rect rect = this.f13345c;
                int i2 = rect.left;
                float f = this.f13344b0;
                int i3 = rect.top;
                canvas.drawLine(i2 - f, i3, (i2 - f) + this.f13358j, i3, this.f13351f);
                Rect rect2 = this.f13345c;
                int i4 = rect2.left;
                int i5 = rect2.top;
                float f2 = this.f13344b0;
                canvas.drawLine(i4, i5 - f2, i4, (i5 - f2) + this.f13358j, this.f13351f);
                Rect rect3 = this.f13345c;
                int i6 = rect3.right;
                float f3 = this.f13344b0;
                int i7 = rect3.top;
                canvas.drawLine(i6 + f3, i7, (i6 + f3) - this.f13358j, i7, this.f13351f);
                Rect rect4 = this.f13345c;
                int i8 = rect4.right;
                int i9 = rect4.top;
                float f4 = this.f13344b0;
                canvas.drawLine(i8, i9 - f4, i8, (i9 - f4) + this.f13358j, this.f13351f);
                Rect rect5 = this.f13345c;
                int i10 = rect5.left;
                float f5 = this.f13344b0;
                int i11 = rect5.bottom;
                canvas.drawLine(i10 - f5, i11, (i10 - f5) + this.f13358j, i11, this.f13351f);
                Rect rect6 = this.f13345c;
                int i12 = rect6.left;
                int i13 = rect6.bottom;
                float f6 = this.f13344b0;
                canvas.drawLine(i12, i13 + f6, i12, (i13 + f6) - this.f13358j, this.f13351f);
                Rect rect7 = this.f13345c;
                int i14 = rect7.right;
                float f7 = this.f13344b0;
                int i15 = rect7.bottom;
                canvas.drawLine(i14 + f7, i15, (i14 + f7) - this.f13358j, i15, this.f13351f);
                Rect rect8 = this.f13345c;
                int i16 = rect8.right;
                int i17 = rect8.bottom;
                float f8 = this.f13344b0;
                canvas.drawLine(i16, i17 + f8, i16, (i17 + f8) - this.f13358j, this.f13351f);
            } else if (i != 2) {
            } else {
                Rect rect9 = this.f13345c;
                int i18 = rect9.left;
                int i19 = rect9.top;
                float f9 = this.f13344b0;
                canvas.drawLine(i18, i19 + f9, i18 + this.f13358j, i19 + f9, this.f13351f);
                Rect rect10 = this.f13345c;
                int i20 = rect10.left;
                float f10 = this.f13344b0;
                int i21 = rect10.top;
                canvas.drawLine(i20 + f10, i21, i20 + f10, i21 + this.f13358j, this.f13351f);
                Rect rect11 = this.f13345c;
                int i22 = rect11.right;
                int i23 = rect11.top;
                float f11 = this.f13344b0;
                canvas.drawLine(i22, i23 + f11, i22 - this.f13358j, i23 + f11, this.f13351f);
                Rect rect12 = this.f13345c;
                int i24 = rect12.right;
                float f12 = this.f13344b0;
                int i25 = rect12.top;
                canvas.drawLine(i24 - f12, i25, i24 - f12, i25 + this.f13358j, this.f13351f);
                Rect rect13 = this.f13345c;
                int i26 = rect13.left;
                int i27 = rect13.bottom;
                float f13 = this.f13344b0;
                canvas.drawLine(i26, i27 - f13, i26 + this.f13358j, i27 - f13, this.f13351f);
                Rect rect14 = this.f13345c;
                int i28 = rect14.left;
                float f14 = this.f13344b0;
                int i29 = rect14.bottom;
                canvas.drawLine(i28 + f14, i29, i28 + f14, i29 - this.f13358j, this.f13351f);
                Rect rect15 = this.f13345c;
                int i30 = rect15.right;
                int i31 = rect15.bottom;
                float f15 = this.f13344b0;
                canvas.drawLine(i30, i31 - f15, i30 - this.f13358j, i31 - f15, this.f13351f);
                Rect rect16 = this.f13345c;
                int i32 = rect16.right;
                float f16 = this.f13344b0;
                int i33 = rect16.bottom;
                canvas.drawLine(i32 - f16, i33, i32 - f16, i33 - this.f13358j, this.f13351f);
            }
        }
    }

    /* renamed from: e */
    private void m15109e(Canvas canvas) {
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        if (this.f13355h != 0) {
            this.f13351f.setStyle(Paint.Style.FILL);
            this.f13351f.setColor(this.f13355h);
            float f = width;
            canvas.drawRect(0.0f, 0.0f, f, this.f13345c.top, this.f13351f);
            Rect rect = this.f13345c;
            canvas.drawRect(0.0f, rect.top, rect.left, rect.bottom + 1, this.f13351f);
            Rect rect2 = this.f13345c;
            canvas.drawRect(rect2.right + 1, rect2.top, f, rect2.bottom + 1, this.f13351f);
            canvas.drawRect(0.0f, this.f13345c.bottom + 1, f, height, this.f13351f);
        }
    }

    /* renamed from: f */
    private void m15110f(Canvas canvas) {
        RectF rectF;
        Bitmap bitmap;
        Rect rect = null;
        if (this.f13321B) {
            if (this.f13335R != null) {
                Rect rect2 = this.f13345c;
                float f = this.f13344b0;
                int i = this.f13366r;
                rectF = new RectF(rect2.left + f + 0.5f, rect2.top + f + i, this.f13337T, (rect2.bottom - f) - i);
                rect = new Rect((int) (this.f13335R.getWidth() - rectF.width()), 0, this.f13335R.getWidth(), this.f13335R.getHeight());
                if (rect.left < 0) {
                    rect.left = 0;
                    rectF.left = rectF.right - rect.width();
                }
                bitmap = this.f13335R;
            } else if (this.f13369u == null) {
                this.f13351f.setStyle(Paint.Style.FILL);
                this.f13351f.setColor(this.f13365q);
                float f2 = this.f13349e;
                Rect rect3 = this.f13345c;
                float f3 = this.f13344b0;
                int i2 = this.f13366r;
                canvas.drawRect(f2, rect3.top + f3 + i2, this.f13364p + f2, (rect3.bottom - f3) - i2, this.f13351f);
                return;
            } else {
                float f4 = this.f13349e;
                rectF = new RectF(f4, this.f13345c.top + this.f13344b0 + this.f13366r, this.f13369u.getWidth() + f4, (this.f13345c.bottom - this.f13344b0) - this.f13366r);
                bitmap = this.f13369u;
            }
        } else if (this.f13335R != null) {
            Rect rect4 = this.f13345c;
            float f5 = this.f13344b0;
            int i3 = this.f13366r;
            rectF = new RectF(rect4.left + f5 + i3, rect4.top + f5 + 0.5f, (rect4.right - f5) - i3, this.f13336S);
            rect = new Rect(0, (int) (this.f13335R.getHeight() - rectF.height()), this.f13335R.getWidth(), this.f13335R.getHeight());
            if (rect.top < 0) {
                rect.top = 0;
                rectF.top = rectF.bottom - rect.height();
            }
            bitmap = this.f13335R;
        } else if (this.f13369u == null) {
            this.f13351f.setStyle(Paint.Style.FILL);
            this.f13351f.setColor(this.f13365q);
            Rect rect5 = this.f13345c;
            float f6 = this.f13344b0;
            int i4 = this.f13366r;
            float f7 = this.f13347d;
            canvas.drawRect(rect5.left + f6 + i4, f7, (rect5.right - f6) - i4, f7 + this.f13364p, this.f13351f);
            return;
        } else {
            Rect rect6 = this.f13345c;
            float f8 = this.f13344b0;
            int i5 = this.f13366r;
            float f9 = rect6.left + f8 + i5;
            float f10 = this.f13347d;
            rectF = new RectF(f9, f10, (rect6.right - f8) - i5, this.f13369u.getHeight() + f10);
            bitmap = this.f13369u;
        }
        canvas.drawBitmap(bitmap, rect, rectF, this.f13351f);
    }

    /* renamed from: g */
    private void m15111g(Canvas canvas) {
        float f;
        int height;
        int height2;
        Rect rect;
        Rect rect2;
        if (TextUtils.isEmpty(this.f13324G) || this.f13346c0 == null) {
            return;
        }
        if (this.f13327J) {
            if (this.f13331N) {
                this.f13351f.setColor(this.f13330M);
                this.f13351f.setStyle(Paint.Style.FILL);
                if (this.f13329L) {
                    Rect rect3 = new Rect();
                    TextPaint textPaint = this.f13353g;
                    String str = this.f13324G;
                    textPaint.getTextBounds(str, 0, str.length(), rect3);
                    float width = ((canvas.getWidth() - rect3.width()) / 2) - this.f13348d0;
                    RectF rectF = new RectF(width, (this.f13345c.bottom + this.f13328K) - this.f13348d0, rect3.width() + width + (this.f13348d0 * 2), this.f13345c.bottom + this.f13328K + this.f13346c0.getHeight() + this.f13348d0);
                    int i = this.f13348d0;
                    canvas.drawRoundRect(rectF, i, i, this.f13351f);
                } else {
                    int i2 = this.f13345c.bottom;
                    int i3 = this.f13328K;
                    RectF rectF2 = new RectF(rect2.left, (i2 + i3) - this.f13348d0, rect2.right, i2 + i3 + this.f13346c0.getHeight() + this.f13348d0);
                    int i4 = this.f13348d0;
                    canvas.drawRoundRect(rectF2, i4, i4, this.f13351f);
                }
            }
            canvas.save();
            if (this.f13329L) {
                height2 = this.f13345c.bottom + this.f13328K;
                canvas.translate(0.0f, height2);
            } else {
                Rect rect4 = this.f13345c;
                f = rect4.left + this.f13348d0;
                height = rect4.bottom + this.f13328K;
                canvas.translate(f, height);
            }
        } else {
            if (this.f13331N) {
                this.f13351f.setColor(this.f13330M);
                this.f13351f.setStyle(Paint.Style.FILL);
                if (this.f13329L) {
                    Rect rect5 = new Rect();
                    TextPaint textPaint2 = this.f13353g;
                    String str2 = this.f13324G;
                    textPaint2.getTextBounds(str2, 0, str2.length(), rect5);
                    float width2 = ((canvas.getWidth() - rect5.width()) / 2) - this.f13348d0;
                    int i5 = this.f13348d0;
                    RectF rectF3 = new RectF(width2, ((this.f13345c.top - this.f13328K) - this.f13346c0.getHeight()) - this.f13348d0, rect5.width() + width2 + (i5 * 2), (this.f13345c.top - this.f13328K) + i5);
                    int i6 = this.f13348d0;
                    canvas.drawRoundRect(rectF3, i6, i6, this.f13351f);
                } else {
                    int height3 = (this.f13345c.top - this.f13328K) - this.f13346c0.getHeight();
                    int i7 = this.f13348d0;
                    Rect rect6 = this.f13345c;
                    RectF rectF4 = new RectF(rect.left, height3 - i7, rect6.right, (rect6.top - this.f13328K) + i7);
                    int i8 = this.f13348d0;
                    canvas.drawRoundRect(rectF4, i8, i8, this.f13351f);
                }
            }
            canvas.save();
            if (this.f13329L) {
                height2 = (this.f13345c.top - this.f13328K) - this.f13346c0.getHeight();
                canvas.translate(0.0f, height2);
            } else {
                Rect rect7 = this.f13345c;
                f = rect7.left + this.f13348d0;
                height = (rect7.top - this.f13328K) - this.f13346c0.getHeight();
                canvas.translate(f, height);
            }
        }
        this.f13346c0.draw(canvas);
        canvas.restore();
    }

    /* renamed from: j */
    private void m15112j(int i, TypedArray typedArray) {
        if (i == C3238g.f13396H) {
            this.f13363o = typedArray.getDimensionPixelSize(i, this.f13363o);
        } else if (i == C3238g.f13407j) {
            this.f13359k = typedArray.getDimensionPixelSize(i, this.f13359k);
        } else if (i == C3238g.f13406i) {
            this.f13358j = typedArray.getDimensionPixelSize(i, this.f13358j);
        } else if (i == C3238g.f13390B) {
            this.f13364p = typedArray.getDimensionPixelSize(i, this.f13364p);
        } else if (i == C3238g.f13422y) {
            this.f13360l = typedArray.getDimensionPixelSize(i, this.f13360l);
        } else if (i == C3238g.f13420w) {
            this.f13355h = typedArray.getColor(i, this.f13355h);
        } else if (i == C3238g.f13404g) {
            this.f13357i = typedArray.getColor(i, this.f13357i);
        } else if (i == C3238g.f13423z) {
            this.f13365q = typedArray.getColor(i, this.f13365q);
        } else if (i == C3238g.f13389A) {
            this.f13366r = typedArray.getDimensionPixelSize(i, this.f13366r);
        } else if (i == C3238g.f13415r) {
            this.f13367s = typedArray.getBoolean(i, this.f13367s);
        } else if (i == C3238g.f13409l) {
            this.f13368t = typedArray.getDrawable(i);
        } else if (i == C3238g.f13403f) {
            this.f13370v = typedArray.getDimensionPixelSize(i, this.f13370v);
        } else if (i == C3238g.f13402e) {
            this.f13371w = typedArray.getColor(i, this.f13371w);
        } else if (i == C3238g.f13399b) {
            this.f13372x = typedArray.getInteger(i, this.f13372x);
        } else if (i == C3238g.f13397I) {
            this.f13373y = typedArray.getFloat(i, this.f13373y);
        } else if (i == C3238g.f13405h) {
            this.f13374z = typedArray.getInteger(i, this.f13374z);
        } else if (i == C3238g.f13395G) {
            this.f13320A = typedArray.getDimensionPixelSize(i, this.f13320A);
        } else if (i == C3238g.f13401d) {
            this.f13362n = typedArray.getDimensionPixelSize(i, this.f13362n);
        } else if (i == C3238g.f13411n) {
            this.f13321B = typedArray.getBoolean(i, this.f13321B);
        } else if (i == C3238g.f13400c) {
            this.f13323D = typedArray.getString(i);
        } else if (i == C3238g.f13421x) {
            this.f13322C = typedArray.getString(i);
        } else if (i == C3238g.f13394F) {
            this.f13325H = typedArray.getDimensionPixelSize(i, this.f13325H);
        } else if (i == C3238g.f13392D) {
            this.f13326I = typedArray.getColor(i, this.f13326I);
        } else if (i == C3238g.f13419v) {
            this.f13327J = typedArray.getBoolean(i, this.f13327J);
        } else if (i == C3238g.f13393E) {
            this.f13328K = typedArray.getDimensionPixelSize(i, this.f13328K);
        } else if (i == C3238g.f13418u) {
            this.f13329L = typedArray.getBoolean(i, this.f13329L);
        } else if (i == C3238g.f13417t) {
            this.f13331N = typedArray.getBoolean(i, this.f13331N);
        } else if (i == C3238g.f13391C) {
            this.f13330M = typedArray.getColor(i, this.f13330M);
        } else if (i == C3238g.f13413p) {
            this.f13332O = typedArray.getBoolean(i, this.f13332O);
        } else if (i == C3238g.f13414q) {
            this.f13333P = typedArray.getBoolean(i, this.f13333P);
        } else if (i == C3238g.f13408k) {
            this.f13334Q = typedArray.getDrawable(i);
        } else if (i == C3238g.f13412o) {
            this.f13350e0 = typedArray.getBoolean(i, this.f13350e0);
        } else if (i == C3238g.f13416s) {
            this.f13352f0 = typedArray.getBoolean(i, this.f13352f0);
        } else if (i != C3238g.f13410m) {
        } else {
            this.f13354g0 = typedArray.getBoolean(i, this.f13354g0);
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
    private void m15113n() {
        if (this.f13321B) {
            if (this.f13335R == null) {
                this.f13349e += this.f13341a;
                int i = this.f13364p;
                Bitmap bitmap = this.f13369u;
                if (bitmap != null) {
                    i = bitmap.getWidth();
                }
                if (this.f13332O) {
                    float f = this.f13349e;
                    Rect rect = this.f13345c;
                    float f2 = this.f13344b0;
                    if (i + f <= rect.right - f2) {
                    }
                    this.f13341a = -this.f13341a;
                } else {
                    float f3 = this.f13349e + i;
                    Rect rect2 = this.f13345c;
                    float f4 = this.f13344b0;
                    if (f3 > rect2.right - f4) {
                        this.f13349e = rect2.left + f4 + 0.5f;
                    }
                }
            } else {
                float f5 = this.f13337T + this.f13341a;
                this.f13337T = f5;
                Rect rect3 = this.f13345c;
                float f6 = this.f13344b0;
                if (f5 > rect3.right - f6) {
                    this.f13337T = rect3.left + f6 + 0.5f;
                }
            }
        } else if (this.f13335R == null) {
            this.f13347d += this.f13341a;
            int i2 = this.f13364p;
            Bitmap bitmap2 = this.f13369u;
            if (bitmap2 != null) {
                i2 = bitmap2.getHeight();
            }
            if (this.f13332O) {
                float f7 = this.f13347d;
                Rect rect4 = this.f13345c;
                float f8 = this.f13344b0;
                if (i2 + f7 <= rect4.bottom - f8) {
                }
                this.f13341a = -this.f13341a;
            } else {
                float f9 = this.f13347d + i2;
                Rect rect5 = this.f13345c;
                float f10 = this.f13344b0;
                if (f9 > rect5.bottom - f10) {
                    this.f13347d = rect5.top + f10 + 0.5f;
                }
            }
        } else {
            float f11 = this.f13336S + this.f13341a;
            this.f13336S = f11;
            Rect rect6 = this.f13345c;
            float f12 = this.f13344b0;
            if (f11 > rect6.bottom - f12) {
                this.f13336S = rect6.top + f12 + 0.5f;
            }
        }
        long j = this.f13343b;
        Rect rect7 = this.f13345c;
        postInvalidateDelayed(j, rect7.left, rect7.top, rect7.right, rect7.bottom);
    }

    /* renamed from: o */
    private void m15114o() {
        int i;
        if (this.f13334Q != null || this.f13333P) {
            this.f13335R = this.f13321B ? this.f13342a0 : this.f13340W;
        } else if (this.f13368t != null || this.f13367s) {
            this.f13369u = this.f13321B ? this.f13339V : this.f13338U;
        }
        if (this.f13321B) {
            this.f13324G = this.f13323D;
            this.f13361m = this.f13362n;
            i = (int) (((this.f13372x * 1.0f) * this.f13341a) / this.f13360l);
        } else {
            this.f13324G = this.f13322C;
            int i2 = this.f13360l;
            this.f13361m = i2;
            i = (int) (((this.f13372x * 1.0f) * this.f13341a) / i2);
        }
        this.f13343b = i;
        if (!TextUtils.isEmpty(this.f13324G)) {
            this.f13346c0 = this.f13329L ? new StaticLayout(this.f13324G, this.f13353g, C3232a.m15129j(getContext()).x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, true) : new StaticLayout(this.f13324G, this.f13353g, this.f13360l - (this.f13348d0 * 2), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, true);
        }
        if (this.f13373y != -1.0f) {
            int m15130k = C3232a.m15129j(getContext()).y - C3232a.m15130k(getContext());
            int i3 = this.f13320A;
            if (i3 == 0) {
                this.f13363o = (int) ((m15130k * this.f13373y) - (this.f13361m / 2));
            } else {
                this.f13363o = i3 + ((int) (((m15130k - i3) * this.f13373y) - (this.f13361m / 2)));
            }
        }
        m15106b();
        postInvalidate();
    }

    public int getAnimTime() {
        return this.f13372x;
    }

    public String getBarCodeTipText() {
        return this.f13323D;
    }

    public int getBarcodeRectHeight() {
        return this.f13362n;
    }

    public int getBorderColor() {
        return this.f13371w;
    }

    public int getBorderSize() {
        return this.f13370v;
    }

    public int getCornerColor() {
        return this.f13357i;
    }

    public int getCornerLength() {
        return this.f13358j;
    }

    public int getCornerSize() {
        return this.f13359k;
    }

    public Drawable getCustomScanLineDrawable() {
        return this.f13368t;
    }

    public float getHalfCornerSize() {
        return this.f13344b0;
    }

    public boolean getIsBarcode() {
        return this.f13321B;
    }

    public int getMaskColor() {
        return this.f13355h;
    }

    public String getQRCodeTipText() {
        return this.f13322C;
    }

    public int getRectHeight() {
        return this.f13361m;
    }

    public int getRectWidth() {
        return this.f13360l;
    }

    public Bitmap getScanLineBitmap() {
        return this.f13369u;
    }

    public int getScanLineColor() {
        return this.f13365q;
    }

    public int getScanLineMargin() {
        return this.f13366r;
    }

    public int getScanLineSize() {
        return this.f13364p;
    }

    public int getTipBackgroundColor() {
        return this.f13330M;
    }

    public int getTipBackgroundRadius() {
        return this.f13348d0;
    }

    public String getTipText() {
        return this.f13324G;
    }

    public int getTipTextColor() {
        return this.f13326I;
    }

    public int getTipTextMargin() {
        return this.f13328K;
    }

    public int getTipTextSize() {
        return this.f13325H;
    }

    public StaticLayout getTipTextSl() {
        return this.f13346c0;
    }

    public int getToolbarHeight() {
        return this.f13320A;
    }

    public int getTopOffset() {
        return this.f13363o;
    }

    public float getVerticalBias() {
        return this.f13373y;
    }

    /* renamed from: h */
    public Rect mo10803h(int i) {
        if (!this.f13350e0 || getVisibility() != 0) {
            return null;
        }
        Rect rect = new Rect(this.f13345c);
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
    public void mo10804i(QRCodeView qRCodeView, AttributeSet attributeSet) {
        this.f13356h0 = qRCodeView;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C3238g.f13398a);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            m15112j(obtainStyledAttributes.getIndex(i), obtainStyledAttributes);
        }
        obtainStyledAttributes.recycle();
        m15105a();
    }

    /* renamed from: k */
    public boolean mo10805k() {
        return this.f13354g0;
    }

    /* renamed from: l */
    public boolean mo10806l() {
        return this.f13350e0;
    }

    /* renamed from: m */
    public boolean mo10807m() {
        return this.f13352f0;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f13345c == null) {
            return;
        }
        m15109e(canvas);
        m15107c(canvas);
        m15108d(canvas);
        m15110f(canvas);
        m15111g(canvas);
        m15113n();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m15106b();
    }

    public void setAnimTime(int i) {
        this.f13372x = i;
        m15114o();
    }

    public void setAutoZoom(boolean z) {
        this.f13354g0 = z;
    }

    public void setBarCodeTipText(String str) {
        this.f13323D = str;
        m15114o();
    }

    public void setBarcodeRectHeight(int i) {
        this.f13362n = i;
        m15114o();
    }

    public void setBorderColor(int i) {
        this.f13371w = i;
        m15114o();
    }

    public void setBorderSize(int i) {
        this.f13370v = i;
        m15114o();
    }

    public void setCornerColor(int i) {
        this.f13357i = i;
        m15114o();
    }

    public void setCornerLength(int i) {
        this.f13358j = i;
        m15114o();
    }

    public void setCornerSize(int i) {
        this.f13359k = i;
        m15114o();
    }

    public void setCustomScanLineDrawable(Drawable drawable) {
        this.f13368t = drawable;
        m15114o();
    }

    public void setHalfCornerSize(float f) {
        this.f13344b0 = f;
        m15114o();
    }

    public void setIsBarcode(boolean z) {
        this.f13321B = z;
        m15114o();
    }

    public void setMaskColor(int i) {
        this.f13355h = i;
        m15114o();
    }

    public void setOnlyDecodeScanBoxArea(boolean z) {
        this.f13350e0 = z;
        m15106b();
    }

    public void setQRCodeTipText(String str) {
        this.f13322C = str;
        m15114o();
    }

    public void setRectHeight(int i) {
        this.f13361m = i;
        m15114o();
    }

    public void setRectWidth(int i) {
        this.f13360l = i;
        m15114o();
    }

    public void setScanLineBitmap(Bitmap bitmap) {
        this.f13369u = bitmap;
        m15114o();
    }

    public void setScanLineColor(int i) {
        this.f13365q = i;
        m15114o();
    }

    public void setScanLineMargin(int i) {
        this.f13366r = i;
        m15114o();
    }

    public void setScanLineReverse(boolean z) {
        this.f13332O = z;
        m15114o();
    }

    public void setScanLineSize(int i) {
        this.f13364p = i;
        m15114o();
    }

    /* renamed from: setShowDefaultGridScanLineDrawable */
    public void m32993xc14ad117(boolean z) {
        this.f13333P = z;
        m15114o();
    }

    public void setShowDefaultScanLineDrawable(boolean z) {
        this.f13367s = z;
        m15114o();
    }

    public void setShowLocationPoint(boolean z) {
        this.f13352f0 = z;
    }

    public void setShowTipBackground(boolean z) {
        this.f13331N = z;
        m15114o();
    }

    public void setShowTipTextAsSingleLine(boolean z) {
        this.f13329L = z;
        m15114o();
    }

    public void setTipBackgroundColor(int i) {
        this.f13330M = i;
        m15114o();
    }

    public void setTipBackgroundRadius(int i) {
        this.f13348d0 = i;
        m15114o();
    }

    public void setTipText(String str) {
        if (this.f13321B) {
            this.f13323D = str;
        } else {
            this.f13322C = str;
        }
        m15114o();
    }

    public void setTipTextBelowRect(boolean z) {
        this.f13327J = z;
        m15114o();
    }

    public void setTipTextColor(int i) {
        this.f13326I = i;
        this.f13353g.setColor(i);
        m15114o();
    }

    public void setTipTextMargin(int i) {
        this.f13328K = i;
        m15114o();
    }

    public void setTipTextSize(int i) {
        this.f13325H = i;
        this.f13353g.setTextSize(i);
        m15114o();
    }

    public void setTipTextSl(StaticLayout staticLayout) {
        this.f13346c0 = staticLayout;
        m15114o();
    }

    public void setToolbarHeight(int i) {
        this.f13320A = i;
        m15114o();
    }

    public void setTopOffset(int i) {
        this.f13363o = i;
        m15114o();
    }

    public void setVerticalBias(float f) {
        this.f13373y = f;
        m15114o();
    }
}
