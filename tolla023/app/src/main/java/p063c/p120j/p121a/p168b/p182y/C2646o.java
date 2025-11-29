package p063c.p120j.p121a.p168b.p182y;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
import p063c.p120j.p121a.p168b.p181x.C2621a;

/* renamed from: c.j.a.b.y.o */
/* loaded from: classes.dex */
public class C2646o {
    @Deprecated

    /* renamed from: a */
    public float f11980a;
    @Deprecated

    /* renamed from: b */
    public float f11981b;
    @Deprecated

    /* renamed from: c */
    public float f11982c;
    @Deprecated

    /* renamed from: d */
    public float f11983d;
    @Deprecated

    /* renamed from: e */
    public float f11984e;
    @Deprecated

    /* renamed from: f */
    public float f11985f;

    /* renamed from: g */
    private final List<AbstractC2652f> f11986g = new ArrayList();

    /* renamed from: h */
    private final List<AbstractC2653g> f11987h = new ArrayList();

    /* renamed from: i */
    private boolean f11988i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.a.b.y.o$a */
    /* loaded from: classes.dex */
    public class C2647a extends AbstractC2653g {

        /* renamed from: b */
        final /* synthetic */ List f11989b;

        /* renamed from: c */
        final /* synthetic */ Matrix f11990c;

        C2647a(List list, Matrix matrix) {
            C2646o.this = r1;
            this.f11989b = list;
            this.f11990c = matrix;
        }

        @Override // p063c.p120j.p121a.p168b.p182y.C2646o.AbstractC2653g
        /* renamed from: a */
        public void mo17417a(Matrix matrix, C2621a c2621a, int i, Canvas canvas) {
            for (AbstractC2653g abstractC2653g : this.f11989b) {
                abstractC2653g.mo17417a(this.f11990c, c2621a, i, canvas);
            }
        }
    }

    /* renamed from: c.j.a.b.y.o$b */
    /* loaded from: classes.dex */
    public static class C2648b extends AbstractC2653g {

        /* renamed from: b */
        private final C2650d f11992b;

        public C2648b(C2650d c2650d) {
            this.f11992b = c2650d;
        }

        @Override // p063c.p120j.p121a.p168b.p182y.C2646o.AbstractC2653g
        /* renamed from: a */
        public void mo17417a(Matrix matrix, C2621a c2621a, int i, Canvas canvas) {
            c2621a.m17623a(canvas, matrix, new RectF(this.f11992b.m17433k(), this.f11992b.m17429o(), this.f11992b.m17432l(), this.f11992b.m17434j()), i, this.f11992b.m17431m(), this.f11992b.m17430n());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.a.b.y.o$c */
    /* loaded from: classes.dex */
    public static class C2649c extends AbstractC2653g {

        /* renamed from: b */
        private final C2651e f11993b;

        /* renamed from: c */
        private final float f11994c;

        /* renamed from: d */
        private final float f11995d;

        public C2649c(C2651e c2651e, float f, float f2) {
            this.f11993b = c2651e;
            this.f11994c = f;
            this.f11995d = f2;
        }

        @Override // p063c.p120j.p121a.p168b.p182y.C2646o.AbstractC2653g
        /* renamed from: a */
        public void mo17417a(Matrix matrix, C2621a c2621a, int i, Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f11993b.f12004c - this.f11995d, this.f11993b.f12003b - this.f11994c), 0.0f);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.preTranslate(this.f11994c, this.f11995d);
            matrix2.preRotate(m17443c());
            c2621a.m17622b(canvas, matrix2, rectF, i);
        }

        /* renamed from: c */
        float m17443c() {
            return (float) Math.toDegrees(Math.atan((this.f11993b.f12004c - this.f11995d) / (this.f11993b.f12003b - this.f11994c)));
        }
    }

    /* renamed from: c.j.a.b.y.o$d */
    /* loaded from: classes.dex */
    public static class C2650d extends AbstractC2652f {

