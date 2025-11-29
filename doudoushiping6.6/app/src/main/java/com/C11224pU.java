package com;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.ViewGroup;
import arm.a6;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/* compiled from: ۢۖۢۢۢۢۢۖۖۢۖۖۖۢۢۢۖۢۢۖۢۖۢۢۢۖۖۖۢۖ */
/* renamed from: com.pU */
/* loaded from: classes6.dex */
public class C11224pU extends ViewGroup {

    /* renamed from: a */
    public Paint f38376a;

    /* renamed from: b */
    public Matrix f38377b;

    /* renamed from: c */
    public List<a6> f38378c;

    /* renamed from: d */
    public int f38379d;

    /* renamed from: e */
    public int f38380e;

    /* renamed from: f */
    public int f38381f;

    /* renamed from: g */
    public int f38382g;

    /* renamed from: h */
    public boolean f38383h;

    /* renamed from: i */
    public float f38384i;

    /* renamed from: j */
    public float f38385j;

    /* renamed from: k */
    public float f38386k;

    /* renamed from: l */
    public long f38387l;

    public C11224pU(Context context) {
        this(context, null, 0);
    }

    public C11224pU(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C11224pU(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f38376a = new Paint();
        this.f38377b = new Matrix();
        this.f38378c = new ArrayList();
        this.f38387l = 0L;
        this.f38376a.setAntiAlias(true);
        this.f38379d = C11458rl.m33513a(50.0f);
        int nextInt = new Random().nextInt(16777215) | (-16777216);
        this.f38380e = nextInt;
        this.f38381f = nextInt - 200;
        this.f38385j = 0.4f;
        this.f38386k = 1.0f;
        this.f38384i = 1.0f;
        this.f38382g = 45;
        this.f38383h = true;
        setTag("70,25,1.4,1.4,-26\n100,5,1.4,1.2,15\n420,0,1.15,1,-10\n520,10,1.7,1.5,20\n220,0,1,1,-15");
    }

    /* renamed from: a */
    public int m34211a(int i, int i2) {
        if (i2 >= 0 && i2 <= 255) {
            return (i & 16777215) | (i2 << 24);
        }
        throw new IllegalArgumentException("alpha must be between 0 and 255.");
    }

    /* renamed from: b */
    public final void m34210b(int i, int i2) {
        int a = m34211a(this.f38380e, (int) (this.f38385j * 255.0f));
        int a2 = m34211a(this.f38381f, (int) (this.f38385j * 255.0f));
        double d = i;
        double d2 = i2 * this.f38386k;
        Double.isNaN(d);
        Double.isNaN(d);
        Double.isNaN(d2);
        Double.isNaN(d2);
        double sqrt = Math.sqrt((d2 * d2) + (d * d)) / 2.0d;
        double d3 = this.f38382g;
        Double.isNaN(d3);
        double sin = Math.sin((d3 * 6.283185307179586d) / 360.0d) * sqrt;
        double d4 = this.f38382g;
        Double.isNaN(d4);
        double cos = Math.cos((d4 * 6.283185307179586d) / 360.0d) * sqrt;
        Paint paint = this.f38376a;
        Double.isNaN(d);
        double d5 = d / 2.0d;
        Double.isNaN(d2);
        double d6 = d2 / 2.0d;
        paint.setShader(new LinearGradient((int) (d5 - cos), (int) (d6 - sin), (int) (d5 + cos), (int) (d6 + sin), a, a2, Shader.TileMode.CLAMP));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0045  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m34209c(int r18, int r19) {
        /*
            r17 = this;
            r0 = r17
            java.util.List<arm.a6> r1 = r0.f38378c
            r1.clear()
            java.lang.Object r1 = r17.getTag()
            boolean r1 = r1 instanceof java.lang.String
            r2 = 2
            if (r1 == 0) goto L95
            java.lang.Object r1 = r17.getTag()
            java.lang.String r1 = r1.toString()
            java.lang.String r3 = "\\s+"
            java.lang.String[] r1 = r1.split(r3)
            java.lang.Object r4 = r17.getTag()
            java.lang.String r5 = "-1"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L31
            java.lang.String r1 = "70,25,1.4,1.4,-26\n100,5,1.4,1.2,15\n420,0,1.15,1,-10\n520,10,1.7,1.5,20\n220,0,1,1,-15"
        L2c:
            java.lang.String[] r1 = r1.split(r3)
            goto L40
        L31:
            java.lang.Object r4 = r17.getTag()
            java.lang.String r5 = "-2"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L40
            java.lang.String r1 = "0,0,1,0.5,90\n90,0,1,0.5,90"
            goto L2c
        L40:
            int r3 = r1.length
            r4 = 0
            r5 = 0
        L43:
            if (r5 >= r3) goto Lbe
            r6 = r1[r5]
            java.lang.String r7 = "\\s*,\\s*"
            java.lang.String[] r6 = r6.split(r7)
            int r7 = r6.length
            r8 = 5
            if (r7 != r8) goto L92
            java.util.List<arm.a6> r7 = r0.f38378c
            com.t r15 = new com.t
            r8 = r6[r4]
            float r8 = java.lang.Float.parseFloat(r8)
            int r9 = com.C11458rl.m33513a(r8)
            r8 = 1
            r8 = r6[r8]
            float r8 = java.lang.Float.parseFloat(r8)
            int r10 = com.C11458rl.m33513a(r8)
            r8 = 4
            r8 = r6[r8]
            float r8 = java.lang.Float.parseFloat(r8)
            int r11 = com.C11458rl.m33513a(r8)
            r8 = r6[r2]
            float r12 = java.lang.Float.parseFloat(r8)
            r8 = 3
            r6 = r6[r8]
            float r13 = java.lang.Float.parseFloat(r6)
            int r6 = r0.f38379d
            int r16 = r6 / 2
            r8 = r15
            r14 = r18
            r6 = r15
            r15 = r19
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16)
            r7.add(r6)
        L92:
            int r5 = r5 + 1
            goto L43
        L95:
            java.util.List<arm.a6> r1 = r0.f38378c
            com.t r12 = new com.t
            r3 = 1112014848(0x42480000, float:50.0)
            int r4 = com.C11458rl.m33513a(r3)
            r3 = 0
            int r5 = com.C11458rl.m33513a(r3)
            r3 = 1084227584(0x40a00000, float:5.0)
            int r6 = com.C11458rl.m33513a(r3)
            r7 = 1071225242(0x3fd9999a, float:1.7)
            r8 = 1073741824(0x40000000, float:2.0)
            int r3 = r0.f38379d
            int r11 = r3 / 2
            r3 = r12
            r9 = r18
            r10 = r19
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r1.add(r12)
        Lbe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C11224pU.m34209c(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        super.dispatchDraw(canvas);
        if (this.f38378c.size() > 0 && this.f38376a != null) {
            int height = getHeight();
            long currentTimeMillis = System.currentTimeMillis();
            for (C12057t tVar : this.f38378c) {
                this.f38377b.reset();
                canvas.save();
                long j = this.f38387l;
                if (j > 0) {
                    float f4 = tVar.f40969f;
                    if (f4 != 0.0f) {
                        float f5 = tVar.f40967d - (((this.f38384i * f4) * ((float) (currentTimeMillis - j))) / 1000.0f);
                        if ((-f4) > 0.0f) {
                            f5 %= tVar.f40965b / 2;
                        } else {
                            while (f5 < 0.0f) {
                                f5 += tVar.f40965b / 2;
                            }
                        }
                        tVar.f40967d = f5;
                        float f6 = height;
                        this.f38377b.setTranslate(f5, (1.0f - this.f38386k) * f6);
                        f3 = -f5;
                        f2 = -tVar.f40968e;
                        f = (1.0f - this.f38386k) * f6;
                        canvas.translate(f3, f2 - f);
                        this.f38376a.getShader().setLocalMatrix(this.f38377b);
                        canvas.drawPath(tVar.f40964a, this.f38376a);
                        canvas.restore();
                    }
                }
                float f7 = height;
                this.f38377b.setTranslate(tVar.f40967d, (1.0f - this.f38386k) * f7);
                f3 = -tVar.f40967d;
                f2 = -tVar.f40968e;
                f = (1.0f - this.f38386k) * f7;
                canvas.translate(f3, f2 - f);
                this.f38376a.getShader().setLocalMatrix(this.f38377b);
                canvas.drawPath(tVar.f40964a, this.f38376a);
                canvas.restore();
            }
            this.f38387l = currentTimeMillis;
        }
        if (this.f38383h) {
            invalidate();
        }
    }

    public int getCloseColor() {
        return this.f38381f;
    }

    public float getColorAlpha() {
        return this.f38385j;
    }

    public int getGradientAngle() {
        return this.f38382g;
    }

    public float getProgress() {
        return this.f38386k;
    }

    public int getStartColor() {
        return this.f38380e;
    }

    public float getVelocity() {
        return this.f38384i;
    }

    public int getWaveHeight() {
        return this.f38379d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m34209c(i, i2);
        m34210b(i, i2);
    }

    public void setCloseColor(int i) {
        this.f38381f = i;
        if (!this.f38378c.isEmpty()) {
            m34210b(getWidth(), getHeight());
        }
    }

    public void setCloseColorId(int i) {
    }

    public void setColorAlpha(float f) {
        this.f38385j = f;
        if (!this.f38378c.isEmpty()) {
            m34210b(getWidth(), getHeight());
        }
    }

    public void setGradientAngle(int i) {
        this.f38382g = i;
        if (!this.f38378c.isEmpty()) {
            m34210b(getWidth(), getHeight());
        }
    }

    public void setProgress(float f) {
        this.f38386k = f;
        if (this.f38376a != null) {
            m34210b(getWidth(), getHeight());
        }
    }

    public void setStartColor(int i) {
        this.f38380e = i;
        if (!this.f38378c.isEmpty()) {
            m34210b(getWidth(), getHeight());
        }
    }

    public void setStartColorId(int i) {
    }

    public void setVelocity(float f) {
        this.f38384i = f;
    }

    public void setWaveHeight(int i) {
        this.f38379d = C11458rl.m33513a(i);
        if (!this.f38378c.isEmpty()) {
            m34209c(getWidth(), getHeight());
        }
    }

    public void setWaves(String str) {
        setTag(str);
        if (this.f38387l > 0) {
            m34209c(getWidth(), getHeight());
        }
    }
}
