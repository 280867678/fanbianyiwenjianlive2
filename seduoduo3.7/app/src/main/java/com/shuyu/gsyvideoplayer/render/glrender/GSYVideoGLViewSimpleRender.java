package com.shuyu.gsyvideoplayer.render.glrender;

import android.annotation.SuppressLint;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.listener.GSYVideoShotListener;
import com.shuyu.gsyvideoplayer.render.effect.NoEffect;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

@SuppressLint({"ViewConstructor"})
/* loaded from: classes2.dex */
public class GSYVideoGLViewSimpleRender extends GSYVideoGLViewBaseRender {

    /* renamed from: p */
    public int f33029p;

    /* renamed from: r */
    public int f33031r;

    /* renamed from: s */
    public int f33032s;

    /* renamed from: t */
    public int f33033t;

    /* renamed from: u */
    public int f33034u;

    /* renamed from: y */
    public SurfaceTexture f33038y;

    /* renamed from: z */
    public GSYVideoShotListener f33039z;

    /* renamed from: n */
    public final float[] f33027n = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: o */
    public final String f33028o = "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";

    /* renamed from: q */
    public int[] f33030q = new int[2];

    /* renamed from: v */
    public boolean f33035v = false;

    /* renamed from: w */
    public boolean f33036w = false;

    /* renamed from: A */
    public GSYVideoGLView.ShaderInterface f33026A = new NoEffect();

    /* renamed from: x */
    public FloatBuffer f33037x = ByteBuffer.allocateDirect(this.f33027n.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();

    public GSYVideoGLViewSimpleRender() {
        this.f33037x.put(this.f33027n).position(0);
        Matrix.setIdentityM(this.f33014e, 0);
        Matrix.setIdentityM(this.f33013d, 0);
    }

    @Override // com.shuyu.gsyvideoplayer.render.glrender.GSYVideoGLViewBaseRender
    /* renamed from: a */
    public void mo8361a(GSYVideoGLView.ShaderInterface shaderInterface) {
        if (shaderInterface != null) {
            this.f33026A = shaderInterface;
        }
        this.f33019j = true;
        this.f33020k = true;
    }

    @Override // com.shuyu.gsyvideoplayer.render.glrender.GSYVideoGLViewBaseRender
    /* renamed from: d */
    public void mo8359d() {
        this.f33036w = true;
    }

    /* renamed from: e */
    public void m8358e() {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.f33030q[0]);
    }

    /* renamed from: f */
    public String m8357f() {
        return this.f33026A.mo8341a(this.f33012c);
    }

    /* renamed from: g */
    public String m8356g() {
        return "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
    }

    /* renamed from: h */
    public void m8355h() {
        if (this.f33019j) {
            this.f33029p = m8370a(m8356g(), m8357f());
            this.f33019j = false;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16640);
        GLES20.glUseProgram(this.f33029p);
        m8371a("glUseProgram");
    }

    /* renamed from: i */
    public void m8354i() {
        this.f33037x.position(0);
        GLES20.glVertexAttribPointer(this.f33033t, 3, 5126, false, 20, (Buffer) this.f33037x);
        m8371a("glVertexAttribPointer maPosition");
        GLES20.glEnableVertexAttribArray(this.f33033t);
        m8371a("glEnableVertexAttribArray maPositionHandle");
        this.f33037x.position(3);
        GLES20.glVertexAttribPointer(this.f33034u, 3, 5126, false, 20, (Buffer) this.f33037x);
        m8371a("glVertexAttribPointer maTextureHandle");
        GLES20.glEnableVertexAttribArray(this.f33034u);
        m8371a("glEnableVertexAttribArray maTextureHandle");
        GLES20.glUniformMatrix4fv(this.f33031r, 1, false, this.f33013d, 0);
        GLES20.glUniformMatrix4fv(this.f33032s, 1, false, this.f33014e, 0);
        GLES20.glDrawArrays(5, 0, 4);
        m8371a("glDrawArrays");
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        synchronized (this) {
            if (this.f33035v) {
                this.f33038y.updateTexImage();
                this.f33038y.getTransformMatrix(this.f33014e);
                this.f33035v = false;
            }
        }
        m8355h();
        m8358e();
        m8354i();
        m8360a(gl10);
        GLES20.glFinish();
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public synchronized void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f33035v = true;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        this.f33029p = m8370a(m8356g(), m8357f());
        int i = this.f33029p;
        if (i != 0) {
            this.f33033t = GLES20.glGetAttribLocation(i, "aPosition");
            m8371a("glGetAttribLocation aPosition");
            if (this.f33033t != -1) {
                this.f33034u = GLES20.glGetAttribLocation(this.f33029p, "aTextureCoord");
                m8371a("glGetAttribLocation aTextureCoord");
                if (this.f33034u != -1) {
                    this.f33031r = GLES20.glGetUniformLocation(this.f33029p, "uMVPMatrix");
                    m8371a("glGetUniformLocation uMVPMatrix");
                    if (this.f33031r != -1) {
                        this.f33032s = GLES20.glGetUniformLocation(this.f33029p, "uSTMatrix");
                        m8371a("glGetUniformLocation uSTMatrix");
                        if (this.f33032s != -1) {
                            GLES20.glGenTextures(2, this.f33030q, 0);
                            GLES20.glBindTexture(36197, this.f33030q[0]);
                            m8371a("glBindTexture mTextureID");
                            GLES20.glTexParameteri(3553, 10241, 9729);
                            GLES20.glTexParameteri(3553, 10240, 9729);
                            GLES20.glTexParameteri(3553, 10242, 33071);
                            GLES20.glTexParameteri(3553, 10243, 33071);
                            this.f33038y = new SurfaceTexture(this.f33030q[0]);
                            this.f33038y.setOnFrameAvailableListener(this);
                            m8374a(new Surface(this.f33038y));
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

    @Override // com.shuyu.gsyvideoplayer.render.glrender.GSYVideoGLViewBaseRender
    /* renamed from: a */
    public GSYVideoGLView.ShaderInterface mo8363a() {
        return this.f33026A;
    }

    /* renamed from: a */
    public void m8360a(GL10 gl10) {
        if (this.f33036w) {
            this.f33036w = false;
            if (this.f33039z != null) {
                this.f33039z.mo8342a(m8377a(0, 0, this.f33012c.getWidth(), this.f33012c.getHeight(), gl10));
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.glrender.GSYVideoGLViewBaseRender
    /* renamed from: a */
    public void mo8362a(GSYVideoShotListener gSYVideoShotListener, boolean z) {
        this.f33039z = gSYVideoShotListener;
        this.f33010a = z;
    }
}
