package e.s.a.i.c;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLException;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.support.v7.widget.helper.ItemTouchHelper;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import e.s.a.f.e;
import java.nio.IntBuffer;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: GSYVideoGLViewBaseRender.java */
@SuppressLint({"ViewConstructor"})
/* loaded from: classes2.dex */
public abstract class a implements GLSurfaceView.Renderer, SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: c  reason: collision with root package name */
    public e.s.a.i.d.b.a f11708c;

    /* renamed from: d  reason: collision with root package name */
    public GLSurfaceView f11709d;
    public e.s.a.i.d.b.b k;

    /* renamed from: b  reason: collision with root package name */
    public boolean f11707b = false;

    /* renamed from: e  reason: collision with root package name */
    public float[] f11710e = new float[16];

    /* renamed from: f  reason: collision with root package name */
    public float[] f11711f = new float[16];

    /* renamed from: g  reason: collision with root package name */
    public int f11712g = 0;

    /* renamed from: h  reason: collision with root package name */
    public int f11713h = 0;

    /* renamed from: i  reason: collision with root package name */
    public boolean f11714i = false;
    public boolean j = false;
    public Handler l = new Handler();

    /* compiled from: GSYVideoGLViewBaseRender.java */
    /* renamed from: e.s.a.i.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class RunnableC0123a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Surface f11715b;

        public RunnableC0123a(Surface surface) {
            this.f11715b = surface;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.s.a.i.d.b.a aVar = a.this.f11708c;
            if (aVar != null) {
                aVar.onSurfaceAvailable(this.f11715b);
            }
        }
    }

    /* compiled from: GSYVideoGLViewBaseRender.java */
    /* loaded from: classes2.dex */
    public class b implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f11717b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f11718c;

        public b(String str, int i2) {
            this.f11717b = str;
            this.f11718c = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            e.s.a.i.d.b.b bVar = aVar.k;
            if (bVar != null) {
                bVar.a(aVar, this.f11717b + ": glError " + this.f11718c, this.f11718c, a.this.j);
            }
            a.this.j = false;
        }
    }

    public abstract GSYVideoGLView.c a();

    public void a(int i2) {
    }

    public void a(GLSurfaceView gLSurfaceView) {
        this.f11709d = gLSurfaceView;
    }

    public abstract void a(GSYVideoGLView.c cVar);

    public abstract void a(e eVar, boolean z);

    public void b(int i2) {
    }

    public float[] b() {
        return this.f11710e;
    }

    public void c(int i2) {
        this.f11713h = i2;
    }

    public abstract void d();

    public void d(int i2) {
        this.f11712g = i2;
    }

    public void a(Surface surface) {
        this.l.post(new RunnableC0123a(surface));
    }

    public void c() {
        int i2 = this.f11712g;
        if (i2 != 0 && this.f11713h != 0) {
            Matrix.scaleM(this.f11710e, 0, i2 / this.f11709d.getWidth(), this.f11713h / this.f11709d.getHeight(), 1.0f);
        }
    }

    public int a(int i2, String str) {
        int glCreateShader = GLES20.glCreateShader(i2);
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
        Debuger.printfError("Could not compile shader " + i2 + ":");
        Debuger.printfError(GLES20.glGetShaderInfoLog(glCreateShader));
        GLES20.glDeleteShader(glCreateShader);
        return 0;
    }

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
                Debuger.printfError("Could not link program: ");
                Debuger.printfError(GLES20.glGetProgramInfoLog(glCreateProgram));
                GLES20.glDeleteProgram(glCreateProgram);
                return 0;
            }
        }
        return glCreateProgram;
    }

    public void a(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            Debuger.printfError(str + ": glError " + glGetError);
            this.l.post(new b(str, glGetError));
        }
    }

    public Bitmap a(int i2, int i3, int i4, int i5, GL10 gl10) {
        int i6 = i4 * i5;
        int[] iArr = new int[i6];
        int[] iArr2 = new int[i6];
        IntBuffer wrap = IntBuffer.wrap(iArr);
        wrap.position(0);
        try {
            gl10.glReadPixels(i2, i3, i4, i5, 6408, 5121, wrap);
            for (int i7 = 0; i7 < i5; i7++) {
                int i8 = i7 * i4;
                int i9 = ((i5 - i7) - 1) * i4;
                for (int i10 = 0; i10 < i4; i10++) {
                    int i11 = iArr[i8 + i10];
                    iArr2[i9 + i10] = (i11 & (-16711936)) | ((i11 << 16) & ItemTouchHelper.ACTION_MODE_DRAG_MASK) | ((i11 >> 16) & 255);
                }
            }
            return this.f11707b ? Bitmap.createBitmap(iArr2, i4, i5, Bitmap.Config.ARGB_8888) : Bitmap.createBitmap(iArr2, i4, i5, Bitmap.Config.RGB_565);
        } catch (GLException unused) {
            return null;
        }
    }

    public void a(e.s.a.i.d.b.a aVar) {
        this.f11708c = aVar;
    }

    public void a(float[] fArr) {
        this.f11710e = fArr;
    }

    public void a(e.s.a.i.d.b.b bVar) {
        this.k = bVar;
    }
}
