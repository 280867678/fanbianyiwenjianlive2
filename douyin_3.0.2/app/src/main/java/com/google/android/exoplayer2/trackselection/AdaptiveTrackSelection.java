package com.google.android.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.p169a.MediaChunk;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.Clock;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.trackselection.a */
/* loaded from: classes.dex */
public class AdaptiveTrackSelection extends BaseTrackSelection {

    /* renamed from: a */
    public static final int f17645a = 10000;

    /* renamed from: b */
    public static final int f17646b = 25000;

    /* renamed from: c */
    public static final int f17647c = 25000;

    /* renamed from: d */
    public static final float f17648d = 0.75f;

    /* renamed from: e */
    public static final float f17649e = 0.75f;

    /* renamed from: f */
    public static final long f17650f = 2000;

    /* renamed from: j */
    private final BandwidthMeter f17651j;

    /* renamed from: k */
    private final long f17652k;

    /* renamed from: l */
    private final long f17653l;

    /* renamed from: m */
    private final long f17654m;

    /* renamed from: n */
    private final float f17655n;

    /* renamed from: o */
    private final float f17656o;

    /* renamed from: p */
    private final long f17657p;

    /* renamed from: q */
    private final Clock f17658q;

    /* renamed from: r */
    private float f17659r;

    /* renamed from: s */
    private int f17660s;

    /* renamed from: t */
    private int f17661t;

    /* renamed from: u */
    private long f17662u;

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    @Nullable
    /* renamed from: c */
    public Object mo20906c() {
        return null;
    }

    /* compiled from: AdaptiveTrackSelection.java */
    /* renamed from: com.google.android.exoplayer2.trackselection.a$a */
    /* loaded from: classes.dex */
    public static final class C2432a implements TrackSelection.AbstractC2438a {

        /* renamed from: a */
        private final BandwidthMeter f17663a;

        /* renamed from: b */
        private final int f17664b;

        /* renamed from: c */
        private final int f17665c;

        /* renamed from: d */
        private final int f17666d;

        /* renamed from: e */
        private final float f17667e;

        /* renamed from: f */
        private final float f17668f;

        /* renamed from: g */
        private final long f17669g;

        /* renamed from: h */
        private final Clock f17670h;

        public C2432a(BandwidthMeter cVar) {
            this(cVar, 10000, 25000, 25000, 0.75f, 0.75f, AdaptiveTrackSelection.f17650f, Clock.f18350a);
        }

        public C2432a(BandwidthMeter cVar, int i, int i2, int i3, float f) {
            this(cVar, i, i2, i3, f, 0.75f, AdaptiveTrackSelection.f17650f, Clock.f18350a);
        }

        public C2432a(BandwidthMeter cVar, int i, int i2, int i3, float f, float f2, long j, Clock cVar2) {
            this.f17663a = cVar;
            this.f17664b = i;
            this.f17665c = i2;
            this.f17666d = i3;
            this.f17667e = f;
            this.f17668f = f2;
            this.f17669g = j;
            this.f17670h = cVar2;
        }

        /* renamed from: a */
        public AdaptiveTrackSelection mo20898b(TrackGroup trackGroup, int... iArr) {
            return new AdaptiveTrackSelection(trackGroup, iArr, this.f17663a, this.f17664b, this.f17665c, this.f17666d, this.f17667e, this.f17668f, this.f17669g, this.f17670h);
        }
    }

    public AdaptiveTrackSelection(TrackGroup trackGroup, int[] iArr, BandwidthMeter cVar) {
        this(trackGroup, iArr, cVar, WorkRequest.f8541e, 25000L, 25000L, 0.75f, 0.75f, f17650f, Clock.f18350a);
    }

    public AdaptiveTrackSelection(TrackGroup trackGroup, int[] iArr, BandwidthMeter cVar, long j, long j2, long j3, float f, float f2, long j4, Clock cVar2) {
        super(trackGroup, iArr);
        this.f17651j = cVar;
        this.f17652k = j * 1000;
        this.f17653l = j2 * 1000;
        this.f17654m = j3 * 1000;
        this.f17655n = f;
        this.f17656o = f2;
        this.f17657p = j4;
        this.f17658q = cVar2;
        this.f17659r = 1.0f;
        this.f17661t = 1;
        this.f17662u = C2061C.f13111b;
        this.f17660s = m20939a(Long.MIN_VALUE);
    }

    @Override // com.google.android.exoplayer2.trackselection.BaseTrackSelection, com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: d */
    public void mo20904d() {
        this.f17662u = C2061C.f13111b;
    }

    @Override // com.google.android.exoplayer2.trackselection.BaseTrackSelection, com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: a */
    public void mo20914a(float f) {
        this.f17659r = f;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: a */
    public void mo20911a(long j, long j2, long j3) {
        long a = this.f17658q.mo20137a();
        int i = this.f17660s;
        this.f17660s = m20939a(a);
        if (this.f17660s != i) {
            if (!m20936b(i, a)) {
                Format a2 = mo20913a(i);
                Format a3 = mo20913a(this.f17660s);
                if (a3.f13183d > a2.f13183d && j2 < m20938b(j3)) {
                    this.f17660s = i;
                } else if (a3.f13183d < a2.f13183d && j2 >= this.f17653l) {
                    this.f17660s = i;
                }
            }
            if (this.f17660s != i) {
                this.f17661t = 3;
            }
        }
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: a */
    public int mo20915a() {
        return this.f17660s;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: b */
    public int mo20908b() {
        return this.f17661t;
    }

    @Override // com.google.android.exoplayer2.trackselection.BaseTrackSelection, com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: a */
    public int mo20910a(long j, List<? extends MediaChunk> list) {
        long a = this.f17658q.mo20137a();
        long j2 = this.f17662u;
        if (j2 != C2061C.f13111b && a - j2 < this.f17657p) {
            return list.size();
        }
        this.f17662u = a;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        if (C2493ab.m20348b(((MediaChunk) list.get(size - 1)).f15772g - j, this.f17659r) < this.f17654m) {
            return size;
        }
        Format a2 = mo20913a(m20939a(a));
        for (int i = 0; i < size; i++) {
            MediaChunk lVar = (MediaChunk) list.get(i);
            Format format = lVar.f15769d;
            if (C2493ab.m20348b(lVar.f15772g - j, this.f17659r) >= this.f17654m && format.f13183d < a2.f13183d && format.f13193n != -1 && format.f13193n < 720 && format.f13192m != -1 && format.f13192m < 1280 && format.f13193n < a2.f13193n) {
                return i;
            }
        }
        return size;
    }

    /* renamed from: a */
    private int m20939a(long j) {
        long a = ((float) this.f17651j.mo20466a()) * this.f17655n;
        int i = 0;
        for (int i2 = 0; i2 < this.f17675h; i2++) {
            if (j == Long.MIN_VALUE || !m20936b(i2, j)) {
                if (Math.round(mo20913a(i2).f13183d * this.f17659r) <= a) {
                    return i2;
                }
                i = i2;
            }
        }
        return i;
    }

    /* renamed from: b */
    private long m20938b(long j) {
        return (j > C2061C.f13111b ? 1 : (j == C2061C.f13111b ? 0 : -1)) != 0 && (j > this.f17652k ? 1 : (j == this.f17652k ? 0 : -1)) <= 0 ? ((float) j) * this.f17656o : this.f17652k;
    }
}
