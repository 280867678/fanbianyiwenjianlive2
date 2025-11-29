package p063c.p120j.p121a.p168b.p182y;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;

/* renamed from: c.j.a.b.y.n */
/* loaded from: classes.dex */
public class C2642n {

    /* renamed from: a */
    private final C2646o[] f11962a = new C2646o[4];

    /* renamed from: b */
    private final Matrix[] f11963b = new Matrix[4];

    /* renamed from: c */
    private final Matrix[] f11964c = new Matrix[4];

    /* renamed from: d */
    private final PointF f11965d = new PointF();

    /* renamed from: e */
    private final Path f11966e = new Path();

    /* renamed from: f */
    private final Path f11967f = new Path();

    /* renamed from: g */
    private final C2646o f11968g = new C2646o();

    /* renamed from: h */
    private final float[] f11969h = new float[2];

    /* renamed from: i */
    private final float[] f11970i = new float[2];

    /* renamed from: j */
    private final Path f11971j = new Path();

    /* renamed from: k */
    private final Path f11972k = new Path();

    /* renamed from: l */
    private boolean f11973l = true;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.b.y.n$a */
    /* loaded from: classes.dex */
    public static class C2643a {

        /* renamed from: a */
        static final C2642n f11974a = new C2642n();
    }

    /* renamed from: c.j.a.b.y.n$b */
    /* loaded from: classes.dex */
    public interface AbstractC2644b {
        /* renamed from: a */
        void mo17466a(C2646o c2646o, Matrix matrix, int i);

