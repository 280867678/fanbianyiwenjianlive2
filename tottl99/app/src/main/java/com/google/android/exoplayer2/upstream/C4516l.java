package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.util.Base64;
import java.net.URLDecoder;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p182b.p183a.C2623c;

/* renamed from: com.google.android.exoplayer2.upstream.l */
/* loaded from: classes.dex */
public final class C4516l extends AbstractC4509i {

    /* renamed from: f */
    private C4558r f17403f;

    /* renamed from: g */
    private byte[] f17404g;

    /* renamed from: h */
    private int f17405h;

    /* renamed from: i */
    private int f17406i;

    public C4516l() {
        super(false);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: a */
    public long mo7588a(C4558r c4558r) {
        mo15755r(c4558r);
        this.f17403f = c4558r;
        this.f17406i = (int) c4558r.f17534g;
        Uri uri = c4558r.f17528a;
        String scheme = uri.getScheme();
        if (!"data".equals(scheme)) {
            String valueOf = String.valueOf(scheme);
            throw new C1834h1(valueOf.length() != 0 ? "Unsupported scheme: ".concat(valueOf) : new String("Unsupported scheme: "));
        }
        String[] m11921N0 = C2458p0.m11921N0(uri.getSchemeSpecificPart(), ",");
        if (m11921N0.length != 2) {
            String valueOf2 = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(valueOf2.length() + 23);
            sb.append("Unexpected URI format: ");
            sb.append(valueOf2);
            throw new C1834h1(sb.toString());
        }
        String str = m11921N0[1];
        if (m11921N0[0].contains(";base64")) {
            try {
                this.f17404g = Base64.decode(str, 0);
            } catch (IllegalArgumentException e) {
                String valueOf3 = String.valueOf(str);
                throw new C1834h1(valueOf3.length() != 0 ? "Error while parsing Base64 encoded string: ".concat(valueOf3) : new String("Error while parsing Base64 encoded string: "), e);
            }
        } else {
            this.f17404g = C2458p0.m11965j0(URLDecoder.decode(str, C2623c.f11980a.name()));
        }
        long j = c4558r.f17535h;
        int length = j != -1 ? ((int) j) + this.f17406i : this.f17404g.length;
        this.f17405h = length;
        if (length > this.f17404g.length || this.f17406i > length) {
            this.f17404g = null;
            throw new C4556p(0);
        }
        mo15756s(c4558r);
        return this.f17405h - this.f17406i;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    public void close() {
        if (this.f17404g != null) {
            this.f17404g = null;
            mo15754q();
        }
        this.f17403f = null;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: n */
    public Uri mo7590n() {
        C4558r c4558r = this.f17403f;
        if (c4558r != null) {
            return c4558r.f17528a;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4514k
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.f17405h - this.f17406i;
        if (i3 == 0) {
            return -1;
        }
        int min = Math.min(i2, i3);
        System.arraycopy(C2458p0.m11962i(this.f17404g), this.f17406i, bArr, i, min);
        this.f17406i += min;
        mo15753p(min);
        return min;
    }
}
