package com.google.android.exoplayer2.metadata;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.AbstractC5943a;
import com.google.android.exoplayer2.C6300n;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.AbstractC6065d;
import com.google.android.exoplayer2.p194c.C6033e;
import com.google.android.exoplayer2.util.C6808a;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.metadata.e */
/* loaded from: classes4.dex */
public final class C6272e extends AbstractC5943a implements Handler.Callback {

    /* renamed from: n */
    private static final int f19550n = 0;

    /* renamed from: o */
    private static final int f19551o = 5;

    /* renamed from: p */
    private final AbstractC6268b f19552p;

    /* renamed from: q */
    private final AbstractC6271d f19553q;

    /* renamed from: r */
    private final Handler f19554r;

    /* renamed from: s */
    private final C6300n f19555s;

    /* renamed from: t */
    private final C6270c f19556t;

    /* renamed from: u */
    private final Metadata[] f19557u;

    /* renamed from: v */
    private final long[] f19558v;

    /* renamed from: w */
    private int f19559w;

    /* renamed from: x */
    private int f19560x;

    /* renamed from: y */
    private AbstractC6267a f19561y;

    /* renamed from: z */
    private boolean f19562z;

    @Deprecated
    /* renamed from: com.google.android.exoplayer2.metadata.e$a */
    /* loaded from: classes4.dex */
    public interface AbstractC6273a extends AbstractC6271d {
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: n */
    public boolean mo47343n() {
        return true;
    }

    public C6272e(AbstractC6271d dVar, Looper looper) {
        this(dVar, looper, AbstractC6268b.f19548a);
    }

    public C6272e(AbstractC6271d dVar, Looper looper, AbstractC6268b bVar) {
        super(4);
        this.f19553q = (AbstractC6271d) C6808a.m47828a(dVar);
        this.f19554r = looper == null ? null : new Handler(looper, this);
        this.f19552p = (AbstractC6268b) C6808a.m47828a(bVar);
        this.f19555s = new C6300n();
        this.f19556t = new C6270c();
        this.f19557u = new Metadata[5];
        this.f19558v = new long[5];
    }

    @Override // com.google.android.exoplayer2.AbstractC5951aa
    /* renamed from: a */
    public int mo48449a(Format format) {
        if (this.f19552p.mo49939a(format)) {
            return m51114a((AbstractC6065d<?>) null, format.f17202k) ? 4 : 2;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.AbstractC5943a
    /* renamed from: a */
    public void mo47482a(Format[] formatArr, long j) throws ExoPlaybackException {
        this.f19561y = this.f19552p.mo49938b(formatArr[0]);
    }

    @Override // com.google.android.exoplayer2.AbstractC5943a
    /* renamed from: a */
    protected void mo47502a(long j, boolean z) {
        m49935u();
        this.f19562z = false;
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: a */
    public void mo47355a(long j, long j2) throws ExoPlaybackException {
        if (!this.f19562z && this.f19560x < 5) {
            this.f19556t.mo48456a();
            if (m51113a(this.f19555s, (C6033e) this.f19556t, false) == -4) {
                if (this.f19556t.m50779c()) {
                    this.f19562z = true;
                } else if (!this.f19556t.m50774x_()) {
                    this.f19556t.f19549g = this.f19555s.f19675a.f17203l;
                    this.f19556t.m50760h();
                    try {
                        int i = (this.f19559w + this.f19560x) % 5;
                        this.f19557u[i] = this.f19561y.mo49851a(this.f19556t);
                        this.f19558v[i] = this.f19556t.f17826f;
                        this.f19560x++;
                    } catch (MetadataDecoderException e) {
                        throw ExoPlaybackException.createForRenderer(e, m51109s());
                    }
                }
            }
        }
        if (this.f19560x > 0) {
            long[] jArr = this.f19558v;
            int i2 = this.f19559w;
            if (jArr[i2] <= j) {
                m49937a(this.f19557u[i2]);
                Metadata[] metadataArr = this.f19557u;
                int i3 = this.f19559w;
                metadataArr[i3] = null;
                this.f19559w = (i3 + 1) % 5;
                this.f19560x--;
            }
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC5943a
    /* renamed from: p */
    protected void mo47468p() {
        m49935u();
        this.f19561y = null;
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: o */
    public boolean mo47342o() {
        return this.f19562z;
    }

    /* renamed from: a */
    private void m49937a(Metadata metadata) {
        Handler handler = this.f19554r;
        if (handler != null) {
            handler.obtainMessage(0, metadata).sendToTarget();
        } else {
            m49936b(metadata);
        }
    }

    /* renamed from: u */
    private void m49935u() {
        Arrays.fill(this.f19557u, (Object) null);
        this.f19559w = 0;
        this.f19560x = 0;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            m49936b((Metadata) message.obj);
            return true;
        }
        throw new IllegalStateException();
    }

    /* renamed from: b */
    private void m49936b(Metadata metadata) {
        this.f19553q.onMetadata(metadata);
    }
}
