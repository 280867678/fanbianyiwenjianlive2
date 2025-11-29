package tencent.p056b5;

import android.os.Handler;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import tencent.p056b5.DrmSessionEventListener;
import tencent.p774y6.C6958m0;
import tencent.p804z5.AbstractC7134d0;

/* renamed from: tencent.b5.w */
/* loaded from: classes.dex */
public interface DrmSessionEventListener {
    /* renamed from: a */
    default void mo246a(int i, AbstractC7134d0.C7135a aVar) {
    }

    /* renamed from: b */
    default void mo245b(int i, AbstractC7134d0.C7135a aVar, Exception exc) {
    }

    /* renamed from: c */
    default void mo244c(int i, AbstractC7134d0.C7135a aVar) {
    }

    /* renamed from: d */
    default void mo243d(int i, AbstractC7134d0.C7135a aVar, int i2) {
    }

    /* renamed from: e */
    default void mo242e(int i, AbstractC7134d0.C7135a aVar) {
    }

    /* renamed from: f */
    default void mo241f(int i, AbstractC7134d0.C7135a aVar) {
    }

    /* compiled from: DrmSessionEventListener.java */
    /* renamed from: tencent.b5.w$a */
    /* loaded from: classes.dex */
    public static class C1030a {

        /* renamed from: a */
        public final int f5850a;

        /* renamed from: b */
        public final AbstractC7134d0.C7135a f5851b;

        /* renamed from: c */
        public final CopyOnWriteArrayList<C1031a> f5852c;

        /* compiled from: DrmSessionEventListener.java */
        /* renamed from: tencent.b5.w$a$a */
        /* loaded from: classes.dex */
        public static final class C1031a {

            /* renamed from: a */
            public Handler f5853a;

            /* renamed from: b */
            public DrmSessionEventListener f5854b;

            public C1031a(Handler handler, DrmSessionEventListener wVar) {
                this.f5853a = handler;
                this.f5854b = wVar;
            }
        }

        public C1030a() {
            this.f5852c = new CopyOnWriteArrayList<>();
            this.f5850a = 0;
            this.f5851b = null;
        }

        /* renamed from: a */
        public void m9758a() {
            Iterator<C1031a> it = this.f5852c.iterator();
            while (it.hasNext()) {
                C1031a next = it.next();
                final DrmSessionEventListener wVar = next.f5854b;
                C6958m0.m639N(next.f5853a, new Runnable() { // from class: tencent.b5.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.C1030a aVar = DrmSessionEventListener.C1030a.this;
                        wVar.mo244c(aVar.f5850a, aVar.f5851b);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m9757b() {
            Iterator<C1031a> it = this.f5852c.iterator();
            while (it.hasNext()) {
                C1031a next = it.next();
                final DrmSessionEventListener wVar = next.f5854b;
                C6958m0.m639N(next.f5853a, new Runnable() { // from class: tencent.b5.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.C1030a aVar = DrmSessionEventListener.C1030a.this;
                        wVar.mo246a(aVar.f5850a, aVar.f5851b);
                    }
                });
            }
        }

        /* renamed from: c */
        public void m9756c() {
            Iterator<C1031a> it = this.f5852c.iterator();
            while (it.hasNext()) {
                C1031a next = it.next();
                final DrmSessionEventListener wVar = next.f5854b;
                C6958m0.m639N(next.f5853a, new Runnable() { // from class: tencent.b5.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.C1030a aVar = DrmSessionEventListener.C1030a.this;
                        wVar.mo241f(aVar.f5850a, aVar.f5851b);
                    }
                });
            }
        }

        /* renamed from: d */
        public void m9755d(final int i) {
            Iterator<C1031a> it = this.f5852c.iterator();
            while (it.hasNext()) {
                C1031a next = it.next();
                final DrmSessionEventListener wVar = next.f5854b;
                C6958m0.m639N(next.f5853a, new Runnable() { // from class: tencent.b5.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.C1030a aVar = DrmSessionEventListener.C1030a.this;
                        DrmSessionEventListener wVar2 = wVar;
                        int i2 = i;
                        Objects.requireNonNull(aVar);
                        Objects.requireNonNull(wVar2);
                        wVar2.mo243d(aVar.f5850a, aVar.f5851b, i2);
                    }
                });
            }
        }

        /* renamed from: e */
        public void m9754e(final Exception exc) {
            Iterator<C1031a> it = this.f5852c.iterator();
            while (it.hasNext()) {
                C1031a next = it.next();
                final DrmSessionEventListener wVar = next.f5854b;
                C6958m0.m639N(next.f5853a, new Runnable() { // from class: tencent.b5.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.C1030a aVar = DrmSessionEventListener.C1030a.this;
                        wVar.mo245b(aVar.f5850a, aVar.f5851b, exc);
                    }
                });
            }
        }

        /* renamed from: f */
        public void m9753f() {
            Iterator<C1031a> it = this.f5852c.iterator();
            while (it.hasNext()) {
                C1031a next = it.next();
                final DrmSessionEventListener wVar = next.f5854b;
                C6958m0.m639N(next.f5853a, new Runnable() { // from class: tencent.b5.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.C1030a aVar = DrmSessionEventListener.C1030a.this;
                        wVar.mo242e(aVar.f5850a, aVar.f5851b);
                    }
                });
            }
        }

        /* renamed from: g */
        public C1030a m9752g(int i, AbstractC7134d0.C7135a aVar) {
            return new C1030a(this.f5852c, i, aVar);
        }

        public C1030a(CopyOnWriteArrayList<C1031a> copyOnWriteArrayList, int i, AbstractC7134d0.C7135a aVar) {
            this.f5852c = copyOnWriteArrayList;
            this.f5850a = i;
            this.f5851b = aVar;
        }
    }
}
