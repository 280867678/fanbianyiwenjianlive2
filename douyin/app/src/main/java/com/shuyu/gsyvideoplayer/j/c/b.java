package com.shuyu.gsyvideoplayer.j.c;

import android.annotation.SuppressLint;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.view.Surface;
import androidx.work.d;
import com.shuyu.gsyvideoplayer.g.e;
import com.shuyu.gsyvideoplayer.j.b.q;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: GSYVideoGLViewSimpleRender.java */
@SuppressLint({"ViewConstructor"})
/* loaded from: classes2.dex */
public class b extends a {
    private static final int P0 = 4;
    private static final int Q0 = 20;
    private static final int R0 = 0;
    private static final int S0 = 3;
    protected static final int T0 = 36197;
    private int D0;
    private int F0;
    private int G0;
    private int H0;
    private int I0;
    private SurfaceTexture M0;
    private e N0;
    private final float[] B0 = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
    private final String C0 = "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
    private int[] E0 = new int[2];
    private boolean J0 = false;
    private boolean K0 = false;
    private GSYVideoGLView.c O0 = new q();
    private FloatBuffer L0 = ByteBuffer.allocateDirect(this.B0.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();

    public b() {
        this.L0.put(this.B0).position(0);
        Matrix.setIdentityM(this.s0, 0);
        Matrix.setIdentityM(this.r0, 0);
    }

    @Override // com.shuyu.gsyvideoplayer.j.c.a
    public void a(GSYVideoGLView.c cVar) {
        if (cVar != null) {
            this.O0 = cVar;
        }
        this.x0 = true;
        this.y0 = true;
    }

    @Override // com.shuyu.gsyvideoplayer.j.c.a
    public GSYVideoGLView.c e() {
        return this.O0;
    }

    @Override // com.shuyu.gsyvideoplayer.j.c.a
    public void h() {
    }

    @Override // com.shuyu.gsyvideoplayer.j.c.a
    public void i() {
        this.K0 = true;
    }

    protected void j() {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(T0, this.E0[0]);
    }

    protected String k() {
        return this.O0.a(this.q0);
    }

    public int l() {
        return this.H0;
    }

    public int m() {
        return this.I0;
    }

    public int n() {
        return this.F0;
    }

    public int o() {
        return this.G0;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        synchronized (this) {
            if (this.J0) {
                this.M0.updateTexImage();
                this.M0.getTransformMatrix(this.s0);
                this.J0 = false;
            }
        }
        t();
        j();
        u();
        a(gl10);
        GLES20.glFinish();
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public synchronized void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.J0 = true;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        this.D0 = a(s(), k());
        int i = this.D0;
        if (i != 0) {
            this.H0 = GLES20.glGetAttribLocation(i, "aPosition");
            a("glGetAttribLocation aPosition");
            if (this.H0 != -1) {
                this.I0 = GLES20.glGetAttribLocation(this.D0, "aTextureCoord");
                a("glGetAttribLocation aTextureCoord");
                if (this.I0 != -1) {
                    this.F0 = GLES20.glGetUniformLocation(this.D0, "uMVPMatrix");
                    a("glGetUniformLocation uMVPMatrix");
                    if (this.F0 != -1) {
                        this.G0 = GLES20.glGetUniformLocation(this.D0, "uSTMatrix");
                        a("glGetUniformLocation uSTMatrix");
                        if (this.G0 != -1) {
                            GLES20.glGenTextures(2, this.E0, 0);
                            GLES20.glBindTexture(T0, this.E0[0]);
                            a("glBindTexture mTextureID");
                            GLES20.glTexParameteri(3553, 10241, 9729);
                            GLES20.glTexParameteri(3553, d.f2185d, 9729);
                            GLES20.glTexParameteri(3553, 10242, 33071);
                            GLES20.glTexParameteri(3553, 10243, 33071);
                            this.M0 = new SurfaceTexture(this.E0[0]);
                            this.M0.setOnFrameAvailableListener(this);
                            a(new Surface(this.M0));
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

    public int p() {
        return this.D0;
    }

    public float[] q() {
        return this.s0;
    }

    public int[] r() {
        return this.E0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String s() {
        return "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
    }

    protected void t() {
        if (this.x0) {
            this.D0 = a(s(), k());
            this.x0 = false;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16640);
        GLES20.glUseProgram(this.D0);
        a("glUseProgram");
    }

    protected void u() {
        this.L0.position(0);
        GLES20.glVertexAttribPointer(this.H0, 3, 5126, false, 20, (Buffer) this.L0);
        a("glVertexAttribPointer maPosition");
        GLES20.glEnableVertexAttribArray(this.H0);
        a("glEnableVertexAttribArray maPositionHandle");
        this.L0.position(3);
        GLES20.glVertexAttribPointer(this.I0, 3, 5126, false, 20, (Buffer) this.L0);
        a("glVertexAttribPointer maTextureHandle");
        GLES20.glEnableVertexAttribArray(this.I0);
        a("glEnableVertexAttribArray maTextureHandle");
        GLES20.glUniformMatrix4fv(this.F0, 1, false, this.r0, 0);
        GLES20.glUniformMatrix4fv(this.G0, 1, false, this.s0, 0);
        GLES20.glDrawArrays(5, 0, 4);
        a("glDrawArrays");
    }

    protected void a(GL10 gl10) {
        if (this.K0) {
            this.K0 = false;
            if (this.N0 != null) {
                this.N0.a(a(0, 0, this.q0.getWidth(), this.q0.getHeight(), gl10));
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.j.c.a
    public void a(e eVar, boolean z) {
        this.N0 = eVar;
        this.o0 = z;
    }
}
