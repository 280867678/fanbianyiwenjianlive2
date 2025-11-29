package p063c.p118i.p119a.p166b.p180y;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
import p063c.p118i.p119a.p166b.p179x.C2579a;

/* renamed from: c.i.a.b.y.o */
/* loaded from: classes.dex */
public class C2604o {
    @Deprecated

    /* renamed from: a */
    public float f11946a;
    @Deprecated

    /* renamed from: b */
    public float f11947b;
    @Deprecated

    /* renamed from: c */
    public float f11948c;
    @Deprecated

    /* renamed from: d */
    public float f11949d;
    @Deprecated

    /* renamed from: e */
    public float f11950e;
    @Deprecated

    /* renamed from: f */
    public float f11951f;

    /* renamed from: g */
    private final List<AbstractC2610f> f11952g = new ArrayList();

    /* renamed from: h */
    private final List<AbstractC2611g> f11953h = new ArrayList();

    /* renamed from: i */
    private boolean f11954i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.a.b.y.o$a */
    /* loaded from: classes.dex */
    public class C2605a extends AbstractC2611g {

        /* renamed from: b */
        final /* synthetic */ List f11955b;

        /* renamed from: c */
        final /* synthetic */ Matrix f11956c;

        C2605a(List list, Matrix matrix) {
            C2604o.this = r1;
            this.f11955b = list;
            this.f11956c = matrix;
        }

        @Override // p063c.p118i.p119a.p166b.p180y.C2604o.AbstractC2611g
        /* renamed from: a */
        public void mo9396a(Matrix matrix, C2579a c2579a, int i, Canvas canvas) {
            for (AbstractC2611g abstractC2611g : this.f11955b) {
                abstractC2611g.mo9396a(this.f11956c, c2579a, i, canvas);
            }
        }
    }

    /* renamed from: c.i.a.b.y.o$b */
    /* loaded from: classes.dex */
    public static class C2606b extends AbstractC2611g {

        /* renamed from: b */
        private final C2608d f11958b;

        public C2606b(C2608d c2608d) {
            this.f11958b = c2608d;
        }

        @Override // p063c.p118i.p119a.p166b.p180y.C2604o.AbstractC2611g
        /* renamed from: a */
        public void mo9396a(Matrix matrix, C2579a c2579a, int i, Canvas canvas) {
            c2579a.mo9269a(canvas, matrix, new RectF(this.f11958b.m13016k(), this.f11958b.m13020o(), this.f11958b.m13017l(), this.f11958b.m13015j()), i, this.f11958b.m13018m(), this.f11958b.m13019n());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.a.b.y.o$c */
    /* loaded from: classes.dex */
    public static class C2607c extends AbstractC2611g {

        /* renamed from: b */
        private final C2609e f11959b;

        /* renamed from: c */
        private final float f11960c;

        /* renamed from: d */
        private final float f11961d;

        public C2607c(C2609e c2609e, float f, float f2) {
            this.f11959b = c2609e;
            this.f11960c = f;
            this.f11961d = f2;
        }

        @Override // p063c.p118i.p119a.p166b.p180y.C2604o.AbstractC2611g
        /* renamed from: a */
        public void mo9396a(Matrix matrix, C2579a c2579a, int i, Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f11959b.f11970c - this.f11961d, this.f11959b.f11969b - this.f11960c), 0.0f);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.preTranslate(this.f11960c, this.f11961d);
            matrix2.preRotate(mo9397c());
            c2579a.mo9270b(canvas, matrix2, rectF, i);
        }

        /* renamed from: c */
        float mo9397c() {
            return (float) Math.toDegrees(Math.atan((this.f11959b.f11970c - this.f11961d) / (this.f11959b.f11969b - this.f11960c)));
        }
    }

    /* renamed from: c.i.a.b.y.o$d */
    /* loaded from: classes.dex */
    public static class C2608d extends AbstractC2610f {

