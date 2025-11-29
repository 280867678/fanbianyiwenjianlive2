package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MediaClock;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.a */
/* loaded from: classes.dex */
public abstract class BaseRenderer implements Renderer, RendererCapabilities {

    /* renamed from: n */
    private final int f13224n;

    /* renamed from: o */
    private RendererConfiguration f13225o;

    /* renamed from: p */
    private int f13226p;

    /* renamed from: q */
    private int f13227q;

    /* renamed from: r */
    private SampleStream f13228r;

    /* renamed from: s */
    private Format[] f13229s;

    /* renamed from: t */
    private long f13230t;

    /* renamed from: u */
    private boolean f13231u = true;

    /* renamed from: v */
    private boolean f13232v;

    @Override // com.google.android.exoplayer2.PlayerMessage.AbstractC2520b
    /* renamed from: a */
    public void mo19998a(int i, Object obj) throws ExoPlaybackException {
    }

    /* renamed from: a */
    protected void mo20084a(long j, boolean z) throws ExoPlaybackException {
    }

    /* renamed from: a */
    protected void mo20066a(boolean z) throws ExoPlaybackException {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo20064a(Format[] formatArr, long j) throws ExoPlaybackException {
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: b */
    public final RendererCapabilities mo22265b() {
        return this;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: c */
    public MediaClock mo22263c() {
        return null;
    }

    /* renamed from: f_ */
    protected void mo20050f_() throws ExoPlaybackException {
    }

    /* renamed from: g_ */
    protected void mo20049g_() throws ExoPlaybackException {
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: m */
    public int mo19995m() throws ExoPlaybackException {
        return 0;
    }

    /* renamed from: p */
    protected void mo20047p() {
    }

    public BaseRenderer(int i) {
        this.f13224n = i;
    }

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: a */
    public final int mo19997a() {
        return this.f13224n;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public final void mo22271a(int i) {
        this.f13226p = i;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: h_ */
    public final int mo22259h_() {
        return this.f13227q;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public final void mo22268a(RendererConfiguration yVar, Format[] formatArr, SampleStream xVar, long j, boolean z, long j2) throws ExoPlaybackException {
        Assertions.m20400b(this.f13227q == 0);
        this.f13225o = yVar;
        this.f13227q = 1;
        mo20066a(z);
        mo22266a(formatArr, xVar, j2);
        mo20084a(j, z);
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: i_ */
    public final void mo22257i_() throws ExoPlaybackException {
        boolean z = true;
        if (this.f13227q != 1) {
            z = false;
        }
        Assertions.m20400b(z);
        this.f13227q = 2;
        mo20050f_();
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public final void mo22266a(Format[] formatArr, SampleStream xVar, long j) throws ExoPlaybackException {
        Assertions.m20400b(!this.f13232v);
        this.f13228r = xVar;
        this.f13231u = false;
        this.f13229s = formatArr;
        this.f13230t = j;
        mo20064a(formatArr, j);
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: f */
    public final SampleStream mo22262f() {
        return this.f13228r;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: g */
    public final boolean mo22261g() {
        return this.f13231u;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: h */
    public final void mo22260h() {
        this.f13232v = true;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: i */
    public final boolean mo22258i() {
        return this.f13232v;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: j */
    public final void mo22256j() throws IOException {
        this.f13228r.mo21347c();
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public final void mo22270a(long j) throws ExoPlaybackException {
        this.f13232v = false;
        this.f13231u = false;
        mo20084a(j, false);
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: k */
    public final void mo22255k() throws ExoPlaybackException {
        Assertions.m20400b(this.f13227q == 2);
        this.f13227q = 1;
        mo20049g_();
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: l */
    public final void mo22254l() {
        boolean z = true;
        if (this.f13227q != 1) {
            z = false;
        }
        Assertions.m20400b(z);
        this.f13227q = 0;
        this.f13228r = null;
        this.f13229s = null;
        this.f13232v = false;
        mo20047p();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: q */
    public final Format[] m23760q() {
        return this.f13229s;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: r */
    public final RendererConfiguration m23759r() {
        return this.f13225o;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: s */
    public final int m23758s() {
        return this.f13226p;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final int m23762a(FormatHolder mVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
        int a = this.f13228r.mo21350a(mVar, decoderInputBuffer, z);
        if (a == -4) {
            if (decoderInputBuffer.m23409c()) {
                this.f13231u = true;
                return this.f13232v ? -4 : -3;
            }
            decoderInputBuffer.f13670f += this.f13230t;
        } else if (a == -5) {
            Format format = mVar.f15307a;
            if (format.f13191l != Long.MAX_VALUE) {
                mVar.f15307a = format.m23793a(format.f13191l + this.f13230t);
            }
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public int m23761b(long j) {
        return this.f13228r.mo21349a_(j - this.f13230t);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: t */
    public final boolean m23757t() {
        return this.f13231u ? this.f13232v : this.f13228r.mo21348b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static boolean m23763a(@Nullable DrmSessionManager<?> dVar, @Nullable DrmInitData drmInitData) {
        if (drmInitData == null) {
            return true;
        }
        if (dVar == null) {
            return false;
        }
        return dVar.mo23314a(drmInitData);
    }
}
