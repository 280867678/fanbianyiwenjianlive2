package tencent.p559r8;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Objects;
import tencent.p559r8.C5082o;
import tencent.p559r8.MaterialShapeDrawable;

/* renamed from: tencent.r8.m */
/* loaded from: classes.dex */
public class ShapeAppearancePathProvider {

    /* renamed from: a */
    public final C5082o[] f19687a = new C5082o[4];

    /* renamed from: b */
    public final Matrix[] f19688b = new Matrix[4];

    /* renamed from: c */
    public final Matrix[] f19689c = new Matrix[4];

    /* renamed from: d */
    public final PointF f19690d = new PointF();

    /* renamed from: e */
    public final Path f19691e = new Path();

    /* renamed from: f */
    public final Path f19692f = new Path();

    /* renamed from: g */
    public final C5082o f19693g = new C5082o();

    /* renamed from: h */
    public final float[] f19694h = new float[2];

    /* renamed from: i */
    public final float[] f19695i = new float[2];

    /* renamed from: j */
    public final Path f19696j = new Path();

    /* renamed from: k */
    public final Path f19697k = new Path();

    /* renamed from: l */
    public boolean f19698l = true;

    /* compiled from: ShapeAppearancePathProvider.java */
    /* renamed from: tencent.r8.m$a */
    /* loaded from: classes.dex */
    public static class C5080a {

        /* renamed from: a */
        public static final ShapeAppearancePathProvider f19699a = new ShapeAppearancePathProvider();
    }

    /* compiled from: ShapeAppearancePathProvider.java */
    /* renamed from: tencent.r8.m$b */
    /* loaded from: classes.dex */
    public interface AbstractC5081b {
    }

    public ShapeAppearancePathProvider() {
        for (int i = 0; i < 4; i++) {
            this.f19687a[i] = new C5082o();
            this.f19688b[i] = new Matrix();
            this.f19689c[i] = new Matrix();
        }
    }

    /* renamed from: a */
    public void m3837a(ShapeAppearanceModel lVar, float f, RectF rectF, Path path) {
        m3836b(lVar, f, rectF, null, path);
    }

