package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.ClippingMediaPeriod;
import com.google.android.exoplayer2.source.EmptySampleStream;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectorResult;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;

/* loaded from: classes.dex */
public final class MediaPeriodHolder {

    /* renamed from: a */
    public final MediaPeriod f14094a;

    /* renamed from: b */
    public final Object f14095b;

    /* renamed from: c */
    public final SampleStream[] f14096c;

    /* renamed from: d */
    public boolean f14097d;

    /* renamed from: e */
    public boolean f14098e;

    /* renamed from: f */
    public MediaPeriodInfo f14099f;

    /* renamed from: g */
    public boolean f14100g;

    /* renamed from: h */
    public final boolean[] f14101h;

    /* renamed from: i */
    public final RendererCapabilities[] f14102i;

    /* renamed from: j */
    public final TrackSelector f14103j;

    /* renamed from: k */
    public final MediaSourceList f14104k;
    @Nullable

    /* renamed from: l */
    public MediaPeriodHolder f14105l;

    /* renamed from: m */
    public TrackGroupArray f14106m = TrackGroupArray.f16880a;

    /* renamed from: n */
    public TrackSelectorResult f14107n;

    /* renamed from: o */
    public long f14108o;

    public MediaPeriodHolder(RendererCapabilities[] rendererCapabilitiesArr, long j, TrackSelector trackSelector, Allocator allocator, MediaSourceList mediaSourceList, MediaPeriodInfo mediaPeriodInfo, TrackSelectorResult trackSelectorResult) {
        this.f14102i = rendererCapabilitiesArr;
        this.f14108o = j;
        this.f14103j = trackSelector;
        this.f14104k = mediaSourceList;
        MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodInfo.f14109a;
        this.f14095b = mediaPeriodId.f16640a;
        this.f14099f = mediaPeriodInfo;
        this.f14107n = trackSelectorResult;
        this.f14096c = new SampleStream[rendererCapabilitiesArr.length];
        this.f14101h = new boolean[rendererCapabilitiesArr.length];
        this.f14094a = m30400a(mediaPeriodId, mediaSourceList, allocator, mediaPeriodInfo.f14110b, mediaPeriodInfo.f14112d);
    }

    /* renamed from: a */
    public void m30404a(float f, Timeline timeline) throws ExoPlaybackException {
        this.f14097d = true;
        this.f14106m = this.f14094a.mo27018f();
        TrackSelectorResult b = m30395b(f, timeline);
        MediaPeriodInfo mediaPeriodInfo = this.f14099f;
        long j = mediaPeriodInfo.f14110b;
        long j2 = mediaPeriodInfo.f14113e;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        long a = m30399a(b, j, false);
        long j3 = this.f14108o;
        MediaPeriodInfo mediaPeriodInfo2 = this.f14099f;
        this.f14108o = j3 + (mediaPeriodInfo2.f14110b - a);
        this.f14099f = mediaPeriodInfo2.m30378b(a);
    }

    /* renamed from: b */
    public void m30394b(long j) {
        Assertions.m25710b(m30381k());
        if (this.f14097d) {
            this.f14094a.mo27021c(m30389d(j));
        }
    }

    /* renamed from: c */
    public void m30391c(long j) {
        this.f14108o = j;
    }

    /* renamed from: d */
    public long m30389d(long j) {
        return j - m30386f();
    }

    /* renamed from: e */
    public long m30387e(long j) {
        return j + m30386f();
    }

    /* renamed from: f */
    public long m30386f() {
        return this.f14108o;
    }

    /* renamed from: g */
    public long m30385g() {
        return this.f14099f.f14110b + this.f14108o;
    }

    /* renamed from: h */
    public TrackGroupArray m30384h() {
        return this.f14106m;
    }

    /* renamed from: i */
    public TrackSelectorResult m30383i() {
        return this.f14107n;
    }

    /* renamed from: j */
    public boolean m30382j() {
        return this.f14097d && (!this.f14098e || this.f14094a.mo27017g() == Long.MIN_VALUE);
    }

    /* renamed from: k */
    public final boolean m30381k() {
        return this.f14105l == null;
    }

    /* renamed from: l */
    public void m30380l() {
        m30405a();
        m30402a(this.f14099f.f14112d, this.f14104k, this.f14094a);
    }

    /* renamed from: c */
    public long m30392c() {
        if (!this.f14097d) {
            return this.f14099f.f14110b;
        }
        long g = this.f14098e ? this.f14094a.mo27017g() : Long.MIN_VALUE;
        return g == Long.MIN_VALUE ? this.f14099f.f14113e : g;
    }

    @Nullable
    /* renamed from: d */
    public MediaPeriodHolder m30390d() {
        return this.f14105l;
    }

    /* renamed from: e */
    public long m30388e() {
        if (!this.f14097d) {
            return 0L;
        }
        return this.f14094a.mo27022c();
    }

