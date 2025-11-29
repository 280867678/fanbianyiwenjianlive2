package com.tencent.liteav.renderer;

import android.graphics.Matrix;
import android.os.Handler;
import android.view.TextureView;
import com.tencent.liteav.basic.log.TXCLog;
import com.xiaomi.mipush.sdk.C16737c;

/* renamed from: com.tencent.liteav.renderer.e */
/* loaded from: classes5.dex */
public class C12923e {

    /* renamed from: a */
    private TextureView f45108a;

    /* renamed from: b */
    private Handler f45109b;

    /* renamed from: c */
    private int f45110c;

    /* renamed from: d */
    private int f45111d;

    /* renamed from: e */
    private int f45112e = 640;

    /* renamed from: f */
    private int f45113f = 480;

    /* renamed from: g */
    private int f45114g = 0;

    /* renamed from: h */
    private int f45115h = 0;

    /* renamed from: i */
    private int f45116i = 1;

    /* renamed from: j */
    private int f45117j = 0;

    /* renamed from: k */
    private float f45118k = 1.0f;

    /* renamed from: l */
    private int f45119l = 0;

    public C12923e(TextureView textureView) {
        this.f45110c = 0;
        this.f45111d = 0;
        this.f45108a = textureView;
        this.f45110c = textureView.getWidth();
        this.f45111d = textureView.getHeight();
        this.f45109b = new Handler(textureView.getContext().getMainLooper());
    }

