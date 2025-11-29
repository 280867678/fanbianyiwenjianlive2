package com.google.android.exoplayer2.source;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class SilenceMediaSource extends BaseMediaSource {

    /* renamed from: g */
    public static final Format f16814g = new Format.Builder().m30504f("audio/raw").m30515c(2).m30491m(44100).m30499i(2).m30531a();

    /* renamed from: h */
    public static final MediaItem f16815h = new MediaItem.Builder().m30443b("SilenceMediaSource").m30444b(Uri.EMPTY).m30439c(f16814g.f13932l).m30457a();

    /* renamed from: i */
    public static final byte[] f16816i = new byte[Util.m25306b(2, 2) * 1024];

    /* renamed from: j */
    public final long f16817j;

    /* renamed from: k */
    public final MediaItem f16818k;

    /* loaded from: classes.dex */
    public static final class Factory {
    }

    /* loaded from: classes.dex */
    private static final class SilenceMediaPeriod implements MediaPeriod {

        /* renamed from: a */
        public static final TrackGroupArray f16819a = new TrackGroupArray(new TrackGroup(SilenceMediaSource.f16814g));

        /* renamed from: b */
        public final long f16820b;

        /* renamed from: c */
        public final ArrayList<SampleStream> f16821c = new ArrayList<>();

        public SilenceMediaPeriod(long j) {
            this.f16820b = j;
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        /* renamed from: a */
        public void mo27031a(long j, boolean z) {
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        /* renamed from: a */
        public void mo27030a(MediaPeriod.Callback callback, long j) {
            callback.mo28136a((MediaPeriod) this);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        /* renamed from: b */
        public boolean mo27023b(long j) {
            return false;
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        /* renamed from: c */
        public long mo27022c() {
            return Long.MIN_VALUE;
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        /* renamed from: c */
        public void mo27021c(long j) {
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        /* renamed from: d */
        public long mo27020d() {
            return -9223372036854775807L;
        }

        /* renamed from: d */
        public final long m27988d(long j) {
            return Util.m25302b(j, 0L, this.f16820b);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        /* renamed from: e */
        public void mo27019e() {
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        /* renamed from: f */
        public TrackGroupArray mo27018f() {
            return f16819a;
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        /* renamed from: g */
        public long mo27017g() {
            return Long.MIN_VALUE;
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public boolean isLoading() {
            return false;
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        /* renamed from: a */
        public long mo27024a(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
            long d = m27988d(j);
            for (int i = 0; i < exoTrackSelectionArr.length; i++) {
                if (sampleStreamArr[i] != null && (exoTrackSelectionArr[i] == null || !zArr[i])) {
                    this.f16821c.remove(sampleStreamArr[i]);
                    sampleStreamArr[i] = null;
                }
                if (sampleStreamArr[i] == null && exoTrackSelectionArr[i] != null) {
                    SilenceSampleStream silenceSampleStream = new SilenceSampleStream(this.f16820b);
                    silenceSampleStream.m27987a(d);
                    this.f16821c.add(silenceSampleStream);
                    sampleStreamArr[i] = silenceSampleStream;
                    zArr2[i] = true;
                }
            }
            return d;
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        /* renamed from: a */
        public long mo27033a(long j) {
            long d = m27988d(j);
            for (int i = 0; i < this.f16821c.size(); i++) {
                ((SilenceSampleStream) this.f16821c.get(i)).m27987a(d);
            }
            return d;
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        /* renamed from: a */
        public long mo27032a(long j, SeekParameters seekParameters) {
            return m27988d(j);
        }
    }

    /* loaded from: classes.dex */
    private static final class SilenceSampleStream implements SampleStream {

        /* renamed from: a */
        public final long f16822a;

        /* renamed from: b */
        public boolean f16823b;

        /* renamed from: c */
        public long f16824c;

        public SilenceSampleStream(long j) {
            this.f16822a = SilenceMediaSource.m27992c(j);
            m27987a(0L);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a */
        public void mo27158a() {
        }

        /* renamed from: a */
        public void m27987a(long j) {
            this.f16824c = Util.m25302b(SilenceMediaSource.m27992c(j), 0L, this.f16822a);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: b */
        public boolean mo27156b() {
            return true;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: d */
        public int mo27155d(long j) {
            long j2 = this.f16824c;
            m27987a(j);
            return (int) ((this.f16824c - j2) / SilenceMediaSource.f16816i.length);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a */
        public int mo27157a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
            if (!this.f16823b || (i & 2) != 0) {
                formatHolder.f13978b = SilenceMediaSource.f16814g;
                this.f16823b = true;
                return -5;
            }
            long j = this.f16822a;
            long j2 = this.f16824c;
            long j3 = j - j2;
            if (j3 == 0) {
                decoderInputBuffer.m29599b(4);
                return -4;
            }
            decoderInputBuffer.f14853e = SilenceMediaSource.m27991d(j2);
            decoderInputBuffer.m29599b(1);
            int min = (int) Math.min(SilenceMediaSource.f16816i.length, j3);
            if ((i & 4) == 0) {
                decoderInputBuffer.m29582g(min);
                decoderInputBuffer.f14851c.put(SilenceMediaSource.f16816i, 0, min);
            }
            if ((i & 1) == 0) {
                this.f16824c += min;
            }
            return -4;
        }
    }

    /* renamed from: c */
    public static long m27992c(long j) {
        return Util.m25306b(2, 2) * ((j * 44100) / 1000000);
    }

    /* renamed from: d */
    public static long m27991d(long j) {
        return ((j / Util.m25306b(2, 2)) * 1000000) / 44100;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo12166a(MediaPeriod mediaPeriod) {
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo12161b() {
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: h */
    public void mo12158h() {
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo12162a(@Nullable TransferListener transferListener) {
        m28272a(new SinglePeriodTimeline(this.f16817j, true, false, false, null, this.f16818k));
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo12165a(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        return new SilenceMediaPeriod(this.f16817j);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaItem mo12168a() {
        return this.f16818k;
    }
}
