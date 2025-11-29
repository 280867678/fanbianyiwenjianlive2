package com.tencent.liteav.basic.e;

import android.graphics.PointF;
import android.opengl.GLES20;
import com.tencent.liteav.basic.log.TXCLog;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.LinkedList;

/* compiled from: TXCGPUFilter.java */
/* loaded from: classes3.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    protected int f823a;

    /* renamed from: b  reason: collision with root package name */
    protected int f824b;
    protected int c;
    protected int d;
    protected int e;
    protected int f;
    protected boolean g;
    protected FloatBuffer h;
    protected FloatBuffer i;
    protected float[] j;
    protected float[] k;
    protected a l;
    protected int m;
    protected int n;
    protected boolean o;
    protected boolean p;
    protected boolean q;
    private final LinkedList<Runnable> r;
    private final String s;
    private final String t;
    private boolean u;
    private int v;
    private float[] w;
    private String x;

    /* compiled from: TXCGPUFilter.java */
    /* loaded from: classes3.dex */
    public interface a {
        void a(int i);
    }

    public void d() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void i() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void j() {
    }

    public g() {
        this("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", "varying lowp vec2 textureCoordinate;\n \nuniform sampler2D inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}", false);
    }

    public g(String str, String str2) {
        this(str, str2, false);
    }

    public g(String str, String str2, boolean z) {
        this.u = false;
        this.v = -1;
        this.w = null;
        this.m = -1;
        this.n = -1;
        this.o = false;
        this.p = false;
        this.q = false;
        this.x = "TXCGPUFilter";
        this.r = new LinkedList<>();
        this.s = str;
        this.t = str2;
        this.q = z;
        if (true == z) {
            TXCLog.i(this.x, "set Oes fileter");
        }
        this.h = ByteBuffer.allocateDirect(k.e.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.j = k.e;
        this.h.put(this.j).position(0);
        this.i = ByteBuffer.allocateDirect(k.f845a.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.k = k.a(j.NORMAL, false, true);
        this.i.put(this.k).position(0);
    }

    public boolean c() {
        this.f823a = i.a(this.s, this.t);
        if (this.f823a == 0 || !a()) {
            this.g = false;
        } else {
            this.g = true;
        }
        d();
        return this.g;
    }

    public void a(boolean z) {
        this.o = z;
    }

    public void b(boolean z) {
        this.p = z;
        String str = this.x;
        TXCLog.i(str, "set Nearest model " + z);
    }

    public void a(a aVar) {
        this.u = aVar != null;
        this.l = aVar;
    }

    public boolean a() {
        this.f824b = GLES20.glGetAttribLocation(this.f823a, "position");
        this.c = GLES20.glGetUniformLocation(this.f823a, "inputImageTexture");
        this.v = GLES20.glGetUniformLocation(this.f823a, "textureTransform");
        this.d = GLES20.glGetAttribLocation(this.f823a, "inputTextureCoordinate");
        return true;
    }

    public void e() {
        GLES20.glDeleteProgram(this.f823a);
        b();
        this.g = false;
    }

    public void b() {
        f();
        this.f = -1;
        this.e = -1;
    }

    private static float[] a(FloatBuffer floatBuffer) {
        if (floatBuffer.limit() <= 0) {
            return null;
        }
        float[] fArr = new float[floatBuffer.limit()];
        for (int i = 0; i < floatBuffer.limit(); i++) {
            fArr[i] = floatBuffer.get(i);
        }
        return fArr;
    }

    public void f() {
        int i = this.m;
        if (i != -1) {
            GLES20.glDeleteFramebuffers(1, new int[]{i}, 0);
            this.m = -1;
        }
        int i2 = this.n;
        if (i2 != -1) {
            GLES20.glDeleteTextures(1, new int[]{i2}, 0);
            this.n = -1;
        }
    }

    public void a(int i, int i2) {
        if (this.f != i2 || this.e != i) {
            this.e = i;
            this.f = i2;
            if (this.o) {
                if (this.m != -1) {
                    f();
                }
                int[] iArr = new int[1];
                GLES20.glGenFramebuffers(1, iArr, 0);
                this.m = iArr[0];
                this.n = i.a(i, i2, 6408, 6408);
                GLES20.glBindFramebuffer(36160, this.m);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.n, 0);
                GLES20.glBindFramebuffer(36160, 0);
            }
        }
    }

    public void a(int i, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        float[] fArr;
        GLES20.glUseProgram(this.f823a);
        k();
        if (this.g) {
            floatBuffer.position(0);
            GLES20.glVertexAttribPointer(this.f824b, 2, 5126, false, 0, (Buffer) floatBuffer);
            GLES20.glEnableVertexAttribArray(this.f824b);
            floatBuffer2.position(0);
            GLES20.glVertexAttribPointer(this.d, 2, 5126, false, 0, (Buffer) floatBuffer2);
            GLES20.glEnableVertexAttribArray(this.d);
            int i2 = this.v;
            if (i2 >= 0 && (fArr = this.w) != null) {
                GLES20.glUniformMatrix4fv(i2, 1, false, fArr, 0);
            }
            if (i != -1) {
                GLES20.glActiveTexture(33984);
                if (true == this.q) {
                    GLES20.glBindTexture(36197, i);
                } else {
                    GLES20.glBindTexture(3553, i);
                }
                GLES20.glUniform1i(this.c, 0);
            }
            i();
            GLES20.glDrawArrays(5, 0, 4);
            GLES20.glDisableVertexAttribArray(this.f824b);
            GLES20.glDisableVertexAttribArray(this.d);
            j();
            if (true == this.q) {
                GLES20.glBindTexture(36197, 0);
            } else {
                GLES20.glBindTexture(3553, 0);
            }
        }
    }

    public void a(float[] fArr) {
        this.w = fArr;
    }

    public void g() {
        if (this.k != null) {
            for (int i = 0; i < 8; i += 2) {
                float[] fArr = this.k;
                fArr[i] = 1.0f - fArr[i];
            }
            a(this.j, this.k);
        }
    }

    public void h() {
        if (this.k != null) {
            for (int i = 1; i < 8; i += 2) {
                float[] fArr = this.k;
                fArr[i] = 1.0f - fArr[i];
            }
            a(this.j, this.k);
        }
    }

    public int b(int i, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        if (!this.g) {
            return -1;
        }
        a(i, floatBuffer, floatBuffer2);
        a aVar = this.l;
        if (!(aVar instanceof a)) {
            return 1;
        }
        aVar.a(i);
        return 1;
    }

    public int b(int i) {
        return b(i, this.h, this.i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void k() {
        while (!this.r.isEmpty()) {
            this.r.removeFirst().run();
        }
    }

    public int a(int i, int i2, int i3) {
        if (!this.g) {
            return -1;
        }
        GLES20.glBindFramebuffer(36160, i2);
        a(i, this.h, this.i);
        a aVar = this.l;
        if (aVar instanceof a) {
            aVar.a(i3);
        }
        GLES20.glBindFramebuffer(36160, 0);
        return i3;
    }

    public int a(int i) {
        return a(i, this.m, this.n);
    }

    public int l() {
        return this.n;
    }

    public int m() {
        return this.m;
    }

    public void a(float[] fArr, float[] fArr2) {
        this.j = fArr;
        this.h = ByteBuffer.allocateDirect(k.e.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.h.put(fArr).position(0);
        this.k = fArr2;
        this.i = ByteBuffer.allocateDirect(k.f845a.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.i.put(fArr2).position(0);
    }

    public float[] a(int i, int i2, FloatBuffer floatBuffer, com.tencent.liteav.basic.e.a aVar, int i3) {
        float[] fArr;
        if (floatBuffer == null) {
            fArr = 4 == i3 ? k.a(j.NORMAL, false, false) : k.a(j.NORMAL, false, true);
        } else {
            fArr = a(floatBuffer);
        }
        if (aVar != null) {
            int i4 = aVar.f800a;
            float f = i * 1.0f;
            float f2 = i4 / f;
            float f3 = ((i - i4) - aVar.c) / f;
            int i5 = aVar.f801b;
            float f4 = i2 * 1.0f;
            float f5 = i5 / f4;
            float f6 = ((i2 - i5) - aVar.d) / f4;
            for (int i6 = 0; i6 < fArr.length / 2; i6++) {
                int i7 = i6 * 2;
                if (fArr[i7] < 0.5f) {
                    fArr[i7] = fArr[i7] + f2;
                } else {
                    fArr[i7] = fArr[i7] - f3;
                }
                int i8 = i7 + 1;
                if (fArr[i8] < 0.5f) {
                    fArr[i8] = fArr[i8] + f5;
                } else {
                    fArr[i8] = fArr[i8] - f6;
                }
            }
        }
        return fArr;
    }

    public void a(int i, int i2, int i3, float[] fArr, float f, boolean z, boolean z2) {
        float[] fArr2;
        int i4;
        if (fArr == null) {
            fArr2 = k.a(j.NORMAL, false, true);
            i4 = i;
        } else {
            i4 = i;
            fArr2 = fArr;
        }
        float f2 = i4;
        int i5 = i2;
        float f3 = i5;
        float f4 = f2 / f3;
        if (f4 > f) {
            i4 = (int) (f3 * f);
        } else if (f4 < f) {
            i5 = (int) (f2 / f);
        }
        float f5 = (1.0f - (i4 / f2)) / 2.0f;
        float f6 = (1.0f - (i5 / f3)) / 2.0f;
        for (int i6 = 0; i6 < fArr2.length / 2; i6++) {
            int i7 = i6 * 2;
            if (fArr2[i7] < 0.5f) {
                fArr2[i7] = fArr2[i7] + f5;
            } else {
                fArr2[i7] = fArr2[i7] - f5;
            }
            int i8 = i7 + 1;
            if (fArr2[i8] < 0.5f) {
                fArr2[i8] = fArr2[i8] + f6;
            } else {
                fArr2[i8] = fArr2[i8] - f6;
            }
        }
        int i9 = i3 / 90;
        for (int i10 = 0; i10 < i9; i10++) {
            float f7 = fArr2[0];
            float f8 = fArr2[1];
            fArr2[0] = fArr2[2];
            fArr2[1] = fArr2[3];
            fArr2[2] = fArr2[6];
            fArr2[3] = fArr2[7];
            fArr2[6] = fArr2[4];
            fArr2[7] = fArr2[5];
            fArr2[4] = f7;
            fArr2[5] = f8;
        }
        if (i9 == 0 || i9 == 2) {
            if (z) {
                fArr2[0] = 1.0f - fArr2[0];
                fArr2[2] = 1.0f - fArr2[2];
                fArr2[4] = 1.0f - fArr2[4];
                fArr2[6] = 1.0f - fArr2[6];
            }
            if (z2) {
                fArr2[1] = 1.0f - fArr2[1];
                fArr2[3] = 1.0f - fArr2[3];
                fArr2[5] = 1.0f - fArr2[5];
                fArr2[7] = 1.0f - fArr2[7];
            }
        } else {
            if (z2) {
                fArr2[0] = 1.0f - fArr2[0];
                fArr2[2] = 1.0f - fArr2[2];
                fArr2[4] = 1.0f - fArr2[4];
                fArr2[6] = 1.0f - fArr2[6];
            }
            if (z) {
                fArr2[1] = 1.0f - fArr2[1];
                fArr2[3] = 1.0f - fArr2[3];
                fArr2[5] = 1.0f - fArr2[5];
                fArr2[7] = 1.0f - fArr2[7];
            }
        }
        a((float[]) k.e.clone(), fArr2);
    }

    public void a(int i, FloatBuffer floatBuffer) {
        float[] fArr;
        if (floatBuffer == null) {
            fArr = k.a(j.NORMAL, false, true);
        } else {
            fArr = a(floatBuffer);
        }
        int i2 = i / 90;
        for (int i3 = 0; i3 < i2; i3++) {
            float f = fArr[0];
            float f2 = fArr[1];
            fArr[0] = fArr[2];
            fArr[1] = fArr[3];
            fArr[2] = fArr[6];
            fArr[3] = fArr[7];
            fArr[6] = fArr[4];
            fArr[7] = fArr[5];
            fArr[4] = f;
            fArr[5] = f2;
        }
        a((float[]) k.e.clone(), fArr);
    }

    public boolean n() {
        return this.g;
    }

    public int o() {
        return this.e;
    }

    public int p() {
        return this.f;
    }

    public int q() {
        return this.f823a;
    }

    public void b(final int i, final int i2) {
        a(new Runnable() { // from class: com.tencent.liteav.basic.e.g.1
            @Override // java.lang.Runnable
            public void run() {
                GLES20.glUniform1i(i, i2);
            }
        });
    }

    public void a(final int i, final float f) {
        a(new Runnable() { // from class: com.tencent.liteav.basic.e.g.2
            @Override // java.lang.Runnable
            public void run() {
                GLES20.glUniform1f(i, f);
            }
        });
    }

    public void a(final int i, final float[] fArr) {
        a(new Runnable() { // from class: com.tencent.liteav.basic.e.g.3
            @Override // java.lang.Runnable
            public void run() {
                GLES20.glUniform2fv(i, 1, FloatBuffer.wrap(fArr));
            }
        });
    }

    public void b(final int i, final float[] fArr) {
        a(new Runnable() { // from class: com.tencent.liteav.basic.e.g.4
            @Override // java.lang.Runnable
            public void run() {
                GLES20.glUniform3fv(i, 1, FloatBuffer.wrap(fArr));
            }
        });
    }

    public void c(final int i, final float[] fArr) {
        a(new Runnable() { // from class: com.tencent.liteav.basic.e.g.5
            @Override // java.lang.Runnable
            public void run() {
                GLES20.glUniform4fv(i, 1, FloatBuffer.wrap(fArr));
            }
        });
    }

    public void a(final int i, final PointF pointF) {
        a(new Runnable() { // from class: com.tencent.liteav.basic.e.g.6
            @Override // java.lang.Runnable
            public void run() {
                PointF pointF2 = pointF;
                GLES20.glUniform2fv(i, 1, new float[]{pointF2.x, pointF2.y}, 0);
            }
        });
    }

    public void d(final int i, final float[] fArr) {
        a(new Runnable() { // from class: com.tencent.liteav.basic.e.g.7
            @Override // java.lang.Runnable
            public void run() {
                GLES20.glUniformMatrix4fv(i, 1, false, fArr, 0);
            }
        });
    }

    public void a(Runnable runnable) {
        synchronized (this.r) {
            this.r.addLast(runnable);
        }
    }
}