        /* renamed from: b */
        private static final RectF f11996b = new RectF();
        @Deprecated

        /* renamed from: c */
        public float f11997c;
        @Deprecated

        /* renamed from: d */
        public float f11998d;
        @Deprecated

        /* renamed from: e */
        public float f11999e;
        @Deprecated

        /* renamed from: f */
        public float f12000f;
        @Deprecated

        /* renamed from: g */
        public float f12001g;
        @Deprecated

        /* renamed from: h */
        public float f12002h;

        public C2650d(float f, float f2, float f3, float f4) {
            m17427q(f);
            m17423u(f2);
            m17426r(f3);
            m17428p(f4);
        }

        /* renamed from: j */
        public float m17434j() {
            return this.f12000f;
        }

        /* renamed from: k */
        public float m17433k() {
            return this.f11997c;
        }

        /* renamed from: l */
        public float m17432l() {
            return this.f11999e;
        }

        /* renamed from: m */
        public float m17431m() {
            return this.f12001g;
        }

        /* renamed from: n */
        public float m17430n() {
            return this.f12002h;
        }

        /* renamed from: o */
        public float m17429o() {
            return this.f11998d;
        }

        /* renamed from: p */
        private void m17428p(float f) {
            this.f12000f = f;
        }

        /* renamed from: q */
        private void m17427q(float f) {
            this.f11997c = f;
        }

        /* renamed from: r */
        private void m17426r(float f) {
            this.f11999e = f;
        }

        /* renamed from: s */
        public void m17425s(float f) {
            this.f12001g = f;
        }

        /* renamed from: t */
        public void m17424t(float f) {
            this.f12002h = f;
        }

        /* renamed from: u */
        private void m17423u(float f) {
            this.f11998d = f;
        }

