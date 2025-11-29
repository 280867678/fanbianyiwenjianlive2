package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MediaClock;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.s */
/* loaded from: classes.dex */
public abstract class NoSampleRenderer implements Renderer, RendererCapabilities {

    /* renamed from: n */
    private RendererConfiguration f17719n;

    /* renamed from: o */
    private int f17720o;

    /* renamed from: p */
    private int f17721p;

    /* renamed from: q */
    private SampleStream f17722q;

    /* renamed from: r */
    private boolean f17723r;

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: a */
    public final int mo22582a() {
        return 5;
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: a */
    public int mo22581a(Format format) throws ExoPlaybackException {
        return 0;
    }

    @Override // com.google.android.exoplayer2.PlayerMessage.AbstractC2883b
    /* renamed from: a */
    public void mo22583a(int i, Object obj) throws ExoPlaybackException {
    }

    /* renamed from: a */
    protected void m24854a(long j, boolean z) throws ExoPlaybackException {
    }

    /* renamed from: a */
    protected void m24852a(boolean z) throws ExoPlaybackException {
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: b */
    public final RendererCapabilities mo24850b() {
        return this;
    }

    /* renamed from: b */
    protected void m24849b(long j) throws ExoPlaybackException {
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: c */
    public MediaClock mo24848c() {
        return null;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: g */
    public final boolean mo24846g() {
        return true;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: j */
    public final void mo24841j() throws IOException {
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: m */
    public int mo22580m() throws ExoPlaybackException {
        return 0;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: n */
    public boolean mo22633n() {
        return true;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: o */
    public boolean mo23755o() {
        return true;
    }

    /* renamed from: p */
    protected void m24838p() throws ExoPlaybackException {
    }

    /* renamed from: q */
    protected void m24837q() throws ExoPlaybackException {
    }

    /* renamed from: r */
    protected void m24836r() {
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public final void mo24856a(int i) {
        this.f17720o = i;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: g_ */
    public final int mo24845g_() {
        return this.f17721p;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public final void mo24853a(RendererConfiguration yVar, Format[] formatArr, SampleStream xVar, long j, boolean z, long j2) throws ExoPlaybackException {
        Assertions.m22985b(this.f17721p == 0);
        this.f17719n = yVar;
        this.f17721p = 1;
        m24852a(z);
        mo24851a(formatArr, xVar, j2);
        m24854a(j, z);
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: h_ */
    public final void mo24843h_() throws ExoPlaybackException {
        boolean z = true;
        if (this.f17721p != 1) {
            z = false;
        }
        Assertions.m22985b(z);
        this.f17721p = 2;
        m24838p();
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public final void mo24851a(Format[] formatArr, SampleStream xVar, long j) throws ExoPlaybackException {
        Assertions.m22985b(!this.f17723r);
        this.f17722q = xVar;
        m24849b(j);
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: f */
    public final SampleStream mo24847f() {
        return this.f17722q;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: h */
    public final void mo24844h() {
        this.f17723r = true;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: i */
    public final boolean mo24842i() {
        return this.f17723r;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public final void mo24855a(long j) throws ExoPlaybackException {
        this.f17723r = false;
        m24854a(j, false);
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: k */
    public final void mo24840k() throws ExoPlaybackException {
        Assertions.m22985b(this.f17721p == 2);
        this.f17721p = 1;
        m24837q();
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: l */
    public final void mo24839l() {
        boolean z = true;
        if (this.f17721p != 1) {
            z = false;
        }
        Assertions.m22985b(z);
        this.f17721p = 0;
        this.f17722q = null;
        this.f17723r = false;
        m24836r();
    }

    /* renamed from: s */
    protected final RendererConfiguration m24835s() {
        return this.f17719n;
    }

    /* renamed from: t */
    protected final int m24834t() {
        return this.f17720o;
    }
}
