package com.shuyu.gsyvideoplayer.p362p.p364c;

import android.annotation.SuppressLint;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.view.Surface;
import com.p381uc.crashsdk.export.LogType;
import com.shuyu.gsyvideoplayer.p359m.AbstractC6215f;
import com.shuyu.gsyvideoplayer.p362p.p363b.C6229a;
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
public class C6233b extends AbstractC6230a {

    /* renamed from: n */
    private final float[] f23183n;

    /* renamed from: p */
    private int f23185p;

    /* renamed from: r */
    private int f23187r;

    /* renamed from: s */
    private int f23188s;

    /* renamed from: t */
    private int f23189t;

    /* renamed from: u */
    private int f23190u;

    /* renamed from: x */
    private FloatBuffer f23193x;

    /* renamed from: y */
    private SurfaceTexture f23194y;

    /* renamed from: z */
    private AbstractC6215f f23195z;

    /* renamed from: o */
    private final String f23184o = "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";

    /* renamed from: q */
    private int[] f23186q = new int[2];

    /* renamed from: v */
    private boolean f23191v = false;

    /* renamed from: w */
    private boolean f23192w = false;

    /* renamed from: A */
    private GSYVideoGLView.AbstractC6238c f23182A = new C6229a();

    public C6233b() {
        float[] fArr = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
        this.f23183n = fArr;
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f23193x = asFloatBuffer;
        asFloatBuffer.put(fArr).position(0);
        Matrix.setIdentityM(this.f23168e, 0);
        Matrix.setIdentityM(this.f23167d, 0);
    }

    @Override // com.shuyu.gsyvideoplayer.p362p.p364c.AbstractC6230a
    /* renamed from: d */
    public GSYVideoGLView.AbstractC6238c mo22653d() {
        return this.f23182A;
    }

    @Override // com.shuyu.gsyvideoplayer.p362p.p364c.AbstractC6230a
    /* renamed from: m */
    public void mo22662m(GSYVideoGLView.AbstractC6238c abstractC6238c) {
        if (abstractC6238c != null) {
            this.f23182A = abstractC6238c;
        }
        this.f23173j = true;
        this.f23174k = true;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        synchronized (this) {
            if (this.f23191v) {
                this.f23194y.updateTexImage();
                this.f23194y.getTransformMatrix(this.f23168e);
                this.f23191v = false;
            }
        }
        mo22678w();
        mo22675t();
        mo22679x();
        mo22680y(gl10);
        GLES20.glFinish();
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public synchronized void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f23191v = true;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        int mo22652c = mo22652c(mo22677v(), mo22676u());
        this.f23185p = mo22652c;
        if (mo22652c == 0) {
            return;
        }
        this.f23189t = GLES20.glGetAttribLocation(mo22652c, "aPosition");
        mo22650a("glGetAttribLocation aPosition");
        if (this.f23189t == -1) {
            throw new RuntimeException("Could not get attrib location for aPosition");
        }
        this.f23190u = GLES20.glGetAttribLocation(this.f23185p, "aTextureCoord");
        mo22650a("glGetAttribLocation aTextureCoord");
        if (this.f23190u == -1) {
            throw new RuntimeException("Could not get attrib location for aTextureCoord");
        }
        this.f23187r = GLES20.glGetUniformLocation(this.f23185p, "uMVPMatrix");
        mo22650a("glGetUniformLocation uMVPMatrix");
        if (this.f23187r == -1) {
            throw new RuntimeException("Could not get attrib location for uMVPMatrix");
        }
        this.f23188s = GLES20.glGetUniformLocation(this.f23185p, "uSTMatrix");
        mo22650a("glGetUniformLocation uSTMatrix");
        if (this.f23188s == -1) {
            throw new RuntimeException("Could not get attrib location for uSTMatrix");
        }
        GLES20.glGenTextures(2, this.f23186q, 0);
        GLES20.glBindTexture(36197, this.f23186q[0]);
        mo22650a("glBindTexture mTextureID");
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f23186q[0]);
        this.f23194y = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
        mo22657h(new Surface(this.f23194y));
    }

    @Override // com.shuyu.gsyvideoplayer.p362p.p364c.AbstractC6230a
    /* renamed from: p */
    public void mo22665p(AbstractC6215f abstractC6215f, boolean z) {
        this.f23195z = abstractC6215f;
        this.f23164a = z;
    }

    @Override // com.shuyu.gsyvideoplayer.p362p.p364c.AbstractC6230a
    /* renamed from: s */
    public void mo22668s() {
        this.f23192w = true;
    }

    /* renamed from: t */
    protected void mo22675t() {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.f23186q[0]);
    }

    /* renamed from: u */
    protected String mo22676u() {
        return this.f23182A.mo22649a(this.f23166c);
    }

    /* renamed from: v */
    protected String mo22677v() {
        return "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
    }

    /* renamed from: w */
    protected void mo22678w() {
        if (this.f23173j) {
            this.f23185p = mo22652c(mo22677v(), mo22676u());
            this.f23173j = false;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(LogType.UNEXP_RESTART);
        GLES20.glUseProgram(this.f23185p);
        mo22650a("glUseProgram");
    }

    /* renamed from: x */
    protected void mo22679x() {
        this.f23193x.position(0);
        GLES20.glVertexAttribPointer(this.f23189t, 3, 5126, false, 20, (Buffer) this.f23193x);
        mo22650a("glVertexAttribPointer maPosition");
        GLES20.glEnableVertexAttribArray(this.f23189t);
        mo22650a("glEnableVertexAttribArray maPositionHandle");
        this.f23193x.position(3);
        GLES20.glVertexAttribPointer(this.f23190u, 3, 5126, false, 20, (Buffer) this.f23193x);
        mo22650a("glVertexAttribPointer maTextureHandle");
        GLES20.glEnableVertexAttribArray(this.f23190u);
        mo22650a("glEnableVertexAttribArray maTextureHandle");
        GLES20.glUniformMatrix4fv(this.f23187r, 1, false, this.f23167d, 0);
        GLES20.glUniformMatrix4fv(this.f23188s, 1, false, this.f23168e, 0);
        GLES20.glDrawArrays(5, 0, 4);
        mo22650a("glDrawArrays");
    }

    /* renamed from: y */
    protected void mo22680y(GL10 gl10) {
        if (this.f23192w) {
            this.f23192w = false;
            if (this.f23195z == null) {
                return;
            }
            this.f23195z.mo22586a(mo22651b(0, 0, this.f23166c.getWidth(), this.f23166c.getHeight(), gl10));
        }
    }
}
