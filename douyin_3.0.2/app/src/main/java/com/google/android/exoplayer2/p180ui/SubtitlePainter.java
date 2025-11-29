package com.google.android.exoplayer2.p180ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import android.util.Log;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.text.CaptionStyleCompat;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.C2493ab;

/* renamed from: com.google.android.exoplayer2.ui.e */
/* loaded from: classes.dex */
final class SubtitlePainter {

    /* renamed from: a */
    private static final String f17947a = "SubtitlePainter";

    /* renamed from: b */
    private static final float f17948b = 0.125f;

    /* renamed from: A */
    private int f17949A;

    /* renamed from: B */
    private int f17950B;

    /* renamed from: C */
    private float f17951C;

    /* renamed from: D */
    private float f17952D;

    /* renamed from: E */
    private float f17953E;

    /* renamed from: F */
    private int f17954F;

    /* renamed from: G */
    private int f17955G;

    /* renamed from: H */
    private int f17956H;

    /* renamed from: I */
    private int f17957I;

    /* renamed from: J */
    private StaticLayout f17958J;

    /* renamed from: K */
    private int f17959K;

    /* renamed from: L */
    private int f17960L;

    /* renamed from: M */
    private int f17961M;

    /* renamed from: N */
    private Rect f17962N;

    /* renamed from: d */
    private final float f17964d;

    /* renamed from: e */
    private final float f17965e;

    /* renamed from: f */
    private final float f17966f;

    /* renamed from: g */
    private final float f17967g;

    /* renamed from: h */
    private final float f17968h;

    /* renamed from: i */
    private final float f17969i;

    /* renamed from: l */
    private CharSequence f17972l;

    /* renamed from: m */
    private Layout.Alignment f17973m;

    /* renamed from: n */
    private Bitmap f17974n;

    /* renamed from: o */
    private float f17975o;

    /* renamed from: p */
    private int f17976p;

    /* renamed from: q */
    private int f17977q;

    /* renamed from: r */
    private float f17978r;

    /* renamed from: s */
    private int f17979s;

    /* renamed from: t */
    private float f17980t;

    /* renamed from: u */
    private float f17981u;

    /* renamed from: v */
    private boolean f17982v;

    /* renamed from: w */
    private boolean f17983w;

    /* renamed from: x */
    private int f17984x;

    /* renamed from: y */
    private int f17985y;

    /* renamed from: z */
    private int f17986z;

    /* renamed from: c */
    private final RectF f17963c = new RectF();

    /* renamed from: j */
    private final TextPaint f17970j = new TextPaint();

    /* renamed from: k */
    private final Paint f17971k = new Paint();

