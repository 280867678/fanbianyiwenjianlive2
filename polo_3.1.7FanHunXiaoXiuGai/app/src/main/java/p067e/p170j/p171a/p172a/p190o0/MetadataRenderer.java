package p067e.p170j.p171a.p172a.p190o0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import java.util.Arrays;
import p067e.p170j.p171a.p172a.BaseRenderer;
import p067e.p170j.p171a.p172a.FormatHolder;
import p067e.p170j.p171a.p172a.p175j0.DecoderInputBuffer;
import p067e.p170j.p171a.p172a.p176k0.DrmSessionManager;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.o0.e */
/* loaded from: classes.dex */
public final class MetadataRenderer extends BaseRenderer implements Handler.Callback {

    /* renamed from: k */
    public final MetadataDecoderFactory f14820k;

    /* renamed from: l */
    public final MetadataOutput f14821l;
    @Nullable

    /* renamed from: m */
    public final Handler f14822m;

    /* renamed from: n */
    public final FormatHolder f14823n;

    /* renamed from: o */
    public final MetadataInputBuffer f14824o;

    /* renamed from: p */
    public final Metadata[] f14825p;

    /* renamed from: q */
    public final long[] f14826q;

    /* renamed from: r */
    public int f14827r;

    /* renamed from: s */
    public int f14828s;

    /* renamed from: t */
    public MetadataDecoder f14829t;

    /* renamed from: u */
    public boolean f14830u;

    public MetadataRenderer(MetadataOutput dVar, @Nullable Looper looper) {
        this(dVar, looper, MetadataDecoderFactory.f14818a);
    }

    @Override // p067e.p170j.p171a.p172a.RendererCapabilities
    /* renamed from: a */
    public int mo5976a(Format format) {
        if (this.f14820k.mo7759a(format)) {
            return BaseRenderer.m8823a((DrmSessionManager<?>) null, format.f3253k) ? 4 : 2;
        }
        return 0;
    }

    /* renamed from: b */
    public final void m7756b(Metadata metadata) {
        this.f14821l.onMetadata(metadata);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            m7756b((Metadata) message.obj);
            return true;
        }
        throw new IllegalStateException();
    }

    @Override // p067e.p170j.p171a.p172a.Renderer
    public boolean isReady() {
        return true;
    }

    @Override // p067e.p170j.p171a.p172a.BaseRenderer
    /* renamed from: q */
    public void mo5973q() {
        m7755t();
        this.f14829t = null;
    }

    /* renamed from: t */
    public final void m7755t() {
        Arrays.fill(this.f14825p, (Object) null);
        this.f14827r = 0;
        this.f14828s = 0;
    }

    public MetadataRenderer(MetadataOutput dVar, @Nullable Looper looper, MetadataDecoderFactory bVar) {
        super(4);
        Assertions.m6345a(dVar);
        this.f14821l = dVar;
        this.f14822m = looper == null ? null : C4643i0.m6271a(looper, (Handler.Callback) this);
        Assertions.m6345a(bVar);
        this.f14820k = bVar;
        this.f14823n = new FormatHolder();
        this.f14824o = new MetadataInputBuffer();
        this.f14825p = new Metadata[5];
        this.f14826q = new long[5];
    }

    @Override // p067e.p170j.p171a.p172a.BaseRenderer
    /* renamed from: a */
    public void mo5974a(Format[] formatArr, long j) throws ExoPlaybackException {
        this.f14829t = this.f14820k.mo7758b(formatArr[0]);
    }

    @Override // p067e.p170j.p171a.p172a.BaseRenderer
    /* renamed from: a */
    public void mo5977a(long j, boolean z) {
        m7755t();
        this.f14830u = false;
    }

    @Override // p067e.p170j.p171a.p172a.Renderer
    /* renamed from: a */
    public void mo5978a(long j, long j2) throws ExoPlaybackException {
        if (!this.f14830u && this.f14828s < 5) {
            this.f14824o.mo6962b();
            if (m8822a(this.f14823n, (DecoderInputBuffer) this.f14824o, false) == -4) {
                if (this.f14824o.m8521d()) {
                    this.f14830u = true;
                } else if (!this.f14824o.m8523c()) {
                    MetadataInputBuffer cVar = this.f14824o;
                    cVar.f14819g = this.f14823n.f14817a.f3254l;
                    cVar.m8510f();
                    int i = (this.f14827r + this.f14828s) % 5;
                    Metadata a = this.f14829t.mo7722a(this.f14824o);
                    if (a != null) {
                        this.f14825p[i] = a;
                        this.f14826q[i] = this.f14824o.f13669e;
                        this.f14828s++;
                    }
                }
            }
        }
        if (this.f14828s > 0) {
            long[] jArr = this.f14826q;
            int i2 = this.f14827r;
            if (jArr[i2] <= j) {
                m7757a(this.f14825p[i2]);
                Metadata[] metadataArr = this.f14825p;
                int i3 = this.f14827r;
                metadataArr[i3] = null;
                this.f14827r = (i3 + 1) % 5;
                this.f14828s--;
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.Renderer
    /* renamed from: a */
    public boolean mo5979a() {
        return this.f14830u;
    }

    /* renamed from: a */
    public final void m7757a(Metadata metadata) {
        Handler handler = this.f14822m;
        if (handler != null) {
            handler.obtainMessage(0, metadata).sendToTarget();
        } else {
            m7756b(metadata);
        }
    }
}
