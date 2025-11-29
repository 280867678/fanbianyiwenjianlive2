package com.google.android.exoplayer2.metadata;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.BaseRenderer;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.metadata.e */
/* loaded from: classes.dex */
public final class MetadataRenderer extends BaseRenderer implements Handler.Callback {

    /* renamed from: n */
    private static final int f15397n = 0;

    /* renamed from: o */
    private static final int f15398o = 5;

    /* renamed from: p */
    private final MetadataDecoderFactory f15399p;

    /* renamed from: q */
    private final MetadataOutput f15400q;

    /* renamed from: r */
    private final Handler f15401r;

    /* renamed from: s */
    private final FormatHolder f15402s;

    /* renamed from: t */
    private final MetadataInputBuffer f15403t;

    /* renamed from: u */
    private final Metadata[] f15404u;

    /* renamed from: v */
    private final long[] f15405v;

    /* renamed from: w */
    private int f15406w;

    /* renamed from: x */
    private int f15407x;

    /* renamed from: y */
    private MetadataDecoder f15408y;

    /* renamed from: z */
    private boolean f15409z;

    /* compiled from: MetadataRenderer.java */
    @Deprecated
    /* renamed from: com.google.android.exoplayer2.metadata.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC2222a extends MetadataOutput {
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: n */
    public boolean mo20048n() {
        return true;
    }

    public MetadataRenderer(MetadataOutput dVar, Looper looper) {
        this(dVar, looper, MetadataDecoderFactory.f15395a);
    }

    public MetadataRenderer(MetadataOutput dVar, Looper looper, MetadataDecoderFactory bVar) {
        super(4);
        this.f15400q = (MetadataOutput) Assertions.m20406a(dVar);
        this.f15401r = looper == null ? null : new Handler(looper, this);
        this.f15399p = (MetadataDecoderFactory) Assertions.m20406a(bVar);
        this.f15402s = new FormatHolder();
        this.f15403t = new MetadataInputBuffer();
        this.f15404u = new Metadata[5];
        this.f15405v = new long[5];
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: a */
    public int mo19996a(Format format) {
        if (this.f15399p.mo22538a(format)) {
            return m23763a((DrmSessionManager<?>) null, format.f13190k) ? 4 : 2;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo20064a(Format[] formatArr, long j) throws ExoPlaybackException {
        this.f15408y = this.f15399p.mo22537b(formatArr[0]);
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    protected void mo20084a(long j, boolean z) {
        m22534u();
        this.f15409z = false;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public void mo21173a(long j, long j2) throws ExoPlaybackException {
        if (!this.f15409z && this.f15407x < 5) {
            this.f15403t.mo21176a();
            if (m23762a(this.f15402s, (DecoderInputBuffer) this.f15403t, false) == -4) {
                if (this.f15403t.m23409c()) {
                    this.f15409z = true;
                } else if (!this.f15403t.m23405k_()) {
                    this.f15403t.f15396g = this.f15402s.f15307a.f13191l;
                    this.f15403t.m23412h();
                    try {
                        int i = (this.f15406w + this.f15407x) % 5;
                        this.f15404u[i] = this.f15408y.mo22450a(this.f15403t);
                        this.f15405v[i] = this.f15403t.f13670f;
                        this.f15407x++;
                    } catch (MetadataDecoderException e) {
                        throw ExoPlaybackException.createForRenderer(e, m23758s());
                    }
                }
            }
        }
        if (this.f15407x > 0) {
            long[] jArr = this.f15405v;
            int i2 = this.f15406w;
            if (jArr[i2] <= j) {
                m22536a(this.f15404u[i2]);
                Metadata[] metadataArr = this.f15404u;
                int i3 = this.f15406w;
                metadataArr[i3] = null;
                this.f15406w = (i3 + 1) % 5;
                this.f15407x--;
            }
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: p */
    protected void mo20047p() {
        m22534u();
        this.f15408y = null;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: o */
    public boolean mo21170o() {
        return this.f15409z;
    }

    /* renamed from: a */
    private void m22536a(Metadata metadata) {
        Handler handler = this.f15401r;
        if (handler != null) {
            handler.obtainMessage(0, metadata).sendToTarget();
        } else {
            m22535b(metadata);
        }
    }

    /* renamed from: u */
    private void m22534u() {
        Arrays.fill(this.f15404u, (Object) null);
        this.f15406w = 0;
        this.f15407x = 0;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            m22535b((Metadata) message.obj);
            return true;
        }
        throw new IllegalStateException();
    }

    /* renamed from: b */
    private void m22535b(Metadata metadata) {
        this.f15400q.mo424a(metadata);
    }
}
