package e.j.a.a.u0;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.support.v7.widget.helper.ItemTouchHelper;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.RelativeSizeSpan;
import e.j.a.a.s0.a;
import e.j.a.a.s0.b;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.o;

/* compiled from: SubtitlePainter.java */
/* loaded from: classes.dex */
public final class e {
    public float A;
    public int B;
    public int C;
    public int D;
    public int E;
    public StaticLayout F;
    public int G;
    public int H;
    public int I;
    public Rect J;

    /* renamed from: a  reason: collision with root package name */
    public final float f10629a;

    /* renamed from: b  reason: collision with root package name */
    public final float f10630b;

    /* renamed from: c  reason: collision with root package name */
    public final float f10631c;

    /* renamed from: d  reason: collision with root package name */
    public final float f10632d;

    /* renamed from: e  reason: collision with root package name */
    public final float f10633e;

    /* renamed from: f  reason: collision with root package name */
    public final TextPaint f10634f = new TextPaint();

    /* renamed from: g  reason: collision with root package name */
    public final Paint f10635g = new Paint();

    /* renamed from: h  reason: collision with root package name */
    public CharSequence f10636h;

    /* renamed from: i  reason: collision with root package name */
    public Layout.Alignment f10637i;
    public Bitmap j;
    public float k;
    public int l;
    public int m;
    public float n;
    public int o;
    public float p;
    public float q;
    public boolean r;
    public boolean s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public float y;
    public float z;

