package com.shuyu.gsyvideoplayer.render.p299b;

import android.annotation.SuppressLint;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.view.Surface;
import androidx.work.Data;
import com.shuyu.gsyvideoplayer.p293c.GSYVideoShotListener;
import com.shuyu.gsyvideoplayer.render.p298a.NoEffect;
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
    protected static final int f30394n = 36197;

    /* renamed from: o */
    private static final int f30395o = 4;

    /* renamed from: p */
    private static final int f30396p = 20;

    /* renamed from: q */
    private static final int f30397q = 0;

    /* renamed from: r */
    private static final int f30398r = 3;

    /* renamed from: D */
    private SurfaceTexture f30402D;

    /* renamed from: E */
    private GSYVideoShotListener f30403E;

    /* renamed from: u */
    private int f30407u;

    /* renamed from: w */
    private int f30409w;

    /* renamed from: x */
    private int f30410x;

    /* renamed from: y */
    private int f30411y;

    /* renamed from: z */
    private int f30412z;

    /* renamed from: s */
    private final float[] f30405s = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: t */
    private final String f30406t = "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";

    /* renamed from: v */
    private int[] f30408v = new int[2];

    /* renamed from: A */
    private boolean f30399A = false;

    /* renamed from: B */
    private boolean f30400B = false;

    /* renamed from: F */
    private GSYVideoGLView.AbstractC5681a f30404F = new NoEffect();

    /* renamed from: C */
    private FloatBuffer f30401C = ByteBuffer.allocateDirect(this.f30405s.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();

    @Override // com.shuyu.gsyvideoplayer.render.p299b.GSYVideoGLViewBaseRender
    /* renamed from: b */
    public void mo5239b() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: t */
    public String m5226t() {
        return "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
    }

    public GSYVideoGLViewSimpleRender() {
        this.f30401C.put(this.f30405s).position(0);
        Matrix.setIdentityM(this.f30380e, 0);
        Matrix.setIdentityM(this.f30379d, 0);
    }

    public void onDrawFrame(GL10 gl10) {
        synchronized (this) {
            if (this.f30399A) {
                this.f30402D.updateTexImage();
                this.f30402D.getTransformMatrix(this.f30380e);
                this.f30399A = false;
            }
        }
        m5236j();
        m5235k();
        m5234l();
        m5240a(gl10);
        GLES20.glFinish();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
    }

    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        this.f30407u = m5252a(m5226t(), m5225u());
        int i = this.f30407u;
        if (i != 0) {
            this.f30411y = GLES20.glGetAttribLocation(i, "aPosition");
            m5253a("glGetAttribLocation aPosition");
            if (this.f30411y != -1) {
                this.f30412z = GLES20.glGetAttribLocation(this.f30407u, "aTextureCoord");
                m5253a("glGetAttribLocation aTextureCoord");
                if (this.f30412z != -1) {
                    this.f30409w = GLES20.glGetUniformLocation(this.f30407u, "uMVPMatrix");
                    m5253a("glGetUniformLocation uMVPMatrix");
                    if (this.f30409w != -1) {
                        this.f30410x = GLES20.glGetUniformLocation(this.f30407u, "uSTMatrix");
                        m5253a("glGetUniformLocation uSTMatrix");
                        if (this.f30410x != -1) {
                            GLES20.glGenTextures(2, this.f30408v, 0);
                            GLES20.glBindTexture(f30394n, this.f30408v[0]);
                            m5253a("glBindTexture mTextureID");
                            GLES20.glTexParameteri(3553, 10241, 9729);
                            GLES20.glTexParameteri(3553, Data.f8086b, 9729);
                            GLES20.glTexParameteri(3553, 10242, 33071);
                            GLES20.glTexParameteri(3553, 10243, 33071);
                            this.f30402D = new SurfaceTexture(this.f30408v[0]);
                            this.f30402D.setOnFrameAvailableListener(this);
                            m5256a(new Surface(this.f30402D));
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
        this.f30399A = true;
    }

    @Override // com.shuyu.gsyvideoplayer.render.p299b.GSYVideoGLViewBaseRender
    /* renamed from: a */
    public void mo5241a(GSYVideoGLView.AbstractC5681a aVar) {
        if (aVar != null) {
            this.f30404F = aVar;
        }
        this.f30385j = true;
        this.f30386k = true;
    }

    @Override // com.shuyu.gsyvideoplayer.render.p299b.GSYVideoGLViewBaseRender
    /* renamed from: e */
    public GSYVideoGLView.AbstractC5681a mo5237e() {
        return this.f30404F;
    }

    /* renamed from: j */
    protected void m5236j() {
        if (this.f30385j) {
            this.f30407u = m5252a(m5226t(), m5225u());
            this.f30385j = false;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16640);
        GLES20.glUseProgram(this.f30407u);
        m5253a("glUseProgram");
    }

    /* renamed from: k */
    protected void m5235k() {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(f30394n, this.f30408v[0]);
    }

    /* renamed from: a */
    protected void m5240a(GL10 gl10) {
        if (this.f30400B) {
            this.f30400B = false;
            if (this.f30403E != null) {
                this.f30403E.mo5213a(m5259a(0, 0, this.f30378c.getWidth(), this.f30378c.getHeight(), gl10));
            }
        }
    }

    /* renamed from: l */
    protected void m5234l() {
        this.f30401C.position(0);
        GLES20.glVertexAttribPointer(this.f30411y, 3, 5126, false, 20, (Buffer) this.f30401C);
        m5253a("glVertexAttribPointer maPosition");
        GLES20.glEnableVertexAttribArray(this.f30411y);
        m5253a("glEnableVertexAttribArray maPositionHandle");
        this.f30401C.position(3);
        GLES20.glVertexAttribPointer(this.f30412z, 3, 5126, false, 20, (Buffer) this.f30401C);
        m5253a("glVertexAttribPointer maTextureHandle");
        GLES20.glEnableVertexAttribArray(this.f30412z);
        m5253a("glEnableVertexAttribArray maTextureHandle");
        GLES20.glUniformMatrix4fv(this.f30409w, 1, false, this.f30379d, 0);
        GLES20.glUniformMatrix4fv(this.f30410x, 1, false, this.f30380e, 0);
        GLES20.glDrawArrays(5, 0, 4);
        m5253a("glDrawArrays");
    }

    /* renamed from: m */
    public int m5233m() {
        return this.f30407u;
    }

    /* renamed from: n */
    public int m5232n() {
        return this.f30409w;
    }

    /* renamed from: o */
    public int m5231o() {
        return this.f30410x;
    }

    /* renamed from: p */
    public int m5230p() {
        return this.f30411y;
    }

    /* renamed from: q */
    public int m5229q() {
        return this.f30412z;
    }

    /* renamed from: r */
    public float[] m5228r() {
        return this.f30380e;
    }

    /* renamed from: s */
    public int[] m5227s() {
        return this.f30408v;
    }

    /* renamed from: u */
    protected String m5225u() {
        return this.f30404F.mo5212a(this.f30378c);
    }

    @Override // com.shuyu.gsyvideoplayer.render.p299b.GSYVideoGLViewBaseRender
    /* renamed from: d */
    public void mo5238d() {
        this.f30400B = true;
    }

    @Override // com.shuyu.gsyvideoplayer.render.p299b.GSYVideoGLViewBaseRender
    /* renamed from: a */
    public void mo5242a(GSYVideoShotListener eVar, boolean z) {
        this.f30403E = eVar;
        this.f30376a = z;
    }
}
