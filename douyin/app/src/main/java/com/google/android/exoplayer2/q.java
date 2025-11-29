package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.x;
import com.google.android.exoplayer2.util.a;
import com.google.android.exoplayer2.util.m;
import java.io.IOException;

/* compiled from: NoSampleRenderer.java */
/* loaded from: classes.dex */
public abstract class q implements Renderer, v {
    private w o0;
    private int p0;
    private int q0;
    private x r0;
    private boolean s0;

    @Override // com.google.android.exoplayer2.v
    public int a(Format format) throws ExoPlaybackException {
        return 0;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void a(int i) {
        this.p0 = i;
    }

    @Override // com.google.android.exoplayer2.u.b
    public void a(int i, Object obj) throws ExoPlaybackException {
    }

    protected void a(long j, boolean z) throws ExoPlaybackException {
    }

    protected void a(boolean z) throws ExoPlaybackException {
    }

    protected void b(long j) throws ExoPlaybackException {
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean b() {
        return true;
    }

    protected final int c() {
        return this.p0;
    }

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.v
    public final int d() {
        return 5;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void e() {
        boolean z = true;
        if (this.q0 != 1) {
            z = false;
        }
        a.b(z);
        this.q0 = 0;
        this.r0 = null;
        this.s0 = false;
        n();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final boolean f() {
        return true;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void g() {
        this.s0 = true;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final int getState() {
        return this.q0;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final v h() {
        return this;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final x i() {
        return this.r0;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isReady() {
        return true;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void j() throws IOException {
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final boolean k() {
        return this.s0;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public m l() {
        return null;
    }

    @Override // com.google.android.exoplayer2.v
    public int m() throws ExoPlaybackException {
        return 0;
    }

    protected void n() {
    }

    protected void o() throws ExoPlaybackException {
    }

    protected void p() throws ExoPlaybackException {
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void start() throws ExoPlaybackException {
        boolean z = true;
        if (this.q0 != 1) {
            z = false;
        }
        a.b(z);
        this.q0 = 2;
        o();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void stop() throws ExoPlaybackException {
        a.b(this.q0 == 2);
        this.q0 = 1;
        p();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void a(w wVar, Format[] formatArr, x xVar, long j, boolean z, long j2) throws ExoPlaybackException {
        a.b(this.q0 == 0);
        this.o0 = wVar;
        this.q0 = 1;
        a(z);
        a(formatArr, xVar, j2);
        a(j, z);
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void a(Format[] formatArr, x xVar, long j) throws ExoPlaybackException {
        a.b(!this.s0);
        this.r0 = xVar;
        b(j);
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void a(long j) throws ExoPlaybackException {
        this.s0 = false;
        a(j, false);
    }

    protected final w a() {
        return this.o0;
    }
}
