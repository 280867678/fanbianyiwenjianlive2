package com.google.android.exoplayer2.analytics;

import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.analytics.PlaybackSessionManager;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Supplier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import p013c.p017b.p018a.p019a.p020a.C0817ga;

/* loaded from: classes.dex */
public final class DefaultPlaybackSessionManager implements PlaybackSessionManager {

    /* renamed from: a */
    public static final Supplier<String> f14393a = C0817ga.f6653a;

    /* renamed from: b */
    public static final Random f14394b = new Random();

    /* renamed from: c */
    public final Timeline.Window f14395c;

    /* renamed from: d */
    public final Timeline.Period f14396d;

    /* renamed from: e */
    public final HashMap<String, SessionDescriptor> f14397e;

    /* renamed from: f */
    public final Supplier<String> f14398f;

    /* renamed from: g */
    public PlaybackSessionManager.Listener f14399g;

    /* renamed from: h */
    public Timeline f14400h;
    @Nullable

    /* renamed from: i */
    public String f14401i;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class SessionDescriptor {

        /* renamed from: a */
        public final String f14402a;

        /* renamed from: b */
        public int f14403b;

        /* renamed from: c */
        public long f14404c;

        /* renamed from: d */
        public MediaSource.MediaPeriodId f14405d;

        /* renamed from: e */
        public boolean f14406e;

        /* renamed from: f */
        public boolean f14407f;

        public SessionDescriptor(String str, int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            this.f14402a = str;
            this.f14403b = i;
            this.f14404c = mediaPeriodId == null ? -1L : mediaPeriodId.f16643d;
            if (mediaPeriodId != null && mediaPeriodId.m28177a()) {
                this.f14405d = mediaPeriodId;
            }
        }

        /* renamed from: a */
        public boolean m29957a(Timeline timeline, Timeline timeline2) {
            this.f14403b = m29956a(timeline, timeline2, this.f14403b);
            if (this.f14403b == -1) {
                return false;
            }
            MediaSource.MediaPeriodId mediaPeriodId = this.f14405d;
            return mediaPeriodId == null || timeline2.mo27794a(mediaPeriodId.f16640a) != -1;
        }

        /* renamed from: b */
        public void m29952b(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            if (this.f14404c == -1 && i == this.f14403b && mediaPeriodId != null) {
                this.f14404c = mediaPeriodId.f16643d;
            }
        }

        /* renamed from: a */
        public boolean m29958a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            if (mediaPeriodId == null) {
                return i == this.f14403b;
            }
            MediaSource.MediaPeriodId mediaPeriodId2 = this.f14405d;
            return mediaPeriodId2 == null ? !mediaPeriodId.m28177a() && mediaPeriodId.f16643d == this.f14404c : mediaPeriodId.f16643d == mediaPeriodId2.f16643d && mediaPeriodId.f16641b == mediaPeriodId2.f16641b && mediaPeriodId.f16642c == mediaPeriodId2.f16642c;
        }

        /* renamed from: a */
        public boolean m29955a(AnalyticsListener.EventTime eventTime) {
            long j = this.f14404c;
            if (j == -1) {
                return false;
            }
            MediaSource.MediaPeriodId mediaPeriodId = eventTime.f14384d;
            if (mediaPeriodId == null) {
                return this.f14403b != eventTime.f14383c;
            }
            if (mediaPeriodId.f16643d > j) {
                return true;
            }
            if (this.f14405d == null) {
                return false;
            }
            int a = eventTime.f14382b.mo27794a(mediaPeriodId.f16640a);
            int a2 = eventTime.f14382b.mo27794a(this.f14405d.f16640a);
            MediaSource.MediaPeriodId mediaPeriodId2 = eventTime.f14384d;
            if (mediaPeriodId2.f16643d < this.f14405d.f16643d || a < a2) {
                return false;
            }
            if (a > a2) {
                return true;
            }
            if (mediaPeriodId2.m28177a()) {
                MediaSource.MediaPeriodId mediaPeriodId3 = eventTime.f14384d;
                int i = mediaPeriodId3.f16641b;
                int i2 = mediaPeriodId3.f16642c;
                MediaSource.MediaPeriodId mediaPeriodId4 = this.f14405d;
                int i3 = mediaPeriodId4.f16641b;
                return i > i3 || (i == i3 && i2 > mediaPeriodId4.f16642c);
            }
            int i4 = eventTime.f14384d.f16644e;
            return i4 == -1 || i4 > this.f14405d.f16641b;
        }

