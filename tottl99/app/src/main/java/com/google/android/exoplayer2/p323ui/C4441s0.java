package com.google.android.exoplayer2.p323ui;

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
import p063c.p118i.p119a.p120a.p154n2.C2295b;
import p063c.p118i.p119a.p120a.p154n2.C2296c;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* renamed from: com.google.android.exoplayer2.ui.s0 */
/* loaded from: classes.dex */
final class C4441s0 {

    /* renamed from: A */
    private int f17185A;

    /* renamed from: B */
    private int f17186B;

    /* renamed from: C */
    private int f17187C;

    /* renamed from: D */
    private int f17188D;

    /* renamed from: E */
    private StaticLayout f17189E;

    /* renamed from: F */
    private StaticLayout f17190F;

    /* renamed from: G */
    private int f17191G;

    /* renamed from: H */
    private int f17192H;

    /* renamed from: I */
    private int f17193I;

    /* renamed from: J */
    private Rect f17194J;

    /* renamed from: a */
    private final float f17195a;

    /* renamed from: b */
    private final float f17196b;

    /* renamed from: c */
    private final float f17197c;

    /* renamed from: d */
    private final float f17198d;

    /* renamed from: e */
    private final float f17199e;

    /* renamed from: f */
    private final TextPaint f17200f;

    /* renamed from: g */
    private final Paint f17201g;

    /* renamed from: h */
    private final Paint f17202h;

    /* renamed from: i */
    private CharSequence f17203i;

    /* renamed from: j */
    private Layout.Alignment f17204j;

    /* renamed from: k */
    private Bitmap f17205k;

    /* renamed from: l */
    private float f17206l;

    /* renamed from: m */
    private int f17207m;

    /* renamed from: n */
    private int f17208n;

    /* renamed from: o */
    private float f17209o;

    /* renamed from: p */
    private int f17210p;

    /* renamed from: q */
    private float f17211q;

    /* renamed from: r */
    private float f17212r;

    /* renamed from: s */
    private int f17213s;

    /* renamed from: t */
    private int f17214t;

    /* renamed from: u */
    private int f17215u;

    /* renamed from: v */
    private int f17216v;

    /* renamed from: w */
    private int f17217w;

    /* renamed from: x */
    private float f17218x;

    /* renamed from: y */
    private float f17219y;

    /* renamed from: z */
    private float f17220z;

    public C4441s0(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{16843287, 16843288}, 0, 0);
        this.f17199e = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f17198d = obtainStyledAttributes.getFloat(1, 1.0f);
        obtainStyledAttributes.recycle();
        float round = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f17195a = round;
        this.f17196b = round;
        this.f17197c = round;
        TextPaint textPaint = new TextPaint();
        this.f17200f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f17201g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f17202h = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    /* renamed from: a */
    private static boolean m19373a(CharSequence charSequence, CharSequence charSequence2) {
        return charSequence == charSequence2 || (charSequence != null && charSequence.equals(charSequence2));
    }

    @RequiresNonNull({"cueBitmap", "bitmapRect"})
    /* renamed from: c */
    private void m19374c(Canvas canvas) {
        canvas.drawBitmap(this.f17205k, (Rect) null, this.f17194J, this.f17202h);
    }

    /* renamed from: d */
    private void m19375d(Canvas canvas, boolean z) {
        if (z) {
            m19376e(canvas);
            return;
        }
        C2427f.m11766e(this.f17194J);
        C2427f.m11766e(this.f17205k);
        m19374c(canvas);
    }

