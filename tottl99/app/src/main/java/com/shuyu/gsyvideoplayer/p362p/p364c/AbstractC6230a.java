package com.shuyu.gsyvideoplayer.p362p.p364c;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLException;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.p359m.AbstractC6215f;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p366b.AbstractC6240a;
import com.shuyu.gsyvideoplayer.render.view.p366b.AbstractC6241b;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import java.nio.IntBuffer;
import javax.microedition.khronos.opengles.GL10;

@SuppressLint({"ViewConstructor"})
/* renamed from: com.shuyu.gsyvideoplayer.p.c.a */
/* loaded from: classes.dex */
public abstract class AbstractC6230a implements GLSurfaceView.Renderer, SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: b */
    protected AbstractC6240a f23165b;

    /* renamed from: c */
    protected GLSurfaceView f23166c;

    /* renamed from: l */
    protected AbstractC6241b f23175l;

    /* renamed from: a */
    protected boolean f23164a = false;

    /* renamed from: d */
    protected float[] f23167d = new float[16];

    /* renamed from: e */
    protected float[] f23168e = new float[16];

    /* renamed from: f */
    protected int f23169f = 0;

    /* renamed from: g */
    protected int f23170g = 0;

    /* renamed from: h */
    protected int f23171h = 0;

    /* renamed from: i */
    protected int f23172i = 0;

    /* renamed from: j */
    protected boolean f23173j = false;

    /* renamed from: k */
    protected boolean f23174k = false;

    /* renamed from: m */
    protected Handler f23176m = new Handler();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.shuyu.gsyvideoplayer.p.c.a$a */
    /* loaded from: classes.dex */
    public class RunnableC6231a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Surface f23177a;

        RunnableC6231a(Surface surface) {
            AbstractC6230a.this = r1;
            this.f23177a = surface;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6240a abstractC6240a = AbstractC6230a.this.f23165b;
            if (abstractC6240a != null) {
                abstractC6240a.onSurfaceAvailable(this.f23177a);
            }
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.p.c.a$b */
    /* loaded from: classes.dex */
    public class RunnableC6232b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f23179a;

        /* renamed from: b */
        final /* synthetic */ int f23180b;

        RunnableC6232b(String str, int i) {
            AbstractC6230a.this = r1;
            this.f23179a = str;
            this.f23180b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6230a abstractC6230a = AbstractC6230a.this;
            AbstractC6241b abstractC6241b = abstractC6230a.f23175l;
            if (abstractC6241b != null) {
                abstractC6241b.mo22728a(abstractC6230a, this.f23179a + ": glError " + this.f23180b, this.f23180b, AbstractC6230a.this.f23174k);
            }
            AbstractC6230a.this.f23174k = false;
        }
    }

    /* renamed from: a */
    public void mo22650a(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            Debuger.printfError(str + ": glError " + glGetError);
            this.f23176m.post(new RunnableC6232b(str, glGetError));
        }
    }

    /* renamed from: b */
    public Bitmap mo22651b(int i, int i2, int i3, int i4, GL10 gl10) {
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
            return Bitmap.createBitmap(iArr2, i3, i4, this.f23164a ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        } catch (GLException unused) {
            return null;
        }
    }

    /* renamed from: c */
    public int mo22652c(String str, String str2) {
        int mo22656g;
        int mo22656g2 = mo22656g(35633, str);
        if (mo22656g2 == 0 || (mo22656g = mo22656g(35632, str2)) == 0) {
            return 0;
        }
        int glCreateProgram = GLES20.glCreateProgram();
        if (glCreateProgram != 0) {
            GLES20.glAttachShader(glCreateProgram, mo22656g2);
            mo22650a("glAttachShader");
            GLES20.glAttachShader(glCreateProgram, mo22656g);
            mo22650a("glAttachShader");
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
    public abstract GSYVideoGLView.AbstractC6238c mo22653d();

    /* renamed from: e */
    public float[] mo22654e() {
        return this.f23167d;
    }

    /* renamed from: f */
    public void mo22655f() {
        int i = this.f23169f;
        if (i == 0 || this.f23170g == 0) {
            return;
        }
        Matrix.scaleM(this.f23167d, 0, i / this.f23166c.getWidth(), this.f23170g / this.f23166c.getHeight(), 1.0f);
    }

    /* renamed from: g */
    protected int mo22656g(int i, String str) {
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
    public void mo22657h(Surface surface) {
        this.f23176m.post(new RunnableC6231a(surface));
    }

    /* renamed from: i */
    public void mo22658i(int i) {
        this.f23172i = i;
    }

    /* renamed from: j */
    public void mo22659j(int i) {
        this.f23171h = i;
    }

    /* renamed from: k */
    public void mo22660k(int i) {
        this.f23170g = i;
    }

    /* renamed from: l */
    public void mo22661l(int i) {
        this.f23169f = i;
    }

    /* renamed from: m */
    public abstract void mo22662m(GSYVideoGLView.AbstractC6238c abstractC6238c);

    /* renamed from: n */
    public void mo22663n(AbstractC6240a abstractC6240a) {
        this.f23165b = abstractC6240a;
    }

    /* renamed from: o */
    public void mo22664o(AbstractC6241b abstractC6241b) {
        this.f23175l = abstractC6241b;
    }

    /* renamed from: p */
    public abstract void mo22665p(AbstractC6215f abstractC6215f, boolean z);

    /* renamed from: q */
    public void mo22666q(float[] fArr) {
        this.f23167d = fArr;
    }

    /* renamed from: r */
    public void mo22667r(GLSurfaceView gLSurfaceView) {
        this.f23166c = gLSurfaceView;
    }

    /* renamed from: s */
    public abstract void mo22668s();
}
