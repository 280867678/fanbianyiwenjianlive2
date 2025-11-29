package com.google.android.exoplayer2.upstream;

import android.os.Handler;
import com.google.android.exoplayer2.upstream.AbstractC4598h;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: com.google.android.exoplayer2.upstream.h */
/* loaded from: classes.dex */
public interface AbstractC4598h {

    /* renamed from: com.google.android.exoplayer2.upstream.h$a */
    /* loaded from: classes.dex */
    public interface AbstractC4599a {

        /* renamed from: com.google.android.exoplayer2.upstream.h$a$a */
        /* loaded from: classes.dex */
        public static final class C4600a {

            /* renamed from: a */
            private final CopyOnWriteArrayList<C4601a> f17558a = new CopyOnWriteArrayList<>();

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: com.google.android.exoplayer2.upstream.h$a$a$a */
            /* loaded from: classes.dex */
            public static final class C4601a {

                /* renamed from: a */
                private final Handler f17559a;

                /* renamed from: b */
                private final AbstractC4599a f17560b;

                /* renamed from: c */
                private boolean f17561c;

                public C4601a(Handler handler, AbstractC4599a abstractC4599a) {
                    this.f17559a = handler;
                    this.f17560b = abstractC4599a;
                }

                /* renamed from: d */
                public void m12110d() {
                    this.f17561c = true;
                }
            }

            /* renamed from: a */
            public void m12117a(Handler handler, AbstractC4599a abstractC4599a) {
                C2469f.m18567e(handler);
                C2469f.m18567e(abstractC4599a);
                m12114d(abstractC4599a);
                this.f17558a.add(new C4601a(handler, abstractC4599a));
            }

            /* renamed from: b */
            public void m12116b(final int i, final long j, final long j2) {
                Iterator<C4601a> it = this.f17558a.iterator();
                while (it.hasNext()) {
                    final C4601a next = it.next();
                    if (!next.f17561c) {
                        next.f17559a.post(new Runnable() { // from class: com.google.android.exoplayer2.upstream.a
                            @Override // java.lang.Runnable
                            public final void run() {
                                AbstractC4598h.AbstractC4599a.C4600a.C4601a.this.f17560b.onBandwidthSample(i, j, j2);
                            }
                        });
                    }
                }
            }

            /* renamed from: d */
            public void m12114d(AbstractC4599a abstractC4599a) {
                Iterator<C4601a> it = this.f17558a.iterator();
                while (it.hasNext()) {
                    C4601a next = it.next();
                    if (next.f17560b == abstractC4599a) {
                        next.m12110d();
                        this.f17558a.remove(next);
                    }
                }
            }
        }

        void onBandwidthSample(int i, long j, long j2);
    }

    /* renamed from: c */
    AbstractC4612l0 mo11907c();

    /* renamed from: d */
    void mo11906d(AbstractC4599a abstractC4599a);

    /* renamed from: e */
    long mo11905e();

    /* renamed from: g */
    void mo11903g(Handler handler, AbstractC4599a abstractC4599a);
}
