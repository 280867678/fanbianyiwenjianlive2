package p063c.p118i.p119a.p166b.p180y;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
import p063c.p118i.p119a.p166b.p179x.C2597a;

/* renamed from: c.i.a.b.y.o */
/* loaded from: classes.dex */
public class C2622o {
    @Deprecated

    /* renamed from: a */
    public float f11952a;
    @Deprecated

    /* renamed from: b */
    public float f11953b;
    @Deprecated

    /* renamed from: c */
    public float f11954c;
    @Deprecated

    /* renamed from: d */
    public float f11955d;
    @Deprecated

    /* renamed from: e */
    public float f11956e;
    @Deprecated

    /* renamed from: f */
    public float f11957f;

    /* renamed from: g */
    private final List<AbstractC2628f> f11958g = new ArrayList();

    /* renamed from: h */
    private final List<AbstractC2629g> f11959h = new ArrayList();

    /* renamed from: i */
    private boolean f11960i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.a.b.y.o$a */
    /* loaded from: classes.dex */
    public class C2623a extends AbstractC2629g {

        /* renamed from: b */
        final /* synthetic */ List f11961b;

        /* renamed from: c */
        final /* synthetic */ Matrix f11962c;

        C2623a(List list, Matrix matrix) {
            C2622o.this = r1;
            this.f11961b = list;
            this.f11962c = matrix;
        }

        @Override // p063c.p118i.p119a.p166b.p180y.C2622o.AbstractC2629g
        /* renamed from: a */
        public void mo16410a(Matrix matrix, C2597a c2597a, int i, Canvas canvas) {
            for (AbstractC2629g abstractC2629g : this.f11961b) {
                abstractC2629g.mo16410a(this.f11962c, c2597a, i, canvas);
            }
        }
    }

    /* renamed from: c.i.a.b.y.o$b */
    /* loaded from: classes.dex */
    public static class C2624b extends AbstractC2629g {

        /* renamed from: b */
        private final C2626d f11964b;

        public C2624b(C2626d c2626d) {
            this.f11964b = c2626d;
        }

        @Override // p063c.p118i.p119a.p166b.p180y.C2622o.AbstractC2629g
        /* renamed from: a */
        public void mo16410a(Matrix matrix, C2597a c2597a, int i, Canvas canvas) {
            c2597a.m16616a(canvas, matrix, new RectF(this.f11964b.m16426k(), this.f11964b.m16422o(), this.f11964b.m16425l(), this.f11964b.m16427j()), i, this.f11964b.m16424m(), this.f11964b.m16423n());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.a.b.y.o$c */
    /* loaded from: classes.dex */
    public static class C2625c extends AbstractC2629g {

        /* renamed from: b */
        private final C2627e f11965b;

        /* renamed from: c */
        private final float f11966c;

        /* renamed from: d */
        private final float f11967d;

        public C2625c(C2627e c2627e, float f, float f2) {
            this.f11965b = c2627e;
            this.f11966c = f;
            this.f11967d = f2;
        }

        @Override // p063c.p118i.p119a.p166b.p180y.C2622o.AbstractC2629g
        /* renamed from: a */
        public void mo16410a(Matrix matrix, C2597a c2597a, int i, Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f11965b.f11976c - this.f11967d, this.f11965b.f11975b - this.f11966c), 0.0f);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.preTranslate(this.f11966c, this.f11967d);
            matrix2.preRotate(m16436c());
            c2597a.m16615b(canvas, matrix2, rectF, i);
        }

        /* renamed from: c */
        float m16436c() {
            return (float) Math.toDegrees(Math.atan((this.f11965b.f11976c - this.f11967d) / (this.f11965b.f11975b - this.f11966c)));
        }
    }

    /* renamed from: c.i.a.b.y.o$d */
    /* loaded from: classes.dex */
    public static class C2626d extends AbstractC2628f {

        /* renamed from: b */
        private static final RectF f11968b = new RectF();
        @Deprecated

        /* renamed from: c */
        public float f11969c;
        @Deprecated

        /* renamed from: d */
        public float f11970d;
        @Deprecated

        /* renamed from: e */
        public float f11971e;
        @Deprecated

        /* renamed from: f */
        public float f11972f;
        @Deprecated

        /* renamed from: g */
        public float f11973g;
        @Deprecated

        /* renamed from: h */
        public float f11974h;

        public C2626d(float f, float f2, float f3, float f4) {
            m16420q(f);
            m16416u(f2);
            m16419r(f3);
            m16421p(f4);
        }

        /* renamed from: j */
        public float m16427j() {
            return this.f11972f;
        }

        /* renamed from: k */
        public float m16426k() {
            return this.f11969c;
        }

        /* renamed from: l */
        public float m16425l() {
            return this.f11971e;
        }

        /* renamed from: m */
        public float m16424m() {
            return this.f11973g;
        }

        /* renamed from: n */
        public float m16423n() {
            return this.f11974h;
        }

        /* renamed from: o */
        public float m16422o() {
            return this.f11970d;
        }

        /* renamed from: p */
        private void m16421p(float f) {
            this.f11972f = f;
        }

        /* renamed from: q */
        private void m16420q(float f) {
            this.f11969c = f;
        }

        /* renamed from: r */
        private void m16419r(float f) {
            this.f11971e = f;
        }

        /* renamed from: s */
        public void m16418s(float f) {
            this.f11973g = f;
        }

        /* renamed from: t */
        public void m16417t(float f) {
            this.f11974h = f;
        }

        /* renamed from: u */
        private void m16416u(float f) {
            this.f11970d = f;
        }

