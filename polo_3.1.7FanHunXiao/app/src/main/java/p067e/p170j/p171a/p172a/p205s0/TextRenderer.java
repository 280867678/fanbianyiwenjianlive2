package p067e.p170j.p171a.p172a.p205s0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.Nullable;
import android.support.p004v7.widget.RecyclerView;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.util.Collections;
import java.util.List;
import p067e.p170j.p171a.p172a.BaseRenderer;
import p067e.p170j.p171a.p172a.FormatHolder;
import p067e.p170j.p171a.p172a.p175j0.DecoderInputBuffer;
import p067e.p170j.p171a.p172a.p176k0.DrmSessionManager;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.MimeTypes;

/* renamed from: e.j.a.a.s0.k */
/* loaded from: classes.dex */
public final class TextRenderer extends BaseRenderer implements Handler.Callback {
    @Nullable

    /* renamed from: k */
    public final Handler f15751k;

    /* renamed from: l */
    public final TextOutput f15752l;

    /* renamed from: m */
    public final SubtitleDecoderFactory f15753m;

    /* renamed from: n */
    public final FormatHolder f15754n;

    /* renamed from: o */
    public boolean f15755o;

    /* renamed from: p */
    public boolean f15756p;

    /* renamed from: q */
    public int f15757q;

    /* renamed from: r */
    public Format f15758r;

    /* renamed from: s */
    public SubtitleDecoder f15759s;

    /* renamed from: t */
    public SubtitleInputBuffer f15760t;

    /* renamed from: u */
    public SubtitleOutputBuffer f15761u;

    /* renamed from: v */
    public SubtitleOutputBuffer f15762v;

    /* renamed from: w */
    public int f15763w;

    public TextRenderer(TextOutput jVar, @Nullable Looper looper) {
        this(jVar, looper, SubtitleDecoderFactory.f15747a);
    }

    @Override // p067e.p170j.p171a.p172a.RendererCapabilities
    /* renamed from: a */
    public int mo5976a(Format format) {
        return this.f15753m.mo6965a(format) ? BaseRenderer.m8823a((DrmSessionManager<?>) null, format.f3253k) ? 4 : 2 : MimeTypes.m6163k(format.f3250h) ? 1 : 0;
    }

    /* renamed from: b */
    public final void m6960b(List<Cue> list) {
        Handler handler = this.f15751k;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            m6961a(list);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            m6961a((List) message.obj);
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
        this.f15758r = null;
        m6959t();
        m6956w();
    }

    /* renamed from: t */
    public final void m6959t() {
        m6960b(Collections.emptyList());
    }

    /* renamed from: u */
    public final long m6958u() {
        int i = this.f15763w;
        return (i == -1 || i >= this.f15761u.mo6687a()) ? RecyclerView.FOREVER_NS : this.f15761u.mo6686a(this.f15763w);
    }

    /* renamed from: v */
    public final void m6957v() {
        this.f15760t = null;
        this.f15763w = -1;
        SubtitleOutputBuffer iVar = this.f15761u;
        if (iVar != null) {
            iVar.mo6872f();
            this.f15761u = null;
        }
        SubtitleOutputBuffer iVar2 = this.f15762v;
        if (iVar2 != null) {
            iVar2.mo6872f();
            this.f15762v = null;
        }
    }

    /* renamed from: w */
    public final void m6956w() {
        m6957v();
        this.f15759s.release();
        this.f15759s = null;
        this.f15757q = 0;
    }

    /* renamed from: x */
    public final void m6955x() {
        m6956w();
        this.f15759s = this.f15753m.mo6964b(this.f15758r);
    }

    public TextRenderer(TextOutput jVar, @Nullable Looper looper, SubtitleDecoderFactory gVar) {
        super(3);
        Assertions.m6345a(jVar);
        this.f15752l = jVar;
        this.f15751k = looper == null ? null : C4643i0.m6271a(looper, (Handler.Callback) this);
        this.f15753m = gVar;
        this.f15754n = new FormatHolder();
    }

