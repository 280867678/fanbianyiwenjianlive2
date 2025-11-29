package tencent.p559r8;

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
import java.util.Objects;
import tencent.p528q8.ShadowRenderer;

/* compiled from: ShapePath.java */
/* renamed from: tencent.r8.o */
/* loaded from: classes.dex */
public class C5082o {
    @Deprecated

    /* renamed from: a */
    public float f19702a;
    @Deprecated

    /* renamed from: b */
    public float f19703b;
    @Deprecated

    /* renamed from: c */
    public float f19704c;
    @Deprecated

    /* renamed from: d */
    public float f19705d;
    @Deprecated

    /* renamed from: e */
    public float f19706e;
    @Deprecated

    /* renamed from: f */
    public float f19707f;

    /* renamed from: g */
    public final List<AbstractC5087e> f19708g = new ArrayList();

    /* renamed from: h */
    public final List<AbstractC5088f> f19709h = new ArrayList();

    /* compiled from: ShapePath.java */
    /* renamed from: tencent.r8.o$a */
    /* loaded from: classes.dex */
    public static class C5083a extends AbstractC5088f {

        /* renamed from: b */
        public final C5085c f19710b;

        public C5083a(C5085c cVar) {
            this.f19710b = cVar;
        }

        @Override // tencent.p559r8.C5082o.AbstractC5088f
        /* renamed from: a */
        public void mo3826a(Matrix matrix, ShadowRenderer aVar, int i, Canvas canvas) {
            C5085c cVar = this.f19710b;
            float f = cVar.f19719f;
            float f2 = cVar.f19720g;
            C5085c cVar2 = this.f19710b;
            RectF rectF = new RectF(cVar2.f19715b, cVar2.f19716c, cVar2.f19717d, cVar2.f19718e);
            boolean z = f2 < 0.0f;
            Path path = aVar.f17764g;
            if (z) {
                int[] iArr = ShadowRenderer.f17756k;
                iArr[0] = 0;
                iArr[1] = aVar.f17763f;
                iArr[2] = aVar.f17762e;
                iArr[3] = aVar.f17761d;
            } else {
                path.rewind();
                path.moveTo(rectF.centerX(), rectF.centerY());
                path.arcTo(rectF, f, f2);
                path.close();
                float f3 = -i;
                rectF.inset(f3, f3);
                int[] iArr2 = ShadowRenderer.f17756k;
                iArr2[0] = 0;
                iArr2[1] = aVar.f17761d;
                iArr2[2] = aVar.f17762e;
                iArr2[3] = aVar.f17763f;
            }
            float width = rectF.width() / 2.0f;
            if (width > 0.0f) {
                float f4 = 1.0f - (i / width);
                float[] fArr = ShadowRenderer.f17757l;
                fArr[1] = f4;
                fArr[2] = ((1.0f - f4) / 2.0f) + f4;
                aVar.f17759b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), width, ShadowRenderer.f17756k, fArr, Shader.TileMode.CLAMP));
                canvas.save();
                canvas.concat(matrix);
                canvas.scale(1.0f, rectF.height() / rectF.width());
                if (!z) {
                    canvas.clipPath(path, Region.Op.DIFFERENCE);
                    canvas.drawPath(path, aVar.f17765h);
                }
                canvas.drawArc(rectF, f, f2, true, aVar.f17759b);
                canvas.restore();
            }
        }
    }

    /* compiled from: ShapePath.java */
    /* renamed from: tencent.r8.o$b */
    /* loaded from: classes.dex */
    public static class C5084b extends AbstractC5088f {

        /* renamed from: b */
        public final C5086d f19711b;

        /* renamed from: c */
        public final float f19712c;

        /* renamed from: d */
        public final float f19713d;

        public C5084b(C5086d dVar, float f, float f2) {
            this.f19711b = dVar;
            this.f19712c = f;
            this.f19713d = f2;
        }

        @Override // tencent.p559r8.C5082o.AbstractC5088f
        /* renamed from: a */
        public void mo3826a(Matrix matrix, ShadowRenderer aVar, int i, Canvas canvas) {
            C5086d dVar = this.f19711b;
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(dVar.f19722c - this.f19713d, dVar.f19721b - this.f19712c), 0.0f);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.preTranslate(this.f19712c, this.f19713d);
            matrix2.preRotate(m3828b());
            Objects.requireNonNull(aVar);
            rectF.bottom += i;
            rectF.offset(0.0f, -i);
            int[] iArr = ShadowRenderer.f17754i;
            iArr[0] = aVar.f17763f;
            iArr[1] = aVar.f17762e;
            iArr[2] = aVar.f17761d;
            Paint paint = aVar.f17760c;
            float f = rectF.left;
            paint.setShader(new LinearGradient(f, rectF.top, f, rectF.bottom, iArr, ShadowRenderer.f17755j, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix2);
            canvas.drawRect(rectF, aVar.f17760c);
            canvas.restore();
        }

        /* renamed from: b */
        public float m3828b() {
            C5086d dVar = this.f19711b;
            return (float) Math.toDegrees(Math.atan((dVar.f19722c - this.f19713d) / (dVar.f19721b - this.f19712c)));
        }
    }

    /* compiled from: ShapePath.java */
    /* renamed from: tencent.r8.o$c */
    /* loaded from: classes.dex */
    public static class C5085c extends AbstractC5087e {

        /* renamed from: h */
        public static final RectF f19714h = new RectF();
        @Deprecated

        /* renamed from: b */
        public float f19715b;
        @Deprecated

        /* renamed from: c */
        public float f19716c;
        @Deprecated

        /* renamed from: d */
        public float f19717d;
        @Deprecated

        /* renamed from: e */
        public float f19718e;
        @Deprecated

        /* renamed from: f */
        public float f19719f;
        @Deprecated

        /* renamed from: g */
        public float f19720g;

        public C5085c(float f, float f2, float f3, float f4) {
            this.f19715b = f;
            this.f19716c = f2;
            this.f19717d = f3;
            this.f19718e = f4;
        }

        @Override // tencent.p559r8.C5082o.AbstractC5087e
        /* renamed from: a */
        public void mo3827a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f19723a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f19714h;
            rectF.set(this.f19715b, this.f19716c, this.f19717d, this.f19718e);
            path.arcTo(rectF, this.f19719f, this.f19720g, false);
            path.transform(matrix);
        }
    }

    /* compiled from: ShapePath.java */
    /* renamed from: tencent.r8.o$d */
    /* loaded from: classes.dex */
    public static class C5086d extends AbstractC5087e {

        /* renamed from: b */
        public float f19721b;

        /* renamed from: c */
        public float f19722c;

        @Override // tencent.p559r8.C5082o.AbstractC5087e
        /* renamed from: a */
        public void mo3827a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f19723a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f19721b, this.f19722c);
            path.transform(matrix);
        }
    }

    /* compiled from: ShapePath.java */
    /* renamed from: tencent.r8.o$e */
    /* loaded from: classes.dex */
    public static abstract class AbstractC5087e {

        /* renamed from: a */
        public final Matrix f19723a = new Matrix();

        /* renamed from: a */
        public abstract void mo3827a(Matrix matrix, Path path);
    }

    /* compiled from: ShapePath.java */
    /* renamed from: tencent.r8.o$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC5088f {

        /* renamed from: a */
        public static final Matrix f19724a = new Matrix();

        /* renamed from: a */
        public abstract void mo3826a(Matrix matrix, ShadowRenderer aVar, int i, Canvas canvas);
    }

    public C5082o() {
        m3830e(0.0f, 0.0f);
    }

    /* renamed from: a */
    public void m3834a(float f, float f2, float f3, float f4, float f5, float f6) {
        C5085c cVar = new C5085c(f, f2, f3, f4);
        cVar.f19719f = f5;
        cVar.f19720g = f6;
        this.f19708g.add(cVar);
        C5083a aVar = new C5083a(cVar);
        float f7 = f5 + f6;
        boolean z = f6 < 0.0f;
        if (z) {
            f5 = (f5 + 180.0f) % 360.0f;
        }
        float f8 = z ? (180.0f + f7) % 360.0f : f7;
        m3833b(f5);
        this.f19709h.add(aVar);
        this.f19706e = f8;
        double d = f7;
        this.f19704c = (((f3 - f) / 2.0f) * ((float) Math.cos(Math.toRadians(d)))) + ((f + f3) * 0.5f);
        this.f19705d = (((f4 - f2) / 2.0f) * ((float) Math.sin(Math.toRadians(d)))) + ((f2 + f4) * 0.5f);
    }

    /* renamed from: b */
    public final void m3833b(float f) {
        float f2 = this.f19706e;
        if (f2 != f) {
            float f3 = ((f - f2) + 360.0f) % 360.0f;
            if (f3 <= 180.0f) {
                float f4 = this.f19704c;
                float f5 = this.f19705d;
                C5085c cVar = new C5085c(f4, f5, f4, f5);
                cVar.f19719f = this.f19706e;
                cVar.f19720g = f3;
                this.f19709h.add(new C5083a(cVar));
                this.f19706e = f;
            }
        }
    }

    /* renamed from: c */
    public void m3832c(Matrix matrix, Path path) {
        int size = this.f19708g.size();
        for (int i = 0; i < size; i++) {
            this.f19708g.get(i).mo3827a(matrix, path);
        }
    }

    /* renamed from: d */
    public void m3831d(float f, float f2) {
        C5086d dVar = new C5086d();
        dVar.f19721b = f;
        dVar.f19722c = f2;
        this.f19708g.add(dVar);
        C5084b bVar = new C5084b(dVar, this.f19704c, this.f19705d);
        m3833b(bVar.m3828b() + 270.0f);
        this.f19709h.add(bVar);
        this.f19706e = bVar.m3828b() + 270.0f;
        this.f19704c = f;
        this.f19705d = f2;
    }

    /* renamed from: e */
    public void m3830e(float f, float f2) {
        m3829f(f, f2, 270.0f, 0.0f);
    }

    /* renamed from: f */
    public void m3829f(float f, float f2, float f3, float f4) {
        this.f19702a = f;
        this.f19703b = f2;
        this.f19704c = f;
        this.f19705d = f2;
        this.f19706e = f3;
        this.f19707f = (f3 + f4) % 360.0f;
        this.f19708g.clear();
        this.f19709h.clear();
    }
}
