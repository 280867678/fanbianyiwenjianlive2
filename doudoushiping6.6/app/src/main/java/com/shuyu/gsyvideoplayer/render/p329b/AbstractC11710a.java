package com.shuyu.gsyvideoplayer.render.p329b;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLException;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11648e;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p330a.AbstractC11719a;
import com.shuyu.gsyvideoplayer.render.view.p330a.AbstractC11720b;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.xiaomi.mipush.sdk.C16737c;
import java.nio.IntBuffer;
import javax.microedition.khronos.opengles.GL10;

@SuppressLint({"ViewConstructor"})
/* renamed from: com.shuyu.gsyvideoplayer.render.b.a */
/* loaded from: classes4.dex */
public abstract class AbstractC11710a implements SurfaceTexture.OnFrameAvailableListener, GLSurfaceView.Renderer {

    /* renamed from: b */
    protected AbstractC11719a f39886b;

    /* renamed from: c */
    protected GLSurfaceView f39887c;

    /* renamed from: l */
    protected AbstractC11720b f39896l;

    /* renamed from: a */
    protected boolean f39885a = false;

    /* renamed from: d */
    protected float[] f39888d = new float[16];

    /* renamed from: e */
    protected float[] f39889e = new float[16];

    /* renamed from: f */
    protected int f39890f = 0;

    /* renamed from: g */
    protected int f39891g = 0;

    /* renamed from: h */
    protected int f39892h = 0;

    /* renamed from: i */
    protected int f39893i = 0;

    /* renamed from: j */
    protected boolean f39894j = false;

    /* renamed from: k */
    protected boolean f39895k = false;

    /* renamed from: m */
    protected Handler f39897m = new Handler();

    /* renamed from: a */
    public abstract void mo32939a();

    /* renamed from: a */
    public void mo32938a(AbstractC11648e eVar, boolean z) {
    }

    /* renamed from: a */
    public void mo32937a(GSYVideoGLView.AbstractC11717a aVar) {
    }

    /* renamed from: c */
    public void mo32935c() {
    }

    /* renamed from: d */
    public GSYVideoGLView.AbstractC11717a mo32934d() {
        return null;
    }

    /* renamed from: a */
    public void m32955a(GLSurfaceView gLSurfaceView) {
        this.f39887c = gLSurfaceView;
    }

    /* renamed from: a */
    public void m32954a(final Surface surface) {
        this.f39897m.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.render.b.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (AbstractC11710a.this.f39886b != null) {
                    AbstractC11710a.this.f39886b.mo32902a(surface);
                }
            }
        });
    }

    /* renamed from: a */
    protected int m32956a(int i, String str) {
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
        Debuger.printfError("Could not compile shader " + i + C16737c.f52579I);
        Debuger.printfError(GLES20.glGetShaderInfoLog(glCreateShader));
        GLES20.glDeleteShader(glCreateShader);
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public int m32950a(String str, String str2) {
        int a;
        int a2 = m32956a(35633, str);
        if (a2 == 0 || (a = m32956a(35632, str2)) == 0) {
            return 0;
        }
        int glCreateProgram = GLES20.glCreateProgram();
        if (glCreateProgram != 0) {
            GLES20.glAttachShader(glCreateProgram, a2);
            m32951a("glAttachShader");
            GLES20.glAttachShader(glCreateProgram, a);
            m32951a("glAttachShader");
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

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m32951a(final String str) {
        final int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            Debuger.printfError(str + ": glError " + glGetError);
            this.f39897m.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.render.b.a.2
                @Override // java.lang.Runnable
                public void run() {
                    if (AbstractC11710a.this.f39896l != null) {
                        AbstractC11720b bVar = AbstractC11710a.this.f39896l;
                        AbstractC11710a aVar = AbstractC11710a.this;
                        bVar.mo32901a(aVar, str + ": glError " + glGetError, glGetError, AbstractC11710a.this.f39895k);
                    }
                    AbstractC11710a.this.f39895k = false;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Bitmap m32957a(int i, int i2, int i3, int i4, GL10 gl10) {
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
            return this.f39885a ? Bitmap.createBitmap(iArr2, i3, i4, Bitmap.Config.ARGB_8888) : Bitmap.createBitmap(iArr2, i3, i4, Bitmap.Config.RGB_565);
        } catch (GLException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public void m32953a(AbstractC11719a aVar) {
        this.f39886b = aVar;
    }

    /* renamed from: b */
    public float[] m32948b() {
        return this.f39888d;
    }

    /* renamed from: a */
    public void m32949a(float[] fArr) {
        this.f39888d = fArr;
    }

    /* renamed from: e */
    public int m32944e() {
        return this.f39890f;
    }

    /* renamed from: a */
    public void m32958a(int i) {
        this.f39890f = i;
    }

    /* renamed from: f */
    public int m32943f() {
        return this.f39891g;
    }

    /* renamed from: b */
    public void m32947b(int i) {
        this.f39891g = i;
    }

    /* renamed from: g */
    public int m32942g() {
        return this.f39892h;
    }

    /* renamed from: c */
    public void m32946c(int i) {
        this.f39892h = i;
    }

    /* renamed from: h */
    public int m32941h() {
        return this.f39893i;
    }

    /* renamed from: d */
    public void m32945d(int i) {
        this.f39893i = i;
    }

    /* renamed from: i */
    public void m32940i() {
        int i = this.f39890f;
        if (i != 0 && this.f39891g != 0) {
            Matrix.scaleM(this.f39888d, 0, i / this.f39887c.getWidth(), this.f39891g / this.f39887c.getHeight(), 1.0f);
        }
    }

    /* renamed from: a */
    public void m32952a(AbstractC11720b bVar) {
        this.f39896l = bVar;
    }
}
