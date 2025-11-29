package p067e.p068a.p069j;

import android.support.p001v4.media.session.PlaybackStateCompat;
import com.amazonaws.AmazonClientException;
import com.amazonaws.auth.SigningAlgorithm;
import com.amazonaws.logging.LogFactory;
import com.flurry.android.Constants;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.IOException;
import java.io.InputStream;
import p067e.p068a.p073n.SdkInputStream;
import p067e.p068a.p075o.Log;
import p067e.p068a.p097w.BinaryUtils;
import p067e.p068a.p097w.StringUtils;

/* renamed from: e.a.j.h */
/* loaded from: classes.dex */
public final class AwsChunkedEncodingInputStream extends SdkInputStream {

    /* renamed from: n */
    public static final byte[] f11775n = new byte[0];

    /* renamed from: o */
    public static final Log f11776o = LogFactory.m21444a(AwsChunkedEncodingInputStream.class);

    /* renamed from: b */
    public InputStream f11777b;

    /* renamed from: c */
    public final int f11778c;

    /* renamed from: d */
    public final byte[] f11779d;

    /* renamed from: e */
    public final String f11780e;

    /* renamed from: f */
    public final String f11781f;

    /* renamed from: g */
    public final String f11782g;

    /* renamed from: h */
    public String f11783h;

    /* renamed from: i */
    public final AWS4Signer f11784i;

    /* renamed from: j */
    public ChunkContentIterator f11785j;

    /* renamed from: k */
    public DecodedStreamBuffer f11786k;

    /* renamed from: l */
    public boolean f11787l;

    /* renamed from: m */
    public boolean f11788m;

    public AwsChunkedEncodingInputStream(InputStream inputStream, byte[] bArr, String str, String str2, String str3, AWS4Signer bVar) {
        this(inputStream, 262144, bArr, str, str2, str3, bVar);
    }

    /* renamed from: a */
    public static long m10918a(long j) {
        return Long.toHexString(j).length() + 17 + 64 + 2 + j + 2;
    }

    /* renamed from: b */
    public static long m10916b(long j) {
        long j2;
        if (j >= 0) {
            long j3 = j / 131072;
            long j4 = j % 131072;
            long a = j3 * m10918a(131072L);
            if (j4 > 0) {
                j2 = m10918a(j4);
            } else {
                j2 = 0;
            }
            return a + j2 + m10918a(0L);
        }
        throw new IllegalArgumentException("Nonnegative content length expected.");
    }

    @Override // p067e.p068a.p073n.SdkInputStream
    /* renamed from: d */
    public InputStream mo10589d() {
        return this.f11777b;
    }

