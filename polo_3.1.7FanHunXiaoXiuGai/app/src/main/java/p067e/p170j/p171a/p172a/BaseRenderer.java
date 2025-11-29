package p067e.p170j.p171a.p172a;

import android.support.annotation.Nullable;
import android.support.p004v7.widget.RecyclerView;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.io.IOException;
import p067e.p170j.p171a.p172a.p175j0.DecoderInputBuffer;
import p067e.p170j.p171a.p172a.p176k0.DrmSessionManager;
import p067e.p170j.p171a.p172a.p196r0.SampleStream;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.MediaClock;

/* renamed from: e.j.a.a.c */
/* loaded from: classes.dex */
public abstract class BaseRenderer implements Renderer, RendererCapabilities {

    /* renamed from: b */
    public final int f13349b;

    /* renamed from: c */
    public RendererConfiguration f13350c;

    /* renamed from: d */
    public int f13351d;

    /* renamed from: e */
    public int f13352e;

    /* renamed from: f */
    public SampleStream f13353f;

    /* renamed from: g */
    public Format[] f13354g;

    /* renamed from: h */
    public long f13355h;

    /* renamed from: i */
    public boolean f13356i = true;

    /* renamed from: j */
    public boolean f13357j;

    public BaseRenderer(int i) {
        this.f13349b = i;
    }

    @Override // p067e.p170j.p171a.p172a.Renderer
    /* renamed from: a */
    public /* synthetic */ void mo8827a(float f) throws ExoPlaybackException {
        C4669z.m5938a(this, f);
    }

    @Override // p067e.p170j.p171a.p172a.Renderer
    /* renamed from: a */
    public final void mo8826a(int i) {
        this.f13351d = i;
    }

    @Override // p067e.p170j.p171a.p172a.PlayerMessage.AbstractC4668b
    /* renamed from: a */
    public void mo5939a(int i, @Nullable Object obj) throws ExoPlaybackException {
    }

    /* renamed from: a */
    public abstract void mo5977a(long j, boolean z) throws ExoPlaybackException;

    /* renamed from: a */
    public void mo6035a(boolean z) throws ExoPlaybackException {
    }

    /* renamed from: a */
    public void mo5974a(Format[] formatArr, long j) throws ExoPlaybackException {
    }

    /* renamed from: b */
    public int m8820b(long j) {
        return this.f13353f.mo7056d(j - this.f13355h);
    }

    @Override // p067e.p170j.p171a.p172a.Renderer
    /* renamed from: c */
    public final void mo8819c() {
        boolean z = true;
        if (this.f13352e != 1) {
            z = false;
        }
        Assertions.m6341b(z);
        this.f13352e = 0;
        this.f13353f = null;
        this.f13354g = null;
        this.f13357j = false;
        mo5973q();
    }

    @Override // p067e.p170j.p171a.p172a.Renderer
    /* renamed from: e */
    public final boolean mo8818e() {
        return this.f13356i;
    }

    @Override // p067e.p170j.p171a.p172a.Renderer
    /* renamed from: f */
    public final void mo8817f() {
        this.f13357j = true;
    }

    @Override // p067e.p170j.p171a.p172a.Renderer
    /* renamed from: g */
    public final RendererCapabilities mo8816g() {
        return this;
    }

    @Override // p067e.p170j.p171a.p172a.Renderer
    public final int getState() {
        return this.f13352e;
    }

    @Override // p067e.p170j.p171a.p172a.Renderer, p067e.p170j.p171a.p172a.RendererCapabilities
    public final int getTrackType() {
        return this.f13349b;
    }

    @Override // p067e.p170j.p171a.p172a.Renderer
    /* renamed from: h */
    public final SampleStream mo8815h() {
        return this.f13353f;
    }

    @Override // p067e.p170j.p171a.p172a.Renderer
    /* renamed from: i */
    public final void mo8814i() throws IOException {
        this.f13353f.mo7059a();
    }

    @Override // p067e.p170j.p171a.p172a.Renderer
    /* renamed from: j */
    public final boolean mo8813j() {
        return this.f13357j;
    }

    @Override // p067e.p170j.p171a.p172a.Renderer
    /* renamed from: k */
    public MediaClock mo8576k() {
        return null;
    }

    /* renamed from: l */
    public int mo8812l() throws ExoPlaybackException {
        return 0;
    }

    /* renamed from: m */
    public final RendererConfiguration m8811m() {
        return this.f13350c;
    }

    /* renamed from: n */
    public final int m8810n() {
        return this.f13351d;
    }

    /* renamed from: o */
    public final Format[] m8809o() {
        return this.f13354g;
    }

    /* renamed from: p */
    public final boolean m8808p() {
        return this.f13356i ? this.f13357j : this.f13353f.isReady();
    }

    /* renamed from: q */
    public abstract void mo5973q();

    /* renamed from: r */
    public void mo6019r() throws ExoPlaybackException {
    }

    /* renamed from: s */
    public void mo6018s() throws ExoPlaybackException {
    }

    @Override // p067e.p170j.p171a.p172a.Renderer
    public final void start() throws ExoPlaybackException {
        boolean z = true;
        if (this.f13352e != 1) {
            z = false;
        }
        Assertions.m6341b(z);
        this.f13352e = 2;
        mo6019r();
    }

    @Override // p067e.p170j.p171a.p172a.Renderer
    public final void stop() throws ExoPlaybackException {
        Assertions.m6341b(this.f13352e == 2);
        this.f13352e = 1;
        mo6018s();
    }

    @Override // p067e.p170j.p171a.p172a.Renderer
    /* renamed from: a */
    public final void mo8824a(RendererConfiguration c0Var, Format[] formatArr, SampleStream d0Var, long j, boolean z, long j2) throws ExoPlaybackException {
        Assertions.m6341b(this.f13352e == 0);
        this.f13350c = c0Var;
        this.f13352e = 1;
        mo6035a(z);
        mo8821a(formatArr, d0Var, j2);
        mo5977a(j, z);
    }

    @Override // p067e.p170j.p171a.p172a.Renderer
    /* renamed from: a */
    public final void mo8821a(Format[] formatArr, SampleStream d0Var, long j) throws ExoPlaybackException {
        Assertions.m6341b(!this.f13357j);
        this.f13353f = d0Var;
        this.f13356i = false;
        this.f13354g = formatArr;
        this.f13355h = j;
        mo5974a(formatArr, j);
    }

    @Override // p067e.p170j.p171a.p172a.Renderer
    /* renamed from: a */
    public final void mo8825a(long j) throws ExoPlaybackException {
        this.f13357j = false;
        this.f13356i = false;
        mo5977a(j, false);
    }

    /* renamed from: a */
    public final int m8822a(FormatHolder oVar, DecoderInputBuffer eVar, boolean z) {
        int a = this.f13353f.mo7058a(oVar, eVar, z);
        if (a == -4) {
            if (eVar.m8521d()) {
                this.f13356i = true;
                return this.f13357j ? -4 : -3;
            }
            eVar.f13669e += this.f13355h;
        } else if (a == -5) {
            Format format = oVar.f14817a;
            long j = format.f3254l;
            if (j != RecyclerView.FOREVER_NS) {
                oVar.f14817a = format.m19272a(j + this.f13355h);
            }
        }
        return a;
    }

    /* renamed from: a */
    public static boolean m8823a(@Nullable DrmSessionManager<?> jVar, @Nullable DrmInitData drmInitData) {
        if (drmInitData == null) {
            return true;
        }
        if (jVar == null) {
            return false;
        }
        return jVar.mo8458a(drmInitData);
    }
}
