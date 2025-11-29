package com.google.android.material.p230i;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.google.android.material.internal.Experimental;
import java.util.ArrayList;
import java.util.List;

@Experimental("The shapes API is currently experimental and subject to change")
/* renamed from: com.google.android.material.i.g */
/* loaded from: classes.dex */
public class ShapePath {

    /* renamed from: a */
    public float f24359a;

    /* renamed from: b */
    public float f24360b;

    /* renamed from: c */
    public float f24361c;

    /* renamed from: d */
    public float f24362d;

    /* renamed from: e */
    private final List<AbstractC4287c> f24363e = new ArrayList();

    /* compiled from: ShapePath.java */
    /* renamed from: com.google.android.material.i.g$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4287c {

        /* renamed from: g */
        protected final Matrix f24373g = new Matrix();

        /* renamed from: a */
        public abstract void mo17379a(Matrix matrix, Path path);
    }

    public ShapePath() {
        m17386a(0.0f, 0.0f);
    }

    public ShapePath(float f, float f2) {
        m17386a(f, f2);
    }

    /* renamed from: a */
    public void m17386a(float f, float f2) {
        this.f24359a = f;
        this.f24360b = f2;
        this.f24361c = f;
        this.f24362d = f2;
        this.f24363e.clear();
    }

    /* renamed from: b */
    public void m17382b(float f, float f2) {
        C4286b bVar = new C4286b();
        bVar.f24371a = f;
        bVar.f24372b = f2;
        this.f24363e.add(bVar);
        this.f24361c = f;
        this.f24362d = f2;
    }

    /* renamed from: a */
    public void m17385a(float f, float f2, float f3, float f4) {
        C4288d dVar = new C4288d();
        dVar.f24374a = f;
        dVar.f24375b = f2;
        dVar.f24376c = f3;
        dVar.f24377d = f4;
        this.f24363e.add(dVar);
        this.f24361c = f3;
        this.f24362d = f4;
    }

    /* renamed from: a */
    public void m17384a(float f, float f2, float f3, float f4, float f5, float f6) {
        C4285a aVar = new C4285a(f, f2, f3, f4);
        aVar.f24369e = f5;
        aVar.f24370f = f6;
        this.f24363e.add(aVar);
        double d = f5 + f6;
        this.f24361c = ((f + f3) * 0.5f) + (((f3 - f) / 2.0f) * ((float) Math.cos(Math.toRadians(d))));
        this.f24362d = ((f2 + f4) * 0.5f) + (((f4 - f2) / 2.0f) * ((float) Math.sin(Math.toRadians(d))));
    }

    /* renamed from: a */
    public void m17383a(Matrix matrix, Path path) {
        int size = this.f24363e.size();
        for (int i = 0; i < size; i++) {
            this.f24363e.get(i).mo17379a(matrix, path);
        }
    }

    /* compiled from: ShapePath.java */
    /* renamed from: com.google.android.material.i.g$b */
    /* loaded from: classes.dex */
    public static class C4286b extends AbstractC4287c {

        /* renamed from: a */
        private float f24371a;

        /* renamed from: b */
        private float f24372b;

        @Override // com.google.android.material.p230i.ShapePath.AbstractC4287c
        /* renamed from: a */
        public void mo17379a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f24373g;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f24371a, this.f24372b);
            path.transform(matrix);
        }
    }

    /* compiled from: ShapePath.java */
    /* renamed from: com.google.android.material.i.g$d */
    /* loaded from: classes.dex */
    public static class C4288d extends AbstractC4287c {

        /* renamed from: a */
        public float f24374a;

        /* renamed from: b */
        public float f24375b;

        /* renamed from: c */
        public float f24376c;

        /* renamed from: d */
        public float f24377d;

        @Override // com.google.android.material.p230i.ShapePath.AbstractC4287c
        /* renamed from: a */
        public void mo17379a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f24373g;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.quadTo(this.f24374a, this.f24375b, this.f24376c, this.f24377d);
            path.transform(matrix);
        }
    }

    /* compiled from: ShapePath.java */
    /* renamed from: com.google.android.material.i.g$a */
    /* loaded from: classes.dex */
    public static class C4285a extends AbstractC4287c {

        /* renamed from: h */
        private static final RectF f24364h = new RectF();

        /* renamed from: a */
        public float f24365a;

        /* renamed from: b */
        public float f24366b;

        /* renamed from: c */
        public float f24367c;

        /* renamed from: d */
        public float f24368d;

        /* renamed from: e */
        public float f24369e;

        /* renamed from: f */
        public float f24370f;

        public C4285a(float f, float f2, float f3, float f4) {
            this.f24365a = f;
            this.f24366b = f2;
            this.f24367c = f3;
            this.f24368d = f4;
        }

        @Override // com.google.android.material.p230i.ShapePath.AbstractC4287c
        /* renamed from: a */
        public void mo17379a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f24373g;
            matrix.invert(matrix2);
            path.transform(matrix2);
            f24364h.set(this.f24365a, this.f24366b, this.f24367c, this.f24368d);
            path.arcTo(f24364h, this.f24369e, this.f24370f, false);
            path.transform(matrix);
        }
    }
}
