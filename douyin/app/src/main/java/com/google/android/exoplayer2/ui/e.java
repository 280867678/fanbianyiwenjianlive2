package com.google.android.exoplayer2.ui;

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
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.text.CaptionStyleCompat;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.b0;

/* compiled from: SubtitlePainter.java */
/* loaded from: classes.dex */
final class e {
    private static final String M = "SubtitlePainter";
    private static final float N = 0.125f;
    private float A;
    private float B;
    private float C;
    private int D;
    private int E;
    private int F;
    private int G;
    private StaticLayout H;
    private int I;
    private int J;
    private int K;
    private Rect L;

    /* renamed from: b  reason: collision with root package name */
    private final float f5491b;

    /* renamed from: c  reason: collision with root package name */
    private final float f5492c;

    /* renamed from: d  reason: collision with root package name */
    private final float f5493d;
    private final float e;
    private final float f;
    private final float g;
    private CharSequence j;
    private Layout.Alignment k;
    private Bitmap l;
    private float m;
    private int n;
    private int o;
    private float p;
    private int q;
    private float r;
    private float s;
    private boolean t;
    private boolean u;
    private int v;
    private int w;
    private int x;
    private int y;
    private int z;

    /* renamed from: a  reason: collision with root package name */
    private final RectF f5490a = new RectF();
    private final TextPaint h = new TextPaint();
    private final Paint i = new Paint();

