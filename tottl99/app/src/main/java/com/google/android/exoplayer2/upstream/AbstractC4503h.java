package com.google.android.exoplayer2.upstream;

import android.os.Handler;
import com.google.android.exoplayer2.upstream.AbstractC4503h;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: com.google.android.exoplayer2.upstream.h */
/* loaded from: classes.dex */
public interface AbstractC4503h {

    /* renamed from: com.google.android.exoplayer2.upstream.h$a */
    /* loaded from: classes.dex */
    public interface AbstractC4504a {

        /* renamed from: com.google.android.exoplayer2.upstream.h$a$a */
        /* loaded from: classes.dex */
        public static final class C4505a {

            /* renamed from: a */
            private final CopyOnWriteArrayList<C4506a> f17372a = new CopyOnWriteArrayList<>();

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: com.google.android.exoplayer2.upstream.h$a$a$a */
            /* loaded from: classes.dex */
            public static final class C4506a {

                /* renamed from: a */
                private final Handler f17373a;

                /* renamed from: b */
                private final AbstractC4504a f17374b;

                /* renamed from: c */
                private boolean f17375c;

                public C4506a(Handler handler, AbstractC4504a abstractC4504a) {
                    this.f17373a = handler;
                    this.f17374b = abstractC4504a;
                }

                /* renamed from: d */
                public void mo15748d() {
                    this.f17375c = true;
                }
            }

            /* renamed from: a */
            public void mo15745a(Handler handler, AbstractC4504a abstractC4504a) {
                C2427f.m11766e(handler);
                C2427f.m11766e(abstractC4504a);
                mo15747d(abstractC4504a);
                this.f17372a.add(new C4506a(handler, abstractC4504a));
            }

            /* renamed from: b */
            public void mo15746b(final int i, final long j, final long j2) {
                Iterator<C4506a> it = this.f17372a.iterator();
                while (it.hasNext()) {
                    final C4506a next = it.next();
                    if (!next.f17375c) {
                        next.f17373a.post(new Runnable() { // from class: com.google.android.exoplayer2.upstream.a
                            @Override // java.lang.Runnable
                            public final void run() {
                                AbstractC4503h.AbstractC4504a.C4505a.C4506a.this.f17374b.onBandwidthSample(i, j, j2);
                            }
                        });
                    }
                }
            }

            /* renamed from: d */
            public void mo15747d(AbstractC4504a abstractC4504a) {
                Iterator<C4506a> it = this.f17372a.iterator();
                while (it.hasNext()) {
                    C4506a next = it.next();
                    if (next.f17374b == abstractC4504a) {
                        next.mo15748d();
                        this.f17372a.remove(next);
                    }
                }
            }
        }

        void onBandwidthSample(int i, long j, long j2);
    }

    /* renamed from: c */
    AbstractC4517l0 mo15741c();

    /* renamed from: d */
    void mo15742d(AbstractC4504a abstractC4504a);

    /* renamed from: e */
    long mo15743e();

    /* renamed from: g */
    void mo15744g(Handler handler, AbstractC4504a abstractC4504a);
}
