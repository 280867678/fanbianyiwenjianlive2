package com.google.android.exoplayer2.text;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.d;
import com.google.android.exoplayer2.l;
import com.google.android.exoplayer2.util.n;
import java.util.Collections;
import java.util.List;

/* compiled from: TextRenderer.java */
/* loaded from: classes.dex */
public final class i extends com.google.android.exoplayer2.a implements Handler.Callback {
    private static final int K0 = 0;
    private static final int L0 = 1;
    private static final int M0 = 2;
    private static final int N0 = 0;
    private final l A0;
    private boolean B0;
    private boolean C0;
    private int D0;
    private Format E0;
    private d F0;
    private f G0;
    private g H0;
    private g I0;
    private int J0;
    private final Handler x0;
    private final h y0;
    private final e z0;

    /* compiled from: TextRenderer.java */
    @Deprecated
    /* loaded from: classes.dex */
    public interface a extends h {
    }

    public i(h hVar, Looper looper) {
        this(hVar, looper, e.f5337a);
    }

    private void u() {
        b(Collections.emptyList());
    }

    private long v() {
        int i = this.J0;
        if (i == -1 || i >= this.H0.a()) {
            return Long.MAX_VALUE;
        }
        return this.H0.a(this.J0);
    }

    private void w() {
        this.G0 = null;
        this.J0 = -1;
        g gVar = this.H0;
        if (gVar != null) {
            gVar.i();
            this.H0 = null;
        }
        g gVar2 = this.I0;
        if (gVar2 != null) {
            gVar2.i();
            this.I0 = null;
        }
    }

    private void x() {
        w();
        this.F0.release();
        this.F0 = null;
        this.D0 = 0;
    }

    private void y() {
        x();
        this.F0 = this.z0.b(this.E0);
    }

    @Override // com.google.android.exoplayer2.v
    public int a(Format format) {
        return this.z0.a(format) ? com.google.android.exoplayer2.a.a((d<?>) null, format.w0) ? 4 : 2 : n.l(format.t0) ? 1 : 0;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean b() {
        return this.C0;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            a((List) message.obj);
            return true;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isReady() {
        return true;
    }

    @Override // com.google.android.exoplayer2.a
    protected void r() {
        this.E0 = null;
        u();
        x();
    }

    public i(h hVar, Looper looper, e eVar) {
        super(3);
        this.y0 = (h) com.google.android.exoplayer2.util.a.a(hVar);
        this.x0 = looper == null ? null : new Handler(looper, this);
        this.z0 = eVar;
        this.A0 = new l();
    }

    private void b(List<Cue> list) {
        Handler handler = this.x0;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            a(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.a
    public void a(Format[] formatArr, long j) throws ExoPlaybackException {
        this.E0 = formatArr[0];
        if (this.F0 != null) {
            this.D0 = 1;
        } else {
            this.F0 = this.z0.b(this.E0);
        }
    }

    @Override // com.google.android.exoplayer2.a
    protected void a(long j, boolean z) {
        u();
        this.B0 = false;
        this.C0 = false;
        if (this.D0 != 0) {
            y();
            return;
        }
        w();
        this.F0.flush();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public void a(long j, long j2) throws ExoPlaybackException {
        boolean z;
        if (!this.C0) {
            if (this.I0 == null) {
                this.F0.a(j);
                try {
                    this.I0 = this.F0.a();
                } catch (SubtitleDecoderException e) {
                    throw ExoPlaybackException.createForRenderer(e, o());
                }
            }
            if (getState() == 2) {
                if (this.H0 != null) {
                    long v = v();
                    z = false;
                    while (v <= j) {
                        this.J0++;
                        v = v();
                        z = true;
                    }
                } else {
                    z = false;
                }
                g gVar = this.I0;
                if (gVar != null) {
                    if (gVar.g()) {
                        if (!z && v() == Long.MAX_VALUE) {
                            if (this.D0 == 2) {
                                y();
                            } else {
                                w();
                                this.C0 = true;
                            }
                        }
                    } else if (this.I0.p0 <= j) {
                        g gVar2 = this.H0;
                        if (gVar2 != null) {
                            gVar2.i();
                        }
                        this.H0 = this.I0;
                        this.I0 = null;
                        this.J0 = this.H0.a(j);
                        z = true;
                    }
                }
                if (z) {
                    b(this.H0.b(j));
                }
                if (this.D0 != 2) {
                    while (!this.B0) {
                        try {
                            if (this.G0 == null) {
                                this.G0 = this.F0.b();
                                if (this.G0 == null) {
                                    return;
                                }
                            }
                            if (this.D0 == 1) {
                                this.G0.e(4);
                                this.F0.a((d) this.G0);
                                this.G0 = null;
                                this.D0 = 2;
                                return;
                            }
                            int a2 = a(this.A0, (DecoderInputBuffer) this.G0, false);
                            if (a2 == -4) {
                                if (this.G0.g()) {
                                    this.B0 = true;
                                } else {
                                    this.G0.w0 = this.A0.f4947a.x0;
                                    this.G0.i();
                                }
                                this.F0.a((d) this.G0);
                                this.G0 = null;
                            } else if (a2 == -3) {
                                return;
                            }
                        } catch (SubtitleDecoderException e2) {
                            throw ExoPlaybackException.createForRenderer(e2, o());
                        }
                    }
                }
            }
        }
    }

    private void a(List<Cue> list) {
        this.y0.a(list);
    }
}
