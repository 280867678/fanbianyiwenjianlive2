package p067e.p291s.p292a.p298i.p300c;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLException;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.support.p004v7.widget.helper.ItemTouchHelper;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import java.nio.IntBuffer;
import javax.microedition.khronos.opengles.GL10;
import p067e.p291s.p292a.p295f.GSYVideoShotListener;
import p067e.p291s.p292a.p298i.p301d.p302b.GLSurfaceListener;
import p067e.p291s.p292a.p298i.p301d.p302b.GSYVideoGLRenderErrorListener;

@SuppressLint({"ViewConstructor"})
/* renamed from: e.s.a.i.c.a */
/* loaded from: classes2.dex */
public abstract class GSYVideoGLViewBaseRender implements GLSurfaceView.Renderer, SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: c */
    public GLSurfaceListener f17478c;

    /* renamed from: d */
    public GLSurfaceView f17479d;

    /* renamed from: k */
    public GSYVideoGLRenderErrorListener f17486k;

    /* renamed from: b */
    public boolean f17477b = false;

    /* renamed from: e */
    public float[] f17480e = new float[16];

    /* renamed from: f */
    public float[] f17481f = new float[16];

    /* renamed from: g */
    public int f17482g = 0;

    /* renamed from: h */
    public int f17483h = 0;

    /* renamed from: i */
    public boolean f17484i = false;

    /* renamed from: j */
    public boolean f17485j = false;

    /* renamed from: l */
    public Handler f17487l = new Handler();

    /* compiled from: GSYVideoGLViewBaseRender.java */
    /* renamed from: e.s.a.i.c.a$a */
    /* loaded from: classes2.dex */
    public class RunnableC4779a implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ Surface f17488b;

        public RunnableC4779a(Surface surface) {
            this.f17488b = surface;
        }

        @Override // java.lang.Runnable
        public void run() {
            GLSurfaceListener aVar = GSYVideoGLViewBaseRender.this.f17478c;
            if (aVar != null) {
                aVar.onSurfaceAvailable(this.f17488b);
            }
        }
    }

    /* compiled from: GSYVideoGLViewBaseRender.java */
    /* renamed from: e.s.a.i.c.a$b */
    /* loaded from: classes2.dex */
    public class RunnableC4780b implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ String f17490b;

        /* renamed from: c */
        public final /* synthetic */ int f17491c;

        public RunnableC4780b(String str, int i) {
            this.f17490b = str;
            this.f17491c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            GSYVideoGLViewBaseRender aVar = GSYVideoGLViewBaseRender.this;
            GSYVideoGLRenderErrorListener bVar = aVar.f17486k;
            if (bVar != null) {
                bVar.mo4583a(aVar, this.f17490b + ": glError " + this.f17491c, this.f17491c, GSYVideoGLViewBaseRender.this.f17485j);
            }
            GSYVideoGLViewBaseRender.this.f17485j = false;
        }
    }

    /* renamed from: a */
    public abstract GSYVideoGLView.AbstractC1838c mo4597a();

    /* renamed from: a */
    public void m4612a(int i) {
    }

    /* renamed from: a */
    public void m4609a(GLSurfaceView gLSurfaceView) {
        this.f17479d = gLSurfaceView;
    }

    /* renamed from: a */
    public abstract void mo4596a(GSYVideoGLView.AbstractC1838c cVar);

    /* renamed from: a */
    public abstract void mo4595a(GSYVideoShotListener eVar, boolean z);

    /* renamed from: b */
    public void m4601b(int i) {
    }

    /* renamed from: b */
    public float[] m4602b() {
        return this.f17480e;
    }

    /* renamed from: c */
    public void m4599c(int i) {
        this.f17483h = i;
    }

    /* renamed from: d */
    public abstract void mo4593d();

    /* renamed from: d */
    public void m4598d(int i) {
        this.f17482g = i;
    }

    /* renamed from: a */
    public void m4608a(Surface surface) {
        this.f17487l.post(new RunnableC4779a(surface));
    }

    /* renamed from: c */
    public void m4600c() {
        int i = this.f17482g;
        if (i != 0 && this.f17483h != 0) {
            Matrix.scaleM(this.f17480e, 0, i / this.f17479d.getWidth(), this.f17483h / this.f17479d.getHeight(), 1.0f);
        }
    }

    /* renamed from: a */
    public int m4610a(int i, String str) {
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
    public int m4604a(String str, String str2) {
        int a;
        int a2 = m4610a(35633, str);
        if (a2 == 0 || (a = m4610a(35632, str2)) == 0) {
            return 0;
        }
        int glCreateProgram = GLES20.glCreateProgram();
        if (glCreateProgram != 0) {
            GLES20.glAttachShader(glCreateProgram, a2);
            m4605a("glAttachShader");
            GLES20.glAttachShader(glCreateProgram, a);
            m4605a("glAttachShader");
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
    public void m4605a(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            Debuger.printfError(str + ": glError " + glGetError);
            this.f17487l.post(new RunnableC4780b(str, glGetError));
        }
    }

    /* renamed from: a */
    public Bitmap m4611a(int i, int i2, int i3, int i4, GL10 gl10) {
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
                    iArr2[i8 + i9] = (i10 & (-16711936)) | ((i10 << 16) & ItemTouchHelper.ACTION_MODE_DRAG_MASK) | ((i10 >> 16) & 255);
                }
            }
            return this.f17477b ? Bitmap.createBitmap(iArr2, i3, i4, Bitmap.Config.ARGB_8888) : Bitmap.createBitmap(iArr2, i3, i4, Bitmap.Config.RGB_565);
        } catch (GLException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public void m4607a(GLSurfaceListener aVar) {
        this.f17478c = aVar;
    }

    /* renamed from: a */
    public void m4603a(float[] fArr) {
        this.f17480e = fArr;
    }

    /* renamed from: a */
    public void m4606a(GSYVideoGLRenderErrorListener bVar) {
        this.f17486k = bVar;
    }
}