    /* renamed from: a */
    public void m27912a(final int i) {
        try {
            this.f45109b.post(new Runnable() { // from class: com.tencent.liteav.renderer.e.1
                @Override // java.lang.Runnable
                public void run() {
                    C12923e.this.m27908b(i);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x005f, code lost:
        if (r6 < r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0061, code lost:
        r4 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0073, code lost:
        if (r6 < r0) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007e  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m27908b(int r6) {
        /*
            r5 = this;
            r5.f45116i = r6
            android.view.TextureView r0 = r5.f45108a
            if (r0 == 0) goto L8f
            r0 = 1
            r1 = 90
            r2 = 270(0x10e, float:3.78E-43)
            r3 = 180(0xb4, float:2.52E-43)
            r4 = 1065353216(0x3f800000, float:1.0)
            if (r6 != r0) goto L39
            int r6 = r5.f45117j
            if (r6 == 0) goto L77
            if (r6 != r3) goto L19
            goto L77
        L19:
            if (r6 == r2) goto L1d
            if (r6 != r1) goto L77
        L1d:
            int r6 = r5.f45114g
            if (r6 == 0) goto L38
            int r0 = r5.f45115h
            if (r0 != 0) goto L26
            goto L38
        L26:
            int r1 = r5.f45111d
            float r1 = (float) r1
            float r6 = (float) r6
            float r1 = r1 / r6
            int r6 = r5.f45110c
            float r6 = (float) r6
            float r0 = (float) r0
            float r6 = r6 / r0
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 <= 0) goto L36
        L34:
            r4 = r6
            goto L77
        L36:
            r4 = r1
            goto L77
        L38:
            return
        L39:
            if (r6 != 0) goto L77
            int r6 = r5.f45114g
            if (r6 == 0) goto L76
            int r6 = r5.f45115h
            if (r6 != 0) goto L44
            goto L76
        L44:
            int r6 = r5.f45117j
            if (r6 == 0) goto L63
            if (r6 != r3) goto L4b
            goto L63
        L4b:
            if (r6 == r2) goto L4f
            if (r6 != r1) goto L77
        L4f:
            int r6 = r5.f45111d
            float r6 = (float) r6
            int r0 = r5.f45114g
            float r0 = (float) r0
            float r6 = r6 / r0
            int r0 = r5.f45110c
            float r0 = (float) r0
            int r1 = r5.f45115h
            float r1 = (float) r1
            float r0 = r0 / r1
            int r1 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r1 >= 0) goto L34
        L61:
            r4 = r0
            goto L77
        L63:
            int r6 = r5.f45111d
            float r6 = (float) r6
            int r0 = r5.f45115h
            float r0 = (float) r0
            float r6 = r6 / r0
            int r0 = r5.f45110c
            float r0 = (float) r0
            int r1 = r5.f45114g
            float r1 = (float) r1
            float r0 = r0 / r1
            int r1 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r1 >= 0) goto L34
            goto L61
        L76:
            return
        L77:
            float r6 = r5.f45118k
            r0 = 0
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 >= 0) goto L7f
            float r4 = -r4
        L7f:
            android.view.TextureView r6 = r5.f45108a
            r6.setScaleX(r4)
            android.view.TextureView r6 = r5.f45108a
            float r0 = java.lang.Math.abs(r4)
            r6.setScaleY(r0)
            r5.f45118k = r4
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.renderer.C12923e.m27908b(int):void");
    }

    /* renamed from: c */
    public void m27905c(final int i) {
        try {
            this.f45109b.post(new Runnable() { // from class: com.tencent.liteav.renderer.e.2
                @Override // java.lang.Runnable
                public void run() {
                    C12923e.this.m27902d(i);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
        if (r5 > r2) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
        r1 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0043, code lost:
        r1 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0049, code lost:
        if (r5 < r2) goto L20;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m27902d(int r5) {
        /*
            r4 = this;
            int r5 = r5 % 360
            r4.f45117j = r5
            android.view.TextureView r0 = r4.f45108a
            if (r0 == 0) goto L8e
            r0 = 1
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r5 == 0) goto L4d
            r2 = 180(0xb4, float:2.52E-43)
            if (r5 != r2) goto L12
            goto L4d
        L12:
            r2 = 270(0x10e, float:3.78E-43)
            if (r5 == r2) goto L1a
            r2 = 90
            if (r5 != r2) goto L76
        L1a:
            int r2 = r4.f45114g
            if (r2 == 0) goto L4c
            int r2 = r4.f45115h
            if (r2 != 0) goto L23
            goto L4c
        L23:
            android.view.TextureView r2 = r4.f45108a
            int r5 = 360 - r5
            float r5 = (float) r5
            r2.setRotation(r5)
            int r5 = r4.f45111d
            float r5 = (float) r5
            int r2 = r4.f45114g
            float r2 = (float) r2
            float r5 = r5 / r2
            int r2 = r4.f45110c
            float r2 = (float) r2
            int r3 = r4.f45115h
            float r3 = (float) r3
            float r2 = r2 / r3
            int r3 = r4.f45116i
            if (r3 != r0) goto L45
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 <= 0) goto L43
        L41:
            r1 = r2
            goto L76
        L43:
            r1 = r5
            goto L76
        L45:
            if (r3 != 0) goto L76
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 >= 0) goto L43
            goto L41
        L4c:
            return
        L4d:
            android.view.TextureView r2 = r4.f45108a
            int r5 = 360 - r5
            float r5 = (float) r5
            r2.setRotation(r5)
            int r5 = r4.f45116i
            if (r5 != r0) goto L5a
            goto L76
        L5a:
            if (r5 != 0) goto L76
            int r5 = r4.f45114g
            if (r5 == 0) goto L75
            int r0 = r4.f45115h
            if (r0 != 0) goto L65
            goto L75
        L65:
            int r1 = r4.f45111d
            float r1 = (float) r1
            float r0 = (float) r0
            float r1 = r1 / r0
            int r0 = r4.f45110c
            float r0 = (float) r0
            float r5 = (float) r5
            float r0 = r0 / r5
            int r5 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r5 >= 0) goto L76
            r1 = r0
            goto L76
        L75:
            return
        L76:
            float r5 = r4.f45118k
            r0 = 0
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 >= 0) goto L7e
            float r1 = -r1
        L7e:
            android.view.TextureView r5 = r4.f45108a
            r5.setScaleX(r1)
            android.view.TextureView r5 = r4.f45108a
            float r0 = java.lang.Math.abs(r1)
            r5.setScaleY(r0)
            r4.f45118k = r1
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.renderer.C12923e.m27902d(int):void");
    }

    /* renamed from: a */
    private void m27913a() {
        try {
            this.f45109b.post(new Runnable() { // from class: com.tencent.liteav.renderer.e.3
                @Override // java.lang.Runnable
                public void run() {
                    C12923e eVar = C12923e.this;
                    eVar.m27904c(eVar.f45112e, C12923e.this.f45113f);
                    C12923e eVar2 = C12923e.this;
                    eVar2.m27908b(eVar2.f45116i);
                    C12923e eVar3 = C12923e.this;
                    eVar3.m27902d(eVar3.f45117j);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m27904c(int i, int i2) {
        int i3;
        int i4;
        if (this.f45108a != null && i != 0 && i2 != 0 && (i3 = this.f45110c) != 0 && (i4 = this.f45111d) != 0) {
            double d = i2;
            double d2 = i;
            Double.isNaN(d);
            Double.isNaN(d2);
            double d3 = d / d2;
            double d4 = i3;
            Double.isNaN(d4);
            if (i4 > ((int) (d4 * d3))) {
                this.f45114g = i3;
                double d5 = i3;
                Double.isNaN(d5);
                this.f45115h = (int) (d5 * d3);
            } else {
                double d6 = i4;
                Double.isNaN(d6);
                this.f45114g = (int) (d6 / d3);
                this.f45115h = i4;
            }
            int i5 = this.f45110c;
            int i6 = this.f45114g;
            int i7 = this.f45111d;
            int i8 = this.f45115h;
            Matrix matrix = new Matrix();
            this.f45108a.getTransform(matrix);
            matrix.setScale(i6 / i5, i8 / i7);
            matrix.postTranslate((i5 - i6) / 2.0f, (i7 - i8) / 2.0f);
            this.f45108a.setTransform(matrix);
            this.f45108a.requestLayout();
        }
    }

    /* renamed from: a */
    public void m27911a(int i, int i2) {
        TXCLog.m29913w("TXCTextureViewWrapper", "vrender: set view size:" + i + C16737c.f52602r + i2);
        this.f45110c = i;
        this.f45111d = i2;
        m27913a();
    }

    /* renamed from: b */
    public void m27907b(int i, int i2) {
        TXCLog.m29913w("TXCTextureViewWrapper", "vrender: set video size:" + i + C16737c.f52602r + i2);
        this.f45112e = i;
        this.f45113f = i2;
        m27913a();
    }
}
