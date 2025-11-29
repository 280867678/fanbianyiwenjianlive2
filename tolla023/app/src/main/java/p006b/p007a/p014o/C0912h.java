package p006b.p007a.p014o;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;
import p006b.p028g.p038l.AbstractC1100b0;
import p006b.p028g.p038l.C1093a0;
import p006b.p028g.p038l.C1102c0;

/* renamed from: b.a.o.h */
/* loaded from: classes.dex */
public class C0912h {

    /* renamed from: c */
    private Interpolator f4820c;

    /* renamed from: d */
    AbstractC1100b0 f4821d;

    /* renamed from: e */
    private boolean f4822e;

    /* renamed from: b */
    private long f4819b = -1;

    /* renamed from: f */
    private final C1102c0 f4823f = new C0913a();

    /* renamed from: a */
    final ArrayList<C1093a0> f4818a = new ArrayList<>();

    /* renamed from: b.a.o.h$a */
    /* loaded from: classes.dex */
    class C0913a extends C1102c0 {

        /* renamed from: a */
        private boolean f4824a = false;

        /* renamed from: b */
        private int f4825b = 0;

        C0913a() {
        }

        @Override // p006b.p028g.p038l.AbstractC1100b0
        /* renamed from: b */
        public void mo22856b(View view) {
            int i = this.f4825b + 1;
            this.f4825b = i;
            if (i == C0912h.this.f4818a.size()) {
                AbstractC1100b0 abstractC1100b0 = C0912h.this.f4821d;
                if (abstractC1100b0 != null) {
                    abstractC1100b0.mo22856b(null);
                }
                m23658d();
            }
        }

        @Override // p006b.p028g.p038l.C1102c0, p006b.p028g.p038l.AbstractC1100b0
        /* renamed from: c */
        public void mo22853c(View view) {
            if (this.f4824a) {
                return;
            }
            this.f4824a = true;
            AbstractC1100b0 abstractC1100b0 = C0912h.this.f4821d;
            if (abstractC1100b0 == null) {
                return;
            }
            abstractC1100b0.mo22853c(null);
        }

        /* renamed from: d */
        void m23658d() {
            this.f4825b = 0;
            this.f4824a = false;
            C0912h.this.m23665b();
        }
    }

    /* renamed from: a */
    public void m23666a() {
        if (!this.f4822e) {
            return;
        }
        Iterator<C1093a0> it = this.f4818a.iterator();
        while (it.hasNext()) {
            it.next().m22879b();
        }
        this.f4822e = false;
    }

    /* renamed from: b */
    void m23665b() {
        this.f4822e = false;
    }

    /* renamed from: c */
    public C0912h m23664c(C1093a0 c1093a0) {
        if (!this.f4822e) {
            this.f4818a.add(c1093a0);
        }
        return this;
    }

    /* renamed from: d */
    public C0912h m23663d(C1093a0 c1093a0, C1093a0 c1093a02) {
        this.f4818a.add(c1093a0);
        c1093a02.m22873h(c1093a0.m22878c());
        this.f4818a.add(c1093a02);
        return this;
    }

    /* renamed from: e */
    public C0912h m23662e(long j) {
        if (!this.f4822e) {
            this.f4819b = j;
        }
        return this;
    }

    /* renamed from: f */
    public C0912h m23661f(Interpolator interpolator) {
        if (!this.f4822e) {
            this.f4820c = interpolator;
        }
        return this;
    }

    /* renamed from: g */
    public C0912h m23660g(AbstractC1100b0 abstractC1100b0) {
        if (!this.f4822e) {
            this.f4821d = abstractC1100b0;
        }
        return this;
    }

    /* renamed from: h */
    public void m23659h() {
        if (this.f4822e) {
            return;
        }
        Iterator<C1093a0> it = this.f4818a.iterator();
        while (it.hasNext()) {
            C1093a0 next = it.next();
            long j = this.f4819b;
            if (j >= 0) {
                next.m22877d(j);
            }
            Interpolator interpolator = this.f4820c;
            if (interpolator != null) {
                next.m22876e(interpolator);
            }
            if (this.f4821d != null) {
                next.m22875f(this.f4823f);
            }
            next.m22871j();
        }
        this.f4822e = true;
    }
}
