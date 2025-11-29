package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.upstream.AbstractC4649o;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: com.google.android.exoplayer2.upstream.a0 */
/* loaded from: classes.dex */
public final class C4565a0 extends AbstractC4604i {

    /* renamed from: f */
    private RandomAccessFile f17507f;

    /* renamed from: g */
    private Uri f17508g;

    /* renamed from: h */
    private long f17509h;

    /* renamed from: i */
    private boolean f17510i;

    /* renamed from: com.google.android.exoplayer2.upstream.a0$a */
    /* loaded from: classes.dex */
    public static final class C4566a implements AbstractC4649o.AbstractC4650a {

        /* renamed from: a */
        private AbstractC4612l0 f17511a;

        @Override // com.google.android.exoplayer2.upstream.AbstractC4649o.AbstractC4650a
        /* renamed from: a */
        public C4565a0 mo27661createDataSource() {
            C4565a0 c4565a0 = new C4565a0();
            AbstractC4612l0 abstractC4612l0 = this.f17511a;
            if (abstractC4612l0 != null) {
                c4565a0.mo11857d(abstractC4612l0);
            }
            return c4565a0;
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.a0$b */
    /* loaded from: classes.dex */
    public static class C4567b extends IOException {
        public C4567b(IOException iOException) {
            super(iOException);
        }

        public C4567b(String str, IOException iOException) {
            super(str, iOException);
        }
    }

    public C4565a0() {
        super(false);
    }

    /* renamed from: t */
    private static RandomAccessFile m12151t(Uri uri) {
        try {
            return new RandomAccessFile((String) C2469f.m18567e(uri.getPath()), "r");
        } catch (FileNotFoundException e) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new C4567b(e);
            }
            throw new C4567b(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: a */
    public long mo7986a(C4653r c4653r) {
        try {
            Uri uri = c4653r.f17714a;
            this.f17508g = uri;
            m12100r(c4653r);
            RandomAccessFile m12151t = m12151t(uri);
            this.f17507f = m12151t;
            m12151t.seek(c4653r.f17720g);
            long j = c4653r.f17721h;
            if (j == -1) {
                j = this.f17507f.length() - c4653r.f17720g;
            }
            this.f17509h = j;
            if (j < 0) {
                throw new EOFException();
            }
            this.f17510i = true;
            m12099s(c4653r);
            return this.f17509h;
        } catch (IOException e) {
            throw new C4567b(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    public void close() {
        this.f17508g = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f17507f;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e) {
                throw new C4567b(e);
            }
        } finally {
            this.f17507f = null;
            if (this.f17510i) {
                this.f17510i = false;
                m12101q();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: n */
    public Uri mo7984n() {
        return this.f17508g;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4609k
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (this.f17509h == 0) {
            return -1;
        }
        try {
            int read = ((RandomAccessFile) C2500p0.m18394i(this.f17507f)).read(bArr, i, (int) Math.min(this.f17509h, i2));
            if (read > 0) {
                this.f17509h -= read;
                m12102p(read);
            }
            return read;
        } catch (IOException e) {
            throw new C4567b(e);
        }
    }
}