        /* renamed from: b */
        void mo17465b(C2646o c2646o, Matrix matrix, int i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.a.b.y.n$c */
    /* loaded from: classes.dex */
    public static final class C2645c {

        /* renamed from: a */
        public final C2638m f11975a;

        /* renamed from: b */
        public final Path f11976b;

        /* renamed from: c */
        public final RectF f11977c;

        /* renamed from: d */
        public final AbstractC2644b f11978d;

        /* renamed from: e */
        public final float f11979e;

        C2645c(C2638m c2638m, float f, RectF rectF, AbstractC2644b abstractC2644b, Path path) {
            this.f11978d = abstractC2644b;
            this.f11975a = c2638m;
            this.f11979e = f;
            this.f11977c = rectF;
            this.f11976b = path;
        }
    }

    public C2642n() {
        for (int i = 0; i < 4; i++) {
            this.f11962a[i] = new C2646o();
            this.f11963b[i] = new Matrix();
            this.f11964c[i] = new Matrix();
        }
    }

    /* renamed from: a */
    private float m17480a(int i) {
        return (i + 1) * 90;
    }

    /* renamed from: b */
    private void m17479b(C2645c c2645c, int i) {
        this.f11969h[0] = this.f11962a[i].m17454k();
        this.f11969h[1] = this.f11962a[i].m17453l();
        this.f11963b[i].mapPoints(this.f11969h);
        Path path = c2645c.f11976b;
        float[] fArr = this.f11969h;
        if (i == 0) {
            path.moveTo(fArr[0], fArr[1]);
        } else {
            path.lineTo(fArr[0], fArr[1]);
        }
        this.f11962a[i].m17461d(this.f11963b[i], c2645c.f11976b);
        AbstractC2644b abstractC2644b = c2645c.f11978d;
        if (abstractC2644b != null) {
            abstractC2644b.mo17466a(this.f11962a[i], this.f11963b[i], i);
        }
    }

    /* renamed from: c */
    private void m17478c(C2645c c2645c, int i) {
        C2646o c2646o;
        Matrix matrix;
        Path path;
        int i2 = (i + 1) % 4;
        this.f11969h[0] = this.f11962a[i].m17456i();
        this.f11969h[1] = this.f11962a[i].m17455j();
        this.f11963b[i].mapPoints(this.f11969h);
        this.f11970i[0] = this.f11962a[i2].m17454k();
        this.f11970i[1] = this.f11962a[i2].m17453l();
        this.f11963b[i2].mapPoints(this.f11970i);
        float[] fArr = this.f11969h;
        float f = fArr[0];
        float[] fArr2 = this.f11970i;
        float max = Math.max(((float) Math.hypot(f - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
        float m17472i = m17472i(c2645c.f11977c, i);
        this.f11968g.m17451n(0.0f, 0.0f);
        C2628f m17471j = m17471j(i, c2645c.f11975a);
        m17471j.mo11231b(max, m17472i, c2645c.f11979e, this.f11968g);
        this.f11971j.reset();
        this.f11968g.m17461d(this.f11964c[i], this.f11971j);
        if (!this.f11973l || Build.VERSION.SDK_INT < 19 || (!m17471j.mo17545a() && !m17469l(this.f11971j, i) && !m17469l(this.f11971j, i2))) {
            c2646o = this.f11968g;
            matrix = this.f11964c[i];
            path = c2645c.f11976b;
        } else {
            Path path2 = this.f11971j;
            path2.op(path2, this.f11967f, Path.Op.DIFFERENCE);
            this.f11969h[0] = this.f11968g.m17454k();
            this.f11969h[1] = this.f11968g.m17453l();
            this.f11964c[i].mapPoints(this.f11969h);
            Path path3 = this.f11966e;
            float[] fArr3 = this.f11969h;
            path3.moveTo(fArr3[0], fArr3[1]);
            c2646o = this.f11968g;
            matrix = this.f11964c[i];
            path = this.f11966e;
        }
        c2646o.m17461d(matrix, path);
        AbstractC2644b abstractC2644b = c2645c.f11978d;
        if (abstractC2644b != null) {
            abstractC2644b.mo17465b(this.f11968g, this.f11964c[i], i);
        }
    }

    /* renamed from: f */
    private void m17475f(int i, RectF rectF, PointF pointF) {
        float f;
        float f2;
        if (i == 1) {
            f = rectF.right;
        } else if (i != 2) {
            f = i != 3 ? rectF.right : rectF.left;
            f2 = rectF.top;
            pointF.set(f, f2);
        } else {
            f = rectF.left;
        }
        f2 = rectF.bottom;
        pointF.set(f, f2);
    }

    /* renamed from: g */
    private AbstractC2625c m17474g(int i, C2638m c2638m) {
        return i != 1 ? i != 2 ? i != 3 ? c2638m.m17523t() : c2638m.m17525r() : c2638m.m17533j() : c2638m.m17531l();
    }

    /* renamed from: h */
    private C2626d m17473h(int i, C2638m c2638m) {
        return i != 1 ? i != 2 ? i != 3 ? c2638m.m17524s() : c2638m.m17526q() : c2638m.m17534i() : c2638m.m17532k();
    }

    /* renamed from: i */
    private float m17472i(RectF rectF, int i) {
        float centerX;
        float f;
        float[] fArr = this.f11969h;
        C2646o[] c2646oArr = this.f11962a;
        fArr[0] = c2646oArr[i].f11982c;
        fArr[1] = c2646oArr[i].f11983d;
        this.f11963b[i].mapPoints(fArr);
        if (i == 1 || i == 3) {
            centerX = rectF.centerX();
            f = this.f11969h[0];
        } else {
            centerX = rectF.centerY();
            f = this.f11969h[1];
        }
        return Math.abs(centerX - f);
    }

    /* renamed from: j */
    private C2628f m17471j(int i, C2638m c2638m) {
        return i != 1 ? i != 2 ? i != 3 ? c2638m.m17528o() : c2638m.m17527p() : c2638m.m17529n() : c2638m.m17535h();
    }

    /* renamed from: k */
    public static C2642n m17470k() {
        return C2643a.f11974a;
    }

    /* renamed from: l */
    private boolean m17469l(Path path, int i) {
        this.f11972k.reset();
        this.f11962a[i].m17461d(this.f11963b[i], this.f11972k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f11972k.computeBounds(rectF, true);
        path.op(this.f11972k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }

    /* renamed from: m */
    private void m17468m(C2645c c2645c, int i) {
        m17473h(i, c2645c.f11975a).m17619b(this.f11962a[i], 90.0f, c2645c.f11979e, c2645c.f11977c, m17474g(i, c2645c.f11975a));
        float m17480a = m17480a(i);
        this.f11963b[i].reset();
        m17475f(i, c2645c.f11977c, this.f11965d);
        Matrix matrix = this.f11963b[i];
        PointF pointF = this.f11965d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f11963b[i].preRotate(m17480a);
    }

    /* renamed from: n */
    private void m17467n(int i) {
        this.f11969h[0] = this.f11962a[i].m17456i();
        this.f11969h[1] = this.f11962a[i].m17455j();
        this.f11963b[i].mapPoints(this.f11969h);
        float m17480a = m17480a(i);
        this.f11964c[i].reset();
        Matrix matrix = this.f11964c[i];
        float[] fArr = this.f11969h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f11964c[i].preRotate(m17480a);
    }

    /* renamed from: d */
    public void m17477d(C2638m c2638m, float f, RectF rectF, Path path) {
        m17476e(c2638m, f, rectF, null, path);
    }

    /* renamed from: e */
    public void m17476e(C2638m c2638m, float f, RectF rectF, AbstractC2644b abstractC2644b, Path path) {
        path.rewind();
        this.f11966e.rewind();
        this.f11967f.rewind();
        this.f11967f.addRect(rectF, Path.Direction.CW);
        C2645c c2645c = new C2645c(c2638m, f, rectF, abstractC2644b, path);
        for (int i = 0; i < 4; i++) {
            m17468m(c2645c, i);
            m17467n(i);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            m17479b(c2645c, i2);
            m17478c(c2645c, i2);
        }
        path.close();
        this.f11966e.close();
        if (Build.VERSION.SDK_INT < 19 || this.f11966e.isEmpty()) {
            return;
        }
        path.op(this.f11966e, Path.Op.UNION);
    }
}
