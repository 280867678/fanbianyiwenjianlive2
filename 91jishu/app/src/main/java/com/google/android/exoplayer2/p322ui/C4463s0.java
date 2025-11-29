package com.google.android.exoplayer2.p322ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.p154n2.C2313b;
import p063c.p118i.p119a.p120a.p154n2.C2314c;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* renamed from: com.google.android.exoplayer2.ui.s0 */
/* loaded from: classes.dex */
final class C4463s0 {

    /* renamed from: A */
    private int f17198A;

    /* renamed from: B */
    private int f17199B;

    /* renamed from: C */
    private int f17200C;

    /* renamed from: D */
    private int f17201D;

    /* renamed from: E */
    private StaticLayout f17202E;

    /* renamed from: F */
    private StaticLayout f17203F;

    /* renamed from: G */
    private int f17204G;

    /* renamed from: H */
    private int f17205H;

    /* renamed from: I */
    private int f17206I;

    /* renamed from: J */
    private Rect f17207J;

    /* renamed from: a */
    private final float f17208a;

    /* renamed from: b */
    private final float f17209b;

    /* renamed from: c */
    private final float f17210c;

    /* renamed from: d */
    private final float f17211d;

    /* renamed from: e */
    private final float f17212e;

    /* renamed from: f */
    private final TextPaint f17213f;

    /* renamed from: g */
    private final Paint f17214g;

    /* renamed from: h */
    private final Paint f17215h;

    /* renamed from: i */
    private CharSequence f17216i;

    /* renamed from: j */
    private Layout.Alignment f17217j;

    /* renamed from: k */
    private Bitmap f17218k;

    /* renamed from: l */
    private float f17219l;

    /* renamed from: m */
    private int f17220m;

    /* renamed from: n */
    private int f17221n;

    /* renamed from: o */
    private float f17222o;

    /* renamed from: p */
    private int f17223p;

    /* renamed from: q */
    private float f17224q;

    /* renamed from: r */
    private float f17225r;

    /* renamed from: s */
    private int f17226s;

    /* renamed from: t */
    private int f17227t;

    /* renamed from: u */
    private int f17228u;

    /* renamed from: v */
    private int f17229v;

    /* renamed from: w */
    private int f17230w;

    /* renamed from: x */
    private float f17231x;

    /* renamed from: y */
    private float f17232y;

    /* renamed from: z */
    private float f17233z;

    public C4463s0(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{16843287, 16843288}, 0, 0);
        this.f17212e = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f17211d = obtainStyledAttributes.getFloat(1, 1.0f);
        obtainStyledAttributes.recycle();
        float round = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f17208a = round;
        this.f17209b = round;
        this.f17210c = round;
        TextPaint textPaint = new TextPaint();
        this.f17213f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f17214g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f17215h = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    /* renamed from: a */
    private static boolean m11295a(CharSequence charSequence, CharSequence charSequence2) {
        return charSequence == charSequence2 || (charSequence != null && charSequence.equals(charSequence2));
    }

    @RequiresNonNull({"cueBitmap", "bitmapRect"})
    /* renamed from: c */
    private void m11293c(Canvas canvas) {
        canvas.drawBitmap(this.f17218k, (Rect) null, this.f17207J, this.f17215h);
    }

    /* renamed from: d */
    private void m11292d(Canvas canvas, boolean z) {
        if (z) {
            m11291e(canvas);
            return;
        }
        C2445f.m17560e(this.f17207J);
        C2445f.m17560e(this.f17218k);
        m11293c(canvas);
    }

