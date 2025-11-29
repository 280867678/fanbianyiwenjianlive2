package com.google.android.exoplayer2.p327ui.spherical;

import android.opengl.GLES20;
import com.google.android.exoplayer2.video.p329a0.C4673d;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import p063c.p120j.p121a.p122a.p167p2.C2501q;

/* renamed from: com.google.android.exoplayer2.ui.spherical.e */
/* loaded from: classes.dex */
final class C4543e {

    /* renamed from: a */
    private static final String[] f17441a = {"uniform mat4 uMvpMatrix;", "uniform mat3 uTexMatrix;", "attribute vec4 aPosition;", "attribute vec2 aTexCoords;", "varying vec2 vTexCoords;", "void main() {", "  gl_Position = uMvpMatrix * aPosition;", "  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;", "}"};

    /* renamed from: b */
    private static final String[] f17442b = {"#extension GL_OES_EGL_image_external : require", "precision mediump float;", "uniform samplerExternalOES uTexture;", "varying vec2 vTexCoords;", "void main() {", "  gl_FragColor = texture2D(uTexture, vTexCoords);", "}"};

    /* renamed from: c */
    private static final float[] f17443c = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: d */
    private static final float[] f17444d = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: e */
    private static final float[] f17445e = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: f */
    private static final float[] f17446f = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: g */
    private static final float[] f17447g = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};

    /* renamed from: h */
    private int f17448h;

    /* renamed from: i */
    private C4544a f17449i;

    /* renamed from: j */
    private C4544a f17450j;

    /* renamed from: k */
    private int f17451k;

    /* renamed from: l */
    private int f17452l;

    /* renamed from: m */
    private int f17453m;

    /* renamed from: n */
    private int f17454n;

    /* renamed from: o */
    private int f17455o;

    /* renamed from: p */
    private int f17456p;

    /* renamed from: com.google.android.exoplayer2.ui.spherical.e$a */
    /* loaded from: classes.dex */
    private static class C4544a {

        /* renamed from: a */
        private final int f17457a;

        /* renamed from: b */
        private final FloatBuffer f17458b;

        /* renamed from: c */
        private final FloatBuffer f17459c;

        /* renamed from: d */
        private final int f17460d;

        public C4544a(C4673d.C4675b c4675b) {
            this.f17457a = c4675b.m11837a();
            this.f17458b = C2501q.m18353f(c4675b.f17839c);
            this.f17459c = C2501q.m18353f(c4675b.f17840d);
            int i = c4675b.f17838b;
            this.f17460d = i != 1 ? i != 2 ? 4 : 6 : 5;
        }
    }

    /* renamed from: c */
    public static boolean m12181c(C4673d c4673d) {
        C4673d.C4674a c4674a = c4673d.f17832a;
        C4673d.C4674a c4674a2 = c4673d.f17833b;
        return c4674a.m11838b() == 1 && c4674a.m11839a(0).f17837a == 0 && c4674a2.m11838b() == 1 && c4674a2.m11839a(0).f17837a == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m12183a(int i, float[] fArr, boolean z) {
        C4544a c4544a = z ? this.f17450j : this.f17449i;
        if (c4544a == null) {
            return;
        }
        GLES20.glUseProgram(this.f17451k);
        C2501q.m18357b();
        GLES20.glEnableVertexAttribArray(this.f17454n);
        GLES20.glEnableVertexAttribArray(this.f17455o);
        C2501q.m18357b();
        int i2 = this.f17448h;
        GLES20.glUniformMatrix3fv(this.f17453m, 1, false, i2 == 1 ? z ? f17445e : f17444d : i2 == 2 ? z ? f17447g : f17446f : f17443c, 0);
        GLES20.glUniformMatrix4fv(this.f17452l, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i);
        GLES20.glUniform1i(this.f17456p, 0);
        C2501q.m18357b();
        GLES20.glVertexAttribPointer(this.f17454n, 3, 5126, false, 12, (Buffer) c4544a.f17458b);
        C2501q.m18357b();
        GLES20.glVertexAttribPointer(this.f17455o, 2, 5126, false, 8, (Buffer) c4544a.f17459c);
        C2501q.m18357b();
        GLES20.glDrawArrays(c4544a.f17460d, 0, c4544a.f17457a);
        C2501q.m18357b();
        GLES20.glDisableVertexAttribArray(this.f17454n);
        GLES20.glDisableVertexAttribArray(this.f17455o);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m12182b() {
        int m18355d = C2501q.m18355d(f17441a, f17442b);
        this.f17451k = m18355d;
        this.f17452l = GLES20.glGetUniformLocation(m18355d, "uMvpMatrix");
        this.f17453m = GLES20.glGetUniformLocation(this.f17451k, "uTexMatrix");
        this.f17454n = GLES20.glGetAttribLocation(this.f17451k, "aPosition");
        this.f17455o = GLES20.glGetAttribLocation(this.f17451k, "aTexCoords");
        this.f17456p = GLES20.glGetUniformLocation(this.f17451k, "uTexture");
    }

    /* renamed from: d */
    public void m12180d(C4673d c4673d) {
        if (!m12181c(c4673d)) {
            return;
        }
        this.f17448h = c4673d.f17834c;
        C4544a c4544a = new C4544a(c4673d.f17832a.m11839a(0));
        this.f17449i = c4544a;
        if (!c4673d.f17835d) {
            c4544a = new C4544a(c4673d.f17833b.m11839a(0));
        }
        this.f17450j = c4544a;
    }
}
