package com.google.android.exoplayer2.upstream;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public interface BandwidthMeter {
    /* renamed from: a */
    long mo25989a();

    /* renamed from: a */
    void mo25985a(Handler handler, EventListener eventListener);

    /* renamed from: a */
    void mo25984a(EventListener eventListener);

    @Nullable
    /* renamed from: b */
    TransferListener mo25982b();

    /* renamed from: c */
    long mo25980c();

    /* loaded from: classes.dex */
    public interface EventListener {
        /* renamed from: b */
        void mo26027b(int i, long j, long j2);

        /* loaded from: classes.dex */
        public static final class EventDispatcher {

            /* renamed from: a */
            public final CopyOnWriteArrayList<HandlerAndListener> f19081a = new CopyOnWriteArrayList<>();

            /* JADX INFO: Access modifiers changed from: private */
            /* loaded from: classes.dex */
            public static final class HandlerAndListener {

                /* renamed from: a */
                public final Handler f19082a;

                /* renamed from: b */
                public final EventListener f19083b;

                /* renamed from: c */
                public boolean f19084c;

                public HandlerAndListener(Handler handler, EventListener eventListener) {
                    this.f19082a = handler;
                    this.f19083b = eventListener;
                }

                /* renamed from: a */
                public void m26022a() {
                    this.f19084c = true;
                }
            }

            /* renamed from: a */
            public void m26025a(Handler handler, EventListener eventListener) {
                Assertions.m25717a(handler);
                Assertions.m25717a(eventListener);
                m26023a(eventListener);
                this.f19081a.add(new HandlerAndListener(handler, eventListener));
            }

            /* renamed from: a */
            public void m26023a(EventListener eventListener) {
                Iterator<HandlerAndListener> it = this.f19081a.iterator();
                while (it.hasNext()) {
                    HandlerAndListener next = it.next();
                    if (next.f19083b == eventListener) {
                        next.m26022a();
                        this.f19081a.remove(next);
                    }
                }
            }

            /* renamed from: a */
            public void m26026a(final int i, final long j, final long j2) {
                Iterator<HandlerAndListener> it = this.f19081a.iterator();
                while (it.hasNext()) {
                    final HandlerAndListener next = it.next();
                    if (!next.f19084c) {
                        next.f19082a.post(new Runnable() { // from class: c.b.a.a.o.b
                            @Override // java.lang.Runnable
                            public final void run() {
                                BandwidthMeter.EventListener.EventDispatcher.HandlerAndListener.this.f19083b.mo26027b(i, j, j2);
                            }
                        });
                    }
                }
            }
        }
    }
}
