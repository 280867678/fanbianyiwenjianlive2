package com.google.android.exoplayer2.analytics;

import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.analytics.PlaybackSessionManager;
import com.google.android.exoplayer2.analytics.PlaybackStats;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoSize;
import com.p380ut.device.AidConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class PlaybackStatsListener implements AnalyticsListener, PlaybackSessionManager.Listener {

    /* renamed from: a */
    public final PlaybackSessionManager f14455a;

    /* renamed from: b */
    public final Map<String, PlaybackStatsTracker> f14456b;

    /* renamed from: c */
    public final Map<String, AnalyticsListener.EventTime> f14457c;
    @Nullable

    /* renamed from: d */
    public final Callback f14458d;

    /* renamed from: e */
    public final boolean f14459e;

    /* renamed from: f */
    public final Timeline.Period f14460f;

    /* renamed from: g */
    public PlaybackStats f14461g;
    @Nullable

    /* renamed from: h */
    public String f14462h;

    /* renamed from: i */
    public long f14463i;

    /* renamed from: j */
    public int f14464j;

    /* renamed from: k */
    public int f14465k;
    @Nullable

    /* renamed from: l */
    public Exception f14466l;

    /* renamed from: m */
    public long f14467m;

    /* renamed from: n */
    public long f14468n;
    @Nullable

    /* renamed from: o */
    public Format f14469o;
    @Nullable

    /* renamed from: p */
    public Format f14470p;

    /* renamed from: q */
    public VideoSize f14471q;

    /* loaded from: classes.dex */
    public interface Callback {
        /* renamed from: a */
        void m29931a(AnalyticsListener.EventTime eventTime, PlaybackStats playbackStats);
    }

    /* loaded from: classes.dex */
    private static final class PlaybackStatsTracker {

        /* renamed from: A */
        public long f14472A;

        /* renamed from: B */
        public long f14473B;

        /* renamed from: C */
        public long f14474C;

        /* renamed from: D */
        public long f14475D;

        /* renamed from: E */
        public long f14476E;

        /* renamed from: F */
        public int f14477F;

        /* renamed from: G */
        public int f14478G;

        /* renamed from: H */
        public int f14479H;

        /* renamed from: I */
        public long f14480I;

        /* renamed from: J */
        public boolean f14481J;

        /* renamed from: K */
        public boolean f14482K;

        /* renamed from: L */
        public boolean f14483L;

        /* renamed from: M */
        public boolean f14484M;

        /* renamed from: N */
        public boolean f14485N;

        /* renamed from: O */
        public long f14486O;
        @Nullable

        /* renamed from: P */
        public Format f14487P;
        @Nullable

        /* renamed from: Q */
        public Format f14488Q;

        /* renamed from: R */
        public long f14489R;

        /* renamed from: S */
        public long f14490S;

        /* renamed from: T */
        public float f14491T;

        /* renamed from: a */
        public final boolean f14492a;

        /* renamed from: b */
        public final long[] f14493b = new long[16];

        /* renamed from: c */
        public final List<PlaybackStats.EventTimeAndPlaybackState> f14494c;

        /* renamed from: d */
        public final List<long[]> f14495d;

        /* renamed from: e */
        public final List<PlaybackStats.EventTimeAndFormat> f14496e;

        /* renamed from: f */
        public final List<PlaybackStats.EventTimeAndFormat> f14497f;

        /* renamed from: g */
        public final List<PlaybackStats.EventTimeAndException> f14498g;

        /* renamed from: h */
        public final List<PlaybackStats.EventTimeAndException> f14499h;

        /* renamed from: i */
        public final boolean f14500i;

        /* renamed from: j */
        public long f14501j;

        /* renamed from: k */
        public boolean f14502k;

        /* renamed from: l */
        public boolean f14503l;

        /* renamed from: m */
        public boolean f14504m;

        /* renamed from: n */
        public int f14505n;

        /* renamed from: o */
        public int f14506o;

        /* renamed from: p */
        public int f14507p;

        /* renamed from: q */
        public int f14508q;

        /* renamed from: r */
        public long f14509r;

        /* renamed from: s */
        public int f14510s;

        /* renamed from: t */
        public long f14511t;

        /* renamed from: u */
        public long f14512u;

        /* renamed from: v */
        public long f14513v;

        /* renamed from: w */
        public long f14514w;

        /* renamed from: x */
        public long f14515x;

        /* renamed from: y */
        public long f14516y;

        /* renamed from: z */
        public long f14517z;

        public PlaybackStatsTracker(boolean z, AnalyticsListener.EventTime eventTime) {
            this.f14492a = z;
            this.f14494c = z ? new ArrayList<>() : Collections.emptyList();
            this.f14495d = z ? new ArrayList<>() : Collections.emptyList();
            this.f14496e = z ? new ArrayList<>() : Collections.emptyList();
            this.f14497f = z ? new ArrayList<>() : Collections.emptyList();
            this.f14498g = z ? new ArrayList<>() : Collections.emptyList();
            this.f14499h = z ? new ArrayList<>() : Collections.emptyList();
            boolean z2 = false;
            this.f14479H = 0;
            this.f14480I = eventTime.f14381a;
            this.f14501j = -9223372036854775807L;
            this.f14509r = -9223372036854775807L;
            MediaSource.MediaPeriodId mediaPeriodId = eventTime.f14384d;
            if (mediaPeriodId != null && mediaPeriodId.m28177a()) {
                z2 = true;
            }
            this.f14500i = z2;
            this.f14512u = -1L;
            this.f14511t = -1L;
            this.f14510s = -1;
            this.f14491T = 1.0f;
        }

        /* renamed from: a */
        public static boolean m29929a(int i) {
            return i == 4 || i == 7;
        }

        /* renamed from: a */
        public static boolean m29928a(int i, int i2) {
            return ((i != 1 && i != 2 && i != 14) || i2 == 1 || i2 == 2 || i2 == 14 || i2 == 3 || i2 == 4 || i2 == 9 || i2 == 11) ? false : true;
        }

        /* renamed from: b */
        public static boolean m29918b(int i) {
            return i == 3 || i == 4 || i == 9;
        }

        /* renamed from: c */
        public static boolean m29915c(int i) {
            return i == 6 || i == 7 || i == 10;
        }

        /* renamed from: a */
        public void m29930a() {
            this.f14482K = true;
        }

        /* renamed from: b */
        public void m29919b() {
            this.f14483L = true;
            this.f14481J = false;
        }

        /* renamed from: c */
        public final void m29914c(long j) {
            Format format;
            if (this.f14479H == 3 && (format = this.f14487P) != null) {
                long j2 = ((float) (j - this.f14489R)) * this.f14491T;
                int i = format.f13938r;
                if (i != -1) {
                    this.f14513v += j2;
                    this.f14514w += i * j2;
                }
                int i2 = this.f14487P.f13928h;
                if (i2 != -1) {
                    this.f14515x += j2;
                    this.f14516y += j2 * i2;
                }
            }
            this.f14489R = j;
        }

        /* renamed from: d */
        public final void m29913d(long j) {
            if (m29915c(this.f14479H)) {
                long j2 = j - this.f14486O;
                long j3 = this.f14509r;
                if (j3 == -9223372036854775807L || j2 > j3) {
                    this.f14509r = j2;
                }
            }
        }

        /* renamed from: a */
        public void m29921a(AnalyticsListener.EventTime eventTime, boolean z, long j) {
            int i = 11;
            if (this.f14479H != 11 && !z) {
                i = 15;
            }
            m29925a(eventTime.f14381a, j);
            m29914c(eventTime.f14381a);
            m29917b(eventTime.f14381a);
            m29927a(i, eventTime);
        }

        /* renamed from: b */
        public final void m29916b(AnalyticsListener.EventTime eventTime, @Nullable Format format) {
            int i;
            int i2;
            if (!Util.m25334a(this.f14487P, format)) {
                m29914c(eventTime.f14381a);
                if (format != null) {
                    if (this.f14510s == -1 && (i2 = format.f13938r) != -1) {
                        this.f14510s = i2;
                    }
                    if (this.f14511t == -1 && (i = format.f13928h) != -1) {
                        this.f14511t = i;
                    }
                }
                this.f14487P = format;
                if (this.f14492a) {
                    this.f14496e.add(new PlaybackStats.EventTimeAndFormat(eventTime, this.f14487P));
                }
            }
        }

        /* renamed from: a */
        public void m29923a(Player player, AnalyticsListener.EventTime eventTime, boolean z, long j, boolean z2, int i, boolean z3, boolean z4, @Nullable ExoPlaybackException exoPlaybackException, @Nullable Exception exc, long j2, long j3, @Nullable Format format, @Nullable Format format2, @Nullable VideoSize videoSize) {
            TrackSelection[] a;
            if (j != -9223372036854775807L) {
                m29925a(eventTime.f14381a, j);
                this.f14481J = true;
            }
            if (player.getPlaybackState() != 2) {
                this.f14481J = false;
            }
            int playbackState = player.getPlaybackState();
            if (playbackState == 1 || playbackState == 4 || z2) {
                this.f14483L = false;
            }
            if (exoPlaybackException != null) {
                this.f14484M = true;
                this.f14477F++;
                if (this.f14492a) {
                    this.f14498g.add(new PlaybackStats.EventTimeAndException(eventTime, exoPlaybackException));
                }
            } else if (player.mo30157h() == null) {
                this.f14484M = false;
            }
            if (this.f14482K && !this.f14483L) {
                boolean z5 = false;
                boolean z6 = false;
                for (TrackSelection trackSelection : player.mo30143o().m26507a()) {
                    if (trackSelection != null && trackSelection.length() > 0) {
                        int g = MimeTypes.m25571g(trackSelection.mo26512a(0).f13932l);
                        if (g == 2) {
                            z5 = true;
                        } else if (g == 1) {
                            z6 = true;
                        }
                    }
                }
                if (!z5) {
                    m29916b(eventTime, null);
                }
                if (!z6) {
                    m29922a(eventTime, (Format) null);
                }
            }
            if (format != null) {
                m29916b(eventTime, format);
            }
            if (format2 != null) {
                m29922a(eventTime, format2);
            }
            Format format3 = this.f14487P;
            if (!(format3 == null || format3.f13938r != -1 || videoSize == null)) {
                m29916b(eventTime, format3.m30541a().m30485p(videoSize.f19765c).m30506f(videoSize.f19766d).m30531a());
            }
            if (z4) {
                this.f14485N = true;
            }
            if (z3) {
                this.f14476E++;
            }
            this.f14475D += i;
            this.f14473B += j2;
            this.f14474C += j3;
            if (exc != null) {
                this.f14478G++;
                if (this.f14492a) {
                    this.f14499h.add(new PlaybackStats.EventTimeAndException(eventTime, exc));
                }
            }
            int a2 = m29924a(player);
            float f = player.mo30226a().f14191c;
            if (!(this.f14479H == a2 && this.f14491T == f)) {
                m29925a(eventTime.f14381a, z ? eventTime.f14385e : -9223372036854775807L);
                m29914c(eventTime.f14381a);
                m29917b(eventTime.f14381a);
            }
            this.f14491T = f;
            if (this.f14479H != a2) {
                m29927a(a2, eventTime);
            }
        }

        /* renamed from: b */
        public final void m29917b(long j) {
            Format format;
            int i;
            if (!(this.f14479H != 3 || (format = this.f14488Q) == null || (i = format.f13928h) == -1)) {
                long j2 = ((float) (j - this.f14490S)) * this.f14491T;
                this.f14517z += j2;
                this.f14472A += j2 * i;
            }
            this.f14490S = j;
        }

        /* renamed from: a */
        public PlaybackStats m29920a(boolean z) {
            ArrayList arrayList;
            long[] jArr;
            List list;
            List list2;
            List list3;
            long[] jArr2 = this.f14493b;
            List<long[]> list4 = this.f14495d;
            if (!z) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long[] copyOf = Arrays.copyOf(this.f14493b, 16);
                long max = Math.max(0L, elapsedRealtime - this.f14480I);
                int i = this.f14479H;
                copyOf[i] = copyOf[i] + max;
                m29913d(elapsedRealtime);
                m29914c(elapsedRealtime);
                m29917b(elapsedRealtime);
                ArrayList arrayList2 = new ArrayList(this.f14495d);
                if (this.f14492a && this.f14479H == 3) {
                    arrayList2.add(m29926a(elapsedRealtime));
                }
                jArr = copyOf;
                arrayList = arrayList2;
            } else {
                jArr = jArr2;
                arrayList = list4;
            }
            int i2 = (this.f14504m || !this.f14502k) ? 1 : 0;
            long j = i2 != 0 ? -9223372036854775807L : jArr[2];
            int i3 = jArr[1] > 0 ? 1 : 0;
            if (z) {
                list = this.f14496e;
            } else {
                list = new ArrayList(this.f14496e);
            }
            List list5 = list;
            if (z) {
                list2 = this.f14497f;
            } else {
                list2 = new ArrayList(this.f14497f);
            }
            List list6 = list2;
            if (z) {
                list3 = this.f14494c;
            } else {
                list3 = new ArrayList(this.f14494c);
            }
            List list7 = list3;
            long j2 = this.f14501j;
            boolean z2 = this.f14482K;
            int i4 = !this.f14502k ? 1 : 0;
            boolean z3 = this.f14503l;
            int i5 = i2 ^ 1;
            int i6 = this.f14505n;
            int i7 = this.f14506o;
            int i8 = this.f14507p;
            int i9 = this.f14508q;
            long j3 = this.f14509r;
            boolean z4 = this.f14500i;
            return new PlaybackStats(1, jArr, list7, arrayList, j2, z2 ? 1 : 0, i4, z3 ? 1 : 0, i3, j, i5, i6, i7, i8, i9, j3, z4 ? 1 : 0, list5, list6, this.f14513v, this.f14514w, this.f14515x, this.f14516y, this.f14517z, this.f14472A, this.f14510s == -1 ? 0 : 1, this.f14511t == -1 ? 0 : 1, this.f14510s, this.f14511t, this.f14512u == -1 ? 0 : 1, this.f14512u, this.f14473B, this.f14474C, this.f14475D, this.f14476E, this.f14477F > 0 ? 1 : 0, this.f14477F, this.f14478G, this.f14498g, this.f14499h);
        }

        /* renamed from: a */
        public final void m29927a(int i, AnalyticsListener.EventTime eventTime) {
            boolean z = false;
            Assertions.m25714a(eventTime.f14381a >= this.f14480I);
            long j = eventTime.f14381a;
            long[] jArr = this.f14493b;
            int i2 = this.f14479H;
            jArr[i2] = jArr[i2] + (j - this.f14480I);
            if (this.f14501j == -9223372036854775807L) {
                this.f14501j = j;
            }
            this.f14504m |= m29928a(this.f14479H, i);
            this.f14502k |= m29918b(i);
            boolean z2 = this.f14503l;
            if (i == 11) {
                z = true;
            }
            this.f14503l = z2 | z;
            if (!m29929a(this.f14479H) && m29929a(i)) {
                this.f14505n++;
            }
            if (i == 5) {
                this.f14507p++;
            }
            if (!m29915c(this.f14479H) && m29915c(i)) {
                this.f14508q++;
                this.f14486O = eventTime.f14381a;
            }
            if (m29915c(this.f14479H) && this.f14479H != 7 && i == 7) {
                this.f14506o++;
            }
            m29913d(eventTime.f14381a);
            this.f14479H = i;
            this.f14480I = eventTime.f14381a;
            if (this.f14492a) {
                this.f14494c.add(new PlaybackStats.EventTimeAndPlaybackState(eventTime, this.f14479H));
            }
        }

        /* renamed from: a */
        public final int m29924a(Player player) {
            int playbackState = player.getPlaybackState();
            if (this.f14481J && this.f14482K) {
                return 5;
            }
            if (this.f14484M) {
                return 13;
            }
            if (!this.f14482K) {
                return this.f14485N ? 1 : 0;
            }
            if (this.f14483L) {
                return 14;
            }
            if (playbackState == 4) {
                return 11;
            }
            if (playbackState == 2) {
                int i = this.f14479H;
                if (i == 0 || i == 1 || i == 2 || i == 14) {
                    return 2;
                }
                if (!player.mo30139q()) {
                    return 7;
                }
                return player.mo30151k() != 0 ? 10 : 6;
            } else if (playbackState == 3) {
                if (!player.mo30139q()) {
                    return 4;
                }
                return player.mo30151k() != 0 ? 9 : 3;
            } else if (playbackState != 1 || this.f14479H == 0) {
                return this.f14479H;
            } else {
                return 12;
            }
        }

        /* renamed from: a */
        public final void m29925a(long j, long j2) {
            if (this.f14492a) {
                if (this.f14479H != 3) {
                    if (j2 != -9223372036854775807L) {
                        if (!this.f14495d.isEmpty()) {
                            List<long[]> list = this.f14495d;
                            long j3 = list.get(list.size() - 1)[1];
                            if (j3 != j2) {
                                this.f14495d.add(new long[]{j, j3});
                            }
                        }
                    } else {
                        return;
                    }
                }
                this.f14495d.add(j2 == -9223372036854775807L ? m29926a(j) : new long[]{j, j2});
            }
        }

        /* renamed from: a */
        public final long[] m29926a(long j) {
            List<long[]> list = this.f14495d;
            long[] jArr = list.get(list.size() - 1);
            return new long[]{j, jArr[1] + (((float) (j - jArr[0])) * this.f14491T)};
        }

        /* renamed from: a */
        public final void m29922a(AnalyticsListener.EventTime eventTime, @Nullable Format format) {
            int i;
            if (!Util.m25334a(this.f14488Q, format)) {
                m29917b(eventTime.f14381a);
                if (!(format == null || this.f14512u != -1 || (i = format.f13928h) == -1)) {
                    this.f14512u = i;
                }
                this.f14488Q = format;
                if (this.f14492a) {
                    this.f14497f.add(new PlaybackStats.EventTimeAndFormat(eventTime, this.f14488Q));
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo104a(AnalyticsListener.EventTime eventTime) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35983h(this, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo103a(AnalyticsListener.EventTime eventTime, float f) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36048a((AnalyticsListener) this, eventTime, f);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo102a(AnalyticsListener.EventTime eventTime, int i) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36047a((AnalyticsListener) this, eventTime, i);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo101a(AnalyticsListener.EventTime eventTime, int i, int i2) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36046a((AnalyticsListener) this, eventTime, i, i2);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo100a(AnalyticsListener.EventTime eventTime, int i, int i2, int i3, float f) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36045a(this, eventTime, i, i2, i3, f);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo99a(AnalyticsListener.EventTime eventTime, int i, Format format) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36042a(this, eventTime, i, format);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo98a(AnalyticsListener.EventTime eventTime, int i, DecoderCounters decoderCounters) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36012b(this, eventTime, i, decoderCounters);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo97a(AnalyticsListener.EventTime eventTime, int i, String str, long j) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36040a(this, eventTime, i, str, j);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo96a(AnalyticsListener.EventTime eventTime, long j) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36039a(this, eventTime, j);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo95a(AnalyticsListener.EventTime eventTime, long j, int i) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36038a(this, eventTime, j, i);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo94a(AnalyticsListener.EventTime eventTime, Format format) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36011b(this, eventTime, format);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo93a(AnalyticsListener.EventTime eventTime, Format format, @Nullable DecoderReuseEvaluation decoderReuseEvaluation) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36010b(this, eventTime, format, decoderReuseEvaluation);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo92a(AnalyticsListener.EventTime eventTime, @Nullable MediaItem mediaItem, int i) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36034a((AnalyticsListener) this, eventTime, mediaItem, i);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo91a(AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36033a(this, eventTime, mediaMetadata);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo89a(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36009b(this, eventTime, decoderCounters);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo88a(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35997c(this, eventTime, loadEventInfo, mediaLoadData);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo85a(AnalyticsListener.EventTime eventTime, Exception exc) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36006b(this, eventTime, exc);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo84a(AnalyticsListener.EventTime eventTime, String str) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36005b(this, eventTime, str);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo83a(AnalyticsListener.EventTime eventTime, String str, long j) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36020a((AnalyticsListener) this, eventTime, str, j);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo82a(AnalyticsListener.EventTime eventTime, String str, long j, long j2) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36003b(this, eventTime, str, j, j2);
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager.Listener
    /* renamed from: a */
    public void mo29938a(AnalyticsListener.EventTime eventTime, String str, String str2) {
        PlaybackStatsTracker playbackStatsTracker = this.f14456b.get(str);
        Assertions.m25717a(playbackStatsTracker);
        playbackStatsTracker.m29919b();
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo81a(AnalyticsListener.EventTime eventTime, List<Metadata> list) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36018a(this, eventTime, list);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo80a(AnalyticsListener.EventTime eventTime, boolean z) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35995c(this, eventTime, z);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo79a(AnalyticsListener.EventTime eventTime, boolean z, int i) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36001b(this, eventTime, z, i);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: b */
    public /* synthetic */ void mo78b(AnalyticsListener.EventTime eventTime) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35994d(this, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: b */
    public /* synthetic */ void mo77b(AnalyticsListener.EventTime eventTime, int i) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35999c(this, eventTime, i);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: b */
    public /* synthetic */ void mo76b(AnalyticsListener.EventTime eventTime, int i, DecoderCounters decoderCounters) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36041a(this, eventTime, i, decoderCounters);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: b */
    public /* synthetic */ void mo75b(AnalyticsListener.EventTime eventTime, Format format) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36036a(this, eventTime, format);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: b */
    public /* synthetic */ void mo74b(AnalyticsListener.EventTime eventTime, Format format, @Nullable DecoderReuseEvaluation decoderReuseEvaluation) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36035a(this, eventTime, format, decoderReuseEvaluation);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: b */
    public /* synthetic */ void mo73b(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35998c(this, eventTime, decoderCounters);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: b */
    public /* synthetic */ void mo72b(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36028a(this, eventTime, loadEventInfo, mediaLoadData);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: b */
    public /* synthetic */ void mo71b(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36007b(this, eventTime, mediaLoadData);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: b */
    public /* synthetic */ void mo70b(AnalyticsListener.EventTime eventTime, Exception exc) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35991d(this, eventTime, exc);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: b */
    public /* synthetic */ void mo69b(AnalyticsListener.EventTime eventTime, String str) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36021a(this, eventTime, str);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: b */
    public /* synthetic */ void mo68b(AnalyticsListener.EventTime eventTime, String str, long j) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36004b(this, eventTime, str, j);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: b */
    public /* synthetic */ void mo67b(AnalyticsListener.EventTime eventTime, String str, long j, long j2) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36019a(this, eventTime, str, j, j2);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: b */
    public /* synthetic */ void mo66b(AnalyticsListener.EventTime eventTime, boolean z) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35987e(this, eventTime, z);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: c */
    public /* synthetic */ void mo65c(AnalyticsListener.EventTime eventTime) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35984g(this, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: c */
    public /* synthetic */ void mo64c(AnalyticsListener.EventTime eventTime, int i) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36014b(this, eventTime, i);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: c */
    public /* synthetic */ void mo63c(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35992d(this, eventTime, decoderCounters);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: c */
    public /* synthetic */ void mo62c(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36008b(this, eventTime, loadEventInfo, mediaLoadData);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: c */
    public /* synthetic */ void mo61c(AnalyticsListener.EventTime eventTime, Exception exc) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36023a(this, eventTime, exc);
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager.Listener
    /* renamed from: c */
    public void mo29933c(AnalyticsListener.EventTime eventTime, String str) {
        PlaybackStatsTracker playbackStatsTracker = this.f14456b.get(str);
        Assertions.m25717a(playbackStatsTracker);
        playbackStatsTracker.m29930a();
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: c */
    public /* synthetic */ void mo60c(AnalyticsListener.EventTime eventTime, boolean z) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36002b(this, eventTime, z);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: d */
    public /* synthetic */ void mo59d(AnalyticsListener.EventTime eventTime) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35989e(this, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: d */
    public /* synthetic */ void mo58d(AnalyticsListener.EventTime eventTime, int i) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35993d(this, eventTime, i);
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager.Listener
    /* renamed from: d */
    public void mo29932d(AnalyticsListener.EventTime eventTime, String str) {
        this.f14456b.put(str, new PlaybackStatsTracker(this.f14459e, eventTime));
        this.f14457c.put(str, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: e */
    public /* synthetic */ void mo57e(AnalyticsListener.EventTime eventTime) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35986f(this, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onAudioDisabled(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36030a(this, eventTime, decoderCounters);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onAudioUnderrun(AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36043a(this, eventTime, i, j, j2);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onBandwidthEstimate(AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
        this.f14467m = i;
        this.f14468n = j;
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onDrmKeysLoaded(AnalyticsListener.EventTime eventTime) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36049a(this, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onDrmKeysRemoved(AnalyticsListener.EventTime eventTime) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36015b(this, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onDrmKeysRestored(AnalyticsListener.EventTime eventTime) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36000c(this, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDrmSessionManagerError(AnalyticsListener.EventTime eventTime, Exception exc) {
        this.f14466l = exc;
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDroppedVideoFrames(AnalyticsListener.EventTime eventTime, int i, long j) {
        this.f14465k = i;
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onIsLoadingChanged(AnalyticsListener.EventTime eventTime, boolean z) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36017a(this, eventTime, z);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onMetadata(AnalyticsListener.EventTime eventTime, Metadata metadata) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36029a(this, eventTime, metadata);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onPlayWhenReadyChanged(AnalyticsListener.EventTime eventTime, boolean z, int i) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36016a(this, eventTime, z, i);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onPlaybackParametersChanged(AnalyticsListener.EventTime eventTime, PlaybackParameters playbackParameters) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36032a(this, eventTime, playbackParameters);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onPlayerError(AnalyticsListener.EventTime eventTime, ExoPlaybackException exoPlaybackException) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36037a((AnalyticsListener) this, eventTime, exoPlaybackException);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onRenderedFirstFrame(AnalyticsListener.EventTime eventTime, Object obj, long j) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36022a(this, eventTime, obj, j);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onRepeatModeChanged(AnalyticsListener.EventTime eventTime, int i) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35988e(this, eventTime, i);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onShuffleModeChanged(AnalyticsListener.EventTime eventTime, boolean z) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35990d(this, eventTime, z);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onTimelineChanged(AnalyticsListener.EventTime eventTime, int i) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35985f(this, eventTime, i);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onTracksChanged(AnalyticsListener.EventTime eventTime, TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36025a(this, eventTime, trackGroupArray, trackSelectionArray);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onVideoSizeChanged(AnalyticsListener.EventTime eventTime, VideoSize videoSize) {
        this.f14471q = videoSize;
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager.Listener
    /* renamed from: a */
    public void mo29937a(AnalyticsListener.EventTime eventTime, String str, boolean z) {
        PlaybackStatsTracker remove = this.f14456b.remove(str);
        Assertions.m25717a(remove);
        PlaybackStatsTracker playbackStatsTracker = remove;
        AnalyticsListener.EventTime remove2 = this.f14457c.remove(str);
        Assertions.m25717a(remove2);
        AnalyticsListener.EventTime eventTime2 = remove2;
        playbackStatsTracker.m29921a(eventTime, z, str.equals(this.f14462h) ? this.f14463i : -9223372036854775807L);
        PlaybackStats a = playbackStatsTracker.m29920a(true);
        this.f14461g = PlaybackStats.m29939a(this.f14461g, a);
        Callback callback = this.f14458d;
        if (callback != null) {
            callback.m29931a(eventTime2, a);
        }
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public void mo90a(AnalyticsListener.EventTime eventTime, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
        if (this.f14462h == null) {
            this.f14462h = this.f14455a.mo29945a();
            this.f14463i = positionInfo.f14203f;
        }
        this.f14464j = i;
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public void mo87a(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z) {
        this.f14466l = iOException;
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public void mo86a(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        int i = mediaLoadData.f16629b;
        if (i == 2 || i == 0) {
            this.f14469o = mediaLoadData.f16630c;
        } else if (i == 1) {
            this.f14470p = mediaLoadData.f16630c;
        }
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public void mo105a(Player player, AnalyticsListener.Events events) {
        if (events.m29967a() != 0) {
            m29936a(events);
            for (String str : this.f14456b.keySet()) {
                Pair<AnalyticsListener.EventTime, Boolean> a = m29935a(events, str);
                PlaybackStatsTracker playbackStatsTracker = this.f14456b.get(str);
                boolean a2 = m29934a(events, str, 12);
                boolean a3 = m29934a(events, str, 1023);
                boolean a4 = m29934a(events, str, 1012);
                boolean a5 = m29934a(events, str, 1000);
                boolean a6 = m29934a(events, str, 11);
                boolean z = m29934a(events, str, AidConstants.EVENT_NETWORK_ERROR) || m29934a(events, str, 1032);
                boolean a7 = m29934a(events, str, 1006);
                boolean a8 = m29934a(events, str, 1004);
                playbackStatsTracker.m29923a(player, (AnalyticsListener.EventTime) a.first, ((Boolean) a.second).booleanValue(), str.equals(this.f14462h) ? this.f14463i : -9223372036854775807L, a2, a3 ? this.f14465k : 0, a4, a5, a6 ? player.mo30157h() : null, z ? this.f14466l : null, a7 ? this.f14467m : 0L, a7 ? this.f14468n : 0L, a8 ? this.f14469o : null, a8 ? this.f14470p : null, m29934a(events, str, 1028) ? this.f14471q : null);
            }
            this.f14469o = null;
            this.f14470p = null;
            this.f14462h = null;
            if (events.m29966a(1036)) {
                this.f14455a.mo29944a(events.m29964c(1036));
            }
        }
    }

    /* renamed from: a */
    public final void m29936a(AnalyticsListener.Events events) {
        for (int i = 0; i < events.m29967a(); i++) {
            int b = events.m29965b(i);
            AnalyticsListener.EventTime c = events.m29964c(b);
            if (b == 0) {
                this.f14455a.mo29940c(c);
            } else if (b == 12) {
                this.f14455a.mo29943a(c, this.f14464j);
            } else {
                this.f14455a.mo29941b(c);
            }
        }
    }

    /* renamed from: a */
    public final Pair<AnalyticsListener.EventTime, Boolean> m29935a(AnalyticsListener.Events events, String str) {
        AnalyticsListener.EventTime eventTime;
        MediaSource.MediaPeriodId mediaPeriodId;
        AnalyticsListener.EventTime eventTime2 = null;
        boolean z = false;
        for (int i = 0; i < events.m29967a(); i++) {
            AnalyticsListener.EventTime c = events.m29964c(events.m29965b(i));
            boolean a = this.f14455a.mo29942a(c, str);
            if (eventTime2 == null || ((a && !z) || (a == z && c.f14381a > eventTime2.f14381a))) {
                eventTime2 = c;
                z = a;
            }
        }
        Assertions.m25717a(eventTime2);
        if (z || (mediaPeriodId = eventTime2.f14384d) == null || !mediaPeriodId.m28177a()) {
            eventTime = eventTime2;
        } else {
            long b = eventTime2.f14382b.mo30083a(eventTime2.f14384d.f16640a, this.f14460f).m30072b(eventTime2.f14384d.f16641b);
            if (b == Long.MIN_VALUE) {
                b = this.f14460f.f14330e;
            }
            long f = b + this.f14460f.m30064f();
            long j = eventTime2.f14381a;
            Timeline timeline = eventTime2.f14382b;
            int i2 = eventTime2.f14383c;
            MediaSource.MediaPeriodId mediaPeriodId2 = eventTime2.f14384d;
            eventTime = new AnalyticsListener.EventTime(j, timeline, i2, new MediaSource.MediaPeriodId(mediaPeriodId2.f16640a, mediaPeriodId2.f16643d, mediaPeriodId2.f16641b), C2980C.m30773b(f), eventTime2.f14382b, eventTime2.f14387g, eventTime2.f14388h, eventTime2.f14389i, eventTime2.f14390j);
            z = this.f14455a.mo29942a(eventTime, str);
        }
        return Pair.create(eventTime, Boolean.valueOf(z));
    }

    /* renamed from: a */
    public final boolean m29934a(AnalyticsListener.Events events, String str, int i) {
        return events.m29966a(i) && this.f14455a.mo29942a(events.m29964c(i), str);
    }
}
