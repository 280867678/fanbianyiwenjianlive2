package com.google.android.exoplayer2.source;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Collections;

/* loaded from: classes.dex */
public final class SingleSampleMediaSource extends BaseMediaSource {

    /* renamed from: g */
    public final DataSpec f16860g;

    /* renamed from: h */
    public final DataSource.Factory f16861h;

    /* renamed from: i */
    public final Format f16862i;

    /* renamed from: j */
    public final long f16863j;

    /* renamed from: k */
    public final LoadErrorHandlingPolicy f16864k;

    /* renamed from: l */
    public final boolean f16865l;

    /* renamed from: m */
    public final Timeline f16866m;

    /* renamed from: n */
    public final MediaItem f16867n;
    @Nullable

    /* renamed from: o */
    public TransferListener f16868o;

    /* loaded from: classes.dex */
    public static final class Factory {

        /* renamed from: a */
        public final DataSource.Factory f16869a;

        /* renamed from: b */
        public LoadErrorHandlingPolicy f16870b = new DefaultLoadErrorHandlingPolicy();

        /* renamed from: c */
        public boolean f16871c = true;
        @Nullable

        /* renamed from: d */
        public Object f16872d;
        @Nullable

        /* renamed from: e */
        public String f16873e;

        public Factory(DataSource.Factory factory) {
            Assertions.m25717a(factory);
            this.f16869a = factory;
        }

        /* renamed from: a */
        public Factory m27976a(@Nullable LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
            if (loadErrorHandlingPolicy == null) {
                loadErrorHandlingPolicy = new DefaultLoadErrorHandlingPolicy();
            }
            this.f16870b = loadErrorHandlingPolicy;
            return this;
        }

        /* renamed from: a */
        public SingleSampleMediaSource m27977a(MediaItem.Subtitle subtitle, long j) {
            return new SingleSampleMediaSource(this.f16873e, subtitle, this.f16869a, j, this.f16870b, this.f16871c, this.f16872d);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaItem mo12168a() {
        return this.f16867n;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo12161b() {
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: h */
    public void mo12158h() {
    }

    public SingleSampleMediaSource(@Nullable String str, MediaItem.Subtitle subtitle, DataSource.Factory factory, long j, LoadErrorHandlingPolicy loadErrorHandlingPolicy, boolean z, @Nullable Object obj) {
        this.f16861h = factory;
        this.f16863j = j;
        this.f16864k = loadErrorHandlingPolicy;
        this.f16865l = z;
        this.f16867n = new MediaItem.Builder().m30444b(Uri.EMPTY).m30443b(subtitle.f14050a.toString()).m30438c(Collections.singletonList(subtitle)).m30453a(obj).m30457a();
        this.f16862i = new Format.Builder().m30513c(str).m30504f(subtitle.f14051b).m30507e(subtitle.f14052c).m30489n(subtitle.f14053d).m30495k(subtitle.f14054e).m30510d(subtitle.f14055f).m30531a();
        this.f16860g = new DataSpec.Builder().m26005a(subtitle.f14050a).m26007a(1).m26008a();
        this.f16866m = new SinglePeriodTimeline(j, true, false, false, null, this.f16867n);
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo12162a(@Nullable TransferListener transferListener) {
        this.f16868o = transferListener;
        m28272a(this.f16866m);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo12165a(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        return new SingleSampleMediaPeriod(this.f16860g, this.f16861h, this.f16868o, this.f16862i, this.f16863j, this.f16864k, m28269b(mediaPeriodId), this.f16865l);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo12166a(MediaPeriod mediaPeriod) {
        ((SingleSampleMediaPeriod) mediaPeriod).m27986a();
    }
}