        /* renamed from: b */
        private static final RectF f11962b = new RectF();
        @Deprecated

        /* renamed from: c */
        public float f11963c;
        @Deprecated

        /* renamed from: d */
        public float f11964d;
        @Deprecated

        /* renamed from: e */
        public float f11965e;
        @Deprecated

        /* renamed from: f */
        public float f11966f;
        @Deprecated

        /* renamed from: g */
        public float f11967g;
        @Deprecated

        /* renamed from: h */
        public float f11968h;

        public C2608d(float f, float f2, float f3, float f4) {
            m13022q(f);
            m13026u(f2);
            m13023r(f3);
            m13021p(f4);
        }

        /* renamed from: j */
        public float m13015j() {
            return this.f11966f;
        }

        /* renamed from: k */
        public float m13016k() {
            return this.f11963c;
        }

        /* renamed from: l */
        public float m13017l() {
            return this.f11965e;
        }

        /* renamed from: m */
        public float m13018m() {
            return this.f11967g;
        }

        /* renamed from: n */
        public float m13019n() {
            return this.f11968h;
        }

        /* renamed from: o */
        public float m13020o() {
            return this.f11964d;
        }

        /* renamed from: p */
        private void m13021p(float f) {
            this.f11966f = f;
        }

        /* renamed from: q */
        private void m13022q(float f) {
            this.f11963c = f;
        }

        /* renamed from: r */
        private void m13023r(float f) {
            this.f11965e = f;
        }

        /* renamed from: s */
        public void m13024s(float f) {
            this.f11967g = f;
        }

        /* renamed from: t */
        public void m13025t(float f) {
            this.f11968h = f;
        }

        /* renamed from: u */
        private void m13026u(float f) {
            this.f11964d = f;
        }

