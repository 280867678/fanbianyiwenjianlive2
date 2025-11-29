package tencent.p340k6;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import tencent.p340k6.SubtitleDecoderFactory;
import tencent.p679v4.BaseRenderer;
import tencent.p679v4.Format;
import tencent.p679v4.FormatHolder;
import tencent.p774y6.C6958m0;
import tencent.p774y6.Log;
import tencent.p774y6.MimeTypes;

/* renamed from: tencent.k6.l */
/* loaded from: classes.dex */
public final class TextRenderer extends BaseRenderer implements Handler.Callback {

    /* renamed from: l */
    public final Handler f12603l;

    /* renamed from: m */
    public final TextOutput f12604m;

    /* renamed from: n */
    public final SubtitleDecoderFactory f12605n;

    /* renamed from: o */
    public final FormatHolder f12606o;

    /* renamed from: p */
    public boolean f12607p;

    /* renamed from: q */
    public boolean f12608q;

    /* renamed from: r */
    public boolean f12609r;

    /* renamed from: s */
    public int f12610s;

    /* renamed from: t */
    public Format f12611t;

    /* renamed from: u */
    public SubtitleDecoder f12612u;

    /* renamed from: v */
    public SubtitleInputBuffer f12613v;

    /* renamed from: w */
    public SubtitleOutputBuffer f12614w;

    /* renamed from: x */
    public SubtitleOutputBuffer f12615x;

    /* renamed from: y */
    public int f12616y;

    /* renamed from: z */
    public long f12617z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextRenderer(TextOutput kVar, Looper looper) {
        super(3);
        Handler handler;
        SubtitleDecoderFactory hVar = SubtitleDecoderFactory.f12599a;
        Objects.requireNonNull(kVar);
        this.f12604m = kVar;
        if (looper == null) {
            handler = null;
        } else {
            int i = C6958m0.f26345a;
            handler = new Handler(looper, this);
        }
        this.f12603l = handler;
        this.f12605n = hVar;
        this.f12606o = new FormatHolder();
        this.f12617z = -9223372036854775807L;
    }

    @Override // tencent.p679v4.BaseRenderer
    /* renamed from: B */
    public void mo176B() {
        this.f12611t = null;
        this.f12617z = -9223372036854775807L;
        m7453J();
        m7449N();
        SubtitleDecoder fVar = this.f12612u;
        Objects.requireNonNull(fVar);
        fVar.release();
        this.f12612u = null;
        this.f12610s = 0;
    }

    @Override // tencent.p679v4.BaseRenderer
    /* renamed from: D */
    public void mo174D(long j, boolean z) {
        m7453J();
        this.f12607p = false;
        this.f12608q = false;
        this.f12617z = -9223372036854775807L;
        if (this.f12610s != 0) {
            m7448O();
            return;
        }
        m7449N();
        SubtitleDecoder fVar = this.f12612u;
        Objects.requireNonNull(fVar);
        fVar.flush();
    }

    @Override // tencent.p679v4.BaseRenderer
    /* renamed from: H */
    public void mo2803H(Format[] y0VarArr, long j, long j2) {
        this.f12611t = y0VarArr[0];
        if (this.f12612u != null) {
            this.f12610s = 1;
        } else {
            m7450M();
        }
    }

    /* renamed from: J */
    public final void m7453J() {
        List<Cue> emptyList = Collections.emptyList();
        Handler handler = this.f12603l;
        if (handler != null) {
            handler.obtainMessage(0, emptyList).sendToTarget();
        } else {
            this.f12604m.onCues(emptyList);
        }
    }

    /* renamed from: K */
    public final long m7452K() {
        if (this.f12616y == -1) {
            return RecyclerView.FOREVER_NS;
        }
        Objects.requireNonNull(this.f12614w);
        int i = this.f12616y;
        Subtitle eVar = this.f12614w.f12601c;
        Objects.requireNonNull(eVar);
        if (i >= eVar.mo3389g()) {
            return RecyclerView.FOREVER_NS;
        }
        SubtitleOutputBuffer jVar = this.f12614w;
        int i2 = this.f12616y;
        Subtitle eVar2 = jVar.f12601c;
        Objects.requireNonNull(eVar2);
        return eVar2.mo3391b(i2) + jVar.f12602d;
    }

