package com.google.android.exoplayer2.video.spherical;

import com.google.android.exoplayer2.util.Assertions;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class Projection {

    /* renamed from: a */
    public final Mesh f19785a;

    /* renamed from: b */
    public final Mesh f19786b;

    /* renamed from: c */
    public final int f19787c;

    /* renamed from: d */
    public final boolean f19788d;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface DrawMode {
    }

    /* loaded from: classes.dex */
    public static final class Mesh {

        /* renamed from: a */
        public final SubMesh[] f19789a;

        public Mesh(SubMesh... subMeshArr) {
            this.f19789a = subMeshArr;
        }

        /* renamed from: a */
        public int m25048a() {
            return this.f19789a.length;
        }

        /* renamed from: a */
        public SubMesh m25047a(int i) {
            return this.f19789a[i];
        }
    }

    /* loaded from: classes.dex */
    public static final class SubMesh {

        /* renamed from: a */
        public final int f19790a;

        /* renamed from: b */
        public final int f19791b;

        /* renamed from: c */
        public final float[] f19792c;

        /* renamed from: d */
        public final float[] f19793d;

        public SubMesh(int i, float[] fArr, float[] fArr2, int i2) {
            this.f19790a = i;
            Assertions.m25714a(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
            this.f19792c = fArr;
            this.f19793d = fArr2;
            this.f19791b = i2;
        }

        /* renamed from: a */
        public int m25046a() {
            return this.f19792c.length / 3;
        }
    }

    public Projection(Mesh mesh, int i) {
        this(mesh, mesh, i);
    }

    /* renamed from: a */
    public static Projection m25049a(int i) {
        return m25050a(50.0f, 36, 72, 180.0f, 360.0f, i);
    }

    public Projection(Mesh mesh, Mesh mesh2, int i) {
        this.f19785a = mesh;
        this.f19786b = mesh2;
        this.f19787c = i;
        this.f19788d = mesh == mesh2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0104, code lost:
        if (r3 == 1) goto L43;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.video.spherical.Projection m25050a(float r29, int r30, int r31, float r32, float r33, int r34) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.video.spherical.Projection.m25050a(float, int, int, float, float, int):com.google.android.exoplayer2.video.spherical.Projection");
    }
}
