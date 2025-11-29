package tencent.p650u6;

import android.util.Log;
import java.util.List;
import tencent.p057b6.MediaChunk;
import tencent.p092c9.ImmutableList;
import tencent.p650u6.ExoTrackSelection;
import tencent.p679v4.Format;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p712w6.BandwidthMeter;
import tencent.p774y6.AbstractC6953h;
import tencent.p774y6.C6958m0;
import tencent.p804z5.TrackGroup;

/* renamed from: tencent.u6.d */
/* loaded from: classes.dex */
public class AdaptiveTrackSelection extends BaseTrackSelection {

    /* renamed from: g */
    public final BandwidthMeter f21056g;

    /* renamed from: h */
    public final long f21057h;

    /* renamed from: i */
    public final long f21058i;

    /* renamed from: j */
    public final long f21059j;

    /* renamed from: k */
    public final float f21060k;

    /* renamed from: l */
    public final float f21061l;

    /* renamed from: m */
    public final ImmutableList<C5564a> f21062m;

    /* renamed from: n */
    public final AbstractC6953h f21063n;

    /* renamed from: o */
    public float f21064o;

    /* renamed from: p */
    public int f21065p;

    /* renamed from: q */
    public int f21066q;

    /* renamed from: r */
    public long f21067r;

    /* renamed from: s */
    public MediaChunk f21068s;

    /* compiled from: AdaptiveTrackSelection.java */
    /* renamed from: tencent.u6.d$a */
    /* loaded from: classes.dex */
    public static final class C5564a {

        /* renamed from: a */
        public final long f21069a;

        /* renamed from: b */
        public final long f21070b;

