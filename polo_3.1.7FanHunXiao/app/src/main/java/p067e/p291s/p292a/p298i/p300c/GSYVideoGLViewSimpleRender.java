package p067e.p291s.p292a.p298i.p300c;

import android.annotation.SuppressLint;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import p067e.p291s.p292a.p295f.GSYVideoShotListener;
import p067e.p291s.p292a.p298i.p299b.NoEffect;

@SuppressLint({"ViewConstructor"})
/* renamed from: e.s.a.i.c.b */
/* loaded from: classes2.dex */
public class GSYVideoGLViewSimpleRender extends GSYVideoGLViewBaseRender {

    /* renamed from: n */
    public int f17494n;

    /* renamed from: p */
    public int f17496p;

    /* renamed from: q */
    public int f17497q;

    /* renamed from: r */
    public int f17498r;

    /* renamed from: s */
    public int f17499s;

    /* renamed from: w */
    public SurfaceTexture f17503w;

    /* renamed from: x */
    public GSYVideoShotListener f17504x;

    /* renamed from: m */
    public final float[] f17493m = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: o */
    public int[] f17495o = new int[2];

    /* renamed from: t */
    public boolean f17500t = false;

    /* renamed from: u */
    public boolean f17501u = false;

    /* renamed from: y */
    public GSYVideoGLView.AbstractC1838c f17505y = new NoEffect();

    /* renamed from: v */
    public FloatBuffer f17502v = ByteBuffer.allocateDirect(this.f17493m.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();

    public GSYVideoGLViewSimpleRender() {
        this.f17502v.put(this.f17493m).position(0);
        Matrix.setIdentityM(this.f17481f, 0);
        Matrix.setIdentityM(this.f17480e, 0);
    }

    @Override // p067e.p291s.p292a.p298i.p300c.GSYVideoGLViewBaseRender
    /* renamed from: a */
    public void mo4596a(GSYVideoGLView.AbstractC1838c cVar) {
        if (cVar != null) {
            this.f17505y = cVar;
        }
        this.f17484i = true;
        this.f17485j = true;
    }

    @Override // p067e.p291s.p292a.p298i.p300c.GSYVideoGLViewBaseRender
    /* renamed from: d */
    public void mo4593d() {
        this.f17501u = true;
    }

    /* renamed from: e */
    public void m4592e() {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.f17495o[0]);
    }

    /* renamed from: f */
    public String m4591f() {
        return this.f17505y.mo4613a(this.f17479d);
    }

    /* renamed from: g */
    public String m4590g() {
        return "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
    }

    /* renamed from: h */
    public void m4589h() {
        if (this.f17484i) {
            this.f17494n = m4604a(m4590g(), m4591f());
            this.f17484i = false;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16640);
        GLES20.glUseProgram(this.f17494n);
        m4605a("glUseProgram");
    }

    /* renamed from: i */
    public void m4588i() {
        this.f17502v.position(0);
        GLES20.glVertexAttribPointer(this.f17498r, 3, 5126, false, 20, (Buffer) this.f17502v);
        m4605a("glVertexAttribPointer maPosition");
        GLES20.glEnableVertexAttribArray(this.f17498r);
        m4605a("glEnableVertexAttribArray maPositionHandle");
        this.f17502v.position(3);
        GLES20.glVertexAttribPointer(this.f17499s, 3, 5126, false, 20, (Buffer) this.f17502v);
        m4605a("glVertexAttribPointer maTextureHandle");
        GLES20.glEnableVertexAttribArray(this.f17499s);
        m4605a("glEnableVertexAttribArray maTextureHandle");
        GLES20.glUniformMatrix4fv(this.f17496p, 1, false, this.f17480e, 0);
        GLES20.glUniformMatrix4fv(this.f17497q, 1, false, this.f17481f, 0);
        GLES20.glDrawArrays(5, 0, 4);
        m4605a("glDrawArrays");
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        synchronized (this) {
            if (this.f17500t) {
                this.f17503w.updateTexImage();
                this.f17503w.getTransformMatrix(this.f17481f);
                this.f17500t = false;
            }
        }
        m4589h();
        m4592e();
        m4588i();
        m4594a(gl10);
        GLES20.glFinish();
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public synchronized void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f17500t = true;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        this.f17494n = m4604a(m4590g(), m4591f());
        int i = this.f17494n;
        if (i != 0) {
            this.f17498r = GLES20.glGetAttribLocation(i, "aPosition");
            m4605a("glGetAttribLocation aPosition");
            if (this.f17498r != -1) {
                this.f17499s = GLES20.glGetAttribLocation(this.f17494n, "aTextureCoord");
                m4605a("glGetAttribLocation aTextureCoord");
                if (this.f17499s != -1) {
                    this.f17496p = GLES20.glGetUniformLocation(this.f17494n, "uMVPMatrix");
                    m4605a("glGetUniformLocation uMVPMatrix");
                    if (this.f17496p != -1) {
                        this.f17497q = GLES20.glGetUniformLocation(this.f17494n, "uSTMatrix");
                        m4605a("glGetUniformLocation uSTMatrix");
                        if (this.f17497q != -1) {
                            GLES20.glGenTextures(2, this.f17495o, 0);
                            GLES20.glBindTexture(36197, this.f17495o[0]);
                            m4605a("glBindTexture mTextureID");
                            GLES20.glTexParameteri(3553, 10241, 9729);
                            GLES20.glTexParameteri(3553, 10240, 9729);
                            GLES20.glTexParameteri(3553, 10242, 33071);
                            GLES20.glTexParameteri(3553, 10243, 33071);
                            this.f17503w = new SurfaceTexture(this.f17495o[0]);
                            this.f17503w.setOnFrameAvailableListener(this);
                            m4608a(new Surface(this.f17503w));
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

    @Override // p067e.p291s.p292a.p298i.p300c.GSYVideoGLViewBaseRender
    /* renamed from: a */
    public GSYVideoGLView.AbstractC1838c mo4597a() {
        return this.f17505y;
    }

    /* renamed from: a */
    public void m4594a(GL10 gl10) {
        if (this.f17501u) {
            this.f17501u = false;
            if (this.f17504x != null) {
                this.f17504x.mo4672a(m4611a(0, 0, this.f17479d.getWidth(), this.f17479d.getHeight(), gl10));
            }
        }
    }

    @Override // p067e.p291s.p292a.p298i.p300c.GSYVideoGLViewBaseRender
    /* renamed from: a */
    public void mo4595a(GSYVideoShotListener eVar, boolean z) {
        this.f17504x = eVar;
        this.f17477b = z;
    }
}
