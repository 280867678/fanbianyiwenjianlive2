package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: com.google.android.exoplayer2.upstream.g */
/* loaded from: classes.dex */
public final class C4594g extends AbstractC4604i {

    /* renamed from: f */
    private final AssetManager f17553f;

    /* renamed from: g */
    private Uri f17554g;

    /* renamed from: h */
    private InputStream f17555h;

    /* renamed from: i */
    private long f17556i;

    /* renamed from: j */
    private boolean f17557j;

    /* renamed from: com.google.android.exoplayer2.upstream.g$a */
    /* loaded from: classes.dex */
    public static final class C4595a extends IOException {
        public C4595a(IOException iOException) {
            super(iOException);
        }
    }

    public C4594g(Context context) {
        super(false);
        this.f17553f = context.getAssets();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: a */
    public long mo7986a(C4653r c4653r) {
        try {
            Uri uri = c4653r.f17714a;
            this.f17554g = uri;
            String str = (String) C2469f.m18567e(uri.getPath());
            if (str.startsWith("/android_asset/")) {
                str = str.substring(15);
            } else if (str.startsWith("/")) {
                str = str.substring(1);
            }
            m12100r(c4653r);
            InputStream open = this.f17553f.open(str, 1);
            this.f17555h = open;
            if (open.skip(c4653r.f17720g) < c4653r.f17720g) {
                throw new EOFException();
            }
            long j = c4653r.f17721h;
            if (j != -1) {
                this.f17556i = j;
            } else {
                long available = this.f17555h.available();
                this.f17556i = available;
                if (available == 2147483647L) {
                    this.f17556i = -1L;
                }
            }
            this.f17557j = true;
            m12099s(c4653r);
            return this.f17556i;
        } catch (IOException e) {
            throw new C4595a(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    public void close() {
        this.f17554g = null;
        try {
            try {
                InputStream inputStream = this.f17555h;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e) {
                throw new C4595a(e);
            }
        } finally {
            this.f17555h = null;
            if (this.f17557j) {
                this.f17557j = false;
                m12101q();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: n */
    public Uri mo7984n() {
        return this.f17554g;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4609k
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f17556i;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new C4595a(e);
            }
        }
        int read = ((InputStream) C2500p0.m18394i(this.f17555h)).read(bArr, i, i2);
        if (read == -1) {
            if (this.f17556i != -1) {
                throw new C4595a(new EOFException());
            }
            return -1;
        }
        long j2 = this.f17556i;
        if (j2 != -1) {
            this.f17556i = j2 - read;
        }
        m12102p(read);
        return read;
    }
}
