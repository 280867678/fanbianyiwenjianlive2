package com.shuyu.gsyvideoplayer.p366p.p368c;

import android.annotation.SuppressLint;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.view.Surface;
import com.p385uc.crashsdk.export.LogType;
import com.shuyu.gsyvideoplayer.p363m.AbstractC6584f;
import com.shuyu.gsyvideoplayer.p366p.p367b.C6598a;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

@SuppressLint({"ViewConstructor"})
/* renamed from: com.shuyu.gsyvideoplayer.p.c.b */
/* loaded from: classes.dex */
public class C6602b extends AbstractC6599a {

    /* renamed from: n */
    private final float[] f26095n;

    /* renamed from: p */
    private int f26097p;

    /* renamed from: r */
    private int f26099r;

    /* renamed from: s */
    private int f26100s;

    /* renamed from: t */
    private int f26101t;

    /* renamed from: u */
    private int f26102u;

    /* renamed from: x */
    private FloatBuffer f26105x;

    /* renamed from: y */
    private SurfaceTexture f26106y;

    /* renamed from: z */
    private AbstractC6584f f26107z;

    /* renamed from: o */
    private final String f26096o = "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";

    /* renamed from: q */
    private int[] f26098q = new int[2];

    /* renamed from: v */
    private boolean f26103v = false;

    /* renamed from: w */
    private boolean f26104w = false;

    /* renamed from: A */
    private GSYVideoGLView.AbstractC6607c f26094A = new C6598a();

    public C6602b() {
        float[] fArr = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
        this.f26095n = fArr;
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f26105x = asFloatBuffer;
        asFloatBuffer.put(fArr).position(0);
        Matrix.setIdentityM(this.f26080e, 0);
        Matrix.setIdentityM(this.f26079d, 0);
    }

    @Override // com.shuyu.gsyvideoplayer.p366p.p368c.AbstractC6599a
    /* renamed from: d */
    public GSYVideoGLView.AbstractC6607c mo5050d() {
        return this.f26094A;
    }

    @Override // com.shuyu.gsyvideoplayer.p366p.p368c.AbstractC6599a
    /* renamed from: m */
    public void mo5049m(GSYVideoGLView.AbstractC6607c abstractC6607c) {
        if (abstractC6607c != null) {
            this.f26094A = abstractC6607c;
        }
        this.f26085j = true;
        this.f26086k = true;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        synchronized (this) {
            if (this.f26103v) {
                this.f26106y.updateTexImage();
                this.f26106y.getTransformMatrix(this.f26080e);
                this.f26103v = false;
            }
        }
        m5043w();
        m5046t();
        m5042x();
        m5041y(gl10);
        GLES20.glFinish();
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public synchronized void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f26103v = true;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        int m5063c = m5063c(m5044v(), m5045u());
        this.f26097p = m5063c;
        if (m5063c == 0) {
            return;
        }
        this.f26101t = GLES20.glGetAttribLocation(m5063c, "aPosition");
        m5065a("glGetAttribLocation aPosition");
        if (this.f26101t == -1) {
            throw new RuntimeException("Could not get attrib location for aPosition");
        }
        this.f26102u = GLES20.glGetAttribLocation(this.f26097p, "aTextureCoord");
        m5065a("glGetAttribLocation aTextureCoord");
        if (this.f26102u == -1) {
            throw new RuntimeException("Could not get attrib location for aTextureCoord");
        }
        this.f26099r = GLES20.glGetUniformLocation(this.f26097p, "uMVPMatrix");
        m5065a("glGetUniformLocation uMVPMatrix");
        if (this.f26099r == -1) {
            throw new RuntimeException("Could not get attrib location for uMVPMatrix");
        }
        this.f26100s = GLES20.glGetUniformLocation(this.f26097p, "uSTMatrix");
        m5065a("glGetUniformLocation uSTMatrix");
        if (this.f26100s == -1) {
            throw new RuntimeException("Could not get attrib location for uSTMatrix");
        }
        GLES20.glGenTextures(2, this.f26098q, 0);
        GLES20.glBindTexture(36197, this.f26098q[0]);
        m5065a("glBindTexture mTextureID");
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f26098q[0]);
        this.f26106y = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
        m5059h(new Surface(this.f26106y));
    }

    @Override // com.shuyu.gsyvideoplayer.p366p.p368c.AbstractC6599a
    /* renamed from: p */
    public void mo5048p(AbstractC6584f abstractC6584f, boolean z) {
        this.f26107z = abstractC6584f;
        this.f26076a = z;
    }

    @Override // com.shuyu.gsyvideoplayer.p366p.p368c.AbstractC6599a
    /* renamed from: s */
    public void mo5047s() {
        this.f26104w = true;
    }

    /* renamed from: t */
    protected void m5046t() {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.f26098q[0]);
    }

    /* renamed from: u */
    protected String m5045u() {
        return this.f26094A.mo5027a(this.f26078c);
    }

    /* renamed from: v */
    protected String m5044v() {
        return "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
    }

    /* renamed from: w */
    protected void m5043w() {
        if (this.f26085j) {
            this.f26097p = m5063c(m5044v(), m5045u());
            this.f26085j = false;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(LogType.UNEXP_RESTART);
        GLES20.glUseProgram(this.f26097p);
        m5065a("glUseProgram");
    }

    /* renamed from: x */
    protected void m5042x() {
        this.f26105x.position(0);
        GLES20.glVertexAttribPointer(this.f26101t, 3, 5126, false, 20, (Buffer) this.f26105x);
        m5065a("glVertexAttribPointer maPosition");
        GLES20.glEnableVertexAttribArray(this.f26101t);
        m5065a("glEnableVertexAttribArray maPositionHandle");
        this.f26105x.position(3);
        GLES20.glVertexAttribPointer(this.f26102u, 3, 5126, false, 20, (Buffer) this.f26105x);
        m5065a("glVertexAttribPointer maTextureHandle");
        GLES20.glEnableVertexAttribArray(this.f26102u);
        m5065a("glEnableVertexAttribArray maTextureHandle");
        GLES20.glUniformMatrix4fv(this.f26099r, 1, false, this.f26079d, 0);
        GLES20.glUniformMatrix4fv(this.f26100s, 1, false, this.f26080e, 0);
        GLES20.glDrawArrays(5, 0, 4);
        m5065a("glDrawArrays");
    }

    /* renamed from: y */
    protected void m5041y(GL10 gl10) {
        if (this.f26104w) {
            this.f26104w = false;
            if (this.f26107z == null) {
                return;
            }
            this.f26107z.mo5028a(m5064b(0, 0, this.f26078c.getWidth(), this.f26078c.getHeight(), gl10));
        }
    }
}
