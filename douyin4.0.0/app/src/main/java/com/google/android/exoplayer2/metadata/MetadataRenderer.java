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
    private static final int f17423n = 0;

    /* renamed from: o */
    private static final int f17424o = 5;

    /* renamed from: p */
    private final MetadataDecoderFactory f17425p;

    /* renamed from: q */
    private final MetadataOutput f17426q;

    /* renamed from: r */
    private final Handler f17427r;

    /* renamed from: s */
    private final FormatHolder f17428s;

    /* renamed from: t */
    private final MetadataInputBuffer f17429t;

    /* renamed from: u */
    private final Metadata[] f17430u;

    /* renamed from: v */
    private final long[] f17431v;

    /* renamed from: w */
    private int f17432w;

    /* renamed from: x */
    private int f17433x;

    /* renamed from: y */
    private MetadataDecoder f17434y;

    /* renamed from: z */
    private boolean f17435z;

    /* compiled from: MetadataRenderer.java */
    @Deprecated
    /* renamed from: com.google.android.exoplayer2.metadata.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC2584a extends MetadataOutput {
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: n */
    public boolean mo22633n() {
        return true;
    }

    public MetadataRenderer(MetadataOutput dVar, Looper looper) {
        this(dVar, looper, MetadataDecoderFactory.f17421a);
    }

    public MetadataRenderer(MetadataOutput dVar, Looper looper, MetadataDecoderFactory bVar) {
        super(4);
        this.f17426q = (MetadataOutput) Assertions.m22991a(dVar);
        this.f17427r = looper == null ? null : new Handler(looper, this);
        this.f17425p = (MetadataDecoderFactory) Assertions.m22991a(bVar);
        this.f17428s = new FormatHolder();
        this.f17429t = new MetadataInputBuffer();
        this.f17430u = new Metadata[5];
        this.f17431v = new long[5];
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: a */
    public int mo22581a(Format format) {
        if (this.f17425p.mo25123a(format)) {
            return m26348a((DrmSessionManager<?>) null, format.f15216k) ? 4 : 2;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo22649a(Format[] formatArr, long j) throws ExoPlaybackException {
        this.f17434y = this.f17425p.mo25122b(formatArr[0]);
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    protected void mo22669a(long j, boolean z) {
        m25119u();
        this.f17435z = false;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public void mo23758a(long j, long j2) throws ExoPlaybackException {
        if (!this.f17435z && this.f17433x < 5) {
            this.f17429t.mo23761a();
            if (m26347a(this.f17428s, (DecoderInputBuffer) this.f17429t, false) == -4) {
                if (this.f17429t.m25995c()) {
                    this.f17435z = true;
                } else if (!this.f17429t.m25990j_()) {
                    this.f17429t.f17422g = this.f17428s.f17333a.f15217l;
                    this.f17429t.m25997h();
                    try {
                        int i = (this.f17432w + this.f17433x) % 5;
                        this.f17430u[i] = this.f17434y.mo25035a(this.f17429t);
                        this.f17431v[i] = this.f17429t.f15696f;
                        this.f17433x++;
                    } catch (MetadataDecoderException e) {
                        throw ExoPlaybackException.createForRenderer(e, m26343s());
                    }
                }
            }
        }
        if (this.f17433x > 0) {
            long[] jArr = this.f17431v;
            int i2 = this.f17432w;
            if (jArr[i2] <= j) {
                m25121a(this.f17430u[i2]);
                Metadata[] metadataArr = this.f17430u;
                int i3 = this.f17432w;
                metadataArr[i3] = null;
                this.f17432w = (i3 + 1) % 5;
                this.f17433x--;
            }
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: p */
    protected void mo22632p() {
        m25119u();
        this.f17434y = null;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: o */
    public boolean mo23755o() {
        return this.f17435z;
    }

    /* renamed from: a */
    private void m25121a(Metadata metadata) {
        Handler handler = this.f17427r;
        if (handler != null) {
            handler.obtainMessage(0, metadata).sendToTarget();
        } else {
            m25120b(metadata);
        }
    }

    /* renamed from: u */
    private void m25119u() {
        Arrays.fill(this.f17430u, (Object) null);
        this.f17432w = 0;
        this.f17433x = 0;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            m25120b((Metadata) message.obj);
            return true;
        }
        throw new IllegalStateException();
    }

    /* renamed from: b */
    private void m25120b(Metadata metadata) {
        this.f17426q.mo424a(metadata);
    }
}