    public e(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{16843287, 16843288}, 0, 0);
        this.g = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f = obtainStyledAttributes.getFloat(1, 1.0f);
        obtainStyledAttributes.recycle();
        float round = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f5491b = round;
        this.f5492c = round;
        this.f5493d = round;
        this.e = round;
        this.h.setAntiAlias(true);
        this.h.setSubpixelText(true);
        this.i.setAntiAlias(true);
        this.i.setStyle(Paint.Style.FILL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d0 A[LOOP:2: B:29:0x00ce->B:30:0x00d0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0128  */
    /* JADX WARN: Type inference failed for: r18v1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void b() {
        /*
            Method dump skipped, instructions count: 432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.e.b():void");
    }

    public void a(Cue cue, boolean z, boolean z2, CaptionStyleCompat captionStyleCompat, float f, float f2, float f3, Canvas canvas, int i, int i2, int i3, int i4) {
        boolean z3 = cue.q0 == null;
        int i5 = ViewCompat.t;
        if (z3) {
            if (!TextUtils.isEmpty(cue.o0)) {
                i5 = (!cue.y0 || !z) ? captionStyleCompat.f5335c : cue.z0;
            } else {
                return;
            }
        }
        if (a(this.j, cue.o0) && b0.a(this.k, cue.p0) && this.l == cue.q0 && this.m == cue.r0 && this.n == cue.s0 && b0.a(Integer.valueOf(this.o), Integer.valueOf(cue.t0)) && this.p == cue.u0 && b0.a(Integer.valueOf(this.q), Integer.valueOf(cue.v0)) && this.r == cue.w0 && this.s == cue.x0 && this.t == z && this.u == z2 && this.v == captionStyleCompat.f5333a && this.w == captionStyleCompat.f5334b && this.x == i5 && this.z == captionStyleCompat.f5336d && this.y == captionStyleCompat.e && b0.a(this.h.getTypeface(), captionStyleCompat.f) && this.A == f && this.B == f2 && this.C == f3 && this.D == i && this.E == i2 && this.F == i3 && this.G == i4) {
            a(canvas, z3);
            return;
        }
        this.j = cue.o0;
        this.k = cue.p0;
        this.l = cue.q0;
        this.m = cue.r0;
        this.n = cue.s0;
        this.o = cue.t0;
        this.p = cue.u0;
        this.q = cue.v0;
        this.r = cue.w0;
        this.s = cue.x0;
        this.t = z;
        this.u = z2;
        this.v = captionStyleCompat.f5333a;
        this.w = captionStyleCompat.f5334b;
        this.x = i5;
        this.z = captionStyleCompat.f5336d;
        this.y = captionStyleCompat.e;
        this.h.setTypeface(captionStyleCompat.f);
        this.A = f;
        this.B = f2;
        this.C = f3;
        this.D = i;
        this.E = i2;
        this.F = i3;
        this.G = i4;
        if (z3) {
            b();
        } else {
            a();
        }
        a(canvas, z3);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a() {
        /*
            r7 = this;
            int r0 = r7.F
            int r1 = r7.D
            int r0 = r0 - r1
            int r2 = r7.G
            int r3 = r7.E
            int r2 = r2 - r3
            float r1 = (float) r1
            float r0 = (float) r0
            float r4 = r7.p
            float r4 = r4 * r0
            float r1 = r1 + r4
            float r3 = (float) r3
            float r2 = (float) r2
            float r4 = r7.m
            float r4 = r4 * r2
            float r3 = r3 + r4
            float r4 = r7.r
            float r0 = r0 * r4
            int r0 = java.lang.Math.round(r0)
            float r4 = r7.s
            r5 = 1
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r5 == 0) goto L_0x002e
            float r2 = r2 * r4
            int r2 = java.lang.Math.round(r2)
            goto L_0x0044
        L_0x002e:
            float r2 = (float) r0
            android.graphics.Bitmap r4 = r7.l
            int r4 = r4.getHeight()
            float r4 = (float) r4
            android.graphics.Bitmap r5 = r7.l
            int r5 = r5.getWidth()
            float r5 = (float) r5
            float r4 = r4 / r5
            float r2 = r2 * r4
            int r2 = java.lang.Math.round(r2)
        L_0x0044:
            int r4 = r7.o
            r5 = 1
            r6 = 2
            if (r4 != r6) goto L_0x004d
            float r4 = (float) r0
        L_0x004b:
            float r1 = r1 - r4
            goto L_0x0053
        L_0x004d:
            if (r4 != r5) goto L_0x0053
            int r4 = r0 / 2
            float r4 = (float) r4
            goto L_0x004b
        L_0x0053:
            int r1 = java.lang.Math.round(r1)
            int r4 = r7.q
            if (r4 != r6) goto L_0x005e
            float r4 = (float) r2
        L_0x005c:
            float r3 = r3 - r4
            goto L_0x0064
        L_0x005e:
            if (r4 != r5) goto L_0x0064
            int r4 = r2 / 2
            float r4 = (float) r4
            goto L_0x005c
        L_0x0064:
            int r3 = java.lang.Math.round(r3)
            android.graphics.Rect r4 = new android.graphics.Rect
            int r0 = r0 + r1
            int r2 = r2 + r3
            r4.<init>(r1, r3, r0, r2)
            r7.L = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.e.a():void");
    }

    private void a(Canvas canvas, boolean z) {
        if (z) {
            b(canvas);
        } else {
            a(canvas);
        }
    }

    private void a(Canvas canvas) {
        canvas.drawBitmap(this.l, (Rect) null, this.L, (Paint) null);
    }

    private static boolean a(CharSequence charSequence, CharSequence charSequence2) {
        return charSequence == charSequence2 || (charSequence != null && charSequence.equals(charSequence2));
    }

    private void b(Canvas canvas) {
        StaticLayout staticLayout = this.H;
        if (staticLayout != null) {
            int save = canvas.save();
            canvas.translate(this.I, this.J);
            if (Color.alpha(this.x) > 0) {
                this.i.setColor(this.x);
                canvas.drawRect(-this.K, 0.0f, staticLayout.getWidth() + this.K, staticLayout.getHeight(), this.i);
            }
            if (Color.alpha(this.w) > 0) {
                this.i.setColor(this.w);
                float lineTop = staticLayout.getLineTop(0);
                int lineCount = staticLayout.getLineCount();
                for (int i = 0; i < lineCount; i++) {
                    float lineLeft = staticLayout.getLineLeft(i);
                    float lineRight = staticLayout.getLineRight(i);
                    RectF rectF = this.f5490a;
                    int i2 = this.K;
                    rectF.left = lineLeft - i2;
                    rectF.right = i2 + lineRight;
                    rectF.top = lineTop;
                    rectF.bottom = staticLayout.getLineBottom(i);
                    RectF rectF2 = this.f5490a;
                    lineTop = rectF2.bottom;
                    if (lineRight - lineLeft > 0.0f) {
                        float f = this.f5491b;
                        canvas.drawRoundRect(rectF2, f, f, this.i);
                    }
                }
            }
            int i3 = this.z;
            boolean z = true;
            if (i3 == 1) {
                this.h.setStrokeJoin(Paint.Join.ROUND);
                this.h.setStrokeWidth(this.f5492c);
                this.h.setColor(this.y);
                this.h.setStyle(Paint.Style.FILL_AND_STROKE);
                staticLayout.draw(canvas);
            } else if (i3 == 2) {
                TextPaint textPaint = this.h;
                float f2 = this.f5493d;
                float f3 = this.e;
                textPaint.setShadowLayer(f2, f3, f3, this.y);
            } else if (i3 == 3 || i3 == 4) {
                if (this.z != 3) {
                    z = false;
                }
                int i4 = -1;
                int i5 = z ? -1 : this.y;
                if (z) {
                    i4 = this.y;
                }
                float f4 = this.f5493d / 2.0f;
                this.h.setColor(this.v);
                this.h.setStyle(Paint.Style.FILL);
                float f5 = -f4;
                this.h.setShadowLayer(this.f5493d, f5, f5, i5);
                staticLayout.draw(canvas);
                this.h.setShadowLayer(this.f5493d, f4, f4, i4);
            }
            this.h.setColor(this.v);
            this.h.setStyle(Paint.Style.FILL);
            staticLayout.draw(canvas);
            this.h.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            canvas.restoreToCount(save);
        }
    }
}
