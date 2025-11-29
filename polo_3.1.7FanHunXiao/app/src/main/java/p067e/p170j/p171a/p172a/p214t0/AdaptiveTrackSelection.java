package p067e.p170j.p171a.p172a.p214t0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import java.util.List;
import p067e.p170j.p171a.p172a.p196r0.p198i0.MediaChunk;
import p067e.p170j.p171a.p172a.p196r0.p198i0.MediaChunkIterator;
import p067e.p170j.p171a.p172a.p214t0.AbstractC4604f;
import p067e.p170j.p171a.p172a.p217v0.BandwidthMeter;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.Clock;

/* renamed from: e.j.a.a.t0.a */
/* loaded from: classes.dex */
public class AdaptiveTrackSelection extends BaseTrackSelection {

    /* renamed from: g */
    public final BandwidthMeter f16068g;

    /* renamed from: h */
    public final long f16069h;

    /* renamed from: i */
    public final long f16070i;

    /* renamed from: j */
    public final long f16071j;

    /* renamed from: k */
    public final float f16072k;

    /* renamed from: l */
    public final float f16073l;

    /* renamed from: m */
    public final long f16074m;

    /* renamed from: n */
    public final Clock f16075n;

    /* renamed from: o */
    public float f16076o = 1.0f;

    /* renamed from: q */
    public int f16078q = 1;

    /* renamed from: r */
    public long f16079r = -9223372036854775807L;

    /* renamed from: p */
    public int f16077p = m6674a(Long.MIN_VALUE);

    /* compiled from: AdaptiveTrackSelection.java */
    /* renamed from: e.j.a.a.t0.a$a */
    /* loaded from: classes.dex */
    public static final class C4600a implements AbstractC4604f.AbstractC4605a {
        @Nullable

        /* renamed from: a */
        public final BandwidthMeter f16080a;

        /* renamed from: b */
        public final int f16081b;

        /* renamed from: c */
        public final int f16082c;

        /* renamed from: d */
        public final int f16083d;

        /* renamed from: e */
        public final float f16084e;

        /* renamed from: f */
        public final float f16085f;

        /* renamed from: g */
        public final long f16086g;

        /* renamed from: h */
        public final Clock f16087h;

        public C4600a() {
            this(10000, 25000, 25000, 0.75f, 0.75f, 2000L, Clock.f16415a);
        }

        public C4600a(int i, int i2, int i3, float f, float f2, long j, Clock gVar) {
            this(null, i, i2, i3, f, f2, j, gVar);
        }

        @Override // p067e.p170j.p171a.p172a.p214t0.AbstractC4604f.AbstractC4605a
        /* renamed from: a */
        public AdaptiveTrackSelection mo6637a(TrackGroup trackGroup, BandwidthMeter eVar, int... iArr) {
            BandwidthMeter eVar2 = this.f16080a;
            return new AdaptiveTrackSelection(trackGroup, iArr, eVar2 != null ? eVar2 : eVar, this.f16081b, this.f16082c, this.f16083d, this.f16084e, this.f16085f, this.f16086g, this.f16087h);
        }

        @Deprecated
        public C4600a(@Nullable BandwidthMeter eVar, int i, int i2, int i3, float f, float f2, long j, Clock gVar) {
            this.f16080a = eVar;
            this.f16081b = i;
            this.f16082c = i2;
            this.f16083d = i3;
            this.f16084e = f;
            this.f16085f = f2;
            this.f16086g = j;
            this.f16087h = gVar;
        }
    }

    public AdaptiveTrackSelection(TrackGroup trackGroup, int[] iArr, BandwidthMeter eVar, long j, long j2, long j3, float f, float f2, long j4, Clock gVar) {
        super(trackGroup, iArr);
        this.f16068g = eVar;
        this.f16069h = j * 1000;
        this.f16070i = j2 * 1000;
        this.f16071j = j3 * 1000;
        this.f16072k = f;
        this.f16073l = f2;
        this.f16074m = j4;
        this.f16075n = gVar;
    }

    @Override // p067e.p170j.p171a.p172a.p214t0.BaseTrackSelection, p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
    /* renamed from: a */
    public void mo6653a(float f) {
        this.f16076o = f;
    }

    @Override // p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
    /* renamed from: b */
    public int mo6646b() {
        return this.f16077p;
    }

    @Override // p067e.p170j.p171a.p172a.p214t0.BaseTrackSelection, p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
    /* renamed from: d */
    public void mo6642d() {
        this.f16079r = -9223372036854775807L;
    }

    @Override // p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
    /* renamed from: g */
    public int mo6639g() {
        return this.f16078q;
    }

    @Override // p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
    @Nullable
    /* renamed from: h */
    public Object mo6638h() {
        return null;
    }

    @Override // p067e.p170j.p171a.p172a.p214t0.BaseTrackSelection, p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
    /* renamed from: a */
    public void mo6649a(long j, long j2, long j3, List<? extends MediaChunk> list, MediaChunkIterator[] mVarArr) {
        long b = this.f16075n.mo6313b();
        int i = this.f16077p;
        this.f16077p = m6674a(b);
        if (this.f16077p != i) {
            if (!m6672b(i, b)) {
                Format a = mo6652a(i);
                Format a2 = mo6652a(this.f16077p);
                if (a2.f3246d > a.f3246d && j2 < m6673b(j3)) {
                    this.f16077p = i;
                } else if (a2.f3246d < a.f3246d && j2 >= this.f16070i) {
                    this.f16077p = i;
                }
            }
            if (this.f16077p != i) {
                this.f16078q = 3;
            }
        }
    }

    /* renamed from: b */
    public final long m6673b(long j) {
        return (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1)) != 0 && (j > this.f16069h ? 1 : (j == this.f16069h ? 0 : -1)) <= 0 ? ((float) j) * this.f16073l : this.f16069h;
    }

    @Override // p067e.p170j.p171a.p172a.p214t0.BaseTrackSelection, p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
    /* renamed from: a */
    public int mo6648a(long j, List<? extends MediaChunk> list) {
        int i;
        int i2;
        long b = this.f16075n.mo6313b();
        long j2 = this.f16079r;
        if (j2 != -9223372036854775807L && b - j2 < this.f16074m) {
            return list.size();
        }
        this.f16079r = b;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        if (C4643i0.m6243b(((MediaChunk) list.get(size - 1)).f14985f - j, this.f16076o) < this.f16071j) {
            return size;
        }
        Format a = mo6652a(m6674a(b));
        for (int i3 = 0; i3 < size; i3++) {
            MediaChunk lVar = (MediaChunk) list.get(i3);
            Format format = lVar.f14982c;
            if (C4643i0.m6243b(lVar.f14985f - j, this.f16076o) >= this.f16071j && format.f3246d < a.f3246d && (i = format.f3256n) != -1 && i < 720 && (i2 = format.f3255m) != -1 && i2 < 1280 && i < a.f3256n) {
                return i3;
            }
        }
        return size;
    }

    /* renamed from: a */
    public final int m6674a(long j) {
        long b = ((float) this.f16068g.mo6442b()) * this.f16072k;
        int i = 0;
        for (int i2 = 0; i2 < this.f16089b; i2++) {
            if (j == Long.MIN_VALUE || !m6672b(i2, j)) {
                if (Math.round(mo6652a(i2).f3246d * this.f16076o) <= b) {
                    return i2;
                }
                i = i2;
            }
        }
        return i;
    }
}
