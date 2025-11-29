package tencent.p679v4;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Objects;
import tencent.p679v4.Format;
import tencent.p681v6.C5817h0;
import tencent.p774y6.MediaClock;
import tencent.p803z4.DecoderInputBuffer;
import tencent.p804z5.SampleStream;

/* renamed from: tencent.v4.i0 */
/* loaded from: classes.dex */
public abstract class BaseRenderer implements Renderer, RendererCapabilities {

    /* renamed from: a */
    public final int f21877a;

    /* renamed from: c */
    public RendererConfiguration f21879c;

    /* renamed from: d */
    public int f21880d;

    /* renamed from: e */
    public int f21881e;

    /* renamed from: f */
    public SampleStream f21882f;

    /* renamed from: g */
    public Format[] f21883g;

    /* renamed from: h */
    public long f21884h;

    /* renamed from: j */
    public boolean f21886j;

    /* renamed from: k */
    public boolean f21887k;

    /* renamed from: b */
    public final FormatHolder f21878b = new FormatHolder();

    /* renamed from: i */
    public long f21885i = Long.MIN_VALUE;

    public BaseRenderer(int i) {
        this.f21877a = i;
    }

    /* renamed from: A */
    public final FormatHolder m2804A() {
        this.f21878b.m2573a();
        return this.f21878b;
    }

    /* renamed from: B */
    public abstract void mo176B();

    /* renamed from: C */
    public void mo175C(boolean z, boolean z2) {
    }

    /* renamed from: D */
    public abstract void mo174D(long j, boolean z);

    /* renamed from: E */
    public void mo172E() {
    }

    /* renamed from: F */
    public void mo170F() {
    }

    /* renamed from: G */
    public void mo168G() {
    }

    /* renamed from: H */
    public abstract void mo2803H(Format[] y0VarArr, long j, long j2);

    /* renamed from: I */
    public final int m2802I(FormatHolder z0Var, DecoderInputBuffer fVar, int i) {
        SampleStream l0Var = this.f21882f;
        Objects.requireNonNull(l0Var);
        int i2 = l0Var.mo232i(z0Var, fVar, i);
        if (i2 == -4) {
            if (fVar.m377l()) {
                this.f21885i = Long.MIN_VALUE;
                return this.f21886j ? -4 : -3;
            }
            long j = fVar.f26957e + this.f21884h;
            fVar.f26957e = j;
            this.f21885i = Math.max(this.f21885i, j);
        } else if (i2 == -5) {
            Format y0Var = z0Var.f22260b;
            Objects.requireNonNull(y0Var);
            if (y0Var.f22209p != RecyclerView.FOREVER_NS) {
                Format.C5784b a = y0Var.m2584a();
                a.f22238o = y0Var.f22209p + this.f21884h;
                z0Var.f22260b = a.m2579a();
            }
        }
        return i2;
    }

    @Override // tencent.p679v4.Renderer
    /* renamed from: e */
    public final void mo2746e() {
        boolean z = true;
        if (this.f21881e != 1) {
            z = false;
        }
        C5817h0.m2426r(z);
        this.f21878b.m2573a();
        this.f21881e = 0;
        this.f21882f = null;
        this.f21883g = null;
        this.f21886j = false;
        mo176B();
    }

    @Override // tencent.p679v4.Renderer
    public final int getState() {
        return this.f21881e;
    }

    @Override // tencent.p679v4.Renderer
    public final int getTrackType() {
        return this.f21877a;
    }

    @Override // tencent.p679v4.Renderer
    /* renamed from: h */
    public final void mo2745h(int i) {
        this.f21880d = i;
    }

    @Override // tencent.p679v4.Renderer
    /* renamed from: i */
    public final boolean mo2744i() {
        return this.f21885i == Long.MIN_VALUE;
    }

    @Override // tencent.p679v4.Renderer
    /* renamed from: j */
    public final void mo2743j(RendererConfiguration u1Var, Format[] y0VarArr, SampleStream l0Var, long j, boolean z, boolean z2, long j2, long j3) {
        C5817h0.m2426r(this.f21881e == 0);
        this.f21879c = u1Var;
        this.f21881e = 1;
        mo175C(z, z2);
        mo2740o(y0VarArr, l0Var, j2, j3);
        mo174D(j, z);
    }

