package com.google.android.exoplayer2;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.drm.AbstractC6065d;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.p194c.C6033e;
import com.google.android.exoplayer2.source.AbstractC6588x;
import com.google.android.exoplayer2.util.AbstractC6827m;
import com.google.android.exoplayer2.util.C6808a;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.a */
/* loaded from: classes4.dex */
public abstract class AbstractC5943a implements AbstractC5951aa, AbstractC6884z {

    /* renamed from: n */
    private final int f17218n;

    /* renamed from: o */
    private C5952ab f17219o;

    /* renamed from: p */
    private int f17220p;

    /* renamed from: q */
    private int f17221q;

    /* renamed from: r */
    private AbstractC6588x f17222r;

    /* renamed from: s */
    private Format[] f17223s;

    /* renamed from: t */
    private long f17224t;

    /* renamed from: u */
    private boolean f17225u = true;

    /* renamed from: v */
    private boolean f17226v;

    @Override // com.google.android.exoplayer2.C6881y.AbstractC6883b
    /* renamed from: a */
    public void mo47359a(int i, Object obj) throws ExoPlaybackException {
    }

    /* renamed from: a */
    protected void mo47502a(long j, boolean z) throws ExoPlaybackException {
    }

    /* renamed from: a */
    protected void mo47484a(boolean z) throws ExoPlaybackException {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo47482a(Format[] formatArr, long j) throws ExoPlaybackException {
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: b */
    public final AbstractC5951aa mo47352b() {
        return this;
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: c */
    public AbstractC6827m mo47351c() {
        return null;
    }

    @Override // com.google.android.exoplayer2.AbstractC5951aa
    /* renamed from: m */
    public int mo48754m() throws ExoPlaybackException {
        return 0;
    }

    /* renamed from: p */
    protected void mo47468p() {
    }

    /* renamed from: s_ */
    protected void mo47467s_() throws ExoPlaybackException {
    }

    /* renamed from: t_ */
    protected void mo47466t_() throws ExoPlaybackException {
    }

    public AbstractC5943a(int i) {
        this.f17218n = i;
    }

    @Override // com.google.android.exoplayer2.AbstractC5951aa, com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: a */
    public final int mo47358a() {
        return this.f17218n;
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: a */
    public final void mo47357a(int i) {
        this.f17220p = i;
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: u_ */
    public final int mo47341u_() {
        return this.f17221q;
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: a */
    public final void mo47354a(C5952ab abVar, Format[] formatArr, AbstractC6588x xVar, long j, boolean z, long j2) throws ExoPlaybackException {
        C6808a.m47822b(this.f17221q == 0);
        this.f17219o = abVar;
        this.f17221q = 1;
        mo47484a(z);
        mo47353a(formatArr, xVar, j2);
        mo47502a(j, z);
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: v_ */
    public final void mo47340v_() throws ExoPlaybackException {
        boolean z = true;
        if (this.f17221q != 1) {
            z = false;
        }
        C6808a.m47822b(z);
        this.f17221q = 2;
        mo47467s_();
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: a */
    public final void mo47353a(Format[] formatArr, AbstractC6588x xVar, long j) throws ExoPlaybackException {
        C6808a.m47822b(!this.f17226v);
        this.f17222r = xVar;
        this.f17225u = false;
        this.f17223s = formatArr;
        this.f17224t = j;
        mo47482a(formatArr, j);
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: f */
    public final AbstractC6588x mo47350f() {
        return this.f17222r;
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: g */
    public final boolean mo47349g() {
        return this.f17225u;
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: h */
    public final void mo47348h() {
        this.f17226v = true;
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: i */
    public final boolean mo47347i() {
        return this.f17226v;
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: j */
    public final void mo47346j() throws IOException {
        this.f17222r.mo48772c();
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: a */
    public final void mo47356a(long j) throws ExoPlaybackException {
        this.f17226v = false;
        this.f17225u = false;
        mo47502a(j, false);
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: k */
    public final void mo47345k() throws ExoPlaybackException {
        C6808a.m47822b(this.f17221q == 2);
        this.f17221q = 1;
        mo47466t_();
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: l */
    public final void mo47344l() {
        boolean z = true;
        if (this.f17221q != 1) {
            z = false;
        }
        C6808a.m47822b(z);
        this.f17221q = 0;
        this.f17222r = null;
        this.f17223s = null;
        this.f17226v = false;
        mo47468p();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: q */
    public final Format[] m51111q() {
        return this.f17223s;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: r */
    public final C5952ab m51110r() {
        return this.f17219o;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: s */
    public final int m51109s() {
        return this.f17220p;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final int m51113a(C6300n nVar, C6033e eVar, boolean z) {
        int a = this.f17222r.mo48775a(nVar, eVar, z);
        if (a == -4) {
            if (eVar.m50779c()) {
                this.f17225u = true;
                return this.f17226v ? -4 : -3;
            }
            eVar.f17826f += this.f17224t;
        } else if (a == -5) {
            Format format = nVar.f19675a;
            if (format.f17203l != Long.MAX_VALUE) {
                nVar.f19675a = format.m51143a(format.f17203l + this.f17224t);
            }
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public int m51112b(long j) {
        return this.f17222r.mo48774a_(j - this.f17224t);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: t */
    public final boolean m51108t() {
        return this.f17225u ? this.f17226v : this.f17222r.mo48773b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static boolean m51114a(@AbstractC0209ag AbstractC6065d<?> dVar, @AbstractC0209ag DrmInitData drmInitData) {
        if (drmInitData == null) {
            return true;
        }
        if (dVar == null) {
            return false;
        }
        return dVar.mo50677a(drmInitData);
    }
}
