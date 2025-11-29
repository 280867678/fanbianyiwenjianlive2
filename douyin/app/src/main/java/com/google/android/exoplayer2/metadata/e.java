package com.google.android.exoplayer2.metadata;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.d;
import com.google.android.exoplayer2.l;
import java.util.Arrays;

/* compiled from: MetadataRenderer.java */
/* loaded from: classes.dex */
public final class e extends com.google.android.exoplayer2.a implements Handler.Callback {
    private static final int I0 = 0;
    private static final int J0 = 5;
    private final l A0;
    private final c B0;
    private final Metadata[] C0;
    private final long[] D0;
    private int E0;
    private int F0;
    private com.google.android.exoplayer2.metadata.a G0;
    private boolean H0;
    private final b x0;
    private final d y0;
    private final Handler z0;

    /* compiled from: MetadataRenderer.java */
    @Deprecated
    /* loaded from: classes.dex */
    public interface a extends d {
    }

    public e(d dVar, Looper looper) {
        this(dVar, looper, b.f4961a);
    }

    private void u() {
        Arrays.fill(this.C0, (Object) null);
        this.E0 = 0;
        this.F0 = 0;
    }

    @Override // com.google.android.exoplayer2.v
    public int a(Format format) {
        if (this.x0.a(format)) {
            return com.google.android.exoplayer2.a.a((d<?>) null, format.w0) ? 4 : 2;
        }
        return 0;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean b() {
        return this.H0;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            b((Metadata) message.obj);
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
        u();
        this.G0 = null;
    }

    public e(d dVar, Looper looper, b bVar) {
        super(4);
        this.y0 = (d) com.google.android.exoplayer2.util.a.a(dVar);
        this.z0 = looper == null ? null : new Handler(looper, this);
        this.x0 = (b) com.google.android.exoplayer2.util.a.a(bVar);
        this.A0 = new l();
        this.B0 = new c();
        this.C0 = new Metadata[5];
        this.D0 = new long[5];
    }

    private void b(Metadata metadata) {
        this.y0.a(metadata);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.a
    public void a(Format[] formatArr, long j) throws ExoPlaybackException {
        this.G0 = this.x0.b(formatArr[0]);
    }

    @Override // com.google.android.exoplayer2.a
    protected void a(long j, boolean z) {
        u();
        this.H0 = false;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public void a(long j, long j2) throws ExoPlaybackException {
        if (!this.H0 && this.F0 < 5) {
            this.B0.b();
            if (a(this.A0, (DecoderInputBuffer) this.B0, false) == -4) {
                if (this.B0.g()) {
                    this.H0 = true;
                } else if (!this.B0.f()) {
                    c cVar = this.B0;
                    cVar.w0 = this.A0.f4947a.x0;
                    cVar.i();
                    try {
                        int i = (this.E0 + this.F0) % 5;
                        this.C0[i] = this.G0.a(this.B0);
                        this.D0[i] = this.B0.r0;
                        this.F0++;
                    } catch (MetadataDecoderException e) {
                        throw ExoPlaybackException.createForRenderer(e, o());
                    }
                }
            }
        }
        if (this.F0 > 0) {
            long[] jArr = this.D0;
            int i2 = this.E0;
            if (jArr[i2] <= j) {
                a(this.C0[i2]);
                Metadata[] metadataArr = this.C0;
                int i3 = this.E0;
                metadataArr[i3] = null;
                this.E0 = (i3 + 1) % 5;
                this.F0--;
            }
        }
    }

    private void a(Metadata metadata) {
        Handler handler = this.z0;
        if (handler != null) {
            handler.obtainMessage(0, metadata).sendToTarget();
        } else {
            b(metadata);
        }
    }
}
