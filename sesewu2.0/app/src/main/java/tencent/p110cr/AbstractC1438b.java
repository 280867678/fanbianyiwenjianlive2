package tencent.p110cr;

import android.annotation.SuppressLint;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import java.util.Objects;
import tencent.p174er.GLSurfaceListener;
import tencent.p174er.GSYVideoGLRenderErrorListener;

/* compiled from: GSYVideoGLViewBaseRender.java */
@SuppressLint({"ViewConstructor"})
/* renamed from: tencent.cr.b */
/* loaded from: classes.dex */
public abstract class AbstractC1438b implements GLSurfaceView.Renderer, SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: b */
    public GLSurfaceListener f7048b;

    /* renamed from: c */
    public GLSurfaceView f7049c;

    /* renamed from: j */
    public GSYVideoGLRenderErrorListener f7056j;

    /* renamed from: a */
    public boolean f7047a = false;

    /* renamed from: d */
    public float[] f7050d = new float[16];

    /* renamed from: e */
    public float[] f7051e = new float[16];

    /* renamed from: f */
    public int f7052f = 0;

    /* renamed from: g */
    public int f7053g = 0;

    /* renamed from: h */
    public boolean f7054h = false;

    /* renamed from: i */
    public boolean f7055i = false;

    /* renamed from: k */
    public Handler f7057k = new Handler();

    /* compiled from: GSYVideoGLViewBaseRender.java */
    /* renamed from: tencent.cr.b$a */
    /* loaded from: classes.dex */
    public class RunnableC1439a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f7058a;

        /* renamed from: b */
        public final /* synthetic */ int f7059b;

        public RunnableC1439a(String str, int i) {
            this.f7058a = str;
            this.f7059b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC1438b bVar = AbstractC1438b.this;
            GSYVideoGLRenderErrorListener bVar2 = bVar.f7056j;
            if (bVar2 != null) {
                boolean z = bVar.f7055i;
                GSYVideoGLView.C0563b bVar3 = (GSYVideoGLView.C0563b) bVar2;
                Objects.requireNonNull(bVar3);
                if (z) {
                    GSYVideoGLView.m11315e(bVar3.f3398a, bVar3.f3399b, bVar3.f3400c, bVar3.f3401d, bVar3.f3402e, ((GSYVideoGLViewSimpleRender) bVar).f7072x, bVar.f7050d, bVar, bVar3.f3403f);
                }
            }
            AbstractC1438b.this.f7055i = false;
        }
    }

    /* renamed from: a */
    public void m9325a(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            Debuger.printfError(str + ": glError " + glGetError);
            this.f7057k.post(new RunnableC1439a(str, glGetError));
        }
    }

    /* renamed from: b */
    public int m9324b(String str, String str2) {
        int c;
        int c2 = m9323c(35633, str);
        if (c2 == 0 || (c = m9323c(35632, str2)) == 0) {
            return 0;
        }
        int glCreateProgram = GLES20.glCreateProgram();
        if (glCreateProgram != 0) {
            GLES20.glAttachShader(glCreateProgram, c2);
            m9325a("glAttachShader");
            GLES20.glAttachShader(glCreateProgram, c);
            m9325a("glAttachShader");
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

    /* renamed from: c */
    public int m9323c(int i, String str) {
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
}
