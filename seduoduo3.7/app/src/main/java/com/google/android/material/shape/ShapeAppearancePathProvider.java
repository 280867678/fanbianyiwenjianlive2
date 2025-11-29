package com.google.android.material.shape;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;

/* loaded from: classes.dex */
public class ShapeAppearancePathProvider {

    /* renamed from: a */
    public final ShapePath[] f23445a = new ShapePath[4];

    /* renamed from: b */
    public final Matrix[] f23446b = new Matrix[4];

    /* renamed from: c */
    public final Matrix[] f23447c = new Matrix[4];

    /* renamed from: d */
    public final PointF f23448d = new PointF();

    /* renamed from: e */
    public final Path f23449e = new Path();

    /* renamed from: f */
    public final Path f23450f = new Path();

    /* renamed from: g */
    public final ShapePath f23451g = new ShapePath();

    /* renamed from: h */
    public final float[] f23452h = new float[2];

    /* renamed from: i */
    public final float[] f23453i = new float[2];

    /* renamed from: j */
    public final Path f23454j = new Path();

    /* renamed from: k */
    public final Path f23455k = new Path();

    /* renamed from: l */
    public boolean f23456l = true;

    /* loaded from: classes.dex */
    private static class Lazy {

        /* renamed from: a */
        public static final ShapeAppearancePathProvider f23457a = new ShapeAppearancePathProvider();
    }

    /* loaded from: classes.dex */
    public interface PathListener {
        /* renamed from: a */
        void mo20061a(ShapePath shapePath, Matrix matrix, int i);