    /* renamed from: e */
    private void m11291e(Canvas canvas) {
        StaticLayout staticLayout = this.f17202E;
        StaticLayout staticLayout2 = this.f17203F;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(this.f17204G, this.f17205H);
        if (Color.alpha(this.f17228u) > 0) {
            this.f17214g.setColor(this.f17228u);
            canvas.drawRect(-this.f17206I, 0.0f, staticLayout.getWidth() + this.f17206I, staticLayout.getHeight(), this.f17214g);
        }
        int i = this.f17230w;
        boolean z = true;
        if (i == 1) {
            this.f17213f.setStrokeJoin(Paint.Join.ROUND);
            this.f17213f.setStrokeWidth(this.f17208a);
            this.f17213f.setColor(this.f17229v);
            this.f17213f.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas);
        } else if (i == 2) {
            TextPaint textPaint = this.f17213f;
            float f = this.f17209b;
            float f2 = this.f17210c;
            textPaint.setShadowLayer(f, f2, f2, this.f17229v);
        } else if (i == 3 || i == 4) {
            if (i != 3) {
                z = false;
            }
            int i2 = -1;
            int i3 = z ? -1 : this.f17229v;
            if (z) {
                i2 = this.f17229v;
            }
            float f3 = this.f17209b / 2.0f;
            this.f17213f.setColor(this.f17226s);
            this.f17213f.setStyle(Paint.Style.FILL);
            float f4 = -f3;
            this.f17213f.setShadowLayer(this.f17209b, f4, f4, i3);
            staticLayout2.draw(canvas);
            this.f17213f.setShadowLayer(this.f17209b, f3, f3, i2);
        }
        this.f17213f.setColor(this.f17226s);
        this.f17213f.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas);
        this.f17213f.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas.restoreToCount(save);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0058  */
    @RequiresNonNull({"cueBitmap"})
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m11290f() {
        float f;
        int i;
        float f2;
        Bitmap bitmap = this.f17218k;
        int i2 = this.f17200C;
        int i3 = this.f17198A;
        int i4 = this.f17201D;
        int i5 = this.f17199B;
        float f3 = i2 - i3;
        float f4 = i3 + (this.f17222o * f3);
        float f5 = i4 - i5;
        float f6 = i5 + (this.f17219l * f5);
        int round = Math.round(f3 * this.f17224q);
        float f7 = this.f17225r;
        if (f7 == -3.4028235E38f) {
            f5 = round;
            f7 = bitmap.getHeight() / bitmap.getWidth();
        }
        int round2 = Math.round(f5 * f7);
        int i6 = this.f17223p;
        if (i6 != 2) {
            if (i6 == 1) {
                f = round / 2;
            }
            int round3 = Math.round(f4);
            i = this.f17221n;
            if (i == 2) {
                if (i == 1) {
                    f2 = round2 / 2;
                }
                int round4 = Math.round(f6);
                this.f17207J = new Rect(round3, round4, round + round3, round2 + round4);
            }
            f2 = round2;
            f6 -= f2;
            int round42 = Math.round(f6);
            this.f17207J = new Rect(round3, round42, round + round3, round2 + round42);
        }
        f = round;
        f4 -= f;
        int round32 = Math.round(f4);
        i = this.f17221n;
        if (i == 2) {
        }
        f6 -= f2;
        int round422 = Math.round(f6);
        this.f17207J = new Rect(round32, round422, round + round32, round2 + round422);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a7  */
    @RequiresNonNull({"cueText"})
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m11289g() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        CharSequence charSequence = this.f17216i;
        SpannableStringBuilder spannableStringBuilder = charSequence instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence : new SpannableStringBuilder(this.f17216i);
        int i9 = this.f17200C - this.f17198A;
        int i10 = this.f17201D - this.f17199B;
        this.f17213f.setTextSize(this.f17231x);
        int i11 = (int) ((this.f17231x * 0.125f) + 0.5f);
        int i12 = i11 * 2;
        int i13 = i9 - i12;
        float f = this.f17224q;
        if (f != -3.4028235E38f) {
            i13 = (int) (i13 * f);
        }
        int i14 = i13;
        if (i14 <= 0) {
            C2485u.m17296h("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
            return;
        }
        if (this.f17232y > 0.0f) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) this.f17232y), 0, spannableStringBuilder.length(), 16711680);
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        if (this.f17230w == 1) {
            for (ForegroundColorSpan foregroundColorSpan : (ForegroundColorSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), ForegroundColorSpan.class)) {
                spannableStringBuilder2.removeSpan(foregroundColorSpan);
            }
        }
        if (Color.alpha(this.f17227t) > 0) {
            int i15 = this.f17230w;
            if (i15 == 0 || i15 == 2) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f17227t), 0, spannableStringBuilder.length(), 16711680);
            } else {
                spannableStringBuilder2.setSpan(new BackgroundColorSpan(this.f17227t), 0, spannableStringBuilder2.length(), 16711680);
            }
        }
        Layout.Alignment alignment = this.f17217j;
        if (alignment == null) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        Layout.Alignment alignment2 = alignment;
        StaticLayout staticLayout = new StaticLayout(spannableStringBuilder, this.f17213f, i14, alignment2, this.f17211d, this.f17212e, true);
        this.f17202E = staticLayout;
        int height = staticLayout.getHeight();
        int lineCount = this.f17202E.getLineCount();
        int i16 = 0;
        for (int i17 = 0; i17 < lineCount; i17++) {
            i16 = Math.max((int) Math.ceil(this.f17202E.getLineWidth(i17)), i16);
        }
        if (this.f17224q == -3.4028235E38f || i16 >= i14) {
            i14 = i16;
        }
        int i18 = i14 + i12;
        float f2 = this.f17222o;
        if (f2 != -3.4028235E38f) {
            int round = Math.round(i9 * f2);
            int i19 = this.f17198A;
            int i20 = round + i19;
            int i21 = this.f17223p;
            i = 1;
            i2 = 2;
            if (i21 == 1) {
                i20 = ((i20 * 2) - i18) / 2;
            } else if (i21 == 2) {
                i20 -= i18;
            }
            i3 = Math.max(i20, i19);
            i4 = Math.min(i18 + i3, this.f17200C);
        } else {
            i = 1;
            i2 = 2;
            i3 = ((i9 - i18) / 2) + this.f17198A;
            i4 = i3 + i18;
        }
        int i22 = i4 - i3;
        if (i22 <= 0) {
            C2485u.m17296h("SubtitlePainter", "Skipped drawing subtitle cue (invalid horizontal positioning)");
            return;
        }
        float f3 = this.f17219l;
        if (f3 == -3.4028235E38f) {
            i5 = (this.f17201D - height) - ((int) (i10 * this.f17233z));
        } else if (this.f17220m == 0) {
            i5 = Math.round(i10 * f3) + this.f17199B;
            int i23 = this.f17221n;
            if (i23 != i2) {
                if (i23 == i) {
                    i5 = ((i5 * 2) - height) / i2;
                }
                i7 = i5 + height;
                i8 = this.f17201D;
                if (i7 <= i8) {
                    i5 = i8 - height;
                } else {
                    int i24 = this.f17199B;
                    if (i5 < i24) {
                        i6 = i24;
                        this.f17202E = new StaticLayout(spannableStringBuilder, this.f17213f, i22, alignment2, this.f17211d, this.f17212e, true);
                        this.f17203F = new StaticLayout(spannableStringBuilder2, this.f17213f, i22, alignment2, this.f17211d, this.f17212e, true);
                        this.f17204G = i3;
                        this.f17205H = i6;
                        this.f17206I = i11;
                    }
                }
            }
            i5 -= height;
            i7 = i5 + height;
            i8 = this.f17201D;
            if (i7 <= i8) {
            }
        } else {
            int lineBottom = this.f17202E.getLineBottom(0) - this.f17202E.getLineTop(0);
            float f4 = this.f17219l;
            if (f4 >= 0.0f) {
                i5 = Math.round(f4 * lineBottom) + this.f17199B;
                i7 = i5 + height;
                i8 = this.f17201D;
                if (i7 <= i8) {
                }
            } else {
                i5 = Math.round((f4 + 1.0f) * lineBottom) + this.f17201D;
                i5 -= height;
                i7 = i5 + height;
                i8 = this.f17201D;
                if (i7 <= i8) {
                }
            }
        }
        i6 = i5;
        this.f17202E = new StaticLayout(spannableStringBuilder, this.f17213f, i22, alignment2, this.f17211d, this.f17212e, true);
        this.f17203F = new StaticLayout(spannableStringBuilder2, this.f17213f, i22, alignment2, this.f17211d, this.f17212e, true);
        this.f17204G = i3;
        this.f17205H = i6;
        this.f17206I = i11;
    }

    /* renamed from: b */
    public void m11294b(C2314c c2314c, C2313b c2313b, float f, float f2, float f3, Canvas canvas, int i, int i2, int i3, int i4) {
        boolean z = c2314c.f9817d == null;
        int i5 = -16777216;
        if (z) {
            if (TextUtils.isEmpty(c2314c.f9815b)) {
                return;
            }
            i5 = c2314c.f9825l ? c2314c.f9826m : c2313b.f9810d;
        }
        if (m11295a(this.f17216i, c2314c.f9815b) && C2476p0.m17401b(this.f17217j, c2314c.f9816c) && this.f17218k == c2314c.f9817d && this.f17219l == c2314c.f9818e && this.f17220m == c2314c.f9819f && C2476p0.m17401b(Integer.valueOf(this.f17221n), Integer.valueOf(c2314c.f9820g)) && this.f17222o == c2314c.f9821h && C2476p0.m17401b(Integer.valueOf(this.f17223p), Integer.valueOf(c2314c.f9822i)) && this.f17224q == c2314c.f9823j && this.f17225r == c2314c.f9824k && this.f17226s == c2313b.f9808b && this.f17227t == c2313b.f9809c && this.f17228u == i5 && this.f17230w == c2313b.f9811e && this.f17229v == c2313b.f9812f && C2476p0.m17401b(this.f17213f.getTypeface(), c2313b.f9813g) && this.f17231x == f && this.f17232y == f2 && this.f17233z == f3 && this.f17198A == i && this.f17199B == i2 && this.f17200C == i3 && this.f17201D == i4) {
            m11292d(canvas, z);
            return;
        }
        this.f17216i = c2314c.f9815b;
        this.f17217j = c2314c.f9816c;
        this.f17218k = c2314c.f9817d;
        this.f17219l = c2314c.f9818e;
        this.f17220m = c2314c.f9819f;
        this.f17221n = c2314c.f9820g;
        this.f17222o = c2314c.f9821h;
        this.f17223p = c2314c.f9822i;
        this.f17224q = c2314c.f9823j;
        this.f17225r = c2314c.f9824k;
        this.f17226s = c2313b.f9808b;
        this.f17227t = c2313b.f9809c;
        this.f17228u = i5;
        this.f17230w = c2313b.f9811e;
        this.f17229v = c2313b.f9812f;
        this.f17213f.setTypeface(c2313b.f9813g);
        this.f17231x = f;
        this.f17232y = f2;
        this.f17233z = f3;
        this.f17198A = i;
        this.f17199B = i2;
        this.f17200C = i3;
        this.f17201D = i4;
        if (z) {
            C2445f.m17560e(this.f17216i);
            m11289g();
        } else {
            C2445f.m17560e(this.f17218k);
            m11290f();
        }
        m11292d(canvas, z);
    }
}