    /* renamed from: b */
    public void m3836b(ShapeAppearanceModel lVar, float f, RectF rectF, AbstractC5081b bVar, Path path) {
        float[] fArr;
        EdgeTreatment fVar;
        char c;
        CornerSize cVar;
        CornerTreatment dVar;
        path.rewind();
        this.f19691e.rewind();
        this.f19692f.rewind();
        this.f19692f.addRect(rectF, Path.Direction.CW);
        int i = 0;
        while (i < 4) {
            if (i == 1) {
                cVar = lVar.f19669g;
            } else if (i == 2) {
                cVar = lVar.f19670h;
            } else if (i != 3) {
                cVar = lVar.f19668f;
            } else {
                cVar = lVar.f19667e;
            }
            if (i == 1) {
                dVar = lVar.f19665c;
            } else if (i == 2) {
                dVar = lVar.f19666d;
            } else if (i != 3) {
                dVar = lVar.f19664b;
            } else {
                dVar = lVar.f19663a;
            }
            C5082o oVar = this.f19687a[i];
            Objects.requireNonNull(dVar);
            dVar.mo3850a(oVar, 90.0f, f, cVar.mo3851a(rectF));
            int i2 = i + 1;
            float f2 = i2 * 90;
            this.f19688b[i].reset();
            PointF pointF = this.f19690d;
            if (i == 1) {
                pointF.set(rectF.right, rectF.bottom);
            } else if (i == 2) {
                pointF.set(rectF.left, rectF.bottom);
            } else if (i != 3) {
                pointF.set(rectF.right, rectF.top);
            } else {
                pointF.set(rectF.left, rectF.top);
            }
            Matrix matrix = this.f19688b[i];
            PointF pointF2 = this.f19690d;
            matrix.setTranslate(pointF2.x, pointF2.y);
            this.f19688b[i].preRotate(f2);
            float[] fArr2 = this.f19694h;
            C5082o[] oVarArr = this.f19687a;
            fArr2[0] = oVarArr[i].f19704c;
            fArr2[1] = oVarArr[i].f19705d;
            this.f19688b[i].mapPoints(fArr2);
            this.f19689c[i].reset();
            Matrix matrix2 = this.f19689c[i];
            float[] fArr3 = this.f19694h;
            matrix2.setTranslate(fArr3[0], fArr3[1]);
            this.f19689c[i].preRotate(f2);
            i = i2;
        }
        int i3 = 0;
        while (i3 < 4) {
            float[] fArr4 = this.f19694h;
            C5082o[] oVarArr2 = this.f19687a;
            fArr4[0] = oVarArr2[i3].f19702a;
            fArr4[1] = oVarArr2[i3].f19703b;
            this.f19688b[i3].mapPoints(fArr4);
            if (i3 == 0) {
                float[] fArr5 = this.f19694h;
                path.moveTo(fArr5[0], fArr5[1]);
            } else {
                float[] fArr6 = this.f19694h;
                path.lineTo(fArr6[0], fArr6[1]);
            }
            this.f19687a[i3].m3832c(this.f19688b[i3], path);
            if (bVar != null) {
                C5082o oVar2 = this.f19687a[i3];
                Matrix matrix3 = this.f19688b[i3];
                MaterialShapeDrawable.C5076a aVar = (MaterialShapeDrawable.C5076a) bVar;
                BitSet bitSet = MaterialShapeDrawable.this.f19618d;
                Objects.requireNonNull(oVar2);
                bitSet.set(i3, false);
                C5082o.AbstractC5088f[] fVarArr = MaterialShapeDrawable.this.f19616b;
                oVar2.m3833b(oVar2.f19707f);
                fVarArr[i3] = new ShapePath(oVar2, new ArrayList(oVar2.f19709h), new Matrix(matrix3));
            }
            int i4 = i3 + 1;
            int i5 = i4 % 4;
            float[] fArr7 = this.f19694h;
            C5082o[] oVarArr3 = this.f19687a;
            fArr7[0] = oVarArr3[i3].f19704c;
            fArr7[1] = oVarArr3[i3].f19705d;
            this.f19688b[i3].mapPoints(fArr7);
            float[] fArr8 = this.f19695i;
            C5082o[] oVarArr4 = this.f19687a;
            fArr8[0] = oVarArr4[i5].f19702a;
            fArr8[1] = oVarArr4[i5].f19703b;
            this.f19688b[i5].mapPoints(fArr8);
            float f3 = this.f19694h[0];
            float[] fArr9 = this.f19695i;
            float max = Math.max(((float) Math.hypot(f3 - fArr9[0], fArr[1] - fArr9[1])) - 0.001f, 0.0f);
            float[] fArr10 = this.f19694h;
            C5082o[] oVarArr5 = this.f19687a;
            fArr10[0] = oVarArr5[i3].f19704c;
            fArr10[1] = oVarArr5[i3].f19705d;
            this.f19688b[i3].mapPoints(fArr10);
            float abs = (i3 == 1 || i3 == 3) ? Math.abs(rectF.centerX() - this.f19694h[0]) : Math.abs(rectF.centerY() - this.f19694h[1]);
            this.f19693g.m3830e(0.0f, 0.0f);
            if (i3 == 1) {
                c = 3;
                fVar = lVar.f19673k;
            } else if (i3 != 2) {
                c = 3;
                if (i3 != 3) {
                    fVar = lVar.f19672j;
                } else {
                    fVar = lVar.f19671i;
                }
            } else {
                c = 3;
                fVar = lVar.f19674l;
            }
            fVar.mo116b(max, abs, f, this.f19693g);
            this.f19696j.reset();
            this.f19693g.m3832c(this.f19689c[i3], this.f19696j);
            if (!this.f19698l || (!fVar.mo3852a() && !m3835c(this.f19696j, i3) && !m3835c(this.f19696j, i5))) {
                this.f19693g.m3832c(this.f19689c[i3], path);
            } else {
                Path path2 = this.f19696j;
                path2.op(path2, this.f19692f, Path.Op.DIFFERENCE);
                float[] fArr11 = this.f19694h;
                C5082o oVar3 = this.f19693g;
                fArr11[0] = oVar3.f19702a;
                fArr11[1] = oVar3.f19703b;
                this.f19689c[i3].mapPoints(fArr11);
                Path path3 = this.f19691e;
                float[] fArr12 = this.f19694h;
                path3.moveTo(fArr12[0], fArr12[1]);
                this.f19693g.m3832c(this.f19689c[i3], this.f19691e);
            }
            if (bVar != null) {
                C5082o oVar4 = this.f19693g;
                Matrix matrix4 = this.f19689c[i3];
                MaterialShapeDrawable.C5076a aVar2 = (MaterialShapeDrawable.C5076a) bVar;
                Objects.requireNonNull(oVar4);
                MaterialShapeDrawable.this.f19618d.set(i3 + 4, false);
                C5082o.AbstractC5088f[] fVarArr2 = MaterialShapeDrawable.this.f19617c;
                oVar4.m3833b(oVar4.f19707f);
                fVarArr2[i3] = new ShapePath(oVar4, new ArrayList(oVar4.f19709h), new Matrix(matrix4));
            }
            i3 = i4;
        }
        path.close();
        this.f19691e.close();
        if (!this.f19691e.isEmpty()) {
            path.op(this.f19691e, Path.Op.UNION);
        }
    }

    /* renamed from: c */
    public final boolean m3835c(Path path, int i) {
        this.f19697k.reset();
        this.f19687a[i].m3832c(this.f19688b[i], this.f19697k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f19697k.computeBounds(rectF, true);
        path.op(this.f19697k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }
}
