package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: com.google.android.exoplayer2.upstream.g */
/* loaded from: classes.dex */
public final class C4521g extends AbstractC4531i {

    /* renamed from: f */
    private final AssetManager f17380f;

    /* renamed from: g */
    private Uri f17381g;

    /* renamed from: h */
    private InputStream f17382h;

    /* renamed from: i */
    private long f17383i;

    /* renamed from: j */
    private boolean f17384j;

    /* renamed from: com.google.android.exoplayer2.upstream.g$a */
    /* loaded from: classes.dex */
    public static final class C4522a extends IOException {
        public C4522a(IOException iOException) {
            super(iOException);
        }
    }

    public C4521g(Context context) {
        super(false);
        this.f17380f = context.getAssets();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: a */
    public long mo7225a(C4580r c4580r) {
        try {
            Uri uri = c4580r.f17541a;
            this.f17381g = uri;
            String str = (String) C2445f.m17560e(uri.getPath());
            if (str.startsWith("/android_asset/")) {
                str = str.substring(15);
            } else if (str.startsWith("/")) {
                str = str.substring(1);
            }
            m11190r(c4580r);
            InputStream open = this.f17380f.open(str, 1);
            this.f17382h = open;
            if (open.skip(c4580r.f17547g) < c4580r.f17547g) {
                throw new EOFException();
            }
            long j = c4580r.f17548h;
            if (j != -1) {
                this.f17383i = j;
            } else {
                long available = this.f17382h.available();
                this.f17383i = available;
                if (available == 2147483647L) {
                    this.f17383i = -1L;
                }
            }
            this.f17384j = true;
            m11189s(c4580r);
            return this.f17383i;
        } catch (IOException e) {
            throw new C4522a(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    public void close() {
        this.f17381g = null;
        try {
            try {
                InputStream inputStream = this.f17382h;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e) {
                throw new C4522a(e);
            }
        } finally {
            this.f17382h = null;
            if (this.f17384j) {
                this.f17384j = false;
                m11191q();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: n */
    public Uri mo7223n() {
        return this.f17381g;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4536k
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f17383i;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new C4522a(e);
            }
        }
        int read = ((InputStream) C2476p0.m17387i(this.f17382h)).read(bArr, i, i2);
        if (read == -1) {
            if (this.f17383i != -1) {
                throw new C4522a(new EOFException());
            }
            return -1;
        }
        long j2 = this.f17383i;
        if (j2 != -1) {
            this.f17383i = j2 - read;
        }
        m11192p(read);
        return read;
    }
}
