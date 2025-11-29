package tencent.p027a7;

import java.nio.FloatBuffer;
import tencent.p027a7.Projection;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.a7.i */
/* loaded from: classes.dex */
public final class ProjectionRenderer {

    /* renamed from: j */
    public static final String[] f5381j = {"uniform mat4 uMvpMatrix;", "uniform mat3 uTexMatrix;", "attribute vec4 aPosition;", "attribute vec2 aTexCoords;", "varying vec2 vTexCoords;", "void main() {", "  gl_Position = uMvpMatrix * aPosition;", "  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;", "}"};

    /* renamed from: k */
    public static final String[] f5382k = {"#extension GL_OES_EGL_image_external : require", "precision mediump float;", "uniform samplerExternalOES uTexture;", "varying vec2 vTexCoords;", "void main() {", "  gl_FragColor = texture2D(uTexture, vTexCoords);", "}"};

    /* renamed from: l */
    public static final float[] f5383l = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: m */
    public static final float[] f5384m = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: n */
    public static final float[] f5385n = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: o */
    public static final float[] f5386o = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: p */
    public static final float[] f5387p = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};

    /* renamed from: a */
    public int f5388a;

    /* renamed from: b */
    public C0854a f5389b;

    /* renamed from: c */
    public C0854a f5390c;

    /* renamed from: d */
    public int f5391d;

    /* renamed from: e */
    public int f5392e;

    /* renamed from: f */
    public int f5393f;

    /* renamed from: g */
    public int f5394g;

    /* renamed from: h */
    public int f5395h;

    /* renamed from: i */
    public int f5396i;

    /* compiled from: ProjectionRenderer.java */
    /* renamed from: tencent.a7.i$a */
    /* loaded from: classes.dex */
    public static class C0854a {

        /* renamed from: a */
        public final int f5397a;

        /* renamed from: b */
        public final FloatBuffer f5398b;

        /* renamed from: c */
        public final FloatBuffer f5399c;

        /* renamed from: d */
        public final int f5400d;

        public C0854a(Projection.C0853b bVar) {
            float[] fArr = bVar.f5379c;
            this.f5397a = fArr.length / 3;
            this.f5398b = C5817h0.m2412y(fArr);
            this.f5399c = C5817h0.m2412y(bVar.f5380d);
            int i = bVar.f5378b;
            if (i == 1) {
                this.f5400d = 5;
            } else if (i != 2) {
                this.f5400d = 4;
            } else {
                this.f5400d = 6;
            }
        }
    }

    /* renamed from: a */
    public static boolean m9909a(Projection hVar) {
        Projection.C0852a aVar = hVar.f5372a;
        Projection.C0852a aVar2 = hVar.f5373b;
        Projection.C0853b[] bVarArr = aVar.f5376a;
        if (bVarArr.length != 1 || bVarArr[0].f5377a != 0) {
            return false;
        }
        Projection.C0853b[] bVarArr2 = aVar2.f5376a;
        return bVarArr2.length == 1 && bVarArr2[0].f5377a == 0;
    }
}
