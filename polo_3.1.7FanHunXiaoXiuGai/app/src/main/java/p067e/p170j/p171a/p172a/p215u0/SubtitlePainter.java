package p067e.p170j.p171a.p172a.p215u0;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.support.p004v7.widget.helper.ItemTouchHelper;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.RelativeSizeSpan;
import p067e.p170j.p171a.p172a.p205s0.CaptionStyleCompat;
import p067e.p170j.p171a.p172a.p205s0.Cue;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;

/* renamed from: e.j.a.a.u0.e */
/* loaded from: classes.dex */
public final class SubtitlePainter {

    /* renamed from: A */
    public float f16121A;

    /* renamed from: B */
    public int f16122B;

    /* renamed from: C */
    public int f16123C;

    /* renamed from: D */
    public int f16124D;

    /* renamed from: E */
    public int f16125E;

    /* renamed from: F */
    public StaticLayout f16126F;

    /* renamed from: G */
    public int f16127G;

    /* renamed from: H */
    public int f16128H;

    /* renamed from: I */
    public int f16129I;

    /* renamed from: J */
    public Rect f16130J;

    /* renamed from: a */
    public final float f16131a;

    /* renamed from: b */
    public final float f16132b;

    /* renamed from: c */
    public final float f16133c;

    /* renamed from: d */
    public final float f16134d;

    /* renamed from: e */
    public final float f16135e;

    /* renamed from: f */
    public final TextPaint f16136f = new TextPaint();

    /* renamed from: g */
    public final Paint f16137g = new Paint();

    /* renamed from: h */
    public CharSequence f16138h;

    /* renamed from: i */
    public Layout.Alignment f16139i;

    /* renamed from: j */
    public Bitmap f16140j;

    /* renamed from: k */
    public float f16141k;

    /* renamed from: l */
    public int f16142l;

    /* renamed from: m */
    public int f16143m;

    /* renamed from: n */
    public float f16144n;

    /* renamed from: o */
    public int f16145o;

    /* renamed from: p */
    public float f16146p;

    /* renamed from: q */
    public float f16147q;

    /* renamed from: r */
    public boolean f16148r;

    /* renamed from: s */
    public boolean f16149s;

    /* renamed from: t */
    public int f16150t;

    /* renamed from: u */
    public int f16151u;

    /* renamed from: v */
    public int f16152v;

    /* renamed from: w */
    public int f16153w;

    /* renamed from: x */
    public int f16154x;

    /* renamed from: y */
    public float f16155y;

    /* renamed from: z */
    public float f16156z;

