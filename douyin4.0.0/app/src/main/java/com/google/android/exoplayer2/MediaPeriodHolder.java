package com.google.android.exoplayer2;

import android.util.Log;
import com.google.android.exoplayer2.source.ClippingMediaPeriod;
import com.google.android.exoplayer2.source.EmptySampleStream;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectorResult;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.o */
/* loaded from: classes.dex */
final class MediaPeriodHolder {

    /* renamed from: l */
    private static final String f17548l = "MediaPeriodHolder";

    /* renamed from: a */
    public final MediaPeriod f17549a;

    /* renamed from: b */
    public final Object f17550b;

    /* renamed from: c */
    public final SampleStream[] f17551c;

    /* renamed from: d */
    public final boolean[] f17552d;

    /* renamed from: e */
    public long f17553e;

    /* renamed from: f */
    public boolean f17554f;

    /* renamed from: g */
    public boolean f17555g;

    /* renamed from: h */
    public MediaPeriodInfo f17556h;

    /* renamed from: i */
    public MediaPeriodHolder f17557i;

    /* renamed from: j */
    public TrackGroupArray f17558j;

    /* renamed from: k */
    public TrackSelectorResult f17559k;

    /* renamed from: m */
    private final RendererCapabilities[] f17560m;

    /* renamed from: n */
    private final TrackSelector f17561n;

    /* renamed from: o */
    private final MediaSource f17562o;

    /* renamed from: p */
    private TrackSelectorResult f17563p;

    public MediaPeriodHolder(RendererCapabilities[] xVarArr, long j, TrackSelector hVar, Allocator bVar, MediaSource sVar, Object obj, MediaPeriodInfo pVar) {
        this.f17560m = xVarArr;
        this.f17553e = j - pVar.f17700b;
        this.f17561n = hVar;
        this.f17562o = sVar;
        this.f17550b = Assertions.m22991a(obj);
        this.f17556h = pVar;
        this.f17551c = new SampleStream[xVarArr.length];
        this.f17552d = new boolean[xVarArr.length];
        MediaPeriod a = sVar.mo24088a(pVar.f17699a, bVar);
        this.f17549a = pVar.f17701c != Long.MIN_VALUE ? new ClippingMediaPeriod(a, true, 0L, pVar.f17701c) : a;
    }

    /* renamed from: a */
    public long m25023a(long j) {
        return j + m25025a();
    }

    /* renamed from: b */
    public long m25015b(long j) {
        return j - m25025a();
    }

    /* renamed from: a */
    public long m25025a() {
        return this.f17553e;
    }

    /* renamed from: b */
    public boolean m25017b() {
        return this.f17554f && (!this.f17555g || this.f17549a.mo23929d() == Long.MIN_VALUE);
    }

    /* renamed from: c */
    public long m25012c() {
        return this.f17556h.f17703e;
    }

    /* renamed from: a */
    public long m25019a(boolean z) {
        if (!this.f17554f) {
            return this.f17556h.f17700b;
        }
        long d = this.f17549a.mo23929d();
        return (d != Long.MIN_VALUE || !z) ? d : this.f17556h.f17703e;
    }

    /* renamed from: d */
    public long m25009d() {
        if (!this.f17554f) {
            return 0L;
        }
        return this.f17549a.mo23928e();
    }

    /* renamed from: a */
    public void m25024a(float f) throws ExoPlaybackException {
        this.f17554f = true;
        this.f17558j = this.f17549a.mo24007b();
        m25016b(f);
        long a = m25022a(this.f17556h.f17700b, false);
        this.f17553e += this.f17556h.f17700b - a;
        this.f17556h = this.f17556h.m24889a(a);
    }

    /* renamed from: c */
    public void m25011c(long j) {
        if (this.f17554f) {
            this.f17549a.mo23931a(m25015b(j));
        }
    }

    /* renamed from: d */
    public void m25008d(long j) {
        this.f17549a.mo23930c(m25015b(j));
    }