        @Override // p063c.p120j.p121a.p168b.p182y.C2646o.AbstractC2652f
        /* renamed from: a */
        public void mo17418a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f12005a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f11996b;
            rectF.set(m17433k(), m17429o(), m17432l(), m17434j());
            path.arcTo(rectF, m17431m(), m17430n(), false);
            path.transform(matrix);
        }
    }

    /* renamed from: c.j.a.b.y.o$e */
    /* loaded from: classes.dex */
    public static class C2651e extends AbstractC2652f {

        /* renamed from: b */
        private float f12003b;

        /* renamed from: c */
        private float f12004c;

        @Override // p063c.p120j.p121a.p168b.p182y.C2646o.AbstractC2652f
        /* renamed from: a */
        public void mo17418a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f12005a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f12003b, this.f12004c);
            path.transform(matrix);
        }
    }

    /* renamed from: c.j.a.b.y.o$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2652f {

        /* renamed from: a */
        protected final Matrix f12005a = new Matrix();

        /* renamed from: a */
        public abstract void mo17418a(Matrix matrix, Path path);
    }

    /* renamed from: c.j.a.b.y.o$g */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2653g {

        /* renamed from: a */
        static final Matrix f12006a = new Matrix();

        AbstractC2653g() {
        }

        /* renamed from: a */
        public abstract void mo17417a(Matrix matrix, C2621a c2621a, int i, Canvas canvas);

        /* renamed from: b */
        public final void m17416b(C2621a c2621a, int i, Canvas canvas) {
            mo17417a(f12006a, c2621a, i, canvas);
        }
    }

    public C2646o() {
        m17451n(0.0f, 0.0f);
    }

    /* renamed from: b */
    private void m17463b(float f) {
        if (m17458g() == f) {
            return;
        }
        float m17458g = ((f - m17458g()) + 360.0f) % 360.0f;
        if (m17458g > 180.0f) {
            return;
        }
        C2650d c2650d = new C2650d(m17456i(), m17455j(), m17456i(), m17455j());
        c2650d.m17425s(m17458g());
        c2650d.m17424t(m17458g);
        this.f11987h.add(new C2648b(c2650d));
        m17449p(f);
    }

    /* renamed from: c */
    private void m17462c(AbstractC2653g abstractC2653g, float f, float f2) {
        m17463b(f);
        this.f11987h.add(abstractC2653g);
        m17449p(f2);
    }

    /* renamed from: g */
    private float m17458g() {
        return this.f11984e;
    }

    /* renamed from: h */
    private float m17457h() {
        return this.f11985f;
    }

    /* renamed from: p */
    private void m17449p(float f) {
        this.f11984e = f;
    }

    /* renamed from: q */
    private void m17448q(float f) {
        this.f11985f = f;
    }

    /* renamed from: r */
    private void m17447r(float f) {
        this.f11982c = f;
    }

    /* renamed from: s */
    private void m17446s(float f) {
        this.f11983d = f;
    }

    /* renamed from: t */
    private void m17445t(float f) {
        this.f11980a = f;
    }

    /* renamed from: u */
    private void m17444u(float f) {
        this.f11981b = f;
    }

    /* renamed from: a */
    public void m17464a(float f, float f2, float f3, float f4, float f5, float f6) {
        C2650d c2650d = new C2650d(f, f2, f3, f4);
        c2650d.m17425s(f5);
        c2650d.m17424t(f6);
        this.f11986g.add(c2650d);
        C2648b c2648b = new C2648b(c2650d);
        float f7 = f5 + f6;
        boolean z = f6 < 0.0f;
        if (z) {
            f5 = (f5 + 180.0f) % 360.0f;
        }
        m17462c(c2648b, f5, z ? (180.0f + f7) % 360.0f : f7);
        double d = f7;
        m17447r(((f + f3) * 0.5f) + (((f3 - f) / 2.0f) * ((float) Math.cos(Math.toRadians(d)))));
        m17446s(((f2 + f4) * 0.5f) + (((f4 - f2) / 2.0f) * ((float) Math.sin(Math.toRadians(d)))));
    }

    /* renamed from: d */
    public void m17461d(Matrix matrix, Path path) {
        int size = this.f11986g.size();
        for (int i = 0; i < size; i++) {
            this.f11986g.get(i).mo17418a(matrix, path);
        }
    }

    /* renamed from: e */
    public boolean m17460e() {
        return this.f11988i;
    }

    /* renamed from: f */
    public AbstractC2653g m17459f(Matrix matrix) {
        m17463b(m17457h());
        return new C2647a(new ArrayList(this.f11987h), new Matrix(matrix));
    }

    /* renamed from: i */
    public float m17456i() {
        return this.f11982c;
    }

    /* renamed from: j */
    public float m17455j() {
        return this.f11983d;
    }

    /* renamed from: k */
    public float m17454k() {
        return this.f11980a;
    }

    /* renamed from: l */
    public float m17453l() {
        return this.f11981b;
    }

    /* renamed from: m */
    public void m17452m(float f, float f2) {
        C2651e c2651e = new C2651e();
        c2651e.f12003b = f;
        c2651e.f12004c = f2;
        this.f11986g.add(c2651e);
        C2649c c2649c = new C2649c(c2651e, m17456i(), m17455j());
        m17462c(c2649c, c2649c.m17443c() + 270.0f, c2649c.m17443c() + 270.0f);
        m17447r(f);
        m17446s(f2);
    }

    /* renamed from: n */
    public void m17451n(float f, float f2) {
        m17450o(f, f2, 270.0f, 0.0f);
    }

    /* renamed from: o */
    public void m17450o(float f, float f2, float f3, float f4) {
        m17445t(f);
        m17444u(f2);
        m17447r(f);
        m17446s(f2);
        m17449p(f3);
        m17448q((f3 + f4) % 360.0f);
        this.f11986g.clear();
        this.f11987h.clear();
        this.f11988i = false;
    }
}
