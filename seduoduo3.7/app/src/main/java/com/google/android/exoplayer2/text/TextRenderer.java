package com.google.android.exoplayer2.text;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.BaseRenderer;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import java.util.Collections;
import java.util.List;
import p013c.p017b.p018a.p019a.RendererCapabilities;

/* loaded from: classes.dex */
public final class TextRenderer extends BaseRenderer implements Handler.Callback {

    /* renamed from: A */
    public long f18051A;
    @Nullable

    /* renamed from: m */
    public final Handler f18052m;

    /* renamed from: n */
    public final TextOutput f18053n;

    /* renamed from: o */
    public final SubtitleDecoderFactory f18054o;

    /* renamed from: p */
    public final FormatHolder f18055p;

    /* renamed from: q */
    public boolean f18056q;

    /* renamed from: r */
    public boolean f18057r;

    /* renamed from: s */
    public boolean f18058s;

    /* renamed from: t */
    public int f18059t;
    @Nullable

    /* renamed from: u */
    public Format f18060u;
    @Nullable

    /* renamed from: v */
    public SubtitleDecoder f18061v;
    @Nullable

    /* renamed from: w */
    public SubtitleInputBuffer f18062w;
    @Nullable

    /* renamed from: x */
    public SubtitleOutputBuffer f18063x;
    @Nullable

    /* renamed from: y */
    public SubtitleOutputBuffer f18064y;

    /* renamed from: z */
    public int f18065z;

    public TextRenderer(TextOutput textOutput, @Nullable Looper looper) {
        this(textOutput, looper, SubtitleDecoderFactory.f18047a);
    }

    /* renamed from: A */
    public final void m26948A() {
        this.f18062w = null;
        this.f18065z = -1;
        SubtitleOutputBuffer subtitleOutputBuffer = this.f18063x;
        if (subtitleOutputBuffer != null) {
            subtitleOutputBuffer.mo25122h();
            this.f18063x = null;
        }
        SubtitleOutputBuffer subtitleOutputBuffer2 = this.f18064y;
        if (subtitleOutputBuffer2 != null) {
            subtitleOutputBuffer2.mo25122h();
            this.f18064y = null;
        }
    }

    /* renamed from: B */
    public final void m26947B() {
        m26948A();
        SubtitleDecoder subtitleDecoder = this.f18061v;
        Assertions.m25717a(subtitleDecoder);
        subtitleDecoder.release();
        this.f18061v = null;
        this.f18059t = 0;
    }

