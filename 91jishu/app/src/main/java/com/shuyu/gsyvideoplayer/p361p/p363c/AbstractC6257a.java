package com.shuyu.gsyvideoplayer.p361p.p363c;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLException;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.p358m.AbstractC6242f;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p365b.AbstractC6267a;
import com.shuyu.gsyvideoplayer.render.view.p365b.AbstractC6268b;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import java.nio.IntBuffer;
import javax.microedition.khronos.opengles.GL10;

@SuppressLint({"ViewConstructor"})
/* renamed from: com.shuyu.gsyvideoplayer.p.c.a */
/* loaded from: classes.dex */
public abstract class AbstractC6257a implements GLSurfaceView.Renderer, SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: b */
    protected AbstractC6267a f25319b;

    /* renamed from: c */
    protected GLSurfaceView f25320c;

    /* renamed from: l */
    protected AbstractC6268b f25329l;

    /* renamed from: a */
    protected boolean f25318a = false;

    /* renamed from: d */
    protected float[] f25321d = new float[16];

    /* renamed from: e */
    protected float[] f25322e = new float[16];

    /* renamed from: f */
    protected int f25323f = 0;

    /* renamed from: g */
    protected int f25324g = 0;

    /* renamed from: h */
    protected int f25325h = 0;

    /* renamed from: i */
    protected int f25326i = 0;

    /* renamed from: j */
    protected boolean f25327j = false;

    /* renamed from: k */
    protected boolean f25328k = false;

    /* renamed from: m */
    protected Handler f25330m = new Handler();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.shuyu.gsyvideoplayer.p.c.a$a */
    /* loaded from: classes.dex */
    public class RunnableC6258a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Surface f25331a;

        RunnableC6258a(Surface surface) {
            AbstractC6257a.this = r1;
            this.f25331a = surface;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6267a abstractC6267a = AbstractC6257a.this.f25319b;
            if (abstractC6267a != null) {
                abstractC6267a.onSurfaceAvailable(this.f25331a);
            }
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.p.c.a$b */
    /* loaded from: classes.dex */
    public class RunnableC6259b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f25333a;

        /* renamed from: b */
        final /* synthetic */ int f25334b;

        RunnableC6259b(String str, int i) {
            AbstractC6257a.this = r1;
            this.f25333a = str;
            this.f25334b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6257a abstractC6257a = AbstractC6257a.this;
            AbstractC6268b abstractC6268b = abstractC6257a.f25329l;
            if (abstractC6268b != null) {
                abstractC6268b.mo4895a(abstractC6257a, this.f25333a + ": glError " + this.f25334b, this.f25334b, AbstractC6257a.this.f25328k);
            }
            AbstractC6257a.this.f25328k = false;
        }
    }

    /* renamed from: a */
    public void m4938a(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            Debuger.printfError(str + ": glError " + glGetError);
            this.f25330m.post(new RunnableC6259b(str, glGetError));
        }
    }

    /* renamed from: b */
    public Bitmap m4937b(int i, int i2, int i3, int i4, GL10 gl10) {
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
            return Bitmap.createBitmap(iArr2, i3, i4, this.f25318a ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        } catch (GLException unused) {
            return null;
        }
    }

    /* renamed from: c */
    public int m4936c(String str, String str2) {
        int m4933g;
        int m4933g2 = m4933g(35633, str);
        if (m4933g2 == 0 || (m4933g = m4933g(35632, str2)) == 0) {
            return 0;
        }
        int glCreateProgram = GLES20.glCreateProgram();
        if (glCreateProgram != 0) {
            GLES20.glAttachShader(glCreateProgram, m4933g2);
            m4938a("glAttachShader");
            GLES20.glAttachShader(glCreateProgram, m4933g);
            m4938a("glAttachShader");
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

    /* renamed from: d */
    public abstract GSYVideoGLView.AbstractC6265c mo4923d();

    /* renamed from: e */
    public float[] m4935e() {
        return this.f25321d;
    }

    /* renamed from: f */
    public void m4934f() {
        int i = this.f25323f;
        if (i == 0 || this.f25324g == 0) {
            return;
        }
        Matrix.scaleM(this.f25321d, 0, i / this.f25320c.getWidth(), this.f25324g / this.f25320c.getHeight(), 1.0f);
    }

    /* renamed from: g */
    protected int m4933g(int i, String str) {
        int glCreateShader = GLES20.glCreateShader(i);
        if (glCreateShader != 0) {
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
        return glCreateShader;
    }

    /* renamed from: h */
    public void m4932h(Surface surface) {
        this.f25330m.post(new RunnableC6258a(surface));
    }

    /* renamed from: i */
    public void m4931i(int i) {
        this.f25326i = i;
    }

    /* renamed from: j */
    public void m4930j(int i) {
        this.f25325h = i;
    }

    /* renamed from: k */
    public void m4929k(int i) {
        this.f25324g = i;
    }

    /* renamed from: l */
    public void m4928l(int i) {
        this.f25323f = i;
    }

    /* renamed from: m */
    public abstract void mo4922m(GSYVideoGLView.AbstractC6265c abstractC6265c);

    /* renamed from: n */
    public void m4927n(AbstractC6267a abstractC6267a) {
        this.f25319b = abstractC6267a;
    }

    /* renamed from: o */
    public void m4926o(AbstractC6268b abstractC6268b) {
        this.f25329l = abstractC6268b;
    }

    /* renamed from: p */
    public abstract void mo4921p(AbstractC6242f abstractC6242f, boolean z);

    /* renamed from: q */
    public void m4925q(float[] fArr) {
        this.f25321d = fArr;
    }

    /* renamed from: r */
    public void m4924r(GLSurfaceView gLSurfaceView) {
        this.f25320c = gLSurfaceView;
    }

    /* renamed from: s */
    public abstract void mo4920s();
}
