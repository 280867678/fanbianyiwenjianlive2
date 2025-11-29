package com.shuyu.gsyvideoplayer.render.p329b;

import android.annotation.SuppressLint;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11648e;
import com.shuyu.gsyvideoplayer.render.p328a.C11700q;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

@SuppressLint({"ViewConstructor"})
/* renamed from: com.shuyu.gsyvideoplayer.render.b.b */
/* loaded from: classes4.dex */
public class C11713b extends AbstractC11710a {

    /* renamed from: n */
    protected static final int f39903n = 36197;

    /* renamed from: o */
    private static final int f39904o = 4;

    /* renamed from: p */
    private static final int f39905p = 20;

    /* renamed from: q */
    private static final int f39906q = 0;

    /* renamed from: r */
    private static final int f39907r = 3;

    /* renamed from: D */
    private SurfaceTexture f39911D;

    /* renamed from: E */
    private AbstractC11648e f39912E;

    /* renamed from: u */
    private int f39916u;

    /* renamed from: w */
    private int f39918w;

    /* renamed from: x */
    private int f39919x;

    /* renamed from: y */
    private int f39920y;

    /* renamed from: z */
    private int f39921z;

    /* renamed from: s */
    private final float[] f39914s = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: t */
    private final String f39915t = "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";

    /* renamed from: v */
    private int[] f39917v = new int[2];

    /* renamed from: A */
    private boolean f39908A = false;

    /* renamed from: B */
    private boolean f39909B = false;

    /* renamed from: F */
    private GSYVideoGLView.AbstractC11717a f39913F = new C11700q();

    /* renamed from: C */
    private FloatBuffer f39910C = ByteBuffer.allocateDirect(this.f39914s.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();

    @Override // com.shuyu.gsyvideoplayer.render.p329b.AbstractC11710a
    /* renamed from: a */
    public void mo32939a() {
    }

    /* renamed from: t */
    protected String m32923t() {
        return "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
    }

    public C11713b() {
        this.f39910C.put(this.f39914s).position(0);
        Matrix.setIdentityM(this.f39889e, 0);
        Matrix.setIdentityM(this.f39888d, 0);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        synchronized (this) {
            if (this.f39908A) {
                this.f39911D.updateTexImage();
                this.f39911D.getTransformMatrix(this.f39889e);
                this.f39908A = false;
            }
        }
        m32933j();
        m32932k();
        m32931l();
        m32936a(gl10);
        GLES20.glFinish();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        this.f39916u = m32950a(m32923t(), m32922u());
        int i = this.f39916u;
        if (i != 0) {
            this.f39920y = GLES20.glGetAttribLocation(i, "aPosition");
            m32951a("glGetAttribLocation aPosition");
            if (this.f39920y != -1) {
                this.f39921z = GLES20.glGetAttribLocation(this.f39916u, "aTextureCoord");
                m32951a("glGetAttribLocation aTextureCoord");
                if (this.f39921z != -1) {
                    this.f39918w = GLES20.glGetUniformLocation(this.f39916u, "uMVPMatrix");
                    m32951a("glGetUniformLocation uMVPMatrix");
                    if (this.f39918w != -1) {
                        this.f39919x = GLES20.glGetUniformLocation(this.f39916u, "uSTMatrix");
                        m32951a("glGetUniformLocation uSTMatrix");
                        if (this.f39919x != -1) {
                            GLES20.glGenTextures(2, this.f39917v, 0);
                            GLES20.glBindTexture(f39903n, this.f39917v[0]);
                            m32951a("glBindTexture mTextureID");
                            GLES20.glTexParameteri(3553, 10241, 9729);
                            GLES20.glTexParameteri(3553, 10240, 9729);
                            GLES20.glTexParameteri(3553, 10242, 33071);
                            GLES20.glTexParameteri(3553, 10243, 33071);
                            this.f39911D = new SurfaceTexture(this.f39917v[0]);
                            this.f39911D.setOnFrameAvailableListener(this);
                            m32954a(new Surface(this.f39911D));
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
        this.f39908A = true;
    }

    @Override // com.shuyu.gsyvideoplayer.render.p329b.AbstractC11710a
    /* renamed from: a */
    public void mo32937a(GSYVideoGLView.AbstractC11717a aVar) {
        if (aVar != null) {
            this.f39913F = aVar;
        }
        this.f39894j = true;
        this.f39895k = true;
    }

    @Override // com.shuyu.gsyvideoplayer.render.p329b.AbstractC11710a
    /* renamed from: d */
    public GSYVideoGLView.AbstractC11717a mo32934d() {
        return this.f39913F;
    }

    /* renamed from: j */
    protected void m32933j() {
        if (this.f39894j) {
            this.f39916u = m32950a(m32923t(), m32922u());
            this.f39894j = false;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16640);
        GLES20.glUseProgram(this.f39916u);
        m32951a("glUseProgram");
    }

    /* renamed from: k */
    protected void m32932k() {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(f39903n, this.f39917v[0]);
    }

    /* renamed from: a */
    protected void m32936a(GL10 gl10) {
        if (this.f39909B) {
            this.f39909B = false;
            if (this.f39912E != null) {
                this.f39912E.mo32911a(m32957a(0, 0, this.f39887c.getWidth(), this.f39887c.getHeight(), gl10));
            }
        }
    }

    /* renamed from: l */
    protected void m32931l() {
        this.f39910C.position(0);
        GLES20.glVertexAttribPointer(this.f39920y, 3, 5126, false, 20, (Buffer) this.f39910C);
        m32951a("glVertexAttribPointer maPosition");
        GLES20.glEnableVertexAttribArray(this.f39920y);
        m32951a("glEnableVertexAttribArray maPositionHandle");
        this.f39910C.position(3);
        GLES20.glVertexAttribPointer(this.f39921z, 3, 5126, false, 20, (Buffer) this.f39910C);
        m32951a("glVertexAttribPointer maTextureHandle");
        GLES20.glEnableVertexAttribArray(this.f39921z);
        m32951a("glEnableVertexAttribArray maTextureHandle");
        GLES20.glUniformMatrix4fv(this.f39918w, 1, false, this.f39888d, 0);
        GLES20.glUniformMatrix4fv(this.f39919x, 1, false, this.f39889e, 0);
        GLES20.glDrawArrays(5, 0, 4);
        m32951a("glDrawArrays");
    }

    /* renamed from: m */
    public int m32930m() {
        return this.f39916u;
    }

    /* renamed from: n */
    public int m32929n() {
        return this.f39918w;
    }

    /* renamed from: o */
    public int m32928o() {
        return this.f39919x;
    }

    /* renamed from: p */
    public int m32927p() {
        return this.f39920y;
    }

    /* renamed from: q */
    public int m32926q() {
        return this.f39921z;
    }

    /* renamed from: r */
    public float[] m32925r() {
        return this.f39889e;
    }

    /* renamed from: s */
    public int[] m32924s() {
        return this.f39917v;
    }

    /* renamed from: u */
    protected String m32922u() {
        return this.f39913F.mo32910a(this.f39887c);
    }

    @Override // com.shuyu.gsyvideoplayer.render.p329b.AbstractC11710a
    /* renamed from: c */
    public void mo32935c() {
        this.f39909B = true;
    }

    @Override // com.shuyu.gsyvideoplayer.render.p329b.AbstractC11710a
    /* renamed from: a */
    public void mo32938a(AbstractC11648e eVar, boolean z) {
        this.f39912E = eVar;
        this.f39885a = z;
    }
}