    /* renamed from: C */
    public final void m26946C() {
        m26947B();
        m26939z();
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: a */
    public int mo25067a(Format format) {
        if (this.f18054o.mo26952a(format)) {
            return RendererCapabilities.m36055a(format.f13919E == null ? 4 : 2);
        } else if (MimeTypes.m25565m(format.f13932l)) {
            return RendererCapabilities.m36055a(1);
        } else {
            return RendererCapabilities.m36055a(0);
        }
    }

    /* renamed from: b */
    public final void m26943b(List<Cue> list) {
        Handler handler = this.f18052m;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            m26944a(list);
        }
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: b */
    public boolean mo25064b() {
        return true;
    }

    /* renamed from: c */
    public void m26942c(long j) {
        Assertions.m25710b(mo30245i());
        this.f18051A = j;
    }

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities
    public String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            m26944a((List) message.obj);
            return true;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: t */
    public void mo25062t() {
        this.f18060u = null;
        this.f18051A = -9223372036854775807L;
        m26941x();
        m26947B();
    }

    /* renamed from: x */
    public final void m26941x() {
        m26943b(Collections.emptyList());
    }

    /* renamed from: y */
    public final long m26940y() {
        if (this.f18065z == -1) {
            return Long.MAX_VALUE;
        }
        Assertions.m25717a(this.f18063x);
        if (this.f18065z >= this.f18063x.mo26616a()) {
            return Long.MAX_VALUE;
        }
        return this.f18063x.mo26615a(this.f18065z);
    }

    /* renamed from: z */
    public final void m26939z() {
        this.f18058s = true;
        SubtitleDecoderFactory subtitleDecoderFactory = this.f18054o;
        Format format = this.f18060u;
        Assertions.m25717a(format);
        this.f18061v = subtitleDecoderFactory.mo26951b(format);
    }

    public TextRenderer(TextOutput textOutput, @Nullable Looper looper, SubtitleDecoderFactory subtitleDecoderFactory) {
        super(3);
        Assertions.m25717a(textOutput);
        this.f18053n = textOutput;
        this.f18052m = looper == null ? null : Util.m25346a(looper, (Handler.Callback) this);
        this.f18054o = subtitleDecoderFactory;
        this.f18055p = new FormatHolder();
        this.f18051A = -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: c */
    public boolean mo25063c() {
        return this.f18057r;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo25065a(Format[] formatArr, long j, long j2) {
        this.f18060u = formatArr[0];
        if (this.f18061v != null) {
            this.f18059t = 1;
        } else {
            m26939z();
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo25068a(long j, boolean z) {
        m26941x();
        this.f18056q = false;
        this.f18057r = false;
        this.f18051A = -9223372036854775807L;
        if (this.f18059t != 0) {
            m26946C();
            return;
        }
        m26948A();
        SubtitleDecoder subtitleDecoder = this.f18061v;
        Assertions.m25717a(subtitleDecoder);
        subtitleDecoder.flush();
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public void mo25069a(long j, long j2) {
        boolean z;
        if (mo30245i()) {
            long j3 = this.f18051A;
            if (j3 != -9223372036854775807L && j >= j3) {
                m26948A();
                this.f18057r = true;
            }
        }
        if (!this.f18057r) {
            if (this.f18064y == null) {
                SubtitleDecoder subtitleDecoder = this.f18061v;
                Assertions.m25717a(subtitleDecoder);
                subtitleDecoder.mo26856a(j);
                try {
                    SubtitleDecoder subtitleDecoder2 = this.f18061v;
                    Assertions.m25717a(subtitleDecoder2);
                    this.f18064y = subtitleDecoder2.mo26857a();
                } catch (SubtitleDecoderException e) {
                    m26945a(e);
                    return;
                }
            }
            if (getState() == 2) {
                if (this.f18063x != null) {
                    long y = m26940y();
                    z = false;
                    while (y <= j) {
                        this.f18065z++;
                        y = m26940y();
                        z = true;
                    }
                } else {
                    z = false;
                }
                SubtitleOutputBuffer subtitleOutputBuffer = this.f18064y;
                if (subtitleOutputBuffer != null) {
                    if (subtitleOutputBuffer.m29593f()) {
                        if (!z && m26940y() == Long.MAX_VALUE) {
                            if (this.f18059t == 2) {
                                m26946C();
                            } else {
                                m26948A();
                                this.f18057r = true;
                            }
                        }
                    } else if (subtitleOutputBuffer.f14864b <= j) {
                        SubtitleOutputBuffer subtitleOutputBuffer2 = this.f18063x;
                        if (subtitleOutputBuffer2 != null) {
                            subtitleOutputBuffer2.mo25122h();
                        }
                        this.f18065z = subtitleOutputBuffer.mo26614a(j);
                        this.f18063x = subtitleOutputBuffer;
                        this.f18064y = null;
                        z = true;
                    }
                }
                if (z) {
                    Assertions.m25717a(this.f18063x);
                    m26943b(this.f18063x.mo26612b(j));
                }
                if (this.f18059t != 2) {
                    while (!this.f18056q) {
                        try {
                            SubtitleInputBuffer subtitleInputBuffer = this.f18062w;
                            if (subtitleInputBuffer == null) {
                                SubtitleDecoder subtitleDecoder3 = this.f18061v;
                                Assertions.m25717a(subtitleDecoder3);
                                subtitleInputBuffer = subtitleDecoder3.mo26851b();
                                if (subtitleInputBuffer != null) {
                                    this.f18062w = subtitleInputBuffer;
                                } else {
                                    return;
                                }
                            }
                            if (this.f18059t == 1) {
                                subtitleInputBuffer.m29594e(4);
                                SubtitleDecoder subtitleDecoder4 = this.f18061v;
                                Assertions.m25717a(subtitleDecoder4);
                                subtitleDecoder4.mo26852a((SubtitleDecoder) subtitleInputBuffer);
                                this.f18062w = null;
                                this.f18059t = 2;
                                return;
                            }
                            int a = m30785a(this.f18055p, subtitleInputBuffer, 0);
                            if (a == -4) {
                                if (subtitleInputBuffer.m29593f()) {
                                    this.f18056q = true;
                                    this.f18058s = false;
                                } else {
                                    Format format = this.f18055p.f13978b;
                                    if (format != null) {
                                        subtitleInputBuffer.f18048i = format.f13936p;
                                        subtitleInputBuffer.m29581h();
                                        this.f18058s &= !subtitleInputBuffer.m29592g();
                                    } else {
                                        return;
                                    }
                                }
                                if (!this.f18058s) {
                                    SubtitleDecoder subtitleDecoder5 = this.f18061v;
                                    Assertions.m25717a(subtitleDecoder5);
                                    subtitleDecoder5.mo26852a((SubtitleDecoder) subtitleInputBuffer);
                                    this.f18062w = null;
                                }
                            } else if (a == -3) {
                                return;
                            }
                        } catch (SubtitleDecoderException e2) {
                            m26945a(e2);
                            return;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public final void m26944a(List<Cue> list) {
        this.f18053n.onCues(list);
    }

    /* renamed from: a */
    public final void m26945a(SubtitleDecoderException subtitleDecoderException) {
        String valueOf = String.valueOf(this.f18060u);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 39);
        sb.append("Subtitle decoding failed. streamFormat=");
        sb.append(valueOf);
        Log.m25599a("TextRenderer", sb.toString(), subtitleDecoderException);
        m26941x();
        m26946C();
    }
}
