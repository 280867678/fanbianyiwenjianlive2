package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.util.Base64;
import java.net.URLDecoder;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p184b.p185a.C2665c;

/* renamed from: com.google.android.exoplayer2.upstream.l */
/* loaded from: classes.dex */
public final class C4611l extends AbstractC4604i {

    /* renamed from: f */
    private C4653r f17589f;

    /* renamed from: g */
    private byte[] f17590g;

    /* renamed from: h */
    private int f17591h;

    /* renamed from: i */
    private int f17592i;

    public C4611l() {
        super(false);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: a */
    public long mo7986a(C4653r c4653r) {
        m12100r(c4653r);
        this.f17589f = c4653r;
        this.f17592i = (int) c4653r.f17720g;
        Uri uri = c4653r.f17714a;
        String scheme = uri.getScheme();
        if (!"data".equals(scheme)) {
            String valueOf = String.valueOf(scheme);
            throw new C1876h1(valueOf.length() != 0 ? "Unsupported scheme: ".concat(valueOf) : new String("Unsupported scheme: "));
        }
        String[] m18435N0 = C2500p0.m18435N0(uri.getSchemeSpecificPart(), ",");
        if (m18435N0.length != 2) {
            String valueOf2 = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(valueOf2.length() + 23);
            sb.append("Unexpected URI format: ");
            sb.append(valueOf2);
            throw new C1876h1(sb.toString());
        }
        String str = m18435N0[1];
        if (m18435N0[0].contains(";base64")) {
            try {
                this.f17590g = Base64.decode(str, 0);
            } catch (IllegalArgumentException e) {
                String valueOf3 = String.valueOf(str);
                throw new C1876h1(valueOf3.length() != 0 ? "Error while parsing Base64 encoded string: ".concat(valueOf3) : new String("Error while parsing Base64 encoded string: "), e);
            }
        } else {
            this.f17590g = C2500p0.m18391j0(URLDecoder.decode(str, C2665c.f12014a.name()));
        }
        long j = c4653r.f17721h;
        int length = j != -1 ? ((int) j) + this.f17592i : this.f17590g.length;
        this.f17591h = length;
        if (length > this.f17590g.length || this.f17592i > length) {
            this.f17590g = null;
            throw new C4651p(0);
        }
        m12099s(c4653r);
        return this.f17591h - this.f17592i;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    public void close() {
        if (this.f17590g != null) {
            this.f17590g = null;
            m12101q();
        }
        this.f17589f = null;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: n */
    public Uri mo7984n() {
        C4653r c4653r = this.f17589f;
        if (c4653r != null) {
            return c4653r.f17714a;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4609k
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.f17591h - this.f17592i;
        if (i3 == 0) {
            return -1;
        }
        int min = Math.min(i2, i3);
        System.arraycopy(C2500p0.m18394i(this.f17590g), this.f17592i, bArr, i, min);
        this.f17592i += min;
        m12102p(min);
        return min;
    }
}
