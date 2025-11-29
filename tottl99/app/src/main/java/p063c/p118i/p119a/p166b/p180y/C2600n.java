package p063c.p118i.p119a.p166b.p180y;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;

/* renamed from: c.i.a.b.y.n */
/* loaded from: classes.dex */
public class C2600n {

    /* renamed from: a */
    private final C2604o[] f11928a = new C2604o[4];

    /* renamed from: b */
    private final Matrix[] f11929b = new Matrix[4];

    /* renamed from: c */
    private final Matrix[] f11930c = new Matrix[4];

    /* renamed from: d */
    private final PointF f11931d = new PointF();

    /* renamed from: e */
    private final Path f11932e = new Path();

    /* renamed from: f */
    private final Path f11933f = new Path();

    /* renamed from: g */
    private final C2604o f11934g = new C2604o();

    /* renamed from: h */
    private final float[] f11935h = new float[2];

    /* renamed from: i */
    private final float[] f11936i = new float[2];

    /* renamed from: j */
    private final Path f11937j = new Path();

    /* renamed from: k */
    private final Path f11938k = new Path();

    /* renamed from: l */
    private boolean f11939l = true;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.b.y.n$a */
    /* loaded from: classes.dex */
    public static class C2601a {

        /* renamed from: a */
        static final C2600n f11940a = new C2600n();
    }

    /* renamed from: c.i.a.b.y.n$b */
    /* loaded from: classes.dex */
    public interface AbstractC2602b {
        /* renamed from: a */
        void mo9336a(C2604o c2604o, Matrix matrix, int i);