    /* renamed from: k */
    public int mo2715k() {
        return 0;
    }

    @Override // tencent.p679v4.PlayerMessage.AbstractC5758b
    /* renamed from: m */
    public void mo135m(int i, Object obj) {
    }

    @Override // tencent.p679v4.Renderer
    /* renamed from: n */
    public final SampleStream mo2741n() {
        return this.f21882f;
    }

    @Override // tencent.p679v4.Renderer
    /* renamed from: o */
    public final void mo2740o(Format[] y0VarArr, SampleStream l0Var, long j, long j2) {
        C5817h0.m2426r(!this.f21886j);
        this.f21882f = l0Var;
        this.f21885i = j2;
        this.f21883g = y0VarArr;
        this.f21884h = j2;
        mo2803H(y0VarArr, j, j2);
    }

    @Override // tencent.p679v4.Renderer
    /* renamed from: p */
    public final void mo2739p() {
        this.f21886j = true;
    }

    @Override // tencent.p679v4.Renderer
    /* renamed from: q */
    public final void mo2738q() {
        SampleStream l0Var = this.f21882f;
        Objects.requireNonNull(l0Var);
        l0Var.mo234a();
    }

    @Override // tencent.p679v4.Renderer
    /* renamed from: r */
    public final long mo2737r() {
        return this.f21885i;
    }

    @Override // tencent.p679v4.Renderer
    public final void reset() {
        C5817h0.m2426r(this.f21881e == 0);
        this.f21878b.m2573a();
        mo172E();
    }

    @Override // tencent.p679v4.Renderer
    /* renamed from: s */
    public final void mo2736s(long j) {
        this.f21886j = false;
        this.f21885i = j;
        mo174D(j, false);
    }

    @Override // tencent.p679v4.Renderer
    public final void start() {
        boolean z = true;
        if (this.f21881e != 1) {
            z = false;
        }
        C5817h0.m2426r(z);
        this.f21881e = 2;
        mo170F();
    }

    @Override // tencent.p679v4.Renderer
    public final void stop() {
        C5817h0.m2426r(this.f21881e == 2);
        this.f21881e = 1;
        mo168G();
    }

    @Override // tencent.p679v4.Renderer
    /* renamed from: t */
    public final boolean mo2735t() {
        return this.f21886j;
    }

    @Override // tencent.p679v4.Renderer
    /* renamed from: u */
    public MediaClock mo1455u() {
        return null;
    }

    @Override // tencent.p679v4.Renderer
    /* renamed from: v */
    public final RendererCapabilities mo2734v() {
        return this;
    }

    /* renamed from: y */
    public final ExoPlaybackException m2801y(Throwable th, Format y0Var) {
        return m2800z(th, y0Var, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0027  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final tencent.p679v4.ExoPlaybackException m2800z(java.lang.Throwable r13, tencent.p679v4.Format r14, boolean r15) {
        /*
            r12 = this;
            r0 = 4
            if (r14 == 0) goto L1a
            boolean r1 = r12.f21887k
            if (r1 != 0) goto L1a
            r1 = 1
            r12.f21887k = r1
            r1 = 0
            int r2 = r12.mo2716c(r14)     // Catch: java.lang.Throwable -> L14 tencent.p679v4.ExoPlaybackException -> L18
            r2 = r2 & 7
            r12.f21887k = r1
            goto L1b
        L14:
            r13 = move-exception
            r12.f21887k = r1
            throw r13
        L18:
            r12.f21887k = r1
        L1a:
            r2 = r0
        L1b:
            java.lang.String r7 = r12.mo143f()
            int r8 = r12.f21880d
            tencent.v4.r0 r1 = new tencent.v4.r0
            if (r14 != 0) goto L27
            r10 = r0
            goto L28
        L27:
            r10 = r2
        L28:
            r4 = 1
            r6 = 0
            r3 = r1
            r5 = r13
            r9 = r14
            r11 = r15
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p679v4.BaseRenderer.m2800z(java.lang.Throwable, tencent.v4.y0, boolean):tencent.v4.r0");
    }
}
