package com.google.android.exoplayer2.p327ui;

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
import p063c.p120j.p121a.p122a.p156n2.C2337b;
import p063c.p120j.p121a.p122a.p156n2.C2338c;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: com.google.android.exoplayer2.ui.s0 */
/* loaded from: classes.dex */
final class C4536s0 {

    /* renamed from: A */
    private int f17371A;

    /* renamed from: B */
    private int f17372B;

    /* renamed from: C */
    private int f17373C;

    /* renamed from: D */
    private int f17374D;

    /* renamed from: E */
    private StaticLayout f17375E;

    /* renamed from: F */
    private StaticLayout f17376F;

    /* renamed from: G */
    private int f17377G;

    /* renamed from: H */
    private int f17378H;

    /* renamed from: I */
    private int f17379I;

    /* renamed from: J */
    private Rect f17380J;

    /* renamed from: a */
    private final float f17381a;

    /* renamed from: b */
    private final float f17382b;

    /* renamed from: c */
    private final float f17383c;

    /* renamed from: d */
    private final float f17384d;

    /* renamed from: e */
    private final float f17385e;

    /* renamed from: f */
    private final TextPaint f17386f;

    /* renamed from: g */
    private final Paint f17387g;

    /* renamed from: h */
    private final Paint f17388h;

    /* renamed from: i */
    private CharSequence f17389i;

    /* renamed from: j */
    private Layout.Alignment f17390j;

    /* renamed from: k */
    private Bitmap f17391k;

    /* renamed from: l */
    private float f17392l;

    /* renamed from: m */
    private int f17393m;

    /* renamed from: n */
    private int f17394n;

    /* renamed from: o */
    private float f17395o;

    /* renamed from: p */
    private int f17396p;

    /* renamed from: q */
    private float f17397q;

    /* renamed from: r */
    private float f17398r;

    /* renamed from: s */
    private int f17399s;

    /* renamed from: t */
    private int f17400t;

    /* renamed from: u */
    private int f17401u;

    /* renamed from: v */
    private int f17402v;

    /* renamed from: w */
    private int f17403w;

    /* renamed from: x */
    private float f17404x;

    /* renamed from: y */
    private float f17405y;

    /* renamed from: z */
    private float f17406z;

    public C4536s0(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{16843287, 16843288}, 0, 0);
        this.f17385e = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f17384d = obtainStyledAttributes.getFloat(1, 1.0f);
        obtainStyledAttributes.recycle();
        float round = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f17381a = round;
        this.f17382b = round;
        this.f17383c = round;
        TextPaint textPaint = new TextPaint();
        this.f17386f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f17387g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f17388h = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    /* renamed from: a */
    private static boolean m12205a(CharSequence charSequence, CharSequence charSequence2) {
        return charSequence == charSequence2 || (charSequence != null && charSequence.equals(charSequence2));
    }

    @RequiresNonNull({"cueBitmap", "bitmapRect"})
    /* renamed from: c */
    private void m12203c(Canvas canvas) {
        canvas.drawBitmap(this.f17391k, (Rect) null, this.f17380J, this.f17388h);
    }

    /* renamed from: d */
    private void m12202d(Canvas canvas, boolean z) {
        if (z) {
            m12201e(canvas);
            return;
        }
        C2469f.m18567e(this.f17380J);
        C2469f.m18567e(this.f17391k);
        m12203c(canvas);
    }

