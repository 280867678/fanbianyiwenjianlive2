package com.shuyu.gsyvideoplayer.render.p328b;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLException;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.p322c.GSYVideoShotListener;
import com.shuyu.gsyvideoplayer.p325f.Debuger;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p329a.GLSurfaceListener;
import com.shuyu.gsyvideoplayer.render.view.p329a.GSYVideoGLRenderErrorListener;
import java.nio.IntBuffer;
import javax.microedition.khronos.opengles.GL10;

@SuppressLint({"ViewConstructor"})
/* renamed from: com.shuyu.gsyvideoplayer.render.b.a */
/* loaded from: classes2.dex */
public abstract class GSYVideoGLViewBaseRender implements SurfaceTexture.OnFrameAvailableListener, GLSurfaceView.Renderer {

    /* renamed from: b */
    protected GLSurfaceListener f34010b;

    /* renamed from: c */
    protected GLSurfaceView f34011c;

    /* renamed from: l */
    protected GSYVideoGLRenderErrorListener f34020l;

    /* renamed from: a */
    protected boolean f34009a = false;

    /* renamed from: d */
    protected float[] f34012d = new float[16];

    /* renamed from: e */
    protected float[] f34013e = new float[16];

    /* renamed from: f */
    protected int f34014f = 0;

    /* renamed from: g */
    protected int f34015g = 0;

    /* renamed from: h */
    protected int f34016h = 0;

    /* renamed from: i */
    protected int f34017i = 0;

    /* renamed from: j */
    protected boolean f34018j = false;

    /* renamed from: k */
    protected boolean f34019k = false;

    /* renamed from: m */
    protected Handler f34021m = new Handler();

    /* renamed from: a */
    public void mo5163a(GSYVideoShotListener eVar, boolean z) {
    }

    /* renamed from: a */
    public void mo5162a(GSYVideoGLView.AbstractC6753a aVar) {
    }

    /* renamed from: b */
    public abstract void mo5160b();

    /* renamed from: d */
    public void mo5159d() {
    }

    /* renamed from: e */
    public GSYVideoGLView.AbstractC6753a mo5158e() {
        return null;
    }

    /* renamed from: a */
    public void m5178a(GLSurfaceView gLSurfaceView) {
        this.f34011c = gLSurfaceView;
    }

    /* renamed from: a */
    public void m5177a(final Surface surface) {
        this.f34021m.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.render.b.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (GSYVideoGLViewBaseRender.this.f34010b != null) {
                    GSYVideoGLViewBaseRender.this.f34010b.mo5125a(surface);
                }
            }
        });
    }

    /* renamed from: a */
    protected int m5179a(int i, String str) {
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
        Debuger.m5492c("Could not compile shader " + i + ":");
        Debuger.m5492c(GLES20.glGetShaderInfoLog(glCreateShader));
        GLES20.glDeleteShader(glCreateShader);
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public int m5173a(String str, String str2) {
        int a;
        int a2 = m5179a(35633, str);
        if (a2 == 0 || (a = m5179a(35632, str2)) == 0) {
            return 0;
        }
        int glCreateProgram = GLES20.glCreateProgram();
        if (glCreateProgram != 0) {
            GLES20.glAttachShader(glCreateProgram, a2);
            m5174a("glAttachShader");
            GLES20.glAttachShader(glCreateProgram, a);
            m5174a("glAttachShader");
            GLES20.glLinkProgram(glCreateProgram);
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
            if (iArr[0] != 1) {
                Debuger.m5492c("Could not link program: ");
                Debuger.m5492c(GLES20.glGetProgramInfoLog(glCreateProgram));
                GLES20.glDeleteProgram(glCreateProgram);
                return 0;
            }
        }
        return glCreateProgram;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m5174a(final String str) {
        final int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            Debuger.m5492c(str + ": glError " + glGetError);
            this.f34021m.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.render.b.a.2
                @Override // java.lang.Runnable
                public void run() {
                    if (GSYVideoGLViewBaseRender.this.f34020l != null) {
                        GSYVideoGLRenderErrorListener bVar = GSYVideoGLViewBaseRender.this.f34020l;
                        GSYVideoGLViewBaseRender aVar = GSYVideoGLViewBaseRender.this;
                        bVar.mo5124a(aVar, str + ": glError " + glGetError, glGetError, GSYVideoGLViewBaseRender.this.f34019k);
                    }
                    GSYVideoGLViewBaseRender.this.f34019k = false;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Bitmap m5180a(int i, int i2, int i3, int i4, GL10 gl10) {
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
            return this.f34009a ? Bitmap.createBitmap(iArr2, i3, i4, Bitmap.Config.ARGB_8888) : Bitmap.createBitmap(iArr2, i3, i4, Bitmap.Config.RGB_565);
        } catch (GLException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public void m5176a(GLSurfaceListener aVar) {
        this.f34010b = aVar;
    }

    /* renamed from: c */
    public float[] m5170c() {
        return this.f34012d;
    }

    /* renamed from: a */
    public void m5172a(float[] fArr) {
        this.f34012d = fArr;
    }

    /* renamed from: f */
    public int m5167f() {
        return this.f34014f;
    }

    /* renamed from: a */
    public void m5181a(int i) {
        this.f34014f = i;
    }

    /* renamed from: g */
    public int m5166g() {
        return this.f34015g;
    }

    /* renamed from: b */
    public void m5171b(int i) {
        this.f34015g = i;
    }

    /* renamed from: h */
    public int m5165h() {
        return this.f34016h;
    }

    /* renamed from: c */
    public void m5169c(int i) {
        this.f34016h = i;
    }

    /* renamed from: i */
    public int m5164i() {
        return this.f34017i;
    }

    /* renamed from: d */
    public void m5168d(int i) {
        this.f34017i = i;
    }

    /* renamed from: a */
    public void mo5182a() {
        int i = this.f34014f;
        if (i != 0 && this.f34015g != 0) {
            Matrix.scaleM(this.f34012d, 0, i / this.f34011c.getWidth(), this.f34015g / this.f34011c.getHeight(), 1.0f);
        }
    }

    /* renamed from: a */
    public void m5175a(GSYVideoGLRenderErrorListener bVar) {
        this.f34020l = bVar;
    }
}
