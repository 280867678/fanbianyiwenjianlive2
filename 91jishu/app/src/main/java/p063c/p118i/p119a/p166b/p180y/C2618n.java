package p063c.p118i.p119a.p166b.p180y;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;

/* renamed from: c.i.a.b.y.n */
/* loaded from: classes.dex */
public class C2618n {

    /* renamed from: a */
    private final C2622o[] f11934a = new C2622o[4];

    /* renamed from: b */
    private final Matrix[] f11935b = new Matrix[4];

    /* renamed from: c */
    private final Matrix[] f11936c = new Matrix[4];

    /* renamed from: d */
    private final PointF f11937d = new PointF();

    /* renamed from: e */
    private final Path f11938e = new Path();

    /* renamed from: f */
    private final Path f11939f = new Path();

    /* renamed from: g */
    private final C2622o f11940g = new C2622o();

    /* renamed from: h */
    private final float[] f11941h = new float[2];

    /* renamed from: i */
    private final float[] f11942i = new float[2];

    /* renamed from: j */
    private final Path f11943j = new Path();

    /* renamed from: k */
    private final Path f11944k = new Path();

    /* renamed from: l */
    private boolean f11945l = true;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.b.y.n$a */
    /* loaded from: classes.dex */
    public static class C2619a {

        /* renamed from: a */
        static final C2618n f11946a = new C2618n();
    }

    /* renamed from: c.i.a.b.y.n$b */
    /* loaded from: classes.dex */
    public interface AbstractC2620b {
        /* renamed from: a */
        void mo16459a(C2622o c2622o, Matrix matrix, int i);

