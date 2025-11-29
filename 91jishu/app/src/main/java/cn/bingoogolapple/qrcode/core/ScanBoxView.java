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
    private String f13328C;

    /* renamed from: D */
    private String f13329D;

    /* renamed from: H */
    private int f13331H;

    /* renamed from: K */
    private int f13334K;

    /* renamed from: Q */
    private Drawable f13340Q;

    /* renamed from: R */
    private Bitmap f13341R;

    /* renamed from: S */
    private float f13342S;

    /* renamed from: T */
    private float f13343T;

    /* renamed from: U */
    private Bitmap f13344U;

    /* renamed from: V */
    private Bitmap f13345V;

    /* renamed from: W */
    private Bitmap f13346W;

    /* renamed from: a */
    private int f13347a;

    /* renamed from: a0 */
    private Bitmap f13348a0;

    /* renamed from: b */
    private int f13349b;

    /* renamed from: b0 */
    private float f13350b0;

    /* renamed from: c */
    private Rect f13351c;

    /* renamed from: c0 */
    private StaticLayout f13352c0;

    /* renamed from: d */
    private float f13353d;

    /* renamed from: d0 */
    private int f13354d0;

    /* renamed from: e */
    private float f13355e;

    /* renamed from: f */
    private Paint f13357f;

    /* renamed from: g */
    private TextPaint f13359g;

    /* renamed from: h0 */
    private QRCodeView f13362h0;

    /* renamed from: j */
    private int f13364j;

    /* renamed from: k */
    private int f13365k;

    /* renamed from: l */
    private int f13366l;

    /* renamed from: m */
    private int f13367m;

    /* renamed from: n */
    private int f13368n;

    /* renamed from: o */
    private int f13369o;

    /* renamed from: p */
    private int f13370p;

    /* renamed from: v */
    private int f13376v;

    /* renamed from: h */
    private int f13361h = Color.parseColor("#33FFFFFF");

    /* renamed from: i */
    private int f13363i = -1;

    /* renamed from: q */
    private int f13371q = -1;

    /* renamed from: r */
    private int f13372r = 0;

    /* renamed from: s */
    private boolean f13373s = false;

    /* renamed from: t */
    private Drawable f13374t = null;

    /* renamed from: u */
    private Bitmap f13375u = null;

    /* renamed from: w */
    private int f13377w = -1;

    /* renamed from: x */
    private int f13378x = IjkMediaCodecInfo.RANK_MAX;

    /* renamed from: y */
    private float f13379y = -1.0f;

    /* renamed from: z */
    private int f13380z = 1;

    /* renamed from: A */
    private int f13326A = 0;

    /* renamed from: B */
    private boolean f13327B = false;

    /* renamed from: G */
    private String f13330G = null;

    /* renamed from: I */
    private int f13332I = -1;

    /* renamed from: J */
    private boolean f13333J = false;

    /* renamed from: L */
    private boolean f13335L = false;

    /* renamed from: M */
    private int f13336M = Color.parseColor("#22000000");

    /* renamed from: N */
    private boolean f13337N = false;

    /* renamed from: O */
    private boolean f13338O = false;

    /* renamed from: P */
    private boolean f13339P = false;

    /* renamed from: e0 */
    private boolean f13356e0 = false;

    /* renamed from: f0 */
    private boolean f13358f0 = false;

    /* renamed from: g0 */
    private boolean f13360g0 = false;

    public ScanBoxView(Context context) {
        super(context);
        Paint paint = new Paint();
        this.f13357f = paint;
        paint.setAntiAlias(true);
        this.f13364j = C3250a.m14668g(context, 20.0f);
        this.f13365k = C3250a.m14668g(context, 3.0f);
        this.f13370p = C3250a.m14668g(context, 1.0f);
        this.f13369o = C3250a.m14668g(context, 90.0f);
        this.f13366l = C3250a.m14668g(context, 200.0f);
        this.f13368n = C3250a.m14668g(context, 140.0f);
        this.f13376v = C3250a.m14668g(context, 1.0f);
        this.f13347a = C3250a.m14668g(context, 2.0f);
        this.f13331H = C3250a.m14659p(context, 14.0f);
        this.f13334K = C3250a.m14668g(context, 20.0f);
        TextPaint textPaint = new TextPaint();
        this.f13359g = textPaint;
        textPaint.setAntiAlias(true);
        this.f13354d0 = C3250a.m14668g(context, 4.0f);
    }

    /* renamed from: a */
    private void m14690a() {
        Drawable drawable = this.f13340Q;
        if (drawable != null) {
            this.f13346W = ((BitmapDrawable) drawable).getBitmap();
        }
        if (this.f13346W == null) {
            Bitmap decodeResource = BitmapFactory.decodeResource(getResources(), C3255f.f13393a);
            this.f13346W = decodeResource;
            this.f13346W = C3250a.m14661n(decodeResource, this.f13371q);
        }
        Bitmap m14674a = C3250a.m14674a(this.f13346W, 90);
        this.f13348a0 = m14674a;
        Bitmap m14674a2 = C3250a.m14674a(m14674a, 90);
        this.f13348a0 = m14674a2;
        this.f13348a0 = C3250a.m14674a(m14674a2, 90);
        Drawable drawable2 = this.f13374t;
        if (drawable2 != null) {
            this.f13344U = ((BitmapDrawable) drawable2).getBitmap();
        }
        if (this.f13344U == null) {
            Bitmap decodeResource2 = BitmapFactory.decodeResource(getResources(), C3255f.f13394b);
            this.f13344U = decodeResource2;
            this.f13344U = C3250a.m14661n(decodeResource2, this.f13371q);
        }
        this.f13345V = C3250a.m14674a(this.f13344U, 90);
        this.f13369o += this.f13326A;
        this.f13350b0 = (this.f13365k * 1.0f) / 2.0f;
        this.f13359g.setTextSize(this.f13331H);
        this.f13359g.setColor(this.f13332I);
        setIsBarcode(this.f13327B);
    }

    /* renamed from: b */
    private void m14689b() {
        int width = (getWidth() - this.f13366l) / 2;
        int i = this.f13369o;
        Rect rect = new Rect(width, i, this.f13366l + width, this.f13367m + i);
        this.f13351c = rect;
        if (this.f13327B) {
            float f = rect.left + this.f13350b0 + 0.5f;
            this.f13355e = f;
            this.f13343T = f;
        } else {
            float f2 = rect.top + this.f13350b0 + 0.5f;
            this.f13353d = f2;
            this.f13342S = f2;
        }
        if (this.f13362h0 == null || !m14679l()) {
            return;
        }
        this.f13362h0.m14701n(new Rect(this.f13351c));
    }

    /* renamed from: c */
    private void m14688c(Canvas canvas) {
        if (this.f13376v > 0) {
            this.f13357f.setStyle(Paint.Style.STROKE);
            this.f13357f.setColor(this.f13377w);
            this.f13357f.setStrokeWidth(this.f13376v);
            canvas.drawRect(this.f13351c, this.f13357f);
        }
    }

    /* renamed from: d */
    private void m14687d(Canvas canvas) {
        if (this.f13350b0 > 0.0f) {
            this.f13357f.setStyle(Paint.Style.STROKE);
            this.f13357f.setColor(this.f13363i);
            this.f13357f.setStrokeWidth(this.f13365k);
            int i = this.f13380z;
            if (i == 1) {
                Rect rect = this.f13351c;
                int i2 = rect.left;
                float f = this.f13350b0;
                int i3 = rect.top;
                canvas.drawLine(i2 - f, i3, (i2 - f) + this.f13364j, i3, this.f13357f);
                Rect rect2 = this.f13351c;
                int i4 = rect2.left;
                int i5 = rect2.top;
                float f2 = this.f13350b0;
                canvas.drawLine(i4, i5 - f2, i4, (i5 - f2) + this.f13364j, this.f13357f);
                Rect rect3 = this.f13351c;
                int i6 = rect3.right;
                float f3 = this.f13350b0;
                int i7 = rect3.top;
                canvas.drawLine(i6 + f3, i7, (i6 + f3) - this.f13364j, i7, this.f13357f);
                Rect rect4 = this.f13351c;
                int i8 = rect4.right;
                int i9 = rect4.top;
                float f4 = this.f13350b0;
                canvas.drawLine(i8, i9 - f4, i8, (i9 - f4) + this.f13364j, this.f13357f);
                Rect rect5 = this.f13351c;
                int i10 = rect5.left;
                float f5 = this.f13350b0;
                int i11 = rect5.bottom;
                canvas.drawLine(i10 - f5, i11, (i10 - f5) + this.f13364j, i11, this.f13357f);
                Rect rect6 = this.f13351c;
                int i12 = rect6.left;
                int i13 = rect6.bottom;
                float f6 = this.f13350b0;
                canvas.drawLine(i12, i13 + f6, i12, (i13 + f6) - this.f13364j, this.f13357f);
                Rect rect7 = this.f13351c;
                int i14 = rect7.right;
                float f7 = this.f13350b0;
                int i15 = rect7.bottom;
                canvas.drawLine(i14 + f7, i15, (i14 + f7) - this.f13364j, i15, this.f13357f);
                Rect rect8 = this.f13351c;
                int i16 = rect8.right;
                int i17 = rect8.bottom;
                float f8 = this.f13350b0;
                canvas.drawLine(i16, i17 + f8, i16, (i17 + f8) - this.f13364j, this.f13357f);
            } else if (i != 2) {
            } else {
                Rect rect9 = this.f13351c;
                int i18 = rect9.left;
                int i19 = rect9.top;
                float f9 = this.f13350b0;
                canvas.drawLine(i18, i19 + f9, i18 + this.f13364j, i19 + f9, this.f13357f);
                Rect rect10 = this.f13351c;
                int i20 = rect10.left;
                float f10 = this.f13350b0;
                int i21 = rect10.top;
                canvas.drawLine(i20 + f10, i21, i20 + f10, i21 + this.f13364j, this.f13357f);
                Rect rect11 = this.f13351c;
                int i22 = rect11.right;
                int i23 = rect11.top;
                float f11 = this.f13350b0;
                canvas.drawLine(i22, i23 + f11, i22 - this.f13364j, i23 + f11, this.f13357f);
                Rect rect12 = this.f13351c;
                int i24 = rect12.right;
                float f12 = this.f13350b0;
                int i25 = rect12.top;
                canvas.drawLine(i24 - f12, i25, i24 - f12, i25 + this.f13364j, this.f13357f);
                Rect rect13 = this.f13351c;
                int i26 = rect13.left;
                int i27 = rect13.bottom;
                float f13 = this.f13350b0;
                canvas.drawLine(i26, i27 - f13, i26 + this.f13364j, i27 - f13, this.f13357f);
                Rect rect14 = this.f13351c;
                int i28 = rect14.left;
                float f14 = this.f13350b0;
                int i29 = rect14.bottom;
                canvas.drawLine(i28 + f14, i29, i28 + f14, i29 - this.f13364j, this.f13357f);
                Rect rect15 = this.f13351c;
                int i30 = rect15.right;
                int i31 = rect15.bottom;
                float f15 = this.f13350b0;
                canvas.drawLine(i30, i31 - f15, i30 - this.f13364j, i31 - f15, this.f13357f);
                Rect rect16 = this.f13351c;
                int i32 = rect16.right;
                float f16 = this.f13350b0;
                int i33 = rect16.bottom;
                canvas.drawLine(i32 - f16, i33, i32 - f16, i33 - this.f13364j, this.f13357f);
            }
        }
    }

    /* renamed from: e */
    private void m14686e(Canvas canvas) {
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        if (this.f13361h != 0) {
            this.f13357f.setStyle(Paint.Style.FILL);
            this.f13357f.setColor(this.f13361h);
            float f = width;
            canvas.drawRect(0.0f, 0.0f, f, this.f13351c.top, this.f13357f);
            Rect rect = this.f13351c;
            canvas.drawRect(0.0f, rect.top, rect.left, rect.bottom + 1, this.f13357f);
            Rect rect2 = this.f13351c;
            canvas.drawRect(rect2.right + 1, rect2.top, f, rect2.bottom + 1, this.f13357f);
            canvas.drawRect(0.0f, this.f13351c.bottom + 1, f, height, this.f13357f);
        }
    }

    /* renamed from: f */
    private void m14685f(Canvas canvas) {
        RectF rectF;
        Bitmap bitmap;
        Rect rect = null;
        if (this.f13327B) {
            if (this.f13341R != null) {
                Rect rect2 = this.f13351c;
                float f = this.f13350b0;
                int i = this.f13372r;
                rectF = new RectF(rect2.left + f + 0.5f, rect2.top + f + i, this.f13343T, (rect2.bottom - f) - i);
                rect = new Rect((int) (this.f13341R.getWidth() - rectF.width()), 0, this.f13341R.getWidth(), this.f13341R.getHeight());
                if (rect.left < 0) {
                    rect.left = 0;
                    rectF.left = rectF.right - rect.width();
                }
                bitmap = this.f13341R;
            } else if (this.f13375u == null) {
                this.f13357f.setStyle(Paint.Style.FILL);
                this.f13357f.setColor(this.f13371q);
                float f2 = this.f13355e;
                Rect rect3 = this.f13351c;
                float f3 = this.f13350b0;
                int i2 = this.f13372r;
                canvas.drawRect(f2, rect3.top + f3 + i2, this.f13370p + f2, (rect3.bottom - f3) - i2, this.f13357f);
                return;
            } else {
                float f4 = this.f13355e;
                rectF = new RectF(f4, this.f13351c.top + this.f13350b0 + this.f13372r, this.f13375u.getWidth() + f4, (this.f13351c.bottom - this.f13350b0) - this.f13372r);
                bitmap = this.f13375u;
            }
        } else if (this.f13341R != null) {
            Rect rect4 = this.f13351c;
            float f5 = this.f13350b0;
            int i3 = this.f13372r;
            rectF = new RectF(rect4.left + f5 + i3, rect4.top + f5 + 0.5f, (rect4.right - f5) - i3, this.f13342S);
            rect = new Rect(0, (int) (this.f13341R.getHeight() - rectF.height()), this.f13341R.getWidth(), this.f13341R.getHeight());
            if (rect.top < 0) {
                rect.top = 0;
                rectF.top = rectF.bottom - rect.height();
            }
            bitmap = this.f13341R;
        } else if (this.f13375u == null) {
            this.f13357f.setStyle(Paint.Style.FILL);
            this.f13357f.setColor(this.f13371q);
            Rect rect5 = this.f13351c;
            float f6 = this.f13350b0;
            int i4 = this.f13372r;
            float f7 = this.f13353d;
            canvas.drawRect(rect5.left + f6 + i4, f7, (rect5.right - f6) - i4, f7 + this.f13370p, this.f13357f);
            return;
        } else {
            Rect rect6 = this.f13351c;
            float f8 = this.f13350b0;
            int i5 = this.f13372r;
            float f9 = rect6.left + f8 + i5;
            float f10 = this.f13353d;
            rectF = new RectF(f9, f10, (rect6.right - f8) - i5, this.f13375u.getHeight() + f10);
            bitmap = this.f13375u;
        }
        canvas.drawBitmap(bitmap, rect, rectF, this.f13357f);
    }

    /* renamed from: g */
    private void m14684g(Canvas canvas) {
        float f;
        int height;
        int height2;
        Rect rect;
        Rect rect2;
        if (TextUtils.isEmpty(this.f13330G) || this.f13352c0 == null) {
            return;
        }
        if (this.f13333J) {
            if (this.f13337N) {
                this.f13357f.setColor(this.f13336M);
                this.f13357f.setStyle(Paint.Style.FILL);
                if (this.f13335L) {
                    Rect rect3 = new Rect();
                    TextPaint textPaint = this.f13359g;
                    String str = this.f13330G;
                    textPaint.getTextBounds(str, 0, str.length(), rect3);
                    float width = ((canvas.getWidth() - rect3.width()) / 2) - this.f13354d0;
                    RectF rectF = new RectF(width, (this.f13351c.bottom + this.f13334K) - this.f13354d0, rect3.width() + width + (this.f13354d0 * 2), this.f13351c.bottom + this.f13334K + this.f13352c0.getHeight() + this.f13354d0);
                    int i = this.f13354d0;
                    canvas.drawRoundRect(rectF, i, i, this.f13357f);
                } else {
                    int i2 = this.f13351c.bottom;
                    int i3 = this.f13334K;
                    RectF rectF2 = new RectF(rect2.left, (i2 + i3) - this.f13354d0, rect2.right, i2 + i3 + this.f13352c0.getHeight() + this.f13354d0);
                    int i4 = this.f13354d0;
                    canvas.drawRoundRect(rectF2, i4, i4, this.f13357f);
                }
            }
            canvas.save();
            if (this.f13335L) {
                height2 = this.f13351c.bottom + this.f13334K;
                canvas.translate(0.0f, height2);
            } else {
                Rect rect4 = this.f13351c;
                f = rect4.left + this.f13354d0;
                height = rect4.bottom + this.f13334K;
                canvas.translate(f, height);
            }
        } else {
            if (this.f13337N) {
                this.f13357f.setColor(this.f13336M);
                this.f13357f.setStyle(Paint.Style.FILL);
                if (this.f13335L) {
                    Rect rect5 = new Rect();
                    TextPaint textPaint2 = this.f13359g;
                    String str2 = this.f13330G;
                    textPaint2.getTextBounds(str2, 0, str2.length(), rect5);
                    float width2 = ((canvas.getWidth() - rect5.width()) / 2) - this.f13354d0;
                    int i5 = this.f13354d0;
                    RectF rectF3 = new RectF(width2, ((this.f13351c.top - this.f13334K) - this.f13352c0.getHeight()) - this.f13354d0, rect5.width() + width2 + (i5 * 2), (this.f13351c.top - this.f13334K) + i5);
                    int i6 = this.f13354d0;
                    canvas.drawRoundRect(rectF3, i6, i6, this.f13357f);
                } else {
                    int height3 = (this.f13351c.top - this.f13334K) - this.f13352c0.getHeight();
                    int i7 = this.f13354d0;
                    Rect rect6 = this.f13351c;
                    RectF rectF4 = new RectF(rect.left, height3 - i7, rect6.right, (rect6.top - this.f13334K) + i7);
                    int i8 = this.f13354d0;
                    canvas.drawRoundRect(rectF4, i8, i8, this.f13357f);
                }
            }
            canvas.save();
            if (this.f13335L) {
                height2 = (this.f13351c.top - this.f13334K) - this.f13352c0.getHeight();
                canvas.translate(0.0f, height2);
            } else {
                Rect rect7 = this.f13351c;
                f = rect7.left + this.f13354d0;
                height = (rect7.top - this.f13334K) - this.f13352c0.getHeight();
                canvas.translate(f, height);
            }
        }
        this.f13352c0.draw(canvas);
        canvas.restore();
    }

    /* renamed from: j */
    private void m14681j(int i, TypedArray typedArray) {
        if (i == C3256g.f13402H) {
            this.f13369o = typedArray.getDimensionPixelSize(i, this.f13369o);
        } else if (i == C3256g.f13413j) {
            this.f13365k = typedArray.getDimensionPixelSize(i, this.f13365k);
        } else if (i == C3256g.f13412i) {
            this.f13364j = typedArray.getDimensionPixelSize(i, this.f13364j);
        } else if (i == C3256g.f13396B) {
            this.f13370p = typedArray.getDimensionPixelSize(i, this.f13370p);
        } else if (i == C3256g.f13428y) {
            this.f13366l = typedArray.getDimensionPixelSize(i, this.f13366l);
        } else if (i == C3256g.f13426w) {
            this.f13361h = typedArray.getColor(i, this.f13361h);
        } else if (i == C3256g.f13410g) {
            this.f13363i = typedArray.getColor(i, this.f13363i);
        } else if (i == C3256g.f13429z) {
            this.f13371q = typedArray.getColor(i, this.f13371q);
        } else if (i == C3256g.f13395A) {
            this.f13372r = typedArray.getDimensionPixelSize(i, this.f13372r);
        } else if (i == C3256g.f13421r) {
            this.f13373s = typedArray.getBoolean(i, this.f13373s);
        } else if (i == C3256g.f13415l) {
            this.f13374t = typedArray.getDrawable(i);
        } else if (i == C3256g.f13409f) {
            this.f13376v = typedArray.getDimensionPixelSize(i, this.f13376v);
        } else if (i == C3256g.f13408e) {
            this.f13377w = typedArray.getColor(i, this.f13377w);
        } else if (i == C3256g.f13405b) {
            this.f13378x = typedArray.getInteger(i, this.f13378x);
        } else if (i == C3256g.f13403I) {
            this.f13379y = typedArray.getFloat(i, this.f13379y);
        } else if (i == C3256g.f13411h) {
            this.f13380z = typedArray.getInteger(i, this.f13380z);
        } else if (i == C3256g.f13401G) {
            this.f13326A = typedArray.getDimensionPixelSize(i, this.f13326A);
        } else if (i == C3256g.f13407d) {
            this.f13368n = typedArray.getDimensionPixelSize(i, this.f13368n);
        } else if (i == C3256g.f13417n) {
            this.f13327B = typedArray.getBoolean(i, this.f13327B);
        } else if (i == C3256g.f13406c) {
            this.f13329D = typedArray.getString(i);
        } else if (i == C3256g.f13427x) {
            this.f13328C = typedArray.getString(i);
        } else if (i == C3256g.f13400F) {
            this.f13331H = typedArray.getDimensionPixelSize(i, this.f13331H);
        } else if (i == C3256g.f13398D) {
            this.f13332I = typedArray.getColor(i, this.f13332I);
        } else if (i == C3256g.f13425v) {
            this.f13333J = typedArray.getBoolean(i, this.f13333J);
        } else if (i == C3256g.f13399E) {
            this.f13334K = typedArray.getDimensionPixelSize(i, this.f13334K);
        } else if (i == C3256g.f13424u) {
            this.f13335L = typedArray.getBoolean(i, this.f13335L);
        } else if (i == C3256g.f13423t) {
            this.f13337N = typedArray.getBoolean(i, this.f13337N);
        } else if (i == C3256g.f13397C) {
            this.f13336M = typedArray.getColor(i, this.f13336M);
        } else if (i == C3256g.f13419p) {
            this.f13338O = typedArray.getBoolean(i, this.f13338O);
        } else if (i == C3256g.f13420q) {
            this.f13339P = typedArray.getBoolean(i, this.f13339P);
        } else if (i == C3256g.f13414k) {
            this.f13340Q = typedArray.getDrawable(i);
        } else if (i == C3256g.f13418o) {
            this.f13356e0 = typedArray.getBoolean(i, this.f13356e0);
        } else if (i == C3256g.f13422s) {
            this.f13358f0 = typedArray.getBoolean(i, this.f13358f0);
        } else if (i != C3256g.f13416m) {
        } else {
            this.f13360g0 = typedArray.getBoolean(i, this.f13360g0);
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
    private void m14677n() {
        if (this.f13327B) {
            if (this.f13341R == null) {
                this.f13355e += this.f13347a;
                int i = this.f13370p;
                Bitmap bitmap = this.f13375u;
                if (bitmap != null) {
                    i = bitmap.getWidth();
                }
                if (this.f13338O) {
                    float f = this.f13355e;
                    Rect rect = this.f13351c;
                    float f2 = this.f13350b0;
                    if (i + f <= rect.right - f2) {
                    }
                    this.f13347a = -this.f13347a;
                } else {
                    float f3 = this.f13355e + i;
                    Rect rect2 = this.f13351c;
                    float f4 = this.f13350b0;
                    if (f3 > rect2.right - f4) {
                        this.f13355e = rect2.left + f4 + 0.5f;
                    }
                }
            } else {
                float f5 = this.f13343T + this.f13347a;
                this.f13343T = f5;
                Rect rect3 = this.f13351c;
                float f6 = this.f13350b0;
                if (f5 > rect3.right - f6) {
                    this.f13343T = rect3.left + f6 + 0.5f;
                }
            }
        } else if (this.f13341R == null) {
            this.f13353d += this.f13347a;
            int i2 = this.f13370p;
            Bitmap bitmap2 = this.f13375u;
            if (bitmap2 != null) {
                i2 = bitmap2.getHeight();
            }
            if (this.f13338O) {
                float f7 = this.f13353d;
                Rect rect4 = this.f13351c;
                float f8 = this.f13350b0;
                if (i2 + f7 <= rect4.bottom - f8) {
                }
                this.f13347a = -this.f13347a;
            } else {
                float f9 = this.f13353d + i2;
                Rect rect5 = this.f13351c;
                float f10 = this.f13350b0;
                if (f9 > rect5.bottom - f10) {
                    this.f13353d = rect5.top + f10 + 0.5f;
                }
            }
        } else {
            float f11 = this.f13342S + this.f13347a;
            this.f13342S = f11;
            Rect rect6 = this.f13351c;
            float f12 = this.f13350b0;
            if (f11 > rect6.bottom - f12) {
                this.f13342S = rect6.top + f12 + 0.5f;
            }
        }
        long j = this.f13349b;
        Rect rect7 = this.f13351c;
        postInvalidateDelayed(j, rect7.left, rect7.top, rect7.right, rect7.bottom);
    }

    /* renamed from: o */
    private void m14676o() {
        int i;
        if (this.f13340Q != null || this.f13339P) {
            this.f13341R = this.f13327B ? this.f13348a0 : this.f13346W;
        } else if (this.f13374t != null || this.f13373s) {
            this.f13375u = this.f13327B ? this.f13345V : this.f13344U;
        }
        if (this.f13327B) {
            this.f13330G = this.f13329D;
            this.f13367m = this.f13368n;
            i = (int) (((this.f13378x * 1.0f) * this.f13347a) / this.f13366l);
        } else {
            this.f13330G = this.f13328C;
            int i2 = this.f13366l;
            this.f13367m = i2;
            i = (int) (((this.f13378x * 1.0f) * this.f13347a) / i2);
        }
        this.f13349b = i;
        if (!TextUtils.isEmpty(this.f13330G)) {
            this.f13352c0 = this.f13335L ? new StaticLayout(this.f13330G, this.f13359g, C3250a.m14665j(getContext()).x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, true) : new StaticLayout(this.f13330G, this.f13359g, this.f13366l - (this.f13354d0 * 2), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, true);
        }
        if (this.f13379y != -1.0f) {
            int m14664k = C3250a.m14665j(getContext()).y - C3250a.m14664k(getContext());
            int i3 = this.f13326A;
            if (i3 == 0) {
                this.f13369o = (int) ((m14664k * this.f13379y) - (this.f13367m / 2));
            } else {
                this.f13369o = i3 + ((int) (((m14664k - i3) * this.f13379y) - (this.f13367m / 2)));
            }
        }
        m14689b();
        postInvalidate();
    }

    public int getAnimTime() {
        return this.f13378x;
    }

    public String getBarCodeTipText() {
        return this.f13329D;
    }

    public int getBarcodeRectHeight() {
        return this.f13368n;
    }

    public int getBorderColor() {
        return this.f13377w;
    }

    public int getBorderSize() {
        return this.f13376v;
    }

    public int getCornerColor() {
        return this.f13363i;
    }

    public int getCornerLength() {
        return this.f13364j;
    }

    public int getCornerSize() {
        return this.f13365k;
    }

    public Drawable getCustomScanLineDrawable() {
        return this.f13374t;
    }

    public float getHalfCornerSize() {
        return this.f13350b0;
    }

    public boolean getIsBarcode() {
        return this.f13327B;
    }

    public int getMaskColor() {
        return this.f13361h;
    }

    public String getQRCodeTipText() {
        return this.f13328C;
    }

    public int getRectHeight() {
        return this.f13367m;
    }

    public int getRectWidth() {
        return this.f13366l;
    }

    public Bitmap getScanLineBitmap() {
        return this.f13375u;
    }

    public int getScanLineColor() {
        return this.f13371q;
    }

    public int getScanLineMargin() {
        return this.f13372r;
    }

    public int getScanLineSize() {
        return this.f13370p;
    }

    public int getTipBackgroundColor() {
        return this.f13336M;
    }

    public int getTipBackgroundRadius() {
        return this.f13354d0;
    }

    public String getTipText() {
        return this.f13330G;
    }

    public int getTipTextColor() {
        return this.f13332I;
    }

    public int getTipTextMargin() {
        return this.f13334K;
    }

    public int getTipTextSize() {
        return this.f13331H;
    }

    public StaticLayout getTipTextSl() {
        return this.f13352c0;
    }

    public int getToolbarHeight() {
        return this.f13326A;
    }

    public int getTopOffset() {
        return this.f13369o;
    }

    public float getVerticalBias() {
        return this.f13379y;
    }

    /* renamed from: h */
    public Rect m14683h(int i) {
        if (!this.f13356e0 || getVisibility() != 0) {
            return null;
        }
        Rect rect = new Rect(this.f13351c);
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
    public void m14682i(QRCodeView qRCodeView, AttributeSet attributeSet) {
        this.f13362h0 = qRCodeView;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C3256g.f13404a);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            m14681j(obtainStyledAttributes.getIndex(i), obtainStyledAttributes);
        }
        obtainStyledAttributes.recycle();
        m14690a();
    }

    /* renamed from: k */
    public boolean m14680k() {
        return this.f13360g0;
    }

    /* renamed from: l */
    public boolean m14679l() {
        return this.f13356e0;
    }

    /* renamed from: m */
    public boolean m14678m() {
        return this.f13358f0;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f13351c == null) {
            return;
        }
        m14686e(canvas);
        m14688c(canvas);
        m14687d(canvas);
        m14685f(canvas);
        m14684g(canvas);
        m14677n();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m14689b();
    }

    public void setAnimTime(int i) {
        this.f13378x = i;
        m14676o();
    }

    public void setAutoZoom(boolean z) {
        this.f13360g0 = z;
    }

    public void setBarCodeTipText(String str) {
        this.f13329D = str;
        m14676o();
    }

    public void setBarcodeRectHeight(int i) {
        this.f13368n = i;
        m14676o();
    }

    public void setBorderColor(int i) {
        this.f13377w = i;
        m14676o();
    }

    public void setBorderSize(int i) {
        this.f13376v = i;
        m14676o();
    }

    public void setCornerColor(int i) {
        this.f13363i = i;
        m14676o();
    }

    public void setCornerLength(int i) {
        this.f13364j = i;
        m14676o();
    }

    public void setCornerSize(int i) {
        this.f13365k = i;
        m14676o();
    }

    public void setCustomScanLineDrawable(Drawable drawable) {
        this.f13374t = drawable;
        m14676o();
    }

    public void setHalfCornerSize(float f) {
        this.f13350b0 = f;
        m14676o();
    }

    public void setIsBarcode(boolean z) {
        this.f13327B = z;
        m14676o();
    }

    public void setMaskColor(int i) {
        this.f13361h = i;
        m14676o();
    }

    public void setOnlyDecodeScanBoxArea(boolean z) {
        this.f13356e0 = z;
        m14689b();
    }

    public void setQRCodeTipText(String str) {
        this.f13328C = str;
        m14676o();
    }

    public void setRectHeight(int i) {
        this.f13367m = i;
        m14676o();
    }

    public void setRectWidth(int i) {
        this.f13366l = i;
        m14676o();
    }

    public void setScanLineBitmap(Bitmap bitmap) {
        this.f13375u = bitmap;
        m14676o();
    }

    public void setScanLineColor(int i) {
        this.f13371q = i;
        m14676o();
    }

    public void setScanLineMargin(int i) {
        this.f13372r = i;
        m14676o();
    }

    public void setScanLineReverse(boolean z) {
        this.f13338O = z;
        m14676o();
    }

    public void setScanLineSize(int i) {
        this.f13370p = i;
        m14676o();
    }

    /* renamed from: setShowDefaultGridScanLineDrawable */
    public void m14675xc14ad117(boolean z) {
        this.f13339P = z;
        m14676o();
    }

    public void setShowDefaultScanLineDrawable(boolean z) {
        this.f13373s = z;
        m14676o();
    }

    public void setShowLocationPoint(boolean z) {
        this.f13358f0 = z;
    }

    public void setShowTipBackground(boolean z) {
        this.f13337N = z;
        m14676o();
    }

    public void setShowTipTextAsSingleLine(boolean z) {
        this.f13335L = z;
        m14676o();
    }

    public void setTipBackgroundColor(int i) {
        this.f13336M = i;
        m14676o();
    }

    public void setTipBackgroundRadius(int i) {
        this.f13354d0 = i;
        m14676o();
    }

    public void setTipText(String str) {
        if (this.f13327B) {
            this.f13329D = str;
        } else {
            this.f13328C = str;
        }
        m14676o();
    }

    public void setTipTextBelowRect(boolean z) {
        this.f13333J = z;
        m14676o();
    }

    public void setTipTextColor(int i) {
        this.f13332I = i;
        this.f13359g.setColor(i);
        m14676o();
    }

    public void setTipTextMargin(int i) {
        this.f13334K = i;
        m14676o();
    }

    public void setTipTextSize(int i) {
        this.f13331H = i;
        this.f13359g.setTextSize(i);
        m14676o();
    }

    public void setTipTextSl(StaticLayout staticLayout) {
        this.f13352c0 = staticLayout;
        m14676o();
    }

    public void setToolbarHeight(int i) {
        this.f13326A = i;
        m14676o();
    }

    public void setTopOffset(int i) {
        this.f13369o = i;
        m14676o();
    }

    public void setVerticalBias(float f) {
        this.f13379y = f;
        m14676o();
    }
}