        @Override // p063c.p118i.p119a.p166b.p180y.C2604o.AbstractC2610f
        /* renamed from: a */
        public void mo9398a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f11971a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f11962b;
            rectF.set(m13016k(), m13020o(), m13017l(), m13015j());
            path.arcTo(rectF, m13018m(), m13019n(), false);
            path.transform(matrix);
        }
    }

    /* renamed from: c.i.a.b.y.o$e */
    /* loaded from: classes.dex */
    public static class C2609e extends AbstractC2610f {

        /* renamed from: b */
        private float f11969b;

        /* renamed from: c */
        private float f11970c;

        @Override // p063c.p118i.p119a.p166b.p180y.C2604o.AbstractC2610f
        /* renamed from: a */
        public void mo9398a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f11971a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f11969b, this.f11970c);
            path.transform(matrix);
        }
    }

    /* renamed from: c.i.a.b.y.o$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2610f {

        /* renamed from: a */
        protected final Matrix f11971a = new Matrix();

        /* renamed from: a */
        public abstract void mo9398a(Matrix matrix, Path path);
    }

    /* renamed from: c.i.a.b.y.o$g */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2611g {

        /* renamed from: a */
        static final Matrix f11972a = new Matrix();

        AbstractC2611g() {
        }

        /* renamed from: a */
        public abstract void mo9396a(Matrix matrix, C2579a c2579a, int i, Canvas canvas);

        /* renamed from: b */
        public final void mo9399b(C2579a c2579a, int i, Canvas canvas) {
            mo9396a(f11972a, c2579a, i, canvas);
        }
    }

    public C2604o() {
        mo9394n(0.0f, 0.0f);
    }

    /* renamed from: b */
    private void m12982b(float f) {
        if (m12984g() == f) {
            return;
        }
        float m12984g = ((f - m12984g()) + 360.0f) % 360.0f;
        if (m12984g > 180.0f) {
            return;
        }
        C2608d c2608d = new C2608d(mo9389i(), mo9390j(), mo9389i(), mo9390j());
        c2608d.m13024s(m12984g());
        c2608d.m13025t(m12984g);
        this.f11953h.add(new C2606b(c2608d));
        m12986p(f);
    }

    /* renamed from: c */
    private void m12983c(AbstractC2611g abstractC2611g, float f, float f2) {
        m12982b(f);
        this.f11953h.add(abstractC2611g);
        m12986p(f2);
    }

    /* renamed from: g */
    private float m12984g() {
        return this.f11950e;
    }

    /* renamed from: h */
    private float m12985h() {
        return this.f11951f;
    }

    /* renamed from: p */
    private void m12986p(float f) {
        this.f11950e = f;
    }

    /* renamed from: q */
    private void m12987q(float f) {
        this.f11951f = f;
    }

    /* renamed from: r */
    private void m12988r(float f) {
        this.f11948c = f;
    }

    /* renamed from: s */
    private void m12989s(float f) {
        this.f11949d = f;
    }

    /* renamed from: t */
    private void m12990t(float f) {
        this.f11946a = f;
    }

    /* renamed from: u */
    private void m12991u(float f) {
        this.f11947b = f;
    }

    /* renamed from: a */
    public void mo9385a(float f, float f2, float f3, float f4, float f5, float f6) {
        C2608d c2608d = new C2608d(f, f2, f3, f4);
        c2608d.m13024s(f5);
        c2608d.m13025t(f6);
        this.f11952g.add(c2608d);
        C2606b c2606b = new C2606b(c2608d);
        float f7 = f5 + f6;
        boolean z = f6 < 0.0f;
        if (z) {
            f5 = (f5 + 180.0f) % 360.0f;
        }
        m12983c(c2606b, f5, z ? (180.0f + f7) % 360.0f : f7);
        double d = f7;
        m12988r(((f + f3) * 0.5f) + (((f3 - f) / 2.0f) * ((float) Math.cos(Math.toRadians(d)))));
        m12989s(((f2 + f4) * 0.5f) + (((f4 - f2) / 2.0f) * ((float) Math.sin(Math.toRadians(d)))));
    }

    /* renamed from: d */
    public void mo9386d(Matrix matrix, Path path) {
        int size = this.f11952g.size();
        for (int i = 0; i < size; i++) {
            this.f11952g.get(i).mo9398a(matrix, path);
        }
    }

    /* renamed from: e */
    public boolean mo9387e() {
        return this.f11954i;
    }

    /* renamed from: f */
    public AbstractC2611g mo9388f(Matrix matrix) {
        m12982b(m12985h());
        return new C2605a(new ArrayList(this.f11953h), new Matrix(matrix));
    }

    /* renamed from: i */
    public float mo9389i() {
        return this.f11948c;
    }

    /* renamed from: j */
    public float mo9390j() {
        return this.f11949d;
    }

    /* renamed from: k */
    public float mo9391k() {
        return this.f11946a;
    }

    /* renamed from: l */
    public float mo9392l() {
        return this.f11947b;
    }

    /* renamed from: m */
    public void mo9393m(float f, float f2) {
        C2609e c2609e = new C2609e();
        c2609e.f11969b = f;
        c2609e.f11970c = f2;
        this.f11952g.add(c2609e);
        C2607c c2607c = new C2607c(c2609e, mo9389i(), mo9390j());
        m12983c(c2607c, c2607c.mo9397c() + 270.0f, c2607c.mo9397c() + 270.0f);
        m12988r(f);
        m12989s(f2);
    }

    /* renamed from: n */
    public void mo9394n(float f, float f2) {
        mo9395o(f, f2, 270.0f, 0.0f);
    }

    /* renamed from: o */
    public void mo9395o(float f, float f2, float f3, float f4) {
        m12990t(f);
        m12991u(f2);
        m12988r(f);
        m12989s(f2);
        m12986p(f3);
        m12987q((f3 + f4) % 360.0f);
        this.f11952g.clear();
        this.f11953h.clear();
        this.f11954i = false;
    }
}
