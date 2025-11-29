package com.google.android.exoplayer2.source;

import android.os.Handler;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public interface MediaSourceEventListener {

    /* loaded from: classes.dex */
    public static class EventDispatcher {

        /* renamed from: a */
        public final int f16645a;
        @Nullable

        /* renamed from: b */
        public final MediaSource.MediaPeriodId f16646b;

        /* renamed from: c */
        public final CopyOnWriteArrayList<ListenerAndHandler> f16647c;

        /* renamed from: d */
        public final long f16648d;

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes.dex */
        public static final class ListenerAndHandler {

            /* renamed from: a */
            public Handler f16649a;

            /* renamed from: b */
            public MediaSourceEventListener f16650b;

            public ListenerAndHandler(Handler handler, MediaSourceEventListener mediaSourceEventListener) {
                this.f16649a = handler;
                this.f16650b = mediaSourceEventListener;
            }
        }

        public EventDispatcher() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        @CheckResult
        /* renamed from: a */
        public EventDispatcher m28162a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, long j) {
            return new EventDispatcher(this.f16647c, i, mediaPeriodId, j);
        }

        /* renamed from: b */
        public void m28147b(LoadEventInfo loadEventInfo, int i) {
            m28146b(loadEventInfo, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        /* renamed from: c */
        public void m28142c(LoadEventInfo loadEventInfo, int i) {
            m28141c(loadEventInfo, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public EventDispatcher(CopyOnWriteArrayList<ListenerAndHandler> copyOnWriteArrayList, int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, long j) {
            this.f16647c = copyOnWriteArrayList;
            this.f16645a = i;
            this.f16646b = mediaPeriodId;
            this.f16648d = j;
        }

        /* renamed from: a */
        public void m28160a(Handler handler, MediaSourceEventListener mediaSourceEventListener) {
            Assertions.m25717a(handler);
            Assertions.m25717a(mediaSourceEventListener);
            this.f16647c.add(new ListenerAndHandler(handler, mediaSourceEventListener));
        }

        /* renamed from: b */
        public void m28146b(LoadEventInfo loadEventInfo, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2) {
            m28145b(loadEventInfo, new MediaLoadData(i, i2, format, i3, obj, m28161a(j), m28161a(j2)));
        }

        /* renamed from: c */
        public void m28141c(LoadEventInfo loadEventInfo, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2) {
            m28140c(loadEventInfo, new MediaLoadData(i, i2, format, i3, obj, m28161a(j), m28161a(j2)));
        }

        /* renamed from: a */
        public void m28152a(MediaSourceEventListener mediaSourceEventListener) {
            Iterator<ListenerAndHandler> it = this.f16647c.iterator();
            while (it.hasNext()) {
                ListenerAndHandler next = it.next();
                if (next.f16650b == mediaSourceEventListener) {
                    this.f16647c.remove(next);
                }
            }
        }

        /* renamed from: b */
        public void m28145b(final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            Iterator<ListenerAndHandler> it = this.f16647c.iterator();
            while (it.hasNext()) {
                ListenerAndHandler next = it.next();
                final MediaSourceEventListener mediaSourceEventListener = next.f16650b;
                Util.m25347a(next.f16649a, new Runnable() { // from class: c.b.a.a.j.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.EventDispatcher.this.m28143b(mediaSourceEventListener, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        /* renamed from: c */
        public void m28140c(final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            Iterator<ListenerAndHandler> it = this.f16647c.iterator();
            while (it.hasNext()) {
                ListenerAndHandler next = it.next();
                final MediaSourceEventListener mediaSourceEventListener = next.f16650b;
                Util.m25347a(next.f16649a, new Runnable() { // from class: c.b.a.a.j.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.EventDispatcher.this.m28139c(mediaSourceEventListener, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m28159a(LoadEventInfo loadEventInfo, int i) {
            m28158a(loadEventInfo, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        /* renamed from: a */
        public void m28158a(LoadEventInfo loadEventInfo, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2) {
            m28155a(loadEventInfo, new MediaLoadData(i, i2, format, i3, obj, m28161a(j), m28161a(j2)));
        }

        /* renamed from: b */
        public /* synthetic */ void m28143b(MediaSourceEventListener mediaSourceEventListener, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            mediaSourceEventListener.mo42c(this.f16645a, this.f16646b, loadEventInfo, mediaLoadData);
        }

        /* renamed from: c */
        public /* synthetic */ void m28139c(MediaSourceEventListener mediaSourceEventListener, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            mediaSourceEventListener.mo47b(this.f16645a, this.f16646b, loadEventInfo, mediaLoadData);
        }

        /* renamed from: b */
        public void m28144b(final MediaLoadData mediaLoadData) {
            MediaSource.MediaPeriodId mediaPeriodId = this.f16646b;
            Assertions.m25717a(mediaPeriodId);
            final MediaSource.MediaPeriodId mediaPeriodId2 = mediaPeriodId;
            Iterator<ListenerAndHandler> it = this.f16647c.iterator();
            while (it.hasNext()) {
                ListenerAndHandler next = it.next();
                final MediaSourceEventListener mediaSourceEventListener = next.f16650b;
                Util.m25347a(next.f16649a, new Runnable() { // from class: c.b.a.a.j.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.EventDispatcher.this.m28148a(mediaSourceEventListener, mediaPeriodId2, mediaLoadData);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m28155a(final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            Iterator<ListenerAndHandler> it = this.f16647c.iterator();
            while (it.hasNext()) {
                ListenerAndHandler next = it.next();
                final MediaSourceEventListener mediaSourceEventListener = next.f16650b;
                Util.m25347a(next.f16649a, new Runnable() { // from class: c.b.a.a.j.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.EventDispatcher.this.m28151a(mediaSourceEventListener, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        /* renamed from: a */
        public /* synthetic */ void m28151a(MediaSourceEventListener mediaSourceEventListener, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            mediaSourceEventListener.mo55a(this.f16645a, this.f16646b, loadEventInfo, mediaLoadData);
        }

        /* renamed from: a */
        public void m28156a(LoadEventInfo loadEventInfo, int i, IOException iOException, boolean z) {
            m28157a(loadEventInfo, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
        }

        /* renamed from: a */
        public void m28157a(LoadEventInfo loadEventInfo, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, IOException iOException, boolean z) {
            m28154a(loadEventInfo, new MediaLoadData(i, i2, format, i3, obj, m28161a(j), m28161a(j2)), iOException, z);
        }

        /* renamed from: a */
        public void m28154a(final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData, final IOException iOException, final boolean z) {
            Iterator<ListenerAndHandler> it = this.f16647c.iterator();
            while (it.hasNext()) {
                ListenerAndHandler next = it.next();
                final MediaSourceEventListener mediaSourceEventListener = next.f16650b;
                Util.m25347a(next.f16649a, new Runnable() { // from class: c.b.a.a.j.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.EventDispatcher.this.m28150a(mediaSourceEventListener, loadEventInfo, mediaLoadData, iOException, z);
                    }
                });
            }
        }

        /* renamed from: a */
        public /* synthetic */ void m28150a(MediaSourceEventListener mediaSourceEventListener, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z) {
            mediaSourceEventListener.mo54a(this.f16645a, this.f16646b, loadEventInfo, mediaLoadData, iOException, z);
        }

        /* renamed from: a */
        public void m28164a(int i, long j, long j2) {
            m28144b(new MediaLoadData(1, i, null, 3, null, m28161a(j), m28161a(j2)));
        }

        /* renamed from: a */
        public /* synthetic */ void m28148a(MediaSourceEventListener mediaSourceEventListener, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
            mediaSourceEventListener.mo46b(this.f16645a, mediaPeriodId, mediaLoadData);
        }

        /* renamed from: a */
        public void m28163a(int i, @Nullable Format format, int i2, @Nullable Object obj, long j) {
            m28153a(new MediaLoadData(1, i, format, i2, obj, m28161a(j), -9223372036854775807L));
        }

        /* renamed from: a */
        public void m28153a(final MediaLoadData mediaLoadData) {
            Iterator<ListenerAndHandler> it = this.f16647c.iterator();
            while (it.hasNext()) {
                ListenerAndHandler next = it.next();
                final MediaSourceEventListener mediaSourceEventListener = next.f16650b;
                Util.m25347a(next.f16649a, new Runnable() { // from class: c.b.a.a.j.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.EventDispatcher.this.m28149a(mediaSourceEventListener, mediaLoadData);
                    }
                });
            }
        }

        /* renamed from: a */
        public /* synthetic */ void m28149a(MediaSourceEventListener mediaSourceEventListener, MediaLoadData mediaLoadData) {
            mediaSourceEventListener.mo53a(this.f16645a, this.f16646b, mediaLoadData);
        }

        /* renamed from: a */
        public final long m28161a(long j) {
            long b = C2980C.m30773b(j);
            if (b == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.f16648d + b;
        }
    }

    /* renamed from: a */
    void mo55a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData);

    /* renamed from: a */
    void mo54a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z);

    /* renamed from: a */
    void mo53a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData);

    /* renamed from: b */
    void mo47b(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData);

    /* renamed from: b */
    void mo46b(int i, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData);

    /* renamed from: c */
    void mo42c(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData);
}
