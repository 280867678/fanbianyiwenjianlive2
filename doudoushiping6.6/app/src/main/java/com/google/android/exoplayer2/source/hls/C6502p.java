package com.google.android.exoplayer2.source.hls;

import android.text.TextUtils;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.AbstractC6138e;
import com.google.android.exoplayer2.extractor.AbstractC6140f;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.AbstractC6199m;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.C6198l;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.p216h.C6664h;
import com.google.android.exoplayer2.util.C6809aa;
import com.google.android.exoplayer2.util.C6828n;
import com.google.android.exoplayer2.util.C6836r;
import java.io.IOException;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.android.exoplayer2.source.hls.p */
/* loaded from: classes4.dex */
final class C6502p implements AbstractC6138e {

    /* renamed from: d */
    private static final Pattern f20578d = Pattern.compile("LOCAL:([^,]+)");

    /* renamed from: e */
    private static final Pattern f20579e = Pattern.compile("MPEGTS:(\\d+)");

    /* renamed from: f */
    private final String f20580f;

    /* renamed from: g */
    private final C6809aa f20581g;

    /* renamed from: i */
    private AbstractC6187g f20583i;

    /* renamed from: k */
    private int f20585k;

    /* renamed from: h */
    private final C6836r f20582h = new C6836r();

    /* renamed from: j */
    private byte[] f20584j = new byte[1024];

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: c */
    public void mo49128c() {
    }

    public C6502p(String str, C6809aa aaVar) {
        this.f20580f = str;
        this.f20581g = aaVar;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public boolean mo49131a(AbstractC6140f fVar) throws IOException, InterruptedException {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public void mo49129a(AbstractC6187g gVar) {
        this.f20583i = gVar;
        gVar.mo49036a(new AbstractC6199m.C6201b(C6011c.f17743b));
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public void mo49132a(long j, long j2) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public int mo49130a(AbstractC6140f fVar, C6198l lVar) throws IOException, InterruptedException {
        int d = (int) fVar.mo50433d();
        int i = this.f20585k;
        byte[] bArr = this.f20584j;
        if (i == bArr.length) {
            this.f20584j = Arrays.copyOf(bArr, ((d != -1 ? d : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f20584j;
        int i2 = this.f20585k;
        int a = fVar.mo50443a(bArr2, i2, bArr2.length - i2);
        if (a != -1) {
            this.f20585k += a;
            if (d == -1 || this.f20585k != d) {
                return 0;
            }
        }
        m49134a();
        return -1;
    }

    /* renamed from: a */
    private void m49134a() throws ParserException {
        C6836r rVar = new C6836r(this.f20584j);
        try {
            C6664h.m48460a(rVar);
            long j = 0;
            long j2 = 0;
            while (true) {
                String E = rVar.m47608E();
                if (TextUtils.isEmpty(E)) {
                    Matcher b = C6664h.m48458b(rVar);
                    if (b == null) {
                        m49133a(0L);
                        return;
                    }
                    long a = C6664h.m48459a(b.group(1));
                    long b2 = this.f20581g.m47817b(C6809aa.m47811e((j + a) - j2));
                    AbstractC6234o a2 = m49133a(b2 - a);
                    this.f20582h.m47601a(this.f20584j, this.f20585k);
                    a2.mo48801a(this.f20582h, this.f20585k);
                    a2.mo48812a(b2, 1, this.f20585k, 0, null);
                    return;
                } else if (E.startsWith("X-TIMESTAMP-MAP")) {
                    Matcher matcher = f20578d.matcher(E);
                    if (matcher.find()) {
                        Matcher matcher2 = f20579e.matcher(E);
                        if (matcher2.find()) {
                            j2 = C6664h.m48459a(matcher.group(1));
                            j = C6809aa.m47813d(Long.parseLong(matcher2.group(1)));
                        } else {
                            throw new ParserException("X-TIMESTAMP-MAP doesn't contain media timestamp: " + E);
                        }
                    } else {
                        throw new ParserException("X-TIMESTAMP-MAP doesn't contain local timestamp: " + E);
                    }
                }
            }
        } catch (SubtitleDecoderException e) {
            throw new ParserException(e);
        }
    }

    /* renamed from: a */
    private AbstractC6234o m49133a(long j) {
        AbstractC6234o a = this.f20583i.mo49039a(0, 3);
        a.mo48808a(Format.m51127a((String) null, C6828n.f22548O, (String) null, -1, 0, this.f20580f, (DrmInitData) null, j));
        this.f20583i.mo49041a();
        return a;
    }
}
