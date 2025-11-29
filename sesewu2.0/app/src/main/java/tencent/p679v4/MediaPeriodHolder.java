package tencent.p679v4;

import android.util.Pair;
import java.util.Objects;
import tencent.p650u6.ExoTrackSelection;
import tencent.p650u6.TrackSelector;
import tencent.p650u6.TrackSelectorResult;
import tencent.p679v4.MediaSourceList;
import tencent.p681v6.C5817h0;
import tencent.p712w6.DefaultAllocator;
import tencent.p774y6.Log;
import tencent.p804z5.AbstractC7134d0;
import tencent.p804z5.ClippingMediaPeriod;
import tencent.p804z5.EmptySampleStream;
import tencent.p804z5.MediaPeriod;
import tencent.p804z5.SampleStream;
import tencent.p804z5.TrackGroupArray;

/* renamed from: tencent.v4.f1 */
/* loaded from: classes.dex */
public final class MediaPeriodHolder {

    /* renamed from: a */
    public final MediaPeriod f21828a;

    /* renamed from: b */
    public final Object f21829b;

    /* renamed from: c */
    public final SampleStream[] f21830c;

    /* renamed from: d */
    public boolean f21831d;

    /* renamed from: e */
    public boolean f21832e;

    /* renamed from: f */
    public MediaPeriodInfo f21833f;

    /* renamed from: g */
    public boolean f21834g;

    /* renamed from: h */
    public final boolean[] f21835h;

    /* renamed from: i */
    public final RendererCapabilities[] f21836i;

    /* renamed from: j */
    public final TrackSelector f21837j;

    /* renamed from: k */
    public final MediaSourceList f21838k;

    /* renamed from: l */
    public MediaPeriodHolder f21839l;

    /* renamed from: m */
    public TrackGroupArray f21840m = TrackGroupArray.f27209d;

    /* renamed from: n */
    public TrackSelectorResult f21841n;

    /* renamed from: o */
    public long f21842o;

    public MediaPeriodHolder(RendererCapabilities[] t1VarArr, long j, TrackSelector mVar, DefaultAllocator nVar, MediaSourceList j1Var, MediaPeriodInfo g1Var, TrackSelectorResult nVar2) {
        this.f21836i = t1VarArr;
        this.f21842o = j;
        this.f21837j = mVar;
        this.f21838k = j1Var;
        AbstractC7134d0.C7135a aVar = g1Var.f21853a;
        this.f21829b = aVar.f26999a;
        this.f21833f = g1Var;
        this.f21841n = nVar2;
        this.f21830c = new SampleStream[t1VarArr.length];
        this.f21835h = new boolean[t1VarArr.length];
        long j2 = g1Var.f21854b;
        long j3 = g1Var.f21856d;
        Objects.requireNonNull(j1Var);
        Pair pair = (Pair) aVar.f26999a;
        Object obj = pair.first;
        AbstractC7134d0.C7135a b = aVar.m358b(pair.second);
        MediaSourceList.C5740c cVar = j1Var.f21891c.get(obj);
        Objects.requireNonNull(cVar);
        j1Var.f21896h.add(cVar);
        MediaSourceList.C5739b bVar = j1Var.f21895g.get(cVar);
        if (bVar != null) {
            bVar.f21903a.mo271i(bVar.f21904b);
        }
        cVar.f21908c.add(b);
        MediaPeriod A = cVar.f21906a.mo199o(b, nVar, j2);
        j1Var.f21890b.put(A, cVar);
        j1Var.m2796d();
        if (!(j3 == -9223372036854775807L || j3 == Long.MIN_VALUE)) {
            A = new ClippingMediaPeriod(A, true, 0L, j3);
        }
        this.f21828a = A;
    }