    public SubtitlePainter(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{16843287, 16843288}, 0, 0);
        this.f17969i = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f17968h = obtainStyledAttributes.getFloat(1, 1.0f);
        obtainStyledAttributes.recycle();
        float round = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f17964d = round;
        this.f17965e = round;
        this.f17966f = round;
        this.f17967g = round;
        this.f17970j.setAntiAlias(true);
        this.f17970j.setSubpixelText(true);
        this.f17971k.setAntiAlias(true);
        this.f17971k.setStyle(Paint.Style.FILL);
    }

    /* renamed from: a */
    public void m20674a(Cue cue, boolean z, boolean z2, CaptionStyleCompat captionStyleCompat, float f, float f2, float f3, Canvas canvas, int i, int i2, int i3, int i4) {
        Canvas canvas2;
        boolean z3 = cue.f16976m == null;
        int i5 = ViewCompat.f3799s;
        if (z3) {
            if (!TextUtils.isEmpty(cue.f16974k)) {
                i5 = (!cue.f16984u || !z) ? captionStyleCompat.f16960j : cue.f16985v;
            } else {
                return;
            }
        }
        if (!m20673a(this.f17972l, cue.f16974k)) {
            canvas2 = canvas;
        } else if (!C2493ab.m20370a(this.f17973m, cue.f16975l) || this.f17974n != cue.f16976m || this.f17975o != cue.f16977n || this.f17976p != cue.f16978o) {
            canvas2 = canvas;
        } else if (!C2493ab.m20370a(Integer.valueOf(this.f17977q), Integer.valueOf(cue.f16979p)) || this.f17978r != cue.f16980q) {
            canvas2 = canvas;
        } else if (!C2493ab.m20370a(Integer.valueOf(this.f17979s), Integer.valueOf(cue.f16981r)) || this.f17980t != cue.f16982s || this.f17981u != cue.f16983t || this.f17982v != z || this.f17983w != z2 || this.f17984x != captionStyleCompat.f16958h || this.f17985y != captionStyleCompat.f16959i || this.f17986z != i5 || this.f17950B != captionStyleCompat.f16961k || this.f17949A != captionStyleCompat.f16962l) {
            canvas2 = canvas;
        } else if (C2493ab.m20370a(this.f17970j.getTypeface(), captionStyleCompat.f16963m) && this.f17951C == f && this.f17952D == f2 && this.f17953E == f3 && this.f17954F == i && this.f17955G == i2 && this.f17956H == i3 && this.f17957I == i4) {
            m20675a(canvas, z3);
            return;
        } else {
            canvas2 = canvas;
        }
        this.f17972l = cue.f16974k;
        this.f17973m = cue.f16975l;
        this.f17974n = cue.f16976m;
        this.f17975o = cue.f16977n;
        this.f17976p = cue.f16978o;
        this.f17977q = cue.f16979p;
        this.f17978r = cue.f16980q;
        this.f17979s = cue.f16981r;
        this.f17980t = cue.f16982s;
        this.f17981u = cue.f16983t;
        this.f17982v = z;
        this.f17983w = z2;
        this.f17984x = captionStyleCompat.f16958h;
        this.f17985y = captionStyleCompat.f16959i;
        this.f17986z = i5;
        this.f17950B = captionStyleCompat.f16961k;
        this.f17949A = captionStyleCompat.f16962l;
        this.f17970j.setTypeface(captionStyleCompat.f16963m);
        this.f17951C = f;
        this.f17952D = f2;
        this.f17953E = f3;
        this.f17954F = i;
        this.f17955G = i2;
        this.f17956H = i3;
        this.f17957I = i4;
        if (z3) {
            m20677a();
        } else {
            m20672b();
        }
        m20675a(canvas2, z3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private void m20677a() {
        String str;
        int i;
        int i2;
        int i3;
        int i4 = this.f17956H - this.f17954F;
        int i5 = this.f17957I - this.f17955G;
        this.f17970j.setTextSize(this.f17951C);
        int i6 = (int) ((this.f17951C * f17948b) + 0.5f);
        int i7 = i6 * 2;
        int i8 = i4 - i7;
        float f = this.f17980t;
        if (f != Float.MIN_VALUE) {
            i8 = (int) (i8 * f);
        }
        if (i8 <= 0) {
            Log.w(f17947a, "Skipped drawing subtitle cue (insufficient space)");
            return;
        }
        CharSequence charSequence = this.f17972l;
        if (!this.f17982v) {
            str = charSequence.toString();
        } else if (!this.f17983w) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            int length = spannableStringBuilder.length();
            AbsoluteSizeSpan[] absoluteSizeSpanArr = (AbsoluteSizeSpan[]) spannableStringBuilder.getSpans(0, length, AbsoluteSizeSpan.class);
            RelativeSizeSpan[] relativeSizeSpanArr = (RelativeSizeSpan[]) spannableStringBuilder.getSpans(0, length, RelativeSizeSpan.class);
            for (AbsoluteSizeSpan absoluteSizeSpan : absoluteSizeSpanArr) {
                spannableStringBuilder.removeSpan(absoluteSizeSpan);
            }
            for (RelativeSizeSpan relativeSizeSpan : relativeSizeSpanArr) {
                spannableStringBuilder.removeSpan(relativeSizeSpan);
            }
            str = spannableStringBuilder;
        } else if (this.f17952D > 0.0f) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence);
            spannableStringBuilder2.setSpan(new AbsoluteSizeSpan((int) this.f17952D), 0, spannableStringBuilder2.length(), 16711680);
            str = spannableStringBuilder2;
        } else {
            str = charSequence;
        }
        Layout.Alignment alignment = this.f17973m;
        if (alignment == null) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        this.f17958J = new StaticLayout(str, this.f17970j, i8, alignment, this.f17968h, this.f17969i, true);
        int height = this.f17958J.getHeight();
        int lineCount = this.f17958J.getLineCount();
        int i9 = 0;
        for (int i10 = 0; i10 < lineCount; i10++) {
            i9 = Math.max((int) Math.ceil(this.f17958J.getLineWidth(i10)), i9);
        }
        if (this.f17980t == Float.MIN_VALUE || i9 >= i8) {
            i8 = i9;
        }
        int i11 = i8 + i7;
        float f2 = this.f17978r;
        if (f2 != Float.MIN_VALUE) {
            int round = Math.round(i4 * f2) + this.f17954F;
            int i12 = this.f17979s;
            if (i12 == 2) {
                round -= i11;
            } else if (i12 == 1) {
                round = ((round * 2) - i11) / 2;
            }
            i2 = Math.max(round, this.f17954F);
            i = Math.min(i11 + i2, this.f17956H);
        } else {
            i2 = (i4 - i11) / 2;
            i = i2 + i11;
        }
        int i13 = i - i2;
        if (i13 <= 0) {
            Log.w(f17947a, "Skipped drawing subtitle cue (invalid horizontal positioning)");
            return;
        }
        float f3 = this.f17975o;
        if (f3 != Float.MIN_VALUE) {
            if (this.f17976p == 0) {
                i3 = Math.round(i5 * f3) + this.f17955G;
            } else {
                int lineBottom = this.f17958J.getLineBottom(0) - this.f17958J.getLineTop(0);
                float f4 = this.f17975o;
                i3 = f4 >= 0.0f ? Math.round(f4 * lineBottom) + this.f17955G : Math.round((f4 + 1.0f) * lineBottom) + this.f17957I;
            }
            int i14 = this.f17977q;
            if (i14 == 2) {
                i3 -= height;
            } else if (i14 == 1) {
                i3 = ((i3 * 2) - height) / 2;
            }
            int i15 = i3 + height;
            int i16 = this.f17957I;
            if (i15 > i16) {
                i3 = i16 - height;
            } else {
                int i17 = this.f17955G;
                if (i3 < i17) {
                    i3 = i17;
                }
            }
        } else {
            i3 = (this.f17957I - height) - ((int) (i5 * this.f17953E));
        }
        this.f17958J = new StaticLayout(str, this.f17970j, i13, alignment, this.f17968h, this.f17969i, true);
        this.f17959K = i2;
        this.f17960L = i3;
        this.f17961M = i6;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m20672b() {
        /*
            r7 = this;
            int r0 = r7.f17956H
            int r1 = r7.f17954F
            int r0 = r0 - r1
            int r2 = r7.f17957I
            int r3 = r7.f17955G
            int r2 = r2 - r3
            float r1 = (float) r1
            float r0 = (float) r0
            float r4 = r7.f17978r
            float r4 = r4 * r0
            float r1 = r1 + r4
            float r3 = (float) r3
            float r2 = (float) r2
            float r4 = r7.f17975o
            float r4 = r4 * r2
            float r3 = r3 + r4
            float r4 = r7.f17980t
            float r0 = r0 * r4
            int r0 = java.lang.Math.round(r0)
            float r4 = r7.f17981u
            r5 = 1
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r5 == 0) goto L_0x002e
            float r2 = r2 * r4
            int r2 = java.lang.Math.round(r2)
            goto L_0x0044
        L_0x002e:
            float r2 = (float) r0
            android.graphics.Bitmap r4 = r7.f17974n
            int r4 = r4.getHeight()
            float r4 = (float) r4
            android.graphics.Bitmap r5 = r7.f17974n
            int r5 = r5.getWidth()
            float r5 = (float) r5
            float r4 = r4 / r5
            float r2 = r2 * r4
            int r2 = java.lang.Math.round(r2)
        L_0x0044:
            int r4 = r7.f17977q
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
            int r4 = r7.f17979s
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
            r7.f17962N = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p180ui.SubtitlePainter.m20672b():void");
    }

    /* renamed from: a */
    private void m20675a(Canvas canvas, boolean z) {
        if (z) {
            m20676a(canvas);
        } else {
            m20671b(canvas);
        }
    }

    /* renamed from: a */
    private void m20676a(Canvas canvas) {
        StaticLayout staticLayout = this.f17958J;
        if (staticLayout != null) {
            int save = canvas.save();
            canvas.translate(this.f17959K, this.f17960L);
            if (Color.alpha(this.f17986z) > 0) {
                this.f17971k.setColor(this.f17986z);
                canvas.drawRect(-this.f17961M, 0.0f, staticLayout.getWidth() + this.f17961M, staticLayout.getHeight(), this.f17971k);
            }
            if (Color.alpha(this.f17985y) > 0) {
                this.f17971k.setColor(this.f17985y);
                float lineTop = staticLayout.getLineTop(0);
                int lineCount = staticLayout.getLineCount();
                for (int i = 0; i < lineCount; i++) {
                    float lineLeft = staticLayout.getLineLeft(i);
                    float lineRight = staticLayout.getLineRight(i);
                    RectF rectF = this.f17963c;
                    int i2 = this.f17961M;
                    rectF.left = lineLeft - i2;
                    rectF.right = i2 + lineRight;
                    rectF.top = lineTop;
                    rectF.bottom = staticLayout.getLineBottom(i);
                    lineTop = this.f17963c.bottom;
                    if (lineRight - lineLeft > 0.0f) {
                        RectF rectF2 = this.f17963c;
                        float f = this.f17964d;
                        canvas.drawRoundRect(rectF2, f, f, this.f17971k);
                    }
                }
            }
            int i3 = this.f17950B;
            boolean z = true;
            if (i3 == 1) {
                this.f17970j.setStrokeJoin(Paint.Join.ROUND);
                this.f17970j.setStrokeWidth(this.f17965e);
                this.f17970j.setColor(this.f17949A);
                this.f17970j.setStyle(Paint.Style.FILL_AND_STROKE);
                staticLayout.draw(canvas);
            } else if (i3 == 2) {
                TextPaint textPaint = this.f17970j;
                float f2 = this.f17966f;
                float f3 = this.f17967g;
                textPaint.setShadowLayer(f2, f3, f3, this.f17949A);
            } else if (i3 == 3 || i3 == 4) {
                if (this.f17950B != 3) {
                    z = false;
                }
                int i4 = -1;
                int i5 = z ? -1 : this.f17949A;
                if (z) {
                    i4 = this.f17949A;
                }
                float f4 = this.f17966f / 2.0f;
                this.f17970j.setColor(this.f17984x);
                this.f17970j.setStyle(Paint.Style.FILL);
                float f5 = -f4;
                this.f17970j.setShadowLayer(this.f17966f, f5, f5, i5);
                staticLayout.draw(canvas);
                this.f17970j.setShadowLayer(this.f17966f, f4, f4, i4);
            }
            this.f17970j.setColor(this.f17984x);
            this.f17970j.setStyle(Paint.Style.FILL);
            staticLayout.draw(canvas);
            this.f17970j.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            canvas.restoreToCount(save);
        }
    }

    /* renamed from: b */
    private void m20671b(Canvas canvas) {
        canvas.drawBitmap(this.f17974n, (Rect) null, this.f17962N, (Paint) null);
    }

    /* renamed from: a */
    private static boolean m20673a(CharSequence charSequence, CharSequence charSequence2) {
        return charSequence == charSequence2 || (charSequence != null && charSequence.equals(charSequence2));
    }
}
