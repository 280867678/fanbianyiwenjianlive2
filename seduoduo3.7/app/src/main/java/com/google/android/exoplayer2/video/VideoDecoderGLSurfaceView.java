package com.google.android.exoplayer2.video;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.GlUtil;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public final class VideoDecoderGLSurfaceView extends GLSurfaceView implements VideoDecoderOutputBufferRenderer {

    /* renamed from: a */
    public final Renderer f19712a;

    public VideoDecoderGLSurfaceView(Context context) {
        this(context, null);
    }

    @Deprecated
    public VideoDecoderOutputBufferRenderer getVideoDecoderOutputBufferRenderer() {
        return this;
    }

    @Override // com.google.android.exoplayer2.video.VideoDecoderOutputBufferRenderer
    public void setOutputBuffer(VideoDecoderOutputBuffer videoDecoderOutputBuffer) {
        this.f19712a.m25123a(videoDecoderOutputBuffer);
    }

    public VideoDecoderGLSurfaceView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19712a = new Renderer(this);
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(this.f19712a);
        setRenderMode(0);
    }

    /* loaded from: classes.dex */
    private static final class Renderer implements GLSurfaceView.Renderer {

        /* renamed from: a */
        public static final float[] f19713a = {1.164f, 1.164f, 1.164f, 0.0f, -0.392f, 2.017f, 1.596f, -0.813f, 0.0f};

        /* renamed from: b */
        public static final float[] f19714b = {1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};

        /* renamed from: c */
        public static final float[] f19715c = {1.168f, 1.168f, 1.168f, 0.0f, -0.188f, 2.148f, 1.683f, -0.652f, 0.0f};

        /* renamed from: d */
        public static final String[] f19716d = {"y_tex", "u_tex", "v_tex"};

        /* renamed from: e */
        public static final FloatBuffer f19717e = GlUtil.m25624a(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});

        /* renamed from: f */
        public final GLSurfaceView f19718f;

        /* renamed from: g */
        public final int[] f19719g = new int[3];

        /* renamed from: h */
        public final int[] f19720h = new int[3];

        /* renamed from: i */
        public final int[] f19721i = new int[3];

        /* renamed from: j */
        public final int[] f19722j = new int[3];

        /* renamed from: k */
        public final AtomicReference<VideoDecoderOutputBuffer> f19723k = new AtomicReference<>();

        /* renamed from: l */
        public final FloatBuffer[] f19724l = new FloatBuffer[3];

        /* renamed from: m */
        public int f19725m;

        /* renamed from: n */
        public int f19726n;

        /* renamed from: o */
        public VideoDecoderOutputBuffer f19727o;

        public Renderer(GLSurfaceView gLSurfaceView) {
            this.f19718f = gLSurfaceView;
            for (int i = 0; i < 3; i++) {
                int[] iArr = this.f19721i;
                this.f19722j[i] = -1;
                iArr[i] = -1;
            }
        }

        /* renamed from: a */
        public void m25123a(VideoDecoderOutputBuffer videoDecoderOutputBuffer) {
            VideoDecoderOutputBuffer andSet = this.f19723k.getAndSet(videoDecoderOutputBuffer);
            if (andSet != null) {
                andSet.mo25122h();
            }
            this.f19718f.requestRender();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            VideoDecoderOutputBuffer andSet = this.f19723k.getAndSet(null);
            if (!(andSet == null && this.f19727o == null)) {
                if (andSet != null) {
                    VideoDecoderOutputBuffer videoDecoderOutputBuffer = this.f19727o;
                    if (videoDecoderOutputBuffer != null) {
                        videoDecoderOutputBuffer.mo25122h();
                    }
                    this.f19727o = andSet;
                }
                VideoDecoderOutputBuffer videoDecoderOutputBuffer2 = this.f19727o;
                Assertions.m25717a(videoDecoderOutputBuffer2);
                VideoDecoderOutputBuffer videoDecoderOutputBuffer3 = videoDecoderOutputBuffer2;
                float[] fArr = f19714b;
                int i = videoDecoderOutputBuffer3.f19734i;
                if (i == 1) {
                    fArr = f19713a;
                } else if (i == 3) {
                    fArr = f19715c;
                }
                GLES20.glUniformMatrix3fv(this.f19726n, 1, false, fArr, 0);
                int[] iArr = videoDecoderOutputBuffer3.f19733h;
                Assertions.m25717a(iArr);
                int[] iArr2 = iArr;
                ByteBuffer[] byteBufferArr = videoDecoderOutputBuffer3.f19732g;
                Assertions.m25717a(byteBufferArr);
                ByteBuffer[] byteBufferArr2 = byteBufferArr;
                int i2 = 0;
                while (i2 < 3) {
                    int i3 = i2 == 0 ? videoDecoderOutputBuffer3.f19731f : (videoDecoderOutputBuffer3.f19731f + 1) / 2;
                    GLES20.glActiveTexture(33984 + i2);
                    GLES20.glBindTexture(3553, this.f19719g[i2]);
                    GLES20.glPixelStorei(3317, 1);
                    GLES20.glTexImage2D(3553, 0, 6409, iArr2[i2], i3, 0, 6409, 5121, byteBufferArr2[i2]);
                    i2++;
                }
                int i4 = (r3[0] + 1) / 2;
                int[] iArr3 = {videoDecoderOutputBuffer3.f19730e, i4, i4};
                for (int i5 = 0; i5 < 3; i5++) {
                    if (this.f19721i[i5] != iArr3[i5] || this.f19722j[i5] != iArr2[i5]) {
                        Assertions.m25710b(iArr2[i5] != 0);
                        float f = iArr3[i5] / iArr2[i5];
                        this.f19724l[i5] = GlUtil.m25624a(new float[]{0.0f, 0.0f, 0.0f, 1.0f, f, 0.0f, f, 1.0f});
                        GLES20.glVertexAttribPointer(this.f19720h[i5], 2, 5126, false, 0, (Buffer) this.f19724l[i5]);
                        this.f19721i[i5] = iArr3[i5];
                        this.f19722j[i5] = iArr2[i5];
                    }
                }
                GLES20.glClear(SKWinNTUtils.MEM_DECOMMIT);
                GLES20.glDrawArrays(5, 0, 4);
                GlUtil.m25630a();
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i, int i2) {
            GLES20.glViewport(0, 0, i, i2);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            this.f19725m = GlUtil.m25625a("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
            GLES20.glUseProgram(this.f19725m);
            int glGetAttribLocation = GLES20.glGetAttribLocation(this.f19725m, "in_pos");
            GLES20.glEnableVertexAttribArray(glGetAttribLocation);
            GLES20.glVertexAttribPointer(glGetAttribLocation, 2, 5126, false, 0, (Buffer) f19717e);
            this.f19720h[0] = GLES20.glGetAttribLocation(this.f19725m, "in_tc_y");
            GLES20.glEnableVertexAttribArray(this.f19720h[0]);
            this.f19720h[1] = GLES20.glGetAttribLocation(this.f19725m, "in_tc_u");
            GLES20.glEnableVertexAttribArray(this.f19720h[1]);
            this.f19720h[2] = GLES20.glGetAttribLocation(this.f19725m, "in_tc_v");
            GLES20.glEnableVertexAttribArray(this.f19720h[2]);
            GlUtil.m25630a();
            this.f19726n = GLES20.glGetUniformLocation(this.f19725m, "mColorConversion");
            GlUtil.m25630a();
            m25124a();
            GlUtil.m25630a();
        }

        /* renamed from: a */
        public final void m25124a() {
            GLES20.glGenTextures(3, this.f19719g, 0);
            for (int i = 0; i < 3; i++) {
                GLES20.glUniform1i(GLES20.glGetUniformLocation(this.f19725m, f19716d[i]), i);
                GLES20.glActiveTexture(33984 + i);
                GLES20.glBindTexture(3553, this.f19719g[i]);
                GLES20.glTexParameterf(3553, 10241, 9729.0f);
                GLES20.glTexParameterf(3553, 10240, 9729.0f);
                GLES20.glTexParameterf(3553, 10242, 33071.0f);
                GLES20.glTexParameterf(3553, 10243, 33071.0f);
            }
            GlUtil.m25630a();
        }
    }
}
