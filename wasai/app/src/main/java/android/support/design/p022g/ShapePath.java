package android.support.design.p022g;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.List;

/* renamed from: android.support.design.g.d */
/* loaded from: classes.dex */
public class ShapePath {

    /* renamed from: a */
    public float f964a;

    /* renamed from: b */
    public float f965b;

    /* renamed from: c */
    public float f966c;

    /* renamed from: d */
    public float f967d;

    /* renamed from: e */
    private final List<AbstractC0128c> f968e;

    /* compiled from: ShapePath.java */
    /* renamed from: android.support.design.g.d$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0128c {

        /* renamed from: g */
        protected final Matrix f978g = new Matrix();

        /* renamed from: a */
        public abstract void mo25486a(Matrix matrix, Path path);
    }

    /* renamed from: a */
    public void m25492a(float f, float f2) {
        this.f964a = f;
        this.f965b = f2;
        this.f966c = f;
        this.f967d = f2;
        this.f968e.clear();
    }

    /* renamed from: b */
    public void m25489b(float f, float f2) {
        C0127b bVar = new C0127b();
        bVar.f976a = f;
        bVar.f977b = f2;
        this.f968e.add(bVar);
        this.f966c = f;
        this.f967d = f2;
    }

    /* renamed from: a */
    public void m25491a(float f, float f2, float f3, float f4, float f5, float f6) {
        C0126a aVar = new C0126a(f, f2, f3, f4);
        aVar.f974e = f5;
        aVar.f975f = f6;
        this.f968e.add(aVar);
        double d = f5 + f6;
        this.f966c = ((f + f3) * 0.5f) + (((f3 - f) / 2.0f) * ((float) Math.cos(Math.toRadians(d))));
        this.f967d = ((f2 + f4) * 0.5f) + (((f4 - f2) / 2.0f) * ((float) Math.sin(Math.toRadians(d))));
    }

    /* renamed from: a */
    public void m25490a(Matrix matrix, Path path) {
        int size = this.f968e.size();
        for (int i = 0; i < size; i++) {
            this.f968e.get(i).mo25486a(matrix, path);
        }
    }

    /* compiled from: ShapePath.java */
    /* renamed from: android.support.design.g.d$b */
    /* loaded from: classes.dex */
    public static class C0127b extends AbstractC0128c {

        /* renamed from: a */
        private float f976a;

        /* renamed from: b */
        private float f977b;

        @Override // android.support.design.p022g.ShapePath.AbstractC0128c
        /* renamed from: a */
        public void mo25486a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f978g;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f976a, this.f977b);
            path.transform(matrix);
        }
    }

    /* compiled from: ShapePath.java */
    /* renamed from: android.support.design.g.d$a */
    /* loaded from: classes.dex */
    public static class C0126a extends AbstractC0128c {

        /* renamed from: h */
        private static final RectF f969h = new RectF();

        /* renamed from: a */
        public float f970a;

        /* renamed from: b */
        public float f971b;

        /* renamed from: c */
        public float f972c;

        /* renamed from: d */
        public float f973d;

        /* renamed from: e */
        public float f974e;

        /* renamed from: f */
        public float f975f;

        public C0126a(float f, float f2, float f3, float f4) {
            this.f970a = f;
            this.f971b = f2;
            this.f972c = f3;
            this.f973d = f4;
        }

        @Override // android.support.design.p022g.ShapePath.AbstractC0128c
        /* renamed from: a */
        public void mo25486a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f978g;
            matrix.invert(matrix2);
            path.transform(matrix2);
            f969h.set(this.f970a, this.f971b, this.f972c, this.f973d);
            path.arcTo(f969h, this.f974e, this.f975f, false);
            path.transform(matrix);
        }
    }
}
