package com.tencent.liteav.renderer;

import android.graphics.Matrix;
import android.os.Handler;
import android.view.TextureView;
import com.tencent.liteav.basic.log.TXCLog;

/* compiled from: TXCTextureViewWrapper.java */
/* loaded from: classes2.dex */
public class e {
    private TextureView a;
    private Handler b;
    private int c;
    private int d;
    private int e = 640;
    private int f = 480;
    private int g = 0;
    private int h = 0;
    private int i = 1;
    private int j = 0;
    private float k = 1.0f;
    private int l = 0;

    /* compiled from: TXCTextureViewWrapper.java */
    /* loaded from: classes2.dex */
    class a implements Runnable {
        final /* synthetic */ int a;

        a(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.b(this.a);
        }
    }

    /* compiled from: TXCTextureViewWrapper.java */
    /* loaded from: classes2.dex */
    class b implements Runnable {
        final /* synthetic */ int a;

        b(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.d(this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TXCTextureViewWrapper.java */
    /* loaded from: classes2.dex */
    public class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e eVar = e.this;
            eVar.c(eVar.e, e.this.f);
            e eVar2 = e.this;
            eVar2.b(eVar2.i);
            e eVar3 = e.this;
            eVar3.d(eVar3.j);
        }
    }

    public e(TextureView textureView) {
        this.c = 0;
        this.d = 0;
        this.a = textureView;
        this.c = textureView.getWidth();
        this.d = textureView.getHeight();
        this.b = new Handler(textureView.getContext().getMainLooper());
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(int i) {
        float f;
        float f2;
        int i2;
        this.i = i;
        if (this.a != null) {
            float f3 = 1.0f;
            if (i == 1) {
                int i3 = this.j;
                if (!(i3 == 0 || i3 == 180 || (i3 != 270 && i3 != 90))) {
                    int i4 = this.g;
                    if (i4 != 0 && (i2 = this.h) != 0) {
                        float f4 = this.d / i4;
                        f = this.c / i2;
                        if (f4 <= f) {
                            f3 = f4;
                        }
                        f3 = f;
                    } else {
                        return;
                    }
                }
                if (this.k < 0.0f) {
                    f3 = -f3;
                }
                this.a.setScaleX(f3);
                this.a.setScaleY(Math.abs(f3));
                this.k = f3;
            }
            if (i == 0) {
                if (this.g != 0 && this.h != 0) {
                    int i5 = this.j;
                    if (i5 == 0 || i5 == 180) {
                        f = this.d / this.h;
                        f2 = this.c / this.g;
                    } else if (i5 == 270 || i5 == 90) {
                        f = this.d / this.g;
                        f2 = this.c / this.h;
                    }
                } else {
                    return;
                }
            }
            if (this.k < 0.0f) {
            }
            this.a.setScaleX(f3);
            this.a.setScaleY(Math.abs(f3));
            this.k = f3;
        }
    }

    public void c(int i) {
        try {
            this.b.post(new b(i));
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(int i) {
        int i2;
        int i3 = i % 360;
        this.j = i3;
        if (this.a != null) {
            float f = 1.0f;
            if (i3 == 0 || i3 == 180) {
                this.a.setRotation(360 - i3);
                int i4 = this.i;
                if (i4 != 1 && i4 == 0) {
                    int i5 = this.g;
                    if (i5 != 0 && (i2 = this.h) != 0) {
                        f = this.d / i2;
                        float f2 = this.c / i5;
                        if (f < f2) {
                            f = f2;
                        }
                    } else {
                        return;
                    }
                }
            } else if (i3 == 270 || i3 == 90) {
                if (this.g != 0 && this.h != 0) {
                    this.a.setRotation(360 - i3);
                    float f3 = this.d / this.g;
                    float f4 = this.c / this.h;
                    int i6 = this.i;
                    if (i6 != 1) {
                        if (i6 == 0) {
                        }
                    }
                } else {
                    return;
                }
            }
            if (this.k < 0.0f) {
                f = -f;
            }
            this.a.setScaleX(f);
            this.a.setScaleY(Math.abs(f));
            this.k = f;
        }
    }

    public void a(int i) {
        try {
            this.b.post(new a(i));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i, int i2) {
        int i3;
        int i4;
        if (this.a != null && i != 0 && i2 != 0 && (i3 = this.c) != 0 && (i4 = this.d) != 0) {
            double d = i2 / i;
            if (i4 > ((int) (i3 * d))) {
                this.g = i3;
                this.h = (int) (i3 * d);
            } else {
                this.g = (int) (i4 / d);
                this.h = i4;
            }
            int i5 = this.c;
            int i6 = this.g;
            int i7 = this.d;
            int i8 = this.h;
            Matrix matrix = new Matrix();
            this.a.getTransform(matrix);
            matrix.setScale(i6 / i5, i8 / i7);
            matrix.postTranslate((i5 - i6) / 2.0f, (i7 - i8) / 2.0f);
            this.a.setTransform(matrix);
            this.a.requestLayout();
        }
    }

    private void a() {
        try {
            this.b.post(new c());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(int i, int i2) {
        TXCLog.w("TXCTextureViewWrapper", "vrender: set view size:" + i + "," + i2);
        this.c = i;
        this.d = i2;
        a();
    }

    public void b(int i, int i2) {
        TXCLog.w("TXCTextureViewWrapper", "vrender: set video size:" + i + "," + i2);
        this.e = i;
        this.f = i2;
        a();
    }
}
