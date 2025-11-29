package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.util.Base64;
import java.net.URLDecoder;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p182b.p183a.C2641c;

/* renamed from: com.google.android.exoplayer2.upstream.l */
/* loaded from: classes.dex */
public final class C4538l extends AbstractC4531i {

    /* renamed from: f */
    private C4580r f17416f;

    /* renamed from: g */
    private byte[] f17417g;

    /* renamed from: h */
    private int f17418h;

    /* renamed from: i */
    private int f17419i;

    public C4538l() {
        super(false);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: a */
    public long mo7225a(C4580r c4580r) {
        m11190r(c4580r);
        this.f17416f = c4580r;
        this.f17419i = (int) c4580r.f17547g;
        Uri uri = c4580r.f17541a;
        String scheme = uri.getScheme();
        if (!"data".equals(scheme)) {
            String valueOf = String.valueOf(scheme);
            throw new C1852h1(valueOf.length() != 0 ? "Unsupported scheme: ".concat(valueOf) : new String("Unsupported scheme: "));
        }
        String[] m17428N0 = C2476p0.m17428N0(uri.getSchemeSpecificPart(), ",");
        if (m17428N0.length != 2) {
            String valueOf2 = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(valueOf2.length() + 23);
            sb.append("Unexpected URI format: ");
            sb.append(valueOf2);
            throw new C1852h1(sb.toString());
        }
        String str = m17428N0[1];
        if (m17428N0[0].contains(";base64")) {
            try {
                this.f17417g = Base64.decode(str, 0);
            } catch (IllegalArgumentException e) {
                String valueOf3 = String.valueOf(str);
                throw new C1852h1(valueOf3.length() != 0 ? "Error while parsing Base64 encoded string: ".concat(valueOf3) : new String("Error while parsing Base64 encoded string: "), e);
            }
        } else {
            this.f17417g = C2476p0.m17384j0(URLDecoder.decode(str, C2641c.f11986a.name()));
        }
        long j = c4580r.f17548h;
        int length = j != -1 ? ((int) j) + this.f17419i : this.f17417g.length;
        this.f17418h = length;
        if (length > this.f17417g.length || this.f17419i > length) {
            this.f17417g = null;
            throw new C4578p(0);
        }
        m11189s(c4580r);
        return this.f17418h - this.f17419i;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    public void close() {
        if (this.f17417g != null) {
            this.f17417g = null;
            m11191q();
        }
        this.f17416f = null;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: n */
    public Uri mo7223n() {
        C4580r c4580r = this.f17416f;
        if (c4580r != null) {
            return c4580r.f17541a;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4536k
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.f17418h - this.f17419i;
        if (i3 == 0) {
            return -1;
        }
        int min = Math.min(i2, i3);
        System.arraycopy(C2476p0.m17387i(this.f17417g), this.f17419i, bArr, i, min);
        this.f17419i += min;
        m11192p(min);
        return min;
    }
}
