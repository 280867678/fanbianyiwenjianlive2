package p006b.p007a.p014o;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;
import p006b.p028g.p038l.AbstractC1074b0;
import p006b.p028g.p038l.C1067a0;
import p006b.p028g.p038l.C1076c0;

/* renamed from: b.a.o.h */
/* loaded from: classes.dex */
public class C0886h {

    /* renamed from: c */
    private Interpolator f4829c;

    /* renamed from: d */
    AbstractC1074b0 f4830d;

    /* renamed from: e */
    private boolean f4831e;

    /* renamed from: b */
    private long f4828b = -1;

    /* renamed from: f */
    private final C1076c0 f4832f = new C0887a();

    /* renamed from: a */
    final ArrayList<C1067a0> f4827a = new ArrayList<>();

    /* renamed from: b.a.o.h$a */
    /* loaded from: classes.dex */
    class C0887a extends C1076c0 {

        /* renamed from: a */
        private boolean f4833a = false;

        /* renamed from: b */
        private int f4834b = 0;

        C0887a() {
        }

        @Override // p006b.p028g.p038l.AbstractC1074b0
        /* renamed from: b */
        public void mo337b(View view) {
            int i = this.f4834b + 1;
            this.f4834b = i;
            if (i == C0886h.this.f4827a.size()) {
                AbstractC1074b0 abstractC1074b0 = C0886h.this.f4830d;
                if (abstractC1074b0 != null) {
                    abstractC1074b0.mo337b(null);
                }
                mo5203d();
            }
        }

        @Override // p006b.p028g.p038l.C1076c0, p006b.p028g.p038l.AbstractC1074b0
        /* renamed from: c */
        public void mo338c(View view) {
            if (this.f4833a) {
                return;
            }
            this.f4833a = true;
            AbstractC1074b0 abstractC1074b0 = C0886h.this.f4830d;
            if (abstractC1074b0 == null) {
                return;
            }
            abstractC1074b0.mo338c(null);
        }

        /* renamed from: d */
        void mo5203d() {
            this.f4834b = 0;
            this.f4833a = false;
            C0886h.this.mo5196b();
        }
    }

    /* renamed from: a */
    public void mo5195a() {
        if (!this.f4831e) {
            return;
        }
        Iterator<C1067a0> it = this.f4827a.iterator();
        while (it.hasNext()) {
            it.next().mo5927b();
        }
        this.f4831e = false;
    }

    /* renamed from: b */
    void mo5196b() {
        this.f4831e = false;
    }

    /* renamed from: c */
    public C0886h mo5197c(C1067a0 c1067a0) {
        if (!this.f4831e) {
            this.f4827a.add(c1067a0);
        }
        return this;
    }

    /* renamed from: d */
    public C0886h mo5198d(C1067a0 c1067a0, C1067a0 c1067a02) {
        this.f4827a.add(c1067a0);
        c1067a02.mo5932h(c1067a0.mo5928c());
        this.f4827a.add(c1067a02);
        return this;
    }

    /* renamed from: e */
    public C0886h mo5199e(long j) {
        if (!this.f4831e) {
            this.f4828b = j;
        }
        return this;
    }

    /* renamed from: f */
    public C0886h mo5200f(Interpolator interpolator) {
        if (!this.f4831e) {
            this.f4829c = interpolator;
        }
        return this;
    }

    /* renamed from: g */
    public C0886h mo5201g(AbstractC1074b0 abstractC1074b0) {
        if (!this.f4831e) {
            this.f4830d = abstractC1074b0;
        }
        return this;
    }

    /* renamed from: h */
    public void mo5202h() {
        if (this.f4831e) {
            return;
        }
        Iterator<C1067a0> it = this.f4827a.iterator();
        while (it.hasNext()) {
            C1067a0 next = it.next();
            long j = this.f4828b;
            if (j >= 0) {
                next.mo5929d(j);
            }
            Interpolator interpolator = this.f4829c;
            if (interpolator != null) {
                next.mo5930e(interpolator);
            }
            if (this.f4830d != null) {
                next.mo5931f(this.f4832f);
            }
            next.mo5934j();
        }
        this.f4831e = true;
    }
}
