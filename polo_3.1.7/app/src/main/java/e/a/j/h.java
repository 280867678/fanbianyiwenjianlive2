package e.a.j;

import android.support.v4.media.session.PlaybackStateCompat;
import com.amazonaws.AmazonClientException;
import com.amazonaws.auth.SigningAlgorithm;
import com.amazonaws.logging.LogFactory;
import com.flurry.android.Constants;
import com.tencent.qcloud.core.util.IOUtils;
import e.a.n.d;
import e.a.o.c;
import e.a.w.m;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: AwsChunkedEncodingInputStream.java */
/* loaded from: classes.dex */
public final class h extends d {
    public static final byte[] n = new byte[0];
    public static final c o = LogFactory.a(h.class);

    /* renamed from: b  reason: collision with root package name */
    public InputStream f7561b;

    /* renamed from: c  reason: collision with root package name */
    public final int f7562c;

    /* renamed from: d  reason: collision with root package name */
    public final byte[] f7563d;

    /* renamed from: e  reason: collision with root package name */
    public final String f7564e;

    /* renamed from: f  reason: collision with root package name */
    public final String f7565f;

    /* renamed from: g  reason: collision with root package name */
    public final String f7566g;

    /* renamed from: h  reason: collision with root package name */
    public String f7567h;

    /* renamed from: i  reason: collision with root package name */
    public final b f7568i;
    public k j;
    public m k;
    public boolean l;
    public boolean m;

    public h(InputStream inputStream, byte[] bArr, String str, String str2, String str3, b bVar) {
        this(inputStream, 262144, bArr, str, str2, str3, bVar);
    }

    public static long a(long j) {
        return Long.toHexString(j).length() + 17 + 64 + 2 + j + 2;
    }

    public static long b(long j) {
        long j2;
        if (j >= 0) {
            long j3 = j / 131072;
            long j4 = j % 131072;
            long a2 = j3 * a(131072L);
            if (j4 > 0) {
                j2 = a(j4);
            } else {
                j2 = 0;
            }
            return a2 + j2 + a(0L);
        }
        throw new IllegalArgumentException("Nonnegative content length expected.");
    }

    @Override // e.a.n.d
    public InputStream d() {
        return this.f7561b;
    }

