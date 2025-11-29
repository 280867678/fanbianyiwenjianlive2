package e.j.a.a.o0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import e.j.a.a.c;
import e.j.a.a.k0.j;
import e.j.a.a.o;
import e.j.a.a.w0.i0;
import java.util.Arrays;

/* compiled from: MetadataRenderer.java */
/* loaded from: classes.dex */
public final class e extends c implements Handler.Callback {
    public final b k;
    public final d l;
    @Nullable
    public final Handler m;
    public final o n;
    public final c o;
    public final Metadata[] p;
    public final long[] q;
    public int r;
    public int s;
    public a t;
    public boolean u;

    public e(d dVar, @Nullable Looper looper) {
        this(dVar, looper, b.f9798a);
    }

    @Override // e.j.a.a.b0
    public int a(Format format) {
        if (this.k.a(format)) {
            return c.a((j<?>) null, format.k) ? 4 : 2;
        }
        return 0;
    }

    public final void b(Metadata metadata) {
        this.l.onMetadata(metadata);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            b((Metadata) message.obj);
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
        t();
        this.t = null;
    }

    public final void t() {
        Arrays.fill(this.p, (Object) null);
        this.r = 0;
        this.s = 0;
    }

    public e(d dVar, @Nullable Looper looper, b bVar) {
        super(4);
        e.j.a.a.w0.e.a(dVar);
        this.l = dVar;
        this.m = looper == null ? null : i0.a(looper, (Handler.Callback) this);
        e.j.a.a.w0.e.a(bVar);
        this.k = bVar;
        this.n = new o();
        this.o = new c();
        this.p = new Metadata[5];
        this.q = new long[5];
    }

    @Override // e.j.a.a.c
    public void a(Format[] formatArr, long j) throws ExoPlaybackException {
        this.t = this.k.b(formatArr[0]);
    }

    @Override // e.j.a.a.c
    public void a(long j, boolean z) {
        t();
        this.u = false;
    }

    @Override // e.j.a.a.a0
    public void a(long j, long j2) throws ExoPlaybackException {
        if (!this.u && this.s < 5) {
            this.o.b();
            if (a(this.n, (e.j.a.a.j0.e) this.o, false) == -4) {
                if (this.o.d()) {
                    this.u = true;
                } else if (!this.o.c()) {
                    c cVar = this.o;
                    cVar.f9799g = this.n.f9797a.l;
                    cVar.f();
                    int i2 = (this.r + this.s) % 5;
                    Metadata a2 = this.t.a(this.o);
                    if (a2 != null) {
                        this.p[i2] = a2;
                        this.q[i2] = this.o.f9097e;
                        this.s++;
                    }
                }
            }
        }
        if (this.s > 0) {
            long[] jArr = this.q;
            int i3 = this.r;
            if (jArr[i3] <= j) {
                a(this.p[i3]);
                Metadata[] metadataArr = this.p;
                int i4 = this.r;
                metadataArr[i4] = null;
                this.r = (i4 + 1) % 5;
                this.s--;
            }
        }
    }

    @Override // e.j.a.a.a0
    public boolean a() {
        return this.u;
    }

    public final void a(Metadata metadata) {
        Handler handler = this.m;
        if (handler != null) {
            handler.obtainMessage(0, metadata).sendToTarget();
        } else {
            b(metadata);
        }
    }
}