    /* renamed from: a */
    public long m2838a(TrackSelectorResult nVar, long j, boolean z, boolean[] zArr) {
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= nVar.f21207a) {
                break;
            }
            boolean[] zArr2 = this.f21835h;
            if (z || !nVar.m3079a(this.f21841n, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        SampleStream[] l0VarArr = this.f21830c;
        int i2 = 0;
        while (true) {
            RendererCapabilities[] t1VarArr = this.f21836i;
            if (i2 >= t1VarArr.length) {
                break;
            }
            if (((BaseRenderer) t1VarArr[i2]).f21877a == 7) {
                l0VarArr[i2] = null;
            }
            i2++;
        }
        m2837b();
        this.f21841n = nVar;
        m2836c();
        long n = this.f21828a.mo209n(nVar.f21209c, this.f21835h, this.f21830c, zArr, j);
        SampleStream[] l0VarArr2 = this.f21830c;
        int i3 = 0;
        while (true) {
            RendererCapabilities[] t1VarArr2 = this.f21836i;
            if (i3 >= t1VarArr2.length) {
                break;
            }
            if (((BaseRenderer) t1VarArr2[i3]).f21877a == 7 && this.f21841n.m3078b(i3)) {
                l0VarArr2[i3] = new EmptySampleStream();
            }
            i3++;
        }
        this.f21832e = false;
        int i4 = 0;
        while (true) {
            SampleStream[] l0VarArr3 = this.f21830c;
            if (i4 >= l0VarArr3.length) {
                return n;
            }
            if (l0VarArr3[i4] != null) {
                C5817h0.m2426r(nVar.m3078b(i4));
                if (((BaseRenderer) this.f21836i[i4]).f21877a != 7) {
                    this.f21832e = true;
                }
            } else {
                C5817h0.m2426r(nVar.f21209c[i4] == null);
            }
            i4++;
        }
    }

    /* renamed from: b */
    public final void m2837b() {
        if (m2832g()) {
            int i = 0;
            while (true) {
                TrackSelectorResult nVar = this.f21841n;
                if (i < nVar.f21207a) {
                    boolean b = nVar.m3078b(i);
                    ExoTrackSelection gVar = this.f21841n.f21209c[i];
                    if (b && gVar != null) {
                        gVar.mo3102e();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: c */
    public final void m2836c() {
        if (m2832g()) {
            int i = 0;
            while (true) {
                TrackSelectorResult nVar = this.f21841n;
                if (i < nVar.f21207a) {
                    boolean b = nVar.m3078b(i);
                    ExoTrackSelection gVar = this.f21841n.f21209c[i];
                    if (b && gVar != null) {
                        gVar.mo3101f();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: d */
    public long m2835d() {
        if (!this.f21831d) {
            return this.f21833f.f21854b;
        }
        long e = this.f21832e ? this.f21828a.mo216e() : Long.MIN_VALUE;
        return e == Long.MIN_VALUE ? this.f21833f.f21857e : e;
    }

    /* renamed from: e */
    public long m2834e() {
        return this.f21833f.f21854b + this.f21842o;
    }

    /* renamed from: f */
    public boolean m2833f() {
        return this.f21831d && (!this.f21832e || this.f21828a.mo216e() == Long.MIN_VALUE);
    }

    /* renamed from: g */
    public final boolean m2832g() {
        return this.f21839l == null;
    }

    /* renamed from: h */
    public void m2831h() {
        m2837b();
        long j = this.f21833f.f21856d;
        MediaSourceList j1Var = this.f21838k;
        MediaPeriod b0Var = this.f21828a;
        try {
            if (j == -9223372036854775807L || j == Long.MIN_VALUE) {
                j1Var.m2792h(b0Var);
            } else {
                j1Var.m2792h(((ClippingMediaPeriod) b0Var).f27185a);
            }
        } catch (RuntimeException e) {
            Log.m585b("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    /* renamed from: i */
    public TrackSelectorResult m2830i(float f, Timeline z1Var) {
        ExoTrackSelection[] gVarArr;
        TrackSelectorResult b = this.f21837j.mo3080b(this.f21836i, this.f21840m, this.f21833f.f21853a, z1Var);
        for (ExoTrackSelection gVar : b.f21209c) {
            if (gVar != null) {
                gVar.mo3097p(f);
            }
        }
        return b;
    }
}
