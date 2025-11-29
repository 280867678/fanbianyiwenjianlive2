package com.google.android.exoplayer2.p338ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.tencent.smtt.sdk.WebView;

/* renamed from: com.google.android.exoplayer2.ui.SubtitlePainter */
/* loaded from: classes.dex */
public final class SubtitlePainter {

    /* renamed from: A */
    public int f19001A;

    /* renamed from: B */
    public int f19002B;

    /* renamed from: C */
    public int f19003C;

    /* renamed from: D */
    public int f19004D;

    /* renamed from: E */
    public StaticLayout f19005E;

    /* renamed from: F */
    public StaticLayout f19006F;

    /* renamed from: G */
    public int f19007G;

    /* renamed from: H */
    public int f19008H;

    /* renamed from: I */
    public int f19009I;

    /* renamed from: J */
    public Rect f19010J;

    /* renamed from: a */
    public final float f19011a;

    /* renamed from: b */
    public final float f19012b;

    /* renamed from: c */
    public final float f19013c;

    /* renamed from: d */
    public final float f19014d;

    /* renamed from: e */
    public final float f19015e;

    /* renamed from: f */
    public final TextPaint f19016f = new TextPaint();

    /* renamed from: g */
    public final Paint f19017g = new Paint();

    /* renamed from: h */
    public final Paint f19018h = new Paint();
    @Nullable

    /* renamed from: i */
    public CharSequence f19019i;
    @Nullable

    /* renamed from: j */
    public Layout.Alignment f19020j;
    @Nullable

    /* renamed from: k */
    public Bitmap f19021k;

    /* renamed from: l */
    public float f19022l;

    /* renamed from: m */
    public int f19023m;

    /* renamed from: n */
    public int f19024n;

    /* renamed from: o */
    public float f19025o;

    /* renamed from: p */
    public int f19026p;

    /* renamed from: q */
    public float f19027q;

    /* renamed from: r */
    public float f19028r;

    /* renamed from: s */
    public int f19029s;

    /* renamed from: t */
    public int f19030t;

    /* renamed from: u */
    public int f19031u;

    /* renamed from: v */
    public int f19032v;

    /* renamed from: w */
    public int f19033w;

    /* renamed from: x */
    public float f19034x;

    /* renamed from: y */
    public float f19035y;

    /* renamed from: z */
    public float f19036z;