    /* renamed from: e */
    private void m12201e(Canvas canvas) {
        StaticLayout staticLayout = this.f17375E;
        StaticLayout staticLayout2 = this.f17376F;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(this.f17377G, this.f17378H);
        if (Color.alpha(this.f17401u) > 0) {
            this.f17387g.setColor(this.f17401u);
            canvas.drawRect(-this.f17379I, 0.0f, staticLayout.getWidth() + this.f17379I, staticLayout.getHeight(), this.f17387g);
        }
        int i = this.f17403w;
        boolean z = true;
        if (i == 1) {
            this.f17386f.setStrokeJoin(Paint.Join.ROUND);
            this.f17386f.setStrokeWidth(this.f17381a);
            this.f17386f.setColor(this.f17402v);
            this.f17386f.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas);
        } else if (i == 2) {
            TextPaint textPaint = this.f17386f;
            float f = this.f17382b;
            float f2 = this.f17383c;
            textPaint.setShadowLayer(f, f2, f2, this.f17402v);
        } else if (i == 3 || i == 4) {
            if (i != 3) {
                z = false;
            }
            int i2 = -1;
            int i3 = z ? -1 : this.f17402v;
            if (z) {
                i2 = this.f17402v;
            }
            float f3 = this.f17382b / 2.0f;
            this.f17386f.setColor(this.f17399s);
            this.f17386f.setStyle(Paint.Style.FILL);
            float f4 = -f3;
            this.f17386f.setShadowLayer(this.f17382b, f4, f4, i3);
            staticLayout2.draw(canvas);
            this.f17386f.setShadowLayer(this.f17382b, f3, f3, i2);
        }
        this.f17386f.setColor(this.f17399s);
        this.f17386f.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas);
        this.f17386f.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas.restoreToCount(save);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0058  */
    @RequiresNonNull({"cueBitmap"})
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m12200f() {
        float f;
        int i;
        float f2;
        Bitmap bitmap = this.f17391k;
        int i2 = this.f17373C;
        int i3 = this.f17371A;
        int i4 = this.f17374D;
        int i5 = this.f17372B;
        float f3 = i2 - i3;
        float f4 = i3 + (this.f17395o * f3);
        float f5 = i4 - i5;
        float f6 = i5 + (this.f17392l * f5);
        int round = Math.round(f3 * this.f17397q);
        float f7 = this.f17398r;
        if (f7 == -3.4028235E38f) {
            f5 = round;
            f7 = bitmap.getHeight() / bitmap.getWidth();
        }
        int round2 = Math.round(f5 * f7);
        int i6 = this.f17396p;
        if (i6 != 2) {
            if (i6 == 1) {
                f = round / 2;
            }
            int round3 = Math.round(f4);
            i = this.f17394n;
            if (i == 2) {
                if (i == 1) {
                    f2 = round2 / 2;
                }
                int round4 = Math.round(f6);
                this.f17380J = new Rect(round3, round4, round + round3, round2 + round4);
            }
            f2 = round2;
            f6 -= f2;
            int round42 = Math.round(f6);
            this.f17380J = new Rect(round3, round42, round + round3, round2 + round42);
        }
        f = round;
        f4 -= f;
        int round32 = Math.round(f4);
        i = this.f17394n;
        if (i == 2) {
        }
        f6 -= f2;
        int round422 = Math.round(f6);
        this.f17380J = new Rect(round32, round422, round + round32, round2 + round422);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a7  */
    @RequiresNonNull({"cueText"})
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m12199g() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        CharSequence charSequence = this.f17389i;
        SpannableStringBuilder spannableStringBuilder = charSequence instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence : new SpannableStringBuilder(this.f17389i);
        int i9 = this.f17373C - this.f17371A;
        int i10 = this.f17374D - this.f17372B;
        this.f17386f.setTextSize(this.f17404x);
        int i11 = (int) ((this.f17404x * 0.125f) + 0.5f);
        int i12 = i11 * 2;
        int i13 = i9 - i12;
        float f = this.f17397q;
        if (f != -3.4028235E38f) {
            i13 = (int) (i13 * f);
        }
        int i14 = i13;
        if (i14 <= 0) {
            C2509u.m18303h("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
            return;
        }
        if (this.f17405y > 0.0f) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) this.f17405y), 0, spannableStringBuilder.length(), 16711680);
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        if (this.f17403w == 1) {
            for (ForegroundColorSpan foregroundColorSpan : (ForegroundColorSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), ForegroundColorSpan.class)) {
                spannableStringBuilder2.removeSpan(foregroundColorSpan);
            }
        }
        if (Color.alpha(this.f17400t) > 0) {
            int i15 = this.f17403w;
            if (i15 == 0 || i15 == 2) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f17400t), 0, spannableStringBuilder.length(), 16711680);
            } else {
                spannableStringBuilder2.setSpan(new BackgroundColorSpan(this.f17400t), 0, spannableStringBuilder2.length(), 16711680);
            }
        }
        Layout.Alignment alignment = this.f17390j;
        if (alignment == null) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        Layout.Alignment alignment2 = alignment;
        StaticLayout staticLayout = new StaticLayout(spannableStringBuilder, this.f17386f, i14, alignment2, this.f17384d, this.f17385e, true);
        this.f17375E = staticLayout;
        int height = staticLayout.getHeight();
        int lineCount = this.f17375E.getLineCount();
        int i16 = 0;
        for (int i17 = 0; i17 < lineCount; i17++) {
            i16 = Math.max((int) Math.ceil(this.f17375E.getLineWidth(i17)), i16);
        }
        if (this.f17397q == -3.4028235E38f || i16 >= i14) {
            i14 = i16;
        }
        int i18 = i14 + i12;
        float f2 = this.f17395o;
        if (f2 != -3.4028235E38f) {
            int round = Math.round(i9 * f2);
            int i19 = this.f17371A;
            int i20 = round + i19;
            int i21 = this.f17396p;
            i = 1;
            i2 = 2;
            if (i21 == 1) {
                i20 = ((i20 * 2) - i18) / 2;
            } else if (i21 == 2) {
                i20 -= i18;
            }
            i3 = Math.max(i20, i19);
            i4 = Math.min(i18 + i3, this.f17373C);
        } else {
            i = 1;
            i2 = 2;
            i3 = ((i9 - i18) / 2) + this.f17371A;
            i4 = i3 + i18;
        }
        int i22 = i4 - i3;
        if (i22 <= 0) {
            C2509u.m18303h("SubtitlePainter", "Skipped drawing subtitle cue (invalid horizontal positioning)");
            return;
        }
        float f3 = this.f17392l;
        if (f3 == -3.4028235E38f) {
            i5 = (this.f17374D - height) - ((int) (i10 * this.f17406z));
        } else if (this.f17393m == 0) {
            i5 = Math.round(i10 * f3) + this.f17372B;
            int i23 = this.f17394n;
            if (i23 != i2) {
                if (i23 == i) {
                    i5 = ((i5 * 2) - height) / i2;
                }
                i7 = i5 + height;
                i8 = this.f17374D;
                if (i7 <= i8) {
                    i5 = i8 - height;
                } else {
                    int i24 = this.f17372B;
                    if (i5 < i24) {
                        i6 = i24;
                        this.f17375E = new StaticLayout(spannableStringBuilder, this.f17386f, i22, alignment2, this.f17384d, this.f17385e, true);
                        this.f17376F = new StaticLayout(spannableStringBuilder2, this.f17386f, i22, alignment2, this.f17384d, this.f17385e, true);
                        this.f17377G = i3;
                        this.f17378H = i6;
                        this.f17379I = i11;
                    }
                }
            }
            i5 -= height;
            i7 = i5 + height;
            i8 = this.f17374D;
            if (i7 <= i8) {
            }
        } else {
            int lineBottom = this.f17375E.getLineBottom(0) - this.f17375E.getLineTop(0);
            float f4 = this.f17392l;
            if (f4 >= 0.0f) {
                i5 = Math.round(f4 * lineBottom) + this.f17372B;
                i7 = i5 + height;
                i8 = this.f17374D;
                if (i7 <= i8) {
                }
            } else {
                i5 = Math.round((f4 + 1.0f) * lineBottom) + this.f17374D;
                i5 -= height;
                i7 = i5 + height;
                i8 = this.f17374D;
                if (i7 <= i8) {
                }
            }
        }
        i6 = i5;
        this.f17375E = new StaticLayout(spannableStringBuilder, this.f17386f, i22, alignment2, this.f17384d, this.f17385e, true);
        this.f17376F = new StaticLayout(spannableStringBuilder2, this.f17386f, i22, alignment2, this.f17384d, this.f17385e, true);
        this.f17377G = i3;
        this.f17378H = i6;
        this.f17379I = i11;
    }

    /* renamed from: b */
    public void m12204b(C2338c c2338c, C2337b c2337b, float f, float f2, float f3, Canvas canvas, int i, int i2, int i3, int i4) {
        boolean z = c2338c.f9845d == null;
        int i5 = -16777216;
        if (z) {
            if (TextUtils.isEmpty(c2338c.f9843b)) {
                return;
            }
            i5 = c2338c.f9853l ? c2338c.f9854m : c2337b.f9838d;
        }
        if (m12205a(this.f17389i, c2338c.f9843b) && C2500p0.m18408b(this.f17390j, c2338c.f9844c) && this.f17391k == c2338c.f9845d && this.f17392l == c2338c.f9846e && this.f17393m == c2338c.f9847f && C2500p0.m18408b(Integer.valueOf(this.f17394n), Integer.valueOf(c2338c.f9848g)) && this.f17395o == c2338c.f9849h && C2500p0.m18408b(Integer.valueOf(this.f17396p), Integer.valueOf(c2338c.f9850i)) && this.f17397q == c2338c.f9851j && this.f17398r == c2338c.f9852k && this.f17399s == c2337b.f9836b && this.f17400t == c2337b.f9837c && this.f17401u == i5 && this.f17403w == c2337b.f9839e && this.f17402v == c2337b.f9840f && C2500p0.m18408b(this.f17386f.getTypeface(), c2337b.f9841g) && this.f17404x == f && this.f17405y == f2 && this.f17406z == f3 && this.f17371A == i && this.f17372B == i2 && this.f17373C == i3 && this.f17374D == i4) {
            m12202d(canvas, z);
            return;
        }
        this.f17389i = c2338c.f9843b;
        this.f17390j = c2338c.f9844c;
        this.f17391k = c2338c.f9845d;
        this.f17392l = c2338c.f9846e;
        this.f17393m = c2338c.f9847f;
        this.f17394n = c2338c.f9848g;
        this.f17395o = c2338c.f9849h;
        this.f17396p = c2338c.f9850i;
        this.f17397q = c2338c.f9851j;
        this.f17398r = c2338c.f9852k;
        this.f17399s = c2337b.f9836b;
        this.f17400t = c2337b.f9837c;
        this.f17401u = i5;
        this.f17403w = c2337b.f9839e;
        this.f17402v = c2337b.f9840f;
        this.f17386f.setTypeface(c2337b.f9841g);
        this.f17404x = f;
        this.f17405y = f2;
        this.f17406z = f3;
        this.f17371A = i;
        this.f17372B = i2;
        this.f17373C = i3;
        this.f17374D = i4;
        if (z) {
            C2469f.m18567e(this.f17389i);
            m12199g();
        } else {
            C2469f.m18567e(this.f17391k);
            m12200f();
        }
        m12202d(canvas, z);
    }
}
