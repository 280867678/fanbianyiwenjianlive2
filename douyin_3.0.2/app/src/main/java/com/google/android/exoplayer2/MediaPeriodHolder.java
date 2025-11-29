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
    private static final String f15522l = "MediaPeriodHolder";

    /* renamed from: a */
    public final MediaPeriod f15523a;

    /* renamed from: b */
    public final Object f15524b;

    /* renamed from: c */
    public final SampleStream[] f15525c;

    /* renamed from: d */
    public final boolean[] f15526d;

    /* renamed from: e */
    public long f15527e;

    /* renamed from: f */
    public boolean f15528f;

    /* renamed from: g */
    public boolean f15529g;

    /* renamed from: h */
    public MediaPeriodInfo f15530h;

    /* renamed from: i */
    public MediaPeriodHolder f15531i;

    /* renamed from: j */
    public TrackGroupArray f15532j;

    /* renamed from: k */
    public TrackSelectorResult f15533k;

    /* renamed from: m */
    private final RendererCapabilities[] f15534m;

    /* renamed from: n */
    private final TrackSelector f15535n;

    /* renamed from: o */
    private final MediaSource f15536o;

    /* renamed from: p */
    private TrackSelectorResult f15537p;

    public MediaPeriodHolder(RendererCapabilities[] xVarArr, long j, TrackSelector hVar, Allocator bVar, MediaSource sVar, Object obj, MediaPeriodInfo pVar) {
        this.f15534m = xVarArr;
        this.f15527e = j - pVar.f15674b;
        this.f15535n = hVar;
        this.f15536o = sVar;
        this.f15524b = Assertions.m20406a(obj);
        this.f15530h = pVar;
        this.f15525c = new SampleStream[xVarArr.length];
        this.f15526d = new boolean[xVarArr.length];
        MediaPeriod a = sVar.mo21503a(pVar.f15673a, bVar);
        this.f15523a = pVar.f15675c != Long.MIN_VALUE ? new ClippingMediaPeriod(a, true, 0L, pVar.f15675c) : a;
    }

    /* renamed from: a */
    public long m22438a(long j) {
        return j + m22440a();
    }

    /* renamed from: b */
    public long m22430b(long j) {
        return j - m22440a();
    }

    /* renamed from: a */
    public long m22440a() {
        return this.f15527e;
    }

    /* renamed from: b */
    public boolean m22432b() {
        return this.f15528f && (!this.f15529g || this.f15523a.mo21344d() == Long.MIN_VALUE);
    }

    /* renamed from: c */
    public long m22427c() {
        return this.f15530h.f15677e;
    }

    /* renamed from: a */
    public long m22434a(boolean z) {
        if (!this.f15528f) {
            return this.f15530h.f15674b;
        }
        long d = this.f15523a.mo21344d();
        return (d != Long.MIN_VALUE || !z) ? d : this.f15530h.f15677e;
    }

    /* renamed from: d */
    public long m22424d() {
        if (!this.f15528f) {
            return 0L;
        }
        return this.f15523a.mo21343e();
    }

    /* renamed from: a */
    public void m22439a(float f) throws ExoPlaybackException {
        this.f15528f = true;
        this.f15532j = this.f15523a.mo21422b();
        m22431b(f);
        long a = m22437a(this.f15530h.f15674b, false);
        this.f15527e += this.f15530h.f15674b - a;
        this.f15530h = this.f15530h.m22304a(a);
    }

    /* renamed from: c */
    public void m22426c(long j) {
        if (this.f15528f) {
            this.f15523a.mo21346a(m22430b(j));
        }
    }

    /* renamed from: d */
    public void m22423d(long j) {
        this.f15523a.mo21345c(m22430b(j));
    }

    /* renamed from: b */
    public boolean m22431b(float f) throws ExoPlaybackException {
        TrackSelection[] a;
        TrackSelectorResult a2 = this.f15535n.mo20893a(this.f15534m, this.f15532j);
        if (a2.m20889a(this.f15537p)) {
            return false;
        }
        this.f15533k = a2;
        for (TrackSelection fVar : this.f15533k.f17702c.m20897a()) {
            if (fVar != null) {
                fVar.mo20914a(f);
            }
        }
        return true;
    }

    /* renamed from: a */
    public long m22437a(long j, boolean z) {
        return m22436a(j, z, new boolean[this.f15534m.length]);
    }

    /* renamed from: a */
    public long m22436a(long j, boolean z, boolean[] zArr) {
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= this.f15533k.f17700a) {
                break;
            }
            boolean[] zArr2 = this.f15526d;
            if (z || !this.f15533k.m20888a(this.f15537p, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        m22433a(this.f15525c);
        m22435a(this.f15533k);
        TrackSelectionArray gVar = this.f15533k.f17702c;
        long a = this.f15523a.mo21423a(gVar.m20897a(), this.f15526d, this.f15525c, zArr, j);
        m22428b(this.f15525c);
        this.f15529g = false;
        int i2 = 0;
        while (true) {
            SampleStream[] xVarArr = this.f15525c;
            if (i2 >= xVarArr.length) {
                return a;
            }
            if (xVarArr[i2] != null) {
                Assertions.m20400b(this.f15533k.m20890a(i2));
                if (this.f15534m[i2].mo19997a() != 5) {
                    this.f15529g = true;
                }
            } else {
                Assertions.m20400b(gVar.m20896a(i2) == null);
            }
            i2++;
        }
    }

    /* renamed from: e */
    public void m22422e() {
        m22435a((TrackSelectorResult) null);
        try {
            if (this.f15530h.f15675c != Long.MIN_VALUE) {
                this.f15536o.mo21504a(((ClippingMediaPeriod) this.f15523a).f15945a);
            } else {
                this.f15536o.mo21504a(this.f15523a);
            }
        } catch (RuntimeException e) {
            Log.e(f15522l, "Period release failed.", e);
        }
    }

    /* renamed from: a */
    private void m22435a(TrackSelectorResult iVar) {
        TrackSelectorResult iVar2 = this.f15537p;
        if (iVar2 != null) {
            m22425c(iVar2);
        }
        this.f15537p = iVar;
        TrackSelectorResult iVar3 = this.f15537p;
        if (iVar3 != null) {
            m22429b(iVar3);
        }
    }

    /* renamed from: b */
    private void m22429b(TrackSelectorResult iVar) {
        for (int i = 0; i < iVar.f17700a; i++) {
            boolean a = iVar.m20890a(i);
            TrackSelection a2 = iVar.f17702c.m20896a(i);
            if (a && a2 != null) {
                a2.mo20904d();
            }
        }
    }

    /* renamed from: c */
    private void m22425c(TrackSelectorResult iVar) {
        for (int i = 0; i < iVar.f17700a; i++) {
            boolean a = iVar.m20890a(i);
            TrackSelection a2 = iVar.f17702c.m20896a(i);
            if (a && a2 != null) {
                a2.mo20903e();
            }
        }
    }

    /* renamed from: a */
    private void m22433a(SampleStream[] xVarArr) {
        int i = 0;
        while (true) {
            RendererCapabilities[] xVarArr2 = this.f15534m;
            if (i < xVarArr2.length) {
                if (xVarArr2[i].mo19997a() == 5) {
                    xVarArr[i] = null;
                }
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    private void m22428b(SampleStream[] xVarArr) {
        int i = 0;
        while (true) {
            RendererCapabilities[] xVarArr2 = this.f15534m;
            if (i < xVarArr2.length) {
                if (xVarArr2[i].mo19997a() == 5 && this.f15533k.m20890a(i)) {
                    xVarArr[i] = new EmptySampleStream();
                }
                i++;
            } else {
                return;
            }
        }
    }
}
