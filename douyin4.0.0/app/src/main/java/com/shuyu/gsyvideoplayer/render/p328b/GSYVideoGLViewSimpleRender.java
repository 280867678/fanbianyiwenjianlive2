package com.shuyu.gsyvideoplayer.render.p328b;

import android.annotation.SuppressLint;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.view.Surface;
import androidx.work.Data;
import com.shuyu.gsyvideoplayer.p322c.GSYVideoShotListener;
import com.shuyu.gsyvideoplayer.render.p327a.NoEffect;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

@SuppressLint({"ViewConstructor"})
/* renamed from: com.shuyu.gsyvideoplayer.render.b.b */
/* loaded from: classes2.dex */
public class GSYVideoGLViewSimpleRender extends GSYVideoGLViewBaseRender {

    /* renamed from: n */
    protected static final int f34027n = 36197;

    /* renamed from: o */
    private static final int f34028o = 4;

    /* renamed from: p */
    private static final int f34029p = 20;

    /* renamed from: q */
    private static final int f34030q = 0;

    /* renamed from: r */
    private static final int f34031r = 3;

    /* renamed from: D */
    private SurfaceTexture f34035D;

    /* renamed from: E */
    private GSYVideoShotListener f34036E;

    /* renamed from: u */
    private int f34040u;

    /* renamed from: w */
    private int f34042w;

    /* renamed from: x */
    private int f34043x;

    /* renamed from: y */
    private int f34044y;

    /* renamed from: z */
    private int f34045z;

    /* renamed from: s */
    private final float[] f34038s = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: t */
    private final String f34039t = "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";

    /* renamed from: v */
    private int[] f34041v = new int[2];

    /* renamed from: A */
    private boolean f34032A = false;

    /* renamed from: B */
    private boolean f34033B = false;

    /* renamed from: F */
    private GSYVideoGLView.AbstractC6753a f34037F = new NoEffect();

