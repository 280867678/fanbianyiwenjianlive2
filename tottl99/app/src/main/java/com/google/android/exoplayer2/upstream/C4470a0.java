package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.upstream.AbstractC4554o;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: com.google.android.exoplayer2.upstream.a0 */
/* loaded from: classes.dex */
public final class C4470a0 extends AbstractC4509i {

    /* renamed from: f */
    private RandomAccessFile f17321f;

    /* renamed from: g */
    private Uri f17322g;

    /* renamed from: h */
    private long f17323h;

    /* renamed from: i */
    private boolean f17324i;

    /* renamed from: com.google.android.exoplayer2.upstream.a0$a */
    /* loaded from: classes.dex */
    public static final class C4471a implements AbstractC4554o.AbstractC4555a {

        /* renamed from: a */
        private AbstractC4517l0 f17325a;

        @Override // com.google.android.exoplayer2.upstream.AbstractC4554o.AbstractC4555a
        /* renamed from: a */
        public C4470a0 mo33091createDataSource() {
            C4470a0 c4470a0 = new C4470a0();
            AbstractC4517l0 abstractC4517l0 = this.f17325a;
            if (abstractC4517l0 != null) {
                c4470a0.mo8484d(abstractC4517l0);
            }
            return c4470a0;
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.a0$b */
    /* loaded from: classes.dex */
    public static class C4472b extends IOException {
        public C4472b(IOException iOException) {
            super(iOException);
        }

        public C4472b(String str, IOException iOException) {
            super(str, iOException);
        }
    }

    public C4470a0() {
        super(false);
    }

    /* renamed from: t */
    private static RandomAccessFile m19435t(Uri uri) {
        try {
            return new RandomAccessFile((String) C2427f.m11766e(uri.getPath()), "r");
        } catch (FileNotFoundException e) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new C4472b(e);
            }
            throw new C4472b(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: a */
    public long mo7588a(C4558r c4558r) {
        try {
            Uri uri = c4558r.f17528a;
            this.f17322g = uri;
            mo15755r(c4558r);
            RandomAccessFile m19435t = m19435t(uri);
            this.f17321f = m19435t;
            m19435t.seek(c4558r.f17534g);
            long j = c4558r.f17535h;
            if (j == -1) {
                j = this.f17321f.length() - c4558r.f17534g;
            }
            this.f17323h = j;
            if (j < 0) {
                throw new EOFException();
            }
            this.f17324i = true;
            mo15756s(c4558r);
            return this.f17323h;
        } catch (IOException e) {
            throw new C4472b(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    public void close() {
        this.f17322g = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f17321f;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e) {
                throw new C4472b(e);
            }
        } finally {
            this.f17321f = null;
            if (this.f17324i) {
                this.f17324i = false;
                mo15754q();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: n */
    public Uri mo7590n() {
        return this.f17322g;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4514k
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (this.f17323h == 0) {
            return -1;
        }
        try {
            int read = ((RandomAccessFile) C2458p0.m11962i(this.f17321f)).read(bArr, i, (int) Math.min(this.f17323h, i2));
            if (read > 0) {
                this.f17323h -= read;
                mo15753p(read);
            }
            return read;
        } catch (IOException e) {
            throw new C4472b(e);
        }
    }
}
