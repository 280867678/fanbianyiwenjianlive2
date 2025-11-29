package com.google.android.exoplayer2.drm;

import android.os.Handler;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public interface DrmSessionEventListener {

    /* loaded from: classes.dex */
    public static class EventDispatcher {

        /* renamed from: a */
        public final int f14965a;
        @Nullable

        /* renamed from: b */
        public final MediaSource.MediaPeriodId f14966b;

        /* renamed from: c */
        public final CopyOnWriteArrayList<ListenerAndHandler> f14967c;

        /* loaded from: classes.dex */
        private static final class ListenerAndHandler {

            /* renamed from: a */
            public Handler f14968a;

            /* renamed from: b */
            public DrmSessionEventListener f14969b;

            public ListenerAndHandler(Handler handler, DrmSessionEventListener drmSessionEventListener) {
                this.f14968a = handler;
                this.f14969b = drmSessionEventListener;
            }
        }

        public EventDispatcher() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        @CheckResult
        /* renamed from: a */
        public EventDispatcher m29481a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            return new EventDispatcher(this.f14967c, i, mediaPeriodId);
        }

        /* renamed from: b */
        public void m29475b() {
            Iterator<ListenerAndHandler> it = this.f14967c.iterator();
            while (it.hasNext()) {
                ListenerAndHandler next = it.next();
                final DrmSessionEventListener drmSessionEventListener = next.f14969b;
                Util.m25347a(next.f14968a, new Runnable() { // from class: c.b.a.a.d.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.EventDispatcher.this.m29474b(drmSessionEventListener);
                    }
                });
            }
        }

        /* renamed from: c */
        public void m29473c() {
            Iterator<ListenerAndHandler> it = this.f14967c.iterator();
            while (it.hasNext()) {
                ListenerAndHandler next = it.next();
                final DrmSessionEventListener drmSessionEventListener = next.f14969b;
                Util.m25347a(next.f14968a, new Runnable() { // from class: c.b.a.a.d.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.EventDispatcher.this.m29472c(drmSessionEventListener);
                    }
                });
            }
        }

        /* renamed from: d */
        public void m29471d() {
            Iterator<ListenerAndHandler> it = this.f14967c.iterator();
            while (it.hasNext()) {
                ListenerAndHandler next = it.next();
                final DrmSessionEventListener drmSessionEventListener = next.f14969b;
                Util.m25347a(next.f14968a, new Runnable() { // from class: c.b.a.a.d.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.EventDispatcher.this.m29470d(drmSessionEventListener);
                    }
                });
            }
        }

        /* renamed from: e */
        public void m29469e(DrmSessionEventListener drmSessionEventListener) {
            Iterator<ListenerAndHandler> it = this.f14967c.iterator();
            while (it.hasNext()) {
                ListenerAndHandler next = it.next();
                if (next.f14969b == drmSessionEventListener) {
                    this.f14967c.remove(next);
                }
            }
        }

        public EventDispatcher(CopyOnWriteArrayList<ListenerAndHandler> copyOnWriteArrayList, int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            this.f14967c = copyOnWriteArrayList;
            this.f14965a = i;
            this.f14966b = mediaPeriodId;
        }

        /* renamed from: a */
        public void m29480a(Handler handler, DrmSessionEventListener drmSessionEventListener) {
            Assertions.m25717a(handler);
            Assertions.m25717a(drmSessionEventListener);
            this.f14967c.add(new ListenerAndHandler(handler, drmSessionEventListener));
        }

        /* renamed from: b */
        public /* synthetic */ void m29474b(DrmSessionEventListener drmSessionEventListener) {
            drmSessionEventListener.mo28252a(this.f14965a, this.f14966b);
        }

        /* renamed from: c */
        public /* synthetic */ void m29472c(DrmSessionEventListener drmSessionEventListener) {
            drmSessionEventListener.mo28245e(this.f14965a, this.f14966b);
        }

        /* renamed from: d */
        public /* synthetic */ void m29470d(DrmSessionEventListener drmSessionEventListener) {
            drmSessionEventListener.mo28246d(this.f14965a, this.f14966b);
        }

        /* renamed from: a */
        public void m29482a(final int i) {
            Iterator<ListenerAndHandler> it = this.f14967c.iterator();
            while (it.hasNext()) {
                ListenerAndHandler next = it.next();
                final DrmSessionEventListener drmSessionEventListener = next.f14969b;
                Util.m25347a(next.f14968a, new Runnable() { // from class: c.b.a.a.d.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.EventDispatcher.this.m29478a(drmSessionEventListener, i);
                    }
                });
            }
        }

        /* renamed from: a */
        public /* synthetic */ void m29478a(DrmSessionEventListener drmSessionEventListener, int i) {
            drmSessionEventListener.mo28248b(this.f14965a, this.f14966b);
            drmSessionEventListener.mo28251a(this.f14965a, this.f14966b, i);
        }

        /* renamed from: a */
        public void m29483a() {
            Iterator<ListenerAndHandler> it = this.f14967c.iterator();
            while (it.hasNext()) {
                ListenerAndHandler next = it.next();
                final DrmSessionEventListener drmSessionEventListener = next.f14969b;
                Util.m25347a(next.f14968a, new Runnable() { // from class: c.b.a.a.d.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.EventDispatcher.this.m29479a(drmSessionEventListener);
                    }
                });
            }
        }

        /* renamed from: a */
        public /* synthetic */ void m29479a(DrmSessionEventListener drmSessionEventListener) {
            drmSessionEventListener.mo28247c(this.f14965a, this.f14966b);
        }

        /* renamed from: a */
        public void m29476a(final Exception exc) {
            Iterator<ListenerAndHandler> it = this.f14967c.iterator();
            while (it.hasNext()) {
                ListenerAndHandler next = it.next();
                final DrmSessionEventListener drmSessionEventListener = next.f14969b;
                Util.m25347a(next.f14968a, new Runnable() { // from class: c.b.a.a.d.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.EventDispatcher.this.m29477a(drmSessionEventListener, exc);
                    }
                });
            }
        }

        /* renamed from: a */
        public /* synthetic */ void m29477a(DrmSessionEventListener drmSessionEventListener, Exception exc) {
            drmSessionEventListener.mo28250a(this.f14965a, this.f14966b, exc);
        }
    }

    /* renamed from: a */
    void mo28252a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId);

    /* renamed from: a */
    void mo28251a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, int i2);

    /* renamed from: a */
    void mo28250a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, Exception exc);

    @Deprecated
    /* renamed from: b */
    void mo28248b(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId);

    /* renamed from: c */
    void mo28247c(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId);

    /* renamed from: d */
    void mo28246d(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId);

    /* renamed from: e */
    void mo28245e(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId);
}
