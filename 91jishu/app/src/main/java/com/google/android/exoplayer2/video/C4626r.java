package com.google.android.exoplayer2.video;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2477q;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.video.r */
/* loaded from: classes.dex */
public class C4626r implements GLSurfaceView.Renderer, AbstractC4628t {

    /* renamed from: a */
    private static final float[] f17781a = {1.164f, 1.164f, 1.164f, 0.0f, -0.392f, 2.017f, 1.596f, -0.813f, 0.0f};

    /* renamed from: b */
    private static final float[] f17782b = {1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};

    /* renamed from: c */
    private static final float[] f17783c = {1.168f, 1.168f, 1.168f, 0.0f, -0.188f, 2.148f, 1.683f, -0.652f, 0.0f};

    /* renamed from: d */
    private static final String[] f17784d = {"y_tex", "u_tex", "v_tex"};

    /* renamed from: e */
    private static final FloatBuffer f17785e = C2477q.m17346f(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});

    /* renamed from: f */
    private final GLSurfaceView f17786f;

    /* renamed from: j */
    private int f17790j;

    /* renamed from: l */
    private int f17792l;

    /* renamed from: o */
    private C4627s f17795o;

    /* renamed from: g */
    private final int[] f17787g = new int[3];

    /* renamed from: h */
    private final AtomicReference<C4627s> f17788h = new AtomicReference<>();

    /* renamed from: i */
    private FloatBuffer[] f17789i = new FloatBuffer[3];

    /* renamed from: k */
    private int[] f17791k = new int[3];

    /* renamed from: m */
    private int[] f17793m = new int[3];

    /* renamed from: n */
    private int[] f17794n = new int[3];

    public C4626r(GLSurfaceView gLSurfaceView) {
        this.f17786f = gLSurfaceView;
        for (int i = 0; i < 3; i++) {
            int[] iArr = this.f17793m;
            this.f17794n[i] = -1;
            iArr[i] = -1;
        }
    }

    /* renamed from: a */
    private void m10824a() {
        GLES20.glGenTextures(3, this.f17787g, 0);
        for (int i = 0; i < 3; i++) {
            GLES20.glUniform1i(GLES20.glGetUniformLocation(this.f17790j, f17784d[i]), i);
            GLES20.glActiveTexture(33984 + i);
            GLES20.glBindTexture(3553, this.f17787g[i]);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, 10240, 9729.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
        }
        C2477q.m17350b();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        C4627s andSet = this.f17788h.getAndSet(null);
        if (andSet == null && this.f17795o == null) {
            return;
        }
        if (andSet != null) {
            C4627s c4627s = this.f17795o;
            if (c4627s != null) {
                c4627s.mo10823n();
            }
            this.f17795o = andSet;
        }
        C4627s c4627s2 = (C4627s) C2445f.m17560e(this.f17795o);
        float[] fArr = f17782b;
        int i = c4627s2.f17800h;
        if (i == 1) {
            fArr = f17781a;
        } else if (i == 3) {
            fArr = f17783c;
        }
        GLES20.glUniformMatrix3fv(this.f17792l, 1, false, fArr, 0);
        int[] iArr = (int[]) C2445f.m17560e(c4627s2.f17799g);
        ByteBuffer[] byteBufferArr = (ByteBuffer[]) C2445f.m17560e(c4627s2.f17798f);
        int i2 = 0;
        while (i2 < 3) {
            int i3 = i2 == 0 ? c4627s2.f17797e : (c4627s2.f17797e + 1) / 2;
            GLES20.glActiveTexture(33984 + i2);
            GLES20.glBindTexture(3553, this.f17787g[i2]);
            GLES20.glPixelStorei(3317, 1);
            GLES20.glTexImage2D(3553, 0, 6409, iArr[i2], i3, 0, 6409, 5121, byteBufferArr[i2]);
            i2++;
        }
        int i4 = (r3[0] + 1) / 2;
        int[] iArr2 = {c4627s2.f17796d, i4, i4};
        for (int i5 = 0; i5 < 3; i5++) {
            if (this.f17793m[i5] != iArr2[i5] || this.f17794n[i5] != iArr[i5]) {
                C2445f.m17559f(iArr[i5] != 0);
                float f = iArr2[i5] / iArr[i5];
                this.f17789i[i5] = C2477q.m17346f(new float[]{0.0f, 0.0f, 0.0f, 1.0f, f, 0.0f, f, 1.0f});
                GLES20.glVertexAttribPointer(this.f17791k[i5], 2, 5126, false, 0, (Buffer) this.f17789i[i5]);
                this.f17793m[i5] = iArr2[i5];
                this.f17794n[i5] = iArr[i5];
            }
        }
        GLES20.glClear(16384);
        GLES20.glDrawArrays(5, 0, 4);
        C2477q.m17350b();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        int m17349c = C2477q.m17349c("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
        this.f17790j = m17349c;
        GLES20.glUseProgram(m17349c);
        int glGetAttribLocation = GLES20.glGetAttribLocation(this.f17790j, "in_pos");
        GLES20.glEnableVertexAttribArray(glGetAttribLocation);
        GLES20.glVertexAttribPointer(glGetAttribLocation, 2, 5126, false, 0, (Buffer) f17785e);
        this.f17791k[0] = GLES20.glGetAttribLocation(this.f17790j, "in_tc_y");
        GLES20.glEnableVertexAttribArray(this.f17791k[0]);
        this.f17791k[1] = GLES20.glGetAttribLocation(this.f17790j, "in_tc_u");
        GLES20.glEnableVertexAttribArray(this.f17791k[1]);
        this.f17791k[2] = GLES20.glGetAttribLocation(this.f17790j, "in_tc_v");
        GLES20.glEnableVertexAttribArray(this.f17791k[2]);
        C2477q.m17350b();
        this.f17792l = GLES20.glGetUniformLocation(this.f17790j, "mColorConversion");
        C2477q.m17350b();
        m10824a();
        C2477q.m17350b();
    }
}