    public SubtitlePainter(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{16843287, 16843288}, 0, 0);
        this.f19015e = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f19014d = obtainStyledAttributes.getFloat(1, 1.0f);
        obtainStyledAttributes.recycle();
        float round = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f19011a = round;
        this.f19012b = round;
        this.f19013c = round;
        this.f19016f.setAntiAlias(true);
        this.f19016f.setSubpixelText(true);
        this.f19017g.setAntiAlias(true);
        this.f19017g.setStyle(Paint.Style.FILL);
        this.f19018h.setAntiAlias(true);
        this.f19018h.setFilterBitmap(true);
    }

    /* renamed from: a */
    public void m26070a(Cue cue, CaptionStyleCompat captionStyleCompat, float f, float f2, float f3, Canvas canvas, int i, int i2, int i3, int i4) {
        boolean z = cue.f18014e == null;
        int i5 = WebView.NIGHT_MODE_COLOR;
        if (z) {
            if (!TextUtils.isEmpty(cue.f18011b)) {
                i5 = cue.f18022m ? cue.f18023n : captionStyleCompat.f18690d;
            } else {
                return;
            }
        }
        if (m26069a(this.f19019i, cue.f18011b) && Util.m25334a(this.f19020j, cue.f18012c) && this.f19021k == cue.f18014e && this.f19022l == cue.f18015f && this.f19023m == cue.f18016g && Util.m25334a(Integer.valueOf(this.f19024n), Integer.valueOf(cue.f18017h)) && this.f19025o == cue.f18018i && Util.m25334a(Integer.valueOf(this.f19026p), Integer.valueOf(cue.f18019j)) && this.f19027q == cue.f18020k && this.f19028r == cue.f18021l && this.f19029s == captionStyleCompat.f18688b && this.f19030t == captionStyleCompat.f18689c && this.f19031u == i5 && this.f19033w == captionStyleCompat.f18691e && this.f19032v == captionStyleCompat.f18692f && Util.m25334a(this.f19016f.getTypeface(), captionStyleCompat.f18693g) && this.f19034x == f && this.f19035y == f2 && this.f19036z == f3 && this.f19001A == i && this.f19002B == i2 && this.f19003C == i3 && this.f19004D == i4) {
            m26071a(canvas, z);
            return;
        }
        this.f19019i = cue.f18011b;
        this.f19020j = cue.f18012c;
        this.f19021k = cue.f18014e;
        this.f19022l = cue.f18015f;
        this.f19023m = cue.f18016g;
        this.f19024n = cue.f18017h;
        this.f19025o = cue.f18018i;
        this.f19026p = cue.f18019j;
        this.f19027q = cue.f18020k;
        this.f19028r = cue.f18021l;
        this.f19029s = captionStyleCompat.f18688b;
        this.f19030t = captionStyleCompat.f18689c;
        this.f19031u = i5;
        this.f19033w = captionStyleCompat.f18691e;
        this.f19032v = captionStyleCompat.f18692f;
        this.f19016f.setTypeface(captionStyleCompat.f18693g);
        this.f19034x = f;
        this.f19035y = f2;
        this.f19036z = f3;
        this.f19001A = i;
        this.f19002B = i2;
        this.f19003C = i3;
        this.f19004D = i4;
        if (z) {
            Assertions.m25717a(this.f19019i);
            m26068b();
        } else {
            Assertions.m25717a(this.f19021k);
            m26073a();
        }
        m26071a(canvas, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01a9  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m26068b() {
        /*
            Method dump skipped, instructions count: 496
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p338ui.SubtitlePainter.m26068b():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m26073a() {
        /*
            r7 = this;
            android.graphics.Bitmap r0 = r7.f19021k
            int r1 = r7.f19003C
            int r2 = r7.f19001A
            int r1 = r1 - r2
            int r3 = r7.f19004D
            int r4 = r7.f19002B
            int r3 = r3 - r4
            float r2 = (float) r2
            float r1 = (float) r1
            float r5 = r7.f19025o
            float r5 = r5 * r1
            float r2 = r2 + r5
            float r4 = (float) r4
            float r3 = (float) r3
            float r5 = r7.f19022l
            float r5 = r5 * r3
            float r4 = r4 + r5
            float r5 = r7.f19027q
            float r1 = r1 * r5
            int r1 = java.lang.Math.round(r1)
            float r5 = r7.f19028r
            r6 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r6 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r6 == 0) goto L32
            float r3 = r3 * r5
            int r0 = java.lang.Math.round(r3)
            goto L44
        L32:
            float r3 = (float) r1
            int r5 = r0.getHeight()
            float r5 = (float) r5
            int r0 = r0.getWidth()
            float r0 = (float) r0
            float r5 = r5 / r0
            float r3 = r3 * r5
            int r0 = java.lang.Math.round(r3)
        L44:
            int r3 = r7.f19026p
            r5 = 1
            r6 = 2
            if (r3 != r6) goto L4d
            float r3 = (float) r1
        L4b:
            float r2 = r2 - r3
            goto L53
        L4d:
            if (r3 != r5) goto L53
            int r3 = r1 / 2
            float r3 = (float) r3
            goto L4b
        L53:
            int r2 = java.lang.Math.round(r2)
            int r3 = r7.f19024n
            if (r3 != r6) goto L5e
            float r3 = (float) r0
        L5c:
            float r4 = r4 - r3
            goto L64
        L5e:
            if (r3 != r5) goto L64
            int r3 = r0 / 2
            float r3 = (float) r3
            goto L5c
        L64:
            int r3 = java.lang.Math.round(r4)
            android.graphics.Rect r4 = new android.graphics.Rect
            int r1 = r1 + r2
            int r0 = r0 + r3
            r4.<init>(r2, r3, r1, r0)
            r7.f19010J = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p338ui.SubtitlePainter.m26073a():void");
    }

    /* renamed from: a */
    public final void m26071a(Canvas canvas, boolean z) {
        if (z) {
            m26067b(canvas);
            return;
        }
        Assertions.m25717a(this.f19010J);
        Assertions.m25717a(this.f19021k);
        m26072a(canvas);
    }

    /* renamed from: a */
    public final void m26072a(Canvas canvas) {
        canvas.drawBitmap(this.f19021k, (Rect) null, this.f19010J, this.f19018h);
    }

    /* renamed from: a */
    public static boolean m26069a(@Nullable CharSequence charSequence, @Nullable CharSequence charSequence2) {
        return charSequence == charSequence2 || (charSequence != null && charSequence.equals(charSequence2));
    }

    /* renamed from: b */
    public final void m26067b(Canvas canvas) {
        StaticLayout staticLayout = this.f19005E;
        StaticLayout staticLayout2 = this.f19006F;
        if (staticLayout != null && staticLayout2 != null) {
            int save = canvas.save();
            canvas.translate(this.f19007G, this.f19008H);
            if (Color.alpha(this.f19031u) > 0) {
                this.f19017g.setColor(this.f19031u);
                canvas.drawRect(-this.f19009I, 0.0f, staticLayout.getWidth() + this.f19009I, staticLayout.getHeight(), this.f19017g);
            }
            int i = this.f19033w;
            boolean z = true;
            if (i == 1) {
                this.f19016f.setStrokeJoin(Paint.Join.ROUND);
                this.f19016f.setStrokeWidth(this.f19011a);
                this.f19016f.setColor(this.f19032v);
                this.f19016f.setStyle(Paint.Style.FILL_AND_STROKE);
                staticLayout2.draw(canvas);
            } else if (i == 2) {
                TextPaint textPaint = this.f19016f;
                float f = this.f19012b;
                float f2 = this.f19013c;
                textPaint.setShadowLayer(f, f2, f2, this.f19032v);
            } else if (i == 3 || i == 4) {
                if (this.f19033w != 3) {
                    z = false;
                }
                int i2 = -1;
                int i3 = z ? -1 : this.f19032v;
                if (z) {
                    i2 = this.f19032v;
                }
                float f3 = this.f19012b / 2.0f;
                this.f19016f.setColor(this.f19029s);
                this.f19016f.setStyle(Paint.Style.FILL);
                float f4 = -f3;
                this.f19016f.setShadowLayer(this.f19012b, f4, f4, i3);
                staticLayout2.draw(canvas);
                this.f19016f.setShadowLayer(this.f19012b, f3, f3, i2);
            }
            this.f19016f.setColor(this.f19029s);
            this.f19016f.setStyle(Paint.Style.FILL);
            staticLayout.draw(canvas);
            this.f19016f.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            canvas.restoreToCount(save);
        }
    }
}
