package p063c.p118i.p119a.p120a.p126g2;

import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1843w;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.g2.w */
/* loaded from: classes.dex */
public interface AbstractC1843w {

    /* renamed from: c.i.a.a.g2.w$a */
    /* loaded from: classes.dex */
    public static class C1844a {

        /* renamed from: a */
        public final int f7925a;

        /* renamed from: b */
        public final AbstractC2216e0.C2217a f7926b;

        /* renamed from: c */
        private final CopyOnWriteArrayList<C1845a> f7927c;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c.i.a.a.g2.w$a$a */
        /* loaded from: classes.dex */
        public static final class C1845a {

            /* renamed from: a */
            public Handler f7928a;

            /* renamed from: b */
            public AbstractC1843w f7929b;

            public C1845a(Handler handler, AbstractC1843w abstractC1843w) {
                this.f7928a = handler;
                this.f7929b = abstractC1843w;
            }
        }

        public C1844a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        private C1844a(CopyOnWriteArrayList<C1845a> copyOnWriteArrayList, int i, AbstractC2216e0.C2217a c2217a) {
            this.f7927c = copyOnWriteArrayList;
            this.f7925a = i;
            this.f7926b = c2217a;
        }

        /* renamed from: h */
        public /* synthetic */ void m19629i(AbstractC1843w abstractC1843w) {
            abstractC1843w.mo18280d(this.f7925a, this.f7926b);
        }

        /* renamed from: j */
        public /* synthetic */ void m19627k(AbstractC1843w abstractC1843w) {
            abstractC1843w.mo18282b(this.f7925a, this.f7926b);
        }

        /* renamed from: l */
        public /* synthetic */ void m19625m(AbstractC1843w abstractC1843w) {
            abstractC1843w.mo18278f(this.f7925a, this.f7926b);
        }

        /* renamed from: n */
        public /* synthetic */ void m19623o(AbstractC1843w abstractC1843w) {
            abstractC1843w.mo18281c(this.f7925a, this.f7926b);
        }

        /* renamed from: p */
        public /* synthetic */ void m19621q(AbstractC1843w abstractC1843w, Exception exc) {
            abstractC1843w.mo18283a(this.f7925a, this.f7926b, exc);
        }

        /* renamed from: r */
        public /* synthetic */ void m19619s(AbstractC1843w abstractC1843w) {
            abstractC1843w.mo18279e(this.f7925a, this.f7926b);
        }

        /* renamed from: a */
        public void m19637a(Handler handler, AbstractC1843w abstractC1843w) {
            C2445f.m17560e(handler);
            C2445f.m17560e(abstractC1843w);
            this.f7927c.add(new C1845a(handler, abstractC1843w));
        }

        /* renamed from: b */
        public void m19636b() {
            Iterator<C1845a> it = this.f7927c.iterator();
            while (it.hasNext()) {
                C1845a next = it.next();
                final AbstractC1843w abstractC1843w = next.f7929b;
                C2476p0.m17444F0(next.f7928a, new Runnable() { // from class: c.i.a.a.g2.h
                    {
                        AbstractC1843w.C1844a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1843w.C1844a.this.m19629i(abstractC1843w);
                    }
                });
            }
        }

        /* renamed from: c */
        public void m19635c() {
            Iterator<C1845a> it = this.f7927c.iterator();
            while (it.hasNext()) {
                C1845a next = it.next();
                final AbstractC1843w abstractC1843w = next.f7929b;
                C2476p0.m17444F0(next.f7928a, new Runnable() { // from class: c.i.a.a.g2.g
                    {
                        AbstractC1843w.C1844a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1843w.C1844a.this.m19627k(abstractC1843w);
                    }
                });
            }
        }

        /* renamed from: d */
        public void m19634d() {
            Iterator<C1845a> it = this.f7927c.iterator();
            while (it.hasNext()) {
                C1845a next = it.next();
                final AbstractC1843w abstractC1843w = next.f7929b;
                C2476p0.m17444F0(next.f7928a, new Runnable() { // from class: c.i.a.a.g2.i
                    {
                        AbstractC1843w.C1844a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1843w.C1844a.this.m19625m(abstractC1843w);
                    }
                });
            }
        }

        /* renamed from: e */
        public void m19633e() {
            Iterator<C1845a> it = this.f7927c.iterator();
            while (it.hasNext()) {
                C1845a next = it.next();
                final AbstractC1843w abstractC1843w = next.f7929b;
                C2476p0.m17444F0(next.f7928a, new Runnable() { // from class: c.i.a.a.g2.e
                    {
                        AbstractC1843w.C1844a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1843w.C1844a.this.m19623o(abstractC1843w);
                    }
                });
            }
        }

        /* renamed from: f */
        public void m19632f(final Exception exc) {
            Iterator<C1845a> it = this.f7927c.iterator();
            while (it.hasNext()) {
                C1845a next = it.next();
                final AbstractC1843w abstractC1843w = next.f7929b;
                C2476p0.m17444F0(next.f7928a, new Runnable() { // from class: c.i.a.a.g2.j
                    {
                        AbstractC1843w.C1844a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1843w.C1844a.this.m19621q(abstractC1843w, exc);
                    }
                });
            }
        }

        /* renamed from: g */
        public void m19631g() {
            Iterator<C1845a> it = this.f7927c.iterator();
            while (it.hasNext()) {
                C1845a next = it.next();
                final AbstractC1843w abstractC1843w = next.f7929b;
                C2476p0.m17444F0(next.f7928a, new Runnable() { // from class: c.i.a.a.g2.f
                    {
                        AbstractC1843w.C1844a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1843w.C1844a.this.m19619s(abstractC1843w);
                    }
                });
            }
        }

        /* renamed from: t */
        public C1844a m19618t(int i, AbstractC2216e0.C2217a c2217a) {
            return new C1844a(this.f7927c, i, c2217a);
        }
    }

    /* renamed from: a */
    void mo18283a(int i, AbstractC2216e0.C2217a c2217a, Exception exc);

    /* renamed from: b */
    void mo18282b(int i, AbstractC2216e0.C2217a c2217a);

    /* renamed from: c */
    void mo18281c(int i, AbstractC2216e0.C2217a c2217a);

    /* renamed from: d */
    void mo18280d(int i, AbstractC2216e0.C2217a c2217a);

    /* renamed from: e */
    void mo18279e(int i, AbstractC2216e0.C2217a c2217a);

    /* renamed from: f */
    void mo18278f(int i, AbstractC2216e0.C2217a c2217a);
}
