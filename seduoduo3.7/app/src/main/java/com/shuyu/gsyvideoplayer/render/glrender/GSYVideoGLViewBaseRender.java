package com.shuyu.gsyvideoplayer.render.glrender;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLException;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.listener.GSYVideoShotListener;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.listener.GLSurfaceListener;
import com.shuyu.gsyvideoplayer.render.view.listener.GSYVideoGLRenderErrorListener;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import java.nio.IntBuffer;
import javax.microedition.khronos.opengles.GL10;

@SuppressLint({"ViewConstructor"})
/* loaded from: classes2.dex */
public abstract class GSYVideoGLViewBaseRender implements GLSurfaceView.Renderer, SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: b */
    public GLSurfaceListener f33011b;

    /* renamed from: c */
    public GLSurfaceView f33012c;

    /* renamed from: l */
    public GSYVideoGLRenderErrorListener f33021l;

    /* renamed from: a */
    public boolean f33010a = false;

    /* renamed from: d */
    public float[] f33013d = new float[16];

    /* renamed from: e */
    public float[] f33014e = new float[16];

    /* renamed from: f */
    public int f33015f = 0;

    /* renamed from: g */
    public int f33016g = 0;

    /* renamed from: h */
    public int f33017h = 0;

    /* renamed from: i */
    public int f33018i = 0;

    /* renamed from: j */
    public boolean f33019j = false;

    /* renamed from: k */
    public boolean f33020k = false;

    /* renamed from: m */
    public Handler f33022m = new Handler();

    /* renamed from: a */
    public GSYVideoGLView.ShaderInterface mo8363a() {
        return null;
    }

    /* renamed from: a */
    public void m8375a(GLSurfaceView gLSurfaceView) {
        this.f33012c = gLSurfaceView;
    }

    /* renamed from: a */
    public void mo8362a(GSYVideoShotListener gSYVideoShotListener, boolean z) {
    }

    /* renamed from: a */
    public void mo8361a(GSYVideoGLView.ShaderInterface shaderInterface) {
    }

    /* renamed from: b */
    public float[] m8368b() {
        return this.f33013d;
    }

    /* renamed from: c */
    public void m8365c(int i) {
        this.f33016g = i;
    }

    /* renamed from: d */
    public void mo8359d() {
    }

    /* renamed from: d */
    public void m8364d(int i) {
        this.f33015f = i;
    }

    /* renamed from: a */
    public void m8374a(final Surface surface) {
        this.f33022m.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.render.glrender.GSYVideoGLViewBaseRender.1
            @Override // java.lang.Runnable
            public void run() {
                GLSurfaceListener gLSurfaceListener = GSYVideoGLViewBaseRender.this.f33011b;
                if (gLSurfaceListener != null) {
                    gLSurfaceListener.onSurfaceAvailable(surface);
                }
            }
        });
    }

    /* renamed from: b */
    public void m8367b(int i) {
        this.f33017h = i;
    }

    /* renamed from: c */
    public void m8366c() {
        int i = this.f33015f;
        if (i != 0 && this.f33016g != 0) {
            Matrix.scaleM(this.f33013d, 0, i / this.f33012c.getWidth(), this.f33016g / this.f33012c.getHeight(), 1.0f);
        }
    }

    /* renamed from: a */
    public int m8376a(int i, String str) {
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
        Debuger.printfError("Could not compile shader " + i + ":");
        Debuger.printfError(GLES20.glGetShaderInfoLog(glCreateShader));
        GLES20.glDeleteShader(glCreateShader);
        return 0;
    }

    /* renamed from: a */
    public int m8370a(String str, String str2) {
        int a;
        int a2 = m8376a(35633, str);
        if (a2 == 0 || (a = m8376a(35632, str2)) == 0) {
            return 0;
        }
        int glCreateProgram = GLES20.glCreateProgram();
        if (glCreateProgram != 0) {
            GLES20.glAttachShader(glCreateProgram, a2);
            m8371a("glAttachShader");
            GLES20.glAttachShader(glCreateProgram, a);
            m8371a("glAttachShader");
            GLES20.glLinkProgram(glCreateProgram);
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
            if (iArr[0] != 1) {
                Debuger.printfError("Could not link program: ");
                Debuger.printfError(GLES20.glGetProgramInfoLog(glCreateProgram));
                GLES20.glDeleteProgram(glCreateProgram);
                return 0;
            }
        }
        return glCreateProgram;
    }

    /* renamed from: a */
    public void m8371a(final String str) {
        final int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            Debuger.printfError(str + ": glError " + glGetError);
            this.f33022m.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.render.glrender.GSYVideoGLViewBaseRender.2
                @Override // java.lang.Runnable
                public void run() {
                    GSYVideoGLViewBaseRender gSYVideoGLViewBaseRender = GSYVideoGLViewBaseRender.this;
                    GSYVideoGLRenderErrorListener gSYVideoGLRenderErrorListener = gSYVideoGLViewBaseRender.f33021l;
                    if (gSYVideoGLRenderErrorListener != null) {
                        gSYVideoGLRenderErrorListener.mo8336a(gSYVideoGLViewBaseRender, str + ": glError " + glGetError, glGetError, GSYVideoGLViewBaseRender.this.f33020k);
                    }
                    GSYVideoGLViewBaseRender.this.f33020k = false;
                }
            });
        }
    }

    /* renamed from: a */
    public Bitmap m8377a(int i, int i2, int i3, int i4, GL10 gl10) {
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
            return this.f33010a ? Bitmap.createBitmap(iArr2, i3, i4, Bitmap.Config.ARGB_8888) : Bitmap.createBitmap(iArr2, i3, i4, Bitmap.Config.RGB_565);
        } catch (GLException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public void m8373a(GLSurfaceListener gLSurfaceListener) {
        this.f33011b = gLSurfaceListener;
    }

    /* renamed from: a */
    public void m8369a(float[] fArr) {
        this.f33013d = fArr;
    }

    /* renamed from: a */
    public void m8378a(int i) {
        this.f33018i = i;
    }

    /* renamed from: a */
    public void m8372a(GSYVideoGLRenderErrorListener gSYVideoGLRenderErrorListener) {
        this.f33021l = gSYVideoGLRenderErrorListener;
    }
}
