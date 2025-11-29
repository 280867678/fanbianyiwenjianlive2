package com.google.android.exoplayer2;

import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelectorResult;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* loaded from: classes.dex */
public final class PlaybackInfo {

    /* renamed from: a */
    public static final MediaSource.MediaPeriodId f14169a = new MediaSource.MediaPeriodId(new Object());

    /* renamed from: b */
    public final Timeline f14170b;

    /* renamed from: c */
    public final MediaSource.MediaPeriodId f14171c;

    /* renamed from: d */
    public final long f14172d;

    /* renamed from: e */
    public final long f14173e;

    /* renamed from: f */
    public final int f14174f;
    @Nullable

    /* renamed from: g */
    public final ExoPlaybackException f14175g;

    /* renamed from: h */
    public final boolean f14176h;

    /* renamed from: i */
    public final TrackGroupArray f14177i;

    /* renamed from: j */
    public final TrackSelectorResult f14178j;

    /* renamed from: k */
    public final List<Metadata> f14179k;

    /* renamed from: l */
    public final MediaSource.MediaPeriodId f14180l;

    /* renamed from: m */
    public final boolean f14181m;

    /* renamed from: n */
    public final int f14182n;

    /* renamed from: o */
    public final PlaybackParameters f14183o;

    /* renamed from: p */
    public final boolean f14184p;

    /* renamed from: q */
    public final boolean f14185q;

    /* renamed from: r */
    public volatile long f14186r;

    /* renamed from: s */
    public volatile long f14187s;

    /* renamed from: t */
    public volatile long f14188t;

    public PlaybackInfo(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, long j, long j2, int i, @Nullable ExoPlaybackException exoPlaybackException, boolean z, TrackGroupArray trackGroupArray, TrackSelectorResult trackSelectorResult, List<Metadata> list, MediaSource.MediaPeriodId mediaPeriodId2, boolean z2, int i2, PlaybackParameters playbackParameters, long j3, long j4, long j5, boolean z3, boolean z4) {
        this.f14170b = timeline;
        this.f14171c = mediaPeriodId;
        this.f14172d = j;
        this.f14173e = j2;
        this.f14174f = i;
        this.f14175g = exoPlaybackException;
        this.f14176h = z;
        this.f14177i = trackGroupArray;
        this.f14178j = trackSelectorResult;
        this.f14179k = list;
        this.f14180l = mediaPeriodId2;
        this.f14181m = z2;
        this.f14182n = i2;
        this.f14183o = playbackParameters;
        this.f14186r = j3;
        this.f14187s = j4;
        this.f14188t = j5;
        this.f14184p = z3;
        this.f14185q = z4;
    }

    /* renamed from: a */
    public static PlaybackInfo m30290a(TrackSelectorResult trackSelectorResult) {
        return new PlaybackInfo(Timeline.f14324a, f14169a, -9223372036854775807L, 0L, 1, null, false, TrackGroupArray.f16880a, trackSelectorResult, ImmutableList.m18412o(), f14169a, false, 0, PlaybackParameters.f14189a, 0L, 0L, 0L, false, false);
    }

    @CheckResult
    /* renamed from: b */
    public PlaybackInfo m30287b(boolean z) {
        return new PlaybackInfo(this.f14170b, this.f14171c, this.f14172d, this.f14173e, this.f14174f, this.f14175g, this.f14176h, this.f14177i, this.f14178j, this.f14179k, this.f14180l, this.f14181m, this.f14182n, this.f14183o, this.f14186r, this.f14187s, this.f14188t, z, this.f14185q);
    }

    @CheckResult
    /* renamed from: c */
    public PlaybackInfo m30286c(boolean z) {
        return new PlaybackInfo(this.f14170b, this.f14171c, this.f14172d, this.f14173e, this.f14174f, this.f14175g, this.f14176h, this.f14177i, this.f14178j, this.f14179k, this.f14180l, this.f14181m, this.f14182n, this.f14183o, this.f14186r, this.f14187s, this.f14188t, this.f14184p, z);
    }

    /* renamed from: a */
    public static MediaSource.MediaPeriodId m30297a() {
        return f14169a;
    }