    /* renamed from: e */
    private void m19376e(Canvas canvas) {
        StaticLayout staticLayout = this.f17189E;
        StaticLayout staticLayout2 = this.f17190F;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(this.f17191G, this.f17192H);
        if (Color.alpha(this.f17215u) > 0) {
            this.f17201g.setColor(this.f17215u);
            canvas.drawRect(-this.f17193I, 0.0f, staticLayout.getWidth() + this.f17193I, staticLayout.getHeight(), this.f17201g);
        }
        int i = this.f17217w;
        boolean z = true;
        if (i == 1) {
            this.f17200f.setStrokeJoin(Paint.Join.ROUND);
            this.f17200f.setStrokeWidth(this.f17195a);
            this.f17200f.setColor(this.f17216v);
            this.f17200f.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas);
        } else if (i == 2) {
            TextPaint textPaint = this.f17200f;
            float f = this.f17196b;
            float f2 = this.f17197c;
            textPaint.setShadowLayer(f, f2, f2, this.f17216v);
        } else if (i == 3 || i == 4) {
            if (i != 3) {
                z = false;
            }
            int i2 = -1;
            int i3 = z ? -1 : this.f17216v;
            if (z) {
                i2 = this.f17216v;
            }
            float f3 = this.f17196b / 2.0f;
            this.f17200f.setColor(this.f17213s);
            this.f17200f.setStyle(Paint.Style.FILL);
            float f4 = -f3;
            this.f17200f.setShadowLayer(this.f17196b, f4, f4, i3);
            staticLayout2.draw(canvas);
            this.f17200f.setShadowLayer(this.f17196b, f3, f3, i2);
        }
        this.f17200f.setColor(this.f17213s);
        this.f17200f.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas);
        this.f17200f.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas.restoreToCount(save);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0058  */
    @RequiresNonNull({"cueBitmap"})
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m19377f() {
        float f;
        int i;
        float f2;
        Bitmap bitmap = this.f17205k;
        int i2 = this.f17187C;
        int i3 = this.f17185A;
        int i4 = this.f17188D;
        int i5 = this.f17186B;
        float f3 = i2 - i3;
        float f4 = i3 + (this.f17209o * f3);
        float f5 = i4 - i5;
        float f6 = i5 + (this.f17206l * f5);
        int round = Math.round(f3 * this.f17211q);
        float f7 = this.f17212r;
        if (f7 == -3.4028235E38f) {
            f5 = round;
            f7 = bitmap.getHeight() / bitmap.getWidth();
        }
        int round2 = Math.round(f5 * f7);
        int i6 = this.f17210p;
        if (i6 != 2) {
            if (i6 == 1) {
                f = round / 2;
            }
            int round3 = Math.round(f4);
            i = this.f17208n;
            if (i == 2) {
                if (i == 1) {
                    f2 = round2 / 2;
                }
                int round4 = Math.round(f6);
                this.f17194J = new Rect(round3, round4, round + round3, round2 + round4);
            }
            f2 = round2;
            f6 -= f2;
            int round42 = Math.round(f6);
            this.f17194J = new Rect(round3, round42, round + round3, round2 + round42);
        }
        f = round;
        f4 -= f;
        int round32 = Math.round(f4);
        i = this.f17208n;
        if (i == 2) {
        }
        f6 -= f2;
        int round422 = Math.round(f6);
        this.f17194J = new Rect(round32, round422, round + round32, round2 + round422);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a7  */
    @RequiresNonNull({"cueText"})
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m19378g() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        CharSequence charSequence = this.f17203i;
        SpannableStringBuilder spannableStringBuilder = charSequence instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence : new SpannableStringBuilder(this.f17203i);
        int i9 = this.f17187C - this.f17185A;
        int i10 = this.f17188D - this.f17186B;
        this.f17200f.setTextSize(this.f17218x);
        int i11 = (int) ((this.f17218x * 0.125f) + 0.5f);
        int i12 = i11 * 2;
        int i13 = i9 - i12;
        float f = this.f17211q;
        if (f != -3.4028235E38f) {
            i13 = (int) (i13 * f);
        }
        int i14 = i13;
        if (i14 <= 0) {
            C2467u.m12054h("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
            return;
        }
        if (this.f17219y > 0.0f) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) this.f17219y), 0, spannableStringBuilder.length(), 16711680);
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        if (this.f17217w == 1) {
            for (ForegroundColorSpan foregroundColorSpan : (ForegroundColorSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), ForegroundColorSpan.class)) {
                spannableStringBuilder2.removeSpan(foregroundColorSpan);
            }
        }
        if (Color.alpha(this.f17214t) > 0) {
            int i15 = this.f17217w;
            if (i15 == 0 || i15 == 2) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f17214t), 0, spannableStringBuilder.length(), 16711680);
            } else {
                spannableStringBuilder2.setSpan(new BackgroundColorSpan(this.f17214t), 0, spannableStringBuilder2.length(), 16711680);
            }
        }
        Layout.Alignment alignment = this.f17204j;
        if (alignment == null) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        Layout.Alignment alignment2 = alignment;
        StaticLayout staticLayout = new StaticLayout(spannableStringBuilder, this.f17200f, i14, alignment2, this.f17198d, this.f17199e, true);
        this.f17189E = staticLayout;
        int height = staticLayout.getHeight();
        int lineCount = this.f17189E.getLineCount();
        int i16 = 0;
        for (int i17 = 0; i17 < lineCount; i17++) {
            i16 = Math.max((int) Math.ceil(this.f17189E.getLineWidth(i17)), i16);
        }
        if (this.f17211q == -3.4028235E38f || i16 >= i14) {
            i14 = i16;
        }
        int i18 = i14 + i12;
        float f2 = this.f17209o;
        if (f2 != -3.4028235E38f) {
            int round = Math.round(i9 * f2);
            int i19 = this.f17185A;
            int i20 = round + i19;
            int i21 = this.f17210p;
            i = 1;
            i2 = 2;
            if (i21 == 1) {
                i20 = ((i20 * 2) - i18) / 2;
            } else if (i21 == 2) {
                i20 -= i18;
            }
            i3 = Math.max(i20, i19);
            i4 = Math.min(i18 + i3, this.f17187C);
        } else {
            i = 1;
            i2 = 2;
            i3 = ((i9 - i18) / 2) + this.f17185A;
            i4 = i3 + i18;
        }
        int i22 = i4 - i3;
        if (i22 <= 0) {
            C2467u.m12054h("SubtitlePainter", "Skipped drawing subtitle cue (invalid horizontal positioning)");
            return;
        }
        float f3 = this.f17206l;
        if (f3 == -3.4028235E38f) {
            i5 = (this.f17188D - height) - ((int) (i10 * this.f17220z));
        } else if (this.f17207m == 0) {
            i5 = Math.round(i10 * f3) + this.f17186B;
            int i23 = this.f17208n;
            if (i23 != i2) {
                if (i23 == i) {
                    i5 = ((i5 * 2) - height) / i2;
                }
                i7 = i5 + height;
                i8 = this.f17188D;
                if (i7 <= i8) {
                    i5 = i8 - height;
                } else {
                    int i24 = this.f17186B;
                    if (i5 < i24) {
                        i6 = i24;
                        this.f17189E = new StaticLayout(spannableStringBuilder, this.f17200f, i22, alignment2, this.f17198d, this.f17199e, true);
                        this.f17190F = new StaticLayout(spannableStringBuilder2, this.f17200f, i22, alignment2, this.f17198d, this.f17199e, true);
                        this.f17191G = i3;
                        this.f17192H = i6;
                        this.f17193I = i11;
                    }
                }
            }
            i5 -= height;
            i7 = i5 + height;
            i8 = this.f17188D;
            if (i7 <= i8) {
            }
        } else {
            int lineBottom = this.f17189E.getLineBottom(0) - this.f17189E.getLineTop(0);
            float f4 = this.f17206l;
            if (f4 >= 0.0f) {
                i5 = Math.round(f4 * lineBottom) + this.f17186B;
                i7 = i5 + height;
                i8 = this.f17188D;
                if (i7 <= i8) {
                }
            } else {
                i5 = Math.round((f4 + 1.0f) * lineBottom) + this.f17188D;
                i5 -= height;
                i7 = i5 + height;
                i8 = this.f17188D;
                if (i7 <= i8) {
                }
            }
        }
        i6 = i5;
        this.f17189E = new StaticLayout(spannableStringBuilder, this.f17200f, i22, alignment2, this.f17198d, this.f17199e, true);
        this.f17190F = new StaticLayout(spannableStringBuilder2, this.f17200f, i22, alignment2, this.f17198d, this.f17199e, true);
        this.f17191G = i3;
        this.f17192H = i6;
        this.f17193I = i11;
    }

    /* renamed from: b */
    public void mo15664b(C2296c c2296c, C2295b c2295b, float f, float f2, float f3, Canvas canvas, int i, int i2, int i3, int i4) {
        boolean z = c2296c.f9811d == null;
        int i5 = -16777216;
        if (z) {
            if (TextUtils.isEmpty(c2296c.f9809b)) {
                return;
            }
            i5 = c2296c.f9819l ? c2296c.f9820m : c2295b.f9804d;
        }
        if (m19373a(this.f17203i, c2296c.f9809b) && C2458p0.m11948b(this.f17204j, c2296c.f9810c) && this.f17205k == c2296c.f9811d && this.f17206l == c2296c.f9812e && this.f17207m == c2296c.f9813f && C2458p0.m11948b(Integer.valueOf(this.f17208n), Integer.valueOf(c2296c.f9814g)) && this.f17209o == c2296c.f9815h && C2458p0.m11948b(Integer.valueOf(this.f17210p), Integer.valueOf(c2296c.f9816i)) && this.f17211q == c2296c.f9817j && this.f17212r == c2296c.f9818k && this.f17213s == c2295b.f9802b && this.f17214t == c2295b.f9803c && this.f17215u == i5 && this.f17217w == c2295b.f9805e && this.f17216v == c2295b.f9806f && C2458p0.m11948b(this.f17200f.getTypeface(), c2295b.f9807g) && this.f17218x == f && this.f17219y == f2 && this.f17220z == f3 && this.f17185A == i && this.f17186B == i2 && this.f17187C == i3 && this.f17188D == i4) {
            m19375d(canvas, z);
            return;
        }
        this.f17203i = c2296c.f9809b;
        this.f17204j = c2296c.f9810c;
        this.f17205k = c2296c.f9811d;
        this.f17206l = c2296c.f9812e;
        this.f17207m = c2296c.f9813f;
        this.f17208n = c2296c.f9814g;
        this.f17209o = c2296c.f9815h;
        this.f17210p = c2296c.f9816i;
        this.f17211q = c2296c.f9817j;
        this.f17212r = c2296c.f9818k;
        this.f17213s = c2295b.f9802b;
        this.f17214t = c2295b.f9803c;
        this.f17215u = i5;
        this.f17217w = c2295b.f9805e;
        this.f17216v = c2295b.f9806f;
        this.f17200f.setTypeface(c2295b.f9807g);
        this.f17218x = f;
        this.f17219y = f2;
        this.f17220z = f3;
        this.f17185A = i;
        this.f17186B = i2;
        this.f17187C = i3;
        this.f17188D = i4;
        if (z) {
            C2427f.m11766e(this.f17203i);
            m19378g();
        } else {
            C2427f.m11766e(this.f17205k);
            m19377f();
        }
        m19375d(canvas, z);
    }
}
