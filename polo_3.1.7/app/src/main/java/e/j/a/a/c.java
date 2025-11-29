package e.j.a.a;

import android.support.annotation.Nullable;
import android.support.v7.widget.RecyclerView;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import e.j.a.a.k0.j;
import e.j.a.a.r0.d0;
import e.j.a.a.w0.e;
import e.j.a.a.w0.q;
import java.io.IOException;

/* compiled from: BaseRenderer.java */
/* loaded from: classes.dex */
public abstract class c implements a0, b0 {

    /* renamed from: b  reason: collision with root package name */
    public final int f8868b;

    /* renamed from: c  reason: collision with root package name */
    public c0 f8869c;

    /* renamed from: d  reason: collision with root package name */
    public int f8870d;

    /* renamed from: e  reason: collision with root package name */
    public int f8871e;

    /* renamed from: f  reason: collision with root package name */
    public d0 f8872f;

    /* renamed from: g  reason: collision with root package name */
    public Format[] f8873g;

    /* renamed from: h  reason: collision with root package name */
    public long f8874h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f8875i = true;
    public boolean j;

    public c(int i2) {
        this.f8868b = i2;
    }

    @Override // e.j.a.a.a0
    public /* synthetic */ void a(float f2) throws ExoPlaybackException {
        z.a(this, f2);
    }

    @Override // e.j.a.a.a0
    public final void a(int i2) {
        this.f8870d = i2;
    }

    @Override // e.j.a.a.y.b
    public void a(int i2, @Nullable Object obj) throws ExoPlaybackException {
    }

    public abstract void a(long j, boolean z) throws ExoPlaybackException;

    public void a(boolean z) throws ExoPlaybackException {
    }

    public void a(Format[] formatArr, long j) throws ExoPlaybackException {
    }

    public int b(long j) {
        return this.f8872f.d(j - this.f8874h);
    }

    @Override // e.j.a.a.a0
    public final void c() {
        boolean z = true;
        if (this.f8871e != 1) {
            z = false;
        }
        e.b(z);
        this.f8871e = 0;
        this.f8872f = null;
        this.f8873g = null;
        this.j = false;
        q();
    }

    @Override // e.j.a.a.a0
    public final boolean e() {
        return this.f8875i;
    }

    @Override // e.j.a.a.a0
    public final void f() {
        this.j = true;
    }

    @Override // e.j.a.a.a0
    public final b0 g() {
        return this;
    }

    @Override // e.j.a.a.a0
    public final int getState() {
        return this.f8871e;
    }

    @Override // e.j.a.a.a0, e.j.a.a.b0
    public final int getTrackType() {
        return this.f8868b;
    }

    @Override // e.j.a.a.a0
    public final d0 h() {
        return this.f8872f;
    }

    @Override // e.j.a.a.a0
    public final void i() throws IOException {
        this.f8872f.a();
    }

    @Override // e.j.a.a.a0
    public final boolean j() {
        return this.j;
    }

    @Override // e.j.a.a.a0
    public q k() {
        return null;
    }

    public int l() throws ExoPlaybackException {
        return 0;
    }

    public final c0 m() {
        return this.f8869c;
    }

    public final int n() {
        return this.f8870d;
    }

    public final Format[] o() {
        return this.f8873g;
    }

    public final boolean p() {
        return this.f8875i ? this.j : this.f8872f.isReady();
    }

    public abstract void q();

    public void r() throws ExoPlaybackException {
    }

    public void s() throws ExoPlaybackException {
    }

    @Override // e.j.a.a.a0
    public final void start() throws ExoPlaybackException {
        boolean z = true;
        if (this.f8871e != 1) {
            z = false;
        }
        e.b(z);
        this.f8871e = 2;
        r();
    }

    @Override // e.j.a.a.a0
    public final void stop() throws ExoPlaybackException {
        e.b(this.f8871e == 2);
        this.f8871e = 1;
        s();
    }

    @Override // e.j.a.a.a0
    public final void a(c0 c0Var, Format[] formatArr, d0 d0Var, long j, boolean z, long j2) throws ExoPlaybackException {
        e.b(this.f8871e == 0);
        this.f8869c = c0Var;
        this.f8871e = 1;
        a(z);
        a(formatArr, d0Var, j2);
        a(j, z);
    }

    @Override // e.j.a.a.a0
    public final void a(Format[] formatArr, d0 d0Var, long j) throws ExoPlaybackException {
        e.b(!this.j);
        this.f8872f = d0Var;
        this.f8875i = false;
        this.f8873g = formatArr;
        this.f8874h = j;
        a(formatArr, j);
    }

    @Override // e.j.a.a.a0
    public final void a(long j) throws ExoPlaybackException {
        this.j = false;
        this.f8875i = false;
        a(j, false);
    }

    public final int a(o oVar, e.j.a.a.j0.e eVar, boolean z) {
        int a2 = this.f8872f.a(oVar, eVar, z);
        if (a2 == -4) {
            if (eVar.d()) {
                this.f8875i = true;
                return this.j ? -4 : -3;
            }
            eVar.f9097e += this.f8874h;
        } else if (a2 == -5) {
            Format format = oVar.f9797a;
            long j = format.l;
            if (j != RecyclerView.FOREVER_NS) {
                oVar.f9797a = format.a(j + this.f8874h);
            }
        }
        return a2;
    }

    public static boolean a(@Nullable j<?> jVar, @Nullable DrmInitData drmInitData) {
        if (drmInitData == null) {
            return true;
        }
        if (jVar == null) {
            return false;
        }
        return jVar.a(drmInitData);
    }
}