        /* renamed from: a */
        public final int m29956a(Timeline timeline, Timeline timeline2, int i) {
            if (i < timeline.mo27793b()) {
                timeline.m30086a(i, DefaultPlaybackSessionManager.this.f14395c);
                for (int i2 = DefaultPlaybackSessionManager.this.f14395c.f14356s; i2 <= DefaultPlaybackSessionManager.this.f14395c.f14357t; i2++) {
                    int a = timeline2.mo27794a(timeline.mo27797a(i2));
                    if (a != -1) {
                        return timeline2.m30088a(a, DefaultPlaybackSessionManager.this.f14396d).f14329d;
                    }
                }
                return -1;
            } else if (i < timeline2.mo27793b()) {
                return i;
            } else {
                return -1;
            }
        }
    }

    public DefaultPlaybackSessionManager() {
        this(f14393a);
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager
    /* renamed from: c */
    public synchronized void mo29940c(AnalyticsListener.EventTime eventTime) {
        Assertions.m25717a(this.f14399g);
        Timeline timeline = this.f14400h;
        this.f14400h = eventTime.f14382b;
        Iterator<SessionDescriptor> it = this.f14397e.values().iterator();
        while (it.hasNext()) {
            SessionDescriptor next = it.next();
            if (!next.m29957a(timeline, this.f14400h)) {
                it.remove();
                if (next.f14406e) {
                    if (next.f14402a.equals(this.f14401i)) {
                        this.f14401i = null;
                    }
                    this.f14399g.mo29937a(eventTime, next.f14402a, false);
                }
            }
        }
        m29959d(eventTime);
    }

    /* renamed from: d */
    public final void m29959d(AnalyticsListener.EventTime eventTime) {
        if (eventTime.f14382b.m30081c()) {
            this.f14401i = null;
            return;
        }
        SessionDescriptor sessionDescriptor = this.f14397e.get(this.f14401i);
        SessionDescriptor a = m29963a(eventTime.f14383c, eventTime.f14384d);
        this.f14401i = a.f14402a;
        mo29941b(eventTime);
        MediaSource.MediaPeriodId mediaPeriodId = eventTime.f14384d;
        if (mediaPeriodId != null && mediaPeriodId.m28177a()) {
            if (sessionDescriptor == null || sessionDescriptor.f14404c != eventTime.f14384d.f16643d || sessionDescriptor.f14405d == null || sessionDescriptor.f14405d.f16641b != eventTime.f14384d.f16641b || sessionDescriptor.f14405d.f16642c != eventTime.f14384d.f16642c) {
                MediaSource.MediaPeriodId mediaPeriodId2 = eventTime.f14384d;
                this.f14399g.mo29938a(eventTime, m29963a(eventTime.f14383c, new MediaSource.MediaPeriodId(mediaPeriodId2.f16640a, mediaPeriodId2.f16643d)).f14402a, a.f14402a);
            }
        }
    }

    public DefaultPlaybackSessionManager(Supplier<String> supplier) {
        this.f14398f = supplier;
        this.f14395c = new Timeline.Window();
        this.f14396d = new Timeline.Period();
        this.f14397e = new HashMap<>();
        this.f14400h = Timeline.f14324a;
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager
    /* renamed from: a */
    public synchronized boolean mo29942a(AnalyticsListener.EventTime eventTime, String str) {
        SessionDescriptor sessionDescriptor = this.f14397e.get(str);
        if (sessionDescriptor == null) {
            return false;
        }
        sessionDescriptor.m29952b(eventTime.f14383c, eventTime.f14384d);
        return sessionDescriptor.m29958a(eventTime.f14383c, eventTime.f14384d);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00e7 A[Catch: all -> 0x011e, TryCatch #0 {, blocks: (B:4:0x0005, B:8:0x0014, B:11:0x0025, B:13:0x0030, B:16:0x003a, B:22:0x004b, B:24:0x0057, B:25:0x005d, B:27:0x0061, B:29:0x0069, B:31:0x0086, B:33:0x00e1, B:35:0x00e7, B:37:0x00fd, B:39:0x0109, B:41:0x010f), top: B:46:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f9  */
    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void mo29941b(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r25) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.mo29941b(com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime):void");
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager
    /* renamed from: a */
    public synchronized void mo29943a(AnalyticsListener.EventTime eventTime, int i) {
        Assertions.m25717a(this.f14399g);
        boolean z = i == 0;
        Iterator<SessionDescriptor> it = this.f14397e.values().iterator();
        while (it.hasNext()) {
            SessionDescriptor next = it.next();
            if (next.m29955a(eventTime)) {
                it.remove();
                if (next.f14406e) {
                    boolean equals = next.f14402a.equals(this.f14401i);
                    boolean z2 = z && equals && next.f14407f;
                    if (equals) {
                        this.f14401i = null;
                    }
                    this.f14399g.mo29937a(eventTime, next.f14402a, z2);
                }
            }
        }
        m29959d(eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager
    @Nullable
    /* renamed from: a */
    public synchronized String mo29945a() {
        return this.f14401i;
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager
    /* renamed from: a */
    public synchronized void mo29944a(AnalyticsListener.EventTime eventTime) {
        this.f14401i = null;
        Iterator<SessionDescriptor> it = this.f14397e.values().iterator();
        while (it.hasNext()) {
            SessionDescriptor next = it.next();
            it.remove();
            if (next.f14406e && this.f14399g != null) {
                this.f14399g.mo29937a(eventTime, next.f14402a, false);
            }
        }
    }

    /* renamed from: a */
    public final SessionDescriptor m29963a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
        int i2;
        SessionDescriptor sessionDescriptor = null;
        long j = Long.MAX_VALUE;
        for (SessionDescriptor sessionDescriptor2 : this.f14397e.values()) {
            sessionDescriptor2.m29952b(i, mediaPeriodId);
            if (sessionDescriptor2.m29958a(i, mediaPeriodId)) {
                long j2 = sessionDescriptor2.f14404c;
                if (j2 == -1 || j2 < j) {
                    sessionDescriptor = sessionDescriptor2;
                    j = j2;
                } else if (i2 == 0) {
                    Util.m25335a(sessionDescriptor);
                    if (!(sessionDescriptor.f14405d == null || sessionDescriptor2.f14405d == null)) {
                        sessionDescriptor = sessionDescriptor2;
                    }
                }
            }
        }
        if (sessionDescriptor != null) {
            return sessionDescriptor;
        }
        String str = this.f14398f.get();
        SessionDescriptor sessionDescriptor3 = new SessionDescriptor(str, i, mediaPeriodId);
        this.f14397e.put(str, sessionDescriptor3);
        return sessionDescriptor3;
    }

    /* renamed from: b */
    public static String m29961b() {
        byte[] bArr = new byte[12];
        f14394b.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }
}
