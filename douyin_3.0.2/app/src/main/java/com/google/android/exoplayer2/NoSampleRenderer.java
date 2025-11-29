package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MediaClock;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.s */
/* loaded from: classes.dex */
public abstract class NoSampleRenderer implements Renderer, RendererCapabilities {

    /* renamed from: n */
    private RendererConfiguration f15693n;

    /* renamed from: o */
    private int f15694o;

    /* renamed from: p */
    private int f15695p;

    /* renamed from: q */
    private SampleStream f15696q;

    /* renamed from: r */
    private boolean f15697r;

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: a */
    public final int mo19997a() {
        return 5;
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: a */
    public int mo19996a(Format format) throws ExoPlaybackException {
        return 0;
    }

    @Override // com.google.android.exoplayer2.PlayerMessage.AbstractC2520b
    /* renamed from: a */
    public void mo19998a(int i, Object obj) throws ExoPlaybackException {
    }

    /* renamed from: a */
    protected void m22269a(long j, boolean z) throws ExoPlaybackException {
    }

    /* renamed from: a */
    protected void m22267a(boolean z) throws ExoPlaybackException {
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: b */
    public final RendererCapabilities mo22265b() {
        return this;
    }

    /* renamed from: b */
    protected void m22264b(long j) throws ExoPlaybackException {
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: c */
    public MediaClock mo22263c() {
        return null;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: g */
    public final boolean mo22261g() {
        return true;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: j */
    public final void mo22256j() throws IOException {
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: m */
    public int mo19995m() throws ExoPlaybackException {
        return 0;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: n */
    public boolean mo20048n() {
        return true;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: o */
    public boolean mo21170o() {
        return true;
    }

    /* renamed from: p */
    protected void m22253p() throws ExoPlaybackException {
    }

    /* renamed from: q */
    protected void m22252q() throws ExoPlaybackException {
    }

    /* renamed from: r */
    protected void m22251r() {
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public final void mo22271a(int i) {
        this.f15694o = i;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: h_ */
    public final int mo22259h_() {
        return this.f15695p;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public final void mo22268a(RendererConfiguration yVar, Format[] formatArr, SampleStream xVar, long j, boolean z, long j2) throws ExoPlaybackException {
        Assertions.m20400b(this.f15695p == 0);
        this.f15693n = yVar;
        this.f15695p = 1;
        m22267a(z);
        mo22266a(formatArr, xVar, j2);
        m22269a(j, z);
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: i_ */
    public final void mo22257i_() throws ExoPlaybackException {
        boolean z = true;
        if (this.f15695p != 1) {
            z = false;
        }
        Assertions.m20400b(z);
        this.f15695p = 2;
        m22253p();
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public final void mo22266a(Format[] formatArr, SampleStream xVar, long j) throws ExoPlaybackException {
        Assertions.m20400b(!this.f15697r);
        this.f15696q = xVar;
        m22264b(j);
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: f */
    public final SampleStream mo22262f() {
        return this.f15696q;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: h */
    public final void mo22260h() {
        this.f15697r = true;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: i */
    public final boolean mo22258i() {
        return this.f15697r;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public final void mo22270a(long j) throws ExoPlaybackException {
        this.f15697r = false;
        m22269a(j, false);
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: k */
    public final void mo22255k() throws ExoPlaybackException {
        Assertions.m20400b(this.f15695p == 2);
        this.f15695p = 1;
        m22252q();
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: l */
    public final void mo22254l() {
        boolean z = true;
        if (this.f15695p != 1) {
            z = false;
        }
        Assertions.m20400b(z);
        this.f15695p = 0;
        this.f15696q = null;
        this.f15697r = false;
        m22251r();
    }

    /* renamed from: s */
    protected final RendererConfiguration m22250s() {
        return this.f15693n;
    }

    /* renamed from: t */
    protected final int m22249t() {
        return this.f15694o;
    }
}