    /* renamed from: b */
    public TrackSelectorResult m30395b(float f, Timeline timeline) throws ExoPlaybackException {
        ExoTrackSelection[] exoTrackSelectionArr;
        TrackSelectorResult a = this.f14103j.mo26496a(this.f14102i, m30384h(), this.f14099f.f14109a, timeline);
        for (ExoTrackSelection exoTrackSelection : a.f18583c) {
            if (exoTrackSelection != null) {
                exoTrackSelection.mo26542a(f);
            }
        }
        return a;
    }

    /* renamed from: b */
    public final void m30396b() {
        if (m30381k()) {
            int i = 0;
            while (true) {
                TrackSelectorResult trackSelectorResult = this.f14107n;
                if (i < trackSelectorResult.f18581a) {
                    boolean a = trackSelectorResult.m26493a(i);
                    ExoTrackSelection exoTrackSelection = this.f14107n.f18583c[i];
                    if (a && exoTrackSelection != null) {
                        exoTrackSelection.mo26535f();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public void m30403a(long j) {
        Assertions.m25710b(m30381k());
        this.f14094a.mo27023b(m30389d(j));
    }

    /* renamed from: a */
    public long m30399a(TrackSelectorResult trackSelectorResult, long j, boolean z) {
        return m30398a(trackSelectorResult, j, z, new boolean[this.f14102i.length]);
    }

    /* renamed from: b */
    public final void m30393b(SampleStream[] sampleStreamArr) {
        int i = 0;
        while (true) {
            RendererCapabilities[] rendererCapabilitiesArr = this.f14102i;
            if (i < rendererCapabilitiesArr.length) {
                if (rendererCapabilitiesArr[i].getTrackType() == 7) {
                    sampleStreamArr[i] = null;
                }
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public long m30398a(TrackSelectorResult trackSelectorResult, long j, boolean z, boolean[] zArr) {
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= trackSelectorResult.f18581a) {
                break;
            }
            boolean[] zArr2 = this.f14101h;
            if (z || !trackSelectorResult.m26491a(this.f14107n, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        m30393b(this.f14096c);
        m30405a();
        this.f14107n = trackSelectorResult;
        m30396b();
        long a = this.f14094a.mo27024a(trackSelectorResult.f18583c, this.f14101h, this.f14096c, zArr, j);
        m30397a(this.f14096c);
        this.f14098e = false;
        int i2 = 0;
        while (true) {
            SampleStream[] sampleStreamArr = this.f14096c;
            if (i2 >= sampleStreamArr.length) {
                return a;
            }
            if (sampleStreamArr[i2] != null) {
                Assertions.m25710b(trackSelectorResult.m26493a(i2));
                if (this.f14102i[i2].getTrackType() != 7) {
                    this.f14098e = true;
                }
            } else {
                Assertions.m25710b(trackSelectorResult.f18583c[i2] == null);
            }
            i2++;
        }
    }

    /* renamed from: a */
    public void m30401a(@Nullable MediaPeriodHolder mediaPeriodHolder) {
        if (mediaPeriodHolder != this.f14105l) {
            m30405a();
            this.f14105l = mediaPeriodHolder;
            m30396b();
        }
    }

    /* renamed from: a */
    public final void m30405a() {
        if (m30381k()) {
            int i = 0;
            while (true) {
                TrackSelectorResult trackSelectorResult = this.f14107n;
                if (i < trackSelectorResult.f18581a) {
                    boolean a = trackSelectorResult.m26493a(i);
                    ExoTrackSelection exoTrackSelection = this.f14107n.f18583c[i];
                    if (a && exoTrackSelection != null) {
                        exoTrackSelection.mo26536d();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public final void m30397a(SampleStream[] sampleStreamArr) {
        int i = 0;
        while (true) {
            RendererCapabilities[] rendererCapabilitiesArr = this.f14102i;
            if (i < rendererCapabilitiesArr.length) {
                if (rendererCapabilitiesArr[i].getTrackType() == 7 && this.f14107n.m26493a(i)) {
                    sampleStreamArr[i] = new EmptySampleStream();
                }
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public static MediaPeriod m30400a(MediaSource.MediaPeriodId mediaPeriodId, MediaSourceList mediaSourceList, Allocator allocator, long j, long j2) {
        MediaPeriod a = mediaSourceList.m30334a(mediaPeriodId, allocator, j);
        return (j2 == -9223372036854775807L || j2 == Long.MIN_VALUE) ? a : new ClippingMediaPeriod(a, true, 0L, j2);
    }

    /* renamed from: a */
    public static void m30402a(long j, MediaSourceList mediaSourceList, MediaPeriod mediaPeriod) {
        try {
            if (j == -9223372036854775807L || j == Long.MIN_VALUE) {
                mediaSourceList.m30335a(mediaPeriod);
            } else {
                mediaSourceList.m30335a(((ClippingMediaPeriod) mediaPeriod).f16507a);
            }
        } catch (RuntimeException e) {
            Log.m25599a("MediaPeriodHolder", "Period release failed.", e);
        }
    }
}
