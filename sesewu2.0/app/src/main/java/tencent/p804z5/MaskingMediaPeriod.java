package tencent.p804z5;

import java.io.IOException;
import java.util.Objects;
import tencent.p650u6.ExoTrackSelection;
import tencent.p679v4.SeekParameters;
import tencent.p712w6.DefaultAllocator;
import tencent.p774y6.C6958m0;
import tencent.p804z5.AbstractC7134d0;
import tencent.p804z5.MediaPeriod;

/* renamed from: tencent.z5.y */
/* loaded from: classes.dex */
public final class MaskingMediaPeriod implements MediaPeriod, MediaPeriod.AbstractC7131a {

    /* renamed from: a */
    public final AbstractC7134d0.C7135a f27224a;

    /* renamed from: b */
    public final long f27225b;

    /* renamed from: c */
    public final DefaultAllocator f27226c;

    /* renamed from: d */
    public AbstractC7134d0 f27227d;

    /* renamed from: e */
    public MediaPeriod f27228e;

    /* renamed from: f */
    public MediaPeriod.AbstractC7131a f27229f;

    /* renamed from: g */
    public long f27230g = -9223372036854775807L;

    public MaskingMediaPeriod(AbstractC7134d0.C7135a aVar, DefaultAllocator nVar, long j) {
        this.f27224a = aVar;
        this.f27226c = nVar;
        this.f27225b = j;
    }

    /* renamed from: a */
    public void m220a(AbstractC7134d0.C7135a aVar) {
        long j = this.f27225b;
        long j2 = this.f27230g;
        if (j2 != -9223372036854775807L) {
            j = j2;
        }
        AbstractC7134d0 d0Var = this.f27227d;
        Objects.requireNonNull(d0Var);
        MediaPeriod o = d0Var.mo199o(aVar, this.f27226c, j);
        this.f27228e = o;
        if (this.f27229f != null) {
            o.mo210m(this, j);
        }
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: b */
    public boolean mo219b() {
        MediaPeriod b0Var = this.f27228e;
        return b0Var != null && b0Var.mo219b();
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: c */
    public long mo218c(long j, SeekParameters w1Var) {
        MediaPeriod b0Var = this.f27228e;
        int i = C6958m0.f26345a;
        return b0Var.mo218c(j, w1Var);
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: d */
    public long mo217d() {
        MediaPeriod b0Var = this.f27228e;
        int i = C6958m0.f26345a;
        return b0Var.mo217d();
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: e */
    public long mo216e() {
        MediaPeriod b0Var = this.f27228e;
        int i = C6958m0.f26345a;
        return b0Var.mo216e();
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: f */
    public boolean mo215f(long j) {
        MediaPeriod b0Var = this.f27228e;
        return b0Var != null && b0Var.mo215f(j);
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: h */
    public void mo214h(long j) {
        MediaPeriod b0Var = this.f27228e;
        int i = C6958m0.f26345a;
        b0Var.mo214h(j);
    }

    @Override // tencent.p804z5.MediaPeriod.AbstractC7131a
    /* renamed from: i */
    public void mo213i(MediaPeriod b0Var) {
        MediaPeriod.AbstractC7131a aVar = this.f27229f;
        int i = C6958m0.f26345a;
        aVar.mo213i(this);
    }

    @Override // tencent.p804z5.SequenceableLoader.AbstractC7160a
    /* renamed from: j */
    public void mo212j(MediaPeriod b0Var) {
        MediaPeriod.AbstractC7131a aVar = this.f27229f;
        int i = C6958m0.f26345a;
        aVar.mo212j(this);
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: l */
    public long mo211l() {
        MediaPeriod b0Var = this.f27228e;
        int i = C6958m0.f26345a;
        return b0Var.mo211l();
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: m */
    public void mo210m(MediaPeriod.AbstractC7131a aVar, long j) {
        this.f27229f = aVar;
        MediaPeriod b0Var = this.f27228e;
        if (b0Var != null) {
            long j2 = this.f27225b;
            long j3 = this.f27230g;
            if (j3 != -9223372036854775807L) {
                j2 = j3;
            }
            b0Var.mo210m(this, j2);
        }
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: n */
    public long mo209n(ExoTrackSelection[] gVarArr, boolean[] zArr, SampleStream[] l0VarArr, boolean[] zArr2, long j) {
        long j2;
        long j3 = this.f27230g;
        if (j3 == -9223372036854775807L || j != this.f27225b) {
            j2 = j;
        } else {
            this.f27230g = -9223372036854775807L;
            j2 = j3;
        }
        MediaPeriod b0Var = this.f27228e;
        int i = C6958m0.f26345a;
        return b0Var.mo209n(gVarArr, zArr, l0VarArr, zArr2, j2);
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: o */
    public TrackGroupArray mo208o() {
        MediaPeriod b0Var = this.f27228e;
        int i = C6958m0.f26345a;
        return b0Var.mo208o();
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: s */
    public void mo207s() {
        try {
            MediaPeriod b0Var = this.f27228e;
            if (b0Var != null) {
                b0Var.mo207s();
                return;
            }
            AbstractC7134d0 d0Var = this.f27227d;
            if (d0Var != null) {
                d0Var.mo201d();
            }
        } catch (IOException e) {
            throw e;
        }
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: t */
    public void mo206t(long j, boolean z) {
        MediaPeriod b0Var = this.f27228e;
        int i = C6958m0.f26345a;
        b0Var.mo206t(j, z);
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: u */
    public long mo205u(long j) {
        MediaPeriod b0Var = this.f27228e;
        int i = C6958m0.f26345a;
        return b0Var.mo205u(j);
    }
}
