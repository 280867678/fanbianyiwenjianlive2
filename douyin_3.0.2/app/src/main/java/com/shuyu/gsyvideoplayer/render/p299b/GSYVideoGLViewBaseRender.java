package com.shuyu.gsyvideoplayer.render.p299b;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLException;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.p293c.GSYVideoShotListener;
import com.shuyu.gsyvideoplayer.p296f.Debuger;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p300a.GLSurfaceListener;
import com.shuyu.gsyvideoplayer.render.view.p300a.GSYVideoGLRenderErrorListener;
import java.nio.IntBuffer;
import javax.microedition.khronos.opengles.GL10;

@SuppressLint({"ViewConstructor"})
/* renamed from: com.shuyu.gsyvideoplayer.render.b.a */
/* loaded from: classes2.dex */
public abstract class GSYVideoGLViewBaseRender implements SurfaceTexture.OnFrameAvailableListener, GLSurfaceView.Renderer {

    /* renamed from: b */
    protected GLSurfaceListener f30377b;

    /* renamed from: c */
    protected GLSurfaceView f30378c;

    /* renamed from: l */
    protected GSYVideoGLRenderErrorListener f30387l;

    /* renamed from: a */
    protected boolean f30376a = false;

    /* renamed from: d */
    protected float[] f30379d = new float[16];

    /* renamed from: e */
    protected float[] f30380e = new float[16];

    /* renamed from: f */
    protected int f30381f = 0;

    /* renamed from: g */
    protected int f30382g = 0;

    /* renamed from: h */
    protected int f30383h = 0;

    /* renamed from: i */
    protected int f30384i = 0;

    /* renamed from: j */
    protected boolean f30385j = false;

    /* renamed from: k */
    protected boolean f30386k = false;

    /* renamed from: m */
    protected Handler f30388m = new Handler();

    /* renamed from: a */
    public void mo5242a(GSYVideoShotListener eVar, boolean z) {
    }

    /* renamed from: a */
    public void mo5241a(GSYVideoGLView.AbstractC5681a aVar) {
    }

    /* renamed from: b */
    public abstract void mo5239b();

    /* renamed from: d */
    public void mo5238d() {
    }

    /* renamed from: e */
    public GSYVideoGLView.AbstractC5681a mo5237e() {
        return null;
    }

    /* renamed from: a */
    public void m5257a(GLSurfaceView gLSurfaceView) {
        this.f30378c = gLSurfaceView;
    }

    /* renamed from: a */
    public void m5256a(final Surface surface) {
        this.f30388m.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.render.b.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (GSYVideoGLViewBaseRender.this.f30377b != null) {
                    GSYVideoGLViewBaseRender.this.f30377b.mo5204a(surface);
                }
            }
        });
    }

    /* renamed from: a */
    protected int m5258a(int i, String str) {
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
        Debuger.m5571c("Could not compile shader " + i + ":");
        Debuger.m5571c(GLES20.glGetShaderInfoLog(glCreateShader));
        GLES20.glDeleteShader(glCreateShader);
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public int m5252a(String str, String str2) {
        int a;
        int a2 = m5258a(35633, str);
        if (a2 == 0 || (a = m5258a(35632, str2)) == 0) {
            return 0;
        }
        int glCreateProgram = GLES20.glCreateProgram();
        if (glCreateProgram != 0) {
            GLES20.glAttachShader(glCreateProgram, a2);
            m5253a("glAttachShader");
            GLES20.glAttachShader(glCreateProgram, a);
            m5253a("glAttachShader");
            GLES20.glLinkProgram(glCreateProgram);
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
            if (iArr[0] != 1) {
                Debuger.m5571c("Could not link program: ");
                Debuger.m5571c(GLES20.glGetProgramInfoLog(glCreateProgram));
                GLES20.glDeleteProgram(glCreateProgram);
                return 0;
            }
        }
        return glCreateProgram;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m5253a(final String str) {
        final int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            Debuger.m5571c(str + ": glError " + glGetError);
            this.f30388m.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.render.b.a.2
                @Override // java.lang.Runnable
                public void run() {
                    if (GSYVideoGLViewBaseRender.this.f30387l != null) {
                        GSYVideoGLRenderErrorListener bVar = GSYVideoGLViewBaseRender.this.f30387l;
                        GSYVideoGLViewBaseRender aVar = GSYVideoGLViewBaseRender.this;
                        bVar.mo5203a(aVar, str + ": glError " + glGetError, glGetError, GSYVideoGLViewBaseRender.this.f30386k);
                    }
                    GSYVideoGLViewBaseRender.this.f30386k = false;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Bitmap m5259a(int i, int i2, int i3, int i4, GL10 gl10) {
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
            return this.f30376a ? Bitmap.createBitmap(iArr2, i3, i4, Bitmap.Config.ARGB_8888) : Bitmap.createBitmap(iArr2, i3, i4, Bitmap.Config.RGB_565);
        } catch (GLException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public void m5255a(GLSurfaceListener aVar) {
        this.f30377b = aVar;
    }

    /* renamed from: c */
    public float[] m5249c() {
        return this.f30379d;
    }

    /* renamed from: a */
    public void m5251a(float[] fArr) {
        this.f30379d = fArr;
    }

    /* renamed from: f */
    public int m5246f() {
        return this.f30381f;
    }

    /* renamed from: a */
    public void m5260a(int i) {
        this.f30381f = i;
    }

    /* renamed from: g */
    public int m5245g() {
        return this.f30382g;
    }

    /* renamed from: b */
    public void m5250b(int i) {
        this.f30382g = i;
    }

    /* renamed from: h */
    public int m5244h() {
        return this.f30383h;
    }

    /* renamed from: c */
    public void m5248c(int i) {
        this.f30383h = i;
    }

    /* renamed from: i */
    public int m5243i() {
        return this.f30384i;
    }

    /* renamed from: d */
    public void m5247d(int i) {
        this.f30384i = i;
    }

    /* renamed from: a */
    public void mo5261a() {
        int i = this.f30381f;
        if (i != 0 && this.f30382g != 0) {
            Matrix.scaleM(this.f30379d, 0, i / this.f30378c.getWidth(), this.f30382g / this.f30378c.getHeight(), 1.0f);
        }
    }

    /* renamed from: a */
    public void m5254a(GSYVideoGLRenderErrorListener bVar) {
        this.f30387l = bVar;
    }
}
