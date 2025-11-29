package com.google.android.material.i;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.google.android.material.internal.Experimental;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ShapePath.java */
@Experimental("The shapes API is currently experimental and subject to change")
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public float f6879a;

    /* renamed from: b  reason: collision with root package name */
    public float f6880b;

    /* renamed from: c  reason: collision with root package name */
    public float f6881c;

    /* renamed from: d  reason: collision with root package name */
    public float f6882d;
    private final List<c> e = new ArrayList();

    /* compiled from: ShapePath.java */
    /* loaded from: classes.dex */
    public static class a extends c {
        private static final RectF h = new RectF();

        /* renamed from: b  reason: collision with root package name */
        public float f6883b;

        /* renamed from: c  reason: collision with root package name */
        public float f6884c;

        /* renamed from: d  reason: collision with root package name */
        public float f6885d;
        public float e;
        public float f;
        public float g;

        public a(float f, float f2, float f3, float f4) {
            this.f6883b = f;
            this.f6884c = f2;
            this.f6885d = f3;
            this.e = f4;
        }

        @Override // com.google.android.material.i.g.c
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f6888a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            h.set(this.f6883b, this.f6884c, this.f6885d, this.e);
            path.arcTo(h, this.f, this.g, false);
            path.transform(matrix);
        }
    }

    /* compiled from: ShapePath.java */
    /* loaded from: classes.dex */
    public static class b extends c {

        /* renamed from: b  reason: collision with root package name */
        private float f6886b;

        /* renamed from: c  reason: collision with root package name */
        private float f6887c;

        @Override // com.google.android.material.i.g.c
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f6888a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f6886b, this.f6887c);
            path.transform(matrix);
        }
    }

    /* compiled from: ShapePath.java */
    /* loaded from: classes.dex */
    public static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        protected final Matrix f6888a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    /* compiled from: ShapePath.java */
    /* loaded from: classes.dex */
    public static class d extends c {

        /* renamed from: b  reason: collision with root package name */
        public float f6889b;

        /* renamed from: c  reason: collision with root package name */
        public float f6890c;

        /* renamed from: d  reason: collision with root package name */
        public float f6891d;
        public float e;

        @Override // com.google.android.material.i.g.c
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f6888a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.quadTo(this.f6889b, this.f6890c, this.f6891d, this.e);
            path.transform(matrix);
        }
    }

    public g() {
        b(0.0f, 0.0f);
    }

    public void a(float f, float f2) {
        b bVar = new b();
        bVar.f6886b = f;
        bVar.f6887c = f2;
        this.e.add(bVar);
        this.f6881c = f;
        this.f6882d = f2;
    }

    public void b(float f, float f2) {
        this.f6879a = f;
        this.f6880b = f2;
        this.f6881c = f;
        this.f6882d = f2;
        this.e.clear();
    }

    public g(float f, float f2) {
        b(f, f2);
    }

    public void a(float f, float f2, float f3, float f4) {
        d dVar = new d();
        dVar.f6889b = f;
        dVar.f6890c = f2;
        dVar.f6891d = f3;
        dVar.e = f4;
        this.e.add(dVar);
        this.f6881c = f3;
        this.f6882d = f4;
    }

    public void a(float f, float f2, float f3, float f4, float f5, float f6) {
        a aVar = new a(f, f2, f3, f4);
        aVar.f = f5;
        aVar.g = f6;
        this.e.add(aVar);
        double d2 = f5 + f6;
        this.f6881c = ((f + f3) * 0.5f) + (((f3 - f) / 2.0f) * ((float) Math.cos(Math.toRadians(d2))));
        this.f6882d = ((f2 + f4) * 0.5f) + (((f4 - f2) / 2.0f) * ((float) Math.sin(Math.toRadians(d2))));
    }

    public void a(Matrix matrix, Path path) {
        int size = this.e.size();
        for (int i = 0; i < size; i++) {
            this.e.get(i).a(matrix, path);
        }
    }
}
