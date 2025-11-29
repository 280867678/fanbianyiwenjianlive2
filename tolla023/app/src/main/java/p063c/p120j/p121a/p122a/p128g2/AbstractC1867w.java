package p063c.p120j.p121a.p122a.p128g2;

import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1867w;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.g2.w */
/* loaded from: classes.dex */
public interface AbstractC1867w {

    /* renamed from: c.j.a.a.g2.w$a */
    /* loaded from: classes.dex */
    public static class C1868a {

        /* renamed from: a */
        public final int f7953a;

        /* renamed from: b */
        public final AbstractC2240e0.C2241a f7954b;

        /* renamed from: c */
        private final CopyOnWriteArrayList<C1869a> f7955c;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c.j.a.a.g2.w$a$a */
        /* loaded from: classes.dex */
        public static final class C1869a {

            /* renamed from: a */
            public Handler f7956a;

            /* renamed from: b */
            public AbstractC1867w f7957b;

            public C1869a(Handler handler, AbstractC1867w abstractC1867w) {
                this.f7956a = handler;
                this.f7957b = abstractC1867w;
            }
        }

        public C1868a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        private C1868a(CopyOnWriteArrayList<C1869a> copyOnWriteArrayList, int i, AbstractC2240e0.C2241a c2241a) {
            this.f7955c = copyOnWriteArrayList;
            this.f7953a = i;
            this.f7954b = c2241a;
        }

        /* renamed from: h */
        public /* synthetic */ void m20636i(AbstractC1867w abstractC1867w) {
            abstractC1867w.mo19287d(this.f7953a, this.f7954b);
        }

        /* renamed from: j */
        public /* synthetic */ void m20634k(AbstractC1867w abstractC1867w) {
            abstractC1867w.mo19289b(this.f7953a, this.f7954b);
        }

        /* renamed from: l */
        public /* synthetic */ void m20632m(AbstractC1867w abstractC1867w) {
            abstractC1867w.mo19285f(this.f7953a, this.f7954b);
        }

        /* renamed from: n */
        public /* synthetic */ void m20630o(AbstractC1867w abstractC1867w) {
            abstractC1867w.mo19288c(this.f7953a, this.f7954b);
        }

        /* renamed from: p */
        public /* synthetic */ void m20628q(AbstractC1867w abstractC1867w, Exception exc) {
            abstractC1867w.mo19290a(this.f7953a, this.f7954b, exc);
        }

        /* renamed from: r */
        public /* synthetic */ void m20626s(AbstractC1867w abstractC1867w) {
            abstractC1867w.mo19286e(this.f7953a, this.f7954b);
        }

        /* renamed from: a */
        public void m20644a(Handler handler, AbstractC1867w abstractC1867w) {
            C2469f.m18567e(handler);
            C2469f.m18567e(abstractC1867w);
            this.f7955c.add(new C1869a(handler, abstractC1867w));
        }

        /* renamed from: b */
        public void m20643b() {
            Iterator<C1869a> it = this.f7955c.iterator();
            while (it.hasNext()) {
                C1869a next = it.next();
                final AbstractC1867w abstractC1867w = next.f7957b;
                C2500p0.m18451F0(next.f7956a, new Runnable() { // from class: c.j.a.a.g2.h
                    {
                        AbstractC1867w.C1868a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1867w.C1868a.this.m20636i(abstractC1867w);
                    }
                });
            }
        }

        /* renamed from: c */
        public void m20642c() {
            Iterator<C1869a> it = this.f7955c.iterator();
            while (it.hasNext()) {
                C1869a next = it.next();
                final AbstractC1867w abstractC1867w = next.f7957b;
                C2500p0.m18451F0(next.f7956a, new Runnable() { // from class: c.j.a.a.g2.g
                    {
                        AbstractC1867w.C1868a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1867w.C1868a.this.m20634k(abstractC1867w);
                    }
                });
            }
        }

        /* renamed from: d */
        public void m20641d() {
            Iterator<C1869a> it = this.f7955c.iterator();
            while (it.hasNext()) {
                C1869a next = it.next();
                final AbstractC1867w abstractC1867w = next.f7957b;
                C2500p0.m18451F0(next.f7956a, new Runnable() { // from class: c.j.a.a.g2.i
                    {
                        AbstractC1867w.C1868a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1867w.C1868a.this.m20632m(abstractC1867w);
                    }
                });
            }
        }

        /* renamed from: e */
        public void m20640e() {
            Iterator<C1869a> it = this.f7955c.iterator();
            while (it.hasNext()) {
                C1869a next = it.next();
                final AbstractC1867w abstractC1867w = next.f7957b;
                C2500p0.m18451F0(next.f7956a, new Runnable() { // from class: c.j.a.a.g2.e
                    {
                        AbstractC1867w.C1868a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1867w.C1868a.this.m20630o(abstractC1867w);
                    }
                });
            }
        }

        /* renamed from: f */
        public void m20639f(final Exception exc) {
            Iterator<C1869a> it = this.f7955c.iterator();
            while (it.hasNext()) {
                C1869a next = it.next();
                final AbstractC1867w abstractC1867w = next.f7957b;
                C2500p0.m18451F0(next.f7956a, new Runnable() { // from class: c.j.a.a.g2.j
                    {
                        AbstractC1867w.C1868a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1867w.C1868a.this.m20628q(abstractC1867w, exc);
                    }
                });
            }
        }

        /* renamed from: g */
        public void m20638g() {
            Iterator<C1869a> it = this.f7955c.iterator();
            while (it.hasNext()) {
                C1869a next = it.next();
                final AbstractC1867w abstractC1867w = next.f7957b;
                C2500p0.m18451F0(next.f7956a, new Runnable() { // from class: c.j.a.a.g2.f
                    {
                        AbstractC1867w.C1868a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1867w.C1868a.this.m20626s(abstractC1867w);
                    }
                });
            }
        }

        /* renamed from: t */
        public C1868a m20625t(int i, AbstractC2240e0.C2241a c2241a) {
            return new C1868a(this.f7955c, i, c2241a);
        }
    }

    /* renamed from: a */
    void mo19290a(int i, AbstractC2240e0.C2241a c2241a, Exception exc);

    /* renamed from: b */
    void mo19289b(int i, AbstractC2240e0.C2241a c2241a);

    /* renamed from: c */
    void mo19288c(int i, AbstractC2240e0.C2241a c2241a);

    /* renamed from: d */
    void mo19287d(int i, AbstractC2240e0.C2241a c2241a);

    /* renamed from: e */
    void mo19286e(int i, AbstractC2240e0.C2241a c2241a);

    /* renamed from: f */
    void mo19285f(int i, AbstractC2240e0.C2241a c2241a);
}
