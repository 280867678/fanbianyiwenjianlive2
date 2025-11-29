package com.google.android.exoplayer2.video.spherical;

import android.opengl.GLES20;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.GlUtil;
import com.google.android.exoplayer2.video.spherical.Projection;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* loaded from: classes.dex */
public final class ProjectionRenderer {

    /* renamed from: a */
    public static final String[] f19794a = {"uniform mat4 uMvpMatrix;", "uniform mat3 uTexMatrix;", "attribute vec4 aPosition;", "attribute vec2 aTexCoords;", "varying vec2 vTexCoords;", "void main() {", "  gl_Position = uMvpMatrix * aPosition;", "  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;", "}"};

    /* renamed from: b */
    public static final String[] f19795b = {"#extension GL_OES_EGL_image_external : require", "precision mediump float;", "uniform samplerExternalOES uTexture;", "varying vec2 vTexCoords;", "void main() {", "  gl_FragColor = texture2D(uTexture, vTexCoords);", "}"};

    /* renamed from: c */
    public static final float[] f19796c = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: d */
    public static final float[] f19797d = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: e */
    public static final float[] f19798e = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: f */
    public static final float[] f19799f = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: g */
    public static final float[] f19800g = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};

    /* renamed from: h */
    public int f19801h;
    @Nullable

    /* renamed from: i */
    public MeshData f19802i;
    @Nullable

    /* renamed from: j */
    public MeshData f19803j;

    /* renamed from: k */
    public int f19804k;

    /* renamed from: l */
    public int f19805l;

    /* renamed from: m */
    public int f19806m;

    /* renamed from: n */
    public int f19807n;

    /* renamed from: o */
    public int f19808o;

    /* renamed from: p */
    public int f19809p;

    /* loaded from: classes.dex */
    private static class MeshData {

        /* renamed from: a */
        public final int f19810a;

        /* renamed from: b */
        public final FloatBuffer f19811b;

        /* renamed from: c */
        public final FloatBuffer f19812c;

        /* renamed from: d */
        public final int f19813d;

        public MeshData(Projection.SubMesh subMesh) {
            this.f19810a = subMesh.m25046a();
            this.f19811b = GlUtil.m25624a(subMesh.f19792c);
            this.f19812c = GlUtil.m25624a(subMesh.f19793d);
            int i = subMesh.f19791b;
            if (i == 1) {
                this.f19813d = 5;
            } else if (i != 2) {
                this.f19813d = 4;
            } else {
                this.f19813d = 6;
            }
        }
    }

    /* renamed from: a */
    public static boolean m25036a(Projection projection) {
        Projection.Mesh mesh = projection.f19785a;
        Projection.Mesh mesh2 = projection.f19786b;
        return mesh.m25048a() == 1 && mesh.m25047a(0).f19790a == 0 && mesh2.m25048a() == 1 && mesh2.m25047a(0).f19790a == 0;
    }

    /* renamed from: b */
    public void m25035b(Projection projection) {
        if (m25036a(projection)) {
            this.f19801h = projection.f19787c;
            this.f19802i = new MeshData(projection.f19785a.m25047a(0));
            this.f19803j = projection.f19788d ? this.f19802i : new MeshData(projection.f19786b.m25047a(0));
        }
    }

    /* renamed from: a */
    public void m25038a() {
        this.f19804k = GlUtil.m25623a(f19794a, f19795b);
        this.f19805l = GLES20.glGetUniformLocation(this.f19804k, "uMvpMatrix");
        this.f19806m = GLES20.glGetUniformLocation(this.f19804k, "uTexMatrix");
        this.f19807n = GLES20.glGetAttribLocation(this.f19804k, "aPosition");
        this.f19808o = GLES20.glGetAttribLocation(this.f19804k, "aTexCoords");
        this.f19809p = GLES20.glGetUniformLocation(this.f19804k, "uTexture");
    }

    /* renamed from: a */
    public void m25037a(int i, float[] fArr, boolean z) {
        float[] fArr2;
        MeshData meshData = z ? this.f19803j : this.f19802i;
        if (meshData != null) {
            GLES20.glUseProgram(this.f19804k);
            GlUtil.m25630a();
            GLES20.glEnableVertexAttribArray(this.f19807n);
            GLES20.glEnableVertexAttribArray(this.f19808o);
            GlUtil.m25630a();
            int i2 = this.f19801h;
            if (i2 == 1) {
                fArr2 = z ? f19798e : f19797d;
            } else if (i2 == 2) {
                fArr2 = z ? f19800g : f19799f;
            } else {
                fArr2 = f19796c;
            }
            GLES20.glUniformMatrix3fv(this.f19806m, 1, false, fArr2, 0);
            GLES20.glUniformMatrix4fv(this.f19805l, 1, false, fArr, 0);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(36197, i);
            GLES20.glUniform1i(this.f19809p, 0);
            GlUtil.m25630a();
            GLES20.glVertexAttribPointer(this.f19807n, 3, 5126, false, 12, (Buffer) meshData.f19811b);
            GlUtil.m25630a();
            GLES20.glVertexAttribPointer(this.f19808o, 2, 5126, false, 8, (Buffer) meshData.f19812c);
            GlUtil.m25630a();
            GLES20.glDrawArrays(meshData.f19813d, 0, meshData.f19810a);
            GlUtil.m25630a();
            GLES20.glDisableVertexAttribArray(this.f19807n);
            GLES20.glDisableVertexAttribArray(this.f19808o);
        }
    }
}
