package p067e.p170j.p171a.p172a;

import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.source.TrackGroupArray;
import p067e.p170j.p171a.p172a.p196r0.ClippingMediaPeriod;
import p067e.p170j.p171a.p172a.p196r0.EmptySampleStream;
import p067e.p170j.p171a.p172a.p196r0.MediaPeriod;
import p067e.p170j.p171a.p172a.p196r0.MediaSource;
import p067e.p170j.p171a.p172a.p196r0.SampleStream;
import p067e.p170j.p171a.p172a.p214t0.AbstractC4604f;
import p067e.p170j.p171a.p172a.p214t0.TrackSelectionArray;
import p067e.p170j.p171a.p172a.p214t0.TrackSelector;
import p067e.p170j.p171a.p172a.p214t0.TrackSelectorResult;
import p067e.p170j.p171a.p172a.p217v0.Allocator;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4646o;

/* renamed from: e.j.a.a.q */
/* loaded from: classes.dex */
public final class MediaPeriodHolder {

    /* renamed from: a */
    public final MediaPeriod f14847a;

    /* renamed from: b */
    public final Object f14848b;

    /* renamed from: c */
    public final SampleStream[] f14849c;

    /* renamed from: d */
    public final boolean[] f14850d;

    /* renamed from: e */
    public boolean f14851e;

    /* renamed from: f */
    public boolean f14852f;

    /* renamed from: g */
    public MediaPeriodInfo f14853g;

    /* renamed from: h */
    public MediaPeriodHolder f14854h;

    /* renamed from: i */
    public TrackGroupArray f14855i;

    /* renamed from: j */
    public TrackSelectorResult f14856j;

    /* renamed from: k */
    public final RendererCapabilities[] f14857k;

    /* renamed from: l */
    public final TrackSelector f14858l;

    /* renamed from: m */
    public final MediaSource f14859m;

    /* renamed from: n */
    public long f14860n;

    /* renamed from: o */
    public TrackSelectorResult f14861o;

    public MediaPeriodHolder(RendererCapabilities[] b0VarArr, long j, TrackSelector hVar, Allocator dVar, MediaSource zVar, MediaPeriodInfo rVar) {
        this.f14857k = b0VarArr;
        this.f14860n = j - rVar.f14864b;
        this.f14858l = hVar;
        this.f14859m = zVar;
        Object obj = rVar.f14863a.f15708a;
        Assertions.m6345a(obj);
        this.f14848b = obj;
        this.f14853g = rVar;
        this.f14849c = new SampleStream[b0VarArr.length];
        this.f14850d = new boolean[b0VarArr.length];
        MediaPeriod a = zVar.mo7010a(rVar.f14863a, dVar);
        long j2 = rVar.f14863a.f15712e;
        this.f14847a = j2 != Long.MIN_VALUE ? new ClippingMediaPeriod(a, true, 0L, j2) : a;
    }

    /* renamed from: a */
    public long m7707a() {
        if (!this.f14851e) {
            return this.f14853g.f14864b;
        }
        long f = this.f14852f ? this.f14847a.mo7017f() : Long.MIN_VALUE;
        return f == Long.MIN_VALUE ? this.f14853g.f14866d : f;
    }

    /* renamed from: b */
    public long m7700b() {
        if (!this.f14851e) {
            return 0L;
        }
        return this.f14847a.mo7023b();
    }

    /* renamed from: c */
    public long m7694c(long j) {
        return j - m7695c();
    }

    /* renamed from: d */
    public long m7691d(long j) {
        return j + m7695c();
    }

    /* renamed from: e */
    public boolean m7690e() {
        return this.f14851e && (!this.f14852f || this.f14847a.mo7017f() == Long.MIN_VALUE);
    }

