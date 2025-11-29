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
    private final int f15250n;

    /* renamed from: o */
    private RendererConfiguration f15251o;

    /* renamed from: p */
    private int f15252p;

    /* renamed from: q */
    private int f15253q;

    /* renamed from: r */
    private SampleStream f15254r;

    /* renamed from: s */
    private Format[] f15255s;

    /* renamed from: t */
    private long f15256t;

    /* renamed from: u */
    private boolean f15257u = true;

    /* renamed from: v */
    private boolean f15258v;

    @Override // com.google.android.exoplayer2.PlayerMessage.AbstractC2883b
    /* renamed from: a */
    public void mo22583a(int i, Object obj) throws ExoPlaybackException {
    }

    /* renamed from: a */
    protected void mo22669a(long j, boolean z) throws ExoPlaybackException {
    }

    /* renamed from: a */
    protected void mo22651a(boolean z) throws ExoPlaybackException {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo22649a(Format[] formatArr, long j) throws ExoPlaybackException {
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: b */
    public final RendererCapabilities mo24850b() {
        return this;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: c */
    public MediaClock mo24848c() {
        return null;
    }

    /* renamed from: e_ */
    protected void mo22635e_() throws ExoPlaybackException {
    }

    /* renamed from: f_ */
    protected void mo22634f_() throws ExoPlaybackException {
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: m */
    public int mo22580m() throws ExoPlaybackException {
        return 0;
    }

    /* renamed from: p */
    protected void mo22632p() {
    }

    public BaseRenderer(int i) {
        this.f15250n = i;
    }

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: a */
    public final int mo22582a() {
        return this.f15250n;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public final void mo24856a(int i) {
        this.f15252p = i;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: g_ */
    public final int mo24845g_() {
        return this.f15253q;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public final void mo24853a(RendererConfiguration yVar, Format[] formatArr, SampleStream xVar, long j, boolean z, long j2) throws ExoPlaybackException {
        Assertions.m22985b(this.f15253q == 0);
        this.f15251o = yVar;
        this.f15253q = 1;
        mo22651a(z);
        mo24851a(formatArr, xVar, j2);
        mo22669a(j, z);
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: h_ */
    public final void mo24843h_() throws ExoPlaybackException {
        boolean z = true;
        if (this.f15253q != 1) {
            z = false;
        }
        Assertions.m22985b(z);
        this.f15253q = 2;
        mo22635e_();
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public final void mo24851a(Format[] formatArr, SampleStream xVar, long j) throws ExoPlaybackException {
        Assertions.m22985b(!this.f15258v);
        this.f15254r = xVar;
        this.f15257u = false;
        this.f15255s = formatArr;
        this.f15256t = j;
        mo22649a(formatArr, j);
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: f */
    public final SampleStream mo24847f() {
        return this.f15254r;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: g */
    public final boolean mo24846g() {
        return this.f15257u;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: h */
    public final void mo24844h() {
        this.f15258v = true;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: i */
    public final boolean mo24842i() {
        return this.f15258v;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: j */
    public final void mo24841j() throws IOException {
        this.f15254r.mo23932c();
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public final void mo24855a(long j) throws ExoPlaybackException {
        this.f15258v = false;
        this.f15257u = false;
        mo22669a(j, false);
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: k */
    public final void mo24840k() throws ExoPlaybackException {
        Assertions.m22985b(this.f15253q == 2);
        this.f15253q = 1;
        mo22634f_();
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: l */
    public final void mo24839l() {
        boolean z = true;
        if (this.f15253q != 1) {
            z = false;
        }
        Assertions.m22985b(z);
        this.f15253q = 0;
        this.f15254r = null;
        this.f15255s = null;
        this.f15258v = false;
        mo22632p();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: q */
    public final Format[] m26345q() {
        return this.f15255s;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: r */
    public final RendererConfiguration m26344r() {
        return this.f15251o;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: s */
    public final int m26343s() {
        return this.f15252p;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final int m26347a(FormatHolder mVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
        int a = this.f15254r.mo23935a(mVar, decoderInputBuffer, z);
        if (a == -4) {
            if (decoderInputBuffer.m25995c()) {
                this.f15257u = true;
                return this.f15258v ? -4 : -3;
            }
            decoderInputBuffer.f15696f += this.f15256t;
        } else if (a == -5) {
            Format format = mVar.f17333a;
            if (format.f15217l != Long.MAX_VALUE) {
                mVar.f17333a = format.m26378a(format.f15217l + this.f15256t);
            }
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public int m26346b(long j) {
        return this.f15254r.mo23934a_(j - this.f15256t);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: t */
    public final boolean m26342t() {
        return this.f15257u ? this.f15258v : this.f15254r.mo23933b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static boolean m26348a(@Nullable DrmSessionManager<?> dVar, @Nullable DrmInitData drmInitData) {
        if (drmInitData == null) {
            return true;
        }
        if (dVar == null) {
            return false;
        }
        return dVar.mo25899a(drmInitData);
    }
}
