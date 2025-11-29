package com.google.android.exoplayer2.video;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2501q;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.video.r */
/* loaded from: classes.dex */
public class C4699r implements GLSurfaceView.Renderer, AbstractC4701t {

    /* renamed from: a */
    private static final float[] f17954a = {1.164f, 1.164f, 1.164f, 0.0f, -0.392f, 2.017f, 1.596f, -0.813f, 0.0f};

    /* renamed from: b */
    private static final float[] f17955b = {1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};

    /* renamed from: c */
    private static final float[] f17956c = {1.168f, 1.168f, 1.168f, 0.0f, -0.188f, 2.148f, 1.683f, -0.652f, 0.0f};

    /* renamed from: d */
    private static final String[] f17957d = {"y_tex", "u_tex", "v_tex"};

    /* renamed from: e */
    private static final FloatBuffer f17958e = C2501q.m18353f(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});

    /* renamed from: f */
    private final GLSurfaceView f17959f;

    /* renamed from: j */
    private int f17963j;

    /* renamed from: l */
    private int f17965l;

    /* renamed from: o */
    private C4700s f17968o;

    /* renamed from: g */
    private final int[] f17960g = new int[3];

    /* renamed from: h */
    private final AtomicReference<C4700s> f17961h = new AtomicReference<>();

    /* renamed from: i */
    private FloatBuffer[] f17962i = new FloatBuffer[3];

    /* renamed from: k */
    private int[] f17964k = new int[3];

    /* renamed from: m */
    private int[] f17966m = new int[3];

    /* renamed from: n */
    private int[] f17967n = new int[3];

    public C4699r(GLSurfaceView gLSurfaceView) {
        this.f17959f = gLSurfaceView;
        for (int i = 0; i < 3; i++) {
            int[] iArr = this.f17966m;
            this.f17967n[i] = -1;
            iArr[i] = -1;
        }
    }

    /* renamed from: a */
    private void m11734a() {
        GLES20.glGenTextures(3, this.f17960g, 0);
        for (int i = 0; i < 3; i++) {
            GLES20.glUniform1i(GLES20.glGetUniformLocation(this.f17963j, f17957d[i]), i);
            GLES20.glActiveTexture(33984 + i);
            GLES20.glBindTexture(3553, this.f17960g[i]);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, 10240, 9729.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
        }
        C2501q.m18357b();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        C4700s andSet = this.f17961h.getAndSet(null);
        if (andSet == null && this.f17968o == null) {
            return;
        }
        if (andSet != null) {
            C4700s c4700s = this.f17968o;
            if (c4700s != null) {
                c4700s.mo11733n();
            }
            this.f17968o = andSet;
        }
        C4700s c4700s2 = (C4700s) C2469f.m18567e(this.f17968o);
        float[] fArr = f17955b;
        int i = c4700s2.f17973h;
        if (i == 1) {
            fArr = f17954a;
        } else if (i == 3) {
            fArr = f17956c;
        }
        GLES20.glUniformMatrix3fv(this.f17965l, 1, false, fArr, 0);
        int[] iArr = (int[]) C2469f.m18567e(c4700s2.f17972g);
        ByteBuffer[] byteBufferArr = (ByteBuffer[]) C2469f.m18567e(c4700s2.f17971f);
        int i2 = 0;
        while (i2 < 3) {
            int i3 = i2 == 0 ? c4700s2.f17970e : (c4700s2.f17970e + 1) / 2;
            GLES20.glActiveTexture(33984 + i2);
            GLES20.glBindTexture(3553, this.f17960g[i2]);
            GLES20.glPixelStorei(3317, 1);
            GLES20.glTexImage2D(3553, 0, 6409, iArr[i2], i3, 0, 6409, 5121, byteBufferArr[i2]);
            i2++;
        }
        int i4 = (r3[0] + 1) / 2;
        int[] iArr2 = {c4700s2.f17969d, i4, i4};
        for (int i5 = 0; i5 < 3; i5++) {
            if (this.f17966m[i5] != iArr2[i5] || this.f17967n[i5] != iArr[i5]) {
                C2469f.m18566f(iArr[i5] != 0);
                float f = iArr2[i5] / iArr[i5];
                this.f17962i[i5] = C2501q.m18353f(new float[]{0.0f, 0.0f, 0.0f, 1.0f, f, 0.0f, f, 1.0f});
                GLES20.glVertexAttribPointer(this.f17964k[i5], 2, 5126, false, 0, (Buffer) this.f17962i[i5]);
                this.f17966m[i5] = iArr2[i5];
                this.f17967n[i5] = iArr[i5];
            }
        }
        GLES20.glClear(16384);
        GLES20.glDrawArrays(5, 0, 4);
        C2501q.m18357b();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        int m18356c = C2501q.m18356c("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
        this.f17963j = m18356c;
        GLES20.glUseProgram(m18356c);
        int glGetAttribLocation = GLES20.glGetAttribLocation(this.f17963j, "in_pos");
        GLES20.glEnableVertexAttribArray(glGetAttribLocation);
        GLES20.glVertexAttribPointer(glGetAttribLocation, 2, 5126, false, 0, (Buffer) f17958e);
        this.f17964k[0] = GLES20.glGetAttribLocation(this.f17963j, "in_tc_y");
        GLES20.glEnableVertexAttribArray(this.f17964k[0]);
        this.f17964k[1] = GLES20.glGetAttribLocation(this.f17963j, "in_tc_u");
        GLES20.glEnableVertexAttribArray(this.f17964k[1]);
        this.f17964k[2] = GLES20.glGetAttribLocation(this.f17963j, "in_tc_v");
        GLES20.glEnableVertexAttribArray(this.f17964k[2]);
        C2501q.m18357b();
        this.f17965l = GLES20.glGetUniformLocation(this.f17963j, "mColorConversion");
        C2501q.m18357b();
        m11734a();
        C2501q.m18357b();
    }
}
