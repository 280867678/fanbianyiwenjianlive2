package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.AbstractC6588x;
import com.google.android.exoplayer2.util.AbstractC6827m;
import com.google.android.exoplayer2.util.C6808a;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.t */
/* loaded from: classes4.dex */
public abstract class AbstractC6594t implements AbstractC5951aa, AbstractC6884z {

    /* renamed from: n */
    private C5952ab f21089n;

    /* renamed from: o */
    private int f21090o;

    /* renamed from: p */
    private int f21091p;

    /* renamed from: q */
    private AbstractC6588x f21092q;

    /* renamed from: r */
    private boolean f21093r;

    @Override // com.google.android.exoplayer2.AbstractC5951aa, com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: a */
    public final int mo47358a() {
        return 5;
    }

    @Override // com.google.android.exoplayer2.AbstractC5951aa
    /* renamed from: a */
    public int mo48449a(Format format) throws ExoPlaybackException {
        return 0;
    }

    @Override // com.google.android.exoplayer2.C6881y.AbstractC6883b
    /* renamed from: a */
    public void mo47359a(int i, Object obj) throws ExoPlaybackException {
    }

    /* renamed from: a */
    protected void m48757a(long j, boolean z) throws ExoPlaybackException {
    }

    /* renamed from: a */
    protected void m48756a(boolean z) throws ExoPlaybackException {
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: b */
    public final AbstractC5951aa mo47352b() {
        return this;
    }

    /* renamed from: b */
    protected void m48755b(long j) throws ExoPlaybackException {
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: c */
    public AbstractC6827m mo47351c() {
        return null;
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: g */
    public final boolean mo47349g() {
        return true;
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: j */
    public final void mo47346j() throws IOException {
    }

    @Override // com.google.android.exoplayer2.AbstractC5951aa
    /* renamed from: m */
    public int mo48754m() throws ExoPlaybackException {
        return 0;
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: n */
    public boolean mo47343n() {
        return true;
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: o */
    public boolean mo47342o() {
        return true;
    }

    /* renamed from: p */
    protected void m48753p() throws ExoPlaybackException {
    }

    /* renamed from: q */
    protected void m48752q() throws ExoPlaybackException {
    }

    /* renamed from: r */
    protected void m48751r() {
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: a */
    public final void mo47357a(int i) {
        this.f21090o = i;
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: u_ */
    public final int mo47341u_() {
        return this.f21091p;
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: a */
    public final void mo47354a(C5952ab abVar, Format[] formatArr, AbstractC6588x xVar, long j, boolean z, long j2) throws ExoPlaybackException {
        C6808a.m47822b(this.f21091p == 0);
        this.f21089n = abVar;
        this.f21091p = 1;
        m48756a(z);
        mo47353a(formatArr, xVar, j2);
        m48757a(j, z);
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: v_ */
    public final void mo47340v_() throws ExoPlaybackException {
        boolean z = true;
        if (this.f21091p != 1) {
            z = false;
        }
        C6808a.m47822b(z);
        this.f21091p = 2;
        m48753p();
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: a */
    public final void mo47353a(Format[] formatArr, AbstractC6588x xVar, long j) throws ExoPlaybackException {
        C6808a.m47822b(!this.f21093r);
        this.f21092q = xVar;
        m48755b(j);
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: f */
    public final AbstractC6588x mo47350f() {
        return this.f21092q;
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: h */
    public final void mo47348h() {
        this.f21093r = true;
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: i */
    public final boolean mo47347i() {
        return this.f21093r;
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: a */
    public final void mo47356a(long j) throws ExoPlaybackException {
        this.f21093r = false;
        m48757a(j, false);
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: k */
    public final void mo47345k() throws ExoPlaybackException {
        C6808a.m47822b(this.f21091p == 2);
        this.f21091p = 1;
        m48752q();
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: l */
    public final void mo47344l() {
        boolean z = true;
        if (this.f21091p != 1) {
            z = false;
        }
        C6808a.m47822b(z);
        this.f21091p = 0;
        this.f21092q = null;
        this.f21093r = false;
        m48751r();
    }

    /* renamed from: s */
    protected final C5952ab m48750s() {
        return this.f21089n;
    }

    /* renamed from: t */
    protected final int m48749t() {
        return this.f21090o;
    }
}
