package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.support.v4.view.ViewCompat;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import android.util.Log;
import com.google.android.exoplayer2.text.a;
import com.google.android.exoplayer2.util.a0;

/* compiled from: SubtitlePainter.java */
/* loaded from: classes.dex */
final class b {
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
    private final float b;
    private final float c;
    private final float d;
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

    /* renamed from: q  reason: collision with root package name */
    private int f74q;
    private float r;
    private float s;
    private boolean t;
    private boolean u;
    private int v;
    private int w;
    private int x;
    private int y;
    private int z;
    private final RectF a = new RectF();
    private final TextPaint h = new TextPaint();
    private final Paint i = new Paint();

    public b(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{16843287, 16843288}, 0, 0);
        this.g = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f = obtainStyledAttributes.getFloat(1, 1.0f);
        obtainStyledAttributes.recycle();
        float round = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.b = round;
        this.c = round;
        this.d = round;
        this.e = round;
        this.h.setAntiAlias(true);
        this.h.setSubpixelText(true);
        this.i.setAntiAlias(true);
        this.i.setStyle(Paint.Style.FILL);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d0 A[LOOP:2: B:29:0x00ce->B:30:0x00d0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void b() {
        SpannableStringBuilder spannableStringBuilder;
        Layout.Alignment alignment;
        int lineCount;
        int i;
        int i2;
        float f;
        int i3;
        int i4;
        int i5;
        int i6;
        int round;
        int i7;
        SpannableStringBuilder spannableStringBuilder2;
        int i8 = this.F - this.D;
        int i9 = this.G - this.E;
        this.h.setTextSize(this.A);
        int i10 = (int) ((this.A * 0.125f) + 0.5f);
        int i11 = i10 * 2;
        int i12 = i8 - i11;
        float f2 = this.r;
        if (f2 != Float.MIN_VALUE) {
            i12 = (int) (i12 * f2);
        }
        if (i12 <= 0) {
            Log.w("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
            return;
        }
        CharSequence charSequence = this.j;
        if (!this.t) {
            charSequence = charSequence.toString();
        } else {
            if (!this.u) {
                spannableStringBuilder2 = new SpannableStringBuilder(charSequence);
                int length = spannableStringBuilder2.length();
                AbsoluteSizeSpan[] absoluteSizeSpanArr = (AbsoluteSizeSpan[]) spannableStringBuilder2.getSpans(0, length, AbsoluteSizeSpan.class);
                RelativeSizeSpan[] relativeSizeSpanArr = (RelativeSizeSpan[]) spannableStringBuilder2.getSpans(0, length, RelativeSizeSpan.class);
                for (AbsoluteSizeSpan absoluteSizeSpan : absoluteSizeSpanArr) {
                    spannableStringBuilder2.removeSpan(absoluteSizeSpan);
                }
                for (RelativeSizeSpan relativeSizeSpan : relativeSizeSpanArr) {
                    spannableStringBuilder2.removeSpan(relativeSizeSpan);
                }
            } else if (this.B > 0.0f) {
                spannableStringBuilder2 = new SpannableStringBuilder(charSequence);
                spannableStringBuilder2.setSpan(new AbsoluteSizeSpan((int) this.B), 0, spannableStringBuilder2.length(), 16711680);
            }
            spannableStringBuilder = spannableStringBuilder2;
            alignment = this.k;
            if (alignment == null) {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            Layout.Alignment alignment2 = alignment;
            this.H = new StaticLayout(spannableStringBuilder, this.h, i12, alignment2, this.f, this.g, true);
            int height = this.H.getHeight();
            lineCount = this.H.getLineCount();
            i2 = 0;
            for (i = 0; i < lineCount; i++) {
                i2 = Math.max((int) Math.ceil(this.H.getLineWidth(i)), i2);
            }
            if (this.r != Float.MIN_VALUE || i2 >= i12) {
                i12 = i2;
            }
            int i13 = i12 + i11;
            f = this.p;
            if (f == Float.MIN_VALUE) {
                int round2 = Math.round(i8 * f) + this.D;
                int i14 = this.f74q;
                if (i14 == 2) {
                    round2 -= i13;
                } else if (i14 == 1) {
                    round2 = ((round2 * 2) - i13) / 2;
                }
                i4 = Math.max(round2, this.D);
                i3 = Math.min(i13 + i4, this.F);
            } else {
                i4 = (i8 - i13) / 2;
                i3 = i4 + i13;
            }
            i5 = i3 - i4;
            if (i5 > 0) {
                Log.w("SubtitlePainter", "Skipped drawing subtitle cue (invalid horizontal positioning)");
                return;
            }
            float f3 = this.m;
            if (f3 != Float.MIN_VALUE) {
                if (this.n == 0) {
                    round = Math.round(i9 * f3);
                    i7 = this.E;
                } else {
                    int lineBottom = this.H.getLineBottom(0) - this.H.getLineTop(0);
                    float f4 = this.m;
                    if (f4 >= 0.0f) {
                        round = Math.round(f4 * lineBottom);
                        i7 = this.E;
                    } else {
                        round = Math.round((f4 + 1.0f) * lineBottom);
                        i7 = this.G;
                    }
                }
                i6 = round + i7;
                int i15 = this.o;
                if (i15 == 2) {
                    i6 -= height;
                } else if (i15 == 1) {
                    i6 = ((i6 * 2) - height) / 2;
                }
                int i16 = i6 + height;
                int i17 = this.G;
                if (i16 > i17) {
                    i6 = i17 - height;
                } else {
                    int i18 = this.E;
                    if (i6 < i18) {
                        i6 = i18;
                    }
                }
            } else {
                i6 = (this.G - height) - ((int) (i9 * this.C));
            }
            this.H = new StaticLayout(spannableStringBuilder, this.h, i5, alignment2, this.f, this.g, true);
            this.I = i4;
            this.J = i6;
            this.K = i10;
            return;
        }
        spannableStringBuilder = charSequence;
        alignment = this.k;
        if (alignment == null) {
        }
        Layout.Alignment alignment22 = alignment;
        this.H = new StaticLayout(spannableStringBuilder, this.h, i12, alignment22, this.f, this.g, true);
        int height2 = this.H.getHeight();
        lineCount = this.H.getLineCount();
        i2 = 0;
        while (i < lineCount) {
        }
        if (this.r != Float.MIN_VALUE) {
        }
        i12 = i2;
        int i132 = i12 + i11;
        f = this.p;
        if (f == Float.MIN_VALUE) {
        }
        i5 = i3 - i4;
        if (i5 > 0) {
        }
    }

    public void a(com.google.android.exoplayer2.text.b bVar, boolean z, boolean z2, a aVar, float f, float f2, float f3, Canvas canvas, int i, int i2, int i3, int i4) {
        boolean z3 = bVar.c == null;
        int i5 = ViewCompat.MEASURED_STATE_MASK;
        if (z3) {
            if (!TextUtils.isEmpty(bVar.a)) {
                i5 = (!bVar.k || !z) ? aVar.c : bVar.l;
            } else {
                return;
            }
        }
        if (a(this.j, bVar.a) && a0.a(this.k, bVar.b) && this.l == bVar.c && this.m == bVar.d && this.n == bVar.e && a0.a(Integer.valueOf(this.o), Integer.valueOf(bVar.f)) && this.p == bVar.g && a0.a(Integer.valueOf(this.f74q), Integer.valueOf(bVar.h)) && this.r == bVar.i && this.s == bVar.j && this.t == z && this.u == z2 && this.v == aVar.a && this.w == aVar.b && this.x == i5 && this.z == aVar.d && this.y == aVar.e && a0.a(this.h.getTypeface(), aVar.f) && this.A == f && this.B == f2 && this.C == f3 && this.D == i && this.E == i2 && this.F == i3 && this.G == i4) {
            a(canvas, z3);
            return;
        }
        this.j = bVar.a;
        this.k = bVar.b;
        this.l = bVar.c;
        this.m = bVar.d;
        this.n = bVar.e;
        this.o = bVar.f;
        this.p = bVar.g;
        this.f74q = bVar.h;
        this.r = bVar.i;
        this.s = bVar.j;
        this.t = z;
        this.u = z2;
        this.v = aVar.a;
        this.w = aVar.b;
        this.x = i5;
        this.z = aVar.d;
        this.y = aVar.e;
        this.h.setTypeface(aVar.f);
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
    */
    private void a() {
        int i;
        float f;
        float f2;
        int i2 = this.F;
        int i3 = this.D;
        int i4 = this.G;
        int i5 = this.E;
        float f3 = i2 - i3;
        float f4 = i3 + (this.p * f3);
        float f5 = i4 - i5;
        float f6 = i5 + (this.m * f5);
        int round = Math.round(f3 * this.r);
        float f7 = this.s;
        int round2 = f7 != Float.MIN_VALUE ? Math.round(f5 * f7) : Math.round(round * (this.l.getHeight() / this.l.getWidth()));
        int i6 = this.o;
        if (i6 == 2) {
            f2 = round;
        } else {
            if (i6 == 1) {
                f2 = round / 2;
            }
            int round3 = Math.round(f4);
            i = this.f74q;
            if (i != 2) {
                f = round2;
            } else {
                if (i == 1) {
                    f = round2 / 2;
                }
                int round4 = Math.round(f6);
                this.L = new Rect(round3, round4, round + round3, round2 + round4);
            }
            f6 -= f;
            int round42 = Math.round(f6);
            this.L = new Rect(round3, round42, round + round3, round2 + round42);
        }
        f4 -= f2;
        int round32 = Math.round(f4);
        i = this.f74q;
        if (i != 2) {
        }
        f6 -= f;
        int round422 = Math.round(f6);
        this.L = new Rect(round32, round422, round + round32, round2 + round422);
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
                    RectF rectF = this.a;
                    int i2 = this.K;
                    rectF.left = lineLeft - i2;
                    rectF.right = i2 + lineRight;
                    rectF.top = lineTop;
                    rectF.bottom = staticLayout.getLineBottom(i);
                    RectF rectF2 = this.a;
                    lineTop = rectF2.bottom;
                    if (lineRight - lineLeft > 0.0f) {
                        float f = this.b;
                        canvas.drawRoundRect(rectF2, f, f, this.i);
                    }
                }
            }
            int i3 = this.z;
            boolean z = true;
            if (i3 == 1) {
                this.h.setStrokeJoin(Paint.Join.ROUND);
                this.h.setStrokeWidth(this.c);
                this.h.setColor(this.y);
                this.h.setStyle(Paint.Style.FILL_AND_STROKE);
                staticLayout.draw(canvas);
            } else if (i3 == 2) {
                TextPaint textPaint = this.h;
                float f2 = this.d;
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
                float f4 = this.d / 2.0f;
                this.h.setColor(this.v);
                this.h.setStyle(Paint.Style.FILL);
                float f5 = -f4;
                this.h.setShadowLayer(this.d, f5, f5, i5);
                staticLayout.draw(canvas);
                this.h.setShadowLayer(this.d, f4, f4, i4);
            }
            this.h.setColor(this.v);
            this.h.setStyle(Paint.Style.FILL);
            staticLayout.draw(canvas);
            this.h.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            canvas.restoreToCount(save);
        }
    }
}
