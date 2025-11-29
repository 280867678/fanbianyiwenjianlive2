package com.shuyu.gsyvideoplayer.p366p.p368c;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLException;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.p363m.AbstractC6584f;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p370b.AbstractC6609a;
import com.shuyu.gsyvideoplayer.render.view.p370b.AbstractC6610b;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import java.nio.IntBuffer;
import javax.microedition.khronos.opengles.GL10;

@SuppressLint({"ViewConstructor"})
/* renamed from: com.shuyu.gsyvideoplayer.p.c.a */
/* loaded from: classes.dex */
public abstract class AbstractC6599a implements GLSurfaceView.Renderer, SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: b */
    protected AbstractC6609a f26077b;

    /* renamed from: c */
    protected GLSurfaceView f26078c;

    /* renamed from: l */
    protected AbstractC6610b f26087l;

    /* renamed from: a */
    protected boolean f26076a = false;

    /* renamed from: d */
    protected float[] f26079d = new float[16];

    /* renamed from: e */
    protected float[] f26080e = new float[16];

    /* renamed from: f */
    protected int f26081f = 0;

    /* renamed from: g */
    protected int f26082g = 0;

    /* renamed from: h */
    protected int f26083h = 0;

    /* renamed from: i */
    protected int f26084i = 0;

    /* renamed from: j */
    protected boolean f26085j = false;

    /* renamed from: k */
    protected boolean f26086k = false;

    /* renamed from: m */
    protected Handler f26088m = new Handler();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.shuyu.gsyvideoplayer.p.c.a$a */
    /* loaded from: classes.dex */
    public class RunnableC6600a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Surface f26089a;

        RunnableC6600a(Surface surface) {
            AbstractC6599a.this = r1;
            this.f26089a = surface;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6609a abstractC6609a = AbstractC6599a.this.f26077b;
            if (abstractC6609a != null) {
                abstractC6609a.onSurfaceAvailable(this.f26089a);
            }
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.p.c.a$b */
    /* loaded from: classes.dex */
    public class RunnableC6601b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f26091a;

        /* renamed from: b */
        final /* synthetic */ int f26092b;

        RunnableC6601b(String str, int i) {
            AbstractC6599a.this = r1;
            this.f26091a = str;
            this.f26092b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6599a abstractC6599a = AbstractC6599a.this;
            AbstractC6610b abstractC6610b = abstractC6599a.f26087l;
            if (abstractC6610b != null) {
                abstractC6610b.mo5022a(abstractC6599a, this.f26091a + ": glError " + this.f26092b, this.f26092b, AbstractC6599a.this.f26086k);
            }
            AbstractC6599a.this.f26086k = false;
        }
    }

    /* renamed from: a */
    public void m5065a(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            Debuger.printfError(str + ": glError " + glGetError);
            this.f26088m.post(new RunnableC6601b(str, glGetError));
        }
    }

    /* renamed from: b */
    public Bitmap m5064b(int i, int i2, int i3, int i4, GL10 gl10) {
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
            return Bitmap.createBitmap(iArr2, i3, i4, this.f26076a ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        } catch (GLException unused) {
            return null;
        }
    }

    /* renamed from: c */
    public int m5063c(String str, String str2) {
        int m5060g;
        int m5060g2 = m5060g(35633, str);
        if (m5060g2 == 0 || (m5060g = m5060g(35632, str2)) == 0) {
            return 0;
        }
        int glCreateProgram = GLES20.glCreateProgram();
        if (glCreateProgram != 0) {
            GLES20.glAttachShader(glCreateProgram, m5060g2);
            m5065a("glAttachShader");
            GLES20.glAttachShader(glCreateProgram, m5060g);
            m5065a("glAttachShader");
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
    public abstract GSYVideoGLView.AbstractC6607c mo5050d();

    /* renamed from: e */
    public float[] m5062e() {
        return this.f26079d;
    }

    /* renamed from: f */
    public void m5061f() {
        int i = this.f26081f;
        if (i == 0 || this.f26082g == 0) {
            return;
        }
        Matrix.scaleM(this.f26079d, 0, i / this.f26078c.getWidth(), this.f26082g / this.f26078c.getHeight(), 1.0f);
    }

    /* renamed from: g */
    protected int m5060g(int i, String str) {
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
    public void m5059h(Surface surface) {
        this.f26088m.post(new RunnableC6600a(surface));
    }

    /* renamed from: i */
    public void m5058i(int i) {
        this.f26084i = i;
    }

    /* renamed from: j */
    public void m5057j(int i) {
        this.f26083h = i;
    }

    /* renamed from: k */
    public void m5056k(int i) {
        this.f26082g = i;
    }

    /* renamed from: l */
    public void m5055l(int i) {
        this.f26081f = i;
    }

    /* renamed from: m */
    public abstract void mo5049m(GSYVideoGLView.AbstractC6607c abstractC6607c);

    /* renamed from: n */
    public void m5054n(AbstractC6609a abstractC6609a) {
        this.f26077b = abstractC6609a;
    }

    /* renamed from: o */
    public void m5053o(AbstractC6610b abstractC6610b) {
        this.f26087l = abstractC6610b;
    }

    /* renamed from: p */
    public abstract void mo5048p(AbstractC6584f abstractC6584f, boolean z);

    /* renamed from: q */
    public void m5052q(float[] fArr) {
        this.f26079d = fArr;
    }

    /* renamed from: r */
    public void m5051r(GLSurfaceView gLSurfaceView) {
        this.f26078c = gLSurfaceView;
    }

    /* renamed from: s */
    public abstract void mo5047s();
}
