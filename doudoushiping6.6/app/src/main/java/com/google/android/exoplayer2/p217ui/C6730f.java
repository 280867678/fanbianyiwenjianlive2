package com.google.android.exoplayer2.p217ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.C6595a;
import com.google.android.exoplayer2.text.C6610b;
import com.google.android.exoplayer2.util.C6812ad;

/* renamed from: com.google.android.exoplayer2.ui.f */
/* loaded from: classes4.dex */
final class C6730f {

    /* renamed from: a */
    private static final String f22096a = "SubtitlePainter";

    /* renamed from: b */
    private static final float f22097b = 0.125f;

    /* renamed from: A */
    private int f22098A;

    /* renamed from: B */
    private int f22099B;

    /* renamed from: C */
    private float f22100C;

    /* renamed from: D */
    private float f22101D;

    /* renamed from: E */
    private float f22102E;

    /* renamed from: F */
    private int f22103F;

    /* renamed from: G */
    private int f22104G;

    /* renamed from: H */
    private int f22105H;

    /* renamed from: I */
    private int f22106I;

    /* renamed from: J */
    private StaticLayout f22107J;

    /* renamed from: K */
    private int f22108K;

    /* renamed from: L */
    private int f22109L;

    /* renamed from: M */
    private int f22110M;

    /* renamed from: N */
    private Rect f22111N;

    /* renamed from: d */
    private final float f22113d;

    /* renamed from: e */
    private final float f22114e;

    /* renamed from: f */
    private final float f22115f;

    /* renamed from: g */
    private final float f22116g;

    /* renamed from: h */
    private final float f22117h;

    /* renamed from: i */
    private final float f22118i;

    /* renamed from: l */
    private CharSequence f22121l;

    /* renamed from: m */
    private Layout.Alignment f22122m;

    /* renamed from: n */
    private Bitmap f22123n;

    /* renamed from: o */
    private float f22124o;

    /* renamed from: p */
    private int f22125p;

    /* renamed from: q */
    private int f22126q;

    /* renamed from: r */
    private float f22127r;

    /* renamed from: s */
    private int f22128s;

    /* renamed from: t */
    private float f22129t;

    /* renamed from: u */
    private float f22130u;

    /* renamed from: v */
    private boolean f22131v;

    /* renamed from: w */
    private boolean f22132w;

    /* renamed from: x */
    private int f22133x;

    /* renamed from: y */
    private int f22134y;

    /* renamed from: z */
    private int f22135z;

    /* renamed from: c */
    private final RectF f22112c = new RectF();

    /* renamed from: j */
    private final TextPaint f22119j = new TextPaint();

    /* renamed from: k */
    private final Paint f22120k = new Paint();