        public C5564a(long j, long j2) {
            this.f21069a = j;
            this.f21070b = j2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C5564a)) {
                return false;
            }
            C5564a aVar = (C5564a) obj;
            return this.f21069a == aVar.f21069a && this.f21070b == aVar.f21070b;
        }

        public int hashCode() {
            return (((int) this.f21069a) * 31) + ((int) this.f21070b);
        }
    }

    /* compiled from: AdaptiveTrackSelection.java */
    /* renamed from: tencent.u6.d$b */
    /* loaded from: classes.dex */
    public static class C5565b implements ExoTrackSelection.AbstractC5577b {

        /* renamed from: a */
        public final AbstractC6953h f21071a = AbstractC6953h.f26316a;
    }

    public AdaptiveTrackSelection(TrackGroup q0Var, int[] iArr, int i, BandwidthMeter eVar, long j, long j2, long j3, float f, float f2, List<C5564a> list, AbstractC6953h hVar) {
        super(q0Var, iArr, i);
        if (j3 < j) {
            Log.w("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j3 = j;
        }
        this.f21056g = eVar;
        this.f21057h = j * 1000;
        this.f21058i = j2 * 1000;
        this.f21059j = j3 * 1000;
        this.f21060k = f;
        this.f21061l = f2;
        this.f21062m = ImmutableList.m9427r(list);
        this.f21063n = hVar;
        this.f21064o = 1.0f;
        this.f21066q = 0;
        this.f21067r = -9223372036854775807L;
    }

    /* renamed from: v */
    public static void m3126v(List<ImmutableList.C1320a<C5564a>> list, long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        for (int i = 0; i < list.size(); i++) {
            ImmutableList.C1320a<C5564a> aVar = list.get(i);
            if (aVar != null) {
                aVar.m9421b(new C5564a(j, jArr[i]));
            }
        }
    }

    @Override // tencent.p650u6.BaseTrackSelection, tencent.p650u6.ExoTrackSelection
    /* renamed from: e */
    public void mo3102e() {
        this.f21068s = null;
    }

    @Override // tencent.p650u6.BaseTrackSelection, tencent.p650u6.ExoTrackSelection
    /* renamed from: f */
    public void mo3101f() {
        this.f21067r = -9223372036854775807L;
        this.f21068s = null;
    }

    @Override // tencent.p650u6.BaseTrackSelection, tencent.p650u6.ExoTrackSelection
    /* renamed from: h */
    public int mo3100h(long j, List<? extends MediaChunk> list) {
        int i;
        int i2;
        long d = this.f21063n.mo675d();
        long j2 = this.f21067r;
        if (!(j2 == -9223372036854775807L || d - j2 >= 1000 || (!list.isEmpty() && !((MediaChunk) AnimatorSetCompat.m2361T(list)).equals(this.f21068s)))) {
            return list.size();
        }
        this.f21067r = d;
        this.f21068s = list.isEmpty() ? null : (MediaChunk) AnimatorSetCompat.m2361T(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long y = C6958m0.m604y(list.get(size - 1).f5890g - j, this.f21064o);
        long j3 = this.f21059j;
        if (y < j3) {
            return size;
        }
        Format y0Var = this.f21075d[m3125w(d, m3124x(list))];
        for (int i3 = 0; i3 < size; i3++) {
            MediaChunk nVar = list.get(i3);
            Format y0Var2 = nVar.f5887d;
            if (C6958m0.m604y(nVar.f5890g - j, this.f21064o) >= j3 && y0Var2.f22201h < y0Var.f22201h && (i = y0Var2.f22211r) != -1 && i < 720 && (i2 = y0Var2.f22210q) != -1 && i2 < 1280 && i < y0Var.f22211r) {
                return i3;
            }
        }
        return size;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a0, code lost:
        if (r10 < r12) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a9, code lost:
        if (r10 >= r7.f21058i) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ab, code lost:
        r14 = r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    @Override // tencent.p650u6.ExoTrackSelection
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo3094j(long r8, long r10, long r12, java.util.List<? extends tencent.p057b6.MediaChunk> r14, tencent.p057b6.MediaChunkIterator[] r15) {
        /*
            r7 = this;
            tencent.y6.h r8 = r7.f21063n
            long r8 = r8.mo675d()
            int r0 = r7.f21065p
            int r1 = r15.length
            r2 = 0
            if (r0 >= r1) goto L21
            r0 = r15[r0]
            boolean r0 = r0.next()
            if (r0 == 0) goto L21
            int r0 = r7.f21065p
            r15 = r15[r0]
            long r0 = r15.mo8138a()
            long r3 = r15.mo8137b()
            goto L35
        L21:
            int r0 = r15.length
            r1 = r2
        L23:
            if (r1 >= r0) goto L3a
            r3 = r15[r1]
            boolean r4 = r3.next()
            if (r4 == 0) goto L37
            long r0 = r3.mo8138a()
            long r3 = r3.mo8137b()
        L35:
            long r0 = r0 - r3
            goto L3e
        L37:
            int r1 = r1 + 1
            goto L23
        L3a:
            long r0 = r7.m3124x(r14)
        L3e:
            int r15 = r7.f21066q
            r3 = 1
            if (r15 != 0) goto L4c
            r7.f21066q = r3
            int r8 = r7.m3125w(r8, r0)
            r7.f21065p = r8
            return
        L4c:
            int r4 = r7.f21065p
            boolean r5 = r14.isEmpty()
            r6 = -1
            if (r5 == 0) goto L57
            r5 = r6
            goto L63
        L57:
            java.lang.Object r5 = tencent.p682v7.AnimatorSetCompat.m2361T(r14)
            tencent.b6.n r5 = (tencent.p057b6.MediaChunk) r5
            tencent.v4.y0 r5 = r5.f5887d
            int r5 = r7.mo3085i(r5)
        L63:
            if (r5 == r6) goto L6e
            java.lang.Object r14 = tencent.p682v7.AnimatorSetCompat.m2361T(r14)
            tencent.b6.n r14 = (tencent.p057b6.MediaChunk) r14
            int r15 = r14.f5888e
            r4 = r5
        L6e:
            int r14 = r7.m3125w(r8, r0)
            boolean r8 = r7.m3123u(r4, r8)
            if (r8 != 0) goto Lac
            tencent.v4.y0[] r8 = r7.f21075d
            r9 = r8[r4]
            r8 = r8[r14]
            int r8 = r8.f22201h
            int r9 = r9.f22201h
            if (r8 <= r9) goto La3
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r0 == 0) goto L94
            long r0 = r7.f21057h
            int r0 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r0 > 0) goto L94
            r2 = r3
        L94:
            if (r2 == 0) goto L9c
            float r12 = (float) r12
            float r13 = r7.f21061l
            float r12 = r12 * r13
            long r12 = (long) r12
            goto L9e
        L9c:
            long r12 = r7.f21057h
        L9e:
            int r12 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r12 >= 0) goto La3
            goto Lab
        La3:
            if (r8 >= r9) goto Lac
            long r8 = r7.f21058i
            int r8 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r8 < 0) goto Lac
        Lab:
            r14 = r4
        Lac:
            if (r14 != r4) goto Laf
            goto Lb0
        Laf:
            r15 = 3
        Lb0:
            r7.f21066q = r15
            r7.f21065p = r14
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p650u6.AdaptiveTrackSelection.mo3094j(long, long, long, java.util.List, tencent.b6.o[]):void");
    }

    @Override // tencent.p650u6.ExoTrackSelection
    /* renamed from: n */
    public int mo3093n() {
        return this.f21066q;
    }

    @Override // tencent.p650u6.ExoTrackSelection
    /* renamed from: o */
    public int mo3092o() {
        return this.f21065p;
    }

    @Override // tencent.p650u6.BaseTrackSelection, tencent.p650u6.ExoTrackSelection
    /* renamed from: p */
    public void mo3097p(float f) {
        this.f21064o = f;
    }

    @Override // tencent.p650u6.ExoTrackSelection
    /* renamed from: q */
    public Object mo3091q() {
        return null;
    }

    /* renamed from: w */
    public final int m3125w(long j, long j2) {
        long j3;
        long j4;
        long d = ((float) this.f21056g.mo1873d()) * this.f21060k;
        long c = this.f21056g.m1890c();
        if (c == -9223372036854775807L || j2 == -9223372036854775807L) {
            j3 = ((float) d) / this.f21064o;
        } else {
            float f = (float) j2;
            j3 = (((float) d) * Math.max((f / this.f21064o) - ((float) c), 0.0f)) / f;
        }
        if (!this.f21062m.isEmpty()) {
            int i = 1;
            while (i < this.f21062m.size() - 1 && this.f21062m.get(i).f21069a < j3) {
                i++;
            }
            C5564a aVar = this.f21062m.get(i - 1);
            C5564a aVar2 = this.f21062m.get(i);
            long j5 = aVar.f21069a;
            j3 = ((((float) (j3 - j5)) / ((float) (aVar2.f21069a - j5))) * ((float) (aVar2.f21070b - j4))) + aVar.f21070b;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f21073b; i3++) {
            if (j == Long.MIN_VALUE || !m3123u(i3, j)) {
                if (((long) this.f21075d[i3].f22201h) <= j3) {
                    return i3;
                }
                i2 = i3;
            }
        }
        return i2;
    }

    /* renamed from: x */
    public final long m3124x(List<? extends MediaChunk> list) {
        if (list.isEmpty()) {
            return -9223372036854775807L;
        }
        MediaChunk nVar = (MediaChunk) AnimatorSetCompat.m2361T(list);
        long j = nVar.f5890g;
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j2 = nVar.f5891h;
        if (j2 != -9223372036854775807L) {
            return j2 - j;
        }
        return -9223372036854775807L;
    }
}
