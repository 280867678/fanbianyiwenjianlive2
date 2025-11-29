package com.google.android.exoplayer2.source;

import android.os.Handler;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.source.CompositeMediaSource;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.UnknownNull;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class CompositeMediaSource<T> extends BaseMediaSource {

    /* renamed from: g */
    public final HashMap<T, MediaSourceAndListener<T>> f16532g = new HashMap<>();
    @Nullable

    /* renamed from: h */
    public Handler f16533h;
    @Nullable

    /* renamed from: i */
    public TransferListener f16534i;

    /* loaded from: classes.dex */
    private static final class MediaSourceAndListener<T> {

        /* renamed from: a */
        public final MediaSource f16538a;

        /* renamed from: b */
        public final MediaSource.MediaSourceCaller f16539b;

        /* renamed from: c */
        public final CompositeMediaSource<T>.ForwardingEventListener f16540c;

        public MediaSourceAndListener(MediaSource mediaSource, MediaSource.MediaSourceCaller mediaSourceCaller, CompositeMediaSource<T>.ForwardingEventListener forwardingEventListener) {
            this.f16538a = mediaSource;
            this.f16539b = mediaSourceCaller;
            this.f16540c = forwardingEventListener;
        }
    }

    /* renamed from: a */
    public int mo28230a(@UnknownNull T t, int i) {
        return i;
    }

    /* renamed from: a */
    public long m28257a(@UnknownNull T t, long j) {
        return j;
    }

    @Nullable
    /* renamed from: a */
    public MediaSource.MediaPeriodId mo27937a(@UnknownNull T t, MediaSource.MediaPeriodId mediaPeriodId) {
        return mediaPeriodId;
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    @CallSuper
    /* renamed from: a */
    public void mo12162a(@Nullable TransferListener transferListener) {
        this.f16534i = transferListener;
        this.f16533h = Util.m25365a();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    @CallSuper
    /* renamed from: b */
    public void mo12161b() throws IOException {
        for (MediaSourceAndListener<T> mediaSourceAndListener : this.f16532g.values()) {
            mediaSourceAndListener.f16538a.mo12161b();
        }
    }

    /* renamed from: b */
    public abstract void m28255a(@UnknownNull T t, MediaSource mediaSource, Timeline timeline);

    /* renamed from: c */
    public final void m28253c(@UnknownNull T t) {
        MediaSourceAndListener<T> remove = this.f16532g.remove(t);
        Assertions.m25717a(remove);
        MediaSourceAndListener<T> mediaSourceAndListener = remove;
        mediaSourceAndListener.f16538a.mo28173a(mediaSourceAndListener.f16539b);
        mediaSourceAndListener.f16538a.mo28171a((MediaSourceEventListener) mediaSourceAndListener.f16540c);
        mediaSourceAndListener.f16538a.mo28174a((DrmSessionEventListener) mediaSourceAndListener.f16540c);
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    @CallSuper
    /* renamed from: e */
    public void mo28226e() {
        for (MediaSourceAndListener<T> mediaSourceAndListener : this.f16532g.values()) {
            mediaSourceAndListener.f16538a.mo28168c(mediaSourceAndListener.f16539b);
        }
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    @CallSuper
    /* renamed from: f */
    public void mo28224f() {
        for (MediaSourceAndListener<T> mediaSourceAndListener : this.f16532g.values()) {
            mediaSourceAndListener.f16538a.mo28170b(mediaSourceAndListener.f16539b);
        }
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    @CallSuper
    /* renamed from: h */
    public void mo12158h() {
        for (MediaSourceAndListener<T> mediaSourceAndListener : this.f16532g.values()) {
            mediaSourceAndListener.f16538a.mo28173a(mediaSourceAndListener.f16539b);
            mediaSourceAndListener.f16538a.mo28171a((MediaSourceEventListener) mediaSourceAndListener.f16540c);
            mediaSourceAndListener.f16538a.mo28174a((DrmSessionEventListener) mediaSourceAndListener.f16540c);
        }
        this.f16532g.clear();
    }

    /* renamed from: a */
    public final void m28256a(@UnknownNull final T t, MediaSource mediaSource) {
        Assertions.m25714a(!this.f16532g.containsKey(t));
        MediaSource.MediaSourceCaller aVar = new MediaSource.MediaSourceCaller() { // from class: c.b.a.a.j.a
            @Override // com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller
            /* renamed from: a */
            public final void mo28165a(MediaSource mediaSource2, Timeline timeline) {
                CompositeMediaSource.this.m28255a(t, mediaSource2, timeline);
            }
        };
        ForwardingEventListener forwardingEventListener = new ForwardingEventListener(t);
        this.f16532g.put(t, new MediaSourceAndListener<>(mediaSource, aVar, forwardingEventListener));
        Handler handler = this.f16533h;
        Assertions.m25717a(handler);
        mediaSource.mo28175a(handler, (MediaSourceEventListener) forwardingEventListener);
        Handler handler2 = this.f16533h;
        Assertions.m25717a(handler2);
        mediaSource.mo28176a(handler2, (DrmSessionEventListener) forwardingEventListener);
        mediaSource.mo28172a(aVar, this.f16534i);
        if (!m28268g()) {
            mediaSource.mo28168c(aVar);
        }
    }

    /* renamed from: b */
    public final void m28254b(@UnknownNull T t) {
        MediaSourceAndListener<T> mediaSourceAndListener = this.f16532g.get(t);
        Assertions.m25717a(mediaSourceAndListener);
        MediaSourceAndListener<T> mediaSourceAndListener2 = mediaSourceAndListener;
        mediaSourceAndListener2.f16538a.mo28170b(mediaSourceAndListener2.f16539b);
    }

    /* loaded from: classes.dex */
    private final class ForwardingEventListener implements MediaSourceEventListener, DrmSessionEventListener {
        @UnknownNull

        /* renamed from: a */
        public final T f16535a;

        /* renamed from: b */
        public MediaSourceEventListener.EventDispatcher f16536b;

        /* renamed from: c */
        public DrmSessionEventListener.EventDispatcher f16537c;

        public ForwardingEventListener(@UnknownNull T t) {
            this.f16536b = CompositeMediaSource.this.m28269b((MediaSource.MediaPeriodId) null);
            this.f16537c = CompositeMediaSource.this.m28271a((MediaSource.MediaPeriodId) null);
            this.f16535a = t;
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: a */
        public void mo55a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            if (m28244f(i, mediaPeriodId)) {
                this.f16536b.m28155a(loadEventInfo, m28249a(mediaLoadData));
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        @Deprecated
        /* renamed from: b */
        public /* synthetic */ void mo28248b(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            p013c.p017b.p018a.p019a.p023d.DrmSessionEventListener.m35968a(this, i, mediaPeriodId);
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: b */
        public void mo47b(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            if (m28244f(i, mediaPeriodId)) {
                this.f16536b.m28140c(loadEventInfo, m28249a(mediaLoadData));
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: c */
        public void mo42c(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            if (m28244f(i, mediaPeriodId)) {
                this.f16536b.m28145b(loadEventInfo, m28249a(mediaLoadData));
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* renamed from: d */
        public void mo28246d(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            if (m28244f(i, mediaPeriodId)) {
                this.f16537c.m29471d();
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* renamed from: e */
        public void mo28245e(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            if (m28244f(i, mediaPeriodId)) {
                this.f16537c.m29473c();
            }
        }

        /* renamed from: f */
        public final boolean m28244f(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            MediaSource.MediaPeriodId mediaPeriodId2;
            if (mediaPeriodId != null) {
                mediaPeriodId2 = CompositeMediaSource.this.mo27937a((CompositeMediaSource) this.f16535a, mediaPeriodId);
                if (mediaPeriodId2 == null) {
                    return false;
                }
            } else {
                mediaPeriodId2 = null;
            }
            int a = CompositeMediaSource.this.mo28230a((CompositeMediaSource) this.f16535a, i);
            MediaSourceEventListener.EventDispatcher eventDispatcher = this.f16536b;
            if (eventDispatcher.f16645a != a || !Util.m25334a(eventDispatcher.f16646b, mediaPeriodId2)) {
                this.f16536b = CompositeMediaSource.this.m28273a(a, mediaPeriodId2, 0L);
            }
            DrmSessionEventListener.EventDispatcher eventDispatcher2 = this.f16537c;
            if (eventDispatcher2.f14965a == a && Util.m25334a(eventDispatcher2.f14966b, mediaPeriodId2)) {
                return true;
            }
            this.f16537c = CompositeMediaSource.this.m28274a(a, mediaPeriodId2);
            return true;
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: a */
        public void mo54a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z) {
            if (m28244f(i, mediaPeriodId)) {
                this.f16536b.m28154a(loadEventInfo, m28249a(mediaLoadData), iOException, z);
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: b */
        public void mo46b(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
            if (m28244f(i, mediaPeriodId)) {
                this.f16536b.m28144b(m28249a(mediaLoadData));
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* renamed from: c */
        public void mo28247c(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            if (m28244f(i, mediaPeriodId)) {
                this.f16537c.m29483a();
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: a */
        public void mo53a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
            if (m28244f(i, mediaPeriodId)) {
                this.f16536b.m28153a(m28249a(mediaLoadData));
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* renamed from: a */
        public void mo28251a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, int i2) {
            if (m28244f(i, mediaPeriodId)) {
                this.f16537c.m29482a(i2);
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* renamed from: a */
        public void mo28250a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, Exception exc) {
            if (m28244f(i, mediaPeriodId)) {
                this.f16537c.m29476a(exc);
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* renamed from: a */
        public void mo28252a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            if (m28244f(i, mediaPeriodId)) {
                this.f16537c.m29475b();
            }
        }

        /* renamed from: a */
        public final MediaLoadData m28249a(MediaLoadData mediaLoadData) {
            long a = CompositeMediaSource.this.m28257a((CompositeMediaSource) this.f16535a, mediaLoadData.f16633f);
            long a2 = CompositeMediaSource.this.m28257a((CompositeMediaSource) this.f16535a, mediaLoadData.f16634g);
            return (a == mediaLoadData.f16633f && a2 == mediaLoadData.f16634g) ? mediaLoadData : new MediaLoadData(mediaLoadData.f16628a, mediaLoadData.f16629b, mediaLoadData.f16630c, mediaLoadData.f16631d, mediaLoadData.f16632e, a, a2);
        }
    }

    /* renamed from: a */
    public final void m28258a(@UnknownNull T t) {
        MediaSourceAndListener<T> mediaSourceAndListener = this.f16532g.get(t);
        Assertions.m25717a(mediaSourceAndListener);
        MediaSourceAndListener<T> mediaSourceAndListener2 = mediaSourceAndListener;
        mediaSourceAndListener2.f16538a.mo28168c(mediaSourceAndListener2.f16539b);
    }
}
