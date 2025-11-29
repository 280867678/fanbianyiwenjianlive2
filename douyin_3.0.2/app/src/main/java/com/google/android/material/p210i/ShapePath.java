package com.google.android.material.p210i;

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
    public float f22333a;

    /* renamed from: b */
    public float f22334b;

    /* renamed from: c */
    public float f22335c;

    /* renamed from: d */
    public float f22336d;

    /* renamed from: e */
    private final List<AbstractC3924c> f22337e = new ArrayList();

    /* compiled from: ShapePath.java */
    /* renamed from: com.google.android.material.i.g$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3924c {

        /* renamed from: g */
        protected final Matrix f22347g = new Matrix();

        /* renamed from: a */
        public abstract void mo14794a(Matrix matrix, Path path);
    }

    public ShapePath() {
        m14801a(0.0f, 0.0f);
    }

    public ShapePath(float f, float f2) {
        m14801a(f, f2);
    }

    /* renamed from: a */
    public void m14801a(float f, float f2) {
        this.f22333a = f;
        this.f22334b = f2;
        this.f22335c = f;
        this.f22336d = f2;
        this.f22337e.clear();
    }

    /* renamed from: b */
    public void m14797b(float f, float f2) {
        C3923b bVar = new C3923b();
        bVar.f22345a = f;
        bVar.f22346b = f2;
        this.f22337e.add(bVar);
        this.f22335c = f;
        this.f22336d = f2;
    }

    /* renamed from: a */
    public void m14800a(float f, float f2, float f3, float f4) {
        C3925d dVar = new C3925d();
        dVar.f22348a = f;
        dVar.f22349b = f2;
        dVar.f22350c = f3;
        dVar.f22351d = f4;
        this.f22337e.add(dVar);
        this.f22335c = f3;
        this.f22336d = f4;
    }

    /* renamed from: a */
    public void m14799a(float f, float f2, float f3, float f4, float f5, float f6) {
        C3922a aVar = new C3922a(f, f2, f3, f4);
        aVar.f22343e = f5;
        aVar.f22344f = f6;
        this.f22337e.add(aVar);
        double d = f5 + f6;
        this.f22335c = ((f + f3) * 0.5f) + (((f3 - f) / 2.0f) * ((float) Math.cos(Math.toRadians(d))));
        this.f22336d = ((f2 + f4) * 0.5f) + (((f4 - f2) / 2.0f) * ((float) Math.sin(Math.toRadians(d))));
    }

    /* renamed from: a */
    public void m14798a(Matrix matrix, Path path) {
        int size = this.f22337e.size();
        for (int i = 0; i < size; i++) {
            this.f22337e.get(i).mo14794a(matrix, path);
        }
    }

    /* compiled from: ShapePath.java */
    /* renamed from: com.google.android.material.i.g$b */
    /* loaded from: classes.dex */
    public static class C3923b extends AbstractC3924c {

        /* renamed from: a */
        private float f22345a;

        /* renamed from: b */
        private float f22346b;

        @Override // com.google.android.material.p210i.ShapePath.AbstractC3924c
        /* renamed from: a */
        public void mo14794a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f22347g;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f22345a, this.f22346b);
            path.transform(matrix);
        }
    }

    /* compiled from: ShapePath.java */
    /* renamed from: com.google.android.material.i.g$d */
    /* loaded from: classes.dex */
    public static class C3925d extends AbstractC3924c {

        /* renamed from: a */
        public float f22348a;

        /* renamed from: b */
        public float f22349b;

        /* renamed from: c */
        public float f22350c;

        /* renamed from: d */
        public float f22351d;

        @Override // com.google.android.material.p210i.ShapePath.AbstractC3924c
        /* renamed from: a */
        public void mo14794a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f22347g;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.quadTo(this.f22348a, this.f22349b, this.f22350c, this.f22351d);
            path.transform(matrix);
        }
    }

    /* compiled from: ShapePath.java */
    /* renamed from: com.google.android.material.i.g$a */
    /* loaded from: classes.dex */
    public static class C3922a extends AbstractC3924c {

        /* renamed from: h */
        private static final RectF f22338h = new RectF();

        /* renamed from: a */
        public float f22339a;

        /* renamed from: b */
        public float f22340b;

        /* renamed from: c */
        public float f22341c;

        /* renamed from: d */
        public float f22342d;

        /* renamed from: e */
        public float f22343e;

        /* renamed from: f */
        public float f22344f;

        public C3922a(float f, float f2, float f3, float f4) {
            this.f22339a = f;
            this.f22340b = f2;
            this.f22341c = f3;
            this.f22342d = f4;
        }

        @Override // com.google.android.material.p210i.ShapePath.AbstractC3924c
        /* renamed from: a */
        public void mo14794a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f22347g;
            matrix.invert(matrix2);
            path.transform(matrix2);
            f22338h.set(this.f22339a, this.f22340b, this.f22341c, this.f22342d);
            path.arcTo(f22338h, this.f22343e, this.f22344f, false);
            path.transform(matrix);
        }
    }
}
