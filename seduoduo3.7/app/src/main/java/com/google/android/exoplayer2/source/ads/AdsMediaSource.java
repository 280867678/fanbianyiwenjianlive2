package com.google.android.exoplayer2.source.ads;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.p338ui.AdViewProvider;
import com.google.android.exoplayer2.source.CompositeMediaSource;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MaskingMediaPeriod;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceFactory;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.google.android.exoplayer2.source.ads.AdsLoader;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class AdsMediaSource extends CompositeMediaSource<MediaSource.MediaPeriodId> {

    /* renamed from: j */
    public static final MediaSource.MediaPeriodId f16898j = new MediaSource.MediaPeriodId(new Object());

    /* renamed from: k */
    public final MediaSource f16899k;

    /* renamed from: l */
    public final MediaSourceFactory f16900l;

    /* renamed from: m */
    public final AdsLoader f16901m;

    /* renamed from: n */
    public final AdViewProvider f16902n;

    /* renamed from: o */
    public final DataSpec f16903o;

    /* renamed from: p */
    public final Object f16904p;
    @Nullable

    /* renamed from: s */
    public ComponentListener f16907s;
    @Nullable

    /* renamed from: t */
    public Timeline f16908t;
    @Nullable

    /* renamed from: u */
    public AdPlaybackState f16909u;

    /* renamed from: q */
    public final Handler f16905q = new Handler(Looper.getMainLooper());

    /* renamed from: r */
    public final Timeline.Period f16906r = new Timeline.Period();

    /* renamed from: v */
    public AdMediaSourceHolder[][] f16910v = new AdMediaSourceHolder[0];

    /* loaded from: classes.dex */
    public static final class AdLoadException extends IOException {

        /* renamed from: a */
        public final int f16911a;

        @Documented
        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface Type {
        }

        public AdLoadException(int i, Exception exc) {
            super(exc);
            this.f16911a = i;
        }

        /* renamed from: a */
        public static AdLoadException m27929a(Exception exc) {
            return new AdLoadException(0, exc);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class AdPrepareListener implements MaskingMediaPeriod.PrepareListener {

        /* renamed from: a */
        public final Uri f16917a;

        public AdPrepareListener(Uri uri) {
            this.f16917a = uri;
        }

        @Override // com.google.android.exoplayer2.source.MaskingMediaPeriod.PrepareListener
        /* renamed from: a */
        public void mo27920a(final MediaSource.MediaPeriodId mediaPeriodId) {
            AdsMediaSource.this.f16905q.post(new Runnable() { // from class: c.b.a.a.j.a.c
                @Override // java.lang.Runnable
                public final void run() {
                    AdsMediaSource.AdPrepareListener.this.m27918b(mediaPeriodId);
                }
            });
        }

        /* renamed from: b */
        public /* synthetic */ void m27918b(MediaSource.MediaPeriodId mediaPeriodId) {
            AdsMediaSource.this.f16901m.m27949a(AdsMediaSource.this, mediaPeriodId.f16641b, mediaPeriodId.f16642c);
        }

        @Override // com.google.android.exoplayer2.source.MaskingMediaPeriod.PrepareListener
        /* renamed from: a */
        public void mo27919a(final MediaSource.MediaPeriodId mediaPeriodId, final IOException iOException) {
            AdsMediaSource.this.m28269b(mediaPeriodId).m28156a(new LoadEventInfo(LoadEventInfo.m28208a(), new DataSpec(this.f16917a), SystemClock.elapsedRealtime()), 6, (IOException) AdLoadException.m27929a(iOException), true);
            AdsMediaSource.this.f16905q.post(new Runnable() { // from class: c.b.a.a.j.a.b
                @Override // java.lang.Runnable
                public final void run() {
                    AdsMediaSource.AdPrepareListener.this.m27917b(mediaPeriodId, iOException);
                }
            });
        }

        /* renamed from: b */
        public /* synthetic */ void m27917b(MediaSource.MediaPeriodId mediaPeriodId, IOException iOException) {
            AdsMediaSource.this.f16901m.m27948a(AdsMediaSource.this, mediaPeriodId.f16641b, mediaPeriodId.f16642c, iOException);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class ComponentListener implements AdsLoader.EventListener {

        /* renamed from: a */
        public final Handler f16918a = Util.m25365a();

        /* renamed from: b */
        public volatile boolean f16919b;

        public ComponentListener() {
        }

        /* renamed from: a */
        public void m27916a() {
            this.f16919b = true;
            this.f16918a.removeCallbacksAndMessages(null);
        }
    }

    public AdsMediaSource(MediaSource mediaSource, DataSpec dataSpec, Object obj, MediaSourceFactory mediaSourceFactory, AdsLoader adsLoader, AdViewProvider adViewProvider) {
        this.f16899k = mediaSource;
        this.f16900l = mediaSourceFactory;
        this.f16901m = adsLoader;
        this.f16902n = adViewProvider;
        this.f16903o = dataSpec;
        this.f16904p = obj;
        adsLoader.m27945a(mediaSourceFactory.mo12157a());
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: h */
    public void mo12158h() {
        super.mo12158h();
        ComponentListener componentListener = this.f16907s;
        Assertions.m25717a(componentListener);
        final ComponentListener componentListener2 = componentListener;
        this.f16907s = null;
        componentListener2.m27916a();
        this.f16908t = null;
        this.f16909u = null;
        this.f16910v = new AdMediaSourceHolder[0];
        this.f16905q.post(new Runnable() { // from class: c.b.a.a.j.a.a
            @Override // java.lang.Runnable
            public final void run() {
                AdsMediaSource.this.m27936b(componentListener2);
            }
        });
    }

    /* renamed from: i */
    public final long[][] m27932i() {
        long[][] jArr = new long[this.f16910v.length];
        int i = 0;
        while (true) {
            AdMediaSourceHolder[][] adMediaSourceHolderArr = this.f16910v;
            if (i >= adMediaSourceHolderArr.length) {
                return jArr;
            }
            jArr[i] = new long[adMediaSourceHolderArr[i].length];
            int i2 = 0;
            while (true) {
                AdMediaSourceHolder[][] adMediaSourceHolderArr2 = this.f16910v;
                if (i2 < adMediaSourceHolderArr2[i].length) {
                    AdMediaSourceHolder adMediaSourceHolder = adMediaSourceHolderArr2[i][i2];
                    jArr[i][i2] = adMediaSourceHolder == null ? -9223372036854775807L : adMediaSourceHolder.m27928a();
                    i2++;
                }
            }
            i++;
        }
    }

    /* renamed from: j */
    public final void m27931j() {
        Uri uri;
        MediaItem.DrmConfiguration drmConfiguration;
        AdPlaybackState adPlaybackState = this.f16909u;
        if (adPlaybackState != null) {
            for (int i = 0; i < this.f16910v.length; i++) {
                int i2 = 0;
                while (true) {
                    AdMediaSourceHolder[][] adMediaSourceHolderArr = this.f16910v;
                    if (i2 < adMediaSourceHolderArr[i].length) {
                        AdMediaSourceHolder adMediaSourceHolder = adMediaSourceHolderArr[i][i2];
                        if (adMediaSourceHolder != null && !adMediaSourceHolder.m27923b()) {
                            AdPlaybackState.AdGroup[] adGroupArr = adPlaybackState.f16890f;
                            if (!(adGroupArr[i] == null || i2 >= adGroupArr[i].f16895c.length || (uri = adGroupArr[i].f16895c[i2]) == null)) {
                                MediaItem.Builder b = new MediaItem.Builder().m30444b(uri);
                                MediaItem.PlaybackProperties playbackProperties = this.f16899k.mo12168a().f13987c;
                                if (!(playbackProperties == null || (drmConfiguration = playbackProperties.f14044c) == null)) {
                                    b.m30449a(drmConfiguration.f14027a);
                                    b.m30447a(drmConfiguration.m30436a());
                                    b.m30454a(drmConfiguration.f14028b);
                                    b.m30448a(drmConfiguration.f14032f);
                                    b.m30450a(drmConfiguration.f14029c);
                                    b.m30441b(drmConfiguration.f14030d);
                                    b.m30437c(drmConfiguration.f14031e);
                                    b.m30451a(drmConfiguration.f14033g);
                                }
                                adMediaSourceHolder.m27924a(this.f16900l.mo12155a(b.m30457a()), uri);
                            }
                        }
                        i2++;
                    }
                }
            }
        }
    }

    /* renamed from: k */
    public final void m27930k() {
        Timeline timeline = this.f16908t;
        AdPlaybackState adPlaybackState = this.f16909u;
        if (adPlaybackState != null && timeline != null) {
            if (adPlaybackState.f16888d == 0) {
                m28272a(timeline);
                return;
            }
            this.f16909u = adPlaybackState.m27956a(m27932i());
            m28272a((Timeline) new SinglePeriodAdTimeline(timeline, this.f16909u));
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m27936b(ComponentListener componentListener) {
        this.f16901m.m27947a(this, componentListener);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaItem mo12168a() {
        return this.f16899k.mo12168a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class AdMediaSourceHolder {

        /* renamed from: a */
        public final MediaSource.MediaPeriodId f16912a;

        /* renamed from: b */
        public final List<MaskingMediaPeriod> f16913b = new ArrayList();

        /* renamed from: c */
        public Uri f16914c;

        /* renamed from: d */
        public MediaSource f16915d;

        /* renamed from: e */
        public Timeline f16916e;

        public AdMediaSourceHolder(MediaSource.MediaPeriodId mediaPeriodId) {
            this.f16912a = mediaPeriodId;
        }

        /* renamed from: a */
        public void m27924a(MediaSource mediaSource, Uri uri) {
            this.f16915d = mediaSource;
            this.f16914c = uri;
            for (int i = 0; i < this.f16913b.size(); i++) {
                MaskingMediaPeriod maskingMediaPeriod = this.f16913b.get(i);
                maskingMediaPeriod.m28193a(mediaSource);
                maskingMediaPeriod.m28195a(new AdPrepareListener(uri));
            }
            AdsMediaSource.this.m28256a((AdsMediaSource) this.f16912a, mediaSource);
        }

        /* renamed from: b */
        public boolean m27923b() {
            return this.f16915d != null;
        }

        /* renamed from: c */
        public boolean m27922c() {
            return this.f16913b.isEmpty();
        }

        /* renamed from: d */
        public void m27921d() {
            if (m27923b()) {
                AdsMediaSource.this.m28253c((AdsMediaSource) this.f16912a);
            }
        }

        /* renamed from: a */
        public MediaPeriod m27925a(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
            MaskingMediaPeriod maskingMediaPeriod = new MaskingMediaPeriod(mediaPeriodId, allocator, j);
            this.f16913b.add(maskingMediaPeriod);
            MediaSource mediaSource = this.f16915d;
            if (mediaSource != null) {
                maskingMediaPeriod.m28193a(mediaSource);
                AdsMediaSource adsMediaSource = AdsMediaSource.this;
                Uri uri = this.f16914c;
                Assertions.m25717a(uri);
                maskingMediaPeriod.m28195a(new AdPrepareListener(uri));
            }
            Timeline timeline = this.f16916e;
            if (timeline != null) {
                maskingMediaPeriod.m28194a(new MediaSource.MediaPeriodId(timeline.mo27797a(0), mediaPeriodId.f16643d));
            }
            return maskingMediaPeriod;
        }

        /* renamed from: a */
        public void m27927a(Timeline timeline) {
            boolean z = true;
            if (timeline.mo27798a() != 1) {
                z = false;
            }
            Assertions.m25714a(z);
            if (this.f16916e == null) {
                Object a = timeline.mo27797a(0);
                for (int i = 0; i < this.f16913b.size(); i++) {
                    MaskingMediaPeriod maskingMediaPeriod = this.f16913b.get(i);
                    maskingMediaPeriod.m28194a(new MediaSource.MediaPeriodId(a, maskingMediaPeriod.f16606a.f16643d));
                }
            }
            this.f16916e = timeline;
        }

        /* renamed from: a */
        public long m27928a() {
            Timeline timeline = this.f16916e;
            if (timeline == null) {
                return -9223372036854775807L;
            }
            return timeline.m30088a(0, AdsMediaSource.this.f16906r).m30067d();
        }

        /* renamed from: a */
        public void m27926a(MaskingMediaPeriod maskingMediaPeriod) {
            this.f16913b.remove(maskingMediaPeriod);
            maskingMediaPeriod.m28188h();
        }
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo12162a(@Nullable TransferListener transferListener) {
        super.mo12162a(transferListener);
        final ComponentListener componentListener = new ComponentListener();
        this.f16907s = componentListener;
        m28256a((AdsMediaSource) f16898j, this.f16899k);
        this.f16905q.post(new Runnable() { // from class: c.b.a.a.j.a.d
            @Override // java.lang.Runnable
            public final void run() {
                AdsMediaSource.this.m27942a(componentListener);
            }
        });
    }

    /* renamed from: a */
    public /* synthetic */ void m27942a(ComponentListener componentListener) {
        this.f16901m.m27946a(this, this.f16903o, this.f16904p, this.f16902n, componentListener);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo12165a(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        AdPlaybackState adPlaybackState = this.f16909u;
        Assertions.m25717a(adPlaybackState);
        if (adPlaybackState.f16888d <= 0 || !mediaPeriodId.m28177a()) {
            MaskingMediaPeriod maskingMediaPeriod = new MaskingMediaPeriod(mediaPeriodId, allocator, j);
            maskingMediaPeriod.m28193a(this.f16899k);
            maskingMediaPeriod.m28194a(mediaPeriodId);
            return maskingMediaPeriod;
        }
        int i = mediaPeriodId.f16641b;
        int i2 = mediaPeriodId.f16642c;
        AdMediaSourceHolder[][] adMediaSourceHolderArr = this.f16910v;
        if (adMediaSourceHolderArr[i].length <= i2) {
            adMediaSourceHolderArr[i] = (AdMediaSourceHolder[]) Arrays.copyOf(adMediaSourceHolderArr[i], i2 + 1);
        }
        AdMediaSourceHolder adMediaSourceHolder = this.f16910v[i][i2];
        if (adMediaSourceHolder == null) {
            adMediaSourceHolder = new AdMediaSourceHolder(mediaPeriodId);
            this.f16910v[i][i2] = adMediaSourceHolder;
            m27931j();
        }
        return adMediaSourceHolder.m27925a(mediaPeriodId, allocator, j);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo12166a(MediaPeriod mediaPeriod) {
        MaskingMediaPeriod maskingMediaPeriod = (MaskingMediaPeriod) mediaPeriod;
        MediaSource.MediaPeriodId mediaPeriodId = maskingMediaPeriod.f16606a;
        if (mediaPeriodId.m28177a()) {
            AdMediaSourceHolder adMediaSourceHolder = this.f16910v[mediaPeriodId.f16641b][mediaPeriodId.f16642c];
            Assertions.m25717a(adMediaSourceHolder);
            AdMediaSourceHolder adMediaSourceHolder2 = adMediaSourceHolder;
            adMediaSourceHolder2.m27926a(maskingMediaPeriod);
            if (adMediaSourceHolder2.m27922c()) {
                adMediaSourceHolder2.m27921d();
                this.f16910v[mediaPeriodId.f16641b][mediaPeriodId.f16642c] = null;
                return;
            }
            return;
        }
        maskingMediaPeriod.m28188h();
    }

    /* renamed from: a */
    public void mo27934b(MediaSource.MediaPeriodId mediaPeriodId, MediaSource mediaSource, Timeline timeline) {
        if (mediaPeriodId.m28177a()) {
            int i = mediaPeriodId.f16641b;
            AdMediaSourceHolder adMediaSourceHolder = this.f16910v[i][mediaPeriodId.f16642c];
            Assertions.m25717a(adMediaSourceHolder);
            adMediaSourceHolder.m27927a(timeline);
        } else {
            boolean z = true;
            if (timeline.mo27798a() != 1) {
                z = false;
            }
            Assertions.m25714a(z);
            this.f16908t = timeline;
        }
        m27930k();
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public MediaSource.MediaPeriodId mo27937a(MediaSource.MediaPeriodId mediaPeriodId, MediaSource.MediaPeriodId mediaPeriodId2) {
        return mediaPeriodId.m28177a() ? mediaPeriodId : mediaPeriodId2;
    }
}