    public final boolean e() throws IOException {
        byte[] bArr;
        byte[] bArr2 = new byte[131072];
        int i2 = 0;
        while (i2 < 131072) {
            m mVar = this.k;
            if (mVar == null || !mVar.a()) {
                int read = this.f7561b.read(bArr2, i2, 131072 - i2);
                if (read == -1) {
                    break;
                }
                m mVar2 = this.k;
                if (mVar2 != null) {
                    mVar2.a(bArr2, i2, read);
                }
                i2 += read;
            } else {
                i2++;
                bArr2[i2] = this.k.b();
            }
        }
        if (i2 == 0) {
            this.j = new k(a(n));
            return true;
        }
        if (i2 < bArr2.length) {
            bArr = new byte[i2];
            System.arraycopy(bArr2, 0, bArr, 0, i2);
        } else {
            bArr = bArr2;
        }
        this.j = new k(a(bArr));
        return false;
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i2) {
        c();
        if (!this.l) {
            throw new UnsupportedOperationException("Chunk-encoded stream only supports mark() at the start of the stream.");
        } else if (this.f7561b.markSupported()) {
            if (o.a()) {
                o.a("AwsChunkedEncodingInputStream marked at the start of the stream (will directly mark the wrapped stream since it's mark-supported).");
            }
            this.f7561b.mark(Integer.MAX_VALUE);
        } else {
            if (o.a()) {
                o.a("AwsChunkedEncodingInputStream marked at the start of the stream (initializing the buffer since the wrapped stream is not mark-supported).");
            }
            this.k = new m(this.f7562c);
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = new byte[1];
        int read = read(bArr, 0, 1);
        if (read == -1) {
            return read;
        }
        if (o.a()) {
            o.a("One byte read from the stream.");
        }
        return bArr[0] & Constants.UNKNOWN;
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        c();
        this.j = null;
        this.f7567h = this.f7566g;
        if (this.f7561b.markSupported()) {
            if (o.a()) {
                o.a("AwsChunkedEncodingInputStream reset (will reset the wrapped stream because it is mark-supported).");
            }
            this.f7561b.reset();
        } else {
            if (o.a()) {
                o.a("AwsChunkedEncodingInputStream reset (will use the buffer of the decoded stream).");
            }
            if (this.k != null) {
                this.k.c();
            } else {
                throw new IOException("Cannot reset the stream because the mark is not set.");
            }
        }
        this.j = null;
        this.l = true;
        this.m = false;
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        int read;
        if (j <= 0) {
            return 0L;
        }
        int min = (int) Math.min((long) PlaybackStateCompat.ACTION_SET_REPEAT_MODE, j);
        byte[] bArr = new byte[min];
        long j2 = j;
        while (j2 > 0 && (read = read(bArr, 0, min)) >= 0) {
            j2 -= read;
        }
        return j - j2;
    }

    public h(InputStream inputStream, int i2, byte[] bArr, String str, String str2, String str3, b bVar) {
        this.f7561b = null;
        this.l = true;
        this.m = false;
        if (inputStream instanceof h) {
            h hVar = (h) inputStream;
            i2 = Math.max(hVar.f7562c, i2);
            this.f7561b = hVar.f7561b;
            this.k = hVar.k;
        } else {
            this.f7561b = inputStream;
            this.k = null;
        }
        if (i2 >= 131072) {
            this.f7562c = i2;
            this.f7563d = bArr;
            this.f7564e = str;
            this.f7565f = str2;
            this.f7566g = str3;
            this.f7567h = str3;
            this.f7568i = bVar;
            return;
        }
        throw new IllegalArgumentException("Max buffer size should not be less than chunk size");
    }

    public final byte[] a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString(bArr.length));
        String b2 = e.a.w.d.b(this.f7568i.a("AWS4-HMAC-SHA256-PAYLOAD\n" + this.f7564e + IOUtils.LINE_SEPARATOR_UNIX + this.f7565f + IOUtils.LINE_SEPARATOR_UNIX + this.f7567h + IOUtils.LINE_SEPARATOR_UNIX + e.a.w.d.b(this.f7568i.d("")) + IOUtils.LINE_SEPARATOR_UNIX + e.a.w.d.b(this.f7568i.a(bArr)), this.f7563d, SigningAlgorithm.HmacSHA256));
        this.f7567h = b2;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(";chunk-signature=");
        sb2.append(b2);
        sb.append(sb2.toString());
        sb.append("\r\n");
        try {
            byte[] bytes = sb.toString().getBytes(m.f7853a);
            byte[] bytes2 = "\r\n".getBytes(m.f7853a);
            byte[] bArr2 = new byte[bytes.length + bArr.length + bytes2.length];
            System.arraycopy(bytes, 0, bArr2, 0, bytes.length);
            System.arraycopy(bArr, 0, bArr2, bytes.length, bArr.length);
            System.arraycopy(bytes2, 0, bArr2, bytes.length + bArr.length, bytes2.length);
            return bArr2;
        } catch (Exception e2) {
            throw new AmazonClientException("Unable to sign the chunked data. " + e2.getMessage(), e2);
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        c();
        if (bArr == null) {
            throw new NullPointerException();
        } else if (i2 < 0 || i3 < 0 || i3 > bArr.length - i2) {
            throw new IndexOutOfBoundsException();
        } else if (i3 == 0) {
            return 0;
        } else {
            k kVar = this.j;
            if (kVar == null || !kVar.a()) {
                if (this.m) {
                    return -1;
                }
                this.m = e();
            }
            int a2 = this.j.a(bArr, i2, i3);
            if (a2 > 0) {
                this.l = false;
                if (o.a()) {
                    c cVar = o;
                    cVar.a(a2 + " byte read from the stream.");
                }
            }
            return a2;
        }
    }
}