    /* renamed from: b */
    public boolean m25016b(float f) throws ExoPlaybackException {
        TrackSelection[] a;
        TrackSelectorResult a2 = this.f17561n.mo23478a(this.f17560m, this.f17558j);
        if (a2.m23474a(this.f17563p)) {
            return false;
        }
        this.f17559k = a2;
        for (TrackSelection fVar : this.f17559k.f19728c.m23482a()) {
            if (fVar != null) {
                fVar.mo23499a(f);
            }
        }
        return true;
    }

    /* renamed from: a */
    public long m25022a(long j, boolean z) {
        return m25021a(j, z, new boolean[this.f17560m.length]);
    }

    /* renamed from: a */
    public long m25021a(long j, boolean z, boolean[] zArr) {
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= this.f17559k.f19726a) {
                break;
            }
            boolean[] zArr2 = this.f17552d;
            if (z || !this.f17559k.m23473a(this.f17563p, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        m25018a(this.f17551c);
        m25020a(this.f17559k);
        TrackSelectionArray gVar = this.f17559k.f19728c;
        long a = this.f17549a.mo24008a(gVar.m23482a(), this.f17552d, this.f17551c, zArr, j);
        m25013b(this.f17551c);
        this.f17555g = false;
        int i2 = 0;
        while (true) {
            SampleStream[] xVarArr = this.f17551c;
            if (i2 >= xVarArr.length) {
                return a;
            }
            if (xVarArr[i2] != null) {
                Assertions.m22985b(this.f17559k.m23475a(i2));
                if (this.f17560m[i2].mo22582a() != 5) {
                    this.f17555g = true;
                }
            } else {
                Assertions.m22985b(gVar.m23481a(i2) == null);
            }
            i2++;
        }
    }

    /* renamed from: e */
    public void m25007e() {
        m25020a((TrackSelectorResult) null);
        try {
            if (this.f17556h.f17701c != Long.MIN_VALUE) {
                this.f17562o.mo24089a(((ClippingMediaPeriod) this.f17549a).f17971a);
            } else {
                this.f17562o.mo24089a(this.f17549a);
            }
        } catch (RuntimeException e) {
            Log.e(f17548l, "Period release failed.", e);
        }
    }

    /* renamed from: a */
    private void m25020a(TrackSelectorResult iVar) {
        TrackSelectorResult iVar2 = this.f17563p;
        if (iVar2 != null) {
            m25010c(iVar2);
        }
        this.f17563p = iVar;
        TrackSelectorResult iVar3 = this.f17563p;
        if (iVar3 != null) {
            m25014b(iVar3);
        }
    }

    /* renamed from: b */
    private void m25014b(TrackSelectorResult iVar) {
        for (int i = 0; i < iVar.f19726a; i++) {
            boolean a = iVar.m23475a(i);
            TrackSelection a2 = iVar.f19728c.m23481a(i);
            if (a && a2 != null) {
                a2.mo23489d();
            }
        }
    }

    /* renamed from: c */
    private void m25010c(TrackSelectorResult iVar) {
        for (int i = 0; i < iVar.f19726a; i++) {
            boolean a = iVar.m23475a(i);
            TrackSelection a2 = iVar.f19728c.m23481a(i);
            if (a && a2 != null) {
                a2.mo23488e();
            }
        }
    }

    /* renamed from: a */
    private void m25018a(SampleStream[] xVarArr) {
        int i = 0;
        while (true) {
            RendererCapabilities[] xVarArr2 = this.f17560m;
            if (i < xVarArr2.length) {
                if (xVarArr2[i].mo22582a() == 5) {
                    xVarArr[i] = null;
                }
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    private void m25013b(SampleStream[] xVarArr) {
        int i = 0;
        while (true) {
            RendererCapabilities[] xVarArr2 = this.f17560m;
            if (i < xVarArr2.length) {
                if (xVarArr2[i].mo22582a() == 5 && this.f17559k.m23475a(i)) {
                    xVarArr[i] = new EmptySampleStream();
                }
                i++;
            } else {
                return;
            }
        }
    }
}
