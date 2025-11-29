package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MediaClock;
import java.io.IOException;
import p013c.p017b.p018a.p019a.Renderer;
import p013c.p017b.p018a.p019a.RendererCapabilities;

/* loaded from: classes.dex */
public abstract class BaseRenderer implements Renderer, RendererCapabilities {

    /* renamed from: a */
    public final int f13714a;
    @Nullable

    /* renamed from: c */
    public RendererConfiguration f13716c;

    /* renamed from: d */
    public int f13717d;

    /* renamed from: e */
    public int f13718e;
    @Nullable

    /* renamed from: f */
    public SampleStream f13719f;
    @Nullable

    /* renamed from: g */
    public Format[] f13720g;

    /* renamed from: h */
    public long f13721h;

    /* renamed from: i */
    public long f13722i;

    /* renamed from: k */
    public boolean f13724k;

    /* renamed from: l */
    public boolean f13725l;

    /* renamed from: b */
    public final FormatHolder f13715b = new FormatHolder();

    /* renamed from: j */
    public long f13723j = Long.MIN_VALUE;

    public BaseRenderer(int i) {
        this.f13714a = i;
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
    public void mo25068a(long j, boolean z) throws ExoPlaybackException {
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public final void mo30252a(RendererConfiguration rendererConfiguration, Format[] formatArr, SampleStream sampleStream, long j, boolean z, boolean z2, long j2, long j3) throws ExoPlaybackException {
        Assertions.m25710b(this.f13718e == 0);
        this.f13716c = rendererConfiguration;
        this.f13718e = 1;
        this.f13722i = j;
        mo25159a(z, z2);
        mo30251a(formatArr, sampleStream, j2, j3);
        mo25068a(j, z);
    }

    /* renamed from: a */
    public void mo25159a(boolean z, boolean z2) throws ExoPlaybackException {
    }

    /* renamed from: a */
    public void mo25065a(Format[] formatArr, long j, long j2) throws ExoPlaybackException {
    }

    /* renamed from: b */
    public int m30782b(long j) {
        SampleStream sampleStream = this.f13719f;
        Assertions.m25717a(sampleStream);
        return sampleStream.mo27155d(j - this.f13721h);
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: d */
    public final void mo30250d() {
        boolean z = true;
        if (this.f13718e != 1) {
            z = false;
        }
        Assertions.m25710b(z);
        this.f13715b.m30473a();
        this.f13718e = 0;
        this.f13719f = null;
        this.f13720g = null;
        this.f13724k = false;
        mo25062t();
    }

    @Override // com.google.android.exoplayer2.Renderer
    @Nullable
    /* renamed from: e */
    public final SampleStream mo30249e() {
        return this.f13719f;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: f */
    public final boolean mo30248f() {
        return this.f13723j == Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: g */
    public final void mo30247g() {
        this.f13724k = true;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final int getState() {
        return this.f13718e;
    }

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities
    public final int getTrackType() {
        return this.f13714a;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: h */
    public final void mo30246h() throws IOException {
        SampleStream sampleStream = this.f13719f;
        Assertions.m25717a(sampleStream);
        sampleStream.mo27158a();
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: i */
    public final boolean mo30245i() {
        return this.f13724k;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: j */
    public final RendererCapabilities mo30244j() {
        return this;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: l */
    public final long mo30243l() {
        return this.f13723j;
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
    public final RendererConfiguration m30781o() {
        RendererConfiguration rendererConfiguration = this.f13716c;
        Assertions.m25717a(rendererConfiguration);
        return rendererConfiguration;
    }

    /* renamed from: p */
    public final FormatHolder m30780p() {
        this.f13715b.m30473a();
        return this.f13715b;
    }

    /* renamed from: q */
    public final int m30779q() {
        return this.f13717d;
    }

    /* renamed from: r */
    public final Format[] m30778r() {
        Format[] formatArr = this.f13720g;
        Assertions.m25717a(formatArr);
        return formatArr;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void reset() {
        Assertions.m25710b(this.f13718e == 0);
        this.f13715b.m30473a();
        mo25129u();
    }

    /* renamed from: s */
    public final boolean m30777s() {
        if (mo30248f()) {
            return this.f13724k;
        }
        SampleStream sampleStream = this.f13719f;
        Assertions.m25717a(sampleStream);
        return sampleStream.mo27156b();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void setIndex(int i) {
        this.f13717d = i;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void start() throws ExoPlaybackException {
        boolean z = true;
        if (this.f13718e != 1) {
            z = false;
        }
        Assertions.m25710b(z);
        this.f13718e = 2;
        mo25128v();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void stop() {
        Assertions.m25710b(this.f13718e == 2);
        this.f13718e = 1;
        mo25127w();
    }

    /* renamed from: t */
    public void mo25062t() {
    }

    /* renamed from: u */
    public void mo25129u() {
    }

    /* renamed from: v */
    public void mo25128v() throws ExoPlaybackException {
    }

    /* renamed from: w */
    public void mo25127w() {
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public final void mo30251a(Format[] formatArr, SampleStream sampleStream, long j, long j2) throws ExoPlaybackException {
        Assertions.m25710b(!this.f13724k);
        this.f13719f = sampleStream;
        this.f13723j = j2;
        this.f13720g = formatArr;
        this.f13721h = j2;
        mo25065a(formatArr, j, j2);
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public final void mo30253a(long j) throws ExoPlaybackException {
        this.f13724k = false;
        this.f13722i = j;
        this.f13723j = j;
        mo25068a(j, false);
    }

    /* renamed from: a */
    public final ExoPlaybackException m30784a(Throwable th, @Nullable Format format) {
        return m30783a(th, format, false);
    }

    /* renamed from: a */
    public final ExoPlaybackException m30783a(Throwable th, @Nullable Format format, boolean z) {
        int i;
        if (format != null && !this.f13725l) {
            this.f13725l = true;
            try {
                i = RendererCapabilities.m36052c(mo25067a(format));
            } catch (ExoPlaybackException unused) {
            } finally {
                this.f13725l = false;
            }
            return ExoPlaybackException.m30723a(th, getName(), m30779q(), format, i, z);
        }
        i = 4;
        return ExoPlaybackException.m30723a(th, getName(), m30779q(), format, i, z);
    }

    /* renamed from: a */
    public final int m30785a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
        SampleStream sampleStream = this.f13719f;
        Assertions.m25717a(sampleStream);
        int a = sampleStream.mo27157a(formatHolder, decoderInputBuffer, i);
        if (a == -4) {
            if (decoderInputBuffer.m29593f()) {
                this.f13723j = Long.MIN_VALUE;
                return this.f13724k ? -4 : -3;
            }
            decoderInputBuffer.f14853e += this.f13721h;
            this.f13723j = Math.max(this.f13723j, decoderInputBuffer.f14853e);
        } else if (a == -5) {
            Format format = formatHolder.f13978b;
            Assertions.m25717a(format);
            Format format2 = format;
            if (format2.f13936p != Long.MAX_VALUE) {
                formatHolder.f13978b = format2.m30541a().m30528a(format2.f13936p + this.f13721h).m30531a();
            }
        }
        return a;
    }
}
