package e.j.a.a.s0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.Nullable;
import android.support.v7.widget.RecyclerView;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import e.j.a.a.c;
import e.j.a.a.k0.j;
import e.j.a.a.o;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.r;
import java.util.Collections;
import java.util.List;

/* compiled from: TextRenderer.java */
/* loaded from: classes.dex */
public final class k extends c implements Handler.Callback {
    @Nullable
    public final Handler k;
    public final j l;
    public final g m;
    public final o n;
    public boolean o;
    public boolean p;
    public int q;
    public Format r;
    public f s;
    public h t;
    public i u;
    public i v;
    public int w;

    public k(j jVar, @Nullable Looper looper) {
        this(jVar, looper, g.f10392a);
    }

    @Override // e.j.a.a.b0
    public int a(Format format) {
        return this.m.a(format) ? c.a((j<?>) null, format.k) ? 4 : 2 : r.k(format.f2379h) ? 1 : 0;
    }

    public final void b(List<b> list) {
        Handler handler = this.k;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            a(list);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            a((List) message.obj);
            return true;
        }
        throw new IllegalStateException();
    }

    @Override // e.j.a.a.a0
    public boolean isReady() {
        return true;
    }

    @Override // e.j.a.a.c
    public void q() {
        this.r = null;
        t();
        w();
    }

    public final void t() {
        b(Collections.emptyList());
    }

    public final long u() {
        int i2 = this.w;
        return (i2 == -1 || i2 >= this.u.a()) ? RecyclerView.FOREVER_NS : this.u.a(this.w);
    }

    public final void v() {
        this.t = null;
        this.w = -1;
        i iVar = this.u;
        if (iVar != null) {
            iVar.f();
            this.u = null;
        }
        i iVar2 = this.v;
        if (iVar2 != null) {
            iVar2.f();
            this.v = null;
        }
    }

    public final void w() {
        v();
        this.s.release();
        this.s = null;
        this.q = 0;
    }

    public final void x() {
        w();
        this.s = this.m.b(this.r);
    }

    public k(j jVar, @Nullable Looper looper, g gVar) {
        super(3);
        e.a(jVar);
        this.l = jVar;
        this.k = looper == null ? null : i0.a(looper, (Handler.Callback) this);
        this.m = gVar;
        this.n = new o();
    }

    @Override // e.j.a.a.c
    public void a(Format[] formatArr, long j) throws ExoPlaybackException {
        this.r = formatArr[0];
        if (this.s != null) {
            this.q = 1;
        } else {
            this.s = this.m.b(this.r);
        }
    }

    @Override // e.j.a.a.c
    public void a(long j, boolean z) {
        t();
        this.o = false;
        this.p = false;
        if (this.q != 0) {
            x();
            return;
        }
        v();
        this.s.flush();
    }

    @Override // e.j.a.a.a0
    public void a(long j, long j2) throws ExoPlaybackException {
        boolean z;
        if (!this.p) {
            if (this.v == null) {
                this.s.a(j);
                try {
                    this.v = this.s.a();
                } catch (SubtitleDecoderException e2) {
                    throw ExoPlaybackException.createForRenderer(e2, n());
                }
            }
            if (getState() == 2) {
                if (this.u != null) {
                    long u = u();
                    z = false;
                    while (u <= j) {
                        this.w++;
                        u = u();
                        z = true;
                    }
                } else {
                    z = false;
                }
                i iVar = this.v;
                if (iVar != null) {
                    if (iVar.d()) {
                        if (!z && u() == RecyclerView.FOREVER_NS) {
                            if (this.q == 2) {
                                x();
                            } else {
                                v();
                                this.p = true;
                            }
                        }
                    } else if (this.v.f9099c <= j) {
                        i iVar2 = this.u;
                        if (iVar2 != null) {
                            iVar2.f();
                        }
                        this.u = this.v;
                        this.v = null;
                        this.w = this.u.a(j);
                        z = true;
                    }
                }
                if (z) {
                    b(this.u.b(j));
                }
                if (this.q != 2) {
                    while (!this.o) {
                        try {
                            if (this.t == null) {
                                this.t = this.s.b();
                                if (this.t == null) {
                                    return;
                                }
                            }
                            if (this.q == 1) {
                                this.t.e(4);
                                this.s.a((f) this.t);
                                this.t = null;
                                this.q = 2;
                                return;
                            }
                            int a2 = a(this.n, (e.j.a.a.j0.e) this.t, false);
                            if (a2 == -4) {
                                if (this.t.d()) {
                                    this.o = true;
                                } else {
                                    this.t.f10393g = this.n.f9797a.l;
                                    this.t.f();
                                }
                                this.s.a((f) this.t);
                                this.t = null;
                            } else if (a2 == -3) {
                                return;
                            }
                        } catch (SubtitleDecoderException e3) {
                            throw ExoPlaybackException.createForRenderer(e3, n());
                        }
                    }
                }
            }
        }
    }

    @Override // e.j.a.a.a0
    public boolean a() {
        return this.p;
    }

    public final void a(List<b> list) {
        this.l.onCues(list);
    }
}