    /* renamed from: C */
    private FloatBuffer f34034C = ByteBuffer.allocateDirect(this.f34038s.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();

    @Override // com.shuyu.gsyvideoplayer.render.p328b.GSYVideoGLViewBaseRender
    /* renamed from: b */
    public void mo5160b() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: t */
    public String m5147t() {
        return "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
    }

    public GSYVideoGLViewSimpleRender() {
        this.f34034C.put(this.f34038s).position(0);
        Matrix.setIdentityM(this.f34013e, 0);
        Matrix.setIdentityM(this.f34012d, 0);
    }

    public void onDrawFrame(GL10 gl10) {
        synchronized (this) {
            if (this.f34032A) {
                this.f34035D.updateTexImage();
                this.f34035D.getTransformMatrix(this.f34013e);
                this.f34032A = false;
            }
        }
        m5157j();
        m5156k();
        m5155l();
        m5161a(gl10);
        GLES20.glFinish();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
    }

    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        this.f34040u = m5173a(m5147t(), m5146u());
        int i = this.f34040u;
        if (i != 0) {
            this.f34044y = GLES20.glGetAttribLocation(i, "aPosition");
            m5174a("glGetAttribLocation aPosition");
            if (this.f34044y != -1) {
                this.f34045z = GLES20.glGetAttribLocation(this.f34040u, "aTextureCoord");
                m5174a("glGetAttribLocation aTextureCoord");
                if (this.f34045z != -1) {
                    this.f34042w = GLES20.glGetUniformLocation(this.f34040u, "uMVPMatrix");
                    m5174a("glGetUniformLocation uMVPMatrix");
                    if (this.f34042w != -1) {
                        this.f34043x = GLES20.glGetUniformLocation(this.f34040u, "uSTMatrix");
                        m5174a("glGetUniformLocation uSTMatrix");
                        if (this.f34043x != -1) {
                            GLES20.glGenTextures(2, this.f34041v, 0);
                            GLES20.glBindTexture(f34027n, this.f34041v[0]);
                            m5174a("glBindTexture mTextureID");
                            GLES20.glTexParameteri(3553, 10241, 9729);
                            GLES20.glTexParameteri(3553, Data.f9484b, 9729);
                            GLES20.glTexParameteri(3553, 10242, 33071);
                            GLES20.glTexParameteri(3553, 10243, 33071);
                            this.f34035D = new SurfaceTexture(this.f34041v[0]);
                            this.f34035D.setOnFrameAvailableListener(this);
                            m5177a(new Surface(this.f34035D));
                            return;
                        }
                        throw new RuntimeException("Could not get attrib location for uSTMatrix");
                    }
                    throw new RuntimeException("Could not get attrib location for uMVPMatrix");
                }
                throw new RuntimeException("Could not get attrib location for aTextureCoord");
            }
            throw new RuntimeException("Could not get attrib location for aPosition");
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public synchronized void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f34032A = true;
    }

    @Override // com.shuyu.gsyvideoplayer.render.p328b.GSYVideoGLViewBaseRender
    /* renamed from: a */
    public void mo5162a(GSYVideoGLView.AbstractC6753a aVar) {
        if (aVar != null) {
            this.f34037F = aVar;
        }
        this.f34018j = true;
        this.f34019k = true;
    }

    @Override // com.shuyu.gsyvideoplayer.render.p328b.GSYVideoGLViewBaseRender
    /* renamed from: e */
    public GSYVideoGLView.AbstractC6753a mo5158e() {
        return this.f34037F;
    }

    /* renamed from: j */
    protected void m5157j() {
        if (this.f34018j) {
            this.f34040u = m5173a(m5147t(), m5146u());
            this.f34018j = false;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16640);
        GLES20.glUseProgram(this.f34040u);
        m5174a("glUseProgram");
    }

    /* renamed from: k */
    protected void m5156k() {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(f34027n, this.f34041v[0]);
    }

    /* renamed from: a */
    protected void m5161a(GL10 gl10) {
        if (this.f34033B) {
            this.f34033B = false;
            if (this.f34036E != null) {
                this.f34036E.mo5134a(m5180a(0, 0, this.f34011c.getWidth(), this.f34011c.getHeight(), gl10));
            }
        }
    }

    /* renamed from: l */
    protected void m5155l() {
        this.f34034C.position(0);
        GLES20.glVertexAttribPointer(this.f34044y, 3, 5126, false, 20, (Buffer) this.f34034C);
        m5174a("glVertexAttribPointer maPosition");
        GLES20.glEnableVertexAttribArray(this.f34044y);
        m5174a("glEnableVertexAttribArray maPositionHandle");
        this.f34034C.position(3);
        GLES20.glVertexAttribPointer(this.f34045z, 3, 5126, false, 20, (Buffer) this.f34034C);
        m5174a("glVertexAttribPointer maTextureHandle");
        GLES20.glEnableVertexAttribArray(this.f34045z);
        m5174a("glEnableVertexAttribArray maTextureHandle");
        GLES20.glUniformMatrix4fv(this.f34042w, 1, false, this.f34012d, 0);
        GLES20.glUniformMatrix4fv(this.f34043x, 1, false, this.f34013e, 0);
        GLES20.glDrawArrays(5, 0, 4);
        m5174a("glDrawArrays");
    }

    /* renamed from: m */
    public int m5154m() {
        return this.f34040u;
    }

    /* renamed from: n */
    public int m5153n() {
        return this.f34042w;
    }

    /* renamed from: o */
    public int m5152o() {
        return this.f34043x;
    }

    /* renamed from: p */
    public int m5151p() {
        return this.f34044y;
    }

    /* renamed from: q */
    public int m5150q() {
        return this.f34045z;
    }

    /* renamed from: r */
    public float[] m5149r() {
        return this.f34013e;
    }

    /* renamed from: s */
    public int[] m5148s() {
        return this.f34041v;
    }

    /* renamed from: u */
    protected String m5146u() {
        return this.f34037F.mo5133a(this.f34011c);
    }

    @Override // com.shuyu.gsyvideoplayer.render.p328b.GSYVideoGLViewBaseRender
    /* renamed from: d */
    public void mo5159d() {
        this.f34033B = true;
    }

    @Override // com.shuyu.gsyvideoplayer.render.p328b.GSYVideoGLViewBaseRender
    /* renamed from: a */
    public void mo5163a(GSYVideoShotListener eVar, boolean z) {
        this.f34036E = eVar;
        this.f34009a = z;
    }
}
