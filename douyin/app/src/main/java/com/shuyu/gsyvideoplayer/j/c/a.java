package com.shuyu.gsyvideoplayer.j.c;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLException;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.g.e;
import com.shuyu.gsyvideoplayer.k.c;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import java.nio.IntBuffer;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: GSYVideoGLViewBaseRender.java */
@SuppressLint({"ViewConstructor"})
/* loaded from: classes2.dex */
public abstract class a implements GLSurfaceView.Renderer, SurfaceTexture.OnFrameAvailableListener {
    protected com.shuyu.gsyvideoplayer.render.view.b.a p0;
    protected GLSurfaceView q0;
    protected com.shuyu.gsyvideoplayer.render.view.b.b z0;
    protected boolean o0 = false;
    protected float[] r0 = new float[16];
    protected float[] s0 = new float[16];
    protected int t0 = 0;
    protected int u0 = 0;
    protected int v0 = 0;
    protected int w0 = 0;
    protected boolean x0 = false;
    protected boolean y0 = false;
    protected Handler A0 = new Handler();

    /* compiled from: GSYVideoGLViewBaseRender.java */
    /* renamed from: com.shuyu.gsyvideoplayer.j.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class RunnableC0356a implements Runnable {
        final /* synthetic */ Surface o0;

        RunnableC0356a(Surface surface) {
            this.o0 = surface;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.shuyu.gsyvideoplayer.render.view.b.a aVar = a.this.p0;
            if (aVar != null) {
                aVar.a(this.o0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GSYVideoGLViewBaseRender.java */
    /* loaded from: classes2.dex */
    public class b implements Runnable {
        final /* synthetic */ String o0;
        final /* synthetic */ int p0;

        b(String str, int i) {
            this.o0 = str;
            this.p0 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            com.shuyu.gsyvideoplayer.render.view.b.b bVar = aVar.z0;
            if (bVar != null) {
                bVar.a(aVar, this.o0 + ": glError " + this.p0, this.p0, a.this.y0);
            }
            a.this.y0 = false;
        }
    }

    public void a(GLSurfaceView gLSurfaceView) {
        this.q0 = gLSurfaceView;
    }

    public void a(e eVar, boolean z) {
    }

    public void a(GSYVideoGLView.c cVar) {
    }

    public int b() {
        return this.v0;
    }

    public int c() {
        return this.u0;
    }

    public int d() {
        return this.t0;
    }

    public GSYVideoGLView.c e() {
        return null;
    }

    public float[] f() {
        return this.r0;
    }

    public void g() {
        int i = this.t0;
        if (i != 0 && this.u0 != 0) {
            Matrix.scaleM(this.r0, 0, i / this.q0.getWidth(), this.u0 / this.q0.getHeight(), 1.0f);
        }
    }

    public abstract void h();

    public void i() {
    }

    public void a(Surface surface) {
        this.A0.post(new RunnableC0356a(surface));
    }

    public void b(int i) {
        this.v0 = i;
    }

    public void c(int i) {
        this.u0 = i;
    }

    public void d(int i) {
        this.t0 = i;
    }

    protected int a(int i, String str) {
        int glCreateShader = GLES20.glCreateShader(i);
        if (glCreateShader == 0) {
            return glCreateShader;
        }
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        c.a("Could not compile shader " + i + ":");
        c.a(GLES20.glGetShaderInfoLog(glCreateShader));
        GLES20.glDeleteShader(glCreateShader);
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int a(String str, String str2) {
        int a2;
        int a3 = a(35633, str);
        if (a3 == 0 || (a2 = a(35632, str2)) == 0) {
            return 0;
        }
        int glCreateProgram = GLES20.glCreateProgram();
        if (glCreateProgram != 0) {
            GLES20.glAttachShader(glCreateProgram, a3);
            a("glAttachShader");
            GLES20.glAttachShader(glCreateProgram, a2);
            a("glAttachShader");
            GLES20.glLinkProgram(glCreateProgram);
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
            if (iArr[0] != 1) {
                c.a("Could not link program: ");
                c.a(GLES20.glGetProgramInfoLog(glCreateProgram));
                GLES20.glDeleteProgram(glCreateProgram);
                return 0;
            }
        }
        return glCreateProgram;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            c.a(str + ": glError " + glGetError);
            this.A0.post(new b(str, glGetError));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Bitmap a(int i, int i2, int i3, int i4, GL10 gl10) {
        int i5 = i3 * i4;
        int[] iArr = new int[i5];
        int[] iArr2 = new int[i5];
        IntBuffer wrap = IntBuffer.wrap(iArr);
        wrap.position(0);
        try {
            gl10.glReadPixels(i, i2, i3, i4, 6408, 5121, wrap);
            for (int i6 = 0; i6 < i4; i6++) {
                int i7 = i6 * i3;
                int i8 = ((i4 - i6) - 1) * i3;
                for (int i9 = 0; i9 < i3; i9++) {
                    int i10 = iArr[i7 + i9];
                    iArr2[i8 + i9] = (i10 & (-16711936)) | ((i10 << 16) & 16711680) | ((i10 >> 16) & 255);
                }
            }
            return this.o0 ? Bitmap.createBitmap(iArr2, i3, i4, Bitmap.Config.ARGB_8888) : Bitmap.createBitmap(iArr2, i3, i4, Bitmap.Config.RGB_565);
        } catch (GLException unused) {
            return null;
        }
    }

    public void a(com.shuyu.gsyvideoplayer.render.view.b.a aVar) {
        this.p0 = aVar;
    }

    public void a(float[] fArr) {
        this.r0 = fArr;
    }

    public int a() {
        return this.w0;
    }

    public void a(int i) {
        this.w0 = i;
    }

    public void a(com.shuyu.gsyvideoplayer.render.view.b.b bVar) {
        this.z0 = bVar;
    }
}
