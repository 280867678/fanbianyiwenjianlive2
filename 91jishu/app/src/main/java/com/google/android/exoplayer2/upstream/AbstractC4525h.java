package com.google.android.exoplayer2.upstream;

import android.os.Handler;
import com.google.android.exoplayer2.upstream.AbstractC4525h;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: com.google.android.exoplayer2.upstream.h */
/* loaded from: classes.dex */
public interface AbstractC4525h {

    /* renamed from: com.google.android.exoplayer2.upstream.h$a */
    /* loaded from: classes.dex */
    public interface AbstractC4526a {

        /* renamed from: com.google.android.exoplayer2.upstream.h$a$a */
        /* loaded from: classes.dex */
        public static final class C4527a {

            /* renamed from: a */
            private final CopyOnWriteArrayList<C4528a> f17385a = new CopyOnWriteArrayList<>();

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: com.google.android.exoplayer2.upstream.h$a$a$a */
            /* loaded from: classes.dex */
            public static final class C4528a {

                /* renamed from: a */
                private final Handler f17386a;

                /* renamed from: b */
                private final AbstractC4526a f17387b;

                /* renamed from: c */
                private boolean f17388c;

                public C4528a(Handler handler, AbstractC4526a abstractC4526a) {
                    this.f17386a = handler;
                    this.f17387b = abstractC4526a;
                }

                /* renamed from: d */
                public void m11200d() {
                    this.f17388c = true;
                }
            }

            /* renamed from: a */
            public void m11207a(Handler handler, AbstractC4526a abstractC4526a) {
                C2445f.m17560e(handler);
                C2445f.m17560e(abstractC4526a);
                m11204d(abstractC4526a);
                this.f17385a.add(new C4528a(handler, abstractC4526a));
            }

            /* renamed from: b */
            public void m11206b(final int i, final long j, final long j2) {
                Iterator<C4528a> it = this.f17385a.iterator();
                while (it.hasNext()) {
                    final C4528a next = it.next();
                    if (!next.f17388c) {
                        next.f17386a.post(new Runnable() { // from class: com.google.android.exoplayer2.upstream.a
                            @Override // java.lang.Runnable
                            public final void run() {
                                AbstractC4525h.AbstractC4526a.C4527a.C4528a.this.f17387b.onBandwidthSample(i, j, j2);
                            }
                        });
                    }
                }
            }

            /* renamed from: d */
            public void m11204d(AbstractC4526a abstractC4526a) {
                Iterator<C4528a> it = this.f17385a.iterator();
                while (it.hasNext()) {
                    C4528a next = it.next();
                    if (next.f17387b == abstractC4526a) {
                        next.m11200d();
                        this.f17385a.remove(next);
                    }
                }
            }
        }

        void onBandwidthSample(int i, long j, long j2);
    }

    /* renamed from: c */
    AbstractC4539l0 mo10997c();

    /* renamed from: d */
    void mo10996d(AbstractC4526a abstractC4526a);

    /* renamed from: e */
    long mo10995e();

    /* renamed from: g */
    void mo10993g(Handler handler, AbstractC4526a abstractC4526a);
}
