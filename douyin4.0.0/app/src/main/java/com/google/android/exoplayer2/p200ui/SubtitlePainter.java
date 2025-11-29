package com.google.android.exoplayer2.p200ui;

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
import com.google.android.exoplayer2.util.C2855ab;

/* renamed from: com.google.android.exoplayer2.ui.e */
/* loaded from: classes.dex */
final class SubtitlePainter {

    /* renamed from: a */
    private static final String f19973a = "SubtitlePainter";

    /* renamed from: b */
    private static final float f19974b = 0.125f;

    /* renamed from: A */
    private int f19975A;

    /* renamed from: B */
    private int f19976B;

    /* renamed from: C */
    private float f19977C;

    /* renamed from: D */
    private float f19978D;

    /* renamed from: E */
    private float f19979E;

    /* renamed from: F */
    private int f19980F;

    /* renamed from: G */
    private int f19981G;

    /* renamed from: H */
    private int f19982H;

    /* renamed from: I */
    private int f19983I;

    /* renamed from: J */
    private StaticLayout f19984J;

    /* renamed from: K */
    private int f19985K;

    /* renamed from: L */
    private int f19986L;

    /* renamed from: M */
    private int f19987M;

    /* renamed from: N */
    private Rect f19988N;

    /* renamed from: d */
    private final float f19990d;

    /* renamed from: e */
    private final float f19991e;

    /* renamed from: f */
    private final float f19992f;

    /* renamed from: g */
    private final float f19993g;

    /* renamed from: h */
    private final float f19994h;

    /* renamed from: i */
    private final float f19995i;

    /* renamed from: l */
    private CharSequence f19998l;

    /* renamed from: m */
    private Layout.Alignment f19999m;

    /* renamed from: n */
    private Bitmap f20000n;

    /* renamed from: o */
    private float f20001o;

    /* renamed from: p */
    private int f20002p;

    /* renamed from: q */
    private int f20003q;

    /* renamed from: r */
    private float f20004r;

    /* renamed from: s */
    private int f20005s;

    /* renamed from: t */
    private float f20006t;

    /* renamed from: u */
    private float f20007u;

    /* renamed from: v */
    private boolean f20008v;

    /* renamed from: w */
    private boolean f20009w;

    /* renamed from: x */
    private int f20010x;

    /* renamed from: y */
    private int f20011y;

    /* renamed from: z */
    private int f20012z;

    /* renamed from: c */
    private final RectF f19989c = new RectF();

    /* renamed from: j */
    private final TextPaint f19996j = new TextPaint();

    /* renamed from: k */
    private final Paint f19997k = new Paint();

