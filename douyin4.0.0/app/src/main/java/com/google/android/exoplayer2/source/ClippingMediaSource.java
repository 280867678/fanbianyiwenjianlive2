package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ClippingMediaSource extends CompositeMediaSource<Void> {

    /* renamed from: a */
    private final MediaSource f17752a;

    /* renamed from: b */
    private final long f17753b;

    /* renamed from: c */
    private final long f17754c;

    /* renamed from: d */
    private final boolean f17755d;

    /* renamed from: e */
    private final boolean f17756e;

    /* renamed from: f */
    private final boolean f17757f;

    /* renamed from: g */
    private final ArrayList<ClippingMediaPeriod> f17758g;

    /* renamed from: h */
    private final Timeline.C2442b f17759h;
    @Nullable

    /* renamed from: i */
    private Object f17760i;

    /* renamed from: j */
    private C2631a f17761j;

    /* renamed from: k */
    private IllegalClippingException f17762k;

    /* renamed from: l */
    private long f17763l;

    /* renamed from: m */
    private long f17764m;

    /* loaded from: classes.dex */
    public static final class IllegalClippingException extends IOException {
        public static final int REASON_INVALID_PERIOD_COUNT = 0;
        public static final int REASON_NOT_SEEKABLE_TO_START = 1;
        public static final int REASON_START_EXCEEDS_END = 2;
        public final int reason;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface Reason {
        }

        /* renamed from: a */
        private static String m24803a(int i) {
            switch (i) {
                case 0:
                    return "invalid period count";
                case 1:
                    return "not seekable to start";
                case 2:
                    return "start exceeds end";
                default:
                    return "unknown";
            }
        }

        public IllegalClippingException(int i) {
            super("Illegal clipping: " + m24803a(i));
            this.reason = i;
        }
    }

    public ClippingMediaSource(MediaSource sVar, long j, long j2) {
        this(sVar, j, j2, true, false, false);
    }

    @Deprecated
    public ClippingMediaSource(MediaSource sVar, long j, long j2, boolean z) {
        this(sVar, j, j2, z, false, false);
    }

    public ClippingMediaSource(MediaSource sVar, long j) {
        this(sVar, 0L, j, true, false, true);
    }

    public ClippingMediaSource(MediaSource sVar, long j, long j2, boolean z, boolean z2, boolean z3) {
        Assertions.m22987a(j >= 0);
        this.f17752a = (MediaSource) Assertions.m22991a(sVar);
        this.f17753b = j;
        this.f17754c = j2;
        this.f17755d = z;
        this.f17756e = z2;
        this.f17757f = z3;
        this.f17758g = new ArrayList<>();
        this.f17759h = new Timeline.C2442b();
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo24090a(ExoPlayer hVar, boolean z) {
        super.mo24090a(hVar, z);
        m24434a((ClippingMediaSource) null, this.f17752a);
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo24083b() throws IOException {
        IllegalClippingException illegalClippingException = this.f17762k;
        if (illegalClippingException == null) {
            super.mo24083b();
            return;
        }
        throw illegalClippingException;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo24088a(MediaSource.C2729a aVar, Allocator bVar) {
        ClippingMediaPeriod dVar = new ClippingMediaPeriod(this.f17752a.mo24088a(aVar, bVar), this.f17755d, this.f17763l, this.f17764m);
        this.f17758g.add(dVar);
        return dVar;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo24089a(MediaPeriod rVar) {
        Assertions.m22985b(this.f17758g.remove(rVar));
        this.f17752a.mo24089a(((ClippingMediaPeriod) rVar).f17971a);
        if (this.f17758g.isEmpty() && !this.f17756e) {
            m24806a(this.f17761j.f18681b);
        }
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo24091a() {
        super.mo24091a();
        this.f17762k = null;
        this.f17761j = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo24149a(Void r1, MediaSource sVar, Timeline acVar, @Nullable Object obj) {
        if (this.f17762k == null) {
            this.f17760i = obj;
            m24806a(acVar);
        }
    }

    /* renamed from: a */
    private void m24806a(Timeline acVar) {
        long j;
        acVar.m26247a(0, this.f17759h);
        long f = this.f17759h.m26219f();
        long j2 = Long.MIN_VALUE;
        if (this.f17761j == null || this.f17758g.isEmpty() || this.f17756e) {
            long j3 = this.f17753b;
            long j4 = this.f17754c;
            if (this.f17757f) {
                long b = this.f17759h.m26223b();
                j3 += b;
                j4 += b;
            }
            this.f17763l = f + j3;
            if (this.f17754c != Long.MIN_VALUE) {
                j2 = f + j4;
            }
            this.f17764m = j2;
            int size = this.f17758g.size();
            for (int i = 0; i < size; i++) {
                this.f17758g.get(i).m24674a(this.f17763l, this.f17764m);
            }
            j = j3;
            j2 = j4;
        } else {
            j = this.f17763l - f;
            if (this.f17754c != Long.MIN_VALUE) {
                j2 = this.f17764m - f;
            }
        }
        try {
            this.f17761j = new C2631a(acVar, j, j2);
            m24677a(this.f17761j, this.f17760i);
        } catch (IllegalClippingException e) {
            this.f17762k = e;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public long mo24435a(Void r7, long j) {
        if (j == C2423C.f15137b) {
            return C2423C.f15137b;
        }
        long a = C2423C.m26391a(this.f17753b);
        long max = Math.max(0L, j - a);
        long j2 = this.f17754c;
        return j2 != Long.MIN_VALUE ? Math.min(C2423C.m26391a(j2) - a, max) : max;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.ClippingMediaSource$a */
    /* loaded from: classes.dex */
    public static final class C2631a extends ForwardingTimeline {

        /* renamed from: c */
        private final long f17765c;

        /* renamed from: d */
        private final long f17766d;

        /* renamed from: e */
        private final long f17767e;

        /* renamed from: f */
        private final boolean f17768f;

        public C2631a(Timeline acVar, long j, long j2) throws IllegalClippingException {
            super(acVar);
            boolean z = true;
            if (acVar.mo24141c() == 1) {
                Timeline.C2442b a = acVar.m26246a(0, new Timeline.C2442b(), false);
                long max = Math.max(0L, j);
                long max2 = j2 == Long.MIN_VALUE ? a.f15327i : Math.max(0L, j2);
                if (a.f15327i != C2423C.f15137b) {
                    max2 = max2 > a.f15327i ? a.f15327i : max2;
                    if (max != 0 && !a.f15322d) {
                        throw new IllegalClippingException(1);
                    } else if (max > max2) {
                        throw new IllegalClippingException(2);
                    }
                }
                this.f17765c = max;
                this.f17766d = max2;
                int i = (max2 > C2423C.f15137b ? 1 : (max2 == C2423C.f15137b ? 0 : -1));
                this.f17767e = i == 0 ? -9223372036854775807L : max2 - max;
                if (!a.f15323e || (i != 0 && (a.f15327i == C2423C.f15137b || max2 != a.f15327i))) {
                    z = false;
                }
                this.f17768f = z;
                return;
            }
            throw new IllegalClippingException(0);
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Timeline.C2442b mo24153a(int i, Timeline.C2442b bVar, boolean z, long j) {
            this.f18681b.mo24153a(0, bVar, z, 0L);
            bVar.f15328j += this.f17765c;
            bVar.f15327i = this.f17767e;
            bVar.f15323e = this.f17768f;
            if (bVar.f15326h != C2423C.f15137b) {
                bVar.f15326h = Math.max(bVar.f15326h, this.f17765c);
                bVar.f15326h = this.f17766d == C2423C.f15137b ? bVar.f15326h : Math.min(bVar.f15326h, this.f17766d);
                bVar.f15326h -= this.f17765c;
            }
            long a = C2423C.m26391a(this.f17765c);
            if (bVar.f15320b != C2423C.f15137b) {
                bVar.f15320b += a;
            }
            if (bVar.f15321c != C2423C.f15137b) {
                bVar.f15321c += a;
            }
            return bVar;
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Timeline.C2441a mo24154a(int i, Timeline.C2441a aVar, boolean z) {
            this.f18681b.mo24154a(0, aVar, z);
            long d = aVar.m26229d() - this.f17765c;
            long j = this.f17767e;
            return aVar.m26238a(aVar.f15313a, aVar.f15314b, 0, j == C2423C.f15137b ? -9223372036854775807L : j - d, d);
        }
    }
}
