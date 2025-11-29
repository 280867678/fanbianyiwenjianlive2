package e.j.a.a.u0.h;

import android.annotation.TargetApi;
import android.opengl.GLES20;
import e.j.a.a.x0.p.d;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* compiled from: ProjectionRenderer.java */
@TargetApi(15)
/* loaded from: classes.dex */
public final class e {
    public static final String[] j = {"uniform mat4 uMvpMatrix;", "uniform mat3 uTexMatrix;", "attribute vec4 aPosition;", "attribute vec2 aTexCoords;", "varying vec2 vTexCoords;", "void main() {", "  gl_Position = uMvpMatrix * aPosition;", "  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;", "}"};
    public static final String[] k = {"#extension GL_OES_EGL_image_external : require", "precision mediump float;", "uniform samplerExternalOES uTexture;", "varying vec2 vTexCoords;", "void main() {", "  gl_FragColor = texture2D(uTexture, vTexCoords);", "}"};
    public static final float[] l = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
    public static final float[] m = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};
    public static final float[] n = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};
    public static final float[] o = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
    public static final float[] p = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};

    /* renamed from: a  reason: collision with root package name */
    public int f10642a;

    /* renamed from: b  reason: collision with root package name */
    public a f10643b;

    /* renamed from: c  reason: collision with root package name */
    public a f10644c;

    /* renamed from: d  reason: collision with root package name */
    public int f10645d;

    /* renamed from: e  reason: collision with root package name */
    public int f10646e;

    /* renamed from: f  reason: collision with root package name */
    public int f10647f;

    /* renamed from: g  reason: collision with root package name */
    public int f10648g;

    /* renamed from: h  reason: collision with root package name */
    public int f10649h;

    /* renamed from: i  reason: collision with root package name */
    public int f10650i;

    /* compiled from: ProjectionRenderer.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f10651a;

        /* renamed from: b  reason: collision with root package name */
        public final FloatBuffer f10652b;

        /* renamed from: c  reason: collision with root package name */
        public final FloatBuffer f10653c;

        /* renamed from: d  reason: collision with root package name */
        public final int f10654d;

        public a(d.b bVar) {
            this.f10651a = bVar.a();
            this.f10652b = d.a(bVar.f10975c);
            this.f10653c = d.a(bVar.f10976d);
            int i2 = bVar.f10974b;
            if (i2 == 1) {
                this.f10654d = 5;
            } else if (i2 != 2) {
                this.f10654d = 4;
            } else {
                this.f10654d = 6;
            }
        }
    }

    public static boolean b(d dVar) {
        d.a aVar = dVar.f10968a;
        d.a aVar2 = dVar.f10969b;
        return aVar.a() == 1 && aVar.a(0).f10973a == 0 && aVar2.a() == 1 && aVar2.a(0).f10973a == 0;
    }

    public void a(d dVar) {
        if (b(dVar)) {
            this.f10642a = dVar.f10970c;
            this.f10643b = new a(dVar.f10968a.a(0));
            this.f10644c = dVar.f10971d ? this.f10643b : new a(dVar.f10969b.a(0));
        }
    }

    public void a() {
        this.f10645d = d.a(j, k);
        this.f10646e = GLES20.glGetUniformLocation(this.f10645d, "uMvpMatrix");
        this.f10647f = GLES20.glGetUniformLocation(this.f10645d, "uTexMatrix");
        this.f10648g = GLES20.glGetAttribLocation(this.f10645d, "aPosition");
        this.f10649h = GLES20.glGetAttribLocation(this.f10645d, "aTexCoords");
        this.f10650i = GLES20.glGetUniformLocation(this.f10645d, "uTexture");
    }

    public void a(int i2, float[] fArr, int i3) {
        float[] fArr2;
        a aVar = i3 == 2 ? this.f10644c : this.f10643b;
        if (aVar != null) {
            GLES20.glUseProgram(this.f10645d);
            d.a();
            GLES20.glEnableVertexAttribArray(this.f10648g);
            GLES20.glEnableVertexAttribArray(this.f10649h);
            d.a();
            int i4 = this.f10642a;
            if (i4 == 1) {
                fArr2 = i3 == 2 ? n : m;
            } else if (i4 == 2) {
                fArr2 = i3 == 2 ? p : o;
            } else {
                fArr2 = l;
            }
            GLES20.glUniformMatrix3fv(this.f10647f, 1, false, fArr2, 0);
            GLES20.glUniformMatrix4fv(this.f10646e, 1, false, fArr, 0);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(36197, i2);
            GLES20.glUniform1i(this.f10650i, 0);
            d.a();
            GLES20.glVertexAttribPointer(this.f10648g, 3, 5126, false, 12, (Buffer) aVar.f10652b);
            d.a();
            GLES20.glVertexAttribPointer(this.f10649h, 2, 5126, false, 8, (Buffer) aVar.f10653c);
            d.a();
            GLES20.glDrawArrays(aVar.f10654d, 0, aVar.f10651a);
            d.a();
            GLES20.glDisableVertexAttribArray(this.f10648g);
            GLES20.glDisableVertexAttribArray(this.f10649h);
        }
    }
}