    @CheckResult
    /* renamed from: a */
    public PlaybackInfo m30291a(MediaSource.MediaPeriodId mediaPeriodId, long j, long j2, long j3, long j4, TrackGroupArray trackGroupArray, TrackSelectorResult trackSelectorResult, List<Metadata> list) {
        return new PlaybackInfo(this.f14170b, mediaPeriodId, j2, j3, this.f14174f, this.f14175g, this.f14176h, trackGroupArray, trackSelectorResult, list, this.f14180l, this.f14181m, this.f14182n, this.f14183o, this.f14186r, j4, j, this.f14184p, this.f14185q);
    }

    @CheckResult
    /* renamed from: a */
    public PlaybackInfo m30293a(Timeline timeline) {
        return new PlaybackInfo(timeline, this.f14171c, this.f14172d, this.f14173e, this.f14174f, this.f14175g, this.f14176h, this.f14177i, this.f14178j, this.f14179k, this.f14180l, this.f14181m, this.f14182n, this.f14183o, this.f14186r, this.f14187s, this.f14188t, this.f14184p, this.f14185q);
    }

    @CheckResult
    /* renamed from: a */
    public PlaybackInfo m30296a(int i) {
        return new PlaybackInfo(this.f14170b, this.f14171c, this.f14172d, this.f14173e, i, this.f14175g, this.f14176h, this.f14177i, this.f14178j, this.f14179k, this.f14180l, this.f14181m, this.f14182n, this.f14183o, this.f14186r, this.f14187s, this.f14188t, this.f14184p, this.f14185q);
    }

    @CheckResult
    /* renamed from: a */
    public PlaybackInfo m30295a(@Nullable ExoPlaybackException exoPlaybackException) {
        return new PlaybackInfo(this.f14170b, this.f14171c, this.f14172d, this.f14173e, this.f14174f, exoPlaybackException, this.f14176h, this.f14177i, this.f14178j, this.f14179k, this.f14180l, this.f14181m, this.f14182n, this.f14183o, this.f14186r, this.f14187s, this.f14188t, this.f14184p, this.f14185q);
    }

    @CheckResult
    /* renamed from: a */
    public PlaybackInfo m30289a(boolean z) {
        return new PlaybackInfo(this.f14170b, this.f14171c, this.f14172d, this.f14173e, this.f14174f, this.f14175g, z, this.f14177i, this.f14178j, this.f14179k, this.f14180l, this.f14181m, this.f14182n, this.f14183o, this.f14186r, this.f14187s, this.f14188t, this.f14184p, this.f14185q);
    }

    @CheckResult
    /* renamed from: a */
    public PlaybackInfo m30292a(MediaSource.MediaPeriodId mediaPeriodId) {
        return new PlaybackInfo(this.f14170b, this.f14171c, this.f14172d, this.f14173e, this.f14174f, this.f14175g, this.f14176h, this.f14177i, this.f14178j, this.f14179k, mediaPeriodId, this.f14181m, this.f14182n, this.f14183o, this.f14186r, this.f14187s, this.f14188t, this.f14184p, this.f14185q);
    }

    @CheckResult
    /* renamed from: a */
    public PlaybackInfo m30288a(boolean z, int i) {
        return new PlaybackInfo(this.f14170b, this.f14171c, this.f14172d, this.f14173e, this.f14174f, this.f14175g, this.f14176h, this.f14177i, this.f14178j, this.f14179k, this.f14180l, z, i, this.f14183o, this.f14186r, this.f14187s, this.f14188t, this.f14184p, this.f14185q);
    }

    @CheckResult
    /* renamed from: a */
    public PlaybackInfo m30294a(PlaybackParameters playbackParameters) {
        return new PlaybackInfo(this.f14170b, this.f14171c, this.f14172d, this.f14173e, this.f14174f, this.f14175g, this.f14176h, this.f14177i, this.f14178j, this.f14179k, this.f14180l, this.f14181m, this.f14182n, playbackParameters, this.f14186r, this.f14187s, this.f14188t, this.f14184p, this.f14185q);
    }
}