    /* renamed from: L */
    public final void m7451L(SubtitleDecoderException gVar) {
        String valueOf = String.valueOf(this.f12611t);
        StringBuilder sb = new StringBuilder(valueOf.length() + 39);
        sb.append("Subtitle decoding failed. streamFormat=");
        sb.append(valueOf);
        Log.m585b("TextRenderer", sb.toString(), gVar);
        m7453J();
        m7448O();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008c, code lost:
        if (r1.equals("application/pgs") == false) goto L6;
     */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m7450M() {
        /*
            Method dump skipped, instructions count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p340k6.TextRenderer.m7450M():void");
    }

    /* renamed from: N */
    public final void m7449N() {
        this.f12613v = null;
        this.f12616y = -1;
        SubtitleOutputBuffer jVar = this.f12614w;
        if (jVar != null) {
            jVar.mo127n();
            this.f12614w = null;
        }
        SubtitleOutputBuffer jVar2 = this.f12615x;
        if (jVar2 != null) {
            jVar2.mo127n();
            this.f12615x = null;
        }
    }

    /* renamed from: O */
    public final void m7448O() {
        m7449N();
        SubtitleDecoder fVar = this.f12612u;
        Objects.requireNonNull(fVar);
        fVar.release();
        this.f12612u = null;
        this.f12610s = 0;
        m7450M();
    }

    @Override // tencent.p679v4.Renderer
    /* renamed from: a */
    public boolean mo1457a() {
        return this.f12608q;
    }

    @Override // tencent.p679v4.RendererCapabilities
    /* renamed from: c */
    public int mo2716c(Format y0Var) {
        Objects.requireNonNull((SubtitleDecoderFactory.C2845a) this.f12605n);
        String str = y0Var.f22205l;
        if (!("text/vtt".equals(str) || "text/x-ssa".equals(str) || "application/ttml+xml".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-subrip".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/cea-608".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/cea-708".equals(str) || "application/dvbsubs".equals(str) || "application/pgs".equals(str))) {
            return MimeTypes.m566l(y0Var.f22205l) ? 1 : 0;
        }
        return (y0Var.f22192O == null ? 4 : 2) | 0 | 0;
    }

    @Override // tencent.p679v4.Renderer, tencent.p679v4.RendererCapabilities
    /* renamed from: f */
    public String mo143f() {
        return "TextRenderer";
    }

    @Override // tencent.p679v4.Renderer
    /* renamed from: g */
    public boolean mo141g() {
        return true;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            this.f12604m.onCues((List) message.obj);
            return true;
        }
        throw new IllegalStateException();
    }

    @Override // tencent.p679v4.Renderer
    /* renamed from: l */
    public void mo2742l(long j, long j2) {
        boolean z;
        if (this.f21886j) {
            long j3 = this.f12617z;
            if (j3 != -9223372036854775807L && j >= j3) {
                m7449N();
                this.f12608q = true;
            }
        }
        if (!this.f12608q) {
            if (this.f12615x == null) {
                SubtitleDecoder fVar = this.f12612u;
                Objects.requireNonNull(fVar);
                fVar.mo7212a(j);
                try {
                    SubtitleDecoder fVar2 = this.f12612u;
                    Objects.requireNonNull(fVar2);
                    this.f12615x = fVar2.mo368c();
                } catch (SubtitleDecoderException e) {
                    m7451L(e);
                    return;
                }
            }
            if (this.f21881e == 2) {
                if (this.f12614w != null) {
                    long K = m7452K();
                    z = false;
                    while (K <= j) {
                        this.f12616y++;
                        K = m7452K();
                        z = true;
                    }
                } else {
                    z = false;
                }
                SubtitleOutputBuffer jVar = this.f12615x;
                if (jVar != null) {
                    if (jVar.m377l()) {
                        if (!z && m7452K() == RecyclerView.FOREVER_NS) {
                            if (this.f12610s == 2) {
                                m7448O();
                            } else {
                                m7449N();
                                this.f12608q = true;
                            }
                        }
                    } else if (jVar.f26966b <= j) {
                        SubtitleOutputBuffer jVar2 = this.f12614w;
                        if (jVar2 != null) {
                            jVar2.mo127n();
                        }
                        Subtitle eVar = jVar.f12601c;
                        Objects.requireNonNull(eVar);
                        this.f12616y = eVar.mo3392a(j - jVar.f12602d);
                        this.f12614w = jVar;
                        this.f12615x = null;
                        z = true;
                    }
                }
                if (z) {
                    Objects.requireNonNull(this.f12614w);
                    SubtitleOutputBuffer jVar3 = this.f12614w;
                    Subtitle eVar2 = jVar3.f12601c;
                    Objects.requireNonNull(eVar2);
                    List<Cue> f = eVar2.mo3390f(j - jVar3.f12602d);
                    Handler handler = this.f12603l;
                    if (handler != null) {
                        handler.obtainMessage(0, f).sendToTarget();
                    } else {
                        this.f12604m.onCues(f);
                    }
                }
                if (this.f12610s != 2) {
                    while (!this.f12607p) {
                        try {
                            SubtitleInputBuffer iVar = this.f12613v;
                            if (iVar == null) {
                                SubtitleDecoder fVar3 = this.f12612u;
                                Objects.requireNonNull(fVar3);
                                iVar = fVar3.mo367d();
                                if (iVar != null) {
                                    this.f12613v = iVar;
                                } else {
                                    return;
                                }
                            }
                            if (this.f12610s == 1) {
                                iVar.f26930a = 4;
                                SubtitleDecoder fVar4 = this.f12612u;
                                Objects.requireNonNull(fVar4);
                                fVar4.mo369b(iVar);
                                this.f12613v = null;
                                this.f12610s = 2;
                                return;
                            }
                            int I = m2802I(this.f12606o, iVar, 0);
                            if (I == -4) {
                                if (iVar.m377l()) {
                                    this.f12607p = true;
                                    this.f12609r = false;
                                } else {
                                    Format y0Var = this.f12606o.f22260b;
                                    if (y0Var != null) {
                                        iVar.f12600i = y0Var.f22209p;
                                        iVar.m372q();
                                        this.f12609r &= !iVar.m376m();
                                    } else {
                                        return;
                                    }
                                }
                                if (!this.f12609r) {
                                    SubtitleDecoder fVar5 = this.f12612u;
                                    Objects.requireNonNull(fVar5);
                                    fVar5.mo369b(iVar);
                                    this.f12613v = null;
                                }
                            } else if (I == -3) {
                                return;
                            }
                        } catch (SubtitleDecoderException e2) {
                            m7451L(e2);
                            return;
                        }
                    }
                }
            }
        }
    }
}
