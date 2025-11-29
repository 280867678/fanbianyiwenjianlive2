package com.google.android.material.shape;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import com.google.android.material.shadow.ShadowRenderer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class ShapePath {
    @Deprecated

    /* renamed from: a */
    public float f23463a;
    @Deprecated

    /* renamed from: b */
    public float f23464b;
    @Deprecated

    /* renamed from: c */
    public float f23465c;
    @Deprecated

    /* renamed from: d */
    public float f23466d;
    @Deprecated

    /* renamed from: e */
    public float f23467e;
    @Deprecated

    /* renamed from: f */
    public float f23468f;

    /* renamed from: g */
    public final List<PathOperation> f23469g = new ArrayList();

    /* renamed from: h */
    public final List<ShadowCompatOperation> f23470h = new ArrayList();

    /* renamed from: i */
    public boolean f23471i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class ArcShadowOperation extends ShadowCompatOperation {

        /* renamed from: b */
        public final PathArcOperation f23474b;

        public ArcShadowOperation(PathArcOperation pathArcOperation) {
            this.f23474b = pathArcOperation;
        }

        @Override // com.google.android.material.shape.ShapePath.ShadowCompatOperation
        /* renamed from: a */
        public void mo20008a(Matrix matrix, @NonNull ShadowRenderer shadowRenderer, int i, @NonNull Canvas canvas) {
            shadowRenderer.m20219a(canvas, matrix, new RectF(this.f23474b.m20033b(), this.f23474b.m20020f(), this.f23474b.m20029c(), this.f23474b.m20037a()), i, this.f23474b.m20026d(), this.f23474b.m20023e());
        }
    }

    /* loaded from: classes.dex */
    public static class PathArcOperation extends PathOperation {

        /* renamed from: b */
        public static final RectF f23478b = new RectF();
        @Deprecated

        /* renamed from: c */
        public float f23479c;
        @Deprecated

        /* renamed from: d */
        public float f23480d;
        @Deprecated

        /* renamed from: e */
        public float f23481e;
        @Deprecated

        /* renamed from: f */
        public float f23482f;
        @Deprecated

        /* renamed from: g */
        public float f23483g;
        @Deprecated

        /* renamed from: h */
        public float f23484h;

        public PathArcOperation(float f, float f2, float f3, float f4) {
            m20032b(f);
            m20019f(f2);
            m20028c(f3);
            m20036a(f4);
        }

        /* renamed from: c */
        public final float m20029c() {
            return this.f23481e;
        }

        /* renamed from: d */
        public final float m20026d() {
            return this.f23483g;
        }

        /* renamed from: e */
        public final float m20023e() {
            return this.f23484h;
        }

        /* renamed from: f */
        public final float m20020f() {
            return this.f23480d;
        }

        @Override // com.google.android.material.shape.ShapePath.PathOperation
        /* renamed from: a */
        public void mo20012a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.f23493a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            f23478b.set(m20033b(), m20020f(), m20029c(), m20037a());
            path.arcTo(f23478b, m20026d(), m20023e(), false);
            path.transform(matrix);
        }

        /* renamed from: b */
        public final float m20033b() {
            return this.f23479c;
        }

        /* renamed from: c */
        public final void m20028c(float f) {
            this.f23481e = f;
        }

        /* renamed from: d */
        public final void m20025d(float f) {
            this.f23483g = f;
        }

        /* renamed from: e */
        public final void m20022e(float f) {
            this.f23484h = f;
        }

        /* renamed from: f */
        public final void m20019f(float f) {
            this.f23480d = f;
        }

        /* renamed from: b */
        public final void m20032b(float f) {
            this.f23479c = f;
        }

        /* renamed from: a */
        public final float m20037a() {
            return this.f23482f;
        }

        /* renamed from: a */
        public final void m20036a(float f) {
            this.f23482f = f;
        }
    }

    /* loaded from: classes.dex */
    public static class PathCubicOperation extends PathOperation {

        /* renamed from: b */
        public float f23485b;

        /* renamed from: c */
        public float f23486c;

        /* renamed from: d */
        public float f23487d;

        /* renamed from: e */
        public float f23488e;

        /* renamed from: f */
        public float f23489f;

        /* renamed from: g */
        public float f23490g;

        @Override // com.google.android.material.shape.ShapePath.PathOperation
        /* renamed from: a */
        public void mo20012a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.f23493a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.cubicTo(this.f23485b, this.f23486c, this.f23487d, this.f23488e, this.f23489f, this.f23490g);
            path.transform(matrix);
        }
    }

    /* loaded from: classes.dex */
    public static class PathLineOperation extends PathOperation {

        /* renamed from: b */
        public float f23491b;

        /* renamed from: c */
        public float f23492c;

        @Override // com.google.android.material.shape.ShapePath.PathOperation
        /* renamed from: a */
        public void mo20012a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.f23493a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f23491b, this.f23492c);
            path.transform(matrix);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class PathOperation {

        /* renamed from: a */
        public final Matrix f23493a = new Matrix();

        /* renamed from: a */
        public abstract void mo20012a(Matrix matrix, Path path);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class ShadowCompatOperation {

        /* renamed from: a */
        public static final Matrix f23498a = new Matrix();

        /* renamed from: a */
        public abstract void mo20008a(Matrix matrix, ShadowRenderer shadowRenderer, int i, Canvas canvas);

        /* renamed from: a */
        public final void m20007a(ShadowRenderer shadowRenderer, int i, Canvas canvas) {
            mo20008a(f23498a, shadowRenderer, i, canvas);
        }
    }

    public ShapePath() {
        m20049b(0.0f, 0.0f);
    }

    /* renamed from: a */
    public void m20056a(float f, float f2, float f3, float f4) {
        m20041f(f);
        m20039g(f2);
        m20045d(f);
        m20043e(f2);
        m20050b(f3);
        m20047c((f3 + f4) % 360.0f);
        this.f23469g.clear();
        this.f23470h.clear();
        this.f23471i = false;
    }

    /* renamed from: b */
    public void m20049b(float f, float f2) {
        m20056a(f, f2, 270.0f, 0.0f);
    }

    /* renamed from: c */
    public final float m20048c() {
        return this.f23468f;
    }

    /* renamed from: d */
    public float m20046d() {
        return this.f23465c;
    }

    /* renamed from: e */
    public float m20044e() {
        return this.f23466d;
    }

    /* renamed from: f */
    public float m20042f() {
        return this.f23463a;
    }

    /* renamed from: g */
    public float m20040g() {
        return this.f23464b;
    }

    /* renamed from: b */
    public final float m20051b() {
        return this.f23467e;
    }

    /* renamed from: c */
    public final void m20047c(float f) {
        this.f23468f = f;
    }

    /* renamed from: d */
    public final void m20045d(float f) {
        this.f23465c = f;
    }

    /* renamed from: e */
    public final void m20043e(float f) {
        this.f23466d = f;
    }

    /* renamed from: f */
    public final void m20041f(float f) {
        this.f23463a = f;
    }

    /* renamed from: g */
    public final void m20039g(float f) {
        this.f23464b = f;
    }

    /* renamed from: b */
    public final void m20050b(float f) {
        this.f23467e = f;
    }

    /* loaded from: classes.dex */
    public static class PathQuadOperation extends PathOperation {
        @Deprecated

        /* renamed from: b */
        public float f23494b;
        @Deprecated

        /* renamed from: c */
        public float f23495c;
        @Deprecated

        /* renamed from: d */
        public float f23496d;
        @Deprecated

        /* renamed from: e */
        public float f23497e;

        @Override // com.google.android.material.shape.ShapePath.PathOperation
        /* renamed from: a */
        public void mo20012a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.f23493a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.quadTo(m20013a(), m20011b(), m20010c(), m20009d());
            path.transform(matrix);
        }

        /* renamed from: b */
        public final float m20011b() {
            return this.f23495c;
        }

        /* renamed from: c */
        public final float m20010c() {
            return this.f23496d;
        }

        /* renamed from: d */
        public final float m20009d() {
            return this.f23497e;
        }

        /* renamed from: a */
        public final float m20013a() {
            return this.f23494b;
        }
    }

    /* loaded from: classes.dex */
    static class LineShadowOperation extends ShadowCompatOperation {

        /* renamed from: b */
        public final PathLineOperation f23475b;

        /* renamed from: c */
        public final float f23476c;

        /* renamed from: d */
        public final float f23477d;

        public LineShadowOperation(PathLineOperation pathLineOperation, float f, float f2) {
            this.f23475b = pathLineOperation;
            this.f23476c = f;
            this.f23477d = f2;
        }

        @Override // com.google.android.material.shape.ShapePath.ShadowCompatOperation
        /* renamed from: a */
        public void mo20008a(Matrix matrix, @NonNull ShadowRenderer shadowRenderer, int i, @NonNull Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f23475b.f23492c - this.f23477d, this.f23475b.f23491b - this.f23476c), 0.0f);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.preTranslate(this.f23476c, this.f23477d);
            matrix2.preRotate(m20038a());
            shadowRenderer.m20220a(canvas, matrix2, rectF, i);
        }

        /* renamed from: a */
        public float m20038a() {
            return (float) Math.toDegrees(Math.atan((this.f23475b.f23492c - this.f23477d) / (this.f23475b.f23491b - this.f23476c)));
        }
    }

    /* renamed from: a */
    public void m20057a(float f, float f2) {
        PathLineOperation pathLineOperation = new PathLineOperation();
        pathLineOperation.f23491b = f;
        pathLineOperation.f23492c = f2;
        this.f23469g.add(pathLineOperation);
        LineShadowOperation lineShadowOperation = new LineShadowOperation(pathLineOperation, m20046d(), m20044e());
        m20052a(lineShadowOperation, lineShadowOperation.m20038a() + 270.0f, lineShadowOperation.m20038a() + 270.0f);
        m20045d(f);
        m20043e(f2);
    }

    /* renamed from: a */
    public void m20055a(float f, float f2, float f3, float f4, float f5, float f6) {
        PathArcOperation pathArcOperation = new PathArcOperation(f, f2, f3, f4);
        pathArcOperation.m20025d(f5);
        pathArcOperation.m20022e(f6);
        this.f23469g.add(pathArcOperation);
        ArcShadowOperation arcShadowOperation = new ArcShadowOperation(pathArcOperation);
        float f7 = f5 + f6;
        boolean z = f6 < 0.0f;
        if (z) {
            f5 = (f5 + 180.0f) % 360.0f;
        }
        m20052a(arcShadowOperation, f5, z ? (180.0f + f7) % 360.0f : f7);
        double d = f7;
        m20045d(((f + f3) * 0.5f) + (((f3 - f) / 2.0f) * ((float) Math.cos(Math.toRadians(d)))));
        m20043e(((f2 + f4) * 0.5f) + (((f4 - f2) / 2.0f) * ((float) Math.sin(Math.toRadians(d)))));
    }

    /* renamed from: a */
    public void m20053a(Matrix matrix, Path path) {
        int size = this.f23469g.size();
        for (int i = 0; i < size; i++) {
            this.f23469g.get(i).mo20012a(matrix, path);
        }
    }

    @NonNull
    /* renamed from: a */
    public ShadowCompatOperation m20054a(Matrix matrix) {
        m20058a(m20048c());
        final Matrix matrix2 = new Matrix(matrix);
        final ArrayList arrayList = new ArrayList(this.f23470h);
        return new ShadowCompatOperation() { // from class: com.google.android.material.shape.ShapePath.1
            @Override // com.google.android.material.shape.ShapePath.ShadowCompatOperation
            /* renamed from: a */
            public void mo20008a(Matrix matrix3, ShadowRenderer shadowRenderer, int i, Canvas canvas) {
                for (ShadowCompatOperation shadowCompatOperation : arrayList) {
                    shadowCompatOperation.mo20008a(matrix2, shadowRenderer, i, canvas);
                }
            }
        };
    }

    /* renamed from: a */
    public final void m20052a(ShadowCompatOperation shadowCompatOperation, float f, float f2) {
        m20058a(f);
        this.f23470h.add(shadowCompatOperation);
        m20050b(f2);
    }

    /* renamed from: a */
    public boolean m20059a() {
        return this.f23471i;
    }

    /* renamed from: a */
    public final void m20058a(float f) {
        if (m20051b() != f) {
            float b = ((f - m20051b()) + 360.0f) % 360.0f;
            if (b <= 180.0f) {
                PathArcOperation pathArcOperation = new PathArcOperation(m20046d(), m20044e(), m20046d(), m20044e());
                pathArcOperation.m20025d(m20051b());
                pathArcOperation.m20022e(b);
                this.f23470h.add(new ArcShadowOperation(pathArcOperation));
                m20050b(f);
            }
        }
    }
}
