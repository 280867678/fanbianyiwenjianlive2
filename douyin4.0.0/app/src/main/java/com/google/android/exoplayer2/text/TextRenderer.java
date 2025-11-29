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
    private static final int f19385n = 0;

    /* renamed from: o */
    private static final int f19386o = 1;

    /* renamed from: p */
    private static final int f19387p = 2;

    /* renamed from: q */
    private static final int f19388q = 0;

    /* renamed from: A */
    private SubtitleInputBuffer f19389A;

    /* renamed from: B */
    private SubtitleOutputBuffer f19390B;

    /* renamed from: C */
    private SubtitleOutputBuffer f19391C;

    /* renamed from: D */
    private int f19392D;

    /* renamed from: r */
    private final Handler f19393r;

    /* renamed from: s */
    private final TextOutput f19394s;

    /* renamed from: t */
    private final SubtitleDecoderFactory f19395t;

    /* renamed from: u */
    private final FormatHolder f19396u;

    /* renamed from: v */
    private boolean f19397v;

    /* renamed from: w */
    private boolean f19398w;

    /* renamed from: x */
    private int f19399x;

    /* renamed from: y */
    private Format f19400y;

    /* renamed from: z */
    private SubtitleDecoder f19401z;

    /* compiled from: TextRenderer.java */
    @Deprecated
    /* renamed from: com.google.android.exoplayer2.text.i$a */
    /* loaded from: classes.dex */
    public interface AbstractC2781a extends TextOutput {
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: n */
    public boolean mo22633n() {
        return true;
    }

    public TextRenderer(TextOutput hVar, Looper looper) {
        this(hVar, looper, SubtitleDecoderFactory.f19348a);
    }

    public TextRenderer(TextOutput hVar, Looper looper, SubtitleDecoderFactory eVar) {
        super(3);
        this.f19394s = (TextOutput) Assertions.m22991a(hVar);
        this.f19393r = looper == null ? null : new Handler(looper, this);
        this.f19395t = eVar;
        this.f19396u = new FormatHolder();
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: a */
    public int mo22581a(Format format) {
        return this.f19395t.mo23772a(format) ? m26348a((DrmSessionManager<?>) null, format.f15216k) ? 4 : 2 : MimeTypes.m22830c(format.f15213h) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo22649a(Format[] formatArr, long j) throws ExoPlaybackException {
        this.f19400y = formatArr[0];
        if (this.f19401z != null) {
            this.f19399x = 1;
        } else {
            this.f19401z = this.f19395t.mo23771b(this.f19400y);
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    protected void mo22669a(long j, boolean z) {
        m23750y();
        this.f19397v = false;
        this.f19398w = false;
        if (this.f19399x != 0) {
            m23752w();
            return;
        }
        m23754u();
        this.f19401z.mo23820d();
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public void mo23758a(long j, long j2) throws ExoPlaybackException {
        boolean z;
        if (!this.f19398w) {
            if (this.f19391C == null) {
                this.f19401z.mo23779a(j);
                try {
                    this.f19391C = this.f19401z.mo23821c();
                } catch (SubtitleDecoderException e) {
                    throw ExoPlaybackException.createForRenderer(e, m26343s());
                }
            }
            if (mo24845g_() == 2) {
                if (this.f19390B != null) {
                    long x = m23751x();
                    z = false;
                    while (x <= j) {
                        this.f19392D++;
                        x = m23751x();
                        z = true;
                    }
                } else {
                    z = false;
                }
                SubtitleOutputBuffer gVar = this.f19391C;
                if (gVar != null) {
                    if (gVar.m25995c()) {
                        if (!z && m23751x() == Long.MAX_VALUE) {
                            if (this.f19399x == 2) {
                                m23752w();
                            } else {
                                m23754u();
                                this.f19398w = true;
                            }
                        }
                    } else if (this.f19391C.f15720a <= j) {
                        SubtitleOutputBuffer gVar2 = this.f19390B;
                        if (gVar2 != null) {
                            gVar2.mo23759e();
                        }
                        this.f19390B = this.f19391C;
                        this.f19391C = null;
                        this.f19392D = this.f19390B.mo23605a(j);
                        z = true;
                    }
                }
                if (z) {
                    m23757a(this.f19390B.mo23603b(j));
                }
                if (this.f19399x != 2) {
                    while (!this.f19397v) {
                        try {
                            if (this.f19389A == null) {
                                this.f19389A = this.f19401z.mo23823b();
                                if (this.f19389A == null) {
                                    return;
                                }
                            }
                            if (this.f19399x == 1) {
                                this.f19389A.m25991d_(4);
                                this.f19401z.mo23824a((SubtitleDecoder) this.f19389A);
                                this.f19389A = null;
                                this.f19399x = 2;
                                return;
                            }
                            int a = m26347a(this.f19396u, (DecoderInputBuffer) this.f19389A, false);
                            if (a == -4) {
                                if (this.f19389A.m25995c()) {
                                    this.f19397v = true;
                                } else {
                                    this.f19389A.f19355g = this.f19396u.f17333a.f15217l;
                                    this.f19389A.m25997h();
                                }
                                this.f19401z.mo23824a((SubtitleDecoder) this.f19389A);
                                this.f19389A = null;
                            } else if (a == -3) {
                                return;
                            }
                        } catch (SubtitleDecoderException e2) {
                            throw ExoPlaybackException.createForRenderer(e2, m26343s());
                        }
                    }
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: p */
    protected void mo22632p() {
        this.f19400y = null;
        m23750y();
        m23753v();
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: o */
    public boolean mo23755o() {
        return this.f19398w;
    }

    /* renamed from: u */
    private void m23754u() {
        this.f19389A = null;
        this.f19392D = -1;
        SubtitleOutputBuffer gVar = this.f19390B;
        if (gVar != null) {
            gVar.mo23759e();
            this.f19390B = null;
        }
        SubtitleOutputBuffer gVar2 = this.f19391C;
        if (gVar2 != null) {
            gVar2.mo23759e();
            this.f19391C = null;
        }
    }

    /* renamed from: v */
    private void m23753v() {
        m23754u();
        this.f19401z.mo23819e();
        this.f19401z = null;
        this.f19399x = 0;
    }

    /* renamed from: w */
    private void m23752w() {
        m23753v();
        this.f19401z = this.f19395t.mo23771b(this.f19400y);
    }

    /* renamed from: x */
    private long m23751x() {
        int i = this.f19392D;
        if (i == -1 || i >= this.f19390B.mo23604b()) {
            return Long.MAX_VALUE;
        }
        return this.f19390B.mo23606a(this.f19392D);
    }

    /* renamed from: a */
    private void m23757a(List<Cue> list) {
        Handler handler = this.f19393r;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            m23756b(list);
        }
    }

    /* renamed from: y */
    private void m23750y() {
        m23757a(Collections.emptyList());
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            m23756b((List) message.obj);
            return true;
        }
        throw new IllegalStateException();
    }

    /* renamed from: b */
    private void m23756b(List<Cue> list) {
        this.f19394s.mo23298a(list);
    }
}