    /* renamed from: e */
    public final boolean m10915e() throws IOException {
        byte[] bArr;
        byte[] bArr2 = new byte[131072];
        int i = 0;
        while (i < 131072) {
            DecodedStreamBuffer mVar = this.f11786k;
            if (mVar == null || !mVar.m10912a()) {
                int read = this.f11777b.read(bArr2, i, 131072 - i);
                if (read == -1) {
                    break;
                }
                DecodedStreamBuffer mVar2 = this.f11786k;
                if (mVar2 != null) {
                    mVar2.m10911a(bArr2, i, read);
                }
                i += read;
            } else {
                i++;
                bArr2[i] = this.f11786k.m10910b();
            }
        }
        if (i == 0) {
            this.f11785j = new ChunkContentIterator(m10917a(f11775n));
            return true;
        }
        if (i < bArr2.length) {
            bArr = new byte[i];
            System.arraycopy(bArr2, 0, bArr, 0, i);
        } else {
            bArr = bArr2;
        }
        this.f11785j = new ChunkContentIterator(m10917a(bArr));
        return false;
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i) {
        m10810c();
        if (!this.f11787l) {
            throw new UnsupportedOperationException("Chunk-encoded stream only supports mark() at the start of the stream.");
        } else if (this.f11777b.markSupported()) {
            if (f11776o.mo10793a()) {
                f11776o.mo10792a("AwsChunkedEncodingInputStream marked at the start of the stream (will directly mark the wrapped stream since it's mark-supported).");
            }
            this.f11777b.mark(Integer.MAX_VALUE);
        } else {
            if (f11776o.mo10793a()) {
                f11776o.mo10792a("AwsChunkedEncodingInputStream marked at the start of the stream (initializing the buffer since the wrapped stream is not mark-supported).");
            }
            this.f11786k = new DecodedStreamBuffer(this.f11778c);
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
        if (f11776o.mo10793a()) {
            f11776o.mo10792a("One byte read from the stream.");
        }
        return bArr[0] & Constants.UNKNOWN;
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        m10810c();
        this.f11785j = null;
        this.f11783h = this.f11782g;
        if (this.f11777b.markSupported()) {
            if (f11776o.mo10793a()) {
                f11776o.mo10792a("AwsChunkedEncodingInputStream reset (will reset the wrapped stream because it is mark-supported).");
            }
            this.f11777b.reset();
        } else {
            if (f11776o.mo10793a()) {
                f11776o.mo10792a("AwsChunkedEncodingInputStream reset (will use the buffer of the decoded stream).");
            }
            if (this.f11786k != null) {
                this.f11786k.m10909c();
            } else {
                throw new IOException("Cannot reset the stream because the mark is not set.");
            }
        }
        this.f11785j = null;
        this.f11787l = true;
        this.f11788m = false;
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

    public AwsChunkedEncodingInputStream(InputStream inputStream, int i, byte[] bArr, String str, String str2, String str3, AWS4Signer bVar) {
        this.f11777b = null;
        this.f11787l = true;
        this.f11788m = false;
        if (inputStream instanceof AwsChunkedEncodingInputStream) {
            AwsChunkedEncodingInputStream hVar = (AwsChunkedEncodingInputStream) inputStream;
            i = Math.max(hVar.f11778c, i);
            this.f11777b = hVar.f11777b;
            this.f11786k = hVar.f11786k;
        } else {
            this.f11777b = inputStream;
            this.f11786k = null;
        }
        if (i >= 131072) {
            this.f11778c = i;
            this.f11779d = bArr;
            this.f11780e = str;
            this.f11781f = str2;
            this.f11782g = str3;
            this.f11783h = str3;
            this.f11784i = bVar;
            return;
        }
        throw new IllegalArgumentException("Max buffer size should not be less than chunk size");
    }

    /* renamed from: a */
    public final byte[] m10917a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString(bArr.length));
        String b = BinaryUtils.m10494b(this.f11784i.m10933a("AWS4-HMAC-SHA256-PAYLOAD\n" + this.f11780e + IOUtils.LINE_SEPARATOR_UNIX + this.f11781f + IOUtils.LINE_SEPARATOR_UNIX + this.f11783h + IOUtils.LINE_SEPARATOR_UNIX + BinaryUtils.m10494b(this.f11784i.m10922d("")) + IOUtils.LINE_SEPARATOR_UNIX + BinaryUtils.m10494b(this.f11784i.m10930a(bArr)), this.f11779d, SigningAlgorithm.HmacSHA256));
        this.f11783h = b;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(";chunk-signature=");
        sb2.append(b);
        sb.append(sb2.toString());
        sb.append("\r\n");
        try {
            byte[] bytes = sb.toString().getBytes(StringUtils.f12095a);
            byte[] bytes2 = "\r\n".getBytes(StringUtils.f12095a);
            byte[] bArr2 = new byte[bytes.length + bArr.length + bytes2.length];
            System.arraycopy(bytes, 0, bArr2, 0, bytes.length);
            System.arraycopy(bArr, 0, bArr2, bytes.length, bArr.length);
            System.arraycopy(bytes2, 0, bArr2, bytes.length + bArr.length, bytes2.length);
            return bArr2;
        } catch (Exception e) {
            throw new AmazonClientException("Unable to sign the chunked data. " + e.getMessage(), e);
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        m10810c();
        if (bArr == null) {
            throw new NullPointerException();
        } else if (i < 0 || i2 < 0 || i2 > bArr.length - i) {
            throw new IndexOutOfBoundsException();
        } else if (i2 == 0) {
            return 0;
        } else {
            ChunkContentIterator kVar = this.f11785j;
            if (kVar == null || !kVar.m10914a()) {
                if (this.f11788m) {
                    return -1;
                }
                this.f11788m = m10915e();
            }
            int a = this.f11785j.m10913a(bArr, i, i2);
            if (a > 0) {
                this.f11787l = false;
                if (f11776o.mo10793a()) {
                    Log cVar = f11776o;
                    cVar.mo10792a(a + " byte read from the stream.");
                }
            }
            return a;
        }
    }
}
