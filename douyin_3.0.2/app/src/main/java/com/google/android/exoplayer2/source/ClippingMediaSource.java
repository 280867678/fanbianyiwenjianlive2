package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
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
    private final MediaSource f15726a;

    /* renamed from: b */
    private final long f15727b;

    /* renamed from: c */
    private final long f15728c;

    /* renamed from: d */
    private final boolean f15729d;

    /* renamed from: e */
    private final boolean f15730e;

    /* renamed from: f */
    private final boolean f15731f;

    /* renamed from: g */
    private final ArrayList<ClippingMediaPeriod> f15732g;

    /* renamed from: h */
    private final Timeline.C2080b f15733h;
    @Nullable

    /* renamed from: i */
    private Object f15734i;

    /* renamed from: j */
    private C2269a f15735j;

    /* renamed from: k */
    private IllegalClippingException f15736k;

    /* renamed from: l */
    private long f15737l;

    /* renamed from: m */
    private long f15738m;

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
        private static String m22218a(int i) {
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
            super("Illegal clipping: " + m22218a(i));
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
        Assertions.m20402a(j >= 0);
        this.f15726a = (MediaSource) Assertions.m20406a(sVar);
        this.f15727b = j;
        this.f15728c = j2;
        this.f15729d = z;
        this.f15730e = z2;
        this.f15731f = z3;
        this.f15732g = new ArrayList<>();
        this.f15733h = new Timeline.C2080b();
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo21505a(ExoPlayer hVar, boolean z) {
        super.mo21505a(hVar, z);
        m21849a((ClippingMediaSource) null, this.f15726a);
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo21498b() throws IOException {
        IllegalClippingException illegalClippingException = this.f15736k;
        if (illegalClippingException == null) {
            super.mo21498b();
            return;
        }
        throw illegalClippingException;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo21503a(MediaSource.C2367a aVar, Allocator bVar) {
        ClippingMediaPeriod dVar = new ClippingMediaPeriod(this.f15726a.mo21503a(aVar, bVar), this.f15729d, this.f15737l, this.f15738m);
        this.f15732g.add(dVar);
        return dVar;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo21504a(MediaPeriod rVar) {
        Assertions.m20400b(this.f15732g.remove(rVar));
        this.f15726a.mo21504a(((ClippingMediaPeriod) rVar).f15945a);
        if (this.f15732g.isEmpty() && !this.f15730e) {
            m22221a(this.f15735j.f16655b);
        }
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo21506a() {
        super.mo21506a();
        this.f15736k = null;
        this.f15735j = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo21564a(Void r1, MediaSource sVar, Timeline acVar, @Nullable Object obj) {
        if (this.f15736k == null) {
            this.f15734i = obj;
            m22221a(acVar);
        }
    }

    /* renamed from: a */
    private void m22221a(Timeline acVar) {
        long j;
        acVar.m23662a(0, this.f15733h);
        long f = this.f15733h.m23634f();
        long j2 = Long.MIN_VALUE;
        if (this.f15735j == null || this.f15732g.isEmpty() || this.f15730e) {
            long j3 = this.f15727b;
            long j4 = this.f15728c;
            if (this.f15731f) {
                long b = this.f15733h.m23638b();
                j3 += b;
                j4 += b;
            }
            this.f15737l = f + j3;
            if (this.f15728c != Long.MIN_VALUE) {
                j2 = f + j4;
            }
            this.f15738m = j2;
            int size = this.f15732g.size();
            for (int i = 0; i < size; i++) {
                this.f15732g.get(i).m22089a(this.f15737l, this.f15738m);
            }
            j = j3;
            j2 = j4;
        } else {
            j = this.f15737l - f;
            if (this.f15728c != Long.MIN_VALUE) {
                j2 = this.f15738m - f;
            }
        }
        try {
            this.f15735j = new C2269a(acVar, j, j2);
            m22092a(this.f15735j, this.f15734i);
        } catch (IllegalClippingException e) {
            this.f15736k = e;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public long mo21850a(Void r7, long j) {
        if (j == C2061C.f13111b) {
            return C2061C.f13111b;
        }
        long a = C2061C.m23806a(this.f15727b);
        long max = Math.max(0L, j - a);
        long j2 = this.f15728c;
        return j2 != Long.MIN_VALUE ? Math.min(C2061C.m23806a(j2) - a, max) : max;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.ClippingMediaSource$a */
    /* loaded from: classes.dex */
    public static final class C2269a extends ForwardingTimeline {

        /* renamed from: c */
        private final long f15739c;

        /* renamed from: d */
        private final long f15740d;

        /* renamed from: e */
        private final long f15741e;

        /* renamed from: f */
        private final boolean f15742f;

        public C2269a(Timeline acVar, long j, long j2) throws IllegalClippingException {
            super(acVar);
            boolean z = true;
            if (acVar.mo21556c() == 1) {
                Timeline.C2080b a = acVar.m23661a(0, new Timeline.C2080b(), false);
                long max = Math.max(0L, j);
                long max2 = j2 == Long.MIN_VALUE ? a.f13301i : Math.max(0L, j2);
                if (a.f13301i != C2061C.f13111b) {
                    max2 = max2 > a.f13301i ? a.f13301i : max2;
                    if (max != 0 && !a.f13296d) {
                        throw new IllegalClippingException(1);
                    } else if (max > max2) {
                        throw new IllegalClippingException(2);
                    }
                }
                this.f15739c = max;
                this.f15740d = max2;
                int i = (max2 > C2061C.f13111b ? 1 : (max2 == C2061C.f13111b ? 0 : -1));
                this.f15741e = i == 0 ? -9223372036854775807L : max2 - max;
                if (!a.f13297e || (i != 0 && (a.f13301i == C2061C.f13111b || max2 != a.f13301i))) {
                    z = false;
                }
                this.f15742f = z;
                return;
            }
            throw new IllegalClippingException(0);
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Timeline.C2080b mo21568a(int i, Timeline.C2080b bVar, boolean z, long j) {
            this.f16655b.mo21568a(0, bVar, z, 0L);
            bVar.f13302j += this.f15739c;
            bVar.f13301i = this.f15741e;
            bVar.f13297e = this.f15742f;
            if (bVar.f13300h != C2061C.f13111b) {
                bVar.f13300h = Math.max(bVar.f13300h, this.f15739c);
                bVar.f13300h = this.f15740d == C2061C.f13111b ? bVar.f13300h : Math.min(bVar.f13300h, this.f15740d);
                bVar.f13300h -= this.f15739c;
            }
            long a = C2061C.m23806a(this.f15739c);
            if (bVar.f13294b != C2061C.f13111b) {
                bVar.f13294b += a;
            }
            if (bVar.f13295c != C2061C.f13111b) {
                bVar.f13295c += a;
            }
            return bVar;
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Timeline.C2079a mo21569a(int i, Timeline.C2079a aVar, boolean z) {
            this.f16655b.mo21569a(0, aVar, z);
            long d = aVar.m23644d() - this.f15739c;
            long j = this.f15741e;
            return aVar.m23653a(aVar.f13287a, aVar.f13288b, 0, j == C2061C.f13111b ? -9223372036854775807L : j - d, d);
        }
    }
}
