package p067e.p170j.p171a.p172a.p215u0.p216h;

import android.annotation.TargetApi;
import android.opengl.GLES20;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import p067e.p170j.p171a.p172a.p220x0.p221p.Projection;

@TargetApi(15)
/* renamed from: e.j.a.a.u0.h.e */
/* loaded from: classes.dex */
public final class ProjectionRenderer {

    /* renamed from: j */
    public static final String[] f16161j = {"uniform mat4 uMvpMatrix;", "uniform mat3 uTexMatrix;", "attribute vec4 aPosition;", "attribute vec2 aTexCoords;", "varying vec2 vTexCoords;", "void main() {", "  gl_Position = uMvpMatrix * aPosition;", "  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;", "}"};

    /* renamed from: k */
    public static final String[] f16162k = {"#extension GL_OES_EGL_image_external : require", "precision mediump float;", "uniform samplerExternalOES uTexture;", "varying vec2 vTexCoords;", "void main() {", "  gl_FragColor = texture2D(uTexture, vTexCoords);", "}"};

    /* renamed from: l */
    public static final float[] f16163l = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: m */
    public static final float[] f16164m = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: n */
    public static final float[] f16165n = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: o */
    public static final float[] f16166o = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: p */
    public static final float[] f16167p = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};

    /* renamed from: a */
    public int f16168a;

    /* renamed from: b */
    public C4614a f16169b;

    /* renamed from: c */
    public C4614a f16170c;

    /* renamed from: d */
    public int f16171d;

    /* renamed from: e */
    public int f16172e;

    /* renamed from: f */
    public int f16173f;

    /* renamed from: g */
    public int f16174g;

    /* renamed from: h */
    public int f16175h;

    /* renamed from: i */
    public int f16176i;

    /* compiled from: ProjectionRenderer.java */
    /* renamed from: e.j.a.a.u0.h.e$a */
    /* loaded from: classes.dex */
    public static class C4614a {

        /* renamed from: a */
        public final int f16177a;

        /* renamed from: b */
        public final FloatBuffer f16178b;

        /* renamed from: c */
        public final FloatBuffer f16179c;

        /* renamed from: d */
        public final int f16180d;

        public C4614a(Projection.C4666b bVar) {
            this.f16177a = bVar.m5962a();
            this.f16178b = GlUtil.m6607a(bVar.f16593c);
            this.f16179c = GlUtil.m6607a(bVar.f16594d);
            int i = bVar.f16592b;
            if (i == 1) {
                this.f16180d = 5;
            } else if (i != 2) {
                this.f16180d = 4;
            } else {
                this.f16180d = 6;
            }
        }
    }

    /* renamed from: b */
    public static boolean m6601b(Projection dVar) {
        Projection.C4665a aVar = dVar.f16586a;
        Projection.C4665a aVar2 = dVar.f16587b;
        return aVar.m5964a() == 1 && aVar.m5963a(0).f16591a == 0 && aVar2.m5964a() == 1 && aVar2.m5963a(0).f16591a == 0;
    }

    /* renamed from: a */
    public void m6602a(Projection dVar) {
        if (m6601b(dVar)) {
            this.f16168a = dVar.f16588c;
            this.f16169b = new C4614a(dVar.f16586a.m5963a(0));
            this.f16170c = dVar.f16589d ? this.f16169b : new C4614a(dVar.f16587b.m5963a(0));
        }
    }

    /* renamed from: a */
    public void m6604a() {
        this.f16171d = GlUtil.m6606a(f16161j, f16162k);
        this.f16172e = GLES20.glGetUniformLocation(this.f16171d, "uMvpMatrix");
        this.f16173f = GLES20.glGetUniformLocation(this.f16171d, "uTexMatrix");
        this.f16174g = GLES20.glGetAttribLocation(this.f16171d, "aPosition");
        this.f16175h = GLES20.glGetAttribLocation(this.f16171d, "aTexCoords");
        this.f16176i = GLES20.glGetUniformLocation(this.f16171d, "uTexture");
    }

    /* renamed from: a */
    public void m6603a(int i, float[] fArr, int i2) {
        float[] fArr2;
        C4614a aVar = i2 == 2 ? this.f16170c : this.f16169b;
        if (aVar != null) {
            GLES20.glUseProgram(this.f16171d);
            GlUtil.m6608a();
            GLES20.glEnableVertexAttribArray(this.f16174g);
            GLES20.glEnableVertexAttribArray(this.f16175h);
            GlUtil.m6608a();
            int i3 = this.f16168a;
            if (i3 == 1) {
                fArr2 = i2 == 2 ? f16165n : f16164m;
            } else if (i3 == 2) {
                fArr2 = i2 == 2 ? f16167p : f16166o;
            } else {
                fArr2 = f16163l;
            }
            GLES20.glUniformMatrix3fv(this.f16173f, 1, false, fArr2, 0);
            GLES20.glUniformMatrix4fv(this.f16172e, 1, false, fArr, 0);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(36197, i);
            GLES20.glUniform1i(this.f16176i, 0);
            GlUtil.m6608a();
            GLES20.glVertexAttribPointer(this.f16174g, 3, 5126, false, 12, (Buffer) aVar.f16178b);
            GlUtil.m6608a();
            GLES20.glVertexAttribPointer(this.f16175h, 2, 5126, false, 8, (Buffer) aVar.f16179c);
            GlUtil.m6608a();
            GLES20.glDrawArrays(aVar.f16180d, 0, aVar.f16177a);
            GlUtil.m6608a();
            GLES20.glDisableVertexAttribArray(this.f16174g);
            GLES20.glDisableVertexAttribArray(this.f16175h);
        }
    }
}
