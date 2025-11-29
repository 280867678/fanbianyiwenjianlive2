package com.google.android.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.p189a.MediaChunk;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.Clock;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.trackselection.a */
/* loaded from: classes.dex */
public class AdaptiveTrackSelection extends BaseTrackSelection {

    /* renamed from: a */
    public static final int f19671a = 10000;

    /* renamed from: b */
    public static final int f19672b = 25000;

    /* renamed from: c */
    public static final int f19673c = 25000;

    /* renamed from: d */
    public static final float f19674d = 0.75f;

    /* renamed from: e */
    public static final float f19675e = 0.75f;

    /* renamed from: f */
    public static final long f19676f = 2000;

    /* renamed from: j */
    private final BandwidthMeter f19677j;

    /* renamed from: k */
    private final long f19678k;

    /* renamed from: l */
    private final long f19679l;

    /* renamed from: m */
    private final long f19680m;

    /* renamed from: n */
    private final float f19681n;

    /* renamed from: o */
    private final float f19682o;

    /* renamed from: p */
    private final long f19683p;

    /* renamed from: q */
    private final Clock f19684q;

    /* renamed from: r */
    private float f19685r;

    /* renamed from: s */
    private int f19686s;

    /* renamed from: t */
    private int f19687t;

    /* renamed from: u */
    private long f19688u;

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    @Nullable
    /* renamed from: c */
    public Object mo23491c() {
        return null;
    }

    /* compiled from: AdaptiveTrackSelection.java */
    /* renamed from: com.google.android.exoplayer2.trackselection.a$a */
    /* loaded from: classes.dex */
    public static final class C2794a implements TrackSelection.AbstractC2800a {

        /* renamed from: a */
        private final BandwidthMeter f19689a;

        /* renamed from: b */
        private final int f19690b;

        /* renamed from: c */
        private final int f19691c;

        /* renamed from: d */
        private final int f19692d;

        /* renamed from: e */
        private final float f19693e;

        /* renamed from: f */
        private final float f19694f;

        /* renamed from: g */
        private final long f19695g;

        /* renamed from: h */
        private final Clock f19696h;

        public C2794a(BandwidthMeter cVar) {
            this(cVar, 10000, 25000, 25000, 0.75f, 0.75f, AdaptiveTrackSelection.f19676f, Clock.f20376a);
        }

        public C2794a(BandwidthMeter cVar, int i, int i2, int i3, float f) {
            this(cVar, i, i2, i3, f, 0.75f, AdaptiveTrackSelection.f19676f, Clock.f20376a);
        }

        public C2794a(BandwidthMeter cVar, int i, int i2, int i3, float f, float f2, long j, Clock cVar2) {
            this.f19689a = cVar;
            this.f19690b = i;
            this.f19691c = i2;
            this.f19692d = i3;
            this.f19693e = f;
            this.f19694f = f2;
            this.f19695g = j;
            this.f19696h = cVar2;
        }

        /* renamed from: a */
        public AdaptiveTrackSelection mo23483b(TrackGroup trackGroup, int... iArr) {
            return new AdaptiveTrackSelection(trackGroup, iArr, this.f19689a, this.f19690b, this.f19691c, this.f19692d, this.f19693e, this.f19694f, this.f19695g, this.f19696h);
        }
    }

    public AdaptiveTrackSelection(TrackGroup trackGroup, int[] iArr, BandwidthMeter cVar) {
        this(trackGroup, iArr, cVar, WorkRequest.f10064e, 25000L, 25000L, 0.75f, 0.75f, f19676f, Clock.f20376a);
    }

    public AdaptiveTrackSelection(TrackGroup trackGroup, int[] iArr, BandwidthMeter cVar, long j, long j2, long j3, float f, float f2, long j4, Clock cVar2) {
        super(trackGroup, iArr);
        this.f19677j = cVar;
        this.f19678k = j * 1000;
        this.f19679l = j2 * 1000;
        this.f19680m = j3 * 1000;
        this.f19681n = f;
        this.f19682o = f2;
        this.f19683p = j4;
        this.f19684q = cVar2;
        this.f19685r = 1.0f;
        this.f19687t = 1;
        this.f19688u = C2423C.f15137b;
        this.f19686s = m23524a(Long.MIN_VALUE);
    }

    @Override // com.google.android.exoplayer2.trackselection.BaseTrackSelection, com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: d */
    public void mo23489d() {
        this.f19688u = C2423C.f15137b;
    }

    @Override // com.google.android.exoplayer2.trackselection.BaseTrackSelection, com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: a */
    public void mo23499a(float f) {
        this.f19685r = f;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: a */
    public void mo23496a(long j, long j2, long j3) {
        long a = this.f19684q.mo22722a();
        int i = this.f19686s;
        this.f19686s = m23524a(a);
        if (this.f19686s != i) {
            if (!m23521b(i, a)) {
                Format a2 = mo23498a(i);
                Format a3 = mo23498a(this.f19686s);
                if (a3.f15209d > a2.f15209d && j2 < m23523b(j3)) {
                    this.f19686s = i;
                } else if (a3.f15209d < a2.f15209d && j2 >= this.f19679l) {
                    this.f19686s = i;
                }
            }
            if (this.f19686s != i) {
                this.f19687t = 3;
            }
        }
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: a */
    public int mo23500a() {
        return this.f19686s;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: b */
    public int mo23493b() {
        return this.f19687t;
    }

    @Override // com.google.android.exoplayer2.trackselection.BaseTrackSelection, com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: a */
    public int mo23495a(long j, List<? extends MediaChunk> list) {
        long a = this.f19684q.mo22722a();
        long j2 = this.f19688u;
        if (j2 != C2423C.f15137b && a - j2 < this.f19683p) {
            return list.size();
        }
        this.f19688u = a;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        if (C2855ab.m22933b(((MediaChunk) list.get(size - 1)).f17798g - j, this.f19685r) < this.f19680m) {
            return size;
        }
        Format a2 = mo23498a(m23524a(a));
        for (int i = 0; i < size; i++) {
            MediaChunk lVar = (MediaChunk) list.get(i);
            Format format = lVar.f17795d;
            if (C2855ab.m22933b(lVar.f17798g - j, this.f19685r) >= this.f19680m && format.f15209d < a2.f15209d && format.f15219n != -1 && format.f15219n < 720 && format.f15218m != -1 && format.f15218m < 1280 && format.f15219n < a2.f15219n) {
                return i;
            }
        }
        return size;
    }

    /* renamed from: a */
    private int m23524a(long j) {
        long a = ((float) this.f19677j.mo23051a()) * this.f19681n;
        int i = 0;
        for (int i2 = 0; i2 < this.f19701h; i2++) {
            if (j == Long.MIN_VALUE || !m23521b(i2, j)) {
                if (Math.round(mo23498a(i2).f15209d * this.f19685r) <= a) {
                    return i2;
                }
                i = i2;
            }
        }
        return i;
    }

    /* renamed from: b */
    private long m23523b(long j) {
        return (j > C2423C.f15137b ? 1 : (j == C2423C.f15137b ? 0 : -1)) != 0 && (j > this.f19678k ? 1 : (j == this.f19678k ? 0 : -1)) <= 0 ? ((float) j) * this.f19682o : this.f19678k;
    }
}
