package com.google.android.exoplayer2.text;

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
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.i */
/* loaded from: classes.dex */
public final class TextRenderer extends BaseRenderer implements Handler.Callback {

    /* renamed from: n */
    private static final int f17359n = 0;

    /* renamed from: o */
    private static final int f17360o = 1;

    /* renamed from: p */
    private static final int f17361p = 2;

    /* renamed from: q */
    private static final int f17362q = 0;

    /* renamed from: A */
    private SubtitleInputBuffer f17363A;

    /* renamed from: B */
    private SubtitleOutputBuffer f17364B;

    /* renamed from: C */
    private SubtitleOutputBuffer f17365C;

    /* renamed from: D */
    private int f17366D;

    /* renamed from: r */
    private final Handler f17367r;

    /* renamed from: s */
    private final TextOutput f17368s;

    /* renamed from: t */
    private final SubtitleDecoderFactory f17369t;

    /* renamed from: u */
    private final FormatHolder f17370u;

    /* renamed from: v */
    private boolean f17371v;

    /* renamed from: w */
    private boolean f17372w;

    /* renamed from: x */
    private int f17373x;

    /* renamed from: y */
    private Format f17374y;

    /* renamed from: z */
    private SubtitleDecoder f17375z;

    /* compiled from: TextRenderer.java */
    @Deprecated
    /* renamed from: com.google.android.exoplayer2.text.i$a */
    /* loaded from: classes.dex */
    public interface AbstractC2419a extends TextOutput {
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: n */
    public boolean mo20048n() {
        return true;
    }

    public TextRenderer(TextOutput hVar, Looper looper) {
        this(hVar, looper, SubtitleDecoderFactory.f17322a);
    }

    public TextRenderer(TextOutput hVar, Looper looper, SubtitleDecoderFactory eVar) {
        super(3);
        this.f17368s = (TextOutput) Assertions.m20406a(hVar);
        this.f17367r = looper == null ? null : new Handler(looper, this);
        this.f17369t = eVar;
        this.f17370u = new FormatHolder();
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: a */
    public int mo19996a(Format format) {
        return this.f17369t.mo21187a(format) ? m23763a((DrmSessionManager<?>) null, format.f13190k) ? 4 : 2 : MimeTypes.m20245c(format.f13187h) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo20064a(Format[] formatArr, long j) throws ExoPlaybackException {
        this.f17374y = formatArr[0];
        if (this.f17375z != null) {
            this.f17373x = 1;
        } else {
            this.f17375z = this.f17369t.mo21186b(this.f17374y);
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    protected void mo20084a(long j, boolean z) {
        m21165y();
        this.f17371v = false;
        this.f17372w = false;
        if (this.f17373x != 0) {
            m21167w();
            return;
        }
        m21169u();
        this.f17375z.mo21235d();
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public void mo21173a(long j, long j2) throws ExoPlaybackException {
        boolean z;
        if (!this.f17372w) {
            if (this.f17365C == null) {
                this.f17375z.mo21194a(j);
                try {
                    this.f17365C = this.f17375z.mo21236c();
                } catch (SubtitleDecoderException e) {
                    throw ExoPlaybackException.createForRenderer(e, m23758s());
                }
            }
            if (mo22259h_() == 2) {
                if (this.f17364B != null) {
                    long x = m21166x();
                    z = false;
                    while (x <= j) {
                        this.f17366D++;
                        x = m21166x();
                        z = true;
                    }
                } else {
                    z = false;
                }
                SubtitleOutputBuffer gVar = this.f17365C;
                if (gVar != null) {
                    if (gVar.m23409c()) {
                        if (!z && m21166x() == Long.MAX_VALUE) {
                            if (this.f17373x == 2) {
                                m21167w();
                            } else {
                                m21169u();
                                this.f17372w = true;
                            }
                        }
                    } else if (this.f17365C.f13694a <= j) {
                        SubtitleOutputBuffer gVar2 = this.f17364B;
                        if (gVar2 != null) {
                            gVar2.mo21174e();
                        }
                        this.f17364B = this.f17365C;
                        this.f17365C = null;
                        this.f17366D = this.f17364B.mo21020a(j);
                        z = true;
                    }
                }
                if (z) {
                    m21172a(this.f17364B.mo21018b(j));
                }
                if (this.f17373x != 2) {
                    while (!this.f17371v) {
                        try {
                            if (this.f17363A == null) {
                                this.f17363A = this.f17375z.mo21238b();
                                if (this.f17363A == null) {
                                    return;
                                }
                            }
                            if (this.f17373x == 1) {
                                this.f17363A.m23410b_(4);
                                this.f17375z.mo21239a((SubtitleDecoder) this.f17363A);
                                this.f17363A = null;
                                this.f17373x = 2;
                                return;
                            }
                            int a = m23762a(this.f17370u, (DecoderInputBuffer) this.f17363A, false);
                            if (a == -4) {
                                if (this.f17363A.m23409c()) {
                                    this.f17371v = true;
                                } else {
                                    this.f17363A.f17329g = this.f17370u.f15307a.f13191l;
                                    this.f17363A.m23412h();
                                }
                                this.f17375z.mo21239a((SubtitleDecoder) this.f17363A);
                                this.f17363A = null;
                            } else if (a == -3) {
                                return;
                            }
                        } catch (SubtitleDecoderException e2) {
                            throw ExoPlaybackException.createForRenderer(e2, m23758s());
                        }
                    }
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: p */
    protected void mo20047p() {
        this.f17374y = null;
        m21165y();
        m21168v();
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: o */
    public boolean mo21170o() {
        return this.f17372w;
    }

    /* renamed from: u */
    private void m21169u() {
        this.f17363A = null;
        this.f17366D = -1;
        SubtitleOutputBuffer gVar = this.f17364B;
        if (gVar != null) {
            gVar.mo21174e();
            this.f17364B = null;
        }
        SubtitleOutputBuffer gVar2 = this.f17365C;
        if (gVar2 != null) {
            gVar2.mo21174e();
            this.f17365C = null;
        }
    }

    /* renamed from: v */
    private void m21168v() {
        m21169u();
        this.f17375z.mo21234e();
        this.f17375z = null;
        this.f17373x = 0;
    }

    /* renamed from: w */
    private void m21167w() {
        m21168v();
        this.f17375z = this.f17369t.mo21186b(this.f17374y);
    }

    /* renamed from: x */
    private long m21166x() {
        int i = this.f17366D;
        if (i == -1 || i >= this.f17364B.mo21019b()) {
            return Long.MAX_VALUE;
        }
        return this.f17364B.mo21021a(this.f17366D);
    }

    /* renamed from: a */
    private void m21172a(List<Cue> list) {
        Handler handler = this.f17367r;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            m21171b(list);
        }
    }

    /* renamed from: y */
    private void m21165y() {
        m21172a(Collections.emptyList());
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            m21171b((List) message.obj);
            return true;
        }
        throw new IllegalStateException();
    }

    /* renamed from: b */
    private void m21171b(List<Cue> list) {
        this.f17368s.mo20713a(list);
    }
}
