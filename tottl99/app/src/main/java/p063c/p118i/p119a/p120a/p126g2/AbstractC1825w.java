package p063c.p118i.p119a.p120a.p126g2;

import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1825w;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.g2.w */
/* loaded from: classes.dex */
public interface AbstractC1825w {

    /* renamed from: c.i.a.a.g2.w$a */
    /* loaded from: classes.dex */
    public static class C1826a {

        /* renamed from: a */
        public final int f7919a;

        /* renamed from: b */
        public final AbstractC2198e0.C2199a f7920b;

        /* renamed from: c */
        private final CopyOnWriteArrayList<C1827a> f7921c;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c.i.a.a.g2.w$a$a */
        /* loaded from: classes.dex */
        public static final class C1827a {

            /* renamed from: a */
            public Handler f7922a;

            /* renamed from: b */
            public AbstractC1825w f7923b;

            public C1827a(Handler handler, AbstractC1825w abstractC1825w) {
                this.f7922a = handler;
                this.f7923b = abstractC1825w;
            }
        }

        public C1826a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        private C1826a(CopyOnWriteArrayList<C1827a> copyOnWriteArrayList, int i, AbstractC2198e0.C2199a c2199a) {
            this.f7921c = copyOnWriteArrayList;
            this.f7919a = i;
            this.f7920b = c2199a;
        }

        /* renamed from: h */
        public /* synthetic */ void mo7552i(AbstractC1825w abstractC1825w) {
            abstractC1825w.mo6994d(this.f7919a, this.f7920b);
        }

        /* renamed from: j */
        public /* synthetic */ void mo7553k(AbstractC1825w abstractC1825w) {
            abstractC1825w.mo6992b(this.f7919a, this.f7920b);
        }

        /* renamed from: l */
        public /* synthetic */ void mo7554m(AbstractC1825w abstractC1825w) {
            abstractC1825w.mo6996f(this.f7919a, this.f7920b);
        }

        /* renamed from: n */
        public /* synthetic */ void mo7555o(AbstractC1825w abstractC1825w) {
            abstractC1825w.mo6993c(this.f7919a, this.f7920b);
        }

        /* renamed from: p */
        public /* synthetic */ void mo7556q(AbstractC1825w abstractC1825w, Exception exc) {
            abstractC1825w.mo6991a(this.f7919a, this.f7920b, exc);
        }

        /* renamed from: r */
        public /* synthetic */ void mo7557s(AbstractC1825w abstractC1825w) {
            abstractC1825w.mo6995e(this.f7919a, this.f7920b);
        }

        /* renamed from: a */
        public void mo7545a(Handler handler, AbstractC1825w abstractC1825w) {
            C2427f.m11766e(handler);
            C2427f.m11766e(abstractC1825w);
            this.f7921c.add(new C1827a(handler, abstractC1825w));
        }

        /* renamed from: b */
        public void mo7546b() {
            Iterator<C1827a> it = this.f7921c.iterator();
            while (it.hasNext()) {
                C1827a next = it.next();
                final AbstractC1825w abstractC1825w = next.f7923b;
                C2458p0.m11905F0(next.f7922a, new Runnable() { // from class: c.i.a.a.g2.h
                    {
                        AbstractC1825w.C1826a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1825w.C1826a.this.mo7552i(abstractC1825w);
                    }
                });
            }
        }

        /* renamed from: c */
        public void mo7547c() {
            Iterator<C1827a> it = this.f7921c.iterator();
            while (it.hasNext()) {
                C1827a next = it.next();
                final AbstractC1825w abstractC1825w = next.f7923b;
                C2458p0.m11905F0(next.f7922a, new Runnable() { // from class: c.i.a.a.g2.g
                    {
                        AbstractC1825w.C1826a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1825w.C1826a.this.mo7553k(abstractC1825w);
                    }
                });
            }
        }

        /* renamed from: d */
        public void mo7548d() {
            Iterator<C1827a> it = this.f7921c.iterator();
            while (it.hasNext()) {
                C1827a next = it.next();
                final AbstractC1825w abstractC1825w = next.f7923b;
                C2458p0.m11905F0(next.f7922a, new Runnable() { // from class: c.i.a.a.g2.i
                    {
                        AbstractC1825w.C1826a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1825w.C1826a.this.mo7554m(abstractC1825w);
                    }
                });
            }
        }

        /* renamed from: e */
        public void mo7549e() {
            Iterator<C1827a> it = this.f7921c.iterator();
            while (it.hasNext()) {
                C1827a next = it.next();
                final AbstractC1825w abstractC1825w = next.f7923b;
                C2458p0.m11905F0(next.f7922a, new Runnable() { // from class: c.i.a.a.g2.e
                    {
                        AbstractC1825w.C1826a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1825w.C1826a.this.mo7555o(abstractC1825w);
                    }
                });
            }
        }

        /* renamed from: f */
        public void mo7550f(final Exception exc) {
            Iterator<C1827a> it = this.f7921c.iterator();
            while (it.hasNext()) {
                C1827a next = it.next();
                final AbstractC1825w abstractC1825w = next.f7923b;
                C2458p0.m11905F0(next.f7922a, new Runnable() { // from class: c.i.a.a.g2.j
                    {
                        AbstractC1825w.C1826a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1825w.C1826a.this.mo7556q(abstractC1825w, exc);
                    }
                });
            }
        }

        /* renamed from: g */
        public void mo7551g() {
            Iterator<C1827a> it = this.f7921c.iterator();
            while (it.hasNext()) {
                C1827a next = it.next();
                final AbstractC1825w abstractC1825w = next.f7923b;
                C2458p0.m11905F0(next.f7922a, new Runnable() { // from class: c.i.a.a.g2.f
                    {
                        AbstractC1825w.C1826a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1825w.C1826a.this.mo7557s(abstractC1825w);
                    }
                });
            }
        }

        /* renamed from: t */
        public C1826a mo7558t(int i, AbstractC2198e0.C2199a c2199a) {
            return new C1826a(this.f7921c, i, c2199a);
        }
    }

    /* renamed from: a */
    void mo6991a(int i, AbstractC2198e0.C2199a c2199a, Exception exc);

    /* renamed from: b */
    void mo6992b(int i, AbstractC2198e0.C2199a c2199a);

    /* renamed from: c */
    void mo6993c(int i, AbstractC2198e0.C2199a c2199a);

    /* renamed from: d */
    void mo6994d(int i, AbstractC2198e0.C2199a c2199a);

    /* renamed from: e */
    void mo6995e(int i, AbstractC2198e0.C2199a c2199a);

    /* renamed from: f */
    void mo6996f(int i, AbstractC2198e0.C2199a c2199a);
}
