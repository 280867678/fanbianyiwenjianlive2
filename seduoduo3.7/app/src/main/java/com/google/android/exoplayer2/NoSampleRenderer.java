package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MediaClock;
import java.io.IOException;
import p013c.p017b.p018a.p019a.Renderer;
import p013c.p017b.p018a.p019a.RendererCapabilities;

/* loaded from: classes.dex */
public abstract class NoSampleRenderer implements Renderer, RendererCapabilities {

    /* renamed from: a */
    public RendererConfiguration f14162a;

    /* renamed from: b */
    public int f14163b;

    /* renamed from: c */
    public int f14164c;
    @Nullable

    /* renamed from: d */
    public SampleStream f14165d;

    /* renamed from: e */
    public boolean f14166e;

    /* renamed from: a */
    public void m30304a() {
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public /* synthetic */ void mo25187a(float f, float f2) throws ExoPlaybackException {
        Renderer.m36056a(this, f, f2);
    }

    @Override // com.google.android.exoplayer2.PlayerMessage.Target
    /* renamed from: a */
    public void mo25070a(int i, @Nullable Object obj) throws ExoPlaybackException {
    }

    /* renamed from: a */
    public void m30303a(long j, boolean z) throws ExoPlaybackException {
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public final void mo30252a(RendererConfiguration rendererConfiguration, Format[] formatArr, SampleStream sampleStream, long j, boolean z, boolean z2, long j2, long j3) throws ExoPlaybackException {
        Assertions.m25710b(this.f14164c == 0);
        this.f14162a = rendererConfiguration;
        this.f14164c = 1;
        m30302a(z);
        mo30251a(formatArr, sampleStream, j2, j3);
        m30303a(j, z);
    }

    /* renamed from: a */
    public void m30302a(boolean z) throws ExoPlaybackException {
    }

    /* renamed from: b */
    public void m30301b(long j) throws ExoPlaybackException {
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: b */
    public boolean mo25064b() {
        return true;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: c */
    public boolean mo25063c() {
        return true;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: d */
    public final void mo30250d() {
        boolean z = true;
        if (this.f14164c != 1) {
            z = false;
        }
        Assertions.m25710b(z);
        this.f14164c = 0;
        this.f14165d = null;
        this.f14166e = false;
        m30304a();
    }

    @Override // com.google.android.exoplayer2.Renderer
    @Nullable
    /* renamed from: e */
    public final SampleStream mo30249e() {
        return this.f14165d;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: f */
    public final boolean mo30248f() {
        return true;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: g */
    public final void mo30247g() {
        this.f14166e = true;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final int getState() {
        return this.f14164c;
    }

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities
    public final int getTrackType() {
        return 7;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: h */
    public final void mo30246h() throws IOException {
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: i */
    public final boolean mo30245i() {
        return this.f14166e;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: j */
    public final RendererCapabilities mo30244j() {
        return this;
    }

    /* renamed from: k */
    public void m30300k() {
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: l */
    public long mo30243l() {
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.Renderer
    @Nullable
    /* renamed from: m */
    public MediaClock mo26427m() {
        return null;
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: n */
    public int mo28574n() throws ExoPlaybackException {
        return 0;
    }

    /* renamed from: o */
    public void m30299o() throws ExoPlaybackException {
    }

    /* renamed from: p */
    public void m30298p() {
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void reset() {
        Assertions.m25710b(this.f14164c == 0);
        m30300k();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void setIndex(int i) {
        this.f14163b = i;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void start() throws ExoPlaybackException {
        boolean z = true;
        if (this.f14164c != 1) {
            z = false;
        }
        Assertions.m25710b(z);
        this.f14164c = 2;
        m30299o();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void stop() {
        Assertions.m25710b(this.f14164c == 2);
        this.f14164c = 1;
        m30298p();
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public final void mo30251a(Format[] formatArr, SampleStream sampleStream, long j, long j2) throws ExoPlaybackException {
        Assertions.m25710b(!this.f14166e);
        this.f14165d = sampleStream;
        m30301b(j2);
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public final void mo30253a(long j) throws ExoPlaybackException {
        this.f14166e = false;
        m30303a(j, false);
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: a */
    public int mo25067a(Format format) throws ExoPlaybackException {
        return RendererCapabilities.m36055a(0);
    }
}
