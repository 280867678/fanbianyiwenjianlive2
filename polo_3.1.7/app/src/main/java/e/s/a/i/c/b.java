package e.s.a.i.c;

import android.annotation.SuppressLint;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import e.s.a.f.e;
import e.s.a.i.b.a;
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
    public int n;
    public int p;
    public int q;
    public int r;
    public int s;
    public SurfaceTexture w;
    public e x;
    public final float[] m = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
    public int[] o = new int[2];
    public boolean t = false;
    public boolean u = false;
    public GSYVideoGLView.c y = new a();
    public FloatBuffer v = ByteBuffer.allocateDirect(this.m.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();

    public b() {
        this.v.put(this.m).position(0);
        Matrix.setIdentityM(this.f11711f, 0);
        Matrix.setIdentityM(this.f11710e, 0);
    }

    @Override // e.s.a.i.c.a
    public void a(GSYVideoGLView.c cVar) {
        if (cVar != null) {
            this.y = cVar;
        }
        this.f11714i = true;
        this.j = true;
    }

    @Override // e.s.a.i.c.a
    public void d() {
        this.u = true;
    }

    public void e() {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.o[0]);
    }

    public String f() {
        return this.y.a(this.f11709d);
    }

    public String g() {
        return "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
    }

    public void h() {
        if (this.f11714i) {
            this.n = a(g(), f());
            this.f11714i = false;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16640);
        GLES20.glUseProgram(this.n);
        a("glUseProgram");
    }

    public void i() {
        this.v.position(0);
        GLES20.glVertexAttribPointer(this.r, 3, 5126, false, 20, (Buffer) this.v);
        a("glVertexAttribPointer maPosition");
        GLES20.glEnableVertexAttribArray(this.r);
        a("glEnableVertexAttribArray maPositionHandle");
        this.v.position(3);
        GLES20.glVertexAttribPointer(this.s, 3, 5126, false, 20, (Buffer) this.v);
        a("glVertexAttribPointer maTextureHandle");
        GLES20.glEnableVertexAttribArray(this.s);
        a("glEnableVertexAttribArray maTextureHandle");
        GLES20.glUniformMatrix4fv(this.p, 1, false, this.f11710e, 0);
        GLES20.glUniformMatrix4fv(this.q, 1, false, this.f11711f, 0);
        GLES20.glDrawArrays(5, 0, 4);
        a("glDrawArrays");
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        synchronized (this) {
            if (this.t) {
                this.w.updateTexImage();
                this.w.getTransformMatrix(this.f11711f);
                this.t = false;
            }
        }
        h();
        e();
        i();
        a(gl10);
        GLES20.glFinish();
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public synchronized void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.t = true;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i2, int i3) {
        GLES20.glViewport(0, 0, i2, i3);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        this.n = a(g(), f());
        int i2 = this.n;
        if (i2 != 0) {
            this.r = GLES20.glGetAttribLocation(i2, "aPosition");
            a("glGetAttribLocation aPosition");
            if (this.r != -1) {
                this.s = GLES20.glGetAttribLocation(this.n, "aTextureCoord");
                a("glGetAttribLocation aTextureCoord");
                if (this.s != -1) {
                    this.p = GLES20.glGetUniformLocation(this.n, "uMVPMatrix");
                    a("glGetUniformLocation uMVPMatrix");
                    if (this.p != -1) {
                        this.q = GLES20.glGetUniformLocation(this.n, "uSTMatrix");
                        a("glGetUniformLocation uSTMatrix");
                        if (this.q != -1) {
                            GLES20.glGenTextures(2, this.o, 0);
                            GLES20.glBindTexture(36197, this.o[0]);
                            a("glBindTexture mTextureID");
                            GLES20.glTexParameteri(3553, 10241, 9729);
                            GLES20.glTexParameteri(3553, 10240, 9729);
                            GLES20.glTexParameteri(3553, 10242, 33071);
                            GLES20.glTexParameteri(3553, 10243, 33071);
                            this.w = new SurfaceTexture(this.o[0]);
                            this.w.setOnFrameAvailableListener(this);
                            a(new Surface(this.w));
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

    @Override // e.s.a.i.c.a
    public GSYVideoGLView.c a() {
        return this.y;
    }

    public void a(GL10 gl10) {
        if (this.u) {
            this.u = false;
            if (this.x != null) {
                this.x.a(a(0, 0, this.f11709d.getWidth(), this.f11709d.getHeight(), gl10));
            }
        }
    }

    @Override // e.s.a.i.c.a
    public void a(e eVar, boolean z) {
        this.x = eVar;
        this.f11707b = z;
    }
}