        /* renamed from: b */
        void mo16458b(C2622o c2622o, Matrix matrix, int i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.a.b.y.n$c */
    /* loaded from: classes.dex */
    public static final class C2621c {

        /* renamed from: a */
        public final C2614m f11947a;

        /* renamed from: b */
        public final Path f11948b;

        /* renamed from: c */
        public final RectF f11949c;

        /* renamed from: d */
        public final AbstractC2620b f11950d;

        /* renamed from: e */
        public final float f11951e;

        C2621c(C2614m c2614m, float f, RectF rectF, AbstractC2620b abstractC2620b, Path path) {
            this.f11950d = abstractC2620b;
            this.f11947a = c2614m;
            this.f11951e = f;
            this.f11949c = rectF;
            this.f11948b = path;
        }
    }

    public C2618n() {
        for (int i = 0; i < 4; i++) {
            this.f11934a[i] = new C2622o();
            this.f11935b[i] = new Matrix();
            this.f11936c[i] = new Matrix();
        }
    }

    /* renamed from: a */
    private float m16473a(int i) {
        return (i + 1) * 90;
    }

    /* renamed from: b */
    private void m16472b(C2621c c2621c, int i) {
        this.f11941h[0] = this.f11934a[i].m16447k();
        this.f11941h[1] = this.f11934a[i].m16446l();
        this.f11935b[i].mapPoints(this.f11941h);
        Path path = c2621c.f11948b;
        float[] fArr = this.f11941h;
        if (i == 0) {
            path.moveTo(fArr[0], fArr[1]);
        } else {
            path.lineTo(fArr[0], fArr[1]);
        }
        this.f11934a[i].m16454d(this.f11935b[i], c2621c.f11948b);
        AbstractC2620b abstractC2620b = c2621c.f11950d;
        if (abstractC2620b != null) {
            abstractC2620b.mo16459a(this.f11934a[i], this.f11935b[i], i);
        }
    }

    /* renamed from: c */
    private void m16471c(C2621c c2621c, int i) {
        C2622o c2622o;
        Matrix matrix;
        Path path;
        int i2 = (i + 1) % 4;
        this.f11941h[0] = this.f11934a[i].m16449i();
        this.f11941h[1] = this.f11934a[i].m16448j();
        this.f11935b[i].mapPoints(this.f11941h);
        this.f11942i[0] = this.f11934a[i2].m16447k();
        this.f11942i[1] = this.f11934a[i2].m16446l();
        this.f11935b[i2].mapPoints(this.f11942i);
        float[] fArr = this.f11941h;
        float f = fArr[0];
        float[] fArr2 = this.f11942i;
        float max = Math.max(((float) Math.hypot(f - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
        float m16465i = m16465i(c2621c.f11949c, i);
        this.f11940g.m16444n(0.0f, 0.0f);
        C2604f m16464j = m16464j(i, c2621c.f11947a);
        m16464j.mo10321b(max, m16465i, c2621c.f11951e, this.f11940g);
        this.f11943j.reset();
        this.f11940g.m16454d(this.f11936c[i], this.f11943j);
        if (!this.f11945l || Build.VERSION.SDK_INT < 19 || (!m16464j.mo16538a() && !m16462l(this.f11943j, i) && !m16462l(this.f11943j, i2))) {
            c2622o = this.f11940g;
            matrix = this.f11936c[i];
            path = c2621c.f11948b;
        } else {
            Path path2 = this.f11943j;
            path2.op(path2, this.f11939f, Path.Op.DIFFERENCE);
            this.f11941h[0] = this.f11940g.m16447k();
            this.f11941h[1] = this.f11940g.m16446l();
            this.f11936c[i].mapPoints(this.f11941h);
            Path path3 = this.f11938e;
            float[] fArr3 = this.f11941h;
            path3.moveTo(fArr3[0], fArr3[1]);
            c2622o = this.f11940g;
            matrix = this.f11936c[i];
            path = this.f11938e;
        }
        c2622o.m16454d(matrix, path);
        AbstractC2620b abstractC2620b = c2621c.f11950d;
        if (abstractC2620b != null) {
            abstractC2620b.mo16458b(this.f11940g, this.f11936c[i], i);
        }
    }

    /* renamed from: f */
    private void m16468f(int i, RectF rectF, PointF pointF) {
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
    private AbstractC2601c m16467g(int i, C2614m c2614m) {
        return i != 1 ? i != 2 ? i != 3 ? c2614m.m16516t() : c2614m.m16518r() : c2614m.m16526j() : c2614m.m16524l();
    }

    /* renamed from: h */
    private C2602d m16466h(int i, C2614m c2614m) {
        return i != 1 ? i != 2 ? i != 3 ? c2614m.m16517s() : c2614m.m16519q() : c2614m.m16527i() : c2614m.m16525k();
    }

    /* renamed from: i */
    private float m16465i(RectF rectF, int i) {
        float centerX;
        float f;
        float[] fArr = this.f11941h;
        C2622o[] c2622oArr = this.f11934a;
        fArr[0] = c2622oArr[i].f11954c;
        fArr[1] = c2622oArr[i].f11955d;
        this.f11935b[i].mapPoints(fArr);
        if (i == 1 || i == 3) {
            centerX = rectF.centerX();
            f = this.f11941h[0];
        } else {
            centerX = rectF.centerY();
            f = this.f11941h[1];
        }
        return Math.abs(centerX - f);
    }

    /* renamed from: j */
    private C2604f m16464j(int i, C2614m c2614m) {
        return i != 1 ? i != 2 ? i != 3 ? c2614m.m16521o() : c2614m.m16520p() : c2614m.m16522n() : c2614m.m16528h();
    }

    /* renamed from: k */
    public static C2618n m16463k() {
        return C2619a.f11946a;
    }

    /* renamed from: l */
    private boolean m16462l(Path path, int i) {
        this.f11944k.reset();
        this.f11934a[i].m16454d(this.f11935b[i], this.f11944k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f11944k.computeBounds(rectF, true);
        path.op(this.f11944k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }

    /* renamed from: m */
    private void m16461m(C2621c c2621c, int i) {
        m16466h(i, c2621c.f11947a).m16612b(this.f11934a[i], 90.0f, c2621c.f11951e, c2621c.f11949c, m16467g(i, c2621c.f11947a));
        float m16473a = m16473a(i);
        this.f11935b[i].reset();
        m16468f(i, c2621c.f11949c, this.f11937d);
        Matrix matrix = this.f11935b[i];
        PointF pointF = this.f11937d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f11935b[i].preRotate(m16473a);
    }

    /* renamed from: n */
    private void m16460n(int i) {
        this.f11941h[0] = this.f11934a[i].m16449i();
        this.f11941h[1] = this.f11934a[i].m16448j();
        this.f11935b[i].mapPoints(this.f11941h);
        float m16473a = m16473a(i);
        this.f11936c[i].reset();
        Matrix matrix = this.f11936c[i];
        float[] fArr = this.f11941h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f11936c[i].preRotate(m16473a);
    }

    /* renamed from: d */
    public void m16470d(C2614m c2614m, float f, RectF rectF, Path path) {
        m16469e(c2614m, f, rectF, null, path);
    }

    /* renamed from: e */
    public void m16469e(C2614m c2614m, float f, RectF rectF, AbstractC2620b abstractC2620b, Path path) {
        path.rewind();
        this.f11938e.rewind();
        this.f11939f.rewind();
        this.f11939f.addRect(rectF, Path.Direction.CW);
        C2621c c2621c = new C2621c(c2614m, f, rectF, abstractC2620b, path);
        for (int i = 0; i < 4; i++) {
            m16461m(c2621c, i);
            m16460n(i);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            m16472b(c2621c, i2);
            m16471c(c2621c, i2);
        }
        path.close();
        this.f11938e.close();
        if (Build.VERSION.SDK_INT < 19 || this.f11938e.isEmpty()) {
            return;
        }
        path.op(this.f11938e, Path.Op.UNION);
    }
}