    public e(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{16843287, 16843288}, 0, 0);
        this.f10633e = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f10632d = obtainStyledAttributes.getFloat(1, 1.0f);
        obtainStyledAttributes.recycle();
        float round = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f10629a = round;
        this.f10630b = round;
        this.f10631c = round;
        this.f10634f.setAntiAlias(true);
        this.f10634f.setSubpixelText(true);
        this.f10635g.setAntiAlias(true);
        this.f10635g.setStyle(Paint.Style.FILL);
    }

    public void a(b bVar, boolean z, boolean z2, a aVar, float f2, float f3, float f4, Canvas canvas, int i2, int i3, int i4, int i5) {
        boolean z3 = bVar.f10385d == null;
        int i6 = -16777216;
        if (z3) {
            if (!TextUtils.isEmpty(bVar.f10383b)) {
                i6 = (!bVar.l || !z) ? aVar.f10379c : bVar.m;
            } else {
                return;
            }
        }
        if (a(this.f10636h, bVar.f10383b) && i0.a(this.f10637i, bVar.f10384c) && this.j == bVar.f10385d && this.k == bVar.f10386e && this.l == bVar.f10387f && i0.a(Integer.valueOf(this.m), Integer.valueOf(bVar.f10388g)) && this.n == bVar.f10389h && i0.a(Integer.valueOf(this.o), Integer.valueOf(bVar.f10390i)) && this.p == bVar.j && this.q == bVar.k && this.r == z && this.s == z2 && this.t == aVar.f10377a && this.u == aVar.f10378b && this.v == i6 && this.x == aVar.f10380d && this.w == aVar.f10381e && i0.a(this.f10634f.getTypeface(), aVar.f10382f) && this.y == f2 && this.z == f3 && this.A == f4 && this.B == i2 && this.C == i3 && this.D == i4 && this.E == i5) {
            a(canvas, z3);
            return;
        }
        this.f10636h = bVar.f10383b;
        this.f10637i = bVar.f10384c;
        this.j = bVar.f10385d;
        this.k = bVar.f10386e;
        this.l = bVar.f10387f;
        this.m = bVar.f10388g;
        this.n = bVar.f10389h;
        this.o = bVar.f10390i;
        this.p = bVar.j;
        this.q = bVar.k;
        this.r = z;
        this.s = z2;
        this.t = aVar.f10377a;
        this.u = aVar.f10378b;
        this.v = i6;
        this.x = aVar.f10380d;
        this.w = aVar.f10381e;
        this.f10634f.setTypeface(aVar.f10382f);
        this.y = f2;
        this.z = f3;
        this.A = f4;
        this.B = i2;
        this.C = i3;
        this.D = i4;
        this.E = i5;
        if (z3) {
            b();
        } else {
            a();
        }
        a(canvas, z3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v13 */
    public final void b() {
        String str;
        String str2;
        int i2;
        int i3;
        int i4;
        int round;
        int i5;
        SpannableStringBuilder spannableStringBuilder;
        int i6 = this.D - this.B;
        int i7 = this.E - this.C;
        this.f10634f.setTextSize(this.y);
        int i8 = (int) ((this.y * 0.125f) + 0.5f);
        int i9 = i8 * 2;
        int i10 = i6 - i9;
        float f2 = this.p;
        if (f2 != Float.MIN_VALUE) {
            i10 = (int) (i10 * f2);
        }
        if (i10 <= 0) {
            o.d("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
            return;
        }
        CharSequence charSequence = this.f10636h;
        if (!this.r) {
            str = charSequence.toString();
        } else {
            if (!this.s) {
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
                if (this.z > 0.0f) {
                    spannableStringBuilder = new SpannableStringBuilder(charSequence);
                    spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) this.z), 0, spannableStringBuilder.length(), ItemTouchHelper.ACTION_MODE_DRAG_MASK);
                }
            }
            str = spannableStringBuilder;
        }
        if (Color.alpha(this.u) > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str);
            spannableStringBuilder2.setSpan(new BackgroundColorSpan(this.u), 0, spannableStringBuilder2.length(), ItemTouchHelper.ACTION_MODE_DRAG_MASK);
            str2 = spannableStringBuilder2;
        } else {
            str2 = str;
        }
        Layout.Alignment alignment = this.f10637i;
        if (alignment == null) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        this.F = new StaticLayout(str2, this.f10634f, i10, alignment, this.f10632d, this.f10633e, true);
        int height = this.F.getHeight();
        int lineCount = this.F.getLineCount();
        int i11 = 0;
        for (int i12 = 0; i12 < lineCount; i12++) {
            i11 = Math.max((int) Math.ceil(this.F.getLineWidth(i12)), i11);
        }
        if (this.p == Float.MIN_VALUE || i11 >= i10) {
            i10 = i11;
        }
        int i13 = i10 + i9;
        float f3 = this.n;
        if (f3 != Float.MIN_VALUE) {
            int round2 = Math.round(i6 * f3) + this.B;
            int i14 = this.o;
            if (i14 == 2) {
                round2 -= i13;
            } else if (i14 == 1) {
                round2 = ((round2 * 2) - i13) / 2;
            }
            i3 = Math.max(round2, this.B);
            i2 = Math.min(i13 + i3, this.D);
        } else {
            i3 = ((i6 - i13) / 2) + this.B;
            i2 = i3 + i13;
        }
        int i15 = i2 - i3;
        if (i15 <= 0) {
            o.d("SubtitlePainter", "Skipped drawing subtitle cue (invalid horizontal positioning)");
            return;
        }
        float f4 = this.k;
        if (f4 != Float.MIN_VALUE) {
            if (this.l == 0) {
                round = Math.round(i7 * f4);
                i5 = this.C;
            } else {
                int lineBottom = this.F.getLineBottom(0) - this.F.getLineTop(0);
                float f5 = this.k;
                if (f5 >= 0.0f) {
                    round = Math.round(f5 * lineBottom);
                    i5 = this.C;
                } else {
                    round = Math.round((f5 + 1.0f) * lineBottom);
                    i5 = this.E;
                }
            }
            i4 = round + i5;
            int i16 = this.m;
            if (i16 == 2) {
                i4 -= height;
            } else if (i16 == 1) {
                i4 = ((i4 * 2) - height) / 2;
            }
            int i17 = i4 + height;
            int i18 = this.E;
            if (i17 > i18) {
                i4 = i18 - height;
            } else {
                int i19 = this.C;
                if (i4 < i19) {
                    i4 = i19;
                }
            }
        } else {
            i4 = (this.E - height) - ((int) (i7 * this.A));
        }
        this.F = new StaticLayout(str2, this.f10634f, i15, alignment, this.f10632d, this.f10633e, true);
        this.G = i3;
        this.H = i4;
        this.I = i8;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() {
        /*
            r7 = this;
            int r0 = r7.D
            int r1 = r7.B
            int r0 = r0 - r1
            int r2 = r7.E
            int r3 = r7.C
            int r2 = r2 - r3
            float r1 = (float) r1
            float r0 = (float) r0
            float r4 = r7.n
            float r4 = r4 * r0
            float r1 = r1 + r4
            float r3 = (float) r3
            float r2 = (float) r2
            float r4 = r7.k
            float r4 = r4 * r2
            float r3 = r3 + r4
            float r4 = r7.p
            float r0 = r0 * r4
            int r0 = java.lang.Math.round(r0)
            float r4 = r7.q
            r5 = 1
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r5 == 0) goto L_0x002e
            float r2 = r2 * r4
            int r2 = java.lang.Math.round(r2)
            goto L_0x0044
        L_0x002e:
            float r2 = (float) r0
            android.graphics.Bitmap r4 = r7.j
            int r4 = r4.getHeight()
            float r4 = (float) r4
            android.graphics.Bitmap r5 = r7.j
            int r5 = r5.getWidth()
            float r5 = (float) r5
            float r4 = r4 / r5
            float r2 = r2 * r4
            int r2 = java.lang.Math.round(r2)
        L_0x0044:
            int r4 = r7.m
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
            int r4 = r7.o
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
            r7.J = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.u0.e.a():void");
    }

    public final void a(Canvas canvas, boolean z) {
        if (z) {
            b(canvas);
        } else {
            a(canvas);
        }
    }

    public final void a(Canvas canvas) {
        canvas.drawBitmap(this.j, (Rect) null, this.J, (Paint) null);
    }

    public static boolean a(CharSequence charSequence, CharSequence charSequence2) {
        return charSequence == charSequence2 || (charSequence != null && charSequence.equals(charSequence2));
    }

    public final void b(Canvas canvas) {
        StaticLayout staticLayout = this.F;
        if (staticLayout != null) {
            int save = canvas.save();
            canvas.translate(this.G, this.H);
            if (Color.alpha(this.v) > 0) {
                this.f10635g.setColor(this.v);
                canvas.drawRect(-this.I, 0.0f, staticLayout.getWidth() + this.I, staticLayout.getHeight(), this.f10635g);
            }
            int i2 = this.x;
            boolean z = true;
            if (i2 == 1) {
                this.f10634f.setStrokeJoin(Paint.Join.ROUND);
                this.f10634f.setStrokeWidth(this.f10629a);
                this.f10634f.setColor(this.w);
                this.f10634f.setStyle(Paint.Style.FILL_AND_STROKE);
                staticLayout.draw(canvas);
            } else if (i2 == 2) {
                TextPaint textPaint = this.f10634f;
                float f2 = this.f10630b;
                float f3 = this.f10631c;
                textPaint.setShadowLayer(f2, f3, f3, this.w);
            } else if (i2 == 3 || i2 == 4) {
                if (this.x != 3) {
                    z = false;
                }
                int i3 = -1;
                int i4 = z ? -1 : this.w;
                if (z) {
                    i3 = this.w;
                }
                float f4 = this.f10630b / 2.0f;
                this.f10634f.setColor(this.t);
                this.f10634f.setStyle(Paint.Style.FILL);
                float f5 = -f4;
                this.f10634f.setShadowLayer(this.f10630b, f5, f5, i4);
                staticLayout.draw(canvas);
                this.f10634f.setShadowLayer(this.f10630b, f4, f4, i3);
            }
            this.f10634f.setColor(this.t);
            this.f10634f.setStyle(Paint.Style.FILL);
            staticLayout.draw(canvas);
            this.f10634f.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            canvas.restoreToCount(save);
        }
    }
}