    @Override // p067e.p170j.p171a.p172a.BaseRenderer
    /* renamed from: a */
    public void mo5974a(Format[] formatArr, long j) throws ExoPlaybackException {
        this.f15758r = formatArr[0];
        if (this.f15759s != null) {
            this.f15757q = 1;
        } else {
            this.f15759s = this.f15753m.mo6964b(this.f15758r);
        }
    }

    @Override // p067e.p170j.p171a.p172a.BaseRenderer
    /* renamed from: a */
    public void mo5977a(long j, boolean z) {
        m6959t();
        this.f15755o = false;
        this.f15756p = false;
        if (this.f15757q != 0) {
            m6955x();
            return;
        }
        m6957v();
        this.f15759s.flush();
    }

    @Override // p067e.p170j.p171a.p172a.Renderer
    /* renamed from: a */
    public void mo5978a(long j, long j2) throws ExoPlaybackException {
        boolean z;
        if (!this.f15756p) {
            if (this.f15762v == null) {
                this.f15759s.mo6883a(j);
                try {
                    this.f15762v = this.f15759s.mo6884a();
                } catch (SubtitleDecoderException e) {
                    throw ExoPlaybackException.createForRenderer(e, m8810n());
                }
            }
            if (getState() == 2) {
                if (this.f15761u != null) {
                    long u = m6958u();
                    z = false;
                    while (u <= j) {
                        this.f15763w++;
                        u = m6958u();
                        z = true;
                    }
                } else {
                    z = false;
                }
                SubtitleOutputBuffer iVar = this.f15762v;
                if (iVar != null) {
                    if (iVar.m8521d()) {
                        if (!z && m6958u() == RecyclerView.FOREVER_NS) {
                            if (this.f15757q == 2) {
                                m6955x();
                            } else {
                                m6957v();
                                this.f15756p = true;
                            }
                        }
                    } else if (this.f15762v.f13671c <= j) {
                        SubtitleOutputBuffer iVar2 = this.f15761u;
                        if (iVar2 != null) {
                            iVar2.mo6872f();
                        }
                        this.f15761u = this.f15762v;
                        this.f15762v = null;
                        this.f15763w = this.f15761u.mo6685a(j);
                        z = true;
                    }
                }
                if (z) {
                    m6960b(this.f15761u.mo6684b(j));
                }
                if (this.f15757q != 2) {
                    while (!this.f15755o) {
                        try {
                            if (this.f15760t == null) {
                                this.f15760t = this.f15759s.mo6878b();
                                if (this.f15760t == null) {
                                    return;
                                }
                            }
                            if (this.f15757q == 1) {
                                this.f15760t.m8518e(4);
                                this.f15759s.mo6879a((SubtitleDecoder) this.f15760t);
                                this.f15760t = null;
                                this.f15757q = 2;
                                return;
                            }
                            int a = m8822a(this.f15754n, (DecoderInputBuffer) this.f15760t, false);
                            if (a == -4) {
                                if (this.f15760t.m8521d()) {
                                    this.f15755o = true;
                                } else {
                                    this.f15760t.f15748g = this.f15754n.f14817a.f3254l;
                                    this.f15760t.m8510f();
                                }
                                this.f15759s.mo6879a((SubtitleDecoder) this.f15760t);
                                this.f15760t = null;
                            } else if (a == -3) {
                                return;
                            }
                        } catch (SubtitleDecoderException e2) {
                            throw ExoPlaybackException.createForRenderer(e2, m8810n());
                        }
                    }
                }
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.Renderer
    /* renamed from: a */
    public boolean mo5979a() {
        return this.f15756p;
    }

    /* renamed from: a */
    public final void m6961a(List<Cue> list) {
        this.f15752l.onCues(list);
    }
}