    public C6730f(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{16843287, 16843288}, 0, 0);
        this.f22118i = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f22117h = obtainStyledAttributes.getFloat(1, 1.0f);
        obtainStyledAttributes.recycle();
        float round = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f22113d = round;
        this.f22114e = round;
        this.f22115f = round;
        this.f22116g = round;
        this.f22119j.setAntiAlias(true);
        this.f22119j.setSubpixelText(true);
        this.f22120k.setAntiAlias(true);
        this.f22120k.setStyle(Paint.Style.FILL);
    }

    /* renamed from: a */
    public void m48098a(C6610b bVar, boolean z, boolean z2, C6595a aVar, float f, float f2, float f3, Canvas canvas, int i, int i2, int i3, int i4) {
        boolean z3 = bVar.f21344m == null;
        int i5 = -16777216;
        if (z3) {
            if (!TextUtils.isEmpty(bVar.f21342k)) {
                i5 = (!bVar.f21352u || !z) ? aVar.f21103j : bVar.f21353v;
            } else {
                return;
            }
        }
        if (m48097a(this.f22121l, bVar.f21342k) && C6812ad.m47778a(this.f22122m, bVar.f21343l) && this.f22123n == bVar.f21344m && this.f22124o == bVar.f21345n && this.f22125p == bVar.f21346o && C6812ad.m47778a(Integer.valueOf(this.f22126q), Integer.valueOf(bVar.f21347p)) && this.f22127r == bVar.f21348q && C6812ad.m47778a(Integer.valueOf(this.f22128s), Integer.valueOf(bVar.f21349r)) && this.f22129t == bVar.f21350s && this.f22130u == bVar.f21351t && this.f22131v == z && this.f22132w == z2 && this.f22133x == aVar.f21101h && this.f22134y == aVar.f21102i && this.f22135z == i5 && this.f22099B == aVar.f21104k && this.f22098A == aVar.f21105l && C6812ad.m47778a(this.f22119j.getTypeface(), aVar.f21106m) && this.f22100C == f && this.f22101D == f2 && this.f22102E == f3 && this.f22103F == i && this.f22104G == i2 && this.f22105H == i3 && this.f22106I == i4) {
            m48099a(canvas, z3);
            return;
        }
        this.f22121l = bVar.f21342k;
        this.f22122m = bVar.f21343l;
        this.f22123n = bVar.f21344m;
        this.f22124o = bVar.f21345n;
        this.f22125p = bVar.f21346o;
        this.f22126q = bVar.f21347p;
        this.f22127r = bVar.f21348q;
        this.f22128s = bVar.f21349r;
        this.f22129t = bVar.f21350s;
        this.f22130u = bVar.f21351t;
        this.f22131v = z;
        this.f22132w = z2;
        this.f22133x = aVar.f21101h;
        this.f22134y = aVar.f21102i;
        this.f22135z = i5;
        this.f22099B = aVar.f21104k;
        this.f22098A = aVar.f21105l;
        this.f22119j.setTypeface(aVar.f21106m);
        this.f22100C = f;
        this.f22101D = f2;
        this.f22102E = f3;
        this.f22103F = i;
        this.f22104G = i2;
        this.f22105H = i3;
        this.f22106I = i4;
        if (z3) {
            m48101a();
        } else {
            m48096b();
        }
        m48099a(canvas, z3);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d0 A[LOOP:2: B:29:0x00ce->B:30:0x00d0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0128  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m48101a() {
        /*
            Method dump skipped, instructions count: 432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p217ui.C6730f.m48101a():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m48096b() {
        /*
            r7 = this;
            int r0 = r7.f22105H
            int r1 = r7.f22103F
            int r0 = r0 - r1
            int r2 = r7.f22106I
            int r3 = r7.f22104G
            int r2 = r2 - r3
            float r1 = (float) r1
            float r0 = (float) r0
            float r4 = r7.f22127r
            float r4 = r4 * r0
            float r1 = r1 + r4
            float r3 = (float) r3
            float r2 = (float) r2
            float r4 = r7.f22124o
            float r4 = r4 * r2
            float r3 = r3 + r4
            float r4 = r7.f22129t
            float r0 = r0 * r4
            int r0 = java.lang.Math.round(r0)
            float r4 = r7.f22130u
            r5 = 1
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r5 == 0) goto L2e
            float r2 = r2 * r4
            int r2 = java.lang.Math.round(r2)
            goto L44
        L2e:
            float r2 = (float) r0
            android.graphics.Bitmap r4 = r7.f22123n
            int r4 = r4.getHeight()
            float r4 = (float) r4
            android.graphics.Bitmap r5 = r7.f22123n
            int r5 = r5.getWidth()
            float r5 = (float) r5
            float r4 = r4 / r5
            float r2 = r2 * r4
            int r2 = java.lang.Math.round(r2)
        L44:
            int r4 = r7.f22126q
            r5 = 1
            r6 = 2
            if (r4 != r6) goto L4d
            float r4 = (float) r0
        L4b:
            float r1 = r1 - r4
            goto L53
        L4d:
            if (r4 != r5) goto L53
            int r4 = r0 / 2
            float r4 = (float) r4
            goto L4b
        L53:
            int r1 = java.lang.Math.round(r1)
            int r4 = r7.f22128s
            if (r4 != r6) goto L5e
            float r4 = (float) r2
        L5c:
            float r3 = r3 - r4
            goto L64
        L5e:
            if (r4 != r5) goto L64
            int r4 = r2 / 2
            float r4 = (float) r4
            goto L5c
        L64:
            int r3 = java.lang.Math.round(r3)
            android.graphics.Rect r4 = new android.graphics.Rect
            int r0 = r0 + r1
            int r2 = r2 + r3
            r4.<init>(r1, r3, r0, r2)
            r7.f22111N = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p217ui.C6730f.m48096b():void");
    }

    /* renamed from: a */
    private void m48099a(Canvas canvas, boolean z) {
        if (z) {
            m48100a(canvas);
        } else {
            m48095b(canvas);
        }
    }

    /* renamed from: a */
    private void m48100a(Canvas canvas) {
        StaticLayout staticLayout = this.f22107J;
        if (staticLayout != null) {
            int save = canvas.save();
            canvas.translate(this.f22108K, this.f22109L);
            if (Color.alpha(this.f22135z) > 0) {
                this.f22120k.setColor(this.f22135z);
                canvas.drawRect(-this.f22110M, 0.0f, staticLayout.getWidth() + this.f22110M, staticLayout.getHeight(), this.f22120k);
            }
            if (Color.alpha(this.f22134y) > 0) {
                this.f22120k.setColor(this.f22134y);
                float lineTop = staticLayout.getLineTop(0);
                int lineCount = staticLayout.getLineCount();
                for (int i = 0; i < lineCount; i++) {
                    float lineLeft = staticLayout.getLineLeft(i);
                    float lineRight = staticLayout.getLineRight(i);
                    RectF rectF = this.f22112c;
                    int i2 = this.f22110M;
                    rectF.left = lineLeft - i2;
                    rectF.right = i2 + lineRight;
                    rectF.top = lineTop;
                    rectF.bottom = staticLayout.getLineBottom(i);
                    lineTop = this.f22112c.bottom;
                    if (lineRight - lineLeft > 0.0f) {
                        RectF rectF2 = this.f22112c;
                        float f = this.f22113d;
                        canvas.drawRoundRect(rectF2, f, f, this.f22120k);
                    }
                }
            }
            int i3 = this.f22099B;
            boolean z = true;
            if (i3 == 1) {
                this.f22119j.setStrokeJoin(Paint.Join.ROUND);
                this.f22119j.setStrokeWidth(this.f22114e);
                this.f22119j.setColor(this.f22098A);
                this.f22119j.setStyle(Paint.Style.FILL_AND_STROKE);
                staticLayout.draw(canvas);
            } else if (i3 == 2) {
                TextPaint textPaint = this.f22119j;
                float f2 = this.f22115f;
                float f3 = this.f22116g;
                textPaint.setShadowLayer(f2, f3, f3, this.f22098A);
            } else if (i3 == 3 || i3 == 4) {
                if (this.f22099B != 3) {
                    z = false;
                }
                int i4 = -1;
                int i5 = z ? -1 : this.f22098A;
                if (z) {
                    i4 = this.f22098A;
                }
                float f4 = this.f22115f / 2.0f;
                this.f22119j.setColor(this.f22133x);
                this.f22119j.setStyle(Paint.Style.FILL);
                float f5 = -f4;
                this.f22119j.setShadowLayer(this.f22115f, f5, f5, i5);
                staticLayout.draw(canvas);
                this.f22119j.setShadowLayer(this.f22115f, f4, f4, i4);
            }
            this.f22119j.setColor(this.f22133x);
            this.f22119j.setStyle(Paint.Style.FILL);
            staticLayout.draw(canvas);
            this.f22119j.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            canvas.restoreToCount(save);
        }
    }

    /* renamed from: b */
    private void m48095b(Canvas canvas) {
        canvas.drawBitmap(this.f22123n, (Rect) null, this.f22111N, (Paint) null);
    }

    /* renamed from: a */
    private static boolean m48097a(CharSequence charSequence, CharSequence charSequence2) {
        return charSequence == charSequence2 || (charSequence != null && charSequence.equals(charSequence2));
    }
}