    public SubtitlePainter(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{16843287, 16843288}, 0, 0);
        this.f16135e = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f16134d = obtainStyledAttributes.getFloat(1, 1.0f);
        obtainStyledAttributes.recycle();
        float round = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f16131a = round;
        this.f16132b = round;
        this.f16133c = round;
        this.f16136f.setAntiAlias(true);
        this.f16136f.setSubpixelText(true);
        this.f16137g.setAntiAlias(true);
        this.f16137g.setStyle(Paint.Style.FILL);
    }

    /* renamed from: a */
    public void m6616a(Cue bVar, boolean z, boolean z2, CaptionStyleCompat aVar, float f, float f2, float f3, Canvas canvas, int i, int i2, int i3, int i4) {
        boolean z3 = bVar.f15734d == null;
        int i5 = -16777216;
        if (z3) {
            if (!TextUtils.isEmpty(bVar.f15732b)) {
                i5 = (!bVar.f15742l || !z) ? aVar.f15728c : bVar.f15743m;
            } else {
                return;
            }
        }
        if (m6615a(this.f16138h, bVar.f15732b) && C4643i0.m6264a(this.f16139i, bVar.f15733c) && this.f16140j == bVar.f15734d && this.f16141k == bVar.f15735e && this.f16142l == bVar.f15736f && C4643i0.m6264a(Integer.valueOf(this.f16143m), Integer.valueOf(bVar.f15737g)) && this.f16144n == bVar.f15738h && C4643i0.m6264a(Integer.valueOf(this.f16145o), Integer.valueOf(bVar.f15739i)) && this.f16146p == bVar.f15740j && this.f16147q == bVar.f15741k && this.f16148r == z && this.f16149s == z2 && this.f16150t == aVar.f15726a && this.f16151u == aVar.f15727b && this.f16152v == i5 && this.f16154x == aVar.f15729d && this.f16153w == aVar.f15730e && C4643i0.m6264a(this.f16136f.getTypeface(), aVar.f15731f) && this.f16155y == f && this.f16156z == f2 && this.f16121A == f3 && this.f16122B == i && this.f16123C == i2 && this.f16124D == i3 && this.f16125E == i4) {
            m6617a(canvas, z3);
            return;
        }
        this.f16138h = bVar.f15732b;
        this.f16139i = bVar.f15733c;
        this.f16140j = bVar.f15734d;
        this.f16141k = bVar.f15735e;
        this.f16142l = bVar.f15736f;
        this.f16143m = bVar.f15737g;
        this.f16144n = bVar.f15738h;
        this.f16145o = bVar.f15739i;
        this.f16146p = bVar.f15740j;
        this.f16147q = bVar.f15741k;
        this.f16148r = z;
        this.f16149s = z2;
        this.f16150t = aVar.f15726a;
        this.f16151u = aVar.f15727b;
        this.f16152v = i5;
        this.f16154x = aVar.f15729d;
        this.f16153w = aVar.f15730e;
        this.f16136f.setTypeface(aVar.f15731f);
        this.f16155y = f;
        this.f16156z = f2;
        this.f16121A = f3;
        this.f16122B = i;
        this.f16123C = i2;
        this.f16124D = i3;
        this.f16125E = i4;
        if (z3) {
            m6614b();
        } else {
            m6619a();
        }
        m6617a(canvas, z3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* renamed from: b */
    public final void m6614b() {
        String str;
        String str2;
        int i;
        int i2;
        int i3;
        int round;
        int i4;
        SpannableStringBuilder spannableStringBuilder;
        int i5 = this.f16124D - this.f16122B;
        int i6 = this.f16125E - this.f16123C;
        this.f16136f.setTextSize(this.f16155y);
        int i7 = (int) ((this.f16155y * 0.125f) + 0.5f);
        int i8 = i7 * 2;
        int i9 = i5 - i8;
        float f = this.f16146p;
        if (f != Float.MIN_VALUE) {
            i9 = (int) (i9 * f);
        }
        if (i9 <= 0) {
            C4646o.m6182d("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
            return;
        }
        CharSequence charSequence = this.f16138h;
        if (!this.f16148r) {
            str = charSequence.toString();
        } else {
            if (!this.f16149s) {
                spannableStringBuilder = new SpannableStringBuilder(charSequence);
                int length = spannableStringBuilder.length();
                AbsoluteSizeSpan[] absoluteSizeSpanArr = (AbsoluteSizeSpan[]) spannableStringBuilder.getSpans(0, length, AbsoluteSizeSpan.class);
                RelativeSizeSpan[] relativeSizeSpanArr = (RelativeSizeSpan[]) spannableStringBuilder.getSpans(0, length, RelativeSizeSpan.class);
                for (AbsoluteSizeSpan absoluteSizeSpan : absoluteSizeSpanArr) {
                    spannableStringBuilder.removeSpan(absoluteSizeSpan);
                }
                for (RelativeSizeSpan relativeSizeSpan : relativeSizeSpanArr) {
                    spannableStringBuilder.removeSpan(relativeSizeSpan);
                }
            } else {
                str = charSequence;
                if (this.f16156z > 0.0f) {
                    spannableStringBuilder = new SpannableStringBuilder(charSequence);
                    spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) this.f16156z), 0, spannableStringBuilder.length(), ItemTouchHelper.ACTION_MODE_DRAG_MASK);
                }
            }
            str = spannableStringBuilder;
        }
        if (Color.alpha(this.f16151u) > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str);
            spannableStringBuilder2.setSpan(new BackgroundColorSpan(this.f16151u), 0, spannableStringBuilder2.length(), ItemTouchHelper.ACTION_MODE_DRAG_MASK);
            str2 = spannableStringBuilder2;
        } else {
            str2 = str;
        }
        Layout.Alignment alignment = this.f16139i;
        if (alignment == null) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        this.f16126F = new StaticLayout(str2, this.f16136f, i9, alignment, this.f16134d, this.f16135e, true);
        int height = this.f16126F.getHeight();
        int lineCount = this.f16126F.getLineCount();
        int i10 = 0;
        for (int i11 = 0; i11 < lineCount; i11++) {
            i10 = Math.max((int) Math.ceil(this.f16126F.getLineWidth(i11)), i10);
        }
        if (this.f16146p == Float.MIN_VALUE || i10 >= i9) {
            i9 = i10;
        }
        int i12 = i9 + i8;
        float f2 = this.f16144n;
        if (f2 != Float.MIN_VALUE) {
            int round2 = Math.round(i5 * f2) + this.f16122B;
            int i13 = this.f16145o;
            if (i13 == 2) {
                round2 -= i12;
            } else if (i13 == 1) {
                round2 = ((round2 * 2) - i12) / 2;
            }
            i2 = Math.max(round2, this.f16122B);
            i = Math.min(i12 + i2, this.f16124D);
        } else {
            i2 = ((i5 - i12) / 2) + this.f16122B;
            i = i2 + i12;
        }
        int i14 = i - i2;
        if (i14 <= 0) {
            C4646o.m6182d("SubtitlePainter", "Skipped drawing subtitle cue (invalid horizontal positioning)");
            return;
        }
        float f3 = this.f16141k;
        if (f3 != Float.MIN_VALUE) {
            if (this.f16142l == 0) {
                round = Math.round(i6 * f3);
                i4 = this.f16123C;
            } else {
                int lineBottom = this.f16126F.getLineBottom(0) - this.f16126F.getLineTop(0);
                float f4 = this.f16141k;
                if (f4 >= 0.0f) {
                    round = Math.round(f4 * lineBottom);
                    i4 = this.f16123C;
                } else {
                    round = Math.round((f4 + 1.0f) * lineBottom);
                    i4 = this.f16125E;
                }
            }
            i3 = round + i4;
            int i15 = this.f16143m;
            if (i15 == 2) {
                i3 -= height;
            } else if (i15 == 1) {
                i3 = ((i3 * 2) - height) / 2;
            }
            int i16 = i3 + height;
            int i17 = this.f16125E;
            if (i16 > i17) {
                i3 = i17 - height;
            } else {
                int i18 = this.f16123C;
                if (i3 < i18) {
                    i3 = i18;
                }
            }
        } else {
            i3 = (this.f16125E - height) - ((int) (i6 * this.f16121A));
        }
        this.f16126F = new StaticLayout(str2, this.f16136f, i14, alignment, this.f16134d, this.f16135e, true);
        this.f16127G = i2;
        this.f16128H = i3;
        this.f16129I = i7;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m6619a() {
        /*
            r7 = this;
            int r0 = r7.f16124D
            int r1 = r7.f16122B
            int r0 = r0 - r1
            int r2 = r7.f16125E
            int r3 = r7.f16123C
            int r2 = r2 - r3
            float r1 = (float) r1
            float r0 = (float) r0
            float r4 = r7.f16144n
            float r4 = r4 * r0
            float r1 = r1 + r4
            float r3 = (float) r3
            float r2 = (float) r2
            float r4 = r7.f16141k
            float r4 = r4 * r2
            float r3 = r3 + r4
            float r4 = r7.f16146p
            float r0 = r0 * r4
            int r0 = java.lang.Math.round(r0)
            float r4 = r7.f16147q
            r5 = 1
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r5 == 0) goto L_0x002e
            float r2 = r2 * r4
            int r2 = java.lang.Math.round(r2)
            goto L_0x0044
        L_0x002e:
            float r2 = (float) r0
            android.graphics.Bitmap r4 = r7.f16140j
            int r4 = r4.getHeight()
            float r4 = (float) r4
            android.graphics.Bitmap r5 = r7.f16140j
            int r5 = r5.getWidth()
            float r5 = (float) r5
            float r4 = r4 / r5
            float r2 = r2 * r4
            int r2 = java.lang.Math.round(r2)
        L_0x0044:
            int r4 = r7.f16143m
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
            int r4 = r7.f16145o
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
            r7.f16130J = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p171a.p172a.p215u0.SubtitlePainter.m6619a():void");
    }

    /* renamed from: a */
    public final void m6617a(Canvas canvas, boolean z) {
        if (z) {
            m6613b(canvas);
        } else {
            m6618a(canvas);
        }
    }

    /* renamed from: a */
    public final void m6618a(Canvas canvas) {
        canvas.drawBitmap(this.f16140j, (Rect) null, this.f16130J, (Paint) null);
    }

    /* renamed from: a */
    public static boolean m6615a(CharSequence charSequence, CharSequence charSequence2) {
        return charSequence == charSequence2 || (charSequence != null && charSequence.equals(charSequence2));
    }

    /* renamed from: b */
    public final void m6613b(Canvas canvas) {
        StaticLayout staticLayout = this.f16126F;
        if (staticLayout != null) {
            int save = canvas.save();
            canvas.translate(this.f16127G, this.f16128H);
            if (Color.alpha(this.f16152v) > 0) {
                this.f16137g.setColor(this.f16152v);
                canvas.drawRect(-this.f16129I, 0.0f, staticLayout.getWidth() + this.f16129I, staticLayout.getHeight(), this.f16137g);
            }
            int i = this.f16154x;
            boolean z = true;
            if (i == 1) {
                this.f16136f.setStrokeJoin(Paint.Join.ROUND);
                this.f16136f.setStrokeWidth(this.f16131a);
                this.f16136f.setColor(this.f16153w);
                this.f16136f.setStyle(Paint.Style.FILL_AND_STROKE);
                staticLayout.draw(canvas);
            } else if (i == 2) {
                TextPaint textPaint = this.f16136f;
                float f = this.f16132b;
                float f2 = this.f16133c;
                textPaint.setShadowLayer(f, f2, f2, this.f16153w);
            } else if (i == 3 || i == 4) {
                if (this.f16154x != 3) {
                    z = false;
                }
                int i2 = -1;
                int i3 = z ? -1 : this.f16153w;
                if (z) {
                    i2 = this.f16153w;
                }
                float f3 = this.f16132b / 2.0f;
                this.f16136f.setColor(this.f16150t);
                this.f16136f.setStyle(Paint.Style.FILL);
                float f4 = -f3;
                this.f16136f.setShadowLayer(this.f16132b, f4, f4, i3);
                staticLayout.draw(canvas);
                this.f16136f.setShadowLayer(this.f16132b, f3, f3, i2);
            }
            this.f16136f.setColor(this.f16150t);
            this.f16136f.setStyle(Paint.Style.FILL);
            staticLayout.draw(canvas);
            this.f16136f.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            canvas.restoreToCount(save);
        }
    }
}
