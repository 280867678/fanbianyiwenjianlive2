package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.upstream.AbstractC4576o;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: com.google.android.exoplayer2.upstream.a0 */
/* loaded from: classes.dex */
public final class C4492a0 extends AbstractC4531i {

    /* renamed from: f */
    private RandomAccessFile f17334f;

    /* renamed from: g */
    private Uri f17335g;

    /* renamed from: h */
    private long f17336h;

    /* renamed from: i */
    private boolean f17337i;

    /* renamed from: com.google.android.exoplayer2.upstream.a0$a */
    /* loaded from: classes.dex */
    public static final class C4493a implements AbstractC4576o.AbstractC4577a {

        /* renamed from: a */
        private AbstractC4539l0 f17338a;

        @Override // com.google.android.exoplayer2.upstream.AbstractC4576o.AbstractC4577a
        /* renamed from: a */
        public C4492a0 mo26626createDataSource() {
            C4492a0 c4492a0 = new C4492a0();
            AbstractC4539l0 abstractC4539l0 = this.f17338a;
            if (abstractC4539l0 != null) {
                c4492a0.mo10947d(abstractC4539l0);
            }
            return c4492a0;
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.a0$b */
    /* loaded from: classes.dex */
    public static class C4494b extends IOException {
        public C4494b(IOException iOException) {
            super(iOException);
        }

        public C4494b(String str, IOException iOException) {
            super(str, iOException);
        }
    }

    public C4492a0() {
        super(false);
    }

    /* renamed from: t */
    private static RandomAccessFile m11241t(Uri uri) {
        try {
            return new RandomAccessFile((String) C2445f.m17560e(uri.getPath()), "r");
        } catch (FileNotFoundException e) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new C4494b(e);
            }
            throw new C4494b(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: a */
    public long mo7225a(C4580r c4580r) {
        try {
            Uri uri = c4580r.f17541a;
            this.f17335g = uri;
            m11190r(c4580r);
            RandomAccessFile m11241t = m11241t(uri);
            this.f17334f = m11241t;
            m11241t.seek(c4580r.f17547g);
            long j = c4580r.f17548h;
            if (j == -1) {
                j = this.f17334f.length() - c4580r.f17547g;
            }
            this.f17336h = j;
            if (j < 0) {
                throw new EOFException();
            }
            this.f17337i = true;
            m11189s(c4580r);
            return this.f17336h;
        } catch (IOException e) {
            throw new C4494b(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    public void close() {
        this.f17335g = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f17334f;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e) {
                throw new C4494b(e);
            }
        } finally {
            this.f17334f = null;
            if (this.f17337i) {
                this.f17337i = false;
                m11191q();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: n */
    public Uri mo7223n() {
        return this.f17335g;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4536k
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (this.f17336h == 0) {
            return -1;
        }
        try {
            int read = ((RandomAccessFile) C2476p0.m17387i(this.f17334f)).read(bArr, i, (int) Math.min(this.f17336h, i2));
            if (read > 0) {
                this.f17336h -= read;
                m11192p(read);
            }
            return read;
        } catch (IOException e) {
            throw new C4494b(e);
        }
    }
}
