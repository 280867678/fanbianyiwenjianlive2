package com.shuyu.gsyvideoplayer.p361p.p363c;

import android.annotation.SuppressLint;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.view.Surface;
import com.p380uc.crashsdk.export.LogType;
import com.shuyu.gsyvideoplayer.p358m.AbstractC6242f;
import com.shuyu.gsyvideoplayer.p361p.p362b.C6256a;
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
public class C6260b extends AbstractC6257a {

    /* renamed from: n */
    private final float[] f25337n;

    /* renamed from: p */
    private int f25339p;

    /* renamed from: r */
    private int f25341r;

    /* renamed from: s */
    private int f25342s;

    /* renamed from: t */
    private int f25343t;

    /* renamed from: u */
    private int f25344u;

    /* renamed from: x */
    private FloatBuffer f25347x;

    /* renamed from: y */
    private SurfaceTexture f25348y;

    /* renamed from: z */
    private AbstractC6242f f25349z;

    /* renamed from: o */
    private final String f25338o = "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";

    /* renamed from: q */
    private int[] f25340q = new int[2];

    /* renamed from: v */
    private boolean f25345v = false;

    /* renamed from: w */
    private boolean f25346w = false;

    /* renamed from: A */
    private GSYVideoGLView.AbstractC6265c f25336A = new C6256a();

    public C6260b() {
        float[] fArr = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
        this.f25337n = fArr;
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f25347x = asFloatBuffer;
        asFloatBuffer.put(fArr).position(0);
        Matrix.setIdentityM(this.f25322e, 0);
        Matrix.setIdentityM(this.f25321d, 0);
    }

    @Override // com.shuyu.gsyvideoplayer.p361p.p363c.AbstractC6257a
    /* renamed from: d */
    public GSYVideoGLView.AbstractC6265c mo4923d() {
        return this.f25336A;
    }

    @Override // com.shuyu.gsyvideoplayer.p361p.p363c.AbstractC6257a
    /* renamed from: m */
    public void mo4922m(GSYVideoGLView.AbstractC6265c abstractC6265c) {
        if (abstractC6265c != null) {
            this.f25336A = abstractC6265c;
        }
        this.f25327j = true;
        this.f25328k = true;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        synchronized (this) {
            if (this.f25345v) {
                this.f25348y.updateTexImage();
                this.f25348y.getTransformMatrix(this.f25322e);
                this.f25345v = false;
            }
        }
        m4916w();
        m4919t();
        m4915x();
        m4914y(gl10);
        GLES20.glFinish();
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public synchronized void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f25345v = true;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        int m4936c = m4936c(m4917v(), m4918u());
        this.f25339p = m4936c;
        if (m4936c == 0) {
            return;
        }
        this.f25343t = GLES20.glGetAttribLocation(m4936c, "aPosition");
        m4938a("glGetAttribLocation aPosition");
        if (this.f25343t == -1) {
            throw new RuntimeException("Could not get attrib location for aPosition");
        }
        this.f25344u = GLES20.glGetAttribLocation(this.f25339p, "aTextureCoord");
        m4938a("glGetAttribLocation aTextureCoord");
        if (this.f25344u == -1) {
            throw new RuntimeException("Could not get attrib location for aTextureCoord");
        }
        this.f25341r = GLES20.glGetUniformLocation(this.f25339p, "uMVPMatrix");
        m4938a("glGetUniformLocation uMVPMatrix");
        if (this.f25341r == -1) {
            throw new RuntimeException("Could not get attrib location for uMVPMatrix");
        }
        this.f25342s = GLES20.glGetUniformLocation(this.f25339p, "uSTMatrix");
        m4938a("glGetUniformLocation uSTMatrix");
        if (this.f25342s == -1) {
            throw new RuntimeException("Could not get attrib location for uSTMatrix");
        }
        GLES20.glGenTextures(2, this.f25340q, 0);
        GLES20.glBindTexture(36197, this.f25340q[0]);
        m4938a("glBindTexture mTextureID");
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f25340q[0]);
        this.f25348y = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
        m4932h(new Surface(this.f25348y));
    }

    @Override // com.shuyu.gsyvideoplayer.p361p.p363c.AbstractC6257a
    /* renamed from: p */
    public void mo4921p(AbstractC6242f abstractC6242f, boolean z) {
        this.f25349z = abstractC6242f;
        this.f25318a = z;
    }

    @Override // com.shuyu.gsyvideoplayer.p361p.p363c.AbstractC6257a
    /* renamed from: s */
    public void mo4920s() {
        this.f25346w = true;
    }

    /* renamed from: t */
    protected void m4919t() {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.f25340q[0]);
    }

    /* renamed from: u */
    protected String m4918u() {
        return this.f25336A.mo4900a(this.f25320c);
    }

    /* renamed from: v */
    protected String m4917v() {
        return "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
    }

    /* renamed from: w */
    protected void m4916w() {
        if (this.f25327j) {
            this.f25339p = m4936c(m4917v(), m4918u());
            this.f25327j = false;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(LogType.UNEXP_RESTART);
        GLES20.glUseProgram(this.f25339p);
        m4938a("glUseProgram");
    }

    /* renamed from: x */
    protected void m4915x() {
        this.f25347x.position(0);
        GLES20.glVertexAttribPointer(this.f25343t, 3, 5126, false, 20, (Buffer) this.f25347x);
        m4938a("glVertexAttribPointer maPosition");
        GLES20.glEnableVertexAttribArray(this.f25343t);
        m4938a("glEnableVertexAttribArray maPositionHandle");
        this.f25347x.position(3);
        GLES20.glVertexAttribPointer(this.f25344u, 3, 5126, false, 20, (Buffer) this.f25347x);
        m4938a("glVertexAttribPointer maTextureHandle");
        GLES20.glEnableVertexAttribArray(this.f25344u);
        m4938a("glEnableVertexAttribArray maTextureHandle");
        GLES20.glUniformMatrix4fv(this.f25341r, 1, false, this.f25321d, 0);
        GLES20.glUniformMatrix4fv(this.f25342s, 1, false, this.f25322e, 0);
        GLES20.glDrawArrays(5, 0, 4);
        m4938a("glDrawArrays");
    }

    /* renamed from: y */
    protected void m4914y(GL10 gl10) {
        if (this.f25346w) {
            this.f25346w = false;
            if (this.f25349z == null) {
                return;
            }
            this.f25349z.mo4901a(m4937b(0, 0, this.f25320c.getWidth(), this.f25320c.getHeight(), gl10));
        }
    }
}