    public SubtitlePainter(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{16843287, 16843288}, 0, 0);
        this.f19995i = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f19994h = obtainStyledAttributes.getFloat(1, 1.0f);
        obtainStyledAttributes.recycle();
        float round = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f19990d = round;
        this.f19991e = round;
        this.f19992f = round;
        this.f19993g = round;
        this.f19996j.setAntiAlias(true);
        this.f19996j.setSubpixelText(true);
        this.f19997k.setAntiAlias(true);
        this.f19997k.setStyle(Paint.Style.FILL);
    }

    /* renamed from: a */
    public void m23259a(Cue cue, boolean z, boolean z2, CaptionStyleCompat captionStyleCompat, float f, float f2, float f3, Canvas canvas, int i, int i2, int i3, int i4) {
        Canvas canvas2;
        boolean z3 = cue.f19002m == null;
        int i5 = ViewCompat.f5179s;
        if (z3) {
            if (!TextUtils.isEmpty(cue.f19000k)) {
                i5 = (!cue.f19010u || !z) ? captionStyleCompat.f18986j : cue.f19011v;
            } else {
                return;
            }
        }
        if (!m23258a(this.f19998l, cue.f19000k)) {
            canvas2 = canvas;
        } else if (!C2855ab.m22955a(this.f19999m, cue.f19001l) || this.f20000n != cue.f19002m || this.f20001o != cue.f19003n || this.f20002p != cue.f19004o) {
            canvas2 = canvas;
        } else if (!C2855ab.m22955a(Integer.valueOf(this.f20003q), Integer.valueOf(cue.f19005p)) || this.f20004r != cue.f19006q) {
            canvas2 = canvas;
        } else if (!C2855ab.m22955a(Integer.valueOf(this.f20005s), Integer.valueOf(cue.f19007r)) || this.f20006t != cue.f19008s || this.f20007u != cue.f19009t || this.f20008v != z || this.f20009w != z2 || this.f20010x != captionStyleCompat.f18984h || this.f20011y != captionStyleCompat.f18985i || this.f20012z != i5 || this.f19976B != captionStyleCompat.f18987k || this.f19975A != captionStyleCompat.f18988l) {
            canvas2 = canvas;
        } else if (C2855ab.m22955a(this.f19996j.getTypeface(), captionStyleCompat.f18989m) && this.f19977C == f && this.f19978D == f2 && this.f19979E == f3 && this.f19980F == i && this.f19981G == i2 && this.f19982H == i3 && this.f19983I == i4) {
            m23260a(canvas, z3);
            return;
        } else {
            canvas2 = canvas;
        }
        this.f19998l = cue.f19000k;
        this.f19999m = cue.f19001l;
        this.f20000n = cue.f19002m;
        this.f20001o = cue.f19003n;
        this.f20002p = cue.f19004o;
        this.f20003q = cue.f19005p;
        this.f20004r = cue.f19006q;
        this.f20005s = cue.f19007r;
        this.f20006t = cue.f19008s;
        this.f20007u = cue.f19009t;
        this.f20008v = z;
        this.f20009w = z2;
        this.f20010x = captionStyleCompat.f18984h;
        this.f20011y = captionStyleCompat.f18985i;
        this.f20012z = i5;
        this.f19976B = captionStyleCompat.f18987k;
        this.f19975A = captionStyleCompat.f18988l;
        this.f19996j.setTypeface(captionStyleCompat.f18989m);
        this.f19977C = f;
        this.f19978D = f2;
        this.f19979E = f3;
        this.f19980F = i;
        this.f19981G = i2;
        this.f19982H = i3;
        this.f19983I = i4;
        if (z3) {
            m23262a();
        } else {
            m23257b();
        }
        m23260a(canvas2, z3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private void m23262a() {
        String str;
        int i;
        int i2;
        int i3;
        int i4 = this.f19982H - this.f19980F;
        int i5 = this.f19983I - this.f19981G;
        this.f19996j.setTextSize(this.f19977C);
        int i6 = (int) ((this.f19977C * f19974b) + 0.5f);
        int i7 = i6 * 2;
        int i8 = i4 - i7;
        float f = this.f20006t;
        if (f != Float.MIN_VALUE) {
            i8 = (int) (i8 * f);
        }
        if (i8 <= 0) {
            Log.w(f19973a, "Skipped drawing subtitle cue (insufficient space)");
            return;
        }
        CharSequence charSequence = this.f19998l;
        if (!this.f20008v) {
            str = charSequence.toString();
        } else if (!this.f20009w) {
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
        } else if (this.f19978D > 0.0f) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence);
            spannableStringBuilder2.setSpan(new AbsoluteSizeSpan((int) this.f19978D), 0, spannableStringBuilder2.length(), 16711680);
            str = spannableStringBuilder2;
        } else {
            str = charSequence;
        }
        Layout.Alignment alignment = this.f19999m;
        if (alignment == null) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        this.f19984J = new StaticLayout(str, this.f19996j, i8, alignment, this.f19994h, this.f19995i, true);
        int height = this.f19984J.getHeight();
        int lineCount = this.f19984J.getLineCount();
        int i9 = 0;
        for (int i10 = 0; i10 < lineCount; i10++) {
            i9 = Math.max((int) Math.ceil(this.f19984J.getLineWidth(i10)), i9);
        }
        if (this.f20006t == Float.MIN_VALUE || i9 >= i8) {
            i8 = i9;
        }
        int i11 = i8 + i7;
        float f2 = this.f20004r;
        if (f2 != Float.MIN_VALUE) {
            int round = Math.round(i4 * f2) + this.f19980F;
            int i12 = this.f20005s;
            if (i12 == 2) {
                round -= i11;
            } else if (i12 == 1) {
                round = ((round * 2) - i11) / 2;
            }
            i2 = Math.max(round, this.f19980F);
            i = Math.min(i11 + i2, this.f19982H);
        } else {
            i2 = (i4 - i11) / 2;
            i = i2 + i11;
        }
        int i13 = i - i2;
        if (i13 <= 0) {
            Log.w(f19973a, "Skipped drawing subtitle cue (invalid horizontal positioning)");
            return;
        }
        float f3 = this.f20001o;
        if (f3 != Float.MIN_VALUE) {
            if (this.f20002p == 0) {
                i3 = Math.round(i5 * f3) + this.f19981G;
            } else {
                int lineBottom = this.f19984J.getLineBottom(0) - this.f19984J.getLineTop(0);
                float f4 = this.f20001o;
                i3 = f4 >= 0.0f ? Math.round(f4 * lineBottom) + this.f19981G : Math.round((f4 + 1.0f) * lineBottom) + this.f19983I;
            }
            int i14 = this.f20003q;
            if (i14 == 2) {
                i3 -= height;
            } else if (i14 == 1) {
                i3 = ((i3 * 2) - height) / 2;
            }
            int i15 = i3 + height;
            int i16 = this.f19983I;
            if (i15 > i16) {
                i3 = i16 - height;
            } else {
                int i17 = this.f19981G;
                if (i3 < i17) {
                    i3 = i17;
                }
            }
        } else {
            i3 = (this.f19983I - height) - ((int) (i5 * this.f19979E));
        }
        this.f19984J = new StaticLayout(str, this.f19996j, i13, alignment, this.f19994h, this.f19995i, true);
        this.f19985K = i2;
        this.f19986L = i3;
        this.f19987M = i6;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m23257b() {
        /*
            r7 = this;
            int r0 = r7.f19982H
            int r1 = r7.f19980F
            int r0 = r0 - r1
            int r2 = r7.f19983I
            int r3 = r7.f19981G
            int r2 = r2 - r3
            float r1 = (float) r1
            float r0 = (float) r0
            float r4 = r7.f20004r
            float r4 = r4 * r0
            float r1 = r1 + r4
            float r3 = (float) r3
            float r2 = (float) r2
            float r4 = r7.f20001o
            float r4 = r4 * r2
            float r3 = r3 + r4
            float r4 = r7.f20006t
            float r0 = r0 * r4
            int r0 = java.lang.Math.round(r0)
            float r4 = r7.f20007u
            r5 = 1
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r5 == 0) goto L_0x002e
            float r2 = r2 * r4
            int r2 = java.lang.Math.round(r2)
            goto L_0x0044
        L_0x002e:
            float r2 = (float) r0
            android.graphics.Bitmap r4 = r7.f20000n
            int r4 = r4.getHeight()
            float r4 = (float) r4
            android.graphics.Bitmap r5 = r7.f20000n
            int r5 = r5.getWidth()
            float r5 = (float) r5
            float r4 = r4 / r5
            float r2 = r2 * r4
            int r2 = java.lang.Math.round(r2)
        L_0x0044:
            int r4 = r7.f20003q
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
            int r4 = r7.f20005s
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
            r7.f19988N = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p200ui.SubtitlePainter.m23257b():void");
    }

    /* renamed from: a */
    private void m23260a(Canvas canvas, boolean z) {
        if (z) {
            m23261a(canvas);
        } else {
            m23256b(canvas);
        }
    }

    /* renamed from: a */
    private void m23261a(Canvas canvas) {
        StaticLayout staticLayout = this.f19984J;
        if (staticLayout != null) {
            int save = canvas.save();
            canvas.translate(this.f19985K, this.f19986L);
            if (Color.alpha(this.f20012z) > 0) {
                this.f19997k.setColor(this.f20012z);
                canvas.drawRect(-this.f19987M, 0.0f, staticLayout.getWidth() + this.f19987M, staticLayout.getHeight(), this.f19997k);
            }
            if (Color.alpha(this.f20011y) > 0) {
                this.f19997k.setColor(this.f20011y);
                float lineTop = staticLayout.getLineTop(0);
                int lineCount = staticLayout.getLineCount();
                for (int i = 0; i < lineCount; i++) {
                    float lineLeft = staticLayout.getLineLeft(i);
                    float lineRight = staticLayout.getLineRight(i);
                    RectF rectF = this.f19989c;
                    int i2 = this.f19987M;
                    rectF.left = lineLeft - i2;
                    rectF.right = i2 + lineRight;
                    rectF.top = lineTop;
                    rectF.bottom = staticLayout.getLineBottom(i);
                    lineTop = this.f19989c.bottom;
                    if (lineRight - lineLeft > 0.0f) {
                        RectF rectF2 = this.f19989c;
                        float f = this.f19990d;
                        canvas.drawRoundRect(rectF2, f, f, this.f19997k);
                    }
                }
            }
            int i3 = this.f19976B;
            boolean z = true;
            if (i3 == 1) {
                this.f19996j.setStrokeJoin(Paint.Join.ROUND);
                this.f19996j.setStrokeWidth(this.f19991e);
                this.f19996j.setColor(this.f19975A);
                this.f19996j.setStyle(Paint.Style.FILL_AND_STROKE);
                staticLayout.draw(canvas);
            } else if (i3 == 2) {
                TextPaint textPaint = this.f19996j;
                float f2 = this.f19992f;
                float f3 = this.f19993g;
                textPaint.setShadowLayer(f2, f3, f3, this.f19975A);
            } else if (i3 == 3 || i3 == 4) {
                if (this.f19976B != 3) {
                    z = false;
                }
                int i4 = -1;
                int i5 = z ? -1 : this.f19975A;
                if (z) {
                    i4 = this.f19975A;
                }
                float f4 = this.f19992f / 2.0f;
                this.f19996j.setColor(this.f20010x);
                this.f19996j.setStyle(Paint.Style.FILL);
                float f5 = -f4;
                this.f19996j.setShadowLayer(this.f19992f, f5, f5, i5);
                staticLayout.draw(canvas);
                this.f19996j.setShadowLayer(this.f19992f, f4, f4, i4);
            }
            this.f19996j.setColor(this.f20010x);
            this.f19996j.setStyle(Paint.Style.FILL);
            staticLayout.draw(canvas);
            this.f19996j.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            canvas.restoreToCount(save);
        }
    }

    /* renamed from: b */
    private void m23256b(Canvas canvas) {
        canvas.drawBitmap(this.f20000n, (Rect) null, this.f19988N, (Paint) null);
    }

    /* renamed from: a */
    private static boolean m23258a(CharSequence charSequence, CharSequence charSequence2) {
        return charSequence == charSequence2 || (charSequence != null && charSequence.equals(charSequence2));
    }
}
