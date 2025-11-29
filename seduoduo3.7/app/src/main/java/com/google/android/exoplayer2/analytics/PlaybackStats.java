package com.google.android.exoplayer2.analytics;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class PlaybackStats {

    /* renamed from: a */
    public static final PlaybackStats f14408a = m29939a(new PlaybackStats[0]);

    /* renamed from: A */
    public final int f14409A;

    /* renamed from: B */
    public final int f14410B;

    /* renamed from: C */
    public final long f14411C;

    /* renamed from: D */
    public final int f14412D;

    /* renamed from: E */
    public final long f14413E;

    /* renamed from: F */
    public final long f14414F;

    /* renamed from: G */
    public final long f14415G;

    /* renamed from: H */
    public final long f14416H;

    /* renamed from: I */
    public final long f14417I;

    /* renamed from: J */
    public final int f14418J;

    /* renamed from: K */
    public final int f14419K;

    /* renamed from: L */
    public final int f14420L;

    /* renamed from: M */
    public final List<EventTimeAndException> f14421M;

    /* renamed from: N */
    public final List<EventTimeAndException> f14422N;

    /* renamed from: O */
    public final long[] f14423O;

    /* renamed from: b */
    public final int f14424b;

    /* renamed from: c */
    public final List<EventTimeAndPlaybackState> f14425c;

    /* renamed from: d */
    public final List<long[]> f14426d;

    /* renamed from: e */
    public final long f14427e;

    /* renamed from: f */
    public final int f14428f;

    /* renamed from: g */
    public final int f14429g;

    /* renamed from: h */
    public final int f14430h;

    /* renamed from: i */
    public final int f14431i;

    /* renamed from: j */
    public final long f14432j;

    /* renamed from: k */
    public final int f14433k;

    /* renamed from: l */
    public final int f14434l;

    /* renamed from: m */
    public final int f14435m;

    /* renamed from: n */
    public final int f14436n;

    /* renamed from: o */
    public final int f14437o;

    /* renamed from: p */
    public final long f14438p;

    /* renamed from: q */
    public final int f14439q;

    /* renamed from: r */
    public final List<EventTimeAndFormat> f14440r;

    /* renamed from: s */
    public final List<EventTimeAndFormat> f14441s;

    /* renamed from: t */
    public final long f14442t;

    /* renamed from: u */
    public final long f14443u;

    /* renamed from: v */
    public final long f14444v;

    /* renamed from: w */
    public final long f14445w;

    /* renamed from: x */
    public final long f14446x;

    /* renamed from: y */
    public final long f14447y;

    /* renamed from: z */
    public final int f14448z;

    /* loaded from: classes.dex */
    public static final class EventTimeAndException {

        /* renamed from: a */
        public final AnalyticsListener.EventTime f14449a;

        /* renamed from: b */
        public final Exception f14450b;

        public EventTimeAndException(AnalyticsListener.EventTime eventTime, Exception exc) {
            this.f14449a = eventTime;
            this.f14450b = exc;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || EventTimeAndException.class != obj.getClass()) {
                return false;
            }
            EventTimeAndException eventTimeAndException = (EventTimeAndException) obj;
            if (!this.f14449a.equals(eventTimeAndException.f14449a)) {
                return false;
            }
            return this.f14450b.equals(eventTimeAndException.f14450b);
        }

        public int hashCode() {
            return (this.f14449a.hashCode() * 31) + this.f14450b.hashCode();
        }
    }

    /* loaded from: classes.dex */
    public static final class EventTimeAndFormat {

        /* renamed from: a */
        public final AnalyticsListener.EventTime f14451a;
        @Nullable

        /* renamed from: b */
        public final Format f14452b;

        public EventTimeAndFormat(AnalyticsListener.EventTime eventTime, @Nullable Format format) {
            this.f14451a = eventTime;
            this.f14452b = format;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || EventTimeAndFormat.class != obj.getClass()) {
                return false;
            }
            EventTimeAndFormat eventTimeAndFormat = (EventTimeAndFormat) obj;
            if (!this.f14451a.equals(eventTimeAndFormat.f14451a)) {
                return false;
            }
            Format format = this.f14452b;
            return format != null ? format.equals(eventTimeAndFormat.f14452b) : eventTimeAndFormat.f14452b == null;
        }

        public int hashCode() {
            int hashCode = this.f14451a.hashCode() * 31;
            Format format = this.f14452b;
            return hashCode + (format != null ? format.hashCode() : 0);
        }
    }

    /* loaded from: classes.dex */
    public static final class EventTimeAndPlaybackState {

        /* renamed from: a */
        public final AnalyticsListener.EventTime f14453a;

        /* renamed from: b */
        public final int f14454b;

        public EventTimeAndPlaybackState(AnalyticsListener.EventTime eventTime, int i) {
            this.f14453a = eventTime;
            this.f14454b = i;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || EventTimeAndPlaybackState.class != obj.getClass()) {
                return false;
            }
            EventTimeAndPlaybackState eventTimeAndPlaybackState = (EventTimeAndPlaybackState) obj;
            if (this.f14454b != eventTimeAndPlaybackState.f14454b) {
                return false;
            }
            return this.f14453a.equals(eventTimeAndPlaybackState.f14453a);
        }

        public int hashCode() {
            return (this.f14453a.hashCode() * 31) + this.f14454b;
        }
    }

    public PlaybackStats(int i, long[] jArr, List<EventTimeAndPlaybackState> list, List<long[]> list2, long j, int i2, int i3, int i4, int i5, long j2, int i6, int i7, int i8, int i9, int i10, long j3, int i11, List<EventTimeAndFormat> list3, List<EventTimeAndFormat> list4, long j4, long j5, long j6, long j7, long j8, long j9, int i12, int i13, int i14, long j10, int i15, long j11, long j12, long j13, long j14, long j15, int i16, int i17, int i18, List<EventTimeAndException> list5, List<EventTimeAndException> list6) {
        this.f14424b = i;
        this.f14423O = jArr;
        this.f14425c = Collections.unmodifiableList(list);
        this.f14426d = Collections.unmodifiableList(list2);
        this.f14427e = j;
        this.f14428f = i2;
        this.f14429g = i3;
        this.f14430h = i4;
        this.f14431i = i5;
        this.f14432j = j2;
        this.f14433k = i6;
        this.f14434l = i7;
        this.f14435m = i8;
        this.f14436n = i9;
        this.f14437o = i10;
        this.f14438p = j3;
        this.f14439q = i11;
        this.f14440r = Collections.unmodifiableList(list3);
        this.f14441s = Collections.unmodifiableList(list4);
        this.f14442t = j4;
        this.f14443u = j5;
        this.f14444v = j6;
        this.f14445w = j7;
        this.f14446x = j8;
        this.f14447y = j9;
        this.f14448z = i12;
        this.f14409A = i13;
        this.f14410B = i14;
        this.f14411C = j10;
        this.f14412D = i15;
        this.f14413E = j11;
        this.f14414F = j12;
        this.f14415G = j13;
        this.f14416H = j14;
        this.f14417I = j15;
        this.f14418J = i16;
        this.f14419K = i17;
        this.f14420L = i18;
        this.f14421M = Collections.unmodifiableList(list5);
        this.f14422N = Collections.unmodifiableList(list6);
    }

    /* renamed from: a */
    public static PlaybackStats m29939a(PlaybackStats... playbackStatsArr) {
        int i;
        int i2 = 16;
        long[] jArr = new long[16];
        int length = playbackStatsArr.length;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        long j9 = 0;
        long j10 = 0;
        int i3 = -1;
        long j11 = -9223372036854775807L;
        int i4 = 0;
        int i5 = 0;
        long j12 = -9223372036854775807L;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        long j13 = -9223372036854775807L;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        long j14 = -1;
        int i18 = 0;
        long j15 = -1;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        while (i4 < length) {
            PlaybackStats playbackStats = playbackStatsArr[i4];
            i5 += playbackStats.f14424b;
            for (int i22 = 0; i22 < i2; i22++) {
                jArr[i22] = jArr[i22] + playbackStats.f14423O[i22];
            }
            if (j12 == -9223372036854775807L) {
                j12 = playbackStats.f14427e;
                i = length;
            } else {
                i = length;
                long j16 = playbackStats.f14427e;
                if (j16 != -9223372036854775807L) {
                    j12 = Math.min(j12, j16);
                }
            }
            i6 += playbackStats.f14428f;
            i7 += playbackStats.f14429g;
            i8 += playbackStats.f14430h;
            i9 += playbackStats.f14431i;
            if (j13 == -9223372036854775807L) {
                j13 = playbackStats.f14432j;
            } else {
                long j17 = playbackStats.f14432j;
                if (j17 != -9223372036854775807L) {
                    j13 += j17;
                }
            }
            i10 += playbackStats.f14433k;
            i11 += playbackStats.f14434l;
            i12 += playbackStats.f14435m;
            i13 += playbackStats.f14436n;
            i14 += playbackStats.f14437o;
            if (j11 == -9223372036854775807L) {
                j11 = playbackStats.f14438p;
            } else {
                long j18 = playbackStats.f14438p;
                if (j18 != -9223372036854775807L) {
                    j11 = Math.max(j11, j18);
                }
            }
            i15 += playbackStats.f14439q;
            j += playbackStats.f14442t;
            j2 += playbackStats.f14443u;
            j3 += playbackStats.f14444v;
            j4 += playbackStats.f14445w;
            j5 += playbackStats.f14446x;
            j6 += playbackStats.f14447y;
            i16 += playbackStats.f14448z;
            i17 += playbackStats.f14409A;
            if (i3 == -1) {
                i3 = playbackStats.f14410B;
            } else {
                int i23 = playbackStats.f14410B;
                if (i23 != -1) {
                    i3 += i23;
                }
            }
            if (j14 == -1) {
                j14 = playbackStats.f14411C;
            } else {
                long j19 = playbackStats.f14411C;
                if (j19 != -1) {
                    j14 += j19;
                }
            }
            i18 += playbackStats.f14412D;
            if (j15 == -1) {
                j15 = playbackStats.f14413E;
            } else {
                long j20 = playbackStats.f14413E;
                if (j20 != -1) {
                    j15 += j20;
                }
            }
            j7 += playbackStats.f14414F;
            j8 += playbackStats.f14415G;
            j9 += playbackStats.f14416H;
            j10 += playbackStats.f14417I;
            i19 += playbackStats.f14418J;
            i20 += playbackStats.f14419K;
            i21 += playbackStats.f14420L;
            i4++;
            length = i;
            i2 = 16;
        }
        return new PlaybackStats(i5, jArr, Collections.emptyList(), Collections.emptyList(), j12, i6, i7, i8, i9, j13, i10, i11, i12, i13, i14, j11, i15, Collections.emptyList(), Collections.emptyList(), j, j2, j3, j4, j5, j6, i16, i17, i3, j14, i18, j15, j7, j8, j9, j10, i19, i20, i21, Collections.emptyList(), Collections.emptyList());
    }
}
