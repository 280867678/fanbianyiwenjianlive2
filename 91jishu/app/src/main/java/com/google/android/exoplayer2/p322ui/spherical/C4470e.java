package com.google.android.exoplayer2.p322ui.spherical;

import android.opengl.GLES20;
import com.google.android.exoplayer2.video.p324a0.C4600d;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import p063c.p118i.p119a.p120a.p165p2.C2477q;

/* renamed from: com.google.android.exoplayer2.ui.spherical.e */
/* loaded from: classes.dex */
final class C4470e {

    /* renamed from: a */
    private static final String[] f17268a = {"uniform mat4 uMvpMatrix;", "uniform mat3 uTexMatrix;", "attribute vec4 aPosition;", "attribute vec2 aTexCoords;", "varying vec2 vTexCoords;", "void main() {", "  gl_Position = uMvpMatrix * aPosition;", "  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;", "}"};

    /* renamed from: b */
    private static final String[] f17269b = {"#extension GL_OES_EGL_image_external : require", "precision mediump float;", "uniform samplerExternalOES uTexture;", "varying vec2 vTexCoords;", "void main() {", "  gl_FragColor = texture2D(uTexture, vTexCoords);", "}"};

    /* renamed from: c */
    private static final float[] f17270c = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: d */
    private static final float[] f17271d = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: e */
    private static final float[] f17272e = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: f */
    private static final float[] f17273f = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: g */
    private static final float[] f17274g = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};

    /* renamed from: h */
    private int f17275h;

    /* renamed from: i */
    private C4471a f17276i;

    /* renamed from: j */
    private C4471a f17277j;

    /* renamed from: k */
    private int f17278k;

    /* renamed from: l */
    private int f17279l;

    /* renamed from: m */
    private int f17280m;

    /* renamed from: n */
    private int f17281n;

    /* renamed from: o */
    private int f17282o;

    /* renamed from: p */
    private int f17283p;

    /* renamed from: com.google.android.exoplayer2.ui.spherical.e$a */
    /* loaded from: classes.dex */
    private static class C4471a {

        /* renamed from: a */
        private final int f17284a;

        /* renamed from: b */
        private final FloatBuffer f17285b;

        /* renamed from: c */
        private final FloatBuffer f17286c;

        /* renamed from: d */
        private final int f17287d;

        public C4471a(C4600d.C4602b c4602b) {
            this.f17284a = c4602b.m10927a();
            this.f17285b = C2477q.m17346f(c4602b.f17666c);
            this.f17286c = C2477q.m17346f(c4602b.f17667d);
            int i = c4602b.f17665b;
            this.f17287d = i != 1 ? i != 2 ? 4 : 6 : 5;
        }
    }

    /* renamed from: c */
    public static boolean m11271c(C4600d c4600d) {
        C4600d.C4601a c4601a = c4600d.f17659a;
        C4600d.C4601a c4601a2 = c4600d.f17660b;
        return c4601a.m10928b() == 1 && c4601a.m10929a(0).f17664a == 0 && c4601a2.m10928b() == 1 && c4601a2.m10929a(0).f17664a == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m11273a(int i, float[] fArr, boolean z) {
        C4471a c4471a = z ? this.f17277j : this.f17276i;
        if (c4471a == null) {
            return;
        }
        GLES20.glUseProgram(this.f17278k);
        C2477q.m17350b();
        GLES20.glEnableVertexAttribArray(this.f17281n);
        GLES20.glEnableVertexAttribArray(this.f17282o);
        C2477q.m17350b();
        int i2 = this.f17275h;
        GLES20.glUniformMatrix3fv(this.f17280m, 1, false, i2 == 1 ? z ? f17272e : f17271d : i2 == 2 ? z ? f17274g : f17273f : f17270c, 0);
        GLES20.glUniformMatrix4fv(this.f17279l, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i);
        GLES20.glUniform1i(this.f17283p, 0);
        C2477q.m17350b();
        GLES20.glVertexAttribPointer(this.f17281n, 3, 5126, false, 12, (Buffer) c4471a.f17285b);
        C2477q.m17350b();
        GLES20.glVertexAttribPointer(this.f17282o, 2, 5126, false, 8, (Buffer) c4471a.f17286c);
        C2477q.m17350b();
        GLES20.glDrawArrays(c4471a.f17287d, 0, c4471a.f17284a);
        C2477q.m17350b();
        GLES20.glDisableVertexAttribArray(this.f17281n);
        GLES20.glDisableVertexAttribArray(this.f17282o);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m11272b() {
        int m17348d = C2477q.m17348d(f17268a, f17269b);
        this.f17278k = m17348d;
        this.f17279l = GLES20.glGetUniformLocation(m17348d, "uMvpMatrix");
        this.f17280m = GLES20.glGetUniformLocation(this.f17278k, "uTexMatrix");
        this.f17281n = GLES20.glGetAttribLocation(this.f17278k, "aPosition");
        this.f17282o = GLES20.glGetAttribLocation(this.f17278k, "aTexCoords");
        this.f17283p = GLES20.glGetUniformLocation(this.f17278k, "uTexture");
    }

    /* renamed from: d */
    public void m11270d(C4600d c4600d) {
        if (!m11271c(c4600d)) {
            return;
        }
        this.f17275h = c4600d.f17661c;
        C4471a c4471a = new C4471a(c4600d.f17659a.m10929a(0));
        this.f17276i = c4471a;
        if (!c4600d.f17662d) {
            c4471a = new C4471a(c4600d.f17660b.m10929a(0));
        }
        this.f17277j = c4471a;
    }
}