        /* renamed from: b */
        void mo9337b(C2604o c2604o, Matrix matrix, int i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.a.b.y.n$c */
    /* loaded from: classes.dex */
    public static final class C2603c {

        /* renamed from: a */
        public final C2596m f11941a;

        /* renamed from: b */
        public final Path f11942b;

        /* renamed from: c */
        public final RectF f11943c;

        /* renamed from: d */
        public final AbstractC2602b f11944d;

        /* renamed from: e */
        public final float f11945e;

        C2603c(C2596m c2596m, float f, RectF rectF, AbstractC2602b abstractC2602b, Path path) {
            this.f11944d = abstractC2602b;
            this.f11941a = c2596m;
            this.f11945e = f;
            this.f11943c = rectF;
            this.f11942b = path;
        }
    }

    public C2600n() {
        for (int i = 0; i < 4; i++) {
            this.f11928a[i] = new C2604o();
            this.f11929b[i] = new Matrix();
            this.f11930c[i] = new Matrix();
        }
    }

    /* renamed from: a */
    private float m12966a(int i) {
        return (i + 1) * 90;
    }

    /* renamed from: b */
    private void m12967b(C2603c c2603c, int i) {
        this.f11935h[0] = this.f11928a[i].mo9391k();
        this.f11935h[1] = this.f11928a[i].mo9392l();
        this.f11929b[i].mapPoints(this.f11935h);
        Path path = c2603c.f11942b;
        float[] fArr = this.f11935h;
        if (i == 0) {
            path.moveTo(fArr[0], fArr[1]);
        } else {
            path.lineTo(fArr[0], fArr[1]);
        }
        this.f11928a[i].mo9386d(this.f11929b[i], c2603c.f11942b);
        AbstractC2602b abstractC2602b = c2603c.f11944d;
        if (abstractC2602b != null) {
            abstractC2602b.mo9336a(this.f11928a[i], this.f11929b[i], i);
        }
    }

    /* renamed from: c */
    private void m12968c(C2603c c2603c, int i) {
        C2604o c2604o;
        Matrix matrix;
        Path path;
        int i2 = (i + 1) % 4;
        this.f11935h[0] = this.f11928a[i].mo9389i();
        this.f11935h[1] = this.f11928a[i].mo9390j();
        this.f11929b[i].mapPoints(this.f11935h);
        this.f11936i[0] = this.f11928a[i2].mo9391k();
        this.f11936i[1] = this.f11928a[i2].mo9392l();
        this.f11929b[i2].mapPoints(this.f11936i);
        float[] fArr = this.f11935h;
        float f = fArr[0];
        float[] fArr2 = this.f11936i;
        float max = Math.max(((float) Math.hypot(f - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
        float m12972i = m12972i(c2603c.f11943c, i);
        this.f11934g.mo9394n(0.0f, 0.0f);
        C2586f m12973j = m12973j(i, c2603c.f11941a);
        m12973j.mo9284b(max, m12972i, c2603c.f11945e, this.f11934g);
        this.f11937j.reset();
        this.f11934g.mo9386d(this.f11930c[i], this.f11937j);
        if (!this.f11939l || Build.VERSION.SDK_INT < 19 || (!m12973j.mo9283a() && !m12975l(this.f11937j, i) && !m12975l(this.f11937j, i2))) {
            c2604o = this.f11934g;
            matrix = this.f11930c[i];
            path = c2603c.f11942b;
        } else {
            Path path2 = this.f11937j;
            path2.op(path2, this.f11933f, Path.Op.DIFFERENCE);
            this.f11935h[0] = this.f11934g.mo9391k();
            this.f11935h[1] = this.f11934g.mo9392l();
            this.f11930c[i].mapPoints(this.f11935h);
            Path path3 = this.f11932e;
            float[] fArr3 = this.f11935h;
            path3.moveTo(fArr3[0], fArr3[1]);
            c2604o = this.f11934g;
            matrix = this.f11930c[i];
            path = this.f11932e;
        }
        c2604o.mo9386d(matrix, path);
        AbstractC2602b abstractC2602b = c2603c.f11944d;
        if (abstractC2602b != null) {
            abstractC2602b.mo9337b(this.f11934g, this.f11930c[i], i);
        }
    }

    /* renamed from: f */
    private void m12969f(int i, RectF rectF, PointF pointF) {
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
    private AbstractC2583c m12970g(int i, C2596m c2596m) {
        return i != 1 ? i != 2 ? i != 3 ? c2596m.mo9354t() : c2596m.mo9352r() : c2596m.mo9345j() : c2596m.mo9347l();
    }

    /* renamed from: h */
    private C2584d m12971h(int i, C2596m c2596m) {
        return i != 1 ? i != 2 ? i != 3 ? c2596m.mo9353s() : c2596m.mo9351q() : c2596m.mo9344i() : c2596m.mo9346k();
    }

    /* renamed from: i */
    private float m12972i(RectF rectF, int i) {
        float centerX;
        float f;
        float[] fArr = this.f11935h;
        C2604o[] c2604oArr = this.f11928a;
        fArr[0] = c2604oArr[i].f11948c;
        fArr[1] = c2604oArr[i].f11949d;
        this.f11929b[i].mapPoints(fArr);
        if (i == 1 || i == 3) {
            centerX = rectF.centerX();
            f = this.f11935h[0];
        } else {
            centerX = rectF.centerY();
            f = this.f11935h[1];
        }
        return Math.abs(centerX - f);
    }

    /* renamed from: j */
    private C2586f m12973j(int i, C2596m c2596m) {
        return i != 1 ? i != 2 ? i != 3 ? c2596m.mo9349o() : c2596m.mo9350p() : c2596m.mo9348n() : c2596m.mo9343h();
    }

    /* renamed from: k */
    public static C2600n m12974k() {
        return C2601a.f11940a;
    }

    /* renamed from: l */
    private boolean m12975l(Path path, int i) {
        this.f11938k.reset();
        this.f11928a[i].mo9386d(this.f11929b[i], this.f11938k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f11938k.computeBounds(rectF, true);
        path.op(this.f11938k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }

    /* renamed from: m */
    private void m12976m(C2603c c2603c, int i) {
        m12971h(i, c2603c.f11941a).mo9282b(this.f11928a[i], 90.0f, c2603c.f11945e, c2603c.f11943c, m12970g(i, c2603c.f11941a));
        float m12966a = m12966a(i);
        this.f11929b[i].reset();
        m12969f(i, c2603c.f11943c, this.f11931d);
        Matrix matrix = this.f11929b[i];
        PointF pointF = this.f11931d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f11929b[i].preRotate(m12966a);
    }

    /* renamed from: n */
    private void m12977n(int i) {
        this.f11935h[0] = this.f11928a[i].mo9389i();
        this.f11935h[1] = this.f11928a[i].mo9390j();
        this.f11929b[i].mapPoints(this.f11935h);
        float m12966a = m12966a(i);
        this.f11930c[i].reset();
        Matrix matrix = this.f11930c[i];
        float[] fArr = this.f11935h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f11930c[i].preRotate(m12966a);
    }

    /* renamed from: d */
    public void mo9383d(C2596m c2596m, float f, RectF rectF, Path path) {
        mo9384e(c2596m, f, rectF, null, path);
    }

    /* renamed from: e */
    public void mo9384e(C2596m c2596m, float f, RectF rectF, AbstractC2602b abstractC2602b, Path path) {
        path.rewind();
        this.f11932e.rewind();
        this.f11933f.rewind();
        this.f11933f.addRect(rectF, Path.Direction.CW);
        C2603c c2603c = new C2603c(c2596m, f, rectF, abstractC2602b, path);
        for (int i = 0; i < 4; i++) {
            m12976m(c2603c, i);
            m12977n(i);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            m12967b(c2603c, i2);
            m12968c(c2603c, i2);
        }
        path.close();
        this.f11932e.close();
        if (Build.VERSION.SDK_INT < 19 || this.f11932e.isEmpty()) {
            return;
        }
        path.op(this.f11932e, Path.Op.UNION);
    }
}
