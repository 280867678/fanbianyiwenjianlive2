package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: com.google.android.exoplayer2.upstream.g */
/* loaded from: classes.dex */
public final class C4499g extends AbstractC4509i {

    /* renamed from: f */
    private final AssetManager f17367f;

    /* renamed from: g */
    private Uri f17368g;

    /* renamed from: h */
    private InputStream f17369h;

    /* renamed from: i */
    private long f17370i;

    /* renamed from: j */
    private boolean f17371j;

    /* renamed from: com.google.android.exoplayer2.upstream.g$a */
    /* loaded from: classes.dex */
    public static final class C4500a extends IOException {
        public C4500a(IOException iOException) {
            super(iOException);
        }
    }

    public C4499g(Context context) {
        super(false);
        this.f17367f = context.getAssets();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: a */
    public long mo7588a(C4558r c4558r) {
        try {
            Uri uri = c4558r.f17528a;
            this.f17368g = uri;
            String str = (String) C2427f.m11766e(uri.getPath());
            if (str.startsWith("/android_asset/")) {
                str = str.substring(15);
            } else if (str.startsWith("/")) {
                str = str.substring(1);
            }
            mo15755r(c4558r);
            InputStream open = this.f17367f.open(str, 1);
            this.f17369h = open;
            if (open.skip(c4558r.f17534g) < c4558r.f17534g) {
                throw new EOFException();
            }
            long j = c4558r.f17535h;
            if (j != -1) {
                this.f17370i = j;
            } else {
                long available = this.f17369h.available();
                this.f17370i = available;
                if (available == 2147483647L) {
                    this.f17370i = -1L;
                }
            }
            this.f17371j = true;
            mo15756s(c4558r);
            return this.f17370i;
        } catch (IOException e) {
            throw new C4500a(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    public void close() {
        this.f17368g = null;
        try {
            try {
                InputStream inputStream = this.f17369h;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e) {
                throw new C4500a(e);
            }
        } finally {
            this.f17369h = null;
            if (this.f17371j) {
                this.f17371j = false;
                mo15754q();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: n */
    public Uri mo7590n() {
        return this.f17368g;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4514k
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f17370i;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new C4500a(e);
            }
        }
        int read = ((InputStream) C2458p0.m11962i(this.f17369h)).read(bArr, i, i2);
        if (read == -1) {
            if (this.f17370i != -1) {
                throw new C4500a(new EOFException());
            }
            return -1;
        }
        long j2 = this.f17370i;
        if (j2 != -1) {
            this.f17370i = j2 - read;
        }
        mo15753p(read);
        return read;
    }
}
