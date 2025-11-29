package com.google.android.exoplayer2;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.MediaSourceList;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.analytics.AnalyticsCollector;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MaskingMediaPeriod;
import com.google.android.exoplayer2.source.MaskingMediaSource;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.ShuffleOrder;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class MediaSourceList {

    /* renamed from: d */
    public final MediaSourceListInfoRefreshListener f14133d;

    /* renamed from: j */
    public boolean f14139j;
    @Nullable

    /* renamed from: k */
    public TransferListener f14140k;

    /* renamed from: i */
    public ShuffleOrder f14138i = new ShuffleOrder.DefaultShuffleOrder(0);

    /* renamed from: b */
    public final IdentityHashMap<MediaPeriod, MediaSourceHolder> f14131b = new IdentityHashMap<>();

    /* renamed from: c */
    public final Map<Object, MediaSourceHolder> f14132c = new HashMap();

    /* renamed from: a */
    public final List<MediaSourceHolder> f14130a = new ArrayList();

    /* renamed from: e */
    public final MediaSourceEventListener.EventDispatcher f14134e = new MediaSourceEventListener.EventDispatcher();

    /* renamed from: f */
    public final DrmSessionEventListener.EventDispatcher f14135f = new DrmSessionEventListener.EventDispatcher();

    /* renamed from: g */
    public final HashMap<MediaSourceHolder, MediaSourceAndListener> f14136g = new HashMap<>();

    /* renamed from: h */
    public final Set<MediaSourceHolder> f14137h = new HashSet();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class MediaSourceAndListener {

        /* renamed from: a */
        public final MediaSource f14144a;

        /* renamed from: b */
        public final MediaSource.MediaSourceCaller f14145b;

        /* renamed from: c */
        public final ForwardingEventListener f14146c;

        public MediaSourceAndListener(MediaSource mediaSource, MediaSource.MediaSourceCaller mediaSourceCaller, ForwardingEventListener forwardingEventListener) {
            this.f14144a = mediaSource;
            this.f14145b = mediaSourceCaller;
            this.f14146c = forwardingEventListener;
        }
    }

    /* loaded from: classes.dex */
    public interface MediaSourceListInfoRefreshListener {
        /* renamed from: b */
        void mo30312b();
    }

    public MediaSourceList(MediaSourceListInfoRefreshListener mediaSourceListInfoRefreshListener, @Nullable AnalyticsCollector analyticsCollector, Handler handler) {
        this.f14133d = mediaSourceListInfoRefreshListener;
        if (analyticsCollector != null) {
            this.f14134e.m28160a(handler, analyticsCollector);
            this.f14135f.m29480a(handler, analyticsCollector);
        }
    }

    /* renamed from: c */
    public int m30321c() {
        return this.f14130a.size();
    }

    /* renamed from: d */
    public boolean m30319d() {
        return this.f14139j;
    }

    /* renamed from: e */
    public void m30317e() {
        for (MediaSourceAndListener mediaSourceAndListener : this.f14136g.values()) {
            try {
                mediaSourceAndListener.f14144a.mo28173a(mediaSourceAndListener.f14145b);
            } catch (RuntimeException e) {
                Log.m25599a("MediaSourceList", "Failed to release child source.", e);
            }
            mediaSourceAndListener.f14144a.mo28171a((MediaSourceEventListener) mediaSourceAndListener.f14146c);
            mediaSourceAndListener.f14144a.mo28174a((DrmSessionEventListener) mediaSourceAndListener.f14146c);
        }
        this.f14136g.clear();
        this.f14137h.clear();
        this.f14139j = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class ForwardingEventListener implements MediaSourceEventListener, DrmSessionEventListener {

        /* renamed from: a */
        public final MediaSourceHolder f14141a;

        /* renamed from: b */
        public MediaSourceEventListener.EventDispatcher f14142b;

        /* renamed from: c */
        public DrmSessionEventListener.EventDispatcher f14143c;

        public ForwardingEventListener(MediaSourceHolder mediaSourceHolder) {
            this.f14142b = MediaSourceList.this.f14134e;
            this.f14143c = MediaSourceList.this.f14135f;
            this.f14141a = mediaSourceHolder;
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: a */
        public void mo55a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            if (m30316f(i, mediaPeriodId)) {
                this.f14142b.m28155a(loadEventInfo, mediaLoadData);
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
            if (m30316f(i, mediaPeriodId)) {
                this.f14142b.m28140c(loadEventInfo, mediaLoadData);
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: c */
        public void mo42c(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            if (m30316f(i, mediaPeriodId)) {
                this.f14142b.m28145b(loadEventInfo, mediaLoadData);
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* renamed from: d */
        public void mo28246d(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            if (m30316f(i, mediaPeriodId)) {
                this.f14143c.m29471d();
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* renamed from: e */
        public void mo28245e(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            if (m30316f(i, mediaPeriodId)) {
                this.f14143c.m29473c();
            }
        }

        /* renamed from: f */
        public final boolean m30316f(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            MediaSource.MediaPeriodId mediaPeriodId2;
            if (mediaPeriodId != null) {
                mediaPeriodId2 = MediaSourceList.m30324b(this.f14141a, mediaPeriodId);
                if (mediaPeriodId2 == null) {
                    return false;
                }
            } else {
                mediaPeriodId2 = null;
            }
            int b = MediaSourceList.m30325b(this.f14141a, i);
            MediaSourceEventListener.EventDispatcher eventDispatcher = this.f14142b;
            if (eventDispatcher.f16645a != b || !Util.m25334a(eventDispatcher.f16646b, mediaPeriodId2)) {
                this.f14142b = MediaSourceList.this.f14134e.m28162a(b, mediaPeriodId2, 0L);
            }
            DrmSessionEventListener.EventDispatcher eventDispatcher2 = this.f14143c;
            if (eventDispatcher2.f14965a == b && Util.m25334a(eventDispatcher2.f14966b, mediaPeriodId2)) {
                return true;
            }
            this.f14143c = MediaSourceList.this.f14135f.m29481a(b, mediaPeriodId2);
            return true;
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: a */
        public void mo54a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z) {
            if (m30316f(i, mediaPeriodId)) {
                this.f14142b.m28154a(loadEventInfo, mediaLoadData, iOException, z);
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: b */
        public void mo46b(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
            if (m30316f(i, mediaPeriodId)) {
                this.f14142b.m28144b(mediaLoadData);
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* renamed from: c */
        public void mo28247c(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            if (m30316f(i, mediaPeriodId)) {
                this.f14143c.m29483a();
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: a */
        public void mo53a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
            if (m30316f(i, mediaPeriodId)) {
                this.f14142b.m28153a(mediaLoadData);
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* renamed from: a */
        public void mo28251a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, int i2) {
            if (m30316f(i, mediaPeriodId)) {
                this.f14143c.m29482a(i2);
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* renamed from: a */
        public void mo28250a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, Exception exc) {
            if (m30316f(i, mediaPeriodId)) {
                this.f14143c.m29476a(exc);
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* renamed from: a */
        public void mo28252a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            if (m30316f(i, mediaPeriodId)) {
                this.f14143c.m29475b();
            }
        }
    }

    /* renamed from: b */
    public final void m30326b(MediaSourceHolder mediaSourceHolder) {
        this.f14137h.add(mediaSourceHolder);
        MediaSourceAndListener mediaSourceAndListener = this.f14136g.get(mediaSourceHolder);
        if (mediaSourceAndListener != null) {
            mediaSourceAndListener.f14144a.mo28170b(mediaSourceAndListener.f14145b);
        }
    }

    /* renamed from: c */
    public final void m30320c(MediaSourceHolder mediaSourceHolder) {
        if (mediaSourceHolder.f14151e && mediaSourceHolder.f14149c.isEmpty()) {
            MediaSourceAndListener remove = this.f14136g.remove(mediaSourceHolder);
            Assertions.m25717a(remove);
            MediaSourceAndListener mediaSourceAndListener = remove;
            mediaSourceAndListener.f14144a.mo28173a(mediaSourceAndListener.f14145b);
            mediaSourceAndListener.f14144a.mo28171a((MediaSourceEventListener) mediaSourceAndListener.f14146c);
            mediaSourceAndListener.f14144a.mo28174a((DrmSessionEventListener) mediaSourceAndListener.f14146c);
            this.f14137h.remove(mediaSourceHolder);
        }
    }

    /* renamed from: d */
    public final void m30318d(MediaSourceHolder mediaSourceHolder) {
        MaskingMediaSource maskingMediaSource = mediaSourceHolder.f14147a;
        MediaSource.MediaSourceCaller i = new MediaSource.MediaSourceCaller() { // from class: c.b.a.a.I
            @Override // com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller
            /* renamed from: a */
            public final void mo28165a(MediaSource mediaSource, Timeline timeline) {
                MediaSourceList.this.m30333a(mediaSource, timeline);
            }
        };
        ForwardingEventListener forwardingEventListener = new ForwardingEventListener(mediaSourceHolder);
        this.f14136g.put(mediaSourceHolder, new MediaSourceAndListener(maskingMediaSource, i, forwardingEventListener));
        maskingMediaSource.mo28175a(Util.m25308b(), (MediaSourceEventListener) forwardingEventListener);
        maskingMediaSource.mo28176a(Util.m25308b(), (DrmSessionEventListener) forwardingEventListener);
        maskingMediaSource.mo28172a(i, this.f14140k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class MediaSourceHolder implements MediaSourceInfoHolder {

        /* renamed from: a */
        public final MaskingMediaSource f14147a;

        /* renamed from: d */
        public int f14150d;

        /* renamed from: e */
        public boolean f14151e;

        /* renamed from: c */
        public final List<MediaSource.MediaPeriodId> f14149c = new ArrayList();

        /* renamed from: b */
        public final Object f14148b = new Object();

        public MediaSourceHolder(MediaSource mediaSource, boolean z) {
            this.f14147a = new MaskingMediaSource(mediaSource, z);
        }

        /* renamed from: a */
        public void m30314a(int i) {
            this.f14150d = i;
            this.f14151e = false;
            this.f14149c.clear();
        }

        @Override // com.google.android.exoplayer2.MediaSourceInfoHolder
        /* renamed from: b */
        public Timeline mo30313b() {
            return this.f14147a.m28182i();
        }

        @Override // com.google.android.exoplayer2.MediaSourceInfoHolder
        /* renamed from: a */
        public Object mo30315a() {
            return this.f14148b;
        }
    }

    /* renamed from: a */
    public Timeline m30329a(List<MediaSourceHolder> list, ShuffleOrder shuffleOrder) {
        m30327b(0, this.f14130a.size());
        return m30341a(this.f14130a.size(), list, shuffleOrder);
    }

    /* renamed from: b */
    public final void m30328b() {
        Iterator<MediaSourceHolder> it = this.f14137h.iterator();
        while (it.hasNext()) {
            MediaSourceHolder next = it.next();
            if (next.f14149c.isEmpty()) {
                m30340a(next);
                it.remove();
            }
        }
    }

    /* renamed from: a */
    public Timeline m30341a(int i, List<MediaSourceHolder> list, ShuffleOrder shuffleOrder) {
        if (!list.isEmpty()) {
            this.f14138i = shuffleOrder;
            for (int i2 = i; i2 < list.size() + i; i2++) {
                MediaSourceHolder mediaSourceHolder = list.get(i2 - i);
                if (i2 > 0) {
                    MediaSourceHolder mediaSourceHolder2 = this.f14130a.get(i2 - 1);
                    mediaSourceHolder.m30314a(mediaSourceHolder2.f14150d + mediaSourceHolder2.f14147a.m28182i().mo27793b());
                } else {
                    mediaSourceHolder.m30314a(0);
                }
                m30344a(i2, mediaSourceHolder.f14147a.m28182i().mo27793b());
                this.f14130a.add(i2, mediaSourceHolder);
                this.f14132c.put(mediaSourceHolder.f14148b, mediaSourceHolder);
                if (this.f14139j) {
                    m30318d(mediaSourceHolder);
                    if (this.f14131b.isEmpty()) {
                        this.f14137h.add(mediaSourceHolder);
                    } else {
                        m30340a(mediaSourceHolder);
                    }
                }
            }
        }
        return m30345a();
    }

    /* renamed from: b */
    public final void m30327b(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            MediaSourceHolder remove = this.f14130a.remove(i3);
            this.f14132c.remove(remove.f14148b);
            m30344a(i3, -remove.f14147a.m28182i().mo27793b());
            remove.f14151e = true;
            if (this.f14139j) {
                m30320c(remove);
            }
        }
    }

    @Nullable
    /* renamed from: b */
    public static MediaSource.MediaPeriodId m30324b(MediaSourceHolder mediaSourceHolder, MediaSource.MediaPeriodId mediaPeriodId) {
        for (int i = 0; i < mediaSourceHolder.f14149c.size(); i++) {
            if (mediaSourceHolder.f14149c.get(i).f16643d == mediaPeriodId.f16643d) {
                return mediaPeriodId.mo28166a(m30337a(mediaSourceHolder, mediaPeriodId.f16640a));
            }
        }
        return null;
    }

    /* renamed from: b */
    public static int m30325b(MediaSourceHolder mediaSourceHolder, int i) {
        return i + mediaSourceHolder.f14150d;
    }

    /* renamed from: b */
    public static Object m30322b(Object obj) {
        return AbstractConcatenatedTimeline.m30816d(obj);
    }

    /* renamed from: a */
    public Timeline m30342a(int i, int i2, ShuffleOrder shuffleOrder) {
        Assertions.m25714a(i >= 0 && i <= i2 && i2 <= m30321c());
        this.f14138i = shuffleOrder;
        m30327b(i, i2);
        return m30345a();
    }

    /* renamed from: a */
    public Timeline m30343a(int i, int i2, int i3, ShuffleOrder shuffleOrder) {
        Assertions.m25714a(i >= 0 && i <= i2 && i2 <= m30321c() && i3 >= 0);
        this.f14138i = shuffleOrder;
        if (i == i2 || i == i3) {
            return m30345a();
        }
        int min = Math.min(i, i3);
        int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
        int i4 = this.f14130a.get(min).f14150d;
        Util.m25324a(this.f14130a, i, i2, i3);
        while (min <= max) {
            MediaSourceHolder mediaSourceHolder = this.f14130a.get(min);
            mediaSourceHolder.f14150d = i4;
            i4 += mediaSourceHolder.f14147a.m28182i().mo27793b();
            min++;
        }
        return m30345a();
    }

    /* renamed from: a */
    public Timeline m30332a(ShuffleOrder shuffleOrder) {
        int c = m30321c();
        if (shuffleOrder.getLength() != c) {
            shuffleOrder = shuffleOrder.mo27998b().mo27996b(0, c);
        }
        this.f14138i = shuffleOrder;
        return m30345a();
    }

    /* renamed from: a */
    public void m30331a(@Nullable TransferListener transferListener) {
        Assertions.m25710b(!this.f14139j);
        this.f14140k = transferListener;
        for (int i = 0; i < this.f14130a.size(); i++) {
            MediaSourceHolder mediaSourceHolder = this.f14130a.get(i);
            m30318d(mediaSourceHolder);
            this.f14137h.add(mediaSourceHolder);
        }
        this.f14139j = true;
    }

    /* renamed from: a */
    public MediaPeriod m30334a(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        Object b = m30322b(mediaPeriodId.f16640a);
        MediaSource.MediaPeriodId a = mediaPeriodId.mo28166a(m30330a(mediaPeriodId.f16640a));
        MediaSourceHolder mediaSourceHolder = this.f14132c.get(b);
        Assertions.m25717a(mediaSourceHolder);
        MediaSourceHolder mediaSourceHolder2 = mediaSourceHolder;
        m30326b(mediaSourceHolder2);
        mediaSourceHolder2.f14149c.add(a);
        MaskingMediaPeriod a2 = mediaSourceHolder2.f14147a.mo12165a(a, allocator, j);
        this.f14131b.put(a2, mediaSourceHolder2);
        m30328b();
        return a2;
    }

    /* renamed from: a */
    public void m30335a(MediaPeriod mediaPeriod) {
        MediaSourceHolder remove = this.f14131b.remove(mediaPeriod);
        Assertions.m25717a(remove);
        MediaSourceHolder mediaSourceHolder = remove;
        mediaSourceHolder.f14147a.mo12166a(mediaPeriod);
        mediaSourceHolder.f14149c.remove(((MaskingMediaPeriod) mediaPeriod).f16606a);
        if (!this.f14131b.isEmpty()) {
            m30328b();
        }
        m30320c(mediaSourceHolder);
    }

    /* renamed from: a */
    public Timeline m30345a() {
        if (this.f14130a.isEmpty()) {
            return Timeline.f14324a;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.f14130a.size(); i2++) {
            MediaSourceHolder mediaSourceHolder = this.f14130a.get(i2);
            mediaSourceHolder.f14150d = i;
            i += mediaSourceHolder.f14147a.m28182i().mo27793b();
        }
        return new PlaylistTimeline(this.f14130a, this.f14138i);
    }

    /* renamed from: a */
    public final void m30340a(MediaSourceHolder mediaSourceHolder) {
        MediaSourceAndListener mediaSourceAndListener = this.f14136g.get(mediaSourceHolder);
        if (mediaSourceAndListener != null) {
            mediaSourceAndListener.f14144a.mo28168c(mediaSourceAndListener.f14145b);
        }
    }

    /* renamed from: a */
    public final void m30344a(int i, int i2) {
        while (i < this.f14130a.size()) {
            this.f14130a.get(i).f14150d += i2;
            i++;
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m30333a(MediaSource mediaSource, Timeline timeline) {
        this.f14133d.mo30312b();
    }

    /* renamed from: a */
    public static Object m30330a(Object obj) {
        return AbstractConcatenatedTimeline.m30817c(obj);
    }

    /* renamed from: a */
    public static Object m30337a(MediaSourceHolder mediaSourceHolder, Object obj) {
        return AbstractConcatenatedTimeline.m30819a(mediaSourceHolder.f14148b, obj);
    }
}
