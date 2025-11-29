package tencent.p650u6;

import android.os.SystemClock;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import tencent.p057b6.MediaChunk;
import tencent.p679v4.Format;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;
import tencent.p804z5.TrackGroup;

/* renamed from: tencent.u6.e */
/* loaded from: classes.dex */
public abstract class BaseTrackSelection implements ExoTrackSelection {

    /* renamed from: a */
    public final TrackGroup f21072a;

    /* renamed from: b */
    public final int f21073b;

    /* renamed from: c */
    public final int[] f21074c;

    /* renamed from: d */
    public final Format[] f21075d;

    /* renamed from: e */
    public final long[] f21076e;

    /* renamed from: f */
    public int f21077f;

    public BaseTrackSelection(TrackGroup q0Var, int[] iArr, int i) {
        int i2 = 0;
        C5817h0.m2426r(iArr.length > 0);
        Objects.requireNonNull(q0Var);
        this.f21072a = q0Var;
        int length = iArr.length;
        this.f21073b = length;
        this.f21075d = new Format[length];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            this.f21075d[i3] = q0Var.f27206b[iArr[i3]];
        }
        Arrays.sort(this.f21075d, C5561a.f21053a);
        this.f21074c = new int[this.f21073b];
        while (true) {
            int i4 = this.f21073b;
            if (i2 < i4) {
                this.f21074c[i2] = q0Var.m238a(this.f21075d[i2]);
                i2++;
            } else {
                this.f21076e = new long[i4];
                return;
            }
        }
    }

    @Override // tencent.p650u6.ExoTrackSelection
    /* renamed from: a */
    public boolean mo3105a(int i, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean u = m3123u(i, elapsedRealtime);
        int i2 = 0;
        while (i2 < this.f21073b && !u) {
            u = i2 != i && !m3123u(i2, elapsedRealtime);
            i2++;
        }
        if (!u) {
            return false;
        }
        long[] jArr = this.f21076e;
        long j2 = jArr[i];
        long j3 = RecyclerView.FOREVER_NS;
        int i3 = C6958m0.f26345a;
        long j4 = elapsedRealtime + j;
        if (((j ^ j4) & (elapsedRealtime ^ j4)) >= 0) {
            j3 = j4;
        }
        jArr[i] = Math.max(j2, j3);
        return true;
    }

    @Override // tencent.p650u6.TrackSelection
    /* renamed from: d */
    public final Format mo3087d(int i) {
        return this.f21075d[i];
    }

    @Override // tencent.p650u6.ExoTrackSelection
    /* renamed from: e */
    public void mo3102e() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BaseTrackSelection eVar = (BaseTrackSelection) obj;
        return this.f21072a == eVar.f21072a && Arrays.equals(this.f21074c, eVar.f21074c);
    }

    @Override // tencent.p650u6.ExoTrackSelection
    /* renamed from: f */
    public void mo3101f() {
    }

    @Override // tencent.p650u6.TrackSelection
    /* renamed from: g */
    public final int mo3086g(int i) {
        return this.f21074c[i];
    }

    @Override // tencent.p650u6.ExoTrackSelection
    /* renamed from: h */
    public int mo3100h(long j, List<? extends MediaChunk> list) {
        return list.size();
    }

    public int hashCode() {
        if (this.f21077f == 0) {
            this.f21077f = Arrays.hashCode(this.f21074c) + (System.identityHashCode(this.f21072a) * 31);
        }
        return this.f21077f;
    }

    @Override // tencent.p650u6.TrackSelection
    /* renamed from: i */
    public final int mo3085i(Format y0Var) {
        for (int i = 0; i < this.f21073b; i++) {
            if (this.f21075d[i] == y0Var) {
                return i;
            }
        }
        return -1;
    }

    @Override // tencent.p650u6.ExoTrackSelection
    /* renamed from: k */
    public final int mo3099k() {
        return this.f21074c[mo3092o()];
    }

    @Override // tencent.p650u6.TrackSelection
    /* renamed from: l */
    public final TrackGroup mo3084l() {
        return this.f21072a;
    }

    @Override // tencent.p650u6.TrackSelection
    public final int length() {
        return this.f21074c.length;
    }

    @Override // tencent.p650u6.ExoTrackSelection
    /* renamed from: m */
    public final Format mo3098m() {
        return this.f21075d[mo3092o()];
    }

    @Override // tencent.p650u6.ExoTrackSelection
    /* renamed from: p */
    public void mo3097p(float f) {
    }

    @Override // tencent.p650u6.TrackSelection
    /* renamed from: t */
    public final int mo3083t(int i) {
        for (int i2 = 0; i2 < this.f21073b; i2++) {
            if (this.f21074c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    /* renamed from: u */
    public boolean m3123u(int i, long j) {
        return this.f21076e[i] > j;
    }
}