    /* renamed from: f */
    public void m7689f() {
        m7693c((TrackSelectorResult) null);
        try {
            if (this.f14853g.f14863a.f15712e != Long.MIN_VALUE) {
                this.f14859m.mo7011a(((ClippingMediaPeriod) this.f14847a).f15606b);
            } else {
                this.f14859m.mo7011a(this.f14847a);
            }
        } catch (RuntimeException e) {
            C4646o.m6187a("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    /* renamed from: b */
    public void m7698b(long j) {
        if (this.f14851e) {
            this.f14847a.mo7020c(m7694c(j));
        }
    }

    /* renamed from: c */
    public long m7695c() {
        return this.f14860n;
    }

    /* renamed from: d */
    public long m7692d() {
        return this.f14853g.f14864b + this.f14860n;
    }

    /* renamed from: c */
    public final void m7693c(TrackSelectorResult iVar) {
        TrackSelectorResult iVar2 = this.f14861o;
        if (iVar2 != null) {
            m7702a(iVar2);
        }
        this.f14861o = iVar;
        TrackSelectorResult iVar3 = this.f14861o;
        if (iVar3 != null) {
            m7697b(iVar3);
        }
    }

    /* renamed from: b */
    public boolean m7699b(float f) throws ExoPlaybackException {
        AbstractC4604f[] a;
        TrackSelectorResult a2 = this.f14858l.mo6631a(this.f14857k, this.f14855i);
        if (a2.m6629a(this.f14861o)) {
            return false;
        }
        this.f14856j = a2;
        for (AbstractC4604f fVar : this.f14856j.f16110c.m6636a()) {
            if (fVar != null) {
                fVar.mo6653a(f);
            }
        }
        return true;
    }

    /* renamed from: a */
    public void m7706a(float f) throws ExoPlaybackException {
        this.f14851e = true;
        this.f14855i = this.f14847a.mo7018e();
        m7699b(f);
        long a = m7704a(this.f14853g.f14864b, false);
        long j = this.f14860n;
        MediaPeriodInfo rVar = this.f14853g;
        this.f14860n = j + (rVar.f14864b - a);
        this.f14853g = rVar.m7677a(a);
    }

    /* renamed from: b */
    public final void m7697b(TrackSelectorResult iVar) {
        for (int i = 0; i < iVar.f16108a; i++) {
            boolean a = iVar.m6630a(i);
            AbstractC4604f a2 = iVar.f16110c.m6635a(i);
            if (a && a2 != null) {
                a2.mo6642d();
            }
        }
    }

    /* renamed from: a */
    public void m7705a(long j) {
        this.f14847a.mo7022b(m7694c(j));
    }

    /* renamed from: a */
    public long m7704a(long j, boolean z) {
        return m7703a(j, z, new boolean[this.f14857k.length]);
    }

    /* renamed from: b */
    public final void m7696b(SampleStream[] d0VarArr) {
        int i = 0;
        while (true) {
            RendererCapabilities[] b0VarArr = this.f14857k;
            if (i < b0VarArr.length) {
                if (b0VarArr[i].getTrackType() == 6) {
                    d0VarArr[i] = null;
                }
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public long m7703a(long j, boolean z, boolean[] zArr) {
        int i = 0;
        while (true) {
            TrackSelectorResult iVar = this.f14856j;
            boolean z2 = true;
            if (i >= iVar.f16108a) {
                break;
            }
            boolean[] zArr2 = this.f14850d;
            if (z || !iVar.m6628a(this.f14861o, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        m7696b(this.f14849c);
        m7693c(this.f14856j);
        TrackSelectionArray gVar = this.f14856j.f16110c;
        long a = this.f14847a.mo7024a(gVar.m6636a(), this.f14850d, this.f14849c, zArr, j);
        m7701a(this.f14849c);
        this.f14852f = false;
        int i2 = 0;
        while (true) {
            SampleStream[] d0VarArr = this.f14849c;
            if (i2 >= d0VarArr.length) {
                return a;
            }
            if (d0VarArr[i2] != null) {
                Assertions.m6341b(this.f14856j.m6630a(i2));
                if (this.f14857k[i2].getTrackType() != 6) {
                    this.f14852f = true;
                }
            } else {
                Assertions.m6341b(gVar.m6635a(i2) == null);
            }
            i2++;
        }
    }

    /* renamed from: a */
    public final void m7702a(TrackSelectorResult iVar) {
        for (int i = 0; i < iVar.f16108a; i++) {
            boolean a = iVar.m6630a(i);
            AbstractC4604f a2 = iVar.f16110c.m6635a(i);
            if (a && a2 != null) {
                a2.mo6644c();
            }
        }
    }

    /* renamed from: a */
    public final void m7701a(SampleStream[] d0VarArr) {
        int i = 0;
        while (true) {
            RendererCapabilities[] b0VarArr = this.f14857k;
            if (i < b0VarArr.length) {
                if (b0VarArr[i].getTrackType() == 6 && this.f14856j.m6630a(i)) {
                    d0VarArr[i] = new EmptySampleStream();
                }
                i++;
            } else {
                return;
            }
        }
    }
}