        @Override // p063c.p118i.p119a.p166b.p180y.C2622o.AbstractC2628f
        /* renamed from: a */
        public void mo16411a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f11977a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f11968b;
            rectF.set(m16426k(), m16422o(), m16425l(), m16427j());
            path.arcTo(rectF, m16424m(), m16423n(), false);
            path.transform(matrix);
        }
    }

    /* renamed from: c.i.a.b.y.o$e */
    /* loaded from: classes.dex */
    public static class C2627e extends AbstractC2628f {

        /* renamed from: b */
        private float f11975b;

        /* renamed from: c */
        private float f11976c;

        @Override // p063c.p118i.p119a.p166b.p180y.C2622o.AbstractC2628f
        /* renamed from: a */
        public void mo16411a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f11977a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f11975b, this.f11976c);
            path.transform(matrix);
        }
    }

    /* renamed from: c.i.a.b.y.o$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2628f {

        /* renamed from: a */
        protected final Matrix f11977a = new Matrix();

        /* renamed from: a */
        public abstract void mo16411a(Matrix matrix, Path path);
    }

    /* renamed from: c.i.a.b.y.o$g */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2629g {

        /* renamed from: a */
        static final Matrix f11978a = new Matrix();

        AbstractC2629g() {
        }

        /* renamed from: a */
        public abstract void mo16410a(Matrix matrix, C2597a c2597a, int i, Canvas canvas);

        /* renamed from: b */
        public final void m16409b(C2597a c2597a, int i, Canvas canvas) {
            mo16410a(f11978a, c2597a, i, canvas);
        }
    }

    public C2622o() {
        m16444n(0.0f, 0.0f);
    }

    /* renamed from: b */
    private void m16456b(float f) {
        if (m16451g() == f) {
            return;
        }
        float m16451g = ((f - m16451g()) + 360.0f) % 360.0f;
        if (m16451g > 180.0f) {
            return;
        }
        C2626d c2626d = new C2626d(m16449i(), m16448j(), m16449i(), m16448j());
        c2626d.m16418s(m16451g());
        c2626d.m16417t(m16451g);
        this.f11959h.add(new C2624b(c2626d));
        m16442p(f);
    }

    /* renamed from: c */
    private void m16455c(AbstractC2629g abstractC2629g, float f, float f2) {
        m16456b(f);
        this.f11959h.add(abstractC2629g);
        m16442p(f2);
    }

    /* renamed from: g */
    private float m16451g() {
        return this.f11956e;
    }

    /* renamed from: h */
    private float m16450h() {
        return this.f11957f;
    }

    /* renamed from: p */
    private void m16442p(float f) {
        this.f11956e = f;
    }

    /* renamed from: q */
    private void m16441q(float f) {
        this.f11957f = f;
    }

    /* renamed from: r */
    private void m16440r(float f) {
        this.f11954c = f;
    }

    /* renamed from: s */
    private void m16439s(float f) {
        this.f11955d = f;
    }

    /* renamed from: t */
    private void m16438t(float f) {
        this.f11952a = f;
    }

    /* renamed from: u */
    private void m16437u(float f) {
        this.f11953b = f;
    }

    /* renamed from: a */
    public void m16457a(float f, float f2, float f3, float f4, float f5, float f6) {
        C2626d c2626d = new C2626d(f, f2, f3, f4);
        c2626d.m16418s(f5);
        c2626d.m16417t(f6);
        this.f11958g.add(c2626d);
        C2624b c2624b = new C2624b(c2626d);
        float f7 = f5 + f6;
        boolean z = f6 < 0.0f;
        if (z) {
            f5 = (f5 + 180.0f) % 360.0f;
        }
        m16455c(c2624b, f5, z ? (180.0f + f7) % 360.0f : f7);
        double d = f7;
        m16440r(((f + f3) * 0.5f) + (((f3 - f) / 2.0f) * ((float) Math.cos(Math.toRadians(d)))));
        m16439s(((f2 + f4) * 0.5f) + (((f4 - f2) / 2.0f) * ((float) Math.sin(Math.toRadians(d)))));
    }

    /* renamed from: d */
    public void m16454d(Matrix matrix, Path path) {
        int size = this.f11958g.size();
        for (int i = 0; i < size; i++) {
            this.f11958g.get(i).mo16411a(matrix, path);
        }
    }

    /* renamed from: e */
    public boolean m16453e() {
        return this.f11960i;
    }

    /* renamed from: f */
    public AbstractC2629g m16452f(Matrix matrix) {
        m16456b(m16450h());
        return new C2623a(new ArrayList(this.f11959h), new Matrix(matrix));
    }

    /* renamed from: i */
    public float m16449i() {
        return this.f11954c;
    }

    /* renamed from: j */
    public float m16448j() {
        return this.f11955d;
    }

    /* renamed from: k */
    public float m16447k() {
        return this.f11952a;
    }

    /* renamed from: l */
    public float m16446l() {
        return this.f11953b;
    }

    /* renamed from: m */
    public void m16445m(float f, float f2) {
        C2627e c2627e = new C2627e();
        c2627e.f11975b = f;
        c2627e.f11976c = f2;
        this.f11958g.add(c2627e);
        C2625c c2625c = new C2625c(c2627e, m16449i(), m16448j());
        m16455c(c2625c, c2625c.m16436c() + 270.0f, c2625c.m16436c() + 270.0f);
        m16440r(f);
        m16439s(f2);
    }

    /* renamed from: n */
    public void m16444n(float f, float f2) {
        m16443o(f, f2, 270.0f, 0.0f);
    }

    /* renamed from: o */
    public void m16443o(float f, float f2, float f3, float f4) {
        m16438t(f);
        m16437u(f2);
        m16440r(f);
        m16439s(f2);
        m16442p(f3);
        m16441q((f3 + f4) % 360.0f);
        this.f11958g.clear();
        this.f11959h.clear();
        this.f11960i = false;
    }
}
