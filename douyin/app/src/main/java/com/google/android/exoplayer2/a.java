package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.d;
import com.google.android.exoplayer2.source.x;
import com.google.android.exoplayer2.util.m;
import java.io.IOException;

/* compiled from: BaseRenderer.java */
/* loaded from: classes.dex */
public abstract class a implements Renderer, v {
    private final int o0;
    private w p0;
    private int q0;
    private int r0;
    private x s0;
    private Format[] t0;
    private long u0;
    private boolean v0 = true;
    private boolean w0;

    public a(int i) {
        this.o0 = i;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void a(int i) {
        this.q0 = i;
    }

    @Override // com.google.android.exoplayer2.u.b
    public void a(int i, Object obj) throws ExoPlaybackException {
    }

    protected void a(long j, boolean z) throws ExoPlaybackException {
    }

    protected void a(boolean z) throws ExoPlaybackException {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(Format[] formatArr, long j) throws ExoPlaybackException {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int b(long j) {
        return this.s0.d(j - this.u0);
    }

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.v
    public final int d() {
        return this.o0;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void e() {
        boolean z = true;
        if (this.r0 != 1) {
            z = false;
        }
        com.google.android.exoplayer2.util.a.b(z);
        this.r0 = 0;
        this.s0 = null;
        this.t0 = null;
        this.w0 = false;
        r();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final boolean f() {
        return this.v0;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void g() {
        this.w0 = true;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final int getState() {
        return this.r0;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final v h() {
        return this;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final x i() {
        return this.s0;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void j() throws IOException {
        this.s0.a();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final boolean k() {
        return this.w0;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public m l() {
        return null;
    }

    @Override // com.google.android.exoplayer2.v
    public int m() throws ExoPlaybackException {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final w n() {
        return this.p0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int o() {
        return this.q0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Format[] p() {
        return this.t0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean q() {
        return this.v0 ? this.w0 : this.s0.isReady();
    }

    protected void r() {
    }

    protected void s() throws ExoPlaybackException {
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void start() throws ExoPlaybackException {
        boolean z = true;
        if (this.r0 != 1) {
            z = false;
        }
        com.google.android.exoplayer2.util.a.b(z);
        this.r0 = 2;
        s();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void stop() throws ExoPlaybackException {
        com.google.android.exoplayer2.util.a.b(this.r0 == 2);
        this.r0 = 1;
        t();
    }

    protected void t() throws ExoPlaybackException {
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void a(w wVar, Format[] formatArr, x xVar, long j, boolean z, long j2) throws ExoPlaybackException {
        com.google.android.exoplayer2.util.a.b(this.r0 == 0);
        this.p0 = wVar;
        this.r0 = 1;
        a(z);
        a(formatArr, xVar, j2);
        a(j, z);
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void a(Format[] formatArr, x xVar, long j) throws ExoPlaybackException {
        com.google.android.exoplayer2.util.a.b(!this.w0);
        this.s0 = xVar;
        this.v0 = false;
        this.t0 = formatArr;
        this.u0 = j;
        a(formatArr, j);
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void a(long j) throws ExoPlaybackException {
        this.w0 = false;
        this.v0 = false;
        a(j, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int a(l lVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
        int a2 = this.s0.a(lVar, decoderInputBuffer, z);
        if (a2 == -4) {
            if (decoderInputBuffer.g()) {
                this.v0 = true;
                return this.w0 ? -4 : -3;
            }
            decoderInputBuffer.r0 += this.u0;
        } else if (a2 == -5) {
            Format format = lVar.f4947a;
            long j = format.x0;
            if (j != Long.MAX_VALUE) {
                lVar.f4947a = format.a(j + this.u0);
            }
        }
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static boolean a(@Nullable d<?> dVar, @Nullable DrmInitData drmInitData) {
        if (drmInitData == null) {
            return true;
        }
        if (dVar == null) {
            return false;
        }
        return dVar.a(drmInitData);
    }
}