        /* renamed from: b */
        void mo20060b(ShapePath shapePath, Matrix matrix, int i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class ShapeAppearancePathSpec {
        @NonNull

        /* renamed from: a */
        public final ShapeAppearanceModel f23458a;
        @NonNull

        /* renamed from: b */
        public final Path f23459b;
        @NonNull

        /* renamed from: c */
        public final RectF f23460c;
        @Nullable

        /* renamed from: d */
        public final PathListener f23461d;

        /* renamed from: e */
        public final float f23462e;

        public ShapeAppearancePathSpec(@NonNull ShapeAppearanceModel shapeAppearanceModel, float f, RectF rectF, @Nullable PathListener pathListener, Path path) {
            this.f23461d = pathListener;
            this.f23458a = shapeAppearanceModel;
            this.f23462e = f;
            this.f23460c = rectF;
            this.f23459b = path;
        }
    }

    public ShapeAppearancePathProvider() {
        for (int i = 0; i < 4; i++) {
            this.f23445a[i] = new ShapePath();
            this.f23446b[i] = new Matrix();
            this.f23447c[i] = new Matrix();
        }
    }

    @NonNull
    @UiThread
    /* renamed from: a */
    public static ShapeAppearancePathProvider m20075a() {
        return Lazy.f23457a;
    }

    /* renamed from: a */
    public final float m20074a(int i) {
        return (i + 1) * 90;
    }

    /* renamed from: b */
    public final void m20066b(int i) {
        this.f23452h[0] = this.f23445a[i].m20046d();
        this.f23452h[1] = this.f23445a[i].m20044e();
        this.f23446b[i].mapPoints(this.f23452h);
        float a = m20074a(i);
        this.f23447c[i].reset();
        Matrix matrix = this.f23447c[i];
        float[] fArr = this.f23452h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f23447c[i].preRotate(a);
    }

    /* renamed from: c */
    public final void m20062c(@NonNull ShapeAppearancePathSpec shapeAppearancePathSpec, int i) {
        m20065b(i, shapeAppearancePathSpec.f23458a).m20214a(this.f23445a[i], 90.0f, shapeAppearancePathSpec.f23462e, shapeAppearancePathSpec.f23460c, m20072a(i, shapeAppearancePathSpec.f23458a));
        float a = m20074a(i);
        this.f23446b[i].reset();
        m20073a(i, shapeAppearancePathSpec.f23460c, this.f23448d);
        Matrix matrix = this.f23446b[i];
        PointF pointF = this.f23448d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f23446b[i].preRotate(a);
    }

    /* renamed from: a */
    public void m20069a(ShapeAppearanceModel shapeAppearanceModel, float f, RectF rectF, @NonNull Path path) {
        m20068a(shapeAppearanceModel, f, rectF, null, path);
    }

    /* renamed from: a */
    public void m20068a(ShapeAppearanceModel shapeAppearanceModel, float f, RectF rectF, PathListener pathListener, @NonNull Path path) {
        path.rewind();
        this.f23449e.rewind();
        this.f23450f.rewind();
        this.f23450f.addRect(rectF, Path.Direction.CW);
        ShapeAppearancePathSpec shapeAppearancePathSpec = new ShapeAppearancePathSpec(shapeAppearanceModel, f, rectF, pathListener, path);
        for (int i = 0; i < 4; i++) {
            m20062c(shapeAppearancePathSpec, i);
            m20066b(i);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            m20067a(shapeAppearancePathSpec, i2);
            m20064b(shapeAppearancePathSpec, i2);
        }
        path.close();
        this.f23449e.close();
        if (Build.VERSION.SDK_INT >= 19 && !this.f23449e.isEmpty()) {
            path.op(this.f23449e, Path.Op.UNION);
        }
    }

    /* renamed from: b */
    public final void m20064b(@NonNull ShapeAppearancePathSpec shapeAppearancePathSpec, int i) {
        int i2 = (i + 1) % 4;
        this.f23452h[0] = this.f23445a[i].m20046d();
        this.f23452h[1] = this.f23445a[i].m20044e();
        this.f23446b[i].mapPoints(this.f23452h);
        this.f23453i[0] = this.f23445a[i2].m20042f();
        this.f23453i[1] = this.f23445a[i2].m20040g();
        this.f23446b[i2].mapPoints(this.f23453i);
        float[] fArr = this.f23452h;
        float f = fArr[0];
        float[] fArr2 = this.f23453i;
        float max = Math.max(((float) Math.hypot(f - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
        float a = m20070a(shapeAppearancePathSpec.f23460c, i);
        this.f23451g.m20049b(0.0f, 0.0f);
        EdgeTreatment c = m20063c(i, shapeAppearancePathSpec.f23458a);
        c.mo20006a(max, a, shapeAppearancePathSpec.f23462e, this.f23451g);
        this.f23454j.reset();
        this.f23451g.m20053a(this.f23447c[i], this.f23454j);
        if (!this.f23456l || Build.VERSION.SDK_INT < 19 || (!c.mo20139a() && !m20071a(this.f23454j, i) && !m20071a(this.f23454j, i2))) {
            this.f23451g.m20053a(this.f23447c[i], shapeAppearancePathSpec.f23459b);
        } else {
            Path path = this.f23454j;
            path.op(path, this.f23450f, Path.Op.DIFFERENCE);
            this.f23452h[0] = this.f23451g.m20042f();
            this.f23452h[1] = this.f23451g.m20040g();
            this.f23447c[i].mapPoints(this.f23452h);
            Path path2 = this.f23449e;
            float[] fArr3 = this.f23452h;
            path2.moveTo(fArr3[0], fArr3[1]);
            this.f23451g.m20053a(this.f23447c[i], this.f23449e);
        }
        PathListener pathListener = shapeAppearancePathSpec.f23461d;
        if (pathListener != null) {
            pathListener.mo20060b(this.f23451g, this.f23447c[i], i);
        }
    }

    /* renamed from: c */
    public final EdgeTreatment m20063c(int i, @NonNull ShapeAppearanceModel shapeAppearanceModel) {
        if (i == 1) {
            return shapeAppearanceModel.m20124b();
        }
        if (i == 2) {
            return shapeAppearanceModel.m20119g();
        }
        if (i != 3) {
            return shapeAppearanceModel.m20118h();
        }
        return shapeAppearanceModel.m20117i();
    }

    /* renamed from: a */
    public final void m20067a(@NonNull ShapeAppearancePathSpec shapeAppearancePathSpec, int i) {
        this.f23452h[0] = this.f23445a[i].m20042f();
        this.f23452h[1] = this.f23445a[i].m20040g();
        this.f23446b[i].mapPoints(this.f23452h);
        if (i == 0) {
            Path path = shapeAppearancePathSpec.f23459b;
            float[] fArr = this.f23452h;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = shapeAppearancePathSpec.f23459b;
            float[] fArr2 = this.f23452h;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.f23445a[i].m20053a(this.f23446b[i], shapeAppearancePathSpec.f23459b);
        PathListener pathListener = shapeAppearancePathSpec.f23461d;
        if (pathListener != null) {
            pathListener.mo20061a(this.f23445a[i], this.f23446b[i], i);
        }
    }

    /* renamed from: a */
    public final boolean m20071a(Path path, int i) {
        this.f23455k.reset();
        this.f23445a[i].m20053a(this.f23446b[i], this.f23455k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f23455k.computeBounds(rectF, true);
        path.op(this.f23455k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }

    /* renamed from: a */
    public final float m20070a(@NonNull RectF rectF, int i) {
        float[] fArr = this.f23452h;
        ShapePath[] shapePathArr = this.f23445a;
        fArr[0] = shapePathArr[i].f23465c;
        fArr[1] = shapePathArr[i].f23466d;
        this.f23446b[i].mapPoints(fArr);
        if (i == 1 || i == 3) {
            return Math.abs(rectF.centerX() - this.f23452h[0]);
        }
        return Math.abs(rectF.centerY() - this.f23452h[1]);
    }

    /* renamed from: b */
    public final CornerTreatment m20065b(int i, @NonNull ShapeAppearanceModel shapeAppearanceModel) {
        if (i == 1) {
            return shapeAppearanceModel.m20121e();
        }
        if (i == 2) {
            return shapeAppearanceModel.m20123c();
        }
        if (i != 3) {
            return shapeAppearanceModel.m20114l();
        }
        return shapeAppearanceModel.m20116j();
    }

    /* renamed from: a */
    public final CornerSize m20072a(int i, @NonNull ShapeAppearanceModel shapeAppearanceModel) {
        if (i == 1) {
            return shapeAppearanceModel.m20120f();
        }
        if (i == 2) {
            return shapeAppearanceModel.m20122d();
        }
        if (i != 3) {
            return shapeAppearanceModel.m20113m();
        }
        return shapeAppearanceModel.m20115k();
    }

    /* renamed from: a */
    public final void m20073a(int i, @NonNull RectF rectF, @NonNull PointF pointF) {
        if (i == 1) {
            pointF.set(rectF.right, rectF.bottom);
        } else if (i == 2) {
            pointF.set(rectF.left, rectF.bottom);
        } else if (i != 3) {
            pointF.set(rectF.right, rectF.top);
        } else {
            pointF.set(rectF.left, rectF.top);
        }
    }
}
