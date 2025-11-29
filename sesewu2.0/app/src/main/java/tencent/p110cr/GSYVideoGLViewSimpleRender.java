package tencent.p110cr;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLException;
import android.opengl.Matrix;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.Objects;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import tencent.p078br.NoEffect;
import tencent.p763xq.GSYVideoShotListener;

@SuppressLint({"ViewConstructor"})
/* renamed from: tencent.cr.c */
/* loaded from: classes.dex */
public class GSYVideoGLViewSimpleRender extends AbstractC1438b {

    /* renamed from: l */
    public final float[] f7060l;

    /* renamed from: m */
    public int f7061m;

    /* renamed from: o */
    public int f7063o;

    /* renamed from: p */
    public int f7064p;

    /* renamed from: q */
    public int f7065q;

    /* renamed from: r */
    public int f7066r;

    /* renamed from: u */
    public FloatBuffer f7069u;

    /* renamed from: v */
    public SurfaceTexture f7070v;

    /* renamed from: w */
    public GSYVideoShotListener f7071w;

    /* renamed from: n */
    public int[] f7062n = new int[2];

    /* renamed from: s */
    public boolean f7067s = false;

    /* renamed from: t */
    public boolean f7068t = false;

    /* renamed from: x */
    public GSYVideoGLView.AbstractC0564c f7072x = new NoEffect();

    public GSYVideoGLViewSimpleRender() {
        float[] fArr = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
        this.f7060l = fArr;
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f7069u = asFloatBuffer;
        asFloatBuffer.put(fArr).position(0);
        Matrix.setIdentityM(this.f7051e, 0);
        Matrix.setIdentityM(this.f7050d, 0);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        Bitmap bitmap;
        synchronized (this) {
            if (this.f7067s) {
                this.f7070v.updateTexImage();
                this.f7070v.getTransformMatrix(this.f7051e);
                this.f7067s = false;
            }
        }
        if (this.f7054h) {
            Objects.requireNonNull(this.f7072x);
            this.f7061m = m9324b("uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n", "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n");
            this.f7054h = false;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16640);
        GLES20.glUseProgram(this.f7061m);
        m9325a("glUseProgram");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.f7062n[0]);
        this.f7069u.position(0);
        GLES20.glVertexAttribPointer(this.f7065q, 3, 5126, false, 20, (Buffer) this.f7069u);
        m9325a("glVertexAttribPointer maPosition");
        GLES20.glEnableVertexAttribArray(this.f7065q);
        m9325a("glEnableVertexAttribArray maPositionHandle");
        this.f7069u.position(3);
        GLES20.glVertexAttribPointer(this.f7066r, 3, 5126, false, 20, (Buffer) this.f7069u);
        m9325a("glVertexAttribPointer maTextureHandle");
        GLES20.glEnableVertexAttribArray(this.f7066r);
        m9325a("glEnableVertexAttribArray maTextureHandle");
        GLES20.glUniformMatrix4fv(this.f7063o, 1, false, this.f7050d, 0);
        GLES20.glUniformMatrix4fv(this.f7064p, 1, false, this.f7051e, 0);
        GLES20.glDrawArrays(5, 0, 4);
        m9325a("glDrawArrays");
        if (this.f7068t) {
            this.f7068t = false;
            if (this.f7071w != null) {
                int width = this.f7049c.getWidth();
                int height = this.f7049c.getHeight();
                int i = width * height;
                int[] iArr = new int[i];
                int[] iArr2 = new int[i];
                IntBuffer wrap = IntBuffer.wrap(iArr);
                wrap.position(0);
                try {
                    gl10.glReadPixels(0, 0, width, height, 6408, 5121, wrap);
                    for (int i2 = 0; i2 < height; i2++) {
                        int i3 = i2 * width;
                        int i4 = ((height - i2) - 1) * width;
                        for (int i5 = 0; i5 < width; i5++) {
                            int i6 = iArr[i3 + i5];
                            iArr2[i4 + i5] = (i6 & (-16711936)) | ((i6 << 16) & 16711680) | ((i6 >> 16) & NeuQuant.maxnetpos);
                        }
                    }
                    if (this.f7047a) {
                        bitmap = Bitmap.createBitmap(iArr2, width, height, Bitmap.Config.ARGB_8888);
                    } else {
                        bitmap = Bitmap.createBitmap(iArr2, width, height, Bitmap.Config.RGB_565);
                    }
                } catch (GLException unused) {
                    bitmap = null;
                }
                ((GSYVideoGLView.C0562a) this.f7071w).m11312a(bitmap);
            }
        }
        GLES20.glFinish();
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public synchronized void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f7067s = true;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        Objects.requireNonNull(this.f7072x);
        int b = m9324b("uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n", "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n");
        this.f7061m = b;
        if (b != 0) {
            this.f7065q = GLES20.glGetAttribLocation(b, "aPosition");
            m9325a("glGetAttribLocation aPosition");
            if (this.f7065q != -1) {
                this.f7066r = GLES20.glGetAttribLocation(this.f7061m, "aTextureCoord");
                m9325a("glGetAttribLocation aTextureCoord");
                if (this.f7066r != -1) {
                    this.f7063o = GLES20.glGetUniformLocation(this.f7061m, "uMVPMatrix");
                    m9325a("glGetUniformLocation uMVPMatrix");
                    if (this.f7063o != -1) {
                        this.f7064p = GLES20.glGetUniformLocation(this.f7061m, "uSTMatrix");
                        m9325a("glGetUniformLocation uSTMatrix");
                        if (this.f7064p != -1) {
                            GLES20.glGenTextures(2, this.f7062n, 0);
                            GLES20.glBindTexture(36197, this.f7062n[0]);
                            m9325a("glBindTexture mTextureID");
                            GLES20.glTexParameteri(3553, 10241, 9729);
                            GLES20.glTexParameteri(3553, 10240, 9729);
                            GLES20.glTexParameteri(3553, 10242, 33071);
                            GLES20.glTexParameteri(3553, 10243, 33071);
                            SurfaceTexture surfaceTexture = new SurfaceTexture(this.f7062n[0]);
                            this.f7070v = surfaceTexture;
                            surfaceTexture.setOnFrameAvailableListener(this);
                            this.f7057k.post(new GSYVideoGLViewBaseRender(this, new Surface(this.f7070v)));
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
}
