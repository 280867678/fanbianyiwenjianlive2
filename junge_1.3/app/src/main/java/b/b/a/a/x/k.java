package b.b.a.a.x;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;
import b.b.a.a.x.g;
import b.b.a.a.x.m;
import java.util.ArrayList;
import java.util.BitSet;

/* loaded from: classes.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    public final m[] f2371a = new m[4];

    /* renamed from: b  reason: collision with root package name */
    public final Matrix[] f2372b = new Matrix[4];

    /* renamed from: c  reason: collision with root package name */
    public final Matrix[] f2373c = new Matrix[4];

    /* renamed from: d  reason: collision with root package name */
    public final PointF f2374d = new PointF();

    /* renamed from: e  reason: collision with root package name */
    public final Path f2375e = new Path();

    /* renamed from: f  reason: collision with root package name */
    public final Path f2376f = new Path();

    /* renamed from: g  reason: collision with root package name */
    public final m f2377g = new m();
    public final float[] h = new float[2];
    public final float[] i = new float[2];
    public boolean j = true;

    /* loaded from: classes.dex */
    public interface a {
    }

    public k() {
        for (int i = 0; i < 4; i++) {
            this.f2371a[i] = new m();
            this.f2372b[i] = new Matrix();
            this.f2373c[i] = new Matrix();
        }
    }

    public void a(j jVar, float f2, RectF rectF, a aVar, Path path) {
        int i;
        float[] fArr;
        float f3;
        float f4;
        f fVar;
        Path path2;
        Matrix matrix;
        m mVar;
        c cVar;
        d dVar;
        float f5;
        float f6;
        int i2 = Build.VERSION.SDK_INT;
        path.rewind();
        this.f2375e.rewind();
        this.f2376f.rewind();
        this.f2376f.addRect(rectF, Path.Direction.CW);
        int i3 = 0;
        while (true) {
            if (i3 >= 4) {
                break;
            }
            if (i3 == 1) {
                cVar = jVar.f2363g;
            } else if (i3 == 2) {
                cVar = jVar.h;
            } else if (i3 != 3) {
                cVar = jVar.f2362f;
            } else {
                cVar = jVar.f2361e;
            }
            if (i3 == 1) {
                dVar = jVar.f2359c;
            } else if (i3 == 2) {
                dVar = jVar.f2360d;
            } else if (i3 != 3) {
                dVar = jVar.f2358b;
            } else {
                dVar = jVar.f2357a;
            }
            m mVar2 = this.f2371a[i3];
            dVar.getClass();
            dVar.a(mVar2, 90.0f, f2, cVar.a(rectF));
            int i4 = i3 + 1;
            float f7 = i4 * 90;
            this.f2372b[i3].reset();
            PointF pointF = this.f2374d;
            if (i3 == 1) {
                f6 = rectF.right;
            } else if (i3 != 2) {
                f6 = i3 != 3 ? rectF.right : rectF.left;
                f5 = rectF.top;
                pointF.set(f6, f5);
                Matrix matrix2 = this.f2372b[i3];
                PointF pointF2 = this.f2374d;
                matrix2.setTranslate(pointF2.x, pointF2.y);
                this.f2372b[i3].preRotate(f7);
                float[] fArr2 = this.h;
                m[] mVarArr = this.f2371a;
                fArr2[0] = mVarArr[i3].f2382c;
                fArr2[1] = mVarArr[i3].f2383d;
                this.f2372b[i3].mapPoints(fArr2);
                this.f2373c[i3].reset();
                Matrix matrix3 = this.f2373c[i3];
                float[] fArr3 = this.h;
                matrix3.setTranslate(fArr3[0], fArr3[1]);
                this.f2373c[i3].preRotate(f7);
                i3 = i4;
            } else {
                f6 = rectF.left;
            }
            f5 = rectF.bottom;
            pointF.set(f6, f5);
            Matrix matrix22 = this.f2372b[i3];
            PointF pointF22 = this.f2374d;
            matrix22.setTranslate(pointF22.x, pointF22.y);
            this.f2372b[i3].preRotate(f7);
            float[] fArr22 = this.h;
            m[] mVarArr2 = this.f2371a;
            fArr22[0] = mVarArr2[i3].f2382c;
            fArr22[1] = mVarArr2[i3].f2383d;
            this.f2372b[i3].mapPoints(fArr22);
            this.f2373c[i3].reset();
            Matrix matrix32 = this.f2373c[i3];
            float[] fArr32 = this.h;
            matrix32.setTranslate(fArr32[0], fArr32[1]);
            this.f2373c[i3].preRotate(f7);
            i3 = i4;
        }
        int i5 = 0;
        for (i = 4; i5 < i; i = 4) {
            float[] fArr4 = this.h;
            m[] mVarArr3 = this.f2371a;
            fArr4[0] = mVarArr3[i5].f2380a;
            fArr4[1] = mVarArr3[i5].f2381b;
            this.f2372b[i5].mapPoints(fArr4);
            float[] fArr5 = this.h;
            if (i5 == 0) {
                path.moveTo(fArr5[0], fArr5[1]);
            } else {
                path.lineTo(fArr5[0], fArr5[1]);
            }
            this.f2371a[i5].c(this.f2372b[i5], path);
            if (aVar != null) {
                m mVar3 = this.f2371a[i5];
                Matrix matrix4 = this.f2372b[i5];
                g.a aVar2 = (g.a) aVar;
                BitSet bitSet = g.this.f2345e;
                mVar3.getClass();
                bitSet.set(i5, false);
                m.f[] fVarArr = g.this.f2343c;
                mVar3.b(mVar3.f2385f);
                fVarArr[i5] = new l(mVar3, new ArrayList(mVar3.h), matrix4);
            }
            int i6 = i5 + 1;
            int i7 = i6 % 4;
            float[] fArr6 = this.h;
            m[] mVarArr4 = this.f2371a;
            fArr6[0] = mVarArr4[i5].f2382c;
            fArr6[1] = mVarArr4[i5].f2383d;
            this.f2372b[i5].mapPoints(fArr6);
            float[] fArr7 = this.i;
            m[] mVarArr5 = this.f2371a;
            fArr7[0] = mVarArr5[i7].f2380a;
            fArr7[1] = mVarArr5[i7].f2381b;
            this.f2372b[i7].mapPoints(fArr7);
            float f8 = this.h[0];
            float[] fArr8 = this.i;
            float max = Math.max(((float) Math.hypot(f8 - fArr8[0], fArr[1] - fArr8[1])) - 0.001f, 0.0f);
            float[] fArr9 = this.h;
            m[] mVarArr6 = this.f2371a;
            fArr9[0] = mVarArr6[i5].f2382c;
            fArr9[1] = mVarArr6[i5].f2383d;
            this.f2372b[i5].mapPoints(fArr9);
            if (i5 == 1 || i5 == 3) {
                f4 = rectF.centerX();
                f3 = this.h[0];
            } else {
                f4 = rectF.centerY();
                f3 = this.h[1];
            }
            float abs = Math.abs(f4 - f3);
            this.f2377g.e(0.0f, 0.0f, 270.0f, 0.0f);
            if (i5 == 1) {
                fVar = jVar.k;
            } else if (i5 == 2) {
                fVar = jVar.l;
            } else if (i5 != 3) {
                fVar = jVar.j;
            } else {
                fVar = jVar.i;
            }
            fVar.a(max, abs, f2, this.f2377g);
            Path path3 = new Path();
            this.f2377g.c(this.f2373c[i5], path3);
            if (!this.j || i2 < 19 || (!b(path3, i5) && !b(path3, i7))) {
                mVar = this.f2377g;
                matrix = this.f2373c[i5];
                path2 = path;
            } else {
                path3.op(path3, this.f2376f, Path.Op.DIFFERENCE);
                float[] fArr10 = this.h;
                m mVar4 = this.f2377g;
                fArr10[0] = mVar4.f2380a;
                fArr10[1] = mVar4.f2381b;
                this.f2373c[i5].mapPoints(fArr10);
                Path path4 = this.f2375e;
                float[] fArr11 = this.h;
                path4.moveTo(fArr11[0], fArr11[1]);
                mVar = this.f2377g;
                matrix = this.f2373c[i5];
                path2 = this.f2375e;
            }
            mVar.c(matrix, path2);
            if (aVar != null) {
                m mVar5 = this.f2377g;
                Matrix matrix5 = this.f2373c[i5];
                g.a aVar3 = (g.a) aVar;
                mVar5.getClass();
                g.this.f2345e.set(i5 + 4, false);
                m.f[] fVarArr2 = g.this.f2344d;
                mVar5.b(mVar5.f2385f);
                fVarArr2[i5] = new l(mVar5, new ArrayList(mVar5.h), matrix5);
            }
            i5 = i6;
        }
        path.close();
        this.f2375e.close();
        if (i2 >= 19 && !this.f2375e.isEmpty()) {
            path.op(this.f2375e, Path.Op.UNION);
        }
    }

    public final boolean b(Path path, int i) {
        Path path2 = new Path();
        this.f2371a[i].c(this.f2372b[i], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }
}
