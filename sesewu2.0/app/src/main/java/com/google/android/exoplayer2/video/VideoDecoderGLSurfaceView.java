package com.google.android.exoplayer2.video;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import tencent.p681v6.C5817h0;
import tencent.p805z6.VideoDecoderOutputBuffer;
import tencent.p805z6.VideoDecoderOutputBufferRenderer;

/* loaded from: classes.dex */
public final class VideoDecoderGLSurfaceView extends GLSurfaceView implements VideoDecoderOutputBufferRenderer {

    /* renamed from: a */
    public final C0331a f1875a;

    /* renamed from: com.google.android.exoplayer2.video.VideoDecoderGLSurfaceView$a */
    /* loaded from: classes.dex */
    public static final class C0331a implements GLSurfaceView.Renderer {

        /* renamed from: k */
        public static final float[] f1876k = {1.164f, 1.164f, 1.164f, 0.0f, -0.392f, 2.017f, 1.596f, -0.813f, 0.0f};

        /* renamed from: l */
        public static final float[] f1877l = {1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};

        /* renamed from: m */
        public static final float[] f1878m = {1.168f, 1.168f, 1.168f, 0.0f, -0.188f, 2.148f, 1.683f, -0.652f, 0.0f};

        /* renamed from: n */
        public static final String[] f1879n = {"y_tex", "u_tex", "v_tex"};

        /* renamed from: o */
        public static final FloatBuffer f1880o = C5817h0.m2412y(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});

        /* renamed from: a */
        public final GLSurfaceView f1881a;

        /* renamed from: b */
        public final int[] f1882b = new int[3];

        /* renamed from: c */
        public final int[] f1883c = new int[3];

        /* renamed from: d */
        public final int[] f1884d = new int[3];

        /* renamed from: e */
        public final int[] f1885e = new int[3];

        /* renamed from: f */
        public final AtomicReference<VideoDecoderOutputBuffer> f1886f = new AtomicReference<>();

        /* renamed from: g */
        public final FloatBuffer[] f1887g = new FloatBuffer[3];

        /* renamed from: h */
        public int f1888h;

        /* renamed from: i */
        public int f1889i;

        /* renamed from: j */
        public VideoDecoderOutputBuffer f1890j;

        public C0331a(GLSurfaceView gLSurfaceView) {
            this.f1881a = gLSurfaceView;
            for (int i = 0; i < 3; i++) {
                int[] iArr = this.f1884d;
                this.f1885e[i] = -1;
                iArr[i] = -1;
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            VideoDecoderOutputBuffer andSet = this.f1886f.getAndSet(null);
            if (andSet != null || this.f1890j != null) {
                if (andSet != null) {
                    VideoDecoderOutputBuffer tVar = this.f1890j;
                    if (tVar != null) {
                        Objects.requireNonNull(tVar);
                        throw null;
                    }
                    this.f1890j = andSet;
                }
                Objects.requireNonNull(this.f1890j);
                GLES20.glUniformMatrix3fv(this.f1889i, 1, false, f1877l, 0);
                throw null;
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i, int i2) {
            GLES20.glViewport(0, 0, i, i2);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            int x = C5817h0.m2414x("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
            this.f1888h = x;
            GLES20.glUseProgram(x);
            int glGetAttribLocation = GLES20.glGetAttribLocation(this.f1888h, "in_pos");
            GLES20.glEnableVertexAttribArray(glGetAttribLocation);
            GLES20.glVertexAttribPointer(glGetAttribLocation, 2, 5126, false, 0, (Buffer) f1880o);
            this.f1883c[0] = GLES20.glGetAttribLocation(this.f1888h, "in_tc_y");
            GLES20.glEnableVertexAttribArray(this.f1883c[0]);
            this.f1883c[1] = GLES20.glGetAttribLocation(this.f1888h, "in_tc_u");
            GLES20.glEnableVertexAttribArray(this.f1883c[1]);
            this.f1883c[2] = GLES20.glGetAttribLocation(this.f1888h, "in_tc_v");
            GLES20.glEnableVertexAttribArray(this.f1883c[2]);
            C5817h0.m2448j();
            this.f1889i = GLES20.glGetUniformLocation(this.f1888h, "mColorConversion");
            C5817h0.m2448j();
            GLES20.glGenTextures(3, this.f1882b, 0);
            for (int i = 0; i < 3; i++) {
                GLES20.glUniform1i(GLES20.glGetUniformLocation(this.f1888h, f1879n[i]), i);
                GLES20.glActiveTexture(33984 + i);
                GLES20.glBindTexture(3553, this.f1882b[i]);
                GLES20.glTexParameterf(3553, 10241, 9729.0f);
                GLES20.glTexParameterf(3553, 10240, 9729.0f);
                GLES20.glTexParameterf(3553, 10242, 33071.0f);
                GLES20.glTexParameterf(3553, 10243, 33071.0f);
            }
            C5817h0.m2448j();
            C5817h0.m2448j();
        }
    }

    public VideoDecoderGLSurfaceView(Context context) {
        this(context, null);
    }

    @Deprecated
    public VideoDecoderOutputBufferRenderer getVideoDecoderOutputBufferRenderer() {
        return this;
    }

    public void setOutputBuffer(VideoDecoderOutputBuffer tVar) {
        C0331a aVar = this.f1875a;
        if (aVar.f1886f.getAndSet(tVar) == null) {
            aVar.f1881a.requestRender();
            return;
        }
        throw null;
    }

    public VideoDecoderGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C0331a aVar = new C0331a(this);
        this.f1875a = aVar;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setRenderMode(0);
    }
}
