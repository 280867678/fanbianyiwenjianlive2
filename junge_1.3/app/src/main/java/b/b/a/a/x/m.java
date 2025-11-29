package b.b.a.a.x;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class m {
    @Deprecated

    /* renamed from: a  reason: collision with root package name */
    public float f2380a;
    @Deprecated

    /* renamed from: b  reason: collision with root package name */
    public float f2381b;
    @Deprecated

    /* renamed from: c  reason: collision with root package name */
    public float f2382c;
    @Deprecated

    /* renamed from: d  reason: collision with root package name */
    public float f2383d;
    @Deprecated

    /* renamed from: e  reason: collision with root package name */
    public float f2384e;
    @Deprecated

    /* renamed from: f  reason: collision with root package name */
    public float f2385f;

    /* renamed from: g  reason: collision with root package name */
    public final List<e> f2386g = new ArrayList();
    public final List<f> h = new ArrayList();

    /* loaded from: classes.dex */
    public static class a extends f {

        /* renamed from: b  reason: collision with root package name */
        public final c f2387b;

        public a(c cVar) {
            this.f2387b = cVar;
        }

        @Override // b.b.a.a.x.m.f
        public void a(Matrix matrix, b.b.a.a.w.a aVar, int i, Canvas canvas) {
            c cVar = this.f2387b;
            float f2 = cVar.f2395f;
            float f3 = cVar.f2396g;
            c cVar2 = this.f2387b;
            RectF rectF = new RectF(cVar2.f2391b, cVar2.f2392c, cVar2.f2393d, cVar2.f2394e);
            int[] iArr = b.b.a.a.w.a.k;
            boolean z = f3 < 0.0f;
            Path path = aVar.f2338g;
            if (z) {
                iArr[0] = 0;
                iArr[1] = aVar.f2337f;
                iArr[2] = aVar.f2336e;
                iArr[3] = aVar.f2335d;
            } else {
                path.rewind();
                path.moveTo(rectF.centerX(), rectF.centerY());
                path.arcTo(rectF, f2, f3);
                path.close();
                float f4 = -i;
                rectF.inset(f4, f4);
                iArr[0] = 0;
                iArr[1] = aVar.f2335d;
                iArr[2] = aVar.f2336e;
                iArr[3] = aVar.f2337f;
            }
            float width = rectF.width() / 2.0f;
            if (width > 0.0f) {
                float f5 = 1.0f - (i / width);
                float[] fArr = b.b.a.a.w.a.l;
                fArr[1] = f5;
                fArr[2] = ((1.0f - f5) / 2.0f) + f5;
                aVar.f2333b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), width, iArr, fArr, Shader.TileMode.CLAMP));
                canvas.save();
                canvas.concat(matrix);
                if (!z) {
                    canvas.clipPath(path, Region.Op.DIFFERENCE);
                    canvas.drawPath(path, aVar.h);
                }
                canvas.drawArc(rectF, f2, f3, true, aVar.f2333b);
                canvas.restore();
            }
        }
    }

    /* loaded from: classes.dex */
    public static class b extends f {

        /* renamed from: b  reason: collision with root package name */
        public final d f2388b;

        /* renamed from: c  reason: collision with root package name */
        public final float f2389c;

        /* renamed from: d  reason: collision with root package name */
        public final float f2390d;

        public b(d dVar, float f2, float f3) {
            this.f2388b = dVar;
            this.f2389c = f2;
            this.f2390d = f3;
        }

        @Override // b.b.a.a.x.m.f
        public void a(Matrix matrix, b.b.a.a.w.a aVar, int i, Canvas canvas) {
            d dVar = this.f2388b;
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(dVar.f2398c - this.f2390d, dVar.f2397b - this.f2389c), 0.0f);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.preTranslate(this.f2389c, this.f2390d);
            matrix2.preRotate(b());
            aVar.getClass();
            rectF.bottom += i;
            rectF.offset(0.0f, -i);
            int[] iArr = b.b.a.a.w.a.i;
            iArr[0] = aVar.f2337f;
            iArr[1] = aVar.f2336e;
            iArr[2] = aVar.f2335d;
            Paint paint = aVar.f2334c;
            float f2 = rectF.left;
            paint.setShader(new LinearGradient(f2, rectF.top, f2, rectF.bottom, iArr, b.b.a.a.w.a.j, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix2);
            canvas.drawRect(rectF, aVar.f2334c);
            canvas.restore();
        }

        public float b() {
            d dVar = this.f2388b;
            return (float) Math.toDegrees(Math.atan((dVar.f2398c - this.f2390d) / (dVar.f2397b - this.f2389c)));
        }
    }

    /* loaded from: classes.dex */
    public static class c extends e {
        public static final RectF h = new RectF();
        @Deprecated

        /* renamed from: b  reason: collision with root package name */
        public float f2391b;
        @Deprecated

        /* renamed from: c  reason: collision with root package name */
        public float f2392c;
        @Deprecated

        /* renamed from: d  reason: collision with root package name */
        public float f2393d;
        @Deprecated

        /* renamed from: e  reason: collision with root package name */
        public float f2394e;
        @Deprecated

        /* renamed from: f  reason: collision with root package name */
        public float f2395f;
        @Deprecated

        /* renamed from: g  reason: collision with root package name */
        public float f2396g;

        public c(float f2, float f3, float f4, float f5) {
            this.f2391b = f2;
            this.f2392c = f3;
            this.f2393d = f4;
            this.f2394e = f5;
        }

        @Override // b.b.a.a.x.m.e
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f2399a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = h;
            rectF.set(this.f2391b, this.f2392c, this.f2393d, this.f2394e);
            path.arcTo(rectF, this.f2395f, this.f2396g, false);
            path.transform(matrix);
        }
    }

    /* loaded from: classes.dex */
    public static class d extends e {

        /* renamed from: b  reason: collision with root package name */
        public float f2397b;

        /* renamed from: c  reason: collision with root package name */
        public float f2398c;

        @Override // b.b.a.a.x.m.e
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f2399a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f2397b, this.f2398c);
            path.transform(matrix);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class e {

        /* renamed from: a  reason: collision with root package name */
        public final Matrix f2399a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    /* loaded from: classes.dex */
    public static abstract class f {

        /* renamed from: a  reason: collision with root package name */
        public static final Matrix f2400a = new Matrix();

        public abstract void a(Matrix matrix, b.b.a.a.w.a aVar, int i, Canvas canvas);
    }

    public m() {
        e(0.0f, 0.0f, 270.0f, 0.0f);
    }

    public void a(float f2, float f3, float f4, float f5, float f6, float f7) {
        c cVar = new c(f2, f3, f4, f5);
        cVar.f2395f = f6;
        cVar.f2396g = f7;
        this.f2386g.add(cVar);
        a aVar = new a(cVar);
        float f8 = f6 + f7;
        boolean z = f7 < 0.0f;
        if (z) {
            f6 = (f6 + 180.0f) % 360.0f;
        }
        float f9 = z ? (180.0f + f8) % 360.0f : f8;
        b(f6);
        this.h.add(aVar);
        this.f2384e = f9;
        double d2 = f8;
        this.f2382c = (((f4 - f2) / 2.0f) * ((float) Math.cos(Math.toRadians(d2)))) + ((f2 + f4) * 0.5f);
        this.f2383d = (((f5 - f3) / 2.0f) * ((float) Math.sin(Math.toRadians(d2)))) + ((f3 + f5) * 0.5f);
    }

    public final void b(float f2) {
        float f3 = this.f2384e;
        if (f3 != f2) {
            float f4 = ((f2 - f3) + 360.0f) % 360.0f;
            if (f4 <= 180.0f) {
                float f5 = this.f2382c;
                float f6 = this.f2383d;
                c cVar = new c(f5, f6, f5, f6);
                cVar.f2395f = this.f2384e;
                cVar.f2396g = f4;
                this.h.add(new a(cVar));
                this.f2384e = f2;
            }
        }
    }

    public void c(Matrix matrix, Path path) {
        int size = this.f2386g.size();
        for (int i = 0; i < size; i++) {
            this.f2386g.get(i).a(matrix, path);
        }
    }

    public void d(float f2, float f3) {
        d dVar = new d();
        dVar.f2397b = f2;
        dVar.f2398c = f3;
        this.f2386g.add(dVar);
        b bVar = new b(dVar, this.f2382c, this.f2383d);
        b(bVar.b() + 270.0f);
        this.h.add(bVar);
        this.f2384e = bVar.b() + 270.0f;
        this.f2382c = f2;
        this.f2383d = f3;
    }

    public void e(float f2, float f3, float f4, float f5) {
        this.f2380a = f2;
        this.f2381b = f3;
        this.f2382c = f2;
        this.f2383d = f3;
        this.f2384e = f4;
        this.f2385f = (f4 + f5) % 360.0f;
        this.f2386g.clear();
        this.h.clear();
    }
}
