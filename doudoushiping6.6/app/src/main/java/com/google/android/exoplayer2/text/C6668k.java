package com.google.android.exoplayer2.text;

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
import com.google.android.exoplayer2.util.C6828n;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.k */
/* loaded from: classes4.dex */
public final class C6668k extends AbstractC5943a implements Handler.Callback {

    /* renamed from: n */
    private static final int f21716n = 0;

    /* renamed from: o */
    private static final int f21717o = 1;

    /* renamed from: p */
    private static final int f21718p = 2;

    /* renamed from: q */
    private static final int f21719q = 0;

    /* renamed from: A */
    private C6650h f21720A;

    /* renamed from: B */
    private AbstractC6666i f21721B;

    /* renamed from: C */
    private AbstractC6666i f21722C;

    /* renamed from: D */
    private int f21723D;

    /* renamed from: r */
    private final Handler f21724r;

    /* renamed from: s */
    private final AbstractC6667j f21725s;

    /* renamed from: t */
    private final AbstractC6646g f21726t;

    /* renamed from: u */
    private final C6300n f21727u;

    /* renamed from: v */
    private boolean f21728v;

    /* renamed from: w */
    private boolean f21729w;

    /* renamed from: x */
    private int f21730x;

    /* renamed from: y */
    private Format f21731y;

    /* renamed from: z */
    private AbstractC6635f f21732z;

    @Deprecated
    /* renamed from: com.google.android.exoplayer2.text.k$a */
    /* loaded from: classes4.dex */
    public interface AbstractC6669a extends AbstractC6667j {
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: n */
    public boolean mo47343n() {
        return true;
    }

    public C6668k(AbstractC6667j jVar, Looper looper) {
        this(jVar, looper, AbstractC6646g.f21578a);
    }

    public C6668k(AbstractC6667j jVar, Looper looper, AbstractC6646g gVar) {
        super(3);
        this.f21725s = (AbstractC6667j) C6808a.m47828a(jVar);
        this.f21724r = looper == null ? null : new Handler(looper, this);
        this.f21726t = gVar;
        this.f21727u = new C6300n();
    }

    @Override // com.google.android.exoplayer2.AbstractC5951aa
    /* renamed from: a */
    public int mo48449a(Format format) {
        return this.f21726t.mo48549a(format) ? m51114a((AbstractC6065d<?>) null, format.f17202k) ? 4 : 2 : C6828n.m47653c(format.f17199h) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.AbstractC5943a
    /* renamed from: a */
    public void mo47482a(Format[] formatArr, long j) throws ExoPlaybackException {
        this.f21731y = formatArr[0];
        if (this.f21732z != null) {
            this.f21730x = 1;
        } else {
            this.f21732z = this.f21726t.mo48548b(this.f21731y);
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC5943a
    /* renamed from: a */
    protected void mo47502a(long j, boolean z) {
        m48442y();
        this.f21728v = false;
        this.f21729w = false;
        if (this.f21730x != 0) {
            m48444w();
            return;
        }
        m48446u();
        this.f21732z.mo48669d();
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: a */
    public void mo47355a(long j, long j2) throws ExoPlaybackException {
        boolean z;
        if (!this.f21729w) {
            if (this.f21722C == null) {
                this.f21732z.mo48609a(j);
                try {
                    this.f21722C = this.f21732z.mo48670c();
                } catch (SubtitleDecoderException e) {
                    throw ExoPlaybackException.createForRenderer(e, m51109s());
                }
            }
            if (mo47341u_() == 2) {
                if (this.f21721B != null) {
                    long x = m48443x();
                    z = false;
                    while (x <= j) {
                        this.f21723D++;
                        x = m48443x();
                        z = true;
                    }
                } else {
                    z = false;
                }
                AbstractC6666i iVar = this.f21722C;
                if (iVar != null) {
                    if (iVar.m50779c()) {
                        if (!z && m48443x() == Long.MAX_VALUE) {
                            if (this.f21730x == 2) {
                                m48444w();
                            } else {
                                m48446u();
                                this.f21729w = true;
                            }
                        }
                    } else if (this.f21722C.f17828a <= j) {
                        AbstractC6666i iVar2 = this.f21721B;
                        if (iVar2 != null) {
                            iVar2.mo48450e();
                        }
                        this.f21721B = this.f21722C;
                        this.f21722C = null;
                        this.f21723D = this.f21721B.mo48454a(j);
                        z = true;
                    }
                }
                if (z) {
                    m48448a(this.f21721B.mo48451b(j));
                }
                if (this.f21730x != 2) {
                    while (!this.f21728v) {
                        try {
                            if (this.f21720A == null) {
                                this.f21720A = this.f21732z.mo48672b();
                                if (this.f21720A == null) {
                                    return;
                                }
                            }
                            if (this.f21730x == 1) {
                                this.f21720A.m50775d_(4);
                                this.f21732z.mo48673a((AbstractC6635f) this.f21720A);
                                this.f21720A = null;
                                this.f21730x = 2;
                                return;
                            }
                            int a = m51113a(this.f21727u, (C6033e) this.f21720A, false);
                            if (a == -4) {
                                if (this.f21720A.m50779c()) {
                                    this.f21728v = true;
                                } else {
                                    this.f21720A.f21606g = this.f21727u.f19675a.f17203l;
                                    this.f21720A.m50760h();
                                }
                                this.f21732z.mo48673a((AbstractC6635f) this.f21720A);
                                this.f21720A = null;
                            } else if (a == -3) {
                                return;
                            }
                        } catch (SubtitleDecoderException e2) {
                            throw ExoPlaybackException.createForRenderer(e2, m51109s());
                        }
                    }
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC5943a
    /* renamed from: p */
    protected void mo47468p() {
        this.f21731y = null;
        m48442y();
        m48445v();
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: o */
    public boolean mo47342o() {
        return this.f21729w;
    }

    /* renamed from: u */
    private void m48446u() {
        this.f21720A = null;
        this.f21723D = -1;
        AbstractC6666i iVar = this.f21721B;
        if (iVar != null) {
            iVar.mo48450e();
            this.f21721B = null;
        }
        AbstractC6666i iVar2 = this.f21722C;
        if (iVar2 != null) {
            iVar2.mo48450e();
            this.f21722C = null;
        }
    }

    /* renamed from: v */
    private void m48445v() {
        m48446u();
        this.f21732z.mo48668e();
        this.f21732z = null;
        this.f21730x = 0;
    }

    /* renamed from: w */
    private void m48444w() {
        m48445v();
        this.f21732z = this.f21726t.mo48548b(this.f21731y);
    }

    /* renamed from: x */
    private long m48443x() {
        int i = this.f21723D;
        if (i == -1 || i >= this.f21721B.mo48452b()) {
            return Long.MAX_VALUE;
        }
        return this.f21721B.mo48455a(this.f21723D);
    }

    /* renamed from: a */
    private void m48448a(List<C6610b> list) {
        Handler handler = this.f21724r;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            m48447b(list);
        }
    }

    /* renamed from: y */
    private void m48442y() {
        m48448a(Collections.emptyList());
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            m48447b((List) message.obj);
            return true;
        }
        throw new IllegalStateException();
    }

    /* renamed from: b */
    private void m48447b(List<C6610b> list) {
        this.f21725s.mo48189a(list);
    }
}
